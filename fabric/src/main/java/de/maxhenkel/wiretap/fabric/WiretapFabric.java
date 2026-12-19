package de.maxhenkel.wiretap.fabric;

import de.maxhenkel.wiretap.Wiretap;
import de.maxhenkel.wiretap.command.WiretapCommands;
import de.maxhenkel.wiretap.events.LifecycleEvents;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.loader.api.FabricLoader;

public class WiretapFabric implements ModInitializer {

    @Override
    public void onInitialize() {
        ServerLifecycleEvents.SERVER_STOPPING.register(LifecycleEvents::onServerStopping);
        ServerPlayConnectionEvents.DISCONNECT.register(LifecycleEvents::onDisconnect);

        CommandRegistrationCallback.EVENT.register(WiretapCommands::register);

        Wiretap.finaliseInit(
                identifier -> FabricLoader.getInstance().getConfigDir()
                        .resolve(identifier.getNamespace())
                        .resolve(identifier.getPath())
        );
    }

}
