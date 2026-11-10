/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1309
 *  net.minecraft.class_4050
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.krypton;

import dev.krypton.5e_0;
import dev.krypton.6d_0;
import net.minecraft.class_1309;
import net.minecraft.class_4050;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Mixin(value={class_1309.class})
public abstract class 9j {
    @Inject(method={"method_55694"}, at={@At(value="HEAD")}, cancellable=true)
    private void 5(class_4050 class_40502, CallbackInfoReturnable callbackInfoReturnable) {
        5e_0.2((class_1309)this, callbackInfoReturnable);
    }

    @Inject(method={"method_6028"}, at={@At(value="HEAD")}, cancellable=true)
    private void 2(CallbackInfoReturnable callbackInfoReturnable) {
        6d_0.2((class_1309)this, callbackInfoReturnable);
    }
}

