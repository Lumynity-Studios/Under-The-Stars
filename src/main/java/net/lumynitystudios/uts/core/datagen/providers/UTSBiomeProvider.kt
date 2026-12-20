package net.lumynitystudios.uts.core.datagen.providers

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput
import net.justmili.mcl.v1.common.datagen.provider.FabricBiomeProvider
import net.lumynitystudios.uts.core.references.UTSBiomeIds
import net.lumynitystudios.uts.core.references.UTSFeatureIds
import net.minecraft.core.HolderLookup
import net.minecraft.data.worldgen.BiomeDefaultFeatures
import net.minecraft.data.worldgen.Carvers
import net.minecraft.data.worldgen.placement.VegetationPlacements
import net.minecraft.world.entity.EntityType
import net.minecraft.world.entity.MobCategory
import net.minecraft.world.level.levelgen.GenerationStep
import net.minecraft.world.level.levelgen.GenerationStep.Carving
import java.util.concurrent.CompletableFuture

class UTSBiomeProvider(output: FabricDataOutput, registries: CompletableFuture<HolderLookup.Provider>) : FabricBiomeProvider(output, registries) {

    override fun generateBiomes(builder: BiomeBuilder) {
        builder.add(UTSBiomeIds.OLD_GROWTH_OAK) { biome ->
            biome.temperature(0.75f)
            biome.humidity(0.85f) // downfall

            biome.sharedOverworldGeneration(true, false, true, true, false, false, true, true, true, true, true)
            biome.generation {
                it.addCarver(Carving.AIR, Carvers.CAVE)
                it.addCarver(Carving.AIR, Carvers.CAVE_EXTRA_UNDERGROUND)
                it.addCarver(Carving.AIR, Carvers.CANYON)
                BiomeDefaultFeatures.addDefaultCrystalFormations(it)
                BiomeDefaultFeatures.addDefaultMonsterRoom(it)
                BiomeDefaultFeatures.addDefaultUndergroundVariety(it)
                BiomeDefaultFeatures.addSurfaceFreezing(it)
                BiomeDefaultFeatures.addMossyStoneBlock(it)
                BiomeDefaultFeatures.addDefaultOres(it)
                BiomeDefaultFeatures.addDefaultSoftDisks(it)
                it.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, UTSFeatureIds.OLD_GROWTH_OAK_PLACED)
                BiomeDefaultFeatures.addFerns(it)
                BiomeDefaultFeatures.addPlainGrass(it)
                BiomeDefaultFeatures.addForestFlowers(it)
                BiomeDefaultFeatures.addDefaultFlowers(it)
                BiomeDefaultFeatures.addForestGrass(it)
                it.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, VegetationPlacements.PATCH_GRASS_TAIGA)
                it.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, VegetationPlacements.PATCH_GRASS_PLAIN)
                BiomeDefaultFeatures.addDefaultMushrooms(it)
            }

            biome.mobSpawnSettings { BiomeDefaultFeatures.farmAnimals(it) }
            biome.spawn(EntityType.WOLF, MobCategory.CREATURE, 8, 4, 4)
            biome.spawn(EntityType.FOX, MobCategory.CREATURE, 8, 2, 4)
            biome.spawn(EntityType.SPIDER, MobCategory.MONSTER, 100, 4, 4)
            biome.spawn(EntityType.ZOMBIE, MobCategory.MONSTER, 95, 4, 4)
            biome.spawn(EntityType.ZOMBIE_VILLAGER, MobCategory.MONSTER, 5, 1, 1)
            biome.spawn(EntityType.SKELETON, MobCategory.MONSTER, 100, 4, 4)
            biome.spawn(EntityType.CREEPER, MobCategory.MONSTER, 100, 4, 4)
            biome.spawn(EntityType.SLIME, MobCategory.MONSTER, 100, 4, 4)
            biome.spawn(EntityType.ENDERMAN, MobCategory.MONSTER, 10, 1, 4)
        }
    }
}