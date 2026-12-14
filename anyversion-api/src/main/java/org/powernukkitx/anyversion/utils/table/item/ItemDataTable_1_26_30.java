package org.powernukkitx.anyversion.utils.table.item;

import org.powernukkitx.anyversion.utils.ProtocolVersion;

import static org.powernukkitx.anyversion.utils.definition.ItemDefinition.of;
public class ItemDataTable_1_26_30 extends ItemTable {

    public ItemDataTable_1_26_30() {
        super(ProtocolVersion.MINECRAFT_PE_1_26_30,
                of("minecraft:music_disc_bounce"),
                of("minecraft:sulfur_cube_bucket"),
                of("minecraft:sulfur_cube_spawn_egg")
        );
    }

}
