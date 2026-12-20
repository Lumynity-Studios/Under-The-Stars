package net.lumynitystudios.uts.core.registries

import net.justmili.mcl.v1.common.resources.util.RegistryUtil
import net.lumynitystudios.uts.UnderTheStars
import net.lumynitystudios.uts.content.effect.SugarRush
import net.minecraft.world.effect.MobEffect

object EffectRegistry {
    @JvmStatic fun init() {}

    @JvmField val SUGAR_RUSH: MobEffect = SugarRush()

    init {
        register("sugar_rush", SUGAR_RUSH)
    }

    private fun register(name: String, effect: MobEffect) {
        RegistryUtil.addMobEffect(UnderTheStars.asId(name), effect)
    }
}