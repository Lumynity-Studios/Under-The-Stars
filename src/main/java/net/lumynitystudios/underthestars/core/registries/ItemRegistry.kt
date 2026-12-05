package net.lumynitystudios.underthestars.core.registries

import net.justmili.mcl.v1.lib.reference.BlockItemId
import net.justmili.mcl.v1.lib.util.common.RegistryUtil
import net.lumynitystudios.underthestars.content.item.*
import net.lumynitystudios.underthestars.core.references.UTSBlockItemIds
import net.lumynitystudios.underthestars.core.references.UTSItemIds
import net.minecraft.resources.ResourceKey
import net.minecraft.world.item.Item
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
    @JvmField val MARSHMALLOW: Item
    @JvmField val COOKED_MARSHMALLOW: Item
    @JvmField val BURNED_MARSHMALLOW: Item
    @JvmField val MARSHMALLOW_ON_STICK: Item
    @JvmField val COOKED_MARSHMALLOW_ON_STICK: Item
    @JvmField val BURNED_MARSHMALLOW_ON_STICK: Item
    @JvmField val CHOCOLATE_WRAPPED: Item
    @JvmField val CHOCOLATE: Item
    @JvmField val CHOCOLATE_PIECE: Item
    @JvmField val BISCUIT: Item
    @JvmField val STARGAZING_ICON: Item

    init {
        // Block items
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
        SMORE = registerItem(UTSBlockItemIds.SMORE.item(), { p -> SmoreBlockItem(BlockRegistry.SMORE) })

        // Items
        GELATIN = registerItem(UTSItemIds.GELATIN, { p -> KelpGelatin() })
        MARSHMALLOW = registerItem(UTSItemIds.MARSHMALLOW, { p -> Marshmallow() })
        COOKED_MARSHMALLOW = registerItem(UTSItemIds.COOKED_MARSHMALLOW, { p -> CookedMarshmallow() })
        BURNED_MARSHMALLOW = registerItem(UTSItemIds.BURNED_MARSHMALLOW, { p -> BurnedMarshmallow() })
        MARSHMALLOW_ON_STICK = registerItem(UTSItemIds.MARSHMALLOW_ON_STICK, { p -> MarshmallowOnAStick() })
        COOKED_MARSHMALLOW_ON_STICK = registerItem(UTSItemIds.COOKED_MARSHMALLOW_ON_STICK, { p -> CookedMarshmallowOnAStick() })
        BURNED_MARSHMALLOW_ON_STICK = registerItem(UTSItemIds.BURNED_MARSHMALLOW_ON_STICK, { p -> BurnedMarshmallowOnAStick() })
        CHOCOLATE_WRAPPED = registerItem(UTSItemIds.CHOCOLATE_WRAPPED, { p -> WrappedChocolateBar() })
        CHOCOLATE = registerItem(UTSItemIds.CHOCOLATE, { p -> ChocolateBar() })
        CHOCOLATE_PIECE = registerItem(UTSItemIds.CHOCOLATE_PIECE, { p -> ChocolatePiece() })
        BISCUIT = registerItem(UTSItemIds.BISCUIT, { p -> Biscuit() })

        // Other
        STARGAZING_ICON = registerItem(UTSItemIds.STARGAZING_ICON) { p -> Item(p.stacksTo(1)) }
    }

    private fun registerBlockItem(id: BlockItemId, block: Block): Item {
        return RegistryUtil.addBlockItem(id.block().location(), block)
    }

    private fun registerItem(id: ResourceKey<Item>, item: Function<Item.Properties, Item>): Item {
        return RegistryUtil.addItem(id.location(), item)
    }
}