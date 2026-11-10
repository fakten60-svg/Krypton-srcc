package com.krypton.clean.mixins;

import java.util.List;

/**
 * All recovered Krypton mixin classes and their original targets.
 *
 * Confidence: inferred
 */
public final class MixinRegistry {
    private MixinRegistry() {
    }

    public static final List<MixinDescriptor> MIXINS = List.of(
            new MixinDescriptor("02", "class_1007", "method_62604(Lnet/minecraft/class_11890;Lnet/minecraft/class_10055;F)V", "02.java"),
            new MixinDescriptor("07", "class_852", "method_3682", "07.java"),
            new MixinDescriptor("0C", "class_3558", "unresolved", "0C.java"),
            new MixinDescriptor("0H", "unresolved", "flipFrame", "0H.java"),
            new MixinDescriptor("0R", "class_4184", "method_19321;method_19321;method_19318", "0R.java"),
            new MixinDescriptor("0d_0", "class_636", "method_2910", "0d_0.java"),
            new MixinDescriptor("0g_0", "class_6799", "unresolved", "0g_0.java"),
            new MixinDescriptor("0s", "class_634", "method_11128;method_11112;method_11120;method_11148", "0s.java"),
            new MixinDescriptor("15", "class_3560", "unresolved", "15.java"),
            new MixinDescriptor("16", "class_746", "method_3136;method_5773", "16.java"),
            new MixinDescriptor("1h", "class_329", "method_1753;method_1765;method_1736", "1h.java"),
            new MixinDescriptor("1n", "class_412", "method_2130(Lnet/minecraft/class_310;Lnet/minecraft/class_639;Lnet/minecraft/class_642;Lnet/minecraft/class_9112;)V", "1n.java"),
            new MixinDescriptor("1n_0", "class_761", "method_22710;method_62210", "1n_0.java"),
            new MixinDescriptor("1o", "class_437", "method_25420", "1o.java"),
            new MixinDescriptor("1t_0", "class_862", "unresolved", "1t_0.java"),
            new MixinDescriptor("1w_0", "class_419", "method_25426", "1w_0.java"),
            new MixinDescriptor("29", "class_312", "method_1601;method_1598;method_1606", "29.java"),
            new MixinDescriptor("2C", "class_2818", "method_12010", "2C.java"),
            new MixinDescriptor("2X", "class_2535", "method_10759;method_48311;method_10743(Lnet/minecraft/class_2596;)V", "2X.java"),
            new MixinDescriptor("2k_0", "class_765", "method_3313", "2k_0.java"),
            new MixinDescriptor("33", "class_5223", "unresolved", "33.java"),
            new MixinDescriptor("3f_0", "class_309", "method_1466", "3f_0.java"),
            new MixinDescriptor("3t", "class_304", "unresolved", "3t.java"),
            new MixinDescriptor("3z", "class_10865", "unresolved", "3z.java"),
            new MixinDescriptor("40", "class_11278", "unresolved", "40.java"),
            new MixinDescriptor("4M", "class_310", "method_1574;method_1583;method_1583;method_1536;method_1590;method_1507;method_1490;close", "4M.java"),
            new MixinDescriptor("4R", "class_3556", "unresolved", "4R.java"),
            new MixinDescriptor("51", "class_757", "method_3188;method_22973;method_3202;method_3192;method_3192", "51.java"),
            new MixinDescriptor("5v_0", "class_759", "method_3216;method_3219", "5v_0.java"),
            new MixinDescriptor("6D", "class_1917", "unresolved", "6D.java"),
            new MixinDescriptor("7L", "class_465", "unresolved", "7L.java"),
            new MixinDescriptor("7c_0", "class_10860", "createRenderPass(Ljava/util/function/Supplier;Lcom/mojang/blaze3d/textures/GpuTextureView;Ljava/util/OptionalInt;Lcom/mojang/blaze3d/textures/GpuTextureView;Ljava/util/OptionalDouble;)Lcom/mojang/blaze3d/systems/RenderPass;;method_68356", "7c_0.java"),
            new MixinDescriptor("7j", "class_10151", "method_62945(Lnet/minecraft/class_10151$class_10153;Lnet/minecraft/class_3300;Lnet/minecraft/class_3695;)V", "7j.java"),
            new MixinDescriptor("7n_0", "class_304", "unresolved", "7n_0.java"),
            new MixinDescriptor("7q_0", "class_3568", "<init>;method_15558;method_15512", "7q_0.java"),
            new MixinDescriptor("9A", "class_4604", "unresolved", "9A.java"),
            new MixinDescriptor("9B", "class_1297", "method_5871;method_5872;method_33332;method_18376", "9B.java"),
            new MixinDescriptor("9D", "class_268", "method_1142(Lnet/minecraft/class_270;Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;", "9D.java"),
            new MixinDescriptor("9E", "class_6793", "unresolved", "9E.java"),
            new MixinDescriptor("9U", "unresolved", "unresolved", "9U.java"),
            new MixinDescriptor("9f_0", "class_310", "unresolved", "9f_0.java"),
            new MixinDescriptor("9i_0", "class_5868", "<init>;<init>", "9i_0.java"),
            new MixinDescriptor("9j", "class_1309", "method_55694;method_6028", "9j.java"),
            new MixinDescriptor("9o_0", "unresolved", "unresolved", "9o_0.java"),
            new MixinDescriptor("9s_0", "class_636", "unresolved", "9s_0.java"),
            new MixinDescriptor("9w_0", "class_12155", "method_75432", "9w_0.java"),
            new MixinDescriptor("9y_0", "class_6795", "unresolved", "9y_0.java")
    );

    public static MixinDescriptor byOriginal(String original) {
        for (MixinDescriptor descriptor : MIXINS) {
            if (descriptor.originalClass().equals(original)) {
                return descriptor;
            }
        }
        return null;
    }
}
