package org.powernukkitx.anyversion.utils.transformer.blocks._1_21_30;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class SpongeTransformer extends BlockStateTransformer {

    @Override
    public BlockState transform(BlockState original) {
        String type = original.identifier().equals("minecraft:wet_sponge") ? "wet" : "dry";
        return BlockState.of("minecraft:sponge").with("sponge_type", type);
    }
}
