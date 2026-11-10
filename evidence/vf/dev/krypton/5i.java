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
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class 5I extends 5u {
   private 4e 9;
   private 4h 3;
   private 4E 6;
   private 4j 1;
   private 4X 4;
   private 49 8;
   private int 85;
   private boolean 5;
   private boolean 2;
   private static final long b = dev.krypton.d.a(-665203948693283766L, -8745085311411263611L, MethodHandles.lookup().lookupClass()).a(144908616635349L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] i;
   private static final Integer[] j;
   private static final Map k;
   private static final Object[] o = new Object[154];
   private static final String[] p = new String[154];

   public _I/* $VF was: 5I*/(long var1) {
      var1 = b ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",24449>()) & (long)Constants.cl<"c",24450>();
      super(var3);
   }

   @Override
   public native void _/* $VF was: 0*/(Object[] var1);

   @Override
   public native void _/* $VF was: 4*/();

   @3T
   public void _/* $VF was: 2*/(24 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/5I.b J
      // 03: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24451 ]
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24452 ]
      // 0d: lxor
      // 0e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24453 ]
      // 11: land
      // 12: lstore 4
      // 14: pop2
      // 15: invokestatic dev/krypton/0U.0 ()[Ljava/lang/String;
      // 18: astore 6
      // 1a: aload 1
      // 1b: aload 6
      // 1d: ifnonnull 50
      // 20: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24454 ]
      // 23: lload 2
      // 24: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_11908; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24455 ]
      // 2c: lload 2
      // 2d: invokedynamic a (Ljava/lang/Object;JJ)I bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2727 ]
      // 34: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24456 ]
      // 37: lload 2
      // 38: lxor
      // 39: invokedynamic q (IJ)I bsm=dev/krypton/5I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: if_icmpne b7
      // 41: goto 48
      // 44: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 47: athrow
      // 48: aload 1
      // 49: goto 50
      // 4c: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4f: athrow
      // 50: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24457 ]
      // 53: lload 2
      // 54: invokedynamic ê (Ljava/lang/Object;JJ)I bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: aload 6
      // 5b: ifnonnull 92
      // 5e: bipush 1
      // 5f: if_icmpne b7
      // 62: goto 69
      // 65: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 68: athrow
      // 69: aload 0
      // 6a: aload 6
      // 6c: ifnonnull 96
      // 6f: goto 76
      // 72: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 75: athrow
      // 76: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24458 ]
      // 79: lload 2
      // 7a: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24459 ]
      // 82: lload 2
      // 83: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: instanceof dev/krypton/56
      // 8b: goto 92
      // 8e: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 91: athrow
      // 92: ifne b7
      // 95: aload 0
      // 96: lload 4
      // 98: bipush 0
      // 99: bipush 2
      // 9a: anewarray 135
      // 9d: dup_x1
      // 9e: swap
      // 9f: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // a2: bipush 1
      // a3: swap
      // a4: aastore
      // a5: dup_x2
      // a6: dup_x2
      // a7: pop
      // a8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // ab: bipush 0
      // ac: swap
      // ad: aastore
      // ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24460 ]
      // b1: lload 2
      // b2: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b7: return
   }

   @3T
   public void _/* $VF was: 9*/(4a param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/5I.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24461 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24462 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24463 ]
      // 011: land
      // 012: lstore 4
      // 014: dup2
      // 015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24464 ]
      // 018: lxor
      // 019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24465 ]
      // 01c: land
      // 01d: lstore 6
      // 01f: dup2
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24466 ]
      // 023: lxor
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24467 ]
      // 027: land
      // 028: lstore 8
      // 02a: dup2
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24468 ]
      // 02e: lxor
      // 02f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24469 ]
      // 032: land
      // 033: lstore 10
      // 035: dup2
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24470 ]
      // 039: lxor
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24471 ]
      // 03d: land
      // 03e: lstore 12
      // 040: dup2
      // 041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24472 ]
      // 044: lxor
      // 045: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24473 ]
      // 048: land
      // 049: lstore 14
      // 04b: dup2
      // 04c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24474 ]
      // 04f: lxor
      // 050: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24475 ]
      // 053: land
      // 054: lstore 16
      // 056: dup2
      // 057: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24476 ]
      // 05a: lxor
      // 05b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24477 ]
      // 05e: land
      // 05f: lstore 18
      // 061: dup2
      // 062: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24478 ]
      // 065: lxor
      // 066: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24479 ]
      // 069: land
      // 06a: lstore 20
      // 06c: pop2
      // 06d: invokestatic dev/krypton/0U.0 ()[Ljava/lang/String;
      // 070: astore 22
      // 072: aload 0
      // 073: aload 22
      // 075: ifnonnull 09a
      // 078: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24480 ]
      // 07b: lload 2
      // 07c: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24481 ]
      // 084: lload 2
      // 085: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: ifnonnull 099
      // 08d: goto 094
      // 090: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 093: athrow
      // 094: return
      // 095: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 098: athrow
      // 099: aload 0
      // 09a: aload 22
      // 09c: ifnonnull 0ce
      // 09f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24482 ]
      // 0a2: lload 2
      // 0a3: invokedynamic ê (Ljava/lang/Object;JJ)I bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: ifle 0cd
      // 0ab: goto 0b2
      // 0ae: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b1: athrow
      // 0b2: aload 0
      // 0b3: dup
      // 0b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24483 ]
      // 0b7: lload 2
      // 0b8: invokedynamic ê (Ljava/lang/Object;JJ)I bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: bipush 1
      // 0be: isub
      // 0bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24484 ]
      // 0c2: lload 2
      // 0c3: invokedynamic Æ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: return
      // 0c9: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0cc: athrow
      // 0cd: aload 0
      // 0ce: aload 22
      // 0d0: ifnonnull 3b3
      // 0d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24485 ]
      // 0d6: lload 2
      // 0d7: invokedynamic ê (Ljava/lang/Object;JJ)Ldev/krypton/4e; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: lload 12
      // 0de: bipush 1
      // 0df: anewarray 135
      // 0e2: dup_x2
      // 0e3: dup_x2
      // 0e4: pop
      // 0e5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e8: bipush 0
      // 0e9: swap
      // 0ea: aastore
      // 0eb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24486 ]
      // 0ee: lload 2
      // 0ef: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Enum; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: checkcast dev/krypton/2t
      // 0f7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24487 ]
      // 0fa: lload 2
      // 0fb: invokedynamic ø (JJ)Ldev/krypton/2t; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24488 ]
      // 103: lload 2
      // 104: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: ifeq 3ab
      // 10c: goto 113
      // 10f: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 112: athrow
      // 113: aload 0
      // 114: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24489 ]
      // 117: lload 2
      // 118: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24490 ]
      // 120: lload 2
      // 121: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24491 ]
      // 129: lload 2
      // 12a: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12f: astore 24
      // 131: aload 22
      // 133: ifnonnull 1cd
      // 136: aload 24
      // 138: instanceof net/minecraft/class_1707
      // 13b: ifeq 172
      // 13e: goto 145
      // 141: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 144: athrow
      // 145: aload 24
      // 147: checkcast net/minecraft/class_1707
      // 14a: astore 23
      // 14c: aload 23
      // 14e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24492 ]
      // 151: lload 2
      // 152: invokedynamic a (Ljava/lang/Object;JJ)I bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157: aload 22
      // 159: ifnonnull 1f4
      // 15c: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2728 ]
      // 15e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24493 ]
      // 161: lload 2
      // 162: lxor
      // 163: invokedynamic q (IJ)I bsm=dev/krypton/5I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168: if_icmpeq 1ce
      // 16b: goto 172
      // 16e: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 171: athrow
      // 172: aload 0
      // 173: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24494 ]
      // 176: lload 2
      // 177: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24495 ]
      // 17f: lload 2
      // 180: invokedynamic a (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: aload 0
      // 186: lload 14
      // 188: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 14238 ]
      // 18b: bipush 2
      // 18c: anewarray 135
      // 18f: dup_x1
      // 190: swap
      // 191: bipush 1
      // 192: swap
      // 193: aastore
      // 194: dup_x2
      // 195: dup_x2
      // 196: pop
      // 197: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 19a: bipush 0
      // 19b: swap
      // 19c: aastore
      // 19d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24496 ]
      // 1a0: lload 2
      // 1a1: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24497 ]
      // 1a9: lload 2
      // 1aa: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af: aload 0
      // 1b0: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2729 ]
      // 1b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24498 ]
      // 1b6: lload 2
      // 1b7: lxor
      // 1b8: invokedynamic q (IJ)I bsm=dev/krypton/5I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24499 ]
      // 1c0: lload 2
      // 1c1: invokedynamic Æ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c6: goto 1cd
      // 1c9: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1cc: athrow
      // 1cd: return
      // 1ce: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24500 ]
      // 1d1: lload 2
      // 1d2: invokedynamic ø (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d7: lload 4
      // 1d9: bipush 2
      // 1da: anewarray 135
      // 1dd: dup_x2
      // 1de: dup_x2
      // 1df: pop
      // 1e0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1e3: bipush 1
      // 1e4: swap
      // 1e5: aastore
      // 1e6: dup_x1
      // 1e7: swap
      // 1e8: bipush 0
      // 1e9: swap
      // 1ea: aastore
      // 1eb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24501 ]
      // 1ee: lload 2
      // 1ef: invokedynamic Ô (Ljava/lang/Object;JJ)I bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f4: aload 22
      // 1f6: ifnonnull 23c
      // 1f9: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2730 ]
      // 1fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24502 ]
      // 1ff: lload 2
      // 200: lxor
      // 201: invokedynamic q (IJ)I bsm=dev/krypton/5I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 206: if_icmple 33b
      // 209: goto 210
      // 20c: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 20f: athrow
      // 210: aload 0
      // 211: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24503 ]
      // 214: lload 2
      // 215: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24504 ]
      // 21d: lload 2
      // 21e: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 223: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24505 ]
      // 226: lload 2
      // 227: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24506 ]
      // 22f: lload 2
      // 230: invokedynamic ê (Ljava/lang/Object;JJ)I bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 235: goto 23c
      // 238: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 23b: athrow
      // 23c: istore 24
      // 23e: aload 22
      // 240: aload 0
      // 241: aload 0
      // 242: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24507 ]
      // 245: lload 2
      // 246: invokedynamic ê (Ljava/lang/Object;JJ)Ldev/krypton/4E; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24b: lload 8
      // 24d: bipush 1
      // 24e: anewarray 135
      // 251: dup_x2
      // 252: dup_x2
      // 253: pop
      // 254: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 257: bipush 0
      // 258: swap
      // 259: aastore
      // 25a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24508 ]
      // 25d: lload 2
      // 25e: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 263: lload 16
      // 265: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2731 ]
      // 268: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24509 ]
      // 26b: lload 2
      // 26c: lxor
      // 26d: invokedynamic q (IJ)I bsm=dev/krypton/5I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 272: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2732 ]
      // 275: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24510 ]
      // 278: lload 2
      // 279: lxor
      // 27a: invokedynamic q (IJ)I bsm=dev/krypton/5I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27f: bipush 4
      // 280: anewarray 135
      // 283: dup_x1
      // 284: swap
      // 285: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 288: bipush 3
      // 289: swap
      // 28a: aastore
      // 28b: dup_x1
      // 28c: swap
      // 28d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 290: bipush 2
      // 291: swap
      // 292: aastore
      // 293: dup_x2
      // 294: dup_x2
      // 295: pop
      // 296: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 299: bipush 1
      // 29a: swap
      // 29b: aastore
      // 29c: dup_x1
      // 29d: swap
      // 29e: bipush 0
      // 29f: swap
      // 2a0: aastore
      // 2a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24511 ]
      // 2a4: lload 2
      // 2a5: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2aa: astore 25
      // 2ac: ifnonnull 33a
      // 2af: aload 25
      // 2b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24512 ]
      // 2b4: lload 2
      // 2b5: invokedynamic a (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ba: ifne 323
      // 2bd: goto 2c4
      // 2c0: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2c3: athrow
      // 2c4: aload 0
      // 2c5: aload 22
      // 2c7: ifnonnull 30c
      // 2ca: goto 2d1
      // 2cd: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2d0: athrow
      // 2d1: iload 24
      // 2d3: aload 25
      // 2d5: lload 20
      // 2d7: bipush 3
      // 2d8: anewarray 135
      // 2db: dup_x2
      // 2dc: dup_x2
      // 2dd: pop
      // 2de: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2e1: bipush 2
      // 2e2: swap
      // 2e3: aastore
      // 2e4: dup_x1
      // 2e5: swap
      // 2e6: bipush 1
      // 2e7: swap
      // 2e8: aastore
      // 2e9: dup_x1
      // 2ea: swap
      // 2eb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2ee: bipush 0
      // 2ef: swap
      // 2f0: aastore
      // 2f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24513 ]
      // 2f4: lload 2
      // 2f5: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fa: ifeq 322
      // 2fd: goto 304
      // 300: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 303: athrow
      // 304: aload 0
      // 305: goto 30c
      // 308: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 30b: athrow
      // 30c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2733 ]
      // 30f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24514 ]
      // 312: lload 2
      // 313: lxor
      // 314: invokedynamic q (IJ)I bsm=dev/krypton/5I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 319: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24515 ]
      // 31c: lload 2
      // 31d: invokedynamic Æ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 322: return
      // 323: aload 0
      // 324: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2734 ]
      // 327: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24516 ]
      // 32a: lload 2
      // 32b: lxor
      // 32c: invokedynamic q (IJ)I bsm=dev/krypton/5I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 331: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24517 ]
      // 334: lload 2
      // 335: invokedynamic Æ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33a: return
      // 33b: aload 0
      // 33c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24518 ]
      // 33f: lload 2
      // 340: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 345: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24519 ]
      // 348: lload 2
      // 349: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_636; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34e: aload 0
      // 34f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24520 ]
      // 352: lload 2
      // 353: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 358: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24521 ]
      // 35b: lload 2
      // 35c: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 361: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24522 ]
      // 364: lload 2
      // 365: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24523 ]
      // 36d: lload 2
      // 36e: invokedynamic ê (Ljava/lang/Object;JJ)I bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 373: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2735 ]
      // 376: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24524 ]
      // 379: lload 2
      // 37a: lxor
      // 37b: invokedynamic q (IJ)I bsm=dev/krypton/5I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 380: bipush 0
      // 381: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24525 ]
      // 384: lload 2
      // 385: invokedynamic ø (JJ)Lnet/minecraft/class_1713; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38a: aload 0
      // 38b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24526 ]
      // 38e: lload 2
      // 38f: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 394: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24527 ]
      // 397: lload 2
      // 398: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24528 ]
      // 3a0: lload 2
      // 3a1: invokedynamic a (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a6: aload 22
      // 3a8: ifnull d7b
      // 3ab: aload 0
      // 3ac: goto 3b3
      // 3af: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3b2: athrow
      // 3b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24529 ]
      // 3b6: lload 2
      // 3b7: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24530 ]
      // 3bf: lload 2
      // 3c0: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24531 ]
      // 3c8: lload 2
      // 3c9: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ce: astore 24
      // 3d0: aload 24
      // 3d2: aload 22
      // 3d4: ifnonnull 3ed
      // 3d7: instanceof net/minecraft/class_1707
      // 3da: ifeq 3f7
      // 3dd: goto 3e4
      // 3e0: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3e3: athrow
      // 3e4: aload 24
      // 3e6: goto 3ed
      // 3e9: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3ec: athrow
      // 3ed: checkcast net/minecraft/class_1707
      // 3f0: astore 23
      // 3f2: aload 22
      // 3f4: ifnull 548
      // 3f7: aload 0
      // 3f8: lload 18
      // 3fa: bipush 1
      // 3fb: anewarray 135
      // 3fe: dup_x2
      // 3ff: dup_x2
      // 400: pop
      // 401: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 404: bipush 0
      // 405: swap
      // 406: aastore
      // 407: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24532 ]
      // 40a: lload 2
      // 40b: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 410: astore 24
      // 412: aload 24
      // 414: aload 22
      // 416: ifnonnull 483
      // 419: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2736 ]
      // 41c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24533 ]
      // 41f: lload 2
      // 420: lxor
      // 421: invokedynamic w (IJ)Ljava/lang/String; bsm=dev/krypton/5I.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 426: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24534 ]
      // 429: lload 2
      // 42a: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42f: ifeq 455
      // 432: goto 439
      // 435: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 438: athrow
      // 439: aload 0
      // 43a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2737 ]
      // 43d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24535 ]
      // 440: lload 2
      // 441: lxor
      // 442: invokedynamic q (IJ)I bsm=dev/krypton/5I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 447: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24536 ]
      // 44a: lload 2
      // 44b: invokedynamic Æ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 450: return
      // 451: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 454: athrow
      // 455: aload 0
      // 456: aload 22
      // 458: ifnonnull 531
      // 45b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24537 ]
      // 45e: lload 2
      // 45f: invokedynamic ê (Ljava/lang/Object;JJ)Ldev/krypton/49; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 464: lload 10
      // 466: bipush 1
      // 467: anewarray 135
      // 46a: dup_x2
      // 46b: dup_x2
      // 46c: pop
      // 46d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 470: bipush 0
      // 471: swap
      // 472: aastore
      // 473: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24538 ]
      // 476: lload 2
      // 477: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47c: goto 483
      // 47f: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 482: athrow
      // 483: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24539 ]
      // 486: lload 2
      // 487: invokedynamic a (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48c: ifne 4e3
      // 48f: new java/lang/StringBuilder
      // 492: dup
      // 493: invokespecial java/lang/StringBuilder.<init> ()V
      // 496: aload 24
      // 498: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24540 ]
      // 49b: lload 2
      // 49c: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a1: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 14239 ]
      // 4a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24541 ]
      // 4a7: lload 2
      // 4a8: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ad: aload 0
      // 4ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24542 ]
      // 4b1: lload 2
      // 4b2: invokedynamic ê (Ljava/lang/Object;JJ)Ldev/krypton/49; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b7: lload 10
      // 4b9: bipush 1
      // 4ba: anewarray 135
      // 4bd: dup_x2
      // 4be: dup_x2
      // 4bf: pop
      // 4c0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4c3: bipush 0
      // 4c4: swap
      // 4c5: aastore
      // 4c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24543 ]
      // 4c9: lload 2
      // 4ca: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24544 ]
      // 4d2: lload 2
      // 4d3: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24545 ]
      // 4db: lload 2
      // 4dc: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e1: astore 24
      // 4e3: aload 0
      // 4e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24546 ]
      // 4e7: lload 2
      // 4e8: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24547 ]
      // 4f0: lload 2
      // 4f1: invokedynamic a (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f6: new java/lang/StringBuilder
      // 4f9: dup
      // 4fa: invokespecial java/lang/StringBuilder.<init> ()V
      // 4fd: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2738 ]
      // 500: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24548 ]
      // 503: lload 2
      // 504: lxor
      // 505: invokedynamic w (IJ)Ljava/lang/String; bsm=dev/krypton/5I.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24549 ]
      // 50d: lload 2
      // 50e: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 513: aload 24
      // 515: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24550 ]
      // 518: lload 2
      // 519: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24551 ]
      // 521: lload 2
      // 522: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 527: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24552 ]
      // 52a: lload 2
      // 52b: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 530: aload 0
      // 531: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2739 ]
      // 534: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24553 ]
      // 537: lload 2
      // 538: lxor
      // 539: invokedynamic q (IJ)I bsm=dev/krypton/5I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24554 ]
      // 541: lload 2
      // 542: invokedynamic Æ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 547: return
      // 548: aload 23
      // 54a: aload 22
      // 54c: ifnonnull ab6
      // 54f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24555 ]
      // 552: lload 2
      // 553: invokedynamic a (Ljava/lang/Object;JJ)I bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 558: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2740 ]
      // 55b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24556 ]
      // 55e: lload 2
      // 55f: lxor
      // 560: invokedynamic q (IJ)I bsm=dev/krypton/5I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 565: if_icmpne ab4
      // 568: goto 56f
      // 56b: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 56e: athrow
      // 56f: aload 0
      // 570: aload 22
      // 572: ifnonnull 619
      // 575: goto 57c
      // 578: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 57b: athrow
      // 57c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24557 ]
      // 57f: lload 2
      // 580: invokedynamic ê (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 585: ifne 630
      // 588: goto 58f
      // 58b: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 58e: athrow
      // 58f: aload 0
      // 590: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24558 ]
      // 593: lload 2
      // 594: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 599: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24559 ]
      // 59c: lload 2
      // 59d: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_636; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a2: aload 0
      // 5a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24560 ]
      // 5a6: lload 2
      // 5a7: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24561 ]
      // 5af: lload 2
      // 5b0: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24562 ]
      // 5b8: lload 2
      // 5b9: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24563 ]
      // 5c1: lload 2
      // 5c2: invokedynamic ê (Ljava/lang/Object;JJ)I bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c7: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2741 ]
      // 5ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24564 ]
      // 5cd: lload 2
      // 5ce: lxor
      // 5cf: invokedynamic q (IJ)I bsm=dev/krypton/5I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d4: bipush 1
      // 5d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24565 ]
      // 5d8: lload 2
      // 5d9: invokedynamic ø (JJ)Lnet/minecraft/class_1713; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5de: aload 0
      // 5df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24566 ]
      // 5e2: lload 2
      // 5e3: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24567 ]
      // 5eb: lload 2
      // 5ec: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24568 ]
      // 5f4: lload 2
      // 5f5: invokedynamic a (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5fa: aload 0
      // 5fb: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2742 ]
      // 5fe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24569 ]
      // 601: lload 2
      // 602: lxor
      // 603: invokedynamic q (IJ)I bsm=dev/krypton/5I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 608: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24570 ]
      // 60b: lload 2
      // 60c: invokedynamic Æ (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 611: aload 0
      // 612: goto 619
      // 615: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 618: athrow
      // 619: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2743 ]
      // 61c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24571 ]
      // 61f: lload 2
      // 620: lxor
      // 621: invokedynamic q (IJ)I bsm=dev/krypton/5I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 626: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24572 ]
      // 629: lload 2
      // 62a: invokedynamic Æ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62f: return
      // 630: aload 23
      // 632: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2744 ]
      // 635: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24573 ]
      // 638: lload 2
      // 639: lxor
      // 63a: invokedynamic q (IJ)I bsm=dev/krypton/5I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24574 ]
      // 642: lload 2
      // 643: invokedynamic a (Ljava/lang/Object;IJJ)Lnet/minecraft/class_1735; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 648: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24575 ]
      // 64b: lload 2
      // 64c: invokedynamic a (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 651: astore 24
      // 653: aload 22
      // 655: ifnonnull 6b0
      // 658: aload 24
      // 65a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24576 ]
      // 65d: lload 2
      // 65e: invokedynamic ø (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 663: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24577 ]
      // 666: lload 2
      // 667: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66c: ifeq 6b1
      // 66f: goto 676
      // 672: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 675: athrow
      // 676: aload 0
      // 677: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2745 ]
      // 67a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24578 ]
      // 67d: lload 2
      // 67e: lxor
      // 67f: invokedynamic q (IJ)I bsm=dev/krypton/5I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 684: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24579 ]
      // 687: lload 2
      // 688: invokedynamic Æ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68d: aload 0
      // 68e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24580 ]
      // 691: lload 2
      // 692: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 697: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24581 ]
      // 69a: lload 2
      // 69b: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24582 ]
      // 6a3: lload 2
      // 6a4: invokedynamic a (Ljava/lang/Object;JJ)V bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a9: goto 6b0
      // 6ac: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6af: athrow
      // 6b0: return
      // 6b1: aload 0
      // 6b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24583 ]
      // 6b5: lload 2
      // 6b6: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6bb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24584 ]
      // 6be: lload 2
      // 6bf: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24585 ]
      // 6c7: lload 2
      // 6c8: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792$class_9635; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6cd: astore 25
      // 6cf: aload 24
      // 6d1: aload 25
      // 6d3: aload 0
      // 6d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24586 ]
      // 6d7: lload 2
      // 6d8: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6dd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24587 ]
      // 6e0: lload 2
      // 6e1: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24588 ]
      // 6e9: lload 2
      // 6ea: invokedynamic ø (JJ)Lnet/minecraft/class_1836$class_1837; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24589 ]
      // 6f2: lload 2
      // 6f3: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f8: astore 26
      // 6fa: aload 26
      // 6fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24590 ]
      // 6ff: lload 2
      // 700: invokedynamic a (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 705: astore 27
      // 707: aload 27
      // 709: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24591 ]
      // 70c: lload 2
      // 70d: invokedynamic a (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 712: ifeq 85a
      // 715: aload 27
      // 717: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24592 ]
      // 71a: lload 2
      // 71b: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 720: checkcast net/minecraft/class_2561
      // 723: astore 28
      // 725: aload 28
      // 727: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24593 ]
      // 72a: lload 2
      // 72b: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 730: astore 29
      // 732: aload 29
      // 734: aload 22
      // 736: ifnonnull 780
      // 739: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2746 ]
      // 73c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24594 ]
      // 73f: lload 2
      // 740: lxor
      // 741: invokedynamic w (IJ)Ljava/lang/String; bsm=dev/krypton/5I.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 746: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24595 ]
      // 749: lload 2
      // 74a: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74f: aload 22
      // 751: ifnonnull 85b
      // 754: goto 75b
      // 757: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 75a: athrow
      // 75b: ifeq 855
      // 75e: goto 765
      // 761: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 764: athrow
      // 765: aload 28
      // 767: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24596 ]
      // 76a: lload 2
      // 76b: invokedynamic a (Ljava/lang/Object;JJ)Lnet/minecraft/class_2583; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 770: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24597 ]
      // 773: lload 2
      // 774: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 779: goto 780
      // 77c: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 77f: athrow
      // 780: astore 30
      // 782: aload 22
      // 784: ifnonnull 854
      // 787: aload 30
      // 789: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2747 ]
      // 78c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24598 ]
      // 78f: lload 2
      // 790: lxor
      // 791: invokedynamic w (IJ)Ljava/lang/String; bsm=dev/krypton/5I.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 796: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24599 ]
      // 799: lload 2
      // 79a: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79f: ifne 7cb
      // 7a2: goto 7a9
      // 7a5: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7a8: athrow
      // 7a9: aload 29
      // 7ab: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2748 ]
      // 7ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24600 ]
      // 7b1: lload 2
      // 7b2: lxor
      // 7b3: invokedynamic w (IJ)Ljava/lang/String; bsm=dev/krypton/5I.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24601 ]
      // 7bb: lload 2
      // 7bc: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c1: ifeq 855
      // 7c4: goto 7cb
      // 7c7: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7ca: athrow
      // 7cb: aload 0
      // 7cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24602 ]
      // 7cf: lload 2
      // 7d0: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24603 ]
      // 7d8: lload 2
      // 7d9: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_636; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7de: aload 0
      // 7df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24604 ]
      // 7e2: lload 2
      // 7e3: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24605 ]
      // 7eb: lload 2
      // 7ec: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24606 ]
      // 7f4: lload 2
      // 7f5: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7fa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24607 ]
      // 7fd: lload 2
      // 7fe: invokedynamic ê (Ljava/lang/Object;JJ)I bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 803: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2749 ]
      // 806: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24608 ]
      // 809: lload 2
      // 80a: lxor
      // 80b: invokedynamic q (IJ)I bsm=dev/krypton/5I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 810: bipush 1
      // 811: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24609 ]
      // 814: lload 2
      // 815: invokedynamic ø (JJ)Lnet/minecraft/class_1713; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81a: aload 0
      // 81b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24610 ]
      // 81e: lload 2
      // 81f: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 824: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24611 ]
      // 827: lload 2
      // 828: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24612 ]
      // 830: lload 2
      // 831: invokedynamic a (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 836: aload 0
      // 837: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2750 ]
      // 83a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24613 ]
      // 83d: lload 2
      // 83e: lxor
      // 83f: invokedynamic q (IJ)I bsm=dev/krypton/5I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 844: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24614 ]
      // 847: lload 2
      // 848: invokedynamic Æ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84d: goto 854
      // 850: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 853: athrow
      // 854: return
      // 855: aload 22
      // 857: ifnull 707
      // 85a: bipush 0
      // 85b: istore 27
      // 85d: bipush 0
      // 85e: istore 28
      // 860: iload 28
      // 862: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2751 ]
      // 865: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24615 ]
      // 868: lload 2
      // 869: lxor
      // 86a: invokedynamic q (IJ)I bsm=dev/krypton/5I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86f: if_icmpge 8f6
      // 872: aload 0
      // 873: aload 22
      // 875: ifnonnull a9d
      // 878: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24616 ]
      // 87b: lload 2
      // 87c: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 881: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24617 ]
      // 884: lload 2
      // 885: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24618 ]
      // 88d: lload 2
      // 88e: invokedynamic a (Ljava/lang/Object;JJ)Lnet/minecraft/class_1661; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 893: iload 28
      // 895: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24619 ]
      // 898: lload 2
      // 899: invokedynamic a (Ljava/lang/Object;IJJ)Lnet/minecraft/class_1799; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89e: aload 0
      // 89f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24620 ]
      // 8a2: lload 2
      // 8a3: invokedynamic ê (Ljava/lang/Object;JJ)Ldev/krypton/4h; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a8: lload 6
      // 8aa: bipush 1
      // 8ab: anewarray 135
      // 8ae: dup_x2
      // 8af: dup_x2
      // 8b0: pop
      // 8b1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 8b4: bipush 0
      // 8b5: swap
      // 8b6: aastore
      // 8b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24621 ]
      // 8ba: lload 2
      // 8bb: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24622 ]
      // 8c3: lload 2
      // 8c4: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c9: aload 22
      // 8cb: ifnonnull 8e0
      // 8ce: goto 8d5
      // 8d1: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 8d4: athrow
      // 8d5: ifeq 8e7
      // 8d8: goto 8df
      // 8db: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 8de: athrow
      // 8df: bipush 1
      // 8e0: istore 27
      // 8e2: aload 22
      // 8e4: ifnull 8f6
      // 8e7: iinc 28 1
      // 8ea: aload 22
      // 8ec: ifnull 860
      // 8ef: goto 8f6
      // 8f2: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 8f5: athrow
      // 8f6: iload 27
      // 8f8: aload 22
      // 8fa: ifnonnull 93b
      // 8fd: ifne 93a
      // 900: goto 907
      // 903: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 906: athrow
      // 907: aload 0
      // 908: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2752 ]
      // 90b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24623 ]
      // 90e: lload 2
      // 90f: lxor
      // 910: invokedynamic q (IJ)I bsm=dev/krypton/5I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 915: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24624 ]
      // 918: lload 2
      // 919: invokedynamic Æ (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 91e: aload 0
      // 91f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2753 ]
      // 922: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24625 ]
      // 925: lload 2
      // 926: lxor
      // 927: invokedynamic q (IJ)I bsm=dev/krypton/5I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24626 ]
      // 92f: lload 2
      // 930: invokedynamic Æ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 935: return
      // 936: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 939: athrow
      // 93a: bipush 0
      // 93b: istore 28
      // 93d: iload 28
      // 93f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2754 ]
      // 942: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24627 ]
      // 945: lload 2
      // 946: lxor
      // 947: invokedynamic q (IJ)I bsm=dev/krypton/5I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94c: if_icmpge a1a
      // 94f: aload 23
      // 951: iload 28
      // 953: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24628 ]
      // 956: lload 2
      // 957: invokedynamic a (Ljava/lang/Object;IJJ)Lnet/minecraft/class_1735; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 95c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24629 ]
      // 95f: lload 2
      // 960: invokedynamic a (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 965: aload 0
      // 966: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24630 ]
      // 969: lload 2
      // 96a: invokedynamic ê (Ljava/lang/Object;JJ)Ldev/krypton/4h; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96f: lload 6
      // 971: bipush 1
      // 972: anewarray 135
      // 975: dup_x2
      // 976: dup_x2
      // 977: pop
      // 978: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 97b: bipush 0
      // 97c: swap
      // 97d: aastore
      // 97e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24631 ]
      // 981: lload 2
      // 982: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 987: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24632 ]
      // 98a: lload 2
      // 98b: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 990: ifne 99a
      // 993: goto a12
      // 996: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 999: athrow
      // 99a: aload 0
      // 99b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24633 ]
      // 99e: lload 2
      // 99f: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24634 ]
      // 9a7: lload 2
      // 9a8: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_636; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9ad: aload 0
      // 9ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24635 ]
      // 9b1: lload 2
      // 9b2: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24636 ]
      // 9ba: lload 2
      // 9bb: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24637 ]
      // 9c3: lload 2
      // 9c4: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24638 ]
      // 9cc: lload 2
      // 9cd: invokedynamic ê (Ljava/lang/Object;JJ)I bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d2: iload 28
      // 9d4: bipush 1
      // 9d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24639 ]
      // 9d8: lload 2
      // 9d9: invokedynamic ø (JJ)Lnet/minecraft/class_1713; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9de: aload 0
      // 9df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24640 ]
      // 9e2: lload 2
      // 9e3: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24641 ]
      // 9eb: lload 2
      // 9ec: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24642 ]
      // 9f4: lload 2
      // 9f5: invokedynamic a (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9fa: aload 0
      // 9fb: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2755 ]
      // 9fe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24643 ]
      // a01: lload 2
      // a02: lxor
      // a03: invokedynamic q (IJ)I bsm=dev/krypton/5I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a08: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24644 ]
      // a0b: lload 2
      // a0c: invokedynamic Æ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a11: return
      // a12: iinc 28 1
      // a15: aload 22
      // a17: ifnull 93d
      // a1a: aload 0
      // a1b: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2756 ]
      // a1e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24645 ]
      // a21: lload 2
      // a22: lxor
      // a23: invokedynamic q (IJ)I bsm=dev/krypton/5I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a28: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24646 ]
      // a2b: lload 2
      // a2c: invokedynamic Æ (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a31: aload 0
      // a32: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24647 ]
      // a35: lload 2
      // a36: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a3b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24648 ]
      // a3e: lload 2
      // a3f: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_636; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a44: aload 0
      // a45: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24649 ]
      // a48: lload 2
      // a49: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24650 ]
      // a51: lload 2
      // a52: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a57: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24651 ]
      // a5a: lload 2
      // a5b: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a60: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24652 ]
      // a63: lload 2
      // a64: invokedynamic ê (Ljava/lang/Object;JJ)I bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a69: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2757 ]
      // a6c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24653 ]
      // a6f: lload 2
      // a70: lxor
      // a71: invokedynamic q (IJ)I bsm=dev/krypton/5I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a76: bipush 1
      // a77: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24654 ]
      // a7a: lload 2
      // a7b: invokedynamic ø (JJ)Lnet/minecraft/class_1713; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a80: aload 0
      // a81: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24655 ]
      // a84: lload 2
      // a85: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a8a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24656 ]
      // a8d: lload 2
      // a8e: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a93: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24657 ]
      // a96: lload 2
      // a97: invokedynamic a (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a9c: aload 0
      // a9d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2758 ]
      // aa0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24658 ]
      // aa3: lload 2
      // aa4: lxor
      // aa5: invokedynamic q (IJ)I bsm=dev/krypton/5I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aaa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24659 ]
      // aad: lload 2
      // aae: invokedynamic Æ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ab3: return
      // ab4: aload 23
      // ab6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24660 ]
      // ab9: lload 2
      // aba: invokedynamic a (Ljava/lang/Object;JJ)I bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // abf: aload 22
      // ac1: ifnonnull cd9
      // ac4: bipush 4
      // ac5: if_icmpne cce
      // ac8: goto acf
      // acb: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // ace: athrow
      // acf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24661 ]
      // ad2: lload 2
      // ad3: invokedynamic ø (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ad8: lload 4
      // ada: bipush 2
      // adb: anewarray 135
      // ade: dup_x2
      // adf: dup_x2
      // ae0: pop
      // ae1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // ae4: bipush 1
      // ae5: swap
      // ae6: aastore
      // ae7: dup_x1
      // ae8: swap
      // ae9: bipush 0
      // aea: swap
      // aeb: aastore
      // aec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24662 ]
      // aef: lload 2
      // af0: invokedynamic Ô (Ljava/lang/Object;JJ)I bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // af5: istore 24
      // af7: aload 22
      // af9: ifnonnull ccd
      // afc: iload 24
      // afe: ifle c9a
      // b01: goto b08
      // b04: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // b07: athrow
      // b08: aload 0
      // b09: aload 22
      // b0b: ifnonnull b86
      // b0e: goto b15
      // b11: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // b14: athrow
      // b15: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24663 ]
      // b18: lload 2
      // b19: invokedynamic ê (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b1e: ifeq b85
      // b21: goto b28
      // b24: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // b27: athrow
      // b28: iload 24
      // b2a: aload 22
      // b2c: ifnonnull bb6
      // b2f: goto b36
      // b32: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // b35: athrow
      // b36: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2759 ]
      // b39: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24664 ]
      // b3c: lload 2
      // b3d: lxor
      // b3e: invokedynamic q (IJ)I bsm=dev/krypton/5I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b43: if_icmpne b85
      // b46: goto b4d
      // b49: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // b4c: athrow
      // b4d: aload 0
      // b4e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2760 ]
      // b51: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24665 ]
      // b54: lload 2
      // b55: lxor
      // b56: invokedynamic q (IJ)I bsm=dev/krypton/5I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b5b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24666 ]
      // b5e: lload 2
      // b5f: invokedynamic Æ (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b64: aload 0
      // b65: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24667 ]
      // b68: lload 2
      // b69: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b6e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24668 ]
      // b71: lload 2
      // b72: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b77: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24669 ]
      // b7a: lload 2
      // b7b: invokedynamic a (Ljava/lang/Object;JJ)V bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b80: return
      // b81: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // b84: athrow
      // b85: aload 0
      // b86: aload 22
      // b88: ifnonnull cb7
      // b8b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24670 ]
      // b8e: lload 2
      // b8f: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b94: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24671 ]
      // b97: lload 2
      // b98: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b9d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24672 ]
      // ba0: lload 2
      // ba1: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ba6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24673 ]
      // ba9: lload 2
      // baa: invokedynamic ê (Ljava/lang/Object;JJ)I bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // baf: goto bb6
      // bb2: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // bb5: athrow
      // bb6: istore 25
      // bb8: aload 0
      // bb9: aload 0
      // bba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24674 ]
      // bbd: lload 2
      // bbe: invokedynamic ê (Ljava/lang/Object;JJ)Ldev/krypton/4h; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bc3: lload 6
      // bc5: bipush 1
      // bc6: anewarray 135
      // bc9: dup_x2
      // bca: dup_x2
      // bcb: pop
      // bcc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // bcf: bipush 0
      // bd0: swap
      // bd1: aastore
      // bd2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24675 ]
      // bd5: lload 2
      // bd6: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bdb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24676 ]
      // bde: lload 2
      // bdf: invokedynamic Ô (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // be4: lload 16
      // be6: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2761 ]
      // be9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24677 ]
      // bec: lload 2
      // bed: lxor
      // bee: invokedynamic q (IJ)I bsm=dev/krypton/5I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bf3: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2762 ]
      // bf6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24678 ]
      // bf9: lload 2
      // bfa: lxor
      // bfb: invokedynamic q (IJ)I bsm=dev/krypton/5I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c00: bipush 4
      // c01: anewarray 135
      // c04: dup_x1
      // c05: swap
      // c06: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // c09: bipush 3
      // c0a: swap
      // c0b: aastore
      // c0c: dup_x1
      // c0d: swap
      // c0e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // c11: bipush 2
      // c12: swap
      // c13: aastore
      // c14: dup_x2
      // c15: dup_x2
      // c16: pop
      // c17: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // c1a: bipush 1
      // c1b: swap
      // c1c: aastore
      // c1d: dup_x1
      // c1e: swap
      // c1f: bipush 0
      // c20: swap
      // c21: aastore
      // c22: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24679 ]
      // c25: lload 2
      // c26: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c2b: astore 26
      // c2d: aload 26
      // c2f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24680 ]
      // c32: lload 2
      // c33: invokedynamic a (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c38: ifne c9a
      // c3b: aload 0
      // c3c: aload 22
      // c3e: ifnonnull c83
      // c41: goto c48
      // c44: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // c47: athrow
      // c48: iload 25
      // c4a: aload 26
      // c4c: lload 20
      // c4e: bipush 3
      // c4f: anewarray 135
      // c52: dup_x2
      // c53: dup_x2
      // c54: pop
      // c55: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // c58: bipush 2
      // c59: swap
      // c5a: aastore
      // c5b: dup_x1
      // c5c: swap
      // c5d: bipush 1
      // c5e: swap
      // c5f: aastore
      // c60: dup_x1
      // c61: swap
      // c62: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // c65: bipush 0
      // c66: swap
      // c67: aastore
      // c68: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24681 ]
      // c6b: lload 2
      // c6c: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c71: ifeq c99
      // c74: goto c7b
      // c77: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // c7a: athrow
      // c7b: aload 0
      // c7c: goto c83
      // c7f: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // c82: athrow
      // c83: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2763 ]
      // c86: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24682 ]
      // c89: lload 2
      // c8a: lxor
      // c8b: invokedynamic q (IJ)I bsm=dev/krypton/5I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c90: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24683 ]
      // c93: lload 2
      // c94: invokedynamic Æ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c99: return
      // c9a: aload 0
      // c9b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24684 ]
      // c9e: lload 2
      // c9f: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ca4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24685 ]
      // ca7: lload 2
      // ca8: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24686 ]
      // cb0: lload 2
      // cb1: invokedynamic a (Ljava/lang/Object;JJ)V bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cb6: aload 0
      // cb7: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2764 ]
      // cba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24687 ]
      // cbd: lload 2
      // cbe: lxor
      // cbf: invokedynamic q (IJ)I bsm=dev/krypton/5I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cc4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24688 ]
      // cc7: lload 2
      // cc8: invokedynamic Æ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ccd: return
      // cce: aload 23
      // cd0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24689 ]
      // cd3: lload 2
      // cd4: invokedynamic a (Ljava/lang/Object;JJ)I bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cd9: bipush 3
      // cda: if_icmpne d7b
      // cdd: aload 0
      // cde: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24690 ]
      // ce1: lload 2
      // ce2: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ce7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24691 ]
      // cea: lload 2
      // ceb: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_636; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cf0: aload 0
      // cf1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24692 ]
      // cf4: lload 2
      // cf5: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cfa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24693 ]
      // cfd: lload 2
      // cfe: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d03: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24694 ]
      // d06: lload 2
      // d07: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d0c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24695 ]
      // d0f: lload 2
      // d10: invokedynamic ê (Ljava/lang/Object;JJ)I bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d15: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2765 ]
      // d18: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24696 ]
      // d1b: lload 2
      // d1c: lxor
      // d1d: invokedynamic q (IJ)I bsm=dev/krypton/5I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d22: bipush 1
      // d23: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24697 ]
      // d26: lload 2
      // d27: invokedynamic ø (JJ)Lnet/minecraft/class_1713; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d2c: aload 0
      // d2d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24698 ]
      // d30: lload 2
      // d31: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d36: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24699 ]
      // d39: lload 2
      // d3a: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d3f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24700 ]
      // d42: lload 2
      // d43: invokedynamic a (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d48: aload 0
      // d49: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2766 ]
      // d4c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24701 ]
      // d4f: lload 2
      // d50: lxor
      // d51: invokedynamic q (IJ)I bsm=dev/krypton/5I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d56: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24702 ]
      // d59: lload 2
      // d5a: invokedynamic Æ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d5f: aload 0
      // d60: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2767 ]
      // d63: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24703 ]
      // d66: lload 2
      // d67: lxor
      // d68: invokedynamic q (IJ)I bsm=dev/krypton/5I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d6d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24704 ]
      // d70: lload 2
      // d71: invokedynamic Æ (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d76: return
      // d77: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // d7a: athrow
      // d7b: aload 0
      // d7c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2768 ]
      // d7f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24705 ]
      // d82: lload 2
      // d83: lxor
      // d84: invokedynamic q (IJ)I bsm=dev/krypton/5I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d89: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24706 ]
      // d8c: lload 2
      // d8d: invokedynamic Æ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d92: return
   }

   private List _/* $VF was: 4*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 6
      // 00c: dup
      // 00d: bipush 1
      // 00e: aaload
      // 00f: checkcast java/lang/Long
      // 012: invokevirtual java/lang/Long.longValue ()J
      // 015: lstore 4
      // 017: dup
      // 018: bipush 3
      // 019: aaload
      // 01a: checkcast java/lang/Integer
      // 01d: invokevirtual java/lang/Integer.intValue ()I
      // 020: istore 3
      // 021: pop
      // 022: getstatic dev/krypton/5I.b J
      // 025: lload 4
      // 027: lxor
      // 028: lstore 4
      // 02a: new java/util/ArrayList
      // 02d: dup
      // 02e: invokespecial java/util/ArrayList.<init> ()V
      // 031: astore 8
      // 033: invokestatic dev/krypton/0U.0 ()[Ljava/lang/String;
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24707 ]
      // 039: lload 4
      // 03b: invokedynamic ø (JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: astore 9
      // 042: iload 6
      // 044: istore 10
      // 046: astore 7
      // 048: iload 10
      // 04a: iload 3
      // 04b: if_icmpge 182
      // 04e: aload 0
      // 04f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24708 ]
      // 052: lload 4
      // 054: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24709 ]
      // 05c: lload 4
      // 05e: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24710 ]
      // 066: lload 4
      // 068: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24711 ]
      // 070: lload 4
      // 072: invokedynamic a (Ljava/lang/Object;JJ)Lnet/minecraft/class_2371; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: iload 10
      // 079: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24712 ]
      // 07c: lload 4
      // 07e: invokedynamic a (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: checkcast net/minecraft/class_1799
      // 086: astore 11
      // 088: aload 7
      // 08a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24713 ]
      // 08d: lload 4
      // 08f: lcmp
      // 090: ifle 17f
      // 093: ifnonnull 17d
      // 096: aload 11
      // 098: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24714 ]
      // 09b: lload 4
      // 09d: invokedynamic a (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: ifne 17a
      // 0a5: goto 0ac
      // 0a8: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ab: athrow
      // 0ac: aload 1
      // 0ad: bipush 0
      // 0ae: aaload
      // 0af: checkcast java/util/Set
      // 0b2: aload 11
      // 0b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24715 ]
      // 0b7: lload 4
      // 0b9: invokedynamic a (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24716 ]
      // 0c1: lload 4
      // 0c3: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: aload 7
      // 0ca: ifnonnull 108
      // 0cd: goto 0d4
      // 0d0: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d3: athrow
      // 0d4: ifne 0e7
      // 0d7: goto 0de
      // 0da: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0dd: athrow
      // 0de: lload 4
      // 0e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24717 ]
      // 0e3: lcmp
      // 0e4: ifle 17a
      // 0e7: aload 9
      // 0e9: lload 4
      // 0eb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24718 ]
      // 0ee: lcmp
      // 0ef: ifgt 13f
      // 0f2: aload 7
      // 0f4: ifnonnull 13f
      // 0f7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24719 ]
      // 0fa: lload 4
      // 0fc: invokedynamic a (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: goto 108
      // 104: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 107: athrow
      // 108: ifeq 136
      // 10b: aload 11
      // 10d: lload 4
      // 10f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24720 ]
      // 112: lcmp
      // 113: ifge 138
      // 116: astore 9
      // 118: aload 7
      // 11a: aload 8
      // 11c: iload 10
      // 11e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24721 ]
      // 121: lload 4
      // 123: invokedynamic Ô (IJJ)Ljava/lang/Integer; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24722 ]
      // 12b: lload 4
      // 12d: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: pop
      // 133: ifnull 17a
      // 136: aload 9
      // 138: goto 13f
      // 13b: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 13e: athrow
      // 13f: aload 11
      // 141: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24723 ]
      // 144: lload 4
      // 146: invokedynamic Ô (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: aload 7
      // 14d: ifnonnull 179
      // 150: ifeq 17a
      // 153: goto 15a
      // 156: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 159: athrow
      // 15a: aload 8
      // 15c: iload 10
      // 15e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24724 ]
      // 161: lload 4
      // 163: invokedynamic Ô (IJJ)Ljava/lang/Integer; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24725 ]
      // 16b: lload 4
      // 16d: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: goto 179
      // 175: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 178: athrow
      // 179: pop
      // 17a: iinc 10 1
      // 17d: aload 7
      // 17f: ifnull 048
      // 182: aload 8
      // 184: lload 4
      // 186: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24726 ]
      // 189: lcmp
      // 18a: ifge 083
      // 18d: areturn
   }

   private boolean _/* $VF was: 6*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast java/util/List
      // 011: astore 4
      // 013: dup
      // 014: bipush 0
      // 015: aaload
      // 016: checkcast java/lang/Integer
      // 019: invokevirtual java/lang/Integer.intValue ()I
      // 01c: istore 5
      // 01e: pop
      // 01f: getstatic dev/krypton/5I.b J
      // 022: lload 2
      // 023: lxor
      // 024: lstore 2
      // 025: lload 2
      // 026: dup2
      // 027: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24727 ]
      // 02a: lxor
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24728 ]
      // 02e: land
      // 02f: lstore 6
      // 031: dup2
      // 032: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24729 ]
      // 035: lxor
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24730 ]
      // 039: land
      // 03a: lstore 8
      // 03c: pop2
      // 03d: invokestatic dev/krypton/0U.0 ()[Ljava/lang/String;
      // 040: astore 10
      // 042: aload 0
      // 043: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24731 ]
      // 046: lload 2
      // 047: invokedynamic ê (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: lload 6
      // 04e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24732 ]
      // 051: lload 2
      // 052: invokedynamic a (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: aload 10
      // 059: ifnonnull 084
      // 05c: ifeq 1de
      // 05f: goto 066
      // 062: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 065: athrow
      // 066: aload 4
      // 068: aload 10
      // 06a: ifnonnull 1e0
      // 06d: goto 074
      // 070: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 073: athrow
      // 074: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24733 ]
      // 077: lload 2
      // 078: invokedynamic a (Ljava/lang/Object;JJ)I bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: goto 084
      // 080: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 083: athrow
      // 084: bipush 1
      // 085: if_icmple 1de
      // 088: aload 4
      // 08a: bipush 0
      // 08b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24734 ]
      // 08e: lload 2
      // 08f: invokedynamic a (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: checkcast java/lang/Integer
      // 097: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24735 ]
      // 09a: lload 2
      // 09b: invokedynamic a (Ljava/lang/Object;JJ)I bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: istore 11
      // 0a2: aload 0
      // 0a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24736 ]
      // 0a6: lload 2
      // 0a7: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24737 ]
      // 0af: lload 2
      // 0b0: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_636; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: iload 5
      // 0b7: iload 11
      // 0b9: bipush 0
      // 0ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24738 ]
      // 0bd: lload 2
      // 0be: invokedynamic ø (JJ)Lnet/minecraft/class_1713; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: aload 0
      // 0c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24739 ]
      // 0c7: lload 2
      // 0c8: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24740 ]
      // 0d0: lload 2
      // 0d1: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24741 ]
      // 0d9: lload 2
      // 0da: invokedynamic a (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: bipush 1
      // 0e0: istore 12
      // 0e2: iload 12
      // 0e4: aload 4
      // 0e6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24742 ]
      // 0e9: lload 2
      // 0ea: invokedynamic a (Ljava/lang/Object;JJ)I bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: if_icmpge 162
      // 0f2: aload 0
      // 0f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24743 ]
      // 0f6: lload 2
      // 0f7: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24744 ]
      // 0ff: lload 2
      // 100: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_636; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: iload 5
      // 107: aload 4
      // 109: iload 12
      // 10b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24745 ]
      // 10e: lload 2
      // 10f: invokedynamic a (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: checkcast java/lang/Integer
      // 117: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24746 ]
      // 11a: lload 2
      // 11b: invokedynamic a (Ljava/lang/Object;JJ)I bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: aload 10
      // 122: ifnonnull 1b6
      // 125: bipush 0
      // 126: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24747 ]
      // 129: lload 2
      // 12a: invokedynamic ø (JJ)Lnet/minecraft/class_1713; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12f: aload 0
      // 130: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24748 ]
      // 133: lload 2
      // 134: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24749 ]
      // 13c: lload 2
      // 13d: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24750 ]
      // 145: lload 2
      // 146: invokedynamic a (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: aload 10
      // 14d: iinc 12 1
      // 150: ifnull 0e2
      // 153: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24751 ]
      // 156: lload 2
      // 157: lcmp
      // 158: iflt 1dc
      // 15b: goto 162
      // 15e: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 161: athrow
      // 162: aload 0
      // 163: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24752 ]
      // 166: lload 2
      // 167: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24753 ]
      // 16f: lload 2
      // 170: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_636; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 175: iload 5
      // 177: iload 11
      // 179: bipush 0
      // 17a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24754 ]
      // 17d: lload 2
      // 17e: invokedynamic ø (JJ)Lnet/minecraft/class_1713; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 183: aload 0
      // 184: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24755 ]
      // 187: lload 2
      // 188: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24756 ]
      // 190: lload 2
      // 191: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 196: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24757 ]
      // 199: lload 2
      // 19a: invokedynamic a (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: aload 0
      // 1a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24758 ]
      // 1a3: lload 2
      // 1a4: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24759 ]
      // 1ac: lload 2
      // 1ad: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_636; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b2: iload 5
      // 1b4: iload 11
      // 1b6: bipush 0
      // 1b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24760 ]
      // 1ba: lload 2
      // 1bb: invokedynamic ø (JJ)Lnet/minecraft/class_1713; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c0: aload 0
      // 1c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24761 ]
      // 1c4: lload 2
      // 1c5: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24762 ]
      // 1cd: lload 2
      // 1ce: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24763 ]
      // 1d6: lload 2
      // 1d7: invokedynamic a (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dc: bipush 1
      // 1dd: ireturn
      // 1de: aload 4
      // 1e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24764 ]
      // 1e3: lload 2
      // 1e4: invokedynamic a (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e9: astore 11
      // 1eb: aload 11
      // 1ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24765 ]
      // 1f0: lload 2
      // 1f1: invokedynamic a (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f6: ifeq 2b8
      // 1f9: aload 11
      // 1fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24766 ]
      // 1fe: lload 2
      // 1ff: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 204: checkcast java/lang/Integer
      // 207: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24767 ]
      // 20a: lload 2
      // 20b: invokedynamic a (Ljava/lang/Object;JJ)I bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 210: aload 10
      // 212: ifnonnull 2b9
      // 215: istore 12
      // 217: aload 0
      // 218: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24768 ]
      // 21b: lload 2
      // 21c: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 221: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24769 ]
      // 224: lload 2
      // 225: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_636; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22a: iload 5
      // 22c: iload 12
      // 22e: bipush 1
      // 22f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24770 ]
      // 232: lload 2
      // 233: invokedynamic ø (JJ)Lnet/minecraft/class_1713; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 238: aload 0
      // 239: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24771 ]
      // 23c: lload 2
      // 23d: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 242: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24772 ]
      // 245: lload 2
      // 246: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24773 ]
      // 24e: lload 2
      // 24f: invokedynamic a (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 254: aload 0
      // 255: aload 0
      // 256: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24774 ]
      // 259: lload 2
      // 25a: invokedynamic ê (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25f: lload 8
      // 261: bipush 1
      // 262: anewarray 135
      // 265: dup_x2
      // 266: dup_x2
      // 267: pop
      // 268: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 26b: bipush 0
      // 26c: swap
      // 26d: aastore
      // 26e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24775 ]
      // 271: lload 2
      // 272: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 277: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24776 ]
      // 27a: lload 2
      // 27b: invokedynamic Æ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 280: aload 0
      // 281: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24777 ]
      // 284: lload 2
      // 285: invokedynamic ê (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28a: lload 8
      // 28c: bipush 1
      // 28d: anewarray 135
      // 290: dup_x2
      // 291: dup_x2
      // 292: pop
      // 293: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 296: bipush 0
      // 297: swap
      // 298: aastore
      // 299: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24778 ]
      // 29c: lload 2
      // 29d: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a2: aload 10
      // 2a4: ifnonnull 2b2
      // 2a7: ifeq 2b3
      // 2aa: goto 2b1
      // 2ad: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2b0: athrow
      // 2b1: bipush 0
      // 2b2: ireturn
      // 2b3: aload 10
      // 2b5: ifnull 1eb
      // 2b8: bipush 1
      // 2b9: ireturn
   }

   private String _/* $VF was: 9*/(Object[] param1) {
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
      // 0c: getstatic dev/krypton/5I.b J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24779 ]
      // 17: lxor
      // 18: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24780 ]
      // 1b: land
      // 1c: lstore 4
      // 1e: pop2
      // 1f: invokestatic dev/krypton/0U.0 ()[Ljava/lang/String;
      // 22: astore 6
      // 24: aload 0
      // 25: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24781 ]
      // 28: lload 2
      // 29: invokedynamic ê (Ljava/lang/Object;JJ)Ldev/krypton/4h; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: lload 4
      // 30: bipush 1
      // 31: anewarray 135
      // 34: dup_x2
      // 35: dup_x2
      // 36: pop
      // 37: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3a: bipush 0
      // 3b: swap
      // 3c: aastore
      // 3d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24782 ]
      // 40: lload 2
      // 41: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: astore 7
      // 48: aload 7
      // 4a: aload 6
      // 4c: ifnonnull 7f
      // 4f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24783 ]
      // 52: lload 2
      // 53: invokedynamic ø (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24784 ]
      // 5b: lload 2
      // 5c: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: ifeq 7d
      // 64: goto 6b
      // 67: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6a: athrow
      // 6b: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2769 ]
      // 6e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24785 ]
      // 71: lload 2
      // 72: lxor
      // 73: invokedynamic w (IJ)Ljava/lang/String; bsm=dev/krypton/5I.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: areturn
      // 79: invokestatic dev/krypton/5I.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7c: athrow
      // 7d: aload 7
      // 7f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24786 ]
      // 82: lload 2
      // 83: invokedynamic a (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24787 ]
      // 8b: lload 2
      // 8c: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/5I.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 91: areturn
   }

   private Boolean _/* $VF was: 1*/(long var1, byte var3) {
      long var4 = (var1 << 8 | (long)var3 << 56 >>> 56) ^ b;
      long var6 = (var4 ^ (long)Constants.cl<"c",24788>()) & (long)Constants.cl<"c",24789>();
      return e<"Ô">(
         e<"a">(
            e<"ê">(this, (long)Constants.cl<"c",24790>(), var4),
            new Object[]{var6, e<"ø">((long)Constants.cl<"c",24791>(), var4)},
            (long)Constants.cl<"c",24792>(),
            var4
         ),
         (long)Constants.cl<"c",24793>(),
         var4
      );
   }

   private Boolean _/* $VF was: 8*/(long var1) {
      var1 = b ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",24794>()) & (long)Constants.cl<"c",24795>();
      return e<"Ô">(
         e<"a">(
            e<"ê">(this, (long)Constants.cl<"c",24796>(), var1),
            new Object[]{var3, e<"ø">((long)Constants.cl<"c",24797>(), var1)},
            (long)Constants.cl<"c",24798>(),
            var1
         ),
         (long)Constants.cl<"c",24799>(),
         var1
      );
   }

   private Boolean _/* $VF was: 9*/(long var1) {
      var1 = b ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",24800>()) & (long)Constants.cl<"c",24801>();
      String[] var5 = 0U.0();

      try {
         boolean var10000 = e<"a">(e<"ê">(this, (long)Constants.cl<"c",24802>(), var1), var3, (long)Constants.cl<"c",24803>(), var1);
         if (var5 != null) {
            return e<"Ô">(var10000, (long)Constants.cl<"c",24804>(), var1);
         }

         if (!var10000) {
            return e<"Ô">(true, (long)Constants.cl<"c",24804>(), var1);
         }
      } catch (2Q var6) {
         throw a(var6);
      }

      return e<"Ô">(false, (long)Constants.cl<"c",24804>(), var1);
   }

   static {
      a.b804821ee8d998c32.a.init(5I.class, 62);
      b();
      long var11 = b ^ 49166360293566L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[6];
      int var18 = 0;
      String var17 = "[Û\u001a{sª×¶\u001ez\u001d\u001f\u0099\u009de\u008b\u0010´Ñ\u0004z{\u009fVõí \u001eô<è*L\u0018É¹RU\u0013*=\u0091\u0086{.Íÿ»\u0013\f¢\u0016ÝÍ`D%j\u0010ð@\b¹\u008bµ\u008bC+Å\u009c³ì\u0089v%";
      int var19 = "[Û\u001a{sª×¶\u001ez\u001d\u001f\u0099\u009de\u008b\u0010´Ñ\u0004z{\u009fVõí \u001eô<è*L\u0018É¹RU\u0013*=\u0091\u0086{.Íÿ»\u0013\f¢\u0016ÝÍ`D%j\u0010ð@\b¹\u008bµ\u008bC+Å\u009c³ì\u0089v%"
         .length();
      char var16 = 16;
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var17.substring(++var24, var24 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var25.getBytes("ISO-8859-1"));
            String var36 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var36;
                  if ((var24 += var16) >= var19) {
                     c = var20;
                     d = new String[6];
                     k = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[35];
                     int var3 = 0;
                     String var4 = "\u0005ó\u0003ä;NQ\u0083óø»3Yd¼®ÆÀ\u001a\u008bò\u00adÊÆËÿÀc\u0095Cµ\u0015:G\u001e\u00027\u0090\u001fÄ\t\u009e.1º#îs\u0095.\u0013?\u0099D\u0097Ä«Ã\u009dãÏ<\u001c±)l5RÒHôÎ\u001dÍÈ \u0080Ü\u0095ìF\u00033à·æ±#FÞÚ\u0014A\u000e¾y¥\u0011È\u0014ÿ\u0004\u000bÃ\u0096Ð?\f\u0002>O®\u0084¤\u0013s\u008f#«À\u0081\u0012KÍ\u000e¬Ï\u0085ë4;QÖÓæÈUD,\u007ffÃS\\~¨Øñ^£\u0004Þ\u0080n=`×l³ÍÐÖÙ~Ï\u001c\rè8îXº¤ûX\u0016Æf\u0000ê\u009cPä£\u0014u¼ñ\u008f0yN\u0089\u009eþ\u0082ñ¤ër¨\u008e]\u001bN¸\u008eIÙÒ®\u009b(ÁÔ\u000e°£ô¹o\u009dð§6{º!2RÓ\u007fÿ\u0097ËN\u008aMj\u000föó/\u008d\u0014\u008a'0hq\u001b$P%\u008a»\u0002/J\u0094\u0094F\u0097\u0084";
                     int var5 = "\u0005ó\u0003ä;NQ\u0083óø»3Yd¼®ÆÀ\u001a\u008bò\u00adÊÆËÿÀc\u0095Cµ\u0015:G\u001e\u00027\u0090\u001fÄ\t\u009e.1º#îs\u0095.\u0013?\u0099D\u0097Ä«Ã\u009dãÏ<\u001c±)l5RÒHôÎ\u001dÍÈ \u0080Ü\u0095ìF\u00033à·æ±#FÞÚ\u0014A\u000e¾y¥\u0011È\u0014ÿ\u0004\u000bÃ\u0096Ð?\f\u0002>O®\u0084¤\u0013s\u008f#«À\u0081\u0012KÍ\u000e¬Ï\u0085ë4;QÖÓæÈUD,\u007ffÃS\\~¨Øñ^£\u0004Þ\u0080n=`×l³ÍÐÖÙ~Ï\u001c\rè8îXº¤ûX\u0016Æf\u0000ê\u009cPä£\u0014u¼ñ\u008f0yN\u0089\u009eþ\u0082ñ¤ër¨\u008e]\u001bN¸\u008eIÙÒ®\u009b(ÁÔ\u000e°£ô¹o\u009dð§6{º!2RÓ\u007fÿ\u0097ËN\u008aMj\u000föó/\u008d\u0014\u008a'0hq\u001b$P%\u008a»\u0002/J\u0094\u0094F\u0097\u0084"
                        .length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var10001 = var3++;
                        long var40 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var43 = -1;

                        while (true) {
                           long var8 = var40;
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
                           long var45 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var43) {
                              case 0:
                                 var28[var10001] = var45;
                                 if (var2 >= var5) {
                                    i = var6;
                                    j = new Integer[35];
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "ì<JBrÚbyì\u009b$\u009cµWwÀ";
                                 var5 = "ì<JBrÚbyì\u009b$\u009cµWwÀ".length();
                                 var2 = 0;
                           }

                           byte var34 = var2;
                           var2 += 8;
                           var7 = var4.substring(var34, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var10001 = var3++;
                           var40 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var43 = 0;
                        }
                     }
                  }

                  var16 = var17.charAt(var24);
                  break;
               default:
                  var20[var18++] = var36;
                  if ((var24 += var16) < var19) {
                     var16 = var17.charAt(var24);
                     continue label54;
                  }

                  var17 = "\r¢¬\u0083¾VØ\u0091Ñ«¹äç\\RÒ\u0010\"cûÓU\u0094\\Ö¿ð\u009a\u008b\u0010Üè%";
                  var19 = "\r¢¬\u0083¾VØ\u0091Ñ«¹äç\\RÒ\u0010\"cûÓU\u0094\\Ö¿ð\u009a\u008b\u0010Üè%".length();
                  var16 = 16;
                  var24 = -1;
            }

            var25 = var17.substring(++var24, var24 + var16);
            var10001 = 0;
         }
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
         if ((var5 = (int)Constants.ci<"c",2770>() & var0[var4]) < 192) {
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
      int var5 = var0 ^ (int)(var1 & (long)Constants.cl<"c",24805>()) ^ (int)Constants.ci<"c",2771>();
      if (d[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",14240>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",14241>()),
                  new IvParameterSpec(new byte[8])
               };
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException((String)Constants.cs<"c",14242>(), var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = c[var5].getBytes((String)Constants.cs<"c",14243>());
         d[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return d[var5];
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
            (String)Constants.cs<"c",14244>() + (String)Constants.cs<"c",14245>() + var1 + (String)Constants.cs<"c",14246>() + var2.toString(), var5
         );
      }
   }

   private static int c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",24806>()) ^ (int)Constants.ci<"c",2772>();
      if (j[var3] == null) {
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
         long var5 = i[var3];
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
         Object[] var9 = (Object[])k.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",14247>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",14248>()),
                  new IvParameterSpec(new byte[8])
               };
               k.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException((String)Constants.cs<"c",14249>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",2773>()) << 24
            | (var10[5] & (int)Constants.ci<"c",2774>()) << 16
            | (var10[6] & (int)Constants.ci<"c",2775>()) << 8
            | var10[7] & (int)Constants.ci<"c",2776>();
         j[var3] = var15;
      }

      return j[var3];
   }

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = c(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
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
            (String)Constants.cs<"c",14250>() + (String)Constants.cs<"c",14251>() + var1 + (String)Constants.cs<"c",14252>() + var2.toString(), var5
         );
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (p[var4] != null) {
         return var4;
      } else {
         Object var5 = o[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 10;
               case 1 -> 61;
               case 2 -> 47;
               case 3 -> 49;
               case 4 -> 57;
               case 5 -> 31;
               case 6 -> 9;
               case 7 -> 18;
               case 8 -> 1;
               case 9 -> 2;
               case 10 -> 20;
               case 11 -> 56;
               case 12 -> 7;
               case 13 -> 41;
               case 14 -> 54;
               case 15 -> 37;
               case 16 -> 16;
               case 17 -> 55;
               case 18 -> 26;
               case 19 -> 0;
               case 20 -> 28;
               case 21 -> 59;
               case 22 -> 52;
               case 23 -> 4;
               case 24 -> 19;
               case 25 -> 23;
               case 26 -> 22;
               case 27 -> 48;
               case 28 -> 53;
               case 29 -> 5;
               case 30 -> 58;
               case 31 -> 44;
               case 32 -> 25;
               case 33 -> 3;
               case 34 -> 21;
               case 35 -> 14;
               case 36 -> 29;
               case 37 -> 27;
               case 38 -> 12;
               case 39 -> 17;
               case 40 -> 46;
               case 41 -> 8;
               case 42 -> 43;
               case 43 -> 40;
               case 44 -> 34;
               case 45 -> 62;
               case 46 -> 60;
               case 47 -> 45;
               case 48 -> 11;
               case 49 -> 50;
               case 50 -> 13;
               case 51 -> 38;
               case 52 -> 35;
               case 53 -> 42;
               case 54 -> 24;
               case 55 -> 32;
               case 56 -> 51;
               case 57 -> 63;
               case 58 -> 33;
               case 59 -> 39;
               case 60 -> 30;
               case 61 -> 15;
               case 62 -> 36;
               default -> 6;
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

            p[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      Object[] var10000 = o;
      o[0] = (String)Constants.cs<"c",14253>();
      var10000[1] = (String)Constants.cs<"c",14254>();
      var10000[2] = (String)Constants.cs<"c",14255>();
      var10000[3] = (String)Constants.cs<"c",14256>();
      var10000[4] = (String)Constants.cs<"c",14257>();
      var10000[5] = void.class;
      p[5] = (String)Constants.cs<"c",14258>();
      var10000[6] = int.class;
      p[6] = (String)Constants.cs<"c",14259>();
      var10000[7] = (String)Constants.cs<"c",14260>();
      var10000[8] = (String)Constants.cs<"c",14261>();
      var10000[9] = (String)Constants.cs<"c",14262>();
      var10000[10] = (String)Constants.cs<"c",14263>();
      var10000[11] = (String)Constants.cs<"c",14264>();
      var10000[12] = (String)Constants.cs<"c",14265>();
      var10000[13] = (String)Constants.cs<"c",14266>();
      var10000[14] = (String)Constants.cs<"c",14267>();
      var10000[15] = (String)Constants.cs<"c",14268>();
      var10000[16] = (String)Constants.cs<"c",14269>();
      var10000[17] = (String)Constants.cs<"c",14270>();
      var10000[18] = (String)Constants.cs<"c",14271>();
      var10000[19] = (String)Constants.cs<"c",14272>();
      var10000[20] = (String)Constants.cs<"c",14273>();
      var10000[21] = (String)Constants.cs<"c",14274>();
      var10000[22] = (String)Constants.cs<"c",14275>();
      var10000[23] = (String)Constants.cs<"c",14276>();
      var10000[24] = (String)Constants.cs<"c",14277>();
      var10000[25] = (String)Constants.cs<"c",14278>();
      var10000[26] = long.class;
      p[26] = (String)Constants.cs<"c",14279>();
      var10000[27] = boolean.class;
      p[27] = (String)Constants.cs<"c",14280>();
      var10000[28] = (String)Constants.cs<"c",14281>();
      var10000[29] = (String)Constants.cs<"c",14282>();
      var10000[30] = (String)Constants.cs<"c",14283>();
      var10000[31] = (String)Constants.cs<"c",14284>();
      var10000[32] = (String)Constants.cs<"c",14285>();
      var10000[33] = (String)Constants.cs<"c",14286>();
      var10000[34] = (String)Constants.cs<"c",14287>();
      var10000[35] = (String)Constants.cs<"c",14288>();
      var10000[36] = (String)Constants.cs<"c",14289>();
      var10000[37] = (String)Constants.cs<"c",14290>();
      var10000[38] = (String)Constants.cs<"c",14291>();
      var10000[39] = (String)Constants.cs<"c",14292>();
      var10000[40] = (String)Constants.cs<"c",14293>();
      var10000[41] = (String)Constants.cs<"c",14294>();
      var10000[42] = (String)Constants.cs<"c",14295>();
      var10000[43] = (String)Constants.cs<"c",14296>();
      var10000[44] = (String)Constants.cs<"c",14297>();
      var10000[45] = (String)Constants.cs<"c",14298>();
      var10000[46] = (String)Constants.cs<"c",14299>();
      var10000[47] = (String)Constants.cs<"c",14300>();
      var10000[48] = (String)Constants.cs<"c",14301>();
      var10000[49] = (String)Constants.cs<"c",14302>();
      var10000[50] = (String)Constants.cs<"c",14303>();
      var10000[51] = (String)Constants.cs<"c",14304>();
      var10000[52] = (String)Constants.cs<"c",14305>();
      var10000[53] = (String)Constants.cs<"c",14306>();
      var10000[54] = (String)Constants.cs<"c",14307>();
      var10000[55] = (String)Constants.cs<"c",14308>();
      var10000[56] = (String)Constants.cs<"c",14309>();
      var10000[57] = (String)Constants.cs<"c",14310>();
      var10000[58] = (String)Constants.cs<"c",14311>();
      var10000[59] = (String)Constants.cs<"c",14312>();
      var10000[60] = (String)Constants.cs<"c",14313>();
      var10000[61] = (String)Constants.cs<"c",14314>();
      var10000[62] = (String)Constants.cs<"c",14315>();
      var10000[63] = (String)Constants.cs<"c",14316>();
      var10000[64] = (String)Constants.cs<"c",14317>();
      var10000[65] = (String)Constants.cs<"c",14318>();
      var10000[66] = (String)Constants.cs<"c",14319>();
      var10000[67] = (String)Constants.cs<"c",14320>();
      var10000[68] = (String)Constants.cs<"c",14321>();
      var10000[69] = (String)Constants.cs<"c",14322>();
      var10000[70] = (String)Constants.cs<"c",14323>();
      var10000[71] = (String)Constants.cs<"c",14324>();
      var10000[72] = (String)Constants.cs<"c",14325>();
      var10000[73] = (String)Constants.cs<"c",14326>();
      var10000[74] = (String)Constants.cs<"c",14327>();
      var10000[75] = (String)Constants.cs<"c",14328>();
      var10000[76] = (String)Constants.cs<"c",14329>();
      var10000[77] = (String)Constants.cs<"c",14330>();
      var10000[78] = (String)Constants.cs<"c",14331>();
      var10000[79] = (String)Constants.cs<"c",14332>();
      var10000[80] = (String)Constants.cs<"c",14333>();
      var10000[81] = (String)Constants.cs<"c",14334>();
      var10000[82] = (String)Constants.cs<"c",14335>();
      var10000[83] = (String)Constants.cs<"c",14336>();
      var10000[84] = (String)Constants.cs<"c",14337>();
      var10000[85] = (String)Constants.cs<"c",14338>();
      var10000[86] = (String)Constants.cs<"c",14339>();
      var10000[87] = (String)Constants.cs<"c",14340>();
      var10000[88] = (String)Constants.cs<"c",14341>();
      var10000[89] = (String)Constants.cs<"c",14342>();
      var10000[90] = (String)Constants.cs<"c",14343>();
      var10000[91] = (String)Constants.cs<"c",14344>();
      var10000[92] = (String)Constants.cs<"c",14345>();
      var10000[93] = (String)Constants.cs<"c",14346>();
      var10000[94] = (String)Constants.cs<"c",14347>();
      var10000[95] = (String)Constants.cs<"c",14348>();
      var10000[96] = (String)Constants.cs<"c",14349>();
      var10000[97] = (String)Constants.cs<"c",14350>();
      var10000[98] = (String)Constants.cs<"c",14351>();
      var10000[99] = (String)Constants.cs<"c",14352>();
      var10000[100] = (String)Constants.cs<"c",14353>();
      var10000[101] = (String)Constants.cs<"c",14354>();
      var10000[102] = (String)Constants.cs<"c",14355>();
      var10000[103] = (String)Constants.cs<"c",14356>();
      var10000[104] = (String)Constants.cs<"c",14357>();
      var10000[105] = (String)Constants.cs<"c",14358>();
      var10000[106] = (String)Constants.cs<"c",14359>();
      var10000[107] = (String)Constants.cs<"c",14360>();
      var10000[108] = (String)Constants.cs<"c",14361>();
      var10000[109] = (String)Constants.cs<"c",14362>();
      var10000[110] = (String)Constants.cs<"c",14363>();
      var10000[111] = (String)Constants.cs<"c",14364>();
      var10000[112] = (String)Constants.cs<"c",14365>();
      var10000[113] = (String)Constants.cs<"c",14366>();
      var10000[114] = (String)Constants.cs<"c",14367>();
      var10000[115] = (String)Constants.cs<"c",14368>();
      var10000[116] = (String)Constants.cs<"c",14369>();
      var10000[117] = (String)Constants.cs<"c",14370>();
      var10000[118] = (String)Constants.cs<"c",14371>();
      var10000[119] = (String)Constants.cs<"c",14372>();
      var10000[120] = (String)Constants.cs<"c",14373>();
      var10000[121] = (String)Constants.cs<"c",14374>();
      var10000[122] = (String)Constants.cs<"c",14375>();
      var10000[123] = (String)Constants.cs<"c",14376>();
      var10000[124] = (String)Constants.cs<"c",14377>();
      var10000[125] = (String)Constants.cs<"c",14378>();
      var10000[126] = (String)Constants.cs<"c",14379>();
      var10000[127] = (String)Constants.cs<"c",14380>();
      var10000[128] = (String)Constants.cs<"c",14381>();
      var10000[129] = (String)Constants.cs<"c",14382>();
      var10000[130] = (String)Constants.cs<"c",14383>();
      var10000[131] = (String)Constants.cs<"c",14384>();
      var10000[132] = (String)Constants.cs<"c",14385>();
      var10000[133] = (String)Constants.cs<"c",14386>();
      var10000[134] = (String)Constants.cs<"c",14387>();
      var10000[135] = (String)Constants.cs<"c",14388>();
      var10000[136] = (String)Constants.cs<"c",14389>();
      var10000[137] = (String)Constants.cs<"c",14390>();
      var10000[138] = (String)Constants.cs<"c",14391>();
      var10000[139] = (String)Constants.cs<"c",14392>();
      var10000[140] = (String)Constants.cs<"c",14393>();
      var10000[141] = (String)Constants.cs<"c",14394>();
      var10000[142] = (String)Constants.cs<"c",14395>();
      var10000[143] = (String)Constants.cs<"c",14396>();
      var10000[144] = (String)Constants.cs<"c",14397>();
      var10000[145] = (String)Constants.cs<"c",14398>();
      var10000[146] = (String)Constants.cs<"c",14399>();
      var10000[147] = (String)Constants.cs<"c",14400>();
      var10000[148] = (String)Constants.cs<"c",14401>();
      var10000[149] = (String)Constants.cs<"c",14402>();
      var10000[150] = (String)Constants.cs<"c",14403>();
      var10000[151] = (String)Constants.cs<"c",14404>();
      var10000[152] = (String)Constants.cs<"c",14405>();
      var10000[153] = (String)Constants.cs<"c",14406>();
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = o[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(p[var4]);
            o[var4] = var5;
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
      Object var5 = o[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = p[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               o[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     o[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",14407>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",14408>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",24807>(), 0L);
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

   private static native Method d(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = o[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = p[var4];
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
               o[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",14409>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",24808>(), 0L);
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
                     o[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",14410>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",14411>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",14412>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",24809>(), 0L);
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
         if (var8 != 234 && var8 != 198 && var8 != 248 && var8 != 'v') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'a') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 212) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 234) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 198) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 248) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",14413>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",14414>()))
            .append((String)Constants.cs<"c",14415>())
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

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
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
            (String)Constants.cs<"c",14416>() + (String)Constants.cs<"c",14417>() + var1 + (String)Constants.cs<"c",14418>() + var2.toString(), var5
         );
      }
   }
}
