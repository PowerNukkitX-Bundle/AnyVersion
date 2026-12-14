package org.powernukkitx.anyversion.utils.table.item;

import org.powernukkitx.anyversion.utils.ProtocolVersion;
import org.powernukkitx.anyversion.utils.transformer.items._1_20_80.CoralFanTransformer;
import org.powernukkitx.anyversion.utils.transformer.items._1_20_80.RedFlowerTransformer;
import org.powernukkitx.anyversion.utils.transformer.items._1_20_80.SaplingTransformer;

import static org.powernukkitx.anyversion.utils.definition.ItemDefinition.of;

public class ItemDataTable_1_20_80 extends ItemTable {

    public ItemDataTable_1_20_80() {
        super(ProtocolVersion.MINECRAFT_PE_1_20_80,
                of("minecraft:armadillo_scute"),
                of("minecraft:armadillo_spawn_egg"),
                of("minecraft:wolf_armor"),
                of("minecraft:flow_armor_trim_smithing_template"),
                of("minecraft:flow_pottery_sherd"),
                of("minecraft:flow_banner_pattern"),
                of("minecraft:coral_fan", new CoralFanTransformer()),
                of("minecraft:coral_fan_dead", new CoralFanTransformer()),
                of("minecraft:red_flower", new RedFlowerTransformer()),
                of("minecraft:sapling", new SaplingTransformer())
        );
    }

}
