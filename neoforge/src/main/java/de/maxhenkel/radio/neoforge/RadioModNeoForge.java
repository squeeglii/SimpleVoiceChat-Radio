package de.maxhenkel.radio.neoforge;

import de.maxhenkel.radio.Radio;
import de.maxhenkel.radio.command.RadioCommands;
import de.maxhenkel.radio.events.LifecycleEvents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.chunk.LevelChunk;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLPaths;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.event.level.ChunkEvent;
import net.neoforged.neoforge.event.server.ServerStoppingEvent;

@Mod(Radio.MODID)
public class RadioModNeoForge {

    public RadioModNeoForge(IEventBus modBus) {
        NeoForge.EVENT_BUS.register(this);

        Radio.finaliseInit(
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
    public void onChunkUnload(ChunkEvent.Unload event) {
        if (event.getLevel() instanceof ServerLevel serverLevel && event.getChunk() instanceof LevelChunk levelChunk) {
            LifecycleEvents.onChunkUnload(serverLevel, levelChunk);
        }
    }

    @SubscribeEvent
    public void onRegisterCommands(RegisterCommandsEvent event) {
        RadioCommands.register(event.getDispatcher(), event.getBuildContext(), event.getCommandSelection());
    }
}
