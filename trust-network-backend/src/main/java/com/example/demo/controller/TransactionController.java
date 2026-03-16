package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Transaction;
import com.example.demo.service.TransactionService;

import java.util.List;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @PostMapping
    public Transaction createTransaction(@RequestBody Transaction transaction) {
        return transactionService.createTransaction(transaction);
    }

    @GetMapping("/sender/{id}")
    public List<Transaction> getTransactionsBySender(@PathVariable Long id) {
        return transactionService.getTransactionsBySender(id);
    }

    @GetMapping("/receiver/{id}")
    public List<Transaction> getTransactionsByReceiver(@PathVariable Long id) {
        return transactionService.getTransactionsByReceiver(id);
    }
}