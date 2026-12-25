package net.lumynitystudios.uts.content.mechanics.logic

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

// TODO: Finish
object MallowArmExtend {
    var armRot = 0f
    var distance = 0.0 // TODO: needs to be distance between player and campfire

    @Environment(EnvType.CLIENT)
    fun extendArm(state: LivingEntity, model: ModelPart, arm: HumanoidArm) {
        armRot = getArmRotation()
        if (state.getItemHeldByArm(arm).`is`(TagRegistry.MALLOWS_ON_STICK)) model.xRot = (armRot * Maths.DEG_TO_RAD).toFloat()
    }

    @Environment(EnvType.CLIENT)
    fun extendItem(pose: PoseStack, stack: ItemStack) {
        val itemRot = getItemRotation() // TODO: needs to get distance between player and campfire
        if (stack.`is`(TagRegistry.MALLOWS_ON_STICK)) {
            //pose.translate(0f, 0.2f, -0.35f) // TODO: Also modify position of the item to look good with the rotation. This was paired with rotation of -50f and it looked awesome
            pose.translate(0f, getItemYOffset(), getItemZOffset())
            pose.mulPose(Axis.XN.rotationDegrees(itemRot))
        }
    }

    fun setDistanceSqrBetween(campfirePos: BlockPos, playerPos: BlockPos) {
        distance = playerPos.distToCenterSqr(campfirePos.center)
    }

    // Calculates arm rotation based on how far away the player is from the campfire while cooking their marshmallow
    fun getArmRotation(): Float {
        return distance.toFloat() // temp
    }

    // Calculates item rotation in hand based on arm extension and distance to campfire
    fun getItemRotation(): Float {
        return distance.toFloat() // temp
    }

    // Calculates item offset on held Y axis so rotation alone doesn't look weird
    fun getItemYOffset(): Float {
        return distance.toFloat() // temp
    }

    // Calculates item offset on held Z axis so rotation alone doesn't look weird
    fun getItemZOffset(): Float {
        return distance.toFloat() // temp
    }

    fun getMallowPos(): BlockPos {
        return BlockPos(0, 0, 0)
    }
}