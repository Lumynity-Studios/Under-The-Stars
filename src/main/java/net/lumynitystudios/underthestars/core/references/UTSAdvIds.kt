package net.lumynitystudios.underthestars.core.references

import net.lumynitystudios.underthestars.UnderTheStars
import net.minecraft.resources.ResourceLocation

object UTSAdvIds {
    @JvmField val SLEEPING_BAG = create("exploration/sleeping_bag")

    private fun create(path: String): ResourceLocation = UnderTheStars.asId(path)
}