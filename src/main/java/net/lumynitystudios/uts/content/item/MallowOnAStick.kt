package net.lumynitystudios.uts.content.item

import net.justmili.mcl.v1.common.world.util.ItemUtil
import net.lumynitystudios.uts.UnderTheStars
import net.lumynitystudios.uts.content.mechanics.logic.MallowArmExtend
import net.minecraft.core.particles.ParticleTypes
import net.minecraft.tags.BlockTags
import net.minecraft.world.InteractionResult
import net.minecraft.world.entity.LivingEntity
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.context.UseOnContext
import net.minecraft.world.level.Level

class MallowOnAStick(properties: Properties, private val eatResult: Item, private val nextCookStage: Item?, private val cookTime: Int) : Item(properties.stacksTo(1)) {

    override fun useOn(context: UseOnContext): InteractionResult {
        val level = context.level
        val isClientSide = level.isClientSide
        val pos = context.clickedPos
        val block = level.getBlockState(pos)
        val player = context.player

        // Check if it can be cooked
        if (player == null || nextCookStage == null) return InteractionResult.PASS
        if (!block.`is`(BlockTags.CAMPFIRES) || !MallowArmExtend.isInReach(player, pos)) return InteractionResult.PASS

        // Tick cooking
        MallowArmExtend.setTarget(player, pos)
        val data = ItemUtil.customDataOf(context.itemInHand)
        val cookTicks = data.get(COOK_TICKS, cookTime)
        if (cookTicks <= 0) {
            context.player?.let { ItemUtil.useHeldWithResult(it, context.hand, nextCookStage) }
            return InteractionResult.sidedSuccess(isClientSide)
        }
        data.set(COOK_TICKS, cookTicks - 1)

        if (isClientSide) {
            val pos = MallowArmExtend.getMallowPos()
            level.addParticle(ParticleTypes.SMOKE, pos.x, pos.y + 0.1, pos.z, 0.0, 0.02, 0.0)
        }

        return InteractionResult.PASS
    }

    override fun finishUsingItem(stack: ItemStack, level: Level, entity: LivingEntity): ItemStack {
        val original = super.finishUsingItem(stack, level, entity)
        return if (entity is Player && entity.abilities.instabuild) original else ItemStack(eatResult)
    }

    private companion object {
        @JvmField val COOK_TICKS: String = UnderTheStars.asStrId("cook_time")
    }
}