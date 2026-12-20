package net.lumynitystudios.uts.core.registries

import net.justmili.mcl.v1.common.resources.util.RegistryUtil
import net.lumynitystudios.uts.core.references.UTSSoundIds
import net.minecraft.resources.ResourceLocation
import net.minecraft.sounds.SoundEvent

object SoundRegistry {

    @JvmStatic fun init() {}

    @JvmField val CANDY_WRAPPING: SoundEvent = registerVariableRangeSoundEvent(UTSSoundIds.CANDY_WRAPPING)

    private fun registerVariableRangeSoundEvent(id: ResourceLocation): SoundEvent = RegistryUtil.addVariableRangeSoundEvent(id)
}