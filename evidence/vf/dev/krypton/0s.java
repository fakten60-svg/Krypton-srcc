package dev.krypton;

import net.minecraft.class_2604;
import net.minecraft.class_2663;
import net.minecraft.class_2672;
import net.minecraft.class_2678;
import net.minecraft.class_634;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_634.class})
public abstract class 0s {
   @Inject(
      method = {"method_11128"},
      at = {@At("TAIL")}
   )
   private void _/* $VF was: 7*/(class_2672 var1, CallbackInfo var2) {
      0Z.2(new 1E(var1));
   }

   @Inject(
      method = {"method_11112"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void _/* $VF was: 1*/(class_2604 var1, CallbackInfo var2) {
      2g var3 = new 2g(var1);
      0Z.2(var3);
      if (var3.2()) {
         var2.cancel();
      }
   }

   @Inject(
      method = {"method_11120"},
      at = {@At("HEAD")}
   )
   private void _/* $VF was: 9*/(class_2678 var1, CallbackInfo var2) {
      0Z.2(new 1t());
   }

   @Inject(
      method = {"method_11148"},
      at = {@At("HEAD")}
   )
   private void _/* $VF was: 5*/(class_2663 var1, CallbackInfo var2) {
      if (2E.1f.field_1724 != null && 2E.1f.field_1687 != null) {
         if (var1.method_11469(2E.1f.field_1687) == 2E.1f.field_1724 && var1.method_11470() == 35) {
            0Z.2(new 94());
         }
      }
   }
}
