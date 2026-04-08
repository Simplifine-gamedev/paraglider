package com.orca.paraglider;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {
    public static final Item PARAGLIDER = register("paraglider",
            new ParagliderItem(new Item.Settings().maxCount(1).maxDamage(240)));

    private static Item register(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(ParagliderMod.MOD_ID, name), item);
    }

    public static void register() {
        ParagliderMod.LOGGER.info("Registering items for " + ParagliderMod.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(entries -> {
            entries.add(PARAGLIDER);
        });
    }
}
