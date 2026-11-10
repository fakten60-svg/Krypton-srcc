package dev.krypton;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import sun.misc.Unsafe;

public class 1m {
   private static final SecureRandom 5;
   private static final int 1;
   private static final long a = dev.krypton.d.a(-1683713265825648337L, 6242954432205066933L, MethodHandles.lookup().lookupClass()).a(16703836725225L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;
   private static final long[] h;
   private static final Long[] i;
   private static final Map j;
   private static final Object[] k = new Object[167];
   private static final String[] l = new String[167];

   private _m/* $VF was: 1m*/() {
   }

   public static void _/* $VF was: 7*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 1
      // 00b: pop
      // 00c: getstatic dev/krypton/1m.a J
      // 00f: lload 1
      // 010: lxor
      // 011: lstore 1
      // 012: lload 1
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3787 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3788 ]
      // 01b: land
      // 01c: lstore 3
      // 01d: dup2
      // 01e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3789 ]
      // 021: lxor
      // 022: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3790 ]
      // 025: land
      // 026: lstore 5
      // 028: pop2
      // 029: invokestatic dev/krypton/4H.2 ()[I
      // 02c: astore 7
      // 02e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3791 ]
      // 031: lload 1
      // 032: invokedynamic y (JJ)L9e; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 037: ifnull 059
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3792 ]
      // 03d: lload 1
      // 03e: invokedynamic y (JJ)Ljava/lang/String; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: aload 7
      // 045: ifnonnull 086
      // 048: goto 04f
      // 04b: invokestatic dev/krypton/1m.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 04e: athrow
      // 04f: ifnonnull 05a
      // 052: goto 059
      // 055: invokestatic dev/krypton/1m.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 058: athrow
      // 059: return
      // 05a: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 440 ]
      // 05c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3793 ]
      // 05f: lload 1
      // 060: lxor
      // 061: invokedynamic r (IJ)I bsm=dev/krypton/1m.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: lload 5
      // 068: bipush 2
      // 069: anewarray 4
      // 06c: dup_x2
      // 06d: dup_x2
      // 06e: pop
      // 06f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 072: bipush 1
      // 073: swap
      // 074: aastore
      // 075: dup_x1
      // 076: swap
      // 077: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 07a: bipush 0
      // 07b: swap
      // 07c: aastore
      // 07d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3794 ]
      // 080: lload 1
      // 081: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: astore 8
      // 088: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 441 ]
      // 08a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3795 ]
      // 08d: lload 1
      // 08e: lxor
      // 08f: invokedynamic r (IJ)I bsm=dev/krypton/1m.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: lload 5
      // 096: bipush 2
      // 097: anewarray 4
      // 09a: dup_x2
      // 09b: dup_x2
      // 09c: pop
      // 09d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a0: bipush 1
      // 0a1: swap
      // 0a2: aastore
      // 0a3: dup_x1
      // 0a4: swap
      // 0a5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0a8: bipush 0
      // 0a9: swap
      // 0aa: aastore
      // 0ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3796 ]
      // 0ae: lload 1
      // 0af: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: astore 9
      // 0b6: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 442 ]
      // 0b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3797 ]
      // 0bb: lload 1
      // 0bc: lxor
      // 0bd: invokedynamic r (IJ)I bsm=dev/krypton/1m.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: lload 5
      // 0c4: bipush 2
      // 0c5: anewarray 4
      // 0c8: dup_x2
      // 0c9: dup_x2
      // 0ca: pop
      // 0cb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ce: bipush 1
      // 0cf: swap
      // 0d0: aastore
      // 0d1: dup_x1
      // 0d2: swap
      // 0d3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0d6: bipush 0
      // 0d7: swap
      // 0d8: aastore
      // 0d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3798 ]
      // 0dc: lload 1
      // 0dd: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: astore 10
      // 0e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3799 ]
      // 0e7: lload 1
      // 0e8: invokedynamic y (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3800 ]
      // 0f0: lload 1
      // 0f1: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: astore 13
      // 0f8: new java/lang/StringBuilder
      // 0fb: dup
      // 0fc: invokespecial java/lang/StringBuilder.<init> ()V
      // 0ff: aload 13
      // 101: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3801 ]
      // 104: lload 1
      // 105: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3802 ]
      // 10d: lload 1
      // 10e: invokedynamic ù (Ljava/lang/Object;IJJ)Ljava/lang/StringBuilder; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: ldc c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 3136 ]
      // 115: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3803 ]
      // 118: lload 1
      // 119: invokedynamic ù (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: aload 13
      // 120: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3804 ]
      // 123: lload 1
      // 124: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3805 ]
      // 12c: lload 1
      // 12d: invokedynamic ù (Ljava/lang/Object;IJJ)Ljava/lang/StringBuilder; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 443 ]
      // 134: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3806 ]
      // 137: lload 1
      // 138: lxor
      // 139: invokedynamic m (IJ)Ljava/lang/String; bsm=dev/krypton/1m.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3807 ]
      // 141: lload 1
      // 142: invokedynamic ù (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: aload 13
      // 149: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3808 ]
      // 14c: lload 1
      // 14d: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3809 ]
      // 155: lload 1
      // 156: invokedynamic ù (Ljava/lang/Object;IJJ)Ljava/lang/StringBuilder; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3810 ]
      // 15e: lload 1
      // 15f: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: astore 11
      // 166: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3811 ]
      // 169: lload 1
      // 16a: invokedynamic q (JJ)J bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16f: lstore 14
      // 171: lload 14
      // 173: aload 7
      // 175: ifnonnull 18e
      // 178: lconst_0
      // 179: lcmp
      // 17a: ifne 18c
      // 17d: goto 184
      // 180: invokestatic dev/krypton/1m.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 183: athrow
      // 184: aconst_null
      // 185: goto 197
      // 188: invokestatic dev/krypton/1m.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 18b: athrow
      // 18c: lload 14
      // 18e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3812 ]
      // 191: lload 1
      // 192: invokedynamic q (JJJ)Lorg/lwjgl/glfw/GLFWVidMode; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197: astore 16
      // 199: aload 16
      // 19b: ifnonnull 1a7
      // 19e: ldc c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 3137 ]
      // 1a0: goto 209
      // 1a3: invokestatic dev/krypton/1m.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1a6: athrow
      // 1a7: new java/lang/StringBuilder
      // 1aa: dup
      // 1ab: invokespecial java/lang/StringBuilder.<init> ()V
      // 1ae: aload 16
      // 1b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3813 ]
      // 1b3: lload 1
      // 1b4: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3814 ]
      // 1bc: lload 1
      // 1bd: invokedynamic ù (Ljava/lang/Object;IJJ)Ljava/lang/StringBuilder; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c2: ldc c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 3138 ]
      // 1c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3815 ]
      // 1c7: lload 1
      // 1c8: invokedynamic ù (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cd: aload 16
      // 1cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3816 ]
      // 1d2: lload 1
      // 1d3: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3817 ]
      // 1db: lload 1
      // 1dc: invokedynamic ù (Ljava/lang/Object;IJJ)Ljava/lang/StringBuilder; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e1: ldc c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 3139 ]
      // 1e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3818 ]
      // 1e6: lload 1
      // 1e7: invokedynamic ù (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ec: aload 16
      // 1ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3819 ]
      // 1f1: lload 1
      // 1f2: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3820 ]
      // 1fa: lload 1
      // 1fb: invokedynamic ù (Ljava/lang/Object;IJJ)Ljava/lang/StringBuilder; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 200: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3821 ]
      // 203: lload 1
      // 204: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 209: astore 12
      // 20b: goto 211
      // 20e: astore 13
      // 210: return
      // 211: aload 8
      // 213: aload 9
      // 215: aload 10
      // 217: lload 3
      // 218: aload 11
      // 21a: aload 12
      // 21c: invokedynamic run (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, dev/krypton/1m.9 (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;)V, ()V ]
      // 221: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3822 ]
      // 224: lload 1
      // 225: invokedynamic q (Ljava/lang/Object;JJ)Ljava/util/concurrent/CompletableFuture; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22a: pop
      // 22b: return
   }

   private static void _/* $VF was: 8*/(Object[] var0) {
      String var4 = (String)var0[1];
      String var5 = (String)var0[3];
      long var2 = (Long)var0[5];
      String var1 = (String)var0[2];
      String var7 = (String)var0[4];
      String var6 = (String)var0[0];
      var2 = a ^ var2;
      long var8 = (var2 ^ (long)Constants.cl<"c",3823>()) & (long)Constants.cl<"c",3824>();
      long var10 = (var2 ^ (long)Constants.cl<"c",3825>()) & (long)Constants.cl<"c",3826>();
      long var12 = (var2 ^ (long)Constants.cl<"c",3827>()) & (long)Constants.cl<"c",3828>();
      long var14 = (var2 ^ (long)Constants.cl<"c",3829>()) & (long)Constants.cl<"c",3830>();
      long var16 = (var2 ^ (long)Constants.cl<"c",3831>()) & (long)Constants.cl<"c",3832>();
      long var18 = (var2 ^ (long)Constants.cl<"c",3833>()) & (long)Constants.cl<"c",3834>();
      long var20 = (var2 ^ (long)Constants.cl<"c",3835>()) & (long)Constants.cl<"c",3836>();
      long var10001 = (var2 ^ (long)Constants.cl<"c",3837>()) & (long)Constants.cl<"c",3838>();
      int var22 = (int)(var10001 >>> 32);
      int var23 = (int)(var10001 << 32 >>> 48);
      int var24 = (int)(var10001 << 48 >>> 48);
      long var25 = (var2 ^ (long)Constants.cl<"c",3839>()) & (long)Constants.cl<"c",3840>();
      long var27 = (var2 ^ (long)Constants.cl<"c",3841>()) & (long)Constants.cl<"c",3842>();
      long var29 = (var2 ^ (long)Constants.cl<"c",3843>()) & (long)Constants.cl<"c",3844>();
      long var31 = (var2 ^ (long)Constants.cl<"c",3845>()) & (long)Constants.cl<"c",3846>();
      long var33 = (var2 ^ (long)Constants.cl<"c",3847>()) & (long)Constants.cl<"c",3848>();
      long var35 = (var2 ^ (long)Constants.cl<"c",3849>()) & (long)Constants.cl<"c",3850>();
      long var37 = (var2 ^ (long)Constants.cl<"c",3851>()) & (long)Constants.cl<"c",3852>();
      int[] var39 = 4H.2();

      try {
         byte[][] var40 = new byte[b<"r">((int)Constants.ci<"c",444>(), (long)Constants.cl<"c",3853>() ^ var2)][];
         var40[0] = d<"q">(
            new Object[]{
               var16,
               d<"ù">(
                  d<"ù">(
                     d<"ù">(
                        d<"ù">(
                           new StringBuilder(),
                           d<"q">(
                              new Object[]{a<"m">((int)Constants.ci<"c",445>(), (long)Constants.cl<"c",3854>() ^ var2), var35},
                              (long)Constants.cl<"c",3855>(),
                              var2
                           ),
                           (long)Constants.cl<"c",3856>(),
                           var2
                        ),
                        (String)Constants.cs<"c",3140>(),
                        (long)Constants.cl<"c",3857>(),
                        var2
                     ),
                     d<"q">(
                        new Object[]{a<"m">((int)Constants.ci<"c",446>(), (long)Constants.cl<"c",3858>() ^ var2), var35}, (long)Constants.cl<"c",3859>(), var2
                     ),
                     (long)Constants.cl<"c",3860>(),
                     var2
                  ),
                  (long)Constants.cl<"c",3861>(),
                  var2
               )
            },
            (long)Constants.cl<"c",3862>(),
            var2
         );
         var40[1] = d<"q">(
            new Object[]{
               var16,
               d<"q">(new Object[]{a<"m">((int)Constants.ci<"c",447>(), (long)Constants.cl<"c",3863>() ^ var2), var35}, (long)Constants.cl<"c",3864>(), var2)
            },
            (long)Constants.cl<"c",3865>(),
            var2
         );
         var40[2] = d<"q">(new Object[]{var16, d<"q">(new Object[]{var12}, (long)Constants.cl<"c",3866>(), var2)}, (long)Constants.cl<"c",3867>(), var2);
         var40[3] = d<"q">(
            new Object[]{
               var16,
               d<"ù">(
                  d<"ù">(
                     d<"ù">(
                        new StringBuilder(),
                        d<"ù">(d<"q">((long)Constants.cl<"c",3868>(), var2), (long)Constants.cl<"c",3869>(), var2),
                        (long)Constants.cl<"c",3870>(),
                        var2
                     ),
                     (String)Constants.cs<"c",3141>(),
                     (long)Constants.cl<"c",3871>(),
                     var2
                  ),
                  (long)Constants.cl<"c",3872>(),
                  var2
               )
            },
            (long)Constants.cl<"c",3873>(),
            var2
         );
         Object[] var10006 = new Object[]{null, null, Integer.valueOf((char)var24)};
         var10006[1] = var23;
         var10006[0] = var22;
         long var10002 = d<"q">(var10006, (long)Constants.cl<"c",3874>(), var2);
         Object[] var10005 = new Object[]{null, var18};
         var10005[0] = var10002;
         var40[4] = d<"q">(new Object[]{var16, d<"q">(var10005, (long)Constants.cl<"c",3875>(), var2)}, (long)Constants.cl<"c",3876>(), var2);
         var40[5] = d<"q">(new Object[]{var16, var6}, (long)Constants.cl<"c",3877>(), var2);
         var40[b<"r">((int)Constants.ci<"c",448>(), (long)Constants.cl<"c",3878>() ^ var2)] = d<"q">(
            new Object[]{var16, var4}, (long)Constants.cl<"c",3879>(), var2
         );
         var40[b<"r">((int)Constants.ci<"c",449>(), (long)Constants.cl<"c",3880>() ^ var2)] = d<"q">(
            new Object[]{var16, var1}, (long)Constants.cl<"c",3881>(), var2
         );
         var40[b<"r">((int)Constants.ci<"c",450>(), (long)Constants.cl<"c",3882>() ^ var2)] = d<"q">(
            new Object[]{
               var16,
               d<"ù">(
                  d<"ù">(
                     d<"ù">(
                        d<"ù">(
                           d<"ù">(
                              new StringBuilder(),
                              d<"q">(
                                 new Object[]{a<"m">((int)Constants.ci<"c",451>(), (long)Constants.cl<"c",3883>() ^ var2), var35},
                                 (long)Constants.cl<"c",3884>(),
                                 var2
                              ),
                              (long)Constants.cl<"c",3885>(),
                              var2
                           ),
                           a<"m">((int)Constants.ci<"c",452>(), (long)Constants.cl<"c",3886>() ^ var2),
                           (long)Constants.cl<"c",3887>(),
                           var2
                        ),
                        d<"q">(
                           new Object[]{a<"m">((int)Constants.ci<"c",453>(), (long)Constants.cl<"c",3888>() ^ var2), var35},
                           (long)Constants.cl<"c",3889>(),
                           var2
                        ),
                        (long)Constants.cl<"c",3890>(),
                        var2
                     ),
                     (String)Constants.cs<"c",3142>(),
                     (long)Constants.cl<"c",3891>(),
                     var2
                  ),
                  (long)Constants.cl<"c",3892>(),
                  var2
               )
            },
            (long)Constants.cl<"c",3893>(),
            var2
         );
         int var57 = b<"r">((int)Constants.ci<"c",454>(), (long)Constants.cl<"c",3894>() ^ var2);
         var10002 = d<"ù">(d<"q">((long)Constants.cl<"c",3895>(), var2), (long)Constants.cl<"c",3896>(), var2);
         var10005 = new Object[]{null, var18};
         var10005[0] = var10002;
         var40[var57] = d<"q">(new Object[]{var16, d<"q">(var10005, (long)Constants.cl<"c",3897>(), var2)}, (long)Constants.cl<"c",3898>(), var2);
         var40[b<"r">((int)Constants.ci<"c",455>(), (long)Constants.cl<"c",3899>() ^ var2)] = d<"q">(
            new Object[]{var16, d<"q">(new Object[]{var25}, (long)Constants.cl<"c",3900>(), var2)}, (long)Constants.cl<"c",3901>(), var2
         );
         var40[b<"r">((int)Constants.ci<"c",456>(), (long)Constants.cl<"c",3902>() ^ var2)] = d<"q">(
            new Object[]{var16, d<"ù">(d<"ù">(1m.class, (long)Constants.cl<"c",3903>(), var2).getClass(), (long)Constants.cl<"c",3904>(), var2)},
            (long)Constants.cl<"c",3905>(),
            var2
         );
         var40[b<"r">((int)Constants.ci<"c",457>(), (long)Constants.cl<"c",3906>() ^ var2)] = d<"q">(
            new Object[]{var16, d<"q">(new Object[]{var10}, (long)Constants.cl<"c",3907>(), var2)}, (long)Constants.cl<"c",3908>(), var2
         );
         var40[b<"r">((int)Constants.ci<"c",458>(), (long)Constants.cl<"c",3909>() ^ var2)] = d<"q">(new Object[]{var29}, (long)Constants.cl<"c",3910>(), var2);
         var40[b<"r">((int)Constants.ci<"c",459>(), (long)Constants.cl<"c",3911>() ^ var2)] = d<"q">(
            new Object[]{var16, d<"q">(new Object[0], (long)Constants.cl<"c",3912>(), var2)}, (long)Constants.cl<"c",3913>(), var2
         );
         var40[b<"r">((int)Constants.ci<"c",460>(), (long)Constants.cl<"c",3914>() ^ var2)] = d<"q">(
            new Object[]{var16, d<"q">(new Object[]{var27}, (long)Constants.cl<"c",3915>(), var2)}, (long)Constants.cl<"c",3916>(), var2
         );
         var40[b<"r">((int)Constants.ci<"c",461>(), (long)Constants.cl<"c",3917>() ^ var2)] = d<"q">(
            new Object[]{
               var16,
               d<"ù">(
                  d<"ù">(
                     d<"ù">(
                        d<"ù">(
                           d<"ù">(
                              new StringBuilder(),
                              d<"q">(
                                 new Object[]{a<"m">((int)Constants.ci<"c",462>(), (long)Constants.cl<"c",3918>() ^ var2), var35},
                                 (long)Constants.cl<"c",3919>(),
                                 var2
                              ),
                              (long)Constants.cl<"c",3920>(),
                              var2
                           ),
                           (String)Constants.cs<"c",3143>(),
                           (long)Constants.cl<"c",3921>(),
                           var2
                        ),
                        d<"q">(
                           new Object[]{a<"m">((int)Constants.ci<"c",463>(), (long)Constants.cl<"c",3922>() ^ var2), var35},
                           (long)Constants.cl<"c",3923>(),
                           var2
                        ),
                        (long)Constants.cl<"c",3924>(),
                        var2
                     ),
                     (long)Constants.cl<"c",3925>(),
                     var2
                  ),
                  (long)Constants.cl<"c",3926>(),
                  var2
               )
            },
            (long)Constants.cl<"c",3927>(),
            var2
         );
         var40[b<"r">((int)Constants.ci<"c",464>(), (long)Constants.cl<"c",3928>() ^ var2)] = d<"q">(
            new Object[]{var16, d<"q">(new Object[]{var33}, (long)Constants.cl<"c",3929>(), var2)}, (long)Constants.cl<"c",3930>(), var2
         );
         var40[b<"r">((int)Constants.ci<"c",465>(), (long)Constants.cl<"c",3931>() ^ var2)] = d<"q">(
            new Object[]{var16, var5}, (long)Constants.cl<"c",3932>(), var2
         );
         var40[b<"r">((int)Constants.ci<"c",466>(), (long)Constants.cl<"c",3933>() ^ var2)] = d<"q">(
            new Object[]{var16, var7}, (long)Constants.cl<"c",3934>(), var2
         );
         byte[] var41 = new byte[b<"r">((int)Constants.ci<"c",467>(), (long)Constants.cl<"c",3935>() ^ var2)];
         d<"ù">(d<"y">((long)Constants.cl<"c",3936>(), var2), var41, (long)Constants.cl<"c",3937>(), var2);
         byte[] var42 = new byte[0];
         byte[][] var43 = var40;
         int var44 = var40.length;
         int var45 = 0;

         byte[] var10000;
         while (true) {
            if (var45 < var44) {
               var10000 = var43[var45];
               if (var39 != null) {
                  break;
               }

               byte[] var46 = var10000;
               var42 = d<"q">(new Object[]{new byte[][]{var42, var46}, var8}, (long)Constants.cl<"c",3938>(), var2);
               var45++;
               if (var39 == null) {
                  continue;
               }
            }

            if ((long)Constants.cl<"c",3939>() <= var2) {
               return;
            }

            var10000 = d<"q">(new Object[]{var42}, (long)Constants.cl<"c",3940>(), var2);
            break;
         }

         byte[] var51 = var10000;
         var44 = d<"ù">(d<"y">((long)Constants.cl<"c",3941>(), var2), var40.length, (long)Constants.cl<"c",3942>(), var2);
         byte[] var53 = d<"q">(
            new Object[]{d<"q">(new Object[]{new byte[][]{var41, var51, var40[var44]}, var8}, (long)Constants.cl<"c",3943>(), var2)},
            (long)Constants.cl<"c",3944>(),
            var2
         );
         byte[][] var54 = new byte[4 + var40.length][];
         var54[0] = d<"q">(new Object[]{var14, d<"y">((long)Constants.cl<"c",3945>(), var2)}, (long)Constants.cl<"c",3946>(), var2);
         var54[1] = d<"q">(new Object[]{var20, var41}, (long)Constants.cl<"c",3947>(), var2);
         var54[2] = new byte[]{(byte)var40.length};
         int var47 = 0;

         label44: {
            label43: {
               while (true) {
                  if (var47 < var40.length) {
                     try {
                        var10000 = (byte[])var54;
                        if ((long)Constants.cl<"c",3948>() <= var2) {
                           break label44;
                        }

                        var58 = 3 + var47;
                        var60 = var40;
                        if (var39 != null) {
                           break;
                        }

                        var54[var58] = d<"q">(new Object[]{var20, var40[var47]}, (long)Constants.cl<"c",3949>(), var2);
                        var47++;
                        if (var39 == null) {
                           continue;
                        }
                     } catch (Throwable var48) {
                        throw a(var48);
                     }

                     if (var2 >= (long)Constants.cl<"c",3950>()) {
                        break label43;
                     }
                  }

                  var10000 = (byte[])var54;
                  var58 = 3;
                  var60 = var40;
                  break;
               }

               var10000[var58 + var60.length] = (byte)d<"q">(new Object[]{var20, var53}, (long)Constants.cl<"c",3951>(), var2);
            }

            Object[] var10004 = new Object[]{null, b<"r">((int)Constants.ci<"c",468>(), (long)Constants.cl<"c",3952>() ^ var2), var54};
            var10000 = (byte[])var10004;
            var10004[0] = var31;
         }

         byte[] var55 = d<"q">(var10000, (long)Constants.cl<"c",3953>(), var2);
         d<"ù">(d<"y">((long)Constants.cl<"c",3954>(), var2), new Object[]{var55, var37}, (long)Constants.cl<"c",3955>(), var2);
      } catch (Throwable var49) {
      }
   }

   private static byte[] _/* $VF was: 7*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/String
      // 07: astore 3
      // 08: dup
      // 09: bipush 0
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 1
      // 12: pop
      // 13: getstatic dev/krypton/1m.a J
      // 16: lload 1
      // 17: lxor
      // 18: lstore 1
      // 19: invokestatic dev/krypton/4H.2 ()[I
      // 1c: astore 4
      // 1e: aload 3
      // 1f: aload 4
      // 21: ifnonnull 33
      // 24: ifnonnull 32
      // 27: goto 2e
      // 2a: invokestatic dev/krypton/1m.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 2d: athrow
      // 2e: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 3144 ]
      // 31: astore 3
      // 32: aload 3
      // 33: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3956 ]
      // 36: lload 1
      // 37: invokedynamic y (JJ)Ljava/nio/charset/Charset; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3957 ]
      // 3f: lload 1
      // 40: invokedynamic ù (Ljava/lang/Object;Ljava/lang/Object;JJ)[B bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: astore 5
      // 47: aload 5
      // 49: aload 4
      // 4b: ifnonnull 84
      // 4e: arraylength
      // 4f: lload 1
      // 50: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3958 ]
      // 53: lcmp
      // 54: ifge 82
      // 57: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 469 ]
      // 5a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3959 ]
      // 5d: lload 1
      // 5e: lxor
      // 5f: invokedynamic r (IJ)I bsm=dev/krypton/1m.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: if_icmpgt 75
      // 67: goto 6e
      // 6a: invokestatic dev/krypton/1m.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 6d: athrow
      // 6e: aload 5
      // 70: areturn
      // 71: invokestatic dev/krypton/1m.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 74: athrow
      // 75: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 470 ]
      // 78: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3960 ]
      // 7b: lload 1
      // 7c: lxor
      // 7d: invokedynamic r (IJ)I bsm=dev/krypton/1m.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: newarray 8
      // 84: astore 6
      // 86: aload 5
      // 88: bipush 0
      // 89: aload 6
      // 8b: bipush 0
      // 8c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 471 ]
      // 8f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3961 ]
      // 92: lload 1
      // 93: lxor
      // 94: invokedynamic r (IJ)I bsm=dev/krypton/1m.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3962 ]
      // 9c: lload 1
      // 9d: invokedynamic q (Ljava/lang/Object;ILjava/lang/Object;IIJJ)V bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a2: aload 6
      // a4: areturn
   }

   private static String _/* $VF was: 7*/(Object[] var0) {
      long var1 = (Long)var0[1];
      var1 = a ^ var1;
      int[] var4 = 4H.2();

      try {
         String var5 = d<"q">((String)var0[0], (long)Constants.cl<"c",3963>(), var1);

         try {
            if (var4 != null) {
               return var5;
            }

            if (var5 == null) {
               return (String)Constants.cs<"c",3145>();
            }
         } catch (Throwable var6) {
            throw a(var6);
         }

         return var5;
      } catch (Throwable var7) {
         return (String)Constants.cs<"c",3146>();
      }
   }

   private static String _/* $VF was: 4*/(Object[] param0) {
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
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 1
      // 0b: pop
      // 0c: getstatic dev/krypton/1m.a J
      // 0f: lload 1
      // 10: lxor
      // 11: lstore 1
      // 12: lload 1
      // 13: dup2
      // 14: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3964 ]
      // 17: lxor
      // 18: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3965 ]
      // 1b: land
      // 1c: lstore 3
      // 1d: pop2
      // 1e: invokestatic dev/krypton/4H.2 ()[I
      // 21: astore 5
      // 23: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 472 ]
      // 26: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3966 ]
      // 29: lload 1
      // 2a: lxor
      // 2b: invokedynamic m (IJ)Ljava/lang/String; bsm=dev/krypton/1m.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3967 ]
      // 33: lload 1
      // 34: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: astore 6
      // 3b: aload 6
      // 3d: aload 5
      // 3f: ifnonnull 4e
      // 42: ifnull 70
      // 45: goto 4c
      // 48: invokestatic dev/krypton/1m.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 4b: athrow
      // 4c: aload 6
      // 4e: aload 5
      // 50: ifnonnull 6f
      // 53: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3968 ]
      // 56: lload 1
      // 57: invokedynamic ù (Ljava/lang/Object;JJ)Z bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: ifne 70
      // 5f: goto 66
      // 62: invokestatic dev/krypton/1m.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 65: athrow
      // 66: aload 6
      // 68: goto 6f
      // 6b: invokestatic dev/krypton/1m.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 6e: athrow
      // 6f: areturn
      // 70: goto 75
      // 73: astore 6
      // 75: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 473 ]
      // 78: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3969 ]
      // 7b: lload 1
      // 7c: lxor
      // 7d: invokedynamic m (IJ)Ljava/lang/String; bsm=dev/krypton/1m.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: lload 3
      // 83: bipush 2
      // 84: anewarray 4
      // 87: dup_x2
      // 88: dup_x2
      // 89: pop
      // 8a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 8d: bipush 1
      // 8e: swap
      // 8f: aastore
      // 90: dup_x1
      // 91: swap
      // 92: bipush 0
      // 93: swap
      // 94: aastore
      // 95: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3970 ]
      // 98: lload 1
      // 99: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e: areturn
   }

   private static long _/* $VF was: 8*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 1
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast java/lang/Integer
      // 11: invokevirtual java/lang/Integer.intValue ()I
      // 14: istore 3
      // 15: dup
      // 16: bipush 2
      // 17: aaload
      // 18: checkcast java/lang/Integer
      // 1b: invokevirtual java/lang/Integer.intValue ()I
      // 1e: istore 2
      // 1f: pop
      // 20: iload 3
      // 21: i2l
      // 22: bipush 32
      // 24: lshl
      // 25: iload 1
      // 26: i2l
      // 27: bipush 48
      // 29: lshl
      // 2a: bipush 32
      // 2c: lushr
      // 2d: lor
      // 2e: iload 2
      // 2f: i2l
      // 30: bipush 48
      // 32: lshl
      // 33: bipush 48
      // 35: lushr
      // 36: lor
      // 37: getstatic dev/krypton/1m.a J
      // 3a: lxor
      // 3b: lstore 4
      // 3d: invokestatic dev/krypton/4H.2 ()[I
      // 40: astore 6
      // 42: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3971 ]
      // 45: lload 4
      // 47: invokedynamic q (JJ)Ljava/lang/management/OperatingSystemMXBean; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: astore 7
      // 4e: aload 7
      // 50: aload 6
      // 52: ifnonnull 6b
      // 55: instanceof com/sun/management/OperatingSystemMXBean
      // 58: ifeq 7d
      // 5b: goto 62
      // 5e: invokestatic dev/krypton/1m.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 61: athrow
      // 62: aload 7
      // 64: goto 6b
      // 67: invokestatic dev/krypton/1m.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 6a: athrow
      // 6b: checkcast com/sun/management/OperatingSystemMXBean
      // 6e: astore 8
      // 70: aload 8
      // 72: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3972 ]
      // 75: lload 4
      // 77: invokedynamic ù (Ljava/lang/Object;JJ)J bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: lreturn
      // 7d: goto 82
      // 80: astore 7
      // 82: lconst_0
      // 83: lreturn
   }

   private static String _/* $VF was: 1*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 3
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast java/lang/Long
      // 11: invokevirtual java/lang/Long.longValue ()J
      // 14: lstore 1
      // 15: pop
      // 16: getstatic dev/krypton/1m.a J
      // 19: lload 3
      // 1a: lxor
      // 1b: lstore 3
      // 1c: invokestatic dev/krypton/4H.2 ()[I
      // 1f: astore 5
      // 21: lload 1
      // 22: aload 5
      // 24: ifnonnull 60
      // 27: lconst_0
      // 28: lload 3
      // 29: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3973 ]
      // 2c: lcmp
      // 2d: ifgt 5f
      // 30: lcmp
      // 31: ifgt 43
      // 34: goto 3b
      // 37: invokestatic dev/krypton/1m.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 3a: athrow
      // 3b: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 3147 ]
      // 3e: areturn
      // 3f: invokestatic dev/krypton/1m.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 42: athrow
      // 43: lload 1
      // 44: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 474 ]
      // 47: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3974 ]
      // 4a: lload 3
      // 4b: lxor
      // 4c: invokedynamic o (IJ)J bsm=dev/krypton/1m.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: lmul
      // 52: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 475 ]
      // 55: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3975 ]
      // 58: lload 3
      // 59: lxor
      // 5a: invokedynamic o (IJ)J bsm=dev/krypton/1m.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: ldiv
      // 60: lstore 6
      // 62: new java/lang/StringBuilder
      // 65: dup
      // 66: invokespecial java/lang/StringBuilder.<init> ()V
      // 69: lload 6
      // 6b: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 476 ]
      // 6e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3976 ]
      // 71: lload 3
      // 72: lxor
      // 73: invokedynamic o (IJ)J bsm=dev/krypton/1m.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: ldiv
      // 79: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3977 ]
      // 7c: lload 3
      // 7d: invokedynamic ù (Ljava/lang/Object;JJJ)Ljava/lang/StringBuilder; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 3148 ]
      // 85: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3978 ]
      // 88: lload 3
      // 89: invokedynamic ù (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: lload 6
      // 90: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 477 ]
      // 93: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3979 ]
      // 96: lload 3
      // 97: lxor
      // 98: invokedynamic o (IJ)J bsm=dev/krypton/1m.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d: lrem
      // 9e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3980 ]
      // a1: lload 3
      // a2: invokedynamic ù (Ljava/lang/Object;JJJ)Ljava/lang/StringBuilder; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 478 ]
      // aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3981 ]
      // ad: lload 3
      // ae: lxor
      // af: invokedynamic m (IJ)Ljava/lang/String; bsm=dev/krypton/1m.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3982 ]
      // b7: lload 3
      // b8: invokedynamic ù (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3983 ]
      // c0: lload 3
      // c1: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c6: areturn
   }

   private static String _/* $VF was: 8*/(Object[] var0) {
      long var1 = (Long)var0[1];
      var1 = a ^ var1;
      int[] var4 = 4H.2();

      try {
         String var5 = d<"q">((Integer)var0[0], (long)Constants.cl<"c",3984>(), var1);

         try {
            if (var4 != null) {
               return var5;
            }

            if (var5 == null) {
               return (String)Constants.cs<"c",3149>();
            }
         } catch (Throwable var6) {
            throw a(var6);
         }

         return var5;
      } catch (Throwable var7) {
         return (String)Constants.cs<"c",3150>();
      }
   }

   private static String _/* $VF was: 3*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 1
      // 00b: pop
      // 00c: getstatic dev/krypton/1m.a J
      // 00f: lload 1
      // 010: lxor
      // 011: lstore 1
      // 012: lload 1
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3985 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3986 ]
      // 01b: land
      // 01c: lstore 3
      // 01d: pop2
      // 01e: invokestatic dev/krypton/4H.2 ()[I
      // 021: astore 5
      // 023: lload 3
      // 024: bipush 1
      // 025: anewarray 4
      // 028: dup_x2
      // 029: dup_x2
      // 02a: pop
      // 02b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 02e: bipush 0
      // 02f: swap
      // 030: aastore
      // 031: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3987 ]
      // 034: lload 1
      // 035: invokedynamic q (Ljava/lang/Object;JJ)Lsun/misc/Unsafe; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: astore 6
      // 03c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3988 ]
      // 03f: lload 1
      // 040: invokedynamic q (JJ)Ljava/lang/management/RuntimeMXBean; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: astore 7
      // 047: aload 7
      // 049: invokeinterface java/lang/management/RuntimeMXBean.getClass ()Ljava/lang/Class; 1
      // 04e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 479 ]
      // 051: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3989 ]
      // 054: lload 1
      // 055: lxor
      // 056: invokedynamic m (IJ)Ljava/lang/String; bsm=dev/krypton/1m.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3990 ]
      // 05e: lload 1
      // 05f: invokedynamic ù (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/reflect/Field; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: astore 8
      // 066: aload 6
      // 068: aload 8
      // 06a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 480 ]
      // 06d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3991 ]
      // 070: lload 1
      // 071: lxor
      // 072: invokedynamic o (IJ)J bsm=dev/krypton/1m.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: bipush 1
      // 078: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3992 ]
      // 07b: lload 1
      // 07c: invokedynamic ù (Ljava/lang/Object;Ljava/lang/Object;JZJJ)V bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: aload 8
      // 083: aload 7
      // 085: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3993 ]
      // 088: lload 1
      // 089: invokedynamic ù (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: astore 9
      // 090: aload 9
      // 092: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 095: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 481 ]
      // 098: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3994 ]
      // 09b: lload 1
      // 09c: lxor
      // 09d: invokedynamic m (IJ)Ljava/lang/String; bsm=dev/krypton/1m.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: bipush 0
      // 0a3: anewarray 795
      // 0a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3995 ]
      // 0a9: lload 1
      // 0aa: invokedynamic ù (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/reflect/Method; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: astore 10
      // 0b1: aload 6
      // 0b3: aload 10
      // 0b5: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 482 ]
      // 0b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3996 ]
      // 0bb: lload 1
      // 0bc: lxor
      // 0bd: invokedynamic o (IJ)J bsm=dev/krypton/1m.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: bipush 1
      // 0c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3997 ]
      // 0c6: lload 1
      // 0c7: invokedynamic ù (Ljava/lang/Object;Ljava/lang/Object;JZJJ)V bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: aload 10
      // 0ce: aload 9
      // 0d0: bipush 0
      // 0d1: anewarray 4
      // 0d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3998 ]
      // 0d7: lload 1
      // 0d8: invokedynamic ù (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: checkcast java/util/List
      // 0e0: astore 11
      // 0e2: new java/lang/StringBuilder
      // 0e5: dup
      // 0e6: invokespecial java/lang/StringBuilder.<init> ()V
      // 0e9: astore 12
      // 0eb: aload 11
      // 0ed: aload 5
      // 0ef: ifnonnull 0fe
      // 0f2: ifnull 189
      // 0f5: goto 0fc
      // 0f8: invokestatic dev/krypton/1m.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0fb: athrow
      // 0fc: aload 11
      // 0fe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3999 ]
      // 101: lload 1
      // 102: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: astore 13
      // 109: aload 13
      // 10b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4000 ]
      // 10e: lload 1
      // 10f: invokedynamic ù (Ljava/lang/Object;JJ)Z bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: ifeq 189
      // 117: aload 13
      // 119: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4001 ]
      // 11c: lload 1
      // 11d: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: checkcast java/lang/String
      // 125: aload 5
      // 127: ifnonnull 19c
      // 12a: astore 14
      // 12c: aload 5
      // 12e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4002 ]
      // 131: lload 1
      // 132: lcmp
      // 133: ifle 186
      // 136: ifnonnull 184
      // 139: aload 12
      // 13b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4003 ]
      // 13e: lload 1
      // 13f: lcmp
      // 140: ifle 183
      // 143: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4004 ]
      // 146: lload 1
      // 147: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: ifle 176
      // 14f: goto 156
      // 152: invokestatic dev/krypton/1m.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 155: athrow
      // 156: aload 12
      // 158: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 483 ]
      // 15b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4005 ]
      // 15e: lload 1
      // 15f: lxor
      // 160: invokedynamic r (IJ)I bsm=dev/krypton/1m.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4006 ]
      // 168: lload 1
      // 169: invokedynamic ù (Ljava/lang/Object;CJJ)Ljava/lang/StringBuilder; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e: pop
      // 16f: goto 176
      // 172: invokestatic dev/krypton/1m.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 175: athrow
      // 176: aload 12
      // 178: aload 14
      // 17a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4007 ]
      // 17d: lload 1
      // 17e: invokedynamic ù (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 183: pop
      // 184: aload 5
      // 186: ifnull 109
      // 189: aload 12
      // 18b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4008 ]
      // 18e: lload 1
      // 18f: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: lload 1
      // 195: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4009 ]
      // 198: lcmp
      // 199: ifgt 19c
      // 19c: areturn
      // 19d: astore 6
      // 19f: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 3151 ]
      // 1a2: areturn
   }

   private static Unsafe _/* $VF was: 0*/(Object[] var0) throws Exception {
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      Field var3 = d<"ù">(Unsafe.class, a<"m">((int)Constants.ci<"c",484>(), (long)Constants.cl<"c",4010>() ^ var1), (long)Constants.cl<"c",4011>(), var1);
      d<"ù">(var3, true, (long)Constants.cl<"c",4012>(), var1);
      return (Unsafe)d<"ù">(var3, null, (long)Constants.cl<"c",4013>(), var1);
   }

   private static String _/* $VF was: 6*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 1
      // 00b: pop
      // 00c: getstatic dev/krypton/1m.a J
      // 00f: lload 1
      // 010: lxor
      // 011: lstore 1
      // 012: invokestatic dev/krypton/4H.2 ()[I
      // 015: astore 3
      // 016: new java/lang/StringBuilder
      // 019: dup
      // 01a: invokespecial java/lang/StringBuilder.<init> ()V
      // 01d: astore 4
      // 01f: bipush 0
      // 020: istore 5
      // 022: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4014 ]
      // 025: lload 1
      // 026: invokedynamic q (JJ)Lnet/fabricmc/loader/api/FabricLoader; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4015 ]
      // 02e: lload 1
      // 02f: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/util/Collection; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4016 ]
      // 037: lload 1
      // 038: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: astore 6
      // 03f: aload 6
      // 041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4017 ]
      // 044: lload 1
      // 045: invokedynamic ù (Ljava/lang/Object;JJ)Z bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: ifeq 18f
      // 04d: aload 6
      // 04f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4018 ]
      // 052: lload 1
      // 053: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: checkcast net/fabricmc/loader/api/ModContainer
      // 05b: astore 7
      // 05d: iload 5
      // 05f: lload 1
      // 060: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4019 ]
      // 063: lcmp
      // 064: ifge 10c
      // 067: aload 3
      // 068: ifnonnull 10c
      // 06b: iinc 5 1
      // 06e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 485 ]
      // 071: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4020 ]
      // 074: lload 1
      // 075: lxor
      // 076: invokedynamic r (IJ)I bsm=dev/krypton/1m.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: if_icmplt 0ef
      // 07e: goto 085
      // 081: invokestatic dev/krypton/1m.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 084: athrow
      // 085: aload 4
      // 087: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4021 ]
      // 08a: lload 1
      // 08b: lcmp
      // 08c: ifle 199
      // 08f: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 3152 ]
      // 092: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4022 ]
      // 095: lload 1
      // 096: invokedynamic ù (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4023 ]
      // 09e: lload 1
      // 09f: invokedynamic q (JJ)Lnet/fabricmc/loader/api/FabricLoader; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4024 ]
      // 0a7: lload 1
      // 0a8: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/util/Collection; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4025 ]
      // 0b0: lload 1
      // 0b1: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 486 ]
      // 0b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4026 ]
      // 0bc: lload 1
      // 0bd: lxor
      // 0be: invokedynamic r (IJ)I bsm=dev/krypton/1m.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: isub
      // 0c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4027 ]
      // 0c7: lload 1
      // 0c8: invokedynamic ù (Ljava/lang/Object;IJJ)Ljava/lang/StringBuilder; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 487 ]
      // 0d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4028 ]
      // 0d3: lload 1
      // 0d4: lxor
      // 0d5: invokedynamic m (IJ)Ljava/lang/String; bsm=dev/krypton/1m.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4029 ]
      // 0dd: lload 1
      // 0de: invokedynamic ù (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: pop
      // 0e4: aload 3
      // 0e5: ifnull 18f
      // 0e8: goto 0ef
      // 0eb: invokestatic dev/krypton/1m.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0ee: athrow
      // 0ef: aload 4
      // 0f1: aload 3
      // 0f2: ifnonnull 18a
      // 0f5: goto 0fc
      // 0f8: invokestatic dev/krypton/1m.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0fb: athrow
      // 0fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4030 ]
      // 0ff: lload 1
      // 100: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: goto 10c
      // 108: invokestatic dev/krypton/1m.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 10b: athrow
      // 10c: ifle 12f
      // 10f: aload 4
      // 111: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 488 ]
      // 114: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4031 ]
      // 117: lload 1
      // 118: lxor
      // 119: invokedynamic m (IJ)Ljava/lang/String; bsm=dev/krypton/1m.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4032 ]
      // 121: lload 1
      // 122: invokedynamic ù (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: pop
      // 128: goto 12f
      // 12b: invokestatic dev/krypton/1m.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 12e: athrow
      // 12f: aload 4
      // 131: aload 7
      // 133: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4033 ]
      // 136: lload 1
      // 137: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/fabricmc/loader/api/metadata/ModMetadata; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4034 ]
      // 13f: lload 1
      // 140: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4035 ]
      // 148: lload 1
      // 149: invokedynamic ù (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 489 ]
      // 151: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4036 ]
      // 154: lload 1
      // 155: lxor
      // 156: invokedynamic r (IJ)I bsm=dev/krypton/1m.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4037 ]
      // 15e: lload 1
      // 15f: invokedynamic ù (Ljava/lang/Object;CJJ)Ljava/lang/StringBuilder; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: aload 7
      // 166: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4038 ]
      // 169: lload 1
      // 16a: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/fabricmc/loader/api/metadata/ModMetadata; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4039 ]
      // 172: lload 1
      // 173: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/fabricmc/loader/api/Version; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4040 ]
      // 17b: lload 1
      // 17c: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4041 ]
      // 184: lload 1
      // 185: invokedynamic ù (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: pop
      // 18b: aload 3
      // 18c: ifnull 03f
      // 18f: aload 4
      // 191: lload 1
      // 192: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4042 ]
      // 195: lcmp
      // 196: ifgt 058
      // 199: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4043 ]
      // 19c: lload 1
      // 19d: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a2: areturn
      // 1a3: astore 4
      // 1a5: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 3153 ]
      // 1a8: areturn
   }

   private static byte[] _/* $VF was: 2*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 1
      // 00b: pop
      // 00c: getstatic dev/krypton/1m.a J
      // 00f: lload 1
      // 010: lxor
      // 011: lstore 1
      // 012: lload 1
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4044 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4045 ]
      // 01b: land
      // 01c: lstore 3
      // 01d: dup2
      // 01e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4046 ]
      // 021: lxor
      // 022: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4047 ]
      // 025: land
      // 026: lstore 5
      // 028: pop2
      // 029: invokestatic dev/krypton/4H.2 ()[I
      // 02c: astore 7
      // 02e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4048 ]
      // 031: lload 1
      // 032: invokedynamic y (JJ)Ldev/krypton/2E; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 037: aload 7
      // 039: ifnonnull 04f
      // 03c: ifnull 113
      // 03f: goto 046
      // 042: invokestatic dev/krypton/1m.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 045: athrow
      // 046: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4049 ]
      // 049: lload 1
      // 04a: invokedynamic y (JJ)Ldev/krypton/2E; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: aload 7
      // 051: ifnonnull 077
      // 054: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4050 ]
      // 057: lload 1
      // 058: invokedynamic ñ (Ljava/lang/Object;JJ)Ldev/krypton/4N; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: ifnull 113
      // 060: goto 067
      // 063: invokestatic dev/krypton/1m.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 066: athrow
      // 067: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4051 ]
      // 06a: lload 1
      // 06b: invokedynamic y (JJ)Ldev/krypton/2E; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: goto 077
      // 073: invokestatic dev/krypton/1m.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 076: athrow
      // 077: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4052 ]
      // 07a: lload 1
      // 07b: invokedynamic ñ (Ljava/lang/Object;JJ)Ldev/krypton/4N; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: lload 5
      // 082: bipush 0
      // 083: bipush 2
      // 084: anewarray 4
      // 087: dup_x1
      // 088: swap
      // 089: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 08c: bipush 1
      // 08d: swap
      // 08e: aastore
      // 08f: dup_x2
      // 090: dup_x2
      // 091: pop
      // 092: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 095: bipush 0
      // 096: swap
      // 097: aastore
      // 098: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4053 ]
      // 09b: lload 1
      // 09c: invokedynamic ù (Ljava/lang/Object;Ljava/lang/Object;JJ)[B bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: astore 8
      // 0a3: aload 8
      // 0a5: aload 7
      // 0a7: ifnonnull 100
      // 0aa: ifnonnull 0be
      // 0ad: goto 0b4
      // 0b0: invokestatic dev/krypton/1m.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0b3: athrow
      // 0b4: bipush 0
      // 0b5: newarray 8
      // 0b7: goto 112
      // 0ba: invokestatic dev/krypton/1m.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0bd: athrow
      // 0be: lload 3
      // 0bf: aload 8
      // 0c1: bipush 2
      // 0c2: anewarray 4
      // 0c5: dup_x1
      // 0c6: swap
      // 0c7: bipush 1
      // 0c8: swap
      // 0c9: aastore
      // 0ca: dup_x2
      // 0cb: dup_x2
      // 0cc: pop
      // 0cd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d0: bipush 0
      // 0d1: swap
      // 0d2: aastore
      // 0d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4054 ]
      // 0d6: lload 1
      // 0d7: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4055 ]
      // 0df: lload 1
      // 0e0: invokedynamic y (JJ)Ljava/nio/charset/Charset; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4056 ]
      // 0e8: lload 1
      // 0e9: invokedynamic ù (Ljava/lang/Object;Ljava/lang/Object;JJ)[B bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: bipush 1
      // 0ef: anewarray 4
      // 0f2: dup_x1
      // 0f3: swap
      // 0f4: bipush 0
      // 0f5: swap
      // 0f6: aastore
      // 0f7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4057 ]
      // 0fa: lload 1
      // 0fb: invokedynamic q (Ljava/lang/Object;JJ)[B bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: bipush 1
      // 101: anewarray 4
      // 104: dup_x1
      // 105: swap
      // 106: bipush 0
      // 107: swap
      // 108: aastore
      // 109: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4058 ]
      // 10c: lload 1
      // 10d: invokedynamic q (Ljava/lang/Object;JJ)[B bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: areturn
      // 113: goto 118
      // 116: astore 8
      // 118: bipush 0
      // 119: newarray 8
      // 11b: areturn
   }

   private static String _/* $VF was: 2*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 1
      // 00b: pop
      // 00c: getstatic dev/krypton/1m.a J
      // 00f: lload 1
      // 010: lxor
      // 011: lstore 1
      // 012: invokestatic dev/krypton/4H.2 ()[I
      // 015: astore 3
      // 016: new java/lang/StringBuilder
      // 019: dup
      // 01a: invokespecial java/lang/StringBuilder.<init> ()V
      // 01d: astore 4
      // 01f: bipush 0
      // 020: istore 5
      // 022: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4059 ]
      // 025: lload 1
      // 026: invokedynamic q (JJ)Ljava/util/List; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4060 ]
      // 02e: lload 1
      // 02f: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: astore 6
      // 036: aload 6
      // 038: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4061 ]
      // 03b: lload 1
      // 03c: invokedynamic ù (Ljava/lang/Object;JJ)Z bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: ifeq 101
      // 044: aload 6
      // 046: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4062 ]
      // 049: lload 1
      // 04a: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: checkcast com/sun/tools/attach/VirtualMachineDescriptor
      // 052: astore 7
      // 054: iload 5
      // 056: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4063 ]
      // 059: lload 1
      // 05a: lcmp
      // 05b: iflt 099
      // 05e: aload 3
      // 05f: ifnonnull 099
      // 062: iinc 5 1
      // 065: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 490 ]
      // 068: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4064 ]
      // 06b: lload 1
      // 06c: lxor
      // 06d: invokedynamic r (IJ)I bsm=dev/krypton/1m.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: if_icmplt 083
      // 075: goto 07c
      // 078: invokestatic dev/krypton/1m.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 07b: athrow
      // 07c: goto 101
      // 07f: invokestatic dev/krypton/1m.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 082: athrow
      // 083: aload 4
      // 085: aload 3
      // 086: ifnonnull 0fc
      // 089: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4065 ]
      // 08c: lload 1
      // 08d: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: goto 099
      // 095: invokestatic dev/krypton/1m.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 098: athrow
      // 099: ifle 0bc
      // 09c: aload 4
      // 09e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 491 ]
      // 0a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4066 ]
      // 0a4: lload 1
      // 0a5: lxor
      // 0a6: invokedynamic m (IJ)Ljava/lang/String; bsm=dev/krypton/1m.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4067 ]
      // 0ae: lload 1
      // 0af: invokedynamic ù (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: pop
      // 0b5: goto 0bc
      // 0b8: invokestatic dev/krypton/1m.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0bb: athrow
      // 0bc: aload 4
      // 0be: aload 7
      // 0c0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4068 ]
      // 0c3: lload 1
      // 0c4: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4069 ]
      // 0cc: lload 1
      // 0cd: invokedynamic ù (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 492 ]
      // 0d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4070 ]
      // 0d8: lload 1
      // 0d9: lxor
      // 0da: invokedynamic r (IJ)I bsm=dev/krypton/1m.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4071 ]
      // 0e2: lload 1
      // 0e3: invokedynamic ù (Ljava/lang/Object;CJJ)Ljava/lang/StringBuilder; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: aload 7
      // 0ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4072 ]
      // 0ed: lload 1
      // 0ee: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4073 ]
      // 0f6: lload 1
      // 0f7: invokedynamic ù (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: pop
      // 0fd: aload 3
      // 0fe: ifnull 036
      // 101: aload 4
      // 103: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4074 ]
      // 106: lload 1
      // 107: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4075 ]
      // 10f: lload 1
      // 110: lcmp
      // 111: ifle 04f
      // 114: areturn
      // 115: astore 4
      // 117: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 3154 ]
      // 11a: areturn
   }

   private static String _/* $VF was: 9*/(Object[] param0) {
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
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 1
      // 0b: pop
      // 0c: getstatic dev/krypton/1m.a J
      // 0f: lload 1
      // 10: lxor
      // 11: lstore 1
      // 12: invokestatic dev/krypton/4H.2 ()[I
      // 15: astore 3
      // 16: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4076 ]
      // 19: lload 1
      // 1a: invokedynamic y (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f: astore 4
      // 21: aload 4
      // 23: aload 3
      // 24: ifnonnull 33
      // 27: ifnull 66
      // 2a: goto 31
      // 2d: invokestatic dev/krypton/1m.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 30: athrow
      // 31: aload 4
      // 33: aload 3
      // 34: ifnonnull 53
      // 37: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4077 ]
      // 3a: lload 1
      // 3b: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_320; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: ifnull 66
      // 43: goto 4a
      // 46: invokestatic dev/krypton/1m.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 49: athrow
      // 4a: aload 4
      // 4c: goto 53
      // 4f: invokestatic dev/krypton/1m.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 52: athrow
      // 53: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4078 ]
      // 56: lload 1
      // 57: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_320; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4079 ]
      // 5f: lload 1
      // 60: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/1m.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: areturn
      // 66: goto 6b
      // 69: astore 4
      // 6b: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 3155 ]
      // 6e: areturn
   }

   private static void _/* $VF was: 9*/(String var0, String var1, String var2, long var3, String var5, String var6) {
      var3 = a ^ var3;
      long var7 = (var3 ^ (long)Constants.cl<"c",4080>()) & (long)Constants.cl<"c",4081>();
      d<"q">(new Object[]{var0, var1, var2, var5, var6, var7}, (long)Constants.cl<"c",4082>(), var3);
   }

   static {
      a();
      long var22 = a ^ 140072510990656L;
      Cipher var24;
      Cipher var10000 = var24 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var25 = 1; var25 < 8; var25++) {
         var10003[var25] = (byte)(var22 << var25 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var31 = new String[18];
      int var29 = 0;
      String var28 = "Ö\u0005r\tx½Õhë61\\pä¬\u0099·Ï±^¡T[¯Î¢\u001eùîG\u0083ãG¾t_%ì\fÌQÁ¯\u0016!8÷0,cÿ\u001d²\u001a\u0093ø\u0010\u0001\u001c\u008c\u0010@Ïr^v^_B\u0003ð\u0090S \u00890\"i\u0086Vmp\u009cÅf\rr\u000f\\\u0013\u008eÅ\u0085u\u0004jÂ0TêqÍ°Gý_ \u0000[é¿Ä_ùDµ\u009d°úTø8ÓZ\u0088æøýUI\u009a6 \u0007¼\u0092`ÜÀ\u0010Å08âÛ4\u0002v¡M×)¡uâ\u0095\u0010YÎ8\u001a\u008d¡þRÂêâ\u00028(Ê\u0093\u0010\u0089â\u0090Ký\u009f\u0099õ#ðHhô0¸\u0082 F\u0097Ñ\u00924É\u000bv°7æý\u001eÓ¯\u008f\u0098ß{\u0083J\"=^f\u0093N\u0017Ð\u0092ÝÆ\u0010g\u001e¥BR·'ª\u001a»\u0097s\u0092þA\u0001\u0010\u0013IK\u0002úB1â\u000f\u009d¤Ï\u0090®Þ±\u0018\u0012\u009e\u0084ýÍ\u0091<|\bÐB_ï<ïj6ÃÓ8n>\u0089\u00878c«-ùSu{\u0015 8\u0096]Sª\u00822´p\u008cetÒPµ\u0004\u0086ÿ\nÎKj\u009cÇE\u0093%\u0083T%e\u0088½\u0097\u0093ø\u0002Yó$ËÃ´×âÆ5(Ü¡ÉyÐ\u008c\u007fn4zá{\u00043\tR©\u009cÀM\u000bÿØ$\u0093!\u0007E\u0088©\u008e×\b?\u0097á\u0015ë\u001d\u0080\u0018Ùè\u0001çÑØ=Kò|ã\n\u0098\u007fÚú°ßË\u001fQAgÜ\u0010\u0016u9\u0081\u0016©²Ì\u0089\u0094a\u009fùVþÌ\u0010\u000bF\u001eW\u0098\u008cÿV\u0005¯ø\u001d\u009b]\u0000\u0080";
      int var30 = "Ö\u0005r\tx½Õhë61\\pä¬\u0099·Ï±^¡T[¯Î¢\u001eùîG\u0083ãG¾t_%ì\fÌQÁ¯\u0016!8÷0,cÿ\u001d²\u001a\u0093ø\u0010\u0001\u001c\u008c\u0010@Ïr^v^_B\u0003ð\u0090S \u00890\"i\u0086Vmp\u009cÅf\rr\u000f\\\u0013\u008eÅ\u0085u\u0004jÂ0TêqÍ°Gý_ \u0000[é¿Ä_ùDµ\u009d°úTø8ÓZ\u0088æøýUI\u009a6 \u0007¼\u0092`ÜÀ\u0010Å08âÛ4\u0002v¡M×)¡uâ\u0095\u0010YÎ8\u001a\u008d¡þRÂêâ\u00028(Ê\u0093\u0010\u0089â\u0090Ký\u009f\u0099õ#ðHhô0¸\u0082 F\u0097Ñ\u00924É\u000bv°7æý\u001eÓ¯\u008f\u0098ß{\u0083J\"=^f\u0093N\u0017Ð\u0092ÝÆ\u0010g\u001e¥BR·'ª\u001a»\u0097s\u0092þA\u0001\u0010\u0013IK\u0002úB1â\u000f\u009d¤Ï\u0090®Þ±\u0018\u0012\u009e\u0084ýÍ\u0091<|\bÐB_ï<ïj6ÃÓ8n>\u0089\u00878c«-ùSu{\u0015 8\u0096]Sª\u00822´p\u008cetÒPµ\u0004\u0086ÿ\nÎKj\u009cÇE\u0093%\u0083T%e\u0088½\u0097\u0093ø\u0002Yó$ËÃ´×âÆ5(Ü¡ÉyÐ\u008c\u007fn4zá{\u00043\tR©\u009cÀM\u000bÿØ$\u0093!\u0007E\u0088©\u008e×\b?\u0097á\u0015ë\u001d\u0080\u0018Ùè\u0001çÑØ=Kò|ã\n\u0098\u007fÚú°ßË\u001fQAgÜ\u0010\u0016u9\u0081\u0016©²Ì\u0089\u0094a\u009fùVþÌ\u0010\u000bF\u001eW\u0098\u008cÿV\u0005¯ø\u001d\u009b]\u0000\u0080"
         .length();
      char var27 = '8';
      int var36 = -1;

      label81:
      while (true) {
         String var37 = var28.substring(++var36, var36 + var27);
         int var10001 = -1;

         while (true) {
            byte[] var32 = var24.doFinal(var37.getBytes("ISO-8859-1"));
            String var53 = a(var32).intern();
            switch (var10001) {
               case 0:
                  var31[var29++] = var53;
                  if ((var36 += var27) >= var30) {
                     b = var31;
                     c = new String[18];
                     g = new HashMap(13);
                     Cipher var11;
                     var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var12 = 1; var12 < 8; var12++) {
                        var10003[var12] = (byte)(var22 << var12 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var17 = new long[29];
                     int var14 = 0;
                     String var15 = "\u0095c·;ÅøÐPyD\u0004öÈ6jàùü½? Ãw\u0092g\u001b©Qö\u0013»â»\u0090\u009f,øé\u0000M#ñ\u008aû\u0005¿\fÄfÀå¾2±?S%EØç}\rçè]Ë¡i\u001fn\u0007=±\u008bGÂ\u0015\u008aãéÏÆ Ê¶P\u0015Ç(LÀ7¦D\u0017¥±¡s'H¯®\u0000\u001f²V\u001dYáº/\u0012tH(©·\u0018û\u001eª\u0098^\u0080²C+G\bz\u009eÕ³\nü\u00161I\u000f7\u0097\u008fg\u000e\u0084\u0003§P\u0019ÿR&MÃ7î\"3\u001b[#A\r!¥0çès\u0083b:m²´\u0003\rÙÞÃ$ÉV¯\u008aýÊ<ß_Üj¯Ú\u0090¯ÌoBµá\u0093\u0004\u0089\u0097©~Ç\u00884TÏ\u001c\u009f&";
                     int var16 = "\u0095c·;ÅøÐPyD\u0004öÈ6jàùü½? Ãw\u0092g\u001b©Qö\u0013»â»\u0090\u009f,øé\u0000M#ñ\u008aû\u0005¿\fÄfÀå¾2±?S%EØç}\rçè]Ë¡i\u001fn\u0007=±\u008bGÂ\u0015\u008aãéÏÆ Ê¶P\u0015Ç(LÀ7¦D\u0017¥±¡s'H¯®\u0000\u001f²V\u001dYáº/\u0012tH(©·\u0018û\u001eª\u0098^\u0080²C+G\bz\u009eÕ³\nü\u00161I\u000f7\u0097\u008fg\u000e\u0084\u0003§P\u0019ÿR&MÃ7î\"3\u001b[#A\r!¥0çès\u0083b:m²´\u0003\rÙÞÃ$ÉV¯\u008aýÊ<ß_Üj¯Ú\u0090¯ÌoBµá\u0093\u0004\u0089\u0097©~Ç\u00884TÏ\u001c\u009f&"
                        .length();
                     byte var13 = 0;

                     label63:
                     while (true) {
                        var10001 = var13;
                        var13 += 8;
                        byte[] var18 = var15.substring(var10001, var13).getBytes("ISO-8859-1");
                        long[] var40 = var17;
                        var10001 = var14++;
                        long var57 = (var18[0] & 255L) << 56
                           | (var18[1] & 255L) << 48
                           | (var18[2] & 255L) << 40
                           | (var18[3] & 255L) << 32
                           | (var18[4] & 255L) << 24
                           | (var18[5] & 255L) << 16
                           | (var18[6] & 255L) << 8
                           | var18[7] & 255L;
                        byte var63 = -1;

                        while (true) {
                           long var19 = var57;
                           byte[] var21 = var11.doFinal(
                              new byte[]{
                                 (byte)(var19 >>> 56),
                                 (byte)(var19 >>> 48),
                                 (byte)(var19 >>> 40),
                                 (byte)(var19 >>> 32),
                                 (byte)(var19 >>> 24),
                                 (byte)(var19 >>> 16),
                                 (byte)(var19 >>> 8),
                                 (byte)var19
                              }
                           );
                           long var68 = (var21[0] & 255L) << 56
                              | (var21[1] & 255L) << 48
                              | (var21[2] & 255L) << 40
                              | (var21[3] & 255L) << 32
                              | (var21[4] & 255L) << 24
                              | (var21[5] & 255L) << 16
                              | (var21[6] & 255L) << 8
                              | var21[7] & 255L;
                           switch (var63) {
                              case 0:
                                 var40[var10001] = var68;
                                 if (var13 >= var16) {
                                    e = var17;
                                    f = new Integer[29];
                                    1 = b<"r">(1699, var22 ^ 7457556657173286565L);
                                    j = new HashMap(13);
                                    Cipher var0;
                                    var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                                    var10002 = SecretKeyFactory.getInstance("DES");
                                    var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int var1 = 1; var1 < 8; var1++) {
                                       var10003[var1] = (byte)(var22 << var1 * 8 >>> 56);
                                    }

                                    var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                                    long[] var6 = new long[5];
                                    int var3 = 0;
                                    String var4 = "Uü\u0091\u00adÕ°\u0007{-èï\u0080JßìAðO\u0081j\u0081úr¾";
                                    int var5 = "Uü\u0091\u00adÕ°\u0007{-èï\u0080JßìAðO\u0081j\u0081úr¾".length();
                                    byte var2 = 0;

                                    label47:
                                    while (true) {
                                       int var49 = var2;
                                       var2 += 8;
                                       byte[] var7 = var4.substring(var49, var2).getBytes("ISO-8859-1");
                                       long[] var42 = var6;
                                       var49 = var3++;
                                       long var60 = (var7[0] & 255L) << 56
                                          | (var7[1] & 255L) << 48
                                          | (var7[2] & 255L) << 40
                                          | (var7[3] & 255L) << 32
                                          | (var7[4] & 255L) << 24
                                          | (var7[5] & 255L) << 16
                                          | (var7[6] & 255L) << 8
                                          | var7[7] & 255L;
                                       byte var66 = -1;

                                       while (true) {
                                          long var8 = var60;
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
                                          var68 = (var10[0] & 255L) << 56
                                             | (var10[1] & 255L) << 48
                                             | (var10[2] & 255L) << 40
                                             | (var10[3] & 255L) << 32
                                             | (var10[4] & 255L) << 24
                                             | (var10[5] & 255L) << 16
                                             | (var10[6] & 255L) << 8
                                             | var10[7] & 255L;
                                          switch (var66) {
                                             case 0:
                                                var42[var49] = var68;
                                                if (var2 >= var5) {
                                                   h = var6;
                                                   i = new Long[5];
                                                   5 = new SecureRandom();
                                                   return;
                                                }
                                                break;
                                             default:
                                                var42[var49] = var68;
                                                if (var2 < var5) {
                                                   continue label47;
                                                }

                                                var4 = "ª\u009a%!²ÓÃ \u009e oÀÓñ\bô";
                                                var5 = "ª\u009a%!²ÓÃ \u009e oÀÓñ\bô".length();
                                                var2 = 0;
                                          }

                                          byte var51 = var2;
                                          var2 += 8;
                                          var7 = var4.substring(var51, var2).getBytes("ISO-8859-1");
                                          var42 = var6;
                                          var49 = var3++;
                                          var60 = (var7[0] & 255L) << 56
                                             | (var7[1] & 255L) << 48
                                             | (var7[2] & 255L) << 40
                                             | (var7[3] & 255L) << 32
                                             | (var7[4] & 255L) << 24
                                             | (var7[5] & 255L) << 16
                                             | (var7[6] & 255L) << 8
                                             | var7[7] & 255L;
                                          var66 = 0;
                                       }
                                    }
                                 }
                                 break;
                              default:
                                 var40[var10001] = var68;
                                 if (var13 < var16) {
                                    continue label63;
                                 }

                                 var15 = "IÓ|.~\u000b)j°\u009b)!ÿ=PÛ";
                                 var16 = "IÓ|.~\u000b)j°\u009b)!ÿ=PÛ".length();
                                 var13 = 0;
                           }

                           byte var48 = var13;
                           var13 += 8;
                           var18 = var15.substring(var48, var13).getBytes("ISO-8859-1");
                           var40 = var17;
                           var10001 = var14++;
                           var57 = (var18[0] & 255L) << 56
                              | (var18[1] & 255L) << 48
                              | (var18[2] & 255L) << 40
                              | (var18[3] & 255L) << 32
                              | (var18[4] & 255L) << 24
                              | (var18[5] & 255L) << 16
                              | (var18[6] & 255L) << 8
                              | var18[7] & 255L;
                           var63 = 0;
                        }
                     }
                  }

                  var27 = var28.charAt(var36);
                  break;
               default:
                  var31[var29++] = var53;
                  if ((var36 += var27) < var30) {
                     var27 = var28.charAt(var36);
                     continue label81;
                  }

                  var28 = "8\u009b3\u009d\u0011\u008a4pQÆò=\u0013ÃÙY\u0010\u00adIò¿\b\u0091!iRN>\u008b\u0011Ñ³ü";
                  var30 = "8\u009b3\u009d\u0011\u008a4pQÆò=\u0013ÃÙY\u0010\u00adIò¿\b\u0091!iRN>\u008b\u0011Ñ³ü".length();
                  var27 = 16;
                  var36 = -1;
            }

            var37 = var28.substring(++var36, var36 + var27);
            var10001 = 0;
         }
      }
   }

   private static Throwable a(Throwable var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = (int)Constants.ci<"c",493>() & var0[var4]) < 192) {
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
      int var5 = var0 ^ (int)(var1 & (long)Constants.cl<"c",4083>()) ^ (int)Constants.ci<"c",494>();
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])d.get(var3);
            if (var4 == null) {
               var4 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",3156>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",3157>()),
                  new IvParameterSpec(new byte[8])
               };
               d.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException((String)Constants.cs<"c",3158>(), var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = b[var5].getBytes((String)Constants.cs<"c",3159>());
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
            (String)Constants.cs<"c",3160>() + (String)Constants.cs<"c",3161>() + var1 + (String)Constants.cs<"c",3162>() + var2.toString(), var5
         );
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",4084>()) ^ (int)Constants.ci<"c",495>();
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
                  Cipher.getInstance((String)Constants.cs<"c",3163>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",3164>()),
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
            throw new RuntimeException((String)Constants.cs<"c",3165>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",496>()) << 24
            | (var10[5] & (int)Constants.ci<"c",497>()) << 16
            | (var10[6] & (int)Constants.ci<"c",498>()) << 8
            | var10[7] & (int)Constants.ci<"c",499>();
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
            (String)Constants.cs<"c",3166>() + (String)Constants.cs<"c",3167>() + var1 + (String)Constants.cs<"c",3168>() + var2.toString(), var5
         );
      }
   }

   private static long c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",4085>()) ^ (int)Constants.ci<"c",500>();
      if (i[var3] == null) {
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
         long var5 = h[var3];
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
         Object[] var9 = (Object[])j.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",3169>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",3170>()),
                  new IvParameterSpec(new byte[8])
               };
               j.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException((String)Constants.cs<"c",3171>(), var14);
         }

         long var15 = (var10[0] & (long)Constants.cl<"c",4086>()) << 56
            | (var10[1] & (long)Constants.cl<"c",4087>()) << 48
            | (var10[2] & (long)Constants.cl<"c",4088>()) << 40
            | (var10[3] & (long)Constants.cl<"c",4089>()) << 32
            | (var10[4] & (long)Constants.cl<"c",4090>()) << 24
            | (var10[5] & (long)Constants.cl<"c",4091>()) << 16
            | (var10[6] & (long)Constants.cl<"c",4092>()) << 8
            | var10[7] & (long)Constants.cl<"c",4093>();
         i[var3] = var15;
      }

      return i[var3];
   }

   private static long c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = c(var4, var5);
      MethodHandle var9 = MethodHandles.constant(long.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var9, 0, int.class, long.class));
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
            (String)Constants.cs<"c",3172>() + (String)Constants.cs<"c",3173>() + var1 + (String)Constants.cs<"c",3174>() + var2.toString(), var5
         );
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (l[var4] != null) {
         return var4;
      } else {
         Object var5 = k[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 20;
               case 1 -> 59;
               case 2 -> 4;
               case 3 -> 50;
               case 4 -> 5;
               case 5 -> 17;
               case 6 -> 7;
               case 7 -> 46;
               case 8 -> 49;
               case 9 -> 27;
               case 10 -> 19;
               case 11 -> 15;
               case 12 -> 53;
               case 13 -> 1;
               case 14 -> 37;
               case 15 -> 16;
               case 16 -> 33;
               case 17 -> 43;
               case 18 -> 26;
               case 19 -> 52;
               case 20 -> 41;
               case 21 -> 24;
               case 22 -> 32;
               case 23 -> 6;
               case 24 -> 31;
               case 25 -> 34;
               case 26 -> 57;
               case 27 -> 42;
               case 28 -> 58;
               case 29 -> 54;
               case 30 -> 60;
               case 31 -> 0;
               case 32 -> 12;
               case 33 -> 45;
               case 34 -> 11;
               case 35 -> 10;
               case 36 -> 22;
               case 37 -> 47;
               case 38 -> 29;
               case 39 -> 23;
               case 40 -> 56;
               case 41 -> 8;
               case 42 -> 48;
               case 43 -> 63;
               case 44 -> 40;
               case 45 -> 2;
               case 46 -> 55;
               case 47 -> 35;
               case 48 -> 44;
               case 49 -> 14;
               case 50 -> 9;
               case 51 -> 38;
               case 52 -> 18;
               case 53 -> 3;
               case 54 -> 13;
               case 55 -> 36;
               case 56 -> 39;
               case 57 -> 28;
               case 58 -> 62;
               case 59 -> 25;
               case 60 -> 30;
               case 61 -> 51;
               case 62 -> 61;
               default -> 21;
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

            l[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      Object[] var10000 = k;
      k[0] = (String)Constants.cs<"c",3175>();
      var10000[1] = (String)Constants.cs<"c",3176>();
      var10000[2] = (String)Constants.cs<"c",3177>();
      var10000[3] = (String)Constants.cs<"c",3178>();
      var10000[4] = (String)Constants.cs<"c",3179>();
      var10000[5] = (String)Constants.cs<"c",3180>();
      var10000[6] = (String)Constants.cs<"c",3181>();
      var10000[7] = (String)Constants.cs<"c",3182>();
      var10000[8] = (String)Constants.cs<"c",3183>();
      var10000[9] = char.class;
      l[9] = (String)Constants.cs<"c",3184>();
      var10000[10] = boolean.class;
      l[10] = (String)Constants.cs<"c",3185>();
      var10000[11] = int.class;
      l[11] = (String)Constants.cs<"c",3186>();
      var10000[12] = (String)Constants.cs<"c",3187>();
      var10000[13] = (String)Constants.cs<"c",3188>();
      var10000[14] = (String)Constants.cs<"c",3189>();
      var10000[15] = (String)Constants.cs<"c",3190>();
      var10000[16] = long.class;
      l[16] = (String)Constants.cs<"c",3191>();
      var10000[17] = (String)Constants.cs<"c",3192>();
      var10000[18] = (String)Constants.cs<"c",3193>();
      var10000[19] = (String)Constants.cs<"c",3194>();
      var10000[20] = (String)Constants.cs<"c",3195>();
      var10000[21] = (String)Constants.cs<"c",3196>();
      var10000[22] = (String)Constants.cs<"c",3197>();
      var10000[23] = (String)Constants.cs<"c",3198>();
      var10000[24] = (String)Constants.cs<"c",3199>();
      var10000[25] = (String)Constants.cs<"c",3200>();
      var10000[26] = (String)Constants.cs<"c",3201>();
      var10000[27] = (String)Constants.cs<"c",3202>();
      var10000[28] = (String)Constants.cs<"c",3203>();
      var10000[29] = (String)Constants.cs<"c",3204>();
      var10000[30] = (String)Constants.cs<"c",3205>();
      var10000[31] = (String)Constants.cs<"c",3206>();
      var10000[32] = (String)Constants.cs<"c",3207>();
      var10000[33] = (String)Constants.cs<"c",3208>();
      var10000[34] = (String)Constants.cs<"c",3209>();
      var10000[35] = (String)Constants.cs<"c",3210>();
      var10000[36] = (String)Constants.cs<"c",3211>();
      var10000[37] = void.class;
      l[37] = (String)Constants.cs<"c",3212>();
      var10000[38] = (String)Constants.cs<"c",3213>();
      var10000[39] = (String)Constants.cs<"c",3214>();
      var10000[40] = (String)Constants.cs<"c",3215>();
      var10000[41] = (String)Constants.cs<"c",3216>();
      var10000[42] = (String)Constants.cs<"c",3217>();
      var10000[43] = (String)Constants.cs<"c",3218>();
      var10000[44] = (String)Constants.cs<"c",3219>();
      var10000[45] = (String)Constants.cs<"c",3220>();
      var10000[46] = (String)Constants.cs<"c",3221>();
      var10000[47] = (String)Constants.cs<"c",3222>();
      var10000[48] = (String)Constants.cs<"c",3223>();
      var10000[49] = (String)Constants.cs<"c",3224>();
      var10000[50] = (String)Constants.cs<"c",3225>();
      var10000[51] = (String)Constants.cs<"c",3226>();
      var10000[52] = (String)Constants.cs<"c",3227>();
      var10000[53] = (String)Constants.cs<"c",3228>();
      var10000[54] = (String)Constants.cs<"c",3229>();
      var10000[55] = (String)Constants.cs<"c",3230>();
      var10000[56] = (String)Constants.cs<"c",3231>();
      var10000[57] = (String)Constants.cs<"c",3232>();
      var10000[58] = (String)Constants.cs<"c",3233>();
      var10000[59] = (String)Constants.cs<"c",3234>();
      var10000[60] = (String)Constants.cs<"c",3235>();
      var10000[61] = (String)Constants.cs<"c",3236>();
      var10000[62] = (String)Constants.cs<"c",3237>();
      var10000[63] = (String)Constants.cs<"c",3238>();
      var10000[64] = (String)Constants.cs<"c",3239>();
      var10000[65] = (String)Constants.cs<"c",3240>();
      var10000[66] = (String)Constants.cs<"c",3241>();
      var10000[67] = (String)Constants.cs<"c",3242>();
      var10000[68] = (String)Constants.cs<"c",3243>();
      var10000[69] = (String)Constants.cs<"c",3244>();
      var10000[70] = (String)Constants.cs<"c",3245>();
      var10000[71] = (String)Constants.cs<"c",3246>();
      var10000[72] = (String)Constants.cs<"c",3247>();
      var10000[73] = (String)Constants.cs<"c",3248>();
      var10000[74] = (String)Constants.cs<"c",3249>();
      var10000[75] = (String)Constants.cs<"c",3250>();
      var10000[76] = (String)Constants.cs<"c",3251>();
      var10000[77] = (String)Constants.cs<"c",3252>();
      var10000[78] = (String)Constants.cs<"c",3253>();
      var10000[79] = (String)Constants.cs<"c",3254>();
      var10000[80] = (String)Constants.cs<"c",3255>();
      var10000[81] = (String)Constants.cs<"c",3256>();
      var10000[82] = (String)Constants.cs<"c",3257>();
      var10000[83] = (String)Constants.cs<"c",3258>();
      var10000[84] = (String)Constants.cs<"c",3259>();
      var10000[85] = (String)Constants.cs<"c",3260>();
      var10000[86] = (String)Constants.cs<"c",3261>();
      var10000[87] = (String)Constants.cs<"c",3262>();
      var10000[88] = (String)Constants.cs<"c",3263>();
      var10000[89] = (String)Constants.cs<"c",3264>();
      var10000[90] = (String)Constants.cs<"c",3265>();
      var10000[91] = (String)Constants.cs<"c",3266>();
      var10000[92] = (String)Constants.cs<"c",3267>();
      var10000[93] = (String)Constants.cs<"c",3268>();
      var10000[94] = (String)Constants.cs<"c",3269>();
      var10000[95] = (String)Constants.cs<"c",3270>();
      var10000[96] = (String)Constants.cs<"c",3271>();
      var10000[97] = (String)Constants.cs<"c",3272>();
      var10000[98] = (String)Constants.cs<"c",3273>();
      var10000[99] = (String)Constants.cs<"c",3274>();
      var10000[100] = (String)Constants.cs<"c",3275>();
      var10000[101] = (String)Constants.cs<"c",3276>();
      var10000[102] = (String)Constants.cs<"c",3277>();
      var10000[103] = (String)Constants.cs<"c",3278>();
      var10000[104] = (String)Constants.cs<"c",3279>();
      var10000[105] = (String)Constants.cs<"c",3280>();
      var10000[106] = (String)Constants.cs<"c",3281>();
      var10000[107] = (String)Constants.cs<"c",3282>();
      var10000[108] = (String)Constants.cs<"c",3283>();
      var10000[109] = (String)Constants.cs<"c",3284>();
      var10000[110] = (String)Constants.cs<"c",3285>();
      var10000[111] = (String)Constants.cs<"c",3286>();
      var10000[112] = (String)Constants.cs<"c",3287>();
      var10000[113] = (String)Constants.cs<"c",3288>();
      var10000[114] = (String)Constants.cs<"c",3289>();
      var10000[115] = (String)Constants.cs<"c",3290>();
      var10000[116] = (String)Constants.cs<"c",3291>();
      var10000[117] = (String)Constants.cs<"c",3292>();
      var10000[118] = (String)Constants.cs<"c",3293>();
      var10000[119] = (String)Constants.cs<"c",3294>();
      var10000[120] = (String)Constants.cs<"c",3295>();
      var10000[121] = (String)Constants.cs<"c",3296>();
      var10000[122] = (String)Constants.cs<"c",3297>();
      var10000[123] = (String)Constants.cs<"c",3298>();
      var10000[124] = (String)Constants.cs<"c",3299>();
      var10000[125] = (String)Constants.cs<"c",3300>();
      var10000[126] = (String)Constants.cs<"c",3301>();
      var10000[127] = (String)Constants.cs<"c",3302>();
      var10000[128] = (String)Constants.cs<"c",3303>();
      var10000[129] = (String)Constants.cs<"c",3304>();
      var10000[130] = (String)Constants.cs<"c",3305>();
      var10000[131] = (String)Constants.cs<"c",3306>();
      var10000[132] = (String)Constants.cs<"c",3307>();
      var10000[133] = (String)Constants.cs<"c",3308>();
      var10000[134] = (String)Constants.cs<"c",3309>();
      var10000[135] = (String)Constants.cs<"c",3310>();
      var10000[136] = (String)Constants.cs<"c",3311>();
      var10000[137] = (String)Constants.cs<"c",3312>();
      var10000[138] = (String)Constants.cs<"c",3313>();
      var10000[139] = (String)Constants.cs<"c",3314>();
      var10000[140] = (String)Constants.cs<"c",3315>();
      var10000[141] = (String)Constants.cs<"c",3316>();
      var10000[142] = (String)Constants.cs<"c",3317>();
      var10000[143] = (String)Constants.cs<"c",3318>();
      var10000[144] = (String)Constants.cs<"c",3319>();
      var10000[145] = (String)Constants.cs<"c",3320>();
      var10000[146] = (String)Constants.cs<"c",3321>();
      var10000[147] = (String)Constants.cs<"c",3322>();
      var10000[148] = (String)Constants.cs<"c",3323>();
      var10000[149] = (String)Constants.cs<"c",3324>();
      var10000[150] = (String)Constants.cs<"c",3325>();
      var10000[151] = (String)Constants.cs<"c",3326>();
      var10000[152] = (String)Constants.cs<"c",3327>();
      var10000[153] = (String)Constants.cs<"c",3328>();
      var10000[154] = (String)Constants.cs<"c",3329>();
      var10000[155] = (String)Constants.cs<"c",3330>();
      var10000[156] = (String)Constants.cs<"c",3331>();
      var10000[157] = (String)Constants.cs<"c",3332>();
      var10000[158] = (String)Constants.cs<"c",3333>();
      var10000[159] = (String)Constants.cs<"c",3334>();
      var10000[160] = (String)Constants.cs<"c",3335>();
      var10000[161] = (String)Constants.cs<"c",3336>();
      var10000[162] = (String)Constants.cs<"c",3337>();
      var10000[163] = (String)Constants.cs<"c",3338>();
      var10000[164] = (String)Constants.cs<"c",3339>();
      var10000[165] = (String)Constants.cs<"c",3340>();
      var10000[166] = (String)Constants.cs<"c",3341>();
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = k[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(l[var4]);
            k[var4] = var5;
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = l[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               k[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     k[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",3342>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",3343>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",4094>(), 0L);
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = l[var4];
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
               k[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",3344>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",4095>(), 0L);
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
                     k[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",3345>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",3346>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",3347>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",4096>(), 0L);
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
         if (var8 != 241 && var8 != 244 && var8 != 'y' && var8 != 229) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 249) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'q') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 241) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 244) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'y') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",3348>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",3349>()))
            .append((String)Constants.cs<"c",3350>())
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

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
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
            (String)Constants.cs<"c",3351>() + (String)Constants.cs<"c",3352>() + var1 + (String)Constants.cs<"c",3353>() + var2.toString(), var5
         );
      }
   }
}
