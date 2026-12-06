package net.lumynitystudios.uts.core.registries

import net.fabricmc.fabric.api.entity.event.v1.EntitySleepEvents
import net.justmili.mcl.v1.api.event.server.AdvancementEvents
import net.justmili.mcl.v1.api.event.server.TickEvents
import net.lumynitystudios.uts.content.block.SleepingBag
import net.lumynitystudios.uts.content.mechanics.advancement.HiddenAdvs
import net.lumynitystudios.uts.content.mechanics.advancement.StargazingAdv
import net.lumynitystudios.uts.content.mechanics.gameplay.HealingCampfire
import net.lumynitystudios.uts.content.mechanics.gameplay.SugarRushInsomnia

object EventRegistry {

    @JvmStatic
    fun init() {
        TickEvents.PLAYER_POST.register { player ->
            HealingCampfire.tick(player)
            StargazingAdv.tick(player)
        }
        AdvancementEvents.AWARD.register { player, _ -> HiddenAdvs.shadeVtCooking(player) }
        SleepingBag.initEvents()
        EntitySleepEvents.ALLOW_SLEEPING.register { player, _ -> SugarRushInsomnia.check(player) }
    }
}
