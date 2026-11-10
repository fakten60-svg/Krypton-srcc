package dev.krypton;

import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_636;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_636.class})
public class 0d {
   @Inject(
      method = {"method_2910"},
      at = {@At("HEAD")}
   )
   private void _/* $VF was: 1*/(class_2338 var1, class_2350 var2, CallbackInfoReturnable var3) {
      0Z.2(new 2q(var1, var2));
   }
}
