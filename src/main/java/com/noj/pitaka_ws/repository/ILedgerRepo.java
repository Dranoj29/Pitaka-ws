package com.noj.pitaka_ws.repository;

import com.noj.pitaka_ws.model.entity.Ledger;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;

public interface ILedgerRepo extends JpaRepository<Ledger, Long> {

    @Query("""
    SELECT COALESCE(
       SUM(CASE
            WHEN l.direction = 'CREDIT' THEN l.amount
            ELSE -l.amount
           END), 0)
    FROM Ledger l
    WHERE l.account.id = :accountId
    """)
    BigDecimal calculateBalance(Long accountId);
}
