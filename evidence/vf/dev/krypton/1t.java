package dev.krypton;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.class_310;
import net.minecraft.class_4076;
import net.minecraft.class_862;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_862.class})
public abstract class 1T {
   @Shadow
   @Final
   private class_310 field_4516;

   @ModifyExpressionValue(
      method = {"method_23109"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_4076;method_18682(Lnet/minecraft/class_2338;)Lnet/minecraft/class_4076;"
      )}
   )
   private class_4076 _/* $VF was: 3*/(class_4076 var1) {
      return 63.0(var1, this.field_4516);
   }
}
