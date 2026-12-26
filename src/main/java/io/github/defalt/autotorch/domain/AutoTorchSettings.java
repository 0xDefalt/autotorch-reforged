package io.github.defalt.autotorch.domain;

public record AutoTorchSettings(
        boolean enabled,
        boolean accuratePlacement,
        int lightLevel,
        boolean hudVisible,
        int hudX,
        int hudY
) {
    public static final int MIN_LIGHT_LEVEL = 1;
    public static final int MAX_LIGHT_LEVEL = 14;
    public static final int MIN_HUD_POSITION = 0;
    public static final int MAX_HUD_POSITION = 1000;
    public static final AutoTorchSettings DEFAULTS = new AutoTorchSettings(true, false, 4, true, 4, 4);

    public AutoTorchSettings {
        lightLevel = Math.clamp(lightLevel, MIN_LIGHT_LEVEL, MAX_LIGHT_LEVEL);
        hudX = Math.clamp(hudX, MIN_HUD_POSITION, MAX_HUD_POSITION);
        hudY = Math.clamp(hudY, MIN_HUD_POSITION, MAX_HUD_POSITION);
    }

    public AutoTorchSettings toggled() {
        return new AutoTorchSettings(!enabled, accuratePlacement, lightLevel, hudVisible, hudX, hudY);
    }
}
