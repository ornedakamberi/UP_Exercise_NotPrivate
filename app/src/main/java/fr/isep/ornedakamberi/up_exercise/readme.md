# UP Exercise – Simple Reverse Engineering Task

This unfinished project is a **mini-exercise for students**.  
The goal is to complete a very small feature and then analyse the APK using **jadx**.

You only need to modify the code inside this folder.

---

## 🎯 Objective

1. Add a **hard-coded secret string** in the code.
2. Make a button display the secret.
3. Build/open the APK in **jadx**.
4. Locate the secret in the decompiled code.

This demonstrates how easily sensitive data can be extracted from an Android app.

---

## ✅ Steps to complete

### 1. Open the project in Android Studio

Open `UP_Exercise` folder → build → run.

### 2. Complete the TODOs in `MainActivity.kt`

- Replace `"TODO_SECRET"`
- Show the secret in the TextView when button is clicked

### 3. Build the APK
`Build → Build APK(s)`

Open:  
`app/build/outputs/apk/debug/app-debug.apk`

### 4. Reverse engineer the APK
Open APK with **jadx-gui**.

Try to find the secret string.

---

## 🧠 Learning Outcome

- See how easily APKs can be decompiled
- Understand the risks of putting secrets inside code
- Get a first hands-on taste of reverse engineering
