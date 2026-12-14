package org.powernukkitx.anyversion.utils.transformer.blocks._1_20_30;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class StoneBlockSlab2Transformer extends BlockStateTransformer {

    @Override
    public BlockState transform(BlockState original) {
        return BlockState.of(original.identifier())
                .with("top_slot_bit", BasicSlabTransformer.isTop(original))
                .copy(original, "stone_slab_type_2");
    }
}
