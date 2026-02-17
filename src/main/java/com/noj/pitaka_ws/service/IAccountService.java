package com.noj.pitaka_ws.service;

import com.noj.pitaka_ws.enums.AccountType;
import com.noj.pitaka_ws.model.entity.Account;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface IAccountService {
    Account createAccount(long userId, AccountType accountType);

    Optional<Account> findById(long id);

    Optional<Account> findByIdForUpdate(long id);

    Page<Account> findAll(Pageable pageable);
}
