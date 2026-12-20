package net.lumynitystudios.uts.content.mechanics.advancement

import net.justmili.mcl.v1.common.util.Platform
import net.justmili.mcl.v1.common.world.util.PlayerUtil
import net.lumynitystudios.uts.core.references.UTSAdvIds
import net.minecraft.server.level.ServerPlayer

object HiddenAdvs {
    const val THESHADEVT_UUID: String = "b58fcc72-74fa-461c-9f84-697ca2b7e409"

    fun shadeVtCooking(player: ServerPlayer) {
        if (!(player.getStringUUID() == THESHADEVT_UUID || Platform.IS_DEV_ENV)) return
        if (PlayerUtil.hasAdvancement(player, UTSAdvIds.BURNED_MALLOW)) PlayerUtil.grantAdvancement(player, UTSAdvIds.SHADE_CANT_COOK)
    }
}
