# Meow Escape: Bomb Run

A retro-modern Flutter arcade dodge game (`com.rafi.bomb_run`) where you guide your cat across a neon playfield, dodge falling bombs, and collect power-ups to beat your high score.

## Features

- **Responsive Arcade Playfield:** Adapts cleanly across screen sizes with continuous touch/drag controls and safe-area awareness.
- **Power-Ups:** Collect **Shield** and **Slow Motion** pickups to survive higher-speed waves.
- **Lives & Progression:** 3-life system, increasing difficulty, and persistent high score tracking.
- **Audio & Settings:** Toggleable game sound effects and music, plus feedback and app info options.

## Requirements

- Flutter `3.50.1` (Dart `3.14.0`+)
- Android SDK & JDK 17+

## Development & Verification

```bash
flutter pub get
flutter analyze
flutter test
```

## Building a Signed Android Release

Create a local `android/key.properties` file (excluded from Git via `.gitignore`) with the following keys:

```properties
storePassword=<your-store-password>
keyPassword=<your-key-password>
keyAlias=<your-key-alias>
storeFile=<path-to-your-keystore.jks>
```

Then build the signed production APK and Android App Bundle:

```bash
flutter build apk --release
flutter build appbundle --release
```

Outputs are generated at:
- `build/app/outputs/flutter-apk/app-release.apk`
- `build/app/outputs/bundle/release/app-release.aab`
