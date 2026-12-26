# Repository Guidelines

## Project Structure

AutoTorch Reforged is a client-side Fabric mod for Minecraft Java Edition. All Java packages live under `io.github.defalt.autotorch`.

- `src/main/java` contains torch placement rules and settings in `domain`, settings operations in `application`, and JSON persistence in `infrastructure/config`. Keep Minecraft APIs out of these layers.
- `src/client/java` contains the Fabric entry point, in-game torch placement, HUD rendering, and Mod Menu and Pane integration.
- `src/main/resources` contains `fabric.mod.json` and `assets/autotorch`, including the icon and English and Brazilian Portuguese translations. Unit tests mirror production packages under `src/test/java`.

## Build, Test, and Run Locally

Use JDK 25 and the checked-in Gradle wrapper. On Windows, replace `./gradlew` with `.\gradlew.bat`.

- `./gradlew build` compiles the mod, runs tests, and writes JARs to `build/libs/`. GitHub Actions runs this command on pull requests.
- `./gradlew test` runs the JUnit suite. To run one test class, use `./gradlew test --tests '*TorchPlacementPolicyTest'`.
- `./gradlew runClient` launches a Fabric development client. Check placement, keybind, HUD, or configuration changes in-game as applicable.

## Coding Style

Use four spaces for Java indentation and place opening braces on the same line. Follow existing names with `UpperCamelCase` for types, `lowerCamelCase` for methods and fields, and `UPPER_SNAKE_CASE` for constants. Update both `en_us.json` and `pt_br.json` when adding user-facing strings. The build defines no dedicated lint or formatting task.

## Testing

Use JUnit Jupiter on the JUnit Platform. Name test classes `*Test` and give methods descriptive names such as `placesBelowTheLightThresholdOnDrySupportedBlocks`. Cover relevant placement boundaries and settings compatibility when changing those areas. The build enforces no coverage threshold.

## Commits and Pull Requests

Follow recent history with short, imperative commit subjects prefixed with `feat:` or `fix:`, such as `fix: restore README content and badges`. In pull requests, summarize the behavior change, link relevant issues, and report automated and in-game checks. Include screenshots for visible HUD or configuration changes.
