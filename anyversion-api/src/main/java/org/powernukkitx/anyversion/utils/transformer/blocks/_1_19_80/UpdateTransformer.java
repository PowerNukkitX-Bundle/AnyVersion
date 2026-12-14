package org.powernukkitx.anyversion.utils.transformer.blocks._1_19_80;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.definition.BlockStateDefinition;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class UpdateTransformer extends BlockStateTransformer {

    @Override
    public BlockState transform(BlockState original) {
        return BlockState.of("minecraft:info_update");
    }

    //For versions pre 1.19.80, use this "of" method!
    public static BlockStateDefinition of(String state) {
        return of(state, new UpdateTransformer());
    }

    //For versions pre 1.19.80, use this "of" method!
    public static BlockStateDefinition of(String state, BlockStateTransformer transformer) {
        return new BlockStateDefinition(state, transformer);
    }
}
