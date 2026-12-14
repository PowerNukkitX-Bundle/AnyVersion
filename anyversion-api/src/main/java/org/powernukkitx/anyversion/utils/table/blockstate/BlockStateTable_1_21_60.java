package org.powernukkitx.anyversion.utils.table.blockstate;

import org.powernukkitx.anyversion.utils.ProtocolVersion;
import org.powernukkitx.anyversion.utils.transformer.blocks._1_21_60.CreakingHeartTransformer;
import org.powernukkitx.anyversion.utils.transformer.blocks._1_21_60.DoorTransformer;
import org.powernukkitx.anyversion.utils.transformer.blocks._1_21_60.FenceGateTransformer;

import static org.powernukkitx.anyversion.utils.definition.BlockStateDefinition.of;

public class BlockStateTable_1_21_60 extends BlockStateTable {

    public BlockStateTable_1_21_60() {
        super(ProtocolVersion.MINECRAFT_PE_1_21_60,
                of("minecraft:acacia_door", new DoorTransformer()),
                of("minecraft:bamboo_door", new DoorTransformer()),
                of("minecraft:birch_door", new DoorTransformer()),
                of("minecraft:cherry_door", new DoorTransformer()),
                of("minecraft:copper_door", new DoorTransformer()),
                of("minecraft:crimson_door", new DoorTransformer()),
                of("minecraft:dark_oak_door", new DoorTransformer()),
                of("minecraft:exposed_copper_door", new DoorTransformer()),
                of("minecraft:iron_door", new DoorTransformer()),
                of("minecraft:jungle_door", new DoorTransformer()),
                of("minecraft:acacia_door", new DoorTransformer()),
                of("minecraft:mangrove_door", new DoorTransformer()),
                of("minecraft:oxidized_copper_door", new DoorTransformer()),
                of("minecraft:pale_oak_door", new DoorTransformer()),
                of("minecraft:spruce_door", new DoorTransformer()),
                of("minecraft:warped_door", new DoorTransformer()),
                of("minecraft:waxed_copper_door", new DoorTransformer()),
                of("minecraft:waxed_exposed_copper_door", new DoorTransformer()),
                of("minecraft:waxed_oxidized_copper_door", new DoorTransformer()),
                of("minecraft:waxed_weathered_copper_door", new DoorTransformer()),
                of("minecraft:weathered_copper_door", new DoorTransformer()),
                of("minecraft:wooden_door", new DoorTransformer()),
                of("minecraft:acacia_fence_gate", new FenceGateTransformer()),
                of("minecraft:bamboo_fence_gate", new FenceGateTransformer()),
                of("minecraft:birch_fence_gate", new FenceGateTransformer()),
                of("minecraft:cherry_fence_gate", new FenceGateTransformer()),
                of("minecraft:crimson_fence_gate", new FenceGateTransformer()),
                of("minecraft:dark_oak_fence_gate", new FenceGateTransformer()),
                of("minecraft:fence_gate", new FenceGateTransformer()),
                of("minecraft:jungle_fence_gate", new FenceGateTransformer()),
                of("minecraft:mangrove_fence_gate", new FenceGateTransformer()),
                of("minecraft:pale_oak_fence_gate", new FenceGateTransformer()),
                of("minecraft:spruce_fence_gate", new FenceGateTransformer()),
                of("minecraft:warped_fence_gate", new FenceGateTransformer()),
                of("minecraft:creaking_heart", new CreakingHeartTransformer())
        );
    }
}
