package com.krypton.clean.game;

import com.krypton.clean.render.Vec3d;

 
public record BlockHit(BlockPos pos, BlockState state, Vec3d hitPos) {
    public boolean isEmpty() {
        return pos == null || state == null || state.isAir();
    }
}

