package com.tekapoysha.api.service;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.*;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

@Service
public class UniversalModuleService {

    private final Firestore firestore;

    public UniversalModuleService(Firestore firestore) {
        this.firestore = firestore;
    }

    // 1. READ any collection for a user
    public List<Map<String, Object>> getRecords(String collectionName, String userId) throws ExecutionException, InterruptedException {
        CollectionReference collection = firestore.collection(collectionName);
        Query query = collection.whereEqualTo("userId", userId);
        ApiFuture<QuerySnapshot> querySnapshot = query.get();

        List<Map<String, Object>> result = new ArrayList<>();
        for (DocumentSnapshot document : querySnapshot.get().getDocuments()) {
            Map<String, Object> docData = document.getData();
            docData.put("id", document.getId());
            result.add(docData);
        }
        return result;
    }

    // 2. CREATE a record in any collection
    public String addRecord(String collectionName, Map<String, Object> data) throws ExecutionException, InterruptedException {
        ApiFuture<DocumentReference> addedDocRef = firestore.collection(collectionName).add(data);
        return addedDocRef.get().getId();
    }

    // 3. UPDATE a record in any collection
    public void updateRecord(String collectionName, String documentId, Map<String, Object> updateData) throws ExecutionException, InterruptedException {
        updateData.remove("id"); // Prevent saving the ID string into the DB field
        firestore.collection(collectionName).document(documentId).update(updateData);
    }

    // 4. DELETE a record from any collection
    public void deleteRecord(String collectionName, String documentId) throws ExecutionException, InterruptedException {
        firestore.collection(collectionName).document(documentId).delete();
    }
}