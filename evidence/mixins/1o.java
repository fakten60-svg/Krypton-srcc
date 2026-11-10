/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_310
 *  net.minecraft.class_332
 *  net.minecraft.class_437
 *  org.jetbrains.annotations.Nullable
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.krypton;

import dev.krypton.9z_0;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_437;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Mixin(value={class_437.class})
public class 1o {
    @Shadow
    @Nullable
    protected class_310 field_22787;
    private static transient /* synthetic */ String EIYLEVzMpx = "lM3yomD3/zFS+FVpF7dMyJMFiBc3gyeJo7/AqXBycJU=";

    @Inject(method={"method_25420"}, at={@At(value="HEAD")}, cancellable=true)
    private void 0(class_332 class_3322, int n, int n2, float f, CallbackInfo callbackInfo) {
        if (this.field_22787.field_1755 instanceof 9z_0) {
            callbackInfo.cancel();
        }
    }
}

