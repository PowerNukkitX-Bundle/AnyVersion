package org.powernukkitx.anyversion.utils.transformer.blocks._1_20_30;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class EndportalFrameTransformer extends BlockStateTransformer {

    @Override
    public BlockState transform(BlockState original) {
        return BlockState.of(original.identifier())
                .with("direction", legacyDirection(original))
                .copy(original, "end_portal_eye_bit");
    }
}
