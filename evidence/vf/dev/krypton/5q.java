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
import net.minecraft.class_1799;

public class 5Q {
   private final String 6;
   private final String 7;
   private final class_1799 1Y;
   private final 9f 8;
   private final long 9;
   private final long 1u;
   private final boolean 1;
   private final boolean 1v;
   private final 2l 4;
   private final 2l 1E;
   private float 0;
   private boolean 5;
   private long 2;
   private double 3;
   private double 17;
   private static final long a = dev.krypton.d.a(-7477205812780444311L, 3417036534005954356L, MethodHandles.lookup().lookupClass()).a(233828549847624L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;
   private static final long[] h;
   private static final Long[] i;
   private static final Map j;
   private static final Object[] k = new Object[67];
   private static final String[] l = new String[67];

   private _Q/* $VF was: 5Q*/(long var1, String var3, String var4, class_1799 var5, 9f var6, long var7, boolean var9, boolean var10) {
      var1 = a ^ var1;
      long var11 = (var1 ^ (long)Constants.cl<"c",26645>()) & (long)Constants.cl<"c",26646>();
      super();
      this.1u = d<"ó">((long)Constants.cl<"c",26647>(), var1);
      this.4 = new 2l(0, 0, 0, 0, var11);
      this.1E = new 2l(0, 0, 0, 0, var11);
      d<"E">(this, c<"n">((int)Constants.ci<"c",2948>(), (long)Constants.cl<"c",26648>() ^ var1), (long)Constants.cl<"c",26649>(), var1);
      this.6 = var3;
      this.7 = var4;
      this.1Y = var5;
      this.8 = var6;
      this.9 = var7;
      this.1 = var9;
      this.1v = var10;
   }

   private static 5Q _/* $VF was: 0*/(Object[] var0) {
      boolean var4 = (Boolean)var0[1];
      String var1 = (String)var0[0];
      9h var5 = (9h)var0[2];
      long var2 = (Long)var0[3];
      var2 = a ^ var2;
      long var6 = (var2 ^ (long)Constants.cl<"c",26650>()) & (long)Constants.cl<"c",26651>();
      long var8 = (var2 ^ (long)Constants.cl<"c",26652>()) & (long)Constants.cl<"c",26653>();

      5Q var10000;
      5Q var10001;
      String var10002;
      String var10003;
      label17: {
         try {
            var10000 = new 5Q;
            var10001 = var10000;
            var10002 = var1;
            if (var4) {
               var10003 = a<"h">((int)Constants.ci<"c",2949>(), (long)Constants.cl<"c",26654>() ^ var2);
               break label17;
            }
         } catch (2Q var18) {
            throw a(var18);
         }

         var10003 = a<"h">((int)Constants.ci<"c",2950>(), (long)Constants.cl<"c",26655>() ^ var2);
      }

      class_1799 var10004 = d<"ó">(new Object[]{var6, var5}, (long)Constants.cl<"c",26656>(), var2);
      boolean var10 = false;
      long var12 = 0L;
      Object var14 = null;
      class_1799 var15 = var10004;
      String var16 = var10003;
      String var17 = var10002;
      var10001./* $VF: Unable to resugar constructor */<init>(var8, var17, var16, var15, (9f)var14, var12, var4, var10);
      return var10000;
   }

   private static 5Q _/* $VF was: 4*/(Object[] var0) {
      long var6 = (Long)var0[0];
      var6 = a ^ var6;
      long var8 = (var6 ^ (long)Constants.cl<"c",26657>()) & (long)Constants.cl<"c",26658>();
      return new 5Q(var8, (String)var0[1], (String)var0[2], (class_1799)var0[3], null, (Long)var0[4], true, true);
   }

   private static 5Q _/* $VF was: 9*/(Object[] var0) {
      long var3 = (Long)var0[0];
      var3 = a ^ var3;
      long var9 = (var3 ^ (long)Constants.cl<"c",26659>()) & (long)Constants.cl<"c",26660>();
      return new 5Q(var9, (String)var0[2], (String)var0[3], (class_1799)var0[4], (9f)var0[1], (Long)var0[5], true, true);
   }

   private static class_1799 _/* $VF was: 1*/(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = a ^ var1;

      try {
         switch (d<"Ì">((long)Constants.cl<"c",26661>(), var1)[d<"a">((9h)var0[1], (long)Constants.cl<"c",26662>(), var1)]) {
            case 1:
               return d<"Ì">((long)Constants.cl<"c",26663>(), var1);
            case 2:
               return d<"Ì">((long)Constants.cl<"c",26664>(), var1);
            case 3:
               return d<"Ì">((long)Constants.cl<"c",26665>(), var1);
            case 4:
               return d<"Ì">((long)Constants.cl<"c",26666>(), var1);
            case 5:
               return d<"Ì">((long)Constants.cl<"c",26667>(), var1);
         }
      } catch (2Q var3) {
         throw a(var3);
      }

      return d<"Ì">((long)Constants.cl<"c",26668>(), var1);
   }

   private long _/* $VF was: 8*/(Object[] param1) {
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
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast dev/krypton/4X
      // 11: astore 4
      // 13: pop
      // 14: getstatic dev/krypton/5Q.a J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: lload 2
      // 1b: dup2
      // 1c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26669 ]
      // 1f: lxor
      // 20: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26670 ]
      // 23: land
      // 24: lstore 5
      // 26: pop2
      // 27: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 2a: astore 7
      // 2c: aload 0
      // 2d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26671 ]
      // 30: lload 2
      // 31: invokedynamic â (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5Q.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: aload 7
      // 38: ifnonnull 70
      // 3b: ifeq 56
      // 3e: goto 45
      // 41: invokestatic dev/krypton/5Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 44: athrow
      // 45: aload 0
      // 46: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26672 ]
      // 49: lload 2
      // 4a: invokedynamic â (Ljava/lang/Object;JJ)J bsm=dev/krypton/5Q.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: goto 71
      // 52: invokestatic dev/krypton/5Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 55: athrow
      // 56: aload 4
      // 58: lload 5
      // 5a: bipush 1
      // 5b: anewarray 4
      // 5e: dup_x2
      // 5f: dup_x2
      // 60: pop
      // 61: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 64: bipush 0
      // 65: swap
      // 66: aastore
      // 67: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26673 ]
      // 6a: lload 2
      // 6b: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5Q.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: i2l
      // 71: lreturn
   }

   private void _/* $VF was: 7*/(Object[] param1) {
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
      // 00b: pop
      // 00c: getstatic dev/krypton/5Q.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26674 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26675 ]
      // 01b: land
      // 01c: lstore 4
      // 01e: dup2
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26676 ]
      // 022: lxor
      // 023: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26677 ]
      // 026: land
      // 027: lstore 6
      // 029: dup2
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26678 ]
      // 02d: lxor
      // 02e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26679 ]
      // 031: land
      // 032: lstore 8
      // 034: pop2
      // 035: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 038: astore 10
      // 03a: lload 8
      // 03c: bipush 1
      // 03d: anewarray 4
      // 040: dup_x2
      // 041: dup_x2
      // 042: pop
      // 043: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 046: bipush 0
      // 047: swap
      // 048: aastore
      // 049: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26680 ]
      // 04c: lload 2
      // 04d: invokedynamic ó (Ljava/lang/Object;JJ)J bsm=dev/krypton/5Q.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: lstore 11
      // 054: aload 10
      // 056: ifnonnull 089
      // 059: aload 0
      // 05a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26681 ]
      // 05d: lload 2
      // 05e: lcmp
      // 05f: iflt 07e
      // 062: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26682 ]
      // 065: lload 2
      // 066: invokedynamic â (Ljava/lang/Object;JJ)J bsm=dev/krypton/5Q.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: lload 11
      // 06d: lcmp
      // 06e: ifne 07d
      // 071: goto 078
      // 074: invokestatic dev/krypton/5Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 077: athrow
      // 078: return
      // 079: invokestatic dev/krypton/5Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 07c: athrow
      // 07d: aload 0
      // 07e: lload 11
      // 080: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26683 ]
      // 083: lload 2
      // 084: invokedynamic E (Ljava/lang/Object;JJJ)V bsm=dev/krypton/5Q.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: lload 4
      // 08b: bipush 1
      // 08c: anewarray 4
      // 08f: dup_x2
      // 090: dup_x2
      // 091: pop
      // 092: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 095: bipush 0
      // 096: swap
      // 097: aastore
      // 098: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26684 ]
      // 09b: lload 2
      // 09c: invokedynamic ó (Ljava/lang/Object;JJ)Ldev/krypton/0M; bsm=dev/krypton/5Q.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: astore 13
      // 0a3: aload 0
      // 0a4: aload 13
      // 0a6: aload 0
      // 0a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26685 ]
      // 0aa: lload 2
      // 0ab: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/5Q.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: lload 6
      // 0b2: bipush 0
      // 0b3: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1983 ]
      // 0b6: bipush 4
      // 0b7: anewarray 4
      // 0ba: dup_x2
      // 0bb: dup_x2
      // 0bc: pop
      // 0bd: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0c0: bipush 3
      // 0c1: swap
      // 0c2: aastore
      // 0c3: dup_x1
      // 0c4: swap
      // 0c5: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0c8: bipush 2
      // 0c9: swap
      // 0ca: aastore
      // 0cb: dup_x2
      // 0cc: dup_x2
      // 0cd: pop
      // 0ce: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d1: bipush 1
      // 0d2: swap
      // 0d3: aastore
      // 0d4: dup_x1
      // 0d5: swap
      // 0d6: bipush 0
      // 0d7: swap
      // 0d8: aastore
      // 0d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26686 ]
      // 0dc: lload 2
      // 0dd: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/5Q.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26687 ]
      // 0e5: lload 2
      // 0e6: invokedynamic E (Ljava/lang/Object;DJJ)V bsm=dev/krypton/5Q.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: aload 0
      // 0ec: aload 13
      // 0ee: aload 0
      // 0ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26688 ]
      // 0f2: lload 2
      // 0f3: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/5Q.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: lload 6
      // 0fa: bipush 0
      // 0fb: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1984 ]
      // 0fe: bipush 4
      // 0ff: anewarray 4
      // 102: dup_x2
      // 103: dup_x2
      // 104: pop
      // 105: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 108: bipush 3
      // 109: swap
      // 10a: aastore
      // 10b: dup_x1
      // 10c: swap
      // 10d: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 110: bipush 2
      // 111: swap
      // 112: aastore
      // 113: dup_x2
      // 114: dup_x2
      // 115: pop
      // 116: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 119: bipush 1
      // 11a: swap
      // 11b: aastore
      // 11c: dup_x1
      // 11d: swap
      // 11e: bipush 0
      // 11f: swap
      // 120: aastore
      // 121: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26689 ]
      // 124: lload 2
      // 125: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/5Q.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26690 ]
      // 12d: lload 2
      // 12e: invokedynamic E (Ljava/lang/Object;DJJ)V bsm=dev/krypton/5Q.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: return
   }

   private 2l _/* $VF was: 8*/(Object[] param1) {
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
      // 004: checkcast java/lang/Float
      // 007: invokevirtual java/lang/Float.floatValue ()F
      // 00a: fstore 4
      // 00c: dup
      // 00d: bipush 1
      // 00e: aaload
      // 00f: checkcast java/lang/Long
      // 012: invokevirtual java/lang/Long.longValue ()J
      // 015: lstore 2
      // 016: pop
      // 017: getstatic dev/krypton/5Q.a J
      // 01a: lload 2
      // 01b: lxor
      // 01c: lstore 2
      // 01d: lload 2
      // 01e: dup2
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26691 ]
      // 022: lxor
      // 023: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26692 ]
      // 026: land
      // 027: lstore 5
      // 029: pop2
      // 02a: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 02d: astore 11
      // 02f: aload 0
      // 030: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26693 ]
      // 033: lload 2
      // 034: invokedynamic â (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/5Q.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: aload 0
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26694 ]
      // 03d: lload 2
      // 03e: invokedynamic â (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5Q.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: aload 11
      // 045: ifnonnull 07f
      // 048: ifne 072
      // 04b: goto 052
      // 04e: invokestatic dev/krypton/5Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 051: athrow
      // 052: aload 0
      // 053: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26695 ]
      // 056: lload 2
      // 057: invokedynamic â (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5Q.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: aload 11
      // 05e: ifnonnull 07f
      // 061: goto 068
      // 064: invokestatic dev/krypton/5Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 067: athrow
      // 068: ifeq 082
      // 06b: goto 072
      // 06e: invokestatic dev/krypton/5Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 071: athrow
      // 072: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2951 ]
      // 075: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26696 ]
      // 078: lload 2
      // 079: lxor
      // 07a: invokedynamic j (IJ)I bsm=dev/krypton/5Q.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: goto 08f
      // 082: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2952 ]
      // 085: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26697 ]
      // 088: lload 2
      // 089: lxor
      // 08a: invokedynamic j (IJ)I bsm=dev/krypton/5Q.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: aload 0
      // 090: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26698 ]
      // 093: lload 2
      // 094: invokedynamic â (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5Q.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: aload 11
      // 09b: ifnonnull 0d5
      // 09e: ifne 0c8
      // 0a1: goto 0a8
      // 0a4: invokestatic dev/krypton/5Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a7: athrow
      // 0a8: aload 0
      // 0a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26699 ]
      // 0ac: lload 2
      // 0ad: invokedynamic â (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5Q.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: aload 11
      // 0b4: ifnonnull 0d5
      // 0b7: goto 0be
      // 0ba: invokestatic dev/krypton/5Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0bd: athrow
      // 0be: ifeq 0d8
      // 0c1: goto 0c8
      // 0c4: invokestatic dev/krypton/5Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c7: athrow
      // 0c8: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2953 ]
      // 0cb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26700 ]
      // 0ce: lload 2
      // 0cf: lxor
      // 0d0: invokedynamic j (IJ)I bsm=dev/krypton/5Q.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: goto 0e5
      // 0d8: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2954 ]
      // 0db: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26701 ]
      // 0de: lload 2
      // 0df: lxor
      // 0e0: invokedynamic j (IJ)I bsm=dev/krypton/5Q.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: aload 0
      // 0e6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26702 ]
      // 0e9: lload 2
      // 0ea: invokedynamic â (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5Q.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: aload 11
      // 0f1: ifnonnull 12b
      // 0f4: ifne 11e
      // 0f7: goto 0fe
      // 0fa: invokestatic dev/krypton/5Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0fd: athrow
      // 0fe: aload 0
      // 0ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26703 ]
      // 102: lload 2
      // 103: invokedynamic â (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5Q.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: aload 11
      // 10a: ifnonnull 12b
      // 10d: goto 114
      // 110: invokestatic dev/krypton/5Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 113: athrow
      // 114: ifeq 12e
      // 117: goto 11e
      // 11a: invokestatic dev/krypton/5Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 11d: athrow
      // 11e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2955 ]
      // 121: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26704 ]
      // 124: lload 2
      // 125: lxor
      // 126: invokedynamic j (IJ)I bsm=dev/krypton/5Q.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: goto 13b
      // 12e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2956 ]
      // 131: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26705 ]
      // 134: lload 2
      // 135: lxor
      // 136: invokedynamic j (IJ)I bsm=dev/krypton/5Q.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 318 ]
      // 13e: fload 4
      // 140: fmul
      // 141: f2i
      // 142: istore 7
      // 144: istore 8
      // 146: istore 9
      // 148: istore 10
      // 14a: lload 5
      // 14c: iload 10
      // 14e: iload 9
      // 150: iload 8
      // 152: iload 7
      // 154: bipush 5
      // 155: anewarray 4
      // 158: dup_x1
      // 159: swap
      // 15a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 15d: bipush 4
      // 15e: swap
      // 15f: aastore
      // 160: dup_x1
      // 161: swap
      // 162: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 165: bipush 3
      // 166: swap
      // 167: aastore
      // 168: dup_x1
      // 169: swap
      // 16a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 16d: bipush 2
      // 16e: swap
      // 16f: aastore
      // 170: dup_x1
      // 171: swap
      // 172: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 175: bipush 1
      // 176: swap
      // 177: aastore
      // 178: dup_x2
      // 179: dup_x2
      // 17a: pop
      // 17b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 17e: bipush 0
      // 17f: swap
      // 180: aastore
      // 181: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26706 ]
      // 184: lload 2
      // 185: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/5Q.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: areturn
   }

   private 2l _/* $VF was: 3*/(Object[] var1) {
      float var4 = (Float)var1[1];
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var5 = (var2 ^ (long)Constants.cl<"c",26707>()) & (long)Constants.cl<"c",26708>();
      long var7 = (var2 ^ (long)Constants.cl<"c",26709>()) & (long)Constants.cl<"c",26710>();
      long var9 = (var2 ^ (long)Constants.cl<"c",26711>()) & (long)Constants.cl<"c",26712>();
      2l var10000 = d<"a">(
         d<"â">(this, (long)Constants.cl<"c",26713>(), var2),
         new Object[]{d<"ó">(new Object[]{var9}, (long)Constants.cl<"c",26714>(), var2), var5},
         (long)Constants.cl<"c",26715>(),
         var2
      );
      Object[] var10004 = new Object[]{null, (int)((float)Constants.cf<"c",319>() * var4)};
      var10004[0] = var7;
      return d<"a">(var10000, var10004, (long)Constants.cl<"c",26716>(), var2);
   }

   private void _/* $VF was: 3*/(Object[] param1) {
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
      // 004: checkcast dev/krypton/4X
      // 007: astore 4
      // 009: dup
      // 00a: bipush 1
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: pop
      // 014: getstatic dev/krypton/5Q.a J
      // 017: lload 2
      // 018: lxor
      // 019: lstore 2
      // 01a: lload 2
      // 01b: dup2
      // 01c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26717 ]
      // 01f: lxor
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26718 ]
      // 023: land
      // 024: lstore 5
      // 026: dup2
      // 027: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26719 ]
      // 02a: lxor
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26720 ]
      // 02e: land
      // 02f: lstore 7
      // 031: pop2
      // 032: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26721 ]
      // 035: lload 2
      // 036: invokedynamic ó (JJ)J bsm=dev/krypton/5Q.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: aload 0
      // 03c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26722 ]
      // 03f: lload 2
      // 040: invokedynamic â (Ljava/lang/Object;JJ)J bsm=dev/krypton/5Q.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: lsub
      // 046: lstore 10
      // 048: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 04b: aload 0
      // 04c: lload 5
      // 04e: aload 4
      // 050: bipush 2
      // 051: anewarray 4
      // 054: dup_x1
      // 055: swap
      // 056: bipush 1
      // 057: swap
      // 058: aastore
      // 059: dup_x2
      // 05a: dup_x2
      // 05b: pop
      // 05c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 05f: bipush 0
      // 060: swap
      // 061: aastore
      // 062: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26723 ]
      // 065: lload 2
      // 066: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=dev/krypton/5Q.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: lstore 12
      // 06d: astore 9
      // 06f: lload 10
      // 071: aload 9
      // 073: ifnonnull 0ed
      // 076: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2957 ]
      // 079: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26724 ]
      // 07c: lload 2
      // 07d: lxor
      // 07e: invokedynamic n (IJ)J bsm=dev/krypton/5Q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: lcmp
      // 084: ifge 0e4
      // 087: goto 08e
      // 08a: invokestatic dev/krypton/5Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 08d: athrow
      // 08e: aload 0
      // 08f: aload 0
      // 090: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26725 ]
      // 093: lload 2
      // 094: invokedynamic â (Ljava/lang/Object;JJ)F bsm=dev/krypton/5Q.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 320 ]
      // 09c: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 321 ]
      // 09f: lload 7
      // 0a1: bipush 4
      // 0a2: anewarray 4
      // 0a5: dup_x2
      // 0a6: dup_x2
      // 0a7: pop
      // 0a8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ab: bipush 3
      // 0ac: swap
      // 0ad: aastore
      // 0ae: dup_x1
      // 0af: swap
      // 0b0: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0b3: bipush 2
      // 0b4: swap
      // 0b5: aastore
      // 0b6: dup_x1
      // 0b7: swap
      // 0b8: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0bb: bipush 1
      // 0bc: swap
      // 0bd: aastore
      // 0be: dup_x1
      // 0bf: swap
      // 0c0: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0c3: bipush 0
      // 0c4: swap
      // 0c5: aastore
      // 0c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26726 ]
      // 0c9: lload 2
      // 0ca: invokedynamic ó (Ljava/lang/Object;JJ)F bsm=dev/krypton/5Q.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26727 ]
      // 0d2: lload 2
      // 0d3: invokedynamic E (Ljava/lang/Object;FJJ)V bsm=dev/krypton/5Q.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: aload 9
      // 0da: ifnull 16b
      // 0dd: goto 0e4
      // 0e0: invokestatic dev/krypton/5Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0e3: athrow
      // 0e4: lload 10
      // 0e6: goto 0ed
      // 0e9: invokestatic dev/krypton/5Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ec: athrow
      // 0ed: lload 12
      // 0ef: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2958 ]
      // 0f2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26728 ]
      // 0f5: lload 2
      // 0f6: lxor
      // 0f7: invokedynamic n (IJ)J bsm=dev/krypton/5Q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: lsub
      // 0fd: lcmp
      // 0fe: ifge 11a
      // 101: aload 0
      // 102: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 322 ]
      // 105: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26729 ]
      // 108: lload 2
      // 109: invokedynamic E (Ljava/lang/Object;FJJ)V bsm=dev/krypton/5Q.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: aload 9
      // 110: ifnull 16b
      // 113: goto 11a
      // 116: invokestatic dev/krypton/5Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 119: athrow
      // 11a: aload 0
      // 11b: aload 0
      // 11c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26730 ]
      // 11f: lload 2
      // 120: invokedynamic â (Ljava/lang/Object;JJ)F bsm=dev/krypton/5Q.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 323 ]
      // 128: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 324 ]
      // 12b: lload 7
      // 12d: bipush 4
      // 12e: anewarray 4
      // 131: dup_x2
      // 132: dup_x2
      // 133: pop
      // 134: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 137: bipush 3
      // 138: swap
      // 139: aastore
      // 13a: dup_x1
      // 13b: swap
      // 13c: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 13f: bipush 2
      // 140: swap
      // 141: aastore
      // 142: dup_x1
      // 143: swap
      // 144: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 147: bipush 1
      // 148: swap
      // 149: aastore
      // 14a: dup_x1
      // 14b: swap
      // 14c: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 14f: bipush 0
      // 150: swap
      // 151: aastore
      // 152: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26731 ]
      // 155: lload 2
      // 156: invokedynamic ó (Ljava/lang/Object;JJ)F bsm=dev/krypton/5Q.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26732 ]
      // 15e: lload 2
      // 15f: invokedynamic E (Ljava/lang/Object;FJJ)V bsm=dev/krypton/5Q.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: goto 16b
      // 167: invokestatic dev/krypton/5Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 16a: athrow
      // 16b: return
   }

   private float _/* $VF was: 3*/(Object[] param1) {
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
      // 0a: lstore 3
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast dev/krypton/4X
      // 11: astore 2
      // 12: pop
      // 13: getstatic dev/krypton/5Q.a J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: lload 3
      // 1a: dup2
      // 1b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26733 ]
      // 1e: lxor
      // 1f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26734 ]
      // 22: land
      // 23: lstore 5
      // 25: pop2
      // 26: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26735 ]
      // 29: lload 3
      // 2a: invokedynamic ó (JJ)J bsm=dev/krypton/5Q.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: aload 0
      // 30: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26736 ]
      // 33: lload 3
      // 34: invokedynamic â (Ljava/lang/Object;JJ)J bsm=dev/krypton/5Q.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: lsub
      // 3a: lstore 8
      // 3c: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 3f: aload 0
      // 40: lload 5
      // 42: aload 2
      // 43: bipush 2
      // 44: anewarray 4
      // 47: dup_x1
      // 48: swap
      // 49: bipush 1
      // 4a: swap
      // 4b: aastore
      // 4c: dup_x2
      // 4d: dup_x2
      // 4e: pop
      // 4f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 52: bipush 0
      // 53: swap
      // 54: aastore
      // 55: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26737 ]
      // 58: lload 3
      // 59: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=dev/krypton/5Q.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: lstore 10
      // 60: astore 7
      // 62: lload 8
      // 64: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2959 ]
      // 67: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26738 ]
      // 6a: lload 3
      // 6b: lxor
      // 6c: invokedynamic n (IJ)J bsm=dev/krypton/5Q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: aload 7
      // 73: ifnonnull 9f
      // 76: lcmp
      // 77: ifge 8d
      // 7a: goto 81
      // 7d: invokestatic dev/krypton/5Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 80: athrow
      // 81: lload 8
      // 83: l2f
      // 84: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 325 ]
      // 87: fdiv
      // 88: freturn
      // 89: invokestatic dev/krypton/5Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 8c: athrow
      // 8d: lload 8
      // 8f: lload 10
      // 91: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2960 ]
      // 94: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26739 ]
      // 97: lload 3
      // 98: lxor
      // 99: invokedynamic n (IJ)J bsm=dev/krypton/5Q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e: lsub
      // 9f: lcmp
      // a0: ifle c4
      // a3: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 326 ]
      // a6: lload 8
      // a8: lload 10
      // aa: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2961 ]
      // ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26740 ]
      // b0: lload 3
      // b1: lxor
      // b2: invokedynamic n (IJ)J bsm=dev/krypton/5Q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b7: lsub
      // b8: lsub
      // b9: l2f
      // ba: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 327 ]
      // bd: fdiv
      // be: fsub
      // bf: freturn
      // c0: invokestatic dev/krypton/5Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // c3: athrow
      // c4: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 328 ]
      // c7: freturn
   }

   private float _/* $VF was: 2*/(Object[] var1) {
      4X var4 = (4X)var1[0];
      long var2 = (Long)var1[1];
      var2 = a ^ var2;
      long var5 = (var2 ^ (long)Constants.cl<"c",26741>()) & (long)Constants.cl<"c",26742>();
      long var7 = d<"ó">((long)Constants.cl<"c",26743>(), var2) - d<"â">(this, (long)Constants.cl<"c",26744>(), var2);
      return d<"ó">(
         (float)Constants.cf<"c",329>(),
         d<"ó">(
            (float)Constants.cf<"c",330>(),
            (float)Constants.cf<"c",331>() - (float)var7 / (float)d<"a">(this, new Object[]{var5, var4}, (long)Constants.cl<"c",26745>(), var2),
            (long)Constants.cl<"c",26746>(),
            var2
         ),
         (long)Constants.cl<"c",26747>(),
         var2
      );
   }

   private boolean _/* $VF was: 0*/(Object[] param1) {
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
      // 0a: istore 2
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast java/lang/Integer
      // 11: invokevirtual java/lang/Integer.intValue ()I
      // 14: istore 5
      // 16: dup
      // 17: bipush 3
      // 18: aaload
      // 19: checkcast java/lang/Integer
      // 1c: invokevirtual java/lang/Integer.intValue ()I
      // 1f: istore 4
      // 21: dup
      // 22: bipush 2
      // 23: aaload
      // 24: checkcast dev/krypton/4X
      // 27: astore 3
      // 28: pop
      // 29: iload 5
      // 2b: i2l
      // 2c: bipush 48
      // 2e: lshl
      // 2f: iload 2
      // 30: i2l
      // 31: bipush 32
      // 33: lshl
      // 34: bipush 16
      // 36: lushr
      // 37: lor
      // 38: iload 4
      // 3a: i2l
      // 3b: bipush 48
      // 3d: lshl
      // 3e: bipush 48
      // 40: lushr
      // 41: lor
      // 42: getstatic dev/krypton/5Q.a J
      // 45: lxor
      // 46: lstore 6
      // 48: lload 6
      // 4a: dup2
      // 4b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26748 ]
      // 4e: lxor
      // 4f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26749 ]
      // 52: land
      // 53: lstore 8
      // 55: pop2
      // 56: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 59: astore 10
      // 5b: aload 0
      // 5c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26750 ]
      // 5f: lload 6
      // 61: invokedynamic â (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5Q.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: aload 10
      // 68: ifnonnull c3
      // 6b: ifne c2
      // 6e: goto 75
      // 71: invokestatic dev/krypton/5Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 74: athrow
      // 75: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26751 ]
      // 78: lload 6
      // 7a: invokedynamic ó (JJ)J bsm=dev/krypton/5Q.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: aload 0
      // 80: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26752 ]
      // 83: lload 6
      // 85: invokedynamic â (Ljava/lang/Object;JJ)J bsm=dev/krypton/5Q.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: lsub
      // 8b: aload 0
      // 8c: lload 8
      // 8e: aload 3
      // 8f: bipush 2
      // 90: anewarray 4
      // 93: dup_x1
      // 94: swap
      // 95: bipush 1
      // 96: swap
      // 97: aastore
      // 98: dup_x2
      // 99: dup_x2
      // 9a: pop
      // 9b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9e: bipush 0
      // 9f: swap
      // a0: aastore
      // a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26753 ]
      // a4: lload 6
      // a6: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=dev/krypton/5Q.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ab: lcmp
      // ac: aload 10
      // ae: ifnonnull c3
      // b1: goto b8
      // b4: invokestatic dev/krypton/5Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // b7: athrow
      // b8: ifle c6
      // bb: goto c2
      // be: invokestatic dev/krypton/5Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // c1: athrow
      // c2: bipush 1
      // c3: goto c7
      // c6: bipush 0
      // c7: ireturn
   }

   static {
      a();
      long var22 = a ^ 38919134735979L;
      Cipher var24;
      Cipher var10000 = var24 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var25 = 1; var25 < 8; var25++) {
         var10003[var25] = (byte)(var22 << var25 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var31 = new String[2];
      int var29 = 0;
      String var28 = "ë\u008aÄyl\u0015H*(µ\u0012\u001cG\u0094¥\u001e\u0092¥Âx¤\u009dÀu\r\u0014à\"\u008fóÁÕáá++¿²»\u0096(\u00902ïp\u0013»Z¬\u008bÀ_éd/äõ$f@{ËògFl=±¹\u001d^×»^\u001d/\u008cf¾y\u0086";
      int var30 = "ë\u008aÄyl\u0015H*(µ\u0012\u001cG\u0094¥\u001e\u0092¥Âx¤\u009dÀu\r\u0014à\"\u008fóÁÕáá++¿²»\u0096(\u00902ïp\u0013»Z¬\u008bÀ_éd/äõ$f@{ËògFl=±¹\u001d^×»^\u001d/\u008cf¾y\u0086"
         .length();
      char var27 = '(';
      int var26 = -1;

      while (true) {
         byte[] var32 = var24.doFinal(var28.substring(++var26, var26 + var27).getBytes("ISO-8859-1"));
         String var47 = a(var32).intern();
         int var10001 = -1;
         var31[var29++] = var47;
         if ((var26 += var27) >= var30) {
            b = var31;
            c = new String[2];
            g = new HashMap(13);
            Cipher var11;
            var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var12 = 1; var12 < 8; var12++) {
               var10003[var12] = (byte)(var22 << var12 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var17 = new long[6];
            int var14 = 0;
            String var15 = "h¿m&ùvÇ]ß¡èò<0\u009b%ß95\u0004[\u0098Õ*\u001d\u0002\u0019Ìòw¡\u0006";
            int var16 = "h¿m&ùvÇ]ß¡èò<0\u009b%ß95\u0004[\u0098Õ*\u001d\u0002\u0019Ìòw¡\u0006".length();
            byte var13 = 0;

            label59:
            while (true) {
               var10001 = var13;
               var13 += 8;
               byte[] var18 = var15.substring(var10001, var13).getBytes("ISO-8859-1");
               long[] var37 = var17;
               var10001 = var14++;
               long var50 = (var18[0] & 255L) << 56
                  | (var18[1] & 255L) << 48
                  | (var18[2] & 255L) << 40
                  | (var18[3] & 255L) << 32
                  | (var18[4] & 255L) << 24
                  | (var18[5] & 255L) << 16
                  | (var18[6] & 255L) << 8
                  | var18[7] & 255L;
               byte var56 = -1;

               while (true) {
                  long var19 = var50;
                  byte[] var21 = var11.doFinal(
                     new byte[]{
                        (byte)(var19 >>> 56),
                        (byte)(var19 >>> 48),
                        (byte)(var19 >>> 40),
                        (byte)(var19 >>> 32),
                        (byte)(var19 >>> 24),
                        (byte)(var19 >>> 16),
                        (byte)(var19 >>> 8),
                        (byte)var19
                     }
                  );
                  long var61 = (var21[0] & 255L) << 56
                     | (var21[1] & 255L) << 48
                     | (var21[2] & 255L) << 40
                     | (var21[3] & 255L) << 32
                     | (var21[4] & 255L) << 24
                     | (var21[5] & 255L) << 16
                     | (var21[6] & 255L) << 8
                     | var21[7] & 255L;
                  switch (var56) {
                     case 0:
                        var37[var10001] = var61;
                        if (var13 >= var16) {
                           e = var17;
                           f = new Integer[6];
                           j = new HashMap(13);
                           Cipher var0;
                           var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                           var10002 = SecretKeyFactory.getInstance("DES");
                           var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                           for (int var1 = 1; var1 < 8; var1++) {
                              var10003[var1] = (byte)(var22 << var1 * 8 >>> 56);
                           }

                           var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                           long[] var6 = new long[5];
                           int var3 = 0;
                           String var4 = "$Ñád¾\u009dE\u0017Mª~¾ùJ¡eýÀ\u0095¢M}ìÝ";
                           int var5 = "$Ñád¾\u009dE\u0017Mª~¾ùJ¡eýÀ\u0095¢M}ìÝ".length();
                           byte var2 = 0;

                           label43:
                           while (true) {
                              int var44 = var2;
                              var2 += 8;
                              byte[] var7 = var4.substring(var44, var2).getBytes("ISO-8859-1");
                              long[] var39 = var6;
                              var44 = var3++;
                              long var53 = (var7[0] & 255L) << 56
                                 | (var7[1] & 255L) << 48
                                 | (var7[2] & 255L) << 40
                                 | (var7[3] & 255L) << 32
                                 | (var7[4] & 255L) << 24
                                 | (var7[5] & 255L) << 16
                                 | (var7[6] & 255L) << 8
                                 | var7[7] & 255L;
                              byte var59 = -1;

                              while (true) {
                                 long var8 = var53;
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
                                 var61 = (var10[0] & 255L) << 56
                                    | (var10[1] & 255L) << 48
                                    | (var10[2] & 255L) << 40
                                    | (var10[3] & 255L) << 32
                                    | (var10[4] & 255L) << 24
                                    | (var10[5] & 255L) << 16
                                    | (var10[6] & 255L) << 8
                                    | var10[7] & 255L;
                                 switch (var59) {
                                    case 0:
                                       var39[var44] = var61;
                                       if (var2 >= var5) {
                                          h = var6;
                                          i = new Long[5];
                                          return;
                                       }
                                       break;
                                    default:
                                       var39[var44] = var61;
                                       if (var2 < var5) {
                                          continue label43;
                                       }

                                       var4 = "ã³d\u009a90\u0010SQ:\u008dx\u0084¦>\u0001";
                                       var5 = "ã³d\u009a90\u0010SQ:\u008dx\u0084¦>\u0001".length();
                                       var2 = 0;
                                 }

                                 byte var46 = var2;
                                 var2 += 8;
                                 var7 = var4.substring(var46, var2).getBytes("ISO-8859-1");
                                 var39 = var6;
                                 var44 = var3++;
                                 var53 = (var7[0] & 255L) << 56
                                    | (var7[1] & 255L) << 48
                                    | (var7[2] & 255L) << 40
                                    | (var7[3] & 255L) << 32
                                    | (var7[4] & 255L) << 24
                                    | (var7[5] & 255L) << 16
                                    | (var7[6] & 255L) << 8
                                    | var7[7] & 255L;
                                 var59 = 0;
                              }
                           }
                        }
                        break;
                     default:
                        var37[var10001] = var61;
                        if (var13 < var16) {
                           continue label59;
                        }

                        var15 = "GÒ\u001dú7\u0093\u0080ñø\u0015Ýs\u0012£a¦";
                        var16 = "GÒ\u001dú7\u0093\u0080ñø\u0015Ýs\u0012£a¦".length();
                        var13 = 0;
                  }

                  byte var43 = var13;
                  var13 += 8;
                  var18 = var15.substring(var43, var13).getBytes("ISO-8859-1");
                  var37 = var17;
                  var10001 = var14++;
                  var50 = (var18[0] & 255L) << 56
                     | (var18[1] & 255L) << 48
                     | (var18[2] & 255L) << 40
                     | (var18[3] & 255L) << 32
                     | (var18[4] & 255L) << 24
                     | (var18[5] & 255L) << 16
                     | (var18[6] & 255L) << 8
                     | var18[7] & 255L;
                  var56 = 0;
               }
            }
         }

         var27 = var28.charAt(var26);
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
         if ((var5 = (int)Constants.ci<"c",2962>() & var0[var4]) < 192) {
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
      int var5 = var0 ^ (int)(var1 & (long)Constants.cl<"c",26754>()) ^ (int)Constants.ci<"c",2963>();
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])d.get(var3);
            if (var4 == null) {
               var4 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",15374>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",15375>()),
                  new IvParameterSpec(new byte[8])
               };
               d.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException((String)Constants.cs<"c",15376>(), var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = b[var5].getBytes((String)Constants.cs<"c",15377>());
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
            (String)Constants.cs<"c",15378>() + (String)Constants.cs<"c",15379>() + var1 + (String)Constants.cs<"c",15380>() + var2.toString(), var5
         );
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",26755>()) ^ (int)Constants.ci<"c",2964>();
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
                  Cipher.getInstance((String)Constants.cs<"c",15381>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",15382>()),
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
            throw new RuntimeException((String)Constants.cs<"c",15383>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",2965>()) << 24
            | (var10[5] & (int)Constants.ci<"c",2966>()) << 16
            | (var10[6] & (int)Constants.ci<"c",2967>()) << 8
            | var10[7] & (int)Constants.ci<"c",2968>();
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
            (String)Constants.cs<"c",15384>() + (String)Constants.cs<"c",15385>() + var1 + (String)Constants.cs<"c",15386>() + var2.toString(), var5
         );
      }
   }

   private static long c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",26756>()) ^ (int)Constants.ci<"c",2969>();
      if (i[var3] == null) {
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
         long var5 = h[var3];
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
         Object[] var9 = (Object[])j.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",15387>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",15388>()),
                  new IvParameterSpec(new byte[8])
               };
               j.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException((String)Constants.cs<"c",15389>(), var14);
         }

         long var15 = (var10[0] & (long)Constants.cl<"c",26757>()) << 56
            | (var10[1] & (long)Constants.cl<"c",26758>()) << 48
            | (var10[2] & (long)Constants.cl<"c",26759>()) << 40
            | (var10[3] & (long)Constants.cl<"c",26760>()) << 32
            | (var10[4] & (long)Constants.cl<"c",26761>()) << 24
            | (var10[5] & (long)Constants.cl<"c",26762>()) << 16
            | (var10[6] & (long)Constants.cl<"c",26763>()) << 8
            | var10[7] & (long)Constants.cl<"c",26764>();
         i[var3] = var15;
      }

      return i[var3];
   }

   private static long c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = c(var4, var5);
      MethodHandle var9 = MethodHandles.constant(long.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var9, 0, int.class, long.class));
      return var7;
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException(
            (String)Constants.cs<"c",15390>() + (String)Constants.cs<"c",15391>() + var1 + (String)Constants.cs<"c",15392>() + var2.toString(), var5
         );
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (l[var4] != null) {
         return var4;
      } else {
         Object var5 = k[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 39;
               case 1 -> 44;
               case 2 -> 49;
               case 3 -> 62;
               case 4 -> 51;
               case 5 -> 2;
               case 6 -> 30;
               case 7 -> 3;
               case 8 -> 25;
               case 9 -> 0;
               case 10 -> 1;
               case 11 -> 9;
               case 12 -> 8;
               case 13 -> 61;
               case 14 -> 60;
               case 15 -> 21;
               case 16 -> 33;
               case 17 -> 24;
               case 18 -> 38;
               case 19 -> 28;
               case 20 -> 59;
               case 21 -> 22;
               case 22 -> 5;
               case 23 -> 20;
               case 24 -> 13;
               case 25 -> 56;
               case 26 -> 45;
               case 27 -> 26;
               case 28 -> 50;
               case 29 -> 15;
               case 30 -> 17;
               case 31 -> 11;
               case 32 -> 10;
               case 33 -> 18;
               case 34 -> 41;
               case 35 -> 29;
               case 36 -> 58;
               case 37 -> 46;
               case 38 -> 37;
               case 39 -> 6;
               case 40 -> 31;
               case 41 -> 32;
               case 42 -> 7;
               case 43 -> 16;
               case 44 -> 53;
               case 45 -> 4;
               case 46 -> 14;
               case 47 -> 19;
               case 48 -> 63;
               case 49 -> 52;
               case 50 -> 34;
               case 51 -> 43;
               case 52 -> 12;
               case 53 -> 47;
               case 54 -> 54;
               case 55 -> 27;
               case 56 -> 23;
               case 57 -> 57;
               case 58 -> 36;
               case 59 -> 35;
               case 60 -> 48;
               case 61 -> 55;
               case 62 -> 42;
               default -> 40;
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

            l[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      Object[] var10000 = k;
      k[0] = (String)Constants.cs<"c",15393>();
      var10000[1] = (String)Constants.cs<"c",15394>();
      var10000[2] = (String)Constants.cs<"c",15395>();
      var10000[3] = int.class;
      l[3] = (String)Constants.cs<"c",15396>();
      var10000[4] = (String)Constants.cs<"c",15397>();
      var10000[5] = (String)Constants.cs<"c",15398>();
      var10000[6] = (String)Constants.cs<"c",15399>();
      var10000[7] = long.class;
      l[7] = (String)Constants.cs<"c",15400>();
      var10000[8] = (String)Constants.cs<"c",15401>();
      var10000[9] = (String)Constants.cs<"c",15402>();
      var10000[10] = (String)Constants.cs<"c",15403>();
      var10000[11] = float.class;
      l[11] = (String)Constants.cs<"c",15404>();
      var10000[12] = (String)Constants.cs<"c",15405>();
      var10000[13] = (String)Constants.cs<"c",15406>();
      var10000[14] = (String)Constants.cs<"c",15407>();
      var10000[15] = double.class;
      l[15] = (String)Constants.cs<"c",15408>();
      var10000[16] = (String)Constants.cs<"c",15409>();
      var10000[17] = (String)Constants.cs<"c",15410>();
      var10000[18] = (String)Constants.cs<"c",15411>();
      var10000[19] = (String)Constants.cs<"c",15412>();
      var10000[20] = (String)Constants.cs<"c",15413>();
      var10000[21] = boolean.class;
      l[21] = (String)Constants.cs<"c",15414>();
      var10000[22] = (String)Constants.cs<"c",15415>();
      var10000[23] = (String)Constants.cs<"c",15416>();
      var10000[24] = (String)Constants.cs<"c",15417>();
      var10000[25] = (String)Constants.cs<"c",15418>();
      var10000[26] = (String)Constants.cs<"c",15419>();
      var10000[27] = (String)Constants.cs<"c",15420>();
      var10000[28] = (String)Constants.cs<"c",15421>();
      var10000[29] = (String)Constants.cs<"c",15422>();
      var10000[30] = (String)Constants.cs<"c",15423>();
      var10000[31] = (String)Constants.cs<"c",15424>();
      var10000[32] = (String)Constants.cs<"c",15425>();
      var10000[33] = (String)Constants.cs<"c",15426>();
      var10000[34] = (String)Constants.cs<"c",15427>();
      var10000[35] = (String)Constants.cs<"c",15428>();
      var10000[36] = (String)Constants.cs<"c",15429>();
      var10000[37] = (String)Constants.cs<"c",15430>();
      var10000[38] = (String)Constants.cs<"c",15431>();
      var10000[39] = (String)Constants.cs<"c",15432>();
      var10000[40] = (String)Constants.cs<"c",15433>();
      var10000[41] = (String)Constants.cs<"c",15434>();
      var10000[42] = (String)Constants.cs<"c",15435>();
      var10000[43] = (String)Constants.cs<"c",15436>();
      var10000[44] = (String)Constants.cs<"c",15437>();
      var10000[45] = (String)Constants.cs<"c",15438>();
      var10000[46] = (String)Constants.cs<"c",15439>();
      var10000[47] = (String)Constants.cs<"c",15440>();
      var10000[48] = (String)Constants.cs<"c",15441>();
      var10000[49] = (String)Constants.cs<"c",15442>();
      var10000[50] = (String)Constants.cs<"c",15443>();
      var10000[51] = (String)Constants.cs<"c",15444>();
      var10000[52] = (String)Constants.cs<"c",15445>();
      var10000[53] = (String)Constants.cs<"c",15446>();
      var10000[54] = (String)Constants.cs<"c",15447>();
      var10000[55] = (String)Constants.cs<"c",15448>();
      var10000[56] = (String)Constants.cs<"c",15449>();
      var10000[57] = (String)Constants.cs<"c",15450>();
      var10000[58] = (String)Constants.cs<"c",15451>();
      var10000[59] = (String)Constants.cs<"c",15452>();
      var10000[60] = (String)Constants.cs<"c",15453>();
      var10000[61] = (String)Constants.cs<"c",15454>();
      var10000[62] = (String)Constants.cs<"c",15455>();
      var10000[63] = (String)Constants.cs<"c",15456>();
      var10000[64] = (String)Constants.cs<"c",15457>();
      var10000[65] = (String)Constants.cs<"c",15458>();
      var10000[66] = (String)Constants.cs<"c",15459>();
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = k[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(l[var4]);
            k[var4] = var5;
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = l[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               k[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     k[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",15460>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",15461>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",26765>(), 0L);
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = l[var4];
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
               k[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",15462>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",26766>(), 0L);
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
                     k[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",15463>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",15464>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",15465>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",26767>(), 0L);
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
         if (var8 != 226 && var8 != 'E' && var8 != 204 && var8 != 'R') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'a') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 243) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 226) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'E') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 204) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",15466>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",15467>()))
            .append((String)Constants.cs<"c",15468>())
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

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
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
            (String)Constants.cs<"c",15469>() + (String)Constants.cs<"c",15470>() + var1 + (String)Constants.cs<"c",15471>() + var2.toString(), var5
         );
      }
   }
}
