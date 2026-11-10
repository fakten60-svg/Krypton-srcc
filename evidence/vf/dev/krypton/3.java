package dev.krypton;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class 3 {
   public static final 2l 6;
   public static final 2l 8;
   public static final 2l 4;
   public static int 1;
   public static float 2;
   private static 9s 7;
   private static final long a = dev.krypton.d.a(-6860472383668019751L, 4554071738166121662L, MethodHandles.lookup().lookupClass()).a(249570867495931L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;
   private static final Object[] h = new Object[104];
   private static final String[] i = new String[104];

   private _/* $VF was: 3*/() {
   }

   public static void _/* $VF was: 6*/(Object[] var0) {
      double var1 = (Double)var0[0];
      double var9 = (Double)var0[4];
      double var7 = (Double)var0[3];
      long var3 = (Long)var0[1];
      double var11 = (Double)var0[5];
      double var5 = (Double)var0[2];
      var3 = a ^ var3;
      long var13 = (var3 ^ (long)Constants.cl<"c",7302>()) & (long)Constants.cl<"c",7303>();
      2l var10009 = c<"ï">((long)Constants.cl<"c",7304>(), var3);
      2l var10010 = c<"ï">((long)Constants.cl<"c",7305>(), var3);
      2l var10011 = c<"ï">((long)Constants.cl<"c",7306>(), var3);
      double var10012 = (double)Constants.cd<"c",382>();
      Object[] var10015 = new Object[]{null, null, null, null, null, null, null, null, null, null, null, null, null, true};
      var10015[12] = var10012;
      var10015[11] = var10011;
      var10015[10] = var10010;
      var10015[9] = var10009;
      var10015[8] = var11;
      var10015[7] = var11;
      var10015[6] = var13;
      var10015[5] = var11;
      var10015[4] = var11;
      var10015[3] = var9;
      var10015[2] = var7;
      var10015[1] = var5;
      var10015[0] = var1;
      c<"Ó">(var10015, (long)Constants.cl<"c",7307>(), var3);
   }

   public static void _/* $VF was: 7*/(Object[] var0) {
      double var3 = (Double)var0[1];
      long var9 = (Long)var0[4];
      double var7 = (Double)var0[3];
      double var5 = (Double)var0[2];
      2l var13 = (2l)var0[6];
      double var11 = (Double)var0[5];
      double var1 = (Double)var0[0];
      var9 = a ^ var9;
      long var14 = (var9 ^ (long)Constants.cl<"c",7308>()) & (long)Constants.cl<"c",7309>();
      2l var10010 = c<"ï">((long)Constants.cl<"c",7310>(), var9);
      2l var10011 = c<"ï">((long)Constants.cl<"c",7311>(), var9);
      double var10012 = (double)Constants.cd<"c",383>();
      Object[] var10015 = new Object[]{null, null, null, null, null, null, null, null, null, null, null, null, null, true};
      var10015[12] = var10012;
      var10015[11] = var10011;
      var10015[10] = var10010;
      var10015[9] = var13;
      var10015[8] = var11;
      var10015[7] = var11;
      var10015[6] = var14;
      var10015[5] = var11;
      var10015[4] = var11;
      var10015[3] = var7;
      var10015[2] = var5;
      var10015[1] = var3;
      var10015[0] = var1;
      c<"Ó">(var10015, (long)Constants.cl<"c",7312>(), var9);
   }

   public static void _/* $VF was: 8*/(Object[] var0) {
      2l var4 = (2l)var0[9];
      double var5 = (Double)var0[12];
      long var19 = (Long)var0[6];
      double var13 = (Double)var0[3];
      2l var1 = (2l)var0[10];
      double var9 = (Double)var0[1];
      double var17 = (Double)var0[5];
      double var11 = (Double)var0[2];
      2l var3 = (2l)var0[11];
      double var23 = (Double)var0[8];
      double var7 = (Double)var0[0];
      boolean var2 = (Boolean)var0[13];
      double var15 = (Double)var0[4];
      double var21 = (Double)var0[7];
      var19 = a ^ var19;
      long var25 = (var19 ^ (long)Constants.cl<"c",7313>()) & (long)Constants.cl<"c",7314>();
      Object[] var10017 = new Object[]{
         null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, (double)Constants.cd<"c",384>()
      };
      var10017[14] = false;
      var10017[13] = var2;
      var10017[12] = var5;
      var10017[11] = var3;
      var10017[10] = var1;
      var10017[9] = var4;
      var10017[8] = var25;
      var10017[7] = var23;
      var10017[6] = var21;
      var10017[5] = var17;
      var10017[4] = var15;
      var10017[3] = var13;
      var10017[2] = var11;
      var10017[1] = var9;
      var10017[0] = var7;
      c<"Ó">(var10017, (long)Constants.cl<"c",7315>(), var19);
   }

   public static void _/* $VF was: 2*/(Object[] var0) {
      2l var23 = (2l)var0[10];
      2l var22 = (2l)var0[9];
      double var1 = (Double)var0[0];
      double var13 = (Double)var0[6];
      2l var21 = (2l)var0[11];
      double var19 = (Double)var0[12];
      double var7 = (Double)var0[3];
      double var3 = (Double)var0[1];
      double var5 = (Double)var0[2];
      long var11 = (Long)var0[5];
      double var9 = (Double)var0[4];
      double var15 = (Double)var0[7];
      double var17 = (Double)var0[8];
      var11 = a ^ var11;
      long var24 = (var11 ^ (long)Constants.cl<"c",7316>()) & (long)Constants.cl<"c",7317>();
      Object[] var10017 = new Object[]{
         null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, (double)Constants.cd<"c",385>()
      };
      var10017[14] = true;
      var10017[13] = true;
      var10017[12] = var19;
      var10017[11] = var21;
      var10017[10] = var23;
      var10017[9] = var22;
      var10017[8] = var24;
      var10017[7] = var17;
      var10017[6] = var15;
      var10017[5] = var13;
      var10017[4] = var9;
      var10017[3] = var7;
      var10017[2] = var5;
      var10017[1] = var3;
      var10017[0] = var1;
      c<"Ó">(var10017, (long)Constants.cl<"c",7318>(), var11);
   }

   public static void _/* $VF was: 9*/(Object[] var0) {
      double var3 = (Double)var0[1];
      2l var15 = (2l)var0[6];
      long var5 = (Long)var0[2];
      double var9 = (Double)var0[4];
      double var1 = (Double)var0[0];
      double var13 = (Double)var0[7];
      double var11 = (Double)var0[5];
      double var7 = (Double)var0[3];
      var5 = a ^ var5;
      long var16 = (var5 ^ (long)Constants.cl<"c",7319>()) & (long)Constants.cl<"c",7320>();
      2l var10010 = c<"ï">((long)Constants.cl<"c",7321>(), var5);
      2l var10011 = c<"ï">((long)Constants.cl<"c",7322>(), var5);
      double var10012 = (double)Constants.cd<"c",386>();
      Object[] var10017 = new Object[]{null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, var13};
      var10017[14] = true;
      var10017[13] = true;
      var10017[12] = var10012;
      var10017[11] = var10011;
      var10017[10] = var10010;
      var10017[9] = var15;
      var10017[8] = var16;
      var10017[7] = var11;
      var10017[6] = var11;
      var10017[5] = var11;
      var10017[4] = var11;
      var10017[3] = var9;
      var10017[2] = var7;
      var10017[1] = var3;
      var10017[0] = var1;
      c<"Ó">(var10017, (long)Constants.cl<"c",7323>(), var5);
   }

   public static void _/* $VF was: 5*/(Object[] var0) {
      double var14 = (Double)var0[6];
      int var16 = (Integer)var0[2];
      double var10 = (Double)var0[1];
      double var6 = (Double)var0[9];
      int var4 = (Integer)var0[4];
      int var1 = (Integer)var0[10];
      double var8 = (Double)var0[0];
      boolean var5 = (Boolean)var0[8];
      2l var17 = (2l)var0[7];
      double var2 = (Double)var0[3];
      double var12 = (Double)var0[5];
      long var18 = ((long)var16 << 32 | (long)var4 << 48 >>> 32 | (long)var1 << 48 >>> 48) ^ a;
      long var20 = (var18 ^ (long)Constants.cl<"c",7324>()) & (long)Constants.cl<"c",7325>();
      Object[] var10011 = new Object[]{null, null, null, null, null, null, null, null, null, (double)Constants.cd<"c",387>()};
      var10011[8] = var6;
      var10011[7] = var5;
      var10011[6] = var20;
      var10011[5] = var17;
      var10011[4] = var14;
      var10011[3] = var12;
      var10011[2] = var2;
      var10011[1] = var10;
      var10011[0] = var8;
      c<"Ó">(var10011, (long)Constants.cl<"c",7326>(), var18);
   }

   public static void _/* $VF was: 1*/(Object[] var0) {
      double var9 = (Double)var0[0];
      double var11 = (Double)var0[1];
      boolean var5 = (Boolean)var0[7];
      long var7 = (Long)var0[6];
      double var17 = (Double)var0[4];
      2l var6 = (2l)var0[5];
      double var1 = (Double)var0[8];
      double var3 = (Double)var0[9];
      double var13 = (Double)var0[2];
      double var15 = (Double)var0[3];
      var7 = a ^ var7;
      long var19 = (var7 ^ (long)Constants.cl<"c",7327>()) & (long)Constants.cl<"c",7328>();
      double var10012 = (double)Constants.cd<"c",388>();
      Object[] var10018 = new Object[]{null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, var1};
      var10018[15] = var3;
      var10018[14] = true;
      var10018[13] = var5;
      var10018[12] = var10012;
      var10018[11] = var19;
      var10018[10] = var6;
      var10018[9] = var6;
      var10018[8] = var6;
      var10018[7] = var17;
      var10018[6] = var17;
      var10018[5] = var17;
      var10018[4] = var17;
      var10018[3] = var15;
      var10018[2] = var13;
      var10018[1] = var11;
      var10018[0] = var9;
      c<"Ó">(var10018, (long)Constants.cl<"c",7329>(), var7);
   }

   public static void _/* $VF was: 0*/(Object[] var0) {
      double var23 = (Double)var0[8];
      double var3 = (Double)var0[12];
      double var15 = (Double)var0[4];
      double var7 = (Double)var0[0];
      long var11 = (Long)var0[2];
      double var13 = (Double)var0[3];
      2l var6 = (2l)var0[9];
      double var19 = (Double)var0[6];
      double var9 = (Double)var0[1];
      double var17 = (Double)var0[5];
      boolean var5 = (Boolean)var0[10];
      double var1 = (Double)var0[11];
      double var21 = (Double)var0[7];
      var11 = a ^ var11;
      long var25 = (var11 ^ (long)Constants.cl<"c",7330>()) & (long)Constants.cl<"c",7331>();
      double var10012 = (double)Constants.cd<"c",389>();
      Object[] var10018 = new Object[]{null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, var1};
      var10018[15] = var3;
      var10018[14] = true;
      var10018[13] = var5;
      var10018[12] = var10012;
      var10018[11] = var25;
      var10018[10] = var6;
      var10018[9] = var6;
      var10018[8] = var6;
      var10018[7] = var23;
      var10018[6] = var21;
      var10018[5] = var19;
      var10018[4] = var17;
      var10018[3] = var15;
      var10018[2] = var13;
      var10018[1] = var9;
      var10018[0] = var7;
      c<"Ó">(var10018, (long)Constants.cl<"c",7332>(), var11);
   }

   private static void _/* $VF was: 4*/(Object[] var0) {
      double var19 = (Double)var0[6];
      boolean var1 = (Boolean)var0[14];
      double var13 = (Double)var0[3];
      long var23 = (Long)var0[8];
      double var15 = (Double)var0[4];
      2l var5 = (2l)var0[9];
      double var9 = (Double)var0[1];
      double var7 = (Double)var0[0];
      2l var4 = (2l)var0[10];
      boolean var6 = (Boolean)var0[13];
      2l var25 = (2l)var0[11];
      double var26 = (Double)var0[15];
      double var21 = (Double)var0[7];
      double var2 = (Double)var0[12];
      double var17 = (Double)var0[5];
      double var11 = (Double)var0[2];
      var23 = a ^ var23;
      long var28 = (var23 ^ (long)Constants.cl<"c",7333>()) & (long)Constants.cl<"c",7334>();
      Object[] var10018 = new Object[]{
         null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, (double)Constants.cd<"c",390>()
      };
      var10018[15] = var26;
      var10018[14] = var1;
      var10018[13] = var6;
      var10018[12] = var2;
      var10018[11] = var28;
      var10018[10] = var25;
      var10018[9] = var4;
      var10018[8] = var5;
      var10018[7] = var21;
      var10018[6] = var19;
      var10018[5] = var17;
      var10018[4] = var15;
      var10018[3] = var13;
      var10018[2] = var11;
      var10018[1] = var9;
      var10018[0] = var7;
      c<"Ó">(var10018, (long)Constants.cl<"c",7335>(), var23);
   }

   private static void _/* $VF was: 3*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast java/lang/Double
      // 007: invokevirtual java/lang/Double.doubleValue ()D
      // 00a: dstore 17
      // 00c: dup
      // 00d: bipush 16
      // 00f: aaload
      // 010: checkcast java/lang/Double
      // 013: invokevirtual java/lang/Double.doubleValue ()D
      // 016: dstore 9
      // 018: dup
      // 019: bipush 4
      // 01a: aaload
      // 01b: checkcast java/lang/Double
      // 01e: invokevirtual java/lang/Double.doubleValue ()D
      // 021: dstore 21
      // 023: dup
      // 024: bipush 10
      // 026: aaload
      // 027: checkcast dev/krypton/2l
      // 02a: astore 11
      // 02c: dup
      // 02d: bipush 5
      // 02e: aaload
      // 02f: checkcast java/lang/Double
      // 032: invokevirtual java/lang/Double.doubleValue ()D
      // 035: dstore 23
      // 037: dup
      // 038: bipush 0
      // 039: aaload
      // 03a: checkcast java/lang/Double
      // 03d: invokevirtual java/lang/Double.doubleValue ()D
      // 040: dstore 13
      // 042: dup
      // 043: bipush 8
      // 045: aaload
      // 046: checkcast dev/krypton/2l
      // 049: astore 5
      // 04b: dup
      // 04c: bipush 12
      // 04e: aaload
      // 04f: checkcast java/lang/Double
      // 052: invokevirtual java/lang/Double.doubleValue ()D
      // 055: dstore 3
      // 056: dup
      // 057: bipush 3
      // 058: aaload
      // 059: checkcast java/lang/Double
      // 05c: invokevirtual java/lang/Double.doubleValue ()D
      // 05f: dstore 19
      // 061: dup
      // 062: bipush 15
      // 064: aaload
      // 065: checkcast java/lang/Double
      // 068: invokevirtual java/lang/Double.doubleValue ()D
      // 06b: dstore 7
      // 06d: dup
      // 06e: bipush 6
      // 070: aaload
      // 071: checkcast java/lang/Double
      // 074: invokevirtual java/lang/Double.doubleValue ()D
      // 077: dstore 25
      // 079: dup
      // 07a: bipush 11
      // 07c: aaload
      // 07d: checkcast java/lang/Long
      // 080: invokevirtual java/lang/Long.longValue ()J
      // 083: lstore 1
      // 084: dup
      // 085: bipush 7
      // 087: aaload
      // 088: checkcast java/lang/Double
      // 08b: invokevirtual java/lang/Double.doubleValue ()D
      // 08e: dstore 27
      // 090: dup
      // 091: bipush 9
      // 093: aaload
      // 094: checkcast dev/krypton/2l
      // 097: astore 12
      // 099: dup
      // 09a: bipush 13
      // 09c: aaload
      // 09d: checkcast java/lang/Boolean
      // 0a0: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0a3: istore 6
      // 0a5: dup
      // 0a6: bipush 1
      // 0a7: aaload
      // 0a8: checkcast java/lang/Double
      // 0ab: invokevirtual java/lang/Double.doubleValue ()D
      // 0ae: dstore 15
      // 0b0: pop
      // 0b1: getstatic dev/krypton/3.a J
      // 0b4: lload 1
      // 0b5: lxor
      // 0b6: lstore 1
      // 0b7: lload 1
      // 0b8: dup2
      // 0b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7336 ]
      // 0bc: lxor
      // 0bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7337 ]
      // 0c0: land
      // 0c1: lstore 29
      // 0c3: dup2
      // 0c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7338 ]
      // 0c7: lxor
      // 0c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7339 ]
      // 0cb: land
      // 0cc: lstore 31
      // 0ce: dup2
      // 0cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7340 ]
      // 0d2: lxor
      // 0d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7341 ]
      // 0d6: land
      // 0d7: lstore 33
      // 0d9: dup2
      // 0da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7342 ]
      // 0dd: lxor
      // 0de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7343 ]
      // 0e1: land
      // 0e2: lstore 35
      // 0e4: dup2
      // 0e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7344 ]
      // 0e8: lxor
      // 0e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7345 ]
      // 0ec: land
      // 0ed: lstore 37
      // 0ef: dup2
      // 0f0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7346 ]
      // 0f3: lxor
      // 0f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7347 ]
      // 0f7: land
      // 0f8: lstore 39
      // 0fa: dup2
      // 0fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7348 ]
      // 0fe: lxor
      // 0ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7349 ]
      // 102: land
      // 103: lstore 41
      // 105: dup2
      // 106: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7350 ]
      // 109: lxor
      // 10a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7351 ]
      // 10d: land
      // 10e: lstore 43
      // 110: dup2
      // 111: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7352 ]
      // 114: lxor
      // 115: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7353 ]
      // 118: land
      // 119: lstore 45
      // 11b: dup2
      // 11c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7354 ]
      // 11f: lxor
      // 120: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7355 ]
      // 123: land
      // 124: lstore 47
      // 126: dup2
      // 127: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7356 ]
      // 12a: lxor
      // 12b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7357 ]
      // 12e: land
      // 12f: lstore 49
      // 131: dup2
      // 132: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7358 ]
      // 135: lxor
      // 136: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7359 ]
      // 139: land
      // 13a: lstore 51
      // 13c: dup2
      // 13d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7360 ]
      // 140: lxor
      // 141: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7361 ]
      // 144: land
      // 145: lstore 53
      // 147: dup2
      // 148: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7362 ]
      // 14b: lxor
      // 14c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7363 ]
      // 14f: land
      // 150: lstore 55
      // 152: dup2
      // 153: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7364 ]
      // 156: lxor
      // 157: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7365 ]
      // 15a: land
      // 15b: lstore 57
      // 15d: dup2
      // 15e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7366 ]
      // 161: lxor
      // 162: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7367 ]
      // 165: land
      // 166: lstore 59
      // 168: dup2
      // 169: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7368 ]
      // 16c: lxor
      // 16d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7369 ]
      // 170: land
      // 171: lstore 61
      // 173: dup2
      // 174: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7370 ]
      // 177: lxor
      // 178: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7371 ]
      // 17b: land
      // 17c: lstore 63
      // 17e: dup2
      // 17f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7372 ]
      // 182: lxor
      // 183: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7373 ]
      // 186: land
      // 187: lstore 65
      // 189: dup2
      // 18a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7374 ]
      // 18d: lxor
      // 18e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7375 ]
      // 191: land
      // 192: lstore 67
      // 194: dup2
      // 195: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7376 ]
      // 198: lxor
      // 199: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7377 ]
      // 19c: land
      // 19d: lstore 69
      // 19f: dup2
      // 1a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7378 ]
      // 1a3: lxor
      // 1a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7379 ]
      // 1a7: land
      // 1a8: lstore 71
      // 1aa: dup2
      // 1ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7380 ]
      // 1ae: lxor
      // 1af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7381 ]
      // 1b2: land
      // 1b3: lstore 73
      // 1b5: dup2
      // 1b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7382 ]
      // 1b9: lxor
      // 1ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7383 ]
      // 1bd: land
      // 1be: lstore 75
      // 1c0: pop2
      // 1c1: invokestatic dev/krypton/7H.6 ()Z
      // 1c4: istore 77
      // 1c6: dload 9
      // 1c8: iload 77
      // 1ca: ifeq 201
      // 1cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7384 ]
      // 1d0: lload 1
      // 1d1: invokedynamic Ó (DJJ)Z bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d6: ifeq 204
      // 1d9: goto 1e0
      // 1dc: invokestatic dev/krypton/3.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1df: athrow
      // 1e0: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 391 ]
      // 1e3: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 392 ]
      // 1e6: dload 9
      // 1e8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7385 ]
      // 1eb: lload 1
      // 1ec: invokedynamic Ó (DDJJ)D bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7386 ]
      // 1f4: lload 1
      // 1f5: invokedynamic Ó (DDJJ)D bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fa: goto 201
      // 1fd: invokestatic dev/krypton/3.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 200: athrow
      // 201: goto 207
      // 204: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 393 ]
      // 207: dstore 9
      // 209: dload 13
      // 20b: lload 1
      // 20c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7387 ]
      // 20f: lcmp
      // 210: ifgt 23d
      // 213: iload 77
      // 215: ifeq 23d
      // 218: dload 15
      // 21a: dadd
      // 21b: dload 17
      // 21d: dadd
      // 21e: dload 19
      // 220: dadd
      // 221: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7388 ]
      // 224: lload 1
      // 225: invokedynamic Ó (DJJ)Z bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22a: ifeq 279
      // 22d: goto 234
      // 230: invokestatic dev/krypton/3.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 233: athrow
      // 234: dload 7
      // 236: goto 23d
      // 239: invokestatic dev/krypton/3.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 23c: athrow
      // 23d: iload 77
      // 23f: ifeq 25e
      // 242: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7389 ]
      // 245: lload 1
      // 246: invokedynamic Ó (DJJ)Z bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24b: ifeq 279
      // 24e: goto 255
      // 251: invokestatic dev/krypton/3.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 254: athrow
      // 255: dload 7
      // 257: goto 25e
      // 25a: invokestatic dev/krypton/3.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 25d: athrow
      // 25e: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 394 ]
      // 261: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7390 ]
      // 264: lload 1
      // 265: lcmp
      // 266: iflt 282
      // 269: iload 77
      // 26b: ifeq 282
      // 26e: dcmpg
      // 26f: ifgt 27e
      // 272: goto 279
      // 275: invokestatic dev/krypton/3.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 278: athrow
      // 279: return
      // 27a: invokestatic dev/krypton/3.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 27d: athrow
      // 27e: dload 17
      // 280: dload 13
      // 282: iload 77
      // 284: ifeq 2c6
      // 287: dcmpg
      // 288: ifge 2b6
      // 28b: goto 292
      // 28e: invokestatic dev/krypton/3.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 291: athrow
      // 292: dload 13
      // 294: dstore 78
      // 296: dload 17
      // 298: dstore 13
      // 29a: dload 78
      // 29c: dstore 17
      // 29e: dload 21
      // 2a0: dstore 80
      // 2a2: dload 23
      // 2a4: dstore 21
      // 2a6: dload 80
      // 2a8: dstore 23
      // 2aa: dload 25
      // 2ac: dstore 80
      // 2ae: dload 27
      // 2b0: dstore 25
      // 2b2: dload 80
      // 2b4: dstore 27
      // 2b6: dload 19
      // 2b8: iload 77
      // 2ba: ifeq 2f3
      // 2bd: dload 15
      // 2bf: goto 2c6
      // 2c2: invokestatic dev/krypton/3.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2c5: athrow
      // 2c6: dcmpg
      // 2c7: ifge 2ee
      // 2ca: dload 15
      // 2cc: dstore 78
      // 2ce: dload 19
      // 2d0: dstore 15
      // 2d2: dload 78
      // 2d4: dstore 19
      // 2d6: dload 21
      // 2d8: dstore 80
      // 2da: dload 25
      // 2dc: dstore 21
      // 2de: dload 80
      // 2e0: dstore 25
      // 2e2: dload 23
      // 2e4: dstore 80
      // 2e6: dload 27
      // 2e8: dstore 23
      // 2ea: dload 80
      // 2ec: dstore 27
      // 2ee: dload 17
      // 2f0: dload 13
      // 2f2: dsub
      // 2f3: dstore 78
      // 2f5: dload 19
      // 2f7: dload 15
      // 2f9: dsub
      // 2fa: dstore 80
      // 2fc: dload 78
      // 2fe: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 395 ]
      // 301: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7391 ]
      // 304: lload 1
      // 305: lcmp
      // 306: iflt 331
      // 309: iload 77
      // 30b: ifeq 331
      // 30e: dcmpg
      // 30f: ifle 335
      // 312: goto 319
      // 315: invokestatic dev/krypton/3.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 318: athrow
      // 319: dload 80
      // 31b: iload 77
      // 31d: ifeq 34b
      // 320: goto 327
      // 323: invokestatic dev/krypton/3.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 326: athrow
      // 327: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 396 ]
      // 32a: goto 331
      // 32d: invokestatic dev/krypton/3.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 330: athrow
      // 331: dcmpg
      // 332: ifgt 33a
      // 335: return
      // 336: invokestatic dev/krypton/3.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 339: athrow
      // 33a: dload 78
      // 33c: dload 80
      // 33e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7392 ]
      // 341: lload 1
      // 342: invokedynamic Ó (DDJJ)D bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 347: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 397 ]
      // 34a: dmul
      // 34b: dstore 82
      // 34d: dload 21
      // 34f: dload 82
      // 351: lload 33
      // 353: bipush 3
      // 354: anewarray 4
      // 357: dup_x2
      // 358: dup_x2
      // 359: pop
      // 35a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 35d: bipush 2
      // 35e: swap
      // 35f: aastore
      // 360: dup_x2
      // 361: dup_x2
      // 362: pop
      // 363: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 366: bipush 1
      // 367: swap
      // 368: aastore
      // 369: dup_x2
      // 36a: dup_x2
      // 36b: pop
      // 36c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 36f: bipush 0
      // 370: swap
      // 371: aastore
      // 372: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7393 ]
      // 375: lload 1
      // 376: invokedynamic Ó (Ljava/lang/Object;JJ)D bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37b: dstore 21
      // 37d: dload 23
      // 37f: dload 82
      // 381: lload 33
      // 383: bipush 3
      // 384: anewarray 4
      // 387: dup_x2
      // 388: dup_x2
      // 389: pop
      // 38a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 38d: bipush 2
      // 38e: swap
      // 38f: aastore
      // 390: dup_x2
      // 391: dup_x2
      // 392: pop
      // 393: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 396: bipush 1
      // 397: swap
      // 398: aastore
      // 399: dup_x2
      // 39a: dup_x2
      // 39b: pop
      // 39c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 39f: bipush 0
      // 3a0: swap
      // 3a1: aastore
      // 3a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7394 ]
      // 3a5: lload 1
      // 3a6: invokedynamic Ó (Ljava/lang/Object;JJ)D bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ab: dstore 23
      // 3ad: dload 25
      // 3af: dload 82
      // 3b1: lload 33
      // 3b3: bipush 3
      // 3b4: anewarray 4
      // 3b7: dup_x2
      // 3b8: dup_x2
      // 3b9: pop
      // 3ba: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3bd: bipush 2
      // 3be: swap
      // 3bf: aastore
      // 3c0: dup_x2
      // 3c1: dup_x2
      // 3c2: pop
      // 3c3: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3c6: bipush 1
      // 3c7: swap
      // 3c8: aastore
      // 3c9: dup_x2
      // 3ca: dup_x2
      // 3cb: pop
      // 3cc: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3cf: bipush 0
      // 3d0: swap
      // 3d1: aastore
      // 3d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7395 ]
      // 3d5: lload 1
      // 3d6: invokedynamic Ó (Ljava/lang/Object;JJ)D bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3db: dstore 25
      // 3dd: dload 27
      // 3df: dload 82
      // 3e1: lload 33
      // 3e3: bipush 3
      // 3e4: anewarray 4
      // 3e7: dup_x2
      // 3e8: dup_x2
      // 3e9: pop
      // 3ea: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3ed: bipush 2
      // 3ee: swap
      // 3ef: aastore
      // 3f0: dup_x2
      // 3f1: dup_x2
      // 3f2: pop
      // 3f3: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3f6: bipush 1
      // 3f7: swap
      // 3f8: aastore
      // 3f9: dup_x2
      // 3fa: dup_x2
      // 3fb: pop
      // 3fc: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3ff: bipush 0
      // 400: swap
      // 401: aastore
      // 402: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7396 ]
      // 405: lload 1
      // 406: invokedynamic Ó (Ljava/lang/Object;JJ)D bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40b: dstore 27
      // 40d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7397 ]
      // 410: lload 1
      // 411: invokedynamic ï (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 416: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7398 ]
      // 419: lload 1
      // 41a: invokedynamic H (Ljava/lang/Object;JJ)Lnet/minecraft/class_276; bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7399 ]
      // 422: lload 1
      // 423: invokedynamic õ (Ljava/lang/Object;JJ)I bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 428: i2d
      // 429: lload 73
      // 42b: bipush 1
      // 42c: anewarray 4
      // 42f: dup_x2
      // 430: dup_x2
      // 431: pop
      // 432: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 435: bipush 0
      // 436: swap
      // 437: aastore
      // 438: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7400 ]
      // 43b: lload 1
      // 43c: invokedynamic Ó (Ljava/lang/Object;JJ)D bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 441: ddiv
      // 442: d2f
      // 443: fstore 84
      // 445: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7401 ]
      // 448: lload 1
      // 449: invokedynamic ï (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7402 ]
      // 451: lload 1
      // 452: invokedynamic H (Ljava/lang/Object;JJ)Lnet/minecraft/class_276; bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 457: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7403 ]
      // 45a: lload 1
      // 45b: invokedynamic õ (Ljava/lang/Object;JJ)I bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 460: i2d
      // 461: lload 73
      // 463: bipush 1
      // 464: anewarray 4
      // 467: dup_x2
      // 468: dup_x2
      // 469: pop
      // 46a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 46d: bipush 0
      // 46e: swap
      // 46f: aastore
      // 470: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7404 ]
      // 473: lload 1
      // 474: invokedynamic Ó (Ljava/lang/Object;JJ)D bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 479: ddiv
      // 47a: d2f
      // 47b: fstore 85
      // 47d: fload 84
      // 47f: lload 1
      // 480: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7405 ]
      // 483: lcmp
      // 484: ifgt 4a3
      // 487: iload 77
      // 489: ifeq 4a3
      // 48c: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 164 ]
      // 48f: fcmpg
      // 490: ifle 4aa
      // 493: goto 49a
      // 496: invokestatic dev/krypton/3.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 499: athrow
      // 49a: fload 85
      // 49c: goto 4a3
      // 49f: invokestatic dev/krypton/3.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4a2: athrow
      // 4a3: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 165 ]
      // 4a6: fcmpg
      // 4a7: ifgt 4af
      // 4aa: return
      // 4ab: invokestatic dev/krypton/3.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4ae: athrow
      // 4af: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 398 ]
      // 4b2: dload 9
      // 4b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7406 ]
      // 4b7: lload 1
      // 4b8: invokedynamic Ó (DDJJ)D bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4bd: lload 73
      // 4bf: bipush 1
      // 4c0: anewarray 4
      // 4c3: dup_x2
      // 4c4: dup_x2
      // 4c5: pop
      // 4c6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4c9: bipush 0
      // 4ca: swap
      // 4cb: aastore
      // 4cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7407 ]
      // 4cf: lload 1
      // 4d0: invokedynamic Ó (Ljava/lang/Object;JJ)D bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d5: ddiv
      // 4d6: dstore 86
      // 4d8: dload 17
      // 4da: dload 86
      // 4dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7408 ]
      // 4df: lload 1
      // 4e0: lcmp
      // 4e1: iflt 51b
      // 4e4: dadd
      // 4e5: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 399 ]
      // 4e8: iload 77
      // 4ea: ifeq 51b
      // 4ed: dcmpg
      // 4ee: ifle 565
      // 4f1: goto 4f8
      // 4f4: invokestatic dev/krypton/3.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4f7: athrow
      // 4f8: dload 19
      // 4fa: dload 86
      // 4fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7409 ]
      // 4ff: lload 1
      // 500: lcmp
      // 501: ifle 52e
      // 504: iload 77
      // 506: ifeq 52e
      // 509: goto 510
      // 50c: invokestatic dev/krypton/3.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 50f: athrow
      // 510: dadd
      // 511: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 400 ]
      // 514: goto 51b
      // 517: invokestatic dev/krypton/3.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 51a: athrow
      // 51b: dcmpg
      // 51c: ifle 565
      // 51f: dload 13
      // 521: dload 86
      // 523: dsub
      // 524: fload 84
      // 526: f2d
      // 527: goto 52e
      // 52a: invokestatic dev/krypton/3.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 52d: athrow
      // 52e: iload 77
      // 530: ifeq 54d
      // 533: dcmpl
      // 534: ifge 565
      // 537: goto 53e
      // 53a: invokestatic dev/krypton/3.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 53d: athrow
      // 53e: dload 15
      // 540: dload 86
      // 542: dsub
      // 543: fload 85
      // 545: f2d
      // 546: goto 54d
      // 549: invokestatic dev/krypton/3.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 54c: athrow
      // 54d: dcmpl
      // 54e: lload 1
      // 54f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7410 ]
      // 552: lcmp
      // 553: ifgt 568
      // 556: iload 77
      // 558: ifeq 568
      // 55b: iflt 566
      // 55e: goto 565
      // 561: invokestatic dev/krypton/3.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 564: athrow
      // 565: return
      // 566: iload 6
      // 568: iload 77
      // 56a: ifeq 697
      // 56d: ifne 692
      // 570: goto 577
      // 573: invokestatic dev/krypton/3.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 576: athrow
      // 577: dload 3
      // 578: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 401 ]
      // 57b: iload 77
      // 57d: ifeq 696
      // 580: goto 587
      // 583: invokestatic dev/krypton/3.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 586: athrow
      // 587: dcmpl
      // 588: ifne 692
      // 58b: goto 592
      // 58e: invokestatic dev/krypton/3.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 591: athrow
      // 592: dload 9
      // 594: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 402 ]
      // 597: iload 77
      // 599: ifeq 696
      // 59c: goto 5a3
      // 59f: invokestatic dev/krypton/3.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5a2: athrow
      // 5a3: dcmpl
      // 5a4: ifne 692
      // 5a7: goto 5ae
      // 5aa: invokestatic dev/krypton/3.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5ad: athrow
      // 5ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7411 ]
      // 5b1: lload 1
      // 5b2: invokedynamic ï (JJ)Ldev/krypton/2z; bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b7: lload 65
      // 5b9: bipush 1
      // 5ba: anewarray 4
      // 5bd: dup_x2
      // 5be: dup_x2
      // 5bf: pop
      // 5c0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5c3: bipush 0
      // 5c4: swap
      // 5c5: aastore
      // 5c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7412 ]
      // 5c9: lload 1
      // 5ca: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7413 ]
      // 5d2: lload 1
      // 5d3: lcmp
      // 5d4: iflt 697
      // 5d7: iload 77
      // 5d9: ifeq 697
      // 5dc: goto 5e3
      // 5df: invokestatic dev/krypton/3.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5e2: athrow
      // 5e3: ifeq 692
      // 5e6: goto 5ed
      // 5e9: invokestatic dev/krypton/3.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5ec: athrow
      // 5ed: lload 35
      // 5ef: dload 13
      // 5f1: dload 15
      // 5f3: dload 17
      // 5f5: dload 19
      // 5f7: dload 21
      // 5f9: dload 23
      // 5fb: dload 25
      // 5fd: dload 27
      // 5ff: dload 86
      // 601: aload 5
      // 603: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 403 ]
      // 606: dload 7
      // 608: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7414 ]
      // 60b: lload 1
      // 60c: invokedynamic Ó (DDJJ)D bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 611: d2f
      // 612: bipush 12
      // 614: anewarray 4
      // 617: dup_x1
      // 618: swap
      // 619: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 61c: bipush 11
      // 61e: swap
      // 61f: aastore
      // 620: dup_x1
      // 621: swap
      // 622: bipush 10
      // 624: swap
      // 625: aastore
      // 626: dup_x2
      // 627: dup_x2
      // 628: pop
      // 629: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 62c: bipush 9
      // 62e: swap
      // 62f: aastore
      // 630: dup_x2
      // 631: dup_x2
      // 632: pop
      // 633: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 636: bipush 8
      // 638: swap
      // 639: aastore
      // 63a: dup_x2
      // 63b: dup_x2
      // 63c: pop
      // 63d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 640: bipush 7
      // 642: swap
      // 643: aastore
      // 644: dup_x2
      // 645: dup_x2
      // 646: pop
      // 647: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 64a: bipush 6
      // 64c: swap
      // 64d: aastore
      // 64e: dup_x2
      // 64f: dup_x2
      // 650: pop
      // 651: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 654: bipush 5
      // 655: swap
      // 656: aastore
      // 657: dup_x2
      // 658: dup_x2
      // 659: pop
      // 65a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 65d: bipush 4
      // 65e: swap
      // 65f: aastore
      // 660: dup_x2
      // 661: dup_x2
      // 662: pop
      // 663: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 666: bipush 3
      // 667: swap
      // 668: aastore
      // 669: dup_x2
      // 66a: dup_x2
      // 66b: pop
      // 66c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 66f: bipush 2
      // 670: swap
      // 671: aastore
      // 672: dup_x2
      // 673: dup_x2
      // 674: pop
      // 675: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 678: bipush 1
      // 679: swap
      // 67a: aastore
      // 67b: dup_x2
      // 67c: dup_x2
      // 67d: pop
      // 67e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 681: bipush 0
      // 682: swap
      // 683: aastore
      // 684: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7415 ]
      // 687: lload 1
      // 688: invokedynamic Ó (Ljava/lang/Object;JJ)V bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68d: return
      // 68e: invokestatic dev/krypton/3.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 691: athrow
      // 692: dload 3
      // 693: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 404 ]
      // 696: dcmpl
      // 697: iload 77
      // 699: ifeq 6da
      // 69c: ifne 7f4
      // 69f: goto 6a6
      // 6a2: invokestatic dev/krypton/3.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6a5: athrow
      // 6a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7416 ]
      // 6a9: lload 1
      // 6aa: invokedynamic ï (JJ)Ldev/krypton/2z; bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6af: iload 77
      // 6b1: ifeq 7fd
      // 6b4: goto 6bb
      // 6b7: invokestatic dev/krypton/3.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6ba: athrow
      // 6bb: lload 65
      // 6bd: bipush 1
      // 6be: anewarray 4
      // 6c1: dup_x2
      // 6c2: dup_x2
      // 6c3: pop
      // 6c4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6c7: bipush 0
      // 6c8: swap
      // 6c9: aastore
      // 6ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7417 ]
      // 6cd: lload 1
      // 6ce: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d3: goto 6da
      // 6d6: invokestatic dev/krypton/3.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6d9: athrow
      // 6da: ifeq 7f4
      // 6dd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7418 ]
      // 6e0: lload 1
      // 6e1: invokedynamic ï (JJ)Ldev/krypton/2z; bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e6: dload 13
      // 6e8: dload 86
      // 6ea: dsub
      // 6eb: lload 39
      // 6ed: dup2_x2
      // 6ee: pop2
      // 6ef: dload 15
      // 6f1: dload 86
      // 6f3: dsub
      // 6f4: dload 17
      // 6f6: dload 86
      // 6f8: dadd
      // 6f9: dload 19
      // 6fb: dload 86
      // 6fd: dadd
      // 6fe: bipush 5
      // 6ff: anewarray 4
      // 702: dup_x2
      // 703: dup_x2
      // 704: pop
      // 705: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 708: bipush 4
      // 709: swap
      // 70a: aastore
      // 70b: dup_x2
      // 70c: dup_x2
      // 70d: pop
      // 70e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 711: bipush 3
      // 712: swap
      // 713: aastore
      // 714: dup_x2
      // 715: dup_x2
      // 716: pop
      // 717: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 71a: bipush 2
      // 71b: swap
      // 71c: aastore
      // 71d: dup_x2
      // 71e: dup_x2
      // 71f: pop
      // 720: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 723: bipush 1
      // 724: swap
      // 725: aastore
      // 726: dup_x2
      // 727: dup_x2
      // 728: pop
      // 729: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 72c: bipush 0
      // 72d: swap
      // 72e: aastore
      // 72f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7419 ]
      // 732: lload 1
      // 733: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 738: dload 13
      // 73a: dload 15
      // 73c: dload 17
      // 73e: dload 19
      // 740: dload 21
      // 742: dload 23
      // 744: lload 67
      // 746: dload 25
      // 748: dload 27
      // 74a: dload 86
      // 74c: aload 5
      // 74e: iload 6
      // 750: dload 9
      // 752: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 405 ]
      // 755: dload 7
      // 757: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7420 ]
      // 75a: lload 1
      // 75b: invokedynamic Ó (DDJJ)D bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 760: d2f
      // 761: bipush 14
      // 763: anewarray 4
      // 766: dup_x1
      // 767: swap
      // 768: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 76b: bipush 13
      // 76d: swap
      // 76e: aastore
      // 76f: dup_x2
      // 770: dup_x2
      // 771: pop
      // 772: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 775: bipush 12
      // 777: swap
      // 778: aastore
      // 779: dup_x1
      // 77a: swap
      // 77b: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 77e: bipush 11
      // 780: swap
      // 781: aastore
      // 782: dup_x1
      // 783: swap
      // 784: bipush 10
      // 786: swap
      // 787: aastore
      // 788: dup_x2
      // 789: dup_x2
      // 78a: pop
      // 78b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 78e: bipush 9
      // 790: swap
      // 791: aastore
      // 792: dup_x2
      // 793: dup_x2
      // 794: pop
      // 795: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 798: bipush 8
      // 79a: swap
      // 79b: aastore
      // 79c: dup_x2
      // 79d: dup_x2
      // 79e: pop
      // 79f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 7a2: bipush 7
      // 7a4: swap
      // 7a5: aastore
      // 7a6: dup_x2
      // 7a7: dup_x2
      // 7a8: pop
      // 7a9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7ac: bipush 6
      // 7ae: swap
      // 7af: aastore
      // 7b0: dup_x2
      // 7b1: dup_x2
      // 7b2: pop
      // 7b3: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 7b6: bipush 5
      // 7b7: swap
      // 7b8: aastore
      // 7b9: dup_x2
      // 7ba: dup_x2
      // 7bb: pop
      // 7bc: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 7bf: bipush 4
      // 7c0: swap
      // 7c1: aastore
      // 7c2: dup_x2
      // 7c3: dup_x2
      // 7c4: pop
      // 7c5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 7c8: bipush 3
      // 7c9: swap
      // 7ca: aastore
      // 7cb: dup_x2
      // 7cc: dup_x2
      // 7cd: pop
      // 7ce: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 7d1: bipush 2
      // 7d2: swap
      // 7d3: aastore
      // 7d4: dup_x2
      // 7d5: dup_x2
      // 7d6: pop
      // 7d7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 7da: bipush 1
      // 7db: swap
      // 7dc: aastore
      // 7dd: dup_x2
      // 7de: dup_x2
      // 7df: pop
      // 7e0: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 7e3: bipush 0
      // 7e4: swap
      // 7e5: aastore
      // 7e6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7421 ]
      // 7e9: lload 1
      // 7ea: invokedynamic Ó (Ljava/lang/Object;JJ)V bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7ef: return
      // 7f0: invokestatic dev/krypton/3.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7f3: athrow
      // 7f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7422 ]
      // 7f7: lload 1
      // 7f8: invokedynamic ï (JJ)Ldev/krypton/2z; bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7fd: dload 13
      // 7ff: dload 86
      // 801: dsub
      // 802: lload 47
      // 804: dup2_x2
      // 805: pop2
      // 806: dload 15
      // 808: dload 86
      // 80a: dsub
      // 80b: dload 17
      // 80d: dload 86
      // 80f: dadd
      // 810: dload 19
      // 812: dload 86
      // 814: dadd
      // 815: bipush 5
      // 816: anewarray 4
      // 819: dup_x2
      // 81a: dup_x2
      // 81b: pop
      // 81c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 81f: bipush 4
      // 820: swap
      // 821: aastore
      // 822: dup_x2
      // 823: dup_x2
      // 824: pop
      // 825: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 828: bipush 3
      // 829: swap
      // 82a: aastore
      // 82b: dup_x2
      // 82c: dup_x2
      // 82d: pop
      // 82e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 831: bipush 2
      // 832: swap
      // 833: aastore
      // 834: dup_x2
      // 835: dup_x2
      // 836: pop
      // 837: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 83a: bipush 1
      // 83b: swap
      // 83c: aastore
      // 83d: dup_x2
      // 83e: dup_x2
      // 83f: pop
      // 840: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 843: bipush 0
      // 844: swap
      // 845: aastore
      // 846: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7423 ]
      // 849: lload 1
      // 84a: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84f: aconst_null
      // 850: astore 88
      // 852: iload 6
      // 854: ifeq 871
      // 857: lload 29
      // 859: bipush 1
      // 85a: anewarray 4
      // 85d: dup_x2
      // 85e: dup_x2
      // 85f: pop
      // 860: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 863: bipush 0
      // 864: swap
      // 865: aastore
      // 866: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7424 ]
      // 869: lload 1
      // 86a: invokedynamic Ó (Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/textures/GpuTextureView; bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86f: astore 88
      // 871: aload 88
      // 873: ifnull 87e
      // 876: bipush 1
      // 877: goto 87f
      // 87a: invokestatic dev/krypton/3.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 87d: athrow
      // 87e: bipush 0
      // 87f: istore 89
      // 881: aload 88
      // 883: iload 77
      // 885: ifeq 8b1
      // 888: ifnonnull 8b3
      // 88b: goto 892
      // 88e: invokestatic dev/krypton/3.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 891: athrow
      // 892: lload 69
      // 894: bipush 1
      // 895: anewarray 4
      // 898: dup_x2
      // 899: dup_x2
      // 89a: pop
      // 89b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 89e: bipush 0
      // 89f: swap
      // 8a0: aastore
      // 8a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7425 ]
      // 8a4: lload 1
      // 8a5: invokedynamic Ó (Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/textures/GpuTextureView; bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8aa: goto 8b1
      // 8ad: invokestatic dev/krypton/3.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 8b0: athrow
      // 8b1: astore 88
      // 8b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7426 ]
      // 8b6: lload 1
      // 8b7: invokedynamic ï (JJ)Ldev/krypton/9s; bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8bc: iload 77
      // 8be: ifeq 962
      // 8c1: ifnonnull 904
      // 8c4: goto 8cb
      // 8c7: invokestatic dev/krypton/3.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 8ca: athrow
      // 8cb: new dev/krypton/9s
      // 8ce: dup
      // 8cf: lload 41
      // 8d1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7427 ]
      // 8d4: lload 1
      // 8d5: invokedynamic ï (JJ)Lcom/mojang/blaze3d/vertex/VertexFormat; bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7428 ]
      // 8dd: lload 1
      // 8de: invokedynamic ï (JJ)Lcom/mojang/blaze3d/vertex/VertexFormat$class_5596; bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e3: bipush 4
      // 8e4: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 883 ]
      // 8e7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7429 ]
      // 8ea: lload 1
      // 8eb: lxor
      // 8ec: invokedynamic b (IJ)I bsm=dev/krypton/3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f1: invokespecial dev/krypton/9s.<init> (JLcom/mojang/blaze3d/vertex/VertexFormat;Lcom/mojang/blaze3d/vertex/VertexFormat$class_5596;II)V
      // 8f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7430 ]
      // 8f7: lload 1
      // 8f8: invokedynamic G (Ldev/krypton/9s;JJ)V bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8fd: goto 904
      // 900: invokestatic dev/krypton/3.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 903: athrow
      // 904: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7431 ]
      // 907: lload 1
      // 908: invokedynamic ï (JJ)Ldev/krypton/9s; bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90d: lload 57
      // 90f: bipush 1
      // 910: anewarray 4
      // 913: dup_x2
      // 914: dup_x2
      // 915: pop
      // 916: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 919: bipush 0
      // 91a: swap
      // 91b: aastore
      // 91c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7432 ]
      // 91f: lload 1
      // 920: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 925: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7433 ]
      // 928: lload 1
      // 929: invokedynamic ï (JJ)Ldev/krypton/9s; bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92e: dload 13
      // 930: dload 86
      // 932: dsub
      // 933: dload 15
      // 935: dload 86
      // 937: dsub
      // 938: lload 51
      // 93a: bipush 3
      // 93b: anewarray 4
      // 93e: dup_x2
      // 93f: dup_x2
      // 940: pop
      // 941: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 944: bipush 2
      // 945: swap
      // 946: aastore
      // 947: dup_x2
      // 948: dup_x2
      // 949: pop
      // 94a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 94d: bipush 1
      // 94e: swap
      // 94f: aastore
      // 950: dup_x2
      // 951: dup_x2
      // 952: pop
      // 953: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 956: bipush 0
      // 957: swap
      // 958: aastore
      // 959: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7434 ]
      // 95c: lload 1
      // 95d: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 962: lload 31
      // 964: bipush 1
      // 965: anewarray 4
      // 968: dup_x2
      // 969: dup_x2
      // 96a: pop
      // 96b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 96e: bipush 0
      // 96f: swap
      // 970: aastore
      // 971: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7435 ]
      // 974: lload 1
      // 975: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97a: istore 90
      // 97c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7436 ]
      // 97f: lload 1
      // 980: invokedynamic ï (JJ)Ldev/krypton/9s; bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 985: dload 13
      // 987: dload 86
      // 989: dsub
      // 98a: dload 19
      // 98c: dload 86
      // 98e: dadd
      // 98f: lload 51
      // 991: bipush 3
      // 992: anewarray 4
      // 995: dup_x2
      // 996: dup_x2
      // 997: pop
      // 998: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 99b: bipush 2
      // 99c: swap
      // 99d: aastore
      // 99e: dup_x2
      // 99f: dup_x2
      // 9a0: pop
      // 9a1: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 9a4: bipush 1
      // 9a5: swap
      // 9a6: aastore
      // 9a7: dup_x2
      // 9a8: dup_x2
      // 9a9: pop
      // 9aa: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 9ad: bipush 0
      // 9ae: swap
      // 9af: aastore
      // 9b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7437 ]
      // 9b3: lload 1
      // 9b4: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b9: lload 31
      // 9bb: bipush 1
      // 9bc: anewarray 4
      // 9bf: dup_x2
      // 9c0: dup_x2
      // 9c1: pop
      // 9c2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9c5: bipush 0
      // 9c6: swap
      // 9c7: aastore
      // 9c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7438 ]
      // 9cb: lload 1
      // 9cc: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d1: istore 91
      // 9d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7439 ]
      // 9d6: lload 1
      // 9d7: invokedynamic ï (JJ)Ldev/krypton/9s; bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9dc: dload 17
      // 9de: dload 86
      // 9e0: dadd
      // 9e1: dload 19
      // 9e3: dload 86
      // 9e5: dadd
      // 9e6: lload 51
      // 9e8: bipush 3
      // 9e9: anewarray 4
      // 9ec: dup_x2
      // 9ed: dup_x2
      // 9ee: pop
      // 9ef: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9f2: bipush 2
      // 9f3: swap
      // 9f4: aastore
      // 9f5: dup_x2
      // 9f6: dup_x2
      // 9f7: pop
      // 9f8: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 9fb: bipush 1
      // 9fc: swap
      // 9fd: aastore
      // 9fe: dup_x2
      // 9ff: dup_x2
      // a00: pop
      // a01: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // a04: bipush 0
      // a05: swap
      // a06: aastore
      // a07: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7440 ]
      // a0a: lload 1
      // a0b: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a10: lload 31
      // a12: bipush 1
      // a13: anewarray 4
      // a16: dup_x2
      // a17: dup_x2
      // a18: pop
      // a19: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a1c: bipush 0
      // a1d: swap
      // a1e: aastore
      // a1f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7441 ]
      // a22: lload 1
      // a23: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a28: istore 92
      // a2a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7442 ]
      // a2d: lload 1
      // a2e: invokedynamic ï (JJ)Ldev/krypton/9s; bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a33: dload 17
      // a35: dload 86
      // a37: dadd
      // a38: dload 15
      // a3a: dload 86
      // a3c: dsub
      // a3d: lload 51
      // a3f: bipush 3
      // a40: anewarray 4
      // a43: dup_x2
      // a44: dup_x2
      // a45: pop
      // a46: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a49: bipush 2
      // a4a: swap
      // a4b: aastore
      // a4c: dup_x2
      // a4d: dup_x2
      // a4e: pop
      // a4f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // a52: bipush 1
      // a53: swap
      // a54: aastore
      // a55: dup_x2
      // a56: dup_x2
      // a57: pop
      // a58: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // a5b: bipush 0
      // a5c: swap
      // a5d: aastore
      // a5e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7443 ]
      // a61: lload 1
      // a62: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a67: lload 31
      // a69: bipush 1
      // a6a: anewarray 4
      // a6d: dup_x2
      // a6e: dup_x2
      // a6f: pop
      // a70: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a73: bipush 0
      // a74: swap
      // a75: aastore
      // a76: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7444 ]
      // a79: lload 1
      // a7a: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7f: istore 93
      // a81: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7445 ]
      // a84: lload 1
      // a85: invokedynamic ï (JJ)Ldev/krypton/9s; bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a8a: iload 90
      // a8c: iload 91
      // a8e: iload 92
      // a90: lload 59
      // a92: iload 93
      // a94: bipush 5
      // a95: anewarray 4
      // a98: dup_x1
      // a99: swap
      // a9a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // a9d: bipush 4
      // a9e: swap
      // a9f: aastore
      // aa0: dup_x2
      // aa1: dup_x2
      // aa2: pop
      // aa3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // aa6: bipush 3
      // aa7: swap
      // aa8: aastore
      // aa9: dup_x1
      // aaa: swap
      // aab: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // aae: bipush 2
      // aaf: swap
      // ab0: aastore
      // ab1: dup_x1
      // ab2: swap
      // ab3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // ab6: bipush 1
      // ab7: swap
      // ab8: aastore
      // ab9: dup_x1
      // aba: swap
      // abb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // abe: bipush 0
      // abf: swap
      // ac0: aastore
      // ac1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7446 ]
      // ac4: lload 1
      // ac5: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7447 ]
      // acd: lload 1
      // ace: invokedynamic ï (JJ)Ldev/krypton/9s; bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ad3: lload 43
      // ad5: bipush 1
      // ad6: anewarray 4
      // ad9: dup_x2
      // ada: dup_x2
      // adb: pop
      // adc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // adf: bipush 0
      // ae0: swap
      // ae1: aastore
      // ae2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7448 ]
      // ae5: lload 1
      // ae6: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aeb: dload 13
      // aed: d2f
      // aee: dload 15
      // af0: d2f
      // af1: dload 17
      // af3: d2f
      // af4: dload 19
      // af6: d2f
      // af7: dload 21
      // af9: d2f
      // afa: dload 23
      // afc: d2f
      // afd: dload 25
      // aff: d2f
      // b00: dload 27
      // b02: d2f
      // b03: aload 5
      // b05: aload 12
      // b07: aload 11
      // b09: dload 3
      // b0a: dload 82
      // b0c: lload 33
      // b0e: bipush 3
      // b0f: anewarray 4
      // b12: dup_x2
      // b13: dup_x2
      // b14: pop
      // b15: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // b18: bipush 2
      // b19: swap
      // b1a: aastore
      // b1b: dup_x2
      // b1c: dup_x2
      // b1d: pop
      // b1e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // b21: bipush 1
      // b22: swap
      // b23: aastore
      // b24: dup_x2
      // b25: dup_x2
      // b26: pop
      // b27: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // b2a: bipush 0
      // b2b: swap
      // b2c: aastore
      // b2d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7449 ]
      // b30: lload 1
      // b31: invokedynamic Ó (Ljava/lang/Object;JJ)D bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b36: d2f
      // b37: fload 84
      // b39: lload 37
      // b3b: fload 85
      // b3d: iload 89
      // b3f: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 406 ]
      // b42: dload 7
      // b44: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7450 ]
      // b47: lload 1
      // b48: invokedynamic Ó (DDJJ)D bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b4d: d2f
      // b4e: dload 9
      // b50: d2f
      // b51: bipush 18
      // b53: anewarray 4
      // b56: dup_x1
      // b57: swap
      // b58: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // b5b: bipush 17
      // b5d: swap
      // b5e: aastore
      // b5f: dup_x1
      // b60: swap
      // b61: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // b64: bipush 16
      // b66: swap
      // b67: aastore
      // b68: dup_x1
      // b69: swap
      // b6a: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // b6d: bipush 15
      // b6f: swap
      // b70: aastore
      // b71: dup_x1
      // b72: swap
      // b73: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // b76: bipush 14
      // b78: swap
      // b79: aastore
      // b7a: dup_x2
      // b7b: dup_x2
      // b7c: pop
      // b7d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // b80: bipush 13
      // b82: swap
      // b83: aastore
      // b84: dup_x1
      // b85: swap
      // b86: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // b89: bipush 12
      // b8b: swap
      // b8c: aastore
      // b8d: dup_x1
      // b8e: swap
      // b8f: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // b92: bipush 11
      // b94: swap
      // b95: aastore
      // b96: dup_x1
      // b97: swap
      // b98: bipush 10
      // b9a: swap
      // b9b: aastore
      // b9c: dup_x1
      // b9d: swap
      // b9e: bipush 9
      // ba0: swap
      // ba1: aastore
      // ba2: dup_x1
      // ba3: swap
      // ba4: bipush 8
      // ba6: swap
      // ba7: aastore
      // ba8: dup_x1
      // ba9: swap
      // baa: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // bad: bipush 7
      // baf: swap
      // bb0: aastore
      // bb1: dup_x1
      // bb2: swap
      // bb3: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // bb6: bipush 6
      // bb8: swap
      // bb9: aastore
      // bba: dup_x1
      // bbb: swap
      // bbc: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // bbf: bipush 5
      // bc0: swap
      // bc1: aastore
      // bc2: dup_x1
      // bc3: swap
      // bc4: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // bc7: bipush 4
      // bc8: swap
      // bc9: aastore
      // bca: dup_x1
      // bcb: swap
      // bcc: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // bcf: bipush 3
      // bd0: swap
      // bd1: aastore
      // bd2: dup_x1
      // bd3: swap
      // bd4: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // bd7: bipush 2
      // bd8: swap
      // bd9: aastore
      // bda: dup_x1
      // bdb: swap
      // bdc: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // bdf: bipush 1
      // be0: swap
      // be1: aastore
      // be2: dup_x1
      // be3: swap
      // be4: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // be7: bipush 0
      // be8: swap
      // be9: aastore
      // bea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7451 ]
      // bed: lload 1
      // bee: invokedynamic Ó (Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/buffers/GpuBufferSlice; bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bf3: astore 94
      // bf5: iload 6
      // bf7: iload 77
      // bf9: ifeq c26
      // bfc: ifne d15
      // bff: goto c06
      // c02: invokestatic dev/krypton/3.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // c05: athrow
      // c06: dload 3
      // c07: lload 1
      // c08: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7452 ]
      // c0b: lcmp
      // c0c: ifge c2b
      // c0f: iload 77
      // c11: ifeq c2b
      // c14: goto c1b
      // c17: invokestatic dev/krypton/3.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // c1a: athrow
      // c1b: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 407 ]
      // c1e: dcmpl
      // c1f: goto c26
      // c22: invokestatic dev/krypton/3.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // c25: athrow
      // c26: ifne d15
      // c29: dload 9
      // c2b: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 408 ]
      // c2e: dcmpl
      // c2f: ifne d15
      // c32: lload 45
      // c34: bipush 1
      // c35: anewarray 4
      // c38: dup_x2
      // c39: dup_x2
      // c3a: pop
      // c3b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // c3e: bipush 0
      // c3f: swap
      // c40: aastore
      // c41: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7453 ]
      // c44: lload 1
      // c45: invokedynamic Ó (Ljava/lang/Object;JJ)Ldev/krypton/4k; bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c4a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7454 ]
      // c4d: lload 1
      // c4e: invokedynamic ï (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c53: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7455 ]
      // c56: lload 1
      // c57: invokedynamic H (Ljava/lang/Object;JJ)Lnet/minecraft/class_276; bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c5c: lload 61
      // c5e: dup2_x1
      // c5f: pop2
      // c60: bipush 2
      // c61: anewarray 4
      // c64: dup_x1
      // c65: swap
      // c66: bipush 1
      // c67: swap
      // c68: aastore
      // c69: dup_x2
      // c6a: dup_x2
      // c6b: pop
      // c6c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // c6f: bipush 0
      // c70: swap
      // c71: aastore
      // c72: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7456 ]
      // c75: lload 1
      // c76: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/4k; bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c7b: lload 49
      // c7d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7457 ]
      // c80: lload 1
      // c81: invokedynamic ï (JJ)Lcom/mojang/blaze3d/pipeline/RenderPipeline; bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c86: bipush 2
      // c87: anewarray 4
      // c8a: dup_x1
      // c8b: swap
      // c8c: bipush 1
      // c8d: swap
      // c8e: aastore
      // c8f: dup_x2
      // c90: dup_x2
      // c91: pop
      // c92: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // c95: bipush 0
      // c96: swap
      // c97: aastore
      // c98: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7458 ]
      // c9b: lload 1
      // c9c: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/4k; bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ca1: lload 71
      // ca3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7459 ]
      // ca6: lload 1
      // ca7: invokedynamic ï (JJ)Ldev/krypton/9s; bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cac: bipush 2
      // cad: anewarray 4
      // cb0: dup_x1
      // cb1: swap
      // cb2: bipush 1
      // cb3: swap
      // cb4: aastore
      // cb5: dup_x2
      // cb6: dup_x2
      // cb7: pop
      // cb8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // cbb: bipush 0
      // cbc: swap
      // cbd: aastore
      // cbe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7460 ]
      // cc1: lload 1
      // cc2: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/4k; bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cc7: lload 63
      // cc9: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 884 ]
      // ccc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7461 ]
      // ccf: lload 1
      // cd0: lxor
      // cd1: invokedynamic e (IJ)Ljava/lang/String; bsm=dev/krypton/3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cd6: aload 94
      // cd8: bipush 3
      // cd9: anewarray 4
      // cdc: dup_x1
      // cdd: swap
      // cde: bipush 2
      // cdf: swap
      // ce0: aastore
      // ce1: dup_x1
      // ce2: swap
      // ce3: bipush 1
      // ce4: swap
      // ce5: aastore
      // ce6: dup_x2
      // ce7: dup_x2
      // ce8: pop
      // ce9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // cec: bipush 0
      // ced: swap
      // cee: aastore
      // cef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7462 ]
      // cf2: lload 1
      // cf3: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/4k; bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cf8: lload 53
      // cfa: bipush 1
      // cfb: anewarray 4
      // cfe: dup_x2
      // cff: dup_x2
      // d00: pop
      // d01: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // d04: bipush 0
      // d05: swap
      // d06: aastore
      // d07: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7463 ]
      // d0a: lload 1
      // d0b: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d10: return
      // d11: invokestatic dev/krypton/3.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // d14: athrow
      // d15: aload 88
      // d17: ifnonnull d1f
      // d1a: return
      // d1b: invokestatic dev/krypton/3.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // d1e: athrow
      // d1f: lload 45
      // d21: bipush 1
      // d22: anewarray 4
      // d25: dup_x2
      // d26: dup_x2
      // d27: pop
      // d28: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // d2b: bipush 0
      // d2c: swap
      // d2d: aastore
      // d2e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7464 ]
      // d31: lload 1
      // d32: invokedynamic Ó (Ljava/lang/Object;JJ)Ldev/krypton/4k; bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d37: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7465 ]
      // d3a: lload 1
      // d3b: invokedynamic ï (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d40: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7466 ]
      // d43: lload 1
      // d44: invokedynamic H (Ljava/lang/Object;JJ)Lnet/minecraft/class_276; bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d49: lload 61
      // d4b: dup2_x1
      // d4c: pop2
      // d4d: bipush 2
      // d4e: anewarray 4
      // d51: dup_x1
      // d52: swap
      // d53: bipush 1
      // d54: swap
      // d55: aastore
      // d56: dup_x2
      // d57: dup_x2
      // d58: pop
      // d59: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // d5c: bipush 0
      // d5d: swap
      // d5e: aastore
      // d5f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7467 ]
      // d62: lload 1
      // d63: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/4k; bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d68: lload 49
      // d6a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7468 ]
      // d6d: lload 1
      // d6e: invokedynamic ï (JJ)Lcom/mojang/blaze3d/pipeline/RenderPipeline; bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d73: bipush 2
      // d74: anewarray 4
      // d77: dup_x1
      // d78: swap
      // d79: bipush 1
      // d7a: swap
      // d7b: aastore
      // d7c: dup_x2
      // d7d: dup_x2
      // d7e: pop
      // d7f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // d82: bipush 0
      // d83: swap
      // d84: aastore
      // d85: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7469 ]
      // d88: lload 1
      // d89: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/4k; bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d8e: lload 71
      // d90: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7470 ]
      // d93: lload 1
      // d94: invokedynamic ï (JJ)Ldev/krypton/9s; bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d99: bipush 2
      // d9a: anewarray 4
      // d9d: dup_x1
      // d9e: swap
      // d9f: bipush 1
      // da0: swap
      // da1: aastore
      // da2: dup_x2
      // da3: dup_x2
      // da4: pop
      // da5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // da8: bipush 0
      // da9: swap
      // daa: aastore
      // dab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7471 ]
      // dae: lload 1
      // daf: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/4k; bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // db4: lload 63
      // db6: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 885 ]
      // db9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7472 ]
      // dbc: lload 1
      // dbd: lxor
      // dbe: invokedynamic e (IJ)Ljava/lang/String; bsm=dev/krypton/3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // dc3: aload 94
      // dc5: bipush 3
      // dc6: anewarray 4
      // dc9: dup_x1
      // dca: swap
      // dcb: bipush 2
      // dcc: swap
      // dcd: aastore
      // dce: dup_x1
      // dcf: swap
      // dd0: bipush 1
      // dd1: swap
      // dd2: aastore
      // dd3: dup_x2
      // dd4: dup_x2
      // dd5: pop
      // dd6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // dd9: bipush 0
      // dda: swap
      // ddb: aastore
      // ddc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7473 ]
      // ddf: lload 1
      // de0: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/4k; bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // de5: lload 55
      // de7: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 886 ]
      // dea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7474 ]
      // ded: lload 1
      // dee: lxor
      // def: invokedynamic e (IJ)Ljava/lang/String; bsm=dev/krypton/3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // df4: aload 88
      // df6: lload 75
      // df8: bipush 1
      // df9: anewarray 4
      // dfc: dup_x2
      // dfd: dup_x2
      // dfe: pop
      // dff: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // e02: bipush 0
      // e03: swap
      // e04: aastore
      // e05: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7475 ]
      // e08: lload 1
      // e09: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_12137; bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e0e: bipush 4
      // e0f: anewarray 4
      // e12: dup_x1
      // e13: swap
      // e14: bipush 3
      // e15: swap
      // e16: aastore
      // e17: dup_x1
      // e18: swap
      // e19: bipush 2
      // e1a: swap
      // e1b: aastore
      // e1c: dup_x1
      // e1d: swap
      // e1e: bipush 1
      // e1f: swap
      // e20: aastore
      // e21: dup_x2
      // e22: dup_x2
      // e23: pop
      // e24: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // e27: bipush 0
      // e28: swap
      // e29: aastore
      // e2a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7476 ]
      // e2d: lload 1
      // e2e: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/4k; bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e33: lload 53
      // e35: bipush 1
      // e36: anewarray 4
      // e39: dup_x2
      // e3a: dup_x2
      // e3b: pop
      // e3c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // e3f: bipush 0
      // e40: swap
      // e41: aastore
      // e42: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7477 ]
      // e45: lload 1
      // e46: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e4b: return
   }

   private static double _/* $VF was: 8*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Double
      // 07: invokevirtual java/lang/Double.doubleValue ()D
      // 0a: dstore 1
      // 0b: dup
      // 0c: bipush 2
      // 0d: aaload
      // 0e: checkcast java/lang/Long
      // 11: invokevirtual java/lang/Long.longValue ()J
      // 14: lstore 5
      // 16: pop
      // 17: getstatic dev/krypton/3.a J
      // 1a: lload 5
      // 1c: lxor
      // 1d: lstore 5
      // 1f: invokestatic dev/krypton/7H.6 ()Z
      // 22: istore 7
      // 24: dload 1
      // 25: iload 7
      // 27: ifeq 66
      // 2a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7478 ]
      // 2d: lload 5
      // 2f: invokedynamic Ó (DJJ)Z bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: ifeq 69
      // 37: goto 3e
      // 3a: invokestatic dev/krypton/3.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3d: athrow
      // 3e: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 409 ]
      // 41: aload 0
      // 42: bipush 1
      // 43: aaload
      // 44: checkcast java/lang/Double
      // 47: invokevirtual java/lang/Double.doubleValue ()D
      // 4a: dload 1
      // 4b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7479 ]
      // 4e: lload 5
      // 50: invokedynamic Ó (DDJJ)D bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 7480 ]
      // 58: lload 5
      // 5a: invokedynamic Ó (DDJJ)D bsm=dev/krypton/3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: goto 66
      // 62: invokestatic dev/krypton/3.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 65: athrow
      // 66: goto 6c
      // 69: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 410 ]
      // 6c: dreturn
   }

   static {
      a.b804821ee8d998c32.a.init(3.class, 51);
      long var20 = a ^ 132440926554211L;
      long var22 = (var20 ^ 378322271672799670L) & -418419872347457041L;
      a();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[3];
      int var16 = 0;
      String var15 = "\u0087§(÷°![\u0090ø§\u001e\u008a5¢ \u0010\u008e\u0002\u008d(p\bAzëÊ\u0092\u0012\u0002Õ\"\u000b  Q^à\u0014Í\u0094ìu¸\u001dÙ³]Ô³ÑÃHk©W\u0094Ä\u0093ýÞPØhõ\u0081 \tgÓkÉ7Ô7\u0083]¤6Ýºû\u0007VTZ5¿§«\u000f\u0083S`\u0088éH«Ý";
      int var17 = "\u0087§(÷°![\u0090ø§\u001e\u008a5¢ \u0010\u008e\u0002\u008d(p\bAzëÊ\u0092\u0012\u0002Õ\"\u000b  Q^à\u0014Í\u0094ìu¸\u001dÙ³]Ô³ÑÃHk©W\u0094Ä\u0093ýÞPØhõ\u0081 \tgÓkÉ7Ô7\u0083]¤6Ýºû\u0007VTZ5¿§«\u000f\u0083S`\u0088éH«Ý"
         .length();
      char var14 = ' ';
      int var13 = -1;

      while (true) {
         byte[] var19 = var11.doFinal(var15.substring(++var13, var13 + var14).getBytes("ISO-8859-1"));
         String var32 = a(var19).intern();
         int var10001 = -1;
         var18[var16++] = var32;
         if ((var13 += var14) >= var17) {
            b = var18;
            c = new String[3];
            g = new HashMap(13);
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var6 = new long[10];
            int var3 = 0;
            String var4 = "±\fà\u0096Ó\u009f\u0095S¶ãÑÓ\u0014\u009eZ\"Ã'¢§f¤\rò±ëÔ\u008e0ï\u008dP@\u0081®Aõ%ª¢8¼\u008cL7\u0097Þ\u0006\u001c\u0019\u0015Æ°ß|©/é¨\u0013zÛ2\u001f";
            int var5 = "±\fà\u0096Ó\u009f\u0095S¶ãÑÓ\u0014\u009eZ\"Ã'¢§f¤\rò±ëÔ\u008e0ï\u008dP@\u0081®Aõ%ª¢8¼\u008cL7\u0097Þ\u0006\u001c\u0019\u0015Æ°ß|©/é¨\u0013zÛ2\u001f"
               .length();
            byte var2 = 0;

            label32:
            while (true) {
               var10001 = var2;
               var2 += 8;
               byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
               long[] var27 = var6;
               var10001 = var3++;
               long var35 = (var7[0] & 255L) << 56
                  | (var7[1] & 255L) << 48
                  | (var7[2] & 255L) << 40
                  | (var7[3] & 255L) << 32
                  | (var7[4] & 255L) << 24
                  | (var7[5] & 255L) << 16
                  | (var7[6] & 255L) << 8
                  | var7[7] & 255L;
               byte var38 = -1;

               while (true) {
                  long var8 = var35;
                  byte[] var10 = var0.doFinal(
                     new byte[]{
                        (byte)(var8 >>> 56),
                        (byte)(var8 >>> 48),
                        (byte)(var8 >>> 40),
                        (byte)(var8 >>> 32),
                        (byte)(var8 >>> 24),
                        (byte)(var8 >>> 16),
                        (byte)(var8 >>> 8),
                        (byte)var8
                     }
                  );
                  long var40 = (var10[0] & 255L) << 56
                     | (var10[1] & 255L) << 48
                     | (var10[2] & 255L) << 40
                     | (var10[3] & 255L) << 32
                     | (var10[4] & 255L) << 24
                     | (var10[5] & 255L) << 16
                     | (var10[6] & 255L) << 8
                     | var10[7] & 255L;
                  switch (var38) {
                     case 0:
                        var27[var10001] = var40;
                        if (var2 >= var5) {
                           e = var6;
                           f = new Integer[10];
                           6 = new 2l(
                              b<"b">(17169, 2762396214782357848L ^ var20),
                              b<"b">(12933, 9183899942840172750L ^ var20),
                              b<"b">(16697, 5030860138707612542L ^ var20),
                              b<"b">(10865, 3829730968182528062L ^ var20),
                              var22
                           );
                           8 = new 2l(
                              b<"b">(1019, 756017029698433461L ^ var20),
                              b<"b">(32119, 3886231794034986811L ^ var20),
                              b<"b">(32119, 3886231794034986811L ^ var20),
                              b<"b">(4564, 704003154969469854L ^ var20),
                              var22
                           );
                           4 = new 2l(
                              b<"b">(32119, 3886231794034986811L ^ var20),
                              b<"b">(32119, 3886231794034986811L ^ var20),
                              b<"b">(32119, 3886231794034986811L ^ var20),
                              b<"b">(19897, 2958838972553297905L ^ var20),
                              var22
                           );
                           c<"G">(b<"b">(6704, 1572897407007631485L ^ var20), -1528666121482813498L, var20);
                           c<"G">(4.0F, -1528013593995828491L, var20);
                           return;
                        }
                        break;
                     default:
                        var27[var10001] = var40;
                        if (var2 < var5) {
                           continue label32;
                        }

                        var4 = "\u0098¼Zm¿Oñ\u009f½`¯\u0092A¶¹$";
                        var5 = "\u0098¼Zm¿Oñ\u009f½`¯\u0092A¶¹$".length();
                        var2 = 0;
                  }

                  byte var31 = var2;
                  var2 += 8;
                  var7 = var4.substring(var31, var2).getBytes("ISO-8859-1");
                  var27 = var6;
                  var10001 = var3++;
                  var35 = (var7[0] & 255L) << 56
                     | (var7[1] & 255L) << 48
                     | (var7[2] & 255L) << 40
                     | (var7[3] & 255L) << 32
                     | (var7[4] & 255L) << 24
                     | (var7[5] & 255L) << 16
                     | (var7[6] & 255L) << 8
                     | var7[7] & 255L;
                  var38 = 0;
               }
            }
         }

         var14 = var15.charAt(var13);
      }
   }

   private static 2Q a(2Q var0) {
      return var0;
   }

   private static native String a(byte[] var0);

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & (long)Constants.cl<"c",7481>()) ^ (int)Constants.ci<"c",887>();
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])d.get(var3);
            if (var4 == null) {
               var4 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",5448>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",5449>()),
                  new IvParameterSpec(new byte[8])
               };
               d.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException((String)Constants.cs<"c",5450>(), var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = b[var5].getBytes((String)Constants.cs<"c",5451>());
         c[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return c[var5];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException(
            (String)Constants.cs<"c",5452>() + (String)Constants.cs<"c",5453>() + var1 + (String)Constants.cs<"c",5454>() + var2.toString(), var5
         );
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",7482>()) ^ (int)Constants.ci<"c",888>();
      if (f[var3] == null) {
         byte[] var4 = new byte[]{
            (byte)(var1 >>> 56),
            (byte)(var1 >>> 48),
            (byte)(var1 >>> 40),
            (byte)(var1 >>> 32),
            (byte)(var1 >>> 24),
            (byte)(var1 >>> 16),
            (byte)(var1 >>> 8),
            (byte)var1
         };
         long var5 = e[var3];
         byte[] var7 = new byte[]{
            (byte)(var5 >>> 56),
            (byte)(var5 >>> 48),
            (byte)(var5 >>> 40),
            (byte)(var5 >>> 32),
            (byte)(var5 >>> 24),
            (byte)(var5 >>> 16),
            (byte)(var5 >>> 8),
            (byte)var5
         };
         Long var8 = Thread.currentThread().threadId();
         Object[] var9 = (Object[])g.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",5455>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",5456>()),
                  new IvParameterSpec(new byte[8])
               };
               g.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException((String)Constants.cs<"c",5457>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",889>()) << 24
            | (var10[5] & (int)Constants.ci<"c",890>()) << 16
            | (var10[6] & (int)Constants.ci<"c",891>()) << 8
            | var10[7] & (int)Constants.ci<"c",892>();
         f[var3] = var15;
      }

      return f[var3];
   }

   private static native int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException(
            (String)Constants.cs<"c",5458>() + (String)Constants.cs<"c",5459>() + var1 + (String)Constants.cs<"c",5460>() + var2.toString(), var5
         );
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      } else {
         Object var5 = h[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 30;
               case 1 -> 19;
               case 2 -> 16;
               case 3 -> 45;
               case 4 -> 12;
               case 5 -> 63;
               case 6 -> 11;
               case 7 -> 46;
               case 8 -> 27;
               case 9 -> 1;
               case 10 -> 62;
               case 11 -> 40;
               case 12 -> 6;
               case 13 -> 49;
               case 14 -> 14;
               case 15 -> 13;
               case 16 -> 52;
               case 17 -> 3;
               case 18 -> 8;
               case 19 -> 23;
               case 20 -> 0;
               case 21 -> 21;
               case 22 -> 20;
               case 23 -> 36;
               case 24 -> 48;
               case 25 -> 22;
               case 26 -> 42;
               case 27 -> 50;
               case 28 -> 53;
               case 29 -> 35;
               case 30 -> 2;
               case 31 -> 34;
               case 32 -> 26;
               case 33 -> 25;
               case 34 -> 41;
               case 35 -> 17;
               case 36 -> 60;
               case 37 -> 58;
               case 38 -> 59;
               case 39 -> 15;
               case 40 -> 54;
               case 41 -> 32;
               case 42 -> 47;
               case 43 -> 38;
               case 44 -> 29;
               case 45 -> 43;
               case 46 -> 55;
               case 47 -> 7;
               case 48 -> 24;
               case 49 -> 51;
               case 50 -> 44;
               case 51 -> 33;
               case 52 -> 56;
               case 53 -> 10;
               case 54 -> 5;
               case 55 -> 4;
               case 56 -> 9;
               case 57 -> 31;
               case 58 -> 28;
               case 59 -> 39;
               case 60 -> 61;
               case 61 -> 37;
               case 62 -> 18;
               default -> 57;
            };
            int[] var7 = new int[6];

            for (int var8 = 0; var8 < 6; var8++) {
               int var9 = 7 * (5 - var8);
               int var10 = (int)(var0 >>> var9 & 127L);
               var10 -= var6;
               if (var10 < 0) {
                  var10 += 128;
               }

               var7[var8] = var10;
            }

            char[] var13 = ((String)var5).toCharArray();

            for (int var14 = 0; var14 < var13.length; var14++) {
               int var16 = var7[var14 % var7.length];
               if (var16 == 0) {
                  break;
               }

               var13[var14] = (char)(var13[var14] ^ var16);
            }

            i[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      Object[] var10000 = h;
      h[0] = (String)Constants.cs<"c",5461>();
      var10000[1] = (String)Constants.cs<"c",5462>();
      var10000[2] = void.class;
      i[2] = (String)Constants.cs<"c",5463>();
      var10000[3] = (String)Constants.cs<"c",5464>();
      var10000[4] = (String)Constants.cs<"c",5465>();
      var10000[5] = (String)Constants.cs<"c",5466>();
      var10000[6] = float.class;
      i[6] = (String)Constants.cs<"c",5467>();
      var10000[7] = int.class;
      i[7] = (String)Constants.cs<"c",5468>();
      var10000[8] = (String)Constants.cs<"c",5469>();
      var10000[9] = double.class;
      i[9] = (String)Constants.cs<"c",5470>();
      var10000[10] = boolean.class;
      i[10] = (String)Constants.cs<"c",5471>();
      var10000[11] = (String)Constants.cs<"c",5472>();
      var10000[12] = (String)Constants.cs<"c",5473>();
      var10000[13] = (String)Constants.cs<"c",5474>();
      var10000[14] = (String)Constants.cs<"c",5475>();
      var10000[15] = (String)Constants.cs<"c",5476>();
      var10000[16] = (String)Constants.cs<"c",5477>();
      var10000[17] = (String)Constants.cs<"c",5478>();
      var10000[18] = (String)Constants.cs<"c",5479>();
      var10000[19] = (String)Constants.cs<"c",5480>();
      var10000[20] = (String)Constants.cs<"c",5481>();
      var10000[21] = (String)Constants.cs<"c",5482>();
      var10000[22] = (String)Constants.cs<"c",5483>();
      var10000[23] = (String)Constants.cs<"c",5484>();
      var10000[24] = (String)Constants.cs<"c",5485>();
      var10000[25] = (String)Constants.cs<"c",5486>();
      var10000[26] = (String)Constants.cs<"c",5487>();
      var10000[27] = (String)Constants.cs<"c",5488>();
      var10000[28] = (String)Constants.cs<"c",5489>();
      var10000[29] = (String)Constants.cs<"c",5490>();
      var10000[30] = (String)Constants.cs<"c",5491>();
      var10000[31] = (String)Constants.cs<"c",5492>();
      var10000[32] = (String)Constants.cs<"c",5493>();
      var10000[33] = (String)Constants.cs<"c",5494>();
      var10000[34] = (String)Constants.cs<"c",5495>();
      var10000[35] = (String)Constants.cs<"c",5496>();
      var10000[36] = (String)Constants.cs<"c",5497>();
      var10000[37] = (String)Constants.cs<"c",5498>();
      var10000[38] = (String)Constants.cs<"c",5499>();
      var10000[39] = (String)Constants.cs<"c",5500>();
      var10000[40] = (String)Constants.cs<"c",5501>();
      var10000[41] = (String)Constants.cs<"c",5502>();
      var10000[42] = (String)Constants.cs<"c",5503>();
      var10000[43] = (String)Constants.cs<"c",5504>();
      var10000[44] = (String)Constants.cs<"c",5505>();
      var10000[45] = (String)Constants.cs<"c",5506>();
      var10000[46] = (String)Constants.cs<"c",5507>();
      var10000[47] = (String)Constants.cs<"c",5508>();
      var10000[48] = (String)Constants.cs<"c",5509>();
      var10000[49] = (String)Constants.cs<"c",5510>();
      var10000[50] = (String)Constants.cs<"c",5511>();
      var10000[51] = (String)Constants.cs<"c",5512>();
      var10000[52] = (String)Constants.cs<"c",5513>();
      var10000[53] = (String)Constants.cs<"c",5514>();
      var10000[54] = (String)Constants.cs<"c",5515>();
      var10000[55] = (String)Constants.cs<"c",5516>();
      var10000[56] = (String)Constants.cs<"c",5517>();
      var10000[57] = (String)Constants.cs<"c",5518>();
      var10000[58] = (String)Constants.cs<"c",5519>();
      var10000[59] = (String)Constants.cs<"c",5520>();
      var10000[60] = (String)Constants.cs<"c",5521>();
      var10000[61] = (String)Constants.cs<"c",5522>();
      var10000[62] = (String)Constants.cs<"c",5523>();
      var10000[63] = (String)Constants.cs<"c",5524>();
      var10000[64] = (String)Constants.cs<"c",5525>();
      var10000[65] = (String)Constants.cs<"c",5526>();
      var10000[66] = (String)Constants.cs<"c",5527>();
      var10000[67] = (String)Constants.cs<"c",5528>();
      var10000[68] = (String)Constants.cs<"c",5529>();
      var10000[69] = (String)Constants.cs<"c",5530>();
      var10000[70] = (String)Constants.cs<"c",5531>();
      var10000[71] = (String)Constants.cs<"c",5532>();
      var10000[72] = (String)Constants.cs<"c",5533>();
      var10000[73] = (String)Constants.cs<"c",5534>();
      var10000[74] = (String)Constants.cs<"c",5535>();
      var10000[75] = (String)Constants.cs<"c",5536>();
      var10000[76] = (String)Constants.cs<"c",5537>();
      var10000[77] = (String)Constants.cs<"c",5538>();
      var10000[78] = (String)Constants.cs<"c",5539>();
      var10000[79] = (String)Constants.cs<"c",5540>();
      var10000[80] = (String)Constants.cs<"c",5541>();
      var10000[81] = (String)Constants.cs<"c",5542>();
      var10000[82] = (String)Constants.cs<"c",5543>();
      var10000[83] = (String)Constants.cs<"c",5544>();
      var10000[84] = (String)Constants.cs<"c",5545>();
      var10000[85] = (String)Constants.cs<"c",5546>();
      var10000[86] = (String)Constants.cs<"c",5547>();
      var10000[87] = (String)Constants.cs<"c",5548>();
      var10000[88] = (String)Constants.cs<"c",5549>();
      var10000[89] = (String)Constants.cs<"c",5550>();
      var10000[90] = (String)Constants.cs<"c",5551>();
      var10000[91] = (String)Constants.cs<"c",5552>();
      var10000[92] = (String)Constants.cs<"c",5553>();
      var10000[93] = (String)Constants.cs<"c",5554>();
      var10000[94] = (String)Constants.cs<"c",5555>();
      var10000[95] = (String)Constants.cs<"c",5556>();
      var10000[96] = (String)Constants.cs<"c",5557>();
      var10000[97] = (String)Constants.cs<"c",5558>();
      var10000[98] = (String)Constants.cs<"c",5559>();
      var10000[99] = (String)Constants.cs<"c",5560>();
      var10000[100] = (String)Constants.cs<"c",5561>();
      var10000[101] = (String)Constants.cs<"c",5562>();
      var10000[102] = (String)Constants.cs<"c",5563>();
      var10000[103] = (String)Constants.cs<"c",5564>();
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4]);
            h[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field b(Class var0, String var1, Class var2) {
      Field var3 = a(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = b(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field c(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               h[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     h[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",5565>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",5566>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",7483>(), 0L);
            }
         }
      }
   }

   private static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
      label33:
      for (Method var8 : var0.getDeclaredMethods()) {
         if (var8.getName().equals(var1) && var8.getReturnType() == var2) {
            Class[] var9 = var8.getParameterTypes();
            if (var9.length == var3) {
               for (int var10 = 0; var10 < var3; var10++) {
                  if (var9[var10] != var4[var10]) {
                     continue label33;
                  }
               }

               return var8;
            }
         }
      }

      return null;
   }

   private static Method b(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = a(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = b(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         int var11 = -1;
         int var12 = var9;

         do {
            var11++;
            var12++;
         } while ((var12 = var6.indexOf(8, var12)) > -1);

         int var13;
         Class[] var14 = new Class[var13 = var11 - 1];
         Class var15 = null;
         var12 = var9 + 1;

         for (int var16 = 0; var16 < var11; var16++) {
            int var17 = var6.indexOf(8, var12);
            var15 = b(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = a(var23, var10, var15, var13, var14);
            if (var26 != null) {
               h[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",5567>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",7484>(), 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = b(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     h[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",5568>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",5569>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",5570>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",7485>(), 0L);
            }
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 245 && var8 != 'f' && var8 != 239 && var8 != 'G') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'H') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 211) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 245) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'f') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 239) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",5571>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",5572>()))
            .append((String)Constants.cs<"c",5573>())
            .append(var15.toString());
         throw new RuntimeException(var13.toString());
      }
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException(
            (String)Constants.cs<"c",5574>() + (String)Constants.cs<"c",5575>() + var1 + (String)Constants.cs<"c",5576>() + var2.toString(), var5
         );
      }
   }
}
