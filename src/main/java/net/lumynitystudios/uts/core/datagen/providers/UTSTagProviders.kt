package net.lumynitystudios.uts.core.datagen.providers

import net.fabricmc.fabric.api.tag.convention.v1.ConventionalItemTags
import net.justmili.mcl.v1.common.datagen.provider.MTagProviders
import net.lumynitystudios.uts.core.registries.BlockRegistry
import net.lumynitystudios.uts.core.registries.ItemRegistry
import net.lumynitystudios.uts.core.registries.TagRegistry
import net.minecraft.core.HolderLookup
import net.minecraft.data.PackOutput
import net.minecraft.tags.BlockTags
import net.minecraft.tags.ItemTags
import net.minecraft.world.level.block.Block
import java.util.concurrent.CompletableFuture

class UTSTagProviders {

    class BlockTagProvider(output: PackOutput, registries: CompletableFuture<HolderLookup.Provider>) : MTagProviders.BlockTags(output, registries) {

        override fun addTags(provider: HolderLookup.Provider) {

            this.tag(BlockTags.BEDS)
                .add(*BlockRegistry.getBags())
        }
    }

    class ItemTagProvider(output: PackOutput, registries: CompletableFuture<HolderLookup.Provider>, blockTags: CompletableFuture<TagLookup<Block>>) : MTagProviders.ItemTags(output, registries, blockTags) {

        override fun addTags(provider: HolderLookup.Provider) {

            this.copy(BlockTags.BEDS, ItemTags.BEDS)

            this.tag(ConventionalItemTags.FOODS)
                .add(ItemRegistry.MALLOW, ItemRegistry.COOKED_MALLOW, ItemRegistry.BURNED_MALLOW,
                    ItemRegistry.MALLOW_ON_STICK, ItemRegistry.COOKED_MALLOW_ON_STICK, ItemRegistry.BURNED_MALLOW_ON_STICK,
                    ItemRegistry.SMORE, ItemRegistry.GELATIN, ItemRegistry.CHOCOLATE, ItemRegistry.CHOCOLATE_PIECE, ItemRegistry.BISCUIT)

            this.tag(TagRegistry.MALLOWS)
                .add(ItemRegistry.MALLOW, ItemRegistry.COOKED_MALLOW, ItemRegistry.BURNED_MALLOW)

            this.tag(TagRegistry.MALLOWS_ON_STICK)
                .add(ItemRegistry.MALLOW_ON_STICK, ItemRegistry.COOKED_MALLOW_ON_STICK, ItemRegistry.BURNED_MALLOW_ON_STICK)
        }
    }
}