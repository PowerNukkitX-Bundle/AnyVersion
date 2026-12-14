package org.powernukkitx.anyversion.utils.transformer.blocks._1_20_80;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class SaplingTransformer extends BlockStateTransformer {

    private static final String SAPLING = "minecraft:sapling";

    @Override
    public BlockState transform(BlockState original) {
        String type = switch (original.identifier()) {
            case "minecraft:acacia_sapling" -> "acacia";
            case "minecraft:birch_sapling" -> "birch";
            case "minecraft:dark_oak_sapling" -> "dark_oak";
            case "minecraft:jungle_sapling" -> "jungle";
            case "minecraft:spruce_sapling" -> "spruce";
            default -> "oak";
        };
        return BlockState.of(SAPLING)
                .with("sapling_type", type)
                .copy(original, "age_bit");
    }
}
