package net.lumynitystudios.uts.core.datagen.providers

import net.justmili.mcl.v1.common.datagen.provider.MLootProviders
import net.lumynitystudios.uts.core.registries.BlockRegistry
import net.minecraft.core.HolderLookup
import net.minecraft.data.PackOutput
import net.minecraft.resources.ResourceKey
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.storage.loot.LootTable
import java.util.concurrent.CompletableFuture
import java.util.function.BiConsumer
import net.minecraft.world.level.block.BedBlock
import net.minecraft.world.level.block.state.properties.BedPart


class UTSLootProvider(packOutput: PackOutput, registries: CompletableFuture<HolderLookup.Provider>) : MLootProviders.MLootProvider(packOutput, registries, listOf(
    SubProviderEntry({ /*? if >= 1.21 {*//*lookup ->*//*?}*/ BlockLoot(/*? if >= 1.21 {*//*lookup*//*?} else {*/MLootProviders.MLootProvider.EMPTY_LOOKUP/*?}*/) }, MLootProviders.BlockLoot.PARAM_SET),
    SubProviderEntry({ /*? if >= 1.21 {*//*lookup ->*//*?}*/ ChestLoot(/*? if >= 1.21 {*//*lookup*//*?} else {*/MLootProviders.MLootProvider.EMPTY_LOOKUP/*?}*/) }, MLootProviders.ChestLoot.PARAM_SET)
)) {

    private class BlockLoot(lookup: HolderLookup.Provider) : MLootProviders.BlockLoot(lookup) {

        override fun generate() {
            for (bag in BlockRegistry.getBags()) {
                add(bag) { createSinglePropConditionTable(bag, BedBlock.PART, BedPart.FOOT) }
            }
        }

        override val knownBlocks: Iterable<Block>
            get() = BlockRegistry.getBags().toList()
    }

    private class ChestLoot(lookup: HolderLookup.Provider) : MLootProviders.ChestLoot(lookup) {

        override fun generate(/*? if >= 1.21 {*//*lookup: HolderLookup.Provider, *//*?}*/consumer: BiConsumer</*? if >= 1.21 {*//*ResourceKey<LootTable>*//*?} else {*/ResourceLocation/*?}*/, LootTable.Builder>) {
            // TODO: Code chest loot datagen
        }
    }
}