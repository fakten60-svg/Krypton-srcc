/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1937
 *  net.minecraft.class_2338
 *  net.minecraft.class_2680
 *  net.minecraft.class_2818
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.krypton;

import dev.krypton.0Z;
import dev.krypton.2K;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Mixin(value={class_2818.class})
public class 2C {
    @Shadow
    @Final
    class_1937 field_12858;
    private static transient /* synthetic */ String WWMybfYXhp = "lM3yomD3/zFS+FVpF7dMyJMFiBc3gyeJo7/AqXBycJU=";

    @Inject(method={"method_12010"}, at={@At(value="TAIL")})
    private void 8(class_2338 class_23382, class_2680 class_26802, int n, CallbackInfoReturnable callbackInfoReturnable) {
        if (this.field_12858.method_8608()) {
            0Z.2(new 2K(class_23382, (class_2680)callbackInfoReturnable.getReturnValue(), class_26802));
        }
    }
}

