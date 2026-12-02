package net.lumynitystudios.underthestars.core.registries;

import net.justmili.mcl.v1.api.event.server.TickEvents;
import net.lumynitystudios.underthestars.content.mechanics.logic.HealingCampfire;

public class EventRegistry {

    public static void init() {
        TickEvents.PLAYER_POST.register(HealingCampfire::onPlayerTick);
    }
}
