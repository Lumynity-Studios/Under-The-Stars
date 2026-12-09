package net.lumynitystudios.uts;

import net.fabricmc.api.ModInitializer;
import net.justmili.mcl.v1.lib.util.ModUtil;
import net.justmili.mcl.v1.lib.util.common.IdUtil;
import net.lumynitystudios.uts.core.registries.*;
import net.minecraft.resources.ResourceLocation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Optional;

public class UnderTheStars implements ModInitializer {
    public static final Logger LOGGER = LoggerFactory.getLogger(UnderTheStars.class);
    public static final String ID_OLD = "underthestars";
    public static final String ID = "under_the_stars";
    public static final String NAME = "Under The Stars";
    public static final String BUILD = "1.3.0";

    @Override
    public void onInitialize() {
        ModUtil.specialInitMessage(LOGGER, NAME, ID, BUILD, ModUtil.VersionType.PUBLIC_RELEASE);

        BlockRegistry.init();
        ItemRegistry.init();
        BiomeRegistry.init();
        EventRegistry.init();
        SoundRegistry.init();
        EffectRegistry.init();
        TabRegistry.init();
    }

    public static ResourceLocation asId(String path) {
        return IdUtil.parse(ID, path);
    }

    public static Optional<ResourceLocation> asOptId(String path) {
        return Optional.of(IdUtil.parse(ID, path));
    }

    public static String asStrId(String path) {
        return IdUtil.parse(ID, path).toString();
    }
}
