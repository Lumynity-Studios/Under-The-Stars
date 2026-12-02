package net.lumynitystudios.underthestars.content.mechanics.logic;

import net.justmili.mcl.v1.lib.util.common.EntityUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.CampfireBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;

public class HealingCampfire {

    public static void onPlayerTick(ServerPlayer player) {
        var level = player.level();
        var playerPos = player.blockPosition();

        boolean nearCampfire = false;
        var area = new AABB(
            playerPos.offset(-6, -2, -6),
            playerPos.offset(7, 3, 7)
        );

        for (var pos : BlockPos.betweenClosed(
            (int) area.minX, (int) area.minY, (int) area.minZ,
            (int) area.maxX - 1, (int) area.maxY - 1, (int) area.maxZ - 1
        )) {
            var state = level.getBlockState(pos);

            if (state.getBlock() instanceof CampfireBlock &&
                state.getValue(CampfireBlock.LIT) &&
                !level.getBlockState(pos.below()).isAir()
            ) {
                nearCampfire = true;
                break;
            }
        }

        if (nearCampfire &&
            player.hurtTime == 0 &&
            (player.getY() >= 63 || (player.getY() <= -16 && player.getY() >= -48))
        ) {
            EntityUtil.applyEffect(player, MobEffects.REGENERATION, 100, 0, true, false, true);
        }
    }
}
