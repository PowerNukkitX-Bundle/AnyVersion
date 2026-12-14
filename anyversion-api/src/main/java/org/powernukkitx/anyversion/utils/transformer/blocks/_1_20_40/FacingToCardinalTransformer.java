package org.powernukkitx.anyversion.utils.transformer.blocks._1_20_40;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class FacingToCardinalTransformer extends BlockStateTransformer {

    @Override
    public BlockState transform(BlockState original) {
        int direction = switch (original.getString("minecraft:cardinal_direction")) {
            case "north" -> 2;
            case "south" -> 3;
            case "west" -> 4;
            default -> 5;
        };
        return BlockState.of(original.identifier()).with("facing_direction", direction);
    }
}
