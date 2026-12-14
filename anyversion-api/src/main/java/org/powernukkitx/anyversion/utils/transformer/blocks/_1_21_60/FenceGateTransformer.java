package org.powernukkitx.anyversion.utils.transformer.blocks._1_21_60;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class FenceGateTransformer extends BlockStateTransformer {

    @Override
    public BlockState transform(BlockState original) {
        return BlockState.of(original.identifier())
                .with("direction", legacyDirection(original))
                .copy(original, "in_wall_bit", "open_bit");
    }
}
