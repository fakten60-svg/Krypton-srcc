package dev.krypton;

import java.lang.invoke.MethodHandles;
import net.minecraft.class_1923;
import net.minecraft.class_1944;
import net.minecraft.class_2804;
import net.minecraft.class_3227;
import net.minecraft.class_3568;
import net.minecraft.class_4076;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_3568.class})
public abstract class 7Q {
   @Unique
   private static final long a = d.a(6971901741724595742L, 2392452482713875686L, MethodHandles.lookup().lookupClass()).a(76059199437408L);

   @Inject(
      method = {"<init>"},
      at = {@At("RETURN")}
   )
   private void _/* $VF was: 2*/(CallbackInfo var1) {
      long var2 = a ^ (long)Constants.cl<"c",43600>();
      long var4 = (var2 ^ (long)Constants.cl<"c",43601>()) & (long)Constants.cl<"c",43602>();
      if (!this.5()) {
         7V.0(new Object[]{var4});
      }
   }

   @Inject(
      method = {"method_15558"},
      at = {@At("HEAD")}
   )
   private void _/* $VF was: 4*/(class_1944 var1, class_4076 var2, class_2804 var3, CallbackInfo var4) {
      long var5 = a ^ (long)Constants.cl<"c",43603>();
      long var7 = (var5 ^ (long)Constants.cl<"c",43604>()) & (long)Constants.cl<"c",43605>();
      if (var1 == class_1944.field_9282 && !this.5()) {
         long var10000 = var2.method_18694();
         Object[] var10004 = new Object[]{null, var7, var3};
         var10004[0] = var10000;
         7V.4(var10004);
      }
   }

   @Inject(
      method = {"method_15512"},
      at = {@At("HEAD")}
   )
   private void _/* $VF was: 5*/(class_1923 var1, boolean var2, CallbackInfo var3) {
      long var4 = a ^ (long)Constants.cl<"c",43606>();
      long var10001 = (var4 ^ (long)Constants.cl<"c",43607>()) & (long)Constants.cl<"c",43608>();
      int var6 = (int)(var10001 >>> 32);
      int var7 = (int)(var10001 << 32 >>> 48);
      int var8 = (int)(var10001 << 48 >>> 48);
      if (!var2 && !this.5()) {
         int var10000 = var1.field_9181;
         int var9 = var1.field_9180;
         short var10003 = (short)var7;
         Object[] var10006 = new Object[]{null, null, null, null, var8};
         var10006[3] = Integer.valueOf(var10003);
         var10006[2] = var6;
         var10006[1] = var9;
         var10006[0] = var10000;
         7V.2(var10006);
      }
   }

   private boolean _/* $VF was: 5*/() {
      return this instanceof class_3227;
   }
}
