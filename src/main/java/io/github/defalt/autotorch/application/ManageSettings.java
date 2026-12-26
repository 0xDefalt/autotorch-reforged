package io.github.defalt.autotorch.application;

import io.github.defalt.autotorch.domain.AutoTorchSettings;

import java.io.IOException;

public final class ManageSettings {
    private final SettingsRepository repository;
    private AutoTorchSettings current = AutoTorchSettings.DEFAULTS;

    public ManageSettings(SettingsRepository repository) {
        this.repository = repository;
    }

    public void load() throws IOException {
        var saved = repository.load();
        if (saved.isPresent()) {
            current = saved.get();
        } else {
            save(AutoTorchSettings.DEFAULTS);
        }
    }

    public AutoTorchSettings current() {
        return current;
    }

    public void save(AutoTorchSettings settings) throws IOException {
        repository.save(settings);
        current = settings;
    }

    public void toggle() throws IOException {
        save(current.toggled());
    }
}
