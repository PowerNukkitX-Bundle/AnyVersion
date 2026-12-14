package org.powernukkitx.anyversion.utils.transformer.items;

import java.util.List;

/**
 * Value orders the item transformers turn into legacy damage values. The order is the index the damage maps to,
 * so never sort or insert in the middle.
 *
 * @author xRookieFight
 * @since 2.9.0
 */
public final class LegacyDamage {

    public static final List<String> COLOR = List.of("black", "blue", "brown", "cyan", "gray", "green", "light_blue", "lime", "magenta", "orange", "pink", "purple", "red", "silver", "white", "yellow");
    public static final List<String> WOOD_TYPE = List.of("oak", "spruce", "birch", "jungle", "acacia", "dark_oak", "cherry", "mangrove", "pale_oak", "poplar");
    public static final List<String> CORAL_COLOR = List.of("blue", "pink", "purple", "red", "yellow");
    public static final List<String> DOUBLE_PLANT_TYPE = List.of("sunflower", "syringa", "grass", "fern", "rose", "paeonia", "pitcher_plant");
    public static final List<String> FLOWER_TYPE = List.of("poppy", "orchid", "allium", "houstonia", "tulip_red", "tulip_orange", "tulip_white", "tulip_pink", "oxeye", "cornflower", "lily_of_the_valley");
    public static final List<String> NEW_LEAF_TYPE = List.of("acacia", "dark_oak");
    public static final List<String> OLD_LEAF_TYPE = List.of("oak", "spruce", "birch", "jungle");
    public static final List<String> SAND_STONE_TYPE = List.of("default", "heiroglyphs", "cut", "smooth");
    public static final List<String> SAND_TYPE = List.of("normal", "red");
    public static final List<String> STONE_BRICK_TYPE = List.of("chiseled", "cracked", "default", "mossy", "smooth");
    public static final List<String> STONE_SLAB_TYPE = List.of("smooth_stone", "sandstone", "wood", "cobblestone", "brick", "stone_brick", "quartz", "nether_brick");
    public static final List<String> STONE_SLAB_TYPE_2 = List.of("red_sandstone", "purpur", "prismarine_rough", "prismarine_dark", "prismarine_brick", "mossy_cobblestone", "smooth_sandstone", "red_nether_brick");
    public static final List<String> STONE_SLAB_TYPE_3 = List.of("end_stone_brick", "smooth_red_sandstone", "polished_andesite", "andesite", "diorite", "polished_diorite", "granite", "polished_granite");
    public static final List<String> STONE_SLAB_TYPE_4 = List.of("mossy_stone_brick", "smooth_quartz", "stone", "cut_sandstone", "cut_red_sandstone");
    public static final List<String> STONE_TYPE = List.of("andesite", "andesite_smooth", "diorite", "diorite_smooth", "granite", "granite_smooth", "stone");
    public static final List<String> TALL_GRASS_TYPE = List.of("default", "tall", "fern", "snow");
    public static final List<String> WALL_BLOCK_TYPE = List.of("andesite", "brick", "cobblestone", "diorite", "end_brick", "granite", "mossy_cobblestone", "mossy_stone_brick", "nether_brick", "prismarine", "red_nether_brick", "red_sandstone", "sandstone", "stone_brick");
    public static final List<String> CHISEL_TYPE = List.of("default", "chiseled", "lines", "smooth");
    public static final List<String> SAPLING_TYPE = List.of("acacia", "birch", "dark_oak", "jungle", "oak", "spruce");

    private LegacyDamage() {
    }

    /**
     * The damage for a state value. Throws on values it does not know, like an enum valueOf would.
     */
    public static int of(List<String> values, String value) {
        int index = values.indexOf(value);
        if (index < 0) {
            throw new IllegalArgumentException("Unknown value " + value);
        }
        return index;
    }
}
