package net.lumynitystudios.underthestars.core.registries

import net.justmili.mcl.v1.lib.util.common.RegistryUtil
import net.lumynitystudios.underthestars.UnderTheStars
import net.minecraft.resources.ResourceKey
import net.minecraft.world.item.*
import net.minecraft.world.item.CreativeModeTab.DisplayItemsGenerator
import net.minecraft.world.item.CreativeModeTab.ItemDisplayParameters
import java.util.function.Supplier

object TabRegistry {

    @JvmStatic fun init() {}

    val CREATIVE_TAB: ResourceKey<CreativeModeTab>

    init {
        CREATIVE_TAB = register("content", { ItemStack(Items.STICK) }, { _: ItemDisplayParameters, output: CreativeModeTab.Output ->
            output.accept(BlockRegistry.WHITE_BAG)
            output.accept(BlockRegistry.LIGHT_GRAY_BAG)
            output.accept(BlockRegistry.GRAY_BAG)
            output.accept(BlockRegistry.BLACK_BAG)
            output.accept(BlockRegistry.BROWN_BAG)
            output.accept(BlockRegistry.RED_BAG)
            output.accept(BlockRegistry.ORANGE_BAG)
            output.accept(BlockRegistry.YELLOW_BAG)
            output.accept(BlockRegistry.LIME_BAG)
            output.accept(BlockRegistry.GREEN_BAG)
            output.accept(BlockRegistry.CYAN_BAG)
            output.accept(BlockRegistry.LIGHT_BLUE_BAG)
            output.accept(BlockRegistry.BLUE_BAG)
            output.accept(BlockRegistry.PURPLE_BAG)
            output.accept(BlockRegistry.MAGENTA_BAG)
            output.accept(BlockRegistry.PINK_BAG)
            output.accept(BlockRegistry.SMORE)
        })
    }

    private fun register(name: String, icon: Supplier<ItemStack>, itemDisplay: DisplayItemsGenerator): ResourceKey<CreativeModeTab> {
        return RegistryUtil.addCreativeTab(UnderTheStars.asId(name), icon, itemDisplay)
    }
}