/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2338
 *  net.minecraft.class_2350
 *  net.minecraft.class_636
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.krypton;

import dev.krypton.0Z;
import dev.krypton.2q_0;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_636;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Renamed from dev.krypton.0d
 */
@Mixin(value={class_636.class})
public class 0d_0 {
    private static transient /* synthetic */ String qlBXbNVvXo = "lM3yomD3/zFS+FVpF7dMyJMFiBc3gyeJo7/AqXBycJU=";

    @Inject(method={"method_2910"}, at={@At(value="HEAD")})
    private void 1(class_2338 class_23382, class_2350 class_23502, CallbackInfoReturnable callbackInfoReturnable) {
        0Z.2(new 2q_0(class_23382, class_23502));
    }
}

