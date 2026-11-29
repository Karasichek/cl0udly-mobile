<div align="center">

<picture>
  <source media="(prefers-color-scheme: dark)" srcset="https://raw.githubusercontent.com/mistqkw/cl0udly-mobile/main/docs/banner-dark.svg">
  <img alt="cl0udly mobile — OpenCode on Android" src="docs/banner-light.svg" width="100%">
</picture>

<h3>Your own OpenCode server, right in your phone.</h3>

<p>
<a href="../../releases/latest"><picture><source media="(prefers-color-scheme: dark)" srcset="https://raw.githubusercontent.com/mistqkw/cl0udly-mobile/main/docs/badges/release-dark.svg"><img alt="release v0.0.2 beta-3" src="https://raw.githubusercontent.com/mistqkw/cl0udly-mobile/main/docs/badges/release-light.svg" height="32"></picture></a>
<a href="../../releases"><picture><source media="(prefers-color-scheme: dark)" srcset="https://raw.githubusercontent.com/mistqkw/cl0udly-mobile/main/docs/badges/downloads-dark.svg"><img alt="downloads" src="https://raw.githubusercontent.com/mistqkw/cl0udly-mobile/main/docs/badges/downloads-light.svg" height="32"></picture></a>
<picture><source media="(prefers-color-scheme: dark)" srcset="https://raw.githubusercontent.com/mistqkw/cl0udly-mobile/main/docs/badges/android-dark.svg"><img alt="Android 8+" src="https://raw.githubusercontent.com/mistqkw/cl0udly-mobile/main/docs/badges/android-light.svg" height="32"></picture>
<a href="LICENSE"><picture><source media="(prefers-color-scheme: dark)" srcset="https://raw.githubusercontent.com/mistqkw/cl0udly-mobile/main/docs/badges/license-dark.svg"><img alt="MIT license" src="https://raw.githubusercontent.com/mistqkw/cl0udly-mobile/main/docs/badges/license-light.svg" height="32"></picture></a>
</p>

<p>
<picture><source media="(prefers-color-scheme: dark)" srcset="https://raw.githubusercontent.com/mistqkw/cl0udly-mobile/main/docs/badges/kotlin-dark.svg"><img alt="Kotlin 2.4" src="https://raw.githubusercontent.com/mistqkw/cl0udly-mobile/main/docs/badges/kotlin-light.svg" height="32"></picture>
<picture><source media="(prefers-color-scheme: dark)" srcset="https://raw.githubusercontent.com/mistqkw/cl0udly-mobile/main/docs/badges/compose-dark.svg"><img alt="Jetpack Compose" src="https://raw.githubusercontent.com/mistqkw/cl0udly-mobile/main/docs/badges/compose-light.svg" height="32"></picture>
<picture><source media="(prefers-color-scheme: dark)" srcset="https://raw.githubusercontent.com/mistqkw/cl0udly-mobile/main/docs/badges/opencode-dark.svg"><img alt="OpenCode 1.19.4" src="https://raw.githubusercontent.com/mistqkw/cl0udly-mobile/main/docs/badges/opencode-light.svg" height="32"></picture>
<picture><source media="(prefers-color-scheme: dark)" srcset="https://raw.githubusercontent.com/mistqkw/cl0udly-mobile/main/docs/badges/abi-dark.svg"><img alt="arm64 and armv7" src="https://raw.githubusercontent.com/mistqkw/cl0udly-mobile/main/docs/badges/abi-light.svg" height="32"></picture>
<picture><source media="(prefers-color-scheme: dark)" srcset="https://raw.githubusercontent.com/mistqkw/cl0udly-mobile/main/docs/badges/unofficial-dark.svg"><img alt="unofficial client" src="https://raw.githubusercontent.com/mistqkw/cl0udly-mobile/main/docs/badges/unofficial-light.svg" height="32"></picture>
</p>

<p>
<a href="../../releases/latest"><b>Download APK</b></a> ·
<a href="../../issues"><b>Issues</b></a> ·
<a href="../../releases"><b>Releases</b></a>
</p>

</div>

---

An Android app that runs its own OpenCode server on the phone. It unpacks Ubuntu 24.04 in proot (no root), starts `opencode serve` on `127.0.0.1` and gives it a mobile UI. You don't need a computer, but you can also connect to OpenCode running on one.

**Current version: v0.0.2 beta-3.** Android 8+, arm64. The armv7 build has no proot and only connects to a computer. Unofficial client.

---

## ✨ Features

### 🤖 Team of agents
Turn on a team in Settings → Capabilities → Team. Either define the helpers yourself (name, role, model) or let the main agent decide how many it needs and which models to use. Helpers run in parallel as OpenCode subagents, and the chat shows what each one is doing.

### 💻 Live terminal and review
The agent's work is one summary line that opens into a card of steps; each step opens to show the command and its output, the diff or the thought. Command output appears in the chat while it runs. After a task, Changes lets you keep or undo each edited file. Search looks inside messages and memory.

### 🧩 Skills
Type `/` in the chat to pick a skill or command. Skills are regular `SKILL.md` folders, so you can import the ones you use in Claude or ChatGPT (`.zip`, `.skill` or `SKILL.md`), paste the instructions of a custom GPT or a Claude project, or ask the agent to write a new skill in the chat.

### 🐙 GitHub
Sign in once with a device code. The app installs git and the GitHub CLI in Ubuntu and sets git to your name and noreply email. After that the agent can clone, commit, push and open pull requests as you. It is told never to add Co-Authored-By or other AI attribution.

### 📱 Phone tools
The app exposes an MCP server to the agent, so it can show notifications, set reminders and alarms, read and fill the clipboard, take a photo, get your location, save files to Downloads and share them. Each tool can be switched off. Sites the agent builds open in a live preview inside the app.

### 📊 Usage
A ring in the top bar shows the 5-hour, weekly and monthly limits you set, and what fills the context window (system prompt, tools, MCP, skills, memory, messages). The composer can show an estimated cost before you send.

### ⏸️ Interrupted tasks
If Android kills the server in the middle of a task, the chat offers Continue or Cancel when you come back. Progress can also be shown on the lock screen, with Allow and Deny buttons for permission requests.

### 🎨 Interfaces
The default look is cl0udly: graphite with quiet pixel clouds and a small cloud that acts out what the agent is doing. It reacts to taps, petting, shaking and charging, dresses up for holidays and has its own room with ping-pong. In this look the assistant introduces itself as cl0udly and names its real model when asked. All of it can be tuned in Settings → cl0udly. Several other looks are in Settings, including OpenCode Desktop and OpenCode Terminal. The app icon can follow the look.

### 🖥️ Your computer
Remote devices → Add device → Scan QR code. On the computer run `curl -fsSL https://raw.githubusercontent.com/mistqkw/cl0udly-mobile/main/tools/connect-qr.sh | sh`: it starts OpenCode 1.x on your local network with a new password and prints a QR code. The phone and computer need to be on the same network.

### 🧠 Memory
The agent keeps facts in markdown files under `/root/memory` and sorts them by topic. You can view and edit them in Settings → Memory.

### 🔌 Models
OpenCode Zen and Go (sign in from the app), the free models, GitHub Copilot, Pollinations without an account, or your own key for any provider OpenCode supports.

### 🔄 Updates and backup
The app checks GitHub releases and installs updates with one tap. Settings → Backup & move saves chats, sign-ins, memory, skills, projects and settings into one file you can restore on another phone.

---

## 📸 Screenshots

<div align="center">

<table>
  <tr>
    <td align="center"><b>Home</b><br><img src="docs/screenshots/cloud-home.png" width="240" alt="Home"></td>
    <td align="center"><b>Agent steps</b><br><img src="docs/screenshots/cloud-steps.png" width="240" alt="The agent's steps with command output"></td>
    <td align="center"><b>The cloud's room</b><br><img src="docs/screenshots/cloud-room.png" width="240" alt="The mascot's room"></td>
  </tr>
  <tr>
    <td align="center"><b>Usage</b><br><img src="docs/screenshots/usage.png" width="240" alt="Usage"></td>
    <td align="center"><b>Providers</b><br><img src="docs/screenshots/providers.png" width="240" alt="Providers"></td>
    <td align="center"><b>Phone tools</b><br><img src="docs/screenshots/phone-tools.png" width="240" alt="Phone tools"></td>
  </tr>
  <tr>
    <td align="center"><b>Skills</b><br><img src="docs/screenshots/skills.png" width="240" alt="Skills"></td>
    <td align="center"><b>Memory</b><br><img src="docs/screenshots/memory.png" width="240" alt="Memory"></td>
    <td align="center"><b>Looks</b><br><img src="docs/screenshots/interfaces.png" width="240" alt="Interfaces"></td>
  </tr>
</table>

<details>
<summary><b>More looks</b></summary>

<table>
  <tr>
    <td align="center"><b>Claude</b><br><img src="docs/screenshots/claude-chat.png" width="240" alt="Claude look"></td>
    <td align="center"><b>Desktop</b><br><img src="docs/screenshots/desktop-chat.png" width="240" alt="Desktop look"></td>
    <td align="center"><b>Terminal</b><br><img src="docs/screenshots/terminal-chat.png" width="240" alt="Terminal look"></td>
  </tr>
</table>

</details>

</div>

---

## 📥 Install

1. Download the APK from [Releases](../../releases) and install it. Android will ask you to allow installs from this source.
2. On first launch the app downloads Ubuntu Base and OpenCode, so you need internet and free space.
3. Pick a model. The free Zen models share a limit that the OpenCode service counts on its side. When it runs out, the app offers other free options.

Next updates arrive inside the app.

This is a beta and there are bugs. Please report them in [Issues](../../issues).

---

## ⚙️ How it works

- `runtime/` downloads and unpacks the rootfs and OpenCode and runs them through proot (taken from Termux, shipped as `libproot.so` in `jniLibs`). `ServerService` is a foreground service that keeps the server alive.
- `api/` is a REST and SSE client for OpenCode 1.x.
- `data/` holds chat state from SSE, the model catalog, usage tracking, memory, skills, GitHub sign-in, the phone MCP server (`PhoneBridge`), backup and updates.
- `ui/` contains the Compose screens. Looks are defined in `ui/theme/Looks.kt`.
- `tools/connect-qr.sh` starts OpenCode on a computer and prints the QR code for the app.
- `tools/promo/` has the scripts that render the promo video and banners.

OpenCode is pinned to 1.19.4 (`RuntimeController.OC_VERSION`), the version the client is tested against.

`targetSdk` is 28 on purpose: from 29 on, Android does not allow running binaries from the app's data directory, and proot needs that (Termux does the same). For the same reason the app is distributed as an APK and not through Google Play.

---

## 🛠 Build

```
./gradlew :app:assembleDebug
```

JDK 21 is required. Release builds are made by GitHub Actions when a `v*` tag is pushed (`.github/workflows/release.yml`).

---

## 🧪 Not tested yet

Phones other than a Pixel, Android 14–16 on other firmware, light themes of every look, Copilot on paid plans, and restoring a backup on a different phone.

---

## 📄 License

The app's own code is MIT (see `LICENSE`).

OpenCode mobile is an unofficial client and is not affiliated with the OpenCode developers. "OpenCode" is the name of their project (MIT). The app includes proot and libtalloc from Termux (GPL-2.0 / LGPL-3.0), whose sources are in the Termux project, and downloads Ubuntu Base 24.04 and OpenCode on first launch. Those components keep their own licenses. Fonts: Google Sans Flex, Source Serif 4, Unbounded and JetBrains Mono, all SIL OFL 1.1.

---

## ⭐ Star history

<div align="center">

<a href="https://star-history.com/#mistqkw/cl0udly-mobile&Date">
  <img alt="Star history of cl0udly mobile" src="https://api.star-history.com/svg?repos=mistqkw/cl0udly-mobile&type=Date" width="100%">
</a>

</div>
