package io.github.ialexvoss.sjwclient;

import com.mojang.logging.LogUtils;
import io.github.ialexvoss.sjwclient.pregen.ChunkyHook;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.common.NeoForge;
import org.slf4j.Logger;

@Mod("sjw_client")
public final class SjwClient {
   public static final String MOD_ID = "sjw_client";
   public static final Logger LOG = LogUtils.getLogger();

   public SjwClient(ModContainer container) {
      if (!FMLEnvironment.dist.isClient()) {
         LOG.info("[sjw_client] client mod on a dedicated server: it does nothing here, install it on clients only");
      } else {
         ClientSetup.register(container);
         if (ModList.get().isLoaded("chunky")) {
            NeoForge.EVENT_BUS.addListener(ChunkyHook::onServerStarted);
         }
      }
   }
}
