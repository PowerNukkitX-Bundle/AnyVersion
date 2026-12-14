package org.powernukkitx.anyversion.platform;

import org.cloudburstmc.protocol.bedrock.BedrockSession;
import org.cloudburstmc.protocol.bedrock.codec.BedrockCodec;
import org.cloudburstmc.protocol.bedrock.data.definitions.BlockDefinition;
import org.cloudburstmc.protocol.bedrock.data.definitions.ItemDefinition;
import org.cloudburstmc.protocol.common.DefinitionRegistry;
import org.cloudburstmc.protocol.common.NamedDefinition;
import org.jetbrains.annotations.Nullable;
import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.manager.ProtocolManager;
import org.powernukkitx.anyversion.manager.ProtocolPlayer;
import org.powernukkitx.anyversion.utils.CloudburstRegistry;
import org.powernukkitx.block.Block;
import org.powernukkitx.network.NetworkConstants;
import org.powernukkitx.registry.Registries;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Hooks the core up to PowerNukkitX registries and networking.
 *
 * @author xRookieFight
 * @since 2.9.0
 */
public class PnxPlatform extends Platform {

    private final Map<Integer, BlockState> states = new ConcurrentHashMap<>();

    @Override
    public BedrockCodec codec() {
        return NetworkConstants.CODEC;
    }

    @Override
    public int blockStateVersion() {
        return NetworkConstants.BLOCK_STATE_VERSION_NO_REVISION;
    }

    @Override
    public DefinitionRegistry<ItemDefinition> itemDefinitions() {
        return CloudburstRegistry.get().getItemDefinitionRegistry();
    }

    @Override
    public DefinitionRegistry<BlockDefinition> blockDefinitions() {
        return CloudburstRegistry.get().getBlockDefinitionRegistry();
    }

    @Override
    public DefinitionRegistry<NamedDefinition> cameraPresetDefinitions() {
        return CloudburstRegistry.get().getNamedDefinitionRegistry();
    }

    @Override
    public @Nullable ProtocolPlayer player(BedrockSession session) {
        return ProtocolManager.get(session);
    }

    @Override
    public @Nullable BlockState blockState(int runtimeId) {
        BlockState cached = states.get(runtimeId);
        if (cached != null) {
            return cached;
        }
        org.powernukkitx.block.BlockState state = Registries.BLOCKSTATE.get(runtimeId);
        if (state == null) {
            return null;
        }
        BlockState converted = convert(state);
        states.put(runtimeId, converted);
        return converted;
    }

    @Override
    public BlockState defaultBlockState(String identifier) {
        // Block.get hands back air for ids it doesn't know, the core relies on that
        return convert(Block.get(identifier).getProperties().getDefaultState());
    }

    @Override
    public int itemRuntimeId(String identifier) {
        return Registries.ITEM_RUNTIMEID.getInt(identifier);
    }

    @Override
    public boolean isCustomItem(String identifier) {
        return Registries.ITEM.getCustomItemDefinition().containsKey(identifier);
    }

    @Override
    public boolean isCustomBlock(String identifier) {
        return Registries.BLOCK.getCustomBlockDefinitionList().stream().anyMatch(definition -> definition.identifier().equals(identifier));
    }

    public static BlockState convert(org.powernukkitx.block.BlockState state) {
        return BlockState.of(state.getIdentifier(), state.getBlockStateTag().getCompound("states"));
    }
}
