package net.lumynitystudios.uts.core.datagen.providers

import com.mojang.datafixers.util.Pair
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput
import net.justmili.mcl.v1.common.datagen.provider.FabricStructureProvider
import net.justmili.mcl.v1.common.datagen.provider.StructureBootstrap
import net.lumynitystudios.uts.UnderTheStars
import net.lumynitystudios.uts.core.references.UTSStructureIds
import net.minecraft.core.HolderLookup
import net.minecraft.core.HolderSet
import net.minecraft.data.worldgen.BootstapContext
import net.minecraft.resources.ResourceKey
import net.minecraft.world.level.block.Blocks
import net.minecraft.world.level.biome.Biomes
import net.minecraft.world.level.levelgen.GenerationStep.Decoration
import net.minecraft.world.level.levelgen.Heightmap
import net.minecraft.world.level.levelgen.VerticalAnchor
import net.minecraft.world.level.levelgen.heightproviders.ConstantHeight
import net.minecraft.world.level.levelgen.structure.Structure
import net.minecraft.world.level.levelgen.structure.StructureSet
import net.minecraft.world.level.levelgen.structure.TerrainAdjustment
import net.minecraft.world.level.levelgen.structure.placement.RandomSpreadStructurePlacement
import net.minecraft.world.level.levelgen.structure.placement.RandomSpreadType
import net.minecraft.world.level.levelgen.structure.pools.StructurePoolElement
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool
import net.minecraft.world.level.levelgen.structure.structures.JigsawStructure
import net.minecraft.world.level.levelgen.structure.templatesystem.BlockIgnoreProcessor
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorList
import java.util.Optional
import java.util.concurrent.CompletableFuture

class UTSStructureProvider(output: FabricDataOutput, registries: CompletableFuture<HolderLookup.Provider>) : FabricStructureProvider(output, registries) {

    class UTSStructureBootstrap : StructureBootstrap {

        override fun buildStructures(context: BootstapContext<Structure>) {
            context.register(UTSStructureIds.CAMPSITE_LIT, campsite(context, UTSStructureIds.CAMPSITE_LIT_POOL))
            context.register(UTSStructureIds.ABANDONED_CAMPSITE, campsite(context, UTSStructureIds.ABANDONED_CAMPSITE_POOL))
        }

        override fun buildProcessors(context: BootstapContext<StructureProcessorList>) {
            processors(context, UTSStructureIds.CAMPSITE_LIT_PROCESSORS, BlockIgnoreProcessor(listOf(Blocks.STRUCTURE_BLOCK, Blocks.JIGSAW, Blocks.STRUCTURE_VOID)))
            processors(context, UTSStructureIds.ABANDONED_CAMPSITE_PROCESSORS, BlockIgnoreProcessor(listOf(Blocks.STRUCTURE_BLOCK, Blocks.JIGSAW, Blocks.STRUCTURE_VOID, Blocks.AIR)))
        }

        override fun buildStructureSets(context: BootstapContext<StructureSet>) {
            structureSet(context, UTSStructureIds.CAMPSITE_LIT_SET, RandomSpreadStructurePlacement(96, 48, RandomSpreadType.LINEAR, 1959201820), UTSStructureIds.CAMPSITE_LIT)
            structureSet(context, UTSStructureIds.ABANDONED_CAMPSITE_SET, RandomSpreadStructurePlacement(32, 16, RandomSpreadType.LINEAR, 1006417809), UTSStructureIds.ABANDONED_CAMPSITE)
        }

        override fun buildPools(context: BootstapContext<StructureTemplatePool>) {
            val campsiteLit = getProcessor(context, UTSStructureIds.CAMPSITE_LIT_PROCESSORS)
            val abandonedCampsite = getProcessor(context, UTSStructureIds.ABANDONED_CAMPSITE_PROCESSORS)
            pool(context, UTSStructureIds.CAMPSITE_LIT_POOL, StructureTemplatePool.Projection.RIGID, Pair.of(StructurePoolElement.single(UnderTheStars.asId("campsite").toString(), campsiteLit), 1))
            pool(context, UTSStructureIds.ABANDONED_CAMPSITE_POOL, StructureTemplatePool.Projection.RIGID,
                Pair.of(StructurePoolElement.single(UnderTheStars.asId("abandoned_campsite").toString(), abandonedCampsite), 1),
                Pair.of(StructurePoolElement.single(UnderTheStars.asId("abandoned_campsite_var2").toString(), abandonedCampsite), 1)
            )
        }

        private fun campsite(context: BootstapContext<Structure>, pool: ResourceKey<StructureTemplatePool>): JigsawStructure = JigsawStructure(
            Structure.StructureSettings(HolderSet.direct(getBiome(context, Biomes.FOREST)), mapOf(), Decoration.SURFACE_STRUCTURES, TerrainAdjustment.BEARD_THIN),
            getPool(context, pool), Optional.empty(), 1, ConstantHeight.of(VerticalAnchor.absolute(0)), false, Optional.of(Heightmap.Types.WORLD_SURFACE_WG), 64
        )
    }
}