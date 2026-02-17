package com.noj.pitaka_ws.model.response;

import com.noj.pitaka_ws.enums.AccountStatus;
import com.noj.pitaka_ws.enums.AccountType;
import com.noj.pitaka_ws.model.entity.Account;

import java.time.LocalDateTime;

public class AccountResponse {

    private long userId;
    private AccountType accountType;
    private AccountStatus status;
    private LocalDateTime createAt;

    public AccountResponse() {
    }

    public AccountResponse(Account account) {
        this.userId = account.getUser().getId();
        this.accountType = account.getAccountType();
        this.status = account.getStatus();
        this.createAt = account.getCreateAt();
    }

    public long getUserId() {
        return userId;
    }

    public void setUserId(long userId) {
        this.userId = userId;
    }

    public AccountType getAccountType() {
        return accountType;
    }

    public void setAccountType(AccountType accountType) {
        this.accountType = accountType;
    }

    public AccountStatus getStatus() {
        return status;
    }

    public void setStatus(AccountStatus status) {
        this.status = status;
    }

    public LocalDateTime getCreateAt() {
        return createAt;
    }

    public void setCreateAt(LocalDateTime createAt) {
        this.createAt = createAt;
    }
}
