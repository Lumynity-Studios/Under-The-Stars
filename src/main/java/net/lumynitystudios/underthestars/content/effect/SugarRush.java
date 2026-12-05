package net.lumynitystudios.underthestars.content.effect;

import net.justmili.mcl.v1.lib.util.common.Maths;
import net.justmili.mcl.v2.lib.util.common.Colors;
import net.lumynitystudios.underthestars.UnderTheStars;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.*;

import java.util.Random;
import java.util.UUID;

public class SugarRush extends MobEffect {
    private static final String SPEED_UUID = UUID.fromString(UnderTheStars.asId("sugar_rush_speed").toString()).toString();
    private static final String HASTE_UUID = UUID.fromString(UnderTheStars.asId("sugar_rush_haste").toString()).toString();

    public SugarRush() {
        super(MobEffectCategory.NEUTRAL, 0xE3E8EC);
    }

    @Override
    public void addAttributeModifiers(LivingEntity entity, AttributeMap map, int amplifier) {
        int speedLevel = Maths.randomInt(0, 1);
        int hasteLevel = Maths.randomInt(0, 1);

        if (speedLevel == 1 && hasteLevel == 1) {
            if (Maths.randomBoolean()) {
                speedLevel = 0;
            } else {
                hasteLevel = 0;
            }
        }

        this.addAttributeModifier(Attributes.MOVEMENT_SPEED, SPEED_UUID, speedLevel == 1? 0.4 : 0.2, AttributeModifier.Operation.MULTIPLY_TOTAL);
        this.addAttributeModifier(Attributes.ATTACK_SPEED, HASTE_UUID, hasteLevel == 1? 0.2 : 0.1, AttributeModifier.Operation.MULTIPLY_TOTAL);
        super.addAttributeModifiers(entity, map, amplifier);
    }
}
