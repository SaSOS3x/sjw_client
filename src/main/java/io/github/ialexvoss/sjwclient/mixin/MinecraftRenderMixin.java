package io.github.ialexvoss.sjwclient.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import io.github.ialexvoss.sjwclient.pregen.ExtremePregen;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Minecraft.class)
public abstract class MinecraftRenderMixin {
   @WrapOperation(
      method = "runTick",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/GameRenderer;render(Lnet/minecraft/client/DeltaTracker;Z)V")
   )
   private void sjw$hideWorldWhilePregen(GameRenderer renderer, DeltaTracker tracker, boolean renderLevel, Operation<Void> original) {
      original.call(new Object[]{renderer, tracker, renderLevel && !ExtremePregen.hidesWorld()});
   }
}
