package net.lumynitystudios.underthestars.core.registries;

import net.justmili.mcl.v1.lib.reference.BlockItemId;
import net.justmili.mcl.v1.lib.util.common.RegistryUtil;
import net.lumynitystudios.underthestars.UnderTheStars;
import net.lumynitystudios.underthestars.content.block.SleepingBag;
import net.lumynitystudios.underthestars.content.block.Smore;
import net.lumynitystudios.underthestars.core.references.UTSBlockItemIds;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Function;

public class BlockRegistry {

    public static void init() {}

    public static final Block WHITE_BAG;
    public static final Block LIGHT_GRAY_BAG;
    public static final Block GRAY_BAG;
    public static final Block BLACK_BAG;
    public static final Block BROWN_BAG;
    public static final Block RED_BAG;
    public static final Block ORANGE_BAG;
    public static final Block YELLOW_BAG;
    public static final Block LIME_BAG;
    public static final Block GREEN_BAG;
    public static final Block CYAN_BAG;
    public static final Block LIGHT_BLUE_BAG;
    public static final Block BLUE_BAG;
    public static final Block PURPLE_BAG;
    public static final Block MAGENTA_BAG;
    public static final Block PINK_BAG;
    public static final Block SMORE;

    static {
        WHITE_BAG = register(UTSBlockItemIds.WHITE_BAG, p -> new SleepingBag(p, DyeColor.WHITE));
        LIGHT_GRAY_BAG = register(UTSBlockItemIds.LIGHT_GRAY_BAG, p -> new SleepingBag(p, DyeColor.LIGHT_GRAY));
        GRAY_BAG = register(UTSBlockItemIds.GRAY_BAG, p -> new SleepingBag(p, DyeColor.GRAY));
        BLACK_BAG = register(UTSBlockItemIds.BLACK_BAG, p -> new SleepingBag(p, DyeColor.BLACK));
        BROWN_BAG = register(UTSBlockItemIds.BROWN_BAG, p -> new SleepingBag(p, DyeColor.BROWN));
        RED_BAG = register(UTSBlockItemIds.RED_BAG, p -> new SleepingBag(p, DyeColor.RED));
        ORANGE_BAG = register(UTSBlockItemIds.ORANGE_BAG, p -> new SleepingBag(p, DyeColor.ORANGE));
        YELLOW_BAG = register(UTSBlockItemIds.YELLOW_BAG, p -> new SleepingBag(p, DyeColor.YELLOW));
        LIME_BAG = register(UTSBlockItemIds.LIME_BAG, p -> new SleepingBag(p, DyeColor.LIME));
        GREEN_BAG = register(UTSBlockItemIds.GREEN_BAG, p -> new SleepingBag(p, DyeColor.GREEN));
        CYAN_BAG = register(UTSBlockItemIds.CYAN_BAG, p -> new SleepingBag(p, DyeColor.CYAN));
        LIGHT_BLUE_BAG = register(UTSBlockItemIds.LIGHT_BLUE_BAG, p -> new SleepingBag(p, DyeColor.LIGHT_BLUE));
        BLUE_BAG = register(UTSBlockItemIds.BLUE_BAG, p -> new SleepingBag(p, DyeColor.BLUE));
        PURPLE_BAG = register(UTSBlockItemIds.PURPLE_BAG, p -> new SleepingBag(p, DyeColor.PURPLE));
        MAGENTA_BAG = register(UTSBlockItemIds.MAGENTA_BAG, p -> new SleepingBag(p, DyeColor.MAGENTA));
        PINK_BAG = register(UTSBlockItemIds.PINK_BAG, p -> new SleepingBag(p, DyeColor.PINK));
        SMORE = register(UTSBlockItemIds.SMORE, Smore::new);
    }

    private static Block register(BlockItemId id, Function<BlockBehaviour.Properties, Block> block) {
        return RegistryUtil.addBlock(id.block().location(), block);
    }
}