/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.pipeline.RenderPipeline
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Unique
 */
package dev.krypton;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import dev.krypton.0e_0;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Renamed from dev.krypton.9O
 */
@Mixin(value={RenderPipeline.class})
public abstract class 9o_0
implements 0e_0 {
    @Unique
    private boolean 9;

    @Override
    public void 1(boolean bl) {
        this.9 = bl;
    }

    @Override
    public boolean 1() {
        return this.9;
    }
}

