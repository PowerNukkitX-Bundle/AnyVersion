package org.powernukkitx.anyversion.utils;

import org.cloudburstmc.protocol.bedrock.codec.v2168.Bedrock_v2168;
import org.cloudburstmc.protocol.bedrock.codec.v2168.Bedrock_v2168_hotfix4;
import org.cloudburstmc.protocol.bedrock.codec.v2169.Bedrock_v2169;
import org.cloudburstmc.protocol.bedrock.codec.v2192.Bedrock_v2192;
import org.cloudburstmc.protocol.bedrock.codec.v2207.Bedrock_v2207;
import org.cloudburstmc.protocol.bedrock.codec.v2225.Bedrock_v2225;
import org.cloudburstmc.protocol.bedrock.codec.v2259.Bedrock_v2259;
import lombok.Getter;
import org.cloudburstmc.protocol.bedrock.codec.BedrockCodec;
import org.cloudburstmc.protocol.bedrock.codec.BedrockCodecHelper;
import org.cloudburstmc.protocol.bedrock.codec.v575.Bedrock_v575;
import org.cloudburstmc.protocol.bedrock.codec.v582.Bedrock_v582;
import org.cloudburstmc.protocol.bedrock.codec.v589.Bedrock_v589;
import org.cloudburstmc.protocol.bedrock.codec.v594.Bedrock_v594;
import org.cloudburstmc.protocol.bedrock.codec.v618.Bedrock_v618;
import org.cloudburstmc.protocol.bedrock.codec.v622.Bedrock_v622;
import org.cloudburstmc.protocol.bedrock.codec.v630.Bedrock_v630;
import org.cloudburstmc.protocol.bedrock.codec.v649.Bedrock_v649;
import org.cloudburstmc.protocol.bedrock.codec.v662.Bedrock_v662;
import org.cloudburstmc.protocol.bedrock.codec.v671.Bedrock_v671;
import org.cloudburstmc.protocol.bedrock.codec.v685.Bedrock_v685;
import org.cloudburstmc.protocol.bedrock.codec.v686.Bedrock_v686;
import org.cloudburstmc.protocol.bedrock.codec.v712.Bedrock_v712;
import org.cloudburstmc.protocol.bedrock.codec.v729.Bedrock_v729;
import org.cloudburstmc.protocol.bedrock.codec.v748.Bedrock_v748;
import org.cloudburstmc.protocol.bedrock.codec.v766.Bedrock_v766;
import org.cloudburstmc.protocol.bedrock.codec.v776.Bedrock_v776;
import org.cloudburstmc.protocol.bedrock.codec.v786.Bedrock_v786;
import org.cloudburstmc.protocol.bedrock.codec.v800.Bedrock_v800;
import org.cloudburstmc.protocol.bedrock.codec.v818.Bedrock_v818;
import org.cloudburstmc.protocol.bedrock.codec.v819.Bedrock_v819;
import org.cloudburstmc.protocol.bedrock.codec.v827.Bedrock_v827;
import org.cloudburstmc.protocol.bedrock.codec.v844.Bedrock_v844;
import org.cloudburstmc.protocol.bedrock.codec.v859.Bedrock_v859;
import org.cloudburstmc.protocol.bedrock.codec.v898.Bedrock_v898;
import org.cloudburstmc.protocol.bedrock.codec.v924.Bedrock_v924;
import org.cloudburstmc.protocol.bedrock.codec.v944.Bedrock_v944;
import org.cloudburstmc.protocol.bedrock.codec.v975.Bedrock_v975;
import org.cloudburstmc.protocol.bedrock.codec.v1001.Bedrock_v1001;
import org.cloudburstmc.protocol.bedrock.data.EncodingSettings;
import org.powernukkitx.anyversion.platform.Platform;

import java.util.Arrays;

public enum ProtocolVersion {
  /*MINECRAFT_PE_1_8(313, Bedrock_v313.CODEC),
    MINECRAFT_PE_1_9(332, Bedrock_v332.CODEC),
    MINECRAFT_PE_1_10(340, Bedrock_v340.CODEC),
    MINECRAFT_PE_1_11(354, Bedrock_v354.CODEC),
    MINECRAFT_PE_1_12(361, Bedrock_v361.CODEC),
    MINECRAFT_PE_1_13(388, Bedrock_v388.CODEC),
    MINECRAFT_PE_1_14_30(389, Bedrock_v389.CODEC),
    MINECRAFT_PE_1_14_60(390, Bedrock_v390.CODEC),
    MINECRAFT_PE_1_16(407, Bedrock_v407.CODEC),
    MINECRAFT_PE_1_16_20(408, Bedrock_v408.CODEC),
    MINECRAFT_PE_1_16_100(419, Bedrock_v419.CODEC),
    MINECRAFT_PE_1_16_200(422, Bedrock_v422.CODEC),
    MINECRAFT_PE_1_16_210(428, Bedrock_v428.CODEC),
    MINECRAFT_PE_1_16_220(431, Bedrock_v431.CODEC),
    MINECRAFT_PE_1_17_0(440, Bedrock_v440.CODEC),
    MINECRAFT_PE_1_17_10(448, Bedrock_v448.CODEC),
    MINECRAFT_PE_1_17_30(465, Bedrock_v465.CODEC),
    MINECRAFT_PE_1_17_40(471, Bedrock_v471.CODEC),
    MINECRAFT_PE_1_18_0(475, Bedrock_v475.CODEC),
    MINECRAFT_PE_1_18_10(486, Bedrock_v486.CODEC),
    MINECRAFT_PE_1_18_30(503, Bedrock_v503.CODEC),
    MINECRAFT_PE_1_19_0(527, Bedrock_v527.CODEC),
    MINECRAFT_PE_1_19_10(534, Bedrock_v534.CODEC),
    MINECRAFT_PE_1_19_20(544, Bedrock_v544.CODEC),
    MINECRAFT_PE_1_19_21(545, Bedrock_v545.CODEC),
    MINECRAFT_PE_1_19_30(554, Bedrock_v554.CODEC),
    MINECRAFT_PE_1_19_40(557, Bedrock_v557.CODEC),
    MINECRAFT_PE_1_19_50(560, Bedrock_v560.CODEC),
    MINECRAFT_PE_1_19_60(567, Bedrock_v567.CODEC),
    MINECRAFT_PE_1_19_63(568, Bedrock_v568.CODEC), */
    MINECRAFT_PE_1_19_70(575, Bedrock_v575.CODEC),
    MINECRAFT_PE_1_19_80(582, Bedrock_v582.CODEC),
    MINECRAFT_PE_1_20_0(589, Bedrock_v589.CODEC),
    MINECRAFT_PE_1_20_10(594, Bedrock_v594.CODEC),
    MINECRAFT_PE_1_20_30(618, Bedrock_v618.CODEC),
    MINECRAFT_PE_1_20_40(622, Bedrock_v622.CODEC),
    MINECRAFT_PE_1_20_50(630, Bedrock_v630.CODEC),
    MINECRAFT_PE_1_20_60(649, Bedrock_v649.CODEC),
    MINECRAFT_PE_1_20_70(662, Bedrock_v662.CODEC),
    MINECRAFT_PE_1_20_80(671, Bedrock_v671.CODEC),
    MINECRAFT_PE_1_21_0(685, Bedrock_v685.CODEC),
    MINECRAFT_PE_1_21_2(686, Bedrock_v686.CODEC),
    MINECRAFT_PE_1_21_20(712, Bedrock_v712.CODEC),
    MINECRAFT_PE_1_21_30(729, Bedrock_v729.CODEC),
    MINECRAFT_PE_1_21_40(748, Bedrock_v748.CODEC),
    MINECRAFT_PE_1_21_50_29(765, Bedrock_v766.CODEC),
    MINECRAFT_PE_1_21_50(766, Bedrock_v766.CODEC),
    MINECRAFT_PE_1_21_60(776, Bedrock_v776.CODEC),
    MINECRAFT_PE_1_21_70(786, Bedrock_v786.CODEC),
    MINECRAFT_PE_1_21_80(800, Bedrock_v800.CODEC),
    MINECRAFT_PE_1_21_90(818, Bedrock_v818.CODEC),
    MINECRAFT_PE_1_21_94(819, Bedrock_v819.CODEC),
    MINECRAFT_PE_1_21_100(827, Bedrock_v827.CODEC),
    MINECRAFT_PE_1_21_110(844, Bedrock_v844.CODEC),
    MINECRAFT_PE_1_21_120(859,Bedrock_v859.CODEC),
    MINECRAFT_PE_1_21_124(860,Bedrock_v859.CODEC),
    MINECRAFT_PE_1_21_130(898, Bedrock_v898.CODEC),
    MINECRAFT_PE_1_26_0(924, Bedrock_v924.CODEC),
    MINECRAFT_PE_1_26_10(944, Bedrock_v944.CODEC),
    MINECRAFT_PE_1_26_20(975, Bedrock_v975.CODEC),
    MINECRAFT_PE_1_26_30(1001, Bedrock_v1001.CODEC),
    MINECRAFT_PE_1_26_40(2168, Bedrock_v2168.CODEC),
    MINECRAFT_PE_1_26_44(2168, Bedrock_v2168_hotfix4.CODEC),
    // 1.26.45 bumped the protocol but kept 1.26.40's packet formats, so only the codec differs.
    MINECRAFT_PE_1_26_45(2169, Bedrock_v2169.CODEC),
    MINECRAFT_PE_1_26_50(2192, Bedrock_v2192.CODEC),
    MINECRAFT_PE_1_26_60(2225, Bedrock_v2225.CODEC),
    MINECRAFT_PE_1_26_70(2259, Bedrock_v2259.CODEC);

    @Getter
    private static final ProtocolVersion[] versions = values();
    private static ProtocolVersion current;

    private final int PROTOCOL;
    private final BedrockCodec CODEC;

    private final BedrockCodecHelper HELPER;

    ProtocolVersion(int protocol, BedrockCodec codec) {
        this.PROTOCOL = protocol;
        this.CODEC = codec;
        this.HELPER = codec.createHelper();
        this.helper().setEncodingSettings(EncodingSettings.CLIENT);
        if (Platform.isInstalled()) {
            applyDefinitions(this.helper());
        }
    }

    /**
     * Pushes the platform's current item, block and camera definitions into every helper, e.g. once the server has
     * registered its custom content.
     */
    public static void refreshDefinitions() {
        for (ProtocolVersion version : versions) {
            applyDefinitions(version.helper());
        }
    }

    private static void applyDefinitions(BedrockCodecHelper helper) {
        Platform platform = Platform.get();
        helper.setItemDefinitions(platform.itemDefinitions());
        helper.setBlockDefinitions(platform.blockDefinitions());
        try {
            helper.setCameraPresetDefinitions(platform.cameraPresetDefinitions());
        } catch (Exception e) {}
    }

    public BedrockCodec codec() {
        return this.CODEC;
    }

    public BedrockCodecHelper helper() {
        return this.HELPER;
    }

    public int protocol() {
        return this.PROTOCOL;
    }

    public String version() {
        return this.CODEC.getMinecraftVersion();
    }

    public static ProtocolVersion getMin() {
        return MINECRAFT_PE_1_20_60;
    }

    public static ProtocolVersion getMax() {
        return versions[versions.length-1];
    }

    /**
     * The entry matching the server's own codec. Falls back to the newest entry until a platform is installed.
     */
    public static ProtocolVersion getCurrent() {
        if (current == null) {
            if (!Platform.isInstalled()) {
                return getMax();
            }
            BedrockCodec codec = Platform.get().codec();
            int serverProtocol = codec.getProtocolVersion();
            current = has(serverProtocol) ? resolve(serverProtocol, codec.getMinecraftVersion()) : getMax();
        }
        return current;
    }

    public static ProtocolVersion get(int protocol) {
        return Arrays.stream(versions).filter(p -> p.protocol() == protocol).findAny().get();
    }

    public static boolean has(int protocol) {
        return Arrays.stream(versions).anyMatch(p -> p.protocol() == protocol);
    }

    /**
     * Finds the entry for a client. Protocol numbers aren't always unique (1.26.40 and its hotfix
     * both use 2168), so the game version from the login chain breaks the tie when we have one.
     * Without it you get the first entry for that protocol, same as {@link #get(int)}.
     */
    public static ProtocolVersion resolve(int protocol, String gameVersion) {
        ProtocolVersion resolved = get(protocol);
        if (gameVersion == null) {
            return resolved;
        }
        final int[] clientVersion = parseVersion(gameVersion);
        // entries are declared oldest first, so the last one not newer than the client wins
        for (ProtocolVersion candidate : versions) {
            if (candidate.protocol() == protocol && Arrays.compare(parseVersion(candidate.version()), clientVersion) <= 0) {
                resolved = candidate;
            }
        }
        return resolved;
    }

    /**
     * major, minor, patch and revision of a game version like "1.26.44". Anything without a dot counts as all zeros.
     */
    private static int[] parseVersion(String version) {
        int[] parts = new int[4];
        if (!version.contains(".")) {
            return parts;
        }
        String[] split = version.split("\\.");
        for (int i = 0; i < parts.length && i < split.length; i++) {
            parts[i] = Integer.parseInt(split[i]);
        }
        return parts;
    }
}
