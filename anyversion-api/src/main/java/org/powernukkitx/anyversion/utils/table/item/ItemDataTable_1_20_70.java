package org.powernukkitx.anyversion.utils.table.item;

import org.powernukkitx.anyversion.utils.ProtocolVersion;
import org.powernukkitx.anyversion.utils.transformer.items._1_20_70.*;


import static org.powernukkitx.anyversion.utils.definition.ItemDefinition.of;

public class ItemDataTable_1_20_70 extends ItemTable {

    public ItemDataTable_1_20_70() {
        super(ProtocolVersion.MINECRAFT_PE_1_20_70,
                of("minecraft:grass", new GrassTransformer()),
                of("minecraft:leaves", new LeavesTransformer()),
                of("minecraft:leaves2", new Leaves2Transformer()),
                of("minecraft:wood", new WoodTransformer()),
                of("minecraft:wooden_slab", new WoodenSlabTransformer())
        );
    }

}
