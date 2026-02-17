package com.noj.pitaka_ws.model.request;

import com.noj.pitaka_ws.enums.AccountType;

public class AccountRequest {
    private long userId;
    private AccountType accountType;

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
}
