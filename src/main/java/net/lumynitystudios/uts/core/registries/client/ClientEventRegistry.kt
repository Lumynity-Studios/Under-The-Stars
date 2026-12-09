package net.lumynitystudios.uts.core.registries.client

import net.fabricmc.api.EnvType
import net.fabricmc.api.Environment
import net.fabricmc.fabric.api.client.model.loading.v1.ModelLoadingPlugin
import net.justmili.mcl.v1.api.event.client.ItemRenderEvents
import net.lumynitystudios.uts.content.mechanics.logic.client.ItemModelSwapper
import net.lumynitystudios.uts.core.references.client.UTSModelIds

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
        }
        ItemRenderEvents.MODIFY_MODEL.register { stack, original, _, context -> ItemModelSwapper.checkAndSwap(stack, original, context) }
    }
}
