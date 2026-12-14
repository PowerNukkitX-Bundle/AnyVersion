package org.powernukkitx.anyversion.utils.transformer.blocks._1_21_110;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class IronChainTransformer extends BlockStateTransformer {

    public static final String CHAIN = "minecraft:chain";

    @Override
    public BlockState transform(BlockState original) {
        return BlockState.of(CHAIN).copy(original, "pillar_axis");
    }
}
