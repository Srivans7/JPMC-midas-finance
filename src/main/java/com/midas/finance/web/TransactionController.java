package com.midas.finance.web;

import com.midas.finance.model.Transaction;
import com.midas.finance.service.TransactionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService service;

    public TransactionController(TransactionService service) {
        this.service = service;
    }

    @GetMapping
    public List<Transaction> all() {
        return service.listAll();
    }

    @PostMapping
    public ResponseEntity<Transaction> create(@RequestBody Transaction tx) {
        Transaction created = service.create(tx);
        return ResponseEntity.created(URI.create("/api/transactions/" + created.getId())).body(created);
    }
}
