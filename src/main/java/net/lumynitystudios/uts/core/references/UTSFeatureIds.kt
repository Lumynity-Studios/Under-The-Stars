package net.lumynitystudios.uts.core.references

import net.lumynitystudios.uts.UnderTheStars
import net.minecraft.core.registries.Registries
import net.minecraft.resources.ResourceKey
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature
import net.minecraft.world.level.levelgen.placement.PlacedFeature

object UTSFeatureIds {
    @JvmField val OLD_GROWTH_OAK_CONFIG = createConfig("old_growth_oak")
    @JvmField val OLD_GROWTH_OAK_PLACED = createPlaced("old_growth_oak")

    private fun createConfig(path: String): ResourceKey<ConfiguredFeature<*, *>> = ResourceKey.create(Registries.CONFIGURED_FEATURE, UnderTheStars.asId(path))
    private fun createPlaced(path: String): ResourceKey<PlacedFeature> = ResourceKey.create(Registries.PLACED_FEATURE, UnderTheStars.asId(path))
}