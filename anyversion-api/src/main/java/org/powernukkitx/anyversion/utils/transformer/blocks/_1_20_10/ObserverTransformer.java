package org.powernukkitx.anyversion.utils.transformer.blocks._1_20_10;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class ObserverTransformer extends BlockStateTransformer {

    @Override
    public BlockState transform(BlockState original) {
        return BlockState.of(original.identifier())
                .with("facing_direction", legacyFacing(original.getString("minecraft:facing_direction")))
                .copy(original, "powered_bit");
    }
}
