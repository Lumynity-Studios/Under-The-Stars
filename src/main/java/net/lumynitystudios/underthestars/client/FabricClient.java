package net.lumynitystudios.underthestars.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.model.loading.v1.ModelLoadingPlugin;
import net.lumynitystudios.underthestars.UnderTheStars;
import net.lumynitystudios.underthestars.core.registries.client.ClientEventRegistry;
import net.lumynitystudios.underthestars.core.util.client.ModelUtil;

public class FabricClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        ModelLoadingPlugin.register((context) -> {
            var variant = "inventory";
            context.addModels(ModelUtil.asModelId("hand/marshmallow", variant));
            context.addModels(ModelUtil.asModelId("hand/marshmallow_on_a_stick", variant));
            context.addModels(ModelUtil.asModelId("hand/cooked_marshmallow", variant));
            context.addModels(ModelUtil.asModelId("hand/cooked_marshmallow_on_a_stick", variant));
            context.addModels(ModelUtil.asModelId("hand/burned_marshmallow", variant));
            context.addModels(ModelUtil.asModelId("hand/burned_marshmallow_on_a_stick", variant));
            context.addModels(ModelUtil.asModelId("hand/smore", variant));
        });

        ClientEventRegistry.init();
    }
}
