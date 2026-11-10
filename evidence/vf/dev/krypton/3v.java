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
import net.minecraft.class_11905;
import net.minecraft.class_11909;
import net.minecraft.class_332;

public abstract class 3V extends 3M {
   private static final String[] 81;
   private static final int 9j;
   private static final int 9M;
   private static final double[][] 80;
   private static final 2l 9o;
   private static final 2l 9r;
   private static final 2l 0;
   private static final 2l 9U;
   private static final 2l 9V;
   private static final 2l 9A;
   private static final 2l 9w;
   private static final 2l 9G;
   private static final 2l 9Q;
   private final String 9W;
   private final 2l 7;
   private final 2l 8a;
   private final 1X 8;
   private final Runnable[] 85;
   private final int[] 6;
   private final 2l 36;
   private final 2l 8G;
   private final 2l 3n;
   private final 2l 3;
   private final 2l 8d;
   private final 2l 92;
   private final 2l 9;
   private final 2l 9n;
   protected double 9X;
   protected double 9E;
   protected double 9R;
   protected int 4;
   private int 8N;
   private double 9S;
   private String 1;
   private 1C 8J;
   private 1C 3h;
   private 1C 8B;
   private 1C 8r;
   private final 1C[] 2;
   private static final long b = d.a(-4480136795306951951L, -1244184275178291442L, MethodHandles.lookup().lookupClass()).a(237345412080045L);
   private static final String[] h;
   private static final String[] i;
   private static final Map j = new HashMap(13);
   private static final long[] n;
   private static final Integer[] o;
   private static final Map p;
   private static final long[] t;
   private static final Long[] u;
   private static final Map v;
   private static final Object[] A = new Object[219];
   private static final String[] B = new String[219];

   protected _V/* $VF was: 3V*/(String param1, 2l param2, long param3, double param5, 2l param7) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/3V.b J
      // 003: lload 3
      // 004: lxor
      // 005: lstore 3
      // 006: lload 3
      // 007: dup2
      // 008: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13870 ]
      // 00b: lxor
      // 00c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13871 ]
      // 00f: land
      // 010: lstore 8
      // 012: dup2
      // 013: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13872 ]
      // 016: lxor
      // 017: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13873 ]
      // 01a: land
      // 01b: lstore 10
      // 01d: dup2
      // 01e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13874 ]
      // 021: lxor
      // 022: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13875 ]
      // 025: land
      // 026: dup2
      // 027: bipush 48
      // 029: lushr
      // 02a: l2i
      // 02b: istore 12
      // 02d: dup2
      // 02e: bipush 16
      // 030: lshl
      // 031: bipush 48
      // 033: lushr
      // 034: l2i
      // 035: istore 13
      // 037: dup2
      // 038: bipush 32
      // 03a: lshl
      // 03b: bipush 32
      // 03d: lushr
      // 03e: l2i
      // 03f: istore 14
      // 041: pop2
      // 042: dup2
      // 043: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13876 ]
      // 046: lxor
      // 047: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13877 ]
      // 04a: land
      // 04b: dup2
      // 04c: bipush 32
      // 04e: lushr
      // 04f: l2i
      // 050: istore 15
      // 052: dup2
      // 053: bipush 32
      // 055: lshl
      // 056: bipush 48
      // 058: lushr
      // 059: l2i
      // 05a: istore 16
      // 05c: dup2
      // 05d: bipush 48
      // 05f: lshl
      // 060: bipush 48
      // 062: lushr
      // 063: l2i
      // 064: istore 17
      // 066: pop2
      // 067: dup2
      // 068: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13878 ]
      // 06b: lxor
      // 06c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13879 ]
      // 06f: land
      // 070: lstore 18
      // 072: dup2
      // 073: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13880 ]
      // 076: lxor
      // 077: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13881 ]
      // 07a: land
      // 07b: lstore 20
      // 07d: dup2
      // 07e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13882 ]
      // 081: lxor
      // 082: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13883 ]
      // 085: land
      // 086: lstore 22
      // 088: dup2
      // 089: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13884 ]
      // 08c: lxor
      // 08d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13885 ]
      // 090: land
      // 091: dup2
      // 092: bipush 48
      // 094: lushr
      // 095: l2i
      // 096: istore 24
      // 098: dup2
      // 099: bipush 16
      // 09b: lshl
      // 09c: bipush 32
      // 09e: lushr
      // 09f: l2i
      // 0a0: istore 25
      // 0a2: dup2
      // 0a3: bipush 48
      // 0a5: lshl
      // 0a6: bipush 48
      // 0a8: lushr
      // 0a9: l2i
      // 0aa: istore 26
      // 0ac: pop2
      // 0ad: dup2
      // 0ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13886 ]
      // 0b1: lxor
      // 0b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13887 ]
      // 0b5: land
      // 0b6: dup2
      // 0b7: bipush 16
      // 0b9: lushr
      // 0ba: lstore 27
      // 0bc: dup2
      // 0bd: bipush 48
      // 0bf: lshl
      // 0c0: bipush 48
      // 0c2: lushr
      // 0c3: l2i
      // 0c4: istore 29
      // 0c6: pop2
      // 0c7: dup2
      // 0c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13888 ]
      // 0cb: lxor
      // 0cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13889 ]
      // 0cf: land
      // 0d0: lstore 30
      // 0d2: pop2
      // 0d3: aload 0
      // 0d4: lload 8
      // 0d6: aload 1
      // 0d7: invokespecial dev/krypton/3M.<init> (JLjava/lang/String;)V
      // 0da: aload 0
      // 0db: bipush 3
      // 0dc: anewarray 132
      // 0df: dup
      // 0e0: bipush 0
      // 0e1: aload 0
      // 0e2: iload 15
      // 0e4: iload 16
      // 0e6: i2c
      // 0e7: iload 17
      // 0e9: i2s
      // 0ea: invokedynamic run (Ldev/krypton/3V;ICS)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, dev/krypton/3V.6 (ICS)V, ()V ]
      // 0ef: aastore
      // 0f0: dup
      // 0f1: bipush 1
      // 0f2: aload 0
      // 0f3: lload 27
      // 0f5: iload 29
      // 0f7: i2s
      // 0f8: invokedynamic run (Ldev/krypton/3V;JS)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, dev/krypton/3V.9 (JS)V, ()V ]
      // 0fd: aastore
      // 0fe: dup
      // 0ff: bipush 2
      // 100: aload 0
      // 101: lload 22
      // 103: invokedynamic run (Ldev/krypton/3V;J)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, dev/krypton/3V.7 (J)V, ()V ]
      // 108: aastore
      // 109: putfield dev/krypton/3V.85 [Ljava/lang/Runnable;
      // 10c: invokestatic dev/krypton/1Z.5 ()I
      // 10f: aload 0
      // 110: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1621 ]
      // 112: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13890 ]
      // 115: lload 3
      // 116: lxor
      // 117: invokedynamic q (IJ)I bsm=dev/krypton/3V.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: newarray 10
      // 11e: putfield dev/krypton/3V.6 [I
      // 121: istore 32
      // 123: aload 0
      // 124: new dev/krypton/2l
      // 127: dup
      // 128: iload 12
      // 12a: i2s
      // 12b: iload 13
      // 12d: i2c
      // 12e: iload 14
      // 130: invokespecial dev/krypton/2l.<init> (SCI)V
      // 133: iload 32
      // 135: ifeq 224
      // 138: putfield dev/krypton/3V.36 Ldev/krypton/2l;
      // 13b: aload 0
      // 13c: new dev/krypton/2l
      // 13f: dup
      // 140: iload 12
      // 142: i2s
      // 143: iload 13
      // 145: i2c
      // 146: iload 14
      // 148: invokespecial dev/krypton/2l.<init> (SCI)V
      // 14b: putfield dev/krypton/3V.8G Ldev/krypton/2l;
      // 14e: aload 0
      // 14f: new dev/krypton/2l
      // 152: dup
      // 153: iload 12
      // 155: i2s
      // 156: iload 13
      // 158: i2c
      // 159: iload 14
      // 15b: invokespecial dev/krypton/2l.<init> (SCI)V
      // 15e: putfield dev/krypton/3V.3n Ldev/krypton/2l;
      // 161: aload 0
      // 162: new dev/krypton/2l
      // 165: dup
      // 166: iload 12
      // 168: i2s
      // 169: iload 13
      // 16b: i2c
      // 16c: iload 14
      // 16e: invokespecial dev/krypton/2l.<init> (SCI)V
      // 171: putfield dev/krypton/3V.3 Ldev/krypton/2l;
      // 174: aload 0
      // 175: new dev/krypton/2l
      // 178: dup
      // 179: iload 12
      // 17b: i2s
      // 17c: iload 13
      // 17e: i2c
      // 17f: iload 14
      // 181: invokespecial dev/krypton/2l.<init> (SCI)V
      // 184: putfield dev/krypton/3V.8d Ldev/krypton/2l;
      // 187: aload 0
      // 188: new dev/krypton/2l
      // 18b: dup
      // 18c: iload 12
      // 18e: i2s
      // 18f: iload 13
      // 191: i2c
      // 192: iload 14
      // 194: invokespecial dev/krypton/2l.<init> (SCI)V
      // 197: putfield dev/krypton/3V.92 Ldev/krypton/2l;
      // 19a: aload 0
      // 19b: new dev/krypton/2l
      // 19e: dup
      // 19f: iload 12
      // 1a1: i2s
      // 1a2: iload 13
      // 1a4: i2c
      // 1a5: iload 14
      // 1a7: invokespecial dev/krypton/2l.<init> (SCI)V
      // 1aa: putfield dev/krypton/3V.9 Ldev/krypton/2l;
      // 1ad: aload 0
      // 1ae: new dev/krypton/2l
      // 1b1: dup
      // 1b2: iload 12
      // 1b4: i2s
      // 1b5: iload 13
      // 1b7: i2c
      // 1b8: iload 14
      // 1ba: invokespecial dev/krypton/2l.<init> (SCI)V
      // 1bd: putfield dev/krypton/3V.9n Ldev/krypton/2l;
      // 1c0: aload 0
      // 1c1: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1622 ]
      // 1c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13891 ]
      // 1c6: lload 3
      // 1c7: lxor
      // 1c8: invokedynamic q (IJ)I bsm=dev/krypton/3V.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13892 ]
      // 1d0: lload 3
      // 1d1: invokedynamic Ç (Ljava/lang/Object;IJJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d6: aload 0
      // 1d7: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1361 ]
      // 1da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13893 ]
      // 1dd: lload 3
      // 1de: invokedynamic Ç (Ljava/lang/Object;DJJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e3: aload 0
      // 1e4: bipush 3
      // 1e5: anewarray 241
      // 1e8: putfield dev/krypton/3V.2 [Ldev/krypton/1C;
      // 1eb: aload 0
      // 1ec: aload 1
      // 1ed: putfield dev/krypton/3V.9W Ljava/lang/String;
      // 1f0: aload 0
      // 1f1: aload 2
      // 1f2: lload 18
      // 1f4: bipush 1
      // 1f5: anewarray 247
      // 1f8: dup_x2
      // 1f9: dup_x2
      // 1fa: pop
      // 1fb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1fe: bipush 0
      // 1ff: swap
      // 200: aastore
      // 201: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13894 ]
      // 204: lload 3
      // 205: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20a: putfield dev/krypton/3V.7 Ldev/krypton/2l;
      // 20d: aload 0
      // 20e: aload 7
      // 210: ifnonnull 222
      // 213: goto 21a
      // 216: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 219: athrow
      // 21a: aconst_null
      // 21b: goto 23c
      // 21e: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 221: athrow
      // 222: aload 7
      // 224: lload 18
      // 226: bipush 1
      // 227: anewarray 247
      // 22a: dup_x2
      // 22b: dup_x2
      // 22c: pop
      // 22d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 230: bipush 0
      // 231: swap
      // 232: aastore
      // 233: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13895 ]
      // 236: lload 3
      // 237: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23c: putfield dev/krypton/3V.8a Ldev/krypton/2l;
      // 23f: aload 2
      // 240: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13896 ]
      // 243: lload 3
      // 244: invokedynamic Â (Ljava/lang/Object;JJ)I bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 249: aload 2
      // 24a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13897 ]
      // 24d: lload 3
      // 24e: invokedynamic Â (Ljava/lang/Object;JJ)I bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 253: aload 2
      // 254: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13898 ]
      // 257: lload 3
      // 258: invokedynamic Â (Ljava/lang/Object;JJ)I bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25d: lload 10
      // 25f: aconst_null
      // 260: bipush 5
      // 261: anewarray 247
      // 264: dup_x1
      // 265: swap
      // 266: bipush 4
      // 267: swap
      // 268: aastore
      // 269: dup_x2
      // 26a: dup_x2
      // 26b: pop
      // 26c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 26f: bipush 3
      // 270: swap
      // 271: aastore
      // 272: dup_x1
      // 273: swap
      // 274: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 277: bipush 2
      // 278: swap
      // 279: aastore
      // 27a: dup_x1
      // 27b: swap
      // 27c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 27f: bipush 1
      // 280: swap
      // 281: aastore
      // 282: dup_x1
      // 283: swap
      // 284: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 287: bipush 0
      // 288: swap
      // 289: aastore
      // 28a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13899 ]
      // 28d: lload 3
      // 28e: invokedynamic l (Ljava/lang/Object;JJ)[F bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 293: astore 33
      // 295: aload 0
      // 296: aload 33
      // 298: iload 32
      // 29a: lload 3
      // 29b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13900 ]
      // 29e: lcmp
      // 29f: ifge 2bf
      // 2a2: ifeq 2be
      // 2a5: bipush 1
      // 2a6: faload
      // 2a7: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 173 ]
      // 2aa: fcmpl
      // 2ab: ifle 2c8
      // 2ae: goto 2b5
      // 2b1: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2b4: athrow
      // 2b5: aload 33
      // 2b7: goto 2be
      // 2ba: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2bd: athrow
      // 2be: bipush 0
      // 2bf: faload
      // 2c0: f2d
      // 2c1: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1362 ]
      // 2c4: dmul
      // 2c5: goto 2ca
      // 2c8: dload 5
      // 2ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13901 ]
      // 2cd: lload 3
      // 2ce: invokedynamic Ç (Ljava/lang/Object;DJJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d3: aload 0
      // 2d4: aload 33
      // 2d6: bipush 1
      // 2d7: faload
      // 2d8: f2d
      // 2d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13902 ]
      // 2dc: lload 3
      // 2dd: invokedynamic Ç (Ljava/lang/Object;DJJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e2: aload 0
      // 2e3: aload 33
      // 2e5: bipush 2
      // 2e6: faload
      // 2e7: f2d
      // 2e8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13903 ]
      // 2eb: lload 3
      // 2ec: invokedynamic Ç (Ljava/lang/Object;DJJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f1: aload 0
      // 2f2: aload 2
      // 2f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13904 ]
      // 2f6: lload 3
      // 2f7: invokedynamic Â (Ljava/lang/Object;JJ)I bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13905 ]
      // 2ff: lload 3
      // 300: invokedynamic Ç (Ljava/lang/Object;IJJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 305: aload 0
      // 306: new dev/krypton/1X
      // 309: dup
      // 30a: lload 20
      // 30c: aload 2
      // 30d: aload 0
      // 30e: iload 24
      // 310: i2c
      // 311: iload 25
      // 313: iload 26
      // 315: i2s
      // 316: invokedynamic accept (Ldev/krypton/3V;CIS)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, dev/krypton/3V.5 (CISLdev/krypton/2l;)V, (Ldev/krypton/2l;)V ]
      // 31b: invokespecial dev/krypton/1X.<init> (JLdev/krypton/2l;Ljava/util/function/Consumer;)V
      // 31e: putfield dev/krypton/3V.8 Ldev/krypton/1X;
      // 321: bipush 0
      // 322: istore 34
      // 324: iload 34
      // 326: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1623 ]
      // 329: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13906 ]
      // 32c: lload 3
      // 32d: lxor
      // 32e: invokedynamic q (IJ)I bsm=dev/krypton/3V.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 333: if_icmpge 45b
      // 336: aload 0
      // 337: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13907 ]
      // 33a: lload 3
      // 33b: invokedynamic Â (Ljava/lang/Object;JJ)[I bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 340: iload 34
      // 342: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 174 ]
      // 345: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 175 ]
      // 348: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 176 ]
      // 34b: iload 34
      // 34d: i2f
      // 34e: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 177 ]
      // 351: fdiv
      // 352: fsub
      // 353: lload 30
      // 355: bipush 4
      // 356: anewarray 247
      // 359: dup_x2
      // 35a: dup_x2
      // 35b: pop
      // 35c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 35f: bipush 3
      // 360: swap
      // 361: aastore
      // 362: dup_x1
      // 363: swap
      // 364: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 367: bipush 2
      // 368: swap
      // 369: aastore
      // 36a: dup_x1
      // 36b: swap
      // 36c: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 36f: bipush 1
      // 370: swap
      // 371: aastore
      // 372: dup_x1
      // 373: swap
      // 374: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 377: bipush 0
      // 378: swap
      // 379: aastore
      // 37a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13908 ]
      // 37d: lload 3
      // 37e: invokedynamic l (Ljava/lang/Object;JJ)I bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 383: iastore
      // 384: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1624 ]
      // 387: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13909 ]
      // 38a: lload 3
      // 38b: lxor
      // 38c: invokedynamic q (IJ)I bsm=dev/krypton/3V.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 391: iload 34
      // 393: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1625 ]
      // 396: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13910 ]
      // 399: lload 3
      // 39a: lxor
      // 39b: invokedynamic q (IJ)I bsm=dev/krypton/3V.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a0: imul
      // 3a1: iadd
      // 3a2: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1626 ]
      // 3a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13911 ]
      // 3a8: lload 3
      // 3a9: lxor
      // 3aa: invokedynamic q (IJ)I bsm=dev/krypton/3V.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3af: irem
      // 3b0: i2f
      // 3b1: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 178 ]
      // 3b4: fdiv
      // 3b5: fstore 35
      // 3b7: bipush 1
      // 3b8: istore 36
      // 3ba: iload 36
      // 3bc: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1627 ]
      // 3bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13912 ]
      // 3c2: lload 3
      // 3c3: lxor
      // 3c4: invokedynamic q (IJ)I bsm=dev/krypton/3V.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c9: if_icmpge 44b
      // 3cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13913 ]
      // 3cf: lload 3
      // 3d0: invokedynamic H (JJ)[[D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d5: iload 36
      // 3d7: bipush 1
      // 3d8: isub
      // 3d9: aaload
      // 3da: astore 37
      // 3dc: aload 0
      // 3dd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13914 ]
      // 3e0: lload 3
      // 3e1: invokedynamic Â (Ljava/lang/Object;JJ)[I bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e6: iload 36
      // 3e8: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1628 ]
      // 3eb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13915 ]
      // 3ee: lload 3
      // 3ef: lxor
      // 3f0: invokedynamic q (IJ)I bsm=dev/krypton/3V.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f5: imul
      // 3f6: iload 34
      // 3f8: iadd
      // 3f9: fload 35
      // 3fb: aload 37
      // 3fd: bipush 0
      // 3fe: daload
      // 3ff: d2f
      // 400: aload 37
      // 402: bipush 1
      // 403: daload
      // 404: d2f
      // 405: iload 32
      // 407: ifeq 353
      // 40a: lload 30
      // 40c: bipush 4
      // 40d: anewarray 247
      // 410: dup_x2
      // 411: dup_x2
      // 412: pop
      // 413: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 416: bipush 3
      // 417: swap
      // 418: aastore
      // 419: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13916 ]
      // 41c: lload 3
      // 41d: lcmp
      // 41e: iflt 362
      // 421: dup_x1
      // 422: swap
      // 423: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 426: bipush 2
      // 427: swap
      // 428: aastore
      // 429: dup_x1
      // 42a: swap
      // 42b: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 42e: bipush 1
      // 42f: swap
      // 430: aastore
      // 431: dup_x1
      // 432: swap
      // 433: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 436: bipush 0
      // 437: swap
      // 438: aastore
      // 439: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13917 ]
      // 43c: lload 3
      // 43d: invokedynamic l (Ljava/lang/Object;JJ)I bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 442: iastore
      // 443: iload 32
      // 445: iinc 36 1
      // 448: ifne 3ba
      // 44b: lload 3
      // 44c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13918 ]
      // 44f: lcmp
      // 450: ifgt 3b7
      // 453: iinc 34 1
      // 456: iload 32
      // 458: ifne 324
      // 45b: lload 3
      // 45c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13919 ]
      // 45f: lcmp
      // 460: ifge 384
      // 463: return
   }

   protected abstract void _A/* $VF was: 3A*/(Object[] var1);

   protected abstract void _7/* $VF was: 37*/(Object[] var1);

   protected abstract void _/* $VF was: 3*/(int var1, int var2, short var3);

   public void method_25419() {
      long var1 = b ^ (long)Constants.cl<"c",13920>();
      long var10001 = (var1 ^ (long)Constants.cl<"c",13921>()) & (long)Constants.cl<"c",13922>();
      int var3 = (int)(var10001 >>> 32);
      int var4 = (int)(var10001 << 32 >>> 48);
      int var5 = (int)(var10001 << 48 >>> 48);
      i<"G">(this, var3, var4, (short)var5, (long)Constants.cl<"c",13923>(), var1);
   }

   @Override
   public void method_25394(class_332 param1, int param2, int param3, float param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/3V.b J
      // 03: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13924 ]
      // 06: lxor
      // 07: lstore 5
      // 09: invokestatic dev/krypton/1Z.0 ()I
      // 0c: istore 7
      // 0e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13925 ]
      // 11: lload 5
      // 13: invokedynamic H (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13926 ]
      // 1b: lload 5
      // 1d: invokedynamic Â (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: iload 7
      // 24: ifne 59
      // 27: aload 0
      // 28: if_acmpne ac
      // 2b: goto 32
      // 2e: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 31: athrow
      // 32: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13927 ]
      // 35: lload 5
      // 37: invokedynamic H (JJ)Ldev/krypton/2E; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: iload 7
      // 3e: ifne 66
      // 41: goto 48
      // 44: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 47: athrow
      // 48: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13928 ]
      // 4b: lload 5
      // 4d: invokedynamic Â (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: goto 59
      // 55: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 58: athrow
      // 59: ifnull ac
      // 5c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13929 ]
      // 5f: lload 5
      // 61: invokedynamic H (JJ)Ldev/krypton/2E; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: iload 7
      // 68: ifne 93
      // 6b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13930 ]
      // 6e: lload 5
      // 70: invokedynamic Â (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: instanceof net/minecraft/class_408
      // 78: ifne ac
      // 7b: goto 82
      // 7e: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 81: athrow
      // 82: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13931 ]
      // 85: lload 5
      // 87: invokedynamic H (JJ)Ldev/krypton/2E; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: goto 93
      // 8f: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 92: athrow
      // 93: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13932 ]
      // 96: lload 5
      // 98: invokedynamic Â (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d: aload 1
      // 9e: bipush 0
      // 9f: bipush 0
      // a0: fload 4
      // a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13933 ]
      // a5: lload 5
      // a7: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;IIFJJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ac: return
   }

   @Override
   protected double _/* $VF was: 6*/(Object[] var1) {
      return (double)Constants.cd<"c",1363>();
   }

   @Override
   protected double _q/* $VF was: 6q*/(Object[] var1) {
      long var2 = (Long)var1[0];

      try {
         if (i<"Â">(this, (long)Constants.cl<"c",13934>(), var2) == null) {
            return (double)Constants.cd<"c",1364>();
         }
      } catch (2Q var4) {
         throw a(var4);
      }

      return (double)Constants.cd<"c",1365>();
   }

   @Override
   protected void _u/* $VF was: 2u*/(Object[] var1) {
      long var2 = (Long)var1[0];
      long var4 = (var2 ^ (long)Constants.cl<"c",13935>()) & (long)Constants.cl<"c",13936>();
      long var6 = (var2 ^ (long)Constants.cl<"c",13937>()) & (long)Constants.cl<"c",13938>();
      i<"Ç">(this, i<"Â">(this, (long)Constants.cl<"c",13939>(), var2), (long)Constants.cl<"c",13940>(), var2);
      float var10000 = (float)(i<"Â">(this, (long)Constants.cl<"c",13941>(), var2) / (double)Constants.cd<"c",1366>());
      float var10001 = (float)i<"Â">(this, (long)Constants.cl<"c",13942>(), var2);
      float var10002 = (float)i<"Â">(this, (long)Constants.cl<"c",13943>(), var2);
      Object[] var10005 = new Object[]{null, null, null, var6};
      var10005[2] = var10002;
      var10005[1] = var10001;
      var10005[0] = var10000;
      int var8 = i<"l">(var10005, (long)Constants.cl<"c",13944>(), var2);
      2l var9 = i<"Â">(this, (long)Constants.cl<"c",13945>(), var2);
      int var10 = var8 >> d<"q">((int)Constants.ci<"c",1629>(), (long)Constants.cl<"c",13946>() ^ var2)
         & d<"q">((int)Constants.ci<"c",1630>(), (long)Constants.cl<"c",13947>() ^ var2);
      int var10003 = var8 >> d<"q">((int)Constants.ci<"c",1631>(), (long)Constants.cl<"c",13948>() ^ var2)
         & d<"q">((int)Constants.ci<"c",1632>(), (long)Constants.cl<"c",13949>() ^ var2);
      int var10004 = var8 & d<"q">((int)Constants.ci<"c",1633>(), (long)Constants.cl<"c",13950>() ^ var2);
      Object[] var10007 = new Object[]{null, null, null, null, i<"Â">(this, (long)Constants.cl<"c",13951>(), var2)};
      var10007[3] = var10004;
      var10007[2] = var10003;
      var10007[1] = var10;
      var10007[0] = var4;
      i<"G">(var9, var10007, (long)Constants.cl<"c",13952>(), var2);
   }

   @Override
   protected void _x/* $VF was: 8x*/(Object[] param1) {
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
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast dev/krypton/3h
      // 011: astore 2
      // 012: pop
      // 013: lload 3
      // 014: dup2
      // 015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13953 ]
      // 018: lxor
      // 019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13954 ]
      // 01c: land
      // 01d: dup2
      // 01e: bipush 48
      // 020: lushr
      // 021: l2i
      // 022: istore 5
      // 024: dup2
      // 025: bipush 16
      // 027: lshl
      // 028: bipush 32
      // 02a: lushr
      // 02b: l2i
      // 02c: istore 6
      // 02e: dup2
      // 02f: bipush 48
      // 031: lshl
      // 032: bipush 48
      // 034: lushr
      // 035: l2i
      // 036: istore 7
      // 038: pop2
      // 039: dup2
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13955 ]
      // 03d: lxor
      // 03e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13956 ]
      // 041: land
      // 042: lstore 8
      // 044: dup2
      // 045: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13957 ]
      // 048: lxor
      // 049: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13958 ]
      // 04c: land
      // 04d: lstore 10
      // 04f: dup2
      // 050: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13959 ]
      // 053: lxor
      // 054: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13960 ]
      // 057: land
      // 058: lstore 12
      // 05a: dup2
      // 05b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13961 ]
      // 05e: lxor
      // 05f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13962 ]
      // 062: land
      // 063: dup2
      // 064: bipush 32
      // 066: lushr
      // 067: l2i
      // 068: istore 14
      // 06a: dup2
      // 06b: bipush 32
      // 06d: lshl
      // 06e: bipush 48
      // 070: lushr
      // 071: l2i
      // 072: istore 15
      // 074: dup2
      // 075: bipush 48
      // 077: lshl
      // 078: bipush 48
      // 07a: lushr
      // 07b: l2i
      // 07c: istore 16
      // 07e: pop2
      // 07f: dup2
      // 080: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13963 ]
      // 083: lxor
      // 084: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13964 ]
      // 087: land
      // 088: lstore 17
      // 08a: dup2
      // 08b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13965 ]
      // 08e: lxor
      // 08f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13966 ]
      // 092: land
      // 093: lstore 19
      // 095: dup2
      // 096: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13967 ]
      // 099: lxor
      // 09a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13968 ]
      // 09d: land
      // 09e: lstore 21
      // 0a0: dup2
      // 0a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13969 ]
      // 0a4: lxor
      // 0a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13970 ]
      // 0a8: land
      // 0a9: dup2
      // 0aa: bipush 32
      // 0ac: lushr
      // 0ad: l2i
      // 0ae: istore 23
      // 0b0: dup2
      // 0b1: bipush 32
      // 0b3: lshl
      // 0b4: bipush 48
      // 0b6: lushr
      // 0b7: l2i
      // 0b8: istore 24
      // 0ba: dup2
      // 0bb: bipush 48
      // 0bd: lshl
      // 0be: bipush 48
      // 0c0: lushr
      // 0c1: l2i
      // 0c2: istore 25
      // 0c4: pop2
      // 0c5: dup2
      // 0c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13971 ]
      // 0c9: lxor
      // 0ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13972 ]
      // 0cd: land
      // 0ce: lstore 26
      // 0d0: dup2
      // 0d1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13973 ]
      // 0d4: lxor
      // 0d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13974 ]
      // 0d8: land
      // 0d9: lstore 28
      // 0db: dup2
      // 0dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13975 ]
      // 0df: lxor
      // 0e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13976 ]
      // 0e3: land
      // 0e4: lstore 30
      // 0e6: dup2
      // 0e7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13977 ]
      // 0ea: lxor
      // 0eb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13978 ]
      // 0ee: land
      // 0ef: lstore 32
      // 0f1: dup2
      // 0f2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13979 ]
      // 0f5: lxor
      // 0f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13980 ]
      // 0f9: land
      // 0fa: lstore 34
      // 0fc: dup2
      // 0fd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13981 ]
      // 100: lxor
      // 101: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13982 ]
      // 104: land
      // 105: lstore 36
      // 107: pop2
      // 108: aload 0
      // 109: aload 2
      // 10a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1634 ]
      // 10d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13983 ]
      // 110: lload 3
      // 111: lxor
      // 112: invokedynamic z (IJ)Ljava/lang/String; bsm=dev/krypton/3V.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1635 ]
      // 11a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13984 ]
      // 11d: lload 3
      // 11e: lxor
      // 11f: invokedynamic z (IJ)Ljava/lang/String; bsm=dev/krypton/3V.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: aload 0
      // 125: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13985 ]
      // 128: lload 3
      // 129: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13986 ]
      // 131: lload 3
      // 132: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1367 ]
      // 13a: dadd
      // 13b: aload 0
      // 13c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13987 ]
      // 13f: lload 3
      // 140: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13988 ]
      // 148: lload 3
      // 149: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1368 ]
      // 151: dadd
      // 152: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1369 ]
      // 155: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1370 ]
      // 158: bipush 0
      // 159: bipush 0
      // 15a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13989 ]
      // 15d: lload 3
      // 15e: invokedynamic H (JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: aload 0
      // 164: iload 14
      // 166: iload 15
      // 168: iload 16
      // 16a: i2s
      // 16b: invokedynamic run (Ldev/krypton/3V;IIS)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, dev/krypton/3V.3 (IIS)V, ()V ]
      // 170: lload 17
      // 172: dup2_x1
      // 173: pop2
      // 174: bipush 12
      // 176: anewarray 247
      // 179: dup_x1
      // 17a: swap
      // 17b: bipush 11
      // 17d: swap
      // 17e: aastore
      // 17f: dup_x2
      // 180: dup_x2
      // 181: pop
      // 182: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 185: bipush 10
      // 187: swap
      // 188: aastore
      // 189: dup_x1
      // 18a: swap
      // 18b: bipush 9
      // 18d: swap
      // 18e: aastore
      // 18f: dup_x1
      // 190: swap
      // 191: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 194: bipush 8
      // 196: swap
      // 197: aastore
      // 198: dup_x1
      // 199: swap
      // 19a: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 19d: bipush 7
      // 19f: swap
      // 1a0: aastore
      // 1a1: dup_x2
      // 1a2: dup_x2
      // 1a3: pop
      // 1a4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1a7: bipush 6
      // 1a9: swap
      // 1aa: aastore
      // 1ab: dup_x2
      // 1ac: dup_x2
      // 1ad: pop
      // 1ae: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1b1: bipush 5
      // 1b2: swap
      // 1b3: aastore
      // 1b4: dup_x2
      // 1b5: dup_x2
      // 1b6: pop
      // 1b7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1ba: bipush 4
      // 1bb: swap
      // 1bc: aastore
      // 1bd: dup_x2
      // 1be: dup_x2
      // 1bf: pop
      // 1c0: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1c3: bipush 3
      // 1c4: swap
      // 1c5: aastore
      // 1c6: dup_x1
      // 1c7: swap
      // 1c8: bipush 2
      // 1c9: swap
      // 1ca: aastore
      // 1cb: dup_x1
      // 1cc: swap
      // 1cd: bipush 1
      // 1ce: swap
      // 1cf: aastore
      // 1d0: dup_x1
      // 1d1: swap
      // 1d2: bipush 0
      // 1d3: swap
      // 1d4: aastore
      // 1d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13990 ]
      // 1d8: lload 3
      // 1d9: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1de: pop2
      // 1df: aload 0
      // 1e0: aload 2
      // 1e1: aload 0
      // 1e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13991 ]
      // 1e5: lload 3
      // 1e6: invokedynamic Â (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1eb: lload 8
      // 1ed: dup2_x1
      // 1ee: pop2
      // 1ef: new dev/krypton/1C
      // 1f2: dup
      // 1f3: aload 0
      // 1f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13992 ]
      // 1f7: lload 3
      // 1f8: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13993 ]
      // 200: lload 3
      // 201: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 206: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1371 ]
      // 209: dadd
      // 20a: aload 0
      // 20b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13994 ]
      // 20e: lload 3
      // 20f: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 214: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13995 ]
      // 217: lload 3
      // 218: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21d: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1372 ]
      // 220: dadd
      // 221: aload 0
      // 222: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13996 ]
      // 225: lload 3
      // 226: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13997 ]
      // 22e: lload 3
      // 22f: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 234: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1373 ]
      // 237: dsub
      // 238: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1374 ]
      // 23b: invokespecial dev/krypton/1C.<init> (DDDD)V
      // 23e: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1375 ]
      // 241: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13998 ]
      // 244: lload 3
      // 245: invokedynamic H (JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24a: bipush 1
      // 24b: bipush 7
      // 24d: anewarray 247
      // 250: dup_x1
      // 251: swap
      // 252: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 255: bipush 6
      // 257: swap
      // 258: aastore
      // 259: dup_x1
      // 25a: swap
      // 25b: bipush 5
      // 25c: swap
      // 25d: aastore
      // 25e: dup_x2
      // 25f: dup_x2
      // 260: pop
      // 261: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 264: bipush 4
      // 265: swap
      // 266: aastore
      // 267: dup_x1
      // 268: swap
      // 269: bipush 3
      // 26a: swap
      // 26b: aastore
      // 26c: dup_x1
      // 26d: swap
      // 26e: bipush 2
      // 26f: swap
      // 270: aastore
      // 271: dup_x2
      // 272: dup_x2
      // 273: pop
      // 274: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 277: bipush 1
      // 278: swap
      // 279: aastore
      // 27a: dup_x1
      // 27b: swap
      // 27c: bipush 0
      // 27d: swap
      // 27e: aastore
      // 27f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13999 ]
      // 282: lload 3
      // 283: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 288: aload 0
      // 289: aload 2
      // 28a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1636 ]
      // 28d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14000 ]
      // 290: lload 3
      // 291: lxor
      // 292: invokedynamic z (IJ)Ljava/lang/String; bsm=dev/krypton/3V.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 297: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1637 ]
      // 29a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14001 ]
      // 29d: lload 3
      // 29e: lxor
      // 29f: invokedynamic z (IJ)Ljava/lang/String; bsm=dev/krypton/3V.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a4: aload 0
      // 2a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14002 ]
      // 2a8: lload 3
      // 2a9: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14003 ]
      // 2b1: lload 3
      // 2b2: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b7: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1376 ]
      // 2ba: dsub
      // 2bb: aload 0
      // 2bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14004 ]
      // 2bf: lload 3
      // 2c0: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14005 ]
      // 2c8: lload 3
      // 2c9: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ce: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1377 ]
      // 2d1: dadd
      // 2d2: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1378 ]
      // 2d5: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1379 ]
      // 2d8: bipush 1
      // 2d9: bipush 1
      // 2da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14006 ]
      // 2dd: lload 3
      // 2de: invokedynamic H (JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e3: aload 0
      // 2e4: lload 34
      // 2e6: invokedynamic run (Ldev/krypton/3V;J)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, dev/krypton/3V.8 (J)V, ()V ]
      // 2eb: lload 17
      // 2ed: dup2_x1
      // 2ee: pop2
      // 2ef: bipush 12
      // 2f1: anewarray 247
      // 2f4: dup_x1
      // 2f5: swap
      // 2f6: bipush 11
      // 2f8: swap
      // 2f9: aastore
      // 2fa: dup_x2
      // 2fb: dup_x2
      // 2fc: pop
      // 2fd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 300: bipush 10
      // 302: swap
      // 303: aastore
      // 304: dup_x1
      // 305: swap
      // 306: bipush 9
      // 308: swap
      // 309: aastore
      // 30a: dup_x1
      // 30b: swap
      // 30c: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 30f: bipush 8
      // 311: swap
      // 312: aastore
      // 313: dup_x1
      // 314: swap
      // 315: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 318: bipush 7
      // 31a: swap
      // 31b: aastore
      // 31c: dup_x2
      // 31d: dup_x2
      // 31e: pop
      // 31f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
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
      // 341: dup_x1
      // 342: swap
      // 343: bipush 2
      // 344: swap
      // 345: aastore
      // 346: dup_x1
      // 347: swap
      // 348: bipush 1
      // 349: swap
      // 34a: aastore
      // 34b: dup_x1
      // 34c: swap
      // 34d: bipush 0
      // 34e: swap
      // 34f: aastore
      // 350: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14007 ]
      // 353: lload 3
      // 354: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 359: pop2
      // 35a: aload 0
      // 35b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14008 ]
      // 35e: lload 3
      // 35f: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 364: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14009 ]
      // 367: lload 3
      // 368: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36d: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1380 ]
      // 370: dadd
      // 371: dstore 39
      // 373: invokestatic dev/krypton/1Z.0 ()I
      // 376: aload 0
      // 377: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14010 ]
      // 37a: lload 3
      // 37b: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 380: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14011 ]
      // 383: lload 3
      // 384: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 389: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1381 ]
      // 38c: dsub
      // 38d: dstore 41
      // 38f: aload 0
      // 390: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14012 ]
      // 393: lload 3
      // 394: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 399: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14013 ]
      // 39c: lload 3
      // 39d: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a2: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1382 ]
      // 3a5: dadd
      // 3a6: dstore 43
      // 3a8: aload 0
      // 3a9: aload 2
      // 3aa: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1638 ]
      // 3ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14014 ]
      // 3b0: lload 3
      // 3b1: lxor
      // 3b2: invokedynamic z (IJ)Ljava/lang/String; bsm=dev/krypton/3V.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b7: new dev/krypton/1C
      // 3ba: dup
      // 3bb: dload 39
      // 3bd: dload 43
      // 3bf: dload 41
      // 3c1: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1383 ]
      // 3c4: invokespecial dev/krypton/1C.<init> (DDDD)V
      // 3c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14015 ]
      // 3ca: lload 3
      // 3cb: invokedynamic H (JJ)[Ljava/lang/String; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d0: aload 0
      // 3d1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14016 ]
      // 3d4: lload 3
      // 3d5: invokedynamic Â (Ljava/lang/Object;JJ)I bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3da: aload 0
      // 3db: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14017 ]
      // 3de: lload 3
      // 3df: invokedynamic Â (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e4: lload 30
      // 3e6: dup2_x2
      // 3e7: pop2
      // 3e8: aload 0
      // 3e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14018 ]
      // 3ec: lload 3
      // 3ed: invokedynamic Â (Ljava/lang/Object;JJ)[Ljava/lang/Runnable; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f2: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1384 ]
      // 3f5: bipush 9
      // 3f7: anewarray 247
      // 3fa: dup_x2
      // 3fb: dup_x2
      // 3fc: pop
      // 3fd: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 400: bipush 8
      // 402: swap
      // 403: aastore
      // 404: dup_x1
      // 405: swap
      // 406: bipush 7
      // 408: swap
      // 409: aastore
      // 40a: dup_x2
      // 40b: dup_x2
      // 40c: pop
      // 40d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 410: bipush 6
      // 412: swap
      // 413: aastore
      // 414: dup_x2
      // 415: dup_x2
      // 416: pop
      // 417: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 41a: bipush 5
      // 41b: swap
      // 41c: aastore
      // 41d: dup_x1
      // 41e: swap
      // 41f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 422: bipush 4
      // 423: swap
      // 424: aastore
      // 425: dup_x1
      // 426: swap
      // 427: bipush 3
      // 428: swap
      // 429: aastore
      // 42a: dup_x1
      // 42b: swap
      // 42c: bipush 2
      // 42d: swap
      // 42e: aastore
      // 42f: dup_x1
      // 430: swap
      // 431: bipush 1
      // 432: swap
      // 433: aastore
      // 434: dup_x1
      // 435: swap
      // 436: bipush 0
      // 437: swap
      // 438: aastore
      // 439: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14019 ]
      // 43c: lload 3
      // 43d: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 442: dload 43
      // 444: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1385 ]
      // 447: dadd
      // 448: dstore 43
      // 44a: aload 0
      // 44b: aload 0
      // 44c: aload 0
      // 44d: aconst_null
      // 44e: dup_x1
      // 44f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14020 ]
      // 452: lload 3
      // 453: invokedynamic Ç (Ljava/lang/Object;Ldev/krypton/1C;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 458: dup_x1
      // 459: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14021 ]
      // 45c: lload 3
      // 45d: invokedynamic Ç (Ljava/lang/Object;Ldev/krypton/1C;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 462: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14022 ]
      // 465: lload 3
      // 466: invokedynamic Ç (Ljava/lang/Object;Ldev/krypton/1C;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46b: aload 0
      // 46c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14023 ]
      // 46f: lload 3
      // 470: invokedynamic Â (Ljava/lang/Object;JJ)[Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 475: bipush 0
      // 476: aload 0
      // 477: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14024 ]
      // 47a: lload 3
      // 47b: invokedynamic Â (Ljava/lang/Object;JJ)[Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 480: bipush 1
      // 481: aload 0
      // 482: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14025 ]
      // 485: lload 3
      // 486: invokedynamic Â (Ljava/lang/Object;JJ)[Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48b: bipush 2
      // 48c: aconst_null
      // 48d: dup_x2
      // 48e: aastore
      // 48f: dup_x2
      // 490: aastore
      // 491: aastore
      // 492: new dev/krypton/1C
      // 495: dup
      // 496: dload 39
      // 498: dload 43
      // 49a: dload 41
      // 49c: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1386 ]
      // 49f: invokespecial dev/krypton/1C.<init> (DDDD)V
      // 4a2: astore 45
      // 4a4: istore 38
      // 4a6: aload 0
      // 4a7: iload 38
      // 4a9: ifne 501
      // 4ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14026 ]
      // 4af: lload 3
      // 4b0: invokedynamic Â (Ljava/lang/Object;JJ)I bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b5: ifne 4f9
      // 4b8: goto 4bf
      // 4bb: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4be: athrow
      // 4bf: aload 0
      // 4c0: lload 3
      // 4c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14027 ]
      // 4c4: lcmp
      // 4c5: ifgt 593
      // 4c8: aload 2
      // 4c9: aload 45
      // 4cb: lload 10
      // 4cd: bipush 3
      // 4ce: anewarray 247
      // 4d1: dup_x2
      // 4d2: dup_x2
      // 4d3: pop
      // 4d4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4d7: bipush 2
      // 4d8: swap
      // 4d9: aastore
      // 4da: dup_x1
      // 4db: swap
      // 4dc: bipush 1
      // 4dd: swap
      // 4de: aastore
      // 4df: dup_x1
      // 4e0: swap
      // 4e1: bipush 0
      // 4e2: swap
      // 4e3: aastore
      // 4e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14028 ]
      // 4e7: lload 3
      // 4e8: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ed: iload 38
      // 4ef: ifeq 581
      // 4f2: goto 4f9
      // 4f5: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4f8: athrow
      // 4f9: aload 0
      // 4fa: goto 501
      // 4fd: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 500: athrow
      // 501: iload 38
      // 503: ifne 55c
      // 506: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14029 ]
      // 509: lload 3
      // 50a: invokedynamic Â (Ljava/lang/Object;JJ)I bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50f: bipush 1
      // 510: if_icmpne 554
      // 513: goto 51a
      // 516: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 519: athrow
      // 51a: aload 0
      // 51b: lload 19
      // 51d: aload 2
      // 51e: aload 45
      // 520: bipush 3
      // 521: anewarray 247
      // 524: dup_x1
      // 525: swap
      // 526: bipush 2
      // 527: swap
      // 528: aastore
      // 529: dup_x1
      // 52a: swap
      // 52b: bipush 1
      // 52c: swap
      // 52d: aastore
      // 52e: dup_x2
      // 52f: dup_x2
      // 530: pop
      // 531: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 534: bipush 0
      // 535: swap
      // 536: aastore
      // 537: lload 3
      // 538: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14030 ]
      // 53b: lcmp
      // 53c: ifgt 5d0
      // 53f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14031 ]
      // 542: lload 3
      // 543: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 548: iload 38
      // 54a: ifeq 581
      // 54d: goto 554
      // 550: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 553: athrow
      // 554: aload 0
      // 555: goto 55c
      // 558: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 55b: athrow
      // 55c: aload 2
      // 55d: lload 12
      // 55f: aload 45
      // 561: bipush 3
      // 562: anewarray 247
      // 565: dup_x1
      // 566: swap
      // 567: bipush 2
      // 568: swap
      // 569: aastore
      // 56a: dup_x2
      // 56b: dup_x2
      // 56c: pop
      // 56d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 570: bipush 1
      // 571: swap
      // 572: aastore
      // 573: dup_x1
      // 574: swap
      // 575: bipush 0
      // 576: swap
      // 577: aastore
      // 578: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14032 ]
      // 57b: lload 3
      // 57c: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 581: aload 45
      // 583: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14033 ]
      // 586: lload 3
      // 587: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58c: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1387 ]
      // 58f: dadd
      // 590: dstore 43
      // 592: aload 0
      // 593: lload 26
      // 595: aload 2
      // 596: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1639 ]
      // 599: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14034 ]
      // 59c: lload 3
      // 59d: lxor
      // 59e: invokedynamic z (IJ)Ljava/lang/String; bsm=dev/krypton/3V.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a3: dload 39
      // 5a5: dload 43
      // 5a7: bipush 5
      // 5a8: anewarray 247
      // 5ab: dup_x2
      // 5ac: dup_x2
      // 5ad: pop
      // 5ae: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5b1: bipush 4
      // 5b2: swap
      // 5b3: aastore
      // 5b4: dup_x2
      // 5b5: dup_x2
      // 5b6: pop
      // 5b7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5ba: bipush 3
      // 5bb: swap
      // 5bc: aastore
      // 5bd: dup_x1
      // 5be: swap
      // 5bf: bipush 2
      // 5c0: swap
      // 5c1: aastore
      // 5c2: dup_x1
      // 5c3: swap
      // 5c4: bipush 1
      // 5c5: swap
      // 5c6: aastore
      // 5c7: dup_x2
      // 5c8: dup_x2
      // 5c9: pop
      // 5ca: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5cd: bipush 0
      // 5ce: swap
      // 5cf: aastore
      // 5d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14035 ]
      // 5d3: lload 3
      // 5d4: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d9: dstore 43
      // 5db: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1388 ]
      // 5de: dstore 46
      // 5e0: aload 0
      // 5e1: new dev/krypton/1C
      // 5e4: dup
      // 5e5: dload 39
      // 5e7: dload 43
      // 5e9: dload 41
      // 5eb: dload 46
      // 5ed: dsub
      // 5ee: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1389 ]
      // 5f1: dsub
      // 5f2: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1390 ]
      // 5f5: invokespecial dev/krypton/1C.<init> (DDDD)V
      // 5f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14036 ]
      // 5fb: lload 3
      // 5fc: invokedynamic Ç (Ljava/lang/Object;Ldev/krypton/1C;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 601: aload 0
      // 602: iload 23
      // 604: iload 24
      // 606: i2c
      // 607: aload 2
      // 608: aload 0
      // 609: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14037 ]
      // 60c: lload 3
      // 60d: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 612: iload 25
      // 614: swap
      // 615: bipush 5
      // 616: anewarray 247
      // 619: dup_x1
      // 61a: swap
      // 61b: bipush 4
      // 61c: swap
      // 61d: aastore
      // 61e: dup_x1
      // 61f: swap
      // 620: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 623: bipush 3
      // 624: swap
      // 625: aastore
      // 626: dup_x1
      // 627: swap
      // 628: bipush 2
      // 629: swap
      // 62a: aastore
      // 62b: dup_x1
      // 62c: swap
      // 62d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 630: bipush 1
      // 631: swap
      // 632: aastore
      // 633: dup_x1
      // 634: swap
      // 635: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 638: bipush 0
      // 639: swap
      // 63a: aastore
      // 63b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14038 ]
      // 63e: lload 3
      // 63f: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 644: new java/lang/StringBuilder
      // 647: dup
      // 648: invokespecial java/lang/StringBuilder.<init> ()V
      // 64b: aload 0
      // 64c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14039 ]
      // 64f: lload 3
      // 650: invokedynamic Â (Ljava/lang/Object;JJ)I bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 655: i2d
      // 656: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1391 ]
      // 659: ddiv
      // 65a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14040 ]
      // 65d: lload 3
      // 65e: invokedynamic l (DJJ)J bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 663: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14041 ]
      // 666: lload 3
      // 667: invokedynamic G (Ljava/lang/Object;JJJ)Ljava/lang/StringBuilder; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66c: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 8168 ]
      // 66f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14042 ]
      // 672: lload 3
      // 673: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 678: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14043 ]
      // 67b: lload 3
      // 67c: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 681: astore 48
      // 683: aload 0
      // 684: aload 2
      // 685: aload 48
      // 687: dload 39
      // 689: dload 41
      // 68b: dadd
      // 68c: aload 0
      // 68d: aload 2
      // 68e: aload 48
      // 690: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1392 ]
      // 693: lload 21
      // 695: bipush 4
      // 696: anewarray 247
      // 699: dup_x2
      // 69a: dup_x2
      // 69b: pop
      // 69c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 69f: bipush 3
      // 6a0: swap
      // 6a1: aastore
      // 6a2: dup_x2
      // 6a3: dup_x2
      // 6a4: pop
      // 6a5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 6a8: bipush 2
      // 6a9: swap
      // 6aa: aastore
      // 6ab: dup_x1
      // 6ac: swap
      // 6ad: bipush 1
      // 6ae: swap
      // 6af: aastore
      // 6b0: dup_x1
      // 6b1: swap
      // 6b2: bipush 0
      // 6b3: swap
      // 6b4: aastore
      // 6b5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14044 ]
      // 6b8: lload 3
      // 6b9: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6be: dsub
      // 6bf: aload 0
      // 6c0: lload 28
      // 6c2: aload 2
      // 6c3: dload 43
      // 6c5: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1393 ]
      // 6c8: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1394 ]
      // 6cb: bipush 5
      // 6cc: anewarray 247
      // 6cf: dup_x2
      // 6d0: dup_x2
      // 6d1: pop
      // 6d2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 6d5: bipush 4
      // 6d6: swap
      // 6d7: aastore
      // 6d8: dup_x2
      // 6d9: dup_x2
      // 6da: pop
      // 6db: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 6de: bipush 3
      // 6df: swap
      // 6e0: aastore
      // 6e1: dup_x2
      // 6e2: dup_x2
      // 6e3: pop
      // 6e4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 6e7: bipush 2
      // 6e8: swap
      // 6e9: aastore
      // 6ea: dup_x1
      // 6eb: swap
      // 6ec: bipush 1
      // 6ed: swap
      // 6ee: aastore
      // 6ef: dup_x2
      // 6f0: dup_x2
      // 6f1: pop
      // 6f2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6f5: bipush 0
      // 6f6: swap
      // 6f7: aastore
      // 6f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14045 ]
      // 6fb: lload 3
      // 6fc: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 701: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1395 ]
      // 704: lload 36
      // 706: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14046 ]
      // 709: lload 3
      // 70a: invokedynamic H (JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70f: bipush 7
      // 711: anewarray 247
      // 714: dup_x1
      // 715: swap
      // 716: bipush 6
      // 718: swap
      // 719: aastore
      // 71a: dup_x2
      // 71b: dup_x2
      // 71c: pop
      // 71d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 720: bipush 5
      // 721: swap
      // 722: aastore
      // 723: dup_x2
      // 724: dup_x2
      // 725: pop
      // 726: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 729: bipush 4
      // 72a: swap
      // 72b: aastore
      // 72c: dup_x2
      // 72d: dup_x2
      // 72e: pop
      // 72f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 732: bipush 3
      // 733: swap
      // 734: aastore
      // 735: dup_x2
      // 736: dup_x2
      // 737: pop
      // 738: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 73b: bipush 2
      // 73c: swap
      // 73d: aastore
      // 73e: dup_x1
      // 73f: swap
      // 740: bipush 1
      // 741: swap
      // 742: aastore
      // 743: dup_x1
      // 744: swap
      // 745: bipush 0
      // 746: swap
      // 747: aastore
      // 748: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14047 ]
      // 74b: lload 3
      // 74c: lcmp
      // 74d: ifle 791
      // 750: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14048 ]
      // 753: lload 3
      // 754: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 759: dload 43
      // 75b: iload 38
      // 75d: ifne 86f
      // 760: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1396 ]
      // 763: dadd
      // 764: dstore 43
      // 766: aload 0
      // 767: lload 32
      // 769: aload 2
      // 76a: new dev/krypton/1C
      // 76d: dup
      // 76e: dload 39
      // 770: dload 43
      // 772: dload 41
      // 774: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1397 ]
      // 777: invokespecial dev/krypton/1C.<init> (DDDD)V
      // 77a: bipush 3
      // 77b: anewarray 247
      // 77e: dup_x1
      // 77f: swap
      // 780: bipush 2
      // 781: swap
      // 782: aastore
      // 783: dup_x1
      // 784: swap
      // 785: bipush 1
      // 786: swap
      // 787: aastore
      // 788: dup_x2
      // 789: dup_x2
      // 78a: pop
      // 78b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 78e: bipush 0
      // 78f: swap
      // 790: aastore
      // 791: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14049 ]
      // 794: lload 3
      // 795: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14050 ]
      // 79d: lload 3
      // 79e: lcmp
      // 79f: iflt 870
      // 7a2: dload 43
      // 7a4: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1398 ]
      // 7a7: dadd
      // 7a8: dstore 43
      // 7aa: aload 0
      // 7ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14051 ]
      // 7ae: lload 3
      // 7af: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b4: ifnull 870
      // 7b7: aload 0
      // 7b8: aload 2
      // 7b9: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1640 ]
      // 7bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14052 ]
      // 7bf: lload 3
      // 7c0: lxor
      // 7c1: invokedynamic z (IJ)Ljava/lang/String; bsm=dev/krypton/3V.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c6: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1641 ]
      // 7c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14053 ]
      // 7cc: lload 3
      // 7cd: lxor
      // 7ce: invokedynamic z (IJ)Ljava/lang/String; bsm=dev/krypton/3V.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d3: dload 39
      // 7d5: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1399 ]
      // 7d8: dsub
      // 7d9: dload 43
      // 7db: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1400 ]
      // 7de: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1401 ]
      // 7e1: bipush 0
      // 7e2: bipush 0
      // 7e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14054 ]
      // 7e6: lload 3
      // 7e7: invokedynamic H (JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7ec: aload 0
      // 7ed: iload 5
      // 7ef: i2s
      // 7f0: iload 6
      // 7f2: iload 7
      // 7f4: i2s
      // 7f5: invokedynamic run (Ldev/krypton/3V;SIS)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, dev/krypton/3V.4 (SIS)V, ()V ]
      // 7fa: lload 17
      // 7fc: dup2_x1
      // 7fd: pop2
      // 7fe: bipush 12
      // 800: anewarray 247
      // 803: dup_x1
      // 804: swap
      // 805: bipush 11
      // 807: swap
      // 808: aastore
      // 809: dup_x2
      // 80a: dup_x2
      // 80b: pop
      // 80c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 80f: bipush 10
      // 811: swap
      // 812: aastore
      // 813: dup_x1
      // 814: swap
      // 815: bipush 9
      // 817: swap
      // 818: aastore
      // 819: dup_x1
      // 81a: swap
      // 81b: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 81e: bipush 8
      // 820: swap
      // 821: aastore
      // 822: dup_x1
      // 823: swap
      // 824: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 827: bipush 7
      // 829: swap
      // 82a: aastore
      // 82b: dup_x2
      // 82c: dup_x2
      // 82d: pop
      // 82e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 831: bipush 6
      // 833: swap
      // 834: aastore
      // 835: dup_x2
      // 836: dup_x2
      // 837: pop
      // 838: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 83b: bipush 5
      // 83c: swap
      // 83d: aastore
      // 83e: dup_x2
      // 83f: dup_x2
      // 840: pop
      // 841: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 844: bipush 4
      // 845: swap
      // 846: aastore
      // 847: dup_x2
      // 848: dup_x2
      // 849: pop
      // 84a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 84d: bipush 3
      // 84e: swap
      // 84f: aastore
      // 850: dup_x1
      // 851: swap
      // 852: bipush 2
      // 853: swap
      // 854: aastore
      // 855: dup_x1
      // 856: swap
      // 857: bipush 1
      // 858: swap
      // 859: aastore
      // 85a: dup_x1
      // 85b: swap
      // 85c: bipush 0
      // 85d: swap
      // 85e: aastore
      // 85f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14055 ]
      // 862: lload 3
      // 863: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 868: goto 86f
      // 86b: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 86e: athrow
      // 86f: pop2
      // 870: invokestatic dev/krypton/0Z.5 ()[Ljava/lang/String;
      // 873: ifnonnull 885
      // 876: iinc 38 1
      // 879: iload 38
      // 87b: invokestatic dev/krypton/1Z.8 (I)V
      // 87e: goto 885
      // 881: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 884: athrow
      // 885: return
   }

   private void _/* $VF was: 7*/(Object[] param1) {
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
      // 00a: lstore 4
      // 00c: dup
      // 00d: bipush 1
      // 00e: aaload
      // 00f: checkcast dev/krypton/1C
      // 012: astore 2
      // 013: dup
      // 014: bipush 0
      // 015: aaload
      // 016: checkcast dev/krypton/3h
      // 019: astore 3
      // 01a: pop
      // 01b: getstatic dev/krypton/3V.b J
      // 01e: lload 4
      // 020: lxor
      // 021: lstore 4
      // 023: lload 4
      // 025: dup2
      // 026: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14056 ]
      // 029: lxor
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14057 ]
      // 02d: land
      // 02e: lstore 6
      // 030: dup2
      // 031: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14058 ]
      // 034: lxor
      // 035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14059 ]
      // 038: land
      // 039: lstore 8
      // 03b: dup2
      // 03c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14060 ]
      // 03f: lxor
      // 040: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14061 ]
      // 043: land
      // 044: lstore 10
      // 046: dup2
      // 047: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14062 ]
      // 04a: lxor
      // 04b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14063 ]
      // 04e: land
      // 04f: lstore 12
      // 051: dup2
      // 052: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14064 ]
      // 055: lxor
      // 056: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14065 ]
      // 059: land
      // 05a: lstore 14
      // 05c: pop2
      // 05d: aload 2
      // 05e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14066 ]
      // 061: lload 4
      // 063: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1402 ]
      // 06b: ddiv
      // 06c: dstore 17
      // 06e: invokestatic dev/krypton/1Z.0 ()I
      // 071: aload 2
      // 072: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14067 ]
      // 075: lload 4
      // 077: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1403 ]
      // 07f: ddiv
      // 080: dstore 19
      // 082: istore 16
      // 084: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1404 ]
      // 087: dstore 21
      // 089: bipush -1
      // 08a: istore 23
      // 08c: bipush 0
      // 08d: istore 24
      // 08f: iload 24
      // 091: aload 0
      // 092: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14068 ]
      // 095: lload 4
      // 097: invokedynamic Â (Ljava/lang/Object;JJ)[I bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: arraylength
      // 09d: if_icmpge 1ca
      // 0a0: aload 0
      // 0a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14069 ]
      // 0a4: lload 4
      // 0a6: invokedynamic Â (Ljava/lang/Object;JJ)[I bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: iload 24
      // 0ad: iaload
      // 0ae: istore 25
      // 0b0: iload 16
      // 0b2: lload 4
      // 0b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14070 ]
      // 0b7: lcmp
      // 0b8: ifge 1c7
      // 0bb: ifne 1c5
      // 0be: iload 25
      // 0c0: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1642 ]
      // 0c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14071 ]
      // 0c6: lload 4
      // 0c8: lxor
      // 0c9: invokedynamic q (IJ)I bsm=dev/krypton/3V.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: ishr
      // 0cf: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1643 ]
      // 0d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14072 ]
      // 0d5: lload 4
      // 0d7: lxor
      // 0d8: invokedynamic q (IJ)I bsm=dev/krypton/3V.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: iand
      // 0de: iload 16
      // 0e0: ifne 1d4
      // 0e3: goto 0ea
      // 0e6: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0e9: athrow
      // 0ea: aload 0
      // 0eb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14073 ]
      // 0ee: lload 4
      // 0f0: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14074 ]
      // 0f8: lload 4
      // 0fa: invokedynamic Â (Ljava/lang/Object;JJ)I bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: if_icmpne 1bb
      // 102: goto 109
      // 105: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 108: athrow
      // 109: iload 25
      // 10b: lload 4
      // 10d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14075 ]
      // 110: lcmp
      // 111: ifge 18a
      // 114: iload 16
      // 116: ifne 18a
      // 119: goto 120
      // 11c: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 11f: athrow
      // 120: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1644 ]
      // 123: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14076 ]
      // 126: lload 4
      // 128: lxor
      // 129: invokedynamic q (IJ)I bsm=dev/krypton/3V.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: ishr
      // 12f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1645 ]
      // 132: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14077 ]
      // 135: lload 4
      // 137: lxor
      // 138: invokedynamic q (IJ)I bsm=dev/krypton/3V.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: iand
      // 13e: aload 0
      // 13f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14078 ]
      // 142: lload 4
      // 144: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14079 ]
      // 14c: lload 4
      // 14e: invokedynamic Â (Ljava/lang/Object;JJ)I bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: if_icmpne 1bb
      // 156: goto 15d
      // 159: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 15c: athrow
      // 15d: iload 25
      // 15f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14080 ]
      // 162: lload 4
      // 164: lcmp
      // 165: ifle 1b8
      // 168: iload 16
      // 16a: ifne 1ab
      // 16d: goto 174
      // 170: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 173: athrow
      // 174: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1646 ]
      // 177: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14081 ]
      // 17a: lload 4
      // 17c: lxor
      // 17d: invokedynamic q (IJ)I bsm=dev/krypton/3V.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: iand
      // 183: goto 18a
      // 186: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 189: athrow
      // 18a: aload 0
      // 18b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14082 ]
      // 18e: lload 4
      // 190: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14083 ]
      // 198: lload 4
      // 19a: invokedynamic Â (Ljava/lang/Object;JJ)I bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: if_icmpne 1bb
      // 1a2: iload 24
      // 1a4: goto 1ab
      // 1a7: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1aa: athrow
      // 1ab: istore 23
      // 1ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14084 ]
      // 1b0: lload 4
      // 1b2: lcmp
      // 1b3: iflt 1be
      // 1b6: iload 16
      // 1b8: ifeq 1ca
      // 1bb: iinc 24 1
      // 1be: goto 1c5
      // 1c1: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1c4: athrow
      // 1c5: iload 16
      // 1c7: ifeq 08f
      // 1ca: lload 4
      // 1cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14085 ]
      // 1cf: lcmp
      // 1d0: ifgt 1d6
      // 1d3: bipush 0
      // 1d4: istore 24
      // 1d6: iload 24
      // 1d8: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1647 ]
      // 1db: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14086 ]
      // 1de: lload 4
      // 1e0: lxor
      // 1e1: invokedynamic q (IJ)I bsm=dev/krypton/3V.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e6: if_icmpge 4db
      // 1e9: bipush 0
      // 1ea: lload 4
      // 1ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14087 ]
      // 1ef: lcmp
      // 1f0: ifge 4e6
      // 1f3: iload 16
      // 1f5: ifne 4e6
      // 1f8: istore 25
      // 1fa: iload 25
      // 1fc: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1648 ]
      // 1ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14088 ]
      // 202: lload 4
      // 204: lxor
      // 205: invokedynamic q (IJ)I bsm=dev/krypton/3V.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20a: if_icmpge 4ca
      // 20d: iload 24
      // 20f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1649 ]
      // 212: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14089 ]
      // 215: lload 4
      // 217: lxor
      // 218: invokedynamic q (IJ)I bsm=dev/krypton/3V.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21d: imul
      // 21e: iload 25
      // 220: iadd
      // 221: istore 26
      // 223: aload 2
      // 224: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14090 ]
      // 227: lload 4
      // 229: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22e: iload 25
      // 230: i2d
      // 231: dload 17
      // 233: dmul
      // 234: dadd
      // 235: dstore 27
      // 237: aload 2
      // 238: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14091 ]
      // 23b: lload 4
      // 23d: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 242: lload 4
      // 244: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14092 ]
      // 247: lcmp
      // 248: ifge 257
      // 24b: iload 16
      // 24d: ifne 52d
      // 250: iload 24
      // 252: i2d
      // 253: dload 19
      // 255: dmul
      // 256: dadd
      // 257: dstore 29
      // 259: iload 25
      // 25b: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1650 ]
      // 25e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14093 ]
      // 261: lload 4
      // 263: lxor
      // 264: invokedynamic q (IJ)I bsm=dev/krypton/3V.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 269: if_icmpne 27e
      // 26c: aload 2
      // 26d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14094 ]
      // 270: lload 4
      // 272: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 277: goto 296
      // 27a: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 27d: athrow
      // 27e: aload 2
      // 27f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14095 ]
      // 282: lload 4
      // 284: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 289: iload 25
      // 28b: bipush 1
      // 28c: iadd
      // 28d: i2d
      // 28e: dload 17
      // 290: dmul
      // 291: dadd
      // 292: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1405 ]
      // 295: dadd
      // 296: dstore 31
      // 298: iload 24
      // 29a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1651 ]
      // 29d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14096 ]
      // 2a0: lload 4
      // 2a2: lxor
      // 2a3: invokedynamic q (IJ)I bsm=dev/krypton/3V.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a8: if_icmpne 2bd
      // 2ab: aload 2
      // 2ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14097 ]
      // 2af: lload 4
      // 2b1: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b6: goto 2d5
      // 2b9: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2bc: athrow
      // 2bd: aload 2
      // 2be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14098 ]
      // 2c1: lload 4
      // 2c3: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c8: iload 24
      // 2ca: bipush 1
      // 2cb: iadd
      // 2cc: i2d
      // 2cd: dload 19
      // 2cf: dmul
      // 2d0: dadd
      // 2d1: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1406 ]
      // 2d4: dadd
      // 2d5: dstore 33
      // 2d7: iload 24
      // 2d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14099 ]
      // 2dc: lload 4
      // 2de: lcmp
      // 2df: ifle 2f3
      // 2e2: iload 16
      // 2e4: ifne 2f3
      // 2e7: ifne 2ff
      // 2ea: goto 2f1
      // 2ed: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2f0: athrow
      // 2f1: iload 25
      // 2f3: ifne 2ff
      // 2f6: dload 21
      // 2f8: goto 302
      // 2fb: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2fe: athrow
      // 2ff: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1407 ]
      // 302: dstore 35
      // 304: iload 24
      // 306: lload 4
      // 308: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14100 ]
      // 30b: lcmp
      // 30c: ifgt 320
      // 30f: iload 16
      // 311: ifne 320
      // 314: ifne 33a
      // 317: goto 31e
      // 31a: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 31d: athrow
      // 31e: iload 25
      // 320: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1652 ]
      // 323: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14101 ]
      // 326: lload 4
      // 328: lxor
      // 329: invokedynamic q (IJ)I bsm=dev/krypton/3V.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32e: if_icmpne 33a
      // 331: dload 21
      // 333: goto 33d
      // 336: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 339: athrow
      // 33a: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1408 ]
      // 33d: dstore 37
      // 33f: iload 24
      // 341: lload 4
      // 343: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14102 ]
      // 346: lcmp
      // 347: ifgt 370
      // 34a: iload 16
      // 34c: ifne 370
      // 34f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1653 ]
      // 352: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14103 ]
      // 355: lload 4
      // 357: lxor
      // 358: invokedynamic q (IJ)I bsm=dev/krypton/3V.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35d: if_icmpne 37c
      // 360: goto 367
      // 363: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 366: athrow
      // 367: iload 25
      // 369: goto 370
      // 36c: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 36f: athrow
      // 370: ifne 37c
      // 373: dload 21
      // 375: goto 37f
      // 378: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 37b: athrow
      // 37c: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1409 ]
      // 37f: dstore 39
      // 381: iload 24
      // 383: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14104 ]
      // 386: lload 4
      // 388: lcmp
      // 389: iflt 3b2
      // 38c: iload 16
      // 38e: ifne 3b2
      // 391: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1654 ]
      // 394: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14105 ]
      // 397: lload 4
      // 399: lxor
      // 39a: invokedynamic q (IJ)I bsm=dev/krypton/3V.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39f: if_icmpne 3cc
      // 3a2: goto 3a9
      // 3a5: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3a8: athrow
      // 3a9: iload 25
      // 3ab: goto 3b2
      // 3ae: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3b1: athrow
      // 3b2: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1655 ]
      // 3b5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14106 ]
      // 3b8: lload 4
      // 3ba: lxor
      // 3bb: invokedynamic q (IJ)I bsm=dev/krypton/3V.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c0: if_icmpne 3cc
      // 3c3: dload 21
      // 3c5: goto 3cf
      // 3c8: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3cb: athrow
      // 3cc: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1410 ]
      // 3cf: dstore 41
      // 3d1: iload 16
      // 3d3: aload 0
      // 3d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14107 ]
      // 3d7: lload 4
      // 3d9: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3de: aload 0
      // 3df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14108 ]
      // 3e2: lload 4
      // 3e4: invokedynamic Â (Ljava/lang/Object;JJ)[I bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e9: iload 26
      // 3eb: iaload
      // 3ec: lload 8
      // 3ee: bipush 2
      // 3ef: anewarray 247
      // 3f2: dup_x2
      // 3f3: dup_x2
      // 3f4: pop
      // 3f5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3f8: bipush 1
      // 3f9: swap
      // 3fa: aastore
      // 3fb: dup_x1
      // 3fc: swap
      // 3fd: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 400: bipush 0
      // 401: swap
      // 402: aastore
      // 403: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14109 ]
      // 406: lload 4
      // 408: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40d: lload 10
      // 40f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1656 ]
      // 412: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14110 ]
      // 415: lload 4
      // 417: lxor
      // 418: invokedynamic q (IJ)I bsm=dev/krypton/3V.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41d: bipush 2
      // 41e: anewarray 247
      // 421: dup_x1
      // 422: swap
      // 423: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 426: bipush 1
      // 427: swap
      // 428: aastore
      // 429: dup_x2
      // 42a: dup_x2
      // 42b: pop
      // 42c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 42f: bipush 0
      // 430: swap
      // 431: aastore
      // 432: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14111 ]
      // 435: lload 4
      // 437: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43c: pop
      // 43d: aload 3
      // 43e: aload 0
      // 43f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14112 ]
      // 442: lload 4
      // 444: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 449: dload 27
      // 44b: dload 29
      // 44d: dload 31
      // 44f: dload 33
      // 451: dload 35
      // 453: lload 12
      // 455: dload 37
      // 457: dload 39
      // 459: dload 41
      // 45b: bipush 10
      // 45d: anewarray 247
      // 460: dup_x2
      // 461: dup_x2
      // 462: pop
      // 463: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 466: bipush 9
      // 468: swap
      // 469: aastore
      // 46a: dup_x2
      // 46b: dup_x2
      // 46c: pop
      // 46d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 470: bipush 8
      // 472: swap
      // 473: aastore
      // 474: dup_x2
      // 475: dup_x2
      // 476: pop
      // 477: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 47a: bipush 7
      // 47c: swap
      // 47d: aastore
      // 47e: dup_x2
      // 47f: dup_x2
      // 480: pop
      // 481: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 484: bipush 6
      // 486: swap
      // 487: aastore
      // 488: dup_x2
      // 489: dup_x2
      // 48a: pop
      // 48b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 48e: bipush 5
      // 48f: swap
      // 490: aastore
      // 491: dup_x2
      // 492: dup_x2
      // 493: pop
      // 494: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 497: bipush 4
      // 498: swap
      // 499: aastore
      // 49a: dup_x2
      // 49b: dup_x2
      // 49c: pop
      // 49d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4a0: bipush 3
      // 4a1: swap
      // 4a2: aastore
      // 4a3: dup_x2
      // 4a4: dup_x2
      // 4a5: pop
      // 4a6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4a9: bipush 2
      // 4aa: swap
      // 4ab: aastore
      // 4ac: dup_x2
      // 4ad: dup_x2
      // 4ae: pop
      // 4af: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4b2: bipush 1
      // 4b3: swap
      // 4b4: aastore
      // 4b5: dup_x1
      // 4b6: swap
      // 4b7: bipush 0
      // 4b8: swap
      // 4b9: aastore
      // 4ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14113 ]
      // 4bd: lload 4
      // 4bf: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c4: iinc 25 1
      // 4c7: ifeq 1fa
      // 4ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14114 ]
      // 4cd: lload 4
      // 4cf: lcmp
      // 4d0: iflt 783
      // 4d3: iinc 24 1
      // 4d6: iload 16
      // 4d8: ifeq 1d6
      // 4db: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14115 ]
      // 4de: lload 4
      // 4e0: lcmp
      // 4e1: iflt 783
      // 4e4: iload 23
      // 4e6: iload 16
      // 4e8: ifne 519
      // 4eb: iflt 71f
      // 4ee: goto 4f5
      // 4f1: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4f4: athrow
      // 4f5: iload 23
      // 4f7: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1657 ]
      // 4fa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14116 ]
      // 4fd: lload 4
      // 4ff: lxor
      // 500: invokedynamic q (IJ)I bsm=dev/krypton/3V.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 505: idiv
      // 506: istore 24
      // 508: iload 23
      // 50a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1658 ]
      // 50d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14117 ]
      // 510: lload 4
      // 512: lxor
      // 513: invokedynamic q (IJ)I bsm=dev/krypton/3V.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 518: irem
      // 519: istore 25
      // 51b: aload 2
      // 51c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14118 ]
      // 51f: lload 4
      // 521: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 526: iload 25
      // 528: i2d
      // 529: dload 17
      // 52b: dmul
      // 52c: dadd
      // 52d: dstore 26
      // 52f: aload 2
      // 530: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14119 ]
      // 533: lload 4
      // 535: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53a: iload 24
      // 53c: i2d
      // 53d: dload 19
      // 53f: dmul
      // 540: dadd
      // 541: dstore 28
      // 543: aload 3
      // 544: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14120 ]
      // 547: lload 4
      // 549: invokedynamic H (JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54e: dload 26
      // 550: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1411 ]
      // 553: dsub
      // 554: dload 28
      // 556: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1412 ]
      // 559: dsub
      // 55a: dload 26
      // 55c: dload 17
      // 55e: dadd
      // 55f: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1413 ]
      // 562: dadd
      // 563: dload 28
      // 565: dload 19
      // 567: dadd
      // 568: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1414 ]
      // 56b: dadd
      // 56c: lload 6
      // 56e: dup2_x2
      // 56f: pop2
      // 570: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1415 ]
      // 573: bipush 7
      // 575: anewarray 247
      // 578: dup_x2
      // 579: dup_x2
      // 57a: pop
      // 57b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 57e: bipush 6
      // 580: swap
      // 581: aastore
      // 582: dup_x2
      // 583: dup_x2
      // 584: pop
      // 585: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 588: bipush 5
      // 589: swap
      // 58a: aastore
      // 58b: dup_x2
      // 58c: dup_x2
      // 58d: pop
      // 58e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 591: bipush 4
      // 592: swap
      // 593: aastore
      // 594: dup_x2
      // 595: dup_x2
      // 596: pop
      // 597: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 59a: bipush 3
      // 59b: swap
      // 59c: aastore
      // 59d: dup_x2
      // 59e: dup_x2
      // 59f: pop
      // 5a0: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5a3: bipush 2
      // 5a4: swap
      // 5a5: aastore
      // 5a6: dup_x2
      // 5a7: dup_x2
      // 5a8: pop
      // 5a9: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5ac: bipush 1
      // 5ad: swap
      // 5ae: aastore
      // 5af: dup_x1
      // 5b0: swap
      // 5b1: bipush 0
      // 5b2: swap
      // 5b3: aastore
      // 5b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14121 ]
      // 5b7: lload 4
      // 5b9: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5be: aload 3
      // 5bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14122 ]
      // 5c2: lload 4
      // 5c4: invokedynamic H (JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c9: dload 26
      // 5cb: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1416 ]
      // 5ce: dsub
      // 5cf: dload 28
      // 5d1: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1417 ]
      // 5d4: dsub
      // 5d5: dload 26
      // 5d7: dload 17
      // 5d9: dadd
      // 5da: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1418 ]
      // 5dd: dadd
      // 5de: dload 28
      // 5e0: dload 19
      // 5e2: dadd
      // 5e3: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1419 ]
      // 5e6: dadd
      // 5e7: lload 6
      // 5e9: dup2_x2
      // 5ea: pop2
      // 5eb: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1420 ]
      // 5ee: bipush 7
      // 5f0: anewarray 247
      // 5f3: dup_x2
      // 5f4: dup_x2
      // 5f5: pop
      // 5f6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5f9: bipush 6
      // 5fb: swap
      // 5fc: aastore
      // 5fd: dup_x2
      // 5fe: dup_x2
      // 5ff: pop
      // 600: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 603: bipush 5
      // 604: swap
      // 605: aastore
      // 606: dup_x2
      // 607: dup_x2
      // 608: pop
      // 609: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 60c: bipush 4
      // 60d: swap
      // 60e: aastore
      // 60f: dup_x2
      // 610: dup_x2
      // 611: pop
      // 612: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 615: bipush 3
      // 616: swap
      // 617: aastore
      // 618: dup_x2
      // 619: dup_x2
      // 61a: pop
      // 61b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 61e: bipush 2
      // 61f: swap
      // 620: aastore
      // 621: dup_x2
      // 622: dup_x2
      // 623: pop
      // 624: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 627: bipush 1
      // 628: swap
      // 629: aastore
      // 62a: dup_x1
      // 62b: swap
      // 62c: bipush 0
      // 62d: swap
      // 62e: aastore
      // 62f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14123 ]
      // 632: lload 4
      // 634: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 639: aload 0
      // 63a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14124 ]
      // 63d: lload 4
      // 63f: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 644: aload 0
      // 645: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14125 ]
      // 648: lload 4
      // 64a: invokedynamic Â (Ljava/lang/Object;JJ)[I bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64f: iload 23
      // 651: iaload
      // 652: lload 8
      // 654: bipush 2
      // 655: anewarray 247
      // 658: dup_x2
      // 659: dup_x2
      // 65a: pop
      // 65b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 65e: bipush 1
      // 65f: swap
      // 660: aastore
      // 661: dup_x1
      // 662: swap
      // 663: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 666: bipush 0
      // 667: swap
      // 668: aastore
      // 669: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14126 ]
      // 66c: lload 4
      // 66e: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 673: lload 10
      // 675: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1659 ]
      // 678: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14127 ]
      // 67b: lload 4
      // 67d: lxor
      // 67e: invokedynamic q (IJ)I bsm=dev/krypton/3V.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 683: bipush 2
      // 684: anewarray 247
      // 687: dup_x1
      // 688: swap
      // 689: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 68c: bipush 1
      // 68d: swap
      // 68e: aastore
      // 68f: dup_x2
      // 690: dup_x2
      // 691: pop
      // 692: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 695: bipush 0
      // 696: swap
      // 697: aastore
      // 698: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14128 ]
      // 69b: lload 4
      // 69d: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a2: pop
      // 6a3: aload 3
      // 6a4: aload 0
      // 6a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14129 ]
      // 6a8: lload 4
      // 6aa: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6af: dload 26
      // 6b1: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1421 ]
      // 6b4: dadd
      // 6b5: dload 28
      // 6b7: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1422 ]
      // 6ba: dadd
      // 6bb: dload 26
      // 6bd: dload 17
      // 6bf: dadd
      // 6c0: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1423 ]
      // 6c3: dsub
      // 6c4: dload 28
      // 6c6: dload 19
      // 6c8: dadd
      // 6c9: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1424 ]
      // 6cc: dsub
      // 6cd: lload 6
      // 6cf: dup2_x2
      // 6d0: pop2
      // 6d1: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1425 ]
      // 6d4: bipush 7
      // 6d6: anewarray 247
      // 6d9: dup_x2
      // 6da: dup_x2
      // 6db: pop
      // 6dc: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 6df: bipush 6
      // 6e1: swap
      // 6e2: aastore
      // 6e3: dup_x2
      // 6e4: dup_x2
      // 6e5: pop
      // 6e6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 6e9: bipush 5
      // 6ea: swap
      // 6eb: aastore
      // 6ec: dup_x2
      // 6ed: dup_x2
      // 6ee: pop
      // 6ef: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6f2: bipush 4
      // 6f3: swap
      // 6f4: aastore
      // 6f5: dup_x2
      // 6f6: dup_x2
      // 6f7: pop
      // 6f8: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 6fb: bipush 3
      // 6fc: swap
      // 6fd: aastore
      // 6fe: dup_x2
      // 6ff: dup_x2
      // 700: pop
      // 701: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 704: bipush 2
      // 705: swap
      // 706: aastore
      // 707: dup_x2
      // 708: dup_x2
      // 709: pop
      // 70a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 70d: bipush 1
      // 70e: swap
      // 70f: aastore
      // 710: dup_x1
      // 711: swap
      // 712: bipush 0
      // 713: swap
      // 714: aastore
      // 715: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14130 ]
      // 718: lload 4
      // 71a: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71f: aload 0
      // 720: aload 3
      // 721: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1660 ]
      // 724: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14131 ]
      // 727: lload 4
      // 729: lxor
      // 72a: invokedynamic z (IJ)Ljava/lang/String; bsm=dev/krypton/3V.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72f: lload 14
      // 731: aload 2
      // 732: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1426 ]
      // 735: aconst_null
      // 736: aconst_null
      // 737: aconst_null
      // 738: bipush 0
      // 739: bipush 9
      // 73b: anewarray 247
      // 73e: dup_x1
      // 73f: swap
      // 740: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 743: bipush 8
      // 745: swap
      // 746: aastore
      // 747: dup_x1
      // 748: swap
      // 749: bipush 7
      // 74b: swap
      // 74c: aastore
      // 74d: dup_x1
      // 74e: swap
      // 74f: bipush 6
      // 751: swap
      // 752: aastore
      // 753: dup_x1
      // 754: swap
      // 755: bipush 5
      // 756: swap
      // 757: aastore
      // 758: dup_x2
      // 759: dup_x2
      // 75a: pop
      // 75b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 75e: bipush 4
      // 75f: swap
      // 760: aastore
      // 761: dup_x1
      // 762: swap
      // 763: bipush 3
      // 764: swap
      // 765: aastore
      // 766: dup_x2
      // 767: dup_x2
      // 768: pop
      // 769: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 76c: bipush 2
      // 76d: swap
      // 76e: aastore
      // 76f: dup_x1
      // 770: swap
      // 771: bipush 1
      // 772: swap
      // 773: aastore
      // 774: dup_x1
      // 775: swap
      // 776: bipush 0
      // 777: swap
      // 778: aastore
      // 779: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14132 ]
      // 77c: lload 4
      // 77e: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 783: return
   }

   private void _K/* $VF was: 4K*/(Object[] param1) {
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
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 4
      // 00c: dup
      // 00d: bipush 2
      // 00e: aaload
      // 00f: checkcast dev/krypton/1C
      // 012: astore 2
      // 013: dup
      // 014: bipush 1
      // 015: aaload
      // 016: checkcast dev/krypton/3h
      // 019: astore 3
      // 01a: pop
      // 01b: getstatic dev/krypton/3V.b J
      // 01e: lload 4
      // 020: lxor
      // 021: lstore 4
      // 023: lload 4
      // 025: dup2
      // 026: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14133 ]
      // 029: lxor
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14134 ]
      // 02d: land
      // 02e: lstore 6
      // 030: dup2
      // 031: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14135 ]
      // 034: lxor
      // 035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14136 ]
      // 038: land
      // 039: lstore 8
      // 03b: dup2
      // 03c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14137 ]
      // 03f: lxor
      // 040: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14138 ]
      // 043: land
      // 044: lstore 10
      // 046: dup2
      // 047: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14139 ]
      // 04a: lxor
      // 04b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14140 ]
      // 04e: land
      // 04f: lstore 12
      // 051: dup2
      // 052: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14141 ]
      // 055: lxor
      // 056: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14142 ]
      // 059: land
      // 05a: lstore 14
      // 05c: dup2
      // 05d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14143 ]
      // 060: lxor
      // 061: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14144 ]
      // 064: land
      // 065: lstore 16
      // 067: dup2
      // 068: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14145 ]
      // 06b: lxor
      // 06c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14146 ]
      // 06f: land
      // 070: lstore 18
      // 072: dup2
      // 073: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14147 ]
      // 076: lxor
      // 077: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14148 ]
      // 07a: land
      // 07b: lstore 20
      // 07d: dup2
      // 07e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14149 ]
      // 081: lxor
      // 082: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14150 ]
      // 085: land
      // 086: lstore 22
      // 088: pop2
      // 089: aload 0
      // 08a: new dev/krypton/1C
      // 08d: dup
      // 08e: aload 2
      // 08f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14151 ]
      // 092: lload 4
      // 094: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: aload 2
      // 09a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14152 ]
      // 09d: lload 4
      // 09f: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: aload 2
      // 0a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14153 ]
      // 0a8: lload 4
      // 0aa: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: aload 2
      // 0b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14154 ]
      // 0b3: lload 4
      // 0b5: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1427 ]
      // 0bd: dsub
      // 0be: invokespecial dev/krypton/1C.<init> (DDDD)V
      // 0c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14155 ]
      // 0c4: lload 4
      // 0c6: invokedynamic Ç (Ljava/lang/Object;Ldev/krypton/1C;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: aload 3
      // 0cc: aload 0
      // 0cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14156 ]
      // 0d0: lload 4
      // 0d2: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14157 ]
      // 0da: lload 4
      // 0dc: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: aload 0
      // 0e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14158 ]
      // 0e5: lload 4
      // 0e7: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14159 ]
      // 0ef: lload 4
      // 0f1: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: aload 0
      // 0f7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14160 ]
      // 0fa: lload 4
      // 0fc: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14161 ]
      // 104: lload 4
      // 106: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: lload 8
      // 10d: dup2_x2
      // 10e: pop2
      // 10f: aload 0
      // 110: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14162 ]
      // 113: lload 4
      // 115: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14163 ]
      // 11d: lload 4
      // 11f: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: aload 0
      // 125: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14164 ]
      // 128: lload 4
      // 12a: invokedynamic Â (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12f: bipush 6
      // 131: anewarray 247
      // 134: dup_x2
      // 135: dup_x2
      // 136: pop
      // 137: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 13a: bipush 5
      // 13b: swap
      // 13c: aastore
      // 13d: dup_x2
      // 13e: dup_x2
      // 13f: pop
      // 140: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 143: bipush 4
      // 144: swap
      // 145: aastore
      // 146: dup_x2
      // 147: dup_x2
      // 148: pop
      // 149: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 14c: bipush 3
      // 14d: swap
      // 14e: aastore
      // 14f: dup_x2
      // 150: dup_x2
      // 151: pop
      // 152: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 155: bipush 2
      // 156: swap
      // 157: aastore
      // 158: dup_x2
      // 159: dup_x2
      // 15a: pop
      // 15b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 15e: bipush 1
      // 15f: swap
      // 160: aastore
      // 161: dup_x2
      // 162: dup_x2
      // 163: pop
      // 164: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 167: bipush 0
      // 168: swap
      // 169: aastore
      // 16a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14165 ]
      // 16d: lload 4
      // 16f: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: invokestatic dev/krypton/1Z.0 ()I
      // 177: aload 3
      // 178: aload 0
      // 179: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14166 ]
      // 17c: lload 4
      // 17e: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 183: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14167 ]
      // 186: lload 4
      // 188: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18d: aload 0
      // 18e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14168 ]
      // 191: lload 4
      // 193: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 198: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14169 ]
      // 19b: lload 4
      // 19d: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a2: aload 0
      // 1a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14170 ]
      // 1a6: lload 4
      // 1a8: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14171 ]
      // 1b0: lload 4
      // 1b2: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b7: aload 0
      // 1b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14172 ]
      // 1bb: lload 4
      // 1bd: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14173 ]
      // 1c5: lload 4
      // 1c7: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1428 ]
      // 1cf: dadd
      // 1d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14174 ]
      // 1d3: lload 4
      // 1d5: invokedynamic H (JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1da: lload 6
      // 1dc: bipush 6
      // 1de: anewarray 247
      // 1e1: dup_x2
      // 1e2: dup_x2
      // 1e3: pop
      // 1e4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1e7: bipush 5
      // 1e8: swap
      // 1e9: aastore
      // 1ea: dup_x1
      // 1eb: swap
      // 1ec: bipush 4
      // 1ed: swap
      // 1ee: aastore
      // 1ef: dup_x2
      // 1f0: dup_x2
      // 1f1: pop
      // 1f2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1f5: bipush 3
      // 1f6: swap
      // 1f7: aastore
      // 1f8: dup_x2
      // 1f9: dup_x2
      // 1fa: pop
      // 1fb: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1fe: bipush 2
      // 1ff: swap
      // 200: aastore
      // 201: dup_x2
      // 202: dup_x2
      // 203: pop
      // 204: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 207: bipush 1
      // 208: swap
      // 209: aastore
      // 20a: dup_x2
      // 20b: dup_x2
      // 20c: pop
      // 20d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 210: bipush 0
      // 211: swap
      // 212: aastore
      // 213: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14175 ]
      // 216: lload 4
      // 218: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21d: aload 3
      // 21e: aload 0
      // 21f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14176 ]
      // 222: lload 4
      // 224: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 229: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14177 ]
      // 22c: lload 4
      // 22e: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 233: aload 0
      // 234: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14178 ]
      // 237: lload 4
      // 239: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14179 ]
      // 241: lload 4
      // 243: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 248: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1429 ]
      // 24b: dsub
      // 24c: aload 0
      // 24d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14180 ]
      // 250: lload 4
      // 252: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 257: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14181 ]
      // 25a: lload 4
      // 25c: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 261: aload 0
      // 262: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14182 ]
      // 265: lload 4
      // 267: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14183 ]
      // 26f: lload 4
      // 271: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 276: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14184 ]
      // 279: lload 4
      // 27b: invokedynamic H (JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 280: lload 6
      // 282: bipush 6
      // 284: anewarray 247
      // 287: dup_x2
      // 288: dup_x2
      // 289: pop
      // 28a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 28d: bipush 5
      // 28e: swap
      // 28f: aastore
      // 290: dup_x1
      // 291: swap
      // 292: bipush 4
      // 293: swap
      // 294: aastore
      // 295: dup_x2
      // 296: dup_x2
      // 297: pop
      // 298: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 29b: bipush 3
      // 29c: swap
      // 29d: aastore
      // 29e: dup_x2
      // 29f: dup_x2
      // 2a0: pop
      // 2a1: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2a4: bipush 2
      // 2a5: swap
      // 2a6: aastore
      // 2a7: dup_x2
      // 2a8: dup_x2
      // 2a9: pop
      // 2aa: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2ad: bipush 1
      // 2ae: swap
      // 2af: aastore
      // 2b0: dup_x2
      // 2b1: dup_x2
      // 2b2: pop
      // 2b3: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2b6: bipush 0
      // 2b7: swap
      // 2b8: aastore
      // 2b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14185 ]
      // 2bc: lload 4
      // 2be: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c3: aload 3
      // 2c4: aload 0
      // 2c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14186 ]
      // 2c8: lload 4
      // 2ca: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14187 ]
      // 2d2: lload 4
      // 2d4: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d9: aload 0
      // 2da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14188 ]
      // 2dd: lload 4
      // 2df: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14189 ]
      // 2e7: lload 4
      // 2e9: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ee: aload 0
      // 2ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14190 ]
      // 2f2: lload 4
      // 2f4: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14191 ]
      // 2fc: lload 4
      // 2fe: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 303: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1430 ]
      // 306: dadd
      // 307: aload 0
      // 308: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14192 ]
      // 30b: lload 4
      // 30d: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 312: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14193 ]
      // 315: lload 4
      // 317: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14194 ]
      // 31f: lload 4
      // 321: invokedynamic H (JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 326: lload 6
      // 328: bipush 6
      // 32a: anewarray 247
      // 32d: dup_x2
      // 32e: dup_x2
      // 32f: pop
      // 330: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 333: bipush 5
      // 334: swap
      // 335: aastore
      // 336: dup_x1
      // 337: swap
      // 338: bipush 4
      // 339: swap
      // 33a: aastore
      // 33b: dup_x2
      // 33c: dup_x2
      // 33d: pop
      // 33e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 341: bipush 3
      // 342: swap
      // 343: aastore
      // 344: dup_x2
      // 345: dup_x2
      // 346: pop
      // 347: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 34a: bipush 2
      // 34b: swap
      // 34c: aastore
      // 34d: dup_x2
      // 34e: dup_x2
      // 34f: pop
      // 350: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 353: bipush 1
      // 354: swap
      // 355: aastore
      // 356: dup_x2
      // 357: dup_x2
      // 358: pop
      // 359: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 35c: bipush 0
      // 35d: swap
      // 35e: aastore
      // 35f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14195 ]
      // 362: lload 4
      // 364: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 369: aload 3
      // 36a: aload 0
      // 36b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14196 ]
      // 36e: lload 4
      // 370: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 375: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14197 ]
      // 378: lload 4
      // 37a: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37f: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1431 ]
      // 382: dsub
      // 383: aload 0
      // 384: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14198 ]
      // 387: lload 4
      // 389: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14199 ]
      // 391: lload 4
      // 393: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 398: aload 0
      // 399: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14200 ]
      // 39c: lload 4
      // 39e: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14201 ]
      // 3a6: lload 4
      // 3a8: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ad: aload 0
      // 3ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14202 ]
      // 3b1: lload 4
      // 3b3: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14203 ]
      // 3bb: lload 4
      // 3bd: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14204 ]
      // 3c5: lload 4
      // 3c7: invokedynamic H (JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3cc: lload 6
      // 3ce: bipush 6
      // 3d0: anewarray 247
      // 3d3: dup_x2
      // 3d4: dup_x2
      // 3d5: pop
      // 3d6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3d9: bipush 5
      // 3da: swap
      // 3db: aastore
      // 3dc: dup_x1
      // 3dd: swap
      // 3de: bipush 4
      // 3df: swap
      // 3e0: aastore
      // 3e1: dup_x2
      // 3e2: dup_x2
      // 3e3: pop
      // 3e4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3e7: bipush 3
      // 3e8: swap
      // 3e9: aastore
      // 3ea: dup_x2
      // 3eb: dup_x2
      // 3ec: pop
      // 3ed: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3f0: bipush 2
      // 3f1: swap
      // 3f2: aastore
      // 3f3: dup_x2
      // 3f4: dup_x2
      // 3f5: pop
      // 3f6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3f9: bipush 1
      // 3fa: swap
      // 3fb: aastore
      // 3fc: dup_x2
      // 3fd: dup_x2
      // 3fe: pop
      // 3ff: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 402: bipush 0
      // 403: swap
      // 404: aastore
      // 405: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14205 ]
      // 408: lload 4
      // 40a: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40f: aload 0
      // 410: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14206 ]
      // 413: lload 4
      // 415: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14207 ]
      // 41d: lload 4
      // 41f: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 424: aload 0
      // 425: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14208 ]
      // 428: lload 4
      // 42a: invokedynamic Â (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42f: aload 0
      // 430: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14209 ]
      // 433: lload 4
      // 435: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14210 ]
      // 43d: lload 4
      // 43f: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 444: dmul
      // 445: dadd
      // 446: dstore 25
      // 448: aload 0
      // 449: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14211 ]
      // 44c: lload 4
      // 44e: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 453: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14212 ]
      // 456: lload 4
      // 458: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45d: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1432 ]
      // 460: aload 0
      // 461: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14213 ]
      // 464: lload 4
      // 466: invokedynamic Â (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46b: dsub
      // 46c: aload 0
      // 46d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14214 ]
      // 470: lload 4
      // 472: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 477: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14215 ]
      // 47a: lload 4
      // 47c: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 481: dmul
      // 482: dadd
      // 483: dstore 27
      // 485: aload 0
      // 486: aload 3
      // 487: dload 25
      // 489: dload 27
      // 48b: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1433 ]
      // 48e: aload 0
      // 48f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14216 ]
      // 492: lload 4
      // 494: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 499: aload 0
      // 49a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14217 ]
      // 49d: lload 4
      // 49f: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a4: lload 10
      // 4a6: bipush 2
      // 4a7: anewarray 247
      // 4aa: dup_x2
      // 4ab: dup_x2
      // 4ac: pop
      // 4ad: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4b0: bipush 1
      // 4b1: swap
      // 4b2: aastore
      // 4b3: dup_x1
      // 4b4: swap
      // 4b5: bipush 0
      // 4b6: swap
      // 4b7: aastore
      // 4b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14218 ]
      // 4bb: lload 4
      // 4bd: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c2: lload 12
      // 4c4: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1661 ]
      // 4c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14219 ]
      // 4ca: lload 4
      // 4cc: lxor
      // 4cd: invokedynamic q (IJ)I bsm=dev/krypton/3V.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d2: bipush 2
      // 4d3: anewarray 247
      // 4d6: dup_x1
      // 4d7: swap
      // 4d8: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4db: bipush 1
      // 4dc: swap
      // 4dd: aastore
      // 4de: dup_x2
      // 4df: dup_x2
      // 4e0: pop
      // 4e1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4e4: bipush 0
      // 4e5: swap
      // 4e6: aastore
      // 4e7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14220 ]
      // 4ea: lload 4
      // 4ec: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f1: lload 16
      // 4f3: dup2_x1
      // 4f4: pop2
      // 4f5: bipush 6
      // 4f7: anewarray 247
      // 4fa: dup_x1
      // 4fb: swap
      // 4fc: bipush 5
      // 4fd: swap
      // 4fe: aastore
      // 4ff: dup_x2
      // 500: dup_x2
      // 501: pop
      // 502: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 505: bipush 4
      // 506: swap
      // 507: aastore
      // 508: dup_x2
      // 509: dup_x2
      // 50a: pop
      // 50b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 50e: bipush 3
      // 50f: swap
      // 510: aastore
      // 511: dup_x2
      // 512: dup_x2
      // 513: pop
      // 514: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 517: bipush 2
      // 518: swap
      // 519: aastore
      // 51a: dup_x2
      // 51b: dup_x2
      // 51c: pop
      // 51d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 520: bipush 1
      // 521: swap
      // 522: aastore
      // 523: dup_x1
      // 524: swap
      // 525: bipush 0
      // 526: swap
      // 527: aastore
      // 528: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14221 ]
      // 52b: lload 4
      // 52d: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 532: aload 0
      // 533: aload 3
      // 534: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1662 ]
      // 537: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14222 ]
      // 53a: lload 4
      // 53c: lxor
      // 53d: invokedynamic z (IJ)Ljava/lang/String; bsm=dev/krypton/3V.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 542: aload 0
      // 543: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14223 ]
      // 546: lload 4
      // 548: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54d: lload 22
      // 54f: dup2_x1
      // 550: pop2
      // 551: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1434 ]
      // 554: aconst_null
      // 555: aconst_null
      // 556: aconst_null
      // 557: bipush 0
      // 558: bipush 9
      // 55a: anewarray 247
      // 55d: dup_x1
      // 55e: swap
      // 55f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 562: bipush 8
      // 564: swap
      // 565: aastore
      // 566: dup_x1
      // 567: swap
      // 568: bipush 7
      // 56a: swap
      // 56b: aastore
      // 56c: dup_x1
      // 56d: swap
      // 56e: bipush 6
      // 570: swap
      // 571: aastore
      // 572: dup_x1
      // 573: swap
      // 574: bipush 5
      // 575: swap
      // 576: aastore
      // 577: dup_x2
      // 578: dup_x2
      // 579: pop
      // 57a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 57d: bipush 4
      // 57e: swap
      // 57f: aastore
      // 580: dup_x1
      // 581: swap
      // 582: bipush 3
      // 583: swap
      // 584: aastore
      // 585: dup_x2
      // 586: dup_x2
      // 587: pop
      // 588: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 58b: bipush 2
      // 58c: swap
      // 58d: aastore
      // 58e: dup_x1
      // 58f: swap
      // 590: bipush 1
      // 591: swap
      // 592: aastore
      // 593: dup_x1
      // 594: swap
      // 595: bipush 0
      // 596: swap
      // 597: aastore
      // 598: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14224 ]
      // 59b: lload 4
      // 59d: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a2: aload 0
      // 5a3: new dev/krypton/1C
      // 5a6: dup
      // 5a7: aload 2
      // 5a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14225 ]
      // 5ab: lload 4
      // 5ad: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b2: aload 2
      // 5b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14226 ]
      // 5b6: lload 4
      // 5b8: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5bd: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1435 ]
      // 5c0: dsub
      // 5c1: aload 2
      // 5c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14227 ]
      // 5c5: lload 4
      // 5c7: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5cc: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1436 ]
      // 5cf: invokespecial dev/krypton/1C.<init> (DDDD)V
      // 5d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14228 ]
      // 5d5: lload 4
      // 5d7: invokedynamic Ç (Ljava/lang/Object;Ldev/krypton/1C;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5dc: aload 0
      // 5dd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14229 ]
      // 5e0: lload 4
      // 5e2: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14230 ]
      // 5ea: lload 4
      // 5ec: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f1: dstore 29
      // 5f3: aload 0
      // 5f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14231 ]
      // 5f7: lload 4
      // 5f9: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5fe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14232 ]
      // 601: lload 4
      // 603: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 608: dload 29
      // 60a: dsub
      // 60b: dstore 31
      // 60d: istore 24
      // 60f: bipush 0
      // 610: istore 33
      // 612: iload 33
      // 614: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1663 ]
      // 617: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14233 ]
      // 61a: lload 4
      // 61c: lxor
      // 61d: invokedynamic q (IJ)I bsm=dev/krypton/3V.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 622: if_icmpge 90e
      // 625: aload 0
      // 626: iload 24
      // 628: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14234 ]
      // 62b: lload 4
      // 62d: lcmp
      // 62e: iflt 636
      // 631: ifne 918
      // 634: iload 24
      // 636: ifne 79e
      // 639: goto 640
      // 63c: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 63f: athrow
      // 640: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14235 ]
      // 643: lload 4
      // 645: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64a: iload 33
      // 64c: i2f
      // 64d: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 179 ]
      // 650: fdiv
      // 651: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 180 ]
      // 654: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 181 ]
      // 657: lload 20
      // 659: bipush 4
      // 65a: anewarray 247
      // 65d: dup_x2
      // 65e: dup_x2
      // 65f: pop
      // 660: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 663: bipush 3
      // 664: swap
      // 665: aastore
      // 666: dup_x1
      // 667: swap
      // 668: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 66b: bipush 2
      // 66c: swap
      // 66d: aastore
      // 66e: dup_x1
      // 66f: swap
      // 670: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 673: bipush 1
      // 674: swap
      // 675: aastore
      // 676: dup_x1
      // 677: swap
      // 678: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 67b: bipush 0
      // 67c: swap
      // 67d: aastore
      // 67e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14236 ]
      // 681: lload 4
      // 683: invokedynamic l (Ljava/lang/Object;JJ)I bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 688: lload 14
      // 68a: bipush 2
      // 68b: anewarray 247
      // 68e: dup_x2
      // 68f: dup_x2
      // 690: pop
      // 691: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 694: bipush 1
      // 695: swap
      // 696: aastore
      // 697: dup_x1
      // 698: swap
      // 699: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 69c: bipush 0
      // 69d: swap
      // 69e: aastore
      // 69f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14237 ]
      // 6a2: lload 4
      // 6a4: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a9: lload 12
      // 6ab: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1664 ]
      // 6ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14238 ]
      // 6b1: lload 4
      // 6b3: lxor
      // 6b4: invokedynamic q (IJ)I bsm=dev/krypton/3V.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b9: bipush 2
      // 6ba: anewarray 247
      // 6bd: dup_x1
      // 6be: swap
      // 6bf: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 6c2: bipush 1
      // 6c3: swap
      // 6c4: aastore
      // 6c5: dup_x2
      // 6c6: dup_x2
      // 6c7: pop
      // 6c8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6cb: bipush 0
      // 6cc: swap
      // 6cd: aastore
      // 6ce: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14239 ]
      // 6d1: lload 4
      // 6d3: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d8: pop
      // 6d9: aload 0
      // 6da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14240 ]
      // 6dd: lload 4
      // 6df: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e4: iload 33
      // 6e6: bipush 1
      // 6e7: iadd
      // 6e8: i2f
      // 6e9: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 182 ]
      // 6ec: fdiv
      // 6ed: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 183 ]
      // 6f0: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 184 ]
      // 6f3: lload 20
      // 6f5: bipush 4
      // 6f6: anewarray 247
      // 6f9: dup_x2
      // 6fa: dup_x2
      // 6fb: pop
      // 6fc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6ff: bipush 3
      // 700: swap
      // 701: aastore
      // 702: dup_x1
      // 703: swap
      // 704: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 707: bipush 2
      // 708: swap
      // 709: aastore
      // 70a: dup_x1
      // 70b: swap
      // 70c: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 70f: bipush 1
      // 710: swap
      // 711: aastore
      // 712: dup_x1
      // 713: swap
      // 714: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 717: bipush 0
      // 718: swap
      // 719: aastore
      // 71a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14241 ]
      // 71d: lload 4
      // 71f: invokedynamic l (Ljava/lang/Object;JJ)I bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 724: lload 14
      // 726: bipush 2
      // 727: anewarray 247
      // 72a: dup_x2
      // 72b: dup_x2
      // 72c: pop
      // 72d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 730: bipush 1
      // 731: swap
      // 732: aastore
      // 733: dup_x1
      // 734: swap
      // 735: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 738: bipush 0
      // 739: swap
      // 73a: aastore
      // 73b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14242 ]
      // 73e: lload 4
      // 740: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 745: lload 12
      // 747: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1665 ]
      // 74a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14243 ]
      // 74d: lload 4
      // 74f: lxor
      // 750: invokedynamic q (IJ)I bsm=dev/krypton/3V.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 755: bipush 2
      // 756: anewarray 247
      // 759: dup_x1
      // 75a: swap
      // 75b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 75e: bipush 1
      // 75f: swap
      // 760: aastore
      // 761: dup_x2
      // 762: dup_x2
      // 763: pop
      // 764: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 767: bipush 0
      // 768: swap
      // 769: aastore
      // 76a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14244 ]
      // 76d: lload 4
      // 76f: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 774: pop
      // 775: iload 33
      // 777: ifne 79d
      // 77a: goto 781
      // 77d: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 780: athrow
      // 781: aload 0
      // 782: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14245 ]
      // 785: lload 4
      // 787: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14246 ]
      // 78f: lload 4
      // 791: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 796: goto 7c4
      // 799: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 79c: athrow
      // 79d: aload 0
      // 79e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14247 ]
      // 7a1: lload 4
      // 7a3: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14248 ]
      // 7ab: lload 4
      // 7ad: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b2: dload 29
      // 7b4: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1437 ]
      // 7b7: ddiv
      // 7b8: dadd
      // 7b9: dload 31
      // 7bb: iload 33
      // 7bd: i2d
      // 7be: dmul
      // 7bf: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1438 ]
      // 7c2: ddiv
      // 7c3: dadd
      // 7c4: dstore 34
      // 7c6: iload 33
      // 7c8: bipush 5
      // 7c9: if_icmpne 7e8
      // 7cc: aload 0
      // 7cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14249 ]
      // 7d0: lload 4
      // 7d2: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14250 ]
      // 7da: lload 4
      // 7dc: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e1: goto 815
      // 7e4: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7e7: athrow
      // 7e8: aload 0
      // 7e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14251 ]
      // 7ec: lload 4
      // 7ee: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14252 ]
      // 7f6: lload 4
      // 7f8: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7fd: dload 29
      // 7ff: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1439 ]
      // 802: ddiv
      // 803: dadd
      // 804: dload 31
      // 806: iload 33
      // 808: bipush 1
      // 809: iadd
      // 80a: i2d
      // 80b: dmul
      // 80c: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1440 ]
      // 80f: ddiv
      // 810: dadd
      // 811: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1441 ]
      // 814: dadd
      // 815: dstore 36
      // 817: iload 33
      // 819: ifne 829
      // 81c: dload 29
      // 81e: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1442 ]
      // 821: ddiv
      // 822: goto 82c
      // 825: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 828: athrow
      // 829: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1443 ]
      // 82c: dstore 38
      // 82e: iload 33
      // 830: bipush 5
      // 831: if_icmpne 841
      // 834: dload 29
      // 836: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1444 ]
      // 839: ddiv
      // 83a: goto 844
      // 83d: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 840: athrow
      // 841: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1445 ]
      // 844: dstore 40
      // 846: iload 24
      // 848: aload 3
      // 849: aload 0
      // 84a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14253 ]
      // 84d: lload 4
      // 84f: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 854: aload 0
      // 855: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14254 ]
      // 858: lload 4
      // 85a: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85f: dload 34
      // 861: aload 0
      // 862: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14255 ]
      // 865: lload 4
      // 867: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14256 ]
      // 86f: lload 4
      // 871: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 876: lload 18
      // 878: dup2_x2
      // 879: pop2
      // 87a: dload 36
      // 87c: aload 0
      // 87d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14257 ]
      // 880: lload 4
      // 882: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 887: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14258 ]
      // 88a: lload 4
      // 88c: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 891: dload 38
      // 893: dload 40
      // 895: dload 38
      // 897: dload 40
      // 899: bipush 11
      // 89b: anewarray 247
      // 89e: dup_x2
      // 89f: dup_x2
      // 8a0: pop
      // 8a1: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 8a4: bipush 10
      // 8a6: swap
      // 8a7: aastore
      // 8a8: dup_x2
      // 8a9: dup_x2
      // 8aa: pop
      // 8ab: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 8ae: bipush 9
      // 8b0: swap
      // 8b1: aastore
      // 8b2: dup_x2
      // 8b3: dup_x2
      // 8b4: pop
      // 8b5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 8b8: bipush 8
      // 8ba: swap
      // 8bb: aastore
      // 8bc: dup_x2
      // 8bd: dup_x2
      // 8be: pop
      // 8bf: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 8c2: bipush 7
      // 8c4: swap
      // 8c5: aastore
      // 8c6: dup_x2
      // 8c7: dup_x2
      // 8c8: pop
      // 8c9: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 8cc: bipush 6
      // 8ce: swap
      // 8cf: aastore
      // 8d0: dup_x2
      // 8d1: dup_x2
      // 8d2: pop
      // 8d3: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 8d6: bipush 5
      // 8d7: swap
      // 8d8: aastore
      // 8d9: dup_x2
      // 8da: dup_x2
      // 8db: pop
      // 8dc: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 8df: bipush 4
      // 8e0: swap
      // 8e1: aastore
      // 8e2: dup_x2
      // 8e3: dup_x2
      // 8e4: pop
      // 8e5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 8e8: bipush 3
      // 8e9: swap
      // 8ea: aastore
      // 8eb: dup_x2
      // 8ec: dup_x2
      // 8ed: pop
      // 8ee: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 8f1: bipush 2
      // 8f2: swap
      // 8f3: aastore
      // 8f4: dup_x1
      // 8f5: swap
      // 8f6: bipush 1
      // 8f7: swap
      // 8f8: aastore
      // 8f9: dup_x1
      // 8fa: swap
      // 8fb: bipush 0
      // 8fc: swap
      // 8fd: aastore
      // 8fe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14259 ]
      // 901: lload 4
      // 903: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 908: iinc 33 1
      // 90b: ifeq 612
      // 90e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14260 ]
      // 911: lload 4
      // 913: lcmp
      // 914: ifle 775
      // 917: aload 0
      // 918: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14261 ]
      // 91b: lload 4
      // 91d: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 922: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14262 ]
      // 925: lload 4
      // 927: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92c: dload 29
      // 92e: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1446 ]
      // 931: ddiv
      // 932: dadd
      // 933: dload 31
      // 935: aload 0
      // 936: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14263 ]
      // 939: lload 4
      // 93b: invokedynamic Â (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 940: dmul
      // 941: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1447 ]
      // 944: ddiv
      // 945: dadd
      // 946: dstore 33
      // 948: aload 0
      // 949: aload 3
      // 94a: dload 33
      // 94c: aload 0
      // 94d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14264 ]
      // 950: lload 4
      // 952: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 957: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14265 ]
      // 95a: lload 4
      // 95c: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 961: dload 29
      // 963: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1448 ]
      // 966: ddiv
      // 967: dadd
      // 968: dload 29
      // 96a: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1449 ]
      // 96d: ddiv
      // 96e: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1450 ]
      // 971: dadd
      // 972: aload 0
      // 973: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14266 ]
      // 976: lload 4
      // 978: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97d: aload 0
      // 97e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14267 ]
      // 981: lload 4
      // 983: invokedynamic Â (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 988: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1451 ]
      // 98b: ddiv
      // 98c: d2f
      // 98d: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 185 ]
      // 990: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 186 ]
      // 993: lload 20
      // 995: bipush 4
      // 996: anewarray 247
      // 999: dup_x2
      // 99a: dup_x2
      // 99b: pop
      // 99c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 99f: bipush 3
      // 9a0: swap
      // 9a1: aastore
      // 9a2: dup_x1
      // 9a3: swap
      // 9a4: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 9a7: bipush 2
      // 9a8: swap
      // 9a9: aastore
      // 9aa: dup_x1
      // 9ab: swap
      // 9ac: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 9af: bipush 1
      // 9b0: swap
      // 9b1: aastore
      // 9b2: dup_x1
      // 9b3: swap
      // 9b4: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 9b7: bipush 0
      // 9b8: swap
      // 9b9: aastore
      // 9ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14268 ]
      // 9bd: lload 4
      // 9bf: invokedynamic l (Ljava/lang/Object;JJ)I bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c4: lload 14
      // 9c6: bipush 2
      // 9c7: anewarray 247
      // 9ca: dup_x2
      // 9cb: dup_x2
      // 9cc: pop
      // 9cd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9d0: bipush 1
      // 9d1: swap
      // 9d2: aastore
      // 9d3: dup_x1
      // 9d4: swap
      // 9d5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 9d8: bipush 0
      // 9d9: swap
      // 9da: aastore
      // 9db: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14269 ]
      // 9de: lload 4
      // 9e0: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e5: lload 12
      // 9e7: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1666 ]
      // 9ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14270 ]
      // 9ed: lload 4
      // 9ef: lxor
      // 9f0: invokedynamic q (IJ)I bsm=dev/krypton/3V.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9f5: bipush 2
      // 9f6: anewarray 247
      // 9f9: dup_x1
      // 9fa: swap
      // 9fb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 9fe: bipush 1
      // 9ff: swap
      // a00: aastore
      // a01: dup_x2
      // a02: dup_x2
      // a03: pop
      // a04: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a07: bipush 0
      // a08: swap
      // a09: aastore
      // a0a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14271 ]
      // a0d: lload 4
      // a0f: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a14: lload 16
      // a16: dup2_x1
      // a17: pop2
      // a18: bipush 6
      // a1a: anewarray 247
      // a1d: dup_x1
      // a1e: swap
      // a1f: bipush 5
      // a20: swap
      // a21: aastore
      // a22: dup_x2
      // a23: dup_x2
      // a24: pop
      // a25: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a28: bipush 4
      // a29: swap
      // a2a: aastore
      // a2b: dup_x2
      // a2c: dup_x2
      // a2d: pop
      // a2e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // a31: bipush 3
      // a32: swap
      // a33: aastore
      // a34: dup_x2
      // a35: dup_x2
      // a36: pop
      // a37: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // a3a: bipush 2
      // a3b: swap
      // a3c: aastore
      // a3d: dup_x2
      // a3e: dup_x2
      // a3f: pop
      // a40: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // a43: bipush 1
      // a44: swap
      // a45: aastore
      // a46: dup_x1
      // a47: swap
      // a48: bipush 0
      // a49: swap
      // a4a: aastore
      // a4b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14272 ]
      // a4e: lload 4
      // a50: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a55: aload 0
      // a56: aload 3
      // a57: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1667 ]
      // a5a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14273 ]
      // a5d: lload 4
      // a5f: lxor
      // a60: invokedynamic z (IJ)Ljava/lang/String; bsm=dev/krypton/3V.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a65: aload 0
      // a66: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14274 ]
      // a69: lload 4
      // a6b: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a70: lload 22
      // a72: dup2_x1
      // a73: pop2
      // a74: dload 29
      // a76: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1452 ]
      // a79: ddiv
      // a7a: aconst_null
      // a7b: aconst_null
      // a7c: aconst_null
      // a7d: bipush 0
      // a7e: bipush 9
      // a80: anewarray 247
      // a83: dup_x1
      // a84: swap
      // a85: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // a88: bipush 8
      // a8a: swap
      // a8b: aastore
      // a8c: dup_x1
      // a8d: swap
      // a8e: bipush 7
      // a90: swap
      // a91: aastore
      // a92: dup_x1
      // a93: swap
      // a94: bipush 6
      // a96: swap
      // a97: aastore
      // a98: dup_x1
      // a99: swap
      // a9a: bipush 5
      // a9b: swap
      // a9c: aastore
      // a9d: dup_x2
      // a9e: dup_x2
      // a9f: pop
      // aa0: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // aa3: bipush 4
      // aa4: swap
      // aa5: aastore
      // aa6: dup_x1
      // aa7: swap
      // aa8: bipush 3
      // aa9: swap
      // aaa: aastore
      // aab: dup_x2
      // aac: dup_x2
      // aad: pop
      // aae: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // ab1: bipush 2
      // ab2: swap
      // ab3: aastore
      // ab4: dup_x1
      // ab5: swap
      // ab6: bipush 1
      // ab7: swap
      // ab8: aastore
      // ab9: dup_x1
      // aba: swap
      // abb: bipush 0
      // abc: swap
      // abd: aastore
      // abe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14275 ]
      // ac1: lload 4
      // ac3: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ac8: return
   }

   private void _/* $VF was: 4*/(Object[] param1) {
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
      // 004: checkcast dev/krypton/1C
      // 007: astore 4
      // 009: dup
      // 00a: bipush 0
      // 00b: aaload
      // 00c: checkcast dev/krypton/3h
      // 00f: astore 5
      // 011: dup
      // 012: bipush 1
      // 013: aaload
      // 014: checkcast java/lang/Long
      // 017: invokevirtual java/lang/Long.longValue ()J
      // 01a: lstore 2
      // 01b: pop
      // 01c: getstatic dev/krypton/3V.b J
      // 01f: lload 2
      // 020: lxor
      // 021: lstore 2
      // 022: lload 2
      // 023: dup2
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14276 ]
      // 027: lxor
      // 028: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14277 ]
      // 02b: land
      // 02c: lstore 6
      // 02e: dup2
      // 02f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14278 ]
      // 032: lxor
      // 033: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14279 ]
      // 036: land
      // 037: lstore 8
      // 039: dup2
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14280 ]
      // 03d: lxor
      // 03e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14281 ]
      // 041: land
      // 042: lstore 10
      // 044: dup2
      // 045: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14282 ]
      // 048: lxor
      // 049: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14283 ]
      // 04c: land
      // 04d: lstore 12
      // 04f: dup2
      // 050: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14284 ]
      // 053: lxor
      // 054: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14285 ]
      // 057: land
      // 058: lstore 14
      // 05a: dup2
      // 05b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14286 ]
      // 05e: lxor
      // 05f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14287 ]
      // 062: land
      // 063: lstore 16
      // 065: dup2
      // 066: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14288 ]
      // 069: lxor
      // 06a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14289 ]
      // 06d: land
      // 06e: lstore 18
      // 070: dup2
      // 071: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14290 ]
      // 074: lxor
      // 075: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14291 ]
      // 078: land
      // 079: lstore 20
      // 07b: dup2
      // 07c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14292 ]
      // 07f: lxor
      // 080: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14293 ]
      // 083: land
      // 084: lstore 22
      // 086: dup2
      // 087: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14294 ]
      // 08a: lxor
      // 08b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14295 ]
      // 08e: land
      // 08f: lstore 24
      // 091: dup2
      // 092: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14296 ]
      // 095: lxor
      // 096: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14297 ]
      // 099: land
      // 09a: lstore 26
      // 09c: dup2
      // 09d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14298 ]
      // 0a0: lxor
      // 0a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14299 ]
      // 0a4: land
      // 0a5: lstore 28
      // 0a7: dup2
      // 0a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14300 ]
      // 0ab: lxor
      // 0ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14301 ]
      // 0af: land
      // 0b0: lstore 30
      // 0b2: dup2
      // 0b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14302 ]
      // 0b6: lxor
      // 0b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14303 ]
      // 0ba: land
      // 0bb: lstore 32
      // 0bd: dup2
      // 0be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14304 ]
      // 0c1: lxor
      // 0c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14305 ]
      // 0c5: land
      // 0c6: lstore 34
      // 0c8: dup2
      // 0c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14306 ]
      // 0cc: lxor
      // 0cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14307 ]
      // 0d0: land
      // 0d1: lstore 36
      // 0d3: dup2
      // 0d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14308 ]
      // 0d7: lxor
      // 0d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14309 ]
      // 0db: land
      // 0dc: lstore 38
      // 0de: dup2
      // 0df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14310 ]
      // 0e2: lxor
      // 0e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14311 ]
      // 0e6: land
      // 0e7: lstore 40
      // 0e9: dup2
      // 0ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14312 ]
      // 0ed: lxor
      // 0ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14313 ]
      // 0f1: land
      // 0f2: lstore 42
      // 0f4: pop2
      // 0f5: bipush 3
      // 0f6: anewarray 263
      // 0f9: dup
      // 0fa: bipush 0
      // 0fb: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1668 ]
      // 0fe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14314 ]
      // 101: lload 2
      // 102: lxor
      // 103: invokedynamic z (IJ)Ljava/lang/String; bsm=dev/krypton/3V.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: aastore
      // 109: dup
      // 10a: bipush 1
      // 10b: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1669 ]
      // 10e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14315 ]
      // 111: lload 2
      // 112: lxor
      // 113: invokedynamic z (IJ)Ljava/lang/String; bsm=dev/krypton/3V.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: aastore
      // 119: dup
      // 11a: bipush 2
      // 11b: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1670 ]
      // 11e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14316 ]
      // 121: lload 2
      // 122: lxor
      // 123: invokedynamic z (IJ)Ljava/lang/String; bsm=dev/krypton/3V.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: aastore
      // 129: astore 49
      // 12b: bipush 3
      // 12c: newarray 10
      // 12e: dup
      // 12f: bipush 0
      // 130: aload 0
      // 131: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14317 ]
      // 134: lload 2
      // 135: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14318 ]
      // 13d: lload 2
      // 13e: invokedynamic Â (Ljava/lang/Object;JJ)I bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: iastore
      // 144: dup
      // 145: bipush 1
      // 146: aload 0
      // 147: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14319 ]
      // 14a: lload 2
      // 14b: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14320 ]
      // 153: lload 2
      // 154: invokedynamic Â (Ljava/lang/Object;JJ)I bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: iastore
      // 15a: dup
      // 15b: bipush 2
      // 15c: aload 0
      // 15d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14321 ]
      // 160: lload 2
      // 161: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14322 ]
      // 169: lload 2
      // 16a: invokedynamic Â (Ljava/lang/Object;JJ)I bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16f: iastore
      // 170: astore 50
      // 172: invokestatic dev/krypton/1Z.0 ()I
      // 175: aload 4
      // 177: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14323 ]
      // 17a: lload 2
      // 17b: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 180: dstore 51
      // 182: bipush 0
      // 183: istore 53
      // 185: istore 48
      // 187: iload 53
      // 189: bipush 3
      // 18a: if_icmpge 768
      // 18d: aload 0
      // 18e: aload 5
      // 190: aload 49
      // 192: iload 53
      // 194: aaload
      // 195: aload 4
      // 197: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14324 ]
      // 19a: lload 2
      // 19b: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a0: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1453 ]
      // 1a3: dadd
      // 1a4: aload 0
      // 1a5: lload 36
      // 1a7: aload 5
      // 1a9: dload 51
      // 1ab: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1454 ]
      // 1ae: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1455 ]
      // 1b1: bipush 5
      // 1b2: anewarray 247
      // 1b5: dup_x2
      // 1b6: dup_x2
      // 1b7: pop
      // 1b8: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1bb: bipush 4
      // 1bc: swap
      // 1bd: aastore
      // 1be: dup_x2
      // 1bf: dup_x2
      // 1c0: pop
      // 1c1: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1c4: bipush 3
      // 1c5: swap
      // 1c6: aastore
      // 1c7: dup_x2
      // 1c8: dup_x2
      // 1c9: pop
      // 1ca: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1cd: bipush 2
      // 1ce: swap
      // 1cf: aastore
      // 1d0: dup_x1
      // 1d1: swap
      // 1d2: bipush 1
      // 1d3: swap
      // 1d4: aastore
      // 1d5: dup_x2
      // 1d6: dup_x2
      // 1d7: pop
      // 1d8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1db: bipush 0
      // 1dc: swap
      // 1dd: aastore
      // 1de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14325 ]
      // 1e1: lload 2
      // 1e2: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e7: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1456 ]
      // 1ea: lload 40
      // 1ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14326 ]
      // 1ef: lload 2
      // 1f0: invokedynamic H (JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f5: bipush 7
      // 1f7: anewarray 247
      // 1fa: dup_x1
      // 1fb: swap
      // 1fc: bipush 6
      // 1fe: swap
      // 1ff: aastore
      // 200: dup_x2
      // 201: dup_x2
      // 202: pop
      // 203: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 206: bipush 5
      // 207: swap
      // 208: aastore
      // 209: dup_x2
      // 20a: dup_x2
      // 20b: pop
      // 20c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 20f: bipush 4
      // 210: swap
      // 211: aastore
      // 212: dup_x2
      // 213: dup_x2
      // 214: pop
      // 215: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 218: bipush 3
      // 219: swap
      // 21a: aastore
      // 21b: dup_x2
      // 21c: dup_x2
      // 21d: pop
      // 21e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 221: bipush 2
      // 222: swap
      // 223: aastore
      // 224: dup_x1
      // 225: swap
      // 226: bipush 1
      // 227: swap
      // 228: aastore
      // 229: dup_x1
      // 22a: swap
      // 22b: bipush 0
      // 22c: swap
      // 22d: aastore
      // 22e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14327 ]
      // 231: lload 2
      // 232: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 237: iload 48
      // 239: aload 50
      // 23b: iload 53
      // 23d: iaload
      // 23e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14328 ]
      // 241: lload 2
      // 242: invokedynamic l (IJJ)Ljava/lang/String; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 247: astore 54
      // 249: aload 0
      // 24a: aload 5
      // 24c: aload 54
      // 24e: aload 4
      // 250: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14329 ]
      // 253: lload 2
      // 254: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 259: aload 0
      // 25a: aload 5
      // 25c: aload 54
      // 25e: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1457 ]
      // 261: lload 24
      // 263: bipush 4
      // 264: anewarray 247
      // 267: dup_x2
      // 268: dup_x2
      // 269: pop
      // 26a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 26d: bipush 3
      // 26e: swap
      // 26f: aastore
      // 270: dup_x2
      // 271: dup_x2
      // 272: pop
      // 273: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 276: bipush 2
      // 277: swap
      // 278: aastore
      // 279: dup_x1
      // 27a: swap
      // 27b: bipush 1
      // 27c: swap
      // 27d: aastore
      // 27e: dup_x1
      // 27f: swap
      // 280: bipush 0
      // 281: swap
      // 282: aastore
      // 283: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14330 ]
      // 286: lload 2
      // 287: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28c: dsub
      // 28d: aload 0
      // 28e: lload 36
      // 290: aload 5
      // 292: dload 51
      // 294: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1458 ]
      // 297: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1459 ]
      // 29a: bipush 5
      // 29b: anewarray 247
      // 29e: dup_x2
      // 29f: dup_x2
      // 2a0: pop
      // 2a1: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2a4: bipush 4
      // 2a5: swap
      // 2a6: aastore
      // 2a7: dup_x2
      // 2a8: dup_x2
      // 2a9: pop
      // 2aa: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2ad: bipush 3
      // 2ae: swap
      // 2af: aastore
      // 2b0: dup_x2
      // 2b1: dup_x2
      // 2b2: pop
      // 2b3: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2b6: bipush 2
      // 2b7: swap
      // 2b8: aastore
      // 2b9: dup_x1
      // 2ba: swap
      // 2bb: bipush 1
      // 2bc: swap
      // 2bd: aastore
      // 2be: dup_x2
      // 2bf: dup_x2
      // 2c0: pop
      // 2c1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2c4: bipush 0
      // 2c5: swap
      // 2c6: aastore
      // 2c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14331 ]
      // 2ca: lload 2
      // 2cb: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d0: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1460 ]
      // 2d3: lload 40
      // 2d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14332 ]
      // 2d8: lload 2
      // 2d9: invokedynamic H (JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2de: bipush 7
      // 2e0: anewarray 247
      // 2e3: dup_x1
      // 2e4: swap
      // 2e5: bipush 6
      // 2e7: swap
      // 2e8: aastore
      // 2e9: dup_x2
      // 2ea: dup_x2
      // 2eb: pop
      // 2ec: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2ef: bipush 5
      // 2f0: swap
      // 2f1: aastore
      // 2f2: dup_x2
      // 2f3: dup_x2
      // 2f4: pop
      // 2f5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2f8: bipush 4
      // 2f9: swap
      // 2fa: aastore
      // 2fb: dup_x2
      // 2fc: dup_x2
      // 2fd: pop
      // 2fe: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 301: bipush 3
      // 302: swap
      // 303: aastore
      // 304: dup_x2
      // 305: dup_x2
      // 306: pop
      // 307: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 30a: bipush 2
      // 30b: swap
      // 30c: aastore
      // 30d: dup_x1
      // 30e: swap
      // 30f: bipush 1
      // 310: swap
      // 311: aastore
      // 312: dup_x1
      // 313: swap
      // 314: bipush 0
      // 315: swap
      // 316: aastore
      // 317: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14333 ]
      // 31a: lload 2
      // 31b: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 320: ifne 884
      // 323: new dev/krypton/1C
      // 326: dup
      // 327: aload 4
      // 329: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14334 ]
      // 32c: lload 2
      // 32d: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 332: dload 51
      // 334: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1461 ]
      // 337: dadd
      // 338: aload 4
      // 33a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14335 ]
      // 33d: lload 2
      // 33e: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 343: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1462 ]
      // 346: invokespecial dev/krypton/1C.<init> (DDDD)V
      // 349: astore 55
      // 34b: aload 0
      // 34c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14336 ]
      // 34f: lload 2
      // 350: invokedynamic Â (Ljava/lang/Object;JJ)[Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 355: iload 53
      // 357: aload 55
      // 359: aastore
      // 35a: aload 0
      // 35b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14337 ]
      // 35e: lload 2
      // 35f: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 364: iload 53
      // 366: iload 48
      // 368: ifne 376
      // 36b: ifne 379
      // 36e: goto 375
      // 371: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 374: athrow
      // 375: bipush 0
      // 376: goto 38c
      // 379: aload 0
      // 37a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14338 ]
      // 37d: lload 2
      // 37e: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 383: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14339 ]
      // 386: lload 2
      // 387: invokedynamic Â (Ljava/lang/Object;JJ)I bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38c: iload 53
      // 38e: iload 48
      // 390: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14340 ]
      // 393: lload 2
      // 394: lcmp
      // 395: ifle 39c
      // 398: ifne 3ae
      // 39b: bipush 1
      // 39c: if_icmpne 3b1
      // 39f: goto 3a6
      // 3a2: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3a5: athrow
      // 3a6: bipush 0
      // 3a7: goto 3ae
      // 3aa: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3ad: athrow
      // 3ae: goto 3c4
      // 3b1: aload 0
      // 3b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14341 ]
      // 3b5: lload 2
      // 3b6: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3bb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14342 ]
      // 3be: lload 2
      // 3bf: invokedynamic Â (Ljava/lang/Object;JJ)I bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c4: iload 53
      // 3c6: iload 48
      // 3c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14343 ]
      // 3cb: lload 2
      // 3cc: lcmp
      // 3cd: ifle 3d4
      // 3d0: ifne 3e6
      // 3d3: bipush 2
      // 3d4: if_icmpne 3e9
      // 3d7: goto 3de
      // 3da: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3dd: athrow
      // 3de: bipush 0
      // 3df: goto 3e6
      // 3e2: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3e5: athrow
      // 3e6: goto 3fc
      // 3e9: aload 0
      // 3ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14344 ]
      // 3ed: lload 2
      // 3ee: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14345 ]
      // 3f6: lload 2
      // 3f7: invokedynamic Â (Ljava/lang/Object;JJ)I bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fc: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1671 ]
      // 3ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14346 ]
      // 402: lload 2
      // 403: lxor
      // 404: invokedynamic q (IJ)I bsm=dev/krypton/3V.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 409: istore 44
      // 40b: istore 45
      // 40d: istore 46
      // 40f: istore 47
      // 411: lload 10
      // 413: iload 47
      // 415: iload 46
      // 417: iload 45
      // 419: iload 44
      // 41b: bipush 5
      // 41c: anewarray 247
      // 41f: dup_x1
      // 420: swap
      // 421: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 424: bipush 4
      // 425: swap
      // 426: aastore
      // 427: dup_x1
      // 428: swap
      // 429: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 42c: bipush 3
      // 42d: swap
      // 42e: aastore
      // 42f: dup_x1
      // 430: swap
      // 431: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 434: bipush 2
      // 435: swap
      // 436: aastore
      // 437: dup_x1
      // 438: swap
      // 439: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 43c: bipush 1
      // 43d: swap
      // 43e: aastore
      // 43f: dup_x2
      // 440: dup_x2
      // 441: pop
      // 442: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 445: bipush 0
      // 446: swap
      // 447: aastore
      // 448: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14347 ]
      // 44b: lload 2
      // 44c: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 451: pop
      // 452: aload 0
      // 453: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14348 ]
      // 456: lload 2
      // 457: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45c: iload 53
      // 45e: iload 48
      // 460: ifne 47a
      // 463: ifne 47d
      // 466: goto 46d
      // 469: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 46c: athrow
      // 46d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1672 ]
      // 470: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14349 ]
      // 473: lload 2
      // 474: lxor
      // 475: invokedynamic q (IJ)I bsm=dev/krypton/3V.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47a: goto 490
      // 47d: aload 0
      // 47e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14350 ]
      // 481: lload 2
      // 482: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 487: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14351 ]
      // 48a: lload 2
      // 48b: invokedynamic Â (Ljava/lang/Object;JJ)I bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 490: iload 53
      // 492: iload 48
      // 494: lload 2
      // 495: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14352 ]
      // 498: lcmp
      // 499: ifgt 4a0
      // 49c: ifne 4be
      // 49f: bipush 1
      // 4a0: if_icmpne 4c1
      // 4a3: goto 4aa
      // 4a6: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4a9: athrow
      // 4aa: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1673 ]
      // 4ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14353 ]
      // 4b0: lload 2
      // 4b1: lxor
      // 4b2: invokedynamic q (IJ)I bsm=dev/krypton/3V.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b7: goto 4be
      // 4ba: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4bd: athrow
      // 4be: goto 4d4
      // 4c1: aload 0
      // 4c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14354 ]
      // 4c5: lload 2
      // 4c6: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4cb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14355 ]
      // 4ce: lload 2
      // 4cf: invokedynamic Â (Ljava/lang/Object;JJ)I bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d4: iload 53
      // 4d6: iload 48
      // 4d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14356 ]
      // 4db: lload 2
      // 4dc: lcmp
      // 4dd: iflt 4e4
      // 4e0: ifne 502
      // 4e3: bipush 2
      // 4e4: if_icmpne 505
      // 4e7: goto 4ee
      // 4ea: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4ed: athrow
      // 4ee: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1674 ]
      // 4f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14357 ]
      // 4f4: lload 2
      // 4f5: lxor
      // 4f6: invokedynamic q (IJ)I bsm=dev/krypton/3V.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4fb: goto 502
      // 4fe: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 501: athrow
      // 502: goto 518
      // 505: aload 0
      // 506: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14358 ]
      // 509: lload 2
      // 50a: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14359 ]
      // 512: lload 2
      // 513: invokedynamic Â (Ljava/lang/Object;JJ)I bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 518: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1675 ]
      // 51b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14360 ]
      // 51e: lload 2
      // 51f: lxor
      // 520: invokedynamic q (IJ)I bsm=dev/krypton/3V.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 525: istore 44
      // 527: istore 45
      // 529: istore 46
      // 52b: istore 47
      // 52d: lload 10
      // 52f: iload 47
      // 531: iload 46
      // 533: iload 45
      // 535: iload 44
      // 537: bipush 5
      // 538: anewarray 247
      // 53b: dup_x1
      // 53c: swap
      // 53d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 540: bipush 4
      // 541: swap
      // 542: aastore
      // 543: dup_x1
      // 544: swap
      // 545: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 548: bipush 3
      // 549: swap
      // 54a: aastore
      // 54b: dup_x1
      // 54c: swap
      // 54d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 550: bipush 2
      // 551: swap
      // 552: aastore
      // 553: dup_x1
      // 554: swap
      // 555: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 558: bipush 1
      // 559: swap
      // 55a: aastore
      // 55b: dup_x2
      // 55c: dup_x2
      // 55d: pop
      // 55e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 561: bipush 0
      // 562: swap
      // 563: aastore
      // 564: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14361 ]
      // 567: lload 2
      // 568: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56d: pop
      // 56e: iload 48
      // 570: aload 0
      // 571: aload 5
      // 573: lload 26
      // 575: aload 55
      // 577: aload 0
      // 578: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14362 ]
      // 57b: lload 2
      // 57c: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 581: aload 0
      // 582: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14363 ]
      // 585: lload 2
      // 586: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58b: bipush 5
      // 58c: anewarray 247
      // 58f: dup_x1
      // 590: swap
      // 591: bipush 4
      // 592: swap
      // 593: aastore
      // 594: dup_x1
      // 595: swap
      // 596: bipush 3
      // 597: swap
      // 598: aastore
      // 599: dup_x1
      // 59a: swap
      // 59b: bipush 2
      // 59c: swap
      // 59d: aastore
      // 59e: dup_x2
      // 59f: dup_x2
      // 5a0: pop
      // 5a1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5a4: bipush 1
      // 5a5: swap
      // 5a6: aastore
      // 5a7: dup_x1
      // 5a8: swap
      // 5a9: bipush 0
      // 5aa: swap
      // 5ab: aastore
      // 5ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14364 ]
      // 5af: lload 2
      // 5b0: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b5: aload 55
      // 5b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14365 ]
      // 5ba: lload 2
      // 5bb: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c0: aload 55
      // 5c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14366 ]
      // 5c5: lload 2
      // 5c6: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5cb: dsub
      // 5cc: dstore 56
      // 5ce: aload 0
      // 5cf: aload 5
      // 5d1: aload 55
      // 5d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14367 ]
      // 5d6: lload 2
      // 5d7: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5dc: aload 55
      // 5de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14368 ]
      // 5e1: lload 2
      // 5e2: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e7: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1463 ]
      // 5ea: ddiv
      // 5eb: dadd
      // 5ec: dload 56
      // 5ee: aload 50
      // 5f0: iload 53
      // 5f2: iaload
      // 5f3: i2d
      // 5f4: dmul
      // 5f5: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1464 ]
      // 5f8: ddiv
      // 5f9: dadd
      // 5fa: aload 55
      // 5fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14369 ]
      // 5ff: lload 2
      // 600: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 605: aload 55
      // 607: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14370 ]
      // 60a: lload 2
      // 60b: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 610: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1465 ]
      // 613: ddiv
      // 614: dadd
      // 615: aload 55
      // 617: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14371 ]
      // 61a: lload 2
      // 61b: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 620: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1466 ]
      // 623: ddiv
      // 624: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1467 ]
      // 627: dadd
      // 628: aload 0
      // 629: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14372 ]
      // 62c: lload 2
      // 62d: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 632: aload 0
      // 633: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14373 ]
      // 636: lload 2
      // 637: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63c: lload 16
      // 63e: bipush 2
      // 63f: anewarray 247
      // 642: dup_x2
      // 643: dup_x2
      // 644: pop
      // 645: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 648: bipush 1
      // 649: swap
      // 64a: aastore
      // 64b: dup_x1
      // 64c: swap
      // 64d: bipush 0
      // 64e: swap
      // 64f: aastore
      // 650: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14374 ]
      // 653: lload 2
      // 654: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 659: lload 18
      // 65b: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1676 ]
      // 65e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14375 ]
      // 661: lload 2
      // 662: lxor
      // 663: invokedynamic q (IJ)I bsm=dev/krypton/3V.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 668: bipush 2
      // 669: anewarray 247
      // 66c: dup_x1
      // 66d: swap
      // 66e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 671: bipush 1
      // 672: swap
      // 673: aastore
      // 674: dup_x2
      // 675: dup_x2
      // 676: pop
      // 677: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 67a: bipush 0
      // 67b: swap
      // 67c: aastore
      // 67d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14376 ]
      // 680: lload 2
      // 681: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 686: lload 20
      // 688: dup2_x1
      // 689: pop2
      // 68a: bipush 6
      // 68c: anewarray 247
      // 68f: dup_x1
      // 690: swap
      // 691: bipush 5
      // 692: swap
      // 693: aastore
      // 694: dup_x2
      // 695: dup_x2
      // 696: pop
      // 697: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 69a: bipush 4
      // 69b: swap
      // 69c: aastore
      // 69d: dup_x2
      // 69e: dup_x2
      // 69f: pop
      // 6a0: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 6a3: bipush 3
      // 6a4: swap
      // 6a5: aastore
      // 6a6: dup_x2
      // 6a7: dup_x2
      // 6a8: pop
      // 6a9: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 6ac: bipush 2
      // 6ad: swap
      // 6ae: aastore
      // 6af: dup_x2
      // 6b0: dup_x2
      // 6b1: pop
      // 6b2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 6b5: bipush 1
      // 6b6: swap
      // 6b7: aastore
      // 6b8: dup_x1
      // 6b9: swap
      // 6ba: bipush 0
      // 6bb: swap
      // 6bc: aastore
      // 6bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14377 ]
      // 6c0: lload 2
      // 6c1: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c6: aload 0
      // 6c7: aload 5
      // 6c9: new java/lang/StringBuilder
      // 6cc: dup
      // 6cd: invokespecial java/lang/StringBuilder.<init> ()V
      // 6d0: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1677 ]
      // 6d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14378 ]
      // 6d6: lload 2
      // 6d7: lxor
      // 6d8: invokedynamic z (IJ)Ljava/lang/String; bsm=dev/krypton/3V.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6dd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14379 ]
      // 6e0: lload 2
      // 6e1: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e6: iload 53
      // 6e8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14380 ]
      // 6eb: lload 2
      // 6ec: invokedynamic G (Ljava/lang/Object;IJJ)Ljava/lang/StringBuilder; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14381 ]
      // 6f4: lload 2
      // 6f5: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6fa: lload 42
      // 6fc: aload 55
      // 6fe: aload 55
      // 700: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14382 ]
      // 703: lload 2
      // 704: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 709: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1468 ]
      // 70c: ddiv
      // 70d: aconst_null
      // 70e: aconst_null
      // 70f: aconst_null
      // 710: bipush 0
      // 711: bipush 9
      // 713: anewarray 247
      // 716: dup_x1
      // 717: swap
      // 718: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 71b: bipush 8
      // 71d: swap
      // 71e: aastore
      // 71f: dup_x1
      // 720: swap
      // 721: bipush 7
      // 723: swap
      // 724: aastore
      // 725: dup_x1
      // 726: swap
      // 727: bipush 6
      // 729: swap
      // 72a: aastore
      // 72b: dup_x1
      // 72c: swap
      // 72d: bipush 5
      // 72e: swap
      // 72f: aastore
      // 730: dup_x2
      // 731: dup_x2
      // 732: pop
      // 733: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 736: bipush 4
      // 737: swap
      // 738: aastore
      // 739: dup_x1
      // 73a: swap
      // 73b: bipush 3
      // 73c: swap
      // 73d: aastore
      // 73e: dup_x2
      // 73f: dup_x2
      // 740: pop
      // 741: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 744: bipush 2
      // 745: swap
      // 746: aastore
      // 747: dup_x1
      // 748: swap
      // 749: bipush 1
      // 74a: swap
      // 74b: aastore
      // 74c: dup_x1
      // 74d: swap
      // 74e: bipush 0
      // 74f: swap
      // 750: aastore
      // 751: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14383 ]
      // 754: lload 2
      // 755: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75a: dload 51
      // 75c: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1469 ]
      // 75f: dadd
      // 760: dstore 51
      // 762: iinc 53 1
      // 765: ifeq 187
      // 768: aload 0
      // 769: new dev/krypton/1C
      // 76c: dup
      // 76d: aload 4
      // 76f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14384 ]
      // 772: lload 2
      // 773: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 778: aload 4
      // 77a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14385 ]
      // 77d: lload 2
      // 77e: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 783: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1470 ]
      // 786: dsub
      // 787: aload 4
      // 789: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14386 ]
      // 78c: lload 2
      // 78d: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 792: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1471 ]
      // 795: invokespecial dev/krypton/1C.<init> (DDDD)V
      // 798: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14387 ]
      // 79b: lload 2
      // 79c: invokedynamic Ç (Ljava/lang/Object;Ldev/krypton/1C;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a1: aload 0
      // 7a2: aload 5
      // 7a4: lload 2
      // 7a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14388 ]
      // 7a8: lcmp
      // 7a9: ifgt 190
      // 7ac: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1678 ]
      // 7af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14389 ]
      // 7b2: lload 2
      // 7b3: lxor
      // 7b4: invokedynamic z (IJ)Ljava/lang/String; bsm=dev/krypton/3V.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b9: aload 0
      // 7ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14390 ]
      // 7bd: lload 2
      // 7be: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14391 ]
      // 7c6: lload 2
      // 7c7: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7cc: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1472 ]
      // 7cf: dadd
      // 7d0: aload 0
      // 7d1: lload 36
      // 7d3: aload 5
      // 7d5: aload 0
      // 7d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14392 ]
      // 7d9: lload 2
      // 7da: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14393 ]
      // 7e2: lload 2
      // 7e3: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e8: aload 0
      // 7e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14394 ]
      // 7ec: lload 2
      // 7ed: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14395 ]
      // 7f5: lload 2
      // 7f6: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7fb: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1473 ]
      // 7fe: bipush 5
      // 7ff: anewarray 247
      // 802: dup_x2
      // 803: dup_x2
      // 804: pop
      // 805: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 808: bipush 4
      // 809: swap
      // 80a: aastore
      // 80b: dup_x2
      // 80c: dup_x2
      // 80d: pop
      // 80e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 811: bipush 3
      // 812: swap
      // 813: aastore
      // 814: dup_x2
      // 815: dup_x2
      // 816: pop
      // 817: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 81a: bipush 2
      // 81b: swap
      // 81c: aastore
      // 81d: dup_x1
      // 81e: swap
      // 81f: bipush 1
      // 820: swap
      // 821: aastore
      // 822: dup_x2
      // 823: dup_x2
      // 824: pop
      // 825: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 828: bipush 0
      // 829: swap
      // 82a: aastore
      // 82b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14396 ]
      // 82e: lload 2
      // 82f: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 834: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1474 ]
      // 837: lload 40
      // 839: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14397 ]
      // 83c: lload 2
      // 83d: invokedynamic H (JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 842: bipush 7
      // 844: anewarray 247
      // 847: dup_x1
      // 848: swap
      // 849: bipush 6
      // 84b: swap
      // 84c: aastore
      // 84d: dup_x2
      // 84e: dup_x2
      // 84f: pop
      // 850: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 853: bipush 5
      // 854: swap
      // 855: aastore
      // 856: dup_x2
      // 857: dup_x2
      // 858: pop
      // 859: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 85c: bipush 4
      // 85d: swap
      // 85e: aastore
      // 85f: dup_x2
      // 860: dup_x2
      // 861: pop
      // 862: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 865: bipush 3
      // 866: swap
      // 867: aastore
      // 868: dup_x2
      // 869: dup_x2
      // 86a: pop
      // 86b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 86e: bipush 2
      // 86f: swap
      // 870: aastore
      // 871: dup_x1
      // 872: swap
      // 873: bipush 1
      // 874: swap
      // 875: aastore
      // 876: dup_x1
      // 877: swap
      // 878: bipush 0
      // 879: swap
      // 87a: aastore
      // 87b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14398 ]
      // 87e: lload 2
      // 87f: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 884: new dev/krypton/1C
      // 887: dup
      // 888: aload 0
      // 889: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14399 ]
      // 88c: lload 2
      // 88d: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 892: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14400 ]
      // 895: lload 2
      // 896: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89b: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1475 ]
      // 89e: dsub
      // 89f: aload 0
      // 8a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14401 ]
      // 8a3: lload 2
      // 8a4: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14402 ]
      // 8ac: lload 2
      // 8ad: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b2: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1476 ]
      // 8b5: dadd
      // 8b6: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1477 ]
      // 8b9: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1478 ]
      // 8bc: invokespecial dev/krypton/1C.<init> (DDDD)V
      // 8bf: astore 53
      // 8c1: aload 5
      // 8c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14403 ]
      // 8c6: lload 2
      // 8c7: invokedynamic H (JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8cc: aload 53
      // 8ce: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14404 ]
      // 8d1: lload 2
      // 8d2: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d7: aload 53
      // 8d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14405 ]
      // 8dc: lload 2
      // 8dd: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e2: aload 53
      // 8e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14406 ]
      // 8e7: lload 2
      // 8e8: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8ed: aload 53
      // 8ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14407 ]
      // 8f2: lload 2
      // 8f3: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f8: lload 38
      // 8fa: dup2_x2
      // 8fb: pop2
      // 8fc: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1479 ]
      // 8ff: bipush 7
      // 901: anewarray 247
      // 904: dup_x2
      // 905: dup_x2
      // 906: pop
      // 907: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 90a: bipush 6
      // 90c: swap
      // 90d: aastore
      // 90e: dup_x2
      // 90f: dup_x2
      // 910: pop
      // 911: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 914: bipush 5
      // 915: swap
      // 916: aastore
      // 917: dup_x2
      // 918: dup_x2
      // 919: pop
      // 91a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 91d: bipush 4
      // 91e: swap
      // 91f: aastore
      // 920: dup_x2
      // 921: dup_x2
      // 922: pop
      // 923: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 926: bipush 3
      // 927: swap
      // 928: aastore
      // 929: dup_x2
      // 92a: dup_x2
      // 92b: pop
      // 92c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 92f: bipush 2
      // 930: swap
      // 931: aastore
      // 932: dup_x2
      // 933: dup_x2
      // 934: pop
      // 935: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 938: bipush 1
      // 939: swap
      // 93a: aastore
      // 93b: dup_x1
      // 93c: swap
      // 93d: bipush 0
      // 93e: swap
      // 93f: aastore
      // 940: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14408 ]
      // 943: lload 2
      // 944: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 949: aload 5
      // 94b: aload 0
      // 94c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14409 ]
      // 94f: lload 2
      // 950: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1X; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 955: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14410 ]
      // 958: lload 2
      // 959: lcmp
      // 95a: iflt 99e
      // 95d: iload 48
      // 95f: ifne 99e
      // 962: lload 22
      // 964: bipush 1
      // 965: anewarray 247
      // 968: dup_x2
      // 969: dup_x2
      // 96a: pop
      // 96b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 96e: bipush 0
      // 96f: swap
      // 970: aastore
      // 971: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14411 ]
      // 974: lload 2
      // 975: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97a: ifne 994
      // 97d: goto 984
      // 980: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 983: athrow
      // 984: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14412 ]
      // 987: lload 2
      // 988: invokedynamic H (JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 98d: goto 9d2
      // 990: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 993: athrow
      // 994: aload 0
      // 995: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14413 ]
      // 998: lload 2
      // 999: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1X; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99e: lload 28
      // 9a0: bipush 1
      // 9a1: anewarray 247
      // 9a4: dup_x2
      // 9a5: dup_x2
      // 9a6: pop
      // 9a7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9aa: bipush 0
      // 9ab: swap
      // 9ac: aastore
      // 9ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14414 ]
      // 9b0: lload 2
      // 9b1: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b6: ifeq 9c9
      // 9b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14415 ]
      // 9bc: lload 2
      // 9bd: invokedynamic H (JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c2: goto 9d2
      // 9c5: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 9c8: athrow
      // 9c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14416 ]
      // 9cc: lload 2
      // 9cd: invokedynamic H (JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d2: aload 53
      // 9d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14417 ]
      // 9d7: lload 2
      // 9d8: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9dd: aload 53
      // 9df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14418 ]
      // 9e2: lload 2
      // 9e3: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e8: aload 53
      // 9ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14419 ]
      // 9ed: lload 2
      // 9ee: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9f3: aload 53
      // 9f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14420 ]
      // 9f8: lload 2
      // 9f9: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9fe: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1480 ]
      // a01: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1481 ]
      // a04: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1482 ]
      // a07: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1483 ]
      // a0a: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1484 ]
      // a0d: lload 30
      // a0f: bipush 11
      // a11: anewarray 247
      // a14: dup_x2
      // a15: dup_x2
      // a16: pop
      // a17: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a1a: bipush 10
      // a1c: swap
      // a1d: aastore
      // a1e: dup_x2
      // a1f: dup_x2
      // a20: pop
      // a21: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // a24: bipush 9
      // a26: swap
      // a27: aastore
      // a28: dup_x2
      // a29: dup_x2
      // a2a: pop
      // a2b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // a2e: bipush 8
      // a30: swap
      // a31: aastore
      // a32: dup_x2
      // a33: dup_x2
      // a34: pop
      // a35: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // a38: bipush 7
      // a3a: swap
      // a3b: aastore
      // a3c: dup_x2
      // a3d: dup_x2
      // a3e: pop
      // a3f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // a42: bipush 6
      // a44: swap
      // a45: aastore
      // a46: dup_x2
      // a47: dup_x2
      // a48: pop
      // a49: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // a4c: bipush 5
      // a4d: swap
      // a4e: aastore
      // a4f: dup_x2
      // a50: dup_x2
      // a51: pop
      // a52: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // a55: bipush 4
      // a56: swap
      // a57: aastore
      // a58: dup_x2
      // a59: dup_x2
      // a5a: pop
      // a5b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // a5e: bipush 3
      // a5f: swap
      // a60: aastore
      // a61: dup_x2
      // a62: dup_x2
      // a63: pop
      // a64: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // a67: bipush 2
      // a68: swap
      // a69: aastore
      // a6a: dup_x2
      // a6b: dup_x2
      // a6c: pop
      // a6d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // a70: bipush 1
      // a71: swap
      // a72: aastore
      // a73: dup_x1
      // a74: swap
      // a75: bipush 0
      // a76: swap
      // a77: aastore
      // a78: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14421 ]
      // a7b: lload 2
      // a7c: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a81: iload 48
      // a83: aload 0
      // a84: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14422 ]
      // a87: lload 2
      // a88: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1X; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a8d: lload 34
      // a8f: bipush 1
      // a90: anewarray 247
      // a93: dup_x2
      // a94: dup_x2
      // a95: pop
      // a96: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a99: bipush 0
      // a9a: swap
      // a9b: aastore
      // a9c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14423 ]
      // a9f: lload 2
      // aa0: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa5: astore 54
      // aa7: aload 53
      // aa9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14424 ]
      // aac: lload 2
      // aad: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ab2: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1485 ]
      // ab5: dadd
      // ab6: dstore 55
      // ab8: aload 5
      // aba: aload 53
      // abc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14425 ]
      // abf: lload 2
      // ac0: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ac5: aload 53
      // ac7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14426 ]
      // aca: lload 2
      // acb: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ad0: lload 6
      // ad2: dup2_x2
      // ad3: pop2
      // ad4: bipush 3
      // ad5: anewarray 247
      // ad8: dup_x2
      // ad9: dup_x2
      // ada: pop
      // adb: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // ade: bipush 2
      // adf: swap
      // ae0: aastore
      // ae1: dup_x2
      // ae2: dup_x2
      // ae3: pop
      // ae4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // ae7: bipush 1
      // ae8: swap
      // ae9: aastore
      // aea: dup_x2
      // aeb: dup_x2
      // aec: pop
      // aed: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // af0: bipush 0
      // af1: swap
      // af2: aastore
      // af3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14427 ]
      // af6: lload 2
      // af7: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // afc: dstore 57
      // afe: lload 2
      // aff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14428 ]
      // b02: lcmp
      // b03: ifge b79
      // b06: ifne ce2
      // b09: aload 5
      // b0b: aload 54
      // b0d: dload 55
      // b0f: dload 57
      // b11: lload 8
      // b13: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14429 ]
      // b16: lload 2
      // b17: invokedynamic H (JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b1c: bipush 5
      // b1d: anewarray 247
      // b20: dup_x1
      // b21: swap
      // b22: bipush 4
      // b23: swap
      // b24: aastore
      // b25: dup_x2
      // b26: dup_x2
      // b27: pop
      // b28: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // b2b: bipush 3
      // b2c: swap
      // b2d: aastore
      // b2e: dup_x2
      // b2f: dup_x2
      // b30: pop
      // b31: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // b34: bipush 2
      // b35: swap
      // b36: aastore
      // b37: dup_x2
      // b38: dup_x2
      // b39: pop
      // b3a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // b3d: bipush 1
      // b3e: swap
      // b3f: aastore
      // b40: dup_x1
      // b41: swap
      // b42: bipush 0
      // b43: swap
      // b44: aastore
      // b45: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14430 ]
      // b48: lload 2
      // b49: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b4e: pop2
      // b4f: aload 0
      // b50: lload 2
      // b51: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14431 ]
      // b54: lcmp
      // b55: ifge c7f
      // b58: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14432 ]
      // b5b: lload 2
      // b5c: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1X; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b61: lload 28
      // b63: bipush 1
      // b64: anewarray 247
      // b67: dup_x2
      // b68: dup_x2
      // b69: pop
      // b6a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // b6d: bipush 0
      // b6e: swap
      // b6f: aastore
      // b70: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14433 ]
      // b73: lload 2
      // b74: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b79: ifeq c7e
      // b7c: goto b83
      // b7f: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // b82: athrow
      // b83: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14434 ]
      // b86: lload 2
      // b87: invokedynamic l (JJ)J bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b8c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1679 ]
      // b8f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14435 ]
      // b92: lload 2
      // b93: lxor
      // b94: invokedynamic w (IJ)J bsm=dev/krypton/3V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b99: ldiv
      // b9a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1680 ]
      // b9d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14436 ]
      // ba0: lload 2
      // ba1: lxor
      // ba2: invokedynamic w (IJ)J bsm=dev/krypton/3V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ba7: lrem
      // ba8: lconst_0
      // ba9: lcmp
      // baa: ifne c7e
      // bad: goto bb4
      // bb0: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // bb3: athrow
      // bb4: aload 5
      // bb6: aload 54
      // bb8: bipush 0
      // bb9: aload 0
      // bba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14437 ]
      // bbd: lload 2
      // bbe: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1X; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bc3: lload 14
      // bc5: bipush 1
      // bc6: anewarray 247
      // bc9: dup_x2
      // bca: dup_x2
      // bcb: pop
      // bcc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // bcf: bipush 0
      // bd0: swap
      // bd1: aastore
      // bd2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14438 ]
      // bd5: lload 2
      // bd6: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bdb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14439 ]
      // bde: lload 2
      // bdf: invokedynamic G (Ljava/lang/Object;IIJJ)Ljava/lang/String; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // be4: lload 12
      // be6: dup2_x1
      // be7: pop2
      // be8: bipush 2
      // be9: anewarray 247
      // bec: dup_x1
      // bed: swap
      // bee: bipush 1
      // bef: swap
      // bf0: aastore
      // bf1: dup_x2
      // bf2: dup_x2
      // bf3: pop
      // bf4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // bf7: bipush 0
      // bf8: swap
      // bf9: aastore
      // bfa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14440 ]
      // bfd: lload 2
      // bfe: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c03: dstore 59
      // c05: aload 5
      // c07: dload 55
      // c09: dload 59
      // c0b: dadd
      // c0c: aload 53
      // c0e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14441 ]
      // c11: lload 2
      // c12: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c17: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1486 ]
      // c1a: dadd
      // c1b: dload 55
      // c1d: dload 59
      // c1f: dadd
      // c20: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1487 ]
      // c23: dadd
      // c24: aload 53
      // c26: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14442 ]
      // c29: lload 2
      // c2a: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c2f: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1488 ]
      // c32: dsub
      // c33: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14443 ]
      // c36: lload 2
      // c37: invokedynamic H (JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c3c: lload 32
      // c3e: bipush 6
      // c40: anewarray 247
      // c43: dup_x2
      // c44: dup_x2
      // c45: pop
      // c46: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // c49: bipush 5
      // c4a: swap
      // c4b: aastore
      // c4c: dup_x1
      // c4d: swap
      // c4e: bipush 4
      // c4f: swap
      // c50: aastore
      // c51: dup_x2
      // c52: dup_x2
      // c53: pop
      // c54: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // c57: bipush 3
      // c58: swap
      // c59: aastore
      // c5a: dup_x2
      // c5b: dup_x2
      // c5c: pop
      // c5d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // c60: bipush 2
      // c61: swap
      // c62: aastore
      // c63: dup_x2
      // c64: dup_x2
      // c65: pop
      // c66: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // c69: bipush 1
      // c6a: swap
      // c6b: aastore
      // c6c: dup_x2
      // c6d: dup_x2
      // c6e: pop
      // c6f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // c72: bipush 0
      // c73: swap
      // c74: aastore
      // c75: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14444 ]
      // c78: lload 2
      // c79: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c7e: aload 0
      // c7f: aload 5
      // c81: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1681 ]
      // c84: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14445 ]
      // c87: lload 2
      // c88: lxor
      // c89: invokedynamic z (IJ)Ljava/lang/String; bsm=dev/krypton/3V.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c8e: lload 42
      // c90: aload 53
      // c92: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1489 ]
      // c95: aconst_null
      // c96: aconst_null
      // c97: aconst_null
      // c98: bipush 0
      // c99: bipush 9
      // c9b: anewarray 247
      // c9e: dup_x1
      // c9f: swap
      // ca0: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // ca3: bipush 8
      // ca5: swap
      // ca6: aastore
      // ca7: dup_x1
      // ca8: swap
      // ca9: bipush 7
      // cab: swap
      // cac: aastore
      // cad: dup_x1
      // cae: swap
      // caf: bipush 6
      // cb1: swap
      // cb2: aastore
      // cb3: dup_x1
      // cb4: swap
      // cb5: bipush 5
      // cb6: swap
      // cb7: aastore
      // cb8: dup_x2
      // cb9: dup_x2
      // cba: pop
      // cbb: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // cbe: bipush 4
      // cbf: swap
      // cc0: aastore
      // cc1: dup_x1
      // cc2: swap
      // cc3: bipush 3
      // cc4: swap
      // cc5: aastore
      // cc6: dup_x2
      // cc7: dup_x2
      // cc8: pop
      // cc9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // ccc: bipush 2
      // ccd: swap
      // cce: aastore
      // ccf: dup_x1
      // cd0: swap
      // cd1: bipush 1
      // cd2: swap
      // cd3: aastore
      // cd4: dup_x1
      // cd5: swap
      // cd6: bipush 0
      // cd7: swap
      // cd8: aastore
      // cd9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14446 ]
      // cdc: lload 2
      // cdd: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ce2: return
   }

   private void _/* $VF was: 8*/(Object[] param1) {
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
      // 00a: istore 6
      // 00c: dup
      // 00d: bipush 0
      // 00e: aaload
      // 00f: checkcast java/lang/Integer
      // 012: invokevirtual java/lang/Integer.intValue ()I
      // 015: istore 2
      // 016: dup
      // 017: bipush 1
      // 018: aaload
      // 019: checkcast java/lang/Integer
      // 01c: invokevirtual java/lang/Integer.intValue ()I
      // 01f: istore 3
      // 020: dup
      // 021: bipush 4
      // 022: aaload
      // 023: checkcast dev/krypton/1C
      // 026: astore 5
      // 028: dup
      // 029: bipush 2
      // 02a: aaload
      // 02b: checkcast dev/krypton/3h
      // 02e: astore 4
      // 030: pop
      // 031: iload 2
      // 032: i2l
      // 033: bipush 32
      // 035: lshl
      // 036: iload 3
      // 037: i2l
      // 038: bipush 48
      // 03a: lshl
      // 03b: bipush 32
      // 03d: lushr
      // 03e: lor
      // 03f: iload 6
      // 041: i2l
      // 042: bipush 48
      // 044: lshl
      // 045: bipush 48
      // 047: lushr
      // 048: lor
      // 049: getstatic dev/krypton/3V.b J
      // 04c: lxor
      // 04d: lstore 7
      // 04f: lload 7
      // 051: dup2
      // 052: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14447 ]
      // 055: lxor
      // 056: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14448 ]
      // 059: land
      // 05a: lstore 9
      // 05c: dup2
      // 05d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14449 ]
      // 060: lxor
      // 061: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14450 ]
      // 064: land
      // 065: lstore 11
      // 067: dup2
      // 068: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14451 ]
      // 06b: lxor
      // 06c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14452 ]
      // 06f: land
      // 070: lstore 13
      // 072: dup2
      // 073: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14453 ]
      // 076: lxor
      // 077: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14454 ]
      // 07a: land
      // 07b: lstore 15
      // 07d: dup2
      // 07e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14455 ]
      // 081: lxor
      // 082: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14456 ]
      // 085: land
      // 086: lstore 17
      // 088: dup2
      // 089: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14457 ]
      // 08c: lxor
      // 08d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14458 ]
      // 090: land
      // 091: lstore 19
      // 093: pop2
      // 094: aload 5
      // 096: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14459 ]
      // 099: lload 7
      // 09b: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: dstore 22
      // 0a2: dload 22
      // 0a4: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1490 ]
      // 0a7: ddiv
      // 0a8: dstore 24
      // 0aa: dload 22
      // 0ac: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1491 ]
      // 0af: ddiv
      // 0b0: dstore 26
      // 0b2: aload 4
      // 0b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14460 ]
      // 0b7: lload 7
      // 0b9: invokedynamic H (JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: aload 5
      // 0c0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14461 ]
      // 0c3: lload 7
      // 0c5: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: aload 5
      // 0cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14462 ]
      // 0cf: lload 7
      // 0d1: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: aload 5
      // 0d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14463 ]
      // 0db: lload 7
      // 0dd: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: aload 5
      // 0e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14464 ]
      // 0e7: lload 7
      // 0e9: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: lload 9
      // 0f0: dup2_x2
      // 0f1: pop2
      // 0f2: dload 26
      // 0f4: bipush 7
      // 0f6: anewarray 247
      // 0f9: dup_x2
      // 0fa: dup_x2
      // 0fb: pop
      // 0fc: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0ff: bipush 6
      // 101: swap
      // 102: aastore
      // 103: dup_x2
      // 104: dup_x2
      // 105: pop
      // 106: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 109: bipush 5
      // 10a: swap
      // 10b: aastore
      // 10c: dup_x2
      // 10d: dup_x2
      // 10e: pop
      // 10f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 112: bipush 4
      // 113: swap
      // 114: aastore
      // 115: dup_x2
      // 116: dup_x2
      // 117: pop
      // 118: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 11b: bipush 3
      // 11c: swap
      // 11d: aastore
      // 11e: dup_x2
      // 11f: dup_x2
      // 120: pop
      // 121: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 124: bipush 2
      // 125: swap
      // 126: aastore
      // 127: dup_x2
      // 128: dup_x2
      // 129: pop
      // 12a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 12d: bipush 1
      // 12e: swap
      // 12f: aastore
      // 130: dup_x1
      // 131: swap
      // 132: bipush 0
      // 133: swap
      // 134: aastore
      // 135: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14465 ]
      // 138: lload 7
      // 13a: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: invokestatic dev/krypton/1Z.5 ()I
      // 142: aload 5
      // 144: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14466 ]
      // 147: lload 7
      // 149: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: dload 22
      // 150: dsub
      // 151: dload 24
      // 153: ddiv
      // 154: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14467 ]
      // 157: lload 7
      // 159: invokedynamic l (DJJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e: d2i
      // 15f: istore 28
      // 161: istore 21
      // 163: bipush 0
      // 164: istore 29
      // 166: iload 29
      // 168: iload 28
      // 16a: if_icmpge 270
      // 16d: aload 5
      // 16f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14468 ]
      // 172: lload 7
      // 174: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: dload 26
      // 17b: dadd
      // 17c: iload 29
      // 17e: i2d
      // 17f: dload 24
      // 181: dmul
      // 182: dadd
      // 183: dstore 30
      // 185: dload 24
      // 187: aload 5
      // 189: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14469 ]
      // 18c: lload 7
      // 18e: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 193: dload 26
      // 195: dsub
      // 196: dload 30
      // 198: dsub
      // 199: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14470 ]
      // 19c: lload 7
      // 19e: invokedynamic l (DDJJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a3: iload 21
      // 1a5: ifeq 401
      // 1a8: dstore 32
      // 1aa: bipush 0
      // 1ab: istore 34
      // 1ad: iload 34
      // 1af: bipush 4
      // 1b0: if_icmpge 263
      // 1b3: iload 29
      // 1b5: iload 34
      // 1b7: iload 21
      // 1b9: ifeq 16a
      // 1bc: iadd
      // 1bd: bipush 1
      // 1be: iload 6
      // 1c0: iflt 1b0
      // 1c3: iand
      // 1c4: ifne 1ce
      // 1c7: goto 25b
      // 1ca: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1cd: athrow
      // 1ce: aload 4
      // 1d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14471 ]
      // 1d3: lload 7
      // 1d5: invokedynamic H (JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1da: dload 30
      // 1dc: aload 5
      // 1de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14472 ]
      // 1e1: lload 7
      // 1e3: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e8: iload 34
      // 1ea: i2d
      // 1eb: dload 24
      // 1ed: dmul
      // 1ee: dadd
      // 1ef: dload 30
      // 1f1: dload 32
      // 1f3: dadd
      // 1f4: aload 5
      // 1f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14473 ]
      // 1f9: lload 7
      // 1fb: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 200: iload 34
      // 202: bipush 1
      // 203: iadd
      // 204: i2d
      // 205: dload 24
      // 207: dmul
      // 208: dadd
      // 209: lload 9
      // 20b: dup2_x2
      // 20c: pop2
      // 20d: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1492 ]
      // 210: bipush 7
      // 212: anewarray 247
      // 215: dup_x2
      // 216: dup_x2
      // 217: pop
      // 218: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 21b: bipush 6
      // 21d: swap
      // 21e: aastore
      // 21f: dup_x2
      // 220: dup_x2
      // 221: pop
      // 222: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 225: bipush 5
      // 226: swap
      // 227: aastore
      // 228: dup_x2
      // 229: dup_x2
      // 22a: pop
      // 22b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 22e: bipush 4
      // 22f: swap
      // 230: aastore
      // 231: dup_x2
      // 232: dup_x2
      // 233: pop
      // 234: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 237: bipush 3
      // 238: swap
      // 239: aastore
      // 23a: dup_x2
      // 23b: dup_x2
      // 23c: pop
      // 23d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 240: bipush 2
      // 241: swap
      // 242: aastore
      // 243: dup_x2
      // 244: dup_x2
      // 245: pop
      // 246: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 249: bipush 1
      // 24a: swap
      // 24b: aastore
      // 24c: dup_x1
      // 24d: swap
      // 24e: bipush 0
      // 24f: swap
      // 250: aastore
      // 251: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14474 ]
      // 254: lload 7
      // 256: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25b: iinc 34 1
      // 25e: iload 21
      // 260: ifne 1ad
      // 263: iinc 29 1
      // 266: iload 6
      // 268: iflt 3ee
      // 26b: iload 21
      // 26d: ifne 166
      // 270: aload 0
      // 271: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14475 ]
      // 274: lload 7
      // 276: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27b: aload 0
      // 27c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14476 ]
      // 27f: lload 7
      // 281: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 286: lload 11
      // 288: bipush 2
      // 289: anewarray 247
      // 28c: dup_x2
      // 28d: dup_x2
      // 28e: pop
      // 28f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 292: bipush 1
      // 293: swap
      // 294: aastore
      // 295: dup_x1
      // 296: swap
      // 297: bipush 0
      // 298: swap
      // 299: aastore
      // 29a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14477 ]
      // 29d: lload 7
      // 29f: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a4: lload 13
      // 2a6: bipush 0
      // 2a7: bipush 2
      // 2a8: anewarray 247
      // 2ab: dup_x1
      // 2ac: swap
      // 2ad: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2b0: bipush 1
      // 2b1: swap
      // 2b2: aastore
      // 2b3: dup_x2
      // 2b4: dup_x2
      // 2b5: pop
      // 2b6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2b9: bipush 0
      // 2ba: swap
      // 2bb: aastore
      // 2bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14478 ]
      // 2bf: lload 7
      // 2c1: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c6: pop
      // 2c7: aload 0
      // 2c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14479 ]
      // 2cb: lload 7
      // 2cd: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d2: aload 0
      // 2d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14480 ]
      // 2d6: lload 7
      // 2d8: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2dd: lload 11
      // 2df: bipush 2
      // 2e0: anewarray 247
      // 2e3: dup_x2
      // 2e4: dup_x2
      // 2e5: pop
      // 2e6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2e9: bipush 1
      // 2ea: swap
      // 2eb: aastore
      // 2ec: dup_x1
      // 2ed: swap
      // 2ee: bipush 0
      // 2ef: swap
      // 2f0: aastore
      // 2f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14481 ]
      // 2f4: lload 7
      // 2f6: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fb: lload 13
      // 2fd: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1682 ]
      // 300: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14482 ]
      // 303: lload 7
      // 305: lxor
      // 306: invokedynamic q (IJ)I bsm=dev/krypton/3V.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30b: bipush 2
      // 30c: anewarray 247
      // 30f: dup_x1
      // 310: swap
      // 311: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 314: bipush 1
      // 315: swap
      // 316: aastore
      // 317: dup_x2
      // 318: dup_x2
      // 319: pop
      // 31a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 31d: bipush 0
      // 31e: swap
      // 31f: aastore
      // 320: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14483 ]
      // 323: lload 7
      // 325: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32a: pop
      // 32b: aload 4
      // 32d: aload 0
      // 32e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14484 ]
      // 331: lload 7
      // 333: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 338: aload 0
      // 339: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14485 ]
      // 33c: lload 7
      // 33e: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 343: aload 5
      // 345: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14486 ]
      // 348: lload 7
      // 34a: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34f: aload 5
      // 351: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14487 ]
      // 354: lload 7
      // 356: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35b: lload 15
      // 35d: dup2_x2
      // 35e: pop2
      // 35f: aload 5
      // 361: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14488 ]
      // 364: lload 7
      // 366: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36b: aload 5
      // 36d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14489 ]
      // 370: lload 7
      // 372: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 377: dload 26
      // 379: dload 26
      // 37b: dload 26
      // 37d: dload 26
      // 37f: bipush 11
      // 381: anewarray 247
      // 384: dup_x2
      // 385: dup_x2
      // 386: pop
      // 387: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 38a: bipush 10
      // 38c: swap
      // 38d: aastore
      // 38e: dup_x2
      // 38f: dup_x2
      // 390: pop
      // 391: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 394: bipush 9
      // 396: swap
      // 397: aastore
      // 398: dup_x2
      // 399: dup_x2
      // 39a: pop
      // 39b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 39e: bipush 8
      // 3a0: swap
      // 3a1: aastore
      // 3a2: dup_x2
      // 3a3: dup_x2
      // 3a4: pop
      // 3a5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3a8: bipush 7
      // 3aa: swap
      // 3ab: aastore
      // 3ac: dup_x2
      // 3ad: dup_x2
      // 3ae: pop
      // 3af: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3b2: bipush 6
      // 3b4: swap
      // 3b5: aastore
      // 3b6: dup_x2
      // 3b7: dup_x2
      // 3b8: pop
      // 3b9: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3bc: bipush 5
      // 3bd: swap
      // 3be: aastore
      // 3bf: dup_x2
      // 3c0: dup_x2
      // 3c1: pop
      // 3c2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3c5: bipush 4
      // 3c6: swap
      // 3c7: aastore
      // 3c8: dup_x2
      // 3c9: dup_x2
      // 3ca: pop
      // 3cb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3ce: bipush 3
      // 3cf: swap
      // 3d0: aastore
      // 3d1: dup_x2
      // 3d2: dup_x2
      // 3d3: pop
      // 3d4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3d7: bipush 2
      // 3d8: swap
      // 3d9: aastore
      // 3da: dup_x1
      // 3db: swap
      // 3dc: bipush 1
      // 3dd: swap
      // 3de: aastore
      // 3df: dup_x1
      // 3e0: swap
      // 3e1: bipush 0
      // 3e2: swap
      // 3e3: aastore
      // 3e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14490 ]
      // 3e7: lload 7
      // 3e9: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ee: aload 5
      // 3f0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14491 ]
      // 3f3: lload 7
      // 3f5: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fa: iload 2
      // 3fb: iflt 183
      // 3fe: dload 22
      // 400: dsub
      // 401: dstore 29
      // 403: aload 0
      // 404: aload 4
      // 406: aload 5
      // 408: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14492 ]
      // 40b: lload 7
      // 40d: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 412: dload 26
      // 414: dadd
      // 415: dload 29
      // 417: aload 0
      // 418: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14493 ]
      // 41b: lload 7
      // 41d: invokedynamic Â (Ljava/lang/Object;JJ)I bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 422: i2d
      // 423: dmul
      // 424: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1493 ]
      // 427: ddiv
      // 428: dadd
      // 429: aload 5
      // 42b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14494 ]
      // 42e: lload 7
      // 430: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 435: dload 26
      // 437: dadd
      // 438: dload 26
      // 43a: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1494 ]
      // 43d: dadd
      // 43e: aload 0
      // 43f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14495 ]
      // 442: lload 7
      // 444: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 449: aload 0
      // 44a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14496 ]
      // 44d: lload 7
      // 44f: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 454: lload 11
      // 456: bipush 2
      // 457: anewarray 247
      // 45a: dup_x2
      // 45b: dup_x2
      // 45c: pop
      // 45d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 460: bipush 1
      // 461: swap
      // 462: aastore
      // 463: dup_x1
      // 464: swap
      // 465: bipush 0
      // 466: swap
      // 467: aastore
      // 468: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14497 ]
      // 46b: lload 7
      // 46d: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 472: lload 13
      // 474: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1683 ]
      // 477: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14498 ]
      // 47a: lload 7
      // 47c: lxor
      // 47d: invokedynamic q (IJ)I bsm=dev/krypton/3V.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 482: bipush 2
      // 483: anewarray 247
      // 486: dup_x1
      // 487: swap
      // 488: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 48b: bipush 1
      // 48c: swap
      // 48d: aastore
      // 48e: dup_x2
      // 48f: dup_x2
      // 490: pop
      // 491: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 494: bipush 0
      // 495: swap
      // 496: aastore
      // 497: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14499 ]
      // 49a: lload 7
      // 49c: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a1: lload 17
      // 4a3: dup2_x1
      // 4a4: pop2
      // 4a5: bipush 6
      // 4a7: anewarray 247
      // 4aa: dup_x1
      // 4ab: swap
      // 4ac: bipush 5
      // 4ad: swap
      // 4ae: aastore
      // 4af: dup_x2
      // 4b0: dup_x2
      // 4b1: pop
      // 4b2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4b5: bipush 4
      // 4b6: swap
      // 4b7: aastore
      // 4b8: dup_x2
      // 4b9: dup_x2
      // 4ba: pop
      // 4bb: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4be: bipush 3
      // 4bf: swap
      // 4c0: aastore
      // 4c1: dup_x2
      // 4c2: dup_x2
      // 4c3: pop
      // 4c4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4c7: bipush 2
      // 4c8: swap
      // 4c9: aastore
      // 4ca: dup_x2
      // 4cb: dup_x2
      // 4cc: pop
      // 4cd: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4d0: bipush 1
      // 4d1: swap
      // 4d2: aastore
      // 4d3: dup_x1
      // 4d4: swap
      // 4d5: bipush 0
      // 4d6: swap
      // 4d7: aastore
      // 4d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14500 ]
      // 4db: lload 7
      // 4dd: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e2: aload 0
      // 4e3: aload 4
      // 4e5: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1684 ]
      // 4e8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14501 ]
      // 4eb: lload 7
      // 4ed: lxor
      // 4ee: invokedynamic z (IJ)Ljava/lang/String; bsm=dev/krypton/3V.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f3: lload 19
      // 4f5: aload 5
      // 4f7: dload 26
      // 4f9: aconst_null
      // 4fa: aconst_null
      // 4fb: aconst_null
      // 4fc: bipush 0
      // 4fd: bipush 9
      // 4ff: anewarray 247
      // 502: dup_x1
      // 503: swap
      // 504: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 507: bipush 8
      // 509: swap
      // 50a: aastore
      // 50b: dup_x1
      // 50c: swap
      // 50d: bipush 7
      // 50f: swap
      // 510: aastore
      // 511: dup_x1
      // 512: swap
      // 513: bipush 6
      // 515: swap
      // 516: aastore
      // 517: dup_x1
      // 518: swap
      // 519: bipush 5
      // 51a: swap
      // 51b: aastore
      // 51c: dup_x2
      // 51d: dup_x2
      // 51e: pop
      // 51f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 522: bipush 4
      // 523: swap
      // 524: aastore
      // 525: dup_x1
      // 526: swap
      // 527: bipush 3
      // 528: swap
      // 529: aastore
      // 52a: dup_x2
      // 52b: dup_x2
      // 52c: pop
      // 52d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 530: bipush 2
      // 531: swap
      // 532: aastore
      // 533: dup_x1
      // 534: swap
      // 535: bipush 1
      // 536: swap
      // 537: aastore
      // 538: dup_x1
      // 539: swap
      // 53a: bipush 0
      // 53b: swap
      // 53c: aastore
      // 53d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14502 ]
      // 540: lload 7
      // 542: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 547: return
   }

   private void _/* $VF was: 6*/(Object[] var1) {
      3h var3 = (3h)var1[0];
      1C var2 = (1C)var1[2];
      2l var7 = (2l)var1[3];
      long var5 = (Long)var1[1];
      2l var4 = (2l)var1[4];
      var5 = b ^ var5;
      long var8 = (var5 ^ (long)Constants.cl<"c",14503>()) & (long)Constants.cl<"c",14504>();
      double var10 = i<"G">(var2, (long)Constants.cl<"c",14505>(), var5) / (double)Constants.cd<"c",1495>();
      double var10003 = i<"G">(var2, (long)Constants.cl<"c",14506>(), var5);
      double var10005 = i<"G">(var2, (long)Constants.cl<"c",14507>(), var5);
      double var10006 = i<"G">(var2, (long)Constants.cl<"c",14508>(), var5);
      double var10007 = i<"G">(var2, (long)Constants.cl<"c",14509>(), var5);
      Object[] var10013 = new Object[]{null, null, null, null, null, null, null, null, null, null, var10};
      var10013[9] = var10;
      var10013[8] = var10;
      var10013[7] = var10;
      var10013[6] = var10007;
      var10013[5] = var10006;
      var10013[4] = var10005;
      var10013[3] = var8;
      var10013[2] = var10003;
      var10013[1] = var4;
      var10013[0] = var7;
      i<"G">(var3, var10013, (long)Constants.cl<"c",14510>(), var5);
   }

   private void _/* $VF was: 9*/(Object[] var1) {
      long var10 = (Long)var1[4];
      2l var3 = (2l)var1[5];
      double var6 = (Double)var1[2];
      double var4 = (Double)var1[1];
      3h var2 = (3h)var1[0];
      double var8 = (Double)var1[3];
      var10 = b ^ var10;
      long var12 = (var10 ^ (long)Constants.cl<"c",14511>()) & (long)Constants.cl<"c",14512>();
      2l var10001 = i<"H">((long)Constants.cl<"c",14513>(), var10);
      double var10004 = var6 + (double)Constants.cd<"c",1496>();
      Object[] var10007 = new Object[]{null, null, null, null, var8 + (double)Constants.cd<"c",1497>()};
      var10007[3] = var10004;
      var10007[2] = var12;
      var10007[1] = var4;
      var10007[0] = var10001;
      i<"G">(var2, var10007, (long)Constants.cl<"c",14514>(), var10);
      var10001 = i<"H">((long)Constants.cl<"c",14515>(), var10);
      var10007 = new Object[]{null, null, null, null, var8};
      var10007[3] = var6;
      var10007[2] = var12;
      var10007[1] = var4;
      var10007[0] = var10001;
      i<"G">(var2, var10007, (long)Constants.cl<"c",14516>(), var10);
      var10007 = new Object[]{null, null, null, null, var8 - (double)Constants.cd<"c",1498>()};
      var10007[3] = var6;
      var10007[2] = var12;
      var10007[1] = var4;
      var10007[0] = var3;
      i<"G">(var2, var10007, (long)Constants.cl<"c",14517>(), var10);
   }

   private void _/* $VF was: 2*/(Object[] param1) {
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
      // 004: checkcast dev/krypton/1C
      // 007: astore 2
      // 008: dup
      // 009: bipush 1
      // 00a: aaload
      // 00b: checkcast dev/krypton/3h
      // 00e: astore 3
      // 00f: dup
      // 010: bipush 0
      // 011: aaload
      // 012: checkcast java/lang/Long
      // 015: invokevirtual java/lang/Long.longValue ()J
      // 018: lstore 4
      // 01a: pop
      // 01b: getstatic dev/krypton/3V.b J
      // 01e: lload 4
      // 020: lxor
      // 021: lstore 4
      // 023: lload 4
      // 025: dup2
      // 026: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14518 ]
      // 029: lxor
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14519 ]
      // 02d: land
      // 02e: lstore 6
      // 030: dup2
      // 031: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14520 ]
      // 034: lxor
      // 035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14521 ]
      // 038: land
      // 039: lstore 8
      // 03b: dup2
      // 03c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14522 ]
      // 03f: lxor
      // 040: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14523 ]
      // 043: land
      // 044: lstore 10
      // 046: dup2
      // 047: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14524 ]
      // 04a: lxor
      // 04b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14525 ]
      // 04e: land
      // 04f: lstore 12
      // 051: dup2
      // 052: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14526 ]
      // 055: lxor
      // 056: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14527 ]
      // 059: land
      // 05a: lstore 14
      // 05c: dup2
      // 05d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14528 ]
      // 060: lxor
      // 061: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14529 ]
      // 064: land
      // 065: lstore 16
      // 067: dup2
      // 068: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14530 ]
      // 06b: lxor
      // 06c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14531 ]
      // 06f: land
      // 070: lstore 18
      // 072: dup2
      // 073: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14532 ]
      // 076: lxor
      // 077: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14533 ]
      // 07a: land
      // 07b: lstore 20
      // 07d: pop2
      // 07e: aload 0
      // 07f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14534 ]
      // 082: lload 4
      // 084: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: aload 0
      // 08a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14535 ]
      // 08d: lload 4
      // 08f: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: lload 12
      // 096: bipush 2
      // 097: anewarray 247
      // 09a: dup_x2
      // 09b: dup_x2
      // 09c: pop
      // 09d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a0: bipush 1
      // 0a1: swap
      // 0a2: aastore
      // 0a3: dup_x1
      // 0a4: swap
      // 0a5: bipush 0
      // 0a6: swap
      // 0a7: aastore
      // 0a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14536 ]
      // 0ab: lload 4
      // 0ad: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: pop
      // 0b3: invokestatic dev/krypton/1Z.5 ()I
      // 0b6: aload 0
      // 0b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14537 ]
      // 0ba: lload 4
      // 0bc: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: aload 0
      // 0c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14538 ]
      // 0c5: lload 4
      // 0c7: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: lload 12
      // 0ce: bipush 2
      // 0cf: anewarray 247
      // 0d2: dup_x2
      // 0d3: dup_x2
      // 0d4: pop
      // 0d5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d8: bipush 1
      // 0d9: swap
      // 0da: aastore
      // 0db: dup_x1
      // 0dc: swap
      // 0dd: bipush 0
      // 0de: swap
      // 0df: aastore
      // 0e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14539 ]
      // 0e3: lload 4
      // 0e5: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: pop
      // 0eb: aload 2
      // 0ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14540 ]
      // 0ef: lload 4
      // 0f1: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: aload 2
      // 0f7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14541 ]
      // 0fa: lload 4
      // 0fc: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1499 ]
      // 104: ddiv
      // 105: dadd
      // 106: aload 0
      // 107: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14542 ]
      // 10a: lload 4
      // 10c: invokedynamic Â (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: dmul
      // 112: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14543 ]
      // 115: lload 4
      // 117: invokedynamic l (DJJ)J bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: l2d
      // 11d: aload 0
      // 11e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14544 ]
      // 121: lload 4
      // 123: invokedynamic Â (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: ddiv
      // 129: dstore 23
      // 12b: istore 22
      // 12d: aload 0
      // 12e: iload 22
      // 130: ifeq 1a0
      // 133: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14545 ]
      // 136: lload 4
      // 138: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14546 ]
      // 140: lload 4
      // 142: invokedynamic Â (Ljava/lang/Object;JJ)I bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1685 ]
      // 14a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14547 ]
      // 14d: lload 4
      // 14f: lxor
      // 150: invokedynamic q (IJ)I bsm=dev/krypton/3V.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: if_icmplt 198
      // 158: goto 15f
      // 15b: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 15e: athrow
      // 15f: aload 0
      // 160: iload 22
      // 162: ifeq 1a0
      // 165: goto 16c
      // 168: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 16b: athrow
      // 16c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14548 ]
      // 16f: lload 4
      // 171: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 176: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14549 ]
      // 179: lload 4
      // 17b: invokedynamic Â (Ljava/lang/Object;JJ)I bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 180: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1686 ]
      // 183: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14550 ]
      // 186: lload 4
      // 188: lxor
      // 189: invokedynamic q (IJ)I bsm=dev/krypton/3V.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e: if_icmpge 1d1
      // 191: goto 198
      // 194: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 197: athrow
      // 198: aload 0
      // 199: goto 1a0
      // 19c: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 19f: athrow
      // 1a0: aload 3
      // 1a1: lload 8
      // 1a3: aload 2
      // 1a4: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1500 ]
      // 1a7: bipush 4
      // 1a8: anewarray 247
      // 1ab: dup_x2
      // 1ac: dup_x2
      // 1ad: pop
      // 1ae: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1b1: bipush 3
      // 1b2: swap
      // 1b3: aastore
      // 1b4: dup_x1
      // 1b5: swap
      // 1b6: bipush 2
      // 1b7: swap
      // 1b8: aastore
      // 1b9: dup_x2
      // 1ba: dup_x2
      // 1bb: pop
      // 1bc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1bf: bipush 1
      // 1c0: swap
      // 1c1: aastore
      // 1c2: dup_x1
      // 1c3: swap
      // 1c4: bipush 0
      // 1c5: swap
      // 1c6: aastore
      // 1c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14551 ]
      // 1ca: lload 4
      // 1cc: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d1: new dev/krypton/1C
      // 1d4: dup
      // 1d5: aload 2
      // 1d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14552 ]
      // 1d9: lload 4
      // 1db: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e0: aload 2
      // 1e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14553 ]
      // 1e4: lload 4
      // 1e6: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1eb: dload 23
      // 1ed: aload 2
      // 1ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14554 ]
      // 1f1: lload 4
      // 1f3: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f8: dsub
      // 1f9: aload 2
      // 1fa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14555 ]
      // 1fd: lload 4
      // 1ff: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 204: invokespecial dev/krypton/1C.<init> (DDDD)V
      // 207: astore 25
      // 209: new dev/krypton/1C
      // 20c: dup
      // 20d: dload 23
      // 20f: aload 2
      // 210: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14556 ]
      // 213: lload 4
      // 215: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21a: aload 2
      // 21b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14557 ]
      // 21e: lload 4
      // 220: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 225: dload 23
      // 227: dsub
      // 228: aload 2
      // 229: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14558 ]
      // 22c: lload 4
      // 22e: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 233: invokespecial dev/krypton/1C.<init> (DDDD)V
      // 236: astore 26
      // 238: aload 3
      // 239: aload 0
      // 23a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14559 ]
      // 23d: lload 4
      // 23f: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 244: aload 25
      // 246: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14560 ]
      // 249: lload 4
      // 24b: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 250: aload 25
      // 252: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14561 ]
      // 255: lload 4
      // 257: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25c: aload 25
      // 25e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14562 ]
      // 261: lload 4
      // 263: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 268: aload 25
      // 26a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14563 ]
      // 26d: lload 4
      // 26f: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 274: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1501 ]
      // 277: lload 18
      // 279: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1502 ]
      // 27c: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1503 ]
      // 27f: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1504 ]
      // 282: bipush 10
      // 284: anewarray 247
      // 287: dup_x2
      // 288: dup_x2
      // 289: pop
      // 28a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 28d: bipush 9
      // 28f: swap
      // 290: aastore
      // 291: dup_x2
      // 292: dup_x2
      // 293: pop
      // 294: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 297: bipush 8
      // 299: swap
      // 29a: aastore
      // 29b: dup_x2
      // 29c: dup_x2
      // 29d: pop
      // 29e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2a1: bipush 7
      // 2a3: swap
      // 2a4: aastore
      // 2a5: dup_x2
      // 2a6: dup_x2
      // 2a7: pop
      // 2a8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2ab: bipush 6
      // 2ad: swap
      // 2ae: aastore
      // 2af: dup_x2
      // 2b0: dup_x2
      // 2b1: pop
      // 2b2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2b5: bipush 5
      // 2b6: swap
      // 2b7: aastore
      // 2b8: dup_x2
      // 2b9: dup_x2
      // 2ba: pop
      // 2bb: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2be: bipush 4
      // 2bf: swap
      // 2c0: aastore
      // 2c1: dup_x2
      // 2c2: dup_x2
      // 2c3: pop
      // 2c4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2c7: bipush 3
      // 2c8: swap
      // 2c9: aastore
      // 2ca: dup_x2
      // 2cb: dup_x2
      // 2cc: pop
      // 2cd: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2d0: bipush 2
      // 2d1: swap
      // 2d2: aastore
      // 2d3: dup_x2
      // 2d4: dup_x2
      // 2d5: pop
      // 2d6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2d9: bipush 1
      // 2da: swap
      // 2db: aastore
      // 2dc: dup_x1
      // 2dd: swap
      // 2de: bipush 0
      // 2df: swap
      // 2e0: aastore
      // 2e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14564 ]
      // 2e4: lload 4
      // 2e6: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2eb: aload 3
      // 2ec: aload 0
      // 2ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14565 ]
      // 2f0: lload 4
      // 2f2: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f7: aload 26
      // 2f9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14566 ]
      // 2fc: lload 4
      // 2fe: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 303: aload 26
      // 305: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14567 ]
      // 308: lload 4
      // 30a: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30f: aload 26
      // 311: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14568 ]
      // 314: lload 4
      // 316: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31b: aload 26
      // 31d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14569 ]
      // 320: lload 4
      // 322: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 327: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1505 ]
      // 32a: lload 18
      // 32c: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1506 ]
      // 32f: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1507 ]
      // 332: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1508 ]
      // 335: bipush 10
      // 337: anewarray 247
      // 33a: dup_x2
      // 33b: dup_x2
      // 33c: pop
      // 33d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 340: bipush 9
      // 342: swap
      // 343: aastore
      // 344: dup_x2
      // 345: dup_x2
      // 346: pop
      // 347: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 34a: bipush 8
      // 34c: swap
      // 34d: aastore
      // 34e: dup_x2
      // 34f: dup_x2
      // 350: pop
      // 351: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 354: bipush 7
      // 356: swap
      // 357: aastore
      // 358: dup_x2
      // 359: dup_x2
      // 35a: pop
      // 35b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 35e: bipush 6
      // 360: swap
      // 361: aastore
      // 362: dup_x2
      // 363: dup_x2
      // 364: pop
      // 365: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 368: bipush 5
      // 369: swap
      // 36a: aastore
      // 36b: dup_x2
      // 36c: dup_x2
      // 36d: pop
      // 36e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 371: bipush 4
      // 372: swap
      // 373: aastore
      // 374: dup_x2
      // 375: dup_x2
      // 376: pop
      // 377: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 37a: bipush 3
      // 37b: swap
      // 37c: aastore
      // 37d: dup_x2
      // 37e: dup_x2
      // 37f: pop
      // 380: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 383: bipush 2
      // 384: swap
      // 385: aastore
      // 386: dup_x2
      // 387: dup_x2
      // 388: pop
      // 389: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 38c: bipush 1
      // 38d: swap
      // 38e: aastore
      // 38f: dup_x1
      // 390: swap
      // 391: bipush 0
      // 392: swap
      // 393: aastore
      // 394: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14570 ]
      // 397: lload 4
      // 399: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39e: aload 0
      // 39f: aload 3
      // 3a0: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1687 ]
      // 3a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14571 ]
      // 3a6: lload 4
      // 3a8: lxor
      // 3a9: invokedynamic z (IJ)Ljava/lang/String; bsm=dev/krypton/3V.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ae: aload 25
      // 3b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14572 ]
      // 3b3: lload 4
      // 3b5: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ba: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1509 ]
      // 3bd: dadd
      // 3be: aload 0
      // 3bf: lload 10
      // 3c1: aload 3
      // 3c2: aload 25
      // 3c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14573 ]
      // 3c7: lload 4
      // 3c9: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ce: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1510 ]
      // 3d1: dsub
      // 3d2: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1511 ]
      // 3d5: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1512 ]
      // 3d8: bipush 5
      // 3d9: anewarray 247
      // 3dc: dup_x2
      // 3dd: dup_x2
      // 3de: pop
      // 3df: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3e2: bipush 4
      // 3e3: swap
      // 3e4: aastore
      // 3e5: dup_x2
      // 3e6: dup_x2
      // 3e7: pop
      // 3e8: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3eb: bipush 3
      // 3ec: swap
      // 3ed: aastore
      // 3ee: dup_x2
      // 3ef: dup_x2
      // 3f0: pop
      // 3f1: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3f4: bipush 2
      // 3f5: swap
      // 3f6: aastore
      // 3f7: dup_x1
      // 3f8: swap
      // 3f9: bipush 1
      // 3fa: swap
      // 3fb: aastore
      // 3fc: dup_x2
      // 3fd: dup_x2
      // 3fe: pop
      // 3ff: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 402: bipush 0
      // 403: swap
      // 404: aastore
      // 405: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14574 ]
      // 408: lload 4
      // 40a: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40f: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1513 ]
      // 412: aload 0
      // 413: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14575 ]
      // 416: lload 4
      // 418: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41d: lload 14
      // 41f: dup2_x1
      // 420: pop2
      // 421: bipush 2
      // 422: anewarray 247
      // 425: dup_x1
      // 426: swap
      // 427: bipush 1
      // 428: swap
      // 429: aastore
      // 42a: dup_x2
      // 42b: dup_x2
      // 42c: pop
      // 42d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 430: bipush 0
      // 431: swap
      // 432: aastore
      // 433: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14576 ]
      // 436: lload 4
      // 438: invokedynamic l (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43d: lload 16
      // 43f: dup2_x1
      // 440: pop2
      // 441: bipush 7
      // 443: anewarray 247
      // 446: dup_x1
      // 447: swap
      // 448: bipush 6
      // 44a: swap
      // 44b: aastore
      // 44c: dup_x2
      // 44d: dup_x2
      // 44e: pop
      // 44f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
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
      // 470: dup_x1
      // 471: swap
      // 472: bipush 1
      // 473: swap
      // 474: aastore
      // 475: dup_x1
      // 476: swap
      // 477: bipush 0
      // 478: swap
      // 479: aastore
      // 47a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14577 ]
      // 47d: lload 4
      // 47f: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 484: aload 0
      // 485: aload 3
      // 486: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1688 ]
      // 489: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14578 ]
      // 48c: lload 4
      // 48e: lxor
      // 48f: invokedynamic z (IJ)Ljava/lang/String; bsm=dev/krypton/3V.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 494: aload 26
      // 496: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14579 ]
      // 499: lload 4
      // 49b: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a0: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1514 ]
      // 4a3: dadd
      // 4a4: aload 0
      // 4a5: lload 10
      // 4a7: aload 3
      // 4a8: aload 26
      // 4aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14580 ]
      // 4ad: lload 4
      // 4af: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b4: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1515 ]
      // 4b7: dsub
      // 4b8: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1516 ]
      // 4bb: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1517 ]
      // 4be: bipush 5
      // 4bf: anewarray 247
      // 4c2: dup_x2
      // 4c3: dup_x2
      // 4c4: pop
      // 4c5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4c8: bipush 4
      // 4c9: swap
      // 4ca: aastore
      // 4cb: dup_x2
      // 4cc: dup_x2
      // 4cd: pop
      // 4ce: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4d1: bipush 3
      // 4d2: swap
      // 4d3: aastore
      // 4d4: dup_x2
      // 4d5: dup_x2
      // 4d6: pop
      // 4d7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4da: bipush 2
      // 4db: swap
      // 4dc: aastore
      // 4dd: dup_x1
      // 4de: swap
      // 4df: bipush 1
      // 4e0: swap
      // 4e1: aastore
      // 4e2: dup_x2
      // 4e3: dup_x2
      // 4e4: pop
      // 4e5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4e8: bipush 0
      // 4e9: swap
      // 4ea: aastore
      // 4eb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14581 ]
      // 4ee: lload 4
      // 4f0: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f5: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1518 ]
      // 4f8: aload 0
      // 4f9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14582 ]
      // 4fc: lload 4
      // 4fe: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 503: lload 14
      // 505: dup2_x1
      // 506: pop2
      // 507: bipush 2
      // 508: anewarray 247
      // 50b: dup_x1
      // 50c: swap
      // 50d: bipush 1
      // 50e: swap
      // 50f: aastore
      // 510: dup_x2
      // 511: dup_x2
      // 512: pop
      // 513: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 516: bipush 0
      // 517: swap
      // 518: aastore
      // 519: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14583 ]
      // 51c: lload 4
      // 51e: invokedynamic l (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 523: lload 16
      // 525: dup2_x1
      // 526: pop2
      // 527: bipush 7
      // 529: anewarray 247
      // 52c: dup_x1
      // 52d: swap
      // 52e: bipush 6
      // 530: swap
      // 531: aastore
      // 532: dup_x2
      // 533: dup_x2
      // 534: pop
      // 535: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 538: bipush 5
      // 539: swap
      // 53a: aastore
      // 53b: dup_x2
      // 53c: dup_x2
      // 53d: pop
      // 53e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 541: bipush 4
      // 542: swap
      // 543: aastore
      // 544: dup_x2
      // 545: dup_x2
      // 546: pop
      // 547: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 54a: bipush 3
      // 54b: swap
      // 54c: aastore
      // 54d: dup_x2
      // 54e: dup_x2
      // 54f: pop
      // 550: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 553: bipush 2
      // 554: swap
      // 555: aastore
      // 556: dup_x1
      // 557: swap
      // 558: bipush 1
      // 559: swap
      // 55a: aastore
      // 55b: dup_x1
      // 55c: swap
      // 55d: bipush 0
      // 55e: swap
      // 55f: aastore
      // 560: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14584 ]
      // 563: lload 4
      // 565: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56a: aload 0
      // 56b: aload 3
      // 56c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1689 ]
      // 56f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14585 ]
      // 572: lload 4
      // 574: lxor
      // 575: invokedynamic z (IJ)Ljava/lang/String; bsm=dev/krypton/3V.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57a: lload 20
      // 57c: aload 25
      // 57e: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1519 ]
      // 581: aload 0
      // 582: lload 6
      // 584: invokedynamic run (Ldev/krypton/3V;J)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, dev/krypton/3V.5 (J)V, ()V ]
      // 589: aconst_null
      // 58a: aconst_null
      // 58b: bipush 0
      // 58c: bipush 9
      // 58e: anewarray 247
      // 591: dup_x1
      // 592: swap
      // 593: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 596: bipush 8
      // 598: swap
      // 599: aastore
      // 59a: dup_x1
      // 59b: swap
      // 59c: bipush 7
      // 59e: swap
      // 59f: aastore
      // 5a0: dup_x1
      // 5a1: swap
      // 5a2: bipush 6
      // 5a4: swap
      // 5a5: aastore
      // 5a6: dup_x1
      // 5a7: swap
      // 5a8: bipush 5
      // 5a9: swap
      // 5aa: aastore
      // 5ab: dup_x2
      // 5ac: dup_x2
      // 5ad: pop
      // 5ae: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5b1: bipush 4
      // 5b2: swap
      // 5b3: aastore
      // 5b4: dup_x1
      // 5b5: swap
      // 5b6: bipush 3
      // 5b7: swap
      // 5b8: aastore
      // 5b9: dup_x2
      // 5ba: dup_x2
      // 5bb: pop
      // 5bc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5bf: bipush 2
      // 5c0: swap
      // 5c1: aastore
      // 5c2: dup_x1
      // 5c3: swap
      // 5c4: bipush 1
      // 5c5: swap
      // 5c6: aastore
      // 5c7: dup_x1
      // 5c8: swap
      // 5c9: bipush 0
      // 5ca: swap
      // 5cb: aastore
      // 5cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14586 ]
      // 5cf: lload 4
      // 5d1: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d6: return
   }

   private void _/* $VF was: 1*/(Object[] param1) {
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
      // 002: bipush 3
      // 003: aaload
      // 004: checkcast java/lang/Double
      // 007: invokevirtual java/lang/Double.doubleValue ()D
      // 00a: dstore 6
      // 00c: dup
      // 00d: bipush 2
      // 00e: aaload
      // 00f: checkcast dev/krypton/1C
      // 012: astore 5
      // 014: dup
      // 015: bipush 0
      // 016: aaload
      // 017: checkcast dev/krypton/3h
      // 01a: astore 2
      // 01b: dup
      // 01c: bipush 1
      // 01d: aaload
      // 01e: checkcast java/lang/Long
      // 021: invokevirtual java/lang/Long.longValue ()J
      // 024: lstore 3
      // 025: pop
      // 026: getstatic dev/krypton/3V.b J
      // 029: lload 3
      // 02a: lxor
      // 02b: lstore 3
      // 02c: lload 3
      // 02d: dup2
      // 02e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14587 ]
      // 031: lxor
      // 032: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14588 ]
      // 035: land
      // 036: lstore 8
      // 038: pop2
      // 039: aload 2
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14589 ]
      // 03d: lload 3
      // 03e: invokedynamic H (JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: aload 5
      // 045: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14590 ]
      // 048: lload 3
      // 049: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: aload 5
      // 050: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14591 ]
      // 053: lload 3
      // 054: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: aload 5
      // 05b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14592 ]
      // 05e: lload 3
      // 05f: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: aload 5
      // 066: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14593 ]
      // 069: lload 3
      // 06a: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: lload 8
      // 071: dup2_x2
      // 072: pop2
      // 073: dload 6
      // 075: bipush 7
      // 077: anewarray 247
      // 07a: dup_x2
      // 07b: dup_x2
      // 07c: pop
      // 07d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 080: bipush 6
      // 082: swap
      // 083: aastore
      // 084: dup_x2
      // 085: dup_x2
      // 086: pop
      // 087: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 08a: bipush 5
      // 08b: swap
      // 08c: aastore
      // 08d: dup_x2
      // 08e: dup_x2
      // 08f: pop
      // 090: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 093: bipush 4
      // 094: swap
      // 095: aastore
      // 096: dup_x2
      // 097: dup_x2
      // 098: pop
      // 099: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 09c: bipush 3
      // 09d: swap
      // 09e: aastore
      // 09f: dup_x2
      // 0a0: dup_x2
      // 0a1: pop
      // 0a2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0a5: bipush 2
      // 0a6: swap
      // 0a7: aastore
      // 0a8: dup_x2
      // 0a9: dup_x2
      // 0aa: pop
      // 0ab: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0ae: bipush 1
      // 0af: swap
      // 0b0: aastore
      // 0b1: dup_x1
      // 0b2: swap
      // 0b3: bipush 0
      // 0b4: swap
      // 0b5: aastore
      // 0b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14594 ]
      // 0b9: lload 3
      // 0ba: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: invokestatic dev/krypton/1Z.0 ()I
      // 0c2: aload 5
      // 0c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14595 ]
      // 0c7: lload 3
      // 0c8: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1520 ]
      // 0d0: ddiv
      // 0d1: dstore 11
      // 0d3: istore 10
      // 0d5: aload 5
      // 0d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14596 ]
      // 0da: lload 3
      // 0db: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: dload 11
      // 0e2: ddiv
      // 0e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14597 ]
      // 0e6: lload 3
      // 0e7: invokedynamic l (DJJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: d2i
      // 0ed: istore 13
      // 0ef: bipush 0
      // 0f0: istore 14
      // 0f2: iload 14
      // 0f4: iload 13
      // 0f6: if_icmpge 283
      // 0f9: aload 5
      // 0fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14598 ]
      // 0fe: lload 3
      // 0ff: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: iload 14
      // 106: i2d
      // 107: dload 11
      // 109: dmul
      // 10a: dadd
      // 10b: dstore 15
      // 10d: dload 15
      // 10f: dload 11
      // 111: dadd
      // 112: aload 5
      // 114: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14599 ]
      // 117: lload 3
      // 118: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14600 ]
      // 120: lload 3
      // 121: invokedynamic l (DDJJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: dstore 17
      // 128: bipush 0
      // 129: istore 19
      // 12b: iload 19
      // 12d: bipush 4
      // 12e: if_icmpge 273
      // 131: iload 14
      // 133: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14601 ]
      // 136: lload 3
      // 137: lcmp
      // 138: ifle 165
      // 13b: iload 10
      // 13d: ifne 165
      // 140: iload 19
      // 142: iadd
      // 143: iload 10
      // 145: ifne 0f4
      // 148: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14602 ]
      // 14b: lload 3
      // 14c: lcmp
      // 14d: iflt 129
      // 150: goto 157
      // 153: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 156: athrow
      // 157: bipush 1
      // 158: iand
      // 159: ifne 163
      // 15c: goto 26b
      // 15f: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 162: athrow
      // 163: iload 19
      // 165: iload 10
      // 167: ifne 1c1
      // 16a: ifeq 195
      // 16d: goto 174
      // 170: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 173: athrow
      // 174: iload 19
      // 176: lload 3
      // 177: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14603 ]
      // 17a: lcmp
      // 17b: ifgt 1c1
      // 17e: iload 10
      // 180: ifne 1c1
      // 183: goto 18a
      // 186: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 189: athrow
      // 18a: bipush 3
      // 18b: if_icmpne 1e6
      // 18e: goto 195
      // 191: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 194: athrow
      // 195: dload 15
      // 197: aload 5
      // 199: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14604 ]
      // 19c: lload 3
      // 19d: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a2: lload 3
      // 1a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14605 ]
      // 1a6: lcmp
      // 1a7: ifgt 1db
      // 1aa: iload 10
      // 1ac: ifne 1db
      // 1af: goto 1b6
      // 1b2: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1b5: athrow
      // 1b6: dload 6
      // 1b8: dadd
      // 1b9: dcmpg
      // 1ba: goto 1c1
      // 1bd: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1c0: athrow
      // 1c1: iflt 26b
      // 1c4: dload 17
      // 1c6: aload 5
      // 1c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14606 ]
      // 1cb: lload 3
      // 1cc: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d1: dload 6
      // 1d3: dsub
      // 1d4: goto 1db
      // 1d7: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1da: athrow
      // 1db: dcmpl
      // 1dc: ifle 1e6
      // 1df: goto 26b
      // 1e2: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1e5: athrow
      // 1e6: aload 2
      // 1e7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14607 ]
      // 1ea: lload 3
      // 1eb: invokedynamic H (JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f0: dload 15
      // 1f2: aload 5
      // 1f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14608 ]
      // 1f7: lload 3
      // 1f8: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fd: iload 19
      // 1ff: i2d
      // 200: dload 11
      // 202: dmul
      // 203: dadd
      // 204: dload 17
      // 206: aload 5
      // 208: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14609 ]
      // 20b: lload 3
      // 20c: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 211: iload 19
      // 213: bipush 1
      // 214: iadd
      // 215: i2d
      // 216: dload 11
      // 218: dmul
      // 219: dadd
      // 21a: lload 8
      // 21c: dup2_x2
      // 21d: pop2
      // 21e: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1521 ]
      // 221: bipush 7
      // 223: anewarray 247
      // 226: dup_x2
      // 227: dup_x2
      // 228: pop
      // 229: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 22c: bipush 6
      // 22e: swap
      // 22f: aastore
      // 230: dup_x2
      // 231: dup_x2
      // 232: pop
      // 233: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 236: bipush 5
      // 237: swap
      // 238: aastore
      // 239: dup_x2
      // 23a: dup_x2
      // 23b: pop
      // 23c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 23f: bipush 4
      // 240: swap
      // 241: aastore
      // 242: dup_x2
      // 243: dup_x2
      // 244: pop
      // 245: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 248: bipush 3
      // 249: swap
      // 24a: aastore
      // 24b: dup_x2
      // 24c: dup_x2
      // 24d: pop
      // 24e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 251: bipush 2
      // 252: swap
      // 253: aastore
      // 254: dup_x2
      // 255: dup_x2
      // 256: pop
      // 257: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 25a: bipush 1
      // 25b: swap
      // 25c: aastore
      // 25d: dup_x1
      // 25e: swap
      // 25f: bipush 0
      // 260: swap
      // 261: aastore
      // 262: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14610 ]
      // 265: lload 3
      // 266: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26b: iinc 19 1
      // 26e: iload 10
      // 270: ifeq 12b
      // 273: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14611 ]
      // 276: lload 3
      // 277: lcmp
      // 278: iflt 26e
      // 27b: iinc 14 1
      // 27e: iload 10
      // 280: ifeq 0f2
      // 283: return
   }

   private static 2l _/* $VF was: 6*/(Object[] var0) {
      long var1 = (Long)var0[0];
      2l var3 = (2l)var0[1];
      var1 = b ^ var1;
      double var4 = (double)Constants.cd<"c",1522>() * i<"Â">(var3, (long)Constants.cl<"c",14612>(), var1)
         + (double)Constants.cd<"c",1523>() * i<"Â">(var3, (long)Constants.cl<"c",14613>(), var1)
         + (double)Constants.cd<"c",1524>() * i<"Â">(var3, (long)Constants.cl<"c",14614>(), var1);

      try {
         if (var4 > (double)Constants.cd<"c",1525>()) {
            return i<"H">((long)Constants.cl<"c",14615>(), var1);
         }
      } catch (2Q var6) {
         throw a(var6);
      }

      return i<"H">((long)Constants.cl<"c",14616>(), var1);
   }

   private 2l _/* $VF was: 0*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      long var4 = (var2 ^ (long)Constants.cl<"c",14617>()) & (long)Constants.cl<"c",14618>();
      return new 2l(
         i<"Â">(i<"Â">(this, (long)Constants.cl<"c",14619>(), var2), (long)Constants.cl<"c",14620>(), var2),
         i<"Â">(i<"Â">(this, (long)Constants.cl<"c",14621>(), var2), (long)Constants.cl<"c",14622>(), var2),
         i<"Â">(i<"Â">(this, (long)Constants.cl<"c",14623>(), var2), (long)Constants.cl<"c",14624>(), var2),
         i<"Â">(this, (long)Constants.cl<"c",14625>(), var2),
         var4
      );
   }

   private void _/* $VF was: 0*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      long var4 = (var2 ^ (long)Constants.cl<"c",14626>()) & (long)Constants.cl<"c",14627>();
      long var6 = (var2 ^ (long)Constants.cl<"c",14628>()) & (long)Constants.cl<"c",14629>();
      long var8 = (var2 ^ (long)Constants.cl<"c",14630>()) & (long)Constants.cl<"c",14631>();
      long var10 = (var2 ^ (long)Constants.cl<"c",14632>()) & (long)Constants.cl<"c",14633>();
      long var12 = (var2 ^ (long)Constants.cl<"c",14634>()) & (long)Constants.cl<"c",14635>();
      float var10000 = (float)(i<"Â">(this, (long)Constants.cl<"c",14636>(), var2) / (double)Constants.cd<"c",1526>());
      float var10001 = (float)i<"Â">(this, (long)Constants.cl<"c",14637>(), var2);
      float var10002 = (float)i<"Â">(this, (long)Constants.cl<"c",14638>(), var2);
      Object[] var10005 = new Object[]{null, null, null, var10};
      var10005[2] = var10002;
      var10005[1] = var10001;
      var10005[0] = var10000;
      int var14 = i<"l">(var10005, (long)Constants.cl<"c",14639>(), var2);
      2l var17 = i<"Â">(this, (long)Constants.cl<"c",14640>(), var2);
      int var18 = var14 >> d<"q">((int)Constants.ci<"c",1690>(), (long)Constants.cl<"c",14641>() ^ var2)
         & d<"q">((int)Constants.ci<"c",1691>(), (long)Constants.cl<"c",14642>() ^ var2);
      int var10003 = var14 >> d<"q">((int)Constants.ci<"c",1692>(), (long)Constants.cl<"c",14643>() ^ var2)
         & d<"q">((int)Constants.ci<"c",1693>(), (long)Constants.cl<"c",14644>() ^ var2);
      int var10004 = var14 & d<"q">((int)Constants.ci<"c",1694>(), (long)Constants.cl<"c",14645>() ^ var2);
      Object[] var10007 = new Object[]{null, null, null, null, i<"Â">(this, (long)Constants.cl<"c",14646>(), var2)};
      var10007[3] = var10004;
      var10007[2] = var10003;
      var10007[1] = var18;
      var10007[0] = var4;
      i<"G">(var17, var10007, (long)Constants.cl<"c",14647>(), var2);
      2l var15 = i<"G">(this, new Object[]{var6}, (long)Constants.cl<"c",14648>(), var2);
      i<"G">(i<"Â">(this, (long)Constants.cl<"c",14649>(), var2), new Object[]{var12, var15}, (long)Constants.cl<"c",14650>(), var2);
      var10005 = new Object[]{null, null, i<"Â">(this, (long)Constants.cl<"c",14651>(), var2)};
      var10005[1] = var8;
      var10005[0] = var15;
      i<"G">(this, var10005, (long)Constants.cl<"c",14652>(), var2);
   }

   private void _c/* $VF was: 9c*/(Object[] param1) {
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
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 4
      // 0c: dup
      // 0d: bipush 0
      // 0e: aaload
      // 0f: checkcast java/lang/Integer
      // 12: invokevirtual java/lang/Integer.intValue ()I
      // 15: istore 6
      // 17: dup
      // 18: bipush 1
      // 19: aaload
      // 1a: checkcast java/lang/Long
      // 1d: invokevirtual java/lang/Long.longValue ()J
      // 20: lstore 2
      // 21: dup
      // 22: bipush 2
      // 23: aaload
      // 24: checkcast java/lang/Integer
      // 27: invokevirtual java/lang/Integer.intValue ()I
      // 2a: istore 5
      // 2c: pop
      // 2d: getstatic dev/krypton/3V.b J
      // 30: lload 2
      // 31: lxor
      // 32: lstore 2
      // 33: lload 2
      // 34: dup2
      // 35: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14653 ]
      // 38: lxor
      // 39: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14654 ]
      // 3c: land
      // 3d: lstore 7
      // 3f: pop2
      // 40: invokestatic dev/krypton/1Z.0 ()I
      // 43: istore 9
      // 45: iload 6
      // 47: iload 5
      // 49: iload 4
      // 4b: lload 7
      // 4d: aconst_null
      // 4e: bipush 5
      // 4f: anewarray 247
      // 52: dup_x1
      // 53: swap
      // 54: bipush 4
      // 55: swap
      // 56: aastore
      // 57: dup_x2
      // 58: dup_x2
      // 59: pop
      // 5a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5d: bipush 3
      // 5e: swap
      // 5f: aastore
      // 60: dup_x1
      // 61: swap
      // 62: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 65: bipush 2
      // 66: swap
      // 67: aastore
      // 68: dup_x1
      // 69: swap
      // 6a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 6d: bipush 1
      // 6e: swap
      // 6f: aastore
      // 70: dup_x1
      // 71: swap
      // 72: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 75: bipush 0
      // 76: swap
      // 77: aastore
      // 78: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14655 ]
      // 7b: lload 2
      // 7c: invokedynamic l (Ljava/lang/Object;JJ)[F bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: astore 10
      // 83: iload 9
      // 85: ifne d2
      // 88: aload 10
      // 8a: bipush 1
      // 8b: faload
      // 8c: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 187 ]
      // 8f: fcmpl
      // 90: ifle b4
      // 93: goto 9a
      // 96: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 99: athrow
      // 9a: aload 0
      // 9b: aload 10
      // 9d: bipush 0
      // 9e: faload
      // 9f: f2d
      // a0: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1527 ]
      // a3: dmul
      // a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14656 ]
      // a7: lload 2
      // a8: invokedynamic Ç (Ljava/lang/Object;DJJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ad: goto b4
      // b0: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // b3: athrow
      // b4: aload 0
      // b5: aload 10
      // b7: bipush 1
      // b8: faload
      // b9: f2d
      // ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14657 ]
      // bd: lload 2
      // be: invokedynamic Ç (Ljava/lang/Object;DJJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c3: aload 0
      // c4: aload 10
      // c6: bipush 2
      // c7: faload
      // c8: f2d
      // c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14658 ]
      // cc: lload 2
      // cd: invokedynamic Ç (Ljava/lang/Object;DJJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d2: return
   }

   private void _/* $VF was: 5*/(char var1, int var2, short var3, 2l var4) {
      long var5 = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ b;
      long var7 = (var5 ^ (long)Constants.cl<"c",14659>()) & (long)Constants.cl<"c",14660>();
      long var9 = (var5 ^ (long)Constants.cl<"c",14661>()) & (long)Constants.cl<"c",14662>();
      long var11 = (var5 ^ (long)Constants.cl<"c",14663>()) & (long)Constants.cl<"c",14664>();
      long var13 = (var5 ^ (long)Constants.cl<"c",14665>()) & (long)Constants.cl<"c",14666>();
      long var15 = (var5 ^ (long)Constants.cl<"c",14667>()) & (long)Constants.cl<"c",14668>();
      int var10001 = i<"Â">(var4, (long)Constants.cl<"c",14669>(), var5);
      Object[] var10006 = new Object[]{null, null, null, i<"Â">(var4, (long)Constants.cl<"c",14671>(), var5)};
      var10006[2] = i<"Â">(var4, (long)Constants.cl<"c",14670>(), var5);
      var10006[1] = var11;
      var10006[0] = var10001;
      i<"G">(this, var10006, (long)Constants.cl<"c",14672>(), var5);
      i<"Ç">(this, i<"Â">(var4, (long)Constants.cl<"c",14673>(), var5), (long)Constants.cl<"c",14674>(), var5);
      float var10000 = (float)(i<"Â">(this, (long)Constants.cl<"c",14675>(), var5) / (double)Constants.cd<"c",1528>());
      float var19 = (float)i<"Â">(this, (long)Constants.cl<"c",14676>(), var5);
      float var10002 = (float)i<"Â">(this, (long)Constants.cl<"c",14677>(), var5);
      Object[] var10005 = new Object[]{null, null, null, var15};
      var10005[2] = var10002;
      var10005[1] = var19;
      var10005[0] = var10000;
      int var17 = i<"l">(var10005, (long)Constants.cl<"c",14678>(), var5);
      2l var18 = i<"Â">(this, (long)Constants.cl<"c",14679>(), var5);
      int var21 = var17 >> d<"q">((int)Constants.ci<"c",1695>(), (long)Constants.cl<"c",14680>() ^ var5)
         & d<"q">((int)Constants.ci<"c",1696>(), (long)Constants.cl<"c",14681>() ^ var5);
      int var10003 = var17 >> d<"q">((int)Constants.ci<"c",1697>(), (long)Constants.cl<"c",14682>() ^ var5)
         & d<"q">((int)Constants.ci<"c",1698>(), (long)Constants.cl<"c",14683>() ^ var5);
      int var10004 = var17 & d<"q">((int)Constants.ci<"c",1699>(), (long)Constants.cl<"c",14684>() ^ var5);
      Object[] var10007 = new Object[]{null, null, null, null, i<"Â">(this, (long)Constants.cl<"c",14685>(), var5)};
      var10007[3] = var10004;
      var10007[2] = var10003;
      var10007[1] = var21;
      var10007[0] = var7;
      i<"G">(var18, var10007, (long)Constants.cl<"c",14686>(), var5);
      2l var20 = i<"G">(this, new Object[]{var9}, (long)Constants.cl<"c",14687>(), var5);
      var10005 = new Object[]{null, null, i<"Â">(this, (long)Constants.cl<"c",14688>(), var5)};
      var10005[1] = var13;
      var10005[0] = var20;
      i<"G">(this, var10005, (long)Constants.cl<"c",14689>(), var5);
   }

   private void _/* $VF was: 5*/(long var1) {
      var1 = b ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",14690>()) & (long)Constants.cl<"c",14691>();
      long var5 = (var1 ^ (long)Constants.cl<"c",14692>()) & (long)Constants.cl<"c",14693>();
      int var10001 = i<"Â">(i<"Â">(this, (long)Constants.cl<"c",14694>(), var1), (long)Constants.cl<"c",14695>(), var1);
      Object[] var10006 = new Object[]{null, null, null, i<"Â">(i<"Â">(this, (long)Constants.cl<"c",14698>(), var1), (long)Constants.cl<"c",14699>(), var1)};
      var10006[2] = i<"Â">(i<"Â">(this, (long)Constants.cl<"c",14696>(), var1), (long)Constants.cl<"c",14697>(), var1);
      var10006[1] = var3;
      var10006[0] = var10001;
      i<"G">(this, var10006, (long)Constants.cl<"c",14700>(), var1);
      i<"Ç">(this, i<"Â">(i<"Â">(this, (long)Constants.cl<"c",14701>(), var1), (long)Constants.cl<"c",14702>(), var1), (long)Constants.cl<"c",14703>(), var1);
      i<"G">(this, new Object[]{var5}, (long)Constants.cl<"c",14704>(), var1);
   }

   private void _/* $VF was: 4*/(short param1, int param2, short param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: iload 1
      // 001: i2l
      // 002: bipush 48
      // 004: lshl
      // 005: iload 2
      // 006: i2l
      // 007: bipush 32
      // 009: lshl
      // 00a: bipush 16
      // 00c: lushr
      // 00d: lor
      // 00e: iload 3
      // 00f: i2l
      // 010: bipush 48
      // 012: lshl
      // 013: bipush 48
      // 015: lushr
      // 016: lor
      // 017: getstatic dev/krypton/3V.b J
      // 01a: lxor
      // 01b: lstore 4
      // 01d: lload 4
      // 01f: dup2
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14705 ]
      // 023: lxor
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14706 ]
      // 027: land
      // 028: lstore 6
      // 02a: dup2
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14707 ]
      // 02e: lxor
      // 02f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14708 ]
      // 032: land
      // 033: lstore 8
      // 035: pop2
      // 036: invokestatic dev/krypton/1Z.0 ()I
      // 039: istore 10
      // 03b: aload 0
      // 03c: iload 10
      // 03e: ifne 0ee
      // 041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14709 ]
      // 044: lload 4
      // 046: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b: ifnonnull 05a
      // 04e: goto 055
      // 051: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 054: athrow
      // 055: return
      // 056: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 059: athrow
      // 05a: aload 0
      // 05b: aload 0
      // 05c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14710 ]
      // 05f: lload 4
      // 061: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14711 ]
      // 069: lload 4
      // 06b: invokedynamic Â (Ljava/lang/Object;JJ)I bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: aload 0
      // 071: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14712 ]
      // 074: lload 4
      // 076: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14713 ]
      // 07e: lload 4
      // 080: invokedynamic Â (Ljava/lang/Object;JJ)I bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: lload 6
      // 087: dup2_x1
      // 088: pop2
      // 089: aload 0
      // 08a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14714 ]
      // 08d: lload 4
      // 08f: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14715 ]
      // 097: lload 4
      // 099: invokedynamic Â (Ljava/lang/Object;JJ)I bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: bipush 4
      // 09f: anewarray 247
      // 0a2: dup_x1
      // 0a3: swap
      // 0a4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0a7: bipush 3
      // 0a8: swap
      // 0a9: aastore
      // 0aa: dup_x1
      // 0ab: swap
      // 0ac: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0af: bipush 2
      // 0b0: swap
      // 0b1: aastore
      // 0b2: dup_x2
      // 0b3: dup_x2
      // 0b4: pop
      // 0b5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b8: bipush 1
      // 0b9: swap
      // 0ba: aastore
      // 0bb: dup_x1
      // 0bc: swap
      // 0bd: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0c0: bipush 0
      // 0c1: swap
      // 0c2: aastore
      // 0c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14716 ]
      // 0c6: lload 4
      // 0c8: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: aload 0
      // 0ce: aload 0
      // 0cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14717 ]
      // 0d2: lload 4
      // 0d4: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14718 ]
      // 0dc: lload 4
      // 0de: invokedynamic Â (Ljava/lang/Object;JJ)I bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14719 ]
      // 0e6: lload 4
      // 0e8: invokedynamic Ç (Ljava/lang/Object;IJJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: aload 0
      // 0ee: lload 8
      // 0f0: bipush 1
      // 0f1: anewarray 247
      // 0f4: dup_x2
      // 0f5: dup_x2
      // 0f6: pop
      // 0f7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0fa: bipush 0
      // 0fb: swap
      // 0fc: aastore
      // 0fd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14720 ]
      // 100: lload 4
      // 102: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: return
   }

   private void _/* $VF was: 8*/(long param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/3V.b J
      // 03: lload 1
      // 04: lxor
      // 05: lstore 1
      // 06: lload 1
      // 07: dup2
      // 08: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14721 ]
      // 0b: lxor
      // 0c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14722 ]
      // 0f: land
      // 10: lstore 3
      // 11: dup2
      // 12: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14723 ]
      // 15: lxor
      // 16: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14724 ]
      // 19: land
      // 1a: lstore 5
      // 1c: dup2
      // 1d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14725 ]
      // 20: lxor
      // 21: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14726 ]
      // 24: land
      // 25: lstore 7
      // 27: dup2
      // 28: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14727 ]
      // 2b: lxor
      // 2c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14728 ]
      // 2f: land
      // 30: lstore 9
      // 32: pop2
      // 33: invokestatic dev/krypton/1Z.5 ()I
      // 36: istore 11
      // 38: aload 0
      // 39: iload 11
      // 3b: ifeq b0
      // 3e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14729 ]
      // 41: lload 1
      // 42: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1X; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: lload 9
      // 49: bipush 1
      // 4a: anewarray 247
      // 4d: dup_x2
      // 4e: dup_x2
      // 4f: pop
      // 50: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 53: bipush 0
      // 54: swap
      // 55: aastore
      // 56: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14730 ]
      // 59: lload 1
      // 5a: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: ifeq af
      // 62: goto 69
      // 65: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 68: athrow
      // 69: aload 0
      // 6a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14731 ]
      // 6d: lload 1
      // 6e: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1X; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: aload 0
      // 74: lload 3
      // 75: bipush 1
      // 76: anewarray 247
      // 79: dup_x2
      // 7a: dup_x2
      // 7b: pop
      // 7c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7f: bipush 0
      // 80: swap
      // 81: aastore
      // 82: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14732 ]
      // 85: lload 1
      // 86: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: lload 5
      // 8d: bipush 2
      // 8e: anewarray 247
      // 91: dup_x2
      // 92: dup_x2
      // 93: pop
      // 94: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 97: bipush 1
      // 98: swap
      // 99: aastore
      // 9a: dup_x1
      // 9b: swap
      // 9c: bipush 0
      // 9d: swap
      // 9e: aastore
      // 9f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14733 ]
      // a2: lload 1
      // a3: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a8: goto af
      // ab: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // ae: athrow
      // af: aload 0
      // b0: aload 0
      // b1: lload 3
      // b2: bipush 1
      // b3: anewarray 247
      // b6: dup_x2
      // b7: dup_x2
      // b8: pop
      // b9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // bc: bipush 0
      // bd: swap
      // be: aastore
      // bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14734 ]
      // c2: lload 1
      // c3: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c8: aload 0
      // c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14735 ]
      // cc: lload 1
      // cd: invokedynamic Â (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d2: lload 7
      // d4: bipush 3
      // d5: anewarray 247
      // d8: dup_x2
      // d9: dup_x2
      // da: pop
      // db: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // de: bipush 2
      // df: swap
      // e0: aastore
      // e1: dup_x2
      // e2: dup_x2
      // e3: pop
      // e4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // e7: bipush 1
      // e8: swap
      // e9: aastore
      // ea: dup_x1
      // eb: swap
      // ec: bipush 0
      // ed: swap
      // ee: aastore
      // ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14736 ]
      // f2: lload 1
      // f3: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f8: return
   }

   private void _/* $VF was: 5*/(Object[] param1) {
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
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/String
      // 007: astore 8
      // 009: dup
      // 00a: bipush 2
      // 00b: aaload
      // 00c: checkcast java/lang/Double
      // 00f: invokevirtual java/lang/Double.doubleValue ()D
      // 012: dstore 4
      // 014: dup
      // 015: bipush 1
      // 016: aaload
      // 017: checkcast java/lang/Long
      // 01a: invokevirtual java/lang/Long.longValue ()J
      // 01d: lstore 2
      // 01e: dup
      // 01f: bipush 3
      // 020: aaload
      // 021: checkcast java/lang/Double
      // 024: invokevirtual java/lang/Double.doubleValue ()D
      // 027: dstore 6
      // 029: pop
      // 02a: getstatic dev/krypton/3V.b J
      // 02d: lload 2
      // 02e: lxor
      // 02f: lstore 2
      // 030: lload 2
      // 031: dup2
      // 032: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14737 ]
      // 035: lxor
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14738 ]
      // 039: land
      // 03a: lstore 9
      // 03c: dup2
      // 03d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14739 ]
      // 040: lxor
      // 041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14740 ]
      // 044: land
      // 045: lstore 11
      // 047: dup2
      // 048: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14741 ]
      // 04b: lxor
      // 04c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14742 ]
      // 04f: land
      // 050: lstore 13
      // 052: pop2
      // 053: aload 8
      // 055: astore 16
      // 057: invokestatic dev/krypton/1Z.0 ()I
      // 05a: bipush -1
      // 05b: istore 17
      // 05d: istore 15
      // 05f: aload 16
      // 061: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14743 ]
      // 064: lload 2
      // 065: invokedynamic G (Ljava/lang/Object;JJ)I bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: iload 15
      // 06c: ifne 14b
      // 06f: lookupswitch 218 3 3683 37 103672 99 92909918 161
      // 090: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 093: athrow
      // 094: aload 16
      // 096: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1700 ]
      // 099: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14744 ]
      // 09c: lload 2
      // 09d: lxor
      // 09e: invokedynamic z (IJ)Ljava/lang/String; bsm=dev/krypton/3V.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14745 ]
      // 0a6: lload 2
      // 0a7: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: iload 15
      // 0ae: ifne 14b
      // 0b1: goto 0b8
      // 0b4: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b7: athrow
      // 0b8: ifeq 149
      // 0bb: goto 0c2
      // 0be: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c1: athrow
      // 0c2: bipush 0
      // 0c3: istore 17
      // 0c5: lload 2
      // 0c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14746 ]
      // 0c9: lcmp
      // 0ca: ifgt 0d2
      // 0cd: iload 15
      // 0cf: ifeq 149
      // 0d2: aload 16
      // 0d4: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1701 ]
      // 0d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14747 ]
      // 0da: lload 2
      // 0db: lxor
      // 0dc: invokedynamic z (IJ)Ljava/lang/String; bsm=dev/krypton/3V.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14748 ]
      // 0e4: lload 2
      // 0e5: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: iload 15
      // 0ec: ifne 14b
      // 0ef: goto 0f6
      // 0f2: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0f5: athrow
      // 0f6: ifeq 149
      // 0f9: goto 100
      // 0fc: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ff: athrow
      // 100: bipush 1
      // 101: istore 17
      // 103: lload 2
      // 104: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14749 ]
      // 107: lcmp
      // 108: ifge 110
      // 10b: iload 15
      // 10d: ifeq 149
      // 110: aload 16
      // 112: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1702 ]
      // 115: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14750 ]
      // 118: lload 2
      // 119: lxor
      // 11a: invokedynamic z (IJ)Ljava/lang/String; bsm=dev/krypton/3V.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14751 ]
      // 122: lload 2
      // 123: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14752 ]
      // 12b: lload 2
      // 12c: lcmp
      // 12d: iflt 14b
      // 130: iload 15
      // 132: ifne 14b
      // 135: goto 13c
      // 138: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 13b: athrow
      // 13c: ifeq 149
      // 13f: goto 146
      // 142: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 145: athrow
      // 146: bipush 2
      // 147: istore 17
      // 149: iload 17
      // 14b: iload 15
      // 14d: ifne 473
      // 150: tableswitch 752 0 2 32 312 527
      // 16c: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 16f: athrow
      // 170: aload 0
      // 171: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14753 ]
      // 174: lload 2
      // 175: lcmp
      // 176: ifle 20b
      // 179: iload 15
      // 17b: ifne 20b
      // 17e: goto 185
      // 181: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 184: athrow
      // 185: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14754 ]
      // 188: lload 2
      // 189: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e: ifnonnull 19d
      // 191: goto 198
      // 194: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 197: athrow
      // 198: return
      // 199: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 19c: athrow
      // 19d: aload 0
      // 19e: dload 4
      // 1a0: aload 0
      // 1a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14755 ]
      // 1a4: lload 2
      // 1a5: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14756 ]
      // 1ad: lload 2
      // 1ae: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b3: dsub
      // 1b4: aload 0
      // 1b5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14757 ]
      // 1b8: lload 2
      // 1b9: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14758 ]
      // 1c1: lload 2
      // 1c2: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c7: ddiv
      // 1c8: lload 13
      // 1ca: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1529 ]
      // 1cd: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1530 ]
      // 1d0: bipush 4
      // 1d1: anewarray 247
      // 1d4: dup_x2
      // 1d5: dup_x2
      // 1d6: pop
      // 1d7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1da: bipush 3
      // 1db: swap
      // 1dc: aastore
      // 1dd: dup_x2
      // 1de: dup_x2
      // 1df: pop
      // 1e0: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1e3: bipush 2
      // 1e4: swap
      // 1e5: aastore
      // 1e6: dup_x2
      // 1e7: dup_x2
      // 1e8: pop
      // 1e9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1ec: bipush 1
      // 1ed: swap
      // 1ee: aastore
      // 1ef: dup_x2
      // 1f0: dup_x2
      // 1f1: pop
      // 1f2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1f5: bipush 0
      // 1f6: swap
      // 1f7: aastore
      // 1f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14759 ]
      // 1fb: lload 2
      // 1fc: invokedynamic l (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 201: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14760 ]
      // 204: lload 2
      // 205: invokedynamic Ç (Ljava/lang/Object;DJJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20a: aload 0
      // 20b: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1531 ]
      // 20e: dload 6
      // 210: aload 0
      // 211: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14761 ]
      // 214: lload 2
      // 215: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14762 ]
      // 21d: lload 2
      // 21e: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 223: dsub
      // 224: aload 0
      // 225: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14763 ]
      // 228: lload 2
      // 229: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14764 ]
      // 231: lload 2
      // 232: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 237: ddiv
      // 238: dsub
      // 239: lload 13
      // 23b: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1532 ]
      // 23e: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1533 ]
      // 241: bipush 4
      // 242: anewarray 247
      // 245: dup_x2
      // 246: dup_x2
      // 247: pop
      // 248: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 24b: bipush 3
      // 24c: swap
      // 24d: aastore
      // 24e: dup_x2
      // 24f: dup_x2
      // 250: pop
      // 251: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 254: bipush 2
      // 255: swap
      // 256: aastore
      // 257: dup_x2
      // 258: dup_x2
      // 259: pop
      // 25a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 25d: bipush 1
      // 25e: swap
      // 25f: aastore
      // 260: dup_x2
      // 261: dup_x2
      // 262: pop
      // 263: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 266: bipush 0
      // 267: swap
      // 268: aastore
      // 269: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14765 ]
      // 26c: lload 2
      // 26d: lcmp
      // 26e: ifle 615
      // 271: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14766 ]
      // 274: lload 2
      // 275: invokedynamic l (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14767 ]
      // 27d: lload 2
      // 27e: invokedynamic Ç (Ljava/lang/Object;DJJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 283: iload 15
      // 285: ifeq 605
      // 288: aload 0
      // 289: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14768 ]
      // 28c: lload 2
      // 28d: lcmp
      // 28e: ifle 2b6
      // 291: iload 15
      // 293: ifne 2b6
      // 296: goto 29d
      // 299: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 29c: athrow
      // 29d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14769 ]
      // 2a0: lload 2
      // 2a1: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a6: ifnonnull 2b5
      // 2a9: goto 2b0
      // 2ac: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2af: athrow
      // 2b0: return
      // 2b1: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2b4: athrow
      // 2b5: aload 0
      // 2b6: dload 4
      // 2b8: aload 0
      // 2b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14770 ]
      // 2bc: lload 2
      // 2bd: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14771 ]
      // 2c5: lload 2
      // 2c6: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cb: dsub
      // 2cc: aload 0
      // 2cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14772 ]
      // 2d0: lload 2
      // 2d1: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14773 ]
      // 2d9: lload 2
      // 2da: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2df: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1534 ]
      // 2e2: ddiv
      // 2e3: dsub
      // 2e4: aload 0
      // 2e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14774 ]
      // 2e8: lload 2
      // 2e9: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14775 ]
      // 2f1: lload 2
      // 2f2: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f7: aload 0
      // 2f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14776 ]
      // 2fb: lload 2
      // 2fc: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 301: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14777 ]
      // 304: lload 2
      // 305: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30a: dsub
      // 30b: ddiv
      // 30c: lload 13
      // 30e: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1535 ]
      // 311: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1536 ]
      // 314: bipush 4
      // 315: anewarray 247
      // 318: dup_x2
      // 319: dup_x2
      // 31a: pop
      // 31b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 31e: bipush 3
      // 31f: swap
      // 320: aastore
      // 321: dup_x2
      // 322: dup_x2
      // 323: pop
      // 324: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 327: bipush 2
      // 328: swap
      // 329: aastore
      // 32a: dup_x2
      // 32b: dup_x2
      // 32c: pop
      // 32d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 330: bipush 1
      // 331: swap
      // 332: aastore
      // 333: dup_x2
      // 334: dup_x2
      // 335: pop
      // 336: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 339: bipush 0
      // 33a: swap
      // 33b: aastore
      // 33c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14778 ]
      // 33f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14779 ]
      // 342: lload 2
      // 343: lcmp
      // 344: ifle 618
      // 347: lload 2
      // 348: invokedynamic l (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34d: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1537 ]
      // 350: dmul
      // 351: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14780 ]
      // 354: lload 2
      // 355: invokedynamic Ç (Ljava/lang/Object;DJJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35a: iload 15
      // 35c: ifeq 605
      // 35f: aload 0
      // 360: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14781 ]
      // 363: lload 2
      // 364: lcmp
      // 365: ifle 38d
      // 368: iload 15
      // 36a: ifne 38d
      // 36d: goto 374
      // 370: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 373: athrow
      // 374: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14782 ]
      // 377: lload 2
      // 378: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37d: ifnonnull 38c
      // 380: goto 387
      // 383: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 386: athrow
      // 387: return
      // 388: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 38b: athrow
      // 38c: aload 0
      // 38d: dload 4
      // 38f: aload 0
      // 390: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14783 ]
      // 393: lload 2
      // 394: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 399: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14784 ]
      // 39c: lload 2
      // 39d: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a2: dsub
      // 3a3: aload 0
      // 3a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14785 ]
      // 3a7: lload 2
      // 3a8: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14786 ]
      // 3b0: lload 2
      // 3b1: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b6: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1538 ]
      // 3b9: ddiv
      // 3ba: dsub
      // 3bb: aload 0
      // 3bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14787 ]
      // 3bf: lload 2
      // 3c0: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14788 ]
      // 3c8: lload 2
      // 3c9: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ce: aload 0
      // 3cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14789 ]
      // 3d2: lload 2
      // 3d3: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14790 ]
      // 3db: lload 2
      // 3dc: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e1: dsub
      // 3e2: ddiv
      // 3e3: lload 13
      // 3e5: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1539 ]
      // 3e8: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1540 ]
      // 3eb: bipush 4
      // 3ec: anewarray 247
      // 3ef: dup_x2
      // 3f0: dup_x2
      // 3f1: pop
      // 3f2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3f5: bipush 3
      // 3f6: swap
      // 3f7: aastore
      // 3f8: dup_x2
      // 3f9: dup_x2
      // 3fa: pop
      // 3fb: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3fe: bipush 2
      // 3ff: swap
      // 400: aastore
      // 401: dup_x2
      // 402: dup_x2
      // 403: pop
      // 404: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 407: bipush 1
      // 408: swap
      // 409: aastore
      // 40a: dup_x2
      // 40b: dup_x2
      // 40c: pop
      // 40d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 410: bipush 0
      // 411: swap
      // 412: aastore
      // 413: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14791 ]
      // 416: lload 2
      // 417: invokedynamic l (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41c: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1541 ]
      // 41f: dmul
      // 420: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14792 ]
      // 423: lload 2
      // 424: invokedynamic l (DJJ)J bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 429: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14793 ]
      // 42c: lload 2
      // 42d: lcmp
      // 42e: ifle 608
      // 431: l2i
      // 432: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14794 ]
      // 435: lload 2
      // 436: invokedynamic Ç (Ljava/lang/Object;IJJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43b: iload 15
      // 43d: ifeq 605
      // 440: aload 8
      // 442: iload 15
      // 444: lload 2
      // 445: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14795 ]
      // 448: lcmp
      // 449: ifge 486
      // 44c: ifne 479
      // 44f: goto 456
      // 452: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 455: athrow
      // 456: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1703 ]
      // 459: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14796 ]
      // 45c: lload 2
      // 45d: lxor
      // 45e: invokedynamic z (IJ)Ljava/lang/String; bsm=dev/krypton/3V.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 463: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14797 ]
      // 466: lload 2
      // 467: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46c: goto 473
      // 46f: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 472: athrow
      // 473: ifne 477
      // 476: return
      // 477: aload 8
      // 479: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1704 ]
      // 47c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14798 ]
      // 47f: lload 2
      // 480: lxor
      // 481: invokedynamic q (IJ)I bsm=dev/krypton/3V.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 486: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14799 ]
      // 489: lload 2
      // 48a: invokedynamic G (Ljava/lang/Object;IJJ)C bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1705 ]
      // 492: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14800 ]
      // 495: lload 2
      // 496: lxor
      // 497: invokedynamic q (IJ)I bsm=dev/krypton/3V.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49c: isub
      // 49d: istore 18
      // 49f: aload 0
      // 4a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14801 ]
      // 4a3: lload 2
      // 4a4: invokedynamic Â (Ljava/lang/Object;JJ)[Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a9: iload 18
      // 4ab: aaload
      // 4ac: astore 19
      // 4ae: aload 19
      // 4b0: ifnonnull 4b8
      // 4b3: return
      // 4b4: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4b7: athrow
      // 4b8: dload 4
      // 4ba: aload 19
      // 4bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14802 ]
      // 4bf: lload 2
      // 4c0: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c5: dsub
      // 4c6: aload 19
      // 4c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14803 ]
      // 4cb: lload 2
      // 4cc: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d1: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1542 ]
      // 4d4: ddiv
      // 4d5: dsub
      // 4d6: aload 19
      // 4d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14804 ]
      // 4db: lload 2
      // 4dc: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e1: aload 19
      // 4e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14805 ]
      // 4e6: lload 2
      // 4e7: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ec: dsub
      // 4ed: ddiv
      // 4ee: lload 13
      // 4f0: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1543 ]
      // 4f3: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1544 ]
      // 4f6: bipush 4
      // 4f7: anewarray 247
      // 4fa: dup_x2
      // 4fb: dup_x2
      // 4fc: pop
      // 4fd: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 500: bipush 3
      // 501: swap
      // 502: aastore
      // 503: dup_x2
      // 504: dup_x2
      // 505: pop
      // 506: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 509: bipush 2
      // 50a: swap
      // 50b: aastore
      // 50c: dup_x2
      // 50d: dup_x2
      // 50e: pop
      // 50f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 512: bipush 1
      // 513: swap
      // 514: aastore
      // 515: dup_x2
      // 516: dup_x2
      // 517: pop
      // 518: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 51b: bipush 0
      // 51c: swap
      // 51d: aastore
      // 51e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14806 ]
      // 521: lload 2
      // 522: invokedynamic l (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 527: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1545 ]
      // 52a: dmul
      // 52b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14807 ]
      // 52e: lload 2
      // 52f: invokedynamic l (DJJ)J bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 534: l2i
      // 535: istore 20
      // 537: aload 0
      // 538: iload 18
      // 53a: iload 15
      // 53c: ifne 54b
      // 53f: ifne 54e
      // 542: goto 549
      // 545: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 548: athrow
      // 549: iload 20
      // 54b: goto 561
      // 54e: aload 0
      // 54f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14808 ]
      // 552: lload 2
      // 553: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 558: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14809 ]
      // 55b: lload 2
      // 55c: invokedynamic Â (Ljava/lang/Object;JJ)I bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 561: iload 18
      // 563: iload 15
      // 565: lload 2
      // 566: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14810 ]
      // 569: lcmp
      // 56a: ifge 571
      // 56d: ifne 584
      // 570: bipush 1
      // 571: if_icmpne 587
      // 574: goto 57b
      // 577: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 57a: athrow
      // 57b: iload 20
      // 57d: goto 584
      // 580: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 583: athrow
      // 584: goto 59a
      // 587: aload 0
      // 588: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14811 ]
      // 58b: lload 2
      // 58c: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 591: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14812 ]
      // 594: lload 2
      // 595: invokedynamic Â (Ljava/lang/Object;JJ)I bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59a: iload 18
      // 59c: iload 15
      // 59e: lload 2
      // 59f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14813 ]
      // 5a2: lcmp
      // 5a3: ifgt 5aa
      // 5a6: ifne 5bd
      // 5a9: bipush 2
      // 5aa: if_icmpne 5c0
      // 5ad: goto 5b4
      // 5b0: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5b3: athrow
      // 5b4: iload 20
      // 5b6: goto 5bd
      // 5b9: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5bc: athrow
      // 5bd: goto 5d3
      // 5c0: aload 0
      // 5c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14814 ]
      // 5c4: lload 2
      // 5c5: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14815 ]
      // 5cd: lload 2
      // 5ce: invokedynamic Â (Ljava/lang/Object;JJ)I bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d3: lload 9
      // 5d5: dup2_x2
      // 5d6: pop2
      // 5d7: bipush 4
      // 5d8: anewarray 247
      // 5db: dup_x1
      // 5dc: swap
      // 5dd: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 5e0: bipush 3
      // 5e1: swap
      // 5e2: aastore
      // 5e3: dup_x1
      // 5e4: swap
      // 5e5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 5e8: bipush 2
      // 5e9: swap
      // 5ea: aastore
      // 5eb: dup_x2
      // 5ec: dup_x2
      // 5ed: pop
      // 5ee: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5f1: bipush 1
      // 5f2: swap
      // 5f3: aastore
      // 5f4: dup_x1
      // 5f5: swap
      // 5f6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 5f9: bipush 0
      // 5fa: swap
      // 5fb: aastore
      // 5fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14816 ]
      // 5ff: lload 2
      // 600: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 605: aload 0
      // 606: lload 11
      // 608: bipush 1
      // 609: anewarray 247
      // 60c: dup_x2
      // 60d: dup_x2
      // 60e: pop
      // 60f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 612: bipush 0
      // 613: swap
      // 614: aastore
      // 615: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14817 ]
      // 618: lload 2
      // 619: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61e: return
   }

   private void _/* $VF was: 3*/(Object[] var1) {
      double var7 = (Double)var1[3];
      long var5 = (Long)var1[2];
      1C var2 = (1C)var1[0];
      double var3 = (Double)var1[1];
      var5 = b ^ var5;
      long var9 = (var5 ^ (long)Constants.cl<"c",14818>()) & (long)Constants.cl<"c",14819>();
      long var11 = (var5 ^ (long)Constants.cl<"c",14820>()) & (long)Constants.cl<"c",14821>();
      int var13 = (int)i<"l">(
         (double)Constants.cd<"c",1546>(),
         i<"l">(
            (double)Constants.cd<"c",1547>(),
            (var3 - i<"G">(var2, (long)Constants.cl<"c",14822>(), var5))
               / (i<"G">(var2, (long)Constants.cl<"c",14823>(), var5) / (double)Constants.cd<"c",1548>()),
            (long)Constants.cl<"c",14824>(),
            var5
         ),
         (long)Constants.cl<"c",14825>(),
         var5
      );
      int var14 = (int)i<"l">(
         (double)Constants.cd<"c",1549>(),
         i<"l">(
            (double)Constants.cd<"c",1550>(),
            (var7 - i<"G">(var2, (long)Constants.cl<"c",14826>(), var5))
               / (i<"G">(var2, (long)Constants.cl<"c",14827>(), var5) / (double)Constants.cd<"c",1551>()),
            (long)Constants.cl<"c",14828>(),
            var5
         ),
         (long)Constants.cl<"c",14829>(),
         var5
      );
      int var15 = i<"Â">(this, (long)Constants.cl<"c",14830>(), var5)[var14 * d<"q">((int)Constants.ci<"c",1706>(), (long)Constants.cl<"c",14831>() ^ var5)
         + var13];
      int var10001 = var15 >> d<"q">((int)Constants.ci<"c",1707>(), (long)Constants.cl<"c",14832>() ^ var5)
         & d<"q">((int)Constants.ci<"c",1708>(), (long)Constants.cl<"c",14833>() ^ var5);
      int var10003 = var15 >> d<"q">((int)Constants.ci<"c",1709>(), (long)Constants.cl<"c",14834>() ^ var5)
         & d<"q">((int)Constants.ci<"c",1710>(), (long)Constants.cl<"c",14835>() ^ var5);
      Object[] var10006 = new Object[]{null, null, null, var15 & d<"q">((int)Constants.ci<"c",1711>(), (long)Constants.cl<"c",14836>() ^ var5)};
      var10006[2] = var10003;
      var10006[1] = var9;
      var10006[0] = var10001;
      i<"G">(this, var10006, (long)Constants.cl<"c",14837>(), var5);
      i<"G">(this, new Object[]{var11}, (long)Constants.cl<"c",14838>(), var5);
   }

   @Override
   protected boolean _/* $VF was: 7*/(Object[] param1) {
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
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast dev/krypton/0w
      // 011: astore 8
      // 013: dup
      // 014: bipush 4
      // 015: aaload
      // 016: checkcast java/lang/Double
      // 019: invokevirtual java/lang/Double.doubleValue ()D
      // 01c: dstore 4
      // 01e: dup
      // 01f: bipush 5
      // 020: aaload
      // 021: checkcast java/lang/Double
      // 024: invokevirtual java/lang/Double.doubleValue ()D
      // 027: dstore 6
      // 029: dup
      // 02a: bipush 1
      // 02b: aaload
      // 02c: checkcast java/lang/Integer
      // 02f: invokevirtual java/lang/Integer.intValue ()I
      // 032: istore 9
      // 034: pop
      // 035: lload 2
      // 036: dup2
      // 037: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14839 ]
      // 03a: lxor
      // 03b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14840 ]
      // 03e: land
      // 03f: dup2
      // 040: bipush 48
      // 042: lushr
      // 043: l2i
      // 044: istore 10
      // 046: dup2
      // 047: bipush 16
      // 049: lshl
      // 04a: bipush 32
      // 04c: lushr
      // 04d: l2i
      // 04e: istore 11
      // 050: dup2
      // 051: bipush 48
      // 053: lshl
      // 054: bipush 48
      // 056: lushr
      // 057: l2i
      // 058: istore 12
      // 05a: pop2
      // 05b: dup2
      // 05c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14841 ]
      // 05f: lxor
      // 060: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14842 ]
      // 063: land
      // 064: lstore 13
      // 066: dup2
      // 067: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14843 ]
      // 06a: lxor
      // 06b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14844 ]
      // 06e: land
      // 06f: lstore 15
      // 071: dup2
      // 072: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14845 ]
      // 075: lxor
      // 076: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14846 ]
      // 079: land
      // 07a: lstore 17
      // 07c: dup2
      // 07d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14847 ]
      // 080: lxor
      // 081: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14848 ]
      // 084: land
      // 085: lstore 19
      // 087: dup2
      // 088: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14849 ]
      // 08b: lxor
      // 08c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14850 ]
      // 08f: land
      // 090: lstore 21
      // 092: pop2
      // 093: invokestatic dev/krypton/1Z.0 ()I
      // 096: istore 23
      // 098: iload 9
      // 09a: ifeq 0b3
      // 09d: aload 8
      // 09f: ifnull 0b1
      // 0a2: goto 0a9
      // 0a5: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a8: athrow
      // 0a9: bipush 1
      // 0aa: goto 0b2
      // 0ad: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b0: athrow
      // 0b1: bipush 0
      // 0b2: ireturn
      // 0b3: aload 8
      // 0b5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14851 ]
      // 0b8: lload 2
      // 0b9: lcmp
      // 0ba: iflt 0ce
      // 0bd: iload 23
      // 0bf: ifne 0ce
      // 0c2: ifnull 100
      // 0c5: goto 0cc
      // 0c8: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0cb: athrow
      // 0cc: aload 8
      // 0ce: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14852 ]
      // 0d1: lload 2
      // 0d2: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1712 ]
      // 0da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14853 ]
      // 0dd: lload 2
      // 0de: lxor
      // 0df: invokedynamic z (IJ)Ljava/lang/String; bsm=dev/krypton/3V.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14854 ]
      // 0e7: lload 2
      // 0e8: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: iload 23
      // 0ef: ifne 0fd
      // 0f2: ifeq 100
      // 0f5: goto 0fc
      // 0f8: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0fb: athrow
      // 0fc: bipush 1
      // 0fd: goto 101
      // 100: bipush 0
      // 101: istore 24
      // 103: aload 0
      // 104: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14855 ]
      // 107: lload 2
      // 108: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1X; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: lload 21
      // 10f: bipush 1
      // 110: anewarray 247
      // 113: dup_x2
      // 114: dup_x2
      // 115: pop
      // 116: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 119: bipush 0
      // 11a: swap
      // 11b: aastore
      // 11c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14856 ]
      // 11f: lload 2
      // 120: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: lload 2
      // 126: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14857 ]
      // 129: lcmp
      // 12a: ifge 13e
      // 12d: iload 23
      // 12f: ifne 13e
      // 132: ifeq 188
      // 135: goto 13c
      // 138: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 13b: athrow
      // 13c: iload 24
      // 13e: ifne 188
      // 141: aload 0
      // 142: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14858 ]
      // 145: lload 2
      // 146: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1X; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: aload 0
      // 14c: lload 13
      // 14e: bipush 1
      // 14f: anewarray 247
      // 152: dup_x2
      // 153: dup_x2
      // 154: pop
      // 155: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 158: bipush 0
      // 159: swap
      // 15a: aastore
      // 15b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14859 ]
      // 15e: lload 2
      // 15f: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: lload 17
      // 166: bipush 2
      // 167: anewarray 247
      // 16a: dup_x2
      // 16b: dup_x2
      // 16c: pop
      // 16d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 170: bipush 1
      // 171: swap
      // 172: aastore
      // 173: dup_x1
      // 174: swap
      // 175: bipush 0
      // 176: swap
      // 177: aastore
      // 178: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14860 ]
      // 17b: lload 2
      // 17c: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: goto 188
      // 184: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 187: athrow
      // 188: aload 8
      // 18a: iload 23
      // 18c: ifne 1a1
      // 18f: ifnonnull 19f
      // 192: goto 199
      // 195: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 198: athrow
      // 199: bipush 0
      // 19a: ireturn
      // 19b: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 19e: athrow
      // 19f: aload 8
      // 1a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14861 ]
      // 1a4: lload 2
      // 1a5: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aa: astore 25
      // 1ac: iload 24
      // 1ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14862 ]
      // 1b1: lload 2
      // 1b2: lcmp
      // 1b3: ifle 22e
      // 1b6: iload 23
      // 1b8: ifne 22e
      // 1bb: ifeq 202
      // 1be: goto 1c5
      // 1c1: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1c4: athrow
      // 1c5: aload 0
      // 1c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14863 ]
      // 1c9: lload 2
      // 1ca: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1X; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cf: iload 10
      // 1d1: i2s
      // 1d2: iload 11
      // 1d4: iload 12
      // 1d6: i2c
      // 1d7: bipush 3
      // 1d8: anewarray 247
      // 1db: dup_x1
      // 1dc: swap
      // 1dd: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1e0: bipush 2
      // 1e1: swap
      // 1e2: aastore
      // 1e3: dup_x1
      // 1e4: swap
      // 1e5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1e8: bipush 1
      // 1e9: swap
      // 1ea: aastore
      // 1eb: dup_x1
      // 1ec: swap
      // 1ed: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1f0: bipush 0
      // 1f1: swap
      // 1f2: aastore
      // 1f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14864 ]
      // 1f6: lload 2
      // 1f7: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fc: bipush 1
      // 1fd: ireturn
      // 1fe: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 201: athrow
      // 202: aload 25
      // 204: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14865 ]
      // 207: lload 2
      // 208: lcmp
      // 209: iflt 278
      // 20c: iload 23
      // 20e: ifne 278
      // 211: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1713 ]
      // 214: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14866 ]
      // 217: lload 2
      // 218: lxor
      // 219: invokedynamic z (IJ)Ljava/lang/String; bsm=dev/krypton/3V.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14867 ]
      // 221: lload 2
      // 222: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 227: goto 22e
      // 22a: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 22d: athrow
      // 22e: ifeq 276
      // 231: aload 0
      // 232: aload 8
      // 234: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14868 ]
      // 237: lload 2
      // 238: invokedynamic G (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23d: dload 4
      // 23f: lload 19
      // 241: dload 6
      // 243: bipush 4
      // 244: anewarray 247
      // 247: dup_x2
      // 248: dup_x2
      // 249: pop
      // 24a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 24d: bipush 3
      // 24e: swap
      // 24f: aastore
      // 250: dup_x2
      // 251: dup_x2
      // 252: pop
      // 253: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 256: bipush 2
      // 257: swap
      // 258: aastore
      // 259: dup_x2
      // 25a: dup_x2
      // 25b: pop
      // 25c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 25f: bipush 1
      // 260: swap
      // 261: aastore
      // 262: dup_x1
      // 263: swap
      // 264: bipush 0
      // 265: swap
      // 266: aastore
      // 267: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14869 ]
      // 26a: lload 2
      // 26b: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 270: bipush 1
      // 271: ireturn
      // 272: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 275: athrow
      // 276: aload 25
      // 278: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1714 ]
      // 27b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14870 ]
      // 27e: lload 2
      // 27f: lxor
      // 280: invokedynamic z (IJ)Ljava/lang/String; bsm=dev/krypton/3V.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 285: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14871 ]
      // 288: lload 2
      // 289: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28e: iload 23
      // 290: ifne 371
      // 293: ifne 327
      // 296: goto 29d
      // 299: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 29c: athrow
      // 29d: aload 25
      // 29f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1715 ]
      // 2a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14872 ]
      // 2a5: lload 2
      // 2a6: lxor
      // 2a7: invokedynamic z (IJ)Ljava/lang/String; bsm=dev/krypton/3V.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14873 ]
      // 2af: lload 2
      // 2b0: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b5: iload 23
      // 2b7: ifne 371
      // 2ba: goto 2c1
      // 2bd: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2c0: athrow
      // 2c1: ifne 327
      // 2c4: goto 2cb
      // 2c7: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2ca: athrow
      // 2cb: aload 25
      // 2cd: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1716 ]
      // 2d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14874 ]
      // 2d3: lload 2
      // 2d4: lxor
      // 2d5: invokedynamic z (IJ)Ljava/lang/String; bsm=dev/krypton/3V.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14875 ]
      // 2dd: lload 2
      // 2de: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e3: iload 23
      // 2e5: ifne 371
      // 2e8: goto 2ef
      // 2eb: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2ee: athrow
      // 2ef: ifne 327
      // 2f2: goto 2f9
      // 2f5: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2f8: athrow
      // 2f9: aload 25
      // 2fb: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1717 ]
      // 2fe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14876 ]
      // 301: lload 2
      // 302: lxor
      // 303: invokedynamic z (IJ)Ljava/lang/String; bsm=dev/krypton/3V.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 308: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14877 ]
      // 30b: lload 2
      // 30c: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 311: iload 23
      // 313: ifne 373
      // 316: goto 31d
      // 319: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 31c: athrow
      // 31d: ifeq 372
      // 320: goto 327
      // 323: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 326: athrow
      // 327: aload 0
      // 328: aload 25
      // 32a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14878 ]
      // 32d: lload 2
      // 32e: invokedynamic Ç (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 333: aload 0
      // 334: aload 25
      // 336: lload 15
      // 338: dload 4
      // 33a: dload 6
      // 33c: bipush 4
      // 33d: anewarray 247
      // 340: dup_x2
      // 341: dup_x2
      // 342: pop
      // 343: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 346: bipush 3
      // 347: swap
      // 348: aastore
      // 349: dup_x2
      // 34a: dup_x2
      // 34b: pop
      // 34c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 34f: bipush 2
      // 350: swap
      // 351: aastore
      // 352: dup_x2
      // 353: dup_x2
      // 354: pop
      // 355: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 358: bipush 1
      // 359: swap
      // 35a: aastore
      // 35b: dup_x1
      // 35c: swap
      // 35d: bipush 0
      // 35e: swap
      // 35f: aastore
      // 360: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14879 ]
      // 363: lload 2
      // 364: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 369: bipush 1
      // 36a: goto 371
      // 36d: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 370: athrow
      // 371: ireturn
      // 372: bipush 0
      // 373: ireturn
   }

   public boolean method_25403(class_11909 param1, double param2, double param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/3V.b J
      // 03: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14880 ]
      // 06: lxor
      // 07: lstore 6
      // 09: lload 6
      // 0b: dup2
      // 0c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14881 ]
      // 0f: lxor
      // 10: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14882 ]
      // 13: land
      // 14: lstore 8
      // 16: pop2
      // 17: invokestatic dev/krypton/1Z.0 ()I
      // 1a: istore 10
      // 1c: aload 0
      // 1d: iload 10
      // 1f: ifne 3e
      // 22: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14883 ]
      // 25: lload 6
      // 27: invokedynamic Â (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: ifnonnull 46
      // 2f: goto 36
      // 32: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 35: athrow
      // 36: aload 0
      // 37: goto 3e
      // 3a: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3d: athrow
      // 3e: aload 1
      // 3f: dload 2
      // 40: dload 4
      // 42: invokespecial dev/krypton/3M.method_25403 (Lnet/minecraft/class_11909;DD)Z
      // 45: ireturn
      // 46: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14884 ]
      // 49: lload 6
      // 4b: invokedynamic H (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14885 ]
      // 53: lload 6
      // 55: invokedynamic G (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14886 ]
      // 5d: lload 6
      // 5f: invokedynamic G (Ljava/lang/Object;JJ)I bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: i2d
      // 65: aload 0
      // 66: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14887 ]
      // 69: lload 6
      // 6b: invokedynamic Â (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: ddiv
      // 71: dstore 11
      // 73: aload 0
      // 74: aload 0
      // 75: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14888 ]
      // 78: lload 6
      // 7a: invokedynamic Â (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: aload 1
      // 80: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14889 ]
      // 83: lload 6
      // 85: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: dload 11
      // 8c: dmul
      // 8d: lload 8
      // 8f: dup2_x2
      // 90: pop2
      // 91: aload 1
      // 92: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14890 ]
      // 95: lload 6
      // 97: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c: dload 11
      // 9e: dmul
      // 9f: bipush 4
      // a0: anewarray 247
      // a3: dup_x2
      // a4: dup_x2
      // a5: pop
      // a6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // a9: bipush 3
      // aa: swap
      // ab: aastore
      // ac: dup_x2
      // ad: dup_x2
      // ae: pop
      // af: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // b2: bipush 2
      // b3: swap
      // b4: aastore
      // b5: dup_x2
      // b6: dup_x2
      // b7: pop
      // b8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // bb: bipush 1
      // bc: swap
      // bd: aastore
      // be: dup_x1
      // bf: swap
      // c0: bipush 0
      // c1: swap
      // c2: aastore
      // c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14891 ]
      // c6: lload 6
      // c8: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cd: bipush 1
      // ce: ireturn
   }

   public boolean method_25406(class_11909 var1) {
      long var2 = b ^ (long)Constants.cl<"c",14892>();
      i<"Ç">(this, null, (long)Constants.cl<"c",14893>(), var2);
      return super.method_25406(var1);
   }

   @Override
   protected boolean _/* $VF was: 5*/(Object[] param1) {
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
      // 0c: lload 2
      // 0d: dup2
      // 0e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14894 ]
      // 11: lxor
      // 12: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14895 ]
      // 15: land
      // 16: lstore 4
      // 18: dup2
      // 19: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14896 ]
      // 1c: lxor
      // 1d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14897 ]
      // 20: land
      // 21: lstore 6
      // 23: dup2
      // 24: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14898 ]
      // 27: lxor
      // 28: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14899 ]
      // 2b: land
      // 2c: lstore 8
      // 2e: pop2
      // 2f: invokestatic dev/krypton/1Z.5 ()I
      // 32: istore 10
      // 34: aload 0
      // 35: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14900 ]
      // 38: lload 2
      // 39: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1X; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: lload 8
      // 40: bipush 1
      // 41: anewarray 247
      // 44: dup_x2
      // 45: dup_x2
      // 46: pop
      // 47: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4a: bipush 0
      // 4b: swap
      // 4c: aastore
      // 4d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14901 ]
      // 50: lload 2
      // 51: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: iload 10
      // 58: ifeq ac
      // 5b: ifeq ab
      // 5e: goto 65
      // 61: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 64: athrow
      // 65: aload 0
      // 66: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14902 ]
      // 69: lload 2
      // 6a: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1X; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: aload 0
      // 70: lload 4
      // 72: bipush 1
      // 73: anewarray 247
      // 76: dup_x2
      // 77: dup_x2
      // 78: pop
      // 79: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7c: bipush 0
      // 7d: swap
      // 7e: aastore
      // 7f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14903 ]
      // 82: lload 2
      // 83: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: lload 6
      // 8a: bipush 2
      // 8b: anewarray 247
      // 8e: dup_x2
      // 8f: dup_x2
      // 90: pop
      // 91: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 94: bipush 1
      // 95: swap
      // 96: aastore
      // 97: dup_x1
      // 98: swap
      // 99: bipush 0
      // 9a: swap
      // 9b: aastore
      // 9c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14904 ]
      // 9f: lload 2
      // a0: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a5: bipush 1
      // a6: ireturn
      // a7: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // aa: athrow
      // ab: bipush 0
      // ac: ireturn
   }

   @Override
   protected boolean _/* $VF was: 0*/(Object[] param1) {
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
      // 00a: istore 5
      // 00c: dup
      // 00d: bipush 2
      // 00e: aaload
      // 00f: checkcast java/lang/Long
      // 012: invokevirtual java/lang/Long.longValue ()J
      // 015: lstore 2
      // 016: dup
      // 017: bipush 0
      // 018: aaload
      // 019: checkcast net/minecraft/class_11908
      // 01c: astore 4
      // 01e: pop
      // 01f: lload 2
      // 020: dup2
      // 021: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14905 ]
      // 024: lxor
      // 025: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14906 ]
      // 028: land
      // 029: lstore 6
      // 02b: dup2
      // 02c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14907 ]
      // 02f: lxor
      // 030: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14908 ]
      // 033: land
      // 034: lstore 8
      // 036: dup2
      // 037: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14909 ]
      // 03a: lxor
      // 03b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14910 ]
      // 03e: land
      // 03f: lstore 10
      // 041: dup2
      // 042: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14911 ]
      // 045: lxor
      // 046: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14912 ]
      // 049: land
      // 04a: lstore 12
      // 04c: dup2
      // 04d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14913 ]
      // 050: lxor
      // 051: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14914 ]
      // 054: land
      // 055: lstore 14
      // 057: pop2
      // 058: invokestatic dev/krypton/1Z.0 ()I
      // 05b: istore 16
      // 05d: iload 5
      // 05f: iload 16
      // 061: ifne 0a8
      // 064: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1718 ]
      // 067: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14915 ]
      // 06a: lload 2
      // 06b: lxor
      // 06c: invokedynamic q (IJ)I bsm=dev/krypton/3V.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: if_icmpeq 0a0
      // 074: goto 07b
      // 077: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 07a: athrow
      // 07b: iload 5
      // 07d: iload 16
      // 07f: ifne 0a8
      // 082: goto 089
      // 085: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 088: athrow
      // 089: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1719 ]
      // 08c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14916 ]
      // 08f: lload 2
      // 090: lxor
      // 091: invokedynamic q (IJ)I bsm=dev/krypton/3V.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: if_icmpne 0ab
      // 099: goto 0a0
      // 09c: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 09f: athrow
      // 0a0: bipush 1
      // 0a1: goto 0a8
      // 0a4: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a7: athrow
      // 0a8: goto 0ac
      // 0ab: bipush 0
      // 0ac: istore 17
      // 0ae: aload 0
      // 0af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14917 ]
      // 0b2: lload 2
      // 0b3: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1X; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: lload 14
      // 0ba: bipush 1
      // 0bb: anewarray 247
      // 0be: dup_x2
      // 0bf: dup_x2
      // 0c0: pop
      // 0c1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c4: bipush 0
      // 0c5: swap
      // 0c6: aastore
      // 0c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14918 ]
      // 0ca: lload 2
      // 0cb: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: lload 2
      // 0d1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14919 ]
      // 0d4: lcmp
      // 0d5: ifgt 188
      // 0d8: iload 16
      // 0da: ifne 188
      // 0dd: ifeq 186
      // 0e0: goto 0e7
      // 0e3: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0e6: athrow
      // 0e7: iload 17
      // 0e9: iload 16
      // 0eb: ifne 183
      // 0ee: goto 0f5
      // 0f1: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0f4: athrow
      // 0f5: ifeq 153
      // 0f8: goto 0ff
      // 0fb: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0fe: athrow
      // 0ff: aload 0
      // 100: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14920 ]
      // 103: lload 2
      // 104: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1X; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: aload 0
      // 10a: lload 6
      // 10c: bipush 1
      // 10d: anewarray 247
      // 110: dup_x2
      // 111: dup_x2
      // 112: pop
      // 113: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 116: bipush 0
      // 117: swap
      // 118: aastore
      // 119: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14921 ]
      // 11c: lload 2
      // 11d: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: lload 8
      // 124: bipush 2
      // 125: anewarray 247
      // 128: dup_x2
      // 129: dup_x2
      // 12a: pop
      // 12b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 12e: bipush 1
      // 12f: swap
      // 130: aastore
      // 131: dup_x1
      // 132: swap
      // 133: bipush 0
      // 134: swap
      // 135: aastore
      // 136: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14922 ]
      // 139: lload 2
      // 13a: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: iload 16
      // 141: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14923 ]
      // 144: lload 2
      // 145: lcmp
      // 146: ifle 185
      // 149: ifeq 184
      // 14c: goto 153
      // 14f: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 152: athrow
      // 153: aload 0
      // 154: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14924 ]
      // 157: lload 2
      // 158: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/1X; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: aload 4
      // 15f: lload 10
      // 161: bipush 2
      // 162: anewarray 247
      // 165: dup_x2
      // 166: dup_x2
      // 167: pop
      // 168: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 16b: bipush 1
      // 16c: swap
      // 16d: aastore
      // 16e: dup_x1
      // 16f: swap
      // 170: bipush 0
      // 171: swap
      // 172: aastore
      // 173: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14925 ]
      // 176: lload 2
      // 177: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: goto 183
      // 17f: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 182: athrow
      // 183: pop
      // 184: bipush 1
      // 185: ireturn
      // 186: iload 17
      // 188: iload 16
      // 18a: ifne 1ed
      // 18d: ifeq 1ec
      // 190: goto 197
      // 193: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 196: athrow
      // 197: aload 0
      // 198: iload 16
      // 19a: ifne 1df
      // 19d: goto 1a4
      // 1a0: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1a3: athrow
      // 1a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14926 ]
      // 1a7: lload 2
      // 1a8: invokedynamic Â (Ljava/lang/Object;JJ)Z bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ad: ifeq 1d7
      // 1b0: goto 1b7
      // 1b3: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1b6: athrow
      // 1b7: aload 0
      // 1b8: iload 16
      // 1ba: ifne 1df
      // 1bd: goto 1c4
      // 1c0: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1c3: athrow
      // 1c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14927 ]
      // 1c7: lload 2
      // 1c8: invokedynamic Â (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cd: ifnonnull 1ec
      // 1d0: goto 1d7
      // 1d3: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1d6: athrow
      // 1d7: aload 0
      // 1d8: goto 1df
      // 1db: invokestatic dev/krypton/3V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1de: athrow
      // 1df: lload 12
      // 1e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14928 ]
      // 1e4: lload 2
      // 1e5: invokedynamic G (Ljava/lang/Object;JJJ)V bsm=dev/krypton/3V.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ea: bipush 1
      // 1eb: ireturn
      // 1ec: bipush 0
      // 1ed: ireturn
   }

   @Override
   protected boolean _/* $VF was: 8*/(Object[] var1) {
      long var3 = (Long)var1[1];
      class_11905 var2 = (class_11905)var1[0];
      long var5 = (var3 ^ (long)Constants.cl<"c",14929>()) & (long)Constants.cl<"c",14930>();
      return i<"G">(i<"Â">(this, (long)Constants.cl<"c",14931>(), var3), new Object[]{var2, var5}, (long)Constants.cl<"c",14932>(), var3);
   }

   private void _/* $VF was: 7*/(long var1) {
      var1 = b ^ var1;
      i<"Ç">(this, d<"q">((int)Constants.ci<"c",1720>(), (long)Constants.cl<"c",14933>() ^ var1), (long)Constants.cl<"c",14934>(), var1);
   }

   private void _/* $VF was: 9*/(long var1, short var3) {
      long var4 = (var1 << 16 | (long)var3 << 48 >>> 48) ^ b;
      i<"Ç">(this, d<"q">((int)Constants.ci<"c",1721>(), (long)Constants.cl<"c",14935>() ^ var4), (long)Constants.cl<"c",14936>(), var4);
   }

   private void _/* $VF was: 6*/(int var1, char var2, short var3) {
      long var4 = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ b;
      i<"Ç">(this, d<"q">((int)Constants.ci<"c",1722>(), (long)Constants.cl<"c",14937>() ^ var4), (long)Constants.cl<"c",14938>(), var4);
   }

   static {
      long var31 = b ^ 33448169790080L;
      long var33 = (var31 ^ 698716276614445649L) & -1869682229854603298L;
      long var35 = (var31 ^ -9132657115682991402L) & 6535215536584129007L;
      c();
      Cipher var22;
      Cipher var10000 = var22 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var23 = 1; var23 < 8; var23++) {
         var10003[var23] = (byte)(var31 << var23 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var29 = new String[30];
      int var27 = 0;
      String var26 = "Fî\u0013áÎá\u0010\u00804d\u001a©JÕÂ7\u0010PÜ\u007f\u0095/¼È!=ìkvnìWè\u0010áÂ-N\u0012\u0007\u0082#sl\u0006iv=\\\b j\u0002âþ]®´\u0092,Ä\u0012º7wé\u0002÷/ÐN\u0094)\n\u0095»î8\u0004?{\u009e\u001d\u0010t÷\u009a\nKó°bv\u0001b\u0087j¡LÛ\u0018vÈÝùaÉÞ³G\fm\u0002i?\bCi[hjã«Å¶(\t;»4\u0007#wºÎt\u0085û\rTªôRü\u009cP²\u008a\u00059\u0016\u0093bÙz0îõI\u009e\u0004y0èZ\u0097\u0010Â+>eÎ\u0087\u008dª©\u0096Ì\u0094/dÓ\u000b\u00105¡%ÁL\u001d°8\u001d#\n#¯T\u0081\u0086\u0010\n_\u001a\u000bâño}\u0094Â\u009f[\u0098\u0083\u0088n\u0010\u0019ÍÚ\u0094ÕÝþ\u0006ñ\u0098\u0005\\÷ü¸Å\u0010q¶\u0087©\u0003\\\u0089;-\u009dVþåg\bÚ\u0010¶\u009f\u001cøÙô\u009aãÎ\u0097\f\u0017T\u0094\u0097V\u0010ÁÜX«\u0012\u0093íù£Qr\u008bã\u0098t÷\u0010|1¦\u008aÍÚîTX]Ð(Ú3Xh\u0010\u0099r\u0004<\u0088Ác\u001a*\u009dÏ¢´\u0084\u0088æ\u0010\u0097¿ïw±)·r\u0086úPé\u001cz¿@\u00100ºÍLz¬\t£Ó^æÛHï¥d\u0010~ÕUtV[\u0007hkúX\u0081\u0016®ñ$\u0010~¦Îpñ!ú÷\u000f\u007fk\u0003.4J%\u0010²\u0015\u0010HU\u0003Ò÷þ2\u001b\u009d\u0099/ÿ¸\u0010Ñ«\u008dÕhnà\u0016á ZlÙ\u008eÞ8\u0010\týb\u009f#\u001eä§å\u0083\u0010Z,}ð]\u0010\u0098þ\u0092½_^UPCò\u001a®¦ (Þ\u0010\r\u0083?}\u0083t\u0098\u008f\u0087áµI¢\u0093\u0010Ý\u0010,\u0002\u009e}p\u0095+\u009aù\tïE²b î\u0010g\u0086Ïs\"\u009c\u0018\u0018j\u001f\b¹i½\u0000}\u0018\u0093ò§05\u0095Î[{Þ|¢¿öm\u0081\u009d>Ã\u00110,\u0013\u008d";
      int var28 = "Fî\u0013áÎá\u0010\u00804d\u001a©JÕÂ7\u0010PÜ\u007f\u0095/¼È!=ìkvnìWè\u0010áÂ-N\u0012\u0007\u0082#sl\u0006iv=\\\b j\u0002âþ]®´\u0092,Ä\u0012º7wé\u0002÷/ÐN\u0094)\n\u0095»î8\u0004?{\u009e\u001d\u0010t÷\u009a\nKó°bv\u0001b\u0087j¡LÛ\u0018vÈÝùaÉÞ³G\fm\u0002i?\bCi[hjã«Å¶(\t;»4\u0007#wºÎt\u0085û\rTªôRü\u009cP²\u008a\u00059\u0016\u0093bÙz0îõI\u009e\u0004y0èZ\u0097\u0010Â+>eÎ\u0087\u008dª©\u0096Ì\u0094/dÓ\u000b\u00105¡%ÁL\u001d°8\u001d#\n#¯T\u0081\u0086\u0010\n_\u001a\u000bâño}\u0094Â\u009f[\u0098\u0083\u0088n\u0010\u0019ÍÚ\u0094ÕÝþ\u0006ñ\u0098\u0005\\÷ü¸Å\u0010q¶\u0087©\u0003\\\u0089;-\u009dVþåg\bÚ\u0010¶\u009f\u001cøÙô\u009aãÎ\u0097\f\u0017T\u0094\u0097V\u0010ÁÜX«\u0012\u0093íù£Qr\u008bã\u0098t÷\u0010|1¦\u008aÍÚîTX]Ð(Ú3Xh\u0010\u0099r\u0004<\u0088Ác\u001a*\u009dÏ¢´\u0084\u0088æ\u0010\u0097¿ïw±)·r\u0086úPé\u001cz¿@\u00100ºÍLz¬\t£Ó^æÛHï¥d\u0010~ÕUtV[\u0007hkúX\u0081\u0016®ñ$\u0010~¦Îpñ!ú÷\u000f\u007fk\u0003.4J%\u0010²\u0015\u0010HU\u0003Ò÷þ2\u001b\u009d\u0099/ÿ¸\u0010Ñ«\u008dÕhnà\u0016á ZlÙ\u008eÞ8\u0010\týb\u009f#\u001eä§å\u0083\u0010Z,}ð]\u0010\u0098þ\u0092½_^UPCò\u001a®¦ (Þ\u0010\r\u0083?}\u0083t\u0098\u008f\u0087áµI¢\u0093\u0010Ý\u0010,\u0002\u009e}p\u0095+\u009aù\tïE²b î\u0010g\u0086Ïs\"\u009c\u0018\u0018j\u001f\b¹i½\u0000}\u0018\u0093ò§05\u0095Î[{Þ|¢¿öm\u0081\u009d>Ã\u00110,\u0013\u008d"
         .length();
      char var25 = 16;
      int var39 = -1;

      label72:
      while (true) {
         String var40 = var26.substring(++var39, var39 + var25);
         int var10001 = -1;

         while (true) {
            byte[] var30 = var22.doFinal(var40.getBytes("ISO-8859-1"));
            String var55 = b(var30).intern();
            switch (var10001) {
               case 0:
                  var29[var27++] = var55;
                  if ((var39 += var25) >= var28) {
                     h = var29;
                     i = new String[30];
                     p = new HashMap(13);
                     Cipher var11;
                     var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var12 = 1; var12 < 8; var12++) {
                        var10003[var12] = (byte)(var31 << var12 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var17 = new long[43];
                     int var14 = 0;
                     String var15 = "ßÔiÜy×\u0099,÷\u001a¾ZÇ\u000bp\u0003ÙL7öM\u001d\u001f,\"°ñï\u0080ºÑÒ<]8OÑ ÿ÷7<ùQ\u0099ÜpòS\u0094\u001d\u0010D\rÅ-l«Êòä20à®²Ç¾\u0018\u0019w?7Úq>O5\r\u0093eò>¿º\u001b\"Hg)Ð\b ¾,-ÖÅè]õ\rMiPe\u0086Uð13\b=P\u00155 ¨Xl¼»\u0011\u009cm¶]\u001b¼6ZbúÀ¬Ú×E\u0082\u009f\u0085Ð³<\fÕ*é\u009f¤\u009a-vB=&p\u0016p£ùÕ\u008e\u009d(À,Ó\u0090\\\u0082ÄÐ\u0093\u0094È«\u0017\u0013k@À7³ÁJ\u0087¨kÉ%\u0017¤\u008bç¦ÜtÎ *)×$\u0019(±¢\u009f\rZ><\u0094Âv\u001eÃ\u009eÃeÌLåÅ]\u0098°j/\u0090\u000f)\u008a/í[tð®Z\u0092U\u0006\u0097\u0097\u0091\u0082º ñWã]÷IÕ=\u0085ý8{`o\u001e\u001f Su)i0\u0084Âk>Ü¼ôm\r\u0001=\u0092é,ç'·©\u0017Åî\u001aÜHÌHtã©ç¿==bq\u0013°»&Ëû^¶dzË@\u0004z\u001b\u00900©\u001f§\u007f";
                     int var16 = "ßÔiÜy×\u0099,÷\u001a¾ZÇ\u000bp\u0003ÙL7öM\u001d\u001f,\"°ñï\u0080ºÑÒ<]8OÑ ÿ÷7<ùQ\u0099ÜpòS\u0094\u001d\u0010D\rÅ-l«Êòä20à®²Ç¾\u0018\u0019w?7Úq>O5\r\u0093eò>¿º\u001b\"Hg)Ð\b ¾,-ÖÅè]õ\rMiPe\u0086Uð13\b=P\u00155 ¨Xl¼»\u0011\u009cm¶]\u001b¼6ZbúÀ¬Ú×E\u0082\u009f\u0085Ð³<\fÕ*é\u009f¤\u009a-vB=&p\u0016p£ùÕ\u008e\u009d(À,Ó\u0090\\\u0082ÄÐ\u0093\u0094È«\u0017\u0013k@À7³ÁJ\u0087¨kÉ%\u0017¤\u008bç¦ÜtÎ *)×$\u0019(±¢\u009f\rZ><\u0094Âv\u001eÃ\u009eÃeÌLåÅ]\u0098°j/\u0090\u000f)\u008a/í[tð®Z\u0092U\u0006\u0097\u0097\u0091\u0082º ñWã]÷IÕ=\u0085ý8{`o\u001e\u001f Su)i0\u0084Âk>Ü¼ôm\r\u0001=\u0092é,ç'·©\u0017Åî\u001aÜHÌHtã©ç¿==bq\u0013°»&Ëû^¶dzË@\u0004z\u001b\u00900©\u001f§\u007f"
                        .length();
                     byte var13 = 0;

                     label54:
                     while (true) {
                        var10001 = var13;
                        var13 += 8;
                        byte[] var18 = var15.substring(var10001, var13).getBytes("ISO-8859-1");
                        long[] var43 = var17;
                        var10001 = var14++;
                        long var59 = (var18[0] & 255L) << 56
                           | (var18[1] & 255L) << 48
                           | (var18[2] & 255L) << 40
                           | (var18[3] & 255L) << 32
                           | (var18[4] & 255L) << 24
                           | (var18[5] & 255L) << 16
                           | (var18[6] & 255L) << 8
                           | var18[7] & 255L;
                        byte var63 = -1;

                        while (true) {
                           long var19 = var59;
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
                           long var67 = (var21[0] & 255L) << 56
                              | (var21[1] & 255L) << 48
                              | (var21[2] & 255L) << 40
                              | (var21[3] & 255L) << 32
                              | (var21[4] & 255L) << 24
                              | (var21[5] & 255L) << 16
                              | (var21[6] & 255L) << 8
                              | var21[7] & 255L;
                           switch (var63) {
                              case 0:
                                 var43[var10001] = var67;
                                 if (var13 >= var16) {
                                    n = var17;
                                    o = new Integer[43];
                                    9j = d<"q">(23131, var31 ^ 6963136650610272024L);
                                    9M = d<"q">(14017, var31 ^ 1122194674790042510L);
                                    v = new HashMap(13);
                                    Cipher var0;
                                    var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                                    var10002 = SecretKeyFactory.getInstance("DES");
                                    var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int var1 = 1; var1 < 8; var1++) {
                                       var10003[var1] = (byte)(var31 << var1 * 8 >>> 56);
                                    }

                                    var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                                    long[] var6 = new long[2];
                                    int var3 = 0;
                                    String var4 = "\u001a\u001b\u0000²ÁQÆ\u009fñèT@~eMp";
                                    int var5 = "\u001a\u001b\u0000²ÁQÆ\u009fñèT@~eMp".length();
                                    byte var2 = 0;

                                    do {
                                       int var52 = var2;
                                       var2 += 8;
                                       byte[] var7 = var4.substring(var52, var2).getBytes("ISO-8859-1");
                                       var52 = var3++;
                                       long var8 = (var7[0] & 255L) << 56
                                          | (var7[1] & 255L) << 48
                                          | (var7[2] & 255L) << 40
                                          | (var7[3] & 255L) << 32
                                          | (var7[4] & 255L) << 24
                                          | (var7[5] & 255L) << 16
                                          | (var7[6] & 255L) << 8
                                          | var7[7] & 255L;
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
                                       var67 = (var10[0] & 255L) << 56
                                          | (var10[1] & 255L) << 48
                                          | (var10[2] & 255L) << 40
                                          | (var10[3] & 255L) << 32
                                          | (var10[4] & 255L) << 24
                                          | (var10[5] & 255L) << 16
                                          | (var10[6] & 255L) << 8
                                          | var10[7] & 255L;
                                       byte var66 = -1;
                                       var6[var52] = var67;
                                    } while (var2 < var5);

                                    t = var6;
                                    u = new Long[2];
                                    81 = new String[]{
                                       b<"z">(6823, 4916864915536648748L ^ var31),
                                       b<"z">(18256, 6129123034594559955L ^ var31),
                                       b<"z">(30858, 3383363408163928088L ^ var31)
                                    };
                                    double[][] var45 = new double[d<"q">(20805, 1457658121764269094L ^ var31)][];
                                    var45[0] = new double[]{1.0, 0.3};
                                    var45[1] = new double[]{1.0, 0.45};
                                    var45[2] = new double[]{1.0, 0.6};
                                    var45[3] = new double[]{1.0, 0.78};
                                    var45[4] = new double[]{1.0, 0.95};
                                    var45[5] = new double[]{0.75, 1.0};
                                    var45[d<"q">(7262, 4103177694614987052L ^ var31)] = new double[]{0.55, 1.0};
                                    var45[d<"q">(31097, 69612657035166749L ^ var31)] = new double[]{0.35, 1.0};
                                    var45[d<"q">(32230, 3262074468821745827L ^ var31)] = new double[]{0.18, 1.0};
                                    80 = var45;
                                    9o = new 2l(
                                       d<"q">(12004, 8649900294639227780L ^ var31),
                                       d<"q">(19735, 132181443732992110L ^ var31),
                                       var33,
                                       d<"q">(22212, 8073893278872038330L ^ var31)
                                    );
                                    9r = new 2l(
                                       d<"q">(5911, 4016755896643037802L ^ var31),
                                       d<"q">(21283, 1663914654269599304L ^ var31),
                                       var33,
                                       d<"q">(1727, 7730582273872214976L ^ var31)
                                    );
                                    0 = new 2l(
                                       d<"q">(14149, 2299431300723837502L ^ var31),
                                       d<"q">(14149, 2299431300723837502L ^ var31),
                                       d<"q">(14149, 2299431300723837502L ^ var31),
                                       d<"q">(17365, 5705216995107339922L ^ var31),
                                       var35
                                    );
                                    9U = new 2l(
                                       d<"q">(14149, 2299431300723837502L ^ var31),
                                       d<"q">(14149, 2299431300723837502L ^ var31),
                                       var33,
                                       d<"q">(14149, 2299431300723837502L ^ var31)
                                    );
                                    9V = new 2l(0, 0, 0, d<"q">(28878, 8496866391385886142L ^ var31), var35);
                                    9A = new 2l(0, 0, 0, d<"q">(30070, 4083388749012584475L ^ var31), var35);
                                    9w = new 2l(
                                       d<"q">(14149, 2299431300723837502L ^ var31),
                                       d<"q">(14149, 2299431300723837502L ^ var31),
                                       d<"q">(14149, 2299431300723837502L ^ var31),
                                       d<"q">(11209, 3602191428711192224L ^ var31),
                                       var35
                                    );
                                    9G = new 2l(0, 0, 0, d<"q">(6244, 1125955796070376744L ^ var31), var35);
                                    9Q = new 2l(
                                       d<"q">(14149, 2299431300723837502L ^ var31),
                                       d<"q">(14149, 2299431300723837502L ^ var31),
                                       d<"q">(14149, 2299431300723837502L ^ var31),
                                       d<"q">(25311, 7286414848360734653L ^ var31),
                                       var35
                                    );
                                    return;
                                 }
                                 break;
                              default:
                                 var43[var10001] = var67;
                                 if (var13 < var16) {
                                    continue label54;
                                 }

                                 var15 = "_e±t¿«&Oë3\u008cEÚYÍX";
                                 var16 = "_e±t¿«&Oë3\u008cEÚYÍX".length();
                                 var13 = 0;
                           }

                           byte var51 = var13;
                           var13 += 8;
                           var18 = var15.substring(var51, var13).getBytes("ISO-8859-1");
                           var43 = var17;
                           var10001 = var14++;
                           var59 = (var18[0] & 255L) << 56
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

                  var25 = var26.charAt(var39);
                  break;
               default:
                  var29[var27++] = var55;
                  if ((var39 += var25) < var28) {
                     var25 = var26.charAt(var39);
                     continue label72;
                  }

                  var26 = "^\u00ad1Ò\u001e:68\u00000ÀoJ\u001fH¡ \u0080èrÜÄE\u001fËº~¨\r¶ÓÂ\u0097«%Me\u0005\u0018\tS÷ã:Ù\u0094[©\u009c";
                  var28 = "^\u00ad1Ò\u001e:68\u00000ÀoJ\u001fH¡ \u0080èrÜÄE\u001fËº~¨\r¶ÓÂ\u0097«%Me\u0005\u0018\tS÷ã:Ù\u0094[©\u009c".length();
                  var25 = 16;
                  var39 = -1;
            }

            var40 = var26.substring(++var39, var39 + var25);
            var10001 = 0;
         }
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
         if ((var5 = (int)Constants.ci<"c",1723>() & var0[var4]) < 192) {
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

   private static String b(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & (long)Constants.cl<"c",14939>()) ^ (int)Constants.ci<"c",1724>();
      if (i[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])j.get(var3);
            if (var4 == null) {
               var4 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",8169>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",8170>()),
                  new IvParameterSpec(new byte[8])
               };
               j.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException((String)Constants.cs<"c",8171>(), var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = h[var5].getBytes((String)Constants.cs<"c",8172>());
         i[var5] = b(((Cipher)var4[0]).doFinal(var9));
      }

      return i[var5];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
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
            (String)Constants.cs<"c",8173>() + (String)Constants.cs<"c",8174>() + var1 + (String)Constants.cs<"c",8175>() + var2.toString(), var5
         );
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",14940>()) ^ (int)Constants.ci<"c",1725>();
      if (o[var3] == null) {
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
         long var5 = n[var3];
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
         Object[] var9 = (Object[])p.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",8176>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",8177>()),
                  new IvParameterSpec(new byte[8])
               };
               p.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException((String)Constants.cs<"c",8178>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",1726>()) << 24
            | (var10[5] & (int)Constants.ci<"c",1727>()) << 16
            | (var10[6] & (int)Constants.ci<"c",1728>()) << 8
            | var10[7] & (int)Constants.ci<"c",1729>();
         o[var3] = var15;
      }

      return o[var3];
   }

   private static int d(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = d(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException(
            (String)Constants.cs<"c",8179>() + (String)Constants.cs<"c",8180>() + var1 + (String)Constants.cs<"c",8181>() + var2.toString(), var5
         );
      }
   }

   private static long f(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",14941>()) ^ (int)Constants.ci<"c",1730>();
      if (u[var3] == null) {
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
         long var5 = t[var3];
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
         Object[] var9 = (Object[])v.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",8182>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",8183>()),
                  new IvParameterSpec(new byte[8])
               };
               v.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException((String)Constants.cs<"c",8184>(), var14);
         }

         long var15 = (var10[0] & (long)Constants.cl<"c",14942>()) << 56
            | (var10[1] & (long)Constants.cl<"c",14943>()) << 48
            | (var10[2] & (long)Constants.cl<"c",14944>()) << 40
            | (var10[3] & (long)Constants.cl<"c",14945>()) << 32
            | (var10[4] & (long)Constants.cl<"c",14946>()) << 24
            | (var10[5] & (long)Constants.cl<"c",14947>()) << 16
            | (var10[6] & (long)Constants.cl<"c",14948>()) << 8
            | var10[7] & (long)Constants.cl<"c",14949>();
         u[var3] = var15;
      }

      return u[var3];
   }

   private static long f(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = f(var4, var5);
      MethodHandle var9 = MethodHandles.constant(long.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var9, 0, int.class, long.class));
      return var7;
   }

   private static CallSite f(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("f".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException(
            (String)Constants.cs<"c",8185>() + (String)Constants.cs<"c",8186>() + var1 + (String)Constants.cs<"c",8187>() + var2.toString(), var5
         );
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (B[var4] != null) {
         return var4;
      } else {
         Object var5 = A[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 19;
               case 1 -> 55;
               case 2 -> 54;
               case 3 -> 15;
               case 4 -> 58;
               case 5 -> 53;
               case 6 -> 56;
               case 7 -> 27;
               case 8 -> 46;
               case 9 -> 42;
               case 10 -> 2;
               case 11 -> 31;
               case 12 -> 18;
               case 13 -> 8;
               case 14 -> 45;
               case 15 -> 44;
               case 16 -> 4;
               case 17 -> 38;
               case 18 -> 7;
               case 19 -> 26;
               case 20 -> 48;
               case 21 -> 50;
               case 22 -> 13;
               case 23 -> 21;
               case 24 -> 1;
               case 25 -> 60;
               case 26 -> 36;
               case 27 -> 35;
               case 28 -> 37;
               case 29 -> 62;
               case 30 -> 57;
               case 31 -> 52;
               case 32 -> 3;
               case 33 -> 22;
               case 34 -> 61;
               case 35 -> 10;
               case 36 -> 14;
               case 37 -> 24;
               case 38 -> 30;
               case 39 -> 40;
               case 40 -> 47;
               case 41 -> 33;
               case 42 -> 34;
               case 43 -> 49;
               case 44 -> 28;
               case 45 -> 39;
               case 46 -> 16;
               case 47 -> 11;
               case 48 -> 63;
               case 49 -> 20;
               case 50 -> 5;
               case 51 -> 51;
               case 52 -> 0;
               case 53 -> 12;
               case 54 -> 29;
               case 55 -> 9;
               case 56 -> 6;
               case 57 -> 17;
               case 58 -> 25;
               case 59 -> 43;
               case 60 -> 23;
               case 61 -> 41;
               case 62 -> 59;
               default -> 32;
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

            B[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void c() {
      Object[] var10000 = A;
      A[0] = (String)Constants.cs<"c",8188>();
      var10000[1] = (String)Constants.cs<"c",8189>();
      var10000[2] = double.class;
      B[2] = (String)Constants.cs<"c",8190>();
      var10000[3] = (String)Constants.cs<"c",8191>();
      var10000[4] = (String)Constants.cs<"c",8192>();
      var10000[5] = (String)Constants.cs<"c",8193>();
      var10000[6] = (String)Constants.cs<"c",8194>();
      var10000[7] = (String)Constants.cs<"c",8195>();
      var10000[8] = void.class;
      B[8] = (String)Constants.cs<"c",8196>();
      var10000[9] = (String)Constants.cs<"c",8197>();
      var10000[10] = long.class;
      B[10] = (String)Constants.cs<"c",8198>();
      var10000[11] = (String)Constants.cs<"c",8199>();
      var10000[12] = (String)Constants.cs<"c",8200>();
      var10000[13] = (String)Constants.cs<"c",8201>();
      var10000[14] = (String)Constants.cs<"c",8202>();
      var10000[15] = (String)Constants.cs<"c",8203>();
      var10000[16] = (String)Constants.cs<"c",8204>();
      var10000[17] = int.class;
      B[17] = (String)Constants.cs<"c",8205>();
      var10000[18] = (String)Constants.cs<"c",8206>();
      var10000[19] = (String)Constants.cs<"c",8207>();
      var10000[20] = (String)Constants.cs<"c",8208>();
      var10000[21] = (String)Constants.cs<"c",8209>();
      var10000[22] = (String)Constants.cs<"c",8210>();
      var10000[23] = (String)Constants.cs<"c",8211>();
      var10000[24] = (String)Constants.cs<"c",8212>();
      var10000[25] = (String)Constants.cs<"c",8213>();
      var10000[26] = (String)Constants.cs<"c",8214>();
      var10000[27] = (String)Constants.cs<"c",8215>();
      var10000[28] = (String)Constants.cs<"c",8216>();
      var10000[29] = (String)Constants.cs<"c",8217>();
      var10000[30] = (String)Constants.cs<"c",8218>();
      var10000[31] = (String)Constants.cs<"c",8219>();
      var10000[32] = (String)Constants.cs<"c",8220>();
      var10000[33] = (String)Constants.cs<"c",8221>();
      var10000[34] = (String)Constants.cs<"c",8222>();
      var10000[35] = (String)Constants.cs<"c",8223>();
      var10000[36] = (String)Constants.cs<"c",8224>();
      var10000[37] = (String)Constants.cs<"c",8225>();
      var10000[38] = (String)Constants.cs<"c",8226>();
      var10000[39] = (String)Constants.cs<"c",8227>();
      var10000[40] = (String)Constants.cs<"c",8228>();
      var10000[41] = (String)Constants.cs<"c",8229>();
      var10000[42] = (String)Constants.cs<"c",8230>();
      var10000[43] = (String)Constants.cs<"c",8231>();
      var10000[44] = (String)Constants.cs<"c",8232>();
      var10000[45] = (String)Constants.cs<"c",8233>();
      var10000[46] = boolean.class;
      B[46] = (String)Constants.cs<"c",8234>();
      var10000[47] = (String)Constants.cs<"c",8235>();
      var10000[48] = (String)Constants.cs<"c",8236>();
      var10000[49] = (String)Constants.cs<"c",8237>();
      var10000[50] = (String)Constants.cs<"c",8238>();
      var10000[51] = (String)Constants.cs<"c",8239>();
      var10000[52] = (String)Constants.cs<"c",8240>();
      var10000[53] = (String)Constants.cs<"c",8241>();
      var10000[54] = (String)Constants.cs<"c",8242>();
      var10000[55] = (String)Constants.cs<"c",8243>();
      var10000[56] = (String)Constants.cs<"c",8244>();
      var10000[57] = (String)Constants.cs<"c",8245>();
      var10000[58] = char.class;
      B[58] = (String)Constants.cs<"c",8246>();
      var10000[59] = (String)Constants.cs<"c",8247>();
      var10000[60] = (String)Constants.cs<"c",8248>();
      var10000[61] = (String)Constants.cs<"c",8249>();
      var10000[62] = (String)Constants.cs<"c",8250>();
      var10000[63] = (String)Constants.cs<"c",8251>();
      var10000[64] = (String)Constants.cs<"c",8252>();
      var10000[65] = (String)Constants.cs<"c",8253>();
      var10000[66] = (String)Constants.cs<"c",8254>();
      var10000[67] = (String)Constants.cs<"c",8255>();
      var10000[68] = (String)Constants.cs<"c",8256>();
      var10000[69] = (String)Constants.cs<"c",8257>();
      var10000[70] = (String)Constants.cs<"c",8258>();
      var10000[71] = (String)Constants.cs<"c",8259>();
      var10000[72] = (String)Constants.cs<"c",8260>();
      var10000[73] = (String)Constants.cs<"c",8261>();
      var10000[74] = (String)Constants.cs<"c",8262>();
      var10000[75] = (String)Constants.cs<"c",8263>();
      var10000[76] = (String)Constants.cs<"c",8264>();
      var10000[77] = (String)Constants.cs<"c",8265>();
      var10000[78] = float.class;
      B[78] = (String)Constants.cs<"c",8266>();
      var10000[79] = (String)Constants.cs<"c",8267>();
      var10000[80] = (String)Constants.cs<"c",8268>();
      var10000[81] = (String)Constants.cs<"c",8269>();
      var10000[82] = (String)Constants.cs<"c",8270>();
      var10000[83] = short.class;
      B[83] = (String)Constants.cs<"c",8271>();
      var10000[84] = (String)Constants.cs<"c",8272>();
      var10000[85] = (String)Constants.cs<"c",8273>();
      var10000[86] = (String)Constants.cs<"c",8274>();
      var10000[87] = (String)Constants.cs<"c",8275>();
      var10000[88] = (String)Constants.cs<"c",8276>();
      var10000[89] = (String)Constants.cs<"c",8277>();
      var10000[90] = (String)Constants.cs<"c",8278>();
      var10000[91] = (String)Constants.cs<"c",8279>();
      var10000[92] = (String)Constants.cs<"c",8280>();
      var10000[93] = (String)Constants.cs<"c",8281>();
      var10000[94] = (String)Constants.cs<"c",8282>();
      var10000[95] = (String)Constants.cs<"c",8283>();
      var10000[96] = (String)Constants.cs<"c",8284>();
      var10000[97] = (String)Constants.cs<"c",8285>();
      var10000[98] = (String)Constants.cs<"c",8286>();
      var10000[99] = (String)Constants.cs<"c",8287>();
      var10000[100] = (String)Constants.cs<"c",8288>();
      var10000[101] = (String)Constants.cs<"c",8289>();
      var10000[102] = (String)Constants.cs<"c",8290>();
      var10000[103] = (String)Constants.cs<"c",8291>();
      var10000[104] = (String)Constants.cs<"c",8292>();
      var10000[105] = (String)Constants.cs<"c",8293>();
      var10000[106] = (String)Constants.cs<"c",8294>();
      var10000[107] = (String)Constants.cs<"c",8295>();
      var10000[108] = (String)Constants.cs<"c",8296>();
      var10000[109] = (String)Constants.cs<"c",8297>();
      var10000[110] = (String)Constants.cs<"c",8298>();
      var10000[111] = (String)Constants.cs<"c",8299>();
      var10000[112] = (String)Constants.cs<"c",8300>();
      var10000[113] = (String)Constants.cs<"c",8301>();
      var10000[114] = (String)Constants.cs<"c",8302>();
      var10000[115] = (String)Constants.cs<"c",8303>();
      var10000[116] = (String)Constants.cs<"c",8304>();
      var10000[117] = (String)Constants.cs<"c",8305>();
      var10000[118] = (String)Constants.cs<"c",8306>();
      var10000[119] = (String)Constants.cs<"c",8307>();
      var10000[120] = (String)Constants.cs<"c",8308>();
      var10000[121] = (String)Constants.cs<"c",8309>();
      var10000[122] = (String)Constants.cs<"c",8310>();
      var10000[123] = (String)Constants.cs<"c",8311>();
      var10000[124] = (String)Constants.cs<"c",8312>();
      var10000[125] = (String)Constants.cs<"c",8313>();
      var10000[126] = (String)Constants.cs<"c",8314>();
      var10000[127] = (String)Constants.cs<"c",8315>();
      var10000[128] = (String)Constants.cs<"c",8316>();
      var10000[129] = (String)Constants.cs<"c",8317>();
      var10000[130] = (String)Constants.cs<"c",8318>();
      var10000[131] = (String)Constants.cs<"c",8319>();
      var10000[132] = (String)Constants.cs<"c",8320>();
      var10000[133] = (String)Constants.cs<"c",8321>();
      var10000[134] = (String)Constants.cs<"c",8322>();
      var10000[135] = (String)Constants.cs<"c",8323>();
      var10000[136] = (String)Constants.cs<"c",8324>();
      var10000[137] = (String)Constants.cs<"c",8325>();
      var10000[138] = (String)Constants.cs<"c",8326>();
      var10000[139] = (String)Constants.cs<"c",8327>();
      var10000[140] = (String)Constants.cs<"c",8328>();
      var10000[141] = (String)Constants.cs<"c",8329>();
      var10000[142] = (String)Constants.cs<"c",8330>();
      var10000[143] = (String)Constants.cs<"c",8331>();
      var10000[144] = (String)Constants.cs<"c",8332>();
      var10000[145] = (String)Constants.cs<"c",8333>();
      var10000[146] = (String)Constants.cs<"c",8334>();
      var10000[147] = (String)Constants.cs<"c",8335>();
      var10000[148] = (String)Constants.cs<"c",8336>();
      var10000[149] = (String)Constants.cs<"c",8337>();
      var10000[150] = (String)Constants.cs<"c",8338>();
      var10000[151] = (String)Constants.cs<"c",8339>();
      var10000[152] = (String)Constants.cs<"c",8340>();
      var10000[153] = (String)Constants.cs<"c",8341>();
      var10000[154] = (String)Constants.cs<"c",8342>();
      var10000[155] = (String)Constants.cs<"c",8343>();
      var10000[156] = (String)Constants.cs<"c",8344>();
      var10000[157] = (String)Constants.cs<"c",8345>();
      var10000[158] = (String)Constants.cs<"c",8346>();
      var10000[159] = (String)Constants.cs<"c",8347>();
      var10000[160] = (String)Constants.cs<"c",8348>();
      var10000[161] = (String)Constants.cs<"c",8349>();
      var10000[162] = (String)Constants.cs<"c",8350>();
      var10000[163] = (String)Constants.cs<"c",8351>();
      var10000[164] = (String)Constants.cs<"c",8352>();
      var10000[165] = (String)Constants.cs<"c",8353>();
      var10000[166] = (String)Constants.cs<"c",8354>();
      var10000[167] = (String)Constants.cs<"c",8355>();
      var10000[168] = (String)Constants.cs<"c",8356>();
      var10000[169] = (String)Constants.cs<"c",8357>();
      var10000[170] = (String)Constants.cs<"c",8358>();
      var10000[171] = (String)Constants.cs<"c",8359>();
      var10000[172] = (String)Constants.cs<"c",8360>();
      var10000[173] = (String)Constants.cs<"c",8361>();
      var10000[174] = (String)Constants.cs<"c",8362>();
      var10000[175] = (String)Constants.cs<"c",8363>();
      var10000[176] = (String)Constants.cs<"c",8364>();
      var10000[177] = (String)Constants.cs<"c",8365>();
      var10000[178] = (String)Constants.cs<"c",8366>();
      var10000[179] = (String)Constants.cs<"c",8367>();
      var10000[180] = (String)Constants.cs<"c",8368>();
      var10000[181] = (String)Constants.cs<"c",8369>();
      var10000[182] = (String)Constants.cs<"c",8370>();
      var10000[183] = (String)Constants.cs<"c",8371>();
      var10000[184] = (String)Constants.cs<"c",8372>();
      var10000[185] = (String)Constants.cs<"c",8373>();
      var10000[186] = (String)Constants.cs<"c",8374>();
      var10000[187] = (String)Constants.cs<"c",8375>();
      var10000[188] = (String)Constants.cs<"c",8376>();
      var10000[189] = (String)Constants.cs<"c",8377>();
      var10000[190] = (String)Constants.cs<"c",8378>();
      var10000[191] = (String)Constants.cs<"c",8379>();
      var10000[192] = (String)Constants.cs<"c",8380>();
      var10000[193] = (String)Constants.cs<"c",8381>();
      var10000[194] = (String)Constants.cs<"c",8382>();
      var10000[195] = (String)Constants.cs<"c",8383>();
      var10000[196] = (String)Constants.cs<"c",8384>();
      var10000[197] = (String)Constants.cs<"c",8385>();
      var10000[198] = (String)Constants.cs<"c",8386>();
      var10000[199] = (String)Constants.cs<"c",8387>();
      var10000[200] = (String)Constants.cs<"c",8388>();
      var10000[201] = (String)Constants.cs<"c",8389>();
      var10000[202] = (String)Constants.cs<"c",8390>();
      var10000[203] = (String)Constants.cs<"c",8391>();
      var10000[204] = (String)Constants.cs<"c",8392>();
      var10000[205] = (String)Constants.cs<"c",8393>();
      var10000[206] = (String)Constants.cs<"c",8394>();
      var10000[207] = (String)Constants.cs<"c",8395>();
      var10000[208] = (String)Constants.cs<"c",8396>();
      var10000[209] = (String)Constants.cs<"c",8397>();
      var10000[210] = (String)Constants.cs<"c",8398>();
      var10000[211] = (String)Constants.cs<"c",8399>();
      var10000[212] = (String)Constants.cs<"c",8400>();
      var10000[213] = (String)Constants.cs<"c",8401>();
      var10000[214] = (String)Constants.cs<"c",8402>();
      var10000[215] = (String)Constants.cs<"c",8403>();
      var10000[216] = (String)Constants.cs<"c",8404>();
      var10000[217] = (String)Constants.cs<"c",8405>();
      var10000[218] = (String)Constants.cs<"c",8406>();
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = A[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(B[var4]);
            A[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = f(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = A[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = B[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = e(var12, var10, var11);
            if (var13 != null) {
               A[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = f(var14[var15], var10, var11);
                  if (var13 != null) {
                     A[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",8407>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",8408>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = j((long)Constants.cl<"c",14950>(), 0L);
            }
         }
      }
   }

   private static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = f(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = A[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = B[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = j(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = e(var23, var10, var15, var13, var14);
            if (var26 != null) {
               A[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",8409>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j((long)Constants.cl<"c",14951>(), 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = f(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     A[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",8410>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",8411>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",8412>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j((long)Constants.cl<"c",14952>(), 0L);
            }
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 194 && var8 != 199 && var8 != 'H' && var8 != 244) {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'G') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'l') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 194) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 199) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'H') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",8413>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",8414>()))
            .append((String)Constants.cs<"c",8415>())
            .append(var15.toString());
         throw new RuntimeException(var13.toString());
      }
   }

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite i(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException(
            (String)Constants.cs<"c",8416>() + (String)Constants.cs<"c",8417>() + var1 + (String)Constants.cs<"c",8418>() + var2.toString(), var5
         );
      }
   }
}
