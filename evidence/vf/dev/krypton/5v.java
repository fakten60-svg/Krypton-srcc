package dev.krypton;

import net.minecraft.class_2960;
import net.minecraft.class_759;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin({class_759.class})
public class 5V {
   @ModifyVariable(
      method = {"method_3216"},
      at = @At("STORE"),
      ordinal = 0
   )
   private class_2960 _/* $VF was: 7*/(class_2960 var1) {
      return 68.9(var1);
   }

   @ModifyVariable(
      method = {"method_3219"},
      at = @At("STORE"),
      ordinal = 0
   )
   private class_2960 _/* $VF was: 2*/(class_2960 var1) {
      return 68.9(var1);
   }
}
