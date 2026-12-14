package org.powernukkitx.anyversion.utils.table.entity;


import org.powernukkitx.anyversion.utils.ProtocolVersion;

import static org.powernukkitx.anyversion.utils.definition.EntityDefinition.of;

public class EntityTable_1_21_130 extends EntityTable {

    public EntityTable_1_21_130() {
        super(ProtocolVersion.MINECRAFT_PE_1_21_130,
                of("minecraft:parched"),
                of("minecraft:camel_husk"),
                of("minecraft:nautilus"),
                of("minecraft:zombie_nautilus")
        );
    }
}
