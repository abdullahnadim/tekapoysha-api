package com.tekapoysha.api.controller;

import com.tekapoysha.api.service.TransactionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

@RestController
@RequestMapping("/api/transactions")
@CrossOrigin(origins = "http://localhost:3000") // CRITICAL: This allows Next.js to talk to Spring Boot!
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    // When someone visits GET /api/transactions/user/{userId}
    @GetMapping("/user/{userId}")
    public List<Map<String, Object>> getUserTransactions(@PathVariable String userId) {
        try {
            return transactionService.getTransactionsByUser(userId);
        } catch (ExecutionException | InterruptedException e) {
            e.printStackTrace();
            return null; // In a real app, we'd return a proper Error Response here
        }
    }
}