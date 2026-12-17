package net.lumynitystudios.uts.core.datagen.providers

import com.mojang.datafixers.util.Either
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput
import net.fabricmc.fabric.api.datagen.v1.provider.FabricAdvancementProvider
import net.justmili.mcl.v1.lib.util.common.IdUtil
import net.justmili.mcl.v1.lib.util.common.datagen.AdvDatagen
import net.lumynitystudios.uts.UnderTheStars
import net.lumynitystudios.uts.core.references.UTSAdvIds
import net.lumynitystudios.uts.core.references.client.UTSLangKeyIds
import net.lumynitystudios.uts.core.registries.ItemRegistry
import net.minecraft.advancements.Advancement
import net.minecraft.advancements.FrameType
import net.minecraft.network.chat.Component
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.item.Items
import net.minecraft.world.level.ItemLike
import java.util.function.Consumer

class UTSAdvProvider(output: FabricDataOutput) : FabricAdvancementProvider(output) {

    override fun generateAdvancement(consumer: Consumer<Advancement>) {
        val adventure = AdvDatagen.getVanilla(Either.right("adventure/root"))
        val animalTame = AdvDatagen.getVanilla("")

        val campfire = AdvDatagen.create(adventure, Items.CAMPFIRE, UTSLangKeyIds.PLACE_CAMPFIRE_NAME, UTSLangKeyIds.PLACE_CAMPFIRE_DESC)
            .build(UTSAdvIds.PLACE_CAMPFIRE)
        val sleepingBag = AdvDatagen.create(campfire, ItemRegistry.BLUE_BAG, UTSLangKeyIds.SLEEPING_BAG_NAME, UTSLangKeyIds.SLEEPING_BAG_DESC, FrameType.GOAL)
            .build(UTSAdvIds.SLEEPING_BAG)
        val stargazing = AdvDatagen.create(sleepingBag, ItemRegistry.STARGAZING_ICON, UTSLangKeyIds.STARGAZING_NAME, UTSLangKeyIds.STARGAZING_DESC, FrameType.GOAL)
            .build(UTSAdvIds.STARGAZING)

        // TODO: add advancement for getting kelp and cocoa beans in husbandry
        //val kelp = AdvDatagen.create()
        //val gelatin = AdvDatagen.create(kelp, ItemRegistry.GELATIN, UTSLangKeyIds.EAT_GELATIN_NAME, UTSLangKeyIds.EAT_GELATIN_DESC)
        val mallow = AdvDatagen.create(campfire, ItemRegistry.MALLOW, UTSLangKeyIds.CRAFT_MALLOW_NAME, UTSLangKeyIds.CRAFT_MALLOW_DESC)
        val cookedMallowOnStick = AdvDatagen.create(mallow, ItemRegistry.COOKED_MALLOW_ON_STICK, UTSLangKeyIds.COOK_MALLOW_ON_STICK_NAME, UTSLangKeyIds.COOK_MALLOW_ON_STICK_DESC)
        val burnedMallow = AdvDatagen.create(cookedMallowOnStick, ItemRegistry.BURNED_MALLOW_ON_STICK, UTSLangKeyIds.BURNED_MALLOW_NAME, UTSLangKeyIds.BURNED_MALLOW_DESC)
        //val cocoa = AdvDatagen.create()
        //val chocolate = AdvDatagen.create(cocoa, ItemRegistry.CHOCOLATE, UTSLangKeyIds.PLACE_CAMPFIRE_NAME, UTSLangKeyIds.PLACE_CAMPFIRE_DESC)
        val smore = AdvDatagen.create(cookedMallowOnStick, ItemRegistry.SMORE, UTSLangKeyIds.PLACE_CAMPFIRE_NAME, UTSLangKeyIds.PLACE_CAMPFIRE_DESC)
        val biscuitTame = AdvDatagen.create(animalTame, ItemRegistry.BISCUIT, UTSLangKeyIds.PLACE_CAMPFIRE_NAME, UTSLangKeyIds.PLACE_CAMPFIRE_DESC)
        val shadevtHidden = AdvDatagen.create(burnedMallow, Items.CHARCOAL, UTSLangKeyIds.PLACE_CAMPFIRE_NAME, UTSLangKeyIds.PLACE_CAMPFIRE_DESC)

        // TODO: finish the advancements
    }

    private fun asId(name: String): ResourceLocation = UnderTheStars.asId(name)
}