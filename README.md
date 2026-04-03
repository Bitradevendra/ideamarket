# ideamarket

`ideamarket` is an Android WebView app that packages a built web frontend inside the native Android shell.

## Install

Open the project in Android Studio and sync Gradle, or use:

```bash
gradlew.bat assembleDebug
```

## Use

Install and run on an Android device or emulator.

## How It Works

- `MainActivity.java` loads the bundled frontend from `app/src/main/assets/`
- the web assets are shipped as compiled HTML, CSS, and JS files
