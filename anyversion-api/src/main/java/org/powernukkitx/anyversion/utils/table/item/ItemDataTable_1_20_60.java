package org.powernukkitx.anyversion.utils.table.item;

import org.powernukkitx.anyversion.utils.ProtocolVersion;
import org.powernukkitx.anyversion.utils.transformer.items._1_20_60.HardStainedGlassTransformer;
import org.powernukkitx.anyversion.utils.transformer.items._1_20_60.ScuteTransformer;

import static org.powernukkitx.anyversion.utils.definition.ItemDefinition.of;

public class ItemDataTable_1_20_60 extends ItemTable {

    public ItemDataTable_1_20_60() {
        super(ProtocolVersion.MINECRAFT_PE_1_20_60,
                of("minecraft:turtle_scute", new ScuteTransformer()),
                of("minecraft:hard_stained_glass", new HardStainedGlassTransformer()),
                of("minecraft:hard_stained_glass_pane", new HardStainedGlassTransformer())
        );
    }

}
