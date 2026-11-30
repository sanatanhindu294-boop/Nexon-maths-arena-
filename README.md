# NEXON MATH ARENA — LOVEKUSH Presents (Android wrapper project)

This is an Android Studio project wrapping the existing local HTML quiz game in a WebView. This is project source, not a compiled APK/AAB.

## Build APK (Android Studio)
1. Install Android Studio and open this folder (`NexonMathAndroid`).
2. Let Gradle sync. If prompted, install Android SDK Platform 35 and Build Tools.
3. Select **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
4. Debug APK is typically at `app/build/outputs/apk/debug/app-debug.apk`.
5. For Play Store publishing, use **Build > Generate Signed Bundle / APK > Android App Bundle**, create and securely store your signing key, and generate an AAB. Do not share the private key.

Package ID: `com.lovekush.nexonmath`
App name: `NEXON MATH ARENA`
Version: 1.0

Before publishing, test on several Android screen sizes and complete Google Play Console's current requirements (account, app listing, content rating, privacy/data declarations, testing tracks and signing). No ads or analytics are included in this project.

## Build APK automatically in GitHub (no Android Studio needed on phone)
1. Create a GitHub repository and upload the contents of this project.
2. Open the repository's **Actions** tab.
3. Select **Build NEXON MATH ARENA APK** and press **Run workflow** (or it builds on a push to `main`).
4. When the run finishes, open it and download the artifact named `NEXON-MATH-ARENA-debug-apk`.
5. Extract the artifact and install `app-debug.apk` on your Android device for testing.

This produces a debug/test APK, not a Play Store release. For publishing, create a signed release AAB in Android Studio and retain the signing key securely.
