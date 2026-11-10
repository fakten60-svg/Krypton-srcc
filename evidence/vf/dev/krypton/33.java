package dev.krypton;

import java.lang.invoke.MethodHandles;
import net.minecraft.class_5223;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin({class_5223.class})
public class 33 {
   @Unique
   private static final long a = d.a(-808235343870460429L, 558869401460524583L, MethodHandles.lookup().lookupClass()).a(135699622373682L);

   @ModifyArg(
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_5223;method_27473(Ljava/lang/String;ILnet/minecraft/class_2583;Lnet/minecraft/class_2583;Lnet/minecraft/class_5224;)Z",
         ordinal = 0
      ),
      method = {"method_27472(Ljava/lang/String;ILnet/minecraft/class_2583;Lnet/minecraft/class_5224;)Z"},
      index = 0
   )
   private static String _/* $VF was: 5*/(String var0) {
      long var1 = a ^ (long)Constants.cl<"c",8527>();
      long var3 = (var1 ^ (long)Constants.cl<"c",8528>()) & (long)Constants.cl<"c",8529>();
      return 6y.0(new Object[]{var0, var3});
   }
}
