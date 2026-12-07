# EwokerClient Android

A dark cyan companion settings app for Minecraft Bedrock Android 1.21.50.

## Build
1. Open this folder in Android Studio (Hedgehog or newer).
2. Allow Gradle sync and install Android SDK 35 if prompted.
3. Connect an Android device or select an emulator.
4. Choose **Build > Build APK(s)**.
5. APK output: `app/build/outputs/apk/debug/app-debug.apk`.

## Important scope note
This first version is a companion settings UI. Preferences are stored locally in the app.
Android apps cannot freely inject modules, read live Minecraft HUD/game state, or alter
Minecraft's internal settings. In-game features need a supported integration such as
resource packs or documented APIs. The app does not modify Minecraft files.


## Build using only an Android phone (GitHub Actions)
1. Create a GitHub repository and upload the contents of this project ZIP.
2. Open the repository's **Actions** tab.
3. Select **Build EwokerClient APK** and tap **Run workflow** (or wait for the first push build).
4. When the run finishes, open it and download the `EwokerClient-debug-apk` artifact.
5. Extract the artifact ZIP on your phone and install `app-debug.apk`.
