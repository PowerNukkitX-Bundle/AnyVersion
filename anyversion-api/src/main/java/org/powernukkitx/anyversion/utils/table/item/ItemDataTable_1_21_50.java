package org.powernukkitx.anyversion.utils.table.item;

import org.powernukkitx.anyversion.utils.ProtocolVersion;

import static org.powernukkitx.anyversion.utils.definition.ItemDefinition.of;

public class ItemDataTable_1_21_50 extends ItemTable {

    public ItemDataTable_1_21_50() {
        super(ProtocolVersion.MINECRAFT_PE_1_21_50,
                of("minecraft:creaking_spawn_egg"),
                of("minecraft:pale_oak_boat"),
                of("minecraft:pale_oak_chest_boat"),
                of("minecraft:pale_oak_hanging_sign"),
                of("minecraft:pale_oak_sign"),
                of("minecraft:resin_brick")
        );
    }

}
