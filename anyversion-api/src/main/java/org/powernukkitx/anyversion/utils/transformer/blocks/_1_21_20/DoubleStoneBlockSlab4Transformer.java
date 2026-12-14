package org.powernukkitx.anyversion.utils.transformer.blocks._1_21_20;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class DoubleStoneBlockSlab4Transformer extends BlockStateTransformer {

    @Override
    public BlockState transform(BlockState original) {
        String type = switch (original.identifier()) {
            case "minecraft:mossy_stone_brick_double_slab" -> "mossy_stone_brick";
            case "minecraft:smooth_quartz_double_slab" -> "smooth_quartz";
            case "minecraft:normal_stone_double_slab" -> "stone";
            case "minecraft:cut_sandstone_double_slab" -> "cut_sandstone";
            default -> "cut_red_sandstone";
        };
        return BlockState.of("minecraft:double_stone_block_slab4")
                .with("stone_slab_type_4", type)
                .copy(original, "minecraft:vertical_half");
    }
}
