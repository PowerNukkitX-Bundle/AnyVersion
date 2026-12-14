package org.powernukkitx.anyversion.utils.transformer.blocks._1_21_40;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class StemTransformer extends BlockStateTransformer {

    @Override
    public BlockState transform(BlockState original) {
        String identifier = original.identifier().equals("minecraft:red_mushroom_block")
                ? "minecraft:red_mushroom_block"
                : "minecraft:brown_mushroom_block";
        int bits = original.identifier().equals("minecraft:mushroom_stem") ? 15 : original.getInt("huge_mushroom_bits");
        return BlockState.of(identifier).with("huge_mushroom_bits", bits);
    }
}
