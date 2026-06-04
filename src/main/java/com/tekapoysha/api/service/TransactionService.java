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

    public TransactionService(Firestore firestore) {
        this.firestore = firestore;
    }

    public List<Map<String, Object>> getTransactionsByUser(String userId) throws ExecutionException, InterruptedException {
        CollectionReference transactions = firestore.collection("transactions");
        Query query = transactions.whereEqualTo("userId", userId);
        ApiFuture<QuerySnapshot> querySnapshot = query.get();

        List<Map<String, Object>> result = new ArrayList<>();
        
        for (DocumentSnapshot document : querySnapshot.get().getDocuments()) {
            Map<String, Object> docData = document.getData();
            docData.put("id", document.getId());
            result.add(docData);
        }
        
        return result;
    }

    // NEW METHOD: Saves the transaction map directly to Firestore
    public String saveTransaction(Map<String, Object> transactionData) throws ExecutionException, InterruptedException {
        CollectionReference transactions = firestore.collection("transactions");
        ApiFuture<DocumentReference> addedDocRef = transactions.add(transactionData);
        return addedDocRef.get().getId(); // Returns the generated Firebase ID
    }

    // --- NEW: Update an existing transaction ---
    public String updateTransaction(String documentId, Map<String, Object> updateData) throws ExecutionException, InterruptedException {
        DocumentReference docRef = firestore.collection("transactions").document(documentId);
        
        // Remove the 'id' from the map if it exists, so we don't accidentally save it as a database field
        updateData.remove("id"); 
        
        ApiFuture<WriteResult> result = docRef.update(updateData);
        return result.get().getUpdateTime().toString(); // Returns the timestamp of when it was updated
    }

    // --- NEW: Delete a transaction ---
    public String deleteTransaction(String documentId) throws ExecutionException, InterruptedException {
        DocumentReference docRef = firestore.collection("transactions").document(documentId);
        ApiFuture<WriteResult> result = docRef.delete();
        return "Document with ID " + documentId + " has been successfully deleted.";
    }
}