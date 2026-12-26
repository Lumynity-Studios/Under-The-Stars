package net.lumynitystudios.uts.content.mechanics.logic

import com.mojang.blaze3d.vertex.PoseStack
import com.mojang.math.Axis
import net.fabricmc.api.EnvType
import net.fabricmc.api.Environment
import net.justmili.mcl.v1.client.events.HumanoidPoseEvents.getItemHeldByArm
import net.justmili.mcl.v1.client.util.GameUtil
import net.justmili.mcl.v1.common.util.Maths
import net.lumynitystudios.uts.core.registries.TagRegistry
import net.minecraft.client.model.geom.ModelPart
import net.minecraft.core.BlockPos
import net.minecraft.world.entity.HumanoidArm
import net.minecraft.world.entity.LivingEntity
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.ItemStack
import net.minecraft.world.phys.Vec3
import kotlin.math.atan2

// TODO: Finish
object MallowArmExtend {
    const val REACH = 2.5
    private const val USE_ON_TICK = 3
    private const val ITEM_ROT_RATIO = 2f / 3f
    private var lastCookTick = -1L
    private var target = Vec3.ZERO
    private var shoulder = Vec3.ZERO
    var armRot = 0f
    var itemRot = 0f
    var distance = 0.0

    @Environment(EnvType.CLIENT)
    fun extendArm(state: LivingEntity, model: ModelPart, arm: HumanoidArm) {
        if (updatePose() && state.getItemHeldByArm(arm).`is`(TagRegistry.MALLOWS_ON_STICK)) model.xRot = Maths.toRadians(armRot)
    }

    @Environment(EnvType.CLIENT)
    fun extendItem(pose: PoseStack, stack: ItemStack) {
        if (updatePose() && stack.`is`(TagRegistry.MALLOWS_ON_STICK)) {
            val extension = armRot / -75f
            pose.translate(0f, 0.2f * extension, -0.35f * extension)
            pose.mulPose(Axis.XN.rotationDegrees(itemRot))
        }
    }

    @Environment(EnvType.CLIENT)
    private fun updatePose(): Boolean {
        val player = GameUtil.player ?: return false
        val level = GameUtil.level ?: return false
        if (level.gameTime - lastCookTick > USE_ON_TICK) return false

        shoulder = getShoulder(player, GameUtil.partialTicks)
        val toTarget = target.subtract(shoulder)

        distance = toTarget.length()
        armRot = Maths.toDegrees(atan2(-toTarget.horizontalDistance(), -toTarget.y)).coerceIn(-180.0, -30.0).toFloat()
        itemRot = armRot * ITEM_ROT_RATIO

        return true
    }

    @Environment(EnvType.CLIENT)
    fun getMallowPos(): Vec3 {
        return shoulder.add(target.subtract(shoulder).normalize().scale(REACH))
    }

    fun setTarget(player: Player, campfirePos: BlockPos) {
        target = campfirePos.center
        lastCookTick = player.level().gameTime
    }

    fun isInReach(player: Player, campfirePos: BlockPos): Boolean = getShoulder(player).distanceToSqr(campfirePos.center) <= REACH * REACH

    private fun getShoulder(player: Player, partialTick: Float = 1f): Vec3 = player.getPosition(partialTick).add(0.0, player.eyeHeight - 0.25, 0.0)
}