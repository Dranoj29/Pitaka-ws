package com.noj.pitaka_ws.service.impl;

import com.noj.pitaka_ws.enums.TransactionStatus;
import com.noj.pitaka_ws.exception.DedupeException;
import com.noj.pitaka_ws.exception.InsufficientBalanceException;
import com.noj.pitaka_ws.model.entity.*;
import com.noj.pitaka_ws.model.request.TransactionRequest;
import com.noj.pitaka_ws.repository.*;
import com.noj.pitaka_ws.service.*;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;


@Service
public class TransactionService implements ITransactionService {

    private final ITransactionRepo transactionRepo;
    private final ILedgerService ledgerService;
    private final IAuditService auditService;
    private final IAccountService accountService;
    private final IUserService userService;
    private final IBalanceService balanceService;

    @Autowired
    public TransactionService(ITransactionRepo transactionRepo, ILedgerService ledgerService, IAuditService auditService, IAccountService accountService, IUserService userService, IBalanceService balanceService) {
        this.transactionRepo = transactionRepo;
        this.ledgerService = ledgerService;
        this.auditService = auditService;
        this.accountService = accountService;
        this.userService = userService;
        this.balanceService = balanceService;
    }

    /**
     * Processes a fund transfer transaction.
     * Flow:
     * 1. Validate user and accounts
     * 2. Lock source account to prevent concurrent spending
     * 3. Validate balance and idempotency
     * 4. Create transaction record (PENDING)
     * 5. Post ledger entries (source & target)
     * 6. Invalidate balance cache
     * 7. Mark transaction as COMPLETED
     * All steps run inside a single DB transaction.
     * If any step fails, everything is rolled back.
     */
    @Transactional
    @Override
    public Transaction processTransaction(TransactionRequest request) {

        // ---------------------------------------------------------------------
        // 1. Validate user initiating the transaction
        // ---------------------------------------------------------------------
        User user = userService.findById(request.getUserId())
                .orElseThrow(() -> new EntityNotFoundException("User not found with ID: " + request.getUserId()));

        // ---------------------------------------------------------------------
        // 2. Load and lock the source account (FOR UPDATE)
        // Prevents double spending during concurrent transactions
        // ---------------------------------------------------------------------
        Account source = accountService.findByIdForUpdate(request.getSourceAccountId())
                .orElseThrow(() -> new EntityNotFoundException("Source Account not found with ID "  + request.getSourceAccountId()));

        // ---------------------------------------------------------------------
        // 3. Load target account (no lock needed — only receiving funds)
        // ---------------------------------------------------------------------
        Account target = accountService.findById(request.getTargetAccountId())
                .orElseThrow(() -> new EntityNotFoundException("Target Account not found with ID "  + request.getTargetAccountId()));

        // ---------------------------------------------------------------------
        // 4. Prevent self-transfer
        // ---------------------------------------------------------------------
        if (source.getId().equals(target.getId())) {
            throw new IllegalArgumentException("Source and target accounts must be different");
        }

        // ---------------------------------------------------------------------
        // 5. Validate available balance using ledger (source of truth)
        // ---------------------------------------------------------------------
        BigDecimal balance = ledgerService.calculateBalance(source.getId());
        if (balance.compareTo(request.getAmount()) < 0) {
            throw new InsufficientBalanceException("Insufficient balance");
        }

        // ---------------------------------------------------------------------
        // 6. Idempotency check
        // Prevent duplicate processing using reference number
        // ---------------------------------------------------------------------
        if (transactionRepo.existsByReferenceNumber(request.getReferenceNumber())) {
            throw new DedupeException("Duplicate transaction reference");
        }

        // ---------------------------------------------------------------------
        // 7. Create transaction record in PENDING state
        // ---------------------------------------------------------------------
        Transaction transaction = Transaction.builder()
                .user(user)
                .referenceNumber(request.getReferenceNumber())
                .currency(request.getCurrency())
                .amount(request.getAmount())
                .sourceAccount(source)
                .targetAccount(target)
                .status(TransactionStatus.PENDING)
                .build();

        transactionRepo.save(transaction);

        // Audit: transaction creation
        auditService.log(
                user,
                transaction,
                "CREATE_TRANSACTION",
                "TRANSACTION",
                null,
                null,
                ""
        );

        // ---------------------------------------------------------------------
        // 8. Post ledger entries (debit source, credit target)
        // Ledger is the authoritative record of money movement
        // ---------------------------------------------------------------------
        ledgerService.postTransfer(
                transaction,
                source,
                target,
                request.getAmount(),
                request.getCurrency()
        );

        // ---------------------------------------------------------------------
        // 9. Invalidate cached balances
        // Forces next read to recompute from ledger
        // ---------------------------------------------------------------------
        balanceService.deleteBalanceCache(
                source.getId(),
                target.getId()
        );

        // Audit: ledger posting
        auditService.log(
                user,
                transaction,
                "POST_LEDGER",
                "LEDGER",
                null,
                null,
                ""
        );

        // ---------------------------------------------------------------------
        // 10. Mark transaction as COMPLETED
        // Only done after ledger posting succeeds
        // ---------------------------------------------------------------------
        transaction.setStatus(TransactionStatus.COMPLETED);
        transaction = transactionRepo.save(transaction);

        // Audit: transaction completion
        auditService.log(
                user,
                transaction,
                "POST_LEDGER",
                "LEDGER",
                null,
                null,
                ""
        );

        return transaction;
    }
}
