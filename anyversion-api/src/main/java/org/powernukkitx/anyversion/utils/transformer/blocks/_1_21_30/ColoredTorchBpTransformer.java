package org.powernukkitx.anyversion.utils.transformer.blocks._1_21_30;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class ColoredTorchBpTransformer extends BlockStateTransformer {

    @Override
    public BlockState transform(BlockState original) {
        return BlockState.of("minecraft:colored_torch_purple")
                .with("color_bit", original.identifier().equals("minecraft:colored_torch_purple"))
                .copy(original, "torch_facing_direction");
    }
}
