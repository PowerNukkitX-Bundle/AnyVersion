package org.powernukkitx.anyversion.utils.transformer.blocks._1_20_60;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class HardStainedGlassPaneTransformer extends BlockStateTransformer {

    @Override
    public BlockState transform(BlockState original) {
        return BlockState.of("minecraft:hard_stained_glass_pane")
                .with("color", legacyColor(original.identifier(), "minecraft:hard_", "_stained_glass_pane"));
    }
}
