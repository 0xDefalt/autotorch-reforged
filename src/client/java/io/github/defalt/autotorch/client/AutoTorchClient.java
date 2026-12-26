package io.github.defalt.autotorch.client;

import com.mojang.blaze3d.platform.InputConstants;
import io.github.defalt.autotorch.application.ManageSettings;
import io.github.defalt.autotorch.client.render.AutoTorchHudRenderer;
import io.github.defalt.autotorch.client.torch.AutoTorchPlacement;
import io.github.defalt.autotorch.infrastructure.config.JsonSettingsRepository;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;

@Environment(EnvType.CLIENT)
public class AutoTorchClient implements ClientModInitializer {

    private static final Logger LOGGER = LoggerFactory.getLogger("autotorch");
    private static final ManageSettings SETTINGS = new ManageSettings(new JsonSettingsRepository(
            FabricLoader.getInstance().getConfigDir().resolve(JsonSettingsRepository.FILE_NAME)
    ));

    public static ManageSettings settings() {
        return SETTINGS;
    }

    @Override
    public void onInitializeClient() {
        try {
            SETTINGS.load();
        } catch (IOException exception) {
            LOGGER.warn("Could not load AutoTorch settings", exception);
        }

        var category = KeyMapping.Category.register(Identifier.fromNamespaceAndPath("autotorch", "main"));
        var toggleKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "autotorch.autotorch.toggle", InputConstants.KEY_LALT, category
        ));
        AutoTorchHudRenderer.register(SETTINGS);
        ClientTickEvents.END_CLIENT_TICK.register(client -> tick(client, toggleKey));
    }

    private void tick(Minecraft client, KeyMapping toggleKey) {
        if (client.player == null || client.level == null) {
            return;
        }
        if (toggleKey.consumeClick()) {
            try {
                SETTINGS.toggle();
            } catch (IOException exception) {
                LOGGER.warn("Could not save AutoTorch settings", exception);
            }
        }
        AutoTorchPlacement.tryPlace(client, SETTINGS.current());
    }

}
