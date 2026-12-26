package io.github.defalt.autotorch.infrastructure.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import io.github.defalt.autotorch.application.SettingsRepository;
import io.github.defalt.autotorch.domain.AutoTorchSettings;

import java.io.IOException;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Optional;

public final class JsonSettingsRepository implements SettingsRepository {
    public static final String FILE_NAME = "defalt-autotorch-reforged.json";
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private final Path path;

    public JsonSettingsRepository(Path path) {
        this.path = path.toAbsolutePath();
    }

    @Override
    public Optional<AutoTorchSettings> load() throws IOException {
        try (var reader = Files.newBufferedReader(path)) {
            var root = JsonParser.parseReader(reader);
            if (!root.isJsonObject()) {
                throw new IOException("Expected a settings object in " + path);
            }
            var json = root.getAsJsonObject();
            var defaults = AutoTorchSettings.DEFAULTS;
            String accuratePlacement = json.has("accuratePlacement") ? "accuratePlacement" : "accurateTorchPlacement";
            return Optional.of(new AutoTorchSettings(
                    setting(json, "enabled", Boolean.class, defaults.enabled()),
                    setting(json, accuratePlacement, Boolean.class, defaults.accuratePlacement()),
                    setting(json, "lightLevel", Integer.class, defaults.lightLevel()),
                    setting(json, "hudVisible", Boolean.class, defaults.hudVisible()),
                    setting(json, "hudX", Integer.class, defaults.hudX()),
                    setting(json, "hudY", Integer.class, defaults.hudY())
            ));
        } catch (NoSuchFileException exception) {
            return Optional.empty();
        } catch (JsonParseException | IllegalStateException exception) {
            throw new IOException("Could not read settings from " + path, exception);
        }
    }

    private static <T> T setting(JsonObject json, String name, Class<T> type, T defaultValue) {
        T value = GSON.fromJson(json.get(name), type);
        return value == null ? defaultValue : value;
    }

    @Override
    public void save(AutoTorchSettings settings) throws IOException {
        Path directory = Files.createDirectories(path.getParent());
        Path temporary = Files.createTempFile(directory, FILE_NAME, ".tmp");
        try {
            Files.writeString(temporary, GSON.toJson(settings));
            try {
                Files.move(temporary, path, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            } catch (AtomicMoveNotSupportedException exception) {
                Files.move(temporary, path, StandardCopyOption.REPLACE_EXISTING);
            }
        } finally {
            Files.deleteIfExists(temporary);
        }
    }
}
