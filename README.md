# Zee Bangla HD launcher for Android TV

One icon on the TV home screen that opens the live **Zee Bangla HD** channel in the official ZEE5 app. No menus.

It only sends ZEE5 a link to the channel. ZEE5 does the login and playback, so you need the ZEE5 app installed and signed in with a subscription that includes the channel.

## Install

1. Install ZEE5 on the TV and sign in.
2. Download `zee-bangla-HD.apk` from [Releases](../../releases/latest).
3. Copy it to the TV on a USB stick and open it in a file manager, or run `adb install zee-bangla-HD.apk`.
4. Add **জি বাংলা** to the favourite apps on the home screen.

Tested on an Android TV 14 emulator with ZEE5 5.93.1.

## Build

Needs JDK 17+ and the Android SDK (`ANDROID_HOME` set).

    ./gradlew :app:assembleDebug

Pushing a tag such as `v1.1` builds a signed APK and publishes it as a release.

To open a different channel, change `CHANNEL` in `MainActivity.kt`.

---

Unofficial. Not affiliated with or endorsed by ZEE5 or Zee Entertainment.
