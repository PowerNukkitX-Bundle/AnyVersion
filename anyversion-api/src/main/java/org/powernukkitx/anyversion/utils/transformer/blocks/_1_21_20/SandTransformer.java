package org.powernukkitx.anyversion.utils.transformer.blocks._1_21_20;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class SandTransformer extends BlockStateTransformer {

    @Override
    public BlockState transform(BlockState original) {
        String type = original.identifier().equals("minecraft:red_sand") ? "red" : "normal";
        return BlockState.of("minecraft:sand").with("sand_type", type);
    }
}
