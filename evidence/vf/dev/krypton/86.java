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

public class 86 extends 0L {
   private final 49 3;
   private static final 2l 6;
   private static final 2l 0;
   private static final 2l 8;
   private static final 2l 0d;
   private static final 2l 5;
   private static final float 0_ = 5.0F;
   private static final float 4 = 10.0F;
   private static final float 7 = 50.0F;
   private static final int 2;
   private static final long a = dev.krypton.d.a(8594439877751325689L, 7354614570184898859L, MethodHandles.lookup().lookupClass()).a(96633258273476L);
   private static final String[] d;
   private static final String[] e;
   private static final Map f = new HashMap(13);
   private static final long[] j;
   private static final Integer[] k;
   private static final Map l;
   private static final Object[] m = new Object[31];
   private static final String[] p = new String[31];

   public _6/* $VF was: 86*/(5M var1, long var2, 4q var4, int var5) {
      var2 = a ^ var2;
      long var6 = (var2 ^ (long)Constants.cl<"c",45445>()) & (long)Constants.cl<"c",45446>();
      super(var1, var4, var6, var5);
      this.3 = (49)var4;
   }

   @Override
   protected void _/* $VF was: 7*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 3
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 4
      // 0c: dup
      // 0d: bipush 0
      // 0e: aaload
      // 0f: checkcast dev/krypton/3h
      // 12: astore 3
      // 13: dup
      // 14: bipush 2
      // 15: aaload
      // 16: checkcast java/lang/Integer
      // 19: invokevirtual java/lang/Integer.intValue ()I
      // 1c: istore 6
      // 1e: dup
      // 1f: bipush 1
      // 20: aaload
      // 21: checkcast java/lang/Integer
      // 24: invokevirtual java/lang/Integer.intValue ()I
      // 27: istore 2
      // 28: pop
      // 29: lload 4
      // 2b: dup2
      // 2c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45447 ]
      // 2f: lxor
      // 30: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45448 ]
      // 33: land
      // 34: lstore 7
      // 36: dup2
      // 37: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45449 ]
      // 3a: lxor
      // 3b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45450 ]
      // 3e: land
      // 3f: lstore 9
      // 41: pop2
      // 42: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 45: astore 11
      // 47: aload 0
      // 48: aload 3
      // 49: iload 2
      // 4a: iload 6
      // 4c: aload 0
      // 4d: aload 11
      // 4f: ifnull 9e
      // 52: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45451 ]
      // 55: lload 4
      // 57: invokedynamic æ (Ljava/lang/Object;JJ)Ldev/krypton/49; bsm=dev/krypton/86.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: lload 7
      // 5e: bipush 1
      // 5f: anewarray 107
      // 62: dup_x2
      // 63: dup_x2
      // 64: pop
      // 65: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 68: bipush 0
      // 69: swap
      // 6a: aastore
      // 6b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45452 ]
      // 6e: lload 4
      // 70: invokedynamic ó (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/86.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45453 ]
      // 78: lload 4
      // 7a: invokedynamic ó (Ljava/lang/Object;JJ)Z bsm=dev/krypton/86.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: ifeq 9d
      // 82: goto 89
      // 85: invokestatic dev/krypton/86.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 88: athrow
      // 89: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5367 ]
      // 8b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45454 ]
      // 8e: lload 4
      // 90: lxor
      // 91: invokedynamic n (IJ)Ljava/lang/String; bsm=dev/krypton/86.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96: goto c1
      // 99: invokestatic dev/krypton/86.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 9c: athrow
      // 9d: aload 0
      // 9e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45455 ]
      // a1: lload 4
      // a3: invokedynamic æ (Ljava/lang/Object;JJ)Ldev/krypton/49; bsm=dev/krypton/86.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a8: lload 7
      // aa: bipush 1
      // ab: anewarray 107
      // ae: dup_x2
      // af: dup_x2
      // b0: pop
      // b1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // b4: bipush 0
      // b5: swap
      // b6: aastore
      // b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45456 ]
      // ba: lload 4
      // bc: invokedynamic ó (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/86.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c1: lload 9
      // c3: bipush 5
      // c4: anewarray 107
      // c7: dup_x2
      // c8: dup_x2
      // c9: pop
      // ca: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // cd: bipush 4
      // ce: swap
      // cf: aastore
      // d0: dup_x1
      // d1: swap
      // d2: bipush 3
      // d3: swap
      // d4: aastore
      // d5: dup_x1
      // d6: swap
      // d7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // da: bipush 2
      // db: swap
      // dc: aastore
      // dd: dup_x1
      // de: swap
      // df: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // e2: bipush 1
      // e3: swap
      // e4: aastore
      // e5: dup_x1
      // e6: swap
      // e7: bipush 0
      // e8: swap
      // e9: aastore
      // ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45457 ]
      // ed: lload 4
      // ef: invokedynamic ó (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/86.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f4: return
   }

   private String _/* $VF was: 0*/(Object[] param1) {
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
      // 0e: checkcast java/lang/String
      // 11: astore 2
      // 12: pop
      // 13: getstatic dev/krypton/86.a J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 1c: astore 5
      // 1e: aload 2
      // 1f: aload 5
      // 21: ifnull 8e
      // 24: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45458 ]
      // 27: lload 3
      // 28: invokedynamic ó (Ljava/lang/Object;JJ)I bsm=dev/krypton/86.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5368 ]
      // 2f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45459 ]
      // 32: lload 3
      // 33: lxor
      // 34: invokedynamic m (IJ)I bsm=dev/krypton/86.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: if_icmpgt 49
      // 3c: goto 43
      // 3f: invokestatic dev/krypton/86.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 42: athrow
      // 43: aload 2
      // 44: areturn
      // 45: invokestatic dev/krypton/86.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 48: athrow
      // 49: new java/lang/StringBuilder
      // 4c: dup
      // 4d: invokespecial java/lang/StringBuilder.<init> ()V
      // 50: aload 2
      // 51: bipush 0
      // 52: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5369 ]
      // 54: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45460 ]
      // 57: lload 3
      // 58: lxor
      // 59: invokedynamic m (IJ)I bsm=dev/krypton/86.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45461 ]
      // 61: lload 3
      // 62: invokedynamic ó (Ljava/lang/Object;IIJJ)Ljava/lang/String; bsm=dev/krypton/86.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45462 ]
      // 6a: lload 3
      // 6b: invokedynamic ó (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/86.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5370 ]
      // 72: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45463 ]
      // 75: lload 3
      // 76: lxor
      // 77: invokedynamic n (IJ)Ljava/lang/String; bsm=dev/krypton/86.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45464 ]
      // 7f: lload 3
      // 80: invokedynamic ó (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/86.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45465 ]
      // 88: lload 3
      // 89: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/86.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: areturn
   }

   @Override
   public void _/* $VF was: 2*/(Object[] param1) {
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
      // 04: checkcast net/minecraft/class_11909
      // 07: astore 5
      // 09: dup
      // 0a: bipush 0
      // 0b: aaload
      // 0c: checkcast java/lang/Long
      // 0f: invokevirtual java/lang/Long.longValue ()J
      // 12: lstore 3
      // 13: dup
      // 14: bipush 2
      // 15: aaload
      // 16: checkcast java/lang/Boolean
      // 19: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1c: istore 2
      // 1d: pop
      // 1e: lload 3
      // 1f: dup2
      // 20: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45466 ]
      // 23: lxor
      // 24: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45467 ]
      // 27: land
      // 28: lstore 6
      // 2a: dup2
      // 2b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45468 ]
      // 2e: lxor
      // 2f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45469 ]
      // 32: land
      // 33: lstore 8
      // 35: dup2
      // 36: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45470 ]
      // 39: lxor
      // 3a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45471 ]
      // 3d: land
      // 3e: lstore 10
      // 40: pop2
      // 41: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 44: astore 12
      // 46: aload 0
      // 47: aload 12
      // 49: ifnull da
      // 4c: aload 5
      // 4e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45472 ]
      // 51: lload 3
      // 52: invokedynamic ó (Ljava/lang/Object;JJ)D bsm=dev/krypton/86.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: lload 6
      // 59: dup2_x2
      // 5a: pop2
      // 5b: aload 5
      // 5d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45473 ]
      // 60: lload 3
      // 61: invokedynamic ó (Ljava/lang/Object;JJ)D bsm=dev/krypton/86.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: bipush 3
      // 67: anewarray 107
      // 6a: dup_x2
      // 6b: dup_x2
      // 6c: pop
      // 6d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 70: bipush 2
      // 71: swap
      // 72: aastore
      // 73: dup_x2
      // 74: dup_x2
      // 75: pop
      // 76: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 79: bipush 1
      // 7a: swap
      // 7b: aastore
      // 7c: dup_x2
      // 7d: dup_x2
      // 7e: pop
      // 7f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 82: bipush 0
      // 83: swap
      // 84: aastore
      // 85: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45474 ]
      // 88: lload 3
      // 89: invokedynamic ó (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/86.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: ifeq d9
      // 91: goto 98
      // 94: invokestatic dev/krypton/86.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 97: athrow
      // 98: aload 5
      // 9a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45475 ]
      // 9d: lload 3
      // 9e: invokedynamic ó (Ljava/lang/Object;JJ)I bsm=dev/krypton/86.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a3: ifne d9
      // a6: goto ad
      // a9: invokestatic dev/krypton/86.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // ac: athrow
      // ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45476 ]
      // b0: lload 3
      // b1: invokedynamic ä (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/86.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b6: new dev/krypton/3b
      // b9: dup
      // ba: aload 0
      // bb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45477 ]
      // be: lload 3
      // bf: invokedynamic æ (Ljava/lang/Object;JJ)Ldev/krypton/49; bsm=dev/krypton/86.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c4: lload 8
      // c6: invokespecial dev/krypton/3b.<init> (Ldev/krypton/49;J)V
      // c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45478 ]
      // cc: lload 3
      // cd: invokedynamic ó (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/86.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d2: goto d9
      // d5: invokestatic dev/krypton/86.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // d8: athrow
      // d9: aload 0
      // da: lload 10
      // dc: aload 5
      // de: iload 2
      // df: bipush 3
      // e0: anewarray 107
      // e3: dup_x1
      // e4: swap
      // e5: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // e8: bipush 2
      // e9: swap
      // ea: aastore
      // eb: dup_x1
      // ec: swap
      // ed: bipush 1
      // ee: swap
      // ef: aastore
      // f0: dup_x2
      // f1: dup_x2
      // f2: pop
      // f3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // f6: bipush 0
      // f7: swap
      // f8: aastore
      // f9: invokespecial dev/krypton/0L.2 ([Ljava/lang/Object;)V
      // fc: return
   }

   static {
      long var20 = a ^ 126509340357680L;
      long var22 = (var20 ^ 327565811087387776L) & -4512547543285661729L;
      long var24 = (var20 ^ 4039800895305877045L) & -4256610489323880963L;
      b();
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
      String var15 = "ZO\u00123\u0015Aô\\\u0086oåbJ>-\u001e\u0010»0|K\u0099)m4â<ßÆ\u0099·²\u009c";
      int var17 = "ZO\u00123\u0015Aô\\\u0086oåbJ>-\u001e\u0010»0|K\u0099)m4â<ßÆ\u0099·²\u009c".length();
      char var14 = 16;
      int var13 = -1;

      while (true) {
         byte[] var19 = var11.doFinal(var15.substring(++var13, var13 + var14).getBytes("ISO-8859-1"));
         String var34 = b(var19).intern();
         int var10001 = -1;
         var18[var16++] = var34;
         if ((var13 += var14) >= var17) {
            d = var18;
            e = new String[2];
            l = new HashMap(13);
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var6 = new long[17];
            int var3 = 0;
            String var4 = "\t}\u001cNq»V\u00061Ê\u0097!cH¸\u0085\u001eT.'ÂçÕ\u0015D)ªà\nJ\u0014Bò¼Á?³\u0088$WÞwÊdQ¯ÚÀQß3àÆ$\rº@\u00865¥ó2R³6\u0000¾ÑywQ}Äßóp\u008fB]\u008fÉG¿\u008f\n¥û\u0014ä\u009aõj\u0080ü\u008b\u0080Ôïì0è\u008dmEo'Ã\u0015Ëæk\u008a\u009d5Uâ\u0016¯\u0095W";
            int var5 = "\t}\u001cNq»V\u00061Ê\u0097!cH¸\u0085\u001eT.'ÂçÕ\u0015D)ªà\nJ\u0014Bò¼Á?³\u0088$WÞwÊdQ¯ÚÀQß3àÆ$\rº@\u00865¥ó2R³6\u0000¾ÑywQ}Äßóp\u008fB]\u008fÉG¿\u008f\n¥û\u0014ä\u009aõj\u0080ü\u008b\u0080Ôïì0è\u008dmEo'Ã\u0015Ëæk\u008a\u009d5Uâ\u0016¯\u0095W"
               .length();
            byte var2 = 0;

            label32:
            while (true) {
               var10001 = var2;
               var2 += 8;
               byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
               long[] var29 = var6;
               var10001 = var3++;
               long var37 = (var7[0] & 255L) << 56
                  | (var7[1] & 255L) << 48
                  | (var7[2] & 255L) << 40
                  | (var7[3] & 255L) << 32
                  | (var7[4] & 255L) << 24
                  | (var7[5] & 255L) << 16
                  | (var7[6] & 255L) << 8
                  | var7[7] & 255L;
               byte var40 = -1;

               while (true) {
                  long var8 = var37;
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
                  long var42 = (var10[0] & 255L) << 56
                     | (var10[1] & 255L) << 48
                     | (var10[2] & 255L) << 40
                     | (var10[3] & 255L) << 32
                     | (var10[4] & 255L) << 24
                     | (var10[5] & 255L) << 16
                     | (var10[6] & 255L) << 8
                     | var10[7] & 255L;
                  switch (var40) {
                     case 0:
                        var29[var10001] = var42;
                        if (var2 >= var5) {
                           j = var6;
                           k = new Integer[17];
                           2 = c<"m">(9700, var20 ^ 6012508239607976836L);
                           6 = new 2l(
                              c<"m">(1945, 5411948256545763828L ^ var20),
                              c<"m">(10511, 5297045043521314662L ^ var20),
                              c<"m">(23908, 8278942445605530374L ^ var20),
                              c<"m">(21510, 7813255875865092706L ^ var20),
                              var24
                           );
                           0 = new 2l(
                              c<"m">(3931, 7654677015659149604L ^ var20),
                              c<"m">(5363, 7482220846326768276L ^ var20),
                              c<"m">(17453, 6355190496952332872L ^ var20),
                              c<"m">(18157, 7807293659178152067L ^ var20),
                              var24
                           );
                           8 = new 2l(
                              c<"m">(6423, 4624925962927337329L ^ var20),
                              c<"m">(24778, 2244863059460789925L ^ var20),
                              c<"m">(24778, 2244863059460789925L ^ var20),
                              c<"m">(10511, 5297045043521314662L ^ var20),
                              var24
                           );
                           0d = new 2l(
                              c<"m">(24778, 2244863059460789925L ^ var20),
                              c<"m">(24778, 2244863059460789925L ^ var20),
                              c<"m">(24778, 2244863059460789925L ^ var20),
                              c<"m">(21541, 9095715057300447814L ^ var20),
                              var24
                           );
                           5 = new 2l(
                              c<"m">(2443, 6649428641470447584L ^ var20),
                              c<"m">(32018, 5126318002714020723L ^ var20),
                              var22,
                              c<"m">(22976, 2330064505247543210L ^ var20)
                           );
                           return;
                        }
                        break;
                     default:
                        var29[var10001] = var42;
                        if (var2 < var5) {
                           continue label32;
                        }

                        var4 = "åtbÊú¾ÁP\u0092\u0019°\u001eâ\u0016\u0004:";
                        var5 = "åtbÊú¾ÁP\u0092\u0019°\u001eâ\u0016\u0004:".length();
                        var2 = 0;
                  }

                  byte var33 = var2;
                  var2 += 8;
                  var7 = var4.substring(var33, var2).getBytes("ISO-8859-1");
                  var29 = var6;
                  var10001 = var3++;
                  var37 = (var7[0] & 255L) << 56
                     | (var7[1] & 255L) << 48
                     | (var7[2] & 255L) << 40
                     | (var7[3] & 255L) << 32
                     | (var7[4] & 255L) << 24
                     | (var7[5] & 255L) << 16
                     | (var7[6] & 255L) << 8
                     | var7[7] & 255L;
                  var40 = 0;
               }
            }
         }

         var14 = var15.charAt(var13);
      }
   }

   private static 2Q a(2Q var0) {
      return var0;
   }

   private static String b(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = (int)Constants.ci<"c",5371>() & var0[var4]) < 192) {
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
      int var5 = var0 ^ (int)(var1 & (long)Constants.cl<"c",45479>()) ^ (int)Constants.ci<"c",5372>();
      if (e[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])f.get(var3);
            if (var4 == null) {
               var4 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",27805>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",27806>()),
                  new IvParameterSpec(new byte[8])
               };
               f.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException((String)Constants.cs<"c",27807>(), var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = d[var5].getBytes((String)Constants.cs<"c",27808>());
         e[var5] = b(((Cipher)var4[0]).doFinal(var9));
      }

      return e[var5];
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
            (String)Constants.cs<"c",27809>() + (String)Constants.cs<"c",27810>() + var1 + (String)Constants.cs<"c",27811>() + var2.toString(), var5
         );
      }
   }

   private static int c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",45480>()) ^ (int)Constants.ci<"c",5373>();
      if (k[var3] == null) {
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
         long var5 = j[var3];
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
         Object[] var9 = (Object[])l.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",27812>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",27813>()),
                  new IvParameterSpec(new byte[8])
               };
               l.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException((String)Constants.cs<"c",27814>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",5374>()) << 24
            | (var10[5] & (int)Constants.ci<"c",5375>()) << 16
            | (var10[6] & (int)Constants.ci<"c",5376>()) << 8
            | var10[7] & (int)Constants.ci<"c",5377>();
         k[var3] = var15;
      }

      return k[var3];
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
            (String)Constants.cs<"c",27815>() + (String)Constants.cs<"c",27816>() + var1 + (String)Constants.cs<"c",27817>() + var2.toString(), var5
         );
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (p[var4] != null) {
         return var4;
      } else {
         Object var5 = m[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 50;
               case 1 -> 13;
               case 2 -> 61;
               case 3 -> 59;
               case 4 -> 5;
               case 5 -> 46;
               case 6 -> 47;
               case 7 -> 38;
               case 8 -> 60;
               case 9 -> 10;
               case 10 -> 28;
               case 11 -> 54;
               case 12 -> 44;
               case 13 -> 2;
               case 14 -> 25;
               case 15 -> 3;
               case 16 -> 58;
               case 17 -> 51;
               case 18 -> 14;
               case 19 -> 35;
               case 20 -> 43;
               case 21 -> 36;
               case 22 -> 40;
               case 23 -> 49;
               case 24 -> 22;
               case 25 -> 45;
               case 26 -> 16;
               case 27 -> 27;
               case 28 -> 29;
               case 29 -> 15;
               case 30 -> 39;
               case 31 -> 57;
               case 32 -> 55;
               case 33 -> 19;
               case 34 -> 63;
               case 35 -> 41;
               case 36 -> 42;
               case 37 -> 18;
               case 38 -> 26;
               case 39 -> 20;
               case 40 -> 24;
               case 41 -> 4;
               case 42 -> 31;
               case 43 -> 17;
               case 44 -> 11;
               case 45 -> 56;
               case 46 -> 9;
               case 47 -> 33;
               case 48 -> 48;
               case 49 -> 21;
               case 50 -> 62;
               case 51 -> 6;
               case 52 -> 7;
               case 53 -> 32;
               case 54 -> 23;
               case 55 -> 34;
               case 56 -> 8;
               case 57 -> 53;
               case 58 -> 52;
               case 59 -> 0;
               case 60 -> 37;
               case 61 -> 1;
               case 62 -> 12;
               default -> 30;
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
      Object[] var10000 = m;
      m[0] = (String)Constants.cs<"c",27818>();
      var10000[1] = (String)Constants.cs<"c",27819>();
      var10000[2] = (String)Constants.cs<"c",27820>();
      var10000[3] = (String)Constants.cs<"c",27821>();
      var10000[4] = boolean.class;
      p[4] = (String)Constants.cs<"c",27822>();
      var10000[5] = (String)Constants.cs<"c",27823>();
      var10000[6] = (String)Constants.cs<"c",27824>();
      var10000[7] = void.class;
      p[7] = (String)Constants.cs<"c",27825>();
      var10000[8] = (String)Constants.cs<"c",27826>();
      var10000[9] = int.class;
      p[9] = (String)Constants.cs<"c",27827>();
      var10000[10] = (String)Constants.cs<"c",27828>();
      var10000[11] = double.class;
      p[11] = (String)Constants.cs<"c",27829>();
      var10000[12] = (String)Constants.cs<"c",27830>();
      var10000[13] = (String)Constants.cs<"c",27831>();
      var10000[14] = (String)Constants.cs<"c",27832>();
      var10000[15] = (String)Constants.cs<"c",27833>();
      var10000[16] = (String)Constants.cs<"c",27834>();
      var10000[17] = (String)Constants.cs<"c",27835>();
      var10000[18] = (String)Constants.cs<"c",27836>();
      var10000[19] = (String)Constants.cs<"c",27837>();
      var10000[20] = (String)Constants.cs<"c",27838>();
      var10000[21] = (String)Constants.cs<"c",27839>();
      var10000[22] = (String)Constants.cs<"c",27840>();
      var10000[23] = (String)Constants.cs<"c",27841>();
      var10000[24] = (String)Constants.cs<"c",27842>();
      var10000[25] = (String)Constants.cs<"c",27843>();
      var10000[26] = (String)Constants.cs<"c",27844>();
      var10000[27] = (String)Constants.cs<"c",27845>();
      var10000[28] = (String)Constants.cs<"c",27846>();
      var10000[29] = (String)Constants.cs<"c",27847>();
      var10000[30] = (String)Constants.cs<"c",27848>();
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = m[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(p[var4]);
            m[var4] = var5;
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
      Object var5 = m[var4];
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
               m[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     m[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",27849>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",27850>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",45481>(), 0L);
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
      Object var5 = m[var4];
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
               m[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",27851>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",45482>(), 0L);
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
                     m[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",27852>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",27853>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",27854>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",45483>(), 0L);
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
         if (var8 != 230 && var8 != 'T' && var8 != 228 && var8 != 'd') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 243) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 199) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 230) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'T') {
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
            .append((String)Constants.cs<"c",27855>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",27856>()))
            .append((String)Constants.cs<"c",27857>())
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
            (String)Constants.cs<"c",27858>() + (String)Constants.cs<"c",27859>() + var1 + (String)Constants.cs<"c",27860>() + var2.toString(), var5
         );
      }
   }
}
