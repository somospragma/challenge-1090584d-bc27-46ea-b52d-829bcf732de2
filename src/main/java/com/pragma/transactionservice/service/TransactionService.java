package com.pragma.transactionservice.repository;

import com.pragma.transactionservice.model.Transaction;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import reactor.core.publisher.Mono;

public interface TransactionRepository extends R2dbcRepository<Transaction, String> {
    Mono<Transaction> findByIdempotencyKey(String idempotencyKey);
}