/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_11908
 *  net.minecraft.class_309
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.krypton;

import dev.krypton.0Z;
import dev.krypton.24;
import dev.krypton.42;
import dev.krypton.9y;
import dev.krypton.Constants;
import dev.krypton.d;
import java.lang.invoke.MethodHandles;
import net.minecraft.class_11908;
import net.minecraft.class_309;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 * Renamed from dev.krypton.3F
 */
@Mixin(value={class_309.class})
public class 3f_0 {
    @Unique
    private static final long a = d.a(1362871569985423311L, 4332579538006926397L, MethodHandles.lookup().lookupClass()).a(11379622990122L);
    private static transient /* synthetic */ String sGSqKtKNXn = "lM3yomD3/zFS+FVpF7dMyJMFiBc3gyeJo7/AqXBycJU=";

    @Inject(method={"method_1466"}, at={@At(value="HEAD")}, cancellable=true)
    private void 4(long l, int n, class_11908 class_119082, CallbackInfo callbackInfo) {
        long l2;
        long l3 = l2 = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f_0.class, 10661));
        long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f_0.class, 10662))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f_0.class, 10663));
        long l5 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f_0.class, 10664))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f_0.class, 10665));
        long l6 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f_0.class, 10666))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f_0.class, 10667));
        if (class_119082.comp_4795() == -1) {
            return;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l6;
        if (42.0(objectArray)) {
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l5;
            if (9y.1(objectArray2) && class_119082.comp_4795() == ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3f_0.class, 1186)) && n == 1) {
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l4;
                9y.9(objectArray3);
                callbackInfo.cancel();
                return;
            }
        }
        24 var14_9 = new 24(class_119082, l, n);
        0Z.2(var14_9);
        if (var14_9.2()) {
            callbackInfo.cancel();
        }
    }
}

