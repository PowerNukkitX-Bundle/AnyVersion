package org.powernukkitx.anyversion.utils.transformer.blocks._1_26_70;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

/**
 * Drops the bottom frame state of scaffolding. Before 1.26.70 the client decided on its own whether to draw it.
 *
 * @author xRookieFight
 * @since 2.10.0
 */
public class ScaffoldingTransformer extends BlockStateTransformer {

    @Override
    public BlockState transform(BlockState original) {
        return original.without("bottom");
    }
}
