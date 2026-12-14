package org.powernukkitx.anyversion;

import org.powernukkitx.plugin.PluginBase;
import org.powernukkitx.plugin.PluginManager;
import lombok.Getter;
import org.powernukkitx.anyversion.config.AnyVersionConfig;
import org.powernukkitx.anyversion.handler.handlers.*;
import org.powernukkitx.anyversion.manager.ProtocolManager;
import org.powernukkitx.anyversion.network.RakNetFallback;
import org.powernukkitx.anyversion.platform.Platform;
import org.powernukkitx.anyversion.platform.PnxPlatform;
import org.powernukkitx.anyversion.registries.Registries;
import org.powernukkitx.anyversion.utils.ServerStartedListener;

public class AnyVersion extends PluginBase {

    @Getter
    private static AnyVersion plugin;

    @Getter
    private AnyVersionConfig configuration;

    @Override
    public void onLoad() {
        AnyVersion.plugin = this;
        Platform.install(new PnxPlatform());
        configuration = new AnyVersionConfig();
    }

    @Override
    public void onEnable() {
        PluginManager pluginManager = getServer().getPluginManager();
        pluginManager.registerEvents(new ProtocolManager(), this);
        pluginManager.registerEvents(new ServerStartedListener(), this);
        Registries.init();
        Registries.PACKETHANDLER.register(new InventoryTransactionHandler());
        Registries.PACKETHANDLER.register(new LevelChunkHandler());
        Registries.PACKETHANDLER.register(new StartGameHandler());
        Registries.PACKETHANDLER.register(new ItemRegistryHandler());
        Registries.PACKETHANDLER.register(new ContainerCloseHandler());
        Registries.PACKETHANDLER.register(new ModalFormResponseHandler());
        Registries.PACKETHANDLER.register(new CraftingDataHandler());
        Registries.PACKETHANDLER.register(new TextHandler());
        Registries.PACKETHANDLER.register(new PlayerListHandler());
        Registries.PACKETHANDLER.register(new PlayerSkinHandler());
    }

    @Override
    public void onDisable() {
        RakNetFallback.shutdown();
    }
}
