# AmorTutor Architecture Document

## System Overview
```mermaid
graph TD
    A[Android Client] --> B[Firebase Auth]
    A --> C[Firestore Database]
    A --> D[Cloud Storage]
    A --> E[AdMob]
```

## Component Architecture
### Frontend Components
- **MainActivity**: Entry point with profile list
- **ProfileAdapter**: Connects Firestore to RecyclerView
- **Profile Model**: Data structure for pets/plants

### Backend Services
- **Firebase Authentication**: User management
- **Cloud Firestore**: Profile and task storage
- **Cloud Storage**: Photo storage

## Data Flow
1. User authenticates (Firebase Auth)
2. App loads profiles (Firestore query)
3. User adds new profile (Firestore write)
4. Photos are uploaded (Cloud Storage)

## Technology Stack
| Layer        | Technology       |
|--------------|------------------|
| Frontend     | Android (Java)   |
| UI Framework | Material Design 3|
| Database     | Firestore        |
| Auth         | Firebase Auth    |
| Storage      | Cloud Storage    |
| Analytics    | Firebase Analytics|

## Firebase Structure
```plaintext
/users/{userId}
  /profiles/{profileId}
    - name: string
    - type: string
    - avatarUrl: string
    - nextTask: string
    - nextReminder: timestamp
```
