package com.krypton.clean.mixins;

/**
 * Generic handler for one recovered mixin descriptor.
 *
 * Confidence: inferred
 */
public final class RecoveredMixin extends MixinHandler {
    public RecoveredMixin(String originalClass) {
        super(originalClass);
    }

    @Override
    public void handle(MixinContext context) {
        MixinBridge.dispatch(context);
    }
}
