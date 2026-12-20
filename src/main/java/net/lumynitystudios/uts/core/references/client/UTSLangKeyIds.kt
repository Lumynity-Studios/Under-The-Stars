package net.lumynitystudios.uts.core.references.client

import net.lumynitystudios.uts.UnderTheStars
import net.lumynitystudios.uts.core.references.UTSAdvIds
import net.minecraft.resources.ResourceLocation

object UTSLangKeyIds {
    const val BED_SUGAR_RUSH = "block.minecraft.bed.sugar_rush"
    @JvmField val PLACE_CAMPFIRE_NAME = keyNameFromAdvId(UTSAdvIds.PLACE_CAMPFIRE)
    @JvmField val PLACE_CAMPFIRE_DESC = keyDescFromAdvId(UTSAdvIds.PLACE_CAMPFIRE)
    @JvmField val SLEEPING_BAG_NAME = keyNameFromAdvId(UTSAdvIds.SLEEPING_BAG)
    @JvmField val SLEEPING_BAG_DESC = keyDescFromAdvId(UTSAdvIds.SLEEPING_BAG)
    @JvmField val STARGAZING_NAME = keyNameFromAdvId(UTSAdvIds.STARGAZING)
    @JvmField val STARGAZING_DESC = keyDescFromAdvId(UTSAdvIds.STARGAZING)
    @JvmField val GET_KELP_NAME = keyNameFromAdvId(UTSAdvIds.GET_KELP)
    @JvmField val GET_KELP_DESC = keyDescFromAdvId(UTSAdvIds.GET_KELP)
    @JvmField val GET_COCOA_NAME = keyNameFromAdvId(UTSAdvIds.GET_COCOA)
    @JvmField val GET_COCOA_DESC = keyDescFromAdvId(UTSAdvIds.GET_COCOA)
    @JvmField val MAKE_COOKIES_NAME = keyNameFromAdvId(UTSAdvIds.MAKE_COOKIES)
    @JvmField val MAKE_COOKIES_DESC = keyDescFromAdvId(UTSAdvIds.MAKE_COOKIES)
    @JvmField val EAT_GELATIN_NAME = keyNameFromAdvId(UTSAdvIds.EAT_GELATIN)
    @JvmField val EAT_GELATIN_DESC = keyDescFromAdvId(UTSAdvIds.EAT_GELATIN)
    @JvmField val MAKE_MALLOW_NAME = keyNameFromAdvId(UTSAdvIds.MAKE_MALLOW)
    @JvmField val MAKE_MALLOW_DESC = keyDescFromAdvId(UTSAdvIds.MAKE_MALLOW)
    @JvmField val COOK_MALLOW_ON_STICK_NAME = keyNameFromAdvId(UTSAdvIds.COOK_MALLOW_ON_STICK)
    @JvmField val COOK_MALLOW_ON_STICK_DESC = keyDescFromAdvId(UTSAdvIds.COOK_MALLOW_ON_STICK)
    @JvmField val BURNED_MALLOW_NAME = keyNameFromAdvId(UTSAdvIds.BURNED_MALLOW)
    @JvmField val BURNED_MALLOW_DESC = keyDescFromAdvId(UTSAdvIds.BURNED_MALLOW)
    @JvmField val MAKE_CHOCOLATE_NAME = keyNameFromAdvId(UTSAdvIds.MAKE_CHOCOLATE)
    @JvmField val MAKE_CHOCOLATE_DESC = keyDescFromAdvId(UTSAdvIds.MAKE_CHOCOLATE)
    @JvmField val EAT_SMORE_NAME = keyNameFromAdvId(UTSAdvIds.EAT_SMORE)
    @JvmField val EAT_SMORE_DESC = keyDescFromAdvId(UTSAdvIds.EAT_SMORE)
    @JvmField val BISCUIT_TAME_NAME = keyNameFromAdvId(UTSAdvIds.BISCUIT_TAME)
    @JvmField val BISCUIT_TAME_DESC = keyDescFromAdvId(UTSAdvIds.BISCUIT_TAME)
    @JvmField val SHADE_CANT_COOK_NAME = keyNameFromAdvId(UTSAdvIds.SHADE_CANT_COOK)
    @JvmField val SHADE_CANT_COOK_DESC = keyDescFromAdvId(UTSAdvIds.SHADE_CANT_COOK)

    private fun keyNameFromAdvId(id: ResourceLocation): String = "advancements.${UnderTheStars.ID}.${id.path.replace('/', '.')}.title"
    private fun keyDescFromAdvId(id: ResourceLocation): String = "advancements.${UnderTheStars.ID}.${id.path.replace('/', '.')}.desc"
}