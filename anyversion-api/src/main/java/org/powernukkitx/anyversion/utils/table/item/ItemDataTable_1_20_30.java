package org.powernukkitx.anyversion.utils.table.item;

import org.powernukkitx.anyversion.utils.ProtocolVersion;
import org.powernukkitx.anyversion.utils.transformer.items._1_20_30.ConcretePowderTransformer;
import org.powernukkitx.anyversion.utils.transformer.items._1_20_30.StainedGlassPaneTransformer;
import org.powernukkitx.anyversion.utils.transformer.items._1_20_30.StainedGlassTransformer;
import org.powernukkitx.anyversion.utils.transformer.items._1_20_30.TerracottaTransformer;

import static org.powernukkitx.anyversion.utils.definition.ItemDefinition.of;

public class ItemDataTable_1_20_30 extends ItemTable {

    public ItemDataTable_1_20_30() {
        super(ProtocolVersion.MINECRAFT_PE_1_20_30,
                of("minecraft:concrete_powder", new ConcretePowderTransformer()),
                of("minecraft:stained_hardened_clay", new TerracottaTransformer()),
                of("minecraft:stained_glass", new StainedGlassTransformer()),
                of("minecraft:stained_glass_pane", new StainedGlassPaneTransformer())
        );
    }

}
