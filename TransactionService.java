package com.example.financialtracker.service;

import com.example.financialtracker.model.Transaction;
import com.example.financialtracker.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TransactionService {

    private final TransactionRepository repository;

    public TransactionService(TransactionRepository repository) {
        this.repository = repository;
    }

    public List<Transaction> getAllTransactions() {
        return repository.findAll();
    }

    public Optional<Transaction> getTransactionById(Long id) {
        return repository.findById(id);
    }

    public Transaction createTransaction(Transaction transaction) {
        return repository.save(transaction);
    }

    public Transaction updateTransaction(Long id, Transaction transaction) {
        return repository.findById(id).map(existing -> {
            existing.setAmount(transaction.getAmount());
            existing.setCategory(transaction.getCategory());
            existing.setDescription(transaction.getDescription());
            existing.setDate(transaction.getDate());
            return repository.save(existing);
        }).orElse(null);
    }

    public void deleteTransaction(Long id) {
        repository.deleteById(id);
    }
}
