package net.lumynitystudios.uts.core.datagen.providers

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider
import net.lumynitystudios.uts.core.references.client.UTSLangKeyIds
import net.lumynitystudios.uts.core.registries.*
import net.minecraft.world.level.block.BedBlock

class UTSLangProvider(output: FabricDataOutput) : FabricLanguageProvider(output) {

    override fun generateTranslations(builder: TranslationBuilder) {
        builder.add(TabRegistry.CREATIVE_TAB, "Under The Stars")
        builder.add(ItemRegistry.GELATIN, "Gelatin")
        builder.add(ItemRegistry.MALLOW, "Marshmallow")
        builder.add(ItemRegistry.COOKED_MALLOW, "Cooked Marshmallow")
        builder.add(ItemRegistry.BURNED_MALLOW, "Burned Marshmallow")
        builder.add(ItemRegistry.MALLOW_ON_STICK, "Marshmallow on a Stick")
        builder.add(ItemRegistry.COOKED_MALLOW_ON_STICK, "Cooked Marshmallow on a Stick")
        builder.add(ItemRegistry.BURNED_MALLOW_ON_STICK, "Burned Marshmallow on a Stick")
        builder.add(ItemRegistry.CHOCOLATE, "Chocolate Bar")
        builder.add(ItemRegistry.CHOCOLATE_PIECE, "Chocolate Piece")
        builder.add(ItemRegistry.BISCUIT, "Biscuit")
        builder.add(BlockRegistry.SMORE, "Smore")
        for (bag in BlockRegistry.getBags()) {
            val color = (bag as BedBlock).color.getName().split('_').joinToString(" ") { it.replaceFirstChar(Char::uppercase) }
            builder.add(bag, "$color Sleeping Bag")
        }
        builder.add(EffectRegistry.SUGAR_RUSH, "Sugar Rush")
        builder.add(UTSLangKeyIds.PLACE_CAMPFIRE_NAME, "Gather 'Round The Fire")
        builder.add(UTSLangKeyIds.PLACE_CAMPFIRE_DESC, "Place down a Campfire")
        builder.add(UTSLangKeyIds.SLEEPING_BAG_NAME, "Under The Stars")
        builder.add(UTSLangKeyIds.SLEEPING_BAG_DESC, "Sleep in a Sleeping Bag under the night sky")
        builder.add(UTSLangKeyIds.STARGAZING_NAME, "Stargazing")
        builder.add(UTSLangKeyIds.STARGAZING_DESC, "Look up and see the stars on the night sky")
        builder.add(UTSLangKeyIds.GET_KELP_NAME, "Send Kelp")
        builder.add(UTSLangKeyIds.GET_KELP_DESC, "Obtain Kelp")
        builder.add(UTSLangKeyIds.GET_COCOA_NAME, "Bean There, Done That")
        builder.add(UTSLangKeyIds.GET_COCOA_DESC, "Obtain Cocoa Beans")
        builder.add(UTSLangKeyIds.MAKE_COOKIES_NAME, "C is for Cookies")
        builder.add(UTSLangKeyIds.MAKE_COOKIES_DESC, "Make some Cookies")
        builder.add(UTSLangKeyIds.EAT_GELATIN_NAME, "Jelly much?")
        builder.add(UTSLangKeyIds.EAT_GELATIN_DESC, "Eat some Gelatin.. why tho?")
        builder.add(UTSLangKeyIds.MAKE_MALLOW_NAME, "Squishy!")
        builder.add(UTSLangKeyIds.MAKE_MALLOW_DESC, "Craft some Marshmallows")
        builder.add(UTSLangKeyIds.COOK_MALLOW_ON_STICK_NAME, "Camp Cooking")
        builder.add(UTSLangKeyIds.COOK_MALLOW_ON_STICK_DESC, "Cook a Marshmallow on a Stick")
        builder.add(UTSLangKeyIds.BURNED_MALLOW_NAME, "Overcooked")
        builder.add(UTSLangKeyIds.BURNED_MALLOW_DESC, "Cook a Marshmallow until it's burned")
        builder.add(UTSLangKeyIds.MAKE_CHOCOLATE_NAME, "Pure Imagination")
        builder.add(UTSLangKeyIds.MAKE_CHOCOLATE_DESC, "Make a Chocolate Bar")
        builder.add(UTSLangKeyIds.EAT_SMORE_NAME, "Scout's Favorite")
        builder.add(UTSLangKeyIds.EAT_SMORE_DESC, "Craft and eat a Smore")
        builder.add(UTSLangKeyIds.BISCUIT_TAME_NAME, "Polly Wants a Cracker!")
        builder.add(UTSLangKeyIds.BISCUIT_TAME_DESC, "Tame a Parrot with Biscuits")
        builder.add(UTSLangKeyIds.SHADE_CANT_COOK_NAME, "Can't Cook For Shit")
        builder.add(UTSLangKeyIds.SHADE_CANT_COOK_DESC, "You did it again Shade, you did it again.")
        builder.add(UTSLangKeyIds.BED_SUGAR_RUSH, "You may not rest now; you are too energetic to sleep")
    }
}