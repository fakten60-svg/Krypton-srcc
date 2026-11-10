package dev.krypton;

import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.systems.RenderSystem;
import java.lang.invoke.MethodHandles;
import net.minecraft.class_11228;
import net.minecraft.class_11246;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_757;
import net.minecraft.class_758;
import net.minecraft.class_9779;
import net.minecraft.class_758.class_4596;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin({class_757.class})
public abstract class 51 {
   @Shadow
   @Final
   class_11246 field_59966;
   @Shadow
   @Final
   private class_4184 field_18765;
   @Shadow
   @Final
   private class_310 field_4015;
   @Shadow
   @Final
   private class_11228 field_59965;
   @Shadow
   @Final
   private class_758 field_60793;
   @Unique
   private 9x 9;
   @Unique
   private static final long a = d.a(-5991318686317739389L, 4422642432652102235L, MethodHandles.lookup().lookupClass()).a(232252831206416L);

   @Shadow
   protected abstract void method_3186(class_4587 var1, float var2);

   @Shadow
   protected abstract void method_3198(class_4587 var1, float var2);

   @Inject(
      method = {"method_3188"},
      at = {@At(
         value = "INVOKE_STRING",
         target = "Lnet/minecraft/class_3695;method_15405(Ljava/lang/String;)V",
         args = {"ldc=hand"}
      )},
      locals = LocalCapture.CAPTURE_FAILEXCEPTION
   )
   private void _/* $VF was: 6*/(
      class_9779 var1,
      CallbackInfo var2,
      @Local(ordinal = 0) Matrix4f var3,
      @Local(ordinal = 1) Matrix4f var4,
      @Local(ordinal = 0) float var5,
      @Local class_4587 var6
   ) {
      long var7 = a ^ (long)Constants.cl<"c",21743>();
      long var9 = (var7 ^ (long)Constants.cl<"c",21744>()) & (long)Constants.cl<"c",21745>();
      long var11 = (var7 ^ (long)Constants.cl<"c",21746>()) & (long)Constants.cl<"c",21747>();
      long var13 = (var7 ^ (long)Constants.cl<"c",21748>()) & (long)Constants.cl<"c",21749>();
      long var15 = (var7 ^ (long)Constants.cl<"c",21750>()) & (long)Constants.cl<"c",21751>();
      if (2E.1f != null && 2E.1f.field_1687 != null && 2E.1f.field_1724 != null) {
         if (this.9 == null) {
            this.9 = new 9x(var15, 48.7D, 48.75);
         }

         RenderSystem.getModelViewStack().pushMatrix().mul(var4);
         2E.1d.method_22903();
         this.method_3198(2E.1d, this.field_18765.method_55437());
         if ((Boolean)2E.1f.field_1690.method_42448().method_41753()) {
            this.method_3186(2E.1d, this.field_18765.method_55437());
         }

         Matrix4f var17 = new Matrix4f(2E.1d.method_23760().method_23761()).invert();
         RenderSystem.getModelViewStack().mul(var17);
         2E.1d.method_22909();
         9x.35(new Object[]{var3, new Matrix4f(var4), var13});
         this.9.9f(new Object[]{var9});
         0Z.2(
            new 71(
               var6,
               this.9,
               var5,
               this.field_18765.method_71156().field_1352,
               this.field_18765.method_71156().field_1351,
               this.field_18765.method_71156().field_1350
            )
         );
         this.9.3(new Object[]{var11, var6});
         RenderSystem.getModelViewStack().popMatrix();
      }
   }

   @Inject(
      method = {"method_22973"},
      at = {@At("RETURN")}
   )
   private void _/* $VF was: 2*/(float var1, CallbackInfoReturnable var2) {
      long var3 = a ^ (long)Constants.cl<"c",21752>();
      long var5 = (var3 ^ (long)Constants.cl<"c",21753>()) & (long)Constants.cl<"c",21754>();
      long var7 = (var3 ^ (long)Constants.cl<"c",21755>()) & (long)Constants.cl<"c",21756>();
      long var9 = (var3 ^ (long)Constants.cl<"c",21757>()) & (long)Constants.cl<"c",21758>();
      long var11 = (var3 ^ (long)Constants.cl<"c",21759>()) & (long)Constants.cl<"c",21760>();
      6_ var13 = 6_.1(new Object[]{var7});
      if (var13 != null && var13.0(new Object[]{var5})) {
         float var14 = var13.8(new Object[]{var11});
         float var15 = var13.9(new Object[]{var9});
         if (var14 != (float)Constants.cf<"c",272>() || var15 != (float)Constants.cf<"c",273>()) {
            ((Matrix4f)var2.getReturnValue()).scale(var14, var15, (float)Constants.cf<"c",274>());
         }
      }
   }

   @ModifyArgs(
      method = {"method_3188"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_11279;method_71095(IIF)Lcom/mojang/blaze3d/buffers/GpuBufferSlice;"
      )
   )
   private void _/* $VF was: 2*/(Args var1) {
      long var2 = a ^ (long)Constants.cl<"c",21761>();
      long var4 = (var2 ^ (long)Constants.cl<"c",21762>()) & (long)Constants.cl<"c",21763>();
      long var6 = (var2 ^ (long)Constants.cl<"c",21764>()) & (long)Constants.cl<"c",21765>();
      long var8 = (var2 ^ (long)Constants.cl<"c",21766>()) & (long)Constants.cl<"c",21767>();
      long var10 = (var2 ^ (long)Constants.cl<"c",21768>()) & (long)Constants.cl<"c",21769>();
      long var12 = (var2 ^ (long)Constants.cl<"c",21770>()) & (long)Constants.cl<"c",21771>();
      6_ var14 = 6_.1(new Object[]{var8});
      if (var14 != null && var14.8(new Object[]{var4})) {
         float var15 = var14.8(new Object[]{var12});
         float var16 = var14.9(new Object[]{var10});
         int var17 = (Integer)var1.get(0);
         float var18 = (Float)var1.get(2);
         var1.set(0, Math.max(1, Math.round(var17 * var16 / var15)));
         Object[] var10006 = new Object[]{null, null, var6};
         var10006[1] = var16;
         var10006[0] = var18;
         var1.set(2, 6_.0(var10006));
      }
   }

   @Inject(
      method = {"method_3202"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void _/* $VF was: 1*/(CallbackInfoReturnable var1) {
      long var2 = a ^ (long)Constants.cl<"c",21772>();
      long var4 = (var2 ^ (long)Constants.cl<"c",21773>()) & (long)Constants.cl<"c",21774>();
      long var6 = (var2 ^ (long)Constants.cl<"c",21775>()) & (long)Constants.cl<"c",21776>();
      if (63.8(new Object[]{var4}).0(new Object[]{var6})) {
         var1.setReturnValue(false);
      }
   }

   @Inject(
      method = {"method_3192"},
      at = {@At("HEAD")}
   )
   private void _/* $VF was: 0*/(class_9779 var1, boolean var2, CallbackInfo var3) {
      long var4 = a ^ (long)Constants.cl<"c",21777>();
      long var6 = (var4 ^ (long)Constants.cl<"c",21778>()) & (long)Constants.cl<"c",21779>();
      long var8 = (var4 ^ (long)Constants.cl<"c",21780>()) & (long)Constants.cl<"c",21781>();
      long var10 = (var4 ^ (long)Constants.cl<"c",21782>()) & (long)Constants.cl<"c",21783>();
      long var12 = (var4 ^ (long)Constants.cl<"c",21784>()) & (long)Constants.cl<"c",21785>();
      long var14 = (var4 ^ (long)Constants.cl<"c",21786>()) & (long)Constants.cl<"c",21787>();
      long var16 = (var4 ^ (long)Constants.cl<"c",21788>()) & (long)Constants.cl<"c",21789>();
      1Z.5(new Object[]{var6});
      3g.4(new Object[]{var10});
      6y.6y(new Object[]{var12});
      if (!(this.field_4015.field_1755 instanceof 56) || !this.field_4015.method_1569()) {
         5S.4(new Object[]{var8});
      }

      if (!42.0(new Object[]{var16}) || this.field_4015.field_1690.field_1842) {
         9y.9(new Object[]{var14});
      }
   }

   @Inject(
      method = {"method_3192"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_11228;method_70890(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V",
         shift = Shift.AFTER
      )}
   )
   private void _/* $VF was: 2*/(class_9779 var1, boolean var2, CallbackInfo var3) {
      long var4 = a ^ (long)Constants.cl<"c",21790>();
      long var6 = (var4 ^ (long)Constants.cl<"c",21791>()) & (long)Constants.cl<"c",21792>();
      long var8 = (var4 ^ (long)Constants.cl<"c",21793>()) & (long)Constants.cl<"c",21794>();
      long var10 = (var4 ^ (long)Constants.cl<"c",21795>()) & (long)Constants.cl<"c",21796>();
      long var12 = (var4 ^ (long)Constants.cl<"c",21797>()) & (long)Constants.cl<"c",21798>();
      long var14 = (var4 ^ (long)Constants.cl<"c",21799>()) & (long)Constants.cl<"c",21800>();
      long var16 = (var4 ^ (long)Constants.cl<"c",21801>()) & (long)Constants.cl<"c",21802>();
      long var18 = (var4 ^ (long)Constants.cl<"c",21803>()) & (long)Constants.cl<"c",21804>();
      long var20 = (var4 ^ (long)Constants.cl<"c",21805>()) & (long)Constants.cl<"c",21806>();
      long var22 = (var4 ^ (long)Constants.cl<"c",21807>()) & (long)Constants.cl<"c",21808>();
      long var24 = (var4 ^ (long)Constants.cl<"c",21809>()) & (long)Constants.cl<"c",21810>();
      if (2E.4 != null) {
         int var26 = (int)this.field_4015.field_1729.method_68879(this.field_4015.method_22683());
         int var27 = (int)this.field_4015.field_1729.method_68883(this.field_4015.method_22683());
         this.4(var26, var27);
         if (9y.1(new Object[]{var18})) {
            this.field_59966.method_70926();
            class_332 var31 = new class_332(this.field_4015, this.field_59966, var26, var27);
            9y.8(new Object[]{var31, var6});
            this.1();
         } else if (this.field_4015.field_1755 instanceof 9Z var28) {
            if (9Z.6(new Object[]{this.field_4015, var20})) {
               this.field_59966.method_70926();
               class_332 var32 = new class_332(this.field_4015, this.field_59966, var26, var27);
               2F.6(new Object[]{var24});
               0Z.2(new 0a(var32, var1.method_60637(true)));
               42.5(new Object[]{var32, var22});
               this.1();
               this.4(var26, var27);
            }

            if (!(var28 instanceof 56) || !9p.3(new Object[]{var14})) {
               Object[] var10003 = new Object[]{null, var28.1(new Object[0])};
               var10003[0] = var10;
               9p.9(var10003);
            }

            this.field_59966.method_70926();
            class_332 var33 = new class_332(this.field_4015, this.field_59966, var26, var27);
            Object[] var10007 = new Object[]{null, null, null, null, var1.method_60636()};
            var10007[3] = var27;
            var10007[2] = var16;
            var10007[1] = var26;
            var10007[0] = var33;
            var28.0Y(var10007);
            this.1();
            if (var28.9(new Object[]{var8})) {
               this.field_59966.method_70926();
               class_332 var30 = new class_332(this.field_4015, this.field_59966, var26, var27);
               var10007 = new Object[]{null, null, null, null, var1.method_60636()};
               var10007[3] = var27;
               var10007[2] = var26;
               var10007[1] = var12;
               var10007[0] = var30;
               var28.04(var10007);
               this.1();
            }
         }
      }
   }

   @Unique
   private void _/* $VF was: 4*/(int var1, int var2) {
      long var3 = a ^ (long)Constants.cl<"c",21811>();
      long var5 = (var3 ^ (long)Constants.cl<"c",21812>()) & (long)Constants.cl<"c",21813>();
      long var7 = (var3 ^ (long)Constants.cl<"c",21814>()) & (long)Constants.cl<"c",21815>();
      if (3g.2(new Object[]{var7})) {
         this.field_59966.method_70926();
         3g.3(new Object[]{new class_332(this.field_4015, this.field_59966, var1, var2), var5});
      }
   }

   @Unique
   private void _/* $VF was: 1*/() {
      RenderSystem.getDevice().createCommandEncoder().clearDepthTexture(this.field_4015.method_1522().method_30278(), (double)Constants.cd<"c",1907>());
      this.field_59965.method_70890(this.field_60793.method_71109(class_4596.field_60101));
      this.field_59965.method_70879();
   }
}
