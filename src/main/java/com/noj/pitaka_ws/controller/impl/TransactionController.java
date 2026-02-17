package com.noj.pitaka_ws.controller.impl;

import com.noj.pitaka_ws.controller.ITransactionController;
import com.noj.pitaka_ws.exception.DedupeException;
import com.noj.pitaka_ws.exception.InsufficientBalanceException;
import com.noj.pitaka_ws.model.request.TransactionRequest;
import com.noj.pitaka_ws.model.response.DefaultResponse;
import com.noj.pitaka_ws.model.response.ResponseBody;
import com.noj.pitaka_ws.service.ITransactionService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("v1/transaction")
public class TransactionController implements ITransactionController {

    private final ITransactionService transactionService;

    @Autowired
    public TransactionController(ITransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping
    @Override
    public ResponseEntity<DefaultResponse> processTransaction(@RequestBody TransactionRequest request){
        try {
            var transaction = transactionService.processTransaction(request);
            return ResponseEntity.ok(
                    new ResponseBody("Transaction Successfully processed", transaction)
            );
        }catch (EntityNotFoundException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ResponseBody(e.getMessage()));
        }catch (InsufficientBalanceException | IllegalArgumentException e){
            return ResponseEntity.unprocessableContent(
            ).body(new ResponseBody(e.getMessage()));
        }catch (DedupeException e){
            return ResponseEntity.status(HttpStatus.CONFLICT).body(new ResponseBody(e.getMessage()));
        }
    }
}
