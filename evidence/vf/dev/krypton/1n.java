package dev.krypton;

import net.minecraft.class_11658;
import net.minecraft.class_4587;
import net.minecraft.class_761;
import net.minecraft.class_4597.class_4598;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_761.class})
public abstract class 1N {
   @ModifyArg(
      method = {"method_22710"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_761;method_74752(Lnet/minecraft/class_4184;Lnet/minecraft/class_4604;Z)V"
      ),
      index = 2
   )
   private boolean _/* $VF was: 9*/(boolean var1) {
      return 63.2(var1);
   }

   @Inject(
      method = {"method_62210"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void _/* $VF was: 5*/(class_4598 var1, class_4587 var2, boolean var3, class_11658 var4, CallbackInfo var5) {
      6K.9(var1, var2, var3, var4, var5);
   }
}
