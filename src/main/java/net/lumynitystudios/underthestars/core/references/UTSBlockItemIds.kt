package net.lumynitystudios.underthestars.core.references

import net.justmili.mcl.v1.lib.reference.BlockItemId

object UTSBlockItemIds {
    @JvmField val SMORE = create("smore")

    private fun create(blockId: String, itemId: String = blockId) = BlockItemId.create(blockId, itemId)
}
