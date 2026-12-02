package net.lumynitystudios.underthestars.content.mechanics.advancement;

import net.justmili.mcl.v1.lib.util.common.PlayerUtil;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.lumynity.underthestars.UnderTheStars;

public class StargazingAdvancement {
    private static int countdown = 15*20;

    public static void onPlayerTick(Player player) {
        if (!(player instanceof ServerPlayer serverPlayer)) return;
        Level level = serverPlayer.level();
        if (!level.isNight()) return;

        float pitch = serverPlayer.getXRot();
        if (pitch > -30.0F || pitch < -90.0F) return;
        countdown = countdown - 1;

        if (PlayerUtil.hasAdvancement(serverPlayer, "exploration/stargazing")) return;
        if (countdown == 0) PlayerUtil.grantAdvancement(serverPlayer, "exploration/stargazing");
    }
}
