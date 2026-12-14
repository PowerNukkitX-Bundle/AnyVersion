package org.powernukkitx.anyversion.utils.table.blockstate;

import org.powernukkitx.anyversion.utils.ProtocolVersion;
import org.powernukkitx.anyversion.utils.transformer.blocks._1_20_60.HardStainedGlassPaneTransformer;
import org.powernukkitx.anyversion.utils.transformer.blocks._1_20_60.HardStainedGlassTransformer;

import static org.powernukkitx.anyversion.utils.definition.BlockStateDefinition.of;

public class BlockStateTable_1_20_60 extends BlockStateTable {

    public BlockStateTable_1_20_60() {
        super(ProtocolVersion.MINECRAFT_PE_1_20_60,
                of("minecraft:hard_black_stained_glass", new HardStainedGlassTransformer()),
                of("minecraft:hard_blue_stained_glass", new HardStainedGlassTransformer()),
                of("minecraft:hard_brown_stained_glass", new HardStainedGlassTransformer()),
                of("minecraft:hard_cyan_stained_glass", new HardStainedGlassTransformer()),
                of("minecraft:hard_gray_stained_glass", new HardStainedGlassTransformer()),
                of("minecraft:hard_green_stained_glass", new HardStainedGlassTransformer()),
                of("minecraft:hard_light_blue_stained_glass", new HardStainedGlassTransformer()),
                of("minecraft:hard_lime_stained_glass", new HardStainedGlassTransformer()),
                of("minecraft:hard_magenta_stained_glass", new HardStainedGlassTransformer()),
                of("minecraft:hard_orange_stained_glass", new HardStainedGlassTransformer()),
                of("minecraft:hard_pink_stained_glass", new HardStainedGlassTransformer()),
                of("minecraft:hard_purple_stained_glass", new HardStainedGlassTransformer()),
                of("minecraft:hard_red_stained_glass", new HardStainedGlassTransformer()),
                of("minecraft:hard_light_gray_stained_glass", new HardStainedGlassTransformer()),
                of("minecraft:hard_yellow_stained_glass", new HardStainedGlassTransformer()),
                of("minecraft:hard_white_stained_glass", new HardStainedGlassTransformer()),
                of("minecraft:hard_black_stained_glass_pane", new HardStainedGlassPaneTransformer()),
                of("minecraft:hard_blue_stained_glass_pane", new HardStainedGlassPaneTransformer()),
                of("minecraft:hard_brown_stained_glass_pane", new HardStainedGlassPaneTransformer()),
                of("minecraft:hard_cyan_stained_glass_pane", new HardStainedGlassPaneTransformer()),
                of("minecraft:hard_gray_stained_glass_pane", new HardStainedGlassPaneTransformer()),
                of("minecraft:hard_green_stained_glass_pane", new HardStainedGlassPaneTransformer()),
                of("minecraft:hard_light_blue_stained_glass_pane", new HardStainedGlassPaneTransformer()),
                of("minecraft:hard_lime_stained_glass_pane", new HardStainedGlassPaneTransformer()),
                of("minecraft:hard_magenta_stained_glass_pane", new HardStainedGlassPaneTransformer()),
                of("minecraft:hard_orange_stained_glass_pane", new HardStainedGlassPaneTransformer()),
                of("minecraft:hard_pink_stained_glass_pane", new HardStainedGlassPaneTransformer()),
                of("minecraft:hard_purple_stained_glass_pane", new HardStainedGlassPaneTransformer()),
                of("minecraft:hard_red_stained_glass_pane", new HardStainedGlassPaneTransformer()),
                of("minecraft:hard_light_gray_stained_glass_pane", new HardStainedGlassPaneTransformer()),
                of("minecraft:hard_yellow_stained_glass_pane", new HardStainedGlassPaneTransformer()),
                of("minecraft:hard_white_stained_glass_pane", new HardStainedGlassPaneTransformer())
        );
    }
}
