package com.noj.pitaka_ws.model.entity;

import com.noj.pitaka_ws.enums.LedgerDirection;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table
public class Ledger {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "account_id", updatable = false)
    private Account account;

    @ManyToOne
    @JoinColumn(name = "transaction_id", updatable = false)
    private Transaction transaction;

    @Enumerated(EnumType.STRING)
    @Column(name = "direction", length = 10, nullable = false, updatable = false)
    private LedgerDirection direction;

    @Column(name = "amount", updatable = false)
    private BigDecimal amount;

    @Column(name = "currency", length = 3, nullable = false, updatable = false)
    private String currency;

    @Column(name = "create_at", updatable = false)
    @CreationTimestamp
    private LocalDateTime createAt;

    protected Ledger() {}

    /* =======================
       Factory method
       ======================= */

    public static Ledger create(
            Account account,
            Transaction transaction,
            LedgerDirection direction,
            BigDecimal amount,
            String currency
    ) {
        validate(account, transaction, direction, amount, currency);

        Ledger ledger = new Ledger(); // ← ONLY place where new is allowed
        ledger.account = account;
        ledger.transaction = transaction;
        ledger.direction = direction;
        ledger.amount = amount;
        ledger.currency = currency;

        return ledger;
    }

    private static void validate(
            Account account,
            Transaction transaction,
            LedgerDirection direction,
            BigDecimal amount,
            String currency
    ) {
        if (account == null) {
            throw new IllegalArgumentException("Account is required");
        }
        if (transaction == null) {
            throw new IllegalArgumentException("Transaction is required");
        }
        if (direction == null) {
            throw new IllegalArgumentException("Direction is required");
        }
        if (amount == null || amount.signum() <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        if (currency == null || currency.length() != 3) {
            throw new IllegalArgumentException("Currency must be ISO-4217");
        }
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Account getAccount() {
        return account;
    }

    public void setAccount(Account account) {
        this.account = account;
    }

    public Transaction getTransaction() {
        return transaction;
    }

    public void setTransaction(Transaction transaction) {
        this.transaction = transaction;
    }

    public LedgerDirection getDirection() {
        return direction;
    }

    public void setDirection(LedgerDirection direction) {
        this.direction = direction;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public LocalDateTime getCreateAt() {
        return createAt;
    }

    public void setCreateAt(LocalDateTime createAt) {
        this.createAt = createAt;
    }
}
