package org.powernukkitx.anyversion.platform;

import org.cloudburstmc.protocol.bedrock.BedrockSession;
import org.cloudburstmc.protocol.bedrock.codec.BedrockCodec;
import org.cloudburstmc.protocol.bedrock.data.definitions.BlockDefinition;
import org.cloudburstmc.protocol.bedrock.data.definitions.ItemDefinition;
import org.cloudburstmc.protocol.common.DefinitionRegistry;
import org.cloudburstmc.protocol.common.NamedDefinition;
import org.jetbrains.annotations.Nullable;
import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.manager.ProtocolPlayer;

/**
 * Everything the core needs from the server it runs on. A server adapter installs one before anything
 * touches {@link org.powernukkitx.anyversion.utils.ProtocolVersion}, since the codec helpers read the definitions on class init.
 *
 * @author xRookieFight
 * @since 2.9.0
 */
public abstract class Platform {

    private static Platform instance;

    public static Platform get() {
        if (instance == null) {
            throw new IllegalStateException("No AnyVersion platform installed");
        }
        return instance;
    }

    public static void install(Platform platform) {
        instance = platform;
    }

    public static boolean isInstalled() {
        return instance != null;
    }

    /**
     * The codec the server itself speaks.
     */
    public abstract BedrockCodec codec();

    public abstract int blockStateVersion();

    public abstract DefinitionRegistry<ItemDefinition> itemDefinitions();

    public abstract DefinitionRegistry<BlockDefinition> blockDefinitions();

    public abstract DefinitionRegistry<NamedDefinition> cameraPresetDefinitions();

    /**
     * The registered player for a session, or null when the session has not logged in through AnyVersion.
     */
    public abstract @Nullable ProtocolPlayer player(BedrockSession session);

    /**
     * The state behind a server block runtime id, or null if the server does not know it.
     */
    public abstract @Nullable BlockState blockState(int runtimeId);

    /**
     * The default state of the block with this identifier, or null if it is not a block.
     */
    public abstract @Nullable BlockState defaultBlockState(String identifier);

    /**
     * The server item runtime id for this identifier, or Integer.MAX_VALUE if there is none.
     */
    public abstract int itemRuntimeId(String identifier);

    public abstract boolean isCustomItem(String identifier);

    public abstract boolean isCustomBlock(String identifier);
}
