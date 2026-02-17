package com.noj.pitaka_ws.controller;

import com.noj.pitaka_ws.model.request.AccountRequest;
import com.noj.pitaka_ws.model.response.DefaultResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Tag(name = "Account")
public interface IAccountController {
    @PostMapping
    ResponseEntity<DefaultResponse> createAccount(@RequestBody AccountRequest request);

    @GetMapping("/{accountId}")
    ResponseEntity<DefaultResponse> findById(long accountId);

    @GetMapping("/{accountId}/balance")
    ResponseEntity<DefaultResponse> getBalance(long accountId);
}
