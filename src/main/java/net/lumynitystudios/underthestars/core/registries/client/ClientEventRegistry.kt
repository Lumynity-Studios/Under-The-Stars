package net.lumynitystudios.underthestars.core.registries.client

import com.mojang.blaze3d.vertex.PoseStack
import net.fabricmc.api.EnvType
import net.fabricmc.api.Environment
import net.fabricmc.fabric.api.client.model.loading.v1.ModelLoadingPlugin
import net.justmili.mcl.v1.api.event.client.ItemRenderEvents
import net.justmili.mcl.v1.api.event.client.ItemRenderEvents.ModifyModel
import net.justmili.mcl.v1.lib.util.client.Models
import net.lumynitystudios.underthestars.UnderTheStars
import net.lumynitystudios.underthestars.core.references.UTSBlockItemIds
import net.lumynitystudios.underthestars.core.references.UTSItemIds
import net.minecraft.client.resources.model.BakedModel
import net.minecraft.client.resources.model.ModelResourceLocation
import net.minecraft.resources.ResourceKey
import net.minecraft.world.item.*

@Environment(EnvType.CLIENT)
object ClientEventRegistry {

    @JvmStatic
    fun init() {
        ModelLoadingPlugin.register { context: ModelLoadingPlugin.Context ->
            context.addModels(toHandModelId(UTSItemIds.MARSHMALLOW))
            context.addModels(toHandModelId(UTSItemIds.COOKED_MARSHMALLOW))
            context.addModels(toHandModelId(UTSItemIds.BURNED_MARSHMALLOW))
            context.addModels(toHandModelId(UTSItemIds.MARSHMALLOW_ON_STICK))
            context.addModels(toHandModelId(UTSItemIds.COOKED_MARSHMALLOW_ON_STICK))
            context.addModels(toHandModelId(UTSItemIds.BURNED_MARSHMALLOW_ON_STICK))
            context.addModels(toHandModelId(UTSBlockItemIds.SMORE.item()))
        }

        ItemRenderEvents.MODIFY_MODEL.register{ _: ItemStack, original: BakedModel, _: PoseStack, context: ItemDisplayContext ->
            if (!(context == ItemDisplayContext.GUI || context == ItemDisplayContext.GROUND || context == ItemDisplayContext.FIXED)) original
            //if (stack == ...) return ...
            original
        }
    }

    internal fun toHandModelId(item: ResourceKey<Item>): ModelResourceLocation {
        return Models.toModelId(UnderTheStars.ID, "hand/${item.location().path}", Models.INVENTORY_VARIANT)
    }
}
