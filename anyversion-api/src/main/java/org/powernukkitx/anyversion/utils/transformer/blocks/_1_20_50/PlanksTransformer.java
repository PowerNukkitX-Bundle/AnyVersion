package org.powernukkitx.anyversion.utils.transformer.blocks._1_20_50;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class PlanksTransformer extends BlockStateTransformer {

    @Override
    public BlockState transform(BlockState original) {
        String type = switch (original.identifier()) {
            case "minecraft:oak_planks" -> "oak";
            case "minecraft:spruce_planks" -> "spruce";
            case "minecraft:birch_planks" -> "birch";
            case "minecraft:jungle_planks" -> "jungle";
            case "minecraft:acacia_planks" -> "acacia";
            default -> "dark_oak";
        };
        return BlockState.of("minecraft:planks").with("wood_type", type);
    }
}
