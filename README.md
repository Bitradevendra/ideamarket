# IdeaMarket

An Android WebView wrapper for a compiled web product, designed to take an already-built frontend and make it feel like a mobile app.

## Why It Matters

`ideamarket` is a clean example of shipping a web experience inside an Android project when speed matters more than a full native rewrite.

## What It Does

- loads bundled frontend assets from the app package
- uses WebView as the runtime shell
- keeps the experience mobile-friendly inside Android

## Project Structure

```text
ideamarket/
|-- app/
|   `-- src/main/
|       |-- assets/
|       |-- java/
|       `-- res/
|-- gradle/
|-- build.gradle.kts
`-- README.md
```

## Requirements

- Android Studio
- Android SDK

## Installation

Open the project in Android Studio and let Gradle sync, or run:

```bash
gradlew.bat assembleDebug
```

## Run Locally

```bash
gradlew.bat installDebug
```

Launch the app on a device or emulator.

## How It Works

- `MainActivity.java` configures the WebView and points it at the bundled frontend files.
- `app/src/main/assets/` contains the compiled HTML, CSS, and JavaScript output.
- the Android project wraps that frontend in a distributable mobile shell.
