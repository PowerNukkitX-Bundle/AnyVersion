package org.powernukkitx.anyversion.utils.transformer.blocks;

import org.powernukkitx.anyversion.block.BlockState;

import java.util.List;

public abstract class BlockStateTransformer {

    private static final List<String> COLORS = List.of(
            "black", "blue", "brown", "cyan", "gray", "green", "light_blue", "lime",
            "magenta", "orange", "pink", "purple", "red", "light_gray", "yellow"
    );

    public abstract BlockState transform(BlockState original);

    /**
     * The old 0..3 "direction" value for a "minecraft:cardinal_direction" state.
     */
    protected static int legacyDirection(BlockState state) {
        return switch (state.getString("minecraft:cardinal_direction")) {
            case "west" -> 1;
            case "north" -> 2;
            case "east" -> 3;
            default -> 0;
        };
    }

    /**
     * The old "color" value for ids like "minecraft:light_gray_carpet" with suffix "_carpet". Anything else is white.
     */
    protected static String legacyColor(String identifier, String suffix) {
        return legacyColor(identifier, "minecraft:", suffix);
    }

    protected static String legacyColor(String identifier, String prefix, String suffix) {
        for (String color : COLORS) {
            if (identifier.equals(prefix + color + suffix)) {
                return color.equals("light_gray") ? "silver" : color;
            }
        }
        return "white";
    }

    /**
     * The old 0..5 "facing_direction" value for a face name like "down" or "east".
     */
    protected static int legacyFacing(String face) {
        return switch (face) {
            case "up" -> 1;
            case "north" -> 2;
            case "south" -> 3;
            case "west" -> 4;
            case "east" -> 5;
            default -> 0;
        };
    }
}
