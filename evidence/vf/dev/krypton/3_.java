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
import java.util.stream.IntStream;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class 3_ {
   private String 5;
   private int 8;
   private int 0;
   private int 9;
   private boolean 1;
   private boolean 4;
   private String 63;
   private Runnable 68;
   private long 6D;
   private double 6z;
   private double 6;
   private double 7;
   private double 2;
   private double 3;
   private static String 6l;
   private static final long a = dev.krypton.d.a(1239558694003273307L, -5221109529111314567L, MethodHandles.lookup().lookupClass()).a(127010758249397L);
   private static final long[] b;
   private static final Integer[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Long[] f;
   private static final Map g;
   private static final Object[] h = new Object[131];
   private static final String[] i = new String[131];

   public __/* $VF was: 3_*/(String var1, short var2, char var3, int var4, int var5) {
      long var6 = ((long)var2 << 48 | (long)var3 << 48 >>> 16 | (long)var5 << 32 >>> 32) ^ a;
      long var8 = (var6 ^ (long)Constants.cl<"c",15004>()) & (long)Constants.cl<"c",15005>();
      long var10 = (var6 ^ (long)Constants.cl<"c",15006>()) & (long)Constants.cl<"c",15007>();
      super();
      c<"Ï">(this, a<"d">((int)Constants.ci<"c",1731>(), (long)Constants.cl<"c",15008>() ^ var6), (long)Constants.cl<"c",15009>(), var6);
      c<"Ï">(this, (boolean)a<"d">((int)Constants.ci<"c",1732>(), (long)Constants.cl<"c",15010>() ^ var6), (long)Constants.cl<"c",15011>(), var6);
      c<"Ï">(this, (String)Constants.cs<"c",8499>(), (long)Constants.cl<"c",15012>(), var6);
      c<"Ï">(this, c<"F">((long)Constants.cl<"c",15013>(), var6), (long)Constants.cl<"c",15014>(), var6);
      c<"Ï">(this, c<"F">(0, var4, (long)Constants.cl<"c",15015>(), var6), (long)Constants.cl<"c",15016>(), var6);
      Object[] var10005 = new Object[]{
         null, c<"F">(new Object[]{var8, var1}, (long)Constants.cl<"c",15017>(), var6), c<"û">(this, (long)Constants.cl<"c",15018>(), var6)
      };
      var10005[0] = var10;
      c<"Ï">(this, c<"F">(var10005, (long)Constants.cl<"c",15019>(), var6), (long)Constants.cl<"c",15020>(), var6);
      c<"Ï">(this, c<"ý">(c<"û">(this, (long)Constants.cl<"c",15021>(), var6), (long)Constants.cl<"c",15022>(), var6), (long)Constants.cl<"c",15023>(), var6);
   }

   public __/* $VF was: 3_*/(int var1, int var2, byte var3) {
      long var4 = ((long)var1 << 32 | (long)var2 << 40 >>> 32 | (long)var3 << 56 >>> 56) ^ a;
      long var10001 = (var4 ^ (long)Constants.cl<"c",15024>()) & (long)Constants.cl<"c",15025>();
      int var6 = (int)(var10001 >>> 48);
      int var7 = (int)(var10001 << 16 >>> 48);
      int var8 = (int)(var10001 << 32 >>> 32);
      this((String)Constants.cs<"c",8500>(), (short)var6, (char)var7, a<"d">((int)Constants.ci<"c",1733>(), (long)Constants.cl<"c",15026>() ^ var4), var8);
   }

   public void _j/* $VF was: 5j*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast dev/krypton/3h
      // 007: astore 12
      // 009: dup
      // 00a: bipush 5
      // 00b: aaload
      // 00c: checkcast java/lang/Double
      // 00f: invokevirtual java/lang/Double.doubleValue ()D
      // 012: dstore 10
      // 014: dup
      // 015: bipush 3
      // 016: aaload
      // 017: checkcast java/lang/Double
      // 01a: invokevirtual java/lang/Double.doubleValue ()D
      // 01d: dstore 6
      // 01f: dup
      // 020: bipush 1
      // 021: aaload
      // 022: checkcast java/lang/Long
      // 025: invokevirtual java/lang/Long.longValue ()J
      // 028: lstore 2
      // 029: dup
      // 02a: bipush 4
      // 02b: aaload
      // 02c: checkcast java/lang/Double
      // 02f: invokevirtual java/lang/Double.doubleValue ()D
      // 032: dstore 8
      // 034: dup
      // 035: bipush 2
      // 036: aaload
      // 037: checkcast java/lang/Double
      // 03a: invokevirtual java/lang/Double.doubleValue ()D
      // 03d: dstore 4
      // 03f: pop
      // 040: getstatic dev/krypton/3_.a J
      // 043: lload 2
      // 044: lxor
      // 045: lstore 2
      // 046: lload 2
      // 047: dup2
      // 048: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15027 ]
      // 04b: lxor
      // 04c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15028 ]
      // 04f: land
      // 050: lstore 13
      // 052: dup2
      // 053: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15029 ]
      // 056: lxor
      // 057: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15030 ]
      // 05a: land
      // 05b: lstore 15
      // 05d: dup2
      // 05e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15031 ]
      // 061: lxor
      // 062: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15032 ]
      // 065: land
      // 066: lstore 17
      // 068: dup2
      // 069: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15033 ]
      // 06c: lxor
      // 06d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15034 ]
      // 070: land
      // 071: lstore 19
      // 073: dup2
      // 074: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15035 ]
      // 077: lxor
      // 078: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15036 ]
      // 07b: land
      // 07c: lstore 21
      // 07e: dup2
      // 07f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15037 ]
      // 082: lxor
      // 083: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15038 ]
      // 086: land
      // 087: lstore 23
      // 089: dup2
      // 08a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15039 ]
      // 08d: lxor
      // 08e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15040 ]
      // 091: land
      // 092: lstore 25
      // 094: pop2
      // 095: aload 0
      // 096: dload 4
      // 098: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15041 ]
      // 09b: lload 2
      // 09c: invokedynamic Ï (Ljava/lang/Object;DJJ)V bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: invokestatic dev/krypton/1Z.5 ()I
      // 0a4: aload 0
      // 0a5: dload 6
      // 0a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15042 ]
      // 0aa: lload 2
      // 0ab: invokedynamic Ï (Ljava/lang/Object;DJJ)V bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: istore 27
      // 0b2: aload 0
      // 0b3: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1552 ]
      // 0b6: dload 8
      // 0b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15043 ]
      // 0bb: lload 2
      // 0bc: invokedynamic F (DDJJ)D bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15044 ]
      // 0c4: lload 2
      // 0c5: invokedynamic Ï (Ljava/lang/Object;DJJ)V bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: aload 0
      // 0cb: dload 10
      // 0cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15045 ]
      // 0d0: lload 2
      // 0d1: invokedynamic Ï (Ljava/lang/Object;DJJ)V bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: aload 12
      // 0d8: aload 0
      // 0d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15046 ]
      // 0dc: lload 2
      // 0dd: invokedynamic û (Ljava/lang/Object;JJ)Z bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: ifeq 104
      // 0e5: lload 21
      // 0e7: bipush 1
      // 0e8: anewarray 4
      // 0eb: dup_x2
      // 0ec: dup_x2
      // 0ed: pop
      // 0ee: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f1: bipush 0
      // 0f2: swap
      // 0f3: aastore
      // 0f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15047 ]
      // 0f7: lload 2
      // 0f8: invokedynamic F (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: goto 11c
      // 100: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 103: athrow
      // 104: lload 25
      // 106: bipush 1
      // 107: anewarray 4
      // 10a: dup_x2
      // 10b: dup_x2
      // 10c: pop
      // 10d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 110: bipush 0
      // 111: swap
      // 112: aastore
      // 113: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15048 ]
      // 116: lload 2
      // 117: invokedynamic F (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: dload 4
      // 11e: lload 17
      // 120: dload 6
      // 122: dload 4
      // 124: dload 8
      // 126: dadd
      // 127: dload 6
      // 129: dload 10
      // 12b: dadd
      // 12c: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1553 ]
      // 12f: bipush 7
      // 131: anewarray 4
      // 134: dup_x2
      // 135: dup_x2
      // 136: pop
      // 137: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 13a: bipush 6
      // 13c: swap
      // 13d: aastore
      // 13e: dup_x2
      // 13f: dup_x2
      // 140: pop
      // 141: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 144: bipush 5
      // 145: swap
      // 146: aastore
      // 147: dup_x2
      // 148: dup_x2
      // 149: pop
      // 14a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 14d: bipush 4
      // 14e: swap
      // 14f: aastore
      // 150: dup_x2
      // 151: dup_x2
      // 152: pop
      // 153: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 156: bipush 3
      // 157: swap
      // 158: aastore
      // 159: dup_x2
      // 15a: dup_x2
      // 15b: pop
      // 15c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 15f: bipush 2
      // 160: swap
      // 161: aastore
      // 162: dup_x2
      // 163: dup_x2
      // 164: pop
      // 165: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 168: bipush 1
      // 169: swap
      // 16a: aastore
      // 16b: dup_x1
      // 16c: swap
      // 16d: bipush 0
      // 16e: swap
      // 16f: aastore
      // 170: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15049 ]
      // 173: lload 2
      // 174: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: iload 27
      // 17b: lload 2
      // 17c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15050 ]
      // 17f: lcmp
      // 180: ifgt 198
      // 183: ifeq 2e0
      // 186: aload 0
      // 187: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15051 ]
      // 18a: lload 2
      // 18b: lcmp
      // 18c: ifle 26a
      // 18f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15052 ]
      // 192: lload 2
      // 193: invokedynamic û (Ljava/lang/Object;JJ)Z bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 198: ifeq 269
      // 19b: goto 1a2
      // 19e: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1a1: athrow
      // 1a2: aload 12
      // 1a4: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1734 ]
      // 1a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15053 ]
      // 1aa: lload 2
      // 1ab: lxor
      // 1ac: invokedynamic d (IJ)I bsm=dev/krypton/3_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b1: lload 23
      // 1b3: bipush 2
      // 1b4: anewarray 4
      // 1b7: dup_x2
      // 1b8: dup_x2
      // 1b9: pop
      // 1ba: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1bd: bipush 1
      // 1be: swap
      // 1bf: aastore
      // 1c0: dup_x1
      // 1c1: swap
      // 1c2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1c5: bipush 0
      // 1c6: swap
      // 1c7: aastore
      // 1c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15054 ]
      // 1cb: lload 2
      // 1cc: invokedynamic F (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d1: dload 4
      // 1d3: dload 6
      // 1d5: dload 4
      // 1d7: dload 8
      // 1d9: dadd
      // 1da: dload 6
      // 1dc: dload 10
      // 1de: dadd
      // 1df: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1554 ]
      // 1e2: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1555 ]
      // 1e5: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1556 ]
      // 1e8: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1557 ]
      // 1eb: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1558 ]
      // 1ee: lload 19
      // 1f0: bipush 11
      // 1f2: anewarray 4
      // 1f5: dup_x2
      // 1f6: dup_x2
      // 1f7: pop
      // 1f8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1fb: bipush 10
      // 1fd: swap
      // 1fe: aastore
      // 1ff: dup_x2
      // 200: dup_x2
      // 201: pop
      // 202: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 205: bipush 9
      // 207: swap
      // 208: aastore
      // 209: dup_x2
      // 20a: dup_x2
      // 20b: pop
      // 20c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 20f: bipush 8
      // 211: swap
      // 212: aastore
      // 213: dup_x2
      // 214: dup_x2
      // 215: pop
      // 216: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 219: bipush 7
      // 21b: swap
      // 21c: aastore
      // 21d: dup_x2
      // 21e: dup_x2
      // 21f: pop
      // 220: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 223: bipush 6
      // 225: swap
      // 226: aastore
      // 227: dup_x2
      // 228: dup_x2
      // 229: pop
      // 22a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 22d: bipush 5
      // 22e: swap
      // 22f: aastore
      // 230: dup_x2
      // 231: dup_x2
      // 232: pop
      // 233: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 236: bipush 4
      // 237: swap
      // 238: aastore
      // 239: dup_x2
      // 23a: dup_x2
      // 23b: pop
      // 23c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 23f: bipush 3
      // 240: swap
      // 241: aastore
      // 242: dup_x2
      // 243: dup_x2
      // 244: pop
      // 245: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 248: bipush 2
      // 249: swap
      // 24a: aastore
      // 24b: dup_x2
      // 24c: dup_x2
      // 24d: pop
      // 24e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 251: bipush 1
      // 252: swap
      // 253: aastore
      // 254: dup_x1
      // 255: swap
      // 256: bipush 0
      // 257: swap
      // 258: aastore
      // 259: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15055 ]
      // 25c: lload 2
      // 25d: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 262: goto 269
      // 265: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 268: athrow
      // 269: aload 0
      // 26a: aload 12
      // 26c: dload 4
      // 26e: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1559 ]
      // 271: dadd
      // 272: dload 6
      // 274: dload 10
      // 276: aload 12
      // 278: lload 13
      // 27a: bipush 1
      // 27b: anewarray 4
      // 27e: dup_x2
      // 27f: dup_x2
      // 280: pop
      // 281: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 284: bipush 0
      // 285: swap
      // 286: aastore
      // 287: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15056 ]
      // 28a: lload 2
      // 28b: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 290: dsub
      // 291: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1560 ]
      // 294: ddiv
      // 295: dadd
      // 296: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1561 ]
      // 299: dload 8
      // 29b: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1562 ]
      // 29e: dsub
      // 29f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15057 ]
      // 2a2: lload 2
      // 2a3: invokedynamic F (DDJJ)D bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a8: lload 15
      // 2aa: bipush 5
      // 2ab: anewarray 4
      // 2ae: dup_x2
      // 2af: dup_x2
      // 2b0: pop
      // 2b1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2b4: bipush 4
      // 2b5: swap
      // 2b6: aastore
      // 2b7: dup_x2
      // 2b8: dup_x2
      // 2b9: pop
      // 2ba: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2bd: bipush 3
      // 2be: swap
      // 2bf: aastore
      // 2c0: dup_x2
      // 2c1: dup_x2
      // 2c2: pop
      // 2c3: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2c6: bipush 2
      // 2c7: swap
      // 2c8: aastore
      // 2c9: dup_x2
      // 2ca: dup_x2
      // 2cb: pop
      // 2cc: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2cf: bipush 1
      // 2d0: swap
      // 2d1: aastore
      // 2d2: dup_x1
      // 2d3: swap
      // 2d4: bipush 0
      // 2d5: swap
      // 2d6: aastore
      // 2d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15058 ]
      // 2da: lload 2
      // 2db: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e0: return
   }

   public void _0/* $VF was: 50*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast dev/krypton/3h
      // 07: astore 2
      // 08: dup
      // 09: bipush 2
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 5
      // 13: dup
      // 14: bipush 3
      // 15: aaload
      // 16: checkcast java/lang/Double
      // 19: invokevirtual java/lang/Double.doubleValue ()D
      // 1c: dstore 7
      // 1e: dup
      // 1f: bipush 1
      // 20: aaload
      // 21: checkcast java/lang/Double
      // 24: invokevirtual java/lang/Double.doubleValue ()D
      // 27: dstore 3
      // 28: pop
      // 29: getstatic dev/krypton/3_.a J
      // 2c: lload 5
      // 2e: lxor
      // 2f: lstore 5
      // 31: lload 5
      // 33: dup2
      // 34: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15059 ]
      // 37: lxor
      // 38: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15060 ]
      // 3b: land
      // 3c: lstore 9
      // 3e: pop2
      // 3f: invokestatic dev/krypton/1Z.5 ()I
      // 42: istore 18
      // 44: aload 0
      // 45: aload 2
      // 46: dload 3
      // 47: dload 7
      // 49: aload 0
      // 4a: iload 18
      // 4c: ifeq 6f
      // 4f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15061 ]
      // 52: lload 5
      // 54: invokedynamic û (Ljava/lang/Object;JJ)D bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1563 ]
      // 5c: dcmpl
      // 5d: ifle 7c
      // 60: goto 67
      // 63: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 66: athrow
      // 67: aload 0
      // 68: goto 6f
      // 6b: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6e: athrow
      // 6f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15062 ]
      // 72: lload 5
      // 74: invokedynamic û (Ljava/lang/Object;JJ)D bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: goto 7f
      // 7c: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1564 ]
      // 7f: dstore 11
      // 81: dstore 13
      // 83: dstore 15
      // 85: astore 17
      // 87: lload 9
      // 89: aload 17
      // 8b: dload 15
      // 8d: dload 13
      // 8f: dload 11
      // 91: bipush 5
      // 92: anewarray 4
      // 95: dup_x2
      // 96: dup_x2
      // 97: pop
      // 98: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 9b: bipush 4
      // 9c: swap
      // 9d: aastore
      // 9e: dup_x2
      // 9f: dup_x2
      // a0: pop
      // a1: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // a4: bipush 3
      // a5: swap
      // a6: aastore
      // a7: dup_x2
      // a8: dup_x2
      // a9: pop
      // aa: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // ad: bipush 2
      // ae: swap
      // af: aastore
      // b0: dup_x1
      // b1: swap
      // b2: bipush 1
      // b3: swap
      // b4: aastore
      // b5: dup_x2
      // b6: dup_x2
      // b7: pop
      // b8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // bb: bipush 0
      // bc: swap
      // bd: aastore
      // be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15063 ]
      // c1: lload 5
      // c3: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c8: return
   }

   public void _/* $VF was: 1*/(Object[] var1) {
      double var7 = (Double)var1[3];
      double var9 = (Double)var1[4];
      double var5 = (Double)var1[2];
      long var2 = (Long)var1[0];
      3h var4 = (3h)var1[1];
      var2 = a ^ var2;
      long var11 = (var2 ^ (long)Constants.cl<"c",15064>()) & (long)Constants.cl<"c",15065>();
      long var13 = (var2 ^ (long)Constants.cl<"c",15066>()) & (long)Constants.cl<"c",15067>();
      c<"Ï">(this, var5 - (double)Constants.cd<"c",1565>(), (long)Constants.cl<"c",15068>(), var2);
      c<"Ï">(this, var7, (long)Constants.cl<"c",15069>(), var2);
      c<"Ï">(this, var9 + (double)Constants.cd<"c",1566>(), (long)Constants.cl<"c",15070>(), var2);
      c<"Ï">(this, c<"ý">(var4, new Object[]{var11}, (long)Constants.cl<"c",15071>(), var2), (long)Constants.cl<"c",15072>(), var2);
      Object[] var10007 = new Object[]{null, null, null, null, var13};
      var10007[3] = var9;
      var10007[2] = var7;
      var10007[1] = var5;
      var10007[0] = var4;
      c<"ý">(this, var10007, (long)Constants.cl<"c",15073>(), var2);
   }

   private void _/* $VF was: 4*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast java/lang/Double
      // 007: invokevirtual java/lang/Double.doubleValue ()D
      // 00a: dstore 5
      // 00c: dup
      // 00d: bipush 1
      // 00e: aaload
      // 00f: checkcast java/lang/Double
      // 012: invokevirtual java/lang/Double.doubleValue ()D
      // 015: dstore 3
      // 016: dup
      // 017: bipush 0
      // 018: aaload
      // 019: checkcast dev/krypton/3h
      // 01c: astore 2
      // 01d: dup
      // 01e: bipush 3
      // 01f: aaload
      // 020: checkcast java/lang/Double
      // 023: invokevirtual java/lang/Double.doubleValue ()D
      // 026: dstore 7
      // 028: dup
      // 029: bipush 4
      // 02a: aaload
      // 02b: checkcast java/lang/Long
      // 02e: invokevirtual java/lang/Long.longValue ()J
      // 031: lstore 9
      // 033: pop
      // 034: getstatic dev/krypton/3_.a J
      // 037: lload 9
      // 039: lxor
      // 03a: lstore 9
      // 03c: lload 9
      // 03e: dup2
      // 03f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15074 ]
      // 042: lxor
      // 043: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15075 ]
      // 046: land
      // 047: lstore 11
      // 049: dup2
      // 04a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15076 ]
      // 04d: lxor
      // 04e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15077 ]
      // 051: land
      // 052: lstore 13
      // 054: dup2
      // 055: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15078 ]
      // 058: lxor
      // 059: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15079 ]
      // 05c: land
      // 05d: lstore 15
      // 05f: dup2
      // 060: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15080 ]
      // 063: lxor
      // 064: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15081 ]
      // 067: land
      // 068: lstore 17
      // 06a: dup2
      // 06b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15082 ]
      // 06e: lxor
      // 06f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15083 ]
      // 072: land
      // 073: lstore 19
      // 075: dup2
      // 076: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15084 ]
      // 079: lxor
      // 07a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15085 ]
      // 07d: land
      // 07e: lstore 21
      // 080: dup2
      // 081: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15086 ]
      // 084: lxor
      // 085: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15087 ]
      // 088: land
      // 089: lstore 23
      // 08b: dup2
      // 08c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15088 ]
      // 08f: lxor
      // 090: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15089 ]
      // 093: land
      // 094: lstore 25
      // 096: dup2
      // 097: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15090 ]
      // 09a: lxor
      // 09b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15091 ]
      // 09e: land
      // 09f: lstore 27
      // 0a1: pop2
      // 0a2: invokestatic dev/krypton/1Z.5 ()I
      // 0a5: istore 29
      // 0a7: dload 7
      // 0a9: iload 29
      // 0ab: ifeq 124
      // 0ae: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1567 ]
      // 0b1: dcmpg
      // 0b2: ifgt 0c1
      // 0b5: goto 0bc
      // 0b8: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0bb: athrow
      // 0bc: return
      // 0bd: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c0: athrow
      // 0c1: aload 2
      // 0c2: aload 0
      // 0c3: aload 0
      // 0c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15092 ]
      // 0c7: lload 9
      // 0c9: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: bipush 0
      // 0cf: aload 0
      // 0d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15093 ]
      // 0d3: lload 9
      // 0d5: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15094 ]
      // 0dd: lload 9
      // 0df: invokedynamic ý (Ljava/lang/Object;IIJJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: lload 11
      // 0e6: dup2_x1
      // 0e7: pop2
      // 0e8: bipush 2
      // 0e9: anewarray 4
      // 0ec: dup_x1
      // 0ed: swap
      // 0ee: bipush 1
      // 0ef: swap
      // 0f0: aastore
      // 0f1: dup_x2
      // 0f2: dup_x2
      // 0f3: pop
      // 0f4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f7: bipush 0
      // 0f8: swap
      // 0f9: aastore
      // 0fa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15095 ]
      // 0fd: lload 9
      // 0ff: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: lload 17
      // 106: dup2_x1
      // 107: pop2
      // 108: bipush 2
      // 109: anewarray 4
      // 10c: dup_x1
      // 10d: swap
      // 10e: bipush 1
      // 10f: swap
      // 110: aastore
      // 111: dup_x2
      // 112: dup_x2
      // 113: pop
      // 114: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 117: bipush 0
      // 118: swap
      // 119: aastore
      // 11a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15096 ]
      // 11d: lload 9
      // 11f: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: dstore 30
      // 126: dload 30
      // 128: aload 0
      // 129: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15097 ]
      // 12c: lload 9
      // 12e: invokedynamic û (Ljava/lang/Object;JJ)D bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: lload 9
      // 135: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15098 ]
      // 138: lcmp
      // 139: ifge 194
      // 13c: dsub
      // 13d: dload 7
      // 13f: iload 29
      // 141: ifeq 194
      // 144: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1568 ]
      // 147: dsub
      // 148: dcmpl
      // 149: ifle 16e
      // 14c: goto 153
      // 14f: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 152: athrow
      // 153: aload 0
      // 154: dload 30
      // 156: dload 7
      // 158: dsub
      // 159: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1569 ]
      // 15c: dadd
      // 15d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15099 ]
      // 160: lload 9
      // 162: invokedynamic Ï (Ljava/lang/Object;DJJ)V bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167: goto 16e
      // 16a: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 16d: athrow
      // 16e: dload 30
      // 170: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15100 ]
      // 173: lload 9
      // 175: lcmp
      // 176: ifle 18a
      // 179: iload 29
      // 17b: ifeq 1f9
      // 17e: aload 0
      // 17f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15101 ]
      // 182: lload 9
      // 184: invokedynamic û (Ljava/lang/Object;JJ)D bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 189: dsub
      // 18a: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1570 ]
      // 18d: goto 194
      // 190: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 193: athrow
      // 194: dcmpg
      // 195: ifge 1ac
      // 198: aload 0
      // 199: dload 30
      // 19b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15102 ]
      // 19e: lload 9
      // 1a0: invokedynamic Ï (Ljava/lang/Object;DJJ)V bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a5: goto 1ac
      // 1a8: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1ab: athrow
      // 1ac: aload 2
      // 1ad: aload 0
      // 1ae: aload 0
      // 1af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15103 ]
      // 1b2: lload 9
      // 1b4: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b9: lload 11
      // 1bb: dup2_x1
      // 1bc: pop2
      // 1bd: bipush 2
      // 1be: anewarray 4
      // 1c1: dup_x1
      // 1c2: swap
      // 1c3: bipush 1
      // 1c4: swap
      // 1c5: aastore
      // 1c6: dup_x2
      // 1c7: dup_x2
      // 1c8: pop
      // 1c9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1cc: bipush 0
      // 1cd: swap
      // 1ce: aastore
      // 1cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15104 ]
      // 1d2: lload 9
      // 1d4: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d9: lload 17
      // 1db: dup2_x1
      // 1dc: pop2
      // 1dd: bipush 2
      // 1de: anewarray 4
      // 1e1: dup_x1
      // 1e2: swap
      // 1e3: bipush 1
      // 1e4: swap
      // 1e5: aastore
      // 1e6: dup_x2
      // 1e7: dup_x2
      // 1e8: pop
      // 1e9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1ec: bipush 0
      // 1ed: swap
      // 1ee: aastore
      // 1ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15105 ]
      // 1f2: lload 9
      // 1f4: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f9: dstore 32
      // 1fb: aload 0
      // 1fc: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1571 ]
      // 1ff: aload 0
      // 200: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15106 ]
      // 203: lload 9
      // 205: invokedynamic û (Ljava/lang/Object;JJ)D bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20a: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1572 ]
      // 20d: dload 32
      // 20f: dload 7
      // 211: dsub
      // 212: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1573 ]
      // 215: dadd
      // 216: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15107 ]
      // 219: lload 9
      // 21b: invokedynamic F (DDJJ)D bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 220: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15108 ]
      // 223: lload 9
      // 225: invokedynamic F (DDJJ)D bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15109 ]
      // 22d: lload 9
      // 22f: invokedynamic F (DDJJ)D bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 234: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15110 ]
      // 237: lload 9
      // 239: invokedynamic Ï (Ljava/lang/Object;DJJ)V bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23e: aload 0
      // 23f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15111 ]
      // 242: lload 9
      // 244: invokedynamic û (Ljava/lang/Object;JJ)D bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 249: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1574 ]
      // 24c: dcmpl
      // 24d: iload 29
      // 24f: ifeq 2f5
      // 252: ifgt 2f4
      // 255: goto 25c
      // 258: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 25b: athrow
      // 25c: dload 32
      // 25e: dload 7
      // 260: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1575 ]
      // 263: dsub
      // 264: dcmpl
      // 265: iload 29
      // 267: ifeq 2f5
      // 26a: goto 271
      // 26d: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 270: athrow
      // 271: ifgt 2f4
      // 274: goto 27b
      // 277: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 27a: athrow
      // 27b: aload 0
      // 27c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15112 ]
      // 27f: lload 9
      // 281: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 286: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15113 ]
      // 289: lload 9
      // 28b: invokedynamic ý (Ljava/lang/Object;JJ)Z bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 290: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15114 ]
      // 293: lload 9
      // 295: lcmp
      // 296: iflt 2e5
      // 299: iload 29
      // 29b: ifeq 2e5
      // 29e: goto 2a5
      // 2a1: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2a4: athrow
      // 2a5: ifeq 2f8
      // 2a8: goto 2af
      // 2ab: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2ae: athrow
      // 2af: aload 2
      // 2b0: aload 0
      // 2b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15115 ]
      // 2b4: lload 9
      // 2b6: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bb: lload 17
      // 2bd: dup2_x1
      // 2be: pop2
      // 2bf: bipush 2
      // 2c0: anewarray 4
      // 2c3: dup_x1
      // 2c4: swap
      // 2c5: bipush 1
      // 2c6: swap
      // 2c7: aastore
      // 2c8: dup_x2
      // 2c9: dup_x2
      // 2ca: pop
      // 2cb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2ce: bipush 0
      // 2cf: swap
      // 2d0: aastore
      // 2d1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15116 ]
      // 2d4: lload 9
      // 2d6: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2db: dload 7
      // 2dd: dcmpl
      // 2de: goto 2e5
      // 2e1: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2e4: athrow
      // 2e5: iload 29
      // 2e7: ifeq 2f5
      // 2ea: ifle 2f8
      // 2ed: goto 2f4
      // 2f0: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2f3: athrow
      // 2f4: bipush 1
      // 2f5: goto 2f9
      // 2f8: bipush 0
      // 2f9: istore 34
      // 2fb: iload 34
      // 2fd: iload 29
      // 2ff: ifeq 3a9
      // 302: ifeq 37a
      // 305: goto 30c
      // 308: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 30b: athrow
      // 30c: aload 2
      // 30d: dload 3
      // 30e: dload 5
      // 310: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1576 ]
      // 313: dsub
      // 314: dload 7
      // 316: aload 2
      // 317: lload 13
      // 319: bipush 1
      // 31a: anewarray 4
      // 31d: dup_x2
      // 31e: dup_x2
      // 31f: pop
      // 320: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 323: bipush 0
      // 324: swap
      // 325: aastore
      // 326: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15117 ]
      // 329: lload 9
      // 32b: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 330: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1577 ]
      // 333: dadd
      // 334: lload 21
      // 336: dup2_x2
      // 337: pop2
      // 338: bipush 5
      // 339: anewarray 4
      // 33c: dup_x2
      // 33d: dup_x2
      // 33e: pop
      // 33f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 342: bipush 4
      // 343: swap
      // 344: aastore
      // 345: dup_x2
      // 346: dup_x2
      // 347: pop
      // 348: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 34b: bipush 3
      // 34c: swap
      // 34d: aastore
      // 34e: dup_x2
      // 34f: dup_x2
      // 350: pop
      // 351: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 354: bipush 2
      // 355: swap
      // 356: aastore
      // 357: dup_x2
      // 358: dup_x2
      // 359: pop
      // 35a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 35d: bipush 1
      // 35e: swap
      // 35f: aastore
      // 360: dup_x2
      // 361: dup_x2
      // 362: pop
      // 363: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 366: bipush 0
      // 367: swap
      // 368: aastore
      // 369: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15118 ]
      // 36c: lload 9
      // 36e: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 373: goto 37a
      // 376: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 379: athrow
      // 37a: aload 0
      // 37b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15119 ]
      // 37e: lload 9
      // 380: lcmp
      // 381: iflt 563
      // 384: iload 29
      // 386: ifeq 563
      // 389: lload 25
      // 38b: bipush 1
      // 38c: anewarray 4
      // 38f: dup_x2
      // 390: dup_x2
      // 391: pop
      // 392: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 395: bipush 0
      // 396: swap
      // 397: aastore
      // 398: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15120 ]
      // 39b: lload 9
      // 39d: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a2: goto 3a9
      // 3a5: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3a8: athrow
      // 3a9: ifeq 562
      // 3ac: aload 0
      // 3ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15121 ]
      // 3b0: lload 9
      // 3b2: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b7: aload 0
      // 3b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15122 ]
      // 3bb: lload 9
      // 3bd: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15123 ]
      // 3c5: lload 9
      // 3c7: invokedynamic F (IIJJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3cc: istore 35
      // 3ce: aload 0
      // 3cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15124 ]
      // 3d2: lload 9
      // 3d4: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d9: aload 0
      // 3da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15125 ]
      // 3dd: lload 9
      // 3df: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15126 ]
      // 3e7: lload 9
      // 3e9: invokedynamic F (IIJJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ee: istore 36
      // 3f0: aload 2
      // 3f1: aload 0
      // 3f2: aload 0
      // 3f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15127 ]
      // 3f6: lload 9
      // 3f8: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fd: bipush 0
      // 3fe: iload 35
      // 400: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15128 ]
      // 403: lload 9
      // 405: invokedynamic ý (Ljava/lang/Object;IIJJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40a: lload 11
      // 40c: dup2_x1
      // 40d: pop2
      // 40e: bipush 2
      // 40f: anewarray 4
      // 412: dup_x1
      // 413: swap
      // 414: bipush 1
      // 415: swap
      // 416: aastore
      // 417: dup_x2
      // 418: dup_x2
      // 419: pop
      // 41a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 41d: bipush 0
      // 41e: swap
      // 41f: aastore
      // 420: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15129 ]
      // 423: lload 9
      // 425: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42a: lload 17
      // 42c: dup2_x1
      // 42d: pop2
      // 42e: bipush 2
      // 42f: anewarray 4
      // 432: dup_x1
      // 433: swap
      // 434: bipush 1
      // 435: swap
      // 436: aastore
      // 437: dup_x2
      // 438: dup_x2
      // 439: pop
      // 43a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 43d: bipush 0
      // 43e: swap
      // 43f: aastore
      // 440: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15130 ]
      // 443: lload 9
      // 445: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44a: dstore 37
      // 44c: aload 2
      // 44d: aload 0
      // 44e: aload 0
      // 44f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15131 ]
      // 452: lload 9
      // 454: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 459: bipush 0
      // 45a: iload 36
      // 45c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15132 ]
      // 45f: lload 9
      // 461: invokedynamic ý (Ljava/lang/Object;IIJJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 466: lload 11
      // 468: dup2_x1
      // 469: pop2
      // 46a: bipush 2
      // 46b: anewarray 4
      // 46e: dup_x1
      // 46f: swap
      // 470: bipush 1
      // 471: swap
      // 472: aastore
      // 473: dup_x2
      // 474: dup_x2
      // 475: pop
      // 476: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 479: bipush 0
      // 47a: swap
      // 47b: aastore
      // 47c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15133 ]
      // 47f: lload 9
      // 481: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 486: lload 17
      // 488: dup2_x1
      // 489: pop2
      // 48a: bipush 2
      // 48b: anewarray 4
      // 48e: dup_x1
      // 48f: swap
      // 490: bipush 1
      // 491: swap
      // 492: aastore
      // 493: dup_x2
      // 494: dup_x2
      // 495: pop
      // 496: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 499: bipush 0
      // 49a: swap
      // 49b: aastore
      // 49c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15134 ]
      // 49f: lload 9
      // 4a1: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a6: dstore 39
      // 4a8: aload 2
      // 4a9: dload 3
      // 4aa: dload 37
      // 4ac: dadd
      // 4ad: aload 0
      // 4ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15135 ]
      // 4b1: lload 9
      // 4b3: invokedynamic û (Ljava/lang/Object;JJ)D bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b8: dsub
      // 4b9: dload 5
      // 4bb: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1578 ]
      // 4be: dsub
      // 4bf: dload 3
      // 4c0: dload 39
      // 4c2: dadd
      // 4c3: aload 0
      // 4c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15136 ]
      // 4c7: lload 9
      // 4c9: invokedynamic û (Ljava/lang/Object;JJ)D bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ce: dsub
      // 4cf: dload 5
      // 4d1: aload 2
      // 4d2: lload 13
      // 4d4: bipush 1
      // 4d5: anewarray 4
      // 4d8: dup_x2
      // 4d9: dup_x2
      // 4da: pop
      // 4db: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4de: bipush 0
      // 4df: swap
      // 4e0: aastore
      // 4e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15137 ]
      // 4e4: lload 9
      // 4e6: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4eb: dadd
      // 4ec: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1579 ]
      // 4ef: dadd
      // 4f0: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1735 ]
      // 4f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15138 ]
      // 4f6: lload 9
      // 4f8: lxor
      // 4f9: invokedynamic d (IJ)I bsm=dev/krypton/3_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4fe: lload 23
      // 500: bipush 2
      // 501: anewarray 4
      // 504: dup_x2
      // 505: dup_x2
      // 506: pop
      // 507: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 50a: bipush 1
      // 50b: swap
      // 50c: aastore
      // 50d: dup_x1
      // 50e: swap
      // 50f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 512: bipush 0
      // 513: swap
      // 514: aastore
      // 515: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15139 ]
      // 518: lload 9
      // 51a: invokedynamic F (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51f: lload 19
      // 521: bipush 6
      // 523: anewarray 4
      // 526: dup_x2
      // 527: dup_x2
      // 528: pop
      // 529: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 52c: bipush 5
      // 52d: swap
      // 52e: aastore
      // 52f: dup_x1
      // 530: swap
      // 531: bipush 4
      // 532: swap
      // 533: aastore
      // 534: dup_x2
      // 535: dup_x2
      // 536: pop
      // 537: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 53a: bipush 3
      // 53b: swap
      // 53c: aastore
      // 53d: dup_x2
      // 53e: dup_x2
      // 53f: pop
      // 540: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 543: bipush 2
      // 544: swap
      // 545: aastore
      // 546: dup_x2
      // 547: dup_x2
      // 548: pop
      // 549: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 54c: bipush 1
      // 54d: swap
      // 54e: aastore
      // 54f: dup_x2
      // 550: dup_x2
      // 551: pop
      // 552: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 555: bipush 0
      // 556: swap
      // 557: aastore
      // 558: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15140 ]
      // 55b: lload 9
      // 55d: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 562: aload 0
      // 563: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15141 ]
      // 566: lload 9
      // 568: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15142 ]
      // 570: lload 9
      // 572: invokedynamic ý (Ljava/lang/Object;JJ)Z bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 577: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15143 ]
      // 57a: lload 9
      // 57c: lcmp
      // 57d: iflt 5dd
      // 580: ifeq 5e7
      // 583: aload 2
      // 584: aload 0
      // 585: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15144 ]
      // 588: lload 9
      // 58a: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58f: dload 3
      // 590: dload 5
      // 592: lload 15
      // 594: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15145 ]
      // 597: lload 9
      // 599: invokedynamic ß (JJ)Ldev/krypton/2l; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59e: bipush 5
      // 59f: anewarray 4
      // 5a2: dup_x1
      // 5a3: swap
      // 5a4: bipush 4
      // 5a5: swap
      // 5a6: aastore
      // 5a7: dup_x2
      // 5a8: dup_x2
      // 5a9: pop
      // 5aa: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5ad: bipush 3
      // 5ae: swap
      // 5af: aastore
      // 5b0: dup_x2
      // 5b1: dup_x2
      // 5b2: pop
      // 5b3: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5b6: bipush 2
      // 5b7: swap
      // 5b8: aastore
      // 5b9: dup_x2
      // 5ba: dup_x2
      // 5bb: pop
      // 5bc: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5bf: bipush 1
      // 5c0: swap
      // 5c1: aastore
      // 5c2: dup_x1
      // 5c3: swap
      // 5c4: bipush 0
      // 5c5: swap
      // 5c6: aastore
      // 5c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15146 ]
      // 5ca: lload 9
      // 5cc: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d1: pop2
      // 5d2: lload 9
      // 5d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15147 ]
      // 5d7: lcmp
      // 5d8: ifgt 66a
      // 5db: iload 29
      // 5dd: ifne 66a
      // 5e0: goto 5e7
      // 5e3: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5e6: athrow
      // 5e7: aload 2
      // 5e8: aload 0
      // 5e9: aload 0
      // 5ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15148 ]
      // 5ed: lload 9
      // 5ef: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f4: lload 11
      // 5f6: dup2_x1
      // 5f7: pop2
      // 5f8: bipush 2
      // 5f9: anewarray 4
      // 5fc: dup_x1
      // 5fd: swap
      // 5fe: bipush 1
      // 5ff: swap
      // 600: aastore
      // 601: dup_x2
      // 602: dup_x2
      // 603: pop
      // 604: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 607: bipush 0
      // 608: swap
      // 609: aastore
      // 60a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15149 ]
      // 60d: lload 9
      // 60f: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 614: dload 3
      // 615: aload 0
      // 616: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15150 ]
      // 619: lload 9
      // 61b: invokedynamic û (Ljava/lang/Object;JJ)D bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 620: dsub
      // 621: dload 5
      // 623: lload 15
      // 625: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15151 ]
      // 628: lload 9
      // 62a: invokedynamic ß (JJ)Ldev/krypton/2l; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62f: bipush 5
      // 630: anewarray 4
      // 633: dup_x1
      // 634: swap
      // 635: bipush 4
      // 636: swap
      // 637: aastore
      // 638: dup_x2
      // 639: dup_x2
      // 63a: pop
      // 63b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 63e: bipush 3
      // 63f: swap
      // 640: aastore
      // 641: dup_x2
      // 642: dup_x2
      // 643: pop
      // 644: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 647: bipush 2
      // 648: swap
      // 649: aastore
      // 64a: dup_x2
      // 64b: dup_x2
      // 64c: pop
      // 64d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 650: bipush 1
      // 651: swap
      // 652: aastore
      // 653: dup_x1
      // 654: swap
      // 655: bipush 0
      // 656: swap
      // 657: aastore
      // 658: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15152 ]
      // 65b: lload 9
      // 65d: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 662: pop2
      // 663: goto 66a
      // 666: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 669: athrow
      // 66a: aload 0
      // 66b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15153 ]
      // 66e: lload 9
      // 670: invokedynamic û (Ljava/lang/Object;JJ)Z bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 675: iload 29
      // 677: ifeq 773
      // 67a: ifeq 771
      // 67d: goto 684
      // 680: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 683: athrow
      // 684: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15154 ]
      // 687: lload 9
      // 689: invokedynamic F (JJ)J bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68e: aload 0
      // 68f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15155 ]
      // 692: lload 9
      // 694: invokedynamic û (Ljava/lang/Object;JJ)J bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 699: lsub
      // 69a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1736 ]
      // 69d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15156 ]
      // 6a0: lload 9
      // 6a2: lxor
      // 6a3: invokedynamic o (IJ)J bsm=dev/krypton/3_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a8: ldiv
      // 6a9: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1737 ]
      // 6ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15157 ]
      // 6af: lload 9
      // 6b1: lxor
      // 6b2: invokedynamic o (IJ)J bsm=dev/krypton/3_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b7: lrem
      // 6b8: lconst_0
      // 6b9: lcmp
      // 6ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15158 ]
      // 6bd: lload 9
      // 6bf: lcmp
      // 6c0: iflt 773
      // 6c3: iload 29
      // 6c5: ifeq 773
      // 6c8: goto 6cf
      // 6cb: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6ce: athrow
      // 6cf: ifne 771
      // 6d2: goto 6d9
      // 6d5: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6d8: athrow
      // 6d9: aload 2
      // 6da: dload 3
      // 6db: dload 30
      // 6dd: dadd
      // 6de: aload 0
      // 6df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15159 ]
      // 6e2: lload 9
      // 6e4: invokedynamic û (Ljava/lang/Object;JJ)D bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e9: dsub
      // 6ea: dload 5
      // 6ec: dload 3
      // 6ed: dload 30
      // 6ef: dadd
      // 6f0: aload 0
      // 6f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15160 ]
      // 6f4: lload 9
      // 6f6: invokedynamic û (Ljava/lang/Object;JJ)D bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6fb: dsub
      // 6fc: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1580 ]
      // 6ff: dadd
      // 700: dload 5
      // 702: aload 2
      // 703: lload 13
      // 705: bipush 1
      // 706: anewarray 4
      // 709: dup_x2
      // 70a: dup_x2
      // 70b: pop
      // 70c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 70f: bipush 0
      // 710: swap
      // 711: aastore
      // 712: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15161 ]
      // 715: lload 9
      // 717: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71c: dadd
      // 71d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15162 ]
      // 720: lload 9
      // 722: invokedynamic ß (JJ)Ldev/krypton/2l; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 727: lload 19
      // 729: bipush 6
      // 72b: anewarray 4
      // 72e: dup_x2
      // 72f: dup_x2
      // 730: pop
      // 731: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 734: bipush 5
      // 735: swap
      // 736: aastore
      // 737: dup_x1
      // 738: swap
      // 739: bipush 4
      // 73a: swap
      // 73b: aastore
      // 73c: dup_x2
      // 73d: dup_x2
      // 73e: pop
      // 73f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 742: bipush 3
      // 743: swap
      // 744: aastore
      // 745: dup_x2
      // 746: dup_x2
      // 747: pop
      // 748: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 74b: bipush 2
      // 74c: swap
      // 74d: aastore
      // 74e: dup_x2
      // 74f: dup_x2
      // 750: pop
      // 751: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 754: bipush 1
      // 755: swap
      // 756: aastore
      // 757: dup_x2
      // 758: dup_x2
      // 759: pop
      // 75a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 75d: bipush 0
      // 75e: swap
      // 75f: aastore
      // 760: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15163 ]
      // 763: lload 9
      // 765: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76a: goto 771
      // 76d: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 770: athrow
      // 771: iload 34
      // 773: ifeq 7cb
      // 776: aload 2
      // 777: lload 27
      // 779: bipush 1
      // 77a: anewarray 4
      // 77d: dup_x2
      // 77e: dup_x2
      // 77f: pop
      // 780: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 783: bipush 0
      // 784: swap
      // 785: aastore
      // 786: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15164 ]
      // 789: lload 9
      // 78b: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 790: goto 7cb
      // 793: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 796: athrow
      // 797: astore 41
      // 799: lload 9
      // 79b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15165 ]
      // 79e: lcmp
      // 79f: ifgt 7c1
      // 7a2: iload 34
      // 7a4: ifeq 7c8
      // 7a7: aload 2
      // 7a8: lload 27
      // 7aa: bipush 1
      // 7ab: anewarray 4
      // 7ae: dup_x2
      // 7af: dup_x2
      // 7b0: pop
      // 7b1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7b4: bipush 0
      // 7b5: swap
      // 7b6: aastore
      // 7b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15166 ]
      // 7ba: lload 9
      // 7bc: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c1: goto 7c8
      // 7c4: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7c7: athrow
      // 7c8: aload 41
      // 7ca: athrow
      // 7cb: return
   }

   public boolean _/* $VF was: 7*/(Object[] var1) {
      double var4 = (Double)var1[1];
      long var6 = (Long)var1[2];
      double var2 = (Double)var1[0];
      var6 = a ^ var6;
      long var8 = (var6 ^ (long)Constants.cl<"c",15167>()) & (long)Constants.cl<"c",15168>();
      long var10 = (var6 ^ (long)Constants.cl<"c",15169>()) & (long)Constants.cl<"c",15170>();
      Object[] var10006 = new Object[]{null, null, c<"F">(new Object[]{var8}, (long)Constants.cl<"c",15171>(), var6), var10};
      var10006[1] = var4;
      var10006[0] = var2;
      return c<"ý">(this, var10006, (long)Constants.cl<"c",15172>(), var6);
   }

   public boolean _/* $VF was: 2*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/lang/Double
      // 007: invokevirtual java/lang/Double.doubleValue ()D
      // 00a: dstore 6
      // 00c: dup
      // 00d: bipush 2
      // 00e: aaload
      // 00f: checkcast dev/krypton/0M
      // 012: astore 8
      // 014: dup
      // 015: bipush 0
      // 016: aaload
      // 017: checkcast java/lang/Double
      // 01a: invokevirtual java/lang/Double.doubleValue ()D
      // 01d: dstore 4
      // 01f: dup
      // 020: bipush 3
      // 021: aaload
      // 022: checkcast java/lang/Long
      // 025: invokevirtual java/lang/Long.longValue ()J
      // 028: lstore 2
      // 029: pop
      // 02a: getstatic dev/krypton/3_.a J
      // 02d: lload 2
      // 02e: lxor
      // 02f: lstore 2
      // 030: lload 2
      // 031: dup2
      // 032: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15173 ]
      // 035: lxor
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15174 ]
      // 039: land
      // 03a: lstore 9
      // 03c: dup2
      // 03d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15175 ]
      // 040: lxor
      // 041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15176 ]
      // 044: land
      // 045: lstore 11
      // 047: dup2
      // 048: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15177 ]
      // 04b: lxor
      // 04c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15178 ]
      // 04f: land
      // 050: lstore 13
      // 052: pop2
      // 053: invokestatic dev/krypton/1Z.0 ()I
      // 056: istore 15
      // 058: dload 4
      // 05a: iload 15
      // 05c: ifne 07d
      // 05f: aload 0
      // 060: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15179 ]
      // 063: lload 2
      // 064: invokedynamic û (Ljava/lang/Object;JJ)D bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: dcmpl
      // 06a: iflt 0ff
      // 06d: goto 074
      // 070: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 073: athrow
      // 074: dload 4
      // 076: goto 07d
      // 079: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 07c: athrow
      // 07d: aload 0
      // 07e: lload 2
      // 07f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15180 ]
      // 082: lcmp
      // 083: ifge 0b4
      // 086: iload 15
      // 088: ifne 0b4
      // 08b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15181 ]
      // 08e: lload 2
      // 08f: invokedynamic û (Ljava/lang/Object;JJ)D bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: aload 0
      // 095: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15182 ]
      // 098: lload 2
      // 099: invokedynamic û (Ljava/lang/Object;JJ)D bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: dadd
      // 09f: dcmpg
      // 0a0: ifge 0ff
      // 0a3: goto 0aa
      // 0a6: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a9: athrow
      // 0aa: dload 6
      // 0ac: aload 0
      // 0ad: goto 0b4
      // 0b0: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b3: athrow
      // 0b4: iload 15
      // 0b6: ifne 0d7
      // 0b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15183 ]
      // 0bc: lload 2
      // 0bd: invokedynamic û (Ljava/lang/Object;JJ)D bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: dcmpl
      // 0c3: iflt 0ff
      // 0c6: goto 0cd
      // 0c9: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0cc: athrow
      // 0cd: dload 6
      // 0cf: aload 0
      // 0d0: goto 0d7
      // 0d3: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d6: athrow
      // 0d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15184 ]
      // 0da: lload 2
      // 0db: invokedynamic û (Ljava/lang/Object;JJ)D bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: aload 0
      // 0e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15185 ]
      // 0e4: lload 2
      // 0e5: invokedynamic û (Ljava/lang/Object;JJ)D bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: dadd
      // 0eb: dcmpg
      // 0ec: iload 15
      // 0ee: ifne 0fc
      // 0f1: ifge 0ff
      // 0f4: goto 0fb
      // 0f7: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0fa: athrow
      // 0fb: bipush 1
      // 0fc: goto 100
      // 0ff: bipush 0
      // 100: istore 16
      // 102: aload 0
      // 103: iload 16
      // 105: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15186 ]
      // 108: lload 2
      // 109: invokedynamic Ï (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: iload 16
      // 110: iload 15
      // 112: ifne 120
      // 115: ifne 121
      // 118: goto 11f
      // 11b: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 11e: athrow
      // 11f: bipush 0
      // 120: ireturn
      // 121: dload 4
      // 123: aload 0
      // 124: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15187 ]
      // 127: lload 2
      // 128: invokedynamic û (Ljava/lang/Object;JJ)D bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: dsub
      // 12e: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1581 ]
      // 131: dsub
      // 132: aload 0
      // 133: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15188 ]
      // 136: lload 2
      // 137: invokedynamic û (Ljava/lang/Object;JJ)D bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: dadd
      // 13d: dstore 17
      // 13f: aload 0
      // 140: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1738 ]
      // 143: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15189 ]
      // 146: lload 2
      // 147: lxor
      // 148: invokedynamic d (IJ)I bsm=dev/krypton/3_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15190 ]
      // 150: lload 2
      // 151: invokedynamic Ï (Ljava/lang/Object;IJJ)V bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: bipush 0
      // 157: istore 19
      // 159: iload 19
      // 15b: aload 0
      // 15c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15191 ]
      // 15f: lload 2
      // 160: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15192 ]
      // 168: lload 2
      // 169: invokedynamic ý (Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e: if_icmpge 287
      // 171: aload 0
      // 172: iload 15
      // 174: ifne 2a7
      // 177: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15193 ]
      // 17a: lload 2
      // 17b: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 180: iload 19
      // 182: bipush 1
      // 183: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15194 ]
      // 186: lload 2
      // 187: invokedynamic ý (Ljava/lang/Object;IIJJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c: istore 20
      // 18e: iload 15
      // 190: aload 8
      // 192: aload 0
      // 193: aload 0
      // 194: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15195 ]
      // 197: lload 2
      // 198: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19d: bipush 0
      // 19e: iload 19
      // 1a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15196 ]
      // 1a3: lload 2
      // 1a4: invokedynamic ý (Ljava/lang/Object;IIJJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: lload 9
      // 1ab: dup2_x1
      // 1ac: pop2
      // 1ad: bipush 2
      // 1ae: anewarray 4
      // 1b1: dup_x1
      // 1b2: swap
      // 1b3: bipush 1
      // 1b4: swap
      // 1b5: aastore
      // 1b6: dup_x2
      // 1b7: dup_x2
      // 1b8: pop
      // 1b9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1bc: bipush 0
      // 1bd: swap
      // 1be: aastore
      // 1bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15197 ]
      // 1c2: lload 2
      // 1c3: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c8: lload 13
      // 1ca: dup2_x1
      // 1cb: pop2
      // 1cc: bipush 2
      // 1cd: anewarray 4
      // 1d0: dup_x1
      // 1d1: swap
      // 1d2: bipush 1
      // 1d3: swap
      // 1d4: aastore
      // 1d5: dup_x2
      // 1d6: dup_x2
      // 1d7: pop
      // 1d8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1db: bipush 0
      // 1dc: swap
      // 1dd: aastore
      // 1de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15198 ]
      // 1e1: lload 2
      // 1e2: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e7: dstore 21
      // 1e9: aload 8
      // 1eb: aload 0
      // 1ec: aload 0
      // 1ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15199 ]
      // 1f0: lload 2
      // 1f1: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f6: bipush 0
      // 1f7: iload 20
      // 1f9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15200 ]
      // 1fc: lload 2
      // 1fd: invokedynamic ý (Ljava/lang/Object;IIJJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 202: lload 9
      // 204: dup2_x1
      // 205: pop2
      // 206: bipush 2
      // 207: anewarray 4
      // 20a: dup_x1
      // 20b: swap
      // 20c: bipush 1
      // 20d: swap
      // 20e: aastore
      // 20f: dup_x2
      // 210: dup_x2
      // 211: pop
      // 212: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 215: bipush 0
      // 216: swap
      // 217: aastore
      // 218: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15201 ]
      // 21b: lload 2
      // 21c: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 221: lload 13
      // 223: dup2_x1
      // 224: pop2
      // 225: bipush 2
      // 226: anewarray 4
      // 229: dup_x1
      // 22a: swap
      // 22b: bipush 1
      // 22c: swap
      // 22d: aastore
      // 22e: dup_x2
      // 22f: dup_x2
      // 230: pop
      // 231: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 234: bipush 0
      // 235: swap
      // 236: aastore
      // 237: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15202 ]
      // 23a: lload 2
      // 23b: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 240: dstore 23
      // 242: lload 2
      // 243: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15203 ]
      // 246: lcmp
      // 247: ifge 284
      // 24a: ifne 282
      // 24d: dload 17
      // 24f: dload 21
      // 251: dload 23
      // 253: dadd
      // 254: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1582 ]
      // 257: ddiv
      // 258: dcmpg
      // 259: lload 2
      // 25a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15204 ]
      // 25d: lcmp
      // 25e: ifge 280
      // 261: ifge 272
      // 264: goto 26b
      // 267: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 26a: athrow
      // 26b: goto 287
      // 26e: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 271: athrow
      // 272: aload 0
      // 273: iload 20
      // 275: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15205 ]
      // 278: lload 2
      // 279: invokedynamic Ï (Ljava/lang/Object;IJJ)V bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27e: iload 20
      // 280: istore 19
      // 282: iload 15
      // 284: ifeq 159
      // 287: aload 0
      // 288: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1739 ]
      // 28b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15206 ]
      // 28e: lload 2
      // 28f: lcmp
      // 290: ifle 174
      // 293: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15207 ]
      // 296: lload 2
      // 297: lxor
      // 298: invokedynamic d (IJ)I bsm=dev/krypton/3_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15208 ]
      // 2a0: lload 2
      // 2a1: invokedynamic Ï (Ljava/lang/Object;IJJ)V bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a6: aload 0
      // 2a7: lload 11
      // 2a9: bipush 1
      // 2aa: anewarray 4
      // 2ad: dup_x2
      // 2ae: dup_x2
      // 2af: pop
      // 2b0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2b3: bipush 0
      // 2b4: swap
      // 2b5: aastore
      // 2b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15209 ]
      // 2b9: lload 2
      // 2ba: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bf: bipush 1
      // 2c0: ireturn
   }

   public boolean _/* $VF was: 8*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast net/minecraft/class_11908
      // 011: astore 2
      // 012: pop
      // 013: getstatic dev/krypton/3_.a J
      // 016: lload 3
      // 017: lxor
      // 018: lstore 3
      // 019: lload 3
      // 01a: dup2
      // 01b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15210 ]
      // 01e: lxor
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15211 ]
      // 022: land
      // 023: lstore 5
      // 025: dup2
      // 026: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15212 ]
      // 029: lxor
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15213 ]
      // 02d: land
      // 02e: lstore 7
      // 030: dup2
      // 031: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15214 ]
      // 034: lxor
      // 035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15215 ]
      // 038: land
      // 039: lstore 9
      // 03b: dup2
      // 03c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15216 ]
      // 03f: lxor
      // 040: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15217 ]
      // 043: land
      // 044: lstore 11
      // 046: dup2
      // 047: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15218 ]
      // 04a: lxor
      // 04b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15219 ]
      // 04e: land
      // 04f: lstore 13
      // 051: pop2
      // 052: invokestatic dev/krypton/1Z.5 ()I
      // 055: istore 15
      // 057: aload 0
      // 058: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15220 ]
      // 05b: lload 3
      // 05c: invokedynamic û (Ljava/lang/Object;JJ)Z bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: iload 15
      // 063: ifeq 080
      // 066: ifne 076
      // 069: goto 070
      // 06c: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 06f: athrow
      // 070: bipush 0
      // 071: ireturn
      // 072: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 075: athrow
      // 076: aload 2
      // 077: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15221 ]
      // 07a: lload 3
      // 07b: invokedynamic ý (Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: istore 16
      // 082: aload 2
      // 083: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15222 ]
      // 086: lload 3
      // 087: invokedynamic ý (Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: lload 3
      // 08d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15223 ]
      // 090: lcmp
      // 091: ifge 09b
      // 094: iload 15
      // 096: ifeq 0ad
      // 099: bipush 1
      // 09a: iand
      // 09b: ifeq 0b0
      // 09e: goto 0a5
      // 0a1: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a4: athrow
      // 0a5: bipush 1
      // 0a6: goto 0ad
      // 0a9: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ac: athrow
      // 0ad: goto 0b1
      // 0b0: bipush 0
      // 0b1: istore 17
      // 0b3: aload 2
      // 0b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15224 ]
      // 0b7: lload 3
      // 0b8: invokedynamic ý (Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15225 ]
      // 0c0: lload 3
      // 0c1: invokedynamic ß (JJ)Z bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: iload 15
      // 0c8: ifeq 0e2
      // 0cb: ifeq 0e5
      // 0ce: goto 0d5
      // 0d1: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d4: athrow
      // 0d5: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1740 ]
      // 0d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15226 ]
      // 0db: lload 3
      // 0dc: lxor
      // 0dd: invokedynamic d (IJ)I bsm=dev/krypton/3_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: goto 0e6
      // 0e5: bipush 2
      // 0e6: iand
      // 0e7: iload 15
      // 0e9: ifeq 0f7
      // 0ec: ifeq 0fa
      // 0ef: goto 0f6
      // 0f2: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0f5: athrow
      // 0f6: bipush 1
      // 0f7: goto 0fb
      // 0fa: bipush 0
      // 0fb: istore 18
      // 0fd: aload 0
      // 0fe: lload 5
      // 100: bipush 1
      // 101: anewarray 4
      // 104: dup_x2
      // 105: dup_x2
      // 106: pop
      // 107: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 10a: bipush 0
      // 10b: swap
      // 10c: aastore
      // 10d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15227 ]
      // 110: lload 3
      // 111: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: iload 18
      // 118: iload 15
      // 11a: ifeq 190
      // 11d: ifeq 18e
      // 120: goto 127
      // 123: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 126: athrow
      // 127: iload 16
      // 129: lload 3
      // 12a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15228 ]
      // 12d: lcmp
      // 12e: ifgt 190
      // 131: iload 15
      // 133: ifeq 190
      // 136: goto 13d
      // 139: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 13c: athrow
      // 13d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1741 ]
      // 140: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15229 ]
      // 143: lload 3
      // 144: lxor
      // 145: invokedynamic d (IJ)I bsm=dev/krypton/3_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: if_icmpne 18e
      // 14d: goto 154
      // 150: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 153: athrow
      // 154: aload 0
      // 155: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1742 ]
      // 158: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15230 ]
      // 15b: lload 3
      // 15c: lxor
      // 15d: invokedynamic d (IJ)I bsm=dev/krypton/3_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15231 ]
      // 165: lload 3
      // 166: invokedynamic Ï (Ljava/lang/Object;IJJ)V bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: aload 0
      // 16c: aload 0
      // 16d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15232 ]
      // 170: lload 3
      // 171: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 176: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15233 ]
      // 179: lload 3
      // 17a: invokedynamic ý (Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15234 ]
      // 182: lload 3
      // 183: invokedynamic Ï (Ljava/lang/Object;IJJ)V bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 188: bipush 1
      // 189: ireturn
      // 18a: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 18d: athrow
      // 18e: iload 18
      // 190: iload 15
      // 192: ifeq 2e1
      // 195: ifeq 2df
      // 198: goto 19f
      // 19b: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 19e: athrow
      // 19f: iload 16
      // 1a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15235 ]
      // 1a4: lload 3
      // 1a5: lcmp
      // 1a6: ifle 219
      // 1a9: iload 15
      // 1ab: ifeq 219
      // 1ae: goto 1b5
      // 1b1: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1b4: athrow
      // 1b5: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1743 ]
      // 1b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15236 ]
      // 1bb: lload 3
      // 1bc: lxor
      // 1bd: invokedynamic d (IJ)I bsm=dev/krypton/3_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c2: if_icmpeq 1f9
      // 1c5: goto 1cc
      // 1c8: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1cb: athrow
      // 1cc: iload 16
      // 1ce: lload 3
      // 1cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15237 ]
      // 1d2: lcmp
      // 1d3: ifge 2e1
      // 1d6: iload 15
      // 1d8: ifeq 2e1
      // 1db: goto 1e2
      // 1de: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1e1: athrow
      // 1e2: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1744 ]
      // 1e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15238 ]
      // 1e8: lload 3
      // 1e9: lxor
      // 1ea: invokedynamic d (IJ)I bsm=dev/krypton/3_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ef: if_icmpne 2df
      // 1f2: goto 1f9
      // 1f5: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1f8: athrow
      // 1f9: aload 0
      // 1fa: lload 13
      // 1fc: bipush 1
      // 1fd: anewarray 4
      // 200: dup_x2
      // 201: dup_x2
      // 202: pop
      // 203: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 206: bipush 0
      // 207: swap
      // 208: aastore
      // 209: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15239 ]
      // 20c: lload 3
      // 20d: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 212: goto 219
      // 215: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 218: athrow
      // 219: iload 15
      // 21b: ifeq 2de
      // 21e: ifeq 2dd
      // 221: goto 228
      // 224: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 227: athrow
      // 228: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15240 ]
      // 22b: lload 3
      // 22c: invokedynamic ß (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 231: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15241 ]
      // 234: lload 3
      // 235: invokedynamic û (Ljava/lang/Object;JJ)Lnet/minecraft/class_309; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23a: aload 0
      // 23b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15242 ]
      // 23e: lload 3
      // 23f: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 244: aload 0
      // 245: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15243 ]
      // 248: lload 3
      // 249: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24e: aload 0
      // 24f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15244 ]
      // 252: lload 3
      // 253: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 258: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15245 ]
      // 25b: lload 3
      // 25c: invokedynamic F (IIJJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 261: aload 0
      // 262: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15246 ]
      // 265: lload 3
      // 266: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26b: aload 0
      // 26c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15247 ]
      // 26f: lload 3
      // 270: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 275: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15248 ]
      // 278: lload 3
      // 279: invokedynamic F (IIJJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15249 ]
      // 281: lload 3
      // 282: invokedynamic ý (Ljava/lang/Object;IIJJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 287: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15250 ]
      // 28a: lload 3
      // 28b: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 290: iload 16
      // 292: iload 15
      // 294: ifeq 2de
      // 297: goto 29e
      // 29a: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 29d: athrow
      // 29e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1745 ]
      // 2a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15251 ]
      // 2a4: lload 3
      // 2a5: lxor
      // 2a6: invokedynamic d (IJ)I bsm=dev/krypton/3_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ab: if_icmpne 2dd
      // 2ae: goto 2b5
      // 2b1: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2b4: athrow
      // 2b5: aload 0
      // 2b6: lload 7
      // 2b8: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 8501 ]
      // 2bb: bipush 2
      // 2bc: anewarray 4
      // 2bf: dup_x1
      // 2c0: swap
      // 2c1: bipush 1
      // 2c2: swap
      // 2c3: aastore
      // 2c4: dup_x2
      // 2c5: dup_x2
      // 2c6: pop
      // 2c7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2ca: bipush 0
      // 2cb: swap
      // 2cc: aastore
      // 2cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15252 ]
      // 2d0: lload 3
      // 2d1: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d6: goto 2dd
      // 2d9: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2dc: athrow
      // 2dd: bipush 1
      // 2de: ireturn
      // 2df: iload 18
      // 2e1: iload 15
      // 2e3: ifeq 360
      // 2e6: ifeq 35e
      // 2e9: goto 2f0
      // 2ec: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2ef: athrow
      // 2f0: iload 16
      // 2f2: lload 3
      // 2f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15253 ]
      // 2f6: lcmp
      // 2f7: ifgt 360
      // 2fa: iload 15
      // 2fc: ifeq 360
      // 2ff: goto 306
      // 302: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 305: athrow
      // 306: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1746 ]
      // 309: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15254 ]
      // 30c: lload 3
      // 30d: lxor
      // 30e: invokedynamic d (IJ)I bsm=dev/krypton/3_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 313: if_icmpne 35e
      // 316: goto 31d
      // 319: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 31c: athrow
      // 31d: aload 0
      // 31e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15255 ]
      // 321: lload 3
      // 322: invokedynamic ß (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 327: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15256 ]
      // 32a: lload 3
      // 32b: invokedynamic û (Ljava/lang/Object;JJ)Lnet/minecraft/class_309; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 330: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15257 ]
      // 333: lload 3
      // 334: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 339: lload 7
      // 33b: dup2_x1
      // 33c: pop2
      // 33d: bipush 2
      // 33e: anewarray 4
      // 341: dup_x1
      // 342: swap
      // 343: bipush 1
      // 344: swap
      // 345: aastore
      // 346: dup_x2
      // 347: dup_x2
      // 348: pop
      // 349: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 34c: bipush 0
      // 34d: swap
      // 34e: aastore
      // 34f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15258 ]
      // 352: lload 3
      // 353: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 358: bipush 1
      // 359: ireturn
      // 35a: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 35d: athrow
      // 35e: iload 16
      // 360: iload 15
      // 362: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15259 ]
      // 365: lload 3
      // 366: lcmp
      // 367: ifle 3d3
      // 36a: ifeq 3d1
      // 36d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1747 ]
      // 370: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15260 ]
      // 373: lload 3
      // 374: lxor
      // 375: invokedynamic d (IJ)I bsm=dev/krypton/3_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37a: if_icmpeq 3b1
      // 37d: goto 384
      // 380: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 383: athrow
      // 384: iload 16
      // 386: lload 3
      // 387: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15261 ]
      // 38a: lcmp
      // 38b: ifge 5fe
      // 38e: iload 15
      // 390: ifeq 5fe
      // 393: goto 39a
      // 396: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 399: athrow
      // 39a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1748 ]
      // 39d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15262 ]
      // 3a0: lload 3
      // 3a1: lxor
      // 3a2: invokedynamic d (IJ)I bsm=dev/krypton/3_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a7: if_icmpne 5fc
      // 3aa: goto 3b1
      // 3ad: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3b0: athrow
      // 3b1: aload 0
      // 3b2: lload 13
      // 3b4: bipush 1
      // 3b5: anewarray 4
      // 3b8: dup_x2
      // 3b9: dup_x2
      // 3ba: pop
      // 3bb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3be: bipush 0
      // 3bf: swap
      // 3c0: aastore
      // 3c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15263 ]
      // 3c4: lload 3
      // 3c5: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ca: goto 3d1
      // 3cd: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3d0: athrow
      // 3d1: iload 15
      // 3d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15264 ]
      // 3d6: lload 3
      // 3d7: lcmp
      // 3d8: ifle 413
      // 3db: ifeq 411
      // 3de: ifeq 40f
      // 3e1: goto 3e8
      // 3e4: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3e7: athrow
      // 3e8: aload 0
      // 3e9: lload 7
      // 3eb: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 8502 ]
      // 3ee: bipush 2
      // 3ef: anewarray 4
      // 3f2: dup_x1
      // 3f3: swap
      // 3f4: bipush 1
      // 3f5: swap
      // 3f6: aastore
      // 3f7: dup_x2
      // 3f8: dup_x2
      // 3f9: pop
      // 3fa: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3fd: bipush 0
      // 3fe: swap
      // 3ff: aastore
      // 400: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15265 ]
      // 403: lload 3
      // 404: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 409: bipush 1
      // 40a: ireturn
      // 40b: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 40e: athrow
      // 40f: iload 16
      // 411: iload 15
      // 413: lload 3
      // 414: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15266 ]
      // 417: lcmp
      // 418: ifgt 42b
      // 41b: ifeq 50b
      // 41e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1749 ]
      // 421: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15267 ]
      // 424: lload 3
      // 425: lxor
      // 426: invokedynamic d (IJ)I bsm=dev/krypton/3_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42b: if_icmpne 502
      // 42e: goto 435
      // 431: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 434: athrow
      // 435: aload 0
      // 436: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15268 ]
      // 439: lload 3
      // 43a: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43f: lload 3
      // 440: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15269 ]
      // 443: lcmp
      // 444: ifgt 50b
      // 447: iload 15
      // 449: ifeq 50b
      // 44c: goto 453
      // 44f: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 452: athrow
      // 453: ifle 502
      // 456: goto 45d
      // 459: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 45c: athrow
      // 45d: aload 0
      // 45e: iload 18
      // 460: iload 15
      // 462: ifeq 4aa
      // 465: goto 46c
      // 468: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 46b: athrow
      // 46c: ifeq 4ad
      // 46f: goto 476
      // 472: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 475: athrow
      // 476: aload 0
      // 477: aload 0
      // 478: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15270 ]
      // 47b: lload 3
      // 47c: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 481: lload 9
      // 483: dup2_x1
      // 484: pop2
      // 485: bipush 2
      // 486: anewarray 4
      // 489: dup_x1
      // 48a: swap
      // 48b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 48e: bipush 1
      // 48f: swap
      // 490: aastore
      // 491: dup_x2
      // 492: dup_x2
      // 493: pop
      // 494: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 497: bipush 0
      // 498: swap
      // 499: aastore
      // 49a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15271 ]
      // 49d: lload 3
      // 49e: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a3: goto 4aa
      // 4a6: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4a9: athrow
      // 4aa: goto 4cb
      // 4ad: aload 0
      // 4ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15272 ]
      // 4b1: lload 3
      // 4b2: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b7: aload 0
      // 4b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15273 ]
      // 4bb: lload 3
      // 4bc: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c1: bipush -1
      // 4c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15274 ]
      // 4c5: lload 3
      // 4c6: invokedynamic ý (Ljava/lang/Object;IIJJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4cb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15275 ]
      // 4ce: lload 3
      // 4cf: invokedynamic Ï (Ljava/lang/Object;IJJ)V bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d4: iload 15
      // 4d6: lload 3
      // 4d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15276 ]
      // 4da: lcmp
      // 4db: ifgt 504
      // 4de: aload 0
      // 4df: lload 7
      // 4e1: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 8503 ]
      // 4e4: bipush 2
      // 4e5: anewarray 4
      // 4e8: dup_x1
      // 4e9: swap
      // 4ea: bipush 1
      // 4eb: swap
      // 4ec: aastore
      // 4ed: dup_x2
      // 4ee: dup_x2
      // 4ef: pop
      // 4f0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4f3: bipush 0
      // 4f4: swap
      // 4f5: aastore
      // 4f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15277 ]
      // 4f9: lload 3
      // 4fa: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ff: ifne 5fa
      // 502: iload 16
      // 504: goto 50b
      // 507: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 50a: athrow
      // 50b: iload 15
      // 50d: lload 3
      // 50e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15278 ]
      // 511: lcmp
      // 512: ifgt 525
      // 515: ifeq 5fb
      // 518: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1750 ]
      // 51b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15279 ]
      // 51e: lload 3
      // 51f: lxor
      // 520: invokedynamic d (IJ)I bsm=dev/krypton/3_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 525: if_icmpne 5fa
      // 528: goto 52f
      // 52b: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 52e: athrow
      // 52f: aload 0
      // 530: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15280 ]
      // 533: lload 3
      // 534: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 539: iload 15
      // 53b: ifeq 5fb
      // 53e: goto 545
      // 541: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 544: athrow
      // 545: aload 0
      // 546: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15281 ]
      // 549: lload 3
      // 54a: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15282 ]
      // 552: lload 3
      // 553: invokedynamic ý (Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 558: if_icmpge 5fa
      // 55b: goto 562
      // 55e: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 561: athrow
      // 562: aload 0
      // 563: iload 18
      // 565: iload 15
      // 567: ifeq 5af
      // 56a: goto 571
      // 56d: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 570: athrow
      // 571: ifeq 5b2
      // 574: goto 57b
      // 577: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 57a: athrow
      // 57b: aload 0
      // 57c: aload 0
      // 57d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15283 ]
      // 580: lload 3
      // 581: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 586: lload 11
      // 588: dup2_x1
      // 589: pop2
      // 58a: bipush 2
      // 58b: anewarray 4
      // 58e: dup_x1
      // 58f: swap
      // 590: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 593: bipush 1
      // 594: swap
      // 595: aastore
      // 596: dup_x2
      // 597: dup_x2
      // 598: pop
      // 599: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 59c: bipush 0
      // 59d: swap
      // 59e: aastore
      // 59f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15284 ]
      // 5a2: lload 3
      // 5a3: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a8: goto 5af
      // 5ab: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5ae: athrow
      // 5af: goto 5d0
      // 5b2: aload 0
      // 5b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15285 ]
      // 5b6: lload 3
      // 5b7: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5bc: aload 0
      // 5bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15286 ]
      // 5c0: lload 3
      // 5c1: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c6: bipush 1
      // 5c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15287 ]
      // 5ca: lload 3
      // 5cb: invokedynamic ý (Ljava/lang/Object;IIJJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15288 ]
      // 5d3: lload 3
      // 5d4: invokedynamic Ï (Ljava/lang/Object;IJJ)V bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d9: aload 0
      // 5da: lload 7
      // 5dc: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 8504 ]
      // 5df: bipush 2
      // 5e0: anewarray 4
      // 5e3: dup_x1
      // 5e4: swap
      // 5e5: bipush 1
      // 5e6: swap
      // 5e7: aastore
      // 5e8: dup_x2
      // 5e9: dup_x2
      // 5ea: pop
      // 5eb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5ee: bipush 0
      // 5ef: swap
      // 5f0: aastore
      // 5f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15289 ]
      // 5f4: lload 3
      // 5f5: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5fa: bipush 1
      // 5fb: ireturn
      // 5fc: iload 16
      // 5fe: iload 15
      // 600: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15290 ]
      // 603: lload 3
      // 604: lcmp
      // 605: ifle 618
      // 608: ifeq 6a2
      // 60b: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1751 ]
      // 60e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15291 ]
      // 611: lload 3
      // 612: lxor
      // 613: invokedynamic d (IJ)I bsm=dev/krypton/3_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 618: if_icmpeq 691
      // 61b: goto 622
      // 61e: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 621: athrow
      // 622: iload 16
      // 624: iload 15
      // 626: ifeq 6a2
      // 629: goto 630
      // 62c: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 62f: athrow
      // 630: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1752 ]
      // 633: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15292 ]
      // 636: lload 3
      // 637: lxor
      // 638: invokedynamic d (IJ)I bsm=dev/krypton/3_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63d: if_icmpeq 691
      // 640: goto 647
      // 643: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 646: athrow
      // 647: iload 16
      // 649: iload 15
      // 64b: ifeq 6a2
      // 64e: goto 655
      // 651: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 654: athrow
      // 655: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1753 ]
      // 658: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15293 ]
      // 65b: lload 3
      // 65c: lxor
      // 65d: invokedynamic d (IJ)I bsm=dev/krypton/3_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 662: if_icmpeq 691
      // 665: goto 66c
      // 668: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 66b: athrow
      // 66c: iload 16
      // 66e: iload 15
      // 670: ifeq 9fb
      // 673: goto 67a
      // 676: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 679: athrow
      // 67a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1754 ]
      // 67d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15294 ]
      // 680: lload 3
      // 681: lxor
      // 682: invokedynamic d (IJ)I bsm=dev/krypton/3_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 687: if_icmpne 9fa
      // 68a: goto 691
      // 68d: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 690: athrow
      // 691: aload 0
      // 692: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15295 ]
      // 695: lload 3
      // 696: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69b: goto 6a2
      // 69e: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6a1: athrow
      // 6a2: istore 19
      // 6a4: iload 16
      // 6a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15296 ]
      // 6a9: lload 3
      // 6aa: lcmp
      // 6ab: ifle 6e3
      // 6ae: iload 15
      // 6b0: ifeq 6e3
      // 6b3: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1755 ]
      // 6b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15297 ]
      // 6b9: lload 3
      // 6ba: lxor
      // 6bb: invokedynamic d (IJ)I bsm=dev/krypton/3_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c0: if_icmpne 6da
      // 6c3: goto 6ca
      // 6c6: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6c9: athrow
      // 6ca: bipush 0
      // 6cb: lload 3
      // 6cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15298 ]
      // 6cf: lcmp
      // 6d0: ifge 6dc
      // 6d3: istore 19
      // 6d5: iload 15
      // 6d7: ifne 969
      // 6da: iload 16
      // 6dc: goto 6e3
      // 6df: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6e2: athrow
      // 6e3: iload 15
      // 6e5: lload 3
      // 6e6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15299 ]
      // 6e9: lcmp
      // 6ea: ifge 734
      // 6ed: ifeq 732
      // 6f0: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1756 ]
      // 6f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15300 ]
      // 6f6: lload 3
      // 6f7: lxor
      // 6f8: invokedynamic d (IJ)I bsm=dev/krypton/3_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6fd: if_icmpne 729
      // 700: goto 707
      // 703: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 706: athrow
      // 707: aload 0
      // 708: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15301 ]
      // 70b: lload 3
      // 70c: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 711: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15302 ]
      // 714: lload 3
      // 715: invokedynamic ý (Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15303 ]
      // 71d: lload 3
      // 71e: lcmp
      // 71f: iflt 72b
      // 722: istore 19
      // 724: iload 15
      // 726: ifne 969
      // 729: iload 17
      // 72b: goto 732
      // 72e: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 731: athrow
      // 732: iload 15
      // 734: ifeq 7fe
      // 737: ifne 7f5
      // 73a: goto 741
      // 73d: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 740: athrow
      // 741: aload 0
      // 742: lload 13
      // 744: bipush 1
      // 745: anewarray 4
      // 748: dup_x2
      // 749: dup_x2
      // 74a: pop
      // 74b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 74e: bipush 0
      // 74f: swap
      // 750: aastore
      // 751: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15304 ]
      // 754: lload 3
      // 755: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75a: lload 3
      // 75b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15305 ]
      // 75e: lcmp
      // 75f: ifgt 7fe
      // 762: iload 15
      // 764: ifeq 7fe
      // 767: goto 76e
      // 76a: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 76d: athrow
      // 76e: ifeq 7f5
      // 771: goto 778
      // 774: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 777: athrow
      // 778: iload 16
      // 77a: iload 15
      // 77c: lload 3
      // 77d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15306 ]
      // 780: lcmp
      // 781: ifgt 7dd
      // 784: ifeq 7d3
      // 787: goto 78e
      // 78a: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 78d: athrow
      // 78e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1757 ]
      // 791: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15307 ]
      // 794: lload 3
      // 795: lxor
      // 796: invokedynamic d (IJ)I bsm=dev/krypton/3_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79b: if_icmpne 7c9
      // 79e: goto 7a5
      // 7a1: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7a4: athrow
      // 7a5: aload 0
      // 7a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15308 ]
      // 7a9: lload 3
      // 7aa: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7af: aload 0
      // 7b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15309 ]
      // 7b3: lload 3
      // 7b4: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15310 ]
      // 7bc: lload 3
      // 7bd: invokedynamic F (IIJJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c2: goto 7e6
      // 7c5: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7c8: athrow
      // 7c9: aload 0
      // 7ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15311 ]
      // 7cd: lload 3
      // 7ce: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d3: aload 0
      // 7d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15312 ]
      // 7d7: lload 3
      // 7d8: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7dd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15313 ]
      // 7e0: lload 3
      // 7e1: invokedynamic F (IIJJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e6: istore 19
      // 7e8: iload 15
      // 7ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15314 ]
      // 7ed: lload 3
      // 7ee: lcmp
      // 7ef: ifle 7f7
      // 7f2: ifne 969
      // 7f5: iload 16
      // 7f7: goto 7fe
      // 7fa: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7fd: athrow
      // 7fe: iload 15
      // 800: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15315 ]
      // 803: lload 3
      // 804: lcmp
      // 805: ifle 818
      // 808: ifeq 8b5
      // 80b: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1758 ]
      // 80e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15316 ]
      // 811: lload 3
      // 812: lxor
      // 813: invokedynamic d (IJ)I bsm=dev/krypton/3_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 818: if_icmpne 8ac
      // 81b: goto 822
      // 81e: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 821: athrow
      // 822: iload 19
      // 824: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15317 ]
      // 827: lload 3
      // 828: lcmp
      // 829: ifle 8b5
      // 82c: iload 15
      // 82e: ifeq 8b5
      // 831: goto 838
      // 834: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 837: athrow
      // 838: ifle 8ac
      // 83b: goto 842
      // 83e: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 841: athrow
      // 842: iload 18
      // 844: iload 15
      // 846: ifeq 884
      // 849: goto 850
      // 84c: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 84f: athrow
      // 850: ifeq 887
      // 853: goto 85a
      // 856: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 859: athrow
      // 85a: aload 0
      // 85b: lload 9
      // 85d: iload 19
      // 85f: bipush 2
      // 860: anewarray 4
      // 863: dup_x1
      // 864: swap
      // 865: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 868: bipush 1
      // 869: swap
      // 86a: aastore
      // 86b: dup_x2
      // 86c: dup_x2
      // 86d: pop
      // 86e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 871: bipush 0
      // 872: swap
      // 873: aastore
      // 874: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15318 ]
      // 877: lload 3
      // 878: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87d: goto 884
      // 880: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 883: athrow
      // 884: goto 89d
      // 887: aload 0
      // 888: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15319 ]
      // 88b: lload 3
      // 88c: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 891: iload 19
      // 893: bipush -1
      // 894: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15320 ]
      // 897: lload 3
      // 898: invokedynamic ý (Ljava/lang/Object;IIJJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89d: istore 19
      // 89f: iload 15
      // 8a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15321 ]
      // 8a4: lload 3
      // 8a5: lcmp
      // 8a6: ifle 8ae
      // 8a9: ifne 969
      // 8ac: iload 16
      // 8ae: goto 8b5
      // 8b1: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 8b4: athrow
      // 8b5: iload 15
      // 8b7: lload 3
      // 8b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15322 ]
      // 8bb: lcmp
      // 8bc: ifgt 8cf
      // 8bf: ifeq 96b
      // 8c2: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1759 ]
      // 8c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15323 ]
      // 8c8: lload 3
      // 8c9: lxor
      // 8ca: invokedynamic d (IJ)I bsm=dev/krypton/3_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8cf: if_icmpne 969
      // 8d2: goto 8d9
      // 8d5: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 8d8: athrow
      // 8d9: iload 19
      // 8db: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15324 ]
      // 8de: lload 3
      // 8df: lcmp
      // 8e0: ifle 96b
      // 8e3: iload 15
      // 8e5: ifeq 96b
      // 8e8: goto 8ef
      // 8eb: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 8ee: athrow
      // 8ef: aload 0
      // 8f0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15325 ]
      // 8f3: lload 3
      // 8f4: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15326 ]
      // 8fc: lload 3
      // 8fd: invokedynamic ý (Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 902: if_icmpge 969
      // 905: goto 90c
      // 908: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 90b: athrow
      // 90c: iload 18
      // 90e: iload 15
      // 910: ifeq 94e
      // 913: goto 91a
      // 916: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 919: athrow
      // 91a: ifeq 951
      // 91d: goto 924
      // 920: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 923: athrow
      // 924: aload 0
      // 925: lload 11
      // 927: iload 19
      // 929: bipush 2
      // 92a: anewarray 4
      // 92d: dup_x1
      // 92e: swap
      // 92f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 932: bipush 1
      // 933: swap
      // 934: aastore
      // 935: dup_x2
      // 936: dup_x2
      // 937: pop
      // 938: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 93b: bipush 0
      // 93c: swap
      // 93d: aastore
      // 93e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15327 ]
      // 941: lload 3
      // 942: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 947: goto 94e
      // 94a: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 94d: athrow
      // 94e: goto 967
      // 951: aload 0
      // 952: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15328 ]
      // 955: lload 3
      // 956: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 95b: iload 19
      // 95d: bipush 1
      // 95e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15329 ]
      // 961: lload 3
      // 962: invokedynamic ý (Ljava/lang/Object;IIJJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 967: istore 19
      // 969: iload 17
      // 96b: iload 15
      // 96d: ifeq 9bf
      // 970: ifeq 9bd
      // 973: goto 97a
      // 976: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 979: athrow
      // 97a: aload 0
      // 97b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15330 ]
      // 97e: lload 3
      // 97f: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 984: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15331 ]
      // 987: lload 3
      // 988: lcmp
      // 989: ifle 9bf
      // 98c: iload 15
      // 98e: ifeq 9bf
      // 991: goto 998
      // 994: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 997: athrow
      // 998: ifge 9bd
      // 99b: goto 9a2
      // 99e: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 9a1: athrow
      // 9a2: aload 0
      // 9a3: aload 0
      // 9a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15332 ]
      // 9a7: lload 3
      // 9a8: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15333 ]
      // 9b0: lload 3
      // 9b1: invokedynamic Ï (Ljava/lang/Object;IJJ)V bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b6: goto 9bd
      // 9b9: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 9bc: athrow
      // 9bd: iload 17
      // 9bf: iload 15
      // 9c1: ifeq 9f9
      // 9c4: ifne 9ec
      // 9c7: goto 9ce
      // 9ca: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 9cd: athrow
      // 9ce: aload 0
      // 9cf: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1760 ]
      // 9d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15334 ]
      // 9d5: lload 3
      // 9d6: lxor
      // 9d7: invokedynamic d (IJ)I bsm=dev/krypton/3_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15335 ]
      // 9df: lload 3
      // 9e0: invokedynamic Ï (Ljava/lang/Object;IJJ)V bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e5: goto 9ec
      // 9e8: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 9eb: athrow
      // 9ec: aload 0
      // 9ed: iload 19
      // 9ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15336 ]
      // 9f2: lload 3
      // 9f3: invokedynamic Ï (Ljava/lang/Object;IJJ)V bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9f8: bipush 1
      // 9f9: ireturn
      // 9fa: bipush 0
      // 9fb: ireturn
   }

   public boolean _/* $VF was: 3*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 3
      // 0b: dup
      // 0c: bipush 2
      // 0d: aaload
      // 0e: checkcast java/lang/Integer
      // 11: invokevirtual java/lang/Integer.intValue ()I
      // 14: istore 4
      // 16: pop
      // 17: iload 3
      // 18: i2l
      // 19: bipush 32
      // 1b: lshl
      // 1c: iload 4
      // 1e: i2l
      // 1f: bipush 32
      // 21: lshl
      // 22: bipush 32
      // 24: lushr
      // 25: lor
      // 26: getstatic dev/krypton/3_.a J
      // 29: lxor
      // 2a: lstore 5
      // 2c: lload 5
      // 2e: dup2
      // 2f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15337 ]
      // 32: lxor
      // 33: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15338 ]
      // 36: land
      // 37: lstore 7
      // 39: pop2
      // 3a: invokestatic dev/krypton/1Z.0 ()I
      // 3d: istore 9
      // 3f: aload 0
      // 40: iload 9
      // 42: ifne 60
      // 45: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15339 ]
      // 48: lload 5
      // 4a: invokedynamic û (Ljava/lang/Object;JJ)Z bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: ifne 5f
      // 52: goto 59
      // 55: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 58: athrow
      // 59: bipush 0
      // 5a: ireturn
      // 5b: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5e: athrow
      // 5f: aload 0
      // 60: aload 1
      // 61: bipush 0
      // 62: aaload
      // 63: checkcast net/minecraft/class_11905
      // 66: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15340 ]
      // 69: lload 5
      // 6b: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: lload 7
      // 72: dup2_x1
      // 73: pop2
      // 74: bipush 2
      // 75: anewarray 4
      // 78: dup_x1
      // 79: swap
      // 7a: bipush 1
      // 7b: swap
      // 7c: aastore
      // 7d: dup_x2
      // 7e: dup_x2
      // 7f: pop
      // 80: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 83: bipush 0
      // 84: swap
      // 85: aastore
      // 86: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15341 ]
      // 89: lload 5
      // 8b: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90: bipush 1
      // 91: ireturn
   }

   private void _/* $VF was: 0*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/lang/String
      // 007: astore 4
      // 009: dup
      // 00a: bipush 0
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: pop
      // 014: getstatic dev/krypton/3_.a J
      // 017: lload 2
      // 018: lxor
      // 019: lstore 2
      // 01a: lload 2
      // 01b: dup2
      // 01c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15342 ]
      // 01f: lxor
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15343 ]
      // 023: land
      // 024: lstore 5
      // 026: dup2
      // 027: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15344 ]
      // 02a: lxor
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15345 ]
      // 02e: land
      // 02f: lstore 7
      // 031: dup2
      // 032: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15346 ]
      // 035: lxor
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15347 ]
      // 039: land
      // 03a: lstore 9
      // 03c: dup2
      // 03d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15348 ]
      // 040: lxor
      // 041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15349 ]
      // 044: land
      // 045: lstore 11
      // 047: dup2
      // 048: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15350 ]
      // 04b: lxor
      // 04c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15351 ]
      // 04f: land
      // 050: lstore 13
      // 052: pop2
      // 053: invokestatic dev/krypton/1Z.0 ()I
      // 056: istore 15
      // 058: aload 0
      // 059: iload 15
      // 05b: ifne 0a5
      // 05e: lload 13
      // 060: bipush 1
      // 061: anewarray 4
      // 064: dup_x2
      // 065: dup_x2
      // 066: pop
      // 067: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 06a: bipush 0
      // 06b: swap
      // 06c: aastore
      // 06d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15352 ]
      // 070: lload 2
      // 071: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: ifeq 0a4
      // 079: goto 080
      // 07c: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 07f: athrow
      // 080: aload 0
      // 081: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15353 ]
      // 084: lload 2
      // 085: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: aload 0
      // 08b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15354 ]
      // 08e: lload 2
      // 08f: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15355 ]
      // 097: lload 2
      // 098: invokedynamic F (IIJJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: goto 0ae
      // 0a0: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a3: athrow
      // 0a4: aload 0
      // 0a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15356 ]
      // 0a8: lload 2
      // 0a9: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: istore 16
      // 0b0: aload 0
      // 0b1: iload 15
      // 0b3: ifne 0fd
      // 0b6: lload 13
      // 0b8: bipush 1
      // 0b9: anewarray 4
      // 0bc: dup_x2
      // 0bd: dup_x2
      // 0be: pop
      // 0bf: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c2: bipush 0
      // 0c3: swap
      // 0c4: aastore
      // 0c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15357 ]
      // 0c8: lload 2
      // 0c9: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: ifeq 0fc
      // 0d1: goto 0d8
      // 0d4: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d7: athrow
      // 0d8: aload 0
      // 0d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15358 ]
      // 0dc: lload 2
      // 0dd: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: aload 0
      // 0e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15359 ]
      // 0e6: lload 2
      // 0e7: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15360 ]
      // 0ef: lload 2
      // 0f0: invokedynamic F (IIJJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: goto 106
      // 0f8: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0fb: athrow
      // 0fc: aload 0
      // 0fd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15361 ]
      // 100: lload 2
      // 101: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: istore 17
      // 108: lload 2
      // 109: lload 7
      // 10b: aload 4
      // 10d: bipush 2
      // 10e: anewarray 4
      // 111: dup_x1
      // 112: swap
      // 113: bipush 1
      // 114: swap
      // 115: aastore
      // 116: dup_x2
      // 117: dup_x2
      // 118: pop
      // 119: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 11c: bipush 0
      // 11d: swap
      // 11e: aastore
      // 11f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15362 ]
      // 122: lload 2
      // 123: invokedynamic F (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: lload 9
      // 12a: dup2_x1
      // 12b: pop2
      // 12c: bipush 0
      // 12d: aload 0
      // 12e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15363 ]
      // 131: lload 2
      // 132: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: aload 0
      // 138: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15364 ]
      // 13b: lload 2
      // 13c: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15365 ]
      // 144: lload 2
      // 145: invokedynamic ý (Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: iload 17
      // 14c: iload 16
      // 14e: isub
      // 14f: isub
      // 150: isub
      // 151: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15366 ]
      // 154: lload 2
      // 155: invokedynamic F (IIJJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: bipush 3
      // 15b: anewarray 4
      // 15e: dup_x1
      // 15f: swap
      // 160: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 163: bipush 2
      // 164: swap
      // 165: aastore
      // 166: dup_x1
      // 167: swap
      // 168: bipush 1
      // 169: swap
      // 16a: aastore
      // 16b: dup_x2
      // 16c: dup_x2
      // 16d: pop
      // 16e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 171: bipush 0
      // 172: swap
      // 173: aastore
      // 174: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15367 ]
      // 177: lload 2
      // 178: invokedynamic F (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17d: astore 18
      // 17f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15368 ]
      // 182: new java/lang/StringBuilder
      // 185: dup
      // 186: invokespecial java/lang/StringBuilder.<init> ()V
      // 189: aload 0
      // 18a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15369 ]
      // 18d: lload 2
      // 18e: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 193: bipush 0
      // 194: iload 16
      // 196: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15370 ]
      // 199: lload 2
      // 19a: invokedynamic ý (Ljava/lang/Object;IIJJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15371 ]
      // 1a2: lload 2
      // 1a3: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8: aload 18
      // 1aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15372 ]
      // 1ad: lload 2
      // 1ae: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b3: aload 0
      // 1b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15373 ]
      // 1b7: lload 2
      // 1b8: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bd: iload 17
      // 1bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15374 ]
      // 1c2: lload 2
      // 1c3: invokedynamic ý (Ljava/lang/Object;IJJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15375 ]
      // 1cb: lload 2
      // 1cc: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15376 ]
      // 1d4: lload 2
      // 1d5: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1da: astore 19
      // 1dc: lcmp
      // 1dd: ifgt 22d
      // 1e0: aload 0
      // 1e1: iload 15
      // 1e3: ifne 260
      // 1e6: iload 16
      // 1e8: aload 18
      // 1ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15377 ]
      // 1ed: lload 2
      // 1ee: invokedynamic ý (Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f3: iadd
      // 1f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15378 ]
      // 1f7: lload 2
      // 1f8: invokedynamic Ï (Ljava/lang/Object;IJJ)V bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fd: aload 0
      // 1fe: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1761 ]
      // 201: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15379 ]
      // 204: lload 2
      // 205: lxor
      // 206: invokedynamic d (IJ)I bsm=dev/krypton/3_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15380 ]
      // 20e: lload 2
      // 20f: invokedynamic Ï (Ljava/lang/Object;IJJ)V bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 214: aload 0
      // 215: lload 5
      // 217: bipush 1
      // 218: anewarray 4
      // 21b: dup_x2
      // 21c: dup_x2
      // 21d: pop
      // 21e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 221: bipush 0
      // 222: swap
      // 223: aastore
      // 224: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15381 ]
      // 227: lload 2
      // 228: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22d: aload 19
      // 22f: aload 0
      // 230: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15382 ]
      // 233: lload 2
      // 234: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 239: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15383 ]
      // 23c: lload 2
      // 23d: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 242: ifne 278
      // 245: goto 24c
      // 248: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 24b: athrow
      // 24c: aload 0
      // 24d: aload 19
      // 24f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15384 ]
      // 252: lload 2
      // 253: invokedynamic Ï (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 258: aload 0
      // 259: goto 260
      // 25c: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 25f: athrow
      // 260: lload 11
      // 262: bipush 1
      // 263: anewarray 4
      // 266: dup_x2
      // 267: dup_x2
      // 268: pop
      // 269: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 26c: bipush 0
      // 26d: swap
      // 26e: aastore
      // 26f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15385 ]
      // 272: lload 2
      // 273: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 278: return
   }

   private boolean _/* $VF was: 5*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic dev/krypton/3_.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: invokestatic dev/krypton/1Z.5 ()I
      // 15: istore 4
      // 17: aload 0
      // 18: iload 4
      // 1a: ifeq 38
      // 1d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15386 ]
      // 20: lload 2
      // 21: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: iflt 6d
      // 29: goto 30
      // 2c: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2f: athrow
      // 30: aload 0
      // 31: goto 38
      // 34: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 37: athrow
      // 38: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15387 ]
      // 3b: lload 2
      // 3c: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: iload 4
      // 43: lload 2
      // 44: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15388 ]
      // 47: lcmp
      // 48: ifgt 58
      // 4b: ifeq 6a
      // 4e: aload 0
      // 4f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15389 ]
      // 52: lload 2
      // 53: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: if_icmpeq 6d
      // 5b: goto 62
      // 5e: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 61: athrow
      // 62: bipush 1
      // 63: goto 6a
      // 66: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 69: athrow
      // 6a: goto 6e
      // 6d: bipush 0
      // 6e: ireturn
   }

   private int _/* $VF was: 9*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 4
      // 0c: dup
      // 0d: bipush 0
      // 0e: aaload
      // 0f: checkcast java/lang/Long
      // 12: invokevirtual java/lang/Long.longValue ()J
      // 15: lstore 2
      // 16: pop
      // 17: getstatic dev/krypton/3_.a J
      // 1a: lload 2
      // 1b: lxor
      // 1c: lstore 2
      // 1d: invokestatic dev/krypton/1Z.5 ()I
      // 20: istore 5
      // 22: iload 4
      // 24: ifle 85
      // 27: aload 0
      // 28: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15390 ]
      // 2b: lload 2
      // 2c: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: iload 4
      // 33: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15391 ]
      // 36: lload 2
      // 37: invokedynamic ý (Ljava/lang/Object;IJJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: iload 5
      // 3e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15392 ]
      // 41: lload 2
      // 42: lcmp
      // 43: ifle 4b
      // 46: ifeq 8f
      // 49: iload 5
      // 4b: ifeq 8f
      // 4e: goto 55
      // 51: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 54: athrow
      // 55: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15393 ]
      // 58: lload 2
      // 59: invokedynamic F (IJJ)Z bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: ifne 85
      // 61: goto 68
      // 64: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 67: athrow
      // 68: aload 0
      // 69: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15394 ]
      // 6c: lload 2
      // 6d: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: iload 4
      // 74: bipush -1
      // 75: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15395 ]
      // 78: lload 2
      // 79: invokedynamic ý (Ljava/lang/Object;IIJJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: istore 4
      // 80: iload 5
      // 82: ifne 22
      // 85: lload 2
      // 86: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15396 ]
      // 89: lcmp
      // 8a: ifgt ef
      // 8d: iload 4
      // 8f: ifle ef
      // 92: aload 0
      // 93: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15397 ]
      // 96: lload 2
      // 97: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c: iload 4
      // 9e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15398 ]
      // a1: lload 2
      // a2: invokedynamic ý (Ljava/lang/Object;IJJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7: iload 5
      // a9: ifeq f9
      // ac: goto b3
      // af: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // b2: athrow
      // b3: iload 5
      // b5: ifeq f9
      // b8: goto bf
      // bb: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // be: athrow
      // bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15399 ]
      // c2: lload 2
      // c3: invokedynamic F (IJJ)Z bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c8: ifeq ef
      // cb: goto d2
      // ce: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // d1: athrow
      // d2: aload 0
      // d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15400 ]
      // d6: lload 2
      // d7: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // dc: iload 4
      // de: bipush -1
      // df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15401 ]
      // e2: lload 2
      // e3: invokedynamic ý (Ljava/lang/Object;IIJJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e8: istore 4
      // ea: iload 5
      // ec: ifne 85
      // ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15402 ]
      // f2: lload 2
      // f3: lcmp
      // f4: iflt 92
      // f7: iload 4
      // f9: ireturn
   }

   private int _/* $VF was: 4*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 2
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast java/lang/Long
      // 011: invokevirtual java/lang/Long.longValue ()J
      // 014: lstore 3
      // 015: pop
      // 016: getstatic dev/krypton/3_.a J
      // 019: lload 3
      // 01a: lxor
      // 01b: lstore 3
      // 01c: invokestatic dev/krypton/1Z.5 ()I
      // 01f: istore 5
      // 021: iload 2
      // 022: aload 0
      // 023: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15403 ]
      // 026: lload 3
      // 027: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15404 ]
      // 02f: lload 3
      // 030: invokedynamic ý (Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: if_icmpge 09b
      // 038: aload 0
      // 039: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15405 ]
      // 03c: lload 3
      // 03d: lcmp
      // 03e: ifle 0c2
      // 041: iload 5
      // 043: ifeq 0c2
      // 046: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15406 ]
      // 049: lload 3
      // 04a: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: iload 2
      // 050: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15407 ]
      // 053: lload 3
      // 054: invokedynamic ý (Ljava/lang/Object;IJJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15408 ]
      // 05c: lload 3
      // 05d: lcmp
      // 05e: iflt 0a4
      // 061: iload 5
      // 063: ifeq 0a4
      // 066: goto 06d
      // 069: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 06c: athrow
      // 06d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15409 ]
      // 070: lload 3
      // 071: invokedynamic F (IJJ)Z bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: ifne 09b
      // 079: goto 080
      // 07c: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 07f: athrow
      // 080: aload 0
      // 081: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15410 ]
      // 084: lload 3
      // 085: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: iload 2
      // 08b: bipush 1
      // 08c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15411 ]
      // 08f: lload 3
      // 090: invokedynamic ý (Ljava/lang/Object;IIJJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: istore 2
      // 096: iload 5
      // 098: ifne 021
      // 09b: lload 3
      // 09c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15412 ]
      // 09f: lcmp
      // 0a0: ifgt 11c
      // 0a3: iload 2
      // 0a4: aload 0
      // 0a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15413 ]
      // 0a8: lload 3
      // 0a9: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15414 ]
      // 0b1: lload 3
      // 0b2: invokedynamic ý (Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: if_icmpge 11c
      // 0ba: aload 0
      // 0bb: goto 0c2
      // 0be: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c1: athrow
      // 0c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15415 ]
      // 0c5: lload 3
      // 0c6: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: iload 2
      // 0cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15416 ]
      // 0cf: lload 3
      // 0d0: invokedynamic ý (Ljava/lang/Object;IJJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: iload 5
      // 0d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15417 ]
      // 0da: lload 3
      // 0db: lcmp
      // 0dc: iflt 0e4
      // 0df: ifeq 125
      // 0e2: iload 5
      // 0e4: ifeq 125
      // 0e7: goto 0ee
      // 0ea: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ed: athrow
      // 0ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15418 ]
      // 0f1: lload 3
      // 0f2: invokedynamic F (IJJ)Z bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: ifeq 11c
      // 0fa: goto 101
      // 0fd: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 100: athrow
      // 101: aload 0
      // 102: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15419 ]
      // 105: lload 3
      // 106: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: iload 2
      // 10c: bipush 1
      // 10d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15420 ]
      // 110: lload 3
      // 111: invokedynamic ý (Ljava/lang/Object;IIJJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: istore 2
      // 117: iload 5
      // 119: ifne 09b
      // 11c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15421 ]
      // 11f: lload 3
      // 120: lcmp
      // 121: ifle 0fa
      // 124: iload 2
      // 125: ireturn
   }

   private static String _/* $VF was: 7*/(Object[] var0) {
      String var3 = (String)var0[1];
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      long var10001 = (var1 ^ (long)Constants.cl<"c",15422>()) & (long)Constants.cl<"c",15423>();
      int var4 = (int)(var10001 >>> 32);
      int var5 = (int)(var10001 << 32 >>> 56);
      int var6 = (int)(var10001 << 40 >>> 40);
      int var7 = 1Z.0();

      label30: {
         try {
            if (var7 != 0) {
               return var3;
            }

            if (var3 != null) {
               break label30;
            }
         } catch (2Q var9) {
            throw a(var9);
         }

         return (String)Constants.cs<"c",8505>();
      }

      StringBuilder var8 = new StringBuilder();
      IntStream var11 = c<"ý">(c<"ý">(var3, (long)Constants.cl<"c",15424>(), var1), 3_::4, (long)Constants.cl<"c",15425>(), var1);
      c<"F">(var8, (long)Constants.cl<"c",15426>(), var1);
      c<"ý">(var11, var8::appendCodePoint, (long)Constants.cl<"c",15427>(), var1);
      return c<"ý">(var8, (long)Constants.cl<"c",15428>(), var1);
   }

   private static String _/* $VF was: 4*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 1
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/String
      // 11: astore 3
      // 12: pop
      // 13: getstatic dev/krypton/3_.a J
      // 16: lload 1
      // 17: lxor
      // 18: lstore 1
      // 19: invokestatic dev/krypton/1Z.0 ()I
      // 1c: istore 5
      // 1e: aload 3
      // 1f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15429 ]
      // 22: lload 1
      // 23: invokedynamic ý (Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: bipush 0
      // 29: aload 0
      // 2a: bipush 2
      // 2b: aaload
      // 2c: checkcast java/lang/Integer
      // 2f: invokevirtual java/lang/Integer.intValue ()I
      // 32: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15430 ]
      // 35: lload 1
      // 36: invokedynamic F (IIJJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15431 ]
      // 3e: lload 1
      // 3f: invokedynamic F (IIJJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: istore 6
      // 46: iload 6
      // 48: iload 5
      // 4a: ifne 59
      // 4d: ifle b2
      // 50: goto 57
      // 53: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 56: athrow
      // 57: iload 6
      // 59: iload 5
      // 5b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15432 ]
      // 5e: lload 1
      // 5f: lcmp
      // 60: ifle 70
      // 63: ifne ac
      // 66: aload 3
      // 67: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15433 ]
      // 6a: lload 1
      // 6b: invokedynamic ý (Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: if_icmpge b2
      // 73: goto 7a
      // 76: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 79: athrow
      // 7a: aload 3
      // 7b: lload 1
      // 7c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15434 ]
      // 7f: lcmp
      // 80: ifge bf
      // 83: iload 6
      // 85: iload 5
      // 87: ifne b4
      // 8a: goto 91
      // 8d: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 90: athrow
      // 91: bipush 1
      // 92: isub
      // 93: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15435 ]
      // 96: lload 1
      // 97: invokedynamic ý (Ljava/lang/Object;IJJ)C bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15436 ]
      // 9f: lload 1
      // a0: invokedynamic F (CJJ)Z bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a5: goto ac
      // a8: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // ab: athrow
      // ac: ifeq b2
      // af: iinc 6 -1
      // b2: aload 3
      // b3: bipush 0
      // b4: iload 6
      // b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15437 ]
      // b9: lload 1
      // ba: invokedynamic ý (Ljava/lang/Object;IIJJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bf: areturn
   }

   public void _/* $VF was: 8*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      c<"Ï">(this, c<"F">((long)Constants.cl<"c",15438>(), var2), (long)Constants.cl<"c",15439>(), var2);
   }

   private void _/* $VF was: 9*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic dev/krypton/3_.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: invokestatic dev/krypton/1Z.5 ()I
      // 15: istore 4
      // 17: aload 0
      // 18: iload 4
      // 1a: ifeq 38
      // 1d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15440 ]
      // 20: lload 2
      // 21: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/Runnable; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: ifnull 4a
      // 29: goto 30
      // 2c: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2f: athrow
      // 30: aload 0
      // 31: goto 38
      // 34: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 37: athrow
      // 38: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15441 ]
      // 3b: lload 2
      // 3c: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/Runnable; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15442 ]
      // 44: lload 2
      // 45: invokedynamic ý (Ljava/lang/Object;JJ)V bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: return
   }

   public String _/* $VF was: 1*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      return c<"û">(this, (long)Constants.cl<"c",15443>(), var2);
   }

   public void _/* $VF was: 3*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast java/lang/String
      // 011: astore 4
      // 013: pop
      // 014: getstatic dev/krypton/3_.a J
      // 017: lload 2
      // 018: lxor
      // 019: lstore 2
      // 01a: lload 2
      // 01b: dup2
      // 01c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15444 ]
      // 01f: lxor
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15445 ]
      // 023: land
      // 024: lstore 5
      // 026: dup2
      // 027: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15446 ]
      // 02a: lxor
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15447 ]
      // 02e: land
      // 02f: lstore 7
      // 031: pop2
      // 032: invokestatic dev/krypton/1Z.0 ()I
      // 035: istore 9
      // 037: aload 0
      // 038: lload 5
      // 03a: aload 4
      // 03c: bipush 2
      // 03d: anewarray 4
      // 040: dup_x1
      // 041: swap
      // 042: bipush 1
      // 043: swap
      // 044: aastore
      // 045: dup_x2
      // 046: dup_x2
      // 047: pop
      // 048: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 04b: bipush 0
      // 04c: swap
      // 04d: aastore
      // 04e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15448 ]
      // 051: lload 2
      // 052: invokedynamic F (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: lload 7
      // 059: dup2_x1
      // 05a: pop2
      // 05b: aload 0
      // 05c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15449 ]
      // 05f: lload 2
      // 060: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: bipush 3
      // 066: anewarray 4
      // 069: dup_x1
      // 06a: swap
      // 06b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 06e: bipush 2
      // 06f: swap
      // 070: aastore
      // 071: dup_x1
      // 072: swap
      // 073: bipush 1
      // 074: swap
      // 075: aastore
      // 076: dup_x2
      // 077: dup_x2
      // 078: pop
      // 079: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 07c: bipush 0
      // 07d: swap
      // 07e: aastore
      // 07f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15450 ]
      // 082: lload 2
      // 083: invokedynamic F (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15451 ]
      // 08b: lload 2
      // 08c: invokedynamic Ï (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: iload 9
      // 093: aload 0
      // 094: aload 0
      // 095: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15452 ]
      // 098: lload 2
      // 099: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: aload 0
      // 09f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15453 ]
      // 0a2: lload 2
      // 0a3: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15454 ]
      // 0ab: lload 2
      // 0ac: invokedynamic ý (Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15455 ]
      // 0b4: lload 2
      // 0b5: invokedynamic F (IIJJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15456 ]
      // 0bd: lload 2
      // 0be: invokedynamic Ï (Ljava/lang/Object;IJJ)V bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: ifne 185
      // 0c6: aload 0
      // 0c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15457 ]
      // 0ca: lload 2
      // 0cb: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: ifle 16e
      // 0d3: goto 0da
      // 0d6: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d9: athrow
      // 0da: aload 0
      // 0db: iload 9
      // 0dd: ifne 16f
      // 0e0: goto 0e7
      // 0e3: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0e6: athrow
      // 0e7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15458 ]
      // 0ea: lload 2
      // 0eb: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: aload 0
      // 0f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15459 ]
      // 0f4: lload 2
      // 0f5: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15460 ]
      // 0fd: lload 2
      // 0fe: invokedynamic ý (Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: if_icmpge 16e
      // 106: goto 10d
      // 109: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 10c: athrow
      // 10d: aload 0
      // 10e: iload 9
      // 110: lload 2
      // 111: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15461 ]
      // 114: lcmp
      // 115: ifge 17c
      // 118: ifne 16f
      // 11b: goto 122
      // 11e: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 121: athrow
      // 122: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15462 ]
      // 125: lload 2
      // 126: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: aload 0
      // 12c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15463 ]
      // 12f: lload 2
      // 130: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15464 ]
      // 138: lload 2
      // 139: invokedynamic ý (Ljava/lang/Object;IJJ)C bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15465 ]
      // 141: lload 2
      // 142: invokedynamic F (CJJ)Z bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: ifeq 16e
      // 14a: goto 151
      // 14d: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 150: athrow
      // 151: aload 0
      // 152: dup
      // 153: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15466 ]
      // 156: lload 2
      // 157: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: bipush 1
      // 15d: isub
      // 15e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15467 ]
      // 161: lload 2
      // 162: invokedynamic Ï (Ljava/lang/Object;IJJ)V bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167: goto 16e
      // 16a: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 16d: athrow
      // 16e: aload 0
      // 16f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1762 ]
      // 172: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15468 ]
      // 175: lload 2
      // 176: lxor
      // 177: invokedynamic d (IJ)I bsm=dev/krypton/3_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15469 ]
      // 17f: lload 2
      // 180: invokedynamic Ï (Ljava/lang/Object;IJJ)V bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: return
   }

   public int _/* $VF was: 2*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      return c<"û">(this, (long)Constants.cl<"c",15470>(), var2);
   }

   public void _/* $VF was: 2*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      c<"Ï">(this, c<"ý">(c<"û">(this, (long)Constants.cl<"c",15471>(), var2), (long)Constants.cl<"c",15472>(), var2), (long)Constants.cl<"c",15473>(), var2);
      c<"Ï">(this, a<"d">((int)Constants.ci<"c",1763>(), (long)Constants.cl<"c",15474>() ^ var2), (long)Constants.cl<"c",15475>(), var2);
   }

   public boolean _/* $VF was: 0*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      return c<"û">(this, (long)Constants.cl<"c",15476>(), var2);
   }

   public void _/* $VF was: 6*/(Object[] var1) {
      long var2 = (Long)var1[1];
      var2 = a ^ var2;
      long var5 = (var2 ^ (long)Constants.cl<"c",15477>()) & (long)Constants.cl<"c",15478>();
      c<"Ï">(this, (Boolean)var1[0], (long)Constants.cl<"c",15479>(), var2);
      c<"ý">(this, new Object[]{var5}, (long)Constants.cl<"c",15480>(), var2);
   }

   public void _1/* $VF was: 61*/(Object[] var1) {
      long var3 = (Long)var1[1];
      var3 = a ^ var3;
      c<"Ï">(this, (Boolean)var1[0], (long)Constants.cl<"c",15481>(), var3);
   }

   private String _/* $VF was: 3*/(Object[] var1) {
      String var4 = (String)var1[1];
      long var2 = (Long)var1[0];
      var2 = a ^ var2;

      try {
         if (c<"û">(this, (long)Constants.cl<"c",15482>(), var2)) {
            return c<"ý">(
               (String)Constants.cs<"c",8506>(),
               c<"ý">(var4, 0, c<"ý">(var4, (long)Constants.cl<"c",15483>(), var2), (long)Constants.cl<"c",15484>(), var2),
               (long)Constants.cl<"c",15485>(),
               var2
            );
         }
      } catch (2Q var5) {
         throw a(var5);
      }

      return var4;
   }

   public void _/* $VF was: 5*/(Object[] var1) {
      long var3 = (Long)var1[0];
      String var2 = (String)var1[1];
      var3 = a ^ var3;
      int var5 = 1Z.0();

      3_ var10000;
      String var10001;
      label22: {
         label21: {
            try {
               var10000 = this;
               var10001 = var2;
               if (var5 != 0) {
                  break label22;
               }

               if (var2 == null) {
                  break label21;
               }
            } catch (2Q var6) {
               throw a(var6);
            }

            var10001 = var2;
            break label22;
         }

         var10001 = (String)Constants.cs<"c",8507>();
      }

      c<"Ï">(var10000, var10001, (long)Constants.cl<"c",15486>(), var3);
   }

   public void _u/* $VF was: 5u*/(Object[] var1) {
      long var3 = (Long)var1[0];
      var3 = a ^ var3;
      long var5 = (var3 ^ (long)Constants.cl<"c",15487>()) & (long)Constants.cl<"c",15488>();
      c<"Ï">(this, c<"F">(0, (Integer)var1[1], (long)Constants.cl<"c",15489>(), var3), (long)Constants.cl<"c",15490>(), var3);
      c<"ý">(this, new Object[]{var5, c<"û">(this, (long)Constants.cl<"c",15491>(), var3)}, (long)Constants.cl<"c",15492>(), var3);
   }

   public void _/* $VF was: 7*/(Object[] var1) {
      long var3 = (Long)var1[1];
      var3 = a ^ var3;
      c<"Ï">(this, (Runnable)var1[0], (long)Constants.cl<"c",15493>(), var3);
   }

   public void _H/* $VF was: 9H*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = (var2 ^ (long)Constants.cl<"c",15494>()) & (long)Constants.cl<"c",15495>();
      c<"Ï">(this, (String)Constants.cs<"c",8508>(), (long)Constants.cl<"c",15496>(), var2);
      c<"Ï">(this, a<"d">((int)Constants.ci<"c",1764>(), (long)Constants.cl<"c",15497>() ^ var2), (long)Constants.cl<"c",15498>(), var2);
      c<"Ï">(this, a<"d">((int)Constants.ci<"c",1765>(), (long)Constants.cl<"c",15499>() ^ var2), (long)Constants.cl<"c",15500>(), var2);
      c<"Ï">(this, (double)Constants.cd<"c",1583>(), (long)Constants.cl<"c",15501>(), var2);
      c<"ý">(this, new Object[]{var4}, (long)Constants.cl<"c",15502>(), var2);
   }

   private static boolean _/* $VF was: 4*/(int param0, byte param1, int param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: iload 0
      // 01: i2l
      // 02: bipush 32
      // 04: lshl
      // 05: iload 1
      // 06: i2l
      // 07: bipush 56
      // 09: lshl
      // 0a: bipush 32
      // 0c: lushr
      // 0d: lor
      // 0e: iload 2
      // 0f: i2l
      // 10: bipush 40
      // 12: lshl
      // 13: bipush 40
      // 15: lushr
      // 16: lor
      // 17: getstatic dev/krypton/3_.a J
      // 1a: lxor
      // 1b: lstore 4
      // 1d: invokestatic dev/krypton/1Z.0 ()I
      // 20: istore 6
      // 22: iload 3
      // 23: iload 6
      // 25: ifne 44
      // 28: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15503 ]
      // 2b: lload 4
      // 2d: invokedynamic F (IJJ)Z bsm=dev/krypton/3_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: ifne 95
      // 35: goto 3c
      // 38: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3b: athrow
      // 3c: iload 3
      // 3d: goto 44
      // 40: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 43: athrow
      // 44: iload 6
      // 46: iload 1
      // 47: ifle 5b
      // 4a: ifne 92
      // 4d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1766 ]
      // 50: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15504 ]
      // 53: lload 4
      // 55: lxor
      // 56: invokedynamic d (IJ)I bsm=dev/krypton/3_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: if_icmplt 8a
      // 5e: goto 65
      // 61: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 64: athrow
      // 65: iload 3
      // 66: iload 6
      // 68: ifne 92
      // 6b: goto 72
      // 6e: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 71: athrow
      // 72: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1767 ]
      // 75: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 15505 ]
      // 78: lload 4
      // 7a: lxor
      // 7b: invokedynamic d (IJ)I bsm=dev/krypton/3_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: if_icmple 95
      // 83: goto 8a
      // 86: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 89: athrow
      // 8a: bipush 1
      // 8b: goto 92
      // 8e: invokestatic dev/krypton/3_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 91: athrow
      // 92: goto 96
      // 95: bipush 0
      // 96: ireturn
   }

   public static void _/* $VF was: 2*/(String var0) {
      6l = var0;
   }

   public static String _/* $VF was: 0*/() {
      return 6l;
   }

   static {
      a();
      long var11 = a ^ 41592451335049L;
      2("UzSoYb");
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var19 = new long[28];
      int var16 = 0;
      String var17 = "\u0087\u001d\u0084OC*³¼a¦\b}\n¡À?&|É}*ñGé\u0091bú£ÐÙ\u00ad\u0002¤µ\u009e\u008fz\t÷\u0011¥\u009d\u00ad\u0091\u0085o\u001b¶ØÙÍÈ¨\u0080}\u001aàIH\u0017¸L\u0005EúqzhèÄ\u008d\tó\u009bÎöxÍD\u0001\u0007=&xÿ\u001a\r=Ò*NË\u00900\u009a\u009c»/\u0018Üã\u0000ô6p\u0014±yJ4\u0007X\u008b0¥\u0018:µI\u0003.\f6m?ù\n\býõ\u0097Ñ\rê±\r\u001e\u0000\u007fÐ0\u0088®ç\u0019§Ö\u0004þÍXúy#oP\u0019$=\u001cj\u008f\u001fCäÂ¤¸{æIÿ°þ±MN\u001a]%\bexÆ\u009cýz\u0002P\n\u0093_.\u001c>®\u0000¦S\u008eïA\u001e§h®\bÄ";
      int var18 = "\u0087\u001d\u0084OC*³¼a¦\b}\n¡À?&|É}*ñGé\u0091bú£ÐÙ\u00ad\u0002¤µ\u009e\u008fz\t÷\u0011¥\u009d\u00ad\u0091\u0085o\u001b¶ØÙÍÈ¨\u0080}\u001aàIH\u0017¸L\u0005EúqzhèÄ\u008d\tó\u009bÎöxÍD\u0001\u0007=&xÿ\u001a\r=Ò*NË\u00900\u009a\u009c»/\u0018Üã\u0000ô6p\u0014±yJ4\u0007X\u008b0¥\u0018:µI\u0003.\f6m?ù\n\býõ\u0097Ñ\rê±\r\u001e\u0000\u007fÐ0\u0088®ç\u0019§Ö\u0004þÍXúy#oP\u0019$=\u001cj\u008f\u001fCäÂ¤¸{æIÿ°þ±MN\u001a]%\bexÆ\u009cýz\u0002P\n\u0093_.\u001c>®\u0000¦S\u008eïA\u001e§h®\bÄ"
         .length();
      byte var15 = 0;

      label41:
      while (true) {
         int var10001 = var15;
         var15 += 8;
         byte[] var20 = var17.substring(var10001, var15).getBytes("ISO-8859-1");
         long[] var25 = var19;
         var10001 = var16++;
         long var31 = (var20[0] & 255L) << 56
            | (var20[1] & 255L) << 48
            | (var20[2] & 255L) << 40
            | (var20[3] & 255L) << 32
            | (var20[4] & 255L) << 24
            | (var20[5] & 255L) << 16
            | (var20[6] & 255L) << 8
            | var20[7] & 255L;
         byte var34 = -1;

         while (true) {
            long var21 = var31;
            byte[] var23 = var13.doFinal(
               new byte[]{
                  (byte)(var21 >>> 56),
                  (byte)(var21 >>> 48),
                  (byte)(var21 >>> 40),
                  (byte)(var21 >>> 32),
                  (byte)(var21 >>> 24),
                  (byte)(var21 >>> 16),
                  (byte)(var21 >>> 8),
                  (byte)var21
               }
            );
            long var38 = (var23[0] & 255L) << 56
               | (var23[1] & 255L) << 48
               | (var23[2] & 255L) << 40
               | (var23[3] & 255L) << 32
               | (var23[4] & 255L) << 24
               | (var23[5] & 255L) << 16
               | (var23[6] & 255L) << 8
               | var23[7] & 255L;
            switch (var34) {
               case 0:
                  var25[var10001] = var38;
                  if (var15 >= var18) {
                     b = var19;
                     c = new Integer[28];
                     g = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[2];
                     int var3 = 0;
                     String var4 = "6\u0098@41L»\u008e\u00068\u008e2§\u0088åÌ";
                     int var5 = "6\u0098@41L»\u008e\u00068\u008e2§\u0088åÌ".length();
                     byte var2 = 0;

                     do {
                        int var29 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var29, var2).getBytes("ISO-8859-1");
                        var29 = var3++;
                        long var8 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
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
                        var38 = (var10[0] & 255L) << 56
                           | (var10[1] & 255L) << 48
                           | (var10[2] & 255L) << 40
                           | (var10[3] & 255L) << 32
                           | (var10[4] & 255L) << 24
                           | (var10[5] & 255L) << 16
                           | (var10[6] & 255L) << 8
                           | var10[7] & 255L;
                        byte var37 = -1;
                        var6[var29] = var38;
                     } while (var2 < var5);

                     e = var6;
                     f = new Long[2];
                     return;
                  }
                  break;
               default:
                  var25[var10001] = var38;
                  if (var15 < var18) {
                     continue label41;
                  }

                  var17 = "uâã\u008e\u00031Î\u0016\u0013âÈ?Þ½Ì\u000f";
                  var18 = "uâã\u008e\u00031Î\u0016\u0013âÈ?Þ½Ì\u000f".length();
                  var15 = 0;
            }

            byte var28 = var15;
            var15 += 8;
            var20 = var17.substring(var28, var15).getBytes("ISO-8859-1");
            var25 = var19;
            var10001 = var16++;
            var31 = (var20[0] & 255L) << 56
               | (var20[1] & 255L) << 48
               | (var20[2] & 255L) << 40
               | (var20[3] & 255L) << 32
               | (var20[4] & 255L) << 24
               | (var20[5] & 255L) << 16
               | (var20[6] & 255L) << 8
               | var20[7] & 255L;
            var34 = 0;
         }
      }
   }

   private static 2Q a(2Q var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",15506>()) ^ (int)Constants.ci<"c",1768>();
      if (c[var3] == null) {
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
         long var5 = b[var3];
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
         Object[] var9 = (Object[])d.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",8509>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",8510>()),
                  new IvParameterSpec(new byte[8])
               };
               d.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException((String)Constants.cs<"c",8511>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",1769>()) << 24
            | (var10[5] & (int)Constants.ci<"c",1770>()) << 16
            | (var10[6] & (int)Constants.ci<"c",1771>()) << 8
            | var10[7] & (int)Constants.ci<"c",1772>();
         c[var3] = var15;
      }

      return c[var3];
   }

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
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
            (String)Constants.cs<"c",8512>() + (String)Constants.cs<"c",8513>() + var1 + (String)Constants.cs<"c",8514>() + var2.toString(), var5
         );
      }
   }

   private static long b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",15507>()) ^ 7;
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
                  Cipher.getInstance((String)Constants.cs<"c",8515>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",8516>()),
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
            throw new RuntimeException((String)Constants.cs<"c",8517>(), var14);
         }

         long var15 = (var10[0] & (long)Constants.cl<"c",15508>()) << 56
            | (var10[1] & (long)Constants.cl<"c",15509>()) << 48
            | (var10[2] & (long)Constants.cl<"c",15510>()) << 40
            | (var10[3] & (long)Constants.cl<"c",15511>()) << 32
            | (var10[4] & (long)Constants.cl<"c",15512>()) << 24
            | (var10[5] & (long)Constants.cl<"c",15513>()) << 16
            | (var10[6] & (long)Constants.cl<"c",15514>()) << 8
            | var10[7] & (long)Constants.cl<"c",15515>();
         f[var3] = var15;
      }

      return f[var3];
   }

   private static long b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = b(var4, var5);
      MethodHandle var9 = MethodHandles.constant(long.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var9, 0, int.class, long.class));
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
            (String)Constants.cs<"c",8518>() + (String)Constants.cs<"c",8519>() + var1 + (String)Constants.cs<"c",8520>() + var2.toString(), var5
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
               case 0 -> 61;
               case 1 -> 36;
               case 2 -> 40;
               case 3 -> 39;
               case 4 -> 11;
               case 5 -> 17;
               case 6 -> 31;
               case 7 -> 18;
               case 8 -> 50;
               case 9 -> 44;
               case 10 -> 30;
               case 11 -> 43;
               case 12 -> 35;
               case 13 -> 29;
               case 14 -> 14;
               case 15 -> 53;
               case 16 -> 15;
               case 17 -> 55;
               case 18 -> 21;
               case 19 -> 57;
               case 20 -> 12;
               case 21 -> 60;
               case 22 -> 3;
               case 23 -> 49;
               case 24 -> 0;
               case 25 -> 41;
               case 26 -> 34;
               case 27 -> 22;
               case 28 -> 62;
               case 29 -> 26;
               case 30 -> 52;
               case 31 -> 51;
               case 32 -> 47;
               case 33 -> 37;
               case 34 -> 4;
               case 35 -> 27;
               case 36 -> 59;
               case 37 -> 63;
               case 38 -> 9;
               case 39 -> 45;
               case 40 -> 24;
               case 41 -> 58;
               case 42 -> 32;
               case 43 -> 19;
               case 44 -> 25;
               case 45 -> 33;
               case 46 -> 8;
               case 47 -> 13;
               case 48 -> 1;
               case 49 -> 5;
               case 50 -> 10;
               case 51 -> 46;
               case 52 -> 20;
               case 53 -> 38;
               case 54 -> 42;
               case 55 -> 6;
               case 56 -> 7;
               case 57 -> 56;
               case 58 -> 23;
               case 59 -> 2;
               case 60 -> 28;
               case 61 -> 16;
               case 62 -> 48;
               default -> 54;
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
      h[0] = (String)Constants.cs<"c",8521>();
      var10000[1] = (String)Constants.cs<"c",8522>();
      var10000[2] = long.class;
      i[2] = (String)Constants.cs<"c",8523>();
      var10000[3] = (String)Constants.cs<"c",8524>();
      var10000[4] = (String)Constants.cs<"c",8525>();
      var10000[5] = (String)Constants.cs<"c",8526>();
      var10000[6] = (String)Constants.cs<"c",8527>();
      var10000[7] = (String)Constants.cs<"c",8528>();
      var10000[8] = (String)Constants.cs<"c",8529>();
      var10000[9] = (String)Constants.cs<"c",8530>();
      var10000[10] = void.class;
      i[10] = (String)Constants.cs<"c",8531>();
      var10000[11] = (String)Constants.cs<"c",8532>();
      var10000[12] = int.class;
      i[12] = (String)Constants.cs<"c",8533>();
      var10000[13] = (String)Constants.cs<"c",8534>();
      var10000[14] = (String)Constants.cs<"c",8535>();
      var10000[15] = boolean.class;
      i[15] = (String)Constants.cs<"c",8536>();
      var10000[16] = (String)Constants.cs<"c",8537>();
      var10000[17] = (String)Constants.cs<"c",8538>();
      var10000[18] = double.class;
      i[18] = (String)Constants.cs<"c",8539>();
      var10000[19] = (String)Constants.cs<"c",8540>();
      var10000[20] = (String)Constants.cs<"c",8541>();
      var10000[21] = (String)Constants.cs<"c",8542>();
      var10000[22] = (String)Constants.cs<"c",8543>();
      var10000[23] = (String)Constants.cs<"c",8544>();
      var10000[24] = char.class;
      i[24] = (String)Constants.cs<"c",8545>();
      var10000[25] = (String)Constants.cs<"c",8546>();
      var10000[26] = (String)Constants.cs<"c",8547>();
      var10000[27] = (String)Constants.cs<"c",8548>();
      var10000[28] = (String)Constants.cs<"c",8549>();
      var10000[29] = (String)Constants.cs<"c",8550>();
      var10000[30] = (String)Constants.cs<"c",8551>();
      var10000[31] = (String)Constants.cs<"c",8552>();
      var10000[32] = (String)Constants.cs<"c",8553>();
      var10000[33] = (String)Constants.cs<"c",8554>();
      var10000[34] = (String)Constants.cs<"c",8555>();
      var10000[35] = (String)Constants.cs<"c",8556>();
      var10000[36] = (String)Constants.cs<"c",8557>();
      var10000[37] = (String)Constants.cs<"c",8558>();
      var10000[38] = (String)Constants.cs<"c",8559>();
      var10000[39] = (String)Constants.cs<"c",8560>();
      var10000[40] = (String)Constants.cs<"c",8561>();
      var10000[41] = (String)Constants.cs<"c",8562>();
      var10000[42] = (String)Constants.cs<"c",8563>();
      var10000[43] = (String)Constants.cs<"c",8564>();
      var10000[44] = (String)Constants.cs<"c",8565>();
      var10000[45] = (String)Constants.cs<"c",8566>();
      var10000[46] = (String)Constants.cs<"c",8567>();
      var10000[47] = (String)Constants.cs<"c",8568>();
      var10000[48] = (String)Constants.cs<"c",8569>();
      var10000[49] = (String)Constants.cs<"c",8570>();
      var10000[50] = (String)Constants.cs<"c",8571>();
      var10000[51] = (String)Constants.cs<"c",8572>();
      var10000[52] = (String)Constants.cs<"c",8573>();
      var10000[53] = (String)Constants.cs<"c",8574>();
      var10000[54] = (String)Constants.cs<"c",8575>();
      var10000[55] = (String)Constants.cs<"c",8576>();
      var10000[56] = (String)Constants.cs<"c",8577>();
      var10000[57] = (String)Constants.cs<"c",8578>();
      var10000[58] = (String)Constants.cs<"c",8579>();
      var10000[59] = (String)Constants.cs<"c",8580>();
      var10000[60] = (String)Constants.cs<"c",8581>();
      var10000[61] = (String)Constants.cs<"c",8582>();
      var10000[62] = (String)Constants.cs<"c",8583>();
      var10000[63] = (String)Constants.cs<"c",8584>();
      var10000[64] = (String)Constants.cs<"c",8585>();
      var10000[65] = (String)Constants.cs<"c",8586>();
      var10000[66] = (String)Constants.cs<"c",8587>();
      var10000[67] = (String)Constants.cs<"c",8588>();
      var10000[68] = (String)Constants.cs<"c",8589>();
      var10000[69] = (String)Constants.cs<"c",8590>();
      var10000[70] = (String)Constants.cs<"c",8591>();
      var10000[71] = (String)Constants.cs<"c",8592>();
      var10000[72] = (String)Constants.cs<"c",8593>();
      var10000[73] = (String)Constants.cs<"c",8594>();
      var10000[74] = (String)Constants.cs<"c",8595>();
      var10000[75] = (String)Constants.cs<"c",8596>();
      var10000[76] = (String)Constants.cs<"c",8597>();
      var10000[77] = (String)Constants.cs<"c",8598>();
      var10000[78] = (String)Constants.cs<"c",8599>();
      var10000[79] = (String)Constants.cs<"c",8600>();
      var10000[80] = (String)Constants.cs<"c",8601>();
      var10000[81] = (String)Constants.cs<"c",8602>();
      var10000[82] = (String)Constants.cs<"c",8603>();
      var10000[83] = (String)Constants.cs<"c",8604>();
      var10000[84] = (String)Constants.cs<"c",8605>();
      var10000[85] = (String)Constants.cs<"c",8606>();
      var10000[86] = (String)Constants.cs<"c",8607>();
      var10000[87] = (String)Constants.cs<"c",8608>();
      var10000[88] = (String)Constants.cs<"c",8609>();
      var10000[89] = (String)Constants.cs<"c",8610>();
      var10000[90] = (String)Constants.cs<"c",8611>();
      var10000[91] = (String)Constants.cs<"c",8612>();
      var10000[92] = (String)Constants.cs<"c",8613>();
      var10000[93] = (String)Constants.cs<"c",8614>();
      var10000[94] = (String)Constants.cs<"c",8615>();
      var10000[95] = (String)Constants.cs<"c",8616>();
      var10000[96] = (String)Constants.cs<"c",8617>();
      var10000[97] = (String)Constants.cs<"c",8618>();
      var10000[98] = (String)Constants.cs<"c",8619>();
      var10000[99] = (String)Constants.cs<"c",8620>();
      var10000[100] = (String)Constants.cs<"c",8621>();
      var10000[101] = (String)Constants.cs<"c",8622>();
      var10000[102] = (String)Constants.cs<"c",8623>();
      var10000[103] = (String)Constants.cs<"c",8624>();
      var10000[104] = (String)Constants.cs<"c",8625>();
      var10000[105] = (String)Constants.cs<"c",8626>();
      var10000[106] = (String)Constants.cs<"c",8627>();
      var10000[107] = (String)Constants.cs<"c",8628>();
      var10000[108] = (String)Constants.cs<"c",8629>();
      var10000[109] = (String)Constants.cs<"c",8630>();
      var10000[110] = (String)Constants.cs<"c",8631>();
      var10000[111] = (String)Constants.cs<"c",8632>();
      var10000[112] = (String)Constants.cs<"c",8633>();
      var10000[113] = (String)Constants.cs<"c",8634>();
      var10000[114] = (String)Constants.cs<"c",8635>();
      var10000[115] = (String)Constants.cs<"c",8636>();
      var10000[116] = (String)Constants.cs<"c",8637>();
      var10000[117] = (String)Constants.cs<"c",8638>();
      var10000[118] = (String)Constants.cs<"c",8639>();
      var10000[119] = (String)Constants.cs<"c",8640>();
      var10000[120] = (String)Constants.cs<"c",8641>();
      var10000[121] = (String)Constants.cs<"c",8642>();
      var10000[122] = (String)Constants.cs<"c",8643>();
      var10000[123] = (String)Constants.cs<"c",8644>();
      var10000[124] = (String)Constants.cs<"c",8645>();
      var10000[125] = (String)Constants.cs<"c",8646>();
      var10000[126] = (String)Constants.cs<"c",8647>();
      var10000[127] = (String)Constants.cs<"c",8648>();
      var10000[128] = (String)Constants.cs<"c",8649>();
      var10000[129] = (String)Constants.cs<"c",8650>();
      var10000[130] = (String)Constants.cs<"c",8651>();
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

            if (var12.getName().equals((String)Constants.cs<"c",8652>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",8653>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",15516>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",8654>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",15517>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",8655>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",8656>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",8657>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",15518>(), 0L);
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
         if (var8 != 251 && var8 != 207 && var8 != 223 && var8 != 'u') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 253) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'F') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 251) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 207) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 223) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",8658>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",8659>()))
            .append((String)Constants.cs<"c",8660>())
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
            (String)Constants.cs<"c",8661>() + (String)Constants.cs<"c",8662>() + var1 + (String)Constants.cs<"c",8663>() + var2.toString(), var5
         );
      }
   }
}
