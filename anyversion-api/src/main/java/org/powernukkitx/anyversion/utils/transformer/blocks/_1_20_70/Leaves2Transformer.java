package org.powernukkitx.anyversion.utils.transformer.blocks._1_20_70;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class Leaves2Transformer extends BlockStateTransformer {

    @Override
    public BlockState transform(BlockState original) {
        String type = original.identifier().equals("minecraft:acacia_leaves") ? "acacia" : "dark_oak";
        return BlockState.of("minecraft:leaves2")
                .with("new_leaf_type", type)
                .copy(original, "persistent_bit", "update_bit");
    }
}
