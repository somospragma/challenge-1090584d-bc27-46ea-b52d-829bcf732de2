package com.pragma.transactionservice.service;

import com.pragma.transactionservice.model.Transaction;
import com.pragma.transactionservice.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class TransactionService {
    @Autowired
    private TransactionRepository transactionRepository;

    public Mono<Transaction> processTransaction(Transaction transaction) {
        return transactionRepository.findById(transaction.getIdempotencyKey())
           .switchIfEmpty(transactionRepository.save(transaction));
    }
}