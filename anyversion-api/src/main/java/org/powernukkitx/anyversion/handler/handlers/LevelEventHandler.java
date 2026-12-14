package org.powernukkitx.anyversion.handler.handlers;

import lombok.extern.slf4j.Slf4j;
import org.cloudburstmc.protocol.bedrock.data.LevelEvent;
import org.cloudburstmc.protocol.bedrock.packet.LevelEventPacket;
import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.handler.PacketHandler;
import org.powernukkitx.anyversion.manager.ProtocolPlayer;
import org.powernukkitx.anyversion.platform.Platform;
import org.powernukkitx.anyversion.registries.Registries;

@Slf4j
public class LevelEventHandler extends PacketHandler<LevelEventPacket> {

    @Override
    public void handle(ProtocolPlayer player, LevelEventPacket packet) {
        if(packet.getType() == LevelEvent.PARTICLE_DESTROY_BLOCK) {
            BlockState origen = Platform.get().blockState(packet.getData());
            BlockState downgraded = Registries.BLOCKSTATE.downgrade(player.getVersion(), origen);
            packet.setData(Registries.BLOCKPALETTE.getRuntimeId(player.getVersion(), downgraded));
        }
    }

}
