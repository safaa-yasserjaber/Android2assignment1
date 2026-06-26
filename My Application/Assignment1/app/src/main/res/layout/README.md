# Mobile App Development 2 - Assignment 1

## Student Information

* **Course:** Mobile App Development 2
* **Assignment:** Assignment 1 – Onboarding Screens
* **Platform:** Android Studio
* **Language:** Java

---

# Project Description

This project implements a multi-step onboarding process using Android Fragments. The application guides the user through three onboarding screens while demonstrating fragment communication, data passing using Bundle, and dynamic user interface updates.

---

# Features

### Fragment 1

* Welcome screen
* User enters their name
* Validation to ensure the name field is not empty

### Fragment 2

* Collects additional user information:

    * Name
    * Email
    * Gender
    * University
* Sends the user's name to the next fragment

### Fragment 3

* Displays the user's name
* Contains a confirmation CheckBox
* Continue button is disabled initially
* When the CheckBox is checked:

    * The button becomes enabled
    * Button text changes from **Continue** to **Finish**
* When the CheckBox is unchecked:

    * The button becomes disabled
    * Button text changes back to **Continue**

---

# Technologies Used

* Java
* Android Studio
* Android Fragments
* View Binding
* Bundle
* FragmentManager
* FragmentTransaction
* ConstraintLayout

---

# Project Structure

```text
MainActivity
│
├── Fragment1
│   └── Enter user name
│
├── Fragment2
│   └── Collect additional information
│
└── Fragment3
    ├── Display user name
    ├── Confirmation CheckBox
    └── Finish Button
```

---

# Learning Objectives

This assignment demonstrates:

* Working with multiple Fragments
* Navigation between Fragments
* Passing data using Bundle
* Dynamic UI updates
* View Binding
* Android Activity and Fragment communication

---

# How to Run

1. Clone the repository.
2. Open the project in Android Studio.
3. Sync Gradle.
4. Run the application on an emulator or Android device.

---

# Autor
*  safaa yasser jaber
