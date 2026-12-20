package net.lumynitystudios.uts.content.item

import net.justmili.mcl.config.Config
import net.justmili.mcl.v1.common.world.util.ItemUtil
import net.lumynitystudios.uts.UnderTheStars
import net.minecraft.tags.BlockTags
import net.minecraft.world.InteractionResult
import net.minecraft.world.entity.LivingEntity
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.context.UseOnContext
import net.minecraft.world.level.Level

class MallowOnAStick(properties: Properties, private val eatResult: Item, private val nextCookStage: Item?, var cookTicks: Int) : Item(properties.stacksTo(1)) {

    init {

    }

    override fun useOn(context: UseOnContext): InteractionResult {
        val level = context.level
        val pos = context.clickedPos
        val block = level.getBlockState(pos)

        // Check if it can be cooked
        if (nextCookStage == null) return InteractionResult.PASS
        if (!block.`is`(BlockTags.CAMPFIRES)) return InteractionResult.PASS

        // Tick cooking
        // TODO: replace variable with custom data
        if (cookTicks <= 0) {
            cookTicks = 0
            context.player?.let { ItemUtil.useHeldWithResult(it, context.hand, nextCookStage) }
            return InteractionResult.sidedSuccess(level.isClientSide)
        }
        cookTicks -= 1

        // MCL debug to check if it ticks even when held down RC, it does and even retains diff values between items :D
        // To be deleted later
        if (Config.enableDebug.get()) UnderTheStars.LOGGER.info("cookTicks {}", cookTicks)

        return InteractionResult.PASS
    }

    override fun finishUsingItem(stack: ItemStack, level: Level, entity: LivingEntity): ItemStack {
        val original = super.finishUsingItem(stack, level, entity)
        return if (entity is Player && entity.abilities.instabuild) original else ItemStack(eatResult)
    }
}