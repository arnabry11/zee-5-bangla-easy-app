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

To open a different channel, change `CHANNEL` in `MainActivity.kt`.

## Release

Commit and push your changes to `main`, then push a version tag:

    git tag v1.1
    git push origin v1.1

[`release.yml`](.github/workflows/release.yml) then builds the APK, signs it, checks the signature and publishes `zee-bangla-HD.apk` as a GitHub release.

- **Version:** the name comes from the tag (`v1.1` becomes `1.1`). The version code is the workflow run number plus one, so there is nothing to edit in the code.
- **Signing key:** read from two repository secrets, `RELEASE_KEYSTORE_BASE64` (the keystore file, base64-encoded) and `RELEASE_KEYSTORE_PASSWORD`. The key alias is `release`.
- **Back up the key:** GitHub never shows a secret again after it is saved. Without the key, new versions cannot be installed over existing ones.
- **Changing the key:** also update the certificate fingerprint in `release.yml`, or the signature check fails. Users must uninstall the old app first.
- **`429 Too Many Requests`:** Maven Central is rate-limiting GitHub's runner. Open the failed run and choose **Re-run failed jobs**.

To build a signed APK locally, create `~/.android/zee-bangla-release.properties` with `storeFile` (full path to the keystore) and `password`, then run `./gradlew :app:assembleRelease`. Without that file the APK is unsigned.

---

Unofficial. Not affiliated with or endorsed by ZEE5 or Zee Entertainment.
