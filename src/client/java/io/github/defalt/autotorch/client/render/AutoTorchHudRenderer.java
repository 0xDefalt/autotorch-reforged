package io.github.defalt.autotorch.client.render;

import io.github.defalt.autotorch.application.ManageSettings;
import io.github.defalt.autotorch.domain.AutoTorchSettings;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public final class AutoTorchHudRenderer {

    private static final Identifier STATUS_HUD_ID = Identifier.fromNamespaceAndPath("autotorch", "status");
    private static final int STATUS_BACKGROUND = 0x4D000000;
    private static final int STATUS_PADDING = 2;
    private static final Component STATUS_ON = status("autotorch.status.on", 0xA6E3A1);
    private static final Component STATUS_OFF = status("autotorch.status.off", 0xF38BA8);

    private AutoTorchHudRenderer() {
    }

    public static void register(ManageSettings settings) {
        HudElementRegistry.addLast(STATUS_HUD_ID, (context, deltaTracker) -> render(context, settings.current()));
    }

    private static void render(GuiGraphicsExtractor context, AutoTorchSettings settings) {
        Minecraft client = Minecraft.getInstance();
        if (client.player == null || client.level == null || !settings.hudVisible()) {
            return;
        }

        var font = client.font;
        Component status = settings.enabled() ? STATUS_ON : STATUS_OFF;
        int x = settings.hudX();
        int y = settings.hudY();
        context.fill(x - STATUS_PADDING, y - STATUS_PADDING,
                x + font.width(status) + STATUS_PADDING, y + font.lineHeight + STATUS_PADDING, STATUS_BACKGROUND);
        context.text(font, status, x, y, 0xFFFFFFFF, true);
    }

    private static Component status(String key, int color) {
        return Component.empty()
                .append(Component.literal("AutoTorch: ").withColor(0xAAAAAA))
                .append(Component.translatable(key).withColor(color));
    }
}
