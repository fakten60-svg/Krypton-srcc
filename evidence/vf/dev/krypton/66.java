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

public class 66 extends 5u {
   private boolean 3;
   private boolean 8;
   private boolean 9;
   private static final long b = dev.krypton.d.a(344192102496209807L, -6340873577959548567L, MethodHandles.lookup().lookupClass()).a(179002044493802L);
   private static final long[] c;
   private static final Integer[] d;
   private static final Map e = new HashMap(13);
   private static final Object[] i = new Object[54];
   private static final String[] j = new String[54];

   public _6/* $VF was: 66*/(long var1) {
      var1 = b ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",34503>()) & (long)Constants.cl<"c",34504>();
      super(var3);
   }

   @Override
   public native void _/* $VF was: 0*/(Object[] var1);

   @3T
   public void _/* $VF was: 5*/(4a param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/66.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34505 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34506 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34507 ]
      // 011: land
      // 012: lstore 4
      // 014: pop2
      // 015: invokestatic dev/krypton/1.6 ()[Ldev/krypton/0Z;
      // 018: astore 6
      // 01a: aload 0
      // 01b: aload 6
      // 01d: ifnull 042
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34508 ]
      // 023: lload 2
      // 024: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 029: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34509 ]
      // 02c: lload 2
      // 02d: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: ifnull 041
      // 035: goto 03c
      // 038: invokestatic dev/krypton/66.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 03b: athrow
      // 03c: return
      // 03d: invokestatic dev/krypton/66.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 040: athrow
      // 041: aload 0
      // 042: aload 6
      // 044: ifnull 0a5
      // 047: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34510 ]
      // 04a: lload 2
      // 04b: invokedynamic E (Ljava/lang/Object;JJ)Z bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: ifeq 0a4
      // 053: goto 05a
      // 056: invokestatic dev/krypton/66.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 059: athrow
      // 05a: aload 0
      // 05b: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3831 ]
      // 05d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34511 ]
      // 060: lload 2
      // 061: lxor
      // 062: invokedynamic x (IJ)I bsm=dev/krypton/66.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34512 ]
      // 06a: lload 2
      // 06b: invokedynamic P (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: aload 0
      // 071: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34513 ]
      // 074: lload 2
      // 075: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34514 ]
      // 07d: lload 2
      // 07e: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34515 ]
      // 086: lload 2
      // 087: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34516 ]
      // 08f: lload 2
      // 090: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_3675$class_306; bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: bipush 0
      // 096: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34517 ]
      // 099: lload 2
      // 09a: invokedynamic Q (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: return
      // 0a0: invokestatic dev/krypton/66.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a3: athrow
      // 0a4: aload 0
      // 0a5: aload 6
      // 0a7: ifnull 0c5
      // 0aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34518 ]
      // 0ad: lload 2
      // 0ae: invokedynamic E (Ljava/lang/Object;JJ)Z bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: ifeq 2f8
      // 0b6: goto 0bd
      // 0b9: invokestatic dev/krypton/66.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0bc: athrow
      // 0bd: aload 0
      // 0be: goto 0c5
      // 0c1: invokestatic dev/krypton/66.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c4: athrow
      // 0c5: aload 6
      // 0c7: ifnull 219
      // 0ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34519 ]
      // 0cd: lload 2
      // 0ce: invokedynamic E (Ljava/lang/Object;JJ)Z bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: ifeq 218
      // 0d6: goto 0dd
      // 0d9: invokestatic dev/krypton/66.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0dc: athrow
      // 0dd: aload 0
      // 0de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34520 ]
      // 0e1: lload 2
      // 0e2: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34521 ]
      // 0ea: lload 2
      // 0eb: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34522 ]
      // 0f3: lload 2
      // 0f4: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_1661; bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34523 ]
      // 0fc: lload 2
      // 0fd: invokedynamic F (Ljava/lang/Object;JJ)I bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: istore 7
      // 104: aload 0
      // 105: aload 6
      // 107: ifnull 201
      // 10a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34524 ]
      // 10d: lload 2
      // 10e: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34525 ]
      // 116: lload 2
      // 117: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34526 ]
      // 11f: lload 2
      // 120: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34527 ]
      // 128: lload 2
      // 129: invokedynamic Ó (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34528 ]
      // 131: lload 2
      // 132: invokedynamic F (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: ifne 176
      // 13a: goto 141
      // 13d: invokestatic dev/krypton/66.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 140: athrow
      // 141: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34529 ]
      // 144: lload 2
      // 145: invokedynamic Ó (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: lload 4
      // 14c: bipush 2
      // 14d: anewarray 181
      // 150: dup_x2
      // 151: dup_x2
      // 152: pop
      // 153: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 156: bipush 1
      // 157: swap
      // 158: aastore
      // 159: dup_x1
      // 15a: swap
      // 15b: bipush 0
      // 15c: swap
      // 15d: aastore
      // 15e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34530 ]
      // 161: lload 2
      // 162: invokedynamic Q (Ljava/lang/Object;JJ)Z bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167: ifne 176
      // 16a: goto 171
      // 16d: invokestatic dev/krypton/66.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 170: athrow
      // 171: return
      // 172: invokestatic dev/krypton/66.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 175: athrow
      // 176: aload 0
      // 177: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34531 ]
      // 17a: lload 2
      // 17b: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 180: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34532 ]
      // 183: lload 2
      // 184: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_636; bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 189: aload 0
      // 18a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34533 ]
      // 18d: lload 2
      // 18e: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 193: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34534 ]
      // 196: lload 2
      // 197: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19c: aload 0
      // 19d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34535 ]
      // 1a0: lload 2
      // 1a1: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34536 ]
      // 1a9: lload 2
      // 1aa: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34537 ]
      // 1b2: lload 2
      // 1b3: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_1268; bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34538 ]
      // 1bb: lload 2
      // 1bc: invokedynamic F (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1269; bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c1: pop
      // 1c2: aload 0
      // 1c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34539 ]
      // 1c6: lload 2
      // 1c7: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34540 ]
      // 1cf: lload 2
      // 1d0: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34541 ]
      // 1d8: lload 2
      // 1d9: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_1661; bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1de: iload 7
      // 1e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34542 ]
      // 1e3: lload 2
      // 1e4: invokedynamic F (Ljava/lang/Object;IJJ)V bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e9: aload 0
      // 1ea: sipush 195
      // 1ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34543 ]
      // 1f0: lload 2
      // 1f1: lxor
      // 1f2: invokedynamic x (IJ)I bsm=dev/krypton/66.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34544 ]
      // 1fa: lload 2
      // 1fb: invokedynamic P (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 200: aload 0
      // 201: sipush 195
      // 204: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34545 ]
      // 207: lload 2
      // 208: lxor
      // 209: invokedynamic x (IJ)I bsm=dev/krypton/66.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34546 ]
      // 211: lload 2
      // 212: invokedynamic P (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 217: return
      // 218: aload 0
      // 219: aload 6
      // 21b: ifnull 2e2
      // 21e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34547 ]
      // 221: lload 2
      // 222: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 227: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34548 ]
      // 22a: lload 2
      // 22b: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 230: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34549 ]
      // 233: lload 2
      // 234: invokedynamic F (Ljava/lang/Object;JJ)Z bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 239: ifeq 294
      // 23c: goto 243
      // 23f: invokestatic dev/krypton/66.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 242: athrow
      // 243: aload 0
      // 244: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34550 ]
      // 247: lload 2
      // 248: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34551 ]
      // 250: lload 2
      // 251: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 256: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34552 ]
      // 259: lload 2
      // 25a: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34553 ]
      // 262: lload 2
      // 263: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_3675$class_306; bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 268: bipush 1
      // 269: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34554 ]
      // 26c: lload 2
      // 26d: invokedynamic Q (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 272: aload 6
      // 274: aload 0
      // 275: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3832 ]
      // 277: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34555 ]
      // 27a: lload 2
      // 27b: lxor
      // 27c: invokedynamic x (IJ)I bsm=dev/krypton/66.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 281: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34556 ]
      // 284: lload 2
      // 285: invokedynamic P (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28a: ifnonnull 2f8
      // 28d: goto 294
      // 290: invokestatic dev/krypton/66.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 293: athrow
      // 294: aload 0
      // 295: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34557 ]
      // 298: lload 2
      // 299: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34558 ]
      // 2a1: lload 2
      // 2a2: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34559 ]
      // 2aa: lload 2
      // 2ab: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34560 ]
      // 2b3: lload 2
      // 2b4: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_3675$class_306; bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b9: bipush 1
      // 2ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34561 ]
      // 2bd: lload 2
      // 2be: invokedynamic Q (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c3: aload 0
      // 2c4: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3833 ]
      // 2c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34562 ]
      // 2ca: lload 2
      // 2cb: lxor
      // 2cc: invokedynamic x (IJ)I bsm=dev/krypton/66.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34563 ]
      // 2d4: lload 2
      // 2d5: invokedynamic P (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2da: aload 0
      // 2db: goto 2e2
      // 2de: invokestatic dev/krypton/66.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2e1: athrow
      // 2e2: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3834 ]
      // 2e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34564 ]
      // 2e8: lload 2
      // 2e9: lxor
      // 2ea: invokedynamic x (IJ)I bsm=dev/krypton/66.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34565 ]
      // 2f2: lload 2
      // 2f3: invokedynamic P (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f8: return
   }

   @3T
   public void _/* $VF was: 9*/(2n param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/66.b J
      // 03: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34566 ]
      // 06: lxor
      // 07: lstore 2
      // 08: invokestatic dev/krypton/1.6 ()[Ldev/krypton/0Z;
      // 0b: astore 4
      // 0d: aload 0
      // 0e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34567 ]
      // 11: lload 2
      // 12: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34568 ]
      // 1a: lload 2
      // 1b: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34569 ]
      // 23: lload 2
      // 24: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: astore 5
      // 2b: aload 5
      // 2d: aload 4
      // 2f: ifnull 8f
      // 32: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34570 ]
      // 35: lload 2
      // 36: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34571 ]
      // 3e: lload 2
      // 3f: invokedynamic Ó (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34572 ]
      // 47: lload 2
      // 48: invokedynamic F (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: ifeq f4
      // 50: goto 57
      // 53: invokestatic dev/krypton/66.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 56: athrow
      // 57: aload 0
      // 58: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34573 ]
      // 5b: lload 2
      // 5c: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34574 ]
      // 64: lload 2
      // 65: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: aload 4
      // 6c: ifnull ca
      // 6f: goto 76
      // 72: invokestatic dev/krypton/66.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 75: athrow
      // 76: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34575 ]
      // 79: lload 2
      // 7a: invokedynamic Ó (JJ)Lnet/minecraft/class_1304; bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34576 ]
      // 82: lload 2
      // 83: invokedynamic F (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: goto 8f
      // 8b: invokestatic dev/krypton/66.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 8e: athrow
      // 8f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34577 ]
      // 92: lload 2
      // 93: invokedynamic Ó (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 98: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34578 ]
      // 9b: lload 2
      // 9c: invokedynamic F (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a1: ifeq f4
      // a4: aload 0
      // a5: aload 4
      // a7: ifnull de
      // aa: goto b1
      // ad: invokestatic dev/krypton/66.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // b0: athrow
      // b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34579 ]
      // b4: lload 2
      // b5: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34580 ]
      // bd: lload 2
      // be: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c3: goto ca
      // c6: invokestatic dev/krypton/66.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // c9: athrow
      // ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34581 ]
      // cd: lload 2
      // ce: invokedynamic F (Ljava/lang/Object;JJ)Z bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d3: ifne f4
      // d6: aload 0
      // d7: goto de
      // da: invokestatic dev/krypton/66.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // dd: athrow
      // de: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3835 ]
      // e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34582 ]
      // e4: lload 2
      // e5: lxor
      // e6: invokedynamic x (IJ)I bsm=dev/krypton/66.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // eb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34583 ]
      // ee: lload 2
      // ef: invokedynamic P (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/66.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f4: return
   }

   static {
      a.b804821ee8d998c32.a.init(66.class, 28);
      b();
      long var0 = b ^ 1731956150355L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[5];
      int var5 = 0;
      String var6 = "÷#$\u0005\u001c\u0091\u000f?]¨ud>(ôö6\"\u0099tóÿa\u0097";
      int var7 = "÷#$\u0005\u001c\u0091\u000f?]¨ud>(ôö6\"\u0099tóÿa\u0097".length();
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
                     d = new Integer[5];
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "<ï÷\u008dÓl1Ì;qàUìr\u0096§";
                  var7 = "<ï÷\u008dÓl1Ì;qàUìr\u0096§".length();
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
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",34584>()) ^ (int)Constants.ci<"c",3836>();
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
                  Cipher.getInstance((String)Constants.cs<"c",20377>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",20378>()),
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
            throw new RuntimeException((String)Constants.cs<"c",20379>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",3837>()) << 24
            | (var10[5] & (int)Constants.ci<"c",3838>()) << 16
            | (var10[6] & (int)Constants.ci<"c",3839>()) << 8
            | var10[7] & (int)Constants.ci<"c",3840>();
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
            (String)Constants.cs<"c",20380>() + (String)Constants.cs<"c",20381>() + var1 + (String)Constants.cs<"c",20382>() + var2.toString(), var5
         );
      }
   }

   private static native int e(long var0, long var2);

   private static void b() {
      Object[] var10000 = i;
      i[0] = (String)Constants.cs<"c",20383>();
      var10000[1] = int.class;
      j[1] = (String)Constants.cs<"c",20384>();
      var10000[2] = void.class;
      j[2] = (String)Constants.cs<"c",20385>();
      var10000[3] = (String)Constants.cs<"c",20386>();
      var10000[4] = boolean.class;
      j[4] = (String)Constants.cs<"c",20387>();
      var10000[5] = (String)Constants.cs<"c",20388>();
      var10000[6] = (String)Constants.cs<"c",20389>();
      var10000[7] = (String)Constants.cs<"c",20390>();
      var10000[8] = (String)Constants.cs<"c",20391>();
      var10000[9] = (String)Constants.cs<"c",20392>();
      var10000[10] = (String)Constants.cs<"c",20393>();
      var10000[11] = (String)Constants.cs<"c",20394>();
      var10000[12] = (String)Constants.cs<"c",20395>();
      var10000[13] = (String)Constants.cs<"c",20396>();
      var10000[14] = (String)Constants.cs<"c",20397>();
      var10000[15] = (String)Constants.cs<"c",20398>();
      var10000[16] = (String)Constants.cs<"c",20399>();
      var10000[17] = (String)Constants.cs<"c",20400>();
      var10000[18] = (String)Constants.cs<"c",20401>();
      var10000[19] = (String)Constants.cs<"c",20402>();
      var10000[20] = (String)Constants.cs<"c",20403>();
      var10000[21] = (String)Constants.cs<"c",20404>();
      var10000[22] = (String)Constants.cs<"c",20405>();
      var10000[23] = (String)Constants.cs<"c",20406>();
      var10000[24] = (String)Constants.cs<"c",20407>();
      var10000[25] = (String)Constants.cs<"c",20408>();
      var10000[26] = (String)Constants.cs<"c",20409>();
      var10000[27] = (String)Constants.cs<"c",20410>();
      var10000[28] = (String)Constants.cs<"c",20411>();
      var10000[29] = (String)Constants.cs<"c",20412>();
      var10000[30] = (String)Constants.cs<"c",20413>();
      var10000[31] = (String)Constants.cs<"c",20414>();
      var10000[32] = (String)Constants.cs<"c",20415>();
      var10000[33] = (String)Constants.cs<"c",20416>();
      var10000[34] = (String)Constants.cs<"c",20417>();
      var10000[35] = (String)Constants.cs<"c",20418>();
      var10000[36] = (String)Constants.cs<"c",20419>();
      var10000[37] = (String)Constants.cs<"c",20420>();
      var10000[38] = (String)Constants.cs<"c",20421>();
      var10000[39] = (String)Constants.cs<"c",20422>();
      var10000[40] = (String)Constants.cs<"c",20423>();
      var10000[41] = (String)Constants.cs<"c",20424>();
      var10000[42] = (String)Constants.cs<"c",20425>();
      var10000[43] = (String)Constants.cs<"c",20426>();
      var10000[44] = (String)Constants.cs<"c",20427>();
      var10000[45] = (String)Constants.cs<"c",20428>();
      var10000[46] = (String)Constants.cs<"c",20429>();
      var10000[47] = (String)Constants.cs<"c",20430>();
      var10000[48] = (String)Constants.cs<"c",20431>();
      var10000[49] = (String)Constants.cs<"c",20432>();
      var10000[50] = (String)Constants.cs<"c",20433>();
      var10000[51] = (String)Constants.cs<"c",20434>();
      var10000[52] = (String)Constants.cs<"c",20435>();
      var10000[53] = (String)Constants.cs<"c",20436>();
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

   private static native Field d(Class var0, String var1, Class var2);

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

            if (var12.getName().equals((String)Constants.cs<"c",20437>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",20438>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",34585>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",20439>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",34586>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",20440>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",20441>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",20442>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",34587>(), 0L);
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
         if (var8 != 'E' && var8 != 'P' && var8 != 211 && var8 != 'C') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'F') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'Q') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'E') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'P') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 211) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",20443>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",20444>()))
            .append((String)Constants.cs<"c",20445>())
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
            (String)Constants.cs<"c",20446>() + (String)Constants.cs<"c",20447>() + var1 + (String)Constants.cs<"c",20448>() + var2.toString(), var5
         );
      }
   }
}
