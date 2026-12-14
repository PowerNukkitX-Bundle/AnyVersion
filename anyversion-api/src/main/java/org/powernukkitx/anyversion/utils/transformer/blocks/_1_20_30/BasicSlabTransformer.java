package org.powernukkitx.anyversion.utils.transformer.blocks._1_20_30;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class BasicSlabTransformer extends BlockStateTransformer {

    @Override
    public BlockState transform(BlockState original) {
        return BlockState.of(original.identifier()).with("top_slot_bit", isTop(original));
    }

    static boolean isTop(BlockState original) {
        return original.getString("minecraft:vertical_half").equals("top");
    }
}
