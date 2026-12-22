<p align="center">
  <img src="docs/icon-200.png" alt="Notification Filter" width="88" height="88">
</p>

<h1 align="center">Notification Filter</h1>

<p align="center">
  <strong>Ad-free, offline Android app that removes notifications matching your keywords</strong>
</p>

<p align="center">
  <a href="https://github.com/ForUltraplayer/notification-filter/releases/latest"><img src="https://img.shields.io/github/v/release/ForUltraplayer/notification-filter?label=Release&color=22c55e" alt="Latest Release"></a>
  <img src="https://img.shields.io/badge/Platform-Android%208.0%2B-3DDC84" alt="Android 8.0+">
  <img src="https://img.shields.io/badge/Language-Kotlin-7F52FF" alt="Kotlin">
  <a href="LICENSE"><img src="https://img.shields.io/badge/License-MIT-blue" alt="MIT License"></a>
</p>

<p align="center">
  <a href="README.md">한국어</a> · English<br>
  <a href="#highlights">Highlights</a> ·
  <a href="#installation">Installation</a> ·
  <a href="#quick-start">Quick Start</a> ·
  <a href="#reference">Reference</a> ·
  <a href="#building-from-source">Build</a> ·
  <a href="#origin--license">License</a> ·
  <a href="PRIVACY.md">Privacy (Korean)</a>
</p>

---

Notification Filter removes a notification when its title or text contains a keyword you configure. It cuts down on advertising notifications with minimal setup—without silencing the entire app.

Everything runs locally on your device with a Korean UI and light/dark themes. No ads, no accounts, and no server communication.

> [!NOTE]
> **How it works**: This app **removes notifications after Android posts them**. A heads-up popup may appear briefly, and sound, vibration, or popups are not guaranteed to be blocked beforehand. The filter starts switched OFF, and ongoing or group summary notifications are protected. There is no internet permission, ad SDK, or tracking.

## Highlights

- **Plain-text keyword matching**: Add, edit, and delete keywords without learning regex. Matching uses plain text and ignores ASCII letter case, for example `(광고)` ("(ad)").
- **App exclusions & master toggle**: Exclude specific apps from filtering and switch the filter ON or OFF at any time.
- **JSON backup (export & import)**: Export keywords and excluded apps to a JSON file and import them later. Import only adds missing entries; allow rules, disabled rules, and single-app rules are skipped and counted.
- **Local block history**: Inspect the app, keyword, timestamp, handling status, and saved notification title and text. Removal requests are separated from confirmed removals, and only confirmed removals count toward the total.
- **Fully offline & Korean UI**: Supports light and dark themes with zero ads, accounts, or network traffic.

## Installation

Requires Android 8.0 or later.

1. Download `notification-filter-0.1.1.apk` from [GitHub Releases](https://github.com/ForUltraplayer/notification-filter/releases/latest).
2. Open the APK to install it. (Optional: verify integrity against `SHA256SUMS.txt` in the same release.)

## Quick Start

1. Open the app and follow the in-app guide to grant **Notification access** (**알림 접근 권한**) in Android settings.
2. Add and save your keywords, then exclude any apps you want to keep untouched.
3. Turn the filter ON.
4. Check the block history for the **removal confirmed** (**삭제 확인**) status and saved notification text.

The filter starts switched OFF. Notifications continue to be processed after closing the app screen as long as Android's notification listener stays connected, but force stops, revoked permissions, or OEM battery policies can interrupt it—continuous operation is not guaranteed.

## Reference

<details>
<summary><strong>v0.1.1 release &amp; signing</strong></summary>

- Version `0.1.1` (internal `versionCode` `5`) adds keyword backup (export and import).
- It keeps the same signing certificate as `v0.1.0` with a higher version code so existing installs can update directly.
- **This APK is an early release signed with the existing development (debug) certificate.** It is an optimized release build with debugging disabled, not a Play Store release. When signing moves to a dedicated release key, the update path will be announced separately.

Signing certificate SHA-256:

```text
d586a7026ce58f89a30d5b4215494c26666527be59ca3fdce658e755cb7dcd09
```

Building on another PC may produce a different signature and prevent updating an existing install directly. Signing keys and passwords are not included in the repository.

</details>

<details>
<summary><strong>Known limitations &amp; verification scope</strong></summary>

**Known limitations**

- Notifications are **removed after Android has posted them**. A heads-up popup may flash briefly, and blocking sound, vibration, or popups beforehand is not guaranteed.
- Only notifications posted to the notification shade are handled; popups drawn inside another app's own screen are not.
- Ongoing notifications and group summary notifications are protected. Expanded text and message history may also be checked.
- Short or common keywords can remove notifications you want to keep.
- Play Protect may block installing an APK from GitHub; this release does not resolve that. If blocked, do not disable Play Protect—report the error message in an issue without personal information.

**Verification scope**

- Verified with unit tests, Android Lint, and debug/release builds.
- On an earlier test install, keyword removal, confirmed-removal history, and excluded apps were confirmed on a Galaxy S25 Ultra / One UI 9.0.
- Full on-device verification of this public APK—including reboot, long idle periods, and sound/popup behavior across all apps—has not yet been completed.

</details>

<details>
<summary><strong>History &amp; privacy</strong></summary>

- Titles, text, and handling status of blocked notifications are stored in app-private local storage without separate database encryption. Personal information contained in notifications may also be stored.
- Keeps the last 7 days and up to 5,000 entries, displaying the latest 500. Old entries are cleaned up on app open or when new entries are saved, and the entire history can be cleared at once.
- See the [privacy notice (Korean)](PRIVACY.md) for details.

</details>

## Building from Source

Requirements:

- JDK 17 or later (verified locally with JDK 21)
- Android SDK Platform 36 and Build Tools 35.0.0
- Gradle Wrapper 8.14.3 and Android Gradle Plugin 8.13.0
- Android Studio or command-line SDK

Clone the repository, open it in Android Studio, and configure the SDK path. On Windows, check out into an ASCII-only path to avoid path-encoding issues in Java tools.

Windows:

```powershell
.\gradlew.bat testDebugUnitTest lintDebug assembleDebug assembleRelease
```

macOS / Linux:

```sh
./gradlew testDebugUnitTest lintDebug assembleDebug assembleRelease
```

Output: `app/build/outputs/apk/release/app-release.apk`

- To sign with your own release key, set `PUSHFILTER_KEYSTORE`, `PUSHFILTER_KEYSTORE_PASSWORD`, `PUSHFILTER_KEY_ALIAS`, and `PUSHFILTER_KEY_PASSWORD`. Without them, the build falls back to the development key. Never commit key files to Git.
- CI runs tests, Lint, and builds. Automatic releases are disabled, and the manual Release workflow requires signing GitHub Secrets.
- The APKs attached to `v0.1.0` and `v0.1.1` were verified locally and uploaded manually.

## Origin & License

Based on the MIT-licensed source of [Rai220/push-filter](https://github.com/Rai220/push-filter), with updated UI, keyword filtering, and block history features. The original copyright and license are retained.

- Original: Copyright (c) 2026 Konstantin Krestnikov
- Changes: Copyright (c) 2026 @ForUltraplayer
- License: [MIT License](LICENSE)
- The original Russian README (`README.ru.md`) and `docs/screenshot-*.jpg` are retained as historical reference and differ from the current Korean UI.
