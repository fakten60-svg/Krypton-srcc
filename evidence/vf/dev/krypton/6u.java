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

public class 6u extends 5u {
   private 4C 2;
   private 4X 0;
   private 4j 1;
   private 4X 8;
   private 4j 4;
   private boolean 3;
   private boolean 9;
   private int 85;
   private int 5;
   private int 6;
   private static final long b = dev.krypton.d.a(-8817259971443408419L, 549518322577167663L, MethodHandles.lookup().lookupClass()).a(53022446881276L);
   private static final long[] c;
   private static final Integer[] d;
   private static final Map e = new HashMap(13);
   private static final Object[] i = new Object[69];
   private static final String[] j = new String[69];

   public _u/* $VF was: 6u*/(long var1) {
      var1 = b ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",42338>()) & (long)Constants.cl<"c",42339>();
      super(var3);
   }

   @Override
   public native void _/* $VF was: 0*/(Object[] var1);

   @Override
   public native void _/* $VF was: 4*/();

   @3T
   public void _/* $VF was: 5*/(4a param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/6u.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42340 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42341 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42342 ]
      // 011: land
      // 012: lstore 4
      // 014: dup2
      // 015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42343 ]
      // 018: lxor
      // 019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42344 ]
      // 01c: land
      // 01d: lstore 6
      // 01f: dup2
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42345 ]
      // 023: lxor
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42346 ]
      // 027: land
      // 028: lstore 8
      // 02a: dup2
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42347 ]
      // 02e: lxor
      // 02f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42348 ]
      // 032: land
      // 033: lstore 10
      // 035: dup2
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42349 ]
      // 039: lxor
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42350 ]
      // 03d: land
      // 03e: lstore 12
      // 040: dup2
      // 041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42351 ]
      // 044: lxor
      // 045: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42352 ]
      // 048: land
      // 049: lstore 14
      // 04b: dup2
      // 04c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42353 ]
      // 04f: lxor
      // 050: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42354 ]
      // 053: land
      // 054: lstore 16
      // 056: pop2
      // 057: invokestatic dev/krypton/1.6 ()[Ldev/krypton/0Z;
      // 05a: astore 18
      // 05c: aload 0
      // 05d: aload 18
      // 05f: ifnull 084
      // 062: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42355 ]
      // 065: lload 2
      // 066: invokedynamic d (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6u.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42356 ]
      // 06e: lload 2
      // 06f: invokedynamic d (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=dev/krypton/6u.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: ifnull 083
      // 077: goto 07e
      // 07a: invokestatic dev/krypton/6u.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 07d: athrow
      // 07e: return
      // 07f: invokestatic dev/krypton/6u.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 082: athrow
      // 083: aload 0
      // 084: aload 18
      // 086: ifnull 0f2
      // 089: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42357 ]
      // 08c: lload 2
      // 08d: invokedynamic d (Ljava/lang/Object;JJ)Ldev/krypton/4C; bsm=dev/krypton/6u.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: lload 16
      // 094: bipush 1
      // 095: anewarray 123
      // 098: dup_x2
      // 099: dup_x2
      // 09a: pop
      // 09b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 09e: bipush 0
      // 09f: swap
      // 0a0: aastore
      // 0a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42358 ]
      // 0a4: lload 2
      // 0a5: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/6u.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: lload 4
      // 0ac: bipush 2
      // 0ad: anewarray 123
      // 0b0: dup_x2
      // 0b1: dup_x2
      // 0b2: pop
      // 0b3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b6: bipush 1
      // 0b7: swap
      // 0b8: aastore
      // 0b9: dup_x1
      // 0ba: swap
      // 0bb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0be: bipush 0
      // 0bf: swap
      // 0c0: aastore
      // 0c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42359 ]
      // 0c4: lload 2
      // 0c5: invokedynamic O (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6u.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: ifeq 0f1
      // 0cd: goto 0d4
      // 0d0: invokestatic dev/krypton/6u.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d3: athrow
      // 0d4: aload 0
      // 0d5: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5054 ]
      // 0d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42360 ]
      // 0da: lload 2
      // 0db: lxor
      // 0dc: invokedynamic z (IJ)I bsm=dev/krypton/6u.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42361 ]
      // 0e4: lload 2
      // 0e5: invokedynamic D (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/6u.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: goto 0f1
      // 0ed: invokestatic dev/krypton/6u.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0f0: athrow
      // 0f1: aload 0
      // 0f2: aload 18
      // 0f4: ifnull 112
      // 0f7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42362 ]
      // 0fa: lload 2
      // 0fb: invokedynamic d (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6u.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: ifeq 343
      // 103: goto 10a
      // 106: invokestatic dev/krypton/6u.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 109: athrow
      // 10a: aload 0
      // 10b: goto 112
      // 10e: invokestatic dev/krypton/6u.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 111: athrow
      // 112: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42363 ]
      // 115: lload 2
      // 116: invokedynamic d (Ljava/lang/Object;JJ)I bsm=dev/krypton/6u.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: aload 18
      // 11d: ifnull 19e
      // 120: bipush -1
      // 121: if_icmpne 161
      // 124: goto 12b
      // 127: invokestatic dev/krypton/6u.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 12a: athrow
      // 12b: aload 0
      // 12c: aload 0
      // 12d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42364 ]
      // 130: lload 2
      // 131: invokedynamic d (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6u.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42365 ]
      // 139: lload 2
      // 13a: invokedynamic d (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6u.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42366 ]
      // 142: lload 2
      // 143: invokedynamic Z (Ljava/lang/Object;JJ)Lnet/minecraft/class_1661; bsm=dev/krypton/6u.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42367 ]
      // 14b: lload 2
      // 14c: invokedynamic Z (Ljava/lang/Object;JJ)I bsm=dev/krypton/6u.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42368 ]
      // 154: lload 2
      // 155: invokedynamic D (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6u.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: goto 161
      // 15d: invokestatic dev/krypton/6u.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 160: athrow
      // 161: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42369 ]
      // 164: lload 2
      // 165: invokedynamic ª (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/6u.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16a: lload 10
      // 16c: bipush 2
      // 16d: anewarray 123
      // 170: dup_x2
      // 171: dup_x2
      // 172: pop
      // 173: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 176: bipush 1
      // 177: swap
      // 178: aastore
      // 179: dup_x1
      // 17a: swap
      // 17b: bipush 0
      // 17c: swap
      // 17d: aastore
      // 17e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42370 ]
      // 181: lload 2
      // 182: invokedynamic O (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6u.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: aload 18
      // 189: ifnull 1f4
      // 18c: pop
      // 18d: aload 0
      // 18e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42371 ]
      // 191: lload 2
      // 192: invokedynamic d (Ljava/lang/Object;JJ)I bsm=dev/krypton/6u.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197: goto 19e
      // 19a: invokestatic dev/krypton/6u.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 19d: athrow
      // 19e: aload 0
      // 19f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42372 ]
      // 1a2: lload 2
      // 1a3: invokedynamic d (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/6u.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8: lload 14
      // 1aa: bipush 1
      // 1ab: anewarray 123
      // 1ae: dup_x2
      // 1af: dup_x2
      // 1b0: pop
      // 1b1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1b4: bipush 0
      // 1b5: swap
      // 1b6: aastore
      // 1b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42373 ]
      // 1ba: lload 2
      // 1bb: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/6u.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c0: if_icmpge 1de
      // 1c3: aload 0
      // 1c4: dup
      // 1c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42374 ]
      // 1c8: lload 2
      // 1c9: invokedynamic d (Ljava/lang/Object;JJ)I bsm=dev/krypton/6u.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ce: bipush 1
      // 1cf: iadd
      // 1d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42375 ]
      // 1d3: lload 2
      // 1d4: invokedynamic D (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6u.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d9: return
      // 1da: invokestatic dev/krypton/6u.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1dd: athrow
      // 1de: aload 0
      // 1df: aload 18
      // 1e1: ifnull 2db
      // 1e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42376 ]
      // 1e7: lload 2
      // 1e8: invokedynamic d (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6u.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ed: goto 1f4
      // 1f0: invokestatic dev/krypton/6u.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1f3: athrow
      // 1f4: ifne 2da
      // 1f7: aload 0
      // 1f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42377 ]
      // 1fb: lload 2
      // 1fc: invokedynamic d (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6u.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 201: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42378 ]
      // 204: lload 2
      // 205: invokedynamic d (Ljava/lang/Object;JJ)Lnet/minecraft/class_636; bsm=dev/krypton/6u.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20a: aload 0
      // 20b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42379 ]
      // 20e: lload 2
      // 20f: invokedynamic d (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6u.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 214: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42380 ]
      // 217: lload 2
      // 218: invokedynamic d (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6u.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42381 ]
      // 220: lload 2
      // 221: invokedynamic ª (JJ)Lnet/minecraft/class_1268; bsm=dev/krypton/6u.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 226: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42382 ]
      // 229: lload 2
      // 22a: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1269; bsm=dev/krypton/6u.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22f: astore 19
      // 231: aload 19
      // 233: aload 18
      // 235: ifnull 254
      // 238: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42383 ]
      // 23b: lload 2
      // 23c: invokedynamic Z (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6u.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 241: ifeq 2c3
      // 244: goto 24b
      // 247: invokestatic dev/krypton/6u.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 24a: athrow
      // 24b: aload 19
      // 24d: goto 254
      // 250: invokestatic dev/krypton/6u.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 253: athrow
      // 254: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42384 ]
      // 257: lload 2
      // 258: invokedynamic Z (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6u.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25d: aload 18
      // 25f: ifnull 294
      // 262: ifeq 2c3
      // 265: goto 26c
      // 268: invokestatic dev/krypton/6u.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 26b: athrow
      // 26c: aload 0
      // 26d: aload 18
      // 26f: ifnull 2c4
      // 272: goto 279
      // 275: invokestatic dev/krypton/6u.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 278: athrow
      // 279: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42385 ]
      // 27c: lload 2
      // 27d: invokedynamic d (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6u.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 282: lload 8
      // 284: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42386 ]
      // 287: lload 2
      // 288: invokedynamic Z (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6u.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28d: goto 294
      // 290: invokestatic dev/krypton/6u.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 293: athrow
      // 294: ifne 2c3
      // 297: aload 0
      // 298: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42387 ]
      // 29b: lload 2
      // 29c: invokedynamic d (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6u.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42388 ]
      // 2a4: lload 2
      // 2a5: invokedynamic d (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6u.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42389 ]
      // 2ad: lload 2
      // 2ae: invokedynamic ª (JJ)Lnet/minecraft/class_1268; bsm=dev/krypton/6u.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42390 ]
      // 2b6: lload 2
      // 2b7: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6u.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bc: goto 2c3
      // 2bf: invokestatic dev/krypton/6u.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2c2: athrow
      // 2c3: aload 0
      // 2c4: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5055 ]
      // 2c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42391 ]
      // 2ca: lload 2
      // 2cb: lxor
      // 2cc: invokedynamic z (IJ)I bsm=dev/krypton/6u.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42392 ]
      // 2d4: lload 2
      // 2d5: invokedynamic D (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/6u.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2da: aload 0
      // 2db: aload 18
      // 2dd: ifnull 32b
      // 2e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42393 ]
      // 2e3: lload 2
      // 2e4: invokedynamic d (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6u.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e9: lload 8
      // 2eb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42394 ]
      // 2ee: lload 2
      // 2ef: invokedynamic Z (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6u.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f4: ifeq 323
      // 2f7: goto 2fe
      // 2fa: invokestatic dev/krypton/6u.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2fd: athrow
      // 2fe: aload 0
      // 2ff: lload 6
      // 301: bipush 1
      // 302: anewarray 123
      // 305: dup_x2
      // 306: dup_x2
      // 307: pop
      // 308: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 30b: bipush 0
      // 30c: swap
      // 30d: aastore
      // 30e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42395 ]
      // 311: lload 2
      // 312: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6u.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 317: aload 18
      // 319: ifnonnull 343
      // 31c: goto 323
      // 31f: invokestatic dev/krypton/6u.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 322: athrow
      // 323: aload 0
      // 324: goto 32b
      // 327: invokestatic dev/krypton/6u.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 32a: athrow
      // 32b: lload 12
      // 32d: bipush 1
      // 32e: anewarray 123
      // 331: dup_x2
      // 332: dup_x2
      // 333: pop
      // 334: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 337: bipush 0
      // 338: swap
      // 339: aastore
      // 33a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42396 ]
      // 33d: lload 2
      // 33e: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6u.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 343: return
   }

   private void __/* $VF was: 0_*/(Object[] param1) {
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
      // 0c: getstatic dev/krypton/6u.b J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42397 ]
      // 17: lxor
      // 18: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42398 ]
      // 1b: land
      // 1c: lstore 4
      // 1e: dup2
      // 1f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42399 ]
      // 22: lxor
      // 23: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42400 ]
      // 26: land
      // 27: lstore 6
      // 29: dup2
      // 2a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42401 ]
      // 2d: lxor
      // 2e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42402 ]
      // 31: land
      // 32: lstore 8
      // 34: pop2
      // 35: invokestatic dev/krypton/1.6 ()[Ldev/krypton/0Z;
      // 38: astore 10
      // 3a: aload 0
      // 3b: aload 10
      // 3d: ifnull c5
      // 40: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42403 ]
      // 43: lload 2
      // 44: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42404 ]
      // 47: lload 2
      // 48: lcmp
      // 49: iflt 9d
      // 4c: invokedynamic d (Ljava/lang/Object;JJ)I bsm=dev/krypton/6u.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: aload 0
      // 52: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42405 ]
      // 55: lload 2
      // 56: invokedynamic d (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/6u.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: lload 8
      // 5d: bipush 1
      // 5e: anewarray 123
      // 61: dup_x2
      // 62: dup_x2
      // 63: pop
      // 64: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 67: bipush 0
      // 68: swap
      // 69: aastore
      // 6a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42406 ]
      // 6d: lload 2
      // 6e: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/6u.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: if_icmpge 98
      // 76: goto 7d
      // 79: invokestatic dev/krypton/6u.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7c: athrow
      // 7d: aload 0
      // 7e: dup
      // 7f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42407 ]
      // 82: lload 2
      // 83: invokedynamic d (Ljava/lang/Object;JJ)I bsm=dev/krypton/6u.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: bipush 1
      // 89: iadd
      // 8a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42408 ]
      // 8d: lload 2
      // 8e: invokedynamic D (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6u.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93: return
      // 94: invokestatic dev/krypton/6u.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 97: athrow
      // 98: aload 0
      // 99: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42409 ]
      // 9c: lload 2
      // 9d: invokedynamic d (Ljava/lang/Object;JJ)I bsm=dev/krypton/6u.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a2: lload 4
      // a4: dup2_x1
      // a5: pop2
      // a6: bipush 2
      // a7: anewarray 123
      // aa: dup_x1
      // ab: swap
      // ac: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // af: bipush 1
      // b0: swap
      // b1: aastore
      // b2: dup_x2
      // b3: dup_x2
      // b4: pop
      // b5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // b8: bipush 0
      // b9: swap
      // ba: aastore
      // bb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42410 ]
      // be: lload 2
      // bf: invokedynamic O (Ljava/lang/Object;JJ)V bsm=dev/krypton/6u.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c4: aload 0
      // c5: lload 6
      // c7: bipush 1
      // c8: anewarray 123
      // cb: dup_x2
      // cc: dup_x2
      // cd: pop
      // ce: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // d1: bipush 0
      // d2: swap
      // d3: aastore
      // d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42411 ]
      // d7: lload 2
      // d8: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6u.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // dd: return
   }

   private void _a/* $VF was: 0a*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      c<"D">(this, a<"z">((int)Constants.ci<"c",5056>(), (long)Constants.cl<"c",42412>() ^ var2), (long)Constants.cl<"c",42413>(), var2);
      c<"D">(this, a<"z">((int)Constants.ci<"c",5057>(), (long)Constants.cl<"c",42414>() ^ var2), (long)Constants.cl<"c",42415>(), var2);
      c<"D">(this, a<"z">((int)Constants.ci<"c",5058>(), (long)Constants.cl<"c",42416>() ^ var2), (long)Constants.cl<"c",42417>(), var2);
      c<"D">(this, (boolean)a<"z">((int)Constants.ci<"c",5059>(), (long)Constants.cl<"c",42418>() ^ var2), (long)Constants.cl<"c",42419>(), var2);
      c<"D">(this, (boolean)a<"z">((int)Constants.ci<"c",5060>(), (long)Constants.cl<"c",42420>() ^ var2), (long)Constants.cl<"c",42421>(), var2);
   }

   static {
      a.b804821ee8d998c32.a.init(6u.class, 42);
      b();
      long var0 = b ^ 111895198014071L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[11];
      int var5 = 0;
      String var6 = "(¥Ô;¸Ñ\u0000Óæ\u0092P\u001e\"fôôtZ\u0003ÜÕG×îúÏ½u¢\u001e)\u0015¸\u001faÜ<î\u0015Ð\u0090\u008eùóamY\n¸\u001aE\u0002\u0089¬çX\n´\u001c\u0099cù\u0082o.I\u0087_kÙè\u0002";
      int var7 = "(¥Ô;¸Ñ\u0000Óæ\u0092P\u001e\"fôôtZ\u0003ÜÕG×îúÏ½u¢\u001e)\u0015¸\u001faÜ<î\u0015Ð\u0090\u008eùóamY\n¸\u001aE\u0002\u0089¬çX\n´\u001c\u0099cù\u0082o.I\u0087_kÙè\u0002"
         .length();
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
                     d = new Integer[11];
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "à\u0096F\u008döÙ\u0080¶úe{Hø¡Û-";
                  var7 = "à\u0096F\u008döÙ\u0080¶úe{Hø¡Û-".length();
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
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",42422>()) ^ (int)Constants.ci<"c",5061>();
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
                  Cipher.getInstance((String)Constants.cs<"c",25404>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",25405>()),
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
            throw new RuntimeException((String)Constants.cs<"c",25406>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",5062>()) << 24
            | (var10[5] & (int)Constants.ci<"c",5063>()) << 16
            | (var10[6] & (int)Constants.ci<"c",5064>()) << 8
            | var10[7] & (int)Constants.ci<"c",5065>();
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
            (String)Constants.cs<"c",25407>() + (String)Constants.cs<"c",25408>() + var1 + (String)Constants.cs<"c",25409>() + var2.toString(), var5
         );
      }
   }

   private static native int e(long var0, long var2);

   private static void b() {
      Object[] var10000 = i;
      i[0] = (String)Constants.cs<"c",25410>();
      var10000[1] = (String)Constants.cs<"c",25411>();
      var10000[2] = (String)Constants.cs<"c",25412>();
      var10000[3] = (String)Constants.cs<"c",25413>();
      var10000[4] = (String)Constants.cs<"c",25414>();
      var10000[5] = (String)Constants.cs<"c",25415>();
      var10000[6] = (String)Constants.cs<"c",25416>();
      var10000[7] = void.class;
      j[7] = (String)Constants.cs<"c",25417>();
      var10000[8] = (String)Constants.cs<"c",25418>();
      var10000[9] = (String)Constants.cs<"c",25419>();
      var10000[10] = (String)Constants.cs<"c",25420>();
      var10000[11] = (String)Constants.cs<"c",25421>();
      var10000[12] = (String)Constants.cs<"c",25422>();
      var10000[13] = int.class;
      j[13] = (String)Constants.cs<"c",25423>();
      var10000[14] = (String)Constants.cs<"c",25424>();
      var10000[15] = (String)Constants.cs<"c",25425>();
      var10000[16] = (String)Constants.cs<"c",25426>();
      var10000[17] = (String)Constants.cs<"c",25427>();
      var10000[18] = (String)Constants.cs<"c",25428>();
      var10000[19] = (String)Constants.cs<"c",25429>();
      var10000[20] = (String)Constants.cs<"c",25430>();
      var10000[21] = (String)Constants.cs<"c",25431>();
      var10000[22] = (String)Constants.cs<"c",25432>();
      var10000[23] = (String)Constants.cs<"c",25433>();
      var10000[24] = (String)Constants.cs<"c",25434>();
      var10000[25] = (String)Constants.cs<"c",25435>();
      var10000[26] = (String)Constants.cs<"c",25436>();
      var10000[27] = (String)Constants.cs<"c",25437>();
      var10000[28] = boolean.class;
      j[28] = (String)Constants.cs<"c",25438>();
      var10000[29] = (String)Constants.cs<"c",25439>();
      var10000[30] = long.class;
      j[30] = (String)Constants.cs<"c",25440>();
      var10000[31] = (String)Constants.cs<"c",25441>();
      var10000[32] = (String)Constants.cs<"c",25442>();
      var10000[33] = (String)Constants.cs<"c",25443>();
      var10000[34] = (String)Constants.cs<"c",25444>();
      var10000[35] = (String)Constants.cs<"c",25445>();
      var10000[36] = (String)Constants.cs<"c",25446>();
      var10000[37] = (String)Constants.cs<"c",25447>();
      var10000[38] = (String)Constants.cs<"c",25448>();
      var10000[39] = (String)Constants.cs<"c",25449>();
      var10000[40] = (String)Constants.cs<"c",25450>();
      var10000[41] = (String)Constants.cs<"c",25451>();
      var10000[42] = (String)Constants.cs<"c",25452>();
      var10000[43] = (String)Constants.cs<"c",25453>();
      var10000[44] = (String)Constants.cs<"c",25454>();
      var10000[45] = (String)Constants.cs<"c",25455>();
      var10000[46] = (String)Constants.cs<"c",25456>();
      var10000[47] = (String)Constants.cs<"c",25457>();
      var10000[48] = (String)Constants.cs<"c",25458>();
      var10000[49] = (String)Constants.cs<"c",25459>();
      var10000[50] = (String)Constants.cs<"c",25460>();
      var10000[51] = (String)Constants.cs<"c",25461>();
      var10000[52] = (String)Constants.cs<"c",25462>();
      var10000[53] = (String)Constants.cs<"c",25463>();
      var10000[54] = (String)Constants.cs<"c",25464>();
      var10000[55] = (String)Constants.cs<"c",25465>();
      var10000[56] = (String)Constants.cs<"c",25466>();
      var10000[57] = (String)Constants.cs<"c",25467>();
      var10000[58] = (String)Constants.cs<"c",25468>();
      var10000[59] = (String)Constants.cs<"c",25469>();
      var10000[60] = (String)Constants.cs<"c",25470>();
      var10000[61] = (String)Constants.cs<"c",25471>();
      var10000[62] = (String)Constants.cs<"c",25472>();
      var10000[63] = (String)Constants.cs<"c",25473>();
      var10000[64] = (String)Constants.cs<"c",25474>();
      var10000[65] = (String)Constants.cs<"c",25475>();
      var10000[66] = (String)Constants.cs<"c",25476>();
      var10000[67] = (String)Constants.cs<"c",25477>();
      var10000[68] = (String)Constants.cs<"c",25478>();
   }

   private static native Class f(long var0, long var2);

   private static native Field c(Class var0, String var1, Class var2);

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

            if (var12.getName().equals((String)Constants.cs<"c",25479>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",25480>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",42423>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",25481>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",42424>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",25482>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",25483>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",25484>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",42425>(), 0L);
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
         if (var8 != 'd' && var8 != 'D' && var8 != 170 && var8 != 'L') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'Z') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'O') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'd') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'D') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 170) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",25485>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",25486>()))
            .append((String)Constants.cs<"c",25487>())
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
            (String)Constants.cs<"c",25488>() + (String)Constants.cs<"c",25489>() + var1 + (String)Constants.cs<"c",25490>() + var2.toString(), var5
         );
      }
   }
}
