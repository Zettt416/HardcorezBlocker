# 🛡️ HardcorezBlocker

<p align="center">
  <img src="app/src/main/res/mipmap-xxxhdpi/ic_launcher.png" alt="HardcorezBlocker Logo" width="120" height="120" style="border-radius: 24px; box-shadow: 0 8px 24px rgba(0,0,0,0.3);" />
</p>

<p align="center">
  <strong>The 100% Offline, Privacy-First Spam Call & Phishing SMS Shield for Android</strong><br>
  <em>Language: 🇬🇧 <strong>English</strong> | 🇮🇩 <a href="README.id.md">Bahasa Indonesia</a></em>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Version-v1.0.4-0B6BCB?style=for-the-badge" alt="Version v1.0.4" />
  <img src="https://img.shields.io/badge/Kotlin-2.0-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white" alt="Kotlin" />
  <img src="https://img.shields.io/badge/Jetpack_Compose-Material_3-4285F4?style=for-the-badge&logo=android&logoColor=white" alt="Compose" />
  <img src="https://img.shields.io/badge/Privacy-100%25_Offline-05875E?style=for-the-badge&logo=shield&logoColor=white" alt="100% Offline" />
  <img src="https://img.shields.io/badge/Zero_Trackers-No_Internet_Permission-C26308?style=for-the-badge" alt="Zero Trackers" />
  <img src="https://img.shields.io/badge/License-All_Rights_Reserved-DC2626?style=for-the-badge" alt="All Rights Reserved" />
</p>

<p align="center">
  <a href="release/HardcorezBlocker.apk?raw=true">
    <img src="https://img.shields.io/badge/📥_Download_APK-v1.0.4_Production-05875E?style=for-the-badge&logo=android&logoColor=white" alt="Download Production APK" />
  </a>
</p>

---

## 🌟 Why HardcorezBlocker?

Mainstream commercial call-blocking apps upload your entire address book, call logs, and SMS messages to remote cloud servers under the guise of "community analytics". Your family's private numbers, business contacts, and personal conversations end up monetized or exposed to data breaches.

**HardcorezBlocker is built on zero-compromise privacy principles:**
- 🚫 **Zero Internet Permission**: The `android.permission.INTERNET` privilege is **completely omitted** from `AndroidManifest.xml`. It is technically impossible for any data to leave your device.
- ⚡ **0-Millisecond Termination**: Hooks directly into Android's native `CallScreeningService` Telecom subsystem, rejecting unwanted callers before your phone vibrates or rings.
- 📋 **Complete Blocked Call History**: Automatically records every blocked caller (and syncs system blocked call logs) with the exact blocking reason, plus quick actions to call back, save to Contacts, copy number, or blacklist permanently.
- 💬 **Intelligent SMS Quarantine**: Isolates scam SMS (fake courier APK drops, fraudulent fines, predatory loan traps, phishing URLs) and unwanted marketing promos into a clean quarantine inbox.
- 🌐 **Full Bilingual Support**: Instant switching between **🇬🇧 English** and **🇮🇩 Bahasa Indonesia** directly from Settings without restarting the app.

> **Scope Notice:** HardcorezBlocker screens **cellular phone calls and SMS/MMS** at the Android Telecom & Telephony level. It does **not** intercept or block internet-based calls or chats on third-party VoIP/messaging apps such as WhatsApp, Telegram, or Signal.

---

## 🚀 Key Features

### 1. 🛡️ Dual Defense Modes & Contacts Whitelist
- **Hardcore Mode (Contacts Only)**: Only numbers saved in your Contacts book are allowed to reach you. Every unknown or foreign number is rejected instantly. Extremely effective against aggressive telemarketers, robocallers, and unknown stalkers.
- **Smart Filter Mode (Rule-Based)**: Blocks incoming calls and messages matching your custom rules (Exact Blacklist, Area/Country Prefix, Foreign Number blocker, or SMS Keywords) while allowing unknown numbers such as couriers or new deliveries.
- **Automatic Contacts Whitelist**: Any number saved in your phone's Contacts app is automatically treated as trusted and whitelisted on-device.

### 2. 📞 Blocked Call History & Interactive Detail Sheet
- **Full Audit Trail**: Inspect every intercepted call inside **Logs** (with channel filters for *All*, *Calls*, and *SMS*), synced automatically with Android's `CallLog.Calls.BLOCKED_TYPE` entries.
- **Interactive Bottom Sheet & Quick Actions**: Tap any log entry to view the full blocking reason and timestamp, copy the number, dial back, save to Contacts (to whitelist future calls), delete individual entries, or add the number to your permanent blacklist.

### 3. 📋 Granular Blocking Rules & On-Device Simulator
- **Exact Number**: Block specific offenders (e.g., `+12025550199` or `081299998888`).
- **Prefix Matching**: Silence unwanted country codes (e.g., `+60`, `+1`, `+44`) or spam area prefixes (e.g., `021`, `140`).
- **Keyword Filtering & Regex**: Intercept SMS based on spam triggers or custom Regular Expressions.
- **Interactive Rule Simulator**: Test any phone number or SMS text in real time inside the Rules tab to verify whether it will be blocked or allowed before saving rules.

### 4. 💬 Safe SMS Quarantine, Notification Control & Messaging
- **Default SMS App Capabilities**: Eligible as your Android Default SMS Provider (`SMS_DELIVER`, `WAP_PUSH_DELIVER`, `RESPOND_VIA_MESSAGE`) so verified spam/phishing never pollutes your inbox.
- **Promo & Suspicious Link Scanner**: Automatically quarantines commercial/survey broadcasts (such as `tsurvey`, carrier promos) and dangerous patterns (`.apk`, `bit.ly`, `t.me`, `wa.me`).
- **1-Tap OTP Extraction**: Automatically extracts 4-to-8 digit verification codes with a one-tap copy button.
- **Granular Notification Controls & Notification Listener**: Independently toggle alerts for Threats, OTPs, Promos, and Blocked Calls, test launcher icon badges, and optionally grant Notification Access (`SmsNotificationFilterService`) to automatically dismiss duplicate spam pushes from Google Messages or stock Messages.
- **Compose & Quick Reply**: Send SMS or reply directly from the SMS detail sheet.

### 5. 🌓 Adaptive Light & Dark Theme + 4-Step In-App Guide
- **Precision Light, Dark & System Modes**: High-contrast, clean Material 3 interface built on consistent 4dp/8dp geometry and edge-to-edge safe drawing insets.
- **Interactive 4-Step Guide**: Covers Defense Modes & Whitelist scope, Blocked Call History & Rule Simulator, and required Android system roles—re-accessible anytime from **Settings**.

### 6. 🔄 Unified Backup, Guide & App Card
- Export and import your blocking rules via local JSON text or clipboard with instant rule validation, alongside the Guide launcher, Privacy status, App Version, and Last Updated timestamp in one unified Settings card.

---

## 🌏 Regional Focus & Global Extensibility

While **HardcorezBlocker** includes tuned heuristics for Indonesian communication ecosystems (local spam keywords, +62 non-foreign prefix rule, banking/carrier patterns), the core engine (`CallScreeningService`, Contacts whitelist, prefix matching, exact blacklist, and regex rules) works universally across carriers and countries worldwide.

---

## 🛠️ Architecture & Tech Stack

```text
HardcorezBlocker
├── app/
│   ├── src/main/java/com/hardcorezblocker/app/
│   │   ├── data/
│   │   │   ├── model/         # BlockRule, BlockedLog, BlockSettings, SmsMessageItem
│   │   │   └── repository/    # BlockRepository (Offline persistence, CallLog sync & filtering)
│   │   ├── service/           # HardcoreCallScreeningService, HardcoreSmsReceiver,
│   │   │                      # SmsDeliverReceiver, MmsDeliverReceiver, HeadlessSmsSendService,
│   │   │                      # SmsNotificationFilterService, NotificationActionReceiver
│   │   ├── ui/
│   │   │   ├── components/    # CommonComponents, AddRuleDialog, BackupRestoreDialogs,
│   │   │   │                  # RuleSimulatorBottomSheet, SmsDetailBottomSheet
│   │   │   ├── i18n/          # Centralized AppStrings (English & Indonesian)
│   │   │   ├── screens/       # Splash, Onboarding (4-Step Guide), Dashboard, Inbox, Rules, Logs, Settings
│   │   │   ├── theme/         # Light/Dark color tokens & Material 3 theme provider
│   │   │   └── viewmodel/     # MainViewModel (StateFlow reactive state)
│   │   ├── HardcorezBlockerApp.kt
│   │   └── MainActivity.kt
```

- **Language**: Kotlin 2.0
- **UI Toolkit**: Jetpack Compose & Material 3
- **State Management**: Kotlin Coroutines & `StateFlow`
- **OS Subsystem**: `android.telecom.CallScreeningService`, Android Telephony Provider & `NotificationListenerService`
- **Independence**: Zero network SDKs, zero analytics, zero Firebase, zero trackers.

---

## 📲 Build & Installation Guide

### Prerequisites:
- **Android Studio**: Ladybug / Koala (or newer)
- **JDK**: Version 17 or higher
- **Android SDK**: Min SDK 29 (Android 10) • Target SDK 35 (Android 15)

### Steps to Compile & Install:

1. **Clone Repository**:
   ```powershell
   git clone https://github.com/Zettt416/HardcorezBlocker.git
   Set-Location HardcorezBlocker
   ```

2. **Build Debug APK**:
   ```powershell
   .\gradlew.bat assembleDebug
   ```
   *Output binary:* `app/build/outputs/apk/debug/app-debug.apk`

3. **Build Signed Release APK**:
   ```powershell
   .\gradlew.bat assembleRelease
   ```
   *Standard Gradle output:* `app\build\outputs\apk\release\app-release.apk` (also copied/provided at `release/HardcorezBlocker.apk`).

4. **Install onto Connected Device via ADB**:
   ```powershell
   adb install -r release/HardcorezBlocker.apk
   ```

---

## 📦 Download / APK / Releases

- **GitHub Releases:** No GitHub Releases tag has been published yet.
- **Prebuilt APK in Repo:** [release/HardcorezBlocker.apk](release/HardcorezBlocker.apk?raw=true) (`v1.0.4`).
- **Minimum OS:** Android 10+ (API 29).
- **Installation note:** When sideloading the APK on Android, enable **Install unknown apps** (*unknown sources*) in system settings or install via ADB.

---

## 🧪 Testing & Quality Check

```powershell
.\gradlew.bat testDebugUnitTest lintDebug
```

---

## 🏷️ Versioning

Follows Semantic Versioning (`vMAJOR.MINOR.PATCH`):
- Active version in `app/build.gradle.kts`: **`v1.0.4`** (`versionName: "1.0.4"`, `versionCode: 5`).

---

## 🔐 Permissions Transparency

HardcorezBlocker requests only the minimum Android permissions needed for local screening, logging, and messaging:

| System Permission / Role | Purpose / Rationale |
|---|---|
| `ROLE_CALL_SCREENING` | Grants OS-level authority to screen incoming calls and drop spam before ringing. |
| `READ_CALL_LOG` & `READ_PHONE_STATE` | Reads call screening metadata and synchronizes system blocked call logs into in-app history. |
| `READ_CONTACTS` | Verifies saved contacts locally to serve as an automatic on-device whitelist. |
| `ROLE_SMS` (`RECEIVE_SMS`, `READ_SMS`, `SEND_SMS`) | Intercepts spam/scam SMS at system level, extracts OTPs, and sends/replies to SMS when set as default SMS app. |
| `BIND_NOTIFICATION_LISTENER_SERVICE` | Optional role to dismiss spam/promo push notifications posted by other SMS apps according to your preferences. |
| `POST_NOTIFICATIONS` | Displays optional local notifications for blocked calls, scams, or OTPs. |

> 🛡️ **Privacy Guarantee:** HardcorezBlocker **does not request the `INTERNET` permission**. Your contacts, messages, and call logs never leave your device.

---

## 📜 License & Copyright

**Copyright © 2026 Zettt416. All Rights Reserved.**

This repository and all associated source code, compiled APKs, UI assets, and documentation are proprietary to **Zettt416**.  
Unauthorized copying, modification, redistribution, reverse engineering, or commercial use without express written permission from the copyright holder is strictly prohibited. See [LICENSE](LICENSE) for full terms.
