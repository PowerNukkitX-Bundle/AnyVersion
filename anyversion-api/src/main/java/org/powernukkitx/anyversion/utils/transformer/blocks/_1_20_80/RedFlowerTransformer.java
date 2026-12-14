package org.powernukkitx.anyversion.utils.transformer.blocks._1_20_80;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class RedFlowerTransformer extends BlockStateTransformer {

    @Override
    public BlockState transform(BlockState original) {
        String type = switch (original.identifier()) {
            case "minecraft:allium" -> "allium";
            case "minecraft:cornflower" -> "cornflower";
            case "minecraft:azure_bluet" -> "houstonia";
            case "minecraft:lily_of_the_valley" -> "lily_of_the_valley";
            case "minecraft:blue_orchid" -> "orchid";
            case "minecraft:oxeye_daisy" -> "oxeye";
            case "minecraft:poppy" -> "poppy";
            case "minecraft:orange_tulip" -> "tulip_orange";
            case "minecraft:pink_tulip" -> "tulip_pink";
            case "minecraft:red_tulip" -> "tulip_red";
            default -> "tulip_white";
        };
        return BlockState.of("minecraft:red_flower").with("flower_type", type);
    }
}
