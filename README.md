<p align="center">
  <img src="src/main/resources/assets/autotorch/icon.png" alt="AutoTorch icon" width="112">
</p>

<h1 align="center">Defalt's AutoTorch Reforged</h1>

<p align="center">Automatically place torches from your offhand as you explore Minecraft.</p>

<p align="center">
  <a href="#download-and-install">Download</a> ·
  <a href="#configuration">Configuration</a> ·
  <a href="#build-from-source">Build from source</a> ·
  <a href="https://github.com/0xDefalt/autotorch-reforged/issues">Report an issue</a>
</p>

## Download and install

Find a build for your Minecraft version on [Modrinth](https://modrinth.com/mod/defalts-autotorch-reforged/versions) or in [GitHub Releases](https://github.com/0xDefalt/autotorch-reforged/releases). Development builds are available as artifacts from successful [CI runs](https://github.com/0xDefalt/autotorch-reforged/actions/workflows/ci.yml?query=branch%3Adev).

**AutoTorch 1.5.0 targets Minecraft Java Edition 26.3.** Launch your instance with Java 25 and [Fabric Loader](https://fabricmc.net/use/installer/) 0.19.5 or newer. Put the AutoTorch JAR and the following Fabric mods for 26.3 in the instance's `mods` folder.

| Dependency | Minimum version |
| --- | --- |
| [Fabric API](https://modrinth.com/mod/fabric-api) | `0.166.2+26.3` |
| [Mod Menu](https://modrinth.com/mod/modmenu) | `21.0.2` |
| [Pane](https://modrinth.com/mod/pane) | `0.5.3` |

Install AutoTorch on the client.

## Features

### Torch placement

- Equip a regular torch or a soul torch in your offhand. AutoTorch places it when block light at your feet falls below the configured threshold and the block can support a torch.
- Press **Left Alt** to toggle AutoTorch. You can change the shortcut in Minecraft's key bindings.
- Enable accurate placement to aim down during placement.

### Status HUD

- See whether AutoTorch is **ON** or **OFF** while playing.
- Hide the status or move it using its X and Y coordinates.

## Configuration

In **Mod Menu**, select **Defalt's AutoTorch Reforged** and click **Configure**. The Pane screen is available in English and Brazilian Portuguese.

| Section | Setting | Default |
| --- | --- | --- |
| Placement | Enable AutoTorch | On |
| Placement | Minimum block light | `4` (range `1–14`) |
| Placement | Accurate torch placement | Off |
| HUD | Show status | On |
| HUD | Status X and Y positions | `4, 4` (each `0–1000`) |

**Save** applies changes. **Cancel** or **Esc** discards them. **Restore defaults** fills the form with the original values so you can review them before saving.

AutoTorch reads existing settings from `config/defalt-autotorch-reforged.json` when you upgrade.

## Build from source

With **JDK 25** selected, build and run the tests using the Gradle wrapper.

```sh
./gradlew build
```

On Windows, use `.\gradlew.bat build`. The installable JAR is in `build/libs/`. Use `./gradlew runClient` or `.\gradlew.bat runClient` to launch a development client.

## Credits and license

Defalt's AutoTorch Reforged is a fork of [necessary129/minecraft-autotorch](https://github.com/necessary129/minecraft-autotorch). The project is licensed under the [GNU Lesser General Public License v3.0 or later](LICENSE).
