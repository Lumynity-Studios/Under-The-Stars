package net.lumynitystudios.underthestars.content.item;

import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import org.jetbrains.annotations.Nullable;

public class MallowOnAStick extends Item {
    private final Item eatResult;
    private final Item nextCookStage;
    private final int cookTime;

    public MallowOnAStick(Properties properties, Item eatResult, @Nullable Item nextCookStage, int nextStageCookTime) {
        super(properties.stacksTo(1));
        this.eatResult = eatResult;
        this.nextCookStage = nextCookStage;
        this.cookTime = nextStageCookTime;
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        var level = context.getLevel();
        var pos = context.getClickedPos();
        var block = level.getBlockState(pos);
        if (!block.is(BlockTags.CAMPFIRES)) return InteractionResult.PASS;



        return InteractionResult.PASS;
    }
}
