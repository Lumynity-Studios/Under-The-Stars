package net.lumynitystudios.underthestars.core.util.client

import net.fabricmc.api.EnvType
import net.fabricmc.api.Environment
import net.lumynitystudios.underthestars.UnderTheStars
import net.minecraft.client.resources.model.ModelResourceLocation
import net.minecraft.resources.ResourceKey
import net.minecraft.world.item.Item

@Environment(EnvType.CLIENT)
object ModelUtil {

    @JvmStatic
    fun getCustomInvModel(prefix: String, key: ResourceKey<Item>): ModelResourceLocation {
        return asModelId("$prefix/${key.location().path}", "inventory")
    }

    @JvmStatic
    fun asModelId(path: String, variant: String): ModelResourceLocation {
        return ModelResourceLocation(UnderTheStars.ID, path, variant)
    }
}
