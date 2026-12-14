package org.powernukkitx.anyversion.utils.table.item;

import org.powernukkitx.anyversion.utils.ProtocolVersion;
import org.powernukkitx.anyversion.utils.transformer.items._1_21_0.*;


import static org.powernukkitx.anyversion.utils.definition.ItemDefinition.of;

public class ItemDataTable_1_21_0 extends ItemTable {

    public ItemDataTable_1_21_0() {
        super(ProtocolVersion.MINECRAFT_PE_1_21_0,
                of("minecraft:stone_block_slab", new StoneBlockSlabTransformer()),
                of("minecraft:coral_block", new CoralBlockTransformer()),
                of("minecraft:double_plant", new DoublePlantTransformer()),
                of("minecraft:tallgrass", new TallgrassTransformer()),
                of("minecraft:lingering_potion", new PotionTransformer()),
                of("minecraft:potion", new PotionTransformer()),
                of("minecraft:splash_potion", new PotionTransformer()),
                of("minecraft:arrow", new PotionTransformer()),
                of("minecraft:enchanted_book", new EnchantmentBookTransformer()),
                of("minecraft:bolt_armor_trim_smithing_template"),
                of("minecraft:breeze_rod"),
                of("minecraft:flow_armor_trim_smithing_template"),
                of("minecraft:flow_pottery_sherd"),
                of("minecraft:guster_banner_pattern"),
                of("minecraft:guster_pottery_sherd"),
                of("minecraft:mace"),
                of("minecraft:music_disc_creator"),
                of("minecraft:music_disc_creator_music_box"),
                of("minecraft:music_disc_precipice"),
                of("minecraft:ominous_bottle"),
                of("minecraft:trial_key"),
                of("minecraft:ominous_trial_key"),
                of("minecraft:scrape_pottery_sherd"),
                of("minecraft:breeze_spawn_egg"),
                of("minecraft:bogged_spawn_egg"),
                of("minecraft:wind_charge"),
                of("minecraft:cherry_sign"),
                of("minecraft:cherry_boat"),
                of("minecraft:cherry_chest_boat"),
                of("minecraft:bamboo_sign"),
                of("minecraft:bamboo_raft"),
                of("minecraft:bamboo_chest_raft")
        );
    }

}
