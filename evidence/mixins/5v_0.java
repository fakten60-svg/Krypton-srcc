/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2960
 *  net.minecraft.class_759
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.ModifyVariable
 */
package dev.krypton;

import dev.krypton.68;
import net.minecraft.class_2960;
import net.minecraft.class_759;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Renamed from dev.krypton.5V
 */
@Mixin(value={class_759.class})
public class 5v_0 {
    private static transient /* synthetic */ String vydKevgVhB = "lM3yomD3/zFS+FVpF7dMyJMFiBc3gyeJo7/AqXBycJU=";

    @ModifyVariable(method={"method_3216"}, at=@At(value="STORE"), ordinal=0)
    private class_2960 7(class_2960 class_29602) {
        return 68.9(class_29602);
    }

    @ModifyVariable(method={"method_3219"}, at=@At(value="STORE"), ordinal=0)
    private class_2960 2(class_2960 class_29602) {
        return 68.9(class_29602);
    }
}

