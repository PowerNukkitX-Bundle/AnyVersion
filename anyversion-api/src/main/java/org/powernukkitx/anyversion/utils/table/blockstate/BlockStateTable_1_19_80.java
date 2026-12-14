package org.powernukkitx.anyversion.utils.table.blockstate;

import org.powernukkitx.anyversion.utils.ProtocolVersion;
import org.powernukkitx.anyversion.utils.transformer.blocks._1_19_80.FenceTransformer;
import org.powernukkitx.anyversion.utils.transformer.blocks._1_19_80.NewLogTransformer;
import org.powernukkitx.anyversion.utils.transformer.blocks._1_19_80.OldLogTransformer;


import static org.powernukkitx.anyversion.utils.transformer.blocks._1_19_80.UpdateTransformer.of;

public class BlockStateTable_1_19_80 extends BlockStateTable {

    public BlockStateTable_1_19_80() {
        super(ProtocolVersion.MINECRAFT_PE_1_19_80,
                of("minecraft:unknown"),
                of("minecraft:oak_fence", new FenceTransformer()),
                of("minecraft:spruce_fence", new FenceTransformer()),
                of("minecraft:birch_fence", new FenceTransformer()),
                of("minecraft:jungle_fence", new FenceTransformer()),
                of("minecraft:acacia_fence", new FenceTransformer()),
                of("minecraft:dark_oak_fence", new FenceTransformer()),
                of("minecraft:oak_log", new OldLogTransformer()),
                of("minecraft:birch_log", new OldLogTransformer()),
                of("minecraft:spruce_log", new OldLogTransformer()),
                of("minecraft:jungle_log", new OldLogTransformer()),
                of("minecraft:acacia_log", new NewLogTransformer()),
                of("minecraft:dark_oak_log", new NewLogTransformer())
        );
    }
}
