package net.lumynitystudios.uts.core.references

import net.lumynitystudios.uts.UnderTheStars
import net.minecraft.core.registries.Registries
import net.minecraft.resources.ResourceKey
import net.minecraft.world.level.levelgen.structure.Structure
import net.minecraft.world.level.levelgen.structure.StructureSet
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorList

object UTSStructureIds {
    @JvmField val CAMPSITE_LIT = createStructure("campsite_lit")
    @JvmField val CAMPSITE_LIT_PROCESSORS = createProcessors("campsite_lit")
    @JvmField val CAMPSITE_LIT_SET = createSet("campsite_lit")
    @JvmField val CAMPSITE_LIT_POOL = createPool("campsite_lit")
    @JvmField val ABANDONED_CAMPSITE = createStructure("abandoned_campsite")
    @JvmField val ABANDONED_CAMPSITE_PROCESSORS = createProcessors("abandoned_campsite")
    @JvmField val ABANDONED_CAMPSITE_SET = createSet("abandoned_campsite")
    @JvmField val ABANDONED_CAMPSITE_POOL = createPool("abandoned_campsite")

    private fun createStructure(path: String): ResourceKey<Structure> = ResourceKey.create(Registries.STRUCTURE, UnderTheStars.asId(path))
    private fun createProcessors(path: String): ResourceKey<StructureProcessorList> = ResourceKey.create(Registries.PROCESSOR_LIST, UnderTheStars.asId(path))
    private fun createSet(path: String): ResourceKey<StructureSet> = ResourceKey.create(Registries.STRUCTURE_SET, UnderTheStars.asId(path))
    private fun createPool(path: String): ResourceKey<StructureTemplatePool> = ResourceKey.create(Registries.TEMPLATE_POOL, UnderTheStars.asId(path))
}