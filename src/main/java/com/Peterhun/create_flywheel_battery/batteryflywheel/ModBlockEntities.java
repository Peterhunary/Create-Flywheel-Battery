package com.Peterhun.create_flywheel_battery.batteryflywheel;

import com.Peterhun.create_flywheel_battery.block.ModBlocks;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.tterrag.registrate.util.entry.BlockEntityEntry;

import static com.Peterhun.create_flywheel_battery.Create_flywheel_battery.MODID;

public class ModBlockEntities {
   public static final CreateRegistrate REGISTRATE = CreateRegistrate.create(MODID);

    public static final BlockEntityEntry<BatteryFlywheelBlockEntity> BATTERY_FLYWHEEL = REGISTRATE
            .blockEntity("flywheel_battery", BatteryFlywheelBlockEntity::new)
            .visual(()-> BatteryFlywheelVisual::new, false)
            .validBlocks(ModBlocks.BATTERY_FLYWHEEL)
            .renderer(() -> BatteryFlywheelRenderer::new)
            .register();
}
