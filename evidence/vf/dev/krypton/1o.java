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

public class 1O {
   private static final int 2;
   private static final 7[] 4;
   private static final long a = dev.krypton.d.a(-6329657673111742356L, -3989073622530671179L, MethodHandles.lookup().lookupClass()).a(89174286620573L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;
   private static final Object[] h = new Object[74];
   private static final String[] i = new String[74];

   private _O/* $VF was: 1O*/() {
   }

   static double _/* $VF was: 9*/(Object[] var0) {
      double var4 = (Double)var0[2];
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      long var6 = (var1 ^ (long)Constants.cl<"c",2773>()) & (long)Constants.cl<"c",2774>();
      return var4
         / c<"Ä">(
            (double)Constants.cd<"c",166>(),
            c<"õ">((3h)var0[1], new Object[]{var6}, (long)Constants.cl<"c",2775>(), var1),
            (long)Constants.cl<"c",2776>(),
            var1
         );
   }

   static double _/* $VF was: 1*/(Object[] var0) {
      3h var1 = (3h)var0[0];
      long var5 = (Long)var0[3];
      double var3 = (Double)var0[2];
      String var2 = (String)var0[1];
      var5 = a ^ var5;
      long var7 = (var5 ^ (long)Constants.cl<"c",2777>()) & (long)Constants.cl<"c",2778>();
      double var10003 = (double)Constants.cd<"c",167>();
      Object[] var10006 = new Object[]{null, null, null, null, var3};
      var10006[3] = var10003;
      var10006[2] = var7;
      var10006[1] = var2;
      var10006[0] = var1;
      return c<"L">(c<"Ä">(var10006, (long)Constants.cl<"c",2779>(), var5), (long)Constants.cl<"c",2780>(), var5);
   }

   static void _/* $VF was: 0*/(Object[] var0) {
      double var7 = (Double)var0[4];
      double var5 = (Double)var0[3];
      3h var2 = (3h)var0[0];
      long var9 = (Long)var0[5];
      2l var11 = (2l)var0[6];
      double var3 = (Double)var0[2];
      String var1 = (String)var0[1];
      var9 = a ^ var9;
      long var12 = (var9 ^ (long)Constants.cl<"c",2781>()) & (long)Constants.cl<"c",2782>();
      long var14 = (var9 ^ (long)Constants.cl<"c",2783>()) & (long)Constants.cl<"c",2784>();
      Object[] var10010 = new Object[]{null, var2, var7};
      var10010[0] = var12;
      Object[] var10008 = new Object[]{null, null, null, null, var11, c<"Ä">(var10010, (long)Constants.cl<"c",2785>(), var9)};
      var10008[3] = var5;
      var10008[2] = var14;
      var10008[1] = var3;
      var10008[0] = var1;
      c<"õ">(var2, var10008, (long)Constants.cl<"c",2786>(), var9);
   }

   static void _/* $VF was: 1*/(Object[] var0) {
      3h var13 = (3h)var0[0];
      double var3 = (Double)var0[3];
      long var9 = (Long)var0[6];
      double var1 = (Double)var0[2];
      String var12 = (String)var0[1];
      2l var11 = (2l)var0[7];
      double var5 = (Double)var0[4];
      double var7 = (Double)var0[5];
      var9 = a ^ var9;
      long var14 = (var9 ^ (long)Constants.cl<"c",2787>()) & (long)Constants.cl<"c",2788>();
      long var16 = (var9 ^ (long)Constants.cl<"c",2789>()) & (long)Constants.cl<"c",2790>();
      Object[] var10006 = new Object[]{null, null, null, null, var7};
      var10006[3] = var5;
      var10006[2] = var16;
      var10006[1] = var12;
      var10006[0] = var13;
      double var18 = c<"L">(c<"Ä">(var10006, (long)Constants.cl<"c",2791>(), var9), (long)Constants.cl<"c",2792>(), var9);
      double var10003 = var3 + (var7 - var18) / (double)Constants.cd<"c",168>();
      Object[] var10008 = new Object[]{null, null, null, null, null, var14, var11};
      var10008[4] = var18;
      var10008[3] = var10003;
      var10008[2] = var1;
      var10008[1] = var12;
      var10008[0] = var13;
      c<"Ä">(var10008, (long)Constants.cl<"c",2793>(), var9);
   }

   static void _/* $VF was: 4*/(Object[] var0) {
      long var9 = (Long)var0[5];
      double var5 = (Double)var0[3];
      3_ var2 = (3_)var0[1];
      3h var13 = (3h)var0[0];
      double var7 = (Double)var0[4];
      double var3 = (Double)var0[2];
      String var1 = (String)var0[7];
      double var11 = (Double)var0[6];
      var9 = a ^ var9;
      long var14 = (var9 ^ (long)Constants.cl<"c",2794>()) & (long)Constants.cl<"c",2795>();
      long var16 = (var9 ^ (long)Constants.cl<"c",2796>()) & (long)Constants.cl<"c",2797>();
      long var18 = (var9 ^ (long)Constants.cl<"c",2798>()) & (long)Constants.cl<"c",2799>();
      c<"õ">(var2, new Object[]{var18, var1}, (long)Constants.cl<"c",2800>(), var9);
      double var10004 = var5 + (var11 - c<"õ">(var13, new Object[]{var14}, (long)Constants.cl<"c",2801>(), var9)) / (double)Constants.cd<"c",169>();
      Object[] var10007 = new Object[]{null, null, null, null, var7};
      var10007[3] = var10004;
      var10007[2] = var3;
      var10007[1] = var13;
      var10007[0] = var16;
      c<"õ">(var2, var10007, (long)Constants.cl<"c",2802>(), var9);
   }

   static void _/* $VF was: 2*/(Object[] var0) {
      double var11 = (Double)var0[7];
      double var1 = (Double)var0[2];
      3h var14 = (3h)var0[0];
      long var3 = (Long)var0[3];
      2l var13 = (2l)var0[8];
      double var9 = (Double)var0[6];
      double var5 = (Double)var0[4];
      double var7 = (Double)var0[5];
      String var15 = (String)var0[1];
      var3 = a ^ var3;
      long var16 = (var3 ^ (long)Constants.cl<"c",2803>()) & (long)Constants.cl<"c",2804>();
      long var18 = (var3 ^ (long)Constants.cl<"c",2805>()) & (long)Constants.cl<"c",2806>();
      double var10003 = var7 - (double)Constants.cd<"c",170>();
      Object[] var10006 = new Object[]{null, null, null, null, var11};
      var10006[3] = var10003;
      var10006[2] = var18;
      var10006[1] = var15;
      var10006[0] = var14;
      7 var20 = c<"Ä">(var10006, (long)Constants.cl<"c",2807>(), var3);
      String var10001 = c<"L">(var20, (long)Constants.cl<"c",2808>(), var3);
      double var10002 = var1 + (var7 - c<"L">(var20, (long)Constants.cl<"c",2809>(), var3)) / (double)Constants.cd<"c",171>();
      var10003 = var5 + (var9 - c<"L">(var20, (long)Constants.cl<"c",2810>(), var3)) / (double)Constants.cd<"c",172>();
      Object[] var10008 = new Object[]{null, null, null, null, null, var16, var13};
      var10008[4] = var11;
      var10008[3] = var10003;
      var10008[2] = var10002;
      var10008[1] = var10001;
      var10008[0] = var14;
      c<"Ä">(var10008, (long)Constants.cl<"c",2811>(), var3);
   }

   static String _/* $VF was: 4*/(Object[] var0) {
      double var7 = (Double)var0[4];
      double var5 = (Double)var0[3];
      3h var2 = (3h)var0[0];
      String var1 = (String)var0[1];
      long var3 = (Long)var0[2];
      var3 = a ^ var3;
      long var9 = (var3 ^ (long)Constants.cl<"c",2812>()) & (long)Constants.cl<"c",2813>();
      Object[] var10006 = new Object[]{null, null, null, null, var7};
      var10006[3] = var5;
      var10006[2] = var9;
      var10006[1] = var1;
      var10006[0] = var2;
      return c<"L">(c<"Ä">(var10006, (long)Constants.cl<"c",2814>(), var3), (long)Constants.cl<"c",2815>(), var3);
   }

   private static 7 _/* $VF was: 1*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast dev/krypton/3h
      // 007: astore 1
      // 008: dup
      // 009: bipush 1
      // 00a: aaload
      // 00b: checkcast java/lang/String
      // 00e: astore 8
      // 010: dup
      // 011: bipush 4
      // 012: aaload
      // 013: checkcast java/lang/Double
      // 016: invokevirtual java/lang/Double.doubleValue ()D
      // 019: dstore 6
      // 01b: dup
      // 01c: bipush 3
      // 01d: aaload
      // 01e: checkcast java/lang/Double
      // 021: invokevirtual java/lang/Double.doubleValue ()D
      // 024: dstore 4
      // 026: dup
      // 027: bipush 2
      // 028: aaload
      // 029: checkcast java/lang/Long
      // 02c: invokevirtual java/lang/Long.longValue ()J
      // 02f: lstore 2
      // 030: pop
      // 031: getstatic dev/krypton/1O.a J
      // 034: lload 2
      // 035: lxor
      // 036: lstore 2
      // 037: lload 2
      // 038: dup2
      // 039: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2816 ]
      // 03c: lxor
      // 03d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2817 ]
      // 040: land
      // 041: lstore 9
      // 043: dup2
      // 044: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2818 ]
      // 047: lxor
      // 048: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2819 ]
      // 04b: land
      // 04c: lstore 11
      // 04e: dup2
      // 04f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2820 ]
      // 052: lxor
      // 053: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2821 ]
      // 056: land
      // 057: lstore 13
      // 059: dup2
      // 05a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2822 ]
      // 05d: lxor
      // 05e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2823 ]
      // 061: land
      // 062: lstore 15
      // 064: dup2
      // 065: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2824 ]
      // 068: lxor
      // 069: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2825 ]
      // 06c: land
      // 06d: lstore 17
      // 06f: dup2
      // 070: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2826 ]
      // 073: lxor
      // 074: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2827 ]
      // 077: land
      // 078: lstore 19
      // 07a: pop2
      // 07b: lload 19
      // 07d: bipush 1
      // 07e: anewarray 4
      // 081: dup_x2
      // 082: dup_x2
      // 083: pop
      // 084: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 087: bipush 0
      // 088: swap
      // 089: aastore
      // 08a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2828 ]
      // 08d: lload 2
      // 08e: invokedynamic Ä (Ljava/lang/Object;JJ)J bsm=dev/krypton/1O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: lstore 22
      // 095: invokestatic dev/krypton/1Z.0 ()I
      // 098: dload 4
      // 09a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2829 ]
      // 09d: lload 2
      // 09e: invokedynamic Ä (DJJ)J bsm=dev/krypton/1O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: lstore 24
      // 0a5: dload 6
      // 0a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2830 ]
      // 0aa: lload 2
      // 0ab: invokedynamic Ä (DJJ)J bsm=dev/krypton/1O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: lstore 26
      // 0b2: aload 8
      // 0b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2831 ]
      // 0b7: lload 2
      // 0b8: invokedynamic õ (Ljava/lang/Object;JJ)I bsm=dev/krypton/1O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: istore 28
      // 0bf: istore 21
      // 0c1: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 351 ]
      // 0c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2832 ]
      // 0c7: lload 2
      // 0c8: lxor
      // 0c9: invokedynamic r (IJ)I bsm=dev/krypton/1O.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: iload 28
      // 0d0: imul
      // 0d1: lload 24
      // 0d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2833 ]
      // 0d6: lload 2
      // 0d7: invokedynamic Ä (JJJ)I bsm=dev/krypton/1O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: iadd
      // 0dd: istore 28
      // 0df: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 352 ]
      // 0e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2834 ]
      // 0e5: lload 2
      // 0e6: lxor
      // 0e7: invokedynamic r (IJ)I bsm=dev/krypton/1O.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: iload 28
      // 0ee: imul
      // 0ef: lload 26
      // 0f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2835 ]
      // 0f4: lload 2
      // 0f5: invokedynamic Ä (JJJ)I bsm=dev/krypton/1O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: iadd
      // 0fb: istore 28
      // 0fd: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 353 ]
      // 100: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2836 ]
      // 103: lload 2
      // 104: lxor
      // 105: invokedynamic r (IJ)I bsm=dev/krypton/1O.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: iload 28
      // 10c: imul
      // 10d: lload 22
      // 10f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2837 ]
      // 112: lload 2
      // 113: invokedynamic Ä (JJJ)I bsm=dev/krypton/1O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: iadd
      // 119: istore 28
      // 11b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2838 ]
      // 11e: lload 2
      // 11f: invokedynamic ä (JJ)[Ldev/krypton/7; bsm=dev/krypton/1O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: iload 28
      // 126: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 354 ]
      // 129: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2839 ]
      // 12c: lload 2
      // 12d: lxor
      // 12e: invokedynamic r (IJ)I bsm=dev/krypton/1O.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: iand
      // 134: aaload
      // 135: astore 29
      // 137: aload 29
      // 139: iload 21
      // 13b: ifne 191
      // 13e: lload 17
      // 140: aload 8
      // 142: lload 24
      // 144: lload 26
      // 146: lload 22
      // 148: bipush 5
      // 149: anewarray 4
      // 14c: dup_x2
      // 14d: dup_x2
      // 14e: pop
      // 14f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 152: bipush 4
      // 153: swap
      // 154: aastore
      // 155: dup_x2
      // 156: dup_x2
      // 157: pop
      // 158: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 15b: bipush 3
      // 15c: swap
      // 15d: aastore
      // 15e: dup_x2
      // 15f: dup_x2
      // 160: pop
      // 161: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 164: bipush 2
      // 165: swap
      // 166: aastore
      // 167: dup_x1
      // 168: swap
      // 169: bipush 1
      // 16a: swap
      // 16b: aastore
      // 16c: dup_x2
      // 16d: dup_x2
      // 16e: pop
      // 16f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 172: bipush 0
      // 173: swap
      // 174: aastore
      // 175: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2840 ]
      // 178: lload 2
      // 179: invokedynamic õ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/1O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17e: ifeq 192
      // 181: goto 188
      // 184: invokestatic dev/krypton/1O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 187: athrow
      // 188: aload 29
      // 18a: goto 191
      // 18d: invokestatic dev/krypton/1O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 190: athrow
      // 191: areturn
      // 192: lload 9
      // 194: aload 1
      // 195: dload 6
      // 197: bipush 3
      // 198: anewarray 4
      // 19b: dup_x2
      // 19c: dup_x2
      // 19d: pop
      // 19e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1a1: bipush 2
      // 1a2: swap
      // 1a3: aastore
      // 1a4: dup_x1
      // 1a5: swap
      // 1a6: bipush 1
      // 1a7: swap
      // 1a8: aastore
      // 1a9: dup_x2
      // 1aa: dup_x2
      // 1ab: pop
      // 1ac: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1af: bipush 0
      // 1b0: swap
      // 1b1: aastore
      // 1b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2841 ]
      // 1b5: lload 2
      // 1b6: invokedynamic Ä (Ljava/lang/Object;JJ)D bsm=dev/krypton/1O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bb: dstore 30
      // 1bd: aload 1
      // 1be: aload 8
      // 1c0: lload 11
      // 1c2: dload 30
      // 1c4: bipush 3
      // 1c5: anewarray 4
      // 1c8: dup_x2
      // 1c9: dup_x2
      // 1ca: pop
      // 1cb: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1ce: bipush 2
      // 1cf: swap
      // 1d0: aastore
      // 1d1: dup_x2
      // 1d2: dup_x2
      // 1d3: pop
      // 1d4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1d7: bipush 1
      // 1d8: swap
      // 1d9: aastore
      // 1da: dup_x1
      // 1db: swap
      // 1dc: bipush 0
      // 1dd: swap
      // 1de: aastore
      // 1df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2842 ]
      // 1e2: lload 2
      // 1e3: invokedynamic õ (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/1O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e8: dstore 32
      // 1ea: aload 1
      // 1eb: lload 13
      // 1ed: aload 8
      // 1ef: dload 4
      // 1f1: dload 30
      // 1f3: dload 32
      // 1f5: bipush 6
      // 1f7: anewarray 4
      // 1fa: dup_x2
      // 1fb: dup_x2
      // 1fc: pop
      // 1fd: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 200: bipush 5
      // 201: swap
      // 202: aastore
      // 203: dup_x2
      // 204: dup_x2
      // 205: pop
      // 206: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 209: bipush 4
      // 20a: swap
      // 20b: aastore
      // 20c: dup_x2
      // 20d: dup_x2
      // 20e: pop
      // 20f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 212: bipush 3
      // 213: swap
      // 214: aastore
      // 215: dup_x1
      // 216: swap
      // 217: bipush 2
      // 218: swap
      // 219: aastore
      // 21a: dup_x2
      // 21b: dup_x2
      // 21c: pop
      // 21d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 220: bipush 1
      // 221: swap
      // 222: aastore
      // 223: dup_x1
      // 224: swap
      // 225: bipush 0
      // 226: swap
      // 227: aastore
      // 228: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2843 ]
      // 22b: lload 2
      // 22c: invokedynamic Ä (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/1O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 231: astore 34
      // 233: aload 29
      // 235: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2844 ]
      // 238: lload 2
      // 239: lcmp
      // 23a: iflt 290
      // 23d: aload 8
      // 23f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2845 ]
      // 242: lload 2
      // 243: invokedynamic Í (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/1O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 248: aload 29
      // 24a: lload 24
      // 24c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2846 ]
      // 24f: lload 2
      // 250: invokedynamic Í (Ljava/lang/Object;JJJ)V bsm=dev/krypton/1O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 255: aload 29
      // 257: lload 26
      // 259: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2847 ]
      // 25c: lload 2
      // 25d: invokedynamic Í (Ljava/lang/Object;JJJ)V bsm=dev/krypton/1O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 262: aload 29
      // 264: lload 22
      // 266: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2848 ]
      // 269: lload 2
      // 26a: invokedynamic Í (Ljava/lang/Object;JJJ)V bsm=dev/krypton/1O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26f: aload 29
      // 271: dload 32
      // 273: iload 21
      // 275: ifne 2a7
      // 278: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2849 ]
      // 27b: lload 2
      // 27c: invokedynamic Í (Ljava/lang/Object;DJJ)V bsm=dev/krypton/1O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 281: aload 29
      // 283: aload 34
      // 285: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2850 ]
      // 288: lload 2
      // 289: invokedynamic Í (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/1O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28e: aload 29
      // 290: aload 34
      // 292: aload 8
      // 294: if_acmpne 2aa
      // 297: goto 29e
      // 29a: invokestatic dev/krypton/1O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 29d: athrow
      // 29e: dload 32
      // 2a0: goto 2a7
      // 2a3: invokestatic dev/krypton/1O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2a6: athrow
      // 2a7: goto 2d5
      // 2aa: aload 1
      // 2ab: aload 34
      // 2ad: lload 11
      // 2af: dload 30
      // 2b1: bipush 3
      // 2b2: anewarray 4
      // 2b5: dup_x2
      // 2b6: dup_x2
      // 2b7: pop
      // 2b8: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2bb: bipush 2
      // 2bc: swap
      // 2bd: aastore
      // 2be: dup_x2
      // 2bf: dup_x2
      // 2c0: pop
      // 2c1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2c4: bipush 1
      // 2c5: swap
      // 2c6: aastore
      // 2c7: dup_x1
      // 2c8: swap
      // 2c9: bipush 0
      // 2ca: swap
      // 2cb: aastore
      // 2cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2851 ]
      // 2cf: lload 2
      // 2d0: invokedynamic õ (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/1O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2852 ]
      // 2d8: lload 2
      // 2d9: invokedynamic Í (Ljava/lang/Object;DJJ)V bsm=dev/krypton/1O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2de: aload 29
      // 2e0: aload 1
      // 2e1: lload 15
      // 2e3: dload 30
      // 2e5: bipush 2
      // 2e6: anewarray 4
      // 2e9: dup_x2
      // 2ea: dup_x2
      // 2eb: pop
      // 2ec: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2ef: bipush 1
      // 2f0: swap
      // 2f1: aastore
      // 2f2: dup_x2
      // 2f3: dup_x2
      // 2f4: pop
      // 2f5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2f8: bipush 0
      // 2f9: swap
      // 2fa: aastore
      // 2fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2853 ]
      // 2fe: lload 2
      // 2ff: invokedynamic õ (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/1O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 304: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2854 ]
      // 307: lload 2
      // 308: invokedynamic Í (Ljava/lang/Object;DJJ)V bsm=dev/krypton/1O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30d: aload 29
      // 30f: dload 6
      // 311: dload 6
      // 313: dload 4
      // 315: dmul
      // 316: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 173 ]
      // 319: dload 32
      // 31b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2855 ]
      // 31e: lload 2
      // 31f: invokedynamic Ä (DDJJ)D bsm=dev/krypton/1O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 324: ddiv
      // 325: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2856 ]
      // 328: lload 2
      // 329: invokedynamic Ä (DDJJ)D bsm=dev/krypton/1O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2857 ]
      // 331: lload 2
      // 332: invokedynamic Í (Ljava/lang/Object;DJJ)V bsm=dev/krypton/1O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 337: aload 29
      // 339: areturn
   }

   private static String _/* $VF was: 3*/(Object[] param0) {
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
      // 004: checkcast java/lang/String
      // 007: astore 1
      // 008: dup
      // 009: bipush 0
      // 00a: aaload
      // 00b: checkcast dev/krypton/3h
      // 00e: astore 2
      // 00f: dup
      // 010: bipush 5
      // 011: aaload
      // 012: checkcast java/lang/Double
      // 015: invokevirtual java/lang/Double.doubleValue ()D
      // 018: dstore 7
      // 01a: dup
      // 01b: bipush 4
      // 01c: aaload
      // 01d: checkcast java/lang/Double
      // 020: invokevirtual java/lang/Double.doubleValue ()D
      // 023: dstore 5
      // 025: dup
      // 026: bipush 1
      // 027: aaload
      // 028: checkcast java/lang/Long
      // 02b: invokevirtual java/lang/Long.longValue ()J
      // 02e: lstore 9
      // 030: dup
      // 031: bipush 3
      // 032: aaload
      // 033: checkcast java/lang/Double
      // 036: invokevirtual java/lang/Double.doubleValue ()D
      // 039: dstore 3
      // 03a: pop
      // 03b: getstatic dev/krypton/1O.a J
      // 03e: lload 9
      // 040: lxor
      // 041: lstore 9
      // 043: lload 9
      // 045: dup2
      // 046: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2858 ]
      // 049: lxor
      // 04a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2859 ]
      // 04d: land
      // 04e: lstore 11
      // 050: pop2
      // 051: invokestatic dev/krypton/1Z.0 ()I
      // 054: istore 13
      // 056: dload 3
      // 057: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 174 ]
      // 05a: iload 13
      // 05c: ifne 075
      // 05f: dcmpg
      // 060: ifgt 072
      // 063: goto 06a
      // 066: invokestatic dev/krypton/1O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 069: athrow
      // 06a: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 2233 ]
      // 06d: areturn
      // 06e: invokestatic dev/krypton/1O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 071: athrow
      // 072: dload 7
      // 074: dload 3
      // 075: iload 13
      // 077: ifne 0c4
      // 07a: dcmpg
      // 07b: ifgt 08b
      // 07e: goto 085
      // 081: invokestatic dev/krypton/1O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 084: athrow
      // 085: aload 1
      // 086: areturn
      // 087: invokestatic dev/krypton/1O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 08a: athrow
      // 08b: aload 2
      // 08c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 355 ]
      // 08f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2860 ]
      // 092: lload 9
      // 094: lxor
      // 095: invokedynamic l (IJ)Ljava/lang/String; bsm=dev/krypton/1O.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: lload 11
      // 09c: dload 5
      // 09e: bipush 3
      // 09f: anewarray 4
      // 0a2: dup_x2
      // 0a3: dup_x2
      // 0a4: pop
      // 0a5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0a8: bipush 2
      // 0a9: swap
      // 0aa: aastore
      // 0ab: dup_x2
      // 0ac: dup_x2
      // 0ad: pop
      // 0ae: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b1: bipush 1
      // 0b2: swap
      // 0b3: aastore
      // 0b4: dup_x1
      // 0b5: swap
      // 0b6: bipush 0
      // 0b7: swap
      // 0b8: aastore
      // 0b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2861 ]
      // 0bc: lload 9
      // 0be: invokedynamic õ (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/1O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: dload 3
      // 0c4: dcmpl
      // 0c5: iload 13
      // 0c7: ifne 0dd
      // 0ca: ifle 0dc
      // 0cd: goto 0d4
      // 0d0: invokestatic dev/krypton/1O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d3: athrow
      // 0d4: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 2234 ]
      // 0d7: areturn
      // 0d8: invokestatic dev/krypton/1O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0db: athrow
      // 0dc: bipush 0
      // 0dd: istore 14
      // 0df: aload 1
      // 0e0: bipush 0
      // 0e1: aload 1
      // 0e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2862 ]
      // 0e5: lload 9
      // 0e7: invokedynamic õ (Ljava/lang/Object;JJ)I bsm=dev/krypton/1O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2863 ]
      // 0ef: lload 9
      // 0f1: invokedynamic õ (Ljava/lang/Object;IIJJ)I bsm=dev/krypton/1O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: istore 15
      // 0f8: iload 14
      // 0fa: iload 15
      // 0fc: if_icmpge 1bf
      // 0ff: iload 14
      // 101: iload 15
      // 103: iadd
      // 104: bipush 1
      // 105: iadd
      // 106: bipush 2
      // 107: idiv
      // 108: iload 13
      // 10a: ifne 1cd
      // 10d: istore 16
      // 10f: aload 1
      // 110: bipush 0
      // 111: iload 16
      // 113: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2864 ]
      // 116: lload 9
      // 118: invokedynamic õ (Ljava/lang/Object;IIJJ)I bsm=dev/krypton/1O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: istore 17
      // 11f: aload 2
      // 120: new java/lang/StringBuilder
      // 123: dup
      // 124: invokespecial java/lang/StringBuilder.<init> ()V
      // 127: aload 1
      // 128: bipush 0
      // 129: iload 17
      // 12b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2865 ]
      // 12e: lload 9
      // 130: invokedynamic õ (Ljava/lang/Object;IIJJ)Ljava/lang/String; bsm=dev/krypton/1O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2866 ]
      // 138: lload 9
      // 13a: invokedynamic õ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/1O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 356 ]
      // 142: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2867 ]
      // 145: lload 9
      // 147: lxor
      // 148: invokedynamic l (IJ)Ljava/lang/String; bsm=dev/krypton/1O.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2868 ]
      // 150: lload 9
      // 152: invokedynamic õ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/1O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2869 ]
      // 15a: lload 9
      // 15c: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/1O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: lload 11
      // 163: dload 5
      // 165: bipush 3
      // 166: anewarray 4
      // 169: dup_x2
      // 16a: dup_x2
      // 16b: pop
      // 16c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 16f: bipush 2
      // 170: swap
      // 171: aastore
      // 172: dup_x2
      // 173: dup_x2
      // 174: pop
      // 175: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 178: bipush 1
      // 179: swap
      // 17a: aastore
      // 17b: dup_x1
      // 17c: swap
      // 17d: bipush 0
      // 17e: swap
      // 17f: aastore
      // 180: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2870 ]
      // 183: lload 9
      // 185: invokedynamic õ (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/1O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: dload 3
      // 18b: dcmpg
      // 18c: iload 13
      // 18e: ifne 1b8
      // 191: ifgt 1ad
      // 194: goto 19b
      // 197: invokestatic dev/krypton/1O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 19a: athrow
      // 19b: iload 16
      // 19d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2871 ]
      // 1a0: lload 9
      // 1a2: lcmp
      // 1a3: ifle 1bc
      // 1a6: istore 14
      // 1a8: iload 13
      // 1aa: ifeq 1ba
      // 1ad: iload 16
      // 1af: bipush 1
      // 1b0: isub
      // 1b1: goto 1b8
      // 1b4: invokestatic dev/krypton/1O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1b7: athrow
      // 1b8: istore 15
      // 1ba: iload 13
      // 1bc: ifeq 0f8
      // 1bf: aload 1
      // 1c0: bipush 0
      // 1c1: iload 14
      // 1c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2872 ]
      // 1c6: lload 9
      // 1c8: invokedynamic õ (Ljava/lang/Object;IIJJ)I bsm=dev/krypton/1O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cd: istore 16
      // 1cf: new java/lang/StringBuilder
      // 1d2: dup
      // 1d3: invokespecial java/lang/StringBuilder.<init> ()V
      // 1d6: aload 1
      // 1d7: bipush 0
      // 1d8: iload 16
      // 1da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2873 ]
      // 1dd: lload 9
      // 1df: invokedynamic õ (Ljava/lang/Object;IIJJ)Ljava/lang/String; bsm=dev/krypton/1O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2874 ]
      // 1e7: lload 9
      // 1e9: invokedynamic õ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/1O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ee: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 357 ]
      // 1f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2875 ]
      // 1f4: lload 9
      // 1f6: lxor
      // 1f7: invokedynamic l (IJ)Ljava/lang/String; bsm=dev/krypton/1O.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2876 ]
      // 1ff: lload 9
      // 201: invokedynamic õ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/1O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 206: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2877 ]
      // 209: lload 9
      // 20b: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/1O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 210: areturn
   }

   static void _/* $VF was: 9*/(Object[] var0) {
      long var3 = (Long)var0[3];
      int var1 = (Integer)var0[2];
      3h var7 = (3h)var0[0];
      int var2 = (Integer)var0[4];
      int var5 = (Integer)var0[5];
      int var6 = (Integer)var0[1];
      var3 = a ^ var3;
      long var8 = (var3 ^ (long)Constants.cl<"c",2878>()) & (long)Constants.cl<"c",2879>();
      long var10 = (var3 ^ (long)Constants.cl<"c",2880>()) & (long)Constants.cl<"c",2881>();
      double var10002 = var6;
      double var10003 = var1;
      double var10004 = var6 + var2;
      double var10005 = var1 + var5;
      double var10006 = (double)Constants.cd<"c",175>();
      Object[] var10010 = new Object[]{null, null, null, null, null, null, c<"Ä">(new Object[]{var10}, (long)Constants.cl<"c",2882>(), var3), true};
      var10010[5] = var10006;
      var10010[4] = var10005;
      var10010[3] = var10004;
      var10010[2] = var10003;
      var10010[1] = var10002;
      var10010[0] = var8;
      c<"õ">(var7, var10010, (long)Constants.cl<"c",2883>(), var3);
   }

   static void _/* $VF was: 7*/(Object[] var0) {
      double var9 = (Double)var0[6];
      double var5 = (Double)var0[4];
      double var7 = (Double)var0[5];
      3h var13 = (3h)var0[1];
      double var3 = (Double)var0[3];
      long var11 = (Long)var0[0];
      double var1 = (Double)var0[2];
      var11 = a ^ var11;
      long var14 = (var11 ^ (long)Constants.cl<"c",2884>()) & (long)Constants.cl<"c",2885>();
      long var16 = (var11 ^ (long)Constants.cl<"c",2886>()) & (long)Constants.cl<"c",2887>();
      double var10004 = var1 + var5;
      double var10005 = var3 + var7;
      Object[] var10010 = new Object[]{null, null, null, null, null, null, c<"Ä">(new Object[]{var14}, (long)Constants.cl<"c",2888>(), var11), true};
      var10010[5] = var9;
      var10010[4] = var10005;
      var10010[3] = var10004;
      var10010[2] = var3;
      var10010[1] = var1;
      var10010[0] = var16;
      c<"õ">(var13, var10010, (long)Constants.cl<"c",2889>(), var11);
   }

   static void _/* $VF was: 3*/(Object[] var0) {
      2l var14 = (2l)var0[7];
      double var5 = (Double)var0[4];
      double var9 = (Double)var0[6];
      3h var13 = (3h)var0[1];
      double var3 = (Double)var0[3];
      double var7 = (Double)var0[5];
      long var11 = (Long)var0[0];
      double var1 = (Double)var0[2];
      var11 = a ^ var11;
      long var15 = (var11 ^ (long)Constants.cl<"c",2890>()) & (long)Constants.cl<"c",2891>();
      double var10004 = var1 + var5;
      double var10005 = var3 + var7;
      Object[] var10010 = new Object[]{null, null, null, null, null, null, var14, false};
      var10010[5] = var9;
      var10010[4] = var10005;
      var10010[3] = var10004;
      var10010[2] = var3;
      var10010[1] = var1;
      var10010[0] = var15;
      c<"õ">(var13, var10010, (long)Constants.cl<"c",2892>(), var11);
   }

   static void _/* $VF was: 5*/(Object[] var0) {
      String var1 = (String)var0[1];
      3h var2 = (3h)var0[0];
      long var5 = (Long)var0[3];
      double var3 = (Double)var0[2];
      double var7 = (Double)var0[4];
      var5 = a ^ var5;
      long var9 = (var5 ^ (long)Constants.cl<"c",2893>()) & (long)Constants.cl<"c",2894>();
      long var11 = (var5 ^ (long)Constants.cl<"c",2895>()) & (long)Constants.cl<"c",2896>();
      double var10003 = var3 - (double)Constants.cd<"c",176>();
      double var10004 = var7 - (double)Constants.cd<"c",177>();
      double var10005 = (double)Constants.cd<"c",178>();
      Object[] var10008 = new Object[]{null, null, null, null, null, c<"Ä">(new Object[]{var11}, (long)Constants.cl<"c",2897>(), var5)};
      var10008[4] = var10005;
      var10008[3] = var10004;
      var10008[2] = var10003;
      var10008[1] = var1;
      var10008[0] = var9;
      c<"õ">(var2, var10008, (long)Constants.cl<"c",2898>(), var5);
   }

   static {
      long var20 = a ^ 12619701709971L;
      a();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[2];
      int var16 = 0;
      String var15 = "\u0004æ4IÝA<9\u0097ç\u0097ªfJÓH\u0010§Ô\u0082ÁFds\u009e2µ>OË\u009fçË";
      int var17 = "\u0004æ4IÝA<9\u0097ç\u0097ªfJÓH\u0010§Ô\u0082ÁFds\u009e2µ>OË\u009fçË".length();
      char var14 = 16;
      int var13 = -1;

      while (true) {
         byte[] var19 = var11.doFinal(var15.substring(++var13, var13 + var14).getBytes("ISO-8859-1"));
         String var32 = a(var19).intern();
         int var10001 = -1;
         var18[var16++] = var32;
         if ((var13 += var14) >= var17) {
            b = var18;
            c = new String[2];
            g = new HashMap(13);
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var6 = new long[5];
            int var3 = 0;
            String var4 = "ó[&Ü-\u0005ëÞiç\u009f@;j\rü´H¥\u0006¾½OR";
            int var5 = "ó[&Ü-\u0005ëÞiç\u009f@;j\rü´H¥\u0006¾½OR".length();
            byte var2 = 0;

            label46:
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
                           f = new Integer[5];
                           2 = b<"r">(4670, var20 ^ 3743220594873274244L);
                           4 = new 7[b<"r">(10514, 6782439228886725803L ^ var20)];
                           int var22 = 0;

                           try {
                              while (var22 < c<"ä">(5638786167094592598L, var20).length) {
                                 c<"ä">(5638786167094592598L, var20)[var22] = new 7();
                                 var22++;
                              }

                              return;
                           } catch (2Q var23) {
                              throw a(var23);
                           }
                        }
                        break;
                     default:
                        var27[var10001] = var40;
                        if (var2 < var5) {
                           continue label46;
                        }

                        var4 = "T\u0097³Ðé\u008d\r&È\u0013K=53`û";
                        var5 = "T\u0097³Ðé\u008d\r&È\u0013K=53`û".length();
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

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = (int)Constants.ci<"c",358>() & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            char var6 = (char)((char)(var5 & 31) << 6);
            byte var8 = var0[++var4];
            var6 = (char)(var6 | (char)(var8 & 63));
            var3[var1++] = var6;
         } else if (var4 < var2 - 2) {
            char var12 = (char)((char)(var5 & 15) << '\f');
            byte var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63) << 6);
            var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63));
            var3[var1++] = var12;
         }
      }

      return new String(var3, 0, var1);
   }

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & (long)Constants.cl<"c",2899>()) ^ (int)Constants.ci<"c",359>();
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])d.get(var3);
            if (var4 == null) {
               var4 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",2235>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",2236>()),
                  new IvParameterSpec(new byte[8])
               };
               d.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException((String)Constants.cs<"c",2237>(), var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = b[var5].getBytes((String)Constants.cs<"c",2238>());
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
            (String)Constants.cs<"c",2239>() + (String)Constants.cs<"c",2240>() + var1 + (String)Constants.cs<"c",2241>() + var2.toString(), var5
         );
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",2900>()) ^ (int)Constants.ci<"c",360>();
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
                  Cipher.getInstance((String)Constants.cs<"c",2242>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",2243>()),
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
            throw new RuntimeException((String)Constants.cs<"c",2244>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",361>()) << 24
            | (var10[5] & (int)Constants.ci<"c",362>()) << 16
            | (var10[6] & (int)Constants.ci<"c",363>()) << 8
            | var10[7] & (int)Constants.ci<"c",364>();
         f[var3] = var15;
      }

      return f[var3];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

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
            (String)Constants.cs<"c",2245>() + (String)Constants.cs<"c",2246>() + var1 + (String)Constants.cs<"c",2247>() + var2.toString(), var5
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
               case 0 -> 12;
               case 1 -> 25;
               case 2 -> 23;
               case 3 -> 51;
               case 4 -> 13;
               case 5 -> 49;
               case 6 -> 7;
               case 7 -> 11;
               case 8 -> 42;
               case 9 -> 32;
               case 10 -> 50;
               case 11 -> 2;
               case 12 -> 16;
               case 13 -> 43;
               case 14 -> 6;
               case 15 -> 59;
               case 16 -> 29;
               case 17 -> 18;
               case 18 -> 21;
               case 19 -> 41;
               case 20 -> 57;
               case 21 -> 1;
               case 22 -> 19;
               case 23 -> 28;
               case 24 -> 10;
               case 25 -> 27;
               case 26 -> 47;
               case 27 -> 45;
               case 28 -> 8;
               case 29 -> 38;
               case 30 -> 63;
               case 31 -> 24;
               case 32 -> 15;
               case 33 -> 14;
               case 34 -> 61;
               case 35 -> 55;
               case 36 -> 52;
               case 37 -> 31;
               case 38 -> 54;
               case 39 -> 3;
               case 40 -> 22;
               case 41 -> 39;
               case 42 -> 5;
               case 43 -> 40;
               case 44 -> 46;
               case 45 -> 0;
               case 46 -> 4;
               case 47 -> 35;
               case 48 -> 62;
               case 49 -> 37;
               case 50 -> 44;
               case 51 -> 56;
               case 52 -> 48;
               case 53 -> 34;
               case 54 -> 53;
               case 55 -> 17;
               case 56 -> 30;
               case 57 -> 20;
               case 58 -> 9;
               case 59 -> 58;
               case 60 -> 33;
               case 61 -> 26;
               case 62 -> 36;
               default -> 60;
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
      h[0] = (String)Constants.cs<"c",2248>();
      var10000[1] = (String)Constants.cs<"c",2249>();
      var10000[2] = void.class;
      i[2] = (String)Constants.cs<"c",2250>();
      var10000[3] = (String)Constants.cs<"c",2251>();
      var10000[4] = double.class;
      i[4] = (String)Constants.cs<"c",2252>();
      var10000[5] = (String)Constants.cs<"c",2253>();
      var10000[6] = (String)Constants.cs<"c",2254>();
      var10000[7] = (String)Constants.cs<"c",2255>();
      var10000[8] = (String)Constants.cs<"c",2256>();
      var10000[9] = (String)Constants.cs<"c",2257>();
      var10000[10] = (String)Constants.cs<"c",2258>();
      var10000[11] = (String)Constants.cs<"c",2259>();
      var10000[12] = (String)Constants.cs<"c",2260>();
      var10000[13] = (String)Constants.cs<"c",2261>();
      var10000[14] = (String)Constants.cs<"c",2262>();
      var10000[15] = (String)Constants.cs<"c",2263>();
      var10000[16] = int.class;
      i[16] = (String)Constants.cs<"c",2264>();
      var10000[17] = (String)Constants.cs<"c",2265>();
      var10000[18] = (String)Constants.cs<"c",2266>();
      var10000[19] = (String)Constants.cs<"c",2267>();
      var10000[20] = (String)Constants.cs<"c",2268>();
      var10000[21] = (String)Constants.cs<"c",2269>();
      var10000[22] = (String)Constants.cs<"c",2270>();
      var10000[23] = (String)Constants.cs<"c",2271>();
      var10000[24] = (String)Constants.cs<"c",2272>();
      var10000[25] = (String)Constants.cs<"c",2273>();
      var10000[26] = (String)Constants.cs<"c",2274>();
      var10000[27] = long.class;
      i[27] = (String)Constants.cs<"c",2275>();
      var10000[28] = (String)Constants.cs<"c",2276>();
      var10000[29] = (String)Constants.cs<"c",2277>();
      var10000[30] = (String)Constants.cs<"c",2278>();
      var10000[31] = boolean.class;
      i[31] = (String)Constants.cs<"c",2279>();
      var10000[32] = (String)Constants.cs<"c",2280>();
      var10000[33] = (String)Constants.cs<"c",2281>();
      var10000[34] = (String)Constants.cs<"c",2282>();
      var10000[35] = (String)Constants.cs<"c",2283>();
      var10000[36] = (String)Constants.cs<"c",2284>();
      var10000[37] = (String)Constants.cs<"c",2285>();
      var10000[38] = (String)Constants.cs<"c",2286>();
      var10000[39] = (String)Constants.cs<"c",2287>();
      var10000[40] = (String)Constants.cs<"c",2288>();
      var10000[41] = (String)Constants.cs<"c",2289>();
      var10000[42] = (String)Constants.cs<"c",2290>();
      var10000[43] = (String)Constants.cs<"c",2291>();
      var10000[44] = (String)Constants.cs<"c",2292>();
      var10000[45] = (String)Constants.cs<"c",2293>();
      var10000[46] = (String)Constants.cs<"c",2294>();
      var10000[47] = (String)Constants.cs<"c",2295>();
      var10000[48] = (String)Constants.cs<"c",2296>();
      var10000[49] = (String)Constants.cs<"c",2297>();
      var10000[50] = (String)Constants.cs<"c",2298>();
      var10000[51] = (String)Constants.cs<"c",2299>();
      var10000[52] = (String)Constants.cs<"c",2300>();
      var10000[53] = (String)Constants.cs<"c",2301>();
      var10000[54] = (String)Constants.cs<"c",2302>();
      var10000[55] = (String)Constants.cs<"c",2303>();
      var10000[56] = (String)Constants.cs<"c",2304>();
      var10000[57] = (String)Constants.cs<"c",2305>();
      var10000[58] = (String)Constants.cs<"c",2306>();
      var10000[59] = (String)Constants.cs<"c",2307>();
      var10000[60] = (String)Constants.cs<"c",2308>();
      var10000[61] = (String)Constants.cs<"c",2309>();
      var10000[62] = (String)Constants.cs<"c",2310>();
      var10000[63] = (String)Constants.cs<"c",2311>();
      var10000[64] = (String)Constants.cs<"c",2312>();
      var10000[65] = (String)Constants.cs<"c",2313>();
      var10000[66] = (String)Constants.cs<"c",2314>();
      var10000[67] = (String)Constants.cs<"c",2315>();
      var10000[68] = (String)Constants.cs<"c",2316>();
      var10000[69] = (String)Constants.cs<"c",2317>();
      var10000[70] = (String)Constants.cs<"c",2318>();
      var10000[71] = (String)Constants.cs<"c",2319>();
      var10000[72] = (String)Constants.cs<"c",2320>();
      var10000[73] = (String)Constants.cs<"c",2321>();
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

            if (var12.getName().equals((String)Constants.cs<"c",2322>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",2323>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",2901>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",2324>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",2902>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",2325>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",2326>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",2327>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",2903>(), 0L);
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
         if (var8 != 'L' && var8 != 205 && var8 != 228 && var8 != 241) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 245) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 196) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'L') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 205) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 228) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",2328>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",2329>()))
            .append((String)Constants.cs<"c",2330>())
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
            (String)Constants.cs<"c",2331>() + (String)Constants.cs<"c",2332>() + var1 + (String)Constants.cs<"c",2333>() + var2.toString(), var5
         );
      }
   }
}
