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

public class 7b {
   private double 4;
   private double 5;
   private long 6;
   private long 7;
   private boolean 1;
   private static final long a = dev.krypton.d.a(-17087235325524742L, 1952330018899904438L, MethodHandles.lookup().lookupClass()).a(237190639380742L);
   private static final long b;
   private static final long[] c;
   private static final Long[] d;
   private static final Map e;
   private static final Object[] f = new Object[18];
   private static final String[] g = new String[18];

   public _b/* $VF was: 7b*/(long var1) {
      var1 = a ^ var1;
      super();
      b<"l">(this, (double)Constants.cd<"c",2538>(), (long)Constants.cl<"c",44306>(), var1);
   }

   public void _/* $VF was: 9*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.OutOfMemoryError: Java heap space
      //   at java.base/java.util.ArrayList.grow(ArrayList.java:240)
      //   at java.base/java.util.ArrayList.grow(ArrayList.java:245)
      //   at java.base/java.util.ArrayList.add(ArrayList.java:484)
      //   at java.base/java.util.ArrayList.add(ArrayList.java:497)
      //   at org.jetbrains.java.decompiler.util.collections.VBStyleCollection.addWithKey(VBStyleCollection.java:58)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.GenericDominatorEngine.orderNodes(GenericDominatorEngine.java:33)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.GenericDominatorEngine.calcIDoms(GenericDominatorEngine.java:77)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.GenericDominatorEngine.initialize(GenericDominatorEngine.java:24)
      //   at org.jetbrains.java.decompiler.modules.decompiler.deobfuscator.ExceptionDeobfuscator.removeCircularRanges(ExceptionDeobfuscator.java:228)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:115)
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
      // 0c: getstatic dev/krypton/7b.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: aload 0
      // 13: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2539 ]
      // 16: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44307 ]
      // 19: lload 2
      // 1a: invokedynamic l (Ljava/lang/Object;DJJ)V bsm=dev/krypton/7b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f: aload 0
      // 20: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5264 ]
      // 22: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44308 ]
      // 25: lload 2
      // 26: lxor
      // 27: invokedynamic p (IJ)J bsm=dev/krypton/7b.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44309 ]
      // 2f: lload 2
      // 30: invokedynamic l (Ljava/lang/Object;JJJ)V bsm=dev/krypton/7b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: aload 0
      // 36: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5265 ]
      // 38: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44310 ]
      // 3b: lload 2
      // 3c: lxor
      // 3d: invokedynamic p (IJ)J bsm=dev/krypton/7b.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44311 ]
      // 45: lload 2
      // 46: invokedynamic l (Ljava/lang/Object;JJJ)V bsm=dev/krypton/7b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: aload 0
      // 4c: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2540 ]
      // 4f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44312 ]
      // 52: lload 2
      // 53: invokedynamic l (Ljava/lang/Object;DJJ)V bsm=dev/krypton/7b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: aload 0
      // 59: getstatic dev/krypton/7b.b J
      // 5c: l2i
      // 5d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44313 ]
      // 60: lload 2
      // 61: invokedynamic l (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/7b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: return
   }

   public void _/* $VF was: 5*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.code.cfg.ExceptionRangeCFG.isCircular()" because "range" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.graphToStatement(DomHelper.java:84)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:203)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 4
      // 003: aaload
      // 004: checkcast java/lang/Double
      // 007: invokevirtual java/lang/Double.doubleValue ()D
      // 00a: dstore 8
      // 00c: dup
      // 00d: bipush 2
      // 00e: aaload
      // 00f: checkcast java/lang/Long
      // 012: invokevirtual java/lang/Long.longValue ()J
      // 015: lstore 6
      // 017: dup
      // 018: bipush 3
      // 019: aaload
      // 01a: checkcast java/lang/Boolean
      // 01d: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 020: istore 14
      // 022: pop
      // 023: getstatic dev/krypton/7b.a J
      // 026: lload 6
      // 028: lxor
      // 029: lstore 6
      // 02b: lload 6
      // 02d: dup2
      // 02e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44314 ]
      // 031: lxor
      // 032: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44315 ]
      // 035: land
      // 036: lstore 15
      // 038: pop2
      // 039: invokestatic dev/krypton/2H.5 ()I
      // 03c: istore 17
      // 03e: aload 0
      // 03f: lconst_0
      // 040: aload 1
      // 041: bipush 1
      // 042: aaload
      // 043: checkcast java/lang/Long
      // 046: invokevirtual java/lang/Long.longValue ()J
      // 049: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44316 ]
      // 04c: lload 6
      // 04e: invokedynamic Ø (JJJJ)J bsm=dev/krypton/7b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44317 ]
      // 056: lload 6
      // 058: invokedynamic l (Ljava/lang/Object;JJJ)V bsm=dev/krypton/7b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: aload 0
      // 05e: dload 8
      // 060: iload 17
      // 062: ifne 082
      // 065: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44318 ]
      // 068: lload 6
      // 06a: invokedynamic Ø (DJJ)Z bsm=dev/krypton/7b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: ifeq 0c6
      // 072: goto 079
      // 075: invokestatic dev/krypton/7b.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 078: athrow
      // 079: dload 8
      // 07b: goto 082
      // 07e: invokestatic dev/krypton/7b.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 081: athrow
      // 082: iload 17
      // 084: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44319 ]
      // 087: lload 6
      // 089: lcmp
      // 08a: iflt 0a9
      // 08d: ifne 0a7
      // 090: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2541 ]
      // 093: dcmpl
      // 094: iflt 0c6
      // 097: goto 09e
      // 09a: invokestatic dev/krypton/7b.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 09d: athrow
      // 09e: dload 8
      // 0a0: goto 0a7
      // 0a3: invokestatic dev/krypton/7b.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a6: athrow
      // 0a7: iload 17
      // 0a9: ifne 0c3
      // 0ac: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2542 ]
      // 0af: dcmpg
      // 0b0: ifgt 0c6
      // 0b3: goto 0ba
      // 0b6: invokestatic dev/krypton/7b.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b9: athrow
      // 0ba: dload 8
      // 0bc: goto 0c3
      // 0bf: invokestatic dev/krypton/7b.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c2: athrow
      // 0c3: goto 0c9
      // 0c6: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2543 ]
      // 0c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44320 ]
      // 0cc: lload 6
      // 0ce: invokedynamic l (Ljava/lang/Object;DJJ)V bsm=dev/krypton/7b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: aload 0
      // 0d4: iload 14
      // 0d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44321 ]
      // 0d9: lload 6
      // 0db: invokedynamic l (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/7b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: aload 0
      // 0e1: aload 0
      // 0e2: lconst_0
      // 0e3: aload 1
      // 0e4: bipush 0
      // 0e5: aaload
      // 0e6: checkcast java/lang/Long
      // 0e9: invokevirtual java/lang/Long.longValue ()J
      // 0ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44322 ]
      // 0ef: lload 6
      // 0f1: invokedynamic Ø (JJJJ)J bsm=dev/krypton/7b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: l2d
      // 0f7: iload 14
      // 0f9: ifeq 124
      // 0fc: lconst_0
      // 0fd: aload 1
      // 0fe: bipush 5
      // 0ff: aaload
      // 100: checkcast java/lang/Long
      // 103: invokevirtual java/lang/Long.longValue ()J
      // 106: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44323 ]
      // 109: lload 6
      // 10b: invokedynamic Ø (JJJJ)J bsm=dev/krypton/7b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: l2d
      // 111: aload 0
      // 112: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44324 ]
      // 115: lload 6
      // 117: invokedynamic ì (Ljava/lang/Object;JJ)D bsm=dev/krypton/7b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: dmul
      // 11d: goto 127
      // 120: invokestatic dev/krypton/7b.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 123: athrow
      // 124: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2544 ]
      // 127: dadd
      // 128: lload 15
      // 12a: bipush 2
      // 12b: anewarray 4
      // 12e: dup_x2
      // 12f: dup_x2
      // 130: pop
      // 131: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 134: bipush 1
      // 135: swap
      // 136: aastore
      // 137: dup_x2
      // 138: dup_x2
      // 139: pop
      // 13a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 13d: bipush 0
      // 13e: swap
      // 13f: aastore
      // 140: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44325 ]
      // 143: lload 6
      // 145: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/7b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44326 ]
      // 14d: lload 6
      // 14f: invokedynamic l (Ljava/lang/Object;DJJ)V bsm=dev/krypton/7b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: aload 0
      // 155: aload 1
      // 156: bipush 6
      // 158: aaload
      // 159: checkcast java/lang/Long
      // 15c: invokevirtual java/lang/Long.longValue ()J
      // 15f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44327 ]
      // 162: lload 6
      // 164: invokedynamic l (Ljava/lang/Object;JJJ)V bsm=dev/krypton/7b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169: return
   }

   public long _/* $VF was: 2*/(Object[] var1) {
      long var4 = (Long)var1[1];
      long var2 = (Long)var1[0];
      var4 = a ^ var4;
      long var6 = (var4 ^ (long)Constants.cl<"c",44328>()) & (long)Constants.cl<"c",44329>();

      7b var10000;
      double var10001;
      double var10002;
      label17: {
         try {
            var10000 = this;
            var10001 = b<"ì">(this, (long)Constants.cl<"c",44330>(), var4);
            if (b<"ì">(this, (long)Constants.cl<"c",44331>(), var4)) {
               var10002 = b<"Ø">(0L, var2 - b<"ì">(this, (long)Constants.cl<"c",44332>(), var4), (long)Constants.cl<"c",44333>(), var4)
                  / (double)Constants.cd<"c",2545>()
                  * b<"ì">(this, (long)Constants.cl<"c",44334>(), var4);
               break label17;
            }
         } catch (2Q var8) {
            throw a(var8);
         }

         var10002 = (double)Constants.cd<"c",2546>();
      }

      var10001 += var10002;
      Object[] var10004 = new Object[]{null, var6};
      var10004[0] = var10001;
      return (long)b<"H">(var10000, var10004, (long)Constants.cl<"c",44335>(), var4);
   }

   private double _/* $VF was: 0*/(Object[] var1) {
      long var4 = (Long)var1[1];
      double var2 = (Double)var1[0];
      var4 = a ^ var4;

      double var10000;
      try {
         var10000 = (double)Constants.cd<"c",2547>();
         if (b<"ì">(this, (long)Constants.cl<"c",44336>(), var4) > 0L) {
            return b<"Ø">(
               var10000,
               b<"Ø">(var2, b<"ì">(this, (long)Constants.cl<"c",44337>(), var4), (long)Constants.cl<"c",44338>(), var4),
               (long)Constants.cl<"c",44339>(),
               var4
            );
         }
      } catch (2Q var6) {
         throw a(var6);
      }

      return b<"Ø">(var10000, var2, (long)Constants.cl<"c",44339>(), var4);
   }

   static {
      a.b804821ee8d998c32.a.init(7b.class, 175);
      a();
      long var11 = a ^ 77856436038288L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var15 = -8498617159963707139L;
      byte[] var17 = var13.doFinal(
         new byte[]{
            (byte)(var15 >>> 56),
            (byte)(var15 >>> 48),
            (byte)(var15 >>> 40),
            (byte)(var15 >>> 32),
            (byte)(var15 >>> 24),
            (byte)(var15 >>> 16),
            (byte)(var15 >>> 8),
            (byte)var15
         }
      );
      long var21 = (var17[0] & 255L) << 56
         | (var17[1] & 255L) << 48
         | (var17[2] & 255L) << 40
         | (var17[3] & 255L) << 32
         | (var17[4] & 255L) << 24
         | (var17[5] & 255L) << 16
         | (var17[6] & 255L) << 8
         | var17[7] & 255L;
      int var10001 = -1;
      b = var21;
      e = new HashMap(13);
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
      String var4 = "\tk\u0096ë>#XÂW\u00990=ôéëÁ";
      int var5 = "\tk\u0096ë>#XÂW\u00990=ôéëÁ".length();
      byte var2 = 0;

      do {
         var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         var10001 = var3++;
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
         long var10004 = (var10[0] & 255L) << 56
            | (var10[1] & 255L) << 48
            | (var10[2] & 255L) << 40
            | (var10[3] & 255L) << 32
            | (var10[4] & 255L) << 24
            | (var10[5] & 255L) << 16
            | (var10[6] & 255L) << 8
            | var10[7] & 255L;
         byte var24 = -1;
         var6[var10001] = var10004;
      } while (var2 < var5);

      c = var6;
      d = new Long[2];
   }

   private static 2Q a(2Q var0) {
      return var0;
   }

   private static long a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",44340>()) ^ (int)Constants.ci<"c",5266>();
      if (d[var3] == null) {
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
         long var5 = c[var3];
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
         Object[] var9 = (Object[])e.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",26981>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",26982>()),
                  new IvParameterSpec(new byte[8])
               };
               e.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException((String)Constants.cs<"c",26983>(), var14);
         }

         long var15 = (var10[0] & (long)Constants.cl<"c",44341>()) << 56
            | (var10[1] & (long)Constants.cl<"c",44342>()) << 48
            | (var10[2] & (long)Constants.cl<"c",44343>()) << 40
            | (var10[3] & (long)Constants.cl<"c",44344>()) << 32
            | (var10[4] & (long)Constants.cl<"c",44345>()) << 24
            | (var10[5] & (long)Constants.cl<"c",44346>()) << 16
            | (var10[6] & (long)Constants.cl<"c",44347>()) << 8
            | var10[7] & (long)Constants.cl<"c",44348>();
         d[var3] = var15;
      }

      return d[var3];
   }

   private static native long a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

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
            (String)Constants.cs<"c",26984>() + (String)Constants.cs<"c",26985>() + var1 + (String)Constants.cs<"c",26986>() + var2.toString(), var5
         );
      }
   }

   private static native int a(long var0, long var2);

   private static void a() {
      Object[] var10000 = f;
      f[0] = (String)Constants.cs<"c",26987>();
      var10000[1] = double.class;
      g[1] = (String)Constants.cs<"c",26988>();
      var10000[2] = boolean.class;
      g[2] = (String)Constants.cs<"c",26989>();
      var10000[3] = (String)Constants.cs<"c",26990>();
      var10000[4] = long.class;
      g[4] = (String)Constants.cs<"c",26991>();
      var10000[5] = (String)Constants.cs<"c",26992>();
      var10000[6] = (String)Constants.cs<"c",26993>();
      var10000[7] = (String)Constants.cs<"c",26994>();
      var10000[8] = (String)Constants.cs<"c",26995>();
      var10000[9] = (String)Constants.cs<"c",26996>();
      var10000[10] = (String)Constants.cs<"c",26997>();
      var10000[11] = (String)Constants.cs<"c",26998>();
      var10000[12] = (String)Constants.cs<"c",26999>();
      var10000[13] = (String)Constants.cs<"c",27000>();
      var10000[14] = (String)Constants.cs<"c",27001>();
      var10000[15] = (String)Constants.cs<"c",27002>();
      var10000[16] = (String)Constants.cs<"c",27003>();
      var10000[17] = (String)Constants.cs<"c",27004>();
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4]);
            f[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static native Field a(Class var0, String var1, Class var2);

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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               f[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     f[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",27005>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",27006>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",44349>(), 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = g[var4];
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
               f[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",27007>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",44350>(), 0L);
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
                     f[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",27008>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",27009>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",27010>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",44351>(), 0L);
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
         if (var8 != 236 && var8 != 'l' && var8 != 214 && var8 != 217) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'H') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 216) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 236) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'l') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 214) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",27011>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",27012>()))
            .append((String)Constants.cs<"c",27013>())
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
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
            (String)Constants.cs<"c",27014>() + (String)Constants.cs<"c",27015>() + var1 + (String)Constants.cs<"c",27016>() + var2.toString(), var5
         );
      }
   }
}
