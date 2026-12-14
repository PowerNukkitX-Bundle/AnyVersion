package org.powernukkitx.anyversion.utils.transformer.blocks._1_20_70;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class LeavesTransformer extends BlockStateTransformer {

    @Override
    public BlockState transform(BlockState original) {
        String type = switch (original.identifier()) {
            case "minecraft:oak_leaves" -> "oak";
            case "minecraft:spruce_leaves" -> "spruce";
            case "minecraft:birch_leaves" -> "birch";
            default -> "jungle";
        };
        return BlockState.of("minecraft:leaves")
                .with("old_leaf_type", type)
                .copy(original, "persistent_bit", "update_bit");
    }
}
