package com.example.fabrictutorial.block;

import com.example.fabrictutorial.FabricTutorial;
import com.example.fabrictutorial.item.ModItems;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.MapColor;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModBlocks {
    public static final Block TUTORIAL_BLOCK = registerBlock("tutorial_block",
        new Block(Block.Settings.create().strength(3.0f, 6.0f).mapColor(MapColor.PALE_YELLOW).requiresTool()));

    public static final Block TUTORIAL_ORE = registerBlock("tutorial_ore",
        new Block(Block.Settings.create().strength(4.0f, 8.0f).mapColor(MapColor.GOLD).requiresTool()));

    private static Block registerBlock(String name, Block block) {
        return Registry.register(Registries.BLOCK, Identifier.of(FabricTutorial.MOD_ID, name), block);
    }

    private static Item registerBlockItem(String name, Block block) {
        return Registry.register(Registries.ITEM, Identifier.of(FabricTutorial.MOD_ID, name),
            new BlockItem(block, new Item.Settings()));
    }

    public static void registerModBlocks() {
        FabricTutorial.LOGGER.info("Registrando blocos do mod para " + FabricTutorial.MOD_ID);

        registerBlockItem("tutorial_block", TUTORIAL_BLOCK);
        registerBlockItem("tutorial_ore", TUTORIAL_ORE);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(entries -> {
            entries.add(TUTORIAL_BLOCK);
            entries.add(TUTORIAL_ORE);
        });
    }
}