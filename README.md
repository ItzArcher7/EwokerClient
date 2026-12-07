# EwokerClient Android

A dark, cyan-accented companion settings app for Minecraft Bedrock on Android.

## Build with GitHub Actions
1. Push this project to the `main` branch.
2. Open the repository's Actions tab.
3. Open Build EwokerClient APK.
4. Download the EwokerClient-debug-apk artifact after a successful run.
5. Extract the ZIP and install app-debug.apk.

## Toolchain
- Android Gradle Plugin 8.7.3
- Kotlin 2.0.21
- Gradle 8.9
- Java and Kotlin JVM target 17
- Compile SDK 35; minimum SDK 26

## Scope
This is a companion settings interface. Preferences are stored locally. It does not inject code into Minecraft, read live game state, or modify Minecraft's internal files. In-game features require supported integrations such as resource packs or documented APIs.
