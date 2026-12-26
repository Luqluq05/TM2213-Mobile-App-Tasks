# TM2213 Mobile Application Programming: Labs and Projects

**Muhammad Luqman · A212247 · Instructor: Norizal**
Faculty of Information Science and Technology (FTSM), Universiti Kebangsaan Malaysia

This repository holds all my Android Studio projects for TM2213: five labs and two projects. Each folder is a complete Android Studio project, built step by step into **StudySapling**, a study planner app for **SDG 4: Quality Education**, inspired by *MyStudyLife*.

🌐 **e-Portfolio** (videos, screenshots and reflections): https://luqluq05.github.io/A212247_MuhammadLuqman_Norizal_Project2/

## 📂 Contents

| Folder | Task | Focus |
|---|---|---|
| [A212247_MuhammadLuqman_Norizal_Lab1](./A212247_MuhammadLuqman_Norizal_Lab01) | Lab 1: Basic Layout | Rebuilding the main screen of the reference app with `Row`, `Column`, `Box`, `Image` and `Text` |
| [A212247_MuhammadLuqman_Norizal_Lab2](./A212247_MuhammadLuqman_Norizal_Lab02) | Lab 2: Interaction | User input with `TextField` and `Button`, and UI state with `remember` and `mutableStateOf` |
| [A212247_MuhammadLuqman_Norizal_Lab3](./A212247_MuhammadLuqman_Norizal_Lab03) | Lab 3: Material Design | Custom theme (colours, typography, shapes), `Card` composables and animation |
| [A212247_MuhammadLuqman_Norizal_Lab4](./A212247_MuhammadLuqman_Norizal_Lab04) | Lab 4: Navigation and ViewModel | Multi-screen flow with Navigation Compose and data shared through a `ViewModel` |
| [A212247_MuhammadLuqman_Norizal_Lab5](./A212247_MuhammadLuqman_Norizal_Lab05) | Lab 5: Room | Saving data permanently with Room, a DAO and the Repository pattern |
| [A212247_MuhammadLuqman_Norizal_Project1](./A212247_MuhammadLuqman_Norizal_Project1) | Project 1: Complete SDG App | StudySapling with 5+ screens, navigation, a shared ViewModel and Material Design |
| [A212247_MuhammadLuqman_Norizal_Project2](./A212247_MuhammadLuqman_Norizal_Project2) | Project 2: Data, APIs and Sensors | Room, Firebase Firestore and Authentication, the Open Library API and a camera barcode scanner ([README](./A212247_MuhammadLuqman_Norizal_Project2/README.md)) |

## 🌱 Learning progression

```
Lab 1  Static layout
  ↓
Lab 2  + Interaction and state
  ↓
Lab 3  + Material Design theme and animation
  ↓
Lab 4  + Navigation and ViewModel
  ↓
Project 1  Complete multi-screen SDG app (StudySapling)
  ↓
Lab 5  + Room database (saved on the device)
  ↓
Project 2  + Cloud (Firebase), Web API (Retrofit) and camera sensor
```

## ⚙️ How to open a project

1. Clone this repository:
   ```
   git clone https://github.com/Luqluq05/TM2213-Mobile-App-Tasks.git
   ```
2. In Android Studio, choose **File → Open** and select **one task folder** (for example `A212247_MuhammadLuqman_Norizal_Project2`), not the whole repository.
3. Wait for Gradle sync to finish, then run the app on an emulator or device.

Project 2 also needs Firebase and Google Play services. See its own [README](./A212247_MuhammadLuqman_Norizal_Project2/README.md) for setup.

## 🛠️ Tech stack

Kotlin · Jetpack Compose · Material 3 · Navigation Compose · ViewModel · Room · Firebase Authentication · Cloud Firestore · Retrofit · Coil · Google ML Kit
