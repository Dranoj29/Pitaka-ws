package com.noj.pitaka_ws.service;

import com.noj.pitaka_ws.model.entity.Transaction;
import com.noj.pitaka_ws.model.request.TransactionRequest;
import org.springframework.transaction.annotation.Transactional;

public interface ITransactionService {

    @Transactional
    Transaction processTransaction(TransactionRequest request);
}
