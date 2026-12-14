package org.powernukkitx.anyversion.utils.transformer.blocks._1_21_20;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class LightBlockTransformer extends BlockStateTransformer {

    public static final String LIGHT_BLOCK = "minecraft:light_block";

    @Override
    public BlockState transform(BlockState original) {
        int lightLevel = Integer.parseInt(original.identifier().replace(LIGHT_BLOCK + "_", ""));
        return BlockState.of(LIGHT_BLOCK).with("block_light_level", lightLevel);
    }
}
