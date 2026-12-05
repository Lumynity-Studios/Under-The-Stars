package net.lumynitystudios.underthestars.core.registries

import net.fabricmc.fabric.api.entity.event.v1.EntitySleepEvents
import net.justmili.mcl.v1.api.event.server.AdvancementEvents
import net.justmili.mcl.v1.api.event.server.TickEvents
import net.lumynitystudios.underthestars.content.block.SleepingBag
import net.lumynitystudios.underthestars.content.mechanics.advancement.EasterEggAdvancements
import net.lumynitystudios.underthestars.content.mechanics.advancement.StargazingAdvancement
import net.lumynitystudios.underthestars.content.mechanics.logic.HealingCampfire
import net.minecraft.network.chat.Component
import net.minecraft.server.level.ServerPlayer
import net.minecraft.world.entity.player.Player

object EventRegistry {

    @JvmStatic
    fun init() {
        TickEvents.PLAYER_POST.register { player: ServerPlayer ->
            HealingCampfire.onPlayerTick(player)
            StargazingAdvancement.onPlayerTick(player)
        }

        AdvancementEvents.AWARD.register { player, advancement ->
            EasterEggAdvancements.onAdvancement(player, advancement)
        }

        SleepingBag.initEvents()
        EntitySleepEvents.ALLOW_SLEEPING.register { player, _ ->
            if (player.hasEffect(EffectRegistry.SUGAR_RUSH)) {
                if (player.level().isClientSide) player.displayClientMessage(Component.translatable("message.underthestars.sugar_rush_insomnia"), true)
                Player.BedSleepingProblem.OTHER_PROBLEM
            }
            null
        }
    }
}
