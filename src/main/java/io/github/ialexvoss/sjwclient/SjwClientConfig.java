package io.github.ialexvoss.sjwclient;

import net.neoforged.neoforge.common.ModConfigSpec;
import net.neoforged.neoforge.common.ModConfigSpec.BooleanValue;
import net.neoforged.neoforge.common.ModConfigSpec.Builder;

/** Client settings of the Distant Horizons / Chunky client module (sjw_client 0.9.0). */
public final class SjwClientConfig {
   public static final ModConfigSpec SPEC;
   public static final BooleanValue DETAIL_MODE;
   public static final BooleanValue NATURAL_HORIZON;

   private SjwClientConfig() {
   }

   static {
      Builder b = new Builder();
      DETAIL_MODE = b.comment(
            new String[]{
               "Increased detail: LOD vertical quality HIGH and horizontal quality HIGH (Distant Horizons only).",
               "Costs FPS and video memory, meant for powerful graphics cards."
            }
         )
         .define("detailMode", false);
      NATURAL_HORIZON = b.comment(
            new String[]{
               "Natural horizon: earth curvature 100 and LOD render radius 160 (Distant Horizons only).", "Off keeps the values of DistantHorizons.toml."
            }
         )
         .define("naturalHorizon", false);
      SPEC = b.build();
   }
}
