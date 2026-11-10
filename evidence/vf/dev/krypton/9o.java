package dev.krypton;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin({RenderPipeline.class})
public abstract class 9O implements 0e {
   @Unique
   private boolean 9;

   @Override
   public void _/* $VF was: 1*/(boolean var1) {
      this.9 = var1;
   }

   @Override
   public boolean _/* $VF was: 1*/() {
      return this.9;
   }
}
