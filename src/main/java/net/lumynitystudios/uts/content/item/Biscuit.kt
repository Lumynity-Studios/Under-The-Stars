package net.lumynitystudios.uts.content.item

import net.justmili.mcl.v1.lib.util.common.EntityUtil.useHeld
import net.justmili.mcl.v1.lib.util.common.PlayerUtil.grantAdvancement
import net.lumynitystudios.uts.core.references.UTSAdvIds
import net.minecraft.server.level.ServerPlayer
import net.minecraft.world.InteractionHand
import net.minecraft.world.InteractionResult
import net.minecraft.world.entity.LivingEntity
import net.minecraft.world.entity.animal.Parrot
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack

class Biscuit(properties: Properties) : Item(properties) {

    override fun interactLivingEntity(stack: ItemStack, player: Player, target: LivingEntity, hand: InteractionHand): InteractionResult {
        if (target !is Parrot) return InteractionResult.PASS
        val level = player.level()

        if (target.isTame && target.health >= target.maxHealth) return InteractionResult.PASS
        if (level.isClientSide || player !is ServerPlayer) return InteractionResult.sidedSuccess(level.isClientSide)

        useHeld(player, hand)
        if (target.isTame) {
            target.heal(2f)
        } else if (level.random.nextInt(3) == 0) {
            target.tame(player)
            target.isOrderedToSit = false
            level.broadcastEntityEvent(target, 7.toByte())
            grantAdvancement(player, UTSAdvIds.BISCUIT_TAME)
        } else {
            level.broadcastEntityEvent(target, 6.toByte())
        }
        return InteractionResult.sidedSuccess(false)
    }
}