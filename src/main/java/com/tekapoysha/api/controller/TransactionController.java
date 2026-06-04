package com.tekapoysha.api.controller;

import com.tekapoysha.api.service.TransactionService;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

@RestController
@RequestMapping("/api/transactions")
@CrossOrigin(origins = "http://localhost:3000") 
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @GetMapping("/user/{userId}")
    public List<Map<String, Object>> getUserTransactions(@PathVariable String userId) {
        try {
            return transactionService.getTransactionsByUser(userId);
        } catch (ExecutionException | InterruptedException e) {
            e.printStackTrace();
            return null;
        }
    }

    // NEW ENDPOINT: Listens for POST requests to save new records
    @PostMapping("/add")
    public Map<String, String> addTransaction(@RequestBody Map<String, Object> transactionData) {
        Map<String, String> response = new HashMap<>();
        try {
            String newDocId = transactionService.saveTransaction(transactionData);
            response.put("status", "success");
            response.put("id", newDocId);
            return response;
        } catch (ExecutionException | InterruptedException e) {
            e.printStackTrace();
            response.put("status", "error");
            response.put("message", e.getMessage());
            return response;
        }
    }

    // --- NEW: Endpoint to Update a record ---
    @PutMapping("/update/{id}")
    public Map<String, String> updateTransaction(@PathVariable String id, @RequestBody Map<String, Object> updateData) {
        Map<String, String> response = new HashMap<>();
        try {
            transactionService.updateTransaction(id, updateData);
            response.put("status", "success");
            response.put("message", "Transaction updated successfully");
            return response;
        } catch (ExecutionException | InterruptedException e) {
            e.printStackTrace();
            response.put("status", "error");
            response.put("message", e.getMessage());
            return response;
        }
    }

    // --- NEW: Endpoint to Delete a record ---
    @DeleteMapping("/delete/{id}")
    public Map<String, String> deleteTransaction(@PathVariable String id) {
        Map<String, String> response = new HashMap<>();
        try {
            transactionService.deleteTransaction(id);
            response.put("status", "success");
            response.put("message", "Transaction deleted successfully");
            return response;
        } catch (ExecutionException | InterruptedException e) {
            e.printStackTrace();
            response.put("status", "error");
            response.put("message", e.getMessage());
            return response;
        }
    }
}