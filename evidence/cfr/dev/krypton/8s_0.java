/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_11908
 *  net.minecraft.class_11909
 *  net.minecraft.class_1799
 *  net.minecraft.class_1935
 */
package dev.krypton;

import dev.krypton.0L;
import dev.krypton.2Q;
import dev.krypton.2l_0;
import dev.krypton.38;
import dev.krypton.3h;
import dev.krypton.4h_0;
import dev.krypton.4j_0;
import dev.krypton.5m_0;
import dev.krypton.Constants;
import dev.krypton.d;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_1799;
import net.minecraft.class_1935;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 * Renamed from dev.krypton.8s
 */
public class 8s_0
extends 0L {
    private final 4j_0 7;
    private final 4h_0 7S;
    private final int 0;
    private final float 1 = 3.0f;
    private final 2l_0 0a;
    private final 2l_0 3;
    private final 2l_0 02;
    private final float 5 = 0.002f;
    private float 4;
    private static final long a;
    private static final long[] d;
    private static final Integer[] e;
    private static final Map f;
    private static final Object[] j;
    private static final String[] k;
    private static transient /* synthetic */ String IGfycXVWGB = "lM3yomD3/zFS+FVpF7dMyJMFiBc3gyeJo7/AqXBycJU=";

    public 8s_0(5m_0 m_0, 4j_0 j_0, long l, short s, 4h_0 h_0, int n) {
        float f;
        8s_0 s_0;
        long l2;
        block4: {
            block5: {
                long l3 = l2 = (l << 16 | (long)s << 48 >>> 48) ^ a;
                long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46867))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46868));
                long l5 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46869))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46870));
                long l6 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46871))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46872));
                super(m_0, j_0, l4, n);
                this.0 = (int)8s_0.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8s_0.class, 5510)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46873)) ^ l2));
                this.1 =  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 8s_0.class, 892);
                String[] stringArray = 38.9();
                try {
                    try {
                        this.0a = new 2l_0((int)8s_0.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8s_0.class, 5511)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46874)) ^ l2)), (int)8s_0.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8s_0.class, 5512)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46875)) ^ l2)), l6, (int)8s_0.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8s_0.class, 5513)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46876)) ^ l2)));
                        this.3 = new 2l_0((int)8s_0.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8s_0.class, 5514)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46877)) ^ l2)), (int)8s_0.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8s_0.class, 5515)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46878)) ^ l2)), l6, (int)8s_0.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8s_0.class, 5516)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46879)) ^ l2)));
                        this.02 = new 2l_0((int)8s_0.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8s_0.class, 5517)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46880)) ^ l2)), (int)8s_0.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8s_0.class, 5518)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46881)) ^ l2)), l6, (int)8s_0.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8s_0.class, 5519)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46882)) ^ l2)));
                        s_0 = this;
                        f =  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 8s_0.class, 893);
                        if (stringArray == null) break block4;
                        s_0.5 = f;
                        8s_0.c("R", (Object)this, (float)( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 8s_0.class, 894)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46883)), (long)l2);
                        this.7 = j_0;
                        this.7S = h_0;
                        s_0 = this;
                        if (8s_0.c("S", (Object)j_0, (long)l5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46884)), (long)l2) == false) break block5;
                    }
                    catch (2Q q) {
                        throw 8s_0.a(q);
                    }
                    f =  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 8s_0.class, 895);
                    break block4;
                }
                catch (2Q q) {
                    throw 8s_0.a(q);
                }
            }
            f =  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 8s_0.class, 896);
        }
        8s_0.c("R", (Object)s_0, (float)f, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46885)), (long)l2);
    }

    @Override
    protected void 7(Object[] objectArray) {
        float f;
        3h h = (3h)objectArray[0];
        long l = (Long)objectArray[3];
        float f2 = ((Float)objectArray[4]).floatValue();
        long l2 = l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46886))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46887));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46888))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46889));
        long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46890))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46891));
        long l6 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46892))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46893));
        long l7 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46894))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46895));
        long l8 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46896))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46897));
        long l9 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46898))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46899));
        long l10 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46900))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46901));
        long l11 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46902))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46903));
        long l12 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46904))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46905));
        long l13 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46906))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46907));
        float f3 = f2 * ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 8s_0.class, 897));
        try {
            f = 8s_0.c("S", (Object)8s_0.c("\u00d8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46908)), (long)l), (long)l10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46909)), (long)l) != false ? ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 8s_0.class, 898)) : ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 8s_0.class, 899));
        }
        catch (2Q q) {
            throw 8s_0.a(q);
        }
        float f4 = f;
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = (double)f3;
        objectArray2[3] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8s_0.class, 2650);
        objectArray2[2] = l4;
        objectArray2[1] = (double)f4;
        objectArray2[0] = (double)8s_0.c("\u00d8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46910)), (long)l);
        8s_0.c("R", (Object)this, (float)((float)8s_0.c("\u00e9", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46911)), (long)l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46912)), (long)l);
        Object[] objectArray3 = new Object[4];
        objectArray3[3] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8s_0.class, 2652);
        objectArray3[2] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8s_0.class, 2651);
        objectArray3[1] = l12;
        objectArray3[0] = (double)8s_0.c("\u00d8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46913)), (long)l);
        8s_0.c("R", (Object)this, (float)((float)8s_0.c("\u00e9", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46914)), (long)l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46915)), (long)l);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l7;
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l13;
        Object[] objectArray6 = new Object[3];
        objectArray6[2] = (double)8s_0.c("S", (Object)this, (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46917)), (long)l);
        objectArray6[1] = l3;
        objectArray6[0] = (double)8s_0.c("S", (Object)this, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46916)), (long)l);
        CallSite callSite = 8s_0.c("S", (Object)h, (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46918)), (long)l);
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l8;
        Object[] objectArray8 = new Object[1];
        objectArray8[0] = l11;
        Object[] objectArray9 = new Object[5];
        objectArray9[4] = 8s_0.c("\u00e7", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46922)), (long)l);
        objectArray9[3] = l5;
        objectArray9[2] = (double)callSite;
        objectArray9[1] = (double)(8s_0.c("S", (Object)this, (Object)objectArray8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46920)), (long)l) + 8s_0.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8s_0.class, 5520)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46921)) ^ l)));
        objectArray9[0] = 8s_0.c("S", (Object)this, (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46919)), (long)l);
        8s_0.c("S", (Object)h, (Object)objectArray9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46923)), (long)l);
        Object[] objectArray10 = new Object[2];
        objectArray10[1] = h;
        objectArray10[0] = l9;
        8s_0.c("S", (Object)this, (Object)objectArray10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46924)), (long)l);
        Object[] objectArray11 = new Object[2];
        objectArray11[1] = h;
        objectArray11[0] = l6;
        8s_0.c("S", (Object)this, (Object)objectArray11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46925)), (long)l);
    }

    private void 25(Object[] objectArray) {
        block6: {
            3h h = (3h)objectArray[1];
            long l = (Long)objectArray[0];
            long l2 = l = a ^ l;
            long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46926))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46927));
            long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46928))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46929));
            int n = (int)(l4 >>> 56);
            int n2 = (int)(l4 << 8 >>> 32);
            int n3 = (int)(l4 << 40 >>> 40);
            long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46930))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46931));
            int n4 = (int)(l5 >>> 48);
            long l6 = l5 << 16 >>> 16;
            long l7 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46932))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46933));
            long l8 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46934))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46935));
            long l9 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46936))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46937));
            long l10 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46938))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46939));
            long l11 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46940))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46941));
            long l12 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46942))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46943));
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l8;
            reference var43_16 = 8s_0.c("S", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46944)), (long)l) + 8s_0.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8s_0.class, 5521)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46945)) ^ l));
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l12;
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l9;
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = l10;
            reference var44_17 = 8s_0.c("S", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46946)), (long)l) + 8s_0.c("S", (Object)this, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46947)), (long)l) + 8s_0.c("\u00d8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46948)), (long)l) + 8s_0.c("S", (Object)this, (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46949)), (long)l) / 2 - 8s_0.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8s_0.class, 5522)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46950)) ^ l));
            String[] stringArray = 38.9();
            Object[] objectArray6 = new Object[10];
            objectArray6[9] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8s_0.class, 2656);
            objectArray6[8] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8s_0.class, 2655);
            objectArray6[7] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8s_0.class, 2654);
            objectArray6[6] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8s_0.class, 2653);
            objectArray6[5] = (double)(var44_17 + 8s_0.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8s_0.class, 5524)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46953)) ^ l)));
            objectArray6[4] = (double)(var43_16 + 8s_0.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8s_0.class, 5523)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46952)) ^ l)));
            objectArray6[3] = (double)var44_17;
            objectArray6[2] = (double)var43_16;
            objectArray6[1] = 8s_0.c("\u00d8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46951)), (long)l);
            objectArray6[0] = l3;
            8s_0.c("S", (Object)h, (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46954)), (long)l);
            Object[] objectArray7 = new Object[10];
            objectArray7[9] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8s_0.class, 2660);
            objectArray7[8] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8s_0.class, 2659);
            objectArray7[7] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8s_0.class, 2658);
            objectArray7[6] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8s_0.class, 2657);
            objectArray7[5] = (double)(var44_17 + 8s_0.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8s_0.class, 5526)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46957)) ^ l)) - true);
            objectArray7[4] = (double)(var43_16 + 8s_0.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8s_0.class, 5525)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46956)) ^ l)) - true);
            objectArray7[3] = (double)(var44_17 + true);
            objectArray7[2] = (double)(var43_16 + true);
            objectArray7[1] = 8s_0.c("\u00d8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46955)), (long)l);
            objectArray7[0] = l3;
            8s_0.c("S", (Object)h, (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46958)), (long)l);
            if (8s_0.c("\u00d8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46959)), (long)l) > ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 8s_0.class, 900))) {
                8s_0 s_0;
                block5: {
                    Object[] objectArray8 = new Object[2];
                    objectArray8[1] = l6;
                    objectArray8[0] = (int)((short)n4);
                    Object[] objectArray9 = new Object[3];
                    objectArray9[2] = n3;
                    objectArray9[1] = n2;
                    objectArray9[0] = (int)((byte)n);
                    Object[] objectArray10 = new Object[1];
                    objectArray10[0] = l7;
                    2l_0 l_0 = new 2l_0((int)8s_0.c("S", (Object)8s_0.c("\u00d8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46960)), (long)l), (Object)objectArray8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46961)), (long)l), (int)8s_0.c("S", (Object)8s_0.c("\u00d8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46962)), (long)l), (Object)objectArray9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46963)), (long)l), (int)8s_0.c("S", (Object)8s_0.c("\u00d8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46964)), (long)l), (Object)objectArray10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46965)), (long)l), (int)(( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 8s_0.class, 901)) * 8s_0.c("\u00d8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46966)), (long)l)), l11);
                    float f =  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 8s_0.class, 902);
                    float f2 = (float)(var43_16 + 2) + f * (( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 8s_0.class, 903)) - 8s_0.c("\u00d8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46967)), (long)l)) / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 8s_0.class, 904));
                    float f3 = (float)(var44_17 + 2) + f * (( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 8s_0.class, 905)) - 8s_0.c("\u00d8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46968)), (long)l)) / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 8s_0.class, 906));
                    try {
                        try {
                            Object[] objectArray11 = new Object[10];
                            objectArray11[9] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8s_0.class, 2664);
                            objectArray11[8] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8s_0.class, 2663);
                            objectArray11[7] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8s_0.class, 2662);
                            objectArray11[6] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8s_0.class, 2661);
                            objectArray11[5] = (double)(f3 + f * 8s_0.c("\u00d8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46970)), (long)l));
                            objectArray11[4] = (double)(f2 + f * 8s_0.c("\u00d8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46969)), (long)l));
                            objectArray11[3] = (double)f3;
                            objectArray11[2] = (double)f2;
                            objectArray11[1] = l_0;
                            objectArray11[0] = l3;
                            8s_0.c("S", (Object)h, (Object)objectArray11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46971)), (long)l);
                            s_0 = this;
                            if (stringArray == null) break block5;
                            if (!(8s_0.c("\u00d8", (Object)s_0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46972)), (long)l) > ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 8s_0.class, 907)))) break block6;
                        }
                        catch (2Q q) {
                            throw 8s_0.a(q);
                        }
                        s_0 = this;
                    }
                    catch (2Q q) {
                        throw 8s_0.a(q);
                    }
                }
                reference var49_23 = (8s_0.c("\u00d8", (Object)s_0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46973)), (long)l) - ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 8s_0.class, 908))) * ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 8s_0.class, 909));
                Object[] objectArray12 = new Object[2];
                objectArray12[1] = l6;
                objectArray12[0] = (int)((short)n4);
                Object[] objectArray13 = new Object[3];
                objectArray13[2] = n3;
                objectArray13[1] = n2;
                objectArray13[0] = (int)((byte)n);
                Object[] objectArray14 = new Object[1];
                objectArray14[0] = l7;
                double d2 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8s_0.class, 2668);
                double d3 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8s_0.class, 2667);
                double d4 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8s_0.class, 2666);
                double d5 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8s_0.class, 2665);
                double d6 = (double)(var44_17 + 8s_0.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8s_0.class, 5528)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46981)) ^ l)) + true);
                double d7 = (double)(var43_16 + 8s_0.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8s_0.class, 5527)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46980)) ^ l)) + true);
                double d8 = (double)(var44_17 - true);
                double d9 = (double)(var43_16 - true);
                2l_0 l_0 = new 2l_0((int)8s_0.c("S", (Object)8s_0.c("\u00d8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46974)), (long)l), (Object)objectArray12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46975)), (long)l), (int)8s_0.c("S", (Object)8s_0.c("\u00d8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46976)), (long)l), (Object)objectArray13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46977)), (long)l), (int)8s_0.c("S", (Object)8s_0.c("\u00d8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46978)), (long)l), (Object)objectArray14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46979)), (long)l), (int)(( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 8s_0.class, 910)) * var49_23), l11);
                Object[] objectArray15 = new Object[10];
                objectArray15[9] = d2;
                objectArray15[8] = d3;
                objectArray15[7] = d4;
                objectArray15[6] = d5;
                objectArray15[5] = d6;
                objectArray15[4] = d7;
                objectArray15[3] = d8;
                objectArray15[2] = d9;
                objectArray15[1] = l_0;
                objectArray15[0] = l3;
                8s_0.c("S", (Object)h, (Object)objectArray15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46982)), (long)l);
            }
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private void 2f(Object[] var1_1) {
        block9: {
            block7: {
                var2_2 = (3h)var1_1[1];
                var3_3 = (Long)var1_1[0];
                v0 = var3_3 = 8s_0.a ^ var3_3;
                v1 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46983))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46984));
                var5_4 = (int)(v1 >>> 48);
                var6_5 = v1 << 16 >>> 16;
                var8_6 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46985))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46986));
                var10_7 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46987))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46988));
                var12_8 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46989))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46990));
                var14_9 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46991))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46992));
                var16_10 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46993))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46994));
                var18_11 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46995))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46996));
                var20_12 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46997))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46998));
                var22_13 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 46999))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47000));
                var24_14 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47001))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47002));
                var26_15 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47003))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47004));
                var28_16 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47005))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47006));
                var30_17 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47007))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47008));
                var33_18 = 8s_0.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8s_0.class, 5529)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47009)) ^ var3_3));
                v2 = new Object[1];
                v2[0] = var16_10;
                v3 = new Object[1];
                v3[0] = var22_13;
                var34_19 = 8s_0.c("S", (Object)this, (Object)v2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47010)), (long)var3_3) + 8s_0.c("S", (Object)this, (Object)v3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47011)), (long)var3_3) - var33_18 - 8s_0.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8s_0.class, 5530)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47012)) ^ var3_3));
                v4 = new Object[1];
                v4[0] = var20_12;
                v5 = new Object[1];
                v5[0] = var26_15;
                v6 = new Object[1];
                v6[0] = var28_16;
                var35_20 = 8s_0.c("S", (Object)this, (Object)v4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47013)), (long)var3_3) + 8s_0.c("S", (Object)this, (Object)v5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47014)), (long)var3_3) + 8s_0.c("\u00d8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47015)), (long)var3_3) + 8s_0.c("S", (Object)this, (Object)v6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47016)), (long)var3_3) / 2;
                var36_21 = var35_20 - var33_18 / 2;
                var32_22 = 38.9();
                v7 = new Object[7];
                v7[6] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8s_0.class, 2669);
                v7[5] = (double)(var36_21 + var33_18);
                v7[4] = (double)(var34_19 + var33_18);
                v7[3] = (double)var36_21;
                v7[2] = var24_14;
                v7[1] = (double)var34_19;
                v7[0] = 8s_0.c("\u00d8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47017)), (long)var3_3);
                8s_0.c("S", (Object)var2_2, (Object)v7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47018)), (long)var3_3);
                v8 = new Object[1];
                v8[0] = var14_9;
                var37_23 = 8s_0.c("S", (Object)8s_0.c("\u00d8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47019)), (long)var3_3), (Object)v8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47020)), (long)var3_3);
                try {
                    v9 = var37_23;
                    if (var32_22 == null) break block7;
                    if (v9 != null) {
                    }
                    ** GOTO lbl92
                }
                catch (2Q v10) {
                    throw 8s_0.a(v10);
                }
                v9 = var37_23;
            }
            try {
                block8: {
                    try {
                        if (v9 == 8s_0.c("\u00e7", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47021)), (long)var3_3)) break block8;
                        v11 = new Object[1];
                        v11[0] = var18_11;
                        v12 = new Object[6];
                        v12[5] = (int)(var36_21 + 3);
                        v12[4] = var6_5;
                        v12[3] = (int)((char)var5_4);
                        v12[2] = (int)(var34_19 + 3);
                        v12[1] = new class_1799((class_1935)var37_23);
                        v12[0] = 8s_0.c("S", (Object)var2_2, (Object)v11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47022)), (long)var3_3);
                        8s_0.c("\u00e9", (Object)v12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47023)), (long)var3_3);
                        if (var32_22 != null) break block9;
                    }
                    catch (2Q v13) {
                        throw 8s_0.a(v13);
                    }
                }
                v14 = new Object[2];
                v14[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28723);
                v14[0] = var12_8;
                v15 = new Object[3];
                v15[2] = (double)var33_18;
                v15[1] = var8_6;
                v15[0] = (double)var36_21;
                v16 = new Object[5];
                v16[4] = new 2l_0((int)8s_0.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8s_0.class, 5531)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47026)) ^ var3_3)), (int)8s_0.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8s_0.class, 5532)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47027)) ^ var3_3)), (int)8s_0.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8s_0.class, 5533)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47028)) ^ var3_3)), (int)8s_0.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8s_0.class, 5534)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47029)) ^ var3_3)), var30_17);
                v16[3] = var10_7;
                v16[2] = (double)8s_0.c("S", (Object)var2_2, (Object)v15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47025)), (long)var3_3);
                v16[1] = (double)var34_19 + ((double)var33_18 - 8s_0.c("S", (Object)var2_2, (Object)v14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47024)), (long)var3_3)) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8s_0.class, 2670));
                v16[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28722);
                8s_0.c("S", (Object)var2_2, (Object)v16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47030)), (long)var3_3);
            }
            catch (2Q v17) {
                throw 8s_0.a(v17);
            }
        }
    }

    private boolean 3(Object[] objectArray) {
        int n;
        block18: {
            block15: {
                reference v12;
                double d2;
                String[] stringArray;
                block17: {
                    reference var25_16;
                    CallSite callSite;
                    double d3;
                    int n2;
                    block16: {
                        double d4;
                        block14: {
                            long l;
                            n2 = (Integer)objectArray[1];
                            double d5 = (Double)objectArray[0];
                            d3 = (Double)objectArray[3];
                            long l2 = (Long)objectArray[2];
                            long l3 = l = ((long)n2 << 48 | l2 << 16 >>> 16) ^ a;
                            long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47031))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47032));
                            long l5 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47033))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47034));
                            long l6 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47035))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47036));
                            long l7 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47037))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47038));
                            long l8 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47039))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47040));
                            callSite = 8s_0.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8s_0.class, 5535)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47041)) ^ l));
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l5;
                            Object[] objectArray3 = new Object[1];
                            objectArray3[0] = l4;
                            reference var23_13 = 8s_0.c("S", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47042)), (long)l) + 8s_0.c("S", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47043)), (long)l) - callSite - 8s_0.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8s_0.class, 5536)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47044)) ^ l));
                            Object[] objectArray4 = new Object[1];
                            objectArray4[0] = l8;
                            Object[] objectArray5 = new Object[1];
                            objectArray5[0] = l6;
                            Object[] objectArray6 = new Object[1];
                            objectArray6[0] = l7;
                            reference var24_14 = 8s_0.c("S", (Object)this, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47045)), (long)l) + 8s_0.c("S", (Object)this, (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47046)), (long)l) + 8s_0.c("\u00d8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47047)), (long)l) + 8s_0.c("S", (Object)this, (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47048)), (long)l) / 2;
                            stringArray = 38.9();
                            var25_16 = var24_14 - callSite / 2;
                            try {
                                try {
                                    try {
                                        double d4 = d5;
                                        d4 = (double)var23_13;
                                        if (stringArray == null) break block14;
                                        if (!(d2 >= d4)) break block15;
                                    }
                                    catch (2Q q) {
                                        throw 8s_0.a(q);
                                    }
                                    d2 = d5;
                                    if (n2 < 0 || stringArray == null) break block16;
                                }
                                catch (2Q q) {
                                    throw 8s_0.a(q);
                                }
                                d4 = (double)(var23_13 + callSite);
                            }
                            catch (2Q q) {
                                throw 8s_0.a(q);
                            }
                        }
                        try {
                            if (!(d2 <= d4)) break block15;
                            d2 = d3;
                        }
                        catch (2Q q) {
                            throw 8s_0.a(q);
                        }
                    }
                    try {
                        try {
                            v12 = var25_16;
                            if (n2 < 0 || stringArray == null) break block17;
                            if (!(d2 >= (double)v12)) break block15;
                        }
                        catch (2Q q) {
                            throw 8s_0.a(q);
                        }
                        d2 = d3;
                        v12 = var25_16 + callSite;
                    }
                    catch (2Q q) {
                        throw 8s_0.a(q);
                    }
                }
                try {
                    double d5 = d2 - (double)v12;
                    n = d5 == 0.0 ? 0 : (d5 < 0.0 ? -1 : 1);
                    if (stringArray == null) break block18;
                    if (n > 0) break block15;
                }
                catch (2Q q) {
                    throw 8s_0.a(q);
                }
                n = 1;
                break block18;
            }
            n = 0;
        }
        return n != 0;
    }

    @Override
    public void 6L(Object[] objectArray) {
        Object[] objectArray2;
        8s_0 s_0;
        block12: {
            long l;
            class_11908 class_119082;
            block10: {
                block11: {
                    long l2 = (Long)objectArray[0];
                    class_119082 = (class_11908)objectArray[1];
                    long l3 = l2;
                    long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47049))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47050));
                    l = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47051))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47052));
                    long l5 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47053))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47054));
                    String[] stringArray = 38.9();
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        s_0 = this;
                                        if (stringArray == null) break block10;
                                        if (8s_0.c("\u00d8", (Object)s_0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47055)), (long)l2) == false) break block11;
                                    }
                                    catch (2Q q) {
                                        throw 8s_0.a(q);
                                    }
                                    s_0 = this;
                                    objectArray2 = stringArray;
                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47056)) <= l2) break block12;
                                    if (objectArray2 == null) break block10;
                                }
                                catch (2Q q) {
                                    throw 8s_0.a(q);
                                }
                                if (8s_0.c("\u00d8", (Object)8s_0.c("\u00d8", (Object)s_0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47057)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47058)), (long)l2) == false) break block11;
                            }
                            catch (2Q q) {
                                throw 8s_0.a(q);
                            }
                            if (8s_0.c("S", (Object)class_119082, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47059)), (long)l2) != 8s_0.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8s_0.class, 5537)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47060)) ^ l2))) break block11;
                        }
                        catch (2Q q) {
                            throw 8s_0.a(q);
                        }
                        Object[] objectArray3 = new Object[1];
                        objectArray3[0] = l5;
                        Object[] objectArray4 = new Object[2];
                        objectArray4[1] = (boolean)8s_0.c("S", (Object)8s_0.c("\u00d8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47062)), (long)l2), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47063)), (long)l2);
                        objectArray4[0] = l4;
                        8s_0.c("S", (Object)8s_0.c("\u00d8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47061)), (long)l2), (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47064)), (long)l2);
                    }
                    catch (2Q q) {
                        throw 8s_0.a(q);
                    }
                }
                s_0 = this;
            }
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = class_119082;
            objectArray2 = objectArray5;
            objectArray5[0] = l;
        }
        super.6L(objectArray2);
    }

    @Override
    public void 2(Object[] objectArray) {
        8s_0 s_0;
        long l;
        class_11909 class_119092;
        boolean bl;
        block15: {
            block16: {
                8s_0 s_02;
                long l2;
                long l3;
                block18: {
                    CallSite callSite;
                    String[] stringArray;
                    long l4;
                    block17: {
                        bl = (Boolean)objectArray[2];
                        class_119092 = (class_11909)objectArray[1];
                        l3 = (Long)objectArray[0];
                        long l5 = l3;
                        long l6 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47065))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47066));
                        long l7 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47067))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47068));
                        int n = (int)(l7 >>> 48);
                        long l8 = l7 << 16 >>> 16;
                        l = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47069))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47070));
                        l2 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47071))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47072));
                        l4 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47073))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47074));
                        stringArray = 38.9();
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            s_0 = this;
                                            if (stringArray == null) break block15;
                                            Object[] objectArray2 = new Object[3];
                                            objectArray2[2] = (double)8s_0.c("S", (Object)class_119092, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47076)), (long)l3);
                                            objectArray2[1] = (double)8s_0.c("S", (Object)class_119092, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47075)), (long)l3);
                                            objectArray2[0] = l6;
                                            if (8s_0.c("S", (Object)s_0, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47077)), (long)l3) == false) break block16;
                                        }
                                        catch (2Q q) {
                                            throw 8s_0.a(q);
                                        }
                                        callSite = 8s_0.c("S", (Object)class_119092, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47078)), (long)l3);
                                        if (l3 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47079)) || stringArray == null) break block17;
                                    }
                                    catch (2Q q) {
                                        throw 8s_0.a(q);
                                    }
                                    if (callSite != false) break block16;
                                }
                                catch (2Q q) {
                                    throw 8s_0.a(q);
                                }
                                s_02 = this;
                                if (stringArray != null) {
                                }
                                break block18;
                            }
                            catch (2Q q) {
                                throw 8s_0.a(q);
                            }
                            Object[] objectArray3 = new Object[4];
                            objectArray3[3] = (double)8s_0.c("S", (Object)class_119092, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47081)), (long)l3);
                            objectArray3[2] = l8;
                            objectArray3[1] = (int)((char)n);
                            objectArray3[0] = (double)8s_0.c("S", (Object)class_119092, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47080)), (long)l3);
                            callSite = 8s_0.c("S", (Object)s_02, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47082)), (long)l3);
                        }
                        catch (2Q q) {
                            throw 8s_0.a(q);
                        }
                    }
                    try {
                        block19: {
                            try {
                                if (callSite == false) break block19;
                                Object[] objectArray4 = new Object[2];
                                objectArray4[1] = l4;
                                objectArray4[0] = 8s_0.c("\u00d8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47084)), (long)l3);
                                8s_0.c("S", (Object)8s_0.c("\u00e7", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47083)), (long)l3), (Object)8s_0.c("\u00e9", (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47085)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47086)), (long)l3);
                                if (stringArray != null) break block16;
                            }
                            catch (2Q q) {
                                throw 8s_0.a(q);
                            }
                        }
                        s_02 = this;
                    }
                    catch (2Q q) {
                        throw 8s_0.a(q);
                    }
                }
                Object[] objectArray5 = new Object[1];
                objectArray5[0] = l2;
                8s_0.c("S", (Object)8s_0.c("\u00d8", (Object)s_02, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47087)), (long)l3), (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47088)), (long)l3);
            }
            s_0 = this;
        }
        Object[] objectArray6 = new Object[3];
        objectArray6[2] = bl;
        objectArray6[1] = class_119092;
        objectArray6[0] = l;
        super.2(objectArray6);
    }

    @Override
    public void 8(Object[] objectArray) {
        float f;
        8s_0 s_0;
        long l = (Long)objectArray[0];
        long l2 = l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47089))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47090));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47091))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47092));
        try {
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l4;
            super.8(objectArray2);
            s_0 = this;
            f = 8s_0.c("S", (Object)8s_0.c("\u00d8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47093)), (long)l), (long)l3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47094)), (long)l) != false ? ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 8s_0.class, 911)) : ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 8s_0.class, 912));
        }
        catch (2Q q) {
            throw 8s_0.a(q);
        }
        8s_0.c("R", (Object)s_0, (float)f, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47095)), (long)l);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                8s_0.a = dev.krypton.d.a(-6526797962145948679L, -5417464860538708946L, MethodHandles.lookup().lookupClass()).a(202322779777272L);
                8s_0.j = new Object[101];
                8s_0.k = new String[101];
                8s_0.b();
                8s_0.f = new HashMap<K, V>(13);
                var0 = 8s_0.a ^ 83690505631483L;
                var2_1 = Cipher.getInstance("DES/CBC/NoPadding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var0 >>> 56);
                for (var3_2 = 1; var3_2 < 8; ++var3_2) {
                    v2 = v2;
                    v2[var3_2] = (byte)(var0 << var3_2 * 8 >>> 56);
                }
                var2_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var8_3 = new long[21];
                var5_4 = 0;
                var6_5 = "\u009at \u00d4J\u001e\u009a\u00b6cT\u00ad\u008a4U\u00db,\u008a\u001b\u00b2>.\u00bc+\u00f7\u00fb}k7\u00a8\u00cc\u009e$d\u008e\u00c6\u0016\u008d\u000f\u00c8!\u008f\u0089I\u009d\u001ab\u00bc\u00cdc3\u00acEl\u00eb\u00ee\u00f9\u0081;\u00df\u001bc\u009c\u00c9\u00bek\u00cbHK\u0007Xp\u00f6\u001er\u008a\u00a7!\u00d6\u00d0\u00bdJ\tp\u0087e\u00ed\u009f\u009f\u00ec\u00f8\u00c3\u00bbX\u00f1\u00bf\u00d7Q\u00c4UO\u00b1\u0099\u00ab%yA=\u00c8~\u00a3k\u00d42\u00bf\u0084\f\u00ba\"\u009fN!\u00cbL\u0006\u00e4\u00fdf\u0088@4\u001d\u00d3\u00c6B\u00d6Rs\u0092\u008fJ\u00ea\u00b5,\"\u0088\u00d1\u0090\u001e\u00ac\u00c6p\u00e6";
                var7_6 = "\u009at \u00d4J\u001e\u009a\u00b6cT\u00ad\u008a4U\u00db,\u008a\u001b\u00b2>.\u00bc+\u00f7\u00fb}k7\u00a8\u00cc\u009e$d\u008e\u00c6\u0016\u008d\u000f\u00c8!\u008f\u0089I\u009d\u001ab\u00bc\u00cdc3\u00acEl\u00eb\u00ee\u00f9\u0081;\u00df\u001bc\u009c\u00c9\u00bek\u00cbHK\u0007Xp\u00f6\u001er\u008a\u00a7!\u00d6\u00d0\u00bdJ\tp\u0087e\u00ed\u009f\u009f\u00ec\u00f8\u00c3\u00bbX\u00f1\u00bf\u00d7Q\u00c4UO\u00b1\u0099\u00ab%yA=\u00c8~\u00a3k\u00d42\u00bf\u0084\f\u00ba\"\u009fN!\u00cbL\u0006\u00e4\u00fdf\u0088@4\u001d\u00d3\u00c6B\u00d6Rs\u0092\u008fJ\u00ea\u00b5,\"\u0088\u00d1\u0090\u001e\u00ac\u00c6p\u00e6".length();
                var4_7 = 0;
                while (true) {
                    var9_8 = var6_5.substring(var4_7, var4_7 += 8).getBytes("ISO-8859-1");
                    v3 = var8_3;
                    v4 = var5_4++;
                    v5 = ((long)var9_8[0] & 255L) << 56 | ((long)var9_8[1] & 255L) << 48 | ((long)var9_8[2] & 255L) << 40 | ((long)var9_8[3] & 255L) << 32 | ((long)var9_8[4] & 255L) << 24 | ((long)var9_8[5] & 255L) << 16 | ((long)var9_8[6] & 255L) << 8 | (long)var9_8[7] & 255L;
                    v6 = -1;
                    break block8;
                    break;
                }
lbl29:
                // 1 sources

                while (true) {
                    v3[v4] = v7;
                    if (var4_7 < var7_6) ** continue;
                    var6_5 = "\u0019}+\u00a8U\u0099\r\u0013:f\u0093\b\u00f4B\u0004\u00fc";
                    var7_6 = "\u0019}+\u00a8U\u0099\r\u0013:f\u0093\b\u00f4B\u0004\u00fc".length();
                    var4_7 = 0;
                    while (true) {
                        var9_8 = var6_5.substring(var4_7, var4_7 += 8).getBytes("ISO-8859-1");
                        v3 = var8_3;
                        v4 = var5_4++;
                        v5 = ((long)var9_8[0] & 255L) << 56 | ((long)var9_8[1] & 255L) << 48 | ((long)var9_8[2] & 255L) << 40 | ((long)var9_8[3] & 255L) << 32 | ((long)var9_8[4] & 255L) << 24 | ((long)var9_8[5] & 255L) << 16 | ((long)var9_8[6] & 255L) << 8 | (long)var9_8[7] & 255L;
                        v6 = 0;
                        break block8;
                        break;
                    }
                    break;
                }
lbl42:
                // 1 sources

                while (true) {
                    v3[v4] = v7;
                    if (var4_7 < var7_6) ** continue;
                    break block9;
                    break;
                }
            }
            var10_9 = v5;
            var12_10 = var2_1.doFinal(new byte[]{(byte)(var10_9 >>> 56), (byte)(var10_9 >>> 48), (byte)(var10_9 >>> 40), (byte)(var10_9 >>> 32), (byte)(var10_9 >>> 24), (byte)(var10_9 >>> 16), (byte)(var10_9 >>> 8), (byte)var10_9});
            v7 = ((long)var12_10[0] & 255L) << 56 | ((long)var12_10[1] & 255L) << 48 | ((long)var12_10[2] & 255L) << 40 | ((long)var12_10[3] & 255L) << 32 | ((long)var12_10[4] & 255L) << 24 | ((long)var12_10[5] & 255L) << 16 | ((long)var12_10[6] & 255L) << 8 | (long)var12_10[7] & 255L;
            switch (v6) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl55:
                // 1 sources

                ** continue;
            }
        }
        8s_0.d = var8_3;
        8s_0.e = new Integer[21];
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47096))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8s_0.class, 5538));
        if (e[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = d[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])f.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28724)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28725)), new IvParameterSpec(new byte[8])};
                    f.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28726), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8s_0.class, 5539))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8s_0.class, 5540))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8s_0.class, 5541))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8s_0.class, 5542));
            8s_0.e[n2] = n3;
        }
        return e[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 8s_0.a(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28727)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28728)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28729)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (k[n3] != null) {
            return n3;
        }
        Object object = j[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 53;
            case 1 -> 61;
            case 2 -> 14;
            case 3 -> 37;
            case 4 -> 46;
            case 5 -> 13;
            case 6 -> 25;
            case 7 -> 54;
            case 8 -> 18;
            case 9 -> 20;
            case 10 -> 48;
            case 11 -> 17;
            case 12 -> 50;
            case 13 -> 2;
            case 14 -> 33;
            case 15 -> 42;
            case 16 -> 57;
            case 17 -> 51;
            case 18 -> 47;
            case 19 -> 32;
            case 20 -> 19;
            case 21 -> 56;
            case 22 -> 8;
            case 23 -> 3;
            case 24 -> 12;
            case 25 -> 4;
            case 26 -> 9;
            case 27 -> 60;
            case 28 -> 28;
            case 29 -> 10;
            case 30 -> 55;
            case 31 -> 0;
            case 32 -> 39;
            case 33 -> 52;
            case 34 -> 31;
            case 35 -> 38;
            case 36 -> 44;
            case 37 -> 27;
            case 38 -> 15;
            case 39 -> 43;
            case 40 -> 41;
            case 41 -> 58;
            case 42 -> 6;
            case 43 -> 21;
            case 44 -> 5;
            case 45 -> 23;
            case 46 -> 63;
            case 47 -> 7;
            case 48 -> 35;
            case 49 -> 62;
            case 50 -> 24;
            case 51 -> 45;
            case 52 -> 29;
            case 53 -> 26;
            case 54 -> 11;
            case 55 -> 34;
            case 56 -> 49;
            case 57 -> 40;
            case 58 -> 30;
            case 59 -> 1;
            case 60 -> 22;
            case 61 -> 36;
            case 62 -> 16;
            default -> 59;
        };
        int[] nArray = new int[6];
        int n5 = 0;
        while (n5 < 6) {
            n2 = 7 * (5 - n5);
            n = (int)(l >>> n2 & 0x7FL);
            if ((n -= n4) < 0) {
                n += 128;
            }
            nArray[n5] = n;
            ++n5;
        }
        char[] cArray = ((String)object).toCharArray();
        n2 = 0;
        while (n2 < cArray.length) {
            n = nArray[n2 % nArray.length];
            if (n == 0) break;
            cArray[n2] = (char)(cArray[n2] ^ n);
            ++n2;
        }
        8s_0.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28730);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28731);
        objectArray[2] = Integer.TYPE;
        8s_0.k[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28732);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28733);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28734);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28735);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28736);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28737);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28738);
        objectArray[9] = Void.TYPE;
        8s_0.k[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28739);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28740);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28741);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28742);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28743);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28744);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28745);
        objectArray[16] = Double.TYPE;
        8s_0.k[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28746);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28747);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28748);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28749);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28750);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28751);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28752);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28753);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28754);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28755);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28756);
        objectArray[27] = Boolean.TYPE;
        8s_0.k[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28757);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28758);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28759);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28760);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28761);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28762);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28763);
        objectArray[34] = Float.TYPE;
        8s_0.k[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28764);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28765);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28766);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28767);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28768);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28769);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28770);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28771);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28772);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28773);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28774);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28775);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28776);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28777);
        objectArray[48] = Long.TYPE;
        8s_0.k[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28778);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28779);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28780);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28781);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28782);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28783);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28784);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28785);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28786);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28787);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28788);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28789);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28790);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28791);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28792);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28793);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28794);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28795);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28796);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28797);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28798);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28799);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28800);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28801);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28802);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28803);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28804);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28805);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28806);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28807);
        objectArray[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28808);
        objectArray[79] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28809);
        objectArray[80] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28810);
        objectArray[81] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28811);
        objectArray[82] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28812);
        objectArray[83] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28813);
        objectArray[84] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28814);
        objectArray[85] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28815);
        objectArray[86] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28816);
        objectArray[87] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28817);
        objectArray[88] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28818);
        objectArray[89] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28819);
        objectArray[90] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28820);
        objectArray[91] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28821);
        objectArray[92] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28822);
        objectArray[93] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28823);
        objectArray[94] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28824);
        objectArray[95] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28825);
        objectArray[96] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28826);
        objectArray[97] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28827);
        objectArray[98] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28828);
        objectArray[99] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28829);
        Object[] objectArray2 = objectArray;
        objectArray[100] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28830);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 8s_0.e(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                8s_0.j[n] = clazz = Class.forName(k[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field c(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field d(Class clazz, String string, Class clazz2) {
        Field field = 8s_0.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 8s_0.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 8s_0.e(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = 8s_0.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 8s_0.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 8s_0.c(clazz3, string2, clazz2)) != null) {
                    8s_0.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 8s_0.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        8s_0.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28831))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 8s_0.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47097), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28832)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method c(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        block0: for (Method method : clazz.getDeclaredMethods()) {
            Class<?>[] classArray2;
            if (!method.getName().equals(string) || method.getReturnType() != clazz2 || (classArray2 = method.getParameterTypes()).length != n) continue;
            for (int i = 0; i < n; ++i) {
                if (classArray2[i] != classArray[i]) continue block0;
            }
            return method;
        }
        return null;
    }

    private static Method d(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = 8s_0.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 8s_0.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 8s_0.e(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = k[n];
                int n3 = string2.indexOf(8);
                clazz3 = 8s_0.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
                int n4 = string2.indexOf(8, ++n3);
                string = string2.substring(n3, n4);
                int n5 = -1;
                int n6 = n4;
                do {
                    ++n5;
                    ++n6;
                } while ((n6 = string2.indexOf(8, n6)) > -1);
                n2 = n5 - 1;
                classArray2 = new Class[n2];
                clazz2 = null;
                n6 = n4 + 1;
                for (int i = 0; i < n5; ++i) {
                    int n7 = string2.indexOf(8, n6);
                    clazz2 = 8s_0.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 8s_0.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        8s_0.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28833))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 8s_0.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47098), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 8s_0.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        8s_0.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28834))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 8s_0.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8s_0.class, 47099), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28835)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28836));
            }
            stringBuffer.append(')');
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Method)object;
    }

    private static MethodHandle b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00d8' || c == 'R' || c == '\u00e7' || c == '\u00c4') {
                field = 8s_0.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d8' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'R' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e7' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 8s_0.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'S' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00e9' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28837)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28838)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28839)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 8s_0.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28840)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28841)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8s_0.class, 28842)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(8s_0.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_1() {
        try {
            return MethodHandles.lookup().findStatic(8s_0.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

