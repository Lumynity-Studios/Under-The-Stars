package net.lumynitystudios.underthestars.content.mechanics.advancement;

import net.justmili.mcl.v1.lib.util.common.PlayerUtil;
import net.lumynitystudios.underthestars.core.references.UTSAdvIds;
import net.minecraft.server.level.ServerPlayer;

public class StargazingAdvancement {
    private static int countdown = 15 * 20;

    public static void onPlayerTick(ServerPlayer player) {
        var level = player.level();
        if (!level.isNight()) return;

        float pitch = player.getXRot();
        if (pitch > -30f || pitch < -90f) return;
        countdown = countdown - 1;

        if (countdown == 0) PlayerUtil.grantAdvancement(player, UTSAdvIds.STARGAZING);
    }
}
