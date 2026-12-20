package net.lumynitystudios.uts.content.mechanics.logic.client

import net.justmili.mcl.v1.client.resources.util.Models
import net.lumynitystudios.uts.core.references.client.UTSModelIds
import net.lumynitystudios.uts.core.registries.ItemRegistry
import net.minecraft.client.resources.model.BakedModel
import net.minecraft.world.item.ItemDisplayContext
import net.minecraft.world.item.ItemStack

object ItemModelSwap {

    fun checkAndSwap(stack: ItemStack, original: BakedModel, context: ItemDisplayContext): BakedModel? {
        if (context == ItemDisplayContext.GUI || context == ItemDisplayContext.GROUND || context == ItemDisplayContext.FIXED) return original
        return when (stack.item) {
            ItemRegistry.MALLOW -> Models.getModelById(UTSModelIds.HAND_MALLOW, original)
            ItemRegistry.COOKED_MALLOW -> Models.getModelById(UTSModelIds.HAND_COOKED_MALLOW, original)
            ItemRegistry.BURNED_MALLOW -> Models.getModelById(UTSModelIds.HAND_BURNED_MALLOW, original)
            ItemRegistry.MALLOW_ON_STICK -> Models.getModelById(UTSModelIds.HAND_MALLOW_ON_STICK, original)
            ItemRegistry.COOKED_MALLOW_ON_STICK -> Models.getModelById(UTSModelIds.HAND_COOKED_MALLOW_ON_STICK, original)
            ItemRegistry.BURNED_MALLOW_ON_STICK -> Models.getModelById(UTSModelIds.HAND_BURNED_MALLOW_ON_STICK, original)
            else -> original
        }
    }
}