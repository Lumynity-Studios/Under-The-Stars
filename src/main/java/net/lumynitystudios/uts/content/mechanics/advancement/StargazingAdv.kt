package net.lumynitystudios.uts.content.mechanics.advancement

import net.justmili.mcl.v1.lib.util.common.PlayerUtil.grantAdvancement
import net.lumynitystudios.uts.core.references.UTSAdvIds
import net.minecraft.server.level.ServerPlayer
import net.minecraft.world.level.Level

// Grants "Stargazing" advancement if player is looking up into the sky during night for a while
object StargazingAdv {
    private var TIMER = 300 // 15s

    fun tick(player: ServerPlayer) {
        val level: Level = player.level()
        if (!level.isNight) return

        val pitch: Float = player.xRot
        if (pitch > -30f || pitch < -90f) return
        TIMER -= 1
        if (TIMER == 0) grantAdvancement(player, UTSAdvIds.STARGAZING)
    }
}