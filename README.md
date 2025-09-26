# Android Stopwatch App

A powerful Android stopwatch application with an upper limit warning, notification, and visual cues using Kotlin and Android SDK.

---

## Features

- Start, stop, and reset stopwatch functionality.
- Set an upper time limit using a dialog.
- Visual feedback when upper limit is reached: timer text color changes to red.
- Persistent notification sent when upper limit is reached ("Time Exceeded").
- Neon-style progress bar alternates color (red and green) every second while running.
- Disables "Settings" while stopwatch is active.
- Clean architecture using instance variables only (no static/global state).

---


---

## Usage

- **Start** the stopwatch: Tap "Start".
- **Stop/Reset**: Tap "Reset" anytime to stop and reset timer.
- **Set Upper Limit**: Tap "Settings", enter your upper time limit (in seconds), and submit.
- When the time limit is reached:
- The timer text turns red.
- Notification appears and persists until dismissed.
- Progress bar color alternates each second (red/green).

---

## Code Structure

- `MainActivity.kt`: Main logic and UI handling.
- Uses `Handler` for timing.
- AndroidX UI components for handling views and notifications.
- AlertDialog for user input of the time limit.


Related
Add badges, license, and download link to the README
Provide concise build and run inst
