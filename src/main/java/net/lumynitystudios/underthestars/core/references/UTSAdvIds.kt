package net.lumynitystudios.underthestars.core.references

import net.lumynitystudios.underthestars.UnderTheStars
import net.minecraft.resources.ResourceLocation

object UTSAdvIds {
    @JvmField val BURNED_MELLOW = create("cooking/burned_marshmallow")
    @JvmField val SLEEPING_BAG = create("exploration/sleep_in_sleeping_bag")
    @JvmField val STARGAZING = create("exploration/look_at_stars")

    private fun create(path: String): ResourceLocation = UnderTheStars.asId(path)
}