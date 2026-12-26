package io.github.defalt.autotorch.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TorchPlacementPolicyTest {
    @Test
    void placesBelowTheLightThresholdOnDrySupportedBlocks() {
        var settings = AutoTorchSettings.DEFAULTS;

        assertTrue(TorchPlacementPolicy.shouldPlace(settings, 3, false, true));
        assertFalse(TorchPlacementPolicy.shouldPlace(settings, 4, false, true));
        assertFalse(TorchPlacementPolicy.shouldPlace(settings, 3, true, true));
        assertFalse(TorchPlacementPolicy.shouldPlace(settings, 3, false, false));
        assertFalse(TorchPlacementPolicy.shouldPlace(settings.toggled(), 3, false, true));
    }
}
