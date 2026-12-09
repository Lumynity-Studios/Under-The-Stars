package net.lumynitystudios.uts.content.mechanics.gameplay

import net.lumynitystudios.uts.core.references.client.UTSLangKeyIds
import net.lumynitystudios.uts.core.registries.EffectRegistry
import net.minecraft.network.chat.Component
import net.minecraft.world.entity.player.Player

object SugarRushInsomnia {

    fun check(player: Player): Player.BedSleepingProblem? {
        if (player.hasEffect(EffectRegistry.SUGAR_RUSH)) {
            if (player.level().isClientSide) player.displayClientMessage(Component.literal(UTSLangKeyIds.BED_SUGAR_RUSH), true)
            Player.BedSleepingProblem.OTHER_PROBLEM
        }
        return null
    }
}