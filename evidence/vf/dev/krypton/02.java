package dev.krypton;

import net.minecraft.class_10055;
import net.minecraft.class_1007;
import net.minecraft.class_11890;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_1007.class})
public abstract class 02 {
   @Inject(
      method = {"method_62604(Lnet/minecraft/class_11890;Lnet/minecraft/class_10055;F)V"},
      at = {@At("TAIL")}
   )
   private void _/* $VF was: 0*/(class_11890 var1, class_10055 var2, float var3, CallbackInfo var4) {
      if (2E.1f.field_1724 != null) {
         boolean var5 = var1.method_5628() == 2E.1f.field_1724.method_5628();
         6y.2(var2, var5);
         68.2(var2, var5);
      }
   }
}
