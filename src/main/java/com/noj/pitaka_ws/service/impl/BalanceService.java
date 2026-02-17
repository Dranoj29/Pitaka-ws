package com.noj.pitaka_ws.service.impl;

import com.noj.pitaka_ws.model.entity.Account;
import com.noj.pitaka_ws.service.IAccountService;
import com.noj.pitaka_ws.service.IBalanceService;
import com.noj.pitaka_ws.service.ILedgerService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

@Service
public class BalanceService implements IBalanceService {

    private final ILedgerService ledgerService;
    private final IAccountService accountService;
    private final RedisTemplate<String, BigDecimal> redis;
    private final StringRedisTemplate stringRedisTemplate;
    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    public BalanceService(ILedgerService ledgerService, IAccountService accountService, RedisTemplate<String, BigDecimal> redis, StringRedisTemplate stringRedisTemplate) {
        this.ledgerService = ledgerService;
        this.accountService = accountService;
        this.redis = redis;
        this.stringRedisTemplate = stringRedisTemplate;
    }

    @Override
    public BigDecimal getBalance(Long accountId) {

        // Key used to store the cached balance in Redis
        String balanceKey = "balance:" + accountId;

        // Lock key used to prevent multiple threads across instances
        // from recalculating the same balance simultaneously (cache stampede prevention)
        String lockKey = "balance:lock:" + accountId;

        logger.info("START getBalance for accountId={}", accountId);

        try {
            // =========================================================
            // 1️⃣ Try to get balance from cache (FAST PATH)
            // If it exists, return immediately
            // =========================================================
            BigDecimal cached = redis.opsForValue().get(balanceKey);
            if (cached != null) {
                logger.debug("Cache HIT for accountId={}, returning cached value", accountId);
                return cached;
            }
            logger.debug("Cache MISS for accountId={}", accountId);

            // =========================================================
            // 2️⃣ Try to acquire distributed lock (prevent stampede)
            // Only ONE thread across all instances can compute balance
            // Lock expires after 10 seconds to prevent deadlocks
            // =========================================================
            Boolean acquired = stringRedisTemplate.opsForValue()
                    .setIfAbsent(lockKey, "1", 10, TimeUnit.SECONDS);

            if (Boolean.TRUE.equals(acquired)) {
                logger.debug("Acquired lock for accountId={}", accountId);
                try {
                    // =========================================================
                    // 3️⃣ Double-check cache after acquiring lock
                    // Another thread might have already populated it
                    // =========================================================
                    cached = redis.opsForValue().get(balanceKey);
                    if (cached != null) {
                        logger.debug("Cache populated by another thread for accountId={}", accountId);
                        return cached;
                    }

                    // =========================================================
                    // 4️⃣ Recalculate balance from ledger (SOURCE OF TRUTH)
                    // =========================================================
                    logger.info("Recalculating balance from ledger for accountId={}", accountId);
                    BigDecimal ledgerBalance = ledgerService.calculateBalance(accountId);

                    // =========================================================
                    // 5️⃣ Cache the ledger result in Redis
                    // Use randomized TTL (5–7 minutes) to prevent many keys
                    // from expiring at the same time (mini stampede)
                    // =========================================================
                    long baseTtlMinutes = 5;
                    long randomExtra = ThreadLocalRandom.current().nextLong(0, 3);
                    long finalTtl = baseTtlMinutes + randomExtra;

                    redis.opsForValue().set(balanceKey, ledgerBalance, finalTtl, TimeUnit.MINUTES);
                    logger.debug("Cached ledgerBalance={} for accountId={} with TTL={}min",
                            ledgerBalance, accountId, finalTtl);

                    return ledgerBalance;

                } finally {
                    // =========================================================
                    // 6️⃣ Always release lock
                    // Ensures no deadlocks occur even if exceptions happen
                    // =========================================================
                    redis.delete(lockKey);
                    logger.debug("Released lock for accountId={}", accountId);
                }
            }

            // =========================================================
            // 7️⃣ If lock was NOT acquired
            // Another thread is already computing balance
            // Calculate balance from ledger (SOURCE OF TRUTH)
            // This guarantees correctness
            // =========================================================
            logger.info("Lock not acquired, fallback to ledger for accountId={}", accountId);
            return ledgerService.calculateBalance(accountId);

        } catch (Exception e) {
            // =========================================================
            // 8️⃣ If Redis is down or any unexpected exception occurs
            // System must still return correct balance
            // Calculate balance from ledger (SOURCE OF TRUTH)
            // =========================================================
            logger.error("Redis error or unexpected exception for accountId={}", accountId, e);
            return ledgerService.calculateBalance(accountId);

        } finally {
            // =========================================================
            // 9️⃣ End log for traceability
            // =========================================================
            logger.info("END getBalance for accountId={}", accountId);
        }
    }



@Override
    public void deleteBalanceCache(Long sourceId, Long targetId) {
        redis.delete("balance:" + sourceId);
        redis.delete("balance:" + targetId);
    }

    /**
     * Nightly reconciliation job.
     * Purpose:
     * - Force Redis balances to match the ledger (source of truth)
     * - Fix any cache drift caused by missed invalidation, Redis restarts,
     *   partial failures, or manual DB changes
     * This runs during off-peak hours to avoid impacting users.
     */
    @Scheduled(cron = "0 0 2 * * *") // Runs daily at 2:00 AM
    public void reconcileBalances() {

        // Pagination variables to avoid loading all accounts into memory
        int page = 0;
        int size = 1000; // Number of accounts processed per batch

        Page<Account> result;

        do {
            // Fetch a batch (page) of accounts from the database
            // Using pagination keeps memory usage stable and DB load predictable
            result = accountService.findAll(PageRequest.of(page, size));

            // Recalculate and refresh the balance for each account
            for (Account account : result.getContent()) {

                // Compute the authoritative balance from the ledger.
                // Ledger is the source of truth, Redis is just a cache
                BigDecimal ledgerBalance =
                        ledgerService.calculateBalance(account.getId());

                // Overwrite Redis cache with the correct balance
                // TTL ensures cache eventually expires even if something goes wrong
                redis.opsForValue().set(
                        "balance:" + account.getId(),
                        ledgerBalance,
                        10, TimeUnit.MINUTES
                );
            }

            // Move to the next page (batch)
            page++;

            // Continue until there are no more pages
        } while (result.hasNext());
    }

}
