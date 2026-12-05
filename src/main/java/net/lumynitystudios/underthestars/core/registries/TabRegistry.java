package net.lumynitystudios.underthestars.core.registries;

import net.justmili.mcl.v1.lib.util.common.RegistryUtil;
import net.lumynitystudios.underthestars.UnderTheStars;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.*;

import java.util.function.Supplier;

public class TabRegistry {

    public static void init() {}

    public static final ResourceKey<CreativeModeTab> CREATIVE_TAB;

    static {
        CREATIVE_TAB = register("content", () -> new ItemStack(Items.STICK), (params, output) -> {
            output.accept(BlockRegistry.WHITE_BAG);
            output.accept(BlockRegistry.LIGHT_GRAY_BAG);
            output.accept(BlockRegistry.GRAY_BAG);
            output.accept(BlockRegistry.BLACK_BAG);
            output.accept(BlockRegistry.BROWN_BAG);
            output.accept(BlockRegistry.RED_BAG);
            output.accept(BlockRegistry.ORANGE_BAG);
            output.accept(BlockRegistry.YELLOW_BAG);
            output.accept(BlockRegistry.LIME_BAG);
            output.accept(BlockRegistry.GREEN_BAG);
            output.accept(BlockRegistry.CYAN_BAG);
            output.accept(BlockRegistry.LIGHT_BLUE_BAG);
            output.accept(BlockRegistry.BLUE_BAG);
            output.accept(BlockRegistry.PURPLE_BAG);
            output.accept(BlockRegistry.MAGENTA_BAG);
            output.accept(BlockRegistry.PINK_BAG);
            output.accept(BlockRegistry.SMORE);
        });
    }

    public static ResourceKey<CreativeModeTab> register(String name, Supplier<ItemStack> icon, CreativeModeTab.DisplayItemsGenerator itemDisplay) {
        return RegistryUtil.addCreativeTab(UnderTheStars.asId(name), icon, itemDisplay);
    }
}