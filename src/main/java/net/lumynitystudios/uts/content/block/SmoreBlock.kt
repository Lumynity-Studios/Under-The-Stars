package net.lumynitystudios.uts.content.block

import net.justmili.mcl.v1.lib.util.common.EntityUtil.applyEffect
import net.justmili.mcl.v1.lib.util.common.Sounds.getBlockPch
import net.justmili.mcl.v1.lib.util.common.Sounds.getBlockVol
import net.lumynitystudios.uts.core.registries.EffectRegistry
import net.lumynitystudios.uts.core.registries.ItemRegistry
import net.minecraft.advancements.CriteriaTriggers
import net.minecraft.core.BlockPos
import net.minecraft.core.Direction
import net.minecraft.server.level.ServerPlayer
import net.minecraft.sounds.SoundEvents
import net.minecraft.sounds.SoundSource
import net.minecraft.stats.Stats
import net.minecraft.world.InteractionHand
import net.minecraft.world.InteractionResult
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.BlockItem
import net.minecraft.world.item.context.BlockPlaceContext
import net.minecraft.world.level.BlockGetter
import net.minecraft.world.level.Level
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.SoundType
import net.minecraft.world.level.block.state.BlockState
import net.minecraft.world.level.block.state.StateDefinition
import net.minecraft.world.level.block.state.properties.DirectionProperty
import net.minecraft.world.level.block.state.properties.IntegerProperty
import net.minecraft.world.phys.BlockHitResult
import net.minecraft.world.phys.shapes.CollisionContext
import net.minecraft.world.phys.shapes.VoxelShape

class SmoreBlock(properties: Properties) : Block(properties) {

    init {
        this.registerDefaultState(this.stateDefinition.any().setValue(SMORES, 1).setValue(FACING, Direction.NORTH))
    }

    override fun createBlockStateDefinition(builder: StateDefinition.Builder<Block, BlockState>) {
        builder.add(SMORES, FACING)
    }

    override fun getStateForPlacement(context: BlockPlaceContext): BlockState? {
        val level = context.level
        val pos = context.clickedPos
        val state = level.getBlockState(pos)

        if (state.`is`(this)) {
            val count: Int = state.getValue(SMORES)
            if (count < 3) return state.setValue(SMORES, count + 1)
            return null
        }

        return this.defaultBlockState().setValue(FACING, context.horizontalDirection.opposite)
    }

    override fun getShape(state: BlockState, level: BlockGetter, pos: BlockPos, context: CollisionContext): VoxelShape {
        return when (state.getValue(SMORES)) {
            2 -> DOUBLE
            3 -> TRIPLE
            else -> SINGLE
        }
    }

    override fun propagatesSkylightDown(state: BlockState, level: BlockGetter, pos: BlockPos): Boolean {
        return true
    }

    override fun use(state: BlockState, level: Level, pos: BlockPos, player: Player, hand: InteractionHand, hitResult: BlockHitResult): InteractionResult {
        val stack = player.getItemInHand(hand)
        val item = stack.item
        val isClientSide = level.isClientSide

        // Place
        if (!player.isShiftKeyDown && item is BlockItem && item.block === this) {
            val count: Int = state.getValue(SMORES)
            if (count < 3) {
                if (!isClientSide) {
                    level.setBlock(pos, state.setValue(SMORES, count + 1), 3)
                    level.playSound(null, pos, SoundEvents.WOOL_PLACE, SoundSource.BLOCKS, getBlockVol(SoundType.WOOL), getBlockPch(SoundType.WOOL))
                    if (!player.abilities.instabuild) stack.shrink(1)
                }
                return InteractionResult.sidedSuccess(isClientSide)
            }
            return InteractionResult.PASS
        }

        // Eat
        if (!player.canEat(false)) return InteractionResult.PASS
        if (!isClientSide) {

            // Consume block
            val count: Int = state.getValue(SMORES)
            if (count > 1) {
                level.setBlock(pos, state.setValue(SMORES, count - 1), 3)
            } else {
                level.removeBlock(pos, false)
            }

            // Food, effect, adv trigger and stat awards
            player.getFoodData().eat(NUTRITION, SATURATION)
            if (!player.hasEffect(EffectRegistry.SUGAR_RUSH)) applyEffect(player, EffectRegistry.SUGAR_RUSH, 6000, 0)

            CriteriaTriggers.CONSUME_ITEM.trigger(player as ServerPlayer, stack)
            player.awardStat(Stats.ITEM_USED.get(ItemRegistry.SMORE)) // Yes, give player item used reward for this
        }

        return InteractionResult.sidedSuccess(isClientSide)
    }

    companion object {
        // TODO: Set balanced food property values
        const val NUTRITION: Int = 0
        const val SATURATION: Float = 0f
        val SMORES: IntegerProperty = IntegerProperty.create("smores", 1, 3)
        val FACING: DirectionProperty = DirectionProperty.create("facing", Direction.Plane.HORIZONTAL)
        private val SINGLE: VoxelShape = box(5.0, 0.0, 4.0, 11.0, 4.0, 12.0)
        private val DOUBLE: VoxelShape = box(1.0, 0.0, 1.0, 15.0, 6.0, 15.0)
        private val TRIPLE: VoxelShape = box(1.0, 0.0, 1.0, 15.0, 8.0, 15.0)
    }
}