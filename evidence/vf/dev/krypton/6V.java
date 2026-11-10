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
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1923;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2818;
import net.minecraft.class_2874;

public class 6v extends 5u {
   private 4X 1;
   private 4j 6;
   private 4X 0;
   private 4P 43;
   private final Map 2;
   private final Set 3;
   private ExecutorService 8;
   private class_2874 4;
   private int 85;
   private final Map 9;
   private final 2l 5;
   private static final long b = dev.krypton.d.a(-4021826989308640085L, -71753202968979301L, MethodHandles.lookup().lookupClass()).a(234377250645469L);
   private static final long[] c;
   private static final Integer[] d;
   private static final Map e = new HashMap(13);
   private static final Object[] i = new Object[203];
   private static final String[] j = new String[203];

   public _v/* $VF was: 6v*/(long var1) {
      var1 = b ^ var1;
      long var10001 = (var1 ^ (long)Constants.cl<"c",42426>()) & (long)Constants.cl<"c",42427>();
      int var3 = (int)(var10001 >>> 48);
      int var4 = (int)(var10001 << 16 >>> 48);
      int var5 = (int)(var10001 << 32 >>> 32);
      long var6 = (var1 ^ (long)Constants.cl<"c",42428>()) & (long)Constants.cl<"c",42429>();
      super(var6);
      this.2 = new ConcurrentHashMap();
      this.3 = c<"G">((long)Constants.cl<"c",42430>(), var1);
      this.9 = new HashMap();
      this.5 = new 2l((short)var3, (char)var4, var5);
   }

   @Override
   public native void _/* $VF was: 0*/(Object[] var1);

   @Override
   public native void _/* $VF was: 4*/();

   @Override
   public native void _/* $VF was: 3*/();

   @3T
   public void _/* $VF was: 5*/(4a param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/6v.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42431 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42432 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42433 ]
      // 011: land
      // 012: lstore 4
      // 014: dup2
      // 015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42434 ]
      // 018: lxor
      // 019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42435 ]
      // 01c: land
      // 01d: lstore 6
      // 01f: dup2
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42436 ]
      // 023: lxor
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42437 ]
      // 027: land
      // 028: lstore 8
      // 02a: pop2
      // 02b: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 02e: astore 10
      // 030: aload 0
      // 031: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42438 ]
      // 034: lload 2
      // 035: invokedynamic N (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: aload 10
      // 03c: ifnonnull 061
      // 03f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42439 ]
      // 042: lload 2
      // 043: invokedynamic N (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: ifnonnull 057
      // 04b: goto 052
      // 04e: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 051: athrow
      // 052: return
      // 053: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 056: athrow
      // 057: aload 0
      // 058: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42440 ]
      // 05b: lload 2
      // 05c: invokedynamic N (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42441 ]
      // 064: lload 2
      // 065: invokedynamic N (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42442 ]
      // 06d: lload 2
      // 06e: invokedynamic £ (Ljava/lang/Object;JJ)Lnet/minecraft/class_2874; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: astore 11
      // 075: aload 10
      // 077: ifnonnull 0b7
      // 07a: aload 0
      // 07b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42443 ]
      // 07e: lload 2
      // 07f: invokedynamic N (Ljava/lang/Object;JJ)Lnet/minecraft/class_2874; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: aload 11
      // 086: if_acmpeq 09f
      // 089: goto 090
      // 08c: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 08f: athrow
      // 090: aload 0
      // 091: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42444 ]
      // 094: lload 2
      // 095: invokedynamic £ (Ljava/lang/Object;JJ)V bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: return
      // 09b: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 09e: athrow
      // 09f: aload 0
      // 0a0: aload 10
      // 0a2: ifnonnull 0d3
      // 0a5: aload 11
      // 0a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42445 ]
      // 0aa: lload 2
      // 0ab: invokedynamic O (Ljava/lang/Object;Lnet/minecraft/class_2874;JJ)V bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: goto 0b7
      // 0b3: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b6: athrow
      // 0b7: aload 0
      // 0b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42446 ]
      // 0bb: lload 2
      // 0bc: invokedynamic N (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42447 ]
      // 0c4: lload 2
      // 0c5: invokedynamic N (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: ifnonnull 0d2
      // 0cd: return
      // 0ce: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d1: athrow
      // 0d2: aload 0
      // 0d3: aload 10
      // 0d5: ifnonnull 120
      // 0d8: dup
      // 0d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42448 ]
      // 0dc: lload 2
      // 0dd: invokedynamic N (Ljava/lang/Object;JJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: bipush 1
      // 0e3: iadd
      // 0e4: dup_x1
      // 0e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42449 ]
      // 0e8: lload 2
      // 0e9: invokedynamic O (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5066 ]
      // 0f0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42450 ]
      // 0f3: lload 2
      // 0f4: lxor
      // 0f5: invokedynamic h (IJ)I bsm=dev/krypton/6v.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: if_icmpge 109
      // 0fd: goto 104
      // 100: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 103: athrow
      // 104: return
      // 105: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 108: athrow
      // 109: aload 0
      // 10a: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5067 ]
      // 10c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42451 ]
      // 10f: lload 2
      // 110: lxor
      // 111: invokedynamic h (IJ)I bsm=dev/krypton/6v.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42452 ]
      // 119: lload 2
      // 11a: invokedynamic O (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: aload 0
      // 120: lload 8
      // 122: bipush 1
      // 123: anewarray 206
      // 126: dup_x2
      // 127: dup_x2
      // 128: pop
      // 129: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 12c: bipush 0
      // 12d: swap
      // 12e: aastore
      // 12f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42453 ]
      // 132: lload 2
      // 133: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: lload 4
      // 13a: bipush 1
      // 13b: anewarray 206
      // 13e: dup_x2
      // 13f: dup_x2
      // 140: pop
      // 141: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 144: bipush 0
      // 145: swap
      // 146: aastore
      // 147: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42454 ]
      // 14a: lload 2
      // 14b: invokedynamic G (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42455 ]
      // 153: lload 2
      // 154: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: astore 12
      // 15b: aload 12
      // 15d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42456 ]
      // 160: lload 2
      // 161: invokedynamic £ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: ifeq 19e
      // 169: aload 12
      // 16b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42457 ]
      // 16e: lload 2
      // 16f: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: checkcast net/minecraft/class_2818
      // 177: astore 13
      // 179: aload 10
      // 17b: aload 0
      // 17c: aload 13
      // 17e: lload 6
      // 180: bipush 2
      // 181: anewarray 206
      // 184: dup_x2
      // 185: dup_x2
      // 186: pop
      // 187: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 18a: bipush 1
      // 18b: swap
      // 18c: aastore
      // 18d: dup_x1
      // 18e: swap
      // 18f: bipush 0
      // 190: swap
      // 191: aastore
      // 192: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42458 ]
      // 195: lload 2
      // 196: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19b: ifnull 15b
      // 19e: return
   }

   private void _i/* $VF was: 3i*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      long var4 = (var2 ^ (long)Constants.cl<"c",42459>()) & (long)Constants.cl<"c",42460>();
      long var6 = (var2 ^ (long)Constants.cl<"c",42461>()) & (long)Constants.cl<"c",42462>();
      c<"£">(c<"£">(c<"N">(this, (long)Constants.cl<"c",42463>(), var2), (long)Constants.cl<"c",42464>(), var2), this::1, (long)Constants.cl<"c",42465>(), var2);
      c<"£">(c<"N">(this, (long)Constants.cl<"c",42466>(), var2), this::2, (long)Constants.cl<"c",42467>(), var2);
   }

   @3T
   public void _/* $VF was: 5*/(1E param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/6v.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42468 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42469 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42470 ]
      // 011: land
      // 012: lstore 4
      // 014: dup2
      // 015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42471 ]
      // 018: lxor
      // 019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42472 ]
      // 01c: land
      // 01d: lstore 6
      // 01f: pop2
      // 020: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 023: astore 8
      // 025: new net/minecraft/class_1923
      // 028: dup
      // 029: aload 1
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42473 ]
      // 02d: lload 2
      // 02e: invokedynamic N (Ljava/lang/Object;JJ)Lnet/minecraft/class_2672; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42474 ]
      // 036: lload 2
      // 037: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: aload 1
      // 03d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42475 ]
      // 040: lload 2
      // 041: invokedynamic N (Ljava/lang/Object;JJ)Lnet/minecraft/class_2672; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42476 ]
      // 049: lload 2
      // 04a: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: invokespecial net/minecraft/class_1923.<init> (II)V
      // 052: astore 9
      // 054: aload 0
      // 055: aload 8
      // 057: ifnonnull 0ce
      // 05a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42477 ]
      // 05d: lload 2
      // 05e: invokedynamic N (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: aload 9
      // 065: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42478 ]
      // 068: lload 2
      // 069: invokedynamic N (Ljava/lang/Object;JJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: lload 4
      // 070: dup2_x1
      // 071: pop2
      // 072: aload 9
      // 074: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42479 ]
      // 077: lload 2
      // 078: invokedynamic N (Ljava/lang/Object;JJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: bipush 4
      // 07e: anewarray 206
      // 081: dup_x1
      // 082: swap
      // 083: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 086: bipush 3
      // 087: swap
      // 088: aastore
      // 089: dup_x1
      // 08a: swap
      // 08b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 08e: bipush 2
      // 08f: swap
      // 090: aastore
      // 091: dup_x2
      // 092: dup_x2
      // 093: pop
      // 094: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 097: bipush 1
      // 098: swap
      // 099: aastore
      // 09a: dup_x1
      // 09b: swap
      // 09c: bipush 0
      // 09d: swap
      // 09e: aastore
      // 09f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42480 ]
      // 0a2: lload 2
      // 0a3: invokedynamic G (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: ifne 0b7
      // 0ab: goto 0b2
      // 0ae: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b1: athrow
      // 0b2: return
      // 0b3: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b6: athrow
      // 0b7: aload 0
      // 0b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42481 ]
      // 0bb: lload 2
      // 0bc: invokedynamic N (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: aload 9
      // 0c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42482 ]
      // 0c6: lload 2
      // 0c7: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: pop
      // 0cd: aload 0
      // 0ce: aload 0
      // 0cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42483 ]
      // 0d2: lload 2
      // 0d3: invokedynamic N (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42484 ]
      // 0db: lload 2
      // 0dc: invokedynamic N (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: aload 9
      // 0e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42485 ]
      // 0e6: lload 2
      // 0e7: invokedynamic N (Ljava/lang/Object;JJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: aload 9
      // 0ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42486 ]
      // 0f1: lload 2
      // 0f2: invokedynamic N (Ljava/lang/Object;JJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42487 ]
      // 0fa: lload 2
      // 0fb: invokedynamic £ (Ljava/lang/Object;IIJJ)Lnet/minecraft/class_2818; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: lload 6
      // 102: bipush 2
      // 103: anewarray 206
      // 106: dup_x2
      // 107: dup_x2
      // 108: pop
      // 109: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 10c: bipush 1
      // 10d: swap
      // 10e: aastore
      // 10f: dup_x1
      // 110: swap
      // 111: bipush 0
      // 112: swap
      // 113: aastore
      // 114: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42488 ]
      // 117: lload 2
      // 118: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: return
   }

   @3T
   public void _/* $VF was: 8*/(2K param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/6v.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42489 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42490 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42491 ]
      // 011: land
      // 012: lstore 4
      // 014: dup2
      // 015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42492 ]
      // 018: lxor
      // 019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42493 ]
      // 01c: land
      // 01d: lstore 6
      // 01f: dup2
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42494 ]
      // 023: lxor
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42495 ]
      // 027: land
      // 028: lstore 8
      // 02a: pop2
      // 02b: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 02e: astore 10
      // 030: aload 0
      // 031: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42496 ]
      // 034: lload 2
      // 035: invokedynamic N (Ljava/lang/Object;JJ)Ldev/krypton/4P; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: lload 8
      // 03c: bipush 1
      // 03d: anewarray 206
      // 040: dup_x2
      // 041: dup_x2
      // 042: pop
      // 043: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 046: bipush 0
      // 047: swap
      // 048: aastore
      // 049: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42497 ]
      // 04c: lload 2
      // 04d: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: astore 11
      // 054: aload 11
      // 056: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42498 ]
      // 059: lload 2
      // 05a: invokedynamic £ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: aload 10
      // 061: ifnonnull 0a7
      // 064: ifeq 06f
      // 067: goto 06e
      // 06a: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 06d: athrow
      // 06e: return
      // 06f: aload 0
      // 070: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42499 ]
      // 073: lload 2
      // 074: invokedynamic N (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: lload 6
      // 07b: dup2_x1
      // 07c: pop2
      // 07d: aload 1
      // 07e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42500 ]
      // 081: lload 2
      // 082: invokedynamic N (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: bipush 3
      // 088: anewarray 206
      // 08b: dup_x1
      // 08c: swap
      // 08d: bipush 2
      // 08e: swap
      // 08f: aastore
      // 090: dup_x1
      // 091: swap
      // 092: bipush 1
      // 093: swap
      // 094: aastore
      // 095: dup_x2
      // 096: dup_x2
      // 097: pop
      // 098: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 09b: bipush 0
      // 09c: swap
      // 09d: aastore
      // 09e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42501 ]
      // 0a1: lload 2
      // 0a2: invokedynamic G (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: aload 10
      // 0a9: ifnonnull 0ca
      // 0ac: ifne 0b7
      // 0af: goto 0b6
      // 0b2: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b5: athrow
      // 0b6: return
      // 0b7: aload 1
      // 0b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42502 ]
      // 0bb: lload 2
      // 0bc: invokedynamic N (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42503 ]
      // 0c4: lload 2
      // 0c5: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: istore 12
      // 0cc: aload 1
      // 0cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42504 ]
      // 0d0: lload 2
      // 0d1: invokedynamic N (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42505 ]
      // 0d9: lload 2
      // 0da: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: istore 13
      // 0e1: aload 1
      // 0e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42506 ]
      // 0e5: lload 2
      // 0e6: invokedynamic N (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42507 ]
      // 0ee: lload 2
      // 0ef: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: istore 14
      // 0f6: aload 1
      // 0f7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42508 ]
      // 0fa: lload 2
      // 0fb: invokedynamic N (Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42509 ]
      // 103: lload 2
      // 104: invokedynamic £ (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: astore 15
      // 10b: aload 1
      // 10c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42510 ]
      // 10f: lload 2
      // 110: invokedynamic N (Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42511 ]
      // 118: lload 2
      // 119: invokedynamic £ (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: astore 16
      // 120: aload 11
      // 122: aload 10
      // 124: ifnonnull 145
      // 127: aload 16
      // 129: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42512 ]
      // 12c: lload 2
      // 12d: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: ifeq 163
      // 135: goto 13c
      // 138: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 13b: athrow
      // 13c: aload 11
      // 13e: goto 145
      // 141: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 144: athrow
      // 145: aload 15
      // 147: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42513 ]
      // 14a: lload 2
      // 14b: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: aload 10
      // 152: ifnonnull 160
      // 155: ifne 163
      // 158: goto 15f
      // 15b: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 15e: athrow
      // 15f: bipush 1
      // 160: goto 164
      // 163: bipush 0
      // 164: istore 17
      // 166: iload 17
      // 168: aload 10
      // 16a: ifnonnull 197
      // 16d: ifne 1c1
      // 170: goto 177
      // 173: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 176: athrow
      // 177: aload 11
      // 179: aload 16
      // 17b: aload 10
      // 17d: ifnonnull 1a5
      // 180: goto 187
      // 183: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 186: athrow
      // 187: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42514 ]
      // 18a: lload 2
      // 18b: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 190: goto 197
      // 193: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 196: athrow
      // 197: ifne 1c1
      // 19a: aload 11
      // 19c: aload 15
      // 19e: goto 1a5
      // 1a1: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1a4: athrow
      // 1a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42515 ]
      // 1a8: lload 2
      // 1a9: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ae: aload 10
      // 1b0: ifnonnull 1be
      // 1b3: ifeq 1c1
      // 1b6: goto 1bd
      // 1b9: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1bc: athrow
      // 1bd: bipush 1
      // 1be: goto 1c2
      // 1c1: bipush 0
      // 1c2: istore 18
      // 1c4: iload 17
      // 1c6: aload 10
      // 1c8: ifnonnull 1d7
      // 1cb: ifne 1da
      // 1ce: goto 1d5
      // 1d1: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1d4: athrow
      // 1d5: iload 18
      // 1d7: ifeq 207
      // 1da: aload 0
      // 1db: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42516 ]
      // 1de: lload 2
      // 1df: invokedynamic N (Ljava/lang/Object;JJ)Ljava/util/concurrent/ExecutorService; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e4: aload 0
      // 1e5: iload 12
      // 1e7: iload 13
      // 1e9: lload 4
      // 1eb: iload 14
      // 1ed: iload 17
      // 1ef: aload 16
      // 1f1: invokedynamic run (Ldev/krypton/6v;IIJIZLnet/minecraft/class_2248;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, dev/krypton/6v.4 (IIJIZLnet/minecraft/class_2248;)V, ()V ]
      // 1f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42517 ]
      // 1f9: lload 2
      // 1fa: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/concurrent/Future; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ff: pop
      // 200: goto 207
      // 203: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 206: athrow
      // 207: return
   }

   @3T
   public void _/* $VF was: 1*/(71 var1) {
      long var2 = b ^ (long)Constants.cl<"c",42518>();
      long var4 = (var2 ^ (long)Constants.cl<"c",42519>()) & (long)Constants.cl<"c",42520>();
      long var6 = (var2 ^ (long)Constants.cl<"c",42521>()) & (long)Constants.cl<"c",42522>();
      c<"£">(this, new Object[]{var6, var1}, (long)Constants.cl<"c",42523>(), var2);
      c<"£">(this, new Object[]{var1, var4}, (long)Constants.cl<"c",42524>(), var2);
   }

   private void _X/* $VF was: 9X*/(Object[] param1) {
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
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast net/minecraft/class_2818
      // 11: astore 4
      // 13: pop
      // 14: getstatic dev/krypton/6v.b J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: lload 2
      // 1b: dup2
      // 1c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42525 ]
      // 1f: lxor
      // 20: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42526 ]
      // 23: land
      // 24: lstore 5
      // 26: dup2
      // 27: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42527 ]
      // 2a: lxor
      // 2b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42528 ]
      // 2e: land
      // 2f: lstore 7
      // 31: pop2
      // 32: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 35: astore 9
      // 37: aload 4
      // 39: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42529 ]
      // 3c: lload 2
      // 3d: invokedynamic £ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1923; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: astore 10
      // 44: aload 0
      // 45: aload 9
      // 47: ifnonnull a8
      // 4a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42530 ]
      // 4d: lload 2
      // 4e: invokedynamic N (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: aload 10
      // 55: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42531 ]
      // 58: lload 2
      // 59: invokedynamic N (Ljava/lang/Object;JJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: lload 5
      // 60: dup2_x1
      // 61: pop2
      // 62: aload 10
      // 64: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42532 ]
      // 67: lload 2
      // 68: invokedynamic N (Ljava/lang/Object;JJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: bipush 4
      // 6e: anewarray 206
      // 71: dup_x1
      // 72: swap
      // 73: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 76: bipush 3
      // 77: swap
      // 78: aastore
      // 79: dup_x1
      // 7a: swap
      // 7b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 7e: bipush 2
      // 7f: swap
      // 80: aastore
      // 81: dup_x2
      // 82: dup_x2
      // 83: pop
      // 84: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 87: bipush 1
      // 88: swap
      // 89: aastore
      // 8a: dup_x1
      // 8b: swap
      // 8c: bipush 0
      // 8d: swap
      // 8e: aastore
      // 8f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42533 ]
      // 92: lload 2
      // 93: invokedynamic G (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 98: ifne a7
      // 9b: goto a2
      // 9e: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // a1: athrow
      // a2: return
      // a3: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // a6: athrow
      // a7: aload 0
      // a8: aload 9
      // aa: ifnonnull d1
      // ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42534 ]
      // b0: lload 2
      // b1: invokedynamic N (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b6: aload 10
      // b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42535 ]
      // bb: lload 2
      // bc: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c1: ifne d0
      // c4: goto cb
      // c7: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // ca: athrow
      // cb: return
      // cc: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // cf: athrow
      // d0: aload 0
      // d1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42536 ]
      // d4: lload 2
      // d5: invokedynamic N (Ljava/lang/Object;JJ)Ljava/util/concurrent/ExecutorService; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // da: aload 0
      // db: lload 7
      // dd: aload 10
      // df: aload 4
      // e1: invokedynamic run (Ldev/krypton/6v;JLnet/minecraft/class_1923;Lnet/minecraft/class_2818;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, dev/krypton/6v.3 (JLnet/minecraft/class_1923;Lnet/minecraft/class_2818;)V, ()V ]
      // e6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42537 ]
      // e9: lload 2
      // ea: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/concurrent/Future; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ef: pop
      // f0: return
   }

   private void _1/* $VF was: 81*/(Object[] param1) {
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
      // 00a: istore 3
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast java/lang/Integer
      // 011: invokevirtual java/lang/Integer.intValue ()I
      // 014: istore 2
      // 015: dup
      // 016: bipush 0
      // 017: aaload
      // 018: checkcast java/lang/Long
      // 01b: invokevirtual java/lang/Long.longValue ()J
      // 01e: lstore 4
      // 020: pop
      // 021: getstatic dev/krypton/6v.b J
      // 024: lload 4
      // 026: lxor
      // 027: lstore 4
      // 029: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 02c: astore 6
      // 02e: new net/minecraft/class_1923
      // 031: dup
      // 032: iload 2
      // 033: iload 3
      // 034: invokespecial net/minecraft/class_1923.<init> (II)V
      // 037: astore 7
      // 039: aload 0
      // 03a: aload 6
      // 03c: ifnonnull 065
      // 03f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42538 ]
      // 042: lload 4
      // 044: invokedynamic N (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049: aload 7
      // 04b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42539 ]
      // 04e: lload 4
      // 050: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: ifne 064
      // 058: goto 05f
      // 05b: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 05e: athrow
      // 05f: return
      // 060: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 063: athrow
      // 064: aload 0
      // 065: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42540 ]
      // 068: lload 4
      // 06a: invokedynamic N (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42541 ]
      // 072: lload 4
      // 074: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42542 ]
      // 07c: lload 4
      // 07e: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: astore 8
      // 085: aload 8
      // 087: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42543 ]
      // 08a: lload 4
      // 08c: invokedynamic £ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: ifeq 135
      // 094: aload 8
      // 096: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42544 ]
      // 099: lload 4
      // 09b: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: checkcast java/util/Map$Entry
      // 0a3: astore 9
      // 0a5: aload 9
      // 0a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42545 ]
      // 0aa: lload 4
      // 0ac: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: checkcast net/minecraft/class_2338
      // 0b4: astore 10
      // 0b6: aload 10
      // 0b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42546 ]
      // 0bb: lload 4
      // 0bd: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: lload 4
      // 0c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42547 ]
      // 0c7: lcmp
      // 0c8: ifge 0fe
      // 0cb: aload 6
      // 0cd: ifnonnull 0fe
      // 0d0: bipush 4
      // 0d1: ishr
      // 0d2: iload 2
      // 0d3: if_icmpne 130
      // 0d6: goto 0dd
      // 0d9: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0dc: athrow
      // 0dd: aload 10
      // 0df: aload 6
      // 0e1: ifnonnull 12f
      // 0e4: goto 0eb
      // 0e7: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ea: athrow
      // 0eb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42548 ]
      // 0ee: lload 4
      // 0f0: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: bipush 4
      // 0f6: ishr
      // 0f7: goto 0fe
      // 0fa: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0fd: athrow
      // 0fe: iload 3
      // 0ff: if_icmpne 130
      // 102: aload 0
      // 103: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42549 ]
      // 106: lload 4
      // 108: invokedynamic N (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: aload 10
      // 10f: aload 9
      // 111: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42550 ]
      // 114: lload 4
      // 116: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: checkcast net/minecraft/class_2248
      // 11e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42551 ]
      // 121: lload 4
      // 123: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: goto 12f
      // 12b: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 12e: athrow
      // 12f: pop
      // 130: aload 6
      // 132: ifnull 085
      // 135: return
   }

   private 2l _/* $VF was: 6*/(Object[] param1) {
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
      // 004: checkcast net/minecraft/class_2248
      // 007: astore 4
      // 009: dup
      // 00a: bipush 1
      // 00b: aaload
      // 00c: checkcast java/lang/Integer
      // 00f: invokevirtual java/lang/Integer.intValue ()I
      // 012: istore 5
      // 014: dup
      // 015: bipush 2
      // 016: aaload
      // 017: checkcast java/lang/Long
      // 01a: invokevirtual java/lang/Long.longValue ()J
      // 01d: lstore 2
      // 01e: pop
      // 01f: getstatic dev/krypton/6v.b J
      // 022: lload 2
      // 023: lxor
      // 024: lstore 2
      // 025: lload 2
      // 026: dup2
      // 027: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42552 ]
      // 02a: lxor
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42553 ]
      // 02e: land
      // 02f: lstore 6
      // 031: dup2
      // 032: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42554 ]
      // 035: lxor
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42555 ]
      // 039: land
      // 03a: lstore 8
      // 03c: dup2
      // 03d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42556 ]
      // 040: lxor
      // 041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42557 ]
      // 044: land
      // 045: lstore 10
      // 047: dup2
      // 048: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42558 ]
      // 04b: lxor
      // 04c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42559 ]
      // 04f: land
      // 050: lstore 12
      // 052: pop2
      // 053: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 056: astore 14
      // 058: aload 0
      // 059: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42560 ]
      // 05c: lload 2
      // 05d: invokedynamic N (Ljava/lang/Object;JJ)Ldev/krypton/4P; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: lload 8
      // 064: aload 4
      // 066: bipush 2
      // 067: anewarray 206
      // 06a: dup_x1
      // 06b: swap
      // 06c: bipush 1
      // 06d: swap
      // 06e: aastore
      // 06f: dup_x2
      // 070: dup_x2
      // 071: pop
      // 072: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 075: bipush 0
      // 076: swap
      // 077: aastore
      // 078: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42561 ]
      // 07b: lload 2
      // 07c: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: astore 15
      // 083: aload 15
      // 085: aload 14
      // 087: ifnonnull 0f9
      // 08a: ifnull 0e4
      // 08d: goto 094
      // 090: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 093: athrow
      // 094: aload 0
      // 095: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42562 ]
      // 098: lload 2
      // 099: invokedynamic N (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: aload 15
      // 0a0: lload 10
      // 0a2: bipush 2
      // 0a3: anewarray 206
      // 0a6: dup_x2
      // 0a7: dup_x2
      // 0a8: pop
      // 0a9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ac: bipush 1
      // 0ad: swap
      // 0ae: aastore
      // 0af: dup_x1
      // 0b0: swap
      // 0b1: bipush 0
      // 0b2: swap
      // 0b3: aastore
      // 0b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42563 ]
      // 0b7: lload 2
      // 0b8: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: lload 12
      // 0bf: iload 5
      // 0c1: bipush 2
      // 0c2: anewarray 206
      // 0c5: dup_x1
      // 0c6: swap
      // 0c7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ca: bipush 1
      // 0cb: swap
      // 0cc: aastore
      // 0cd: dup_x2
      // 0ce: dup_x2
      // 0cf: pop
      // 0d0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d3: bipush 0
      // 0d4: swap
      // 0d5: aastore
      // 0d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42564 ]
      // 0d9: lload 2
      // 0da: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: areturn
      // 0e0: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0e3: athrow
      // 0e4: aload 0
      // 0e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42565 ]
      // 0e8: lload 2
      // 0e9: invokedynamic N (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: aload 4
      // 0f0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42566 ]
      // 0f3: lload 2
      // 0f4: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: checkcast [I
      // 0fc: astore 16
      // 0fe: aload 16
      // 100: ifnonnull 1c2
      // 103: new java/util/Random
      // 106: dup
      // 107: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42567 ]
      // 10a: lload 2
      // 10b: invokedynamic j (JJ)Lnet/minecraft/class_7922; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: aload 4
      // 112: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42568 ]
      // 115: lload 2
      // 116: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2960; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42569 ]
      // 11e: lload 2
      // 11f: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: i2l
      // 125: invokespecial java/util/Random.<init> (J)V
      // 128: astore 17
      // 12a: bipush 3
      // 12b: newarray 10
      // 12d: dup
      // 12e: bipush 0
      // 12f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5068 ]
      // 132: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42570 ]
      // 135: lload 2
      // 136: lxor
      // 137: invokedynamic h (IJ)I bsm=dev/krypton/6v.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: aload 17
      // 13e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5069 ]
      // 141: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42571 ]
      // 144: lload 2
      // 145: lxor
      // 146: invokedynamic h (IJ)I bsm=dev/krypton/6v.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42572 ]
      // 14e: lload 2
      // 14f: invokedynamic £ (Ljava/lang/Object;IJJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: iadd
      // 155: iastore
      // 156: dup
      // 157: bipush 1
      // 158: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5070 ]
      // 15b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42573 ]
      // 15e: lload 2
      // 15f: lxor
      // 160: invokedynamic h (IJ)I bsm=dev/krypton/6v.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: aload 17
      // 167: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5071 ]
      // 16a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42574 ]
      // 16d: lload 2
      // 16e: lxor
      // 16f: invokedynamic h (IJ)I bsm=dev/krypton/6v.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42575 ]
      // 177: lload 2
      // 178: invokedynamic £ (Ljava/lang/Object;IJJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17d: iadd
      // 17e: iastore
      // 17f: dup
      // 180: bipush 2
      // 181: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5072 ]
      // 184: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42576 ]
      // 187: lload 2
      // 188: lxor
      // 189: invokedynamic h (IJ)I bsm=dev/krypton/6v.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e: aload 17
      // 190: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5073 ]
      // 193: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42577 ]
      // 196: lload 2
      // 197: lxor
      // 198: invokedynamic h (IJ)I bsm=dev/krypton/6v.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42578 ]
      // 1a0: lload 2
      // 1a1: invokedynamic £ (Ljava/lang/Object;IJJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: iadd
      // 1a7: iastore
      // 1a8: astore 16
      // 1aa: aload 0
      // 1ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42579 ]
      // 1ae: lload 2
      // 1af: invokedynamic N (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: aload 4
      // 1b6: aload 16
      // 1b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42580 ]
      // 1bb: lload 2
      // 1bc: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c1: pop
      // 1c2: aload 0
      // 1c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42581 ]
      // 1c6: lload 2
      // 1c7: invokedynamic N (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: aload 16
      // 1ce: bipush 0
      // 1cf: iaload
      // 1d0: lload 6
      // 1d2: dup2_x1
      // 1d3: pop2
      // 1d4: aload 16
      // 1d6: bipush 1
      // 1d7: iaload
      // 1d8: aload 16
      // 1da: bipush 2
      // 1db: iaload
      // 1dc: iload 5
      // 1de: bipush 5
      // 1df: anewarray 206
      // 1e2: dup_x1
      // 1e3: swap
      // 1e4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1e7: bipush 4
      // 1e8: swap
      // 1e9: aastore
      // 1ea: dup_x1
      // 1eb: swap
      // 1ec: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1ef: bipush 3
      // 1f0: swap
      // 1f1: aastore
      // 1f2: dup_x1
      // 1f3: swap
      // 1f4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1f7: bipush 2
      // 1f8: swap
      // 1f9: aastore
      // 1fa: dup_x1
      // 1fb: swap
      // 1fc: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1ff: bipush 1
      // 200: swap
      // 201: aastore
      // 202: dup_x2
      // 203: dup_x2
      // 204: pop
      // 205: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 208: bipush 0
      // 209: swap
      // 20a: aastore
      // 20b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42582 ]
      // 20e: lload 2
      // 20f: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 214: areturn
   }

   private void _2/* $VF was: 12*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast dev/krypton/71
      // 007: astore 2
      // 008: dup
      // 009: bipush 0
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 3
      // 012: pop
      // 013: getstatic dev/krypton/6v.b J
      // 016: lload 3
      // 017: lxor
      // 018: lstore 3
      // 019: lload 3
      // 01a: dup2
      // 01b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42583 ]
      // 01e: lxor
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42584 ]
      // 022: land
      // 023: lstore 5
      // 025: dup2
      // 026: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42585 ]
      // 029: lxor
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42586 ]
      // 02d: land
      // 02e: lstore 7
      // 030: dup2
      // 031: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42587 ]
      // 034: lxor
      // 035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42588 ]
      // 038: land
      // 039: lstore 9
      // 03b: dup2
      // 03c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42589 ]
      // 03f: lxor
      // 040: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42590 ]
      // 043: land
      // 044: lstore 11
      // 046: dup2
      // 047: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42591 ]
      // 04a: lxor
      // 04b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42592 ]
      // 04e: land
      // 04f: lstore 13
      // 051: pop2
      // 052: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 055: astore 26
      // 057: aload 0
      // 058: aload 26
      // 05a: ifnonnull 081
      // 05d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42593 ]
      // 060: lload 3
      // 061: invokedynamic N (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42594 ]
      // 069: lload 3
      // 06a: invokedynamic N (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: ifnull 0d3
      // 072: goto 079
      // 075: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 078: athrow
      // 079: aload 0
      // 07a: goto 081
      // 07d: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 080: athrow
      // 081: aload 26
      // 083: lload 3
      // 084: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42595 ]
      // 087: lcmp
      // 088: ifge 0b4
      // 08b: ifnonnull 0b2
      // 08e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42596 ]
      // 091: lload 3
      // 092: invokedynamic N (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42597 ]
      // 09a: lload 3
      // 09b: invokedynamic N (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: ifnull 0d3
      // 0a3: goto 0aa
      // 0a6: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a9: athrow
      // 0aa: aload 0
      // 0ab: goto 0b2
      // 0ae: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b1: athrow
      // 0b2: aload 26
      // 0b4: ifnonnull 0d9
      // 0b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42598 ]
      // 0ba: lload 3
      // 0bb: invokedynamic N (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42599 ]
      // 0c3: lload 3
      // 0c4: invokedynamic £ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: ifeq 0d8
      // 0cc: goto 0d3
      // 0cf: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d2: athrow
      // 0d3: return
      // 0d4: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d7: athrow
      // 0d8: aload 0
      // 0d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42600 ]
      // 0dc: lload 3
      // 0dd: invokedynamic N (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: lload 11
      // 0e4: bipush 1
      // 0e5: anewarray 206
      // 0e8: dup_x2
      // 0e9: dup_x2
      // 0ea: pop
      // 0eb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ee: bipush 0
      // 0ef: swap
      // 0f0: aastore
      // 0f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42601 ]
      // 0f4: lload 3
      // 0f5: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: aload 0
      // 0fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42602 ]
      // 0fe: lload 3
      // 0ff: invokedynamic N (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42603 ]
      // 107: lload 3
      // 108: invokedynamic N (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42604 ]
      // 110: lload 3
      // 111: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42605 ]
      // 119: lload 3
      // 11a: invokedynamic G (IIJJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: istore 27
      // 121: aload 0
      // 122: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42606 ]
      // 125: lload 3
      // 126: invokedynamic N (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42607 ]
      // 12e: lload 3
      // 12f: invokedynamic N (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42608 ]
      // 137: lload 3
      // 138: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: bipush 4
      // 13e: ishr
      // 13f: istore 28
      // 141: aload 0
      // 142: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42609 ]
      // 145: lload 3
      // 146: invokedynamic N (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42610 ]
      // 14e: lload 3
      // 14f: invokedynamic N (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42611 ]
      // 157: lload 3
      // 158: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: bipush 4
      // 15e: ishr
      // 15f: istore 29
      // 161: aload 0
      // 162: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42612 ]
      // 165: lload 3
      // 166: invokedynamic N (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: lload 11
      // 16d: bipush 1
      // 16e: anewarray 206
      // 171: dup_x2
      // 172: dup_x2
      // 173: pop
      // 174: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 177: bipush 0
      // 178: swap
      // 179: aastore
      // 17a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42613 ]
      // 17d: lload 3
      // 17e: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 183: istore 30
      // 185: aload 0
      // 186: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42614 ]
      // 189: lload 3
      // 18a: invokedynamic N (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18f: lload 7
      // 191: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42615 ]
      // 194: lload 3
      // 195: invokedynamic £ (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: istore 31
      // 19c: aload 0
      // 19d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42616 ]
      // 1a0: lload 3
      // 1a1: invokedynamic N (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42617 ]
      // 1a9: lload 3
      // 1aa: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42618 ]
      // 1b2: lload 3
      // 1b3: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b8: astore 32
      // 1ba: aload 32
      // 1bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42619 ]
      // 1bf: lload 3
      // 1c0: invokedynamic £ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c5: ifeq 490
      // 1c8: aload 32
      // 1ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42620 ]
      // 1cd: lload 3
      // 1ce: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d3: checkcast java/util/Map$Entry
      // 1d6: astore 33
      // 1d8: aload 33
      // 1da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42621 ]
      // 1dd: lload 3
      // 1de: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e3: checkcast net/minecraft/class_2338
      // 1e6: astore 34
      // 1e8: aload 34
      // 1ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42622 ]
      // 1ed: lload 3
      // 1ee: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f3: bipush 4
      // 1f4: ishr
      // 1f5: istore 35
      // 1f7: aload 34
      // 1f9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42623 ]
      // 1fc: lload 3
      // 1fd: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 202: bipush 4
      // 203: ishr
      // 204: istore 36
      // 206: iload 35
      // 208: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42624 ]
      // 20b: lload 3
      // 20c: lcmp
      // 20d: ifle 229
      // 210: iload 28
      // 212: aload 26
      // 214: ifnonnull 245
      // 217: isub
      // 218: lload 3
      // 219: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42625 ]
      // 21c: lcmp
      // 21d: ifgt 1c5
      // 220: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42626 ]
      // 223: lload 3
      // 224: invokedynamic G (IJJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 229: iload 27
      // 22b: if_icmpgt 1ba
      // 22e: goto 235
      // 231: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 234: athrow
      // 235: iload 36
      // 237: iload 29
      // 239: isub
      // 23a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42627 ]
      // 23d: lload 3
      // 23e: invokedynamic G (IJJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 243: iload 27
      // 245: if_icmple 24b
      // 248: goto 1ba
      // 24b: aload 33
      // 24d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42628 ]
      // 250: lload 3
      // 251: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 256: checkcast net/minecraft/class_2248
      // 259: astore 37
      // 25b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42629 ]
      // 25e: aload 0
      // 25f: aload 37
      // 261: iload 30
      // 263: lload 13
      // 265: bipush 3
      // 266: anewarray 206
      // 269: dup_x2
      // 26a: dup_x2
      // 26b: pop
      // 26c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 26f: bipush 2
      // 270: swap
      // 271: aastore
      // 272: dup_x1
      // 273: swap
      // 274: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 277: bipush 1
      // 278: swap
      // 279: aastore
      // 27a: dup_x1
      // 27b: swap
      // 27c: bipush 0
      // 27d: swap
      // 27e: aastore
      // 27f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42630 ]
      // 282: lload 3
      // 283: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 288: astore 38
      // 28a: lload 3
      // 28b: lcmp
      // 28c: iflt 365
      // 28f: aload 2
      // 290: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42631 ]
      // 293: lload 3
      // 294: invokedynamic N (Ljava/lang/Object;JJ)Ldev/krypton/9x; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 299: aload 34
      // 29b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42632 ]
      // 29e: lload 3
      // 29f: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a4: i2d
      // 2a5: aload 34
      // 2a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42633 ]
      // 2aa: lload 3
      // 2ab: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b0: i2d
      // 2b1: aload 34
      // 2b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42634 ]
      // 2b6: lload 3
      // 2b7: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bc: i2d
      // 2bd: aload 34
      // 2bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42635 ]
      // 2c2: lload 3
      // 2c3: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c8: aload 26
      // 2ca: ifnonnull 3c3
      // 2cd: bipush 1
      // 2ce: iadd
      // 2cf: i2d
      // 2d0: aload 34
      // 2d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42636 ]
      // 2d5: lload 3
      // 2d6: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2db: bipush 1
      // 2dc: iadd
      // 2dd: i2d
      // 2de: aload 34
      // 2e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42637 ]
      // 2e3: lload 3
      // 2e4: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e9: bipush 1
      // 2ea: iadd
      // 2eb: i2d
      // 2ec: aload 38
      // 2ee: aload 38
      // 2f0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42638 ]
      // 2f3: lload 3
      // 2f4: invokedynamic j (JJ)Ldev/krypton/1H; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f9: bipush 0
      // 2fa: lload 9
      // 2fc: bipush 11
      // 2fe: anewarray 206
      // 301: dup_x2
      // 302: dup_x2
      // 303: pop
      // 304: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 307: bipush 10
      // 309: swap
      // 30a: aastore
      // 30b: dup_x1
      // 30c: swap
      // 30d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 310: bipush 9
      // 312: swap
      // 313: aastore
      // 314: dup_x1
      // 315: swap
      // 316: bipush 8
      // 318: swap
      // 319: aastore
      // 31a: dup_x1
      // 31b: swap
      // 31c: bipush 7
      // 31e: swap
      // 31f: aastore
      // 320: dup_x1
      // 321: swap
      // 322: bipush 6
      // 324: swap
      // 325: aastore
      // 326: dup_x2
      // 327: dup_x2
      // 328: pop
      // 329: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 32c: bipush 5
      // 32d: swap
      // 32e: aastore
      // 32f: dup_x2
      // 330: dup_x2
      // 331: pop
      // 332: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 335: bipush 4
      // 336: swap
      // 337: aastore
      // 338: dup_x2
      // 339: dup_x2
      // 33a: pop
      // 33b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 33e: bipush 3
      // 33f: swap
      // 340: aastore
      // 341: dup_x2
      // 342: dup_x2
      // 343: pop
      // 344: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 347: bipush 2
      // 348: swap
      // 349: aastore
      // 34a: dup_x2
      // 34b: dup_x2
      // 34c: pop
      // 34d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 350: bipush 1
      // 351: swap
      // 352: aastore
      // 353: dup_x2
      // 354: dup_x2
      // 355: pop
      // 356: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 359: bipush 0
      // 35a: swap
      // 35b: aastore
      // 35c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42639 ]
      // 35f: lload 3
      // 360: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 365: iload 31
      // 367: ifeq 48b
      // 36a: goto 371
      // 36d: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 370: athrow
      // 371: aload 2
      // 372: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42640 ]
      // 375: lload 3
      // 376: invokedynamic N (Ljava/lang/Object;JJ)Ldev/krypton/9x; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42641 ]
      // 37e: lload 3
      // 37f: invokedynamic j (JJ)Lnet/minecraft/class_243; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 384: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42642 ]
      // 387: lload 3
      // 388: invokedynamic N (Ljava/lang/Object;JJ)D bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42643 ]
      // 390: lload 3
      // 391: invokedynamic j (JJ)Lnet/minecraft/class_243; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 396: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42644 ]
      // 399: lload 3
      // 39a: invokedynamic N (Ljava/lang/Object;JJ)D bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42645 ]
      // 3a2: lload 3
      // 3a3: invokedynamic j (JJ)Lnet/minecraft/class_243; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42646 ]
      // 3ab: lload 3
      // 3ac: invokedynamic N (Ljava/lang/Object;JJ)D bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b1: aload 34
      // 3b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42647 ]
      // 3b6: lload 3
      // 3b7: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3bc: goto 3c3
      // 3bf: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3c2: athrow
      // 3c3: i2d
      // 3c4: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2458 ]
      // 3c7: dadd
      // 3c8: aload 34
      // 3ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42648 ]
      // 3cd: lload 3
      // 3ce: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d3: i2d
      // 3d4: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2459 ]
      // 3d7: dadd
      // 3d8: aload 34
      // 3da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42649 ]
      // 3dd: lload 3
      // 3de: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e3: i2d
      // 3e4: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2460 ]
      // 3e7: dadd
      // 3e8: aload 0
      // 3e9: aload 37
      // 3eb: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5074 ]
      // 3ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42650 ]
      // 3f1: lload 3
      // 3f2: lxor
      // 3f3: invokedynamic h (IJ)I bsm=dev/krypton/6v.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f8: lload 13
      // 3fa: bipush 3
      // 3fb: anewarray 206
      // 3fe: dup_x2
      // 3ff: dup_x2
      // 400: pop
      // 401: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 404: bipush 2
      // 405: swap
      // 406: aastore
      // 407: dup_x1
      // 408: swap
      // 409: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 40c: bipush 1
      // 40d: swap
      // 40e: aastore
      // 40f: dup_x1
      // 410: swap
      // 411: bipush 0
      // 412: swap
      // 413: aastore
      // 414: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42651 ]
      // 417: lload 3
      // 418: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41d: astore 15
      // 41f: dstore 16
      // 421: dstore 18
      // 423: dstore 20
      // 425: dstore 22
      // 427: dstore 24
      // 429: lload 5
      // 42b: dload 24
      // 42d: dload 22
      // 42f: dload 20
      // 431: dload 18
      // 433: dload 16
      // 435: aload 15
      // 437: bipush 8
      // 439: anewarray 206
      // 43c: dup_x1
      // 43d: swap
      // 43e: bipush 7
      // 440: swap
      // 441: aastore
      // 442: dup_x2
      // 443: dup_x2
      // 444: pop
      // 445: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 448: bipush 6
      // 44a: swap
      // 44b: aastore
      // 44c: dup_x2
      // 44d: dup_x2
      // 44e: pop
      // 44f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 452: bipush 5
      // 453: swap
      // 454: aastore
      // 455: dup_x2
      // 456: dup_x2
      // 457: pop
      // 458: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 45b: bipush 4
      // 45c: swap
      // 45d: aastore
      // 45e: dup_x2
      // 45f: dup_x2
      // 460: pop
      // 461: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 464: bipush 3
      // 465: swap
      // 466: aastore
      // 467: dup_x2
      // 468: dup_x2
      // 469: pop
      // 46a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 46d: bipush 2
      // 46e: swap
      // 46f: aastore
      // 470: dup_x2
      // 471: dup_x2
      // 472: pop
      // 473: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 476: bipush 1
      // 477: swap
      // 478: aastore
      // 479: dup_x2
      // 47a: dup_x2
      // 47b: pop
      // 47c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 47f: bipush 0
      // 480: swap
      // 481: aastore
      // 482: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42652 ]
      // 485: lload 3
      // 486: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48b: aload 26
      // 48d: ifnull 1ba
      // 490: return
   }

   private void _y/* $VF was: 1y*/(Object[] param1) {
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
      // 00e: checkcast dev/krypton/71
      // 011: astore 2
      // 012: pop
      // 013: getstatic dev/krypton/6v.b J
      // 016: lload 3
      // 017: lxor
      // 018: lstore 3
      // 019: lload 3
      // 01a: dup2
      // 01b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42653 ]
      // 01e: lxor
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42654 ]
      // 022: land
      // 023: lstore 5
      // 025: dup2
      // 026: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42655 ]
      // 029: lxor
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42656 ]
      // 02d: land
      // 02e: lstore 7
      // 030: dup2
      // 031: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42657 ]
      // 034: lxor
      // 035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42658 ]
      // 038: land
      // 039: lstore 9
      // 03b: dup2
      // 03c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42659 ]
      // 03f: lxor
      // 040: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42660 ]
      // 043: land
      // 044: lstore 11
      // 046: dup2
      // 047: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42661 ]
      // 04a: lxor
      // 04b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42662 ]
      // 04e: land
      // 04f: lstore 13
      // 051: dup2
      // 052: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42663 ]
      // 055: lxor
      // 056: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42664 ]
      // 059: land
      // 05a: lstore 15
      // 05c: dup2
      // 05d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42665 ]
      // 060: lxor
      // 061: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42666 ]
      // 064: land
      // 065: lstore 17
      // 067: dup2
      // 068: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42667 ]
      // 06b: lxor
      // 06c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42668 ]
      // 06f: land
      // 070: lstore 19
      // 072: pop2
      // 073: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 076: astore 32
      // 078: aload 0
      // 079: aload 32
      // 07b: ifnonnull 0a2
      // 07e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42669 ]
      // 081: lload 3
      // 082: invokedynamic N (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42670 ]
      // 08a: lload 3
      // 08b: invokedynamic N (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: ifnull 0cb
      // 093: goto 09a
      // 096: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 099: athrow
      // 09a: aload 0
      // 09b: goto 0a2
      // 09e: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a1: athrow
      // 0a2: aload 32
      // 0a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42671 ]
      // 0a7: lload 3
      // 0a8: lcmp
      // 0a9: ifle 0d3
      // 0ac: ifnonnull 0d1
      // 0af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42672 ]
      // 0b2: lload 3
      // 0b3: invokedynamic N (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42673 ]
      // 0bb: lload 3
      // 0bc: invokedynamic N (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: ifnonnull 0d0
      // 0c4: goto 0cb
      // 0c7: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ca: athrow
      // 0cb: return
      // 0cc: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0cf: athrow
      // 0d0: aload 0
      // 0d1: aload 32
      // 0d3: ifnonnull 15b
      // 0d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42674 ]
      // 0d9: lload 3
      // 0da: invokedynamic N (Ljava/lang/Object;JJ)Ldev/krypton/4P; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: lload 7
      // 0e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42675 ]
      // 0e4: lload 3
      // 0e5: invokedynamic j (JJ)Lnet/minecraft/class_1299; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: bipush 2
      // 0eb: anewarray 206
      // 0ee: dup_x1
      // 0ef: swap
      // 0f0: bipush 1
      // 0f1: swap
      // 0f2: aastore
      // 0f3: dup_x2
      // 0f4: dup_x2
      // 0f5: pop
      // 0f6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f9: bipush 0
      // 0fa: swap
      // 0fb: aastore
      // 0fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42676 ]
      // 0ff: lload 3
      // 100: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: ifne 15a
      // 108: goto 10f
      // 10b: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 10e: athrow
      // 10f: aload 0
      // 110: aload 32
      // 112: ifnonnull 15b
      // 115: goto 11c
      // 118: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 11b: athrow
      // 11c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42677 ]
      // 11f: lload 3
      // 120: invokedynamic N (Ljava/lang/Object;JJ)Ldev/krypton/4P; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: lload 7
      // 127: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42678 ]
      // 12a: lload 3
      // 12b: invokedynamic j (JJ)Lnet/minecraft/class_1299; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: bipush 2
      // 131: anewarray 206
      // 134: dup_x1
      // 135: swap
      // 136: bipush 1
      // 137: swap
      // 138: aastore
      // 139: dup_x2
      // 13a: dup_x2
      // 13b: pop
      // 13c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 13f: bipush 0
      // 140: swap
      // 141: aastore
      // 142: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42679 ]
      // 145: lload 3
      // 146: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: ifne 15a
      // 14e: goto 155
      // 151: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 154: athrow
      // 155: return
      // 156: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 159: athrow
      // 15a: aload 0
      // 15b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42680 ]
      // 15e: lload 3
      // 15f: invokedynamic N (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: lload 19
      // 166: bipush 1
      // 167: anewarray 206
      // 16a: dup_x2
      // 16b: dup_x2
      // 16c: pop
      // 16d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 170: bipush 0
      // 171: swap
      // 172: aastore
      // 173: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42681 ]
      // 176: lload 3
      // 177: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: aload 0
      // 17d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42682 ]
      // 180: lload 3
      // 181: invokedynamic N (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 186: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42683 ]
      // 189: lload 3
      // 18a: invokedynamic N (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42684 ]
      // 192: lload 3
      // 193: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 198: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42685 ]
      // 19b: lload 3
      // 19c: invokedynamic G (IIJJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a1: istore 33
      // 1a3: aload 0
      // 1a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42686 ]
      // 1a7: lload 3
      // 1a8: invokedynamic N (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42687 ]
      // 1b0: lload 3
      // 1b1: invokedynamic N (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42688 ]
      // 1b9: lload 3
      // 1ba: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bf: bipush 4
      // 1c0: ishr
      // 1c1: istore 34
      // 1c3: aload 0
      // 1c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42689 ]
      // 1c7: lload 3
      // 1c8: invokedynamic N (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42690 ]
      // 1d0: lload 3
      // 1d1: invokedynamic N (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42691 ]
      // 1d9: lload 3
      // 1da: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1df: bipush 4
      // 1e0: ishr
      // 1e1: istore 35
      // 1e3: aload 0
      // 1e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42692 ]
      // 1e7: lload 3
      // 1e8: invokedynamic N (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ed: lload 19
      // 1ef: bipush 1
      // 1f0: anewarray 206
      // 1f3: dup_x2
      // 1f4: dup_x2
      // 1f5: pop
      // 1f6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1f9: bipush 0
      // 1fa: swap
      // 1fb: aastore
      // 1fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42693 ]
      // 1ff: lload 3
      // 200: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 205: istore 36
      // 207: aload 0
      // 208: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42694 ]
      // 20b: lload 3
      // 20c: invokedynamic N (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 211: lload 9
      // 213: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42695 ]
      // 216: lload 3
      // 217: invokedynamic £ (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21c: istore 37
      // 21e: aload 0
      // 21f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42696 ]
      // 222: lload 3
      // 223: invokedynamic N (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 228: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42697 ]
      // 22b: lload 3
      // 22c: invokedynamic N (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 231: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42698 ]
      // 234: lload 3
      // 235: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/Iterable; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42699 ]
      // 23d: lload 3
      // 23e: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 243: astore 38
      // 245: aload 38
      // 247: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42700 ]
      // 24a: lload 3
      // 24b: invokedynamic £ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 250: ifeq 590
      // 253: aload 38
      // 255: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42701 ]
      // 258: lload 3
      // 259: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25e: checkcast net/minecraft/class_1297
      // 261: astore 39
      // 263: aload 39
      // 265: instanceof net/minecraft/class_1533
      // 268: ifne 272
      // 26b: goto 245
      // 26e: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 271: athrow
      // 272: aload 0
      // 273: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42702 ]
      // 276: lload 3
      // 277: invokedynamic N (Ljava/lang/Object;JJ)Ldev/krypton/4P; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27c: aload 39
      // 27e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42703 ]
      // 281: lload 3
      // 282: invokedynamic £ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1299; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 287: lload 11
      // 289: dup2_x1
      // 28a: pop2
      // 28b: bipush 2
      // 28c: anewarray 206
      // 28f: dup_x1
      // 290: swap
      // 291: bipush 1
      // 292: swap
      // 293: aastore
      // 294: dup_x2
      // 295: dup_x2
      // 296: pop
      // 297: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 29a: bipush 0
      // 29b: swap
      // 29c: aastore
      // 29d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42704 ]
      // 2a0: lload 3
      // 2a1: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a6: astore 40
      // 2a8: lload 3
      // 2a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42705 ]
      // 2ac: lcmp
      // 2ad: ifge 2bc
      // 2b0: aload 40
      // 2b2: ifnonnull 2bc
      // 2b5: goto 245
      // 2b8: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2bb: athrow
      // 2bc: aload 39
      // 2be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42706 ]
      // 2c1: lload 3
      // 2c2: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42707 ]
      // 2ca: lload 3
      // 2cb: lcmp
      // 2cc: iflt 30f
      // 2cf: aload 32
      // 2d1: ifnonnull 30f
      // 2d4: bipush 4
      // 2d5: ishr
      // 2d6: iload 34
      // 2d8: isub
      // 2d9: lload 3
      // 2da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42708 ]
      // 2dd: lcmp
      // 2de: ifgt 250
      // 2e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42709 ]
      // 2e4: lload 3
      // 2e5: invokedynamic G (IJJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ea: iload 33
      // 2ec: if_icmpgt 245
      // 2ef: goto 2f6
      // 2f2: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2f5: athrow
      // 2f6: aload 39
      // 2f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42710 ]
      // 2fb: lload 3
      // 2fc: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 301: bipush 4
      // 302: ishr
      // 303: iload 35
      // 305: isub
      // 306: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42711 ]
      // 309: lload 3
      // 30a: invokedynamic G (IJJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30f: iload 33
      // 311: if_icmple 31b
      // 314: goto 245
      // 317: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 31a: athrow
      // 31b: aload 0
      // 31c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42712 ]
      // 31f: lload 3
      // 320: invokedynamic N (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 325: aload 40
      // 327: lload 13
      // 329: bipush 2
      // 32a: anewarray 206
      // 32d: dup_x2
      // 32e: dup_x2
      // 32f: pop
      // 330: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 333: bipush 1
      // 334: swap
      // 335: aastore
      // 336: dup_x1
      // 337: swap
      // 338: bipush 0
      // 339: swap
      // 33a: aastore
      // 33b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42713 ]
      // 33e: lload 3
      // 33f: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 344: lload 15
      // 346: iload 36
      // 348: bipush 2
      // 349: anewarray 206
      // 34c: dup_x1
      // 34d: swap
      // 34e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 351: bipush 1
      // 352: swap
      // 353: aastore
      // 354: dup_x2
      // 355: dup_x2
      // 356: pop
      // 357: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 35a: bipush 0
      // 35b: swap
      // 35c: aastore
      // 35d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42714 ]
      // 360: lload 3
      // 361: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 366: astore 41
      // 368: lload 3
      // 369: aload 39
      // 36b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42715 ]
      // 36e: lload 3
      // 36f: invokedynamic £ (Ljava/lang/Object;JJ)Lnet/minecraft/class_238; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 374: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2461 ]
      // 377: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42716 ]
      // 37a: lload 3
      // 37b: invokedynamic £ (Ljava/lang/Object;DJJ)Lnet/minecraft/class_238; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 380: astore 42
      // 382: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42717 ]
      // 385: lcmp
      // 386: ifgt 453
      // 389: aload 2
      // 38a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42718 ]
      // 38d: lload 3
      // 38e: invokedynamic N (Ljava/lang/Object;JJ)Ldev/krypton/9x; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 393: aload 42
      // 395: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42719 ]
      // 398: lload 3
      // 399: invokedynamic N (Ljava/lang/Object;JJ)D bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39e: aload 42
      // 3a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42720 ]
      // 3a3: lload 3
      // 3a4: invokedynamic N (Ljava/lang/Object;JJ)D bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a9: aload 32
      // 3ab: ifnonnull 494
      // 3ae: aload 42
      // 3b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42721 ]
      // 3b3: lload 3
      // 3b4: invokedynamic N (Ljava/lang/Object;JJ)D bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b9: aload 42
      // 3bb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42722 ]
      // 3be: lload 3
      // 3bf: invokedynamic N (Ljava/lang/Object;JJ)D bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c4: aload 42
      // 3c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42723 ]
      // 3c9: lload 3
      // 3ca: invokedynamic N (Ljava/lang/Object;JJ)D bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3cf: aload 42
      // 3d1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42724 ]
      // 3d4: lload 3
      // 3d5: invokedynamic N (Ljava/lang/Object;JJ)D bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3da: aload 41
      // 3dc: aload 41
      // 3de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42725 ]
      // 3e1: lload 3
      // 3e2: invokedynamic j (JJ)Ldev/krypton/1H; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e7: bipush 0
      // 3e8: lload 17
      // 3ea: bipush 11
      // 3ec: anewarray 206
      // 3ef: dup_x2
      // 3f0: dup_x2
      // 3f1: pop
      // 3f2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3f5: bipush 10
      // 3f7: swap
      // 3f8: aastore
      // 3f9: dup_x1
      // 3fa: swap
      // 3fb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3fe: bipush 9
      // 400: swap
      // 401: aastore
      // 402: dup_x1
      // 403: swap
      // 404: bipush 8
      // 406: swap
      // 407: aastore
      // 408: dup_x1
      // 409: swap
      // 40a: bipush 7
      // 40c: swap
      // 40d: aastore
      // 40e: dup_x1
      // 40f: swap
      // 410: bipush 6
      // 412: swap
      // 413: aastore
      // 414: dup_x2
      // 415: dup_x2
      // 416: pop
      // 417: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 41a: bipush 5
      // 41b: swap
      // 41c: aastore
      // 41d: dup_x2
      // 41e: dup_x2
      // 41f: pop
      // 420: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 423: bipush 4
      // 424: swap
      // 425: aastore
      // 426: dup_x2
      // 427: dup_x2
      // 428: pop
      // 429: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 42c: bipush 3
      // 42d: swap
      // 42e: aastore
      // 42f: dup_x2
      // 430: dup_x2
      // 431: pop
      // 432: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 435: bipush 2
      // 436: swap
      // 437: aastore
      // 438: dup_x2
      // 439: dup_x2
      // 43a: pop
      // 43b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 43e: bipush 1
      // 43f: swap
      // 440: aastore
      // 441: dup_x2
      // 442: dup_x2
      // 443: pop
      // 444: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 447: bipush 0
      // 448: swap
      // 449: aastore
      // 44a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42726 ]
      // 44d: lload 3
      // 44e: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 453: iload 37
      // 455: ifeq 58b
      // 458: goto 45f
      // 45b: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 45e: athrow
      // 45f: aload 2
      // 460: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42727 ]
      // 463: lload 3
      // 464: invokedynamic N (Ljava/lang/Object;JJ)Ldev/krypton/9x; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 469: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42728 ]
      // 46c: lload 3
      // 46d: invokedynamic j (JJ)Lnet/minecraft/class_243; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 472: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42729 ]
      // 475: lload 3
      // 476: invokedynamic N (Ljava/lang/Object;JJ)D bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42730 ]
      // 47e: lload 3
      // 47f: invokedynamic j (JJ)Lnet/minecraft/class_243; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 484: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42731 ]
      // 487: lload 3
      // 488: invokedynamic N (Ljava/lang/Object;JJ)D bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48d: goto 494
      // 490: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 493: athrow
      // 494: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42732 ]
      // 497: lload 3
      // 498: invokedynamic j (JJ)Lnet/minecraft/class_243; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42733 ]
      // 4a0: lload 3
      // 4a1: invokedynamic N (Ljava/lang/Object;JJ)D bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a6: aload 39
      // 4a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42734 ]
      // 4ab: lload 3
      // 4ac: invokedynamic £ (Ljava/lang/Object;JJ)D bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b1: aload 39
      // 4b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42735 ]
      // 4b6: lload 3
      // 4b7: invokedynamic £ (Ljava/lang/Object;JJ)D bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4bc: aload 39
      // 4be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42736 ]
      // 4c1: lload 3
      // 4c2: invokedynamic £ (Ljava/lang/Object;JJ)D bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c7: aload 0
      // 4c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42737 ]
      // 4cb: lload 3
      // 4cc: invokedynamic N (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d1: aload 40
      // 4d3: lload 13
      // 4d5: bipush 2
      // 4d6: anewarray 206
      // 4d9: dup_x2
      // 4da: dup_x2
      // 4db: pop
      // 4dc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4df: bipush 1
      // 4e0: swap
      // 4e1: aastore
      // 4e2: dup_x1
      // 4e3: swap
      // 4e4: bipush 0
      // 4e5: swap
      // 4e6: aastore
      // 4e7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42738 ]
      // 4ea: lload 3
      // 4eb: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f0: lload 15
      // 4f2: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5075 ]
      // 4f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42739 ]
      // 4f8: lload 3
      // 4f9: lxor
      // 4fa: invokedynamic h (IJ)I bsm=dev/krypton/6v.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ff: bipush 2
      // 500: anewarray 206
      // 503: dup_x1
      // 504: swap
      // 505: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 508: bipush 1
      // 509: swap
      // 50a: aastore
      // 50b: dup_x2
      // 50c: dup_x2
      // 50d: pop
      // 50e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 511: bipush 0
      // 512: swap
      // 513: aastore
      // 514: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42740 ]
      // 517: lload 3
      // 518: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51d: astore 21
      // 51f: dstore 22
      // 521: dstore 24
      // 523: dstore 26
      // 525: dstore 28
      // 527: dstore 30
      // 529: lload 5
      // 52b: dload 30
      // 52d: dload 28
      // 52f: dload 26
      // 531: dload 24
      // 533: dload 22
      // 535: aload 21
      // 537: bipush 8
      // 539: anewarray 206
      // 53c: dup_x1
      // 53d: swap
      // 53e: bipush 7
      // 540: swap
      // 541: aastore
      // 542: dup_x2
      // 543: dup_x2
      // 544: pop
      // 545: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 548: bipush 6
      // 54a: swap
      // 54b: aastore
      // 54c: dup_x2
      // 54d: dup_x2
      // 54e: pop
      // 54f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 552: bipush 5
      // 553: swap
      // 554: aastore
      // 555: dup_x2
      // 556: dup_x2
      // 557: pop
      // 558: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 55b: bipush 4
      // 55c: swap
      // 55d: aastore
      // 55e: dup_x2
      // 55f: dup_x2
      // 560: pop
      // 561: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 564: bipush 3
      // 565: swap
      // 566: aastore
      // 567: dup_x2
      // 568: dup_x2
      // 569: pop
      // 56a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 56d: bipush 2
      // 56e: swap
      // 56f: aastore
      // 570: dup_x2
      // 571: dup_x2
      // 572: pop
      // 573: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 576: bipush 1
      // 577: swap
      // 578: aastore
      // 579: dup_x2
      // 57a: dup_x2
      // 57b: pop
      // 57c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 57f: bipush 0
      // 580: swap
      // 581: aastore
      // 582: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42741 ]
      // 585: lload 3
      // 586: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58b: aload 32
      // 58d: ifnull 245
      // 590: return
   }

   private void _/* $VF was: 3*/(long param1, class_1923 param3, class_2818 param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/6v.b J
      // 003: lload 1
      // 004: lxor
      // 005: lstore 1
      // 006: lload 1
      // 007: dup2
      // 008: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42742 ]
      // 00b: lxor
      // 00c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42743 ]
      // 00f: land
      // 010: lstore 5
      // 012: dup2
      // 013: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42744 ]
      // 016: lxor
      // 017: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42745 ]
      // 01a: land
      // 01b: lstore 7
      // 01d: dup2
      // 01e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42746 ]
      // 021: lxor
      // 022: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42747 ]
      // 025: land
      // 026: lstore 9
      // 028: dup2
      // 029: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42748 ]
      // 02c: lxor
      // 02d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42749 ]
      // 030: land
      // 031: lstore 11
      // 033: pop2
      // 034: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 037: astore 13
      // 039: aload 0
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42750 ]
      // 03d: lload 1
      // 03e: invokedynamic N (Ljava/lang/Object;JJ)Ldev/krypton/4P; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: lload 9
      // 045: bipush 1
      // 046: anewarray 206
      // 049: dup_x2
      // 04a: dup_x2
      // 04b: pop
      // 04c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 04f: bipush 0
      // 050: swap
      // 051: aastore
      // 052: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42751 ]
      // 055: lload 1
      // 056: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: astore 14
      // 05d: aload 13
      // 05f: aload 14
      // 061: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42752 ]
      // 064: lload 1
      // 065: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/util/stream/Stream; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, dev/krypton/6v.4 (Ljava/lang/Object;)Z, (Ljava/lang/Object;)Z ]
      // 06f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42753 ]
      // 072: lload 1
      // 073: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: istore 15
      // 07a: ifnonnull 13f
      // 07d: aload 0
      // 07e: lload 1
      // 07f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42754 ]
      // 082: lcmp
      // 083: ifgt 124
      // 086: lload 5
      // 088: bipush 1
      // 089: anewarray 206
      // 08c: dup_x2
      // 08d: dup_x2
      // 08e: pop
      // 08f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 092: bipush 0
      // 093: swap
      // 094: aastore
      // 095: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42755 ]
      // 098: lload 1
      // 099: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: ifeq 123
      // 0a1: goto 0a8
      // 0a4: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a7: athrow
      // 0a8: iload 15
      // 0aa: aload 13
      // 0ac: ifnonnull 13e
      // 0af: goto 0b6
      // 0b2: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b5: athrow
      // 0b6: ifeq 123
      // 0b9: goto 0c0
      // 0bc: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0bf: athrow
      // 0c0: aload 0
      // 0c1: aload 13
      // 0c3: ifnonnull 12b
      // 0c6: goto 0cd
      // 0c9: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0cc: athrow
      // 0cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42756 ]
      // 0d0: lload 1
      // 0d1: invokedynamic N (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: aload 3
      // 0d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42757 ]
      // 0da: lload 1
      // 0db: invokedynamic N (Ljava/lang/Object;JJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: lload 7
      // 0e2: dup2_x1
      // 0e3: pop2
      // 0e4: aload 3
      // 0e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42758 ]
      // 0e8: lload 1
      // 0e9: invokedynamic N (Ljava/lang/Object;JJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: bipush 4
      // 0ef: anewarray 206
      // 0f2: dup_x1
      // 0f3: swap
      // 0f4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0f7: bipush 3
      // 0f8: swap
      // 0f9: aastore
      // 0fa: dup_x1
      // 0fb: swap
      // 0fc: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ff: bipush 2
      // 100: swap
      // 101: aastore
      // 102: dup_x2
      // 103: dup_x2
      // 104: pop
      // 105: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 108: bipush 1
      // 109: swap
      // 10a: aastore
      // 10b: dup_x1
      // 10c: swap
      // 10d: bipush 0
      // 10e: swap
      // 10f: aastore
      // 110: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42759 ]
      // 113: lload 1
      // 114: invokedynamic G (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: ifne 140
      // 11c: goto 123
      // 11f: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 122: athrow
      // 123: aload 0
      // 124: goto 12b
      // 127: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 12a: athrow
      // 12b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42760 ]
      // 12e: lload 1
      // 12f: invokedynamic N (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: aload 3
      // 135: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42761 ]
      // 138: lload 1
      // 139: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: pop
      // 13f: return
      // 140: aload 4
      // 142: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42762 ]
      // 145: lload 1
      // 146: invokedynamic £ (Ljava/lang/Object;JJ)[Lnet/minecraft/class_2826; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: astore 16
      // 14d: aload 4
      // 14f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42763 ]
      // 152: lload 1
      // 153: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158: istore 17
      // 15a: aload 3
      // 15b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42764 ]
      // 15e: lload 1
      // 15f: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: istore 18
      // 166: aload 3
      // 167: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42765 ]
      // 16a: lload 1
      // 16b: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: istore 19
      // 172: bipush 0
      // 173: istore 20
      // 175: iload 20
      // 177: aload 16
      // 179: arraylength
      // 17a: if_icmpge 2ec
      // 17d: aload 16
      // 17f: iload 20
      // 181: aaload
      // 182: astore 21
      // 184: aload 13
      // 186: lload 1
      // 187: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42766 ]
      // 18a: lcmp
      // 18b: ifge 193
      // 18e: ifnonnull 3f8
      // 191: aload 13
      // 193: lload 1
      // 194: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42767 ]
      // 197: lcmp
      // 198: ifge 2e9
      // 19b: ifnonnull 2e7
      // 19e: goto 1a5
      // 1a1: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1a4: athrow
      // 1a5: aload 21
      // 1a7: ifnull 2dc
      // 1aa: goto 1b1
      // 1ad: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1b0: athrow
      // 1b1: aload 21
      // 1b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42768 ]
      // 1b6: lload 1
      // 1b7: invokedynamic £ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bc: aload 13
      // 1be: ifnonnull 1e1
      // 1c1: goto 1c8
      // 1c4: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1c7: athrow
      // 1c8: ifeq 1da
      // 1cb: goto 1d2
      // 1ce: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1d1: athrow
      // 1d2: lload 1
      // 1d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42769 ]
      // 1d6: lcmp
      // 1d7: iflt 2dc
      // 1da: iload 17
      // 1dc: iload 20
      // 1de: iadd
      // 1df: bipush 4
      // 1e0: ishl
      // 1e1: istore 22
      // 1e3: bipush 0
      // 1e4: istore 23
      // 1e6: iload 23
      // 1e8: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5076 ]
      // 1eb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42770 ]
      // 1ee: lload 1
      // 1ef: lxor
      // 1f0: invokedynamic h (IJ)I bsm=dev/krypton/6v.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f5: if_icmpge 2dc
      // 1f8: bipush 0
      // 1f9: aload 13
      // 1fb: ifnonnull 177
      // 1fe: istore 24
      // 200: iload 24
      // 202: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5077 ]
      // 205: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42771 ]
      // 208: lload 1
      // 209: lxor
      // 20a: invokedynamic h (IJ)I bsm=dev/krypton/6v.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20f: if_icmpge 2cc
      // 212: bipush 0
      // 213: aload 13
      // 215: ifnonnull 1e8
      // 218: istore 25
      // 21a: iload 25
      // 21c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5078 ]
      // 21f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42772 ]
      // 222: lload 1
      // 223: lxor
      // 224: invokedynamic h (IJ)I bsm=dev/krypton/6v.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 229: if_icmpge 2bc
      // 22c: aload 21
      // 22e: iload 23
      // 230: iload 24
      // 232: iload 25
      // 234: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42773 ]
      // 237: lload 1
      // 238: invokedynamic £ (Ljava/lang/Object;IIIJJ)Lnet/minecraft/class_2680; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23d: astore 26
      // 23f: aload 13
      // 241: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42774 ]
      // 244: lload 1
      // 245: lcmp
      // 246: ifle 2c9
      // 249: aload 26
      // 24b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42775 ]
      // 24e: lload 1
      // 24f: invokedynamic £ (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 254: astore 27
      // 256: ifnonnull 2c7
      // 259: aload 13
      // 25b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42776 ]
      // 25e: lload 1
      // 25f: lcmp
      // 260: ifle 2b9
      // 263: ifnonnull 2b7
      // 266: goto 26d
      // 269: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 26c: athrow
      // 26d: aload 14
      // 26f: aload 27
      // 271: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42777 ]
      // 274: lload 1
      // 275: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27a: ifeq 2b4
      // 27d: goto 284
      // 280: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 283: athrow
      // 284: new net/minecraft/class_2338
      // 287: dup
      // 288: iload 18
      // 28a: iload 23
      // 28c: iadd
      // 28d: iload 22
      // 28f: iload 24
      // 291: iadd
      // 292: iload 19
      // 294: iload 25
      // 296: iadd
      // 297: invokespecial net/minecraft/class_2338.<init> (III)V
      // 29a: astore 28
      // 29c: aload 0
      // 29d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42778 ]
      // 2a0: lload 1
      // 2a1: invokedynamic N (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a6: aload 28
      // 2a8: aload 27
      // 2aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42779 ]
      // 2ad: lload 1
      // 2ae: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b3: pop
      // 2b4: iinc 25 1
      // 2b7: aload 13
      // 2b9: ifnull 21a
      // 2bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42780 ]
      // 2bf: lload 1
      // 2c0: lcmp
      // 2c1: ifle 2c7
      // 2c4: iinc 24 1
      // 2c7: aload 13
      // 2c9: ifnull 200
      // 2cc: iinc 23 1
      // 2cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42781 ]
      // 2d2: lload 1
      // 2d3: lcmp
      // 2d4: iflt 2e4
      // 2d7: aload 13
      // 2d9: ifnull 1e6
      // 2dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42782 ]
      // 2df: lload 1
      // 2e0: lcmp
      // 2e1: iflt 3b7
      // 2e4: iinc 20 1
      // 2e7: aload 13
      // 2e9: ifnull 175
      // 2ec: aload 0
      // 2ed: aload 3
      // 2ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42783 ]
      // 2f1: lload 1
      // 2f2: invokedynamic N (Ljava/lang/Object;JJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f7: bipush 1
      // 2f8: isub
      // 2f9: lload 11
      // 2fb: dup2_x1
      // 2fc: pop2
      // 2fd: aload 3
      // 2fe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42784 ]
      // 301: lload 1
      // 302: invokedynamic N (Ljava/lang/Object;JJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 307: bipush 3
      // 308: anewarray 206
      // 30b: dup_x1
      // 30c: swap
      // 30d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 310: bipush 2
      // 311: swap
      // 312: aastore
      // 313: dup_x1
      // 314: swap
      // 315: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 318: bipush 1
      // 319: swap
      // 31a: aastore
      // 31b: dup_x2
      // 31c: dup_x2
      // 31d: pop
      // 31e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 321: bipush 0
      // 322: swap
      // 323: aastore
      // 324: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42785 ]
      // 327: lload 1
      // 328: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32d: lload 1
      // 32e: aload 0
      // 32f: aload 3
      // 330: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42786 ]
      // 333: lload 1
      // 334: invokedynamic N (Ljava/lang/Object;JJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 339: bipush 1
      // 33a: iadd
      // 33b: lload 11
      // 33d: dup2_x1
      // 33e: pop2
      // 33f: aload 3
      // 340: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42787 ]
      // 343: lload 1
      // 344: invokedynamic N (Ljava/lang/Object;JJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 349: bipush 3
      // 34a: anewarray 206
      // 34d: dup_x1
      // 34e: swap
      // 34f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 352: bipush 2
      // 353: swap
      // 354: aastore
      // 355: dup_x1
      // 356: swap
      // 357: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 35a: bipush 1
      // 35b: swap
      // 35c: aastore
      // 35d: dup_x2
      // 35e: dup_x2
      // 35f: pop
      // 360: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 363: bipush 0
      // 364: swap
      // 365: aastore
      // 366: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42788 ]
      // 369: lload 1
      // 36a: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42789 ]
      // 372: lcmp
      // 373: ifgt 3f8
      // 376: aload 0
      // 377: aload 3
      // 378: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42790 ]
      // 37b: lload 1
      // 37c: invokedynamic N (Ljava/lang/Object;JJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 381: lload 11
      // 383: dup2_x1
      // 384: pop2
      // 385: aload 3
      // 386: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42791 ]
      // 389: lload 1
      // 38a: invokedynamic N (Ljava/lang/Object;JJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38f: bipush 1
      // 390: isub
      // 391: bipush 3
      // 392: anewarray 206
      // 395: dup_x1
      // 396: swap
      // 397: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 39a: bipush 2
      // 39b: swap
      // 39c: aastore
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
      // 3ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42792 ]
      // 3b1: lload 1
      // 3b2: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b7: aload 0
      // 3b8: aload 3
      // 3b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42793 ]
      // 3bc: lload 1
      // 3bd: invokedynamic N (Ljava/lang/Object;JJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c2: lload 11
      // 3c4: dup2_x1
      // 3c5: pop2
      // 3c6: aload 3
      // 3c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42794 ]
      // 3ca: lload 1
      // 3cb: invokedynamic N (Ljava/lang/Object;JJ)I bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d0: bipush 1
      // 3d1: iadd
      // 3d2: bipush 3
      // 3d3: anewarray 206
      // 3d6: dup_x1
      // 3d7: swap
      // 3d8: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3db: bipush 2
      // 3dc: swap
      // 3dd: aastore
      // 3de: dup_x1
      // 3df: swap
      // 3e0: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3e3: bipush 1
      // 3e4: swap
      // 3e5: aastore
      // 3e6: dup_x2
      // 3e7: dup_x2
      // 3e8: pop
      // 3e9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3ec: bipush 0
      // 3ed: swap
      // 3ee: aastore
      // 3ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42795 ]
      // 3f2: lload 1
      // 3f3: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f8: return
   }

   private static boolean _/* $VF was: 4*/(Object var0) {
      return var0 instanceof class_2248;
   }

   private void _/* $VF was: 4*/(int param1, int param2, long param3, int param5, boolean param6, class_2248 param7) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/6v.b J
      // 003: lload 3
      // 004: lxor
      // 005: lstore 3
      // 006: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 009: astore 8
      // 00b: new net/minecraft/class_2338
      // 00e: dup
      // 00f: iload 1
      // 010: iload 2
      // 011: iload 5
      // 013: invokespecial net/minecraft/class_2338.<init> (III)V
      // 016: astore 9
      // 018: aload 8
      // 01a: ifnonnull 048
      // 01d: iload 6
      // 01f: ifeq 055
      // 022: goto 029
      // 025: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 028: athrow
      // 029: aload 0
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42796 ]
      // 02d: lload 3
      // 02e: invokedynamic N (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: aload 9
      // 035: aload 7
      // 037: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42797 ]
      // 03a: lload 3
      // 03b: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: pop
      // 041: goto 048
      // 044: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 047: athrow
      // 048: aload 8
      // 04a: lload 3
      // 04b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42798 ]
      // 04e: lcmp
      // 04f: ifge 06a
      // 052: ifnull 072
      // 055: aload 0
      // 056: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42799 ]
      // 059: lload 3
      // 05a: invokedynamic N (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: aload 9
      // 061: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42800 ]
      // 064: lload 3
      // 065: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: pop
      // 06b: goto 072
      // 06e: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 071: athrow
      // 072: bipush -1
      // 073: istore 10
      // 075: iload 10
      // 077: bipush 1
      // 078: if_icmpgt 16d
      // 07b: bipush -1
      // 07c: istore 11
      // 07e: iload 11
      // 080: bipush 1
      // 081: if_icmpgt 15d
      // 084: bipush -1
      // 085: aload 8
      // 087: ifnonnull 077
      // 08a: istore 12
      // 08c: iload 12
      // 08e: bipush 1
      // 08f: if_icmpgt 14d
      // 092: iload 10
      // 094: aload 8
      // 096: ifnonnull 080
      // 099: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42801 ]
      // 09c: lload 3
      // 09d: lcmp
      // 09e: iflt 085
      // 0a1: aload 8
      // 0a3: lload 3
      // 0a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42802 ]
      // 0a7: lcmp
      // 0a8: ifgt 0bc
      // 0ab: ifnonnull 0ba
      // 0ae: ifne 0d1
      // 0b1: goto 0b8
      // 0b4: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b7: athrow
      // 0b8: iload 11
      // 0ba: aload 8
      // 0bc: ifnonnull 0cb
      // 0bf: ifne 0d1
      // 0c2: goto 0c9
      // 0c5: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c8: athrow
      // 0c9: iload 12
      // 0cb: ifne 0d1
      // 0ce: goto 145
      // 0d1: new net/minecraft/class_2338
      // 0d4: dup
      // 0d5: iload 1
      // 0d6: iload 10
      // 0d8: iadd
      // 0d9: iload 2
      // 0da: iload 11
      // 0dc: iadd
      // 0dd: iload 5
      // 0df: iload 12
      // 0e1: iadd
      // 0e2: invokespecial net/minecraft/class_2338.<init> (III)V
      // 0e5: astore 13
      // 0e7: aload 8
      // 0e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42803 ]
      // 0ec: lload 3
      // 0ed: lcmp
      // 0ee: iflt 14a
      // 0f1: ifnonnull 148
      // 0f4: aload 0
      // 0f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42804 ]
      // 0f8: lload 3
      // 0f9: invokedynamic N (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: aload 13
      // 100: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42805 ]
      // 103: lload 3
      // 104: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: ifeq 145
      // 10c: goto 113
      // 10f: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 112: athrow
      // 113: aload 0
      // 114: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42806 ]
      // 117: lload 3
      // 118: invokedynamic N (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: aload 13
      // 11f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42807 ]
      // 122: lload 3
      // 123: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: checkcast net/minecraft/class_2248
      // 12b: astore 14
      // 12d: aload 0
      // 12e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42808 ]
      // 131: lload 3
      // 132: invokedynamic N (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: aload 13
      // 139: aload 14
      // 13b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42809 ]
      // 13e: lload 3
      // 13f: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: pop
      // 145: iinc 12 1
      // 148: aload 8
      // 14a: ifnull 08c
      // 14d: lload 3
      // 14e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42810 ]
      // 151: lcmp
      // 152: ifgt 168
      // 155: iinc 11 1
      // 158: aload 8
      // 15a: ifnull 07e
      // 15d: lload 3
      // 15e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42811 ]
      // 161: lcmp
      // 162: ifge 16d
      // 165: iinc 10 1
      // 168: aload 8
      // 16a: ifnull 075
      // 16d: return
   }

   private boolean _/* $VF was: 2*/(long var1, class_1923 var3) {
      var1 = b ^ var1;
      long var4 = (var1 ^ (long)Constants.cl<"c",42812>()) & (long)Constants.cl<"c",42813>();
      0Z[] var6 = 7G.1();

      try {
         4X var10000 = c<"N">(this, (long)Constants.cl<"c",42814>(), var1);
         Object[] var10005 = new Object[]{null, null, null, c<"N">(var3, (long)Constants.cl<"c",42816>(), var1)};
         var10005[2] = c<"N">(var3, (long)Constants.cl<"c",42815>(), var1);
         var10005[1] = var4;
         var10005[0] = var10000;
         boolean var9 = c<"G">(var10005, (long)Constants.cl<"c",42817>(), var1);
         if (var6 != null) {
            return var9;
         }

         if (!var9) {
            return true;
         }
      } catch (2Q var7) {
         throw a(var7);
      }

      return false;
   }

   private boolean _/* $VF was: 1*/(long var1, class_2338 var3) {
      var1 = b ^ var1;
      long var4 = (var1 ^ (long)Constants.cl<"c",42818>()) & (long)Constants.cl<"c",42819>();
      0Z[] var6 = 7G.1();

      try {
         boolean var10000 = c<"G">(new Object[]{var4, c<"N">(this, (long)Constants.cl<"c",42820>(), var1), var3}, (long)Constants.cl<"c",42821>(), var1);
         if (var6 != null) {
            return var10000;
         }

         if (!var10000) {
            return true;
         }
      } catch (2Q var7) {
         throw a(var7);
      }

      return false;
   }

   private void _/* $VF was: 2*/(long param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/6v.b J
      // 03: lload 1
      // 04: lxor
      // 05: lstore 1
      // 06: lload 1
      // 07: dup2
      // 08: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42822 ]
      // 0b: lxor
      // 0c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42823 ]
      // 0f: land
      // 10: lstore 3
      // 11: pop2
      // 12: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 15: astore 5
      // 17: aload 0
      // 18: aload 5
      // 1a: ifnonnull 46
      // 1d: lload 3
      // 1e: bipush 1
      // 1f: anewarray 206
      // 22: dup_x2
      // 23: dup_x2
      // 24: pop
      // 25: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 28: bipush 0
      // 29: swap
      // 2a: aastore
      // 2b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42824 ]
      // 2e: lload 1
      // 2f: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: ifeq 4f
      // 37: goto 3e
      // 3a: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3d: athrow
      // 3e: aload 0
      // 3f: goto 46
      // 42: invokestatic dev/krypton/6v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 45: athrow
      // 46: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42825 ]
      // 49: lload 1
      // 4a: invokedynamic £ (Ljava/lang/Object;JJ)V bsm=dev/krypton/6v.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: return
   }

   static {
      a.b804821ee8d998c32.a.init(6v.class, 52);
      b();
      long var0 = b ^ 96045947150007L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[15];
      int var5 = 0;
      String var6 = "7¢;ê\u0010\"ºè\u0094Ýá*÷\u007f\u0095t¹4\u000bB®>mKÙ/DÑ2+ÆÆ8T +\u0096!ªê_Û\u00017QEg\u0099\u0086G\u0004o-S\u008a\u0011±sFÕtþîùù [9Oê>\"\u0097\u0086ùoª\u0011¬Ñ\u009dI\u001cì\u00844ÇÀè9èÓF®0LP~#!;®0Ò";
      int var7 = "7¢;ê\u0010\"ºè\u0094Ýá*÷\u007f\u0095t¹4\u000bB®>mKÙ/DÑ2+ÆÆ8T +\u0096!ªê_Û\u00017QEg\u0099\u0086G\u0004o-S\u008a\u0011±sFÕtþîùù [9Oê>\"\u0097\u0086ùoª\u0011¬Ñ\u009dI\u001cì\u00844ÇÀè9èÓF®0LP~#!;®0Ò"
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
                     d = new Integer[15];
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "ÂFdì\u0088µ\u0091\"<ïy\u009b\u008aoCõ";
                  var7 = "ÂFdì\u0088µ\u0091\"<ïy\u009b\u008aoCõ".length();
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
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",42826>()) ^ (int)Constants.ci<"c",5079>();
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
                  Cipher.getInstance((String)Constants.cs<"c",25491>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",25492>()),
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
            throw new RuntimeException((String)Constants.cs<"c",25493>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",5080>()) << 24
            | (var10[5] & (int)Constants.ci<"c",5081>()) << 16
            | (var10[6] & (int)Constants.ci<"c",5082>()) << 8
            | var10[7] & (int)Constants.ci<"c",5083>();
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
            (String)Constants.cs<"c",25494>() + (String)Constants.cs<"c",25495>() + var1 + (String)Constants.cs<"c",25496>() + var2.toString(), var5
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
               case 0 -> 39;
               case 1 -> 50;
               case 2 -> 31;
               case 3 -> 43;
               case 4 -> 7;
               case 5 -> 56;
               case 6 -> 21;
               case 7 -> 0;
               case 8 -> 19;
               case 9 -> 33;
               case 10 -> 29;
               case 11 -> 8;
               case 12 -> 5;
               case 13 -> 55;
               case 14 -> 34;
               case 15 -> 3;
               case 16 -> 22;
               case 17 -> 26;
               case 18 -> 28;
               case 19 -> 38;
               case 20 -> 63;
               case 21 -> 49;
               case 22 -> 24;
               case 23 -> 18;
               case 24 -> 54;
               case 25 -> 51;
               case 26 -> 42;
               case 27 -> 14;
               case 28 -> 36;
               case 29 -> 6;
               case 30 -> 44;
               case 31 -> 12;
               case 32 -> 20;
               case 33 -> 30;
               case 34 -> 60;
               case 35 -> 13;
               case 36 -> 11;
               case 37 -> 47;
               case 38 -> 58;
               case 39 -> 1;
               case 40 -> 15;
               case 41 -> 41;
               case 42 -> 23;
               case 43 -> 45;
               case 44 -> 16;
               case 45 -> 57;
               case 46 -> 4;
               case 47 -> 37;
               case 48 -> 53;
               case 49 -> 62;
               case 50 -> 52;
               case 51 -> 25;
               case 52 -> 46;
               case 53 -> 17;
               case 54 -> 48;
               case 55 -> 61;
               case 56 -> 2;
               case 57 -> 9;
               case 58 -> 35;
               case 59 -> 40;
               case 60 -> 59;
               case 61 -> 27;
               case 62 -> 32;
               default -> 10;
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
      i[0] = (String)Constants.cs<"c",25497>();
      var10000[1] = int.class;
      j[1] = (String)Constants.cs<"c",25498>();
      var10000[2] = (String)Constants.cs<"c",25499>();
      var10000[3] = (String)Constants.cs<"c",25500>();
      var10000[4] = (String)Constants.cs<"c",25501>();
      var10000[5] = (String)Constants.cs<"c",25502>();
      var10000[6] = (String)Constants.cs<"c",25503>();
      var10000[7] = (String)Constants.cs<"c",25504>();
      var10000[8] = (String)Constants.cs<"c",25505>();
      var10000[9] = (String)Constants.cs<"c",25506>();
      var10000[10] = (String)Constants.cs<"c",25507>();
      var10000[11] = (String)Constants.cs<"c",25508>();
      var10000[12] = (String)Constants.cs<"c",25509>();
      var10000[13] = double.class;
      j[13] = (String)Constants.cs<"c",25510>();
      var10000[14] = (String)Constants.cs<"c",25511>();
      var10000[15] = (String)Constants.cs<"c",25512>();
      var10000[16] = (String)Constants.cs<"c",25513>();
      var10000[17] = (String)Constants.cs<"c",25514>();
      var10000[18] = boolean.class;
      j[18] = (String)Constants.cs<"c",25515>();
      var10000[19] = (String)Constants.cs<"c",25516>();
      var10000[20] = void.class;
      j[20] = (String)Constants.cs<"c",25517>();
      var10000[21] = (String)Constants.cs<"c",25518>();
      var10000[22] = (String)Constants.cs<"c",25519>();
      var10000[23] = (String)Constants.cs<"c",25520>();
      var10000[24] = (String)Constants.cs<"c",25521>();
      var10000[25] = (String)Constants.cs<"c",25522>();
      var10000[26] = long.class;
      j[26] = (String)Constants.cs<"c",25523>();
      var10000[27] = (String)Constants.cs<"c",25524>();
      var10000[28] = (String)Constants.cs<"c",25525>();
      var10000[29] = (String)Constants.cs<"c",25526>();
      var10000[30] = (String)Constants.cs<"c",25527>();
      var10000[31] = (String)Constants.cs<"c",25528>();
      var10000[32] = (String)Constants.cs<"c",25529>();
      var10000[33] = (String)Constants.cs<"c",25530>();
      var10000[34] = (String)Constants.cs<"c",25531>();
      var10000[35] = (String)Constants.cs<"c",25532>();
      var10000[36] = (String)Constants.cs<"c",25533>();
      var10000[37] = (String)Constants.cs<"c",25534>();
      var10000[38] = (String)Constants.cs<"c",25535>();
      var10000[39] = (String)Constants.cs<"c",25536>();
      var10000[40] = (String)Constants.cs<"c",25537>();
      var10000[41] = (String)Constants.cs<"c",25538>();
      var10000[42] = (String)Constants.cs<"c",25539>();
      var10000[43] = (String)Constants.cs<"c",25540>();
      var10000[44] = (String)Constants.cs<"c",25541>();
      var10000[45] = (String)Constants.cs<"c",25542>();
      var10000[46] = (String)Constants.cs<"c",25543>();
      var10000[47] = (String)Constants.cs<"c",25544>();
      var10000[48] = (String)Constants.cs<"c",25545>();
      var10000[49] = (String)Constants.cs<"c",25546>();
      var10000[50] = (String)Constants.cs<"c",25547>();
      var10000[51] = (String)Constants.cs<"c",25548>();
      var10000[52] = (String)Constants.cs<"c",25549>();
      var10000[53] = (String)Constants.cs<"c",25550>();
      var10000[54] = (String)Constants.cs<"c",25551>();
      var10000[55] = (String)Constants.cs<"c",25552>();
      var10000[56] = (String)Constants.cs<"c",25553>();
      var10000[57] = (String)Constants.cs<"c",25554>();
      var10000[58] = (String)Constants.cs<"c",25555>();
      var10000[59] = (String)Constants.cs<"c",25556>();
      var10000[60] = (String)Constants.cs<"c",25557>();
      var10000[61] = (String)Constants.cs<"c",25558>();
      var10000[62] = (String)Constants.cs<"c",25559>();
      var10000[63] = (String)Constants.cs<"c",25560>();
      var10000[64] = (String)Constants.cs<"c",25561>();
      var10000[65] = (String)Constants.cs<"c",25562>();
      var10000[66] = (String)Constants.cs<"c",25563>();
      var10000[67] = (String)Constants.cs<"c",25564>();
      var10000[68] = (String)Constants.cs<"c",25565>();
      var10000[69] = (String)Constants.cs<"c",25566>();
      var10000[70] = (String)Constants.cs<"c",25567>();
      var10000[71] = (String)Constants.cs<"c",25568>();
      var10000[72] = (String)Constants.cs<"c",25569>();
      var10000[73] = (String)Constants.cs<"c",25570>();
      var10000[74] = (String)Constants.cs<"c",25571>();
      var10000[75] = (String)Constants.cs<"c",25572>();
      var10000[76] = (String)Constants.cs<"c",25573>();
      var10000[77] = (String)Constants.cs<"c",25574>();
      var10000[78] = (String)Constants.cs<"c",25575>();
      var10000[79] = (String)Constants.cs<"c",25576>();
      var10000[80] = (String)Constants.cs<"c",25577>();
      var10000[81] = (String)Constants.cs<"c",25578>();
      var10000[82] = (String)Constants.cs<"c",25579>();
      var10000[83] = (String)Constants.cs<"c",25580>();
      var10000[84] = (String)Constants.cs<"c",25581>();
      var10000[85] = (String)Constants.cs<"c",25582>();
      var10000[86] = (String)Constants.cs<"c",25583>();
      var10000[87] = (String)Constants.cs<"c",25584>();
      var10000[88] = (String)Constants.cs<"c",25585>();
      var10000[89] = (String)Constants.cs<"c",25586>();
      var10000[90] = (String)Constants.cs<"c",25587>();
      var10000[91] = (String)Constants.cs<"c",25588>();
      var10000[92] = (String)Constants.cs<"c",25589>();
      var10000[93] = (String)Constants.cs<"c",25590>();
      var10000[94] = (String)Constants.cs<"c",25591>();
      var10000[95] = (String)Constants.cs<"c",25592>();
      var10000[96] = (String)Constants.cs<"c",25593>();
      var10000[97] = (String)Constants.cs<"c",25594>();
      var10000[98] = (String)Constants.cs<"c",25595>();
      var10000[99] = (String)Constants.cs<"c",25596>();
      var10000[100] = (String)Constants.cs<"c",25597>();
      var10000[101] = (String)Constants.cs<"c",25598>();
      var10000[102] = (String)Constants.cs<"c",25599>();
      var10000[103] = (String)Constants.cs<"c",25600>();
      var10000[104] = (String)Constants.cs<"c",25601>();
      var10000[105] = (String)Constants.cs<"c",25602>();
      var10000[106] = (String)Constants.cs<"c",25603>();
      var10000[107] = (String)Constants.cs<"c",25604>();
      var10000[108] = (String)Constants.cs<"c",25605>();
      var10000[109] = (String)Constants.cs<"c",25606>();
      var10000[110] = (String)Constants.cs<"c",25607>();
      var10000[111] = (String)Constants.cs<"c",25608>();
      var10000[112] = (String)Constants.cs<"c",25609>();
      var10000[113] = (String)Constants.cs<"c",25610>();
      var10000[114] = (String)Constants.cs<"c",25611>();
      var10000[115] = (String)Constants.cs<"c",25612>();
      var10000[116] = (String)Constants.cs<"c",25613>();
      var10000[117] = (String)Constants.cs<"c",25614>();
      var10000[118] = (String)Constants.cs<"c",25615>();
      var10000[119] = (String)Constants.cs<"c",25616>();
      var10000[120] = (String)Constants.cs<"c",25617>();
      var10000[121] = (String)Constants.cs<"c",25618>();
      var10000[122] = (String)Constants.cs<"c",25619>();
      var10000[123] = (String)Constants.cs<"c",25620>();
      var10000[124] = (String)Constants.cs<"c",25621>();
      var10000[125] = (String)Constants.cs<"c",25622>();
      var10000[126] = (String)Constants.cs<"c",25623>();
      var10000[127] = (String)Constants.cs<"c",25624>();
      var10000[128] = (String)Constants.cs<"c",25625>();
      var10000[129] = (String)Constants.cs<"c",25626>();
      var10000[130] = (String)Constants.cs<"c",25627>();
      var10000[131] = (String)Constants.cs<"c",25628>();
      var10000[132] = (String)Constants.cs<"c",25629>();
      var10000[133] = (String)Constants.cs<"c",25630>();
      var10000[134] = (String)Constants.cs<"c",25631>();
      var10000[135] = (String)Constants.cs<"c",25632>();
      var10000[136] = (String)Constants.cs<"c",25633>();
      var10000[137] = (String)Constants.cs<"c",25634>();
      var10000[138] = (String)Constants.cs<"c",25635>();
      var10000[139] = (String)Constants.cs<"c",25636>();
      var10000[140] = (String)Constants.cs<"c",25637>();
      var10000[141] = (String)Constants.cs<"c",25638>();
      var10000[142] = (String)Constants.cs<"c",25639>();
      var10000[143] = (String)Constants.cs<"c",25640>();
      var10000[144] = (String)Constants.cs<"c",25641>();
      var10000[145] = (String)Constants.cs<"c",25642>();
      var10000[146] = (String)Constants.cs<"c",25643>();
      var10000[147] = (String)Constants.cs<"c",25644>();
      var10000[148] = (String)Constants.cs<"c",25645>();
      var10000[149] = (String)Constants.cs<"c",25646>();
      var10000[150] = (String)Constants.cs<"c",25647>();
      var10000[151] = (String)Constants.cs<"c",25648>();
      var10000[152] = (String)Constants.cs<"c",25649>();
      var10000[153] = (String)Constants.cs<"c",25650>();
      var10000[154] = (String)Constants.cs<"c",25651>();
      var10000[155] = (String)Constants.cs<"c",25652>();
      var10000[156] = (String)Constants.cs<"c",25653>();
      var10000[157] = (String)Constants.cs<"c",25654>();
      var10000[158] = (String)Constants.cs<"c",25655>();
      var10000[159] = (String)Constants.cs<"c",25656>();
      var10000[160] = (String)Constants.cs<"c",25657>();
      var10000[161] = (String)Constants.cs<"c",25658>();
      var10000[162] = (String)Constants.cs<"c",25659>();
      var10000[163] = (String)Constants.cs<"c",25660>();
      var10000[164] = (String)Constants.cs<"c",25661>();
      var10000[165] = (String)Constants.cs<"c",25662>();
      var10000[166] = (String)Constants.cs<"c",25663>();
      var10000[167] = (String)Constants.cs<"c",25664>();
      var10000[168] = (String)Constants.cs<"c",25665>();
      var10000[169] = (String)Constants.cs<"c",25666>();
      var10000[170] = (String)Constants.cs<"c",25667>();
      var10000[171] = (String)Constants.cs<"c",25668>();
      var10000[172] = (String)Constants.cs<"c",25669>();
      var10000[173] = (String)Constants.cs<"c",25670>();
      var10000[174] = (String)Constants.cs<"c",25671>();
      var10000[175] = (String)Constants.cs<"c",25672>();
      var10000[176] = (String)Constants.cs<"c",25673>();
      var10000[177] = (String)Constants.cs<"c",25674>();
      var10000[178] = (String)Constants.cs<"c",25675>();
      var10000[179] = (String)Constants.cs<"c",25676>();
      var10000[180] = (String)Constants.cs<"c",25677>();
      var10000[181] = (String)Constants.cs<"c",25678>();
      var10000[182] = (String)Constants.cs<"c",25679>();
      var10000[183] = (String)Constants.cs<"c",25680>();
      var10000[184] = (String)Constants.cs<"c",25681>();
      var10000[185] = (String)Constants.cs<"c",25682>();
      var10000[186] = (String)Constants.cs<"c",25683>();
      var10000[187] = (String)Constants.cs<"c",25684>();
      var10000[188] = (String)Constants.cs<"c",25685>();
      var10000[189] = (String)Constants.cs<"c",25686>();
      var10000[190] = (String)Constants.cs<"c",25687>();
      var10000[191] = (String)Constants.cs<"c",25688>();
      var10000[192] = (String)Constants.cs<"c",25689>();
      var10000[193] = (String)Constants.cs<"c",25690>();
      var10000[194] = (String)Constants.cs<"c",25691>();
      var10000[195] = (String)Constants.cs<"c",25692>();
      var10000[196] = (String)Constants.cs<"c",25693>();
      var10000[197] = (String)Constants.cs<"c",25694>();
      var10000[198] = (String)Constants.cs<"c",25695>();
      var10000[199] = (String)Constants.cs<"c",25696>();
      var10000[200] = (String)Constants.cs<"c",25697>();
      var10000[201] = (String)Constants.cs<"c",25698>();
      var10000[202] = (String)Constants.cs<"c",25699>();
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

            if (var12.getName().equals((String)Constants.cs<"c",25700>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",25701>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",42827>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",25702>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",42828>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",25703>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",25704>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",25705>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",42829>(), 0L);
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
         if (var8 != 'N' && var8 != 'O' && var8 != 'j' && var8 != 'g') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 163) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'G') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'N') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'O') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'j') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",25706>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",25707>()))
            .append((String)Constants.cs<"c",25708>())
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
            (String)Constants.cs<"c",25709>() + (String)Constants.cs<"c",25710>() + var1 + (String)Constants.cs<"c",25711>() + var2.toString(), var5
         );
      }
   }
}
