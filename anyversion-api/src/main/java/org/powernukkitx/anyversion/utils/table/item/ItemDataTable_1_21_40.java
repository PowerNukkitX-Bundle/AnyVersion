package org.powernukkitx.anyversion.utils.table.item;

import org.powernukkitx.anyversion.utils.ProtocolVersion;
import org.powernukkitx.anyversion.utils.transformer.items._1_21_40.SkullTransformer;
import org.powernukkitx.anyversion.utils.transformer.items._1_21_40.StemTransformer;

import static org.powernukkitx.anyversion.utils.definition.ItemDefinition.of;

public class ItemDataTable_1_21_40 extends ItemTable {

    public ItemDataTable_1_21_40() {
        super(ProtocolVersion.MINECRAFT_PE_1_21_40,
                of("minecraft:skull", new SkullTransformer()),
                of("minecraft:red_mushroom_block", new StemTransformer()),
                of("minecraft:brown_mushroom_block", new StemTransformer()),
                of("minecraft:bundle"),
                of("minecraft:black_bundle"),
                of("minecraft:blue_bundle"),
                of("minecraft:brown_bundle"),
                of("minecraft:cyan_bundle"),
                of("minecraft:gray_bundle"),
                of("minecraft:green_bundle"),
                of("minecraft:light_blue_bundle"),
                of("minecraft:light_gray_bundle"),
                of("minecraft:lime_bundle"),
                of("minecraft:magenta_bundle"),
                of("minecraft:orange_bundle"),
                of("minecraft:pink_bundle"),
                of("minecraft:purple_bundle"),
                of("minecraft:red_bundle"),
                of("minecraft:white_bundle"),
                of("minecraft:yellow_bundle")
        );
    }

}
