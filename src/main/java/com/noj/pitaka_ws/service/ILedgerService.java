package com.noj.pitaka_ws.service;

import com.noj.pitaka_ws.model.entity.Account;
import com.noj.pitaka_ws.model.entity.Transaction;

import java.math.BigDecimal;

public interface ILedgerService {


    void postTransfer(
            Transaction trasaction,
            Account source,
            Account target,
            BigDecimal amount,
            String currency
    );

    BigDecimal calculateBalance(long accountId);
}
