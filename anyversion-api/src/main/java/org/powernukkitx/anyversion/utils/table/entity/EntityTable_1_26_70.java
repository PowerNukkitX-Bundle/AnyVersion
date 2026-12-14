package org.powernukkitx.anyversion.utils.table.entity;

import org.powernukkitx.anyversion.utils.ProtocolVersion;

import static org.powernukkitx.anyversion.utils.definition.EntityDefinition.of;

/**
 * Entities added in 1.26.70.
 *
 * @author xRookieFight
 * @since 2.10.0
 */
public class EntityTable_1_26_70 extends EntityTable {

    public EntityTable_1_26_70() {
        super(ProtocolVersion.MINECRAFT_PE_1_26_70,
                of("minecraft:frostbite"),
                of("minecraft:ice_ball")
        );
    }
}
