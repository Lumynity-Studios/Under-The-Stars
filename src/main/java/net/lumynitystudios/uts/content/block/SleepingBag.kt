package net.lumynitystudios.uts.content.block

import net.fabricmc.fabric.api.entity.event.v1.EntitySleepEvents
import net.justmili.mcl.v1.common.world.util.ItemUtil.give
import net.justmili.mcl.v1.common.world.util.LevelUtil.setAir
import net.justmili.mcl.v1.common.world.util.PlayerUtil
import net.lumynitystudios.uts.core.references.UTSAdvIds
import net.minecraft.core.BlockPos
import net.minecraft.core.Direction
import net.minecraft.server.level.ServerPlayer
import net.minecraft.world.InteractionHand
import net.minecraft.world.InteractionResult
import net.minecraft.world.entity.LivingEntity
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.DyeColor
import net.minecraft.world.item.ItemStack
import net.minecraft.world.level.BlockGetter
import net.minecraft.world.level.Level
import net.minecraft.world.level.block.*
import net.minecraft.world.level.block.entity.BlockEntity
import net.minecraft.world.level.block.state.BlockState
import net.minecraft.world.level.block.state.properties.BedPart
import net.minecraft.world.phys.BlockHitResult
import net.minecraft.world.phys.shapes.*

class SleepingBag(properties: Properties, color: DyeColor) : BedBlock(color, properties.sound(SoundType.WOOL)) {

    override fun getShape(state: BlockState, level: BlockGetter, pos: BlockPos, context: CollisionContext): VoxelShape {
        if (state.getValue(PART) != BedPart.HEAD) return BAG
        return when (state.getValue(FACING)) {
            Direction.NORTH -> HEAD_NORTH
            Direction.EAST -> HEAD_EAST
            Direction.SOUTH -> HEAD_SOUTH
            else -> HEAD_WEST
        }
    }

    override fun getRenderShape(state: BlockState): RenderShape = RenderShape.MODEL

    override fun newBlockEntity(blockPos: BlockPos, blockState: BlockState): BlockEntity? = null

    override fun use(state: BlockState, level: Level, pos: BlockPos, player: Player, hand: InteractionHand, hitResult: BlockHitResult): InteractionResult {
        if (!player.isShiftKeyDown) return super.use(state, level, pos, player, hand, hitResult)

        if (player is ServerPlayer) {
            level.setAir(pos.relative(getConnectedDirection(state)), UPDATE_ALL or UPDATE_KNOWN_SHAPE)
            level.setAir(pos, UPDATE_ALL or UPDATE_KNOWN_SHAPE)
            player.give(ItemStack(this))
        }
        return InteractionResult.sidedSuccess(level.isClientSide)
    }

    companion object {
        private val BAG: VoxelShape = box(0.0, 0.0, 0.0, 16.0, 2.0, 16.0)
        private val HEAD_NORTH: VoxelShape = Shapes.or(BAG, box(2.0, 2.0, 1.0, 14.0, 3.0, 7.0))
        private val HEAD_EAST: VoxelShape = Shapes.or(BAG, box(9.0, 2.0, 2.0, 15.0, 3.0, 14.0))
        private val HEAD_SOUTH: VoxelShape = Shapes.or(BAG, box(2.0, 2.0, 9.0, 14.0, 3.0, 15.0))
        private val HEAD_WEST: VoxelShape = Shapes.or(BAG, box(1.0, 2.0, 2.0, 7.0, 3.0, 14.0))

        fun initEvents() {
            EntitySleepEvents.ALLOW_SETTING_SPAWN.register { player, pos -> !isSleepingBag(player, pos) }
            EntitySleepEvents.START_SLEEPING.register { entity, pos ->
                if (entity !is ServerPlayer) return@register
                if (!(isSleepingBag(entity, pos) && entity.level().canSeeSky(entity.blockPosition()))) return@register
                PlayerUtil.grantAdvancement(entity, UTSAdvIds.SLEEPING_BAG)
            }
        }

        private fun isSleepingBag(player: Player, pos: BlockPos): Boolean {
            return player.level().getBlockState(pos).block is SleepingBag
        }
    }
}