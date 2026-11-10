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
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

public class 64 extends 5u {
   private static 64 0;
   private static final float 2 = 10.0F;
   private static final float 3k = 0.5F;
   private 4X 3j;
   private 4X 5;
   private 4X 3W;
   private 4T 3;
   private 4j 4;
   private 4j 3t;
   private 4j 1;
   private 4j 8;
   private 4j 6;
   private 4j 9;
   private static final long b = dev.krypton.d.a(-5451295791949062193L, -9155793469789108810L, MethodHandles.lookup().lookupClass()).a(31672724084997L);
   private static final long[] c;
   private static final Integer[] d;
   private static final Map e = new HashMap(13);
   private static final Object[] i = new Object[102];
   private static final String[] j = new String[102];

   public _4/* $VF was: 64*/(long var1) {
      var1 = b ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",34110>()) & (long)Constants.cl<"c",34111>();
      super(var3);
   }

   public static 64 _/* $VF was: 7*/(Object[] var0) {
      int var2 = (Integer)var0[0];
      int var1 = (Integer)var0[1];
      int var3 = (Integer)var0[2];
      long var4 = ((long)var2 << 32 | (long)var1 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ b;
      return c<"à">((long)Constants.cl<"c",34112>(), var4);
   }

   @Override
   public native void _/* $VF was: 0*/(Object[] var1);

   @3T
   public void _/* $VF was: 8*/(0a param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/64.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34113 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34114 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34115 ]
      // 011: land
      // 012: lstore 4
      // 014: dup2
      // 015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34116 ]
      // 018: lxor
      // 019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34117 ]
      // 01c: land
      // 01d: lstore 6
      // 01f: dup2
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34118 ]
      // 023: lxor
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34119 ]
      // 027: land
      // 028: lstore 8
      // 02a: dup2
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34120 ]
      // 02e: lxor
      // 02f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34121 ]
      // 032: land
      // 033: lstore 10
      // 035: dup2
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34122 ]
      // 039: lxor
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34123 ]
      // 03d: land
      // 03e: lstore 12
      // 040: dup2
      // 041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34124 ]
      // 044: lxor
      // 045: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34125 ]
      // 048: land
      // 049: lstore 14
      // 04b: dup2
      // 04c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34126 ]
      // 04f: lxor
      // 050: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34127 ]
      // 053: land
      // 054: lstore 16
      // 056: dup2
      // 057: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34128 ]
      // 05a: lxor
      // 05b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34129 ]
      // 05e: land
      // 05f: lstore 18
      // 061: dup2
      // 062: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34130 ]
      // 065: lxor
      // 066: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34131 ]
      // 069: land
      // 06a: lstore 20
      // 06c: pop2
      // 06d: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 070: astore 26
      // 072: aload 0
      // 073: aload 26
      // 075: ifnonnull 09c
      // 078: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34132 ]
      // 07b: lload 2
      // 07c: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34133 ]
      // 084: lload 2
      // 085: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: ifnull 0c3
      // 08d: goto 094
      // 090: invokestatic dev/krypton/64.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 093: athrow
      // 094: aload 0
      // 095: goto 09c
      // 098: invokestatic dev/krypton/64.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 09b: athrow
      // 09c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34134 ]
      // 09f: lload 2
      // 0a0: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34135 ]
      // 0a8: lload 2
      // 0a9: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34136 ]
      // 0b1: lload 2
      // 0b2: invokedynamic y (Ljava/lang/Object;JJ)Lnet/minecraft/class_5498; bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34137 ]
      // 0ba: lload 2
      // 0bb: invokedynamic à (JJ)Lnet/minecraft/class_5498; bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: if_acmpeq 0c8
      // 0c3: return
      // 0c4: invokestatic dev/krypton/64.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c7: athrow
      // 0c8: aload 1
      // 0c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34138 ]
      // 0cc: lload 2
      // 0cd: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_332; bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34139 ]
      // 0d5: lload 2
      // 0d6: invokedynamic y (Ljava/lang/Object;JJ)I bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: i2f
      // 0dc: ldc c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 432 ]
      // 0de: fdiv
      // 0df: fstore 27
      // 0e1: aload 1
      // 0e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34140 ]
      // 0e5: lload 2
      // 0e6: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_332; bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34141 ]
      // 0ee: lload 2
      // 0ef: invokedynamic y (Ljava/lang/Object;JJ)I bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: i2f
      // 0f5: ldc c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 433 ]
      // 0f7: fdiv
      // 0f8: fstore 28
      // 0fa: aload 0
      // 0fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34142 ]
      // 0fe: lload 2
      // 0ff: invokedynamic Î (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: lload 10
      // 106: bipush 1
      // 107: anewarray 192
      // 10a: dup_x2
      // 10b: dup_x2
      // 10c: pop
      // 10d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 110: bipush 0
      // 111: swap
      // 112: aastore
      // 113: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34143 ]
      // 116: lload 2
      // 117: invokedynamic y (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: d2f
      // 11d: fstore 29
      // 11f: aload 0
      // 120: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34144 ]
      // 123: lload 2
      // 124: invokedynamic Î (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: lload 10
      // 12b: bipush 1
      // 12c: anewarray 192
      // 12f: dup_x2
      // 130: dup_x2
      // 131: pop
      // 132: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 135: bipush 0
      // 136: swap
      // 137: aastore
      // 138: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34145 ]
      // 13b: lload 2
      // 13c: invokedynamic y (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: d2f
      // 142: fstore 30
      // 144: aload 0
      // 145: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34146 ]
      // 148: lload 2
      // 149: invokedynamic Î (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: lload 10
      // 150: bipush 1
      // 151: anewarray 192
      // 154: dup_x2
      // 155: dup_x2
      // 156: pop
      // 157: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 15a: bipush 0
      // 15b: swap
      // 15c: aastore
      // 15d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34147 ]
      // 160: lload 2
      // 161: invokedynamic y (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: d2f
      // 167: ldc c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 434 ]
      // 169: fdiv
      // 16a: fstore 31
      // 16c: aload 0
      // 16d: aload 26
      // 16f: ifnonnull 196
      // 172: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34148 ]
      // 175: lload 2
      // 176: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34149 ]
      // 17e: lload 2
      // 17f: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_239; bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: ifnull 1c5
      // 187: goto 18e
      // 18a: invokestatic dev/krypton/64.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 18d: athrow
      // 18e: aload 0
      // 18f: goto 196
      // 192: invokestatic dev/krypton/64.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 195: athrow
      // 196: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34150 ]
      // 199: lload 2
      // 19a: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34151 ]
      // 1a2: lload 2
      // 1a3: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_239; bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34152 ]
      // 1ab: lload 2
      // 1ac: invokedynamic y (Ljava/lang/Object;JJ)Lnet/minecraft/class_239$class_240; bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34153 ]
      // 1b4: lload 2
      // 1b5: invokedynamic à (JJ)Lnet/minecraft/class_239$class_240; bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ba: if_acmpne 1c5
      // 1bd: bipush 1
      // 1be: goto 1c6
      // 1c1: invokestatic dev/krypton/64.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1c4: athrow
      // 1c5: bipush 0
      // 1c6: istore 32
      // 1c8: aload 0
      // 1c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34154 ]
      // 1cc: lload 2
      // 1cd: invokedynamic Î (Ljava/lang/Object;JJ)Ldev/krypton/4T; bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d2: lload 20
      // 1d4: bipush 1
      // 1d5: anewarray 192
      // 1d8: dup_x2
      // 1d9: dup_x2
      // 1da: pop
      // 1db: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1de: bipush 0
      // 1df: swap
      // 1e0: aastore
      // 1e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34155 ]
      // 1e4: lload 2
      // 1e5: invokedynamic y (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ea: astore 33
      // 1ec: aload 33
      // 1ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34156 ]
      // 1f1: lload 2
      // 1f2: invokedynamic Î (Ljava/lang/Object;JJ)I bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f7: istore 34
      // 1f9: aload 0
      // 1fa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34157 ]
      // 1fd: lload 2
      // 1fe: invokedynamic Î (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 203: lload 12
      // 205: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34158 ]
      // 208: lload 2
      // 209: invokedynamic y (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20e: aload 26
      // 210: ifnonnull 21f
      // 213: ifeq 299
      // 216: goto 21d
      // 219: invokestatic dev/krypton/64.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 21c: athrow
      // 21d: iload 32
      // 21f: aload 26
      // 221: ifnonnull 296
      // 224: ifeq 299
      // 227: goto 22e
      // 22a: invokestatic dev/krypton/64.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 22d: athrow
      // 22e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3803 ]
      // 231: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34159 ]
      // 234: lload 2
      // 235: lxor
      // 236: invokedynamic g (IJ)I bsm=dev/krypton/64.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23b: lload 8
      // 23d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3804 ]
      // 240: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34160 ]
      // 243: lload 2
      // 244: lxor
      // 245: invokedynamic g (IJ)I bsm=dev/krypton/64.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3805 ]
      // 24d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34161 ]
      // 250: lload 2
      // 251: lxor
      // 252: invokedynamic g (IJ)I bsm=dev/krypton/64.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 257: iload 34
      // 259: bipush 5
      // 25a: anewarray 192
      // 25d: dup_x1
      // 25e: swap
      // 25f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 262: bipush 4
      // 263: swap
      // 264: aastore
      // 265: dup_x1
      // 266: swap
      // 267: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 26a: bipush 3
      // 26b: swap
      // 26c: aastore
      // 26d: dup_x1
      // 26e: swap
      // 26f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 272: bipush 2
      // 273: swap
      // 274: aastore
      // 275: dup_x2
      // 276: dup_x2
      // 277: pop
      // 278: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 27b: bipush 1
      // 27c: swap
      // 27d: aastore
      // 27e: dup_x1
      // 27f: swap
      // 280: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 283: bipush 0
      // 284: swap
      // 285: aastore
      // 286: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34162 ]
      // 289: lload 2
      // 28a: invokedynamic ê (Ljava/lang/Object;JJ)I bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28f: goto 296
      // 292: invokestatic dev/krypton/64.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 295: athrow
      // 296: goto 2b3
      // 299: aload 33
      // 29b: lload 16
      // 29d: bipush 1
      // 29e: anewarray 192
      // 2a1: dup_x2
      // 2a2: dup_x2
      // 2a3: pop
      // 2a4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2a7: bipush 0
      // 2a8: swap
      // 2a9: aastore
      // 2aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34163 ]
      // 2ad: lload 2
      // 2ae: invokedynamic y (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b3: istore 35
      // 2b5: aload 1
      // 2b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34164 ]
      // 2b9: lload 2
      // 2ba: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_332; bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34165 ]
      // 2c2: lload 2
      // 2c3: invokedynamic y (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c8: astore 36
      // 2ca: aload 36
      // 2cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34166 ]
      // 2cf: lload 2
      // 2d0: invokedynamic y (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d5: pop
      // 2d6: aload 36
      // 2d8: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 435 ]
      // 2db: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 436 ]
      // 2de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34167 ]
      // 2e1: lload 2
      // 2e2: invokedynamic y (Ljava/lang/Object;FFJJ)Lorg/joml/Matrix3x2f; bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e7: pop
      // 2e8: aload 0
      // 2e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34168 ]
      // 2ec: lload 2
      // 2ed: invokedynamic Î (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f2: aload 26
      // 2f4: ifnonnull 4f1
      // 2f7: lload 12
      // 2f9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34169 ]
      // 2fc: lload 2
      // 2fd: invokedynamic y (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 302: ifeq 46d
      // 305: goto 30c
      // 308: invokestatic dev/krypton/64.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 30b: athrow
      // 30c: bipush 0
      // 30d: lload 8
      // 30f: bipush 0
      // 310: bipush 0
      // 311: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3806 ]
      // 314: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34170 ]
      // 317: lload 2
      // 318: lxor
      // 319: invokedynamic g (IJ)I bsm=dev/krypton/64.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31e: iload 34
      // 320: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34171 ]
      // 323: lload 2
      // 324: invokedynamic ê (IIJJ)I bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 329: bipush 5
      // 32a: anewarray 192
      // 32d: dup_x1
      // 32e: swap
      // 32f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 332: bipush 4
      // 333: swap
      // 334: aastore
      // 335: dup_x1
      // 336: swap
      // 337: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 33a: bipush 3
      // 33b: swap
      // 33c: aastore
      // 33d: dup_x1
      // 33e: swap
      // 33f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 342: bipush 2
      // 343: swap
      // 344: aastore
      // 345: dup_x2
      // 346: dup_x2
      // 347: pop
      // 348: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 34b: bipush 1
      // 34c: swap
      // 34d: aastore
      // 34e: dup_x1
      // 34f: swap
      // 350: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 353: bipush 0
      // 354: swap
      // 355: aastore
      // 356: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34172 ]
      // 359: lload 2
      // 35a: invokedynamic ê (Ljava/lang/Object;JJ)I bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35f: istore 37
      // 361: aload 0
      // 362: aload 1
      // 363: fload 27
      // 365: fload 28
      // 367: fload 29
      // 369: fload 30
      // 36b: fload 31
      // 36d: iload 37
      // 36f: aload 26
      // 371: ifnonnull 47b
      // 374: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 437 ]
      // 377: fstore 22
      // 379: istore 23
      // 37b: fstore 24
      // 37d: fstore 25
      // 37f: lload 14
      // 381: fload 25
      // 383: fload 24
      // 385: iload 23
      // 387: fload 22
      // 389: bipush 9
      // 38b: anewarray 192
      // 38e: dup_x1
      // 38f: swap
      // 390: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 393: bipush 8
      // 395: swap
      // 396: aastore
      // 397: dup_x1
      // 398: swap
      // 399: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 39c: bipush 7
      // 39e: swap
      // 39f: aastore
      // 3a0: dup_x1
      // 3a1: swap
      // 3a2: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 3a5: bipush 6
      // 3a7: swap
      // 3a8: aastore
      // 3a9: dup_x1
      // 3aa: swap
      // 3ab: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 3ae: bipush 5
      // 3af: swap
      // 3b0: aastore
      // 3b1: dup_x2
      // 3b2: dup_x2
      // 3b3: pop
      // 3b4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3b7: bipush 4
      // 3b8: swap
      // 3b9: aastore
      // 3ba: dup_x1
      // 3bb: swap
      // 3bc: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 3bf: bipush 3
      // 3c0: swap
      // 3c1: aastore
      // 3c2: dup_x1
      // 3c3: swap
      // 3c4: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 3c7: bipush 2
      // 3c8: swap
      // 3c9: aastore
      // 3ca: dup_x1
      // 3cb: swap
      // 3cc: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 3cf: bipush 1
      // 3d0: swap
      // 3d1: aastore
      // 3d2: dup_x1
      // 3d3: swap
      // 3d4: bipush 0
      // 3d5: swap
      // 3d6: aastore
      // 3d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34173 ]
      // 3da: lload 2
      // 3db: invokedynamic y (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e0: aload 0
      // 3e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34174 ]
      // 3e4: lload 2
      // 3e5: invokedynamic Î (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ea: lload 12
      // 3ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34175 ]
      // 3ef: lload 2
      // 3f0: invokedynamic y (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f5: ifeq 46d
      // 3f8: lload 4
      // 3fa: aload 1
      // 3fb: fload 27
      // 3fd: fload 31
      // 3ff: fsub
      // 400: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 438 ]
      // 403: fsub
      // 404: fload 28
      // 406: fload 31
      // 408: fsub
      // 409: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 439 ]
      // 40c: fsub
      // 40d: fload 27
      // 40f: fload 31
      // 411: fadd
      // 412: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 440 ]
      // 415: fadd
      // 416: fload 28
      // 418: fload 31
      // 41a: fadd
      // 41b: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 441 ]
      // 41e: fadd
      // 41f: iload 37
      // 421: bipush 7
      // 423: anewarray 192
      // 426: dup_x1
      // 427: swap
      // 428: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 42b: bipush 6
      // 42d: swap
      // 42e: aastore
      // 42f: dup_x1
      // 430: swap
      // 431: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 434: bipush 5
      // 435: swap
      // 436: aastore
      // 437: dup_x1
      // 438: swap
      // 439: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 43c: bipush 4
      // 43d: swap
      // 43e: aastore
      // 43f: dup_x1
      // 440: swap
      // 441: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 444: bipush 3
      // 445: swap
      // 446: aastore
      // 447: dup_x1
      // 448: swap
      // 449: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 44c: bipush 2
      // 44d: swap
      // 44e: aastore
      // 44f: dup_x1
      // 450: swap
      // 451: bipush 1
      // 452: swap
      // 453: aastore
      // 454: dup_x2
      // 455: dup_x2
      // 456: pop
      // 457: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 45a: bipush 0
      // 45b: swap
      // 45c: aastore
      // 45d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34176 ]
      // 460: lload 2
      // 461: invokedynamic ê (Ljava/lang/Object;JJ)V bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 466: goto 46d
      // 469: invokestatic dev/krypton/64.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 46c: athrow
      // 46d: aload 0
      // 46e: aload 1
      // 46f: fload 27
      // 471: fload 28
      // 473: fload 29
      // 475: fload 30
      // 477: fload 31
      // 479: iload 35
      // 47b: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 442 ]
      // 47e: fstore 22
      // 480: istore 23
      // 482: fstore 24
      // 484: fstore 25
      // 486: lload 14
      // 488: fload 25
      // 48a: fload 24
      // 48c: iload 23
      // 48e: fload 22
      // 490: bipush 9
      // 492: anewarray 192
      // 495: dup_x1
      // 496: swap
      // 497: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 49a: bipush 8
      // 49c: swap
      // 49d: aastore
      // 49e: dup_x1
      // 49f: swap
      // 4a0: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4a3: bipush 7
      // 4a5: swap
      // 4a6: aastore
      // 4a7: dup_x1
      // 4a8: swap
      // 4a9: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 4ac: bipush 6
      // 4ae: swap
      // 4af: aastore
      // 4b0: dup_x1
      // 4b1: swap
      // 4b2: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 4b5: bipush 5
      // 4b6: swap
      // 4b7: aastore
      // 4b8: dup_x2
      // 4b9: dup_x2
      // 4ba: pop
      // 4bb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4be: bipush 4
      // 4bf: swap
      // 4c0: aastore
      // 4c1: dup_x1
      // 4c2: swap
      // 4c3: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 4c6: bipush 3
      // 4c7: swap
      // 4c8: aastore
      // 4c9: dup_x1
      // 4ca: swap
      // 4cb: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 4ce: bipush 2
      // 4cf: swap
      // 4d0: aastore
      // 4d1: dup_x1
      // 4d2: swap
      // 4d3: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 4d6: bipush 1
      // 4d7: swap
      // 4d8: aastore
      // 4d9: dup_x1
      // 4da: swap
      // 4db: bipush 0
      // 4dc: swap
      // 4dd: aastore
      // 4de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34177 ]
      // 4e1: lload 2
      // 4e2: invokedynamic y (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e7: aload 0
      // 4e8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34178 ]
      // 4eb: lload 2
      // 4ec: invokedynamic Î (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f1: lload 12
      // 4f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34179 ]
      // 4f6: lload 2
      // 4f7: invokedynamic y (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4fc: ifeq 564
      // 4ff: lload 4
      // 501: aload 1
      // 502: fload 27
      // 504: fload 31
      // 506: fsub
      // 507: fload 28
      // 509: fload 31
      // 50b: fsub
      // 50c: fload 27
      // 50e: fload 31
      // 510: fadd
      // 511: fload 28
      // 513: fload 31
      // 515: fadd
      // 516: iload 35
      // 518: bipush 7
      // 51a: anewarray 192
      // 51d: dup_x1
      // 51e: swap
      // 51f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 522: bipush 6
      // 524: swap
      // 525: aastore
      // 526: dup_x1
      // 527: swap
      // 528: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 52b: bipush 5
      // 52c: swap
      // 52d: aastore
      // 52e: dup_x1
      // 52f: swap
      // 530: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 533: bipush 4
      // 534: swap
      // 535: aastore
      // 536: dup_x1
      // 537: swap
      // 538: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 53b: bipush 3
      // 53c: swap
      // 53d: aastore
      // 53e: dup_x1
      // 53f: swap
      // 540: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 543: bipush 2
      // 544: swap
      // 545: aastore
      // 546: dup_x1
      // 547: swap
      // 548: bipush 1
      // 549: swap
      // 54a: aastore
      // 54b: dup_x2
      // 54c: dup_x2
      // 54d: pop
      // 54e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 551: bipush 0
      // 552: swap
      // 553: aastore
      // 554: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34180 ]
      // 557: lload 2
      // 558: invokedynamic ê (Ljava/lang/Object;JJ)V bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55d: goto 564
      // 560: invokestatic dev/krypton/64.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 563: athrow
      // 564: fload 28
      // 566: fload 29
      // 568: fadd
      // 569: fload 30
      // 56b: fadd
      // 56c: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 443 ]
      // 56f: fadd
      // 570: fstore 37
      // 572: aload 0
      // 573: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34181 ]
      // 576: lload 2
      // 577: invokedynamic Î (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57c: aload 26
      // 57e: ifnonnull 638
      // 581: lload 12
      // 583: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34182 ]
      // 586: lload 2
      // 587: invokedynamic y (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58c: ifeq 622
      // 58f: goto 596
      // 592: invokestatic dev/krypton/64.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 595: athrow
      // 596: aload 0
      // 597: aload 26
      // 599: ifnonnull 623
      // 59c: goto 5a3
      // 59f: invokestatic dev/krypton/64.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5a2: athrow
      // 5a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34183 ]
      // 5a6: lload 2
      // 5a7: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34184 ]
      // 5af: lload 2
      // 5b0: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b5: aload 1
      // 5b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34185 ]
      // 5b9: lload 2
      // 5ba: invokedynamic Î (Ljava/lang/Object;JJ)F bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34186 ]
      // 5c2: lload 2
      // 5c3: invokedynamic y (Ljava/lang/Object;FJJ)F bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c8: fstore 38
      // 5ca: fload 38
      // 5cc: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 444 ]
      // 5cf: fcmpg
      // 5d0: ifge 622
      // 5d3: aload 1
      // 5d4: fload 27
      // 5d6: fload 37
      // 5d8: fload 38
      // 5da: lload 18
      // 5dc: iload 35
      // 5de: bipush 6
      // 5e0: anewarray 192
      // 5e3: dup_x1
      // 5e4: swap
      // 5e5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 5e8: bipush 5
      // 5e9: swap
      // 5ea: aastore
      // 5eb: dup_x2
      // 5ec: dup_x2
      // 5ed: pop
      // 5ee: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5f1: bipush 4
      // 5f2: swap
      // 5f3: aastore
      // 5f4: dup_x1
      // 5f5: swap
      // 5f6: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 5f9: bipush 3
      // 5fa: swap
      // 5fb: aastore
      // 5fc: dup_x1
      // 5fd: swap
      // 5fe: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 601: bipush 2
      // 602: swap
      // 603: aastore
      // 604: dup_x1
      // 605: swap
      // 606: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 609: bipush 1
      // 60a: swap
      // 60b: aastore
      // 60c: dup_x1
      // 60d: swap
      // 60e: bipush 0
      // 60f: swap
      // 610: aastore
      // 611: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34187 ]
      // 614: lload 2
      // 615: invokedynamic ê (Ljava/lang/Object;JJ)V bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61a: fload 37
      // 61c: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 445 ]
      // 61f: fadd
      // 620: fstore 37
      // 622: aload 0
      // 623: aload 26
      // 625: ifnonnull 64e
      // 628: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34188 ]
      // 62b: lload 2
      // 62c: invokedynamic Î (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 631: goto 638
      // 634: invokestatic dev/krypton/64.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 637: athrow
      // 638: lload 12
      // 63a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34189 ]
      // 63d: lload 2
      // 63e: invokedynamic y (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 643: ifeq 6cb
      // 646: aload 0
      // 647: goto 64e
      // 64a: invokestatic dev/krypton/64.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 64d: athrow
      // 64e: lload 6
      // 650: bipush 1
      // 651: anewarray 192
      // 654: dup_x2
      // 655: dup_x2
      // 656: pop
      // 657: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 65a: bipush 0
      // 65b: swap
      // 65c: aastore
      // 65d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34190 ]
      // 660: lload 2
      // 661: invokedynamic y (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 666: fstore 38
      // 668: aload 26
      // 66a: ifnonnull 6d7
      // 66d: fload 38
      // 66f: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 446 ]
      // 672: fcmpl
      // 673: iflt 6cb
      // 676: goto 67d
      // 679: invokestatic dev/krypton/64.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 67c: athrow
      // 67d: aload 1
      // 67e: fload 27
      // 680: fload 37
      // 682: fload 38
      // 684: lload 18
      // 686: iload 35
      // 688: bipush 6
      // 68a: anewarray 192
      // 68d: dup_x1
      // 68e: swap
      // 68f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 692: bipush 5
      // 693: swap
      // 694: aastore
      // 695: dup_x2
      // 696: dup_x2
      // 697: pop
      // 698: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 69b: bipush 4
      // 69c: swap
      // 69d: aastore
      // 69e: dup_x1
      // 69f: swap
      // 6a0: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 6a3: bipush 3
      // 6a4: swap
      // 6a5: aastore
      // 6a6: dup_x1
      // 6a7: swap
      // 6a8: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 6ab: bipush 2
      // 6ac: swap
      // 6ad: aastore
      // 6ae: dup_x1
      // 6af: swap
      // 6b0: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 6b3: bipush 1
      // 6b4: swap
      // 6b5: aastore
      // 6b6: dup_x1
      // 6b7: swap
      // 6b8: bipush 0
      // 6b9: swap
      // 6ba: aastore
      // 6bb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34191 ]
      // 6be: lload 2
      // 6bf: invokedynamic ê (Ljava/lang/Object;JJ)V bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c4: goto 6cb
      // 6c7: invokestatic dev/krypton/64.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6ca: athrow
      // 6cb: aload 36
      // 6cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34192 ]
      // 6d0: lload 2
      // 6d1: invokedynamic y (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d6: pop
      // 6d7: return
   }

   private void _H/* $VF was: 7H*/(Object[] var1) {
      float var4 = (Float)var1[1];
      float var9 = (Float)var1[3];
      float var3 = (Float)var1[6];
      float var10 = (Float)var1[2];
      0a var5 = (0a)var1[0];
      float var2 = (Float)var1[8];
      long var6 = (Long)var1[4];
      float var11 = (Float)var1[5];
      int var8 = (Integer)var1[7];
      var6 = b ^ var6;
      long var12 = (var6 ^ (long)Constants.cl<"c",34193>()) & (long)Constants.cl<"c",34194>();
      long var14 = (var6 ^ (long)Constants.cl<"c",34195>()) & (long)Constants.cl<"c",34196>();

      try {
         if (!c<"y">(c<"Î">(this, (long)Constants.cl<"c",34197>(), var6), var14, (long)Constants.cl<"c",34198>(), var6)) {
            float var10002 = var4 - var3 - var2;
            float var10003 = var10 - var9 - var11 - var2;
            float var10004 = var4 + var3 + var2;
            float var10005 = var10 - var9 + var2;
            Object[] var10008 = new Object[]{null, null, null, null, null, null, var8};
            var10008[5] = var10005;
            var10008[4] = var10004;
            var10008[3] = var10003;
            var10008[2] = var10002;
            var10008[1] = var5;
            var10008[0] = var12;
            c<"ê">(var10008, (long)Constants.cl<"c",34199>(), var6);
         }
      } catch (2Q var16) {
         throw a(var16);
      }

      float var18 = var4 - var3 - var2;
      float var21 = var10 + var9 - var2;
      float var24 = var4 + var3 + var2;
      float var27 = var10 + var9 + var11 + var2;
      Object[] var30 = new Object[]{null, null, null, null, null, null, var8};
      var30[5] = var27;
      var30[4] = var24;
      var30[3] = var21;
      var30[2] = var18;
      var30[1] = var5;
      var30[0] = var12;
      c<"ê">(var30, (long)Constants.cl<"c",34200>(), var6);
      var18 = var4 - var9 - var11 - var2;
      var21 = var10 - var3 - var2;
      var24 = var4 - var9 + var2;
      var27 = var10 + var3 + var2;
      var30 = new Object[]{null, null, null, null, null, null, var8};
      var30[5] = var27;
      var30[4] = var24;
      var30[3] = var21;
      var30[2] = var18;
      var30[1] = var5;
      var30[0] = var12;
      c<"ê">(var30, (long)Constants.cl<"c",34201>(), var6);
      var18 = var4 + var9 - var2;
      var21 = var10 - var3 - var2;
      var24 = var4 + var9 + var11 + var2;
      var27 = var10 + var3 + var2;
      var30 = new Object[]{null, null, null, null, null, null, var8};
      var30[5] = var27;
      var30[4] = var24;
      var30[3] = var21;
      var30[2] = var18;
      var30[1] = var5;
      var30[0] = var12;
      c<"ê">(var30, (long)Constants.cl<"c",34202>(), var6);
   }

   private float _/* $VF was: 0*/(Object[] param1) {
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
      // 00c: getstatic dev/krypton/64.b J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 015: astore 4
      // 017: aload 0
      // 018: aload 4
      // 01a: ifnonnull 04b
      // 01d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34203 ]
      // 020: lload 2
      // 021: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34204 ]
      // 029: lload 2
      // 02a: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34205 ]
      // 032: lload 2
      // 033: invokedynamic y (Ljava/lang/Object;JJ)Z bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: ifne 04a
      // 03b: goto 042
      // 03e: invokestatic dev/krypton/64.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 041: athrow
      // 042: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 447 ]
      // 045: freturn
      // 046: invokestatic dev/krypton/64.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 049: athrow
      // 04a: aload 0
      // 04b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34206 ]
      // 04e: lload 2
      // 04f: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34207 ]
      // 057: lload 2
      // 058: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34208 ]
      // 060: lload 2
      // 061: invokedynamic y (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: astore 5
      // 068: aload 5
      // 06a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34209 ]
      // 06d: lload 2
      // 06e: invokedynamic y (Ljava/lang/Object;JJ)Lnet/minecraft/class_1839; bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: astore 6
      // 075: aload 6
      // 077: lload 2
      // 078: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34210 ]
      // 07b: lcmp
      // 07c: ifge 0a0
      // 07f: aload 4
      // 081: ifnonnull 0a0
      // 084: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34211 ]
      // 087: lload 2
      // 088: invokedynamic à (JJ)Lnet/minecraft/class_1839; bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: if_acmpeq 0d5
      // 090: goto 097
      // 093: invokestatic dev/krypton/64.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 096: athrow
      // 097: aload 6
      // 099: goto 0a0
      // 09c: invokestatic dev/krypton/64.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 09f: athrow
      // 0a0: aload 4
      // 0a2: ifnonnull 0c1
      // 0a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34212 ]
      // 0a8: lload 2
      // 0a9: invokedynamic à (JJ)Lnet/minecraft/class_1839; bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: if_acmpeq 0d5
      // 0b1: goto 0b8
      // 0b4: invokestatic dev/krypton/64.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b7: athrow
      // 0b8: aload 6
      // 0ba: goto 0c1
      // 0bd: invokestatic dev/krypton/64.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c0: athrow
      // 0c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34213 ]
      // 0c4: lload 2
      // 0c5: invokedynamic à (JJ)Lnet/minecraft/class_1839; bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: if_acmpeq 0d5
      // 0cd: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 448 ]
      // 0d0: freturn
      // 0d1: invokestatic dev/krypton/64.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d4: athrow
      // 0d5: aload 5
      // 0d7: aload 0
      // 0d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34214 ]
      // 0db: lload 2
      // 0dc: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34215 ]
      // 0e4: lload 2
      // 0e5: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34216 ]
      // 0ed: lload 2
      // 0ee: invokedynamic y (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: aload 0
      // 0f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34217 ]
      // 0f7: lload 2
      // 0f8: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34218 ]
      // 100: lload 2
      // 101: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34219 ]
      // 109: lload 2
      // 10a: invokedynamic y (Ljava/lang/Object;JJ)I bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: isub
      // 110: i2f
      // 111: fstore 7
      // 113: fload 7
      // 115: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 449 ]
      // 118: fdiv
      // 119: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 450 ]
      // 11c: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 451 ]
      // 11f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34220 ]
      // 122: lload 2
      // 123: invokedynamic ê (FFFJJ)F bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: freturn
   }

   private static void _N/* $VF was: 7N*/(Object[] var0) {
      int var5 = (Integer)var0[5];
      long var6 = (Long)var0[4];
      float var4 = (Float)var0[3];
      0a var3 = (0a)var0[0];
      float var1 = (Float)var0[1];
      float var2 = (Float)var0[2];
      var6 = b ^ var6;
      long var8 = (var6 ^ (long)Constants.cl<"c",34221>()) & (long)Constants.cl<"c",34222>();
      float var10 = (float)Constants.cf<"c",452>();
      float var10002 = var1 - var10;
      float var10004 = var1 + var10;
      float var10005 = var2 + (float)Constants.cf<"c",453>();
      Object[] var10008 = new Object[]{null, null, null, null, null, null, a<"g">((int)Constants.ci<"c",3807>(), (long)Constants.cl<"c",34223>() ^ var6)};
      var10008[5] = var10005;
      var10008[4] = var10004;
      var10008[3] = var2;
      var10008[2] = var10002;
      var10008[1] = var3;
      var10008[0] = var8;
      c<"ê">(var10008, (long)Constants.cl<"c",34224>(), var6);
      var10002 = var1 - var10;
      var10004 = var1 - var10 + var10 * (float)Constants.cf<"c",454>() * var4;
      var10005 = var2 + (float)Constants.cf<"c",455>();
      var10008 = new Object[]{null, null, null, null, null, null, var5};
      var10008[5] = var10005;
      var10008[4] = var10004;
      var10008[3] = var2;
      var10008[2] = var10002;
      var10008[1] = var3;
      var10008[0] = var8;
      c<"ê">(var10008, (long)Constants.cl<"c",34225>(), var6);
   }

   private static void _D/* $VF was: 2D*/(Object[] var0) {
      0a var4 = (0a)var0[1];
      long var6 = (Long)var0[0];
      float var2 = (Float)var0[3];
      float var3 = (Float)var0[4];
      float var1 = (Float)var0[5];
      float var5 = (Float)var0[2];
      var6 = b ^ var6;
      c<"y">(
         c<"Î">(var4, (long)Constants.cl<"c",34226>(), var6),
         c<"ê">(var5 * (float)Constants.cf<"c",456>(), (long)Constants.cl<"c",34227>(), var6),
         c<"ê">(var2 * (float)Constants.cf<"c",457>(), (long)Constants.cl<"c",34228>(), var6),
         c<"ê">(var3 * (float)Constants.cf<"c",458>(), (long)Constants.cl<"c",34229>(), var6),
         c<"ê">(var1 * (float)Constants.cf<"c",459>(), (long)Constants.cl<"c",34230>(), var6),
         (Integer)var0[6],
         (long)Constants.cl<"c",34231>(),
         var6
      );
   }

   public static void _/* $VF was: 0*/(CallbackInfo param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/64.b J
      // 03: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34232 ]
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34233 ]
      // 0d: lxor
      // 0e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34234 ]
      // 11: land
      // 12: lstore 3
      // 13: dup2
      // 14: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34235 ]
      // 17: lxor
      // 18: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34236 ]
      // 1b: land
      // 1c: dup2
      // 1d: bipush 32
      // 1f: lushr
      // 20: l2i
      // 21: istore 5
      // 23: dup2
      // 24: bipush 32
      // 26: lshl
      // 27: bipush 48
      // 29: lushr
      // 2a: l2i
      // 2b: istore 6
      // 2d: dup2
      // 2e: bipush 48
      // 30: lshl
      // 31: bipush 48
      // 33: lushr
      // 34: l2i
      // 35: istore 7
      // 37: pop2
      // 38: pop2
      // 39: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 3c: astore 8
      // 3e: iload 5
      // 40: iload 6
      // 42: i2c
      // 43: iload 7
      // 45: bipush 3
      // 46: anewarray 192
      // 49: dup_x1
      // 4a: swap
      // 4b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4e: bipush 2
      // 4f: swap
      // 50: aastore
      // 51: dup_x1
      // 52: swap
      // 53: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 56: bipush 1
      // 57: swap
      // 58: aastore
      // 59: dup_x1
      // 5a: swap
      // 5b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 5e: bipush 0
      // 5f: swap
      // 60: aastore
      // 61: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34237 ]
      // 64: lload 1
      // 65: invokedynamic ê (Ljava/lang/Object;JJ)Ldev/krypton/64; bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: astore 9
      // 6c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34238 ]
      // 6f: lload 1
      // 70: invokedynamic à (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34239 ]
      // 78: lload 1
      // 79: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: instanceof dev/krypton/6X
      // 81: ifne b8
      // 84: aload 9
      // 86: aload 8
      // 88: ifnonnull 9e
      // 8b: goto 92
      // 8e: invokestatic dev/krypton/64.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 91: athrow
      // 92: ifnull c9
      // 95: goto 9c
      // 98: invokestatic dev/krypton/64.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 9b: athrow
      // 9c: aload 9
      // 9e: lload 3
      // 9f: bipush 1
      // a0: anewarray 192
      // a3: dup_x2
      // a4: dup_x2
      // a5: pop
      // a6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a9: bipush 0
      // aa: swap
      // ab: aastore
      // ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34240 ]
      // af: lload 1
      // b0: invokedynamic y (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b5: ifeq c9
      // b8: aload 0
      // b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34241 ]
      // bc: lload 1
      // bd: invokedynamic y (Ljava/lang/Object;JJ)V bsm=dev/krypton/64.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c2: goto c9
      // c5: invokestatic dev/krypton/64.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // c8: athrow
      // c9: return
   }

   static {
      a.b804821ee8d998c32.a.init(64.class, 116);
      b();
      long var0 = b ^ 138971404111151L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[22];
      int var5 = 0;
      String var6 = "\u0015\u0014Ð\u00931Qo§û\u0093\u0005óOÊ\u008b\u001f÷n\u00991£\u0080mÀ\u0003ºÏ°¨á\u001eªÖ¼;E\nHû\u007fY\u0097$4\u001d\u0084õ£'¢XÎõÄ«8ø\u001f÷(®P\u001dÔ w.\u00adóR-88{ES\u0099)Ù¿ûñÉ\u0000æ\u001f]òé\u009f<Ì©ï|Â\u0084\u001f\u0087\"\u0088\u0089\u009d\u0006Ð\u0018\u00ady\u00940\u00992Ö~Ù^X\u00196\u0080\u001eqSâ\u0092\u009fØ/JN\u0096Ð©áüNöw\u0091\u0017p\u0087û\u009dè\nI\u0092&FQ1¼?\u008a\u0087@døW";
      int var7 = "\u0015\u0014Ð\u00931Qo§û\u0093\u0005óOÊ\u008b\u001f÷n\u00991£\u0080mÀ\u0003ºÏ°¨á\u001eªÖ¼;E\nHû\u007fY\u0097$4\u001d\u0084õ£'¢XÎõÄ«8ø\u001f÷(®P\u001dÔ w.\u00adóR-88{ES\u0099)Ù¿ûñÉ\u0000æ\u001f]òé\u009f<Ì©ï|Â\u0084\u001f\u0087\"\u0088\u0089\u009d\u0006Ð\u0018\u00ady\u00940\u00992Ö~Ù^X\u00196\u0080\u001eqSâ\u0092\u009fØ/JN\u0096Ð©áüNöw\u0091\u0017p\u0087û\u009dè\nI\u0092&FQ1¼?\u008a\u0087@døW"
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
                     d = new Integer[22];
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "ó÷Ñ}\u0084é\u007f\u0095e0ê\u0015èn9h";
                  var7 = "ó÷Ñ}\u0084é\u007f\u0095e0ê\u0015èn9h".length();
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
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",34242>()) ^ (int)Constants.ci<"c",3808>();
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
                  Cipher.getInstance((String)Constants.cs<"c",20037>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",20038>()),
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
            throw new RuntimeException((String)Constants.cs<"c",20039>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",3809>()) << 24
            | (var10[5] & (int)Constants.ci<"c",3810>()) << 16
            | (var10[6] & (int)Constants.ci<"c",3811>()) << 8
            | var10[7] & (int)Constants.ci<"c",3812>();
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
            (String)Constants.cs<"c",20040>() + (String)Constants.cs<"c",20041>() + var1 + (String)Constants.cs<"c",20042>() + var2.toString(), var5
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
               case 0 -> 13;
               case 1 -> 35;
               case 2 -> 54;
               case 3 -> 23;
               case 4 -> 60;
               case 5 -> 24;
               case 6 -> 19;
               case 7 -> 38;
               case 8 -> 62;
               case 9 -> 8;
               case 10 -> 61;
               case 11 -> 41;
               case 12 -> 18;
               case 13 -> 11;
               case 14 -> 34;
               case 15 -> 37;
               case 16 -> 26;
               case 17 -> 21;
               case 18 -> 17;
               case 19 -> 47;
               case 20 -> 33;
               case 21 -> 22;
               case 22 -> 57;
               case 23 -> 42;
               case 24 -> 48;
               case 25 -> 56;
               case 26 -> 59;
               case 27 -> 12;
               case 28 -> 44;
               case 29 -> 14;
               case 30 -> 5;
               case 31 -> 63;
               case 32 -> 9;
               case 33 -> 10;
               case 34 -> 53;
               case 35 -> 36;
               case 36 -> 7;
               case 37 -> 58;
               case 38 -> 28;
               case 39 -> 43;
               case 40 -> 20;
               case 41 -> 49;
               case 42 -> 15;
               case 43 -> 4;
               case 44 -> 25;
               case 45 -> 50;
               case 46 -> 29;
               case 47 -> 39;
               case 48 -> 30;
               case 49 -> 51;
               case 50 -> 52;
               case 51 -> 46;
               case 52 -> 31;
               case 53 -> 0;
               case 54 -> 32;
               case 55 -> 1;
               case 56 -> 3;
               case 57 -> 16;
               case 58 -> 45;
               case 59 -> 55;
               case 60 -> 6;
               case 61 -> 2;
               case 62 -> 27;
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

            j[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      Object[] var10000 = i;
      i[0] = (String)Constants.cs<"c",20043>();
      var10000[1] = boolean.class;
      j[1] = (String)Constants.cs<"c",20044>();
      var10000[2] = (String)Constants.cs<"c",20045>();
      var10000[3] = (String)Constants.cs<"c",20046>();
      var10000[4] = (String)Constants.cs<"c",20047>();
      var10000[5] = float.class;
      j[5] = (String)Constants.cs<"c",20048>();
      var10000[6] = (String)Constants.cs<"c",20049>();
      var10000[7] = (String)Constants.cs<"c",20050>();
      var10000[8] = (String)Constants.cs<"c",20051>();
      var10000[9] = int.class;
      j[9] = (String)Constants.cs<"c",20052>();
      var10000[10] = (String)Constants.cs<"c",20053>();
      var10000[11] = (String)Constants.cs<"c",20054>();
      var10000[12] = void.class;
      j[12] = (String)Constants.cs<"c",20055>();
      var10000[13] = (String)Constants.cs<"c",20056>();
      var10000[14] = (String)Constants.cs<"c",20057>();
      var10000[15] = (String)Constants.cs<"c",20058>();
      var10000[16] = (String)Constants.cs<"c",20059>();
      var10000[17] = (String)Constants.cs<"c",20060>();
      var10000[18] = (String)Constants.cs<"c",20061>();
      var10000[19] = (String)Constants.cs<"c",20062>();
      var10000[20] = (String)Constants.cs<"c",20063>();
      var10000[21] = (String)Constants.cs<"c",20064>();
      var10000[22] = (String)Constants.cs<"c",20065>();
      var10000[23] = (String)Constants.cs<"c",20066>();
      var10000[24] = (String)Constants.cs<"c",20067>();
      var10000[25] = (String)Constants.cs<"c",20068>();
      var10000[26] = (String)Constants.cs<"c",20069>();
      var10000[27] = (String)Constants.cs<"c",20070>();
      var10000[28] = (String)Constants.cs<"c",20071>();
      var10000[29] = double.class;
      j[29] = (String)Constants.cs<"c",20072>();
      var10000[30] = (String)Constants.cs<"c",20073>();
      var10000[31] = (String)Constants.cs<"c",20074>();
      var10000[32] = (String)Constants.cs<"c",20075>();
      var10000[33] = (String)Constants.cs<"c",20076>();
      var10000[34] = long.class;
      j[34] = (String)Constants.cs<"c",20077>();
      var10000[35] = (String)Constants.cs<"c",20078>();
      var10000[36] = (String)Constants.cs<"c",20079>();
      var10000[37] = (String)Constants.cs<"c",20080>();
      var10000[38] = (String)Constants.cs<"c",20081>();
      var10000[39] = (String)Constants.cs<"c",20082>();
      var10000[40] = (String)Constants.cs<"c",20083>();
      var10000[41] = (String)Constants.cs<"c",20084>();
      var10000[42] = (String)Constants.cs<"c",20085>();
      var10000[43] = (String)Constants.cs<"c",20086>();
      var10000[44] = (String)Constants.cs<"c",20087>();
      var10000[45] = (String)Constants.cs<"c",20088>();
      var10000[46] = (String)Constants.cs<"c",20089>();
      var10000[47] = (String)Constants.cs<"c",20090>();
      var10000[48] = (String)Constants.cs<"c",20091>();
      var10000[49] = (String)Constants.cs<"c",20092>();
      var10000[50] = (String)Constants.cs<"c",20093>();
      var10000[51] = (String)Constants.cs<"c",20094>();
      var10000[52] = (String)Constants.cs<"c",20095>();
      var10000[53] = (String)Constants.cs<"c",20096>();
      var10000[54] = (String)Constants.cs<"c",20097>();
      var10000[55] = (String)Constants.cs<"c",20098>();
      var10000[56] = (String)Constants.cs<"c",20099>();
      var10000[57] = (String)Constants.cs<"c",20100>();
      var10000[58] = (String)Constants.cs<"c",20101>();
      var10000[59] = (String)Constants.cs<"c",20102>();
      var10000[60] = (String)Constants.cs<"c",20103>();
      var10000[61] = (String)Constants.cs<"c",20104>();
      var10000[62] = (String)Constants.cs<"c",20105>();
      var10000[63] = (String)Constants.cs<"c",20106>();
      var10000[64] = (String)Constants.cs<"c",20107>();
      var10000[65] = (String)Constants.cs<"c",20108>();
      var10000[66] = (String)Constants.cs<"c",20109>();
      var10000[67] = (String)Constants.cs<"c",20110>();
      var10000[68] = (String)Constants.cs<"c",20111>();
      var10000[69] = (String)Constants.cs<"c",20112>();
      var10000[70] = (String)Constants.cs<"c",20113>();
      var10000[71] = (String)Constants.cs<"c",20114>();
      var10000[72] = (String)Constants.cs<"c",20115>();
      var10000[73] = (String)Constants.cs<"c",20116>();
      var10000[74] = (String)Constants.cs<"c",20117>();
      var10000[75] = (String)Constants.cs<"c",20118>();
      var10000[76] = (String)Constants.cs<"c",20119>();
      var10000[77] = (String)Constants.cs<"c",20120>();
      var10000[78] = (String)Constants.cs<"c",20121>();
      var10000[79] = (String)Constants.cs<"c",20122>();
      var10000[80] = (String)Constants.cs<"c",20123>();
      var10000[81] = (String)Constants.cs<"c",20124>();
      var10000[82] = (String)Constants.cs<"c",20125>();
      var10000[83] = (String)Constants.cs<"c",20126>();
      var10000[84] = (String)Constants.cs<"c",20127>();
      var10000[85] = (String)Constants.cs<"c",20128>();
      var10000[86] = (String)Constants.cs<"c",20129>();
      var10000[87] = (String)Constants.cs<"c",20130>();
      var10000[88] = (String)Constants.cs<"c",20131>();
      var10000[89] = (String)Constants.cs<"c",20132>();
      var10000[90] = (String)Constants.cs<"c",20133>();
      var10000[91] = (String)Constants.cs<"c",20134>();
      var10000[92] = (String)Constants.cs<"c",20135>();
      var10000[93] = (String)Constants.cs<"c",20136>();
      var10000[94] = (String)Constants.cs<"c",20137>();
      var10000[95] = (String)Constants.cs<"c",20138>();
      var10000[96] = (String)Constants.cs<"c",20139>();
      var10000[97] = (String)Constants.cs<"c",20140>();
      var10000[98] = (String)Constants.cs<"c",20141>();
      var10000[99] = (String)Constants.cs<"c",20142>();
      var10000[100] = (String)Constants.cs<"c",20143>();
      var10000[101] = (String)Constants.cs<"c",20144>();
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

            if (var12.getName().equals((String)Constants.cs<"c",20145>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",20146>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",34243>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",20147>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",34244>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",20148>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",20149>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",20150>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",34245>(), 0L);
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
         if (var8 != 206 && var8 != 'P' && var8 != 224 && var8 != 236) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'y') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 234) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 206) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'P') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 224) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",20151>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",20152>()))
            .append((String)Constants.cs<"c",20153>())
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
            (String)Constants.cs<"c",20154>() + (String)Constants.cs<"c",20155>() + var1 + (String)Constants.cs<"c",20156>() + var2.toString(), var5
         );
      }
   }
}
