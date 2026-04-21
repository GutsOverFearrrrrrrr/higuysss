package com.FraudSystem.Service;

import com.FraudSystem.model.Transaction;
import com.FraudSystem.repository.TransactionRepository;
import org.junit.jupiter.api.Test;
import com.FraudSystem.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class TransactionServiceTest {

    @Autowired
    private TransactionService service;

    @Autowired
    private TransactionRepository repo;

    @Test
    void testAddTransaction() {

        Transaction tx = new Transaction();
        tx.setUserId(1L);
        tx.setAmount(70000);
        tx.setLocation("India");
        tx.setDeviceId("mobile1");

        Transaction saved = service.addTransaction(tx);

        assertNotNull(saved.getId());
        assertEquals("SUSPICIOUS", saved.getStatus());
    }
}