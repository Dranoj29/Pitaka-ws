package com.noj.pitaka_ws.repository;

import com.noj.pitaka_ws.model.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ITransactionRepo extends JpaRepository<Transaction, Long> {

    boolean existsByReferenceNumber(String referenceNumber);
}
