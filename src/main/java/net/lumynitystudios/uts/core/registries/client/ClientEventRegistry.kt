package net.lumynitystudios.uts.core.registries.client

import net.fabricmc.api.EnvType
import net.fabricmc.api.Environment
import net.fabricmc.fabric.api.client.model.loading.v1.ModelLoadingPlugin
import net.justmili.mcl.v1.client.events.HumanoidPoseEvents
import net.justmili.mcl.v1.client.events.ItemRenderEvents
import net.lumynitystudios.uts.content.mechanics.logic.client.ItemModelSwap
import net.lumynitystudios.uts.content.mechanics.logic.client.MallowArmExtend
import net.lumynitystudios.uts.core.references.client.UTSModelIds

@Environment(EnvType.CLIENT)
object ClientEventRegistry {

    @JvmStatic
    fun init() {
        ModelLoadingPlugin.register { context: ModelLoadingPlugin.Context ->
            context.addModels(UTSModelIds.HAND_MALLOW)
            context.addModels(UTSModelIds.HAND_COOKED_MALLOW)
            context.addModels(UTSModelIds.HAND_BURNED_MALLOW)
            context.addModels(UTSModelIds.HAND_MALLOW_ON_STICK)
            context.addModels(UTSModelIds.HAND_COOKED_MALLOW_ON_STICK)
            context.addModels(UTSModelIds.HAND_BURNED_MALLOW_ON_STICK)
        }
        ItemRenderEvents.MODIFY_MODEL.register { stack, original, _, context -> ItemModelSwap.checkAndSwap(stack, original, context) }

        HumanoidPoseEvents.POSE_ARM.register { _, state, armModel, arm -> MallowArmExtend.extendArm(state, armModel, arm) }
        HumanoidPoseEvents.POSE_HELD_ITEM.register { pose, _, stack, _ -> MallowArmExtend.extendItem(stack, pose) }
    }
}
