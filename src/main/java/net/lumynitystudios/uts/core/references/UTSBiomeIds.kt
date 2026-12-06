package net.lumynitystudios.uts.core.references

import net.lumynitystudios.uts.UnderTheStars
import net.minecraft.core.registries.Registries
import net.minecraft.resources.ResourceKey
import net.minecraft.world.level.biome.Biome

object UTSBiomeIds {
    @JvmField val OLD_GROWTH_OAK = create("old_growth_oak_forest")

    private fun create(path: String): ResourceKey<Biome> = ResourceKey.create(Registries.BIOME, UnderTheStars.asId(path))
}