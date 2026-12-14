package org.powernukkitx.anyversion.utils.table.blockstate;

import org.powernukkitx.anyversion.utils.ProtocolVersion;
import org.powernukkitx.anyversion.utils.transformer.blocks._1_21_40.SkullTransformer;
import org.powernukkitx.anyversion.utils.transformer.blocks._1_21_40.StemTransformer;

import static org.powernukkitx.anyversion.utils.definition.BlockStateDefinition.of;

public class BlockStateTable_1_21_40 extends BlockStateTable {

    public BlockStateTable_1_21_40() {
        super(ProtocolVersion.MINECRAFT_PE_1_21_40,
                of("minecraft:skeleton_skull", new SkullTransformer()),
                of("minecraft:player_head", new SkullTransformer()),
                of("minecraft:wither_skeleton_skull", new SkullTransformer()),
                of("minecraft:zombie_head", new SkullTransformer()),
                of("minecraft:creeper_head", new SkullTransformer()),
                of("minecraft:dragon_head", new SkullTransformer()),
                of("minecraft:piglin_head", new SkullTransformer()),
                of("minecraft:red_mushroom_block", new StemTransformer()),
                of("minecraft:brown_mushroom_block", new StemTransformer()),
                of("minecraft:mushroom_stem", new StemTransformer())
        );
    }
}
