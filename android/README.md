# My Tasks — Android App

A native Android port of this repo's simple task manager, built with Kotlin
and Jetpack Compose. Behavior mirrors the web version (`index.html`/`app.js`):
add a task, tap **Done** to remove it, and the list persists across app
restarts (using `SharedPreferences` in place of `localStorage`).

## Requirements

- Android Studio (Koala or newer) or the Android command-line SDK tools
- JDK 17

## Getting started

1. Open the `android/` folder in Android Studio — it will generate the
   Gradle wrapper automatically on first sync.
2. Run the `app` configuration on an emulator or device (min SDK 26).

To build from the command line instead, generate the wrapper once with a
local Gradle install:

```
gradle wrapper --gradle-version 8.7
./gradlew assembleDebug
```

## Project structure

- `app/src/main/java/com/rohitraj/mytaskapp/MainActivity.kt` — Compose UI
  (add task field, to-do list, Done button)
- `app/src/main/java/com/rohitraj/mytaskapp/TaskStorage.kt` — task
  persistence via `SharedPreferences` (JSON-encoded list, same shape as the
  web app's `localStorage` usage)
- `app/src/main/java/com/rohitraj/mytaskapp/ui/theme/` — Material3 theme
