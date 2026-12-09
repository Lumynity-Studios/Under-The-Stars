package net.lumynitystudios.uts.core.datagen.providers

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput
import net.fabricmc.fabric.api.datagen.v1.provider.FabricAdvancementProvider
import net.justmili.mcl.v1.lib.util.common.IdUtil
import net.lumynitystudios.uts.UnderTheStars
import net.minecraft.advancements.Advancement
import net.minecraft.advancements.FrameType
import net.minecraft.network.chat.Component
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.level.ItemLike
import java.util.function.Consumer

class UTSAdvProvider(output: FabricDataOutput) : FabricAdvancementProvider(output) {

    override fun generateAdvancement(consumer: Consumer<Advancement>) {

        // TODO: think of appropriate parents for each advancement
        //val campfire = builder(null, Items.CAMPFIRE, UTSLangKeyIds.PLACE_CAMPFIRE_NAME, UTSLangKeyIds.PLACE_CAMPFIRE_DESC)
        //val sleepingBag = builder(null, ItemRegistry.BLUE_BAG, UTSLangKeyIds.SLEEPING_BAG_NAME, UTSLangKeyIds.SLEEPING_BAG_DESC, FrameType.GOAL)
        //val stargazing = builder(null, ItemRegistry.STARGAZING_ICON, UTSLangKeyIds.STARGAZING_NAME, UTSLangKeyIds.STARGAZING_DESC, FrameType.GOAL)
        //val gelatin = builder(null, ItemRegistry.GELATIN, UTSLangKeyIds.EAT_GELATIN_NAME, UTSLangKeyIds.EAT_GELATIN_DESC)
        //val mallow = builder(null, ItemRegistry.MALLOW, UTSLangKeyIds.CRAFT_MALLOW_NAME, UTSLangKeyIds.CRAFT_MALLOW_DESC)
        //val cookedMallowOnStick = builder(null, ItemRegistry.COOKED_MALLOW_ON_STICK, UTSLangKeyIds.COOK_MALLOW_ON_STICK_NAME, UTSLangKeyIds.COOK_MALLOW_ON_STICK_DESC)
        //val burnedMallow = builder(null, ItemRegistry.BURNED_MALLOW_ON_STICK, UTSLangKeyIds.BURNED_MALLOW_NAME, UTSLangKeyIds.BURNED_MALLOW_DESC)
        //val chocolate = builder(null, ItemRegistry.CHOCOLATE, UTSLangKeyIds.PLACE_CAMPFIRE_NAME, UTSLangKeyIds.PLACE_CAMPFIRE_DESC)
        //val smore = builder(null, ItemRegistry.SMORE, UTSLangKeyIds.PLACE_CAMPFIRE_NAME, UTSLangKeyIds.PLACE_CAMPFIRE_DESC)
        //val biscuitTame = builder(null, ItemRegistry.BISCUIT, UTSLangKeyIds.PLACE_CAMPFIRE_NAME, UTSLangKeyIds.PLACE_CAMPFIRE_DESC)
        //val shadevtHidden = builder(null, Items.CHARCOAL, UTSLangKeyIds.PLACE_CAMPFIRE_NAME, UTSLangKeyIds.PLACE_CAMPFIRE_DESC)

        // TODO: finish the advancements
    }

    private fun builder(parent: Advancement, icon: ItemLike, title: Component, desc: Component, frame: FrameType = FrameType.TASK, chat: Boolean = true, hidden: Boolean = false): Advancement.Builder =
        Advancement.Builder.advancement().parent(parent).display(icon, title, desc, null, frame, true, chat, hidden)

    private fun builder(parent: Advancement, icon: ItemLike, title: String, desc: String, frame: FrameType = FrameType.TASK, chat: Boolean = true, hidden: Boolean = false): Advancement.Builder =
        builder(parent, icon, Component.translatable(title), Component.translatable(desc), frame, chat, hidden)

    private fun vanilla(path: String): Advancement = Advancement.Builder.advancement().build(IdUtil.parse(path))

    private fun recipe(name: String): ResourceLocation = UnderTheStars.asId(name)
}