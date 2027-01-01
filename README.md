# NoPause

**Keep Minecraft running when you switch to another application.**

NoPause is a lightweight, client-side Fabric mod. When enabled, it disables Minecraft's **Pause on Lost Focus** behavior, so the game keeps running while you use a browser, Discord, or another window.

## Supported Minecraft versions

| Minecraft | Loader |
|---|---|
| 1.16.5 | Fabric |
| 1.18.2 | Fabric |
| 1.20.1 | Fabric |
| 1.21.1 | Fabric |
| 1.21.4 | Fabric |
| 1.21.11 | Fabric |

Each version is built as a separate JAR. Install only the JAR matching your Minecraft version.

## Features

- Enabled by default.
- Small **NoPause: ON/OFF** switch in the bottom-left corner of the in-game pause menu.
- The switch takes effect immediately and remembers its state after restarting Minecraft.
- Turning NoPause off restores the pre-mod **Pause on Lost Focus** setting.
- Pressing **Esc** still opens the normal pause menu. NoPause only changes what happens when the game window loses focus.
- Client-side only; it is not required on servers.

## Installation

1. Install Fabric Loader for your Minecraft version.
2. Download the matching NoPause JAR from [GitHub Releases](https://github.com/RenG1n/NoPause/releases).
3. Put the JAR into your Minecraft `mods` folder.
4. Launch the Fabric profile.

## Configuration

The in-game pause menu has a switch in its bottom-left corner:

- **NoPause: ON** — the game continues when you switch windows.
- **NoPause: OFF** — the original Minecraft focus-pause setting is restored.

The enabled state and the original vanilla setting are stored in `config/nopause.properties`.

## Build from source

Each supported version has its own Gradle project:

```bash
cd versions/1.21.1
gradle build
```

The JAR is created in `versions/1.21.1/build/libs/`. Replace `1.21.1` with the desired version.

## License

MIT — see [LICENSE](LICENSE).
