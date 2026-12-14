package org.powernukkitx.anyversion.utils.transformer.blocks._1_20_70;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class WoodenSlabTransformer extends BlockStateTransformer {

    public static final String WOODEN_SLAB = "minecraft:wooden_slab";

    @Override
    public BlockState transform(BlockState original) {
        String type = switch (original.identifier()) {
            case "minecraft:oak_slab" -> "oak";
            case "minecraft:spruce_slab" -> "spruce";
            case "minecraft:birch_slab" -> "birch";
            case "minecraft:jungle_slab" -> "jungle";
            case "minecraft:acacia_slab" -> "acacia";
            default -> "dark_oak";
        };
        return BlockState.of(WOODEN_SLAB)
                .with("wood_type", type)
                .copy(original, "minecraft:vertical_half");
    }
}
