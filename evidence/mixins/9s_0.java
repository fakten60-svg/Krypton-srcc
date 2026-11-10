/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_636
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Invoker
 */
package dev.krypton;

import net.minecraft.class_636;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

/*
 * Renamed from dev.krypton.9S
 */
@Mixin(value={class_636.class})
public interface 9s_0 {
    @Invoker(value="method_2911")
    public void syncSlot();
}

