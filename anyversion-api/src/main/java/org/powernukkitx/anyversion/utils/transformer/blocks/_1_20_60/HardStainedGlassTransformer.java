package org.powernukkitx.anyversion.utils.transformer.blocks._1_20_60;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class HardStainedGlassTransformer extends BlockStateTransformer {

    @Override
    public BlockState transform(BlockState original) {
        return BlockState.of("minecraft:hard_stained_glass")
                .with("color", legacyColor(original.identifier(), "minecraft:hard_", "_stained_glass"));
    }
}
