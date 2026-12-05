package net.lumynitystudios.underthestars.content.item

import net.justmili.mcl.v1.lib.util.common.EntityUtil.applyEffect
import net.justmili.mcl.v1.lib.util.common.EntityUtil.useHeld
import net.minecraft.world.InteractionHand
import net.minecraft.world.InteractionResult
import net.minecraft.world.effect.MobEffects
import net.minecraft.world.entity.LivingEntity
import net.minecraft.world.entity.animal.Wolf
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack

// "inWrapping = true" = can't interact with entities nor eat the damn thing (also for no eat needs "useDuration = 0")
class Chocolate(properties: Properties, private val useDuration: Int, private val inWrapping: Boolean) : Item(properties) {

    override fun interactLivingEntity(stack: ItemStack, player: Player, target: LivingEntity, hand: InteractionHand): InteractionResult {
        if (inWrapping) return InteractionResult.PASS
        if (target !is Wolf) return InteractionResult.PASS
        val isClientSide = player.level().isClientSide

        if (!isClientSide) {
            applyEffect(target, MobEffects.POISON, 150, 0)
            useHeld(player, hand)
        }

        return InteractionResult.sidedSuccess(isClientSide)
    }

    // TODO: add unwrapping anim for inWrapping

    override fun getUseDuration(stack: ItemStack): Int {
        return useDuration
    }
}
