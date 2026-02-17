package com.noj.pitaka_ws.repository;

import com.noj.pitaka_ws.model.entity.Audit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IAuditRepo extends JpaRepository<Audit, Long> {
}
