# SromBot — Android Studio & Cloud APK Project

## 1. Fastest Way (No Android Studio needed — GitHub Actions)
1. Create a new repository on GitHub and upload all files from this ZIP.
2. Open the **Actions** tab in your repository.
3. Click **Build SromBot APK** -> **Run workflow** (or wait for the automatic build after push).
4. Download **SromBot-Debug-APK** from the workflow Artifacts and install `app-debug.apk` on your Android phone.

## 2. Local Build (Android Studio)
1. Extract this ZIP and open the folder in **Android Studio**.
2. Wait for Gradle sync to finish.
3. Click **Build -> Build Bundle(s) / APK(s) -> Build APK(s)**.
4. Copy `app/build/outputs/apk/debug/app-debug.apk` to your phone.

## Native Bridge Implemented
- `window.AndroidBridge.getInstalledAppsJson()`
- `window.AndroidBridge.launchGame(packageName)`
- File upload picker (`onShowFileChooser`) for payment transfer screenshots.
