package org.powernukkitx.anyversion.utils.transformer.blocks._1_21_60;

import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.utils.transformer.blocks.BlockStateTransformer;

public class CreakingHeartTransformer extends BlockStateTransformer {

    @Override
    public BlockState transform(BlockState original) {
        return BlockState.of("minecraft:creaking_heart")
                .with("active", !original.getString("creaking_heart_state").equals("uprooted"))
                .copy(original, "pillar_axis", "natural");
    }
}
