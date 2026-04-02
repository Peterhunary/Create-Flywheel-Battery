package com.Peterhun.create_flywheel_battery;


import com.Peterhun.create_flywheel_battery.block.ModBlocks;
import com.Peterhun.create_flywheel_battery.item.ModItems;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;


@Mod(Create_flywheel_battery.MODID)
public class Create_flywheel_battery {

    public static final String MODID = "create_flywheel_battery";

    public Create_flywheel_battery(IEventBus modEventBus){
        modEventBus.addListener(this::commonSetup);
        modEventBus.addListener(this::addCreative);
        ModItems.register(modEventBus);


    }
    private void commonSetup(final FMLCommonSetupEvent event){

    }

    private void addCreative(BuildCreativeModeTabContentsEvent event){
        if(event.getTabKey()== CreativeModeTabs.FUNCTIONAL_BLOCKS){
            event.accept(ModBlocks.BATTERY_FLYWHEEL);
        }
    }



}
