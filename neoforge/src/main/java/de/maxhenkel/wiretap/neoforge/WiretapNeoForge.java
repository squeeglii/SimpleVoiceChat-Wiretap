package de.maxhenkel.wiretap.neoforge;

import de.maxhenkel.wiretap.Wiretap;
import de.maxhenkel.wiretap.command.WiretapCommands;
import de.maxhenkel.wiretap.events.LifecycleEvents;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLPaths;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.server.ServerStoppingEvent;

@Mod(Wiretap.MODID)
public class WiretapNeoForge {

    public WiretapNeoForge(IEventBus modBus) {
        NeoForge.EVENT_BUS.register(this);

        Wiretap.finaliseInit(
                identifier -> FMLPaths.CONFIGDIR.get()
                        .resolve(identifier.getNamespace())
                        .resolve(identifier.getPath())
        );
    }

    @SubscribeEvent
    public void onServerStopping(ServerStoppingEvent event) {
        LifecycleEvents.onServerStopping(event.getServer());
    }

    @SubscribeEvent
    public void onRegisterPayloadHandlers(PlayerEvent.PlayerLoggedOutEvent event) {
        LifecycleEvents.onDisconnect(event.getEntity());
    }

    @SubscribeEvent
    public void onRegisterCommands(RegisterCommandsEvent event) {
        WiretapCommands.register(event.getDispatcher(), event.getBuildContext(), event.getCommandSelection());
    }

}
