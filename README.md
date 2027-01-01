# NoPause

A lightweight Fabric mod that prevents Minecraft from automatically pausing when its window loses focus.

## Supported Minecraft versions

- 1.16.5
- 1.18.2
- 1.20.1
- 1.21.1
- 1.21.4
- 1.21.11

## Behavior

NoPause is intended to keep the game running when switching to another application (for example, a browser or Discord). Opening the in-game pause menu with **Esc** remains a normal manual pause.

## Build

Each Minecraft version has an independent Gradle project under `versions/<minecraft-version>`.

```bash
cd versions/1.21.1
gradle build
```

The built mod JAR is written to that version's `build/libs` directory.

## License

MIT. See [LICENSE](LICENSE).
