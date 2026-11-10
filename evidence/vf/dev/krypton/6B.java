package dev.krypton;

import java.io.IOException;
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

public class 6b extends 5u {
   private 4C 6;
   private 49 1;
   private int 85;
   private static final long b = dev.krypton.d.a(4018590221701222373L, 2455367160569284907L, MethodHandles.lookup().lookupClass()).a(104392138241736L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] i;
   private static final Integer[] j;
   private static final Map k;
   private static final Object[] o = new Object[57];
   private static final String[] p = new String[57];

   public _b/* $VF was: 6b*/(long var1) {
      var1 = b ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",37854>()) & (long)Constants.cl<"c",37855>();
      super(var3);
      e<"¢">(this, c<"d">((int)Constants.ci<"c",4488>(), (long)Constants.cl<"c",37856>() ^ var1), (long)Constants.cl<"c",37857>(), var1);
   }

   @Override
   public native void _/* $VF was: 0*/(Object[] var1);

   @3T
   public void _/* $VF was: 1*/(4a param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/6b.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37858 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37859 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37860 ]
      // 011: land
      // 012: lstore 4
      // 014: dup2
      // 015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37861 ]
      // 018: lxor
      // 019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37862 ]
      // 01c: land
      // 01d: lstore 6
      // 01f: dup2
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37863 ]
      // 023: lxor
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37864 ]
      // 027: land
      // 028: lstore 8
      // 02a: dup2
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37865 ]
      // 02e: lxor
      // 02f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37866 ]
      // 032: land
      // 033: lstore 10
      // 035: dup2
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37867 ]
      // 039: lxor
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37868 ]
      // 03d: land
      // 03e: lstore 12
      // 040: dup2
      // 041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37869 ]
      // 044: lxor
      // 045: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37870 ]
      // 048: land
      // 049: lstore 14
      // 04b: dup2
      // 04c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37871 ]
      // 04f: lxor
      // 050: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37872 ]
      // 053: land
      // 054: lstore 16
      // 056: dup2
      // 057: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37873 ]
      // 05a: lxor
      // 05b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37874 ]
      // 05e: land
      // 05f: lstore 18
      // 061: dup2
      // 062: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37875 ]
      // 065: lxor
      // 066: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37876 ]
      // 069: land
      // 06a: lstore 20
      // 06c: dup2
      // 06d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37877 ]
      // 070: lxor
      // 071: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37878 ]
      // 074: land
      // 075: lstore 22
      // 077: pop2
      // 078: invokestatic dev/krypton/1.6 ()[Ldev/krypton/0Z;
      // 07b: astore 24
      // 07d: aload 0
      // 07e: aload 24
      // 080: ifnull 0a5
      // 083: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37879 ]
      // 086: lload 2
      // 087: invokedynamic ¤ (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6b.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37880 ]
      // 08f: lload 2
      // 090: invokedynamic ¤ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6b.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: ifnonnull 0a4
      // 098: goto 09f
      // 09b: invokestatic dev/krypton/6b.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 09e: athrow
      // 09f: return
      // 0a0: invokestatic dev/krypton/6b.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a3: athrow
      // 0a4: aload 0
      // 0a5: aload 24
      // 0a7: ifnull 0d9
      // 0aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37881 ]
      // 0ad: lload 2
      // 0ae: invokedynamic ¤ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6b.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: ifle 0d8
      // 0b6: goto 0bd
      // 0b9: invokestatic dev/krypton/6b.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0bc: athrow
      // 0bd: aload 0
      // 0be: dup
      // 0bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37882 ]
      // 0c2: lload 2
      // 0c3: invokedynamic ¤ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6b.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: bipush 1
      // 0c9: isub
      // 0ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37883 ]
      // 0cd: lload 2
      // 0ce: invokedynamic ¢ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6b.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: return
      // 0d4: invokestatic dev/krypton/6b.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d7: athrow
      // 0d8: aload 0
      // 0d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37884 ]
      // 0dc: lload 2
      // 0dd: invokedynamic ¤ (Ljava/lang/Object;JJ)Ldev/krypton/4C; bsm=dev/krypton/6b.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: lload 16
      // 0e4: bipush 1
      // 0e5: anewarray 161
      // 0e8: dup_x2
      // 0e9: dup_x2
      // 0ea: pop
      // 0eb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ee: bipush 0
      // 0ef: swap
      // 0f0: aastore
      // 0f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37885 ]
      // 0f4: lload 2
      // 0f5: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/6b.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: lload 10
      // 0fc: bipush 2
      // 0fd: anewarray 161
      // 100: dup_x2
      // 101: dup_x2
      // 102: pop
      // 103: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 106: bipush 1
      // 107: swap
      // 108: aastore
      // 109: dup_x1
      // 10a: swap
      // 10b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 10e: bipush 0
      // 10f: swap
      // 110: aastore
      // 111: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37886 ]
      // 114: lload 2
      // 115: invokedynamic N (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6b.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: ifeq 419
      // 11d: new dev/krypton/4Q
      // 120: dup
      // 121: aload 0
      // 122: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37887 ]
      // 125: lload 2
      // 126: invokedynamic ¤ (Ljava/lang/Object;JJ)Ldev/krypton/49; bsm=dev/krypton/6b.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37888 ]
      // 12e: lload 2
      // 12f: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6b.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: invokespecial dev/krypton/4Q.<init> (Ljava/lang/String;)V
      // 137: astore 25
      // 139: aload 0
      // 13a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37889 ]
      // 13d: lload 2
      // 13e: invokedynamic ¤ (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6b.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37890 ]
      // 146: lload 2
      // 147: invokedynamic ¤ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6b.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37891 ]
      // 14f: lload 2
      // 150: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/6b.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: d2i
      // 156: istore 26
      // 158: aload 0
      // 159: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37892 ]
      // 15c: lload 2
      // 15d: invokedynamic ¤ (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6b.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37893 ]
      // 165: lload 2
      // 166: invokedynamic ¤ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6b.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37894 ]
      // 16e: lload 2
      // 16f: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/6b.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: d2i
      // 175: istore 27
      // 177: aload 0
      // 178: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37895 ]
      // 17b: lload 2
      // 17c: invokedynamic ¤ (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6b.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37896 ]
      // 184: lload 2
      // 185: invokedynamic ¤ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6b.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37897 ]
      // 18d: lload 2
      // 18e: invokedynamic G (Ljava/lang/Object;JJ)D bsm=dev/krypton/6b.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 193: d2i
      // 194: istore 28
      // 196: new dev/krypton/7f
      // 199: dup
      // 19a: invokespecial dev/krypton/7f.<init> ()V
      // 19d: lload 12
      // 19f: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4489 ]
      // 1a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37898 ]
      // 1a4: lload 2
      // 1a5: lxor
      // 1a6: invokedynamic c (IJ)Ljava/lang/String; bsm=dev/krypton/6b.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ab: bipush 2
      // 1ac: anewarray 161
      // 1af: dup_x1
      // 1b0: swap
      // 1b1: bipush 1
      // 1b2: swap
      // 1b3: aastore
      // 1b4: dup_x2
      // 1b5: dup_x2
      // 1b6: pop
      // 1b7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1ba: bipush 0
      // 1bb: swap
      // 1bc: aastore
      // 1bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37899 ]
      // 1c0: lload 2
      // 1c1: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/7f; bsm=dev/krypton/6b.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c6: lload 20
      // 1c8: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4490 ]
      // 1ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37900 ]
      // 1cd: lload 2
      // 1ce: lxor
      // 1cf: invokedynamic c (IJ)Ljava/lang/String; bsm=dev/krypton/6b.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d4: bipush 2
      // 1d5: anewarray 161
      // 1d8: dup_x1
      // 1d9: swap
      // 1da: bipush 1
      // 1db: swap
      // 1dc: aastore
      // 1dd: dup_x2
      // 1de: dup_x2
      // 1df: pop
      // 1e0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1e3: bipush 0
      // 1e4: swap
      // 1e5: aastore
      // 1e6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37901 ]
      // 1e9: lload 2
      // 1ea: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/7f; bsm=dev/krypton/6b.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ef: ldc c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 22492 ]
      // 1f1: new java/lang/StringBuilder
      // 1f4: dup
      // 1f5: invokespecial java/lang/StringBuilder.<init> ()V
      // 1f8: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4491 ]
      // 1fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37902 ]
      // 1fe: lload 2
      // 1ff: lxor
      // 200: invokedynamic c (IJ)Ljava/lang/String; bsm=dev/krypton/6b.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 205: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37903 ]
      // 208: lload 2
      // 209: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/6b.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20e: iload 26
      // 210: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37904 ]
      // 213: lload 2
      // 214: invokedynamic G (Ljava/lang/Object;IJJ)Ljava/lang/StringBuilder; bsm=dev/krypton/6b.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 219: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4492 ]
      // 21c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37905 ]
      // 21f: lload 2
      // 220: lxor
      // 221: invokedynamic c (IJ)Ljava/lang/String; bsm=dev/krypton/6b.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 226: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37906 ]
      // 229: lload 2
      // 22a: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/6b.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37907 ]
      // 232: lload 2
      // 233: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6b.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 238: bipush 1
      // 239: lload 4
      // 23b: bipush 4
      // 23c: anewarray 161
      // 23f: dup_x2
      // 240: dup_x2
      // 241: pop
      // 242: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 245: bipush 3
      // 246: swap
      // 247: aastore
      // 248: dup_x1
      // 249: swap
      // 24a: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 24d: bipush 2
      // 24e: swap
      // 24f: aastore
      // 250: dup_x1
      // 251: swap
      // 252: bipush 1
      // 253: swap
      // 254: aastore
      // 255: dup_x1
      // 256: swap
      // 257: bipush 0
      // 258: swap
      // 259: aastore
      // 25a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37908 ]
      // 25d: lload 2
      // 25e: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/7f; bsm=dev/krypton/6b.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 263: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 22493 ]
      // 266: new java/lang/StringBuilder
      // 269: dup
      // 26a: invokespecial java/lang/StringBuilder.<init> ()V
      // 26d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4493 ]
      // 270: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37909 ]
      // 273: lload 2
      // 274: lxor
      // 275: invokedynamic c (IJ)Ljava/lang/String; bsm=dev/krypton/6b.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37910 ]
      // 27d: lload 2
      // 27e: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/6b.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 283: iload 27
      // 285: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37911 ]
      // 288: lload 2
      // 289: invokedynamic G (Ljava/lang/Object;IJJ)Ljava/lang/StringBuilder; bsm=dev/krypton/6b.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4494 ]
      // 291: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37912 ]
      // 294: lload 2
      // 295: lxor
      // 296: invokedynamic c (IJ)Ljava/lang/String; bsm=dev/krypton/6b.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37913 ]
      // 29e: lload 2
      // 29f: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/6b.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37914 ]
      // 2a7: lload 2
      // 2a8: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6b.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ad: bipush 1
      // 2ae: lload 4
      // 2b0: bipush 4
      // 2b1: anewarray 161
      // 2b4: dup_x2
      // 2b5: dup_x2
      // 2b6: pop
      // 2b7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2ba: bipush 3
      // 2bb: swap
      // 2bc: aastore
      // 2bd: dup_x1
      // 2be: swap
      // 2bf: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 2c2: bipush 2
      // 2c3: swap
      // 2c4: aastore
      // 2c5: dup_x1
      // 2c6: swap
      // 2c7: bipush 1
      // 2c8: swap
      // 2c9: aastore
      // 2ca: dup_x1
      // 2cb: swap
      // 2cc: bipush 0
      // 2cd: swap
      // 2ce: aastore
      // 2cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37915 ]
      // 2d2: lload 2
      // 2d3: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/7f; bsm=dev/krypton/6b.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d8: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 22494 ]
      // 2db: new java/lang/StringBuilder
      // 2de: dup
      // 2df: invokespecial java/lang/StringBuilder.<init> ()V
      // 2e2: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4495 ]
      // 2e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37916 ]
      // 2e8: lload 2
      // 2e9: lxor
      // 2ea: invokedynamic c (IJ)Ljava/lang/String; bsm=dev/krypton/6b.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37917 ]
      // 2f2: lload 2
      // 2f3: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/6b.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f8: iload 28
      // 2fa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37918 ]
      // 2fd: lload 2
      // 2fe: invokedynamic G (Ljava/lang/Object;IJJ)Ljava/lang/StringBuilder; bsm=dev/krypton/6b.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 303: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4496 ]
      // 306: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37919 ]
      // 309: lload 2
      // 30a: lxor
      // 30b: invokedynamic c (IJ)Ljava/lang/String; bsm=dev/krypton/6b.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 310: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37920 ]
      // 313: lload 2
      // 314: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/6b.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 319: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37921 ]
      // 31c: lload 2
      // 31d: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6b.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 322: bipush 1
      // 323: lload 4
      // 325: bipush 4
      // 326: anewarray 161
      // 329: dup_x2
      // 32a: dup_x2
      // 32b: pop
      // 32c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 32f: bipush 3
      // 330: swap
      // 331: aastore
      // 332: dup_x1
      // 333: swap
      // 334: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 337: bipush 2
      // 338: swap
      // 339: aastore
      // 33a: dup_x1
      // 33b: swap
      // 33c: bipush 1
      // 33d: swap
      // 33e: aastore
      // 33f: dup_x1
      // 340: swap
      // 341: bipush 0
      // 342: swap
      // 343: aastore
      // 344: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37922 ]
      // 347: lload 2
      // 348: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/7f; bsm=dev/krypton/6b.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34d: new dev/krypton/2l
      // 350: dup
      // 351: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4497 ]
      // 354: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37923 ]
      // 357: lload 2
      // 358: lxor
      // 359: invokedynamic d (IJ)I bsm=dev/krypton/6b.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4498 ]
      // 361: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37924 ]
      // 364: lload 2
      // 365: lxor
      // 366: invokedynamic d (IJ)I bsm=dev/krypton/6b.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36b: lload 18
      // 36d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4499 ]
      // 370: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37925 ]
      // 373: lload 2
      // 374: lxor
      // 375: invokedynamic d (IJ)I bsm=dev/krypton/6b.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37a: invokespecial dev/krypton/2l.<init> (IIJI)V
      // 37d: lload 22
      // 37f: dup2_x1
      // 380: pop2
      // 381: bipush 2
      // 382: anewarray 161
      // 385: dup_x1
      // 386: swap
      // 387: bipush 1
      // 388: swap
      // 389: aastore
      // 38a: dup_x2
      // 38b: dup_x2
      // 38c: pop
      // 38d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 390: bipush 0
      // 391: swap
      // 392: aastore
      // 393: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37926 ]
      // 396: lload 2
      // 397: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/7f; bsm=dev/krypton/6b.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4500 ]
      // 39f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37927 ]
      // 3a2: lload 2
      // 3a3: lxor
      // 3a4: invokedynamic c (IJ)Ljava/lang/String; bsm=dev/krypton/6b.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a9: lload 14
      // 3ab: aconst_null
      // 3ac: bipush 3
      // 3ad: anewarray 161
      // 3b0: dup_x1
      // 3b1: swap
      // 3b2: bipush 2
      // 3b3: swap
      // 3b4: aastore
      // 3b5: dup_x2
      // 3b6: dup_x2
      // 3b7: pop
      // 3b8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3bb: bipush 1
      // 3bc: swap
      // 3bd: aastore
      // 3be: dup_x1
      // 3bf: swap
      // 3c0: bipush 0
      // 3c1: swap
      // 3c2: aastore
      // 3c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37928 ]
      // 3c6: lload 2
      // 3c7: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/7f; bsm=dev/krypton/6b.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3cc: astore 29
      // 3ce: aload 25
      // 3d0: lload 8
      // 3d2: aload 29
      // 3d4: bipush 2
      // 3d5: anewarray 161
      // 3d8: dup_x1
      // 3d9: swap
      // 3da: bipush 1
      // 3db: swap
      // 3dc: aastore
      // 3dd: dup_x2
      // 3de: dup_x2
      // 3df: pop
      // 3e0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3e3: bipush 0
      // 3e4: swap
      // 3e5: aastore
      // 3e6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37929 ]
      // 3e9: lload 2
      // 3ea: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6b.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ef: lload 6
      // 3f1: aload 25
      // 3f3: invokedynamic run (JLdev/krypton/4Q;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, dev/krypton/6b.7 (JLdev/krypton/4Q;)V, ()V ]
      // 3f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37930 ]
      // 3fb: lload 2
      // 3fc: invokedynamic N (Ljava/lang/Object;JJ)Ljava/util/concurrent/CompletableFuture; bsm=dev/krypton/6b.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 401: pop
      // 402: aload 0
      // 403: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4501 ]
      // 406: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37931 ]
      // 409: lload 2
      // 40a: lxor
      // 40b: invokedynamic d (IJ)I bsm=dev/krypton/6b.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 410: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37932 ]
      // 413: lload 2
      // 414: invokedynamic ¢ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6b.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 419: return
   }

   private static void _/* $VF was: 7*/(long var0, 4Q var2) {
      var0 = b ^ var0;
      long var3 = (var0 ^ (long)Constants.cl<"c",37933>()) & (long)Constants.cl<"c",37934>();

      try {
         e<"G">(var2, new Object[]{var3}, (long)Constants.cl<"c",37935>(), var0);
      } catch (IOException var6) {
      }
   }

   static {
      a.b804821ee8d998c32.a.init(6b.class, 168);
      b();
      long var11 = b ^ 127767825741818L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[5];
      int var18 = 0;
      String var17 = "2£-=\u0080òï\u009dHú\u008a½¨yx\u001d 'ãs\u001clðÎ\u0018%!\u0081$\u0005\u0007\u000b\u001e?Î\u001a\u0097Q\u009dl\u0013\u0007\u001b¡Õá]\u009e\u007f\u0010 f\u0010\tÕôÃf\rV\u0001\n\u009b\u0018æÍ";
      int var19 = "2£-=\u0080òï\u009dHú\u008a½¨yx\u001d 'ãs\u001clðÎ\u0018%!\u0081$\u0005\u0007\u000b\u001e?Î\u001a\u0097Q\u009dl\u0013\u0007\u001b¡Õá]\u009e\u007f\u0010 f\u0010\tÕôÃf\rV\u0001\n\u009b\u0018æÍ"
         .length();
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
                     c = var20;
                     d = new String[5];
                     k = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[8];
                     int var3 = 0;
                     String var4 = "}·ï\u0007\u008be§ûg\u0018Îåò¼YS\u000e|>Àm\fÊÒ\\\u001cúdºÇyN\u0011ôM\u0015\u0091+Ì¯ä\u0087]Ó\u0013ý\u0086^";
                     int var5 = "}·ï\u0007\u008be§ûg\u0018Îåò¼YS\u000e|>Àm\fÊÒ\\\u001cúdºÇyN\u0011ôM\u0015\u0091+Ì¯ä\u0087]Ó\u0013ý\u0086^".length();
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
                                    i = var6;
                                    j = new Integer[8];
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "Ê&t\u0010<öE\u0017\t;ÝJ¾ËÁ$";
                                 var5 = "Ê&t\u0010<öE\u0017\t;ÝJ¾ËÁ$".length();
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

                  var17 = "Ü·\u0098\u00148\u000fü\u0082põÍáfüb\u009fÝFL\u0000\f«á\u009aY(ð\u008cnèÀ>\u0089\u0010Ü_\t7\nK(\u0091»\u0095â\u00004µ´÷;ö/D?¹9\"äT\u008e\u0099Ç\u001cÕ\u001cáº#\u0010°\tÓ©\u0006\u0091j{ô\u0002\r";
                  var19 = "Ü·\u0098\u00148\u000fü\u0082põÍáfüb\u009fÝFL\u0000\f«á\u009aY(ð\u008cnèÀ>\u0089\u0010Ü_\t7\nK(\u0091»\u0095â\u00004µ´÷;ö/D?¹9\"äT\u008e\u0099Ç\u001cÕ\u001cáº#\u0010°\tÓ©\u0006\u0091j{ô\u0002\r"
                     .length();
                  var16 = '(';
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
         if ((var5 = (int)Constants.ci<"c",4502>() & var0[var4]) < 192) {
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
      int var5 = var0 ^ (int)(var1 & (long)Constants.cl<"c",37936>()) ^ (int)Constants.ci<"c",4503>();
      if (d[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",22495>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",22496>()),
                  new IvParameterSpec(new byte[8])
               };
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException((String)Constants.cs<"c",22497>(), var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = c[var5].getBytes((String)Constants.cs<"c",22498>());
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
            (String)Constants.cs<"c",22499>() + (String)Constants.cs<"c",22500>() + var1 + (String)Constants.cs<"c",22501>() + var2.toString(), var5
         );
      }
   }

   private static int c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",37937>()) ^ (int)Constants.ci<"c",4504>();
      if (j[var3] == null) {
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
         long var5 = i[var3];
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
         Object[] var9 = (Object[])k.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",22502>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",22503>()),
                  new IvParameterSpec(new byte[8])
               };
               k.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException((String)Constants.cs<"c",22504>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",4505>()) << 24
            | (var10[5] & (int)Constants.ci<"c",4506>()) << 16
            | (var10[6] & (int)Constants.ci<"c",4507>()) << 8
            | var10[7] & (int)Constants.ci<"c",4508>();
         j[var3] = var15;
      }

      return j[var3];
   }

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = c(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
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
            (String)Constants.cs<"c",22505>() + (String)Constants.cs<"c",22506>() + var1 + (String)Constants.cs<"c",22507>() + var2.toString(), var5
         );
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (p[var4] != null) {
         return var4;
      } else {
         Object var5 = o[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 0;
               case 1 -> 14;
               case 2 -> 61;
               case 3 -> 9;
               case 4 -> 62;
               case 5 -> 5;
               case 6 -> 22;
               case 7 -> 24;
               case 8 -> 39;
               case 9 -> 12;
               case 10 -> 25;
               case 11 -> 49;
               case 12 -> 59;
               case 13 -> 35;
               case 14 -> 15;
               case 15 -> 32;
               case 16 -> 33;
               case 17 -> 16;
               case 18 -> 43;
               case 19 -> 42;
               case 20 -> 46;
               case 21 -> 56;
               case 22 -> 45;
               case 23 -> 6;
               case 24 -> 38;
               case 25 -> 26;
               case 26 -> 37;
               case 27 -> 4;
               case 28 -> 36;
               case 29 -> 27;
               case 30 -> 58;
               case 31 -> 19;
               case 32 -> 31;
               case 33 -> 53;
               case 34 -> 23;
               case 35 -> 28;
               case 36 -> 52;
               case 37 -> 21;
               case 38 -> 3;
               case 39 -> 47;
               case 40 -> 60;
               case 41 -> 57;
               case 42 -> 18;
               case 43 -> 30;
               case 44 -> 11;
               case 45 -> 1;
               case 46 -> 8;
               case 47 -> 54;
               case 48 -> 50;
               case 49 -> 29;
               case 50 -> 10;
               case 51 -> 7;
               case 52 -> 34;
               case 53 -> 48;
               case 54 -> 2;
               case 55 -> 13;
               case 56 -> 63;
               case 57 -> 44;
               case 58 -> 55;
               case 59 -> 17;
               case 60 -> 51;
               case 61 -> 20;
               case 62 -> 41;
               default -> 40;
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

            p[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      Object[] var10000 = o;
      o[0] = (String)Constants.cs<"c",22508>();
      var10000[1] = (String)Constants.cs<"c",22509>();
      var10000[2] = (String)Constants.cs<"c",22510>();
      var10000[3] = (String)Constants.cs<"c",22511>();
      var10000[4] = (String)Constants.cs<"c",22512>();
      var10000[5] = (String)Constants.cs<"c",22513>();
      var10000[6] = void.class;
      p[6] = (String)Constants.cs<"c",22514>();
      var10000[7] = (String)Constants.cs<"c",22515>();
      var10000[8] = (String)Constants.cs<"c",22516>();
      var10000[9] = (String)Constants.cs<"c",22517>();
      var10000[10] = (String)Constants.cs<"c",22518>();
      var10000[11] = int.class;
      p[11] = (String)Constants.cs<"c",22519>();
      var10000[12] = (String)Constants.cs<"c",22520>();
      var10000[13] = double.class;
      p[13] = (String)Constants.cs<"c",22521>();
      var10000[14] = (String)Constants.cs<"c",22522>();
      var10000[15] = (String)Constants.cs<"c",22523>();
      var10000[16] = (String)Constants.cs<"c",22524>();
      var10000[17] = (String)Constants.cs<"c",22525>();
      var10000[18] = (String)Constants.cs<"c",22526>();
      var10000[19] = (String)Constants.cs<"c",22527>();
      var10000[20] = (String)Constants.cs<"c",22528>();
      var10000[21] = (String)Constants.cs<"c",22529>();
      var10000[22] = (String)Constants.cs<"c",22530>();
      var10000[23] = (String)Constants.cs<"c",22531>();
      var10000[24] = (String)Constants.cs<"c",22532>();
      var10000[25] = (String)Constants.cs<"c",22533>();
      var10000[26] = boolean.class;
      p[26] = (String)Constants.cs<"c",22534>();
      var10000[27] = (String)Constants.cs<"c",22535>();
      var10000[28] = (String)Constants.cs<"c",22536>();
      var10000[29] = (String)Constants.cs<"c",22537>();
      var10000[30] = (String)Constants.cs<"c",22538>();
      var10000[31] = (String)Constants.cs<"c",22539>();
      var10000[32] = (String)Constants.cs<"c",22540>();
      var10000[33] = (String)Constants.cs<"c",22541>();
      var10000[34] = (String)Constants.cs<"c",22542>();
      var10000[35] = (String)Constants.cs<"c",22543>();
      var10000[36] = (String)Constants.cs<"c",22544>();
      var10000[37] = (String)Constants.cs<"c",22545>();
      var10000[38] = (String)Constants.cs<"c",22546>();
      var10000[39] = (String)Constants.cs<"c",22547>();
      var10000[40] = (String)Constants.cs<"c",22548>();
      var10000[41] = (String)Constants.cs<"c",22549>();
      var10000[42] = (String)Constants.cs<"c",22550>();
      var10000[43] = (String)Constants.cs<"c",22551>();
      var10000[44] = (String)Constants.cs<"c",22552>();
      var10000[45] = (String)Constants.cs<"c",22553>();
      var10000[46] = (String)Constants.cs<"c",22554>();
      var10000[47] = (String)Constants.cs<"c",22555>();
      var10000[48] = (String)Constants.cs<"c",22556>();
      var10000[49] = (String)Constants.cs<"c",22557>();
      var10000[50] = (String)Constants.cs<"c",22558>();
      var10000[51] = (String)Constants.cs<"c",22559>();
      var10000[52] = (String)Constants.cs<"c",22560>();
      var10000[53] = (String)Constants.cs<"c",22561>();
      var10000[54] = (String)Constants.cs<"c",22562>();
      var10000[55] = (String)Constants.cs<"c",22563>();
      var10000[56] = (String)Constants.cs<"c",22564>();
   }

   private static native Class f(long var0, long var2);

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
      Object var5 = o[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = p[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               o[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     o[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",22565>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",22566>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",37938>(), 0L);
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

   private static native Method d(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = o[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = p[var4];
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
               o[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",22567>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",37939>(), 0L);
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
                     o[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",22568>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",22569>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",22570>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",37940>(), 0L);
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
         if (var8 != 164 && var8 != 162 && var8 != 170 && var8 != 'B') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'G') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'N') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 164) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 162) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 170) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",22571>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",22572>()))
            .append((String)Constants.cs<"c",22573>())
            .append(var15.toString());
         throw new RuntimeException(var13.toString());
      }
   }

   private static native Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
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
            (String)Constants.cs<"c",22574>() + (String)Constants.cs<"c",22575>() + var1 + (String)Constants.cs<"c",22576>() + var2.toString(), var5
         );
      }
   }
}
