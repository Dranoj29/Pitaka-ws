package com.noj.pitaka_ws.service.impl;

import com.noj.pitaka_ws.enums.LedgerDirection;
import com.noj.pitaka_ws.model.entity.Account;
import com.noj.pitaka_ws.model.entity.Ledger;
import com.noj.pitaka_ws.model.entity.Transaction;
import com.noj.pitaka_ws.repository.ILedgerRepo;
import com.noj.pitaka_ws.service.ILedgerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class LedgerService implements ILedgerService {

    private final ILedgerRepo ledgerRepo;

    @Autowired
    public LedgerService(ILedgerRepo ledgerRepo) {
        this.ledgerRepo = ledgerRepo;
    }

    @Override
    public void postTransfer(
            Transaction transaction,
            Account source,
            Account target,
            BigDecimal amount,
            String currency
    ) {
        ledgerRepo.save(Ledger.create(source, transaction, LedgerDirection.DEBIT, amount, currency));
        ledgerRepo.save(Ledger.create(target, transaction, LedgerDirection.CREDIT, amount, currency));
    }

    @Override
    public BigDecimal calculateBalance(long accountId){
        return ledgerRepo.calculateBalance(accountId);
    }

}
