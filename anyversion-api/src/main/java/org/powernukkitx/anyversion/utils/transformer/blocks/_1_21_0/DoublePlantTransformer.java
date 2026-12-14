package org.powernukkitx.anyversion.utils.transformer.blocks._1_21_0;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class DoublePlantTransformer extends BlockStateTransformer {

    @Override
    public BlockState transform(BlockState original) {
        String type = switch (original.identifier()) {
            case "minecraft:sunflower" -> "sunflower";
            case "minecraft:lilac" -> "syringa";
            case "minecraft:tall_grass" -> "grass";
            case "minecraft:large_fern" -> "fern";
            case "minecraft:rose_bush" -> "rose";
            default -> "paeonia";
        };
        return BlockState.of("minecraft:double_plant")
                .with("double_plant_type", type)
                .copy(original, "upper_block_bit");
    }
}
