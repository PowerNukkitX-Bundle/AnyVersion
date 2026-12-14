package org.powernukkitx.anyversion.utils.transformer.blocks._1_21_20;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class QuartzTransformer extends BlockStateTransformer {

    @Override
    public BlockState transform(BlockState original) {
        String type = switch (original.identifier()) {
            case "minecraft:quartz_pillar" -> "lines";
            case "minecraft:chiseled_quartz_block" -> "chiseled";
            case "minecraft:smooth_quartz" -> "smooth";
            default -> "default";
        };
        return BlockState.of("minecraft:quartz_block")
                .with("chisel_type", type)
                .copy(original, "pillar_axis");
    }
}
