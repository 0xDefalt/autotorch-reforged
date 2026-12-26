package io.github.defalt.autotorch.client.integration;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import io.github.defalt.autotorch.client.AutoTorchClient;

public class AutoTorchModMenu implements ModMenuApi {

    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return parent -> new AutoTorchConfigScreen(parent, AutoTorchClient.settings());
    }

}
