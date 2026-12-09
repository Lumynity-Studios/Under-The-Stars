package net.lumynitystudios.uts.core.datagen.providers

import net.justmili.mcl.v1.lib.util.client.datagen.ItemAssetDatagen
import net.justmili.mcl.v1.lib.util.client.datagen.impl.ImprovedModelProvider
import net.lumynitystudios.uts.UnderTheStars
import net.lumynitystudios.uts.core.datagen.extra.UTSDatagenExtra
import net.lumynitystudios.uts.core.registries.BlockRegistry
import net.lumynitystudios.uts.core.registries.ItemRegistry
import net.minecraft.data.PackOutput
import net.minecraft.data.models.BlockModelGenerators
import net.minecraft.data.models.ItemModelGenerators

class UTSModelProvider(output: PackOutput) : ImprovedModelProvider(output, UnderTheStars.ID) {

    override fun generateBlockStateModels(blockGen: BlockModelGenerators) {
        for (bag in BlockRegistry.getBags()) UTSDatagenExtra.createSleepingBag(blockGen, bag)
        UTSDatagenExtra.createSmore(blockGen, BlockRegistry.SMORE)
    }

    override fun generateItemModels(itemGen: ItemModelGenerators) {
        val gen = ItemAssetDatagen(itemGen)

        gen.flatItem(ItemRegistry.GELATIN)
        gen.flatItem(ItemRegistry.MALLOW)
        gen.flatItem(ItemRegistry.COOKED_MALLOW)
        gen.flatItem(ItemRegistry.BURNED_MALLOW)
        gen.flatItem(ItemRegistry.MALLOW_ON_STICK)
        gen.flatItem(ItemRegistry.COOKED_MALLOW_ON_STICK)
        gen.flatItem(ItemRegistry.BURNED_MALLOW_ON_STICK)
        gen.flatItem(ItemRegistry.CHOCOLATE)
        gen.flatItem(ItemRegistry.CHOCOLATE_PIECE)
        gen.flatItem(ItemRegistry.BISCUIT)
        gen.flatItem(ItemRegistry.SMORE)
        UTSDatagenExtra.createFlatItem(itemGen, ItemRegistry.STARGAZING_ICON, "item/special/stargazing_icon")
    }
}