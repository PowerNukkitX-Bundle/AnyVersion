package org.powernukkitx.anyversion.utils.transformer.blocks._1_21_20;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class MonsterEggTransformer extends BlockStateTransformer {

    @Override
    public BlockState transform(BlockState original) {
        String type = switch (original.identifier()) {
            case "minecraft:infested_cobblestone" -> "cobblestone";
            case "minecraft:infested_stone_bricks" -> "stone_brick";
            case "minecraft:infested_mossy_stone_bricks" -> "mossy_stone_brick";
            case "minecraft:infested_cracked_stone_bricks" -> "cracked_stone_brick";
            case "minecraft:infested_chiseled_stone_bricks" -> "chiseled_stone_brick";
            default -> "stone";
        };
        return BlockState.of("minecraft:monster_egg").with("monster_egg_stone_type", type);
    }
}
