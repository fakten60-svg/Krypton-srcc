/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1937
 *  net.minecraft.class_2604
 *  net.minecraft.class_2663
 *  net.minecraft.class_2672
 *  net.minecraft.class_2678
 *  net.minecraft.class_634
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.krypton;

import dev.krypton.0Z;
import dev.krypton.1E;
import dev.krypton.1t;
import dev.krypton.2E;
import dev.krypton.2g_0;
import dev.krypton.94;
import net.minecraft.class_1937;
import net.minecraft.class_2604;
import net.minecraft.class_2663;
import net.minecraft.class_2672;
import net.minecraft.class_2678;
import net.minecraft.class_634;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Mixin(value={class_634.class})
public abstract class 0s {
    @Inject(method={"method_11128"}, at={@At(value="TAIL")})
    private void 7(class_2672 class_26722, CallbackInfo callbackInfo) {
        0Z.2(new 1E(class_26722));
    }

    @Inject(method={"method_11112"}, at={@At(value="HEAD")}, cancellable=true)
    private void 1(class_2604 class_26042, CallbackInfo callbackInfo) {
        2g_0 g_0 = new 2g_0(class_26042);
        0Z.2(g_0);
        if (g_0.2()) {
            callbackInfo.cancel();
        }
    }

    @Inject(method={"method_11120"}, at={@At(value="HEAD")})
    private void 9(class_2678 class_26782, CallbackInfo callbackInfo) {
        0Z.2(new 1t());
    }

    @Inject(method={"method_11148"}, at={@At(value="HEAD")})
    private void 5(class_2663 class_26632, CallbackInfo callbackInfo) {
        if (2E.1f.field_1724 == null || 2E.1f.field_1687 == null) {
            return;
        }
        if (class_26632.method_11469((class_1937)2E.1f.field_1687) == 2E.1f.field_1724 && class_26632.method_11470() == 35) {
            0Z.2(new 94());
        }
    }
}

