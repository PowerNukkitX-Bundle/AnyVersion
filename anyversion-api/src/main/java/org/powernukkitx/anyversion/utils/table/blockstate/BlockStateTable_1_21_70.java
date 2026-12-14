package org.powernukkitx.anyversion.utils.table.blockstate;

import org.powernukkitx.anyversion.utils.ProtocolVersion;

import static org.powernukkitx.anyversion.utils.definition.BlockStateDefinition.of;

public class BlockStateTable_1_21_70 extends BlockStateTable {

    public BlockStateTable_1_21_70() {
        super(ProtocolVersion.MINECRAFT_PE_1_21_70,
                of("minecraft:bush"),
                of("minecraft:cactus_flower"),
                of("minecraft:firefly_bush"),
                of("minecraft:leaf_litter"),
                of("minecraft:short_dry_grass"),
                of("minecraft:tall_dry_grass"),
                of("minecraft:wildflowers"));
    }

}
