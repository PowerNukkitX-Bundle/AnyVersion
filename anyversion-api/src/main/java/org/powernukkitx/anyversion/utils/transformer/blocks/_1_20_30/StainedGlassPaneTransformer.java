package org.powernukkitx.anyversion.utils.transformer.blocks._1_20_30;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class StainedGlassPaneTransformer extends BlockStateTransformer {

    @Override
    public BlockState transform(BlockState original) {
        return BlockState.of("minecraft:stained_glass_pane").with("color", legacyColor(original.identifier(), "_stained_glass_pane"));
    }
}
