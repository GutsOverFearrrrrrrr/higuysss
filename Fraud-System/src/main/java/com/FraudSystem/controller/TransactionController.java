package com.FraudSystem.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.FraudSystem.model.Transaction;
import com.FraudSystem.service.TransactionService;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class TransactionController {

    @Autowired
    private TransactionService service;

    @PostMapping("/transaction")
    public Transaction addTransaction(@RequestBody Transaction tx) {
        return service.addTransaction(tx);
    }

    @GetMapping("/transactions/{userId}")
    public List<Transaction> getTransactions(@PathVariable Long userId) {
        return service.getUserTransactions(userId);
    }
    @PutMapping("/transaction/{id}/status")
    public Transaction updateStatus(@PathVariable Long id, @RequestParam String status) {
        return service.updateStatus(id, status);
    }
    @GetMapping("/fraud")
    public List<Transaction> getFraudTransactions() {
        return service.getFraudTransactions();
    }
}

