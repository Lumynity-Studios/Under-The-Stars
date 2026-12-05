package net.lumynitystudios.underthestars.core.references

import net.lumynitystudios.underthestars.UnderTheStars
import net.minecraft.resources.ResourceLocation

object UTSSoundIds {
    @JvmField val CANDY_WRAPPING = create("candy_wrapping")

    private fun create(name: String): ResourceLocation = UnderTheStars.asId(name)
}