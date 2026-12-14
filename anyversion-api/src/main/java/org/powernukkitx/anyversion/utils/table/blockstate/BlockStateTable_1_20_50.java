package org.powernukkitx.anyversion.utils.table.blockstate;

import org.powernukkitx.anyversion.utils.ProtocolVersion;
import org.powernukkitx.anyversion.utils.transformer.blocks._1_20_50.PlanksTransformer;
import org.powernukkitx.anyversion.utils.transformer.blocks._1_20_50.StoneTransformer;

import static org.powernukkitx.anyversion.utils.definition.BlockStateDefinition.of;

public class BlockStateTable_1_20_50 extends BlockStateTable {

    public BlockStateTable_1_20_50() {
        super(ProtocolVersion.MINECRAFT_PE_1_20_50,
                of("minecraft:oak_planks", new PlanksTransformer()),
                of("minecraft:spruce_planks", new PlanksTransformer()),
                of("minecraft:birch_planks", new PlanksTransformer()),
                of("minecraft:jungle_planks", new PlanksTransformer()),
                of("minecraft:acacia_planks", new PlanksTransformer()),
                of("minecraft:dark_oak_planks", new PlanksTransformer()),
                of("minecraft:stone", new StoneTransformer()),
                of("minecraft:diorite", new StoneTransformer()),
                of("minecraft:granite", new StoneTransformer()),
                of("minecraft:andesite", new StoneTransformer()),
                of("minecraft:polished_diorite", new StoneTransformer()),
                of("minecraft:polished_granite", new StoneTransformer()),
                of("minecraft:polished_andesite", new StoneTransformer())
        );
    }
}
