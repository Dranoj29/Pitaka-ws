package com.noj.pitaka_ws.controller.impl;

import com.noj.pitaka_ws.controller.IAccountController;
import com.noj.pitaka_ws.exception.DedupeException;
import com.noj.pitaka_ws.model.entity.Account;
import com.noj.pitaka_ws.model.request.AccountRequest;
import com.noj.pitaka_ws.model.response.AccountResponse;
import com.noj.pitaka_ws.model.response.DefaultResponse;
import com.noj.pitaka_ws.model.response.ResponseBody;
import com.noj.pitaka_ws.service.IAccountService;
import com.noj.pitaka_ws.service.IBalanceService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;

@RestController
@RequestMapping("v1/account")
public class AccountController implements IAccountController {

    private final IAccountService accountService;
    private final IBalanceService balanceService;

    @Autowired
    public AccountController(IAccountService accountService, IBalanceService balanceService) {
        this.accountService = accountService;
        this.balanceService = balanceService;
    }

    @PostMapping
    @Override
    public ResponseEntity<DefaultResponse> createAccount(@RequestBody AccountRequest request){
        try {
            Account account = accountService.createAccount(request.getUserId(), request.getAccountType());
            return ResponseEntity.ok(
                    new ResponseBody(
                            "Account successfully created.",
                            new AccountResponse(account)
                    )
            );
        }catch (EntityNotFoundException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new DefaultResponse(e.getMessage()));
        }catch (DedupeException e){
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(new DefaultResponse(e.getMessage()));
        }
    }

    @GetMapping("/{accountId}")
    @Override
    public ResponseEntity<DefaultResponse> findById(long accountId){
        var account = accountService.findById(accountId);
        return account.<ResponseEntity<DefaultResponse>>map(value -> ResponseEntity.ok(
                new ResponseBody(
                        "Account found",
                        new AccountResponse(value)
                )
        )).orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                new DefaultResponse(
                        "Account not found"
                )
        ));
    }

    @GetMapping("/{accountId}/balance")
    @Override
    public ResponseEntity<DefaultResponse> getBalance(long accountId){
        try {
            var balance = balanceService.getBalance(accountId);
            return ResponseEntity.ok(
                    new ResponseBody(
                            "Successfully get balance",
                            Collections.singletonMap("balance", balance)
                    )
            );
        } catch (Exception e){
            return ResponseEntity.internalServerError()
                    .body(new DefaultResponse("Unexpected error occurred: "+ e.getMessage()));
        }

    }
}
