package org.powernukkitx.anyversion.utils.transformer.blocks._1_26_50;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

/**
 * Takes the corner off a stair. 1.26.50 has the server work out the corner a
 * stair forms with the stairs around it and write it into the state; before
 * that the client shaped the corner itself.
 *
 * @author xRookieFight
 * @since 14/09/2026
 */
public class StairsTransformer extends BlockStateTransformer {

    @Override
    public BlockState transform(BlockState original) {
        return BlockState.of(original.identifier()).copy(original, "upside_down_bit", "weirdo_direction");
    }
}
