package dev.krypton;

import java.lang.invoke.MethodHandles;
import net.minecraft.class_1041;
import net.minecraft.class_11909;
import net.minecraft.class_11910;
import net.minecraft.class_310;
import net.minecraft.class_312;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_312.class})
public abstract class 29 {
   @Shadow
   @Final
   private class_310 field_1779;
   @Unique
   private static final long a = d.a(3657992917652779725L, -6487326676152391539L, MethodHandles.lookup().lookupClass()).a(254794373182506L);

   @Shadow
   public abstract double method_68879(class_1041 var1);

   @Shadow
   public abstract double method_68883(class_1041 var1);

   @Inject(
      method = {"method_1601"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void _/* $VF was: 7*/(long var1, class_11910 var3, int var4, CallbackInfo var5) {
      long var6 = a ^ (long)Constants.cl<"c",4551>();
      long var8 = (var6 ^ (long)Constants.cl<"c",4552>()) & (long)Constants.cl<"c",4553>();
      if (var3.comp_4801() != -1) {
         class_11909 var10 = new class_11909(this.method_68879(this.field_1779.method_22683()), this.method_68883(this.field_1779.method_22683()), var3);
         if (var1 == this.field_1779.method_22683().method_4490()) {
            double var10000 = var10.comp_4798();
            double var10002 = var10.comp_4799();
            int var10003 = var3.comp_4801();
            Object[] var10006 = new Object[]{null, null, null, null, var4};
            var10006[3] = var10003;
            var10006[2] = var10002;
            var10006[1] = var8;
            var10006[0] = var10000;
            if (42.1(var10006)) {
               var5.cancel();
               return;
            }
         }

         25 var11 = new 25(var10, var1, var4);
         0Z.2(var11);
         if (var11.2()) {
            var5.cancel();
         }
      }
   }

   @Inject(
      method = {"method_1598"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void _/* $VF was: 9*/(long var1, double var3, double var5, CallbackInfo var7) {
      long var8 = a ^ (long)Constants.cl<"c",4554>();
      long var10 = (var8 ^ (long)Constants.cl<"c",4555>()) & (long)Constants.cl<"c",4556>();
      long var12 = (var8 ^ (long)Constants.cl<"c",4557>()) & (long)Constants.cl<"c",4558>();
      if (var1 == this.field_1779.method_22683().method_4490() && 42.0(new Object[]{var12})) {
         Object[] var10003 = new Object[]{null, var5};
         var10003[0] = var10;
         if (9y.7(var10003)) {
            var7.cancel();
            return;
         }
      }

      20 var14 = new 20(var5);
      0Z.2(var14);
      if (var14.2()) {
         var7.cancel();
      }
   }

   @Redirect(
      method = {"method_1606"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_746;method_5872(DD)V"
      )
   )
   private void _/* $VF was: 8*/(class_746 var1, double var2, double var4) {
      6p.9(var1, var2, var4);
   }
}
