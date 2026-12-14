package org.powernukkitx.anyversion.utils.transformer.blocks._1_21_20;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class StoneBlockSlab2Transformer extends BlockStateTransformer {

    @Override
    public BlockState transform(BlockState original) {
        String type = switch (original.identifier()) {
            case "minecraft:prismarine_slab" -> "prismarine_rough";
            case "minecraft:dark_prismarine_slab" -> "prismarine_dark";
            case "minecraft:smooth_sandstone_slab" -> "smooth_sandstone";
            case "minecraft:purpur_slab" -> "purpur";
            case "minecraft:red_nether_brick_slab" -> "red_nether_brick";
            case "minecraft:prismarine_brick_slab" -> "prismarine_brick";
            case "minecraft:mossy_cobblestone_slab" -> "mossy_cobblestone";
            default -> "red_sandstone";
        };
        return BlockState.of("minecraft:stone_block_slab2")
                .copy(original, "minecraft:vertical_half")
                .with("stone_slab_type_2", type);
    }
}
