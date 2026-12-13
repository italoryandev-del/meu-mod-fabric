package com.example.fabrictutorial.item;

import com.example.fabrictutorial.FabricTutorial;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {
    public static final Item TUTORIAL_ITEM = registerItem("tutorial_item",
        new CustomItem(new Item.Settings().maxCount(64)));

    public static final Item TUTORIAL_INGOT = registerItem("tutorial_ingot",
        new Item(new Item.Settings().maxCount(64)));

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(FabricTutorial.MOD_ID, name), item);
    }

    public static void registerModItems() {
        FabricTutorial.LOGGER.info("Registrando itens do mod para " + FabricTutorial.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {
            entries.add(TUTORIAL_ITEM);
            entries.add(TUTORIAL_INGOT);
        });
    }
}