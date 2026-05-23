package com.bdzbasicbricks.curiosities.item;

import com.bdzbasicbricks.curiosities.TwilightCuriosities;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(TwilightCuriosities.MODID);

    //Here is where the items are registered
    public static final DeferredItem<Item> EXAMPLEITEM = ITEMS.register("example_item", () -> new Item(new Item.Properties()));




    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
