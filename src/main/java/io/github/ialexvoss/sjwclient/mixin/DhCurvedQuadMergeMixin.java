package io.github.ialexvoss.sjwclient.mixin;

import io.github.ialexvoss.sjwclient.SjwClient;
import java.util.concurrent.atomic.AtomicBoolean;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Pseudo
@Mixin(targets = "com.seibel.distanthorizons.core.dataObjects.render.bufferBuilding.BufferQuad", remap = false)
public abstract class DhCurvedQuadMergeMixin {
   @Unique
   private static final int sjw$limit = sjw$readLimit();
   @Unique
   private static final AtomicBoolean sjw$announced = new AtomicBoolean();

   @ModifyConstant(method = "tryMerge", require = 0, constant = @Constant(intValue = 16))
   private int sjw$curvedQuadMax(int dhLimit) {
      if (!sjw$announced.get() && sjw$announced.compareAndSet(false, true)) {
         SjwClient.LOG.info("[sjw_client] DH curved quad merge limit: {} -> {} blocks (curvedQuadMax)", dhLimit, sjw$limit);
      }

      return sjw$limit;
   }

   @Unique
   private static int sjw$readLimit() {
      String raw = System.getProperty("sjw_client.curvedQuadMax");
      if (raw == null) {
         return 128;
      }

      int n;
      try {
         n = Integer.parseInt(raw.trim());
      } catch (NumberFormatException e) {
         SjwClient.LOG.warn("[sjw_client] -Dsjw_client.curvedQuadMax={} is not a number ({}), DH's own limit 16 stays", raw, e.getMessage());
         return 16;
      }

      if (n >= 16 && n <= 2048 && (n & n - 1) == 0) {
         return n;
      }

      SjwClient.LOG.warn("[sjw_client] -Dsjw_client.curvedQuadMax={} is not a power of two from 16 to 2048, DH's own limit 16 stays", n);
      return 16;
   }
}
