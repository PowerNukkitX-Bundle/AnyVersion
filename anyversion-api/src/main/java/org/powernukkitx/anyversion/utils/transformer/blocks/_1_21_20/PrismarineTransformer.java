package org.powernukkitx.anyversion.utils.transformer.blocks._1_21_20;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class PrismarineTransformer extends BlockStateTransformer {

    @Override
    public BlockState transform(BlockState original) {
        String type = switch (original.identifier()) {
            case "minecraft:prismarine_bricks" -> "bricks";
            case "minecraft:dark_prismarine" -> "dark";
            default -> "default";
        };
        return BlockState.of("minecraft:prismarine").with("prismarine_block_type", type);
    }
}
