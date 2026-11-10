/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.0B;
import dev.krypton.4x_0;
import dev.krypton.Constants;
import dev.krypton.d;
import java.lang.invoke.MethodHandles;
import java.util.Set;

/*
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 * Renamed from dev.krypton.4z
 */
public class 4z_0
extends 4x_0 {
    private static final long a = d.a(4962806815384524002L, 5256449296445189725L, MethodHandles.lookup().lookupClass()).a(246799528286816L);
    private static transient /* synthetic */ String wbTBCKiKaB = "lM3yomD3/zFS+FVpF7dMyJMFiBc3gyeJo7/AqXBycJU=";

    public 4z_0(int n, long l, Set set) {
        long l2 = l = a ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4z_0.class, 21677))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4z_0.class, 21678));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4z_0.class, 21679))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4z_0.class, 21680));
        Object[] objectArray = new Object[1];
        objectArray[0] = l4;
        super(n, 0B.1(objectArray), set, l3);
    }
}

