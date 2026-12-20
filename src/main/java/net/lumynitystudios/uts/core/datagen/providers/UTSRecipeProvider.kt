package net.lumynitystudios.uts.core.datagen.providers

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider
import net.justmili.mcl.v1.common.datagen.util.RecipeDatagen
import net.justmili.mcl.v1.common.resources.util.IdUtil
import net.lumynitystudios.uts.UnderTheStars
import net.lumynitystudios.uts.core.registries.BlockRegistry
import net.lumynitystudios.uts.core.registries.ItemRegistry
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.data.recipes.*
import net.minecraft.world.item.Items
import net.minecraft.world.level.block.BedBlock
import java.util.function.Consumer

class UTSRecipeProvider(output: FabricDataOutput) : FabricRecipeProvider(output) {

    override fun buildRecipes(consumer: Consumer<FinishedRecipe>) {
        val gen = RecipeDatagen(UnderTheStars.ID, consumer)

        for (bag in BlockRegistry.getBags()) {
            val wool = BuiltInRegistries.ITEM.get(IdUtil.parse("${(bag as BedBlock).color.getName()}_wool"))
            ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, bag)
                .define('W', wool)
                .pattern("WWW")
                .unlockedBy(RecipeDatagen.hasItem(wool), RecipeDatagen.has(wool))
                .save(consumer)
        }

        gen.shapeless(RecipeCategory.FOOD, ItemRegistry.GELATIN, "gelatin_from_kelp", Items.KELP)
        gen.shapeless(RecipeCategory.FOOD, ItemRegistry.GELATIN, "gelatin_from_dried_kelp", Items.DRIED_KELP)

        gen.shapeless(RecipeCategory.FOOD, ItemRegistry.MALLOW, "marshmallow", 6, ItemRegistry.GELATIN, Items.SUGAR, Items.HONEY_BOTTLE)
        gen.shapeless(RecipeCategory.FOOD, ItemRegistry.MALLOW_ON_STICK, "marshmallow_on_a_stick", Items.STICK, ItemRegistry.MALLOW)
        gen.shapeless(RecipeCategory.FOOD, ItemRegistry.COOKED_MALLOW_ON_STICK, "cooked_marshmallow_on_a_stick", Items.STICK, ItemRegistry.COOKED_MALLOW)
        gen.shapeless(RecipeCategory.FOOD, ItemRegistry.BURNED_MALLOW_ON_STICK, "burned_marshmallow_on_a_stick", Items.STICK, ItemRegistry.BURNED_MALLOW)

        gen.shapeless(RecipeCategory.FOOD, ItemRegistry.CHOCOLATE, "chocolate_bar", Items.COCOA_BEANS, Items.SUGAR, Items.MILK_BUCKET)
        gen.shapeless(RecipeCategory.FOOD, ItemRegistry.CHOCOLATE, "chocolate_bar_from_pieces", ItemRegistry.CHOCOLATE_PIECE, ItemRegistry.CHOCOLATE_PIECE, ItemRegistry.CHOCOLATE_PIECE, ItemRegistry.CHOCOLATE_PIECE, ItemRegistry.CHOCOLATE_PIECE, ItemRegistry.CHOCOLATE_PIECE, ItemRegistry.CHOCOLATE_PIECE, ItemRegistry.CHOCOLATE_PIECE)
        gen.shapeless(RecipeCategory.FOOD, ItemRegistry.CHOCOLATE_PIECE, null, 8, ItemRegistry.CHOCOLATE)

        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, ItemRegistry.BISCUIT, 8)
            .define('W', Items.WHEAT)
            .define('S', Items.SUGAR)
            .pattern("WSW")
            .unlockedBy(RecipeDatagen.hasItem(Items.WHEAT), RecipeDatagen.has(Items.WHEAT))
            .save(consumer)

        gen.shapeless(RecipeCategory.FOOD, ItemRegistry.SMORE, "smore", ItemRegistry.BISCUIT, ItemRegistry.CHOCOLATE_PIECE, ItemRegistry.CHOCOLATE_PIECE, ItemRegistry.COOKED_MALLOW, ItemRegistry.BISCUIT)

        gen.smelt(RecipeCategory.FOOD, ItemRegistry.MALLOW, ItemRegistry.COOKED_MALLOW, exp = 0.1f)
        gen.smoke(ItemRegistry.MALLOW, ItemRegistry.COOKED_MALLOW, exp = 0.1f)
        gen.campfire(ItemRegistry.MALLOW, ItemRegistry.COOKED_MALLOW, null, 0.1f, 250)
        gen.smelt(RecipeCategory.FOOD, ItemRegistry.COOKED_MALLOW, ItemRegistry.BURNED_MALLOW, exp = 0.04f)
        gen.smoke(ItemRegistry.COOKED_MALLOW, ItemRegistry.BURNED_MALLOW, exp = 0.04f)
        gen.campfire(ItemRegistry.COOKED_MALLOW, ItemRegistry.BURNED_MALLOW, null, 0.04f, 250)
    }
}