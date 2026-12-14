package org.powernukkitx.anyversion.utils.table.item;

import org.powernukkitx.anyversion.utils.ProtocolVersion;
import org.powernukkitx.anyversion.utils.transformer.items.UnknownItemTransformer;
import org.powernukkitx.anyversion.utils.transformer.items._1_21_0.StoneBlockSlabTransformer;
import org.powernukkitx.anyversion.utils.transformer.items._1_21_20.*;



import static org.powernukkitx.anyversion.utils.definition.ItemDefinition.of;
import static org.powernukkitx.anyversion.utils.transformer.blocks._1_21_20.StoneBrickTransformer.STONEBRICK;
import static org.powernukkitx.anyversion.utils.transformer.blocks._1_21_20.LightBlockTransformer.LIGHT_BLOCK;
import static org.powernukkitx.anyversion.utils.transformer.items._1_21_20.FlowerTransformer.YELLOW_FLOWER;

public class ItemDataTable_1_21_20 extends ItemTable {

    public ItemDataTable_1_21_20() {
        super(ProtocolVersion.MINECRAFT_PE_1_21_20,
                of("minecraft:anvil", new AnvilTransformer()),
                of(YELLOW_FLOWER, new FlowerTransformer()),
                of("minecraft:dirt", new DirtTransformer()),
                of(LIGHT_BLOCK, new UnknownItemTransformer()),
                of("minecraft:monster_egg", new MonsterEggTransformer()),
                of("minecraft:prismarine", new PrismarineTransformer()),
                of("minecraft:quartz_block", new QuartzTransformer()),
                of("minecraft:red_sandstone", new SandstoneTransformer()),
                of("minecraft:sand", new SandTransformer()),
                of("minecraft:sandstone", new SandstoneTransformer()),
                of(STONEBRICK, new StoneBrickTransformer()),
                of("minecraft:double_stone_block_slab", new StoneBlockSlabTransformer()),
                of("minecraft:double_stone_block_slab2", new StoneBlockSlab2Transformer()),
                of("minecraft:double_stone_block_slab3", new StoneBlockSlab3Transformer()),
                of("minecraft:double_stone_block_slab4", new StoneBlockSlab4Transformer()),
                of("minecraft:stone_block_slab2", new StoneBlockSlab2Transformer()),
                of("minecraft:stone_block_slab3", new StoneBlockSlab3Transformer()),
                of("minecraft:stone_block_slab4", new StoneBlockSlab4Transformer())
        );
    }

}
