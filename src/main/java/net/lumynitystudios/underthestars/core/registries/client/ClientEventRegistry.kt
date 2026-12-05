package net.lumynitystudios.underthestars.core.registries.client

import com.mojang.blaze3d.vertex.PoseStack
import net.fabricmc.api.EnvType
import net.fabricmc.api.Environment
import net.fabricmc.fabric.api.client.model.loading.v1.ModelLoadingPlugin
import net.justmili.mcl.v1.api.event.client.ItemRenderEvents
import net.lumynitystudios.underthestars.core.references.UTSBlockItemIds
import net.lumynitystudios.underthestars.core.references.UTSItemIds
import net.lumynitystudios.underthestars.core.references.client.UTSModelIds
import net.lumynitystudios.underthestars.core.registries.ItemRegistry
import net.minecraft.client.resources.model.BakedModel
import net.minecraft.world.item.*

@Environment(EnvType.CLIENT)
object ClientEventRegistry {

    @JvmStatic
    fun init() {
        ModelLoadingPlugin.register { context: ModelLoadingPlugin.Context ->
            context.addModels(UTSModelIds.HAND_MALLOW)
            context.addModels(UTSModelIds.HAND_COOKED_MALLOW)
            context.addModels(UTSModelIds.HAND_BURNED_MALLOW)
            context.addModels(UTSModelIds.HAND_MALLOW_ON_STICK)
            context.addModels(UTSModelIds.HAND_COOKED_MALLOW_ON_STICK)
            context.addModels(UTSModelIds.HAND_BURNED_MALLOW_ON_STICK)
            context.addModels(UTSModelIds.HAND_SMORE)
        }

        ItemRenderEvents.MODIFY_MODEL.register{ stack: ItemStack, original: BakedModel, _: PoseStack, context: ItemDisplayContext ->
            if (!(context == ItemDisplayContext.GUI || context == ItemDisplayContext.GROUND || context == ItemDisplayContext.FIXED)) original
            //if (stack == ItemRegistry.MARSHMALLOW_ON_STICK) UTSModelIds.HAND_MALLOW_ON_STICK
            original
        }
    }
}
