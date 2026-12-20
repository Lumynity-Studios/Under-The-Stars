package net.lumynitystudios.uts.core.registries

import net.justmili.mcl.v1.common.reference.BlockItemId
import net.justmili.mcl.v1.common.resources.util.RegistryUtil
import net.lumynitystudios.uts.content.block.SleepingBag
import net.lumynitystudios.uts.content.block.SmoreBlock
import net.lumynitystudios.uts.core.references.UTSBlockItemIds
import net.minecraft.world.item.DyeColor
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.SoundType
import net.minecraft.world.level.block.state.BlockBehaviour
import net.minecraft.world.level.material.MapColor
import java.util.function.Function

object BlockRegistry {

    @JvmStatic fun init() {}

    @JvmField val WHITE_BAG: Block
    @JvmField val LIGHT_GRAY_BAG: Block
    @JvmField val GRAY_BAG: Block
    @JvmField val BLACK_BAG: Block
    @JvmField val BROWN_BAG: Block
    @JvmField val RED_BAG: Block
    @JvmField val ORANGE_BAG: Block
    @JvmField val YELLOW_BAG: Block
    @JvmField val LIME_BAG: Block
    @JvmField val GREEN_BAG: Block
    @JvmField val CYAN_BAG: Block
    @JvmField val LIGHT_BLUE_BAG: Block
    @JvmField val BLUE_BAG: Block
    @JvmField val PURPLE_BAG: Block
    @JvmField val MAGENTA_BAG: Block
    @JvmField val PINK_BAG: Block
    @JvmField val SMORE: Block

    init {
        WHITE_BAG = register(UTSBlockItemIds.WHITE_BAG) { p -> SleepingBag(p, DyeColor.WHITE) }
        LIGHT_GRAY_BAG = register(UTSBlockItemIds.LIGHT_GRAY_BAG) { p -> SleepingBag(p, DyeColor.LIGHT_GRAY) }
        GRAY_BAG = register(UTSBlockItemIds.GRAY_BAG) { p -> SleepingBag(p, DyeColor.GRAY) }
        BLACK_BAG = register(UTSBlockItemIds.BLACK_BAG) { p -> SleepingBag(p, DyeColor.BLACK) }
        BROWN_BAG = register(UTSBlockItemIds.BROWN_BAG) { p -> SleepingBag(p, DyeColor.BROWN) }
        RED_BAG = register(UTSBlockItemIds.RED_BAG) { p -> SleepingBag(p, DyeColor.RED) }
        ORANGE_BAG = register(UTSBlockItemIds.ORANGE_BAG) { p -> SleepingBag(p, DyeColor.ORANGE) }
        YELLOW_BAG = register(UTSBlockItemIds.YELLOW_BAG) { p -> SleepingBag(p, DyeColor.YELLOW) }
        LIME_BAG = register(UTSBlockItemIds.LIME_BAG) { p -> SleepingBag(p, DyeColor.LIME) }
        GREEN_BAG = register(UTSBlockItemIds.GREEN_BAG) { p -> SleepingBag(p, DyeColor.GREEN) }
        CYAN_BAG = register(UTSBlockItemIds.CYAN_BAG) { p -> SleepingBag(p, DyeColor.CYAN) }
        LIGHT_BLUE_BAG = register(UTSBlockItemIds.LIGHT_BLUE_BAG) { p -> SleepingBag(p, DyeColor.LIGHT_BLUE) }
        BLUE_BAG = register(UTSBlockItemIds.BLUE_BAG) { p -> SleepingBag(p, DyeColor.BLUE) }
        PURPLE_BAG = register(UTSBlockItemIds.PURPLE_BAG) { p -> SleepingBag(p, DyeColor.PURPLE) }
        MAGENTA_BAG = register(UTSBlockItemIds.MAGENTA_BAG) { p -> SleepingBag(p, DyeColor.MAGENTA) }
        PINK_BAG = register(UTSBlockItemIds.PINK_BAG) { p -> SleepingBag(p, DyeColor.PINK) }
        SMORE = register(UTSBlockItemIds.SMORE) { p -> SmoreBlock(p.mapColor(MapColor.TERRACOTTA_WHITE).strength(0.4f).sound(SoundType.NETHER_WART).noOcclusion().lightLevel { 0 }.isSuffocating { s, g, p -> false }.isViewBlocking { s, g, p -> false }) }
    }

    private fun register(id: BlockItemId, block: Function<BlockBehaviour.Properties, Block>): Block = RegistryUtil.addBlock(id.block().location(), block)

    fun getBags() = arrayOf(WHITE_BAG, LIGHT_GRAY_BAG, GRAY_BAG, BLACK_BAG, BROWN_BAG, RED_BAG, ORANGE_BAG, YELLOW_BAG, LIME_BAG, GREEN_BAG, CYAN_BAG, LIGHT_BLUE_BAG, BLUE_BAG, PURPLE_BAG, MAGENTA_BAG, PINK_BAG)
}