package org.powernukkitx.anyversion.utils.transformer.blocks._1_21_20;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class DoubleStoneBlockSlab2Transformer extends BlockStateTransformer {

    @Override
    public BlockState transform(BlockState original) {
        String type = switch (original.identifier()) {
            case "minecraft:prismarine_double_slab" -> "prismarine_rough";
            case "minecraft:dark_prismarine_double_slab" -> "prismarine_dark";
            case "minecraft:smooth_sandstone_double_slab" -> "smooth_sandstone";
            case "minecraft:purpur_double_slab" -> "purpur";
            case "minecraft:red_nether_brick_double_slab" -> "red_nether_brick";
            case "minecraft:prismarine_brick_double_slab" -> "prismarine_brick";
            case "minecraft:mossy_cobblestone_double_slab" -> "mossy_cobblestone";
            default -> "red_sandstone";
        };
        return BlockState.of("minecraft:double_stone_block_slab2")
                .with("stone_slab_type_2", type)
                .copy(original, "minecraft:vertical_half");
    }
}
