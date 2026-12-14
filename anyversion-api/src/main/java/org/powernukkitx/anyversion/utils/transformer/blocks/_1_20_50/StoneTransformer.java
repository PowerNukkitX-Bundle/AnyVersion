package org.powernukkitx.anyversion.utils.transformer.blocks._1_20_50;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class StoneTransformer extends BlockStateTransformer {

    @Override
    public BlockState transform(BlockState original) {
        String type = switch (original.identifier()) {
            case "minecraft:granite" -> "granite";
            case "minecraft:diorite" -> "diorite";
            case "minecraft:andesite" -> "andesite";
            case "minecraft:polished_granite" -> "granite_smooth";
            case "minecraft:polished_diorite" -> "diorite_smooth";
            case "minecraft:polished_andesite" -> "andesite_smooth";
            default -> "stone";
        };
        return BlockState.of("minecraft:stone").with("stone_type", type);
    }
}
