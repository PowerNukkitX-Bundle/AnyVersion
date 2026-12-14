package org.powernukkitx.anyversion.utils.transformer.blocks._1_21_40;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class SkullTransformer extends BlockStateTransformer {

    @Override
    public BlockState transform(BlockState original) {
        return BlockState.of("minecraft:skull").copy(original, "facing_direction");
    }
}
