package net.lumynitystudios.uts.core.datagen;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.lumynitystudios.uts.core.datagen.providers.*;

public class DataGenerator implements DataGeneratorEntrypoint {

    @Override
    public void onInitializeDataGenerator(FabricDataGenerator event) {
        var pack = event.createPack();

        pack.addProvider(UTSLangProvider::new);
        pack.addProvider((output, lookup) -> new UTSModelProvider(output));
        // TODO: loot table, structure stuff and biome/feature stuff
        pack.addProvider(UTSRecipeProvider::new);
        pack.addProvider(UTSAdvProvider::new);
    }
}
