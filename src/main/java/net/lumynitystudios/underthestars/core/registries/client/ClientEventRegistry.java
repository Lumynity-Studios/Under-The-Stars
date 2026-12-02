package net.lumynitystudios.underthestars.core.registries.client;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.justmili.mcl.v1.api.event.client.ItemRenderEvents;
import net.minecraft.world.item.ItemDisplayContext;

@Environment(EnvType.CLIENT)
public class ClientEventRegistry {

    public static void init() {

        ItemRenderEvents.MODIFY_MODEL.register((stack, original, pose, context) -> {
            if (!(context == ItemDisplayContext.GUI || context == ItemDisplayContext.GROUND || context == ItemDisplayContext.FIXED)) return original;
            //if (stack == ...) return ...
            return original;
        });
    }
}
