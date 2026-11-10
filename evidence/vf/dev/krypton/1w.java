package dev.krypton;

import java.lang.invoke.MethodHandles;
import net.minecraft.class_2561;
import net.minecraft.class_412;
import net.minecraft.class_4185;
import net.minecraft.class_419;
import net.minecraft.class_437;
import net.minecraft.class_442;
import net.minecraft.class_8667;
import net.minecraft.class_4185.class_7840;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_419.class})
public abstract class 1W extends class_437 {
   @Shadow
   @Final
   private class_8667 field_44552;
   @Unique
   private class_4185 2;
   @Unique
   private double 0;
   @Unique
   private static final long a = d.a(-8631141795229564537L, 8565962267884765019L, MethodHandles.lookup().lookupClass()).a(182520018318618L);

   protected _W/* $VF was: 1W*/(class_2561 var1) {
      super(var1);
   }

   @Inject(
      method = {"method_25426"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_8667;method_48222()V",
         shift = Shift.BEFORE
      )}
   )
   private void _/* $VF was: 3*/(CallbackInfo var1) {
      long var2 = a ^ (long)Constants.cl<"c",2997>();
      long var4 = (var2 ^ (long)Constants.cl<"c",2998>()) & (long)Constants.cl<"c",2999>();
      long var6 = (var2 ^ (long)Constants.cl<"c",3000>()) & (long)Constants.cl<"c",3001>();
      long var8 = (var2 ^ (long)Constants.cl<"c",3002>()) & (long)Constants.cl<"c",3003>();
      6Q var10 = this.9();
      if (var10 != null) {
         this.0 = var10.8(new Object[]{var4}) * (double)Constants.cd<"c",179>();
         if (var10.8(new Object[]{var8}) != null && !var10.7(new Object[]{var6})) {
            this.2 = new class_7840(class_2561.method_43470(this.8()), this::8).method_46431();
            this.field_44552.method_52736(this.2);
         }
      }
   }

   public void method_25393() {
      long var1 = a ^ (long)Constants.cl<"c",3004>();
      long var3 = (var1 ^ (long)Constants.cl<"c",3005>()) & (long)Constants.cl<"c",3006>();
      long var5 = (var1 ^ (long)Constants.cl<"c",3007>()) & (long)Constants.cl<"c",3008>();
      6Q var7 = this.9();
      if (var7 != null && var7.0(new Object[]{var3}) && var7.8(new Object[]{var5}) != null) {
         if (this.0 <= (double)Constants.cd<"c",180>()) {
            this.1();
         } else {
            this.0 = this.0 - (double)Constants.cd<"c",181>();
            if (this.2 != null) {
               this.2.method_25355(class_2561.method_43470(this.8()));
            }
         }
      }
   }

   @Unique
   private 6Q _/* $VF was: 9*/() {
      long var1 = a ^ (long)Constants.cl<"c",3009>();
      long var3 = (var1 ^ (long)Constants.cl<"c",3010>()) & (long)Constants.cl<"c",3011>();
      long var5 = (var1 ^ (long)Constants.cl<"c",3012>()) & (long)Constants.cl<"c",3013>();
      return 2E.4 != null && 2E.4.1(new Object[]{var3}) != null ? (6Q)2E.4.1(new Object[]{var3}).4(new Object[]{6Q.class, var5}) : null;
   }

   @Unique
   private String _/* $VF was: 8*/() {
      long var1 = a ^ (long)Constants.cl<"c",3014>();
      long var3 = (var1 ^ (long)Constants.cl<"c",3015>()) & (long)Constants.cl<"c",3016>();
      6Q var5 = this.9();
      String var6 = (String)Constants.cs<"c",2487>();
      if (var5 != null && var5.0(new Object[]{var3})) {
         var6 = var6 + (String)Constants.cs<"c",2488>() + String.format((String)Constants.cs<"c",2489>(), this.0 / (double)Constants.cd<"c",182>());
      }

      return var6;
   }

   @Unique
   private void _/* $VF was: 1*/() {
      long var1 = a ^ (long)Constants.cl<"c",3017>();
      long var3 = (var1 ^ (long)Constants.cl<"c",3018>()) & (long)Constants.cl<"c",3019>();
      long var5 = (var1 ^ (long)Constants.cl<"c",3020>()) & (long)Constants.cl<"c",3021>();
      6Q var7 = this.9();
      if (var7 != null && var7.8(new Object[]{var5}) != null) {
         class_412.method_36877(new class_442(), this.field_22787, var7.8(new Object[]{var5}), var7.1(new Object[]{var3}), false, null);
      }
   }

   private void _/* $VF was: 8*/(class_4185 var1) {
      this.1();
   }
}
