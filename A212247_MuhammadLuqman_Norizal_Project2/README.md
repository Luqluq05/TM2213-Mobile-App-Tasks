# 🌱 StudySapling

**A212247 · Muhammad Luqman · TM2213 Mobile Programming · Project 2**

StudySapling is a study planner for university students, inspired by *MyStudyLife*. Students organise their tasks, classes and study books, and a virtual sapling grows as they complete their work.

## 🎯 SDG Theme: SDG 4 – Quality Education

Many students struggle to manage deadlines, timetables and learning resources, and good study materials are often hard to find. StudySapling helps by:

- making study habits visible and rewarding through the growing sapling,
- keeping each student's tasks and timetable organised and available offline,
- letting students **share useful study books** on a Community Shelf, so good learning resources reach more people.

## ✨ Features

| Pillar | Feature |
|---|---|
| **Firebase Authentication** | Register / log in with email and password, confirm password, forgot password (reset email), log out |
| **Room Database** | Tasks, classes and My Bookshelf saved on the device per user, so they work offline |
| **Firebase Firestore** | Personal data backed up to the cloud and restored on a new device; shared **Community Shelf** updates in real time |
| **Web API (Open Library)** | Fetches book title, author, cover, pages and publish date from an ISBN using Retrofit |
| **Camera Sensor** | Scans a book's ISBN barcode with the Google ML Kit code scanner |

Other features:
- Add, **edit**, complete and delete tasks with priority and due date
- Weekly class timetable
- Sapling growth (Seed → Mighty Tree) based on completed tasks
- Community Shelf groups identical books and shows how many students recommended each one; tap the count to see who
- Prevents duplicate saves and duplicate recommendations

## 📱 Screens (10)

1. Login / Register
2. Home (dashboard)
3. Tasks
4. Add / Edit Task
5. Task Details
6. Classes (timetable)
7. Progress (sapling growth)
8. Scan Book (camera + API)
9. My Bookshelf (Room)
10. Community Shelf (Firestore)

## 🏗️ Architecture (MVVM + Repository)

```
Screens (Jetpack Compose)
   ↓
StudyViewModel        UI state shared by all screens
   ↓
StudyRepository       decides where data comes from
   ├── Room (StudyDao)          main copy of personal data, offline
   ├── Firebase Firestore       cloud backup + Community Shelf
   ├── Firebase Auth            login
   └── Retrofit (Open Library)  book details
```

## 🛠️ Tech Stack

Kotlin · Jetpack Compose · Material 3 · Navigation Compose · ViewModel · Room · Firebase Authentication · Cloud Firestore · Retrofit + Gson · Coil · Google ML Kit Code Scanner · Kotlin Coroutines

## ⚙️ Setup Instructions

1. Clone the repository:
   ```
   git clone https://github.com/Luqluq05/A212247_MuhammadLuqman_Norizal_Project2.git
   ```
2. Open the folder in **Android Studio** and wait for Gradle sync to finish.
3. Firebase:
   - The project includes `app/google-services.json` for the StudySapling Firebase project.
   - To use your own Firebase project instead, create one at [console.firebase.google.com](https://console.firebase.google.com), add an Android app with package `com.example.a212247_muhammadluqman_norizal_project2`, and replace `app/google-services.json`.
   - Enable **Authentication → Email/Password** and create a **Cloud Firestore** database.
4. Run the app on a device or an emulator **with Google Play services** (required for the barcode scanner).
5. Register an account and start adding tasks. On an emulator without a camera, type an ISBN instead, e.g. `9780140328721`.

## 📚 Resources & Acknowledgements

- [Open Library Books API](https://openlibrary.org/developers/api): free book data, no API key needed
- [Firebase](https://firebase.google.com/docs) Authentication and Cloud Firestore
- [Google ML Kit Code Scanner](https://developers.google.com/ml-kit/vision/barcode-scanning/code-scanner)
- TM2213 lecture notes (Room, Cloud Storage)
- AI assistance (Claude) was used to help design and write parts of the code and this README.
