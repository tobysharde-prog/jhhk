package ru.orthodoxmonastery;

import net.fabricmc.api.ModInitializer;
import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class OrthodoxMonastery implements ModInitializer {
    public static final String MOD_ID = "orthodox_monastery";

    public static final Block MONASTERY_STONE = registerBlock("monastery_stone",
            new Block(Block.Settings.create().strength(2.0f, 6.0f).requiresTool()));
    public static final Block WHITEWASHED_BRICKS = registerBlock("whitewashed_bricks",
            new Block(Block.Settings.create().strength(2.0f, 6.0f).requiresTool()));
    public static final Block CARVED_STONE = registerBlock("carved_stone",
            new Block(Block.Settings.create().strength(2.0f, 6.0f).requiresTool()));
    public static final Block DARK_OAK_ICON_PANEL = registerBlock("dark_oak_icon_panel",
            new Block(Block.Settings.create().strength(1.5f, 3.0f)));

    public static final Item PRAYER_BOOK = registerItem("prayer_book", new Item(new Item.Settings().maxCount(1)));
    public static final Item HAND_CROSS = registerItem("hand_cross", new Item(new Item.Settings().maxCount(1)));
    public static final Item MONASTERY_BEADS = registerItem("monastery_beads", new Item(new Item.Settings().maxCount(1)));

    private static Block registerBlock(String name, Block block) {
        Identifier id = Identifier.of(MOD_ID, name);
        Registry.register(Registries.BLOCK, id, block);
        Registry.register(Registries.ITEM, id, new BlockItem(block, new Item.Settings()));
        return block;
    }

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(MOD_ID, name), item);
    }

    @Override
    public void onInitialize() {
        // Content is registered in the static fields above.
    }
}
