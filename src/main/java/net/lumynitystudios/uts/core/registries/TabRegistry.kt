package net.lumynitystudios.uts.core.registries

import net.justmili.mcl.v1.common.resources.util.RegistryUtil
import net.lumynitystudios.uts.UnderTheStars
import net.minecraft.resources.ResourceKey
import net.minecraft.world.item.CreativeModeTab
import net.minecraft.world.item.CreativeModeTab.DisplayItemsGenerator
import net.minecraft.world.item.CreativeModeTab.ItemDisplayParameters
import net.minecraft.world.item.ItemStack
import java.util.function.Supplier

object TabRegistry {

    @JvmStatic fun init() {}

    val CREATIVE_TAB: ResourceKey<CreativeModeTab>

    init {
        CREATIVE_TAB = register("content", { ItemStack(ItemRegistry.SMORE) }, { _: ItemDisplayParameters, output: CreativeModeTab.Output ->
            for (bag in BlockRegistry.getBags()) {
                output.accept(bag)
            }
            output.accept(ItemRegistry.GELATIN)
            output.accept(ItemRegistry.MALLOW)
            output.accept(ItemRegistry.COOKED_MALLOW)
            output.accept(ItemRegistry.BURNED_MALLOW)
            output.accept(ItemRegistry.MALLOW_ON_STICK)
            output.accept(ItemRegistry.COOKED_MALLOW_ON_STICK)
            output.accept(ItemRegistry.BURNED_MALLOW_ON_STICK)
            output.accept(ItemRegistry.CHOCOLATE)
            output.accept(ItemRegistry.CHOCOLATE_PIECE)
            output.accept(ItemRegistry.BISCUIT)
            output.accept(ItemRegistry.SMORE)
        })
    }

    private fun register(name: String, icon: Supplier<ItemStack>, itemDisplay: DisplayItemsGenerator): ResourceKey<CreativeModeTab> = RegistryUtil.addCreativeTab(UnderTheStars.asId(name), icon, itemDisplay)
}