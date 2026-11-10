/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.ModifyExpressionValue
 *  net.minecraft.class_310
 *  net.minecraft.class_4076
 *  net.minecraft.class_862
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 */
package dev.krypton;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import dev.krypton.63;
import net.minecraft.class_310;
import net.minecraft.class_4076;
import net.minecraft.class_862;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Renamed from dev.krypton.1T
 */
@Mixin(value={class_862.class})
public abstract class 1t_0 {
    @Shadow
    @Final
    private class_310 field_4516;

    @ModifyExpressionValue(method={"method_23109"}, at={@At(value="INVOKE", target="Lnet/minecraft/class_4076;method_18682(Lnet/minecraft/class_2338;)Lnet/minecraft/class_4076;")})
    private class_4076 3(class_4076 class_40762) {
        return 63.0(class_40762, this.field_4516);
    }
}

