package org.powernukkitx.anyversion.utils.table.item;

import org.powernukkitx.anyversion.utils.ProtocolVersion;
import org.powernukkitx.anyversion.utils.transformer.items._1_19_80.FenceTransformer;

import static org.powernukkitx.anyversion.utils.definition.ItemDefinition.of;
public class ItemDataTable_1_19_80 extends ItemTable {

    public ItemDataTable_1_19_80() {
        super(ProtocolVersion.MINECRAFT_PE_1_19_80,
                of("minecraft:fence", new FenceTransformer()),
                of("minecraft:log"),
                of("minecraft:log2"),
                of("minecraft:boat"),
                of("minecraft:chest_boat")
        );
    }

}
