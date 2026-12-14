package org.powernukkitx.anyversion.utils.transformer.blocks._1_21_30;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class CobblestoneWallTransformer extends BlockStateTransformer {

    @Override
    public BlockState transform(BlockState original) {
        String type = switch (original.identifier()) {
            case "minecraft:andesite_wall" -> "andesite";
            case "minecraft:brick_wall" -> "brick";
            case "minecraft:diorite_wall" -> "diorite";
            case "minecraft:end_stone_brick_wall" -> "end_brick";
            case "minecraft:granite_wall" -> "granite";
            case "minecraft:mossy_cobblestone_wall" -> "mossy_cobblestone";
            case "minecraft:mossy_stone_brick_wall" -> "mossy_stone_brick";
            case "minecraft:nether_brick_wall" -> "nether_brick";
            case "minecraft:prismarine_wall" -> "prismarine";
            case "minecraft:red_nether_brick_wall" -> "red_nether_brick";
            case "minecraft:red_sandstone_wall" -> "red_sandstone";
            case "minecraft:sandstone_wall" -> "sandstone";
            case "minecraft:stone_brick_wall" -> "stone_brick";
            default -> "cobblestone";
        };
        return BlockState.of("minecraft:cobblestone_wall")
                .with("wall_block_type", type)
                .copy(original, "wall_connection_type_east", "wall_connection_type_north",
                        "wall_connection_type_south", "wall_connection_type_west", "wall_post_bit");
    }
}
