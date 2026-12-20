package net.lumynitystudios.uts.core.references

import net.lumynitystudios.uts.UnderTheStars
import net.minecraft.resources.ResourceLocation

object UTSAdvIds {
    @JvmField val PLACE_CAMPFIRE = create("adventure/place_campfire")
    @JvmField val SLEEPING_BAG = create("adventure/sleep_in_sleeping_bag")
    @JvmField val STARGAZING = create("adventure/look_at_stars")
    @JvmField val GET_KELP = create("husbandry/get_kelp")
    @JvmField val GET_COCOA = create("husbandry/get_cocoa_beans")
    @JvmField val MAKE_COOKIES = create("husbandry/cookies")
    @JvmField val EAT_GELATIN = create("husbandry/eat_gelatin")
    @JvmField val MAKE_MALLOW = create("husbandry/craft_marshmallow")
    @JvmField val COOK_MALLOW_ON_STICK = create("husbandry/cook_marshmallow_on_a_stick")
    @JvmField val BURNED_MALLOW = create("husbandry/burned_marshmallow")
    @JvmField val MAKE_CHOCOLATE = create("husbandry/craft_chocolate_bar")
    @JvmField val EAT_SMORE = create("husbandry/eat_smore")
    @JvmField val BISCUIT_TAME = create("husbandry/tame_parrot_with_biscuit")
    @JvmField val SHADE_CANT_COOK = create("husbandry/shadevt_cant_cook_for_shit") // Hidden

    private fun create(path: String): ResourceLocation = UnderTheStars.asId(path)
}