package net.lumynitystudios.uts.core.registries

import net.justmili.mcl.v1.common.reference.BlockItemId
import net.justmili.mcl.v1.common.resources.util.RegistryUtil
import net.lumynitystudios.uts.content.block.SmoreBlock
import net.lumynitystudios.uts.content.item.*
import net.lumynitystudios.uts.core.references.UTSBlockItemIds
import net.lumynitystudios.uts.core.references.UTSItemIds
import net.minecraft.resources.ResourceKey
import net.minecraft.world.food.FoodProperties
import net.minecraft.world.item.Item
import net.minecraft.world.item.Items
import net.minecraft.world.level.block.Block
import java.util.function.Function

object ItemRegistry {

    @JvmStatic fun init() {}

    @JvmField val WHITE_BAG: Item
    @JvmField val LIGHT_GRAY_BAG: Item
    @JvmField val GRAY_BAG: Item
    @JvmField val BLACK_BAG: Item
    @JvmField val BROWN_BAG: Item
    @JvmField val RED_BAG: Item
    @JvmField val ORANGE_BAG: Item
    @JvmField val YELLOW_BAG: Item
    @JvmField val LIME_BAG: Item
    @JvmField val GREEN_BAG: Item
    @JvmField val CYAN_BAG: Item
    @JvmField val LIGHT_BLUE_BAG: Item
    @JvmField val BLUE_BAG: Item
    @JvmField val PURPLE_BAG: Item
    @JvmField val MAGENTA_BAG: Item
    @JvmField val PINK_BAG: Item
    @JvmField val SMORE: Item
    @JvmField val GELATIN: Item
    @JvmField val MALLOW: Item
    @JvmField val COOKED_MALLOW: Item
    @JvmField val BURNED_MALLOW: Item
    @JvmField val MALLOW_ON_STICK: Item
    @JvmField val COOKED_MALLOW_ON_STICK: Item
    @JvmField val BURNED_MALLOW_ON_STICK: Item
    @JvmField val CHOCOLATE: Item
    @JvmField val CHOCOLATE_PIECE: Item
    @JvmField val BISCUIT: Item
    @JvmField val STARGAZING_ICON: Item

    // TODO: Set balanced food property values
    init {
        WHITE_BAG = registerBlockItem(UTSBlockItemIds.WHITE_BAG, BlockRegistry.WHITE_BAG)
        LIGHT_GRAY_BAG = registerBlockItem(UTSBlockItemIds.LIGHT_GRAY_BAG, BlockRegistry.LIGHT_GRAY_BAG)
        GRAY_BAG = registerBlockItem(UTSBlockItemIds.GRAY_BAG, BlockRegistry.GRAY_BAG)
        BLACK_BAG = registerBlockItem(UTSBlockItemIds.BLACK_BAG, BlockRegistry.BLACK_BAG)
        BROWN_BAG = registerBlockItem(UTSBlockItemIds.BROWN_BAG, BlockRegistry.BROWN_BAG)
        RED_BAG = registerBlockItem(UTSBlockItemIds.RED_BAG, BlockRegistry.RED_BAG)
        ORANGE_BAG = registerBlockItem(UTSBlockItemIds.ORANGE_BAG, BlockRegistry.ORANGE_BAG)
        YELLOW_BAG = registerBlockItem(UTSBlockItemIds.YELLOW_BAG, BlockRegistry.YELLOW_BAG)
        LIME_BAG = registerBlockItem(UTSBlockItemIds.LIME_BAG, BlockRegistry.LIME_BAG)
        GREEN_BAG = registerBlockItem(UTSBlockItemIds.GREEN_BAG, BlockRegistry.GREEN_BAG)
        CYAN_BAG = registerBlockItem(UTSBlockItemIds.CYAN_BAG, BlockRegistry.CYAN_BAG)
        LIGHT_BLUE_BAG = registerBlockItem(UTSBlockItemIds.LIGHT_BLUE_BAG, BlockRegistry.LIGHT_BLUE_BAG)
        BLUE_BAG = registerBlockItem(UTSBlockItemIds.BLUE_BAG, BlockRegistry.BLUE_BAG)
        PURPLE_BAG = registerBlockItem(UTSBlockItemIds.PURPLE_BAG, BlockRegistry.PURPLE_BAG)
        MAGENTA_BAG = registerBlockItem(UTSBlockItemIds.MAGENTA_BAG, BlockRegistry.MAGENTA_BAG)
        PINK_BAG = registerBlockItem(UTSBlockItemIds.PINK_BAG, BlockRegistry.PINK_BAG)
        SMORE = registerItem(UTSBlockItemIds.SMORE.item()) { p -> SmoreBlockItem(p.food(foodProperties(SmoreBlock.NUTRITION, SmoreBlock.SATURATION))) }

        GELATIN = registerItem(UTSItemIds.GELATIN) { p -> Item(p.food(foodProperties(0, 0f))) }
        MALLOW = registerItem(UTSItemIds.MALLOW) { p -> Item(p.food(foodProperties(0, 0f))) }
        COOKED_MALLOW = registerItem(UTSItemIds.COOKED_MALLOW) { p -> Item(p.food(foodProperties(0, 0f))) }
        BURNED_MALLOW = registerItem(UTSItemIds.BURNED_MALLOW) { p -> Item(p.food(foodProperties(0, 0f))) }
        BURNED_MALLOW_ON_STICK = registerItem(UTSItemIds.BURNED_MALLOW_ON_STICK) { p -> MallowOnAStick(p, Items.STICK, null, 0) }
        COOKED_MALLOW_ON_STICK = registerItem(UTSItemIds.COOKED_MALLOW_ON_STICK) { p -> MallowOnAStick(p, Items.STICK, BURNED_MALLOW_ON_STICK, 200) }
        MALLOW_ON_STICK = registerItem(UTSItemIds.MALLOW_ON_STICK) { p -> MallowOnAStick(p, Items.STICK, COOKED_MALLOW_ON_STICK, 120) }
        CHOCOLATE = registerItem(UTSItemIds.CHOCOLATE) { p -> Chocolate(p.food(foodProperties(0, 0f)), 32) }
        CHOCOLATE_PIECE = registerItem(UTSItemIds.CHOCOLATE_PIECE) { p -> Chocolate(p.food(foodProperties(0, 0f)), 10) }
        BISCUIT = registerItem(UTSItemIds.BISCUIT) { p -> Biscuit(p.food(foodProperties(0, 0f))) }

        STARGAZING_ICON = registerItem(UTSItemIds.STARGAZING_ICON) { p -> Item(p.stacksTo(1)) }
    }

    private fun foodProperties(nut: Int, sat: Float): FoodProperties = FoodProperties.Builder().nutrition(nut).saturationMod(sat / (nut * 2f)).build()
    private fun registerBlockItem(id: BlockItemId, block: Block): Item = RegistryUtil.addBlockItem(id.block().location(), block)
    private fun registerItem(id: ResourceKey<Item>, item: Function<Item.Properties, Item>): Item = RegistryUtil.addItem(id.location(), item)
}