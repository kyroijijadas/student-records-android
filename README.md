# Student Records App

A collaborative Android CRUD mobile application built with **Kotlin**, **Jetpack Compose**, and **Room (SQLite)** for managing student records (Name, Course, and Year Level).

## Team Members & Roles

| Member | Name | Role | Feature / Responsibility |
| :--- | :--- | :--- | :--- |
| **Member 1** | Dinong | Team Leader / Repo Maintainer | Project setup, Room database, ViewModel, Navigation, Docs |
| **Member 2** | Delgra | Developer | Create & Update features (`AddStudentScreen`, `EditStudentScreen`) & `Validation` |
| **Member 3** | Dejayco | Developer | Read feature (`StudentListScreen`) & Live Search |
| **Member 4** | Dolendo | Developer / UI | Delete confirmation dialog (`DeleteConfirmDialog`) & Light/Dark Material Theme |

## How to Clone and Run

1. **Clone the repository:**

```bash
   git clone [https://github.com/kyroijijadas/student-records-android.git](https://github.com/kyroijijadas/student-records-android.git)

Open in Android Studio:

Launch Android Studio and select File > Open (or Project from Version Control).

Navigate to the cloned student-records-android directory and click OK.

Sync Gradle:

Wait for Android Studio to download dependencies and finish the Gradle sync.

Run the App:

Select an Android Emulator (API 24+) or a connected physical device.

Click the Run button (Shift + F10 / green play icon).

On first launch, the Room database automatically seeds 5 sample student records.

App Preview
(Add an emulator screenshot of the working app here once all screens are merged!)