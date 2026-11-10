package com.krypton.clean.mixins;

/**
 * Base class for a clean recovered mixin handler.
 *
 * Confidence: inferred
 */
public abstract class MixinHandler {
    private final MixinDescriptor descriptor;

    protected MixinHandler(String originalClass) {
        this.descriptor = MixinRegistry.byOriginal(originalClass);
    }

    public MixinDescriptor descriptor() {
        return descriptor;
    }

    public String originalClass() {
        return descriptor == null ? "unknown" : descriptor.originalClass();
    }

    public abstract void handle(MixinContext context);
}
