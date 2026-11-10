package dev.krypton;

import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({class_310.class})
public interface 9F {
   @Invoker("method_1583")
   void invokeDoItemUse();
}
