package org.powernukkitx.anyversion.utils.table.blockstate;

import org.powernukkitx.anyversion.utils.ProtocolVersion;
import org.powernukkitx.anyversion.utils.transformer.blocks.IdentifierTransformer;
import org.powernukkitx.anyversion.utils.transformer.blocks._1_20_70.*;


import static org.powernukkitx.anyversion.utils.definition.BlockStateDefinition.of;

public class BlockStateTable_1_20_70 extends BlockStateTable {

    public  BlockStateTable_1_20_70() {
        super(ProtocolVersion.MINECRAFT_PE_1_20_70,
                of("minecraft:oak_double_slab", new DoubleWoodenSlabTransformer()),
                of("minecraft:spruce_double_slab", new DoubleWoodenSlabTransformer()),
                of("minecraft:birch_double_slab", new DoubleWoodenSlabTransformer()),
                of("minecraft:jungle_double_slab", new DoubleWoodenSlabTransformer()),
                of("minecraft:acacia_double_slab", new DoubleWoodenSlabTransformer()),
                of("minecraft:dark_oak_double_slab", new DoubleWoodenSlabTransformer()),
                of("minecraft:oak_leaves", new LeavesTransformer()),
                of("minecraft:spruce_leaves", new LeavesTransformer()),
                of("minecraft:birch_leaves", new LeavesTransformer()),
                of("minecraft:jungle_leaves", new LeavesTransformer()),
                of("minecraft:acacia_leaves", new Leaves2Transformer()),
                of("minecraft:dark_oak_leaves", new Leaves2Transformer()),
                of("minecraft:oak_slab", new WoodenSlabTransformer()),
                of("minecraft:spruce_slab", new WoodenSlabTransformer()),
                of("minecraft:birch_slab", new WoodenSlabTransformer()),
                of("minecraft:jungle_slab", new WoodenSlabTransformer()),
                of("minecraft:acacia_slab", new WoodenSlabTransformer()),
                of("minecraft:dark_oak_slab", new WoodenSlabTransformer()),
                of("minecraft:oak_wood", new WoodTransformer()),
                of("minecraft:spruce_wood", new WoodTransformer()),
                of("minecraft:birch_wood", new WoodTransformer()),
                of("minecraft:jungle_wood", new WoodTransformer()),
                of("minecraft:acacia_wood", new WoodTransformer()),
                of("minecraft:dark_oak_wood", new WoodTransformer()),
                of("minecraft:stripped_oak_wood", new WoodTransformer()),
                of("minecraft:stripped_spruce_wood", new WoodTransformer()),
                of("minecraft:stripped_birch_wood", new WoodTransformer()),
                of("minecraft:stripped_jungle_wood", new WoodTransformer()),
                of("minecraft:stripped_acacia_wood", new WoodTransformer()),
                of("minecraft:stripped_dark_oak_wood", new WoodTransformer()),
                of("minecraft:grass_block", new IdentifierTransformer("minecraft:grass"))
        );
    }
}
