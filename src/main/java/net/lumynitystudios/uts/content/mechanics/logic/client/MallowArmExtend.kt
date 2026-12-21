package net.lumynitystudios.uts.content.mechanics.logic.client

import com.mojang.blaze3d.vertex.PoseStack
import com.mojang.math.Axis
import net.fabricmc.api.EnvType
import net.fabricmc.api.Environment
import net.justmili.mcl.v1.client.events.HumanoidPoseEvents.getItemHeldByArm
import net.justmili.mcl.v1.common.util.Maths
import net.lumynitystudios.uts.core.registries.TagRegistry
import net.minecraft.client.model.geom.ModelPart
import net.minecraft.world.entity.HumanoidArm
import net.minecraft.world.entity.LivingEntity
import net.minecraft.world.item.ItemStack

// TODO: Finish
@Environment(EnvType.CLIENT)
object MallowArmExtend {
    var armRot = 0f
    var distance = 0.0 // TODO: needs to be distance between player and campfire

    fun extendArm(state: LivingEntity, model: ModelPart, arm: HumanoidArm) {
        armRot = calcArmRotation()
        if (state.getItemHeldByArm(arm).`is`(TagRegistry.MALLOWS_ON_STICK)) model.xRot = (armRot * Maths.DEG_TO_RAD).toFloat()
    }

    fun extendItem(stack: ItemStack, pose: PoseStack) {
        val itemRot = calcItemRotation() // TODO: needs to get distance between player and campfire
        if (stack.`is`(TagRegistry.MALLOWS_ON_STICK)) {
            pose.translate(0f, 0.2f, -0.35f) // TODO: Also modify position of the item to look good with the rotation. This was paired with rotation of -50f and it looked awesome
            pose.mulPose(Axis.XN.rotationDegrees(itemRot))
        }
    }

    // Calculates arm rotation based on how far away the player is from the campfire while cooking their marshmallow
    fun calcArmRotation(): Float {
        return distance.toFloat() // temp
    }

    // Calculates item rotation in hand based on arm extension and distance to campfire
    fun calcItemRotation(): Float {
        return distance.toFloat() // temp
    }
}