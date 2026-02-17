package com.noj.pitaka_ws.service.impl;

import com.noj.pitaka_ws.enums.AccountStatus;
import com.noj.pitaka_ws.enums.AccountType;
import com.noj.pitaka_ws.exception.DedupeException;
import com.noj.pitaka_ws.model.entity.Account;
import com.noj.pitaka_ws.model.entity.User;
import com.noj.pitaka_ws.repository.IAccountRepo;
import com.noj.pitaka_ws.repository.IUserRepo;
import com.noj.pitaka_ws.service.IAccountService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AccountService implements IAccountService {

    private final IAccountRepo accountRepo;
    private final IUserRepo userRepo;


    @Autowired
    public AccountService(IAccountRepo accountRepo, IUserRepo userRepo) {
        this.accountRepo = accountRepo;
        this.userRepo = userRepo;
    }

    @Override
    public Account createAccount(long userId, AccountType accountType){

        User user = userRepo.findById(userId)
                .orElseThrow(()->new EntityNotFoundException("Invalid User id"));

        var dedupeAccount = accountRepo.findByUserIdAndAccountType(userId, accountType);
        if(dedupeAccount.isPresent()){
            throw new DedupeException("Account already exist");
        }

        Account account = new Account();
        account.setStatus(AccountStatus.ACTIVE);
        account.setUser(user);
        account.setAccountType(accountType);
        return accountRepo.save(account);
    }

    @Override
    public Optional<Account> findById(long id){
        return accountRepo.findById(id);
    }

    @Override
    public Optional<Account> findByIdForUpdate(long id){
        return accountRepo.findByIdForUpdate(id);
    }

    @Override
    public Page<Account> findAll(Pageable pageable){
        return accountRepo.findAll(pageable);
    }

}
