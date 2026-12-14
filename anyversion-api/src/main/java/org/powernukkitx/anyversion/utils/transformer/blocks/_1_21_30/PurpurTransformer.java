package org.powernukkitx.anyversion.utils.transformer.blocks._1_21_30;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class PurpurTransformer extends BlockStateTransformer {

    @Override
    public BlockState transform(BlockState original) {
        String type = original.identifier().equals("minecraft:purpur_pillar") ? "lines" : "default";
        return BlockState.of("minecraft:purpur_block")
                .with("chisel_type", type)
                .copy(original, "pillar_axis");
    }
}
