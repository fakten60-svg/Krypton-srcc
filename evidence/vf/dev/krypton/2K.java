package dev.krypton;

import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import java.lang.invoke.MethodHandles;
import net.minecraft.class_3695;
import net.minecraft.class_765;
import net.minecraft.class_9848;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_765.class})
public abstract class 2k {
   @Shadow
   @Final
   private GpuTexture field_57927;
   @Unique
   private static final long a = d.a(-3998310475181292114L, 1515566362226541847L, MethodHandles.lookup().lookupClass()).a(17697487396999L);

   @Inject(
      method = {"method_3313"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_3695;method_15396(Ljava/lang/String;)V",
         shift = Shift.AFTER
      )},
      cancellable = true
   )
   private void _/* $VF was: 8*/(float var1, CallbackInfo var2, @Local class_3695 var3) {
      long var4 = a ^ (long)Constants.cl<"c",5938>();
      long var6 = (var4 ^ (long)Constants.cl<"c",5939>()) & (long)Constants.cl<"c",5940>();
      long var8 = (var4 ^ (long)Constants.cl<"c",5941>()) & (long)Constants.cl<"c",5942>();
      if (6g.2(new Object[]{var8}).0(new Object[]{var6})) {
         RenderSystem.getDevice()
            .createCommandEncoder()
            .clearColorTexture(
               this.field_57927,
               class_9848.method_61324((int)Constants.ci<"c",788>(), (int)Constants.ci<"c",789>(), (int)Constants.ci<"c",790>(), (int)Constants.ci<"c",791>())
            );
         var3.method_15407();
         var2.cancel();
      }
   }
}
