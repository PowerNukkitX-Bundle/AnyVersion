package org.powernukkitx.anyversion.utils.transformer.blocks._1_21_20;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class DirtTransformer extends BlockStateTransformer {

    @Override
    public BlockState transform(BlockState original) {
        String type = original.identifier().equals("minecraft:coarse_dirt") ? "coarse" : "normal";
        return BlockState.of("minecraft:dirt").with("dirt_type", type);
    }
}
