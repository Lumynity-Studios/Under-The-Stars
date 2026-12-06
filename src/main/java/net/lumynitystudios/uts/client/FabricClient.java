package net.lumynitystudios.uts.client;

import net.fabricmc.api.ClientModInitializer;
import net.lumynitystudios.uts.core.registries.client.ClientEventRegistry;

public class FabricClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        ClientEventRegistry.init();
    }
}
