# Changelog

All notable changes to **Meow Escape: Bomb Run** will be documented in this file.

## [1.0.0] - 2026-12-14

### Added
- Initial Android production release (`1.0.0+1`, application ID `com.rafi.bomb_run`).
- Responsive arcade playfield scaling with continuous touch and drag controls.
- Falling hazards with shield and slow-motion power-ups.
- 3-life system and persistent high score tracking.
- Sound effects and settings screen.

### Build & Release
- Configured strict Android release signing via local `android/key.properties` (without debug fallback).
- Upgraded Gradle wrapper to `9.5.0` and Android Gradle Plugin to `9.1.1` (and removed stale `org.gradle.java.home` override in `android/gradle.properties`).
- Added signed production `app-release.apk` and `app-release.aab` artifacts with `SHA256SUMS.txt`.
