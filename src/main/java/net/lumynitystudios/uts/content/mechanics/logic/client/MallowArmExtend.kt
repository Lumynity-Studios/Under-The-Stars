package net.lumynitystudios.uts.content.mechanics.logic.client

import com.mojang.blaze3d.vertex.PoseStack
import com.mojang.math.Axis
import net.fabricmc.api.EnvType
import net.fabricmc.api.Environment
import net.justmili.mcl.v1.client.events.HumanoidPoseEvents.getItemHeldByArm
import net.justmili.mcl.v1.common.util.Maths
import net.lumynitystudios.uts.core.registries.TagRegistry
import net.minecraft.client.model.geom.ModelPart
import net.minecraft.core.BlockPos
import net.minecraft.world.entity.HumanoidArm
import net.minecraft.world.entity.LivingEntity
import net.minecraft.world.item.ItemStack

@Environment(EnvType.CLIENT)
object MallowArmExtend {
    var armRot = 0f

    fun extendArm(state: LivingEntity, model: ModelPart, arm: HumanoidArm) {
        armRot = calcArmRotation()

        if (state.getItemHeldByArm(arm).`is`(TagRegistry.MALLOWS_ON_STICK)) model.xRot = (-75 * Maths.DEG_TO_RAD).toFloat()
    }

    fun extendItem(stack: ItemStack, pose: PoseStack) {
        val itemRot = calcItemRotation(null, armRot)
        if (stack.`is`(TagRegistry.MALLOWS_ON_STICK)) {
            pose.translate(0f, 0.2f, -0.35f)
            pose.mulPose(Axis.XN.rotationDegrees(-50f))
        }
    }

    // Calculates arm rotation based on how far away the player is from the campfire while cooking their marshmallow
    fun calcArmRotation(): Float {
        return 0f
    }

    // Calculates item rotation in hand based on arm extension and distance to campfire
    fun calcItemRotation(something: Any?, armRot: Float): Float {
        return 0f
    }

    fun calcParticlePlacement(): BlockPos {
        return BlockPos(0, 0, 0)
    }
}