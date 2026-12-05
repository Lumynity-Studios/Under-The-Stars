package net.lumynitystudios.underthestars.core.registries;

import net.justmili.mcl.v1.lib.reference.BlockItemId;
import net.justmili.mcl.v1.lib.util.common.RegistryUtil;
import net.lumynitystudios.underthestars.content.item.*;
import net.lumynitystudios.underthestars.core.references.UTSBlockItemIds;
import net.lumynitystudios.underthestars.core.references.UTSItemIds;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BedItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

import java.util.function.Function;

public class ItemRegistry {

    public static void init() {}

    public static final Item SMORE;
    public static final Item GELATIN;
    public static final Item MARSHMALLOW;
    public static final Item COOKED_MARSHMALLOW;
    public static final Item BURNED_MARSHMALLOW;
    public static final Item MARSHMALLOW_ON_STICK;
    public static final Item COOKED_MARSHMALLOW_ON_STICK;
    public static final Item BURNED_MARSHMALLOW_ON_STICK;
    public static final Item CHOCOLATE;
    public static final Item CHOCOLATE_OPEN;
    public static final Item CHOCOLATE_WRAPPED;
    public static final Item CHOCOLATE_PIECE;
    public static final Item BISCUIT;
    public static final Item STARGAZING_ICON;

    static {
        // Block items
        registerBag(UTSBlockItemIds.WHITE_BAG, BlockRegistry.WHITE_BAG);
        registerBag(UTSBlockItemIds.LIGHT_GRAY_BAG, BlockRegistry.LIGHT_GRAY_BAG);
        registerBag(UTSBlockItemIds.GRAY_BAG, BlockRegistry.GRAY_BAG);
        registerBag(UTSBlockItemIds.BLACK_BAG, BlockRegistry.BLACK_BAG);
        registerBag(UTSBlockItemIds.BROWN_BAG, BlockRegistry.BROWN_BAG);
        registerBag(UTSBlockItemIds.RED_BAG, BlockRegistry.RED_BAG);
        registerBag(UTSBlockItemIds.ORANGE_BAG, BlockRegistry.ORANGE_BAG);
        registerBag(UTSBlockItemIds.YELLOW_BAG, BlockRegistry.YELLOW_BAG);
        registerBag(UTSBlockItemIds.LIME_BAG, BlockRegistry.LIME_BAG);
        registerBag(UTSBlockItemIds.GREEN_BAG, BlockRegistry.GREEN_BAG);
        registerBag(UTSBlockItemIds.CYAN_BAG, BlockRegistry.CYAN_BAG);
        registerBag(UTSBlockItemIds.LIGHT_BLUE_BAG, BlockRegistry.LIGHT_BLUE_BAG);
        registerBag(UTSBlockItemIds.BLUE_BAG, BlockRegistry.BLUE_BAG);
        registerBag(UTSBlockItemIds.PURPLE_BAG, BlockRegistry.PURPLE_BAG);
        registerBag(UTSBlockItemIds.MAGENTA_BAG, BlockRegistry.MAGENTA_BAG);
        registerBag(UTSBlockItemIds.PINK_BAG, BlockRegistry.PINK_BAG);
        SMORE = registerItem(UTSBlockItemIds.SMORE.item(), p -> new SmoreBlockItem(BlockRegistry.SMORE));

        // Items
        GELATIN = registerItem(UTSItemIds.GELATIN, p -> new KelpGelatin());
        MARSHMALLOW = registerItem(UTSItemIds.MARSHMALLOW, p -> new Marshmallow());
        COOKED_MARSHMALLOW = registerItem(UTSItemIds.COOKED_MARSHMALLOW, p -> new CookedMarshmallow());
        BURNED_MARSHMALLOW = registerItem(UTSItemIds.BURNED_MARSHMALLOW, p -> new BurnedMarshmallow());
        MARSHMALLOW_ON_STICK = registerItem(UTSItemIds.MARSHMALLOW_ON_STICK, p -> new MarshmallowOnAStick());
        COOKED_MARSHMALLOW_ON_STICK = registerItem(UTSItemIds.COOKED_MARSHMALLOW_ON_STICK, p -> new CookedMarshmallowOnAStick());
        BURNED_MARSHMALLOW_ON_STICK = registerItem(UTSItemIds.BURNED_MARSHMALLOW_ON_STICK, p -> new BurnedMarshmallowOnAStick());
        CHOCOLATE_WRAPPED = registerItem(UTSItemIds.CHOCOLATE_WRAPPED, p -> new WrappedChocolateBar());
        CHOCOLATE = registerItem(UTSItemIds.CHOCOLATE, p -> new ChocolateBar());
        CHOCOLATE_PIECE = registerItem(UTSItemIds.CHOCOLATE_PIECE, p -> new ChocolatePiece());
        BISCUIT = registerItem(UTSItemIds.BISCUIT, p -> new Biscuit());

        // Other
        STARGAZING_ICON = registerItem(UTSItemIds.STARGAZING_ICON, p -> new Item(p.stacksTo(1)));
    }

    private static Item registerItem(ResourceKey<Item> id, Function<Item.Properties, Item> item) {
        return RegistryUtil.addItem(id.location(), item);
    }

    private static void registerBag(BlockItemId id, Block block) {
        registerItem(id.item(), p -> new BedItem(block, p));
    }
}