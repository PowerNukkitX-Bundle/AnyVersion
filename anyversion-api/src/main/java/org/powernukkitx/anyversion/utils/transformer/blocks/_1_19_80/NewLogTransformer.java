package org.powernukkitx.anyversion.utils.transformer.blocks._1_19_80;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class NewLogTransformer extends BlockStateTransformer {

    @Override
    public BlockState transform(BlockState original) {
        String type = original.identifier().equals("minecraft:acacia_log") ? "acacia" : "dark_oak";
        return BlockState.of("minecraft:log")
                .with("new_log_type", type)
                .copy(original, "pillar_axis");
    }
}
