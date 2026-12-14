package org.powernukkitx.anyversion.utils.transformer.blocks._1_20_10;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class ConcreteTransformer extends BlockStateTransformer {

    @Override
    public BlockState transform(BlockState original) {
        return BlockState.of("minecraft:concrete").with("color", legacyColor(original.identifier(), "_concrete"));
    }
}
