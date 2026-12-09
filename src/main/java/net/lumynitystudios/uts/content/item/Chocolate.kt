package net.lumynitystudios.uts.content.item

import net.justmili.mcl.v1.lib.util.common.EntityUtil
import net.justmili.mcl.v1.lib.util.common.ItemUtil
import net.minecraft.world.InteractionHand
import net.minecraft.world.InteractionResult
import net.minecraft.world.effect.MobEffects
import net.minecraft.world.entity.LivingEntity
import net.minecraft.world.entity.animal.Wolf
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack

class Chocolate(properties: Properties, private val useDuration: Int) : Item(properties) {

    override fun interactLivingEntity(stack: ItemStack, player: Player, target: LivingEntity, hand: InteractionHand): InteractionResult {
        if (target !is Wolf) return InteractionResult.PASS
        val isClientSide = player.level().isClientSide

        if (!isClientSide) {
            EntityUtil.applyEffect(target, MobEffects.POISON, 150, 0)
            ItemUtil.useHeld(player, hand)
        }

        return InteractionResult.sidedSuccess(isClientSide)
    }

    override fun getUseDuration(stack: ItemStack): Int {
        return useDuration
    }
}
