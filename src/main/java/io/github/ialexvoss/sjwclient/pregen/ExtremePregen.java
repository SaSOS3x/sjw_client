package io.github.ialexvoss.sjwclient.pregen;

import io.github.ialexvoss.sjwclient.SjwClient;
import java.util.function.BooleanSupplier;
import net.minecraft.client.Minecraft;

public final class ExtremePregen {
   private static volatile ExtremePregen.Progress progress;
   private static volatile Runnable canceller;
   private static volatile boolean cancelRequested;

   private ExtremePregen() {
   }

   public static void onProgress(ExtremePregen.Progress p, Runnable cancel, BooleanSupplier running) {
      progress = p;
      canceller = cancel;
      Minecraft mc = Minecraft.getInstance();
      mc.execute(
         () -> {
            if (!cancelRequested
               && mc.level != null
               && mc.getSingleplayerServer() != null
               && !(mc.screen instanceof ExtremePregenScreen)
               && running.getAsBoolean()) {
               mc.setScreen(new ExtremePregenScreen());
               SjwClient.LOG.info("[sjw_client] extreme pre-generation screen opened");
            }
         }
      );
   }

   public static void onComplete() {
      Minecraft mc = Minecraft.getInstance();
      mc.execute(() -> {
         close();
         cancelRequested = false;
      });
   }

   static void cancel() {
      cancelRequested = true;
      Runnable c = canceller;
      if (c != null) {
         c.run();
      }

      close();
   }

   static ExtremePregen.Progress progress() {
      return progress;
   }

   public static boolean hidesWorld() {
      return Minecraft.getInstance().screen instanceof ExtremePregenScreen;
   }

   private static void close() {
      progress = null;
      canceller = null;
      Minecraft mc = Minecraft.getInstance();
      if (mc.screen instanceof ExtremePregenScreen) {
         mc.setScreen(null);
         SjwClient.LOG.info("[sjw_client] extreme pre-generation screen closed");
      }
   }

   public record Progress(long chunks, float percent, double rate, long etaSeconds) {
   }
}
