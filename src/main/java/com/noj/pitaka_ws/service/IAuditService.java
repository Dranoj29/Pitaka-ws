package com.noj.pitaka_ws.service;

import com.noj.pitaka_ws.model.entity.Transaction;
import com.noj.pitaka_ws.model.entity.User;

public interface IAuditService {
    void log(
            User actor,
            Transaction transaction,
            String action,
            String entity,
            Object before,
            Object after,
            String ipAddress
    );
}
