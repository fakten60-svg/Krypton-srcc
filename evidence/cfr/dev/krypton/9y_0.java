/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_6122
 *  net.minecraft.class_6795
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 */
package dev.krypton;

import net.minecraft.class_6122;
import net.minecraft.class_6795;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/*
 * Renamed from dev.krypton.9Y
 */
@Mixin(value={class_6795.class})
public interface 9y_0 {
    @Accessor(value="field_35726")
    public class_6122 getHeight();
}

