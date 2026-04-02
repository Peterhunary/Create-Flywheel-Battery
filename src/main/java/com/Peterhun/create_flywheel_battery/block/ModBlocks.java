package com.Peterhun.create_flywheel_battery.block;

import com.Peterhun.create_flywheel_battery.batteryflywheel.BatteryFlywheelBlock;
import com.simibubi.create.foundation.data.BlockStateGen;
import com.simibubi.create.foundation.data.SharedProperties;
import com.tterrag.registrate.util.entry.BlockEntry;
import net.minecraft.world.level.material.MapColor;

import static com.Peterhun.create_flywheel_battery.batteryflywheel.ModBlockEntities.REGISTRATE;
import static com.simibubi.create.foundation.data.ModelGen.customItemModel;
import static com.simibubi.create.foundation.data.TagGen.axeOrPickaxe;

public class ModBlocks {

    public static final BlockEntry<BatteryFlywheelBlock> BATTERY_FLYWHEEL = REGISTRATE.block("flywheel_battery", BatteryFlywheelBlock::new)
            .initialProperties(SharedProperties::softMetal)
            .properties(p -> p.noOcclusion()
                    .mapColor(MapColor.TERRACOTTA_YELLOW))
            .transform(axeOrPickaxe())
            .blockstate(BlockStateGen.axisBlockProvider(true))
            .item()
            .transform(customItemModel())
            .register();
}
