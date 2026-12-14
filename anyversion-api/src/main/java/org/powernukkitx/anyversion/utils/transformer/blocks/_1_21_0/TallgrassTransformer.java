package org.powernukkitx.anyversion.utils.transformer.blocks._1_21_0;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class TallgrassTransformer extends BlockStateTransformer {

    @Override
    public BlockState transform(BlockState original) {
        String type = original.identifier().equals("minecraft:fern") ? "fern" : "default";
        return BlockState.of("minecraft:tallgrass").with("tall_grass_type", type);
    }
}
