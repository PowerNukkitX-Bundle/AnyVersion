package org.powernukkitx.anyversion.utils.transformer.blocks._1_21_20;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class CoralFanHang2Transformer extends BlockStateTransformer {

    @Override
    public BlockState transform(BlockState original) {
        return BlockState.of("minecraft:coral_fan_hang2")
                .with("dead_bit", original.identifier().startsWith("minecraft:dead_"))
                .with("coral_hang_type_bit", original.identifier().contains("fire"))
                .copy(original, "coral_direction");
    }
}
