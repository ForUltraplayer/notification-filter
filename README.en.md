# Notification Filter

[한국어](README.md) | English

An Android app that removes a notification when its title or text contains a keyword you set. It aims to cut down on advertising notifications with minimal setup.

[Download APK](https://github.com/ForUltraplayer/notification-filter/releases/latest) · [MIT License](LICENSE) · [Privacy notice (Korean)](PRIVACY.md)

## Features

- Add keyword → type → save. Keywords can be edited or deleted.
- Keywords are compared as plain text, not regular expressions, and English letter case is ignored. Example: `(광고)` ("(ad)").
- Choose apps to exclude, turn the filter ON/OFF.
- Export keywords and excluded apps to a JSON file and import them. Import only adds missing entries; allow rules, disabled rules and single-app rules are skipped and counted.
- The block history shows the app, keyword, time, handling status, and the saved notification title and text.
- A removal request is kept apart from a confirmed removal; only confirmed removals count toward the removal total.
- Korean UI, light and dark themes. No ads, no accounts, no server communication.

## Installation and use

Requires Android 8.0 or later.

1. Download `notification-filter-0.1.1.apk` from Releases.
2. After installing, follow the in-app guide and allow **Notification access** in Android settings.
3. Save your keywords, exclude any apps you need, then turn the filter on.
4. Check the **removal confirmed** status and the notification text in the block history.

The filter starts switched off. Notifications are still handled after you close the app screen, as long as Android's notification listener stays connected. Processing can stop because of a force stop, revoked permission, or manufacturer battery policies; continuous operation is not guaranteed.

### Known limitations

- The app **removes a notification after Android has posted it**. A heads-up popup may appear briefly, and sound, vibration and popups are not guaranteed to be blocked beforehand.
- Only notifications posted to the notification shade are handled. Popups that another app draws inside its own screen are not.
- Ongoing notifications and group summary notifications are protected. Expanded text and message history may also be checked.
- Short or common keywords can remove notifications you need.
- Play Protect may block installing an APK from GitHub. This release does not resolve that. If it is blocked, do not turn protection off; report the error message in an issue, without personal information.

### v0.1.1 release and signing

This version adds keyword backup (export and import). The displayed version is `0.1.1` and the internal version code is `5`. It keeps the same signing certificate and raises the internal number so that v0.1.0 installs can update.

**This APK is an early release signed with the existing development (debug) certificate.** The build itself is an optimized release build with debugging disabled. It is not a Play Store release. When signing moves to a dedicated release key, the update path must be announced separately.

Signing certificate SHA-256:
```text
d586a7026ce58f89a30d5b4215494c26666527be59ca3fdce658e755cb7dcd09
```

A build made on another PC may be signed differently, so it may not update an existing install directly. The signing key and passwords are not included in the repository.

## History and privacy

The title, text and handling status of blocked notifications are stored on the device. Up to 7 days and 5,000 entries are kept, and the latest 500 are shown. Old entries are cleaned up when you open the app or when a new entry is saved. The whole history can be deleted.

Data is kept in app-private storage without separate database encryption. Personal information contained in notifications may be stored as well. See the [privacy notice (Korean)](PRIVACY.md) for details.

## Building from source

- JDK 17 or later (verified locally with JDK 21)
- Android SDK Platform 36 and Build Tools 35.0.0
- Gradle Wrapper 8.14.3, Android Gradle Plugin 8.13.0
- Android Studio or the command-line SDK

Clone the repository, open it in Android Studio and set the SDK path. On Windows, checking out to a path with only ASCII characters is recommended to avoid path encoding problems in Java tools.

Windows:
```powershell
.\gradlew.bat testDebugUnitTest lintDebug assembleDebug assembleRelease
```

macOS/Linux:
```sh
./gradlew testDebugUnitTest lintDebug assembleDebug assembleRelease
```

Output: `app/build/outputs/apk/release/app-release.apk`.

To sign with your own release key, set these environment variables: `PUSHFILTER_KEYSTORE`, `PUSHFILTER_KEYSTORE_PASSWORD`, `PUSHFILTER_KEY_ALIAS`, `PUSHFILTER_KEY_PASSWORD`. Without them the build is signed with the development key. Do not add the key to Git.

CI runs tests, Lint and builds. Automatic releases are disabled, and the manual Release workflow works only when separate signing GitHub Secrets are configured. The APKs attached to v0.1.0 and v0.1.1 were verified locally and uploaded by hand.

## Verification scope

Verified with unit tests, Android Lint and debug/release builds. On an earlier test install, the user confirmed on a Galaxy S25 Ultra / One UI 9.0 that matching notifications are removed, removals are recorded as confirmed, and excluded apps work. On-device verification of every feature of this public APK, of behavior after reboot or long idle periods, and of sound/popup behavior across all apps has not been completed.

## Origin and license

Based on the MIT-licensed source of [Rai220/push-filter](https://github.com/Rai220/push-filter), with the UI changed and keyword and history features added. The original copyright and license are retained.

- Original: Copyright (c) 2026 Konstantin Krestnikov
- Changes: Copyright (c) 2026 @ForUltraplayer
- This project: [MIT](LICENSE)
- The original Russian description and screenshots are kept as history and reference; they differ from the current UI.
