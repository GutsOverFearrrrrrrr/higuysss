package com.FraudSystem.Service;

import com.FraudSystem.model.Transaction;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;
import com.FraudSystem.service.FraudService;
import static org.junit.jupiter.api.Assertions.*;

public class FraudServiceTest {

    private FraudService service = new FraudService();

    @Test
    void testHighAmount() {
        Transaction tx = new Transaction();
        tx.setAmount(60000);
        tx.setTimestamp(LocalDateTime.now());

        String result = service.detectFraud(tx, List.of());

        assertEquals("SUSPICIOUS", result);
    }

    @Test
    void testMultipleTransactions() {
        Transaction oldTx = new Transaction();
        oldTx.setTimestamp(LocalDateTime.now());

        Transaction newTx = new Transaction();
        newTx.setTimestamp(LocalDateTime.now());

        String result = service.detectFraud(newTx, List.of(oldTx, oldTx, oldTx, oldTx));

        assertEquals("FRAUD", result);
    }

    @Test
    void testNewDeviceHighAmount() {
        Transaction oldTx = new Transaction();
        oldTx.setDeviceId("mobile1");
        oldTx.setTimestamp(LocalDateTime.now());
        Transaction newTx = new Transaction();
        newTx.setDeviceId("mobile2");
        newTx.setAmount(40000);
        newTx.setTimestamp(LocalDateTime.now());

        String result = service.detectFraud(newTx, List.of(oldTx));

        assertEquals("SUSPICIOUS", result);
    }

    @Test
    void testLegitTransaction() {
        Transaction tx = new Transaction();
        tx.setAmount(1000);
        tx.setTimestamp(LocalDateTime.now());

        String result = service.detectFraud(tx, List.of());

        assertEquals("LEGIT", result);
    }
}
