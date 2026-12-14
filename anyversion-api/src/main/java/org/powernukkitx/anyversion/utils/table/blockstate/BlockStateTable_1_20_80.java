package org.powernukkitx.anyversion.utils.table.blockstate;

import org.powernukkitx.anyversion.utils.ProtocolVersion;
import org.powernukkitx.anyversion.utils.transformer.blocks._1_20_80.CoralFanTransformer;
import org.powernukkitx.anyversion.utils.transformer.blocks._1_20_80.DeadCoralFanTransformer;
import org.powernukkitx.anyversion.utils.transformer.blocks._1_20_80.SaplingTransformer;
import org.powernukkitx.anyversion.utils.transformer.blocks._1_20_80.RedFlowerTransformer;

import static org.powernukkitx.anyversion.utils.definition.BlockStateDefinition.of;

public class BlockStateTable_1_20_80 extends BlockStateTable {

    public BlockStateTable_1_20_80() {
        super(ProtocolVersion.MINECRAFT_PE_1_20_80,
                of("minecraft:acacia_sapling", new SaplingTransformer()),
                of("minecraft:birch_sapling", new SaplingTransformer()),
                of("minecraft:dark_oak_sapling", new SaplingTransformer()),
                of("minecraft:jungle_sapling", new SaplingTransformer()),
                of("minecraft:oak_sapling", new SaplingTransformer()),
                of("minecraft:spruce_sapling", new SaplingTransformer()),
                of("minecraft:allium", new RedFlowerTransformer()),
                of("minecraft:cornflower", new RedFlowerTransformer()),
                of("minecraft:azure_bluet", new RedFlowerTransformer()),
                of("minecraft:lily_of_the_valley", new RedFlowerTransformer()),
                of("minecraft:blue_orchid", new RedFlowerTransformer()),
                of("minecraft:oxeye_daisy", new RedFlowerTransformer()),
                of("minecraft:poppy", new RedFlowerTransformer()),
                of("minecraft:orange_tulip", new RedFlowerTransformer()),
                of("minecraft:pink_tulip", new RedFlowerTransformer()),
                of("minecraft:white_tulip", new RedFlowerTransformer()),
                of("minecraft:red_tulip", new RedFlowerTransformer()),
                of("minecraft:tube_coral_fan", new CoralFanTransformer()),
                of("minecraft:brain_coral_fan", new CoralFanTransformer()),
                of("minecraft:bubble_coral_fan", new CoralFanTransformer()),
                of("minecraft:horn_coral_fan", new CoralFanTransformer()),
                of("minecraft:fire_coral_fan", new CoralFanTransformer()),
                of("minecraft:dead_tube_coral_fan", new DeadCoralFanTransformer()),
                of("minecraft:dead_brain_coral_fan", new DeadCoralFanTransformer()),
                of("minecraft:dead_bubble_coral_fan", new DeadCoralFanTransformer()),
                of("minecraft:dead_horn_coral_fan", new DeadCoralFanTransformer()),
                of("minecraft:dead_fire_coral_fan", new DeadCoralFanTransformer())
        );
    }
}
