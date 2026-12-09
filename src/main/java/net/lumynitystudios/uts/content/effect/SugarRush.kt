package net.lumynitystudios.uts.content.effect

import net.justmili.mcl.v2.lib.util.common.Maths.randomBoolean
import net.justmili.mcl.v2.lib.util.common.Maths.randomInt
import net.minecraft.world.effect.MobEffect
import net.minecraft.world.effect.MobEffectCategory
import net.minecraft.world.entity.LivingEntity
import net.minecraft.world.entity.ai.attributes.*
import java.util.*

class SugarRush : MobEffect(MobEffectCategory.NEUTRAL, 0xE3E8EC) {

    override fun addAttributeModifiers(entity: LivingEntity, map: AttributeMap, amplifier: Int) {
        var speedLevel = randomInt(0, 1)
        var hasteLevel = randomInt(0, 1)

        if (speedLevel == 1 && hasteLevel == 1) {
            if (randomBoolean()) {
                speedLevel = 0
            } else {
                hasteLevel = 0
            }
        }

        this.addAttributeModifier(Attributes.MOVEMENT_SPEED, SPEED_UUID, if (speedLevel == 1) 0.4 else 0.2, AttributeModifier.Operation.MULTIPLY_TOTAL)
        this.addAttributeModifier(Attributes.ATTACK_SPEED, HASTE_UUID, if (hasteLevel == 1) 0.2 else 0.1, AttributeModifier.Operation.MULTIPLY_TOTAL)
        super.addAttributeModifiers(entity, map, amplifier)
    }

    companion object {
        private val SPEED_UUID = UUID.fromString("b7c2f6b3-8a9e-4d3f-b1a4-1a7b6c9d8e01").toString()
        private val HASTE_UUID = UUID.fromString("e91c4b6d-5f2a-4e3b-8d77-9f6b2c1a0e12").toString()
    }
}
