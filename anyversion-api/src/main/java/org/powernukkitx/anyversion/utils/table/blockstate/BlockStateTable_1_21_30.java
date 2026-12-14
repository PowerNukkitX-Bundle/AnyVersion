package org.powernukkitx.anyversion.utils.table.blockstate;

import org.powernukkitx.anyversion.utils.ProtocolVersion;
import org.powernukkitx.anyversion.utils.transformer.blocks._1_21_30.*;


import static org.powernukkitx.anyversion.utils.definition.BlockStateDefinition.of;

public class BlockStateTable_1_21_30 extends BlockStateTable {

    public BlockStateTable_1_21_30() {
        super(ProtocolVersion.MINECRAFT_PE_1_21_30,
                of("minecraft:prismarine_wall", new CobblestoneWallTransformer()),
                of("minecraft:red_sandstone_wall", new CobblestoneWallTransformer()),
                of("minecraft:mossy_stone_brick_wall", new CobblestoneWallTransformer()),
                of("minecraft:mossy_cobblestone_wall", new CobblestoneWallTransformer()),
                of("minecraft:sandstone_wall", new CobblestoneWallTransformer()),
                of("minecraft:nether_brick_wall", new CobblestoneWallTransformer()),
                of("minecraft:granite_wall", new CobblestoneWallTransformer()),
                of("minecraft:red_nether_brick_wall", new CobblestoneWallTransformer()),
                of("minecraft:stone_brick_wall", new CobblestoneWallTransformer()),
                of("minecraft:end_stone_brick_wall", new CobblestoneWallTransformer()),
                of("minecraft:brick_wall", new CobblestoneWallTransformer()),
                of("minecraft:andesite_wall", new CobblestoneWallTransformer()),
                of("minecraft:diorite_wall", new CobblestoneWallTransformer()),
                //Torches: COROX you forgot to fix them in b44b00125b89b5ea62934e0dec2b742808035cdf. ToDo: Replace those IDs to BlockID.**** once implemented. Shame on you Corox!
//                of("minecraft:colored_torch_purple", new ColoredTorchBpTransformer()),
//                of("minecraft:colored_torch_blue", new ColoredTorchBpTransformer()),
//                of("minecraft:colored_torch_red", new ColoredTorchRgTransformer()),
//                of("minecraft:colored_torch_green", new ColoredTorchRgTransformer()),
                //End of shaming corox
                of("minecraft:purpur_block", new PurpurTransformer()),
                of("minecraft:purpur_pillar", new PurpurTransformer()),
                of("minecraft:sponge", new SpongeTransformer()),
                of("minecraft:wet_sponge", new SpongeTransformer()),
                of("minecraft:structure_void", new StructureVoidTransformer()),
                of("minecraft:tnt", new TNTTransformer())
                //Corox.. shame on you.. AGAIN
//                of("minecraft:underwater_tnt", new TNTTransformer())
                );
    }
}
