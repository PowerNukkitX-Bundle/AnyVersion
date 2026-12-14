package org.powernukkitx.anyversion.utils.transformer.blocks._1_26_70;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

/**
 * Drops the locked state of a repeater. Before 1.26.70 the client drew the lock bar on its own.
 *
 * @author xRookieFight
 * @since 2.10.0
 */
public class RepeaterTransformer extends BlockStateTransformer {

    @Override
    public BlockState transform(BlockState original) {
        return original.without("locked");
    }
}
