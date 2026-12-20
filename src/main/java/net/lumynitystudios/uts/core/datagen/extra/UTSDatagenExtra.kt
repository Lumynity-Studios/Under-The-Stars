package net.lumynitystudios.uts.core.datagen.extra

import net.justmili.mcl.v1.common.resources.util.IdUtil
import net.lumynitystudios.uts.UnderTheStars
import net.lumynitystudios.uts.content.block.SmoreBlock
import net.minecraft.core.Direction
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.data.models.BlockModelGenerators
import net.minecraft.data.models.ItemModelGenerators
import net.minecraft.data.models.blockstates.*
import net.minecraft.data.models.model.*
import net.minecraft.world.item.Item
import net.minecraft.world.level.block.*
import net.minecraft.world.level.block.state.properties.BedPart
import java.util.*

object UTSDatagenExtra {

    fun createFlatItem(itemGen: ItemModelGenerators, item: Item, texturePath: String) {
        ModelTemplates.FLAT_ITEM.create(ModelLocationUtils.getModelLocation(item), TextureMapping.layer0(UnderTheStars.asId(texturePath)), itemGen.output)
    }

    fun createBlockFlatItem(blockGen: BlockModelGenerators, item: Item, texturePath: String) {
        ModelTemplates.FLAT_ITEM.create(ModelLocationUtils.getModelLocation(item), TextureMapping.layer0(UnderTheStars.asId(texturePath)), blockGen.modelOutput)
    }

    fun createSleepingBag(blockGen: BlockModelGenerators, bag: Block) {
        val color = (bag as BedBlock).color.getName()
        val name = BuiltInRegistries.BLOCK.getKey(bag).path
        val textureSlot = TextureSlot.create("0")
        val blockPath = "block/sleeping_bag"
        val mapping = TextureMapping()
            .put(textureSlot, UnderTheStars.asId("$blockPath/$color"))
            .put(TextureSlot.PARTICLE, IdUtil.parse("block/${color}_wool"))

        val head = ModelTemplate(UnderTheStars.asOptId("$blockPath/head"), Optional.empty(), textureSlot, TextureSlot.PARTICLE)
            .create(UnderTheStars.asId("$blockPath/${name}_head"), mapping, blockGen.modelOutput)
        val foot = ModelTemplate(UnderTheStars.asOptId("$blockPath/foot"), Optional.empty(), textureSlot, TextureSlot.PARTICLE)
            .create(UnderTheStars.asId("$blockPath/${name}_foot"), mapping, blockGen.modelOutput)

        blockGen.blockStateOutput.accept(MultiVariantGenerator.multiVariant(bag).with(PropertyDispatch.properties(BedBlock.PART, HorizontalDirectionalBlock.FACING).generate { part, facing ->
            Variant.variant().with(VariantProperties.MODEL, if (part == BedPart.HEAD) head else foot).with(VariantProperties.Y_ROT, yRot(facing))
        }))
        createBlockFlatItem(blockGen, bag.asItem(), "item/sleeping_bag/$name")
    }

    fun createSmore(blockGen: BlockModelGenerators, smore: Block) {
        val states = arrayOf("smore", "smore_double", "smore_triple")
        blockGen.blockStateOutput.accept(MultiVariantGenerator.multiVariant(smore).with(PropertyDispatch.properties(SmoreBlock.SMORES, SmoreBlock.FACING).generate { amount, facing ->
            Variant.variant().with(VariantProperties.MODEL, UnderTheStars.asId("block/${states[amount - 1]}")).with(VariantProperties.Y_ROT, yRot(facing))
        }))
    }

    private fun yRot(facing: Direction): VariantProperties.Rotation = when (facing) {
        Direction.EAST -> VariantProperties.Rotation.R90
        Direction.SOUTH -> VariantProperties.Rotation.R180
        Direction.WEST -> VariantProperties.Rotation.R270
        else -> VariantProperties.Rotation.R0
    }
}