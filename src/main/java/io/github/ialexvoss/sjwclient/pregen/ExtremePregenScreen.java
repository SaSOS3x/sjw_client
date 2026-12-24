package io.github.ialexvoss.sjwclient.pregen;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class ExtremePregenScreen extends Screen {
   private static final int FPS = 10;

   ExtremePregenScreen() {
      super(Component.translatable("sjw_client.pregen.title"));
   }

   protected void init() {
      this.minecraft.getWindow().setFramerateLimit(10);
      this.addRenderableWidget(
         Button.builder(Component.translatable("sjw_client.pregen.cancel"), b -> ExtremePregen.cancel())
            .bounds(this.width / 2 - 100, this.height / 2 + 40, 200, 20)
            .build()
      );
   }

   public void renderBackground(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
      g.fill(0, 0, this.width, this.height, -15723496);
   }

   public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
      super.render(g, mouseX, mouseY, partialTick);
      int x = this.width / 2;
      int y = this.height / 2 - 50;
      g.drawCenteredString(this.font, this.title, x, y, 16777215);
      ExtremePregen.Progress p = ExtremePregen.progress();
      if (p != null) {
         g.drawCenteredString(
            this.font, Component.translatable("sjw_client.pregen.progress", new Object[]{p.chunks(), String.format("%.1f", p.percent())}), x, y + 20, 14540253
         );
         g.drawCenteredString(
            this.font,
            Component.translatable(
               "sjw_client.pregen.rate",
               new Object[]{
                  String.format("%.0f", p.rate()), String.format("%d:%02d:%02d", p.etaSeconds() / 3600L, p.etaSeconds() / 60L % 60L, p.etaSeconds() % 60L)
               }
            ),
            x,
            y + 34,
            14540253
         );
         int barX = x - 100;
         g.fill(barX, y + 50, barX + 200, y + 56, -13617088);
         g.fill(barX, y + 50, barX + (int)(2.0F * Math.min(100.0F, p.percent())), y + 56, -11751600);
      }

      g.drawCenteredString(this.font, Component.translatable("sjw_client.pregen.hint"), x, y + 70, 8952234);
   }

   public boolean isPauseScreen() {
      return false;
   }

   public boolean shouldCloseOnEsc() {
      return false;
   }

   public void removed() {
      this.minecraft.getWindow().setFramerateLimit((Integer)this.minecraft.options.framerateLimit().get());
   }
}
