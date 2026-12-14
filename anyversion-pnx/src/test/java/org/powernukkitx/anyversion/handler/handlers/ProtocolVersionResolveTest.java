package org.powernukkitx.anyversion.handler.handlers;

import org.junit.jupiter.api.Test;
import org.powernukkitx.anyversion.manager.ProtocolPlayer;
import org.powernukkitx.anyversion.utils.ProtocolVersion;

import static org.junit.jupiter.api.Assertions.assertSame;

class ProtocolVersionResolveTest {
    @Test
    void keepsTheClientVersionForUniqueProtocols() {
        assertSame(ProtocolVersion.MINECRAFT_PE_1_26_30, ProtocolVersion.resolve(1001, "1.26.30"));
        assertSame(ProtocolVersion.MINECRAFT_PE_1_26_45, ProtocolVersion.resolve(2169, "1.26.45"));
    }

    @Test
    void usesGameVersionToPickBetweenSharedProtocolEntries() {
        assertSame(ProtocolVersion.MINECRAFT_PE_1_26_44, ProtocolVersion.resolve(2168, "1.26.44"));
        assertSame(ProtocolVersion.MINECRAFT_PE_1_26_40, ProtocolVersion.resolve(2168, "1.26.40"));
        assertSame(ProtocolVersion.MINECRAFT_PE_1_26_40, ProtocolVersion.resolve(2168, null));
    }

    @Test
    void protocolPlayerKeepsTheResolvedHotfixVersion() {
        ProtocolPlayer player = new ProtocolPlayer(null, ProtocolVersion.MINECRAFT_PE_1_26_44);
        assertSame(ProtocolVersion.MINECRAFT_PE_1_26_44, player.getVersion());
    }
}
