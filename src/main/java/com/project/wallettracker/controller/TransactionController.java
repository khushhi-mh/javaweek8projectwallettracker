package com.project.wallettracker.controller;

import com.project.wallettracker.entity.Transaction;
import com.project.wallettracker.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @PostMapping
    public Transaction create(@RequestBody Transaction t) {
        transactionService.saveTransaction(t);
        return t;
    }

    @GetMapping
    public List<Transaction> getAll() {
        return transactionService.getAll();
    }

    @GetMapping("/id/{id}")
    public Transaction getById(@PathVariable String id) {
        return transactionService.getById(id).orElse(null);
    }

    @DeleteMapping("/id/{id}")
    public String delete(@PathVariable String id) {
        transactionService.deleteById(id);
        return "Transaction deleted successfully";
    }

    @PutMapping("/id/{id}")
    public Transaction update(@RequestBody Transaction newT, @PathVariable String id) {

        Transaction old = transactionService.getById(id).orElse(null);

        if (old != null) {
            old.setType(newT.getType() != null && !newT.getType().equals("") ? newT.getType() : old.getType());

            old.setAmount(newT.getAmount() != 0 ? newT.getAmount() : old.getAmount());

            old.setDescription(newT.getDescription() != null && !newT.getDescription().equals("") ? newT.getDescription() : old.getDescription());

            old.setDate(newT.getDate() != null && !newT.getDate().equals("") ? newT.getDate() : old.getDate());
        }

        transactionService.saveTransaction(old);
        return old;
    }
}