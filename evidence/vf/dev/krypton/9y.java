package dev.krypton;

import net.minecraft.class_6122;
import net.minecraft.class_6795;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_6795.class})
public interface 9Y {
   @Accessor("field_35726")
   class_6122 getHeight();
}
