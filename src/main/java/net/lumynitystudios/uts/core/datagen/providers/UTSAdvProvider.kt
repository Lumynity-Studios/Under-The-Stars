package net.lumynitystudios.uts.core.datagen.providers

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput
import net.fabricmc.fabric.api.datagen.v1.provider.FabricAdvancementProvider
import net.justmili.mcl.v1.common.datagen.util.AdvDatagen
import net.justmili.mcl.v1.common.datagen.util.RecipeDatagen
import net.lumynitystudios.uts.core.references.UTSAdvIds
import net.lumynitystudios.uts.core.references.client.UTSLangKeyIds
import net.lumynitystudios.uts.core.registries.ItemRegistry
import net.minecraft.advancements.Advancement
import net.minecraft.advancements.CriterionTriggerInstance
import net.minecraft.advancements.FrameType
import net.minecraft.advancements.critereon.*
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.item.Items
import net.minecraft.world.level.ItemLike
import net.minecraft.world.level.block.Blocks
import java.util.function.Consumer

class UTSAdvProvider(output: FabricDataOutput) : FabricAdvancementProvider(output) {

    override fun generateAdvancement(consumer: Consumer<Advancement>) {
        val adventure = AdvDatagen.getVanilla("adventure/root")
        val plantSeed = AdvDatagen.getVanilla("husbandry/plant_seed")
        val animalTame = AdvDatagen.getVanilla("husbandry/tame_an_animal")
        val catchFish = AdvDatagen.getVanilla("husbandry/fishy_business")

        // TODO: Add recipe awards

        // Place campfire
        val campfire = AdvDatagen.create(adventure, Items.CAMPFIRE, UTSLangKeyIds.PLACE_CAMPFIRE_NAME, UTSLangKeyIds.PLACE_CAMPFIRE_DESC)
            .finish(ItemUsedOnLocationTrigger.TriggerInstance.placedBlock(Blocks.CAMPFIRE), UTSAdvIds.PLACE_CAMPFIRE, "place_campfire", consumer)

        // Sleep in a sleeping bag under the open sky
        val sleepingBag = AdvDatagen.create(campfire, ItemRegistry.BLUE_BAG, UTSLangKeyIds.SLEEPING_BAG_NAME, UTSLangKeyIds.SLEEPING_BAG_DESC, FrameType.GOAL)
            .finish(ImpossibleTrigger.TriggerInstance(), UTSAdvIds.SLEEPING_BAG, "sleep_in_sleeping_bag", consumer)

        // Look at the stars for 15s
        AdvDatagen.create(sleepingBag, ItemRegistry.STARGAZING_ICON, UTSLangKeyIds.STARGAZING_NAME, UTSLangKeyIds.STARGAZING_DESC, FrameType.GOAL)
            .finish(ImpossibleTrigger.TriggerInstance(), UTSAdvIds.STARGAZING, "look_at_stars", consumer)

        // Obtain kelp
        val kelp = AdvDatagen.create(catchFish, Items.KELP, UTSLangKeyIds.GET_KELP_NAME, UTSLangKeyIds.GET_KELP_DESC)
            .finish(InventoryChangeTrigger.TriggerInstance.hasItems(Items.KELP, Items.DRIED_KELP), UTSAdvIds.GET_KELP, has(Items.KELP), consumer)

        // Obtain cocoa beans
        val cocoa = AdvDatagen.create(plantSeed, Items.COCOA_BEANS, UTSLangKeyIds.GET_COCOA_NAME, UTSLangKeyIds.GET_COCOA_DESC)
            .finish(InventoryChangeTrigger.TriggerInstance.hasItems(Items.COCOA_BEANS), UTSAdvIds.GET_COCOA, has(Items.COCOA_BEANS), consumer)

        // Make cookies
        AdvDatagen.create(cocoa, Items.COOKIE, UTSLangKeyIds.MAKE_COOKIES_NAME, UTSLangKeyIds.MAKE_COOKIES_DESC)
            .finish(InventoryChangeTrigger.TriggerInstance.hasItems(Items.COOKIE), UTSAdvIds.MAKE_COOKIES, has(Items.COOKIE), consumer)

        // Eat gelatin
        AdvDatagen.create(kelp, ItemRegistry.GELATIN, UTSLangKeyIds.EAT_GELATIN_NAME, UTSLangKeyIds.EAT_GELATIN_DESC)
            .finish(ConsumeItemTrigger.TriggerInstance.usedItem(ItemRegistry.GELATIN), UTSAdvIds.EAT_GELATIN, "eat_gelatin", consumer)

        // Make a mallow
        val mallow = AdvDatagen.create(campfire, ItemRegistry.MALLOW, UTSLangKeyIds.MAKE_MALLOW_NAME, UTSLangKeyIds.MAKE_MALLOW_DESC)
            .finish(InventoryChangeTrigger.TriggerInstance.hasItems(ItemRegistry.MALLOW, ItemRegistry.MALLOW_ON_STICK), UTSAdvIds.MAKE_MALLOW, has(ItemRegistry.MALLOW), consumer)

        // Cook a marshmallow
        val cookedMallowOnStick = AdvDatagen.create(mallow, ItemRegistry.COOKED_MALLOW_ON_STICK, UTSLangKeyIds.COOK_MALLOW_ON_STICK_NAME, UTSLangKeyIds.COOK_MALLOW_ON_STICK_DESC)
            .finish(InventoryChangeTrigger.TriggerInstance.hasItems(ItemRegistry.COOKED_MALLOW, ItemRegistry.COOKED_MALLOW_ON_STICK), UTSAdvIds.COOK_MALLOW_ON_STICK, has(ItemRegistry.COOKED_MALLOW), consumer)

        // Burn a mallow
        val burnedMallow = AdvDatagen.create(cookedMallowOnStick, ItemRegistry.BURNED_MALLOW_ON_STICK, UTSLangKeyIds.BURNED_MALLOW_NAME, UTSLangKeyIds.BURNED_MALLOW_DESC)
            .finish(InventoryChangeTrigger.TriggerInstance.hasItems(ItemRegistry.BURNED_MALLOW, ItemRegistry.BURNED_MALLOW_ON_STICK), UTSAdvIds.BURNED_MALLOW, has(ItemRegistry.BURNED_MALLOW), consumer)

        // Make chocolate
        AdvDatagen.create(cocoa, ItemRegistry.CHOCOLATE, UTSLangKeyIds.MAKE_CHOCOLATE_NAME, UTSLangKeyIds.MAKE_CHOCOLATE_DESC)
            .finish(InventoryChangeTrigger.TriggerInstance.hasItems(ItemRegistry.CHOCOLATE, ItemRegistry.CHOCOLATE_PIECE), UTSAdvIds.MAKE_CHOCOLATE, has(ItemRegistry.CHOCOLATE), consumer)

        // Eat a smore
        AdvDatagen.create(cookedMallowOnStick, ItemRegistry.SMORE, UTSLangKeyIds.EAT_SMORE_NAME, UTSLangKeyIds.EAT_SMORE_DESC)
            .finish(ConsumeItemTrigger.TriggerInstance.usedItem(ItemRegistry.SMORE), UTSAdvIds.EAT_SMORE, "eat_smore", consumer)

        // Tame parrot with a biscuit
        AdvDatagen.create(animalTame, ItemRegistry.BISCUIT, UTSLangKeyIds.BISCUIT_TAME_NAME, UTSLangKeyIds.BISCUIT_TAME_DESC)
            .finish(ImpossibleTrigger.TriggerInstance(), UTSAdvIds.BISCUIT_TAME, "tame_parrot_with_biscuit", consumer)

        // Hidden - Cook Shade for not being able to cook herself
        AdvDatagen.create(burnedMallow, Items.CHARCOAL, UTSLangKeyIds.SHADE_CANT_COOK_NAME, UTSLangKeyIds.SHADE_CANT_COOK_DESC, hidden = true)
            .finish(ImpossibleTrigger.TriggerInstance(), UTSAdvIds.SHADE_CANT_COOK, "shadevt_cant_cook", consumer)
    }

    private fun has(itemLike: ItemLike) = RecipeDatagen.hasItem(itemLike)

    private fun Advancement.Builder.finish(trigger: CriterionTriggerInstance, id: ResourceLocation, criterion: String, consumer: Consumer<Advancement>): Advancement =
        addCriterion(criterion, trigger).save(consumer, id.toString())
}