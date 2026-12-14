package org.powernukkitx.anyversion.utils.transformer.blocks;

import lombok.AllArgsConstructor;
import org.powernukkitx.anyversion.block.BlockState;

@AllArgsConstructor
public class IdentifierTransformer extends BlockStateTransformer {

    public final String identifier;

    @Override
    public BlockState transform(BlockState original) {
        return BlockState.of(identifier);
    }
}
