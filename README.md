# Study Planner

Study Planner is a native Android application built with Kotlin and Jetpack Compose for managing study tasks and subjects.

## Features

- **Home Screen**: Greeting based on time of day and an overview of subjects with task counts.
- **Task List**:
  - Filter tasks by subject.
  - Filter tasks by status (All, Pending, Completed).
  - Search tasks by title or subject.
  - High priority tasks automatically sorted to the top.
  - Interactive checkboxes to mark tasks as completed.
- **Task Form**:
  - Add or edit task titles, due dates, priorities, and optional notes.
  - Material 3 calendar date picker for selecting due dates.
  - Pre-filled subject when opened from a specific subject, or dropdown selection when adding from the tasks page.
  - Form validation on required fields with error messages.
- **Subject Management**:
  - Add, edit, and delete custom subjects.
  - Select vector icons for custom subjects.
  - Confirmation dialog before subject deletion.

## Tech Stack

- **IDE**: Android Studio
- **Language**: Kotlin (JDK 11)
- **UI Toolkit**: Jetpack Compose with Material 3
- **Navigation**: Navigation Compose
- **Icons**: Material Icons Extended
- **Build System**: Gradle (Kotlin DSL)

## Project Structure

```text
app/src/main/java/ph/edu/comteq/studyplaner/
├── MainActivity.kt
└── ui/
    ├── navigation/
    │   ├── AppBottomBar.kt
    │   ├── AppNavigation.kt
    │   └── Routes.kt
    ├── screens/
    │   ├── HomeScreen.kt
    │   ├── TaskListScreen.kt
    │   ├── TaskFormScreen.kt
    │   └── SubjectScreens.kt
    └── theme/
        ├── Color.kt
        ├── Theme.kt
        └── Type.kt
```

## Getting Started

### Prerequisites

- Android Studio
- JDK 11
- Android device or emulator (API level 28+)

### Build and Run

1. Clone the repository:
   ```bash
   git clone https://github.com/username/study_planner.git
   ```
2. Open the project in Android Studio.
3. Build and run the app on an Android device or emulator.

### Build Release APK

To generate the release APK via Gradle:

```bash
./gradlew app:assembleRelease
```

The release APK will be located at:
`app/build/outputs/apk/release/app-release-unsigned.apk`
