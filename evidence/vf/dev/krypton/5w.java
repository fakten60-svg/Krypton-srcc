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
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_5321;

public class 5W extends 5u {
   private static final int 6R;
   private static final int 6Q;
   private static final int 5;
   private static final int 0;
   private static final double 8 = 63.0;
   private static final int 6r;
   private static final int 6e;
   private static final int 6W;
   private static final int 6G;
   private 4X 65;
   private 4T 6y;
   private 4X 6p;
   private 4j 6d;
   private 4X 6c;
   private 4j 9;
   private 4X 6V;
   private 4j 1;
   private 4X 6x;
   private final ConcurrentHashMap 6h;
   private final ConcurrentHashMap 6D;
   private final ConcurrentHashMap 6f;
   private final Set 3;
   private final Set 6w;
   private final Set 6;
   private final Set 6A;
   private final Object 6Z;
   private volatile Set 6P;
   private volatile Set 6I;
   private final 2l 6z;
   private final 2l 2;
   private final 2l 6F;
   private ExecutorService 6O;
   private class_5321 4;
   private volatile int 85;
   private volatile boolean 69;
   private int 60;
   private static final long b = dev.krypton.d.a(-1999637417342786706L, -3109219438212067818L, MethodHandles.lookup().lookupClass()).a(45925814301049L);
   private static final String c;
   private static final long[] d;
   private static final Integer[] e;
   private static final Map i;
   private static final Object[] j = new Object[267];
   private static final String[] k = new String[267];

   public _W/* $VF was: 5W*/(char var1, long var2) {
      long var4 = ((long)var1 << 48 | var2 << 16 >>> 16) ^ b;
      long var6 = (var4 ^ (long)Constants.cl<"c",27189>()) & (long)Constants.cl<"c",27190>();
      long var8 = (var4 ^ (long)Constants.cl<"c",27191>()) & (long)Constants.cl<"c",27192>();
      super(var6);
      this.6h = new ConcurrentHashMap();
      this.6D = new ConcurrentHashMap();
      this.6f = new ConcurrentHashMap();
      this.3 = c<"¥">((long)Constants.cl<"c",27193>(), var4);
      this.6w = c<"¥">((long)Constants.cl<"c",27194>(), var4);
      this.6 = c<"¥">((long)Constants.cl<"c",27195>(), var4);
      this.6A = c<"¥">((long)Constants.cl<"c",27196>(), var4);
      this.6Z = new Object();
      c<"ñ">(this, c<"¥">((long)Constants.cl<"c",27197>(), var4), (long)Constants.cl<"c",27198>(), var4);
      c<"ñ">(this, c<"¥">((long)Constants.cl<"c",27199>(), var4), (long)Constants.cl<"c",27200>(), var4);
      this.6z = new 2l(0, 0, 0, 0, var8);
      this.2 = new 2l(0, 0, 0, 0, var8);
      this.6F = new 2l(0, 0, 0, 0, var8);
   }

   @Override
   public native void _/* $VF was: 0*/(Object[] var1);

   @Override
   public native void _/* $VF was: 4*/();

   @Override
   public native void _/* $VF was: 3*/();

   @3T
   public void _/* $VF was: 8*/(1t var1) {
      long var2 = b ^ (long)Constants.cl<"c",27201>();
      long var4 = (var2 ^ (long)Constants.cl<"c",27202>()) & (long)Constants.cl<"c",27203>();
      c<"Z">(this, new Object[]{var4}, (long)Constants.cl<"c",27204>(), var2);
      c<"ñ">(this, null, (long)Constants.cl<"c",27205>(), var2);
   }

   @3T
   public void _/* $VF was: 5*/(1E var1) {
      long var2 = b ^ (long)Constants.cl<"c",27206>();
      long var4 = (var2 ^ (long)Constants.cl<"c",27207>()) & (long)Constants.cl<"c",27208>();
      c<"Z">(
         this,
         new Object[]{
            var4,
            new class_1923(
               c<"Z">(c<"ª">(var1, (long)Constants.cl<"c",27209>(), var2), (long)Constants.cl<"c",27210>(), var2),
               c<"Z">(c<"ª">(var1, (long)Constants.cl<"c",27211>(), var2), (long)Constants.cl<"c",27212>(), var2)
            )
         },
         (long)Constants.cl<"c",27213>(),
         var2
      );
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
      // 000: getstatic dev/krypton/5W.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27214 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27215 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27216 ]
      // 011: land
      // 012: lstore 4
      // 014: dup2
      // 015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27217 ]
      // 018: lxor
      // 019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27218 ]
      // 01c: land
      // 01d: lstore 6
      // 01f: pop2
      // 020: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 023: astore 8
      // 025: aload 0
      // 026: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27219 ]
      // 029: lload 2
      // 02a: invokedynamic ª (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27220 ]
      // 032: lload 2
      // 033: invokedynamic ª (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: ifnonnull 040
      // 03b: return
      // 03c: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 03f: athrow
      // 040: aload 1
      // 041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27221 ]
      // 044: lload 2
      // 045: invokedynamic ª (Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27222 ]
      // 04d: lload 2
      // 04e: invokedynamic È (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27223 ]
      // 056: lload 2
      // 057: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: aload 8
      // 05e: ifnonnull 085
      // 061: ifne 06c
      // 064: goto 06b
      // 067: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 06a: athrow
      // 06b: return
      // 06c: aload 0
      // 06d: lload 4
      // 06f: bipush 1
      // 070: anewarray 135
      // 073: dup_x2
      // 074: dup_x2
      // 075: pop
      // 076: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 079: bipush 0
      // 07a: swap
      // 07b: aastore
      // 07c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27224 ]
      // 07f: lload 2
      // 080: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: aload 8
      // 087: ifnonnull 0bd
      // 08a: ifne 095
      // 08d: goto 094
      // 090: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 093: athrow
      // 094: return
      // 095: aload 1
      // 096: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27225 ]
      // 099: lload 2
      // 09a: invokedynamic ª (Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27226 ]
      // 0a2: lload 2
      // 0a3: invokedynamic È (JJ)Lnet/minecraft/class_2758; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27227 ]
      // 0ab: lload 2
      // 0ac: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Comparable; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: checkcast java/lang/Integer
      // 0b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27228 ]
      // 0b7: lload 2
      // 0b8: invokedynamic Z (Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: istore 9
      // 0bf: aload 1
      // 0c0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27229 ]
      // 0c3: lload 2
      // 0c4: invokedynamic ª (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27230 ]
      // 0cc: lload 2
      // 0cd: invokedynamic Z (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: astore 10
      // 0d4: aload 0
      // 0d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27231 ]
      // 0d8: lload 2
      // 0d9: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: aload 10
      // 0e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27232 ]
      // 0e3: lload 2
      // 0e4: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: aload 8
      // 0eb: ifnonnull 0fb
      // 0ee: ifne 0f9
      // 0f1: goto 0f8
      // 0f4: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0f7: athrow
      // 0f8: return
      // 0f9: iload 9
      // 0fb: aload 8
      // 0fd: ifnonnull 10d
      // 100: ifne 10b
      // 103: goto 10a
      // 106: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 109: athrow
      // 10a: return
      // 10b: iload 9
      // 10d: aload 8
      // 10f: ifnonnull 167
      // 112: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3012 ]
      // 115: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27233 ]
      // 118: lload 2
      // 119: lxor
      // 11a: invokedynamic z (IJ)I bsm=dev/krypton/5W.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: if_icmplt 12e
      // 122: goto 129
      // 125: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 128: athrow
      // 129: return
      // 12a: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 12d: athrow
      // 12e: aload 0
      // 12f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27234 ]
      // 132: lload 2
      // 133: invokedynamic ª (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27235 ]
      // 13b: lload 2
      // 13c: invokedynamic ª (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: aload 10
      // 143: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27236 ]
      // 146: lload 2
      // 147: invokedynamic Z (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27237 ]
      // 14f: lload 2
      // 150: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27238 ]
      // 158: lload 2
      // 159: invokedynamic È (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27239 ]
      // 161: lload 2
      // 162: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167: ifne 16b
      // 16a: return
      // 16b: new net/minecraft/class_1923
      // 16e: dup
      // 16f: aload 10
      // 171: invokespecial net/minecraft/class_1923.<init> (Lnet/minecraft/class_2338;)V
      // 174: astore 11
      // 176: aload 8
      // 178: ifnonnull 1bf
      // 17b: aload 0
      // 17c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27240 ]
      // 17f: lload 2
      // 180: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: aload 11
      // 187: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27241 ]
      // 18a: lload 2
      // 18b: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 190: ifne 19f
      // 193: goto 19a
      // 196: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 199: athrow
      // 19a: return
      // 19b: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 19e: athrow
      // 19f: aload 0
      // 1a0: lload 6
      // 1a2: aload 11
      // 1a4: bipush 2
      // 1a5: anewarray 135
      // 1a8: dup_x1
      // 1a9: swap
      // 1aa: bipush 1
      // 1ab: swap
      // 1ac: aastore
      // 1ad: dup_x2
      // 1ae: dup_x2
      // 1af: pop
      // 1b0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1b3: bipush 0
      // 1b4: swap
      // 1b5: aastore
      // 1b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27242 ]
      // 1b9: lload 2
      // 1ba: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bf: return
   }

   @3T
   public void _/* $VF was: 0*/(4a param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/5W.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27243 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27244 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27245 ]
      // 011: land
      // 012: lstore 4
      // 014: dup2
      // 015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27246 ]
      // 018: lxor
      // 019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27247 ]
      // 01c: land
      // 01d: lstore 6
      // 01f: dup2
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27248 ]
      // 023: lxor
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27249 ]
      // 027: land
      // 028: lstore 8
      // 02a: dup2
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27250 ]
      // 02e: lxor
      // 02f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27251 ]
      // 032: land
      // 033: lstore 10
      // 035: pop2
      // 036: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 039: astore 12
      // 03b: aload 0
      // 03c: aload 12
      // 03e: ifnonnull 065
      // 041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27252 ]
      // 044: lload 2
      // 045: invokedynamic ª (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27253 ]
      // 04d: lload 2
      // 04e: invokedynamic ª (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: ifnull 086
      // 056: goto 05d
      // 059: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 05c: athrow
      // 05d: aload 0
      // 05e: goto 065
      // 061: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 064: athrow
      // 065: aload 12
      // 067: ifnonnull 08c
      // 06a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27254 ]
      // 06d: lload 2
      // 06e: invokedynamic ª (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27255 ]
      // 076: lload 2
      // 077: invokedynamic ª (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: ifnonnull 08b
      // 07f: goto 086
      // 082: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 085: athrow
      // 086: return
      // 087: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 08a: athrow
      // 08b: aload 0
      // 08c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27256 ]
      // 08f: lload 2
      // 090: invokedynamic ª (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27257 ]
      // 098: lload 2
      // 099: invokedynamic ª (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27258 ]
      // 0a1: lload 2
      // 0a2: invokedynamic Z (Ljava/lang/Object;JJ)Lnet/minecraft/class_5321; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: astore 13
      // 0a9: aload 12
      // 0ab: ifnonnull 0e4
      // 0ae: aload 13
      // 0b0: aload 0
      // 0b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27259 ]
      // 0b4: lload 2
      // 0b5: invokedynamic ª (Ljava/lang/Object;JJ)Lnet/minecraft/class_5321; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: if_acmpeq 0f0
      // 0bd: goto 0c4
      // 0c0: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c3: athrow
      // 0c4: aload 0
      // 0c5: lload 4
      // 0c7: bipush 1
      // 0c8: anewarray 135
      // 0cb: dup_x2
      // 0cc: dup_x2
      // 0cd: pop
      // 0ce: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d1: bipush 0
      // 0d2: swap
      // 0d3: aastore
      // 0d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27260 ]
      // 0d7: lload 2
      // 0d8: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: goto 0e4
      // 0e0: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0e3: athrow
      // 0e4: aload 0
      // 0e5: aload 13
      // 0e7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27261 ]
      // 0ea: lload 2
      // 0eb: invokedynamic ñ (Ljava/lang/Object;Lnet/minecraft/class_5321;JJ)V bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: aload 0
      // 0f1: aload 12
      // 0f3: ifnonnull 166
      // 0f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27262 ]
      // 0f9: lload 2
      // 0fa: invokedynamic ª (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: ifeq 140
      // 102: goto 109
      // 105: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 108: athrow
      // 109: aload 0
      // 10a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3013 ]
      // 10d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27263 ]
      // 110: lload 2
      // 111: lxor
      // 112: invokedynamic z (IJ)I bsm=dev/krypton/5W.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27264 ]
      // 11a: lload 2
      // 11b: invokedynamic ñ (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: aload 0
      // 121: lload 10
      // 123: bipush 1
      // 124: anewarray 135
      // 127: dup_x2
      // 128: dup_x2
      // 129: pop
      // 12a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 12d: bipush 0
      // 12e: swap
      // 12f: aastore
      // 130: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27265 ]
      // 133: lload 2
      // 134: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: goto 140
      // 13c: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 13f: athrow
      // 140: aload 0
      // 141: aload 12
      // 143: ifnonnull 1a9
      // 146: lload 8
      // 148: bipush 1
      // 149: anewarray 135
      // 14c: dup_x2
      // 14d: dup_x2
      // 14e: pop
      // 14f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 152: bipush 0
      // 153: swap
      // 154: aastore
      // 155: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27266 ]
      // 158: lload 2
      // 159: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e: aload 0
      // 15f: goto 166
      // 162: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 165: athrow
      // 166: dup
      // 167: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27267 ]
      // 16a: lload 2
      // 16b: invokedynamic ª (Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: bipush 1
      // 171: iadd
      // 172: dup_x1
      // 173: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27268 ]
      // 176: lload 2
      // 177: invokedynamic ñ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3014 ]
      // 17f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27269 ]
      // 182: lload 2
      // 183: lxor
      // 184: invokedynamic z (IJ)I bsm=dev/krypton/5W.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 189: if_icmpge 191
      // 18c: return
      // 18d: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 190: athrow
      // 191: aload 0
      // 192: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3015 ]
      // 195: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27270 ]
      // 198: lload 2
      // 199: lxor
      // 19a: invokedynamic z (IJ)I bsm=dev/krypton/5W.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27271 ]
      // 1a2: lload 2
      // 1a3: invokedynamic ñ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8: aload 0
      // 1a9: lload 6
      // 1ab: bipush 1
      // 1ac: anewarray 135
      // 1af: dup_x2
      // 1b0: dup_x2
      // 1b1: pop
      // 1b2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1b5: bipush 0
      // 1b6: swap
      // 1b7: aastore
      // 1b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27272 ]
      // 1bb: lload 2
      // 1bc: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c1: return
   }

   private void _w/* $VF was: 8w*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      synchronized (c<"ª">(this, (long)Constants.cl<"c",27273>(), var2)) {
         c<"ñ">(this, c<"ª">(this, (long)Constants.cl<"c",27274>(), var2) + 1, (long)Constants.cl<"c",27275>(), var2);
         c<"Z">(c<"ª">(this, (long)Constants.cl<"c",27276>(), var2), (long)Constants.cl<"c",27277>(), var2);
         c<"Z">(c<"ª">(this, (long)Constants.cl<"c",27278>(), var2), (long)Constants.cl<"c",27279>(), var2);
         c<"Z">(c<"ª">(this, (long)Constants.cl<"c",27280>(), var2), (long)Constants.cl<"c",27281>(), var2);
         c<"Z">(c<"ª">(this, (long)Constants.cl<"c",27282>(), var2), (long)Constants.cl<"c",27283>(), var2);
         c<"Z">(c<"ª">(this, (long)Constants.cl<"c",27284>(), var2), (long)Constants.cl<"c",27285>(), var2);
         c<"Z">(c<"ª">(this, (long)Constants.cl<"c",27286>(), var2), (long)Constants.cl<"c",27287>(), var2);
         c<"Z">(c<"ª">(this, (long)Constants.cl<"c",27288>(), var2), (long)Constants.cl<"c",27289>(), var2);
      }

      c<"ñ">(this, c<"¥">((long)Constants.cl<"c",27290>(), var2), (long)Constants.cl<"c",27291>(), var2);
      c<"ñ">(this, c<"¥">((long)Constants.cl<"c",27292>(), var2), (long)Constants.cl<"c",27293>(), var2);
      c<"ñ">(this, a<"z">((int)Constants.ci<"c",3016>(), (long)Constants.cl<"c",27294>() ^ var2), (long)Constants.cl<"c",27295>(), var2);
   }

   private void _E/* $VF was: 8E*/(Object[] param1) {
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
      // 00c: getstatic dev/krypton/5W.b J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27296 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27297 ]
      // 01b: land
      // 01c: lstore 4
      // 01e: dup2
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27298 ]
      // 022: lxor
      // 023: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27299 ]
      // 026: land
      // 027: lstore 6
      // 029: dup2
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27300 ]
      // 02d: lxor
      // 02e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27301 ]
      // 031: land
      // 032: lstore 8
      // 034: dup2
      // 035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27302 ]
      // 038: lxor
      // 039: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27303 ]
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
      // 04e: anewarray 135
      // 051: dup_x2
      // 052: dup_x2
      // 053: pop
      // 054: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 057: bipush 0
      // 058: swap
      // 059: aastore
      // 05a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27304 ]
      // 05d: lload 2
      // 05e: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: ifeq 0cf
      // 066: goto 06d
      // 069: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 06c: athrow
      // 06d: aload 0
      // 06e: goto 075
      // 071: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 074: athrow
      // 075: aload 12
      // 077: lload 2
      // 078: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27305 ]
      // 07b: lcmp
      // 07c: ifgt 0a8
      // 07f: ifnonnull 0a6
      // 082: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27306 ]
      // 085: lload 2
      // 086: invokedynamic ª (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27307 ]
      // 08e: lload 2
      // 08f: invokedynamic ª (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: ifnull 0cf
      // 097: goto 09e
      // 09a: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 09d: athrow
      // 09e: aload 0
      // 09f: goto 0a6
      // 0a2: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a5: athrow
      // 0a6: aload 12
      // 0a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27308 ]
      // 0ab: lload 2
      // 0ac: lcmp
      // 0ad: iflt 0e4
      // 0b0: ifnonnull 0d5
      // 0b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27309 ]
      // 0b6: lload 2
      // 0b7: invokedynamic ª (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27310 ]
      // 0bf: lload 2
      // 0c0: invokedynamic ª (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: ifnonnull 0d4
      // 0c8: goto 0cf
      // 0cb: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ce: athrow
      // 0cf: return
      // 0d0: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d3: athrow
      // 0d4: aload 0
      // 0d5: lload 6
      // 0d7: bipush 1
      // 0d8: anewarray 135
      // 0db: dup_x2
      // 0dc: dup_x2
      // 0dd: pop
      // 0de: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e1: bipush 0
      // 0e2: swap
      // 0e3: aastore
      // 0e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27311 ]
      // 0e7: lload 2
      // 0e8: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: lload 8
      // 0ef: bipush 1
      // 0f0: anewarray 135
      // 0f3: dup_x2
      // 0f4: dup_x2
      // 0f5: pop
      // 0f6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f9: bipush 0
      // 0fa: swap
      // 0fb: aastore
      // 0fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27312 ]
      // 0ff: lload 2
      // 100: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27313 ]
      // 108: lload 2
      // 109: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: astore 13
      // 110: aload 13
      // 112: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27314 ]
      // 115: lload 2
      // 116: invokedynamic Z (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: ifeq 15e
      // 11e: aload 13
      // 120: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27315 ]
      // 123: lload 2
      // 124: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: checkcast net/minecraft/class_2818
      // 12c: astore 14
      // 12e: aload 12
      // 130: aload 0
      // 131: aload 14
      // 133: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27316 ]
      // 136: lload 2
      // 137: invokedynamic Z (Ljava/lang/Object;JJ)Lnet/minecraft/class_1923; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: lload 10
      // 13e: dup2_x1
      // 13f: pop2
      // 140: bipush 2
      // 141: anewarray 135
      // 144: dup_x1
      // 145: swap
      // 146: bipush 1
      // 147: swap
      // 148: aastore
      // 149: dup_x2
      // 14a: dup_x2
      // 14b: pop
      // 14c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 14f: bipush 0
      // 150: swap
      // 151: aastore
      // 152: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27317 ]
      // 155: lload 2
      // 156: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: ifnull 110
      // 15e: return
   }

   private void _V/* $VF was: 8V*/(Object[] param1) {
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
      // 00c: getstatic dev/krypton/5W.b J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27318 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27319 ]
      // 01b: land
      // 01c: lstore 4
      // 01e: dup2
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27320 ]
      // 022: lxor
      // 023: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27321 ]
      // 026: land
      // 027: lstore 6
      // 029: dup2
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27322 ]
      // 02d: lxor
      // 02e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27323 ]
      // 031: land
      // 032: dup2
      // 033: bipush 48
      // 035: lushr
      // 036: l2i
      // 037: istore 8
      // 039: dup2
      // 03a: bipush 16
      // 03c: lshl
      // 03d: bipush 48
      // 03f: lushr
      // 040: l2i
      // 041: istore 9
      // 043: dup2
      // 044: bipush 32
      // 046: lshl
      // 047: bipush 32
      // 049: lushr
      // 04a: l2i
      // 04b: istore 10
      // 04d: pop2
      // 04e: dup2
      // 04f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27324 ]
      // 052: lxor
      // 053: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27325 ]
      // 056: land
      // 057: lstore 11
      // 059: pop2
      // 05a: aload 0
      // 05b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27326 ]
      // 05e: lload 2
      // 05f: invokedynamic ª (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27327 ]
      // 067: lload 2
      // 068: invokedynamic ª (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27328 ]
      // 070: lload 2
      // 071: invokedynamic Z (Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: bipush 2
      // 077: aload 0
      // 078: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27329 ]
      // 07b: lload 2
      // 07c: invokedynamic ª (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: lload 11
      // 083: bipush 1
      // 084: anewarray 135
      // 087: dup_x2
      // 088: dup_x2
      // 089: pop
      // 08a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 08d: bipush 0
      // 08e: swap
      // 08f: aastore
      // 090: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27330 ]
      // 093: lload 2
      // 094: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: imul
      // 09a: iadd
      // 09b: bipush 2
      // 09c: iadd
      // 09d: istore 14
      // 09f: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 0a2: aload 0
      // 0a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27331 ]
      // 0a6: lload 2
      // 0a7: invokedynamic ª (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27332 ]
      // 0af: lload 2
      // 0b0: invokedynamic ª (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27333 ]
      // 0b8: lload 2
      // 0b9: invokedynamic Z (Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: bipush 4
      // 0bf: ishr
      // 0c0: istore 15
      // 0c2: aload 0
      // 0c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27334 ]
      // 0c6: lload 2
      // 0c7: invokedynamic ª (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27335 ]
      // 0cf: lload 2
      // 0d0: invokedynamic ª (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27336 ]
      // 0d8: lload 2
      // 0d9: invokedynamic Z (Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: bipush 4
      // 0df: ishr
      // 0e0: istore 16
      // 0e2: astore 13
      // 0e4: aload 0
      // 0e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27337 ]
      // 0e8: lload 2
      // 0e9: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/util/concurrent/ConcurrentHashMap; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27338 ]
      // 0f1: lload 2
      // 0f2: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/util/concurrent/ConcurrentHashMap$KeySetView; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27339 ]
      // 0fa: lload 2
      // 0fb: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: astore 17
      // 102: aload 17
      // 104: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27340 ]
      // 107: lload 2
      // 108: invokedynamic Z (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: ifeq 1ac
      // 110: aload 17
      // 112: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27341 ]
      // 115: lload 2
      // 116: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: checkcast net/minecraft/class_1923
      // 11e: astore 18
      // 120: aload 13
      // 122: ifnonnull 1fc
      // 125: aload 18
      // 127: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27342 ]
      // 12a: lload 2
      // 12b: invokedynamic ª (Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27343 ]
      // 133: lload 2
      // 134: lcmp
      // 135: ifle 17a
      // 138: iload 15
      // 13a: isub
      // 13b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27344 ]
      // 13e: lload 2
      // 13f: invokedynamic ¥ (IJJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: aload 13
      // 146: ifnonnull 17a
      // 149: goto 150
      // 14c: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 14f: athrow
      // 150: iload 14
      // 152: if_icmpgt 17f
      // 155: goto 15c
      // 158: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 15b: athrow
      // 15c: aload 18
      // 15e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27345 ]
      // 161: lload 2
      // 162: invokedynamic ª (Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167: iload 16
      // 169: isub
      // 16a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27346 ]
      // 16d: lload 2
      // 16e: invokedynamic ¥ (IJJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 173: goto 17a
      // 176: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 179: athrow
      // 17a: iload 14
      // 17c: if_icmple 1a7
      // 17f: aload 0
      // 180: lload 6
      // 182: aload 18
      // 184: bipush 2
      // 185: anewarray 135
      // 188: dup_x1
      // 189: swap
      // 18a: bipush 1
      // 18b: swap
      // 18c: aastore
      // 18d: dup_x2
      // 18e: dup_x2
      // 18f: pop
      // 190: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 193: bipush 0
      // 194: swap
      // 195: aastore
      // 196: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27347 ]
      // 199: lload 2
      // 19a: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/01; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: pop
      // 1a0: goto 1a7
      // 1a3: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1a6: athrow
      // 1a7: aload 13
      // 1a9: ifnull 102
      // 1ac: aload 0
      // 1ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27348 ]
      // 1b0: lload 2
      // 1b1: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b6: iload 8
      // 1b8: i2c
      // 1b9: iload 15
      // 1bb: iload 14
      // 1bd: iload 16
      // 1bf: iload 9
      // 1c1: i2c
      // 1c2: iload 10
      // 1c4: invokedynamic test (CIIICI)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, dev/krypton/5W.7 (CIIICILnet/minecraft/class_1923;)Z, (Lnet/minecraft/class_1923;)Z ]
      // 1c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27349 ]
      // 1cc: lload 2
      // 1cd: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d2: pop
      // 1d3: lload 2
      // 1d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27350 ]
      // 1d7: lcmp
      // 1d8: ifgt 1fc
      // 1db: aload 0
      // 1dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27351 ]
      // 1df: lload 2
      // 1e0: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e5: lload 4
      // 1e7: iload 15
      // 1e9: iload 14
      // 1eb: iload 16
      // 1ed: invokedynamic test (JIII)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, dev/krypton/5W.3 (JIIILnet/minecraft/class_2338;)Z, (Lnet/minecraft/class_2338;)Z ]
      // 1f2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27352 ]
      // 1f5: lload 2
      // 1f6: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fb: pop
      // 1fc: return
   }

   private void _H/* $VF was: 7H*/(Object[] var1) {
      class_1923 var4 = (class_1923)var1[1];
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      long var10001 = (var2 ^ (long)Constants.cl<"c",27353>()) & (long)Constants.cl<"c",27354>();
      int var5 = (int)(var10001 >>> 32);
      int var6 = (int)(var10001 << 32 >>> 48);
      int var7 = (int)(var10001 << 48 >>> 48);
      String[] var8 = 7e.3();
      ExecutorService var9 = c<"ª">(this, (long)Constants.cl<"c",27355>(), var2);

      ExecutorService var10000;
      label48: {
         try {
            var10000 = var9;
            if (var8 != null) {
               break label48;
            }

            if (var9 == null) {
               return;
            }
         } catch (2Q var13) {
            throw a(var13);
         }

         var10000 = var9;
      }

      label54: {
         label41: {
            try {
               var15 = c<"Z">(var10000, (long)Constants.cl<"c",27356>(), var2);
               if (var8 != null) {
                  break label41;
               }

               if (var15) {
                  return;
               }
            } catch (2Q var12) {
               throw a(var12);
            }

            try {
               var16 = this;
               if (var8 != null) {
                  break label54;
               }

               var15 = c<"Z">(c<"ª">(this, (long)Constants.cl<"c",27357>(), var2), var4, (long)Constants.cl<"c",27358>(), var2);
            } catch (2Q var11) {
               throw a(var11);
            }
         }

         if (!var15) {
            return;
         }

         var16 = this;
      }

      int var10 = c<"ª">(var16, (long)Constants.cl<"c",27359>(), var2);
      c<"Z">(var9, this::4, (long)Constants.cl<"c",27360>(), var2);
   }

   private void __/* $VF was: 1_*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 3
      // 003: aaload
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 5
      // 00c: dup
      // 00d: bipush 1
      // 00e: aaload
      // 00f: checkcast net/minecraft/class_1923
      // 012: astore 2
      // 013: dup
      // 014: bipush 0
      // 015: aaload
      // 016: checkcast java/lang/Long
      // 019: invokevirtual java/lang/Long.longValue ()J
      // 01c: lstore 3
      // 01d: dup
      // 01e: bipush 2
      // 01f: aaload
      // 020: checkcast net/minecraft/class_2818
      // 023: astore 6
      // 025: pop
      // 026: getstatic dev/krypton/5W.b J
      // 029: lload 3
      // 02a: lxor
      // 02b: lstore 3
      // 02c: lload 3
      // 02d: dup2
      // 02e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27361 ]
      // 031: lxor
      // 032: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27362 ]
      // 035: land
      // 036: lstore 7
      // 038: dup2
      // 039: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27363 ]
      // 03c: lxor
      // 03d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27364 ]
      // 040: land
      // 041: lstore 9
      // 043: dup2
      // 044: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27365 ]
      // 047: lxor
      // 048: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27366 ]
      // 04b: land
      // 04c: lstore 11
      // 04e: dup2
      // 04f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27367 ]
      // 052: lxor
      // 053: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27368 ]
      // 056: land
      // 057: lstore 13
      // 059: pop2
      // 05a: aload 0
      // 05b: lload 11
      // 05d: aload 2
      // 05e: bipush 2
      // 05f: anewarray 135
      // 062: dup_x1
      // 063: swap
      // 064: bipush 1
      // 065: swap
      // 066: aastore
      // 067: dup_x2
      // 068: dup_x2
      // 069: pop
      // 06a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 06d: bipush 0
      // 06e: swap
      // 06f: aastore
      // 070: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27369 ]
      // 073: lload 3
      // 074: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/01; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: astore 16
      // 07b: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 07e: aload 0
      // 07f: aload 2
      // 080: aload 6
      // 082: lload 9
      // 084: bipush 3
      // 085: anewarray 135
      // 088: dup_x2
      // 089: dup_x2
      // 08a: pop
      // 08b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 08e: bipush 2
      // 08f: swap
      // 090: aastore
      // 091: dup_x1
      // 092: swap
      // 093: bipush 1
      // 094: swap
      // 095: aastore
      // 096: dup_x1
      // 097: swap
      // 098: bipush 0
      // 099: swap
      // 09a: aastore
      // 09b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27370 ]
      // 09e: lload 3
      // 09f: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/0Y; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: astore 17
      // 0a6: astore 15
      // 0a8: aload 17
      // 0aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27371 ]
      // 0ad: lload 3
      // 0ae: invokedynamic Z (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: aload 15
      // 0b5: ifnonnull 0fd
      // 0b8: ifne 0fc
      // 0bb: goto 0c2
      // 0be: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c1: athrow
      // 0c2: aload 16
      // 0c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27372 ]
      // 0c7: lload 3
      // 0c8: lcmp
      // 0c9: iflt 0e4
      // 0cc: aload 15
      // 0ce: ifnonnull 0e4
      // 0d1: goto 0d8
      // 0d4: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d7: athrow
      // 0d8: ifnull 100
      // 0db: goto 0e2
      // 0de: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0e1: athrow
      // 0e2: aload 16
      // 0e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27373 ]
      // 0e7: lload 3
      // 0e8: invokedynamic Z (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: aload 15
      // 0ef: ifnonnull 0fd
      // 0f2: ifeq 100
      // 0f5: goto 0fc
      // 0f8: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0fb: athrow
      // 0fc: bipush 1
      // 0fd: goto 101
      // 100: bipush 0
      // 101: istore 18
      // 103: aload 17
      // 105: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27374 ]
      // 108: lload 3
      // 109: invokedynamic Z (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: aload 15
      // 110: ifnonnull 158
      // 113: ifne 157
      // 116: goto 11d
      // 119: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 11c: athrow
      // 11d: aload 16
      // 11f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27375 ]
      // 122: lload 3
      // 123: lcmp
      // 124: ifle 13f
      // 127: aload 15
      // 129: ifnonnull 13f
      // 12c: goto 133
      // 12f: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 132: athrow
      // 133: ifnull 15b
      // 136: goto 13d
      // 139: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 13c: athrow
      // 13d: aload 16
      // 13f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27376 ]
      // 142: lload 3
      // 143: invokedynamic Z (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: aload 15
      // 14a: ifnonnull 158
      // 14d: ifeq 15b
      // 150: goto 157
      // 153: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 156: athrow
      // 157: bipush 1
      // 158: goto 15c
      // 15b: bipush 0
      // 15c: istore 19
      // 15e: aload 17
      // 160: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27377 ]
      // 163: lload 3
      // 164: invokedynamic Z (Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169: aload 16
      // 16b: aload 15
      // 16d: ifnonnull 17c
      // 170: ifnull 188
      // 173: goto 17a
      // 176: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 179: athrow
      // 17a: aload 16
      // 17c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27378 ]
      // 17f: lload 3
      // 180: invokedynamic Z (Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: goto 189
      // 188: bipush 0
      // 189: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27379 ]
      // 18c: lload 3
      // 18d: invokedynamic ¥ (IIJJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 192: istore 20
      // 194: aload 0
      // 195: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27380 ]
      // 198: lload 3
      // 199: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19e: dup
      // 19f: astore 21
      // 1a1: monitorenter
      // 1a2: iload 5
      // 1a4: aload 15
      // 1a6: ifnonnull 1dc
      // 1a9: aload 0
      // 1aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27381 ]
      // 1ad: lload 3
      // 1ae: invokedynamic ª (Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b3: if_icmpeq 1ba
      // 1b6: aload 21
      // 1b8: monitorexit
      // 1b9: return
      // 1ba: aload 0
      // 1bb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27382 ]
      // 1be: lload 3
      // 1bf: invokedynamic ª (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c4: lload 13
      // 1c6: bipush 1
      // 1c7: anewarray 135
      // 1ca: dup_x2
      // 1cb: dup_x2
      // 1cc: pop
      // 1cd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1d0: bipush 0
      // 1d1: swap
      // 1d2: aastore
      // 1d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27383 ]
      // 1d6: lload 3
      // 1d7: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dc: istore 22
      // 1de: aload 15
      // 1e0: lload 3
      // 1e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27384 ]
      // 1e4: lcmp
      // 1e5: ifgt 22b
      // 1e8: aload 0
      // 1e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27385 ]
      // 1ec: lload 3
      // 1ed: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f2: aload 2
      // 1f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27386 ]
      // 1f6: lload 3
      // 1f7: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fc: pop
      // 1fd: ifnonnull 275
      // 200: aload 0
      // 201: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27387 ]
      // 204: lload 3
      // 205: lcmp
      // 206: ifle 274
      // 209: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27388 ]
      // 20c: lload 3
      // 20d: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/util/concurrent/ConcurrentHashMap; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 212: aload 2
      // 213: new dev/krypton/01
      // 216: dup
      // 217: iload 18
      // 219: iload 22
      // 21b: iload 19
      // 21d: iload 20
      // 21f: invokespecial dev/krypton/01.<init> (ZIZI)V
      // 222: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27389 ]
      // 225: lload 3
      // 226: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22b: pop
      // 22c: iload 18
      // 22e: ifeq 272
      // 231: goto 238
      // 234: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 237: athrow
      // 238: aload 0
      // 239: aload 2
      // 23a: iload 22
      // 23c: iload 20
      // 23e: lload 7
      // 240: bipush 4
      // 241: anewarray 135
      // 244: dup_x2
      // 245: dup_x2
      // 246: pop
      // 247: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 24a: bipush 3
      // 24b: swap
      // 24c: aastore
      // 24d: dup_x1
      // 24e: swap
      // 24f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 252: bipush 2
      // 253: swap
      // 254: aastore
      // 255: dup_x1
      // 256: swap
      // 257: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 25a: bipush 1
      // 25b: swap
      // 25c: aastore
      // 25d: dup_x1
      // 25e: swap
      // 25f: bipush 0
      // 260: swap
      // 261: aastore
      // 262: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27390 ]
      // 265: lload 3
      // 266: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26b: goto 272
      // 26e: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 271: athrow
      // 272: aload 21
      // 274: monitorexit
      // 275: goto 280
      // 278: astore 23
      // 27a: aload 21
      // 27c: monitorexit
      // 27d: aload 23
      // 27f: athrow
      // 280: return
   }

   private void _N/* $VF was: 2N*/(Object[] param1) {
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
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 2
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast net/minecraft/class_1923
      // 011: astore 6
      // 013: dup
      // 014: bipush 3
      // 015: aaload
      // 016: checkcast java/lang/Long
      // 019: invokevirtual java/lang/Long.longValue ()J
      // 01c: lstore 3
      // 01d: pop
      // 01e: getstatic dev/krypton/5W.b J
      // 021: lload 3
      // 022: lxor
      // 023: lstore 3
      // 024: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 027: astore 7
      // 029: iload 2
      // 02a: ineg
      // 02b: istore 8
      // 02d: iload 8
      // 02f: iload 2
      // 030: if_icmpgt 0bc
      // 033: iload 2
      // 034: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27391 ]
      // 037: lload 3
      // 038: lcmp
      // 039: iflt 042
      // 03c: aload 7
      // 03e: ifnonnull 0df
      // 041: ineg
      // 042: istore 9
      // 044: iload 9
      // 046: iload 2
      // 047: if_icmpgt 0b4
      // 04a: aload 0
      // 04b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27392 ]
      // 04e: lload 3
      // 04f: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/util/concurrent/ConcurrentHashMap; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: new net/minecraft/class_1923
      // 057: dup
      // 058: aload 6
      // 05a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27393 ]
      // 05d: lload 3
      // 05e: invokedynamic ª (Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: iload 8
      // 065: iadd
      // 066: aload 6
      // 068: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27394 ]
      // 06b: lload 3
      // 06c: invokedynamic ª (Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: iload 9
      // 073: iadd
      // 074: invokespecial net/minecraft/class_1923.<init> (II)V
      // 077: bipush 1
      // 078: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27395 ]
      // 07b: lload 3
      // 07c: invokedynamic ¥ (IJJ)Ljava/lang/Integer; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: invokedynamic apply ()Ljava/util/function/BiFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, java/lang/Integer.sum (II)I, (Ljava/lang/Integer;Ljava/lang/Integer;)Ljava/lang/Integer; ]
      // 086: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27396 ]
      // 089: lload 3
      // 08a: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: pop
      // 090: aload 7
      // 092: lload 3
      // 093: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27397 ]
      // 096: lcmp
      // 097: ifgt 0b9
      // 09a: ifnonnull 0b7
      // 09d: iinc 9 1
      // 0a0: aload 7
      // 0a2: ifnull 044
      // 0a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27398 ]
      // 0a8: lload 3
      // 0a9: lcmp
      // 0aa: ifle 090
      // 0ad: goto 0b4
      // 0b0: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b3: athrow
      // 0b4: iinc 8 1
      // 0b7: aload 7
      // 0b9: ifnull 02d
      // 0bc: iload 2
      // 0bd: bipush 1
      // 0be: anewarray 135
      // 0c1: dup_x1
      // 0c2: swap
      // 0c3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0c6: bipush 0
      // 0c7: swap
      // 0c8: aastore
      // 0c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27399 ]
      // 0cc: lload 3
      // 0cd: invokedynamic ¥ (Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: lload 3
      // 0d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27400 ]
      // 0d6: lcmp
      // 0d7: ifge 034
      // 0da: istore 8
      // 0dc: iload 8
      // 0de: ineg
      // 0df: istore 9
      // 0e1: iload 9
      // 0e3: iload 8
      // 0e5: if_icmpgt 16e
      // 0e8: iload 8
      // 0ea: ineg
      // 0eb: istore 10
      // 0ed: iload 10
      // 0ef: iload 8
      // 0f1: if_icmpgt 166
      // 0f4: aload 0
      // 0f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27401 ]
      // 0f8: lload 3
      // 0f9: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/util/concurrent/ConcurrentHashMap; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: new net/minecraft/class_1923
      // 101: dup
      // 102: aload 6
      // 104: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27402 ]
      // 107: lload 3
      // 108: invokedynamic ª (Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: iload 9
      // 10f: iadd
      // 110: aload 6
      // 112: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27403 ]
      // 115: lload 3
      // 116: invokedynamic ª (Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: iload 10
      // 11d: iadd
      // 11e: invokespecial net/minecraft/class_1923.<init> (II)V
      // 121: aload 1
      // 122: bipush 2
      // 123: aaload
      // 124: checkcast java/lang/Integer
      // 127: invokevirtual java/lang/Integer.intValue ()I
      // 12a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27404 ]
      // 12d: lload 3
      // 12e: invokedynamic ¥ (IJJ)Ljava/lang/Integer; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: invokedynamic apply ()Ljava/util/function/BiFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, java/lang/Integer.sum (II)I, (Ljava/lang/Integer;Ljava/lang/Integer;)Ljava/lang/Integer; ]
      // 138: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27405 ]
      // 13b: lload 3
      // 13c: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: pop
      // 142: aload 7
      // 144: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27406 ]
      // 147: lload 3
      // 148: lcmp
      // 149: iflt 16b
      // 14c: ifnonnull 169
      // 14f: iinc 10 1
      // 152: aload 7
      // 154: ifnull 0ed
      // 157: lload 3
      // 158: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27407 ]
      // 15b: lcmp
      // 15c: ifge 142
      // 15f: goto 166
      // 162: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 165: athrow
      // 166: iinc 9 1
      // 169: aload 7
      // 16b: ifnull 0e1
      // 16e: return
   }

   private static int _/* $VF was: 6*/(Object[] var0) {
      int var1 = (Integer)var0[0];
      return 2 * var1 + 2;
   }

   private 01 _/* $VF was: 5*/(Object[] param1) {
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
      // 013: getstatic dev/krypton/5W.b J
      // 016: lload 3
      // 017: lxor
      // 018: lstore 3
      // 019: lload 3
      // 01a: dup2
      // 01b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27408 ]
      // 01e: lxor
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27409 ]
      // 022: land
      // 023: lstore 5
      // 025: dup2
      // 026: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27410 ]
      // 029: lxor
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27411 ]
      // 02d: land
      // 02e: lstore 7
      // 030: pop2
      // 031: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 034: astore 9
      // 036: aload 0
      // 037: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27412 ]
      // 03a: lload 3
      // 03b: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: dup
      // 041: astore 10
      // 043: monitorenter
      // 044: aload 0
      // 045: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27413 ]
      // 048: lload 3
      // 049: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/util/concurrent/ConcurrentHashMap; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: aload 2
      // 04f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27414 ]
      // 052: lload 3
      // 053: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: checkcast dev/krypton/01
      // 05b: astore 11
      // 05d: aload 0
      // 05e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27415 ]
      // 061: lload 3
      // 062: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: aload 2
      // 068: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27416 ]
      // 06b: lload 3
      // 06c: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: aload 9
      // 073: ifnonnull 0a7
      // 076: pop
      // 077: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27417 ]
      // 07a: lload 3
      // 07b: lcmp
      // 07c: ifle 090
      // 07f: aload 11
      // 081: ifnonnull 090
      // 084: goto 08b
      // 087: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 08a: athrow
      // 08b: aconst_null
      // 08c: aload 10
      // 08e: monitorexit
      // 08f: areturn
      // 090: aload 11
      // 092: aload 9
      // 094: ifnonnull 1f9
      // 097: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27418 ]
      // 09a: lload 3
      // 09b: invokedynamic Z (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: goto 0a7
      // 0a3: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a6: athrow
      // 0a7: ifeq 1f4
      // 0aa: aload 11
      // 0ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27419 ]
      // 0af: lload 3
      // 0b0: invokedynamic Z (Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: istore 12
      // 0b7: iload 12
      // 0b9: ineg
      // 0ba: istore 13
      // 0bc: iload 13
      // 0be: iload 12
      // 0c0: if_icmpgt 144
      // 0c3: iload 12
      // 0c5: lload 3
      // 0c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27420 ]
      // 0c9: lcmp
      // 0ca: ifge 0d3
      // 0cd: aload 9
      // 0cf: ifnonnull 170
      // 0d2: ineg
      // 0d3: istore 14
      // 0d5: iload 14
      // 0d7: iload 12
      // 0d9: if_icmpgt 13c
      // 0dc: aload 0
      // 0dd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27421 ]
      // 0e0: lload 3
      // 0e1: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/util/concurrent/ConcurrentHashMap; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: new net/minecraft/class_1923
      // 0e9: dup
      // 0ea: aload 2
      // 0eb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27422 ]
      // 0ee: lload 3
      // 0ef: invokedynamic ª (Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: iload 13
      // 0f6: iadd
      // 0f7: aload 2
      // 0f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27423 ]
      // 0fb: lload 3
      // 0fc: invokedynamic ª (Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: iload 14
      // 103: iadd
      // 104: invokespecial net/minecraft/class_1923.<init> (II)V
      // 107: lload 5
      // 109: invokedynamic apply (J)Ljava/util/function/BiFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, dev/krypton/5W.6 (JLnet/minecraft/class_1923;Ljava/lang/Integer;)Ljava/lang/Integer;, (Lnet/minecraft/class_1923;Ljava/lang/Integer;)Ljava/lang/Integer; ]
      // 10e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27424 ]
      // 111: lload 3
      // 112: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: pop
      // 118: aload 9
      // 11a: lload 3
      // 11b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27425 ]
      // 11e: lcmp
      // 11f: ifge 141
      // 122: ifnonnull 13f
      // 125: iinc 14 1
      // 128: aload 9
      // 12a: ifnull 0d5
      // 12d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27426 ]
      // 130: lload 3
      // 131: lcmp
      // 132: iflt 118
      // 135: goto 13c
      // 138: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 13b: athrow
      // 13c: iinc 13 1
      // 13f: aload 9
      // 141: ifnull 0bc
      // 144: iload 12
      // 146: bipush 1
      // 147: anewarray 135
      // 14a: dup_x1
      // 14b: swap
      // 14c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 14f: bipush 0
      // 150: swap
      // 151: aastore
      // 152: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27427 ]
      // 155: lload 3
      // 156: invokedynamic ¥ (Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27428 ]
      // 15e: lload 3
      // 15f: lcmp
      // 160: iflt 0c5
      // 163: istore 13
      // 165: aload 11
      // 167: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27429 ]
      // 16a: lload 3
      // 16b: invokedynamic Z (Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: istore 14
      // 172: iload 13
      // 174: ineg
      // 175: istore 15
      // 177: iload 15
      // 179: iload 13
      // 17b: if_icmpgt 1f4
      // 17e: iload 13
      // 180: ineg
      // 181: istore 16
      // 183: iload 16
      // 185: iload 13
      // 187: if_icmpgt 1ec
      // 18a: aload 0
      // 18b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27430 ]
      // 18e: lload 3
      // 18f: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/util/concurrent/ConcurrentHashMap; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: new net/minecraft/class_1923
      // 197: dup
      // 198: aload 2
      // 199: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27431 ]
      // 19c: lload 3
      // 19d: invokedynamic ª (Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a2: iload 15
      // 1a4: iadd
      // 1a5: aload 2
      // 1a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27432 ]
      // 1a9: lload 3
      // 1aa: invokedynamic ª (Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af: iload 16
      // 1b1: iadd
      // 1b2: invokespecial net/minecraft/class_1923.<init> (II)V
      // 1b5: iload 14
      // 1b7: lload 7
      // 1b9: invokedynamic apply (IJ)Ljava/util/function/BiFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, dev/krypton/5W.5 (IJLnet/minecraft/class_1923;Ljava/lang/Integer;)Ljava/lang/Integer;, (Lnet/minecraft/class_1923;Ljava/lang/Integer;)Ljava/lang/Integer; ]
      // 1be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27433 ]
      // 1c1: lload 3
      // 1c2: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c7: pop
      // 1c8: aload 9
      // 1ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27434 ]
      // 1cd: lload 3
      // 1ce: lcmp
      // 1cf: ifle 1f1
      // 1d2: ifnonnull 1ef
      // 1d5: iinc 16 1
      // 1d8: aload 9
      // 1da: ifnull 183
      // 1dd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27435 ]
      // 1e0: lload 3
      // 1e1: lcmp
      // 1e2: iflt 1c8
      // 1e5: goto 1ec
      // 1e8: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1eb: athrow
      // 1ec: iinc 15 1
      // 1ef: aload 9
      // 1f1: ifnull 177
      // 1f4: aload 11
      // 1f6: aload 10
      // 1f8: monitorexit
      // 1f9: areturn
      // 1fa: astore 17
      // 1fc: aload 10
      // 1fe: monitorexit
      // 1ff: aload 17
      // 201: athrow
   }

   private void _K/* $VF was: 8K*/(Object[] param1) {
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
      // 00c: getstatic dev/krypton/5W.b J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27436 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27437 ]
      // 01b: land
      // 01c: lstore 4
      // 01e: dup2
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27438 ]
      // 022: lxor
      // 023: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27439 ]
      // 026: land
      // 027: lstore 6
      // 029: dup2
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27440 ]
      // 02d: lxor
      // 02e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27441 ]
      // 031: land
      // 032: lstore 8
      // 034: dup2
      // 035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27442 ]
      // 038: lxor
      // 039: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27443 ]
      // 03c: land
      // 03d: lstore 10
      // 03f: pop2
      // 040: new java/util/HashSet
      // 043: dup
      // 044: invokespecial java/util/HashSet.<init> ()V
      // 047: astore 13
      // 049: new java/util/HashSet
      // 04c: dup
      // 04d: invokespecial java/util/HashSet.<init> ()V
      // 050: astore 14
      // 052: aload 0
      // 053: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27444 ]
      // 056: lload 2
      // 057: invokedynamic ª (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: lload 6
      // 05e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27445 ]
      // 061: lload 2
      // 062: invokedynamic Z (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: istore 15
      // 069: aload 0
      // 06a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27446 ]
      // 06d: lload 2
      // 06e: invokedynamic ª (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: lload 10
      // 075: bipush 1
      // 076: anewarray 135
      // 079: dup_x2
      // 07a: dup_x2
      // 07b: pop
      // 07c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 07f: bipush 0
      // 080: swap
      // 081: aastore
      // 082: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27447 ]
      // 085: lload 2
      // 086: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: istore 16
      // 08d: aload 0
      // 08e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27448 ]
      // 091: lload 2
      // 092: invokedynamic ª (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: lload 6
      // 099: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27449 ]
      // 09c: lload 2
      // 09d: invokedynamic Z (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: istore 17
      // 0a4: aload 0
      // 0a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27450 ]
      // 0a8: lload 2
      // 0a9: invokedynamic ª (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: lload 6
      // 0b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27451 ]
      // 0b3: lload 2
      // 0b4: invokedynamic Z (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: istore 18
      // 0bb: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 0be: aload 0
      // 0bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27452 ]
      // 0c2: lload 2
      // 0c3: invokedynamic ª (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: lload 10
      // 0ca: bipush 1
      // 0cb: anewarray 135
      // 0ce: dup_x2
      // 0cf: dup_x2
      // 0d0: pop
      // 0d1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d4: bipush 0
      // 0d5: swap
      // 0d6: aastore
      // 0d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27453 ]
      // 0da: lload 2
      // 0db: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: istore 19
      // 0e2: aload 0
      // 0e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27454 ]
      // 0e6: lload 2
      // 0e7: invokedynamic ª (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: lload 10
      // 0ee: bipush 1
      // 0ef: anewarray 135
      // 0f2: dup_x2
      // 0f3: dup_x2
      // 0f4: pop
      // 0f5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f8: bipush 0
      // 0f9: swap
      // 0fa: aastore
      // 0fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27455 ]
      // 0fe: lload 2
      // 0ff: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: istore 20
      // 106: astore 12
      // 108: aload 0
      // 109: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27456 ]
      // 10c: lload 2
      // 10d: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27457 ]
      // 115: lload 2
      // 116: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: astore 21
      // 11d: aload 21
      // 11f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27458 ]
      // 122: lload 2
      // 123: invokedynamic Z (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: ifeq 315
      // 12b: aload 21
      // 12d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27459 ]
      // 130: lload 2
      // 131: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: checkcast net/minecraft/class_1923
      // 139: astore 22
      // 13b: lload 2
      // 13c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27460 ]
      // 13f: lcmp
      // 140: ifge 321
      // 143: aload 12
      // 145: ifnonnull 32d
      // 148: aload 0
      // 149: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27461 ]
      // 14c: lload 2
      // 14d: lcmp
      // 14e: iflt 1a0
      // 151: aload 12
      // 153: ifnonnull 1a0
      // 156: goto 15d
      // 159: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 15c: athrow
      // 15d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27462 ]
      // 160: lload 2
      // 161: invokedynamic ª (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27463 ]
      // 169: lload 2
      // 16a: invokedynamic ª (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16f: aload 22
      // 171: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27464 ]
      // 174: lload 2
      // 175: invokedynamic ª (Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17a: aload 22
      // 17c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27465 ]
      // 17f: lload 2
      // 180: invokedynamic ª (Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27466 ]
      // 188: lload 2
      // 189: invokedynamic Z (Ljava/lang/Object;IIJJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e: ifne 19f
      // 191: goto 198
      // 194: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 197: athrow
      // 198: goto 11d
      // 19b: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 19e: athrow
      // 19f: aload 0
      // 1a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27467 ]
      // 1a3: lload 2
      // 1a4: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/util/concurrent/ConcurrentHashMap; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: aload 22
      // 1ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27468 ]
      // 1ae: lload 2
      // 1af: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27469 ]
      // 1b7: lload 2
      // 1b8: lcmp
      // 1b9: ifle 1d5
      // 1bc: aload 12
      // 1be: ifnonnull 1d5
      // 1c1: ifeq 1d3
      // 1c4: goto 1cb
      // 1c7: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1ca: athrow
      // 1cb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27470 ]
      // 1ce: lload 2
      // 1cf: lcmp
      // 1d0: ifgt 11d
      // 1d3: iload 15
      // 1d5: aload 12
      // 1d7: ifnonnull 236
      // 1da: ifeq 234
      // 1dd: goto 1e4
      // 1e0: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1e3: athrow
      // 1e4: aload 0
      // 1e5: aload 22
      // 1e7: iload 16
      // 1e9: lload 8
      // 1eb: bipush 3
      // 1ec: anewarray 135
      // 1ef: dup_x2
      // 1f0: dup_x2
      // 1f1: pop
      // 1f2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1f5: bipush 2
      // 1f6: swap
      // 1f7: aastore
      // 1f8: dup_x1
      // 1f9: swap
      // 1fa: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1fd: bipush 1
      // 1fe: swap
      // 1ff: aastore
      // 200: dup_x1
      // 201: swap
      // 202: bipush 0
      // 203: swap
      // 204: aastore
      // 205: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27471 ]
      // 208: lload 2
      // 209: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27472 ]
      // 211: lload 2
      // 212: lcmp
      // 213: iflt 236
      // 216: aload 12
      // 218: ifnonnull 236
      // 21b: goto 222
      // 21e: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 221: athrow
      // 222: ifeq 234
      // 225: goto 22c
      // 228: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 22b: athrow
      // 22c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27473 ]
      // 22f: lload 2
      // 230: lcmp
      // 231: ifgt 11d
      // 234: iload 17
      // 236: aload 12
      // 238: ifnonnull 307
      // 23b: ifeq 2fa
      // 23e: goto 245
      // 241: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 244: athrow
      // 245: aload 0
      // 246: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27474 ]
      // 249: lload 2
      // 24a: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/util/concurrent/ConcurrentHashMap; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24f: aload 22
      // 251: bipush 0
      // 252: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27475 ]
      // 255: lload 2
      // 256: invokedynamic ¥ (IJJ)Ljava/lang/Integer; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27476 ]
      // 25e: lload 2
      // 25f: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 264: checkcast java/lang/Integer
      // 267: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27477 ]
      // 26a: lload 2
      // 26b: invokedynamic Z (Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 270: aload 12
      // 272: ifnonnull 2f4
      // 275: goto 27c
      // 278: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 27b: athrow
      // 27c: iload 19
      // 27e: if_icmplt 2e0
      // 281: goto 288
      // 284: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 287: athrow
      // 288: iload 18
      // 28a: aload 12
      // 28c: ifnonnull 307
      // 28f: goto 296
      // 292: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 295: athrow
      // 296: ifeq 2fa
      // 299: goto 2a0
      // 29c: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 29f: athrow
      // 2a0: aload 0
      // 2a1: lload 4
      // 2a3: aload 22
      // 2a5: iload 20
      // 2a7: bipush 3
      // 2a8: anewarray 135
      // 2ab: dup_x1
      // 2ac: swap
      // 2ad: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2b0: bipush 2
      // 2b1: swap
      // 2b2: aastore
      // 2b3: dup_x1
      // 2b4: swap
      // 2b5: bipush 1
      // 2b6: swap
      // 2b7: aastore
      // 2b8: dup_x2
      // 2b9: dup_x2
      // 2ba: pop
      // 2bb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2be: bipush 0
      // 2bf: swap
      // 2c0: aastore
      // 2c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27478 ]
      // 2c4: lload 2
      // 2c5: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ca: aload 12
      // 2cc: ifnonnull 307
      // 2cf: goto 2d6
      // 2d2: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2d5: athrow
      // 2d6: ifne 2fa
      // 2d9: goto 2e0
      // 2dc: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2df: athrow
      // 2e0: aload 14
      // 2e2: aload 22
      // 2e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27479 ]
      // 2e7: lload 2
      // 2e8: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ed: goto 2f4
      // 2f0: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2f3: athrow
      // 2f4: pop
      // 2f5: aload 12
      // 2f7: ifnull 11d
      // 2fa: aload 13
      // 2fc: aload 22
      // 2fe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27480 ]
      // 301: lload 2
      // 302: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 307: pop
      // 308: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27481 ]
      // 30b: lload 2
      // 30c: lcmp
      // 30d: iflt 321
      // 310: aload 12
      // 312: ifnull 11d
      // 315: aload 0
      // 316: aload 13
      // 318: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27482 ]
      // 31b: lload 2
      // 31c: invokedynamic ñ (Ljava/lang/Object;Ljava/util/Set;JJ)V bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 321: aload 0
      // 322: aload 14
      // 324: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27483 ]
      // 327: lload 2
      // 328: invokedynamic ñ (Ljava/lang/Object;Ljava/util/Set;JJ)V bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32d: return
   }

   private boolean _/* $VF was: 7*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 2
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast net/minecraft/class_1923
      // 11: astore 4
      // 13: dup
      // 14: bipush 1
      // 15: aaload
      // 16: checkcast java/lang/Integer
      // 19: invokevirtual java/lang/Integer.intValue ()I
      // 1c: istore 5
      // 1e: pop
      // 1f: getstatic dev/krypton/5W.b J
      // 22: lload 2
      // 23: lxor
      // 24: lstore 2
      // 25: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 28: astore 6
      // 2a: iload 5
      // 2c: ineg
      // 2d: istore 7
      // 2f: iload 7
      // 31: iload 5
      // 33: if_icmpgt f2
      // 36: iload 5
      // 38: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27484 ]
      // 3b: lload 2
      // 3c: lcmp
      // 3d: iflt 46
      // 40: aload 6
      // 42: ifnonnull f3
      // 45: ineg
      // 46: istore 8
      // 48: iload 8
      // 4a: iload 5
      // 4c: if_icmpgt e2
      // 4f: aload 0
      // 50: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27485 ]
      // 53: lload 2
      // 54: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/util/concurrent/ConcurrentHashMap; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: new net/minecraft/class_1923
      // 5c: dup
      // 5d: aload 4
      // 5f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27486 ]
      // 62: lload 2
      // 63: invokedynamic ª (Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: iload 7
      // 6a: iadd
      // 6b: aload 4
      // 6d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27487 ]
      // 70: lload 2
      // 71: invokedynamic ª (Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: iload 8
      // 78: iadd
      // 79: invokespecial net/minecraft/class_1923.<init> (II)V
      // 7c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27488 ]
      // 7f: lload 2
      // 80: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: checkcast dev/krypton/01
      // 88: astore 9
      // 8a: aload 6
      // 8c: lload 2
      // 8d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27489 ]
      // 90: lcmp
      // 91: ifge ef
      // 94: ifnonnull ed
      // 97: aload 6
      // 99: lload 2
      // 9a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27490 ]
      // 9d: lcmp
      // 9e: ifgt df
      // a1: ifnonnull dd
      // a4: goto ab
      // a7: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // aa: athrow
      // ab: aload 9
      // ad: ifnull da
      // b0: goto b7
      // b3: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // b6: athrow
      // b7: aload 9
      // b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27491 ]
      // bc: lload 2
      // bd: invokedynamic Z (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c2: aload 6
      // c4: ifnonnull d9
      // c7: goto ce
      // ca: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // cd: athrow
      // ce: ifeq da
      // d1: goto d8
      // d4: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // d7: athrow
      // d8: bipush 1
      // d9: ireturn
      // da: iinc 8 1
      // dd: aload 6
      // df: ifnull 48
      // e2: lload 2
      // e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27492 ]
      // e6: lcmp
      // e7: ifge ed
      // ea: iinc 7 1
      // ed: aload 6
      // ef: ifnull 2f
      // f2: bipush 0
      // f3: ireturn
   }

   private boolean _j/* $VF was: 9j*/(Object[] param1) {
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
      // 00a: istore 2
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast net/minecraft/class_1923
      // 011: astore 5
      // 013: dup
      // 014: bipush 0
      // 015: aaload
      // 016: checkcast java/lang/Long
      // 019: invokevirtual java/lang/Long.longValue ()J
      // 01c: lstore 3
      // 01d: pop
      // 01e: getstatic dev/krypton/5W.b J
      // 021: lload 3
      // 022: lxor
      // 023: lstore 3
      // 024: lload 3
      // 025: dup2
      // 026: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27493 ]
      // 029: lxor
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27494 ]
      // 02d: land
      // 02e: lstore 6
      // 030: pop2
      // 031: iload 2
      // 032: bipush 1
      // 033: anewarray 135
      // 036: dup_x1
      // 037: swap
      // 038: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 03b: bipush 0
      // 03c: swap
      // 03d: aastore
      // 03e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27495 ]
      // 041: lload 3
      // 042: invokedynamic ¥ (Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: istore 9
      // 049: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 04c: bipush 0
      // 04d: istore 10
      // 04f: astore 8
      // 051: aload 0
      // 052: aload 5
      // 054: bipush 1
      // 055: bipush 0
      // 056: iload 9
      // 058: aload 8
      // 05a: ifnonnull 0c1
      // 05d: lload 6
      // 05f: bipush 5
      // 060: anewarray 135
      // 063: dup_x2
      // 064: dup_x2
      // 065: pop
      // 066: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 069: bipush 4
      // 06a: swap
      // 06b: aastore
      // 06c: dup_x1
      // 06d: swap
      // 06e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 071: bipush 3
      // 072: swap
      // 073: aastore
      // 074: dup_x1
      // 075: swap
      // 076: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 079: bipush 2
      // 07a: swap
      // 07b: aastore
      // 07c: dup_x1
      // 07d: swap
      // 07e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 081: bipush 1
      // 082: swap
      // 083: aastore
      // 084: dup_x1
      // 085: swap
      // 086: bipush 0
      // 087: swap
      // 088: aastore
      // 089: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27496 ]
      // 08c: lload 3
      // 08d: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: ifeq 0a6
      // 095: goto 09c
      // 098: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 09b: athrow
      // 09c: iinc 10 1
      // 09f: goto 0a6
      // 0a2: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a5: athrow
      // 0a6: aload 0
      // 0a7: aload 5
      // 0a9: lload 3
      // 0aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27497 ]
      // 0ad: lcmp
      // 0ae: ifge 106
      // 0b1: aload 8
      // 0b3: ifnonnull 106
      // 0b6: bipush -1
      // 0b7: bipush 0
      // 0b8: iload 9
      // 0ba: goto 0c1
      // 0bd: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c0: athrow
      // 0c1: lload 6
      // 0c3: bipush 5
      // 0c4: anewarray 135
      // 0c7: dup_x2
      // 0c8: dup_x2
      // 0c9: pop
      // 0ca: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0cd: bipush 4
      // 0ce: swap
      // 0cf: aastore
      // 0d0: dup_x1
      // 0d1: swap
      // 0d2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0d5: bipush 3
      // 0d6: swap
      // 0d7: aastore
      // 0d8: dup_x1
      // 0d9: swap
      // 0da: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0dd: bipush 2
      // 0de: swap
      // 0df: aastore
      // 0e0: dup_x1
      // 0e1: swap
      // 0e2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0e5: bipush 1
      // 0e6: swap
      // 0e7: aastore
      // 0e8: dup_x1
      // 0e9: swap
      // 0ea: bipush 0
      // 0eb: swap
      // 0ec: aastore
      // 0ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27498 ]
      // 0f0: lload 3
      // 0f1: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: ifeq 103
      // 0f9: iinc 10 1
      // 0fc: goto 103
      // 0ff: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 102: athrow
      // 103: aload 0
      // 104: aload 5
      // 106: aload 8
      // 108: lload 3
      // 109: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27499 ]
      // 10c: lcmp
      // 10d: ifge 18e
      // 110: ifnonnull 163
      // 113: bipush 0
      // 114: bipush 1
      // 115: iload 9
      // 117: lload 6
      // 119: bipush 5
      // 11a: anewarray 135
      // 11d: dup_x2
      // 11e: dup_x2
      // 11f: pop
      // 120: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 123: bipush 4
      // 124: swap
      // 125: aastore
      // 126: dup_x1
      // 127: swap
      // 128: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 12b: bipush 3
      // 12c: swap
      // 12d: aastore
      // 12e: dup_x1
      // 12f: swap
      // 130: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 133: bipush 2
      // 134: swap
      // 135: aastore
      // 136: dup_x1
      // 137: swap
      // 138: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 13b: bipush 1
      // 13c: swap
      // 13d: aastore
      // 13e: dup_x1
      // 13f: swap
      // 140: bipush 0
      // 141: swap
      // 142: aastore
      // 143: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27500 ]
      // 146: lload 3
      // 147: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: ifeq 160
      // 14f: goto 156
      // 152: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 155: athrow
      // 156: iinc 10 1
      // 159: goto 160
      // 15c: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 15f: athrow
      // 160: aload 0
      // 161: aload 5
      // 163: bipush 0
      // 164: bipush -1
      // 165: iload 9
      // 167: lload 6
      // 169: bipush 5
      // 16a: anewarray 135
      // 16d: dup_x2
      // 16e: dup_x2
      // 16f: pop
      // 170: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 173: bipush 4
      // 174: swap
      // 175: aastore
      // 176: dup_x1
      // 177: swap
      // 178: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 17b: bipush 3
      // 17c: swap
      // 17d: aastore
      // 17e: dup_x1
      // 17f: swap
      // 180: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 183: bipush 2
      // 184: swap
      // 185: aastore
      // 186: dup_x1
      // 187: swap
      // 188: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 18b: bipush 1
      // 18c: swap
      // 18d: aastore
      // 18e: dup_x1
      // 18f: swap
      // 190: bipush 0
      // 191: swap
      // 192: aastore
      // 193: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27501 ]
      // 196: lload 3
      // 197: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19c: lload 3
      // 19d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27502 ]
      // 1a0: lcmp
      // 1a1: ifgt 1b8
      // 1a4: aload 8
      // 1a6: ifnonnull 1b8
      // 1a9: ifeq 1b6
      // 1ac: goto 1b3
      // 1af: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1b2: athrow
      // 1b3: iinc 10 1
      // 1b6: iload 10
      // 1b8: aload 8
      // 1ba: ifnonnull 1d0
      // 1bd: bipush 3
      // 1be: if_icmplt 1d3
      // 1c1: goto 1c8
      // 1c4: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1c7: athrow
      // 1c8: bipush 1
      // 1c9: goto 1d0
      // 1cc: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1cf: athrow
      // 1d0: goto 1d4
      // 1d3: bipush 0
      // 1d4: ireturn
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
      // 02: bipush 4
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 6
      // 0c: dup
      // 0d: bipush 3
      // 0e: aaload
      // 0f: checkcast java/lang/Integer
      // 12: invokevirtual java/lang/Integer.intValue ()I
      // 15: istore 4
      // 17: dup
      // 18: bipush 1
      // 19: aaload
      // 1a: checkcast java/lang/Integer
      // 1d: invokevirtual java/lang/Integer.intValue ()I
      // 20: istore 3
      // 21: dup
      // 22: bipush 2
      // 23: aaload
      // 24: checkcast java/lang/Integer
      // 27: invokevirtual java/lang/Integer.intValue ()I
      // 2a: istore 5
      // 2c: dup
      // 2d: bipush 0
      // 2e: aaload
      // 2f: checkcast net/minecraft/class_1923
      // 32: astore 2
      // 33: pop
      // 34: getstatic dev/krypton/5W.b J
      // 37: lload 6
      // 39: lxor
      // 3a: lstore 6
      // 3c: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 3f: astore 8
      // 41: bipush 1
      // 42: istore 9
      // 44: iload 9
      // 46: iload 4
      // 48: if_icmpgt fa
      // 4b: iload 4
      // 4d: lload 6
      // 4f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27503 ]
      // 52: lcmp
      // 53: ifge 5c
      // 56: aload 8
      // 58: ifnonnull fb
      // 5b: ineg
      // 5c: istore 10
      // 5e: iload 10
      // 60: iload 4
      // 62: if_icmpgt e9
      // 65: aload 2
      // 66: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27504 ]
      // 69: lload 6
      // 6b: invokedynamic ª (Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: iload 3
      // 71: iload 9
      // 73: imul
      // 74: aload 8
      // 76: ifnonnull 48
      // 79: iadd
      // 7a: iload 5
      // 7c: iload 10
      // 7e: imul
      // 7f: iadd
      // 80: istore 11
      // 82: aload 8
      // 84: aload 2
      // 85: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27505 ]
      // 88: lload 6
      // 8a: invokedynamic ª (Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: iload 5
      // 91: iload 9
      // 93: imul
      // 94: iadd
      // 95: iload 3
      // 96: iload 10
      // 98: imul
      // 99: iadd
      // 9a: istore 12
      // 9c: lload 6
      // 9e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27506 ]
      // a1: lcmp
      // a2: ifge f7
      // a5: lload 6
      // a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27507 ]
      // aa: lcmp
      // ab: ifge e6
      // ae: ifnonnull e4
      // b1: aload 0
      // b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27508 ]
      // b5: lload 6
      // b7: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/util/concurrent/ConcurrentHashMap; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bc: new net/minecraft/class_1923
      // bf: dup
      // c0: iload 11
      // c2: iload 12
      // c4: invokespecial net/minecraft/class_1923.<init> (II)V
      // c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27509 ]
      // ca: lload 6
      // cc: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d1: ifeq e1
      // d4: goto db
      // d7: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // da: athrow
      // db: bipush 1
      // dc: ireturn
      // dd: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // e0: athrow
      // e1: iinc 10 1
      // e4: aload 8
      // e6: ifnull 5e
      // e9: lload 6
      // eb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27510 ]
      // ee: lcmp
      // ef: ifgt fa
      // f2: iinc 9 1
      // f5: aload 8
      // f7: ifnull 44
      // fa: bipush 0
      // fb: ireturn
   }

   private 0Y _/* $VF was: 1*/(Object[] param1) {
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
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast net/minecraft/class_1923
      // 011: astore 5
      // 013: dup
      // 014: bipush 1
      // 015: aaload
      // 016: checkcast net/minecraft/class_2818
      // 019: astore 4
      // 01b: pop
      // 01c: getstatic dev/krypton/5W.b J
      // 01f: lload 2
      // 020: lxor
      // 021: lstore 2
      // 022: lload 2
      // 023: dup2
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27511 ]
      // 027: lxor
      // 028: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27512 ]
      // 02b: land
      // 02c: lstore 6
      // 02e: dup2
      // 02f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27513 ]
      // 032: lxor
      // 033: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27514 ]
      // 036: land
      // 037: lstore 8
      // 039: dup2
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27515 ]
      // 03d: lxor
      // 03e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27516 ]
      // 041: land
      // 042: lstore 10
      // 044: dup2
      // 045: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27517 ]
      // 048: lxor
      // 049: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27518 ]
      // 04c: land
      // 04d: lstore 12
      // 04f: dup2
      // 050: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27519 ]
      // 053: lxor
      // 054: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27520 ]
      // 057: land
      // 058: lstore 14
      // 05a: dup2
      // 05b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27521 ]
      // 05e: lxor
      // 05f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27522 ]
      // 062: land
      // 063: lstore 16
      // 065: pop2
      // 066: new dev/krypton/6Z
      // 069: dup
      // 06a: aload 0
      // 06b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27523 ]
      // 06e: lload 2
      // 06f: invokedynamic ª (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27524 ]
      // 077: lload 2
      // 078: invokedynamic ª (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: invokespecial dev/krypton/6Z.<init> (Lnet/minecraft/class_1937;)V
      // 080: astore 19
      // 082: aload 0
      // 083: lload 10
      // 085: bipush 1
      // 086: anewarray 135
      // 089: dup_x2
      // 08a: dup_x2
      // 08b: pop
      // 08c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 08f: bipush 0
      // 090: swap
      // 091: aastore
      // 092: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27525 ]
      // 095: lload 2
      // 096: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: istore 20
      // 09d: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 0a0: aload 0
      // 0a1: lconst_0
      // 0a2: lload 8
      // 0a4: bipush 2
      // 0a5: anewarray 135
      // 0a8: dup_x2
      // 0a9: dup_x2
      // 0aa: pop
      // 0ab: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ae: bipush 1
      // 0af: swap
      // 0b0: aastore
      // 0b1: dup_x2
      // 0b2: dup_x2
      // 0b3: pop
      // 0b4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b7: bipush 0
      // 0b8: swap
      // 0b9: aastore
      // 0ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27526 ]
      // 0bd: lload 2
      // 0be: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: l2i
      // 0c4: istore 21
      // 0c6: astore 18
      // 0c8: iload 20
      // 0ca: aload 18
      // 0cc: ifnonnull 0f5
      // 0cf: ifeq 108
      // 0d2: goto 0d9
      // 0d5: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d8: athrow
      // 0d9: aload 0
      // 0da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27527 ]
      // 0dd: lload 2
      // 0de: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: aload 5
      // 0e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27528 ]
      // 0e8: lload 2
      // 0e9: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: goto 0f5
      // 0f1: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0f4: athrow
      // 0f5: aload 18
      // 0f7: ifnonnull 105
      // 0fa: ifeq 108
      // 0fd: goto 104
      // 100: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 103: athrow
      // 104: bipush 1
      // 105: goto 109
      // 108: bipush 0
      // 109: istore 22
      // 10b: aload 0
      // 10c: aload 4
      // 10e: aload 19
      // 110: aload 5
      // 112: iload 20
      // 114: iload 22
      // 116: iload 21
      // 118: lload 16
      // 11a: bipush 7
      // 11c: anewarray 135
      // 11f: dup_x2
      // 120: dup_x2
      // 121: pop
      // 122: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 125: bipush 6
      // 127: swap
      // 128: aastore
      // 129: dup_x1
      // 12a: swap
      // 12b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 12e: bipush 5
      // 12f: swap
      // 130: aastore
      // 131: dup_x1
      // 132: swap
      // 133: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 136: bipush 4
      // 137: swap
      // 138: aastore
      // 139: dup_x1
      // 13a: swap
      // 13b: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 13e: bipush 3
      // 13f: swap
      // 140: aastore
      // 141: dup_x1
      // 142: swap
      // 143: bipush 2
      // 144: swap
      // 145: aastore
      // 146: dup_x1
      // 147: swap
      // 148: bipush 1
      // 149: swap
      // 14a: aastore
      // 14b: dup_x1
      // 14c: swap
      // 14d: bipush 0
      // 14e: swap
      // 14f: aastore
      // 150: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27529 ]
      // 153: lload 2
      // 154: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: lload 2
      // 15a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27530 ]
      // 15d: lcmp
      // 15e: ifgt 207
      // 161: istore 22
      // 163: aload 0
      // 164: aload 4
      // 166: aload 19
      // 168: aload 5
      // 16a: lload 14
      // 16c: iload 20
      // 16e: iload 22
      // 170: iload 21
      // 172: bipush 7
      // 174: anewarray 135
      // 177: dup_x1
      // 178: swap
      // 179: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 17c: bipush 6
      // 17e: swap
      // 17f: aastore
      // 180: dup_x1
      // 181: swap
      // 182: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 185: bipush 5
      // 186: swap
      // 187: aastore
      // 188: dup_x1
      // 189: swap
      // 18a: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 18d: bipush 4
      // 18e: swap
      // 18f: aastore
      // 190: dup_x2
      // 191: dup_x2
      // 192: pop
      // 193: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 196: bipush 3
      // 197: swap
      // 198: aastore
      // 199: dup_x1
      // 19a: swap
      // 19b: bipush 2
      // 19c: swap
      // 19d: aastore
      // 19e: dup_x1
      // 19f: swap
      // 1a0: bipush 1
      // 1a1: swap
      // 1a2: aastore
      // 1a3: dup_x1
      // 1a4: swap
      // 1a5: bipush 0
      // 1a6: swap
      // 1a7: aastore
      // 1a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27531 ]
      // 1ab: lload 2
      // 1ac: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b1: aload 18
      // 1b3: ifnonnull 207
      // 1b6: istore 22
      // 1b8: aload 0
      // 1b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27532 ]
      // 1bc: lload 2
      // 1bd: invokedynamic ª (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c2: lload 12
      // 1c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27533 ]
      // 1c7: lload 2
      // 1c8: invokedynamic Z (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cd: lload 2
      // 1ce: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27534 ]
      // 1d1: lcmp
      // 1d2: ifge 200
      // 1d5: ifeq 21a
      // 1d8: aload 5
      // 1da: lload 6
      // 1dc: bipush 2
      // 1dd: bipush 3
      // 1de: anewarray 135
      // 1e1: dup_x1
      // 1e2: swap
      // 1e3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1e6: bipush 2
      // 1e7: swap
      // 1e8: aastore
      // 1e9: dup_x2
      // 1ea: dup_x2
      // 1eb: pop
      // 1ec: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1ef: bipush 1
      // 1f0: swap
      // 1f1: aastore
      // 1f2: dup_x1
      // 1f3: swap
      // 1f4: bipush 0
      // 1f5: swap
      // 1f6: aastore
      // 1f7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27535 ]
      // 1fa: lload 2
      // 1fb: invokedynamic ¥ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 200: goto 207
      // 203: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 206: athrow
      // 207: aload 18
      // 209: ifnonnull 217
      // 20c: ifeq 21a
      // 20f: goto 216
      // 212: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 215: athrow
      // 216: bipush 1
      // 217: goto 21b
      // 21a: bipush 0
      // 21b: istore 23
      // 21d: new dev/krypton/0Y
      // 220: dup
      // 221: iload 22
      // 223: ifle 22e
      // 226: bipush 1
      // 227: goto 22f
      // 22a: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 22d: athrow
      // 22e: bipush 0
      // 22f: iload 23
      // 231: iload 22
      // 233: invokespecial dev/krypton/0Y.<init> (ZZI)V
      // 236: areturn
   }

   private int _/* $VF was: 8*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 4
      // 003: aaload
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 3
      // 00b: dup
      // 00c: bipush 5
      // 00d: aaload
      // 00e: checkcast java/lang/Integer
      // 011: invokevirtual java/lang/Integer.intValue ()I
      // 014: istore 6
      // 016: dup
      // 017: bipush 6
      // 019: aaload
      // 01a: checkcast java/lang/Long
      // 01d: invokevirtual java/lang/Long.longValue ()J
      // 020: lstore 4
      // 022: dup
      // 023: bipush 3
      // 024: aaload
      // 025: checkcast java/lang/Boolean
      // 028: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 02b: istore 8
      // 02d: dup
      // 02e: bipush 0
      // 02f: aaload
      // 030: checkcast net/minecraft/class_2818
      // 033: astore 2
      // 034: dup
      // 035: bipush 2
      // 036: aaload
      // 037: checkcast net/minecraft/class_1923
      // 03a: astore 9
      // 03c: dup
      // 03d: bipush 1
      // 03e: aaload
      // 03f: checkcast dev/krypton/6Z
      // 042: astore 7
      // 044: pop
      // 045: getstatic dev/krypton/5W.b J
      // 048: lload 4
      // 04a: lxor
      // 04b: lstore 4
      // 04d: lload 4
      // 04f: dup2
      // 050: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27536 ]
      // 053: lxor
      // 054: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27537 ]
      // 057: land
      // 058: lstore 10
      // 05a: dup2
      // 05b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27538 ]
      // 05e: lxor
      // 05f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27539 ]
      // 062: land
      // 063: lstore 12
      // 065: dup2
      // 066: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27540 ]
      // 069: lxor
      // 06a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27541 ]
      // 06d: land
      // 06e: dup2
      // 06f: bipush 32
      // 071: lushr
      // 072: l2i
      // 073: istore 14
      // 075: dup2
      // 076: bipush 32
      // 078: lshl
      // 079: bipush 56
      // 07b: lushr
      // 07c: l2i
      // 07d: istore 15
      // 07f: dup2
      // 080: bipush 40
      // 082: lshl
      // 083: bipush 40
      // 085: lushr
      // 086: l2i
      // 087: istore 16
      // 089: pop2
      // 08a: pop2
      // 08b: aload 2
      // 08c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27542 ]
      // 08f: lload 4
      // 091: invokedynamic Z (Ljava/lang/Object;JJ)[Lnet/minecraft/class_2826; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: astore 18
      // 098: aload 2
      // 099: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27543 ]
      // 09c: lload 4
      // 09e: invokedynamic Z (Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: istore 19
      // 0a5: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 0a8: aload 9
      // 0aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27544 ]
      // 0ad: lload 4
      // 0af: invokedynamic Z (Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: istore 20
      // 0b6: aload 9
      // 0b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27545 ]
      // 0bb: lload 4
      // 0bd: invokedynamic Z (Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: istore 21
      // 0c4: bipush 0
      // 0c5: istore 22
      // 0c7: astore 17
      // 0c9: iload 22
      // 0cb: aload 18
      // 0cd: arraylength
      // 0ce: if_icmpge 31f
      // 0d1: iload 3
      // 0d2: aload 17
      // 0d4: lload 4
      // 0d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27546 ]
      // 0d9: lcmp
      // 0da: ifgt 0e2
      // 0dd: ifnonnull 329
      // 0e0: aload 17
      // 0e2: ifnonnull 329
      // 0e5: goto 0ec
      // 0e8: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0eb: athrow
      // 0ec: iload 6
      // 0ee: if_icmpge 31f
      // 0f1: goto 0f8
      // 0f4: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0f7: athrow
      // 0f8: aload 18
      // 0fa: iload 22
      // 0fc: aaload
      // 0fd: astore 23
      // 0ff: aload 17
      // 101: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27547 ]
      // 104: lload 4
      // 106: lcmp
      // 107: iflt 31c
      // 10a: ifnonnull 31a
      // 10d: aload 23
      // 10f: ifnull 30e
      // 112: goto 119
      // 115: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 118: athrow
      // 119: aload 23
      // 11b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27548 ]
      // 11e: lload 4
      // 120: lcmp
      // 121: ifle 14d
      // 124: aload 17
      // 126: ifnonnull 14d
      // 129: goto 130
      // 12c: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 12f: athrow
      // 130: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27549 ]
      // 133: lload 4
      // 135: invokedynamic Z (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: ifeq 14b
      // 13d: goto 144
      // 140: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 143: athrow
      // 144: goto 30e
      // 147: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 14a: athrow
      // 14b: aload 23
      // 14d: iload 14
      // 14f: iload 15
      // 151: i2b
      // 152: iload 16
      // 154: invokedynamic test (IBI)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, dev/krypton/5W.0 (IBILnet/minecraft/class_2680;)Z, (Lnet/minecraft/class_2680;)Z ]
      // 159: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27550 ]
      // 15c: lload 4
      // 15e: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: aload 17
      // 165: ifnonnull 182
      // 168: ifne 17b
      // 16b: goto 172
      // 16e: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 171: athrow
      // 172: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27551 ]
      // 175: lload 4
      // 177: lcmp
      // 178: ifgt 30e
      // 17b: iload 19
      // 17d: iload 22
      // 17f: bipush 4
      // 180: ishl
      // 181: iadd
      // 182: istore 24
      // 184: bipush 0
      // 185: istore 25
      // 187: iload 25
      // 189: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3017 ]
      // 18c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27552 ]
      // 18f: lload 4
      // 191: lxor
      // 192: invokedynamic z (IJ)I bsm=dev/krypton/5W.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197: if_icmpge 30e
      // 19a: iload 24
      // 19c: iload 25
      // 19e: aload 17
      // 1a0: ifnonnull 0ce
      // 1a3: iadd
      // 1a4: istore 26
      // 1a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27553 ]
      // 1a9: lload 4
      // 1ab: lcmp
      // 1ac: ifle 328
      // 1af: bipush 0
      // 1b0: istore 27
      // 1b2: iload 27
      // 1b4: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3018 ]
      // 1b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27554 ]
      // 1ba: lload 4
      // 1bc: lxor
      // 1bd: invokedynamic z (IJ)I bsm=dev/krypton/5W.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c2: if_icmpge 2fd
      // 1c5: bipush 0
      // 1c6: aload 17
      // 1c8: ifnonnull 189
      // 1cb: istore 28
      // 1cd: iload 28
      // 1cf: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3019 ]
      // 1d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27555 ]
      // 1d5: lload 4
      // 1d7: lxor
      // 1d8: invokedynamic z (IJ)I bsm=dev/krypton/5W.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dd: if_icmpge 2ec
      // 1e0: aload 23
      // 1e2: iload 28
      // 1e4: iload 25
      // 1e6: iload 27
      // 1e8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27556 ]
      // 1eb: lload 4
      // 1ed: invokedynamic Z (Ljava/lang/Object;IIIJJ)Lnet/minecraft/class_2680; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f2: astore 29
      // 1f4: aload 29
      // 1f6: lload 10
      // 1f8: bipush 2
      // 1f9: anewarray 135
      // 1fc: dup_x2
      // 1fd: dup_x2
      // 1fe: pop
      // 1ff: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 202: bipush 1
      // 203: swap
      // 204: aastore
      // 205: dup_x1
      // 206: swap
      // 207: bipush 0
      // 208: swap
      // 209: aastore
      // 20a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27557 ]
      // 20d: lload 4
      // 20f: invokedynamic ¥ (Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 214: aload 17
      // 216: ifnonnull 1b4
      // 219: istore 30
      // 21b: iload 30
      // 21d: lload 4
      // 21f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27558 ]
      // 222: lcmp
      // 223: ifge 1c6
      // 226: lload 4
      // 228: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27559 ]
      // 22b: lcmp
      // 22c: ifge 2aa
      // 22f: aload 17
      // 231: ifnonnull 2aa
      // 234: ifge 247
      // 237: goto 23e
      // 23a: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 23d: athrow
      // 23e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27560 ]
      // 241: lload 4
      // 243: lcmp
      // 244: ifge 2e4
      // 247: aload 0
      // 248: aload 7
      // 24a: iload 20
      // 24c: iload 28
      // 24e: iadd
      // 24f: iload 26
      // 251: iload 21
      // 253: iload 27
      // 255: iadd
      // 256: lload 12
      // 258: aload 29
      // 25a: iload 30
      // 25c: iload 8
      // 25e: bipush 8
      // 260: anewarray 135
      // 263: dup_x1
      // 264: swap
      // 265: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 268: bipush 7
      // 26a: swap
      // 26b: aastore
      // 26c: dup_x1
      // 26d: swap
      // 26e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 271: bipush 6
      // 273: swap
      // 274: aastore
      // 275: dup_x1
      // 276: swap
      // 277: bipush 5
      // 278: swap
      // 279: aastore
      // 27a: dup_x2
      // 27b: dup_x2
      // 27c: pop
      // 27d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 280: bipush 4
      // 281: swap
      // 282: aastore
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
      // 293: dup_x1
      // 294: swap
      // 295: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 298: bipush 1
      // 299: swap
      // 29a: aastore
      // 29b: dup_x1
      // 29c: swap
      // 29d: bipush 0
      // 29e: swap
      // 29f: aastore
      // 2a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27561 ]
      // 2a3: lload 4
      // 2a5: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2aa: aload 17
      // 2ac: ifnonnull 2d9
      // 2af: ifeq 2e4
      // 2b2: goto 2b9
      // 2b5: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2b8: athrow
      // 2b9: iinc 3 1
      // 2bc: aload 17
      // 2be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27562 ]
      // 2c1: lload 4
      // 2c3: lcmp
      // 2c4: ifle 2e9
      // 2c7: ifnonnull 2e7
      // 2ca: goto 2d1
      // 2cd: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2d0: athrow
      // 2d1: iload 3
      // 2d2: goto 2d9
      // 2d5: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2d8: athrow
      // 2d9: iload 6
      // 2db: if_icmplt 2e4
      // 2de: iload 3
      // 2df: ireturn
      // 2e0: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2e3: athrow
      // 2e4: iinc 28 1
      // 2e7: aload 17
      // 2e9: ifnull 1cd
      // 2ec: iinc 27 1
      // 2ef: lload 4
      // 2f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27563 ]
      // 2f4: lcmp
      // 2f5: ifge 309
      // 2f8: aload 17
      // 2fa: ifnull 1b2
      // 2fd: iinc 25 1
      // 300: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27564 ]
      // 303: lload 4
      // 305: lcmp
      // 306: iflt 317
      // 309: aload 17
      // 30b: ifnull 187
      // 30e: lload 4
      // 310: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27565 ]
      // 313: lcmp
      // 314: ifgt 328
      // 317: iinc 22 1
      // 31a: aload 17
      // 31c: ifnull 0c9
      // 31f: lload 4
      // 321: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27566 ]
      // 324: lcmp
      // 325: ifge 0d1
      // 328: iload 3
      // 329: ireturn
   }

   private int _/* $VF was: 3*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 4
      // 003: aaload
      // 004: checkcast java/lang/Boolean
      // 007: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 00a: istore 3
      // 00b: dup
      // 00c: bipush 5
      // 00d: aaload
      // 00e: checkcast java/lang/Integer
      // 011: invokevirtual java/lang/Integer.intValue ()I
      // 014: istore 2
      // 015: dup
      // 016: bipush 6
      // 018: aaload
      // 019: checkcast java/lang/Integer
      // 01c: invokevirtual java/lang/Integer.intValue ()I
      // 01f: istore 6
      // 021: dup
      // 022: bipush 1
      // 023: aaload
      // 024: checkcast dev/krypton/6Z
      // 027: astore 4
      // 029: dup
      // 02a: bipush 3
      // 02b: aaload
      // 02c: checkcast java/lang/Long
      // 02f: invokevirtual java/lang/Long.longValue ()J
      // 032: lstore 8
      // 034: dup
      // 035: bipush 2
      // 036: aaload
      // 037: checkcast net/minecraft/class_1923
      // 03a: astore 7
      // 03c: dup
      // 03d: bipush 0
      // 03e: aaload
      // 03f: checkcast net/minecraft/class_2818
      // 042: astore 5
      // 044: pop
      // 045: getstatic dev/krypton/5W.b J
      // 048: lload 8
      // 04a: lxor
      // 04b: lstore 8
      // 04d: lload 8
      // 04f: dup2
      // 050: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27567 ]
      // 053: lxor
      // 054: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27568 ]
      // 057: land
      // 058: lstore 10
      // 05a: dup2
      // 05b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27569 ]
      // 05e: lxor
      // 05f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27570 ]
      // 062: land
      // 063: dup2
      // 064: bipush 32
      // 066: lushr
      // 067: l2i
      // 068: istore 12
      // 06a: dup2
      // 06b: bipush 32
      // 06d: lshl
      // 06e: bipush 32
      // 070: lushr
      // 071: l2i
      // 072: istore 13
      // 074: pop2
      // 075: dup2
      // 076: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27571 ]
      // 079: lxor
      // 07a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27572 ]
      // 07d: land
      // 07e: lstore 14
      // 080: dup2
      // 081: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27573 ]
      // 084: lxor
      // 085: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27574 ]
      // 088: land
      // 089: lstore 16
      // 08b: pop2
      // 08c: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 08f: astore 18
      // 091: iload 2
      // 092: aload 18
      // 094: ifnonnull 0d7
      // 097: iload 6
      // 099: if_icmpge 0cf
      // 09c: goto 0a3
      // 09f: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a2: athrow
      // 0a3: aload 5
      // 0a5: aload 18
      // 0a7: ifnonnull 0da
      // 0aa: goto 0b1
      // 0ad: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b0: athrow
      // 0b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27575 ]
      // 0b4: lload 8
      // 0b6: invokedynamic È (JJ)Lnet/minecraft/class_2902$class_2903; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27576 ]
      // 0be: lload 8
      // 0c0: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: ifne 0d8
      // 0c8: goto 0cf
      // 0cb: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ce: athrow
      // 0cf: iload 2
      // 0d0: goto 0d7
      // 0d3: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d6: athrow
      // 0d7: ireturn
      // 0d8: aload 5
      // 0da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27577 ]
      // 0dd: lload 8
      // 0df: invokedynamic È (JJ)Lnet/minecraft/class_2902$class_2903; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27578 ]
      // 0e7: lload 8
      // 0e9: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2902; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: astore 19
      // 0f0: aload 7
      // 0f2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27579 ]
      // 0f5: lload 8
      // 0f7: invokedynamic Z (Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: istore 20
      // 0fe: aload 7
      // 100: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27580 ]
      // 103: lload 8
      // 105: invokedynamic Z (Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: istore 21
      // 10c: aload 0
      // 10d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27581 ]
      // 110: lload 8
      // 112: invokedynamic ª (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27582 ]
      // 11a: lload 8
      // 11c: invokedynamic ª (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27583 ]
      // 124: lload 8
      // 126: invokedynamic Z (Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: istore 22
      // 12d: lload 16
      // 12f: bipush 1
      // 130: bipush 2
      // 131: anewarray 135
      // 134: dup_x1
      // 135: swap
      // 136: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 139: bipush 1
      // 13a: swap
      // 13b: aastore
      // 13c: dup_x2
      // 13d: dup_x2
      // 13e: pop
      // 13f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 142: bipush 0
      // 143: swap
      // 144: aastore
      // 145: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27584 ]
      // 148: lload 8
      // 14a: invokedynamic ¥ (Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: istore 23
      // 151: bipush 0
      // 152: istore 24
      // 154: iload 24
      // 156: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3020 ]
      // 159: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27585 ]
      // 15c: lload 8
      // 15e: lxor
      // 15f: invokedynamic z (IJ)I bsm=dev/krypton/5W.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: if_icmpge 398
      // 167: bipush 0
      // 168: aload 18
      // 16a: ifnonnull 399
      // 16d: istore 25
      // 16f: iload 25
      // 171: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3021 ]
      // 174: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27586 ]
      // 177: lload 8
      // 179: lxor
      // 17a: invokedynamic z (IJ)I bsm=dev/krypton/5W.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: if_icmpge 387
      // 182: iload 20
      // 184: iload 25
      // 186: iadd
      // 187: istore 26
      // 189: iload 21
      // 18b: aload 18
      // 18d: ifnonnull 156
      // 190: iload 24
      // 192: iadd
      // 193: istore 27
      // 195: lload 8
      // 197: aload 19
      // 199: iload 25
      // 19b: iload 24
      // 19d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27587 ]
      // 1a0: lload 8
      // 1a2: invokedynamic Z (Ljava/lang/Object;IIJJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a7: istore 28
      // 1a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27588 ]
      // 1ac: lcmp
      // 1ad: ifge 16f
      // 1b0: iload 3
      // 1b1: aload 18
      // 1b3: ifnonnull 29d
      // 1b6: ifeq 21d
      // 1b9: goto 1c0
      // 1bc: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1bf: athrow
      // 1c0: aload 4
      // 1c2: iload 26
      // 1c4: iload 28
      // 1c6: lload 10
      // 1c8: iload 27
      // 1ca: bipush 5
      // 1cb: anewarray 135
      // 1ce: dup_x1
      // 1cf: swap
      // 1d0: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1d3: bipush 4
      // 1d4: swap
      // 1d5: aastore
      // 1d6: dup_x2
      // 1d7: dup_x2
      // 1d8: pop
      // 1d9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1dc: bipush 3
      // 1dd: swap
      // 1de: aastore
      // 1df: dup_x1
      // 1e0: swap
      // 1e1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1e4: bipush 2
      // 1e5: swap
      // 1e6: aastore
      // 1e7: dup_x1
      // 1e8: swap
      // 1e9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1ec: bipush 1
      // 1ed: swap
      // 1ee: aastore
      // 1ef: dup_x1
      // 1f0: swap
      // 1f1: bipush 0
      // 1f2: swap
      // 1f3: aastore
      // 1f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27589 ]
      // 1f7: lload 8
      // 1f9: invokedynamic ¥ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fe: lload 8
      // 200: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27590 ]
      // 203: lcmp
      // 204: ifgt 29d
      // 207: aload 18
      // 209: ifnonnull 29d
      // 20c: goto 213
      // 20f: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 212: athrow
      // 213: ifne 2b0
      // 216: goto 21d
      // 219: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 21c: athrow
      // 21d: aload 0
      // 21e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27591 ]
      // 221: lload 8
      // 223: invokedynamic ª (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 228: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27592 ]
      // 22b: lload 8
      // 22d: invokedynamic ª (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 232: aload 4
      // 234: iload 26
      // 236: iload 28
      // 238: iload 27
      // 23a: iload 22
      // 23c: iload 23
      // 23e: iload 12
      // 240: iload 13
      // 242: bipush 9
      // 244: anewarray 135
      // 247: dup_x1
      // 248: swap
      // 249: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 24c: bipush 8
      // 24e: swap
      // 24f: aastore
      // 250: dup_x1
      // 251: swap
      // 252: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 255: bipush 7
      // 257: swap
      // 258: aastore
      // 259: dup_x1
      // 25a: swap
      // 25b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 25e: bipush 6
      // 260: swap
      // 261: aastore
      // 262: dup_x1
      // 263: swap
      // 264: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 267: bipush 5
      // 268: swap
      // 269: aastore
      // 26a: dup_x1
      // 26b: swap
      // 26c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 26f: bipush 4
      // 270: swap
      // 271: aastore
      // 272: dup_x1
      // 273: swap
      // 274: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 277: bipush 3
      // 278: swap
      // 279: aastore
      // 27a: dup_x1
      // 27b: swap
      // 27c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 27f: bipush 2
      // 280: swap
      // 281: aastore
      // 282: dup_x1
      // 283: swap
      // 284: bipush 1
      // 285: swap
      // 286: aastore
      // 287: dup_x1
      // 288: swap
      // 289: bipush 0
      // 28a: swap
      // 28b: aastore
      // 28c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27593 ]
      // 28f: lload 8
      // 291: invokedynamic ¥ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 296: goto 29d
      // 299: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 29c: athrow
      // 29d: aload 18
      // 29f: ifnonnull 2ad
      // 2a2: ifeq 2b0
      // 2a5: goto 2ac
      // 2a8: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2ab: athrow
      // 2ac: bipush 1
      // 2ad: goto 2b1
      // 2b0: bipush 0
      // 2b1: istore 29
      // 2b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27594 ]
      // 2b6: lload 8
      // 2b8: lcmp
      // 2b9: ifle 35e
      // 2bc: aload 18
      // 2be: ifnonnull 35e
      // 2c1: iload 29
      // 2c3: ifne 35b
      // 2c6: goto 2cd
      // 2c9: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2cc: athrow
      // 2cd: aload 0
      // 2ce: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27595 ]
      // 2d1: lload 8
      // 2d3: invokedynamic ª (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27596 ]
      // 2db: lload 8
      // 2dd: invokedynamic ª (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e2: aload 4
      // 2e4: lload 14
      // 2e6: iload 26
      // 2e8: iload 28
      // 2ea: iload 27
      // 2ec: iload 22
      // 2ee: iload 23
      // 2f0: bipush 8
      // 2f2: anewarray 135
      // 2f5: dup_x1
      // 2f6: swap
      // 2f7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2fa: bipush 7
      // 2fc: swap
      // 2fd: aastore
      // 2fe: dup_x1
      // 2ff: swap
      // 300: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 303: bipush 6
      // 305: swap
      // 306: aastore
      // 307: dup_x1
      // 308: swap
      // 309: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 30c: bipush 5
      // 30d: swap
      // 30e: aastore
      // 30f: dup_x1
      // 310: swap
      // 311: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 314: bipush 4
      // 315: swap
      // 316: aastore
      // 317: dup_x1
      // 318: swap
      // 319: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 31c: bipush 3
      // 31d: swap
      // 31e: aastore
      // 31f: dup_x2
      // 320: dup_x2
      // 321: pop
      // 322: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 325: bipush 2
      // 326: swap
      // 327: aastore
      // 328: dup_x1
      // 329: swap
      // 32a: bipush 1
      // 32b: swap
      // 32c: aastore
      // 32d: dup_x1
      // 32e: swap
      // 32f: bipush 0
      // 330: swap
      // 331: aastore
      // 332: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27597 ]
      // 335: lload 8
      // 337: invokedynamic ¥ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27598 ]
      // 33f: lload 8
      // 341: lcmp
      // 342: ifle 374
      // 345: aload 18
      // 347: ifnonnull 374
      // 34a: goto 351
      // 34d: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 350: athrow
      // 351: ifeq 37f
      // 354: goto 35b
      // 357: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 35a: athrow
      // 35b: iinc 2 1
      // 35e: aload 18
      // 360: lload 8
      // 362: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27599 ]
      // 365: lcmp
      // 366: ifge 384
      // 369: ifnonnull 382
      // 36c: iload 2
      // 36d: goto 374
      // 370: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 373: athrow
      // 374: iload 6
      // 376: if_icmplt 37f
      // 379: iload 2
      // 37a: ireturn
      // 37b: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 37e: athrow
      // 37f: iinc 25 1
      // 382: aload 18
      // 384: ifnull 16f
      // 387: lload 8
      // 389: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27600 ]
      // 38c: lcmp
      // 38d: ifgt 398
      // 390: iinc 24 1
      // 393: aload 18
      // 395: ifnull 154
      // 398: iload 2
      // 399: ireturn
   }

   private static int _/* $VF was: 9*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast net/minecraft/class_2680
      // 07: astore 3
      // 08: dup
      // 09: bipush 1
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 1
      // 12: pop
      // 13: getstatic dev/krypton/5W.b J
      // 16: lload 1
      // 17: lxor
      // 18: lstore 1
      // 19: lload 1
      // 1a: dup2
      // 1b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27601 ]
      // 1e: lxor
      // 1f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27602 ]
      // 22: land
      // 23: lstore 4
      // 25: dup2
      // 26: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27603 ]
      // 29: lxor
      // 2a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27604 ]
      // 2d: land
      // 2e: lstore 6
      // 30: pop2
      // 31: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 34: astore 8
      // 36: lload 6
      // 38: aload 3
      // 39: bipush 2
      // 3a: anewarray 135
      // 3d: dup_x1
      // 3e: swap
      // 3f: bipush 1
      // 40: swap
      // 41: aastore
      // 42: dup_x2
      // 43: dup_x2
      // 44: pop
      // 45: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 48: bipush 0
      // 49: swap
      // 4a: aastore
      // 4b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27605 ]
      // 4e: lload 1
      // 4f: invokedynamic ¥ (Ljava/lang/Object;JJ)Ldev/krypton/2x; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: astore 9
      // 56: aload 9
      // 58: aload 8
      // 5a: ifnonnull 69
      // 5d: ifnull 73
      // 60: goto 67
      // 63: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 66: athrow
      // 67: aload 9
      // 69: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27606 ]
      // 6c: lload 1
      // 6d: invokedynamic Z (Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: ireturn
      // 73: aload 3
      // 74: lload 4
      // 76: bipush 2
      // 77: anewarray 135
      // 7a: dup_x2
      // 7b: dup_x2
      // 7c: pop
      // 7d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 80: bipush 1
      // 81: swap
      // 82: aastore
      // 83: dup_x1
      // 84: swap
      // 85: bipush 0
      // 86: swap
      // 87: aastore
      // 88: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27607 ]
      // 8b: lload 1
      // 8c: invokedynamic ¥ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 91: aload 8
      // 93: ifnonnull af
      // 96: ifeq ae
      // 99: goto a0
      // 9c: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 9f: athrow
      // a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27608 ]
      // a3: lload 1
      // a4: invokedynamic È (JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a9: ireturn
      // aa: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // ad: athrow
      // ae: bipush -1
      // af: ireturn
   }

   private static boolean _/* $VF was: 0*/(int var0, byte var1, int var2, class_2680 var3) {
      long var4 = ((long)var0 << 32 | (long)var1 << 56 >>> 32 | (long)var2 << 40 >>> 40) ^ b;
      long var6 = (var4 ^ (long)Constants.cl<"c",27609>()) & (long)Constants.cl<"c",27610>();
      String[] var8 = 7e.3();

      try {
         int var10000 = c<"¥">(new Object[]{var3, var6}, (long)Constants.cl<"c",27611>(), var4);
         if (var8 != null) {
            return (boolean)var10000;
         }

         if (var10000 >= 0) {
            return (boolean)1;
         }
      } catch (2Q var9) {
         throw a(var9);
      }

      return (boolean)0;
   }

   private boolean _/* $VF was: 9*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 2
      // 00b: dup
      // 00c: bipush 5
      // 00d: aaload
      // 00e: checkcast net/minecraft/class_2680
      // 011: astore 10
      // 013: dup
      // 014: bipush 3
      // 015: aaload
      // 016: checkcast java/lang/Integer
      // 019: invokevirtual java/lang/Integer.intValue ()I
      // 01c: istore 8
      // 01e: dup
      // 01f: bipush 0
      // 020: aaload
      // 021: checkcast dev/krypton/6Z
      // 024: astore 6
      // 026: dup
      // 027: bipush 6
      // 029: aaload
      // 02a: checkcast java/lang/Integer
      // 02d: invokevirtual java/lang/Integer.intValue ()I
      // 030: istore 3
      // 031: dup
      // 032: bipush 2
      // 033: aaload
      // 034: checkcast java/lang/Integer
      // 037: invokevirtual java/lang/Integer.intValue ()I
      // 03a: istore 7
      // 03c: dup
      // 03d: bipush 4
      // 03e: aaload
      // 03f: checkcast java/lang/Long
      // 042: invokevirtual java/lang/Long.longValue ()J
      // 045: lstore 4
      // 047: dup
      // 048: bipush 7
      // 04a: aaload
      // 04b: checkcast java/lang/Boolean
      // 04e: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 051: istore 9
      // 053: pop
      // 054: getstatic dev/krypton/5W.b J
      // 057: lload 4
      // 059: lxor
      // 05a: lstore 4
      // 05c: lload 4
      // 05e: dup2
      // 05f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27612 ]
      // 062: lxor
      // 063: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27613 ]
      // 066: land
      // 067: lstore 11
      // 069: dup2
      // 06a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27614 ]
      // 06d: lxor
      // 06e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27615 ]
      // 071: land
      // 072: lstore 13
      // 074: dup2
      // 075: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27616 ]
      // 078: lxor
      // 079: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27617 ]
      // 07c: land
      // 07d: lstore 15
      // 07f: dup2
      // 080: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27618 ]
      // 083: lxor
      // 084: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27619 ]
      // 087: land
      // 088: lstore 17
      // 08a: pop2
      // 08b: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 08e: astore 19
      // 090: iload 3
      // 091: aload 19
      // 093: ifnonnull 0f6
      // 096: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27620 ]
      // 099: lload 4
      // 09b: invokedynamic È (JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: if_icmpne 0f4
      // 0a3: goto 0aa
      // 0a6: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a9: athrow
      // 0aa: aload 6
      // 0ac: iload 2
      // 0ad: lload 11
      // 0af: iload 7
      // 0b1: iload 8
      // 0b3: aload 10
      // 0b5: bipush 6
      // 0b7: anewarray 135
      // 0ba: dup_x1
      // 0bb: swap
      // 0bc: bipush 5
      // 0bd: swap
      // 0be: aastore
      // 0bf: dup_x1
      // 0c0: swap
      // 0c1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0c4: bipush 4
      // 0c5: swap
      // 0c6: aastore
      // 0c7: dup_x1
      // 0c8: swap
      // 0c9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0cc: bipush 3
      // 0cd: swap
      // 0ce: aastore
      // 0cf: dup_x2
      // 0d0: dup_x2
      // 0d1: pop
      // 0d2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d5: bipush 2
      // 0d6: swap
      // 0d7: aastore
      // 0d8: dup_x1
      // 0d9: swap
      // 0da: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0dd: bipush 1
      // 0de: swap
      // 0df: aastore
      // 0e0: dup_x1
      // 0e1: swap
      // 0e2: bipush 0
      // 0e3: swap
      // 0e4: aastore
      // 0e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27621 ]
      // 0e8: lload 4
      // 0ea: invokedynamic ¥ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: ireturn
      // 0f0: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0f3: athrow
      // 0f4: iload 9
      // 0f6: aload 19
      // 0f8: ifnonnull 228
      // 0fb: ifeq 1e3
      // 0fe: goto 105
      // 101: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 104: athrow
      // 105: iload 3
      // 106: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27622 ]
      // 109: lload 4
      // 10b: lcmp
      // 10c: iflt 17c
      // 10f: aload 19
      // 111: ifnonnull 17c
      // 114: goto 11b
      // 117: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 11a: athrow
      // 11b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27623 ]
      // 11e: lload 4
      // 120: invokedynamic È (JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: if_icmpne 17b
      // 128: goto 12f
      // 12b: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 12e: athrow
      // 12f: aload 6
      // 131: iload 2
      // 132: lload 13
      // 134: iload 7
      // 136: iload 8
      // 138: bipush 3
      // 139: bipush 6
      // 13b: anewarray 135
      // 13e: dup_x1
      // 13f: swap
      // 140: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 143: bipush 5
      // 144: swap
      // 145: aastore
      // 146: dup_x1
      // 147: swap
      // 148: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 14b: bipush 4
      // 14c: swap
      // 14d: aastore
      // 14e: dup_x1
      // 14f: swap
      // 150: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 153: bipush 3
      // 154: swap
      // 155: aastore
      // 156: dup_x2
      // 157: dup_x2
      // 158: pop
      // 159: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 15c: bipush 2
      // 15d: swap
      // 15e: aastore
      // 15f: dup_x1
      // 160: swap
      // 161: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 164: bipush 1
      // 165: swap
      // 166: aastore
      // 167: dup_x1
      // 168: swap
      // 169: bipush 0
      // 16a: swap
      // 16b: aastore
      // 16c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27624 ]
      // 16f: lload 4
      // 171: invokedynamic ¥ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 176: ireturn
      // 177: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 17a: athrow
      // 17b: iload 3
      // 17c: aload 19
      // 17e: lload 4
      // 180: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27625 ]
      // 183: lcmp
      // 184: ifge 1c6
      // 187: ifnonnull 1c4
      // 18a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27626 ]
      // 18d: lload 4
      // 18f: invokedynamic È (JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: if_icmpne 1c3
      // 197: goto 19e
      // 19a: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 19d: athrow
      // 19e: lload 15
      // 1a0: aload 10
      // 1a2: bipush 2
      // 1a3: anewarray 135
      // 1a6: dup_x1
      // 1a7: swap
      // 1a8: bipush 1
      // 1a9: swap
      // 1aa: aastore
      // 1ab: dup_x2
      // 1ac: dup_x2
      // 1ad: pop
      // 1ae: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1b1: bipush 0
      // 1b2: swap
      // 1b3: aastore
      // 1b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27627 ]
      // 1b7: lload 4
      // 1b9: invokedynamic ¥ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be: ireturn
      // 1bf: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1c2: athrow
      // 1c3: iload 3
      // 1c4: aload 19
      // 1c6: ifnonnull 228
      // 1c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27628 ]
      // 1cc: lload 4
      // 1ce: invokedynamic È (JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d3: if_icmpne 1e3
      // 1d6: goto 1dd
      // 1d9: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1dc: athrow
      // 1dd: bipush 0
      // 1de: ireturn
      // 1df: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1e2: athrow
      // 1e3: lload 17
      // 1e5: aload 6
      // 1e7: iload 2
      // 1e8: iload 7
      // 1ea: iload 8
      // 1ec: aload 10
      // 1ee: bipush 6
      // 1f0: anewarray 135
      // 1f3: dup_x1
      // 1f4: swap
      // 1f5: bipush 5
      // 1f6: swap
      // 1f7: aastore
      // 1f8: dup_x1
      // 1f9: swap
      // 1fa: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1fd: bipush 4
      // 1fe: swap
      // 1ff: aastore
      // 200: dup_x1
      // 201: swap
      // 202: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 205: bipush 3
      // 206: swap
      // 207: aastore
      // 208: dup_x1
      // 209: swap
      // 20a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 20d: bipush 2
      // 20e: swap
      // 20f: aastore
      // 210: dup_x1
      // 211: swap
      // 212: bipush 1
      // 213: swap
      // 214: aastore
      // 215: dup_x2
      // 216: dup_x2
      // 217: pop
      // 218: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 21b: bipush 0
      // 21c: swap
      // 21d: aastore
      // 21e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27629 ]
      // 221: lload 4
      // 223: invokedynamic ¥ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 228: ireturn
   }

   private boolean _/* $VF was: 6*/(Object[] param1) {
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
      // 0c: getstatic dev/krypton/5W.b J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 15: astore 4
      // 17: aload 0
      // 18: aload 4
      // 1a: ifnonnull 40
      // 1d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27630 ]
      // 20: lload 2
      // 21: invokedynamic ª (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27631 ]
      // 29: lload 2
      // 2a: invokedynamic Z (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: ifnonnull 3f
      // 32: goto 39
      // 35: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 38: athrow
      // 39: bipush 0
      // 3a: ireturn
      // 3b: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3e: athrow
      // 3f: aload 0
      // 40: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27632 ]
      // 43: lload 2
      // 44: invokedynamic ª (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27633 ]
      // 4c: lload 2
      // 4d: invokedynamic Z (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27634 ]
      // 55: lload 2
      // 56: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: astore 5
      // 5d: aload 5
      // 5f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27635 ]
      // 62: lload 2
      // 63: lcmp
      // 64: iflt 78
      // 67: aload 4
      // 69: ifnonnull 78
      // 6c: ifnull 97
      // 6f: goto 76
      // 72: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 75: athrow
      // 76: aload 5
      // 78: getstatic dev/krypton/5W.c Ljava/lang/String;
      // 7b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27636 ]
      // 7e: lload 2
      // 7f: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: aload 4
      // 86: ifnonnull 94
      // 89: ifeq 97
      // 8c: goto 93
      // 8f: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 92: athrow
      // 93: bipush 1
      // 94: goto 98
      // 97: bipush 0
      // 98: ireturn
   }

   @3T
   public void _/* $VF was: 4*/(71 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/5W.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27637 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27638 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27639 ]
      // 011: land
      // 012: lstore 4
      // 014: dup2
      // 015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27640 ]
      // 018: lxor
      // 019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27641 ]
      // 01c: land
      // 01d: lstore 6
      // 01f: dup2
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27642 ]
      // 023: lxor
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27643 ]
      // 027: land
      // 028: lstore 8
      // 02a: dup2
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27644 ]
      // 02e: lxor
      // 02f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27645 ]
      // 032: land
      // 033: lstore 10
      // 035: dup2
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27646 ]
      // 039: lxor
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27647 ]
      // 03d: land
      // 03e: lstore 12
      // 040: dup2
      // 041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27648 ]
      // 044: lxor
      // 045: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27649 ]
      // 048: land
      // 049: lstore 14
      // 04b: pop2
      // 04c: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 04f: astore 16
      // 051: aload 0
      // 052: aload 16
      // 054: ifnonnull 17e
      // 057: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27650 ]
      // 05a: lload 2
      // 05b: invokedynamic ª (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27651 ]
      // 063: lload 2
      // 064: invokedynamic ª (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: ifnonnull 078
      // 06c: goto 073
      // 06f: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 072: athrow
      // 073: return
      // 074: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 077: athrow
      // 078: aload 0
      // 079: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27652 ]
      // 07c: lload 2
      // 07d: invokedynamic ª (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: aload 0
      // 083: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27653 ]
      // 086: lload 2
      // 087: invokedynamic ª (Ljava/lang/Object;JJ)Ldev/krypton/4T; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: lload 14
      // 08e: bipush 1
      // 08f: anewarray 135
      // 092: dup_x2
      // 093: dup_x2
      // 094: pop
      // 095: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 098: bipush 0
      // 099: swap
      // 09a: aastore
      // 09b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27654 ]
      // 09e: lload 2
      // 09f: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: lload 6
      // 0a6: bipush 2
      // 0a7: anewarray 135
      // 0aa: dup_x2
      // 0ab: dup_x2
      // 0ac: pop
      // 0ad: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b0: bipush 1
      // 0b1: swap
      // 0b2: aastore
      // 0b3: dup_x1
      // 0b4: swap
      // 0b5: bipush 0
      // 0b6: swap
      // 0b7: aastore
      // 0b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27655 ]
      // 0bb: lload 2
      // 0bc: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: aload 0
      // 0c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27656 ]
      // 0c5: lload 2
      // 0c6: invokedynamic ª (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: lload 10
      // 0cd: bipush 1
      // 0ce: anewarray 135
      // 0d1: dup_x2
      // 0d2: dup_x2
      // 0d3: pop
      // 0d4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d7: bipush 0
      // 0d8: swap
      // 0d9: aastore
      // 0da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27657 ]
      // 0dd: lload 2
      // 0de: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: lload 8
      // 0e5: dup2_x1
      // 0e6: pop2
      // 0e7: bipush 2
      // 0e8: anewarray 135
      // 0eb: dup_x1
      // 0ec: swap
      // 0ed: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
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
      // 0fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27658 ]
      // 0ff: lload 2
      // 100: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: pop
      // 106: aload 0
      // 107: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27659 ]
      // 10a: lload 2
      // 10b: invokedynamic ª (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: aload 0
      // 111: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27660 ]
      // 114: lload 2
      // 115: invokedynamic ª (Ljava/lang/Object;JJ)Ldev/krypton/4T; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: lload 14
      // 11c: bipush 1
      // 11d: anewarray 135
      // 120: dup_x2
      // 121: dup_x2
      // 122: pop
      // 123: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 126: bipush 0
      // 127: swap
      // 128: aastore
      // 129: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27661 ]
      // 12c: lload 2
      // 12d: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: lload 6
      // 134: bipush 2
      // 135: anewarray 135
      // 138: dup_x2
      // 139: dup_x2
      // 13a: pop
      // 13b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 13e: bipush 1
      // 13f: swap
      // 140: aastore
      // 141: dup_x1
      // 142: swap
      // 143: bipush 0
      // 144: swap
      // 145: aastore
      // 146: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27662 ]
      // 149: lload 2
      // 14a: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: lload 8
      // 151: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3022 ]
      // 154: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27663 ]
      // 157: lload 2
      // 158: lxor
      // 159: invokedynamic z (IJ)I bsm=dev/krypton/5W.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e: bipush 2
      // 15f: anewarray 135
      // 162: dup_x1
      // 163: swap
      // 164: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 167: bipush 1
      // 168: swap
      // 169: aastore
      // 16a: dup_x2
      // 16b: dup_x2
      // 16c: pop
      // 16d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 170: bipush 0
      // 171: swap
      // 172: aastore
      // 173: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27664 ]
      // 176: lload 2
      // 177: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: pop
      // 17d: aload 0
      // 17e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27665 ]
      // 181: lload 2
      // 182: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27666 ]
      // 18a: lload 2
      // 18b: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 190: astore 17
      // 192: aload 17
      // 194: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27667 ]
      // 197: lload 2
      // 198: invokedynamic Z (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19d: ifeq 1f8
      // 1a0: aload 17
      // 1a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27668 ]
      // 1a5: lload 2
      // 1a6: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ab: checkcast net/minecraft/class_1923
      // 1ae: astore 18
      // 1b0: aload 16
      // 1b2: aload 1
      // 1b3: lload 12
      // 1b5: aload 18
      // 1b7: aload 0
      // 1b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27669 ]
      // 1bb: lload 2
      // 1bc: invokedynamic ª (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c1: aload 0
      // 1c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27670 ]
      // 1c5: lload 2
      // 1c6: invokedynamic ª (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cb: bipush 5
      // 1cc: anewarray 135
      // 1cf: dup_x1
      // 1d0: swap
      // 1d1: bipush 4
      // 1d2: swap
      // 1d3: aastore
      // 1d4: dup_x1
      // 1d5: swap
      // 1d6: bipush 3
      // 1d7: swap
      // 1d8: aastore
      // 1d9: dup_x1
      // 1da: swap
      // 1db: bipush 2
      // 1dc: swap
      // 1dd: aastore
      // 1de: dup_x2
      // 1df: dup_x2
      // 1e0: pop
      // 1e1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1e4: bipush 1
      // 1e5: swap
      // 1e6: aastore
      // 1e7: dup_x1
      // 1e8: swap
      // 1e9: bipush 0
      // 1ea: swap
      // 1eb: aastore
      // 1ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27671 ]
      // 1ef: lload 2
      // 1f0: invokedynamic ¥ (Ljava/lang/Object;JJ)V bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f5: ifnull 192
      // 1f8: aload 0
      // 1f9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27672 ]
      // 1fc: lload 2
      // 1fd: invokedynamic ª (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 202: lload 10
      // 204: bipush 1
      // 205: anewarray 135
      // 208: dup_x2
      // 209: dup_x2
      // 20a: pop
      // 20b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 20e: bipush 0
      // 20f: swap
      // 210: aastore
      // 211: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27673 ]
      // 214: lload 2
      // 215: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21a: istore 17
      // 21c: aload 0
      // 21d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27674 ]
      // 220: lload 2
      // 221: invokedynamic ª (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 226: lload 4
      // 228: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27675 ]
      // 22b: lload 2
      // 22c: invokedynamic Z (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 231: aload 16
      // 233: ifnonnull 242
      // 236: ifeq 245
      // 239: goto 240
      // 23c: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 23f: athrow
      // 240: iload 17
      // 242: ifne 246
      // 245: return
      // 246: aload 0
      // 247: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27676 ]
      // 24a: lload 2
      // 24b: invokedynamic ª (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 250: aload 0
      // 251: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27677 ]
      // 254: lload 2
      // 255: invokedynamic ª (Ljava/lang/Object;JJ)Ldev/krypton/4T; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25a: lload 14
      // 25c: bipush 1
      // 25d: anewarray 135
      // 260: dup_x2
      // 261: dup_x2
      // 262: pop
      // 263: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 266: bipush 0
      // 267: swap
      // 268: aastore
      // 269: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27678 ]
      // 26c: lload 2
      // 26d: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 272: lload 6
      // 274: bipush 2
      // 275: anewarray 135
      // 278: dup_x2
      // 279: dup_x2
      // 27a: pop
      // 27b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 27e: bipush 1
      // 27f: swap
      // 280: aastore
      // 281: dup_x1
      // 282: swap
      // 283: bipush 0
      // 284: swap
      // 285: aastore
      // 286: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27679 ]
      // 289: lload 2
      // 28a: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28f: lload 8
      // 291: iload 17
      // 293: bipush 2
      // 294: anewarray 135
      // 297: dup_x1
      // 298: swap
      // 299: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 29c: bipush 1
      // 29d: swap
      // 29e: aastore
      // 29f: dup_x2
      // 2a0: dup_x2
      // 2a1: pop
      // 2a2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2a5: bipush 0
      // 2a6: swap
      // 2a7: aastore
      // 2a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27680 ]
      // 2ab: lload 2
      // 2ac: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b1: pop
      // 2b2: aload 0
      // 2b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27681 ]
      // 2b6: lload 2
      // 2b7: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27682 ]
      // 2bf: lload 2
      // 2c0: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c5: astore 18
      // 2c7: aload 18
      // 2c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27683 ]
      // 2cc: lload 2
      // 2cd: invokedynamic Z (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d2: ifeq 32d
      // 2d5: aload 18
      // 2d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27684 ]
      // 2da: lload 2
      // 2db: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e0: checkcast net/minecraft/class_1923
      // 2e3: astore 19
      // 2e5: aload 16
      // 2e7: aload 1
      // 2e8: lload 12
      // 2ea: aload 19
      // 2ec: aload 0
      // 2ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27685 ]
      // 2f0: lload 2
      // 2f1: invokedynamic ª (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f6: aload 0
      // 2f7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27686 ]
      // 2fa: lload 2
      // 2fb: invokedynamic ª (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 300: bipush 5
      // 301: anewarray 135
      // 304: dup_x1
      // 305: swap
      // 306: bipush 4
      // 307: swap
      // 308: aastore
      // 309: dup_x1
      // 30a: swap
      // 30b: bipush 3
      // 30c: swap
      // 30d: aastore
      // 30e: dup_x1
      // 30f: swap
      // 310: bipush 2
      // 311: swap
      // 312: aastore
      // 313: dup_x2
      // 314: dup_x2
      // 315: pop
      // 316: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 319: bipush 1
      // 31a: swap
      // 31b: aastore
      // 31c: dup_x1
      // 31d: swap
      // 31e: bipush 0
      // 31f: swap
      // 320: aastore
      // 321: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27687 ]
      // 324: lload 2
      // 325: invokedynamic ¥ (Ljava/lang/Object;JJ)V bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32a: ifnull 2c7
      // 32d: return
   }

   private static void _o/* $VF was: 7o*/(Object[] var0) {
      2l var3 = (2l)var0[4];
      long var4 = (Long)var0[1];
      class_1923 var2 = (class_1923)var0[2];
      71 var6 = (71)var0[0];
      2l var1 = (2l)var0[3];
      var4 = b ^ var4;
      long var7 = (var4 ^ (long)Constants.cl<"c",27688>()) & (long)Constants.cl<"c",27689>();
      9x var10000 = c<"ª">(var6, (long)Constants.cl<"c",27690>(), var4);
      double var10001 = c<"Z">(var2, (long)Constants.cl<"c",27691>(), var4);
      double var10002 = (double)Constants.cd<"c",1990>();
      double var10003 = c<"Z">(var2, (long)Constants.cl<"c",27692>(), var4);
      double var10004 = c<"Z">(var2, (long)Constants.cl<"c",27693>(), var4) + a<"z">((int)Constants.ci<"c",3023>(), (long)Constants.cl<"c",27694>() ^ var4);
      double var10005 = (double)Constants.cd<"c",1991>();
      double var10006 = c<"Z">(var2, (long)Constants.cl<"c",27695>(), var4) + a<"z">((int)Constants.ci<"c",3024>(), (long)Constants.cl<"c",27696>() ^ var4);
      1H var10009 = c<"È">((long)Constants.cl<"c",27697>(), var4);
      Object[] var10013 = new Object[]{null, null, null, null, null, null, null, null, null, null, var7};
      var10013[9] = 0;
      var10013[8] = var10009;
      var10013[7] = var3;
      var10013[6] = var1;
      var10013[5] = var10006;
      var10013[4] = var10005;
      var10013[3] = var10004;
      var10013[2] = var10003;
      var10013[1] = var10002;
      var10013[0] = var10001;
      c<"Z">(var10000, var10013, (long)Constants.cl<"c",27698>(), var4);
   }

   private static Integer _/* $VF was: 5*/(int param0, long param1, class_1923 param3, Integer param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/5W.b J
      // 03: lload 1
      // 04: lxor
      // 05: lstore 1
      // 06: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 09: astore 5
      // 0b: aload 4
      // 0d: aload 5
      // 0f: ifnonnull 30
      // 12: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27699 ]
      // 15: lload 1
      // 16: invokedynamic Z (Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: iload 0
      // 1c: if_icmpgt 2e
      // 1f: goto 26
      // 22: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 25: athrow
      // 26: aconst_null
      // 27: goto 44
      // 2a: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2d: athrow
      // 2e: aload 4
      // 30: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27700 ]
      // 33: lload 1
      // 34: invokedynamic Z (Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: iload 0
      // 3a: isub
      // 3b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27701 ]
      // 3e: lload 1
      // 3f: invokedynamic ¥ (IJJ)Ljava/lang/Integer; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: areturn
   }

   private static Integer _/* $VF was: 6*/(long param0, class_1923 param2, Integer param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/5W.b J
      // 03: lload 0
      // 04: lxor
      // 05: lstore 0
      // 06: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 09: astore 4
      // 0b: aload 3
      // 0c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27702 ]
      // 0f: lload 0
      // 10: invokedynamic Z (Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15: aload 4
      // 17: ifnonnull 41
      // 1a: bipush 1
      // 1b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27703 ]
      // 1e: lload 0
      // 1f: lcmp
      // 20: iflt 40
      // 23: if_icmpgt 35
      // 26: goto 2d
      // 29: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2c: athrow
      // 2d: aconst_null
      // 2e: goto 4a
      // 31: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 34: athrow
      // 35: aload 3
      // 36: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27704 ]
      // 39: lload 0
      // 3a: invokedynamic Z (Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: bipush 1
      // 40: isub
      // 41: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27705 ]
      // 44: lload 0
      // 45: invokedynamic ¥ (IJJ)Ljava/lang/Integer; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: areturn
   }

   private void _/* $VF was: 4*/(int param1, short param2, class_1923 param3, short param4, int param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: iload 1
      // 001: i2l
      // 002: bipush 32
      // 004: lshl
      // 005: iload 2
      // 006: i2l
      // 007: bipush 48
      // 009: lshl
      // 00a: bipush 32
      // 00c: lushr
      // 00d: lor
      // 00e: iload 4
      // 010: i2l
      // 011: bipush 48
      // 013: lshl
      // 014: bipush 48
      // 016: lushr
      // 017: lor
      // 018: getstatic dev/krypton/5W.b J
      // 01b: lxor
      // 01c: lstore 6
      // 01e: lload 6
      // 020: dup2
      // 021: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27706 ]
      // 024: lxor
      // 025: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27707 ]
      // 028: land
      // 029: lstore 8
      // 02b: dup2
      // 02c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27708 ]
      // 02f: lxor
      // 030: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27709 ]
      // 033: land
      // 034: lstore 10
      // 036: pop2
      // 037: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 03a: astore 12
      // 03c: aload 0
      // 03d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27710 ]
      // 040: lload 6
      // 042: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: aload 3
      // 048: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27711 ]
      // 04b: lload 6
      // 04d: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: aload 12
      // 054: ifnonnull 0a0
      // 057: pop
      // 058: iload 5
      // 05a: aload 0
      // 05b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27712 ]
      // 05e: lload 6
      // 060: invokedynamic ª (Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: if_icmpne 0cc
      // 068: goto 06f
      // 06b: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 06e: athrow
      // 06f: aload 0
      // 070: iload 2
      // 071: ifgt 0a4
      // 074: aload 12
      // 076: ifnonnull 0a4
      // 079: goto 080
      // 07c: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 07f: athrow
      // 080: lload 10
      // 082: bipush 1
      // 083: anewarray 135
      // 086: dup_x2
      // 087: dup_x2
      // 088: pop
      // 089: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 08c: bipush 0
      // 08d: swap
      // 08e: aastore
      // 08f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27713 ]
      // 092: lload 6
      // 094: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: goto 0a0
      // 09c: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 09f: athrow
      // 0a0: ifeq 0cc
      // 0a3: aload 0
      // 0a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27714 ]
      // 0a7: lload 6
      // 0a9: invokedynamic ª (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: iload 4
      // 0b0: iflt 0dc
      // 0b3: aload 12
      // 0b5: ifnonnull 0dc
      // 0b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27715 ]
      // 0bb: lload 6
      // 0bd: invokedynamic ª (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: ifnonnull 0d1
      // 0c5: goto 0cc
      // 0c8: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0cb: athrow
      // 0cc: return
      // 0cd: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d0: athrow
      // 0d1: aload 0
      // 0d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27716 ]
      // 0d5: lload 6
      // 0d7: invokedynamic ª (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27717 ]
      // 0df: lload 6
      // 0e1: invokedynamic ª (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: aload 3
      // 0e7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27718 ]
      // 0ea: lload 6
      // 0ec: invokedynamic ª (Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: aload 12
      // 0f3: ifnonnull 13a
      // 0f6: aload 3
      // 0f7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27719 ]
      // 0fa: lload 6
      // 0fc: invokedynamic ª (Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27720 ]
      // 104: lload 6
      // 106: invokedynamic Z (Ljava/lang/Object;IIJJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: ifne 11a
      // 10e: goto 115
      // 111: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 114: athrow
      // 115: return
      // 116: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 119: athrow
      // 11a: aload 0
      // 11b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27721 ]
      // 11e: lload 6
      // 120: invokedynamic ª (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27722 ]
      // 128: lload 6
      // 12a: invokedynamic ª (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12f: aload 3
      // 130: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27723 ]
      // 133: lload 6
      // 135: invokedynamic ª (Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: aload 3
      // 13b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27724 ]
      // 13e: lload 6
      // 140: invokedynamic ª (Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27725 ]
      // 148: lload 6
      // 14a: invokedynamic Z (Ljava/lang/Object;IIJJ)Lnet/minecraft/class_2818; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: astore 13
      // 151: aload 12
      // 153: ifnonnull 198
      // 156: aload 13
      // 158: ifnonnull 167
      // 15b: goto 162
      // 15e: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 161: athrow
      // 162: return
      // 163: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 166: athrow
      // 167: aload 0
      // 168: lload 8
      // 16a: aload 3
      // 16b: aload 13
      // 16d: iload 5
      // 16f: bipush 4
      // 170: anewarray 135
      // 173: dup_x1
      // 174: swap
      // 175: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 178: bipush 3
      // 179: swap
      // 17a: aastore
      // 17b: dup_x1
      // 17c: swap
      // 17d: bipush 2
      // 17e: swap
      // 17f: aastore
      // 180: dup_x1
      // 181: swap
      // 182: bipush 1
      // 183: swap
      // 184: aastore
      // 185: dup_x2
      // 186: dup_x2
      // 187: pop
      // 188: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 18b: bipush 0
      // 18c: swap
      // 18d: aastore
      // 18e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27726 ]
      // 191: lload 6
      // 193: invokedynamic Z (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 198: return
   }

   private static boolean _/* $VF was: 3*/(long param0, int param2, int param3, int param4, class_2338 param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/5W.b J
      // 03: lload 0
      // 04: lxor
      // 05: lstore 0
      // 06: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 09: astore 6
      // 0b: aload 5
      // 0d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27727 ]
      // 10: lload 0
      // 11: invokedynamic Z (Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16: aload 6
      // 18: ifnonnull 73
      // 1b: bipush 4
      // 1c: ishr
      // 1d: lload 0
      // 1e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27728 ]
      // 21: lcmp
      // 22: ifge 6c
      // 25: iload 2
      // 26: isub
      // 27: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27729 ]
      // 2a: lload 0
      // 2b: invokedynamic ¥ (IJJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: iload 3
      // 31: if_icmpgt 6b
      // 34: goto 3b
      // 37: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3a: athrow
      // 3b: aload 5
      // 3d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27730 ]
      // 40: lload 0
      // 41: invokedynamic Z (Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: bipush 4
      // 47: ishr
      // 48: aload 6
      // 4a: ifnonnull 73
      // 4d: goto 54
      // 50: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 53: athrow
      // 54: iload 4
      // 56: isub
      // 57: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27731 ]
      // 5a: lload 0
      // 5b: invokedynamic ¥ (IJJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: iload 3
      // 61: if_icmple 76
      // 64: goto 6b
      // 67: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6a: athrow
      // 6b: bipush 1
      // 6c: goto 73
      // 6f: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 72: athrow
      // 73: goto 77
      // 76: bipush 0
      // 77: ireturn
   }

   private static boolean _/* $VF was: 7*/(char param0, int param1, int param2, int param3, char param4, int param5, class_1923 param6) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: iload 0
      // 01: i2l
      // 02: bipush 48
      // 04: lshl
      // 05: iload 4
      // 07: i2l
      // 08: bipush 48
      // 0a: lshl
      // 0b: bipush 16
      // 0d: lushr
      // 0e: lor
      // 0f: iload 5
      // 11: i2l
      // 12: bipush 32
      // 14: lshl
      // 15: bipush 32
      // 17: lushr
      // 18: lor
      // 19: getstatic dev/krypton/5W.b J
      // 1c: lxor
      // 1d: lstore 7
      // 1f: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 22: astore 9
      // 24: aload 6
      // 26: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27732 ]
      // 29: lload 7
      // 2b: invokedynamic ª (Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: iload 1
      // 31: isub
      // 32: aload 9
      // 34: ifnonnull 87
      // 37: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27733 ]
      // 3a: lload 7
      // 3c: invokedynamic ¥ (IJJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: iload 0
      // 42: iflt 80
      // 45: iload 2
      // 46: if_icmpgt 7f
      // 49: goto 50
      // 4c: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4f: athrow
      // 50: aload 6
      // 52: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27734 ]
      // 55: lload 7
      // 57: invokedynamic ª (Ljava/lang/Object;JJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: iload 3
      // 5d: isub
      // 5e: aload 9
      // 60: ifnonnull 87
      // 63: goto 6a
      // 66: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 69: athrow
      // 6a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27735 ]
      // 6d: lload 7
      // 6f: invokedynamic ¥ (IJJ)I bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74: iload 2
      // 75: if_icmple 8a
      // 78: goto 7f
      // 7b: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7e: athrow
      // 7f: bipush 1
      // 80: goto 87
      // 83: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 86: athrow
      // 87: goto 8b
      // 8a: bipush 0
      // 8b: ireturn
   }

   private void _r/* $VF was: 8r*/(long var1) {
      var1 = b ^ var1;
      c<"ñ">(this, (boolean)a<"z">((int)Constants.ci<"c",3025>(), (long)Constants.cl<"c",27736>() ^ var1), (long)Constants.cl<"c",27737>(), var1);
   }

   private void _8/* $VF was: 88*/(long param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/5W.b J
      // 03: lload 1
      // 04: lxor
      // 05: lstore 1
      // 06: lload 1
      // 07: dup2
      // 08: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27738 ]
      // 0b: lxor
      // 0c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27739 ]
      // 0f: land
      // 10: lstore 3
      // 11: pop2
      // 12: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 15: astore 5
      // 17: aload 0
      // 18: aload 5
      // 1a: ifnonnull 42
      // 1d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27740 ]
      // 20: lload 1
      // 21: invokedynamic ª (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: lload 3
      // 27: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27741 ]
      // 2a: lload 1
      // 2b: invokedynamic Z (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: ifeq 58
      // 33: goto 3a
      // 36: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 39: athrow
      // 3a: aload 0
      // 3b: goto 42
      // 3e: invokestatic dev/krypton/5W.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 41: athrow
      // 42: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3026 ]
      // 45: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27742 ]
      // 48: lload 1
      // 49: lxor
      // 4a: invokedynamic z (IJ)I bsm=dev/krypton/5W.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27743 ]
      // 52: lload 1
      // 53: invokedynamic ñ (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: return
   }

   static {
      a.b804821ee8d998c32.a.init(5W.class, 79);
      long var14 = b ^ 34536499138293L;
      b();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var14 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var13 = var11.doFinal("ý\rNÞ\u0000\u009eÒ@ùõÉþ\u009eÆ\u0080m".getBytes("ISO-8859-1"));
      String var22 = a(var13).intern();
      int var10001 = -1;
      c = var22;
      i = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var14 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[27];
      int var3 = 0;
      String var4 = "©}Ú\u000bº¿bAµ¥n\u008cN£¯\u001d`ða@\u009flª«ìy\u0010@\u000b9Äà»ôªxs\u0005[E¹;\u0096x\u000f\u0017'\u0003*\u0097[¶\u0096·\u000b\r\u008d÷µ+\u009eóú°.\u0091ºc3®mïÞfZè£w%Ö¡`\u0004\u0097\u0003\u00ad³\u0095Ôä5ª\u000f\u0010n\u008eçSæj¡\u009b7)í\u008f$\u0012ÞÌôôÌí°\u0090\u0083ð\u0001\nsÒ\f¬ÿ»\u0088ºÙsò×¡Ê-ã\u0000\u0080½\u009f±%®C\u001fÄ#\u0095\u0007\u0004Þ\u000e&\u001f\u0093\u008fø\u0097¬2à®n_{Ý\u001a\u0011u\thîÜµ´F¿s\u0092RoZ§\u009a\u00023\t#³Ä\u0092áç\u001f\u0001¥¤\u0002\u0093õ";
      int var5 = "©}Ú\u000bº¿bAµ¥n\u008cN£¯\u001d`ða@\u009flª«ìy\u0010@\u000b9Äà»ôªxs\u0005[E¹;\u0096x\u000f\u0017'\u0003*\u0097[¶\u0096·\u000b\r\u008d÷µ+\u009eóú°.\u0091ºc3®mïÞfZè£w%Ö¡`\u0004\u0097\u0003\u00ad³\u0095Ôä5ª\u000f\u0010n\u008eçSæj¡\u009b7)í\u008f$\u0012ÞÌôôÌí°\u0090\u0083ð\u0001\nsÒ\f¬ÿ»\u0088ºÙsò×¡Ê-ã\u0000\u0080½\u009f±%®C\u001fÄ#\u0095\u0007\u0004Þ\u000e&\u001f\u0093\u008fø\u0097¬2à®n_{Ý\u001a\u0011u\thîÜµ´F¿s\u0092RoZ§\u009a\u00023\t#³Ä\u0092áç\u001f\u0001¥¤\u0002\u0093õ"
         .length();
      byte var2 = 0;

      label29:
      while (true) {
         var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var18 = var6;
         var10001 = var3++;
         long var24 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var27 = -1;

         while (true) {
            long var8 = var24;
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
            long var29 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var27) {
               case 0:
                  var18[var10001] = var29;
                  if (var2 >= var5) {
                     d = var6;
                     e = new Integer[27];
                     6e = a<"z">(15377, var14 ^ 6245609035349402121L);
                     6r = a<"z">(26847, var14 ^ 7934835653615908555L);
                     6G = a<"z">(15292, var14 ^ 9066531505715979680L);
                     6W = a<"z">(15292, var14 ^ 9066531505715979680L);
                     6R = c<"È">(-2371129036971273818L, var14).length;
                     6Q = c<"Z">(c<"È">(-2368469304803738551L, var14), -2368315358521944593L, var14);
                     5 = c<"Z">(c<"È">(-2361398295797019423L, var14), -2368315358521944593L, var14);
                     0 = c<"Z">(c<"È">(-2369789705353141940L, var14), -2368315358521944593L, var14);
                     return;
                  }
                  break;
               default:
                  var18[var10001] = var29;
                  if (var2 < var5) {
                     continue label29;
                  }

                  var4 = "\u0017nëõÖãÝ\u0096\fçâ\u0002[ØêO";
                  var5 = "\u0017nëõÖãÝ\u0096\fçâ\u0002[ØêO".length();
                  var2 = 0;
            }

            byte var21 = var2;
            var2 += 8;
            var7 = var4.substring(var21, var2).getBytes("ISO-8859-1");
            var18 = var6;
            var10001 = var3++;
            var24 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var27 = 0;
         }
      }
   }

   private static 2Q a(2Q var0) {
      return var0;
   }

   private static native String a(byte[] var0);

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",27744>()) ^ (int)Constants.ci<"c",3027>();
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
                  Cipher.getInstance((String)Constants.cs<"c",15813>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",15814>()),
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
            throw new RuntimeException((String)Constants.cs<"c",15815>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",3028>()) << 24
            | (var10[5] & (int)Constants.ci<"c",3029>()) << 16
            | (var10[6] & (int)Constants.ci<"c",3030>()) << 8
            | var10[7] & (int)Constants.ci<"c",3031>();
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
            (String)Constants.cs<"c",15816>() + (String)Constants.cs<"c",15817>() + var1 + (String)Constants.cs<"c",15818>() + var2.toString(), var5
         );
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (k[var4] != null) {
         return var4;
      } else {
         Object var5 = j[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 3;
               case 1 -> 51;
               case 2 -> 31;
               case 3 -> 17;
               case 4 -> 58;
               case 5 -> 19;
               case 6 -> 35;
               case 7 -> 38;
               case 8 -> 4;
               case 9 -> 49;
               case 10 -> 20;
               case 11 -> 6;
               case 12 -> 55;
               case 13 -> 28;
               case 14 -> 8;
               case 15 -> 53;
               case 16 -> 5;
               case 17 -> 57;
               case 18 -> 30;
               case 19 -> 21;
               case 20 -> 56;
               case 21 -> 13;
               case 22 -> 12;
               case 23 -> 11;
               case 24 -> 40;
               case 25 -> 14;
               case 26 -> 1;
               case 27 -> 63;
               case 28 -> 43;
               case 29 -> 44;
               case 30 -> 45;
               case 31 -> 59;
               case 32 -> 29;
               case 33 -> 54;
               case 34 -> 41;
               case 35 -> 48;
               case 36 -> 9;
               case 37 -> 15;
               case 38 -> 46;
               case 39 -> 7;
               case 40 -> 52;
               case 41 -> 32;
               case 42 -> 10;
               case 43 -> 2;
               case 44 -> 27;
               case 45 -> 25;
               case 46 -> 61;
               case 47 -> 47;
               case 48 -> 24;
               case 49 -> 60;
               case 50 -> 0;
               case 51 -> 36;
               case 52 -> 23;
               case 53 -> 50;
               case 54 -> 42;
               case 55 -> 18;
               case 56 -> 39;
               case 57 -> 34;
               case 58 -> 62;
               case 59 -> 37;
               case 60 -> 22;
               case 61 -> 26;
               case 62 -> 33;
               default -> 16;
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

            k[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      Object[] var10000 = j;
      j[0] = (String)Constants.cs<"c",15819>();
      var10000[1] = long.class;
      k[1] = (String)Constants.cs<"c",15820>();
      var10000[2] = boolean.class;
      k[2] = (String)Constants.cs<"c",15821>();
      var10000[3] = (String)Constants.cs<"c",15822>();
      var10000[4] = int.class;
      k[4] = (String)Constants.cs<"c",15823>();
      var10000[5] = (String)Constants.cs<"c",15824>();
      var10000[6] = (String)Constants.cs<"c",15825>();
      var10000[7] = (String)Constants.cs<"c",15826>();
      var10000[8] = (String)Constants.cs<"c",15827>();
      var10000[9] = (String)Constants.cs<"c",15828>();
      var10000[10] = (String)Constants.cs<"c",15829>();
      var10000[11] = (String)Constants.cs<"c",15830>();
      var10000[12] = (String)Constants.cs<"c",15831>();
      var10000[13] = (String)Constants.cs<"c",15832>();
      var10000[14] = (String)Constants.cs<"c",15833>();
      var10000[15] = (String)Constants.cs<"c",15834>();
      var10000[16] = (String)Constants.cs<"c",15835>();
      var10000[17] = (String)Constants.cs<"c",15836>();
      var10000[18] = (String)Constants.cs<"c",15837>();
      var10000[19] = (String)Constants.cs<"c",15838>();
      var10000[20] = (String)Constants.cs<"c",15839>();
      var10000[21] = (String)Constants.cs<"c",15840>();
      var10000[22] = (String)Constants.cs<"c",15841>();
      var10000[23] = (String)Constants.cs<"c",15842>();
      var10000[24] = (String)Constants.cs<"c",15843>();
      var10000[25] = (String)Constants.cs<"c",15844>();
      var10000[26] = (String)Constants.cs<"c",15845>();
      var10000[27] = void.class;
      k[27] = (String)Constants.cs<"c",15846>();
      var10000[28] = (String)Constants.cs<"c",15847>();
      var10000[29] = (String)Constants.cs<"c",15848>();
      var10000[30] = (String)Constants.cs<"c",15849>();
      var10000[31] = (String)Constants.cs<"c",15850>();
      var10000[32] = (String)Constants.cs<"c",15851>();
      var10000[33] = (String)Constants.cs<"c",15852>();
      var10000[34] = (String)Constants.cs<"c",15853>();
      var10000[35] = (String)Constants.cs<"c",15854>();
      var10000[36] = (String)Constants.cs<"c",15855>();
      var10000[37] = (String)Constants.cs<"c",15856>();
      var10000[38] = (String)Constants.cs<"c",15857>();
      var10000[39] = (String)Constants.cs<"c",15858>();
      var10000[40] = (String)Constants.cs<"c",15859>();
      var10000[41] = (String)Constants.cs<"c",15860>();
      var10000[42] = (String)Constants.cs<"c",15861>();
      var10000[43] = (String)Constants.cs<"c",15862>();
      var10000[44] = (String)Constants.cs<"c",15863>();
      var10000[45] = (String)Constants.cs<"c",15864>();
      var10000[46] = (String)Constants.cs<"c",15865>();
      var10000[47] = (String)Constants.cs<"c",15866>();
      var10000[48] = (String)Constants.cs<"c",15867>();
      var10000[49] = (String)Constants.cs<"c",15868>();
      var10000[50] = (String)Constants.cs<"c",15869>();
      var10000[51] = (String)Constants.cs<"c",15870>();
      var10000[52] = (String)Constants.cs<"c",15871>();
      var10000[53] = (String)Constants.cs<"c",15872>();
      var10000[54] = (String)Constants.cs<"c",15873>();
      var10000[55] = (String)Constants.cs<"c",15874>();
      var10000[56] = (String)Constants.cs<"c",15875>();
      var10000[57] = (String)Constants.cs<"c",15876>();
      var10000[58] = (String)Constants.cs<"c",15877>();
      var10000[59] = (String)Constants.cs<"c",15878>();
      var10000[60] = (String)Constants.cs<"c",15879>();
      var10000[61] = (String)Constants.cs<"c",15880>();
      var10000[62] = (String)Constants.cs<"c",15881>();
      var10000[63] = (String)Constants.cs<"c",15882>();
      var10000[64] = (String)Constants.cs<"c",15883>();
      var10000[65] = (String)Constants.cs<"c",15884>();
      var10000[66] = (String)Constants.cs<"c",15885>();
      var10000[67] = (String)Constants.cs<"c",15886>();
      var10000[68] = (String)Constants.cs<"c",15887>();
      var10000[69] = (String)Constants.cs<"c",15888>();
      var10000[70] = (String)Constants.cs<"c",15889>();
      var10000[71] = (String)Constants.cs<"c",15890>();
      var10000[72] = (String)Constants.cs<"c",15891>();
      var10000[73] = (String)Constants.cs<"c",15892>();
      var10000[74] = (String)Constants.cs<"c",15893>();
      var10000[75] = (String)Constants.cs<"c",15894>();
      var10000[76] = (String)Constants.cs<"c",15895>();
      var10000[77] = (String)Constants.cs<"c",15896>();
      var10000[78] = (String)Constants.cs<"c",15897>();
      var10000[79] = (String)Constants.cs<"c",15898>();
      var10000[80] = (String)Constants.cs<"c",15899>();
      var10000[81] = (String)Constants.cs<"c",15900>();
      var10000[82] = (String)Constants.cs<"c",15901>();
      var10000[83] = (String)Constants.cs<"c",15902>();
      var10000[84] = (String)Constants.cs<"c",15903>();
      var10000[85] = (String)Constants.cs<"c",15904>();
      var10000[86] = (String)Constants.cs<"c",15905>();
      var10000[87] = (String)Constants.cs<"c",15906>();
      var10000[88] = (String)Constants.cs<"c",15907>();
      var10000[89] = (String)Constants.cs<"c",15908>();
      var10000[90] = (String)Constants.cs<"c",15909>();
      var10000[91] = (String)Constants.cs<"c",15910>();
      var10000[92] = (String)Constants.cs<"c",15911>();
      var10000[93] = (String)Constants.cs<"c",15912>();
      var10000[94] = (String)Constants.cs<"c",15913>();
      var10000[95] = (String)Constants.cs<"c",15914>();
      var10000[96] = (String)Constants.cs<"c",15915>();
      var10000[97] = (String)Constants.cs<"c",15916>();
      var10000[98] = (String)Constants.cs<"c",15917>();
      var10000[99] = (String)Constants.cs<"c",15918>();
      var10000[100] = (String)Constants.cs<"c",15919>();
      var10000[101] = (String)Constants.cs<"c",15920>();
      var10000[102] = (String)Constants.cs<"c",15921>();
      var10000[103] = (String)Constants.cs<"c",15922>();
      var10000[104] = (String)Constants.cs<"c",15923>();
      var10000[105] = (String)Constants.cs<"c",15924>();
      var10000[106] = (String)Constants.cs<"c",15925>();
      var10000[107] = (String)Constants.cs<"c",15926>();
      var10000[108] = (String)Constants.cs<"c",15927>();
      var10000[109] = (String)Constants.cs<"c",15928>();
      var10000[110] = (String)Constants.cs<"c",15929>();
      var10000[111] = (String)Constants.cs<"c",15930>();
      var10000[112] = (String)Constants.cs<"c",15931>();
      var10000[113] = (String)Constants.cs<"c",15932>();
      var10000[114] = (String)Constants.cs<"c",15933>();
      var10000[115] = (String)Constants.cs<"c",15934>();
      var10000[116] = (String)Constants.cs<"c",15935>();
      var10000[117] = (String)Constants.cs<"c",15936>();
      var10000[118] = (String)Constants.cs<"c",15937>();
      var10000[119] = (String)Constants.cs<"c",15938>();
      var10000[120] = (String)Constants.cs<"c",15939>();
      var10000[121] = (String)Constants.cs<"c",15940>();
      var10000[122] = (String)Constants.cs<"c",15941>();
      var10000[123] = (String)Constants.cs<"c",15942>();
      var10000[124] = (String)Constants.cs<"c",15943>();
      var10000[125] = (String)Constants.cs<"c",15944>();
      var10000[126] = (String)Constants.cs<"c",15945>();
      var10000[127] = (String)Constants.cs<"c",15946>();
      var10000[128] = (String)Constants.cs<"c",15947>();
      var10000[129] = (String)Constants.cs<"c",15948>();
      var10000[130] = (String)Constants.cs<"c",15949>();
      var10000[131] = (String)Constants.cs<"c",15950>();
      var10000[132] = (String)Constants.cs<"c",15951>();
      var10000[133] = (String)Constants.cs<"c",15952>();
      var10000[134] = (String)Constants.cs<"c",15953>();
      var10000[135] = (String)Constants.cs<"c",15954>();
      var10000[136] = (String)Constants.cs<"c",15955>();
      var10000[137] = (String)Constants.cs<"c",15956>();
      var10000[138] = (String)Constants.cs<"c",15957>();
      var10000[139] = (String)Constants.cs<"c",15958>();
      var10000[140] = (String)Constants.cs<"c",15959>();
      var10000[141] = (String)Constants.cs<"c",15960>();
      var10000[142] = (String)Constants.cs<"c",15961>();
      var10000[143] = (String)Constants.cs<"c",15962>();
      var10000[144] = (String)Constants.cs<"c",15963>();
      var10000[145] = (String)Constants.cs<"c",15964>();
      var10000[146] = (String)Constants.cs<"c",15965>();
      var10000[147] = (String)Constants.cs<"c",15966>();
      var10000[148] = (String)Constants.cs<"c",15967>();
      var10000[149] = (String)Constants.cs<"c",15968>();
      var10000[150] = (String)Constants.cs<"c",15969>();
      var10000[151] = (String)Constants.cs<"c",15970>();
      var10000[152] = (String)Constants.cs<"c",15971>();
      var10000[153] = (String)Constants.cs<"c",15972>();
      var10000[154] = (String)Constants.cs<"c",15973>();
      var10000[155] = (String)Constants.cs<"c",15974>();
      var10000[156] = (String)Constants.cs<"c",15975>();
      var10000[157] = (String)Constants.cs<"c",15976>();
      var10000[158] = (String)Constants.cs<"c",15977>();
      var10000[159] = (String)Constants.cs<"c",15978>();
      var10000[160] = (String)Constants.cs<"c",15979>();
      var10000[161] = (String)Constants.cs<"c",15980>();
      var10000[162] = (String)Constants.cs<"c",15981>();
      var10000[163] = (String)Constants.cs<"c",15982>();
      var10000[164] = (String)Constants.cs<"c",15983>();
      var10000[165] = (String)Constants.cs<"c",15984>();
      var10000[166] = (String)Constants.cs<"c",15985>();
      var10000[167] = (String)Constants.cs<"c",15986>();
      var10000[168] = (String)Constants.cs<"c",15987>();
      var10000[169] = (String)Constants.cs<"c",15988>();
      var10000[170] = (String)Constants.cs<"c",15989>();
      var10000[171] = (String)Constants.cs<"c",15990>();
      var10000[172] = (String)Constants.cs<"c",15991>();
      var10000[173] = (String)Constants.cs<"c",15992>();
      var10000[174] = (String)Constants.cs<"c",15993>();
      var10000[175] = (String)Constants.cs<"c",15994>();
      var10000[176] = (String)Constants.cs<"c",15995>();
      var10000[177] = (String)Constants.cs<"c",15996>();
      var10000[178] = (String)Constants.cs<"c",15997>();
      var10000[179] = (String)Constants.cs<"c",15998>();
      var10000[180] = (String)Constants.cs<"c",15999>();
      var10000[181] = (String)Constants.cs<"c",16000>();
      var10000[182] = (String)Constants.cs<"c",16001>();
      var10000[183] = (String)Constants.cs<"c",16002>();
      var10000[184] = (String)Constants.cs<"c",16003>();
      var10000[185] = (String)Constants.cs<"c",16004>();
      var10000[186] = (String)Constants.cs<"c",16005>();
      var10000[187] = (String)Constants.cs<"c",16006>();
      var10000[188] = (String)Constants.cs<"c",16007>();
      var10000[189] = (String)Constants.cs<"c",16008>();
      var10000[190] = (String)Constants.cs<"c",16009>();
      var10000[191] = (String)Constants.cs<"c",16010>();
      var10000[192] = (String)Constants.cs<"c",16011>();
      var10000[193] = (String)Constants.cs<"c",16012>();
      var10000[194] = (String)Constants.cs<"c",16013>();
      var10000[195] = (String)Constants.cs<"c",16014>();
      var10000[196] = (String)Constants.cs<"c",16015>();
      var10000[197] = (String)Constants.cs<"c",16016>();
      var10000[198] = (String)Constants.cs<"c",16017>();
      var10000[199] = (String)Constants.cs<"c",16018>();
      var10000[200] = (String)Constants.cs<"c",16019>();
      var10000[201] = (String)Constants.cs<"c",16020>();
      var10000[202] = (String)Constants.cs<"c",16021>();
      var10000[203] = (String)Constants.cs<"c",16022>();
      var10000[204] = (String)Constants.cs<"c",16023>();
      var10000[205] = (String)Constants.cs<"c",16024>();
      var10000[206] = (String)Constants.cs<"c",16025>();
      var10000[207] = (String)Constants.cs<"c",16026>();
      var10000[208] = (String)Constants.cs<"c",16027>();
      var10000[209] = (String)Constants.cs<"c",16028>();
      var10000[210] = (String)Constants.cs<"c",16029>();
      var10000[211] = (String)Constants.cs<"c",16030>();
      var10000[212] = (String)Constants.cs<"c",16031>();
      var10000[213] = (String)Constants.cs<"c",16032>();
      var10000[214] = (String)Constants.cs<"c",16033>();
      var10000[215] = (String)Constants.cs<"c",16034>();
      var10000[216] = (String)Constants.cs<"c",16035>();
      var10000[217] = (String)Constants.cs<"c",16036>();
      var10000[218] = (String)Constants.cs<"c",16037>();
      var10000[219] = (String)Constants.cs<"c",16038>();
      var10000[220] = (String)Constants.cs<"c",16039>();
      var10000[221] = (String)Constants.cs<"c",16040>();
      var10000[222] = (String)Constants.cs<"c",16041>();
      var10000[223] = (String)Constants.cs<"c",16042>();
      var10000[224] = (String)Constants.cs<"c",16043>();
      var10000[225] = (String)Constants.cs<"c",16044>();
      var10000[226] = (String)Constants.cs<"c",16045>();
      var10000[227] = (String)Constants.cs<"c",16046>();
      var10000[228] = (String)Constants.cs<"c",16047>();
      var10000[229] = (String)Constants.cs<"c",16048>();
      var10000[230] = (String)Constants.cs<"c",16049>();
      var10000[231] = (String)Constants.cs<"c",16050>();
      var10000[232] = (String)Constants.cs<"c",16051>();
      var10000[233] = (String)Constants.cs<"c",16052>();
      var10000[234] = (String)Constants.cs<"c",16053>();
      var10000[235] = (String)Constants.cs<"c",16054>();
      var10000[236] = (String)Constants.cs<"c",16055>();
      var10000[237] = (String)Constants.cs<"c",16056>();
      var10000[238] = (String)Constants.cs<"c",16057>();
      var10000[239] = (String)Constants.cs<"c",16058>();
      var10000[240] = (String)Constants.cs<"c",16059>();
      var10000[241] = (String)Constants.cs<"c",16060>();
      var10000[242] = (String)Constants.cs<"c",16061>();
      var10000[243] = (String)Constants.cs<"c",16062>();
      var10000[244] = (String)Constants.cs<"c",16063>();
      var10000[245] = (String)Constants.cs<"c",16064>();
      var10000[246] = (String)Constants.cs<"c",16065>();
      var10000[247] = (String)Constants.cs<"c",16066>();
      var10000[248] = (String)Constants.cs<"c",16067>();
      var10000[249] = (String)Constants.cs<"c",16068>();
      var10000[250] = (String)Constants.cs<"c",16069>();
      var10000[251] = (String)Constants.cs<"c",16070>();
      var10000[252] = (String)Constants.cs<"c",16071>();
      var10000[253] = (String)Constants.cs<"c",16072>();
      var10000[254] = (String)Constants.cs<"c",16073>();
      var10000[(int)Constants.ci<"c",3032>()] = (String)Constants.cs<"c",16074>();
      var10000[(int)Constants.ci<"c",3033>()] = (String)Constants.cs<"c",16075>();
      var10000[(int)Constants.ci<"c",3034>()] = (String)Constants.cs<"c",16076>();
      var10000[(int)Constants.ci<"c",3035>()] = (String)Constants.cs<"c",16077>();
      var10000[(int)Constants.ci<"c",3036>()] = (String)Constants.cs<"c",16078>();
      var10000[(int)Constants.ci<"c",3037>()] = (String)Constants.cs<"c",16079>();
      var10000[(int)Constants.ci<"c",3038>()] = (String)Constants.cs<"c",16080>();
      var10000[(int)Constants.ci<"c",3039>()] = (String)Constants.cs<"c",16081>();
      var10000[(int)Constants.ci<"c",3040>()] = (String)Constants.cs<"c",16082>();
      var10000[(int)Constants.ci<"c",3041>()] = (String)Constants.cs<"c",16083>();
      var10000[(int)Constants.ci<"c",3042>()] = (String)Constants.cs<"c",16084>();
      var10000[(int)Constants.ci<"c",3043>()] = (String)Constants.cs<"c",16085>();
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = j[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4]);
            j[var4] = var5;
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = k[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               j[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     j[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",16086>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",16087>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",27745>(), 0L);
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = k[var4];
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
               j[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",16088>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",27746>(), 0L);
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
                     j[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",16089>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",16090>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",16091>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",27747>(), 0L);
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
         if (var8 != 170 && var8 != 241 && var8 != 200 && var8 != 225) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'Z') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 165) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 170) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 241) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 200) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",16092>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",16093>()))
            .append((String)Constants.cs<"c",16094>())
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
            (String)Constants.cs<"c",16095>() + (String)Constants.cs<"c",16096>() + var1 + (String)Constants.cs<"c",16097>() + var2.toString(), var5
         );
      }
   }
}
