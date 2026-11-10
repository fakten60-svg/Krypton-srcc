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
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class 4 {
   private static final String 1;
   private static final 3e 6;
   private static final Map 9;
   private static final Set 0;
   private static 9s 8;
   private static volatile boolean 3;
   private static final ExecutorService 2;
   private static String 5;
   private static final long a = dev.krypton.d.a(-5829725040498500415L, 7104663587865956425L, MethodHandles.lookup().lookupClass()).a(68022576844942L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;
   private static final Object[] h = new Object[121];
   private static final String[] i = new String[121];

   private _/* $VF was: 4*/() {
   }

   public static void _/* $VF was: 0*/(Object[] var0) {
      long var1 = (Long)var0[0];
      String[] var3 = (String[])var0[1];
      var1 = a ^ var1;
      long var4 = (var1 ^ (long)Constants.cl<"c",18884>()) & (long)Constants.cl<"c",18885>();
      String[] var7 = var3;
      String var10000 = 4();
      int var8 = var3.length;
      String var6 = var10000;
      int var9 = 0;

      while (var9 < var8) {
         String var10 = var7[var9];
         c<"W">(new Object[]{var4, c<"t">(var10, (long)Constants.cl<"c",18886>(), var1)}, (long)Constants.cl<"c",18887>(), var1);
         var9++;
         if (var6 != null) {
            break;
         }
      }
   }

   private static void _/* $VF was: 9*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.code.cfg.ExceptionRangeCFG.isCircular()" because "range" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.graphToStatement(DomHelper.java:84)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:203)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/String
      // 11: astore 1
      // 12: pop
      // 13: getstatic dev/krypton/4.a J
      // 16: lload 2
      // 17: lxor
      // 18: lstore 2
      // 19: lload 2
      // 1a: dup2
      // 1b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18888 ]
      // 1e: lxor
      // 1f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18889 ]
      // 22: land
      // 23: dup2
      // 24: bipush 32
      // 26: lushr
      // 27: lstore 4
      // 29: dup2
      // 2a: bipush 32
      // 2c: lshl
      // 2d: bipush 32
      // 2f: lushr
      // 30: l2i
      // 31: istore 6
      // 33: pop2
      // 34: pop2
      // 35: invokestatic dev/krypton/4.4 ()Ljava/lang/String;
      // 38: astore 7
      // 3a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18890 ]
      // 3d: lload 2
      // 3e: invokedynamic N (JJ)Z bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: aload 7
      // 45: ifnonnull 63
      // 48: ifne c0
      // 4b: goto 52
      // 4e: invokestatic dev/krypton/4.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 51: athrow
      // 52: aload 1
      // 53: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18891 ]
      // 56: lload 2
      // 57: invokedynamic t (Ljava/lang/Object;JJ)Z bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: goto 63
      // 5f: invokestatic dev/krypton/4.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 62: athrow
      // 63: aload 7
      // 65: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18892 ]
      // 68: lload 2
      // 69: lcmp
      // 6a: iflt 96
      // 6d: ifnonnull 94
      // 70: ifne c0
      // 73: goto 7a
      // 76: invokestatic dev/krypton/4.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 79: athrow
      // 7a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18893 ]
      // 7d: lload 2
      // 7e: invokedynamic N (JJ)Ljava/util/Map; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: aload 1
      // 84: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18894 ]
      // 87: lload 2
      // 88: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: goto 94
      // 90: invokestatic dev/krypton/4.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 93: athrow
      // 94: aload 7
      // 96: ifnonnull bd
      // 99: ifne c0
      // 9c: goto a3
      // 9f: invokestatic dev/krypton/4.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // a2: athrow
      // a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18895 ]
      // a6: lload 2
      // a7: invokedynamic N (JJ)Ljava/util/Set; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ac: aload 1
      // ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18896 ]
      // b0: lload 2
      // b1: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b6: goto bd
      // b9: invokestatic dev/krypton/4.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // bc: athrow
      // bd: ifne c1
      // c0: return
      // c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18897 ]
      // c4: lload 2
      // c5: invokedynamic N (JJ)Ljava/util/concurrent/ExecutorService; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ca: lload 4
      // cc: aload 1
      // cd: iload 6
      // cf: invokedynamic run (JLjava/lang/String;I)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, dev/krypton/4.5 (JLjava/lang/String;I)V, ()V ]
      // d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18898 ]
      // d7: lload 2
      // d8: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // dd: return
   }

   public static boolean _/* $VF was: 8*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 1
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast java/lang/String
      // 11: astore 3
      // 12: pop
      // 13: getstatic dev/krypton/4.a J
      // 16: lload 1
      // 17: lxor
      // 18: lstore 1
      // 19: lload 1
      // 1a: dup2
      // 1b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18899 ]
      // 1e: lxor
      // 1f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18900 ]
      // 22: land
      // 23: lstore 4
      // 25: pop2
      // 26: invokestatic dev/krypton/4.4 ()Ljava/lang/String;
      // 29: astore 6
      // 2b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18901 ]
      // 2e: lload 1
      // 2f: invokedynamic N (JJ)Ljava/util/Map; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: aload 3
      // 35: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18902 ]
      // 38: lload 1
      // 39: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: checkcast dev/krypton/3e
      // 41: astore 7
      // 43: aload 7
      // 45: aload 6
      // 47: ifnonnull 7a
      // 4a: ifnonnull 78
      // 4d: goto 54
      // 50: invokestatic dev/krypton/4.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 53: athrow
      // 54: lload 4
      // 56: aload 3
      // 57: bipush 2
      // 58: anewarray 4
      // 5b: dup_x1
      // 5c: swap
      // 5d: bipush 1
      // 5e: swap
      // 5f: aastore
      // 60: dup_x2
      // 61: dup_x2
      // 62: pop
      // 63: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 66: bipush 0
      // 67: swap
      // 68: aastore
      // 69: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18903 ]
      // 6c: lload 1
      // 6d: invokedynamic W (Ljava/lang/Object;JJ)V bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: bipush 0
      // 73: ireturn
      // 74: invokestatic dev/krypton/4.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 77: athrow
      // 78: aload 7
      // 7a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18904 ]
      // 7d: lload 1
      // 7e: invokedynamic N (JJ)Ldev/krypton/3e; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: if_acmpeq 8e
      // 86: bipush 1
      // 87: goto 8f
      // 8a: invokestatic dev/krypton/4.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 8d: athrow
      // 8e: bipush 0
      // 8f: ireturn
   }

   public static void _/* $VF was: 7*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 5
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast java/lang/String
      // 011: astore 4
      // 013: dup
      // 014: bipush 2
      // 015: aaload
      // 016: checkcast java/lang/Double
      // 019: invokevirtual java/lang/Double.doubleValue ()D
      // 01c: dstore 7
      // 01e: dup
      // 01f: bipush 3
      // 020: aaload
      // 021: checkcast java/lang/Double
      // 024: invokevirtual java/lang/Double.doubleValue ()D
      // 027: dstore 9
      // 029: dup
      // 02a: bipush 4
      // 02b: aaload
      // 02c: checkcast dev/krypton/2l
      // 02f: astore 1
      // 030: dup
      // 031: bipush 1
      // 032: aaload
      // 033: checkcast java/lang/Double
      // 036: invokevirtual java/lang/Double.doubleValue ()D
      // 039: dstore 5
      // 03b: pop
      // 03c: getstatic dev/krypton/4.a J
      // 03f: lload 2
      // 040: lxor
      // 041: lstore 2
      // 042: lload 2
      // 043: dup2
      // 044: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18905 ]
      // 047: lxor
      // 048: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18906 ]
      // 04b: land
      // 04c: lstore 11
      // 04e: dup2
      // 04f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18907 ]
      // 052: lxor
      // 053: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18908 ]
      // 056: land
      // 057: lstore 13
      // 059: dup2
      // 05a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18909 ]
      // 05d: lxor
      // 05e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18910 ]
      // 061: land
      // 062: lstore 15
      // 064: dup2
      // 065: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18911 ]
      // 068: lxor
      // 069: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18912 ]
      // 06c: land
      // 06d: lstore 17
      // 06f: dup2
      // 070: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18913 ]
      // 073: lxor
      // 074: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18914 ]
      // 077: land
      // 078: lstore 19
      // 07a: dup2
      // 07b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18915 ]
      // 07e: lxor
      // 07f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18916 ]
      // 082: land
      // 083: lstore 21
      // 085: dup2
      // 086: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18917 ]
      // 089: lxor
      // 08a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18918 ]
      // 08d: land
      // 08e: lstore 23
      // 090: dup2
      // 091: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18919 ]
      // 094: lxor
      // 095: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18920 ]
      // 098: land
      // 099: lstore 25
      // 09b: dup2
      // 09c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18921 ]
      // 09f: lxor
      // 0a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18922 ]
      // 0a3: land
      // 0a4: lstore 27
      // 0a6: dup2
      // 0a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18923 ]
      // 0aa: lxor
      // 0ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18924 ]
      // 0ae: land
      // 0af: lstore 29
      // 0b1: dup2
      // 0b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18925 ]
      // 0b5: lxor
      // 0b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18926 ]
      // 0b9: land
      // 0ba: lstore 31
      // 0bc: dup2
      // 0bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18927 ]
      // 0c0: lxor
      // 0c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18928 ]
      // 0c4: land
      // 0c5: lstore 33
      // 0c7: dup2
      // 0c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18929 ]
      // 0cb: lxor
      // 0cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18930 ]
      // 0cf: land
      // 0d0: lstore 35
      // 0d2: dup2
      // 0d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18931 ]
      // 0d6: lxor
      // 0d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18932 ]
      // 0da: land
      // 0db: lstore 37
      // 0dd: dup2
      // 0de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18933 ]
      // 0e1: lxor
      // 0e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18934 ]
      // 0e5: land
      // 0e6: lstore 39
      // 0e8: pop2
      // 0e9: invokestatic dev/krypton/4.4 ()Ljava/lang/String;
      // 0ec: astore 41
      // 0ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18935 ]
      // 0f1: lload 2
      // 0f2: invokedynamic N (JJ)Ljava/util/Map; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: aload 4
      // 0f9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18936 ]
      // 0fc: lload 2
      // 0fd: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: checkcast dev/krypton/3e
      // 105: astore 42
      // 107: aload 42
      // 109: aload 41
      // 10b: ifnonnull 13e
      // 10e: ifnonnull 13c
      // 111: goto 118
      // 114: invokestatic dev/krypton/4.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 117: athrow
      // 118: lload 39
      // 11a: aload 4
      // 11c: bipush 2
      // 11d: anewarray 4
      // 120: dup_x1
      // 121: swap
      // 122: bipush 1
      // 123: swap
      // 124: aastore
      // 125: dup_x2
      // 126: dup_x2
      // 127: pop
      // 128: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 12b: bipush 0
      // 12c: swap
      // 12d: aastore
      // 12e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18937 ]
      // 131: lload 2
      // 132: invokedynamic W (Ljava/lang/Object;JJ)V bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: return
      // 138: invokestatic dev/krypton/4.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 13b: athrow
      // 13c: aload 42
      // 13e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18938 ]
      // 141: lload 2
      // 142: invokedynamic N (JJ)Ldev/krypton/3e; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: if_acmpeq 1a9
      // 14a: dload 9
      // 14c: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1864 ]
      // 14f: dcmpg
      // 150: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18939 ]
      // 153: lload 2
      // 154: lcmp
      // 155: iflt 17f
      // 158: aload 41
      // 15a: ifnonnull 17f
      // 15d: goto 164
      // 160: invokestatic dev/krypton/4.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 163: athrow
      // 164: ifle 1a9
      // 167: goto 16e
      // 16a: invokestatic dev/krypton/4.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 16d: athrow
      // 16e: aload 1
      // 16f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18940 ]
      // 172: lload 2
      // 173: invokedynamic Ö (Ljava/lang/Object;JJ)I bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: goto 17f
      // 17b: invokestatic dev/krypton/4.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 17e: athrow
      // 17f: aload 41
      // 181: ifnonnull 1a6
      // 184: ifle 1a9
      // 187: goto 18e
      // 18a: invokestatic dev/krypton/4.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 18d: athrow
      // 18e: dload 5
      // 190: dload 7
      // 192: dadd
      // 193: dload 9
      // 195: dadd
      // 196: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18941 ]
      // 199: lload 2
      // 19a: invokedynamic W (DJJ)Z bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: goto 1a6
      // 1a2: invokestatic dev/krypton/4.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 1a5: athrow
      // 1a6: ifne 1aa
      // 1a9: return
      // 1aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18942 ]
      // 1ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18943 ]
      // 1b0: lload 2
      // 1b1: lcmp
      // 1b2: iflt 282
      // 1b5: lload 2
      // 1b6: invokedynamic N (JJ)Ldev/krypton/2z; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bb: lload 19
      // 1bd: dload 5
      // 1bf: dload 7
      // 1c1: dload 5
      // 1c3: dload 9
      // 1c5: dadd
      // 1c6: dload 7
      // 1c8: dload 9
      // 1ca: dadd
      // 1cb: bipush 5
      // 1cc: anewarray 4
      // 1cf: dup_x2
      // 1d0: dup_x2
      // 1d1: pop
      // 1d2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1d5: bipush 4
      // 1d6: swap
      // 1d7: aastore
      // 1d8: dup_x2
      // 1d9: dup_x2
      // 1da: pop
      // 1db: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1de: bipush 3
      // 1df: swap
      // 1e0: aastore
      // 1e1: dup_x2
      // 1e2: dup_x2
      // 1e3: pop
      // 1e4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1e7: bipush 2
      // 1e8: swap
      // 1e9: aastore
      // 1ea: dup_x2
      // 1eb: dup_x2
      // 1ec: pop
      // 1ed: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1f0: bipush 1
      // 1f1: swap
      // 1f2: aastore
      // 1f3: dup_x2
      // 1f4: dup_x2
      // 1f5: pop
      // 1f6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1f9: bipush 0
      // 1fa: swap
      // 1fb: aastore
      // 1fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18944 ]
      // 1ff: lload 2
      // 200: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 205: aload 41
      // 207: ifnonnull 27f
      // 20a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18945 ]
      // 20d: lload 2
      // 20e: lload 2
      // 20f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18946 ]
      // 212: lcmp
      // 213: ifgt 262
      // 216: invokedynamic N (JJ)Ldev/krypton/9s; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21b: ifnonnull 25e
      // 21e: goto 225
      // 221: invokestatic dev/krypton/4.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 224: athrow
      // 225: new dev/krypton/9s
      // 228: dup
      // 229: lload 13
      // 22b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18947 ]
      // 22e: lload 2
      // 22f: invokedynamic N (JJ)Lcom/mojang/blaze3d/vertex/VertexFormat; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 234: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18948 ]
      // 237: lload 2
      // 238: invokedynamic N (JJ)Lcom/mojang/blaze3d/vertex/VertexFormat$class_5596; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23d: bipush 4
      // 23e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2118 ]
      // 241: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18949 ]
      // 244: lload 2
      // 245: lxor
      // 246: invokedynamic d (IJ)I bsm=dev/krypton/4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24b: invokespecial dev/krypton/9s.<init> (JLcom/mojang/blaze3d/vertex/VertexFormat;Lcom/mojang/blaze3d/vertex/VertexFormat$class_5596;II)V
      // 24e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18950 ]
      // 251: lload 2
      // 252: invokedynamic Ô (Ldev/krypton/9s;JJ)V bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 257: goto 25e
      // 25a: invokestatic dev/krypton/4.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 25d: athrow
      // 25e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18951 ]
      // 261: lload 2
      // 262: invokedynamic N (JJ)Ldev/krypton/9s; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 267: lload 29
      // 269: bipush 1
      // 26a: anewarray 4
      // 26d: dup_x2
      // 26e: dup_x2
      // 26f: pop
      // 270: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 273: bipush 0
      // 274: swap
      // 275: aastore
      // 276: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18952 ]
      // 279: lload 2
      // 27a: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18953 ]
      // 282: lload 2
      // 283: invokedynamic N (JJ)Ldev/krypton/9s; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 288: dload 5
      // 28a: dload 7
      // 28c: lload 23
      // 28e: bipush 3
      // 28f: anewarray 4
      // 292: dup_x2
      // 293: dup_x2
      // 294: pop
      // 295: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 298: bipush 2
      // 299: swap
      // 29a: aastore
      // 29b: dup_x2
      // 29c: dup_x2
      // 29d: pop
      // 29e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2a1: bipush 1
      // 2a2: swap
      // 2a3: aastore
      // 2a4: dup_x2
      // 2a5: dup_x2
      // 2a6: pop
      // 2a7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2aa: bipush 0
      // 2ab: swap
      // 2ac: aastore
      // 2ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18954 ]
      // 2b0: lload 2
      // 2b1: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b6: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1865 ]
      // 2b9: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1866 ]
      // 2bc: lload 23
      // 2be: bipush 3
      // 2bf: anewarray 4
      // 2c2: dup_x2
      // 2c3: dup_x2
      // 2c4: pop
      // 2c5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2c8: bipush 2
      // 2c9: swap
      // 2ca: aastore
      // 2cb: dup_x2
      // 2cc: dup_x2
      // 2cd: pop
      // 2ce: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2d1: bipush 1
      // 2d2: swap
      // 2d3: aastore
      // 2d4: dup_x2
      // 2d5: dup_x2
      // 2d6: pop
      // 2d7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2da: bipush 0
      // 2db: swap
      // 2dc: aastore
      // 2dd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18955 ]
      // 2e0: lload 2
      // 2e1: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e6: aload 1
      // 2e7: lload 31
      // 2e9: bipush 2
      // 2ea: anewarray 4
      // 2ed: dup_x2
      // 2ee: dup_x2
      // 2ef: pop
      // 2f0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2f3: bipush 1
      // 2f4: swap
      // 2f5: aastore
      // 2f6: dup_x1
      // 2f7: swap
      // 2f8: bipush 0
      // 2f9: swap
      // 2fa: aastore
      // 2fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18956 ]
      // 2fe: lload 2
      // 2ff: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 304: lload 11
      // 306: bipush 1
      // 307: anewarray 4
      // 30a: dup_x2
      // 30b: dup_x2
      // 30c: pop
      // 30d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 310: bipush 0
      // 311: swap
      // 312: aastore
      // 313: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18957 ]
      // 316: lload 2
      // 317: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31c: istore 43
      // 31e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18958 ]
      // 321: lload 2
      // 322: invokedynamic N (JJ)Ldev/krypton/9s; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 327: dload 5
      // 329: dload 7
      // 32b: dload 9
      // 32d: dadd
      // 32e: lload 23
      // 330: bipush 3
      // 331: anewarray 4
      // 334: dup_x2
      // 335: dup_x2
      // 336: pop
      // 337: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 33a: bipush 2
      // 33b: swap
      // 33c: aastore
      // 33d: dup_x2
      // 33e: dup_x2
      // 33f: pop
      // 340: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 343: bipush 1
      // 344: swap
      // 345: aastore
      // 346: dup_x2
      // 347: dup_x2
      // 348: pop
      // 349: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 34c: bipush 0
      // 34d: swap
      // 34e: aastore
      // 34f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18959 ]
      // 352: lload 2
      // 353: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 358: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1867 ]
      // 35b: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1868 ]
      // 35e: lload 23
      // 360: bipush 3
      // 361: anewarray 4
      // 364: dup_x2
      // 365: dup_x2
      // 366: pop
      // 367: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 36a: bipush 2
      // 36b: swap
      // 36c: aastore
      // 36d: dup_x2
      // 36e: dup_x2
      // 36f: pop
      // 370: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 373: bipush 1
      // 374: swap
      // 375: aastore
      // 376: dup_x2
      // 377: dup_x2
      // 378: pop
      // 379: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 37c: bipush 0
      // 37d: swap
      // 37e: aastore
      // 37f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18960 ]
      // 382: lload 2
      // 383: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 388: aload 1
      // 389: lload 31
      // 38b: bipush 2
      // 38c: anewarray 4
      // 38f: dup_x2
      // 390: dup_x2
      // 391: pop
      // 392: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 395: bipush 1
      // 396: swap
      // 397: aastore
      // 398: dup_x1
      // 399: swap
      // 39a: bipush 0
      // 39b: swap
      // 39c: aastore
      // 39d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18961 ]
      // 3a0: lload 2
      // 3a1: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a6: lload 11
      // 3a8: bipush 1
      // 3a9: anewarray 4
      // 3ac: dup_x2
      // 3ad: dup_x2
      // 3ae: pop
      // 3af: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3b2: bipush 0
      // 3b3: swap
      // 3b4: aastore
      // 3b5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18962 ]
      // 3b8: lload 2
      // 3b9: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3be: istore 44
      // 3c0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18963 ]
      // 3c3: lload 2
      // 3c4: invokedynamic N (JJ)Ldev/krypton/9s; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c9: dload 5
      // 3cb: dload 9
      // 3cd: dadd
      // 3ce: dload 7
      // 3d0: dload 9
      // 3d2: dadd
      // 3d3: lload 23
      // 3d5: bipush 3
      // 3d6: anewarray 4
      // 3d9: dup_x2
      // 3da: dup_x2
      // 3db: pop
      // 3dc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3df: bipush 2
      // 3e0: swap
      // 3e1: aastore
      // 3e2: dup_x2
      // 3e3: dup_x2
      // 3e4: pop
      // 3e5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3e8: bipush 1
      // 3e9: swap
      // 3ea: aastore
      // 3eb: dup_x2
      // 3ec: dup_x2
      // 3ed: pop
      // 3ee: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3f1: bipush 0
      // 3f2: swap
      // 3f3: aastore
      // 3f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18964 ]
      // 3f7: lload 2
      // 3f8: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fd: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1869 ]
      // 400: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1870 ]
      // 403: lload 23
      // 405: bipush 3
      // 406: anewarray 4
      // 409: dup_x2
      // 40a: dup_x2
      // 40b: pop
      // 40c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 40f: bipush 2
      // 410: swap
      // 411: aastore
      // 412: dup_x2
      // 413: dup_x2
      // 414: pop
      // 415: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 418: bipush 1
      // 419: swap
      // 41a: aastore
      // 41b: dup_x2
      // 41c: dup_x2
      // 41d: pop
      // 41e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 421: bipush 0
      // 422: swap
      // 423: aastore
      // 424: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18965 ]
      // 427: lload 2
      // 428: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42d: aload 1
      // 42e: lload 31
      // 430: bipush 2
      // 431: anewarray 4
      // 434: dup_x2
      // 435: dup_x2
      // 436: pop
      // 437: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 43a: bipush 1
      // 43b: swap
      // 43c: aastore
      // 43d: dup_x1
      // 43e: swap
      // 43f: bipush 0
      // 440: swap
      // 441: aastore
      // 442: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18966 ]
      // 445: lload 2
      // 446: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44b: lload 11
      // 44d: bipush 1
      // 44e: anewarray 4
      // 451: dup_x2
      // 452: dup_x2
      // 453: pop
      // 454: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 457: bipush 0
      // 458: swap
      // 459: aastore
      // 45a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18967 ]
      // 45d: lload 2
      // 45e: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 463: istore 45
      // 465: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18968 ]
      // 468: lload 2
      // 469: invokedynamic N (JJ)Ldev/krypton/9s; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46e: dload 5
      // 470: dload 9
      // 472: dadd
      // 473: dload 7
      // 475: lload 23
      // 477: bipush 3
      // 478: anewarray 4
      // 47b: dup_x2
      // 47c: dup_x2
      // 47d: pop
      // 47e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 481: bipush 2
      // 482: swap
      // 483: aastore
      // 484: dup_x2
      // 485: dup_x2
      // 486: pop
      // 487: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 48a: bipush 1
      // 48b: swap
      // 48c: aastore
      // 48d: dup_x2
      // 48e: dup_x2
      // 48f: pop
      // 490: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 493: bipush 0
      // 494: swap
      // 495: aastore
      // 496: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18969 ]
      // 499: lload 2
      // 49a: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49f: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1871 ]
      // 4a2: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1872 ]
      // 4a5: lload 23
      // 4a7: bipush 3
      // 4a8: anewarray 4
      // 4ab: dup_x2
      // 4ac: dup_x2
      // 4ad: pop
      // 4ae: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4b1: bipush 2
      // 4b2: swap
      // 4b3: aastore
      // 4b4: dup_x2
      // 4b5: dup_x2
      // 4b6: pop
      // 4b7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4ba: bipush 1
      // 4bb: swap
      // 4bc: aastore
      // 4bd: dup_x2
      // 4be: dup_x2
      // 4bf: pop
      // 4c0: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4c3: bipush 0
      // 4c4: swap
      // 4c5: aastore
      // 4c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18970 ]
      // 4c9: lload 2
      // 4ca: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4cf: aload 1
      // 4d0: lload 31
      // 4d2: bipush 2
      // 4d3: anewarray 4
      // 4d6: dup_x2
      // 4d7: dup_x2
      // 4d8: pop
      // 4d9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4dc: bipush 1
      // 4dd: swap
      // 4de: aastore
      // 4df: dup_x1
      // 4e0: swap
      // 4e1: bipush 0
      // 4e2: swap
      // 4e3: aastore
      // 4e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18971 ]
      // 4e7: lload 2
      // 4e8: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ed: lload 11
      // 4ef: bipush 1
      // 4f0: anewarray 4
      // 4f3: dup_x2
      // 4f4: dup_x2
      // 4f5: pop
      // 4f6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4f9: bipush 0
      // 4fa: swap
      // 4fb: aastore
      // 4fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18972 ]
      // 4ff: lload 2
      // 500: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 505: istore 46
      // 507: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18973 ]
      // 50a: lload 2
      // 50b: invokedynamic N (JJ)Ldev/krypton/9s; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 510: iload 43
      // 512: iload 44
      // 514: iload 45
      // 516: lload 33
      // 518: iload 46
      // 51a: bipush 5
      // 51b: anewarray 4
      // 51e: dup_x1
      // 51f: swap
      // 520: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 523: bipush 4
      // 524: swap
      // 525: aastore
      // 526: dup_x2
      // 527: dup_x2
      // 528: pop
      // 529: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 52c: bipush 3
      // 52d: swap
      // 52e: aastore
      // 52f: dup_x1
      // 530: swap
      // 531: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 534: bipush 2
      // 535: swap
      // 536: aastore
      // 537: dup_x1
      // 538: swap
      // 539: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 53c: bipush 1
      // 53d: swap
      // 53e: aastore
      // 53f: dup_x1
      // 540: swap
      // 541: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 544: bipush 0
      // 545: swap
      // 546: aastore
      // 547: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18974 ]
      // 54a: lload 2
      // 54b: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 550: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18975 ]
      // 553: lload 2
      // 554: invokedynamic N (JJ)Ldev/krypton/9s; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 559: lload 15
      // 55b: bipush 1
      // 55c: anewarray 4
      // 55f: dup_x2
      // 560: dup_x2
      // 561: pop
      // 562: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 565: bipush 0
      // 566: swap
      // 567: aastore
      // 568: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18976 ]
      // 56b: lload 2
      // 56c: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 571: lload 17
      // 573: bipush 1
      // 574: anewarray 4
      // 577: dup_x2
      // 578: dup_x2
      // 579: pop
      // 57a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 57d: bipush 0
      // 57e: swap
      // 57f: aastore
      // 580: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18977 ]
      // 583: lload 2
      // 584: invokedynamic W (Ljava/lang/Object;JJ)Ldev/krypton/4k; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 589: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18978 ]
      // 58c: lload 2
      // 58d: invokedynamic W (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 592: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18979 ]
      // 595: lload 2
      // 596: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_276; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59b: lload 35
      // 59d: dup2_x1
      // 59e: pop2
      // 59f: bipush 2
      // 5a0: anewarray 4
      // 5a3: dup_x1
      // 5a4: swap
      // 5a5: bipush 1
      // 5a6: swap
      // 5a7: aastore
      // 5a8: dup_x2
      // 5a9: dup_x2
      // 5aa: pop
      // 5ab: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5ae: bipush 0
      // 5af: swap
      // 5b0: aastore
      // 5b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18980 ]
      // 5b4: lload 2
      // 5b5: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/4k; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ba: lload 21
      // 5bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18981 ]
      // 5bf: lload 2
      // 5c0: invokedynamic N (JJ)Lcom/mojang/blaze3d/pipeline/RenderPipeline; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c5: bipush 2
      // 5c6: anewarray 4
      // 5c9: dup_x1
      // 5ca: swap
      // 5cb: bipush 1
      // 5cc: swap
      // 5cd: aastore
      // 5ce: dup_x2
      // 5cf: dup_x2
      // 5d0: pop
      // 5d1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5d4: bipush 0
      // 5d5: swap
      // 5d6: aastore
      // 5d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18982 ]
      // 5da: lload 2
      // 5db: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/4k; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e0: lload 37
      // 5e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18983 ]
      // 5e5: lload 2
      // 5e6: invokedynamic N (JJ)Ldev/krypton/9s; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5eb: bipush 2
      // 5ec: anewarray 4
      // 5ef: dup_x1
      // 5f0: swap
      // 5f1: bipush 1
      // 5f2: swap
      // 5f3: aastore
      // 5f4: dup_x2
      // 5f5: dup_x2
      // 5f6: pop
      // 5f7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5fa: bipush 0
      // 5fb: swap
      // 5fc: aastore
      // 5fd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18984 ]
      // 600: lload 2
      // 601: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/4k; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 606: lload 27
      // 608: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2119 ]
      // 60b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18985 ]
      // 60e: lload 2
      // 60f: lxor
      // 610: invokedynamic w (IJ)Ljava/lang/String; bsm=dev/krypton/4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 615: aload 42
      // 617: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18986 ]
      // 61a: lload 2
      // 61b: invokedynamic Ö (Ljava/lang/Object;JJ)Ldev/krypton/1S; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 620: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18987 ]
      // 623: lload 2
      // 624: invokedynamic t (Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/textures/GpuTextureView; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 629: aload 42
      // 62b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18988 ]
      // 62e: lload 2
      // 62f: invokedynamic Ö (Ljava/lang/Object;JJ)Ldev/krypton/1S; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 634: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18989 ]
      // 637: lload 2
      // 638: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_12137; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63d: bipush 4
      // 63e: anewarray 4
      // 641: dup_x1
      // 642: swap
      // 643: bipush 3
      // 644: swap
      // 645: aastore
      // 646: dup_x1
      // 647: swap
      // 648: bipush 2
      // 649: swap
      // 64a: aastore
      // 64b: dup_x1
      // 64c: swap
      // 64d: bipush 1
      // 64e: swap
      // 64f: aastore
      // 650: dup_x2
      // 651: dup_x2
      // 652: pop
      // 653: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 656: bipush 0
      // 657: swap
      // 658: aastore
      // 659: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18990 ]
      // 65c: lload 2
      // 65d: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/4k; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 662: lload 25
      // 664: bipush 1
      // 665: anewarray 4
      // 668: dup_x2
      // 669: dup_x2
      // 66a: pop
      // 66b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 66e: bipush 0
      // 66f: swap
      // 670: aastore
      // 671: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18991 ]
      // 674: lload 2
      // 675: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67a: return
   }

   public static void _/* $VF was: 8*/(Object[] param0) {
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
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 1
      // 0b: pop
      // 0c: getstatic dev/krypton/4.a J
      // 0f: lload 1
      // 10: lxor
      // 11: lstore 1
      // 12: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2120 ]
      // 15: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18992 ]
      // 18: lload 1
      // 19: lxor
      // 1a: invokedynamic d (IJ)I bsm=dev/krypton/4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18993 ]
      // 22: lload 1
      // 23: invokedynamic Ô (ZJJ)V bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18994 ]
      // 2b: lload 1
      // 2c: invokedynamic N (JJ)Ljava/util/concurrent/ExecutorService; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18995 ]
      // 34: lload 1
      // 35: invokedynamic t (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: pop
      // 3b: invokestatic dev/krypton/4.4 ()Ljava/lang/String;
      // 3e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18996 ]
      // 41: lload 1
      // 42: invokedynamic N (JJ)Ljava/util/Map; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18997 ]
      // 4a: lload 1
      // 4b: invokedynamic t (Ljava/lang/Object;JJ)Ljava/util/Collection; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18998 ]
      // 53: lload 1
      // 54: invokedynamic t (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: astore 4
      // 5b: astore 3
      // 5c: aload 4
      // 5e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 18999 ]
      // 61: lload 1
      // 62: invokedynamic t (Ljava/lang/Object;JJ)Z bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: ifeq bd
      // 6a: aload 4
      // 6c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19000 ]
      // 6f: lload 1
      // 70: invokedynamic t (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: checkcast dev/krypton/3e
      // 78: astore 5
      // 7a: aload 3
      // 7b: ifnonnull e9
      // 7e: aload 5
      // 80: aload 3
      // 81: ifnonnull a7
      // 84: goto 8b
      // 87: invokestatic dev/krypton/4.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 8a: athrow
      // 8b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19001 ]
      // 8e: lload 1
      // 8f: invokedynamic Ö (Ljava/lang/Object;JJ)Ldev/krypton/1S; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94: ifnull b9
      // 97: goto 9e
      // 9a: invokestatic dev/krypton/4.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 9d: athrow
      // 9e: aload 5
      // a0: goto a7
      // a3: invokestatic dev/krypton/4.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // a6: athrow
      // a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19002 ]
      // aa: lload 1
      // ab: invokedynamic Ö (Ljava/lang/Object;JJ)Ldev/krypton/1S; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19003 ]
      // b3: lload 1
      // b4: invokedynamic t (Ljava/lang/Object;JJ)V bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b9: aload 3
      // ba: ifnull 5c
      // bd: lload 1
      // be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19004 ]
      // c1: lcmp
      // c2: ifge e9
      // c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19005 ]
      // c8: lload 1
      // c9: invokedynamic N (JJ)Ljava/util/Map; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ce: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19006 ]
      // d1: lload 1
      // d2: invokedynamic t (Ljava/lang/Object;JJ)V bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19007 ]
      // da: lload 1
      // db: invokedynamic N (JJ)Ljava/util/Set; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19008 ]
      // e3: lload 1
      // e4: invokedynamic t (Ljava/lang/Object;JJ)V bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e9: return
   }

   private static void _/* $VF was: 5*/(long var0, String var2, int var3) {
      long var4 = (var0 << 32 | (long)var3 << 32 >>> 32) ^ a;
      long var6 = (var4 ^ (long)Constants.cl<"c",19009>()) & (long)Constants.cl<"c",19010>();
      long var8 = (var4 ^ (long)Constants.cl<"c",19011>()) & (long)Constants.cl<"c",19012>();
      long var10 = (var4 ^ (long)Constants.cl<"c",19013>()) & (long)Constants.cl<"c",19014>();
      long var12 = (var4 ^ (long)Constants.cl<"c",19015>()) & (long)Constants.cl<"c",19016>();
      String var14 = 4();
      byte[] var15 = c<"W">(new Object[]{var6, (String)Constants.cs<"c",10199>(), var2}, (long)Constants.cl<"c",19017>(), var4);
      if (var14 == null) {
         try {
            if (var3 >= 0) {
               if (var15 != null) {
                  2Y var16 = c<"W">(new Object[]{var8, new String(var15, c<"N">((long)Constants.cl<"c",19023>(), var4))}, (long)Constants.cl<"c",19024>(), var4);
                  int var10002 = b<"d">(111, (long)Constants.cl<"c",19025>() ^ var4);
                  Object[] var10005 = new Object[]{null, null, null, b<"d">((int)Constants.ci<"c",2121>(), (long)Constants.cl<"c",19026>() ^ var4)};
                  var10005[2] = var10002;
                  var10005[1] = var16;
                  var10005[0] = var12;
                  byte[] var17 = c<"W">(var10005, (long)Constants.cl<"c",19027>(), var4);
                  c<"t">(c<"W">((long)Constants.cl<"c",19028>(), var4), 4::6, (long)Constants.cl<"c",19029>(), var4);
                  return;
               }

               c<"t">(c<"N">((long)Constants.cl<"c",19018>(), var4), var2, c<"N">((long)Constants.cl<"c",19019>(), var4), (long)Constants.cl<"c",19020>(), var4);
            }

            c<"t">(c<"N">((long)Constants.cl<"c",19021>(), var4), var2, (long)Constants.cl<"c",19022>(), var4);
         } catch (Exception var18) {
            c<"t">(c<"N">((long)Constants.cl<"c",19030>(), var4), var2, c<"N">((long)Constants.cl<"c",19031>(), var4), (long)Constants.cl<"c",19032>(), var4);
            c<"t">(c<"N">((long)Constants.cl<"c",19033>(), var4), var2, (long)Constants.cl<"c",19034>(), var4);
         }
      }
   }

   private static void _/* $VF was: 6*/(String param0, long param1, byte[] param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.code.cfg.ExceptionRangeCFG.isCircular()" because "range" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.graphToStatement(DomHelper.java:84)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:203)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/4.a J
      // 003: lload 1
      // 004: lxor
      // 005: lstore 1
      // 006: lload 1
      // 007: dup2
      // 008: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19035 ]
      // 00b: lxor
      // 00c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19036 ]
      // 00f: land
      // 010: lstore 4
      // 012: dup2
      // 013: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19037 ]
      // 016: lxor
      // 017: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19038 ]
      // 01a: land
      // 01b: lstore 6
      // 01d: pop2
      // 01e: invokestatic dev/krypton/4.4 ()Ljava/lang/String;
      // 021: astore 8
      // 023: aconst_null
      // 024: astore 9
      // 026: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19039 ]
      // 029: lload 1
      // 02a: invokedynamic N (JJ)Z bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: aload 8
      // 031: ifnonnull 058
      // 034: ifne 05b
      // 037: goto 03e
      // 03a: invokestatic dev/krypton/4.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 03d: athrow
      // 03e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19040 ]
      // 041: lload 1
      // 042: invokedynamic N (JJ)Ljava/util/Map; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: aload 0
      // 048: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19041 ]
      // 04b: lload 1
      // 04c: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: goto 058
      // 054: invokestatic dev/krypton/4.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 057: athrow
      // 058: ifeq 08c
      // 05b: aload 9
      // 05d: aload 8
      // 05f: ifnonnull 06e
      // 062: ifnull 077
      // 065: goto 06c
      // 068: invokestatic dev/krypton/4.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 06b: athrow
      // 06c: aload 9
      // 06e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19042 ]
      // 071: lload 1
      // 072: invokedynamic t (Ljava/lang/Object;JJ)V bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19043 ]
      // 07a: lload 1
      // 07b: invokedynamic N (JJ)Ljava/util/Set; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: aload 0
      // 081: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19044 ]
      // 084: lload 1
      // 085: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: pop
      // 08b: return
      // 08c: new dev/krypton/1S
      // 08f: dup
      // 090: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2122 ]
      // 093: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19045 ]
      // 096: lload 1
      // 097: lxor
      // 098: invokedynamic d (IJ)I bsm=dev/krypton/4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2123 ]
      // 0a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19046 ]
      // 0a3: lload 1
      // 0a4: lxor
      // 0a5: invokedynamic d (IJ)I bsm=dev/krypton/4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19047 ]
      // 0ad: lload 1
      // 0ae: invokedynamic N (JJ)Lcom/mojang/blaze3d/textures/TextureFormat; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: lload 6
      // 0b5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19048 ]
      // 0b8: lload 1
      // 0b9: invokedynamic N (JJ)Lcom/mojang/blaze3d/textures/FilterMode; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19049 ]
      // 0c1: lload 1
      // 0c2: invokedynamic N (JJ)Lcom/mojang/blaze3d/textures/FilterMode; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: invokespecial dev/krypton/1S.<init> (IILcom/mojang/blaze3d/textures/TextureFormat;JLcom/mojang/blaze3d/textures/FilterMode;Lcom/mojang/blaze3d/textures/FilterMode;)V
      // 0ca: astore 9
      // 0cc: aload 8
      // 0ce: aload 9
      // 0d0: aload 3
      // 0d1: lload 4
      // 0d3: bipush 2
      // 0d4: anewarray 4
      // 0d7: dup_x2
      // 0d8: dup_x2
      // 0d9: pop
      // 0da: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0dd: bipush 1
      // 0de: swap
      // 0df: aastore
      // 0e0: dup_x1
      // 0e1: swap
      // 0e2: bipush 0
      // 0e3: swap
      // 0e4: aastore
      // 0e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19050 ]
      // 0e8: lload 1
      // 0e9: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19051 ]
      // 0f1: lload 1
      // 0f2: invokedynamic N (JJ)Ljava/util/Map; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: aload 0
      // 0f8: new dev/krypton/3e
      // 0fb: dup
      // 0fc: aload 9
      // 0fe: invokespecial dev/krypton/3e.<init> (Ldev/krypton/1S;)V
      // 101: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19052 ]
      // 104: lload 1
      // 105: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: pop
      // 10b: aconst_null
      // 10c: astore 9
      // 10e: ifnonnull 144
      // 111: aload 9
      // 113: lload 1
      // 114: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19053 ]
      // 117: lcmp
      // 118: ifgt 120
      // 11b: ifnull 130
      // 11e: aload 9
      // 120: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19054 ]
      // 123: lload 1
      // 124: invokedynamic t (Ljava/lang/Object;JJ)V bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: goto 130
      // 12c: invokestatic dev/krypton/4.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 12f: athrow
      // 130: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19055 ]
      // 133: lload 1
      // 134: invokedynamic N (JJ)Ljava/util/Set; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: aload 0
      // 13a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19056 ]
      // 13d: lload 1
      // 13e: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: pop
      // 144: goto 1e7
      // 147: astore 10
      // 149: lload 1
      // 14a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19057 ]
      // 14d: lcmp
      // 14e: ifge 17b
      // 151: aload 8
      // 153: ifnonnull 19f
      // 156: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19058 ]
      // 159: lload 1
      // 15a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19059 ]
      // 15d: lcmp
      // 15e: ifgt 18e
      // 161: lload 1
      // 162: invokedynamic N (JJ)Ljava/util/Map; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167: aload 0
      // 168: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19060 ]
      // 16b: lload 1
      // 16c: invokedynamic N (JJ)Ldev/krypton/3e; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19061 ]
      // 174: lload 1
      // 175: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17a: pop
      // 17b: aload 9
      // 17d: ifnull 18b
      // 180: aload 9
      // 182: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19062 ]
      // 185: lload 1
      // 186: invokedynamic t (Ljava/lang/Object;JJ)V bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19063 ]
      // 18e: lload 1
      // 18f: invokedynamic N (JJ)Ljava/util/Set; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: aload 0
      // 195: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19064 ]
      // 198: lload 1
      // 199: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19e: pop
      // 19f: goto 1e7
      // 1a2: astore 11
      // 1a4: lload 1
      // 1a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19065 ]
      // 1a8: lcmp
      // 1a9: ifge 1b1
      // 1ac: aload 8
      // 1ae: ifnonnull 1e4
      // 1b1: aload 9
      // 1b3: lload 1
      // 1b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19066 ]
      // 1b7: lcmp
      // 1b8: ifgt 1c0
      // 1bb: ifnull 1d0
      // 1be: aload 9
      // 1c0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19067 ]
      // 1c3: lload 1
      // 1c4: invokedynamic t (Ljava/lang/Object;JJ)V bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c9: goto 1d0
      // 1cc: invokestatic dev/krypton/4.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 1cf: athrow
      // 1d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19068 ]
      // 1d3: lload 1
      // 1d4: invokedynamic N (JJ)Ljava/util/Set; bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d9: aload 0
      // 1da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19069 ]
      // 1dd: lload 1
      // 1de: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e3: pop
      // 1e4: aload 11
      // 1e6: athrow
      // 1e7: return
   }

   private static Thread _/* $VF was: 0*/(long var0, Runnable var2) {
      var0 = a ^ var0;
      Thread var3 = new Thread(var2, a<"w">(240, (long)Constants.cl<"c",19070>() ^ var0));
      c<"t">(var3, true, (long)Constants.cl<"c",19071>(), var0);
      return var3;
   }

   static {
      long var20 = a ^ 7896446006942L;
      long var22 = (var20 ^ 4615564538597976592L) & -5214465299539179555L;
      a();
      4(null);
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
      String var15 = "þ\u009e\u009c\u008c\u0013\u0007n\u0005{J\u001dlå(]éÇ¸\u0091\u0098X\u001a7\u0001Î\u0088> /£Ò¶\u0087n\u008c\u0019_x§\r(Q:j«Ã¥è\u000fß\f:GÛh\u0014¨É#<àj\u0016ªÚ0\u0006mª\u0019\u0088-\u0007\\Âµ±\r,8ù\u0018)®Ã\u007fR\u0094>\u0010Çöã¬gb\u0097\u0013þ¡íC%ñ\n\u0011";
      int var17 = "þ\u009e\u009c\u008c\u0013\u0007n\u0005{J\u001dlå(]éÇ¸\u0091\u0098X\u001a7\u0001Î\u0088> /£Ò¶\u0087n\u008c\u0019_x§\r(Q:j«Ã¥è\u000fß\f:GÛh\u0014¨É#<àj\u0016ªÚ0\u0006mª\u0019\u0088-\u0007\\Âµ±\r,8ù\u0018)®Ã\u007fR\u0094>\u0010Çöã¬gb\u0097\u0013þ¡íC%ñ\n\u0011"
         .length();
      char var14 = '(';
      int var13 = -1;

      while (true) {
         byte[] var19 = var11.doFinal(var15.substring(++var13, var13 + var14).getBytes("ISO-8859-1"));
         String var32 = a(var19).intern();
         int var10001 = -1;
         var18[var16++] = var32;
         if ((var13 += var14) >= var17) {
            b = var18;
            c = new String[3];
            1 = a<"w">(10770, 8601606317806047782L ^ var20);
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
            String var4 = "Ç|«*XEi«·ë\u0013\u0089\u0087p\u0010!9lcÇô~Í\u0089";
            int var5 = "Ç|«*XEi«·ë\u0013\u0089\u0087p\u0010!9lcÇô~Í\u0089".length();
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
                           f = new Integer[5];
                           6 = new 3e(null);
                           9 = new ConcurrentHashMap();
                           0 = c<"W">(-2480274058992343625L, var20);
                           2 = c<"W">(4::0, -2477477520282260781L, var20);
                           return;
                        }
                        break;
                     default:
                        var27[var10001] = var40;
                        if (var2 < var5) {
                           continue label32;
                        }

                        var4 = ".~<0m\u0099\b´-\u0019QjÐG\u0018\b";
                        var5 = ".~<0m\u0099\b´-\u0019QjÐG\u0018\b".length();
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

   public static void _/* $VF was: 4*/(String var0) {
      5 = var0;
   }

   public static String _/* $VF was: 4*/() {
      return 5;
   }

   private static RuntimeException a(RuntimeException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = (int)Constants.ci<"c",2124>() & var0[var4]) < 192) {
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
      int var5 = var0 ^ (int)(var1 & (long)Constants.cl<"c",19072>()) ^ (int)Constants.ci<"c",2125>();
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])d.get(var3);
            if (var4 == null) {
               var4 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",10200>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",10201>()),
                  new IvParameterSpec(new byte[8])
               };
               d.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException((String)Constants.cs<"c",10202>(), var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = b[var5].getBytes((String)Constants.cs<"c",10203>());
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
            (String)Constants.cs<"c",10204>() + (String)Constants.cs<"c",10205>() + var1 + (String)Constants.cs<"c",10206>() + var2.toString(), var5
         );
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",19073>()) ^ (int)Constants.ci<"c",2126>();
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
                  Cipher.getInstance((String)Constants.cs<"c",10207>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",10208>()),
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
            throw new RuntimeException((String)Constants.cs<"c",10209>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",2127>()) << 24
            | (var10[5] & (int)Constants.ci<"c",2128>()) << 16
            | (var10[6] & (int)Constants.ci<"c",2129>()) << 8
            | var10[7] & (int)Constants.ci<"c",2130>();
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
            (String)Constants.cs<"c",10210>() + (String)Constants.cs<"c",10211>() + var1 + (String)Constants.cs<"c",10212>() + var2.toString(), var5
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
               case 0 -> 33;
               case 1 -> 8;
               case 2 -> 21;
               case 3 -> 49;
               case 4 -> 47;
               case 5 -> 10;
               case 6 -> 12;
               case 7 -> 61;
               case 8 -> 22;
               case 9 -> 2;
               case 10 -> 51;
               case 11 -> 4;
               case 12 -> 11;
               case 13 -> 35;
               case 14 -> 55;
               case 15 -> 3;
               case 16 -> 34;
               case 17 -> 0;
               case 18 -> 36;
               case 19 -> 54;
               case 20 -> 5;
               case 21 -> 60;
               case 22 -> 14;
               case 23 -> 13;
               case 24 -> 59;
               case 25 -> 50;
               case 26 -> 30;
               case 27 -> 46;
               case 28 -> 28;
               case 29 -> 6;
               case 30 -> 18;
               case 31 -> 38;
               case 32 -> 31;
               case 33 -> 48;
               case 34 -> 63;
               case 35 -> 58;
               case 36 -> 45;
               case 37 -> 1;
               case 38 -> 9;
               case 39 -> 17;
               case 40 -> 40;
               case 41 -> 44;
               case 42 -> 56;
               case 43 -> 26;
               case 44 -> 25;
               case 45 -> 62;
               case 46 -> 7;
               case 47 -> 19;
               case 48 -> 53;
               case 49 -> 41;
               case 50 -> 37;
               case 51 -> 39;
               case 52 -> 27;
               case 53 -> 43;
               case 54 -> 24;
               case 55 -> 57;
               case 56 -> 16;
               case 57 -> 42;
               case 58 -> 20;
               case 59 -> 52;
               case 60 -> 23;
               case 61 -> 15;
               case 62 -> 29;
               default -> 32;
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
      h[0] = (String)Constants.cs<"c",10213>();
      var10000[1] = (String)Constants.cs<"c",10214>();
      var10000[2] = (String)Constants.cs<"c",10215>();
      var10000[3] = (String)Constants.cs<"c",10216>();
      var10000[4] = boolean.class;
      i[4] = (String)Constants.cs<"c",10217>();
      var10000[5] = (String)Constants.cs<"c",10218>();
      var10000[6] = (String)Constants.cs<"c",10219>();
      var10000[7] = (String)Constants.cs<"c",10220>();
      var10000[8] = void.class;
      i[8] = (String)Constants.cs<"c",10221>();
      var10000[9] = (String)Constants.cs<"c",10222>();
      var10000[10] = (String)Constants.cs<"c",10223>();
      var10000[11] = (String)Constants.cs<"c",10224>();
      var10000[12] = (String)Constants.cs<"c",10225>();
      var10000[13] = (String)Constants.cs<"c",10226>();
      var10000[14] = (String)Constants.cs<"c",10227>();
      var10000[15] = (String)Constants.cs<"c",10228>();
      var10000[16] = (String)Constants.cs<"c",10229>();
      var10000[17] = (String)Constants.cs<"c",10230>();
      var10000[18] = (String)Constants.cs<"c",10231>();
      var10000[19] = (String)Constants.cs<"c",10232>();
      var10000[20] = (String)Constants.cs<"c",10233>();
      var10000[21] = (String)Constants.cs<"c",10234>();
      var10000[22] = (String)Constants.cs<"c",10235>();
      var10000[23] = (String)Constants.cs<"c",10236>();
      var10000[24] = (String)Constants.cs<"c",10237>();
      var10000[25] = (String)Constants.cs<"c",10238>();
      var10000[26] = (String)Constants.cs<"c",10239>();
      var10000[27] = (String)Constants.cs<"c",10240>();
      var10000[28] = (String)Constants.cs<"c",10241>();
      var10000[29] = (String)Constants.cs<"c",10242>();
      var10000[30] = (String)Constants.cs<"c",10243>();
      var10000[31] = (String)Constants.cs<"c",10244>();
      var10000[32] = (String)Constants.cs<"c",10245>();
      var10000[33] = (String)Constants.cs<"c",10246>();
      var10000[34] = (String)Constants.cs<"c",10247>();
      var10000[35] = (String)Constants.cs<"c",10248>();
      var10000[36] = (String)Constants.cs<"c",10249>();
      var10000[37] = int.class;
      i[37] = (String)Constants.cs<"c",10250>();
      var10000[38] = (String)Constants.cs<"c",10251>();
      var10000[39] = (String)Constants.cs<"c",10252>();
      var10000[40] = double.class;
      i[40] = (String)Constants.cs<"c",10253>();
      var10000[41] = (String)Constants.cs<"c",10254>();
      var10000[42] = (String)Constants.cs<"c",10255>();
      var10000[43] = (String)Constants.cs<"c",10256>();
      var10000[44] = (String)Constants.cs<"c",10257>();
      var10000[45] = (String)Constants.cs<"c",10258>();
      var10000[46] = (String)Constants.cs<"c",10259>();
      var10000[47] = (String)Constants.cs<"c",10260>();
      var10000[48] = (String)Constants.cs<"c",10261>();
      var10000[49] = (String)Constants.cs<"c",10262>();
      var10000[50] = (String)Constants.cs<"c",10263>();
      var10000[51] = (String)Constants.cs<"c",10264>();
      var10000[52] = (String)Constants.cs<"c",10265>();
      var10000[53] = (String)Constants.cs<"c",10266>();
      var10000[54] = (String)Constants.cs<"c",10267>();
      var10000[55] = (String)Constants.cs<"c",10268>();
      var10000[56] = (String)Constants.cs<"c",10269>();
      var10000[57] = (String)Constants.cs<"c",10270>();
      var10000[58] = (String)Constants.cs<"c",10271>();
      var10000[59] = (String)Constants.cs<"c",10272>();
      var10000[60] = (String)Constants.cs<"c",10273>();
      var10000[61] = (String)Constants.cs<"c",10274>();
      var10000[62] = (String)Constants.cs<"c",10275>();
      var10000[63] = (String)Constants.cs<"c",10276>();
      var10000[64] = (String)Constants.cs<"c",10277>();
      var10000[65] = (String)Constants.cs<"c",10278>();
      var10000[66] = (String)Constants.cs<"c",10279>();
      var10000[67] = (String)Constants.cs<"c",10280>();
      var10000[68] = (String)Constants.cs<"c",10281>();
      var10000[69] = (String)Constants.cs<"c",10282>();
      var10000[70] = (String)Constants.cs<"c",10283>();
      var10000[71] = (String)Constants.cs<"c",10284>();
      var10000[72] = (String)Constants.cs<"c",10285>();
      var10000[73] = (String)Constants.cs<"c",10286>();
      var10000[74] = (String)Constants.cs<"c",10287>();
      var10000[75] = (String)Constants.cs<"c",10288>();
      var10000[76] = (String)Constants.cs<"c",10289>();
      var10000[77] = (String)Constants.cs<"c",10290>();
      var10000[78] = (String)Constants.cs<"c",10291>();
      var10000[79] = (String)Constants.cs<"c",10292>();
      var10000[80] = (String)Constants.cs<"c",10293>();
      var10000[81] = (String)Constants.cs<"c",10294>();
      var10000[82] = (String)Constants.cs<"c",10295>();
      var10000[83] = (String)Constants.cs<"c",10296>();
      var10000[84] = (String)Constants.cs<"c",10297>();
      var10000[85] = (String)Constants.cs<"c",10298>();
      var10000[86] = (String)Constants.cs<"c",10299>();
      var10000[87] = (String)Constants.cs<"c",10300>();
      var10000[88] = (String)Constants.cs<"c",10301>();
      var10000[89] = (String)Constants.cs<"c",10302>();
      var10000[90] = (String)Constants.cs<"c",10303>();
      var10000[91] = (String)Constants.cs<"c",10304>();
      var10000[92] = (String)Constants.cs<"c",10305>();
      var10000[93] = (String)Constants.cs<"c",10306>();
      var10000[94] = (String)Constants.cs<"c",10307>();
      var10000[95] = (String)Constants.cs<"c",10308>();
      var10000[96] = (String)Constants.cs<"c",10309>();
      var10000[97] = (String)Constants.cs<"c",10310>();
      var10000[98] = (String)Constants.cs<"c",10311>();
      var10000[99] = (String)Constants.cs<"c",10312>();
      var10000[100] = (String)Constants.cs<"c",10313>();
      var10000[101] = (String)Constants.cs<"c",10314>();
      var10000[102] = (String)Constants.cs<"c",10315>();
      var10000[103] = (String)Constants.cs<"c",10316>();
      var10000[104] = (String)Constants.cs<"c",10317>();
      var10000[105] = (String)Constants.cs<"c",10318>();
      var10000[106] = (String)Constants.cs<"c",10319>();
      var10000[107] = (String)Constants.cs<"c",10320>();
      var10000[108] = (String)Constants.cs<"c",10321>();
      var10000[109] = (String)Constants.cs<"c",10322>();
      var10000[110] = (String)Constants.cs<"c",10323>();
      var10000[111] = (String)Constants.cs<"c",10324>();
      var10000[112] = (String)Constants.cs<"c",10325>();
      var10000[113] = (String)Constants.cs<"c",10326>();
      var10000[114] = (String)Constants.cs<"c",10327>();
      var10000[115] = (String)Constants.cs<"c",10328>();
      var10000[116] = (String)Constants.cs<"c",10329>();
      var10000[117] = (String)Constants.cs<"c",10330>();
      var10000[118] = (String)Constants.cs<"c",10331>();
      var10000[119] = (String)Constants.cs<"c",10332>();
      var10000[120] = (String)Constants.cs<"c",10333>();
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

            if (var12.getName().equals((String)Constants.cs<"c",10334>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",10335>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",19074>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",10336>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",19075>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",10337>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",10338>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",10339>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",19076>(), 0L);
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
         if (var8 != 214 && var8 != 'D' && var8 != 'N' && var8 != 212) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 't') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'W') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 214) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'D') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'N') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",10340>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",10341>()))
            .append((String)Constants.cs<"c",10342>())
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
            (String)Constants.cs<"c",10343>() + (String)Constants.cs<"c",10344>() + var1 + (String)Constants.cs<"c",10345>() + var2.toString(), var5
         );
      }
   }
}
