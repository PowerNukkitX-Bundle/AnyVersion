package org.powernukkitx.anyversion.utils.transformer.blocks._1_26_50;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

/**
 * Takes the four sides off a trip wire, which unlike a fence carries state of
 * its own that has to come along.
 *
 * @author xRookieFight
 * @since 14/09/2026
 */
public class TripWireTransformer extends BlockStateTransformer {

    @Override
    public BlockState transform(BlockState original) {
        return BlockState.of("minecraft:trip_wire")
                .copy(original, "attached_bit", "disarmed_bit", "powered_bit", "suspended_bit");
    }
}
