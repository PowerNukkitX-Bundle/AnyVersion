package org.powernukkitx.anyversion.utils.transformer.blocks._1_21_20;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class AnvilTransformer extends BlockStateTransformer {

    @Override
    public BlockState transform(BlockState original) {
        String type = switch (original.identifier()) {
            case "minecraft:chipped_anvil" -> "slightly_damaged";
            case "minecraft:damaged_anvil" -> "very_damaged";
            default -> "undamaged";
        };
        return BlockState.of("minecraft:anvil")
                .with("damage", type)
                .copy(original, "minecraft:cardinal_direction");
    }
}
