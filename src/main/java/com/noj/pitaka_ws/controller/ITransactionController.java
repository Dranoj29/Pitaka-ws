package com.noj.pitaka_ws.controller;

import com.noj.pitaka_ws.model.request.TransactionRequest;
import com.noj.pitaka_ws.model.response.DefaultResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Tag(name = "Transaction")
public interface ITransactionController {
    @PostMapping
    ResponseEntity<DefaultResponse> processTransaction(@RequestBody TransactionRequest request);
}
