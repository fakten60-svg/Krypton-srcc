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

public class 5P extends 5u {
   private 4j 2;
   private 4j 5;
   private 4j 9;
   private 4j 3;
   private 4j 0;
   private 4X 6;
   private boolean 8;
   private int 4;
   private int 85;
   private static final long b = dev.krypton.d.a(9182851363381230647L, 1157986097600243207L, MethodHandles.lookup().lookupClass()).a(117913284887410L);
   private static final long[] c;
   private static final Integer[] d;
   private static final Map e = new HashMap(13);
   private static final Object[] i = new Object[71];
   private static final String[] j = new String[71];

   public _P/* $VF was: 5P*/(long var1) {
      var1 = b ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",26531>()) & (long)Constants.cl<"c",26532>();
      super(var3);
   }

   @Override
   public native void _/* $VF was: 0*/(Object[] var1);

   @Override
   public native void _/* $VF was: 4*/();

   @3T
   public void _/* $VF was: 2*/(4a param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/5P.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26533 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26534 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26535 ]
      // 011: land
      // 012: lstore 4
      // 014: dup2
      // 015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26536 ]
      // 018: lxor
      // 019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26537 ]
      // 01c: land
      // 01d: lstore 6
      // 01f: dup2
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26538 ]
      // 023: lxor
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26539 ]
      // 027: land
      // 028: lstore 8
      // 02a: pop2
      // 02b: invokestatic dev/krypton/9J.5 ()[Ldev/krypton/0Z;
      // 02e: astore 10
      // 030: aload 0
      // 031: aload 10
      // 033: ifnull 058
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26540 ]
      // 039: lload 2
      // 03a: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26541 ]
      // 042: lload 2
      // 043: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: ifnull 057
      // 04b: goto 052
      // 04e: invokestatic dev/krypton/5P.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 051: athrow
      // 052: return
      // 053: invokestatic dev/krypton/5P.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 056: athrow
      // 057: aload 0
      // 058: aload 10
      // 05a: ifnull 07f
      // 05d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26542 ]
      // 060: lload 2
      // 061: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26543 ]
      // 069: lload 2
      // 06a: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: ifnonnull 07e
      // 072: goto 079
      // 075: invokestatic dev/krypton/5P.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 078: athrow
      // 079: return
      // 07a: invokestatic dev/krypton/5P.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 07d: athrow
      // 07e: aload 0
      // 07f: aload 10
      // 081: ifnull 09f
      // 084: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26544 ]
      // 087: lload 2
      // 088: invokedynamic ä (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: ifeq 107
      // 090: goto 097
      // 093: invokestatic dev/krypton/5P.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 096: athrow
      // 097: aload 0
      // 098: goto 09f
      // 09b: invokestatic dev/krypton/5P.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 09e: athrow
      // 09f: aload 10
      // 0a1: ifnull 0ef
      // 0a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26545 ]
      // 0a7: lload 2
      // 0a8: invokedynamic ä (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: lload 6
      // 0af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26546 ]
      // 0b2: lload 2
      // 0b3: invokedynamic Í (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: ifeq 0e7
      // 0bb: goto 0c2
      // 0be: invokestatic dev/krypton/5P.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c1: athrow
      // 0c2: aload 0
      // 0c3: lload 8
      // 0c5: bipush 1
      // 0c6: anewarray 124
      // 0c9: dup_x2
      // 0ca: dup_x2
      // 0cb: pop
      // 0cc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0cf: bipush 0
      // 0d0: swap
      // 0d1: aastore
      // 0d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26547 ]
      // 0d5: lload 2
      // 0d6: invokedynamic Í (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: aload 10
      // 0dd: ifnonnull 107
      // 0e0: goto 0e7
      // 0e3: invokestatic dev/krypton/5P.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0e6: athrow
      // 0e7: aload 0
      // 0e8: goto 0ef
      // 0eb: invokestatic dev/krypton/5P.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ee: athrow
      // 0ef: lload 4
      // 0f1: bipush 1
      // 0f2: anewarray 124
      // 0f5: dup_x2
      // 0f6: dup_x2
      // 0f7: pop
      // 0f8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0fb: bipush 0
      // 0fc: swap
      // 0fd: aastore
      // 0fe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26548 ]
      // 101: lload 2
      // 102: invokedynamic Í (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: return
   }

   @3T
   public void _/* $VF was: 7*/(2v param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/5P.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26549 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26550 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26551 ]
      // 011: land
      // 012: lstore 4
      // 014: dup2
      // 015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26552 ]
      // 018: lxor
      // 019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26553 ]
      // 01c: land
      // 01d: lstore 6
      // 01f: dup2
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26554 ]
      // 023: lxor
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26555 ]
      // 027: land
      // 028: lstore 8
      // 02a: dup2
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26556 ]
      // 02e: lxor
      // 02f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26557 ]
      // 032: land
      // 033: lstore 10
      // 035: dup2
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26558 ]
      // 039: lxor
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26559 ]
      // 03d: land
      // 03e: lstore 12
      // 040: dup2
      // 041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26560 ]
      // 044: lxor
      // 045: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26561 ]
      // 048: land
      // 049: lstore 14
      // 04b: pop2
      // 04c: invokestatic dev/krypton/9J.5 ()[Ldev/krypton/0Z;
      // 04f: astore 16
      // 051: aload 0
      // 052: aload 16
      // 054: ifnull 079
      // 057: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26562 ]
      // 05a: lload 2
      // 05b: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26563 ]
      // 063: lload 2
      // 064: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: ifnonnull 078
      // 06c: goto 073
      // 06f: invokestatic dev/krypton/5P.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 072: athrow
      // 073: return
      // 074: invokestatic dev/krypton/5P.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 077: athrow
      // 078: aload 0
      // 079: aload 16
      // 07b: ifnull 0a6
      // 07e: lload 14
      // 080: bipush 1
      // 081: anewarray 124
      // 084: dup_x2
      // 085: dup_x2
      // 086: pop
      // 087: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 08a: bipush 0
      // 08b: swap
      // 08c: aastore
      // 08d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26564 ]
      // 090: lload 2
      // 091: invokedynamic Í (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: ifne 0a5
      // 099: goto 0a0
      // 09c: invokestatic dev/krypton/5P.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 09f: athrow
      // 0a0: return
      // 0a1: invokestatic dev/krypton/5P.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a4: athrow
      // 0a5: aload 0
      // 0a6: aload 16
      // 0a8: ifnull 0f6
      // 0ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26565 ]
      // 0ae: lload 2
      // 0af: invokedynamic ä (Ljava/lang/Object;JJ)I bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: bipush -1
      // 0b5: if_icmpne 0f5
      // 0b8: goto 0bf
      // 0bb: invokestatic dev/krypton/5P.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0be: athrow
      // 0bf: aload 0
      // 0c0: aload 0
      // 0c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26566 ]
      // 0c4: lload 2
      // 0c5: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26567 ]
      // 0cd: lload 2
      // 0ce: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26568 ]
      // 0d6: lload 2
      // 0d7: invokedynamic Í (Ljava/lang/Object;JJ)Lnet/minecraft/class_1661; bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26569 ]
      // 0df: lload 2
      // 0e0: invokedynamic Í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26570 ]
      // 0e8: lload 2
      // 0e9: invokedynamic Ó (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: goto 0f5
      // 0f1: invokestatic dev/krypton/5P.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0f4: athrow
      // 0f5: aload 0
      // 0f6: aload 16
      // 0f8: ifnull 145
      // 0fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26571 ]
      // 0fe: lload 2
      // 0ff: invokedynamic ä (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: lload 8
      // 106: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26572 ]
      // 109: lload 2
      // 10a: invokedynamic Í (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: ifeq 144
      // 112: goto 119
      // 115: invokestatic dev/krypton/5P.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 118: athrow
      // 119: aload 0
      // 11a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26573 ]
      // 11d: lload 2
      // 11e: invokedynamic ä (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: lload 8
      // 125: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26574 ]
      // 128: lload 2
      // 129: invokedynamic Í (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: aload 16
      // 130: ifnull 1c0
      // 133: goto 13a
      // 136: invokestatic dev/krypton/5P.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 139: athrow
      // 13a: ifne 193
      // 13d: goto 144
      // 140: invokestatic dev/krypton/5P.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 143: athrow
      // 144: aload 0
      // 145: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26575 ]
      // 148: lload 2
      // 149: invokedynamic ä (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: aload 16
      // 150: ifnull 1d7
      // 153: lload 8
      // 155: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26576 ]
      // 158: lload 2
      // 159: invokedynamic Í (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e: ifne 1c6
      // 161: goto 168
      // 164: invokestatic dev/krypton/5P.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 167: athrow
      // 168: aload 0
      // 169: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26577 ]
      // 16c: lload 2
      // 16d: invokedynamic ä (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: aload 16
      // 174: ifnull 1d7
      // 177: goto 17e
      // 17a: invokestatic dev/krypton/5P.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 17d: athrow
      // 17e: lload 8
      // 180: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26578 ]
      // 183: lload 2
      // 184: invokedynamic Í (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 189: ifne 1c6
      // 18c: goto 193
      // 18f: invokestatic dev/krypton/5P.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 192: athrow
      // 193: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26579 ]
      // 196: lload 2
      // 197: invokedynamic h (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19c: lload 10
      // 19e: bipush 2
      // 19f: anewarray 124
      // 1a2: dup_x2
      // 1a3: dup_x2
      // 1a4: pop
      // 1a5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1a8: bipush 1
      // 1a9: swap
      // 1aa: aastore
      // 1ab: dup_x1
      // 1ac: swap
      // 1ad: bipush 0
      // 1ae: swap
      // 1af: aastore
      // 1b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26580 ]
      // 1b3: lload 2
      // 1b4: invokedynamic µ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b9: goto 1c0
      // 1bc: invokestatic dev/krypton/5P.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1bf: athrow
      // 1c0: pop
      // 1c1: aload 16
      // 1c3: ifnonnull 26d
      // 1c6: aload 0
      // 1c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26581 ]
      // 1ca: lload 2
      // 1cb: invokedynamic ä (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d0: goto 1d7
      // 1d3: invokestatic dev/krypton/5P.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1d6: athrow
      // 1d7: aload 16
      // 1d9: ifnull 233
      // 1dc: lload 8
      // 1de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26582 ]
      // 1e1: lload 2
      // 1e2: invokedynamic Í (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e7: ifeq 21d
      // 1ea: goto 1f1
      // 1ed: invokestatic dev/krypton/5P.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1f0: athrow
      // 1f1: lload 6
      // 1f3: invokedynamic test (J)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, dev/krypton/5P.5 (JLnet/minecraft/class_1799;)Z, (Lnet/minecraft/class_1799;)Z ]
      // 1f8: lload 12
      // 1fa: bipush 2
      // 1fb: anewarray 124
      // 1fe: dup_x2
      // 1ff: dup_x2
      // 200: pop
      // 201: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 204: bipush 1
      // 205: swap
      // 206: aastore
      // 207: dup_x1
      // 208: swap
      // 209: bipush 0
      // 20a: swap
      // 20b: aastore
      // 20c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26583 ]
      // 20f: lload 2
      // 210: invokedynamic µ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 215: pop
      // 216: goto 21d
      // 219: invokestatic dev/krypton/5P.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 21c: athrow
      // 21d: aload 0
      // 21e: aload 16
      // 220: ifnull 26e
      // 223: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26584 ]
      // 226: lload 2
      // 227: invokedynamic ä (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22c: goto 233
      // 22f: invokestatic dev/krypton/5P.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 232: athrow
      // 233: lload 8
      // 235: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26585 ]
      // 238: lload 2
      // 239: invokedynamic Í (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23e: ifeq 26d
      // 241: lload 4
      // 243: invokedynamic test (J)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, dev/krypton/5P.2 (JLnet/minecraft/class_1799;)Z, (Lnet/minecraft/class_1799;)Z ]
      // 248: lload 12
      // 24a: bipush 2
      // 24b: anewarray 124
      // 24e: dup_x2
      // 24f: dup_x2
      // 250: pop
      // 251: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 254: bipush 1
      // 255: swap
      // 256: aastore
      // 257: dup_x1
      // 258: swap
      // 259: bipush 0
      // 25a: swap
      // 25b: aastore
      // 25c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26586 ]
      // 25f: lload 2
      // 260: invokedynamic µ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 265: pop
      // 266: goto 26d
      // 269: invokestatic dev/krypton/5P.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 26c: athrow
      // 26d: aload 0
      // 26e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2939 ]
      // 271: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26587 ]
      // 274: lload 2
      // 275: lxor
      // 276: invokedynamic r (IJ)I bsm=dev/krypton/5P.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26588 ]
      // 27e: lload 2
      // 27f: invokedynamic Ó (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 284: return
   }

   private boolean _/* $VF was: 9*/(Object[] param1) {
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
      // 00c: getstatic dev/krypton/5P.b J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26589 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26590 ]
      // 01b: land
      // 01c: lstore 4
      // 01e: pop2
      // 01f: invokestatic dev/krypton/9J.5 ()[Ldev/krypton/0Z;
      // 022: astore 6
      // 024: aload 0
      // 025: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26591 ]
      // 028: lload 2
      // 029: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26592 ]
      // 031: lload 2
      // 032: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 037: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26593 ]
      // 03a: lload 2
      // 03b: invokedynamic Í (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: astore 7
      // 042: aload 0
      // 043: aload 6
      // 045: ifnull 0f4
      // 048: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26594 ]
      // 04b: lload 2
      // 04c: invokedynamic ä (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: lload 4
      // 053: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26595 ]
      // 056: lload 2
      // 057: invokedynamic Í (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: ifeq 0f3
      // 05f: goto 066
      // 062: invokestatic dev/krypton/5P.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 065: athrow
      // 066: aload 0
      // 067: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26596 ]
      // 06a: lload 2
      // 06b: invokedynamic ä (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: lload 2
      // 071: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26597 ]
      // 074: lcmp
      // 075: ifgt 0fd
      // 078: aload 6
      // 07a: ifnull 0fd
      // 07d: goto 084
      // 080: invokestatic dev/krypton/5P.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 083: athrow
      // 084: lload 4
      // 086: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26598 ]
      // 089: lload 2
      // 08a: invokedynamic Í (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: ifeq 0f3
      // 092: goto 099
      // 095: invokestatic dev/krypton/5P.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 098: athrow
      // 099: aload 7
      // 09b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26599 ]
      // 09e: lload 2
      // 09f: invokedynamic h (JJ)Lnet/minecraft/class_6862; bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26600 ]
      // 0a7: lload 2
      // 0a8: invokedynamic Í (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: aload 6
      // 0af: ifnull 0ee
      // 0b2: goto 0b9
      // 0b5: invokestatic dev/krypton/5P.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b8: athrow
      // 0b9: ifne 0ed
      // 0bc: goto 0c3
      // 0bf: invokestatic dev/krypton/5P.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c2: athrow
      // 0c3: aload 7
      // 0c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26601 ]
      // 0c8: lload 2
      // 0c9: invokedynamic h (JJ)Lnet/minecraft/class_6862; bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26602 ]
      // 0d1: lload 2
      // 0d2: invokedynamic Í (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: aload 6
      // 0d9: ifnull 0ee
      // 0dc: goto 0e3
      // 0df: invokestatic dev/krypton/5P.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0e2: athrow
      // 0e3: ifeq 0f1
      // 0e6: goto 0ed
      // 0e9: invokestatic dev/krypton/5P.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ec: athrow
      // 0ed: bipush 1
      // 0ee: goto 0f2
      // 0f1: bipush 0
      // 0f2: ireturn
      // 0f3: aload 0
      // 0f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26603 ]
      // 0f7: lload 2
      // 0f8: invokedynamic ä (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: aload 6
      // 0ff: ifnull 159
      // 102: lload 4
      // 104: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26604 ]
      // 107: lload 2
      // 108: invokedynamic Í (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: ifeq 14f
      // 110: goto 117
      // 113: invokestatic dev/krypton/5P.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 116: athrow
      // 117: aload 7
      // 119: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26605 ]
      // 11c: lload 2
      // 11d: invokedynamic h (JJ)Lnet/minecraft/class_6862; bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26606 ]
      // 125: lload 2
      // 126: invokedynamic Í (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: lload 2
      // 12c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26607 ]
      // 12f: lcmp
      // 130: ifge 164
      // 133: aload 6
      // 135: ifnull 164
      // 138: goto 13f
      // 13b: invokestatic dev/krypton/5P.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 13e: athrow
      // 13f: ifne 14f
      // 142: goto 149
      // 145: invokestatic dev/krypton/5P.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 148: athrow
      // 149: bipush 0
      // 14a: ireturn
      // 14b: invokestatic dev/krypton/5P.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 14e: athrow
      // 14f: aload 0
      // 150: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26608 ]
      // 153: lload 2
      // 154: invokedynamic ä (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: lload 4
      // 15b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26609 ]
      // 15e: lload 2
      // 15f: invokedynamic Í (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: aload 6
      // 166: ifnull 19e
      // 169: ifeq 19d
      // 16c: goto 173
      // 16f: invokestatic dev/krypton/5P.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 172: athrow
      // 173: aload 7
      // 175: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26610 ]
      // 178: lload 2
      // 179: invokedynamic h (JJ)Lnet/minecraft/class_6862; bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26611 ]
      // 181: lload 2
      // 182: invokedynamic Í (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: aload 6
      // 189: ifnull 19e
      // 18c: goto 193
      // 18f: invokestatic dev/krypton/5P.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 192: athrow
      // 193: ifeq 1a1
      // 196: goto 19d
      // 199: invokestatic dev/krypton/5P.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 19c: athrow
      // 19d: bipush 1
      // 19e: goto 1a2
      // 1a1: bipush 0
      // 1a2: ireturn
   }

   private void __/* $VF was: 1_*/(Object[] param1) {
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
      // 0c: getstatic dev/krypton/5P.b J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26612 ]
      // 17: lxor
      // 18: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26613 ]
      // 1b: land
      // 1c: lstore 4
      // 1e: dup2
      // 1f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26614 ]
      // 22: lxor
      // 23: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26615 ]
      // 26: land
      // 27: lstore 6
      // 29: dup2
      // 2a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26616 ]
      // 2d: lxor
      // 2e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26617 ]
      // 31: land
      // 32: lstore 8
      // 34: pop2
      // 35: invokestatic dev/krypton/9J.5 ()[Ldev/krypton/0Z;
      // 38: astore 10
      // 3a: aload 0
      // 3b: aload 10
      // 3d: ifnull c5
      // 40: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26618 ]
      // 43: lload 2
      // 44: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26619 ]
      // 47: lcmp
      // 48: ifgt 9c
      // 4b: lload 2
      // 4c: invokedynamic ä (Ljava/lang/Object;JJ)I bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: aload 0
      // 52: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26620 ]
      // 55: lload 2
      // 56: invokedynamic ä (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: lload 8
      // 5d: bipush 1
      // 5e: anewarray 124
      // 61: dup_x2
      // 62: dup_x2
      // 63: pop
      // 64: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 67: bipush 0
      // 68: swap
      // 69: aastore
      // 6a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26621 ]
      // 6d: lload 2
      // 6e: invokedynamic Í (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: if_icmpge 98
      // 76: goto 7d
      // 79: invokestatic dev/krypton/5P.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7c: athrow
      // 7d: aload 0
      // 7e: dup
      // 7f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26622 ]
      // 82: lload 2
      // 83: invokedynamic ä (Ljava/lang/Object;JJ)I bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: bipush 1
      // 89: iadd
      // 8a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26623 ]
      // 8d: lload 2
      // 8e: invokedynamic Ó (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93: return
      // 94: invokestatic dev/krypton/5P.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 97: athrow
      // 98: aload 0
      // 99: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26624 ]
      // 9c: lload 2
      // 9d: invokedynamic ä (Ljava/lang/Object;JJ)I bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a2: lload 6
      // a4: dup2_x1
      // a5: pop2
      // a6: bipush 2
      // a7: anewarray 124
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
      // bb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26625 ]
      // be: lload 2
      // bf: invokedynamic µ (Ljava/lang/Object;JJ)V bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c4: aload 0
      // c5: lload 4
      // c7: bipush 1
      // c8: anewarray 124
      // cb: dup_x2
      // cc: dup_x2
      // cd: pop
      // ce: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // d1: bipush 0
      // d2: swap
      // d3: aastore
      // d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26626 ]
      // d7: lload 2
      // d8: invokedynamic Í (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5P.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // dd: return
   }

   private void _u/* $VF was: 1u*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      c<"Ó">(this, a<"r">((int)Constants.ci<"c",2940>(), (long)Constants.cl<"c",26627>() ^ var2), (long)Constants.cl<"c",26628>(), var2);
      c<"Ó">(this, a<"r">((int)Constants.ci<"c",2941>(), (long)Constants.cl<"c",26629>() ^ var2), (long)Constants.cl<"c",26630>(), var2);
      c<"Ó">(this, (boolean)a<"r">((int)Constants.ci<"c",2942>(), (long)Constants.cl<"c",26631>() ^ var2), (long)Constants.cl<"c",26632>(), var2);
   }

   private static boolean _/* $VF was: 2*/(long var0, class_1799 var2) {
      var0 = b ^ var0;
      long var3 = (var0 ^ (long)Constants.cl<"c",26633>()) & (long)Constants.cl<"c",26634>();
      return c<"µ">(new Object[]{var2, c<"h">((long)Constants.cl<"c",26635>(), var0), var3}, (long)Constants.cl<"c",26636>(), var0);
   }

   private static boolean _/* $VF was: 5*/(long var0, class_1799 var2) {
      var0 = b ^ var0;
      long var3 = (var0 ^ (long)Constants.cl<"c",26637>()) & (long)Constants.cl<"c",26638>();
      return c<"µ">(new Object[]{var2, c<"h">((long)Constants.cl<"c",26639>(), var0), var3}, (long)Constants.cl<"c",26640>(), var0);
   }

   static {
      a.b804821ee8d998c32.a.init(5P.class, 138);
      b();
      long var0 = b ^ 132342612896558L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[12];
      int var5 = 0;
      String var6 = "%»\u0002ìXOÊ8hyá\u00009\fý\u0010Lo\u0090\u0007£§Qö\u0012\u0097\u000bnkáÒáp¤\u0080\u0096ç\u008b7ô\u00067P÷Û¦½T}y\u0093Êd\u001bù\u0095WÄ>aúaÞÀ\u009d\u0085fÅIË\u008aê«|´erì:>";
      int var7 = "%»\u0002ìXOÊ8hyá\u00009\fý\u0010Lo\u0090\u0007£§Qö\u0012\u0097\u000bnkáÒáp¤\u0080\u0096ç\u008b7ô\u00067P÷Û¦½T}y\u0093Êd\u001bù\u0095WÄ>aúaÞÀ\u009d\u0085fÅIË\u008aê«|´erì:>"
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
                     d = new Integer[12];
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "ç¨Èl_ê\u0019º\u001eðOV\u0088¤-*";
                  var7 = "ç¨Èl_ê\u0019º\u001eðOV\u0088¤-*".length();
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
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",26641>()) ^ (int)Constants.ci<"c",2943>();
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
                  Cipher.getInstance((String)Constants.cs<"c",15285>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",15286>()),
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
            throw new RuntimeException((String)Constants.cs<"c",15287>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",2944>()) << 24
            | (var10[5] & (int)Constants.ci<"c",2945>()) << 16
            | (var10[6] & (int)Constants.ci<"c",2946>()) << 8
            | var10[7] & (int)Constants.ci<"c",2947>();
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
            (String)Constants.cs<"c",15288>() + (String)Constants.cs<"c",15289>() + var1 + (String)Constants.cs<"c",15290>() + var2.toString(), var5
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
               case 0 -> 30;
               case 1 -> 60;
               case 2 -> 52;
               case 3 -> 11;
               case 4 -> 15;
               case 5 -> 24;
               case 6 -> 58;
               case 7 -> 48;
               case 8 -> 21;
               case 9 -> 3;
               case 10 -> 14;
               case 11 -> 46;
               case 12 -> 26;
               case 13 -> 20;
               case 14 -> 39;
               case 15 -> 29;
               case 16 -> 32;
               case 17 -> 10;
               case 18 -> 41;
               case 19 -> 1;
               case 20 -> 53;
               case 21 -> 37;
               case 22 -> 6;
               case 23 -> 62;
               case 24 -> 17;
               case 25 -> 57;
               case 26 -> 54;
               case 27 -> 63;
               case 28 -> 0;
               case 29 -> 12;
               case 30 -> 56;
               case 31 -> 38;
               case 32 -> 28;
               case 33 -> 5;
               case 34 -> 51;
               case 35 -> 7;
               case 36 -> 4;
               case 37 -> 47;
               case 38 -> 25;
               case 39 -> 50;
               case 40 -> 40;
               case 41 -> 45;
               case 42 -> 16;
               case 43 -> 2;
               case 44 -> 19;
               case 45 -> 43;
               case 46 -> 31;
               case 47 -> 13;
               case 48 -> 23;
               case 49 -> 22;
               case 50 -> 42;
               case 51 -> 18;
               case 52 -> 33;
               case 53 -> 8;
               case 54 -> 36;
               case 55 -> 34;
               case 56 -> 61;
               case 57 -> 35;
               case 58 -> 49;
               case 59 -> 59;
               case 60 -> 55;
               case 61 -> 44;
               case 62 -> 9;
               default -> 27;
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
      i[0] = (String)Constants.cs<"c",15291>();
      var10000[1] = (String)Constants.cs<"c",15292>();
      var10000[2] = void.class;
      j[2] = (String)Constants.cs<"c",15293>();
      var10000[3] = (String)Constants.cs<"c",15294>();
      var10000[4] = (String)Constants.cs<"c",15295>();
      var10000[5] = (String)Constants.cs<"c",15296>();
      var10000[6] = (String)Constants.cs<"c",15297>();
      var10000[7] = long.class;
      j[7] = (String)Constants.cs<"c",15298>();
      var10000[8] = boolean.class;
      j[8] = (String)Constants.cs<"c",15299>();
      var10000[9] = (String)Constants.cs<"c",15300>();
      var10000[10] = (String)Constants.cs<"c",15301>();
      var10000[11] = (String)Constants.cs<"c",15302>();
      var10000[12] = (String)Constants.cs<"c",15303>();
      var10000[13] = (String)Constants.cs<"c",15304>();
      var10000[14] = int.class;
      j[14] = (String)Constants.cs<"c",15305>();
      var10000[15] = (String)Constants.cs<"c",15306>();
      var10000[16] = (String)Constants.cs<"c",15307>();
      var10000[17] = (String)Constants.cs<"c",15308>();
      var10000[18] = (String)Constants.cs<"c",15309>();
      var10000[19] = (String)Constants.cs<"c",15310>();
      var10000[20] = (String)Constants.cs<"c",15311>();
      var10000[21] = (String)Constants.cs<"c",15312>();
      var10000[22] = (String)Constants.cs<"c",15313>();
      var10000[23] = (String)Constants.cs<"c",15314>();
      var10000[24] = (String)Constants.cs<"c",15315>();
      var10000[25] = (String)Constants.cs<"c",15316>();
      var10000[26] = (String)Constants.cs<"c",15317>();
      var10000[27] = (String)Constants.cs<"c",15318>();
      var10000[28] = (String)Constants.cs<"c",15319>();
      var10000[29] = (String)Constants.cs<"c",15320>();
      var10000[30] = (String)Constants.cs<"c",15321>();
      var10000[31] = (String)Constants.cs<"c",15322>();
      var10000[32] = (String)Constants.cs<"c",15323>();
      var10000[33] = (String)Constants.cs<"c",15324>();
      var10000[34] = (String)Constants.cs<"c",15325>();
      var10000[35] = (String)Constants.cs<"c",15326>();
      var10000[36] = (String)Constants.cs<"c",15327>();
      var10000[37] = (String)Constants.cs<"c",15328>();
      var10000[38] = (String)Constants.cs<"c",15329>();
      var10000[39] = (String)Constants.cs<"c",15330>();
      var10000[40] = (String)Constants.cs<"c",15331>();
      var10000[41] = (String)Constants.cs<"c",15332>();
      var10000[42] = (String)Constants.cs<"c",15333>();
      var10000[43] = (String)Constants.cs<"c",15334>();
      var10000[44] = (String)Constants.cs<"c",15335>();
      var10000[45] = (String)Constants.cs<"c",15336>();
      var10000[46] = (String)Constants.cs<"c",15337>();
      var10000[47] = (String)Constants.cs<"c",15338>();
      var10000[48] = (String)Constants.cs<"c",15339>();
      var10000[49] = (String)Constants.cs<"c",15340>();
      var10000[50] = (String)Constants.cs<"c",15341>();
      var10000[51] = (String)Constants.cs<"c",15342>();
      var10000[52] = (String)Constants.cs<"c",15343>();
      var10000[53] = (String)Constants.cs<"c",15344>();
      var10000[54] = (String)Constants.cs<"c",15345>();
      var10000[55] = (String)Constants.cs<"c",15346>();
      var10000[56] = (String)Constants.cs<"c",15347>();
      var10000[57] = (String)Constants.cs<"c",15348>();
      var10000[58] = (String)Constants.cs<"c",15349>();
      var10000[59] = (String)Constants.cs<"c",15350>();
      var10000[60] = (String)Constants.cs<"c",15351>();
      var10000[61] = (String)Constants.cs<"c",15352>();
      var10000[62] = (String)Constants.cs<"c",15353>();
      var10000[63] = (String)Constants.cs<"c",15354>();
      var10000[64] = (String)Constants.cs<"c",15355>();
      var10000[65] = (String)Constants.cs<"c",15356>();
      var10000[66] = (String)Constants.cs<"c",15357>();
      var10000[67] = (String)Constants.cs<"c",15358>();
      var10000[68] = (String)Constants.cs<"c",15359>();
      var10000[69] = (String)Constants.cs<"c",15360>();
      var10000[70] = (String)Constants.cs<"c",15361>();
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

            if (var12.getName().equals((String)Constants.cs<"c",15362>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",15363>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",26642>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",15364>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",26643>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",15365>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",15366>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",15367>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",26644>(), 0L);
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
         if (var8 != 228 && var8 != 211 && var8 != 'h' && var8 != 236) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 205) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 181) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 228) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 211) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'h') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",15368>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",15369>()))
            .append((String)Constants.cs<"c",15370>())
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
            (String)Constants.cs<"c",15371>() + (String)Constants.cs<"c",15372>() + var1 + (String)Constants.cs<"c",15373>() + var2.toString(), var5
         );
      }
   }
}
