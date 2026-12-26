package io.github.defalt.autotorch.domain;

public final class TorchPlacementPolicy {
    private TorchPlacementPolicy() {
    }

    public static boolean shouldPlace(AutoTorchSettings settings, int blockLight, boolean hasFluid, boolean hasSupport) {
        return settings.enabled() && blockLight < settings.lightLevel() && !hasFluid && hasSupport;
    }
}
