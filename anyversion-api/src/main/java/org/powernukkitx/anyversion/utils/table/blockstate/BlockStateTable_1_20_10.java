package org.powernukkitx.anyversion.utils.table.blockstate;

import org.powernukkitx.anyversion.utils.ProtocolVersion;
import org.powernukkitx.anyversion.utils.transformer.blocks._1_20_10.ConcreteTransformer;
import org.powernukkitx.anyversion.utils.transformer.blocks._1_20_10.ObserverTransformer;
import org.powernukkitx.anyversion.utils.transformer.blocks._1_20_10.ShulkerBoxTransformer;

import static org.powernukkitx.anyversion.utils.definition.BlockStateDefinition.of;

public class BlockStateTable_1_20_10 extends BlockStateTable {

    public BlockStateTable_1_20_10() {
        super(ProtocolVersion.MINECRAFT_PE_1_20_10,
                of("minecraft:observer", new ObserverTransformer()),
                of("minecraft:black_concrete", new ConcreteTransformer()),
                of("minecraft:blue_concrete", new ConcreteTransformer()),
                of("minecraft:brown_concrete", new ConcreteTransformer()),
                of("minecraft:cyan_concrete", new ConcreteTransformer()),
                of("minecraft:gray_concrete", new ConcreteTransformer()),
                of("minecraft:green_concrete", new ConcreteTransformer()),
                of("minecraft:light_blue_concrete", new ConcreteTransformer()),
                of("minecraft:lime_concrete", new ConcreteTransformer()),
                of("minecraft:magenta_concrete", new ConcreteTransformer()),
                of("minecraft:orange_concrete", new ConcreteTransformer()),
                of("minecraft:pink_concrete", new ConcreteTransformer()),
                of("minecraft:purple_concrete", new ConcreteTransformer()),
                of("minecraft:red_concrete", new ConcreteTransformer()),
                of("minecraft:light_gray_concrete", new ConcreteTransformer()),
                of("minecraft:yellow_concrete", new ConcreteTransformer()),
                of("minecraft:white_concrete", new ConcreteTransformer()),
                of("minecraft:black_shulker_box", new ShulkerBoxTransformer()),
                of("minecraft:blue_shulker_box", new ShulkerBoxTransformer()),
                of("minecraft:brown_shulker_box", new ShulkerBoxTransformer()),
                of("minecraft:cyan_shulker_box", new ShulkerBoxTransformer()),
                of("minecraft:gray_shulker_box", new ShulkerBoxTransformer()),
                of("minecraft:green_shulker_box", new ShulkerBoxTransformer()),
                of("minecraft:light_blue_shulker_box", new ShulkerBoxTransformer()),
                of("minecraft:lime_shulker_box", new ShulkerBoxTransformer()),
                of("minecraft:magenta_shulker_box", new ShulkerBoxTransformer()),
                of("minecraft:orange_shulker_box", new ShulkerBoxTransformer()),
                of("minecraft:pink_shulker_box", new ShulkerBoxTransformer()),
                of("minecraft:purple_shulker_box", new ShulkerBoxTransformer()),
                of("minecraft:red_shulker_box", new ShulkerBoxTransformer()),
                of("minecraft:light_gray_shulker_box", new ShulkerBoxTransformer()),
                of("minecraft:yellow_shulker_box", new ShulkerBoxTransformer()),
                of("minecraft:white_shulker_box", new ShulkerBoxTransformer())
        );
    }
}
