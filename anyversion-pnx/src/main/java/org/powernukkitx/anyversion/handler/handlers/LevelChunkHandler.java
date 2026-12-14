package org.powernukkitx.anyversion.handler.handlers;

import org.powernukkitx.block.BlockAir;
import org.powernukkitx.level.format.palette.BlockPalette;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import org.cloudburstmc.protocol.bedrock.packet.LevelChunkPacket;
import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.handler.PacketHandler;
import org.powernukkitx.anyversion.manager.ProtocolPlayer;
import org.powernukkitx.anyversion.platform.Platform;
import org.powernukkitx.anyversion.platform.PnxPlatform;
import org.powernukkitx.anyversion.registries.Registries;
import org.powernukkitx.anyversion.utils.BlockStateRuntimeDataDeserializer;
import org.powernukkitx.anyversion.utils.ProtocolVersion;

public class LevelChunkHandler extends PacketHandler<LevelChunkPacket> {

    @Override
    public void handle(ProtocolPlayer player, LevelChunkPacket packet) {
        ByteBuf data = packet.getSerializedChunkData().copy();
        int total = packet.getSubChunksCount();
        ByteBuf modified = Unpooled.buffer();
        ProtocolVersion version = player.getVersion();
        try {
            for (int i = 0; i < total; i++) {
                modified.writeByte(data.readByte());
                short layerCount = data.readByte();
                modified.writeByte(layerCount);
                modified.writeByte(data.readByte());
                for (int l = 0; l < layerCount; l++) {
                    BlockPalette palette = new BlockPalette(BlockAir.STATE);
                    palette.readFromNetwork(data, new BlockStateRuntimeDataDeserializer());
                    palette.writeToNetwork(modified, state -> {
                        BlockState neutral = Platform.get().blockState(state.blockStateHash());
                        if (neutral == null) neutral = PnxPlatform.convert(state);
                        if (state != BlockAir.STATE) neutral = Registries.BLOCKSTATE.downgrade(version, neutral);
                        return Registries.BLOCKPALETTE.getRuntimeId(version, neutral);
                    });
                }
            }
            modified.writeBytes(data, data.readableBytes());
        } finally {
            data.release();
        }
        packet.setSerializedChunkData(modified);
    }
}
