package net.lumynitystudios.underthestars.content.block;

import net.fabricmc.fabric.api.entity.event.v1.EntitySleepEvents;
import net.justmili.mcl.v1.lib.util.common.PlayerUtil;
import net.lumynitystudios.underthestars.core.references.UTSAdvIds;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BedPart;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.*;

import java.util.Map;

public class SleepingBag extends BedBlock {
    private static final VoxelShape BAG = Block.box(0, 0, 0, 16, 2, 16);
    private static final Map<Direction, VoxelShape> HEAD_SHAPES = Map.of(
        Direction.NORTH, Shapes.or(BAG, Block.box(2, 2, 1, 14, 3, 7)),
        Direction.EAST, Shapes.or(BAG, Block.box(9, 2, 2, 15, 3, 14)),
        Direction.SOUTH, Shapes.or(BAG, Block.box(2, 2, 9, 14, 3, 15)),
        Direction.WEST, Shapes.or(BAG, Block.box(1, 2, 2, 7, 3, 14))
    );

    public SleepingBag(BlockBehaviour.Properties properties, DyeColor color) {
        super(color, properties.sound(SoundType.WOOL));
    }

    public static void initEvents() {
        EntitySleepEvents.ALLOW_SETTING_SPAWN.register((player, pos) -> !isSleepingBag(player, pos));
        EntitySleepEvents.START_SLEEPING.register((entity, pos) -> {
            if (!(entity instanceof ServerPlayer player)) return;
            if (!(player.level().getBlockState(pos).getBlock() instanceof SleepingBag)) return;
            PlayerUtil.grantAdvancement(player, UTSAdvIds.SLEEPING_BAG);
        });
    }

    private static boolean isSleepingBag(Player player, BlockPos pos) {
        return player.level().getBlockState(pos).getBlock() instanceof SleepingBag;
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        if (state.getValue(PART) != BedPart.HEAD) return BAG;
        return HEAD_SHAPES.get(state.getValue(FACING));
    }

    @Override
    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        if (!player.isShiftKeyDown()) return super.use(state, level, pos, player, hand, hit);

        if (player instanceof ServerPlayer serverPlayer) {
            level.removeBlock(pos.relative(getConnectedDirection(state)), false);
            level.removeBlock(pos, false);
            PlayerUtil.give(serverPlayer, new ItemStack(this));
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }
}