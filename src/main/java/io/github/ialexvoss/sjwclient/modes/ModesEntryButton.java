package io.github.ialexvoss.sjwclient.modes;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.options.OptionsScreen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.neoforged.neoforge.client.event.ScreenEvent.Init.Post;

public final class ModesEntryButton extends Button {
   private static final int W = 80;
   private final Button done;

   private ModesEntryButton(Screen screen, Button done) {
      super(0, 0, 80, 20, Component.translatable("sjw_client.modes.entry"), b -> Minecraft.getInstance().setScreen(new ModesScreen(screen)), DEFAULT_NARRATION);
      this.done = done;
      this.place();
   }

   private void place() {
      int w = Math.min(80, this.done.getX() - 6);
      this.setWidth(w);
      this.setX(this.done.getX() - 4 - w);
      this.setY(this.done.getY());
   }

   public void renderWidget(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
      this.place();
      super.renderWidget(g, mouseX, mouseY, partialTick);
   }

   public static void onScreenInit(Post event) {
      if (event.getScreen() instanceof OptionsScreen) {
         for (GuiEventListener child : event.getListenersList()) {
            if (child instanceof Button b && b.getMessage().equals(CommonComponents.GUI_DONE)) {
               event.addListener(new ModesEntryButton(event.getScreen(), b));
               return;
            }
         }
      }
   }
}
