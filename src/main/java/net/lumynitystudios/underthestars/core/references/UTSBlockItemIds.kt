package net.lumynitystudios.underthestars.core.references

import net.justmili.mcl.v1.lib.reference.BlockItemId
import net.lumynitystudios.underthestars.UnderTheStars

object UTSBlockItemIds {
    @JvmField val SMORE = create("smore")
    @JvmField val WHITE_BAG = create("white_sleeping_bag")
    @JvmField val LIGHT_GRAY_BAG = create("light_gray_sleeping_bag")
    @JvmField val GRAY_BAG = create("gray_sleeping_bag")
    @JvmField val BLACK_BAG = create("black_sleeping_bag")
    @JvmField val BROWN_BAG = create("brown_sleeping_bag")
    @JvmField val RED_BAG = create("red_sleeping_bag")
    @JvmField val ORANGE_BAG = create("orange_sleeping_bag")
    @JvmField val YELLOW_BAG = create("yellow_sleeping_bag")
    @JvmField val LIME_BAG = create("lime_sleeping_bag")
    @JvmField val GREEN_BAG = create("green_sleeping_bag")
    @JvmField val CYAN_BAG = create("cyan_sleeping_bag")
    @JvmField val LIGHT_BLUE_BAG = create("light_blue_sleeping_bag")
    @JvmField val BLUE_BAG = create("blue_sleeping_bag")
    @JvmField val PURPLE_BAG = create("purple_sleeping_bag")
    @JvmField val MAGENTA_BAG = create("magenta_sleeping_bag")
    @JvmField val PINK_BAG = create("pink_sleeping_bag")

    private fun create(blockId: String, itemId: String = blockId): BlockItemId = BlockItemId.create(UnderTheStars.asId(blockId), UnderTheStars.asId(itemId))
}
