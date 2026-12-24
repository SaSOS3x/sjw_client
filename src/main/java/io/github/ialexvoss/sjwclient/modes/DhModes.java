package io.github.ialexvoss.sjwclient.modes;

import com.seibel.distanthorizons.api.DhApi;
import com.seibel.distanthorizons.api.DhApi.Delayed;
import com.seibel.distanthorizons.api.enums.config.EDhApiHorizontalQuality;
import com.seibel.distanthorizons.api.enums.config.EDhApiVerticalQuality;
import com.seibel.distanthorizons.api.interfaces.config.IDhApiConfigValue;
import com.seibel.distanthorizons.api.interfaces.config.client.IDhApiGraphicsConfig;
import com.seibel.distanthorizons.api.methods.events.abstractEvents.DhApiAfterDhInitEvent;
import com.seibel.distanthorizons.api.methods.events.sharedParameterObjects.DhApiEventParam;
import io.github.ialexvoss.sjwclient.SjwClient;
import io.github.ialexvoss.sjwclient.SjwClientConfig;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.Minecraft;

public final class DhModes {
   private static final String OWNER = "SJW Client";
   private static final int HORIZON_CURVATURE = 100;
   private static final int HORIZON_RADIUS = 160;
   private static final Map<String, Object> ours = new HashMap<>();
   private static final Set<String> warned = new HashSet<>();
   private static boolean overridden;
   private static boolean overrideDetail;
   private static boolean overrideHorizon;

   private DhModes() {
   }

   public static void init() {
      try {
         DhApi.events.bind(DhApiAfterDhInitEvent.class, new DhApiAfterDhInitEvent() {
            public void afterDistantHorizonsInit(DhApiEventParam<Void> param) {
               Minecraft.getInstance().execute(DhModes::applyCurrent);
            }
         });
      } catch (RuntimeException | LinkageError e) {
         SjwClient.LOG.warn("[sjw_client] DH modes: the DH API failed, modes off for this session", e);
      }
   }

   public static boolean isOverridden() {
      return overridden;
   }

   public static void applyCurrent() {
      apply(
         overridden ? overrideDetail : (Boolean)SjwClientConfig.DETAIL_MODE.get(),
         overridden ? overrideHorizon : (Boolean)SjwClientConfig.NATURAL_HORIZON.get()
      );
   }

   public static void apply(boolean detail, boolean horizon) {
      if (Delayed.configs != null) {
         try {
            IDhApiGraphicsConfig g = Delayed.configs.graphics();
            int radiusBefore = (Integer)g.chunkRenderDistance().getValue();
            int curvatureBefore = (Integer)g.earthCurvatureRatio().getValue();
            sync("verticalQuality", g.verticalQuality(), detail, EDhApiVerticalQuality.HIGH);
            sync("horizontalQuality", g.horizontalQuality(), detail, EDhApiHorizontalQuality.HIGH);
            sync("earthCurvatureRatio", g.earthCurvatureRatio(), horizon, 100);
            sync("chunkRenderDistance", g.chunkRenderDistance(), horizon, 160);
            int radius = (Integer)g.chunkRenderDistance().getValue();
            int curvature = (Integer)g.earthCurvatureRatio().getValue();
            if (curvatureBefore == 0 != (curvature == 0) && radius == radiusBefore) {
               Delayed.renderProxy.clearRenderDataCache();
            }

            SjwClient.LOG
               .info(
                  "[sjw_client] DH modes: detail={}, horizon={} -> verticalQuality {}, horizontalQuality {}, radius {}, curvature {}",
                  new Object[]{
                     detail ? "on" : "off", horizon ? "on" : "off", g.verticalQuality().getValue(), g.horizontalQuality().getValue(), radius, curvature
                  }
               );
         } catch (RuntimeException | LinkageError e) {
            SjwClient.LOG.warn("[sjw_client] DH modes: the DH API failed, modes not applied", e);
         }
      }
   }

   private static <T> void sync(String key, IDhApiConfigValue<T> value, boolean on, T target) {
      T api = (T)value.getApiValue();
      boolean mine = api != null && api.equals(ours.get(key));
      if (on) {
         if (target.equals(api)) {
            return;
         }

         if (api != null && !mine) {
            warnForeign(key, api);
         } else if (value.setValue(target, "SJW Client")) {
            ours.put(key, target);
         } else {
            SjwClient.LOG.warn("[sjw_client] DH modes: DH refused {} = {}", key, target);
         }
      } else if (api != null) {
         if (mine) {
            value.clearValue();
            ours.remove(key);
         } else {
            warnForeign(key, api);
         }
      }
   }

   private static void warnForeign(String key, Object api) {
      if (warned.add(key)) {
         SjwClient.LOG.warn("[sjw_client] DH modes: {} is overridden by another mod ({}), left as it is", key, api);
      }
   }

   private static void readProperty() {
      String raw = System.getProperty("sjw_client.modes");
      if (raw != null) {
         boolean detail = false;
         boolean horizon = false;
         boolean known = true;

         for (String token : raw.split(",")) {
            switch (token.trim().toLowerCase(Locale.ROOT)) {
               case "detail":
                  detail = true;
                  break;
               case "horizon":
                  horizon = true;
               case "none":
                  break;
               default:
                  known = false;
            }
         }

         if (!known) {
            SjwClient.LOG.warn("[sjw_client] -Dsjw_client.modes={} is not none, detail, horizon or detail,horizon: the saved modes stay", raw);
         } else {
            overridden = true;
            overrideDetail = detail;
            overrideHorizon = horizon;
            SjwClient.LOG.info("[sjw_client] -Dsjw_client.modes={}: this session's modes come from the property, the saved ones are ignored", raw);
         }
      }
   }

   static {
      readProperty();
   }
}
