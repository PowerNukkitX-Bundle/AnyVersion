package org.powernukkitx.anyversion.utils.transformer.blocks._1_21_30;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class StructureVoidTransformer extends BlockStateTransformer {

    @Override
    public BlockState transform(BlockState original) {
        return BlockState.of("minecraft:structure_void").with("structure_void_type", "void");
    }
}
