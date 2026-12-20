package net.lumynitystudios.uts.content.mechanics.gameplay

import net.justmili.mcl.v1.common.network.util.Text
import net.lumynitystudios.uts.core.references.client.UTSLangKeyIds
import net.lumynitystudios.uts.core.registries.EffectRegistry
import net.minecraft.server.level.ServerPlayer
import net.minecraft.world.entity.player.Player

object SugarRushInsomnia {

    fun check(player: Player): Player.BedSleepingProblem? {
        if (!player.hasEffect(EffectRegistry.SUGAR_RUSH)) return null
        if (player is ServerPlayer) player.displayClientMessage(Text.translate(UTSLangKeyIds.BED_SUGAR_RUSH), true)
        return Player.BedSleepingProblem.OTHER_PROBLEM
    }
}