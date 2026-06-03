package com.pragma.transactionservice;

import com.pragma.transactionservice.controller.TransactionController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import reactor.test.StepVerifier;

@SpringBootTest
public class TransactionControllerTest {
    @Autowired
    private TransactionController transactionController;

    @Test
    public void testProcessTransaction() {
        Transaction transaction = new Transaction();
        // Configurar la transacción
        StepVerifier.create(transactionController.processTransaction(transaction))
           .expectNextMatches(responseEntity -> responseEntity.getStatusCode() == HttpStatus.OK)
           .verifyComplete();
    }
}