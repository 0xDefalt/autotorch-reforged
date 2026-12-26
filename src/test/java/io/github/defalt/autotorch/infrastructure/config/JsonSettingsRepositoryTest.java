package io.github.defalt.autotorch.infrastructure.config;

import io.github.defalt.autotorch.application.ManageSettings;
import io.github.defalt.autotorch.domain.AutoTorchSettings;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class JsonSettingsRepositoryTest {
    @TempDir
    Path directory;

    @Test
    void loadsLegacySettingsAndKeepsDefaultsForMissingFields() throws IOException {
        Path path = directory.resolve(JsonSettingsRepository.FILE_NAME);
        Files.writeString(path, """
                {"accurateTorchPlacement": true, "lightLevel": 99, "hudX": -5, "hudY": 3000}
                """);
        var repository = new JsonSettingsRepository(path);
        var expected = new AutoTorchSettings(true, true, 14, true, 0, 1000);

        assertEquals(expected, repository.load().orElseThrow());

        repository.save(expected);
        assertEquals(expected, repository.load().orElseThrow());
        String saved = Files.readString(path);
        assertTrue(saved.contains("\"accuratePlacement\""));
        assertFalse(saved.contains("\"accurateTorchPlacement\""));
    }

    @Test
    void prefersTheCurrentFieldOverTheLegacyField() throws IOException {
        Path path = directory.resolve(JsonSettingsRepository.FILE_NAME);
        Files.writeString(path, """
                {"accuratePlacement": false, "accurateTorchPlacement": true}
                """);
        assertEquals(AutoTorchSettings.DEFAULTS, new JsonSettingsRepository(path).load().orElseThrow());
    }

    @Test
    void createsDefaultsAndPersistsTheToggle() throws IOException {
        Path path = directory.resolve("config").resolve(JsonSettingsRepository.FILE_NAME);
        var repository = new JsonSettingsRepository(path);
        var settings = new ManageSettings(repository);

        settings.load();
        assertEquals(AutoTorchSettings.DEFAULTS, repository.load().orElseThrow());

        settings.toggle();
        assertEquals(AutoTorchSettings.DEFAULTS.toggled(), settings.current());
        assertEquals(settings.current(), repository.load().orElseThrow());
    }

    @Test
    void failedSaveLeavesTheCurrentSettingsInPlace() throws IOException {
        Path file = Files.createFile(directory.resolve("blocked"));
        var settings = new ManageSettings(new JsonSettingsRepository(file.resolve(JsonSettingsRepository.FILE_NAME)));

        assertThrows(IOException.class, settings::toggle);
        assertEquals(AutoTorchSettings.DEFAULTS, settings.current());
    }

    @Test
    void malformedFileRemainsAvailableForRecovery() throws IOException {
        Path path = directory.resolve(JsonSettingsRepository.FILE_NAME);
        String malformed = "{\"lightLevel\": \"invalid\"}";
        Files.writeString(path, malformed);
        var settings = new ManageSettings(new JsonSettingsRepository(path));

        assertThrows(IOException.class, settings::load);
        assertEquals(AutoTorchSettings.DEFAULTS, settings.current());
        assertEquals(malformed, Files.readString(path));
    }
}
