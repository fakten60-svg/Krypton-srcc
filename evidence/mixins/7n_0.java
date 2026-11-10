/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_304
 *  net.minecraft.class_3675$class_306
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 */
package dev.krypton;

import net.minecraft.class_304;
import net.minecraft.class_3675;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/*
 * Renamed from dev.krypton.7N
 */
@Mixin(value={class_304.class})
public interface 7n_0 {
    @Accessor(value="field_1655")
    public class_3675.class_306 getBoundKey();

    @Accessor(value="field_1661")
    public int getTimesPressed();

    @Accessor(value="field_1661")
    public void setTimesPressed(int var1);
}

