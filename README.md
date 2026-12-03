# Student Records

An Android application built with Jetpack Compose and Room Database for managing student records.

## Project Structure

```
StudentRecords/
├── README.md
├── gradle/libs.versions.toml
├── build.gradle.kts
└── app/
    ├── build.gradle.kts
    └── src/main/java/com/example/studentrecords/
        ├── MainActivity.kt
        ├── StudentViewModel.kt
        ├── data/
        │   ├── Student.kt
        │   ├── StudentDao.kt
        │   └── AppDatabase.kt
        ├── util/
        │   └── Validation.kt
        └── ui/
            ├── AddStudentScreen.kt
            ├── StudentListScreen.kt
            ├── EditStudentScreen.kt
            ├── DeleteConfirmDialog.kt
            └── theme/
```
