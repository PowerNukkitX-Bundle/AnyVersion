package org.powernukkitx.anyversion.registries.registries;

import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectArraySet;
import lombok.extern.slf4j.Slf4j;
import org.cloudburstmc.nbt.NbtMap;
import org.cloudburstmc.protocol.bedrock.data.definitions.BlockDefinition;
import org.cloudburstmc.protocol.bedrock.data.definitions.SimpleBlockDefinition;
import org.cloudburstmc.protocol.bedrock.data.definitions.SimpleItemDefinition;
import org.cloudburstmc.protocol.bedrock.data.inventory.ItemData;
import org.cloudburstmc.protocol.bedrock.data.inventory.ItemVersion;
import org.powernukkitx.anyversion.block.BlockState;
import org.powernukkitx.anyversion.platform.Platform;
import org.powernukkitx.anyversion.registries.Registries;
import org.powernukkitx.anyversion.utils.ProtocolVersion;
import org.powernukkitx.anyversion.utils.definition.ItemDefinition;
import org.powernukkitx.anyversion.utils.table.item.*;

import org.powernukkitx.anyversion.utils.transformer.items.ItemBlockTransformer;
import org.powernukkitx.anyversion.utils.transformer.items.ItemDataTransformer;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;

import static org.powernukkitx.anyversion.utils.definition.ItemDefinition.of;

@Slf4j
public class ItemRegistry extends Registry {

    private static final String AIR = "minecraft:air";
    private static final BlockState AIR_STATE = BlockState.of(AIR);

    private final ObjectArraySet<ItemTable> TABLES = new ObjectArraySet<>();

    public ObjectArraySet<ItemTable> getTables() {
        return TABLES;
    }

    @Override
    public void init() {
        TABLES.add(new ItemDataTable_1_26_70());
        TABLES.add(new ItemDataTable_1_26_50());
        TABLES.add(new ItemDataTable_1_26_30());
        TABLES.add(new ItemDataTable_1_21_130());
        TABLES.add(new ItemDataTable_1_21_110());
        TABLES.add(new ItemDataTable_1_21_90());
        TABLES.add(new ItemDataTable_1_21_70());
        TABLES.add(new ItemDataTable_1_21_50());
        TABLES.add(new ItemDataTable_1_21_40());
        TABLES.add(new ItemDataTable_1_21_30());
        TABLES.add(new ItemDataTable_1_21_20());
        TABLES.add(new ItemDataTable_1_21_0());
        TABLES.add(new ItemDataTable_1_20_80());
        TABLES.add(new ItemDataTable_1_20_70());
        TABLES.add(new ItemDataTable_1_20_60());
        TABLES.add(new ItemDataTable_1_20_50());
        TABLES.add(new ItemDataTable_1_20_30());
        TABLES.add(new ItemDataTable_1_20_10());
        TABLES.add(new ItemDataTable_1_20_0());
        TABLES.add(new ItemDataTable_1_19_80());
    }

    public ItemData downgrade(ProtocolVersion version, ItemData data) {
        return downgrade(version, data, AIR_STATE, new HashMap<>());
    }

    public ItemData downgrade(ProtocolVersion version, ItemData data, BlockState state, HashMap<Integer, ObjectArrayList<Class<? extends ItemDataTransformer>>> usedDefinitions) {
        Platform platform = Platform.get();
        String itemIdentifier = data.getDefinition().getIdentifier();
        if(itemIdentifier.equalsIgnoreCase("minecraft:barrier")) {
            return data;
        }
        if(platform.isCustomItem(itemIdentifier) || platform.isCustomBlock(itemIdentifier)) {
            return data;
        }
        SimpleItemDefinition stateDefinition = (SimpleItemDefinition) data.getDefinition();
        BlockDefinition blockDefinition = data.getBlockDefinition();
        SimpleBlockDefinition simpleBlockDefinition = blockDefinition instanceof SimpleBlockDefinition definition ? definition : null;
        BlockState blockState = state;
        if(usedDefinitions.isEmpty()) {
            if(blockState.identifier().equals(AIR)) {
                if (blockDefinition != null) {
                    blockState = platform.blockState(blockDefinition.getRuntimeId());
                }
                if (blockState == null || blockState.identifier().equals(AIR)) {
                    BlockState defaultState = platform.defaultBlockState(stateDefinition.getIdentifier());
                    if (defaultState != null && !defaultState.identifier().equals(AIR)) {
                        blockState = defaultState;
                    }
                }
                if (blockState == null) {
                    blockState = AIR_STATE;
                }
                if (!blockState.identifier().equals(AIR)) {
                    simpleBlockDefinition = definitionOf(blockState);
                }
            } else simpleBlockDefinition = definitionOf(blockState);
        }
        data = ItemData.builder()
                .definition(stateDefinition)
                .damage(data.getDamage())
                .count(data.getCount())
                .tag(data.getTag())
                .canPlace(data.getCanPlace())
                .canBreak(data.getCanBreak())
                .blockingTicks(data.getBlockingTicks())
                .blockDefinition(simpleBlockDefinition)
                .usingNetId(data.isUsingNetId())
                .netId(data.getNetId())
                .build();
        if(!blockState.identifier().equals(AIR)) data = new ItemBlockTransformer(version).transform(data);
        ItemDefinition definition = of(data);
        ObjectArrayList<ItemTable> tables = new ObjectArrayList<>();
        for(ItemTable table : TABLES) {
            var optresult = table.getContent().stream().filter(definition::equals).findFirst();
            if(optresult.isPresent()) {
                tables.add(table);
            }
        }
        final String identifier = data.getDefinition().getIdentifier();

        tables.sort(Comparator.comparingInt(o -> o.getVersion().protocol()));
        for(ItemTable table : tables.reversed()) {
            int prot = table.getVersion().protocol();
            if(prot > version.protocol()) {
                if(!usedDefinitions.containsKey(version.protocol())) usedDefinitions.put(version.protocol(), new ObjectArrayList<>());
                List<ItemDefinition> definitions = new ArrayList<>(table.getContent().stream().filter(def -> definition.equals(def) && !usedDefinitions.getOrDefault(version.protocol(), new ObjectArrayList<>()).contains(def.getDowngrade().getClass())).toList());
                if(definitions.isEmpty()) definitions.add(definition);
                for(ItemDefinition itemDefinition : definitions) {
                    usedDefinitions.get(version.protocol()).add(itemDefinition.getDowngrade().getClass());
                    try {
                        data = itemDefinition.getDowngrade().transform(data);
                    } catch (Exception e){}
                }
            }
        }
        if(!identifier.equals(data.getDefinition().getIdentifier())) {
            data = downgrade(version, data, blockState, usedDefinitions);
        }

        if(version.protocol() < ProtocolVersion.MINECRAFT_PE_1_19_80.protocol()) {
            if(!blockState.identifier().equals(AIR)) {
                SimpleBlockDefinition dataBlockDefinition = (SimpleBlockDefinition) data.getBlockDefinition();
                data = ItemData.builder()
                        .definition(data.getDefinition())
                        .damage(data.getDamage())
                        .count(data.getCount())
                        .tag(data.getTag())
                        .canPlace(data.getCanPlace())
                        .canBreak(data.getCanBreak())
                        .blockingTicks(data.getBlockingTicks())
                        .blockDefinition(new SimpleBlockDefinition(dataBlockDefinition.getIdentifier(), Registries.BLOCKPALETTE.getRuntimeId(version, Registries.BLOCKSTATE.downgrade(version, blockState)), dataBlockDefinition.getState()))
                        .usingNetId(data.isUsingNetId())
                        .netId(data.getNetId())
                        .build();
            }
        }

        return data;
    }

    public ItemData getOutdated(ItemData original) {
        SimpleItemDefinition itemDefinition = new SimpleItemDefinition("minecraft:barrier", Platform.get().itemRuntimeId("minecraft:barrier"), ItemVersion.NONE, false, NbtMap.EMPTY);
        NbtMap nbtData = NbtMap.builder()
                .putInt("RepairCost", 0)
                .putCompound("display", NbtMap.builder().putString("Name", "§c%updateScreen.title: " + original.getDefinition().getIdentifier()).build())
                .build();
        NbtMap state = NbtMap.builder()
                .putString("name", "minecraft:barrier")
                .putCompound("states", NbtMap.EMPTY)
                .putInt("version",18155264)
                .build();
        SimpleBlockDefinition blockDefinition = new SimpleBlockDefinition("minecraft:barrier", BlockState.of("minecraft:barrier").hash(), state);
        return ItemData.builder()
                .definition(itemDefinition)
                .damage(0)
                .count(1)
                .tag(nbtData)
                .canPlace()
                .canBreak()
                .blockingTicks(0)
                .blockDefinition(blockDefinition)
                .usingNetId(original.isUsingNetId())
                .netId(original.getNetId())
                .build();
    }

    private static SimpleBlockDefinition definitionOf(BlockState state) {
        return new SimpleBlockDefinition(state.identifier(), state.hash(), state.tag(Platform.get().blockStateVersion()));
    }

}
