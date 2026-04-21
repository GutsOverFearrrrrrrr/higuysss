package com.FraudSystem.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.FraudSystem.model.Transaction;
import com.FraudSystem.repository.TransactionRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository repo;

    @Autowired
    private FraudService fraudService;

    public Transaction addTransaction(Transaction tx) {

        tx.setTimestamp(LocalDateTime.now());

        List<Transaction> recent = repo.findByUserId(tx.getUserId());

        String status = fraudService.detectFraud(tx, recent);
        tx.setStatus(status);

        return repo.save(tx);
    }

    public List<Transaction> getUserTransactions(Long userId) {
        return repo.findByUserId(userId);
    }
    public Transaction updateStatus(Long id, String status) {
        Transaction tx = repo.findById(id).orElseThrow();
        tx.setStatus(status);
        return repo.save(tx);
    }

    public List<Transaction> getFraudTransactions() {
        return repo.findAll()
                .stream()
                .filter(t -> !t.getStatus().equals("LEGIT"))
                .toList();
    }
}