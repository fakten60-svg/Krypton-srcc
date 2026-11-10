package dev.krypton;

import java.lang.invoke.MethodHandles;
import net.minecraft.class_2338;
import net.minecraft.class_852;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_852.class})
public abstract class 07 {
   @Unique
   private static final long a = d.a(-1372568295073885346L, -2723908767542358859L, MethodHandles.lookup().lookupClass()).a(7907466513523L);

   @Inject(
      method = {"method_3682"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void _/* $VF was: 1*/(class_2338 var1, CallbackInfo var2) {
      long var3 = a ^ (long)Constants.cl<"c",22>();
      long var5 = (var3 ^ (long)Constants.cl<"c",23>()) & (long)Constants.cl<"c",24>();
      if (9C.7(new Object[]{var5})) {
         var2.cancel();
      }
   }
}
