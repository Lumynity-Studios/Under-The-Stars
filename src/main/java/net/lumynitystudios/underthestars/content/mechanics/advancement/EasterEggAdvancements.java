package net.lumynitystudios.underthestars.content.mechanics.advancement;

import net.justmili.mcl.v1.lib.util.Platform;
import net.justmili.mcl.v1.lib.util.common.PlayerUtil;
import net.justmili.mcl.v1.lib.util.common.TickUtil;
import net.lumynitystudios.underthestars.core.references.UTSAdvIds;
import net.minecraft.advancements.Advancement;
import net.minecraft.server.level.ServerPlayer;

public class EasterEggAdvancements {
    public static final String THESHADEVT_UUID = "b58fcc72-74fa-461c-9f84-697ca2b7e409";

    public static void onAdvancement(ServerPlayer player, Advancement advancement) {
        if (!(player.getStringUUID().equals(THESHADEVT_UUID) || Platform.IS_DEV_ENV)) return;
        if (PlayerUtil.hasAdvancement(player, UTSAdvIds.BURNED_MELLOW)) PlayerUtil.grantAdvancement(player, UTSAdvIds.BURNED_MELLOW);
    }
}
