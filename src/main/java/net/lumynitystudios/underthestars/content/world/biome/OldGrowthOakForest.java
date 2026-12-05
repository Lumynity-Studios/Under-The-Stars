package net.lumynitystudios.underthestars.content.world.biome;

import com.mojang.datafixers.util.Pair;
import net.lumynitystudios.underthestars.core.references.UTSBiomeIds;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Climate;
import terrablender.api.ParameterUtils.*;
import terrablender.api.Region;
import terrablender.api.RegionType;

import java.util.function.Consumer;

public class OldGrowthOakForest extends Region {

    public OldGrowthOakForest() {
        super(UTSBiomeIds.OLD_GROWTH_OAK.location(), RegionType.OVERWORLD, 0);
    }

    @Override
    public void addBiomes(Registry<Biome> registry, Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> mapper) {

        // TODO: Rework. Should spawn about the same as an oak forest but rarer and slightly bigger
        new ParameterPointListBuilder()
            .temperature(Temperature.WARM)
            .humidity(Humidity.span(Humidity.DRY, Humidity.NEUTRAL))
            .continentalness(Continentalness.span(Continentalness.MID_INLAND, Continentalness.FAR_INLAND))
            .erosion(Erosion.EROSION_2)
            .depth(Depth.SURFACE)
            .weirdness(Weirdness.span(Weirdness.MID_SLICE_NORMAL_ASCENDING, Weirdness.MID_SLICE_NORMAL_DESCENDING))
            .build().forEach(point -> this.addBiome(mapper, point, UTSBiomeIds.OLD_GROWTH_OAK));
    }
}
