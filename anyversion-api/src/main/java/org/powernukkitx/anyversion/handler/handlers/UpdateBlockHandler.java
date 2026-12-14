package org.powernukkitx.anyversion.handler.handlers;

import org.cloudburstmc.protocol.bedrock.data.definitions.BlockDefinition;
import org.cloudburstmc.protocol.bedrock.data.definitions.SimpleBlockDefinition;
import org.cloudburstmc.protocol.bedrock.packet.UpdateBlockPacket;
import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.handler.PacketHandler;
import org.powernukkitx.anyversion.manager.ProtocolPlayer;
import org.powernukkitx.anyversion.platform.Platform;
import org.powernukkitx.anyversion.registries.Registries;

public class UpdateBlockHandler extends PacketHandler<UpdateBlockPacket> {

    @Override
    public void handle(ProtocolPlayer player, UpdateBlockPacket packet) {
        BlockState current = Platform.get().blockState(packet.getDefinition().getRuntimeId());
        BlockState downgraded = Registries.BLOCKSTATE.downgrade(player.getVersion(), current);
        BlockDefinition blockDefinition = new SimpleBlockDefinition(
                downgraded.identifier(),
                Registries.BLOCKPALETTE.getRuntimeId(player.getVersion(), downgraded),
                downgraded.tag(Platform.get().blockStateVersion())
        );
        packet.setDefinition(blockDefinition);
    }

}
