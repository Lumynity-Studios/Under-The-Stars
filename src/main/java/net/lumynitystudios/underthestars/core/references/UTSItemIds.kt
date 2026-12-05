package net.lumynitystudios.underthestars.core.references

import net.lumynitystudios.underthestars.UnderTheStars
import net.minecraft.core.registries.Registries
import net.minecraft.resources.ResourceKey
import net.minecraft.world.item.Item

object UTSItemIds {
    @JvmField val GELATIN = create("kelp_gelatin")
    @JvmField val MALLOW = create("marshmallow")
    @JvmField val COOKED_MALLOW = create("cooked_marshmallow")
    @JvmField val BURNED_MALLOW = create("burned_marshmallow")
    @JvmField val MALLOW_ON_STICK = create("marshmallow_on_a_stick")
    @JvmField val COOKED_MALLOW_ON_STICK = create("cooked_marshmallow_on_a_stick")
    @JvmField val BURNED_MALLOW_ON_STICK = create("burned_marshmallow_on_a_stick")
    @JvmField val CHOCOLATE_WRAPPED = create("wrapped_chocolate_bar")
    @JvmField val CHOCOLATE = create("chocolate_bar")
    @JvmField val CHOCOLATE_PIECE = create("chocolate_piece")
    @JvmField val BISCUIT = create("biscuit")
    @JvmField val STARGAZING_ICON = create("stargazing_icon")

    private fun create(path: String): ResourceKey<Item> = ResourceKey.create(Registries.ITEM, UnderTheStars.asId(path))
}
