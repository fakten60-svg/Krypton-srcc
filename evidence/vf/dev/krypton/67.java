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

public class 67 extends 5u {
   private 4j 1;
   private 4X 2;
   private 4X 9;
   private 5r 5;
   private static final long b = dev.krypton.d.a(347247748863509660L, 8647204251626541219L, MethodHandles.lookup().lookupClass()).a(93874339990252L);
   private static final long[] c;
   private static final Integer[] d;
   private static final Map e = new HashMap(13);
   private static final Object[] i = new Object[49];
   private static final String[] j = new String[49];

   public _7/* $VF was: 67*/(long var1) {
      var1 = b ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",34588>()) & (long)Constants.cl<"c",34589>();
      super(var3);
   }

   @Override
   public native void _/* $VF was: 0*/(Object[] var1);

   @Override
   public native void _/* $VF was: 4*/();

   @Override
   public native void _/* $VF was: 3*/();

   @3T
   public void _/* $VF was: 4*/(4a param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/67.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34590 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34591 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34592 ]
      // 011: land
      // 012: lstore 4
      // 014: dup2
      // 015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34593 ]
      // 018: lxor
      // 019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34594 ]
      // 01c: land
      // 01d: lstore 6
      // 01f: dup2
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34595 ]
      // 023: lxor
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34596 ]
      // 027: land
      // 028: lstore 8
      // 02a: dup2
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34597 ]
      // 02e: lxor
      // 02f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34598 ]
      // 032: land
      // 033: lstore 10
      // 035: dup2
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34599 ]
      // 039: lxor
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34600 ]
      // 03d: land
      // 03e: lstore 12
      // 040: pop2
      // 041: invokestatic dev/krypton/1.6 ()[Ldev/krypton/0Z;
      // 044: astore 14
      // 046: aload 0
      // 047: aload 14
      // 049: ifnull 0df
      // 04c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34601 ]
      // 04f: lload 2
      // 050: invokedynamic È (Ljava/lang/Object;JJ)Ldev/krypton/5r; bsm=dev/krypton/67.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: lload 6
      // 057: bipush 1
      // 058: anewarray 94
      // 05b: dup_x2
      // 05c: dup_x2
      // 05d: pop
      // 05e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 061: bipush 0
      // 062: swap
      // 063: aastore
      // 064: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34602 ]
      // 067: lload 2
      // 068: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/67.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: ifeq 0b4
      // 070: goto 077
      // 073: invokestatic dev/krypton/67.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 076: athrow
      // 077: aload 0
      // 078: aload 14
      // 07a: ifnull 0df
      // 07d: goto 084
      // 080: invokestatic dev/krypton/67.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 083: athrow
      // 084: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34603 ]
      // 087: lload 2
      // 088: invokedynamic È (Ljava/lang/Object;JJ)Ldev/krypton/5r; bsm=dev/krypton/67.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: lload 4
      // 08f: bipush 1
      // 090: anewarray 94
      // 093: dup_x2
      // 094: dup_x2
      // 095: pop
      // 096: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 099: bipush 0
      // 09a: swap
      // 09b: aastore
      // 09c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34604 ]
      // 09f: lload 2
      // 0a0: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/67.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: ifeq 0b4
      // 0a8: goto 0af
      // 0ab: invokestatic dev/krypton/67.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ae: athrow
      // 0af: return
      // 0b0: invokestatic dev/krypton/67.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b3: athrow
      // 0b4: lload 12
      // 0b6: bipush 1
      // 0b7: bipush 0
      // 0b8: bipush 3
      // 0b9: anewarray 94
      // 0bc: dup_x1
      // 0bd: swap
      // 0be: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0c1: bipush 2
      // 0c2: swap
      // 0c3: aastore
      // 0c4: dup_x1
      // 0c5: swap
      // 0c6: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0c9: bipush 1
      // 0ca: swap
      // 0cb: aastore
      // 0cc: dup_x2
      // 0cd: dup_x2
      // 0ce: pop
      // 0cf: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d2: bipush 0
      // 0d3: swap
      // 0d4: aastore
      // 0d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34605 ]
      // 0d8: lload 2
      // 0d9: invokedynamic ø (Ljava/lang/Object;JJ)V bsm=dev/krypton/67.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: aload 0
      // 0df: aload 14
      // 0e1: ifnull 10a
      // 0e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34606 ]
      // 0e7: lload 2
      // 0e8: invokedynamic È (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/67.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: lload 8
      // 0ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34607 ]
      // 0f2: lload 2
      // 0f3: invokedynamic $ (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/67.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: ifeq 1f3
      // 0fb: goto 102
      // 0fe: invokestatic dev/krypton/67.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 101: athrow
      // 102: aload 0
      // 103: goto 10a
      // 106: invokestatic dev/krypton/67.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 109: athrow
      // 10a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34608 ]
      // 10d: lload 2
      // 10e: invokedynamic È (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/67.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34609 ]
      // 116: lload 2
      // 117: invokedynamic È (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/67.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34610 ]
      // 11f: lload 2
      // 120: invokedynamic $ (Ljava/lang/Object;JJ)F bsm=dev/krypton/67.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: fstore 15
      // 127: aload 14
      // 129: aload 0
      // 12a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34611 ]
      // 12d: lload 2
      // 12e: invokedynamic È (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/67.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34612 ]
      // 136: lload 2
      // 137: invokedynamic È (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/67.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34613 ]
      // 13f: lload 2
      // 140: invokedynamic $ (Ljava/lang/Object;JJ)F bsm=dev/krypton/67.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: fstore 16
      // 147: aload 0
      // 148: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34614 ]
      // 14b: lload 2
      // 14c: invokedynamic È (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/67.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: lload 10
      // 153: bipush 1
      // 154: anewarray 94
      // 157: dup_x2
      // 158: dup_x2
      // 159: pop
      // 15a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 15d: bipush 0
      // 15e: swap
      // 15f: aastore
      // 160: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34615 ]
      // 163: lload 2
      // 164: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=dev/krypton/67.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169: fstore 17
      // 16b: aload 0
      // 16c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34616 ]
      // 16f: lload 2
      // 170: invokedynamic È (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/67.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 175: lload 10
      // 177: bipush 1
      // 178: anewarray 94
      // 17b: dup_x2
      // 17c: dup_x2
      // 17d: pop
      // 17e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 181: bipush 0
      // 182: swap
      // 183: aastore
      // 184: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34617 ]
      // 187: lload 2
      // 188: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=dev/krypton/67.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18d: fstore 18
      // 18f: ifnull 1d5
      // 192: fload 15
      // 194: fload 17
      // 196: fcmpl
      // 197: ifne 1b0
      // 19a: goto 1a1
      // 19d: invokestatic dev/krypton/67.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1a0: athrow
      // 1a1: fload 16
      // 1a3: fload 18
      // 1a5: fcmpl
      // 1a6: ifeq 1f3
      // 1a9: goto 1b0
      // 1ac: invokestatic dev/krypton/67.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1af: athrow
      // 1b0: aload 0
      // 1b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34618 ]
      // 1b4: lload 2
      // 1b5: invokedynamic È (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/67.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34619 ]
      // 1bd: lload 2
      // 1be: invokedynamic È (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/67.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c3: fload 17
      // 1c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34620 ]
      // 1c8: lload 2
      // 1c9: invokedynamic $ (Ljava/lang/Object;FJJ)V bsm=dev/krypton/67.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ce: goto 1d5
      // 1d1: invokestatic dev/krypton/67.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1d4: athrow
      // 1d5: aload 0
      // 1d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34621 ]
      // 1d9: lload 2
      // 1da: invokedynamic È (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/67.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34622 ]
      // 1e2: lload 2
      // 1e3: invokedynamic È (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/67.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e8: fload 18
      // 1ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34623 ]
      // 1ed: lload 2
      // 1ee: invokedynamic $ (Ljava/lang/Object;FJJ)V bsm=dev/krypton/67.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f3: return
   }

   static {
      a.b804821ee8d998c32.a.init(67.class, 143);
      b();
      long var0 = b ^ 135709857475825L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[4];
      int var5 = 0;
      String var6 = "Õ5\u007f\u0092\u009f\n4\u0088i#\fóî\u0085\u001am";
      int var7 = "Õ5\u007f\u0092\u009f\n4\u0088i#\fóî\u0085\u001am".length();
      byte var4 = 0;

      label23:
      while (true) {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         long[] var14 = var8;
         var10001 = var5++;
         long var17 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var10 = var17;
            byte[] var12 = var2.doFinal(
               new byte[]{
                  (byte)(var10 >>> 56),
                  (byte)(var10 >>> 48),
                  (byte)(var10 >>> 40),
                  (byte)(var10 >>> 32),
                  (byte)(var10 >>> 24),
                  (byte)(var10 >>> 16),
                  (byte)(var10 >>> 8),
                  (byte)var10
               }
            );
            long var21 = (var12[0] & 255L) << 56
               | (var12[1] & 255L) << 48
               | (var12[2] & 255L) << 40
               | (var12[3] & 255L) << 32
               | (var12[4] & 255L) << 24
               | (var12[5] & 255L) << 16
               | (var12[6] & 255L) << 8
               | var12[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var4 >= var7) {
                     c = var8;
                     d = new Integer[4];
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "\u0001;²\u009ba\u0015\u0095ï\u0091gs\rz\u0086\u008cÖ";
                  var7 = "\u0001;²\u009ba\u0015\u0095ï\u0091gs\rz\u0086\u008cÖ".length();
                  var4 = 0;
            }

            byte var16 = var4;
            var4 += 8;
            var9 = var6.substring(var16, var4).getBytes("ISO-8859-1");
            var14 = var8;
            var10001 = var5++;
            var17 = (var9[0] & 255L) << 56
               | (var9[1] & 255L) << 48
               | (var9[2] & 255L) << 40
               | (var9[3] & 255L) << 32
               | (var9[4] & 255L) << 24
               | (var9[5] & 255L) << 16
               | (var9[6] & 255L) << 8
               | var9[7] & 255L;
            var19 = 0;
         }
      }
   }

   private static 2Q a(2Q var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",34624>()) ^ (int)Constants.ci<"c",3841>();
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
                  Cipher.getInstance((String)Constants.cs<"c",20449>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",20450>()),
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
            throw new RuntimeException((String)Constants.cs<"c",20451>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",3842>()) << 24
            | (var10[5] & (int)Constants.ci<"c",3843>()) << 16
            | (var10[6] & (int)Constants.ci<"c",3844>()) << 8
            | var10[7] & (int)Constants.ci<"c",3845>();
         d[var3] = var15;
      }

      return d[var3];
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
            (String)Constants.cs<"c",20452>() + (String)Constants.cs<"c",20453>() + var1 + (String)Constants.cs<"c",20454>() + var2.toString(), var5
         );
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (j[var4] != null) {
         return var4;
      } else {
         Object var5 = i[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 35;
               case 1 -> 56;
               case 2 -> 8;
               case 3 -> 46;
               case 4 -> 27;
               case 5 -> 50;
               case 6 -> 42;
               case 7 -> 10;
               case 8 -> 18;
               case 9 -> 53;
               case 10 -> 34;
               case 11 -> 54;
               case 12 -> 11;
               case 13 -> 22;
               case 14 -> 48;
               case 15 -> 25;
               case 16 -> 33;
               case 17 -> 15;
               case 18 -> 12;
               case 19 -> 28;
               case 20 -> 31;
               case 21 -> 1;
               case 22 -> 32;
               case 23 -> 41;
               case 24 -> 7;
               case 25 -> 38;
               case 26 -> 6;
               case 27 -> 3;
               case 28 -> 24;
               case 29 -> 61;
               case 30 -> 58;
               case 31 -> 55;
               case 32 -> 47;
               case 33 -> 49;
               case 34 -> 26;
               case 35 -> 20;
               case 36 -> 62;
               case 37 -> 43;
               case 38 -> 29;
               case 39 -> 21;
               case 40 -> 39;
               case 41 -> 44;
               case 42 -> 60;
               case 43 -> 14;
               case 44 -> 59;
               case 45 -> 30;
               case 46 -> 36;
               case 47 -> 51;
               case 48 -> 45;
               case 49 -> 23;
               case 50 -> 57;
               case 51 -> 4;
               case 52 -> 2;
               case 53 -> 16;
               case 54 -> 17;
               case 55 -> 40;
               case 56 -> 0;
               case 57 -> 5;
               case 58 -> 19;
               case 59 -> 52;
               case 60 -> 63;
               case 61 -> 37;
               case 62 -> 13;
               default -> 9;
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

            j[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      Object[] var10000 = i;
      i[0] = (String)Constants.cs<"c",20455>();
      var10000[1] = (String)Constants.cs<"c",20456>();
      var10000[2] = (String)Constants.cs<"c",20457>();
      var10000[3] = (String)Constants.cs<"c",20458>();
      var10000[4] = void.class;
      j[4] = (String)Constants.cs<"c",20459>();
      var10000[5] = (String)Constants.cs<"c",20460>();
      var10000[6] = (String)Constants.cs<"c",20461>();
      var10000[7] = (String)Constants.cs<"c",20462>();
      var10000[8] = (String)Constants.cs<"c",20463>();
      var10000[9] = (String)Constants.cs<"c",20464>();
      var10000[10] = (String)Constants.cs<"c",20465>();
      var10000[11] = (String)Constants.cs<"c",20466>();
      var10000[12] = (String)Constants.cs<"c",20467>();
      var10000[13] = (String)Constants.cs<"c",20468>();
      var10000[14] = (String)Constants.cs<"c",20469>();
      var10000[15] = (String)Constants.cs<"c",20470>();
      var10000[16] = (String)Constants.cs<"c",20471>();
      var10000[17] = (String)Constants.cs<"c",20472>();
      var10000[18] = (String)Constants.cs<"c",20473>();
      var10000[19] = (String)Constants.cs<"c",20474>();
      var10000[20] = long.class;
      j[20] = (String)Constants.cs<"c",20475>();
      var10000[21] = boolean.class;
      j[21] = (String)Constants.cs<"c",20476>();
      var10000[22] = (String)Constants.cs<"c",20477>();
      var10000[23] = float.class;
      j[23] = (String)Constants.cs<"c",20478>();
      var10000[24] = (String)Constants.cs<"c",20479>();
      var10000[25] = (String)Constants.cs<"c",20480>();
      var10000[26] = (String)Constants.cs<"c",20481>();
      var10000[27] = (String)Constants.cs<"c",20482>();
      var10000[28] = (String)Constants.cs<"c",20483>();
      var10000[29] = (String)Constants.cs<"c",20484>();
      var10000[30] = (String)Constants.cs<"c",20485>();
      var10000[31] = (String)Constants.cs<"c",20486>();
      var10000[32] = (String)Constants.cs<"c",20487>();
      var10000[33] = (String)Constants.cs<"c",20488>();
      var10000[34] = (String)Constants.cs<"c",20489>();
      var10000[35] = (String)Constants.cs<"c",20490>();
      var10000[36] = (String)Constants.cs<"c",20491>();
      var10000[37] = (String)Constants.cs<"c",20492>();
      var10000[38] = (String)Constants.cs<"c",20493>();
      var10000[39] = (String)Constants.cs<"c",20494>();
      var10000[40] = (String)Constants.cs<"c",20495>();
      var10000[41] = (String)Constants.cs<"c",20496>();
      var10000[42] = (String)Constants.cs<"c",20497>();
      var10000[43] = (String)Constants.cs<"c",20498>();
      var10000[44] = (String)Constants.cs<"c",20499>();
      var10000[45] = (String)Constants.cs<"c",20500>();
      var10000[46] = (String)Constants.cs<"c",20501>();
      var10000[47] = (String)Constants.cs<"c",20502>();
      var10000[48] = (String)Constants.cs<"c",20503>();
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4]);
            i[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = d(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = j[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               i[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     i[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",20504>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",20505>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",34625>(), 0L);
            }
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = d(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = j[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = c(var23, var10, var15, var13, var14);
            if (var26 != null) {
               i[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",20506>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",34626>(), 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = d(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     i[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",20507>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",20508>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",20509>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",34627>(), 0L);
            }
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 200 && var8 != 237 && var8 != 'l' && var8 != 227) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == '$') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 248) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 200) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 237) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'l') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",20510>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",20511>()))
            .append((String)Constants.cs<"c",20512>())
            .append(var15.toString());
         throw new RuntimeException(var13.toString());
      }
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException(
            (String)Constants.cs<"c",20513>() + (String)Constants.cs<"c",20514>() + var1 + (String)Constants.cs<"c",20515>() + var2.toString(), var5
         );
      }
   }
}
