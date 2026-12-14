package org.powernukkitx.anyversion.utils.table.blockstate;

import org.powernukkitx.anyversion.utils.ProtocolVersion;
import org.powernukkitx.anyversion.utils.transformer.blocks._1_26_70.RepeaterTransformer;
import org.powernukkitx.anyversion.utils.transformer.blocks._1_26_70.ScaffoldingTransformer;

import static org.powernukkitx.anyversion.utils.definition.BlockStateDefinition.of;

/**
 * Blocks added or changed in 1.26.70.
 *
 * @author xRookieFight
 * @since 2.10.0
 */
public class BlockStateTable_1_26_70 extends BlockStateTable {

    public BlockStateTable_1_26_70() {
        super(ProtocolVersion.MINECRAFT_PE_1_26_70,
                of("minecraft:brittle_ice"),
                of("minecraft:calcite_double_slab"),
                of("minecraft:calcite_pillar"),
                of("minecraft:calcite_slab"),
                of("minecraft:calcite_stairs"),
                of("minecraft:calcite_wall"),
                of("minecraft:chiseled_packed_ice"),
                of("minecraft:chiseled_soulshale"),
                of("minecraft:ice_crystal"),
                of("minecraft:icicle"),
                of("minecraft:packed_ice_bricks"),
                of("minecraft:packed_ice_brick_double_slab"),
                of("minecraft:packed_ice_brick_slab"),
                of("minecraft:packed_ice_brick_stairs"),
                of("minecraft:packed_ice_brick_wall"),
                of("minecraft:polished_calcite"),
                of("minecraft:polished_calcite_bricks"),
                of("minecraft:polished_calcite_brick_double_slab"),
                of("minecraft:polished_calcite_brick_slab"),
                of("minecraft:polished_calcite_brick_stairs"),
                of("minecraft:polished_calcite_brick_wall"),
                of("minecraft:polished_calcite_double_slab"),
                of("minecraft:polished_calcite_slab"),
                of("minecraft:polished_calcite_stairs"),
                of("minecraft:polished_calcite_wall"),
                of("minecraft:snow_bricks"),
                of("minecraft:snow_brick_double_slab"),
                of("minecraft:snow_brick_slab"),
                of("minecraft:snow_brick_stairs"),
                of("minecraft:snow_brick_wall"),
                of("minecraft:powered_repeater", new RepeaterTransformer()),
                of("minecraft:unpowered_repeater", new RepeaterTransformer()),
                of("minecraft:scaffolding", new ScaffoldingTransformer())
        );
    }
}
