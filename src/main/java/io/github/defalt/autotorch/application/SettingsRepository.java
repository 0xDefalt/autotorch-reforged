package io.github.defalt.autotorch.application;

import io.github.defalt.autotorch.domain.AutoTorchSettings;

import java.io.IOException;
import java.util.Optional;

public interface SettingsRepository {
    Optional<AutoTorchSettings> load() throws IOException;

    void save(AutoTorchSettings settings) throws IOException;
}
