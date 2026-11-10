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
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class 1X {
   private final 3_ 3;
   private final Consumer 5;
   private boolean 9;
   private boolean 6;
   private int 8;
   private static final long a = dev.krypton.d.a(5873660266722502991L, 4849172058222545979L, MethodHandles.lookup().lookupClass()).a(152078187419833L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;
   private static final Object[] h = new Object[66];
   private static final String[] i = new String[66];

   public _X/* $VF was: 1X*/(long var1, 2l var3, Consumer var4) {
      var1 = a ^ var1;
      long var5 = (var1 ^ (long)Constants.cl<"c",3022>()) & (long)Constants.cl<"c",3023>();
      long var7 = (var1 ^ (long)Constants.cl<"c",3024>()) & (long)Constants.cl<"c",3025>();
      long var10001 = (var1 ^ (long)Constants.cl<"c",3026>()) & (long)Constants.cl<"c",3027>();
      int var9 = (int)(var10001 >>> 48);
      int var10 = (int)(var10001 << 16 >>> 48);
      int var11 = (int)(var10001 << 32 >>> 32);
      super();
      this.3 = new 3_(
         (String)Constants.cs<"c",2490>(), (short)var9, (char)var10, b<"t">((int)Constants.ci<"c",368>(), (long)Constants.cl<"c",3028>() ^ var1), var11
      );
      c<"Õ">(this, (boolean)b<"t">((int)Constants.ci<"c",369>(), (long)Constants.cl<"c",3029>() ^ var1), (long)Constants.cl<"c",3030>(), var1);
      c<"Õ">(this, b<"t">((int)Constants.ci<"c",370>(), (long)Constants.cl<"c",3031>() ^ var1), (long)Constants.cl<"c",3032>(), var1);
      this.5 = var4;
      3_ var10000 = c<"Ñ">(this, (long)Constants.cl<"c",3033>(), var1);
      Object[] var10004 = new Object[]{null, var5};
      var10004[0] = false;
      c<"k">(var10000, var10004, (long)Constants.cl<"c",3034>(), var1);
      c<"k">(this, new Object[]{var7, var3}, (long)Constants.cl<"c",3035>(), var1);
   }

   public static String _/* $VF was: 4*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast dev/krypton/2l
      // 011: astore 1
      // 012: pop
      // 013: getstatic dev/krypton/1X.a J
      // 016: lload 2
      // 017: lxor
      // 018: lstore 2
      // 019: invokestatic dev/krypton/5M.7 ()Z
      // 01c: istore 4
      // 01e: aload 1
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3036 ]
      // 022: lload 2
      // 023: invokedynamic Ñ (Ljava/lang/Object;JJ)I bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 028: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 371 ]
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3037 ]
      // 02d: lload 2
      // 02e: lxor
      // 02f: invokedynamic t (IJ)I bsm=dev/krypton/1X.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: if_icmplt 09a
      // 037: sipush 217
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3038 ]
      // 03d: lload 2
      // 03e: lxor
      // 03f: invokedynamic x (IJ)Ljava/lang/String; bsm=dev/krypton/1X.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 044: bipush 3
      // 045: anewarray 4
      // 048: dup
      // 049: bipush 0
      // 04a: aload 1
      // 04b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3039 ]
      // 04e: lload 2
      // 04f: invokedynamic Ñ (Ljava/lang/Object;JJ)I bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3040 ]
      // 057: lload 2
      // 058: invokedynamic á (IJJ)Ljava/lang/Integer; bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: aastore
      // 05e: dup
      // 05f: bipush 1
      // 060: aload 1
      // 061: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3041 ]
      // 064: lload 2
      // 065: invokedynamic Ñ (Ljava/lang/Object;JJ)I bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3042 ]
      // 06d: lload 2
      // 06e: invokedynamic á (IJJ)Ljava/lang/Integer; bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: aastore
      // 074: dup
      // 075: bipush 2
      // 076: aload 1
      // 077: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3043 ]
      // 07a: lload 2
      // 07b: invokedynamic Ñ (Ljava/lang/Object;JJ)I bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3044 ]
      // 083: lload 2
      // 084: invokedynamic á (IJJ)Ljava/lang/Integer; bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: aastore
      // 08a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3045 ]
      // 08d: lload 2
      // 08e: invokedynamic á (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: goto 10b
      // 096: invokestatic dev/krypton/1X.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 099: athrow
      // 09a: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 372 ]
      // 09c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3046 ]
      // 09f: lload 2
      // 0a0: lxor
      // 0a1: invokedynamic x (IJ)Ljava/lang/String; bsm=dev/krypton/1X.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: bipush 4
      // 0a7: anewarray 4
      // 0aa: dup
      // 0ab: bipush 0
      // 0ac: aload 1
      // 0ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3047 ]
      // 0b0: lload 2
      // 0b1: invokedynamic Ñ (Ljava/lang/Object;JJ)I bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3048 ]
      // 0b9: lload 2
      // 0ba: invokedynamic á (IJJ)Ljava/lang/Integer; bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: aastore
      // 0c0: dup
      // 0c1: bipush 1
      // 0c2: aload 1
      // 0c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3049 ]
      // 0c6: lload 2
      // 0c7: invokedynamic Ñ (Ljava/lang/Object;JJ)I bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3050 ]
      // 0cf: lload 2
      // 0d0: invokedynamic á (IJJ)Ljava/lang/Integer; bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: aastore
      // 0d6: dup
      // 0d7: bipush 2
      // 0d8: aload 1
      // 0d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3051 ]
      // 0dc: lload 2
      // 0dd: invokedynamic Ñ (Ljava/lang/Object;JJ)I bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3052 ]
      // 0e5: lload 2
      // 0e6: invokedynamic á (IJJ)Ljava/lang/Integer; bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: aastore
      // 0ec: dup
      // 0ed: bipush 3
      // 0ee: aload 1
      // 0ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3053 ]
      // 0f2: lload 2
      // 0f3: invokedynamic Ñ (Ljava/lang/Object;JJ)I bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3054 ]
      // 0fb: lload 2
      // 0fc: invokedynamic á (IJJ)Ljava/lang/Integer; bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: aastore
      // 102: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3055 ]
      // 105: lload 2
      // 106: invokedynamic á (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: invokestatic dev/krypton/0Z.5 ()[Ljava/lang/String;
      // 10e: ifnonnull 129
      // 111: iload 4
      // 113: ifeq 125
      // 116: goto 11d
      // 119: invokestatic dev/krypton/1X.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 11c: athrow
      // 11d: bipush 0
      // 11e: goto 126
      // 121: invokestatic dev/krypton/1X.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 124: athrow
      // 125: bipush 1
      // 126: invokestatic dev/krypton/5M.8 (Z)V
      // 129: areturn
   }

   public String _/* $VF was: 5*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = (var2 ^ (long)Constants.cl<"c",3056>()) & (long)Constants.cl<"c",3057>();
      return c<"k">(c<"Ñ">(this, (long)Constants.cl<"c",3058>(), var2), new Object[]{var4}, (long)Constants.cl<"c",3059>(), var2);
   }

   public int _/* $VF was: 0*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = (var2 ^ (long)Constants.cl<"c",3060>()) & (long)Constants.cl<"c",3061>();
      long var6 = (var2 ^ (long)Constants.cl<"c",3062>()) & (long)Constants.cl<"c",3063>();
      return c<"á">(
         c<"k">(c<"Ñ">(this, (long)Constants.cl<"c",3064>(), var2), new Object[]{var4}, (long)Constants.cl<"c",3065>(), var2),
         c<"k">(
            c<"k">(c<"Ñ">(this, (long)Constants.cl<"c",3066>(), var2), new Object[]{var6}, (long)Constants.cl<"c",3067>(), var2),
            (long)Constants.cl<"c",3068>(),
            var2
         ),
         (long)Constants.cl<"c",3069>(),
         var2
      );
   }

   public boolean _/* $VF was: 4*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      return c<"Ñ">(this, (long)Constants.cl<"c",3070>(), var2);
   }

   public boolean _/* $VF was: 3*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      return c<"Ñ">(this, (long)Constants.cl<"c",3071>(), var2);
   }

   public void _/* $VF was: 7*/(Object[] var1) {
      int var2 = (Integer)var1[1];
      int var4 = (Integer)var1[2];
      int var3 = (Integer)var1[0];
      long var5 = ((long)var3 << 48 | (long)var2 << 32 >>> 16 | (long)var4 << 48 >>> 48) ^ a;
      long var7 = (var5 ^ (long)Constants.cl<"c",3072>()) & (long)Constants.cl<"c",3073>();
      long var9 = (var5 ^ (long)Constants.cl<"c",3074>()) & (long)Constants.cl<"c",3075>();
      long var11 = (var5 ^ (long)Constants.cl<"c",3076>()) & (long)Constants.cl<"c",3077>();
      c<"Õ">(this, (boolean)b<"t">((int)Constants.ci<"c",373>(), (long)Constants.cl<"c",3078>() ^ var5), (long)Constants.cl<"c",3079>(), var5);
      3_ var10000 = c<"Ñ">(this, (long)Constants.cl<"c",3080>(), var5);
      Object[] var10004 = new Object[]{null, var9};
      var10004[0] = true;
      c<"k">(var10000, var10004, (long)Constants.cl<"c",3081>(), var5);
      c<"k">(c<"Ñ">(this, (long)Constants.cl<"c",3082>(), var5), new Object[]{var11}, (long)Constants.cl<"c",3083>(), var5);
      c<"k">(c<"Ñ">(this, (long)Constants.cl<"c",3084>(), var5), new Object[]{var7}, (long)Constants.cl<"c",3085>(), var5);
   }

   public void _/* $VF was: 3*/(Object[] var1) {
      long var2 = (Long)var1[1];
      2l var4 = (2l)var1[0];
      var2 = a ^ var2;
      long var5 = (var2 ^ (long)Constants.cl<"c",3086>()) & (long)Constants.cl<"c",3087>();
      long var7 = (var2 ^ (long)Constants.cl<"c",3088>()) & (long)Constants.cl<"c",3089>();
      c<"Õ">(this, (boolean)b<"t">((int)Constants.ci<"c",374>(), (long)Constants.cl<"c",3090>() ^ var2), (long)Constants.cl<"c",3091>(), var2);
      3_ var10000 = c<"Ñ">(this, (long)Constants.cl<"c",3092>(), var2);
      Object[] var10004 = new Object[]{null, var5};
      var10004[0] = false;
      c<"k">(var10000, var10004, (long)Constants.cl<"c",3093>(), var2);
      c<"k">(this, new Object[]{var7, var4}, (long)Constants.cl<"c",3094>(), var2);
   }

   public void _/* $VF was: 6*/(Object[] param1) {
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
      // 0e: checkcast dev/krypton/2l
      // 11: astore 2
      // 12: pop
      // 13: getstatic dev/krypton/1X.a J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: lload 3
      // 1a: dup2
      // 1b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3095 ]
      // 1e: lxor
      // 1f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3096 ]
      // 22: land
      // 23: lstore 5
      // 25: pop2
      // 26: invokestatic dev/krypton/5M.4 ()Z
      // 29: istore 7
      // 2b: aload 0
      // 2c: iload 7
      // 2e: ifne 4c
      // 31: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3097 ]
      // 34: lload 3
      // 35: invokedynamic Ñ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: ifne 6a
      // 3d: goto 44
      // 40: invokestatic dev/krypton/1X.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 43: athrow
      // 44: aload 0
      // 45: goto 4c
      // 48: invokestatic dev/krypton/1X.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4b: athrow
      // 4c: lload 5
      // 4e: aload 2
      // 4f: bipush 2
      // 50: anewarray 4
      // 53: dup_x1
      // 54: swap
      // 55: bipush 1
      // 56: swap
      // 57: aastore
      // 58: dup_x2
      // 59: dup_x2
      // 5a: pop
      // 5b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5e: bipush 0
      // 5f: swap
      // 60: aastore
      // 61: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3098 ]
      // 64: lload 3
      // 65: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: return
   }

   private void _/* $VF was: 0*/(Object[] var1) {
      long var2 = (Long)var1[0];
      2l var4 = (2l)var1[1];
      var2 = a ^ var2;
      long var5 = (var2 ^ (long)Constants.cl<"c",3099>()) & (long)Constants.cl<"c",3100>();
      long var7 = (var2 ^ (long)Constants.cl<"c",3101>()) & (long)Constants.cl<"c",3102>();
      long var9 = (var2 ^ (long)Constants.cl<"c",3103>()) & (long)Constants.cl<"c",3104>();
      c<"Õ">(this, (boolean)b<"t">((int)Constants.ci<"c",375>(), (long)Constants.cl<"c",3105>() ^ var2), (long)Constants.cl<"c",3106>(), var2);
      c<"Õ">(this, c<"Ñ">(var4, (long)Constants.cl<"c",3107>(), var2), (long)Constants.cl<"c",3108>(), var2);
      c<"k">(
         c<"Ñ">(this, (long)Constants.cl<"c",3109>(), var2),
         new Object[]{var5, c<"á">(new Object[]{var4, var9}, (long)Constants.cl<"c",3110>(), var2)},
         (long)Constants.cl<"c",3111>(),
         var2
      );
      c<"k">(c<"Ñ">(this, (long)Constants.cl<"c",3112>(), var2), new Object[]{var7}, (long)Constants.cl<"c",3113>(), var2);
   }

   public boolean _/* $VF was: 5*/(Object[] param1) {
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
      // 00e: checkcast net/minecraft/class_11908
      // 011: astore 2
      // 012: pop
      // 013: getstatic dev/krypton/1X.a J
      // 016: lload 3
      // 017: lxor
      // 018: lstore 3
      // 019: lload 3
      // 01a: dup2
      // 01b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3114 ]
      // 01e: lxor
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3115 ]
      // 022: land
      // 023: lstore 5
      // 025: dup2
      // 026: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3116 ]
      // 029: lxor
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3117 ]
      // 02d: land
      // 02e: lstore 7
      // 030: pop2
      // 031: invokestatic dev/krypton/5M.4 ()Z
      // 034: istore 9
      // 036: aload 0
      // 037: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3118 ]
      // 03a: lload 3
      // 03b: invokedynamic Ñ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: iload 9
      // 042: ifne 05f
      // 045: ifne 055
      // 048: goto 04f
      // 04b: invokestatic dev/krypton/1X.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 04e: athrow
      // 04f: bipush 0
      // 050: ireturn
      // 051: invokestatic dev/krypton/1X.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 054: athrow
      // 055: aload 2
      // 056: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3119 ]
      // 059: lload 3
      // 05a: invokedynamic k (Ljava/lang/Object;JJ)I bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: istore 10
      // 061: iload 10
      // 063: iload 9
      // 065: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3120 ]
      // 068: lload 3
      // 069: lcmp
      // 06a: ifle 07d
      // 06d: ifne 0d9
      // 070: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 376 ]
      // 073: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3121 ]
      // 076: lload 3
      // 077: lxor
      // 078: invokedynamic t (IJ)I bsm=dev/krypton/1X.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: if_icmpeq 0d1
      // 080: goto 087
      // 083: invokestatic dev/krypton/1X.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 086: athrow
      // 087: iload 10
      // 089: iload 9
      // 08b: ifne 0d9
      // 08e: goto 095
      // 091: invokestatic dev/krypton/1X.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 094: athrow
      // 095: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 377 ]
      // 098: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3122 ]
      // 09b: lload 3
      // 09c: lxor
      // 09d: invokedynamic t (IJ)I bsm=dev/krypton/1X.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: if_icmpeq 0d1
      // 0a5: goto 0ac
      // 0a8: invokestatic dev/krypton/1X.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ab: athrow
      // 0ac: iload 10
      // 0ae: iload 9
      // 0b0: ifne 11d
      // 0b3: goto 0ba
      // 0b6: invokestatic dev/krypton/1X.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b9: athrow
      // 0ba: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 378 ]
      // 0bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3123 ]
      // 0c0: lload 3
      // 0c1: lxor
      // 0c2: invokedynamic t (IJ)I bsm=dev/krypton/1X.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: if_icmpne 0da
      // 0ca: goto 0d1
      // 0cd: invokestatic dev/krypton/1X.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d0: athrow
      // 0d1: bipush 0
      // 0d2: goto 0d9
      // 0d5: invokestatic dev/krypton/1X.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d8: athrow
      // 0d9: ireturn
      // 0da: aload 0
      // 0db: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3124 ]
      // 0de: lload 3
      // 0df: invokedynamic Ñ (Ljava/lang/Object;JJ)Ldev/krypton/3_; bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: lload 7
      // 0e6: aload 2
      // 0e7: bipush 2
      // 0e8: anewarray 4
      // 0eb: dup_x1
      // 0ec: swap
      // 0ed: bipush 1
      // 0ee: swap
      // 0ef: aastore
      // 0f0: dup_x2
      // 0f1: dup_x2
      // 0f2: pop
      // 0f3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f6: bipush 0
      // 0f7: swap
      // 0f8: aastore
      // 0f9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3125 ]
      // 0fc: lload 3
      // 0fd: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: pop
      // 103: aload 0
      // 104: lload 5
      // 106: bipush 1
      // 107: anewarray 4
      // 10a: dup_x2
      // 10b: dup_x2
      // 10c: pop
      // 10d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 110: bipush 0
      // 111: swap
      // 112: aastore
      // 113: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3126 ]
      // 116: lload 3
      // 117: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: bipush 1
      // 11d: ireturn
   }

   public boolean _/* $VF was: 7*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast net/minecraft/class_11905
      // 007: astore 2
      // 008: dup
      // 009: bipush 1
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 3
      // 012: pop
      // 013: getstatic dev/krypton/1X.a J
      // 016: lload 3
      // 017: lxor
      // 018: lstore 3
      // 019: lload 3
      // 01a: dup2
      // 01b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3127 ]
      // 01e: lxor
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3128 ]
      // 022: land
      // 023: dup2
      // 024: bipush 32
      // 026: lushr
      // 027: l2i
      // 028: istore 5
      // 02a: dup2
      // 02b: bipush 32
      // 02d: lshl
      // 02e: bipush 32
      // 030: lushr
      // 031: l2i
      // 032: istore 6
      // 034: pop2
      // 035: dup2
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3129 ]
      // 039: lxor
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3130 ]
      // 03d: land
      // 03e: lstore 7
      // 040: pop2
      // 041: invokestatic dev/krypton/5M.7 ()Z
      // 044: istore 9
      // 046: aload 0
      // 047: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3131 ]
      // 04a: lload 3
      // 04b: invokedynamic Ñ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: iload 9
      // 052: ifeq 060
      // 055: ifne 061
      // 058: goto 05f
      // 05b: invokestatic dev/krypton/1X.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 05e: athrow
      // 05f: bipush 0
      // 060: ireturn
      // 061: aload 2
      // 062: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3132 ]
      // 065: lload 3
      // 066: invokedynamic k (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: astore 10
      // 06d: aload 10
      // 06f: iload 9
      // 071: lload 3
      // 072: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3133 ]
      // 075: lcmp
      // 076: ifgt 098
      // 079: ifeq 097
      // 07c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3134 ]
      // 07f: lload 3
      // 080: invokedynamic k (Ljava/lang/Object;JJ)Z bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: ifeq 095
      // 088: goto 08f
      // 08b: invokestatic dev/krypton/1X.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 08e: athrow
      // 08f: bipush 1
      // 090: ireturn
      // 091: invokestatic dev/krypton/1X.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 094: athrow
      // 095: aload 10
      // 097: bipush 0
      // 098: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3135 ]
      // 09b: lload 3
      // 09c: invokedynamic k (Ljava/lang/Object;IJJ)C bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: istore 11
      // 0a3: iload 9
      // 0a5: lload 3
      // 0a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3136 ]
      // 0a9: lcmp
      // 0aa: ifgt 0b2
      // 0ad: ifeq 158
      // 0b0: iload 11
      // 0b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3137 ]
      // 0b5: lload 3
      // 0b6: lcmp
      // 0b7: ifle 13e
      // 0ba: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 379 ]
      // 0bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3138 ]
      // 0c0: lload 3
      // 0c1: lxor
      // 0c2: invokedynamic t (IJ)I bsm=dev/krypton/1X.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: if_icmpeq 10d
      // 0ca: goto 0d1
      // 0cd: invokestatic dev/krypton/1X.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d0: athrow
      // 0d1: iload 11
      // 0d3: iload 9
      // 0d5: ifeq 159
      // 0d8: goto 0df
      // 0db: invokestatic dev/krypton/1X.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0de: athrow
      // 0df: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 380 ]
      // 0e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3139 ]
      // 0e5: lload 3
      // 0e6: lxor
      // 0e7: invokedynamic t (IJ)I bsm=dev/krypton/1X.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3140 ]
      // 0ef: lload 3
      // 0f0: invokedynamic á (CIJJ)I bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: lload 3
      // 0f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3141 ]
      // 0f9: lcmp
      // 0fa: ifge 13e
      // 0fd: ifge 10d
      // 100: goto 107
      // 103: invokestatic dev/krypton/1X.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 106: athrow
      // 107: bipush 1
      // 108: ireturn
      // 109: invokestatic dev/krypton/1X.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 10c: athrow
      // 10d: aload 0
      // 10e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3142 ]
      // 111: lload 3
      // 112: invokedynamic Ñ (Ljava/lang/Object;JJ)Ldev/krypton/3_; bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: aload 2
      // 118: iload 5
      // 11a: iload 6
      // 11c: bipush 3
      // 11d: anewarray 4
      // 120: dup_x1
      // 121: swap
      // 122: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 125: bipush 2
      // 126: swap
      // 127: aastore
      // 128: dup_x1
      // 129: swap
      // 12a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 12d: bipush 1
      // 12e: swap
      // 12f: aastore
      // 130: dup_x1
      // 131: swap
      // 132: bipush 0
      // 133: swap
      // 134: aastore
      // 135: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3143 ]
      // 138: lload 3
      // 139: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: pop
      // 13f: aload 0
      // 140: lload 7
      // 142: bipush 1
      // 143: anewarray 4
      // 146: dup_x2
      // 147: dup_x2
      // 148: pop
      // 149: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 14c: bipush 0
      // 14d: swap
      // 14e: aastore
      // 14f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3144 ]
      // 152: lload 3
      // 153: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158: bipush 1
      // 159: ireturn
   }

   private void _/* $VF was: 5*/(Object[] param1) {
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
      // 0c: getstatic dev/krypton/1X.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3145 ]
      // 17: lxor
      // 18: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3146 ]
      // 1b: land
      // 1c: lstore 4
      // 1e: pop2
      // 1f: invokestatic dev/krypton/5M.4 ()Z
      // 22: istore 6
      // 24: aload 0
      // 25: lload 4
      // 27: bipush 1
      // 28: anewarray 4
      // 2b: dup_x2
      // 2c: dup_x2
      // 2d: pop
      // 2e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 31: bipush 0
      // 32: swap
      // 33: aastore
      // 34: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3147 ]
      // 37: lload 2
      // 38: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: astore 7
      // 3f: aload 0
      // 40: aload 7
      // 42: ifnull 4d
      // 45: bipush 1
      // 46: goto 4e
      // 49: invokestatic dev/krypton/1X.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4c: athrow
      // 4d: bipush 0
      // 4e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3148 ]
      // 51: lload 2
      // 52: invokedynamic Õ (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: iload 6
      // 59: ifne 97
      // 5c: aload 7
      // 5e: ifnonnull 6d
      // 61: goto 68
      // 64: invokestatic dev/krypton/1X.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 67: athrow
      // 68: return
      // 69: invokestatic dev/krypton/1X.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6c: athrow
      // 6d: aload 0
      // 6e: aload 7
      // 70: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3149 ]
      // 73: lload 2
      // 74: invokedynamic Ñ (Ljava/lang/Object;JJ)I bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3150 ]
      // 7c: lload 2
      // 7d: invokedynamic Õ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: aload 0
      // 83: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3151 ]
      // 86: lload 2
      // 87: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/util/function/Consumer; bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: aload 7
      // 8e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3152 ]
      // 91: lload 2
      // 92: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97: return
   }

   public 2l _/* $VF was: 9*/(Object[] param1) {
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
      // 00c: getstatic dev/krypton/1X.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3153 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3154 ]
      // 01b: land
      // 01c: lstore 4
      // 01e: dup2
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3155 ]
      // 022: lxor
      // 023: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3156 ]
      // 026: land
      // 027: lstore 6
      // 029: dup2
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3157 ]
      // 02d: lxor
      // 02e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3158 ]
      // 031: land
      // 032: lstore 8
      // 034: dup2
      // 035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3159 ]
      // 038: lxor
      // 039: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3160 ]
      // 03c: land
      // 03d: lstore 10
      // 03f: pop2
      // 040: invokestatic dev/krypton/5M.4 ()Z
      // 043: istore 12
      // 045: aload 0
      // 046: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3161 ]
      // 049: lload 2
      // 04a: invokedynamic Ñ (Ljava/lang/Object;JJ)Ldev/krypton/3_; bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: lload 6
      // 051: bipush 1
      // 052: anewarray 4
      // 055: dup_x2
      // 056: dup_x2
      // 057: pop
      // 058: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 05b: bipush 0
      // 05c: swap
      // 05d: aastore
      // 05e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3162 ]
      // 061: lload 2
      // 062: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3163 ]
      // 06a: lload 2
      // 06b: invokedynamic k (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: astore 13
      // 072: aload 13
      // 074: iload 12
      // 076: ifne 0b3
      // 079: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 2491 ]
      // 07c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3164 ]
      // 07f: lload 2
      // 080: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: ifeq 0aa
      // 088: goto 08f
      // 08b: invokestatic dev/krypton/1X.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 08e: athrow
      // 08f: aload 13
      // 091: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3165 ]
      // 094: lload 2
      // 095: lcmp
      // 096: ifle 0ac
      // 099: bipush 1
      // 09a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3166 ]
      // 09d: lload 2
      // 09e: invokedynamic k (Ljava/lang/Object;IJJ)Ljava/lang/String; bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: astore 13
      // 0a5: iload 12
      // 0a7: ifeq 133
      // 0aa: aload 13
      // 0ac: goto 0b3
      // 0af: invokestatic dev/krypton/1X.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b2: athrow
      // 0b3: iload 12
      // 0b5: lload 2
      // 0b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3167 ]
      // 0b9: lcmp
      // 0ba: ifgt 0c3
      // 0bd: ifne 131
      // 0c0: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 381 ]
      // 0c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3168 ]
      // 0c6: lload 2
      // 0c7: lcmp
      // 0c8: ifle 121
      // 0cb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3169 ]
      // 0ce: lload 2
      // 0cf: lxor
      // 0d0: invokedynamic x (IJ)Ljava/lang/String; bsm=dev/krypton/1X.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3170 ]
      // 0d8: lload 2
      // 0d9: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: ifne 11e
      // 0e1: goto 0e8
      // 0e4: invokestatic dev/krypton/1X.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0e7: athrow
      // 0e8: aload 13
      // 0ea: lload 2
      // 0eb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3171 ]
      // 0ee: lcmp
      // 0ef: ifge 135
      // 0f2: iload 12
      // 0f4: ifne 135
      // 0f7: goto 0fe
      // 0fa: invokestatic dev/krypton/1X.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0fd: athrow
      // 0fe: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 382 ]
      // 101: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3172 ]
      // 104: lload 2
      // 105: lxor
      // 106: invokedynamic x (IJ)Ljava/lang/String; bsm=dev/krypton/1X.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3173 ]
      // 10e: lload 2
      // 10f: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: ifeq 133
      // 117: goto 11e
      // 11a: invokestatic dev/krypton/1X.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 11d: athrow
      // 11e: aload 13
      // 120: bipush 2
      // 121: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3174 ]
      // 124: lload 2
      // 125: invokedynamic k (Ljava/lang/Object;IJJ)Ljava/lang/String; bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: goto 131
      // 12d: invokestatic dev/krypton/1X.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 130: athrow
      // 131: astore 13
      // 133: aload 13
      // 135: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3175 ]
      // 138: lload 2
      // 139: invokedynamic k (Ljava/lang/Object;JJ)Z bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: iload 12
      // 140: ifne 154
      // 143: ifeq 153
      // 146: goto 14d
      // 149: invokestatic dev/krypton/1X.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 14c: athrow
      // 14d: aconst_null
      // 14e: areturn
      // 14f: invokestatic dev/krypton/1X.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 152: athrow
      // 153: bipush 0
      // 154: istore 14
      // 156: iload 14
      // 158: aload 13
      // 15a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3176 ]
      // 15d: lload 2
      // 15e: invokedynamic k (Ljava/lang/Object;JJ)I bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: if_icmpge 1b6
      // 166: aload 13
      // 168: lload 2
      // 169: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3177 ]
      // 16c: lcmp
      // 16d: ifgt 1c0
      // 170: iload 12
      // 172: ifne 1c0
      // 175: iload 14
      // 177: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3178 ]
      // 17a: lload 2
      // 17b: invokedynamic k (Ljava/lang/Object;IJJ)C bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 180: lload 2
      // 181: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3179 ]
      // 184: lcmp
      // 185: ifgt 1b3
      // 188: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 383 ]
      // 18b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3180 ]
      // 18e: lload 2
      // 18f: lxor
      // 190: invokedynamic t (IJ)I bsm=dev/krypton/1X.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3181 ]
      // 198: lload 2
      // 199: invokedynamic á (CIJJ)I bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19e: ifge 1ae
      // 1a1: goto 1a8
      // 1a4: invokestatic dev/krypton/1X.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1a7: athrow
      // 1a8: aconst_null
      // 1a9: areturn
      // 1aa: invokestatic dev/krypton/1X.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1ad: athrow
      // 1ae: iinc 14 1
      // 1b1: iload 12
      // 1b3: ifeq 156
      // 1b6: lload 2
      // 1b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3182 ]
      // 1ba: lcmp
      // 1bb: ifge 2a8
      // 1be: aload 13
      // 1c0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3183 ]
      // 1c3: lload 2
      // 1c4: invokedynamic k (Ljava/lang/Object;JJ)I bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c9: lookupswitch 549 3 3 35 6 223 8 365
      // 1ec: new dev/krypton/2l
      // 1ef: dup
      // 1f0: lload 4
      // 1f2: aload 13
      // 1f4: bipush 0
      // 1f5: bipush 3
      // 1f6: anewarray 4
      // 1f9: dup_x1
      // 1fa: swap
      // 1fb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1fe: bipush 2
      // 1ff: swap
      // 200: aastore
      // 201: dup_x1
      // 202: swap
      // 203: bipush 1
      // 204: swap
      // 205: aastore
      // 206: dup_x2
      // 207: dup_x2
      // 208: pop
      // 209: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 20c: bipush 0
      // 20d: swap
      // 20e: aastore
      // 20f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3184 ]
      // 212: lload 2
      // 213: invokedynamic á (Ljava/lang/Object;JJ)I bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 218: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 384 ]
      // 21b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3185 ]
      // 21e: lload 2
      // 21f: lxor
      // 220: invokedynamic t (IJ)I bsm=dev/krypton/1X.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 225: imul
      // 226: lload 4
      // 228: aload 13
      // 22a: bipush 1
      // 22b: bipush 3
      // 22c: anewarray 4
      // 22f: dup_x1
      // 230: swap
      // 231: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 234: bipush 2
      // 235: swap
      // 236: aastore
      // 237: dup_x1
      // 238: swap
      // 239: bipush 1
      // 23a: swap
      // 23b: aastore
      // 23c: dup_x2
      // 23d: dup_x2
      // 23e: pop
      // 23f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 242: bipush 0
      // 243: swap
      // 244: aastore
      // 245: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3186 ]
      // 248: lload 2
      // 249: invokedynamic á (Ljava/lang/Object;JJ)I bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 385 ]
      // 251: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3187 ]
      // 254: lload 2
      // 255: lxor
      // 256: invokedynamic t (IJ)I bsm=dev/krypton/1X.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25b: imul
      // 25c: lload 4
      // 25e: aload 13
      // 260: bipush 2
      // 261: bipush 3
      // 262: anewarray 4
      // 265: dup_x1
      // 266: swap
      // 267: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 26a: bipush 2
      // 26b: swap
      // 26c: aastore
      // 26d: dup_x1
      // 26e: swap
      // 26f: bipush 1
      // 270: swap
      // 271: aastore
      // 272: dup_x2
      // 273: dup_x2
      // 274: pop
      // 275: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 278: bipush 0
      // 279: swap
      // 27a: aastore
      // 27b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3188 ]
      // 27e: lload 2
      // 27f: invokedynamic á (Ljava/lang/Object;JJ)I bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 284: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 386 ]
      // 287: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3189 ]
      // 28a: lload 2
      // 28b: lxor
      // 28c: invokedynamic t (IJ)I bsm=dev/krypton/1X.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 291: imul
      // 292: aload 0
      // 293: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3190 ]
      // 296: lload 2
      // 297: invokedynamic Ñ (Ljava/lang/Object;JJ)I bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29c: lload 10
      // 29e: invokespecial dev/krypton/2l.<init> (IIIIJ)V
      // 2a1: goto 3ef
      // 2a4: invokestatic dev/krypton/1X.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2a7: athrow
      // 2a8: new dev/krypton/2l
      // 2ab: dup
      // 2ac: lload 8
      // 2ae: aload 13
      // 2b0: bipush 0
      // 2b1: bipush 3
      // 2b2: anewarray 4
      // 2b5: dup_x1
      // 2b6: swap
      // 2b7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2ba: bipush 2
      // 2bb: swap
      // 2bc: aastore
      // 2bd: dup_x1
      // 2be: swap
      // 2bf: bipush 1
      // 2c0: swap
      // 2c1: aastore
      // 2c2: dup_x2
      // 2c3: dup_x2
      // 2c4: pop
      // 2c5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2c8: bipush 0
      // 2c9: swap
      // 2ca: aastore
      // 2cb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3191 ]
      // 2ce: lload 2
      // 2cf: invokedynamic á (Ljava/lang/Object;JJ)I bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d4: lload 8
      // 2d6: aload 13
      // 2d8: bipush 2
      // 2d9: bipush 3
      // 2da: anewarray 4
      // 2dd: dup_x1
      // 2de: swap
      // 2df: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2e2: bipush 2
      // 2e3: swap
      // 2e4: aastore
      // 2e5: dup_x1
      // 2e6: swap
      // 2e7: bipush 1
      // 2e8: swap
      // 2e9: aastore
      // 2ea: dup_x2
      // 2eb: dup_x2
      // 2ec: pop
      // 2ed: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2f0: bipush 0
      // 2f1: swap
      // 2f2: aastore
      // 2f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3192 ]
      // 2f6: lload 2
      // 2f7: invokedynamic á (Ljava/lang/Object;JJ)I bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fc: lload 8
      // 2fe: aload 13
      // 300: bipush 4
      // 301: bipush 3
      // 302: anewarray 4
      // 305: dup_x1
      // 306: swap
      // 307: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 30a: bipush 2
      // 30b: swap
      // 30c: aastore
      // 30d: dup_x1
      // 30e: swap
      // 30f: bipush 1
      // 310: swap
      // 311: aastore
      // 312: dup_x2
      // 313: dup_x2
      // 314: pop
      // 315: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 318: bipush 0
      // 319: swap
      // 31a: aastore
      // 31b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3193 ]
      // 31e: lload 2
      // 31f: invokedynamic á (Ljava/lang/Object;JJ)I bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 324: aload 0
      // 325: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3194 ]
      // 328: lload 2
      // 329: invokedynamic Ñ (Ljava/lang/Object;JJ)I bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32e: lload 10
      // 330: invokespecial dev/krypton/2l.<init> (IIIIJ)V
      // 333: goto 3ef
      // 336: new dev/krypton/2l
      // 339: dup
      // 33a: lload 8
      // 33c: aload 13
      // 33e: bipush 0
      // 33f: bipush 3
      // 340: anewarray 4
      // 343: dup_x1
      // 344: swap
      // 345: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 348: bipush 2
      // 349: swap
      // 34a: aastore
      // 34b: dup_x1
      // 34c: swap
      // 34d: bipush 1
      // 34e: swap
      // 34f: aastore
      // 350: dup_x2
      // 351: dup_x2
      // 352: pop
      // 353: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 356: bipush 0
      // 357: swap
      // 358: aastore
      // 359: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3195 ]
      // 35c: lload 2
      // 35d: invokedynamic á (Ljava/lang/Object;JJ)I bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 362: lload 8
      // 364: aload 13
      // 366: bipush 2
      // 367: bipush 3
      // 368: anewarray 4
      // 36b: dup_x1
      // 36c: swap
      // 36d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 370: bipush 2
      // 371: swap
      // 372: aastore
      // 373: dup_x1
      // 374: swap
      // 375: bipush 1
      // 376: swap
      // 377: aastore
      // 378: dup_x2
      // 379: dup_x2
      // 37a: pop
      // 37b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 37e: bipush 0
      // 37f: swap
      // 380: aastore
      // 381: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3196 ]
      // 384: lload 2
      // 385: invokedynamic á (Ljava/lang/Object;JJ)I bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38a: lload 8
      // 38c: aload 13
      // 38e: bipush 4
      // 38f: bipush 3
      // 390: anewarray 4
      // 393: dup_x1
      // 394: swap
      // 395: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 398: bipush 2
      // 399: swap
      // 39a: aastore
      // 39b: dup_x1
      // 39c: swap
      // 39d: bipush 1
      // 39e: swap
      // 39f: aastore
      // 3a0: dup_x2
      // 3a1: dup_x2
      // 3a2: pop
      // 3a3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3a6: bipush 0
      // 3a7: swap
      // 3a8: aastore
      // 3a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3197 ]
      // 3ac: lload 2
      // 3ad: invokedynamic á (Ljava/lang/Object;JJ)I bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b2: lload 8
      // 3b4: aload 13
      // 3b6: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 387 ]
      // 3b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3198 ]
      // 3bc: lload 2
      // 3bd: lxor
      // 3be: invokedynamic t (IJ)I bsm=dev/krypton/1X.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c3: bipush 3
      // 3c4: anewarray 4
      // 3c7: dup_x1
      // 3c8: swap
      // 3c9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3cc: bipush 2
      // 3cd: swap
      // 3ce: aastore
      // 3cf: dup_x1
      // 3d0: swap
      // 3d1: bipush 1
      // 3d2: swap
      // 3d3: aastore
      // 3d4: dup_x2
      // 3d5: dup_x2
      // 3d6: pop
      // 3d7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3da: bipush 0
      // 3db: swap
      // 3dc: aastore
      // 3dd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3199 ]
      // 3e0: lload 2
      // 3e1: invokedynamic á (Ljava/lang/Object;JJ)I bsm=dev/krypton/1X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e6: lload 10
      // 3e8: invokespecial dev/krypton/2l.<init> (IIIIJ)V
      // 3eb: goto 3ef
      // 3ee: aconst_null
      // 3ef: areturn
   }

   private static int _/* $VF was: 8*/(Object[] var0) {
      long var2 = (Long)var0[0];
      var2 = a ^ var2;
      return c<"á">(
         c<"k">((String)var0[1], (Integer)var0[2], (long)Constants.cl<"c",3200>(), var2),
         b<"t">((int)Constants.ci<"c",388>(), (long)Constants.cl<"c",3201>() ^ var2),
         (long)Constants.cl<"c",3202>(),
         var2
      );
   }

   private static int _/* $VF was: 2*/(Object[] var0) {
      String var4 = (String)var0[1];
      long var2 = (Long)var0[0];
      int var1 = (Integer)var0[2];
      var2 = a ^ var2;
      long var5 = (var2 ^ (long)Constants.cl<"c",3203>()) & (long)Constants.cl<"c",3204>();
      Object[] var10004 = new Object[]{null, var4, var1};
      var10004[0] = var5;
      int var10000 = c<"á">(var10004, (long)Constants.cl<"c",3205>(), var2) * b<"t">((int)Constants.ci<"c",389>(), (long)Constants.cl<"c",3206>() ^ var2);
      Object[] var10005 = new Object[]{null, var4, var1 + 1};
      var10005[0] = var5;
      return var10000 + c<"á">(var10005, (long)Constants.cl<"c",3207>(), var2);
   }

   static {
      a();
      long var11 = a ^ 107783111458470L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[4];
      int var18 = 0;
      String var17 = "¶øÍ.á\r?|ðæô5.Bf\u001b\u0018ÉbÁ$Q°ì©lÉ\u0090iY\u0001³ç9È\u008e-'\u001eµe";
      int var19 = "¶øÍ.á\r?|ðæô5.Bf\u001b\u0018ÉbÁ$Q°ì©lÉ\u0090iY\u0001³ç9È\u008e-'\u001eµe".length();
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
                     b = var20;
                     c = new String[4];
                     g = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[15];
                     int var3 = 0;
                     String var4 = "ZO\u0010(}Ä°O\u008c³\u0094\u0098÷úº\u0012³À\u0007f{/c\u009fKÁàcwñtV\u0094¼\u008eÖ/x~E\u001fÕ°\u0019<\u001b\u0014i7¤®\th\u0094}_¬¥ó\u001eç|'\"äà!þ\u00ad\u008c@Ä\\áIááKé\u0001ößx\u00059.®\u00901î\u0016û¦Mà4^\r~\u0001°²\u000bJ";
                     int var5 = "ZO\u0010(}Ä°O\u008c³\u0094\u0098÷úº\u0012³À\u0007f{/c\u009fKÁàcwñtV\u0094¼\u008eÖ/x~E\u001fÕ°\u0019<\u001b\u0014i7¤®\th\u0094}_¬¥ó\u001eç|'\"äà!þ\u00ad\u008c@Ä\\áIááKé\u0001ößx\u00059.®\u00901î\u0016û¦Mà4^\r~\u0001°²\u000bJ"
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
                                    e = var6;
                                    f = new Integer[15];
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "sÑ\u0006ØÙ¿\u0002ã]\u001eð\u0095ÿ¸ Ù";
                                 var5 = "sÑ\u0006ØÙ¿\u0002ã]\u001eð\u0095ÿ¸ Ù".length();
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

                  var17 = "\u0005\u008e\u0018G6Â¼.Ö JHZh§(0'jÏ\u0016<[Ý¬ºß \u0085§ï-\u0005\u001f.d\u0081Ge(È\u000b¯\u0095@\u0091rª{ä\u0097\u0095\u0015æ\u001eÂn\u0095\u0084Ø©·¨çW";
                  var19 = "\u0005\u008e\u0018G6Â¼.Ö JHZh§(0'jÏ\u0016<[Ý¬ºß \u0085§ï-\u0005\u001f.d\u0081Ge(È\u000b¯\u0095@\u0091rª{ä\u0097\u0095\u0015æ\u001eÂn\u0095\u0084Ø©·¨çW"
                     .length();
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
         if ((var5 = (int)Constants.ci<"c",390>() & var0[var4]) < 192) {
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
      int var5 = var0 ^ (int)(var1 & (long)Constants.cl<"c",3208>()) ^ (int)Constants.ci<"c",391>();
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])d.get(var3);
            if (var4 == null) {
               var4 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",2492>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",2493>()),
                  new IvParameterSpec(new byte[8])
               };
               d.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException((String)Constants.cs<"c",2494>(), var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = b[var5].getBytes((String)Constants.cs<"c",2495>());
         c[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return c[var5];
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
            (String)Constants.cs<"c",2496>() + (String)Constants.cs<"c",2497>() + var1 + (String)Constants.cs<"c",2498>() + var2.toString(), var5
         );
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",3209>()) ^ (int)Constants.ci<"c",392>();
      if (f[var3] == null) {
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
         long var5 = e[var3];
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
         Object[] var9 = (Object[])g.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",2499>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",2500>()),
                  new IvParameterSpec(new byte[8])
               };
               g.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException((String)Constants.cs<"c",2501>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",393>()) << 24
            | (var10[5] & (int)Constants.ci<"c",394>()) << 16
            | (var10[6] & (int)Constants.ci<"c",395>()) << 8
            | var10[7] & (int)Constants.ci<"c",396>();
         f[var3] = var15;
      }

      return f[var3];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException(
            (String)Constants.cs<"c",2502>() + (String)Constants.cs<"c",2503>() + var1 + (String)Constants.cs<"c",2504>() + var2.toString(), var5
         );
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      } else {
         Object var5 = h[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 14;
               case 1 -> 23;
               case 2 -> 59;
               case 3 -> 56;
               case 4 -> 50;
               case 5 -> 58;
               case 6 -> 32;
               case 7 -> 37;
               case 8 -> 4;
               case 9 -> 5;
               case 10 -> 44;
               case 11 -> 61;
               case 12 -> 35;
               case 13 -> 42;
               case 14 -> 11;
               case 15 -> 28;
               case 16 -> 46;
               case 17 -> 15;
               case 18 -> 19;
               case 19 -> 10;
               case 20 -> 1;
               case 21 -> 45;
               case 22 -> 8;
               case 23 -> 18;
               case 24 -> 12;
               case 25 -> 53;
               case 26 -> 16;
               case 27 -> 54;
               case 28 -> 34;
               case 29 -> 48;
               case 30 -> 40;
               case 31 -> 21;
               case 32 -> 0;
               case 33 -> 33;
               case 34 -> 25;
               case 35 -> 9;
               case 36 -> 29;
               case 37 -> 7;
               case 38 -> 27;
               case 39 -> 41;
               case 40 -> 63;
               case 41 -> 38;
               case 42 -> 36;
               case 43 -> 3;
               case 44 -> 49;
               case 45 -> 20;
               case 46 -> 62;
               case 47 -> 47;
               case 48 -> 39;
               case 49 -> 24;
               case 50 -> 43;
               case 51 -> 2;
               case 52 -> 26;
               case 53 -> 31;
               case 54 -> 55;
               case 55 -> 13;
               case 56 -> 22;
               case 57 -> 52;
               case 58 -> 17;
               case 59 -> 30;
               case 60 -> 57;
               case 61 -> 51;
               case 62 -> 60;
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

            i[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      Object[] var10000 = h;
      h[0] = (String)Constants.cs<"c",2505>();
      var10000[1] = (String)Constants.cs<"c",2506>();
      var10000[2] = (String)Constants.cs<"c",2507>();
      var10000[3] = (String)Constants.cs<"c",2508>();
      var10000[4] = int.class;
      i[4] = (String)Constants.cs<"c",2509>();
      var10000[5] = char.class;
      i[5] = (String)Constants.cs<"c",2510>();
      var10000[6] = (String)Constants.cs<"c",2511>();
      var10000[7] = (String)Constants.cs<"c",2512>();
      var10000[8] = void.class;
      i[8] = (String)Constants.cs<"c",2513>();
      var10000[9] = boolean.class;
      i[9] = (String)Constants.cs<"c",2514>();
      var10000[10] = (String)Constants.cs<"c",2515>();
      var10000[11] = (String)Constants.cs<"c",2516>();
      var10000[12] = (String)Constants.cs<"c",2517>();
      var10000[13] = (String)Constants.cs<"c",2518>();
      var10000[14] = (String)Constants.cs<"c",2519>();
      var10000[15] = (String)Constants.cs<"c",2520>();
      var10000[16] = (String)Constants.cs<"c",2521>();
      var10000[17] = (String)Constants.cs<"c",2522>();
      var10000[18] = (String)Constants.cs<"c",2523>();
      var10000[19] = (String)Constants.cs<"c",2524>();
      var10000[20] = (String)Constants.cs<"c",2525>();
      var10000[21] = (String)Constants.cs<"c",2526>();
      var10000[22] = (String)Constants.cs<"c",2527>();
      var10000[23] = (String)Constants.cs<"c",2528>();
      var10000[24] = (String)Constants.cs<"c",2529>();
      var10000[25] = (String)Constants.cs<"c",2530>();
      var10000[26] = (String)Constants.cs<"c",2531>();
      var10000[27] = (String)Constants.cs<"c",2532>();
      var10000[28] = (String)Constants.cs<"c",2533>();
      var10000[29] = (String)Constants.cs<"c",2534>();
      var10000[30] = (String)Constants.cs<"c",2535>();
      var10000[31] = (String)Constants.cs<"c",2536>();
      var10000[32] = (String)Constants.cs<"c",2537>();
      var10000[33] = (String)Constants.cs<"c",2538>();
      var10000[34] = (String)Constants.cs<"c",2539>();
      var10000[35] = (String)Constants.cs<"c",2540>();
      var10000[36] = (String)Constants.cs<"c",2541>();
      var10000[37] = (String)Constants.cs<"c",2542>();
      var10000[38] = (String)Constants.cs<"c",2543>();
      var10000[39] = (String)Constants.cs<"c",2544>();
      var10000[40] = (String)Constants.cs<"c",2545>();
      var10000[41] = (String)Constants.cs<"c",2546>();
      var10000[42] = (String)Constants.cs<"c",2547>();
      var10000[43] = (String)Constants.cs<"c",2548>();
      var10000[44] = (String)Constants.cs<"c",2549>();
      var10000[45] = (String)Constants.cs<"c",2550>();
      var10000[46] = (String)Constants.cs<"c",2551>();
      var10000[47] = (String)Constants.cs<"c",2552>();
      var10000[48] = (String)Constants.cs<"c",2553>();
      var10000[49] = (String)Constants.cs<"c",2554>();
      var10000[50] = (String)Constants.cs<"c",2555>();
      var10000[51] = (String)Constants.cs<"c",2556>();
      var10000[52] = (String)Constants.cs<"c",2557>();
      var10000[53] = (String)Constants.cs<"c",2558>();
      var10000[54] = (String)Constants.cs<"c",2559>();
      var10000[55] = (String)Constants.cs<"c",2560>();
      var10000[56] = (String)Constants.cs<"c",2561>();
      var10000[57] = (String)Constants.cs<"c",2562>();
      var10000[58] = (String)Constants.cs<"c",2563>();
      var10000[59] = (String)Constants.cs<"c",2564>();
      var10000[60] = (String)Constants.cs<"c",2565>();
      var10000[61] = (String)Constants.cs<"c",2566>();
      var10000[62] = (String)Constants.cs<"c",2567>();
      var10000[63] = (String)Constants.cs<"c",2568>();
      var10000[64] = (String)Constants.cs<"c",2569>();
      var10000[65] = (String)Constants.cs<"c",2570>();
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4]);
            h[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field b(Class var0, String var1, Class var2) {
      Field var3 = a(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = b(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field c(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               h[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     h[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",2571>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",2572>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",3210>(), 0L);
            }
         }
      }
   }

   private static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method b(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = a(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = b(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = b(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = a(var23, var10, var15, var13, var14);
            if (var26 != null) {
               h[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",2573>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",3211>(), 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = b(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     h[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",2574>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",2575>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",2576>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",3212>(), 0L);
            }
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 209 && var8 != 213 && var8 != 237 && var8 != 170) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'k') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 225) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 209) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 213) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 237) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",2577>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",2578>()))
            .append((String)Constants.cs<"c",2579>())
            .append(var15.toString());
         throw new RuntimeException(var13.toString());
      }
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException(
            (String)Constants.cs<"c",2580>() + (String)Constants.cs<"c",2581>() + var1 + (String)Constants.cs<"c",2582>() + var2.toString(), var5
         );
      }
   }
}
