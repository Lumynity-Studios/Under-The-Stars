package net.lumynitystudios.uts.content.mechanics.gameplay

import net.justmili.mcl.v1.common.world.util.EntityUtil
import net.minecraft.core.BlockPos
import net.minecraft.server.level.ServerPlayer
import net.minecraft.world.effect.MobEffects
import net.minecraft.world.level.Level
import net.minecraft.world.level.block.CampfireBlock
import net.minecraft.world.phys.AABB

object HealingCampfire {

    fun tick(player: ServerPlayer) {
        val level: Level = player.level()
        val playerPos: BlockPos = player.blockPosition()

        var nearCampfire = false
        val area = AABB(playerPos.offset(-6, -2, -6), playerPos.offset(7, 3, 7))

        for (pos in BlockPos.betweenClosed(area.minX.toInt(), area.minY.toInt(), area.minZ.toInt(), area.maxX.toInt() - 1, area.maxY.toInt() - 1, area.maxZ.toInt() - 1)) {
            val state = level.getBlockState(pos)
            if (state.block is CampfireBlock && state.getValue(CampfireBlock.LIT) == true && !level.getBlockState(pos.below()).isAir) {
                nearCampfire = true
                break
            }
        }

        if (nearCampfire && player.hurtTime == 0 && (player.y >= 63 || (player.y <= -16 && player.y >= -48))) {
            EntityUtil.applyEffect(player, MobEffects.REGENERATION, 100, 0, ambientSource = true, showParticles = false, showIcon = false)
        }
    }
}