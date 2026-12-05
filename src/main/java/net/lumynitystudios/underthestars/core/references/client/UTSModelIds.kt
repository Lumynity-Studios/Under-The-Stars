package net.lumynitystudios.underthestars.core.references.client

import net.fabricmc.api.EnvType
import net.fabricmc.api.Environment
import net.justmili.mcl.v1.lib.util.client.Models
import net.lumynitystudios.underthestars.UnderTheStars
import net.lumynitystudios.underthestars.core.references.UTSBlockItemIds
import net.lumynitystudios.underthestars.core.references.UTSItemIds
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
    @JvmField val HAND_SMORE = toHandModelId(UTSBlockItemIds.SMORE.item())

    internal fun toHandModelId(item: ResourceKey<Item>): ModelResourceLocation {
        return Models.toModelId(UnderTheStars.ID, "hand/${item.location().path}", Models.INVENTORY_VARIANT)
    }
}