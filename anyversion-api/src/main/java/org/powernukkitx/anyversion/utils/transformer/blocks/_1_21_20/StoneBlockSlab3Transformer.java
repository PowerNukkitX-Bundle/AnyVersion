package org.powernukkitx.anyversion.utils.transformer.blocks._1_21_20;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class StoneBlockSlab3Transformer extends BlockStateTransformer {

    @Override
    public BlockState transform(BlockState original) {
        String type = switch (original.identifier()) {
            case "minecraft:smooth_red_sandstone_slab" -> "smooth_red_sandstone";
            case "minecraft:polished_granite_slab" -> "polished_granite";
            case "minecraft:granite_slab" -> "granite";
            case "minecraft:polished_diorite_slab" -> "polished_diorite";
            case "minecraft:diorite_slab" -> "diorite";
            case "minecraft:polished_andesite_slab" -> "polished_andesite";
            case "minecraft:andesite_slab" -> "andesite";
            default -> "end_stone_brick";
        };
        return BlockState.of("minecraft:stone_block_slab3")
                .with("stone_slab_type_3", type)
                .copy(original, "minecraft:vertical_half");
    }
}
