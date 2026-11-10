package dev.krypton;

import java.lang.invoke.MethodHandles;
import net.minecraft.class_11908;
import net.minecraft.class_309;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_309.class})
public class 3F {
   @Unique
   private static final long a = d.a(1362871569985423311L, 4332579538006926397L, MethodHandles.lookup().lookupClass()).a(11379622990122L);

   @Inject(
      method = {"method_1466"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void _/* $VF was: 4*/(long var1, int var3, class_11908 var4, CallbackInfo var5) {
      long var6 = a ^ (long)Constants.cl<"c",10661>();
      long var8 = (var6 ^ (long)Constants.cl<"c",10662>()) & (long)Constants.cl<"c",10663>();
      long var10 = (var6 ^ (long)Constants.cl<"c",10664>()) & (long)Constants.cl<"c",10665>();
      long var12 = (var6 ^ (long)Constants.cl<"c",10666>()) & (long)Constants.cl<"c",10667>();
      if (var4.comp_4795() != -1) {
         if (42.0(new Object[]{var12}) && 9y.1(new Object[]{var10}) && var4.comp_4795() == (int)Constants.ci<"c",1186>() && var3 == 1) {
            9y.9(new Object[]{var8});
            var5.cancel();
         } else {
            24 var14 = new 24(var4, var1, var3);
            0Z.2(var14);
            if (var14.2()) {
               var5.cancel();
            }
         }
      }
   }
}
