package org.powernukkitx.anyversion.utils.transformer.blocks._1_19_80;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class OldLogTransformer extends BlockStateTransformer {

    @Override
    public BlockState transform(BlockState original) {
        String type = switch (original.identifier()) {
            case "minecraft:oak_log" -> "oak";
            case "minecraft:spruce_log" -> "spruce";
            case "minecraft:birch_log" -> "birch";
            default -> "jungle";
        };
        return BlockState.of("minecraft:log")
                .with("old_log_type", type)
                .copy(original, "pillar_axis");
    }
}
