# AutoTorch Reforged 1.5.0

Port the client mod to Minecraft 26.3 on Fabric and keep automatic offhand torch placement, the toggle key and the status HUD.

## Approaches

Use Pane as the sole settings screen, opened through Mod Menu. Keeping Cloth Config as a fallback would let users configure the mod without Pane and would require maintaining two screens. The approved design replaces Cloth Config.

## Architecture

Put placement rules, immutable settings and the settings use case in the Java core. Wire the JSON, Minecraft, Fabric and Pane adapters at the client entrypoint. Preserve the existing JSON path, field names, defaults and legacy `accurateTorchPlacement` migration.

Group the six settings into Placement and HUD. Save persists the draft and returns to Mod Menu. Cancel and Escape discard it. Restore Defaults updates the draft and takes effect when saved. Keep the mod client-side and use Java 25.
