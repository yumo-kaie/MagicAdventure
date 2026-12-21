package dev.magicadventure;

import com.mojang.logging.LogUtils;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.event.server.ServerStartedEvent;
import org.slf4j.Logger;

/** P10-B1 engineering fixture only; no permanent data or gameplay business. */
@Mod(MagicAdventure.MOD_ID)
public final class MagicAdventure {
    public static final String MOD_ID = "magicadventure";
    private static final Logger LOGGER = LogUtils.getLogger();
    private final String version;

    public MagicAdventure(IEventBus modBus, ModContainer container) {
        version = container.getModInfo().getVersion().toString();
        modBus.addListener(this::commonSetup);
        NeoForge.EVENT_BUS.addListener(this::registerCommands);
        NeoForge.EVENT_BUS.addListener(this::serverStarted);
        LOGGER.info("[MagicAdventure][PV-001] ENTRY_REGISTERED id={} version={}", MOD_ID, version);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> LOGGER.info("[MagicAdventure][PV-001] COMMON_SETUP_COMPLETED version={}", version));
    }

    private void registerCommands(RegisterCommandsEvent event) {
        event.getDispatcher().register(Commands.literal("magicadventure_probe")
                .requires(source -> source.hasPermission(2))
                .executes(context -> {
                    String report = "MagicAdventure " + version + " | PV-001 engineering fixture | logicalServer=true";
                    context.getSource().sendSuccess(() -> Component.literal(report), false);
                    LOGGER.info("[MagicAdventure][PV-001] PROBE_EXECUTED version={} logicalServer=true", version);
                    return 1;
                }));
    }

    private void serverStarted(ServerStartedEvent event) {
        LOGGER.info("[MagicAdventure][PV-001] SERVER_STARTED dedicated={} version={}",
                event.getServer().isDedicatedServer(), version);
    }
}
