package org.powernukkitx.anyversion.utils.transformer.blocks._1_20_70;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class DoubleWoodenSlabTransformer extends BlockStateTransformer {

    public static final String DOUBLE_WOODEN_SLAB = "minecraft:double_wooden_slab";

    @Override
    public BlockState transform(BlockState original) {
        String type = switch (original.identifier()) {
            case "minecraft:oak_double_slab" -> "oak";
            case "minecraft:spruce_double_slab" -> "spruce";
            case "minecraft:birch_double_slab" -> "birch";
            case "minecraft:jungle_double_slab" -> "jungle";
            case "minecraft:acacia_double_slab" -> "acacia";
            default -> "dark_oak";
        };
        return BlockState.of(DOUBLE_WOODEN_SLAB)
                .with("wood_type", type)
                .copy(original, "minecraft:vertical_half");
    }
}
