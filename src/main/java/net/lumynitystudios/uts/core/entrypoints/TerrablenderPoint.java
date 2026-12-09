package net.lumynitystudios.uts.core.entrypoints;

import net.lumynitystudios.uts.content.world.biome.OldGrowthOakForest;
import terrablender.api.Regions;
import terrablender.api.TerraBlenderApi;

public class TerrablenderPoint implements TerraBlenderApi {

    @Override
    public void onTerraBlenderInitialized() {
        Regions.register(new OldGrowthOakForest());
    }
}
