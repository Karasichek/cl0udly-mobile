<div align="center">
<picture>
  <source media="(prefers-color-scheme: dark)" srcset="docs/banner-dark.svg">
  <img alt="cl0udly mobile — OpenCode on Android" src="docs/banner-light.svg" width="100%">
</picture>
<h3>Your own OpenCode server, right on your phone.</h3>
<p>Run OpenCode locally on Android — no root or computer required — or use your phone as a client for a server on your computer.</p>
<p>
<a href="https://github.com/Karasichek/cl0udly-mobile/releases/latest"><picture><source media="(prefers-color-scheme: dark)" srcset="docs/badges/release-dark.svg"><img alt="Latest release" src="docs/badges/release-light.svg" height="32"></picture></a>
<a href="https://github.com/Karasichek/cl0udly-mobile/releases"><picture><source media="(prefers-color-scheme: dark)" srcset="docs/badges/downloads-dark.svg"><img alt="Downloads" src="docs/badges/downloads-light.svg" height="32"></picture></a>
<picture><source media="(prefers-color-scheme: dark)" srcset="docs/badges/android-dark.svg"><img alt="Android 8 or newer" src="docs/badges/android-light.svg" height="32"></picture>
<a href="LICENSE"><picture><source media="(prefers-color-scheme: dark)" srcset="docs/badges/license-dark.svg"><img alt="MIT license" src="docs/badges/license-light.svg" height="32"></picture></a>
</p>
<p>
<picture><source media="(prefers-color-scheme: dark)" srcset="docs/badges/kotlin-dark.svg"><img alt="Kotlin" src="docs/badges/kotlin-light.svg" height="32"></picture>
<picture><source media="(prefers-color-scheme: dark)" srcset="docs/badges/compose-dark.svg"><img alt="Jetpack Compose" src="docs/badges/compose-light.svg" height="32"></picture>
<picture><source media="(prefers-color-scheme: dark)" srcset="docs/badges/opencode-dark.svg"><img alt="OpenCode" src="docs/badges/opencode-light.svg" height="32"></picture>
</p>
</div>

cl0udly is an unofficial Android client and host for [OpenCode](https://opencode.ai/). On a supported 64-bit phone, it installs an Ubuntu 24.04 environment in [proot](https://github.com/termux/proot) and runs `opencode serve` locally. Prefer using your computer? Pair it with a computer running OpenCode and use the same mobile interface remotely.

> **Release candidate:** cl0udly is still in active development. Please report bugs and suggestions in [GitHub Issues](https://github.com/Karasichek/cl0udly-mobile/issues).

## Contents

- [Install](#install)
- [Choose how to run OpenCode](#choose-how-to-run-opencode)
- [Features](#features)
- [Screenshots](#screenshots)
- [Build and test](#build-and-test)
- [Project documentation](#project-documentation)
- [Limitations and security](#limitations-and-security)
- [License](#license)

## Install

1. Download the APK for your device from [GitHub Releases](https://github.com/Karasichek/cl0udly-mobile/releases/latest).
2. Install the APK. If Android asks, allow installation from the source you used to download it.
3. Open cl0udly and follow the setup prompts. The first local setup downloads Ubuntu and OpenCode, so keep an internet connection and allow enough free storage.
4. Sign in to a provider or configure a model, then start a chat.

The regular APK is for **arm64-v8a** phones and supports local OpenCode. Android **8.0 (API 26) or newer** is required. An **armv7** build is also published for older 32-bit devices, but it can only connect to OpenCode running on another device; it cannot host the local runtime.

## Choose how to run OpenCode

### Run locally on your phone

Use the arm64 APK. cl0udly downloads Ubuntu Base and the pinned OpenCode runtime on first launch, then manages the local server for you. No root access or separate terminal app is required.

### Connect to a computer

This mode is useful when you want to use a computer's existing OpenCode setup or when your phone cannot run the local runtime.

1. Put the phone and computer on the same trusted local network.
2. On the computer, run:

   ```sh
   curl -fsSL https://raw.githubusercontent.com/Karasichek/cl0udly-mobile/main/tools/connect-qr.sh | sh
   ```

3. In cl0udly, open **Remote devices → Add device → Scan QR code** and scan the code shown in the computer's terminal.
4. Keep the script running while connected. Press **Ctrl+C** in the terminal when you are done.

The script starts OpenCode on the local network and generates a connection password for that run. Use it only on a network you trust. If the phone cannot connect, check that both devices are on the same network and that the computer's firewall allows the server port. You can also add a device manually using the address and password printed by the script.

## Features

- **A full OpenCode chat on mobile:** browse projects and sessions, follow live agent output, and work with files from your phone.
- **Agents and research:** run subagents in parallel, inspect their steps and terminal output, and review file changes with per-file keep or undo. Research tools are also available for supported workflows.
- **Providers and models:** use OpenCode's provider integrations, sign in where supported, and configure custom OpenAI- or Anthropic-compatible endpoints. Available models, credentials, pricing and usage limits depend on the provider.
- **Phone tools:** let the agent use supported phone capabilities such as notifications, reminders, clipboard, location, camera, downloads and links. Phone tools can be managed in the app's settings.
- **Memory and usage:** keep assistant memory in Markdown and review token, cost and provider-usage information where available.
- **Projects and previews:** organize work by project and preview supported local project files in the app.
- **Backup and move:** export chats, sign-ins, memory, skills, projects and settings into an archive. Treat the archive as sensitive because it can contain authentication data.
- **Personalize the interface:** choose the cl0udly cloud-and-mascot theme or other available looks, and match the launcher icon to the selected look.

## Screenshots

| Personal assistant | Chat | Agent output |
|---|---|---|
| <img src="docs/screenshots/personal-assistant-light.png" width="240" alt="Personal assistant in the light theme"> | <img src="docs/screenshots/talk-anything-dark.png" width="240" alt="Chat screen in the dark theme"> | <img src="docs/screenshots/can-do-anything-dark.png" width="240" alt="Agent response in the dark theme"> |

| Customisable | Can use GitHub | Deep research |
|---|---|---|
| <img src="docs/screenshots/customizable-light.png" width="240" alt="Appearance customization screen"> | <img src="docs/screenshots/github-light.png" width="240" alt="GitHub integration screen"> | <img src="docs/screenshots/deep-research-light.png" width="240" alt="Deep research screen"> |

| Projects | Subagent settings | Phone tools |
|---|---|---|
| <img src="docs/screenshots/projects-dark.png" width="240" alt="Projects screen"> | <img src="docs/screenshots/subagents-settings-ru.jpg" width="240" alt="Subagent settings screen in Russian"> | <img src="docs/screenshots/phone-tools.png" width="240" alt="Phone tools screen"> |

## Build and test

To build cl0udly locally, you need **JDK 21** and **Android SDK Platform 37.1**.

```sh
# Run the JVM unit tests
./gradlew :app:testDebugUnitTest

# Build a debug APK
./gradlew :app:assembleDebug
```

The debug APK is written to `app/build/outputs/apk/debug/app-debug.apk`. GitHub Actions runs the tests on pushes and pull requests to `main`, and builds release APKs for version tags. See the [developer guide](docs/DEVELOPERS.md) for release builds, architecture details and runtime notes.

## Project documentation

- [Developer guide](docs/DEVELOPERS.md) — build requirements, source layout, runtime, API and testing.
- [Versioning and releases](docs/VERSIONING.md) — tag format, release stages and release checklist.
- [Release notes](docs/releases/) — changes included in each published version.
- [Third-party notices](THIRD_PARTY_NOTICES.md) — bundled components and their licenses.

## Limitations and security

- Local execution is **arm64-only**. The armv7 APK is a remote client, not a local runtime.
- OpenCode is pinned to **1.19.4** because the app's API client targets that version.
- `targetSdk` is intentionally **28**: the local proot runtime needs to execute binaries from app storage. The APK is distributed outside Google Play.
- cl0udly is an **unofficial** OpenCode client and is not affiliated with the OpenCode developers.
- Remote pairing uses a server exposed on your local network. Only pair over a network you trust, and stop the connection script when finished.
- Keep backup archives private; they may include sign-in and other account data.

## License

The app's own code is licensed under the [MIT License](LICENSE). Bundled third-party components — PRoot (GPL-2.0-or-later), talloc (LGPL-3.0-or-later), libandroid-shmem (BSD-3-Clause), AndroidX/Compose/OkHttp/Coil (Apache-2.0), the bundled fonts (SIL OFL 1.1) and the CA bundle (MPL-2.0) — are listed with their license texts in [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md). Ubuntu Base 24.04 and OpenCode (MIT) are downloaded at runtime, not redistributed.
