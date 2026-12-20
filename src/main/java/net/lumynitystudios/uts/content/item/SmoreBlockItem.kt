package net.lumynitystudios.uts.content.item

import net.justmili.mcl.v1.common.world.util.EntityUtil
import net.lumynitystudios.uts.core.registries.BlockRegistry
import net.lumynitystudios.uts.core.registries.EffectRegistry
import net.minecraft.advancements.CriteriaTriggers
import net.minecraft.server.level.ServerPlayer
import net.minecraft.stats.Stats
import net.minecraft.world.entity.LivingEntity
import net.minecraft.world.item.BlockItem
import net.minecraft.world.item.ItemStack
import net.minecraft.world.level.Level

class SmoreBlockItem(properties: Properties) : BlockItem(BlockRegistry.SMORE, properties) {

    override fun finishUsingItem(stack: ItemStack, level: Level, entity: LivingEntity): ItemStack {
        val original = super.finishUsingItem(stack, level, entity)
        if (entity is ServerPlayer) {
            CriteriaTriggers.CONSUME_ITEM.trigger(entity, stack)
            entity.awardStat(Stats.ITEM_USED.get(this))
        }

        if (level.isClientSide) return original
        if (!entity.hasEffect(EffectRegistry.SUGAR_RUSH)) EntityUtil.applyEffect(entity, EffectRegistry.SUGAR_RUSH, 6000, 0)

        return original
    }
}