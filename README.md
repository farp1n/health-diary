# Health Diary (Android)

3rd-year coursework project (and software foundation for bachelor's thesis work) — an offline-first Android health diary built with Kotlin, MVVM, and Room.

## Current Status

* **Implemented:** local data persistence with Room, MVVM structure, and core manual/basic health tracking (e.g., activity/sleep/metrics entry).
* **Planned / In Progress:** on-device time-series analytics, ML-based trend/anomaly detection, automation workflows, and personalized recommendations.

## Tech Stack

* **Language:** Kotlin
* **Architecture:** MVVM
* **Persistence:** Room (local database)
* **Visualization:** MPAndroidChart (if included in the current branch)

## Running the Project

1. Open the project in Android Studio.
2. Sync Gradle dependencies and wait for indexing to finish.
3. Run on an Android emulator or physical device (API level per `build.gradle.kts`).

## Notes & Publications

* Developed as part of academic coursework at Vasyl Stefanyk Carpathian National University.
* Co-authored conference paper (December 2026) covering the system architecture and planned ML analytics module.