package net.lumynitystudios.uts.core.references.client

import net.justmili.mcl.v1.lib.reference.BlockItemId
import net.lumynitystudios.uts.UnderTheStars
import net.lumynitystudios.uts.core.references.UTSAdvIds
import net.lumynitystudios.uts.core.references.UTSBlockItemIds
import net.lumynitystudios.uts.core.references.UTSItemIds
import net.minecraft.network.chat.Component
import net.minecraft.network.chat.MutableComponent
import net.minecraft.resources.ResourceKey
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.item.Item

object UTSLangKeyIds {
    @JvmField val CREATIVE_TAB = create("item_group.${UnderTheStars.ID}.content")
    @JvmField val WHITE_BAG = keyFromBlockId(UTSBlockItemIds.WHITE_BAG)
    @JvmField val LIGHT_GRAY_BAG = keyFromBlockId(UTSBlockItemIds.LIGHT_GRAY_BAG)
    @JvmField val GRAY_BAG = keyFromBlockId(UTSBlockItemIds.GRAY_BAG)
    @JvmField val BLACK_BAG = keyFromBlockId(UTSBlockItemIds.BLACK_BAG)
    @JvmField val BROWN_BAG = keyFromBlockId(UTSBlockItemIds.BROWN_BAG)
    @JvmField val RED_BAG = keyFromBlockId(UTSBlockItemIds.RED_BAG)
    @JvmField val ORANGE_BAG = keyFromBlockId(UTSBlockItemIds.ORANGE_BAG)
    @JvmField val YELLOW_BAG = keyFromBlockId(UTSBlockItemIds.YELLOW_BAG)
    @JvmField val LIME_BAG = keyFromBlockId(UTSBlockItemIds.LIME_BAG)
    @JvmField val GREEN_BAG = keyFromBlockId(UTSBlockItemIds.GREEN_BAG)
    @JvmField val CYAN_BAG = keyFromBlockId(UTSBlockItemIds.CYAN_BAG)
    @JvmField val LIGHT_BLUE_BAG = keyFromBlockId(UTSBlockItemIds.LIGHT_BLUE_BAG)
    @JvmField val BLUE_BAG = keyFromBlockId(UTSBlockItemIds.BLUE_BAG)
    @JvmField val PURPLE_BAG = keyFromBlockId(UTSBlockItemIds.PURPLE_BAG)
    @JvmField val MAGENTA_BAG = keyFromBlockId(UTSBlockItemIds.MAGENTA_BAG)
    @JvmField val PINK_BAG = keyFromBlockId(UTSBlockItemIds.PINK_BAG)
    @JvmField val SMORE = keyFromBlockId(UTSBlockItemIds.SMORE)
    @JvmField val GELATIN = keyFromItemId(UTSItemIds.GELATIN)
    @JvmField val MALLOW = keyFromItemId(UTSItemIds.MALLOW)
    @JvmField val COOKED_MALLOW = keyFromItemId(UTSItemIds.COOKED_MALLOW)
    @JvmField val BURNED_MALLOW = keyFromItemId(UTSItemIds.BURNED_MALLOW)
    @JvmField val MALLOW_ON_STICK = keyFromItemId(UTSItemIds.MALLOW_ON_STICK)
    @JvmField val COOKED_MALLOW_ON_STICK = keyFromItemId(UTSItemIds.COOKED_MALLOW_ON_STICK)
    @JvmField val BURNED_MALLOW_ON_STICK = keyFromItemId(UTSItemIds.BURNED_MALLOW_ON_STICK)
    @JvmField val CHOCOLATE_WRAPPED = keyFromItemId(UTSItemIds.CHOCOLATE_WRAPPED)
    @JvmField val CHOCOLATE = keyFromItemId(UTSItemIds.CHOCOLATE)
    @JvmField val CHOCOLATE_PIECE = keyFromItemId(UTSItemIds.CHOCOLATE_PIECE)
    @JvmField val BISCUIT = keyFromItemId(UTSItemIds.BISCUIT)
    @JvmField val SUGAR_RUSH = create("effect.${UnderTheStars.ID}.sugar_rush")
    @JvmField val BED_SUGAR_RUSH = create("block.minecraft.bed.sugar_rush")
    @JvmField val GET_KELP_NAME = keyNameFromAdvId(UTSAdvIds.GET_KELP)
    @JvmField val GET_KELP_DESC = keyDescFromAdvId(UTSAdvIds.GET_KELP)
    @JvmField val GET_WHEAT_NAME = keyNameFromAdvId(UTSAdvIds.GET_WHEAT)
    @JvmField val GET_WHEAT_DESC = keyDescFromAdvId(UTSAdvIds.GET_WHEAT)
    @JvmField val GET_COCOA_NAME = keyNameFromAdvId(UTSAdvIds.GET_COCOA)
    @JvmField val GET_COCOA_DESC = keyDescFromAdvId(UTSAdvIds.GET_COCOA)
    @JvmField val EAT_GELATIN_NAME = keyNameFromAdvId(UTSAdvIds.EAT_GELATIN)
    @JvmField val EAT_GELATIN_DESC = keyDescFromAdvId(UTSAdvIds.EAT_GELATIN)
    @JvmField val CRAFT_MALLOW_NAME = keyNameFromAdvId(UTSAdvIds.CRAFT_MALLOW)
    @JvmField val CRAFT_MALLOW_DESC = keyDescFromAdvId(UTSAdvIds.CRAFT_MALLOW)
    @JvmField val COOK_MALLOW_ON_STICK_NAME = keyNameFromAdvId(UTSAdvIds.COOK_MALLOW_ON_STICK)
    @JvmField val COOK_MALLOW_ON_STICK_DESC = keyDescFromAdvId(UTSAdvIds.COOK_MALLOW_ON_STICK)
    @JvmField val BURNED_MALLOW_NAME = keyNameFromAdvId(UTSAdvIds.BURNED_MALLOW)
    @JvmField val BURNED_MALLOW_DESC = keyDescFromAdvId(UTSAdvIds.BURNED_MALLOW)
    @JvmField val CRAFT_CHOCOLATE_NAME = keyNameFromAdvId(UTSAdvIds.CRAFT_CHOCOLATE)
    @JvmField val CRAFT_CHOCOLATE_DESC = keyDescFromAdvId(UTSAdvIds.CRAFT_CHOCOLATE)
    @JvmField val CRAFT_BISCUIT_NAME = keyNameFromAdvId(UTSAdvIds.CRAFT_BISCUIT)
    @JvmField val CRAFT_BISCUIT_DESC = keyDescFromAdvId(UTSAdvIds.CRAFT_BISCUIT)
    @JvmField val EAT_SMORE_NAME = keyNameFromAdvId(UTSAdvIds.EAT_SMORE)
    @JvmField val EAT_SMORE_DESC = keyDescFromAdvId(UTSAdvIds.EAT_SMORE)
    @JvmField val PLACE_CAMPFIRE_NAME = keyNameFromAdvId(UTSAdvIds.PLACE_CAMPFIRE)
    @JvmField val PLACE_CAMPFIRE_DESC = keyDescFromAdvId(UTSAdvIds.PLACE_CAMPFIRE)
    @JvmField val SLEEPING_BAG_NAME = keyNameFromAdvId(UTSAdvIds.SLEEPING_BAG)
    @JvmField val SLEEPING_BAG_DESC = keyDescFromAdvId(UTSAdvIds.SLEEPING_BAG)
    @JvmField val STARGAZING_NAME = keyNameFromAdvId(UTSAdvIds.STARGAZING)
    @JvmField val STARGAZING_DESC = keyDescFromAdvId(UTSAdvIds.STARGAZING)
    @JvmField val BISCUIT_TAME_NAME = keyNameFromAdvId(UTSAdvIds.BISCUIT_TAME)
    @JvmField val BISCUIT_TAME_DESC = keyDescFromAdvId(UTSAdvIds.BISCUIT_TAME)
    @JvmField val SHADE_CANT_COOK_NAME = keyNameFromAdvId(UTSAdvIds.SHADE_CANT_COOK)
    @JvmField val SHADE_CANT_COOK_DESC = keyDescFromAdvId(UTSAdvIds.SHADE_CANT_COOK)

    private fun create(key: String): MutableComponent = Component.translatable(key)
    private fun keyFromBlockId(id: BlockItemId): MutableComponent = create("block.${UnderTheStars.ID}.${id.block().location().path}")
    private fun keyFromItemId(id: ResourceKey<Item>): MutableComponent = create("item.${UnderTheStars.ID}.${id.location().path}")
    private fun keyNameFromAdvId(id: ResourceLocation): MutableComponent = create("advancements.${UnderTheStars.ID}.${id.path.replace('/', '.')}.title")
    private fun keyDescFromAdvId(id: ResourceLocation): MutableComponent = create("advancements.${UnderTheStars.ID}.${id.path.replace('/', '.')}.desc")
}