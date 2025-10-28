package com.midas.finance.service;

import com.midas.finance.model.Transaction;
import com.midas.finance.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionService {
    private final TransactionRepository repo;

    public TransactionService(TransactionRepository repo) {
        this.repo = repo;
    }

    public Transaction create(Transaction t) {
        return repo.save(t);
    }

    public List<Transaction> listAll() {
        return repo.findAll();
    }
}
