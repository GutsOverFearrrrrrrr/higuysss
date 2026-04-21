package com.FraudSystem.service;

import org.springframework.stereotype.Service;
import com.FraudSystem.model.Transaction;

import java.time.Duration;
import java.util.List;

@Service
public class FraudService {

    public String detectFraud(Transaction tx, List<Transaction> recentTxs) {

        if (tx.getAmount() > 50000) {
            return "SUSPICIOUS";
        }

        long count = recentTxs.stream()
                .filter(t -> Duration.between(t.getTimestamp(), tx.getTimestamp()).toSeconds() < 60)
                .count();

        if (count > 3) {
            return "FRAUD";
        }

        boolean newDevice = recentTxs.stream()
                .noneMatch(t -> t.getDeviceId().equals(tx.getDeviceId()));

        if (newDevice && tx.getAmount() > 30000) {
            return "SUSPICIOUS";
        }

        return "LEGIT";
    }
}
