package org.powernukkitx.anyversion.utils.transformer.blocks._1_21_30;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class TNTTransformer extends BlockStateTransformer {

    @Override
    public BlockState transform(BlockState original) {
        return BlockState.of("minecraft:tnt")
                .with("allow_underwater_bit", original.identifier().equals("minecraft:underwater_tnt"))
                .copy(original, "explode_bit");
    }
}
