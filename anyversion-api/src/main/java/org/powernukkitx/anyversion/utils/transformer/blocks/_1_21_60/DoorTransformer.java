package org.powernukkitx.anyversion.utils.transformer.blocks._1_21_60;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class DoorTransformer extends BlockStateTransformer {

    @Override
    public BlockState transform(BlockState original) {
        return BlockState.of(original.identifier())
                .with("direction", legacyDirection(original))
                .copy(original, "door_hinge_bit", "open_bit", "upper_block_bit");
    }
}
