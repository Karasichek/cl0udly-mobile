<div align="center">

<picture>
  <source media="(prefers-color-scheme: dark)" srcset="docs/banner-dark.svg">
  <img alt="cl0udly mobile — OpenCode on Android" src="docs/banner-light.svg" width="100%">
</picture>

<h3>Your own OpenCode server, right in your phone.</h3>

<p>
<a href="https://github.com/Karasichek/cl0udly-mobile/releases/latest"><picture><source media="(prefers-color-scheme: dark)" srcset="docs/badges/release-dark.svg"><img alt="release v0.0.3-rc-4" src="docs/badges/release-light.svg" height="32"></picture></a>
<a href="https://github.com/Karasichek/cl0udly-mobile/releases"><picture><source media="(prefers-color-scheme: dark)" srcset="docs/badges/downloads-dark.svg"><img alt="downloads" src="docs/badges/downloads-light.svg" height="32"></picture></a>
<picture><source media="(prefers-color-scheme: dark)" srcset="docs/badges/android-dark.svg"><img alt="Android 8+" src="docs/badges/android-light.svg" height="32"></picture>
<a href="LICENSE"><picture><source media="(prefers-color-scheme: dark)" srcset="docs/badges/license-dark.svg"><img alt="MIT license" src="docs/badges/license-light.svg" height="32"></picture></a>
</p>

<p>
<picture><source media="(prefers-color-scheme: dark)" srcset="docs/badges/kotlin-dark.svg"><img alt="Kotlin 2.4" src="docs/badges/kotlin-light.svg" height="32"></picture>
<picture><source media="(prefers-color-scheme: dark)" srcset="docs/badges/compose-dark.svg"><img alt="Jetpack Compose" src="docs/badges/compose-light.svg" height="32"></picture>
<picture><source media="(prefers-color-scheme: dark)" srcset="docs/badges/opencode-dark.svg"><img alt="OpenCode 1.19.4" src="docs/badges/opencode-light.svg" height="32"></picture>
</p>

<p>
<a href="https://github.com/Karasichek/cl0udly-mobile/releases/latest"><b>Download APK</b></a> ·
<a href="https://github.com/Karasichek/cl0udly-mobile/issues"><b>Issues</b></a> ·
<a href="https://github.com/Karasichek/cl0udly-mobile/releases"><b>Releases</b></a>
</p>

</div>

cl0udly unpacks Ubuntu 24.04 in proot (no root), starts `opencode serve` on `127.0.0.1` and gives it a mobile UI. You don't need a computer — but you can pair one and run OpenCode there instead.

Latest: **v0.0.3-rc-4** · Android 8+ · arm64. The armv7 build has no proot and only connects to a computer. Unofficial client.

## Install

1. Download the APK from [Releases](https://github.com/Karasichek/cl0udly-mobile/releases) and install it. Android will ask to allow installs from this source.
2. On first launch the app downloads Ubuntu Base and OpenCode, so you need internet and free space.
3. Pick a model. The free Zen models share a limit counted by the OpenCode service; the app offers other free options when it runs out.

Updates arrive inside the app. This is a release candidate — please report bugs in [Issues](https://github.com/Karasichek/cl0udly-mobile/issues).

## What it can do

- **Agents:** a team of OpenCode subagents running in parallel, with live steps, terminal output and per-file keep/undo after a task.
- **Skills and GitHub:** `/` picks a skill from a `SKILL.md` folder; sign in with a device code and the agent can clone, commit, push and open pull requests as you.
- **Phone tools:** an MCP server lets the agent send notifications, set reminders, use the clipboard, take photos, share files and open live previews. Every tool can be switched off.
- **Memory and usage:** facts live in markdown under `/root/memory`; a ring shows the 5-hour, weekly and monthly limits and what fills the context window.
- **Looks:** the default cl0udly look has pixel clouds and a small cloud mascot; other looks include Claude, Desktop and Terminal. The app icon can follow the look.
- **Your computer:** Remote devices → Add device → Scan QR code. On the computer run `curl -fsSL https://raw.githubusercontent.com/Karasichek/cl0udly-mobile/main/tools/connect-qr.sh | sh`; both devices must be on the same network.
- **Backup:** Settings → Backup & move saves chats, sign-ins, memory, skills, projects and settings in one file.

## Screenshots

| Your personal assistant! (light theme) | Talk about anything (dark theme) | Can do anything! (dark theme) |
|---|---|---|
| <img src="docs/screenshots/personal-assistant-light.png" width="240" alt="Your personal assistant! (light theme)"> | <img src="docs/screenshots/talk-anything-dark.png" width="240" alt="Talk about anything (dark theme)"> | <img src="docs/screenshots/can-do-anything-dark.png" width="240" alt="Can do anything! (dark theme)"> |

| Also uses you GitHub (light theme) | Absolutely Customizable (light theme) | Deep Research (light theme) |
|---|---|---|
| <img src="docs/screenshots/github-light.png" width="240" alt="Also uses you GitHub (light theme)"> | <img src="docs/screenshots/customizable-light.png" width="240" alt="Absolutely Customizable (light theme)"> | <img src="docs/screenshots/deep-research-light.png" width="240" alt="Deep Research (light theme)"> |

| Projects (dark theme) | Subagents (light theme) | Thimblerig (dark theme) |
|---|---|---|
| <img src="docs/screenshots/projects-dark.png" width="240" alt="Projects (dark theme)"> | <img src="docs/screenshots/subagents-light.png" width="240" alt="Subagents (light theme)"> | <img src="docs/screenshots/thimblerig-dark.png" width="240" alt="Thimblerig (dark theme)"> |

| Play with it! (dark theme) |
|---|
| <img src="docs/screenshots/play-with-it-dark.png" width="240" alt="Play with it! (dark theme)"> |

## How it works

- `runtime/` downloads the rootfs and OpenCode and runs them through proot (from Termux). A foreground service keeps the server alive. OpenCode is pinned to 1.19.4.
- `api/` is a REST and SSE client for OpenCode 1.x; `data/` holds chat state, models, usage, memory, skills, backup, updates and the phone MCP server.
- `ui/` contains the Compose screens and looks. `tools/connect-qr.sh` starts OpenCode on a computer and prints the QR code.
- `targetSdk` is 28 on purpose: newer SDKs forbid running binaries from the app's data directory, which proot needs.

## Build

```
./gradlew :app:assembleDebug
```

JDK 21 is required. GitHub Actions builds and publishes release APKs when a `v*` tag is pushed. Architecture, runtime internals, API notes and release details are in [docs/DEVELOPERS.md](docs/DEVELOPERS.md); tags and prerelease rules are in [docs/VERSIONING.md](docs/VERSIONING.md).

## License

The app's own code is MIT (see `LICENSE`). OpenCode mobile is an unofficial client, not affiliated with the OpenCode developers. It includes proot and libtalloc from Termux (GPL-2.0 / LGPL-3.0) and downloads Ubuntu Base 24.04 and OpenCode on first launch. Fonts: Google Sans Flex, Onest, Source Serif 4, Unbounded and JetBrains Mono, all SIL OFL 1.1.
