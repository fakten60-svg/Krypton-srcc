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
import java.util.Iterator;
import java.util.Map;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1297;
import net.minecraft.class_1309;

public class 6q extends 5u {
   private static final 2l 2R;
   private static final 2l 2;
   private static final Predicate 0;
   private final 2l 2v;
   private final 2l 1;
   private final 2l 2L;
   private final 2l 2_;
   private final 2l 2Q;
   private final 2l 2T;
   private final 2l 2m;
   private final 2l 2s;
   private static final double 3 = 0.03;
   private static final double 4 = 0.99;
   private static final double 2H = 0.8;
   private static final double 2x = 1.5;
   private static final int 8;
   private 4T 2p;
   private 4T 2e;
   private 4j 2n;
   private 4j 5;
   private 4j 2C;
   private 4j 6;
   private 4X 2G;
   private 4j 9;
   private 4j 2E;
   private 4j 2i;
   private final 1A 2u;
   private final Map 26;
   private long 24;
   private static final long b = dev.krypton.d.a(-5382629052808367291L, -9223011358825391724L, MethodHandles.lookup().lookupClass()).a(3918453739048L);
   private static final long[] c;
   private static final Integer[] d;
   private static final Map e = new HashMap(13);
   private static final Object[] i = new Object[221];
   private static final String[] j = new String[221];

   public _q/* $VF was: 6q*/(long var1) {
      var1 = b ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",41584>()) & (long)Constants.cl<"c",41585>();
      long var5 = (var1 ^ (long)Constants.cl<"c",41586>()) & (long)Constants.cl<"c",41587>();
      long var7 = (var1 ^ (long)Constants.cl<"c",41588>()) & (long)Constants.cl<"c",41589>();
      super(var3);
      this.2v = new 2l(0, 0, 0, 0, var7);
      this.1 = new 2l(0, 0, 0, 0, var7);
      this.2L = new 2l(0, 0, 0, 0, var7);
      this.2_ = new 2l(0, 0, 0, 0, var7);
      this.2Q = new 2l(0, 0, 0, 0, var7);
      this.2T = new 2l(0, 0, 0, 0, var7);
      this.2m = new 2l(0, 0, 0, 0, var7);
      this.2s = new 2l(0, 0, 0, 0, var7);
      this.2u = new 1A(var5);
      this.26 = new HashMap();
   }

   @Override
   public native void _/* $VF was: 0*/(Object[] var1);

   @Override
   public native void _/* $VF was: 3*/();

   @3T
   public void _/* $VF was: 2*/(71 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/6q.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41590 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41591 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41592 ]
      // 011: land
      // 012: lstore 4
      // 014: dup2
      // 015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41593 ]
      // 018: lxor
      // 019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41594 ]
      // 01c: land
      // 01d: lstore 6
      // 01f: dup2
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41595 ]
      // 023: lxor
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41596 ]
      // 027: land
      // 028: lstore 8
      // 02a: dup2
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41597 ]
      // 02e: lxor
      // 02f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41598 ]
      // 032: land
      // 033: lstore 10
      // 035: pop2
      // 036: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 039: astore 12
      // 03b: aload 0
      // 03c: aload 12
      // 03e: ifnonnull 065
      // 041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41599 ]
      // 044: lload 2
      // 045: invokedynamic î (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41600 ]
      // 04d: lload 2
      // 04e: invokedynamic î (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: ifnull 086
      // 056: goto 05d
      // 059: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 05c: athrow
      // 05d: aload 0
      // 05e: goto 065
      // 061: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 064: athrow
      // 065: aload 12
      // 067: ifnonnull 0f4
      // 06a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41601 ]
      // 06d: lload 2
      // 06e: invokedynamic î (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41602 ]
      // 076: lload 2
      // 077: invokedynamic î (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: ifnonnull 08b
      // 07f: goto 086
      // 082: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 085: athrow
      // 086: return
      // 087: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 08a: athrow
      // 08b: aload 0
      // 08c: aload 12
      // 08e: ifnonnull 286
      // 091: dup
      // 092: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41603 ]
      // 095: lload 2
      // 096: invokedynamic î (Ljava/lang/Object;JJ)J bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: lconst_1
      // 09c: ladd
      // 09d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41604 ]
      // 0a0: lload 2
      // 0a1: invokedynamic k (Ljava/lang/Object;JJJ)V bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: aload 0
      // 0a7: aload 0
      // 0a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41605 ]
      // 0ab: lload 2
      // 0ac: invokedynamic î (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41606 ]
      // 0b4: lload 2
      // 0b5: invokedynamic î (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: aload 0
      // 0bb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41607 ]
      // 0be: lload 2
      // 0bf: invokedynamic î (Ljava/lang/Object;JJ)Ldev/krypton/1A; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: lload 6
      // 0c6: aload 1
      // 0c7: bipush 4
      // 0c8: anewarray 204
      // 0cb: dup_x1
      // 0cc: swap
      // 0cd: bipush 3
      // 0ce: swap
      // 0cf: aastore
      // 0d0: dup_x2
      // 0d1: dup_x2
      // 0d2: pop
      // 0d3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d6: bipush 2
      // 0d7: swap
      // 0d8: aastore
      // 0d9: dup_x1
      // 0da: swap
      // 0db: bipush 1
      // 0dc: swap
      // 0dd: aastore
      // 0de: dup_x1
      // 0df: swap
      // 0e0: bipush 0
      // 0e1: swap
      // 0e2: aastore
      // 0e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41608 ]
      // 0e6: lload 2
      // 0e7: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: aload 0
      // 0ed: goto 0f4
      // 0f0: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0f3: athrow
      // 0f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41609 ]
      // 0f7: lload 2
      // 0f8: invokedynamic î (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: lload 4
      // 0ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41610 ]
      // 102: lload 2
      // 103: invokedynamic Û (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: ifeq 27e
      // 10b: bipush 0
      // 10c: istore 13
      // 10e: aload 0
      // 10f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41611 ]
      // 112: lload 2
      // 113: invokedynamic î (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41612 ]
      // 11b: lload 2
      // 11c: invokedynamic î (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41613 ]
      // 124: lload 2
      // 125: invokedynamic Û (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: astore 14
      // 12c: bipush 0
      // 12d: istore 15
      // 12f: iload 15
      // 131: aload 14
      // 133: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41614 ]
      // 136: lload 2
      // 137: invokedynamic Û (Ljava/lang/Object;JJ)I bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: if_icmpge 235
      // 13f: aload 14
      // 141: iload 15
      // 143: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41615 ]
      // 146: lload 2
      // 147: invokedynamic Û (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: checkcast net/minecraft/class_1657
      // 14f: astore 16
      // 151: aload 12
      // 153: ifnonnull 279
      // 156: aload 16
      // 158: aload 12
      // 15a: ifnonnull 1a6
      // 15d: goto 164
      // 160: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 163: athrow
      // 164: aload 0
      // 165: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41616 ]
      // 168: lload 2
      // 169: invokedynamic î (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41617 ]
      // 171: lload 2
      // 172: invokedynamic î (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: if_acmpne 188
      // 17a: goto 181
      // 17d: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 180: athrow
      // 181: goto 22d
      // 184: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 187: athrow
      // 188: aload 0
      // 189: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41618 ]
      // 18c: lload 2
      // 18d: invokedynamic î (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 192: aload 16
      // 194: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41619 ]
      // 197: lload 2
      // 198: invokedynamic Û (Ljava/lang/Object;JJ)Ljava/util/UUID; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41620 ]
      // 1a0: lload 2
      // 1a1: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: checkcast dev/krypton/1A
      // 1a9: astore 17
      // 1ab: aload 12
      // 1ad: ifnonnull 200
      // 1b0: aload 17
      // 1b2: ifnonnull 1e8
      // 1b5: goto 1bc
      // 1b8: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1bb: athrow
      // 1bc: new dev/krypton/1A
      // 1bf: dup
      // 1c0: lload 10
      // 1c2: invokespecial dev/krypton/1A.<init> (J)V
      // 1c5: astore 17
      // 1c7: aload 0
      // 1c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41621 ]
      // 1cb: lload 2
      // 1cc: invokedynamic î (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d1: aload 16
      // 1d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41622 ]
      // 1d6: lload 2
      // 1d7: invokedynamic Û (Ljava/lang/Object;JJ)Ljava/util/UUID; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dc: aload 17
      // 1de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41623 ]
      // 1e1: lload 2
      // 1e2: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e7: pop
      // 1e8: aload 17
      // 1ea: aload 0
      // 1eb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41624 ]
      // 1ee: lload 2
      // 1ef: invokedynamic î (Ljava/lang/Object;JJ)J bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41625 ]
      // 1f7: lload 2
      // 1f8: invokedynamic k (Ljava/lang/Object;JJJ)V bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fd: iinc 13 1
      // 200: aload 0
      // 201: aload 16
      // 203: aload 17
      // 205: lload 6
      // 207: aload 1
      // 208: bipush 4
      // 209: anewarray 204
      // 20c: dup_x1
      // 20d: swap
      // 20e: bipush 3
      // 20f: swap
      // 210: aastore
      // 211: dup_x2
      // 212: dup_x2
      // 213: pop
      // 214: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 217: bipush 2
      // 218: swap
      // 219: aastore
      // 21a: dup_x1
      // 21b: swap
      // 21c: bipush 1
      // 21d: swap
      // 21e: aastore
      // 21f: dup_x1
      // 220: swap
      // 221: bipush 0
      // 222: swap
      // 223: aastore
      // 224: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41626 ]
      // 227: lload 2
      // 228: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22d: iinc 15 1
      // 230: aload 12
      // 232: ifnull 12f
      // 235: aload 0
      // 236: aload 12
      // 238: ifnonnull 261
      // 23b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41627 ]
      // 23e: lload 2
      // 23f: invokedynamic î (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 244: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41628 ]
      // 247: lload 2
      // 248: invokedynamic Û (Ljava/lang/Object;JJ)I bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24d: iload 13
      // 24f: if_icmple 279
      // 252: goto 259
      // 255: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 258: athrow
      // 259: aload 0
      // 25a: goto 261
      // 25d: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 260: athrow
      // 261: lload 8
      // 263: bipush 1
      // 264: anewarray 204
      // 267: dup_x2
      // 268: dup_x2
      // 269: pop
      // 26a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 26d: bipush 0
      // 26e: swap
      // 26f: aastore
      // 270: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41629 ]
      // 273: lload 2
      // 274: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 279: aload 12
      // 27b: ifnull 2c1
      // 27e: aload 0
      // 27f: goto 286
      // 282: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 285: athrow
      // 286: aload 12
      // 288: ifnonnull 2af
      // 28b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41630 ]
      // 28e: lload 2
      // 28f: invokedynamic î (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 294: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41631 ]
      // 297: lload 2
      // 298: invokedynamic Û (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29d: ifne 2c1
      // 2a0: goto 2a7
      // 2a3: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2a6: athrow
      // 2a7: aload 0
      // 2a8: goto 2af
      // 2ab: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2ae: athrow
      // 2af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41632 ]
      // 2b2: lload 2
      // 2b3: invokedynamic î (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41633 ]
      // 2bb: lload 2
      // 2bc: invokedynamic Û (Ljava/lang/Object;JJ)V bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c1: return
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private void _F/* $VF was: 6F*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      0Z[] var4 = 7G.1();
      Iterator var5 = c<"Û">(
         c<"Û">(c<"î">(this, (long)Constants.cl<"c",41634>(), var2), (long)Constants.cl<"c",41635>(), var2), (long)Constants.cl<"c",41636>(), var2
      );

      label47:
      while (true) {
         Object var10000 = var5;
         long var10001 = (long)Constants.cl<"c",41637>();
         long var10002 = var2;

         while (c<"Û">(var10000, var10001, var10002)) {
            label36: {
               try {
                  var10000 = var5;
                  if (var2 <= (long)Constants.cl<"c",41638>()) {
                     if (var4 != null) {
                        break label36;
                     }

                     var10001 = (long)Constants.cl<"c",41639>();
                     var10002 = var2;
                     if (var2 > (long)Constants.cl<"c",41640>()) {
                        continue;
                     }

                     var10000 = c<"Û">(var5, var10001, var2);
                  }

                  if (c<"î">((1A)var10000, (long)Constants.cl<"c",41641>(), var2) == c<"î">(this, (long)Constants.cl<"c",41642>(), var2)) {
                     continue label47;
                  }
               } catch (2Q var6) {
                  throw a(var6);
               }

               var10000 = var5;
            }

            c<"Û">(var10000, (long)Constants.cl<"c",41643>(), var2);
            if (var4 == null) {
               continue label47;
            }
            break;
         }

         while (var2 >= (long)Constants.cl<"c",41644>()) {
            if (var4 == null) {
               continue label47;
            }
         }

         return;
      }
   }

   private void _M/* $VF was: 8M*/(Object[] param1) {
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
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast net/minecraft/class_1657
      // 011: astore 6
      // 013: dup
      // 014: bipush 3
      // 015: aaload
      // 016: checkcast dev/krypton/71
      // 019: astore 2
      // 01a: dup
      // 01b: bipush 1
      // 01c: aaload
      // 01d: checkcast dev/krypton/1A
      // 020: astore 5
      // 022: pop
      // 023: getstatic dev/krypton/6q.b J
      // 026: lload 3
      // 027: lxor
      // 028: lstore 3
      // 029: lload 3
      // 02a: dup2
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41645 ]
      // 02e: lxor
      // 02f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41646 ]
      // 032: land
      // 033: lstore 7
      // 035: dup2
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41647 ]
      // 039: lxor
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41648 ]
      // 03d: land
      // 03e: lstore 9
      // 040: dup2
      // 041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41649 ]
      // 044: lxor
      // 045: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41650 ]
      // 048: land
      // 049: lstore 11
      // 04b: pop2
      // 04c: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 04f: astore 13
      // 051: aload 6
      // 053: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41651 ]
      // 056: lload 3
      // 057: invokedynamic t (JJ)Lnet/minecraft/class_1268; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41652 ]
      // 05f: lload 3
      // 060: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: astore 14
      // 067: aload 13
      // 069: aload 6
      // 06b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41653 ]
      // 06e: lload 3
      // 06f: invokedynamic t (JJ)Lnet/minecraft/class_1268; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41654 ]
      // 077: lload 3
      // 078: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: astore 15
      // 07f: ifnonnull 16b
      // 082: aload 0
      // 083: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41655 ]
      // 086: lload 3
      // 087: lcmp
      // 088: ifle 118
      // 08b: aload 14
      // 08d: lload 7
      // 08f: bipush 2
      // 090: anewarray 204
      // 093: dup_x2
      // 094: dup_x2
      // 095: pop
      // 096: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 099: bipush 1
      // 09a: swap
      // 09b: aastore
      // 09c: dup_x1
      // 09d: swap
      // 09e: bipush 0
      // 09f: swap
      // 0a0: aastore
      // 0a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41656 ]
      // 0a4: lload 3
      // 0a5: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: ifne 117
      // 0ad: goto 0b4
      // 0b0: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b3: athrow
      // 0b4: aload 0
      // 0b5: aload 13
      // 0b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41657 ]
      // 0ba: lload 3
      // 0bb: lcmp
      // 0bc: ifle 162
      // 0bf: ifnonnull 13f
      // 0c2: goto 0c9
      // 0c5: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c8: athrow
      // 0c9: aload 15
      // 0cb: lload 7
      // 0cd: bipush 2
      // 0ce: anewarray 204
      // 0d1: dup_x2
      // 0d2: dup_x2
      // 0d3: pop
      // 0d4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d7: bipush 1
      // 0d8: swap
      // 0d9: aastore
      // 0da: dup_x1
      // 0db: swap
      // 0dc: bipush 0
      // 0dd: swap
      // 0de: aastore
      // 0df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41658 ]
      // 0e2: lload 3
      // 0e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41659 ]
      // 0e6: lcmp
      // 0e7: ifgt 138
      // 0ea: lload 3
      // 0eb: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: ifne 117
      // 0f3: goto 0fa
      // 0f6: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0f9: athrow
      // 0fa: aload 5
      // 0fc: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4996 ]
      // 0ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41660 ]
      // 102: lload 3
      // 103: lxor
      // 104: invokedynamic z (IJ)I bsm=dev/krypton/6q.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41661 ]
      // 10c: lload 3
      // 10d: invokedynamic k (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: return
      // 113: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 116: athrow
      // 117: aload 0
      // 118: lload 9
      // 11a: aload 6
      // 11c: aload 5
      // 11e: bipush 3
      // 11f: anewarray 204
      // 122: dup_x1
      // 123: swap
      // 124: bipush 2
      // 125: swap
      // 126: aastore
      // 127: dup_x1
      // 128: swap
      // 129: bipush 1
      // 12a: swap
      // 12b: aastore
      // 12c: dup_x2
      // 12d: dup_x2
      // 12e: pop
      // 12f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 132: bipush 0
      // 133: swap
      // 134: aastore
      // 135: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41662 ]
      // 138: lload 3
      // 139: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: aload 0
      // 13f: lload 11
      // 141: aload 6
      // 143: aload 5
      // 145: aload 2
      // 146: bipush 4
      // 147: anewarray 204
      // 14a: dup_x1
      // 14b: swap
      // 14c: bipush 3
      // 14d: swap
      // 14e: aastore
      // 14f: dup_x1
      // 150: swap
      // 151: bipush 2
      // 152: swap
      // 153: aastore
      // 154: dup_x1
      // 155: swap
      // 156: bipush 1
      // 157: swap
      // 158: aastore
      // 159: dup_x2
      // 15a: dup_x2
      // 15b: pop
      // 15c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 15f: bipush 0
      // 160: swap
      // 161: aastore
      // 162: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41663 ]
      // 165: lload 3
      // 166: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: return
   }

   private boolean _/* $VF was: 8*/(Object[] param1) {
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
      // 04: checkcast net/minecraft/class_1799
      // 07: astore 4
      // 09: dup
      // 0a: bipush 1
      // 0b: aaload
      // 0c: checkcast java/lang/Long
      // 0f: invokevirtual java/lang/Long.longValue ()J
      // 12: lstore 2
      // 13: pop
      // 14: getstatic dev/krypton/6q.b J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 1d: astore 5
      // 1f: aload 4
      // 21: aload 5
      // 23: ifnonnull 41
      // 26: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41664 ]
      // 29: lload 2
      // 2a: invokedynamic Û (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: ifeq 3f
      // 32: goto 39
      // 35: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 38: athrow
      // 39: bipush 0
      // 3a: ireturn
      // 3b: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3e: athrow
      // 3f: aload 4
      // 41: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41665 ]
      // 44: lload 2
      // 45: invokedynamic Û (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: lload 2
      // 4b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41666 ]
      // 4e: lcmp
      // 4f: ifgt 90
      // 52: aload 5
      // 54: ifnonnull 90
      // 57: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41667 ]
      // 5a: lload 2
      // 5b: invokedynamic t (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: if_acmpeq ba
      // 63: goto 6a
      // 66: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 69: athrow
      // 6a: aload 4
      // 6c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41668 ]
      // 6f: lload 2
      // 70: lcmp
      // 71: ifle a5
      // 74: aload 5
      // 76: ifnonnull a5
      // 79: goto 80
      // 7c: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7f: athrow
      // 80: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41669 ]
      // 83: lload 2
      // 84: invokedynamic Û (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: goto 90
      // 8c: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 8f: athrow
      // 90: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41670 ]
      // 93: lload 2
      // 94: invokedynamic t (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99: if_acmpeq ba
      // 9c: aload 4
      // 9e: goto a5
      // a1: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // a4: athrow
      // a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41671 ]
      // a8: lload 2
      // a9: invokedynamic Û (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41672 ]
      // b1: lload 2
      // b2: invokedynamic t (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b7: if_acmpne c2
      // ba: bipush 1
      // bb: goto c3
      // be: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // c1: athrow
      // c2: bipush 0
      // c3: ireturn
   }

   private void _Y/* $VF was: 2Y*/(Object[] param1) {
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
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast dev/krypton/1A
      // 007: astore 2
      // 008: dup
      // 009: bipush 0
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 4
      // 013: dup
      // 014: bipush 1
      // 015: aaload
      // 016: checkcast net/minecraft/class_1657
      // 019: astore 3
      // 01a: pop
      // 01b: getstatic dev/krypton/6q.b J
      // 01e: lload 4
      // 020: lxor
      // 021: lstore 4
      // 023: lload 4
      // 025: dup2
      // 026: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41673 ]
      // 029: lxor
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41674 ]
      // 02d: land
      // 02e: lstore 6
      // 030: dup2
      // 031: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41675 ]
      // 034: lxor
      // 035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41676 ]
      // 038: land
      // 039: lstore 8
      // 03b: pop2
      // 03c: aload 3
      // 03d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41677 ]
      // 040: lload 4
      // 042: invokedynamic Û (Ljava/lang/Object;JJ)F bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: fstore 11
      // 049: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 04c: aload 3
      // 04d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41678 ]
      // 050: lload 4
      // 052: invokedynamic Û (Ljava/lang/Object;JJ)F bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: fstore 12
      // 059: aload 3
      // 05a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41679 ]
      // 05d: lload 4
      // 05f: invokedynamic Û (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: astore 13
      // 066: aload 3
      // 067: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41680 ]
      // 06a: lload 4
      // 06c: invokedynamic Û (Ljava/lang/Object;JJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: dstore 14
      // 073: aload 3
      // 074: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41681 ]
      // 077: lload 4
      // 079: invokedynamic Û (Ljava/lang/Object;JJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: dstore 16
      // 080: aload 3
      // 081: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41682 ]
      // 084: lload 4
      // 086: invokedynamic Û (Ljava/lang/Object;JJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: dstore 18
      // 08d: astore 10
      // 08f: aload 3
      // 090: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41683 ]
      // 093: lload 4
      // 095: invokedynamic Û (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: istore 20
      // 09c: aload 10
      // 09e: aload 0
      // 09f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41684 ]
      // 0a2: lload 4
      // 0a4: invokedynamic î (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41685 ]
      // 0ac: lload 4
      // 0ae: invokedynamic î (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41686 ]
      // 0b6: lload 4
      // 0b8: invokedynamic Û (Ljava/lang/Object;JJ)J bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: lstore 21
      // 0bf: aload 0
      // 0c0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41687 ]
      // 0c3: lload 4
      // 0c5: invokedynamic î (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: lload 6
      // 0cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41688 ]
      // 0cf: lload 4
      // 0d1: invokedynamic Û (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: istore 23
      // 0d8: ifnonnull 42e
      // 0db: aload 2
      // 0dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41689 ]
      // 0df: lload 4
      // 0e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41690 ]
      // 0e4: lcmp
      // 0e5: ifgt 34b
      // 0e8: lload 4
      // 0ea: invokedynamic î (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: ifeq 348
      // 0f2: goto 0f9
      // 0f5: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0f8: athrow
      // 0f9: aload 2
      // 0fa: aload 10
      // 0fc: ifnonnull 416
      // 0ff: goto 106
      // 102: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 105: athrow
      // 106: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41691 ]
      // 109: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41692 ]
      // 10c: lload 4
      // 10e: lcmp
      // 10f: iflt 34b
      // 112: lload 4
      // 114: invokedynamic î (Ljava/lang/Object;JJ)J bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: lload 21
      // 11b: lcmp
      // 11c: ifne 348
      // 11f: goto 126
      // 122: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 125: athrow
      // 126: aload 2
      // 127: aload 10
      // 129: ifnonnull 416
      // 12c: goto 133
      // 12f: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 132: athrow
      // 133: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41693 ]
      // 136: lload 4
      // 138: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41694 ]
      // 13b: lcmp
      // 13c: ifgt 34b
      // 13f: lload 4
      // 141: invokedynamic î (Ljava/lang/Object;JJ)Lnet/minecraft/class_1937; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: aload 0
      // 147: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41695 ]
      // 14a: lload 4
      // 14c: invokedynamic î (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41696 ]
      // 154: lload 4
      // 156: invokedynamic î (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: if_acmpne 348
      // 15e: goto 165
      // 161: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 164: athrow
      // 165: aload 2
      // 166: aload 10
      // 168: ifnonnull 416
      // 16b: goto 172
      // 16e: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 171: athrow
      // 172: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41697 ]
      // 175: lload 4
      // 177: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41698 ]
      // 17a: lcmp
      // 17b: ifgt 34b
      // 17e: lload 4
      // 180: invokedynamic î (Ljava/lang/Object;JJ)F bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: fload 11
      // 187: fcmpl
      // 188: ifne 348
      // 18b: goto 192
      // 18e: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 191: athrow
      // 192: aload 2
      // 193: aload 10
      // 195: ifnonnull 416
      // 198: goto 19f
      // 19b: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 19e: athrow
      // 19f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41699 ]
      // 1a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41700 ]
      // 1a5: lload 4
      // 1a7: lcmp
      // 1a8: ifle 34b
      // 1ab: lload 4
      // 1ad: invokedynamic î (Ljava/lang/Object;JJ)F bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b2: fload 12
      // 1b4: fcmpl
      // 1b5: ifne 348
      // 1b8: goto 1bf
      // 1bb: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1be: athrow
      // 1bf: aload 2
      // 1c0: aload 10
      // 1c2: ifnonnull 416
      // 1c5: goto 1cc
      // 1c8: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1cb: athrow
      // 1cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41701 ]
      // 1cf: lload 4
      // 1d1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41702 ]
      // 1d4: lcmp
      // 1d5: ifge 34b
      // 1d8: lload 4
      // 1da: invokedynamic î (Ljava/lang/Object;JJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1df: dload 14
      // 1e1: dcmpl
      // 1e2: ifne 348
      // 1e5: goto 1ec
      // 1e8: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1eb: athrow
      // 1ec: aload 2
      // 1ed: aload 10
      // 1ef: ifnonnull 416
      // 1f2: goto 1f9
      // 1f5: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1f8: athrow
      // 1f9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41703 ]
      // 1fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41704 ]
      // 1ff: lload 4
      // 201: lcmp
      // 202: ifle 34b
      // 205: lload 4
      // 207: invokedynamic î (Ljava/lang/Object;JJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20c: dload 16
      // 20e: dcmpl
      // 20f: ifne 348
      // 212: goto 219
      // 215: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 218: athrow
      // 219: aload 2
      // 21a: aload 10
      // 21c: ifnonnull 416
      // 21f: goto 226
      // 222: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 225: athrow
      // 226: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41705 ]
      // 229: lload 4
      // 22b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41706 ]
      // 22e: lcmp
      // 22f: ifge 34b
      // 232: lload 4
      // 234: invokedynamic î (Ljava/lang/Object;JJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 239: dload 18
      // 23b: dcmpl
      // 23c: ifne 348
      // 23f: goto 246
      // 242: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 245: athrow
      // 246: aload 2
      // 247: aload 10
      // 249: ifnonnull 416
      // 24c: goto 253
      // 24f: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 252: athrow
      // 253: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41707 ]
      // 256: lload 4
      // 258: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41708 ]
      // 25b: lcmp
      // 25c: ifge 34b
      // 25f: lload 4
      // 261: invokedynamic î (Ljava/lang/Object;JJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 266: aload 13
      // 268: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41709 ]
      // 26b: lload 4
      // 26d: invokedynamic î (Ljava/lang/Object;JJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 272: dcmpl
      // 273: ifne 348
      // 276: goto 27d
      // 279: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 27c: athrow
      // 27d: aload 2
      // 27e: aload 10
      // 280: ifnonnull 416
      // 283: goto 28a
      // 286: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 289: athrow
      // 28a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41710 ]
      // 28d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41711 ]
      // 290: lload 4
      // 292: lcmp
      // 293: ifle 34b
      // 296: lload 4
      // 298: invokedynamic î (Ljava/lang/Object;JJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29d: aload 13
      // 29f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41712 ]
      // 2a2: lload 4
      // 2a4: invokedynamic î (Ljava/lang/Object;JJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a9: dcmpl
      // 2aa: ifne 348
      // 2ad: goto 2b4
      // 2b0: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2b3: athrow
      // 2b4: aload 2
      // 2b5: aload 10
      // 2b7: ifnonnull 416
      // 2ba: goto 2c1
      // 2bd: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2c0: athrow
      // 2c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41713 ]
      // 2c4: lload 4
      // 2c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41714 ]
      // 2c9: lcmp
      // 2ca: ifge 34b
      // 2cd: lload 4
      // 2cf: invokedynamic î (Ljava/lang/Object;JJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d4: aload 13
      // 2d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41715 ]
      // 2d9: lload 4
      // 2db: invokedynamic î (Ljava/lang/Object;JJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e0: dcmpl
      // 2e1: ifne 348
      // 2e4: goto 2eb
      // 2e7: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2ea: athrow
      // 2eb: aload 2
      // 2ec: aload 10
      // 2ee: ifnonnull 416
      // 2f1: goto 2f8
      // 2f4: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2f7: athrow
      // 2f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41716 ]
      // 2fb: lload 4
      // 2fd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41717 ]
      // 300: lcmp
      // 301: ifgt 34b
      // 304: lload 4
      // 306: invokedynamic î (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30b: iload 20
      // 30d: if_icmpne 348
      // 310: goto 317
      // 313: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 316: athrow
      // 317: aload 2
      // 318: aload 10
      // 31a: ifnonnull 416
      // 31d: goto 324
      // 320: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 323: athrow
      // 324: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41718 ]
      // 327: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41719 ]
      // 32a: lload 4
      // 32c: lcmp
      // 32d: ifle 34b
      // 330: lload 4
      // 332: invokedynamic î (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 337: iload 23
      // 339: if_icmpne 348
      // 33c: goto 343
      // 33f: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 342: athrow
      // 343: return
      // 344: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 347: athrow
      // 348: aload 2
      // 349: lload 21
      // 34b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41720 ]
      // 34e: lload 4
      // 350: invokedynamic k (Ljava/lang/Object;JJJ)V bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 355: aload 2
      // 356: aload 0
      // 357: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41721 ]
      // 35a: lload 4
      // 35c: invokedynamic î (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 361: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41722 ]
      // 364: lload 4
      // 366: invokedynamic î (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41723 ]
      // 36e: lload 4
      // 370: invokedynamic k (Ljava/lang/Object;Lnet/minecraft/class_1937;JJ)V bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 375: aload 2
      // 376: fload 11
      // 378: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41724 ]
      // 37b: lload 4
      // 37d: invokedynamic k (Ljava/lang/Object;FJJ)V bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 382: aload 2
      // 383: fload 12
      // 385: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41725 ]
      // 388: lload 4
      // 38a: invokedynamic k (Ljava/lang/Object;FJJ)V bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38f: aload 2
      // 390: dload 14
      // 392: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41726 ]
      // 395: lload 4
      // 397: invokedynamic k (Ljava/lang/Object;DJJ)V bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39c: aload 2
      // 39d: dload 16
      // 39f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41727 ]
      // 3a2: lload 4
      // 3a4: invokedynamic k (Ljava/lang/Object;DJJ)V bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a9: aload 2
      // 3aa: dload 18
      // 3ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41728 ]
      // 3af: lload 4
      // 3b1: invokedynamic k (Ljava/lang/Object;DJJ)V bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b6: aload 2
      // 3b7: aload 13
      // 3b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41729 ]
      // 3bc: lload 4
      // 3be: invokedynamic î (Ljava/lang/Object;JJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41730 ]
      // 3c6: lload 4
      // 3c8: invokedynamic k (Ljava/lang/Object;DJJ)V bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3cd: aload 2
      // 3ce: aload 13
      // 3d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41731 ]
      // 3d3: lload 4
      // 3d5: invokedynamic î (Ljava/lang/Object;JJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41732 ]
      // 3dd: lload 4
      // 3df: invokedynamic k (Ljava/lang/Object;DJJ)V bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e4: aload 2
      // 3e5: aload 13
      // 3e7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41733 ]
      // 3ea: lload 4
      // 3ec: invokedynamic î (Ljava/lang/Object;JJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41734 ]
      // 3f4: lload 4
      // 3f6: invokedynamic k (Ljava/lang/Object;DJJ)V bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fb: aload 2
      // 3fc: iload 20
      // 3fe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41735 ]
      // 401: lload 4
      // 403: invokedynamic k (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 408: aload 2
      // 409: iload 23
      // 40b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41736 ]
      // 40e: lload 4
      // 410: invokedynamic k (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 415: aload 2
      // 416: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4997 ]
      // 419: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41737 ]
      // 41c: lload 4
      // 41e: lxor
      // 41f: invokedynamic z (IJ)I bsm=dev/krypton/6q.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 424: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41738 ]
      // 427: lload 4
      // 429: invokedynamic k (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42e: fload 12
      // 430: f2d
      // 431: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41739 ]
      // 434: lload 4
      // 436: invokedynamic ý (DJJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43b: d2f
      // 43c: fstore 24
      // 43e: fload 11
      // 440: f2d
      // 441: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41740 ]
      // 444: lload 4
      // 446: invokedynamic ý (DJJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44b: d2f
      // 44c: fstore 25
      // 44e: fload 25
      // 450: f2d
      // 451: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41741 ]
      // 454: lload 4
      // 456: invokedynamic ý (DJJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45b: dneg
      // 45c: fload 24
      // 45e: f2d
      // 45f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41742 ]
      // 462: lload 4
      // 464: invokedynamic ý (DJJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 469: dmul
      // 46a: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2411 ]
      // 46d: dmul
      // 46e: dstore 26
      // 470: fload 24
      // 472: f2d
      // 473: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41743 ]
      // 476: lload 4
      // 478: invokedynamic ý (DJJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47d: dneg
      // 47e: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2412 ]
      // 481: dmul
      // 482: dstore 28
      // 484: fload 25
      // 486: f2d
      // 487: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41744 ]
      // 48a: lload 4
      // 48c: invokedynamic ý (DJJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 491: fload 24
      // 493: f2d
      // 494: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41745 ]
      // 497: lload 4
      // 499: invokedynamic ý (DJJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49e: dmul
      // 49f: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2413 ]
      // 4a2: dmul
      // 4a3: dstore 30
      // 4a5: dload 26
      // 4a7: aload 13
      // 4a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41746 ]
      // 4ac: lload 4
      // 4ae: lcmp
      // 4af: iflt 4d1
      // 4b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41747 ]
      // 4b5: lload 4
      // 4b7: invokedynamic î (Ljava/lang/Object;JJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4bc: dadd
      // 4bd: aload 10
      // 4bf: ifnonnull 50b
      // 4c2: dstore 26
      // 4c4: dload 30
      // 4c6: lload 4
      // 4c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41748 ]
      // 4cb: lcmp
      // 4cc: ifge 4ff
      // 4cf: aload 13
      // 4d1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41749 ]
      // 4d4: lload 4
      // 4d6: invokedynamic î (Ljava/lang/Object;JJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4db: dadd
      // 4dc: dstore 30
      // 4de: iload 20
      // 4e0: ifne 4f4
      // 4e3: dload 28
      // 4e5: aload 13
      // 4e7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41750 ]
      // 4ea: lload 4
      // 4ec: invokedynamic î (Ljava/lang/Object;JJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f1: dadd
      // 4f2: dstore 28
      // 4f4: aload 3
      // 4f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41751 ]
      // 4f8: lload 4
      // 4fa: invokedynamic Û (Ljava/lang/Object;JJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ff: aload 3
      // 500: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41752 ]
      // 503: lload 4
      // 505: invokedynamic Û (Ljava/lang/Object;JJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50a: dsub
      // 50b: dstore 32
      // 50d: dload 16
      // 50f: dload 32
      // 511: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2414 ]
      // 514: dsub
      // 515: dadd
      // 516: dstore 16
      // 518: aload 2
      // 519: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41753 ]
      // 51c: lload 4
      // 51e: invokedynamic î (Ljava/lang/Object;JJ)[D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 523: astore 34
      // 525: bipush 0
      // 526: istore 35
      // 528: aload 34
      // 52a: bipush 0
      // 52b: dload 14
      // 52d: dastore
      // 52e: aload 34
      // 530: bipush 1
      // 531: dload 16
      // 533: dastore
      // 534: aload 34
      // 536: bipush 2
      // 537: dload 18
      // 539: dastore
      // 53a: iinc 35 1
      // 53d: aload 2
      // 53e: dload 14
      // 540: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41754 ]
      // 543: lload 4
      // 545: invokedynamic k (Ljava/lang/Object;DJJ)V bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54a: aload 2
      // 54b: dload 16
      // 54d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41755 ]
      // 550: lload 4
      // 552: invokedynamic k (Ljava/lang/Object;DJJ)V bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 557: aload 2
      // 558: dload 18
      // 55a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41756 ]
      // 55d: lload 4
      // 55f: invokedynamic k (Ljava/lang/Object;DJJ)V bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 564: bipush 0
      // 565: istore 36
      // 567: aconst_null
      // 568: astore 37
      // 56a: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2415 ]
      // 56d: dstore 38
      // 56f: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2416 ]
      // 572: dstore 40
      // 574: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2417 ]
      // 577: dstore 42
      // 579: bipush 0
      // 57a: istore 44
      // 57c: iload 44
      // 57e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4998 ]
      // 581: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41757 ]
      // 584: lload 4
      // 586: lxor
      // 587: invokedynamic z (IJ)I bsm=dev/krypton/6q.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58c: if_icmpge 7a8
      // 58f: dload 14
      // 591: dload 26
      // 593: dadd
      // 594: dstore 45
      // 596: dload 16
      // 598: dload 28
      // 59a: dadd
      // 59b: dstore 47
      // 59d: dload 18
      // 59f: dload 30
      // 5a1: dadd
      // 5a2: dstore 49
      // 5a4: dload 47
      // 5a6: aload 0
      // 5a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41758 ]
      // 5aa: lload 4
      // 5ac: invokedynamic î (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41759 ]
      // 5b4: lload 4
      // 5b6: invokedynamic î (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5bb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41760 ]
      // 5be: lload 4
      // 5c0: invokedynamic Û (Ljava/lang/Object;JJ)I bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c5: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4999 ]
      // 5c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41761 ]
      // 5cb: lload 4
      // 5cd: lxor
      // 5ce: invokedynamic z (IJ)I bsm=dev/krypton/6q.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d3: isub
      // 5d4: i2d
      // 5d5: dcmpg
      // 5d6: ifge 5e0
      // 5d9: goto 7a8
      // 5dc: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5df: athrow
      // 5e0: aload 0
      // 5e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41762 ]
      // 5e4: lload 4
      // 5e6: invokedynamic î (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5eb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41763 ]
      // 5ee: lload 4
      // 5f0: invokedynamic î (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f5: new net/minecraft/class_3959
      // 5f8: dup
      // 5f9: new net/minecraft/class_243
      // 5fc: dup
      // 5fd: dload 14
      // 5ff: dload 16
      // 601: dload 18
      // 603: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 606: new net/minecraft/class_243
      // 609: dup
      // 60a: dload 45
      // 60c: dload 47
      // 60e: dload 49
      // 610: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 613: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41764 ]
      // 616: lload 4
      // 618: invokedynamic t (JJ)Lnet/minecraft/class_3959$class_3960; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41765 ]
      // 620: lload 4
      // 622: invokedynamic t (JJ)Lnet/minecraft/class_3959$class_242; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 627: aload 3
      // 628: invokespecial net/minecraft/class_3959.<init> (Lnet/minecraft/class_243;Lnet/minecraft/class_243;Lnet/minecraft/class_3959$class_3960;Lnet/minecraft/class_3959$class_242;Lnet/minecraft/class_1297;)V
      // 62b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41766 ]
      // 62e: lload 4
      // 630: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_3965; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 635: astore 51
      // 637: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41767 ]
      // 63a: lload 4
      // 63c: lcmp
      // 63d: iflt 72d
      // 640: aload 10
      // 642: ifnonnull 72d
      // 645: aload 51
      // 647: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41768 ]
      // 64a: lload 4
      // 64c: invokedynamic Û (Ljava/lang/Object;JJ)Lnet/minecraft/class_239$class_240; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 651: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41769 ]
      // 654: lload 4
      // 656: invokedynamic t (JJ)Lnet/minecraft/class_239$class_240; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65b: if_acmpne 6f1
      // 65e: goto 665
      // 661: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 664: athrow
      // 665: aload 51
      // 667: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41770 ]
      // 66a: lload 4
      // 66c: invokedynamic Û (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 671: astore 52
      // 673: aload 34
      // 675: iload 35
      // 677: bipush 3
      // 678: imul
      // 679: aload 52
      // 67b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41771 ]
      // 67e: lload 4
      // 680: invokedynamic î (Ljava/lang/Object;JJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 685: dastore
      // 686: aload 34
      // 688: iload 35
      // 68a: bipush 3
      // 68b: imul
      // 68c: bipush 1
      // 68d: iadd
      // 68e: aload 52
      // 690: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41772 ]
      // 693: lload 4
      // 695: invokedynamic î (Ljava/lang/Object;JJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69a: dastore
      // 69b: aload 34
      // 69d: iload 35
      // 69f: bipush 3
      // 6a0: imul
      // 6a1: bipush 2
      // 6a2: iadd
      // 6a3: aload 52
      // 6a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41773 ]
      // 6a8: lload 4
      // 6aa: invokedynamic î (Ljava/lang/Object;JJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6af: dastore
      // 6b0: iinc 35 1
      // 6b3: bipush 1
      // 6b4: istore 36
      // 6b6: aload 52
      // 6b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41774 ]
      // 6bb: lload 4
      // 6bd: invokedynamic î (Ljava/lang/Object;JJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c2: dstore 38
      // 6c4: aload 52
      // 6c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41775 ]
      // 6c9: lload 4
      // 6cb: invokedynamic î (Ljava/lang/Object;JJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d0: dstore 40
      // 6d2: aload 52
      // 6d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41776 ]
      // 6d7: lload 4
      // 6d9: invokedynamic î (Ljava/lang/Object;JJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6de: dstore 42
      // 6e0: aload 51
      // 6e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41777 ]
      // 6e5: lload 4
      // 6e7: invokedynamic Û (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6ec: astore 37
      // 6ee: goto 7a8
      // 6f1: dload 45
      // 6f3: lload 4
      // 6f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41778 ]
      // 6f8: lcmp
      // 6f9: ifge 709
      // 6fc: aload 10
      // 6fe: ifnonnull 77d
      // 701: dstore 14
      // 703: dload 47
      // 705: dstore 16
      // 707: dload 49
      // 709: dstore 18
      // 70b: aload 34
      // 70d: iload 35
      // 70f: bipush 3
      // 710: imul
      // 711: dload 14
      // 713: dastore
      // 714: aload 34
      // 716: iload 35
      // 718: bipush 3
      // 719: imul
      // 71a: bipush 1
      // 71b: iadd
      // 71c: dload 16
      // 71e: dastore
      // 71f: aload 34
      // 721: iload 35
      // 723: bipush 3
      // 724: imul
      // 725: bipush 2
      // 726: iadd
      // 727: dload 18
      // 729: dastore
      // 72a: iinc 35 1
      // 72d: aload 0
      // 72e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41779 ]
      // 731: lload 4
      // 733: invokedynamic î (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 738: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41780 ]
      // 73b: lload 4
      // 73d: invokedynamic î (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 742: dload 14
      // 744: dload 16
      // 746: dload 18
      // 748: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41781 ]
      // 74b: lload 4
      // 74d: invokedynamic ý (DDDJJ)Lnet/minecraft/class_2338; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 752: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41782 ]
      // 755: lload 4
      // 757: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_3610; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41783 ]
      // 75f: lload 4
      // 761: invokedynamic t (JJ)Lnet/minecraft/class_6862; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 766: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41784 ]
      // 769: lload 4
      // 76b: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 770: ifeq 780
      // 773: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2418 ]
      // 776: goto 77d
      // 779: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 77c: athrow
      // 77d: goto 783
      // 780: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2419 ]
      // 783: dstore 52
      // 785: dload 26
      // 787: dload 52
      // 789: dmul
      // 78a: dstore 26
      // 78c: dload 28
      // 78e: dload 52
      // 790: dmul
      // 791: dstore 28
      // 793: dload 30
      // 795: dload 52
      // 797: dmul
      // 798: dstore 30
      // 79a: dload 28
      // 79c: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2420 ]
      // 79f: dsub
      // 7a0: dstore 28
      // 7a2: iinc 44 1
      // 7a5: goto 57c
      // 7a8: bipush 0
      // 7a9: lload 4
      // 7ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41785 ]
      // 7ae: lcmp
      // 7af: ifgt 7bb
      // 7b2: istore 44
      // 7b4: aload 10
      // 7b6: ifnonnull d09
      // 7b9: iload 23
      // 7bb: ifeq ca5
      // 7be: goto 7c5
      // 7c1: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7c4: athrow
      // 7c5: iload 35
      // 7c7: bipush 2
      // 7c8: if_icmplt ca5
      // 7cb: goto 7d2
      // 7ce: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7d1: athrow
      // 7d2: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2421 ]
      // 7d5: dstore 45
      // 7d7: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2422 ]
      // 7da: dstore 47
      // 7dc: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2423 ]
      // 7df: dstore 49
      // 7e1: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2424 ]
      // 7e4: dstore 51
      // 7e6: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2425 ]
      // 7e9: dstore 53
      // 7eb: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2426 ]
      // 7ee: dstore 55
      // 7f0: bipush 0
      // 7f1: istore 57
      // 7f3: iload 57
      // 7f5: iload 35
      // 7f7: if_icmpge 886
      // 7fa: aload 34
      // 7fc: iload 57
      // 7fe: bipush 3
      // 7ff: imul
      // 800: daload
      // 801: dstore 58
      // 803: aload 10
      // 805: aload 34
      // 807: iload 57
      // 809: bipush 3
      // 80a: imul
      // 80b: bipush 1
      // 80c: iadd
      // 80d: daload
      // 80e: dstore 60
      // 810: ifnonnull d09
      // 813: aload 34
      // 815: iload 57
      // 817: bipush 3
      // 818: imul
      // 819: bipush 2
      // 81a: iadd
      // 81b: daload
      // 81c: dstore 62
      // 81e: aload 10
      // 820: dload 45
      // 822: dload 58
      // 824: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41786 ]
      // 827: lload 4
      // 829: invokedynamic ý (DDJJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82e: dstore 45
      // 830: dload 47
      // 832: dload 60
      // 834: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41787 ]
      // 837: lload 4
      // 839: invokedynamic ý (DDJJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83e: dstore 47
      // 840: dload 49
      // 842: dload 62
      // 844: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41788 ]
      // 847: lload 4
      // 849: invokedynamic ý (DDJJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84e: dstore 49
      // 850: dload 51
      // 852: dload 58
      // 854: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41789 ]
      // 857: lload 4
      // 859: invokedynamic ý (DDJJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85e: dstore 51
      // 860: dload 53
      // 862: dload 60
      // 864: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41790 ]
      // 867: lload 4
      // 869: invokedynamic ý (DDJJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86e: dstore 53
      // 870: dload 55
      // 872: dload 62
      // 874: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41791 ]
      // 877: lload 4
      // 879: invokedynamic ý (DDJJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87e: dstore 55
      // 880: iinc 57 1
      // 883: ifnull 7f3
      // 886: aload 0
      // 887: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41792 ]
      // 88a: lload 4
      // 88c: invokedynamic î (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 891: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41793 ]
      // 894: lload 4
      // 896: invokedynamic î (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89b: aload 3
      // 89c: new net/minecraft/class_238
      // 89f: dup
      // 8a0: dload 45
      // 8a2: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2427 ]
      // 8a5: dsub
      // 8a6: dload 47
      // 8a8: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2428 ]
      // 8ab: dsub
      // 8ac: dload 49
      // 8ae: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2429 ]
      // 8b1: dsub
      // 8b2: dload 51
      // 8b4: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2430 ]
      // 8b7: dadd
      // 8b8: dload 53
      // 8ba: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2431 ]
      // 8bd: dadd
      // 8be: dload 55
      // 8c0: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2432 ]
      // 8c3: dadd
      // 8c4: invokespecial net/minecraft/class_238.<init> (DDDDDD)V
      // 8c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41794 ]
      // 8ca: lload 4
      // 8cc: invokedynamic t (JJ)Ljava/util/function/Predicate; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41795 ]
      // 8d4: lload 4
      // 8d6: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8db: astore 57
      // 8dd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41796 ]
      // 8e0: lload 4
      // 8e2: lcmp
      // 8e3: ifle d09
      // 8e6: aload 10
      // 8e8: ifnonnull d09
      // 8eb: aload 57
      // 8ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41797 ]
      // 8f0: lload 4
      // 8f2: invokedynamic Û (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f7: ifne ca5
      // 8fa: goto 901
      // 8fd: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 900: athrow
      // 901: bipush 0
      // 902: istore 58
      // 904: iload 58
      // 906: iload 35
      // 908: bipush 1
      // 909: isub
      // 90a: if_icmpge ca5
      // 90d: aload 34
      // 90f: iload 58
      // 911: bipush 3
      // 912: imul
      // 913: daload
      // 914: dstore 59
      // 916: aload 10
      // 918: aload 34
      // 91a: iload 58
      // 91c: bipush 3
      // 91d: imul
      // 91e: bipush 1
      // 91f: iadd
      // 920: daload
      // 921: dstore 61
      // 923: ifnonnull d09
      // 926: aload 34
      // 928: iload 58
      // 92a: bipush 3
      // 92b: imul
      // 92c: bipush 2
      // 92d: iadd
      // 92e: daload
      // 92f: dstore 63
      // 931: aload 34
      // 933: iload 58
      // 935: bipush 3
      // 936: imul
      // 937: bipush 3
      // 938: iadd
      // 939: daload
      // 93a: dload 59
      // 93c: dsub
      // 93d: dstore 65
      // 93f: aload 34
      // 941: iload 58
      // 943: bipush 3
      // 944: imul
      // 945: bipush 4
      // 946: iadd
      // 947: daload
      // 948: dload 61
      // 94a: dsub
      // 94b: dstore 67
      // 94d: aload 34
      // 94f: iload 58
      // 951: bipush 3
      // 952: imul
      // 953: bipush 5
      // 954: iadd
      // 955: daload
      // 956: dload 63
      // 958: dsub
      // 959: dstore 69
      // 95b: dload 59
      // 95d: dload 59
      // 95f: dload 65
      // 961: dadd
      // 962: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41798 ]
      // 965: lload 4
      // 967: invokedynamic ý (DDJJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96c: dstore 71
      // 96e: dload 59
      // 970: dload 59
      // 972: dload 65
      // 974: dadd
      // 975: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41799 ]
      // 978: lload 4
      // 97a: invokedynamic ý (DDJJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97f: dstore 73
      // 981: dload 61
      // 983: dload 61
      // 985: dload 67
      // 987: dadd
      // 988: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41800 ]
      // 98b: lload 4
      // 98d: invokedynamic ý (DDJJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 992: dstore 75
      // 994: dload 61
      // 996: dload 61
      // 998: dload 67
      // 99a: dadd
      // 99b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41801 ]
      // 99e: lload 4
      // 9a0: invokedynamic ý (DDJJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a5: dstore 77
      // 9a7: dload 63
      // 9a9: dload 63
      // 9ab: dload 69
      // 9ad: dadd
      // 9ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41802 ]
      // 9b1: lload 4
      // 9b3: invokedynamic ý (DDJJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b8: dstore 79
      // 9ba: dload 63
      // 9bc: dload 63
      // 9be: dload 69
      // 9c0: dadd
      // 9c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41803 ]
      // 9c4: lload 4
      // 9c6: invokedynamic ý (DDJJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9cb: dstore 81
      // 9cd: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2433 ]
      // 9d0: dstore 83
      // 9d2: bipush 0
      // 9d3: istore 85
      // 9d5: iload 85
      // 9d7: aload 57
      // 9d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41804 ]
      // 9dc: lload 4
      // 9de: invokedynamic Û (Ljava/lang/Object;JJ)I bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e3: if_icmpge c24
      // 9e6: aload 57
      // 9e8: iload 85
      // 9ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41805 ]
      // 9ed: lload 4
      // 9ef: invokedynamic Û (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9f4: checkcast net/minecraft/class_1297
      // 9f7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41806 ]
      // 9fa: lload 4
      // 9fc: invokedynamic Û (Ljava/lang/Object;JJ)Lnet/minecraft/class_238; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a01: astore 86
      // a03: aload 10
      // a05: aload 86
      // a07: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41807 ]
      // a0a: lload 4
      // a0c: invokedynamic î (Ljava/lang/Object;JJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a11: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2434 ]
      // a14: dsub
      // a15: dstore 87
      // a17: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41808 ]
      // a1a: lload 4
      // a1c: lcmp
      // a1d: ifle ca2
      // a20: aload 86
      // a22: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41809 ]
      // a25: lload 4
      // a27: invokedynamic î (Ljava/lang/Object;JJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a2c: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2435 ]
      // a2f: dsub
      // a30: dstore 89
      // a32: aload 86
      // a34: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41810 ]
      // a37: lload 4
      // a39: invokedynamic î (Ljava/lang/Object;JJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a3e: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2436 ]
      // a41: dsub
      // a42: dstore 91
      // a44: aload 86
      // a46: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41811 ]
      // a49: lload 4
      // a4b: invokedynamic î (Ljava/lang/Object;JJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a50: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2437 ]
      // a53: dadd
      // a54: dstore 93
      // a56: ifnonnull ca0
      // a59: aload 86
      // a5b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41812 ]
      // a5e: lload 4
      // a60: invokedynamic î (Ljava/lang/Object;JJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a65: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2438 ]
      // a68: dadd
      // a69: dstore 95
      // a6b: aload 10
      // a6d: aload 86
      // a6f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41813 ]
      // a72: lload 4
      // a74: invokedynamic î (Ljava/lang/Object;JJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a79: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2439 ]
      // a7c: dadd
      // a7d: dstore 97
      // a7f: ifnonnull c1f
      // a82: dload 93
      // a84: dload 71
      // a86: dcmpg
      // a87: iflt c1c
      // a8a: goto a91
      // a8d: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // a90: athrow
      // a91: dload 87
      // a93: lload 4
      // a95: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41814 ]
      // a98: lcmp
      // a99: ifge abe
      // a9c: aload 10
      // a9e: ifnonnull abe
      // aa1: goto aa8
      // aa4: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // aa7: athrow
      // aa8: dload 73
      // aaa: dcmpl
      // aab: ifgt c1c
      // aae: goto ab5
      // ab1: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // ab4: athrow
      // ab5: dload 95
      // ab7: goto abe
      // aba: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // abd: athrow
      // abe: aload 10
      // ac0: ifnonnull ad9
      // ac3: dload 75
      // ac5: dcmpg
      // ac6: iflt c1c
      // ac9: goto ad0
      // acc: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // acf: athrow
      // ad0: dload 89
      // ad2: goto ad9
      // ad5: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // ad8: athrow
      // ad9: dload 77
      // adb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41815 ]
      // ade: lload 4
      // ae0: lcmp
      // ae1: ifle aff
      // ae4: aload 10
      // ae6: ifnonnull aff
      // ae9: dcmpl
      // aea: ifgt c1c
      // aed: goto af4
      // af0: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // af3: athrow
      // af4: dload 97
      // af6: dload 79
      // af8: goto aff
      // afb: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // afe: athrow
      // aff: aload 10
      // b01: ifnonnull b26
      // b04: dcmpg
      // b05: iflt c1c
      // b08: goto b0f
      // b0b: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // b0e: athrow
      // b0f: dload 91
      // b11: aload 10
      // b13: ifnonnull bd6
      // b16: goto b1d
      // b19: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // b1c: athrow
      // b1d: dload 81
      // b1f: goto b26
      // b22: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // b25: athrow
      // b26: dcmpl
      // b27: ifle b31
      // b2a: goto c1c
      // b2d: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // b30: athrow
      // b31: dload 87
      // b33: dload 89
      // b35: dload 91
      // b37: dload 93
      // b39: dload 95
      // b3b: dload 97
      // b3d: dload 59
      // b3f: dload 61
      // b41: dload 63
      // b43: dload 65
      // b45: dload 67
      // b47: lload 8
      // b49: dload 69
      // b4b: bipush 13
      // b4d: anewarray 204
      // b50: dup_x2
      // b51: dup_x2
      // b52: pop
      // b53: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // b56: bipush 12
      // b58: swap
      // b59: aastore
      // b5a: dup_x2
      // b5b: dup_x2
      // b5c: pop
      // b5d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // b60: bipush 11
      // b62: swap
      // b63: aastore
      // b64: dup_x2
      // b65: dup_x2
      // b66: pop
      // b67: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // b6a: bipush 10
      // b6c: swap
      // b6d: aastore
      // b6e: dup_x2
      // b6f: dup_x2
      // b70: pop
      // b71: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // b74: bipush 9
      // b76: swap
      // b77: aastore
      // b78: dup_x2
      // b79: dup_x2
      // b7a: pop
      // b7b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // b7e: bipush 8
      // b80: swap
      // b81: aastore
      // b82: dup_x2
      // b83: dup_x2
      // b84: pop
      // b85: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // b88: bipush 7
      // b8a: swap
      // b8b: aastore
      // b8c: dup_x2
      // b8d: dup_x2
      // b8e: pop
      // b8f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // b92: bipush 6
      // b94: swap
      // b95: aastore
      // b96: dup_x2
      // b97: dup_x2
      // b98: pop
      // b99: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // b9c: bipush 5
      // b9d: swap
      // b9e: aastore
      // b9f: dup_x2
      // ba0: dup_x2
      // ba1: pop
      // ba2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // ba5: bipush 4
      // ba6: swap
      // ba7: aastore
      // ba8: dup_x2
      // ba9: dup_x2
      // baa: pop
      // bab: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // bae: bipush 3
      // baf: swap
      // bb0: aastore
      // bb1: dup_x2
      // bb2: dup_x2
      // bb3: pop
      // bb4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // bb7: bipush 2
      // bb8: swap
      // bb9: aastore
      // bba: dup_x2
      // bbb: dup_x2
      // bbc: pop
      // bbd: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // bc0: bipush 1
      // bc1: swap
      // bc2: aastore
      // bc3: dup_x2
      // bc4: dup_x2
      // bc5: pop
      // bc6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // bc9: bipush 0
      // bca: swap
      // bcb: aastore
      // bcc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41816 ]
      // bcf: lload 4
      // bd1: invokedynamic ý (Ljava/lang/Object;JJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bd6: dstore 99
      // bd8: aload 10
      // bda: lload 4
      // bdc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41817 ]
      // bdf: lcmp
      // be0: ifge c21
      // be3: ifnonnull c1f
      // be6: dload 99
      // be8: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2440 ]
      // beb: dcmpl
      // bec: iflt c1c
      // bef: goto bf6
      // bf2: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // bf5: athrow
      // bf6: dload 99
      // bf8: aload 10
      // bfa: ifnonnull c1a
      // bfd: goto c04
      // c00: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // c03: athrow
      // c04: dload 83
      // c06: dcmpg
      // c07: ifge c1c
      // c0a: goto c11
      // c0d: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // c10: athrow
      // c11: dload 99
      // c13: goto c1a
      // c16: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // c19: athrow
      // c1a: dstore 83
      // c1c: iinc 85 1
      // c1f: aload 10
      // c21: ifnull 9d5
      // c24: lload 4
      // c26: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41818 ]
      // c29: lcmp
      // c2a: ifgt ca0
      // c2d: dload 83
      // c2f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41819 ]
      // c32: lload 4
      // c34: lcmp
      // c35: ifle c6d
      // c38: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2441 ]
      // c3b: aload 10
      // c3d: ifnonnull c6c
      // c40: dcmpl
      // c41: ifeq c9d
      // c44: goto c4b
      // c47: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // c4a: athrow
      // c4b: iload 58
      // c4d: bipush 1
      // c4e: iadd
      // c4f: istore 35
      // c51: dload 59
      // c53: dload 83
      // c55: dload 65
      // c57: dmul
      // c58: dadd
      // c59: dstore 38
      // c5b: dload 61
      // c5d: dload 83
      // c5f: dload 67
      // c61: dmul
      // c62: dadd
      // c63: dstore 40
      // c65: dload 63
      // c67: dload 83
      // c69: dload 69
      // c6b: dmul
      // c6c: dadd
      // c6d: dstore 42
      // c6f: aload 34
      // c71: iload 35
      // c73: bipush 3
      // c74: imul
      // c75: dload 38
      // c77: dastore
      // c78: aload 34
      // c7a: iload 35
      // c7c: bipush 3
      // c7d: imul
      // c7e: bipush 1
      // c7f: iadd
      // c80: dload 40
      // c82: dastore
      // c83: aload 34
      // c85: iload 35
      // c87: bipush 3
      // c88: imul
      // c89: bipush 2
      // c8a: iadd
      // c8b: dload 42
      // c8d: dastore
      // c8e: iinc 35 1
      // c91: bipush 1
      // c92: istore 36
      // c94: aconst_null
      // c95: astore 37
      // c97: bipush 1
      // c98: istore 44
      // c9a: goto ca5
      // c9d: iinc 58 1
      // ca0: aload 10
      // ca2: ifnull 904
      // ca5: lload 4
      // ca7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41820 ]
      // caa: lcmp
      // cab: ifge d09
      // cae: aload 2
      // caf: iload 35
      // cb1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41821 ]
      // cb4: lload 4
      // cb6: invokedynamic k (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cbb: aload 2
      // cbc: iload 36
      // cbe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41822 ]
      // cc1: lload 4
      // cc3: invokedynamic k (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cc8: aload 2
      // cc9: iload 44
      // ccb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41823 ]
      // cce: lload 4
      // cd0: invokedynamic k (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cd5: aload 2
      // cd6: dload 38
      // cd8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41824 ]
      // cdb: lload 4
      // cdd: invokedynamic k (Ljava/lang/Object;DJJ)V bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ce2: aload 2
      // ce3: dload 40
      // ce5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41825 ]
      // ce8: lload 4
      // cea: invokedynamic k (Ljava/lang/Object;DJJ)V bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cef: aload 2
      // cf0: dload 42
      // cf2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41826 ]
      // cf5: lload 4
      // cf7: invokedynamic k (Ljava/lang/Object;DJJ)V bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cfc: aload 2
      // cfd: aload 37
      // cff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41827 ]
      // d02: lload 4
      // d04: invokedynamic k (Ljava/lang/Object;Lnet/minecraft/class_2338;JJ)V bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d09: return
   }

   private static double _/* $VF was: 5*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.code.cfg.ExceptionRangeCFG.isCircular()" because "range" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.graphToStatement(DomHelper.java:84)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:203)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 12
      // 004: aaload
      // 005: checkcast java/lang/Double
      // 008: invokevirtual java/lang/Double.doubleValue ()D
      // 00b: dstore 25
      // 00d: dup
      // 00e: bipush 7
      // 010: aaload
      // 011: checkcast java/lang/Double
      // 014: invokevirtual java/lang/Double.doubleValue ()D
      // 017: dstore 15
      // 019: dup
      // 01a: bipush 0
      // 01b: aaload
      // 01c: checkcast java/lang/Double
      // 01f: invokevirtual java/lang/Double.doubleValue ()D
      // 022: dstore 1
      // 023: dup
      // 024: bipush 1
      // 025: aaload
      // 026: checkcast java/lang/Double
      // 029: invokevirtual java/lang/Double.doubleValue ()D
      // 02c: dstore 3
      // 02d: dup
      // 02e: bipush 9
      // 030: aaload
      // 031: checkcast java/lang/Double
      // 034: invokevirtual java/lang/Double.doubleValue ()D
      // 037: dstore 19
      // 039: dup
      // 03a: bipush 11
      // 03c: aaload
      // 03d: checkcast java/lang/Long
      // 040: invokevirtual java/lang/Long.longValue ()J
      // 043: lstore 23
      // 045: dup
      // 046: bipush 5
      // 047: aaload
      // 048: checkcast java/lang/Double
      // 04b: invokevirtual java/lang/Double.doubleValue ()D
      // 04e: dstore 11
      // 050: dup
      // 051: bipush 10
      // 053: aaload
      // 054: checkcast java/lang/Double
      // 057: invokevirtual java/lang/Double.doubleValue ()D
      // 05a: dstore 21
      // 05c: dup
      // 05d: bipush 6
      // 05f: aaload
      // 060: checkcast java/lang/Double
      // 063: invokevirtual java/lang/Double.doubleValue ()D
      // 066: dstore 13
      // 068: dup
      // 069: bipush 3
      // 06a: aaload
      // 06b: checkcast java/lang/Double
      // 06e: invokevirtual java/lang/Double.doubleValue ()D
      // 071: dstore 7
      // 073: dup
      // 074: bipush 2
      // 075: aaload
      // 076: checkcast java/lang/Double
      // 079: invokevirtual java/lang/Double.doubleValue ()D
      // 07c: dstore 5
      // 07e: dup
      // 07f: bipush 8
      // 081: aaload
      // 082: checkcast java/lang/Double
      // 085: invokevirtual java/lang/Double.doubleValue ()D
      // 088: dstore 17
      // 08a: dup
      // 08b: bipush 4
      // 08c: aaload
      // 08d: checkcast java/lang/Double
      // 090: invokevirtual java/lang/Double.doubleValue ()D
      // 093: dstore 9
      // 095: pop
      // 096: getstatic dev/krypton/6q.b J
      // 099: lload 23
      // 09b: lxor
      // 09c: lstore 23
      // 09e: lload 23
      // 0a0: dup2
      // 0a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41828 ]
      // 0a4: lxor
      // 0a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41829 ]
      // 0a8: land
      // 0a9: lstore 27
      // 0ab: pop2
      // 0ac: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2442 ]
      // 0af: dstore 30
      // 0b1: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 0b4: bipush 0
      // 0b5: istore 32
      // 0b7: astore 29
      // 0b9: dload 19
      // 0bb: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2443 ]
      // 0be: aload 29
      // 0c0: ifnonnull 193
      // 0c3: dcmpl
      // 0c4: ifle 17b
      // 0c7: goto 0ce
      // 0ca: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0cd: athrow
      // 0ce: dload 1
      // 0cf: dload 13
      // 0d1: dsub
      // 0d2: dload 19
      // 0d4: ddiv
      // 0d5: dstore 33
      // 0d7: aload 29
      // 0d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41830 ]
      // 0dc: lload 23
      // 0de: lcmp
      // 0df: iflt 15b
      // 0e2: ifnonnull 173
      // 0e5: dload 33
      // 0e7: dload 30
      // 0e9: dload 15
      // 0eb: dload 33
      // 0ed: dload 21
      // 0ef: dmul
      // 0f0: dadd
      // 0f1: dload 17
      // 0f3: dload 33
      // 0f5: dload 25
      // 0f7: dmul
      // 0f8: dadd
      // 0f9: dload 3
      // 0fa: dload 9
      // 0fc: dload 5
      // 0fe: lload 27
      // 100: dload 11
      // 102: bipush 9
      // 104: anewarray 204
      // 107: dup_x2
      // 108: dup_x2
      // 109: pop
      // 10a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 10d: bipush 8
      // 10f: swap
      // 110: aastore
      // 111: dup_x2
      // 112: dup_x2
      // 113: pop
      // 114: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 117: bipush 7
      // 119: swap
      // 11a: aastore
      // 11b: dup_x2
      // 11c: dup_x2
      // 11d: pop
      // 11e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 121: bipush 6
      // 123: swap
      // 124: aastore
      // 125: dup_x2
      // 126: dup_x2
      // 127: pop
      // 128: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 12b: bipush 5
      // 12c: swap
      // 12d: aastore
      // 12e: dup_x2
      // 12f: dup_x2
      // 130: pop
      // 131: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 134: bipush 4
      // 135: swap
      // 136: aastore
      // 137: dup_x2
      // 138: dup_x2
      // 139: pop
      // 13a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 13d: bipush 3
      // 13e: swap
      // 13f: aastore
      // 140: dup_x2
      // 141: dup_x2
      // 142: pop
      // 143: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 146: bipush 2
      // 147: swap
      // 148: aastore
      // 149: dup_x2
      // 14a: dup_x2
      // 14b: pop
      // 14c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 14f: bipush 1
      // 150: swap
      // 151: aastore
      // 152: dup_x2
      // 153: dup_x2
      // 154: pop
      // 155: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 158: bipush 0
      // 159: swap
      // 15a: aastore
      // 15b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41831 ]
      // 15e: lload 23
      // 160: invokedynamic ý (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: ifeq 176
      // 168: goto 16f
      // 16b: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 16e: athrow
      // 16f: dload 33
      // 171: dstore 30
      // 173: bipush 1
      // 174: istore 32
      // 176: aload 29
      // 178: ifnull 240
      // 17b: dload 19
      // 17d: aload 29
      // 17f: ifnonnull 242
      // 182: goto 189
      // 185: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 188: athrow
      // 189: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2444 ]
      // 18c: goto 193
      // 18f: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 192: athrow
      // 193: dcmpg
      // 194: ifge 240
      // 197: dload 7
      // 199: dload 13
      // 19b: lload 23
      // 19d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41832 ]
      // 1a0: lcmp
      // 1a1: ifge 245
      // 1a4: dsub
      // 1a5: dload 19
      // 1a7: ddiv
      // 1a8: dstore 33
      // 1aa: dload 33
      // 1ac: dload 30
      // 1ae: aload 29
      // 1b0: ifnonnull 245
      // 1b3: dload 15
      // 1b5: dload 33
      // 1b7: dload 21
      // 1b9: dmul
      // 1ba: dadd
      // 1bb: dload 17
      // 1bd: dload 33
      // 1bf: dload 25
      // 1c1: dmul
      // 1c2: dadd
      // 1c3: dload 3
      // 1c4: dload 9
      // 1c6: dload 5
      // 1c8: lload 27
      // 1ca: dload 11
      // 1cc: bipush 9
      // 1ce: anewarray 204
      // 1d1: dup_x2
      // 1d2: dup_x2
      // 1d3: pop
      // 1d4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1d7: bipush 8
      // 1d9: swap
      // 1da: aastore
      // 1db: dup_x2
      // 1dc: dup_x2
      // 1dd: pop
      // 1de: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1e1: bipush 7
      // 1e3: swap
      // 1e4: aastore
      // 1e5: dup_x2
      // 1e6: dup_x2
      // 1e7: pop
      // 1e8: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1eb: bipush 6
      // 1ed: swap
      // 1ee: aastore
      // 1ef: dup_x2
      // 1f0: dup_x2
      // 1f1: pop
      // 1f2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1f5: bipush 5
      // 1f6: swap
      // 1f7: aastore
      // 1f8: dup_x2
      // 1f9: dup_x2
      // 1fa: pop
      // 1fb: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1fe: bipush 4
      // 1ff: swap
      // 200: aastore
      // 201: dup_x2
      // 202: dup_x2
      // 203: pop
      // 204: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 207: bipush 3
      // 208: swap
      // 209: aastore
      // 20a: dup_x2
      // 20b: dup_x2
      // 20c: pop
      // 20d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 210: bipush 2
      // 211: swap
      // 212: aastore
      // 213: dup_x2
      // 214: dup_x2
      // 215: pop
      // 216: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 219: bipush 1
      // 21a: swap
      // 21b: aastore
      // 21c: dup_x2
      // 21d: dup_x2
      // 21e: pop
      // 21f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 222: bipush 0
      // 223: swap
      // 224: aastore
      // 225: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41833 ]
      // 228: lload 23
      // 22a: invokedynamic ý (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22f: ifeq 240
      // 232: goto 239
      // 235: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 238: athrow
      // 239: dload 33
      // 23b: dstore 30
      // 23d: bipush 1
      // 23e: istore 32
      // 240: dload 21
      // 242: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2445 ]
      // 245: aload 29
      // 247: ifnonnull 32a
      // 24a: dcmpl
      // 24b: ifle 309
      // 24e: goto 255
      // 251: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 254: athrow
      // 255: dload 3
      // 256: dload 15
      // 258: dsub
      // 259: dload 21
      // 25b: ddiv
      // 25c: dstore 33
      // 25e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41834 ]
      // 261: lload 23
      // 263: lcmp
      // 264: ifle 301
      // 267: dload 33
      // 269: aload 29
      // 26b: ifnonnull 2ff
      // 26e: dload 30
      // 270: dload 17
      // 272: dload 33
      // 274: dload 25
      // 276: dmul
      // 277: dadd
      // 278: dload 13
      // 27a: dload 33
      // 27c: dload 19
      // 27e: dmul
      // 27f: dadd
      // 280: dload 5
      // 282: dload 11
      // 284: dload 1
      // 285: lload 27
      // 287: dload 7
      // 289: bipush 9
      // 28b: anewarray 204
      // 28e: dup_x2
      // 28f: dup_x2
      // 290: pop
      // 291: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 294: bipush 8
      // 296: swap
      // 297: aastore
      // 298: dup_x2
      // 299: dup_x2
      // 29a: pop
      // 29b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 29e: bipush 7
      // 2a0: swap
      // 2a1: aastore
      // 2a2: dup_x2
      // 2a3: dup_x2
      // 2a4: pop
      // 2a5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2a8: bipush 6
      // 2aa: swap
      // 2ab: aastore
      // 2ac: dup_x2
      // 2ad: dup_x2
      // 2ae: pop
      // 2af: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2b2: bipush 5
      // 2b3: swap
      // 2b4: aastore
      // 2b5: dup_x2
      // 2b6: dup_x2
      // 2b7: pop
      // 2b8: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2bb: bipush 4
      // 2bc: swap
      // 2bd: aastore
      // 2be: dup_x2
      // 2bf: dup_x2
      // 2c0: pop
      // 2c1: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2c4: bipush 3
      // 2c5: swap
      // 2c6: aastore
      // 2c7: dup_x2
      // 2c8: dup_x2
      // 2c9: pop
      // 2ca: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2cd: bipush 2
      // 2ce: swap
      // 2cf: aastore
      // 2d0: dup_x2
      // 2d1: dup_x2
      // 2d2: pop
      // 2d3: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2d6: bipush 1
      // 2d7: swap
      // 2d8: aastore
      // 2d9: dup_x2
      // 2da: dup_x2
      // 2db: pop
      // 2dc: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2df: bipush 0
      // 2e0: swap
      // 2e1: aastore
      // 2e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41835 ]
      // 2e5: lload 23
      // 2e7: invokedynamic ý (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ec: ifeq 304
      // 2ef: goto 2f6
      // 2f2: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2f5: athrow
      // 2f6: dload 33
      // 2f8: goto 2ff
      // 2fb: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2fe: athrow
      // 2ff: dstore 30
      // 301: bipush 1
      // 302: istore 32
      // 304: aload 29
      // 306: ifnull 3d7
      // 309: dload 21
      // 30b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41836 ]
      // 30e: lload 23
      // 310: lcmp
      // 311: ifle 3d9
      // 314: aload 29
      // 316: ifnonnull 3d9
      // 319: goto 320
      // 31c: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 31f: athrow
      // 320: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2446 ]
      // 323: goto 32a
      // 326: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 329: athrow
      // 32a: dcmpg
      // 32b: ifge 3d7
      // 32e: dload 9
      // 330: dload 15
      // 332: aload 29
      // 334: ifnonnull 3e8
      // 337: goto 33e
      // 33a: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 33d: athrow
      // 33e: dsub
      // 33f: dload 21
      // 341: ddiv
      // 342: dstore 33
      // 344: lload 23
      // 346: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41837 ]
      // 349: lcmp
      // 34a: ifgt 3d4
      // 34d: dload 33
      // 34f: dload 30
      // 351: dload 17
      // 353: dload 33
      // 355: dload 25
      // 357: dmul
      // 358: dadd
      // 359: dload 13
      // 35b: dload 33
      // 35d: dload 19
      // 35f: dmul
      // 360: dadd
      // 361: dload 5
      // 363: dload 11
      // 365: dload 1
      // 366: lload 27
      // 368: dload 7
      // 36a: bipush 9
      // 36c: anewarray 204
      // 36f: dup_x2
      // 370: dup_x2
      // 371: pop
      // 372: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 375: bipush 8
      // 377: swap
      // 378: aastore
      // 379: dup_x2
      // 37a: dup_x2
      // 37b: pop
      // 37c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 37f: bipush 7
      // 381: swap
      // 382: aastore
      // 383: dup_x2
      // 384: dup_x2
      // 385: pop
      // 386: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 389: bipush 6
      // 38b: swap
      // 38c: aastore
      // 38d: dup_x2
      // 38e: dup_x2
      // 38f: pop
      // 390: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 393: bipush 5
      // 394: swap
      // 395: aastore
      // 396: dup_x2
      // 397: dup_x2
      // 398: pop
      // 399: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 39c: bipush 4
      // 39d: swap
      // 39e: aastore
      // 39f: dup_x2
      // 3a0: dup_x2
      // 3a1: pop
      // 3a2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3a5: bipush 3
      // 3a6: swap
      // 3a7: aastore
      // 3a8: dup_x2
      // 3a9: dup_x2
      // 3aa: pop
      // 3ab: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3ae: bipush 2
      // 3af: swap
      // 3b0: aastore
      // 3b1: dup_x2
      // 3b2: dup_x2
      // 3b3: pop
      // 3b4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3b7: bipush 1
      // 3b8: swap
      // 3b9: aastore
      // 3ba: dup_x2
      // 3bb: dup_x2
      // 3bc: pop
      // 3bd: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3c0: bipush 0
      // 3c1: swap
      // 3c2: aastore
      // 3c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41838 ]
      // 3c6: lload 23
      // 3c8: invokedynamic ý (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3cd: ifeq 3d7
      // 3d0: dload 33
      // 3d2: dstore 30
      // 3d4: bipush 1
      // 3d5: istore 32
      // 3d7: dload 25
      // 3d9: aload 29
      // 3db: ifnonnull 4a9
      // 3de: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2447 ]
      // 3e1: goto 3e8
      // 3e4: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3e7: athrow
      // 3e8: dcmpl
      // 3e9: ifle 4a0
      // 3ec: dload 5
      // 3ee: dload 17
      // 3f0: dsub
      // 3f1: dload 25
      // 3f3: ddiv
      // 3f4: dstore 33
      // 3f6: lload 23
      // 3f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41839 ]
      // 3fb: lcmp
      // 3fc: ifge 498
      // 3ff: dload 33
      // 401: aload 29
      // 403: ifnonnull 496
      // 406: dload 30
      // 408: dload 13
      // 40a: dload 33
      // 40c: dload 19
      // 40e: dmul
      // 40f: dadd
      // 410: dload 15
      // 412: dload 33
      // 414: dload 21
      // 416: dmul
      // 417: dadd
      // 418: dload 1
      // 419: dload 7
      // 41b: dload 3
      // 41c: lload 27
      // 41e: dload 9
      // 420: bipush 9
      // 422: anewarray 204
      // 425: dup_x2
      // 426: dup_x2
      // 427: pop
      // 428: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 42b: bipush 8
      // 42d: swap
      // 42e: aastore
      // 42f: dup_x2
      // 430: dup_x2
      // 431: pop
      // 432: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 435: bipush 7
      // 437: swap
      // 438: aastore
      // 439: dup_x2
      // 43a: dup_x2
      // 43b: pop
      // 43c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 43f: bipush 6
      // 441: swap
      // 442: aastore
      // 443: dup_x2
      // 444: dup_x2
      // 445: pop
      // 446: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 449: bipush 5
      // 44a: swap
      // 44b: aastore
      // 44c: dup_x2
      // 44d: dup_x2
      // 44e: pop
      // 44f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 452: bipush 4
      // 453: swap
      // 454: aastore
      // 455: dup_x2
      // 456: dup_x2
      // 457: pop
      // 458: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 45b: bipush 3
      // 45c: swap
      // 45d: aastore
      // 45e: dup_x2
      // 45f: dup_x2
      // 460: pop
      // 461: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 464: bipush 2
      // 465: swap
      // 466: aastore
      // 467: dup_x2
      // 468: dup_x2
      // 469: pop
      // 46a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 46d: bipush 1
      // 46e: swap
      // 46f: aastore
      // 470: dup_x2
      // 471: dup_x2
      // 472: pop
      // 473: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 476: bipush 0
      // 477: swap
      // 478: aastore
      // 479: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41840 ]
      // 47c: lload 23
      // 47e: invokedynamic ý (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 483: ifeq 49b
      // 486: goto 48d
      // 489: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 48c: athrow
      // 48d: dload 33
      // 48f: goto 496
      // 492: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 495: athrow
      // 496: dstore 30
      // 498: bipush 1
      // 499: istore 32
      // 49b: aload 29
      // 49d: ifnull 564
      // 4a0: dload 25
      // 4a2: goto 4a9
      // 4a5: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4a8: athrow
      // 4a9: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2448 ]
      // 4ac: dcmpg
      // 4ad: aload 29
      // 4af: ifnonnull 566
      // 4b2: ifge 564
      // 4b5: goto 4bc
      // 4b8: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4bb: athrow
      // 4bc: dload 11
      // 4be: dload 17
      // 4c0: dsub
      // 4c1: dload 25
      // 4c3: ddiv
      // 4c4: dstore 33
      // 4c6: dload 33
      // 4c8: dload 30
      // 4ca: dload 13
      // 4cc: dload 33
      // 4ce: dload 19
      // 4d0: dmul
      // 4d1: dadd
      // 4d2: dload 15
      // 4d4: dload 33
      // 4d6: dload 21
      // 4d8: dmul
      // 4d9: dadd
      // 4da: dload 1
      // 4db: dload 7
      // 4dd: dload 3
      // 4de: lload 27
      // 4e0: dload 9
      // 4e2: bipush 9
      // 4e4: anewarray 204
      // 4e7: dup_x2
      // 4e8: dup_x2
      // 4e9: pop
      // 4ea: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4ed: bipush 8
      // 4ef: swap
      // 4f0: aastore
      // 4f1: dup_x2
      // 4f2: dup_x2
      // 4f3: pop
      // 4f4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4f7: bipush 7
      // 4f9: swap
      // 4fa: aastore
      // 4fb: dup_x2
      // 4fc: dup_x2
      // 4fd: pop
      // 4fe: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 501: bipush 6
      // 503: swap
      // 504: aastore
      // 505: dup_x2
      // 506: dup_x2
      // 507: pop
      // 508: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 50b: bipush 5
      // 50c: swap
      // 50d: aastore
      // 50e: dup_x2
      // 50f: dup_x2
      // 510: pop
      // 511: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 514: bipush 4
      // 515: swap
      // 516: aastore
      // 517: dup_x2
      // 518: dup_x2
      // 519: pop
      // 51a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 51d: bipush 3
      // 51e: swap
      // 51f: aastore
      // 520: dup_x2
      // 521: dup_x2
      // 522: pop
      // 523: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 526: bipush 2
      // 527: swap
      // 528: aastore
      // 529: dup_x2
      // 52a: dup_x2
      // 52b: pop
      // 52c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 52f: bipush 1
      // 530: swap
      // 531: aastore
      // 532: dup_x2
      // 533: dup_x2
      // 534: pop
      // 535: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 538: bipush 0
      // 539: swap
      // 53a: aastore
      // 53b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41841 ]
      // 53e: lload 23
      // 540: invokedynamic ý (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 545: lload 23
      // 547: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41842 ]
      // 54a: lcmp
      // 54b: ifgt 566
      // 54e: aload 29
      // 550: ifnonnull 566
      // 553: ifeq 564
      // 556: goto 55d
      // 559: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 55c: athrow
      // 55d: dload 33
      // 55f: dstore 30
      // 561: bipush 1
      // 562: istore 32
      // 564: iload 32
      // 566: ifeq 572
      // 569: dload 30
      // 56b: goto 575
      // 56e: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 571: athrow
      // 572: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2449 ]
      // 575: dreturn
   }

   private static boolean _/* $VF was: 7*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.code.cfg.ExceptionRangeCFG.isCircular()" because "range" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.graphToStatement(DomHelper.java:84)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:203)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Double
      // 007: invokevirtual java/lang/Double.doubleValue ()D
      // 00a: dstore 1
      // 00b: dup
      // 00c: bipush 4
      // 00d: aaload
      // 00e: checkcast java/lang/Double
      // 011: invokevirtual java/lang/Double.doubleValue ()D
      // 014: dstore 9
      // 016: dup
      // 017: bipush 8
      // 019: aaload
      // 01a: checkcast java/lang/Double
      // 01d: invokevirtual java/lang/Double.doubleValue ()D
      // 020: dstore 17
      // 022: dup
      // 023: bipush 3
      // 024: aaload
      // 025: checkcast java/lang/Double
      // 028: invokevirtual java/lang/Double.doubleValue ()D
      // 02b: dstore 7
      // 02d: dup
      // 02e: bipush 5
      // 02f: aaload
      // 030: checkcast java/lang/Double
      // 033: invokevirtual java/lang/Double.doubleValue ()D
      // 036: dstore 11
      // 038: dup
      // 039: bipush 1
      // 03a: aaload
      // 03b: checkcast java/lang/Double
      // 03e: invokevirtual java/lang/Double.doubleValue ()D
      // 041: dstore 3
      // 042: dup
      // 043: bipush 2
      // 044: aaload
      // 045: checkcast java/lang/Double
      // 048: invokevirtual java/lang/Double.doubleValue ()D
      // 04b: dstore 5
      // 04d: dup
      // 04e: bipush 6
      // 050: aaload
      // 051: checkcast java/lang/Double
      // 054: invokevirtual java/lang/Double.doubleValue ()D
      // 057: dstore 13
      // 059: dup
      // 05a: bipush 7
      // 05c: aaload
      // 05d: checkcast java/lang/Long
      // 060: invokevirtual java/lang/Long.longValue ()J
      // 063: lstore 15
      // 065: pop
      // 066: getstatic dev/krypton/6q.b J
      // 069: lload 15
      // 06b: lxor
      // 06c: lstore 15
      // 06e: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 071: astore 19
      // 073: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2450 ]
      // 076: dload 1
      // 077: aload 19
      // 079: ifnonnull 090
      // 07c: dcmpg
      // 07d: ifge 132
      // 080: goto 087
      // 083: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 086: athrow
      // 087: dload 1
      // 088: dload 3
      // 089: goto 090
      // 08c: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 08f: athrow
      // 090: aload 19
      // 092: lload 15
      // 094: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41843 ]
      // 097: lcmp
      // 098: ifge 0ba
      // 09b: ifnonnull 0b8
      // 09e: dcmpg
      // 09f: ifge 132
      // 0a2: goto 0a9
      // 0a5: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a8: athrow
      // 0a9: dload 9
      // 0ab: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2451 ]
      // 0ae: dsub
      // 0af: dload 5
      // 0b1: goto 0b8
      // 0b4: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b7: athrow
      // 0b8: aload 19
      // 0ba: ifnonnull 0ec
      // 0bd: dcmpg
      // 0be: ifge 132
      // 0c1: goto 0c8
      // 0c4: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c7: athrow
      // 0c8: dload 5
      // 0ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41844 ]
      // 0cd: lload 15
      // 0cf: lcmp
      // 0d0: ifle 0fd
      // 0d3: aload 19
      // 0d5: ifnonnull 0fd
      // 0d8: goto 0df
      // 0db: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0de: athrow
      // 0df: dload 11
      // 0e1: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2452 ]
      // 0e4: dadd
      // 0e5: goto 0ec
      // 0e8: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0eb: athrow
      // 0ec: dcmpg
      // 0ed: ifge 132
      // 0f0: dload 13
      // 0f2: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2453 ]
      // 0f5: dsub
      // 0f6: goto 0fd
      // 0f9: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0fc: athrow
      // 0fd: aload 19
      // 0ff: ifnonnull 118
      // 102: dload 7
      // 104: dcmpg
      // 105: ifge 132
      // 108: goto 10f
      // 10b: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 10e: athrow
      // 10f: dload 7
      // 111: goto 118
      // 114: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 117: athrow
      // 118: dload 17
      // 11a: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2454 ]
      // 11d: dadd
      // 11e: dcmpg
      // 11f: aload 19
      // 121: ifnonnull 12f
      // 124: ifge 132
      // 127: goto 12e
      // 12a: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 12d: athrow
      // 12e: bipush 1
      // 12f: goto 133
      // 132: bipush 0
      // 133: ireturn
   }

   private void _d/* $VF was: 8d*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast net/minecraft/class_1657
      // 007: astore 6
      // 009: dup
      // 00a: bipush 0
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 4
      // 014: dup
      // 015: bipush 2
      // 016: aaload
      // 017: checkcast dev/krypton/1A
      // 01a: astore 3
      // 01b: dup
      // 01c: bipush 3
      // 01d: aaload
      // 01e: checkcast dev/krypton/71
      // 021: astore 2
      // 022: pop
      // 023: getstatic dev/krypton/6q.b J
      // 026: lload 4
      // 028: lxor
      // 029: lstore 4
      // 02b: lload 4
      // 02d: dup2
      // 02e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41845 ]
      // 031: lxor
      // 032: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41846 ]
      // 035: land
      // 036: lstore 7
      // 038: dup2
      // 039: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41847 ]
      // 03c: lxor
      // 03d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41848 ]
      // 040: land
      // 041: lstore 9
      // 043: dup2
      // 044: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41849 ]
      // 047: lxor
      // 048: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41850 ]
      // 04b: land
      // 04c: lstore 11
      // 04e: dup2
      // 04f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41851 ]
      // 052: lxor
      // 053: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41852 ]
      // 056: land
      // 057: lstore 13
      // 059: dup2
      // 05a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41853 ]
      // 05d: lxor
      // 05e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41854 ]
      // 061: land
      // 062: lstore 15
      // 064: dup2
      // 065: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41855 ]
      // 068: lxor
      // 069: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41856 ]
      // 06c: land
      // 06d: lstore 17
      // 06f: dup2
      // 070: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41857 ]
      // 073: lxor
      // 074: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41858 ]
      // 077: land
      // 078: lstore 19
      // 07a: dup2
      // 07b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41859 ]
      // 07e: lxor
      // 07f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41860 ]
      // 082: land
      // 083: lstore 21
      // 085: dup2
      // 086: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41861 ]
      // 089: lxor
      // 08a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41862 ]
      // 08d: land
      // 08e: lstore 23
      // 090: dup2
      // 091: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41863 ]
      // 094: lxor
      // 095: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41864 ]
      // 098: land
      // 099: lstore 25
      // 09b: dup2
      // 09c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41865 ]
      // 09f: lxor
      // 0a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41866 ]
      // 0a3: land
      // 0a4: lstore 27
      // 0a6: pop2
      // 0a7: aload 2
      // 0a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41867 ]
      // 0ab: lload 4
      // 0ad: invokedynamic î (Ljava/lang/Object;JJ)F bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: fstore 30
      // 0b4: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 0b7: aload 6
      // 0b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41868 ]
      // 0bc: lload 4
      // 0be: invokedynamic Û (Ljava/lang/Object;JJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: aload 6
      // 0c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41869 ]
      // 0c8: lload 4
      // 0ca: invokedynamic Û (Ljava/lang/Object;JJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: dsub
      // 0d0: dstore 31
      // 0d2: astore 29
      // 0d4: fload 30
      // 0d6: f2d
      // 0d7: aload 6
      // 0d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41870 ]
      // 0dc: lload 4
      // 0de: invokedynamic î (Ljava/lang/Object;JJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: aload 6
      // 0e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41871 ]
      // 0e8: lload 4
      // 0ea: invokedynamic Û (Ljava/lang/Object;JJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41872 ]
      // 0f2: lload 4
      // 0f4: invokedynamic ý (DDDJJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: aload 3
      // 0fa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41873 ]
      // 0fd: lload 4
      // 0ff: invokedynamic î (Ljava/lang/Object;JJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: dsub
      // 105: dstore 33
      // 107: fload 30
      // 109: f2d
      // 10a: aload 6
      // 10c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41874 ]
      // 10f: lload 4
      // 111: invokedynamic î (Ljava/lang/Object;JJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: aload 6
      // 118: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41875 ]
      // 11b: lload 4
      // 11d: invokedynamic Û (Ljava/lang/Object;JJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41876 ]
      // 125: lload 4
      // 127: invokedynamic ý (DDDJJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: dload 31
      // 12e: dadd
      // 12f: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2455 ]
      // 132: dsub
      // 133: aload 3
      // 134: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41877 ]
      // 137: lload 4
      // 139: invokedynamic î (Ljava/lang/Object;JJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: dsub
      // 13f: dstore 35
      // 141: fload 30
      // 143: f2d
      // 144: aload 6
      // 146: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41878 ]
      // 149: lload 4
      // 14b: invokedynamic î (Ljava/lang/Object;JJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: aload 6
      // 152: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41879 ]
      // 155: lload 4
      // 157: invokedynamic Û (Ljava/lang/Object;JJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41880 ]
      // 15f: lload 4
      // 161: invokedynamic ý (DDDJJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: aload 3
      // 167: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41881 ]
      // 16a: lload 4
      // 16c: invokedynamic î (Ljava/lang/Object;JJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: dsub
      // 172: dstore 37
      // 174: aload 0
      // 175: aload 29
      // 177: ifnonnull 1f0
      // 17a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41882 ]
      // 17d: lload 4
      // 17f: invokedynamic î (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: lload 17
      // 186: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41883 ]
      // 189: lload 4
      // 18b: invokedynamic Û (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 190: ifeq 1ef
      // 193: goto 19a
      // 196: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 199: athrow
      // 19a: aload 0
      // 19b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41884 ]
      // 19e: lload 4
      // 1a0: invokedynamic î (Ljava/lang/Object;JJ)Ldev/krypton/4T; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a5: lload 7
      // 1a7: bipush 1
      // 1a8: anewarray 204
      // 1ab: dup_x2
      // 1ac: dup_x2
      // 1ad: pop
      // 1ae: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1b1: bipush 0
      // 1b2: swap
      // 1b3: aastore
      // 1b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41885 ]
      // 1b7: lload 4
      // 1b9: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be: lload 9
      // 1c0: bipush 1
      // 1c1: bipush 3
      // 1c2: anewarray 204
      // 1c5: dup_x1
      // 1c6: swap
      // 1c7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1ca: bipush 2
      // 1cb: swap
      // 1cc: aastore
      // 1cd: dup_x2
      // 1ce: dup_x2
      // 1cf: pop
      // 1d0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1d3: bipush 1
      // 1d4: swap
      // 1d5: aastore
      // 1d6: dup_x1
      // 1d7: swap
      // 1d8: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1db: bipush 0
      // 1dc: swap
      // 1dd: aastore
      // 1de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41886 ]
      // 1e1: lload 4
      // 1e3: invokedynamic ý (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e8: goto 213
      // 1eb: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1ee: athrow
      // 1ef: aload 0
      // 1f0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41887 ]
      // 1f3: lload 4
      // 1f5: invokedynamic î (Ljava/lang/Object;JJ)Ldev/krypton/4T; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fa: lload 27
      // 1fc: bipush 1
      // 1fd: anewarray 204
      // 200: dup_x2
      // 201: dup_x2
      // 202: pop
      // 203: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 206: bipush 0
      // 207: swap
      // 208: aastore
      // 209: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41888 ]
      // 20c: lload 4
      // 20e: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 213: astore 39
      // 215: aload 0
      // 216: aload 29
      // 218: ifnonnull 291
      // 21b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41889 ]
      // 21e: lload 4
      // 220: invokedynamic î (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 225: lload 17
      // 227: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41890 ]
      // 22a: lload 4
      // 22c: invokedynamic Û (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 231: ifeq 290
      // 234: goto 23b
      // 237: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 23a: athrow
      // 23b: aload 0
      // 23c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41891 ]
      // 23f: lload 4
      // 241: invokedynamic î (Ljava/lang/Object;JJ)Ldev/krypton/4T; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 246: lload 7
      // 248: bipush 1
      // 249: anewarray 204
      // 24c: dup_x2
      // 24d: dup_x2
      // 24e: pop
      // 24f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 252: bipush 0
      // 253: swap
      // 254: aastore
      // 255: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41892 ]
      // 258: lload 4
      // 25a: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25f: lload 9
      // 261: bipush 1
      // 262: bipush 3
      // 263: anewarray 204
      // 266: dup_x1
      // 267: swap
      // 268: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 26b: bipush 2
      // 26c: swap
      // 26d: aastore
      // 26e: dup_x2
      // 26f: dup_x2
      // 270: pop
      // 271: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 274: bipush 1
      // 275: swap
      // 276: aastore
      // 277: dup_x1
      // 278: swap
      // 279: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 27c: bipush 0
      // 27d: swap
      // 27e: aastore
      // 27f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41893 ]
      // 282: lload 4
      // 284: invokedynamic ý (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 289: goto 2b4
      // 28c: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 28f: athrow
      // 290: aload 0
      // 291: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41894 ]
      // 294: lload 4
      // 296: invokedynamic î (Ljava/lang/Object;JJ)Ldev/krypton/4T; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29b: lload 27
      // 29d: bipush 1
      // 29e: anewarray 204
      // 2a1: dup_x2
      // 2a2: dup_x2
      // 2a3: pop
      // 2a4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2a7: bipush 0
      // 2a8: swap
      // 2a9: aastore
      // 2aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41895 ]
      // 2ad: lload 4
      // 2af: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b4: astore 40
      // 2b6: aload 0
      // 2b7: aload 3
      // 2b8: dload 33
      // 2ba: dload 35
      // 2bc: lload 23
      // 2be: dload 37
      // 2c0: aload 39
      // 2c2: aload 3
      // 2c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41896 ]
      // 2c6: lload 4
      // 2c8: invokedynamic î (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cd: aload 2
      // 2ce: bipush 8
      // 2d0: anewarray 204
      // 2d3: dup_x1
      // 2d4: swap
      // 2d5: bipush 7
      // 2d7: swap
      // 2d8: aastore
      // 2d9: dup_x1
      // 2da: swap
      // 2db: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 2de: bipush 6
      // 2e0: swap
      // 2e1: aastore
      // 2e2: dup_x1
      // 2e3: swap
      // 2e4: bipush 5
      // 2e5: swap
      // 2e6: aastore
      // 2e7: dup_x2
      // 2e8: dup_x2
      // 2e9: pop
      // 2ea: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2ed: bipush 4
      // 2ee: swap
      // 2ef: aastore
      // 2f0: dup_x2
      // 2f1: dup_x2
      // 2f2: pop
      // 2f3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2f6: bipush 3
      // 2f7: swap
      // 2f8: aastore
      // 2f9: dup_x2
      // 2fa: dup_x2
      // 2fb: pop
      // 2fc: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2ff: bipush 2
      // 300: swap
      // 301: aastore
      // 302: dup_x2
      // 303: dup_x2
      // 304: pop
      // 305: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 308: bipush 1
      // 309: swap
      // 30a: aastore
      // 30b: dup_x1
      // 30c: swap
      // 30d: bipush 0
      // 30e: swap
      // 30f: aastore
      // 310: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41897 ]
      // 313: lload 4
      // 315: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31a: aload 3
      // 31b: aload 29
      // 31d: ifnonnull 33c
      // 320: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41898 ]
      // 323: lload 4
      // 325: invokedynamic î (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32a: ifeq 7b1
      // 32d: goto 334
      // 330: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 333: athrow
      // 334: aload 3
      // 335: goto 33c
      // 338: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 33b: athrow
      // 33c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41899 ]
      // 33f: lload 4
      // 341: invokedynamic î (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 346: istore 41
      // 348: iload 41
      // 34a: ifeq 35e
      // 34d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41900 ]
      // 350: lload 4
      // 352: invokedynamic t (JJ)Ldev/krypton/2l; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 357: goto 3b8
      // 35a: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 35d: athrow
      // 35e: aload 0
      // 35f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41901 ]
      // 362: lload 4
      // 364: invokedynamic î (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 369: aload 39
      // 36b: lload 19
      // 36d: bipush 2
      // 36e: anewarray 204
      // 371: dup_x2
      // 372: dup_x2
      // 373: pop
      // 374: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 377: bipush 1
      // 378: swap
      // 379: aastore
      // 37a: dup_x1
      // 37b: swap
      // 37c: bipush 0
      // 37d: swap
      // 37e: aastore
      // 37f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41902 ]
      // 382: lload 4
      // 384: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 389: lload 21
      // 38b: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5000 ]
      // 38e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41903 ]
      // 391: lload 4
      // 393: lxor
      // 394: invokedynamic z (IJ)I bsm=dev/krypton/6q.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 399: bipush 2
      // 39a: anewarray 204
      // 39d: dup_x1
      // 39e: swap
      // 39f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3a2: bipush 1
      // 3a3: swap
      // 3a4: aastore
      // 3a5: dup_x2
      // 3a6: dup_x2
      // 3a7: pop
      // 3a8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3ab: bipush 0
      // 3ac: swap
      // 3ad: aastore
      // 3ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41904 ]
      // 3b1: lload 4
      // 3b3: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b8: astore 42
      // 3ba: iload 41
      // 3bc: ifeq 3d0
      // 3bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41905 ]
      // 3c2: lload 4
      // 3c4: invokedynamic t (JJ)Ldev/krypton/2l; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c9: goto 42a
      // 3cc: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3cf: athrow
      // 3d0: aload 0
      // 3d1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41906 ]
      // 3d4: lload 4
      // 3d6: invokedynamic î (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3db: aload 39
      // 3dd: lload 19
      // 3df: bipush 2
      // 3e0: anewarray 204
      // 3e3: dup_x2
      // 3e4: dup_x2
      // 3e5: pop
      // 3e6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3e9: bipush 1
      // 3ea: swap
      // 3eb: aastore
      // 3ec: dup_x1
      // 3ed: swap
      // 3ee: bipush 0
      // 3ef: swap
      // 3f0: aastore
      // 3f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41907 ]
      // 3f4: lload 4
      // 3f6: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fb: lload 21
      // 3fd: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5001 ]
      // 400: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41908 ]
      // 403: lload 4
      // 405: lxor
      // 406: invokedynamic z (IJ)I bsm=dev/krypton/6q.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40b: bipush 2
      // 40c: anewarray 204
      // 40f: dup_x1
      // 410: swap
      // 411: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 414: bipush 1
      // 415: swap
      // 416: aastore
      // 417: dup_x2
      // 418: dup_x2
      // 419: pop
      // 41a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 41d: bipush 0
      // 41e: swap
      // 41f: aastore
      // 420: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41909 ]
      // 423: lload 4
      // 425: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42a: astore 43
      // 42c: aload 0
      // 42d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41910 ]
      // 430: lload 4
      // 432: invokedynamic î (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 437: lload 17
      // 439: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41911 ]
      // 43c: lload 4
      // 43e: invokedynamic Û (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 443: ifeq 683
      // 446: aload 3
      // 447: aload 29
      // 449: ifnonnull 684
      // 44c: goto 453
      // 44f: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 452: athrow
      // 453: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41912 ]
      // 456: lload 4
      // 458: invokedynamic î (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45d: ifnull 683
      // 460: goto 467
      // 463: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 466: athrow
      // 467: iload 41
      // 469: ifeq 4f4
      // 46c: goto 473
      // 46f: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 472: athrow
      // 473: aload 0
      // 474: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41913 ]
      // 477: lload 4
      // 479: invokedynamic î (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47e: lload 13
      // 480: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5002 ]
      // 483: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41914 ]
      // 486: lload 4
      // 488: lxor
      // 489: invokedynamic z (IJ)I bsm=dev/krypton/6q.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5003 ]
      // 491: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41915 ]
      // 494: lload 4
      // 496: lxor
      // 497: invokedynamic z (IJ)I bsm=dev/krypton/6q.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5004 ]
      // 49f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41916 ]
      // 4a2: lload 4
      // 4a4: lxor
      // 4a5: invokedynamic z (IJ)I bsm=dev/krypton/6q.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4aa: aload 40
      // 4ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41917 ]
      // 4af: lload 4
      // 4b1: invokedynamic î (Ljava/lang/Object;JJ)I bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b6: bipush 5
      // 4b7: anewarray 204
      // 4ba: dup_x1
      // 4bb: swap
      // 4bc: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4bf: bipush 4
      // 4c0: swap
      // 4c1: aastore
      // 4c2: dup_x1
      // 4c3: swap
      // 4c4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4c7: bipush 3
      // 4c8: swap
      // 4c9: aastore
      // 4ca: dup_x1
      // 4cb: swap
      // 4cc: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4cf: bipush 2
      // 4d0: swap
      // 4d1: aastore
      // 4d2: dup_x1
      // 4d3: swap
      // 4d4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4d7: bipush 1
      // 4d8: swap
      // 4d9: aastore
      // 4da: dup_x2
      // 4db: dup_x2
      // 4dc: pop
      // 4dd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4e0: bipush 0
      // 4e1: swap
      // 4e2: aastore
      // 4e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41918 ]
      // 4e6: lload 4
      // 4e8: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ed: goto 4f6
      // 4f0: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4f3: athrow
      // 4f4: aload 40
      // 4f6: astore 44
      // 4f8: iload 41
      // 4fa: ifeq 5a5
      // 4fd: aload 0
      // 4fe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41919 ]
      // 501: lload 4
      // 503: invokedynamic î (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 508: lload 13
      // 50a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5005 ]
      // 50d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41920 ]
      // 510: lload 4
      // 512: lxor
      // 513: invokedynamic z (IJ)I bsm=dev/krypton/6q.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 518: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5006 ]
      // 51b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41921 ]
      // 51e: lload 4
      // 520: lxor
      // 521: invokedynamic z (IJ)I bsm=dev/krypton/6q.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 526: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5007 ]
      // 529: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41922 ]
      // 52c: lload 4
      // 52e: lxor
      // 52f: invokedynamic z (IJ)I bsm=dev/krypton/6q.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 534: aload 40
      // 536: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41923 ]
      // 539: lload 4
      // 53b: invokedynamic î (Ljava/lang/Object;JJ)I bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 540: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5008 ]
      // 543: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41924 ]
      // 546: lload 4
      // 548: lxor
      // 549: invokedynamic z (IJ)I bsm=dev/krypton/6q.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54e: iadd
      // 54f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5009 ]
      // 552: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41925 ]
      // 555: lload 4
      // 557: lxor
      // 558: invokedynamic z (IJ)I bsm=dev/krypton/6q.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41926 ]
      // 560: lload 4
      // 562: invokedynamic ý (IIJJ)I bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 567: bipush 5
      // 568: anewarray 204
      // 56b: dup_x1
      // 56c: swap
      // 56d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 570: bipush 4
      // 571: swap
      // 572: aastore
      // 573: dup_x1
      // 574: swap
      // 575: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 578: bipush 3
      // 579: swap
      // 57a: aastore
      // 57b: dup_x1
      // 57c: swap
      // 57d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 580: bipush 2
      // 581: swap
      // 582: aastore
      // 583: dup_x1
      // 584: swap
      // 585: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 588: bipush 1
      // 589: swap
      // 58a: aastore
      // 58b: dup_x2
      // 58c: dup_x2
      // 58d: pop
      // 58e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 591: bipush 0
      // 592: swap
      // 593: aastore
      // 594: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41927 ]
      // 597: lload 4
      // 599: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59e: goto 626
      // 5a1: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5a4: athrow
      // 5a5: aload 0
      // 5a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41928 ]
      // 5a9: lload 4
      // 5ab: invokedynamic î (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b0: aload 40
      // 5b2: lload 19
      // 5b4: bipush 2
      // 5b5: anewarray 204
      // 5b8: dup_x2
      // 5b9: dup_x2
      // 5ba: pop
      // 5bb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5be: bipush 1
      // 5bf: swap
      // 5c0: aastore
      // 5c1: dup_x1
      // 5c2: swap
      // 5c3: bipush 0
      // 5c4: swap
      // 5c5: aastore
      // 5c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41929 ]
      // 5c9: lload 4
      // 5cb: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d0: aload 40
      // 5d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41930 ]
      // 5d5: lload 4
      // 5d7: invokedynamic î (Ljava/lang/Object;JJ)I bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5dc: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5010 ]
      // 5df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41931 ]
      // 5e2: lload 4
      // 5e4: lxor
      // 5e5: invokedynamic z (IJ)I bsm=dev/krypton/6q.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ea: iadd
      // 5eb: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5011 ]
      // 5ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41932 ]
      // 5f1: lload 4
      // 5f3: lxor
      // 5f4: invokedynamic z (IJ)I bsm=dev/krypton/6q.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41933 ]
      // 5fc: lload 4
      // 5fe: invokedynamic ý (IIJJ)I bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 603: lload 21
      // 605: dup2_x1
      // 606: pop2
      // 607: bipush 2
      // 608: anewarray 204
      // 60b: dup_x1
      // 60c: swap
      // 60d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 610: bipush 1
      // 611: swap
      // 612: aastore
      // 613: dup_x2
      // 614: dup_x2
      // 615: pop
      // 616: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 619: bipush 0
      // 61a: swap
      // 61b: aastore
      // 61c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41934 ]
      // 61f: lload 4
      // 621: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 626: astore 45
      // 628: aload 2
      // 629: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41935 ]
      // 62c: lload 4
      // 62e: invokedynamic î (Ljava/lang/Object;JJ)Ldev/krypton/9x; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 633: aload 3
      // 634: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41936 ]
      // 637: lload 4
      // 639: invokedynamic î (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63e: aload 44
      // 640: aload 45
      // 642: lload 11
      // 644: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41937 ]
      // 647: lload 4
      // 649: invokedynamic t (JJ)Ldev/krypton/1H; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64e: bipush 0
      // 64f: bipush 6
      // 651: anewarray 204
      // 654: dup_x1
      // 655: swap
      // 656: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 659: bipush 5
      // 65a: swap
      // 65b: aastore
      // 65c: dup_x1
      // 65d: swap
      // 65e: bipush 4
      // 65f: swap
      // 660: aastore
      // 661: dup_x2
      // 662: dup_x2
      // 663: pop
      // 664: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 667: bipush 3
      // 668: swap
      // 669: aastore
      // 66a: dup_x1
      // 66b: swap
      // 66c: bipush 2
      // 66d: swap
      // 66e: aastore
      // 66f: dup_x1
      // 670: swap
      // 671: bipush 1
      // 672: swap
      // 673: aastore
      // 674: dup_x1
      // 675: swap
      // 676: bipush 0
      // 677: swap
      // 678: aastore
      // 679: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41938 ]
      // 67c: lload 4
      // 67e: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 683: aload 3
      // 684: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41939 ]
      // 687: lload 4
      // 689: invokedynamic î (Ljava/lang/Object;JJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68e: dload 33
      // 690: dadd
      // 691: dstore 44
      // 693: aload 3
      // 694: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41940 ]
      // 697: lload 4
      // 699: invokedynamic î (Ljava/lang/Object;JJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69e: dload 35
      // 6a0: dadd
      // 6a1: dstore 46
      // 6a3: aload 3
      // 6a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41941 ]
      // 6a7: lload 4
      // 6a9: invokedynamic î (Ljava/lang/Object;JJ)D bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6ae: dload 37
      // 6b0: dadd
      // 6b1: dstore 48
      // 6b3: aload 0
      // 6b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41942 ]
      // 6b7: lload 4
      // 6b9: invokedynamic î (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41943 ]
      // 6c1: lload 4
      // 6c3: lcmp
      // 6c4: iflt 752
      // 6c7: aload 29
      // 6c9: ifnonnull 752
      // 6cc: lload 17
      // 6ce: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41944 ]
      // 6d1: lload 4
      // 6d3: invokedynamic Û (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d8: ifeq 732
      // 6db: goto 6e2
      // 6de: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6e1: athrow
      // 6e2: aload 0
      // 6e3: dload 44
      // 6e5: dload 46
      // 6e7: dload 48
      // 6e9: aload 42
      // 6eb: aload 2
      // 6ec: lload 25
      // 6ee: bipush 6
      // 6f0: anewarray 204
      // 6f3: dup_x2
      // 6f4: dup_x2
      // 6f5: pop
      // 6f6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6f9: bipush 5
      // 6fa: swap
      // 6fb: aastore
      // 6fc: dup_x1
      // 6fd: swap
      // 6fe: bipush 4
      // 6ff: swap
      // 700: aastore
      // 701: dup_x1
      // 702: swap
      // 703: bipush 3
      // 704: swap
      // 705: aastore
      // 706: dup_x2
      // 707: dup_x2
      // 708: pop
      // 709: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 70c: bipush 2
      // 70d: swap
      // 70e: aastore
      // 70f: dup_x2
      // 710: dup_x2
      // 711: pop
      // 712: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 715: bipush 1
      // 716: swap
      // 717: aastore
      // 718: dup_x2
      // 719: dup_x2
      // 71a: pop
      // 71b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 71e: bipush 0
      // 71f: swap
      // 720: aastore
      // 721: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41945 ]
      // 724: lload 4
      // 726: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72b: goto 732
      // 72e: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 731: athrow
      // 732: aload 0
      // 733: aload 29
      // 735: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41946 ]
      // 738: lload 4
      // 73a: lcmp
      // 73b: iflt 7a7
      // 73e: ifnonnull 769
      // 741: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41947 ]
      // 744: lload 4
      // 746: invokedynamic î (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74b: goto 752
      // 74e: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 751: athrow
      // 752: lload 17
      // 754: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41948 ]
      // 757: lload 4
      // 759: invokedynamic Û (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75e: ifeq 7b1
      // 761: aload 0
      // 762: goto 769
      // 765: invokestatic dev/krypton/6q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 768: athrow
      // 769: dload 44
      // 76b: dload 46
      // 76d: dload 48
      // 76f: aload 43
      // 771: lload 15
      // 773: aload 2
      // 774: bipush 6
      // 776: anewarray 204
      // 779: dup_x1
      // 77a: swap
      // 77b: bipush 5
      // 77c: swap
      // 77d: aastore
      // 77e: dup_x2
      // 77f: dup_x2
      // 780: pop
      // 781: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 784: bipush 4
      // 785: swap
      // 786: aastore
      // 787: dup_x1
      // 788: swap
      // 789: bipush 3
      // 78a: swap
      // 78b: aastore
      // 78c: dup_x2
      // 78d: dup_x2
      // 78e: pop
      // 78f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 792: bipush 2
      // 793: swap
      // 794: aastore
      // 795: dup_x2
      // 796: dup_x2
      // 797: pop
      // 798: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 79b: bipush 1
      // 79c: swap
      // 79d: aastore
      // 79e: dup_x2
      // 79f: dup_x2
      // 7a0: pop
      // 7a1: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 7a4: bipush 0
      // 7a5: swap
      // 7a6: aastore
      // 7a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41949 ]
      // 7aa: lload 4
      // 7ac: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b1: return
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private void _v/* $VF was: 1v*/(Object[] var1) {
      71 var2 = (71)var1[7];
      double var7 = (Double)var1[2];
      double var11 = (Double)var1[4];
      2l var13 = (2l)var1[5];
      double var5 = (Double)var1[1];
      long var9 = (Long)var1[3];
      boolean var3 = (Boolean)var1[6];
      1A var4 = (1A)var1[0];
      var9 = b ^ var9;
      long var14 = (var9 ^ (long)Constants.cl<"c",41950>()) & (long)Constants.cl<"c",41951>();
      long var16 = (var9 ^ (long)Constants.cl<"c",41952>()) & (long)Constants.cl<"c",41953>();
      long var18 = (var9 ^ (long)Constants.cl<"c",41954>()) & (long)Constants.cl<"c",41955>();
      long var20 = (var9 ^ (long)Constants.cl<"c",41956>()) & (long)Constants.cl<"c",41957>();
      long var22 = (var9 ^ (long)Constants.cl<"c",41958>()) & (long)Constants.cl<"c",41959>();
      long var24 = (var9 ^ (long)Constants.cl<"c",41960>()) & (long)Constants.cl<"c",41961>();
      0Z[] var26 = 7G.1();
      int var27 = c<"î">(var4, (long)Constants.cl<"c",41962>(), var9);

      try {
         if (var27 < 2) {
            return;
         }
      } catch (2Q var54) {
         throw a(var54);
      }

      double[] var28 = c<"î">(var4, (long)Constants.cl<"c",41963>(), var9);
      int var29 = var27 - 1;
      2l var10000 = c<"î">(this, (long)Constants.cl<"c",41964>(), var9);
      int var10002 = a<"z">((int)Constants.ci<"c",5012>(), (long)Constants.cl<"c",41965>() ^ var9);
      int var10003 = a<"z">((int)Constants.ci<"c",5013>(), (long)Constants.cl<"c",41966>() ^ var9);
      int var10004 = a<"z">((int)Constants.ci<"c",5014>(), (long)Constants.cl<"c",41967>() ^ var9);
      Object[] var10007 = new Object[]{null, null, null, null, c<"î">(var13, (long)Constants.cl<"c",41968>(), var9)};
      var10007[3] = var10004;
      var10007[2] = var10003;
      var10007[1] = var10002;
      var10007[0] = var16;
      2l var30 = c<"Û">(var10000, var10007, (long)Constants.cl<"c",41969>(), var9);
      int var31 = 0;

      while (var31 < var29) {
         double var32 = var28[var31 * 3] + var5;
         double var34 = var28[var31 * 3 + 1] + var7;
         double var36 = var28[var31 * 3 + 2] + var11;
         double var38 = var28[var31 * 3 + 3] + var5;
         double var40 = var28[var31 * 3 + 4] + var7;
         double var42 = var28[var31 * 3 + 5] + var11;
         float var44 = (float)var31 / var29;
         float var45 = (float)(var31 + 1) / var29;

         label74: {
            2l var46;
            2l var47;
            label89: {
               label72: {
                  label90: {
                     try {
                        var56 = c<"Û">(c<"î">(this, (long)Constants.cl<"c",41970>(), var9), var20, (long)Constants.cl<"c",41971>(), var9);
                        if (var26 != null) {
                           break label72;
                        }

                        if (!var56) {
                           break label90;
                        }
                     } catch (2Q var53) {
                        throw a(var53);
                     }

                     label65: {
                        label64: {
                           float var48 = (float)Constants.cf<"c",779>() - var44 * (float)Constants.cf<"c",780>();
                           float var49 = (float)Constants.cf<"c",781>() - var45 * (float)Constants.cf<"c",782>();
                           if (var3) {
                              2l var10001 = c<"î">(this, (long)Constants.cl<"c",41972>(), var9);
                              Object[] var10008 = new Object[]{null, null, null, null, null, var48};
                              var10008[4] = var44;
                              var10008[3] = var18;
                              var10008[2] = var30;
                              var10008[1] = var13;
                              var10008[0] = var10001;
                              var46 = c<"Û">(this, var10008, (long)Constants.cl<"c",41973>(), var9);
                              var57 = var26;
                              2l var62 = c<"î">(this, (long)Constants.cl<"c",41974>(), var9);
                              Object[] var10009 = new Object[]{null, null, null, null, null, var49};
                              var10009[4] = var45;
                              var10009[3] = var18;
                              var10009[2] = var30;
                              var10009[1] = var13;
                              var10009[0] = var62;
                              var47 = c<"Û">(this, var10009, (long)Constants.cl<"c",41975>(), var9);
                              if (var9 >= (long)Constants.cl<"c",41976>()) {
                                 break label65;
                              }

                              if (var26 == null) {
                                 break label64;
                              }
                           }

                           var10000 = c<"Û">(
                              c<"î">(this, (long)Constants.cl<"c",41977>(), var9), new Object[]{var13, var22}, (long)Constants.cl<"c",41978>(), var9
                           );
                           Object[] var64 = new Object[]{null, (int)(c<"î">(var13, (long)Constants.cl<"c",41979>(), var9) * var48)};
                           var64[0] = var24;
                           var46 = c<"Û">(var10000, var64, (long)Constants.cl<"c",41980>(), var9);
                           var10000 = c<"Û">(
                              c<"î">(this, (long)Constants.cl<"c",41981>(), var9), new Object[]{var13, var22}, (long)Constants.cl<"c",41982>(), var9
                           );
                           Object[] var65 = new Object[]{null, (int)(c<"î">(var13, (long)Constants.cl<"c",41983>(), var9) * var49)};
                           var65[0] = var24;
                           var47 = c<"Û">(var10000, var65, (long)Constants.cl<"c",41984>(), var9);
                        }

                        try {
                           var57 = var26;
                        } catch (2Q var51) {
                           throw a(var51);
                        }
                     }

                     try {
                        if ((long)Constants.cl<"c",41985>() < var9) {
                           break label74;
                        }

                        if (var57 == null) {
                           break label89;
                        }
                     } catch (2Q var52) {
                        throw a(var52);
                     }
                  }

                  try {
                     var56 = var3;
                  } catch (2Q var50) {
                     throw a(var50);
                  }
               }

               if (var56) {
                  2l var61 = c<"î">(this, (long)Constants.cl<"c",41986>(), var9);
                  Object[] var66 = new Object[]{null, null, null, null, null, (float)Constants.cf<"c",783>()};
                  var66[4] = var44;
                  var66[3] = var18;
                  var66[2] = var30;
                  var66[1] = var13;
                  var66[0] = var61;
                  var46 = c<"Û">(this, var66, (long)Constants.cl<"c",41987>(), var9);
                  var57 = var26;
                  2l var63 = c<"î">(this, (long)Constants.cl<"c",41988>(), var9);
                  Object[] var67 = new Object[]{null, null, null, null, null, (float)Constants.cf<"c",784>()};
                  var67[4] = var45;
                  var67[3] = var18;
                  var67[2] = var30;
                  var67[1] = var13;
                  var67[0] = var63;
                  var47 = c<"Û">(this, var67, (long)Constants.cl<"c",41989>(), var9);
                  if (var9 > (long)Constants.cl<"c",41990>()) {
                     break label74;
                  }

                  if (var26 == null) {
                     break label89;
                  }
               }

               var46 = var13;
               var47 = var13;
            }

            9x var60 = c<"î">(var2, (long)Constants.cl<"c",41991>(), var9);
            Object[] var10011 = new Object[]{null, null, null, null, null, null, var42, var46, var47};
            var10011[5] = var40;
            var10011[4] = var14;
            var10011[3] = var38;
            var10011[2] = var36;
            var10011[1] = var34;
            var10011[0] = var32;
            c<"Û">(var60, var10011, (long)Constants.cl<"c",41992>(), var9);
            var57 = var26;
            var31++;
         }

         if (var57 != null) {
            break;
         }
      }
   }

   private 2l _/* $VF was: 8*/(Object[] var1) {
      2l var4 = (2l)var1[0];
      float var3 = (Float)var1[4];
      2l var5 = (2l)var1[2];
      2l var2 = (2l)var1[1];
      long var6 = (Long)var1[3];
      float var8 = (Float)var1[5];
      var6 = b ^ var6;
      long var9 = (var6 ^ (long)Constants.cl<"c",41993>()) & (long)Constants.cl<"c",41994>();
      int var10002 = (int)(
         c<"î">(var2, (long)Constants.cl<"c",41995>(), var6)
            + (c<"î">(var5, (long)Constants.cl<"c",41996>(), var6) - c<"î">(var2, (long)Constants.cl<"c",41997>(), var6)) * var3
      );
      int var10003 = (int)(
         c<"î">(var2, (long)Constants.cl<"c",41998>(), var6)
            + (c<"î">(var5, (long)Constants.cl<"c",41999>(), var6) - c<"î">(var2, (long)Constants.cl<"c",42000>(), var6)) * var3
      );
      int var10004 = (int)(
         c<"î">(var2, (long)Constants.cl<"c",42001>(), var6)
            + (c<"î">(var5, (long)Constants.cl<"c",42002>(), var6) - c<"î">(var2, (long)Constants.cl<"c",42003>(), var6)) * var3
      );
      Object[] var10007 = new Object[]{
         null,
         null,
         null,
         null,
         (int)(
            (
                  c<"î">(var2, (long)Constants.cl<"c",42004>(), var6)
                     + (c<"î">(var5, (long)Constants.cl<"c",42005>(), var6) - c<"î">(var2, (long)Constants.cl<"c",42006>(), var6)) * var3
               )
               * var8
         )
      };
      var10007[3] = var10004;
      var10007[2] = var10003;
      var10007[1] = var10002;
      var10007[0] = var9;
      return c<"Û">(var4, var10007, (long)Constants.cl<"c",42007>(), var6);
   }

   private void _B/* $VF was: 1B*/(Object[] var1) {
      71 var10 = (71)var1[4];
      long var2 = (Long)var1[5];
      double var6 = (Double)var1[1];
      double var4 = (Double)var1[0];
      double var8 = (Double)var1[2];
      2l var11 = (2l)var1[3];
      var2 = b ^ var2;
      long var12 = (var2 ^ (long)Constants.cl<"c",42008>()) & (long)Constants.cl<"c",42009>();
      double var14 = (double)Constants.cd<"c",2456>();
      9x var10000 = c<"î">(var10, (long)Constants.cl<"c",42010>(), var2);
      double var10001 = var4 - var14;
      double var10005 = var4 + var14;
      Object[] var10010 = new Object[]{null, null, null, null, null, null, var8, var11};
      var10010[5] = var6;
      var10010[4] = var10005;
      var10010[3] = var8;
      var10010[2] = var6;
      var10010[1] = var12;
      var10010[0] = var10001;
      c<"Û">(var10000, var10010, (long)Constants.cl<"c",42011>(), var2);
      var10000 = c<"î">(var10, (long)Constants.cl<"c",42012>(), var2);
      double var10003 = var6 - var14;
      double var10006 = var6 + var14;
      var10010 = new Object[]{null, null, null, null, null, null, var8, var11};
      var10010[5] = var10006;
      var10010[4] = var4;
      var10010[3] = var8;
      var10010[2] = var10003;
      var10010[1] = var12;
      var10010[0] = var4;
      c<"Û">(var10000, var10010, (long)Constants.cl<"c",42013>(), var2);
      var10000 = c<"î">(var10, (long)Constants.cl<"c",42014>(), var2);
      double var10004 = var8 - var14;
      var10010 = new Object[]{null, null, null, null, null, null, var8 + var14, var11};
      var10010[5] = var6;
      var10010[4] = var4;
      var10010[3] = var10004;
      var10010[2] = var6;
      var10010[1] = var12;
      var10010[0] = var4;
      c<"Û">(var10000, var10010, (long)Constants.cl<"c",42015>(), var2);
   }

   private void _d/* $VF was: 1d*/(Object[] var1) {
      double var5 = (Double)var1[1];
      long var10 = (Long)var1[4];
      double var7 = (Double)var1[2];
      71 var9 = (71)var1[5];
      double var3 = (Double)var1[0];
      2l var2 = (2l)var1[3];
      var10 = b ^ var10;
      long var12 = (var10 ^ (long)Constants.cl<"c",42016>()) & (long)Constants.cl<"c",42017>();
      long var14 = (var10 ^ (long)Constants.cl<"c",42018>()) & (long)Constants.cl<"c",42019>();
      long var16 = (var10 ^ (long)Constants.cl<"c",42020>()) & (long)Constants.cl<"c",42021>();
      long var18 = (var10 ^ (long)Constants.cl<"c",42022>()) & (long)Constants.cl<"c",42023>();
      int var20 = c<"Û">(c<"î">(this, (long)Constants.cl<"c",42024>(), var10), new Object[]{var18}, (long)Constants.cl<"c",42025>(), var10);
      2l var10000 = c<"Û">(c<"î">(this, (long)Constants.cl<"c",42026>(), var10), new Object[]{var2, var14}, (long)Constants.cl<"c",42027>(), var10);
      Object[] var10004 = new Object[]{null, 0};
      var10004[0] = var16;
      2l var21 = c<"Û">(var10000, var10004, (long)Constants.cl<"c",42028>(), var10);
      9x var23 = c<"î">(var9, (long)Constants.cl<"c",42029>(), var10);
      double var10006 = var5 + var20;
      Object[] var10011 = new Object[]{null, null, null, null, null, null, var7, var2, var21};
      var10011[5] = var10006;
      var10011[4] = var12;
      var10011[3] = var3;
      var10011[2] = var7;
      var10011[1] = var5;
      var10011[0] = var3;
      c<"Û">(var23, var10011, (long)Constants.cl<"c",42030>(), var10);
   }

   private static boolean _/* $VF was: 1*/(class_1297 var0) {
      return var0 instanceof class_1309;
   }

   static {
      a.b804821ee8d998c32.a.init(6q.class, 152);
      long var11 = b ^ 122914916116419L;
      long var13 = (var11 ^ 7254542209116765421L) & -7849565896682243091L;
      b();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[36];
      int var3 = 0;
      String var4 = "íg¹°\u0083\u00121\u0095N\u007f\u0082ÓL\u0007K<\u0095Í2X\u0091·ãìv\u0005\u009dÒ\f{B\u0093FK\u008f¥p\u0089\u009c\u001a*\u008b\u0091Îô\u0090\u000eg\u0015<ö\u001dBL¨Ñ\u000b©\u0000\u009d\u000e¨®©)ï\u0090Np\u001f \u009f\u0091I°«\u0095»\u0003§î\u0001«\u0083D6¶jSEKäseZÚå:\u0000Zè$\u001b\u0007\u001fÅI½Á(±aàË¬wu¢.\u0081\u000eU\u0099Çõ\u0086\u008c\u007fp¢£\u0011!Ø(\u0018ûû¶7DÒ\u0013\u0004\u008d<\u000fªÐSÒD\u0019q\u008b6Ë\u001d\u0096\u001a@ï\\L\u0002¶ÈÖ>\f¬t¨/\u0015'\u009f\u009c\u0082~7\u0091B\u0096n\u0089×Ùú\u007f)½|z\tÞÛ2Y\u008a¶É\u0080\u0003¤«ÕºIÉÃlôè\u008fÚÊ\u001a\u0087#Ûù»Áø3V¦À\u0088bb\u001f2:&ÙÚø\u0096'A#qd&éº\u0081á\t$üâ\u001e\f(\u001fñ¿\u0018bº\u0002Ç\f^\u0011ã¹\u0013#";
      int var5 = "íg¹°\u0083\u00121\u0095N\u007f\u0082ÓL\u0007K<\u0095Í2X\u0091·ãìv\u0005\u009dÒ\f{B\u0093FK\u008f¥p\u0089\u009c\u001a*\u008b\u0091Îô\u0090\u000eg\u0015<ö\u001dBL¨Ñ\u000b©\u0000\u009d\u000e¨®©)ï\u0090Np\u001f \u009f\u0091I°«\u0095»\u0003§î\u0001«\u0083D6¶jSEKäseZÚå:\u0000Zè$\u001b\u0007\u001fÅI½Á(±aàË¬wu¢.\u0081\u000eU\u0099Çõ\u0086\u008c\u007fp¢£\u0011!Ø(\u0018ûû¶7DÒ\u0013\u0004\u008d<\u000fªÐSÒD\u0019q\u008b6Ë\u001d\u0096\u001a@ï\\L\u0002¶ÈÖ>\f¬t¨/\u0015'\u009f\u009c\u0082~7\u0091B\u0096n\u0089×Ùú\u007f)½|z\tÞÛ2Y\u008a¶É\u0080\u0003¤«ÕºIÉÃlôè\u008fÚÊ\u001a\u0087#Ûù»Áø3V¦À\u0088bb\u001f2:&ÙÚø\u0096'A#qd&éº\u0081á\t$üâ\u001e\f(\u001fñ¿\u0018bº\u0002Ç\f^\u0011ã¹\u0013#"
         .length();
      byte var2 = 0;

      label23:
      while (true) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var16 = var6;
         var10001 = var3++;
         long var19 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var21 = -1;

         while (true) {
            long var8 = var19;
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
            long var23 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var21) {
               case 0:
                  var16[var10001] = var23;
                  if (var2 >= var5) {
                     c = var6;
                     d = new Integer[36];
                     8 = a<"z">(3948, var11 ^ 8954114901482962132L);
                     2R = new 2l(
                        a<"z">(18484, 2792216274651364266L ^ var11),
                        a<"z">(31131, 6564231227570096656L ^ var11),
                        a<"z">(12414, 3202608835933651911L ^ var11),
                        a<"z">(18484, 2792216274651364266L ^ var11),
                        var13
                     );
                     2 = new 2l(
                        a<"z">(18484, 2792216274651364266L ^ var11),
                        a<"z">(23939, 5087825199547133442L ^ var11),
                        a<"z">(23939, 5087825199547133442L ^ var11),
                        a<"z">(13673, 93764928065193710L ^ var11),
                        var13
                     );
                     0 = 6q::1;
                     return;
                  }
                  break;
               default:
                  var16[var10001] = var23;
                  if (var2 < var5) {
                     continue label23;
                  }

                  var4 = "`uR\u0095Ò\rp\u0089_Á[\u0099\u0095®\u0092\u000e";
                  var5 = "`uR\u0095Ò\rp\u0089_Á[\u0099\u0095®\u0092\u000e".length();
                  var2 = 0;
            }

            byte var18 = var2;
            var2 += 8;
            var7 = var4.substring(var18, var2).getBytes("ISO-8859-1");
            var16 = var6;
            var10001 = var3++;
            var19 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var21 = 0;
         }
      }
   }

   private static 2Q a(2Q var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",42031>()) ^ (int)Constants.ci<"c",5015>();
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
                  Cipher.getInstance((String)Constants.cs<"c",24898>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",24899>()),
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
            throw new RuntimeException((String)Constants.cs<"c",24900>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",5016>()) << 24
            | (var10[5] & (int)Constants.ci<"c",5017>()) << 16
            | (var10[6] & (int)Constants.ci<"c",5018>()) << 8
            | var10[7] & (int)Constants.ci<"c",5019>();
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
            (String)Constants.cs<"c",24901>() + (String)Constants.cs<"c",24902>() + var1 + (String)Constants.cs<"c",24903>() + var2.toString(), var5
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
               case 0 -> 44;
               case 1 -> 15;
               case 2 -> 17;
               case 3 -> 38;
               case 4 -> 48;
               case 5 -> 6;
               case 6 -> 49;
               case 7 -> 20;
               case 8 -> 36;
               case 9 -> 13;
               case 10 -> 26;
               case 11 -> 52;
               case 12 -> 45;
               case 13 -> 18;
               case 14 -> 42;
               case 15 -> 2;
               case 16 -> 40;
               case 17 -> 41;
               case 18 -> 47;
               case 19 -> 55;
               case 20 -> 24;
               case 21 -> 58;
               case 22 -> 4;
               case 23 -> 53;
               case 24 -> 35;
               case 25 -> 28;
               case 26 -> 31;
               case 27 -> 51;
               case 28 -> 54;
               case 29 -> 57;
               case 30 -> 19;
               case 31 -> 39;
               case 32 -> 11;
               case 33 -> 30;
               case 34 -> 23;
               case 35 -> 37;
               case 36 -> 43;
               case 37 -> 33;
               case 38 -> 50;
               case 39 -> 34;
               case 40 -> 9;
               case 41 -> 63;
               case 42 -> 1;
               case 43 -> 8;
               case 44 -> 32;
               case 45 -> 29;
               case 46 -> 0;
               case 47 -> 22;
               case 48 -> 14;
               case 49 -> 59;
               case 50 -> 21;
               case 51 -> 56;
               case 52 -> 10;
               case 53 -> 7;
               case 54 -> 16;
               case 55 -> 62;
               case 56 -> 61;
               case 57 -> 27;
               case 58 -> 5;
               case 59 -> 3;
               case 60 -> 46;
               case 61 -> 12;
               case 62 -> 25;
               default -> 60;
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
      i[0] = (String)Constants.cs<"c",24904>();
      var10000[1] = (String)Constants.cs<"c",24905>();
      var10000[2] = (String)Constants.cs<"c",24906>();
      var10000[3] = boolean.class;
      j[3] = (String)Constants.cs<"c",24907>();
      var10000[4] = (String)Constants.cs<"c",24908>();
      var10000[5] = (String)Constants.cs<"c",24909>();
      var10000[6] = (String)Constants.cs<"c",24910>();
      var10000[7] = (String)Constants.cs<"c",24911>();
      var10000[8] = void.class;
      j[8] = (String)Constants.cs<"c",24912>();
      var10000[9] = (String)Constants.cs<"c",24913>();
      var10000[10] = (String)Constants.cs<"c",24914>();
      var10000[11] = (String)Constants.cs<"c",24915>();
      var10000[12] = int.class;
      j[12] = (String)Constants.cs<"c",24916>();
      var10000[13] = (String)Constants.cs<"c",24917>();
      var10000[14] = (String)Constants.cs<"c",24918>();
      var10000[15] = (String)Constants.cs<"c",24919>();
      var10000[16] = (String)Constants.cs<"c",24920>();
      var10000[17] = (String)Constants.cs<"c",24921>();
      var10000[18] = (String)Constants.cs<"c",24922>();
      var10000[19] = (String)Constants.cs<"c",24923>();
      var10000[20] = (String)Constants.cs<"c",24924>();
      var10000[21] = long.class;
      j[21] = (String)Constants.cs<"c",24925>();
      var10000[22] = (String)Constants.cs<"c",24926>();
      var10000[23] = (String)Constants.cs<"c",24927>();
      var10000[24] = (String)Constants.cs<"c",24928>();
      var10000[25] = (String)Constants.cs<"c",24929>();
      var10000[26] = (String)Constants.cs<"c",24930>();
      var10000[27] = (String)Constants.cs<"c",24931>();
      var10000[28] = (String)Constants.cs<"c",24932>();
      var10000[29] = (String)Constants.cs<"c",24933>();
      var10000[30] = (String)Constants.cs<"c",24934>();
      var10000[31] = (String)Constants.cs<"c",24935>();
      var10000[32] = (String)Constants.cs<"c",24936>();
      var10000[33] = double.class;
      j[33] = (String)Constants.cs<"c",24937>();
      var10000[34] = (String)Constants.cs<"c",24938>();
      var10000[35] = (String)Constants.cs<"c",24939>();
      var10000[36] = (String)Constants.cs<"c",24940>();
      var10000[37] = (String)Constants.cs<"c",24941>();
      var10000[38] = float.class;
      j[38] = (String)Constants.cs<"c",24942>();
      var10000[39] = (String)Constants.cs<"c",24943>();
      var10000[40] = (String)Constants.cs<"c",24944>();
      var10000[41] = (String)Constants.cs<"c",24945>();
      var10000[42] = (String)Constants.cs<"c",24946>();
      var10000[43] = (String)Constants.cs<"c",24947>();
      var10000[44] = (String)Constants.cs<"c",24948>();
      var10000[45] = (String)Constants.cs<"c",24949>();
      var10000[46] = (String)Constants.cs<"c",24950>();
      var10000[47] = (String)Constants.cs<"c",24951>();
      var10000[48] = (String)Constants.cs<"c",24952>();
      var10000[49] = (String)Constants.cs<"c",24953>();
      var10000[50] = (String)Constants.cs<"c",24954>();
      var10000[51] = (String)Constants.cs<"c",24955>();
      var10000[52] = (String)Constants.cs<"c",24956>();
      var10000[53] = (String)Constants.cs<"c",24957>();
      var10000[54] = (String)Constants.cs<"c",24958>();
      var10000[55] = (String)Constants.cs<"c",24959>();
      var10000[56] = (String)Constants.cs<"c",24960>();
      var10000[57] = (String)Constants.cs<"c",24961>();
      var10000[58] = (String)Constants.cs<"c",24962>();
      var10000[59] = (String)Constants.cs<"c",24963>();
      var10000[60] = (String)Constants.cs<"c",24964>();
      var10000[61] = (String)Constants.cs<"c",24965>();
      var10000[62] = (String)Constants.cs<"c",24966>();
      var10000[63] = (String)Constants.cs<"c",24967>();
      var10000[64] = (String)Constants.cs<"c",24968>();
      var10000[65] = (String)Constants.cs<"c",24969>();
      var10000[66] = (String)Constants.cs<"c",24970>();
      var10000[67] = (String)Constants.cs<"c",24971>();
      var10000[68] = (String)Constants.cs<"c",24972>();
      var10000[69] = (String)Constants.cs<"c",24973>();
      var10000[70] = (String)Constants.cs<"c",24974>();
      var10000[71] = (String)Constants.cs<"c",24975>();
      var10000[72] = (String)Constants.cs<"c",24976>();
      var10000[73] = (String)Constants.cs<"c",24977>();
      var10000[74] = (String)Constants.cs<"c",24978>();
      var10000[75] = (String)Constants.cs<"c",24979>();
      var10000[76] = (String)Constants.cs<"c",24980>();
      var10000[77] = (String)Constants.cs<"c",24981>();
      var10000[78] = (String)Constants.cs<"c",24982>();
      var10000[79] = (String)Constants.cs<"c",24983>();
      var10000[80] = (String)Constants.cs<"c",24984>();
      var10000[81] = (String)Constants.cs<"c",24985>();
      var10000[82] = (String)Constants.cs<"c",24986>();
      var10000[83] = (String)Constants.cs<"c",24987>();
      var10000[84] = (String)Constants.cs<"c",24988>();
      var10000[85] = (String)Constants.cs<"c",24989>();
      var10000[86] = (String)Constants.cs<"c",24990>();
      var10000[87] = (String)Constants.cs<"c",24991>();
      var10000[88] = (String)Constants.cs<"c",24992>();
      var10000[89] = (String)Constants.cs<"c",24993>();
      var10000[90] = (String)Constants.cs<"c",24994>();
      var10000[91] = (String)Constants.cs<"c",24995>();
      var10000[92] = (String)Constants.cs<"c",24996>();
      var10000[93] = (String)Constants.cs<"c",24997>();
      var10000[94] = (String)Constants.cs<"c",24998>();
      var10000[95] = (String)Constants.cs<"c",24999>();
      var10000[96] = (String)Constants.cs<"c",25000>();
      var10000[97] = (String)Constants.cs<"c",25001>();
      var10000[98] = (String)Constants.cs<"c",25002>();
      var10000[99] = (String)Constants.cs<"c",25003>();
      var10000[100] = (String)Constants.cs<"c",25004>();
      var10000[101] = (String)Constants.cs<"c",25005>();
      var10000[102] = (String)Constants.cs<"c",25006>();
      var10000[103] = (String)Constants.cs<"c",25007>();
      var10000[104] = (String)Constants.cs<"c",25008>();
      var10000[105] = (String)Constants.cs<"c",25009>();
      var10000[106] = (String)Constants.cs<"c",25010>();
      var10000[107] = (String)Constants.cs<"c",25011>();
      var10000[108] = (String)Constants.cs<"c",25012>();
      var10000[109] = (String)Constants.cs<"c",25013>();
      var10000[110] = (String)Constants.cs<"c",25014>();
      var10000[111] = (String)Constants.cs<"c",25015>();
      var10000[112] = (String)Constants.cs<"c",25016>();
      var10000[113] = (String)Constants.cs<"c",25017>();
      var10000[114] = (String)Constants.cs<"c",25018>();
      var10000[115] = (String)Constants.cs<"c",25019>();
      var10000[116] = (String)Constants.cs<"c",25020>();
      var10000[117] = (String)Constants.cs<"c",25021>();
      var10000[118] = (String)Constants.cs<"c",25022>();
      var10000[119] = (String)Constants.cs<"c",25023>();
      var10000[120] = (String)Constants.cs<"c",25024>();
      var10000[121] = (String)Constants.cs<"c",25025>();
      var10000[122] = (String)Constants.cs<"c",25026>();
      var10000[123] = (String)Constants.cs<"c",25027>();
      var10000[124] = (String)Constants.cs<"c",25028>();
      var10000[125] = (String)Constants.cs<"c",25029>();
      var10000[126] = (String)Constants.cs<"c",25030>();
      var10000[127] = (String)Constants.cs<"c",25031>();
      var10000[128] = (String)Constants.cs<"c",25032>();
      var10000[129] = (String)Constants.cs<"c",25033>();
      var10000[130] = (String)Constants.cs<"c",25034>();
      var10000[131] = (String)Constants.cs<"c",25035>();
      var10000[132] = (String)Constants.cs<"c",25036>();
      var10000[133] = (String)Constants.cs<"c",25037>();
      var10000[134] = (String)Constants.cs<"c",25038>();
      var10000[135] = (String)Constants.cs<"c",25039>();
      var10000[136] = (String)Constants.cs<"c",25040>();
      var10000[137] = (String)Constants.cs<"c",25041>();
      var10000[138] = (String)Constants.cs<"c",25042>();
      var10000[139] = (String)Constants.cs<"c",25043>();
      var10000[140] = (String)Constants.cs<"c",25044>();
      var10000[141] = (String)Constants.cs<"c",25045>();
      var10000[142] = (String)Constants.cs<"c",25046>();
      var10000[143] = (String)Constants.cs<"c",25047>();
      var10000[144] = (String)Constants.cs<"c",25048>();
      var10000[145] = (String)Constants.cs<"c",25049>();
      var10000[146] = (String)Constants.cs<"c",25050>();
      var10000[147] = (String)Constants.cs<"c",25051>();
      var10000[148] = (String)Constants.cs<"c",25052>();
      var10000[149] = (String)Constants.cs<"c",25053>();
      var10000[150] = (String)Constants.cs<"c",25054>();
      var10000[151] = (String)Constants.cs<"c",25055>();
      var10000[152] = (String)Constants.cs<"c",25056>();
      var10000[153] = (String)Constants.cs<"c",25057>();
      var10000[154] = (String)Constants.cs<"c",25058>();
      var10000[155] = (String)Constants.cs<"c",25059>();
      var10000[156] = (String)Constants.cs<"c",25060>();
      var10000[157] = (String)Constants.cs<"c",25061>();
      var10000[158] = (String)Constants.cs<"c",25062>();
      var10000[159] = (String)Constants.cs<"c",25063>();
      var10000[160] = (String)Constants.cs<"c",25064>();
      var10000[161] = (String)Constants.cs<"c",25065>();
      var10000[162] = (String)Constants.cs<"c",25066>();
      var10000[163] = (String)Constants.cs<"c",25067>();
      var10000[164] = (String)Constants.cs<"c",25068>();
      var10000[165] = (String)Constants.cs<"c",25069>();
      var10000[166] = (String)Constants.cs<"c",25070>();
      var10000[167] = (String)Constants.cs<"c",25071>();
      var10000[168] = (String)Constants.cs<"c",25072>();
      var10000[169] = (String)Constants.cs<"c",25073>();
      var10000[170] = (String)Constants.cs<"c",25074>();
      var10000[171] = (String)Constants.cs<"c",25075>();
      var10000[172] = (String)Constants.cs<"c",25076>();
      var10000[173] = (String)Constants.cs<"c",25077>();
      var10000[174] = (String)Constants.cs<"c",25078>();
      var10000[175] = (String)Constants.cs<"c",25079>();
      var10000[176] = (String)Constants.cs<"c",25080>();
      var10000[177] = (String)Constants.cs<"c",25081>();
      var10000[178] = (String)Constants.cs<"c",25082>();
      var10000[179] = (String)Constants.cs<"c",25083>();
      var10000[180] = (String)Constants.cs<"c",25084>();
      var10000[181] = (String)Constants.cs<"c",25085>();
      var10000[182] = (String)Constants.cs<"c",25086>();
      var10000[183] = (String)Constants.cs<"c",25087>();
      var10000[184] = (String)Constants.cs<"c",25088>();
      var10000[185] = (String)Constants.cs<"c",25089>();
      var10000[186] = (String)Constants.cs<"c",25090>();
      var10000[187] = (String)Constants.cs<"c",25091>();
      var10000[188] = (String)Constants.cs<"c",25092>();
      var10000[189] = (String)Constants.cs<"c",25093>();
      var10000[190] = (String)Constants.cs<"c",25094>();
      var10000[191] = (String)Constants.cs<"c",25095>();
      var10000[192] = (String)Constants.cs<"c",25096>();
      var10000[193] = (String)Constants.cs<"c",25097>();
      var10000[194] = (String)Constants.cs<"c",25098>();
      var10000[195] = (String)Constants.cs<"c",25099>();
      var10000[196] = (String)Constants.cs<"c",25100>();
      var10000[197] = (String)Constants.cs<"c",25101>();
      var10000[198] = (String)Constants.cs<"c",25102>();
      var10000[199] = (String)Constants.cs<"c",25103>();
      var10000[200] = (String)Constants.cs<"c",25104>();
      var10000[201] = (String)Constants.cs<"c",25105>();
      var10000[202] = (String)Constants.cs<"c",25106>();
      var10000[203] = (String)Constants.cs<"c",25107>();
      var10000[204] = (String)Constants.cs<"c",25108>();
      var10000[205] = (String)Constants.cs<"c",25109>();
      var10000[206] = (String)Constants.cs<"c",25110>();
      var10000[207] = (String)Constants.cs<"c",25111>();
      var10000[208] = (String)Constants.cs<"c",25112>();
      var10000[209] = (String)Constants.cs<"c",25113>();
      var10000[210] = (String)Constants.cs<"c",25114>();
      var10000[211] = (String)Constants.cs<"c",25115>();
      var10000[212] = (String)Constants.cs<"c",25116>();
      var10000[213] = (String)Constants.cs<"c",25117>();
      var10000[214] = (String)Constants.cs<"c",25118>();
      var10000[215] = (String)Constants.cs<"c",25119>();
      var10000[216] = (String)Constants.cs<"c",25120>();
      var10000[217] = (String)Constants.cs<"c",25121>();
      var10000[218] = (String)Constants.cs<"c",25122>();
      var10000[219] = (String)Constants.cs<"c",25123>();
      var10000[220] = (String)Constants.cs<"c",25124>();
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

            if (var12.getName().equals((String)Constants.cs<"c",25125>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",25126>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",42032>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",25127>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",42033>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",25128>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",25129>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",25130>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",42034>(), 0L);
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
         if (var8 != 238 && var8 != 'k' && var8 != 't' && var8 != 237) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 219) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 253) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 238) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'k') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 't') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",25131>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",25132>()))
            .append((String)Constants.cs<"c",25133>())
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
            (String)Constants.cs<"c",25134>() + (String)Constants.cs<"c",25135>() + var1 + (String)Constants.cs<"c",25136>() + var2.toString(), var5
         );
      }
   }
}
