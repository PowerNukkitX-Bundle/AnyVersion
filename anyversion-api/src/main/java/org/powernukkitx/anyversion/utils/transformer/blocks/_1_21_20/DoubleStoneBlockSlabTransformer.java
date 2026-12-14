package org.powernukkitx.anyversion.utils.transformer.blocks._1_21_20;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class DoubleStoneBlockSlabTransformer extends BlockStateTransformer {

    @Override
    public BlockState transform(BlockState original) {
        String type = switch (original.identifier()) {
            case "minecraft:smooth_stone_double_slab" -> "smooth_stone";
            case "minecraft:sandstone_double_slab" -> "sandstone";
            case "minecraft:petrified_oak_double_slab" -> "wood";
            case "minecraft:cobblestone_double_slab" -> "cobblestone";
            case "minecraft:brick_double_slab" -> "brick";
            case "minecraft:stone_brick_double_slab" -> "stone_brick";
            case "minecraft:quartz_double_slab" -> "quartz";
            default -> "nether_brick";
        };
        return BlockState.of("minecraft:double_stone_block_slab")
                .with("stone_slab_type", type)
                .copy(original, "minecraft:vertical_half");
    }
}
