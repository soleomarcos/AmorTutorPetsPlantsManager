# AmorTutor Architecture v2

## Enhanced Component Diagram
```mermaid
graph LR
    A[Android App] --> B[Firebase Auth]
    A --> C[Firestore]
    A --> D[Storage]
    A --> E[AdMob]
    C --> F[(Profiles)]
    C --> G[(Tasks)]
    D --> H[(Pet Images)]
```

## Updated Data Models
```java
// Profile model
class Profile {
    String userId;
    String name;
    String type; // "DOG", "CAT", "PLANT"
    String avatarUrl;
    List<Task> tasks;
    Timestamp createdDate;
}

// Task model
class Task {
    String description;
    String frequency; // "DAILY", "WEEKLY"
    Timestamp dueDate;
    boolean completed;
}
```

## Security Rules
```javascript
// Firestore rules
match /users/{userId} {
    allow read, write: if request.auth != null && request.auth.uid == userId;
}

// Storage rules
match /{userId}/{allPaths=**} {
    allow read, write: if request.auth != null && request.auth.uid == userId;
}
```

## Performance Optimization
- **Firestore**: Indexes on userId and createdDate
- **Storage**: Compress images to max 1024x1024 resolution
- **Offline**: Enable persistence for Firestore
- **Caching**: Glide for image loading with disk cache
