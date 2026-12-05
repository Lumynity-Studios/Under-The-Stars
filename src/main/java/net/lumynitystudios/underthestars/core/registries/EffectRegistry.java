package net.lumynitystudios.underthestars.core.registries;

import net.justmili.mcl.v1.lib.util.common.RegistryUtil;
import net.lumynitystudios.underthestars.UnderTheStars;
import net.lumynitystudios.underthestars.content.effect.SugarRush;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;

public class EffectRegistry {

    public static void init() {}

    public static final MobEffect SUGAR_RUSH = new SugarRush();

    static {
        register("sugar_rush", SUGAR_RUSH);
    }

    public static void register(String name, MobEffect effect) {
        RegistryUtil.addMobEffect(UnderTheStars.asId(name), effect);
    }
}