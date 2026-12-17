package net.lumynitystudios.uts.core.datagen;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.lumynitystudios.uts.core.datagen.providers.*;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;

public class DataGenerator implements DataGeneratorEntrypoint {

    @Override
    public void onInitializeDataGenerator(FabricDataGenerator event) {
        var pack = event.createPack();

        pack.addProvider((output, lookup) -> new UTSModelProvider(output));
        pack.addProvider(UTSLangProvider::new);

        pack.addProvider(UTSBiomeProvider::new);
        pack.addProvider(UTSFeatureProvider::new);
        // TODO: structure datagen
        // TODO: loot datagen
        pack.addProvider(UTSRecipeProvider::new);
        pack.addProvider(UTSAdvProvider::new);
    }

    @Override
    public void buildRegistry(RegistrySetBuilder builder) {
        builder.add(Registries.CONFIGURED_FEATURE, UTSFeatureProvider::buildConfiguredFeatures);
        builder.add(Registries.PLACED_FEATURE, UTSFeatureProvider::buildPlacedFeatures);
        //builder.add(Registries.TEMPLATE_POOL, UTSPools::bootstrap);
        //builder.add(Registries.STRUCTURE, UTSStructures::bootstrap);
        //builder.add(Registries.STRUCTURE_SET, UTSStructureSets::bootstrap);
    }
}
