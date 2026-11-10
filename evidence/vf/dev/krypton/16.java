package dev.krypton;

import com.mojang.authlib.GameProfile;
import net.minecraft.class_638;
import net.minecraft.class_742;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_746.class})
public class 16 extends class_742 {
   public _6/* $VF was: 16*/(class_638 var1, GameProfile var2) {
      super(var1, var2);
   }

   @Inject(
      method = {"method_3136"},
      at = {@At("HEAD")}
   )
   private void _/* $VF was: 4*/(CallbackInfo var1) {
      0Z.2(new 2o());
   }

   @Inject(
      method = {"method_5773"},
      at = {@At("HEAD")}
   )
   private void _/* $VF was: 8*/(CallbackInfo var1) {
      0Z.2(new 2G());
   }
}
