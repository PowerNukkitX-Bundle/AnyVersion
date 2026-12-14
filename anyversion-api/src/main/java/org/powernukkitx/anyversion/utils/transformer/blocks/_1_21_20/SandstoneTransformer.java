package org.powernukkitx.anyversion.utils.transformer.blocks._1_21_20;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class SandstoneTransformer extends BlockStateTransformer {

    @Override
    public BlockState transform(BlockState original) {
        String type = switch (original.identifier()) {
            case "minecraft:cut_sandstone" -> "cut";
            case "minecraft:chiseled_sandstone" -> "heiroglyphs";
            case "minecraft:smooth_sandstone" -> "smooth";
            default -> "default";
        };
        return BlockState.of("minecraft:sandstone").with("sand_stone_type", type);
    }
}
