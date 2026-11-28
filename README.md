# Python Maze

**Small challenges. Real Python skills.**

Python Maze is an offline Android microlearning application designed to turn spare minutes into practical Python learning sessions.

![Version](https://img.shields.io/badge/version-1.2.1-indigo) ![Python](https://img.shields.io/badge/Python-3.11-blue) ![Android](https://img.shields.io/badge/Android-7.0%2B-green)

## Download

[Download Python Maze v1.2.1 APK](https://github.com/manasvinAbhishek/Python-Maze/releases/download/v1.2.1/PythonMaze-v1.2.1.apk) · [All releases](https://github.com/manasvinAbhishek/Python-Maze/releases)

Debug-signed APK for personal testing; Android may require permission to install from the downloading app. Signing keys may differ between builds, requiring reinstallation and loss of local progress.

## Features

- 300 challenges: 15 original exercises and 285 parameterised exercises.
- Random selection from unseen questions, with persistent history and revision cycles.
- Daily mission of five newly solved challenges.
- Home, Maze, Code Lab and Stats navigation.
- Embedded Python 3.11 interpreter with offline code execution and programming shortcut keys.
- Local progress and current-question persistence.
- Light dashboard, dark code editor, responsive system-bar and keyboard insets.

Practice area cards are informational in this version.

## Engineering approach

The original random-with-replacement question selector suffered increasing collisions as the question bank became saturated. The revised engine samples from the remaining eligible questions instead, avoiding repeated draws within a cycle. Completed questions are excluded from the initial new-question cycle.

## Release history

| Version | Changes |
| --- | --- |
| 1.0.0 | Native Android proof of concept, 15 questions, Python playground |
| 1.1.0 | 300 questions and persistent non-repeating selection |
| 1.2.0 | Redesigned dashboard, navigation, daily mission and Code Lab |
| 1.2.1 | System-bar and keyboard inset fixes, compact cards, navigation contrast and release workflow concurrency |

## Device acceptance testing

Version 1.2.1: **8/8 checks passed**, as reported by the user on 28 November 2026.

| Check | Result |
| --- | --- |
| Status bar overlap | PASS |
| System navigation overlap | PASS |
| Four navigation tabs accessible | PASS |
| Home scrolling | PASS |
| Keyboard visibility | PASS |
| Code Lab execution | PASS |
| Non-repeating questions | PASS |
| Progress persistence | PASS |

These are user-reported device acceptance results, not an automated regression suite or exhaustive compatibility certification.

## Technology

Native Android Java, Gradle, Chaquopy, Python 3.11, SharedPreferences and GitHub Actions. Minimum Android API 24; target API 35; ARM64 and x86_64.

Build with Java 17, Android SDK 35, Python 3.11 and Gradle 8.9:

```sh
gradle :app:assembleDebug
```

## Limitations and safety

No account or network permission is required. Use trusted Python code only: execution tracing is not a security sandbox or hard timeout. Interactive input() is unsupported. NumPy and pandas are not bundled. The APK is intended for personal testing, not Play Store distribution.

## Roadmap

Version 1.2.1 is the current accepted personal-use baseline. Version 1.3 is on hold pending real-world usage feedback. Future candidates include interactive topic selection, XP, streaks, revision queues and richer learning statistics.

**Build → Test → Use → Feedback → Improve.**
