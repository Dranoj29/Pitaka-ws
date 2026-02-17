package com.noj.pitaka_ws.service.impl;

import com.noj.pitaka_ws.model.entity.Audit;
import com.noj.pitaka_ws.model.entity.Transaction;
import com.noj.pitaka_ws.model.entity.User;
import com.noj.pitaka_ws.repository.IAuditRepo;
import com.noj.pitaka_ws.service.IAuditService;
import com.noj.pitaka_ws.util.MapperUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class AuditService implements IAuditService {
    private final IAuditRepo auditRepo;

    @Autowired
    public AuditService(IAuditRepo auditRepo) {
        this.auditRepo = auditRepo;
    }

    @Override
    public void log(
            User actor,
            Transaction transaction,
            String action,
            String entity,
            Object before,
            Object after,
            String ipAddress
    ) {
        auditRepo.save(
                Audit.create(
                        actor,
                        transaction,
                        action,
                        entity,
                        MapperUtil.toJson(before),
                        MapperUtil.toJson(after),
                        ipAddress
                )
        );
    }

}
