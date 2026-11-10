package dev.krypton;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1799;
import net.minecraft.class_1952;
import net.minecraft.class_2338;
import net.minecraft.class_2636;
import org.joml.Vector3f;

public class 6f extends 5u {
   private static final int 8;
   private static final int 2;
   private static final int 6u;
   private static final int 61;
   private static final int 6j;
   private static final int 6f;
   private static final int 6l;
   private static final class_1799 6H;
   private static final int 6B;
   private static final int 6M;
   private static final int 6T;
   private static final int 64;
   private static final int 6;
   private static final int 6w;
   private static final int 6k;
   private static final int 6t;
   private static final int 9;
   private static final int 6E;
   private static final int 6s;
   private static final int 0;
   private static final int 6A;
   private static final double 6x = 10.0;
   private static final double 6e = 8.0;
   private 4j 6Q;
   private 4j 63;
   private 4j 6N;
   private 4X 5;
   private 4j 6C;
   private 4X 6c;
   private 4j 6h;
   private 4j 6m;
   private 4X 6V;
   private 4j 6R;
   private 4j 6d;
   private 4j 6_;
   private 4j 6p;
   private 4T 6S;
   private 4T 67;
   private 4T 4;
   private 4T 6n;
   private final List 6b;
   private int 85;
   private final List 60;
   private final 2l 6q;
   private final 2l 3;
   private final Vector3f 6Y;
   private 5p 6P;
   private 6y 1;
   private static final long b;
   private static final String[] c;
   private static final String[] d;
   private static final Map e;
   private static final long[] i;
   private static final Integer[] j;
   private static final Map k;
   private static final Object[] o;
   private static final String[] p;

   public _f/* $VF was: 6f*/(int var1, int var2) {
      long var3 = ((long)var1 << 32 | (long)var2 << 32 >>> 32) ^ b;
      long var10001 = (var3 ^ (long)Constants.cl<"c",38075>()) & (long)Constants.cl<"c",38076>();
      int var5 = (int)(var10001 >>> 48);
      int var6 = (int)(var10001 << 16 >>> 48);
      int var7 = (int)(var10001 << 32 >>> 32);
      long var8 = (var3 ^ (long)Constants.cl<"c",38077>()) & (long)Constants.cl<"c",38078>();
      super(var8);
      this.6b = new ArrayList();
      this.60 = new ArrayList();
      this.6q = new 2l((short)var5, (char)var6, var7);
      this.3 = new 2l((short)var5, (char)var6, var7);
      this.6Y = new Vector3f();
   }

   @Override
   public native void _/* $VF was: 0*/(Object[] var1);

   @Override
   public native void _/* $VF was: 4*/();

   @Override
   public native void _/* $VF was: 3*/();

   @3T
   public void _/* $VF was: 8*/(4a param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/6f.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38079 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38080 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38081 ]
      // 011: land
      // 012: lstore 4
      // 014: dup2
      // 015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38082 ]
      // 018: lxor
      // 019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38083 ]
      // 01c: land
      // 01d: lstore 6
      // 01f: dup2
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38084 ]
      // 023: lxor
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38085 ]
      // 027: land
      // 028: lstore 8
      // 02a: dup2
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38086 ]
      // 02e: lxor
      // 02f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38087 ]
      // 032: land
      // 033: lstore 10
      // 035: dup2
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38088 ]
      // 039: lxor
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38089 ]
      // 03d: land
      // 03e: dup2
      // 03f: bipush 48
      // 041: lushr
      // 042: l2i
      // 043: istore 12
      // 045: dup2
      // 046: bipush 16
      // 048: lshl
      // 049: bipush 48
      // 04b: lushr
      // 04c: l2i
      // 04d: istore 13
      // 04f: dup2
      // 050: bipush 32
      // 052: lshl
      // 053: bipush 32
      // 055: lushr
      // 056: l2i
      // 057: istore 14
      // 059: pop2
      // 05a: dup2
      // 05b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38090 ]
      // 05e: lxor
      // 05f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38091 ]
      // 062: land
      // 063: lstore 15
      // 065: dup2
      // 066: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38092 ]
      // 069: lxor
      // 06a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38093 ]
      // 06d: land
      // 06e: lstore 17
      // 070: dup2
      // 071: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38094 ]
      // 074: lxor
      // 075: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38095 ]
      // 078: land
      // 079: lstore 19
      // 07b: pop2
      // 07c: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 07f: astore 21
      // 081: aload 0
      // 082: aload 21
      // 084: ifnonnull 0ab
      // 087: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38096 ]
      // 08a: lload 2
      // 08b: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38097 ]
      // 093: lload 2
      // 094: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: ifnull 0cc
      // 09c: goto 0a3
      // 09f: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a2: athrow
      // 0a3: aload 0
      // 0a4: goto 0ab
      // 0a7: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0aa: athrow
      // 0ab: aload 21
      // 0ad: ifnonnull 0e8
      // 0b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38098 ]
      // 0b3: lload 2
      // 0b4: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38099 ]
      // 0bc: lload 2
      // 0bd: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: ifnonnull 0d1
      // 0c5: goto 0cc
      // 0c8: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0cb: athrow
      // 0cc: return
      // 0cd: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d0: athrow
      // 0d1: aload 0
      // 0d2: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4538 ]
      // 0d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38100 ]
      // 0d7: lload 2
      // 0d8: lxor
      // 0d9: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38101 ]
      // 0e1: lload 2
      // 0e2: invokedynamic T (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: aload 0
      // 0e8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38102 ]
      // 0eb: lload 2
      // 0ec: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38103 ]
      // 0f4: lload 2
      // 0f5: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_757; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38104 ]
      // 0fd: lload 2
      // 0fe: invokedynamic û (Ljava/lang/Object;JJ)Lnet/minecraft/class_4184; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38105 ]
      // 106: lload 2
      // 107: invokedynamic û (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: astore 22
      // 10e: aload 0
      // 10f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38106 ]
      // 112: lload 2
      // 113: invokedynamic ç (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: lload 8
      // 11a: bipush 1
      // 11b: anewarray 256
      // 11e: dup_x2
      // 11f: dup_x2
      // 120: pop
      // 121: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 124: bipush 0
      // 125: swap
      // 126: aastore
      // 127: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38107 ]
      // 12a: lload 2
      // 12b: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: aload 0
      // 131: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38108 ]
      // 134: lload 2
      // 135: invokedynamic ç (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: lload 8
      // 13c: bipush 1
      // 13d: anewarray 256
      // 140: dup_x2
      // 141: dup_x2
      // 142: pop
      // 143: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 146: bipush 0
      // 147: swap
      // 148: aastore
      // 149: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38109 ]
      // 14c: lload 2
      // 14d: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: dmul
      // 153: dstore 23
      // 155: aload 0
      // 156: aload 21
      // 158: ifnonnull 1ac
      // 15b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38110 ]
      // 15e: lload 2
      // 15f: invokedynamic ç (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: lload 10
      // 166: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38111 ]
      // 169: lload 2
      // 16a: invokedynamic û (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16f: ifne 1a4
      // 172: goto 179
      // 175: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 178: athrow
      // 179: aload 0
      // 17a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38112 ]
      // 17d: lload 2
      // 17e: invokedynamic ç (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 183: aload 21
      // 185: ifnonnull 49b
      // 188: goto 18f
      // 18b: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 18e: athrow
      // 18f: lload 10
      // 191: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38113 ]
      // 194: lload 2
      // 195: invokedynamic û (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: ifeq 491
      // 19d: goto 1a4
      // 1a0: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1a3: athrow
      // 1a4: aload 0
      // 1a5: goto 1ac
      // 1a8: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1ab: athrow
      // 1ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38114 ]
      // 1af: lload 2
      // 1b0: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38115 ]
      // 1b8: lload 2
      // 1b9: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38116 ]
      // 1c1: lload 2
      // 1c2: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/Iterable; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38117 ]
      // 1ca: lload 2
      // 1cb: invokedynamic û (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d0: astore 25
      // 1d2: aload 25
      // 1d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38118 ]
      // 1d7: lload 2
      // 1d8: invokedynamic û (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dd: ifeq 491
      // 1e0: aload 25
      // 1e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38119 ]
      // 1e5: lload 2
      // 1e6: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1eb: checkcast net/minecraft/class_1297
      // 1ee: astore 26
      // 1f0: aload 21
      // 1f2: ifnonnull 4e7
      // 1f5: aload 26
      // 1f7: aload 21
      // 1f9: ifnonnull 224
      // 1fc: goto 203
      // 1ff: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 202: athrow
      // 203: aload 22
      // 205: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38120 ]
      // 208: lload 2
      // 209: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20e: dload 23
      // 210: dcmpl
      // 211: ifle 222
      // 214: goto 21b
      // 217: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 21a: athrow
      // 21b: goto 1d2
      // 21e: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 221: athrow
      // 222: aload 26
      // 224: aload 21
      // 226: ifnonnull 3c0
      // 229: instanceof net/minecraft/class_1657
      // 22c: ifeq 3b7
      // 22f: goto 236
      // 232: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 235: athrow
      // 236: aload 26
      // 238: checkcast net/minecraft/class_1657
      // 23b: astore 27
      // 23d: aload 0
      // 23e: aload 21
      // 240: ifnonnull 269
      // 243: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38121 ]
      // 246: lload 2
      // 247: invokedynamic ç (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24c: lload 10
      // 24e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38122 ]
      // 251: lload 2
      // 252: invokedynamic û (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 257: ifne 268
      // 25a: goto 261
      // 25d: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 260: athrow
      // 261: goto 1d2
      // 264: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 267: athrow
      // 268: aload 0
      // 269: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38123 ]
      // 26c: lload 2
      // 26d: invokedynamic ç (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 272: aload 21
      // 274: ifnonnull 2eb
      // 277: lload 10
      // 279: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38124 ]
      // 27c: lload 2
      // 27d: invokedynamic û (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 282: ifeq 2d5
      // 285: goto 28c
      // 288: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 28b: athrow
      // 28c: aload 27
      // 28e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38125 ]
      // 291: lload 2
      // 292: invokedynamic û (Ljava/lang/Object;JJ)Ljava/util/UUID; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 297: aload 0
      // 298: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38126 ]
      // 29b: lload 2
      // 29c: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38127 ]
      // 2a4: lload 2
      // 2a5: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38128 ]
      // 2ad: lload 2
      // 2ae: invokedynamic û (Ljava/lang/Object;JJ)Ljava/util/UUID; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38129 ]
      // 2b6: lload 2
      // 2b7: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bc: aload 21
      // 2be: ifnonnull 2f6
      // 2c1: goto 2c8
      // 2c4: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2c7: athrow
      // 2c8: ifeq 2d5
      // 2cb: goto 2d2
      // 2ce: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2d1: athrow
      // 2d2: goto 1d2
      // 2d5: aload 0
      // 2d6: aload 21
      // 2d8: ifnonnull 360
      // 2db: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38130 ]
      // 2de: lload 2
      // 2df: invokedynamic ç (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e4: goto 2eb
      // 2e7: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2ea: athrow
      // 2eb: lload 10
      // 2ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38131 ]
      // 2f0: lload 2
      // 2f1: invokedynamic û (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f6: ifeq 35f
      // 2f9: aload 0
      // 2fa: aload 21
      // 2fc: ifnonnull 360
      // 2ff: goto 306
      // 302: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 305: athrow
      // 306: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38132 ]
      // 309: lload 2
      // 30a: invokedynamic ç (Ljava/lang/Object;JJ)Ldev/krypton/5p; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30f: ifnull 35f
      // 312: goto 319
      // 315: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 318: athrow
      // 319: aload 0
      // 31a: aload 21
      // 31c: ifnonnull 360
      // 31f: goto 326
      // 322: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 325: athrow
      // 326: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38133 ]
      // 329: lload 2
      // 32a: invokedynamic ç (Ljava/lang/Object;JJ)Ldev/krypton/5p; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32f: aload 27
      // 331: lload 19
      // 333: bipush 2
      // 334: anewarray 256
      // 337: dup_x2
      // 338: dup_x2
      // 339: pop
      // 33a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 33d: bipush 1
      // 33e: swap
      // 33f: aastore
      // 340: dup_x1
      // 341: swap
      // 342: bipush 0
      // 343: swap
      // 344: aastore
      // 345: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38134 ]
      // 348: lload 2
      // 349: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34e: ifeq 35f
      // 351: goto 358
      // 354: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 357: athrow
      // 358: goto 1d2
      // 35b: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 35e: athrow
      // 35f: aload 0
      // 360: aload 0
      // 361: iload 12
      // 363: i2c
      // 364: iload 13
      // 366: i2c
      // 367: iload 14
      // 369: bipush 3
      // 36a: anewarray 256
      // 36d: dup_x1
      // 36e: swap
      // 36f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 372: bipush 2
      // 373: swap
      // 374: aastore
      // 375: dup_x1
      // 376: swap
      // 377: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 37a: bipush 1
      // 37b: swap
      // 37c: aastore
      // 37d: dup_x1
      // 37e: swap
      // 37f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 382: bipush 0
      // 383: swap
      // 384: aastore
      // 385: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38135 ]
      // 388: lload 2
      // 389: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/8u; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38e: lload 6
      // 390: aload 27
      // 392: bipush 3
      // 393: anewarray 256
      // 396: dup_x1
      // 397: swap
      // 398: bipush 2
      // 399: swap
      // 39a: aastore
      // 39b: dup_x2
      // 39c: dup_x2
      // 39d: pop
      // 39e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3a1: bipush 1
      // 3a2: swap
      // 3a3: aastore
      // 3a4: dup_x1
      // 3a5: swap
      // 3a6: bipush 0
      // 3a7: swap
      // 3a8: aastore
      // 3a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38136 ]
      // 3ac: lload 2
      // 3ad: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b2: aload 21
      // 3b4: ifnull 48c
      // 3b7: aload 26
      // 3b9: goto 3c0
      // 3bc: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3bf: athrow
      // 3c0: aload 21
      // 3c2: ifnonnull 3db
      // 3c5: instanceof net/minecraft/class_1542
      // 3c8: ifeq 48c
      // 3cb: goto 3d2
      // 3ce: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3d1: athrow
      // 3d2: aload 26
      // 3d4: goto 3db
      // 3d7: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3da: athrow
      // 3db: checkcast net/minecraft/class_1542
      // 3de: astore 28
      // 3e0: aload 0
      // 3e1: aload 21
      // 3e3: ifnonnull 40c
      // 3e6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38137 ]
      // 3e9: lload 2
      // 3ea: invokedynamic ç (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ef: lload 10
      // 3f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38138 ]
      // 3f4: lload 2
      // 3f5: invokedynamic û (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fa: ifne 40b
      // 3fd: goto 404
      // 400: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 403: athrow
      // 404: goto 1d2
      // 407: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 40a: athrow
      // 40b: aload 0
      // 40c: aload 21
      // 40e: ifnonnull 477
      // 411: aload 0
      // 412: iload 12
      // 414: i2c
      // 415: iload 13
      // 417: i2c
      // 418: iload 14
      // 41a: bipush 3
      // 41b: anewarray 256
      // 41e: dup_x1
      // 41f: swap
      // 420: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 423: bipush 2
      // 424: swap
      // 425: aastore
      // 426: dup_x1
      // 427: swap
      // 428: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 42b: bipush 1
      // 42c: swap
      // 42d: aastore
      // 42e: dup_x1
      // 42f: swap
      // 430: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 433: bipush 0
      // 434: swap
      // 435: aastore
      // 436: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38139 ]
      // 439: lload 2
      // 43a: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/8u; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43f: lload 15
      // 441: dup2_x1
      // 442: pop2
      // 443: aload 28
      // 445: bipush 3
      // 446: anewarray 256
      // 449: dup_x1
      // 44a: swap
      // 44b: bipush 2
      // 44c: swap
      // 44d: aastore
      // 44e: dup_x1
      // 44f: swap
      // 450: bipush 1
      // 451: swap
      // 452: aastore
      // 453: dup_x2
      // 454: dup_x2
      // 455: pop
      // 456: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 459: bipush 0
      // 45a: swap
      // 45b: aastore
      // 45c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38140 ]
      // 45f: lload 2
      // 460: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 465: ifne 48c
      // 468: goto 46f
      // 46b: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 46e: athrow
      // 46f: aload 0
      // 470: goto 477
      // 473: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 476: athrow
      // 477: dup
      // 478: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38141 ]
      // 47b: lload 2
      // 47c: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 481: bipush 1
      // 482: isub
      // 483: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38142 ]
      // 486: lload 2
      // 487: invokedynamic T (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48c: aload 21
      // 48e: ifnull 1d2
      // 491: aload 0
      // 492: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38143 ]
      // 495: lload 2
      // 496: invokedynamic ç (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49b: lload 10
      // 49d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38144 ]
      // 4a0: lload 2
      // 4a1: invokedynamic û (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a6: aload 21
      // 4a8: ifnonnull 4e8
      // 4ab: ifeq 4e7
      // 4ae: goto 4b5
      // 4b1: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4b4: athrow
      // 4b5: aload 0
      // 4b6: lload 17
      // 4b8: aload 22
      // 4ba: dload 23
      // 4bc: bipush 3
      // 4bd: anewarray 256
      // 4c0: dup_x2
      // 4c1: dup_x2
      // 4c2: pop
      // 4c3: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4c6: bipush 2
      // 4c7: swap
      // 4c8: aastore
      // 4c9: dup_x1
      // 4ca: swap
      // 4cb: bipush 1
      // 4cc: swap
      // 4cd: aastore
      // 4ce: dup_x2
      // 4cf: dup_x2
      // 4d0: pop
      // 4d1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4d4: bipush 0
      // 4d5: swap
      // 4d6: aastore
      // 4d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38145 ]
      // 4da: lload 2
      // 4db: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e0: goto 4e7
      // 4e3: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4e6: athrow
      // 4e7: bipush 0
      // 4e8: istore 25
      // 4ea: iload 25
      // 4ec: aload 0
      // 4ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38146 ]
      // 4f0: lload 2
      // 4f1: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f6: if_icmpge 565
      // 4f9: aload 0
      // 4fa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38147 ]
      // 4fd: lload 2
      // 4fe: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 503: iload 25
      // 505: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38148 ]
      // 508: lload 2
      // 509: invokedynamic û (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50e: aload 21
      // 510: ifnonnull 58c
      // 513: checkcast dev/krypton/8u
      // 516: aload 0
      // 517: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38149 ]
      // 51a: lload 2
      // 51b: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 520: iload 25
      // 522: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38150 ]
      // 525: lload 2
      // 526: invokedynamic û (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52b: checkcast dev/krypton/8u
      // 52e: lload 4
      // 530: aload 22
      // 532: bipush 2
      // 533: anewarray 256
      // 536: dup_x1
      // 537: swap
      // 538: bipush 1
      // 539: swap
      // 53a: aastore
      // 53b: dup_x2
      // 53c: dup_x2
      // 53d: pop
      // 53e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 541: bipush 0
      // 542: swap
      // 543: aastore
      // 544: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38151 ]
      // 547: lload 2
      // 548: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38152 ]
      // 550: lload 2
      // 551: invokedynamic T (Ljava/lang/Object;DJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 556: aload 21
      // 558: iinc 25 1
      // 55b: ifnull 4ea
      // 55e: goto 565
      // 561: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 564: athrow
      // 565: bipush 1
      // 566: istore 25
      // 568: iload 25
      // 56a: aload 0
      // 56b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38153 ]
      // 56e: lload 2
      // 56f: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 574: if_icmpge 645
      // 577: aload 0
      // 578: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38154 ]
      // 57b: lload 2
      // 57c: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 581: iload 25
      // 583: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38155 ]
      // 586: lload 2
      // 587: invokedynamic û (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58c: checkcast dev/krypton/8u
      // 58f: astore 26
      // 591: iload 25
      // 593: bipush 1
      // 594: isub
      // 595: istore 27
      // 597: iload 27
      // 599: iflt 623
      // 59c: aload 0
      // 59d: aload 21
      // 59f: ifnonnull 63c
      // 5a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38156 ]
      // 5a5: lload 2
      // 5a6: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ab: iload 27
      // 5ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38157 ]
      // 5b0: lload 2
      // 5b1: invokedynamic û (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b6: aload 21
      // 5b8: ifnonnull 63c
      // 5bb: goto 5c2
      // 5be: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5c1: athrow
      // 5c2: checkcast dev/krypton/8u
      // 5c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38158 ]
      // 5c8: lload 2
      // 5c9: invokedynamic ç (Ljava/lang/Object;JJ)D bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ce: aload 26
      // 5d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38159 ]
      // 5d3: lload 2
      // 5d4: invokedynamic ç (Ljava/lang/Object;JJ)D bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d9: dcmpg
      // 5da: ifge 623
      // 5dd: goto 5e4
      // 5e0: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5e3: athrow
      // 5e4: aload 0
      // 5e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38160 ]
      // 5e8: lload 2
      // 5e9: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ee: iload 27
      // 5f0: bipush 1
      // 5f1: iadd
      // 5f2: aload 0
      // 5f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38161 ]
      // 5f6: lload 2
      // 5f7: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5fc: iload 27
      // 5fe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38162 ]
      // 601: lload 2
      // 602: invokedynamic û (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 607: checkcast dev/krypton/8u
      // 60a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38163 ]
      // 60d: lload 2
      // 60e: invokedynamic û (Ljava/lang/Object;ILjava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 613: pop
      // 614: aload 21
      // 616: iinc 27 -1
      // 619: ifnull 597
      // 61c: goto 623
      // 61f: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 622: athrow
      // 623: aload 0
      // 624: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38164 ]
      // 627: lload 2
      // 628: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62d: iload 27
      // 62f: bipush 1
      // 630: iadd
      // 631: aload 26
      // 633: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38165 ]
      // 636: lload 2
      // 637: invokedynamic û (Ljava/lang/Object;ILjava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63c: pop
      // 63d: aload 21
      // 63f: iinc 25 1
      // 642: ifnull 568
      // 645: return
   }

   private void __/* $VF was: 0_*/(Object[] param1) {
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
      // 004: checkcast net/minecraft/class_243
      // 007: astore 6
      // 009: dup
      // 00a: bipush 2
      // 00b: aaload
      // 00c: checkcast java/lang/Double
      // 00f: invokevirtual java/lang/Double.doubleValue ()D
      // 012: dstore 2
      // 013: dup
      // 014: bipush 0
      // 015: aaload
      // 016: checkcast java/lang/Long
      // 019: invokevirtual java/lang/Long.longValue ()J
      // 01c: lstore 4
      // 01e: pop
      // 01f: getstatic dev/krypton/6f.b J
      // 022: lload 4
      // 024: lxor
      // 025: lstore 4
      // 027: lload 4
      // 029: dup2
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38166 ]
      // 02d: lxor
      // 02e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38167 ]
      // 031: land
      // 032: dup2
      // 033: bipush 32
      // 035: lushr
      // 036: l2i
      // 037: istore 7
      // 039: dup2
      // 03a: bipush 32
      // 03c: lshl
      // 03d: bipush 48
      // 03f: lushr
      // 040: l2i
      // 041: istore 8
      // 043: dup2
      // 044: bipush 48
      // 046: lshl
      // 047: bipush 48
      // 049: lushr
      // 04a: l2i
      // 04b: istore 9
      // 04d: pop2
      // 04e: dup2
      // 04f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38168 ]
      // 052: lxor
      // 053: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38169 ]
      // 056: land
      // 057: lstore 10
      // 059: dup2
      // 05a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38170 ]
      // 05d: lxor
      // 05e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38171 ]
      // 061: land
      // 062: dup2
      // 063: bipush 48
      // 065: lushr
      // 066: l2i
      // 067: istore 12
      // 069: dup2
      // 06a: bipush 16
      // 06c: lshl
      // 06d: bipush 48
      // 06f: lushr
      // 070: l2i
      // 071: istore 13
      // 073: dup2
      // 074: bipush 32
      // 076: lshl
      // 077: bipush 32
      // 079: lushr
      // 07a: l2i
      // 07b: istore 14
      // 07d: pop2
      // 07e: pop2
      // 07f: aload 0
      // 080: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38172 ]
      // 083: lload 4
      // 085: invokedynamic ç (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: lload 10
      // 08c: bipush 1
      // 08d: anewarray 256
      // 090: dup_x2
      // 091: dup_x2
      // 092: pop
      // 093: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 096: bipush 0
      // 097: swap
      // 098: aastore
      // 099: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38173 ]
      // 09c: lload 4
      // 09e: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2261 ]
      // 0a6: ddiv
      // 0a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38174 ]
      // 0aa: lload 4
      // 0ac: invokedynamic º (DJJ)D bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: d2i
      // 0b2: istore 16
      // 0b4: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 0b7: aload 6
      // 0b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38175 ]
      // 0bc: lload 4
      // 0be: invokedynamic ç (Ljava/lang/Object;JJ)D bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38176 ]
      // 0c6: lload 4
      // 0c8: invokedynamic º (DJJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: bipush 4
      // 0ce: ishr
      // 0cf: istore 17
      // 0d1: astore 15
      // 0d3: aload 6
      // 0d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38177 ]
      // 0d8: lload 4
      // 0da: invokedynamic ç (Ljava/lang/Object;JJ)D bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38178 ]
      // 0e2: lload 4
      // 0e4: invokedynamic º (DJJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: bipush 4
      // 0ea: ishr
      // 0eb: istore 18
      // 0ed: iload 17
      // 0ef: iload 16
      // 0f1: isub
      // 0f2: istore 19
      // 0f4: iload 19
      // 0f6: iload 17
      // 0f8: iload 16
      // 0fa: iadd
      // 0fb: if_icmpgt 307
      // 0fe: iload 18
      // 100: iload 16
      // 102: isub
      // 103: istore 20
      // 105: iload 20
      // 107: iload 18
      // 109: iload 16
      // 10b: iadd
      // 10c: if_icmpgt 2f6
      // 10f: aload 0
      // 110: aload 15
      // 112: ifnonnull 153
      // 115: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38179 ]
      // 118: lload 4
      // 11a: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38180 ]
      // 122: lload 4
      // 124: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: iload 19
      // 12b: iload 20
      // 12d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38181 ]
      // 130: lload 4
      // 132: invokedynamic û (Ljava/lang/Object;IIJJ)Z bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: aload 15
      // 139: ifnonnull 0f6
      // 13c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38182 ]
      // 13f: lload 4
      // 141: lcmp
      // 142: iflt 103
      // 145: goto 14c
      // 148: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 14b: athrow
      // 14c: ifne 152
      // 14f: goto 2ee
      // 152: aload 0
      // 153: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38183 ]
      // 156: lload 4
      // 158: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38184 ]
      // 160: lload 4
      // 162: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167: iload 19
      // 169: iload 20
      // 16b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38185 ]
      // 16e: lload 4
      // 170: invokedynamic û (Ljava/lang/Object;IIJJ)Lnet/minecraft/class_2818; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 175: astore 21
      // 177: aload 21
      // 179: aload 15
      // 17b: ifnonnull 193
      // 17e: ifnonnull 191
      // 181: goto 188
      // 184: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 187: athrow
      // 188: lload 4
      // 18a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38186 ]
      // 18d: lcmp
      // 18e: ifle 2ee
      // 191: aload 21
      // 193: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38187 ]
      // 196: lload 4
      // 198: invokedynamic û (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19d: astore 22
      // 19f: aload 22
      // 1a1: aload 15
      // 1a3: ifnonnull 1c3
      // 1a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38188 ]
      // 1a9: lload 4
      // 1ab: invokedynamic û (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b0: ifeq 1c1
      // 1b3: goto 1ba
      // 1b6: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1b9: athrow
      // 1ba: goto 2ee
      // 1bd: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1c0: athrow
      // 1c1: aload 22
      // 1c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38189 ]
      // 1c6: lload 4
      // 1c8: invokedynamic û (Ljava/lang/Object;JJ)Ljava/util/Collection; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38190 ]
      // 1d0: lload 4
      // 1d2: invokedynamic û (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d7: astore 23
      // 1d9: aload 23
      // 1db: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38191 ]
      // 1de: lload 4
      // 1e0: invokedynamic û (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e5: ifeq 2ee
      // 1e8: aload 23
      // 1ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38192 ]
      // 1ed: lload 4
      // 1ef: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f4: checkcast net/minecraft/class_2586
      // 1f7: astore 24
      // 1f9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38193 ]
      // 1fc: lload 4
      // 1fe: lcmp
      // 1ff: ifle 2f1
      // 202: aload 15
      // 204: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38194 ]
      // 207: lload 4
      // 209: lcmp
      // 20a: iflt 2f3
      // 20d: ifnonnull 2f1
      // 210: aload 24
      // 212: aload 15
      // 214: ifnonnull 236
      // 217: goto 21e
      // 21a: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 21d: athrow
      // 21e: instanceof net/minecraft/class_2636
      // 221: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38195 ]
      // 224: lload 4
      // 226: lcmp
      // 227: iflt 1e5
      // 22a: ifeq 1d9
      // 22d: goto 234
      // 230: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 233: athrow
      // 234: aload 24
      // 236: checkcast net/minecraft/class_2636
      // 239: astore 25
      // 23b: aload 15
      // 23d: aload 25
      // 23f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38196 ]
      // 242: lload 4
      // 244: invokedynamic û (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 249: astore 26
      // 24b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38197 ]
      // 24e: lload 4
      // 250: lcmp
      // 251: iflt 2eb
      // 254: ifnonnull 2e9
      // 257: aload 26
      // 259: aload 6
      // 25b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38198 ]
      // 25e: lload 4
      // 260: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 265: dload 2
      // 266: dcmpl
      // 267: ifle 278
      // 26a: goto 271
      // 26d: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 270: athrow
      // 271: goto 1d9
      // 274: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 277: athrow
      // 278: aload 0
      // 279: aload 0
      // 27a: iload 12
      // 27c: i2c
      // 27d: iload 13
      // 27f: i2c
      // 280: iload 14
      // 282: bipush 3
      // 283: anewarray 256
      // 286: dup_x1
      // 287: swap
      // 288: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 28b: bipush 2
      // 28c: swap
      // 28d: aastore
      // 28e: dup_x1
      // 28f: swap
      // 290: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 293: bipush 1
      // 294: swap
      // 295: aastore
      // 296: dup_x1
      // 297: swap
      // 298: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 29b: bipush 0
      // 29c: swap
      // 29d: aastore
      // 29e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38199 ]
      // 2a1: lload 4
      // 2a3: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/8u; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a8: iload 7
      // 2aa: iload 8
      // 2ac: aload 25
      // 2ae: iload 9
      // 2b0: i2c
      // 2b1: aload 26
      // 2b3: bipush 6
      // 2b5: anewarray 256
      // 2b8: dup_x1
      // 2b9: swap
      // 2ba: bipush 5
      // 2bb: swap
      // 2bc: aastore
      // 2bd: dup_x1
      // 2be: swap
      // 2bf: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2c2: bipush 4
      // 2c3: swap
      // 2c4: aastore
      // 2c5: dup_x1
      // 2c6: swap
      // 2c7: bipush 3
      // 2c8: swap
      // 2c9: aastore
      // 2ca: dup_x1
      // 2cb: swap
      // 2cc: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2cf: bipush 2
      // 2d0: swap
      // 2d1: aastore
      // 2d2: dup_x1
      // 2d3: swap
      // 2d4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2d7: bipush 1
      // 2d8: swap
      // 2d9: aastore
      // 2da: dup_x1
      // 2db: swap
      // 2dc: bipush 0
      // 2dd: swap
      // 2de: aastore
      // 2df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38200 ]
      // 2e2: lload 4
      // 2e4: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e9: aload 15
      // 2eb: ifnull 1d9
      // 2ee: iinc 20 1
      // 2f1: aload 15
      // 2f3: ifnull 105
      // 2f6: lload 4
      // 2f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38201 ]
      // 2fb: lcmp
      // 2fc: ifge 2ee
      // 2ff: iinc 19 1
      // 302: aload 15
      // 304: ifnull 0f4
      // 307: return
   }

   private 8u _/* $VF was: 5*/(Object[] param1) {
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
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast java/lang/Integer
      // 011: invokevirtual java/lang/Integer.intValue ()I
      // 014: istore 4
      // 016: dup
      // 017: bipush 1
      // 018: aaload
      // 019: checkcast java/lang/Integer
      // 01c: invokevirtual java/lang/Integer.intValue ()I
      // 01f: istore 2
      // 020: pop
      // 021: iload 4
      // 023: i2l
      // 024: bipush 48
      // 026: lshl
      // 027: iload 2
      // 028: i2l
      // 029: bipush 48
      // 02b: lshl
      // 02c: bipush 16
      // 02e: lushr
      // 02f: lor
      // 030: iload 3
      // 031: i2l
      // 032: bipush 32
      // 034: lshl
      // 035: bipush 32
      // 037: lushr
      // 038: lor
      // 039: getstatic dev/krypton/6f.b J
      // 03c: lxor
      // 03d: lstore 5
      // 03f: lload 5
      // 041: dup2
      // 042: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38202 ]
      // 045: lxor
      // 046: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38203 ]
      // 049: land
      // 04a: dup2
      // 04b: bipush 48
      // 04d: lushr
      // 04e: l2i
      // 04f: istore 7
      // 051: dup2
      // 052: bipush 16
      // 054: lshl
      // 055: bipush 32
      // 057: lushr
      // 058: l2i
      // 059: istore 8
      // 05b: dup2
      // 05c: bipush 48
      // 05e: lshl
      // 05f: bipush 48
      // 061: lushr
      // 062: l2i
      // 063: istore 9
      // 065: pop2
      // 066: pop2
      // 067: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 06a: astore 10
      // 06c: aload 0
      // 06d: aload 10
      // 06f: ifnonnull 0f9
      // 072: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38204 ]
      // 075: iload 2
      // 076: iflt 0cf
      // 079: lload 5
      // 07b: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: aload 0
      // 081: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38205 ]
      // 084: lload 5
      // 086: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38206 ]
      // 08e: lload 5
      // 090: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: if_icmpne 0cb
      // 098: goto 09f
      // 09b: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 09e: athrow
      // 09f: aload 0
      // 0a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38207 ]
      // 0a3: lload 5
      // 0a5: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: new dev/krypton/8u
      // 0ad: dup
      // 0ae: iload 7
      // 0b0: i2c
      // 0b1: iload 8
      // 0b3: iload 9
      // 0b5: i2c
      // 0b6: invokespecial dev/krypton/8u.<init> (CIC)V
      // 0b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38208 ]
      // 0bc: lload 5
      // 0be: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: pop
      // 0c4: goto 0cb
      // 0c7: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ca: athrow
      // 0cb: aload 0
      // 0cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38209 ]
      // 0cf: lload 5
      // 0d1: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: aload 0
      // 0d7: dup
      // 0d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38210 ]
      // 0db: lload 5
      // 0dd: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: dup_x1
      // 0e3: bipush 1
      // 0e4: iadd
      // 0e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38211 ]
      // 0e8: lload 5
      // 0ea: invokedynamic T (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38212 ]
      // 0f2: lload 5
      // 0f4: invokedynamic û (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: checkcast dev/krypton/8u
      // 0fc: astore 11
      // 0fe: aload 11
      // 100: aconst_null
      // 101: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38213 ]
      // 104: lload 5
      // 106: invokedynamic T (Ljava/lang/Object;Lnet/minecraft/class_1297;JJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: aload 11
      // 10d: aconst_null
      // 10e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38214 ]
      // 111: lload 5
      // 113: invokedynamic T (Ljava/lang/Object;Lnet/minecraft/class_2338;JJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: aload 11
      // 11a: aconst_null
      // 11b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38215 ]
      // 11e: lload 5
      // 120: invokedynamic T (Ljava/lang/Object;Ljava/util/List;JJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: aload 11
      // 127: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 22744 ]
      // 12a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38216 ]
      // 12d: lload 5
      // 12f: invokedynamic T (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: aload 11
      // 136: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 22745 ]
      // 139: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38217 ]
      // 13c: lload 5
      // 13e: invokedynamic T (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: aload 11
      // 145: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 22746 ]
      // 148: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38218 ]
      // 14b: lload 5
      // 14d: invokedynamic T (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: aload 11
      // 154: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 22747 ]
      // 157: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38219 ]
      // 15a: lload 5
      // 15c: invokedynamic T (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: aload 11
      // 163: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4539 ]
      // 166: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38220 ]
      // 169: lload 5
      // 16b: lxor
      // 16c: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38221 ]
      // 174: lload 5
      // 176: invokedynamic T (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: aload 11
      // 17d: areturn
   }

   @3T
   public void _/* $VF was: 9*/(0a param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/6f.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38222 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38223 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38224 ]
      // 011: land
      // 012: lstore 4
      // 014: dup2
      // 015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38225 ]
      // 018: lxor
      // 019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38226 ]
      // 01c: land
      // 01d: lstore 6
      // 01f: dup2
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38227 ]
      // 023: lxor
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38228 ]
      // 027: land
      // 028: lstore 8
      // 02a: dup2
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38229 ]
      // 02e: lxor
      // 02f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38230 ]
      // 032: land
      // 033: lstore 10
      // 035: dup2
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38231 ]
      // 039: lxor
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38232 ]
      // 03d: land
      // 03e: lstore 12
      // 040: dup2
      // 041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38233 ]
      // 044: lxor
      // 045: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38234 ]
      // 048: land
      // 049: lstore 14
      // 04b: pop2
      // 04c: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 04f: astore 16
      // 051: aload 0
      // 052: aload 16
      // 054: ifnonnull 07b
      // 057: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38235 ]
      // 05a: lload 2
      // 05b: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38236 ]
      // 063: lload 2
      // 064: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: ifnull 0b0
      // 06c: goto 073
      // 06f: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 072: athrow
      // 073: aload 0
      // 074: goto 07b
      // 077: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 07a: athrow
      // 07b: aload 16
      // 07d: ifnonnull 0a4
      // 080: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38237 ]
      // 083: lload 2
      // 084: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38238 ]
      // 08c: lload 2
      // 08d: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: ifnull 0b0
      // 095: goto 09c
      // 098: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 09b: athrow
      // 09c: aload 0
      // 09d: goto 0a4
      // 0a0: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a3: athrow
      // 0a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38239 ]
      // 0a7: lload 2
      // 0a8: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: ifne 0b5
      // 0b0: return
      // 0b1: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b4: athrow
      // 0b5: aload 1
      // 0b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38240 ]
      // 0b9: lload 2
      // 0ba: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_332; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: astore 17
      // 0c1: aload 0
      // 0c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38241 ]
      // 0c5: lload 2
      // 0c6: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38242 ]
      // 0ce: lload 2
      // 0cf: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_757; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38243 ]
      // 0d7: lload 2
      // 0d8: invokedynamic û (Ljava/lang/Object;JJ)Lnet/minecraft/class_4184; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38244 ]
      // 0e0: lload 2
      // 0e1: invokedynamic û (Ljava/lang/Object;JJ)F bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: fstore 18
      // 0e8: aload 0
      // 0e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38245 ]
      // 0ec: lload 2
      // 0ed: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38246 ]
      // 0f5: lload 2
      // 0f6: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_757; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38247 ]
      // 0fe: lload 2
      // 0ff: invokedynamic û (Ljava/lang/Object;JJ)Lnet/minecraft/class_4184; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38248 ]
      // 107: lload 2
      // 108: invokedynamic û (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: astore 19
      // 10f: aload 0
      // 110: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38249 ]
      // 113: lload 2
      // 114: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38250 ]
      // 11c: lload 2
      // 11d: invokedynamic û (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38251 ]
      // 125: lload 2
      // 126: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: i2d
      // 12c: dstore 20
      // 12e: aload 0
      // 12f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38252 ]
      // 132: lload 2
      // 133: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38253 ]
      // 13b: lload 2
      // 13c: invokedynamic û (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38254 ]
      // 144: lload 2
      // 145: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: i2d
      // 14b: dload 20
      // 14d: ddiv
      // 14e: d2f
      // 14f: fstore 22
      // 151: aload 0
      // 152: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38255 ]
      // 155: lload 2
      // 156: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38256 ]
      // 15e: lload 2
      // 15f: invokedynamic û (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38257 ]
      // 167: lload 2
      // 168: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: i2d
      // 16e: dload 20
      // 170: ddiv
      // 171: d2f
      // 172: fstore 23
      // 174: aload 0
      // 175: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38258 ]
      // 178: lload 2
      // 179: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38259 ]
      // 181: lload 2
      // 182: invokedynamic û (Ljava/lang/Object;JJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: bipush 0
      // 188: istore 24
      // 18a: iload 24
      // 18c: aload 0
      // 18d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38260 ]
      // 190: lload 2
      // 191: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 196: if_icmpge 41e
      // 199: aload 0
      // 19a: aload 16
      // 19c: ifnonnull 41f
      // 19f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38261 ]
      // 1a2: lload 2
      // 1a3: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8: iload 24
      // 1aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38262 ]
      // 1ad: lload 2
      // 1ae: invokedynamic û (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b3: checkcast dev/krypton/8u
      // 1b6: astore 25
      // 1b8: aload 25
      // 1ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38263 ]
      // 1bd: lload 2
      // 1be: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_1297; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c3: astore 26
      // 1c5: aload 26
      // 1c7: aload 16
      // 1c9: ifnonnull 2ca
      // 1cc: ifnonnull 2c1
      // 1cf: goto 1d6
      // 1d2: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1d5: athrow
      // 1d6: aload 25
      // 1d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38264 ]
      // 1db: lload 2
      // 1dc: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e1: astore 27
      // 1e3: aload 16
      // 1e5: ifnonnull 419
      // 1e8: aload 27
      // 1ea: ifnull 416
      // 1ed: goto 1f4
      // 1f0: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1f3: athrow
      // 1f4: aload 0
      // 1f5: aload 16
      // 1f7: ifnonnull 2a7
      // 1fa: goto 201
      // 1fd: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 200: athrow
      // 201: aload 25
      // 203: aload 27
      // 205: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38265 ]
      // 208: lload 2
      // 209: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20e: i2d
      // 20f: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2262 ]
      // 212: dadd
      // 213: aload 27
      // 215: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38266 ]
      // 218: lload 2
      // 219: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21e: i2d
      // 21f: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2263 ]
      // 222: dadd
      // 223: aload 27
      // 225: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38267 ]
      // 228: lload 2
      // 229: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22e: i2d
      // 22f: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2264 ]
      // 232: dadd
      // 233: lload 12
      // 235: aload 19
      // 237: dload 20
      // 239: fload 22
      // 23b: fload 23
      // 23d: bipush 9
      // 23f: anewarray 256
      // 242: dup_x1
      // 243: swap
      // 244: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 247: bipush 8
      // 249: swap
      // 24a: aastore
      // 24b: dup_x1
      // 24c: swap
      // 24d: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 250: bipush 7
      // 252: swap
      // 253: aastore
      // 254: dup_x2
      // 255: dup_x2
      // 256: pop
      // 257: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 25a: bipush 6
      // 25c: swap
      // 25d: aastore
      // 25e: dup_x1
      // 25f: swap
      // 260: bipush 5
      // 261: swap
      // 262: aastore
      // 263: dup_x2
      // 264: dup_x2
      // 265: pop
      // 266: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 269: bipush 4
      // 26a: swap
      // 26b: aastore
      // 26c: dup_x2
      // 26d: dup_x2
      // 26e: pop
      // 26f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 272: bipush 3
      // 273: swap
      // 274: aastore
      // 275: dup_x2
      // 276: dup_x2
      // 277: pop
      // 278: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 27b: bipush 2
      // 27c: swap
      // 27d: aastore
      // 27e: dup_x2
      // 27f: dup_x2
      // 280: pop
      // 281: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 284: bipush 1
      // 285: swap
      // 286: aastore
      // 287: dup_x1
      // 288: swap
      // 289: bipush 0
      // 28a: swap
      // 28b: aastore
      // 28c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38268 ]
      // 28f: lload 2
      // 290: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 295: ifeq 416
      // 298: goto 29f
      // 29b: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 29e: athrow
      // 29f: aload 0
      // 2a0: goto 2a7
      // 2a3: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2a6: athrow
      // 2a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38269 ]
      // 2aa: lload 2
      // 2ab: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b0: aload 25
      // 2b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38270 ]
      // 2b5: lload 2
      // 2b6: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bb: pop
      // 2bc: aload 16
      // 2be: ifnull 416
      // 2c1: aload 26
      // 2c3: goto 2ca
      // 2c6: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2c9: athrow
      // 2ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38271 ]
      // 2cd: lload 2
      // 2ce: invokedynamic û (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d3: ifeq 2dd
      // 2d6: goto 416
      // 2d9: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2dc: athrow
      // 2dd: fload 18
      // 2df: f2d
      // 2e0: aload 26
      // 2e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38272 ]
      // 2e5: lload 2
      // 2e6: invokedynamic ç (Ljava/lang/Object;JJ)D bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2eb: aload 26
      // 2ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38273 ]
      // 2f0: lload 2
      // 2f1: invokedynamic û (Ljava/lang/Object;JJ)D bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38274 ]
      // 2f9: lload 2
      // 2fa: invokedynamic º (DDDJJ)D bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ff: dstore 27
      // 301: fload 18
      // 303: f2d
      // 304: aload 26
      // 306: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38275 ]
      // 309: lload 2
      // 30a: invokedynamic ç (Ljava/lang/Object;JJ)D bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30f: aload 26
      // 311: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38276 ]
      // 314: lload 2
      // 315: invokedynamic û (Ljava/lang/Object;JJ)D bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38277 ]
      // 31d: lload 2
      // 31e: invokedynamic º (DDDJJ)D bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 323: dstore 29
      // 325: fload 18
      // 327: f2d
      // 328: aload 26
      // 32a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38278 ]
      // 32d: lload 2
      // 32e: invokedynamic ç (Ljava/lang/Object;JJ)D bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 333: aload 26
      // 335: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38279 ]
      // 338: lload 2
      // 339: invokedynamic û (Ljava/lang/Object;JJ)D bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38280 ]
      // 341: lload 2
      // 342: invokedynamic º (DDDJJ)D bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 347: dstore 31
      // 349: dload 29
      // 34b: aload 26
      // 34d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38281 ]
      // 350: lload 2
      // 351: invokedynamic û (Ljava/lang/Object;JJ)F bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 356: f2d
      // 357: aload 16
      // 359: ifnonnull 376
      // 35c: dadd
      // 35d: aload 26
      // 35f: instanceof net/minecraft/class_1542
      // 362: ifeq 379
      // 365: goto 36c
      // 368: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 36b: athrow
      // 36c: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2265 ]
      // 36f: goto 376
      // 372: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 375: athrow
      // 376: goto 37c
      // 379: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2266 ]
      // 37c: dadd
      // 37d: dstore 33
      // 37f: aload 16
      // 381: ifnonnull 419
      // 384: aload 0
      // 385: aload 25
      // 387: dload 27
      // 389: dload 33
      // 38b: dload 31
      // 38d: lload 12
      // 38f: aload 19
      // 391: dload 20
      // 393: fload 22
      // 395: fload 23
      // 397: bipush 9
      // 399: anewarray 256
      // 39c: dup_x1
      // 39d: swap
      // 39e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 3a1: bipush 8
      // 3a3: swap
      // 3a4: aastore
      // 3a5: dup_x1
      // 3a6: swap
      // 3a7: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 3aa: bipush 7
      // 3ac: swap
      // 3ad: aastore
      // 3ae: dup_x2
      // 3af: dup_x2
      // 3b0: pop
      // 3b1: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3b4: bipush 6
      // 3b6: swap
      // 3b7: aastore
      // 3b8: dup_x1
      // 3b9: swap
      // 3ba: bipush 5
      // 3bb: swap
      // 3bc: aastore
      // 3bd: dup_x2
      // 3be: dup_x2
      // 3bf: pop
      // 3c0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3c3: bipush 4
      // 3c4: swap
      // 3c5: aastore
      // 3c6: dup_x2
      // 3c7: dup_x2
      // 3c8: pop
      // 3c9: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3cc: bipush 3
      // 3cd: swap
      // 3ce: aastore
      // 3cf: dup_x2
      // 3d0: dup_x2
      // 3d1: pop
      // 3d2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3d5: bipush 2
      // 3d6: swap
      // 3d7: aastore
      // 3d8: dup_x2
      // 3d9: dup_x2
      // 3da: pop
      // 3db: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3de: bipush 1
      // 3df: swap
      // 3e0: aastore
      // 3e1: dup_x1
      // 3e2: swap
      // 3e3: bipush 0
      // 3e4: swap
      // 3e5: aastore
      // 3e6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38282 ]
      // 3e9: lload 2
      // 3ea: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ef: ifeq 416
      // 3f2: goto 3f9
      // 3f5: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3f8: athrow
      // 3f9: aload 0
      // 3fa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38283 ]
      // 3fd: lload 2
      // 3fe: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 403: aload 25
      // 405: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38284 ]
      // 408: lload 2
      // 409: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40e: pop
      // 40f: goto 416
      // 412: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 415: athrow
      // 416: iinc 24 1
      // 419: aload 16
      // 41b: ifnull 18a
      // 41e: aload 0
      // 41f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38285 ]
      // 422: lload 2
      // 423: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 428: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38286 ]
      // 42b: lload 2
      // 42c: invokedynamic û (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 431: ifeq 439
      // 434: return
      // 435: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 438: athrow
      // 439: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38287 ]
      // 43c: lload 2
      // 43d: invokedynamic Æ (JJ)Ldev/krypton/3h; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 442: astore 24
      // 444: aload 24
      // 446: lload 4
      // 448: aload 17
      // 44a: bipush 2
      // 44b: anewarray 256
      // 44e: dup_x1
      // 44f: swap
      // 450: bipush 1
      // 451: swap
      // 452: aastore
      // 453: dup_x2
      // 454: dup_x2
      // 455: pop
      // 456: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 459: bipush 0
      // 45a: swap
      // 45b: aastore
      // 45c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38288 ]
      // 45f: lload 2
      // 460: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 465: bipush 0
      // 466: istore 25
      // 468: iload 25
      // 46a: aload 0
      // 46b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38289 ]
      // 46e: lload 2
      // 46f: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 474: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38290 ]
      // 477: lload 2
      // 478: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47d: if_icmpge 4de
      // 480: aload 0
      // 481: aload 24
      // 483: aload 0
      // 484: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38291 ]
      // 487: lload 2
      // 488: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48d: iload 25
      // 48f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38292 ]
      // 492: lload 2
      // 493: invokedynamic û (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 498: lload 6
      // 49a: dup2_x1
      // 49b: pop2
      // 49c: checkcast dev/krypton/8u
      // 49f: dload 20
      // 4a1: bipush 4
      // 4a2: anewarray 256
      // 4a5: dup_x2
      // 4a6: dup_x2
      // 4a7: pop
      // 4a8: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4ab: bipush 3
      // 4ac: swap
      // 4ad: aastore
      // 4ae: dup_x1
      // 4af: swap
      // 4b0: bipush 2
      // 4b1: swap
      // 4b2: aastore
      // 4b3: dup_x2
      // 4b4: dup_x2
      // 4b5: pop
      // 4b6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4b9: bipush 1
      // 4ba: swap
      // 4bb: aastore
      // 4bc: dup_x1
      // 4bd: swap
      // 4be: bipush 0
      // 4bf: swap
      // 4c0: aastore
      // 4c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38293 ]
      // 4c4: lload 2
      // 4c5: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ca: aload 16
      // 4cc: ifnonnull 4f8
      // 4cf: iinc 25 1
      // 4d2: aload 16
      // 4d4: ifnull 468
      // 4d7: goto 4de
      // 4da: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4dd: athrow
      // 4de: aload 24
      // 4e0: lload 14
      // 4e2: bipush 1
      // 4e3: anewarray 256
      // 4e6: dup_x2
      // 4e7: dup_x2
      // 4e8: pop
      // 4e9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4ec: bipush 0
      // 4ed: swap
      // 4ee: aastore
      // 4ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38294 ]
      // 4f2: lload 2
      // 4f3: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f8: goto 51a
      // 4fb: astore 35
      // 4fd: aload 24
      // 4ff: lload 14
      // 501: bipush 1
      // 502: anewarray 256
      // 505: dup_x2
      // 506: dup_x2
      // 507: pop
      // 508: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 50b: bipush 0
      // 50c: swap
      // 50d: aastore
      // 50e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38295 ]
      // 511: lload 2
      // 512: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 517: aload 35
      // 519: athrow
      // 51a: aload 0
      // 51b: aload 17
      // 51d: lload 10
      // 51f: bipush 2
      // 520: anewarray 256
      // 523: dup_x2
      // 524: dup_x2
      // 525: pop
      // 526: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 529: bipush 1
      // 52a: swap
      // 52b: aastore
      // 52c: dup_x1
      // 52d: swap
      // 52e: bipush 0
      // 52f: swap
      // 530: aastore
      // 531: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38296 ]
      // 534: lload 2
      // 535: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53a: aload 0
      // 53b: aload 17
      // 53d: lload 8
      // 53f: bipush 2
      // 540: anewarray 256
      // 543: dup_x2
      // 544: dup_x2
      // 545: pop
      // 546: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 549: bipush 1
      // 54a: swap
      // 54b: aastore
      // 54c: dup_x1
      // 54d: swap
      // 54e: bipush 0
      // 54f: swap
      // 550: aastore
      // 551: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38297 ]
      // 554: lload 2
      // 555: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55a: return
   }

   private void _l/* $VF was: 2l*/(Object[] param1) {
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
      // 00a: lstore 6
      // 00c: dup
      // 00d: bipush 0
      // 00e: aaload
      // 00f: checkcast dev/krypton/3h
      // 012: astore 2
      // 013: dup
      // 014: bipush 2
      // 015: aaload
      // 016: checkcast dev/krypton/8u
      // 019: astore 3
      // 01a: dup
      // 01b: bipush 3
      // 01c: aaload
      // 01d: checkcast java/lang/Double
      // 020: invokevirtual java/lang/Double.doubleValue ()D
      // 023: dstore 4
      // 025: pop
      // 026: getstatic dev/krypton/6f.b J
      // 029: lload 6
      // 02b: lxor
      // 02c: lstore 6
      // 02e: lload 6
      // 030: dup2
      // 031: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38298 ]
      // 034: lxor
      // 035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38299 ]
      // 038: land
      // 039: dup2
      // 03a: bipush 8
      // 03c: lushr
      // 03d: lstore 8
      // 03f: dup2
      // 040: bipush 56
      // 042: lshl
      // 043: bipush 56
      // 045: lushr
      // 046: l2i
      // 047: istore 10
      // 049: pop2
      // 04a: dup2
      // 04b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38300 ]
      // 04e: lxor
      // 04f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38301 ]
      // 052: land
      // 053: lstore 11
      // 055: dup2
      // 056: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38302 ]
      // 059: lxor
      // 05a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38303 ]
      // 05d: land
      // 05e: lstore 13
      // 060: dup2
      // 061: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38304 ]
      // 064: lxor
      // 065: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38305 ]
      // 068: land
      // 069: lstore 15
      // 06b: dup2
      // 06c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38306 ]
      // 06f: lxor
      // 070: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38307 ]
      // 073: land
      // 074: lstore 17
      // 076: dup2
      // 077: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38308 ]
      // 07a: lxor
      // 07b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38309 ]
      // 07e: land
      // 07f: lstore 19
      // 081: dup2
      // 082: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38310 ]
      // 085: lxor
      // 086: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38311 ]
      // 089: land
      // 08a: lstore 21
      // 08c: dup2
      // 08d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38312 ]
      // 090: lxor
      // 091: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38313 ]
      // 094: land
      // 095: lstore 23
      // 097: pop2
      // 098: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 09b: astore 30
      // 09d: aload 0
      // 09e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38314 ]
      // 0a1: lload 6
      // 0a3: invokedynamic ç (Ljava/lang/Object;JJ)Ldev/krypton/4T; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: lload 23
      // 0aa: bipush 1
      // 0ab: anewarray 256
      // 0ae: dup_x2
      // 0af: dup_x2
      // 0b0: pop
      // 0b1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b4: bipush 0
      // 0b5: swap
      // 0b6: aastore
      // 0b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38315 ]
      // 0ba: lload 6
      // 0bc: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: astore 31
      // 0c3: aload 30
      // 0c5: ifnonnull 87e
      // 0c8: lload 17
      // 0ca: aload 3
      // 0cb: aload 3
      // 0cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38316 ]
      // 0cf: lload 6
      // 0d1: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: i2d
      // 0d7: dload 4
      // 0d9: bipush 4
      // 0da: anewarray 256
      // 0dd: dup_x2
      // 0de: dup_x2
      // 0df: pop
      // 0e0: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0e3: bipush 3
      // 0e4: swap
      // 0e5: aastore
      // 0e6: dup_x2
      // 0e7: dup_x2
      // 0e8: pop
      // 0e9: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0ec: bipush 2
      // 0ed: swap
      // 0ee: aastore
      // 0ef: dup_x1
      // 0f0: swap
      // 0f1: bipush 1
      // 0f2: swap
      // 0f3: aastore
      // 0f4: dup_x2
      // 0f5: dup_x2
      // 0f6: pop
      // 0f7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0fa: bipush 0
      // 0fb: swap
      // 0fc: aastore
      // 0fd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38317 ]
      // 100: lload 6
      // 102: invokedynamic º (Ljava/lang/Object;JJ)D bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: lload 21
      // 109: dup2_x2
      // 10a: pop2
      // 10b: aload 3
      // 10c: aload 3
      // 10d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38318 ]
      // 110: lload 6
      // 112: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: i2d
      // 118: lload 11
      // 11a: dup2_x2
      // 11b: pop2
      // 11c: dload 4
      // 11e: bipush 4
      // 11f: anewarray 256
      // 122: dup_x2
      // 123: dup_x2
      // 124: pop
      // 125: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 128: bipush 3
      // 129: swap
      // 12a: aastore
      // 12b: dup_x2
      // 12c: dup_x2
      // 12d: pop
      // 12e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 131: bipush 2
      // 132: swap
      // 133: aastore
      // 134: dup_x2
      // 135: dup_x2
      // 136: pop
      // 137: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 13a: bipush 1
      // 13b: swap
      // 13c: aastore
      // 13d: dup_x1
      // 13e: swap
      // 13f: bipush 0
      // 140: swap
      // 141: aastore
      // 142: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38319 ]
      // 145: lload 6
      // 147: invokedynamic º (Ljava/lang/Object;JJ)D bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: lload 17
      // 14e: aload 3
      // 14f: aload 3
      // 150: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38320 ]
      // 153: lload 6
      // 155: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: aload 3
      // 15b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38321 ]
      // 15e: lload 6
      // 160: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: iadd
      // 166: i2d
      // 167: dload 4
      // 169: bipush 4
      // 16a: anewarray 256
      // 16d: dup_x2
      // 16e: dup_x2
      // 16f: pop
      // 170: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 173: bipush 3
      // 174: swap
      // 175: aastore
      // 176: dup_x2
      // 177: dup_x2
      // 178: pop
      // 179: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 17c: bipush 2
      // 17d: swap
      // 17e: aastore
      // 17f: dup_x1
      // 180: swap
      // 181: bipush 1
      // 182: swap
      // 183: aastore
      // 184: dup_x2
      // 185: dup_x2
      // 186: pop
      // 187: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 18a: bipush 0
      // 18b: swap
      // 18c: aastore
      // 18d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38322 ]
      // 190: lload 6
      // 192: invokedynamic º (Ljava/lang/Object;JJ)D bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197: aload 3
      // 198: aload 3
      // 199: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38323 ]
      // 19c: lload 6
      // 19e: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a3: aload 3
      // 1a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38324 ]
      // 1a7: lload 6
      // 1a9: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ae: iadd
      // 1af: i2d
      // 1b0: lload 11
      // 1b2: dup2_x2
      // 1b3: pop2
      // 1b4: dload 4
      // 1b6: bipush 4
      // 1b7: anewarray 256
      // 1ba: dup_x2
      // 1bb: dup_x2
      // 1bc: pop
      // 1bd: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1c0: bipush 3
      // 1c1: swap
      // 1c2: aastore
      // 1c3: dup_x2
      // 1c4: dup_x2
      // 1c5: pop
      // 1c6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1c9: bipush 2
      // 1ca: swap
      // 1cb: aastore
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
      // 1da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38325 ]
      // 1dd: lload 6
      // 1df: invokedynamic º (Ljava/lang/Object;JJ)D bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e4: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2267 ]
      // 1e7: aload 3
      // 1e8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38326 ]
      // 1eb: lload 6
      // 1ed: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f2: f2d
      // 1f3: dmul
      // 1f4: dload 4
      // 1f6: dmul
      // 1f7: aload 31
      // 1f9: bipush 7
      // 1fb: anewarray 256
      // 1fe: dup_x1
      // 1ff: swap
      // 200: bipush 6
      // 202: swap
      // 203: aastore
      // 204: dup_x2
      // 205: dup_x2
      // 206: pop
      // 207: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 20a: bipush 5
      // 20b: swap
      // 20c: aastore
      // 20d: dup_x2
      // 20e: dup_x2
      // 20f: pop
      // 210: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 213: bipush 4
      // 214: swap
      // 215: aastore
      // 216: dup_x2
      // 217: dup_x2
      // 218: pop
      // 219: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 21c: bipush 3
      // 21d: swap
      // 21e: aastore
      // 21f: dup_x2
      // 220: dup_x2
      // 221: pop
      // 222: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 225: bipush 2
      // 226: swap
      // 227: aastore
      // 228: dup_x2
      // 229: dup_x2
      // 22a: pop
      // 22b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 22e: bipush 1
      // 22f: swap
      // 230: aastore
      // 231: dup_x2
      // 232: dup_x2
      // 233: pop
      // 234: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 237: bipush 0
      // 238: swap
      // 239: aastore
      // 23a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38327 ]
      // 23d: lload 6
      // 23f: invokedynamic º (Ljava/lang/Object;JJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 244: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38328 ]
      // 247: lload 6
      // 249: lcmp
      // 24a: iflt 7ff
      // 24d: aload 3
      // 24e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38329 ]
      // 251: lload 6
      // 253: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 258: ifnull 5f3
      // 25b: goto 262
      // 25e: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 261: athrow
      // 262: aload 0
      // 263: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38330 ]
      // 266: lload 6
      // 268: invokedynamic ç (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26d: aload 31
      // 26f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38331 ]
      // 272: lload 6
      // 274: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 279: lload 13
      // 27b: dup2_x1
      // 27c: pop2
      // 27d: aload 31
      // 27f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38332 ]
      // 282: lload 6
      // 284: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 289: aload 31
      // 28b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38333 ]
      // 28e: lload 6
      // 290: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 295: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4540 ]
      // 298: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38334 ]
      // 29b: lload 6
      // 29d: lxor
      // 29e: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a3: aload 31
      // 2a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38335 ]
      // 2a8: lload 6
      // 2aa: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38336 ]
      // 2b2: lload 6
      // 2b4: invokedynamic º (IIJJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b9: bipush 5
      // 2ba: anewarray 256
      // 2bd: dup_x1
      // 2be: swap
      // 2bf: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2c2: bipush 4
      // 2c3: swap
      // 2c4: aastore
      // 2c5: dup_x1
      // 2c6: swap
      // 2c7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2ca: bipush 3
      // 2cb: swap
      // 2cc: aastore
      // 2cd: dup_x1
      // 2ce: swap
      // 2cf: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2d2: bipush 2
      // 2d3: swap
      // 2d4: aastore
      // 2d5: dup_x1
      // 2d6: swap
      // 2d7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2da: bipush 1
      // 2db: swap
      // 2dc: aastore
      // 2dd: dup_x2
      // 2de: dup_x2
      // 2df: pop
      // 2e0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2e3: bipush 0
      // 2e4: swap
      // 2e5: aastore
      // 2e6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38337 ]
      // 2e9: lload 6
      // 2eb: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f0: pop
      // 2f1: lload 17
      // 2f3: aload 3
      // 2f4: aload 3
      // 2f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38338 ]
      // 2f8: lload 6
      // 2fa: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ff: i2d
      // 300: dload 4
      // 302: bipush 4
      // 303: anewarray 256
      // 306: dup_x2
      // 307: dup_x2
      // 308: pop
      // 309: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 30c: bipush 3
      // 30d: swap
      // 30e: aastore
      // 30f: dup_x2
      // 310: dup_x2
      // 311: pop
      // 312: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 315: bipush 2
      // 316: swap
      // 317: aastore
      // 318: dup_x1
      // 319: swap
      // 31a: bipush 1
      // 31b: swap
      // 31c: aastore
      // 31d: dup_x2
      // 31e: dup_x2
      // 31f: pop
      // 320: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 323: bipush 0
      // 324: swap
      // 325: aastore
      // 326: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38339 ]
      // 329: lload 6
      // 32b: invokedynamic º (Ljava/lang/Object;JJ)D bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 330: lload 21
      // 332: dup2_x2
      // 333: pop2
      // 334: aload 3
      // 335: aload 3
      // 336: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38340 ]
      // 339: lload 6
      // 33b: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 340: i2d
      // 341: lload 11
      // 343: dup2_x2
      // 344: pop2
      // 345: dload 4
      // 347: bipush 4
      // 348: anewarray 256
      // 34b: dup_x2
      // 34c: dup_x2
      // 34d: pop
      // 34e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 351: bipush 3
      // 352: swap
      // 353: aastore
      // 354: dup_x2
      // 355: dup_x2
      // 356: pop
      // 357: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 35a: bipush 2
      // 35b: swap
      // 35c: aastore
      // 35d: dup_x2
      // 35e: dup_x2
      // 35f: pop
      // 360: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 363: bipush 1
      // 364: swap
      // 365: aastore
      // 366: dup_x1
      // 367: swap
      // 368: bipush 0
      // 369: swap
      // 36a: aastore
      // 36b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38341 ]
      // 36e: lload 6
      // 370: invokedynamic º (Ljava/lang/Object;JJ)D bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 375: lload 17
      // 377: aload 3
      // 378: aload 3
      // 379: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38342 ]
      // 37c: lload 6
      // 37e: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 383: aload 3
      // 384: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38343 ]
      // 387: lload 6
      // 389: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38e: iadd
      // 38f: i2d
      // 390: dload 4
      // 392: bipush 4
      // 393: anewarray 256
      // 396: dup_x2
      // 397: dup_x2
      // 398: pop
      // 399: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 39c: bipush 3
      // 39d: swap
      // 39e: aastore
      // 39f: dup_x2
      // 3a0: dup_x2
      // 3a1: pop
      // 3a2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3a5: bipush 2
      // 3a6: swap
      // 3a7: aastore
      // 3a8: dup_x1
      // 3a9: swap
      // 3aa: bipush 1
      // 3ab: swap
      // 3ac: aastore
      // 3ad: dup_x2
      // 3ae: dup_x2
      // 3af: pop
      // 3b0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3b3: bipush 0
      // 3b4: swap
      // 3b5: aastore
      // 3b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38344 ]
      // 3b9: lload 6
      // 3bb: invokedynamic º (Ljava/lang/Object;JJ)D bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c0: aload 3
      // 3c1: aload 3
      // 3c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38345 ]
      // 3c5: lload 6
      // 3c7: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3cc: aload 3
      // 3cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38346 ]
      // 3d0: lload 6
      // 3d2: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d7: iadd
      // 3d8: i2d
      // 3d9: lload 11
      // 3db: dup2_x2
      // 3dc: pop2
      // 3dd: dload 4
      // 3df: bipush 4
      // 3e0: anewarray 256
      // 3e3: dup_x2
      // 3e4: dup_x2
      // 3e5: pop
      // 3e6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3e9: bipush 3
      // 3ea: swap
      // 3eb: aastore
      // 3ec: dup_x2
      // 3ed: dup_x2
      // 3ee: pop
      // 3ef: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3f2: bipush 2
      // 3f3: swap
      // 3f4: aastore
      // 3f5: dup_x2
      // 3f6: dup_x2
      // 3f7: pop
      // 3f8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3fb: bipush 1
      // 3fc: swap
      // 3fd: aastore
      // 3fe: dup_x1
      // 3ff: swap
      // 400: bipush 0
      // 401: swap
      // 402: aastore
      // 403: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38347 ]
      // 406: lload 6
      // 408: invokedynamic º (Ljava/lang/Object;JJ)D bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40d: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2268 ]
      // 410: aload 3
      // 411: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38348 ]
      // 414: lload 6
      // 416: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41b: f2d
      // 41c: dmul
      // 41d: dload 4
      // 41f: dmul
      // 420: aload 0
      // 421: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38349 ]
      // 424: lload 6
      // 426: invokedynamic ç (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42b: bipush 7
      // 42d: anewarray 256
      // 430: dup_x1
      // 431: swap
      // 432: bipush 6
      // 434: swap
      // 435: aastore
      // 436: dup_x2
      // 437: dup_x2
      // 438: pop
      // 439: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 43c: bipush 5
      // 43d: swap
      // 43e: aastore
      // 43f: dup_x2
      // 440: dup_x2
      // 441: pop
      // 442: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 445: bipush 4
      // 446: swap
      // 447: aastore
      // 448: dup_x2
      // 449: dup_x2
      // 44a: pop
      // 44b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 44e: bipush 3
      // 44f: swap
      // 450: aastore
      // 451: dup_x2
      // 452: dup_x2
      // 453: pop
      // 454: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 457: bipush 2
      // 458: swap
      // 459: aastore
      // 45a: dup_x2
      // 45b: dup_x2
      // 45c: pop
      // 45d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 460: bipush 1
      // 461: swap
      // 462: aastore
      // 463: dup_x2
      // 464: dup_x2
      // 465: pop
      // 466: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 469: bipush 0
      // 46a: swap
      // 46b: aastore
      // 46c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38350 ]
      // 46f: lload 6
      // 471: invokedynamic º (Ljava/lang/Object;JJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 476: bipush 0
      // 477: istore 32
      // 479: iload 32
      // 47b: aload 3
      // 47c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38351 ]
      // 47f: lload 6
      // 481: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 486: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38352 ]
      // 489: lload 6
      // 48b: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 490: if_icmpge 5f3
      // 493: lload 17
      // 495: aload 3
      // 496: aload 3
      // 497: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38353 ]
      // 49a: lload 6
      // 49c: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a1: bipush 3
      // 4a2: iadd
      // 4a3: iload 32
      // 4a5: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4541 ]
      // 4a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38354 ]
      // 4ab: lload 6
      // 4ad: lxor
      // 4ae: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b3: imul
      // 4b4: iadd
      // 4b5: i2d
      // 4b6: dload 4
      // 4b8: bipush 4
      // 4b9: anewarray 256
      // 4bc: dup_x2
      // 4bd: dup_x2
      // 4be: pop
      // 4bf: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4c2: bipush 3
      // 4c3: swap
      // 4c4: aastore
      // 4c5: dup_x2
      // 4c6: dup_x2
      // 4c7: pop
      // 4c8: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4cb: bipush 2
      // 4cc: swap
      // 4cd: aastore
      // 4ce: dup_x1
      // 4cf: swap
      // 4d0: bipush 1
      // 4d1: swap
      // 4d2: aastore
      // 4d3: dup_x2
      // 4d4: dup_x2
      // 4d5: pop
      // 4d6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4d9: bipush 0
      // 4da: swap
      // 4db: aastore
      // 4dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38355 ]
      // 4df: lload 6
      // 4e1: invokedynamic º (Ljava/lang/Object;JJ)D bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e6: dstore 33
      // 4e8: aload 3
      // 4e9: aload 3
      // 4ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38356 ]
      // 4ed: lload 6
      // 4ef: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38357 ]
      // 4f7: lload 6
      // 4f9: lcmp
      // 4fa: ifle 504
      // 4fd: aload 30
      // 4ff: ifnonnull 8ab
      // 502: bipush 3
      // 503: iadd
      // 504: i2d
      // 505: lload 11
      // 507: dup2_x2
      // 508: pop2
      // 509: dload 4
      // 50b: bipush 4
      // 50c: anewarray 256
      // 50f: dup_x2
      // 510: dup_x2
      // 511: pop
      // 512: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 515: bipush 3
      // 516: swap
      // 517: aastore
      // 518: dup_x2
      // 519: dup_x2
      // 51a: pop
      // 51b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 51e: bipush 2
      // 51f: swap
      // 520: aastore
      // 521: dup_x2
      // 522: dup_x2
      // 523: pop
      // 524: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 527: bipush 1
      // 528: swap
      // 529: aastore
      // 52a: dup_x1
      // 52b: swap
      // 52c: bipush 0
      // 52d: swap
      // 52e: aastore
      // 52f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38358 ]
      // 532: lload 6
      // 534: invokedynamic º (Ljava/lang/Object;JJ)D bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 539: dstore 35
      // 53b: aload 30
      // 53d: aload 2
      // 53e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4542 ]
      // 541: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38359 ]
      // 544: lload 6
      // 546: lxor
      // 547: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54c: dload 33
      // 54e: dload 35
      // 550: dload 33
      // 552: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 600 ]
      // 555: aload 3
      // 556: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38360 ]
      // 559: lload 6
      // 55b: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 560: fmul
      // 561: f2d
      // 562: dload 4
      // 564: dmul
      // 565: dadd
      // 566: dload 35
      // 568: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 601 ]
      // 56b: aload 3
      // 56c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38361 ]
      // 56f: lload 6
      // 571: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 576: fmul
      // 577: f2d
      // 578: dload 4
      // 57a: dmul
      // 57b: dadd
      // 57c: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 602 ]
      // 57f: aload 3
      // 580: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38362 ]
      // 583: lload 6
      // 585: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58a: fmul
      // 58b: f2d
      // 58c: dload 4
      // 58e: dmul
      // 58f: lload 8
      // 591: dup2_x2
      // 592: pop2
      // 593: iload 10
      // 595: i2b
      // 596: bipush 8
      // 598: anewarray 256
      // 59b: dup_x1
      // 59c: swap
      // 59d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 5a0: bipush 7
      // 5a2: swap
      // 5a3: aastore
      // 5a4: dup_x2
      // 5a5: dup_x2
      // 5a6: pop
      // 5a7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5aa: bipush 6
      // 5ac: swap
      // 5ad: aastore
      // 5ae: dup_x2
      // 5af: dup_x2
      // 5b0: pop
      // 5b1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5b4: bipush 5
      // 5b5: swap
      // 5b6: aastore
      // 5b7: dup_x2
      // 5b8: dup_x2
      // 5b9: pop
      // 5ba: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5bd: bipush 4
      // 5be: swap
      // 5bf: aastore
      // 5c0: dup_x2
      // 5c1: dup_x2
      // 5c2: pop
      // 5c3: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5c6: bipush 3
      // 5c7: swap
      // 5c8: aastore
      // 5c9: dup_x2
      // 5ca: dup_x2
      // 5cb: pop
      // 5cc: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5cf: bipush 2
      // 5d0: swap
      // 5d1: aastore
      // 5d2: dup_x2
      // 5d3: dup_x2
      // 5d4: pop
      // 5d5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5d8: bipush 1
      // 5d9: swap
      // 5da: aastore
      // 5db: dup_x1
      // 5dc: swap
      // 5dd: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 5e0: bipush 0
      // 5e1: swap
      // 5e2: aastore
      // 5e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38363 ]
      // 5e6: lload 6
      // 5e8: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ed: iinc 32 1
      // 5f0: ifnull 479
      // 5f3: aload 0
      // 5f4: aload 2
      // 5f5: aload 3
      // 5f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38364 ]
      // 5f9: lload 6
      // 5fb: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 600: aload 3
      // 601: aload 3
      // 602: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38365 ]
      // 605: lload 6
      // 607: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60c: i2d
      // 60d: lload 15
      // 60f: dup2_x2
      // 610: pop2
      // 611: aload 3
      // 612: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38366 ]
      // 615: lload 6
      // 617: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61c: i2d
      // 61d: aload 3
      // 61e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38367 ]
      // 621: lload 6
      // 623: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 628: dload 4
      // 62a: bipush 8
      // 62c: anewarray 256
      // 62f: dup_x2
      // 630: dup_x2
      // 631: pop
      // 632: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 635: bipush 7
      // 637: swap
      // 638: aastore
      // 639: dup_x1
      // 63a: swap
      // 63b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 63e: bipush 6
      // 640: swap
      // 641: aastore
      // 642: dup_x2
      // 643: dup_x2
      // 644: pop
      // 645: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 648: bipush 5
      // 649: swap
      // 64a: aastore
      // 64b: dup_x2
      // 64c: dup_x2
      // 64d: pop
      // 64e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 651: bipush 4
      // 652: swap
      // 653: aastore
      // 654: dup_x2
      // 655: dup_x2
      // 656: pop
      // 657: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 65a: bipush 3
      // 65b: swap
      // 65c: aastore
      // 65d: dup_x1
      // 65e: swap
      // 65f: bipush 2
      // 660: swap
      // 661: aastore
      // 662: dup_x1
      // 663: swap
      // 664: bipush 1
      // 665: swap
      // 666: aastore
      // 667: dup_x1
      // 668: swap
      // 669: bipush 0
      // 66a: swap
      // 66b: aastore
      // 66c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38368 ]
      // 66f: lload 6
      // 671: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 676: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38369 ]
      // 679: lload 6
      // 67b: aload 0
      // 67c: aload 2
      // 67d: aload 3
      // 67e: aload 3
      // 67f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38370 ]
      // 682: lload 6
      // 684: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 689: lload 19
      // 68b: dup2_x1
      // 68c: pop2
      // 68d: aload 3
      // 68e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38371 ]
      // 691: lload 6
      // 693: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 698: aload 3
      // 699: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38372 ]
      // 69c: lload 6
      // 69e: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a3: aload 3
      // 6a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38373 ]
      // 6a7: lload 6
      // 6a9: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6ae: dload 4
      // 6b0: bipush 8
      // 6b2: anewarray 256
      // 6b5: dup_x2
      // 6b6: dup_x2
      // 6b7: pop
      // 6b8: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 6bb: bipush 7
      // 6bd: swap
      // 6be: aastore
      // 6bf: dup_x1
      // 6c0: swap
      // 6c1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 6c4: bipush 6
      // 6c6: swap
      // 6c7: aastore
      // 6c8: dup_x1
      // 6c9: swap
      // 6ca: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 6cd: bipush 5
      // 6ce: swap
      // 6cf: aastore
      // 6d0: dup_x1
      // 6d1: swap
      // 6d2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 6d5: bipush 4
      // 6d6: swap
      // 6d7: aastore
      // 6d8: dup_x1
      // 6d9: swap
      // 6da: bipush 3
      // 6db: swap
      // 6dc: aastore
      // 6dd: dup_x2
      // 6de: dup_x2
      // 6df: pop
      // 6e0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6e3: bipush 2
      // 6e4: swap
      // 6e5: aastore
      // 6e6: dup_x1
      // 6e7: swap
      // 6e8: bipush 1
      // 6e9: swap
      // 6ea: aastore
      // 6eb: dup_x1
      // 6ec: swap
      // 6ed: bipush 0
      // 6ee: swap
      // 6ef: aastore
      // 6f0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38374 ]
      // 6f3: lload 6
      // 6f5: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6fa: aload 0
      // 6fb: aload 2
      // 6fc: aload 3
      // 6fd: aload 3
      // 6fe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38375 ]
      // 701: lload 6
      // 703: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 708: lload 19
      // 70a: dup2_x1
      // 70b: pop2
      // 70c: aload 3
      // 70d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38376 ]
      // 710: lload 6
      // 712: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 717: aload 3
      // 718: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38377 ]
      // 71b: lload 6
      // 71d: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 722: aload 3
      // 723: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38378 ]
      // 726: lload 6
      // 728: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72d: dload 4
      // 72f: bipush 8
      // 731: anewarray 256
      // 734: dup_x2
      // 735: dup_x2
      // 736: pop
      // 737: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 73a: bipush 7
      // 73c: swap
      // 73d: aastore
      // 73e: dup_x1
      // 73f: swap
      // 740: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 743: bipush 6
      // 745: swap
      // 746: aastore
      // 747: dup_x1
      // 748: swap
      // 749: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 74c: bipush 5
      // 74d: swap
      // 74e: aastore
      // 74f: dup_x1
      // 750: swap
      // 751: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 754: bipush 4
      // 755: swap
      // 756: aastore
      // 757: dup_x1
      // 758: swap
      // 759: bipush 3
      // 75a: swap
      // 75b: aastore
      // 75c: dup_x2
      // 75d: dup_x2
      // 75e: pop
      // 75f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 762: bipush 2
      // 763: swap
      // 764: aastore
      // 765: dup_x1
      // 766: swap
      // 767: bipush 1
      // 768: swap
      // 769: aastore
      // 76a: dup_x1
      // 76b: swap
      // 76c: bipush 0
      // 76d: swap
      // 76e: aastore
      // 76f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38379 ]
      // 772: lload 6
      // 774: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 779: lcmp
      // 77a: ifle b26
      // 77d: aload 0
      // 77e: aload 2
      // 77f: aload 3
      // 780: aload 3
      // 781: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38380 ]
      // 784: lload 6
      // 786: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78b: lload 19
      // 78d: dup2_x1
      // 78e: pop2
      // 78f: aload 3
      // 790: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38381 ]
      // 793: lload 6
      // 795: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79a: aload 3
      // 79b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38382 ]
      // 79e: lload 6
      // 7a0: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a5: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4543 ]
      // 7a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38383 ]
      // 7ab: lload 6
      // 7ad: lxor
      // 7ae: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b3: dload 4
      // 7b5: bipush 8
      // 7b7: anewarray 256
      // 7ba: dup_x2
      // 7bb: dup_x2
      // 7bc: pop
      // 7bd: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 7c0: bipush 7
      // 7c2: swap
      // 7c3: aastore
      // 7c4: dup_x1
      // 7c5: swap
      // 7c6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 7c9: bipush 6
      // 7cb: swap
      // 7cc: aastore
      // 7cd: dup_x1
      // 7ce: swap
      // 7cf: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 7d2: bipush 5
      // 7d3: swap
      // 7d4: aastore
      // 7d5: dup_x1
      // 7d6: swap
      // 7d7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 7da: bipush 4
      // 7db: swap
      // 7dc: aastore
      // 7dd: dup_x1
      // 7de: swap
      // 7df: bipush 3
      // 7e0: swap
      // 7e1: aastore
      // 7e2: dup_x2
      // 7e3: dup_x2
      // 7e4: pop
      // 7e5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7e8: bipush 2
      // 7e9: swap
      // 7ea: aastore
      // 7eb: dup_x1
      // 7ec: swap
      // 7ed: bipush 1
      // 7ee: swap
      // 7ef: aastore
      // 7f0: dup_x1
      // 7f1: swap
      // 7f2: bipush 0
      // 7f3: swap
      // 7f4: aastore
      // 7f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38384 ]
      // 7f8: lload 6
      // 7fa: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7ff: aload 0
      // 800: aload 2
      // 801: aload 3
      // 802: aload 3
      // 803: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38385 ]
      // 806: lload 6
      // 808: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80d: lload 19
      // 80f: dup2_x1
      // 810: pop2
      // 811: aload 3
      // 812: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38386 ]
      // 815: lload 6
      // 817: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81c: aload 3
      // 81d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38387 ]
      // 820: lload 6
      // 822: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 827: aload 3
      // 828: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38388 ]
      // 82b: lload 6
      // 82d: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 832: dload 4
      // 834: bipush 8
      // 836: anewarray 256
      // 839: dup_x2
      // 83a: dup_x2
      // 83b: pop
      // 83c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 83f: bipush 7
      // 841: swap
      // 842: aastore
      // 843: dup_x1
      // 844: swap
      // 845: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 848: bipush 6
      // 84a: swap
      // 84b: aastore
      // 84c: dup_x1
      // 84d: swap
      // 84e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 851: bipush 5
      // 852: swap
      // 853: aastore
      // 854: dup_x1
      // 855: swap
      // 856: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 859: bipush 4
      // 85a: swap
      // 85b: aastore
      // 85c: dup_x1
      // 85d: swap
      // 85e: bipush 3
      // 85f: swap
      // 860: aastore
      // 861: dup_x2
      // 862: dup_x2
      // 863: pop
      // 864: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 867: bipush 2
      // 868: swap
      // 869: aastore
      // 86a: dup_x1
      // 86b: swap
      // 86c: bipush 1
      // 86d: swap
      // 86e: aastore
      // 86f: dup_x1
      // 870: swap
      // 871: bipush 0
      // 872: swap
      // 873: aastore
      // 874: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38389 ]
      // 877: lload 6
      // 879: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87e: aload 3
      // 87f: aload 30
      // 881: ifnonnull 8a0
      // 884: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38390 ]
      // 887: lload 6
      // 889: invokedynamic ç (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88e: ifeq b26
      // 891: goto 898
      // 894: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 897: athrow
      // 898: aload 3
      // 899: goto 8a0
      // 89c: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 89f: athrow
      // 8a0: aload 3
      // 8a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38391 ]
      // 8a4: lload 6
      // 8a6: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8ab: i2d
      // 8ac: dload 4
      // 8ae: dstore 25
      // 8b0: dstore 27
      // 8b2: astore 29
      // 8b4: lload 17
      // 8b6: aload 29
      // 8b8: dload 27
      // 8ba: dload 25
      // 8bc: bipush 4
      // 8bd: anewarray 256
      // 8c0: dup_x2
      // 8c1: dup_x2
      // 8c2: pop
      // 8c3: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 8c6: bipush 3
      // 8c7: swap
      // 8c8: aastore
      // 8c9: dup_x2
      // 8ca: dup_x2
      // 8cb: pop
      // 8cc: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 8cf: bipush 2
      // 8d0: swap
      // 8d1: aastore
      // 8d2: dup_x1
      // 8d3: swap
      // 8d4: bipush 1
      // 8d5: swap
      // 8d6: aastore
      // 8d7: dup_x2
      // 8d8: dup_x2
      // 8d9: pop
      // 8da: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 8dd: bipush 0
      // 8de: swap
      // 8df: aastore
      // 8e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38392 ]
      // 8e3: lload 6
      // 8e5: invokedynamic º (Ljava/lang/Object;JJ)D bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8ea: dstore 32
      // 8ec: aload 3
      // 8ed: aload 3
      // 8ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38393 ]
      // 8f1: lload 6
      // 8f3: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f8: i2d
      // 8f9: lload 11
      // 8fb: dup2_x2
      // 8fc: pop2
      // 8fd: dload 4
      // 8ff: bipush 4
      // 900: anewarray 256
      // 903: dup_x2
      // 904: dup_x2
      // 905: pop
      // 906: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 909: bipush 3
      // 90a: swap
      // 90b: aastore
      // 90c: dup_x2
      // 90d: dup_x2
      // 90e: pop
      // 90f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 912: bipush 2
      // 913: swap
      // 914: aastore
      // 915: dup_x2
      // 916: dup_x2
      // 917: pop
      // 918: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 91b: bipush 1
      // 91c: swap
      // 91d: aastore
      // 91e: dup_x1
      // 91f: swap
      // 920: bipush 0
      // 921: swap
      // 922: aastore
      // 923: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38394 ]
      // 926: lload 6
      // 928: invokedynamic º (Ljava/lang/Object;JJ)D bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92d: dstore 34
      // 92f: aload 3
      // 930: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38395 ]
      // 933: lload 6
      // 935: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93a: i2f
      // 93b: aload 3
      // 93c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38396 ]
      // 93f: lload 6
      // 941: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 946: fmul
      // 947: f2d
      // 948: dload 4
      // 94a: dmul
      // 94b: dstore 36
      // 94d: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 603 ]
      // 950: aload 3
      // 951: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38397 ]
      // 954: lload 6
      // 956: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 95b: fmul
      // 95c: f2d
      // 95d: dload 4
      // 95f: dmul
      // 960: dstore 38
      // 962: aload 2
      // 963: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4544 ]
      // 966: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38398 ]
      // 969: lload 6
      // 96b: lxor
      // 96c: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 971: dload 32
      // 973: dload 34
      // 975: dload 32
      // 977: dload 36
      // 979: dadd
      // 97a: dload 34
      // 97c: dload 38
      // 97e: dadd
      // 97f: dload 38
      // 981: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2269 ]
      // 984: ddiv
      // 985: lload 8
      // 987: dup2_x2
      // 988: pop2
      // 989: iload 10
      // 98b: i2b
      // 98c: bipush 8
      // 98e: anewarray 256
      // 991: dup_x1
      // 992: swap
      // 993: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 996: bipush 7
      // 998: swap
      // 999: aastore
      // 99a: dup_x2
      // 99b: dup_x2
      // 99c: pop
      // 99d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 9a0: bipush 6
      // 9a2: swap
      // 9a3: aastore
      // 9a4: dup_x2
      // 9a5: dup_x2
      // 9a6: pop
      // 9a7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9aa: bipush 5
      // 9ab: swap
      // 9ac: aastore
      // 9ad: dup_x2
      // 9ae: dup_x2
      // 9af: pop
      // 9b0: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 9b3: bipush 4
      // 9b4: swap
      // 9b5: aastore
      // 9b6: dup_x2
      // 9b7: dup_x2
      // 9b8: pop
      // 9b9: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 9bc: bipush 3
      // 9bd: swap
      // 9be: aastore
      // 9bf: dup_x2
      // 9c0: dup_x2
      // 9c1: pop
      // 9c2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 9c5: bipush 2
      // 9c6: swap
      // 9c7: aastore
      // 9c8: dup_x2
      // 9c9: dup_x2
      // 9ca: pop
      // 9cb: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 9ce: bipush 1
      // 9cf: swap
      // 9d0: aastore
      // 9d1: dup_x1
      // 9d2: swap
      // 9d3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 9d6: bipush 0
      // 9d7: swap
      // 9d8: aastore
      // 9d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38399 ]
      // 9dc: lload 6
      // 9de: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e3: aload 3
      // 9e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38400 ]
      // 9e7: lload 6
      // 9e9: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9ee: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 604 ]
      // 9f1: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 605 ]
      // 9f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38401 ]
      // 9f7: lload 6
      // 9f9: invokedynamic º (FFFJJ)F bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9fe: fstore 40
      // a00: fload 40
      // a02: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 606 ]
      // a05: fcmpl
      // a06: ifle b26
      // a09: dload 38
      // a0b: dload 36
      // a0d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38402 ]
      // a10: lload 6
      // a12: invokedynamic º (DDJJ)D bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a17: dload 36
      // a19: fload 40
      // a1b: f2d
      // a1c: dmul
      // a1d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38403 ]
      // a20: lload 6
      // a22: invokedynamic º (DDJJ)D bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a27: dstore 41
      // a29: fload 40
      // a2b: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 607 ]
      // a2e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38404 ]
      // a31: lload 6
      // a33: lcmp
      // a34: iflt a61
      // a37: aload 30
      // a39: ifnonnull a61
      // a3c: fcmpg
      // a3d: ifgt a5c
      // a40: goto a47
      // a43: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // a46: athrow
      // a47: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4545 ]
      // a4a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38405 ]
      // a4d: lload 6
      // a4f: lxor
      // a50: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a55: goto a90
      // a58: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // a5b: athrow
      // a5c: fload 40
      // a5e: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 608 ]
      // a61: fcmpg
      // a62: aload 30
      // a64: ifnonnull a7f
      // a67: ifgt a82
      // a6a: goto a71
      // a6d: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // a70: athrow
      // a71: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4546 ]
      // a74: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38406 ]
      // a77: lload 6
      // a79: lxor
      // a7a: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7f: goto a90
      // a82: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4547 ]
      // a85: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38407 ]
      // a88: lload 6
      // a8a: lxor
      // a8b: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a90: istore 43
      // a92: aload 2
      // a93: iload 43
      // a95: dload 32
      // a97: dload 34
      // a99: dload 32
      // a9b: dload 36
      // a9d: dadd
      // a9e: dload 32
      // aa0: dload 41
      // aa2: dadd
      // aa3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38408 ]
      // aa6: lload 6
      // aa8: invokedynamic º (DDJJ)D bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aad: dload 34
      // aaf: dload 38
      // ab1: dadd
      // ab2: dload 38
      // ab4: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2270 ]
      // ab7: ddiv
      // ab8: dload 41
      // aba: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2271 ]
      // abd: ddiv
      // abe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38409 ]
      // ac1: lload 6
      // ac3: invokedynamic º (DDJJ)D bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ac8: lload 8
      // aca: dup2_x2
      // acb: pop2
      // acc: iload 10
      // ace: i2b
      // acf: bipush 8
      // ad1: anewarray 256
      // ad4: dup_x1
      // ad5: swap
      // ad6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // ad9: bipush 7
      // adb: swap
      // adc: aastore
      // add: dup_x2
      // ade: dup_x2
      // adf: pop
      // ae0: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // ae3: bipush 6
      // ae5: swap
      // ae6: aastore
      // ae7: dup_x2
      // ae8: dup_x2
      // ae9: pop
      // aea: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // aed: bipush 5
      // aee: swap
      // aef: aastore
      // af0: dup_x2
      // af1: dup_x2
      // af2: pop
      // af3: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // af6: bipush 4
      // af7: swap
      // af8: aastore
      // af9: dup_x2
      // afa: dup_x2
      // afb: pop
      // afc: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // aff: bipush 3
      // b00: swap
      // b01: aastore
      // b02: dup_x2
      // b03: dup_x2
      // b04: pop
      // b05: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // b08: bipush 2
      // b09: swap
      // b0a: aastore
      // b0b: dup_x2
      // b0c: dup_x2
      // b0d: pop
      // b0e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // b11: bipush 1
      // b12: swap
      // b13: aastore
      // b14: dup_x1
      // b15: swap
      // b16: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // b19: bipush 0
      // b1a: swap
      // b1b: aastore
      // b1c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38410 ]
      // b1f: lload 6
      // b21: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b26: return
   }

   private void _c/* $VF was: 7c*/(Object[] var1) {
      3h var7 = (3h)var1[0];
      int var9 = (Integer)var1[5];
      double var2 = (Double)var1[7];
      8u var11 = (8u)var1[1];
      String var8 = (String)var1[3];
      int var6 = (Integer)var1[4];
      long var4 = (Long)var1[2];
      int var10 = (Integer)var1[6];
      var4 = b ^ var4;
      long var10001 = (var4 ^ (long)Constants.cl<"c",38411>()) & (long)Constants.cl<"c",38412>();
      long var12 = var10001 >>> 8;
      int var14 = (int)(var10001 << 56 >>> 56);
      long var15 = (var4 ^ (long)Constants.cl<"c",38413>()) & (long)Constants.cl<"c",38414>();
      long var17 = (var4 ^ (long)Constants.cl<"c",38415>()) & (long)Constants.cl<"c",38416>();
      long var19 = (var4 ^ (long)Constants.cl<"c",38417>()) & (long)Constants.cl<"c",38418>();
      long var21 = (var4 ^ (long)Constants.cl<"c",38419>()) & (long)Constants.cl<"c",38420>();

      try {
         if (e<"û">(var8, (long)Constants.cl<"c",38421>(), var4)) {
            return;
         }
      } catch (2Q var29) {
         throw a(var29);
      }

      double var10002 = var6;
      Object[] var10005 = new Object[]{null, null, null, var2};
      var10005[2] = var10002;
      var10005[1] = var11;
      var10005[0] = var21;
      double var23 = e<"º">(var10005, (long)Constants.cl<"c",38422>(), var4);
      var10002 = e<"ç">(var11, (long)Constants.cl<"c",38423>(), var4);
      var10005 = new Object[]{null, null, null, var2};
      var10005[2] = var10002;
      var10005[1] = var15;
      var10005[0] = var11;
      double var25 = e<"º">(var10005, (long)Constants.cl<"c",38424>(), var4);
      double var27 = e<"ç">(var11, (long)Constants.cl<"c",38425>(), var4) * e<"ç">(var11, (long)Constants.cl<"c",38426>(), var4) * var2;
      var10005 = new Object[]{null, null, c<"m">((int)Constants.ci<"c",4548>(), (long)Constants.cl<"c",38427>() ^ var4)};
      var10005[1] = var17;
      var10005[0] = var10;
      int var31 = e<"º">(var10005, (long)Constants.cl<"c",38428>(), var4);
      double var10004 = var23 + var9 * e<"ç">(var11, (long)Constants.cl<"c",38429>(), var4) * var2;
      double var35 = var25 + var27;
      double var10007 = var27 / (double)Constants.cd<"c",2272>();
      Object[] var10010 = new Object[]{null, null, null, null, null, null, null, Integer.valueOf((byte)var14)};
      var10010[6] = var10007;
      var10010[5] = var12;
      var10010[4] = var35;
      var10010[3] = var10004;
      var10010[2] = var25;
      var10010[1] = var23;
      var10010[0] = var31;
      e<"û">(var7, var10010, (long)Constants.cl<"c",38430>(), var4);
      double var36 = var6 + 4;
      double var10006 = e<"ç">(var11, (long)Constants.cl<"c",38431>(), var4);
      var10010 = new Object[]{null, null, null, null, null, null, null, var2};
      var10010[6] = var10;
      var10010[5] = var10006;
      var10010[4] = var36;
      var10010[3] = var19;
      var10010[2] = var11;
      var10010[1] = var8;
      var10010[0] = var7;
      e<"û">(this, var10010, (long)Constants.cl<"c",38432>(), var4);
   }

   private void _w/* $VF was: 8w*/(Object[] var1) {
      String var10 = (String)var1[1];
      int var12 = (Integer)var1[6];
      long var2 = (Long)var1[3];
      double var4 = (Double)var1[4];
      double var8 = (Double)var1[7];
      3h var11 = (3h)var1[0];
      double var6 = (Double)var1[5];
      8u var13 = (8u)var1[2];
      var2 = b ^ var2;
      long var14 = (var2 ^ (long)Constants.cl<"c",38433>()) & (long)Constants.cl<"c",38434>();
      long var16 = (var2 ^ (long)Constants.cl<"c",38435>()) & (long)Constants.cl<"c",38436>();
      long var18 = (var2 ^ (long)Constants.cl<"c",38437>()) & (long)Constants.cl<"c",38438>();
      long var20 = (var2 ^ (long)Constants.cl<"c",38439>()) & (long)Constants.cl<"c",38440>();
      Object[] var10007 = new Object[]{null, null, null, var8};
      var10007[2] = var4;
      var10007[1] = var13;
      var10007[0] = var16;
      double var10002 = e<"º">(var10007, (long)Constants.cl<"c",38441>(), var2);
      Object[] var10008 = new Object[]{null, null, null, var8};
      var10008[2] = var6;
      var10008[1] = var14;
      var10008[0] = var13;
      double var10004 = e<"º">(var10008, (long)Constants.cl<"c",38442>(), var2);
      2l var10005 = e<"ç">(this, (long)Constants.cl<"c",38443>(), var2);
      Object[] var10009 = new Object[]{null, var18};
      var10009[0] = var12;
      var10005 = e<"û">(var10005, var10009, (long)Constants.cl<"c",38444>(), var2);
      var10009 = new Object[]{
         null, null, null, null, null, null, e<"ç">(var13, (long)Constants.cl<"c",38445>(), var2) * var8 / (double)Constants.cd<"c",2273>()
      };
      var10009[5] = false;
      var10009[4] = var10005;
      var10009[3] = var10004;
      var10009[2] = var20;
      var10009[1] = var10002;
      var10009[0] = var10;
      e<"û">(var11, var10009, (long)Constants.cl<"c",38446>(), var2);
   }

   private void _k/* $VF was: 6k*/(Object[] param1) {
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
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast net/minecraft/class_332
      // 011: astore 2
      // 012: pop
      // 013: getstatic dev/krypton/6f.b J
      // 016: lload 3
      // 017: lxor
      // 018: lstore 3
      // 019: aload 2
      // 01a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38447 ]
      // 01d: lload 3
      // 01e: invokedynamic û (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 023: astore 6
      // 025: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 028: bipush 0
      // 029: istore 7
      // 02b: astore 5
      // 02d: iload 7
      // 02f: aload 0
      // 030: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38448 ]
      // 033: lload 3
      // 034: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38449 ]
      // 03c: lload 3
      // 03d: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: if_icmpge 1c5
      // 045: aload 0
      // 046: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38450 ]
      // 049: lload 3
      // 04a: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: iload 7
      // 051: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38451 ]
      // 054: lload 3
      // 055: invokedynamic û (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: checkcast dev/krypton/8u
      // 05d: astore 8
      // 05f: aload 5
      // 061: ifnonnull 106
      // 064: aload 8
      // 066: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38452 ]
      // 069: lload 3
      // 06a: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: ifnonnull 080
      // 072: goto 079
      // 075: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 078: athrow
      // 079: goto 1bd
      // 07c: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 07f: athrow
      // 080: aload 6
      // 082: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38453 ]
      // 085: lload 3
      // 086: invokedynamic û (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: pop
      // 08c: aload 6
      // 08e: aload 8
      // 090: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38454 ]
      // 093: lload 3
      // 094: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: aload 8
      // 09b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38455 ]
      // 09e: lload 3
      // 09f: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: bipush 3
      // 0a5: iadd
      // 0a6: i2f
      // 0a7: aload 8
      // 0a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38456 ]
      // 0ac: lload 3
      // 0ad: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: fmul
      // 0b3: fadd
      // 0b4: aload 8
      // 0b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38457 ]
      // 0b9: lload 3
      // 0ba: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: aload 8
      // 0c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38458 ]
      // 0c4: lload 3
      // 0c5: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: bipush 3
      // 0cb: iadd
      // 0cc: i2f
      // 0cd: aload 8
      // 0cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38459 ]
      // 0d2: lload 3
      // 0d3: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: fmul
      // 0d9: fadd
      // 0da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38460 ]
      // 0dd: lload 3
      // 0de: invokedynamic û (Ljava/lang/Object;FFJJ)Lorg/joml/Matrix3x2f; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: pop
      // 0e4: aload 6
      // 0e6: aload 8
      // 0e8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38461 ]
      // 0eb: lload 3
      // 0ec: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: aload 8
      // 0f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38462 ]
      // 0f6: lload 3
      // 0f7: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38463 ]
      // 0ff: lload 3
      // 100: invokedynamic û (Ljava/lang/Object;FFJJ)Lorg/joml/Matrix3x2f; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: pop
      // 106: bipush 0
      // 107: istore 9
      // 109: iload 9
      // 10b: aload 8
      // 10d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38464 ]
      // 110: lload 3
      // 111: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38465 ]
      // 119: lload 3
      // 11a: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: if_icmpge 195
      // 122: iload 9
      // 124: aload 5
      // 126: ifnonnull 02f
      // 129: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4549 ]
      // 12c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38466 ]
      // 12f: lload 3
      // 130: lxor
      // 131: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: imul
      // 137: istore 10
      // 139: aload 5
      // 13b: aload 8
      // 13d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38467 ]
      // 140: lload 3
      // 141: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: iload 9
      // 148: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38468 ]
      // 14b: lload 3
      // 14c: invokedynamic û (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: checkcast net/minecraft/class_1799
      // 154: astore 11
      // 156: aload 2
      // 157: aload 11
      // 159: iload 10
      // 15b: bipush 0
      // 15c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38469 ]
      // 15f: lload 3
      // 160: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;IIJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38470 ]
      // 168: lload 3
      // 169: lcmp
      // 16a: ifle 061
      // 16d: aload 2
      // 16e: aload 0
      // 16f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38471 ]
      // 172: lload 3
      // 173: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38472 ]
      // 17b: lload 3
      // 17c: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_327; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: aload 11
      // 183: iload 10
      // 185: bipush 0
      // 186: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38473 ]
      // 189: lload 3
      // 18a: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18f: iinc 9 1
      // 192: ifnull 109
      // 195: aload 6
      // 197: lload 3
      // 198: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38474 ]
      // 19b: lcmp
      // 19c: ifgt 05a
      // 19f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38475 ]
      // 1a2: lload 3
      // 1a3: invokedynamic û (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8: pop
      // 1a9: goto 1bd
      // 1ac: astore 12
      // 1ae: aload 6
      // 1b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38476 ]
      // 1b3: lload 3
      // 1b4: invokedynamic û (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b9: pop
      // 1ba: aload 12
      // 1bc: athrow
      // 1bd: iinc 7 1
      // 1c0: aload 5
      // 1c2: ifnull 02d
      // 1c5: return
   }

   private void _v/* $VF was: 6v*/(Object[] param1) {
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
      // 004: checkcast net/minecraft/class_332
      // 007: astore 2
      // 008: dup
      // 009: bipush 1
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 3
      // 012: pop
      // 013: getstatic dev/krypton/6f.b J
      // 016: lload 3
      // 017: lxor
      // 018: lstore 3
      // 019: lload 3
      // 01a: dup2
      // 01b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38477 ]
      // 01e: lxor
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38478 ]
      // 022: land
      // 023: lstore 5
      // 025: pop2
      // 026: aload 2
      // 027: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38479 ]
      // 02a: lload 3
      // 02b: invokedynamic û (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 030: astore 8
      // 032: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 035: bipush 0
      // 036: istore 9
      // 038: astore 7
      // 03a: iload 9
      // 03c: aload 0
      // 03d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38480 ]
      // 040: lload 3
      // 041: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38481 ]
      // 049: lload 3
      // 04a: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: if_icmpge 1f0
      // 052: aload 0
      // 053: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38482 ]
      // 056: lload 3
      // 057: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: iload 9
      // 05e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38483 ]
      // 061: lload 3
      // 062: invokedynamic û (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: checkcast dev/krypton/8u
      // 06a: astore 10
      // 06c: aload 8
      // 06e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38484 ]
      // 071: lload 3
      // 072: invokedynamic û (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: pop
      // 078: aload 8
      // 07a: aload 10
      // 07c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38485 ]
      // 07f: lload 3
      // 080: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: aload 10
      // 087: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38486 ]
      // 08a: lload 3
      // 08b: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: i2f
      // 091: aload 10
      // 093: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38487 ]
      // 096: lload 3
      // 097: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: fmul
      // 09d: fadd
      // 09e: aload 10
      // 0a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38488 ]
      // 0a3: lload 3
      // 0a4: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: aload 10
      // 0ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38489 ]
      // 0ae: lload 3
      // 0af: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: i2f
      // 0b5: aload 10
      // 0b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38490 ]
      // 0ba: lload 3
      // 0bb: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: fmul
      // 0c1: fadd
      // 0c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38491 ]
      // 0c5: lload 3
      // 0c6: invokedynamic û (Ljava/lang/Object;FFJJ)Lorg/joml/Matrix3x2f; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: pop
      // 0cc: aload 7
      // 0ce: aload 8
      // 0d0: aload 10
      // 0d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38492 ]
      // 0d5: lload 3
      // 0d6: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: aload 10
      // 0dd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38493 ]
      // 0e0: lload 3
      // 0e1: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38494 ]
      // 0e9: lload 3
      // 0ea: invokedynamic û (Ljava/lang/Object;FFJJ)Lorg/joml/Matrix3x2f; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: pop
      // 0f0: aload 10
      // 0f2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38495 ]
      // 0f5: lload 3
      // 0f6: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_1297; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: astore 13
      // 0fd: ifnonnull 16a
      // 100: aload 13
      // 102: lload 3
      // 103: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38496 ]
      // 106: lcmp
      // 107: ifge 15c
      // 10a: instanceof net/minecraft/class_1657
      // 10d: ifeq 151
      // 110: goto 117
      // 113: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 116: athrow
      // 117: aload 13
      // 119: checkcast net/minecraft/class_1657
      // 11c: astore 11
      // 11e: lload 3
      // 11f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38497 ]
      // 122: lcmp
      // 123: ifgt 1d4
      // 126: aload 7
      // 128: aload 0
      // 129: aload 2
      // 12a: lload 5
      // 12c: aload 11
      // 12e: bipush 3
      // 12f: anewarray 256
      // 132: dup_x1
      // 133: swap
      // 134: bipush 2
      // 135: swap
      // 136: aastore
      // 137: dup_x2
      // 138: dup_x2
      // 139: pop
      // 13a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 13d: bipush 1
      // 13e: swap
      // 13f: aastore
      // 140: dup_x1
      // 141: swap
      // 142: bipush 0
      // 143: swap
      // 144: aastore
      // 145: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38498 ]
      // 148: lload 3
      // 149: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: ifnull 1c8
      // 151: aload 10
      // 153: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38499 ]
      // 156: lload 3
      // 157: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_1297; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: aload 7
      // 15e: ifnonnull 183
      // 161: goto 168
      // 164: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 167: athrow
      // 168: astore 13
      // 16a: aload 13
      // 16c: lload 3
      // 16d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38500 ]
      // 170: lcmp
      // 171: ifgt 17c
      // 174: instanceof net/minecraft/class_1542
      // 177: ifeq 1ac
      // 17a: aload 13
      // 17c: goto 183
      // 17f: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 182: athrow
      // 183: checkcast net/minecraft/class_1542
      // 186: astore 12
      // 188: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38501 ]
      // 18b: lload 3
      // 18c: lcmp
      // 18d: iflt 1d4
      // 190: aload 7
      // 192: aload 2
      // 193: aload 12
      // 195: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38502 ]
      // 198: lload 3
      // 199: invokedynamic û (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19e: bipush 0
      // 19f: bipush 0
      // 1a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38503 ]
      // 1a3: lload 3
      // 1a4: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;IIJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: ifnull 1c8
      // 1ac: aload 2
      // 1ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38504 ]
      // 1b0: lload 3
      // 1b1: invokedynamic Æ (JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b6: bipush 0
      // 1b7: bipush 0
      // 1b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38505 ]
      // 1bb: lload 3
      // 1bc: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;IIJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c1: goto 1c8
      // 1c4: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1c7: athrow
      // 1c8: aload 8
      // 1ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38506 ]
      // 1cd: lload 3
      // 1ce: invokedynamic û (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d3: pop
      // 1d4: goto 1e8
      // 1d7: astore 14
      // 1d9: aload 8
      // 1db: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38507 ]
      // 1de: lload 3
      // 1df: invokedynamic û (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e4: pop
      // 1e5: aload 14
      // 1e7: athrow
      // 1e8: iinc 9 1
      // 1eb: aload 7
      // 1ed: ifnull 03a
      // 1f0: return
   }

   private void _9/* $VF was: 49*/(Object[] param1) {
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
      // 00a: lstore 4
      // 00c: dup
      // 00d: bipush 0
      // 00e: aaload
      // 00f: checkcast net/minecraft/class_332
      // 012: astore 3
      // 013: dup
      // 014: bipush 2
      // 015: aaload
      // 016: checkcast net/minecraft/class_1657
      // 019: astore 2
      // 01a: pop
      // 01b: getstatic dev/krypton/6f.b J
      // 01e: lload 4
      // 020: lxor
      // 021: lstore 4
      // 023: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 026: astore 6
      // 028: aload 0
      // 029: aload 6
      // 02b: ifnonnull 055
      // 02e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38508 ]
      // 031: lload 4
      // 033: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38509 ]
      // 03b: lload 4
      // 03d: invokedynamic û (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: ifnonnull 054
      // 045: goto 04c
      // 048: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 04b: athrow
      // 04c: aconst_null
      // 04d: goto 07e
      // 050: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 053: athrow
      // 054: aload 0
      // 055: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38510 ]
      // 058: lload 4
      // 05a: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38511 ]
      // 062: lload 4
      // 064: invokedynamic û (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: aload 2
      // 06a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38512 ]
      // 06d: lload 4
      // 06f: invokedynamic û (Ljava/lang/Object;JJ)Ljava/util/UUID; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38513 ]
      // 077: lload 4
      // 079: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_640; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: astore 7
      // 080: aload 7
      // 082: aload 6
      // 084: ifnonnull 0c3
      // 087: ifnonnull 0c1
      // 08a: goto 091
      // 08d: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 090: athrow
      // 091: aload 2
      // 092: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38514 ]
      // 095: lload 4
      // 097: invokedynamic û (Ljava/lang/Object;JJ)Ljava/util/UUID; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38515 ]
      // 09f: lload 4
      // 0a1: invokedynamic º (Ljava/lang/Object;JJ)Lnet/minecraft/class_8685; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38516 ]
      // 0a9: lload 4
      // 0ab: invokedynamic û (Ljava/lang/Object;JJ)Lnet/minecraft/class_12079$class_12081; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38517 ]
      // 0b3: lload 4
      // 0b5: invokedynamic û (Ljava/lang/Object;JJ)Lnet/minecraft/class_2960; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: goto 0e1
      // 0bd: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c0: athrow
      // 0c1: aload 7
      // 0c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38518 ]
      // 0c6: lload 4
      // 0c8: invokedynamic û (Ljava/lang/Object;JJ)Lnet/minecraft/class_8685; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38519 ]
      // 0d0: lload 4
      // 0d2: invokedynamic û (Ljava/lang/Object;JJ)Lnet/minecraft/class_12079$class_12081; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38520 ]
      // 0da: lload 4
      // 0dc: invokedynamic û (Ljava/lang/Object;JJ)Lnet/minecraft/class_2960; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: astore 8
      // 0e3: aload 3
      // 0e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38521 ]
      // 0e7: lload 4
      // 0e9: invokedynamic Æ (JJ)Lcom/mojang/blaze3d/pipeline/RenderPipeline; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: aload 8
      // 0f0: bipush 0
      // 0f1: bipush 0
      // 0f2: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 609 ]
      // 0f5: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 610 ]
      // 0f8: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4550 ]
      // 0fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38522 ]
      // 0fe: lload 4
      // 100: lxor
      // 101: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4551 ]
      // 109: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38523 ]
      // 10c: lload 4
      // 10e: lxor
      // 10f: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4552 ]
      // 117: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38524 ]
      // 11a: lload 4
      // 11c: lxor
      // 11d: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4553 ]
      // 125: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38525 ]
      // 128: lload 4
      // 12a: lxor
      // 12b: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4554 ]
      // 133: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38526 ]
      // 136: lload 4
      // 138: lxor
      // 139: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4555 ]
      // 141: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38527 ]
      // 144: lload 4
      // 146: lxor
      // 147: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38528 ]
      // 14f: lload 4
      // 151: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIFFIIIIIIJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: aload 3
      // 157: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38529 ]
      // 15a: lload 4
      // 15c: invokedynamic Æ (JJ)Lcom/mojang/blaze3d/pipeline/RenderPipeline; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: aload 8
      // 163: bipush 0
      // 164: bipush 0
      // 165: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 611 ]
      // 168: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 612 ]
      // 16b: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4556 ]
      // 16e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38530 ]
      // 171: lload 4
      // 173: lxor
      // 174: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4557 ]
      // 17c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38531 ]
      // 17f: lload 4
      // 181: lxor
      // 182: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4558 ]
      // 18a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38532 ]
      // 18d: lload 4
      // 18f: lxor
      // 190: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4559 ]
      // 198: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38533 ]
      // 19b: lload 4
      // 19d: lxor
      // 19e: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a3: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4560 ]
      // 1a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38534 ]
      // 1a9: lload 4
      // 1ab: lxor
      // 1ac: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b1: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4561 ]
      // 1b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38535 ]
      // 1b7: lload 4
      // 1b9: lxor
      // 1ba: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38536 ]
      // 1c2: lload 4
      // 1c4: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIFFIIIIIIJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c9: return
   }

   private boolean _/* $VF was: 8*/(Object[] param1) {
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
      // 004: checkcast java/lang/Double
      // 007: invokevirtual java/lang/Double.doubleValue ()D
      // 00a: dstore 10
      // 00c: dup
      // 00d: bipush 6
      // 00f: aaload
      // 010: checkcast java/lang/Double
      // 013: invokevirtual java/lang/Double.doubleValue ()D
      // 016: dstore 3
      // 017: dup
      // 018: bipush 5
      // 019: aaload
      // 01a: checkcast net/minecraft/class_243
      // 01d: astore 5
      // 01f: dup
      // 020: bipush 8
      // 022: aaload
      // 023: checkcast java/lang/Float
      // 026: invokevirtual java/lang/Float.floatValue ()F
      // 029: fstore 2
      // 02a: dup
      // 02b: bipush 7
      // 02d: aaload
      // 02e: checkcast java/lang/Float
      // 031: invokevirtual java/lang/Float.floatValue ()F
      // 034: fstore 14
      // 036: dup
      // 037: bipush 1
      // 038: aaload
      // 039: checkcast java/lang/Double
      // 03c: invokevirtual java/lang/Double.doubleValue ()D
      // 03f: dstore 6
      // 041: dup
      // 042: bipush 4
      // 043: aaload
      // 044: checkcast java/lang/Long
      // 047: invokevirtual java/lang/Long.longValue ()J
      // 04a: lstore 12
      // 04c: dup
      // 04d: bipush 2
      // 04e: aaload
      // 04f: checkcast java/lang/Double
      // 052: invokevirtual java/lang/Double.doubleValue ()D
      // 055: dstore 8
      // 057: dup
      // 058: bipush 0
      // 059: aaload
      // 05a: checkcast dev/krypton/8u
      // 05d: astore 15
      // 05f: pop
      // 060: getstatic dev/krypton/6f.b J
      // 063: lload 12
      // 065: lxor
      // 066: lstore 12
      // 068: lload 12
      // 06a: dup2
      // 06b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38537 ]
      // 06e: lxor
      // 06f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38538 ]
      // 072: land
      // 073: lstore 16
      // 075: dup2
      // 076: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38539 ]
      // 079: lxor
      // 07a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38540 ]
      // 07d: land
      // 07e: lstore 18
      // 080: pop2
      // 081: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 084: astore 27
      // 086: dload 6
      // 088: aload 27
      // 08a: ifnonnull 106
      // 08d: dload 8
      // 08f: dload 10
      // 091: aload 0
      // 092: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38541 ]
      // 095: lload 12
      // 097: invokedynamic ç (Ljava/lang/Object;JJ)Lorg/joml/Vector3f; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: astore 20
      // 09e: dstore 21
      // 0a0: dstore 23
      // 0a2: dstore 25
      // 0a4: lload 18
      // 0a6: dload 25
      // 0a8: dload 23
      // 0aa: dload 21
      // 0ac: aload 20
      // 0ae: bipush 5
      // 0af: anewarray 256
      // 0b2: dup_x1
      // 0b3: swap
      // 0b4: bipush 4
      // 0b5: swap
      // 0b6: aastore
      // 0b7: dup_x2
      // 0b8: dup_x2
      // 0b9: pop
      // 0ba: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0bd: bipush 3
      // 0be: swap
      // 0bf: aastore
      // 0c0: dup_x2
      // 0c1: dup_x2
      // 0c2: pop
      // 0c3: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0c6: bipush 2
      // 0c7: swap
      // 0c8: aastore
      // 0c9: dup_x2
      // 0ca: dup_x2
      // 0cb: pop
      // 0cc: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0cf: bipush 1
      // 0d0: swap
      // 0d1: aastore
      // 0d2: dup_x2
      // 0d3: dup_x2
      // 0d4: pop
      // 0d5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d8: bipush 0
      // 0d9: swap
      // 0da: aastore
      // 0db: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38542 ]
      // 0de: lload 12
      // 0e0: invokedynamic º (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: lload 12
      // 0e7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38543 ]
      // 0ea: lcmp
      // 0eb: ifge 0f2
      // 0ee: ifne 0f7
      // 0f1: bipush 0
      // 0f2: ireturn
      // 0f3: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0f6: athrow
      // 0f7: dload 6
      // 0f9: aload 5
      // 0fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38544 ]
      // 0fe: lload 12
      // 100: invokedynamic ç (Ljava/lang/Object;JJ)D bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: dsub
      // 106: dstore 28
      // 108: dload 8
      // 10a: aload 5
      // 10c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38545 ]
      // 10f: lload 12
      // 111: invokedynamic ç (Ljava/lang/Object;JJ)D bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: dsub
      // 117: dstore 30
      // 119: dload 10
      // 11b: aload 5
      // 11d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38546 ]
      // 120: lload 12
      // 122: invokedynamic ç (Ljava/lang/Object;JJ)D bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: dsub
      // 128: dstore 32
      // 12a: aload 15
      // 12c: aload 0
      // 12d: dload 28
      // 12f: dload 28
      // 131: dmul
      // 132: dload 30
      // 134: dload 30
      // 136: dmul
      // 137: dadd
      // 138: dload 32
      // 13a: dload 32
      // 13c: dmul
      // 13d: dadd
      // 13e: lload 16
      // 140: dup2_x2
      // 141: pop2
      // 142: bipush 2
      // 143: anewarray 256
      // 146: dup_x2
      // 147: dup_x2
      // 148: pop
      // 149: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 14c: bipush 1
      // 14d: swap
      // 14e: aastore
      // 14f: dup_x2
      // 150: dup_x2
      // 151: pop
      // 152: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 155: bipush 0
      // 156: swap
      // 157: aastore
      // 158: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38547 ]
      // 15b: lload 12
      // 15d: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38548 ]
      // 165: lload 12
      // 167: invokedynamic T (Ljava/lang/Object;FJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: aload 15
      // 16e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38549 ]
      // 171: lload 12
      // 173: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: i2f
      // 179: aload 15
      // 17b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38550 ]
      // 17e: lload 12
      // 180: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: fmul
      // 186: fstore 34
      // 188: aload 15
      // 18a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38551 ]
      // 18d: lload 12
      // 18f: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: i2f
      // 195: aload 15
      // 197: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38552 ]
      // 19a: lload 12
      // 19c: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a1: fmul
      // 1a2: fstore 35
      // 1a4: aload 0
      // 1a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38553 ]
      // 1a8: lload 12
      // 1aa: invokedynamic ç (Ljava/lang/Object;JJ)Lorg/joml/Vector3f; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38554 ]
      // 1b2: lload 12
      // 1b4: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b9: fload 34
      // 1bb: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 613 ]
      // 1be: fdiv
      // 1bf: fsub
      // 1c0: fstore 36
      // 1c2: aload 0
      // 1c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38555 ]
      // 1c6: lload 12
      // 1c8: invokedynamic ç (Ljava/lang/Object;JJ)Lorg/joml/Vector3f; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38556 ]
      // 1d0: lload 12
      // 1d2: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d7: fload 35
      // 1d9: fsub
      // 1da: fstore 37
      // 1dc: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 614 ]
      // 1df: aload 15
      // 1e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38557 ]
      // 1e4: lload 12
      // 1e6: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1eb: fmul
      // 1ec: fstore 38
      // 1ee: fload 36
      // 1f0: fload 34
      // 1f2: fadd
      // 1f3: fload 38
      // 1f5: fneg
      // 1f6: fcmpg
      // 1f7: aload 27
      // 1f9: ifnonnull 261
      // 1fc: iflt 260
      // 1ff: goto 206
      // 202: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 205: athrow
      // 206: fload 36
      // 208: fload 14
      // 20a: fload 38
      // 20c: fadd
      // 20d: fcmpl
      // 20e: aload 27
      // 210: ifnonnull 261
      // 213: goto 21a
      // 216: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 219: athrow
      // 21a: ifgt 260
      // 21d: goto 224
      // 220: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 223: athrow
      // 224: fload 37
      // 226: fload 35
      // 228: fadd
      // 229: fload 38
      // 22b: fneg
      // 22c: fcmpg
      // 22d: aload 27
      // 22f: ifnonnull 261
      // 232: goto 239
      // 235: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 238: athrow
      // 239: iflt 260
      // 23c: goto 243
      // 23f: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 242: athrow
      // 243: fload 37
      // 245: fload 2
      // 246: fload 38
      // 248: fadd
      // 249: fcmpl
      // 24a: aload 27
      // 24c: ifnonnull 2a1
      // 24f: goto 256
      // 252: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 255: athrow
      // 256: ifle 262
      // 259: goto 260
      // 25c: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 25f: athrow
      // 260: bipush 0
      // 261: ireturn
      // 262: aload 15
      // 264: fload 36
      // 266: f2d
      // 267: dload 3
      // 268: dmul
      // 269: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38558 ]
      // 26c: lload 12
      // 26e: invokedynamic º (DJJ)J bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 273: l2d
      // 274: dload 3
      // 275: ddiv
      // 276: d2f
      // 277: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38559 ]
      // 27a: lload 12
      // 27c: invokedynamic T (Ljava/lang/Object;FJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 281: aload 15
      // 283: fload 37
      // 285: f2d
      // 286: dload 3
      // 287: dmul
      // 288: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38560 ]
      // 28b: lload 12
      // 28d: invokedynamic º (DJJ)J bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 292: l2d
      // 293: dload 3
      // 294: ddiv
      // 295: d2f
      // 296: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38561 ]
      // 299: lload 12
      // 29b: invokedynamic T (Ljava/lang/Object;FJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a0: bipush 1
      // 2a1: ireturn
   }

   private float _/* $VF was: 6*/(Object[] var1) {
      long var2 = (Long)var1[0];
      double var4 = (Double)var1[1];
      var2 = b ^ var2;
      long var6 = (var2 ^ (long)Constants.cl<"c",38562>()) & (long)Constants.cl<"c",38563>();
      long var8 = (var2 ^ (long)Constants.cl<"c",38564>()) & (long)Constants.cl<"c",38565>();
      float var10 = (float)e<"û">(e<"ç">(this, (long)Constants.cl<"c",38566>(), var2), new Object[]{var6}, (long)Constants.cl<"c",38567>(), var2);

      try {
         if (!e<"û">(e<"ç">(this, (long)Constants.cl<"c",38568>(), var2), var8, (long)Constants.cl<"c",38569>(), var2)) {
            return var10;
         }
      } catch (2Q var17) {
         throw a(var17);
      }

      double var11 = e<"º">(var4, (long)Constants.cl<"c",38570>(), var2);
      double var13 = e<"º">(
         var11
            / e<"º">(
               (double)Constants.cd<"c",2274>(),
               e<"û">(e<"ç">(this, (long)Constants.cl<"c",38571>(), var2), new Object[]{var6}, (long)Constants.cl<"c",38572>(), var2),
               (long)Constants.cl<"c",38573>(),
               var2
            ),
         (double)Constants.cd<"c",2275>(),
         (double)Constants.cd<"c",2276>(),
         (long)Constants.cl<"c",38574>(),
         var2
      );
      double var15 = e<"º">(
         var13,
         (double)Constants.cd<"c",2277>(),
         e<"û">(e<"ç">(this, (long)Constants.cl<"c",38575>(), var2), new Object[]{var6}, (long)Constants.cl<"c",38576>(), var2),
         (long)Constants.cl<"c",38577>(),
         var2
      );
      var15 = e<"º">(var15 * (double)Constants.cd<"c",2278>(), (long)Constants.cl<"c",38578>(), var2) / (double)Constants.cd<"c",2279>();
      return (float)(var10 * var15);
   }

   private void _u/* $VF was: 3u*/(Object[] param1) {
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
      // 004: checkcast net/minecraft/class_1657
      // 007: astore 5
      // 009: dup
      // 00a: bipush 1
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 3
      // 013: dup
      // 014: bipush 0
      // 015: aaload
      // 016: checkcast dev/krypton/8u
      // 019: astore 2
      // 01a: pop
      // 01b: getstatic dev/krypton/6f.b J
      // 01e: lload 3
      // 01f: lxor
      // 020: lstore 3
      // 021: lload 3
      // 022: dup2
      // 023: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38579 ]
      // 026: lxor
      // 027: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38580 ]
      // 02a: land
      // 02b: lstore 6
      // 02d: dup2
      // 02e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38581 ]
      // 031: lxor
      // 032: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38582 ]
      // 035: land
      // 036: lstore 8
      // 038: dup2
      // 039: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38583 ]
      // 03c: lxor
      // 03d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38584 ]
      // 040: land
      // 041: lstore 10
      // 043: dup2
      // 044: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38585 ]
      // 047: lxor
      // 048: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38586 ]
      // 04b: land
      // 04c: lstore 12
      // 04e: dup2
      // 04f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38587 ]
      // 052: lxor
      // 053: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38588 ]
      // 056: land
      // 057: lstore 14
      // 059: dup2
      // 05a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38589 ]
      // 05d: lxor
      // 05e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38590 ]
      // 061: land
      // 062: dup2
      // 063: bipush 32
      // 065: lushr
      // 066: l2i
      // 067: istore 16
      // 069: dup2
      // 06a: bipush 32
      // 06c: lshl
      // 06d: bipush 48
      // 06f: lushr
      // 070: l2i
      // 071: istore 17
      // 073: dup2
      // 074: bipush 48
      // 076: lshl
      // 077: bipush 48
      // 079: lushr
      // 07a: l2i
      // 07b: istore 18
      // 07d: pop2
      // 07e: dup2
      // 07f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38591 ]
      // 082: lxor
      // 083: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38592 ]
      // 086: land
      // 087: lstore 19
      // 089: pop2
      // 08a: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 08d: astore 21
      // 08f: aload 2
      // 090: aload 5
      // 092: aload 21
      // 094: ifnonnull 137
      // 097: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38593 ]
      // 09a: lload 3
      // 09b: invokedynamic T (Ljava/lang/Object;Lnet/minecraft/class_1297;JJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: aload 2
      // 0a1: aload 0
      // 0a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38594 ]
      // 0a5: lload 3
      // 0a6: invokedynamic ç (Ljava/lang/Object;JJ)Ldev/krypton/6y; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: ifnull 135
      // 0ae: goto 0b5
      // 0b1: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b4: athrow
      // 0b5: aload 0
      // 0b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38595 ]
      // 0b9: lload 3
      // 0ba: invokedynamic ç (Ljava/lang/Object;JJ)Ldev/krypton/6y; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: lload 6
      // 0c1: bipush 1
      // 0c2: anewarray 256
      // 0c5: dup_x2
      // 0c6: dup_x2
      // 0c7: pop
      // 0c8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0cb: bipush 0
      // 0cc: swap
      // 0cd: aastore
      // 0ce: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38596 ]
      // 0d1: lload 3
      // 0d2: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: ifeq 135
      // 0da: goto 0e1
      // 0dd: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0e0: athrow
      // 0e1: aload 5
      // 0e3: aload 21
      // 0e5: ifnonnull 137
      // 0e8: goto 0ef
      // 0eb: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ee: athrow
      // 0ef: aload 0
      // 0f0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38597 ]
      // 0f3: lload 3
      // 0f4: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38598 ]
      // 0fc: lload 3
      // 0fd: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: if_acmpne 135
      // 105: goto 10c
      // 108: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 10b: athrow
      // 10c: aload 0
      // 10d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38599 ]
      // 110: lload 3
      // 111: invokedynamic ç (Ljava/lang/Object;JJ)Ldev/krypton/6y; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: lload 8
      // 118: bipush 1
      // 119: anewarray 256
      // 11c: dup_x2
      // 11d: dup_x2
      // 11e: pop
      // 11f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 122: bipush 0
      // 123: swap
      // 124: aastore
      // 125: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38600 ]
      // 128: lload 3
      // 129: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: goto 149
      // 131: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 134: athrow
      // 135: aload 5
      // 137: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38601 ]
      // 13a: lload 3
      // 13b: invokedynamic û (Ljava/lang/Object;JJ)Lcom/mojang/authlib/GameProfile; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38602 ]
      // 143: lload 3
      // 144: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38603 ]
      // 14c: lload 3
      // 14d: invokedynamic T (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: aload 2
      // 153: aload 0
      // 154: aload 21
      // 156: ifnonnull 1e9
      // 159: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38604 ]
      // 15c: lload 3
      // 15d: invokedynamic ç (Ljava/lang/Object;JJ)Ldev/krypton/5p; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: ifnull 1e8
      // 165: goto 16c
      // 168: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 16b: athrow
      // 16c: aload 0
      // 16d: aload 21
      // 16f: ifnonnull 1e9
      // 172: goto 179
      // 175: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 178: athrow
      // 179: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38605 ]
      // 17c: lload 3
      // 17d: invokedynamic ç (Ljava/lang/Object;JJ)Ldev/krypton/5p; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: aload 5
      // 184: lload 19
      // 186: bipush 2
      // 187: anewarray 256
      // 18a: dup_x2
      // 18b: dup_x2
      // 18c: pop
      // 18d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 190: bipush 1
      // 191: swap
      // 192: aastore
      // 193: dup_x1
      // 194: swap
      // 195: bipush 0
      // 196: swap
      // 197: aastore
      // 198: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38606 ]
      // 19b: lload 3
      // 19c: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a1: ifeq 1e8
      // 1a4: goto 1ab
      // 1a7: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1aa: athrow
      // 1ab: aload 0
      // 1ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38607 ]
      // 1af: lload 3
      // 1b0: invokedynamic ç (Ljava/lang/Object;JJ)Ldev/krypton/4T; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b5: iload 16
      // 1b7: iload 17
      // 1b9: iload 18
      // 1bb: i2s
      // 1bc: bipush 3
      // 1bd: anewarray 256
      // 1c0: dup_x1
      // 1c1: swap
      // 1c2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1c5: bipush 2
      // 1c6: swap
      // 1c7: aastore
      // 1c8: dup_x1
      // 1c9: swap
      // 1ca: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1cd: bipush 1
      // 1ce: swap
      // 1cf: aastore
      // 1d0: dup_x1
      // 1d1: swap
      // 1d2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1d5: bipush 0
      // 1d6: swap
      // 1d7: aastore
      // 1d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38608 ]
      // 1db: lload 3
      // 1dc: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e1: goto 21e
      // 1e4: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1e7: athrow
      // 1e8: aload 0
      // 1e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38609 ]
      // 1ec: lload 3
      // 1ed: invokedynamic ç (Ljava/lang/Object;JJ)Ldev/krypton/4T; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f2: iload 16
      // 1f4: iload 17
      // 1f6: iload 18
      // 1f8: i2s
      // 1f9: bipush 3
      // 1fa: anewarray 256
      // 1fd: dup_x1
      // 1fe: swap
      // 1ff: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 202: bipush 2
      // 203: swap
      // 204: aastore
      // 205: dup_x1
      // 206: swap
      // 207: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 20a: bipush 1
      // 20b: swap
      // 20c: aastore
      // 20d: dup_x1
      // 20e: swap
      // 20f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 212: bipush 0
      // 213: swap
      // 214: aastore
      // 215: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38610 ]
      // 218: lload 3
      // 219: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38611 ]
      // 221: lload 3
      // 222: invokedynamic T (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 227: aload 5
      // 229: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38612 ]
      // 22c: lload 3
      // 22d: invokedynamic û (Ljava/lang/Object;JJ)F bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 232: fstore 22
      // 234: aload 5
      // 236: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38613 ]
      // 239: lload 3
      // 23a: invokedynamic û (Ljava/lang/Object;JJ)F bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23f: fload 22
      // 241: fadd
      // 242: fstore 23
      // 244: aload 5
      // 246: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38614 ]
      // 249: lload 3
      // 24a: invokedynamic û (Ljava/lang/Object;JJ)F bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24f: fload 22
      // 251: fadd
      // 252: fstore 24
      // 254: aload 2
      // 255: fload 24
      // 257: aload 21
      // 259: ifnonnull 276
      // 25c: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 615 ]
      // 25f: fcmpl
      // 260: ifle 279
      // 263: goto 26a
      // 266: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 269: athrow
      // 26a: fload 23
      // 26c: fload 24
      // 26e: fdiv
      // 26f: goto 276
      // 272: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 275: athrow
      // 276: goto 27c
      // 279: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 616 ]
      // 27c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38615 ]
      // 27f: lload 3
      // 280: invokedynamic T (Ljava/lang/Object;FJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 285: aload 2
      // 286: aload 0
      // 287: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38616 ]
      // 28a: lload 3
      // 28b: invokedynamic ç (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 290: lload 10
      // 292: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38617 ]
      // 295: lload 3
      // 296: invokedynamic û (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38618 ]
      // 29e: lload 3
      // 29f: invokedynamic T (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a4: aload 0
      // 2a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38619 ]
      // 2a8: lload 3
      // 2a9: lcmp
      // 2aa: ifle 3ba
      // 2ad: aload 21
      // 2af: ifnonnull 3ba
      // 2b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38620 ]
      // 2b5: lload 3
      // 2b6: invokedynamic ç (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bb: lload 10
      // 2bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38621 ]
      // 2c0: lload 3
      // 2c1: invokedynamic û (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c6: ifeq 3b9
      // 2c9: goto 2d0
      // 2cc: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2cf: athrow
      // 2d0: fload 23
      // 2d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38622 ]
      // 2d5: lload 3
      // 2d6: invokedynamic º (FJJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2db: istore 25
      // 2dd: lload 3
      // 2de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38623 ]
      // 2e1: lcmp
      // 2e2: ifge 33c
      // 2e5: aload 21
      // 2e7: ifnonnull 33c
      // 2ea: iload 25
      // 2ec: aload 2
      // 2ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38624 ]
      // 2f0: lload 3
      // 2f1: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f6: if_icmpeq 328
      // 2f9: goto 300
      // 2fc: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2ff: athrow
      // 300: aload 2
      // 301: iload 25
      // 303: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38625 ]
      // 306: lload 3
      // 307: invokedynamic T (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30c: aload 2
      // 30d: iload 25
      // 30f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38626 ]
      // 312: lload 3
      // 313: invokedynamic º (IJJ)Ljava/lang/String; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 318: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38627 ]
      // 31b: lload 3
      // 31c: invokedynamic T (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 321: goto 328
      // 324: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 327: athrow
      // 328: aload 2
      // 329: aload 2
      // 32a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38628 ]
      // 32d: lload 3
      // 32e: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 333: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38629 ]
      // 336: lload 3
      // 337: invokedynamic T (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33c: aload 2
      // 33d: aload 2
      // 33e: lload 3
      // 33f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38630 ]
      // 342: lcmp
      // 343: ifgt 377
      // 346: aload 21
      // 348: ifnonnull 377
      // 34b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38631 ]
      // 34e: lload 3
      // 34f: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 354: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 617 ]
      // 357: fcmpg
      // 358: ifgt 376
      // 35b: goto 362
      // 35e: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 361: athrow
      // 362: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4562 ]
      // 365: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38632 ]
      // 368: lload 3
      // 369: lxor
      // 36a: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36f: goto 3b0
      // 372: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 375: athrow
      // 376: aload 2
      // 377: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38633 ]
      // 37a: lload 3
      // 37b: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 380: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 618 ]
      // 383: fcmpg
      // 384: aload 21
      // 386: ifnonnull 3a0
      // 389: ifgt 3a3
      // 38c: goto 393
      // 38f: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 392: athrow
      // 393: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4563 ]
      // 396: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38634 ]
      // 399: lload 3
      // 39a: lxor
      // 39b: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a0: goto 3b0
      // 3a3: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4564 ]
      // 3a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38635 ]
      // 3a9: lload 3
      // 3aa: lxor
      // 3ab: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38636 ]
      // 3b3: lload 3
      // 3b4: invokedynamic T (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b9: aload 0
      // 3ba: aload 21
      // 3bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38637 ]
      // 3bf: lload 3
      // 3c0: lcmp
      // 3c1: ifle 573
      // 3c4: ifnonnull 571
      // 3c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38638 ]
      // 3ca: lload 3
      // 3cb: invokedynamic ç (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d0: lload 10
      // 3d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38639 ]
      // 3d5: lload 3
      // 3d6: invokedynamic û (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3db: ifeq 570
      // 3de: goto 3e5
      // 3e1: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3e4: athrow
      // 3e5: aload 0
      // 3e6: aload 21
      // 3e8: ifnonnull 417
      // 3eb: goto 3f2
      // 3ee: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3f1: athrow
      // 3f2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38640 ]
      // 3f5: lload 3
      // 3f6: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38641 ]
      // 3fe: lload 3
      // 3ff: invokedynamic û (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 404: ifnonnull 416
      // 407: goto 40e
      // 40a: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 40d: athrow
      // 40e: aconst_null
      // 40f: goto 43d
      // 412: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 415: athrow
      // 416: aload 0
      // 417: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38642 ]
      // 41a: lload 3
      // 41b: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 420: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38643 ]
      // 423: lload 3
      // 424: invokedynamic û (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 429: aload 5
      // 42b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38644 ]
      // 42e: lload 3
      // 42f: invokedynamic û (Ljava/lang/Object;JJ)Ljava/util/UUID; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 434: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38645 ]
      // 437: lload 3
      // 438: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_640; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43d: astore 25
      // 43f: aload 25
      // 441: aload 21
      // 443: ifnonnull 45a
      // 446: ifnonnull 458
      // 449: goto 450
      // 44c: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 44f: athrow
      // 450: bipush 0
      // 451: goto 463
      // 454: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 457: athrow
      // 458: aload 25
      // 45a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38646 ]
      // 45d: lload 3
      // 45e: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 463: istore 26
      // 465: lload 3
      // 466: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38647 ]
      // 469: lcmp
      // 46a: ifgt 4ea
      // 46d: aload 21
      // 46f: ifnonnull 4ea
      // 472: iload 26
      // 474: aload 2
      // 475: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38648 ]
      // 478: lload 3
      // 479: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47e: if_icmpeq 4d6
      // 481: goto 488
      // 484: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 487: athrow
      // 488: aload 2
      // 489: iload 26
      // 48b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38649 ]
      // 48e: lload 3
      // 48f: invokedynamic T (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 494: aload 2
      // 495: new java/lang/StringBuilder
      // 498: dup
      // 499: invokespecial java/lang/StringBuilder.<init> ()V
      // 49c: iload 26
      // 49e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38650 ]
      // 4a1: lload 3
      // 4a2: invokedynamic û (Ljava/lang/Object;IJJ)Ljava/lang/StringBuilder; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a7: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4565 ]
      // 4aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38651 ]
      // 4ad: lload 3
      // 4ae: lxor
      // 4af: invokedynamic q (IJ)Ljava/lang/String; bsm=dev/krypton/6f.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38652 ]
      // 4b7: lload 3
      // 4b8: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38653 ]
      // 4c0: lload 3
      // 4c1: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38654 ]
      // 4c9: lload 3
      // 4ca: invokedynamic T (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4cf: goto 4d6
      // 4d2: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4d5: athrow
      // 4d6: aload 2
      // 4d7: aload 2
      // 4d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38655 ]
      // 4db: lload 3
      // 4dc: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38656 ]
      // 4e4: lload 3
      // 4e5: invokedynamic T (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ea: aload 2
      // 4eb: iload 26
      // 4ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38657 ]
      // 4f0: lload 3
      // 4f1: lcmp
      // 4f2: iflt 527
      // 4f5: aload 21
      // 4f7: ifnonnull 527
      // 4fa: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4566 ]
      // 4fd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38658 ]
      // 500: lload 3
      // 501: lxor
      // 502: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 507: if_icmpge 525
      // 50a: goto 511
      // 50d: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 510: athrow
      // 511: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4567 ]
      // 514: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38659 ]
      // 517: lload 3
      // 518: lxor
      // 519: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51e: goto 567
      // 521: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 524: athrow
      // 525: iload 26
      // 527: aload 21
      // 529: ifnonnull 557
      // 52c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4568 ]
      // 52f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38660 ]
      // 532: lload 3
      // 533: lxor
      // 534: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 539: if_icmpge 55a
      // 53c: goto 543
      // 53f: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 542: athrow
      // 543: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4569 ]
      // 546: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38661 ]
      // 549: lload 3
      // 54a: lxor
      // 54b: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 550: goto 557
      // 553: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 556: athrow
      // 557: goto 567
      // 55a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4570 ]
      // 55d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38662 ]
      // 560: lload 3
      // 561: lxor
      // 562: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 567: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38663 ]
      // 56a: lload 3
      // 56b: invokedynamic T (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 570: aload 0
      // 571: aload 21
      // 573: lload 3
      // 574: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38664 ]
      // 577: lcmp
      // 578: ifge 646
      // 57b: ifnonnull 644
      // 57e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38665 ]
      // 581: lload 3
      // 582: invokedynamic ç (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 587: lload 10
      // 589: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38666 ]
      // 58c: lload 3
      // 58d: invokedynamic û (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 592: ifeq 643
      // 595: goto 59c
      // 598: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 59b: athrow
      // 59c: aload 5
      // 59e: aload 0
      // 59f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38667 ]
      // 5a2: lload 3
      // 5a3: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38668 ]
      // 5ab: lload 3
      // 5ac: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38669 ]
      // 5b4: lload 3
      // 5b5: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ba: f2d
      // 5bb: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2280 ]
      // 5be: dmul
      // 5bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38670 ]
      // 5c2: lload 3
      // 5c3: invokedynamic º (DJJ)J bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c8: lstore 25
      // 5ca: aload 21
      // 5cc: ifnonnull 5f9
      // 5cf: lload 25
      // 5d1: aload 2
      // 5d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38671 ]
      // 5d5: lload 3
      // 5d6: invokedynamic ç (Ljava/lang/Object;JJ)J bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5db: lcmp
      // 5dc: ifeq 62f
      // 5df: goto 5e6
      // 5e2: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5e5: athrow
      // 5e6: aload 2
      // 5e7: lload 25
      // 5e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38672 ]
      // 5ec: lload 3
      // 5ed: invokedynamic T (Ljava/lang/Object;JJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f2: goto 5f9
      // 5f5: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5f8: athrow
      // 5f9: aload 2
      // 5fa: new java/lang/StringBuilder
      // 5fd: dup
      // 5fe: invokespecial java/lang/StringBuilder.<init> ()V
      // 601: lload 25
      // 603: l2d
      // 604: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2281 ]
      // 607: ddiv
      // 608: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38673 ]
      // 60b: lload 3
      // 60c: invokedynamic û (Ljava/lang/Object;DJJ)Ljava/lang/StringBuilder; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 611: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 22748 ]
      // 614: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38674 ]
      // 617: lload 3
      // 618: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38675 ]
      // 620: lload 3
      // 621: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 626: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38676 ]
      // 629: lload 3
      // 62a: invokedynamic T (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62f: aload 2
      // 630: aload 2
      // 631: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38677 ]
      // 634: lload 3
      // 635: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38678 ]
      // 63d: lload 3
      // 63e: invokedynamic T (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 643: aload 0
      // 644: aload 21
      // 646: lload 3
      // 647: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38679 ]
      // 64a: lcmp
      // 64b: ifgt 81b
      // 64e: ifnonnull 806
      // 651: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38680 ]
      // 654: lload 3
      // 655: invokedynamic ç (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65a: lload 10
      // 65c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38681 ]
      // 65f: lload 3
      // 660: invokedynamic û (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 665: ifeq 805
      // 668: goto 66f
      // 66b: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 66e: athrow
      // 66f: aload 2
      // 670: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38682 ]
      // 673: lload 3
      // 674: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 679: astore 25
      // 67b: aload 21
      // 67d: lload 3
      // 67e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38683 ]
      // 681: lcmp
      // 682: ifge 7d4
      // 685: aload 25
      // 687: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38684 ]
      // 68a: lload 3
      // 68b: invokedynamic û (Ljava/lang/Object;JJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 690: ifnonnull 824
      // 693: aload 25
      // 695: aload 5
      // 697: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38685 ]
      // 69a: lload 3
      // 69b: invokedynamic û (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a0: lload 14
      // 6a2: dup2_x1
      // 6a3: pop2
      // 6a4: bipush 3
      // 6a5: anewarray 256
      // 6a8: dup_x1
      // 6a9: swap
      // 6aa: bipush 2
      // 6ab: swap
      // 6ac: aastore
      // 6ad: dup_x2
      // 6ae: dup_x2
      // 6af: pop
      // 6b0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6b3: bipush 1
      // 6b4: swap
      // 6b5: aastore
      // 6b6: dup_x1
      // 6b7: swap
      // 6b8: bipush 0
      // 6b9: swap
      // 6ba: aastore
      // 6bb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38686 ]
      // 6be: lload 3
      // 6bf: invokedynamic º (Ljava/lang/Object;JJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c4: aload 25
      // 6c6: aload 5
      // 6c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38687 ]
      // 6cb: lload 3
      // 6cc: invokedynamic Æ (JJ)Lnet/minecraft/class_1304; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38688 ]
      // 6d4: lload 3
      // 6d5: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6da: lload 14
      // 6dc: dup2_x1
      // 6dd: pop2
      // 6de: bipush 3
      // 6df: anewarray 256
      // 6e2: dup_x1
      // 6e3: swap
      // 6e4: bipush 2
      // 6e5: swap
      // 6e6: aastore
      // 6e7: dup_x2
      // 6e8: dup_x2
      // 6e9: pop
      // 6ea: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6ed: bipush 1
      // 6ee: swap
      // 6ef: aastore
      // 6f0: dup_x1
      // 6f1: swap
      // 6f2: bipush 0
      // 6f3: swap
      // 6f4: aastore
      // 6f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38689 ]
      // 6f8: lload 3
      // 6f9: invokedynamic º (Ljava/lang/Object;JJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6fe: aload 25
      // 700: aload 5
      // 702: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38690 ]
      // 705: lload 3
      // 706: invokedynamic Æ (JJ)Lnet/minecraft/class_1304; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38691 ]
      // 70e: lload 3
      // 70f: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 714: lload 14
      // 716: dup2_x1
      // 717: pop2
      // 718: bipush 3
      // 719: anewarray 256
      // 71c: dup_x1
      // 71d: swap
      // 71e: bipush 2
      // 71f: swap
      // 720: aastore
      // 721: dup_x2
      // 722: dup_x2
      // 723: pop
      // 724: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 727: bipush 1
      // 728: swap
      // 729: aastore
      // 72a: dup_x1
      // 72b: swap
      // 72c: bipush 0
      // 72d: swap
      // 72e: aastore
      // 72f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38692 ]
      // 732: lload 3
      // 733: invokedynamic º (Ljava/lang/Object;JJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 738: aload 25
      // 73a: aload 5
      // 73c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38693 ]
      // 73f: lload 3
      // 740: invokedynamic Æ (JJ)Lnet/minecraft/class_1304; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 745: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38694 ]
      // 748: lload 3
      // 749: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74e: lload 14
      // 750: dup2_x1
      // 751: pop2
      // 752: bipush 3
      // 753: anewarray 256
      // 756: dup_x1
      // 757: swap
      // 758: bipush 2
      // 759: swap
      // 75a: aastore
      // 75b: dup_x2
      // 75c: dup_x2
      // 75d: pop
      // 75e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 761: bipush 1
      // 762: swap
      // 763: aastore
      // 764: dup_x1
      // 765: swap
      // 766: bipush 0
      // 767: swap
      // 768: aastore
      // 769: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38695 ]
      // 76c: lload 3
      // 76d: invokedynamic º (Ljava/lang/Object;JJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 772: aload 25
      // 774: aload 5
      // 776: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38696 ]
      // 779: lload 3
      // 77a: invokedynamic Æ (JJ)Lnet/minecraft/class_1304; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38697 ]
      // 782: lload 3
      // 783: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 788: lload 14
      // 78a: dup2_x1
      // 78b: pop2
      // 78c: bipush 3
      // 78d: anewarray 256
      // 790: dup_x1
      // 791: swap
      // 792: bipush 2
      // 793: swap
      // 794: aastore
      // 795: dup_x2
      // 796: dup_x2
      // 797: pop
      // 798: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 79b: bipush 1
      // 79c: swap
      // 79d: aastore
      // 79e: dup_x1
      // 79f: swap
      // 7a0: bipush 0
      // 7a1: swap
      // 7a2: aastore
      // 7a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38698 ]
      // 7a6: lload 3
      // 7a7: invokedynamic º (Ljava/lang/Object;JJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7ac: aload 25
      // 7ae: aload 5
      // 7b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38699 ]
      // 7b3: lload 3
      // 7b4: invokedynamic û (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b9: lload 14
      // 7bb: dup2_x1
      // 7bc: pop2
      // 7bd: bipush 3
      // 7be: anewarray 256
      // 7c1: dup_x1
      // 7c2: swap
      // 7c3: bipush 2
      // 7c4: swap
      // 7c5: aastore
      // 7c6: dup_x2
      // 7c7: dup_x2
      // 7c8: pop
      // 7c9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7cc: bipush 1
      // 7cd: swap
      // 7ce: aastore
      // 7cf: dup_x1
      // 7d0: swap
      // 7d1: bipush 0
      // 7d2: swap
      // 7d3: aastore
      // 7d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38700 ]
      // 7d7: lload 3
      // 7d8: invokedynamic º (Ljava/lang/Object;JJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7dd: aload 25
      // 7df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38701 ]
      // 7e2: lload 3
      // 7e3: invokedynamic û (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e8: ifne 805
      // 7eb: goto 7f2
      // 7ee: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7f1: athrow
      // 7f2: aload 2
      // 7f3: aload 25
      // 7f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38702 ]
      // 7f8: lload 3
      // 7f9: invokedynamic T (Ljava/lang/Object;Ljava/util/List;JJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7fe: goto 805
      // 801: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 804: athrow
      // 805: aload 0
      // 806: lload 12
      // 808: aload 2
      // 809: bipush 2
      // 80a: anewarray 256
      // 80d: dup_x1
      // 80e: swap
      // 80f: bipush 1
      // 810: swap
      // 811: aastore
      // 812: dup_x2
      // 813: dup_x2
      // 814: pop
      // 815: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 818: bipush 0
      // 819: swap
      // 81a: aastore
      // 81b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38703 ]
      // 81e: lload 3
      // 81f: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 824: return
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
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast net/minecraft/class_1542
      // 007: astore 3
      // 008: dup
      // 009: bipush 1
      // 00a: aaload
      // 00b: checkcast dev/krypton/8u
      // 00e: astore 2
      // 00f: dup
      // 010: bipush 0
      // 011: aaload
      // 012: checkcast java/lang/Long
      // 015: invokevirtual java/lang/Long.longValue ()J
      // 018: lstore 4
      // 01a: pop
      // 01b: getstatic dev/krypton/6f.b J
      // 01e: lload 4
      // 020: lxor
      // 021: lstore 4
      // 023: lload 4
      // 025: dup2
      // 026: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38704 ]
      // 029: lxor
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38705 ]
      // 02d: land
      // 02e: lstore 6
      // 030: dup2
      // 031: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38706 ]
      // 034: lxor
      // 035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38707 ]
      // 038: land
      // 039: dup2
      // 03a: bipush 32
      // 03c: lushr
      // 03d: l2i
      // 03e: istore 8
      // 040: dup2
      // 041: bipush 32
      // 043: lshl
      // 044: bipush 48
      // 046: lushr
      // 047: l2i
      // 048: istore 9
      // 04a: dup2
      // 04b: bipush 48
      // 04d: lshl
      // 04e: bipush 48
      // 050: lushr
      // 051: l2i
      // 052: istore 10
      // 054: pop2
      // 055: pop2
      // 056: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 059: astore 11
      // 05b: aload 3
      // 05c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38708 ]
      // 05f: lload 4
      // 061: invokedynamic û (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: astore 12
      // 068: aload 11
      // 06a: ifnonnull 0aa
      // 06d: aload 12
      // 06f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38709 ]
      // 072: lload 4
      // 074: invokedynamic û (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: ifeq 089
      // 07c: goto 083
      // 07f: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 082: athrow
      // 083: bipush 0
      // 084: ireturn
      // 085: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 088: athrow
      // 089: aload 2
      // 08a: lload 4
      // 08c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38710 ]
      // 08f: lcmp
      // 090: ifge 0f9
      // 093: aload 11
      // 095: ifnonnull 0f9
      // 098: aload 3
      // 099: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38711 ]
      // 09c: lload 4
      // 09e: invokedynamic T (Ljava/lang/Object;Lnet/minecraft/class_1297;JJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: goto 0aa
      // 0a6: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a9: athrow
      // 0aa: aload 2
      // 0ab: lload 4
      // 0ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38712 ]
      // 0b0: lcmp
      // 0b1: ifgt 0d1
      // 0b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38713 ]
      // 0b7: lload 4
      // 0b9: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: aload 12
      // 0c0: if_acmpeq 0f8
      // 0c3: aload 2
      // 0c4: aload 12
      // 0c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38714 ]
      // 0c9: lload 4
      // 0cb: invokedynamic T (Ljava/lang/Object;Lnet/minecraft/class_1799;JJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: aload 2
      // 0d1: aload 12
      // 0d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38715 ]
      // 0d6: lload 4
      // 0d8: invokedynamic û (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38716 ]
      // 0e0: lload 4
      // 0e2: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38717 ]
      // 0ea: lload 4
      // 0ec: invokedynamic T (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: goto 0f8
      // 0f4: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0f7: athrow
      // 0f8: aload 2
      // 0f9: aload 0
      // 0fa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38718 ]
      // 0fd: lload 4
      // 0ff: invokedynamic ç (Ljava/lang/Object;JJ)Ldev/krypton/4T; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: iload 8
      // 106: iload 9
      // 108: iload 10
      // 10a: i2s
      // 10b: bipush 3
      // 10c: anewarray 256
      // 10f: dup_x1
      // 110: swap
      // 111: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 114: bipush 2
      // 115: swap
      // 116: aastore
      // 117: dup_x1
      // 118: swap
      // 119: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 11c: bipush 1
      // 11d: swap
      // 11e: aastore
      // 11f: dup_x1
      // 120: swap
      // 121: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 124: bipush 0
      // 125: swap
      // 126: aastore
      // 127: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38719 ]
      // 12a: lload 4
      // 12c: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38720 ]
      // 134: lload 4
      // 136: invokedynamic T (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: aload 11
      // 13d: ifnonnull 219
      // 140: aload 12
      // 142: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38721 ]
      // 145: lload 4
      // 147: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: bipush 1
      // 14d: if_icmple 1f9
      // 150: goto 157
      // 153: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 156: athrow
      // 157: aload 12
      // 159: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38722 ]
      // 15c: lload 4
      // 15e: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: istore 13
      // 165: aload 11
      // 167: ifnonnull 1e0
      // 16a: iload 13
      // 16c: aload 2
      // 16d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38723 ]
      // 170: lload 4
      // 172: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: if_icmpeq 1ca
      // 17a: goto 181
      // 17d: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 180: athrow
      // 181: aload 2
      // 182: iload 13
      // 184: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38724 ]
      // 187: lload 4
      // 189: invokedynamic T (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e: aload 2
      // 18f: new java/lang/StringBuilder
      // 192: dup
      // 193: invokespecial java/lang/StringBuilder.<init> ()V
      // 196: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 22749 ]
      // 199: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38725 ]
      // 19c: lload 4
      // 19e: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a3: iload 13
      // 1a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38726 ]
      // 1a8: lload 4
      // 1aa: invokedynamic û (Ljava/lang/Object;IJJ)Ljava/lang/StringBuilder; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38727 ]
      // 1b2: lload 4
      // 1b4: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38728 ]
      // 1bc: lload 4
      // 1be: invokedynamic T (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c3: goto 1ca
      // 1c6: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1c9: athrow
      // 1ca: aload 2
      // 1cb: aload 2
      // 1cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38729 ]
      // 1cf: lload 4
      // 1d1: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38730 ]
      // 1d9: lload 4
      // 1db: invokedynamic T (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e0: aload 2
      // 1e1: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4571 ]
      // 1e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38731 ]
      // 1e7: lload 4
      // 1e9: lxor
      // 1ea: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38732 ]
      // 1f2: lload 4
      // 1f4: invokedynamic T (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f9: aload 0
      // 1fa: lload 6
      // 1fc: aload 2
      // 1fd: bipush 2
      // 1fe: anewarray 256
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
      // 20f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38733 ]
      // 212: lload 4
      // 214: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 219: bipush 1
      // 21a: ireturn
   }

   private void _K/* $VF was: 7K*/(Object[] var1) {
      int var2 = (Integer)var1[4];
      int var3 = (Integer)var1[1];
      8u var6 = (8u)var1[0];
      int var4 = (Integer)var1[2];
      long var8 = ((long)var3 << 32 | (long)var4 << 48 >>> 32 | (long)var2 << 48 >>> 48) ^ b;
      long var10 = (var8 ^ (long)Constants.cl<"c",38734>()) & (long)Constants.cl<"c",38735>();
      long var12 = (var8 ^ (long)Constants.cl<"c",38736>()) & (long)Constants.cl<"c",38737>();
      long var10001 = (var8 ^ (long)Constants.cl<"c",38738>()) & (long)Constants.cl<"c",38739>();
      int var14 = (int)(var10001 >>> 32);
      int var15 = (int)(var10001 << 32 >>> 48);
      int var16 = (int)(var10001 << 48 >>> 48);
      0Z[] var17 = 7G.1();
      class_1952 var18 = ((6D)e<"û">((class_2636)var1[3], (long)Constants.cl<"c",38740>(), var8)).getSpawnEntry();

      label20: {
         try {
            if (var17 != null) {
               return;
            }

            if (var18 == e<"ç">(var6, (long)Constants.cl<"c",38741>(), var8)) {
               break label20;
            }
         } catch (2Q var20) {
            throw a(var20);
         }

         e<"T">(var6, var18, (long)Constants.cl<"c",38742>(), var8);
         Optional var19 = e<"û">(
            e<"û">(var18, (long)Constants.cl<"c",38743>(), var8),
            a<"q">((int)Constants.ci<"c",4572>(), (long)Constants.cl<"c",38744>() ^ var8),
            (long)Constants.cl<"c",38745>(),
            var8
         );
         e<"T">(
            var6,
            e<"û">(
               e<"û">(
                  e<"û">(
                     new StringBuilder(), a<"q">((int)Constants.ci<"c",4573>(), (long)Constants.cl<"c",38746>() ^ var8), (long)Constants.cl<"c",38747>(), var8
                  ),
                  (String)e<"û">(
                     e<"û">(var19, 96::5, (long)Constants.cl<"c",38748>(), var8),
                     a<"q">((int)Constants.ci<"c",4574>(), (long)Constants.cl<"c",38749>() ^ var8),
                     (long)Constants.cl<"c",38750>(),
                     var8
                  ),
                  (long)Constants.cl<"c",38751>(),
                  var8
               ),
               (long)Constants.cl<"c",38752>(),
               var8
            ),
            (long)Constants.cl<"c",38753>(),
            var8
         );
      }

      e<"T">(var6, e<"ç">(var6, (long)Constants.cl<"c",38754>(), var8), (long)Constants.cl<"c",38755>(), var8);
      4T var21 = e<"ç">(this, (long)Constants.cl<"c",38756>(), var8);
      Object[] var10006 = new Object[]{null, null, Integer.valueOf((short)var16)};
      var10006[1] = var15;
      var10006[0] = var14;
      e<"T">(var6, e<"û">(var21, var10006, (long)Constants.cl<"c",38757>(), var8), (long)Constants.cl<"c",38758>(), var8);
      e<"T">(var6, (class_2338)var1[5], (long)Constants.cl<"c",38759>(), var8);
      e<"û">(this, new Object[]{var12, var6}, (long)Constants.cl<"c",38760>(), var8);
   }

   private void _J/* $VF was: 8J*/(Object[] param1) {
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
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast dev/krypton/8u
      // 007: astore 2
      // 008: dup
      // 009: bipush 0
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 3
      // 012: pop
      // 013: getstatic dev/krypton/6f.b J
      // 016: lload 3
      // 017: lxor
      // 018: lstore 3
      // 019: lload 3
      // 01a: dup2
      // 01b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38761 ]
      // 01e: lxor
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38762 ]
      // 022: land
      // 023: lstore 5
      // 025: dup2
      // 026: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38763 ]
      // 029: lxor
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38764 ]
      // 02d: land
      // 02e: lstore 7
      // 030: dup2
      // 031: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38765 ]
      // 034: lxor
      // 035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38766 ]
      // 038: land
      // 039: lstore 9
      // 03b: dup2
      // 03c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38767 ]
      // 03f: lxor
      // 040: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38768 ]
      // 043: land
      // 044: lstore 11
      // 046: dup2
      // 047: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38769 ]
      // 04a: lxor
      // 04b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38770 ]
      // 04e: land
      // 04f: lstore 13
      // 051: dup2
      // 052: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38771 ]
      // 055: lxor
      // 056: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38772 ]
      // 059: land
      // 05a: lstore 15
      // 05c: pop2
      // 05d: aload 2
      // 05e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4575 ]
      // 061: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38773 ]
      // 064: lload 3
      // 065: lxor
      // 066: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: lload 5
      // 06d: bipush 1
      // 06e: anewarray 256
      // 071: dup_x2
      // 072: dup_x2
      // 073: pop
      // 074: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 077: bipush 0
      // 078: swap
      // 079: aastore
      // 07a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38774 ]
      // 07d: lload 3
      // 07e: invokedynamic º (Ljava/lang/Object;JJ)Ldev/krypton/0M; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: bipush 0
      // 084: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2282 ]
      // 087: lload 15
      // 089: bipush 3
      // 08a: anewarray 256
      // 08d: dup_x2
      // 08e: dup_x2
      // 08f: pop
      // 090: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 093: bipush 2
      // 094: swap
      // 095: aastore
      // 096: dup_x2
      // 097: dup_x2
      // 098: pop
      // 099: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 09c: bipush 1
      // 09d: swap
      // 09e: aastore
      // 09f: dup_x1
      // 0a0: swap
      // 0a1: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0a4: bipush 0
      // 0a5: swap
      // 0a6: aastore
      // 0a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38775 ]
      // 0aa: lload 3
      // 0ab: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38776 ]
      // 0b3: lload 3
      // 0b4: invokedynamic º (DJJ)D bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: d2i
      // 0ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38777 ]
      // 0bd: lload 3
      // 0be: invokedynamic º (IIJJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38778 ]
      // 0c6: lload 3
      // 0c7: invokedynamic T (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 0cf: aload 2
      // 0d0: aload 2
      // 0d1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38779 ]
      // 0d4: lload 3
      // 0d5: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: bipush 4
      // 0db: iadd
      // 0dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38780 ]
      // 0df: lload 3
      // 0e0: invokedynamic T (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: astore 17
      // 0e7: aload 2
      // 0e8: aload 2
      // 0e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38781 ]
      // 0ec: lload 3
      // 0ed: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4576 ]
      // 0f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38782 ]
      // 0f8: lload 3
      // 0f9: lxor
      // 0fa: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: iadd
      // 100: aload 2
      // 101: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38783 ]
      // 104: lload 3
      // 105: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4577 ]
      // 10d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38784 ]
      // 110: lload 3
      // 111: lxor
      // 112: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: iadd
      // 118: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38785 ]
      // 11b: lload 3
      // 11c: invokedynamic º (IIJJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4578 ]
      // 124: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38786 ]
      // 127: lload 3
      // 128: lxor
      // 129: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38787 ]
      // 131: lload 3
      // 132: invokedynamic º (IIJJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38788 ]
      // 13a: lload 3
      // 13b: invokedynamic T (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: lload 9
      // 142: bipush 1
      // 143: anewarray 256
      // 146: dup_x2
      // 147: dup_x2
      // 148: pop
      // 149: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 14c: bipush 0
      // 14d: swap
      // 14e: aastore
      // 14f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38789 ]
      // 152: lload 3
      // 153: invokedynamic º (Ljava/lang/Object;JJ)J bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158: lstore 18
      // 15a: lload 18
      // 15c: aload 2
      // 15d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38790 ]
      // 160: lload 3
      // 161: invokedynamic ç (Ljava/lang/Object;JJ)J bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: lcmp
      // 167: aload 17
      // 169: ifnonnull 177
      // 16c: ifeq 17a
      // 16f: goto 176
      // 172: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 175: athrow
      // 176: bipush 1
      // 177: goto 17b
      // 17a: bipush 0
      // 17b: istore 20
      // 17d: lload 3
      // 17e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38791 ]
      // 181: lcmp
      // 182: ifge 196
      // 185: aload 2
      // 186: aload 17
      // 188: ifnonnull 1f0
      // 18b: lload 18
      // 18d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38792 ]
      // 190: lload 3
      // 191: invokedynamic T (Ljava/lang/Object;JJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 196: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38793 ]
      // 199: lload 3
      // 19a: lcmp
      // 19b: iflt 1e8
      // 19e: iload 20
      // 1a0: ifne 1d4
      // 1a3: goto 1aa
      // 1a6: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1a9: athrow
      // 1aa: aload 2
      // 1ab: aload 17
      // 1ad: ifnonnull 1f0
      // 1b0: goto 1b7
      // 1b3: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1b6: athrow
      // 1b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38794 ]
      // 1ba: lload 3
      // 1bb: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c0: aload 2
      // 1c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38795 ]
      // 1c4: lload 3
      // 1c5: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ca: if_acmpeq 223
      // 1cd: goto 1d4
      // 1d0: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1d3: athrow
      // 1d4: aload 2
      // 1d5: aload 2
      // 1d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38796 ]
      // 1d9: lload 3
      // 1da: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38797 ]
      // 1e2: lload 3
      // 1e3: invokedynamic T (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e8: aload 2
      // 1e9: goto 1f0
      // 1ec: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1ef: athrow
      // 1f0: aload 0
      // 1f1: aload 2
      // 1f2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38798 ]
      // 1f5: lload 3
      // 1f6: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fb: lload 7
      // 1fd: dup2_x1
      // 1fe: pop2
      // 1ff: bipush 2
      // 200: anewarray 256
      // 203: dup_x1
      // 204: swap
      // 205: bipush 1
      // 206: swap
      // 207: aastore
      // 208: dup_x2
      // 209: dup_x2
      // 20a: pop
      // 20b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 20e: bipush 0
      // 20f: swap
      // 210: aastore
      // 211: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38799 ]
      // 214: lload 3
      // 215: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38800 ]
      // 21d: lload 3
      // 21e: invokedynamic T (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 223: iload 20
      // 225: ifne 252
      // 228: aload 2
      // 229: aload 17
      // 22b: ifnonnull 26e
      // 22e: goto 235
      // 231: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 234: athrow
      // 235: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38801 ]
      // 238: lload 3
      // 239: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23e: aload 2
      // 23f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38802 ]
      // 242: lload 3
      // 243: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 248: if_acmpeq 2a1
      // 24b: goto 252
      // 24e: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 251: athrow
      // 252: aload 2
      // 253: aload 2
      // 254: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38803 ]
      // 257: lload 3
      // 258: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38804 ]
      // 260: lload 3
      // 261: invokedynamic T (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 266: aload 2
      // 267: goto 26e
      // 26a: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 26d: athrow
      // 26e: aload 0
      // 26f: aload 2
      // 270: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38805 ]
      // 273: lload 3
      // 274: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 279: lload 7
      // 27b: dup2_x1
      // 27c: pop2
      // 27d: bipush 2
      // 27e: anewarray 256
      // 281: dup_x1
      // 282: swap
      // 283: bipush 1
      // 284: swap
      // 285: aastore
      // 286: dup_x2
      // 287: dup_x2
      // 288: pop
      // 289: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 28c: bipush 0
      // 28d: swap
      // 28e: aastore
      // 28f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38806 ]
      // 292: lload 3
      // 293: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 298: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38807 ]
      // 29b: lload 3
      // 29c: invokedynamic T (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a1: iload 20
      // 2a3: ifne 2d0
      // 2a6: aload 2
      // 2a7: aload 17
      // 2a9: ifnonnull 2ec
      // 2ac: goto 2b3
      // 2af: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2b2: athrow
      // 2b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38808 ]
      // 2b6: lload 3
      // 2b7: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bc: aload 2
      // 2bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38809 ]
      // 2c0: lload 3
      // 2c1: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c6: if_acmpeq 31f
      // 2c9: goto 2d0
      // 2cc: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2cf: athrow
      // 2d0: aload 2
      // 2d1: aload 2
      // 2d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38810 ]
      // 2d5: lload 3
      // 2d6: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2db: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38811 ]
      // 2de: lload 3
      // 2df: invokedynamic T (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e4: aload 2
      // 2e5: goto 2ec
      // 2e8: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2eb: athrow
      // 2ec: aload 0
      // 2ed: aload 2
      // 2ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38812 ]
      // 2f1: lload 3
      // 2f2: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f7: lload 7
      // 2f9: dup2_x1
      // 2fa: pop2
      // 2fb: bipush 2
      // 2fc: anewarray 256
      // 2ff: dup_x1
      // 300: swap
      // 301: bipush 1
      // 302: swap
      // 303: aastore
      // 304: dup_x2
      // 305: dup_x2
      // 306: pop
      // 307: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 30a: bipush 0
      // 30b: swap
      // 30c: aastore
      // 30d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38813 ]
      // 310: lload 3
      // 311: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 316: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38814 ]
      // 319: lload 3
      // 31a: invokedynamic T (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31f: iload 20
      // 321: ifne 34e
      // 324: aload 2
      // 325: aload 17
      // 327: ifnonnull 36a
      // 32a: goto 331
      // 32d: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 330: athrow
      // 331: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38815 ]
      // 334: lload 3
      // 335: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33a: aload 2
      // 33b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38816 ]
      // 33e: lload 3
      // 33f: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 344: if_acmpeq 39d
      // 347: goto 34e
      // 34a: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 34d: athrow
      // 34e: aload 2
      // 34f: aload 2
      // 350: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38817 ]
      // 353: lload 3
      // 354: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 359: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38818 ]
      // 35c: lload 3
      // 35d: invokedynamic T (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 362: aload 2
      // 363: goto 36a
      // 366: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 369: athrow
      // 36a: aload 0
      // 36b: aload 2
      // 36c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38819 ]
      // 36f: lload 3
      // 370: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 375: lload 7
      // 377: dup2_x1
      // 378: pop2
      // 379: bipush 2
      // 37a: anewarray 256
      // 37d: dup_x1
      // 37e: swap
      // 37f: bipush 1
      // 380: swap
      // 381: aastore
      // 382: dup_x2
      // 383: dup_x2
      // 384: pop
      // 385: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 388: bipush 0
      // 389: swap
      // 38a: aastore
      // 38b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38820 ]
      // 38e: lload 3
      // 38f: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 394: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38821 ]
      // 397: lload 3
      // 398: invokedynamic T (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39d: iload 20
      // 39f: ifne 3cc
      // 3a2: aload 2
      // 3a3: aload 17
      // 3a5: ifnonnull 41c
      // 3a8: goto 3af
      // 3ab: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3ae: athrow
      // 3af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38822 ]
      // 3b2: lload 3
      // 3b3: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b8: aload 2
      // 3b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38823 ]
      // 3bc: lload 3
      // 3bd: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c2: if_acmpeq 41b
      // 3c5: goto 3cc
      // 3c8: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3cb: athrow
      // 3cc: aload 2
      // 3cd: aload 2
      // 3ce: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38824 ]
      // 3d1: lload 3
      // 3d2: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38825 ]
      // 3da: lload 3
      // 3db: invokedynamic T (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e0: aload 2
      // 3e1: aload 0
      // 3e2: aload 2
      // 3e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38826 ]
      // 3e6: lload 3
      // 3e7: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ec: lload 11
      // 3ee: dup2_x1
      // 3ef: pop2
      // 3f0: bipush 2
      // 3f1: anewarray 256
      // 3f4: dup_x1
      // 3f5: swap
      // 3f6: bipush 1
      // 3f7: swap
      // 3f8: aastore
      // 3f9: dup_x2
      // 3fa: dup_x2
      // 3fb: pop
      // 3fc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3ff: bipush 0
      // 400: swap
      // 401: aastore
      // 402: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38827 ]
      // 405: lload 3
      // 406: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38828 ]
      // 40e: lload 3
      // 40f: invokedynamic T (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 414: goto 41b
      // 417: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 41a: athrow
      // 41b: aload 2
      // 41c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38829 ]
      // 41f: lload 3
      // 420: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 425: aload 2
      // 426: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38830 ]
      // 429: lload 3
      // 42a: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42f: aload 2
      // 430: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38831 ]
      // 433: lload 3
      // 434: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 439: aload 2
      // 43a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38832 ]
      // 43d: lload 3
      // 43e: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 443: lload 13
      // 445: dup2_x1
      // 446: pop2
      // 447: bipush 5
      // 448: anewarray 256
      // 44b: dup_x1
      // 44c: swap
      // 44d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 450: bipush 4
      // 451: swap
      // 452: aastore
      // 453: dup_x2
      // 454: dup_x2
      // 455: pop
      // 456: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 459: bipush 3
      // 45a: swap
      // 45b: aastore
      // 45c: dup_x1
      // 45d: swap
      // 45e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 461: bipush 2
      // 462: swap
      // 463: aastore
      // 464: dup_x1
      // 465: swap
      // 466: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 469: bipush 1
      // 46a: swap
      // 46b: aastore
      // 46c: dup_x1
      // 46d: swap
      // 46e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 471: bipush 0
      // 472: swap
      // 473: aastore
      // 474: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38833 ]
      // 477: lload 3
      // 478: invokedynamic º (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47d: istore 21
      // 47f: aload 2
      // 480: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38834 ]
      // 483: lload 3
      // 484: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 489: istore 22
      // 48b: aload 2
      // 48c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4579 ]
      // 48f: lload 3
      // 490: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38835 ]
      // 493: lcmp
      // 494: ifge 4a9
      // 497: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38836 ]
      // 49a: lload 3
      // 49b: lxor
      // 49c: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a1: iload 22
      // 4a3: aload 17
      // 4a5: ifnonnull 4cc
      // 4a8: iadd
      // 4a9: iload 21
      // 4ab: ifle 4cf
      // 4ae: goto 4b5
      // 4b1: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4b4: athrow
      // 4b5: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4580 ]
      // 4b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38837 ]
      // 4bb: lload 3
      // 4bc: lxor
      // 4bd: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c2: iload 21
      // 4c4: iadd
      // 4c5: goto 4cc
      // 4c8: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4cb: athrow
      // 4cc: goto 4d0
      // 4cf: bipush 0
      // 4d0: iadd
      // 4d1: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4581 ]
      // 4d4: lload 3
      // 4d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38838 ]
      // 4d8: lcmp
      // 4d9: ifgt 50a
      // 4dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38839 ]
      // 4df: lload 3
      // 4e0: lxor
      // 4e1: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e6: aload 17
      // 4e8: ifnonnull 528
      // 4eb: iadd
      // 4ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38840 ]
      // 4ef: lload 3
      // 4f0: invokedynamic T (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f5: aload 2
      // 4f6: aload 2
      // 4f7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38841 ]
      // 4fa: lload 3
      // 4fb: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 500: aload 2
      // 501: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38842 ]
      // 504: lload 3
      // 505: invokedynamic ç (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50a: ifeq 52b
      // 50d: goto 514
      // 510: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 513: athrow
      // 514: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4582 ]
      // 517: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38843 ]
      // 51a: lload 3
      // 51b: lxor
      // 51c: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 521: goto 528
      // 524: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 527: athrow
      // 528: goto 52c
      // 52b: bipush 0
      // 52c: iadd
      // 52d: aload 17
      // 52f: ifnonnull 6bc
      // 532: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38844 ]
      // 535: lload 3
      // 536: invokedynamic T (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38845 ]
      // 53e: lload 3
      // 53f: lcmp
      // 540: iflt 6b3
      // 543: aload 2
      // 544: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38846 ]
      // 547: lload 3
      // 548: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54d: ifnull 674
      // 550: goto 557
      // 553: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 556: athrow
      // 557: aload 2
      // 558: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38847 ]
      // 55b: lload 3
      // 55c: lload 3
      // 55d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38848 ]
      // 560: lcmp
      // 561: ifge 797
      // 564: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 569: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38849 ]
      // 56c: lload 3
      // 56d: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 572: istore 23
      // 574: aload 17
      // 576: aload 2
      // 577: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4583 ]
      // 57a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38850 ]
      // 57d: lload 3
      // 57e: lxor
      // 57f: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 584: iload 23
      // 586: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4584 ]
      // 589: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38851 ]
      // 58c: lload 3
      // 58d: lxor
      // 58e: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 593: imul
      // 594: iadd
      // 595: iload 23
      // 597: bipush 1
      // 598: isub
      // 599: bipush 2
      // 59a: imul
      // 59b: iadd
      // 59c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38852 ]
      // 59f: lload 3
      // 5a0: invokedynamic T (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a5: aload 2
      // 5a6: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4585 ]
      // 5a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38853 ]
      // 5ac: lload 3
      // 5ad: lxor
      // 5ae: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38854 ]
      // 5b6: lload 3
      // 5b7: invokedynamic T (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5bc: aload 2
      // 5bd: aload 2
      // 5be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38855 ]
      // 5c1: lload 3
      // 5c2: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c7: aload 2
      // 5c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38856 ]
      // 5cb: lload 3
      // 5cc: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38857 ]
      // 5d4: lload 3
      // 5d5: invokedynamic º (IIJJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38858 ]
      // 5dd: lload 3
      // 5de: invokedynamic T (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e3: aload 2
      // 5e4: aload 2
      // 5e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38859 ]
      // 5e8: lload 3
      // 5e9: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ee: aload 2
      // 5ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38860 ]
      // 5f2: lload 3
      // 5f3: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f8: isub
      // 5f9: bipush 2
      // 5fa: idiv
      // 5fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38861 ]
      // 5fe: lload 3
      // 5ff: invokedynamic T (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 604: aload 2
      // 605: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4586 ]
      // 608: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38862 ]
      // 60b: lload 3
      // 60c: lxor
      // 60d: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 612: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38863 ]
      // 615: lload 3
      // 616: invokedynamic T (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61b: aload 2
      // 61c: aload 2
      // 61d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38864 ]
      // 620: lload 3
      // 621: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 626: aload 2
      // 627: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38865 ]
      // 62a: lload 3
      // 62b: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 630: isub
      // 631: bipush 2
      // 632: idiv
      // 633: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38866 ]
      // 636: lload 3
      // 637: invokedynamic T (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63c: aload 2
      // 63d: aload 2
      // 63e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38867 ]
      // 641: lload 3
      // 642: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 647: bipush 3
      // 648: iadd
      // 649: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38868 ]
      // 64c: lload 3
      // 64d: invokedynamic T (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 652: aload 2
      // 653: aload 2
      // 654: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38869 ]
      // 657: lload 3
      // 658: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65d: aload 2
      // 65e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38870 ]
      // 661: lload 3
      // 662: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 667: iadd
      // 668: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38871 ]
      // 66b: lload 3
      // 66c: invokedynamic T (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 671: ifnull 6c5
      // 674: aload 2
      // 675: aload 2
      // 676: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38872 ]
      // 679: lload 3
      // 67a: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38873 ]
      // 682: lload 3
      // 683: invokedynamic T (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 688: aload 2
      // 689: aload 2
      // 68a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38874 ]
      // 68d: lload 3
      // 68e: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 693: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38875 ]
      // 696: lload 3
      // 697: invokedynamic T (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69c: aload 2
      // 69d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4587 ]
      // 6a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38876 ]
      // 6a3: lload 3
      // 6a4: lxor
      // 6a5: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38877 ]
      // 6ad: lload 3
      // 6ae: invokedynamic T (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b3: aload 2
      // 6b4: bipush 0
      // 6b5: goto 6bc
      // 6b8: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6bb: athrow
      // 6bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38878 ]
      // 6bf: lload 3
      // 6c0: invokedynamic T (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c5: aload 2
      // 6c6: aload 2
      // 6c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38879 ]
      // 6ca: lload 3
      // 6cb: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d0: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4588 ]
      // 6d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38880 ]
      // 6d6: lload 3
      // 6d7: lxor
      // 6d8: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6dd: iadd
      // 6de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38881 ]
      // 6e1: lload 3
      // 6e2: invokedynamic T (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e7: aload 2
      // 6e8: aload 2
      // 6e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38882 ]
      // 6ec: lload 3
      // 6ed: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f2: aload 2
      // 6f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38883 ]
      // 6f6: lload 3
      // 6f7: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6fc: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4589 ]
      // 6ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38884 ]
      // 702: lload 3
      // 703: lxor
      // 704: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 709: isub
      // 70a: bipush 2
      // 70b: idiv
      // 70c: iadd
      // 70d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38885 ]
      // 710: lload 3
      // 711: invokedynamic T (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 716: aload 2
      // 717: aload 2
      // 718: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38886 ]
      // 71b: lload 3
      // 71c: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 721: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4590 ]
      // 724: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38887 ]
      // 727: lload 3
      // 728: lxor
      // 729: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72e: iadd
      // 72f: bipush 5
      // 730: iadd
      // 731: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38888 ]
      // 734: lload 3
      // 735: invokedynamic T (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73a: aload 2
      // 73b: aload 2
      // 73c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38889 ]
      // 73f: lload 3
      // 740: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 745: aload 2
      // 746: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38890 ]
      // 749: lload 3
      // 74a: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74f: aload 2
      // 750: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38891 ]
      // 753: lload 3
      // 754: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 759: isub
      // 75a: bipush 2
      // 75b: idiv
      // 75c: iadd
      // 75d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38892 ]
      // 760: lload 3
      // 761: invokedynamic T (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 766: aload 2
      // 767: aload 2
      // 768: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38893 ]
      // 76b: lload 3
      // 76c: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 771: aload 2
      // 772: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38894 ]
      // 775: lload 3
      // 776: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77b: aload 2
      // 77c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38895 ]
      // 77f: lload 3
      // 780: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 785: isub
      // 786: bipush 2
      // 787: idiv
      // 788: iadd
      // 789: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38896 ]
      // 78c: lload 3
      // 78d: invokedynamic T (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 792: aload 2
      // 793: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38897 ]
      // 796: lload 3
      // 797: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79c: iload 22
      // 79e: iadd
      // 79f: istore 23
      // 7a1: iload 21
      // 7a3: aload 17
      // 7a5: ifnonnull 7d3
      // 7a8: ifle 7b5
      // 7ab: goto 7b2
      // 7ae: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7b1: athrow
      // 7b2: iinc 23 6
      // 7b5: aload 2
      // 7b6: lload 3
      // 7b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38898 ]
      // 7ba: lcmp
      // 7bb: ifgt 7f4
      // 7be: aload 17
      // 7c0: ifnonnull 7f4
      // 7c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38899 ]
      // 7c6: lload 3
      // 7c7: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7cc: goto 7d3
      // 7cf: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7d2: athrow
      // 7d3: ifle 7f3
      // 7d6: aload 2
      // 7d7: iload 23
      // 7d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38900 ]
      // 7dc: lload 3
      // 7dd: invokedynamic T (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e2: iload 23
      // 7e4: aload 2
      // 7e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38901 ]
      // 7e8: lload 3
      // 7e9: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7ee: bipush 3
      // 7ef: iadd
      // 7f0: iadd
      // 7f1: istore 23
      // 7f3: aload 2
      // 7f4: aload 17
      // 7f6: lload 3
      // 7f7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38902 ]
      // 7fa: lcmp
      // 7fb: ifgt 834
      // 7fe: ifnonnull 832
      // 801: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38903 ]
      // 804: lload 3
      // 805: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80a: ifle 831
      // 80d: goto 814
      // 810: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 813: athrow
      // 814: aload 2
      // 815: iload 23
      // 817: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38904 ]
      // 81a: lload 3
      // 81b: invokedynamic T (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 820: iload 23
      // 822: aload 2
      // 823: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38905 ]
      // 826: lload 3
      // 827: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82c: bipush 3
      // 82d: iadd
      // 82e: iadd
      // 82f: istore 23
      // 831: aload 2
      // 832: aload 17
      // 834: lload 3
      // 835: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38906 ]
      // 838: lcmp
      // 839: ifgt 872
      // 83c: ifnonnull 870
      // 83f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38907 ]
      // 842: lload 3
      // 843: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 848: ifle 86f
      // 84b: goto 852
      // 84e: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 851: athrow
      // 852: aload 2
      // 853: iload 23
      // 855: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38908 ]
      // 858: lload 3
      // 859: invokedynamic T (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85e: iload 23
      // 860: aload 2
      // 861: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38909 ]
      // 864: lload 3
      // 865: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86a: bipush 3
      // 86b: iadd
      // 86c: iadd
      // 86d: istore 23
      // 86f: aload 2
      // 870: aload 17
      // 872: ifnonnull 8df
      // 875: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38910 ]
      // 878: lload 3
      // 879: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87e: ifle 89b
      // 881: goto 888
      // 884: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 887: athrow
      // 888: aload 2
      // 889: iload 23
      // 88b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38911 ]
      // 88e: lload 3
      // 88f: invokedynamic T (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 894: goto 89b
      // 897: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 89a: athrow
      // 89b: aload 2
      // 89c: aload 2
      // 89d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38912 ]
      // 8a0: lload 3
      // 8a1: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a6: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4591 ]
      // 8a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38913 ]
      // 8ac: lload 3
      // 8ad: lxor
      // 8ae: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b3: iadd
      // 8b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38914 ]
      // 8b7: lload 3
      // 8b8: invokedynamic T (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8bd: aload 2
      // 8be: aload 2
      // 8bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38915 ]
      // 8c2: lload 3
      // 8c3: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c8: aload 2
      // 8c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38916 ]
      // 8cc: lload 3
      // 8cd: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d2: iadd
      // 8d3: bipush 2
      // 8d4: iadd
      // 8d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38917 ]
      // 8d8: lload 3
      // 8d9: invokedynamic T (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8de: aload 2
      // 8df: aload 2
      // 8e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38918 ]
      // 8e3: lload 3
      // 8e4: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e9: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4592 ]
      // 8ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38919 ]
      // 8ef: lload 3
      // 8f0: lxor
      // 8f1: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f6: isub
      // 8f7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38920 ]
      // 8fa: lload 3
      // 8fb: invokedynamic T (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 900: return
   }

   private int _/* $VF was: 3*/(Object[] param1) {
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
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/String
      // 11: astore 4
      // 13: pop
      // 14: getstatic dev/krypton/6f.b J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: lload 2
      // 1b: dup2
      // 1c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38921 ]
      // 1f: lxor
      // 20: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38922 ]
      // 23: land
      // 24: lstore 5
      // 26: pop2
      // 27: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 2a: astore 7
      // 2c: aload 4
      // 2e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38923 ]
      // 31: lload 2
      // 32: invokedynamic û (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: aload 7
      // 39: ifnonnull 6e
      // 3c: ifeq 4e
      // 3f: goto 46
      // 42: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 45: athrow
      // 46: bipush 0
      // 47: goto 7c
      // 4a: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4d: athrow
      // 4e: aload 0
      // 4f: lload 5
      // 51: aload 4
      // 53: bipush 2
      // 54: anewarray 256
      // 57: dup_x1
      // 58: swap
      // 59: bipush 1
      // 5a: swap
      // 5b: aastore
      // 5c: dup_x2
      // 5d: dup_x2
      // 5e: pop
      // 5f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 62: bipush 0
      // 63: swap
      // 64: aastore
      // 65: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38924 ]
      // 68: lload 2
      // 69: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4593 ]
      // 71: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38925 ]
      // 74: lload 2
      // 75: lxor
      // 76: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: iadd
      // 7c: ireturn
   }

   private static int _/* $VF was: 9*/(Object[] param0) {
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
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 6
      // 00c: dup
      // 00d: bipush 3
      // 00e: aaload
      // 00f: checkcast java/lang/Long
      // 012: invokevirtual java/lang/Long.longValue ()J
      // 015: lstore 2
      // 016: dup
      // 017: bipush 2
      // 018: aaload
      // 019: checkcast java/lang/Integer
      // 01c: invokevirtual java/lang/Integer.intValue ()I
      // 01f: istore 5
      // 021: dup
      // 022: bipush 0
      // 023: aaload
      // 024: checkcast java/lang/Integer
      // 027: invokevirtual java/lang/Integer.intValue ()I
      // 02a: istore 1
      // 02b: dup
      // 02c: bipush 4
      // 02d: aaload
      // 02e: checkcast java/lang/Integer
      // 031: invokevirtual java/lang/Integer.intValue ()I
      // 034: istore 4
      // 036: pop
      // 037: getstatic dev/krypton/6f.b J
      // 03a: lload 2
      // 03b: lxor
      // 03c: lstore 2
      // 03d: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 040: astore 7
      // 042: bipush 0
      // 043: istore 8
      // 045: iload 1
      // 046: aload 7
      // 048: ifnonnull 05d
      // 04b: ifle 05b
      // 04e: goto 055
      // 051: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 054: athrow
      // 055: iload 8
      // 057: iload 1
      // 058: iadd
      // 059: istore 8
      // 05b: iload 6
      // 05d: aload 7
      // 05f: lload 2
      // 060: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38926 ]
      // 063: lcmp
      // 064: ifgt 09d
      // 067: ifnonnull 09b
      // 06a: ifle 099
      // 06d: goto 074
      // 070: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 073: athrow
      // 074: iload 8
      // 076: iload 8
      // 078: aload 7
      // 07a: ifnonnull 08f
      // 07d: goto 084
      // 080: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 083: athrow
      // 084: ifle 092
      // 087: goto 08e
      // 08a: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 08d: athrow
      // 08e: bipush 3
      // 08f: goto 093
      // 092: bipush 0
      // 093: iload 6
      // 095: iadd
      // 096: iadd
      // 097: istore 8
      // 099: iload 5
      // 09b: aload 7
      // 09d: lload 2
      // 09e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38927 ]
      // 0a1: lcmp
      // 0a2: ifge 0db
      // 0a5: ifnonnull 0d9
      // 0a8: ifle 0d7
      // 0ab: goto 0b2
      // 0ae: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b1: athrow
      // 0b2: iload 8
      // 0b4: iload 8
      // 0b6: aload 7
      // 0b8: ifnonnull 0cd
      // 0bb: goto 0c2
      // 0be: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c1: athrow
      // 0c2: ifle 0d0
      // 0c5: goto 0cc
      // 0c8: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0cb: athrow
      // 0cc: bipush 3
      // 0cd: goto 0d1
      // 0d0: bipush 0
      // 0d1: iload 5
      // 0d3: iadd
      // 0d4: iadd
      // 0d5: istore 8
      // 0d7: iload 4
      // 0d9: aload 7
      // 0db: ifnonnull 10f
      // 0de: ifle 10d
      // 0e1: goto 0e8
      // 0e4: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0e7: athrow
      // 0e8: iload 8
      // 0ea: iload 8
      // 0ec: aload 7
      // 0ee: ifnonnull 103
      // 0f1: goto 0f8
      // 0f4: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0f7: athrow
      // 0f8: ifle 106
      // 0fb: goto 102
      // 0fe: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 101: athrow
      // 102: bipush 3
      // 103: goto 107
      // 106: bipush 0
      // 107: iload 4
      // 109: iadd
      // 10a: iadd
      // 10b: istore 8
      // 10d: iload 8
      // 10f: ireturn
   }

   private int _/* $VF was: 1*/(Object[] var1) {
      long var3 = (Long)var1[0];
      String var2 = (String)var1[1];
      var3 = b ^ var3;
      long var5 = (var3 ^ (long)Constants.cl<"c",38928>()) & (long)Constants.cl<"c",38929>();
      long var7 = (var3 ^ (long)Constants.cl<"c",38930>()) & (long)Constants.cl<"c",38931>();
      0M var10000 = e<"º">(new Object[]{var5}, (long)Constants.cl<"c",38932>(), var3);
      Object[] var10006 = new Object[]{null, null, null, (double)Constants.cd<"c",2283>()};
      var10006[2] = false;
      var10006[1] = var7;
      var10006[0] = var2;
      return (int)e<"º">(e<"û">(var10000, var10006, (long)Constants.cl<"c",38933>(), var3), (long)Constants.cl<"c",38934>(), var3);
   }

   private static double _/* $VF was: 2*/(Object[] var0) {
      double var3 = (Double)var0[2];
      double var5 = (Double)var0[3];
      long var1 = (Long)var0[0];
      8u var7 = (8u)var0[1];
      var1 = b ^ var1;
      return (e<"ç">(var7, (long)Constants.cl<"c",38935>(), var1) + var3 * e<"ç">(var7, (long)Constants.cl<"c",38936>(), var1)) * var5;
   }

   private static double _/* $VF was: 8*/(Object[] var0) {
      long var1 = (Long)var0[1];
      8u var7 = (8u)var0[0];
      double var3 = (Double)var0[2];
      double var5 = (Double)var0[3];
      var1 = b ^ var1;
      return (e<"ç">(var7, (long)Constants.cl<"c",38937>(), var1) + var3 * e<"ç">(var7, (long)Constants.cl<"c",38938>(), var1)) * var5;
   }

   private static int _/* $VF was: 2*/(Object[] var0) {
      int var3 = (Integer)var0[0];
      long var1 = (Long)var0[1];
      var1 = b ^ var1;
      return var3 & c<"m">((int)Constants.ci<"c",4594>(), (long)Constants.cl<"c",38939>() ^ var1)
         | e<"º">((Integer)var0[2], 0, c<"m">((int)Constants.ci<"c",4595>(), (long)Constants.cl<"c",38940>() ^ var1), (long)Constants.cl<"c",38941>(), var1)
            << c<"m">((int)Constants.ci<"c",4596>(), (long)Constants.cl<"c",38942>() ^ var1);
   }

   private static void _T/* $VF was: 8T*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 2
      // 03: aaload
      // 04: checkcast net/minecraft/class_1799
      // 07: astore 1
      // 08: dup
      // 09: bipush 1
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 2
      // 12: pop
      // 13: getstatic dev/krypton/6f.b J
      // 16: lload 2
      // 17: lxor
      // 18: lstore 2
      // 19: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 1c: astore 5
      // 1e: aload 1
      // 1f: aload 5
      // 21: ifnonnull 2f
      // 24: ifnull 5f
      // 27: goto 2e
      // 2a: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2d: athrow
      // 2e: aload 1
      // 2f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38943 ]
      // 32: lload 2
      // 33: invokedynamic û (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: aload 5
      // 3a: ifnonnull 5e
      // 3d: ifne 5f
      // 40: goto 47
      // 43: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 46: athrow
      // 47: aload 0
      // 48: bipush 0
      // 49: aaload
      // 4a: checkcast java/util/List
      // 4d: aload 1
      // 4e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38944 ]
      // 51: lload 2
      // 52: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: goto 5e
      // 5a: invokestatic dev/krypton/6f.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5d: athrow
      // 5e: pop
      // 5f: return
   }

   static {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.OutOfMemoryError: Java heap space
      //   at org.jetbrains.java.decompiler.util.collections.FastSparseSetFactory$FastSparseSet.getCopy(FastSparseSetFactory.java:96)
      //   at org.jetbrains.java.decompiler.util.collections.SFormsFastMapDirect.getCopy(SFormsFastMapDirect.java:67)
      //   at org.jetbrains.java.decompiler.modules.decompiler.sforms.SSAUConstructorSparseEx.updateLiveMap(SSAUConstructorSparseEx.java:269)
      //   at org.jetbrains.java.decompiler.modules.decompiler.sforms.SSAUConstructorSparseEx.onAssignment(SSAUConstructorSparseEx.java:262)
      //   at org.jetbrains.java.decompiler.modules.decompiler.sforms.SFormsConstructor.updateVarExprent(SFormsConstructor.java:214)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.AssignmentExprent.processSforms(AssignmentExprent.java:306)
      //   at org.jetbrains.java.decompiler.modules.decompiler.sforms.SFormsConstructor.ssaStatements(SFormsConstructor.java:126)
      //   at org.jetbrains.java.decompiler.modules.decompiler.sforms.SSAUConstructorSparseEx.splitVariables(SSAUConstructorSparseEx.java:45)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:65)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:40)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:231)
      //
      // Bytecode:
      // 000: ldc dev/krypton/6f
      // 002: ldc_w 53
      // 005: invokestatic a/b804821ee8d998c32/a.init (Ljava/lang/Class;I)V
      // 008: ldc2_w 6950982851478455832
      // 00b: ldc2_w -6144205185684964680
      // 00e: invokestatic java/lang/invoke/MethodHandles.lookup ()Ljava/lang/invoke/MethodHandles$Lookup;
      // 011: invokevirtual java/lang/invoke/MethodHandles$Lookup.lookupClass ()Ljava/lang/Class;
      // 014: invokestatic dev/krypton/d.a (JJLjava/lang/Object;)Ldev/krypton/r;
      // 017: ldc2_w 242780746792296
      // 01a: invokeinterface dev/krypton/r.a (J)J 3
      // 01f: putstatic dev/krypton/6f.b J
      // 022: getstatic dev/krypton/6f.b J
      // 025: ldc2_w 61708414025297
      // 028: lxor
      // 029: lstore 20
      // 02b: sipush 375
      // 02e: anewarray 256
      // 031: putstatic dev/krypton/6f.o [Ljava/lang/Object;
      // 034: sipush 375
      // 037: anewarray 1171
      // 03a: putstatic dev/krypton/6f.p [Ljava/lang/String;
      // 03d: invokestatic dev/krypton/6f.b ()V
      // 040: new java/util/HashMap
      // 043: dup
      // 044: bipush 13
      // 046: invokespecial java/util/HashMap.<init> (I)V
      // 049: putstatic dev/krypton/6f.e Ljava/util/Map;
      // 04c: ldc_w "DES/CBC/PKCS5Padding"
      // 04f: invokestatic javax/crypto/Cipher.getInstance (Ljava/lang/String;)Ljavax/crypto/Cipher;
      // 052: dup
      // 053: astore 11
      // 055: bipush 2
      // 056: ldc_w "DES"
      // 059: invokestatic javax/crypto/SecretKeyFactory.getInstance (Ljava/lang/String;)Ljavax/crypto/SecretKeyFactory;
      // 05c: bipush 8
      // 05e: newarray 8
      // 060: dup
      // 061: bipush 0
      // 062: lload 20
      // 064: bipush 56
      // 066: lushr
      // 067: l2i
      // 068: i2b
      // 069: bastore
      // 06a: bipush 1
      // 06b: istore 12
      // 06d: iload 12
      // 06f: bipush 8
      // 071: if_icmpge 08b
      // 074: dup
      // 075: iload 12
      // 077: lload 20
      // 079: iload 12
      // 07b: bipush 8
      // 07d: imul
      // 07e: lshl
      // 07f: bipush 56
      // 081: lushr
      // 082: l2i
      // 083: i2b
      // 084: bastore
      // 085: iinc 12 1
      // 088: goto 06d
      // 08b: new javax/crypto/spec/DESKeySpec
      // 08e: dup_x1
      // 08f: swap
      // 090: invokespecial javax/crypto/spec/DESKeySpec.<init> ([B)V
      // 093: invokevirtual javax/crypto/SecretKeyFactory.generateSecret (Ljava/security/spec/KeySpec;)Ljavax/crypto/SecretKey;
      // 096: new javax/crypto/spec/IvParameterSpec
      // 099: dup
      // 09a: bipush 8
      // 09c: newarray 8
      // 09e: invokespecial javax/crypto/spec/IvParameterSpec.<init> ([B)V
      // 0a1: invokevirtual javax/crypto/Cipher.init (ILjava/security/Key;Ljava/security/spec/AlgorithmParameterSpec;)V
      // 0a4: bipush 4
      // 0a5: anewarray 1171
      // 0a8: astore 18
      // 0aa: bipush 0
      // 0ab: istore 16
      // 0ad: ldc_w "\u00963»Äô¼Õùrvê\u0089Ì¸fI\u0010Ez³3µ1nòÃ#^éoç\u0003è"
      // 0b0: dup
      // 0b1: astore 15
      // 0b3: invokevirtual java/lang/String.length ()I
      // 0b6: istore 17
      // 0b8: bipush 16
      // 0ba: istore 14
      // 0bc: bipush -1
      // 0bd: istore 13
      // 0bf: iinc 13 1
      // 0c2: aload 15
      // 0c4: iload 13
      // 0c6: dup
      // 0c7: iload 14
      // 0c9: iadd
      // 0ca: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
      // 0cd: bipush -1
      // 0ce: goto 14a
      // 0d1: aload 18
      // 0d3: swap
      // 0d4: iload 16
      // 0d6: iinc 16 1
      // 0d9: swap
      // 0da: aastore
      // 0db: iload 13
      // 0dd: iload 14
      // 0df: iadd
      // 0e0: dup
      // 0e1: istore 13
      // 0e3: iload 17
      // 0e5: if_icmpge 0f4
      // 0e8: aload 15
      // 0ea: iload 13
      // 0ec: invokevirtual java/lang/String.charAt (I)C
      // 0ef: istore 14
      // 0f1: goto 0bf
      // 0f4: ldc_w "e}¨Ãt\u0082\u009a\u001a§\u0000U·9o\u0088\u0093 ÇJ<|ªíÑw¬jç\u00adÝ½}\u0003Z.E\u0002\r÷:S\u0089¶æóÞ±2ú"
      // 0f7: dup
      // 0f8: astore 15
      // 0fa: invokevirtual java/lang/String.length ()I
      // 0fd: istore 17
      // 0ff: bipush 16
      // 101: istore 14
      // 103: bipush -1
      // 104: istore 13
      // 106: iinc 13 1
      // 109: aload 15
      // 10b: iload 13
      // 10d: dup
      // 10e: iload 14
      // 110: iadd
      // 111: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
      // 114: bipush 0
      // 115: goto 14a
      // 118: aload 18
      // 11a: swap
      // 11b: iload 16
      // 11d: iinc 16 1
      // 120: swap
      // 121: aastore
      // 122: iload 13
      // 124: iload 14
      // 126: iadd
      // 127: dup
      // 128: istore 13
      // 12a: iload 17
      // 12c: if_icmpge 13b
      // 12f: aload 15
      // 131: iload 13
      // 133: invokevirtual java/lang/String.charAt (I)C
      // 136: istore 14
      // 138: goto 106
      // 13b: aload 18
      // 13d: putstatic dev/krypton/6f.c [Ljava/lang/String;
      // 140: bipush 4
      // 141: anewarray 1171
      // 144: putstatic dev/krypton/6f.d [Ljava/lang/String;
      // 147: goto 174
      // 14a: swap
      // 14b: ldc_w "ISO-8859-1"
      // 14e: invokevirtual java/lang/String.getBytes (Ljava/lang/String;)[B
      // 151: aload 11
      // 153: swap
      // 154: invokevirtual javax/crypto/Cipher.doFinal ([B)[B
      // 157: astore 19
      // 159: aload 19
      // 15b: invokestatic dev/krypton/6f.a ([B)Ljava/lang/String;
      // 15e: invokevirtual java/lang/String.intern ()Ljava/lang/String;
      // 161: swap
      // 162: tableswitch -145 0 0 -74
      // 174: new java/util/HashMap
      // 177: dup
      // 178: bipush 13
      // 17a: invokespecial java/util/HashMap.<init> (I)V
      // 17d: putstatic dev/krypton/6f.k Ljava/util/Map;
      // 180: ldc_w "DES/CBC/NoPadding"
      // 183: invokestatic javax/crypto/Cipher.getInstance (Ljava/lang/String;)Ljavax/crypto/Cipher;
      // 186: dup
      // 187: astore 0
      // 188: bipush 2
      // 189: ldc_w "DES"
      // 18c: invokestatic javax/crypto/SecretKeyFactory.getInstance (Ljava/lang/String;)Ljavax/crypto/SecretKeyFactory;
      // 18f: bipush 8
      // 191: newarray 8
      // 193: dup
      // 194: bipush 0
      // 195: lload 20
      // 197: bipush 56
      // 199: lushr
      // 19a: l2i
      // 19b: i2b
      // 19c: bastore
      // 19d: bipush 1
      // 19e: istore 1
      // 19f: iload 1
      // 1a0: bipush 8
      // 1a2: if_icmpge 1ba
      // 1a5: dup
      // 1a6: iload 1
      // 1a7: lload 20
      // 1a9: iload 1
      // 1aa: bipush 8
      // 1ac: imul
      // 1ad: lshl
      // 1ae: bipush 56
      // 1b0: lushr
      // 1b1: l2i
      // 1b2: i2b
      // 1b3: bastore
      // 1b4: iinc 1 1
      // 1b7: goto 19f
      // 1ba: new javax/crypto/spec/DESKeySpec
      // 1bd: dup_x1
      // 1be: swap
      // 1bf: invokespecial javax/crypto/spec/DESKeySpec.<init> ([B)V
      // 1c2: invokevirtual javax/crypto/SecretKeyFactory.generateSecret (Ljava/security/spec/KeySpec;)Ljavax/crypto/SecretKey;
      // 1c5: new javax/crypto/spec/IvParameterSpec
      // 1c8: dup
      // 1c9: bipush 8
      // 1cb: newarray 8
      // 1cd: invokespecial javax/crypto/spec/IvParameterSpec.<init> ([B)V
      // 1d0: invokevirtual javax/crypto/Cipher.init (ILjava/security/Key;Ljava/security/spec/AlgorithmParameterSpec;)V
      // 1d3: bipush 86
      // 1d5: newarray 11
      // 1d7: astore 6
      // 1d9: bipush 0
      // 1da: istore 3
      // 1db: ldc_w "Ëý÷ÒZ]y`¨¢ðå\u0089º3\u009aì7[îxG.\u008fKý\f#v.\u009f×ÉÞÇ¶¿gK¦ñ»eùÒ\u001c\u0087qV\u0086\u0092ZW~z]zuj-vûr§æJ<\u0012vUÓ\u000eÇ*VlGô\u000foD:å\n\u0006dì\u001d¶\t-k| öÄ\u0000¡Îù»oÂN«\u0092vs¦U÷TÓ\u008aLw1Lâ'\u001f\b\u0089\u001aQZ/\u008b\u0093sÄøÔS\n\u0081T£\u0080B9\u0092·þ¬Ö0\r\u0017©Äá\u0003\u0090´hí¼?Ï\u009e¨âW\u001204\u008e\u009dÉO\u0010/K\u007f¡îrJ$QñäàT02y\u008b[3\u0091£Ì\u001f\u001eÞº>=\u0093ÆWáê§|\tfi3n5O\u0019¯F]\u009c\u007fo\u001b&uò}\u008c\u0086\u0098\u001aC¿÷\u0011E\u001bm<\u0013Êí}\u0013¿dS\tÇoä¼p\u008e$ÊÁ\u008cæ3º¢4KeD\u001bè¬\u0088|ÒCuÝïµî9\u007fWÓ\u008d<±A'\u0081W]u¬iã\u001a×V\u0014ÄOh;Z)Ä1Ë½\u0018JËªgò\n£B.êHpÏÊF\u008c'W\u009e\u007fu\u0080\\Õ9ÎMý»¸ËâF\u0088Ö\u001eyãóo²Õ\u0081*Q\u0015ÅEª&ª\u009f\u00ad*@xm)F^5¦\f\u0090 4L+\u0081:Ò\u0081\u001d\u0091\u0003\u001d\u008a\u0090ÏO¸\u0004ÊßùÈäÍORæ\u0013\u0089\u0089°\u0006S»\u0000õóH÷h\u0003huá\u0098^\u0099\u001b\u007f !à2\u000fØt¼\u0080²Ô^&:4d\u0080B5øu§8ª\u0004\u0084\u009døa5@>¾nÕÇqµÝÞµ$x°r\u0004g³\u0092¬]cê\u009erÃ¾Ý\u0004?Æg^Õäú¥|h\u0099\u0097\u0094\u0003¥\u009cD]qÖY.\u0082N\u0017\u00944\"·¡¨Pâ\u001b½\"¾\u001d\u0001-²\u0085Æ?³èpÙ\nþ\u001f¥\u0085\u001e\\¿\u0010û¬p«C^\u0018¤L)ÿ\u0018\u0006\u009b\u000e÷[ì\u0096\u009aÍ|\u0000ì*³\u0000ðËÕ\u009c¿îV|ð\u008c£ª\t5%{\u0002ç]X¢\u008f.\u009c\u009eêÒ\u009c3\u00adxÔ+ØY\u0088ØS7¤RäW\u0080æ\u0016\\°ô+ú\u0003\u0015«\u0014Á\u0001ÞÛ\u0000*7w¶í¦i4<¶ßÐsB\"þ¾U#\u0005<\u0000\u00ad\u008fTÿýý8\u0088XÅÙõúÊ~tÌ¡\u0014µ\u0088¥\u0016\u001a³\u0094"
      // 1de: dup
      // 1df: astore 4
      // 1e1: invokevirtual java/lang/String.length ()I
      // 1e4: istore 5
      // 1e6: bipush 0
      // 1e7: istore 2
      // 1e8: aload 4
      // 1ea: iload 2
      // 1eb: iinc 2 8
      // 1ee: iload 2
      // 1ef: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
      // 1f2: ldc_w "ISO-8859-1"
      // 1f5: invokevirtual java/lang/String.getBytes (Ljava/lang/String;)[B
      // 1f8: astore 7
      // 1fa: aload 6
      // 1fc: iload 3
      // 1fd: iinc 3 1
      // 200: aload 7
      // 202: bipush 0
      // 203: baload
      // 204: i2l
      // 205: ldc2_w 255
      // 208: land
      // 209: bipush 56
      // 20b: lshl
      // 20c: aload 7
      // 20e: bipush 1
      // 20f: baload
      // 210: i2l
      // 211: ldc2_w 255
      // 214: land
      // 215: bipush 48
      // 217: lshl
      // 218: lor
      // 219: aload 7
      // 21b: bipush 2
      // 21c: baload
      // 21d: i2l
      // 21e: ldc2_w 255
      // 221: land
      // 222: bipush 40
      // 224: lshl
      // 225: lor
      // 226: aload 7
      // 228: bipush 3
      // 229: baload
      // 22a: i2l
      // 22b: ldc2_w 255
      // 22e: land
      // 22f: bipush 32
      // 231: lshl
      // 232: lor
      // 233: aload 7
      // 235: bipush 4
      // 236: baload
      // 237: i2l
      // 238: ldc2_w 255
      // 23b: land
      // 23c: bipush 24
      // 23e: lshl
      // 23f: lor
      // 240: aload 7
      // 242: bipush 5
      // 243: baload
      // 244: i2l
      // 245: ldc2_w 255
      // 248: land
      // 249: bipush 16
      // 24b: lshl
      // 24c: lor
      // 24d: aload 7
      // 24f: bipush 6
      // 251: baload
      // 252: i2l
      // 253: ldc2_w 255
      // 256: land
      // 257: bipush 8
      // 259: lshl
      // 25a: lor
      // 25b: aload 7
      // 25d: bipush 7
      // 25f: baload
      // 260: i2l
      // 261: ldc2_w 255
      // 264: land
      // 265: lor
      // 266: bipush -1
      // 267: goto 46b
      // 26a: lastore
      // 26b: iload 2
      // 26c: iload 5
      // 26e: if_icmplt 1e8
      // 271: ldc_w "q\u0000um0k41]ë?v\u0085\u0014(+"
      // 274: dup
      // 275: astore 4
      // 277: invokevirtual java/lang/String.length ()I
      // 27a: istore 5
      // 27c: bipush 0
      // 27d: istore 2
      // 27e: aload 4
      // 280: iload 2
      // 281: iinc 2 8
      // 284: iload 2
      // 285: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
      // 288: ldc_w "ISO-8859-1"
      // 28b: invokevirtual java/lang/String.getBytes (Ljava/lang/String;)[B
      // 28e: astore 7
      // 290: aload 6
      // 292: iload 3
      // 293: iinc 3 1
      // 296: aload 7
      // 298: bipush 0
      // 299: baload
      // 29a: i2l
      // 29b: ldc2_w 255
      // 29e: land
      // 29f: bipush 56
      // 2a1: lshl
      // 2a2: aload 7
      // 2a4: bipush 1
      // 2a5: baload
      // 2a6: i2l
      // 2a7: ldc2_w 255
      // 2aa: land
      // 2ab: bipush 48
      // 2ad: lshl
      // 2ae: lor
      // 2af: aload 7
      // 2b1: bipush 2
      // 2b2: baload
      // 2b3: i2l
      // 2b4: ldc2_w 255
      // 2b7: land
      // 2b8: bipush 40
      // 2ba: lshl
      // 2bb: lor
      // 2bc: aload 7
      // 2be: bipush 3
      // 2bf: baload
      // 2c0: i2l
      // 2c1: ldc2_w 255
      // 2c4: land
      // 2c5: bipush 32
      // 2c7: lshl
      // 2c8: lor
      // 2c9: aload 7
      // 2cb: bipush 4
      // 2cc: baload
      // 2cd: i2l
      // 2ce: ldc2_w 255
      // 2d1: land
      // 2d2: bipush 24
      // 2d4: lshl
      // 2d5: lor
      // 2d6: aload 7
      // 2d8: bipush 5
      // 2d9: baload
      // 2da: i2l
      // 2db: ldc2_w 255
      // 2de: land
      // 2df: bipush 16
      // 2e1: lshl
      // 2e2: lor
      // 2e3: aload 7
      // 2e5: bipush 6
      // 2e7: baload
      // 2e8: i2l
      // 2e9: ldc2_w 255
      // 2ec: land
      // 2ed: bipush 8
      // 2ef: lshl
      // 2f0: lor
      // 2f1: aload 7
      // 2f3: bipush 7
      // 2f5: baload
      // 2f6: i2l
      // 2f7: ldc2_w 255
      // 2fa: land
      // 2fb: lor
      // 2fc: bipush 0
      // 2fd: goto 46b
      // 300: lastore
      // 301: iload 2
      // 302: iload 5
      // 304: if_icmplt 27e
      // 307: aload 6
      // 309: putstatic dev/krypton/6f.i [J
      // 30c: bipush 86
      // 30e: anewarray 360
      // 311: putstatic dev/krypton/6f.j [Ljava/lang/Integer;
      // 314: sipush 29924
      // 317: lload 20
      // 319: ldc2_w 2622984918860655782
      // 31c: lxor
      // 31d: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 322: putstatic dev/krypton/6f.6t I
      // 325: sipush 1220
      // 328: lload 20
      // 32a: ldc2_w 6032081134121688272
      // 32d: lxor
      // 32e: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 333: putstatic dev/krypton/6f.6 I
      // 336: sipush 22959
      // 339: lload 20
      // 33b: ldc2_w 4750755974948045234
      // 33e: lxor
      // 33f: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 344: putstatic dev/krypton/6f.61 I
      // 347: sipush 1220
      // 34a: lload 20
      // 34c: ldc2_w 6032081134121688272
      // 34f: lxor
      // 350: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 355: putstatic dev/krypton/6f.9 I
      // 358: sipush 5913
      // 35b: lload 20
      // 35d: ldc2_w 3528518254382976891
      // 360: lxor
      // 361: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 366: putstatic dev/krypton/6f.6l I
      // 369: sipush 10541
      // 36c: lload 20
      // 36e: ldc2_w 5132450570268553531
      // 371: lxor
      // 372: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 377: putstatic dev/krypton/6f.6B I
      // 37a: sipush 29924
      // 37d: lload 20
      // 37f: ldc2_w 2622984918860655782
      // 382: lxor
      // 383: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 388: putstatic dev/krypton/6f.6w I
      // 38b: sipush 17180
      // 38e: lload 20
      // 390: ldc2_w 5497224797070875493
      // 393: lxor
      // 394: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 399: putstatic dev/krypton/6f.8 I
      // 39c: sipush 6534
      // 39f: lload 20
      // 3a1: ldc2_w 1822637526013280755
      // 3a4: lxor
      // 3a5: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3aa: putstatic dev/krypton/6f.2 I
      // 3ad: sipush 20057
      // 3b0: lload 20
      // 3b2: ldc2_w 4033417534523659804
      // 3b5: lxor
      // 3b6: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3bb: putstatic dev/krypton/6f.6u I
      // 3be: sipush 2445
      // 3c1: lload 20
      // 3c3: ldc2_w 5468956781242061286
      // 3c6: lxor
      // 3c7: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3cc: putstatic dev/krypton/6f.6E I
      // 3cf: sipush 29924
      // 3d2: lload 20
      // 3d4: ldc2_w 2622984918860655782
      // 3d7: lxor
      // 3d8: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3dd: putstatic dev/krypton/6f.0 I
      // 3e0: sipush 32626
      // 3e3: lload 20
      // 3e5: ldc2_w 2316851004761696003
      // 3e8: lxor
      // 3e9: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ee: putstatic dev/krypton/6f.64 I
      // 3f1: sipush 2387
      // 3f4: lload 20
      // 3f6: ldc2_w 4926663912002130267
      // 3f9: lxor
      // 3fa: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ff: putstatic dev/krypton/6f.6k I
      // 402: sipush 29924
      // 405: lload 20
      // 407: ldc2_w 2622984918860655782
      // 40a: lxor
      // 40b: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 410: putstatic dev/krypton/6f.6A I
      // 413: sipush 26984
      // 416: lload 20
      // 418: ldc2_w 5370598488616595769
      // 41b: lxor
      // 41c: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 421: putstatic dev/krypton/6f.6j I
      // 424: sipush 30721
      // 427: lload 20
      // 429: ldc2_w 6783730549187502102
      // 42c: lxor
      // 42d: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 432: putstatic dev/krypton/6f.6f I
      // 435: sipush 2445
      // 438: lload 20
      // 43a: ldc2_w 5468956781242061286
      // 43d: lxor
      // 43e: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 443: putstatic dev/krypton/6f.6M I
      // 446: sipush 2387
      // 449: lload 20
      // 44b: ldc2_w 4926663912002130267
      // 44e: lxor
      // 44f: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 454: putstatic dev/krypton/6f.6s I
      // 457: sipush 21260
      // 45a: lload 20
      // 45c: ldc2_w 3869921763297839893
      // 45f: lxor
      // 460: invokedynamic m (IJ)I bsm=dev/krypton/6f.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 465: putstatic dev/krypton/6f.6T I
      // 468: goto 544
      // 46b: dup_x2
      // 46c: pop
      // 46d: lstore 8
      // 46f: bipush 8
      // 471: newarray 8
      // 473: dup
      // 474: bipush 0
      // 475: lload 8
      // 477: bipush 56
      // 479: lushr
      // 47a: l2i
      // 47b: i2b
      // 47c: bastore
      // 47d: dup
      // 47e: bipush 1
      // 47f: lload 8
      // 481: bipush 48
      // 483: lushr
      // 484: l2i
      // 485: i2b
      // 486: bastore
      // 487: dup
      // 488: bipush 2
      // 489: lload 8
      // 48b: bipush 40
      // 48d: lushr
      // 48e: l2i
      // 48f: i2b
      // 490: bastore
      // 491: dup
      // 492: bipush 3
      // 493: lload 8
      // 495: bipush 32
      // 497: lushr
      // 498: l2i
      // 499: i2b
      // 49a: bastore
      // 49b: dup
      // 49c: bipush 4
      // 49d: lload 8
      // 49f: bipush 24
      // 4a1: lushr
      // 4a2: l2i
      // 4a3: i2b
      // 4a4: bastore
      // 4a5: dup
      // 4a6: bipush 5
      // 4a7: lload 8
      // 4a9: bipush 16
      // 4ab: lushr
      // 4ac: l2i
      // 4ad: i2b
      // 4ae: bastore
      // 4af: dup
      // 4b0: bipush 6
      // 4b2: lload 8
      // 4b4: bipush 8
      // 4b6: lushr
      // 4b7: l2i
      // 4b8: i2b
      // 4b9: bastore
      // 4ba: dup
      // 4bb: bipush 7
      // 4bd: lload 8
      // 4bf: l2i
      // 4c0: i2b
      // 4c1: bastore
      // 4c2: aload 0
      // 4c3: swap
      // 4c4: invokevirtual javax/crypto/Cipher.doFinal ([B)[B
      // 4c7: astore 10
      // 4c9: aload 10
      // 4cb: bipush 0
      // 4cc: baload
      // 4cd: i2l
      // 4ce: ldc2_w 255
      // 4d1: land
      // 4d2: bipush 56
      // 4d4: lshl
      // 4d5: aload 10
      // 4d7: bipush 1
      // 4d8: baload
      // 4d9: i2l
      // 4da: ldc2_w 255
      // 4dd: land
      // 4de: bipush 48
      // 4e0: lshl
      // 4e1: lor
      // 4e2: aload 10
      // 4e4: bipush 2
      // 4e5: baload
      // 4e6: i2l
      // 4e7: ldc2_w 255
      // 4ea: land
      // 4eb: bipush 40
      // 4ed: lshl
      // 4ee: lor
      // 4ef: aload 10
      // 4f1: bipush 3
      // 4f2: baload
      // 4f3: i2l
      // 4f4: ldc2_w 255
      // 4f7: land
      // 4f8: bipush 32
      // 4fa: lshl
      // 4fb: lor
      // 4fc: aload 10
      // 4fe: bipush 4
      // 4ff: baload
      // 500: i2l
      // 501: ldc2_w 255
      // 504: land
      // 505: bipush 24
      // 507: lshl
      // 508: lor
      // 509: aload 10
      // 50b: bipush 5
      // 50c: baload
      // 50d: i2l
      // 50e: ldc2_w 255
      // 511: land
      // 512: bipush 16
      // 514: lshl
      // 515: lor
      // 516: aload 10
      // 518: bipush 6
      // 51a: baload
      // 51b: i2l
      // 51c: ldc2_w 255
      // 51f: land
      // 520: bipush 8
      // 522: lshl
      // 523: lor
      // 524: aload 10
      // 526: bipush 7
      // 528: baload
      // 529: i2l
      // 52a: ldc2_w 255
      // 52d: land
      // 52e: lor
      // 52f: dup2_x1
      // 530: pop2
      // 531: tableswitch -711 0 0 -561
      // 544: new net/minecraft/class_1799
      // 547: dup
      // 548: ldc2_w 7747626280234228827
      // 54b: lload 20
      // 54d: invokedynamic Æ (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/6f.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 552: invokespecial net/minecraft/class_1799.<init> (Lnet/minecraft/class_1935;)V
      // 555: putstatic dev/krypton/6f.6H Lnet/minecraft/class_1799;
      // 558: return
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
         if ((var5 = (int)Constants.ci<"c",4597>() & var0[var4]) < 192) {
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
      int var5 = var0 ^ (int)(var1 & (long)Constants.cl<"c",38945>()) ^ (int)Constants.ci<"c",4598>();
      if (d[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",22750>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",22751>()),
                  new IvParameterSpec(new byte[8])
               };
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException((String)Constants.cs<"c",22752>(), var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = c[var5].getBytes((String)Constants.cs<"c",22753>());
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
            (String)Constants.cs<"c",22754>() + (String)Constants.cs<"c",22755>() + var1 + (String)Constants.cs<"c",22756>() + var2.toString(), var5
         );
      }
   }

   private static int c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",38946>()) ^ (int)Constants.ci<"c",4599>();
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
                  Cipher.getInstance((String)Constants.cs<"c",22757>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",22758>()),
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
            throw new RuntimeException((String)Constants.cs<"c",22759>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",4600>()) << 24
            | (var10[5] & (int)Constants.ci<"c",4601>()) << 16
            | (var10[6] & (int)Constants.ci<"c",4602>()) << 8
            | var10[7] & (int)Constants.ci<"c",4603>();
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
            (String)Constants.cs<"c",22760>() + (String)Constants.cs<"c",22761>() + var1 + (String)Constants.cs<"c",22762>() + var2.toString(), var5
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
               case 0 -> 55;
               case 1 -> 10;
               case 2 -> 61;
               case 3 -> 23;
               case 4 -> 57;
               case 5 -> 7;
               case 6 -> 58;
               case 7 -> 36;
               case 8 -> 44;
               case 9 -> 25;
               case 10 -> 4;
               case 11 -> 53;
               case 12 -> 30;
               case 13 -> 40;
               case 14 -> 11;
               case 15 -> 22;
               case 16 -> 14;
               case 17 -> 34;
               case 18 -> 24;
               case 19 -> 12;
               case 20 -> 48;
               case 21 -> 18;
               case 22 -> 45;
               case 23 -> 39;
               case 24 -> 63;
               case 25 -> 47;
               case 26 -> 41;
               case 27 -> 20;
               case 28 -> 50;
               case 29 -> 8;
               case 30 -> 28;
               case 31 -> 31;
               case 32 -> 54;
               case 33 -> 26;
               case 34 -> 3;
               case 35 -> 16;
               case 36 -> 35;
               case 37 -> 2;
               case 38 -> 37;
               case 39 -> 46;
               case 40 -> 49;
               case 41 -> 51;
               case 42 -> 1;
               case 43 -> 13;
               case 44 -> 59;
               case 45 -> 5;
               case 46 -> 9;
               case 47 -> 0;
               case 48 -> 6;
               case 49 -> 38;
               case 50 -> 17;
               case 51 -> 15;
               case 52 -> 56;
               case 53 -> 29;
               case 54 -> 21;
               case 55 -> 27;
               case 56 -> 33;
               case 57 -> 43;
               case 58 -> 32;
               case 59 -> 62;
               case 60 -> 19;
               case 61 -> 52;
               case 62 -> 42;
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

            p[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      Object[] var10000 = o;
      o[0] = (String)Constants.cs<"c",22763>();
      var10000[1] = float.class;
      p[1] = (String)Constants.cs<"c",22764>();
      var10000[2] = int.class;
      p[2] = (String)Constants.cs<"c",22765>();
      var10000[3] = (String)Constants.cs<"c",22766>();
      var10000[4] = (String)Constants.cs<"c",22767>();
      var10000[5] = (String)Constants.cs<"c",22768>();
      var10000[6] = (String)Constants.cs<"c",22769>();
      var10000[7] = (String)Constants.cs<"c",22770>();
      var10000[8] = (String)Constants.cs<"c",22771>();
      var10000[9] = (String)Constants.cs<"c",22772>();
      var10000[10] = (String)Constants.cs<"c",22773>();
      var10000[11] = (String)Constants.cs<"c",22774>();
      var10000[12] = void.class;
      p[12] = (String)Constants.cs<"c",22775>();
      var10000[13] = (String)Constants.cs<"c",22776>();
      var10000[14] = (String)Constants.cs<"c",22777>();
      var10000[15] = boolean.class;
      p[15] = (String)Constants.cs<"c",22778>();
      var10000[16] = (String)Constants.cs<"c",22779>();
      var10000[17] = (String)Constants.cs<"c",22780>();
      var10000[18] = (String)Constants.cs<"c",22781>();
      var10000[19] = (String)Constants.cs<"c",22782>();
      var10000[20] = (String)Constants.cs<"c",22783>();
      var10000[21] = (String)Constants.cs<"c",22784>();
      var10000[22] = (String)Constants.cs<"c",22785>();
      var10000[23] = (String)Constants.cs<"c",22786>();
      var10000[24] = (String)Constants.cs<"c",22787>();
      var10000[25] = (String)Constants.cs<"c",22788>();
      var10000[26] = (String)Constants.cs<"c",22789>();
      var10000[27] = (String)Constants.cs<"c",22790>();
      var10000[28] = (String)Constants.cs<"c",22791>();
      var10000[29] = (String)Constants.cs<"c",22792>();
      var10000[30] = long.class;
      p[30] = (String)Constants.cs<"c",22793>();
      var10000[31] = (String)Constants.cs<"c",22794>();
      var10000[32] = (String)Constants.cs<"c",22795>();
      var10000[33] = (String)Constants.cs<"c",22796>();
      var10000[34] = double.class;
      p[34] = (String)Constants.cs<"c",22797>();
      var10000[35] = (String)Constants.cs<"c",22798>();
      var10000[36] = (String)Constants.cs<"c",22799>();
      var10000[37] = (String)Constants.cs<"c",22800>();
      var10000[38] = (String)Constants.cs<"c",22801>();
      var10000[39] = (String)Constants.cs<"c",22802>();
      var10000[40] = (String)Constants.cs<"c",22803>();
      var10000[41] = (String)Constants.cs<"c",22804>();
      var10000[42] = (String)Constants.cs<"c",22805>();
      var10000[43] = (String)Constants.cs<"c",22806>();
      var10000[44] = (String)Constants.cs<"c",22807>();
      var10000[45] = (String)Constants.cs<"c",22808>();
      var10000[46] = (String)Constants.cs<"c",22809>();
      var10000[47] = (String)Constants.cs<"c",22810>();
      var10000[48] = (String)Constants.cs<"c",22811>();
      var10000[49] = (String)Constants.cs<"c",22812>();
      var10000[50] = (String)Constants.cs<"c",22813>();
      var10000[51] = (String)Constants.cs<"c",22814>();
      var10000[52] = (String)Constants.cs<"c",22815>();
      var10000[53] = (String)Constants.cs<"c",22816>();
      var10000[54] = (String)Constants.cs<"c",22817>();
      var10000[55] = (String)Constants.cs<"c",22818>();
      var10000[56] = (String)Constants.cs<"c",22819>();
      var10000[57] = (String)Constants.cs<"c",22820>();
      var10000[58] = (String)Constants.cs<"c",22821>();
      var10000[59] = (String)Constants.cs<"c",22822>();
      var10000[60] = (String)Constants.cs<"c",22823>();
      var10000[61] = (String)Constants.cs<"c",22824>();
      var10000[62] = (String)Constants.cs<"c",22825>();
      var10000[63] = (String)Constants.cs<"c",22826>();
      var10000[64] = (String)Constants.cs<"c",22827>();
      var10000[65] = (String)Constants.cs<"c",22828>();
      var10000[66] = (String)Constants.cs<"c",22829>();
      var10000[67] = (String)Constants.cs<"c",22830>();
      var10000[68] = (String)Constants.cs<"c",22831>();
      var10000[69] = (String)Constants.cs<"c",22832>();
      var10000[70] = (String)Constants.cs<"c",22833>();
      var10000[71] = (String)Constants.cs<"c",22834>();
      var10000[72] = (String)Constants.cs<"c",22835>();
      var10000[73] = (String)Constants.cs<"c",22836>();
      var10000[74] = (String)Constants.cs<"c",22837>();
      var10000[75] = (String)Constants.cs<"c",22838>();
      var10000[76] = (String)Constants.cs<"c",22839>();
      var10000[77] = (String)Constants.cs<"c",22840>();
      var10000[78] = (String)Constants.cs<"c",22841>();
      var10000[79] = (String)Constants.cs<"c",22842>();
      var10000[80] = (String)Constants.cs<"c",22843>();
      var10000[81] = (String)Constants.cs<"c",22844>();
      var10000[82] = (String)Constants.cs<"c",22845>();
      var10000[83] = (String)Constants.cs<"c",22846>();
      var10000[84] = (String)Constants.cs<"c",22847>();
      var10000[85] = (String)Constants.cs<"c",22848>();
      var10000[86] = (String)Constants.cs<"c",22849>();
      var10000[87] = (String)Constants.cs<"c",22850>();
      var10000[88] = (String)Constants.cs<"c",22851>();
      var10000[89] = (String)Constants.cs<"c",22852>();
      var10000[90] = (String)Constants.cs<"c",22853>();
      var10000[91] = (String)Constants.cs<"c",22854>();
      var10000[92] = (String)Constants.cs<"c",22855>();
      var10000[93] = (String)Constants.cs<"c",22856>();
      var10000[94] = (String)Constants.cs<"c",22857>();
      var10000[95] = (String)Constants.cs<"c",22858>();
      var10000[96] = (String)Constants.cs<"c",22859>();
      var10000[97] = (String)Constants.cs<"c",22860>();
      var10000[98] = (String)Constants.cs<"c",22861>();
      var10000[99] = (String)Constants.cs<"c",22862>();
      var10000[100] = (String)Constants.cs<"c",22863>();
      var10000[101] = (String)Constants.cs<"c",22864>();
      var10000[102] = (String)Constants.cs<"c",22865>();
      var10000[103] = (String)Constants.cs<"c",22866>();
      var10000[104] = (String)Constants.cs<"c",22867>();
      var10000[105] = (String)Constants.cs<"c",22868>();
      var10000[106] = (String)Constants.cs<"c",22869>();
      var10000[107] = (String)Constants.cs<"c",22870>();
      var10000[108] = (String)Constants.cs<"c",22871>();
      var10000[109] = (String)Constants.cs<"c",22872>();
      var10000[110] = (String)Constants.cs<"c",22873>();
      var10000[111] = (String)Constants.cs<"c",22874>();
      var10000[112] = (String)Constants.cs<"c",22875>();
      var10000[113] = (String)Constants.cs<"c",22876>();
      var10000[114] = (String)Constants.cs<"c",22877>();
      var10000[115] = (String)Constants.cs<"c",22878>();
      var10000[116] = (String)Constants.cs<"c",22879>();
      var10000[117] = (String)Constants.cs<"c",22880>();
      var10000[118] = (String)Constants.cs<"c",22881>();
      var10000[119] = (String)Constants.cs<"c",22882>();
      var10000[120] = (String)Constants.cs<"c",22883>();
      var10000[121] = (String)Constants.cs<"c",22884>();
      var10000[122] = (String)Constants.cs<"c",22885>();
      var10000[123] = (String)Constants.cs<"c",22886>();
      var10000[124] = (String)Constants.cs<"c",22887>();
      var10000[125] = (String)Constants.cs<"c",22888>();
      var10000[126] = (String)Constants.cs<"c",22889>();
      var10000[127] = (String)Constants.cs<"c",22890>();
      var10000[128] = (String)Constants.cs<"c",22891>();
      var10000[129] = (String)Constants.cs<"c",22892>();
      var10000[130] = (String)Constants.cs<"c",22893>();
      var10000[131] = (String)Constants.cs<"c",22894>();
      var10000[132] = (String)Constants.cs<"c",22895>();
      var10000[133] = (String)Constants.cs<"c",22896>();
      var10000[134] = (String)Constants.cs<"c",22897>();
      var10000[135] = (String)Constants.cs<"c",22898>();
      var10000[136] = (String)Constants.cs<"c",22899>();
      var10000[137] = (String)Constants.cs<"c",22900>();
      var10000[138] = (String)Constants.cs<"c",22901>();
      var10000[139] = (String)Constants.cs<"c",22902>();
      var10000[140] = (String)Constants.cs<"c",22903>();
      var10000[141] = (String)Constants.cs<"c",22904>();
      var10000[142] = (String)Constants.cs<"c",22905>();
      var10000[143] = (String)Constants.cs<"c",22906>();
      var10000[144] = (String)Constants.cs<"c",22907>();
      var10000[145] = (String)Constants.cs<"c",22908>();
      var10000[146] = (String)Constants.cs<"c",22909>();
      var10000[147] = (String)Constants.cs<"c",22910>();
      var10000[148] = (String)Constants.cs<"c",22911>();
      var10000[149] = (String)Constants.cs<"c",22912>();
      var10000[150] = (String)Constants.cs<"c",22913>();
      var10000[151] = (String)Constants.cs<"c",22914>();
      var10000[152] = (String)Constants.cs<"c",22915>();
      var10000[153] = (String)Constants.cs<"c",22916>();
      var10000[154] = (String)Constants.cs<"c",22917>();
      var10000[155] = (String)Constants.cs<"c",22918>();
      var10000[156] = (String)Constants.cs<"c",22919>();
      var10000[157] = (String)Constants.cs<"c",22920>();
      var10000[158] = (String)Constants.cs<"c",22921>();
      var10000[159] = (String)Constants.cs<"c",22922>();
      var10000[160] = (String)Constants.cs<"c",22923>();
      var10000[161] = (String)Constants.cs<"c",22924>();
      var10000[162] = (String)Constants.cs<"c",22925>();
      var10000[163] = (String)Constants.cs<"c",22926>();
      var10000[164] = (String)Constants.cs<"c",22927>();
      var10000[165] = (String)Constants.cs<"c",22928>();
      var10000[166] = (String)Constants.cs<"c",22929>();
      var10000[167] = (String)Constants.cs<"c",22930>();
      var10000[168] = (String)Constants.cs<"c",22931>();
      var10000[169] = (String)Constants.cs<"c",22932>();
      var10000[170] = (String)Constants.cs<"c",22933>();
      var10000[171] = (String)Constants.cs<"c",22934>();
      var10000[172] = (String)Constants.cs<"c",22935>();
      var10000[173] = (String)Constants.cs<"c",22936>();
      var10000[174] = (String)Constants.cs<"c",22937>();
      var10000[175] = (String)Constants.cs<"c",22938>();
      var10000[176] = (String)Constants.cs<"c",22939>();
      var10000[177] = (String)Constants.cs<"c",22940>();
      var10000[178] = (String)Constants.cs<"c",22941>();
      var10000[179] = (String)Constants.cs<"c",22942>();
      var10000[180] = (String)Constants.cs<"c",22943>();
      var10000[181] = (String)Constants.cs<"c",22944>();
      var10000[182] = (String)Constants.cs<"c",22945>();
      var10000[183] = (String)Constants.cs<"c",22946>();
      var10000[184] = (String)Constants.cs<"c",22947>();
      var10000[185] = (String)Constants.cs<"c",22948>();
      var10000[186] = (String)Constants.cs<"c",22949>();
      var10000[187] = (String)Constants.cs<"c",22950>();
      var10000[188] = (String)Constants.cs<"c",22951>();
      var10000[189] = (String)Constants.cs<"c",22952>();
      var10000[190] = (String)Constants.cs<"c",22953>();
      var10000[191] = (String)Constants.cs<"c",22954>();
      var10000[192] = (String)Constants.cs<"c",22955>();
      var10000[193] = (String)Constants.cs<"c",22956>();
      var10000[194] = (String)Constants.cs<"c",22957>();
      var10000[195] = (String)Constants.cs<"c",22958>();
      var10000[196] = (String)Constants.cs<"c",22959>();
      var10000[197] = (String)Constants.cs<"c",22960>();
      var10000[198] = (String)Constants.cs<"c",22961>();
      var10000[199] = (String)Constants.cs<"c",22962>();
      var10000[200] = (String)Constants.cs<"c",22963>();
      var10000[201] = (String)Constants.cs<"c",22964>();
      var10000[202] = (String)Constants.cs<"c",22965>();
      var10000[203] = (String)Constants.cs<"c",22966>();
      var10000[204] = (String)Constants.cs<"c",22967>();
      var10000[205] = (String)Constants.cs<"c",22968>();
      var10000[206] = (String)Constants.cs<"c",22969>();
      var10000[207] = (String)Constants.cs<"c",22970>();
      var10000[208] = (String)Constants.cs<"c",22971>();
      var10000[209] = (String)Constants.cs<"c",22972>();
      var10000[210] = (String)Constants.cs<"c",22973>();
      var10000[211] = (String)Constants.cs<"c",22974>();
      var10000[212] = (String)Constants.cs<"c",22975>();
      var10000[213] = (String)Constants.cs<"c",22976>();
      var10000[214] = (String)Constants.cs<"c",22977>();
      var10000[215] = (String)Constants.cs<"c",22978>();
      var10000[216] = (String)Constants.cs<"c",22979>();
      var10000[217] = (String)Constants.cs<"c",22980>();
      var10000[218] = (String)Constants.cs<"c",22981>();
      var10000[219] = (String)Constants.cs<"c",22982>();
      var10000[220] = (String)Constants.cs<"c",22983>();
      var10000[221] = (String)Constants.cs<"c",22984>();
      var10000[222] = (String)Constants.cs<"c",22985>();
      var10000[223] = (String)Constants.cs<"c",22986>();
      var10000[224] = (String)Constants.cs<"c",22987>();
      var10000[225] = (String)Constants.cs<"c",22988>();
      var10000[226] = (String)Constants.cs<"c",22989>();
      var10000[227] = (String)Constants.cs<"c",22990>();
      var10000[228] = (String)Constants.cs<"c",22991>();
      var10000[229] = (String)Constants.cs<"c",22992>();
      var10000[230] = (String)Constants.cs<"c",22993>();
      var10000[231] = (String)Constants.cs<"c",22994>();
      var10000[232] = (String)Constants.cs<"c",22995>();
      var10000[233] = (String)Constants.cs<"c",22996>();
      var10000[234] = (String)Constants.cs<"c",22997>();
      var10000[235] = (String)Constants.cs<"c",22998>();
      var10000[236] = (String)Constants.cs<"c",22999>();
      var10000[237] = (String)Constants.cs<"c",23000>();
      var10000[238] = (String)Constants.cs<"c",23001>();
      var10000[239] = (String)Constants.cs<"c",23002>();
      var10000[240] = (String)Constants.cs<"c",23003>();
      var10000[241] = (String)Constants.cs<"c",23004>();
      var10000[242] = (String)Constants.cs<"c",23005>();
      var10000[243] = (String)Constants.cs<"c",23006>();
      var10000[244] = (String)Constants.cs<"c",23007>();
      var10000[245] = (String)Constants.cs<"c",23008>();
      var10000[246] = (String)Constants.cs<"c",23009>();
      var10000[247] = (String)Constants.cs<"c",23010>();
      var10000[248] = (String)Constants.cs<"c",23011>();
      var10000[249] = (String)Constants.cs<"c",23012>();
      var10000[250] = (String)Constants.cs<"c",23013>();
      var10000[251] = (String)Constants.cs<"c",23014>();
      var10000[252] = (String)Constants.cs<"c",23015>();
      var10000[253] = (String)Constants.cs<"c",23016>();
      var10000[254] = (String)Constants.cs<"c",23017>();
      var10000[(int)Constants.ci<"c",4604>()] = (String)Constants.cs<"c",23018>();
      var10000[(int)Constants.ci<"c",4605>()] = (String)Constants.cs<"c",23019>();
      var10000[(int)Constants.ci<"c",4606>()] = (String)Constants.cs<"c",23020>();
      var10000[(int)Constants.ci<"c",4607>()] = (String)Constants.cs<"c",23021>();
      var10000[(int)Constants.ci<"c",4608>()] = (String)Constants.cs<"c",23022>();
      var10000[(int)Constants.ci<"c",4609>()] = (String)Constants.cs<"c",23023>();
      var10000[(int)Constants.ci<"c",4610>()] = (String)Constants.cs<"c",23024>();
      var10000[(int)Constants.ci<"c",4611>()] = (String)Constants.cs<"c",23025>();
      var10000[(int)Constants.ci<"c",4612>()] = (String)Constants.cs<"c",23026>();
      var10000[(int)Constants.ci<"c",4613>()] = (String)Constants.cs<"c",23027>();
      var10000[(int)Constants.ci<"c",4614>()] = (String)Constants.cs<"c",23028>();
      var10000[(int)Constants.ci<"c",4615>()] = (String)Constants.cs<"c",23029>();
      var10000[(int)Constants.ci<"c",4616>()] = (String)Constants.cs<"c",23030>();
      var10000[(int)Constants.ci<"c",4617>()] = (String)Constants.cs<"c",23031>();
      var10000[(int)Constants.ci<"c",4618>()] = (String)Constants.cs<"c",23032>();
      var10000[(int)Constants.ci<"c",4619>()] = (String)Constants.cs<"c",23033>();
      var10000[(int)Constants.ci<"c",4620>()] = (String)Constants.cs<"c",23034>();
      var10000[(int)Constants.ci<"c",4621>()] = (String)Constants.cs<"c",23035>();
      var10000[(int)Constants.ci<"c",4622>()] = (String)Constants.cs<"c",23036>();
      var10000[(int)Constants.ci<"c",4623>()] = (String)Constants.cs<"c",23037>();
      var10000[(int)Constants.ci<"c",4624>()] = (String)Constants.cs<"c",23038>();
      var10000[(int)Constants.ci<"c",4625>()] = (String)Constants.cs<"c",23039>();
      var10000[(int)Constants.ci<"c",4626>()] = (String)Constants.cs<"c",23040>();
      var10000[(int)Constants.ci<"c",4627>()] = (String)Constants.cs<"c",23041>();
      var10000[(int)Constants.ci<"c",4628>()] = (String)Constants.cs<"c",23042>();
      var10000[(int)Constants.ci<"c",4629>()] = (String)Constants.cs<"c",23043>();
      var10000[(int)Constants.ci<"c",4630>()] = (String)Constants.cs<"c",23044>();
      var10000[(int)Constants.ci<"c",4631>()] = (String)Constants.cs<"c",23045>();
      var10000[(int)Constants.ci<"c",4632>()] = (String)Constants.cs<"c",23046>();
      var10000[(int)Constants.ci<"c",4633>()] = (String)Constants.cs<"c",23047>();
      var10000[(int)Constants.ci<"c",4634>()] = (String)Constants.cs<"c",23048>();
      var10000[(int)Constants.ci<"c",4635>()] = (String)Constants.cs<"c",23049>();
      var10000[(int)Constants.ci<"c",4636>()] = (String)Constants.cs<"c",23050>();
      var10000[(int)Constants.ci<"c",4637>()] = (String)Constants.cs<"c",23051>();
      var10000[(int)Constants.ci<"c",4638>()] = (String)Constants.cs<"c",23052>();
      var10000[(int)Constants.ci<"c",4639>()] = (String)Constants.cs<"c",23053>();
      var10000[(int)Constants.ci<"c",4640>()] = (String)Constants.cs<"c",23054>();
      var10000[(int)Constants.ci<"c",4641>()] = (String)Constants.cs<"c",23055>();
      var10000[(int)Constants.ci<"c",4642>()] = (String)Constants.cs<"c",23056>();
      var10000[(int)Constants.ci<"c",4643>()] = (String)Constants.cs<"c",23057>();
      var10000[(int)Constants.ci<"c",4644>()] = (String)Constants.cs<"c",23058>();
      var10000[(int)Constants.ci<"c",4645>()] = (String)Constants.cs<"c",23059>();
      var10000[(int)Constants.ci<"c",4646>()] = (String)Constants.cs<"c",23060>();
      var10000[(int)Constants.ci<"c",4647>()] = (String)Constants.cs<"c",23061>();
      var10000[(int)Constants.ci<"c",4648>()] = (String)Constants.cs<"c",23062>();
      var10000[(int)Constants.ci<"c",4649>()] = (String)Constants.cs<"c",23063>();
      var10000[(int)Constants.ci<"c",4650>()] = (String)Constants.cs<"c",23064>();
      var10000[(int)Constants.ci<"c",4651>()] = (String)Constants.cs<"c",23065>();
      var10000[(int)Constants.ci<"c",4652>()] = (String)Constants.cs<"c",23066>();
      var10000[(int)Constants.ci<"c",4653>()] = (String)Constants.cs<"c",23067>();
      var10000[(int)Constants.ci<"c",4654>()] = (String)Constants.cs<"c",23068>();
      var10000[(int)Constants.ci<"c",4655>()] = (String)Constants.cs<"c",23069>();
      var10000[(int)Constants.ci<"c",4656>()] = (String)Constants.cs<"c",23070>();
      var10000[(int)Constants.ci<"c",4657>()] = (String)Constants.cs<"c",23071>();
      var10000[(int)Constants.ci<"c",4658>()] = (String)Constants.cs<"c",23072>();
      var10000[(int)Constants.ci<"c",4659>()] = (String)Constants.cs<"c",23073>();
      var10000[(int)Constants.ci<"c",4660>()] = (String)Constants.cs<"c",23074>();
      var10000[(int)Constants.ci<"c",4661>()] = (String)Constants.cs<"c",23075>();
      var10000[(int)Constants.ci<"c",4662>()] = (String)Constants.cs<"c",23076>();
      var10000[(int)Constants.ci<"c",4663>()] = (String)Constants.cs<"c",23077>();
      var10000[(int)Constants.ci<"c",4664>()] = (String)Constants.cs<"c",23078>();
      var10000[(int)Constants.ci<"c",4665>()] = (String)Constants.cs<"c",23079>();
      var10000[(int)Constants.ci<"c",4666>()] = (String)Constants.cs<"c",23080>();
      var10000[(int)Constants.ci<"c",4667>()] = (String)Constants.cs<"c",23081>();
      var10000[(int)Constants.ci<"c",4668>()] = (String)Constants.cs<"c",23082>();
      var10000[(int)Constants.ci<"c",4669>()] = (String)Constants.cs<"c",23083>();
      var10000[(int)Constants.ci<"c",4670>()] = (String)Constants.cs<"c",23084>();
      var10000[(int)Constants.ci<"c",4671>()] = (String)Constants.cs<"c",23085>();
      var10000[(int)Constants.ci<"c",4672>()] = (String)Constants.cs<"c",23086>();
      var10000[(int)Constants.ci<"c",4673>()] = (String)Constants.cs<"c",23087>();
      var10000[(int)Constants.ci<"c",4674>()] = (String)Constants.cs<"c",23088>();
      var10000[(int)Constants.ci<"c",4675>()] = (String)Constants.cs<"c",23089>();
      var10000[(int)Constants.ci<"c",4676>()] = (String)Constants.cs<"c",23090>();
      var10000[(int)Constants.ci<"c",4677>()] = (String)Constants.cs<"c",23091>();
      var10000[(int)Constants.ci<"c",4678>()] = (String)Constants.cs<"c",23092>();
      var10000[(int)Constants.ci<"c",4679>()] = (String)Constants.cs<"c",23093>();
      var10000[(int)Constants.ci<"c",4680>()] = (String)Constants.cs<"c",23094>();
      var10000[(int)Constants.ci<"c",4681>()] = (String)Constants.cs<"c",23095>();
      var10000[(int)Constants.ci<"c",4682>()] = (String)Constants.cs<"c",23096>();
      var10000[(int)Constants.ci<"c",4683>()] = (String)Constants.cs<"c",23097>();
      var10000[(int)Constants.ci<"c",4684>()] = (String)Constants.cs<"c",23098>();
      var10000[(int)Constants.ci<"c",4685>()] = (String)Constants.cs<"c",23099>();
      var10000[(int)Constants.ci<"c",4686>()] = (String)Constants.cs<"c",23100>();
      var10000[(int)Constants.ci<"c",4687>()] = (String)Constants.cs<"c",23101>();
      var10000[(int)Constants.ci<"c",4688>()] = (String)Constants.cs<"c",23102>();
      var10000[(int)Constants.ci<"c",4689>()] = (String)Constants.cs<"c",23103>();
      var10000[(int)Constants.ci<"c",4690>()] = (String)Constants.cs<"c",23104>();
      var10000[(int)Constants.ci<"c",4691>()] = (String)Constants.cs<"c",23105>();
      var10000[(int)Constants.ci<"c",4692>()] = (String)Constants.cs<"c",23106>();
      var10000[(int)Constants.ci<"c",4693>()] = (String)Constants.cs<"c",23107>();
      var10000[(int)Constants.ci<"c",4694>()] = (String)Constants.cs<"c",23108>();
      var10000[(int)Constants.ci<"c",4695>()] = (String)Constants.cs<"c",23109>();
      var10000[(int)Constants.ci<"c",4696>()] = (String)Constants.cs<"c",23110>();
      var10000[(int)Constants.ci<"c",4697>()] = (String)Constants.cs<"c",23111>();
      var10000[(int)Constants.ci<"c",4698>()] = (String)Constants.cs<"c",23112>();
      var10000[(int)Constants.ci<"c",4699>()] = (String)Constants.cs<"c",23113>();
      var10000[(int)Constants.ci<"c",4700>()] = (String)Constants.cs<"c",23114>();
      var10000[(int)Constants.ci<"c",4701>()] = (String)Constants.cs<"c",23115>();
      var10000[(int)Constants.ci<"c",4702>()] = (String)Constants.cs<"c",23116>();
      var10000[(int)Constants.ci<"c",4703>()] = (String)Constants.cs<"c",23117>();
      var10000[(int)Constants.ci<"c",4704>()] = (String)Constants.cs<"c",23118>();
      var10000[(int)Constants.ci<"c",4705>()] = (String)Constants.cs<"c",23119>();
      var10000[(int)Constants.ci<"c",4706>()] = (String)Constants.cs<"c",23120>();
      var10000[(int)Constants.ci<"c",4707>()] = (String)Constants.cs<"c",23121>();
      var10000[(int)Constants.ci<"c",4708>()] = (String)Constants.cs<"c",23122>();
      var10000[(int)Constants.ci<"c",4709>()] = (String)Constants.cs<"c",23123>();
      var10000[(int)Constants.ci<"c",4710>()] = (String)Constants.cs<"c",23124>();
      var10000[(int)Constants.ci<"c",4711>()] = (String)Constants.cs<"c",23125>();
      var10000[(int)Constants.ci<"c",4712>()] = (String)Constants.cs<"c",23126>();
      var10000[(int)Constants.ci<"c",4713>()] = (String)Constants.cs<"c",23127>();
      var10000[(int)Constants.ci<"c",4714>()] = (String)Constants.cs<"c",23128>();
      var10000[(int)Constants.ci<"c",4715>()] = (String)Constants.cs<"c",23129>();
      var10000[(int)Constants.ci<"c",4716>()] = (String)Constants.cs<"c",23130>();
      var10000[(int)Constants.ci<"c",4717>()] = (String)Constants.cs<"c",23131>();
      var10000[(int)Constants.ci<"c",4718>()] = (String)Constants.cs<"c",23132>();
      var10000[(int)Constants.ci<"c",4719>()] = (String)Constants.cs<"c",23133>();
      var10000[(int)Constants.ci<"c",4720>()] = (String)Constants.cs<"c",23134>();
      var10000[(int)Constants.ci<"c",4721>()] = (String)Constants.cs<"c",23135>();
      var10000[(int)Constants.ci<"c",4722>()] = (String)Constants.cs<"c",23136>();
      var10000[(int)Constants.ci<"c",4723>()] = (String)Constants.cs<"c",23137>();
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = o[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(p[var4]);
            o[var4] = var5;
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

            if (var12.getName().equals((String)Constants.cs<"c",23138>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",23139>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",38947>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",23140>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",38948>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",23141>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",23142>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",23143>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",38949>(), 0L);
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
         if (var8 != 231 && var8 != 'T' && var8 != 198 && var8 != 245) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 251) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 186) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 231) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'T') {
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
            .append((String)Constants.cs<"c",23144>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",23145>()))
            .append((String)Constants.cs<"c",23146>())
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
            (String)Constants.cs<"c",23147>() + (String)Constants.cs<"c",23148>() + var1 + (String)Constants.cs<"c",23149>() + var2.toString(), var5
         );
      }
   }
}
