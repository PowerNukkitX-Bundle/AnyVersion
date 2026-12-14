package org.powernukkitx.anyversion.utils.transformer.blocks._1_20_0;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class CarpetTransformer extends BlockStateTransformer {

    @Override
    public BlockState transform(BlockState original) {
        return BlockState.of("minecraft:carpet").with("color", legacyColor(original.identifier(), "_carpet"));
    }
}
