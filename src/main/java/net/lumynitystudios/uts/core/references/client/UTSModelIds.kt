package net.lumynitystudios.uts.core.references.client

import net.fabricmc.api.EnvType
import net.fabricmc.api.Environment
import net.justmili.mcl.v1.client.resources.util.Models
import net.lumynitystudios.uts.UnderTheStars
import net.lumynitystudios.uts.core.references.UTSItemIds
import net.minecraft.client.resources.model.ModelResourceLocation
import net.minecraft.resources.ResourceKey
import net.minecraft.world.item.Item

@Environment(EnvType.CLIENT)
object UTSModelIds {
    @JvmField val HAND_MALLOW = toHandModelId(UTSItemIds.MALLOW)
    @JvmField val HAND_COOKED_MALLOW = toHandModelId(UTSItemIds.COOKED_MALLOW)
    @JvmField val HAND_BURNED_MALLOW = toHandModelId(UTSItemIds.BURNED_MALLOW)
    @JvmField val HAND_MALLOW_ON_STICK = toHandModelId(UTSItemIds.MALLOW_ON_STICK)
    @JvmField val HAND_COOKED_MALLOW_ON_STICK = toHandModelId(UTSItemIds.COOKED_MALLOW_ON_STICK)
    @JvmField val HAND_BURNED_MALLOW_ON_STICK = toHandModelId(UTSItemIds.BURNED_MALLOW_ON_STICK)

    internal fun toHandModelId(item: ResourceKey<Item>): ModelResourceLocation {
        return Models.toModelId(UnderTheStars.ID, "hand/${item.location().path}", Models.INVENTORY_VARIANT)
    }
}