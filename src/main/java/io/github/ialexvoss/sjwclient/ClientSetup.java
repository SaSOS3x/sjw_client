package io.github.ialexvoss.sjwclient;

import io.github.ialexvoss.sjwclient.modes.DhModes;
import io.github.ialexvoss.sjwclient.modes.ModesEntryButton;
import io.github.ialexvoss.sjwclient.modes.ModesScreen;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.ModList;
import net.neoforged.fml.config.ModConfig.Type;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.common.NeoForge;

final class ClientSetup {
   private ClientSetup() {
   }

   static void register(ModContainer container) {
      container.registerConfig(Type.CLIENT, SjwClientConfig.SPEC);
      container.registerExtensionPoint(IConfigScreenFactory.class, (IConfigScreenFactory)(mod, parent) -> new ModesScreen(parent));
      NeoForge.EVENT_BUS.addListener(ModesEntryButton::onScreenInit);
      if (ModList.get().isLoaded("distanthorizons")) {
         DhModes.init();
      }
   }
}
