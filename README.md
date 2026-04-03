# ideamarket

`ideamarket` is an Android WebView application that packages a built web frontend inside a native Android shell.

## Overview

The app loads prebuilt web assets from the Android `assets/` folder and keeps the experience inside the WebView.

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

Open the project in Android Studio and let Gradle sync, or build from the command line:

```bash
gradlew.bat assembleDebug
```

## Running The Project

Install and run the debug build on a device or emulator:

```bash
gradlew.bat installDebug
```

## How It Works

- `MainActivity.java` configures the WebView and loads the bundled frontend.
- `app/src/main/assets/` contains the compiled HTML, CSS, and JavaScript files.
- The Android resources and Gradle configuration provide the native wrapper project.
