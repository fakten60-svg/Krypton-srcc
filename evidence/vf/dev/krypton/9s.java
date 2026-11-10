package dev.krypton;

import net.minecraft.class_636;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({class_636.class})
public interface 9S {
   @Invoker("method_2911")
   void syncSlot();
}
