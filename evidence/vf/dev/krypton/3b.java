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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_437;

public class 3B extends 3M {
   private static final String[] 7;
   private final 5g 2d;
   private final class_437 6;
   private final 3_ 8;
   private final 3_ 2L;
   private final 3_ 9h;
   private final 3_ 0;
   private final Runnable[] 3;
   private 3a 9;
   private boolean 9k;
   private boolean 2;
   private boolean 9g;
   private String 1;
   private 1C 3h;
   private double 9E;
   private double 9X;
   private double 98;
   private double 9R;
   private double 9S;
   private static final long a = d.a(8498479089123108517L, -4296233697289597851L, MethodHandles.lookup().lookupClass()).a(218684535737089L);
   private static final String[] b;
   private static final String[] h;
   private static final Map i = new HashMap(13);
   private static final long[] j;
   private static final Integer[] n;
   private static final Map o;
   private static final Object[] p = new Object[186];
   private static final String[] t = new String[186];

   public _B/* $VF was: 3B*/(long param1, int param3, 5g param4, class_437 param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: lload 1
      // 001: bipush 32
      // 003: lshl
      // 004: iload 3
      // 005: i2l
      // 006: bipush 32
      // 008: lshl
      // 009: bipush 32
      // 00b: lushr
      // 00c: lor
      // 00d: getstatic dev/krypton/3B.a J
      // 010: lxor
      // 011: lstore 6
      // 013: lload 6
      // 015: dup2
      // 016: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10053 ]
      // 019: lxor
      // 01a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10054 ]
      // 01d: land
      // 01e: lstore 8
      // 020: dup2
      // 021: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10055 ]
      // 024: lxor
      // 025: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10056 ]
      // 028: land
      // 029: lstore 10
      // 02b: dup2
      // 02c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10057 ]
      // 02f: lxor
      // 030: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10058 ]
      // 033: land
      // 034: lstore 12
      // 036: dup2
      // 037: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10059 ]
      // 03a: lxor
      // 03b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10060 ]
      // 03e: land
      // 03f: lstore 14
      // 041: dup2
      // 042: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10061 ]
      // 045: lxor
      // 046: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10062 ]
      // 049: land
      // 04a: lstore 16
      // 04c: dup2
      // 04d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10063 ]
      // 050: lxor
      // 051: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10064 ]
      // 054: land
      // 055: lstore 18
      // 057: dup2
      // 058: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10065 ]
      // 05b: lxor
      // 05c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10066 ]
      // 05f: land
      // 060: lstore 20
      // 062: dup2
      // 063: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10067 ]
      // 066: lxor
      // 067: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10068 ]
      // 06a: land
      // 06b: lstore 22
      // 06d: dup2
      // 06e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10069 ]
      // 071: lxor
      // 072: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10070 ]
      // 075: land
      // 076: lstore 24
      // 078: pop2
      // 079: aload 0
      // 07a: lload 8
      // 07c: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1111 ]
      // 07e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10071 ]
      // 081: lload 6
      // 083: lxor
      // 084: invokedynamic s (IJ)Ljava/lang/String; bsm=dev/krypton/3B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: invokespecial dev/krypton/3M.<init> (JLjava/lang/String;)V
      // 08c: invokestatic dev/krypton/1Z.5 ()I
      // 08f: aload 0
      // 090: bipush 2
      // 091: anewarray 131
      // 094: dup
      // 095: bipush 0
      // 096: aload 0
      // 097: lload 20
      // 099: invokedynamic run (Ldev/krypton/3B;J)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, dev/krypton/3B.6 (J)V, ()V ]
      // 09e: aastore
      // 09f: dup
      // 0a0: bipush 1
      // 0a1: aload 0
      // 0a2: lload 22
      // 0a4: invokedynamic run (Ldev/krypton/3B;J)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, dev/krypton/3B.1 (J)V, ()V ]
      // 0a9: aastore
      // 0aa: putfield dev/krypton/3B.3 [Ljava/lang/Runnable;
      // 0ad: istore 26
      // 0af: aload 0
      // 0b0: ldc c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 6615 ]
      // 0b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10072 ]
      // 0b5: lload 6
      // 0b7: invokedynamic Ê (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: aload 0
      // 0bd: aload 4
      // 0bf: putfield dev/krypton/3B.2d Ldev/krypton/5g;
      // 0c2: aload 0
      // 0c3: aload 5
      // 0c5: putfield dev/krypton/3B.6 Lnet/minecraft/class_437;
      // 0c8: aload 0
      // 0c9: aload 4
      // 0cb: lload 10
      // 0cd: bipush 1
      // 0ce: anewarray 178
      // 0d1: dup_x2
      // 0d2: dup_x2
      // 0d3: pop
      // 0d4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d7: bipush 0
      // 0d8: swap
      // 0d9: aastore
      // 0da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10073 ]
      // 0dd: lload 6
      // 0df: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10074 ]
      // 0e7: lload 6
      // 0e9: invokedynamic Ê (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: aload 0
      // 0ef: aload 4
      // 0f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10075 ]
      // 0f4: lload 6
      // 0f6: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/4e; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: lload 24
      // 0fd: bipush 1
      // 0fe: anewarray 178
      // 101: dup_x2
      // 102: dup_x2
      // 103: pop
      // 104: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 107: bipush 0
      // 108: swap
      // 109: aastore
      // 10a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10076 ]
      // 10d: lload 6
      // 10f: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Enum; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: checkcast dev/krypton/3a
      // 117: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10077 ]
      // 11a: lload 6
      // 11c: invokedynamic Ê (Ljava/lang/Object;Ldev/krypton/3a;JJ)V bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: aload 0
      // 122: aload 0
      // 123: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10078 ]
      // 126: lload 6
      // 128: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/3a; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10079 ]
      // 130: lload 6
      // 132: invokedynamic Æ (JJ)Ldev/krypton/3a; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: if_acmpne 144
      // 13a: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 769 ]
      // 13d: goto 147
      // 140: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 143: athrow
      // 144: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 770 ]
      // 147: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10080 ]
      // 14a: lload 6
      // 14c: invokedynamic Ê (Ljava/lang/Object;DJJ)V bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: aload 0
      // 152: aload 0
      // 153: lload 18
      // 155: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1112 ]
      // 157: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10081 ]
      // 15a: lload 6
      // 15c: lxor
      // 15d: invokedynamic s (IJ)Ljava/lang/String; bsm=dev/krypton/3B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: aload 4
      // 164: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10082 ]
      // 167: lload 6
      // 169: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/49; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e: lload 14
      // 170: bipush 1
      // 171: anewarray 178
      // 174: dup_x2
      // 175: dup_x2
      // 176: pop
      // 177: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 17a: bipush 0
      // 17b: swap
      // 17c: aastore
      // 17d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10083 ]
      // 180: lload 6
      // 182: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1113 ]
      // 18a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10084 ]
      // 18d: lload 6
      // 18f: lxor
      // 190: invokedynamic o (IJ)I bsm=dev/krypton/3B.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195: bipush 4
      // 196: anewarray 178
      // 199: dup_x1
      // 19a: swap
      // 19b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 19e: bipush 3
      // 19f: swap
      // 1a0: aastore
      // 1a1: dup_x1
      // 1a2: swap
      // 1a3: bipush 2
      // 1a4: swap
      // 1a5: aastore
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
      // 1b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10085 ]
      // 1b7: lload 6
      // 1b9: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/3_; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be: putfield dev/krypton/3B.8 Ldev/krypton/3_;
      // 1c1: aload 0
      // 1c2: aload 0
      // 1c3: lload 18
      // 1c5: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1114 ]
      // 1c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10086 ]
      // 1cb: lload 6
      // 1cd: lxor
      // 1ce: invokedynamic s (IJ)Ljava/lang/String; bsm=dev/krypton/3B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d3: aload 4
      // 1d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10087 ]
      // 1d8: lload 6
      // 1da: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/49; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1df: lload 14
      // 1e1: bipush 1
      // 1e2: anewarray 178
      // 1e5: dup_x2
      // 1e6: dup_x2
      // 1e7: pop
      // 1e8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1eb: bipush 0
      // 1ec: swap
      // 1ed: aastore
      // 1ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10088 ]
      // 1f1: lload 6
      // 1f3: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f8: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1115 ]
      // 1fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10089 ]
      // 1fe: lload 6
      // 200: lxor
      // 201: invokedynamic o (IJ)I bsm=dev/krypton/3B.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 206: bipush 4
      // 207: anewarray 178
      // 20a: dup_x1
      // 20b: swap
      // 20c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 20f: bipush 3
      // 210: swap
      // 211: aastore
      // 212: dup_x1
      // 213: swap
      // 214: bipush 2
      // 215: swap
      // 216: aastore
      // 217: dup_x1
      // 218: swap
      // 219: bipush 1
      // 21a: swap
      // 21b: aastore
      // 21c: dup_x2
      // 21d: dup_x2
      // 21e: pop
      // 21f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 222: bipush 0
      // 223: swap
      // 224: aastore
      // 225: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10090 ]
      // 228: lload 6
      // 22a: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/3_; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22f: putfield dev/krypton/3B.2L Ldev/krypton/3_;
      // 232: aload 0
      // 233: aload 0
      // 234: lload 18
      // 236: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1116 ]
      // 239: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10091 ]
      // 23c: lload 6
      // 23e: lxor
      // 23f: invokedynamic s (IJ)Ljava/lang/String; bsm=dev/krypton/3B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 244: aload 4
      // 246: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10092 ]
      // 249: lload 6
      // 24b: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/49; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 250: lload 14
      // 252: bipush 1
      // 253: anewarray 178
      // 256: dup_x2
      // 257: dup_x2
      // 258: pop
      // 259: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 25c: bipush 0
      // 25d: swap
      // 25e: aastore
      // 25f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10093 ]
      // 262: lload 6
      // 264: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 269: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1117 ]
      // 26c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10094 ]
      // 26f: lload 6
      // 271: lxor
      // 272: invokedynamic o (IJ)I bsm=dev/krypton/3B.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 277: bipush 4
      // 278: anewarray 178
      // 27b: dup_x1
      // 27c: swap
      // 27d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 280: bipush 3
      // 281: swap
      // 282: aastore
      // 283: dup_x1
      // 284: swap
      // 285: bipush 2
      // 286: swap
      // 287: aastore
      // 288: dup_x1
      // 289: swap
      // 28a: bipush 1
      // 28b: swap
      // 28c: aastore
      // 28d: dup_x2
      // 28e: dup_x2
      // 28f: pop
      // 290: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 293: bipush 0
      // 294: swap
      // 295: aastore
      // 296: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10095 ]
      // 299: lload 6
      // 29b: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/3_; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a0: putfield dev/krypton/3B.9h Ldev/krypton/3_;
      // 2a3: aload 0
      // 2a4: aload 0
      // 2a5: lload 18
      // 2a7: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1118 ]
      // 2aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10096 ]
      // 2ad: lload 6
      // 2af: lxor
      // 2b0: invokedynamic s (IJ)Ljava/lang/String; bsm=dev/krypton/3B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b5: aload 4
      // 2b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10097 ]
      // 2ba: lload 6
      // 2bc: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/49; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c1: lload 14
      // 2c3: bipush 1
      // 2c4: anewarray 178
      // 2c7: dup_x2
      // 2c8: dup_x2
      // 2c9: pop
      // 2ca: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2cd: bipush 0
      // 2ce: swap
      // 2cf: aastore
      // 2d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10098 ]
      // 2d3: lload 6
      // 2d5: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2da: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1119 ]
      // 2dd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10099 ]
      // 2e0: lload 6
      // 2e2: lxor
      // 2e3: invokedynamic o (IJ)I bsm=dev/krypton/3B.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e8: bipush 4
      // 2e9: anewarray 178
      // 2ec: dup_x1
      // 2ed: swap
      // 2ee: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2f1: bipush 3
      // 2f2: swap
      // 2f3: aastore
      // 2f4: dup_x1
      // 2f5: swap
      // 2f6: bipush 2
      // 2f7: swap
      // 2f8: aastore
      // 2f9: dup_x1
      // 2fa: swap
      // 2fb: bipush 1
      // 2fc: swap
      // 2fd: aastore
      // 2fe: dup_x2
      // 2ff: dup_x2
      // 300: pop
      // 301: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 304: bipush 0
      // 305: swap
      // 306: aastore
      // 307: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10100 ]
      // 30a: lload 6
      // 30c: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/3_; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 311: putfield dev/krypton/3B.0 Ldev/krypton/3_;
      // 314: aload 0
      // 315: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10101 ]
      // 318: lload 6
      // 31a: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/3_; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31f: bipush 1
      // 320: lload 12
      // 322: bipush 2
      // 323: anewarray 178
      // 326: dup_x2
      // 327: dup_x2
      // 328: pop
      // 329: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 32c: bipush 1
      // 32d: swap
      // 32e: aastore
      // 32f: dup_x1
      // 330: swap
      // 331: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 334: bipush 0
      // 335: swap
      // 336: aastore
      // 337: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10102 ]
      // 33a: lload 6
      // 33c: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 341: aload 0
      // 342: aload 0
      // 343: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10103 ]
      // 346: lload 6
      // 348: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/3_; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34d: lload 16
      // 34f: bipush 1
      // 350: anewarray 178
      // 353: dup_x2
      // 354: dup_x2
      // 355: pop
      // 356: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 359: bipush 0
      // 35a: swap
      // 35b: aastore
      // 35c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10104 ]
      // 35f: lload 6
      // 361: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 366: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10105 ]
      // 369: lload 6
      // 36b: invokedynamic e (Ljava/lang/Object;JJ)Z bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 370: iload 26
      // 372: ifeq 3c4
      // 375: ifeq 3c3
      // 378: goto 37f
      // 37b: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 37e: athrow
      // 37f: aload 0
      // 380: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10106 ]
      // 383: lload 6
      // 385: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/3_; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38a: lload 16
      // 38c: bipush 1
      // 38d: anewarray 178
      // 390: dup_x2
      // 391: dup_x2
      // 392: pop
      // 393: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 396: bipush 0
      // 397: swap
      // 398: aastore
      // 399: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10107 ]
      // 39c: lload 6
      // 39e: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10108 ]
      // 3a6: lload 6
      // 3a8: invokedynamic e (Ljava/lang/Object;JJ)Z bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ad: iload 26
      // 3af: ifeq 3c4
      // 3b2: goto 3b9
      // 3b5: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 3b8: athrow
      // 3b9: ifne 3c7
      // 3bc: goto 3c3
      // 3bf: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 3c2: athrow
      // 3c3: bipush 1
      // 3c4: goto 3c8
      // 3c7: bipush 0
      // 3c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10109 ]
      // 3cb: lload 6
      // 3cd: invokedynamic Ê (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d2: return
   }

   private 3_ _/* $VF was: 4*/(Object[] var1) {
      String var3 = (String)var1[1];
      String var6 = (String)var1[2];
      long var4 = (Long)var1[0];
      var4 = a ^ var4;
      long var7 = (var4 ^ (long)Constants.cl<"c",10110>()) & (long)Constants.cl<"c",10111>();
      long var10001 = (var4 ^ (long)Constants.cl<"c",10112>()) & (long)Constants.cl<"c",10113>();
      int var9 = (int)(var10001 >>> 48);
      long var10 = var10001 << 16 >>> 16;
      var10001 = (var4 ^ (long)Constants.cl<"c",10114>()) & (long)Constants.cl<"c",10115>();
      int var12 = (int)(var10001 >>> 48);
      int var13 = (int)(var10001 << 16 >>> 48);
      int var14 = (int)(var10001 << 32 >>> 32);
      long var15 = (var4 ^ (long)Constants.cl<"c",10116>()) & (long)Constants.cl<"c",10117>();
      3_ var17 = new 3_(
         var6,
         (short)var12,
         (char)var13,
         f<"ç">((Integer)var1[3], f<"e">(var6, (long)Constants.cl<"c",10118>(), var4), (long)Constants.cl<"c",10119>(), var4),
         var14
      );
      f<"e">(var17, new Object[]{this::8, var15}, (long)Constants.cl<"c",10120>(), var4);
      f<"e">(this, new Object[]{var3, var17, var7}, (long)Constants.cl<"c",10121>(), var4);
      return var17;
   }

   public void method_25419() {
      long var1 = a ^ (long)Constants.cl<"c",10122>();
      f<"e">(f<"Æ">((long)Constants.cl<"c",10123>(), var1), f<"h">(this, (long)Constants.cl<"c",10124>(), var1), (long)Constants.cl<"c",10125>(), var1);
   }

   @Override
   protected double _/* $VF was: 6*/(Object[] var1) {
      return (double)Constants.cd<"c",771>();
   }

   @Override
   protected double _q/* $VF was: 6q*/(Object[] var1) {
      return (double)Constants.cd<"c",772>();
   }

   @Override
   protected void _u/* $VF was: 2u*/(Object[] param1) {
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
      // 0e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10126 ]
      // 11: lxor
      // 12: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10127 ]
      // 15: land
      // 16: lstore 4
      // 18: pop2
      // 19: invokestatic dev/krypton/1Z.0 ()I
      // 1c: istore 6
      // 1e: aload 0
      // 1f: aload 0
      // 20: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10128 ]
      // 23: lload 2
      // 24: invokedynamic h (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: iload 6
      // 2b: ifne 9f
      // 2e: aload 0
      // 2f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10129 ]
      // 32: lload 2
      // 33: invokedynamic h (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: lload 4
      // 3a: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 773 ]
      // 3d: bipush 4
      // 3e: anewarray 178
      // 41: dup_x2
      // 42: dup_x2
      // 43: pop
      // 44: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 47: bipush 3
      // 48: swap
      // 49: aastore
      // 4a: dup_x2
      // 4b: dup_x2
      // 4c: pop
      // 4d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 50: bipush 2
      // 51: swap
      // 52: aastore
      // 53: dup_x2
      // 54: dup_x2
      // 55: pop
      // 56: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 59: bipush 1
      // 5a: swap
      // 5b: aastore
      // 5c: dup_x2
      // 5d: dup_x2
      // 5e: pop
      // 5f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 62: bipush 0
      // 63: swap
      // 64: aastore
      // 65: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10130 ]
      // 68: lload 2
      // 69: invokedynamic ç (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10131 ]
      // 71: lload 2
      // 72: invokedynamic Ê (Ljava/lang/Object;DJJ)V bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: aload 0
      // 78: aload 0
      // 79: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10132 ]
      // 7c: lload 2
      // 7d: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/3a; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10133 ]
      // 85: lload 2
      // 86: invokedynamic Æ (JJ)Ldev/krypton/3a; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: if_acmpne a2
      // 8e: goto 95
      // 91: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 94: athrow
      // 95: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 774 ]
      // 98: goto 9f
      // 9b: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 9e: athrow
      // 9f: goto a5
      // a2: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 775 ]
      // a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10134 ]
      // a8: lload 2
      // a9: invokedynamic Ê (Ljava/lang/Object;DJJ)V bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ae: return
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
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast dev/krypton/3h
      // 007: astore 4
      // 009: dup
      // 00a: bipush 0
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: pop
      // 014: lload 2
      // 015: dup2
      // 016: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10135 ]
      // 019: lxor
      // 01a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10136 ]
      // 01d: land
      // 01e: dup2
      // 01f: bipush 32
      // 021: lushr
      // 022: l2i
      // 023: istore 5
      // 025: dup2
      // 026: bipush 32
      // 028: lshl
      // 029: bipush 48
      // 02b: lushr
      // 02c: l2i
      // 02d: istore 6
      // 02f: dup2
      // 030: bipush 48
      // 032: lshl
      // 033: bipush 48
      // 035: lushr
      // 036: l2i
      // 037: istore 7
      // 039: pop2
      // 03a: dup2
      // 03b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10137 ]
      // 03e: lxor
      // 03f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10138 ]
      // 042: land
      // 043: lstore 8
      // 045: dup2
      // 046: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10139 ]
      // 049: lxor
      // 04a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10140 ]
      // 04d: land
      // 04e: lstore 10
      // 050: dup2
      // 051: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10141 ]
      // 054: lxor
      // 055: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10142 ]
      // 058: land
      // 059: lstore 12
      // 05b: dup2
      // 05c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10143 ]
      // 05f: lxor
      // 060: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10144 ]
      // 063: land
      // 064: lstore 14
      // 066: dup2
      // 067: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10145 ]
      // 06a: lxor
      // 06b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10146 ]
      // 06e: land
      // 06f: lstore 16
      // 071: dup2
      // 072: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10147 ]
      // 075: lxor
      // 076: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10148 ]
      // 079: land
      // 07a: lstore 18
      // 07c: dup2
      // 07d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10149 ]
      // 080: lxor
      // 081: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10150 ]
      // 084: land
      // 085: lstore 20
      // 087: pop2
      // 088: invokestatic dev/krypton/1Z.5 ()I
      // 08b: istore 22
      // 08d: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 776 ]
      // 090: dstore 23
      // 092: aload 0
      // 093: aload 4
      // 095: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1120 ]
      // 098: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10151 ]
      // 09b: lload 2
      // 09c: lxor
      // 09d: invokedynamic s (IJ)Ljava/lang/String; bsm=dev/krypton/3B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1121 ]
      // 0a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10152 ]
      // 0a8: lload 2
      // 0a9: lxor
      // 0aa: invokedynamic s (IJ)Ljava/lang/String; bsm=dev/krypton/3B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: aload 0
      // 0b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10153 ]
      // 0b3: lload 2
      // 0b4: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10154 ]
      // 0bc: lload 2
      // 0bd: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 777 ]
      // 0c5: dadd
      // 0c6: aload 0
      // 0c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10155 ]
      // 0ca: lload 2
      // 0cb: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10156 ]
      // 0d3: lload 2
      // 0d4: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 778 ]
      // 0dc: dadd
      // 0dd: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 779 ]
      // 0e0: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 780 ]
      // 0e3: bipush 0
      // 0e4: bipush 0
      // 0e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10157 ]
      // 0e8: lload 2
      // 0e9: invokedynamic Æ (JJ)Ldev/krypton/2l; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: aload 0
      // 0ef: invokedynamic run (Ldev/krypton/3B;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, dev/krypton/3B.method_25419 ()V, ()V ]
      // 0f4: lload 14
      // 0f6: dup2_x1
      // 0f7: pop2
      // 0f8: bipush 12
      // 0fa: anewarray 178
      // 0fd: dup_x1
      // 0fe: swap
      // 0ff: bipush 11
      // 101: swap
      // 102: aastore
      // 103: dup_x2
      // 104: dup_x2
      // 105: pop
      // 106: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 109: bipush 10
      // 10b: swap
      // 10c: aastore
      // 10d: dup_x1
      // 10e: swap
      // 10f: bipush 9
      // 111: swap
      // 112: aastore
      // 113: dup_x1
      // 114: swap
      // 115: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 118: bipush 8
      // 11a: swap
      // 11b: aastore
      // 11c: dup_x1
      // 11d: swap
      // 11e: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 121: bipush 7
      // 123: swap
      // 124: aastore
      // 125: dup_x2
      // 126: dup_x2
      // 127: pop
      // 128: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 12b: bipush 6
      // 12d: swap
      // 12e: aastore
      // 12f: dup_x2
      // 130: dup_x2
      // 131: pop
      // 132: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 135: bipush 5
      // 136: swap
      // 137: aastore
      // 138: dup_x2
      // 139: dup_x2
      // 13a: pop
      // 13b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 13e: bipush 4
      // 13f: swap
      // 140: aastore
      // 141: dup_x2
      // 142: dup_x2
      // 143: pop
      // 144: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 147: bipush 3
      // 148: swap
      // 149: aastore
      // 14a: dup_x1
      // 14b: swap
      // 14c: bipush 2
      // 14d: swap
      // 14e: aastore
      // 14f: dup_x1
      // 150: swap
      // 151: bipush 1
      // 152: swap
      // 153: aastore
      // 154: dup_x1
      // 155: swap
      // 156: bipush 0
      // 157: swap
      // 158: aastore
      // 159: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10158 ]
      // 15c: lload 2
      // 15d: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: iload 22
      // 164: ifeq 427
      // 167: pop2
      // 168: aload 0
      // 169: aload 4
      // 16b: lload 8
      // 16d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1122 ]
      // 170: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10159 ]
      // 173: lload 2
      // 174: lxor
      // 175: invokedynamic s (IJ)Ljava/lang/String; bsm=dev/krypton/3B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17a: new dev/krypton/1C
      // 17d: dup
      // 17e: aload 0
      // 17f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10160 ]
      // 182: lload 2
      // 183: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 188: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10161 ]
      // 18b: lload 2
      // 18c: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 191: aload 0
      // 192: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10162 ]
      // 195: lload 2
      // 196: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10163 ]
      // 19e: lload 2
      // 19f: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a4: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 781 ]
      // 1a7: dadd
      // 1a8: aload 0
      // 1a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10164 ]
      // 1ac: lload 2
      // 1ad: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10165 ]
      // 1b5: lload 2
      // 1b6: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bb: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 782 ]
      // 1be: invokespecial dev/krypton/1C.<init> (DDDD)V
      // 1c1: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 783 ]
      // 1c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10166 ]
      // 1c7: lload 2
      // 1c8: invokedynamic Æ (JJ)Ldev/krypton/2l; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cd: bipush 1
      // 1ce: bipush 7
      // 1d0: anewarray 178
      // 1d3: dup_x1
      // 1d4: swap
      // 1d5: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1d8: bipush 6
      // 1da: swap
      // 1db: aastore
      // 1dc: dup_x1
      // 1dd: swap
      // 1de: bipush 5
      // 1df: swap
      // 1e0: aastore
      // 1e1: dup_x2
      // 1e2: dup_x2
      // 1e3: pop
      // 1e4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1e7: bipush 4
      // 1e8: swap
      // 1e9: aastore
      // 1ea: dup_x1
      // 1eb: swap
      // 1ec: bipush 3
      // 1ed: swap
      // 1ee: aastore
      // 1ef: dup_x1
      // 1f0: swap
      // 1f1: bipush 2
      // 1f2: swap
      // 1f3: aastore
      // 1f4: dup_x2
      // 1f5: dup_x2
      // 1f6: pop
      // 1f7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1fa: bipush 1
      // 1fb: swap
      // 1fc: aastore
      // 1fd: dup_x1
      // 1fe: swap
      // 1ff: bipush 0
      // 200: swap
      // 201: aastore
      // 202: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10167 ]
      // 205: lload 2
      // 206: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20b: aload 0
      // 20c: aload 4
      // 20e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1123 ]
      // 211: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10168 ]
      // 214: lload 2
      // 215: lxor
      // 216: invokedynamic s (IJ)Ljava/lang/String; bsm=dev/krypton/3B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21b: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1124 ]
      // 21e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10169 ]
      // 221: lload 2
      // 222: lxor
      // 223: invokedynamic s (IJ)Ljava/lang/String; bsm=dev/krypton/3B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 228: aload 0
      // 229: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10170 ]
      // 22c: lload 2
      // 22d: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 232: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10171 ]
      // 235: lload 2
      // 236: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23b: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 784 ]
      // 23e: dsub
      // 23f: aload 0
      // 240: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10172 ]
      // 243: lload 2
      // 244: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 249: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10173 ]
      // 24c: lload 2
      // 24d: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 252: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 785 ]
      // 255: dadd
      // 256: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 786 ]
      // 259: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 787 ]
      // 25c: bipush 1
      // 25d: bipush 1
      // 25e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10174 ]
      // 261: lload 2
      // 262: invokedynamic Æ (JJ)Ldev/krypton/2l; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 267: aload 0
      // 268: iload 5
      // 26a: iload 6
      // 26c: iload 7
      // 26e: i2c
      // 26f: invokedynamic run (Ldev/krypton/3B;IIC)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, dev/krypton/3B.5 (IIC)V, ()V ]
      // 274: lload 14
      // 276: dup2_x1
      // 277: pop2
      // 278: bipush 12
      // 27a: anewarray 178
      // 27d: dup_x1
      // 27e: swap
      // 27f: bipush 11
      // 281: swap
      // 282: aastore
      // 283: dup_x2
      // 284: dup_x2
      // 285: pop
      // 286: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 289: bipush 10
      // 28b: swap
      // 28c: aastore
      // 28d: dup_x1
      // 28e: swap
      // 28f: bipush 9
      // 291: swap
      // 292: aastore
      // 293: dup_x1
      // 294: swap
      // 295: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 298: bipush 8
      // 29a: swap
      // 29b: aastore
      // 29c: dup_x1
      // 29d: swap
      // 29e: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 2a1: bipush 7
      // 2a3: swap
      // 2a4: aastore
      // 2a5: dup_x2
      // 2a6: dup_x2
      // 2a7: pop
      // 2a8: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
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
      // 2ca: dup_x1
      // 2cb: swap
      // 2cc: bipush 2
      // 2cd: swap
      // 2ce: aastore
      // 2cf: dup_x1
      // 2d0: swap
      // 2d1: bipush 1
      // 2d2: swap
      // 2d3: aastore
      // 2d4: dup_x1
      // 2d5: swap
      // 2d6: bipush 0
      // 2d7: swap
      // 2d8: aastore
      // 2d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10175 ]
      // 2dc: lload 2
      // 2dd: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e2: pop2
      // 2e3: aload 0
      // 2e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10176 ]
      // 2e7: lload 2
      // 2e8: lcmp
      // 2e9: ifle 411
      // 2ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10177 ]
      // 2ef: lload 2
      // 2f0: invokedynamic h (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f5: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 788 ]
      // 2f8: dcmpl
      // 2f9: ifle 3ad
      // 2fc: goto 303
      // 2ff: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 302: athrow
      // 303: aload 4
      // 305: aload 0
      // 306: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10178 ]
      // 309: lload 2
      // 30a: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10179 ]
      // 312: lload 2
      // 313: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 318: aload 0
      // 319: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10180 ]
      // 31c: lload 2
      // 31d: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 322: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10181 ]
      // 325: lload 2
      // 326: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32b: dload 23
      // 32d: dadd
      // 32e: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 789 ]
      // 331: dsub
      // 332: aload 0
      // 333: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10182 ]
      // 336: lload 2
      // 337: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10183 ]
      // 33f: lload 2
      // 340: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 345: aload 0
      // 346: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10184 ]
      // 349: lload 2
      // 34a: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10185 ]
      // 352: lload 2
      // 353: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 358: dload 23
      // 35a: dadd
      // 35b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10186 ]
      // 35e: lload 2
      // 35f: invokedynamic Æ (JJ)Ldev/krypton/2l; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 364: lload 10
      // 366: bipush 6
      // 368: anewarray 178
      // 36b: dup_x2
      // 36c: dup_x2
      // 36d: pop
      // 36e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 371: bipush 5
      // 372: swap
      // 373: aastore
      // 374: dup_x1
      // 375: swap
      // 376: bipush 4
      // 377: swap
      // 378: aastore
      // 379: dup_x2
      // 37a: dup_x2
      // 37b: pop
      // 37c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 37f: bipush 3
      // 380: swap
      // 381: aastore
      // 382: dup_x2
      // 383: dup_x2
      // 384: pop
      // 385: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 388: bipush 2
      // 389: swap
      // 38a: aastore
      // 38b: dup_x2
      // 38c: dup_x2
      // 38d: pop
      // 38e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 391: bipush 1
      // 392: swap
      // 393: aastore
      // 394: dup_x2
      // 395: dup_x2
      // 396: pop
      // 397: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 39a: bipush 0
      // 39b: swap
      // 39c: aastore
      // 39d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10187 ]
      // 3a0: lload 2
      // 3a1: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a6: goto 3ad
      // 3a9: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 3ac: athrow
      // 3ad: aload 0
      // 3ae: new dev/krypton/1C
      // 3b1: dup
      // 3b2: aload 0
      // 3b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10188 ]
      // 3b6: lload 2
      // 3b7: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10189 ]
      // 3bf: lload 2
      // 3c0: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c5: aload 0
      // 3c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10190 ]
      // 3c9: lload 2
      // 3ca: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10191 ]
      // 3d2: lload 2
      // 3d3: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d8: dload 23
      // 3da: dadd
      // 3db: aload 0
      // 3dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10192 ]
      // 3df: lload 2
      // 3e0: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10193 ]
      // 3e8: lload 2
      // 3e9: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ee: aload 0
      // 3ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10194 ]
      // 3f2: lload 2
      // 3f3: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10195 ]
      // 3fb: lload 2
      // 3fc: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 401: dload 23
      // 403: dsub
      // 404: invokespecial dev/krypton/1C.<init> (DDDD)V
      // 407: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10196 ]
      // 40a: lload 2
      // 40b: invokedynamic Ê (Ljava/lang/Object;Ldev/krypton/1C;JJ)V bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 410: aload 0
      // 411: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10197 ]
      // 414: lload 2
      // 415: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10198 ]
      // 41d: lload 2
      // 41e: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 423: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 790 ]
      // 426: dadd
      // 427: dstore 25
      // 429: aload 0
      // 42a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10199 ]
      // 42d: lload 2
      // 42e: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 433: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10200 ]
      // 436: lload 2
      // 437: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43c: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 791 ]
      // 43f: dsub
      // 440: dstore 27
      // 442: aload 4
      // 444: aload 0
      // 445: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10201 ]
      // 448: lload 2
      // 449: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10202 ]
      // 451: lload 2
      // 452: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 457: aload 0
      // 458: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10203 ]
      // 45b: lload 2
      // 45c: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 461: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10204 ]
      // 464: lload 2
      // 465: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46a: aload 0
      // 46b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10205 ]
      // 46e: lload 2
      // 46f: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 474: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10206 ]
      // 477: lload 2
      // 478: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47d: aload 0
      // 47e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10207 ]
      // 481: lload 2
      // 482: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 487: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10208 ]
      // 48a: lload 2
      // 48b: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 490: lload 16
      // 492: dup2_x2
      // 493: pop2
      // 494: bipush 5
      // 495: anewarray 178
      // 498: dup_x2
      // 499: dup_x2
      // 49a: pop
      // 49b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 49e: bipush 4
      // 49f: swap
      // 4a0: aastore
      // 4a1: dup_x2
      // 4a2: dup_x2
      // 4a3: pop
      // 4a4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4a7: bipush 3
      // 4a8: swap
      // 4a9: aastore
      // 4aa: dup_x2
      // 4ab: dup_x2
      // 4ac: pop
      // 4ad: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4b0: bipush 2
      // 4b1: swap
      // 4b2: aastore
      // 4b3: dup_x2
      // 4b4: dup_x2
      // 4b5: pop
      // 4b6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4b9: bipush 1
      // 4ba: swap
      // 4bb: aastore
      // 4bc: dup_x2
      // 4bd: dup_x2
      // 4be: pop
      // 4bf: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4c2: bipush 0
      // 4c3: swap
      // 4c4: aastore
      // 4c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10209 ]
      // 4c8: lload 2
      // 4c9: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ce: aload 0
      // 4cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10210 ]
      // 4d2: lload 2
      // 4d3: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10211 ]
      // 4db: lload 2
      // 4dc: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e1: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 792 ]
      // 4e4: dadd
      // 4e5: aload 0
      // 4e6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10212 ]
      // 4e9: lload 2
      // 4ea: invokedynamic h (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ef: dsub
      // 4f0: dstore 29
      // 4f2: aload 0
      // 4f3: aload 4
      // 4f5: dload 25
      // 4f7: dload 29
      // 4f9: lload 12
      // 4fb: dload 27
      // 4fd: bipush 5
      // 4fe: anewarray 178
      // 501: dup_x2
      // 502: dup_x2
      // 503: pop
      // 504: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 507: bipush 4
      // 508: swap
      // 509: aastore
      // 50a: dup_x2
      // 50b: dup_x2
      // 50c: pop
      // 50d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 510: bipush 3
      // 511: swap
      // 512: aastore
      // 513: dup_x2
      // 514: dup_x2
      // 515: pop
      // 516: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 519: bipush 2
      // 51a: swap
      // 51b: aastore
      // 51c: dup_x2
      // 51d: dup_x2
      // 51e: pop
      // 51f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 522: bipush 1
      // 523: swap
      // 524: aastore
      // 525: dup_x1
      // 526: swap
      // 527: bipush 0
      // 528: swap
      // 529: aastore
      // 52a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10213 ]
      // 52d: lload 2
      // 52e: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 533: dstore 31
      // 535: aload 0
      // 536: dload 31
      // 538: dload 29
      // 53a: dsub
      // 53b: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 793 ]
      // 53e: dadd
      // 53f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10214 ]
      // 542: lload 2
      // 543: invokedynamic Ê (Ljava/lang/Object;DJJ)V bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 548: aload 4
      // 54a: lload 20
      // 54c: bipush 1
      // 54d: anewarray 178
      // 550: dup_x2
      // 551: dup_x2
      // 552: pop
      // 553: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 556: bipush 0
      // 557: swap
      // 558: aastore
      // 559: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10215 ]
      // 55c: lload 2
      // 55d: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 562: goto 584
      // 565: astore 33
      // 567: aload 4
      // 569: lload 20
      // 56b: bipush 1
      // 56c: anewarray 178
      // 56f: dup_x2
      // 570: dup_x2
      // 571: pop
      // 572: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 575: bipush 0
      // 576: swap
      // 577: aastore
      // 578: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10216 ]
      // 57b: lload 2
      // 57c: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 581: aload 33
      // 583: athrow
      // 584: aload 0
      // 585: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 794 ]
      // 588: aload 0
      // 589: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10217 ]
      // 58c: lload 2
      // 58d: invokedynamic h (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 592: aload 0
      // 593: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10218 ]
      // 596: lload 2
      // 597: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10219 ]
      // 59f: lload 2
      // 5a0: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a5: dsub
      // 5a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10220 ]
      // 5a9: lload 2
      // 5aa: invokedynamic ç (DDJJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10221 ]
      // 5b2: lload 2
      // 5b3: invokedynamic Ê (Ljava/lang/Object;DJJ)V bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b8: aload 0
      // 5b9: aload 0
      // 5ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10222 ]
      // 5bd: lload 2
      // 5be: invokedynamic h (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c3: lload 18
      // 5c5: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 795 ]
      // 5c8: aload 0
      // 5c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10223 ]
      // 5cc: lload 2
      // 5cd: invokedynamic h (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d2: bipush 4
      // 5d3: anewarray 178
      // 5d6: dup_x2
      // 5d7: dup_x2
      // 5d8: pop
      // 5d9: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5dc: bipush 3
      // 5dd: swap
      // 5de: aastore
      // 5df: dup_x2
      // 5e0: dup_x2
      // 5e1: pop
      // 5e2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5e5: bipush 2
      // 5e6: swap
      // 5e7: aastore
      // 5e8: dup_x2
      // 5e9: dup_x2
      // 5ea: pop
      // 5eb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5ee: bipush 1
      // 5ef: swap
      // 5f0: aastore
      // 5f1: dup_x2
      // 5f2: dup_x2
      // 5f3: pop
      // 5f4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5f7: bipush 0
      // 5f8: swap
      // 5f9: aastore
      // 5fa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10224 ]
      // 5fd: lload 2
      // 5fe: invokedynamic ç (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 603: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10225 ]
      // 606: lload 2
      // 607: invokedynamic Ê (Ljava/lang/Object;DJJ)V bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60c: aload 0
      // 60d: aload 0
      // 60e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10226 ]
      // 611: lload 2
      // 612: invokedynamic h (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 617: lload 18
      // 619: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 796 ]
      // 61c: aload 0
      // 61d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10227 ]
      // 620: lload 2
      // 621: invokedynamic h (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 626: bipush 4
      // 627: anewarray 178
      // 62a: dup_x2
      // 62b: dup_x2
      // 62c: pop
      // 62d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 630: bipush 3
      // 631: swap
      // 632: aastore
      // 633: dup_x2
      // 634: dup_x2
      // 635: pop
      // 636: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 639: bipush 2
      // 63a: swap
      // 63b: aastore
      // 63c: dup_x2
      // 63d: dup_x2
      // 63e: pop
      // 63f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 642: bipush 1
      // 643: swap
      // 644: aastore
      // 645: dup_x2
      // 646: dup_x2
      // 647: pop
      // 648: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 64b: bipush 0
      // 64c: swap
      // 64d: aastore
      // 64e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10228 ]
      // 651: lload 2
      // 652: invokedynamic ç (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 657: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10229 ]
      // 65a: lload 2
      // 65b: invokedynamic Ê (Ljava/lang/Object;DJJ)V bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 660: return
   }

   private double _Y/* $VF was: 0Y*/(Object[] param1) {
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
      // 004: checkcast java/lang/Double
      // 007: invokevirtual java/lang/Double.doubleValue ()D
      // 00a: dstore 9
      // 00c: dup
      // 00d: bipush 3
      // 00e: aaload
      // 00f: checkcast java/lang/Long
      // 012: invokevirtual java/lang/Long.longValue ()J
      // 015: lstore 7
      // 017: dup
      // 018: bipush 2
      // 019: aaload
      // 01a: checkcast java/lang/Double
      // 01d: invokevirtual java/lang/Double.doubleValue ()D
      // 020: dstore 5
      // 022: dup
      // 023: bipush 1
      // 024: aaload
      // 025: checkcast java/lang/Double
      // 028: invokevirtual java/lang/Double.doubleValue ()D
      // 02b: dstore 3
      // 02c: dup
      // 02d: bipush 0
      // 02e: aaload
      // 02f: checkcast dev/krypton/3h
      // 032: astore 2
      // 033: pop
      // 034: getstatic dev/krypton/3B.a J
      // 037: lload 7
      // 039: lxor
      // 03a: lstore 7
      // 03c: lload 7
      // 03e: dup2
      // 03f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10230 ]
      // 042: lxor
      // 043: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10231 ]
      // 046: land
      // 047: lstore 11
      // 049: dup2
      // 04a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10232 ]
      // 04d: lxor
      // 04e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10233 ]
      // 051: land
      // 052: lstore 13
      // 054: dup2
      // 055: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10234 ]
      // 058: lxor
      // 059: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10235 ]
      // 05c: land
      // 05d: lstore 15
      // 05f: dup2
      // 060: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10236 ]
      // 063: lxor
      // 064: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10237 ]
      // 067: land
      // 068: lstore 17
      // 06a: dup2
      // 06b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10238 ]
      // 06e: lxor
      // 06f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10239 ]
      // 072: land
      // 073: lstore 19
      // 075: dup2
      // 076: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10240 ]
      // 079: lxor
      // 07a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10241 ]
      // 07d: land
      // 07e: lstore 21
      // 080: dup2
      // 081: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10242 ]
      // 084: lxor
      // 085: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10243 ]
      // 088: land
      // 089: lstore 23
      // 08b: dup2
      // 08c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10244 ]
      // 08f: lxor
      // 090: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10245 ]
      // 093: land
      // 094: lstore 25
      // 096: dup2
      // 097: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10246 ]
      // 09a: lxor
      // 09b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10247 ]
      // 09e: land
      // 09f: lstore 27
      // 0a1: dup2
      // 0a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10248 ]
      // 0a5: lxor
      // 0a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10249 ]
      // 0a9: land
      // 0aa: lstore 29
      // 0ac: dup2
      // 0ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10250 ]
      // 0b0: lxor
      // 0b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10251 ]
      // 0b4: land
      // 0b5: lstore 31
      // 0b7: dup2
      // 0b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10252 ]
      // 0bb: lxor
      // 0bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10253 ]
      // 0bf: land
      // 0c0: lstore 33
      // 0c2: dup2
      // 0c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10254 ]
      // 0c6: lxor
      // 0c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10255 ]
      // 0ca: land
      // 0cb: lstore 35
      // 0cd: dup2
      // 0ce: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10256 ]
      // 0d1: lxor
      // 0d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10257 ]
      // 0d5: land
      // 0d6: lstore 37
      // 0d8: dup2
      // 0d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10258 ]
      // 0dc: lxor
      // 0dd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10259 ]
      // 0e0: land
      // 0e1: lstore 39
      // 0e3: dup2
      // 0e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10260 ]
      // 0e7: lxor
      // 0e8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10261 ]
      // 0eb: land
      // 0ec: lstore 41
      // 0ee: pop2
      // 0ef: new dev/krypton/1C
      // 0f2: dup
      // 0f3: dload 3
      // 0f4: dload 5
      // 0f6: dload 9
      // 0f8: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 797 ]
      // 0fb: invokespecial dev/krypton/1C.<init> (DDDD)V
      // 0fe: astore 51
      // 100: invokestatic dev/krypton/1Z.0 ()I
      // 103: aload 0
      // 104: lload 25
      // 106: aload 2
      // 107: aload 51
      // 109: bipush 3
      // 10a: anewarray 178
      // 10d: dup_x1
      // 10e: swap
      // 10f: bipush 2
      // 110: swap
      // 111: aastore
      // 112: dup_x1
      // 113: swap
      // 114: bipush 1
      // 115: swap
      // 116: aastore
      // 117: dup_x2
      // 118: dup_x2
      // 119: pop
      // 11a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 11d: bipush 0
      // 11e: swap
      // 11f: aastore
      // 120: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10262 ]
      // 123: lload 7
      // 125: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: aload 0
      // 12b: aload 2
      // 12c: aload 51
      // 12e: bipush 0
      // 12f: bipush 1
      // 130: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1125 ]
      // 133: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10263 ]
      // 136: lload 7
      // 138: lxor
      // 139: invokedynamic s (IJ)Ljava/lang/String; bsm=dev/krypton/3B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: lload 11
      // 140: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1126 ]
      // 143: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10264 ]
      // 146: lload 7
      // 148: lxor
      // 149: invokedynamic s (IJ)Ljava/lang/String; bsm=dev/krypton/3B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: aconst_null
      // 14f: aload 0
      // 150: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10265 ]
      // 153: lload 7
      // 155: invokedynamic h (Ljava/lang/Object;JJ)Z bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: aload 0
      // 15b: lload 17
      // 15d: invokedynamic run (Ldev/krypton/3B;J)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, dev/krypton/3B.0 (J)V, ()V ]
      // 162: aload 0
      // 163: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10266 ]
      // 166: lload 7
      // 168: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: bipush 11
      // 16f: anewarray 178
      // 172: dup_x1
      // 173: swap
      // 174: bipush 10
      // 176: swap
      // 177: aastore
      // 178: dup_x1
      // 179: swap
      // 17a: bipush 9
      // 17c: swap
      // 17d: aastore
      // 17e: dup_x1
      // 17f: swap
      // 180: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 183: bipush 8
      // 185: swap
      // 186: aastore
      // 187: dup_x1
      // 188: swap
      // 189: bipush 7
      // 18b: swap
      // 18c: aastore
      // 18d: dup_x1
      // 18e: swap
      // 18f: bipush 6
      // 191: swap
      // 192: aastore
      // 193: dup_x2
      // 194: dup_x2
      // 195: pop
      // 196: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 199: bipush 5
      // 19a: swap
      // 19b: aastore
      // 19c: dup_x1
      // 19d: swap
      // 19e: bipush 4
      // 19f: swap
      // 1a0: aastore
      // 1a1: dup_x1
      // 1a2: swap
      // 1a3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1a6: bipush 3
      // 1a7: swap
      // 1a8: aastore
      // 1a9: dup_x1
      // 1aa: swap
      // 1ab: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1ae: bipush 2
      // 1af: swap
      // 1b0: aastore
      // 1b1: dup_x1
      // 1b2: swap
      // 1b3: bipush 1
      // 1b4: swap
      // 1b5: aastore
      // 1b6: dup_x1
      // 1b7: swap
      // 1b8: bipush 0
      // 1b9: swap
      // 1ba: aastore
      // 1bb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10267 ]
      // 1be: lload 7
      // 1c0: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c5: istore 50
      // 1c7: aload 0
      // 1c8: aload 2
      // 1c9: aload 0
      // 1ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10268 ]
      // 1cd: lload 7
      // 1cf: invokedynamic h (Ljava/lang/Object;JJ)Z bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d4: ifeq 1ec
      // 1d7: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1127 ]
      // 1da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10269 ]
      // 1dd: lload 7
      // 1df: lxor
      // 1e0: invokedynamic s (IJ)Ljava/lang/String; bsm=dev/krypton/3B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e5: goto 1fa
      // 1e8: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 1eb: athrow
      // 1ec: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1128 ]
      // 1ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10270 ]
      // 1f2: lload 7
      // 1f4: lxor
      // 1f5: invokedynamic s (IJ)Ljava/lang/String; bsm=dev/krypton/3B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fa: dload 3
      // 1fb: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 798 ]
      // 1fe: dadd
      // 1ff: lload 33
      // 201: dup2_x2
      // 202: pop2
      // 203: aload 51
      // 205: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10271 ]
      // 208: lload 7
      // 20a: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20f: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 799 ]
      // 212: dadd
      // 213: dload 9
      // 215: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 800 ]
      // 218: dsub
      // 219: bipush 6
      // 21b: anewarray 178
      // 21e: dup_x2
      // 21f: dup_x2
      // 220: pop
      // 221: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 224: bipush 5
      // 225: swap
      // 226: aastore
      // 227: dup_x2
      // 228: dup_x2
      // 229: pop
      // 22a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 22d: bipush 4
      // 22e: swap
      // 22f: aastore
      // 230: dup_x2
      // 231: dup_x2
      // 232: pop
      // 233: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 236: bipush 3
      // 237: swap
      // 238: aastore
      // 239: dup_x2
      // 23a: dup_x2
      // 23b: pop
      // 23c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 23f: bipush 2
      // 240: swap
      // 241: aastore
      // 242: dup_x1
      // 243: swap
      // 244: bipush 1
      // 245: swap
      // 246: aastore
      // 247: dup_x1
      // 248: swap
      // 249: bipush 0
      // 24a: swap
      // 24b: aastore
      // 24c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10272 ]
      // 24f: lload 7
      // 251: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 256: dstore 5
      // 258: aload 0
      // 259: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10273 ]
      // 25c: lload 7
      // 25e: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/3a; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 263: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10274 ]
      // 266: lload 7
      // 268: invokedynamic Æ (JJ)Ldev/krypton/3a; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26d: if_acmpne 278
      // 270: bipush 1
      // 271: goto 279
      // 274: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 277: athrow
      // 278: bipush 0
      // 279: istore 52
      // 27b: aload 0
      // 27c: lload 29
      // 27e: aload 2
      // 27f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1129 ]
      // 282: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10275 ]
      // 285: lload 7
      // 287: lxor
      // 288: invokedynamic s (IJ)Ljava/lang/String; bsm=dev/krypton/3B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28d: dload 3
      // 28e: dload 5
      // 290: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 801 ]
      // 293: dadd
      // 294: bipush 5
      // 295: anewarray 178
      // 298: dup_x2
      // 299: dup_x2
      // 29a: pop
      // 29b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 29e: bipush 4
      // 29f: swap
      // 2a0: aastore
      // 2a1: dup_x2
      // 2a2: dup_x2
      // 2a3: pop
      // 2a4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2a7: bipush 3
      // 2a8: swap
      // 2a9: aastore
      // 2aa: dup_x1
      // 2ab: swap
      // 2ac: bipush 2
      // 2ad: swap
      // 2ae: aastore
      // 2af: dup_x1
      // 2b0: swap
      // 2b1: bipush 1
      // 2b2: swap
      // 2b3: aastore
      // 2b4: dup_x2
      // 2b5: dup_x2
      // 2b6: pop
      // 2b7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2ba: bipush 0
      // 2bb: swap
      // 2bc: aastore
      // 2bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10276 ]
      // 2c0: lload 7
      // 2c2: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c7: dstore 5
      // 2c9: new dev/krypton/1C
      // 2cc: dup
      // 2cd: dload 3
      // 2ce: dload 5
      // 2d0: dload 9
      // 2d2: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 802 ]
      // 2d5: invokespecial dev/krypton/1C.<init> (DDDD)V
      // 2d8: astore 53
      // 2da: aload 0
      // 2db: lload 25
      // 2dd: aload 2
      // 2de: aload 53
      // 2e0: bipush 3
      // 2e1: anewarray 178
      // 2e4: dup_x1
      // 2e5: swap
      // 2e6: bipush 2
      // 2e7: swap
      // 2e8: aastore
      // 2e9: dup_x1
      // 2ea: swap
      // 2eb: bipush 1
      // 2ec: swap
      // 2ed: aastore
      // 2ee: dup_x2
      // 2ef: dup_x2
      // 2f0: pop
      // 2f1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2f4: bipush 0
      // 2f5: swap
      // 2f6: aastore
      // 2f7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10277 ]
      // 2fa: lload 7
      // 2fc: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 301: aload 0
      // 302: aload 53
      // 304: lload 39
      // 306: bipush 0
      // 307: bipush 3
      // 308: anewarray 178
      // 30b: dup_x1
      // 30c: swap
      // 30d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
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
      // 321: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10278 ]
      // 324: lload 7
      // 326: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32b: astore 54
      // 32d: aload 0
      // 32e: aload 2
      // 32f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1130 ]
      // 332: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10279 ]
      // 335: lload 7
      // 337: lxor
      // 338: invokedynamic s (IJ)Ljava/lang/String; bsm=dev/krypton/3B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33d: aload 54
      // 33f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10280 ]
      // 342: lload 7
      // 344: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 349: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 803 ]
      // 34c: dadd
      // 34d: aload 0
      // 34e: lload 31
      // 350: aload 2
      // 351: aload 54
      // 353: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10281 ]
      // 356: lload 7
      // 358: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35d: aload 54
      // 35f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10282 ]
      // 362: lload 7
      // 364: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 369: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 804 ]
      // 36c: bipush 5
      // 36d: anewarray 178
      // 370: dup_x2
      // 371: dup_x2
      // 372: pop
      // 373: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 376: bipush 4
      // 377: swap
      // 378: aastore
      // 379: dup_x2
      // 37a: dup_x2
      // 37b: pop
      // 37c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 37f: bipush 3
      // 380: swap
      // 381: aastore
      // 382: dup_x2
      // 383: dup_x2
      // 384: pop
      // 385: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 388: bipush 2
      // 389: swap
      // 38a: aastore
      // 38b: dup_x1
      // 38c: swap
      // 38d: bipush 1
      // 38e: swap
      // 38f: aastore
      // 390: dup_x2
      // 391: dup_x2
      // 392: pop
      // 393: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 396: bipush 0
      // 397: swap
      // 398: aastore
      // 399: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10283 ]
      // 39c: lload 7
      // 39e: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a3: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 805 ]
      // 3a6: lload 37
      // 3a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10284 ]
      // 3ab: lload 7
      // 3ad: invokedynamic Æ (JJ)Ldev/krypton/2l; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b2: bipush 7
      // 3b4: anewarray 178
      // 3b7: dup_x1
      // 3b8: swap
      // 3b9: bipush 6
      // 3bb: swap
      // 3bc: aastore
      // 3bd: dup_x2
      // 3be: dup_x2
      // 3bf: pop
      // 3c0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3c3: bipush 5
      // 3c4: swap
      // 3c5: aastore
      // 3c6: dup_x2
      // 3c7: dup_x2
      // 3c8: pop
      // 3c9: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3cc: bipush 4
      // 3cd: swap
      // 3ce: aastore
      // 3cf: dup_x2
      // 3d0: dup_x2
      // 3d1: pop
      // 3d2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3d5: bipush 3
      // 3d6: swap
      // 3d7: aastore
      // 3d8: dup_x2
      // 3d9: dup_x2
      // 3da: pop
      // 3db: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3de: bipush 2
      // 3df: swap
      // 3e0: aastore
      // 3e1: dup_x1
      // 3e2: swap
      // 3e3: bipush 1
      // 3e4: swap
      // 3e5: aastore
      // 3e6: dup_x1
      // 3e7: swap
      // 3e8: bipush 0
      // 3e9: swap
      // 3ea: aastore
      // 3eb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10285 ]
      // 3ee: lload 7
      // 3f0: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f5: aload 0
      // 3f6: aload 2
      // 3f7: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1131 ]
      // 3fa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10286 ]
      // 3fd: lload 7
      // 3ff: lxor
      // 400: invokedynamic s (IJ)Ljava/lang/String; bsm=dev/krypton/3B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 405: new dev/krypton/1C
      // 408: dup
      // 409: aload 54
      // 40b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10287 ]
      // 40e: lload 7
      // 410: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 415: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 806 ]
      // 418: dsub
      // 419: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 807 ]
      // 41c: dsub
      // 41d: aload 54
      // 41f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10288 ]
      // 422: lload 7
      // 424: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 429: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 808 ]
      // 42c: dadd
      // 42d: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 809 ]
      // 430: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 810 ]
      // 433: invokespecial dev/krypton/1C.<init> (DDDD)V
      // 436: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10289 ]
      // 439: lload 7
      // 43b: invokedynamic Æ (JJ)[Ljava/lang/String; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 440: iload 52
      // 442: iload 50
      // 444: ifne 452
      // 447: ifeq 455
      // 44a: goto 451
      // 44d: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 450: athrow
      // 451: bipush 0
      // 452: goto 456
      // 455: bipush 1
      // 456: aload 0
      // 457: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10290 ]
      // 45a: lload 7
      // 45c: invokedynamic h (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 461: lload 35
      // 463: dup2_x2
      // 464: pop2
      // 465: aload 0
      // 466: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10291 ]
      // 469: lload 7
      // 46b: invokedynamic h (Ljava/lang/Object;JJ)[Ljava/lang/Runnable; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 470: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 811 ]
      // 473: bipush 9
      // 475: anewarray 178
      // 478: dup_x2
      // 479: dup_x2
      // 47a: pop
      // 47b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 47e: bipush 8
      // 480: swap
      // 481: aastore
      // 482: dup_x1
      // 483: swap
      // 484: bipush 7
      // 486: swap
      // 487: aastore
      // 488: dup_x2
      // 489: dup_x2
      // 48a: pop
      // 48b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 48e: bipush 6
      // 490: swap
      // 491: aastore
      // 492: dup_x2
      // 493: dup_x2
      // 494: pop
      // 495: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 498: bipush 5
      // 499: swap
      // 49a: aastore
      // 49b: dup_x1
      // 49c: swap
      // 49d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4a0: bipush 4
      // 4a1: swap
      // 4a2: aastore
      // 4a3: dup_x1
      // 4a4: swap
      // 4a5: bipush 3
      // 4a6: swap
      // 4a7: aastore
      // 4a8: dup_x1
      // 4a9: swap
      // 4aa: bipush 2
      // 4ab: swap
      // 4ac: aastore
      // 4ad: dup_x1
      // 4ae: swap
      // 4af: bipush 1
      // 4b0: swap
      // 4b1: aastore
      // 4b2: dup_x1
      // 4b3: swap
      // 4b4: bipush 0
      // 4b5: swap
      // 4b6: aastore
      // 4b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10292 ]
      // 4ba: lload 7
      // 4bc: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c1: aload 0
      // 4c2: aload 2
      // 4c3: aload 54
      // 4c5: lload 41
      // 4c7: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 812 ]
      // 4ca: bipush 4
      // 4cb: anewarray 178
      // 4ce: dup_x2
      // 4cf: dup_x2
      // 4d0: pop
      // 4d1: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4d4: bipush 3
      // 4d5: swap
      // 4d6: aastore
      // 4d7: dup_x2
      // 4d8: dup_x2
      // 4d9: pop
      // 4da: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4dd: bipush 2
      // 4de: swap
      // 4df: aastore
      // 4e0: dup_x1
      // 4e1: swap
      // 4e2: bipush 1
      // 4e3: swap
      // 4e4: aastore
      // 4e5: dup_x1
      // 4e6: swap
      // 4e7: bipush 0
      // 4e8: swap
      // 4e9: aastore
      // 4ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10293 ]
      // 4ed: lload 7
      // 4ef: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f4: aload 0
      // 4f5: aload 2
      // 4f6: aload 53
      // 4f8: bipush 1
      // 4f9: lload 15
      // 4fb: bipush 3
      // 4fc: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1132 ]
      // 4ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10294 ]
      // 502: lload 7
      // 504: lxor
      // 505: invokedynamic s (IJ)Ljava/lang/String; bsm=dev/krypton/3B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1133 ]
      // 50d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10295 ]
      // 510: lload 7
      // 512: lxor
      // 513: invokedynamic s (IJ)Ljava/lang/String; bsm=dev/krypton/3B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 518: aload 0
      // 519: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10296 ]
      // 51c: lload 7
      // 51e: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/3_; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 523: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1134 ]
      // 526: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10297 ]
      // 529: lload 7
      // 52b: lxor
      // 52c: invokedynamic s (IJ)Ljava/lang/String; bsm=dev/krypton/3B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 531: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 813 ]
      // 534: bipush 10
      // 536: anewarray 178
      // 539: dup_x2
      // 53a: dup_x2
      // 53b: pop
      // 53c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 53f: bipush 9
      // 541: swap
      // 542: aastore
      // 543: dup_x1
      // 544: swap
      // 545: bipush 8
      // 547: swap
      // 548: aastore
      // 549: dup_x1
      // 54a: swap
      // 54b: bipush 7
      // 54d: swap
      // 54e: aastore
      // 54f: dup_x1
      // 550: swap
      // 551: bipush 6
      // 553: swap
      // 554: aastore
      // 555: dup_x1
      // 556: swap
      // 557: bipush 5
      // 558: swap
      // 559: aastore
      // 55a: dup_x1
      // 55b: swap
      // 55c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 55f: bipush 4
      // 560: swap
      // 561: aastore
      // 562: dup_x2
      // 563: dup_x2
      // 564: pop
      // 565: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 568: bipush 3
      // 569: swap
      // 56a: aastore
      // 56b: dup_x1
      // 56c: swap
      // 56d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 570: bipush 2
      // 571: swap
      // 572: aastore
      // 573: dup_x1
      // 574: swap
      // 575: bipush 1
      // 576: swap
      // 577: aastore
      // 578: dup_x1
      // 579: swap
      // 57a: bipush 0
      // 57b: swap
      // 57c: aastore
      // 57d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10298 ]
      // 580: lload 7
      // 582: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 587: aload 0
      // 588: aload 2
      // 589: aload 53
      // 58b: bipush 2
      // 58c: lload 15
      // 58e: bipush 3
      // 58f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1135 ]
      // 592: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10299 ]
      // 595: lload 7
      // 597: lxor
      // 598: invokedynamic s (IJ)Ljava/lang/String; bsm=dev/krypton/3B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1136 ]
      // 5a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10300 ]
      // 5a3: lload 7
      // 5a5: lxor
      // 5a6: invokedynamic s (IJ)Ljava/lang/String; bsm=dev/krypton/3B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ab: aload 0
      // 5ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10301 ]
      // 5af: lload 7
      // 5b1: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/3_; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b6: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1137 ]
      // 5b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10302 ]
      // 5bc: lload 7
      // 5be: lxor
      // 5bf: invokedynamic s (IJ)Ljava/lang/String; bsm=dev/krypton/3B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c4: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 814 ]
      // 5c7: bipush 10
      // 5c9: anewarray 178
      // 5cc: dup_x2
      // 5cd: dup_x2
      // 5ce: pop
      // 5cf: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5d2: bipush 9
      // 5d4: swap
      // 5d5: aastore
      // 5d6: dup_x1
      // 5d7: swap
      // 5d8: bipush 8
      // 5da: swap
      // 5db: aastore
      // 5dc: dup_x1
      // 5dd: swap
      // 5de: bipush 7
      // 5e0: swap
      // 5e1: aastore
      // 5e2: dup_x1
      // 5e3: swap
      // 5e4: bipush 6
      // 5e6: swap
      // 5e7: aastore
      // 5e8: dup_x1
      // 5e9: swap
      // 5ea: bipush 5
      // 5eb: swap
      // 5ec: aastore
      // 5ed: dup_x1
      // 5ee: swap
      // 5ef: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 5f2: bipush 4
      // 5f3: swap
      // 5f4: aastore
      // 5f5: dup_x2
      // 5f6: dup_x2
      // 5f7: pop
      // 5f8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5fb: bipush 3
      // 5fc: swap
      // 5fd: aastore
      // 5fe: dup_x1
      // 5ff: swap
      // 600: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 603: bipush 2
      // 604: swap
      // 605: aastore
      // 606: dup_x1
      // 607: swap
      // 608: bipush 1
      // 609: swap
      // 60a: aastore
      // 60b: dup_x1
      // 60c: swap
      // 60d: bipush 0
      // 60e: swap
      // 60f: aastore
      // 610: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10303 ]
      // 613: lload 7
      // 615: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61a: aload 0
      // 61b: lload 29
      // 61d: aload 2
      // 61e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1138 ]
      // 621: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10304 ]
      // 624: lload 7
      // 626: lxor
      // 627: invokedynamic s (IJ)Ljava/lang/String; bsm=dev/krypton/3B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62c: aload 53
      // 62e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10305 ]
      // 631: lload 7
      // 633: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 638: aload 53
      // 63a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10306 ]
      // 63d: lload 7
      // 63f: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 644: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 815 ]
      // 647: dadd
      // 648: bipush 5
      // 649: anewarray 178
      // 64c: dup_x2
      // 64d: dup_x2
      // 64e: pop
      // 64f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 652: bipush 4
      // 653: swap
      // 654: aastore
      // 655: dup_x2
      // 656: dup_x2
      // 657: pop
      // 658: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 65b: bipush 3
      // 65c: swap
      // 65d: aastore
      // 65e: dup_x1
      // 65f: swap
      // 660: bipush 2
      // 661: swap
      // 662: aastore
      // 663: dup_x1
      // 664: swap
      // 665: bipush 1
      // 666: swap
      // 667: aastore
      // 668: dup_x2
      // 669: dup_x2
      // 66a: pop
      // 66b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 66e: bipush 0
      // 66f: swap
      // 670: aastore
      // 671: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10307 ]
      // 674: lload 7
      // 676: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67b: dstore 5
      // 67d: aload 0
      // 67e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10308 ]
      // 681: lload 7
      // 683: invokedynamic h (Ljava/lang/Object;JJ)Z bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 688: lload 7
      // 68a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10309 ]
      // 68d: lcmp
      // 68e: ifgt 6a2
      // 691: iload 50
      // 693: ifne 6a2
      // 696: ifeq 6bd
      // 699: goto 6a0
      // 69c: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 69f: athrow
      // 6a0: iload 52
      // 6a2: iload 50
      // 6a4: ifne 6ba
      // 6a7: ifeq 6b9
      // 6aa: goto 6b1
      // 6ad: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 6b0: athrow
      // 6b1: bipush 3
      // 6b2: goto 6be
      // 6b5: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 6b8: athrow
      // 6b9: bipush 2
      // 6ba: goto 6be
      // 6bd: bipush 1
      // 6be: istore 55
      // 6c0: new dev/krypton/1C
      // 6c3: dup
      // 6c4: dload 3
      // 6c5: dload 5
      // 6c7: dload 9
      // 6c9: iload 55
      // 6cb: i2d
      // 6cc: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 816 ]
      // 6cf: dmul
      // 6d0: invokespecial dev/krypton/1C.<init> (DDDD)V
      // 6d3: astore 56
      // 6d5: aload 0
      // 6d6: lload 25
      // 6d8: aload 2
      // 6d9: aload 56
      // 6db: bipush 3
      // 6dc: anewarray 178
      // 6df: dup_x1
      // 6e0: swap
      // 6e1: bipush 2
      // 6e2: swap
      // 6e3: aastore
      // 6e4: dup_x1
      // 6e5: swap
      // 6e6: bipush 1
      // 6e7: swap
      // 6e8: aastore
      // 6e9: dup_x2
      // 6ea: dup_x2
      // 6eb: pop
      // 6ec: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6ef: bipush 0
      // 6f0: swap
      // 6f1: aastore
      // 6f2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10310 ]
      // 6f5: lload 7
      // 6f7: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6fc: aload 0
      // 6fd: aload 2
      // 6fe: aload 56
      // 700: bipush 0
      // 701: iload 55
      // 703: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1139 ]
      // 706: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10311 ]
      // 709: lload 7
      // 70b: lxor
      // 70c: invokedynamic s (IJ)Ljava/lang/String; bsm=dev/krypton/3B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 711: iload 52
      // 713: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10312 ]
      // 716: lload 7
      // 718: lcmp
      // 719: iflt 737
      // 71c: ifeq 734
      // 71f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1140 ]
      // 722: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10313 ]
      // 725: lload 7
      // 727: lxor
      // 728: invokedynamic s (IJ)Ljava/lang/String; bsm=dev/krypton/3B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72d: goto 742
      // 730: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 733: athrow
      // 734: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1141 ]
      // 737: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10314 ]
      // 73a: lload 7
      // 73c: lxor
      // 73d: invokedynamic s (IJ)Ljava/lang/String; bsm=dev/krypton/3B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 742: aconst_null
      // 743: aload 0
      // 744: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10315 ]
      // 747: lload 7
      // 749: invokedynamic h (Ljava/lang/Object;JJ)Z bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74e: aload 0
      // 74f: lload 13
      // 751: invokedynamic run (Ldev/krypton/3B;J)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, dev/krypton/3B.7 (J)V, ()V ]
      // 756: aload 0
      // 757: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10316 ]
      // 75a: lload 7
      // 75c: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 761: astore 43
      // 763: astore 44
      // 765: istore 45
      // 767: astore 46
      // 769: astore 47
      // 76b: lload 11
      // 76d: aload 47
      // 76f: aload 46
      // 771: iload 45
      // 773: aload 44
      // 775: aload 43
      // 777: bipush 11
      // 779: anewarray 178
      // 77c: dup_x1
      // 77d: swap
      // 77e: bipush 10
      // 780: swap
      // 781: aastore
      // 782: dup_x1
      // 783: swap
      // 784: bipush 9
      // 786: swap
      // 787: aastore
      // 788: dup_x1
      // 789: swap
      // 78a: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 78d: bipush 8
      // 78f: swap
      // 790: aastore
      // 791: dup_x1
      // 792: swap
      // 793: bipush 7
      // 795: swap
      // 796: aastore
      // 797: dup_x1
      // 798: swap
      // 799: bipush 6
      // 79b: swap
      // 79c: aastore
      // 79d: dup_x2
      // 79e: dup_x2
      // 79f: pop
      // 7a0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7a3: bipush 5
      // 7a4: swap
      // 7a5: aastore
      // 7a6: dup_x1
      // 7a7: swap
      // 7a8: bipush 4
      // 7a9: swap
      // 7aa: aastore
      // 7ab: dup_x1
      // 7ac: swap
      // 7ad: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 7b0: bipush 3
      // 7b1: swap
      // 7b2: aastore
      // 7b3: dup_x1
      // 7b4: swap
      // 7b5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 7b8: bipush 2
      // 7b9: swap
      // 7ba: aastore
      // 7bb: dup_x1
      // 7bc: swap
      // 7bd: bipush 1
      // 7be: swap
      // 7bf: aastore
      // 7c0: dup_x1
      // 7c1: swap
      // 7c2: bipush 0
      // 7c3: swap
      // 7c4: aastore
      // 7c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10317 ]
      // 7c8: lload 7
      // 7ca: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7cf: aload 0
      // 7d0: iload 50
      // 7d2: ifne ad5
      // 7d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10318 ]
      // 7d8: lload 7
      // 7da: invokedynamic h (Ljava/lang/Object;JJ)Z bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7df: ifeq ad4
      // 7e2: goto 7e9
      // 7e5: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 7e8: athrow
      // 7e9: aload 0
      // 7ea: aload 2
      // 7eb: aload 56
      // 7ed: bipush 1
      // 7ee: iload 55
      // 7f0: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1142 ]
      // 7f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10319 ]
      // 7f6: lload 7
      // 7f8: lxor
      // 7f9: invokedynamic s (IJ)Ljava/lang/String; bsm=dev/krypton/3B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7fe: iload 52
      // 800: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10320 ]
      // 803: lload 7
      // 805: lcmp
      // 806: iflt 82b
      // 809: ifeq 828
      // 80c: goto 813
      // 80f: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 812: athrow
      // 813: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1143 ]
      // 816: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10321 ]
      // 819: lload 7
      // 81b: lxor
      // 81c: invokedynamic s (IJ)Ljava/lang/String; bsm=dev/krypton/3B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 821: goto 836
      // 824: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 827: athrow
      // 828: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1144 ]
      // 82b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10322 ]
      // 82e: lload 7
      // 830: lxor
      // 831: invokedynamic s (IJ)Ljava/lang/String; bsm=dev/krypton/3B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 836: aload 0
      // 837: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10323 ]
      // 83a: lload 7
      // 83c: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/3_; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 841: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1145 ]
      // 844: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10324 ]
      // 847: lload 7
      // 849: lxor
      // 84a: invokedynamic s (IJ)Ljava/lang/String; bsm=dev/krypton/3B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84f: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 817 ]
      // 852: dstore 43
      // 854: astore 45
      // 856: astore 46
      // 858: astore 47
      // 85a: astore 48
      // 85c: istore 49
      // 85e: lload 15
      // 860: iload 49
      // 862: aload 48
      // 864: aload 47
      // 866: aload 46
      // 868: aload 45
      // 86a: dload 43
      // 86c: bipush 10
      // 86e: anewarray 178
      // 871: dup_x2
      // 872: dup_x2
      // 873: pop
      // 874: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 877: bipush 9
      // 879: swap
      // 87a: aastore
      // 87b: dup_x1
      // 87c: swap
      // 87d: bipush 8
      // 87f: swap
      // 880: aastore
      // 881: dup_x1
      // 882: swap
      // 883: bipush 7
      // 885: swap
      // 886: aastore
      // 887: dup_x1
      // 888: swap
      // 889: bipush 6
      // 88b: swap
      // 88c: aastore
      // 88d: dup_x1
      // 88e: swap
      // 88f: bipush 5
      // 890: swap
      // 891: aastore
      // 892: dup_x1
      // 893: swap
      // 894: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 897: bipush 4
      // 898: swap
      // 899: aastore
      // 89a: dup_x2
      // 89b: dup_x2
      // 89c: pop
      // 89d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 8a0: bipush 3
      // 8a1: swap
      // 8a2: aastore
      // 8a3: dup_x1
      // 8a4: swap
      // 8a5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 8a8: bipush 2
      // 8a9: swap
      // 8aa: aastore
      // 8ab: dup_x1
      // 8ac: swap
      // 8ad: bipush 1
      // 8ae: swap
      // 8af: aastore
      // 8b0: dup_x1
      // 8b1: swap
      // 8b2: bipush 0
      // 8b3: swap
      // 8b4: aastore
      // 8b5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10325 ]
      // 8b8: lload 7
      // 8ba: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8bf: iload 52
      // 8c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10326 ]
      // 8c4: lload 7
      // 8c6: lcmp
      // 8c7: iflt 8eb
      // 8ca: iload 50
      // 8cc: ifne 8eb
      // 8cf: ifeq ad4
      // 8d2: goto 8d9
      // 8d5: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 8d8: athrow
      // 8d9: aload 0
      // 8da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10327 ]
      // 8dd: lload 7
      // 8df: invokedynamic h (Ljava/lang/Object;JJ)Z bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e4: goto 8eb
      // 8e7: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 8ea: athrow
      // 8eb: ifeq 903
      // 8ee: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1146 ]
      // 8f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10328 ]
      // 8f4: lload 7
      // 8f6: lxor
      // 8f7: invokedynamic s (IJ)Ljava/lang/String; bsm=dev/krypton/3B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8fc: goto 911
      // 8ff: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 902: athrow
      // 903: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1147 ]
      // 906: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10329 ]
      // 909: lload 7
      // 90b: lxor
      // 90c: invokedynamic s (IJ)Ljava/lang/String; bsm=dev/krypton/3B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 911: astore 57
      // 913: aload 0
      // 914: aload 2
      // 915: aload 57
      // 917: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 818 ]
      // 91a: lload 23
      // 91c: bipush 4
      // 91d: anewarray 178
      // 920: dup_x2
      // 921: dup_x2
      // 922: pop
      // 923: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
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
      // 932: dup_x1
      // 933: swap
      // 934: bipush 1
      // 935: swap
      // 936: aastore
      // 937: dup_x1
      // 938: swap
      // 939: bipush 0
      // 93a: swap
      // 93b: aastore
      // 93c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10330 ]
      // 93f: lload 7
      // 941: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 946: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 819 ]
      // 949: dadd
      // 94a: dstore 58
      // 94c: aload 0
      // 94d: aload 2
      // 94e: aload 56
      // 950: bipush 2
      // 951: lload 15
      // 953: iload 55
      // 955: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1148 ]
      // 958: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10331 ]
      // 95b: lload 7
      // 95d: lxor
      // 95e: invokedynamic s (IJ)Ljava/lang/String; bsm=dev/krypton/3B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 963: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1149 ]
      // 966: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10332 ]
      // 969: lload 7
      // 96b: lxor
      // 96c: invokedynamic s (IJ)Ljava/lang/String; bsm=dev/krypton/3B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 971: aload 0
      // 972: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10333 ]
      // 975: lload 7
      // 977: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/3_; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1150 ]
      // 97f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10334 ]
      // 982: lload 7
      // 984: lxor
      // 985: invokedynamic s (IJ)Ljava/lang/String; bsm=dev/krypton/3B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 98a: dload 58
      // 98c: bipush 10
      // 98e: anewarray 178
      // 991: dup_x2
      // 992: dup_x2
      // 993: pop
      // 994: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 997: bipush 9
      // 999: swap
      // 99a: aastore
      // 99b: dup_x1
      // 99c: swap
      // 99d: bipush 8
      // 99f: swap
      // 9a0: aastore
      // 9a1: dup_x1
      // 9a2: swap
      // 9a3: bipush 7
      // 9a5: swap
      // 9a6: aastore
      // 9a7: dup_x1
      // 9a8: swap
      // 9a9: bipush 6
      // 9ab: swap
      // 9ac: aastore
      // 9ad: dup_x1
      // 9ae: swap
      // 9af: bipush 5
      // 9b0: swap
      // 9b1: aastore
      // 9b2: dup_x1
      // 9b3: swap
      // 9b4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 9b7: bipush 4
      // 9b8: swap
      // 9b9: aastore
      // 9ba: dup_x2
      // 9bb: dup_x2
      // 9bc: pop
      // 9bd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9c0: bipush 3
      // 9c1: swap
      // 9c2: aastore
      // 9c3: dup_x1
      // 9c4: swap
      // 9c5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 9c8: bipush 2
      // 9c9: swap
      // 9ca: aastore
      // 9cb: dup_x1
      // 9cc: swap
      // 9cd: bipush 1
      // 9ce: swap
      // 9cf: aastore
      // 9d0: dup_x1
      // 9d1: swap
      // 9d2: bipush 0
      // 9d3: swap
      // 9d4: aastore
      // 9d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10335 ]
      // 9d8: lload 7
      // 9da: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9df: aload 0
      // 9e0: aload 56
      // 9e2: lload 39
      // 9e4: bipush 2
      // 9e5: bipush 3
      // 9e6: anewarray 178
      // 9e9: dup_x1
      // 9ea: swap
      // 9eb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 9ee: bipush 2
      // 9ef: swap
      // 9f0: aastore
      // 9f1: dup_x2
      // 9f2: dup_x2
      // 9f3: pop
      // 9f4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9f7: bipush 1
      // 9f8: swap
      // 9f9: aastore
      // 9fa: dup_x1
      // 9fb: swap
      // 9fc: bipush 0
      // 9fd: swap
      // 9fe: aastore
      // 9ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10336 ]
      // a02: lload 7
      // a04: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a09: astore 60
      // a0b: aload 0
      // a0c: aload 2
      // a0d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1151 ]
      // a10: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10337 ]
      // a13: lload 7
      // a15: lxor
      // a16: invokedynamic s (IJ)Ljava/lang/String; bsm=dev/krypton/3B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a1b: aload 57
      // a1d: aload 60
      // a1f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10338 ]
      // a22: lload 7
      // a24: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a29: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 820 ]
      // a2c: dsub
      // a2d: aload 60
      // a2f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10339 ]
      // a32: lload 7
      // a34: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a39: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 821 ]
      // a3c: dadd
      // a3d: aload 60
      // a3f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10340 ]
      // a42: lload 7
      // a44: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a49: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 822 ]
      // a4c: dsub
      // a4d: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 823 ]
      // a50: bipush 0
      // a51: bipush 1
      // a52: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10341 ]
      // a55: lload 7
      // a57: invokedynamic Æ (JJ)Ldev/krypton/2l; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a5c: aload 0
      // a5d: lload 27
      // a5f: invokedynamic run (Ldev/krypton/3B;J)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, dev/krypton/3B.9 (J)V, ()V ]
      // a64: lload 19
      // a66: dup2_x1
      // a67: pop2
      // a68: bipush 12
      // a6a: anewarray 178
      // a6d: dup_x1
      // a6e: swap
      // a6f: bipush 11
      // a71: swap
      // a72: aastore
      // a73: dup_x2
      // a74: dup_x2
      // a75: pop
      // a76: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a79: bipush 10
      // a7b: swap
      // a7c: aastore
      // a7d: dup_x1
      // a7e: swap
      // a7f: bipush 9
      // a81: swap
      // a82: aastore
      // a83: dup_x1
      // a84: swap
      // a85: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // a88: bipush 8
      // a8a: swap
      // a8b: aastore
      // a8c: dup_x1
      // a8d: swap
      // a8e: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // a91: bipush 7
      // a93: swap
      // a94: aastore
      // a95: dup_x2
      // a96: dup_x2
      // a97: pop
      // a98: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // a9b: bipush 6
      // a9d: swap
      // a9e: aastore
      // a9f: dup_x2
      // aa0: dup_x2
      // aa1: pop
      // aa2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // aa5: bipush 5
      // aa6: swap
      // aa7: aastore
      // aa8: dup_x2
      // aa9: dup_x2
      // aaa: pop
      // aab: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // aae: bipush 4
      // aaf: swap
      // ab0: aastore
      // ab1: dup_x2
      // ab2: dup_x2
      // ab3: pop
      // ab4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // ab7: bipush 3
      // ab8: swap
      // ab9: aastore
      // aba: dup_x1
      // abb: swap
      // abc: bipush 2
      // abd: swap
      // abe: aastore
      // abf: dup_x1
      // ac0: swap
      // ac1: bipush 1
      // ac2: swap
      // ac3: aastore
      // ac4: dup_x1
      // ac5: swap
      // ac6: bipush 0
      // ac7: swap
      // ac8: aastore
      // ac9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10342 ]
      // acc: lload 7
      // ace: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ad3: pop2
      // ad4: aload 0
      // ad5: aload 2
      // ad6: iload 52
      // ad8: lload 7
      // ada: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10343 ]
      // add: lcmp
      // ade: ifge afc
      // ae1: ifeq af9
      // ae4: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1152 ]
      // ae7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10344 ]
      // aea: lload 7
      // aec: lxor
      // aed: invokedynamic s (IJ)Ljava/lang/String; bsm=dev/krypton/3B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // af2: goto b07
      // af5: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // af8: athrow
      // af9: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1153 ]
      // afc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10345 ]
      // aff: lload 7
      // b01: lxor
      // b02: invokedynamic s (IJ)Ljava/lang/String; bsm=dev/krypton/3B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b07: dload 3
      // b08: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10346 ]
      // b0b: lload 7
      // b0d: lcmp
      // b0e: iflt b1a
      // b11: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 824 ]
      // b14: iload 50
      // b16: ifne c63
      // b19: dadd
      // b1a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10347 ]
      // b1d: lload 7
      // b1f: lcmp
      // b20: ifle c5d
      // b23: lload 33
      // b25: dup2_x2
      // b26: pop2
      // b27: aload 56
      // b29: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10348 ]
      // b2c: lload 7
      // b2e: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b33: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 825 ]
      // b36: dadd
      // b37: dload 9
      // b39: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 826 ]
      // b3c: dsub
      // b3d: bipush 6
      // b3f: anewarray 178
      // b42: dup_x2
      // b43: dup_x2
      // b44: pop
      // b45: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // b48: bipush 5
      // b49: swap
      // b4a: aastore
      // b4b: dup_x2
      // b4c: dup_x2
      // b4d: pop
      // b4e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // b51: bipush 4
      // b52: swap
      // b53: aastore
      // b54: dup_x2
      // b55: dup_x2
      // b56: pop
      // b57: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // b5a: bipush 3
      // b5b: swap
      // b5c: aastore
      // b5d: dup_x2
      // b5e: dup_x2
      // b5f: pop
      // b60: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // b63: bipush 2
      // b64: swap
      // b65: aastore
      // b66: dup_x1
      // b67: swap
      // b68: bipush 1
      // b69: swap
      // b6a: aastore
      // b6b: dup_x1
      // b6c: swap
      // b6d: bipush 0
      // b6e: swap
      // b6f: aastore
      // b70: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10349 ]
      // b73: lload 7
      // b75: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b7a: dstore 5
      // b7c: aload 0
      // b7d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10350 ]
      // b80: lload 7
      // b82: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b87: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10351 ]
      // b8a: lload 7
      // b8c: invokedynamic e (Ljava/lang/Object;JJ)Z bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b91: ifne c48
      // b94: aload 0
      // b95: aload 2
      // b96: aload 0
      // b97: aload 2
      // b98: aload 0
      // b99: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10352 ]
      // b9c: lload 7
      // b9e: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ba3: dload 9
      // ba5: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 827 ]
      // ba8: dsub
      // ba9: lload 21
      // bab: dup2_x2
      // bac: pop2
      // bad: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 828 ]
      // bb0: bipush 5
      // bb1: anewarray 178
      // bb4: dup_x2
      // bb5: dup_x2
      // bb6: pop
      // bb7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // bba: bipush 4
      // bbb: swap
      // bbc: aastore
      // bbd: dup_x2
      // bbe: dup_x2
      // bbf: pop
      // bc0: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // bc3: bipush 3
      // bc4: swap
      // bc5: aastore
      // bc6: dup_x2
      // bc7: dup_x2
      // bc8: pop
      // bc9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // bcc: bipush 2
      // bcd: swap
      // bce: aastore
      // bcf: dup_x1
      // bd0: swap
      // bd1: bipush 1
      // bd2: swap
      // bd3: aastore
      // bd4: dup_x1
      // bd5: swap
      // bd6: bipush 0
      // bd7: swap
      // bd8: aastore
      // bd9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10353 ]
      // bdc: lload 7
      // bde: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // be3: dload 3
      // be4: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 829 ]
      // be7: dadd
      // be8: dload 5
      // bea: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 830 ]
      // bed: dadd
      // bee: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 831 ]
      // bf1: lload 37
      // bf3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10354 ]
      // bf6: lload 7
      // bf8: invokedynamic Æ (JJ)Ldev/krypton/2l; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bfd: bipush 7
      // bff: anewarray 178
      // c02: dup_x1
      // c03: swap
      // c04: bipush 6
      // c06: swap
      // c07: aastore
      // c08: dup_x2
      // c09: dup_x2
      // c0a: pop
      // c0b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // c0e: bipush 5
      // c0f: swap
      // c10: aastore
      // c11: dup_x2
      // c12: dup_x2
      // c13: pop
      // c14: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // c17: bipush 4
      // c18: swap
      // c19: aastore
      // c1a: dup_x2
      // c1b: dup_x2
      // c1c: pop
      // c1d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // c20: bipush 3
      // c21: swap
      // c22: aastore
      // c23: dup_x2
      // c24: dup_x2
      // c25: pop
      // c26: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // c29: bipush 2
      // c2a: swap
      // c2b: aastore
      // c2c: dup_x1
      // c2d: swap
      // c2e: bipush 1
      // c2f: swap
      // c30: aastore
      // c31: dup_x1
      // c32: swap
      // c33: bipush 0
      // c34: swap
      // c35: aastore
      // c36: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10355 ]
      // c39: lload 7
      // c3b: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c40: dload 5
      // c42: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 832 ]
      // c45: dadd
      // c46: dstore 5
      // c48: aload 0
      // c49: aload 2
      // c4a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1154 ]
      // c4d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10356 ]
      // c50: lload 7
      // c52: lxor
      // c53: invokedynamic s (IJ)Ljava/lang/String; bsm=dev/krypton/3B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c58: dload 3
      // c59: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 833 ]
      // c5c: dadd
      // c5d: dload 5
      // c5f: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 834 ]
      // c62: dadd
      // c63: dload 9
      // c65: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 835 ]
      // c68: dsub
      // c69: dstore 43
      // c6b: dstore 45
      // c6d: dstore 47
      // c6f: lload 33
      // c71: dload 47
      // c73: dload 45
      // c75: dload 43
      // c77: bipush 6
      // c79: anewarray 178
      // c7c: dup_x2
      // c7d: dup_x2
      // c7e: pop
      // c7f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // c82: bipush 5
      // c83: swap
      // c84: aastore
      // c85: dup_x2
      // c86: dup_x2
      // c87: pop
      // c88: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // c8b: bipush 4
      // c8c: swap
      // c8d: aastore
      // c8e: dup_x2
      // c8f: dup_x2
      // c90: pop
      // c91: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // c94: bipush 3
      // c95: swap
      // c96: aastore
      // c97: dup_x2
      // c98: dup_x2
      // c99: pop
      // c9a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // c9d: bipush 2
      // c9e: swap
      // c9f: aastore
      // ca0: dup_x1
      // ca1: swap
      // ca2: bipush 1
      // ca3: swap
      // ca4: aastore
      // ca5: dup_x1
      // ca6: swap
      // ca7: bipush 0
      // ca8: swap
      // ca9: aastore
      // caa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10357 ]
      // cad: lload 7
      // caf: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cb4: dreturn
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
      // 002: bipush 6
      // 004: aaload
      // 005: checkcast java/lang/String
      // 008: astore 12
      // 00a: dup
      // 00b: bipush 4
      // 00c: aaload
      // 00d: checkcast java/lang/Integer
      // 010: invokevirtual java/lang/Integer.intValue ()I
      // 013: istore 4
      // 015: dup
      // 016: bipush 1
      // 017: aaload
      // 018: checkcast dev/krypton/1C
      // 01b: astore 3
      // 01c: dup
      // 01d: bipush 9
      // 01f: aaload
      // 020: checkcast java/lang/Double
      // 023: invokevirtual java/lang/Double.doubleValue ()D
      // 026: dstore 9
      // 028: dup
      // 029: bipush 8
      // 02b: aaload
      // 02c: checkcast java/lang/String
      // 02f: astore 2
      // 030: dup
      // 031: bipush 0
      // 032: aaload
      // 033: checkcast dev/krypton/3h
      // 036: astore 13
      // 038: dup
      // 039: bipush 5
      // 03a: aaload
      // 03b: checkcast java/lang/String
      // 03e: astore 8
      // 040: dup
      // 041: bipush 3
      // 042: aaload
      // 043: checkcast java/lang/Long
      // 046: invokevirtual java/lang/Long.longValue ()J
      // 049: lstore 5
      // 04b: dup
      // 04c: bipush 7
      // 04e: aaload
      // 04f: checkcast dev/krypton/3_
      // 052: astore 11
      // 054: dup
      // 055: bipush 2
      // 056: aaload
      // 057: checkcast java/lang/Integer
      // 05a: invokevirtual java/lang/Integer.intValue ()I
      // 05d: istore 7
      // 05f: pop
      // 060: getstatic dev/krypton/3B.a J
      // 063: lload 5
      // 065: lxor
      // 066: lstore 5
      // 068: lload 5
      // 06a: dup2
      // 06b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10358 ]
      // 06e: lxor
      // 06f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10359 ]
      // 072: land
      // 073: lstore 14
      // 075: dup2
      // 076: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10360 ]
      // 079: lxor
      // 07a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10361 ]
      // 07d: land
      // 07e: lstore 16
      // 080: dup2
      // 081: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10362 ]
      // 084: lxor
      // 085: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10363 ]
      // 088: land
      // 089: lstore 18
      // 08b: dup2
      // 08c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10364 ]
      // 08f: lxor
      // 090: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10365 ]
      // 093: land
      // 094: lstore 20
      // 096: dup2
      // 097: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10366 ]
      // 09a: lxor
      // 09b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10367 ]
      // 09e: land
      // 09f: lstore 22
      // 0a1: dup2
      // 0a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10368 ]
      // 0a5: lxor
      // 0a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10369 ]
      // 0a9: land
      // 0aa: lstore 24
      // 0ac: dup2
      // 0ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10370 ]
      // 0b0: lxor
      // 0b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10371 ]
      // 0b4: land
      // 0b5: lstore 26
      // 0b7: dup2
      // 0b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10372 ]
      // 0bb: lxor
      // 0bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10373 ]
      // 0bf: land
      // 0c0: lstore 28
      // 0c2: pop2
      // 0c3: aload 0
      // 0c4: aload 3
      // 0c5: lload 24
      // 0c7: iload 7
      // 0c9: bipush 3
      // 0ca: anewarray 178
      // 0cd: dup_x1
      // 0ce: swap
      // 0cf: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0d2: bipush 2
      // 0d3: swap
      // 0d4: aastore
      // 0d5: dup_x2
      // 0d6: dup_x2
      // 0d7: pop
      // 0d8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0db: bipush 1
      // 0dc: swap
      // 0dd: aastore
      // 0de: dup_x1
      // 0df: swap
      // 0e0: bipush 0
      // 0e1: swap
      // 0e2: aastore
      // 0e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10374 ]
      // 0e6: lload 5
      // 0e8: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: astore 38
      // 0ef: invokestatic dev/krypton/1Z.5 ()I
      // 0f2: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 836 ]
      // 0f5: dstore 39
      // 0f7: istore 37
      // 0f9: aload 0
      // 0fa: aload 13
      // 0fc: iload 37
      // 0fe: ifeq 2d4
      // 101: aload 12
      // 103: aload 38
      // 105: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10375 ]
      // 108: lload 5
      // 10a: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 837 ]
      // 112: dadd
      // 113: aload 0
      // 114: lload 18
      // 116: aload 13
      // 118: aload 38
      // 11a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10376 ]
      // 11d: lload 5
      // 11f: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: aload 38
      // 126: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10377 ]
      // 129: lload 5
      // 12b: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 838 ]
      // 133: bipush 5
      // 134: anewarray 178
      // 137: dup_x2
      // 138: dup_x2
      // 139: pop
      // 13a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 13d: bipush 4
      // 13e: swap
      // 13f: aastore
      // 140: dup_x2
      // 141: dup_x2
      // 142: pop
      // 143: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 146: bipush 3
      // 147: swap
      // 148: aastore
      // 149: dup_x2
      // 14a: dup_x2
      // 14b: pop
      // 14c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 14f: bipush 2
      // 150: swap
      // 151: aastore
      // 152: dup_x1
      // 153: swap
      // 154: bipush 1
      // 155: swap
      // 156: aastore
      // 157: dup_x2
      // 158: dup_x2
      // 159: pop
      // 15a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 15d: bipush 0
      // 15e: swap
      // 15f: aastore
      // 160: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10378 ]
      // 163: lload 5
      // 165: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16a: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 839 ]
      // 16d: lload 20
      // 16f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10379 ]
      // 172: lload 5
      // 174: invokedynamic Æ (JJ)Ldev/krypton/2l; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: bipush 7
      // 17b: anewarray 178
      // 17e: dup_x1
      // 17f: swap
      // 180: bipush 6
      // 182: swap
      // 183: aastore
      // 184: dup_x2
      // 185: dup_x2
      // 186: pop
      // 187: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 18a: bipush 5
      // 18b: swap
      // 18c: aastore
      // 18d: dup_x2
      // 18e: dup_x2
      // 18f: pop
      // 190: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 193: bipush 4
      // 194: swap
      // 195: aastore
      // 196: dup_x2
      // 197: dup_x2
      // 198: pop
      // 199: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 19c: bipush 3
      // 19d: swap
      // 19e: aastore
      // 19f: dup_x2
      // 1a0: dup_x2
      // 1a1: pop
      // 1a2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1a5: bipush 2
      // 1a6: swap
      // 1a7: aastore
      // 1a8: dup_x1
      // 1a9: swap
      // 1aa: bipush 1
      // 1ab: swap
      // 1ac: aastore
      // 1ad: dup_x1
      // 1ae: swap
      // 1af: bipush 0
      // 1b0: swap
      // 1b1: aastore
      // 1b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10380 ]
      // 1b5: lload 5
      // 1b7: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bc: aload 11
      // 1be: lload 22
      // 1c0: aload 2
      // 1c1: bipush 2
      // 1c2: anewarray 178
      // 1c5: dup_x1
      // 1c6: swap
      // 1c7: bipush 1
      // 1c8: swap
      // 1c9: aastore
      // 1ca: dup_x2
      // 1cb: dup_x2
      // 1cc: pop
      // 1cd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1d0: bipush 0
      // 1d1: swap
      // 1d2: aastore
      // 1d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10381 ]
      // 1d6: lload 5
      // 1d8: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dd: aload 11
      // 1df: lload 16
      // 1e1: aload 13
      // 1e3: aload 38
      // 1e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10382 ]
      // 1e8: lload 5
      // 1ea: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ef: dload 39
      // 1f1: dadd
      // 1f2: aload 13
      // 1f4: aload 38
      // 1f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10383 ]
      // 1f9: lload 5
      // 1fb: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 200: aload 38
      // 202: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10384 ]
      // 205: lload 5
      // 207: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20c: lload 14
      // 20e: dup2_x2
      // 20f: pop2
      // 210: bipush 3
      // 211: anewarray 178
      // 214: dup_x2
      // 215: dup_x2
      // 216: pop
      // 217: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 21a: bipush 2
      // 21b: swap
      // 21c: aastore
      // 21d: dup_x2
      // 21e: dup_x2
      // 21f: pop
      // 220: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 223: bipush 1
      // 224: swap
      // 225: aastore
      // 226: dup_x2
      // 227: dup_x2
      // 228: pop
      // 229: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 22c: bipush 0
      // 22d: swap
      // 22e: aastore
      // 22f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10385 ]
      // 232: lload 5
      // 234: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 239: aload 38
      // 23b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10386 ]
      // 23e: lload 5
      // 240: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 245: dload 39
      // 247: dsub
      // 248: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 840 ]
      // 24b: dsub
      // 24c: dload 9
      // 24e: dsub
      // 24f: bipush 5
      // 250: anewarray 178
      // 253: dup_x2
      // 254: dup_x2
      // 255: pop
      // 256: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 259: bipush 4
      // 25a: swap
      // 25b: aastore
      // 25c: dup_x2
      // 25d: dup_x2
      // 25e: pop
      // 25f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 262: bipush 3
      // 263: swap
      // 264: aastore
      // 265: dup_x2
      // 266: dup_x2
      // 267: pop
      // 268: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 26b: bipush 2
      // 26c: swap
      // 26d: aastore
      // 26e: dup_x1
      // 26f: swap
      // 270: bipush 1
      // 271: swap
      // 272: aastore
      // 273: dup_x2
      // 274: dup_x2
      // 275: pop
      // 276: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 279: bipush 0
      // 27a: swap
      // 27b: aastore
      // 27c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10387 ]
      // 27f: lload 5
      // 281: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 286: iload 7
      // 288: iload 4
      // 28a: bipush 1
      // 28b: isub
      // 28c: if_icmpge 2d1
      // 28f: goto 296
      // 292: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 295: athrow
      // 296: aload 0
      // 297: aload 13
      // 299: aload 38
      // 29b: lload 26
      // 29d: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 841 ]
      // 2a0: bipush 4
      // 2a1: anewarray 178
      // 2a4: dup_x2
      // 2a5: dup_x2
      // 2a6: pop
      // 2a7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2aa: bipush 3
      // 2ab: swap
      // 2ac: aastore
      // 2ad: dup_x2
      // 2ae: dup_x2
      // 2af: pop
      // 2b0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2b3: bipush 2
      // 2b4: swap
      // 2b5: aastore
      // 2b6: dup_x1
      // 2b7: swap
      // 2b8: bipush 1
      // 2b9: swap
      // 2ba: aastore
      // 2bb: dup_x1
      // 2bc: swap
      // 2bd: bipush 0
      // 2be: swap
      // 2bf: aastore
      // 2c0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10388 ]
      // 2c3: lload 5
      // 2c5: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ca: goto 2d1
      // 2cd: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 2d0: athrow
      // 2d1: aload 0
      // 2d2: aload 13
      // 2d4: aload 8
      // 2d6: new dev/krypton/1C
      // 2d9: dup
      // 2da: aload 38
      // 2dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10389 ]
      // 2df: lload 5
      // 2e1: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e6: dload 39
      // 2e8: dadd
      // 2e9: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 842 ]
      // 2ec: dsub
      // 2ed: aload 38
      // 2ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10390 ]
      // 2f2: lload 5
      // 2f4: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f9: aload 38
      // 2fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10391 ]
      // 2fe: lload 5
      // 300: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 305: dload 39
      // 307: dsub
      // 308: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 843 ]
      // 30b: dadd
      // 30c: dload 9
      // 30e: dsub
      // 30f: aload 38
      // 311: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10392 ]
      // 314: lload 5
      // 316: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31b: invokespecial dev/krypton/1C.<init> (DDDD)V
      // 31e: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 844 ]
      // 321: aconst_null
      // 322: aload 11
      // 324: aload 0
      // 325: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10393 ]
      // 328: lload 5
      // 32a: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32f: bipush 0
      // 330: istore 30
      // 332: astore 31
      // 334: astore 32
      // 336: astore 33
      // 338: dstore 34
      // 33a: astore 36
      // 33c: lload 28
      // 33e: aload 36
      // 340: dload 34
      // 342: aload 33
      // 344: aload 32
      // 346: aload 31
      // 348: iload 30
      // 34a: bipush 9
      // 34c: anewarray 178
      // 34f: dup_x1
      // 350: swap
      // 351: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 354: bipush 8
      // 356: swap
      // 357: aastore
      // 358: dup_x1
      // 359: swap
      // 35a: bipush 7
      // 35c: swap
      // 35d: aastore
      // 35e: dup_x1
      // 35f: swap
      // 360: bipush 6
      // 362: swap
      // 363: aastore
      // 364: dup_x1
      // 365: swap
      // 366: bipush 5
      // 367: swap
      // 368: aastore
      // 369: dup_x2
      // 36a: dup_x2
      // 36b: pop
      // 36c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 36f: bipush 4
      // 370: swap
      // 371: aastore
      // 372: dup_x1
      // 373: swap
      // 374: bipush 3
      // 375: swap
      // 376: aastore
      // 377: dup_x2
      // 378: dup_x2
      // 379: pop
      // 37a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 37d: bipush 2
      // 37e: swap
      // 37f: aastore
      // 380: dup_x1
      // 381: swap
      // 382: bipush 1
      // 383: swap
      // 384: aastore
      // 385: dup_x1
      // 386: swap
      // 387: bipush 0
      // 388: swap
      // 389: aastore
      // 38a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10394 ]
      // 38d: lload 5
      // 38f: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 394: return
   }

   private void _/* $VF was: 9*/(Object[] var1) {
      long var3 = (Long)var1[0];
      var3 = a ^ var3;
      long var5 = (var3 ^ (long)Constants.cl<"c",10395>()) & (long)Constants.cl<"c",10396>();
      f<"Ê">(this, (3a)var1[1], (long)Constants.cl<"c",10397>(), var3);
      f<"Ê">(this, (String)Constants.cs<"c",6616>(), (long)Constants.cl<"c",10398>(), var3);
      f<"e">(this, new Object[]{var5, null}, (long)Constants.cl<"c",10399>(), var3);
   }

   private void _/* $VF was: 5*/(int param1, int param2, char param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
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
      // 00e: iload 3
      // 00f: i2l
      // 010: bipush 48
      // 012: lshl
      // 013: bipush 48
      // 015: lushr
      // 016: lor
      // 017: getstatic dev/krypton/3B.a J
      // 01a: lxor
      // 01b: lstore 4
      // 01d: lload 4
      // 01f: dup2
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10400 ]
      // 023: lxor
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10401 ]
      // 027: land
      // 028: lstore 6
      // 02a: dup2
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10402 ]
      // 02e: lxor
      // 02f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10403 ]
      // 032: land
      // 033: lstore 8
      // 035: dup2
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10404 ]
      // 039: lxor
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10405 ]
      // 03d: land
      // 03e: lstore 10
      // 040: dup2
      // 041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10406 ]
      // 044: lxor
      // 045: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10407 ]
      // 048: land
      // 049: lstore 12
      // 04b: dup2
      // 04c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10408 ]
      // 04f: lxor
      // 050: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10409 ]
      // 053: land
      // 054: lstore 14
      // 056: dup2
      // 057: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10410 ]
      // 05a: lxor
      // 05b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10411 ]
      // 05e: land
      // 05f: lstore 16
      // 061: dup2
      // 062: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10412 ]
      // 065: lxor
      // 066: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10413 ]
      // 069: land
      // 06a: lstore 18
      // 06c: pop2
      // 06d: invokestatic dev/krypton/1Z.5 ()I
      // 070: istore 20
      // 072: aload 0
      // 073: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10414 ]
      // 076: lload 4
      // 078: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/3_; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: lload 8
      // 07f: bipush 1
      // 080: anewarray 178
      // 083: dup_x2
      // 084: dup_x2
      // 085: pop
      // 086: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 089: bipush 0
      // 08a: swap
      // 08b: aastore
      // 08c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10415 ]
      // 08f: lload 4
      // 091: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10416 ]
      // 099: lload 4
      // 09b: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: astore 21
      // 0a2: aload 21
      // 0a4: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 6617 ]
      // 0a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10417 ]
      // 0aa: lload 4
      // 0ac: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: iload 20
      // 0b3: ifeq 111
      // 0b6: ifeq 106
      // 0b9: goto 0c0
      // 0bc: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 0bf: athrow
      // 0c0: aload 21
      // 0c2: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 6618 ]
      // 0c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10418 ]
      // 0c8: lload 4
      // 0ca: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: iload 1
      // 0d0: iflt 111
      // 0d3: iload 20
      // 0d5: ifeq 111
      // 0d8: goto 0df
      // 0db: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 0de: athrow
      // 0df: ifeq 106
      // 0e2: goto 0e9
      // 0e5: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 0e8: athrow
      // 0e9: aload 21
      // 0eb: bipush 1
      // 0ec: aload 21
      // 0ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10419 ]
      // 0f1: lload 4
      // 0f3: invokedynamic e (Ljava/lang/Object;JJ)I bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: bipush 1
      // 0f9: isub
      // 0fa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10420 ]
      // 0fd: lload 4
      // 0ff: invokedynamic e (Ljava/lang/Object;IIJJ)Ljava/lang/String; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: astore 21
      // 106: aload 0
      // 107: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10421 ]
      // 10a: lload 4
      // 10c: invokedynamic h (Ljava/lang/Object;JJ)Z bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: iload 20
      // 113: iload 3
      // 114: iflt 19c
      // 117: ifeq 19a
      // 11a: ifeq 18b
      // 11d: goto 124
      // 120: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 123: athrow
      // 124: aload 21
      // 126: iload 20
      // 128: ifeq 18d
      // 12b: goto 132
      // 12e: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 131: athrow
      // 132: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10422 ]
      // 135: lload 4
      // 137: invokedynamic e (Ljava/lang/Object;JJ)Z bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: ifeq 18b
      // 13f: goto 146
      // 142: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 145: athrow
      // 146: aload 0
      // 147: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1155 ]
      // 14a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10423 ]
      // 14d: lload 4
      // 14f: lxor
      // 150: invokedynamic s (IJ)Ljava/lang/String; bsm=dev/krypton/3B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: lload 6
      // 157: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1156 ]
      // 15a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10424 ]
      // 15d: lload 4
      // 15f: lxor
      // 160: invokedynamic s (IJ)Ljava/lang/String; bsm=dev/krypton/3B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: bipush 3
      // 166: anewarray 178
      // 169: dup_x1
      // 16a: swap
      // 16b: bipush 2
      // 16c: swap
      // 16d: aastore
      // 16e: dup_x2
      // 16f: dup_x2
      // 170: pop
      // 171: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 174: bipush 1
      // 175: swap
      // 176: aastore
      // 177: dup_x1
      // 178: swap
      // 179: bipush 0
      // 17a: swap
      // 17b: aastore
      // 17c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10425 ]
      // 17f: lload 4
      // 181: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 186: return
      // 187: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 18a: athrow
      // 18b: aload 21
      // 18d: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 6619 ]
      // 190: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10426 ]
      // 193: lload 4
      // 195: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: iload 20
      // 19c: ifeq 219
      // 19f: ifne 218
      // 1a2: goto 1a9
      // 1a5: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 1a8: athrow
      // 1a9: aload 21
      // 1ab: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 6620 ]
      // 1ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10427 ]
      // 1b1: lload 4
      // 1b3: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b8: iload 20
      // 1ba: ifeq 219
      // 1bd: goto 1c4
      // 1c0: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 1c3: athrow
      // 1c4: ifne 218
      // 1c7: goto 1ce
      // 1ca: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 1cd: athrow
      // 1ce: aload 21
      // 1d0: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 6621 ]
      // 1d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10428 ]
      // 1d6: lload 4
      // 1d8: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dd: iload 20
      // 1df: ifeq 219
      // 1e2: goto 1e9
      // 1e5: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 1e8: athrow
      // 1e9: ifne 218
      // 1ec: goto 1f3
      // 1ef: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 1f2: athrow
      // 1f3: aload 21
      // 1f5: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 6622 ]
      // 1f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10429 ]
      // 1fb: lload 4
      // 1fd: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 202: iload 20
      // 204: ifeq 219
      // 207: goto 20e
      // 20a: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 20d: athrow
      // 20e: ifeq 21c
      // 211: goto 218
      // 214: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 217: athrow
      // 218: bipush 1
      // 219: goto 21d
      // 21c: bipush 0
      // 21d: istore 22
      // 21f: bipush 0
      // 220: istore 23
      // 222: iload 23
      // 224: aload 21
      // 226: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10430 ]
      // 229: lload 4
      // 22b: invokedynamic e (Ljava/lang/Object;JJ)I bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 230: if_icmpge 27a
      // 233: iload 22
      // 235: iload 20
      // 237: iload 2
      // 238: ifle 240
      // 23b: ifeq 280
      // 23e: iload 20
      // 240: iload 1
      // 241: ifle 282
      // 244: ifeq 280
      // 247: goto 24e
      // 24a: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 24d: athrow
      // 24e: ifne 27a
      // 251: goto 258
      // 254: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 257: athrow
      // 258: aload 21
      // 25a: iload 23
      // 25c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10431 ]
      // 25f: lload 4
      // 261: invokedynamic e (Ljava/lang/Object;IJJ)C bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 266: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10432 ]
      // 269: lload 4
      // 26b: invokedynamic ç (CJJ)Z bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 270: istore 22
      // 272: iload 20
      // 274: iinc 23 1
      // 277: ifne 222
      // 27a: iload 2
      // 27b: iflt 3ce
      // 27e: iload 22
      // 280: iload 20
      // 282: ifeq 2f3
      // 285: ifeq 2d4
      // 288: goto 28f
      // 28b: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 28e: athrow
      // 28f: aload 0
      // 290: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1157 ]
      // 293: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10433 ]
      // 296: lload 4
      // 298: lxor
      // 299: invokedynamic s (IJ)Ljava/lang/String; bsm=dev/krypton/3B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29e: lload 6
      // 2a0: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1158 ]
      // 2a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10434 ]
      // 2a6: lload 4
      // 2a8: lxor
      // 2a9: invokedynamic s (IJ)Ljava/lang/String; bsm=dev/krypton/3B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ae: bipush 3
      // 2af: anewarray 178
      // 2b2: dup_x1
      // 2b3: swap
      // 2b4: bipush 2
      // 2b5: swap
      // 2b6: aastore
      // 2b7: dup_x2
      // 2b8: dup_x2
      // 2b9: pop
      // 2ba: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2bd: bipush 1
      // 2be: swap
      // 2bf: aastore
      // 2c0: dup_x1
      // 2c1: swap
      // 2c2: bipush 0
      // 2c3: swap
      // 2c4: aastore
      // 2c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10435 ]
      // 2c8: lload 4
      // 2ca: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cf: return
      // 2d0: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 2d3: athrow
      // 2d4: aload 21
      // 2d6: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 6623 ]
      // 2d9: iload 2
      // 2da: iflt 312
      // 2dd: iload 20
      // 2df: ifeq 312
      // 2e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10436 ]
      // 2e5: lload 4
      // 2e7: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ec: goto 2f3
      // 2ef: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 2f2: athrow
      // 2f3: ifne 38e
      // 2f6: aload 21
      // 2f8: iload 2
      // 2f9: iflt 328
      // 2fc: iload 20
      // 2fe: ifeq 328
      // 301: goto 308
      // 304: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 307: athrow
      // 308: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 6624 ]
      // 30b: goto 312
      // 30e: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 311: athrow
      // 312: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10437 ]
      // 315: lload 4
      // 317: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31c: ifne 38e
      // 31f: aload 21
      // 321: goto 328
      // 324: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 327: athrow
      // 328: iload 20
      // 32a: ifeq 401
      // 32d: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 6625 ]
      // 330: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10438 ]
      // 333: lload 4
      // 335: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33a: ifeq 3d3
      // 33d: goto 344
      // 340: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 343: athrow
      // 344: aload 21
      // 346: iload 20
      // 348: ifeq 401
      // 34b: goto 352
      // 34e: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 351: athrow
      // 352: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1159 ]
      // 355: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10439 ]
      // 358: lload 4
      // 35a: lxor
      // 35b: invokedynamic o (IJ)I bsm=dev/krypton/3B.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 360: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10440 ]
      // 363: lload 4
      // 365: invokedynamic e (Ljava/lang/Object;IJJ)I bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36a: aload 21
      // 36c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1160 ]
      // 36f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10441 ]
      // 372: lload 4
      // 374: lxor
      // 375: invokedynamic o (IJ)I bsm=dev/krypton/3B.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10442 ]
      // 37d: lload 4
      // 37f: invokedynamic e (Ljava/lang/Object;IJJ)I bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 384: if_icmpne 3d3
      // 387: goto 38e
      // 38a: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 38d: athrow
      // 38e: aload 0
      // 38f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1161 ]
      // 392: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10443 ]
      // 395: lload 4
      // 397: lxor
      // 398: invokedynamic s (IJ)Ljava/lang/String; bsm=dev/krypton/3B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39d: lload 6
      // 39f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1162 ]
      // 3a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10444 ]
      // 3a5: lload 4
      // 3a7: lxor
      // 3a8: invokedynamic s (IJ)Ljava/lang/String; bsm=dev/krypton/3B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ad: bipush 3
      // 3ae: anewarray 178
      // 3b1: dup_x1
      // 3b2: swap
      // 3b3: bipush 2
      // 3b4: swap
      // 3b5: aastore
      // 3b6: dup_x2
      // 3b7: dup_x2
      // 3b8: pop
      // 3b9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3bc: bipush 1
      // 3bd: swap
      // 3be: aastore
      // 3bf: dup_x1
      // 3c0: swap
      // 3c1: bipush 0
      // 3c2: swap
      // 3c3: aastore
      // 3c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10445 ]
      // 3c7: lload 4
      // 3c9: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ce: return
      // 3cf: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 3d2: athrow
      // 3d3: aload 0
      // 3d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10446 ]
      // 3d7: lload 4
      // 3d9: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/3_; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3de: lload 8
      // 3e0: bipush 1
      // 3e1: anewarray 178
      // 3e4: dup_x2
      // 3e5: dup_x2
      // 3e6: pop
      // 3e7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3ea: bipush 0
      // 3eb: swap
      // 3ec: aastore
      // 3ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10447 ]
      // 3f0: lload 4
      // 3f2: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10448 ]
      // 3fa: lload 4
      // 3fc: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 401: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10449 ]
      // 404: lload 4
      // 406: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40b: istore 23
      // 40d: goto 453
      // 410: astore 24
      // 412: aload 0
      // 413: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1163 ]
      // 416: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10450 ]
      // 419: lload 4
      // 41b: lxor
      // 41c: invokedynamic s (IJ)Ljava/lang/String; bsm=dev/krypton/3B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 421: lload 6
      // 423: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1164 ]
      // 426: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10451 ]
      // 429: lload 4
      // 42b: lxor
      // 42c: invokedynamic s (IJ)Ljava/lang/String; bsm=dev/krypton/3B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 431: bipush 3
      // 432: anewarray 178
      // 435: dup_x1
      // 436: swap
      // 437: bipush 2
      // 438: swap
      // 439: aastore
      // 43a: dup_x2
      // 43b: dup_x2
      // 43c: pop
      // 43d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 440: bipush 1
      // 441: swap
      // 442: aastore
      // 443: dup_x1
      // 444: swap
      // 445: bipush 0
      // 446: swap
      // 447: aastore
      // 448: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10452 ]
      // 44b: lload 4
      // 44d: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 452: return
      // 453: iload 23
      // 455: iload 2
      // 456: iflt 472
      // 459: iload 20
      // 45b: ifeq 472
      // 45e: bipush 1
      // 45f: if_icmplt 493
      // 462: goto 469
      // 465: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 468: athrow
      // 469: iload 23
      // 46b: goto 472
      // 46e: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 471: athrow
      // 472: iload 20
      // 474: iload 1
      // 475: ifle 489
      // 478: ifeq 4ef
      // 47b: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1165 ]
      // 47e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10453 ]
      // 481: lload 4
      // 483: lxor
      // 484: invokedynamic o (IJ)I bsm=dev/krypton/3B.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 489: if_icmple 4d8
      // 48c: goto 493
      // 48f: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 492: athrow
      // 493: aload 0
      // 494: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1166 ]
      // 497: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10454 ]
      // 49a: lload 4
      // 49c: lxor
      // 49d: invokedynamic s (IJ)Ljava/lang/String; bsm=dev/krypton/3B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a2: lload 6
      // 4a4: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1167 ]
      // 4a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10455 ]
      // 4aa: lload 4
      // 4ac: lxor
      // 4ad: invokedynamic s (IJ)Ljava/lang/String; bsm=dev/krypton/3B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b2: bipush 3
      // 4b3: anewarray 178
      // 4b6: dup_x1
      // 4b7: swap
      // 4b8: bipush 2
      // 4b9: swap
      // 4ba: aastore
      // 4bb: dup_x2
      // 4bc: dup_x2
      // 4bd: pop
      // 4be: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4c1: bipush 1
      // 4c2: swap
      // 4c3: aastore
      // 4c4: dup_x1
      // 4c5: swap
      // 4c6: bipush 0
      // 4c7: swap
      // 4c8: aastore
      // 4c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10456 ]
      // 4cc: lload 4
      // 4ce: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d3: return
      // 4d4: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 4d7: athrow
      // 4d8: aload 0
      // 4d9: iload 20
      // 4db: ifeq 67c
      // 4de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10457 ]
      // 4e1: lload 4
      // 4e3: invokedynamic h (Ljava/lang/Object;JJ)Z bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e8: goto 4ef
      // 4eb: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 4ee: athrow
      // 4ef: ifeq 5b3
      // 4f2: aload 0
      // 4f3: iload 3
      // 4f4: ifle 67c
      // 4f7: iload 20
      // 4f9: ifeq 67c
      // 4fc: goto 503
      // 4ff: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 502: athrow
      // 503: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10458 ]
      // 506: iload 2
      // 507: ifle 5b7
      // 50a: lload 4
      // 50c: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/3_; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 511: lload 8
      // 513: bipush 1
      // 514: anewarray 178
      // 517: dup_x2
      // 518: dup_x2
      // 519: pop
      // 51a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 51d: bipush 0
      // 51e: swap
      // 51f: aastore
      // 520: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10459 ]
      // 523: lload 4
      // 525: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10460 ]
      // 52d: lload 4
      // 52f: invokedynamic e (Ljava/lang/Object;JJ)Z bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 534: ifeq 5b3
      // 537: goto 53e
      // 53a: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 53d: athrow
      // 53e: aload 0
      // 53f: aload 0
      // 540: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10461 ]
      // 543: lload 4
      // 545: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/3a; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10462 ]
      // 54d: lload 4
      // 54f: invokedynamic Æ (JJ)Ldev/krypton/3a; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 554: if_acmpne 573
      // 557: goto 55e
      // 55a: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 55d: athrow
      // 55e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1168 ]
      // 561: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10463 ]
      // 564: lload 4
      // 566: lxor
      // 567: invokedynamic s (IJ)Ljava/lang/String; bsm=dev/krypton/3B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56c: goto 581
      // 56f: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 572: athrow
      // 573: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1169 ]
      // 576: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10464 ]
      // 579: lload 4
      // 57b: lxor
      // 57c: invokedynamic s (IJ)Ljava/lang/String; bsm=dev/krypton/3B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 581: lload 6
      // 583: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1170 ]
      // 586: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10465 ]
      // 589: lload 4
      // 58b: lxor
      // 58c: invokedynamic s (IJ)Ljava/lang/String; bsm=dev/krypton/3B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 591: bipush 3
      // 592: anewarray 178
      // 595: dup_x1
      // 596: swap
      // 597: bipush 2
      // 598: swap
      // 599: aastore
      // 59a: dup_x2
      // 59b: dup_x2
      // 59c: pop
      // 59d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5a0: bipush 1
      // 5a1: swap
      // 5a2: aastore
      // 5a3: dup_x1
      // 5a4: swap
      // 5a5: bipush 0
      // 5a6: swap
      // 5a7: aastore
      // 5a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10466 ]
      // 5ab: lload 4
      // 5ad: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b2: return
      // 5b3: aload 0
      // 5b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10467 ]
      // 5b7: lload 4
      // 5b9: iload 2
      // 5ba: ifle 63a
      // 5bd: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/5g; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10468 ]
      // 5c5: lload 4
      // 5c7: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/49; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5cc: aload 21
      // 5ce: iload 20
      // 5d0: ifeq 6cd
      // 5d3: lload 14
      // 5d5: dup2_x1
      // 5d6: pop2
      // 5d7: bipush 2
      // 5d8: anewarray 178
      // 5db: dup_x1
      // 5dc: swap
      // 5dd: bipush 1
      // 5de: swap
      // 5df: aastore
      // 5e0: dup_x2
      // 5e1: dup_x2
      // 5e2: pop
      // 5e3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5e6: bipush 0
      // 5e7: swap
      // 5e8: aastore
      // 5e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10469 ]
      // 5ec: lload 4
      // 5ee: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f3: aload 0
      // 5f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10470 ]
      // 5f7: lload 4
      // 5f9: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/5g; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5fe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10471 ]
      // 601: lload 4
      // 603: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/49; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 608: iload 23
      // 60a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10472 ]
      // 60d: lload 4
      // 60f: invokedynamic ç (IJJ)Ljava/lang/String; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 614: lload 14
      // 616: dup2_x1
      // 617: pop2
      // 618: bipush 2
      // 619: anewarray 178
      // 61c: dup_x1
      // 61d: swap
      // 61e: bipush 1
      // 61f: swap
      // 620: aastore
      // 621: dup_x2
      // 622: dup_x2
      // 623: pop
      // 624: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 627: bipush 0
      // 628: swap
      // 629: aastore
      // 62a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10473 ]
      // 62d: lload 4
      // 62f: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 634: aload 0
      // 635: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10474 ]
      // 638: lload 4
      // 63a: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/5g; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10475 ]
      // 642: lload 4
      // 644: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/4e; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 649: aload 0
      // 64a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10476 ]
      // 64d: lload 4
      // 64f: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/3a; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 654: lload 16
      // 656: dup2_x1
      // 657: pop2
      // 658: bipush 2
      // 659: anewarray 178
      // 65c: dup_x1
      // 65d: swap
      // 65e: bipush 1
      // 65f: swap
      // 660: aastore
      // 661: dup_x2
      // 662: dup_x2
      // 663: pop
      // 664: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 667: bipush 0
      // 668: swap
      // 669: aastore
      // 66a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10477 ]
      // 66d: lload 4
      // 66f: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 674: aload 0
      // 675: goto 67c
      // 678: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 67b: athrow
      // 67c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10478 ]
      // 67f: lload 4
      // 681: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/5g; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 686: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10479 ]
      // 689: lload 4
      // 68b: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/49; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 690: aload 0
      // 691: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10480 ]
      // 694: iload 3
      // 695: ifle 6a6
      // 698: lload 4
      // 69a: invokedynamic h (Ljava/lang/Object;JJ)Z bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69f: ifeq 6d0
      // 6a2: aload 0
      // 6a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10481 ]
      // 6a6: lload 4
      // 6a8: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/3_; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6ad: lload 8
      // 6af: bipush 1
      // 6b0: anewarray 178
      // 6b3: dup_x2
      // 6b4: dup_x2
      // 6b5: pop
      // 6b6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6b9: bipush 0
      // 6ba: swap
      // 6bb: aastore
      // 6bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10482 ]
      // 6bf: lload 4
      // 6c1: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c6: goto 6cd
      // 6c9: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 6cc: athrow
      // 6cd: goto 6d3
      // 6d0: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 6626 ]
      // 6d3: lload 14
      // 6d5: dup2_x1
      // 6d6: pop2
      // 6d7: bipush 2
      // 6d8: anewarray 178
      // 6db: dup_x1
      // 6dc: swap
      // 6dd: bipush 1
      // 6de: swap
      // 6df: aastore
      // 6e0: dup_x2
      // 6e1: dup_x2
      // 6e2: pop
      // 6e3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6e6: bipush 0
      // 6e7: swap
      // 6e8: aastore
      // 6e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10483 ]
      // 6ec: lload 4
      // 6ee: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f3: aload 0
      // 6f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10484 ]
      // 6f7: lload 4
      // 6f9: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/5g; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6fe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10485 ]
      // 701: lload 4
      // 703: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/49; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 708: aload 0
      // 709: iload 20
      // 70b: ifeq 72a
      // 70e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10486 ]
      // 711: lload 4
      // 713: invokedynamic h (Ljava/lang/Object;JJ)Z bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 718: ifeq 750
      // 71b: goto 722
      // 71e: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 721: athrow
      // 722: aload 0
      // 723: goto 72a
      // 726: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 729: athrow
      // 72a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10487 ]
      // 72d: lload 4
      // 72f: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/3_; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 734: lload 8
      // 736: bipush 1
      // 737: anewarray 178
      // 73a: dup_x2
      // 73b: dup_x2
      // 73c: pop
      // 73d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 740: bipush 0
      // 741: swap
      // 742: aastore
      // 743: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10488 ]
      // 746: lload 4
      // 748: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74d: goto 753
      // 750: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 6627 ]
      // 753: lload 14
      // 755: dup2_x1
      // 756: pop2
      // 757: bipush 2
      // 758: anewarray 178
      // 75b: dup_x1
      // 75c: swap
      // 75d: bipush 1
      // 75e: swap
      // 75f: aastore
      // 760: dup_x2
      // 761: dup_x2
      // 762: pop
      // 763: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 766: bipush 0
      // 767: swap
      // 768: aastore
      // 769: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10489 ]
      // 76c: lload 4
      // 76e: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 773: aload 0
      // 774: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10490 ]
      // 777: lload 4
      // 779: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/5g; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77e: aload 0
      // 77f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10491 ]
      // 782: lload 4
      // 784: invokedynamic h (Ljava/lang/Object;JJ)Z bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 789: lload 18
      // 78b: dup2_x1
      // 78c: pop2
      // 78d: bipush 2
      // 78e: anewarray 178
      // 791: dup_x1
      // 792: swap
      // 793: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 796: bipush 1
      // 797: swap
      // 798: aastore
      // 799: dup_x2
      // 79a: dup_x2
      // 79b: pop
      // 79c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 79f: bipush 0
      // 7a0: swap
      // 7a1: aastore
      // 7a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10492 ]
      // 7a5: lload 4
      // 7a7: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10493 ]
      // 7af: lload 4
      // 7b1: invokedynamic Æ (JJ)Ldev/krypton/2E; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b6: lload 12
      // 7b8: bipush 1
      // 7b9: anewarray 178
      // 7bc: dup_x2
      // 7bd: dup_x2
      // 7be: pop
      // 7bf: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7c2: bipush 0
      // 7c3: swap
      // 7c4: aastore
      // 7c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10494 ]
      // 7c8: lload 4
      // 7ca: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/0; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7cf: lload 10
      // 7d1: bipush 1
      // 7d2: anewarray 178
      // 7d5: dup_x2
      // 7d6: dup_x2
      // 7d7: pop
      // 7d8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7db: bipush 0
      // 7dc: swap
      // 7dd: aastore
      // 7de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10495 ]
      // 7e1: lload 4
      // 7e3: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e8: aload 0
      // 7e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10496 ]
      // 7ec: lload 4
      // 7ee: invokedynamic e (Ljava/lang/Object;JJ)V bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f3: return
   }

   private void _/* $VF was: 7*/(Object[] var1) {
      long var4 = (Long)var1[1];
      String var2 = (String)var1[2];
      var4 = a ^ var4;
      long var6 = (var4 ^ (long)Constants.cl<"c",10497>()) & (long)Constants.cl<"c",10498>();
      long var8 = (var4 ^ (long)Constants.cl<"c",10499>()) & (long)Constants.cl<"c",10500>();
      f<"Ê">(this, (String)var1[0], (long)Constants.cl<"c",10501>(), var4);
      int var10000 = 1Z.5();
      f<"e">(this, new Object[]{var6, var2}, (long)Constants.cl<"c",10502>(), var4);
      int var10 = var10000;
      Iterator var11 = f<"e">(f<"h">(this, (long)Constants.cl<"c",10503>(), var4), (long)Constants.cl<"c",10504>(), var4);

      while (f<"e">(var11, (long)Constants.cl<"c",10505>(), var4)) {
         0w var12 = (0w)f<"e">(var11, (long)Constants.cl<"c",10506>(), var4);

         label28: {
            try {
               var10000 = f<"e">(f<"e">(var12, (long)Constants.cl<"c",10507>(), var4), var2, (long)Constants.cl<"c",10508>(), var4);
               if ((long)Constants.cl<"c",10509>() <= var4) {
                  break label28;
               }

               if (var10000 != 0) {
                  f<"e">(this, new Object[]{var12, var8}, (long)Constants.cl<"c",10510>(), var4);
               }
            } catch (NumberFormatException var13) {
               throw a(var13);
            }

            var10000 = var10;
         }

         if (var10000 == 0) {
            break;
         }
      }
   }

   @Override
   protected boolean _/* $VF was: 4*/(Object[] param1) {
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
      // 0c: dup
      // 0d: bipush 3
      // 0e: aaload
      // 0f: checkcast java/lang/Double
      // 12: invokevirtual java/lang/Double.doubleValue ()D
      // 15: dstore 8
      // 17: pop
      // 18: lload 4
      // 1a: dup2
      // 1b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10511 ]
      // 1e: lxor
      // 1f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10512 ]
      // 22: land
      // 23: lstore 10
      // 25: pop2
      // 26: invokestatic dev/krypton/1Z.0 ()I
      // 29: istore 12
      // 2b: aload 0
      // 2c: iload 12
      // 2e: ifne 4d
      // 31: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10513 ]
      // 34: lload 4
      // 36: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: ifnull e7
      // 3e: goto 45
      // 41: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 44: athrow
      // 45: aload 0
      // 46: goto 4d
      // 49: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 4c: athrow
      // 4d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10514 ]
      // 50: lload 4
      // 52: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: aload 1
      // 58: bipush 0
      // 59: aaload
      // 5a: checkcast java/lang/Double
      // 5d: invokevirtual java/lang/Double.doubleValue ()D
      // 60: aload 1
      // 61: bipush 2
      // 62: aaload
      // 63: checkcast java/lang/Double
      // 66: invokevirtual java/lang/Double.doubleValue ()D
      // 69: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10515 ]
      // 6c: lload 4
      // 6e: invokedynamic e (Ljava/lang/Object;DDJJ)Z bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: iload 12
      // 75: ifne e8
      // 78: ifeq e7
      // 7b: goto 82
      // 7e: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 81: athrow
      // 82: aload 0
      // 83: aload 0
      // 84: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10516 ]
      // 87: lload 4
      // 89: invokedynamic h (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: dload 8
      // 90: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 845 ]
      // 93: dmul
      // 94: dsub
      // 95: lload 10
      // 97: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 846 ]
      // 9a: aload 0
      // 9b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10517 ]
      // 9e: lload 4
      // a0: invokedynamic h (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a5: bipush 4
      // a6: anewarray 178
      // a9: dup_x2
      // aa: dup_x2
      // ab: pop
      // ac: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // af: bipush 3
      // b0: swap
      // b1: aastore
      // b2: dup_x2
      // b3: dup_x2
      // b4: pop
      // b5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // b8: bipush 2
      // b9: swap
      // ba: aastore
      // bb: dup_x2
      // bc: dup_x2
      // bd: pop
      // be: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // c1: bipush 1
      // c2: swap
      // c3: aastore
      // c4: dup_x2
      // c5: dup_x2
      // c6: pop
      // c7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // ca: bipush 0
      // cb: swap
      // cc: aastore
      // cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10518 ]
      // d0: lload 4
      // d2: invokedynamic ç (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10519 ]
      // da: lload 4
      // dc: invokedynamic Ê (Ljava/lang/Object;DJJ)V bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e1: bipush 1
      // e2: ireturn
      // e3: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // e6: athrow
      // e7: bipush 0
      // e8: ireturn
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
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast java/lang/Integer
      // 011: invokevirtual java/lang/Integer.intValue ()I
      // 014: istore 2
      // 015: pop
      // 016: lload 3
      // 017: dup2
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10520 ]
      // 01b: lxor
      // 01c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10521 ]
      // 01f: land
      // 020: dup2
      // 021: bipush 32
      // 023: lushr
      // 024: l2i
      // 025: istore 5
      // 027: dup2
      // 028: bipush 32
      // 02a: lshl
      // 02b: bipush 48
      // 02d: lushr
      // 02e: l2i
      // 02f: istore 6
      // 031: dup2
      // 032: bipush 48
      // 034: lshl
      // 035: bipush 48
      // 037: lushr
      // 038: l2i
      // 039: istore 7
      // 03b: pop2
      // 03c: dup2
      // 03d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10522 ]
      // 040: lxor
      // 041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10523 ]
      // 044: land
      // 045: lstore 8
      // 047: pop2
      // 048: invokestatic dev/krypton/1Z.0 ()I
      // 04b: istore 10
      // 04d: iload 2
      // 04e: iload 10
      // 050: ifne 096
      // 053: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1171 ]
      // 056: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10524 ]
      // 059: lload 3
      // 05a: lxor
      // 05b: invokedynamic o (IJ)I bsm=dev/krypton/3B.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: if_icmpeq 08e
      // 063: goto 06a
      // 066: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 069: athrow
      // 06a: iload 2
      // 06b: iload 10
      // 06d: ifne 096
      // 070: goto 077
      // 073: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 076: athrow
      // 077: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1172 ]
      // 07a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10525 ]
      // 07d: lload 3
      // 07e: lxor
      // 07f: invokedynamic o (IJ)I bsm=dev/krypton/3B.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: if_icmpne 099
      // 087: goto 08e
      // 08a: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 08d: athrow
      // 08e: bipush 1
      // 08f: goto 096
      // 092: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 095: athrow
      // 096: goto 09a
      // 099: bipush 0
      // 09a: istore 11
      // 09c: iload 11
      // 09e: iload 10
      // 0a0: ifne 13f
      // 0a3: ifeq 13e
      // 0a6: goto 0ad
      // 0a9: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 0ac: athrow
      // 0ad: aload 0
      // 0ae: iload 10
      // 0b0: ifne 12c
      // 0b3: goto 0ba
      // 0b6: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 0b9: athrow
      // 0ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10526 ]
      // 0bd: lload 3
      // 0be: invokedynamic h (Ljava/lang/Object;JJ)Z bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: ifeq 124
      // 0c6: goto 0cd
      // 0c9: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 0cc: athrow
      // 0cd: aload 0
      // 0ce: iload 10
      // 0d0: ifne 12c
      // 0d3: goto 0da
      // 0d6: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 0d9: athrow
      // 0da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10527 ]
      // 0dd: lload 3
      // 0de: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: ifnull 124
      // 0e6: goto 0ed
      // 0e9: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 0ec: athrow
      // 0ed: aload 0
      // 0ee: iload 10
      // 0f0: lload 3
      // 0f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10528 ]
      // 0f4: lcmp
      // 0f5: ifge 12e
      // 0f8: ifne 12c
      // 0fb: goto 102
      // 0fe: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 101: athrow
      // 102: lload 8
      // 104: bipush 1
      // 105: anewarray 178
      // 108: dup_x2
      // 109: dup_x2
      // 10a: pop
      // 10b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 10e: bipush 0
      // 10f: swap
      // 110: aastore
      // 111: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10529 ]
      // 114: lload 3
      // 115: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/3_; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: ifnull 13e
      // 11d: goto 124
      // 120: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 123: athrow
      // 124: aload 0
      // 125: goto 12c
      // 128: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 12b: athrow
      // 12c: iload 5
      // 12e: iload 6
      // 130: iload 7
      // 132: i2c
      // 133: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10530 ]
      // 136: lload 3
      // 137: invokedynamic e (Ljava/lang/Object;IICJJ)V bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: bipush 1
      // 13d: ireturn
      // 13e: bipush 0
      // 13f: ireturn
   }

   @Override
   protected void _7/* $VF was: 07*/(Object[] param1) {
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
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast dev/krypton/0w
      // 011: astore 4
      // 013: pop
      // 014: invokestatic dev/krypton/1Z.5 ()I
      // 017: istore 5
      // 019: aload 0
      // 01a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10531 ]
      // 01d: lload 2
      // 01e: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 023: lload 2
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10532 ]
      // 027: lcmp
      // 028: ifgt 060
      // 02b: iload 5
      // 02d: ifeq 060
      // 030: ifnull 06d
      // 033: goto 03a
      // 036: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 039: athrow
      // 03a: aload 4
      // 03c: lload 2
      // 03d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10533 ]
      // 040: lcmp
      // 041: ifgt 074
      // 044: iload 5
      // 046: ifeq 074
      // 049: goto 050
      // 04c: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 04f: athrow
      // 050: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10534 ]
      // 053: lload 2
      // 054: invokedynamic e (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: goto 060
      // 05c: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 05f: athrow
      // 060: aload 0
      // 061: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10535 ]
      // 064: lload 2
      // 065: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: if_acmpeq 072
      // 06d: return
      // 06e: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 071: athrow
      // 072: aload 4
      // 074: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10536 ]
      // 077: lload 2
      // 078: invokedynamic e (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10537 ]
      // 080: lload 2
      // 081: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: aload 0
      // 087: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10538 ]
      // 08a: lload 2
      // 08b: lcmp
      // 08c: ifle 11a
      // 08f: iload 5
      // 091: ifeq 11a
      // 094: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10539 ]
      // 097: lload 2
      // 098: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10540 ]
      // 0a0: lload 2
      // 0a1: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: dcmpg
      // 0a7: ifge 0fe
      // 0aa: goto 0b1
      // 0ad: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 0b0: athrow
      // 0b1: aload 0
      // 0b2: dup
      // 0b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10541 ]
      // 0b6: lload 2
      // 0b7: invokedynamic h (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: aload 0
      // 0bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10542 ]
      // 0c0: lload 2
      // 0c1: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10543 ]
      // 0c9: lload 2
      // 0ca: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: aload 4
      // 0d1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10544 ]
      // 0d4: lload 2
      // 0d5: invokedynamic e (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10545 ]
      // 0dd: lload 2
      // 0de: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: dsub
      // 0e4: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 847 ]
      // 0e7: dadd
      // 0e8: dsub
      // 0e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10546 ]
      // 0ec: lload 2
      // 0ed: invokedynamic Ê (Ljava/lang/Object;DJJ)V bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: iload 5
      // 0f4: ifne 178
      // 0f7: goto 0fe
      // 0fa: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 0fd: athrow
      // 0fe: aload 4
      // 100: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10547 ]
      // 103: lload 2
      // 104: invokedynamic e (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10548 ]
      // 10c: lload 2
      // 10d: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: aload 0
      // 113: goto 11a
      // 116: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 119: athrow
      // 11a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10549 ]
      // 11d: lload 2
      // 11e: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10550 ]
      // 126: lload 2
      // 127: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: dcmpl
      // 12d: ifle 178
      // 130: aload 0
      // 131: dup
      // 132: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10551 ]
      // 135: lload 2
      // 136: invokedynamic h (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: aload 4
      // 13d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10552 ]
      // 140: lload 2
      // 141: invokedynamic e (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10553 ]
      // 149: lload 2
      // 14a: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: aload 0
      // 150: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10554 ]
      // 153: lload 2
      // 154: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10555 ]
      // 15c: lload 2
      // 15d: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: dsub
      // 163: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 848 ]
      // 166: dadd
      // 167: dadd
      // 168: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10556 ]
      // 16b: lload 2
      // 16c: invokedynamic Ê (Ljava/lang/Object;DJJ)V bsm=dev/krypton/3B.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: goto 178
      // 174: invokestatic dev/krypton/3B.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 177: athrow
      // 178: return
   }

   private void _/* $VF was: 9*/(long var1) {
      var1 = a ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",10557>()) & (long)Constants.cl<"c",10558>();
      int var5 = 1Z.5();

      3B var10000;
      boolean var10001;
      label39: {
         label38: {
            try {
               var10000 = this;
               var10001 = f<"h">(this, (long)Constants.cl<"c",10559>(), var1);
               if (var5 == 0) {
                  break label39;
               }

               if (!var10001) {
                  break label38;
               }
            } catch (NumberFormatException var7) {
               throw a(var7);
            }

            var10001 = false;
            break label39;
         }

         var10001 = true;
      }

      label30: {
         label29: {
            try {
               f<"Ê">(var10000, var10001, (long)Constants.cl<"c",10560>(), var1);
               var9 = f<"h">(this, (long)Constants.cl<"c",10561>(), var1);
               var10001 = f<"h">(this, (long)Constants.cl<"c",10562>(), var1);
               if (var5 == 0) {
                  break label30;
               }

               if (!var10001) {
                  break label29;
               }
            } catch (NumberFormatException var6) {
               throw a(var6);
            }

            var10001 = false;
            break label30;
         }

         var10001 = true;
      }

      Object[] var10004 = new Object[]{null, var3};
      var10004[0] = var10001;
      f<"e">(var9, var10004, (long)Constants.cl<"c",10563>(), var1);
   }

   private void _/* $VF was: 7*/(long var1) {
      var1 = a ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",10564>()) & (long)Constants.cl<"c",10565>();
      int var5 = 1Z.5();

      3B var10000;
      boolean var10001;
      label22: {
         label21: {
            try {
               var10000 = this;
               var10001 = f<"h">(this, (long)Constants.cl<"c",10566>(), var1);
               if (var5 == 0) {
                  break label22;
               }

               if (!var10001) {
                  break label21;
               }
            } catch (NumberFormatException var6) {
               throw a(var6);
            }

            var10001 = false;
            break label22;
         }

         var10001 = true;
      }

      f<"Ê">(var10000, var10001, (long)Constants.cl<"c",10567>(), var1);
      f<"Ê">(this, (String)Constants.cs<"c",6628>(), (long)Constants.cl<"c",10568>(), var1);
      f<"e">(this, new Object[]{var3, null}, (long)Constants.cl<"c",10569>(), var1);
   }

   private void _/* $VF was: 0*/(long var1) {
      var1 = a ^ var1;
      int var3 = 1Z.5();

      3B var10000;
      boolean var10001;
      label22: {
         label21: {
            try {
               var10000 = this;
               var10001 = f<"h">(this, (long)Constants.cl<"c",10570>(), var1);
               if (var3 == 0) {
                  break label22;
               }

               if (!var10001) {
                  break label21;
               }
            } catch (NumberFormatException var4) {
               throw a(var4);
            }

            var10001 = false;
            break label22;
         }

         var10001 = true;
      }

      f<"Ê">(var10000, var10001, (long)Constants.cl<"c",10571>(), var1);
      f<"Ê">(this, (String)Constants.cs<"c",6629>(), (long)Constants.cl<"c",10572>(), var1);
   }

   private void _/* $VF was: 8*/(char var1, long var2) {
      long var4 = ((long)var1 << 48 | var2 << 16 >>> 16) ^ a;
      f<"Ê">(this, (String)Constants.cs<"c",6630>(), (long)Constants.cl<"c",10573>(), var4);
   }

   private void _/* $VF was: 1*/(long var1) {
      var1 = a ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",10574>()) & (long)Constants.cl<"c",10575>();
      f<"e">(this, new Object[]{var3, f<"Æ">((long)Constants.cl<"c",10576>(), var1)}, (long)Constants.cl<"c",10577>(), var1);
   }

   private void _/* $VF was: 6*/(long var1) {
      var1 = a ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",10578>()) & (long)Constants.cl<"c",10579>();
      f<"e">(this, new Object[]{var3, f<"Æ">((long)Constants.cl<"c",10580>(), var1)}, (long)Constants.cl<"c",10581>(), var1);
   }

   static {
      long var20 = a ^ 72936951912637L;
      c();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[49];
      int var16 = 0;
      String var15 = "\u0017\\g\u0096\u0086\u009eõñ \u0082¯ÿ½¤\r \u0010W\u0084\u009bfLð$f=*Ìû\\j\u0092äHw\u0099|ÐT\u0019\u0086\u008d\u0091çµó+o\u007fË(8%Dï\u0011\u001aú×~QÐÈbÕ\u0098\u008dðÕ\u0007'Ù£C\u000fCð\u0015^Þ\u008aÆÔ>ÛÓäáfuB\u001ff%ÑT¤Ø»\u0090ÖCÌ\u0089\u0014£\u0010É:åâ\u0087ýa/h¾\u009dÔE\"è\u0098H\u009aZ\u009aÒ[,\u008dG½Ð³\u001bâdu\u0013¶\u0093FÎ»G»áÓ\u0007~+ø\u0015¡\u009f\u0099m\u0005&ÕÜi!ëÆ\u009caø\u0082@ú\u0015ß-ò\u009aÊû??lR&»y\u0012ålOúÙ]\u0090\u0013Õ 9BÒ1Ï%\u00124åíIØ½\u009a\u008es\u0085K)\u0088´$9\u000f¬Ö\u0007:`Üª\u0094 \u0012Óp!\u0001öD\bÛ\u008f\u0086\\zÞ\b8ß)Qp\u0099¾\u0080¼]ÓØB²\u0098Î±\u0018\u0082vtnÐ\u008aÑËÓ\u008eªºO\u000eôzIÂê\u001bÚó-p\u0010\u001f\u008b!ýø|w.Ñ\u0007\u0002s\b(\u0087ó ä\u0013°æùÄ\u0010æD¥\u0007c_\u0016é³Ð\r·O\u009bNG8ì¯ÌR\\à¤Ì U\u0018\u0081#Z{\u009cÀëI8· ªïM)\u009fç\u008cÜÀX^\u0098ËÒé\u0017hcÖXÊ t\u0096\u0081u]¦öß+¥\u0080´=¯ÔÎ\u001e\u0089B\u007f\u0019ÈG×G4\u009f¨d$ø>\u00172\u0017pÎln?9\fD\n\u0080]$\u0002ÝC!ÛvlÇ\u009a\u0096\u0017ëKüj?]\u0098AAkÐ\u0010\u0086²³R{\u0098Êïæ-\u0098T\u009b\u0081\u001dû\u0018\"Þ660ñì®=oV\u0098\u0014H\u0081@þÐn(?\u0005é¿\u0010e\u0013E\u001b\u0007\u0098=!Ù\u0093I\u008dÏÄÅ:\u0010\u009bgèeéYóñù\"\ns\u009eS03\u0010\u001d(\u0003È\u0010þËÚ!ó\u0087ò@\u0091´Ö0\u008b\u0089!ÁÓ%\u0013\u000b\u0098Dñg½-O2¥E\u009d\bÿ+#û\u0089¶\u0003Í\u0002o§¹(Þ7º Hî\u0013=Ò±}{e·Ï(×\t$\u001bLénÉ=ð\u009c\u0001D,`ÕJ\u0015]Þtìe\u0004Iq\u007fm\u0080\u0089Ó\u008a\u0015§Àâ\u007fl\u0087º\u0010Ð\u0091\u0093X[ãTæånº¶\u0091\u0089`E \u00ad<¾\u0013ÜÉ®\u0081\f\fKw´\u0080\u008fð\"÷k¦\u0090\u0001\u008d£\u001c±\u0091õ\u0091b¯x\u0010ù\u009aKÍ\t=\u0080²\u0000à\u0002Yà6òâ \u009f²¸\n|\u00ad(5yV\u0085ör¦t\r-È\u0085\u00ad\u0000{)jõ³\u001d¸\u0099%\u0010R\u001015\u0099¶\u0005/sAAICþrÑXì \u00036^ \u008f«7÷[\u008e\\\u001cïÊ\u0093\b\u0089z\u009cü®È\u0011RHÉ>\u009c\u001aÌá\t ñN\u0088à\u001f\u0002b\u0084jt*¨É\u00836\u0096¥7\u0011\u0082h\u001df]\"ñÃ\u001bfÔ¢\u001e \u0096^\u0084Û-í\u0003\u0003j{\u0097\u0083\u0081Ó\u008d\u000b8Jòc\u0095½õuÔ \u0090Af`,|\u0010ÅkrqH¥\u009dfzò÷®\u0015Éô÷Xæ[\u001c\u0005\u009fOæNÕ\u0085(9\u001b\u0098\u0090´ÈWø\u0093\u0094\u007f¹×\t\"û/~ü*\u0019ËKO\u001c\u0001e]3\u0015\u000b3éö}:\u001a\b\u0096ë#j\u0010És(\t£_ÍÊG\u0080Ãò\u0085\u0092©3\u009a+¡{ú,4\u009a%+~(Á1\u0011rÑø\u0010±gS.\u008aþIìnúU\u0094-1\u0001; 7Ò\u009dÌ\u0086»\u0086 \u0001÷så\u0093©GFvc¹ì3\u0080,\u009b\u0014åt`\u0085k+9(±+äáÞÝêÀ'?e×\réH\u0001s'>*ÜÉ\u009fWe\u00ad=\u0017)ÈRmý!\u0097¹m\u008fý\u00028×C\\¥Kq\u0018.\n!\u00893¸\u0003\u0003qÁØS\u0095\u009eõÐ£»}¶£ÈFË$a¼ÿY\u009cór!«_\u0006Eõ¢SÄ=ü\u00817\u009f\u0085Â©\u0010u?álNpNºÊ/Âåë4V\u0013\u0010åÅÄ,Ú\u0080\u009c9°\u0092ÃÑ¾ú\u008f¦H6\u0094WÓ\u0093\u0011Ý\buÕq\u0006x&1\u000e8~2Ç\u0017\u0092C±\u0085h¥®T½³;E¦kD\u009a\u000f)Äé¢ \u0018ÿýý°@Æ¢/È\u00adþwó-Ó\u0092ºðöc(\u001b6ÉÈ¨U§X\u0011\u001bWÊ\u0006v\u0017\u008bqYiô\u0012ºÛä\u0017eôô&äÐÑUÜ\u0081´8\u0003UmêöBa4²Vy\u008dz¿É\u0088\u0095SòÖtì\u0096 0&\u00968\u009djwwÙh\u0004\u001b²§x\u009eQì9Ep\\ \u0085qþú\u008aô$rT\u0082g\u0019\u0018W£ä\u009ca(û©\u0091U\\\rÑ\u000f\u0017hB©\u0017í\u0003\u0083e\u0088\u0010Ü\u0088\u0001<Ü=\r\u0086y\u000bFy2\f:vH\u001dÕcXTº\u0096Ñ\u0084ÏÓ¡äÜ\u0082mm}¼\"Dk7DÀ\u0093\u007f6¶\u009a\u0080\u0010N\u0098fàh$û\u0081×Úk\u0004m?ï\u009e\u009cÔ}Ëá\u0019±ð\u001e®\u0000\u0005Í^a\u009e¤³\u0016x×Ë]ñ\u0018ÅÔ¶^\u0084R\u0006\u008ee\u000eô\u0018´NYû\u0091¨\u0095V\u0014Âía\u0018Íõ\u0085õòjn7ÞÉÛ\u0011þÔHº\u001c\u009c¾iî\u009fW=\u0010m\u001cNÎü\u008cÊÕ´â8ÌaÊHØH¢¼ñ\u0092Õ1V¬ùû\u0017\u0083*\u001e¢-ëÑ\u0007{Õ®{\u008a9\u0095\u001c\u0003¿'wAEâ½\u0015ráÕÐJ6ê«\u009cÔTKÄË\u0096 \u0099\u0004\u001d\u001e»\u0001F[_ï9£\u0018&\u0083\t\u000b|M¨Xx@á\u001eË<I\u0085\t\u0081¹A®èÊãÇ\u0099ÞH9$\\\u008aÕï\u0091\u001dóâÿ¥\u0013\u008bp\u0005\u0082a\u0084B¡j²\u008b\u008dÞXU\u0003\u009bañ\u0019Ñ¦CW\u0083ðk\u009fÂä\u000b£ão\u0092?\u0017ù\u0014àl\u0097\u0016\u009d´ÚâÓ\u0089kG!!Î\u009a ê\u0093·ò\u001a\u008bÕ\u0080ûI\u0011\u0007è·RdVÿT\u0081èíßTvÖ©\u0083â¤\u0088¢0\n\u0098rg\u0097º\\ªÙ\u009c½}±\rÒ\u009a\u008f\u0015²8^²¹Ó%\u0083\u0016ÄjØÖ\u0015{TO¹\u0007l7´\tàìYâs¥S\u0018ÄÑyu\u0094+d\u008bÛÑGã\u000e©Ú\u009dc\u0088Øy\u0081{@½";
      int var17 = "\u0017\\g\u0096\u0086\u009eõñ \u0082¯ÿ½¤\r \u0010W\u0084\u009bfLð$f=*Ìû\\j\u0092äHw\u0099|ÐT\u0019\u0086\u008d\u0091çµó+o\u007fË(8%Dï\u0011\u001aú×~QÐÈbÕ\u0098\u008dðÕ\u0007'Ù£C\u000fCð\u0015^Þ\u008aÆÔ>ÛÓäáfuB\u001ff%ÑT¤Ø»\u0090ÖCÌ\u0089\u0014£\u0010É:åâ\u0087ýa/h¾\u009dÔE\"è\u0098H\u009aZ\u009aÒ[,\u008dG½Ð³\u001bâdu\u0013¶\u0093FÎ»G»áÓ\u0007~+ø\u0015¡\u009f\u0099m\u0005&ÕÜi!ëÆ\u009caø\u0082@ú\u0015ß-ò\u009aÊû??lR&»y\u0012ålOúÙ]\u0090\u0013Õ 9BÒ1Ï%\u00124åíIØ½\u009a\u008es\u0085K)\u0088´$9\u000f¬Ö\u0007:`Üª\u0094 \u0012Óp!\u0001öD\bÛ\u008f\u0086\\zÞ\b8ß)Qp\u0099¾\u0080¼]ÓØB²\u0098Î±\u0018\u0082vtnÐ\u008aÑËÓ\u008eªºO\u000eôzIÂê\u001bÚó-p\u0010\u001f\u008b!ýø|w.Ñ\u0007\u0002s\b(\u0087ó ä\u0013°æùÄ\u0010æD¥\u0007c_\u0016é³Ð\r·O\u009bNG8ì¯ÌR\\à¤Ì U\u0018\u0081#Z{\u009cÀëI8· ªïM)\u009fç\u008cÜÀX^\u0098ËÒé\u0017hcÖXÊ t\u0096\u0081u]¦öß+¥\u0080´=¯ÔÎ\u001e\u0089B\u007f\u0019ÈG×G4\u009f¨d$ø>\u00172\u0017pÎln?9\fD\n\u0080]$\u0002ÝC!ÛvlÇ\u009a\u0096\u0017ëKüj?]\u0098AAkÐ\u0010\u0086²³R{\u0098Êïæ-\u0098T\u009b\u0081\u001dû\u0018\"Þ660ñì®=oV\u0098\u0014H\u0081@þÐn(?\u0005é¿\u0010e\u0013E\u001b\u0007\u0098=!Ù\u0093I\u008dÏÄÅ:\u0010\u009bgèeéYóñù\"\ns\u009eS03\u0010\u001d(\u0003È\u0010þËÚ!ó\u0087ò@\u0091´Ö0\u008b\u0089!ÁÓ%\u0013\u000b\u0098Dñg½-O2¥E\u009d\bÿ+#û\u0089¶\u0003Í\u0002o§¹(Þ7º Hî\u0013=Ò±}{e·Ï(×\t$\u001bLénÉ=ð\u009c\u0001D,`ÕJ\u0015]Þtìe\u0004Iq\u007fm\u0080\u0089Ó\u008a\u0015§Àâ\u007fl\u0087º\u0010Ð\u0091\u0093X[ãTæånº¶\u0091\u0089`E \u00ad<¾\u0013ÜÉ®\u0081\f\fKw´\u0080\u008fð\"÷k¦\u0090\u0001\u008d£\u001c±\u0091õ\u0091b¯x\u0010ù\u009aKÍ\t=\u0080²\u0000à\u0002Yà6òâ \u009f²¸\n|\u00ad(5yV\u0085ör¦t\r-È\u0085\u00ad\u0000{)jõ³\u001d¸\u0099%\u0010R\u001015\u0099¶\u0005/sAAICþrÑXì \u00036^ \u008f«7÷[\u008e\\\u001cïÊ\u0093\b\u0089z\u009cü®È\u0011RHÉ>\u009c\u001aÌá\t ñN\u0088à\u001f\u0002b\u0084jt*¨É\u00836\u0096¥7\u0011\u0082h\u001df]\"ñÃ\u001bfÔ¢\u001e \u0096^\u0084Û-í\u0003\u0003j{\u0097\u0083\u0081Ó\u008d\u000b8Jòc\u0095½õuÔ \u0090Af`,|\u0010ÅkrqH¥\u009dfzò÷®\u0015Éô÷Xæ[\u001c\u0005\u009fOæNÕ\u0085(9\u001b\u0098\u0090´ÈWø\u0093\u0094\u007f¹×\t\"û/~ü*\u0019ËKO\u001c\u0001e]3\u0015\u000b3éö}:\u001a\b\u0096ë#j\u0010És(\t£_ÍÊG\u0080Ãò\u0085\u0092©3\u009a+¡{ú,4\u009a%+~(Á1\u0011rÑø\u0010±gS.\u008aþIìnúU\u0094-1\u0001; 7Ò\u009dÌ\u0086»\u0086 \u0001÷så\u0093©GFvc¹ì3\u0080,\u009b\u0014åt`\u0085k+9(±+äáÞÝêÀ'?e×\réH\u0001s'>*ÜÉ\u009fWe\u00ad=\u0017)ÈRmý!\u0097¹m\u008fý\u00028×C\\¥Kq\u0018.\n!\u00893¸\u0003\u0003qÁØS\u0095\u009eõÐ£»}¶£ÈFË$a¼ÿY\u009cór!«_\u0006Eõ¢SÄ=ü\u00817\u009f\u0085Â©\u0010u?álNpNºÊ/Âåë4V\u0013\u0010åÅÄ,Ú\u0080\u009c9°\u0092ÃÑ¾ú\u008f¦H6\u0094WÓ\u0093\u0011Ý\buÕq\u0006x&1\u000e8~2Ç\u0017\u0092C±\u0085h¥®T½³;E¦kD\u009a\u000f)Äé¢ \u0018ÿýý°@Æ¢/È\u00adþwó-Ó\u0092ºðöc(\u001b6ÉÈ¨U§X\u0011\u001bWÊ\u0006v\u0017\u008bqYiô\u0012ºÛä\u0017eôô&äÐÑUÜ\u0081´8\u0003UmêöBa4²Vy\u008dz¿É\u0088\u0095SòÖtì\u0096 0&\u00968\u009djwwÙh\u0004\u001b²§x\u009eQì9Ep\\ \u0085qþú\u008aô$rT\u0082g\u0019\u0018W£ä\u009ca(û©\u0091U\\\rÑ\u000f\u0017hB©\u0017í\u0003\u0083e\u0088\u0010Ü\u0088\u0001<Ü=\r\u0086y\u000bFy2\f:vH\u001dÕcXTº\u0096Ñ\u0084ÏÓ¡äÜ\u0082mm}¼\"Dk7DÀ\u0093\u007f6¶\u009a\u0080\u0010N\u0098fàh$û\u0081×Úk\u0004m?ï\u009e\u009cÔ}Ëá\u0019±ð\u001e®\u0000\u0005Í^a\u009e¤³\u0016x×Ë]ñ\u0018ÅÔ¶^\u0084R\u0006\u008ee\u000eô\u0018´NYû\u0091¨\u0095V\u0014Âía\u0018Íõ\u0085õòjn7ÞÉÛ\u0011þÔHº\u001c\u009c¾iî\u009fW=\u0010m\u001cNÎü\u008cÊÕ´â8ÌaÊHØH¢¼ñ\u0092Õ1V¬ùû\u0017\u0083*\u001e¢-ëÑ\u0007{Õ®{\u008a9\u0095\u001c\u0003¿'wAEâ½\u0015ráÕÐJ6ê«\u009cÔTKÄË\u0096 \u0099\u0004\u001d\u001e»\u0001F[_ï9£\u0018&\u0083\t\u000b|M¨Xx@á\u001eË<I\u0085\t\u0081¹A®èÊãÇ\u0099ÞH9$\\\u008aÕï\u0091\u001dóâÿ¥\u0013\u008bp\u0005\u0082a\u0084B¡j²\u008b\u008dÞXU\u0003\u009bañ\u0019Ñ¦CW\u0083ðk\u009fÂä\u000b£ão\u0092?\u0017ù\u0014àl\u0097\u0016\u009d´ÚâÓ\u0089kG!!Î\u009a ê\u0093·ò\u001a\u008bÕ\u0080ûI\u0011\u0007è·RdVÿT\u0081èíßTvÖ©\u0083â¤\u0088¢0\n\u0098rg\u0097º\\ªÙ\u009c½}±\rÒ\u009a\u008f\u0015²8^²¹Ó%\u0083\u0016ÄjØÖ\u0015{TO¹\u0007l7´\tàìYâs¥S\u0018ÄÑyu\u0094+d\u008bÛÑGã\u000e©Ú\u009dc\u0088Øy\u0081{@½"
         .length();
      char var14 = 16;
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var15.substring(++var24, var24 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var25.getBytes("ISO-8859-1"));
            String var36 = b(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var36;
                  if ((var24 += var14) >= var17) {
                     b = var18;
                     h = new String[49];
                     o = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[8];
                     int var3 = 0;
                     String var4 = "í\u0091M$?8¼&Ûkc\u009cÚ\u0095¹«×=[/ã\u0018ÆH{2\u007fç\u0085 \u0092\u0089b§\u0090»\n\u0091j>\u0081\u001eEõ`³»\u0082";
                     int var5 = "í\u0091M$?8¼&Ûkc\u009cÚ\u0095¹«×=[/ã\u0018ÆH{2\u007fç\u0085 \u0092\u0089b§\u0090»\n\u0091j>\u0081\u001eEõ`³»\u0082".length();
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
                                    j = var6;
                                    n = new Integer[8];
                                    7 = new String[]{b<"s">(15600, 8179357928112536165L ^ var20), b<"s">(15165, 6785782475138776453L ^ var20)};
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "ø\u0002Ûd\u0006¬ipgyÁ}ëÃ%@";
                                 var5 = "ø\u0002Ûd\u0006¬ipgyÁ}ëÃ%@".length();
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

                  var14 = var15.charAt(var24);
                  break;
               default:
                  var18[var16++] = var36;
                  if ((var24 += var14) < var17) {
                     var14 = var15.charAt(var24);
                     continue label54;
                  }

                  var15 = "àX\u00959$/ßr\u0006Ê\u000f\u0011\u0013\u0096f?\u0010]:å#¤\u0099(§\ræÞ\u0086x+S°";
                  var17 = "àX\u00959$/ßr\u0006Ê\u000f\u0011\u0013\u0096f?\u0010]:å#¤\u0099(§\ræÞ\u0086x+S°".length();
                  var14 = 16;
                  var24 = -1;
            }

            var25 = var15.substring(++var24, var24 + var14);
            var10001 = 0;
         }
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String b(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = (int)Constants.ci<"c",1173>() & var0[var4]) < 192) {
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
      int var5 = var0 ^ (int)(var1 & (long)Constants.cl<"c",10582>()) ^ (int)Constants.ci<"c",1174>();
      if (h[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])i.get(var3);
            if (var4 == null) {
               var4 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",6631>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",6632>()),
                  new IvParameterSpec(new byte[8])
               };
               i.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException((String)Constants.cs<"c",6633>(), var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = b[var5].getBytes((String)Constants.cs<"c",6634>());
         h[var5] = b(((Cipher)var4[0]).doFinal(var9));
      }

      return h[var5];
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
            (String)Constants.cs<"c",6635>() + (String)Constants.cs<"c",6636>() + var1 + (String)Constants.cs<"c",6637>() + var2.toString(), var5
         );
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",10583>()) ^ (int)Constants.ci<"c",1175>();
      if (n[var3] == null) {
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
         long var5 = j[var3];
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
         Object[] var9 = (Object[])o.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",6638>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",6639>()),
                  new IvParameterSpec(new byte[8])
               };
               o.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException((String)Constants.cs<"c",6640>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",1176>()) << 24
            | (var10[5] & (int)Constants.ci<"c",1177>()) << 16
            | (var10[6] & (int)Constants.ci<"c",1178>()) << 8
            | var10[7] & (int)Constants.ci<"c",1179>();
         n[var3] = var15;
      }

      return n[var3];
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
            (String)Constants.cs<"c",6641>() + (String)Constants.cs<"c",6642>() + var1 + (String)Constants.cs<"c",6643>() + var2.toString(), var5
         );
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (t[var4] != null) {
         return var4;
      } else {
         Object var5 = p[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 22;
               case 1 -> 49;
               case 2 -> 38;
               case 3 -> 61;
               case 4 -> 58;
               case 5 -> 12;
               case 6 -> 11;
               case 7 -> 46;
               case 8 -> 30;
               case 9 -> 3;
               case 10 -> 23;
               case 11 -> 57;
               case 12 -> 14;
               case 13 -> 28;
               case 14 -> 45;
               case 15 -> 15;
               case 16 -> 8;
               case 17 -> 47;
               case 18 -> 4;
               case 19 -> 20;
               case 20 -> 48;
               case 21 -> 9;
               case 22 -> 63;
               case 23 -> 59;
               case 24 -> 39;
               case 25 -> 0;
               case 26 -> 27;
               case 27 -> 5;
               case 28 -> 40;
               case 29 -> 17;
               case 30 -> 1;
               case 31 -> 52;
               case 32 -> 26;
               case 33 -> 2;
               case 34 -> 43;
               case 35 -> 25;
               case 36 -> 32;
               case 37 -> 7;
               case 38 -> 31;
               case 39 -> 60;
               case 40 -> 6;
               case 41 -> 24;
               case 42 -> 10;
               case 43 -> 19;
               case 44 -> 62;
               case 45 -> 55;
               case 46 -> 56;
               case 47 -> 29;
               case 48 -> 41;
               case 49 -> 53;
               case 50 -> 36;
               case 51 -> 42;
               case 52 -> 34;
               case 53 -> 54;
               case 54 -> 51;
               case 55 -> 21;
               case 56 -> 50;
               case 57 -> 44;
               case 58 -> 37;
               case 59 -> 13;
               case 60 -> 33;
               case 61 -> 35;
               case 62 -> 18;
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

            t[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void c() {
      Object[] var10000 = p;
      p[0] = (String)Constants.cs<"c",6644>();
      var10000[1] = (String)Constants.cs<"c",6645>();
      var10000[2] = void.class;
      t[2] = (String)Constants.cs<"c",6646>();
      var10000[3] = (String)Constants.cs<"c",6647>();
      var10000[4] = (String)Constants.cs<"c",6648>();
      var10000[5] = (String)Constants.cs<"c",6649>();
      var10000[6] = (String)Constants.cs<"c",6650>();
      var10000[7] = boolean.class;
      t[7] = (String)Constants.cs<"c",6651>();
      var10000[8] = (String)Constants.cs<"c",6652>();
      var10000[9] = (String)Constants.cs<"c",6653>();
      var10000[10] = (String)Constants.cs<"c",6654>();
      var10000[11] = int.class;
      t[11] = (String)Constants.cs<"c",6655>();
      var10000[12] = (String)Constants.cs<"c",6656>();
      var10000[13] = (String)Constants.cs<"c",6657>();
      var10000[14] = (String)Constants.cs<"c",6658>();
      var10000[15] = (String)Constants.cs<"c",6659>();
      var10000[16] = (String)Constants.cs<"c",6660>();
      var10000[17] = (String)Constants.cs<"c",6661>();
      var10000[18] = (String)Constants.cs<"c",6662>();
      var10000[19] = (String)Constants.cs<"c",6663>();
      var10000[20] = (String)Constants.cs<"c",6664>();
      var10000[21] = (String)Constants.cs<"c",6665>();
      var10000[22] = (String)Constants.cs<"c",6666>();
      var10000[23] = (String)Constants.cs<"c",6667>();
      var10000[24] = (String)Constants.cs<"c",6668>();
      var10000[25] = (String)Constants.cs<"c",6669>();
      var10000[26] = char.class;
      t[26] = (String)Constants.cs<"c",6670>();
      var10000[27] = (String)Constants.cs<"c",6671>();
      var10000[28] = (String)Constants.cs<"c",6672>();
      var10000[29] = (String)Constants.cs<"c",6673>();
      var10000[30] = (String)Constants.cs<"c",6674>();
      var10000[31] = (String)Constants.cs<"c",6675>();
      var10000[32] = (String)Constants.cs<"c",6676>();
      var10000[33] = (String)Constants.cs<"c",6677>();
      var10000[34] = double.class;
      t[34] = (String)Constants.cs<"c",6678>();
      var10000[35] = (String)Constants.cs<"c",6679>();
      var10000[36] = (String)Constants.cs<"c",6680>();
      var10000[37] = (String)Constants.cs<"c",6681>();
      var10000[38] = (String)Constants.cs<"c",6682>();
      var10000[39] = (String)Constants.cs<"c",6683>();
      var10000[40] = (String)Constants.cs<"c",6684>();
      var10000[41] = (String)Constants.cs<"c",6685>();
      var10000[42] = (String)Constants.cs<"c",6686>();
      var10000[43] = (String)Constants.cs<"c",6687>();
      var10000[44] = (String)Constants.cs<"c",6688>();
      var10000[45] = (String)Constants.cs<"c",6689>();
      var10000[46] = (String)Constants.cs<"c",6690>();
      var10000[47] = (String)Constants.cs<"c",6691>();
      var10000[48] = (String)Constants.cs<"c",6692>();
      var10000[49] = (String)Constants.cs<"c",6693>();
      var10000[50] = (String)Constants.cs<"c",6694>();
      var10000[51] = (String)Constants.cs<"c",6695>();
      var10000[52] = (String)Constants.cs<"c",6696>();
      var10000[53] = (String)Constants.cs<"c",6697>();
      var10000[54] = (String)Constants.cs<"c",6698>();
      var10000[55] = (String)Constants.cs<"c",6699>();
      var10000[56] = (String)Constants.cs<"c",6700>();
      var10000[57] = (String)Constants.cs<"c",6701>();
      var10000[58] = (String)Constants.cs<"c",6702>();
      var10000[59] = (String)Constants.cs<"c",6703>();
      var10000[60] = (String)Constants.cs<"c",6704>();
      var10000[61] = (String)Constants.cs<"c",6705>();
      var10000[62] = (String)Constants.cs<"c",6706>();
      var10000[63] = (String)Constants.cs<"c",6707>();
      var10000[64] = (String)Constants.cs<"c",6708>();
      var10000[65] = (String)Constants.cs<"c",6709>();
      var10000[66] = (String)Constants.cs<"c",6710>();
      var10000[67] = (String)Constants.cs<"c",6711>();
      var10000[68] = (String)Constants.cs<"c",6712>();
      var10000[69] = (String)Constants.cs<"c",6713>();
      var10000[70] = (String)Constants.cs<"c",6714>();
      var10000[71] = (String)Constants.cs<"c",6715>();
      var10000[72] = (String)Constants.cs<"c",6716>();
      var10000[73] = (String)Constants.cs<"c",6717>();
      var10000[74] = (String)Constants.cs<"c",6718>();
      var10000[75] = (String)Constants.cs<"c",6719>();
      var10000[76] = (String)Constants.cs<"c",6720>();
      var10000[77] = (String)Constants.cs<"c",6721>();
      var10000[78] = (String)Constants.cs<"c",6722>();
      var10000[79] = (String)Constants.cs<"c",6723>();
      var10000[80] = (String)Constants.cs<"c",6724>();
      var10000[81] = (String)Constants.cs<"c",6725>();
      var10000[82] = (String)Constants.cs<"c",6726>();
      var10000[83] = (String)Constants.cs<"c",6727>();
      var10000[84] = (String)Constants.cs<"c",6728>();
      var10000[85] = (String)Constants.cs<"c",6729>();
      var10000[86] = (String)Constants.cs<"c",6730>();
      var10000[87] = (String)Constants.cs<"c",6731>();
      var10000[88] = (String)Constants.cs<"c",6732>();
      var10000[89] = (String)Constants.cs<"c",6733>();
      var10000[90] = (String)Constants.cs<"c",6734>();
      var10000[91] = (String)Constants.cs<"c",6735>();
      var10000[92] = (String)Constants.cs<"c",6736>();
      var10000[93] = (String)Constants.cs<"c",6737>();
      var10000[94] = (String)Constants.cs<"c",6738>();
      var10000[95] = (String)Constants.cs<"c",6739>();
      var10000[96] = (String)Constants.cs<"c",6740>();
      var10000[97] = (String)Constants.cs<"c",6741>();
      var10000[98] = (String)Constants.cs<"c",6742>();
      var10000[99] = (String)Constants.cs<"c",6743>();
      var10000[100] = (String)Constants.cs<"c",6744>();
      var10000[101] = (String)Constants.cs<"c",6745>();
      var10000[102] = (String)Constants.cs<"c",6746>();
      var10000[103] = (String)Constants.cs<"c",6747>();
      var10000[104] = (String)Constants.cs<"c",6748>();
      var10000[105] = (String)Constants.cs<"c",6749>();
      var10000[106] = (String)Constants.cs<"c",6750>();
      var10000[107] = (String)Constants.cs<"c",6751>();
      var10000[108] = (String)Constants.cs<"c",6752>();
      var10000[109] = (String)Constants.cs<"c",6753>();
      var10000[110] = (String)Constants.cs<"c",6754>();
      var10000[111] = (String)Constants.cs<"c",6755>();
      var10000[112] = (String)Constants.cs<"c",6756>();
      var10000[113] = (String)Constants.cs<"c",6757>();
      var10000[114] = (String)Constants.cs<"c",6758>();
      var10000[115] = (String)Constants.cs<"c",6759>();
      var10000[116] = (String)Constants.cs<"c",6760>();
      var10000[117] = (String)Constants.cs<"c",6761>();
      var10000[118] = (String)Constants.cs<"c",6762>();
      var10000[119] = (String)Constants.cs<"c",6763>();
      var10000[120] = (String)Constants.cs<"c",6764>();
      var10000[121] = (String)Constants.cs<"c",6765>();
      var10000[122] = (String)Constants.cs<"c",6766>();
      var10000[123] = (String)Constants.cs<"c",6767>();
      var10000[124] = (String)Constants.cs<"c",6768>();
      var10000[125] = (String)Constants.cs<"c",6769>();
      var10000[126] = (String)Constants.cs<"c",6770>();
      var10000[127] = (String)Constants.cs<"c",6771>();
      var10000[128] = (String)Constants.cs<"c",6772>();
      var10000[129] = (String)Constants.cs<"c",6773>();
      var10000[130] = (String)Constants.cs<"c",6774>();
      var10000[131] = (String)Constants.cs<"c",6775>();
      var10000[132] = (String)Constants.cs<"c",6776>();
      var10000[133] = (String)Constants.cs<"c",6777>();
      var10000[134] = (String)Constants.cs<"c",6778>();
      var10000[135] = (String)Constants.cs<"c",6779>();
      var10000[136] = (String)Constants.cs<"c",6780>();
      var10000[137] = (String)Constants.cs<"c",6781>();
      var10000[138] = (String)Constants.cs<"c",6782>();
      var10000[139] = (String)Constants.cs<"c",6783>();
      var10000[140] = (String)Constants.cs<"c",6784>();
      var10000[141] = (String)Constants.cs<"c",6785>();
      var10000[142] = (String)Constants.cs<"c",6786>();
      var10000[143] = (String)Constants.cs<"c",6787>();
      var10000[144] = (String)Constants.cs<"c",6788>();
      var10000[145] = (String)Constants.cs<"c",6789>();
      var10000[146] = (String)Constants.cs<"c",6790>();
      var10000[147] = (String)Constants.cs<"c",6791>();
      var10000[148] = (String)Constants.cs<"c",6792>();
      var10000[149] = (String)Constants.cs<"c",6793>();
      var10000[150] = (String)Constants.cs<"c",6794>();
      var10000[151] = (String)Constants.cs<"c",6795>();
      var10000[152] = (String)Constants.cs<"c",6796>();
      var10000[153] = (String)Constants.cs<"c",6797>();
      var10000[154] = (String)Constants.cs<"c",6798>();
      var10000[155] = (String)Constants.cs<"c",6799>();
      var10000[156] = (String)Constants.cs<"c",6800>();
      var10000[157] = (String)Constants.cs<"c",6801>();
      var10000[158] = (String)Constants.cs<"c",6802>();
      var10000[159] = (String)Constants.cs<"c",6803>();
      var10000[160] = (String)Constants.cs<"c",6804>();
      var10000[161] = (String)Constants.cs<"c",6805>();
      var10000[162] = (String)Constants.cs<"c",6806>();
      var10000[163] = (String)Constants.cs<"c",6807>();
      var10000[164] = (String)Constants.cs<"c",6808>();
      var10000[165] = (String)Constants.cs<"c",6809>();
      var10000[166] = (String)Constants.cs<"c",6810>();
      var10000[167] = (String)Constants.cs<"c",6811>();
      var10000[168] = (String)Constants.cs<"c",6812>();
      var10000[169] = (String)Constants.cs<"c",6813>();
      var10000[170] = (String)Constants.cs<"c",6814>();
      var10000[171] = (String)Constants.cs<"c",6815>();
      var10000[172] = (String)Constants.cs<"c",6816>();
      var10000[173] = (String)Constants.cs<"c",6817>();
      var10000[174] = (String)Constants.cs<"c",6818>();
      var10000[175] = (String)Constants.cs<"c",6819>();
      var10000[176] = (String)Constants.cs<"c",6820>();
      var10000[177] = (String)Constants.cs<"c",6821>();
      var10000[178] = (String)Constants.cs<"c",6822>();
      var10000[179] = (String)Constants.cs<"c",6823>();
      var10000[180] = (String)Constants.cs<"c",6824>();
      var10000[181] = (String)Constants.cs<"c",6825>();
      var10000[182] = (String)Constants.cs<"c",6826>();
      var10000[183] = (String)Constants.cs<"c",6827>();
      var10000[184] = (String)Constants.cs<"c",6828>();
      var10000[185] = (String)Constants.cs<"c",6829>();
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = p[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(t[var4]);
            p[var4] = var5;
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
      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = t[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = e(var12, var10, var11);
            if (var13 != null) {
               p[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = f(var14[var15], var10, var11);
                  if (var13 != null) {
                     p[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",6830>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",6831>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = j((long)Constants.cl<"c",10584>(), 0L);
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
      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = t[var4];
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
               p[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",6832>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j((long)Constants.cl<"c",10585>(), 0L);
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
                     p[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",6833>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",6834>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",6835>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j((long)Constants.cl<"c",10586>(), 0L);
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
         if (var8 != 'h' && var8 != 202 && var8 != 198 && var8 != 'S') {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'e') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 231) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'h') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 202) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 198) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",6836>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",6837>()))
            .append((String)Constants.cs<"c",6838>())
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

   private static CallSite f(Lookup var0, String var1, MethodType var2) {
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
            (String)Constants.cs<"c",6839>() + (String)Constants.cs<"c",6840>() + var1 + (String)Constants.cs<"c",6841>() + var2.toString(), var5
         );
      }
   }
}
