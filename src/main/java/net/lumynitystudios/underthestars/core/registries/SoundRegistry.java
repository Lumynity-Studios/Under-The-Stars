package net.lumynitystudios.underthestars.core.registries;

import net.justmili.mcl.v1.lib.util.common.RegistryUtil;
import net.lumynitystudios.underthestars.core.references.UTSSoundIds;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;

public class SoundRegistry {

    public static void init() {}

    public static final SoundEvent CANDY_WRAPPING = registerVariableRangeSoundEvent(UTSSoundIds.CANDY_WRAPPING);

    public static SoundEvent registerVariableRangeSoundEvent(ResourceLocation id) {
        return RegistryUtil.addVariableRangeSoundEvent(id);
    }
}