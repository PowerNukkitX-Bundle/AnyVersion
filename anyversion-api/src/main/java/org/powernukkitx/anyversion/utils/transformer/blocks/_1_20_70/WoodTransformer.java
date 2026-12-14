package org.powernukkitx.anyversion.utils.transformer.blocks._1_20_70;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class WoodTransformer extends BlockStateTransformer {

    private static final String STRIPPED = "stripped_";

    @Override
    public BlockState transform(BlockState original) {
        String type = switch (original.identifier().replace(STRIPPED, "")) {
            case "minecraft:oak_wood" -> "oak";
            case "minecraft:spruce_wood" -> "spruce";
            case "minecraft:birch_wood" -> "birch";
            case "minecraft:jungle_wood" -> "jungle";
            case "minecraft:acacia_wood" -> "acacia";
            default -> "dark_oak";
        };
        return BlockState.of("minecraft:wood")
                .with("wood_type", type)
                .with("stripped_bit", original.identifier().contains(STRIPPED))
                .copy(original, "pillar_axis");
    }
}
