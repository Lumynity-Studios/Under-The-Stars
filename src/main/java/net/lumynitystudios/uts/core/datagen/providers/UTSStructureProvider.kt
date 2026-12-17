package net.lumynitystudios.uts.core.datagen.providers

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput
import net.justmili.mcl.v1.api.datagen.provider.FabricStructureProvider
import net.minecraft.core.HolderLookup
import java.util.concurrent.CompletableFuture

class UTSStructureProvider(output: FabricDataOutput, registries: CompletableFuture<HolderLookup.Provider>) : FabricStructureProvider(output, registries) {

}