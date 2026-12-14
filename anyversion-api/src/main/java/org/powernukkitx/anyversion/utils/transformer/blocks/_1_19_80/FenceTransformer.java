package org.powernukkitx.anyversion.utils.transformer.blocks._1_19_80;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class FenceTransformer extends BlockStateTransformer {

    @Override
    public BlockState transform(BlockState original) {
        String type = switch (original.identifier()) {
            case "minecraft:oak_fence" -> "oak";
            case "minecraft:spruce_fence" -> "spruce";
            case "minecraft:birch_fence" -> "birch";
            case "minecraft:jungle_fence" -> "jungle";
            case "minecraft:acacia_fence" -> "acacia";
            default -> "dark_oak";
        };
        return BlockState.of("minecraft:fence").with("wood_type", type);
    }
}
