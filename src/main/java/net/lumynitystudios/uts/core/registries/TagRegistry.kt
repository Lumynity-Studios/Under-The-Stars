package net.lumynitystudios.uts.core.registries

import net.justmili.mcl.v1.common.resources.util.IdUtil
import net.justmili.mcl.v1.common.resources.util.TagUtil
import net.minecraft.tags.TagKey
import net.minecraft.world.item.Item

object TagRegistry {
    @JvmField val MALLOWS: TagKey<Item> = TagUtil.item(IdUtil.asConv("marshmallows"))
    @JvmField val MALLOWS_ON_STICK: TagKey<Item> = TagUtil.item(IdUtil.asConv("marshmallows_on_sticks"))
}