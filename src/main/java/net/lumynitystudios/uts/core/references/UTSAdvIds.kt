package net.lumynitystudios.uts.core.references

import net.lumynitystudios.uts.UnderTheStars
import net.minecraft.resources.ResourceLocation

object UTSAdvIds {
    @JvmField val GET_KELP = create("cooking/obtain_kelp")
    @JvmField val GET_WHEAT = create("cooking/obtian_wheat") // "Wheatley"
    @JvmField val GET_COCOA = create("cooking/cocoa_beans")
    @JvmField val EAT_GELATIN = create("cooking/eat_gelatin") // "Bone Jelly"
    @JvmField val CRAFT_MALLOW = create("cooking/craft_marshmallow") // "Squishy!"
    @JvmField val COOK_MALLOW_ON_STICK = create("cooking/cook_marshmallow_on_a_stick")
    @JvmField val BURNED_MALLOW = create("cooking/burned_marshmallow")
    @JvmField val CRAFT_CHOCOLATE = create("cooking/craft_chocolate_bar")
    @JvmField val CRAFT_BISCUIT = create("cooking/craft_biscuit") // "Maybe Some Tea With It, Innit?"
    @JvmField val EAT_SMORE = create("cooking/eat_smore")
    @JvmField val PLACE_CAMPFIRE = create("exploration/place_campfire") // "Gather 'round the fire"
    @JvmField val SLEEPING_BAG = create("exploration/sleep_in_sleeping_bag") // "Snooze away"
    @JvmField val STARGAZING = create("exploration/look_at_stars") // "Stargazing"
    @JvmField val BISCUIT_TAME = create("exploration/parrot_tame_with_biscuit") // "Polly wants a cracker!"
    @JvmField val SHADE_CANT_COOK = create("hidden/shadevt_cant_cook_for_shit") // "Can't cook for shit"

    private fun create(path: String): ResourceLocation = UnderTheStars.asId(path)
}