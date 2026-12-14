package org.powernukkitx.anyversion.manager;

import org.cloudburstmc.protocol.bedrock.BedrockSession;
import org.jetbrains.annotations.Nullable;
import org.powernukkitx.anyversion.utils.ProtocolVersion;

/**
 * keeps the resolved version, not just the protocol number, since 2168 alone can't tell 1.26.40 from 1.26.44.
 * The handle is the server's own player object once the player has joined, null before that.
 */
public record ProtocolPlayer(BedrockSession player, ProtocolVersion version, @Nullable Object handle) {

    public ProtocolPlayer(BedrockSession player, ProtocolVersion version) {
        this(player, version, null);
    }

    public ProtocolPlayer(BedrockSession player, int protocol) {
        this(player, ProtocolVersion.get(protocol));
    }

    public int protocol() {
        return version.protocol();
    }

    public ProtocolVersion getVersion() {
        return version;
    }

    public ProtocolPlayer withHandle(BedrockSession session, Object handle) {
        return new ProtocolPlayer(session, version, handle);
    }

    /**
     * The server player as the given type, or null if there is none yet or it is something else.
     */
    public <T> @Nullable T handle(Class<T> type) {
        return type.isInstance(handle) ? type.cast(handle) : null;
    }
}
