package dev.krypton;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1923;
import net.minecraft.class_2680;
import net.minecraft.class_5321;

public class 5F extends 5u {
   private static final int 3;
   private static final double 4 = 0.3;
   private static final 3K[] 1B;
   private 4X 1f;
   private 4X 13;
   private 4j 1G;
   private 4j 1u;
   private 4j 1s;
   private 4T 1I;
   private 4j 1M;
   private 4T 14;
   private 4j 1E;
   private 4T 6;
   private 4j 17;
   private 4T 1h;
   private 4j 1t;
   private 4T 0;
   private 4j 9;
   private 4T 1X;
   private 4j 1_;
   private 4T 1g;
   private 4X 2;
   private 4T 5;
   private 4j 1l;
   private 4X 1;
   private 4j[] 8;
   private 4T[] 1S;
   private final Map 1C;
   private final Map 1w;
   private final Set 1n;
   private final ConcurrentHashMap 1W;
   private final Set 1P;
   private final Object 1K;
   private volatile List 1d;
   private ExecutorService 1e;
   private class_5321 1v;
   private volatile int 1Z;
   private int 85;
   private static final long b = dev.krypton.d.a(-6687799802560816419L, 9176424940945648528L, MethodHandles.lookup().lookupClass()).a(97567339222686L);
   private static final String c;
   private static final long[] d;
   private static final Integer[] e;
   private static final Map i;
   private static final long j;
   private static final Object[] k = new Object[292];
   private static final String[] o = new String[292];

   public _F/* $VF was: 5F*/(byte var1, long var2) {
      long var4 = ((long)var1 << 56 | var2 << 8 >>> 8) ^ b;
      long var6 = (var4 ^ (long)Constants.cl<"c",22761>()) & (long)Constants.cl<"c",22762>();
      super(var6);
      String[] var10000 = 7e.3();
      this.1C = new EnumMap<>(3K.class);
      String[] var8 = var10000;
      this.1w = new EnumMap<>(3K.class);
      this.1n = c<"$">((long)Constants.cl<"c",22763>(), var4);
      this.1W = new ConcurrentHashMap();
      this.1P = c<"$">((long)Constants.cl<"c",22764>(), var4);
      this.1K = new Object();
      c<"e">(this, c<"$">((long)Constants.cl<"c",22765>(), var4), (long)Constants.cl<"c",22766>(), var4);

      for (3K var12 : c<"T">((long)Constants.cl<"c",22767>(), var4)) {
         c<"g">(c<"Ý">(this, (long)Constants.cl<"c",22768>(), var4), var12, new ConcurrentHashMap(), (long)Constants.cl<"c",22769>(), var4);
         c<"g">(c<"Ý">(this, (long)Constants.cl<"c",22770>(), var4), var12, new ConcurrentHashMap(), (long)Constants.cl<"c",22771>(), var4);
         if (var8 != null) {
            break;
         }
      }
   }

   @Override
   public native void _/* $VF was: 0*/(Object[] var1);

   @Override
   public native void _/* $VF was: 4*/();

   @Override
   public native void _/* $VF was: 3*/();

   @3T
   public void _/* $VF was: 6*/(1t var1) {
      long var2 = b ^ (long)Constants.cl<"c",22772>();
      long var4 = (var2 ^ (long)Constants.cl<"c",22773>()) & (long)Constants.cl<"c",22774>();
      c<"g">(this, new Object[]{var4}, (long)Constants.cl<"c",22775>(), var2);
      c<"e">(this, null, (long)Constants.cl<"c",22776>(), var2);
   }

   @3T
   public void _/* $VF was: 5*/(1E var1) {
      long var2 = b ^ (long)Constants.cl<"c",22777>();
      long var4 = (var2 ^ (long)Constants.cl<"c",22778>()) & (long)Constants.cl<"c",22779>();
      c<"g">(
         this,
         new Object[]{
            new class_1923(
               c<"g">(c<"Ý">(var1, (long)Constants.cl<"c",22780>(), var2), (long)Constants.cl<"c",22781>(), var2),
               c<"g">(c<"Ý">(var1, (long)Constants.cl<"c",22782>(), var2), (long)Constants.cl<"c",22783>(), var2)
            ),
            var4
         },
         (long)Constants.cl<"c",22784>(),
         var2
      );
   }

   @3T
   public void _/* $VF was: 2*/(4a param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/5F.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22785 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22786 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22787 ]
      // 011: land
      // 012: lstore 4
      // 014: dup2
      // 015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22788 ]
      // 018: lxor
      // 019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22789 ]
      // 01c: land
      // 01d: lstore 6
      // 01f: dup2
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22790 ]
      // 023: lxor
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22791 ]
      // 027: land
      // 028: lstore 8
      // 02a: pop2
      // 02b: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 02e: astore 10
      // 030: aload 0
      // 031: aload 10
      // 033: ifnonnull 05a
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22792 ]
      // 039: lload 2
      // 03a: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22793 ]
      // 042: lload 2
      // 043: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: ifnull 07b
      // 04b: goto 052
      // 04e: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 051: athrow
      // 052: aload 0
      // 053: goto 05a
      // 056: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 059: athrow
      // 05a: aload 10
      // 05c: ifnonnull 081
      // 05f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22794 ]
      // 062: lload 2
      // 063: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22795 ]
      // 06b: lload 2
      // 06c: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: ifnonnull 080
      // 074: goto 07b
      // 077: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 07a: athrow
      // 07b: return
      // 07c: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 07f: athrow
      // 080: aload 0
      // 081: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22796 ]
      // 084: lload 2
      // 085: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22797 ]
      // 08d: lload 2
      // 08e: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22798 ]
      // 096: lload 2
      // 097: invokedynamic g (Ljava/lang/Object;JJ)Lnet/minecraft/class_5321; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: astore 11
      // 09e: aload 10
      // 0a0: ifnonnull 0fe
      // 0a3: aload 11
      // 0a5: aload 0
      // 0a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22799 ]
      // 0a9: lload 2
      // 0aa: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_5321; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: if_acmpeq 0e5
      // 0b2: goto 0b9
      // 0b5: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b8: athrow
      // 0b9: aload 0
      // 0ba: lload 8
      // 0bc: bipush 1
      // 0bd: anewarray 142
      // 0c0: dup_x2
      // 0c1: dup_x2
      // 0c2: pop
      // 0c3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c6: bipush 0
      // 0c7: swap
      // 0c8: aastore
      // 0c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22800 ]
      // 0cc: lload 2
      // 0cd: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: aload 0
      // 0d3: aload 11
      // 0d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22801 ]
      // 0d8: lload 2
      // 0d9: invokedynamic e (Ljava/lang/Object;Lnet/minecraft/class_5321;JJ)V bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: goto 0e5
      // 0e1: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0e4: athrow
      // 0e5: aload 0
      // 0e6: lload 4
      // 0e8: bipush 1
      // 0e9: anewarray 142
      // 0ec: dup_x2
      // 0ed: dup_x2
      // 0ee: pop
      // 0ef: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f2: bipush 0
      // 0f3: swap
      // 0f4: aastore
      // 0f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22802 ]
      // 0f8: lload 2
      // 0f9: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: aload 10
      // 100: ifnonnull 166
      // 103: aload 0
      // 104: dup
      // 105: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22803 ]
      // 108: lload 2
      // 109: invokedynamic Ý (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: bipush 1
      // 10f: iadd
      // 110: dup_x1
      // 111: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22804 ]
      // 114: lload 2
      // 115: invokedynamic e (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2517 ]
      // 11d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22805 ]
      // 120: lload 2
      // 121: lxor
      // 122: invokedynamic n (IJ)I bsm=dev/krypton/5F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: if_icmpge 136
      // 12a: goto 131
      // 12d: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 130: athrow
      // 131: return
      // 132: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 135: athrow
      // 136: aload 0
      // 137: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2518 ]
      // 13a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22806 ]
      // 13d: lload 2
      // 13e: lxor
      // 13f: invokedynamic n (IJ)I bsm=dev/krypton/5F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22807 ]
      // 147: lload 2
      // 148: invokedynamic e (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: aload 0
      // 14e: lload 6
      // 150: bipush 1
      // 151: anewarray 142
      // 154: dup_x2
      // 155: dup_x2
      // 156: pop
      // 157: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 15a: bipush 0
      // 15b: swap
      // 15c: aastore
      // 15d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22808 ]
      // 160: lload 2
      // 161: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: return
   }

   private void _L/* $VF was: 2L*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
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
      // 00c: getstatic dev/krypton/5F.b J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 015: astore 4
      // 017: aload 0
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22809 ]
      // 01b: lload 2
      // 01c: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: dup
      // 022: astore 5
      // 024: monitorenter
      // 025: aload 0
      // 026: dup
      // 027: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22810 ]
      // 02a: lload 2
      // 02b: invokedynamic Ý (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 030: bipush 1
      // 031: iadd
      // 032: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22811 ]
      // 035: lload 2
      // 036: invokedynamic e (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22812 ]
      // 03e: lload 2
      // 03f: invokedynamic T (JJ)[Ldev/krypton/3K; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 044: astore 6
      // 046: aload 6
      // 048: arraylength
      // 049: istore 7
      // 04b: bipush 0
      // 04c: istore 8
      // 04e: iload 8
      // 050: iload 7
      // 052: if_icmpge 0c2
      // 055: aload 6
      // 057: iload 8
      // 059: aaload
      // 05a: astore 9
      // 05c: lload 2
      // 05d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22813 ]
      // 060: lcmp
      // 061: ifgt 0fe
      // 064: aload 0
      // 065: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22814 ]
      // 068: lload 2
      // 069: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: aload 9
      // 070: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22815 ]
      // 073: lload 2
      // 074: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: checkcast java/util/concurrent/ConcurrentHashMap
      // 07c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22816 ]
      // 07f: lload 2
      // 080: invokedynamic g (Ljava/lang/Object;JJ)V bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: aload 0
      // 086: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22817 ]
      // 089: lload 2
      // 08a: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: aload 9
      // 091: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22818 ]
      // 094: lload 2
      // 095: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: checkcast java/util/concurrent/ConcurrentHashMap
      // 09d: aload 4
      // 09f: ifnonnull 0fd
      // 0a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22819 ]
      // 0a5: lload 2
      // 0a6: invokedynamic g (Ljava/lang/Object;JJ)V bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: aload 4
      // 0ad: iinc 8 1
      // 0b0: ifnull 04e
      // 0b3: lload 2
      // 0b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22820 ]
      // 0b7: lcmp
      // 0b8: ifge 085
      // 0bb: goto 0c2
      // 0be: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c1: athrow
      // 0c2: aload 0
      // 0c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22821 ]
      // 0c6: lload 2
      // 0c7: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22822 ]
      // 0cf: lload 2
      // 0d0: invokedynamic g (Ljava/lang/Object;JJ)V bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: aload 0
      // 0d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22823 ]
      // 0d9: lload 2
      // 0da: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/util/concurrent/ConcurrentHashMap; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22824 ]
      // 0e2: lload 2
      // 0e3: invokedynamic g (Ljava/lang/Object;JJ)V bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: aload 0
      // 0e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22825 ]
      // 0ec: lload 2
      // 0ed: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22826 ]
      // 0f5: lload 2
      // 0f6: invokedynamic g (Ljava/lang/Object;JJ)V bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: aload 5
      // 0fd: monitorexit
      // 0fe: goto 109
      // 101: astore 10
      // 103: aload 5
      // 105: monitorexit
      // 106: aload 10
      // 108: athrow
      // 109: aload 0
      // 10a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22827 ]
      // 10d: lload 2
      // 10e: invokedynamic $ (JJ)Ljava/util/List; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22828 ]
      // 116: lload 2
      // 117: invokedynamic e (Ljava/lang/Object;Ljava/util/List;JJ)V bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: aload 0
      // 11d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2519 ]
      // 120: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22829 ]
      // 123: lload 2
      // 124: lxor
      // 125: invokedynamic n (IJ)I bsm=dev/krypton/5F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22830 ]
      // 12d: lload 2
      // 12e: invokedynamic e (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: return
   }

   private void _4/* $VF was: 24*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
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
      // 00c: getstatic dev/krypton/5F.b J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22831 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22832 ]
      // 01b: land
      // 01c: lstore 4
      // 01e: dup2
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22833 ]
      // 022: lxor
      // 023: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22834 ]
      // 026: land
      // 027: lstore 6
      // 029: dup2
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22835 ]
      // 02d: lxor
      // 02e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22836 ]
      // 031: land
      // 032: lstore 8
      // 034: dup2
      // 035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22837 ]
      // 038: lxor
      // 039: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22838 ]
      // 03c: land
      // 03d: lstore 10
      // 03f: pop2
      // 040: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 043: astore 12
      // 045: aload 0
      // 046: aload 12
      // 048: ifnonnull 075
      // 04b: lload 4
      // 04d: bipush 1
      // 04e: anewarray 142
      // 051: dup_x2
      // 052: dup_x2
      // 053: pop
      // 054: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 057: bipush 0
      // 058: swap
      // 059: aastore
      // 05a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22839 ]
      // 05d: lload 2
      // 05e: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: ifeq 0cf
      // 066: goto 06d
      // 069: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 06c: athrow
      // 06d: aload 0
      // 06e: goto 075
      // 071: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 074: athrow
      // 075: aload 12
      // 077: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22840 ]
      // 07a: lload 2
      // 07b: lcmp
      // 07c: ifle 0a8
      // 07f: ifnonnull 0a6
      // 082: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22841 ]
      // 085: lload 2
      // 086: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22842 ]
      // 08e: lload 2
      // 08f: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: ifnull 0cf
      // 097: goto 09e
      // 09a: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 09d: athrow
      // 09e: aload 0
      // 09f: goto 0a6
      // 0a2: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a5: athrow
      // 0a6: aload 12
      // 0a8: lload 2
      // 0a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22843 ]
      // 0ac: lcmp
      // 0ad: ifge 0e4
      // 0b0: ifnonnull 0d5
      // 0b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22844 ]
      // 0b6: lload 2
      // 0b7: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22845 ]
      // 0bf: lload 2
      // 0c0: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: ifnonnull 0d4
      // 0c8: goto 0cf
      // 0cb: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ce: athrow
      // 0cf: return
      // 0d0: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d3: athrow
      // 0d4: aload 0
      // 0d5: lload 10
      // 0d7: bipush 1
      // 0d8: anewarray 142
      // 0db: dup_x2
      // 0dc: dup_x2
      // 0dd: pop
      // 0de: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e1: bipush 0
      // 0e2: swap
      // 0e3: aastore
      // 0e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22846 ]
      // 0e7: lload 2
      // 0e8: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: lload 6
      // 0ef: bipush 1
      // 0f0: anewarray 142
      // 0f3: dup_x2
      // 0f4: dup_x2
      // 0f5: pop
      // 0f6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f9: bipush 0
      // 0fa: swap
      // 0fb: aastore
      // 0fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22847 ]
      // 0ff: lload 2
      // 100: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22848 ]
      // 108: lload 2
      // 109: invokedynamic g (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: astore 13
      // 110: aload 13
      // 112: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22849 ]
      // 115: lload 2
      // 116: invokedynamic g (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: ifeq 15c
      // 11e: aload 13
      // 120: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22850 ]
      // 123: lload 2
      // 124: invokedynamic g (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: checkcast net/minecraft/class_2818
      // 12c: astore 14
      // 12e: aload 12
      // 130: aload 0
      // 131: aload 14
      // 133: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22851 ]
      // 136: lload 2
      // 137: invokedynamic g (Ljava/lang/Object;JJ)Lnet/minecraft/class_1923; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: lload 8
      // 13e: bipush 2
      // 13f: anewarray 142
      // 142: dup_x2
      // 143: dup_x2
      // 144: pop
      // 145: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 148: bipush 1
      // 149: swap
      // 14a: aastore
      // 14b: dup_x1
      // 14c: swap
      // 14d: bipush 0
      // 14e: swap
      // 14f: aastore
      // 150: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22852 ]
      // 153: lload 2
      // 154: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: ifnull 110
      // 15c: return
   }

   private void _h/* $VF was: 2h*/(Object[] param1) {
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
      // 00c: getstatic dev/krypton/5F.b J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22853 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22854 ]
      // 01b: land
      // 01c: lstore 4
      // 01e: dup2
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22855 ]
      // 022: lxor
      // 023: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22856 ]
      // 026: land
      // 027: lstore 6
      // 029: pop2
      // 02a: aload 0
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22857 ]
      // 02e: lload 2
      // 02f: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22858 ]
      // 037: lload 2
      // 038: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22859 ]
      // 040: lload 2
      // 041: invokedynamic g (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: bipush 2
      // 047: aload 0
      // 048: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22860 ]
      // 04b: lload 2
      // 04c: invokedynamic Ý (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: lload 4
      // 053: bipush 1
      // 054: anewarray 142
      // 057: dup_x2
      // 058: dup_x2
      // 059: pop
      // 05a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 05d: bipush 0
      // 05e: swap
      // 05f: aastore
      // 060: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22861 ]
      // 063: lload 2
      // 064: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: imul
      // 06a: iadd
      // 06b: bipush 2
      // 06c: iadd
      // 06d: istore 9
      // 06f: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 072: aload 0
      // 073: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22862 ]
      // 076: lload 2
      // 077: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22863 ]
      // 07f: lload 2
      // 080: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22864 ]
      // 088: lload 2
      // 089: invokedynamic g (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: bipush 4
      // 08f: ishr
      // 090: istore 10
      // 092: aload 0
      // 093: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22865 ]
      // 096: lload 2
      // 097: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22866 ]
      // 09f: lload 2
      // 0a0: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22867 ]
      // 0a8: lload 2
      // 0a9: invokedynamic g (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: bipush 4
      // 0af: ishr
      // 0b0: istore 11
      // 0b2: aload 0
      // 0b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22868 ]
      // 0b6: lload 2
      // 0b7: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/util/concurrent/ConcurrentHashMap; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22869 ]
      // 0bf: lload 2
      // 0c0: invokedynamic g (Ljava/lang/Object;JJ)Ljava/util/concurrent/ConcurrentHashMap$KeySetView; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22870 ]
      // 0c8: lload 2
      // 0c9: invokedynamic g (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: astore 12
      // 0d0: astore 8
      // 0d2: aload 12
      // 0d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22871 ]
      // 0d7: lload 2
      // 0d8: invokedynamic g (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: ifeq 16f
      // 0e0: aload 12
      // 0e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22872 ]
      // 0e5: lload 2
      // 0e6: invokedynamic g (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: checkcast net/minecraft/class_1923
      // 0ee: astore 13
      // 0f0: aload 13
      // 0f2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22873 ]
      // 0f5: lload 2
      // 0f6: invokedynamic Ý (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: iload 10
      // 0fd: isub
      // 0fe: lload 2
      // 0ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22874 ]
      // 102: lcmp
      // 103: ifgt 13e
      // 106: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22875 ]
      // 109: lload 2
      // 10a: invokedynamic $ (IJJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: aload 8
      // 111: ifnonnull 13e
      // 114: iload 9
      // 116: if_icmpgt 143
      // 119: goto 120
      // 11c: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 11f: athrow
      // 120: aload 13
      // 122: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22876 ]
      // 125: lload 2
      // 126: invokedynamic Ý (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: iload 11
      // 12d: isub
      // 12e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22877 ]
      // 131: lload 2
      // 132: invokedynamic $ (IJJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: goto 13e
      // 13a: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 13d: athrow
      // 13e: iload 9
      // 140: if_icmple 16a
      // 143: aload 0
      // 144: lload 6
      // 146: aload 13
      // 148: bipush 2
      // 149: anewarray 142
      // 14c: dup_x1
      // 14d: swap
      // 14e: bipush 1
      // 14f: swap
      // 150: aastore
      // 151: dup_x2
      // 152: dup_x2
      // 153: pop
      // 154: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 157: bipush 0
      // 158: swap
      // 159: aastore
      // 15a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22878 ]
      // 15d: lload 2
      // 15e: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: goto 16a
      // 166: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 169: athrow
      // 16a: aload 8
      // 16c: ifnull 0d2
      // 16f: return
   }

   private void _9/* $VF was: 99*/(Object[] var1) {
      long var2 = (Long)var1[1];
      class_1923 var4 = (class_1923)var1[0];
      var2 = b ^ var2;
      long var5 = (var2 ^ (long)Constants.cl<"c",22879>()) & (long)Constants.cl<"c",22880>();
      String[] var7 = 7e.3();
      ExecutorService var8 = c<"Ý">(this, (long)Constants.cl<"c",22881>(), var2);

      ExecutorService var10000;
      label48: {
         try {
            var10000 = var8;
            if (var7 != null) {
               break label48;
            }

            if (var8 == null) {
               return;
            }
         } catch (2Q var12) {
            throw a(var12);
         }

         var10000 = var8;
      }

      label54: {
         label41: {
            try {
               var14 = c<"g">(var10000, (long)Constants.cl<"c",22882>(), var2);
               if (var7 != null) {
                  break label41;
               }

               if (var14) {
                  return;
               }
            } catch (2Q var11) {
               throw a(var11);
            }

            try {
               var15 = this;
               if (var7 != null) {
                  break label54;
               }

               var14 = c<"g">(c<"Ý">(this, (long)Constants.cl<"c",22883>(), var2), var4, (long)Constants.cl<"c",22884>(), var2);
            } catch (2Q var10) {
               throw a(var10);
            }
         }

         if (!var14) {
            return;
         }

         var15 = this;
      }

      int var9 = c<"Ý">(var15, (long)Constants.cl<"c",22885>(), var2);
      c<"g">(var8, this::9, (long)Constants.cl<"c",22886>(), var2);
   }

   private void _A/* $VF was: 0A*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 5
      // 00c: dup
      // 00d: bipush 1
      // 00e: aaload
      // 00f: checkcast net/minecraft/class_2818
      // 012: astore 4
      // 014: dup
      // 015: bipush 0
      // 016: aaload
      // 017: checkcast net/minecraft/class_1923
      // 01a: astore 6
      // 01c: dup
      // 01d: bipush 3
      // 01e: aaload
      // 01f: checkcast java/lang/Long
      // 022: invokevirtual java/lang/Long.longValue ()J
      // 025: lstore 2
      // 026: pop
      // 027: getstatic dev/krypton/5F.b J
      // 02a: lload 2
      // 02b: lxor
      // 02c: lstore 2
      // 02d: lload 2
      // 02e: dup2
      // 02f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22887 ]
      // 032: lxor
      // 033: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22888 ]
      // 036: land
      // 037: lstore 7
      // 039: dup2
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22889 ]
      // 03d: lxor
      // 03e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22890 ]
      // 041: land
      // 042: lstore 9
      // 044: dup2
      // 045: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22891 ]
      // 048: lxor
      // 049: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22892 ]
      // 04c: land
      // 04d: lstore 11
      // 04f: pop2
      // 050: aload 0
      // 051: lload 11
      // 053: aload 6
      // 055: bipush 2
      // 056: anewarray 142
      // 059: dup_x1
      // 05a: swap
      // 05b: bipush 1
      // 05c: swap
      // 05d: aastore
      // 05e: dup_x2
      // 05f: dup_x2
      // 060: pop
      // 061: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 064: bipush 0
      // 065: swap
      // 066: aastore
      // 067: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22893 ]
      // 06a: lload 2
      // 06b: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 073: aload 0
      // 074: aload 6
      // 076: lload 9
      // 078: aload 4
      // 07a: bipush 3
      // 07b: anewarray 142
      // 07e: dup_x1
      // 07f: swap
      // 080: bipush 2
      // 081: swap
      // 082: aastore
      // 083: dup_x2
      // 084: dup_x2
      // 085: pop
      // 086: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 089: bipush 1
      // 08a: swap
      // 08b: aastore
      // 08c: dup_x1
      // 08d: swap
      // 08e: bipush 0
      // 08f: swap
      // 090: aastore
      // 091: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22894 ]
      // 094: lload 2
      // 095: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/4F; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: astore 14
      // 09c: aload 0
      // 09d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22895 ]
      // 0a0: lload 2
      // 0a1: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: dup
      // 0a7: astore 15
      // 0a9: monitorenter
      // 0aa: astore 13
      // 0ac: iload 5
      // 0ae: aload 13
      // 0b0: ifnonnull 0ed
      // 0b3: aload 0
      // 0b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22896 ]
      // 0b7: lload 2
      // 0b8: invokedynamic Ý (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: if_icmpeq 0cb
      // 0c0: goto 0c7
      // 0c3: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c6: athrow
      // 0c7: aload 15
      // 0c9: monitorexit
      // 0ca: return
      // 0cb: aload 0
      // 0cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22897 ]
      // 0cf: lload 2
      // 0d0: invokedynamic Ý (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: lload 7
      // 0d7: bipush 1
      // 0d8: anewarray 142
      // 0db: dup_x2
      // 0dc: dup_x2
      // 0dd: pop
      // 0de: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e1: bipush 0
      // 0e2: swap
      // 0e3: aastore
      // 0e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22898 ]
      // 0e7: lload 2
      // 0e8: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: istore 16
      // 0ef: aload 0
      // 0f0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22899 ]
      // 0f3: lload 2
      // 0f4: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: aload 6
      // 0fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22900 ]
      // 0fe: lload 2
      // 0ff: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: pop
      // 105: aload 0
      // 106: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22901 ]
      // 109: lload 2
      // 10a: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/util/concurrent/ConcurrentHashMap; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: aload 6
      // 111: new dev/krypton/08
      // 114: dup
      // 115: aload 14
      // 117: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22902 ]
      // 11a: lload 2
      // 11b: invokedynamic g (Ljava/lang/Object;JJ)[I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: aload 14
      // 122: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22903 ]
      // 125: lload 2
      // 126: invokedynamic g (Ljava/lang/Object;JJ)[Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: iload 16
      // 12d: aload 14
      // 12f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22904 ]
      // 132: lload 2
      // 133: invokedynamic g (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: invokespecial dev/krypton/08.<init> ([I[ZIZ)V
      // 13b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22905 ]
      // 13e: lload 2
      // 13f: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: pop
      // 145: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22906 ]
      // 148: lload 2
      // 149: invokedynamic T (JJ)[Ldev/krypton/3K; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: astore 17
      // 150: aload 17
      // 152: arraylength
      // 153: istore 18
      // 155: bipush 0
      // 156: istore 19
      // 158: iload 19
      // 15a: iload 18
      // 15c: if_icmpge 2c8
      // 15f: aload 17
      // 161: iload 19
      // 163: aaload
      // 164: astore 20
      // 166: aload 14
      // 168: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22907 ]
      // 16b: lload 2
      // 16c: invokedynamic g (Ljava/lang/Object;JJ)[I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: aload 13
      // 173: ifnonnull 2d2
      // 176: aload 20
      // 178: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22908 ]
      // 17b: lload 2
      // 17c: invokedynamic g (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: iaload
      // 182: istore 21
      // 184: aload 14
      // 186: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22909 ]
      // 189: lload 2
      // 18a: invokedynamic g (Ljava/lang/Object;JJ)[Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18f: aload 20
      // 191: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22910 ]
      // 194: lload 2
      // 195: invokedynamic g (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: baload
      // 19b: istore 22
      // 19d: iload 21
      // 19f: aload 13
      // 1a1: ifnonnull 1b0
      // 1a4: ifgt 1b6
      // 1a7: goto 1ae
      // 1aa: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1ad: athrow
      // 1ae: iload 22
      // 1b0: ifne 1b6
      // 1b3: goto 2b8
      // 1b6: aload 0
      // 1b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22911 ]
      // 1ba: lload 2
      // 1bb: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c0: aload 20
      // 1c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22912 ]
      // 1c5: lload 2
      // 1c6: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cb: checkcast java/util/Map
      // 1ce: astore 23
      // 1d0: aload 0
      // 1d1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22913 ]
      // 1d4: lload 2
      // 1d5: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1da: aload 20
      // 1dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22914 ]
      // 1df: lload 2
      // 1e0: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e5: checkcast java/util/Map
      // 1e8: astore 24
      // 1ea: iload 16
      // 1ec: ineg
      // 1ed: istore 25
      // 1ef: iload 25
      // 1f1: iload 16
      // 1f3: if_icmpgt 2b8
      // 1f6: iload 16
      // 1f8: aload 13
      // 1fa: ifnonnull 15a
      // 1fd: ineg
      // 1fe: lload 2
      // 1ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22915 ]
      // 202: lcmp
      // 203: ifge 19f
      // 206: istore 26
      // 208: iload 26
      // 20a: iload 16
      // 20c: if_icmpgt 2a8
      // 20f: new net/minecraft/class_1923
      // 212: dup
      // 213: aload 6
      // 215: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22916 ]
      // 218: lload 2
      // 219: invokedynamic Ý (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21e: iload 25
      // 220: iadd
      // 221: aload 6
      // 223: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22917 ]
      // 226: lload 2
      // 227: invokedynamic Ý (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22c: iload 26
      // 22e: iadd
      // 22f: invokespecial net/minecraft/class_1923.<init> (II)V
      // 232: aload 13
      // 234: ifnonnull 2d2
      // 237: astore 27
      // 239: iload 21
      // 23b: lload 2
      // 23c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22918 ]
      // 23f: lcmp
      // 240: ifgt 279
      // 243: aload 13
      // 245: ifnonnull 279
      // 248: ifle 277
      // 24b: goto 252
      // 24e: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 251: athrow
      // 252: aload 23
      // 254: aload 27
      // 256: iload 21
      // 258: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22919 ]
      // 25b: lload 2
      // 25c: invokedynamic $ (IJJ)Ljava/lang/Integer; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 261: invokedynamic apply ()Ljava/util/function/BiFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, java/lang/Integer.sum (II)I, (Ljava/lang/Integer;Ljava/lang/Integer;)Ljava/lang/Integer; ]
      // 266: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22920 ]
      // 269: lload 2
      // 26a: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26f: pop
      // 270: goto 277
      // 273: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 276: athrow
      // 277: iload 22
      // 279: ifeq 2a0
      // 27c: aload 24
      // 27e: aload 27
      // 280: bipush 1
      // 281: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22921 ]
      // 284: lload 2
      // 285: invokedynamic $ (IJJ)Ljava/lang/Integer; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28a: invokedynamic apply ()Ljava/util/function/BiFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, java/lang/Integer.sum (II)I, (Ljava/lang/Integer;Ljava/lang/Integer;)Ljava/lang/Integer; ]
      // 28f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22922 ]
      // 292: lload 2
      // 293: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 298: pop
      // 299: goto 2a0
      // 29c: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 29f: athrow
      // 2a0: iinc 26 1
      // 2a3: aload 13
      // 2a5: ifnull 208
      // 2a8: lload 2
      // 2a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22923 ]
      // 2ac: lcmp
      // 2ad: ifgt 2d3
      // 2b0: iinc 25 1
      // 2b3: aload 13
      // 2b5: ifnull 1ef
      // 2b8: lload 2
      // 2b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22924 ]
      // 2bc: lcmp
      // 2bd: ifge 2d0
      // 2c0: iinc 19 1
      // 2c3: aload 13
      // 2c5: ifnull 158
      // 2c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22925 ]
      // 2cb: lload 2
      // 2cc: lcmp
      // 2cd: iflt 2d3
      // 2d0: aload 15
      // 2d2: monitorexit
      // 2d3: goto 2de
      // 2d6: astore 28
      // 2d8: aload 15
      // 2da: monitorexit
      // 2db: aload 28
      // 2dd: athrow
      // 2de: return
   }

   private void _Z/* $VF was: 9Z*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast net/minecraft/class_1923
      // 007: astore 2
      // 008: dup
      // 009: bipush 0
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 3
      // 012: pop
      // 013: getstatic dev/krypton/5F.b J
      // 016: lload 3
      // 017: lxor
      // 018: lstore 3
      // 019: lload 3
      // 01a: dup2
      // 01b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22926 ]
      // 01e: lxor
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22927 ]
      // 022: land
      // 023: dup2
      // 024: bipush 32
      // 026: lushr
      // 027: l2i
      // 028: istore 5
      // 02a: dup2
      // 02b: bipush 32
      // 02d: lshl
      // 02e: bipush 48
      // 030: lushr
      // 031: l2i
      // 032: istore 6
      // 034: dup2
      // 035: bipush 48
      // 037: lshl
      // 038: bipush 48
      // 03a: lushr
      // 03b: l2i
      // 03c: istore 7
      // 03e: pop2
      // 03f: pop2
      // 040: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 043: astore 8
      // 045: aload 0
      // 046: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22928 ]
      // 049: lload 3
      // 04a: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: dup
      // 050: astore 9
      // 052: monitorenter
      // 053: aload 0
      // 054: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22929 ]
      // 057: lload 3
      // 058: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/util/concurrent/ConcurrentHashMap; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: aload 2
      // 05e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22930 ]
      // 061: lload 3
      // 062: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: checkcast dev/krypton/08
      // 06a: astore 10
      // 06c: aload 0
      // 06d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22931 ]
      // 070: lload 3
      // 071: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: aload 2
      // 077: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22932 ]
      // 07a: lload 3
      // 07b: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: aload 8
      // 082: ifnonnull 0a9
      // 085: pop
      // 086: aload 10
      // 088: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22933 ]
      // 08b: lload 3
      // 08c: lcmp
      // 08d: iflt 0a0
      // 090: ifnonnull 09e
      // 093: goto 09a
      // 096: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 099: athrow
      // 09a: aload 9
      // 09c: monitorexit
      // 09d: return
      // 09e: aload 10
      // 0a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22934 ]
      // 0a3: lload 3
      // 0a4: invokedynamic g (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: istore 11
      // 0ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22935 ]
      // 0ae: lload 3
      // 0af: invokedynamic T (JJ)[Ldev/krypton/3K; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: astore 12
      // 0b6: aload 12
      // 0b8: arraylength
      // 0b9: istore 13
      // 0bb: bipush 0
      // 0bc: istore 14
      // 0be: iload 14
      // 0c0: iload 13
      // 0c2: if_icmpge 27e
      // 0c5: aload 12
      // 0c7: iload 14
      // 0c9: aaload
      // 0ca: astore 15
      // 0cc: aload 10
      // 0ce: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22936 ]
      // 0d1: lload 3
      // 0d2: invokedynamic g (Ljava/lang/Object;JJ)[I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: aload 8
      // 0d9: ifnonnull 288
      // 0dc: aload 15
      // 0de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22937 ]
      // 0e1: lload 3
      // 0e2: invokedynamic g (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: iaload
      // 0e8: istore 16
      // 0ea: aload 10
      // 0ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22938 ]
      // 0ef: lload 3
      // 0f0: invokedynamic g (Ljava/lang/Object;JJ)[Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: aload 15
      // 0f7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22939 ]
      // 0fa: lload 3
      // 0fb: invokedynamic g (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: baload
      // 101: istore 17
      // 103: iload 16
      // 105: aload 8
      // 107: ifnonnull 116
      // 10a: ifgt 11c
      // 10d: goto 114
      // 110: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 113: athrow
      // 114: iload 17
      // 116: ifne 11c
      // 119: goto 26e
      // 11c: aload 0
      // 11d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22940 ]
      // 120: lload 3
      // 121: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: aload 15
      // 128: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22941 ]
      // 12b: lload 3
      // 12c: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: checkcast java/util/Map
      // 134: astore 18
      // 136: aload 0
      // 137: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22942 ]
      // 13a: lload 3
      // 13b: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: aload 15
      // 142: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22943 ]
      // 145: lload 3
      // 146: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: checkcast java/util/Map
      // 14e: astore 19
      // 150: iload 11
      // 152: ineg
      // 153: istore 20
      // 155: iload 20
      // 157: iload 11
      // 159: if_icmpgt 26e
      // 15c: iload 11
      // 15e: aload 8
      // 160: ifnonnull 0c0
      // 163: ineg
      // 164: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22944 ]
      // 167: lload 3
      // 168: lcmp
      // 169: iflt 105
      // 16c: istore 21
      // 16e: iload 21
      // 170: iload 11
      // 172: if_icmpgt 25e
      // 175: new net/minecraft/class_1923
      // 178: dup
      // 179: aload 2
      // 17a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22945 ]
      // 17d: lload 3
      // 17e: invokedynamic Ý (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 183: iload 20
      // 185: iadd
      // 186: aload 2
      // 187: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22946 ]
      // 18a: lload 3
      // 18b: invokedynamic Ý (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 190: iload 21
      // 192: iadd
      // 193: invokespecial net/minecraft/class_1923.<init> (II)V
      // 196: aload 8
      // 198: ifnonnull 288
      // 19b: astore 22
      // 19d: iload 16
      // 19f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22947 ]
      // 1a2: lload 3
      // 1a3: lcmp
      // 1a4: ifle 206
      // 1a7: aload 8
      // 1a9: ifnonnull 206
      // 1ac: ifle 204
      // 1af: goto 1b6
      // 1b2: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1b5: athrow
      // 1b6: aload 0
      // 1b7: iload 5
      // 1b9: iload 6
      // 1bb: i2s
      // 1bc: aload 18
      // 1be: aload 22
      // 1c0: iload 16
      // 1c2: iload 7
      // 1c4: i2s
      // 1c5: bipush 6
      // 1c7: anewarray 142
      // 1ca: dup_x1
      // 1cb: swap
      // 1cc: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1cf: bipush 5
      // 1d0: swap
      // 1d1: aastore
      // 1d2: dup_x1
      // 1d3: swap
      // 1d4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1d7: bipush 4
      // 1d8: swap
      // 1d9: aastore
      // 1da: dup_x1
      // 1db: swap
      // 1dc: bipush 3
      // 1dd: swap
      // 1de: aastore
      // 1df: dup_x1
      // 1e0: swap
      // 1e1: bipush 2
      // 1e2: swap
      // 1e3: aastore
      // 1e4: dup_x1
      // 1e5: swap
      // 1e6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1e9: bipush 1
      // 1ea: swap
      // 1eb: aastore
      // 1ec: dup_x1
      // 1ed: swap
      // 1ee: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1f1: bipush 0
      // 1f2: swap
      // 1f3: aastore
      // 1f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22948 ]
      // 1f7: lload 3
      // 1f8: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fd: goto 204
      // 200: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 203: athrow
      // 204: iload 17
      // 206: ifeq 256
      // 209: aload 0
      // 20a: iload 5
      // 20c: iload 6
      // 20e: i2s
      // 20f: aload 19
      // 211: aload 22
      // 213: bipush 1
      // 214: iload 7
      // 216: i2s
      // 217: bipush 6
      // 219: anewarray 142
      // 21c: dup_x1
      // 21d: swap
      // 21e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 221: bipush 5
      // 222: swap
      // 223: aastore
      // 224: dup_x1
      // 225: swap
      // 226: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 229: bipush 4
      // 22a: swap
      // 22b: aastore
      // 22c: dup_x1
      // 22d: swap
      // 22e: bipush 3
      // 22f: swap
      // 230: aastore
      // 231: dup_x1
      // 232: swap
      // 233: bipush 2
      // 234: swap
      // 235: aastore
      // 236: dup_x1
      // 237: swap
      // 238: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 23b: bipush 1
      // 23c: swap
      // 23d: aastore
      // 23e: dup_x1
      // 23f: swap
      // 240: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 243: bipush 0
      // 244: swap
      // 245: aastore
      // 246: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22949 ]
      // 249: lload 3
      // 24a: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24f: goto 256
      // 252: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 255: athrow
      // 256: iinc 21 1
      // 259: aload 8
      // 25b: ifnull 16e
      // 25e: lload 3
      // 25f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22950 ]
      // 262: lcmp
      // 263: ifgt 289
      // 266: iinc 20 1
      // 269: aload 8
      // 26b: ifnull 155
      // 26e: iinc 14 1
      // 271: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22951 ]
      // 274: lload 3
      // 275: lcmp
      // 276: ifle 286
      // 279: aload 8
      // 27b: ifnull 0be
      // 27e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22952 ]
      // 281: lload 3
      // 282: lcmp
      // 283: iflt 289
      // 286: aload 9
      // 288: monitorexit
      // 289: goto 294
      // 28c: astore 23
      // 28e: aload 9
      // 290: monitorexit
      // 291: aload 23
      // 293: athrow
      // 294: return
   }

   private void _q/* $VF was: 7q*/(Object[] var1) {
      int var7 = (Integer)var1[1];
      Map var2 = (Map)var1[2];
      int var6 = (Integer)var1[4];
      class_1923 var3 = (class_1923)var1[3];
      int var4 = (Integer)var1[5];
      int var5 = (Integer)var1[0];
      long var8 = ((long)var5 << 32 | (long)var7 << 48 >>> 32 | (long)var4 << 48 >>> 48) ^ b;
      long var10 = (var8 ^ (long)Constants.cl<"c",22953>()) & (long)Constants.cl<"c",22954>();
      c<"g">(var2, var3, 5F::8, (long)Constants.cl<"c",22955>(), var8);
   }

   private boolean _/* $VF was: 7*/(Object[] param1) {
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
      // 004: checkcast dev/krypton/3K
      // 007: astore 5
      // 009: dup
      // 00a: bipush 0
      // 00b: aaload
      // 00c: checkcast net/minecraft/class_1923
      // 00f: astore 4
      // 011: dup
      // 012: bipush 2
      // 013: aaload
      // 014: checkcast java/lang/Long
      // 017: invokevirtual java/lang/Long.longValue ()J
      // 01a: lstore 2
      // 01b: pop
      // 01c: getstatic dev/krypton/5F.b J
      // 01f: lload 2
      // 020: lxor
      // 021: lstore 2
      // 022: lload 2
      // 023: dup2
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22956 ]
      // 027: lxor
      // 028: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22957 ]
      // 02b: land
      // 02c: lstore 6
      // 02e: pop2
      // 02f: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 032: astore 8
      // 034: aload 5
      // 036: aload 8
      // 038: ifnonnull 061
      // 03b: ifnull 070
      // 03e: goto 045
      // 041: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 044: athrow
      // 045: aload 0
      // 046: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22958 ]
      // 049: lload 2
      // 04a: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: aload 5
      // 051: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22959 ]
      // 054: lload 2
      // 055: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: goto 061
      // 05d: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 060: athrow
      // 061: checkcast java/util/concurrent/ConcurrentHashMap
      // 064: aload 4
      // 066: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22960 ]
      // 069: lload 2
      // 06a: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: ireturn
      // 070: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22961 ]
      // 073: lload 2
      // 074: invokedynamic T (JJ)[Ldev/krypton/3K; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: astore 9
      // 07b: aload 9
      // 07d: arraylength
      // 07e: istore 10
      // 080: bipush 0
      // 081: istore 11
      // 083: iload 11
      // 085: iload 10
      // 087: if_icmpge 119
      // 08a: aload 9
      // 08c: iload 11
      // 08e: aaload
      // 08f: astore 12
      // 091: aload 0
      // 092: lload 2
      // 093: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22962 ]
      // 096: lcmp
      // 097: ifgt 0f2
      // 09a: aload 8
      // 09c: ifnonnull 0f2
      // 09f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22963 ]
      // 0a2: lload 2
      // 0a3: invokedynamic Ý (Ljava/lang/Object;JJ)[Ldev/krypton/4j; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: aload 12
      // 0aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22964 ]
      // 0ad: lload 2
      // 0ae: invokedynamic g (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: aaload
      // 0b4: lload 6
      // 0b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22965 ]
      // 0b9: lload 2
      // 0ba: invokedynamic g (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: aload 8
      // 0c1: ifnonnull 11a
      // 0c4: goto 0cb
      // 0c7: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ca: athrow
      // 0cb: ifne 0dd
      // 0ce: goto 0d5
      // 0d1: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d4: athrow
      // 0d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22966 ]
      // 0d8: lload 2
      // 0d9: lcmp
      // 0da: ifgt 111
      // 0dd: aload 0
      // 0de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22967 ]
      // 0e1: lload 2
      // 0e2: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: aload 12
      // 0e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22968 ]
      // 0ec: lload 2
      // 0ed: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: checkcast java/util/concurrent/ConcurrentHashMap
      // 0f5: aload 4
      // 0f7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22969 ]
      // 0fa: lload 2
      // 0fb: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: aload 8
      // 102: ifnonnull 110
      // 105: ifeq 111
      // 108: goto 10f
      // 10b: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 10e: athrow
      // 10f: bipush 1
      // 110: ireturn
      // 111: iinc 11 1
      // 114: aload 8
      // 116: ifnull 083
      // 119: bipush 0
      // 11a: ireturn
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
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/util/Map
      // 007: astore 7
      // 009: dup
      // 00a: bipush 2
      // 00b: aaload
      // 00c: checkcast net/minecraft/class_1923
      // 00f: astore 4
      // 011: dup
      // 012: bipush 4
      // 013: aaload
      // 014: checkcast java/lang/Integer
      // 017: invokevirtual java/lang/Integer.intValue ()I
      // 01a: istore 6
      // 01c: dup
      // 01d: bipush 3
      // 01e: aaload
      // 01f: checkcast java/lang/Integer
      // 022: invokevirtual java/lang/Integer.intValue ()I
      // 025: istore 5
      // 027: dup
      // 028: bipush 0
      // 029: aaload
      // 02a: checkcast java/lang/Long
      // 02d: invokevirtual java/lang/Long.longValue ()J
      // 030: lstore 2
      // 031: pop
      // 032: getstatic dev/krypton/5F.b J
      // 035: lload 2
      // 036: lxor
      // 037: lstore 2
      // 038: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 03b: astore 8
      // 03d: iload 6
      // 03f: ineg
      // 040: istore 9
      // 042: iload 9
      // 044: iload 6
      // 046: if_icmpgt 118
      // 049: iload 6
      // 04b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22970 ]
      // 04e: lload 2
      // 04f: lcmp
      // 050: ifle 059
      // 053: aload 8
      // 055: ifnonnull 119
      // 058: ineg
      // 059: istore 10
      // 05b: iload 10
      // 05d: iload 6
      // 05f: if_icmpgt 108
      // 062: iload 9
      // 064: aload 8
      // 066: ifnonnull 044
      // 069: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22971 ]
      // 06c: lload 2
      // 06d: lcmp
      // 06e: ifle 04b
      // 071: aload 8
      // 073: ifnonnull 082
      // 076: ifne 088
      // 079: goto 080
      // 07c: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 07f: athrow
      // 080: iload 10
      // 082: ifne 088
      // 085: goto 100
      // 088: aload 7
      // 08a: new net/minecraft/class_1923
      // 08d: dup
      // 08e: aload 4
      // 090: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22972 ]
      // 093: lload 2
      // 094: invokedynamic Ý (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: iload 9
      // 09b: iadd
      // 09c: aload 4
      // 09e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22973 ]
      // 0a1: lload 2
      // 0a2: invokedynamic Ý (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: iload 10
      // 0a9: iadd
      // 0aa: invokespecial net/minecraft/class_1923.<init> (II)V
      // 0ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22974 ]
      // 0b0: lload 2
      // 0b1: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: checkcast java/lang/Integer
      // 0b9: astore 11
      // 0bb: aload 8
      // 0bd: lload 2
      // 0be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22975 ]
      // 0c1: lcmp
      // 0c2: ifge 105
      // 0c5: ifnonnull 103
      // 0c8: aload 11
      // 0ca: ifnull 100
      // 0cd: goto 0d4
      // 0d0: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d3: athrow
      // 0d4: aload 11
      // 0d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22976 ]
      // 0d9: lload 2
      // 0da: invokedynamic g (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: aload 8
      // 0e1: ifnonnull 0ff
      // 0e4: goto 0eb
      // 0e7: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ea: athrow
      // 0eb: iload 5
      // 0ed: if_icmple 100
      // 0f0: goto 0f7
      // 0f3: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0f6: athrow
      // 0f7: bipush 0
      // 0f8: goto 0ff
      // 0fb: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0fe: athrow
      // 0ff: ireturn
      // 100: iinc 10 1
      // 103: aload 8
      // 105: ifnull 05b
      // 108: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22977 ]
      // 10b: lload 2
      // 10c: lcmp
      // 10d: ifle 118
      // 110: iinc 9 1
      // 113: aload 8
      // 115: ifnull 042
      // 118: bipush 1
      // 119: ireturn
   }

   private void _r/* $VF was: 2r*/(Object[] param1) {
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
      // 00c: getstatic dev/krypton/5F.b J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22978 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22979 ]
      // 01b: land
      // 01c: lstore 4
      // 01e: dup2
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22980 ]
      // 022: lxor
      // 023: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22981 ]
      // 026: land
      // 027: lstore 6
      // 029: dup2
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22982 ]
      // 02d: lxor
      // 02e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22983 ]
      // 031: land
      // 032: lstore 8
      // 034: dup2
      // 035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22984 ]
      // 038: lxor
      // 039: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22985 ]
      // 03c: land
      // 03d: lstore 10
      // 03f: dup2
      // 040: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22986 ]
      // 043: lxor
      // 044: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22987 ]
      // 047: land
      // 048: lstore 12
      // 04a: pop2
      // 04b: aload 0
      // 04c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22988 ]
      // 04f: lload 2
      // 050: invokedynamic Ý (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: lload 12
      // 057: bipush 1
      // 058: anewarray 142
      // 05b: dup_x2
      // 05c: dup_x2
      // 05d: pop
      // 05e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 061: bipush 0
      // 062: swap
      // 063: aastore
      // 064: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22989 ]
      // 067: lload 2
      // 068: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: istore 15
      // 06f: aload 0
      // 070: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22990 ]
      // 073: lload 2
      // 074: invokedynamic Ý (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: lload 8
      // 07b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22991 ]
      // 07e: lload 2
      // 07f: invokedynamic g (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: istore 16
      // 086: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 089: aload 0
      // 08a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22992 ]
      // 08d: lload 2
      // 08e: invokedynamic Ý (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: lload 12
      // 095: bipush 1
      // 096: anewarray 142
      // 099: dup_x2
      // 09a: dup_x2
      // 09b: pop
      // 09c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 09f: bipush 0
      // 0a0: swap
      // 0a1: aastore
      // 0a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22993 ]
      // 0a5: lload 2
      // 0a6: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: istore 17
      // 0ad: astore 14
      // 0af: aload 0
      // 0b0: getstatic dev/krypton/5F.j J
      // 0b3: lload 4
      // 0b5: bipush 2
      // 0b6: anewarray 142
      // 0b9: dup_x2
      // 0ba: dup_x2
      // 0bb: pop
      // 0bc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0bf: bipush 1
      // 0c0: swap
      // 0c1: aastore
      // 0c2: dup_x2
      // 0c3: dup_x2
      // 0c4: pop
      // 0c5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c8: bipush 0
      // 0c9: swap
      // 0ca: aastore
      // 0cb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22994 ]
      // 0ce: lload 2
      // 0cf: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: l2i
      // 0d5: istore 18
      // 0d7: new java/util/ArrayList
      // 0da: dup
      // 0db: invokespecial java/util/ArrayList.<init> ()V
      // 0de: astore 19
      // 0e0: aload 0
      // 0e1: aload 14
      // 0e3: ifnonnull 253
      // 0e6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22995 ]
      // 0e9: lload 2
      // 0ea: invokedynamic Ý (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: lload 8
      // 0f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22996 ]
      // 0f4: lload 2
      // 0f5: invokedynamic g (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: ifeq 24b
      // 0fd: goto 104
      // 100: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 103: athrow
      // 104: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22997 ]
      // 107: lload 2
      // 108: invokedynamic T (JJ)[Ldev/krypton/3K; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: astore 20
      // 10f: aload 20
      // 111: arraylength
      // 112: istore 21
      // 114: bipush 0
      // 115: istore 22
      // 117: iload 22
      // 119: iload 21
      // 11b: if_icmpge 23e
      // 11e: aload 20
      // 120: iload 22
      // 122: aaload
      // 123: astore 23
      // 125: aload 14
      // 127: ifnonnull 30a
      // 12a: aload 0
      // 12b: aload 14
      // 12d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22998 ]
      // 130: lload 2
      // 131: lcmp
      // 132: ifle 1ce
      // 135: ifnonnull 171
      // 138: goto 13f
      // 13b: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 13e: athrow
      // 13f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22999 ]
      // 142: lload 2
      // 143: invokedynamic Ý (Ljava/lang/Object;JJ)[Ldev/krypton/4j; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: aload 23
      // 14a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23000 ]
      // 14d: lload 2
      // 14e: invokedynamic g (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: aaload
      // 154: lload 8
      // 156: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23001 ]
      // 159: lload 2
      // 15a: invokedynamic g (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15f: ifne 170
      // 162: goto 169
      // 165: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 168: athrow
      // 169: goto 236
      // 16c: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 16f: athrow
      // 170: aload 0
      // 171: aload 0
      // 172: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23002 ]
      // 175: lload 2
      // 176: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: aload 23
      // 17d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23003 ]
      // 180: lload 2
      // 181: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 186: checkcast java/util/Map
      // 189: lload 10
      // 18b: aload 23
      // 18d: iload 15
      // 18f: iload 16
      // 191: iload 17
      // 193: iload 18
      // 195: bipush 7
      // 197: anewarray 142
      // 19a: dup_x1
      // 19b: swap
      // 19c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 19f: bipush 6
      // 1a1: swap
      // 1a2: aastore
      // 1a3: dup_x1
      // 1a4: swap
      // 1a5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1a8: bipush 5
      // 1a9: swap
      // 1aa: aastore
      // 1ab: dup_x1
      // 1ac: swap
      // 1ad: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1b0: bipush 4
      // 1b1: swap
      // 1b2: aastore
      // 1b3: dup_x1
      // 1b4: swap
      // 1b5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1b8: bipush 3
      // 1b9: swap
      // 1ba: aastore
      // 1bb: dup_x1
      // 1bc: swap
      // 1bd: bipush 2
      // 1be: swap
      // 1bf: aastore
      // 1c0: dup_x2
      // 1c1: dup_x2
      // 1c2: pop
      // 1c3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1c6: bipush 1
      // 1c7: swap
      // 1c8: aastore
      // 1c9: dup_x1
      // 1ca: swap
      // 1cb: bipush 0
      // 1cc: swap
      // 1cd: aastore
      // 1ce: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23004 ]
      // 1d1: lload 2
      // 1d2: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d7: astore 24
      // 1d9: aload 24
      // 1db: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23005 ]
      // 1de: lload 2
      // 1df: invokedynamic g (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e4: aload 14
      // 1e6: ifnonnull 235
      // 1e9: ifeq 1fb
      // 1ec: goto 1f3
      // 1ef: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1f2: athrow
      // 1f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23006 ]
      // 1f6: lload 2
      // 1f7: lcmp
      // 1f8: ifgt 236
      // 1fb: aload 19
      // 1fd: new dev/krypton/0q
      // 200: dup
      // 201: aload 24
      // 203: aload 0
      // 204: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23007 ]
      // 207: lload 2
      // 208: invokedynamic Ý (Ljava/lang/Object;JJ)[Ldev/krypton/4T; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20d: aload 23
      // 20f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23008 ]
      // 212: lload 2
      // 213: invokedynamic g (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 218: aaload
      // 219: aload 23
      // 21b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23009 ]
      // 21e: lload 2
      // 21f: invokedynamic g (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 224: i2d
      // 225: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1911 ]
      // 228: dmul
      // 229: invokespecial dev/krypton/0q.<init> (Ljava/util/Set;Ldev/krypton/4T;D)V
      // 22c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23010 ]
      // 22f: lload 2
      // 230: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 235: pop
      // 236: iinc 22 1
      // 239: aload 14
      // 23b: ifnull 117
      // 23e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23011 ]
      // 241: lload 2
      // 242: lcmp
      // 243: iflt 30a
      // 246: aload 14
      // 248: ifnull 2fe
      // 24b: aload 0
      // 24c: goto 253
      // 24f: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 252: athrow
      // 253: aload 0
      // 254: lload 6
      // 256: bipush 1
      // 257: anewarray 142
      // 25a: dup_x2
      // 25b: dup_x2
      // 25c: pop
      // 25d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 260: bipush 0
      // 261: swap
      // 262: aastore
      // 263: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23012 ]
      // 266: lload 2
      // 267: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26c: lload 10
      // 26e: aconst_null
      // 26f: iload 15
      // 271: iload 16
      // 273: iload 17
      // 275: iload 18
      // 277: bipush 7
      // 279: anewarray 142
      // 27c: dup_x1
      // 27d: swap
      // 27e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 281: bipush 6
      // 283: swap
      // 284: aastore
      // 285: dup_x1
      // 286: swap
      // 287: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 28a: bipush 5
      // 28b: swap
      // 28c: aastore
      // 28d: dup_x1
      // 28e: swap
      // 28f: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 292: bipush 4
      // 293: swap
      // 294: aastore
      // 295: dup_x1
      // 296: swap
      // 297: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 29a: bipush 3
      // 29b: swap
      // 29c: aastore
      // 29d: dup_x1
      // 29e: swap
      // 29f: bipush 2
      // 2a0: swap
      // 2a1: aastore
      // 2a2: dup_x2
      // 2a3: dup_x2
      // 2a4: pop
      // 2a5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2a8: bipush 1
      // 2a9: swap
      // 2aa: aastore
      // 2ab: dup_x1
      // 2ac: swap
      // 2ad: bipush 0
      // 2ae: swap
      // 2af: aastore
      // 2b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23013 ]
      // 2b3: lload 2
      // 2b4: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b9: astore 20
      // 2bb: aload 14
      // 2bd: ifnonnull 30a
      // 2c0: aload 20
      // 2c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23014 ]
      // 2c5: lload 2
      // 2c6: invokedynamic g (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cb: ifne 2fe
      // 2ce: goto 2d5
      // 2d1: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2d4: athrow
      // 2d5: aload 19
      // 2d7: new dev/krypton/0q
      // 2da: dup
      // 2db: aload 20
      // 2dd: aload 0
      // 2de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23015 ]
      // 2e1: lload 2
      // 2e2: invokedynamic Ý (Ljava/lang/Object;JJ)Ldev/krypton/4T; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e7: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1912 ]
      // 2ea: invokespecial dev/krypton/0q.<init> (Ljava/util/Set;Ldev/krypton/4T;D)V
      // 2ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23016 ]
      // 2f0: lload 2
      // 2f1: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f6: pop
      // 2f7: goto 2fe
      // 2fa: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2fd: athrow
      // 2fe: aload 0
      // 2ff: aload 19
      // 301: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23017 ]
      // 304: lload 2
      // 305: invokedynamic e (Ljava/lang/Object;Ljava/util/List;JJ)V bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30a: return
   }

   private Map _/* $VF was: 4*/(Object[] param1) {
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
      // 00c: getstatic dev/krypton/5F.b J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23018 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23019 ]
      // 01b: land
      // 01c: lstore 4
      // 01e: pop2
      // 01f: new java/util/HashMap
      // 022: dup
      // 023: invokespecial java/util/HashMap.<init> ()V
      // 026: astore 7
      // 028: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23020 ]
      // 02e: lload 2
      // 02f: invokedynamic T (JJ)[Ldev/krypton/3K; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: astore 8
      // 036: aload 8
      // 038: arraylength
      // 039: istore 9
      // 03b: bipush 0
      // 03c: istore 10
      // 03e: astore 6
      // 040: iload 10
      // 042: iload 9
      // 044: if_icmpge 125
      // 047: aload 8
      // 049: iload 10
      // 04b: aaload
      // 04c: astore 11
      // 04e: aload 0
      // 04f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23021 ]
      // 052: lload 2
      // 053: invokedynamic Ý (Ljava/lang/Object;JJ)[Ldev/krypton/4j; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: aload 6
      // 05a: ifnonnull 09a
      // 05d: aload 11
      // 05f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23022 ]
      // 062: lload 2
      // 063: invokedynamic g (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: aaload
      // 069: lload 4
      // 06b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23023 ]
      // 06e: lload 2
      // 06f: invokedynamic g (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: ifne 085
      // 077: goto 07e
      // 07a: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 07d: athrow
      // 07e: goto 11d
      // 081: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 084: athrow
      // 085: aload 0
      // 086: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23024 ]
      // 089: lload 2
      // 08a: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: aload 11
      // 091: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23025 ]
      // 094: lload 2
      // 095: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: checkcast java/util/concurrent/ConcurrentHashMap
      // 09d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23026 ]
      // 0a0: lload 2
      // 0a1: invokedynamic g (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23027 ]
      // 0a9: lload 2
      // 0aa: invokedynamic g (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: astore 12
      // 0b1: aload 12
      // 0b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23028 ]
      // 0b6: lload 2
      // 0b7: invokedynamic g (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: ifeq 11d
      // 0bf: aload 12
      // 0c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23029 ]
      // 0c4: lload 2
      // 0c5: invokedynamic g (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: checkcast java/util/Map$Entry
      // 0cd: astore 13
      // 0cf: aload 6
      // 0d1: lload 2
      // 0d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23030 ]
      // 0d5: lcmp
      // 0d6: ifge 122
      // 0d9: ifnonnull 120
      // 0dc: aload 7
      // 0de: aload 13
      // 0e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23031 ]
      // 0e3: lload 2
      // 0e4: invokedynamic g (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: checkcast net/minecraft/class_1923
      // 0ec: aload 13
      // 0ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23032 ]
      // 0f1: lload 2
      // 0f2: invokedynamic g (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: checkcast java/lang/Integer
      // 0fa: invokedynamic apply ()Ljava/util/function/BiFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, java/lang/Integer.sum (II)I, (Ljava/lang/Integer;Ljava/lang/Integer;)Ljava/lang/Integer; ]
      // 0ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23033 ]
      // 102: lload 2
      // 103: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: pop
      // 109: aload 6
      // 10b: ifnull 0b1
      // 10e: lload 2
      // 10f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23034 ]
      // 112: lcmp
      // 113: ifgt 0cf
      // 116: goto 11d
      // 119: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 11c: athrow
      // 11d: iinc 10 1
      // 120: aload 6
      // 122: ifnull 040
      // 125: aload 7
      // 127: areturn
   }

   private Set _/* $VF was: 7*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 3
      // 003: aaload
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 2
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast java/util/Map
      // 011: astore 9
      // 013: dup
      // 014: bipush 4
      // 015: aaload
      // 016: checkcast java/lang/Boolean
      // 019: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 01c: istore 4
      // 01e: dup
      // 01f: bipush 2
      // 020: aaload
      // 021: checkcast dev/krypton/3K
      // 024: astore 7
      // 026: dup
      // 027: bipush 5
      // 028: aaload
      // 029: checkcast java/lang/Integer
      // 02c: invokevirtual java/lang/Integer.intValue ()I
      // 02f: istore 3
      // 030: dup
      // 031: bipush 1
      // 032: aaload
      // 033: checkcast java/lang/Long
      // 036: invokevirtual java/lang/Long.longValue ()J
      // 039: lstore 5
      // 03b: dup
      // 03c: bipush 6
      // 03e: aaload
      // 03f: checkcast java/lang/Integer
      // 042: invokevirtual java/lang/Integer.intValue ()I
      // 045: istore 8
      // 047: pop
      // 048: getstatic dev/krypton/5F.b J
      // 04b: lload 5
      // 04d: lxor
      // 04e: lstore 5
      // 050: lload 5
      // 052: dup2
      // 053: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23035 ]
      // 056: lxor
      // 057: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23036 ]
      // 05a: land
      // 05b: lstore 10
      // 05d: dup2
      // 05e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23037 ]
      // 061: lxor
      // 062: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23038 ]
      // 065: land
      // 066: lstore 12
      // 068: dup2
      // 069: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23039 ]
      // 06c: lxor
      // 06d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23040 ]
      // 070: land
      // 071: lstore 14
      // 073: pop2
      // 074: new java/util/HashSet
      // 077: dup
      // 078: invokespecial java/util/HashSet.<init> ()V
      // 07b: astore 17
      // 07d: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 080: aload 9
      // 082: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23041 ]
      // 085: lload 5
      // 087: invokedynamic g (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23042 ]
      // 08f: lload 5
      // 091: invokedynamic g (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: astore 18
      // 098: astore 16
      // 09a: aload 18
      // 09c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23043 ]
      // 09f: lload 5
      // 0a1: invokedynamic g (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: ifeq 184
      // 0a9: aload 18
      // 0ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23044 ]
      // 0ae: lload 5
      // 0b0: invokedynamic g (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: checkcast java/util/Map$Entry
      // 0b8: astore 19
      // 0ba: aload 16
      // 0bc: ifnonnull 1e4
      // 0bf: aload 0
      // 0c0: aload 9
      // 0c2: aload 19
      // 0c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23045 ]
      // 0c7: lload 5
      // 0c9: invokedynamic g (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: checkcast net/minecraft/class_1923
      // 0d1: aload 19
      // 0d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23046 ]
      // 0d6: lload 5
      // 0d8: invokedynamic g (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: checkcast java/lang/Integer
      // 0e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23047 ]
      // 0e3: lload 5
      // 0e5: invokedynamic g (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: aload 7
      // 0ec: iload 2
      // 0ed: iload 4
      // 0ef: lload 12
      // 0f1: iload 3
      // 0f2: iload 8
      // 0f4: bipush 9
      // 0f6: anewarray 142
      // 0f9: dup_x1
      // 0fa: swap
      // 0fb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0fe: bipush 8
      // 100: swap
      // 101: aastore
      // 102: dup_x1
      // 103: swap
      // 104: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 107: bipush 7
      // 109: swap
      // 10a: aastore
      // 10b: dup_x2
      // 10c: dup_x2
      // 10d: pop
      // 10e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 111: bipush 6
      // 113: swap
      // 114: aastore
      // 115: dup_x1
      // 116: swap
      // 117: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 11a: bipush 5
      // 11b: swap
      // 11c: aastore
      // 11d: dup_x1
      // 11e: swap
      // 11f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 122: bipush 4
      // 123: swap
      // 124: aastore
      // 125: dup_x1
      // 126: swap
      // 127: bipush 3
      // 128: swap
      // 129: aastore
      // 12a: dup_x1
      // 12b: swap
      // 12c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 12f: bipush 2
      // 130: swap
      // 131: aastore
      // 132: dup_x1
      // 133: swap
      // 134: bipush 1
      // 135: swap
      // 136: aastore
      // 137: dup_x1
      // 138: swap
      // 139: bipush 0
      // 13a: swap
      // 13b: aastore
      // 13c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23048 ]
      // 13f: lload 5
      // 141: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: aload 16
      // 148: ifnonnull 17e
      // 14b: goto 152
      // 14e: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 151: athrow
      // 152: ifeq 17f
      // 155: goto 15c
      // 158: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 15b: athrow
      // 15c: aload 17
      // 15e: aload 19
      // 160: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23049 ]
      // 163: lload 5
      // 165: invokedynamic g (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16a: checkcast net/minecraft/class_1923
      // 16d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23050 ]
      // 170: lload 5
      // 172: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: goto 17e
      // 17a: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 17d: athrow
      // 17e: pop
      // 17f: aload 16
      // 181: ifnull 09a
      // 184: lload 5
      // 186: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23051 ]
      // 189: lcmp
      // 18a: ifge 1e4
      // 18d: aload 0
      // 18e: aload 16
      // 190: lload 5
      // 192: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23052 ]
      // 195: lcmp
      // 196: ifge 1da
      // 199: ifnonnull 1c4
      // 19c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23053 ]
      // 19f: lload 5
      // 1a1: invokedynamic Ý (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: lload 10
      // 1a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23054 ]
      // 1ab: lload 5
      // 1ad: invokedynamic g (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b2: ifeq 1e4
      // 1b5: goto 1bc
      // 1b8: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1bb: athrow
      // 1bc: aload 0
      // 1bd: goto 1c4
      // 1c0: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1c3: athrow
      // 1c4: aload 17
      // 1c6: lload 14
      // 1c8: bipush 2
      // 1c9: anewarray 142
      // 1cc: dup_x2
      // 1cd: dup_x2
      // 1ce: pop
      // 1cf: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1d2: bipush 1
      // 1d3: swap
      // 1d4: aastore
      // 1d5: dup_x1
      // 1d6: swap
      // 1d7: bipush 0
      // 1d8: swap
      // 1d9: aastore
      // 1da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23055 ]
      // 1dd: lload 5
      // 1df: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e4: aload 17
      // 1e6: areturn
   }

   private boolean _z/* $VF was: 9z*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast net/minecraft/class_1923
      // 007: astore 4
      // 009: dup
      // 00a: bipush 2
      // 00b: aaload
      // 00c: checkcast java/lang/Integer
      // 00f: invokevirtual java/lang/Integer.intValue ()I
      // 012: istore 6
      // 014: dup
      // 015: bipush 6
      // 017: aaload
      // 018: checkcast java/lang/Long
      // 01b: invokevirtual java/lang/Long.longValue ()J
      // 01e: lstore 7
      // 020: dup
      // 021: bipush 4
      // 022: aaload
      // 023: checkcast java/lang/Integer
      // 026: invokevirtual java/lang/Integer.intValue ()I
      // 029: istore 5
      // 02b: dup
      // 02c: bipush 7
      // 02e: aaload
      // 02f: checkcast java/lang/Integer
      // 032: invokevirtual java/lang/Integer.intValue ()I
      // 035: istore 11
      // 037: dup
      // 038: bipush 5
      // 039: aaload
      // 03a: checkcast java/lang/Boolean
      // 03d: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 040: istore 10
      // 042: dup
      // 043: bipush 3
      // 044: aaload
      // 045: checkcast dev/krypton/3K
      // 048: astore 2
      // 049: dup
      // 04a: bipush 0
      // 04b: aaload
      // 04c: checkcast java/util/Map
      // 04f: astore 3
      // 050: dup
      // 051: bipush 8
      // 053: aaload
      // 054: checkcast java/lang/Integer
      // 057: invokevirtual java/lang/Integer.intValue ()I
      // 05a: istore 9
      // 05c: pop
      // 05d: getstatic dev/krypton/5F.b J
      // 060: lload 7
      // 062: lxor
      // 063: lstore 7
      // 065: lload 7
      // 067: dup2
      // 068: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23056 ]
      // 06b: lxor
      // 06c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23057 ]
      // 06f: land
      // 070: lstore 12
      // 072: dup2
      // 073: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23058 ]
      // 076: lxor
      // 077: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23059 ]
      // 07a: land
      // 07b: lstore 14
      // 07d: pop2
      // 07e: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 081: astore 16
      // 083: iload 6
      // 085: aload 16
      // 087: ifnonnull 0d8
      // 08a: iload 5
      // 08c: if_icmpge 09c
      // 08f: goto 096
      // 092: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 095: athrow
      // 096: bipush 0
      // 097: ireturn
      // 098: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 09b: athrow
      // 09c: aload 0
      // 09d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23060 ]
      // 0a0: lload 7
      // 0a2: lcmp
      // 0a3: iflt 0e2
      // 0a6: aload 16
      // 0a8: ifnonnull 0e2
      // 0ab: aload 4
      // 0ad: aload 2
      // 0ae: lload 14
      // 0b0: bipush 3
      // 0b1: anewarray 142
      // 0b4: dup_x2
      // 0b5: dup_x2
      // 0b6: pop
      // 0b7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ba: bipush 2
      // 0bb: swap
      // 0bc: aastore
      // 0bd: dup_x1
      // 0be: swap
      // 0bf: bipush 1
      // 0c0: swap
      // 0c1: aastore
      // 0c2: dup_x1
      // 0c3: swap
      // 0c4: bipush 0
      // 0c5: swap
      // 0c6: aastore
      // 0c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23061 ]
      // 0ca: lload 7
      // 0cc: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: goto 0d8
      // 0d4: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d7: athrow
      // 0d8: ifeq 0e1
      // 0db: bipush 0
      // 0dc: ireturn
      // 0dd: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0e0: athrow
      // 0e1: aload 0
      // 0e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23062 ]
      // 0e5: lload 7
      // 0e7: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23063 ]
      // 0ef: lload 7
      // 0f1: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: aload 4
      // 0f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23064 ]
      // 0fb: lload 7
      // 0fd: invokedynamic Ý (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: aload 4
      // 104: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23065 ]
      // 107: lload 7
      // 109: invokedynamic Ý (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23066 ]
      // 111: lload 7
      // 113: invokedynamic g (Ljava/lang/Object;IIJJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: aload 16
      // 11a: ifnonnull 12e
      // 11d: ifne 12d
      // 120: goto 127
      // 123: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 126: athrow
      // 127: bipush 0
      // 128: ireturn
      // 129: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 12c: athrow
      // 12d: bipush 0
      // 12e: istore 17
      // 130: bipush -1
      // 131: istore 18
      // 133: iload 18
      // 135: bipush 1
      // 136: if_icmpgt 1e9
      // 139: bipush -1
      // 13a: lload 7
      // 13c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23067 ]
      // 13f: lcmp
      // 140: ifge 1f4
      // 143: aload 16
      // 145: ifnonnull 1f4
      // 148: istore 19
      // 14a: iload 19
      // 14c: bipush 1
      // 14d: if_icmpgt 1d8
      // 150: iload 18
      // 152: aload 16
      // 154: ifnonnull 135
      // 157: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23068 ]
      // 15a: lload 7
      // 15c: lcmp
      // 15d: iflt 13a
      // 160: aload 16
      // 162: ifnonnull 1ca
      // 165: ifne 190
      // 168: goto 16f
      // 16b: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 16e: athrow
      // 16f: iload 19
      // 171: aload 16
      // 173: ifnonnull 1ca
      // 176: goto 17d
      // 179: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 17c: athrow
      // 17d: ifne 190
      // 180: goto 187
      // 183: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 186: athrow
      // 187: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23069 ]
      // 18a: lload 7
      // 18c: lcmp
      // 18d: ifgt 1d0
      // 190: aload 0
      // 191: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23070 ]
      // 194: lload 7
      // 196: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19b: new net/minecraft/class_1923
      // 19e: dup
      // 19f: aload 4
      // 1a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23071 ]
      // 1a4: lload 7
      // 1a6: invokedynamic Ý (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ab: iload 18
      // 1ad: iadd
      // 1ae: aload 4
      // 1b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23072 ]
      // 1b3: lload 7
      // 1b5: invokedynamic Ý (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ba: iload 19
      // 1bc: iadd
      // 1bd: invokespecial net/minecraft/class_1923.<init> (II)V
      // 1c0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23073 ]
      // 1c3: lload 7
      // 1c5: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ca: ifeq 1d0
      // 1cd: iinc 17 1
      // 1d0: iinc 19 1
      // 1d3: aload 16
      // 1d5: ifnull 14a
      // 1d8: lload 7
      // 1da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23074 ]
      // 1dd: lcmp
      // 1de: ifgt 1f2
      // 1e1: iinc 18 1
      // 1e4: aload 16
      // 1e6: ifnull 133
      // 1e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23075 ]
      // 1ec: lload 7
      // 1ee: lcmp
      // 1ef: iflt 276
      // 1f2: iload 17
      // 1f4: aload 16
      // 1f6: lload 7
      // 1f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23076 ]
      // 1fb: lcmp
      // 1fc: ifgt 218
      // 1ff: ifnonnull 216
      // 202: iload 9
      // 204: if_icmpge 214
      // 207: goto 20e
      // 20a: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 20d: athrow
      // 20e: bipush 0
      // 20f: ireturn
      // 210: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 213: athrow
      // 214: iload 10
      // 216: aload 16
      // 218: ifnonnull 277
      // 21b: ifeq 276
      // 21e: goto 225
      // 221: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 224: athrow
      // 225: aload 0
      // 226: lload 12
      // 228: aload 3
      // 229: aload 4
      // 22b: iload 6
      // 22d: iload 11
      // 22f: bipush 5
      // 230: anewarray 142
      // 233: dup_x1
      // 234: swap
      // 235: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 238: bipush 4
      // 239: swap
      // 23a: aastore
      // 23b: dup_x1
      // 23c: swap
      // 23d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 240: bipush 3
      // 241: swap
      // 242: aastore
      // 243: dup_x1
      // 244: swap
      // 245: bipush 2
      // 246: swap
      // 247: aastore
      // 248: dup_x1
      // 249: swap
      // 24a: bipush 1
      // 24b: swap
      // 24c: aastore
      // 24d: dup_x2
      // 24e: dup_x2
      // 24f: pop
      // 250: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 253: bipush 0
      // 254: swap
      // 255: aastore
      // 256: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23077 ]
      // 259: lload 7
      // 25b: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 260: aload 16
      // 262: ifnonnull 277
      // 265: goto 26c
      // 268: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 26b: athrow
      // 26c: ifeq 27a
      // 26f: goto 276
      // 272: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 275: athrow
      // 276: bipush 1
      // 277: goto 27b
      // 27a: bipush 0
      // 27b: ireturn
   }

   private void _S/* $VF was: 0S*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast java/util/Set
      // 011: astore 2
      // 012: pop
      // 013: getstatic dev/krypton/5F.b J
      // 016: lload 3
      // 017: lxor
      // 018: lstore 3
      // 019: lload 3
      // 01a: dup2
      // 01b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23078 ]
      // 01e: lxor
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23079 ]
      // 022: land
      // 023: lstore 5
      // 025: dup2
      // 026: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23080 ]
      // 029: lxor
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23081 ]
      // 02d: land
      // 02e: lstore 7
      // 030: pop2
      // 031: aload 0
      // 032: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23082 ]
      // 035: lload 3
      // 036: invokedynamic Ý (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: lload 7
      // 03d: bipush 1
      // 03e: anewarray 142
      // 041: dup_x2
      // 042: dup_x2
      // 043: pop
      // 044: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 047: bipush 0
      // 048: swap
      // 049: aastore
      // 04a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23083 ]
      // 04d: lload 3
      // 04e: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: istore 10
      // 055: new java/util/HashSet
      // 058: dup
      // 059: invokespecial java/util/HashSet.<init> ()V
      // 05c: astore 11
      // 05e: new java/util/HashSet
      // 061: dup
      // 062: invokespecial java/util/HashSet.<init> ()V
      // 065: astore 12
      // 067: new java/util/ArrayDeque
      // 06a: dup
      // 06b: invokespecial java/util/ArrayDeque.<init> ()V
      // 06e: astore 13
      // 070: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 073: new java/util/ArrayList
      // 076: dup
      // 077: invokespecial java/util/ArrayList.<init> ()V
      // 07a: astore 14
      // 07c: astore 9
      // 07e: aload 2
      // 07f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23084 ]
      // 082: lload 3
      // 083: invokedynamic g (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: astore 15
      // 08a: aload 15
      // 08c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23085 ]
      // 08f: lload 3
      // 090: invokedynamic g (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: ifeq 2a5
      // 098: aload 15
      // 09a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23086 ]
      // 09d: lload 3
      // 09e: invokedynamic g (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: goto 0aa
      // 0a6: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a9: athrow
      // 0aa: checkcast net/minecraft/class_1923
      // 0ad: astore 16
      // 0af: aload 9
      // 0b1: ifnonnull 0f8
      // 0b4: aload 11
      // 0b6: aload 9
      // 0b8: ifnonnull 2a6
      // 0bb: aload 16
      // 0bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23087 ]
      // 0c0: lload 3
      // 0c1: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23088 ]
      // 0c9: lload 3
      // 0ca: lcmp
      // 0cb: ifle 0f7
      // 0ce: ifne 0df
      // 0d1: goto 0d8
      // 0d4: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d7: athrow
      // 0d8: goto 08a
      // 0db: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0de: athrow
      // 0df: aload 14
      // 0e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23089 ]
      // 0e4: lload 3
      // 0e5: invokedynamic g (Ljava/lang/Object;JJ)V bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: aload 13
      // 0ec: aload 16
      // 0ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23090 ]
      // 0f1: lload 3
      // 0f2: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: pop
      // 0f8: bipush 0
      // 0f9: istore 17
      // 0fb: aload 13
      // 0fd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23091 ]
      // 100: lload 3
      // 101: invokedynamic g (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: ifne 272
      // 109: aload 13
      // 10b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23092 ]
      // 10e: lload 3
      // 10f: invokedynamic g (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: aload 9
      // 116: ifnonnull 0aa
      // 119: checkcast net/minecraft/class_1923
      // 11c: astore 18
      // 11e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23093 ]
      // 121: lload 3
      // 122: lcmp
      // 123: ifle 141
      // 126: lload 3
      // 127: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23094 ]
      // 12a: lcmp
      // 12b: ifgt 2b2
      // 12e: aload 14
      // 130: aload 18
      // 132: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23095 ]
      // 135: lload 3
      // 136: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: aload 9
      // 13d: ifnonnull 191
      // 140: pop
      // 141: iload 17
      // 143: ifne 190
      // 146: goto 14d
      // 149: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 14c: athrow
      // 14d: aload 0
      // 14e: aload 18
      // 150: lload 5
      // 152: iload 10
      // 154: bipush 3
      // 155: anewarray 142
      // 158: dup_x1
      // 159: swap
      // 15a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 15d: bipush 2
      // 15e: swap
      // 15f: aastore
      // 160: dup_x2
      // 161: dup_x2
      // 162: pop
      // 163: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 166: bipush 1
      // 167: swap
      // 168: aastore
      // 169: dup_x1
      // 16a: swap
      // 16b: bipush 0
      // 16c: swap
      // 16d: aastore
      // 16e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23096 ]
      // 171: lload 3
      // 172: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: aload 9
      // 179: ifnonnull 191
      // 17c: goto 183
      // 17f: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 182: athrow
      // 183: ifeq 190
      // 186: goto 18d
      // 189: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 18c: athrow
      // 18d: bipush 1
      // 18e: istore 17
      // 190: bipush -1
      // 191: istore 19
      // 193: iload 19
      // 195: bipush 1
      // 196: if_icmpgt 265
      // 199: bipush -1
      // 19a: aload 9
      // 19c: ifnonnull 106
      // 19f: istore 20
      // 1a1: iload 20
      // 1a3: bipush 1
      // 1a4: if_icmpgt 255
      // 1a7: iload 19
      // 1a9: aload 9
      // 1ab: ifnonnull 195
      // 1ae: lload 3
      // 1af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23097 ]
      // 1b2: lcmp
      // 1b3: ifge 19a
      // 1b6: aload 9
      // 1b8: ifnonnull 1c7
      // 1bb: ifne 1cd
      // 1be: goto 1c5
      // 1c1: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1c4: athrow
      // 1c5: iload 20
      // 1c7: ifne 1cd
      // 1ca: goto 24d
      // 1cd: new net/minecraft/class_1923
      // 1d0: dup
      // 1d1: aload 18
      // 1d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23098 ]
      // 1d6: lload 3
      // 1d7: invokedynamic Ý (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dc: iload 19
      // 1de: iadd
      // 1df: aload 18
      // 1e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23099 ]
      // 1e4: lload 3
      // 1e5: invokedynamic Ý (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ea: iload 20
      // 1ec: iadd
      // 1ed: invokespecial net/minecraft/class_1923.<init> (II)V
      // 1f0: astore 21
      // 1f2: aload 9
      // 1f4: lload 3
      // 1f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23100 ]
      // 1f8: lcmp
      // 1f9: ifgt 252
      // 1fc: ifnonnull 250
      // 1ff: aload 2
      // 200: aload 21
      // 202: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23101 ]
      // 205: lload 3
      // 206: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20b: ifeq 24d
      // 20e: goto 215
      // 211: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 214: athrow
      // 215: aload 11
      // 217: aload 21
      // 219: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23102 ]
      // 21c: lload 3
      // 21d: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 222: aload 9
      // 224: ifnonnull 24c
      // 227: goto 22e
      // 22a: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 22d: athrow
      // 22e: ifeq 24d
      // 231: goto 238
      // 234: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 237: athrow
      // 238: aload 13
      // 23a: aload 21
      // 23c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23103 ]
      // 23f: lload 3
      // 240: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 245: goto 24c
      // 248: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 24b: athrow
      // 24c: pop
      // 24d: iinc 20 1
      // 250: aload 9
      // 252: ifnull 1a1
      // 255: lload 3
      // 256: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23104 ]
      // 259: lcmp
      // 25a: ifge 26d
      // 25d: iinc 19 1
      // 260: aload 9
      // 262: ifnull 193
      // 265: lload 3
      // 266: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23105 ]
      // 269: lcmp
      // 26a: ifge 27a
      // 26d: aload 9
      // 26f: ifnull 0fb
      // 272: lload 3
      // 273: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23106 ]
      // 276: lcmp
      // 277: ifgt 0af
      // 27a: iload 17
      // 27c: aload 9
      // 27e: ifnonnull 29f
      // 281: ifeq 2a0
      // 284: goto 28b
      // 287: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 28a: athrow
      // 28b: aload 12
      // 28d: aload 14
      // 28f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23107 ]
      // 292: lload 3
      // 293: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 298: goto 29f
      // 29b: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 29e: athrow
      // 29f: pop
      // 2a0: aload 9
      // 2a2: ifnull 08a
      // 2a5: aload 2
      // 2a6: aload 12
      // 2a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23108 ]
      // 2ab: lload 3
      // 2ac: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b1: pop
      // 2b2: return
   }

   private boolean _/* $VF was: 9*/(Object[] param1) {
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
      // 04: checkcast net/minecraft/class_1923
      // 07: astore 2
      // 08: dup
      // 09: bipush 1
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 4
      // 13: dup
      // 14: bipush 2
      // 15: aaload
      // 16: checkcast java/lang/Integer
      // 19: invokevirtual java/lang/Integer.intValue ()I
      // 1c: istore 3
      // 1d: pop
      // 1e: getstatic dev/krypton/5F.b J
      // 21: lload 4
      // 23: lxor
      // 24: lstore 4
      // 26: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 29: astore 6
      // 2b: iload 3
      // 2c: ineg
      // 2d: istore 7
      // 2f: iload 7
      // 31: iload 3
      // 32: if_icmpgt f6
      // 35: iload 3
      // 36: lload 4
      // 38: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23109 ]
      // 3b: lcmp
      // 3c: ifgt 45
      // 3f: aload 6
      // 41: ifnonnull f7
      // 44: ineg
      // 45: istore 8
      // 47: iload 8
      // 49: iload 3
      // 4a: if_icmpgt e5
      // 4d: aload 0
      // 4e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23110 ]
      // 51: lload 4
      // 53: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/util/concurrent/ConcurrentHashMap; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: new net/minecraft/class_1923
      // 5b: dup
      // 5c: aload 2
      // 5d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23111 ]
      // 60: lload 4
      // 62: invokedynamic Ý (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: iload 7
      // 69: iadd
      // 6a: aload 2
      // 6b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23112 ]
      // 6e: lload 4
      // 70: invokedynamic Ý (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: iload 8
      // 77: iadd
      // 78: invokespecial net/minecraft/class_1923.<init> (II)V
      // 7b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23113 ]
      // 7e: lload 4
      // 80: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: checkcast dev/krypton/08
      // 88: astore 9
      // 8a: aload 6
      // 8c: lload 4
      // 8e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23114 ]
      // 91: lcmp
      // 92: ifge f3
      // 95: ifnonnull f1
      // 98: aload 6
      // 9a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23115 ]
      // 9d: lload 4
      // 9f: lcmp
      // a0: iflt e2
      // a3: ifnonnull e0
      // a6: goto ad
      // a9: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // ac: athrow
      // ad: aload 9
      // af: ifnull dd
      // b2: goto b9
      // b5: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // b8: athrow
      // b9: aload 9
      // bb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23116 ]
      // be: lload 4
      // c0: invokedynamic g (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c5: aload 6
      // c7: ifnonnull dc
      // ca: goto d1
      // cd: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // d0: athrow
      // d1: ifeq dd
      // d4: goto db
      // d7: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // da: athrow
      // db: bipush 1
      // dc: ireturn
      // dd: iinc 8 1
      // e0: aload 6
      // e2: ifnull 47
      // e5: lload 4
      // e7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23117 ]
      // ea: lcmp
      // eb: ifge f1
      // ee: iinc 7 1
      // f1: aload 6
      // f3: ifnull 2f
      // f6: bipush 0
      // f7: ireturn
   }

   private 4F _/* $VF was: 4*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast net/minecraft/class_2818
      // 007: astore 2
      // 008: dup
      // 009: bipush 0
      // 00a: aaload
      // 00b: checkcast net/minecraft/class_1923
      // 00e: astore 3
      // 00f: dup
      // 010: bipush 1
      // 011: aaload
      // 012: checkcast java/lang/Long
      // 015: invokevirtual java/lang/Long.longValue ()J
      // 018: lstore 4
      // 01a: pop
      // 01b: getstatic dev/krypton/5F.b J
      // 01e: lload 4
      // 020: lxor
      // 021: lstore 4
      // 023: lload 4
      // 025: dup2
      // 026: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23118 ]
      // 029: lxor
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23119 ]
      // 02d: land
      // 02e: lstore 6
      // 030: dup2
      // 031: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23120 ]
      // 034: lxor
      // 035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23121 ]
      // 038: land
      // 039: lstore 8
      // 03b: dup2
      // 03c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23122 ]
      // 03f: lxor
      // 040: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23123 ]
      // 043: land
      // 044: lstore 10
      // 046: dup2
      // 047: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23124 ]
      // 04a: lxor
      // 04b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23125 ]
      // 04e: land
      // 04f: lstore 12
      // 051: dup2
      // 052: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23126 ]
      // 055: lxor
      // 056: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23127 ]
      // 059: land
      // 05a: lstore 14
      // 05c: pop2
      // 05d: aload 2
      // 05e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23128 ]
      // 061: lload 4
      // 063: invokedynamic g (Ljava/lang/Object;JJ)[Lnet/minecraft/class_2826; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: astore 17
      // 06a: aload 2
      // 06b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23129 ]
      // 06e: lload 4
      // 070: invokedynamic g (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: istore 18
      // 077: aload 3
      // 078: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23130 ]
      // 07b: lload 4
      // 07d: invokedynamic g (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: istore 19
      // 084: aload 3
      // 085: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23131 ]
      // 088: lload 4
      // 08a: invokedynamic g (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: istore 20
      // 091: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23132 ]
      // 094: lload 4
      // 096: invokedynamic T (JJ)[Ldev/krypton/3K; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: arraylength
      // 09c: newarray 10
      // 09e: astore 21
      // 0a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23133 ]
      // 0a3: lload 4
      // 0a5: invokedynamic T (JJ)[Ldev/krypton/3K; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: arraylength
      // 0ab: newarray 10
      // 0ad: astore 22
      // 0af: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 0b2: aload 0
      // 0b3: lload 14
      // 0b5: bipush 1
      // 0b6: anewarray 142
      // 0b9: dup_x2
      // 0ba: dup_x2
      // 0bb: pop
      // 0bc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0bf: bipush 0
      // 0c0: swap
      // 0c1: aastore
      // 0c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23134 ]
      // 0c5: lload 4
      // 0c7: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: istore 23
      // 0ce: bipush 0
      // 0cf: istore 24
      // 0d1: astore 16
      // 0d3: bipush 0
      // 0d4: istore 25
      // 0d6: bipush 0
      // 0d7: istore 26
      // 0d9: iload 26
      // 0db: aload 17
      // 0dd: arraylength
      // 0de: if_icmpge c90
      // 0e1: aload 17
      // 0e3: iload 26
      // 0e5: aaload
      // 0e6: astore 27
      // 0e8: aload 16
      // 0ea: lload 4
      // 0ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23135 ]
      // 0ef: lcmp
      // 0f0: ifge 0f8
      // 0f3: ifnonnull d2c
      // 0f6: aload 16
      // 0f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23136 ]
      // 0fb: lload 4
      // 0fd: lcmp
      // 0fe: ifle c8d
      // 101: ifnonnull c8b
      // 104: goto 10b
      // 107: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 10a: athrow
      // 10b: aload 27
      // 10d: ifnull c7f
      // 110: goto 117
      // 113: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 116: athrow
      // 117: aload 27
      // 119: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23137 ]
      // 11c: lload 4
      // 11e: invokedynamic g (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: aload 16
      // 125: ifnonnull 149
      // 128: goto 12f
      // 12b: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 12e: athrow
      // 12f: ifeq 142
      // 132: goto 139
      // 135: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 138: athrow
      // 139: lload 4
      // 13b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23138 ]
      // 13e: lcmp
      // 13f: iflt c7f
      // 142: iload 18
      // 144: iload 26
      // 146: iadd
      // 147: bipush 4
      // 148: ishl
      // 149: istore 28
      // 14b: iload 23
      // 14d: aload 16
      // 14f: ifnonnull 1e7
      // 152: ifeq 1e6
      // 155: goto 15c
      // 158: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 15b: athrow
      // 15c: iload 24
      // 15e: aload 16
      // 160: ifnonnull 1ab
      // 163: goto 16a
      // 166: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 169: athrow
      // 16a: ifne 1a9
      // 16d: goto 174
      // 170: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 173: athrow
      // 174: aload 27
      // 176: lload 8
      // 178: invokedynamic test (J)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, dev/krypton/5F.4 (JLnet/minecraft/class_2680;)Z, (Lnet/minecraft/class_2680;)Z ]
      // 17d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23139 ]
      // 180: lload 4
      // 182: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23140 ]
      // 18a: lload 4
      // 18c: lcmp
      // 18d: iflt 1ab
      // 190: aload 16
      // 192: ifnonnull 1ab
      // 195: goto 19c
      // 198: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 19b: athrow
      // 19c: ifeq 1a9
      // 19f: goto 1a6
      // 1a2: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1a5: athrow
      // 1a6: bipush 1
      // 1a7: istore 24
      // 1a9: iload 25
      // 1ab: aload 16
      // 1ad: ifnonnull 1e7
      // 1b0: ifne 1e6
      // 1b3: goto 1ba
      // 1b6: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1b9: athrow
      // 1ba: aload 27
      // 1bc: lload 10
      // 1be: invokedynamic test (J)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, dev/krypton/5F.5 (JLnet/minecraft/class_2680;)Z, (Lnet/minecraft/class_2680;)Z ]
      // 1c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23141 ]
      // 1c6: lload 4
      // 1c8: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cd: aload 16
      // 1cf: ifnonnull 1e7
      // 1d2: goto 1d9
      // 1d5: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1d8: athrow
      // 1d9: ifeq 1e6
      // 1dc: goto 1e3
      // 1df: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1e2: athrow
      // 1e3: bipush 1
      // 1e4: istore 25
      // 1e6: bipush 0
      // 1e7: istore 29
      // 1e9: iload 29
      // 1eb: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2520 ]
      // 1ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23142 ]
      // 1f1: lload 4
      // 1f3: lxor
      // 1f4: invokedynamic n (IJ)I bsm=dev/krypton/5F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f9: if_icmpge c7f
      // 1fc: bipush 0
      // 1fd: aload 16
      // 1ff: ifnonnull 0db
      // 202: istore 30
      // 204: iload 30
      // 206: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2521 ]
      // 209: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23143 ]
      // 20c: lload 4
      // 20e: lxor
      // 20f: invokedynamic n (IJ)I bsm=dev/krypton/5F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 214: if_icmpge c6e
      // 217: bipush 0
      // 218: aload 16
      // 21a: ifnonnull 1eb
      // 21d: istore 31
      // 21f: iload 31
      // 221: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2522 ]
      // 224: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23144 ]
      // 227: lload 4
      // 229: lxor
      // 22a: invokedynamic n (IJ)I bsm=dev/krypton/5F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22f: if_icmpge c5d
      // 232: aload 27
      // 234: iload 29
      // 236: iload 30
      // 238: iload 31
      // 23a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23145 ]
      // 23d: lload 4
      // 23f: invokedynamic g (Ljava/lang/Object;IIIJJ)Lnet/minecraft/class_2680; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 244: astore 32
      // 246: aload 16
      // 248: lload 4
      // 24a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23146 ]
      // 24d: lcmp
      // 24e: ifge c6b
      // 251: iload 19
      // 253: iload 29
      // 255: iadd
      // 256: istore 33
      // 258: ifnonnull c69
      // 25b: iload 28
      // 25d: iload 30
      // 25f: iadd
      // 260: istore 34
      // 262: iload 20
      // 264: iload 31
      // 266: iadd
      // 267: istore 35
      // 269: aload 32
      // 26b: aload 16
      // 26d: ifnonnull 3af
      // 270: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23147 ]
      // 273: lload 4
      // 275: invokedynamic T (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23148 ]
      // 27d: lload 4
      // 27f: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 284: ifeq 3ad
      // 287: goto 28e
      // 28a: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 28d: athrow
      // 28e: aload 32
      // 290: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23149 ]
      // 293: lload 4
      // 295: lcmp
      // 296: iflt 3af
      // 299: aload 16
      // 29b: ifnonnull 3af
      // 29e: goto 2a5
      // 2a1: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2a4: athrow
      // 2a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23150 ]
      // 2a8: lload 4
      // 2aa: invokedynamic T (JJ)Lnet/minecraft/class_2758; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23151 ]
      // 2b2: lload 4
      // 2b4: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b9: ifeq 3ad
      // 2bc: goto 2c3
      // 2bf: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2c2: athrow
      // 2c3: aload 32
      // 2c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23152 ]
      // 2c8: lload 4
      // 2ca: invokedynamic T (JJ)Lnet/minecraft/class_2758; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23153 ]
      // 2d2: lload 4
      // 2d4: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Comparable; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d9: checkcast java/lang/Integer
      // 2dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23154 ]
      // 2df: lload 4
      // 2e1: invokedynamic g (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e6: istore 36
      // 2e8: aload 16
      // 2ea: new net/minecraft/class_2338
      // 2ed: dup
      // 2ee: iload 33
      // 2f0: iload 34
      // 2f2: bipush 1
      // 2f3: iadd
      // 2f4: iload 35
      // 2f6: invokespecial net/minecraft/class_2338.<init> (III)V
      // 2f9: astore 37
      // 2fb: aload 0
      // 2fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23155 ]
      // 2ff: lload 4
      // 301: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 306: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23156 ]
      // 309: lload 4
      // 30b: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 310: aload 37
      // 312: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23157 ]
      // 315: lload 4
      // 317: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23158 ]
      // 31f: lload 4
      // 321: invokedynamic T (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 326: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23159 ]
      // 329: lload 4
      // 32b: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 330: istore 38
      // 332: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23160 ]
      // 335: lload 4
      // 337: lcmp
      // 338: iflt 388
      // 33b: ifnonnull 386
      // 33e: iload 36
      // 340: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2523 ]
      // 343: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23161 ]
      // 346: lload 4
      // 348: lxor
      // 349: invokedynamic n (IJ)I bsm=dev/krypton/5F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34e: if_icmpeq 364
      // 351: goto 358
      // 354: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 357: athrow
      // 358: iload 38
      // 35a: ifne 38b
      // 35d: goto 364
      // 360: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 363: athrow
      // 364: aload 21
      // 366: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23162 ]
      // 369: lload 4
      // 36b: invokedynamic T (JJ)Ldev/krypton/3K; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 370: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23163 ]
      // 373: lload 4
      // 375: invokedynamic g (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37a: dup2
      // 37b: iaload
      // 37c: bipush 1
      // 37d: iadd
      // 37e: iastore
      // 37f: goto 386
      // 382: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 385: athrow
      // 386: aload 16
      // 388: ifnull 3ad
      // 38b: aload 22
      // 38d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23164 ]
      // 390: lload 4
      // 392: invokedynamic T (JJ)Ldev/krypton/3K; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 397: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23165 ]
      // 39a: lload 4
      // 39c: invokedynamic g (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a1: dup2
      // 3a2: iaload
      // 3a3: bipush 1
      // 3a4: iadd
      // 3a5: iastore
      // 3a6: goto 3ad
      // 3a9: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3ac: athrow
      // 3ad: aload 32
      // 3af: aload 16
      // 3b1: ifnonnull 4e9
      // 3b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23166 ]
      // 3b7: lload 4
      // 3b9: invokedynamic T (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23167 ]
      // 3c1: lload 4
      // 3c3: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c8: ifeq 4e7
      // 3cb: goto 3d2
      // 3ce: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3d1: athrow
      // 3d2: aload 32
      // 3d4: lload 4
      // 3d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23168 ]
      // 3d9: lcmp
      // 3da: ifge 4e9
      // 3dd: aload 16
      // 3df: ifnonnull 4e9
      // 3e2: goto 3e9
      // 3e5: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3e8: athrow
      // 3e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23169 ]
      // 3ec: lload 4
      // 3ee: invokedynamic T (JJ)Lnet/minecraft/class_2758; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23170 ]
      // 3f6: lload 4
      // 3f8: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fd: ifeq 4e7
      // 400: goto 407
      // 403: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 406: athrow
      // 407: aload 32
      // 409: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23171 ]
      // 40c: lload 4
      // 40e: invokedynamic T (JJ)Lnet/minecraft/class_2758; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 413: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23172 ]
      // 416: lload 4
      // 418: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Comparable; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41d: checkcast java/lang/Integer
      // 420: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23173 ]
      // 423: lload 4
      // 425: invokedynamic g (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42a: istore 36
      // 42c: aload 16
      // 42e: new net/minecraft/class_2338
      // 431: dup
      // 432: iload 33
      // 434: iload 34
      // 436: bipush 1
      // 437: isub
      // 438: iload 35
      // 43a: invokespecial net/minecraft/class_2338.<init> (III)V
      // 43d: astore 37
      // 43f: aload 0
      // 440: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23174 ]
      // 443: lload 4
      // 445: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23175 ]
      // 44d: lload 4
      // 44f: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 454: aload 37
      // 456: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23176 ]
      // 459: lload 4
      // 45b: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 460: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23177 ]
      // 463: lload 4
      // 465: invokedynamic g (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46a: istore 38
      // 46c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23178 ]
      // 46f: lload 4
      // 471: lcmp
      // 472: iflt 4c2
      // 475: ifnonnull 4c0
      // 478: iload 36
      // 47a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2524 ]
      // 47d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23179 ]
      // 480: lload 4
      // 482: lxor
      // 483: invokedynamic n (IJ)I bsm=dev/krypton/5F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 488: if_icmpeq 49e
      // 48b: goto 492
      // 48e: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 491: athrow
      // 492: iload 38
      // 494: ifne 4c5
      // 497: goto 49e
      // 49a: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 49d: athrow
      // 49e: aload 21
      // 4a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23180 ]
      // 4a3: lload 4
      // 4a5: invokedynamic T (JJ)Ldev/krypton/3K; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23181 ]
      // 4ad: lload 4
      // 4af: invokedynamic g (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b4: dup2
      // 4b5: iaload
      // 4b6: bipush 1
      // 4b7: iadd
      // 4b8: iastore
      // 4b9: goto 4c0
      // 4bc: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4bf: athrow
      // 4c0: aload 16
      // 4c2: ifnull 4e7
      // 4c5: aload 22
      // 4c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23182 ]
      // 4ca: lload 4
      // 4cc: invokedynamic T (JJ)Ldev/krypton/3K; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23183 ]
      // 4d4: lload 4
      // 4d6: invokedynamic g (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4db: dup2
      // 4dc: iaload
      // 4dd: bipush 1
      // 4de: iadd
      // 4df: iastore
      // 4e0: goto 4e7
      // 4e3: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4e6: athrow
      // 4e7: aload 32
      // 4e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23184 ]
      // 4ec: lload 4
      // 4ee: invokedynamic T (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23185 ]
      // 4f6: lload 4
      // 4f8: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4fd: lload 4
      // 4ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23186 ]
      // 502: lcmp
      // 503: ifgt 721
      // 506: aload 16
      // 508: ifnonnull 721
      // 50b: ifeq 71f
      // 50e: goto 515
      // 511: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 514: athrow
      // 515: new net/minecraft/class_2338
      // 518: dup
      // 519: iload 33
      // 51b: iload 34
      // 51d: iload 35
      // 51f: invokespecial net/minecraft/class_2338.<init> (III)V
      // 522: astore 36
      // 524: aload 0
      // 525: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23187 ]
      // 528: lload 4
      // 52a: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23188 ]
      // 532: lload 4
      // 534: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 539: aload 36
      // 53b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23189 ]
      // 53e: lload 4
      // 540: invokedynamic g (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 545: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23190 ]
      // 548: lload 4
      // 54a: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54f: astore 37
      // 551: aload 37
      // 553: lload 4
      // 555: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23191 ]
      // 558: lcmp
      // 559: ifgt 588
      // 55c: aload 16
      // 55e: ifnonnull 588
      // 561: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23192 ]
      // 564: lload 4
      // 566: invokedynamic T (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23193 ]
      // 56e: lload 4
      // 570: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 575: ifeq 586
      // 578: goto 57f
      // 57b: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 57e: athrow
      // 57f: goto 71f
      // 582: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 585: athrow
      // 586: aload 37
      // 588: aload 16
      // 58a: ifnonnull 5aa
      // 58d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23194 ]
      // 590: lload 4
      // 592: invokedynamic g (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 597: ifeq 6fd
      // 59a: goto 5a1
      // 59d: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5a0: athrow
      // 5a1: aload 32
      // 5a3: goto 5aa
      // 5a6: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5a9: athrow
      // 5aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23195 ]
      // 5ad: lload 4
      // 5af: invokedynamic T (JJ)Lnet/minecraft/class_2746; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23196 ]
      // 5b7: lload 4
      // 5b9: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Comparable; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5be: checkcast java/lang/Boolean
      // 5c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23197 ]
      // 5c4: lload 4
      // 5c6: invokedynamic g (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5cb: aload 16
      // 5cd: ifnonnull 686
      // 5d0: ifne 685
      // 5d3: goto 5da
      // 5d6: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5d9: athrow
      // 5da: aload 32
      // 5dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23198 ]
      // 5df: lload 4
      // 5e1: invokedynamic T (JJ)Lnet/minecraft/class_2746; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23199 ]
      // 5e9: lload 4
      // 5eb: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Comparable; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f0: checkcast java/lang/Boolean
      // 5f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23200 ]
      // 5f6: lload 4
      // 5f8: invokedynamic g (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5fd: aload 16
      // 5ff: ifnonnull 686
      // 602: goto 609
      // 605: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 608: athrow
      // 609: ifne 685
      // 60c: goto 613
      // 60f: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 612: athrow
      // 613: aload 32
      // 615: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23201 ]
      // 618: lload 4
      // 61a: invokedynamic T (JJ)Lnet/minecraft/class_2746; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23202 ]
      // 622: lload 4
      // 624: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Comparable; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 629: checkcast java/lang/Boolean
      // 62c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23203 ]
      // 62f: lload 4
      // 631: invokedynamic g (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 636: aload 16
      // 638: ifnonnull 686
      // 63b: goto 642
      // 63e: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 641: athrow
      // 642: ifne 685
      // 645: goto 64c
      // 648: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 64b: athrow
      // 64c: aload 32
      // 64e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23204 ]
      // 651: lload 4
      // 653: invokedynamic T (JJ)Lnet/minecraft/class_2746; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 658: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23205 ]
      // 65b: lload 4
      // 65d: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Comparable; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 662: checkcast java/lang/Boolean
      // 665: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23206 ]
      // 668: lload 4
      // 66a: invokedynamic g (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66f: aload 16
      // 671: ifnonnull 686
      // 674: goto 67b
      // 677: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 67a: athrow
      // 67b: ifeq 689
      // 67e: goto 685
      // 681: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 684: athrow
      // 685: bipush 1
      // 686: goto 68a
      // 689: bipush 0
      // 68a: istore 38
      // 68c: lload 4
      // 68e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23207 ]
      // 691: lcmp
      // 692: ifgt 6c8
      // 695: aload 16
      // 697: ifnonnull 6c8
      // 69a: iload 38
      // 69c: ifeq 6d6
      // 69f: goto 6a6
      // 6a2: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6a5: athrow
      // 6a6: aload 22
      // 6a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23208 ]
      // 6ab: lload 4
      // 6ad: invokedynamic T (JJ)Ldev/krypton/3K; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23209 ]
      // 6b5: lload 4
      // 6b7: invokedynamic g (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6bc: dup2
      // 6bd: iaload
      // 6be: bipush 1
      // 6bf: iadd
      // 6c0: iastore
      // 6c1: goto 6c8
      // 6c4: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6c7: athrow
      // 6c8: aload 16
      // 6ca: lload 4
      // 6cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23210 ]
      // 6cf: lcmp
      // 6d0: ifgt 6fa
      // 6d3: ifnull 6f8
      // 6d6: aload 21
      // 6d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23211 ]
      // 6db: lload 4
      // 6dd: invokedynamic T (JJ)Ldev/krypton/3K; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23212 ]
      // 6e5: lload 4
      // 6e7: invokedynamic g (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6ec: dup2
      // 6ed: iaload
      // 6ee: bipush 1
      // 6ef: iadd
      // 6f0: iastore
      // 6f1: goto 6f8
      // 6f4: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6f7: athrow
      // 6f8: aload 16
      // 6fa: ifnull 71f
      // 6fd: aload 21
      // 6ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23213 ]
      // 702: lload 4
      // 704: invokedynamic T (JJ)Ldev/krypton/3K; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 709: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23214 ]
      // 70c: lload 4
      // 70e: invokedynamic g (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 713: dup2
      // 714: iaload
      // 715: bipush 1
      // 716: iadd
      // 717: iastore
      // 718: goto 71f
      // 71b: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 71e: athrow
      // 71f: iload 23
      // 721: aload 16
      // 723: ifnonnull 94a
      // 726: ifne 91f
      // 729: goto 730
      // 72c: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 72f: athrow
      // 730: aload 32
      // 732: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23215 ]
      // 735: lload 4
      // 737: invokedynamic T (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23216 ]
      // 73f: lload 4
      // 741: lcmp
      // 742: iflt 7ab
      // 745: aload 16
      // 747: ifnonnull 7ab
      // 74a: goto 751
      // 74d: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 750: athrow
      // 751: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23217 ]
      // 754: lload 4
      // 756: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75b: ifeq 78c
      // 75e: goto 765
      // 761: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 764: athrow
      // 765: aload 21
      // 767: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23218 ]
      // 76a: lload 4
      // 76c: invokedynamic T (JJ)Ldev/krypton/3K; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 771: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23219 ]
      // 774: lload 4
      // 776: invokedynamic g (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77b: dup2
      // 77c: iaload
      // 77d: bipush 1
      // 77e: iadd
      // 77f: iastore
      // 780: aload 16
      // 782: ifnull 91f
      // 785: goto 78c
      // 788: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 78b: athrow
      // 78c: aload 32
      // 78e: aload 16
      // 790: ifnonnull 822
      // 793: goto 79a
      // 796: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 799: athrow
      // 79a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23220 ]
      // 79d: lload 4
      // 79f: invokedynamic T (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a4: goto 7ab
      // 7a7: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7aa: athrow
      // 7ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23221 ]
      // 7ae: lload 4
      // 7b0: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b5: ifne 819
      // 7b8: aload 32
      // 7ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23222 ]
      // 7bd: lload 4
      // 7bf: lcmp
      // 7c0: iflt 822
      // 7c3: aload 16
      // 7c5: ifnonnull 822
      // 7c8: goto 7cf
      // 7cb: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7ce: athrow
      // 7cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23223 ]
      // 7d2: lload 4
      // 7d4: invokedynamic T (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23224 ]
      // 7dc: lload 4
      // 7de: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e3: ifne 819
      // 7e6: goto 7ed
      // 7e9: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7ec: athrow
      // 7ed: aload 32
      // 7ef: aload 16
      // 7f1: ifnonnull 921
      // 7f4: goto 7fb
      // 7f7: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7fa: athrow
      // 7fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23225 ]
      // 7fe: lload 4
      // 800: invokedynamic T (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 805: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23226 ]
      // 808: lload 4
      // 80a: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80f: ifeq 91f
      // 812: goto 819
      // 815: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 818: athrow
      // 819: aload 32
      // 81b: goto 822
      // 81e: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 821: athrow
      // 822: aload 16
      // 824: ifnonnull 921
      // 827: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23227 ]
      // 82a: lload 4
      // 82c: invokedynamic T (JJ)Lnet/minecraft/class_2754; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 831: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23228 ]
      // 834: lload 4
      // 836: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83b: ifeq 91f
      // 83e: goto 845
      // 841: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 844: athrow
      // 845: aload 32
      // 847: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23229 ]
      // 84a: lload 4
      // 84c: invokedynamic T (JJ)Lnet/minecraft/class_2754; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 851: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23230 ]
      // 854: lload 4
      // 856: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Comparable; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85b: checkcast net/minecraft/class_2350
      // 85e: astore 36
      // 860: aload 16
      // 862: new net/minecraft/class_2338
      // 865: dup
      // 866: iload 33
      // 868: iload 34
      // 86a: iload 35
      // 86c: invokespecial net/minecraft/class_2338.<init> (III)V
      // 86f: aload 36
      // 871: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23231 ]
      // 874: lload 4
      // 876: invokedynamic g (Ljava/lang/Object;JJ)Lnet/minecraft/class_2350; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23232 ]
      // 87e: lload 4
      // 880: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 885: astore 37
      // 887: aload 0
      // 888: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23233 ]
      // 88b: lload 4
      // 88d: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 892: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23234 ]
      // 895: lload 4
      // 897: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89c: aload 37
      // 89e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23235 ]
      // 8a1: lload 4
      // 8a3: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23236 ]
      // 8ab: lload 4
      // 8ad: invokedynamic T (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23237 ]
      // 8b5: lload 4
      // 8b7: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8bc: istore 38
      // 8be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23238 ]
      // 8c1: lload 4
      // 8c3: lcmp
      // 8c4: iflt 8fa
      // 8c7: ifnonnull 8f8
      // 8ca: iload 38
      // 8cc: ifeq 8fd
      // 8cf: goto 8d6
      // 8d2: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 8d5: athrow
      // 8d6: aload 22
      // 8d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23239 ]
      // 8db: lload 4
      // 8dd: invokedynamic T (JJ)Ldev/krypton/3K; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23240 ]
      // 8e5: lload 4
      // 8e7: invokedynamic g (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8ec: dup2
      // 8ed: iaload
      // 8ee: bipush 1
      // 8ef: iadd
      // 8f0: iastore
      // 8f1: goto 8f8
      // 8f4: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 8f7: athrow
      // 8f8: aload 16
      // 8fa: ifnull 91f
      // 8fd: aload 21
      // 8ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23241 ]
      // 902: lload 4
      // 904: invokedynamic T (JJ)Ldev/krypton/3K; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 909: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23242 ]
      // 90c: lload 4
      // 90e: invokedynamic g (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 913: dup2
      // 914: iaload
      // 915: bipush 1
      // 916: iadd
      // 917: iastore
      // 918: goto 91f
      // 91b: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 91e: athrow
      // 91f: aload 32
      // 921: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23243 ]
      // 924: lload 4
      // 926: invokedynamic T (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23244 ]
      // 92e: lload 4
      // 930: lcmp
      // 931: iflt aa0
      // 934: aload 16
      // 936: ifnonnull aa0
      // 939: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23245 ]
      // 93c: lload 4
      // 93e: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 943: goto 94a
      // 946: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 949: athrow
      // 94a: ifeq a88
      // 94d: aload 32
      // 94f: aload 16
      // 951: ifnonnull a8a
      // 954: goto 95b
      // 957: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 95a: athrow
      // 95b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23246 ]
      // 95e: lload 4
      // 960: invokedynamic T (JJ)Lnet/minecraft/class_2758; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 965: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23247 ]
      // 968: lload 4
      // 96a: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96f: ifeq a88
      // 972: goto 979
      // 975: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 978: athrow
      // 979: new net/minecraft/class_2338
      // 97c: dup
      // 97d: iload 33
      // 97f: iload 34
      // 981: bipush 1
      // 982: iadd
      // 983: iload 35
      // 985: invokespecial net/minecraft/class_2338.<init> (III)V
      // 988: astore 36
      // 98a: aload 0
      // 98b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23248 ]
      // 98e: lload 4
      // 990: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 995: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23249 ]
      // 998: lload 4
      // 99a: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99f: aload 36
      // 9a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23250 ]
      // 9a4: lload 4
      // 9a6: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9ab: aload 16
      // 9ad: ifnonnull a8a
      // 9b0: astore 37
      // 9b2: aload 37
      // 9b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23251 ]
      // 9b7: lload 4
      // 9b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23252 ]
      // 9bc: lcmp
      // 9bd: ifge 9d9
      // 9c0: lload 4
      // 9c2: invokedynamic T (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23253 ]
      // 9ca: lload 4
      // 9cc: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d1: ifne a88
      // 9d4: aload 32
      // 9d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23254 ]
      // 9d9: lload 4
      // 9db: invokedynamic T (JJ)Lnet/minecraft/class_2758; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23255 ]
      // 9e3: lload 4
      // 9e5: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Comparable; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9ea: checkcast java/lang/Integer
      // 9ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23256 ]
      // 9f0: lload 4
      // 9f2: invokedynamic g (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9f7: istore 38
      // 9f9: iload 38
      // 9fb: lload 4
      // 9fd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23257 ]
      // a00: lcmp
      // a01: ifgt a63
      // a04: aload 16
      // a06: ifnonnull a63
      // a09: bipush 1
      // a0a: if_icmpne a3b
      // a0d: goto a14
      // a10: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // a13: athrow
      // a14: aload 21
      // a16: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23258 ]
      // a19: lload 4
      // a1b: invokedynamic T (JJ)Ldev/krypton/3K; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a20: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23259 ]
      // a23: lload 4
      // a25: invokedynamic g (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a2a: dup2
      // a2b: iaload
      // a2c: bipush 1
      // a2d: iadd
      // a2e: iastore
      // a2f: aload 16
      // a31: ifnull a88
      // a34: goto a3b
      // a37: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // a3a: athrow
      // a3b: aload 37
      // a3d: lload 4
      // a3f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23260 ]
      // a42: lcmp
      // a43: ifge a8a
      // a46: aload 16
      // a48: ifnonnull a8a
      // a4b: goto a52
      // a4e: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // a51: athrow
      // a52: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23261 ]
      // a55: lload 4
      // a57: invokedynamic g (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a5c: goto a63
      // a5f: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // a62: athrow
      // a63: ifeq a88
      // a66: aload 22
      // a68: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23262 ]
      // a6b: lload 4
      // a6d: invokedynamic T (JJ)Ldev/krypton/3K; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a72: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23263 ]
      // a75: lload 4
      // a77: invokedynamic g (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7c: dup2
      // a7d: iaload
      // a7e: bipush 1
      // a7f: iadd
      // a80: iastore
      // a81: goto a88
      // a84: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // a87: athrow
      // a88: aload 32
      // a8a: aload 16
      // a8c: ifnonnull b6d
      // a8f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23264 ]
      // a92: lload 4
      // a94: invokedynamic T (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a99: goto aa0
      // a9c: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // a9f: athrow
      // aa0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23265 ]
      // aa3: lload 4
      // aa5: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aaa: ifeq b6b
      // aad: aload 32
      // aaf: lload 4
      // ab1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23266 ]
      // ab4: lcmp
      // ab5: ifge b6d
      // ab8: aload 16
      // aba: ifnonnull b6d
      // abd: goto ac4
      // ac0: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // ac3: athrow
      // ac4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23267 ]
      // ac7: lload 4
      // ac9: invokedynamic T (JJ)Lnet/minecraft/class_2758; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ace: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23268 ]
      // ad1: lload 4
      // ad3: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ad8: ifeq b6b
      // adb: goto ae2
      // ade: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // ae1: athrow
      // ae2: aload 32
      // ae4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23269 ]
      // ae7: lload 4
      // ae9: invokedynamic T (JJ)Lnet/minecraft/class_2758; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23270 ]
      // af1: lload 4
      // af3: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Comparable; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // af8: checkcast java/lang/Integer
      // afb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23271 ]
      // afe: lload 4
      // b00: invokedynamic g (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b05: istore 36
      // b07: lload 4
      // b09: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23272 ]
      // b0c: lcmp
      // b0d: ifge b44
      // b10: aload 16
      // b12: ifnonnull b44
      // b15: iload 36
      // b17: bipush 2
      // b18: if_icmpne b49
      // b1b: goto b22
      // b1e: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // b21: athrow
      // b22: aload 21
      // b24: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23273 ]
      // b27: lload 4
      // b29: invokedynamic T (JJ)Ldev/krypton/3K; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b2e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23274 ]
      // b31: lload 4
      // b33: invokedynamic g (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b38: dup2
      // b39: iaload
      // b3a: bipush 1
      // b3b: iadd
      // b3c: iastore
      // b3d: goto b44
      // b40: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // b43: athrow
      // b44: aload 16
      // b46: ifnull b6b
      // b49: aload 22
      // b4b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23275 ]
      // b4e: lload 4
      // b50: invokedynamic T (JJ)Ldev/krypton/3K; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b55: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23276 ]
      // b58: lload 4
      // b5a: invokedynamic g (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b5f: dup2
      // b60: iaload
      // b61: bipush 1
      // b62: iadd
      // b63: iastore
      // b64: goto b6b
      // b67: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // b6a: athrow
      // b6b: aload 32
      // b6d: aload 16
      // b6f: ifnonnull b99
      // b72: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23277 ]
      // b75: lload 4
      // b77: invokedynamic T (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b7c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23278 ]
      // b7f: lload 4
      // b81: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b86: ifeq c55
      // b89: goto b90
      // b8c: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // b8f: athrow
      // b90: aload 32
      // b92: goto b99
      // b95: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // b98: athrow
      // b99: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23279 ]
      // b9c: lload 4
      // b9e: invokedynamic T (JJ)Lnet/minecraft/class_2758; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ba3: aload 16
      // ba5: ifnonnull bcf
      // ba8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23280 ]
      // bab: lload 4
      // bad: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bb2: ifeq c55
      // bb5: goto bbc
      // bb8: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // bbb: athrow
      // bbc: aload 32
      // bbe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23281 ]
      // bc1: lload 4
      // bc3: invokedynamic T (JJ)Lnet/minecraft/class_2758; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bc8: goto bcf
      // bcb: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // bce: athrow
      // bcf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23282 ]
      // bd2: lload 4
      // bd4: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Comparable; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bd9: checkcast java/lang/Integer
      // bdc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23283 ]
      // bdf: lload 4
      // be1: invokedynamic g (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // be6: istore 36
      // be8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23284 ]
      // beb: lload 4
      // bed: lcmp
      // bee: iflt c25
      // bf1: aload 16
      // bf3: ifnonnull c25
      // bf6: iload 36
      // bf8: bipush 5
      // bf9: if_icmpne c33
      // bfc: goto c03
      // bff: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // c02: athrow
      // c03: aload 21
      // c05: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23285 ]
      // c08: lload 4
      // c0a: invokedynamic T (JJ)Ldev/krypton/3K; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c0f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23286 ]
      // c12: lload 4
      // c14: invokedynamic g (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c19: dup2
      // c1a: iaload
      // c1b: bipush 1
      // c1c: iadd
      // c1d: iastore
      // c1e: goto c25
      // c21: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // c24: athrow
      // c25: aload 16
      // c27: lload 4
      // c29: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23287 ]
      // c2c: lcmp
      // c2d: ifgt c5a
      // c30: ifnull c55
      // c33: aload 22
      // c35: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23288 ]
      // c38: lload 4
      // c3a: invokedynamic T (JJ)Ldev/krypton/3K; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c3f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23289 ]
      // c42: lload 4
      // c44: invokedynamic g (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c49: dup2
      // c4a: iaload
      // c4b: bipush 1
      // c4c: iadd
      // c4d: iastore
      // c4e: goto c55
      // c51: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // c54: athrow
      // c55: iinc 31 1
      // c58: aload 16
      // c5a: ifnull 21f
      // c5d: lload 4
      // c5f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23290 ]
      // c62: lcmp
      // c63: ifge c69
      // c66: iinc 30 1
      // c69: aload 16
      // c6b: ifnull 204
      // c6e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23291 ]
      // c71: lload 4
      // c73: lcmp
      // c74: iflt c88
      // c77: iinc 29 1
      // c7a: aload 16
      // c7c: ifnull 1e9
      // c7f: lload 4
      // c81: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23292 ]
      // c84: lcmp
      // c85: ifge c99
      // c88: iinc 26 1
      // c8b: aload 16
      // c8d: ifnull 0d9
      // c90: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23293 ]
      // c93: lload 4
      // c95: lcmp
      // c96: ifle d2c
      // c99: iload 23
      // c9b: aload 16
      // c9d: ifnonnull d37
      // ca0: ifeq d2c
      // ca3: goto caa
      // ca6: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // ca9: athrow
      // caa: iload 24
      // cac: lload 4
      // cae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23294 ]
      // cb1: lcmp
      // cb2: ifgt cfb
      // cb5: aload 16
      // cb7: ifnonnull cfb
      // cba: goto cc1
      // cbd: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // cc0: athrow
      // cc1: ifeq cf2
      // cc4: goto ccb
      // cc7: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // cca: athrow
      // ccb: aload 22
      // ccd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23295 ]
      // cd0: lload 4
      // cd2: invokedynamic T (JJ)Ldev/krypton/3K; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cd7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23296 ]
      // cda: lload 4
      // cdc: invokedynamic g (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ce1: dup2
      // ce2: iaload
      // ce3: bipush 1
      // ce4: iadd
      // ce5: iastore
      // ce6: aload 16
      // ce8: ifnull d2c
      // ceb: goto cf2
      // cee: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // cf1: athrow
      // cf2: iload 25
      // cf4: goto cfb
      // cf7: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // cfa: athrow
      // cfb: aload 16
      // cfd: ifnonnull d37
      // d00: ifeq d2c
      // d03: goto d0a
      // d06: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // d09: athrow
      // d0a: aload 21
      // d0c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23297 ]
      // d0f: lload 4
      // d11: invokedynamic T (JJ)Ldev/krypton/3K; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d16: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23298 ]
      // d19: lload 4
      // d1b: invokedynamic g (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d20: dup2
      // d21: iaload
      // d22: bipush 1
      // d23: iadd
      // d24: iastore
      // d25: goto d2c
      // d28: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // d2b: athrow
      // d2c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23299 ]
      // d2f: lload 4
      // d31: invokedynamic T (JJ)[Ldev/krypton/3K; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d36: arraylength
      // d37: newarray 4
      // d39: astore 26
      // d3b: bipush 0
      // d3c: istore 27
      // d3e: iload 27
      // d40: aload 26
      // d42: arraylength
      // d43: if_icmpge d6c
      // d46: aload 26
      // d48: iload 27
      // d4a: aload 22
      // d4c: iload 27
      // d4e: iaload
      // d4f: aload 16
      // d51: ifnonnull d5f
      // d54: ifle d62
      // d57: goto d5e
      // d5a: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // d5d: athrow
      // d5e: bipush 1
      // d5f: goto d63
      // d62: bipush 0
      // d63: bastore
      // d64: aload 16
      // d66: iinc 27 1
      // d69: ifnull d3e
      // d6c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23300 ]
      // d6f: lload 4
      // d71: lcmp
      // d72: ifle d64
      // d75: aload 0
      // d76: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23301 ]
      // d79: lload 4
      // d7b: invokedynamic Ý (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d80: lload 12
      // d82: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23302 ]
      // d85: lload 4
      // d87: invokedynamic g (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d8c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23303 ]
      // d8f: lload 4
      // d91: lcmp
      // d92: iflt dd3
      // d95: aload 16
      // d97: ifnonnull dd3
      // d9a: ifeq de6
      // d9d: goto da4
      // da0: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // da3: athrow
      // da4: aload 3
      // da5: lload 6
      // da7: bipush 2
      // da8: bipush 3
      // da9: anewarray 142
      // dac: dup_x1
      // dad: swap
      // dae: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // db1: bipush 2
      // db2: swap
      // db3: aastore
      // db4: dup_x2
      // db5: dup_x2
      // db6: pop
      // db7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // dba: bipush 1
      // dbb: swap
      // dbc: aastore
      // dbd: dup_x1
      // dbe: swap
      // dbf: bipush 0
      // dc0: swap
      // dc1: aastore
      // dc2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23304 ]
      // dc5: lload 4
      // dc7: invokedynamic $ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // dcc: goto dd3
      // dcf: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // dd2: athrow
      // dd3: aload 16
      // dd5: ifnonnull de3
      // dd8: ifeq de6
      // ddb: goto de2
      // dde: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // de1: athrow
      // de2: bipush 1
      // de3: goto de7
      // de6: bipush 0
      // de7: istore 27
      // de9: new dev/krypton/4F
      // dec: dup
      // ded: aload 21
      // def: aload 26
      // df1: iload 27
      // df3: invokespecial dev/krypton/4F.<init> ([I[ZZ)V
      // df6: areturn
   }

   @3T
   public void _/* $VF was: 3*/(71 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/5F.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23305 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23306 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23307 ]
      // 011: land
      // 012: dup2
      // 013: bipush 48
      // 015: lushr
      // 016: l2i
      // 017: istore 4
      // 019: dup2
      // 01a: bipush 16
      // 01c: lshl
      // 01d: bipush 32
      // 01f: lushr
      // 020: l2i
      // 021: istore 5
      // 023: dup2
      // 024: bipush 48
      // 026: lshl
      // 027: bipush 48
      // 029: lushr
      // 02a: l2i
      // 02b: istore 6
      // 02d: pop2
      // 02e: dup2
      // 02f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23308 ]
      // 032: lxor
      // 033: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23309 ]
      // 036: land
      // 037: lstore 7
      // 039: dup2
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23310 ]
      // 03d: lxor
      // 03e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23311 ]
      // 041: land
      // 042: lstore 9
      // 044: dup2
      // 045: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23312 ]
      // 048: lxor
      // 049: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23313 ]
      // 04c: land
      // 04d: lstore 11
      // 04f: dup2
      // 050: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23314 ]
      // 053: lxor
      // 054: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23315 ]
      // 057: land
      // 058: lstore 13
      // 05a: dup2
      // 05b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23316 ]
      // 05e: lxor
      // 05f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23317 ]
      // 062: land
      // 063: lstore 15
      // 065: pop2
      // 066: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 069: astore 17
      // 06b: aload 0
      // 06c: aload 17
      // 06e: ifnonnull 093
      // 071: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23318 ]
      // 074: lload 2
      // 075: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23319 ]
      // 07d: lload 2
      // 07e: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: ifnonnull 092
      // 086: goto 08d
      // 089: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 08c: athrow
      // 08d: return
      // 08e: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 091: athrow
      // 092: aload 0
      // 093: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23320 ]
      // 096: lload 2
      // 097: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: astore 18
      // 09e: aload 18
      // 0a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23321 ]
      // 0a3: lload 2
      // 0a4: invokedynamic g (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: aload 17
      // 0ab: ifnonnull 0db
      // 0ae: ifeq 0b9
      // 0b1: goto 0b8
      // 0b4: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b7: athrow
      // 0b8: return
      // 0b9: aload 0
      // 0ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23322 ]
      // 0bd: lload 2
      // 0be: invokedynamic Ý (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: lload 11
      // 0c5: bipush 1
      // 0c6: anewarray 142
      // 0c9: dup_x2
      // 0ca: dup_x2
      // 0cb: pop
      // 0cc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0cf: bipush 0
      // 0d0: swap
      // 0d1: aastore
      // 0d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23323 ]
      // 0d5: lload 2
      // 0d6: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: istore 19
      // 0dd: aload 18
      // 0df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23324 ]
      // 0e2: lload 2
      // 0e3: invokedynamic g (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: astore 20
      // 0ea: aload 20
      // 0ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23325 ]
      // 0ef: lload 2
      // 0f0: invokedynamic g (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: ifeq 2af
      // 0f8: aload 20
      // 0fa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23326 ]
      // 0fd: lload 2
      // 0fe: invokedynamic g (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: checkcast dev/krypton/0q
      // 106: astore 21
      // 108: aload 21
      // 10a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23327 ]
      // 10d: lload 2
      // 10e: invokedynamic g (Ljava/lang/Object;JJ)Ldev/krypton/4T; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: astore 22
      // 115: new dev/krypton/2l
      // 118: dup
      // 119: aload 22
      // 11b: lload 7
      // 11d: bipush 1
      // 11e: anewarray 142
      // 121: dup_x2
      // 122: dup_x2
      // 123: pop
      // 124: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 127: bipush 0
      // 128: swap
      // 129: aastore
      // 12a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23328 ]
      // 12d: lload 2
      // 12e: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: aload 22
      // 135: lload 13
      // 137: bipush 1
      // 138: anewarray 142
      // 13b: dup_x2
      // 13c: dup_x2
      // 13d: pop
      // 13e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 141: bipush 0
      // 142: swap
      // 143: aastore
      // 144: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23329 ]
      // 147: lload 2
      // 148: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: aload 22
      // 14f: iload 4
      // 151: i2s
      // 152: iload 5
      // 154: iload 6
      // 156: bipush 3
      // 157: anewarray 142
      // 15a: dup_x1
      // 15b: swap
      // 15c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 15f: bipush 2
      // 160: swap
      // 161: aastore
      // 162: dup_x1
      // 163: swap
      // 164: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 167: bipush 1
      // 168: swap
      // 169: aastore
      // 16a: dup_x1
      // 16b: swap
      // 16c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 16f: bipush 0
      // 170: swap
      // 171: aastore
      // 172: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23330 ]
      // 175: lload 2
      // 176: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: iload 19
      // 17d: lload 15
      // 17f: invokespecial dev/krypton/2l.<init> (IIIIJ)V
      // 182: astore 23
      // 184: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1913 ]
      // 187: aload 21
      // 189: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23331 ]
      // 18c: lload 2
      // 18d: invokedynamic g (Ljava/lang/Object;JJ)D bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 192: dadd
      // 193: dstore 24
      // 195: aload 21
      // 197: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23332 ]
      // 19a: lload 2
      // 19b: invokedynamic g (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23333 ]
      // 1a3: lload 2
      // 1a4: invokedynamic g (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: astore 26
      // 1ab: aload 26
      // 1ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23334 ]
      // 1b0: lload 2
      // 1b1: invokedynamic g (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b6: ifeq 2aa
      // 1b9: aload 26
      // 1bb: aload 17
      // 1bd: ifnonnull 0ec
      // 1c0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23335 ]
      // 1c3: lload 2
      // 1c4: invokedynamic g (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c9: checkcast net/minecraft/class_1923
      // 1cc: astore 27
      // 1ce: aload 17
      // 1d0: aload 1
      // 1d1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23336 ]
      // 1d4: lload 2
      // 1d5: invokedynamic Ý (Ljava/lang/Object;JJ)Ldev/krypton/9x; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1da: aload 27
      // 1dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23337 ]
      // 1df: lload 2
      // 1e0: invokedynamic g (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e5: i2d
      // 1e6: dload 24
      // 1e8: aload 27
      // 1ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23338 ]
      // 1ed: lload 2
      // 1ee: invokedynamic g (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f3: i2d
      // 1f4: aload 27
      // 1f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23339 ]
      // 1f9: lload 2
      // 1fa: invokedynamic g (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ff: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2525 ]
      // 202: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23340 ]
      // 205: lload 2
      // 206: lxor
      // 207: invokedynamic n (IJ)I bsm=dev/krypton/5F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20c: iadd
      // 20d: i2d
      // 20e: dload 24
      // 210: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1914 ]
      // 213: dadd
      // 214: aload 27
      // 216: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23341 ]
      // 219: lload 2
      // 21a: invokedynamic g (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2526 ]
      // 222: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23342 ]
      // 225: lload 2
      // 226: lxor
      // 227: invokedynamic n (IJ)I bsm=dev/krypton/5F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22c: iadd
      // 22d: i2d
      // 22e: aload 23
      // 230: aload 23
      // 232: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23343 ]
      // 235: lload 2
      // 236: invokedynamic T (JJ)Ldev/krypton/1H; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23b: bipush 0
      // 23c: lload 9
      // 23e: bipush 11
      // 240: anewarray 142
      // 243: dup_x2
      // 244: dup_x2
      // 245: pop
      // 246: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 249: bipush 10
      // 24b: swap
      // 24c: aastore
      // 24d: dup_x1
      // 24e: swap
      // 24f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 252: bipush 9
      // 254: swap
      // 255: aastore
      // 256: dup_x1
      // 257: swap
      // 258: bipush 8
      // 25a: swap
      // 25b: aastore
      // 25c: dup_x1
      // 25d: swap
      // 25e: bipush 7
      // 260: swap
      // 261: aastore
      // 262: dup_x1
      // 263: swap
      // 264: bipush 6
      // 266: swap
      // 267: aastore
      // 268: dup_x2
      // 269: dup_x2
      // 26a: pop
      // 26b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 26e: bipush 5
      // 26f: swap
      // 270: aastore
      // 271: dup_x2
      // 272: dup_x2
      // 273: pop
      // 274: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 277: bipush 4
      // 278: swap
      // 279: aastore
      // 27a: dup_x2
      // 27b: dup_x2
      // 27c: pop
      // 27d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 280: bipush 3
      // 281: swap
      // 282: aastore
      // 283: dup_x2
      // 284: dup_x2
      // 285: pop
      // 286: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 289: bipush 2
      // 28a: swap
      // 28b: aastore
      // 28c: dup_x2
      // 28d: dup_x2
      // 28e: pop
      // 28f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 292: bipush 1
      // 293: swap
      // 294: aastore
      // 295: dup_x2
      // 296: dup_x2
      // 297: pop
      // 298: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 29b: bipush 0
      // 29c: swap
      // 29d: aastore
      // 29e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23344 ]
      // 2a1: lload 2
      // 2a2: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a7: ifnull 1ab
      // 2aa: aload 17
      // 2ac: ifnull 0ea
      // 2af: return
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
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic dev/krypton/5F.b J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 15: astore 4
      // 17: aload 0
      // 18: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23345 ]
      // 1b: lload 2
      // 1c: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: aload 4
      // 23: ifnonnull 49
      // 26: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23346 ]
      // 29: lload 2
      // 2a: invokedynamic g (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: ifnonnull 3f
      // 32: goto 39
      // 35: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 38: athrow
      // 39: bipush 0
      // 3a: ireturn
      // 3b: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3e: athrow
      // 3f: aload 0
      // 40: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23347 ]
      // 43: lload 2
      // 44: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23348 ]
      // 4c: lload 2
      // 4d: invokedynamic g (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23349 ]
      // 55: lload 2
      // 56: invokedynamic g (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: astore 5
      // 5d: aload 5
      // 5f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23350 ]
      // 62: lload 2
      // 63: lcmp
      // 64: ifle 78
      // 67: aload 4
      // 69: ifnonnull 78
      // 6c: ifnull 97
      // 6f: goto 76
      // 72: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 75: athrow
      // 76: aload 5
      // 78: getstatic dev/krypton/5F.c Ljava/lang/String;
      // 7b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23351 ]
      // 7e: lload 2
      // 7f: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: aload 4
      // 86: ifnonnull 94
      // 89: ifeq 97
      // 8c: goto 93
      // 8f: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 92: athrow
      // 93: bipush 1
      // 94: goto 98
      // 97: bipush 0
      // 98: ireturn
   }

   private static boolean _/* $VF was: 5*/(long var0, class_2680 var2) {
      var0 = b ^ var0;

      try {
         if (c<"g">(var2, (long)Constants.cl<"c",23352>(), var0) == c<"T">((long)Constants.cl<"c",23353>(), var0)) {
            return true;
         }
      } catch (2Q var3) {
         throw a(var3);
      }

      return false;
   }

   private static boolean _/* $VF was: 4*/(long param0, class_2680 param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/5F.b J
      // 03: lload 0
      // 04: lxor
      // 05: lstore 0
      // 06: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 09: astore 3
      // 0a: aload 2
      // 0b: aload 3
      // 0c: ifnonnull 33
      // 0f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23354 ]
      // 12: lload 0
      // 13: invokedynamic g (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23355 ]
      // 1b: lload 0
      // 1c: invokedynamic T (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: if_acmpeq 70
      // 24: goto 2b
      // 27: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2a: athrow
      // 2b: aload 2
      // 2c: goto 33
      // 2f: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 32: athrow
      // 33: aload 3
      // 34: ifnonnull 5b
      // 37: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23356 ]
      // 3a: lload 0
      // 3b: invokedynamic g (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23357 ]
      // 43: lload 0
      // 44: invokedynamic T (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: if_acmpeq 70
      // 4c: goto 53
      // 4f: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 52: athrow
      // 53: aload 2
      // 54: goto 5b
      // 57: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5a: athrow
      // 5b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23358 ]
      // 5e: lload 0
      // 5f: invokedynamic g (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23359 ]
      // 67: lload 0
      // 68: invokedynamic T (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: if_acmpne 78
      // 70: bipush 1
      // 71: goto 79
      // 74: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 77: athrow
      // 78: bipush 0
      // 79: ireturn
   }

   private static Integer _/* $VF was: 8*/(long param0, int param2, class_1923 param3, Integer param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/5F.b J
      // 03: lload 0
      // 04: lxor
      // 05: lstore 0
      // 06: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 09: astore 5
      // 0b: aload 4
      // 0d: aload 5
      // 0f: ifnonnull 26
      // 12: ifnonnull 24
      // 15: goto 1c
      // 18: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1b: athrow
      // 1c: bipush 0
      // 1d: goto 2f
      // 20: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 23: athrow
      // 24: aload 4
      // 26: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23360 ]
      // 29: lload 0
      // 2a: invokedynamic g (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: iload 2
      // 30: isub
      // 31: istore 6
      // 33: iload 6
      // 35: aload 5
      // 37: ifnonnull 4e
      // 3a: ifgt 4c
      // 3d: goto 44
      // 40: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 43: athrow
      // 44: aconst_null
      // 45: goto 57
      // 48: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4b: athrow
      // 4c: iload 6
      // 4e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23361 ]
      // 51: lload 0
      // 52: invokedynamic $ (IJJ)Ljava/lang/Integer; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: areturn
   }

   private void _/* $VF was: 9*/(class_1923 param1, long param2, int param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/5F.b J
      // 003: lload 2
      // 004: lxor
      // 005: lstore 2
      // 006: lload 2
      // 007: dup2
      // 008: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23362 ]
      // 00b: lxor
      // 00c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23363 ]
      // 00f: land
      // 010: lstore 5
      // 012: dup2
      // 013: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23364 ]
      // 016: lxor
      // 017: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23365 ]
      // 01a: land
      // 01b: lstore 7
      // 01d: pop2
      // 01e: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 021: astore 9
      // 023: aload 0
      // 024: aload 9
      // 026: ifnonnull 05b
      // 029: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23366 ]
      // 02c: lload 2
      // 02d: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: aload 1
      // 033: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23367 ]
      // 036: lload 2
      // 037: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: pop
      // 03d: iload 4
      // 03f: aload 0
      // 040: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23368 ]
      // 043: lload 2
      // 044: invokedynamic Ý (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049: if_icmpne 0b3
      // 04c: goto 053
      // 04f: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 052: athrow
      // 053: aload 0
      // 054: goto 05b
      // 057: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 05a: athrow
      // 05b: aload 9
      // 05d: lload 2
      // 05e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23369 ]
      // 061: lcmp
      // 062: ifge 094
      // 065: ifnonnull 092
      // 068: lload 5
      // 06a: bipush 1
      // 06b: anewarray 142
      // 06e: dup_x2
      // 06f: dup_x2
      // 070: pop
      // 071: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 074: bipush 0
      // 075: swap
      // 076: aastore
      // 077: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23370 ]
      // 07a: lload 2
      // 07b: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: ifeq 0b3
      // 083: goto 08a
      // 086: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 089: athrow
      // 08a: aload 0
      // 08b: goto 092
      // 08e: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 091: athrow
      // 092: aload 9
      // 094: ifnonnull 0b9
      // 097: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23371 ]
      // 09a: lload 2
      // 09b: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23372 ]
      // 0a3: lload 2
      // 0a4: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: ifnonnull 0b8
      // 0ac: goto 0b3
      // 0af: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b2: athrow
      // 0b3: return
      // 0b4: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b7: athrow
      // 0b8: aload 0
      // 0b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23373 ]
      // 0bc: lload 2
      // 0bd: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: aload 9
      // 0c4: ifnonnull 106
      // 0c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23374 ]
      // 0ca: lload 2
      // 0cb: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: aload 1
      // 0d1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23375 ]
      // 0d4: lload 2
      // 0d5: invokedynamic Ý (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: aload 1
      // 0db: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23376 ]
      // 0de: lload 2
      // 0df: invokedynamic Ý (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23377 ]
      // 0e7: lload 2
      // 0e8: invokedynamic g (Ljava/lang/Object;IIJJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: ifne 0fc
      // 0f0: goto 0f7
      // 0f3: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0f6: athrow
      // 0f7: return
      // 0f8: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0fb: athrow
      // 0fc: aload 0
      // 0fd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23378 ]
      // 100: lload 2
      // 101: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23379 ]
      // 109: lload 2
      // 10a: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: aload 1
      // 110: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23380 ]
      // 113: lload 2
      // 114: invokedynamic Ý (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: aload 1
      // 11a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23381 ]
      // 11d: lload 2
      // 11e: invokedynamic Ý (Ljava/lang/Object;JJ)I bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23382 ]
      // 126: lload 2
      // 127: invokedynamic g (Ljava/lang/Object;IIJJ)Lnet/minecraft/class_2818; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: astore 10
      // 12e: aload 9
      // 130: ifnonnull 174
      // 133: aload 10
      // 135: ifnonnull 144
      // 138: goto 13f
      // 13b: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 13e: athrow
      // 13f: return
      // 140: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 143: athrow
      // 144: aload 0
      // 145: aload 1
      // 146: aload 10
      // 148: iload 4
      // 14a: lload 7
      // 14c: bipush 4
      // 14d: anewarray 142
      // 150: dup_x2
      // 151: dup_x2
      // 152: pop
      // 153: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 156: bipush 3
      // 157: swap
      // 158: aastore
      // 159: dup_x1
      // 15a: swap
      // 15b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 15e: bipush 2
      // 15f: swap
      // 160: aastore
      // 161: dup_x1
      // 162: swap
      // 163: bipush 1
      // 164: swap
      // 165: aastore
      // 166: dup_x1
      // 167: swap
      // 168: bipush 0
      // 169: swap
      // 16a: aastore
      // 16b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23383 ]
      // 16e: lload 2
      // 16f: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: return
   }

   private void _/* $VF was: 2*/(long param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/5F.b J
      // 03: lload 1
      // 04: lxor
      // 05: lstore 1
      // 06: lload 1
      // 07: dup2
      // 08: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23384 ]
      // 0b: lxor
      // 0c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23385 ]
      // 0f: land
      // 10: lstore 3
      // 11: dup2
      // 12: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23386 ]
      // 15: lxor
      // 16: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23387 ]
      // 19: land
      // 1a: lstore 5
      // 1c: pop2
      // 1d: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 20: astore 7
      // 22: aload 0
      // 23: aload 7
      // 25: ifnonnull 4e
      // 28: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23388 ]
      // 2b: lload 1
      // 2c: invokedynamic Ý (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: lload 5
      // 33: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23389 ]
      // 36: lload 1
      // 37: invokedynamic g (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: ifeq 65
      // 3f: goto 46
      // 42: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 45: athrow
      // 46: aload 0
      // 47: goto 4e
      // 4a: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4d: athrow
      // 4e: lload 3
      // 4f: bipush 1
      // 50: anewarray 142
      // 53: dup_x2
      // 54: dup_x2
      // 55: pop
      // 56: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 59: bipush 0
      // 5a: swap
      // 5b: aastore
      // 5c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23390 ]
      // 5f: lload 1
      // 60: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: return
   }

   private Boolean _/* $VF was: 1*/(long var1) {
      var1 = b ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",23391>()) & (long)Constants.cl<"c",23392>();
      String[] var5 = 7e.3();

      try {
         boolean var10000 = c<"g">(c<"Ý">(this, (long)Constants.cl<"c",23393>(), var1), var3, (long)Constants.cl<"c",23394>(), var1);
         if (var5 != null) {
            return c<"$">(var10000, (long)Constants.cl<"c",23395>(), var1);
         }

         if (!var10000) {
            return c<"$">(true, (long)Constants.cl<"c",23395>(), var1);
         }
      } catch (2Q var6) {
         throw a(var6);
      }

      return c<"$">(false, (long)Constants.cl<"c",23395>(), var1);
   }

   private Boolean _/* $VF was: 7*/(4j param1, long param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/5F.b J
      // 03: lload 2
      // 04: lxor
      // 05: lstore 2
      // 06: lload 2
      // 07: dup2
      // 08: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23396 ]
      // 0b: lxor
      // 0c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23397 ]
      // 0f: land
      // 10: lstore 4
      // 12: pop2
      // 13: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 16: astore 6
      // 18: aload 0
      // 19: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23398 ]
      // 1c: lload 2
      // 1d: invokedynamic Ý (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: aload 6
      // 24: ifnonnull 44
      // 27: lload 4
      // 29: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23399 ]
      // 2c: lload 2
      // 2d: invokedynamic g (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: ifeq 62
      // 35: goto 3c
      // 38: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3b: athrow
      // 3c: aload 1
      // 3d: goto 44
      // 40: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 43: athrow
      // 44: lload 4
      // 46: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23400 ]
      // 49: lload 2
      // 4a: invokedynamic g (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: aload 6
      // 51: ifnonnull 5f
      // 54: ifeq 62
      // 57: goto 5e
      // 5a: invokestatic dev/krypton/5F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5d: athrow
      // 5e: bipush 1
      // 5f: goto 63
      // 62: bipush 0
      // 63: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23401 ]
      // 66: lload 2
      // 67: invokedynamic $ (ZJJ)Ljava/lang/Boolean; bsm=dev/krypton/5F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: areturn
   }

   static {
      a.b804821ee8d998c32.a.init(5F.class, 34);
      long var19 = b ^ 102294995924019L;
      b();
      Cipher var16;
      Cipher var10000 = var16 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var19 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var17 = 1; var17 < 8; var17++) {
         var10003[var17] = (byte)(var19 << var17 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var18 = var16.doFinal("\u0080ú\u0098;rXî×®1Wf\u009f¹\u0010@".getBytes("ISO-8859-1"));
      String var29 = a(var18).intern();
      int var10001 = -1;
      c = var29;
      i = new HashMap(13);
      Cipher var5;
      var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var19 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var6 = 1; var6 < 8; var6++) {
         var10003[var6] = (byte)(var19 << var6 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var11 = new long[63];
      int var8 = 0;
      String var9 = "/\u0091ô×¢á®\u0005§¥\u0084¬\u0093ý0b¦ÿ\tX\u001d\u00889+\u0016Ð]õ¹©±B\u0082Ë6;e\u0088\u008d÷Tyr)\u009b9\u0003\u0097ß\u0096\u0097ì\u00951\u0007b\u0093Ã\u008aà\u008fÝ\t=r·\u000b\u0099hÒ\u0011\u0082óõ\u008a\u0019é\u0012½Ò»É¨\u009dª,ª\u009e\u008c[®×ÒÂc2\u008c÷¯ÙP\u0095xàbï±0o§ËÏ1$CÓ\u0007Ö\b\u0096\u008dB~ó`T\u0096\u000fð\u00981!J\u0007M»\fáQ\u0082å\u0089\u0093~»ÆúS¨\u0094bâÑÌû!w*\u0012M\u0087\u0089a·Ý\u001ehBµðV\u0011®0àZGËÖù¾\u009eÆã\u001d·Ù¡£\u001c/¡\u0097n\u0013ZÇ¹\u0014'\u0012Ö~\u009fJ\u008a\u00ad\u009dD\u001e~©\u009dË6V©æ#ABÅ\u0010÷\u008f¹|,íû^Á:óV\u0094×ïòÀC\t=\u0082ô\u0098¾²âC8×i¨Úsh\u0089\u0010®èò¥\u0095=¹\r\u008dV¬¦÷©[zÆ\u0096È$æ\u001e\u008b\u009e\u009eÕ¸\u0019Òì\u0097]\u000eüI(½3r0\u008f3÷tú\u0003VtË(SËÐ\u0017\u000b\u0016\u009b@so·¯É=\u00042þj>\u008a²8ù£´Zé\u0017\u0016\u001døé°â\u0011ô%lSÝ\u0097Éþ]é¢S\u0004{?\u0012\u0093f^Ëö%¢\u0084«S×ù\u0001\u0095\u0005T³qÕ÷q\u001a\u001cýã¢âdÿfÂ\u0001-¢\u0002dúC%\u009a\u0092N×Õ`%È7aUV\u009f-ïi\u0019\u00904*\u000e3\u009b)8÷z\u009a(jE\tÊÎ-o\u0013\u0097°\u0019¥\u000fXò©7ÎÄBc\u0013kGw\u0014`µ]tö\rAÂV\u0000\"\u000e\f\u0014Þ\u0087Hm¿L«ã\u009d\u008e|÷t\u0016v.æ\t\u009bí";
      int var10 = "/\u0091ô×¢á®\u0005§¥\u0084¬\u0093ý0b¦ÿ\tX\u001d\u00889+\u0016Ð]õ¹©±B\u0082Ë6;e\u0088\u008d÷Tyr)\u009b9\u0003\u0097ß\u0096\u0097ì\u00951\u0007b\u0093Ã\u008aà\u008fÝ\t=r·\u000b\u0099hÒ\u0011\u0082óõ\u008a\u0019é\u0012½Ò»É¨\u009dª,ª\u009e\u008c[®×ÒÂc2\u008c÷¯ÙP\u0095xàbï±0o§ËÏ1$CÓ\u0007Ö\b\u0096\u008dB~ó`T\u0096\u000fð\u00981!J\u0007M»\fáQ\u0082å\u0089\u0093~»ÆúS¨\u0094bâÑÌû!w*\u0012M\u0087\u0089a·Ý\u001ehBµðV\u0011®0àZGËÖù¾\u009eÆã\u001d·Ù¡£\u001c/¡\u0097n\u0013ZÇ¹\u0014'\u0012Ö~\u009fJ\u008a\u00ad\u009dD\u001e~©\u009dË6V©æ#ABÅ\u0010÷\u008f¹|,íû^Á:óV\u0094×ïòÀC\t=\u0082ô\u0098¾²âC8×i¨Úsh\u0089\u0010®èò¥\u0095=¹\r\u008dV¬¦÷©[zÆ\u0096È$æ\u001e\u008b\u009e\u009eÕ¸\u0019Òì\u0097]\u000eüI(½3r0\u008f3÷tú\u0003VtË(SËÐ\u0017\u000b\u0016\u009b@so·¯É=\u00042þj>\u008a²8ù£´Zé\u0017\u0016\u001døé°â\u0011ô%lSÝ\u0097Éþ]é¢S\u0004{?\u0012\u0093f^Ëö%¢\u0084«S×ù\u0001\u0095\u0005T³qÕ÷q\u001a\u001cýã¢âdÿfÂ\u0001-¢\u0002dúC%\u009a\u0092N×Õ`%È7aUV\u009f-ïi\u0019\u00904*\u000e3\u009b)8÷z\u009a(jE\tÊÎ-o\u0013\u0097°\u0019¥\u000fXò©7ÎÄBc\u0013kGw\u0014`µ]tö\rAÂV\u0000\"\u000e\f\u0014Þ\u0087Hm¿L«ã\u009d\u008e|÷t\u0016v.æ\t\u009bí"
         .length();
      byte var7 = 0;

      label39:
      while (true) {
         var10001 = var7;
         var7 += 8;
         byte[] var12 = var9.substring(var10001, var7).getBytes("ISO-8859-1");
         long[] var23 = var11;
         var10001 = var8++;
         long var31 = (var12[0] & 255L) << 56
            | (var12[1] & 255L) << 48
            | (var12[2] & 255L) << 40
            | (var12[3] & 255L) << 32
            | (var12[4] & 255L) << 24
            | (var12[5] & 255L) << 16
            | (var12[6] & 255L) << 8
            | var12[7] & 255L;
         byte var36 = -1;

         while (true) {
            long var13 = var31;
            byte[] var15 = var5.doFinal(
               new byte[]{
                  (byte)(var13 >>> 56),
                  (byte)(var13 >>> 48),
                  (byte)(var13 >>> 40),
                  (byte)(var13 >>> 32),
                  (byte)(var13 >>> 24),
                  (byte)(var13 >>> 16),
                  (byte)(var13 >>> 8),
                  (byte)var13
               }
            );
            long var39 = (var15[0] & 255L) << 56
               | (var15[1] & 255L) << 48
               | (var15[2] & 255L) << 40
               | (var15[3] & 255L) << 32
               | (var15[4] & 255L) << 24
               | (var15[5] & 255L) << 16
               | (var15[6] & 255L) << 8
               | var15[7] & 255L;
            switch (var36) {
               case 0:
                  var23[var10001] = var39;
                  if (var7 >= var10) {
                     d = var11;
                     e = new Integer[63];
                     3 = a<"n">(25755, var19 ^ 5743597825125450591L);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var19 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var19 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = -5429666189186120174L;
                     byte[] var4 = var0.doFinal(
                        new byte[]{
                           (byte)(var2 >>> 56),
                           (byte)(var2 >>> 48),
                           (byte)(var2 >>> 40),
                           (byte)(var2 >>> 32),
                           (byte)(var2 >>> 24),
                           (byte)(var2 >>> 16),
                           (byte)(var2 >>> 8),
                           (byte)var2
                        }
                     );
                     long var34 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     byte var28 = -1;
                     j = var34;
                     1B = c<"$">(-4958038405980742027L, var19);
                     return;
                  }
                  break;
               default:
                  var23[var10001] = var39;
                  if (var7 < var10) {
                     continue label39;
                  }

                  var9 = ".ÊÏt¦ó>½\u001d?1yK;¯\u0082";
                  var10 = ".ÊÏt¦ó>½\u001d?1yK;¯\u0082".length();
                  var7 = 0;
            }

            byte var27 = var7;
            var7 += 8;
            var12 = var9.substring(var27, var7).getBytes("ISO-8859-1");
            var23 = var11;
            var10001 = var8++;
            var31 = (var12[0] & 255L) << 56
               | (var12[1] & 255L) << 48
               | (var12[2] & 255L) << 40
               | (var12[3] & 255L) << 32
               | (var12[4] & 255L) << 24
               | (var12[5] & 255L) << 16
               | (var12[6] & 255L) << 8
               | var12[7] & 255L;
            var36 = 0;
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
         if ((var5 = (int)Constants.ci<"c",2527>() & var0[var4]) < 192) {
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",23402>()) ^ (int)Constants.ci<"c",2528>();
      if (e[var3] == null) {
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
         long var5 = d[var3];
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
         Object[] var9 = (Object[])i.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",13591>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",13592>()),
                  new IvParameterSpec(new byte[8])
               };
               i.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException((String)Constants.cs<"c",13593>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",2529>()) << 24
            | (var10[5] & (int)Constants.ci<"c",2530>()) << 16
            | (var10[6] & (int)Constants.ci<"c",2531>()) << 8
            | var10[7] & (int)Constants.ci<"c",2532>();
         e[var3] = var15;
      }

      return e[var3];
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
            (String)Constants.cs<"c",13594>() + (String)Constants.cs<"c",13595>() + var1 + (String)Constants.cs<"c",13596>() + var2.toString(), var5
         );
      }
   }

   private static native int e(long var0, long var2);

   private static void b() {
      Object[] var10000 = k;
      k[0] = (String)Constants.cs<"c",13597>();
      var10000[1] = int.class;
      o[1] = (String)Constants.cs<"c",13598>();
      var10000[2] = (String)Constants.cs<"c",13599>();
      var10000[3] = (String)Constants.cs<"c",13600>();
      var10000[4] = (String)Constants.cs<"c",13601>();
      var10000[5] = (String)Constants.cs<"c",13602>();
      var10000[6] = (String)Constants.cs<"c",13603>();
      var10000[7] = (String)Constants.cs<"c",13604>();
      var10000[8] = (String)Constants.cs<"c",13605>();
      var10000[9] = boolean.class;
      o[9] = (String)Constants.cs<"c",13606>();
      var10000[10] = (String)Constants.cs<"c",13607>();
      var10000[11] = (String)Constants.cs<"c",13608>();
      var10000[12] = void.class;
      o[12] = (String)Constants.cs<"c",13609>();
      var10000[13] = (String)Constants.cs<"c",13610>();
      var10000[14] = (String)Constants.cs<"c",13611>();
      var10000[15] = (String)Constants.cs<"c",13612>();
      var10000[16] = (String)Constants.cs<"c",13613>();
      var10000[17] = (String)Constants.cs<"c",13614>();
      var10000[18] = (String)Constants.cs<"c",13615>();
      var10000[19] = (String)Constants.cs<"c",13616>();
      var10000[20] = (String)Constants.cs<"c",13617>();
      var10000[21] = (String)Constants.cs<"c",13618>();
      var10000[22] = (String)Constants.cs<"c",13619>();
      var10000[23] = (String)Constants.cs<"c",13620>();
      var10000[24] = (String)Constants.cs<"c",13621>();
      var10000[25] = (String)Constants.cs<"c",13622>();
      var10000[26] = (String)Constants.cs<"c",13623>();
      var10000[27] = (String)Constants.cs<"c",13624>();
      var10000[28] = (String)Constants.cs<"c",13625>();
      var10000[29] = (String)Constants.cs<"c",13626>();
      var10000[30] = (String)Constants.cs<"c",13627>();
      var10000[31] = (String)Constants.cs<"c",13628>();
      var10000[32] = (String)Constants.cs<"c",13629>();
      var10000[33] = (String)Constants.cs<"c",13630>();
      var10000[34] = (String)Constants.cs<"c",13631>();
      var10000[35] = long.class;
      o[35] = (String)Constants.cs<"c",13632>();
      var10000[36] = (String)Constants.cs<"c",13633>();
      var10000[37] = (String)Constants.cs<"c",13634>();
      var10000[38] = (String)Constants.cs<"c",13635>();
      var10000[39] = (String)Constants.cs<"c",13636>();
      var10000[40] = (String)Constants.cs<"c",13637>();
      var10000[41] = (String)Constants.cs<"c",13638>();
      var10000[42] = (String)Constants.cs<"c",13639>();
      var10000[43] = (String)Constants.cs<"c",13640>();
      var10000[44] = (String)Constants.cs<"c",13641>();
      var10000[45] = (String)Constants.cs<"c",13642>();
      var10000[46] = (String)Constants.cs<"c",13643>();
      var10000[47] = (String)Constants.cs<"c",13644>();
      var10000[48] = (String)Constants.cs<"c",13645>();
      var10000[49] = (String)Constants.cs<"c",13646>();
      var10000[50] = (String)Constants.cs<"c",13647>();
      var10000[51] = (String)Constants.cs<"c",13648>();
      var10000[52] = (String)Constants.cs<"c",13649>();
      var10000[53] = (String)Constants.cs<"c",13650>();
      var10000[54] = (String)Constants.cs<"c",13651>();
      var10000[55] = (String)Constants.cs<"c",13652>();
      var10000[56] = (String)Constants.cs<"c",13653>();
      var10000[57] = (String)Constants.cs<"c",13654>();
      var10000[58] = (String)Constants.cs<"c",13655>();
      var10000[59] = (String)Constants.cs<"c",13656>();
      var10000[60] = (String)Constants.cs<"c",13657>();
      var10000[61] = (String)Constants.cs<"c",13658>();
      var10000[62] = (String)Constants.cs<"c",13659>();
      var10000[63] = (String)Constants.cs<"c",13660>();
      var10000[64] = double.class;
      o[64] = (String)Constants.cs<"c",13661>();
      var10000[65] = (String)Constants.cs<"c",13662>();
      var10000[66] = (String)Constants.cs<"c",13663>();
      var10000[67] = (String)Constants.cs<"c",13664>();
      var10000[68] = (String)Constants.cs<"c",13665>();
      var10000[69] = (String)Constants.cs<"c",13666>();
      var10000[70] = (String)Constants.cs<"c",13667>();
      var10000[71] = (String)Constants.cs<"c",13668>();
      var10000[72] = (String)Constants.cs<"c",13669>();
      var10000[73] = (String)Constants.cs<"c",13670>();
      var10000[74] = (String)Constants.cs<"c",13671>();
      var10000[75] = (String)Constants.cs<"c",13672>();
      var10000[76] = (String)Constants.cs<"c",13673>();
      var10000[77] = (String)Constants.cs<"c",13674>();
      var10000[78] = (String)Constants.cs<"c",13675>();
      var10000[79] = (String)Constants.cs<"c",13676>();
      var10000[80] = (String)Constants.cs<"c",13677>();
      var10000[81] = (String)Constants.cs<"c",13678>();
      var10000[82] = (String)Constants.cs<"c",13679>();
      var10000[83] = (String)Constants.cs<"c",13680>();
      var10000[84] = (String)Constants.cs<"c",13681>();
      var10000[85] = (String)Constants.cs<"c",13682>();
      var10000[86] = (String)Constants.cs<"c",13683>();
      var10000[87] = (String)Constants.cs<"c",13684>();
      var10000[88] = (String)Constants.cs<"c",13685>();
      var10000[89] = (String)Constants.cs<"c",13686>();
      var10000[90] = (String)Constants.cs<"c",13687>();
      var10000[91] = (String)Constants.cs<"c",13688>();
      var10000[92] = (String)Constants.cs<"c",13689>();
      var10000[93] = (String)Constants.cs<"c",13690>();
      var10000[94] = (String)Constants.cs<"c",13691>();
      var10000[95] = (String)Constants.cs<"c",13692>();
      var10000[96] = (String)Constants.cs<"c",13693>();
      var10000[97] = (String)Constants.cs<"c",13694>();
      var10000[98] = (String)Constants.cs<"c",13695>();
      var10000[99] = (String)Constants.cs<"c",13696>();
      var10000[100] = (String)Constants.cs<"c",13697>();
      var10000[101] = (String)Constants.cs<"c",13698>();
      var10000[102] = (String)Constants.cs<"c",13699>();
      var10000[103] = (String)Constants.cs<"c",13700>();
      var10000[104] = (String)Constants.cs<"c",13701>();
      var10000[105] = (String)Constants.cs<"c",13702>();
      var10000[106] = (String)Constants.cs<"c",13703>();
      var10000[107] = (String)Constants.cs<"c",13704>();
      var10000[108] = (String)Constants.cs<"c",13705>();
      var10000[109] = (String)Constants.cs<"c",13706>();
      var10000[110] = (String)Constants.cs<"c",13707>();
      var10000[111] = (String)Constants.cs<"c",13708>();
      var10000[112] = (String)Constants.cs<"c",13709>();
      var10000[113] = (String)Constants.cs<"c",13710>();
      var10000[114] = (String)Constants.cs<"c",13711>();
      var10000[115] = (String)Constants.cs<"c",13712>();
      var10000[116] = (String)Constants.cs<"c",13713>();
      var10000[117] = (String)Constants.cs<"c",13714>();
      var10000[118] = (String)Constants.cs<"c",13715>();
      var10000[119] = (String)Constants.cs<"c",13716>();
      var10000[120] = (String)Constants.cs<"c",13717>();
      var10000[121] = (String)Constants.cs<"c",13718>();
      var10000[122] = (String)Constants.cs<"c",13719>();
      var10000[123] = (String)Constants.cs<"c",13720>();
      var10000[124] = (String)Constants.cs<"c",13721>();
      var10000[125] = (String)Constants.cs<"c",13722>();
      var10000[126] = (String)Constants.cs<"c",13723>();
      var10000[127] = (String)Constants.cs<"c",13724>();
      var10000[128] = (String)Constants.cs<"c",13725>();
      var10000[129] = (String)Constants.cs<"c",13726>();
      var10000[130] = (String)Constants.cs<"c",13727>();
      var10000[131] = (String)Constants.cs<"c",13728>();
      var10000[132] = (String)Constants.cs<"c",13729>();
      var10000[133] = (String)Constants.cs<"c",13730>();
      var10000[134] = (String)Constants.cs<"c",13731>();
      var10000[135] = (String)Constants.cs<"c",13732>();
      var10000[136] = (String)Constants.cs<"c",13733>();
      var10000[137] = (String)Constants.cs<"c",13734>();
      var10000[138] = (String)Constants.cs<"c",13735>();
      var10000[139] = (String)Constants.cs<"c",13736>();
      var10000[140] = (String)Constants.cs<"c",13737>();
      var10000[141] = (String)Constants.cs<"c",13738>();
      var10000[142] = (String)Constants.cs<"c",13739>();
      var10000[143] = (String)Constants.cs<"c",13740>();
      var10000[144] = (String)Constants.cs<"c",13741>();
      var10000[145] = (String)Constants.cs<"c",13742>();
      var10000[146] = (String)Constants.cs<"c",13743>();
      var10000[147] = (String)Constants.cs<"c",13744>();
      var10000[148] = (String)Constants.cs<"c",13745>();
      var10000[149] = (String)Constants.cs<"c",13746>();
      var10000[150] = (String)Constants.cs<"c",13747>();
      var10000[151] = (String)Constants.cs<"c",13748>();
      var10000[152] = (String)Constants.cs<"c",13749>();
      var10000[153] = (String)Constants.cs<"c",13750>();
      var10000[154] = (String)Constants.cs<"c",13751>();
      var10000[155] = (String)Constants.cs<"c",13752>();
      var10000[156] = (String)Constants.cs<"c",13753>();
      var10000[157] = (String)Constants.cs<"c",13754>();
      var10000[158] = (String)Constants.cs<"c",13755>();
      var10000[159] = (String)Constants.cs<"c",13756>();
      var10000[160] = (String)Constants.cs<"c",13757>();
      var10000[161] = (String)Constants.cs<"c",13758>();
      var10000[162] = (String)Constants.cs<"c",13759>();
      var10000[163] = (String)Constants.cs<"c",13760>();
      var10000[164] = (String)Constants.cs<"c",13761>();
      var10000[165] = (String)Constants.cs<"c",13762>();
      var10000[166] = (String)Constants.cs<"c",13763>();
      var10000[167] = (String)Constants.cs<"c",13764>();
      var10000[168] = (String)Constants.cs<"c",13765>();
      var10000[169] = (String)Constants.cs<"c",13766>();
      var10000[170] = (String)Constants.cs<"c",13767>();
      var10000[171] = (String)Constants.cs<"c",13768>();
      var10000[172] = (String)Constants.cs<"c",13769>();
      var10000[173] = (String)Constants.cs<"c",13770>();
      var10000[174] = (String)Constants.cs<"c",13771>();
      var10000[175] = (String)Constants.cs<"c",13772>();
      var10000[176] = (String)Constants.cs<"c",13773>();
      var10000[177] = (String)Constants.cs<"c",13774>();
      var10000[178] = (String)Constants.cs<"c",13775>();
      var10000[179] = (String)Constants.cs<"c",13776>();
      var10000[180] = (String)Constants.cs<"c",13777>();
      var10000[181] = (String)Constants.cs<"c",13778>();
      var10000[182] = (String)Constants.cs<"c",13779>();
      var10000[183] = (String)Constants.cs<"c",13780>();
      var10000[184] = (String)Constants.cs<"c",13781>();
      var10000[185] = (String)Constants.cs<"c",13782>();
      var10000[186] = (String)Constants.cs<"c",13783>();
      var10000[187] = (String)Constants.cs<"c",13784>();
      var10000[188] = (String)Constants.cs<"c",13785>();
      var10000[189] = (String)Constants.cs<"c",13786>();
      var10000[190] = (String)Constants.cs<"c",13787>();
      var10000[191] = (String)Constants.cs<"c",13788>();
      var10000[192] = (String)Constants.cs<"c",13789>();
      var10000[193] = (String)Constants.cs<"c",13790>();
      var10000[194] = (String)Constants.cs<"c",13791>();
      var10000[195] = (String)Constants.cs<"c",13792>();
      var10000[196] = (String)Constants.cs<"c",13793>();
      var10000[197] = (String)Constants.cs<"c",13794>();
      var10000[198] = (String)Constants.cs<"c",13795>();
      var10000[199] = (String)Constants.cs<"c",13796>();
      var10000[200] = (String)Constants.cs<"c",13797>();
      var10000[201] = (String)Constants.cs<"c",13798>();
      var10000[202] = (String)Constants.cs<"c",13799>();
      var10000[203] = (String)Constants.cs<"c",13800>();
      var10000[204] = (String)Constants.cs<"c",13801>();
      var10000[205] = (String)Constants.cs<"c",13802>();
      var10000[206] = (String)Constants.cs<"c",13803>();
      var10000[207] = (String)Constants.cs<"c",13804>();
      var10000[208] = (String)Constants.cs<"c",13805>();
      var10000[209] = (String)Constants.cs<"c",13806>();
      var10000[210] = (String)Constants.cs<"c",13807>();
      var10000[211] = (String)Constants.cs<"c",13808>();
      var10000[212] = (String)Constants.cs<"c",13809>();
      var10000[213] = (String)Constants.cs<"c",13810>();
      var10000[214] = (String)Constants.cs<"c",13811>();
      var10000[215] = (String)Constants.cs<"c",13812>();
      var10000[216] = (String)Constants.cs<"c",13813>();
      var10000[217] = (String)Constants.cs<"c",13814>();
      var10000[218] = (String)Constants.cs<"c",13815>();
      var10000[219] = (String)Constants.cs<"c",13816>();
      var10000[220] = (String)Constants.cs<"c",13817>();
      var10000[221] = (String)Constants.cs<"c",13818>();
      var10000[222] = (String)Constants.cs<"c",13819>();
      var10000[223] = (String)Constants.cs<"c",13820>();
      var10000[224] = (String)Constants.cs<"c",13821>();
      var10000[225] = (String)Constants.cs<"c",13822>();
      var10000[226] = (String)Constants.cs<"c",13823>();
      var10000[227] = (String)Constants.cs<"c",13824>();
      var10000[228] = (String)Constants.cs<"c",13825>();
      var10000[229] = (String)Constants.cs<"c",13826>();
      var10000[230] = (String)Constants.cs<"c",13827>();
      var10000[231] = (String)Constants.cs<"c",13828>();
      var10000[232] = (String)Constants.cs<"c",13829>();
      var10000[233] = (String)Constants.cs<"c",13830>();
      var10000[234] = (String)Constants.cs<"c",13831>();
      var10000[235] = (String)Constants.cs<"c",13832>();
      var10000[236] = (String)Constants.cs<"c",13833>();
      var10000[237] = (String)Constants.cs<"c",13834>();
      var10000[238] = (String)Constants.cs<"c",13835>();
      var10000[239] = (String)Constants.cs<"c",13836>();
      var10000[240] = (String)Constants.cs<"c",13837>();
      var10000[241] = (String)Constants.cs<"c",13838>();
      var10000[242] = (String)Constants.cs<"c",13839>();
      var10000[243] = (String)Constants.cs<"c",13840>();
      var10000[244] = (String)Constants.cs<"c",13841>();
      var10000[245] = (String)Constants.cs<"c",13842>();
      var10000[246] = (String)Constants.cs<"c",13843>();
      var10000[247] = (String)Constants.cs<"c",13844>();
      var10000[248] = (String)Constants.cs<"c",13845>();
      var10000[249] = (String)Constants.cs<"c",13846>();
      var10000[250] = (String)Constants.cs<"c",13847>();
      var10000[251] = (String)Constants.cs<"c",13848>();
      var10000[252] = (String)Constants.cs<"c",13849>();
      var10000[253] = (String)Constants.cs<"c",13850>();
      var10000[254] = (String)Constants.cs<"c",13851>();
      var10000[(int)Constants.ci<"c",2533>()] = (String)Constants.cs<"c",13852>();
      var10000[(int)Constants.ci<"c",2534>()] = (String)Constants.cs<"c",13853>();
      var10000[(int)Constants.ci<"c",2535>()] = (String)Constants.cs<"c",13854>();
      var10000[(int)Constants.ci<"c",2536>()] = (String)Constants.cs<"c",13855>();
      var10000[(int)Constants.ci<"c",2537>()] = (String)Constants.cs<"c",13856>();
      var10000[(int)Constants.ci<"c",2538>()] = (String)Constants.cs<"c",13857>();
      var10000[(int)Constants.ci<"c",2539>()] = (String)Constants.cs<"c",13858>();
      var10000[(int)Constants.ci<"c",2540>()] = (String)Constants.cs<"c",13859>();
      var10000[(int)Constants.ci<"c",2541>()] = (String)Constants.cs<"c",13860>();
      var10000[(int)Constants.ci<"c",2542>()] = (String)Constants.cs<"c",13861>();
      var10000[(int)Constants.ci<"c",2543>()] = (String)Constants.cs<"c",13862>();
      var10000[(int)Constants.ci<"c",2544>()] = (String)Constants.cs<"c",13863>();
      var10000[(int)Constants.ci<"c",2545>()] = (String)Constants.cs<"c",13864>();
      var10000[(int)Constants.ci<"c",2546>()] = (String)Constants.cs<"c",13865>();
      var10000[(int)Constants.ci<"c",2547>()] = (String)Constants.cs<"c",13866>();
      var10000[(int)Constants.ci<"c",2548>()] = (String)Constants.cs<"c",13867>();
      var10000[(int)Constants.ci<"c",2549>()] = (String)Constants.cs<"c",13868>();
      var10000[(int)Constants.ci<"c",2550>()] = (String)Constants.cs<"c",13869>();
      var10000[(int)Constants.ci<"c",2551>()] = (String)Constants.cs<"c",13870>();
      var10000[(int)Constants.ci<"c",2552>()] = (String)Constants.cs<"c",13871>();
      var10000[(int)Constants.ci<"c",2553>()] = (String)Constants.cs<"c",13872>();
      var10000[(int)Constants.ci<"c",2554>()] = (String)Constants.cs<"c",13873>();
      var10000[(int)Constants.ci<"c",2555>()] = (String)Constants.cs<"c",13874>();
      var10000[(int)Constants.ci<"c",2556>()] = (String)Constants.cs<"c",13875>();
      var10000[(int)Constants.ci<"c",2557>()] = (String)Constants.cs<"c",13876>();
      var10000[(int)Constants.ci<"c",2558>()] = (String)Constants.cs<"c",13877>();
      var10000[(int)Constants.ci<"c",2559>()] = (String)Constants.cs<"c",13878>();
      var10000[(int)Constants.ci<"c",2560>()] = (String)Constants.cs<"c",13879>();
      var10000[(int)Constants.ci<"c",2561>()] = (String)Constants.cs<"c",13880>();
      var10000[(int)Constants.ci<"c",2562>()] = (String)Constants.cs<"c",13881>();
      var10000[(int)Constants.ci<"c",2563>()] = (String)Constants.cs<"c",13882>();
      var10000[(int)Constants.ci<"c",2564>()] = (String)Constants.cs<"c",13883>();
      var10000[(int)Constants.ci<"c",2565>()] = (String)Constants.cs<"c",13884>();
      var10000[(int)Constants.ci<"c",2566>()] = (String)Constants.cs<"c",13885>();
      var10000[(int)Constants.ci<"c",2567>()] = (String)Constants.cs<"c",13886>();
      var10000[(int)Constants.ci<"c",2568>()] = (String)Constants.cs<"c",13887>();
      var10000[(int)Constants.ci<"c",2569>()] = (String)Constants.cs<"c",13888>();
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = k[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(o[var4]);
            k[var4] = var5;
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = o[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               k[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     k[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",13889>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",13890>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",23403>(), 0L);
            }
         }
      }
   }

   private static native Method c(Class var0, String var1, Class var2, int var3, Class[] var4);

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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = o[var4];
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
               k[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",13891>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",23404>(), 0L);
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
                     k[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",13892>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",13893>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",13894>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",23405>(), 0L);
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
         if (var8 != 221 && var8 != 'e' && var8 != 'T' && var8 != 194) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'g') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == '$') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 221) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'e') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'T') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",13895>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",13896>()))
            .append((String)Constants.cs<"c",13897>())
            .append(var15.toString());
         throw new RuntimeException(var13.toString());
      }
   }

   private static native Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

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
            (String)Constants.cs<"c",13898>() + (String)Constants.cs<"c",13899>() + var1 + (String)Constants.cs<"c",13900>() + var2.toString(), var5
         );
      }
   }
}
