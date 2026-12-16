package de.maxhenkel.radio;

import de.maxhenkel.radio.command.RadioCommands;
import de.maxhenkel.radio.events.LifecycleEvents;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerChunkEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.loader.api.FabricLoader;

public class RadioModFabric implements ModInitializer {

    @Override
    public void onInitialize() {
        // Lifecycle
        ServerLifecycleEvents.SERVER_STOPPING.register(LifecycleEvents::onServerStopping);
        ServerChunkEvents.CHUNK_UNLOAD.register(LifecycleEvents::onChunkUnload);

        // Commands
        CommandRegistrationCallback.EVENT.register(RadioCommands::register);

        Radio.finaliseInit(
                identifier -> FabricLoader.getInstance().getConfigDir()
                        .resolve(identifier.getNamespace())
                        .resolve(identifier.getPath())
        );
    }
}
