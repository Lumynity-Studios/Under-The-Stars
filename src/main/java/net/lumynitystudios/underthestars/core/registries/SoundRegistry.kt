package net.lumynitystudios.underthestars.core.registries

import net.justmili.mcl.v1.lib.util.common.RegistryUtil
import net.lumynitystudios.underthestars.core.references.UTSSoundIds
import net.minecraft.resources.ResourceLocation
import net.minecraft.sounds.SoundEvent

object SoundRegistry {

    @JvmStatic fun init() {}

    @JvmField val CANDY_WRAPPING: SoundEvent = registerVariableRangeSoundEvent(UTSSoundIds.CANDY_WRAPPING)

    private fun registerVariableRangeSoundEvent(id: ResourceLocation): SoundEvent {
        return RegistryUtil.addVariableRangeSoundEvent(id)
    }
}