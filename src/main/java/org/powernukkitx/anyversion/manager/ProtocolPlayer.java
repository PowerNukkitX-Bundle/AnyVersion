package org.powernukkitx.anyversion.manager;

import org.powernukkitx.Player;
import org.cloudburstmc.protocol.bedrock.BedrockSession;
import org.powernukkitx.anyversion.utils.ProtocolVersion;

// keeps the resolved version, not just the protocol number, since 2168 alone can't tell 1.26.40 from 1.26.44
public record ProtocolPlayer(BedrockSession player, ProtocolVersion version, Player nukkitPlayer) {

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

    public ProtocolPlayer withPlayer(Player player) {
        return new ProtocolPlayer(player.getSession(), version, player);
    }
}
