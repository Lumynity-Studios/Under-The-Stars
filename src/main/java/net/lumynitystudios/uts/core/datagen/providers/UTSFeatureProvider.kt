package net.lumynitystudios.uts.core.datagen.providers

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput
import net.justmili.mcl.v1.common.datagen.provider.FabricFeatureProvider
import net.justmili.mcl.v1.common.datagen.provider.FeatureBootstrap
import net.lumynitystudios.uts.core.references.UTSFeatureIds
import net.minecraft.core.BlockPos
import net.minecraft.core.HolderLookup
import net.minecraft.data.worldgen.BootstapContext
import net.minecraft.data.worldgen.placement.PlacementUtils
import net.minecraft.util.valueproviders.ConstantInt
import net.minecraft.util.valueproviders.UniformInt
import net.minecraft.world.level.block.Blocks
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature
import net.minecraft.world.level.levelgen.feature.Feature
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize
import net.minecraft.world.level.levelgen.feature.foliageplacers.FancyFoliagePlacer
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider
import net.minecraft.world.level.levelgen.feature.trunkplacers.FancyTrunkPlacer
import net.minecraft.world.level.levelgen.placement.*
import java.util.OptionalInt
import java.util.concurrent.CompletableFuture

class UTSFeatureProvider(output: FabricDataOutput, registries: CompletableFuture<HolderLookup.Provider>) : FabricFeatureProvider(output, registries) {

    class UTSFeatureBootstrap : FeatureBootstrap {

        override fun buildConfigured(context: BootstapContext<ConfiguredFeature<*, *>>) {
            configuredFeature(context, UTSFeatureIds.OLD_GROWTH_OAK_CONFIG, Feature.TREE,
                TreeConfiguration.TreeConfigurationBuilder(
                    BlockStateProvider.simple(Blocks.OAK_LOG),
                    FancyTrunkPlacer(5, 14, 0),
                    BlockStateProvider.simple(Blocks.OAK_LEAVES),
                    FancyFoliagePlacer(ConstantInt.of(2), ConstantInt.of(4), 4),
                    TwoLayersFeatureSize(0, 0, 0, OptionalInt.of(4))
                ).ignoreVines().build()
            )
        }

        override fun buildPlaced(context: BootstapContext<PlacedFeature>) {
            val below = BlockPos(0, -1, 0)
            placedFeature(context, UTSFeatureIds.OLD_GROWTH_OAK_PLACED, UTSFeatureIds.OLD_GROWTH_OAK_CONFIG,
                CountPlacement.of(UniformInt.of(5, 12)),
                InSquarePlacement.spread(),
                PlacementUtils.HEIGHTMAP_OCEAN_FLOOR,
                BlockPredicateFilter.forPredicate(BlockPredicate.solid(below)),
                BlockPredicateFilter.forPredicate(BlockPredicate.matchesBlocks(below, Blocks.GRASS_BLOCK)),
                BiomeFilter.biome()
            )
        }
    }
}