package org.powernukkitx.anyversion.utils.transformer.blocks._1_21_20;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class RedSandstoneTransformer extends BlockStateTransformer {

    @Override
    public BlockState transform(BlockState original) {
        String type = switch (original.identifier()) {
            case "minecraft:cut_red_sandstone" -> "cut";
            case "minecraft:chiseled_red_sandstone" -> "heiroglyphs";
            case "minecraft:smooth_red_sandstone" -> "smooth";
            default -> "default";
        };
        return BlockState.of("minecraft:red_sandstone").with("sand_stone_type", type);
    }
}
