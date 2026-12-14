package org.powernukkitx.anyversion.utils.transformer.items;

import lombok.RequiredArgsConstructor;
import org.cloudburstmc.protocol.bedrock.data.definitions.BlockDefinition;
import org.cloudburstmc.protocol.bedrock.data.definitions.ItemDefinition;
import org.cloudburstmc.protocol.bedrock.data.definitions.SimpleBlockDefinition;
import org.cloudburstmc.protocol.bedrock.data.definitions.SimpleItemDefinition;
import org.cloudburstmc.protocol.bedrock.data.inventory.ItemData;
import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.platform.Platform;
import org.powernukkitx.anyversion.registries.Registries;
import org.powernukkitx.anyversion.utils.ProtocolVersion;

@RequiredArgsConstructor
public class ItemBlockTransformer extends ItemDataTransformer {

    protected final ProtocolVersion version;

    @Override
    public ItemData transform(ItemData original) {
        Platform platform = Platform.get();
        String identifier = original.getDefinition().getIdentifier();
        BlockDefinition blockDefinition = original.getBlockDefinition();
        BlockState originalBlockState = blockDefinition == null ? null : platform.blockState(blockDefinition.getRuntimeId());
        if(originalBlockState == null) originalBlockState = platform.defaultBlockState(identifier);
        if(originalBlockState == null) {
            if(blockDefinition == null) throw new RuntimeException(identifier + " has no SimpleBlockDefinition!");
            return Registries.ITEM.getOutdated(original);
        }
        BlockState downgraded = Registries.BLOCKSTATE.downgrade(version, originalBlockState, true, Integer.MAX_VALUE);
        if(downgraded.identifier().equals(BlockState.UNKNOWN) || downgraded.identifier().equals("minecraft:info_update")) return Registries.ITEM.getOutdated(original);
        SimpleBlockDefinition downgradedBlockDefinition = new SimpleBlockDefinition(
                downgraded.identifier(),
                Registries.BLOCKPALETTE.getRuntimeId(version, downgraded),
                downgraded.tag(platform.blockStateVersion())
        );
        ItemDefinition originalItemDefinition = original.getDefinition();
        int runtimeId = platform.itemRuntimeId(downgraded.identifier());
        if (runtimeId == -1) {
            runtimeId = originalItemDefinition.getRuntimeId();
        }
        ItemDefinition itemDefinition = new SimpleItemDefinition(downgraded.identifier(), runtimeId, originalItemDefinition.getVersion(), originalItemDefinition.isComponentBased(), originalItemDefinition.getComponentData());
        return ItemData.builder()
                .definition(itemDefinition)
                .damage(original.getDamage())
                .count(original.getCount())
                .tag(original.getTag())
                .canPlace(original.getCanPlace())
                .canBreak(original.getCanBreak())
                .blockingTicks(original.getBlockingTicks())
                .blockDefinition(downgradedBlockDefinition)
                .usingNetId(original.isUsingNetId())
                .netId(original.getNetId())
                .build();
    }
}
