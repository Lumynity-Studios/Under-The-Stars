package net.lumynitystudios.uts.core.references

import net.lumynitystudios.uts.UnderTheStars
import net.minecraft.resources.ResourceLocation

object UTSAdvIds {
    @JvmField val PLACE_CAMPFIRE = create("exploration/place_campfire")
    @JvmField val SLEEPING_BAG = create("exploration/sleep_in_sleeping_bag")
    @JvmField val STARGAZING = create("exploration/look_at_stars")
    @JvmField val EAT_GELATIN = create("cooking/eat_gelatin")
    @JvmField val CRAFT_MALLOW = create("cooking/craft_marshmallow")
    @JvmField val COOK_MALLOW_ON_STICK = create("cooking/cook_marshmallow_on_a_stick")
    @JvmField val BURNED_MALLOW = create("cooking/burned_marshmallow")
    @JvmField val CRAFT_CHOCOLATE = create("cooking/craft_chocolate_bar")
    @JvmField val EAT_SMORE = create("cooking/eat_smore")
    @JvmField val BISCUIT_TAME = create("exploration/tame_parrot_with_biscuit")
    @JvmField val SHADE_CANT_COOK = create("hidden/shadevt_cant_cook_for_shit")

    private fun create(path: String): ResourceLocation = UnderTheStars.asId(path)
}