package net.lumynitystudios.underthestars.content.item

import net.justmili.mcl.v1.lib.util.common.PlayerUtil.grantAdvancement
import net.lumynitystudios.underthestars.core.references.UTSAdvIds
import net.minecraft.server.level.ServerPlayer
import net.minecraft.world.InteractionHand
import net.minecraft.world.InteractionResult
import net.minecraft.world.entity.LivingEntity
import net.minecraft.world.entity.animal.Parrot
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack

class Biscuit(properties: Properties) : Item(properties) {

    // TODO: fix
    override fun interactLivingEntity(stack: ItemStack, player: Player, target: LivingEntity, hand: InteractionHand): InteractionResult {
        if (target !is Parrot) InteractionResult.PASS
        if (player !is ServerPlayer) InteractionResult.PASS
        val level = player.level()

        if (target.isTame()) {
            if (target.health < target.maxHealth) {
                target.heal(2f)
                stack.shrink(1)
                return InteractionResult.SUCCESS
            }
            return InteractionResult.PASS
        }
        if (!level.isClientSide) {
            stack.shrink(1)
            if (level.random.nextInt(3) == 0) {
                target.tame(player)
                target.setOrderedToSit(false)
                target.level().broadcastEntityEvent(target, 7.toByte())
                grantAdvancement(player, UTSAdvIds.BISCUIT_TAME)
            } else {
                target.level().broadcastEntityEvent(target, 6.toByte())
            }
        }

        return InteractionResult.sidedSuccess(level.isClientSide)
    }
}

