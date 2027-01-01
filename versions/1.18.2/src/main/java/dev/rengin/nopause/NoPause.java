package dev.rengin.nopause;

import net.fabricmc.api.ClientModInitializer;

public final class NoPause implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        NoPauseConfig.load();
    }
}
