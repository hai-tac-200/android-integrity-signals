# android-integrity-signals

## Purpose
`android-integrity-signals` is an Android application designed to inspect and record device integrity signals, including root status, emulator indicators, and mock location providers. It serves as a defensive investigation and auditing utility for security research and training. The tool strictly focuses on detection and reporting, with zero evasion or obfuscation mechanisms.

## Scope
### In-Scope
- Inspection of device integrity markers (root indicators, emulator flags, mock location states).
- Aggregation, hashing, and persistent local logging of scan sessions.
- Defensive investigation tooling, CSV export, and forensic analysis.

### Out-of-Scope
- Hiding, evasion, or bypassing of integrity detections.
- Exploitation tools or unauthorized privilege escalation.
- Ad-tracking, intrusive surveillance, or undisclosed remote data harvesting.

## Requirements
- **Android Studio**: Android Studio Ladybug (2024.2.1) or newer.
- **JDK**: JDK 17 or JDK 21 (recommended for Android Gradle Plugin 8.7+).
- **Target / Min SDK**: Minimum SDK 24 (Android 7.0), Target SDK 35 (Android 15).
- **Emulator Configuration**:
  - Android Virtual Device (AVD) running system image API 34 or API 35 with Google APIs or Google Play store.
  - Enable Developer Options on the emulator to test mock location and debugging behaviors in later milestones.

## How to Build and Run
1. Clone the repository:
   ```bash
   git clone https://github.com/hai-tac-200/android-integrity-signals.git
   cd android-integrity-signals
   ```
2. Open the project in Android Studio or build via command line:
   ```bash
   ./gradlew assembleDebug
   ```
3. Install and run on a connected device or running emulator:
   ```bash
   ./gradlew installDebug
   ```
   Or click **Run** (`Shift + F10`) in Android Studio.

## Roadmap
- [ ] Root check
- [ ] Emulator check
- [ ] Mock location check
- [ ] Scan aggregation
- [ ] Hashed storage
- [ ] CSV export
- [ ] Analysis
- [ ] Testing
