# Android Assignment – Firebase Crashlytics Integration

##  Project Overview

This project demonstrates the integration of **Firebase Crashlytics** into an Android application using Kotlin, Jetpack Compose and the MVVM architecture.

The application allows users to test fatal and non-fatal errors and monitor crash reports through the Firebase Crashlytics dashboard.

##  Features Implemented

### 1. Firebase Crashlytics Integration
- Integrated Firebase Crashlytics into the Android application.
- Enabled Crashlytics data collection.
- Configured custom keys to provide additional information in crash reports.

### 2. Fatal Crash Handling
- Implemented a button/action to trigger a fatal crash.
- Used an uncaught `NullPointerException` for testing.
- Added custom keys:
  - `screen_name`
  - `exception_type`
  - `test_scenario`
- Verified that the crash report can be sent to Firebase Crashlytics after reopening the application.

### 3. Non-Fatal Error Handling
- Implemented non-fatal exception recording.
- Used `recordException()` to send exceptions to Firebase Crashlytics.
- Ensured that the application continues running after recording a non-fatal error.
- Added custom keys for debugging and tracking.

##  Architecture

The project follows the **MVVM (Model-View-ViewModel)** architecture.

```text
com.example.assignment
│
├── model
│   └── CrashlyticsManager.kt
│
├── viewmodel
│   └── CrashlyticsViewModel.kt
│
├── view
│   └── CrashlyticsScreen.kt
│
├── MainActivity.kt
│
└── res
    ├── drawable
    └── values
```

### Component Responsibilities

**CrashlyticsManager (Model)**
- Manages Firebase Crashlytics operations.
- Records non-fatal exceptions.
- Sets custom keys for crash reports.

**CrashlyticsViewModel**
- Handles fatal and non-fatal crash actions.
- Connects the UI with CrashlyticsManager.

**CrashlyticsScreen**
- Created a Crashlytics screen with a user-friendly interface.
- Added separate actions/buttons to trigger fatal and non-fatal errors.
- Connected UI interactions with CrashlyticsViewModel.
- Used the screen to test and demonstrate Firebase Crashlytics functionality.

**MainActivity**
- Handles the application screen and user interactions.

##  Technologies Used

- Kotlin
- Android Studio
- Firebase Crashlytics
- Firebase
- MVVM Architecture
- Gradle

##  Testing

The following scenarios were implemented for testing:

| Test Scenario | Expected Result |
|---|---|
| Launch Application 
| Trigger Non-Fatal Error | Exception recorded; app continues running |
| Trigger Fatal Crash | Application crashes |
| Reopen Application | Fatal crash report uploaded when possible |
| Check Firebase Dashboard | Crash reports and custom keys available |

##  Firebase Crashlytics Dashboard

Firebase Crashlytics helps developers:
- Monitor application crashes.
- Track non-fatal exceptions.
- Identify affected app versions and devices.
- Analyze custom keys and crash details.
- Improve application stability.

---

**Project Name:** Android Assignment  
**Package Name:** `com.example.assignment`  
**Language:** Kotlin  
**Platform:** Android
**Third-Party Libraries:** Firebase Crashlytics and AndroidX Lifecycle ViewModel.


## Application Screenshots

### Crashlytics Screen

<img width="351" height="746" alt="image" src="https://github.com/user-attachments/assets/e399f58f-7be5-4b1c-8e53-2789dcda491b" />

### Firebase Crashlytics Dashboard

<img width="1807" height="827" alt="image" src="https://github.com/user-attachments/assets/a14f8b7b-03de-416c-a58f-e78f179d7785" />
<img width="1502" height="752" alt="image" src="https://github.com/user-attachments/assets/760fcc05-f967-422d-a980-fa0616f4fd21" />
<img width="1493" height="815" alt="image" src="https://github.com/user-attachments/assets/21c14dec-5a5f-40c2-bf4b-b270b9b080fc" />

## Download APK

The latest debug APK is available named - app-debug.apk : 

To test the application:
1. Download the APK.
2. Install it on an Android device.
3. Launch the application and explore the Crashlytics functionality.
