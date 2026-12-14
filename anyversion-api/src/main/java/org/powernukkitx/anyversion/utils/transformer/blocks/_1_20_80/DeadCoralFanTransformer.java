package org.powernukkitx.anyversion.utils.transformer.blocks._1_20_80;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class DeadCoralFanTransformer extends BlockStateTransformer {

    @Override
    public BlockState transform(BlockState original) {
        String type = switch (original.identifier()) {
            case "minecraft:dead_tube_coral_fan" -> "blue";
            case "minecraft:dead_brain_coral_fan" -> "pink";
            case "minecraft:dead_fire_coral_fan" -> "red";
            case "minecraft:dead_bubble_coral_fan" -> "purple";
            default -> "yellow";
        };
        return BlockState.of("minecraft:coral_fan_dead")
                .with("coral_color", type)
                .copy(original, "coral_fan_direction");
    }
}
