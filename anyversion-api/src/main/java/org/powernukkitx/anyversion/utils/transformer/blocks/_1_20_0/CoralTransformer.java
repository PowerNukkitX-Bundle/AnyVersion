package org.powernukkitx.anyversion.utils.transformer.blocks._1_20_0;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class CoralTransformer extends BlockStateTransformer {

    @Override
    public BlockState transform(BlockState original) {
        boolean dead = original.identifier().startsWith("minecraft:dead_");
        String type = switch (original.identifier().replace("dead_", "")) {
            case "minecraft:fire_coral" -> "red";
            case "minecraft:brain_coral" -> "pink";
            case "minecraft:tube_coral" -> "blue";
            case "minecraft:horn_coral" -> "yellow";
            default -> "purple";
        };
        return BlockState.of("minecraft:coral")
                .with("coral_color", type)
                .with("dead_bit", dead);
    }
}
