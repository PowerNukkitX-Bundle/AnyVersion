package org.powernukkitx.anyversion.utils.transformer.blocks._1_21_0;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class CoralBlockTransformer extends BlockStateTransformer {

    public static final String CORAL_BLOCK = "minecraft:coral_block";

    @Override
    public BlockState transform(BlockState original) {
        boolean dead = original.identifier().startsWith("minecraft:dead_");
        String type = switch (original.identifier().replace("dead_", "")) {
            case "minecraft:tube_coral_block" -> "blue";
            case "minecraft:brain_coral_block" -> "pink";
            case "minecraft:bubble_coral_block" -> "purple";
            case "minecraft:fire_coral_block" -> "red";
            default -> "yellow";
        };
        return BlockState.of(CORAL_BLOCK)
                .with("dead_bit", dead)
                .with("coral_color", type);
    }
}
