package icecream.icecream.config;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import org.springframework.core.io.ClassPathResource;

import java.io.IOException;
import java.io.InputStream;

public class FirebaseConfig {
    public FirebaseConfig() {
        try {
            ClassPathResource resource = new ClassPathResource("config/icecream-86294-firebase-adminsdk-fbsvc-4f0c898a4e.json");
            InputStream inputStream = resource.getInputStream();

            GoogleCredentials credentials = GoogleCredentials.fromStream(inputStream);
            FirebaseOptions options = FirebaseOptions.builder()
                    .setCredentials(credentials)
                    .setDatabaseUrl("https://icecream-86294-default-rtdb.asia-southeast1.firebasedatabase.app/")
                    .build();
            if (FirebaseApp.getApps().isEmpty()) {
                FirebaseApp.initializeApp(options);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
