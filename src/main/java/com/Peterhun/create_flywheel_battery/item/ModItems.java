package com.Peterhun.create_flywheel_battery.item;

import com.Peterhun.create_flywheel_battery.Create_flywheel_battery;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Create_flywheel_battery.MODID);

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }


}
