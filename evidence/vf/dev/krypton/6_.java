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

public class 6_ extends 5u {
   private static 6_ 3;
   private 4e 0;
   private 4e 9;
   private 4X 4;
   private 4X 5;
   private 4j 6;
   private static final long b = dev.krypton.d.a(5910546502742094343L, -4273341903295264259L, MethodHandles.lookup().lookupClass()).a(144408908101130L);
   private static final long[] c;
   private static final Integer[] d;
   private static final Map e = new HashMap(13);
   private static final Object[] i = new Object[62];
   private static final String[] j = new String[62];

   public __/* $VF was: 6_*/(long var1, short var3) {
      long var4 = (var1 << 16 | (long)var3 << 48 >>> 48) ^ b;
      long var6 = (var4 ^ (long)Constants.cl<"c",36458>()) & (long)Constants.cl<"c",36459>();
      super(var6);
   }

   @Override
   public native void _/* $VF was: 0*/(Object[] var1);

   public static 6_ _/* $VF was: 1*/(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = b ^ var1;
      return c<"w">((long)Constants.cl<"c",36460>(), var1);
   }

   public float _/* $VF was: 8*/(Object[] param1) {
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
      // 00c: getstatic dev/krypton/6_.b J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36461 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36462 ]
      // 01b: land
      // 01c: lstore 4
      // 01e: dup2
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36463 ]
      // 022: lxor
      // 023: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36464 ]
      // 026: land
      // 027: lstore 6
      // 029: dup2
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36465 ]
      // 02d: lxor
      // 02e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36466 ]
      // 031: land
      // 032: lstore 8
      // 034: dup2
      // 035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36467 ]
      // 038: lxor
      // 039: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36468 ]
      // 03c: land
      // 03d: lstore 10
      // 03f: pop2
      // 040: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 043: astore 12
      // 045: aload 0
      // 046: aload 12
      // 048: ifnonnull 075
      // 04b: lload 6
      // 04d: bipush 1
      // 04e: anewarray 99
      // 051: dup_x2
      // 052: dup_x2
      // 053: pop
      // 054: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 057: bipush 0
      // 058: swap
      // 059: aastore
      // 05a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36469 ]
      // 05d: lload 2
      // 05e: invokedynamic Ñ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: ifne 074
      // 066: goto 06d
      // 069: invokestatic dev/krypton/6_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 06c: athrow
      // 06d: ldc c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 528 ]
      // 06f: freturn
      // 070: invokestatic dev/krypton/6_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 073: athrow
      // 074: aload 0
      // 075: aload 12
      // 077: ifnonnull 1cb
      // 07a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36470 ]
      // 07d: lload 2
      // 07e: invokedynamic j (Ljava/lang/Object;JJ)Ldev/krypton/4e; bsm=dev/krypton/6_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: lload 4
      // 085: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36471 ]
      // 088: lload 2
      // 089: invokedynamic w (JJ)Ldev/krypton/4l; bsm=dev/krypton/6_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: bipush 2
      // 08f: anewarray 99
      // 092: dup_x1
      // 093: swap
      // 094: bipush 1
      // 095: swap
      // 096: aastore
      // 097: dup_x2
      // 098: dup_x2
      // 099: pop
      // 09a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 09d: bipush 0
      // 09e: swap
      // 09f: aastore
      // 0a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36472 ]
      // 0a3: lload 2
      // 0a4: invokedynamic Ñ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: ifeq 1ca
      // 0ac: goto 0b3
      // 0af: invokestatic dev/krypton/6_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b2: athrow
      // 0b3: aload 0
      // 0b4: lload 2
      // 0b5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36473 ]
      // 0b8: lcmp
      // 0b9: ifgt 0e3
      // 0bc: aload 12
      // 0be: ifnonnull 0e3
      // 0c1: goto 0c8
      // 0c4: invokestatic dev/krypton/6_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c7: athrow
      // 0c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36474 ]
      // 0cb: lload 2
      // 0cc: invokedynamic j (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: ifnull 13e
      // 0d4: goto 0db
      // 0d7: invokestatic dev/krypton/6_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0da: athrow
      // 0db: aload 0
      // 0dc: goto 0e3
      // 0df: invokestatic dev/krypton/6_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0e2: athrow
      // 0e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36475 ]
      // 0e6: lload 2
      // 0e7: invokedynamic j (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: lload 2
      // 0ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36476 ]
      // 0f0: lcmp
      // 0f1: ifgt 129
      // 0f4: aload 12
      // 0f6: ifnonnull 129
      // 0f9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36477 ]
      // 0fc: lload 2
      // 0fd: invokedynamic Ñ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/6_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: ifnull 13e
      // 105: goto 10c
      // 108: invokestatic dev/krypton/6_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 10b: athrow
      // 10c: aload 0
      // 10d: aload 12
      // 10f: ifnonnull 146
      // 112: goto 119
      // 115: invokestatic dev/krypton/6_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 118: athrow
      // 119: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36478 ]
      // 11c: lload 2
      // 11d: invokedynamic j (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: goto 129
      // 125: invokestatic dev/krypton/6_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 128: athrow
      // 129: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36479 ]
      // 12c: lload 2
      // 12d: invokedynamic Ñ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/6_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36480 ]
      // 135: lload 2
      // 136: invokedynamic Ñ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: ifne 145
      // 13e: ldc c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 529 ]
      // 140: freturn
      // 141: invokestatic dev/krypton/6_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 144: athrow
      // 145: aload 0
      // 146: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36481 ]
      // 149: lload 2
      // 14a: invokedynamic j (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36482 ]
      // 152: lload 2
      // 153: invokedynamic Ñ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/6_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36483 ]
      // 15b: lload 2
      // 15c: invokedynamic Ñ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: i2f
      // 162: aload 0
      // 163: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36484 ]
      // 166: lload 2
      // 167: invokedynamic j (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36485 ]
      // 16f: lload 2
      // 170: invokedynamic Ñ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/6_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 175: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36486 ]
      // 178: lload 2
      // 179: invokedynamic Ñ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17e: i2f
      // 17f: fdiv
      // 180: fstore 13
      // 182: ldc c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 530 ]
      // 184: ldc c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 531 ]
      // 186: fload 13
      // 188: aload 0
      // 189: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36487 ]
      // 18c: lload 2
      // 18d: invokedynamic j (Ljava/lang/Object;JJ)Ldev/krypton/4e; bsm=dev/krypton/6_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 192: lload 10
      // 194: bipush 1
      // 195: anewarray 99
      // 198: dup_x2
      // 199: dup_x2
      // 19a: pop
      // 19b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 19e: bipush 0
      // 19f: swap
      // 1a0: aastore
      // 1a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36488 ]
      // 1a4: lload 2
      // 1a5: invokedynamic Ñ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Enum; bsm=dev/krypton/6_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aa: checkcast dev/krypton/1s
      // 1ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36489 ]
      // 1b0: lload 2
      // 1b1: invokedynamic j (Ljava/lang/Object;JJ)F bsm=dev/krypton/6_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b6: fdiv
      // 1b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36490 ]
      // 1ba: lload 2
      // 1bb: invokedynamic L (FFJJ)F bsm=dev/krypton/6_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36491 ]
      // 1c3: lload 2
      // 1c4: invokedynamic L (FFJJ)F bsm=dev/krypton/6_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c9: freturn
      // 1ca: aload 0
      // 1cb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36492 ]
      // 1ce: lload 2
      // 1cf: invokedynamic j (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/6_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d4: lload 8
      // 1d6: bipush 1
      // 1d7: anewarray 99
      // 1da: dup_x2
      // 1db: dup_x2
      // 1dc: pop
      // 1dd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1e0: bipush 0
      // 1e1: swap
      // 1e2: aastore
      // 1e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36493 ]
      // 1e6: lload 2
      // 1e7: invokedynamic Ñ (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=dev/krypton/6_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ec: freturn
   }

   public float _/* $VF was: 9*/(Object[] param1) {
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
      // 0c: getstatic dev/krypton/6_.b J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36494 ]
      // 17: lxor
      // 18: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36495 ]
      // 1b: land
      // 1c: lstore 4
      // 1e: dup2
      // 1f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36496 ]
      // 22: lxor
      // 23: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36497 ]
      // 26: land
      // 27: lstore 6
      // 29: dup2
      // 2a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36498 ]
      // 2d: lxor
      // 2e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36499 ]
      // 31: land
      // 32: lstore 8
      // 34: pop2
      // 35: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 38: astore 10
      // 3a: aload 0
      // 3b: aload 10
      // 3d: ifnonnull 6a
      // 40: lload 6
      // 42: bipush 1
      // 43: anewarray 99
      // 46: dup_x2
      // 47: dup_x2
      // 48: pop
      // 49: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4c: bipush 0
      // 4d: swap
      // 4e: aastore
      // 4f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36500 ]
      // 52: lload 2
      // 53: invokedynamic Ñ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: ifeq a8
      // 5b: goto 62
      // 5e: invokestatic dev/krypton/6_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 61: athrow
      // 62: aload 0
      // 63: goto 6a
      // 66: invokestatic dev/krypton/6_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 69: athrow
      // 6a: aload 10
      // 6c: ifnonnull b0
      // 6f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36501 ]
      // 72: lload 2
      // 73: invokedynamic j (Ljava/lang/Object;JJ)Ldev/krypton/4e; bsm=dev/krypton/6_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: lload 4
      // 7a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36502 ]
      // 7d: lload 2
      // 7e: invokedynamic w (JJ)Ldev/krypton/4l; bsm=dev/krypton/6_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: bipush 2
      // 84: anewarray 99
      // 87: dup_x1
      // 88: swap
      // 89: bipush 1
      // 8a: swap
      // 8b: aastore
      // 8c: dup_x2
      // 8d: dup_x2
      // 8e: pop
      // 8f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 92: bipush 0
      // 93: swap
      // 94: aastore
      // 95: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36503 ]
      // 98: lload 2
      // 99: invokedynamic Ñ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e: ifeq af
      // a1: goto a8
      // a4: invokestatic dev/krypton/6_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // a7: athrow
      // a8: ldc c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 532 ]
      // aa: freturn
      // ab: invokestatic dev/krypton/6_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // ae: athrow
      // af: aload 0
      // b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36504 ]
      // b3: lload 2
      // b4: invokedynamic j (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/6_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b9: lload 8
      // bb: bipush 1
      // bc: anewarray 99
      // bf: dup_x2
      // c0: dup_x2
      // c1: pop
      // c2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // c5: bipush 0
      // c6: swap
      // c7: aastore
      // c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36505 ]
      // cb: lload 2
      // cc: invokedynamic Ñ (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=dev/krypton/6_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d1: freturn
   }

   public boolean _/* $VF was: 8*/(Object[] param1) {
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
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: pop
      // 00c: getstatic dev/krypton/6_.b J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36506 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36507 ]
      // 01b: land
      // 01c: lstore 4
      // 01e: dup2
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36508 ]
      // 022: lxor
      // 023: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36509 ]
      // 026: land
      // 027: lstore 6
      // 029: dup2
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36510 ]
      // 02d: lxor
      // 02e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36511 ]
      // 031: land
      // 032: lstore 8
      // 034: dup2
      // 035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36512 ]
      // 038: lxor
      // 039: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36513 ]
      // 03c: land
      // 03d: lstore 10
      // 03f: pop2
      // 040: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 043: astore 12
      // 045: aload 0
      // 046: aload 12
      // 048: ifnonnull 075
      // 04b: lload 4
      // 04d: bipush 1
      // 04e: anewarray 99
      // 051: dup_x2
      // 052: dup_x2
      // 053: pop
      // 054: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 057: bipush 0
      // 058: swap
      // 059: aastore
      // 05a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36514 ]
      // 05d: lload 2
      // 05e: invokedynamic Ñ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: ifeq 10a
      // 066: goto 06d
      // 069: invokestatic dev/krypton/6_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 06c: athrow
      // 06d: aload 0
      // 06e: goto 075
      // 071: invokestatic dev/krypton/6_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 074: athrow
      // 075: aload 12
      // 077: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36515 ]
      // 07a: lload 2
      // 07b: lcmp
      // 07c: ifle 0b7
      // 07f: ifnonnull 0a8
      // 082: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36516 ]
      // 085: lload 2
      // 086: invokedynamic j (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: lload 6
      // 08d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36517 ]
      // 090: lload 2
      // 091: invokedynamic Ñ (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: ifeq 10a
      // 099: goto 0a0
      // 09c: invokestatic dev/krypton/6_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 09f: athrow
      // 0a0: aload 0
      // 0a1: goto 0a8
      // 0a4: invokestatic dev/krypton/6_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a7: athrow
      // 0a8: lload 10
      // 0aa: bipush 1
      // 0ab: anewarray 99
      // 0ae: dup_x2
      // 0af: dup_x2
      // 0b0: pop
      // 0b1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b4: bipush 0
      // 0b5: swap
      // 0b6: aastore
      // 0b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36518 ]
      // 0ba: lload 2
      // 0bb: invokedynamic Ñ (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=dev/krypton/6_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 533 ]
      // 0c3: fcmpl
      // 0c4: aload 12
      // 0c6: ifnonnull 107
      // 0c9: ifne 106
      // 0cc: goto 0d3
      // 0cf: invokestatic dev/krypton/6_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d2: athrow
      // 0d3: aload 0
      // 0d4: lload 8
      // 0d6: bipush 1
      // 0d7: anewarray 99
      // 0da: dup_x2
      // 0db: dup_x2
      // 0dc: pop
      // 0dd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e0: bipush 0
      // 0e1: swap
      // 0e2: aastore
      // 0e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36519 ]
      // 0e6: lload 2
      // 0e7: invokedynamic Ñ (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=dev/krypton/6_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 534 ]
      // 0ef: fcmpl
      // 0f0: aload 12
      // 0f2: ifnonnull 107
      // 0f5: goto 0fc
      // 0f8: invokestatic dev/krypton/6_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0fb: athrow
      // 0fc: ifeq 10a
      // 0ff: goto 106
      // 102: invokestatic dev/krypton/6_.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 105: athrow
      // 106: bipush 1
      // 107: goto 10b
      // 10a: bipush 0
      // 10b: ireturn
   }

   public static float _/* $VF was: 0*/(Object[] var0) {
      float var1 = (Float)var0[1];
      long var3 = (Long)var0[2];
      float var2 = (Float)var0[0];
      var3 = b ^ var3;
      return (float)c<"L">(
         (double)Constants.cd<"c",2159>()
            * c<"L">(
               c<"L">(c<"L">(var2, (long)Constants.cl<"c",36520>(), var3) / (double)Constants.cd<"c",2160>(), (long)Constants.cl<"c",36521>(), var3) / var1,
               (long)Constants.cl<"c",36522>(),
               var3
            ),
         (long)Constants.cl<"c",36523>(),
         var3
      );
   }

   private Boolean _/* $VF was: 7*/(long var1) {
      var1 = b ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",36524>()) & (long)Constants.cl<"c",36525>();
      return c<"L">(
         c<"Ñ">(
            c<"j">(this, (long)Constants.cl<"c",36526>(), var1),
            new Object[]{var3, c<"w">((long)Constants.cl<"c",36527>(), var1)},
            (long)Constants.cl<"c",36528>(),
            var1
         ),
         (long)Constants.cl<"c",36529>(),
         var1
      );
   }

   private Boolean _/* $VF was: 9*/(long var1) {
      var1 = b ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",36530>()) & (long)Constants.cl<"c",36531>();
      return c<"L">(
         c<"Ñ">(
            c<"j">(this, (long)Constants.cl<"c",36532>(), var1),
            new Object[]{var3, c<"w">((long)Constants.cl<"c",36533>(), var1)},
            (long)Constants.cl<"c",36534>(),
            var1
         ),
         (long)Constants.cl<"c",36535>(),
         var1
      );
   }

   static {
      a.b804821ee8d998c32.a.init(6_.class, 33);
      b();
      long var0 = b ^ 108784705036527L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[6];
      int var5 = 0;
      String var6 = "\u0004ÒÃø\u0096\u0082)µ\u0081\t\u00adí\u0090\"\u00857Óê?T²\"¥é\u008c)|2vNÅ+";
      int var7 = "\u0004ÒÃø\u0096\u0082)µ\u0081\t\u00adí\u0090\"\u00857Óê?T²\"¥é\u008c)|2vNÅ+".length();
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
                     d = new Integer[6];
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "ë²gA\u0002ÀâÂ\u000epE(¦\u0010\u0095ê";
                  var7 = "ë²gA\u0002ÀâÂ\u000epE(¦\u0010\u0095ê".length();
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
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",36536>()) ^ (int)Constants.ci<"c",4203>();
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
                  Cipher.getInstance((String)Constants.cs<"c",21929>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",21930>()),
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
            throw new RuntimeException((String)Constants.cs<"c",21931>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",4204>()) << 24
            | (var10[5] & (int)Constants.ci<"c",4205>()) << 16
            | (var10[6] & (int)Constants.ci<"c",4206>()) << 8
            | var10[7] & (int)Constants.ci<"c",4207>();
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
            (String)Constants.cs<"c",21932>() + (String)Constants.cs<"c",21933>() + var1 + (String)Constants.cs<"c",21934>() + var2.toString(), var5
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
               case 0 -> 23;
               case 1 -> 13;
               case 2 -> 56;
               case 3 -> 40;
               case 4 -> 49;
               case 5 -> 37;
               case 6 -> 42;
               case 7 -> 36;
               case 8 -> 11;
               case 9 -> 27;
               case 10 -> 31;
               case 11 -> 47;
               case 12 -> 58;
               case 13 -> 5;
               case 14 -> 12;
               case 15 -> 8;
               case 16 -> 32;
               case 17 -> 9;
               case 18 -> 1;
               case 19 -> 51;
               case 20 -> 34;
               case 21 -> 18;
               case 22 -> 4;
               case 23 -> 60;
               case 24 -> 6;
               case 25 -> 19;
               case 26 -> 62;
               case 27 -> 26;
               case 28 -> 45;
               case 29 -> 29;
               case 30 -> 30;
               case 31 -> 15;
               case 32 -> 54;
               case 33 -> 46;
               case 34 -> 10;
               case 35 -> 24;
               case 36 -> 20;
               case 37 -> 22;
               case 38 -> 52;
               case 39 -> 2;
               case 40 -> 53;
               case 41 -> 63;
               case 42 -> 16;
               case 43 -> 50;
               case 44 -> 41;
               case 45 -> 0;
               case 46 -> 57;
               case 47 -> 44;
               case 48 -> 38;
               case 49 -> 35;
               case 50 -> 28;
               case 51 -> 39;
               case 52 -> 25;
               case 53 -> 7;
               case 54 -> 17;
               case 55 -> 59;
               case 56 -> 55;
               case 57 -> 3;
               case 58 -> 61;
               case 59 -> 43;
               case 60 -> 33;
               case 61 -> 48;
               case 62 -> 14;
               default -> 21;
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
      i[0] = (String)Constants.cs<"c",21935>();
      var10000[1] = (String)Constants.cs<"c",21936>();
      var10000[2] = boolean.class;
      j[2] = (String)Constants.cs<"c",21937>();
      var10000[3] = (String)Constants.cs<"c",21938>();
      var10000[4] = (String)Constants.cs<"c",21939>();
      var10000[5] = (String)Constants.cs<"c",21940>();
      var10000[6] = (String)Constants.cs<"c",21941>();
      var10000[7] = (String)Constants.cs<"c",21942>();
      var10000[8] = float.class;
      j[8] = (String)Constants.cs<"c",21943>();
      var10000[9] = (String)Constants.cs<"c",21944>();
      var10000[10] = (String)Constants.cs<"c",21945>();
      var10000[11] = (String)Constants.cs<"c",21946>();
      var10000[12] = (String)Constants.cs<"c",21947>();
      var10000[13] = (String)Constants.cs<"c",21948>();
      var10000[14] = int.class;
      j[14] = (String)Constants.cs<"c",21949>();
      var10000[15] = (String)Constants.cs<"c",21950>();
      var10000[16] = (String)Constants.cs<"c",21951>();
      var10000[17] = (String)Constants.cs<"c",21952>();
      var10000[18] = double.class;
      j[18] = (String)Constants.cs<"c",21953>();
      var10000[19] = (String)Constants.cs<"c",21954>();
      var10000[20] = (String)Constants.cs<"c",21955>();
      var10000[21] = long.class;
      j[21] = (String)Constants.cs<"c",21956>();
      var10000[22] = (String)Constants.cs<"c",21957>();
      var10000[23] = (String)Constants.cs<"c",21958>();
      var10000[24] = (String)Constants.cs<"c",21959>();
      var10000[25] = void.class;
      j[25] = (String)Constants.cs<"c",21960>();
      var10000[26] = (String)Constants.cs<"c",21961>();
      var10000[27] = (String)Constants.cs<"c",21962>();
      var10000[28] = (String)Constants.cs<"c",21963>();
      var10000[29] = (String)Constants.cs<"c",21964>();
      var10000[30] = (String)Constants.cs<"c",21965>();
      var10000[31] = (String)Constants.cs<"c",21966>();
      var10000[32] = (String)Constants.cs<"c",21967>();
      var10000[33] = (String)Constants.cs<"c",21968>();
      var10000[34] = (String)Constants.cs<"c",21969>();
      var10000[35] = (String)Constants.cs<"c",21970>();
      var10000[36] = (String)Constants.cs<"c",21971>();
      var10000[37] = (String)Constants.cs<"c",21972>();
      var10000[38] = (String)Constants.cs<"c",21973>();
      var10000[39] = (String)Constants.cs<"c",21974>();
      var10000[40] = (String)Constants.cs<"c",21975>();
      var10000[41] = (String)Constants.cs<"c",21976>();
      var10000[42] = (String)Constants.cs<"c",21977>();
      var10000[43] = (String)Constants.cs<"c",21978>();
      var10000[44] = (String)Constants.cs<"c",21979>();
      var10000[45] = (String)Constants.cs<"c",21980>();
      var10000[46] = (String)Constants.cs<"c",21981>();
      var10000[47] = (String)Constants.cs<"c",21982>();
      var10000[48] = (String)Constants.cs<"c",21983>();
      var10000[49] = (String)Constants.cs<"c",21984>();
      var10000[50] = (String)Constants.cs<"c",21985>();
      var10000[51] = (String)Constants.cs<"c",21986>();
      var10000[52] = (String)Constants.cs<"c",21987>();
      var10000[53] = (String)Constants.cs<"c",21988>();
      var10000[54] = (String)Constants.cs<"c",21989>();
      var10000[55] = (String)Constants.cs<"c",21990>();
      var10000[56] = (String)Constants.cs<"c",21991>();
      var10000[57] = (String)Constants.cs<"c",21992>();
      var10000[58] = (String)Constants.cs<"c",21993>();
      var10000[59] = (String)Constants.cs<"c",21994>();
      var10000[60] = (String)Constants.cs<"c",21995>();
      var10000[61] = (String)Constants.cs<"c",21996>();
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

            if (var12.getName().equals((String)Constants.cs<"c",21997>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",21998>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",36537>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",21999>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",36538>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",22000>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",22001>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",22002>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",36539>(), 0L);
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
         if (var8 != 'j' && var8 != 242 && var8 != 'w' && var8 != 'B') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 209) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'L') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'j') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 242) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'w') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",22003>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",22004>()))
            .append((String)Constants.cs<"c",22005>())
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
            (String)Constants.cs<"c",22006>() + (String)Constants.cs<"c",22007>() + var1 + (String)Constants.cs<"c",22008>() + var2.toString(), var5
         );
      }
   }
}
