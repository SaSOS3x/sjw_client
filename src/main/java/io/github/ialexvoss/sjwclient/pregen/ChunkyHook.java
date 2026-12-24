package io.github.ialexvoss.sjwclient.pregen;

import io.github.ialexvoss.sjwclient.SjwClient;
import net.minecraft.client.server.IntegratedServer;
import net.minecraft.server.MinecraftServer;
import net.neoforged.neoforge.event.server.ServerStartedEvent;
import org.popcraft.chunky.ChunkyProvider;
import org.popcraft.chunky.api.ChunkyAPI;

public final class ChunkyHook {
   private static ChunkyAPI registered;

   private ChunkyHook() {
   }

   public static void onServerStarted(ServerStartedEvent event) {
      MinecraftServer server = event.getServer();
      if (server instanceof IntegratedServer && Boolean.parseBoolean(System.getProperty("sjw_client.extremePregen", "true"))) {
         ChunkyAPI api = ChunkyProvider.get().getApi();
         if (api != registered) {
            registered = api;
            api.onGenerationProgress(
               e -> {
                  if (e.complete()) {
                     ExtremePregen.onComplete();
                  } else if (api.isRunning(e.world())) {
                     long eta = e.hours() * 3600L + e.minutes() * 60L + e.seconds();
                     ExtremePregen.onProgress(
                        new ExtremePregen.Progress(e.chunks(), e.progress(), e.rate(), eta),
                        () -> server.execute(() -> api.cancelTask(e.world())),
                        () -> api.isRunning(e.world())
                     );
                  }
               }
            );
            api.onGenerationComplete(e -> ExtremePregen.onComplete());
            SjwClient.LOG.info("[sjw_client] extreme pre-generation: Chunky tasks in single player cover the game with a progress screen");
         }
      }
   }
}
