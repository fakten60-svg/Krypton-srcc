package dev.krypton;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class 7R implements 0M {
   private static final int[] 0;
   public final 4p 2;
   private final ByteBuffer 5;
   private final LinkedHashMap 3;
   private final 2l 9;
   private boolean 6;
   private double 1;
   private double 8;
   private static final long a = dev.krypton.d.a(5992304285972320299L, 405379745070843820L, MethodHandles.lookup().lookupClass()).a(147420125012004L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map h;
   private static final Object[] k = new Object[137];
   private static final String[] l = new String[137];

   public _R/* $VF was: 7R*/(long param1, 4p param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/7R.a J
      // 003: lload 1
      // 004: lxor
      // 005: lstore 1
      // 006: lload 1
      // 007: dup2
      // 008: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43609 ]
      // 00b: lxor
      // 00c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43610 ]
      // 00f: land
      // 010: lstore 4
      // 012: dup2
      // 013: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43611 ]
      // 016: lxor
      // 017: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43612 ]
      // 01a: land
      // 01b: lstore 6
      // 01d: dup2
      // 01e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43613 ]
      // 021: lxor
      // 022: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43614 ]
      // 025: land
      // 026: lstore 8
      // 028: pop2
      // 029: aload 0
      // 02a: invokespecial java/lang/Object.<init> ()V
      // 02d: aload 0
      // 02e: new java/util/LinkedHashMap
      // 031: dup
      // 032: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5163 ]
      // 034: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43615 ]
      // 037: lload 1
      // 038: lxor
      // 039: invokedynamic n (IJ)I bsm=dev/krypton/7R.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: ldc c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 809 ]
      // 040: bipush 1
      // 041: invokespecial java/util/LinkedHashMap.<init> (IFZ)V
      // 044: putfield dev/krypton/7R.3 Ljava/util/LinkedHashMap;
      // 047: invokestatic dev/krypton/14.0 ()Ljava/lang/String;
      // 04a: aload 0
      // 04b: new dev/krypton/2l
      // 04e: dup
      // 04f: bipush 0
      // 050: bipush 0
      // 051: bipush 0
      // 052: bipush 0
      // 053: lload 8
      // 055: invokespecial dev/krypton/2l.<init> (IIIIJ)V
      // 058: putfield dev/krypton/7R.9 Ldev/krypton/2l;
      // 05b: astore 10
      // 05d: aload 0
      // 05e: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2493 ]
      // 061: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43616 ]
      // 064: lload 1
      // 065: invokedynamic Å (Ljava/lang/Object;DJJ)V bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: aload 10
      // 06c: aload 0
      // 06d: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2494 ]
      // 070: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43617 ]
      // 073: lload 1
      // 074: invokedynamic Å (Ljava/lang/Object;DJJ)V bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: aload 0
      // 07a: aload 3
      // 07b: putfield dev/krypton/7R.2 Ldev/krypton/4p;
      // 07e: aload 3
      // 07f: lload 6
      // 081: bipush 1
      // 082: anewarray 4
      // 085: dup_x2
      // 086: dup_x2
      // 087: pop
      // 088: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 08b: bipush 0
      // 08c: swap
      // 08d: aastore
      // 08e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43618 ]
      // 091: lload 1
      // 092: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/io/InputStream; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: lload 4
      // 099: bipush 2
      // 09a: anewarray 4
      // 09d: dup_x2
      // 09e: dup_x2
      // 09f: pop
      // 0a0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a3: bipush 1
      // 0a4: swap
      // 0a5: aastore
      // 0a6: dup_x1
      // 0a7: swap
      // 0a8: bipush 0
      // 0a9: swap
      // 0aa: aastore
      // 0ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43619 ]
      // 0ae: lload 1
      // 0af: invokedynamic G (Ljava/lang/Object;JJ)[B bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: astore 11
      // 0b6: ifnonnull 102
      // 0b9: aload 11
      // 0bb: arraylength
      // 0bc: ifne 0de
      // 0bf: goto 0c6
      // 0c2: invokestatic dev/krypton/7R.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 0c5: athrow
      // 0c6: new java/lang/IllegalArgumentException
      // 0c9: dup
      // 0ca: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5164 ]
      // 0cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43620 ]
      // 0cf: lload 1
      // 0d0: lxor
      // 0d1: invokedynamic d (IJ)Ljava/lang/String; bsm=dev/krypton/7R.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 0d9: athrow
      // 0da: invokestatic dev/krypton/7R.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 0dd: athrow
      // 0de: aload 0
      // 0df: aload 11
      // 0e1: arraylength
      // 0e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43621 ]
      // 0e5: lload 1
      // 0e6: invokedynamic G (IJJ)Ljava/nio/ByteBuffer; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: aload 11
      // 0ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43622 ]
      // 0f0: lload 1
      // 0f1: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/nio/ByteBuffer; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43623 ]
      // 0f9: lload 1
      // 0fa: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/nio/ByteBuffer; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: putfield dev/krypton/7R.5 Ljava/nio/ByteBuffer;
      // 102: invokestatic dev/krypton/0Z.5 ()[Ljava/lang/String;
      // 105: ifnonnull 114
      // 108: ldc c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 26483 ]
      // 10a: invokestatic dev/krypton/14.4 (Ljava/lang/String;)V
      // 10d: goto 114
      // 110: invokestatic dev/krypton/7R.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 113: athrow
      // 114: return
   }

   private 7F _/* $VF was: 1*/(Object[] param1) {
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
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast java/lang/Double
      // 011: invokevirtual java/lang/Double.doubleValue ()D
      // 014: dstore 4
      // 016: pop
      // 017: getstatic dev/krypton/7R.a J
      // 01a: lload 2
      // 01b: lxor
      // 01c: lstore 2
      // 01d: lload 2
      // 01e: dup2
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43624 ]
      // 022: lxor
      // 023: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43625 ]
      // 026: land
      // 027: lstore 6
      // 029: dup2
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43626 ]
      // 02d: lxor
      // 02e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43627 ]
      // 031: land
      // 032: lstore 8
      // 034: pop2
      // 035: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2495 ]
      // 038: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2496 ]
      // 03b: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2497 ]
      // 03e: dload 4
      // 040: dmul
      // 041: lload 6
      // 043: bipush 1
      // 044: anewarray 4
      // 047: dup_x2
      // 048: dup_x2
      // 049: pop
      // 04a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 04d: bipush 0
      // 04e: swap
      // 04f: aastore
      // 050: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43628 ]
      // 053: lload 2
      // 054: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: dmul
      // 05a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43629 ]
      // 05d: lload 2
      // 05e: invokedynamic G (DDJJ)D bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43630 ]
      // 066: lload 2
      // 067: invokedynamic G (DDJJ)D bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: dstore 11
      // 06e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43631 ]
      // 071: lload 2
      // 072: invokedynamic n (JJ)[I bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43632 ]
      // 07a: lload 2
      // 07b: invokedynamic n (JJ)[I bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: arraylength
      // 081: bipush 1
      // 082: isub
      // 083: iaload
      // 084: istore 13
      // 086: invokestatic dev/krypton/14.0 ()Ljava/lang/String;
      // 089: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43633 ]
      // 08c: lload 2
      // 08d: invokedynamic n (JJ)[I bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: astore 14
      // 094: astore 10
      // 096: aload 14
      // 098: arraylength
      // 099: istore 15
      // 09b: bipush 0
      // 09c: istore 16
      // 09e: iload 16
      // 0a0: iload 15
      // 0a2: if_icmpge 0ee
      // 0a5: aload 14
      // 0a7: aload 10
      // 0a9: ifnonnull 114
      // 0ac: iload 16
      // 0ae: iaload
      // 0af: istore 17
      // 0b1: aload 10
      // 0b3: lload 2
      // 0b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43634 ]
      // 0b7: lcmp
      // 0b8: ifge 0eb
      // 0bb: ifnonnull 0e9
      // 0be: dload 11
      // 0c0: iload 17
      // 0c2: i2d
      // 0c3: dcmpg
      // 0c4: ifgt 0df
      // 0c7: goto 0ce
      // 0ca: invokestatic dev/krypton/7R.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 0cd: athrow
      // 0ce: iload 17
      // 0d0: istore 13
      // 0d2: lload 2
      // 0d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43635 ]
      // 0d6: lcmp
      // 0d7: ifgt 0e2
      // 0da: aload 10
      // 0dc: ifnull 0ee
      // 0df: iinc 16 1
      // 0e2: goto 0e9
      // 0e5: invokestatic dev/krypton/7R.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 0e8: athrow
      // 0e9: aload 10
      // 0eb: ifnull 09e
      // 0ee: aload 0
      // 0ef: lload 2
      // 0f0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43636 ]
      // 0f3: lcmp
      // 0f4: ifge 114
      // 0f7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43637 ]
      // 0fa: lload 2
      // 0fb: invokedynamic h (Ljava/lang/Object;JJ)Ljava/util/LinkedHashMap; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: iload 13
      // 102: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43638 ]
      // 105: lload 2
      // 106: invokedynamic G (IJJ)Ljava/lang/Integer; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43639 ]
      // 10e: lload 2
      // 10f: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: checkcast dev/krypton/7F
      // 117: astore 14
      // 119: aload 14
      // 11b: aload 10
      // 11d: ifnonnull 148
      // 120: ifnull 131
      // 123: goto 12a
      // 126: invokestatic dev/krypton/7R.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 129: athrow
      // 12a: aload 14
      // 12c: areturn
      // 12d: invokestatic dev/krypton/7R.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 130: athrow
      // 131: new dev/krypton/7F
      // 134: dup
      // 135: aload 0
      // 136: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43640 ]
      // 139: lload 2
      // 13a: invokedynamic h (Ljava/lang/Object;JJ)Ljava/nio/ByteBuffer; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: lload 8
      // 141: dup2_x1
      // 142: pop2
      // 143: iload 13
      // 145: invokespecial dev/krypton/7F.<init> (JLjava/nio/ByteBuffer;I)V
      // 148: astore 15
      // 14a: aload 0
      // 14b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43641 ]
      // 14e: lload 2
      // 14f: invokedynamic h (Ljava/lang/Object;JJ)Ljava/util/LinkedHashMap; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: iload 13
      // 156: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43642 ]
      // 159: lload 2
      // 15a: invokedynamic G (IJJ)Ljava/lang/Integer; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15f: aload 15
      // 161: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43643 ]
      // 164: lload 2
      // 165: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16a: pop
      // 16b: aload 15
      // 16d: areturn
   }

   public void _/* $VF was: 4*/(Object[] param1) {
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
      // 00c: getstatic dev/krypton/7R.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43644 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43645 ]
      // 01b: land
      // 01c: lstore 4
      // 01e: pop2
      // 01f: invokestatic dev/krypton/14.0 ()Ljava/lang/String;
      // 022: astore 6
      // 024: bipush 0
      // 025: istore 7
      // 027: iload 7
      // 029: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43646 ]
      // 02c: lload 2
      // 02d: invokedynamic n (JJ)[I bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: arraylength
      // 033: bipush 1
      // 034: isub
      // 035: if_icmpge 132
      // 038: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43647 ]
      // 03b: lload 2
      // 03c: invokedynamic n (JJ)[I bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: iload 7
      // 043: iaload
      // 044: istore 8
      // 046: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43648 ]
      // 049: lload 2
      // 04a: lcmp
      // 04b: iflt 0b8
      // 04e: aload 0
      // 04f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43649 ]
      // 052: lload 2
      // 053: invokedynamic h (Ljava/lang/Object;JJ)Ljava/util/LinkedHashMap; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: iload 8
      // 05a: aload 6
      // 05c: ifnonnull 08e
      // 05f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43650 ]
      // 062: lload 2
      // 063: invokedynamic G (IJJ)Ljava/lang/Integer; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43651 ]
      // 06b: lload 2
      // 06c: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: ifeq 082
      // 074: goto 07b
      // 077: invokestatic dev/krypton/7R.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 07a: athrow
      // 07b: goto 12a
      // 07e: invokestatic dev/krypton/7R.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 081: athrow
      // 082: aload 0
      // 083: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43652 ]
      // 086: lload 2
      // 087: invokedynamic h (Ljava/lang/Object;JJ)Ljava/util/LinkedHashMap; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: iload 8
      // 08e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43653 ]
      // 091: lload 2
      // 092: invokedynamic G (IJJ)Ljava/lang/Integer; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: new dev/krypton/7F
      // 09a: dup
      // 09b: aload 0
      // 09c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43654 ]
      // 09f: lload 2
      // 0a0: invokedynamic h (Ljava/lang/Object;JJ)Ljava/nio/ByteBuffer; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: lload 4
      // 0a7: dup2_x1
      // 0a8: pop2
      // 0a9: iload 8
      // 0ab: invokespecial dev/krypton/7F.<init> (JLjava/nio/ByteBuffer;I)V
      // 0ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43655 ]
      // 0b1: lload 2
      // 0b2: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: pop
      // 0b8: goto 12a
      // 0bb: astore 9
      // 0bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43656 ]
      // 0c0: lload 2
      // 0c1: invokedynamic n (JJ)Ljava/io/PrintStream; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: new java/lang/StringBuilder
      // 0c9: dup
      // 0ca: invokespecial java/lang/StringBuilder.<init> ()V
      // 0cd: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5165 ]
      // 0d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43657 ]
      // 0d3: lload 2
      // 0d4: lxor
      // 0d5: invokedynamic d (IJ)Ljava/lang/String; bsm=dev/krypton/7R.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43658 ]
      // 0dd: lload 2
      // 0de: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: iload 8
      // 0e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43659 ]
      // 0e8: lload 2
      // 0e9: invokedynamic ï (Ljava/lang/Object;IJJ)Ljava/lang/StringBuilder; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5166 ]
      // 0f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43660 ]
      // 0f4: lload 2
      // 0f5: lxor
      // 0f6: invokedynamic d (IJ)Ljava/lang/String; bsm=dev/krypton/7R.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43661 ]
      // 0fe: lload 2
      // 0ff: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: aload 9
      // 106: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43662 ]
      // 109: lload 2
      // 10a: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43663 ]
      // 112: lload 2
      // 113: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43664 ]
      // 11b: lload 2
      // 11c: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43665 ]
      // 124: lload 2
      // 125: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: iinc 7 1
      // 12d: aload 6
      // 12f: ifnull 027
      // 132: return
   }

   @Override
   public void _/* $VF was: 6*/(Object[] var1) {
      long var4 = (Long)var1[1];
      d<"Å">(
         this,
         d<"G">(
            (double)Constants.cd<"c",2498>(),
            d<"G">((double)Constants.cd<"c",2499>(), (Double)var1[0], (long)Constants.cl<"c",43666>(), var4),
            (long)Constants.cl<"c",43667>(),
            var4
         ),
         (long)Constants.cl<"c",43668>(),
         var4
      );
   }

   @Override
   public void _/* $VF was: 0*/(Object[] param1) {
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
      // 0a: lstore 4
      // 0c: pop
      // 0d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43669 ]
      // 10: invokestatic dev/krypton/14.0 ()Ljava/lang/String;
      // 13: astore 6
      // 15: lload 4
      // 17: lcmp
      // 18: iflt 7c
      // 1b: aload 0
      // 1c: aload 6
      // 1e: ifnonnull 64
      // 21: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43670 ]
      // 24: lload 4
      // 26: invokedynamic h (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: ifeq 4f
      // 2e: goto 35
      // 31: invokestatic dev/krypton/7R.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 34: athrow
      // 35: new java/lang/IllegalStateException
      // 38: dup
      // 39: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5167 ]
      // 3c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43671 ]
      // 3f: lload 4
      // 41: lxor
      // 42: invokedynamic d (IJ)Ljava/lang/String; bsm=dev/krypton/7R.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 4a: athrow
      // 4b: invokestatic dev/krypton/7R.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 4e: athrow
      // 4f: aload 0
      // 50: aload 1
      // 51: bipush 0
      // 52: aaload
      // 53: checkcast java/lang/Double
      // 56: invokevirtual java/lang/Double.doubleValue ()D
      // 59: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43672 ]
      // 5c: lload 4
      // 5e: invokedynamic Å (Ljava/lang/Object;DJJ)V bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: aload 0
      // 64: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5168 ]
      // 67: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43673 ]
      // 6a: lload 4
      // 6c: lxor
      // 6d: invokedynamic n (IJ)I bsm=dev/krypton/7R.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43674 ]
      // 75: lload 4
      // 77: invokedynamic Å (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: return
   }

   @Override
   public double _/* $VF was: 2*/(Object[] param1) {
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
      // 04: checkcast java/lang/String
      // 07: astore 6
      // 09: dup
      // 0a: bipush 3
      // 0b: aaload
      // 0c: checkcast java/lang/Long
      // 0f: invokevirtual java/lang/Long.longValue ()J
      // 12: lstore 3
      // 13: dup
      // 14: bipush 2
      // 15: aaload
      // 16: checkcast java/lang/Boolean
      // 19: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1c: istore 2
      // 1d: pop
      // 1e: lload 3
      // 1f: dup2
      // 20: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43675 ]
      // 23: lxor
      // 24: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43676 ]
      // 27: land
      // 28: lstore 7
      // 2a: pop2
      // 2b: invokestatic dev/krypton/14.0 ()Ljava/lang/String;
      // 2e: astore 9
      // 30: bipush 0
      // 31: aload 6
      // 33: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43677 ]
      // 36: lload 3
      // 37: invokedynamic ï (Ljava/lang/Object;JJ)I bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: aload 1
      // 3d: bipush 1
      // 3e: aaload
      // 3f: checkcast java/lang/Integer
      // 42: invokevirtual java/lang/Integer.intValue ()I
      // 45: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43678 ]
      // 48: lload 3
      // 49: invokedynamic G (IIJJ)I bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43679 ]
      // 51: lload 3
      // 52: invokedynamic G (IIJJ)I bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: istore 10
      // 59: iload 10
      // 5b: aload 9
      // 5d: ifnonnull 6c
      // 60: ifle b3
      // 63: goto 6a
      // 66: invokestatic dev/krypton/7R.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 69: athrow
      // 6a: iload 10
      // 6c: aload 9
      // 6e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43680 ]
      // 71: lload 3
      // 72: lcmp
      // 73: ifle 7b
      // 76: ifnonnull ad
      // 79: aload 6
      // 7b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43681 ]
      // 7e: lload 3
      // 7f: invokedynamic ï (Ljava/lang/Object;JJ)I bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: if_icmpge b3
      // 87: goto 8e
      // 8a: invokestatic dev/krypton/7R.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 8d: athrow
      // 8e: aload 6
      // 90: iload 10
      // 92: bipush 1
      // 93: isub
      // 94: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43682 ]
      // 97: lload 3
      // 98: invokedynamic ï (Ljava/lang/Object;IJJ)C bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43683 ]
      // a0: lload 3
      // a1: invokedynamic G (CJJ)Z bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a6: goto ad
      // a9: invokestatic dev/krypton/7R.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // ac: athrow
      // ad: ifeq b3
      // b0: iinc 10 -1
      // b3: aload 0
      // b4: aload 6
      // b6: bipush 0
      // b7: iload 10
      // b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43684 ]
      // bc: lload 3
      // bd: invokedynamic ï (Ljava/lang/Object;IIJJ)Ljava/lang/String; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c2: lload 7
      // c4: iload 2
      // c5: aload 0
      // c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43685 ]
      // c9: lload 3
      // ca: invokedynamic h (Ljava/lang/Object;JJ)D bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cf: bipush 4
      // d0: anewarray 4
      // d3: dup_x2
      // d4: dup_x2
      // d5: pop
      // d6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // d9: bipush 3
      // da: swap
      // db: aastore
      // dc: dup_x1
      // dd: swap
      // de: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // e1: bipush 2
      // e2: swap
      // e3: aastore
      // e4: dup_x2
      // e5: dup_x2
      // e6: pop
      // e7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // ea: bipush 1
      // eb: swap
      // ec: aastore
      // ed: dup_x1
      // ee: swap
      // ef: bipush 0
      // f0: swap
      // f1: aastore
      // f2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43686 ]
      // f5: lload 3
      // f6: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // fb: dreturn
   }

   @Override
   public double _/* $VF was: 7*/(Object[] param1) {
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
      // 004: checkcast java/lang/Boolean
      // 007: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 00a: istore 7
      // 00c: dup
      // 00d: bipush 1
      // 00e: aaload
      // 00f: checkcast java/lang/Long
      // 012: invokevirtual java/lang/Long.longValue ()J
      // 015: lstore 5
      // 017: dup
      // 018: bipush 3
      // 019: aaload
      // 01a: checkcast java/lang/Double
      // 01d: invokevirtual java/lang/Double.doubleValue ()D
      // 020: dstore 3
      // 021: dup
      // 022: bipush 0
      // 023: aaload
      // 024: checkcast java/lang/String
      // 027: astore 2
      // 028: pop
      // 029: lload 5
      // 02b: dup2
      // 02c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43687 ]
      // 02f: lxor
      // 030: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43688 ]
      // 033: land
      // 034: lstore 8
      // 036: dup2
      // 037: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43689 ]
      // 03a: lxor
      // 03b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43690 ]
      // 03e: land
      // 03f: lstore 10
      // 041: dup2
      // 042: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43691 ]
      // 045: lxor
      // 046: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43692 ]
      // 049: land
      // 04a: lstore 12
      // 04c: dup2
      // 04d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43693 ]
      // 050: lxor
      // 051: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43694 ]
      // 054: land
      // 055: lstore 14
      // 057: pop2
      // 058: invokestatic dev/krypton/14.0 ()Ljava/lang/String;
      // 05b: astore 16
      // 05d: aload 2
      // 05e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43695 ]
      // 061: lload 5
      // 063: invokedynamic ï (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: aload 16
      // 06a: ifnonnull 08f
      // 06d: ifne 092
      // 070: goto 077
      // 073: invokestatic dev/krypton/7R.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 076: athrow
      // 077: dload 3
      // 078: aload 16
      // 07a: ifnonnull 095
      // 07d: goto 084
      // 080: invokestatic dev/krypton/7R.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 083: athrow
      // 084: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2500 ]
      // 087: dcmpg
      // 088: goto 08f
      // 08b: invokestatic dev/krypton/7R.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 08e: athrow
      // 08f: ifgt 096
      // 092: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2501 ]
      // 095: dreturn
      // 096: aload 2
      // 097: lload 8
      // 099: bipush 2
      // 09a: anewarray 4
      // 09d: dup_x2
      // 09e: dup_x2
      // 09f: pop
      // 0a0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a3: bipush 1
      // 0a4: swap
      // 0a5: aastore
      // 0a6: dup_x1
      // 0a7: swap
      // 0a8: bipush 0
      // 0a9: swap
      // 0aa: aastore
      // 0ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43696 ]
      // 0ae: lload 5
      // 0b0: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: astore 17
      // 0b7: aload 0
      // 0b8: lload 10
      // 0ba: dload 3
      // 0bb: bipush 2
      // 0bc: anewarray 4
      // 0bf: dup_x2
      // 0c0: dup_x2
      // 0c1: pop
      // 0c2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0c5: bipush 1
      // 0c6: swap
      // 0c7: aastore
      // 0c8: dup_x2
      // 0c9: dup_x2
      // 0ca: pop
      // 0cb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ce: bipush 0
      // 0cf: swap
      // 0d0: aastore
      // 0d1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43697 ]
      // 0d4: lload 5
      // 0d6: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/7F; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: astore 18
      // 0dd: aload 18
      // 0df: lload 14
      // 0e1: aload 17
      // 0e3: bipush 2
      // 0e4: anewarray 4
      // 0e7: dup_x1
      // 0e8: swap
      // 0e9: bipush 1
      // 0ea: swap
      // 0eb: aastore
      // 0ec: dup_x2
      // 0ed: dup_x2
      // 0ee: pop
      // 0ef: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f2: bipush 0
      // 0f3: swap
      // 0f4: aastore
      // 0f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43698 ]
      // 0f8: lload 5
      // 0fa: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2502 ]
      // 102: dload 3
      // 103: lload 5
      // 105: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43699 ]
      // 108: lcmp
      // 109: ifgt 138
      // 10c: dmul
      // 10d: aload 16
      // 10f: ifnonnull 15b
      // 112: aload 18
      // 114: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43700 ]
      // 117: lload 5
      // 119: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/2D; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: lload 12
      // 120: bipush 1
      // 121: anewarray 4
      // 124: dup_x2
      // 125: dup_x2
      // 126: pop
      // 127: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 12a: bipush 0
      // 12b: swap
      // 12c: aastore
      // 12d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43701 ]
      // 130: lload 5
      // 132: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: i2d
      // 138: ddiv
      // 139: dmul
      // 13a: iload 7
      // 13c: ifeq 15e
      // 13f: goto 146
      // 142: invokestatic dev/krypton/7R.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 145: athrow
      // 146: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2503 ]
      // 149: dload 3
      // 14a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43702 ]
      // 14d: lload 5
      // 14f: invokedynamic G (DDJJ)D bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: goto 15b
      // 157: invokestatic dev/krypton/7R.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 15a: athrow
      // 15b: goto 161
      // 15e: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2504 ]
      // 161: dadd
      // 162: dreturn
   }

   @Override
   public double _/* $VF was: 1*/(Object[] var1) {
      boolean var3 = (Boolean)var1[2];
      int var2 = (Integer)var1[0];
      int var5 = (Integer)var1[1];
      int var4 = (Integer)var1[3];
      long var6 = (long)var2 << 48 | (long)var5 << 32 >>> 16 | (long)var4 << 48 >>> 48;
      long var8 = (var6 ^ (long)Constants.cl<"c",43703>()) & (long)Constants.cl<"c",43704>();
      double var10002 = d<"h">(this, (long)Constants.cl<"c",43705>(), var6);
      Object[] var10005 = new Object[]{null, null, var8};
      var10005[1] = var10002;
      var10005[0] = var3;
      return d<"ï">(this, var10005, (long)Constants.cl<"c",43706>(), var6);
   }

   @Override
   public double _/* $VF was: 8*/(Object[] var1) {
      double var2 = (Double)var1[0];
      long var4 = (Long)var1[1];
      long var6 = (var4 ^ (long)Constants.cl<"c",43707>()) & (long)Constants.cl<"c",43708>();
      long var8 = (var4 ^ (long)Constants.cl<"c",43709>()) & (long)Constants.cl<"c",43710>();
      long var10 = (var4 ^ (long)Constants.cl<"c",43711>()) & (long)Constants.cl<"c",43712>();
      Object[] var10004 = new Object[]{null, var2};
      var10004[0] = var6;
      7F var12 = d<"ï">(this, var10004, (long)Constants.cl<"c",43713>(), var4);
      return d<"ï">(d<"h">(var12, (long)Constants.cl<"c",43714>(), var4), new Object[]{var10}, (long)Constants.cl<"c",43715>(), var4)
         * (
            (double)Constants.cd<"c",2505>()
               * var2
               / d<"ï">(d<"h">(var12, (long)Constants.cl<"c",43716>(), var4), new Object[]{var8}, (long)Constants.cl<"c",43717>(), var4)
         );
   }

   @Override
   public double _/* $VF was: 9*/(Object[] var1) {
      String var4 = (String)var1[1];
      double var2 = (Double)var1[2];
      long var5 = (Long)var1[0];
      long var7 = (var5 ^ (long)Constants.cl<"c",43718>()) & (long)Constants.cl<"c",43719>();
      long var9 = (var5 ^ (long)Constants.cl<"c",43720>()) & (long)Constants.cl<"c",43721>();
      long var11 = (var5 ^ (long)Constants.cl<"c",43722>()) & (long)Constants.cl<"c",43723>();
      long var13 = (var5 ^ (long)Constants.cl<"c",43724>()) & (long)Constants.cl<"c",43725>();
      Object[] var10004 = new Object[]{null, var2};
      var10004[0] = var9;
      7F var15 = d<"ï">(this, var10004, (long)Constants.cl<"c",43726>(), var5);
      return d<"ï">(
            d<"h">(var15, (long)Constants.cl<"c",43727>(), var5),
            new Object[]{d<"G">(new Object[]{var4, var7}, (long)Constants.cl<"c",43728>(), var5), var11},
            (long)Constants.cl<"c",43729>(),
            var5
         )
         * (
            (double)Constants.cd<"c",2506>()
               * var2
               / d<"ï">(d<"h">(var15, (long)Constants.cl<"c",43730>(), var5), new Object[]{var13}, (long)Constants.cl<"c",43731>(), var5)
         );
   }

   @Override
   public double _/* $VF was: 4*/(Object[] param1) {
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
      // 04: checkcast java/lang/Boolean
      // 07: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0a: istore 6
      // 0c: dup
      // 0d: bipush 2
      // 0e: aaload
      // 0f: checkcast java/lang/Long
      // 12: invokevirtual java/lang/Long.longValue ()J
      // 15: lstore 4
      // 17: dup
      // 18: bipush 1
      // 19: aaload
      // 1a: checkcast java/lang/Double
      // 1d: invokevirtual java/lang/Double.doubleValue ()D
      // 20: dstore 2
      // 21: pop
      // 22: invokestatic dev/krypton/14.0 ()Ljava/lang/String;
      // 25: astore 7
      // 27: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2507 ]
      // 2a: lload 4
      // 2c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43732 ]
      // 2f: lcmp
      // 30: ifgt 3a
      // 33: dload 2
      // 34: aload 7
      // 36: ifnonnull 5b
      // 39: dmul
      // 3a: iload 6
      // 3c: ifeq 5e
      // 3f: goto 46
      // 42: invokestatic dev/krypton/7R.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 45: athrow
      // 46: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2508 ]
      // 49: dload 2
      // 4a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43733 ]
      // 4d: lload 4
      // 4f: invokedynamic G (DDJJ)D bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: goto 5b
      // 57: invokestatic dev/krypton/7R.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 5a: athrow
      // 5b: goto 61
      // 5e: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2509 ]
      // 61: dadd
      // 62: dreturn
   }

   @Override
   public double _S/* $VF was: 4S*/(Object[] var1) {
      double var2 = (Double)var1[1];
      double var4 = (Double)var1[2];
      String var9 = (String)var1[0];
      boolean var8 = (Boolean)var1[5];
      long var6 = (Long)var1[3];
      2l var10 = (2l)var1[4];
      long var11 = (var6 ^ (long)Constants.cl<"c",43734>()) & (long)Constants.cl<"c",43735>();
      Object[] var10009 = new Object[]{null, null, null, null, null, null, d<"h">(this, (long)Constants.cl<"c",43736>(), var6)};
      var10009[5] = var11;
      var10009[4] = var8;
      var10009[3] = var10;
      var10009[2] = var4;
      var10009[1] = var2;
      var10009[0] = var9;
      return d<"ï">(this, var10009, (long)Constants.cl<"c",43737>(), var6);
   }

   @Override
   public double _Y/* $VF was: 9Y*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 6
      // 004: aaload
      // 005: checkcast java/lang/Double
      // 008: invokevirtual java/lang/Double.doubleValue ()D
      // 00b: dstore 11
      // 00d: dup
      // 00e: bipush 5
      // 00f: aaload
      // 010: checkcast java/lang/Long
      // 013: invokevirtual java/lang/Long.longValue ()J
      // 016: lstore 9
      // 018: dup
      // 019: bipush 2
      // 01a: aaload
      // 01b: checkcast java/lang/Double
      // 01e: invokevirtual java/lang/Double.doubleValue ()D
      // 021: dstore 6
      // 023: dup
      // 024: bipush 1
      // 025: aaload
      // 026: checkcast java/lang/Double
      // 029: invokevirtual java/lang/Double.doubleValue ()D
      // 02c: dstore 4
      // 02e: dup
      // 02f: bipush 3
      // 030: aaload
      // 031: checkcast dev/krypton/2l
      // 034: astore 3
      // 035: dup
      // 036: bipush 0
      // 037: aaload
      // 038: checkcast java/lang/String
      // 03b: astore 8
      // 03d: dup
      // 03e: bipush 4
      // 03f: aaload
      // 040: checkcast java/lang/Boolean
      // 043: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 046: istore 2
      // 047: pop
      // 048: lload 9
      // 04a: dup2
      // 04b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43738 ]
      // 04e: lxor
      // 04f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43739 ]
      // 052: land
      // 053: lstore 13
      // 055: dup2
      // 056: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43740 ]
      // 059: lxor
      // 05a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43741 ]
      // 05d: land
      // 05e: lstore 15
      // 060: dup2
      // 061: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43742 ]
      // 064: lxor
      // 065: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43743 ]
      // 068: land
      // 069: lstore 17
      // 06b: dup2
      // 06c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43744 ]
      // 06f: lxor
      // 070: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43745 ]
      // 073: land
      // 074: lstore 19
      // 076: dup2
      // 077: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43746 ]
      // 07a: lxor
      // 07b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43747 ]
      // 07e: land
      // 07f: lstore 21
      // 081: dup2
      // 082: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43748 ]
      // 085: lxor
      // 086: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43749 ]
      // 089: land
      // 08a: lstore 23
      // 08c: dup2
      // 08d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43750 ]
      // 090: lxor
      // 091: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43751 ]
      // 094: land
      // 095: lstore 25
      // 097: dup2
      // 098: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43752 ]
      // 09b: lxor
      // 09c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43753 ]
      // 09f: land
      // 0a0: lstore 27
      // 0a2: pop2
      // 0a3: invokestatic dev/krypton/14.0 ()Ljava/lang/String;
      // 0a6: astore 29
      // 0a8: aload 8
      // 0aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43754 ]
      // 0ad: lload 9
      // 0af: invokedynamic ï (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: aload 29
      // 0b6: ifnonnull 0dc
      // 0b9: ifne 109
      // 0bc: goto 0c3
      // 0bf: invokestatic dev/krypton/7R.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 0c2: athrow
      // 0c3: dload 11
      // 0c5: aload 29
      // 0c7: ifnonnull 10b
      // 0ca: goto 0d1
      // 0cd: invokestatic dev/krypton/7R.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 0d0: athrow
      // 0d1: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2510 ]
      // 0d4: dcmpg
      // 0d5: goto 0dc
      // 0d8: invokestatic dev/krypton/7R.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 0db: athrow
      // 0dc: ifle 109
      // 0df: aload 3
      // 0e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43755 ]
      // 0e3: lload 9
      // 0e5: invokedynamic h (Ljava/lang/Object;JJ)I bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: lload 9
      // 0ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43756 ]
      // 0ef: lcmp
      // 0f0: ifge 117
      // 0f3: aload 29
      // 0f5: ifnonnull 117
      // 0f8: goto 0ff
      // 0fb: invokestatic dev/krypton/7R.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 0fe: athrow
      // 0ff: ifgt 10c
      // 102: goto 109
      // 105: invokestatic dev/krypton/7R.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 108: athrow
      // 109: dload 4
      // 10b: dreturn
      // 10c: aload 0
      // 10d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43757 ]
      // 110: lload 9
      // 112: invokedynamic h (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: aload 29
      // 119: ifnonnull 127
      // 11c: ifne 12a
      // 11f: goto 126
      // 122: invokestatic dev/krypton/7R.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 125: athrow
      // 126: bipush 1
      // 127: goto 12b
      // 12a: bipush 0
      // 12b: istore 30
      // 12d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43758 ]
      // 130: lload 9
      // 132: lcmp
      // 133: iflt 155
      // 136: iload 30
      // 138: ifeq 15c
      // 13b: aload 0
      // 13c: lload 15
      // 13e: bipush 1
      // 13f: anewarray 4
      // 142: dup_x2
      // 143: dup_x2
      // 144: pop
      // 145: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 148: bipush 0
      // 149: swap
      // 14a: aastore
      // 14b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43759 ]
      // 14e: lload 9
      // 150: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: goto 15c
      // 158: invokestatic dev/krypton/7R.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 15b: athrow
      // 15c: aload 0
      // 15d: lload 21
      // 15f: dload 11
      // 161: bipush 2
      // 162: anewarray 4
      // 165: dup_x2
      // 166: dup_x2
      // 167: pop
      // 168: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 16b: bipush 1
      // 16c: swap
      // 16d: aastore
      // 16e: dup_x2
      // 16f: dup_x2
      // 170: pop
      // 171: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 174: bipush 0
      // 175: swap
      // 176: aastore
      // 177: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43760 ]
      // 17a: lload 9
      // 17c: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/7F; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: astore 31
      // 183: aload 29
      // 185: lload 9
      // 187: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43761 ]
      // 18a: lcmp
      // 18b: ifgt 237
      // 18e: ifnonnull 217
      // 191: aload 31
      // 193: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43762 ]
      // 196: lload 9
      // 198: lcmp
      // 199: iflt 1f8
      // 19c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43763 ]
      // 19f: lload 9
      // 1a1: invokedynamic h (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: ifne 1f6
      // 1a9: goto 1b0
      // 1ac: invokestatic dev/krypton/7R.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 1af: athrow
      // 1b0: aload 31
      // 1b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43764 ]
      // 1b5: lload 9
      // 1b7: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bc: lload 23
      // 1be: bipush 1
      // 1bf: anewarray 4
      // 1c2: dup_x2
      // 1c3: dup_x2
      // 1c4: pop
      // 1c5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1c8: bipush 0
      // 1c9: swap
      // 1ca: aastore
      // 1cb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43765 ]
      // 1ce: lload 9
      // 1d0: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d5: aload 31
      // 1d7: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5169 ]
      // 1da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43766 ]
      // 1dd: lload 9
      // 1df: lxor
      // 1e0: invokedynamic n (IJ)I bsm=dev/krypton/7R.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43767 ]
      // 1e8: lload 9
      // 1ea: invokedynamic Å (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ef: goto 1f6
      // 1f2: invokestatic dev/krypton/7R.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 1f5: athrow
      // 1f6: aload 31
      // 1f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43768 ]
      // 1fb: lload 9
      // 1fd: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 202: aload 0
      // 203: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43769 ]
      // 206: lload 9
      // 208: invokedynamic h (Ljava/lang/Object;JJ)D bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43770 ]
      // 210: lload 9
      // 212: invokedynamic Å (Ljava/lang/Object;DJJ)V bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 217: aload 8
      // 219: lload 13
      // 21b: bipush 2
      // 21c: anewarray 4
      // 21f: dup_x2
      // 220: dup_x2
      // 221: pop
      // 222: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 225: bipush 1
      // 226: swap
      // 227: aastore
      // 228: dup_x1
      // 229: swap
      // 22a: bipush 0
      // 22b: swap
      // 22c: aastore
      // 22d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43771 ]
      // 230: lload 9
      // 232: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 237: astore 32
      // 239: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2511 ]
      // 23c: dload 11
      // 23e: dmul
      // 23f: aload 31
      // 241: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43772 ]
      // 244: lload 9
      // 246: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/2D; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24b: lload 25
      // 24d: bipush 1
      // 24e: anewarray 4
      // 251: dup_x2
      // 252: dup_x2
      // 253: pop
      // 254: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 257: bipush 0
      // 258: swap
      // 259: aastore
      // 25a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43773 ]
      // 25d: lload 9
      // 25f: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 264: i2d
      // 265: ddiv
      // 266: dstore 33
      // 268: iload 2
      // 269: ifeq 341
      // 26c: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2512 ]
      // 26f: dload 11
      // 271: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43774 ]
      // 274: lload 9
      // 276: invokedynamic G (DDJJ)D bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27b: dstore 35
      // 27d: aload 31
      // 27f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43775 ]
      // 282: lload 9
      // 284: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/2D; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 289: aload 31
      // 28b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43776 ]
      // 28e: lload 9
      // 290: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 295: lload 19
      // 297: aload 32
      // 299: dload 4
      // 29b: dload 35
      // 29d: dadd
      // 29e: dload 6
      // 2a0: dload 35
      // 2a2: dadd
      // 2a3: aload 0
      // 2a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43777 ]
      // 2a7: lload 9
      // 2a9: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ae: lload 17
      // 2b0: bipush 0
      // 2b1: bipush 0
      // 2b2: bipush 0
      // 2b3: aload 3
      // 2b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43778 ]
      // 2b7: lload 9
      // 2b9: invokedynamic h (Ljava/lang/Object;JJ)I bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2be: i2d
      // 2bf: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2513 ]
      // 2c2: dmul
      // 2c3: d2i
      // 2c4: bipush 5
      // 2c5: anewarray 4
      // 2c8: dup_x1
      // 2c9: swap
      // 2ca: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2cd: bipush 4
      // 2ce: swap
      // 2cf: aastore
      // 2d0: dup_x1
      // 2d1: swap
      // 2d2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2d5: bipush 3
      // 2d6: swap
      // 2d7: aastore
      // 2d8: dup_x1
      // 2d9: swap
      // 2da: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2dd: bipush 2
      // 2de: swap
      // 2df: aastore
      // 2e0: dup_x1
      // 2e1: swap
      // 2e2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2e5: bipush 1
      // 2e6: swap
      // 2e7: aastore
      // 2e8: dup_x2
      // 2e9: dup_x2
      // 2ea: pop
      // 2eb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2ee: bipush 0
      // 2ef: swap
      // 2f0: aastore
      // 2f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43779 ]
      // 2f4: lload 9
      // 2f6: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fb: dload 33
      // 2fd: bipush 7
      // 2ff: anewarray 4
      // 302: dup_x2
      // 303: dup_x2
      // 304: pop
      // 305: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 308: bipush 6
      // 30a: swap
      // 30b: aastore
      // 30c: dup_x1
      // 30d: swap
      // 30e: bipush 5
      // 30f: swap
      // 310: aastore
      // 311: dup_x2
      // 312: dup_x2
      // 313: pop
      // 314: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 317: bipush 4
      // 318: swap
      // 319: aastore
      // 31a: dup_x2
      // 31b: dup_x2
      // 31c: pop
      // 31d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 320: bipush 3
      // 321: swap
      // 322: aastore
      // 323: dup_x1
      // 324: swap
      // 325: bipush 2
      // 326: swap
      // 327: aastore
      // 328: dup_x2
      // 329: dup_x2
      // 32a: pop
      // 32b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 32e: bipush 1
      // 32f: swap
      // 330: aastore
      // 331: dup_x1
      // 332: swap
      // 333: bipush 0
      // 334: swap
      // 335: aastore
      // 336: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43780 ]
      // 339: lload 9
      // 33b: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 340: pop2
      // 341: aload 31
      // 343: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43781 ]
      // 346: lload 9
      // 348: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/2D; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34d: aload 31
      // 34f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43782 ]
      // 352: lload 9
      // 354: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 359: lload 19
      // 35b: aload 32
      // 35d: dload 4
      // 35f: dload 6
      // 361: aload 3
      // 362: dload 33
      // 364: bipush 7
      // 366: anewarray 4
      // 369: dup_x2
      // 36a: dup_x2
      // 36b: pop
      // 36c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 36f: bipush 6
      // 371: swap
      // 372: aastore
      // 373: dup_x1
      // 374: swap
      // 375: bipush 5
      // 376: swap
      // 377: aastore
      // 378: dup_x2
      // 379: dup_x2
      // 37a: pop
      // 37b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 37e: bipush 4
      // 37f: swap
      // 380: aastore
      // 381: dup_x2
      // 382: dup_x2
      // 383: pop
      // 384: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 387: bipush 3
      // 388: swap
      // 389: aastore
      // 38a: dup_x1
      // 38b: swap
      // 38c: bipush 2
      // 38d: swap
      // 38e: aastore
      // 38f: dup_x2
      // 390: dup_x2
      // 391: pop
      // 392: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 395: bipush 1
      // 396: swap
      // 397: aastore
      // 398: dup_x1
      // 399: swap
      // 39a: bipush 0
      // 39b: swap
      // 39c: aastore
      // 39d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43783 ]
      // 3a0: lload 9
      // 3a2: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a7: dstore 35
      // 3a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43784 ]
      // 3ac: lload 9
      // 3ae: lcmp
      // 3af: ifle 3d1
      // 3b2: iload 30
      // 3b4: ifeq 3d8
      // 3b7: aload 0
      // 3b8: lload 27
      // 3ba: bipush 1
      // 3bb: anewarray 4
      // 3be: dup_x2
      // 3bf: dup_x2
      // 3c0: pop
      // 3c1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3c4: bipush 0
      // 3c5: swap
      // 3c6: aastore
      // 3c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43785 ]
      // 3ca: lload 9
      // 3cc: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d1: goto 3d8
      // 3d4: invokestatic dev/krypton/7R.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 3d7: athrow
      // 3d8: dload 35
      // 3da: dreturn
      // 3db: astore 37
      // 3dd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43786 ]
      // 3e0: lload 9
      // 3e2: lcmp
      // 3e3: ifle 405
      // 3e6: iload 30
      // 3e8: ifeq 40c
      // 3eb: aload 0
      // 3ec: lload 27
      // 3ee: bipush 1
      // 3ef: anewarray 4
      // 3f2: dup_x2
      // 3f3: dup_x2
      // 3f4: pop
      // 3f5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3f8: bipush 0
      // 3f9: swap
      // 3fa: aastore
      // 3fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43787 ]
      // 3fe: lload 9
      // 400: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 405: goto 40c
      // 408: invokestatic dev/krypton/7R.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 40b: athrow
      // 40c: aload 37
      // 40e: athrow
   }

   @Override
   public boolean _/* $VF was: 1*/(Object[] var1) {
      long var2 = (Long)var1[0];
      return d<"h">(this, (long)Constants.cl<"c",43788>(), var2);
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
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: pop
      // 00c: getstatic dev/krypton/7R.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43789 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43790 ]
      // 01b: land
      // 01c: lstore 4
      // 01e: dup2
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43791 ]
      // 022: lxor
      // 023: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43792 ]
      // 026: land
      // 027: lstore 6
      // 029: dup2
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43793 ]
      // 02d: lxor
      // 02e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43794 ]
      // 031: land
      // 032: lstore 8
      // 034: dup2
      // 035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43795 ]
      // 038: lxor
      // 039: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43796 ]
      // 03c: land
      // 03d: lstore 10
      // 03f: dup2
      // 040: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43797 ]
      // 043: lxor
      // 044: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43798 ]
      // 047: land
      // 048: lstore 12
      // 04a: dup2
      // 04b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43799 ]
      // 04e: lxor
      // 04f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43800 ]
      // 052: land
      // 053: lstore 14
      // 055: dup2
      // 056: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43801 ]
      // 059: lxor
      // 05a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43802 ]
      // 05d: land
      // 05e: lstore 16
      // 060: pop2
      // 061: invokestatic dev/krypton/14.0 ()Ljava/lang/String;
      // 064: astore 18
      // 066: aload 0
      // 067: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43803 ]
      // 06a: lload 2
      // 06b: invokedynamic h (Ljava/lang/Object;JJ)Ljava/util/LinkedHashMap; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43804 ]
      // 073: lload 2
      // 074: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/util/Collection; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43805 ]
      // 07c: lload 2
      // 07d: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: astore 19
      // 084: aload 19
      // 086: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43806 ]
      // 089: lload 2
      // 08a: invokedynamic ï (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: ifeq 24a
      // 092: aload 19
      // 094: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43807 ]
      // 097: lload 2
      // 098: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: checkcast dev/krypton/7F
      // 0a0: astore 20
      // 0a2: aload 18
      // 0a4: ifnonnull 225
      // 0a7: aload 20
      // 0a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43808 ]
      // 0ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43809 ]
      // 0af: lload 2
      // 0b0: lcmp
      // 0b1: ifle 0d0
      // 0b4: lload 2
      // 0b5: invokedynamic h (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: ifne 0cb
      // 0bd: goto 0c4
      // 0c0: invokestatic dev/krypton/7R.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 0c3: athrow
      // 0c4: goto 084
      // 0c7: invokestatic dev/krypton/7R.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 0ca: athrow
      // 0cb: aload 20
      // 0cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43810 ]
      // 0d0: lload 2
      // 0d1: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: lload 14
      // 0d8: bipush 1
      // 0d9: anewarray 4
      // 0dc: dup_x2
      // 0dd: dup_x2
      // 0de: pop
      // 0df: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e2: bipush 0
      // 0e3: swap
      // 0e4: aastore
      // 0e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43811 ]
      // 0e8: lload 2
      // 0e9: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: lload 16
      // 0f0: bipush 1
      // 0f1: anewarray 4
      // 0f4: dup_x2
      // 0f5: dup_x2
      // 0f6: pop
      // 0f7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0fa: bipush 0
      // 0fb: swap
      // 0fc: aastore
      // 0fd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43812 ]
      // 100: lload 2
      // 101: invokedynamic G (Ljava/lang/Object;JJ)Ldev/krypton/4k; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43813 ]
      // 109: lload 2
      // 10a: invokedynamic G (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43814 ]
      // 112: lload 2
      // 113: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_276; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: lload 10
      // 11a: dup2_x1
      // 11b: pop2
      // 11c: bipush 2
      // 11d: anewarray 4
      // 120: dup_x1
      // 121: swap
      // 122: bipush 1
      // 123: swap
      // 124: aastore
      // 125: dup_x2
      // 126: dup_x2
      // 127: pop
      // 128: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 12b: bipush 0
      // 12c: swap
      // 12d: aastore
      // 12e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43815 ]
      // 131: lload 2
      // 132: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/4k; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: lload 4
      // 139: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43816 ]
      // 13c: lload 2
      // 13d: invokedynamic n (JJ)Lcom/mojang/blaze3d/pipeline/RenderPipeline; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: bipush 2
      // 143: anewarray 4
      // 146: dup_x1
      // 147: swap
      // 148: bipush 1
      // 149: swap
      // 14a: aastore
      // 14b: dup_x2
      // 14c: dup_x2
      // 14d: pop
      // 14e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 151: bipush 0
      // 152: swap
      // 153: aastore
      // 154: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43817 ]
      // 157: lload 2
      // 158: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/4k; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: aload 20
      // 15f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43818 ]
      // 162: lload 2
      // 163: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168: lload 12
      // 16a: dup2_x1
      // 16b: pop2
      // 16c: bipush 2
      // 16d: anewarray 4
      // 170: dup_x1
      // 171: swap
      // 172: bipush 1
      // 173: swap
      // 174: aastore
      // 175: dup_x2
      // 176: dup_x2
      // 177: pop
      // 178: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 17b: bipush 0
      // 17c: swap
      // 17d: aastore
      // 17e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43819 ]
      // 181: lload 2
      // 182: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/4k; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: lload 8
      // 189: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5170 ]
      // 18c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43820 ]
      // 18f: lload 2
      // 190: lxor
      // 191: invokedynamic d (IJ)Ljava/lang/String; bsm=dev/krypton/7R.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 196: aload 20
      // 198: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43821 ]
      // 19b: lload 2
      // 19c: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/2D; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43822 ]
      // 1a4: lload 2
      // 1a5: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/1S; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43823 ]
      // 1ad: lload 2
      // 1ae: invokedynamic ï (Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/textures/GpuTextureView; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b3: aload 20
      // 1b5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43824 ]
      // 1b8: lload 2
      // 1b9: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/2D; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43825 ]
      // 1c1: lload 2
      // 1c2: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/1S; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43826 ]
      // 1ca: lload 2
      // 1cb: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_12137; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d0: bipush 4
      // 1d1: anewarray 4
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
      // 1de: dup_x1
      // 1df: swap
      // 1e0: bipush 1
      // 1e1: swap
      // 1e2: aastore
      // 1e3: dup_x2
      // 1e4: dup_x2
      // 1e5: pop
      // 1e6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1e9: bipush 0
      // 1ea: swap
      // 1eb: aastore
      // 1ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43827 ]
      // 1ef: lload 2
      // 1f0: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/4k; bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f5: lload 6
      // 1f7: bipush 1
      // 1f8: anewarray 4
      // 1fb: dup_x2
      // 1fc: dup_x2
      // 1fd: pop
      // 1fe: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 201: bipush 0
      // 202: swap
      // 203: aastore
      // 204: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43828 ]
      // 207: lload 2
      // 208: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20d: aload 20
      // 20f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5171 ]
      // 212: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43829 ]
      // 215: lload 2
      // 216: lxor
      // 217: invokedynamic n (IJ)I bsm=dev/krypton/7R.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43830 ]
      // 21f: lload 2
      // 220: invokedynamic Å (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 225: goto 245
      // 228: astore 21
      // 22a: aload 20
      // 22c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5172 ]
      // 22f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43831 ]
      // 232: lload 2
      // 233: lxor
      // 234: invokedynamic n (IJ)I bsm=dev/krypton/7R.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 239: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43832 ]
      // 23c: lload 2
      // 23d: invokedynamic Å (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 242: aload 21
      // 244: athrow
      // 245: aload 18
      // 247: ifnull 084
      // 24a: return
   }

   @Override
   public void _/* $VF was: 5*/(Object[] param1) {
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
      // 0e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43833 ]
      // 11: lxor
      // 12: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43834 ]
      // 15: land
      // 16: lstore 4
      // 18: pop2
      // 19: invokestatic dev/krypton/14.0 ()Ljava/lang/String;
      // 1c: astore 6
      // 1e: aload 0
      // 1f: aload 6
      // 21: ifnonnull 89
      // 24: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43835 ]
      // 27: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43836 ]
      // 2a: lload 2
      // 2b: lcmp
      // 2c: ifle 5b
      // 2f: lload 2
      // 30: invokedynamic h (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: ifne 58
      // 38: goto 3f
      // 3b: invokestatic dev/krypton/7R.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 3e: athrow
      // 3f: new java/lang/IllegalStateException
      // 42: dup
      // 43: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5173 ]
      // 46: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43837 ]
      // 49: lload 2
      // 4a: lxor
      // 4b: invokedynamic d (IJ)Ljava/lang/String; bsm=dev/krypton/7R.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 53: athrow
      // 54: invokestatic dev/krypton/7R.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 57: athrow
      // 58: aload 0
      // 59: lload 4
      // 5b: bipush 1
      // 5c: anewarray 4
      // 5f: dup_x2
      // 60: dup_x2
      // 61: pop
      // 62: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 65: bipush 0
      // 66: swap
      // 67: aastore
      // 68: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43838 ]
      // 6b: lload 2
      // 6c: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: aload 0
      // 72: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5174 ]
      // 75: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43839 ]
      // 78: lload 2
      // 79: lxor
      // 7a: invokedynamic n (IJ)I bsm=dev/krypton/7R.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43840 ]
      // 82: lload 2
      // 83: invokedynamic Å (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: aload 0
      // 89: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2514 ]
      // 8c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43841 ]
      // 8f: lload 2
      // 90: invokedynamic Å (Ljava/lang/Object;DJJ)V bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 95: goto c1
      // 98: astore 7
      // 9a: aload 0
      // 9b: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5175 ]
      // 9e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43842 ]
      // a1: lload 2
      // a2: lxor
      // a3: invokedynamic n (IJ)I bsm=dev/krypton/7R.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43843 ]
      // ab: lload 2
      // ac: invokedynamic Å (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b1: aload 0
      // b2: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2515 ]
      // b5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43844 ]
      // b8: lload 2
      // b9: invokedynamic Å (Ljava/lang/Object;DJJ)V bsm=dev/krypton/7R.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // be: aload 7
      // c0: athrow
      // c1: return
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   // $VF: Irreducible bytecode was duplicated to produce valid code
   public void _/* $VF was: 1*/(long var1) {
      var1 = a ^ var1;
      String var3 = 14.0();
      Iterator var4 = d<"ï">(
         d<"ï">(d<"h">(this, (long)Constants.cl<"c",43845>(), var1), (long)Constants.cl<"c",43846>(), var1), (long)Constants.cl<"c",43847>(), var1
      );

      label40:
      while (d<"ï">(var4, (long)Constants.cl<"c",43848>(), var1)) {
         7F var5 = (7F)d<"ï">(var4, (long)Constants.cl<"c",43849>(), var1);
         if (var1 >= (long)Constants.cl<"c",43850>()) {
            try {
               if (var3 == null) {
                  continue;
               }
            } catch (IllegalArgumentException var8) {
               throw a(var8);
            }

            if (var1 <= (long)Constants.cl<"c",43854>()) {
               break;
            }
         }

         do {
            try {
               if (var3 != null) {
                  return;
               }

               d<"ï">(d<"h">(d<"h">(var5, (long)Constants.cl<"c",43851>(), var1), (long)Constants.cl<"c",43852>(), var1), (long)Constants.cl<"c",43853>(), var1);
            } catch (IllegalArgumentException var7) {
               throw a(var7);
            }

            try {
               if (var3 == null) {
                  continue label40;
               }
            } catch (IllegalArgumentException var6) {
               throw a(var6);
            }
         } while (var1 > (long)Constants.cl<"c",43854>());
         break;
      }

      d<"ï">(d<"h">(this, (long)Constants.cl<"c",43855>(), var1), (long)Constants.cl<"c",43856>(), var1);
      d<"Å">(this, (boolean)b<"n">((int)Constants.ci<"c",5176>(), (long)Constants.cl<"c",43857>() ^ var1), (long)Constants.cl<"c",43858>(), var1);
   }

   static {
      long var20 = a ^ 123050994444775L;
      b();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[6];
      int var16 = 0;
      String var15 = "\u00906Ñ·üB<\u001d\u001b \u008f¥\u0087\u0096¶Ñ\u007f:Júñ\nõùé©Düd\u0083¢nï@À\u0097\u0099^Ó¶\u0018\u0080ÀU(Bä*9Ðªtµ\u0092\u001b,JZm;Ínå\u001cn\u0010O(ç´\u009e¾\u00986CG\u008eQß{mÞ(\u0093$õ%§Tååc(¾húg\u0000³p\u0089öÙÈ\u0005ã\u001dA \u0088¼Ññ\u000f¹²PÄ\u0091ÝÚ\u009cS";
      int var17 = "\u00906Ñ·üB<\u001d\u001b \u008f¥\u0087\u0096¶Ñ\u007f:Júñ\nõùé©Düd\u0083¢nï@À\u0097\u0099^Ó¶\u0018\u0080ÀU(Bä*9Ðªtµ\u0092\u001b,JZm;Ínå\u001cn\u0010O(ç´\u009e¾\u00986CG\u008eQß{mÞ(\u0093$õ%§Tååc(¾húg\u0000³p\u0089öÙÈ\u0005ã\u001dA \u0088¼Ññ\u000f¹²PÄ\u0091ÝÚ\u009cS"
         .length();
      char var14 = '(';
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var15.substring(++var24, var24 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var25.getBytes("ISO-8859-1"));
            String var37 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var37;
                  if ((var24 += var14) >= var17) {
                     c = var18;
                     d = new String[6];
                     h = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[12];
                     int var3 = 0;
                     String var4 = "ì©E¢É\u0011\u008a&£\u001c\u0004\u0004ud£}\u000fàùåÏÛs¶E\u009eR\u0017\fQ¸âò}YHdNî5Í«¨\u0011\u00ad@\u0082\\&\u0099\u001a\u001d\u0080¿.\u008d\u001c\u0086³¦ms¢X\u000fm!í\u0011\u0088ã9°þÔ¸çïë\u0096";
                     int var5 = "ì©E¢É\u0011\u008a&£\u001c\u0004\u0004ud£}\u000fàùåÏÛs¶E\u009eR\u0017\fQ¸âò}YHdNî5Í«¨\u0011\u00ad@\u0082\\&\u0099\u001a\u001d\u0080¿.\u008d\u001c\u0086³¦ms¢X\u000fm!í\u0011\u0088ã9°þÔ¸çïë\u0096"
                        .length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var10001 = var3++;
                        long var41 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var44 = -1;

                        while (true) {
                           long var8 = var41;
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
                           long var46 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var44) {
                              case 0:
                                 var28[var10001] = var46;
                                 if (var2 >= var5) {
                                    f = var6;
                                    g = new Integer[12];
                                    int[] var29 = new int[b<"n">(28217, 8343553259376857179L ^ var20)];
                                    var29[0] = b<"n">(23825, 7118972583709041526L ^ var20);
                                    var29[1] = b<"n">(20441, 3676470221295677880L ^ var20);
                                    var29[2] = b<"n">(32335, 5671486248139767852L ^ var20);
                                    var29[3] = b<"n">(12713, 2085570586662965188L ^ var20);
                                    var29[4] = b<"n">(1853, 6262040954662893915L ^ var20);
                                    var29[5] = b<"n">(31421, 6080968405857813715L ^ var20);
                                    0 = var29;
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var46;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "\u0080F\u0081_è\u009b\u0003\u0087\u0013\u009e'L2\u0094ç\u001d";
                                 var5 = "\u0080F\u0081_è\u009b\u0003\u0087\u0013\u009e'L2\u0094ç\u001d".length();
                                 var2 = 0;
                           }

                           byte var35 = var2;
                           var2 += 8;
                           var7 = var4.substring(var35, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var10001 = var3++;
                           var41 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var44 = 0;
                        }
                     }
                  }

                  var14 = var15.charAt(var24);
                  break;
               default:
                  var18[var16++] = var37;
                  if ((var24 += var14) < var17) {
                     var14 = var15.charAt(var24);
                     continue label54;
                  }

                  var15 = "\n$Ås³\u009c\u0018\u0019\u0006OKÔH\u0014¡Gò9\u0091)¾\u0015Á5tF9A<ØF\u0089HI\u001a¯nÓZËëükk\byâ\u001d`fa\u001a3u9Ã\u009eôEÅKê\u0001æ\u00adM\u008d\u000fÅ\u0082\u0096\u009dØqqß@¢Çw`ÖÚýMN\u0098}\u008cÌÎ/ãÿc$Wªëp\u001fÈ¶\u009as";
                  var17 = "\n$Ås³\u009c\u0018\u0019\u0006OKÔH\u0014¡Gò9\u0091)¾\u0015Á5tF9A<ØF\u0089HI\u001a¯nÓZËëükk\byâ\u001d`fa\u001a3u9Ã\u009eôEÅKê\u0001æ\u00adM\u008d\u000fÅ\u0082\u0096\u009dØqqß@¢Çw`ÖÚýMN\u0098}\u008cÌÎ/ãÿc$Wªëp\u001fÈ¶\u009as"
                     .length();
                  var14 = ' ';
                  var24 = -1;
            }

            var25 = var15.substring(++var24, var24 + var14);
            var10001 = 0;
         }
      }
   }

   private static RuntimeException a(RuntimeException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = (int)Constants.ci<"c",5177>() & var0[var4]) < 192) {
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
      int var5 = var0 ^ (int)(var1 & (long)Constants.cl<"c",43859>()) ^ (int)Constants.ci<"c",5178>();
      if (d[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",26484>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",26485>()),
                  new IvParameterSpec(new byte[8])
               };
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException((String)Constants.cs<"c",26486>(), var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = c[var5].getBytes((String)Constants.cs<"c",26487>());
         d[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return d[var5];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite a(Lookup param0, String param1, MethodType param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.OutOfMemoryError: Java heap space
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.InvocationExprent.<init>(InvocationExprent.java:71)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.InvocationExprent.<init>(InvocationExprent.java:170)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.InvocationExprent.copy(InvocationExprent.java:684)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.iterateExprent(StackVarsProcessor.java:480)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.iterateStatements(StackVarsProcessor.java:189)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:72)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:40)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:231)
      //
      // Bytecode:
      // 00: new java/lang/invoke/MutableCallSite
      // 03: dup
      // 04: aload 2
      // 05: invokespecial java/lang/invoke/MutableCallSite.<init> (Ljava/lang/invoke/MethodType;)V
      // 08: astore 3
      // 09: aload 3
      // 0a: ldc_w dev/krypton/7R.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;
      // 0d: ldc_w [Ljava/lang/Object;
      // 10: aload 2
      // 11: invokevirtual java/lang/invoke/MethodType.parameterCount ()I
      // 14: invokevirtual java/lang/invoke/MethodHandle.asCollector (Ljava/lang/Class;I)Ljava/lang/invoke/MethodHandle;
      // 17: bipush 0
      // 18: bipush 3
      // 19: anewarray 4
      // 1c: dup
      // 1d: bipush 0
      // 1e: aload 0
      // 1f: aastore
      // 20: dup
      // 21: bipush 1
      // 22: aload 3
      // 23: aastore
      // 24: dup
      // 25: bipush 2
      // 26: aload 1
      // 27: aastore
      // 28: invokestatic java/lang/invoke/MethodHandles.insertArguments (Ljava/lang/invoke/MethodHandle;I[Ljava/lang/Object;)Ljava/lang/invoke/MethodHandle;
      // 2b: aload 2
      // 2c: invokestatic java/lang/invoke/MethodHandles.explicitCastArguments (Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
      // 2f: invokevirtual java/lang/invoke/MutableCallSite.setTarget (Ljava/lang/invoke/MethodHandle;)V
      // 32: goto 68
      // 35: astore 4
      // 37: new java/lang/RuntimeException
      // 3a: dup
      // 3b: new java/lang/StringBuilder
      // 3e: dup
      // 3f: invokespecial java/lang/StringBuilder.<init> ()V
      // 42: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 26488 ]
      // 45: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 48: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 26489 ]
      // 4b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 4e: aload 1
      // 4f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 52: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 26490 ]
      // 55: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 58: aload 2
      // 59: invokevirtual java/lang/invoke/MethodType.toString ()Ljava/lang/String;
      // 5c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 5f: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 62: aload 4
      // 64: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 67: athrow
      // 68: aload 3
      // 69: areturn
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",43860>()) ^ (int)Constants.ci<"c",5179>();
      if (g[var3] == null) {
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
         long var5 = f[var3];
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
         Object[] var9 = (Object[])h.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",26491>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",26492>()),
                  new IvParameterSpec(new byte[8])
               };
               h.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException((String)Constants.cs<"c",26493>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",5180>()) << 24
            | (var10[5] & (int)Constants.ci<"c",5181>()) << 16
            | (var10[6] & (int)Constants.ci<"c",5182>()) << 8
            | var10[7] & (int)Constants.ci<"c",5183>();
         g[var3] = var15;
      }

      return g[var3];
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
            (String)Constants.cs<"c",26494>() + (String)Constants.cs<"c",26495>() + var1 + (String)Constants.cs<"c",26496>() + var2.toString(), var5
         );
      }
   }

   private static int e(long var0, long var2) {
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
               case 0 -> 36;
               case 1 -> 45;
               case 2 -> 39;
               case 3 -> 9;
               case 4 -> 34;
               case 5 -> 38;
               case 6 -> 11;
               case 7 -> 44;
               case 8 -> 6;
               case 9 -> 32;
               case 10 -> 8;
               case 11 -> 18;
               case 12 -> 2;
               case 13 -> 17;
               case 14 -> 59;
               case 15 -> 50;
               case 16 -> 3;
               case 17 -> 37;
               case 18 -> 53;
               case 19 -> 31;
               case 20 -> 19;
               case 21 -> 33;
               case 22 -> 13;
               case 23 -> 0;
               case 24 -> 40;
               case 25 -> 60;
               case 26 -> 27;
               case 27 -> 47;
               case 28 -> 61;
               case 29 -> 5;
               case 30 -> 14;
               case 31 -> 48;
               case 32 -> 15;
               case 33 -> 35;
               case 34 -> 51;
               case 35 -> 30;
               case 36 -> 26;
               case 37 -> 57;
               case 38 -> 41;
               case 39 -> 22;
               case 40 -> 42;
               case 41 -> 12;
               case 42 -> 29;
               case 43 -> 46;
               case 44 -> 49;
               case 45 -> 10;
               case 46 -> 16;
               case 47 -> 55;
               case 48 -> 24;
               case 49 -> 7;
               case 50 -> 4;
               case 51 -> 21;
               case 52 -> 23;
               case 53 -> 28;
               case 54 -> 1;
               case 55 -> 43;
               case 56 -> 25;
               case 57 -> 63;
               case 58 -> 56;
               case 59 -> 62;
               case 60 -> 52;
               case 61 -> 58;
               case 62 -> 20;
               default -> 54;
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

   private static void b() {
      Object[] var10000 = k;
      k[0] = (String)Constants.cs<"c",26497>();
      var10000[1] = double.class;
      l[1] = (String)Constants.cs<"c",26498>();
      var10000[2] = (String)Constants.cs<"c",26499>();
      var10000[3] = (String)Constants.cs<"c",26500>();
      var10000[4] = (String)Constants.cs<"c",26501>();
      var10000[5] = (String)Constants.cs<"c",26502>();
      var10000[6] = (String)Constants.cs<"c",26503>();
      var10000[7] = int.class;
      l[7] = (String)Constants.cs<"c",26504>();
      var10000[8] = boolean.class;
      l[8] = (String)Constants.cs<"c",26505>();
      var10000[9] = (String)Constants.cs<"c",26506>();
      var10000[10] = (String)Constants.cs<"c",26507>();
      var10000[11] = (String)Constants.cs<"c",26508>();
      var10000[12] = (String)Constants.cs<"c",26509>();
      var10000[13] = (String)Constants.cs<"c",26510>();
      var10000[14] = (String)Constants.cs<"c",26511>();
      var10000[15] = (String)Constants.cs<"c",26512>();
      var10000[16] = (String)Constants.cs<"c",26513>();
      var10000[17] = (String)Constants.cs<"c",26514>();
      var10000[18] = (String)Constants.cs<"c",26515>();
      var10000[19] = (String)Constants.cs<"c",26516>();
      var10000[20] = (String)Constants.cs<"c",26517>();
      var10000[21] = (String)Constants.cs<"c",26518>();
      var10000[22] = (String)Constants.cs<"c",26519>();
      var10000[23] = void.class;
      l[23] = (String)Constants.cs<"c",26520>();
      var10000[24] = (String)Constants.cs<"c",26521>();
      var10000[25] = (String)Constants.cs<"c",26522>();
      var10000[26] = char.class;
      l[26] = (String)Constants.cs<"c",26523>();
      var10000[27] = (String)Constants.cs<"c",26524>();
      var10000[28] = (String)Constants.cs<"c",26525>();
      var10000[29] = (String)Constants.cs<"c",26526>();
      var10000[30] = (String)Constants.cs<"c",26527>();
      var10000[31] = (String)Constants.cs<"c",26528>();
      var10000[32] = (String)Constants.cs<"c",26529>();
      var10000[33] = (String)Constants.cs<"c",26530>();
      var10000[34] = (String)Constants.cs<"c",26531>();
      var10000[35] = (String)Constants.cs<"c",26532>();
      var10000[36] = (String)Constants.cs<"c",26533>();
      var10000[37] = (String)Constants.cs<"c",26534>();
      var10000[38] = (String)Constants.cs<"c",26535>();
      var10000[39] = (String)Constants.cs<"c",26536>();
      var10000[40] = (String)Constants.cs<"c",26537>();
      var10000[41] = (String)Constants.cs<"c",26538>();
      var10000[42] = (String)Constants.cs<"c",26539>();
      var10000[43] = (String)Constants.cs<"c",26540>();
      var10000[44] = (String)Constants.cs<"c",26541>();
      var10000[45] = (String)Constants.cs<"c",26542>();
      var10000[46] = (String)Constants.cs<"c",26543>();
      var10000[47] = (String)Constants.cs<"c",26544>();
      var10000[48] = (String)Constants.cs<"c",26545>();
      var10000[49] = (String)Constants.cs<"c",26546>();
      var10000[50] = (String)Constants.cs<"c",26547>();
      var10000[51] = (String)Constants.cs<"c",26548>();
      var10000[52] = (String)Constants.cs<"c",26549>();
      var10000[53] = (String)Constants.cs<"c",26550>();
      var10000[54] = (String)Constants.cs<"c",26551>();
      var10000[55] = (String)Constants.cs<"c",26552>();
      var10000[56] = (String)Constants.cs<"c",26553>();
      var10000[57] = (String)Constants.cs<"c",26554>();
      var10000[58] = (String)Constants.cs<"c",26555>();
      var10000[59] = (String)Constants.cs<"c",26556>();
      var10000[60] = (String)Constants.cs<"c",26557>();
      var10000[61] = (String)Constants.cs<"c",26558>();
      var10000[62] = (String)Constants.cs<"c",26559>();
      var10000[63] = (String)Constants.cs<"c",26560>();
      var10000[64] = (String)Constants.cs<"c",26561>();
      var10000[65] = (String)Constants.cs<"c",26562>();
      var10000[66] = (String)Constants.cs<"c",26563>();
      var10000[67] = (String)Constants.cs<"c",26564>();
      var10000[68] = (String)Constants.cs<"c",26565>();
      var10000[69] = (String)Constants.cs<"c",26566>();
      var10000[70] = (String)Constants.cs<"c",26567>();
      var10000[71] = (String)Constants.cs<"c",26568>();
      var10000[72] = (String)Constants.cs<"c",26569>();
      var10000[73] = (String)Constants.cs<"c",26570>();
      var10000[74] = (String)Constants.cs<"c",26571>();
      var10000[75] = (String)Constants.cs<"c",26572>();
      var10000[76] = (String)Constants.cs<"c",26573>();
      var10000[77] = (String)Constants.cs<"c",26574>();
      var10000[78] = (String)Constants.cs<"c",26575>();
      var10000[79] = (String)Constants.cs<"c",26576>();
      var10000[80] = (String)Constants.cs<"c",26577>();
      var10000[81] = (String)Constants.cs<"c",26578>();
      var10000[82] = (String)Constants.cs<"c",26579>();
      var10000[83] = (String)Constants.cs<"c",26580>();
      var10000[84] = (String)Constants.cs<"c",26581>();
      var10000[85] = (String)Constants.cs<"c",26582>();
      var10000[86] = (String)Constants.cs<"c",26583>();
      var10000[87] = (String)Constants.cs<"c",26584>();
      var10000[88] = (String)Constants.cs<"c",26585>();
      var10000[89] = (String)Constants.cs<"c",26586>();
      var10000[90] = (String)Constants.cs<"c",26587>();
      var10000[91] = (String)Constants.cs<"c",26588>();
      var10000[92] = (String)Constants.cs<"c",26589>();
      var10000[93] = (String)Constants.cs<"c",26590>();
      var10000[94] = (String)Constants.cs<"c",26591>();
      var10000[95] = (String)Constants.cs<"c",26592>();
      var10000[96] = (String)Constants.cs<"c",26593>();
      var10000[97] = (String)Constants.cs<"c",26594>();
      var10000[98] = (String)Constants.cs<"c",26595>();
      var10000[99] = (String)Constants.cs<"c",26596>();
      var10000[100] = (String)Constants.cs<"c",26597>();
      var10000[101] = (String)Constants.cs<"c",26598>();
      var10000[102] = (String)Constants.cs<"c",26599>();
      var10000[103] = (String)Constants.cs<"c",26600>();
      var10000[104] = (String)Constants.cs<"c",26601>();
      var10000[105] = (String)Constants.cs<"c",26602>();
      var10000[106] = (String)Constants.cs<"c",26603>();
      var10000[107] = (String)Constants.cs<"c",26604>();
      var10000[108] = (String)Constants.cs<"c",26605>();
      var10000[109] = (String)Constants.cs<"c",26606>();
      var10000[110] = (String)Constants.cs<"c",26607>();
      var10000[111] = (String)Constants.cs<"c",26608>();
      var10000[112] = (String)Constants.cs<"c",26609>();
      var10000[113] = (String)Constants.cs<"c",26610>();
      var10000[114] = (String)Constants.cs<"c",26611>();
      var10000[115] = (String)Constants.cs<"c",26612>();
      var10000[116] = (String)Constants.cs<"c",26613>();
      var10000[117] = (String)Constants.cs<"c",26614>();
      var10000[118] = (String)Constants.cs<"c",26615>();
      var10000[119] = (String)Constants.cs<"c",26616>();
      var10000[120] = (String)Constants.cs<"c",26617>();
      var10000[121] = (String)Constants.cs<"c",26618>();
      var10000[122] = (String)Constants.cs<"c",26619>();
      var10000[123] = (String)Constants.cs<"c",26620>();
      var10000[124] = (String)Constants.cs<"c",26621>();
      var10000[125] = (String)Constants.cs<"c",26622>();
      var10000[126] = (String)Constants.cs<"c",26623>();
      var10000[127] = (String)Constants.cs<"c",26624>();
      var10000[128] = (String)Constants.cs<"c",26625>();
      var10000[129] = (String)Constants.cs<"c",26626>();
      var10000[130] = (String)Constants.cs<"c",26627>();
      var10000[131] = (String)Constants.cs<"c",26628>();
      var10000[132] = (String)Constants.cs<"c",26629>();
      var10000[133] = (String)Constants.cs<"c",26630>();
      var10000[134] = (String)Constants.cs<"c",26631>();
      var10000[135] = (String)Constants.cs<"c",26632>();
      var10000[136] = (String)Constants.cs<"c",26633>();
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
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
         String var6 = l[var4];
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

            if (var12.getName().equals((String)Constants.cs<"c",26634>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",26635>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",43861>(), 0L);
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = l[var4];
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

            if (var23.getName().equals((String)Constants.cs<"c",26636>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",43862>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",26637>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",26638>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",26639>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",43863>(), 0L);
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
         if (var8 != 'h' && var8 != 197 && var8 != 'n' && var8 != 'f') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 239) {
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
            if (var8 == 'h') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 197) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'n') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",26640>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",26641>()))
            .append((String)Constants.cs<"c",26642>())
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

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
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
            (String)Constants.cs<"c",26643>() + (String)Constants.cs<"c",26644>() + var1 + (String)Constants.cs<"c",26645>() + var2.toString(), var5
         );
      }
   }
}
