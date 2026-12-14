package org.powernukkitx.anyversion.utils.transformer.blocks._1_21_20;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class StoneBrickTransformer extends BlockStateTransformer {

    public static final String STONEBRICK = "minecraft:stonebrick";

    @Override
    public BlockState transform(BlockState original) {
        String type = switch (original.identifier()) {
            case "minecraft:mossy_stone_bricks" -> "mossy";
            case "minecraft:cracked_stone_bricks" -> "cracked";
            case "minecraft:chiseled_stone_bricks" -> "chiseled";
            default -> "default";
        };
        return BlockState.of(STONEBRICK).with("stone_brick_type", type);
    }
}
