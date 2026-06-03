package com.pragma.transactionservice.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Table("transactions")
public class Transaction {
    @Id
    private String idempotencyKey;
    private String channel;
    private String operationNumber;
    // Otros atributos y métodos getters/setters
}