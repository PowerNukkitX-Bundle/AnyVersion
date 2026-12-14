package org.powernukkitx.anyversion.utils.transformer.blocks._1_21_0;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class StoneBlockSlabTransformer extends BlockStateTransformer {

    @Override
    public BlockState transform(BlockState original) {
        String type = switch (original.identifier()) {
            case "minecraft:smooth_stone_slab" -> "smooth_stone";
            case "minecraft:sandstone_slab" -> "sandstone";
            case "minecraft:petrified_oak_slab" -> "wood";
            case "minecraft:cobblestone_slab" -> "cobblestone";
            case "minecraft:brick_slab" -> "brick";
            case "minecraft:stone_brick_slab" -> "stone_brick";
            case "minecraft:quartz_slab" -> "quartz";
            default -> "nether_brick";
        };
        return BlockState.of("minecraft:stone_block_slab")
                .copy(original, "minecraft:vertical_half")
                .with("stone_slab_type", type);
    }
}
