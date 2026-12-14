package org.powernukkitx.anyversion.utils.transformer.blocks;

import org.powernukkitx.anyversion.block.BlockState;

public class UnknownStateTransformer extends BlockStateTransformer {

    @Override
    public BlockState transform(BlockState original) {
        return BlockState.of(BlockState.UNKNOWN);
    }
}
