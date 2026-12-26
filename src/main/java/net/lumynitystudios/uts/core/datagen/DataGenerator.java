package net.lumynitystudios.uts.core.datagen;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.lumynitystudios.uts.core.datagen.providers.*;
import net.minecraft.core.RegistrySetBuilder;

public class DataGenerator implements DataGeneratorEntrypoint {

    @Override
    public void onInitializeDataGenerator(FabricDataGenerator event) {
        var pack = event.createPack();

        pack.addProvider((output, lookup) -> new UTSModelProvider(output));
        pack.addProvider(UTSLangProvider::new);

        pack.addProvider(UTSBiomeProvider::new);
        pack.addProvider(UTSFeatureProvider::new);
        pack.addProvider(UTSStructureProvider::new);
        pack.addProvider(UTSLootProvider::new);
        pack.addProvider(UTSRecipeProvider::new);
        pack.addProvider(UTSAdvProvider::new);
        var blockTags = pack.addProvider(UTSTagProviders.BlockTagProvider::new);
        pack.addProvider((output, lookup) -> new UTSTagProviders.ItemTagProvider(output, lookup, blockTags.contentsGetter()));
    }

    @Override
    public void buildRegistry(RegistrySetBuilder builder) {
        new UTSFeatureProvider.UTSFeatureBootstrap().bootstrap(builder);
        new UTSStructureProvider.UTSStructureBootstrap().bootstrap(builder);
    }
}
