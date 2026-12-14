package org.powernukkitx.anyversion.utils.transformer.blocks._1_20_80;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class CoralFanTransformer extends BlockStateTransformer {

    private static final String CORAL_FAN = "minecraft:coral_fan";

    @Override
    public BlockState transform(BlockState original) {
        String type = switch (original.identifier()) {
            case "minecraft:tube_coral_fan" -> "blue";
            case "minecraft:brain_coral_fan" -> "pink";
            case "minecraft:fire_coral_fan" -> "red";
            case "minecraft:bubble_coral_fan" -> "purple";
            default -> "yellow";
        };
        return BlockState.of(CORAL_FAN)
                .with("coral_color", type)
                .copy(original, "coral_fan_direction");
    }
}
