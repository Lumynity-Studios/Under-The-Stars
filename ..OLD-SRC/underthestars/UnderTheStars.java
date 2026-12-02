package net.lumynity.underthestars;

import dev.architectury.event.events.common.InteractionEvent;
import dev.architectury.event.events.common.PlayerEvent;
import dev.architectury.event.events.common.TickEvent;
import net.lumynity.underthestars.registries.*;
import net.lumynity.underthestars.mechanics.logic.HealingCampfire;
import net.lumynity.underthestars.mechanics.logic.SugarRushInsomnia;
import net.lumynity.underthestars.mechanics.advancement.EasterEggAdvancements;
import net.lumynity.underthestars.mechanics.advancement.StargazingAdvancement;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.concurrent.ConcurrentLinkedQueue;

public final class UnderTheStars {
    public static final String MODID = "underthestars";

    public static void init() {
        UtsBlocks.register();
        UtsItems.register();
        UtsTabs.register();
        UtsEffects.register();
        UtsSounds.register();
        registerEvents();
    }
    public static void registerEvents() {
        TickEvent.PLAYER_POST.register(HealingCampfire::onPlayerTick);
        TickEvent.PLAYER_POST.register(StargazingAdvancement::onPlayerTick);
        PlayerEvent.PLAYER_ADVANCEMENT.register(EasterEggAdvancements::onAdvancement);
        InteractionEvent.RIGHT_CLICK_BLOCK.register(SugarRushInsomnia::onSleepAttempt);
    }
}
