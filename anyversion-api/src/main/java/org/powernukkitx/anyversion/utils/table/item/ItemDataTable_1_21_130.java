package org.powernukkitx.anyversion.utils.table.item;

import org.powernukkitx.anyversion.utils.ProtocolVersion;

import static org.powernukkitx.anyversion.utils.definition.ItemDefinition.of;

public class ItemDataTable_1_21_130 extends ItemTable {

    public ItemDataTable_1_21_130() {
        super(ProtocolVersion.MINECRAFT_PE_1_21_130,
                of("minecraft:camel_husk_spawn_egg"),
                of("minecraft:copper_nautilus_armor"),
                of("minecraft:copper_spear"),
                of("minecraft:diamond_nautilus_armor"),
                of("minecraft:diamond_spear"),
                of("minecraft:golden_nautilus_armor"),
                of("minecraft:golden_spear"),
                of("minecraft:iron_nautilus_armor"),
                of("minecraft:iron_spear"),
                of("minecraft:nautilus_spawn_egg"),
                of("minecraft:netherite_horse_armor"),
                of("minecraft:netherite_nautilus_armor"),
                of("minecraft:netherite_spear"),
                of("minecraft:parched_spawn_egg"),
                of("minecraft:stone_spear"),
                of("minecraft:wooden_spear"),
                of("minecraft:zombie_nautilus_spawn_egg")
        );
    }

}
