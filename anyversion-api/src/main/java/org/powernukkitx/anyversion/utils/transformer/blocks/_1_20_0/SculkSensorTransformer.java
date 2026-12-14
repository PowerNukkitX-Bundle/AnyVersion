package org.powernukkitx.anyversion.utils.transformer.blocks._1_20_0;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class SculkSensorTransformer extends BlockStateTransformer {

    @Override
    public BlockState transform(BlockState original) {
        return BlockState.of(original.identifier()).with("powered_bit", original.getInt("sculk_sensor_phase") != 0);
    }
}
