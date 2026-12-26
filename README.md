# Defalt's AutoTorch Reforged

[![Fabric](https://img.shields.io/badge/Fabric-mod_loader-796b5d)](https://github.com/topics/fabric)
[![Minecraft](https://img.shields.io/badge/Minecraft-26.3-5b8731)](https://github.com/topics/minecraft)
[![Mod](https://img.shields.io/badge/Mod-client--side-b4befe)](https://github.com/topics/mod)

Java mod with primary purpose of automatically placing torches.

## Download

Download AutoTorch from [GitHub Releases](https://github.com/0xDefalt/autotorch-reforged/releases) or [Modrinth](https://modrinth.com/mod/defalts-autotorch-reforged/versions).

### Requirements

- Minecraft Java Edition 26.3 and Java 25
- Fabric Loader 0.19.5 or newer
- Fabric API 0.166.2+26.3 or newer
- Mod Menu 21.0.2 or newer
- Pane 0.5.3 or newer for Minecraft 26.3 Fabric

Place the mod and its dependencies in your client's `mods` folder.

## Features

- Client-side only
- In-game config screen via Mod Menu + Pane
- Automatic torch placement from offhand
- Toggle AutoTorch with a keybind
- Configurable minimum light level
- Accurate torch placement option
- Persistent HUD status
- HUD visibility control
- HUD X/Y position control

## Configuration

Open `Mod Menu -> Defalt's AutoTorch Reforged -> Configure`.

### Available settings

- `Enable AutoTorch`
- `Minimum block light`
- `Enable accurate torch placement`
- `Show status`
- `Status X position`
- `Status Y position`

The config file is at `config/defalt-autotorch-reforged.json`.

## Build from source

Use JDK 25 and run `./gradlew build` (`.\gradlew.bat build` on Windows).

## Credits

This project is a fork of [necessary129/minecraft-autotorch](https://github.com/necessary129/minecraft-autotorch).

## License

[GNU Lesser General Public License v3.0 or later](LICENSE).
