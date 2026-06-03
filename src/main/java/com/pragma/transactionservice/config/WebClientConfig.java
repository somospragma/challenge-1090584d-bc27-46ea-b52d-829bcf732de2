package com.pragma.transactionservice.controller;

import com.pragma.transactionservice.model.Transaction;
import com.pragma.transactionservice.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/transactions")
public class TransactionController {
    @Autowired
    private TransactionService transactionService;

    @PostMapping
    public Mono<ResponseEntity<Transaction>> processTransaction(@RequestBody Transaction transaction) {
        return transactionService.processTransaction(transaction)
           .map(ResponseEntity::ok)
           .defaultIfEmpty(ResponseEntity.status(HttpStatus.CONFLICT).build());
    }
}