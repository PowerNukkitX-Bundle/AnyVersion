package org.powernukkitx.anyversion.utils.transformer.blocks._1_20_10;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class ShulkerBoxTransformer extends BlockStateTransformer {

    @Override
    public BlockState transform(BlockState original) {
        return BlockState.of("minecraft:shulker_box").with("color", legacyColor(original.identifier(), "_shulker_box"));
    }
}
