package com.noj.pitaka_ws.service;

import java.math.BigDecimal;

public interface IBalanceService {
    BigDecimal getBalance(Long accountId);

    void deleteBalanceCache(Long sourceId, Long targetId);
}
