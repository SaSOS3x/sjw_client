package io.github.ialexvoss.sjwclient.modes;

import io.github.ialexvoss.sjwclient.SjwClientConfig;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.common.ModConfigSpec.BooleanValue;

public final class ModesScreen extends Screen {
   private static final int W = 320;
   private final Screen parent;
   private final boolean dh = ModList.get().isLoaded("distanthorizons");

   public ModesScreen(Screen parent) {
      super(Component.translatable("sjw_client.modes.title"));
      this.parent = parent;
   }

   private int top() {
      return Math.max(8, this.height / 2 - 92);
   }

   protected void init() {
      int y = this.top();
      this.addMode("sjw_client.modes.detail", SjwClientConfig.DETAIL_MODE, y + 16);
      this.addMode("sjw_client.modes.horizon", SjwClientConfig.NATURAL_HORIZON, y + 70);
      this.addRenderableWidget(Button.builder(CommonComponents.GUI_DONE, b -> this.onClose()).bounds(this.width / 2 - 100, y + 164, 200, 20).build());
   }

   private void addMode(String key, BooleanValue value, int y) {
      Button button = Button.builder(label(key, (Boolean)value.get()), b -> {
         value.set(!(Boolean)value.get());
         value.save();
         b.setMessage(label(key, (Boolean)value.get()));
         DhModes.applyCurrent();
      }).bounds(this.width / 2 - 160, y, 320, 20).build();
      button.active = this.dh;
      this.addRenderableWidget(button);
   }

   private static Component label(String key, boolean on) {
      return Component.translatable(key, new Object[]{Component.translatable(on ? "sjw_client.modes.on" : "sjw_client.modes.off")});
   }

   public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
      super.render(g, mouseX, mouseY, partialTick);
      int y = this.top();
      g.drawCenteredString(this.font, this.title, this.width / 2, y, 16777215);
      this.lines(g, "sjw_client.modes.detail.note", y + 40, 8952234);
      this.lines(g, "sjw_client.modes.horizon.note", y + 94, 8952234);
      if (!this.dh) {
         this.lines(g, "sjw_client.modes.no_dh", y + 132, 16744576);
      } else if (DhModes.isOverridden()) {
         this.lines(g, "sjw_client.modes.property", y + 132, 16764006);
      }
   }

   private void lines(GuiGraphics g, String key, int y, int color) {
      for (FormattedCharSequence line : this.font.split(Component.translatable(key), 320)) {
         g.drawCenteredString(this.font, line, this.width / 2, y, color);
         y += 10;
      }
   }

   public void onClose() {
      this.minecraft.setScreen(this.parent);
   }
}
