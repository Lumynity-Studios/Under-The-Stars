package net.lumynitystudios.underthestars.client;

import net.fabricmc.api.ClientModInitializer;
import net.lumynitystudios.underthestars.core.registries.client.ClientEventRegistry;

public class FabricClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        ClientEventRegistry.init();
    }
}
