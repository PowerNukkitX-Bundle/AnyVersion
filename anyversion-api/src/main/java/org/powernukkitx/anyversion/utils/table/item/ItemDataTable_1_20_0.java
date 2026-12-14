package org.powernukkitx.anyversion.utils.table.item;

import org.powernukkitx.anyversion.utils.ProtocolVersion;
import org.powernukkitx.anyversion.utils.transformer.items._1_20_0.CarpetTransformer;
import org.powernukkitx.anyversion.utils.transformer.items._1_20_0.CoralTransformer;

import static org.powernukkitx.anyversion.utils.definition.ItemDefinition.of;

public class ItemDataTable_1_20_0 extends ItemTable {

    public ItemDataTable_1_20_0() {
        super(ProtocolVersion.MINECRAFT_PE_1_20_0,
                of("minecraft:carpet", new CarpetTransformer()),
                of("minecraft:coral", new CoralTransformer()),
                of("minecraft:angler_pottery_sherd"),
                of("minecraft:archer_pottery_sherd"),
                of("minecraft:arms_up_pottery_sherd"),
                of("minecraft:blade_pottery_sherd"),
                of("minecraft:brewer_pottery_sherd"),
                of("minecraft:brush"),
                of("minecraft:burn_pottery_sherd"),
                of("minecraft:camel_spawn_egg"),
                of("minecraft:danger_pottery_sherd"),
                of("minecraft:explorer_pottery_sherd"),
                of("minecraft:friend_pottery_sherd"),
                of("minecraft:heart_pottery_sherd"),
                of("minecraft:heartbreak_pottery_sherd"),
                of("minecraft:howl_pottery_sherd"),
                of("minecraft:miner_pottery_sherd"),
                of("minecraft:mourner_pottery_sherd"),
                of("minecraft:music_disc_relic"),
                of("minecraft:pitcher_pod"),
                of("minecraft:plenty_pottery_sherd"),
                of("minecraft:prize_pottery_sherd"),
                of("minecraft:sheaf_pottery_sherd"),
                of("minecraft:shelter_pottery_sherd"),
                of("minecraft:skull_pottery_sherd"),
                of("minecraft:sniffer_spawn_egg"),
                of("minecraft:snort_pottery_sherd"),
                of("minecraft:cherry_sign"),
                of("minecraft:torchflower_seeds"),
                of("minecraft:netherite_upgrade_smithing_template"),
                of("minecraft:coast_armor_trim_smithing_template"),
                of("minecraft:dune_armor_trim_smithing_template"),
                of("minecraft:eye_armor_trim_smithing_template"),
                of("minecraft:host_armor_trim_smithing_template"),
                of("minecraft:raiser_armor_trim_smithing_template"),
                of("minecraft:rib_armor_trim_smithing_template"),
                of("minecraft:sentry_armor_trim_smithing_template"),
                of("minecraft:shaper_armor_trim_smithing_template"),
                of("minecraft:silence_armor_trim_smithing_template"),
                of("minecraft:snort_pottery_sherd"),
                of("minecraft:snout_armor_trim_smithing_template"),
                of("minecraft:spire_armor_trim_smithing_template"),
                of("minecraft:tide_armor_trim_smithing_template"),
                of("minecraft:vex_armor_trim_smithing_template"),
                of("minecraft:ward_armor_trim_smithing_template"),
                of("minecraft:wayfinder_armor_trim_smithing_template"),
                of("minecraft:wild_armor_trim_smithing_template")
        );
    }

}
