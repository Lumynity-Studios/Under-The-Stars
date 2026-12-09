package net.lumynitystudios.uts.content.world.biome;

import com.mojang.datafixers.util.Pair;
import net.lumynitystudios.uts.core.references.UTSBiomeIds;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.*;
import terrablender.api.Region;
import terrablender.api.RegionType;

import java.util.function.Consumer;

public class OldGrowthOakForest extends Region {

    public OldGrowthOakForest() {
        super(UTSBiomeIds.OLD_GROWTH_OAK.location(), RegionType.OVERWORLD, 0);
    }

    @Override
    public void addBiomes(Registry<Biome> registry, Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> mapper) {
        this.addModifiedVanillaOverworldBiomes(mapper, builder -> builder.replaceBiome(Biomes.FOREST, UTSBiomeIds.OLD_GROWTH_OAK));
    }
}
