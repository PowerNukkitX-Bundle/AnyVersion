package org.powernukkitx.anyversion.utils.transformer.blocks._1_21_20;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class CoralFanHang3Transformer extends BlockStateTransformer {

    @Override
    public BlockState transform(BlockState original) {
        return BlockState.of("minecraft:coral_fan_hang")
                .with("dead_bit", original.identifier().startsWith("minecraft:dead_"))
                .with("coral_hang_type_bit", false)
                .copy(original, "coral_direction");
    }
}
