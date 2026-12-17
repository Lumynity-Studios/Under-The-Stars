package net.lumynitystudios.uts.core.datagen.providers

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput
import net.justmili.mcl.v1.api.datagen.provider.FabricFeatureProvider
import net.justmili.mcl.v1.api.datagen.provider.FabricStructureProvider
import net.lumynitystudios.uts.core.references.UTSFeatureIds
import net.minecraft.core.BlockPos
import net.minecraft.core.HolderLookup
import net.minecraft.core.registries.Registries
import net.minecraft.data.worldgen.BootstapContext
import net.minecraft.data.worldgen.features.FeatureUtils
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
import net.minecraft.world.level.levelgen.placement.BiomeFilter
import net.minecraft.world.level.levelgen.placement.BlockPredicateFilter
import net.minecraft.world.level.levelgen.placement.CountPlacement
import net.minecraft.world.level.levelgen.placement.InSquarePlacement
import net.minecraft.world.level.levelgen.placement.PlacedFeature
import java.util.OptionalInt
import java.util.concurrent.CompletableFuture

class UTSFeatureProvider(output: FabricDataOutput, registries: CompletableFuture<HolderLookup.Provider>) : FabricFeatureProvider(output, registries) {

    companion object {

        @JvmStatic
        fun buildConfiguredFeatures(context: BootstapContext<ConfiguredFeature<*, *>>) {
            FeatureUtils.register(context, UTSFeatureIds.OLD_GROWTH_OAK_CONFIG, Feature.TREE,
                TreeConfiguration.TreeConfigurationBuilder(
                    BlockStateProvider.simple(Blocks.OAK_LOG),
                    FancyTrunkPlacer(5, 14, 0),
                    BlockStateProvider.simple(Blocks.OAK_LEAVES),
                    FancyFoliagePlacer(ConstantInt.of(2), ConstantInt.of(4), 4),
                    TwoLayersFeatureSize(0, 0, 0, OptionalInt.of(4))
                ).ignoreVines().build()
            )
        }

        @JvmStatic
        fun buildPlacedFeatures(context: BootstapContext<PlacedFeature>) {
            val features = context.lookup(Registries.CONFIGURED_FEATURE)
            val below = BlockPos(0, -1, 0)
            PlacementUtils.register(context, UTSFeatureIds.OLD_GROWTH_OAK_PLACED, features.getOrThrow(UTSFeatureIds.OLD_GROWTH_OAK_CONFIG),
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