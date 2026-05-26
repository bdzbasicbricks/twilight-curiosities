package com.bdzbasicbricks.curiosities.item;

import com.bdzbasicbricks.curiosities.TwilightCuriosities;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(TwilightCuriosities.MODID);

    //Here is where the items are registered
    public static final DeferredItem<Item> LEAD_INGOT = ITEMS.register("lead_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> PHYTO_INGOT = ITEMS.register("phyto_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> GEO_INGOT = ITEMS.register("geo_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RAW_LEAD = ITEMS.register("raw_lead", () -> new Item(new Item.Properties()));




    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
