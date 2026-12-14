package org.powernukkitx.anyversion.utils.table.item;

import org.powernukkitx.anyversion.utils.ProtocolVersion;

import static org.powernukkitx.anyversion.utils.definition.ItemDefinition.of;

public class ItemDataTable_1_21_110 extends ItemTable {

    public ItemDataTable_1_21_110() {
        super(ProtocolVersion.MINECRAFT_PE_1_21_110,
                of("minecraft:copper_golem_spawn_egg"),
                of("minecraft:copper_nugget"),
                of("minecraft:copper_boots"),
                of("minecraft:copper_chestplate"),
                of("minecraft:copper_helmet"),
                of("minecraft:copper_horse_armor"),
                of("minecraft:copper_leggings"),
                of("minecraft:copper_axe"),
                of("minecraft:copper_hoe"),
                of("minecraft:copper_pickaxe"),
                of("minecraft:copper_shovel"),
                of("minecraft:copper_sword")
        );
    }

}
