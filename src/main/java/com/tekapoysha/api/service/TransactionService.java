package com.tekapoysha.api.service;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.*;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

@Service
public class TransactionService {

    private final Firestore firestore;

    // Spring Boot automatically injects the Firestore connection we set up earlier!
    public TransactionService(Firestore firestore) {
        this.firestore = firestore;
    }

    // Method to fetch all transactions for a specific user
    public List<Map<String, Object>> getTransactionsByUser(String userId) throws ExecutionException, InterruptedException {
        CollectionReference transactions = firestore.collection("transactions");
        
        // Query Firestore just like we did in Next.js
        Query query = transactions.whereEqualTo("userId", userId);
        ApiFuture<QuerySnapshot> querySnapshot = query.get();

        List<Map<String, Object>> result = new ArrayList<>();
        
        // Loop through the results and format them into a JSON-friendly list
        for (DocumentSnapshot document : querySnapshot.get().getDocuments()) {
            Map<String, Object> docData = document.getData();
            docData.put("id", document.getId()); // Attach the Firebase Document ID
            result.add(docData);
        }
        
        return result;
    }
}