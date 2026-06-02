package com.tekapoysha.api.config;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.cloud.FirestoreClient;
import com.google.cloud.firestore.Firestore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.io.FileInputStream;
import java.io.IOException;

@Configuration
public class FirebaseConfig {

    @Value("${firebase.config-path}")
    private String configPath;

    // 1. Create the FirebaseApp Bean FIRST
    @Bean
    public FirebaseApp firebaseApp() throws IOException {
        // If it's already initialized, just return it (prevents hot-reload errors)
        if (!FirebaseApp.getApps().isEmpty()) {
            return FirebaseApp.getInstance();
        }

        FileInputStream serviceAccount = new FileInputStream(configPath);

        FirebaseOptions options = FirebaseOptions.builder()
                .setCredentials(GoogleCredentials.fromStream(serviceAccount))
                .build();

        FirebaseApp app = FirebaseApp.initializeApp(options);
        System.out.println("🔥🔥 Firebase Admin SDK successfully initialized! 🔥🔥");
        return app;
    }

    // 2. Pass the FirebaseApp Bean to ensure order of execution
    @Bean
    public Firestore getFirestore(FirebaseApp firebaseApp) {
        // This will only run AFTER firebaseApp() is successful
        return FirestoreClient.getFirestore(firebaseApp);
    }
}