package dev.krypton;

import com.mojang.blaze3d.pipeline.RenderPipeline;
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
import net.minecraft.class_11278;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_4587;
import org.joml.FrustumIntersection;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;

public class 9x {
   public static final Matrix4f 4;
   private static class_11278 3;
   private static final Matrix4f 9k;
   private static final Matrix4f 6;
   private static float 98;
   private static float 9;
   private static float 0;
   private static float 2;
   private static final FrustumIntersection 8;
   private static final Matrix4f 99;
   private static boolean 9C;
   private static final Matrix4f 9M;
   private static final Matrix4f 9T;
   private static final Vector4f 7;
   public static class_243 1;
   public static boolean 9f;
   public final 9s 9L;
   public final 9s 9R;
   private final RenderPipeline 5;
   private final RenderPipeline 93;
   private static String[] 97;
   private static final long a = dev.krypton.d.a(3378422559832483930L, -3582194082940698510L, MethodHandles.lookup().lookupClass()).a(93874684964341L);
   private static final String b;
   private static final long[] c;
   private static final Integer[] d;
   private static final Map e;
   private static final Object[] f = new Object[160];
   private static final String[] g = new String[160];

   private static class_11278 _/* $VF was: 2*/(Object[] param0) {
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
      // 0c: getstatic dev/krypton/9x.a J
      // 0f: lload 1
      // 10: lxor
      // 11: lstore 1
      // 12: invokestatic dev/krypton/3h.1 ()[Ldev/krypton/0Z;
      // 15: astore 3
      // 16: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48711 ]
      // 19: lload 1
      // 1a: invokedynamic R (JJ)Lnet/minecraft/class_11278; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f: aload 3
      // 20: ifnonnull 55
      // 23: ifnonnull 4c
      // 26: goto 2d
      // 29: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2c: athrow
      // 2d: new net/minecraft/class_11278
      // 30: dup
      // 31: getstatic dev/krypton/9x.b Ljava/lang/String;
      // 34: ldc c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 976 ]
      // 36: ldc c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 977 ]
      // 38: bipush 1
      // 39: invokespecial net/minecraft/class_11278.<init> (Ljava/lang/String;FFZ)V
      // 3c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48712 ]
      // 3f: lload 1
      // 40: invokedynamic ç (Lnet/minecraft/class_11278;JJ)V bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: goto 4c
      // 48: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4b: athrow
      // 4c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48713 ]
      // 4f: lload 1
      // 50: invokedynamic R (JJ)Lnet/minecraft/class_11278; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: areturn
   }

   public _x/* $VF was: 9x*/(long var1, RenderPipeline var3, RenderPipeline var4) {
      var1 = a ^ var1;
      long var5 = (var1 ^ (long)Constants.cl<"c",48714>()) & (long)Constants.cl<"c",48715>();
      super();
      this.9L = new 9s(var3, var5);
      this.9R = new 9s(var4, var5);
      this.5 = var3;
      this.93 = var4;
   }

   public static void _/* $VF was: 0*/(Object[] param0) {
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
      // 00c: getstatic dev/krypton/9x.a J
      // 00f: lload 1
      // 010: lxor
      // 011: lstore 1
      // 012: lload 1
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48716 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48717 ]
      // 01b: land
      // 01c: lstore 3
      // 01d: dup2
      // 01e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48718 ]
      // 021: lxor
      // 022: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48719 ]
      // 025: land
      // 026: lstore 5
      // 028: dup2
      // 029: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48720 ]
      // 02c: lxor
      // 02d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48721 ]
      // 030: land
      // 031: lstore 7
      // 033: pop2
      // 034: invokestatic dev/krypton/3h.1 ()[Ldev/krypton/0Z;
      // 037: astore 9
      // 039: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48722 ]
      // 03c: lload 1
      // 03d: invokedynamic R (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48723 ]
      // 045: lload 1
      // 046: invokedynamic Å (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48724 ]
      // 04e: lload 1
      // 04f: invokedynamic Å (Ljava/lang/Object;JJ)I bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: i2d
      // 055: lload 5
      // 057: bipush 1
      // 058: anewarray 4
      // 05b: dup_x2
      // 05c: dup_x2
      // 05d: pop
      // 05e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 061: bipush 0
      // 062: swap
      // 063: aastore
      // 064: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48725 ]
      // 067: lload 1
      // 068: invokedynamic ë (Ljava/lang/Object;JJ)D bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: ddiv
      // 06e: d2f
      // 06f: fstore 10
      // 071: aload 9
      // 073: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48726 ]
      // 076: lload 1
      // 077: invokedynamic R (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48727 ]
      // 07f: lload 1
      // 080: invokedynamic Å (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48728 ]
      // 088: lload 1
      // 089: invokedynamic Å (Ljava/lang/Object;JJ)I bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: i2d
      // 08f: lload 5
      // 091: bipush 1
      // 092: anewarray 4
      // 095: dup_x2
      // 096: dup_x2
      // 097: pop
      // 098: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 09b: bipush 0
      // 09c: swap
      // 09d: aastore
      // 09e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48729 ]
      // 0a1: lload 1
      // 0a2: invokedynamic ë (Ljava/lang/Object;JJ)D bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: ddiv
      // 0a8: d2f
      // 0a9: fstore 11
      // 0ab: ifnonnull 127
      // 0ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48730 ]
      // 0b1: lload 1
      // 0b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48731 ]
      // 0b5: lcmp
      // 0b6: ifgt 0f2
      // 0b9: lload 1
      // 0ba: invokedynamic R (JJ)Ldev/krypton/2z; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: ifnull 0f0
      // 0c2: goto 0c9
      // 0c5: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c8: athrow
      // 0c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48732 ]
      // 0cc: lload 1
      // 0cd: invokedynamic R (JJ)Ldev/krypton/2z; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: lload 3
      // 0d3: bipush 1
      // 0d4: anewarray 4
      // 0d7: dup_x2
      // 0d8: dup_x2
      // 0d9: pop
      // 0da: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0dd: bipush 0
      // 0de: swap
      // 0df: aastore
      // 0e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48733 ]
      // 0e3: lload 1
      // 0e4: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: goto 0f0
      // 0ec: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ef: athrow
      // 0f0: lload 7
      // 0f2: bipush 1
      // 0f3: anewarray 4
      // 0f6: dup_x2
      // 0f7: dup_x2
      // 0f8: pop
      // 0f9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0fc: bipush 0
      // 0fd: swap
      // 0fe: aastore
      // 0ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48734 ]
      // 102: lload 1
      // 103: invokedynamic ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_11278; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: fload 10
      // 10a: fload 11
      // 10c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48735 ]
      // 10f: lload 1
      // 110: invokedynamic Å (Ljava/lang/Object;FFJJ)Lcom/mojang/blaze3d/buffers/GpuBufferSlice; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48736 ]
      // 118: lload 1
      // 119: invokedynamic R (JJ)Lnet/minecraft/class_10366; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48737 ]
      // 121: lload 1
      // 122: invokedynamic ë (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: aload 9
      // 129: ifnonnull 1b5
      // 12c: fload 10
      // 12e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48738 ]
      // 131: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48739 ]
      // 134: lload 1
      // 135: lcmp
      // 136: iflt 1a8
      // 139: lload 1
      // 13a: invokedynamic R (JJ)F bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: fcmpl
      // 140: ifne 16c
      // 143: goto 14a
      // 146: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 149: athrow
      // 14a: fload 11
      // 14c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48740 ]
      // 14f: lload 1
      // 150: invokedynamic R (JJ)F bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: fcmpl
      // 156: aload 9
      // 158: ifnonnull 1dd
      // 15b: goto 162
      // 15e: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 161: athrow
      // 162: ifeq 1c0
      // 165: goto 16c
      // 168: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 16b: athrow
      // 16c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48741 ]
      // 16f: lload 1
      // 170: invokedynamic R (JJ)Lorg/joml/Matrix4f; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 175: lload 7
      // 177: bipush 1
      // 178: anewarray 4
      // 17b: dup_x2
      // 17c: dup_x2
      // 17d: pop
      // 17e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 181: bipush 0
      // 182: swap
      // 183: aastore
      // 184: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48742 ]
      // 187: lload 1
      // 188: invokedynamic ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_11278; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18d: checkcast dev/krypton/40
      // 190: fload 10
      // 192: fload 11
      // 194: invokeinterface dev/krypton/40.krypton$callGetMatrix (FF)Lorg/joml/Matrix4f; 3
      // 199: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48743 ]
      // 19c: lload 1
      // 19d: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)Lorg/joml/Matrix4f; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a2: pop
      // 1a3: fload 10
      // 1a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48744 ]
      // 1a8: lload 1
      // 1a9: invokedynamic ç (FJJ)V bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ae: goto 1b5
      // 1b1: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1b4: athrow
      // 1b5: fload 11
      // 1b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48745 ]
      // 1ba: lload 1
      // 1bb: invokedynamic ç (FJJ)V bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48746 ]
      // 1c3: lload 1
      // 1c4: invokedynamic R (JJ)Lorg/joml/Matrix4f; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48747 ]
      // 1cc: lload 1
      // 1cd: invokedynamic R (JJ)Lorg/joml/Matrix4f; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48748 ]
      // 1d5: lload 1
      // 1d6: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)Lorg/joml/Matrix4f; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1db: pop
      // 1dc: bipush 0
      // 1dd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48749 ]
      // 1e0: lload 1
      // 1e1: invokedynamic ç (ZJJ)V bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e6: return
   }

   public static void _B/* $VF was: 9B*/(Object[] param0) {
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
      // 00c: getstatic dev/krypton/9x.a J
      // 00f: lload 1
      // 010: lxor
      // 011: lstore 1
      // 012: lload 1
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48750 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48751 ]
      // 01b: land
      // 01c: lstore 3
      // 01d: dup2
      // 01e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48752 ]
      // 021: lxor
      // 022: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48753 ]
      // 025: land
      // 026: lstore 5
      // 028: pop2
      // 029: invokestatic dev/krypton/3h.1 ()[Ldev/krypton/0Z;
      // 02c: astore 7
      // 02e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48754 ]
      // 031: lload 1
      // 032: invokedynamic R (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 037: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48755 ]
      // 03a: lload 1
      // 03b: invokedynamic Å (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48756 ]
      // 043: lload 1
      // 044: invokedynamic Å (Ljava/lang/Object;JJ)I bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48757 ]
      // 04c: lload 1
      // 04d: invokedynamic R (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48758 ]
      // 055: lload 1
      // 056: invokedynamic Å (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48759 ]
      // 05e: lload 1
      // 05f: invokedynamic Å (Ljava/lang/Object;JJ)I bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: idiv
      // 065: i2f
      // 066: fstore 8
      // 068: aload 7
      // 06a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48760 ]
      // 06d: lload 1
      // 06e: invokedynamic R (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48761 ]
      // 076: lload 1
      // 077: invokedynamic Å (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48762 ]
      // 07f: lload 1
      // 080: invokedynamic Å (Ljava/lang/Object;JJ)I bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48763 ]
      // 088: lload 1
      // 089: invokedynamic R (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48764 ]
      // 091: lload 1
      // 092: invokedynamic Å (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48765 ]
      // 09a: lload 1
      // 09b: invokedynamic Å (Ljava/lang/Object;JJ)I bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: idiv
      // 0a1: i2f
      // 0a2: fstore 9
      // 0a4: ifnonnull 120
      // 0a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48766 ]
      // 0aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48767 ]
      // 0ad: lload 1
      // 0ae: lcmp
      // 0af: ifle 0eb
      // 0b2: lload 1
      // 0b3: invokedynamic R (JJ)Ldev/krypton/2z; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: ifnull 0e9
      // 0bb: goto 0c2
      // 0be: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c1: athrow
      // 0c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48768 ]
      // 0c5: lload 1
      // 0c6: invokedynamic R (JJ)Ldev/krypton/2z; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: lload 3
      // 0cc: bipush 1
      // 0cd: anewarray 4
      // 0d0: dup_x2
      // 0d1: dup_x2
      // 0d2: pop
      // 0d3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d6: bipush 0
      // 0d7: swap
      // 0d8: aastore
      // 0d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48769 ]
      // 0dc: lload 1
      // 0dd: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: goto 0e9
      // 0e5: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0e8: athrow
      // 0e9: lload 5
      // 0eb: bipush 1
      // 0ec: anewarray 4
      // 0ef: dup_x2
      // 0f0: dup_x2
      // 0f1: pop
      // 0f2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f5: bipush 0
      // 0f6: swap
      // 0f7: aastore
      // 0f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48770 ]
      // 0fb: lload 1
      // 0fc: invokedynamic ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_11278; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: fload 8
      // 103: fload 9
      // 105: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48771 ]
      // 108: lload 1
      // 109: invokedynamic Å (Ljava/lang/Object;FFJJ)Lcom/mojang/blaze3d/buffers/GpuBufferSlice; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48772 ]
      // 111: lload 1
      // 112: invokedynamic R (JJ)Lnet/minecraft/class_10366; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48773 ]
      // 11a: lload 1
      // 11b: invokedynamic ë (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: aload 7
      // 122: ifnonnull 1ae
      // 125: fload 8
      // 127: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48774 ]
      // 12a: lload 1
      // 12b: lcmp
      // 12c: ifle 19e
      // 12f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48775 ]
      // 132: lload 1
      // 133: invokedynamic R (JJ)F bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: fcmpl
      // 139: ifne 165
      // 13c: goto 143
      // 13f: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 142: athrow
      // 143: fload 9
      // 145: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48776 ]
      // 148: lload 1
      // 149: invokedynamic R (JJ)F bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: fcmpl
      // 14f: aload 7
      // 151: ifnonnull 1d6
      // 154: goto 15b
      // 157: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 15a: athrow
      // 15b: ifeq 1b9
      // 15e: goto 165
      // 161: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 164: athrow
      // 165: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48777 ]
      // 168: lload 1
      // 169: invokedynamic R (JJ)Lorg/joml/Matrix4f; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e: lload 5
      // 170: bipush 1
      // 171: anewarray 4
      // 174: dup_x2
      // 175: dup_x2
      // 176: pop
      // 177: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 17a: bipush 0
      // 17b: swap
      // 17c: aastore
      // 17d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48778 ]
      // 180: lload 1
      // 181: invokedynamic ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_11278; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 186: checkcast dev/krypton/40
      // 189: fload 8
      // 18b: fload 9
      // 18d: invokeinterface dev/krypton/40.krypton$callGetMatrix (FF)Lorg/joml/Matrix4f; 3
      // 192: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48779 ]
      // 195: lload 1
      // 196: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)Lorg/joml/Matrix4f; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19b: pop
      // 19c: fload 8
      // 19e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48780 ]
      // 1a1: lload 1
      // 1a2: invokedynamic ç (FJJ)V bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a7: goto 1ae
      // 1aa: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1ad: athrow
      // 1ae: fload 9
      // 1b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48781 ]
      // 1b3: lload 1
      // 1b4: invokedynamic ç (FJJ)V bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48782 ]
      // 1bc: lload 1
      // 1bd: invokedynamic R (JJ)Lorg/joml/Matrix4f; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48783 ]
      // 1c5: lload 1
      // 1c6: invokedynamic R (JJ)Lorg/joml/Matrix4f; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48784 ]
      // 1ce: lload 1
      // 1cf: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)Lorg/joml/Matrix4f; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d4: pop
      // 1d5: bipush 1
      // 1d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48785 ]
      // 1d9: lload 1
      // 1da: invokedynamic ç (ZJJ)V bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1df: return
   }

   public static Vector3f _/* $VF was: 5*/(Object[] var0) {
      double var1 = (Double)var0[0];
      long var7 = (Long)var0[3];
      double var5 = (Double)var0[2];
      double var3 = (Double)var0[1];
      var7 = a ^ var7;
      long var9 = (var7 ^ (long)Constants.cl<"c",48786>()) & (long)Constants.cl<"c",48787>();
      Vector3f var11 = new Vector3f();

      try {
         Object[] var10006 = new Object[]{null, null, null, var5, var11};
         var10006[2] = var3;
         var10006[1] = var1;
         var10006[0] = var9;
         if (b<"ë">(var10006, (long)Constants.cl<"c",48788>(), var7)) {
            return var11;
         }
      } catch (2Q var12) {
         throw a(var12);
      }

      return null;
   }

   public static boolean _/* $VF was: 5*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 3
      // 003: aaload
      // 004: checkcast java/lang/Double
      // 007: invokevirtual java/lang/Double.doubleValue ()D
      // 00a: dstore 8
      // 00c: dup
      // 00d: bipush 1
      // 00e: aaload
      // 00f: checkcast java/lang/Double
      // 012: invokevirtual java/lang/Double.doubleValue ()D
      // 015: dstore 4
      // 017: dup
      // 018: bipush 0
      // 019: aaload
      // 01a: checkcast java/lang/Long
      // 01d: invokevirtual java/lang/Long.longValue ()J
      // 020: lstore 2
      // 021: dup
      // 022: bipush 2
      // 023: aaload
      // 024: checkcast java/lang/Double
      // 027: invokevirtual java/lang/Double.doubleValue ()D
      // 02a: dstore 6
      // 02c: pop
      // 02d: getstatic dev/krypton/9x.a J
      // 030: lload 2
      // 031: lxor
      // 032: lstore 2
      // 033: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48789 ]
      // 036: lload 2
      // 037: invokedynamic R (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48790 ]
      // 03f: lload 2
      // 040: invokedynamic à (Ljava/lang/Object;JJ)Lnet/minecraft/class_757; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48791 ]
      // 048: lload 2
      // 049: invokedynamic Å (Ljava/lang/Object;JJ)Lnet/minecraft/class_4184; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48792 ]
      // 051: lload 2
      // 052: invokedynamic Å (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: astore 11
      // 059: invokestatic dev/krypton/3h.1 ()[Ldev/krypton/0Z;
      // 05c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48793 ]
      // 05f: lload 2
      // 060: invokedynamic R (JJ)Lorg/joml/Vector4f; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: dload 4
      // 067: aload 11
      // 069: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48794 ]
      // 06c: lload 2
      // 06d: invokedynamic à (Ljava/lang/Object;JJ)D bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: dsub
      // 073: d2f
      // 074: dload 6
      // 076: aload 11
      // 078: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48795 ]
      // 07b: lload 2
      // 07c: invokedynamic à (Ljava/lang/Object;JJ)D bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: dsub
      // 082: d2f
      // 083: dload 8
      // 085: aload 11
      // 087: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48796 ]
      // 08a: lload 2
      // 08b: invokedynamic à (Ljava/lang/Object;JJ)D bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: dsub
      // 091: d2f
      // 092: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 978 ]
      // 095: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48797 ]
      // 098: lload 2
      // 099: invokedynamic Å (Ljava/lang/Object;FFFFJJ)Lorg/joml/Vector4f; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: pop
      // 09f: astore 10
      // 0a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48798 ]
      // 0a4: lload 2
      // 0a5: invokedynamic R (JJ)Lorg/joml/Vector4f; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48799 ]
      // 0ad: lload 2
      // 0ae: invokedynamic R (JJ)Lorg/joml/Matrix4f; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48800 ]
      // 0b6: lload 2
      // 0b7: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)Lorg/joml/Vector4f; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: pop
      // 0bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48801 ]
      // 0c0: lload 2
      // 0c1: invokedynamic R (JJ)Lorg/joml/Vector4f; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48802 ]
      // 0c9: lload 2
      // 0ca: invokedynamic à (Ljava/lang/Object;JJ)F bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: aload 10
      // 0d1: ifnonnull 106
      // 0d4: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 979 ]
      // 0d7: lload 2
      // 0d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48803 ]
      // 0db: lcmp
      // 0dc: ifgt 105
      // 0df: fcmpg
      // 0e0: ifgt 0f0
      // 0e3: goto 0ea
      // 0e6: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0e9: athrow
      // 0ea: bipush 0
      // 0eb: ireturn
      // 0ec: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ef: athrow
      // 0f0: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 980 ]
      // 0f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48804 ]
      // 0f6: lload 2
      // 0f7: invokedynamic R (JJ)Lorg/joml/Vector4f; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48805 ]
      // 0ff: lload 2
      // 100: invokedynamic à (Ljava/lang/Object;JJ)F bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: fdiv
      // 106: fstore 12
      // 108: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48806 ]
      // 10b: lload 2
      // 10c: invokedynamic R (JJ)Lorg/joml/Vector4f; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48807 ]
      // 114: lload 2
      // 115: invokedynamic à (Ljava/lang/Object;JJ)F bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: fload 12
      // 11c: fmul
      // 11d: fstore 13
      // 11f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48808 ]
      // 122: lload 2
      // 123: invokedynamic R (JJ)Lorg/joml/Vector4f; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48809 ]
      // 12b: lload 2
      // 12c: invokedynamic à (Ljava/lang/Object;JJ)F bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: fload 12
      // 133: fmul
      // 134: fstore 14
      // 136: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48810 ]
      // 139: lload 2
      // 13a: invokedynamic R (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48811 ]
      // 142: lload 2
      // 143: invokedynamic Å (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48812 ]
      // 14b: lload 2
      // 14c: invokedynamic Å (Ljava/lang/Object;JJ)I bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: i2f
      // 152: fstore 15
      // 154: fload 13
      // 156: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 981 ]
      // 159: fmul
      // 15a: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 982 ]
      // 15d: fadd
      // 15e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48813 ]
      // 161: lload 2
      // 162: invokedynamic R (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48814 ]
      // 16a: lload 2
      // 16b: invokedynamic Å (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48815 ]
      // 173: lload 2
      // 174: invokedynamic Å (Ljava/lang/Object;JJ)I bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: i2f
      // 17a: fmul
      // 17b: fload 15
      // 17d: fdiv
      // 17e: fstore 16
      // 180: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 983 ]
      // 183: fload 14
      // 185: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 984 ]
      // 188: fmul
      // 189: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 985 ]
      // 18c: fadd
      // 18d: fsub
      // 18e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48816 ]
      // 191: lload 2
      // 192: invokedynamic R (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48817 ]
      // 19a: lload 2
      // 19b: invokedynamic Å (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48818 ]
      // 1a3: lload 2
      // 1a4: invokedynamic Å (Ljava/lang/Object;JJ)I bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: i2f
      // 1aa: fmul
      // 1ab: fload 15
      // 1ad: fdiv
      // 1ae: fstore 17
      // 1b0: aload 0
      // 1b1: bipush 4
      // 1b2: aaload
      // 1b3: checkcast org/joml/Vector3f
      // 1b6: fload 16
      // 1b8: fload 17
      // 1ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48819 ]
      // 1bd: lload 2
      // 1be: invokedynamic R (JJ)Lorg/joml/Vector4f; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48820 ]
      // 1c6: lload 2
      // 1c7: invokedynamic à (Ljava/lang/Object;JJ)F bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: fload 12
      // 1ce: fmul
      // 1cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48821 ]
      // 1d2: lload 2
      // 1d3: invokedynamic Å (Ljava/lang/Object;FFFJJ)Lorg/joml/Vector3f; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d8: pop
      // 1d9: bipush 1
      // 1da: ireturn
   }

   public static void _5/* $VF was: 35*/(Object[] var0) {
      Matrix4f var2 = (Matrix4f)var0[0];
      long var3 = (Long)var0[2];
      Matrix4f var1 = (Matrix4f)var0[1];
      var3 = a ^ var3;
      b<"Å">(b<"R">((long)Constants.cl<"c",48822>(), var3), var2, (long)Constants.cl<"c",48823>(), var3);
      b<"Å">(b<"R">((long)Constants.cl<"c",48824>(), var3), var2, (long)Constants.cl<"c",48825>(), var3);
      b<"Å">(b<"R">((long)Constants.cl<"c",48826>(), var3), var1, (long)Constants.cl<"c",48827>(), var3);
      b<"Å">(
         b<"R">((long)Constants.cl<"c",48828>(), var3),
         b<"Å">(var2, var1, b<"R">((long)Constants.cl<"c",48829>(), var3), (long)Constants.cl<"c",48830>(), var3),
         (long)Constants.cl<"c",48831>(),
         var3
      );
      b<"ç">((boolean)a<"h">((int)Constants.ci<"c",5729>(), (long)Constants.cl<"c",48832>() ^ var3), (long)Constants.cl<"c",48833>(), var3);
      b<"ç">((boolean)a<"h">((int)Constants.ci<"c",5730>(), (long)Constants.cl<"c",48834>() ^ var3), (long)Constants.cl<"c",48835>(), var3);
      Matrix4f var5 = b<"Å">(new Matrix4f(var2), (long)Constants.cl<"c",48836>(), var3);
      Matrix4f var6 = b<"Å">(new Matrix4f(var1), (long)Constants.cl<"c",48837>(), var3);
      Vector4f var7 = b<"Å">(
         b<"Å">(
            new Vector4f((float)Constants.cf<"c",986>(), (float)Constants.cf<"c",987>(), (float)Constants.cf<"c",988>(), (float)Constants.cf<"c",989>()),
            var5,
            (long)Constants.cl<"c",48838>(),
            var3
         ),
         var6,
         (long)Constants.cl<"c",48839>(),
         var3
      );
      b<"Å">(var7, b<"à">(var7, (long)Constants.cl<"c",48840>(), var3), (long)Constants.cl<"c",48841>(), var3);
      class_243 var8 = b<"Å">(
         b<"Å">(b<"à">(b<"R">((long)Constants.cl<"c",48842>(), var3), (long)Constants.cl<"c",48843>(), var3), (long)Constants.cl<"c",48844>(), var3),
         (long)Constants.cl<"c",48845>(),
         var3
      );
      b<"ç">(
         new class_243(
            b<"à">(var8, (long)Constants.cl<"c",48846>(), var3) + b<"à">(var7, (long)Constants.cl<"c",48847>(), var3),
            b<"à">(var8, (long)Constants.cl<"c",48848>(), var3) + b<"à">(var7, (long)Constants.cl<"c",48849>(), var3),
            b<"à">(var8, (long)Constants.cl<"c",48850>(), var3) + b<"à">(var7, (long)Constants.cl<"c",48851>(), var3)
         ),
         (long)Constants.cl<"c",48852>(),
         var3
      );
   }

   public void _f/* $VF was: 9f*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = (var2 ^ (long)Constants.cl<"c",48853>()) & (long)Constants.cl<"c",48854>();
      b<"Å">(b<"à">(this, (long)Constants.cl<"c",48855>(), var2), new Object[]{var4}, (long)Constants.cl<"c",48856>(), var2);
      b<"Å">(b<"à">(this, (long)Constants.cl<"c",48857>(), var2), new Object[]{var4}, (long)Constants.cl<"c",48858>(), var2);
   }

   public void _/* $VF was: 3*/(Object[] var1) {
      class_4587 var2 = (class_4587)var1[1];
      long var3 = (Long)var1[0];
      var3 = a ^ var3;
      long var5 = (var3 ^ (long)Constants.cl<"c",48859>()) & (long)Constants.cl<"c",48860>();
      long var7 = (var3 ^ (long)Constants.cl<"c",48861>()) & (long)Constants.cl<"c",48862>();
      long var9 = (var3 ^ (long)Constants.cl<"c",48863>()) & (long)Constants.cl<"c",48864>();
      long var11 = (var3 ^ (long)Constants.cl<"c",48865>()) & (long)Constants.cl<"c",48866>();
      long var13 = (var3 ^ (long)Constants.cl<"c",48867>()) & (long)Constants.cl<"c",48868>();
      b<"Å">(
         b<"Å">(
            b<"Å">(
               b<"Å">(
                  b<"ë">(new Object[]{var13}, (long)Constants.cl<"c",48869>(), var3),
                  new Object[]{var11, b<"Å">(b<"ë">((long)Constants.cl<"c",48870>(), var3), (long)Constants.cl<"c",48871>(), var3)},
                  (long)Constants.cl<"c",48872>(),
                  var3
               ),
               new Object[]{var5, b<"à">(this, (long)Constants.cl<"c",48873>(), var3)},
               (long)Constants.cl<"c",48874>(),
               var3
            ),
            new Object[]{b<"à">(this, (long)Constants.cl<"c",48875>(), var3), var9, var2},
            (long)Constants.cl<"c",48876>(),
            var3
         ),
         new Object[]{var7},
         (long)Constants.cl<"c",48877>(),
         var3
      );
      b<"Å">(
         b<"Å">(
            b<"Å">(
               b<"Å">(
                  b<"ë">(new Object[]{var13}, (long)Constants.cl<"c",48878>(), var3),
                  new Object[]{var11, b<"Å">(b<"ë">((long)Constants.cl<"c",48879>(), var3), (long)Constants.cl<"c",48880>(), var3)},
                  (long)Constants.cl<"c",48881>(),
                  var3
               ),
               new Object[]{var5, b<"à">(this, (long)Constants.cl<"c",48882>(), var3)},
               (long)Constants.cl<"c",48883>(),
               var3
            ),
            new Object[]{b<"à">(this, (long)Constants.cl<"c",48884>(), var3), var9, var2},
            (long)Constants.cl<"c",48885>(),
            var3
         ),
         new Object[]{var7},
         (long)Constants.cl<"c",48886>(),
         var3
      );
   }

   public void _/* $VF was: 5*/(Object[] var1) {
      double var9 = (Double)var1[3];
      2l var2 = (2l)var1[8];
      2l var17 = (2l)var1[7];
      double var7 = (Double)var1[2];
      double var13 = (Double)var1[5];
      double var3 = (Double)var1[0];
      double var15 = (Double)var1[6];
      long var11 = (Long)var1[4];
      double var5 = (Double)var1[1];
      var11 = a ^ var11;
      long var18 = (var11 ^ (long)Constants.cl<"c",48887>()) & (long)Constants.cl<"c",48888>();
      long var20 = (var11 ^ (long)Constants.cl<"c",48889>()) & (long)Constants.cl<"c",48890>();
      long var10001 = (var11 ^ (long)Constants.cl<"c",48891>()) & (long)Constants.cl<"c",48892>();
      int var22 = (int)(var10001 >>> 32);
      long var23 = var10001 << 32 >>> 32;
      long var25 = (var11 ^ (long)Constants.cl<"c",48893>()) & (long)Constants.cl<"c",48894>();
      long var27 = (var11 ^ (long)Constants.cl<"c",48895>()) & (long)Constants.cl<"c",48896>();
      b<"Å">(b<"à">(this, (long)Constants.cl<"c",48897>(), var11), new Object[]{var25}, (long)Constants.cl<"c",48898>(), var11);
      9s var10000 = b<"à">(this, (long)Constants.cl<"c",48899>(), var11);
      9s var30 = b<"à">(this, (long)Constants.cl<"c",48900>(), var11);
      Object[] var10007 = new Object[]{null, null, null, var27};
      var10007[2] = var7;
      var10007[1] = var5;
      var10007[0] = var3;
      int var31 = b<"Å">(
         b<"Å">(b<"Å">(var30, var10007, (long)Constants.cl<"c",48901>(), var11), new Object[]{var17, var20}, (long)Constants.cl<"c",48902>(), var11),
         new Object[]{var18},
         (long)Constants.cl<"c",48903>(),
         var11
      );
      9s var10002 = b<"à">(this, (long)Constants.cl<"c",48904>(), var11);
      Object[] var10008 = new Object[]{null, null, null, var27};
      var10008[2] = var15;
      var10008[1] = var13;
      var10008[0] = var9;
      int var32 = b<"Å">(
         b<"Å">(b<"Å">(var10002, var10008, (long)Constants.cl<"c",48905>(), var11), new Object[]{var2, var20}, (long)Constants.cl<"c",48906>(), var11),
         new Object[]{var18},
         (long)Constants.cl<"c",48907>(),
         var11
      );
      Object[] var10006 = new Object[]{null, null, null, var23};
      var10006[2] = var22;
      var10006[1] = var32;
      var10006[0] = var31;
      b<"Å">(var10000, var10006, (long)Constants.cl<"c",48908>(), var11);
   }

   public void _/* $VF was: 8*/(Object[] var1) {
      2l var2 = (2l)var1[7];
      long var5 = (Long)var1[1];
      double var13 = (Double)var1[5];
      double var11 = (Double)var1[4];
      double var15 = (Double)var1[6];
      double var7 = (Double)var1[2];
      double var3 = (Double)var1[0];
      double var9 = (Double)var1[3];
      var5 = a ^ var5;
      long var17 = (var5 ^ (long)Constants.cl<"c",48909>()) & (long)Constants.cl<"c",48910>();
      Object[] var10011 = new Object[]{null, null, null, null, null, null, var15, var2, var2};
      var10011[5] = var13;
      var10011[4] = var17;
      var10011[3] = var11;
      var10011[2] = var9;
      var10011[1] = var7;
      var10011[0] = var3;
      b<"Å">(this, var10011, (long)Constants.cl<"c",48911>(), var5);
   }

   public void _K/* $VF was: 2K*/(Object[] param1) {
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
      // 00d: bipush 0
      // 00e: aaload
      // 00f: checkcast java/lang/Double
      // 012: invokevirtual java/lang/Double.doubleValue ()D
      // 015: dstore 4
      // 017: dup
      // 018: bipush 4
      // 019: aaload
      // 01a: checkcast java/lang/Double
      // 01d: invokevirtual java/lang/Double.doubleValue ()D
      // 020: dstore 12
      // 022: dup
      // 023: bipush 8
      // 025: aaload
      // 026: checkcast java/lang/Integer
      // 029: invokevirtual java/lang/Integer.intValue ()I
      // 02c: istore 3
      // 02d: dup
      // 02e: bipush 7
      // 030: aaload
      // 031: checkcast dev/krypton/2l
      // 034: astore 2
      // 035: dup
      // 036: bipush 1
      // 037: aaload
      // 038: checkcast java/lang/Double
      // 03b: invokevirtual java/lang/Double.doubleValue ()D
      // 03e: dstore 6
      // 040: dup
      // 041: bipush 5
      // 042: aaload
      // 043: checkcast java/lang/Double
      // 046: invokevirtual java/lang/Double.doubleValue ()D
      // 049: dstore 14
      // 04b: dup
      // 04c: bipush 2
      // 04d: aaload
      // 04e: checkcast java/lang/Long
      // 051: invokevirtual java/lang/Long.longValue ()J
      // 054: lstore 8
      // 056: dup
      // 057: bipush 6
      // 059: aaload
      // 05a: checkcast java/lang/Double
      // 05d: invokevirtual java/lang/Double.doubleValue ()D
      // 060: dstore 16
      // 062: pop
      // 063: getstatic dev/krypton/9x.a J
      // 066: lload 8
      // 068: lxor
      // 069: lstore 8
      // 06b: lload 8
      // 06d: dup2
      // 06e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48912 ]
      // 071: lxor
      // 072: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48913 ]
      // 075: land
      // 076: lstore 18
      // 078: dup2
      // 079: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48914 ]
      // 07c: lxor
      // 07d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48915 ]
      // 080: land
      // 081: lstore 20
      // 083: pop2
      // 084: invokestatic dev/krypton/3h.1 ()[Ldev/krypton/0Z;
      // 087: astore 22
      // 089: aload 2
      // 08a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48916 ]
      // 08d: lload 8
      // 08f: invokedynamic à (Ljava/lang/Object;JJ)I bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: aload 22
      // 096: ifnonnull 107
      // 099: ifle 10a
      // 09c: goto 0a3
      // 09f: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a2: athrow
      // 0a3: dload 4
      // 0a5: dload 6
      // 0a7: dload 10
      // 0a9: dload 12
      // 0ab: dload 14
      // 0ad: dload 16
      // 0af: lload 20
      // 0b1: bipush 7
      // 0b3: anewarray 4
      // 0b6: dup_x2
      // 0b7: dup_x2
      // 0b8: pop
      // 0b9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0bc: bipush 6
      // 0be: swap
      // 0bf: aastore
      // 0c0: dup_x2
      // 0c1: dup_x2
      // 0c2: pop
      // 0c3: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0c6: bipush 5
      // 0c7: swap
      // 0c8: aastore
      // 0c9: dup_x2
      // 0ca: dup_x2
      // 0cb: pop
      // 0cc: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0cf: bipush 4
      // 0d0: swap
      // 0d1: aastore
      // 0d2: dup_x2
      // 0d3: dup_x2
      // 0d4: pop
      // 0d5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0d8: bipush 3
      // 0d9: swap
      // 0da: aastore
      // 0db: dup_x2
      // 0dc: dup_x2
      // 0dd: pop
      // 0de: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0e1: bipush 2
      // 0e2: swap
      // 0e3: aastore
      // 0e4: dup_x2
      // 0e5: dup_x2
      // 0e6: pop
      // 0e7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0ea: bipush 1
      // 0eb: swap
      // 0ec: aastore
      // 0ed: dup_x2
      // 0ee: dup_x2
      // 0ef: pop
      // 0f0: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0f3: bipush 0
      // 0f4: swap
      // 0f5: aastore
      // 0f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48917 ]
      // 0f9: lload 8
      // 0fb: invokedynamic ë (Ljava/lang/Object;JJ)Z bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: goto 107
      // 103: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 106: athrow
      // 107: ifne 10b
      // 10a: return
      // 10b: aload 0
      // 10c: dload 4
      // 10e: dload 6
      // 110: dload 10
      // 112: dload 12
      // 114: lload 18
      // 116: dload 14
      // 118: dload 16
      // 11a: aload 2
      // 11b: iload 3
      // 11c: bipush 9
      // 11e: anewarray 4
      // 121: dup_x1
      // 122: swap
      // 123: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 126: bipush 8
      // 128: swap
      // 129: aastore
      // 12a: dup_x1
      // 12b: swap
      // 12c: bipush 7
      // 12e: swap
      // 12f: aastore
      // 130: dup_x2
      // 131: dup_x2
      // 132: pop
      // 133: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 136: bipush 6
      // 138: swap
      // 139: aastore
      // 13a: dup_x2
      // 13b: dup_x2
      // 13c: pop
      // 13d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 140: bipush 5
      // 141: swap
      // 142: aastore
      // 143: dup_x2
      // 144: dup_x2
      // 145: pop
      // 146: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 149: bipush 4
      // 14a: swap
      // 14b: aastore
      // 14c: dup_x2
      // 14d: dup_x2
      // 14e: pop
      // 14f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 152: bipush 3
      // 153: swap
      // 154: aastore
      // 155: dup_x2
      // 156: dup_x2
      // 157: pop
      // 158: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 15b: bipush 2
      // 15c: swap
      // 15d: aastore
      // 15e: dup_x2
      // 15f: dup_x2
      // 160: pop
      // 161: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 164: bipush 1
      // 165: swap
      // 166: aastore
      // 167: dup_x2
      // 168: dup_x2
      // 169: pop
      // 16a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 16d: bipush 0
      // 16e: swap
      // 16f: aastore
      // 170: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48918 ]
      // 173: lload 8
      // 175: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17a: return
   }

   private void _p/* $VF was: 2p*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.code.cfg.ExceptionRangeCFG.isCircular()" because "range" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.graphToStatement(DomHelper.java:84)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:203)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 0000: aload 1
      // 0001: dup
      // 0002: bipush 1
      // 0003: aaload
      // 0004: checkcast java/lang/Double
      // 0007: invokevirtual java/lang/Double.doubleValue ()D
      // 000a: dstore 6
      // 000c: dup
      // 000d: bipush 0
      // 000e: aaload
      // 000f: checkcast java/lang/Double
      // 0012: invokevirtual java/lang/Double.doubleValue ()D
      // 0015: dstore 4
      // 0017: dup
      // 0018: bipush 2
      // 0019: aaload
      // 001a: checkcast java/lang/Double
      // 001d: invokevirtual java/lang/Double.doubleValue ()D
      // 0020: dstore 8
      // 0022: dup
      // 0023: bipush 7
      // 0025: aaload
      // 0026: checkcast dev/krypton/2l
      // 0029: astore 3
      // 002a: dup
      // 002b: bipush 3
      // 002c: aaload
      // 002d: checkcast java/lang/Double
      // 0030: invokevirtual java/lang/Double.doubleValue ()D
      // 0033: dstore 10
      // 0035: dup
      // 0036: bipush 5
      // 0037: aaload
      // 0038: checkcast java/lang/Double
      // 003b: invokevirtual java/lang/Double.doubleValue ()D
      // 003e: dstore 14
      // 0040: dup
      // 0041: bipush 4
      // 0042: aaload
      // 0043: checkcast java/lang/Long
      // 0046: invokevirtual java/lang/Long.longValue ()J
      // 0049: lstore 12
      // 004b: dup
      // 004c: bipush 6
      // 004e: aaload
      // 004f: checkcast java/lang/Double
      // 0052: invokevirtual java/lang/Double.doubleValue ()D
      // 0055: dstore 16
      // 0057: dup
      // 0058: bipush 8
      // 005a: aaload
      // 005b: checkcast java/lang/Integer
      // 005e: invokevirtual java/lang/Integer.intValue ()I
      // 0061: istore 2
      // 0062: pop
      // 0063: getstatic dev/krypton/9x.a J
      // 0066: lload 12
      // 0068: lxor
      // 0069: lstore 12
      // 006b: lload 12
      // 006d: dup2
      // 006e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48919 ]
      // 0071: lxor
      // 0072: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48920 ]
      // 0075: land
      // 0076: lstore 18
      // 0078: dup2
      // 0079: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48921 ]
      // 007c: lxor
      // 007d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48922 ]
      // 0080: land
      // 0081: lstore 20
      // 0083: dup2
      // 0084: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48923 ]
      // 0087: lxor
      // 0088: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48924 ]
      // 008b: land
      // 008c: dup2
      // 008d: bipush 32
      // 008f: lushr
      // 0090: l2i
      // 0091: istore 22
      // 0093: dup2
      // 0094: bipush 32
      // 0096: lshl
      // 0097: bipush 32
      // 0099: lushr
      // 009a: lstore 23
      // 009c: pop2
      // 009d: dup2
      // 009e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48925 ]
      // 00a1: lxor
      // 00a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48926 ]
      // 00a5: land
      // 00a6: lstore 25
      // 00a8: dup2
      // 00a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48927 ]
      // 00ac: lxor
      // 00ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48928 ]
      // 00b0: land
      // 00b1: lstore 27
      // 00b3: dup2
      // 00b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48929 ]
      // 00b7: lxor
      // 00b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48930 ]
      // 00bb: land
      // 00bc: lstore 29
      // 00be: pop2
      // 00bf: aload 0
      // 00c0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48931 ]
      // 00c3: lload 12
      // 00c5: invokedynamic à (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00ca: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5731 ]
      // 00cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48932 ]
      // 00d0: lload 12
      // 00d2: lxor
      // 00d3: invokedynamic h (IJ)I bsm=dev/krypton/9x.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00d8: lload 25
      // 00da: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5732 ]
      // 00dd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48933 ]
      // 00e0: lload 12
      // 00e2: lxor
      // 00e3: invokedynamic h (IJ)I bsm=dev/krypton/9x.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00e8: bipush 3
      // 00e9: anewarray 4
      // 00ec: dup_x1
      // 00ed: swap
      // 00ee: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 00f1: bipush 2
      // 00f2: swap
      // 00f3: aastore
      // 00f4: dup_x2
      // 00f5: dup_x2
      // 00f6: pop
      // 00f7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 00fa: bipush 1
      // 00fb: swap
      // 00fc: aastore
      // 00fd: dup_x1
      // 00fe: swap
      // 00ff: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0102: bipush 0
      // 0103: swap
      // 0104: aastore
      // 0105: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48934 ]
      // 0108: lload 12
      // 010a: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 010f: invokestatic dev/krypton/3h.1 ()[Ldev/krypton/0Z;
      // 0112: aload 0
      // 0113: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48935 ]
      // 0116: lload 12
      // 0118: invokedynamic à (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011d: dload 4
      // 011f: dload 6
      // 0121: dload 8
      // 0123: lload 29
      // 0125: bipush 4
      // 0126: anewarray 4
      // 0129: dup_x2
      // 012a: dup_x2
      // 012b: pop
      // 012c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 012f: bipush 3
      // 0130: swap
      // 0131: aastore
      // 0132: dup_x2
      // 0133: dup_x2
      // 0134: pop
      // 0135: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0138: bipush 2
      // 0139: swap
      // 013a: aastore
      // 013b: dup_x2
      // 013c: dup_x2
      // 013d: pop
      // 013e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0141: bipush 1
      // 0142: swap
      // 0143: aastore
      // 0144: dup_x2
      // 0145: dup_x2
      // 0146: pop
      // 0147: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 014a: bipush 0
      // 014b: swap
      // 014c: aastore
      // 014d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48936 ]
      // 0150: lload 12
      // 0152: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0157: aload 3
      // 0158: lload 20
      // 015a: bipush 2
      // 015b: anewarray 4
      // 015e: dup_x2
      // 015f: dup_x2
      // 0160: pop
      // 0161: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0164: bipush 1
      // 0165: swap
      // 0166: aastore
      // 0167: dup_x1
      // 0168: swap
      // 0169: bipush 0
      // 016a: swap
      // 016b: aastore
      // 016c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48937 ]
      // 016f: lload 12
      // 0171: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0176: lload 18
      // 0178: bipush 1
      // 0179: anewarray 4
      // 017c: dup_x2
      // 017d: dup_x2
      // 017e: pop
      // 017f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0182: bipush 0
      // 0183: swap
      // 0184: aastore
      // 0185: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48938 ]
      // 0188: lload 12
      // 018a: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 018f: istore 32
      // 0191: aload 0
      // 0192: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48939 ]
      // 0195: lload 12
      // 0197: invokedynamic à (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 019c: dload 4
      // 019e: dload 6
      // 01a0: dload 16
      // 01a2: lload 29
      // 01a4: bipush 4
      // 01a5: anewarray 4
      // 01a8: dup_x2
      // 01a9: dup_x2
      // 01aa: pop
      // 01ab: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 01ae: bipush 3
      // 01af: swap
      // 01b0: aastore
      // 01b1: dup_x2
      // 01b2: dup_x2
      // 01b3: pop
      // 01b4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 01b7: bipush 2
      // 01b8: swap
      // 01b9: aastore
      // 01ba: dup_x2
      // 01bb: dup_x2
      // 01bc: pop
      // 01bd: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 01c0: bipush 1
      // 01c1: swap
      // 01c2: aastore
      // 01c3: dup_x2
      // 01c4: dup_x2
      // 01c5: pop
      // 01c6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 01c9: bipush 0
      // 01ca: swap
      // 01cb: aastore
      // 01cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48940 ]
      // 01cf: lload 12
      // 01d1: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01d6: aload 3
      // 01d7: lload 20
      // 01d9: bipush 2
      // 01da: anewarray 4
      // 01dd: dup_x2
      // 01de: dup_x2
      // 01df: pop
      // 01e0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 01e3: bipush 1
      // 01e4: swap
      // 01e5: aastore
      // 01e6: dup_x1
      // 01e7: swap
      // 01e8: bipush 0
      // 01e9: swap
      // 01ea: aastore
      // 01eb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48941 ]
      // 01ee: lload 12
      // 01f0: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01f5: lload 18
      // 01f7: bipush 1
      // 01f8: anewarray 4
      // 01fb: dup_x2
      // 01fc: dup_x2
      // 01fd: pop
      // 01fe: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0201: bipush 0
      // 0202: swap
      // 0203: aastore
      // 0204: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48942 ]
      // 0207: lload 12
      // 0209: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 020e: istore 33
      // 0210: aload 0
      // 0211: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48943 ]
      // 0214: lload 12
      // 0216: invokedynamic à (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021b: dload 10
      // 021d: dload 6
      // 021f: dload 8
      // 0221: lload 29
      // 0223: bipush 4
      // 0224: anewarray 4
      // 0227: dup_x2
      // 0228: dup_x2
      // 0229: pop
      // 022a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 022d: bipush 3
      // 022e: swap
      // 022f: aastore
      // 0230: dup_x2
      // 0231: dup_x2
      // 0232: pop
      // 0233: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0236: bipush 2
      // 0237: swap
      // 0238: aastore
      // 0239: dup_x2
      // 023a: dup_x2
      // 023b: pop
      // 023c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 023f: bipush 1
      // 0240: swap
      // 0241: aastore
      // 0242: dup_x2
      // 0243: dup_x2
      // 0244: pop
      // 0245: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0248: bipush 0
      // 0249: swap
      // 024a: aastore
      // 024b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48944 ]
      // 024e: lload 12
      // 0250: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0255: aload 3
      // 0256: lload 20
      // 0258: bipush 2
      // 0259: anewarray 4
      // 025c: dup_x2
      // 025d: dup_x2
      // 025e: pop
      // 025f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0262: bipush 1
      // 0263: swap
      // 0264: aastore
      // 0265: dup_x1
      // 0266: swap
      // 0267: bipush 0
      // 0268: swap
      // 0269: aastore
      // 026a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48945 ]
      // 026d: lload 12
      // 026f: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0274: lload 18
      // 0276: bipush 1
      // 0277: anewarray 4
      // 027a: dup_x2
      // 027b: dup_x2
      // 027c: pop
      // 027d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0280: bipush 0
      // 0281: swap
      // 0282: aastore
      // 0283: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48946 ]
      // 0286: lload 12
      // 0288: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 028d: istore 34
      // 028f: astore 31
      // 0291: aload 0
      // 0292: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48947 ]
      // 0295: lload 12
      // 0297: invokedynamic à (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 029c: dload 10
      // 029e: dload 6
      // 02a0: dload 16
      // 02a2: lload 29
      // 02a4: bipush 4
      // 02a5: anewarray 4
      // 02a8: dup_x2
      // 02a9: dup_x2
      // 02aa: pop
      // 02ab: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 02ae: bipush 3
      // 02af: swap
      // 02b0: aastore
      // 02b1: dup_x2
      // 02b2: dup_x2
      // 02b3: pop
      // 02b4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 02b7: bipush 2
      // 02b8: swap
      // 02b9: aastore
      // 02ba: dup_x2
      // 02bb: dup_x2
      // 02bc: pop
      // 02bd: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 02c0: bipush 1
      // 02c1: swap
      // 02c2: aastore
      // 02c3: dup_x2
      // 02c4: dup_x2
      // 02c5: pop
      // 02c6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 02c9: bipush 0
      // 02ca: swap
      // 02cb: aastore
      // 02cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48948 ]
      // 02cf: lload 12
      // 02d1: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d6: aload 3
      // 02d7: lload 20
      // 02d9: bipush 2
      // 02da: anewarray 4
      // 02dd: dup_x2
      // 02de: dup_x2
      // 02df: pop
      // 02e0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 02e3: bipush 1
      // 02e4: swap
      // 02e5: aastore
      // 02e6: dup_x1
      // 02e7: swap
      // 02e8: bipush 0
      // 02e9: swap
      // 02ea: aastore
      // 02eb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48949 ]
      // 02ee: lload 12
      // 02f0: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f5: lload 18
      // 02f7: bipush 1
      // 02f8: anewarray 4
      // 02fb: dup_x2
      // 02fc: dup_x2
      // 02fd: pop
      // 02fe: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0301: bipush 0
      // 0302: swap
      // 0303: aastore
      // 0304: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48950 ]
      // 0307: lload 12
      // 0309: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 030e: istore 35
      // 0310: aload 0
      // 0311: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48951 ]
      // 0314: lload 12
      // 0316: invokedynamic à (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031b: dload 4
      // 031d: dload 14
      // 031f: dload 8
      // 0321: lload 29
      // 0323: bipush 4
      // 0324: anewarray 4
      // 0327: dup_x2
      // 0328: dup_x2
      // 0329: pop
      // 032a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 032d: bipush 3
      // 032e: swap
      // 032f: aastore
      // 0330: dup_x2
      // 0331: dup_x2
      // 0332: pop
      // 0333: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0336: bipush 2
      // 0337: swap
      // 0338: aastore
      // 0339: dup_x2
      // 033a: dup_x2
      // 033b: pop
      // 033c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 033f: bipush 1
      // 0340: swap
      // 0341: aastore
      // 0342: dup_x2
      // 0343: dup_x2
      // 0344: pop
      // 0345: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0348: bipush 0
      // 0349: swap
      // 034a: aastore
      // 034b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48952 ]
      // 034e: lload 12
      // 0350: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0355: aload 3
      // 0356: lload 20
      // 0358: bipush 2
      // 0359: anewarray 4
      // 035c: dup_x2
      // 035d: dup_x2
      // 035e: pop
      // 035f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0362: bipush 1
      // 0363: swap
      // 0364: aastore
      // 0365: dup_x1
      // 0366: swap
      // 0367: bipush 0
      // 0368: swap
      // 0369: aastore
      // 036a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48953 ]
      // 036d: lload 12
      // 036f: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0374: lload 18
      // 0376: bipush 1
      // 0377: anewarray 4
      // 037a: dup_x2
      // 037b: dup_x2
      // 037c: pop
      // 037d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0380: bipush 0
      // 0381: swap
      // 0382: aastore
      // 0383: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48954 ]
      // 0386: lload 12
      // 0388: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038d: istore 36
      // 038f: aload 0
      // 0390: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48955 ]
      // 0393: lload 12
      // 0395: invokedynamic à (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039a: dload 4
      // 039c: dload 14
      // 039e: dload 16
      // 03a0: lload 29
      // 03a2: bipush 4
      // 03a3: anewarray 4
      // 03a6: dup_x2
      // 03a7: dup_x2
      // 03a8: pop
      // 03a9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 03ac: bipush 3
      // 03ad: swap
      // 03ae: aastore
      // 03af: dup_x2
      // 03b0: dup_x2
      // 03b1: pop
      // 03b2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 03b5: bipush 2
      // 03b6: swap
      // 03b7: aastore
      // 03b8: dup_x2
      // 03b9: dup_x2
      // 03ba: pop
      // 03bb: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 03be: bipush 1
      // 03bf: swap
      // 03c0: aastore
      // 03c1: dup_x2
      // 03c2: dup_x2
      // 03c3: pop
      // 03c4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 03c7: bipush 0
      // 03c8: swap
      // 03c9: aastore
      // 03ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48956 ]
      // 03cd: lload 12
      // 03cf: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d4: aload 3
      // 03d5: lload 20
      // 03d7: bipush 2
      // 03d8: anewarray 4
      // 03db: dup_x2
      // 03dc: dup_x2
      // 03dd: pop
      // 03de: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 03e1: bipush 1
      // 03e2: swap
      // 03e3: aastore
      // 03e4: dup_x1
      // 03e5: swap
      // 03e6: bipush 0
      // 03e7: swap
      // 03e8: aastore
      // 03e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48957 ]
      // 03ec: lload 12
      // 03ee: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f3: lload 18
      // 03f5: bipush 1
      // 03f6: anewarray 4
      // 03f9: dup_x2
      // 03fa: dup_x2
      // 03fb: pop
      // 03fc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 03ff: bipush 0
      // 0400: swap
      // 0401: aastore
      // 0402: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48958 ]
      // 0405: lload 12
      // 0407: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040c: istore 37
      // 040e: aload 0
      // 040f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48959 ]
      // 0412: lload 12
      // 0414: invokedynamic à (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0419: dload 10
      // 041b: dload 14
      // 041d: dload 8
      // 041f: lload 29
      // 0421: bipush 4
      // 0422: anewarray 4
      // 0425: dup_x2
      // 0426: dup_x2
      // 0427: pop
      // 0428: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 042b: bipush 3
      // 042c: swap
      // 042d: aastore
      // 042e: dup_x2
      // 042f: dup_x2
      // 0430: pop
      // 0431: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0434: bipush 2
      // 0435: swap
      // 0436: aastore
      // 0437: dup_x2
      // 0438: dup_x2
      // 0439: pop
      // 043a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 043d: bipush 1
      // 043e: swap
      // 043f: aastore
      // 0440: dup_x2
      // 0441: dup_x2
      // 0442: pop
      // 0443: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0446: bipush 0
      // 0447: swap
      // 0448: aastore
      // 0449: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48960 ]
      // 044c: lload 12
      // 044e: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0453: aload 3
      // 0454: lload 20
      // 0456: bipush 2
      // 0457: anewarray 4
      // 045a: dup_x2
      // 045b: dup_x2
      // 045c: pop
      // 045d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0460: bipush 1
      // 0461: swap
      // 0462: aastore
      // 0463: dup_x1
      // 0464: swap
      // 0465: bipush 0
      // 0466: swap
      // 0467: aastore
      // 0468: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48961 ]
      // 046b: lload 12
      // 046d: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0472: lload 18
      // 0474: bipush 1
      // 0475: anewarray 4
      // 0478: dup_x2
      // 0479: dup_x2
      // 047a: pop
      // 047b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 047e: bipush 0
      // 047f: swap
      // 0480: aastore
      // 0481: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48962 ]
      // 0484: lload 12
      // 0486: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048b: istore 38
      // 048d: aload 0
      // 048e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48963 ]
      // 0491: lload 12
      // 0493: invokedynamic à (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0498: dload 10
      // 049a: dload 14
      // 049c: dload 16
      // 049e: lload 29
      // 04a0: bipush 4
      // 04a1: anewarray 4
      // 04a4: dup_x2
      // 04a5: dup_x2
      // 04a6: pop
      // 04a7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 04aa: bipush 3
      // 04ab: swap
      // 04ac: aastore
      // 04ad: dup_x2
      // 04ae: dup_x2
      // 04af: pop
      // 04b0: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 04b3: bipush 2
      // 04b4: swap
      // 04b5: aastore
      // 04b6: dup_x2
      // 04b7: dup_x2
      // 04b8: pop
      // 04b9: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 04bc: bipush 1
      // 04bd: swap
      // 04be: aastore
      // 04bf: dup_x2
      // 04c0: dup_x2
      // 04c1: pop
      // 04c2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 04c5: bipush 0
      // 04c6: swap
      // 04c7: aastore
      // 04c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48964 ]
      // 04cb: lload 12
      // 04cd: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d2: aload 3
      // 04d3: lload 20
      // 04d5: bipush 2
      // 04d6: anewarray 4
      // 04d9: dup_x2
      // 04da: dup_x2
      // 04db: pop
      // 04dc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 04df: bipush 1
      // 04e0: swap
      // 04e1: aastore
      // 04e2: dup_x1
      // 04e3: swap
      // 04e4: bipush 0
      // 04e5: swap
      // 04e6: aastore
      // 04e7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48965 ]
      // 04ea: lload 12
      // 04ec: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f1: lload 18
      // 04f3: bipush 1
      // 04f4: anewarray 4
      // 04f7: dup_x2
      // 04f8: dup_x2
      // 04f9: pop
      // 04fa: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 04fd: bipush 0
      // 04fe: swap
      // 04ff: aastore
      // 0500: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48966 ]
      // 0503: lload 12
      // 0505: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050a: istore 39
      // 050c: iload 2
      // 050d: aload 31
      // 050f: ifnonnull 088b
      // 0512: ifne 0840
      // 0515: goto 051c
      // 0518: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 051b: athrow
      // 051c: aload 0
      // 051d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48967 ]
      // 0520: lload 12
      // 0522: invokedynamic à (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0527: iload 32
      // 0529: iload 36
      // 052b: iload 22
      // 052d: lload 23
      // 052f: bipush 4
      // 0530: anewarray 4
      // 0533: dup_x2
      // 0534: dup_x2
      // 0535: pop
      // 0536: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0539: bipush 3
      // 053a: swap
      // 053b: aastore
      // 053c: dup_x1
      // 053d: swap
      // 053e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0541: bipush 2
      // 0542: swap
      // 0543: aastore
      // 0544: dup_x1
      // 0545: swap
      // 0546: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0549: bipush 1
      // 054a: swap
      // 054b: aastore
      // 054c: dup_x1
      // 054d: swap
      // 054e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0551: bipush 0
      // 0552: swap
      // 0553: aastore
      // 0554: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48968 ]
      // 0557: lload 12
      // 0559: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055e: aload 31
      // 0560: aload 0
      // 0561: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48969 ]
      // 0564: lload 12
      // 0566: invokedynamic à (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056b: iload 33
      // 056d: iload 37
      // 056f: iload 22
      // 0571: lload 23
      // 0573: bipush 4
      // 0574: anewarray 4
      // 0577: dup_x2
      // 0578: dup_x2
      // 0579: pop
      // 057a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 057d: bipush 3
      // 057e: swap
      // 057f: aastore
      // 0580: dup_x1
      // 0581: swap
      // 0582: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0585: bipush 2
      // 0586: swap
      // 0587: aastore
      // 0588: dup_x1
      // 0589: swap
      // 058a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 058d: bipush 1
      // 058e: swap
      // 058f: aastore
      // 0590: dup_x1
      // 0591: swap
      // 0592: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0595: bipush 0
      // 0596: swap
      // 0597: aastore
      // 0598: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48970 ]
      // 059b: lload 12
      // 059d: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a2: aload 0
      // 05a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48971 ]
      // 05a6: lload 12
      // 05a8: invokedynamic à (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05ad: iload 34
      // 05af: iload 38
      // 05b1: iload 22
      // 05b3: lload 23
      // 05b5: bipush 4
      // 05b6: anewarray 4
      // 05b9: dup_x2
      // 05ba: dup_x2
      // 05bb: pop
      // 05bc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 05bf: bipush 3
      // 05c0: swap
      // 05c1: aastore
      // 05c2: dup_x1
      // 05c3: swap
      // 05c4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 05c7: bipush 2
      // 05c8: swap
      // 05c9: aastore
      // 05ca: dup_x1
      // 05cb: swap
      // 05cc: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 05cf: bipush 1
      // 05d0: swap
      // 05d1: aastore
      // 05d2: dup_x1
      // 05d3: swap
      // 05d4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 05d7: bipush 0
      // 05d8: swap
      // 05d9: aastore
      // 05da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48972 ]
      // 05dd: lload 12
      // 05df: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e4: aload 0
      // 05e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48973 ]
      // 05e8: lload 12
      // 05ea: invokedynamic à (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05ef: iload 35
      // 05f1: iload 39
      // 05f3: iload 22
      // 05f5: lload 23
      // 05f7: bipush 4
      // 05f8: anewarray 4
      // 05fb: dup_x2
      // 05fc: dup_x2
      // 05fd: pop
      // 05fe: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0601: bipush 3
      // 0602: swap
      // 0603: aastore
      // 0604: dup_x1
      // 0605: swap
      // 0606: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0609: bipush 2
      // 060a: swap
      // 060b: aastore
      // 060c: dup_x1
      // 060d: swap
      // 060e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0611: bipush 1
      // 0612: swap
      // 0613: aastore
      // 0614: dup_x1
      // 0615: swap
      // 0616: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0619: bipush 0
      // 061a: swap
      // 061b: aastore
      // 061c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48974 ]
      // 061f: lload 12
      // 0621: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0626: aload 0
      // 0627: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48975 ]
      // 062a: lload 12
      // 062c: invokedynamic à (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0631: iload 32
      // 0633: iload 33
      // 0635: iload 22
      // 0637: lload 23
      // 0639: bipush 4
      // 063a: anewarray 4
      // 063d: dup_x2
      // 063e: dup_x2
      // 063f: pop
      // 0640: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0643: bipush 3
      // 0644: swap
      // 0645: aastore
      // 0646: dup_x1
      // 0647: swap
      // 0648: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 064b: bipush 2
      // 064c: swap
      // 064d: aastore
      // 064e: dup_x1
      // 064f: swap
      // 0650: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0653: bipush 1
      // 0654: swap
      // 0655: aastore
      // 0656: dup_x1
      // 0657: swap
      // 0658: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 065b: bipush 0
      // 065c: swap
      // 065d: aastore
      // 065e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48976 ]
      // 0661: lload 12
      // 0663: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0668: aload 0
      // 0669: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48977 ]
      // 066c: lload 12
      // 066e: invokedynamic à (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0673: iload 34
      // 0675: iload 35
      // 0677: iload 22
      // 0679: lload 23
      // 067b: bipush 4
      // 067c: anewarray 4
      // 067f: dup_x2
      // 0680: dup_x2
      // 0681: pop
      // 0682: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0685: bipush 3
      // 0686: swap
      // 0687: aastore
      // 0688: dup_x1
      // 0689: swap
      // 068a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 068d: bipush 2
      // 068e: swap
      // 068f: aastore
      // 0690: dup_x1
      // 0691: swap
      // 0692: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0695: bipush 1
      // 0696: swap
      // 0697: aastore
      // 0698: dup_x1
      // 0699: swap
      // 069a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 069d: bipush 0
      // 069e: swap
      // 069f: aastore
      // 06a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48978 ]
      // 06a3: lload 12
      // 06a5: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06aa: aload 0
      // 06ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48979 ]
      // 06ae: lload 12
      // 06b0: invokedynamic à (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b5: iload 32
      // 06b7: iload 34
      // 06b9: iload 22
      // 06bb: lload 23
      // 06bd: bipush 4
      // 06be: anewarray 4
      // 06c1: dup_x2
      // 06c2: dup_x2
      // 06c3: pop
      // 06c4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 06c7: bipush 3
      // 06c8: swap
      // 06c9: aastore
      // 06ca: dup_x1
      // 06cb: swap
      // 06cc: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 06cf: bipush 2
      // 06d0: swap
      // 06d1: aastore
      // 06d2: dup_x1
      // 06d3: swap
      // 06d4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 06d7: bipush 1
      // 06d8: swap
      // 06d9: aastore
      // 06da: dup_x1
      // 06db: swap
      // 06dc: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 06df: bipush 0
      // 06e0: swap
      // 06e1: aastore
      // 06e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48980 ]
      // 06e5: lload 12
      // 06e7: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06ec: aload 0
      // 06ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48981 ]
      // 06f0: lload 12
      // 06f2: invokedynamic à (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f7: iload 33
      // 06f9: iload 35
      // 06fb: iload 22
      // 06fd: lload 23
      // 06ff: bipush 4
      // 0700: anewarray 4
      // 0703: dup_x2
      // 0704: dup_x2
      // 0705: pop
      // 0706: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0709: bipush 3
      // 070a: swap
      // 070b: aastore
      // 070c: dup_x1
      // 070d: swap
      // 070e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0711: bipush 2
      // 0712: swap
      // 0713: aastore
      // 0714: dup_x1
      // 0715: swap
      // 0716: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0719: bipush 1
      // 071a: swap
      // 071b: aastore
      // 071c: dup_x1
      // 071d: swap
      // 071e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0721: bipush 0
      // 0722: swap
      // 0723: aastore
      // 0724: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48982 ]
      // 0727: lload 12
      // 0729: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072e: aload 0
      // 072f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48983 ]
      // 0732: lload 12
      // 0734: invokedynamic à (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0739: iload 36
      // 073b: iload 37
      // 073d: iload 22
      // 073f: lload 23
      // 0741: bipush 4
      // 0742: anewarray 4
      // 0745: dup_x2
      // 0746: dup_x2
      // 0747: pop
      // 0748: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 074b: bipush 3
      // 074c: swap
      // 074d: aastore
      // 074e: dup_x1
      // 074f: swap
      // 0750: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0753: bipush 2
      // 0754: swap
      // 0755: aastore
      // 0756: dup_x1
      // 0757: swap
      // 0758: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 075b: bipush 1
      // 075c: swap
      // 075d: aastore
      // 075e: dup_x1
      // 075f: swap
      // 0760: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0763: bipush 0
      // 0764: swap
      // 0765: aastore
      // 0766: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48984 ]
      // 0769: lload 12
      // 076b: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0770: aload 0
      // 0771: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48985 ]
      // 0774: lload 12
      // 0776: invokedynamic à (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077b: iload 38
      // 077d: iload 39
      // 077f: iload 22
      // 0781: lload 23
      // 0783: bipush 4
      // 0784: anewarray 4
      // 0787: dup_x2
      // 0788: dup_x2
      // 0789: pop
      // 078a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 078d: bipush 3
      // 078e: swap
      // 078f: aastore
      // 0790: dup_x1
      // 0791: swap
      // 0792: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0795: bipush 2
      // 0796: swap
      // 0797: aastore
      // 0798: dup_x1
      // 0799: swap
      // 079a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 079d: bipush 1
      // 079e: swap
      // 079f: aastore
      // 07a0: dup_x1
      // 07a1: swap
      // 07a2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 07a5: bipush 0
      // 07a6: swap
      // 07a7: aastore
      // 07a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48986 ]
      // 07ab: lload 12
      // 07ad: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b2: aload 0
      // 07b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48987 ]
      // 07b6: lload 12
      // 07b8: invokedynamic à (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07bd: iload 36
      // 07bf: iload 38
      // 07c1: iload 22
      // 07c3: lload 23
      // 07c5: bipush 4
      // 07c6: anewarray 4
      // 07c9: dup_x2
      // 07ca: dup_x2
      // 07cb: pop
      // 07cc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 07cf: bipush 3
      // 07d0: swap
      // 07d1: aastore
      // 07d2: dup_x1
      // 07d3: swap
      // 07d4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 07d7: bipush 2
      // 07d8: swap
      // 07d9: aastore
      // 07da: dup_x1
      // 07db: swap
      // 07dc: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 07df: bipush 1
      // 07e0: swap
      // 07e1: aastore
      // 07e2: dup_x1
      // 07e3: swap
      // 07e4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 07e7: bipush 0
      // 07e8: swap
      // 07e9: aastore
      // 07ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48988 ]
      // 07ed: lload 12
      // 07ef: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f4: aload 0
      // 07f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48989 ]
      // 07f8: lload 12
      // 07fa: invokedynamic à (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07ff: iload 37
      // 0801: iload 39
      // 0803: iload 22
      // 0805: lload 23
      // 0807: bipush 4
      // 0808: anewarray 4
      // 080b: dup_x2
      // 080c: dup_x2
      // 080d: pop
      // 080e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0811: bipush 3
      // 0812: swap
      // 0813: aastore
      // 0814: dup_x1
      // 0815: swap
      // 0816: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0819: bipush 2
      // 081a: swap
      // 081b: aastore
      // 081c: dup_x1
      // 081d: swap
      // 081e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0821: bipush 1
      // 0822: swap
      // 0823: aastore
      // 0824: dup_x1
      // 0825: swap
      // 0826: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0829: bipush 0
      // 082a: swap
      // 082b: aastore
      // 082c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48990 ]
      // 082f: lload 12
      // 0831: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0836: ifnull 1376
      // 0839: goto 0840
      // 083c: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 083f: athrow
      // 0840: iload 2
      // 0841: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5733 ]
      // 0844: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48991 ]
      // 0847: lload 12
      // 0849: lxor
      // 084a: invokedynamic h (IJ)I bsm=dev/krypton/9x.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084f: aload 31
      // 0851: ifnonnull 0946
      // 0854: goto 085b
      // 0857: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 085a: athrow
      // 085b: lload 27
      // 085d: bipush 3
      // 085e: anewarray 4
      // 0861: dup_x2
      // 0862: dup_x2
      // 0863: pop
      // 0864: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0867: bipush 2
      // 0868: swap
      // 0869: aastore
      // 086a: dup_x1
      // 086b: swap
      // 086c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 086f: bipush 1
      // 0870: swap
      // 0871: aastore
      // 0872: dup_x1
      // 0873: swap
      // 0874: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0877: bipush 0
      // 0878: swap
      // 0879: aastore
      // 087a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48992 ]
      // 087d: lload 12
      // 087f: invokedynamic ë (Ljava/lang/Object;JJ)Z bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0884: goto 088b
      // 0887: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 088a: athrow
      // 088b: ifeq 0937
      // 088e: iload 2
      // 088f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5734 ]
      // 0892: lload 12
      // 0894: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48993 ]
      // 0897: lcmp
      // 0898: ifgt 0946
      // 089b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48994 ]
      // 089e: lload 12
      // 08a0: lxor
      // 08a1: invokedynamic h (IJ)I bsm=dev/krypton/9x.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a6: aload 31
      // 08a8: ifnonnull 0946
      // 08ab: goto 08b2
      // 08ae: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 08b1: athrow
      // 08b2: lload 27
      // 08b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48995 ]
      // 08b7: lload 12
      // 08b9: lcmp
      // 08ba: iflt 0941
      // 08bd: bipush 3
      // 08be: anewarray 4
      // 08c1: dup_x2
      // 08c2: dup_x2
      // 08c3: pop
      // 08c4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 08c7: bipush 2
      // 08c8: swap
      // 08c9: aastore
      // 08ca: dup_x1
      // 08cb: swap
      // 08cc: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 08cf: bipush 1
      // 08d0: swap
      // 08d1: aastore
      // 08d2: dup_x1
      // 08d3: swap
      // 08d4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 08d7: bipush 0
      // 08d8: swap
      // 08d9: aastore
      // 08da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48996 ]
      // 08dd: lload 12
      // 08df: invokedynamic ë (Ljava/lang/Object;JJ)Z bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e4: ifeq 0937
      // 08e7: goto 08ee
      // 08ea: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 08ed: athrow
      // 08ee: aload 0
      // 08ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48997 ]
      // 08f2: lload 12
      // 08f4: invokedynamic à (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f9: iload 32
      // 08fb: iload 36
      // 08fd: iload 22
      // 08ff: lload 23
      // 0901: bipush 4
      // 0902: anewarray 4
      // 0905: dup_x2
      // 0906: dup_x2
      // 0907: pop
      // 0908: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 090b: bipush 3
      // 090c: swap
      // 090d: aastore
      // 090e: dup_x1
      // 090f: swap
      // 0910: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0913: bipush 2
      // 0914: swap
      // 0915: aastore
      // 0916: dup_x1
      // 0917: swap
      // 0918: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 091b: bipush 1
      // 091c: swap
      // 091d: aastore
      // 091e: dup_x1
      // 091f: swap
      // 0920: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0923: bipush 0
      // 0924: swap
      // 0925: aastore
      // 0926: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48998 ]
      // 0929: lload 12
      // 092b: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0930: goto 0937
      // 0933: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0936: athrow
      // 0937: iload 2
      // 0938: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5735 ]
      // 093b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48999 ]
      // 093e: lload 12
      // 0940: lxor
      // 0941: invokedynamic h (IJ)I bsm=dev/krypton/9x.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0946: aload 31
      // 0948: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49000 ]
      // 094b: lload 12
      // 094d: lcmp
      // 094e: iflt 0a4a
      // 0951: ifnonnull 0a48
      // 0954: lload 27
      // 0956: lload 12
      // 0958: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49001 ]
      // 095b: lcmp
      // 095c: ifgt 0a43
      // 095f: bipush 3
      // 0960: anewarray 4
      // 0963: dup_x2
      // 0964: dup_x2
      // 0965: pop
      // 0966: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0969: bipush 2
      // 096a: swap
      // 096b: aastore
      // 096c: dup_x1
      // 096d: swap
      // 096e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0971: bipush 1
      // 0972: swap
      // 0973: aastore
      // 0974: dup_x1
      // 0975: swap
      // 0976: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0979: bipush 0
      // 097a: swap
      // 097b: aastore
      // 097c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49002 ]
      // 097f: lload 12
      // 0981: invokedynamic ë (Ljava/lang/Object;JJ)Z bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0986: ifeq 0a39
      // 0989: goto 0990
      // 098c: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 098f: athrow
      // 0990: iload 2
      // 0991: lload 12
      // 0993: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49003 ]
      // 0996: lcmp
      // 0997: ifgt 0a86
      // 099a: aload 31
      // 099c: ifnonnull 0a86
      // 099f: goto 09a6
      // 09a2: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 09a5: athrow
      // 09a6: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5736 ]
      // 09a9: lload 12
      // 09ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49004 ]
      // 09ae: lcmp
      // 09af: ifgt 0a3d
      // 09b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49005 ]
      // 09b5: lload 12
      // 09b7: lxor
      // 09b8: invokedynamic h (IJ)I bsm=dev/krypton/9x.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09bd: lload 27
      // 09bf: bipush 3
      // 09c0: anewarray 4
      // 09c3: dup_x2
      // 09c4: dup_x2
      // 09c5: pop
      // 09c6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 09c9: bipush 2
      // 09ca: swap
      // 09cb: aastore
      // 09cc: dup_x1
      // 09cd: swap
      // 09ce: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 09d1: bipush 1
      // 09d2: swap
      // 09d3: aastore
      // 09d4: dup_x1
      // 09d5: swap
      // 09d6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 09d9: bipush 0
      // 09da: swap
      // 09db: aastore
      // 09dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49006 ]
      // 09df: lload 12
      // 09e1: invokedynamic ë (Ljava/lang/Object;JJ)Z bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e6: ifeq 0a39
      // 09e9: goto 09f0
      // 09ec: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 09ef: athrow
      // 09f0: aload 0
      // 09f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49007 ]
      // 09f4: lload 12
      // 09f6: invokedynamic à (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09fb: iload 33
      // 09fd: iload 37
      // 09ff: iload 22
      // 0a01: lload 23
      // 0a03: bipush 4
      // 0a04: anewarray 4
      // 0a07: dup_x2
      // 0a08: dup_x2
      // 0a09: pop
      // 0a0a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a0d: bipush 3
      // 0a0e: swap
      // 0a0f: aastore
      // 0a10: dup_x1
      // 0a11: swap
      // 0a12: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0a15: bipush 2
      // 0a16: swap
      // 0a17: aastore
      // 0a18: dup_x1
      // 0a19: swap
      // 0a1a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0a1d: bipush 1
      // 0a1e: swap
      // 0a1f: aastore
      // 0a20: dup_x1
      // 0a21: swap
      // 0a22: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0a25: bipush 0
      // 0a26: swap
      // 0a27: aastore
      // 0a28: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49008 ]
      // 0a2b: lload 12
      // 0a2d: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a32: goto 0a39
      // 0a35: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a38: athrow
      // 0a39: iload 2
      // 0a3a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5737 ]
      // 0a3d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49009 ]
      // 0a40: lload 12
      // 0a42: lxor
      // 0a43: invokedynamic h (IJ)I bsm=dev/krypton/9x.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a48: aload 31
      // 0a4a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49010 ]
      // 0a4d: lload 12
      // 0a4f: lcmp
      // 0a50: iflt 0a65
      // 0a53: ifnonnull 0b41
      // 0a56: lload 27
      // 0a58: bipush 3
      // 0a59: anewarray 4
      // 0a5c: dup_x2
      // 0a5d: dup_x2
      // 0a5e: pop
      // 0a5f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a62: bipush 2
      // 0a63: swap
      // 0a64: aastore
      // 0a65: dup_x1
      // 0a66: swap
      // 0a67: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0a6a: bipush 1
      // 0a6b: swap
      // 0a6c: aastore
      // 0a6d: dup_x1
      // 0a6e: swap
      // 0a6f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0a72: bipush 0
      // 0a73: swap
      // 0a74: aastore
      // 0a75: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49011 ]
      // 0a78: lload 12
      // 0a7a: invokedynamic ë (Ljava/lang/Object;JJ)Z bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7f: goto 0a86
      // 0a82: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a85: athrow
      // 0a86: ifeq 0b32
      // 0a89: iload 2
      // 0a8a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5738 ]
      // 0a8d: lload 12
      // 0a8f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49012 ]
      // 0a92: lcmp
      // 0a93: ifge 0b41
      // 0a96: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49013 ]
      // 0a99: lload 12
      // 0a9b: lxor
      // 0a9c: invokedynamic h (IJ)I bsm=dev/krypton/9x.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa1: aload 31
      // 0aa3: ifnonnull 0b41
      // 0aa6: goto 0aad
      // 0aa9: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0aac: athrow
      // 0aad: lload 27
      // 0aaf: lload 12
      // 0ab1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49014 ]
      // 0ab4: lcmp
      // 0ab5: ifgt 0b3c
      // 0ab8: bipush 3
      // 0ab9: anewarray 4
      // 0abc: dup_x2
      // 0abd: dup_x2
      // 0abe: pop
      // 0abf: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ac2: bipush 2
      // 0ac3: swap
      // 0ac4: aastore
      // 0ac5: dup_x1
      // 0ac6: swap
      // 0ac7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0aca: bipush 1
      // 0acb: swap
      // 0acc: aastore
      // 0acd: dup_x1
      // 0ace: swap
      // 0acf: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ad2: bipush 0
      // 0ad3: swap
      // 0ad4: aastore
      // 0ad5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49015 ]
      // 0ad8: lload 12
      // 0ada: invokedynamic ë (Ljava/lang/Object;JJ)Z bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0adf: ifeq 0b32
      // 0ae2: goto 0ae9
      // 0ae5: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ae8: athrow
      // 0ae9: aload 0
      // 0aea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49016 ]
      // 0aed: lload 12
      // 0aef: invokedynamic à (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af4: iload 34
      // 0af6: iload 38
      // 0af8: iload 22
      // 0afa: lload 23
      // 0afc: bipush 4
      // 0afd: anewarray 4
      // 0b00: dup_x2
      // 0b01: dup_x2
      // 0b02: pop
      // 0b03: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b06: bipush 3
      // 0b07: swap
      // 0b08: aastore
      // 0b09: dup_x1
      // 0b0a: swap
      // 0b0b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0b0e: bipush 2
      // 0b0f: swap
      // 0b10: aastore
      // 0b11: dup_x1
      // 0b12: swap
      // 0b13: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0b16: bipush 1
      // 0b17: swap
      // 0b18: aastore
      // 0b19: dup_x1
      // 0b1a: swap
      // 0b1b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0b1e: bipush 0
      // 0b1f: swap
      // 0b20: aastore
      // 0b21: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49017 ]
      // 0b24: lload 12
      // 0b26: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2b: goto 0b32
      // 0b2e: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b31: athrow
      // 0b32: iload 2
      // 0b33: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5739 ]
      // 0b36: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49018 ]
      // 0b39: lload 12
      // 0b3b: lxor
      // 0b3c: invokedynamic h (IJ)I bsm=dev/krypton/9x.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b41: aload 31
      // 0b43: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49019 ]
      // 0b46: lload 12
      // 0b48: lcmp
      // 0b49: iflt 0b5e
      // 0b4c: ifnonnull 0c4f
      // 0b4f: lload 27
      // 0b51: bipush 3
      // 0b52: anewarray 4
      // 0b55: dup_x2
      // 0b56: dup_x2
      // 0b57: pop
      // 0b58: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b5b: bipush 2
      // 0b5c: swap
      // 0b5d: aastore
      // 0b5e: dup_x1
      // 0b5f: swap
      // 0b60: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0b63: bipush 1
      // 0b64: swap
      // 0b65: aastore
      // 0b66: dup_x1
      // 0b67: swap
      // 0b68: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0b6b: bipush 0
      // 0b6c: swap
      // 0b6d: aastore
      // 0b6e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49020 ]
      // 0b71: lload 12
      // 0b73: invokedynamic ë (Ljava/lang/Object;JJ)Z bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b78: lload 12
      // 0b7a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49021 ]
      // 0b7d: lcmp
      // 0b7e: ifgt 0c35
      // 0b81: ifeq 0c34
      // 0b84: goto 0b8b
      // 0b87: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b8a: athrow
      // 0b8b: iload 2
      // 0b8c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5740 ]
      // 0b8f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49022 ]
      // 0b92: lload 12
      // 0b94: lxor
      // 0b95: invokedynamic h (IJ)I bsm=dev/krypton/9x.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9a: lload 12
      // 0b9c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49023 ]
      // 0b9f: lcmp
      // 0ba0: ifgt 0c4f
      // 0ba3: aload 31
      // 0ba5: ifnonnull 0c4f
      // 0ba8: goto 0baf
      // 0bab: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0bae: athrow
      // 0baf: lload 27
      // 0bb1: bipush 3
      // 0bb2: anewarray 4
      // 0bb5: dup_x2
      // 0bb6: dup_x2
      // 0bb7: pop
      // 0bb8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0bbb: bipush 2
      // 0bbc: swap
      // 0bbd: aastore
      // 0bbe: dup_x1
      // 0bbf: swap
      // 0bc0: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0bc3: bipush 1
      // 0bc4: swap
      // 0bc5: aastore
      // 0bc6: dup_x1
      // 0bc7: swap
      // 0bc8: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0bcb: bipush 0
      // 0bcc: swap
      // 0bcd: aastore
      // 0bce: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49024 ]
      // 0bd1: lload 12
      // 0bd3: invokedynamic ë (Ljava/lang/Object;JJ)Z bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd8: lload 12
      // 0bda: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49025 ]
      // 0bdd: lcmp
      // 0bde: ifgt 0c35
      // 0be1: ifeq 0c34
      // 0be4: goto 0beb
      // 0be7: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0bea: athrow
      // 0beb: aload 0
      // 0bec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49026 ]
      // 0bef: lload 12
      // 0bf1: invokedynamic à (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf6: iload 35
      // 0bf8: iload 39
      // 0bfa: iload 22
      // 0bfc: lload 23
      // 0bfe: bipush 4
      // 0bff: anewarray 4
      // 0c02: dup_x2
      // 0c03: dup_x2
      // 0c04: pop
      // 0c05: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c08: bipush 3
      // 0c09: swap
      // 0c0a: aastore
      // 0c0b: dup_x1
      // 0c0c: swap
      // 0c0d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0c10: bipush 2
      // 0c11: swap
      // 0c12: aastore
      // 0c13: dup_x1
      // 0c14: swap
      // 0c15: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0c18: bipush 1
      // 0c19: swap
      // 0c1a: aastore
      // 0c1b: dup_x1
      // 0c1c: swap
      // 0c1d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0c20: bipush 0
      // 0c21: swap
      // 0c22: aastore
      // 0c23: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49027 ]
      // 0c26: lload 12
      // 0c28: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2d: goto 0c34
      // 0c30: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c33: athrow
      // 0c34: iload 2
      // 0c35: aload 31
      // 0c37: ifnonnull 0d6d
      // 0c3a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5741 ]
      // 0c3d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49028 ]
      // 0c40: lload 12
      // 0c42: lxor
      // 0c43: invokedynamic h (IJ)I bsm=dev/krypton/9x.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c48: goto 0c4f
      // 0c4b: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c4e: athrow
      // 0c4f: lload 27
      // 0c51: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49029 ]
      // 0c54: lload 12
      // 0c56: lcmp
      // 0c57: iflt 0d2a
      // 0c5a: bipush 3
      // 0c5b: anewarray 4
      // 0c5e: dup_x2
      // 0c5f: dup_x2
      // 0c60: pop
      // 0c61: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c64: bipush 2
      // 0c65: swap
      // 0c66: aastore
      // 0c67: dup_x1
      // 0c68: swap
      // 0c69: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0c6c: bipush 1
      // 0c6d: swap
      // 0c6e: aastore
      // 0c6f: dup_x1
      // 0c70: swap
      // 0c71: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0c74: bipush 0
      // 0c75: swap
      // 0c76: aastore
      // 0c77: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49030 ]
      // 0c7a: lload 12
      // 0c7c: invokedynamic ë (Ljava/lang/Object;JJ)Z bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c81: ifeq 0d20
      // 0c84: iload 2
      // 0c85: lload 12
      // 0c87: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49031 ]
      // 0c8a: lcmp
      // 0c8b: ifgt 0d6d
      // 0c8e: aload 31
      // 0c90: ifnonnull 0d6d
      // 0c93: goto 0c9a
      // 0c96: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c99: athrow
      // 0c9a: bipush 4
      // 0c9b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49032 ]
      // 0c9e: lload 12
      // 0ca0: lcmp
      // 0ca1: iflt 0d2f
      // 0ca4: lload 27
      // 0ca6: bipush 3
      // 0ca7: anewarray 4
      // 0caa: dup_x2
      // 0cab: dup_x2
      // 0cac: pop
      // 0cad: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0cb0: bipush 2
      // 0cb1: swap
      // 0cb2: aastore
      // 0cb3: dup_x1
      // 0cb4: swap
      // 0cb5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0cb8: bipush 1
      // 0cb9: swap
      // 0cba: aastore
      // 0cbb: dup_x1
      // 0cbc: swap
      // 0cbd: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0cc0: bipush 0
      // 0cc1: swap
      // 0cc2: aastore
      // 0cc3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49033 ]
      // 0cc6: lload 12
      // 0cc8: invokedynamic ë (Ljava/lang/Object;JJ)Z bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ccd: ifeq 0d20
      // 0cd0: goto 0cd7
      // 0cd3: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0cd6: athrow
      // 0cd7: aload 0
      // 0cd8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49034 ]
      // 0cdb: lload 12
      // 0cdd: invokedynamic à (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce2: iload 32
      // 0ce4: iload 33
      // 0ce6: iload 22
      // 0ce8: lload 23
      // 0cea: bipush 4
      // 0ceb: anewarray 4
      // 0cee: dup_x2
      // 0cef: dup_x2
      // 0cf0: pop
      // 0cf1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0cf4: bipush 3
      // 0cf5: swap
      // 0cf6: aastore
      // 0cf7: dup_x1
      // 0cf8: swap
      // 0cf9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0cfc: bipush 2
      // 0cfd: swap
      // 0cfe: aastore
      // 0cff: dup_x1
      // 0d00: swap
      // 0d01: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0d04: bipush 1
      // 0d05: swap
      // 0d06: aastore
      // 0d07: dup_x1
      // 0d08: swap
      // 0d09: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0d0c: bipush 0
      // 0d0d: swap
      // 0d0e: aastore
      // 0d0f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49035 ]
      // 0d12: lload 12
      // 0d14: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d19: goto 0d20
      // 0d1c: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d1f: athrow
      // 0d20: iload 2
      // 0d21: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5742 ]
      // 0d24: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49036 ]
      // 0d27: lload 12
      // 0d29: lxor
      // 0d2a: invokedynamic h (IJ)I bsm=dev/krypton/9x.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49037 ]
      // 0d32: lload 12
      // 0d34: lcmp
      // 0d35: ifle 0e1b
      // 0d38: aload 31
      // 0d3a: ifnonnull 0e1b
      // 0d3d: lload 27
      // 0d3f: bipush 3
      // 0d40: anewarray 4
      // 0d43: dup_x2
      // 0d44: dup_x2
      // 0d45: pop
      // 0d46: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d49: bipush 2
      // 0d4a: swap
      // 0d4b: aastore
      // 0d4c: dup_x1
      // 0d4d: swap
      // 0d4e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0d51: bipush 1
      // 0d52: swap
      // 0d53: aastore
      // 0d54: dup_x1
      // 0d55: swap
      // 0d56: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0d59: bipush 0
      // 0d5a: swap
      // 0d5b: aastore
      // 0d5c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49038 ]
      // 0d5f: lload 12
      // 0d61: invokedynamic ë (Ljava/lang/Object;JJ)Z bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d66: goto 0d6d
      // 0d69: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d6c: athrow
      // 0d6d: ifeq 0e0c
      // 0d70: iload 2
      // 0d71: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49039 ]
      // 0d74: lload 12
      // 0d76: lcmp
      // 0d77: ifle 0e59
      // 0d7a: aload 31
      // 0d7c: ifnonnull 0e59
      // 0d7f: goto 0d86
      // 0d82: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d85: athrow
      // 0d86: bipush 4
      // 0d87: lload 27
      // 0d89: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49040 ]
      // 0d8c: lload 12
      // 0d8e: lcmp
      // 0d8f: ifle 0e16
      // 0d92: bipush 3
      // 0d93: anewarray 4
      // 0d96: dup_x2
      // 0d97: dup_x2
      // 0d98: pop
      // 0d99: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d9c: bipush 2
      // 0d9d: swap
      // 0d9e: aastore
      // 0d9f: dup_x1
      // 0da0: swap
      // 0da1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0da4: bipush 1
      // 0da5: swap
      // 0da6: aastore
      // 0da7: dup_x1
      // 0da8: swap
      // 0da9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0dac: bipush 0
      // 0dad: swap
      // 0dae: aastore
      // 0daf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49041 ]
      // 0db2: lload 12
      // 0db4: invokedynamic ë (Ljava/lang/Object;JJ)Z bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db9: ifeq 0e0c
      // 0dbc: goto 0dc3
      // 0dbf: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0dc2: athrow
      // 0dc3: aload 0
      // 0dc4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49042 ]
      // 0dc7: lload 12
      // 0dc9: invokedynamic à (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dce: iload 34
      // 0dd0: iload 35
      // 0dd2: iload 22
      // 0dd4: lload 23
      // 0dd6: bipush 4
      // 0dd7: anewarray 4
      // 0dda: dup_x2
      // 0ddb: dup_x2
      // 0ddc: pop
      // 0ddd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0de0: bipush 3
      // 0de1: swap
      // 0de2: aastore
      // 0de3: dup_x1
      // 0de4: swap
      // 0de5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0de8: bipush 2
      // 0de9: swap
      // 0dea: aastore
      // 0deb: dup_x1
      // 0dec: swap
      // 0ded: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0df0: bipush 1
      // 0df1: swap
      // 0df2: aastore
      // 0df3: dup_x1
      // 0df4: swap
      // 0df5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0df8: bipush 0
      // 0df9: swap
      // 0dfa: aastore
      // 0dfb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49043 ]
      // 0dfe: lload 12
      // 0e00: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e05: goto 0e0c
      // 0e08: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0e0b: athrow
      // 0e0c: iload 2
      // 0e0d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5743 ]
      // 0e10: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49044 ]
      // 0e13: lload 12
      // 0e15: lxor
      // 0e16: invokedynamic h (IJ)I bsm=dev/krypton/9x.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1b: aload 31
      // 0e1d: lload 12
      // 0e1f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49045 ]
      // 0e22: lcmp
      // 0e23: ifge 0f09
      // 0e26: ifnonnull 0f07
      // 0e29: lload 27
      // 0e2b: bipush 3
      // 0e2c: anewarray 4
      // 0e2f: dup_x2
      // 0e30: dup_x2
      // 0e31: pop
      // 0e32: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e35: bipush 2
      // 0e36: swap
      // 0e37: aastore
      // 0e38: dup_x1
      // 0e39: swap
      // 0e3a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0e3d: bipush 1
      // 0e3e: swap
      // 0e3f: aastore
      // 0e40: dup_x1
      // 0e41: swap
      // 0e42: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0e45: bipush 0
      // 0e46: swap
      // 0e47: aastore
      // 0e48: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49046 ]
      // 0e4b: lload 12
      // 0e4d: invokedynamic ë (Ljava/lang/Object;JJ)Z bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e52: goto 0e59
      // 0e55: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0e58: athrow
      // 0e59: ifeq 0ef8
      // 0e5c: iload 2
      // 0e5d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49047 ]
      // 0e60: lload 12
      // 0e62: lcmp
      // 0e63: iflt 0f45
      // 0e66: aload 31
      // 0e68: ifnonnull 0f45
      // 0e6b: goto 0e72
      // 0e6e: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0e71: athrow
      // 0e72: bipush 4
      // 0e73: lload 12
      // 0e75: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49048 ]
      // 0e78: lcmp
      // 0e79: ifgt 0efc
      // 0e7c: lload 27
      // 0e7e: bipush 3
      // 0e7f: anewarray 4
      // 0e82: dup_x2
      // 0e83: dup_x2
      // 0e84: pop
      // 0e85: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e88: bipush 2
      // 0e89: swap
      // 0e8a: aastore
      // 0e8b: dup_x1
      // 0e8c: swap
      // 0e8d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0e90: bipush 1
      // 0e91: swap
      // 0e92: aastore
      // 0e93: dup_x1
      // 0e94: swap
      // 0e95: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0e98: bipush 0
      // 0e99: swap
      // 0e9a: aastore
      // 0e9b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49049 ]
      // 0e9e: lload 12
      // 0ea0: invokedynamic ë (Ljava/lang/Object;JJ)Z bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea5: ifeq 0ef8
      // 0ea8: goto 0eaf
      // 0eab: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0eae: athrow
      // 0eaf: aload 0
      // 0eb0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49050 ]
      // 0eb3: lload 12
      // 0eb5: invokedynamic à (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eba: iload 32
      // 0ebc: iload 34
      // 0ebe: iload 22
      // 0ec0: lload 23
      // 0ec2: bipush 4
      // 0ec3: anewarray 4
      // 0ec6: dup_x2
      // 0ec7: dup_x2
      // 0ec8: pop
      // 0ec9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ecc: bipush 3
      // 0ecd: swap
      // 0ece: aastore
      // 0ecf: dup_x1
      // 0ed0: swap
      // 0ed1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ed4: bipush 2
      // 0ed5: swap
      // 0ed6: aastore
      // 0ed7: dup_x1
      // 0ed8: swap
      // 0ed9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0edc: bipush 1
      // 0edd: swap
      // 0ede: aastore
      // 0edf: dup_x1
      // 0ee0: swap
      // 0ee1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ee4: bipush 0
      // 0ee5: swap
      // 0ee6: aastore
      // 0ee7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49051 ]
      // 0eea: lload 12
      // 0eec: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef1: goto 0ef8
      // 0ef4: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ef7: athrow
      // 0ef8: iload 2
      // 0ef9: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5744 ]
      // 0efc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49052 ]
      // 0eff: lload 12
      // 0f01: lxor
      // 0f02: invokedynamic h (IJ)I bsm=dev/krypton/9x.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f07: aload 31
      // 0f09: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49053 ]
      // 0f0c: lload 12
      // 0f0e: lcmp
      // 0f0f: ifle 0f24
      // 0f12: ifnonnull 0fff
      // 0f15: lload 27
      // 0f17: bipush 3
      // 0f18: anewarray 4
      // 0f1b: dup_x2
      // 0f1c: dup_x2
      // 0f1d: pop
      // 0f1e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f21: bipush 2
      // 0f22: swap
      // 0f23: aastore
      // 0f24: dup_x1
      // 0f25: swap
      // 0f26: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0f29: bipush 1
      // 0f2a: swap
      // 0f2b: aastore
      // 0f2c: dup_x1
      // 0f2d: swap
      // 0f2e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0f31: bipush 0
      // 0f32: swap
      // 0f33: aastore
      // 0f34: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49054 ]
      // 0f37: lload 12
      // 0f39: invokedynamic ë (Ljava/lang/Object;JJ)Z bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3e: goto 0f45
      // 0f41: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0f44: athrow
      // 0f45: ifeq 0fe4
      // 0f48: iload 2
      // 0f49: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49055 ]
      // 0f4c: lload 12
      // 0f4e: lcmp
      // 0f4f: ifle 1028
      // 0f52: bipush 4
      // 0f53: aload 31
      // 0f55: ifnonnull 0fff
      // 0f58: goto 0f5f
      // 0f5b: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0f5e: athrow
      // 0f5f: lload 27
      // 0f61: bipush 3
      // 0f62: anewarray 4
      // 0f65: dup_x2
      // 0f66: dup_x2
      // 0f67: pop
      // 0f68: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f6b: bipush 2
      // 0f6c: swap
      // 0f6d: aastore
      // 0f6e: dup_x1
      // 0f6f: swap
      // 0f70: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0f73: bipush 1
      // 0f74: swap
      // 0f75: aastore
      // 0f76: dup_x1
      // 0f77: swap
      // 0f78: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0f7b: bipush 0
      // 0f7c: swap
      // 0f7d: aastore
      // 0f7e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49056 ]
      // 0f81: lload 12
      // 0f83: invokedynamic ë (Ljava/lang/Object;JJ)Z bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f88: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49057 ]
      // 0f8b: lload 12
      // 0f8d: lcmp
      // 0f8e: iflt 0fe5
      // 0f91: ifeq 0fe4
      // 0f94: goto 0f9b
      // 0f97: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0f9a: athrow
      // 0f9b: aload 0
      // 0f9c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49058 ]
      // 0f9f: lload 12
      // 0fa1: invokedynamic à (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa6: iload 33
      // 0fa8: iload 35
      // 0faa: iload 22
      // 0fac: lload 23
      // 0fae: bipush 4
      // 0faf: anewarray 4
      // 0fb2: dup_x2
      // 0fb3: dup_x2
      // 0fb4: pop
      // 0fb5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0fb8: bipush 3
      // 0fb9: swap
      // 0fba: aastore
      // 0fbb: dup_x1
      // 0fbc: swap
      // 0fbd: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0fc0: bipush 2
      // 0fc1: swap
      // 0fc2: aastore
      // 0fc3: dup_x1
      // 0fc4: swap
      // 0fc5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0fc8: bipush 1
      // 0fc9: swap
      // 0fca: aastore
      // 0fcb: dup_x1
      // 0fcc: swap
      // 0fcd: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0fd0: bipush 0
      // 0fd1: swap
      // 0fd2: aastore
      // 0fd3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49059 ]
      // 0fd6: lload 12
      // 0fd8: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fdd: goto 0fe4
      // 0fe0: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0fe3: athrow
      // 0fe4: iload 2
      // 0fe5: aload 31
      // 0fe7: ifnonnull 111d
      // 0fea: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5745 ]
      // 0fed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49060 ]
      // 0ff0: lload 12
      // 0ff2: lxor
      // 0ff3: invokedynamic h (IJ)I bsm=dev/krypton/9x.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff8: goto 0fff
      // 0ffb: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ffe: athrow
      // 0fff: lload 27
      // 1001: bipush 3
      // 1002: anewarray 4
      // 1005: dup_x2
      // 1006: dup_x2
      // 1007: pop
      // 1008: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 100b: bipush 2
      // 100c: swap
      // 100d: aastore
      // 100e: dup_x1
      // 100f: swap
      // 1010: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1013: bipush 1
      // 1014: swap
      // 1015: aastore
      // 1016: dup_x1
      // 1017: swap
      // 1018: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 101b: bipush 0
      // 101c: swap
      // 101d: aastore
      // 101e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49061 ]
      // 1021: lload 12
      // 1023: invokedynamic ë (Ljava/lang/Object;JJ)Z bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1028: lload 12
      // 102a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49062 ]
      // 102d: lcmp
      // 102e: ifge 10d1
      // 1031: ifeq 10d0
      // 1034: iload 2
      // 1035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49063 ]
      // 1038: lload 12
      // 103a: lcmp
      // 103b: ifle 111d
      // 103e: aload 31
      // 1040: ifnonnull 111d
      // 1043: goto 104a
      // 1046: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1049: athrow
      // 104a: bipush 2
      // 104b: lload 27
      // 104d: bipush 3
      // 104e: anewarray 4
      // 1051: dup_x2
      // 1052: dup_x2
      // 1053: pop
      // 1054: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1057: bipush 2
      // 1058: swap
      // 1059: aastore
      // 105a: dup_x1
      // 105b: swap
      // 105c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 105f: bipush 1
      // 1060: swap
      // 1061: aastore
      // 1062: dup_x1
      // 1063: swap
      // 1064: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1067: bipush 0
      // 1068: swap
      // 1069: aastore
      // 106a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49064 ]
      // 106d: lload 12
      // 106f: invokedynamic ë (Ljava/lang/Object;JJ)Z bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1074: lload 12
      // 1076: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49065 ]
      // 1079: lcmp
      // 107a: ifgt 10d1
      // 107d: ifeq 10d0
      // 1080: goto 1087
      // 1083: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1086: athrow
      // 1087: aload 0
      // 1088: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49066 ]
      // 108b: lload 12
      // 108d: invokedynamic à (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1092: iload 36
      // 1094: iload 37
      // 1096: iload 22
      // 1098: lload 23
      // 109a: bipush 4
      // 109b: anewarray 4
      // 109e: dup_x2
      // 109f: dup_x2
      // 10a0: pop
      // 10a1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 10a4: bipush 3
      // 10a5: swap
      // 10a6: aastore
      // 10a7: dup_x1
      // 10a8: swap
      // 10a9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 10ac: bipush 2
      // 10ad: swap
      // 10ae: aastore
      // 10af: dup_x1
      // 10b0: swap
      // 10b1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 10b4: bipush 1
      // 10b5: swap
      // 10b6: aastore
      // 10b7: dup_x1
      // 10b8: swap
      // 10b9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 10bc: bipush 0
      // 10bd: swap
      // 10be: aastore
      // 10bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49067 ]
      // 10c2: lload 12
      // 10c4: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c9: goto 10d0
      // 10cc: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 10cf: athrow
      // 10d0: iload 2
      // 10d1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49068 ]
      // 10d4: lload 12
      // 10d6: lcmp
      // 10d7: ifle 1116
      // 10da: aload 31
      // 10dc: ifnonnull 1209
      // 10df: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5746 ]
      // 10e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49069 ]
      // 10e5: lload 12
      // 10e7: lxor
      // 10e8: invokedynamic h (IJ)I bsm=dev/krypton/9x.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10ed: lload 27
      // 10ef: bipush 3
      // 10f0: anewarray 4
      // 10f3: dup_x2
      // 10f4: dup_x2
      // 10f5: pop
      // 10f6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 10f9: bipush 2
      // 10fa: swap
      // 10fb: aastore
      // 10fc: dup_x1
      // 10fd: swap
      // 10fe: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1101: bipush 1
      // 1102: swap
      // 1103: aastore
      // 1104: dup_x1
      // 1105: swap
      // 1106: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1109: bipush 0
      // 110a: swap
      // 110b: aastore
      // 110c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49070 ]
      // 110f: lload 12
      // 1111: invokedynamic ë (Ljava/lang/Object;JJ)Z bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1116: goto 111d
      // 1119: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 111c: athrow
      // 111d: ifeq 11bc
      // 1120: iload 2
      // 1121: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49071 ]
      // 1124: lload 12
      // 1126: lcmp
      // 1127: ifle 1209
      // 112a: aload 31
      // 112c: ifnonnull 1209
      // 112f: goto 1136
      // 1132: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1135: athrow
      // 1136: bipush 2
      // 1137: lload 27
      // 1139: lload 12
      // 113b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49072 ]
      // 113e: lcmp
      // 113f: ifgt 11cf
      // 1142: bipush 3
      // 1143: anewarray 4
      // 1146: dup_x2
      // 1147: dup_x2
      // 1148: pop
      // 1149: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 114c: bipush 2
      // 114d: swap
      // 114e: aastore
      // 114f: dup_x1
      // 1150: swap
      // 1151: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1154: bipush 1
      // 1155: swap
      // 1156: aastore
      // 1157: dup_x1
      // 1158: swap
      // 1159: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 115c: bipush 0
      // 115d: swap
      // 115e: aastore
      // 115f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49073 ]
      // 1162: lload 12
      // 1164: invokedynamic ë (Ljava/lang/Object;JJ)Z bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1169: ifeq 11bc
      // 116c: goto 1173
      // 116f: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1172: athrow
      // 1173: aload 0
      // 1174: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49074 ]
      // 1177: lload 12
      // 1179: invokedynamic à (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117e: iload 38
      // 1180: iload 39
      // 1182: iload 22
      // 1184: lload 23
      // 1186: bipush 4
      // 1187: anewarray 4
      // 118a: dup_x2
      // 118b: dup_x2
      // 118c: pop
      // 118d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1190: bipush 3
      // 1191: swap
      // 1192: aastore
      // 1193: dup_x1
      // 1194: swap
      // 1195: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1198: bipush 2
      // 1199: swap
      // 119a: aastore
      // 119b: dup_x1
      // 119c: swap
      // 119d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 11a0: bipush 1
      // 11a1: swap
      // 11a2: aastore
      // 11a3: dup_x1
      // 11a4: swap
      // 11a5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 11a8: bipush 0
      // 11a9: swap
      // 11aa: aastore
      // 11ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49075 ]
      // 11ae: lload 12
      // 11b0: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b5: goto 11bc
      // 11b8: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 11bb: athrow
      // 11bc: iload 2
      // 11bd: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5747 ]
      // 11c0: lload 12
      // 11c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49076 ]
      // 11c5: lcmp
      // 11c6: ifgt 12b7
      // 11c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49077 ]
      // 11cc: lload 12
      // 11ce: lxor
      // 11cf: invokedynamic h (IJ)I bsm=dev/krypton/9x.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d4: aload 31
      // 11d6: ifnonnull 12b7
      // 11d9: lload 27
      // 11db: bipush 3
      // 11dc: anewarray 4
      // 11df: dup_x2
      // 11e0: dup_x2
      // 11e1: pop
      // 11e2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 11e5: bipush 2
      // 11e6: swap
      // 11e7: aastore
      // 11e8: dup_x1
      // 11e9: swap
      // 11ea: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 11ed: bipush 1
      // 11ee: swap
      // 11ef: aastore
      // 11f0: dup_x1
      // 11f1: swap
      // 11f2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 11f5: bipush 0
      // 11f6: swap
      // 11f7: aastore
      // 11f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49078 ]
      // 11fb: lload 12
      // 11fd: invokedynamic ë (Ljava/lang/Object;JJ)Z bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1202: goto 1209
      // 1205: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1208: athrow
      // 1209: ifeq 12a8
      // 120c: iload 2
      // 120d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49079 ]
      // 1210: lload 12
      // 1212: lcmp
      // 1213: iflt 12f5
      // 1216: aload 31
      // 1218: ifnonnull 12f5
      // 121b: goto 1222
      // 121e: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1221: athrow
      // 1222: bipush 2
      // 1223: lload 27
      // 1225: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49080 ]
      // 1228: lload 12
      // 122a: lcmp
      // 122b: iflt 12b2
      // 122e: bipush 3
      // 122f: anewarray 4
      // 1232: dup_x2
      // 1233: dup_x2
      // 1234: pop
      // 1235: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1238: bipush 2
      // 1239: swap
      // 123a: aastore
      // 123b: dup_x1
      // 123c: swap
      // 123d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1240: bipush 1
      // 1241: swap
      // 1242: aastore
      // 1243: dup_x1
      // 1244: swap
      // 1245: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1248: bipush 0
      // 1249: swap
      // 124a: aastore
      // 124b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49081 ]
      // 124e: lload 12
      // 1250: invokedynamic ë (Ljava/lang/Object;JJ)Z bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1255: ifeq 12a8
      // 1258: goto 125f
      // 125b: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 125e: athrow
      // 125f: aload 0
      // 1260: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49082 ]
      // 1263: lload 12
      // 1265: invokedynamic à (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126a: iload 36
      // 126c: iload 38
      // 126e: iload 22
      // 1270: lload 23
      // 1272: bipush 4
      // 1273: anewarray 4
      // 1276: dup_x2
      // 1277: dup_x2
      // 1278: pop
      // 1279: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 127c: bipush 3
      // 127d: swap
      // 127e: aastore
      // 127f: dup_x1
      // 1280: swap
      // 1281: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1284: bipush 2
      // 1285: swap
      // 1286: aastore
      // 1287: dup_x1
      // 1288: swap
      // 1289: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 128c: bipush 1
      // 128d: swap
      // 128e: aastore
      // 128f: dup_x1
      // 1290: swap
      // 1291: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1294: bipush 0
      // 1295: swap
      // 1296: aastore
      // 1297: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49083 ]
      // 129a: lload 12
      // 129c: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a1: goto 12a8
      // 12a4: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 12a7: athrow
      // 12a8: iload 2
      // 12a9: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5748 ]
      // 12ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49084 ]
      // 12af: lload 12
      // 12b1: lxor
      // 12b2: invokedynamic h (IJ)I bsm=dev/krypton/9x.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b7: aload 31
      // 12b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49085 ]
      // 12bc: lload 12
      // 12be: lcmp
      // 12bf: ifle 1310
      // 12c2: ifnonnull 1301
      // 12c5: lload 27
      // 12c7: bipush 3
      // 12c8: anewarray 4
      // 12cb: dup_x2
      // 12cc: dup_x2
      // 12cd: pop
      // 12ce: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 12d1: bipush 2
      // 12d2: swap
      // 12d3: aastore
      // 12d4: dup_x1
      // 12d5: swap
      // 12d6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 12d9: bipush 1
      // 12da: swap
      // 12db: aastore
      // 12dc: dup_x1
      // 12dd: swap
      // 12de: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 12e1: bipush 0
      // 12e2: swap
      // 12e3: aastore
      // 12e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49086 ]
      // 12e7: lload 12
      // 12e9: invokedynamic ë (Ljava/lang/Object;JJ)Z bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12ee: goto 12f5
      // 12f1: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 12f4: athrow
      // 12f5: ifeq 1376
      // 12f8: iload 2
      // 12f9: bipush 2
      // 12fa: goto 1301
      // 12fd: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1300: athrow
      // 1301: lload 27
      // 1303: bipush 3
      // 1304: anewarray 4
      // 1307: dup_x2
      // 1308: dup_x2
      // 1309: pop
      // 130a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 130d: bipush 2
      // 130e: swap
      // 130f: aastore
      // 1310: dup_x1
      // 1311: swap
      // 1312: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1315: bipush 1
      // 1316: swap
      // 1317: aastore
      // 1318: dup_x1
      // 1319: swap
      // 131a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 131d: bipush 0
      // 131e: swap
      // 131f: aastore
      // 1320: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49087 ]
      // 1323: lload 12
      // 1325: invokedynamic ë (Ljava/lang/Object;JJ)Z bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132a: ifeq 1376
      // 132d: aload 0
      // 132e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49088 ]
      // 1331: lload 12
      // 1333: invokedynamic à (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1338: iload 37
      // 133a: iload 39
      // 133c: iload 22
      // 133e: lload 23
      // 1340: bipush 4
      // 1341: anewarray 4
      // 1344: dup_x2
      // 1345: dup_x2
      // 1346: pop
      // 1347: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 134a: bipush 3
      // 134b: swap
      // 134c: aastore
      // 134d: dup_x1
      // 134e: swap
      // 134f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1352: bipush 2
      // 1353: swap
      // 1354: aastore
      // 1355: dup_x1
      // 1356: swap
      // 1357: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 135a: bipush 1
      // 135b: swap
      // 135c: aastore
      // 135d: dup_x1
      // 135e: swap
      // 135f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1362: bipush 0
      // 1363: swap
      // 1364: aastore
      // 1365: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49089 ]
      // 1368: lload 12
      // 136a: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136f: goto 1376
      // 1372: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1375: athrow
      // 1376: return
   }

   public void _c/* $VF was: 6c*/(Object[] var1) {
      long var5 = (Long)var1[0];
      int var3 = (Integer)var1[5];
      int var7 = (Integer)var1[2];
      int var4 = (Integer)var1[1];
      int var8 = (Integer)var1[3];
      2l var2 = (2l)var1[4];
      var5 = a ^ var5;
      long var9 = (var5 ^ (long)Constants.cl<"c",49090>()) & (long)Constants.cl<"c",49091>();
      double var10001 = var4;
      double var10002 = var7;
      double var10004 = var8;
      double var10005 = var4 + 1;
      double var10006 = var7 + 1;
      double var10007 = var8 + 1;
      Object[] var10011 = new Object[]{null, null, null, null, null, null, null, var2, var3};
      var10011[6] = var10007;
      var10011[5] = var10006;
      var10011[4] = var10005;
      var10011[3] = var10004;
      var10011[2] = var9;
      var10011[1] = var10002;
      var10011[0] = var10001;
      b<"Å">(this, var10011, (long)Constants.cl<"c",49092>(), var5);
   }

   public void _/* $VF was: 1*/(Object[] var1) {
      2l var2 = (2l)var1[15];
      double var3 = (Double)var1[0];
      2l var30 = (2l)var1[13];
      double var5 = (Double)var1[1];
      double var9 = (Double)var1[3];
      double var19 = (Double)var1[8];
      double var25 = (Double)var1[11];
      double var17 = (Double)var1[7];
      double var13 = (Double)var1[5];
      double var27 = (Double)var1[12];
      double var7 = (Double)var1[2];
      long var15 = (Long)var1[6];
      double var21 = (Double)var1[9];
      double var11 = (Double)var1[4];
      2l var31 = (2l)var1[16];
      double var23 = (Double)var1[10];
      2l var29 = (2l)var1[14];
      var15 = a ^ var15;
      long var32 = (var15 ^ (long)Constants.cl<"c",49093>()) & (long)Constants.cl<"c",49094>();
      long var34 = (var15 ^ (long)Constants.cl<"c",49095>()) & (long)Constants.cl<"c",49096>();
      long var36 = (var15 ^ (long)Constants.cl<"c",49097>()) & (long)Constants.cl<"c",49098>();
      long var38 = (var15 ^ (long)Constants.cl<"c",49099>()) & (long)Constants.cl<"c",49100>();
      long var40 = (var15 ^ (long)Constants.cl<"c",49101>()) & (long)Constants.cl<"c",49102>();
      b<"Å">(b<"à">(this, (long)Constants.cl<"c",49103>(), var15), new Object[]{var38}, (long)Constants.cl<"c",49104>(), var15);
      9s var10000 = b<"à">(this, (long)Constants.cl<"c",49105>(), var15);
      9s var10001 = b<"à">(this, (long)Constants.cl<"c",49106>(), var15);
      Object[] var10007 = new Object[]{null, null, null, var40};
      var10007[2] = var7;
      var10007[1] = var5;
      var10007[0] = var3;
      int var43 = b<"Å">(
         b<"Å">(b<"Å">(var10001, var10007, (long)Constants.cl<"c",49107>(), var15), new Object[]{var31, var34}, (long)Constants.cl<"c",49108>(), var15),
         new Object[]{var32},
         (long)Constants.cl<"c",49109>(),
         var15
      );
      9s var10002 = b<"à">(this, (long)Constants.cl<"c",49110>(), var15);
      Object[] var10008 = new Object[]{null, null, null, var40};
      var10008[2] = var13;
      var10008[1] = var11;
      var10008[0] = var9;
      int var44 = b<"Å">(
         b<"Å">(b<"Å">(var10002, var10008, (long)Constants.cl<"c",49111>(), var15), new Object[]{var30, var34}, (long)Constants.cl<"c",49112>(), var15),
         new Object[]{var32},
         (long)Constants.cl<"c",49113>(),
         var15
      );
      9s var10003 = b<"à">(this, (long)Constants.cl<"c",49114>(), var15);
      Object[] var10009 = new Object[]{null, null, null, var40};
      var10009[2] = var21;
      var10009[1] = var19;
      var10009[0] = var17;
      int var45 = b<"Å">(
         b<"Å">(b<"Å">(var10003, var10009, (long)Constants.cl<"c",49115>(), var15), new Object[]{var29, var34}, (long)Constants.cl<"c",49116>(), var15),
         new Object[]{var32},
         (long)Constants.cl<"c",49117>(),
         var15
      );
      9s var10004 = b<"à">(this, (long)Constants.cl<"c",49118>(), var15);
      Object[] var10010 = new Object[]{null, null, null, var40};
      var10010[2] = var27;
      var10010[1] = var25;
      var10010[0] = var23;
      var10007 = new Object[]{
         null,
         null,
         null,
         null,
         b<"Å">(
            b<"Å">(b<"Å">(var10004, var10010, (long)Constants.cl<"c",49119>(), var15), new Object[]{var2, var34}, (long)Constants.cl<"c",49120>(), var15),
            new Object[]{var32},
            (long)Constants.cl<"c",49121>(),
            var15
         )
      };
      var10007[3] = var36;
      var10007[2] = var45;
      var10007[1] = var44;
      var10007[0] = var43;
      b<"Å">(var10000, var10007, (long)Constants.cl<"c",49122>(), var15);
   }

   public void _M/* $VF was: 6M*/(Object[] var1) {
      double var13 = (Double)var1[5];
      double var21 = (Double)var1[9];
      long var23 = (Long)var1[10];
      double var25 = (Double)var1[11];
      double var19 = (Double)var1[8];
      double var3 = (Double)var1[0];
      double var15 = (Double)var1[6];
      double var9 = (Double)var1[3];
      double var5 = (Double)var1[1];
      double var11 = (Double)var1[4];
      2l var2 = (2l)var1[13];
      double var17 = (Double)var1[7];
      double var27 = (Double)var1[12];
      double var7 = (Double)var1[2];
      var23 = a ^ var23;
      long var29 = (var23 ^ (long)Constants.cl<"c",49123>()) & (long)Constants.cl<"c",49124>();
      Object[] var10019 = new Object[]{null, null, null, null, null, null, null, null, null, null, null, null, var27, var2, var2, var2, var2};
      var10019[11] = var25;
      var10019[10] = var21;
      var10019[9] = var19;
      var10019[8] = var17;
      var10019[7] = var15;
      var10019[6] = var29;
      var10019[5] = var13;
      var10019[4] = var11;
      var10019[3] = var9;
      var10019[2] = var7;
      var10019[1] = var5;
      var10019[0] = var3;
      b<"Å">(this, var10019, (long)Constants.cl<"c",49125>(), var23);
   }

   public void _/* $VF was: 6*/(Object[] var1) {
      double var15 = (Double)var1[6];
      2l var2 = (2l)var1[7];
      double var11 = (Double)var1[4];
      long var3 = (Long)var1[0];
      double var13 = (Double)var1[5];
      double var7 = (Double)var1[2];
      double var5 = (Double)var1[1];
      double var9 = (Double)var1[3];
      var3 = a ^ var3;
      long var17 = (var3 ^ (long)Constants.cl<"c",49126>()) & (long)Constants.cl<"c",49127>();
      Object[] var10016 = new Object[]{null, null, null, null, null, null, null, null, null, null, null, null, var15, var2};
      var10016[11] = var7;
      var10016[10] = var17;
      var10016[9] = var11;
      var10016[8] = var15;
      var10016[7] = var13;
      var10016[6] = var11;
      var10016[5] = var9;
      var10016[4] = var13;
      var10016[3] = var5;
      var10016[2] = var9;
      var10016[1] = var7;
      var10016[0] = var5;
      b<"Å">(this, var10016, (long)Constants.cl<"c",49128>(), var3);
   }

   public void _t/* $VF was: 3t*/(Object[] var1) {
      double var9 = (Double)var1[3];
      double var3 = (Double)var1[0];
      2l var2 = (2l)var1[6];
      double var13 = (Double)var1[5];
      double var11 = (Double)var1[4];
      long var5 = (Long)var1[1];
      double var7 = (Double)var1[2];
      var5 = a ^ var5;
      long var15 = (var5 ^ (long)Constants.cl<"c",49129>()) & (long)Constants.cl<"c",49130>();
      Object[] var10016 = new Object[]{null, null, null, null, null, null, null, null, null, null, null, null, var9, var2};
      var10016[11] = var7;
      var10016[10] = var15;
      var10016[9] = var11;
      var10016[8] = var13;
      var10016[7] = var7;
      var10016[6] = var11;
      var10016[5] = var13;
      var10016[4] = var7;
      var10016[3] = var3;
      var10016[2] = var9;
      var10016[1] = var7;
      var10016[0] = var3;
      b<"Å">(this, var10016, (long)Constants.cl<"c",49131>(), var5);
   }

   public void _g/* $VF was: 5g*/(Object[] var1) {
      double var16 = (Double)var1[5];
      double var12 = (Double)var1[3];
      double var10 = (Double)var1[2];
      2l var5 = (2l)var1[6];
      2l var4 = (2l)var1[8];
      long var2 = (Long)var1[7];
      double var6 = (Double)var1[0];
      double var14 = (Double)var1[4];
      double var8 = (Double)var1[1];
      var2 = a ^ var2;
      long var18 = (var2 ^ (long)Constants.cl<"c",49132>()) & (long)Constants.cl<"c",49133>();
      Object[] var10019 = new Object[]{null, null, null, null, null, null, null, null, null, null, null, null, var16, var5, var5, var4, var4};
      var10019[11] = var8;
      var10019[10] = var12;
      var10019[9] = var16;
      var10019[8] = var14;
      var10019[7] = var12;
      var10019[6] = var18;
      var10019[5] = var10;
      var10019[4] = var14;
      var10019[3] = var6;
      var10019[2] = var10;
      var10019[1] = var8;
      var10019[0] = var6;
      b<"Å">(this, var10019, (long)Constants.cl<"c",49134>(), var2);
   }

   public void _/* $VF was: 4*/(Object[] var1) {
      1H var30 = (1H)var1[15];
      double var19 = (Double)var1[8];
      double var23 = (Double)var1[10];
      double var11 = (Double)var1[4];
      double var5 = (Double)var1[1];
      double var17 = (Double)var1[7];
      double var15 = (Double)var1[6];
      long var13 = (Long)var1[5];
      double var27 = (Double)var1[12];
      double var21 = (Double)var1[9];
      double var9 = (Double)var1[3];
      2l var29 = (2l)var1[14];
      2l var2 = (2l)var1[13];
      double var7 = (Double)var1[2];
      double var25 = (Double)var1[11];
      double var3 = (Double)var1[0];
      var13 = a ^ var13;
      long var31 = (var13 ^ (long)Constants.cl<"c",49135>()) & (long)Constants.cl<"c",49136>();
      long var33 = (var13 ^ (long)Constants.cl<"c",49137>()) & (long)Constants.cl<"c",49138>();
      long var10001 = (var13 ^ (long)Constants.cl<"c",49139>()) & (long)Constants.cl<"c",49140>();
      int var35 = (int)(var10001 >>> 32);
      long var36 = var10001 << 32 >>> 32;
      long var38 = (var13 ^ (long)Constants.cl<"c",49141>()) & (long)Constants.cl<"c",49142>();
      long var40 = (var13 ^ (long)Constants.cl<"c",49143>()) & (long)Constants.cl<"c",49144>();
      long var42 = (var13 ^ (long)Constants.cl<"c",49145>()) & (long)Constants.cl<"c",49146>();
      0Z[] var44 = 3h.1();

      1H var10000;
      label29: {
         label28: {
            try {
               var10000 = var30;
               if (var44 != null) {
                  break label29;
               }

               if (!b<"Å">(var30, (long)Constants.cl<"c",49147>(), var13)) {
                  break label28;
               }
            } catch (2Q var50) {
               throw a(var50);
            }

            9s var52 = b<"à">(this, (long)Constants.cl<"c",49148>(), var13);
            Object[] var10005 = new Object[]{null, null, a<"h">((int)Constants.ci<"c",5749>(), (long)Constants.cl<"c",49149>() ^ var13)};
            var10005[1] = var40;
            var10005[0] = 4;
            b<"Å">(var52, var10005, (long)Constants.cl<"c",49150>(), var13);
            9s var53 = b<"à">(this, (long)Constants.cl<"c",49151>(), var13);
            Object[] var10006 = new Object[]{null, null, null, var42};
            var10006[2] = var7;
            var10006[1] = var5;
            var10006[0] = var3;
            int var45 = b<"Å">(
               b<"Å">(b<"Å">(var53, var10006, (long)Constants.cl<"c",49152>(), var13), new Object[]{var29, var33}, (long)Constants.cl<"c",49153>(), var13),
               new Object[]{var31},
               (long)Constants.cl<"c",49154>(),
               var13
            );
            9s var54 = b<"à">(this, (long)Constants.cl<"c",49155>(), var13);
            var10006 = new Object[]{null, null, null, var42};
            var10006[2] = var15;
            var10006[1] = var11;
            var10006[0] = var9;
            int var46 = b<"Å">(
               b<"Å">(b<"Å">(var54, var10006, (long)Constants.cl<"c",49156>(), var13), new Object[]{var29, var33}, (long)Constants.cl<"c",49157>(), var13),
               new Object[]{var31},
               (long)Constants.cl<"c",49158>(),
               var13
            );
            9s var55 = b<"à">(this, (long)Constants.cl<"c",49159>(), var13);
            var10006 = new Object[]{null, null, null, var42};
            var10006[2] = var21;
            var10006[1] = var19;
            var10006[0] = var17;
            int var47 = b<"Å">(
               b<"Å">(b<"Å">(var55, var10006, (long)Constants.cl<"c",49160>(), var13), new Object[]{var29, var33}, (long)Constants.cl<"c",49161>(), var13),
               new Object[]{var31},
               (long)Constants.cl<"c",49162>(),
               var13
            );
            9s var56 = b<"à">(this, (long)Constants.cl<"c",49163>(), var13);
            var10006 = new Object[]{null, null, null, var42};
            var10006[2] = var27;
            var10006[1] = var25;
            var10006[0] = var23;
            int var48 = b<"Å">(
               b<"Å">(b<"Å">(var56, var10006, (long)Constants.cl<"c",49164>(), var13), new Object[]{var29, var33}, (long)Constants.cl<"c",49165>(), var13),
               new Object[]{var31},
               (long)Constants.cl<"c",49166>(),
               var13
            );
            9s var57 = b<"à">(this, (long)Constants.cl<"c",49167>(), var13);
            var10006 = new Object[]{null, null, null, var36};
            var10006[2] = var35;
            var10006[1] = var46;
            var10006[0] = var45;
            b<"Å">(var57, var10006, (long)Constants.cl<"c",49168>(), var13);
            9s var58 = b<"à">(this, (long)Constants.cl<"c",49169>(), var13);
            var10006 = new Object[]{null, null, null, var36};
            var10006[2] = var35;
            var10006[1] = var47;
            var10006[0] = var46;
            b<"Å">(var58, var10006, (long)Constants.cl<"c",49170>(), var13);
            9s var59 = b<"à">(this, (long)Constants.cl<"c",49171>(), var13);
            var10006 = new Object[]{null, null, null, var36};
            var10006[2] = var35;
            var10006[1] = var48;
            var10006[0] = var47;
            b<"Å">(var59, var10006, (long)Constants.cl<"c",49172>(), var13);
            9s var60 = b<"à">(this, (long)Constants.cl<"c",49173>(), var13);
            var10006 = new Object[]{null, null, null, var36};
            var10006[2] = var35;
            var10006[1] = var45;
            var10006[0] = var48;
            b<"Å">(var60, var10006, (long)Constants.cl<"c",49174>(), var13);
         }

         var10000 = var30;
      }

      try {
         if (b<"Å">(var10000, (long)Constants.cl<"c",49175>(), var13)) {
            Object[] var10016 = new Object[]{null, null, null, null, null, null, null, null, null, null, null, null, var27, var2};
            var10016[11] = var25;
            var10016[10] = var38;
            var10016[9] = var23;
            var10016[8] = var21;
            var10016[7] = var19;
            var10016[6] = var17;
            var10016[5] = var15;
            var10016[4] = var11;
            var10016[3] = var9;
            var10016[2] = var7;
            var10016[1] = var5;
            var10016[0] = var3;
            b<"Å">(this, var10016, (long)Constants.cl<"c",49176>(), var13);
         }
      } catch (2Q var49) {
         throw a(var49);
      }
   }

   public void _/* $VF was: 7*/(Object[] var1) {
      double var11 = (Double)var1[4];
      2l var2 = (2l)var1[7];
      double var15 = (Double)var1[6];
      long var3 = (Long)var1[0];
      2l var18 = (2l)var1[8];
      double var13 = (Double)var1[5];
      1H var17 = (1H)var1[9];
      double var9 = (Double)var1[3];
      double var7 = (Double)var1[2];
      double var5 = (Double)var1[1];
      var3 = a ^ var3;
      long var19 = (var3 ^ (long)Constants.cl<"c",49177>()) & (long)Constants.cl<"c",49178>();
      Object[] var10018 = new Object[]{null, null, null, null, null, null, null, null, null, null, null, null, var15, var2, var18, var17};
      var10018[11] = var7;
      var10018[10] = var11;
      var10018[9] = var15;
      var10018[8] = var13;
      var10018[7] = var11;
      var10018[6] = var9;
      var10018[5] = var19;
      var10018[4] = var13;
      var10018[3] = var5;
      var10018[2] = var9;
      var10018[1] = var7;
      var10018[0] = var5;
      b<"Å">(this, var10018, (long)Constants.cl<"c",49179>(), var3);
   }

   public void _x/* $VF was: 3x*/(Object[] var1) {
      double var8 = (Double)var1[3];
      long var12 = (Long)var1[5];
      2l var16 = (2l)var1[6];
      double var6 = (Double)var1[2];
      double var2 = (Double)var1[0];
      2l var14 = (2l)var1[7];
      1H var15 = (1H)var1[8];
      double var10 = (Double)var1[4];
      double var4 = (Double)var1[1];
      var12 = a ^ var12;
      long var17 = (var12 ^ (long)Constants.cl<"c",49180>()) & (long)Constants.cl<"c",49181>();
      Object[] var10018 = new Object[]{null, null, null, null, null, null, null, null, null, null, null, null, var6, var16, var14, var15};
      var10018[11] = var4;
      var10018[10] = var8;
      var10018[9] = var10;
      var10018[8] = var4;
      var10018[7] = var8;
      var10018[6] = var10;
      var10018[5] = var17;
      var10018[4] = var4;
      var10018[3] = var2;
      var10018[2] = var6;
      var10018[1] = var4;
      var10018[0] = var2;
      b<"Å">(this, var10018, (long)Constants.cl<"c",49182>(), var12);
   }

   public void _/* $VF was: 2*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 7
      // 004: aaload
      // 005: checkcast dev/krypton/2l
      // 008: astore 2
      // 009: dup
      // 00a: bipush 3
      // 00b: aaload
      // 00c: checkcast java/lang/Double
      // 00f: invokevirtual java/lang/Double.doubleValue ()D
      // 012: dstore 10
      // 014: dup
      // 015: bipush 8
      // 017: aaload
      // 018: checkcast java/lang/Integer
      // 01b: invokevirtual java/lang/Integer.intValue ()I
      // 01e: istore 3
      // 01f: dup
      // 020: bipush 5
      // 021: aaload
      // 022: checkcast java/lang/Double
      // 025: invokevirtual java/lang/Double.doubleValue ()D
      // 028: dstore 14
      // 02a: dup
      // 02b: bipush 6
      // 02d: aaload
      // 02e: checkcast java/lang/Double
      // 031: invokevirtual java/lang/Double.doubleValue ()D
      // 034: dstore 16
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
      // 04d: bipush 0
      // 04e: aaload
      // 04f: checkcast java/lang/Double
      // 052: invokevirtual java/lang/Double.doubleValue ()D
      // 055: dstore 4
      // 057: dup
      // 058: bipush 2
      // 059: aaload
      // 05a: checkcast java/lang/Double
      // 05d: invokevirtual java/lang/Double.doubleValue ()D
      // 060: dstore 8
      // 062: pop
      // 063: getstatic dev/krypton/9x.a J
      // 066: lload 12
      // 068: lxor
      // 069: lstore 12
      // 06b: lload 12
      // 06d: dup2
      // 06e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49183 ]
      // 071: lxor
      // 072: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49184 ]
      // 075: land
      // 076: lstore 18
      // 078: dup2
      // 079: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49185 ]
      // 07c: lxor
      // 07d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49186 ]
      // 080: land
      // 081: lstore 20
      // 083: pop2
      // 084: invokestatic dev/krypton/3h.1 ()[Ldev/krypton/0Z;
      // 087: astore 22
      // 089: aload 2
      // 08a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49187 ]
      // 08d: lload 12
      // 08f: invokedynamic à (Ljava/lang/Object;JJ)I bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: aload 22
      // 096: ifnonnull 107
      // 099: ifle 10a
      // 09c: goto 0a3
      // 09f: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a2: athrow
      // 0a3: dload 4
      // 0a5: dload 6
      // 0a7: dload 8
      // 0a9: dload 10
      // 0ab: dload 14
      // 0ad: dload 16
      // 0af: lload 18
      // 0b1: bipush 7
      // 0b3: anewarray 4
      // 0b6: dup_x2
      // 0b7: dup_x2
      // 0b8: pop
      // 0b9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0bc: bipush 6
      // 0be: swap
      // 0bf: aastore
      // 0c0: dup_x2
      // 0c1: dup_x2
      // 0c2: pop
      // 0c3: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0c6: bipush 5
      // 0c7: swap
      // 0c8: aastore
      // 0c9: dup_x2
      // 0ca: dup_x2
      // 0cb: pop
      // 0cc: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0cf: bipush 4
      // 0d0: swap
      // 0d1: aastore
      // 0d2: dup_x2
      // 0d3: dup_x2
      // 0d4: pop
      // 0d5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0d8: bipush 3
      // 0d9: swap
      // 0da: aastore
      // 0db: dup_x2
      // 0dc: dup_x2
      // 0dd: pop
      // 0de: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0e1: bipush 2
      // 0e2: swap
      // 0e3: aastore
      // 0e4: dup_x2
      // 0e5: dup_x2
      // 0e6: pop
      // 0e7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0ea: bipush 1
      // 0eb: swap
      // 0ec: aastore
      // 0ed: dup_x2
      // 0ee: dup_x2
      // 0ef: pop
      // 0f0: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0f3: bipush 0
      // 0f4: swap
      // 0f5: aastore
      // 0f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49188 ]
      // 0f9: lload 12
      // 0fb: invokedynamic ë (Ljava/lang/Object;JJ)Z bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: goto 107
      // 103: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 106: athrow
      // 107: ifne 10b
      // 10a: return
      // 10b: aload 0
      // 10c: dload 4
      // 10e: dload 6
      // 110: dload 8
      // 112: dload 10
      // 114: lload 20
      // 116: dload 14
      // 118: dload 16
      // 11a: aload 2
      // 11b: iload 3
      // 11c: bipush 9
      // 11e: anewarray 4
      // 121: dup_x1
      // 122: swap
      // 123: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 126: bipush 8
      // 128: swap
      // 129: aastore
      // 12a: dup_x1
      // 12b: swap
      // 12c: bipush 7
      // 12e: swap
      // 12f: aastore
      // 130: dup_x2
      // 131: dup_x2
      // 132: pop
      // 133: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 136: bipush 6
      // 138: swap
      // 139: aastore
      // 13a: dup_x2
      // 13b: dup_x2
      // 13c: pop
      // 13d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 140: bipush 5
      // 141: swap
      // 142: aastore
      // 143: dup_x2
      // 144: dup_x2
      // 145: pop
      // 146: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 149: bipush 4
      // 14a: swap
      // 14b: aastore
      // 14c: dup_x2
      // 14d: dup_x2
      // 14e: pop
      // 14f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 152: bipush 3
      // 153: swap
      // 154: aastore
      // 155: dup_x2
      // 156: dup_x2
      // 157: pop
      // 158: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 15b: bipush 2
      // 15c: swap
      // 15d: aastore
      // 15e: dup_x2
      // 15f: dup_x2
      // 160: pop
      // 161: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 164: bipush 1
      // 165: swap
      // 166: aastore
      // 167: dup_x2
      // 168: dup_x2
      // 169: pop
      // 16a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 16d: bipush 0
      // 16e: swap
      // 16f: aastore
      // 170: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49189 ]
      // 173: lload 12
      // 175: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17a: return
   }

   private void _H/* $VF was: 2H*/(Object[] param1) {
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
      // 002: bipush 4
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 10
      // 00c: dup
      // 00d: bipush 8
      // 00f: aaload
      // 010: checkcast java/lang/Integer
      // 013: invokevirtual java/lang/Integer.intValue ()I
      // 016: istore 17
      // 018: dup
      // 019: bipush 5
      // 01a: aaload
      // 01b: checkcast java/lang/Double
      // 01e: invokevirtual java/lang/Double.doubleValue ()D
      // 021: dstore 12
      // 023: dup
      // 024: bipush 6
      // 026: aaload
      // 027: checkcast java/lang/Double
      // 02a: invokevirtual java/lang/Double.doubleValue ()D
      // 02d: dstore 14
      // 02f: dup
      // 030: bipush 7
      // 032: aaload
      // 033: checkcast dev/krypton/2l
      // 036: astore 16
      // 038: dup
      // 039: bipush 1
      // 03a: aaload
      // 03b: checkcast java/lang/Double
      // 03e: invokevirtual java/lang/Double.doubleValue ()D
      // 041: dstore 4
      // 043: dup
      // 044: bipush 3
      // 045: aaload
      // 046: checkcast java/lang/Double
      // 049: invokevirtual java/lang/Double.doubleValue ()D
      // 04c: dstore 8
      // 04e: dup
      // 04f: bipush 2
      // 050: aaload
      // 051: checkcast java/lang/Double
      // 054: invokevirtual java/lang/Double.doubleValue ()D
      // 057: dstore 6
      // 059: dup
      // 05a: bipush 0
      // 05b: aaload
      // 05c: checkcast java/lang/Double
      // 05f: invokevirtual java/lang/Double.doubleValue ()D
      // 062: dstore 2
      // 063: pop
      // 064: getstatic dev/krypton/9x.a J
      // 067: lload 10
      // 069: lxor
      // 06a: lstore 10
      // 06c: lload 10
      // 06e: dup2
      // 06f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49190 ]
      // 072: lxor
      // 073: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49191 ]
      // 076: land
      // 077: lstore 18
      // 079: dup2
      // 07a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49192 ]
      // 07d: lxor
      // 07e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49193 ]
      // 081: land
      // 082: lstore 20
      // 084: dup2
      // 085: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49194 ]
      // 088: lxor
      // 089: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49195 ]
      // 08c: land
      // 08d: lstore 22
      // 08f: dup2
      // 090: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49196 ]
      // 093: lxor
      // 094: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49197 ]
      // 097: land
      // 098: lstore 24
      // 09a: dup2
      // 09b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49198 ]
      // 09e: lxor
      // 09f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49199 ]
      // 0a2: land
      // 0a3: lstore 26
      // 0a5: dup2
      // 0a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49200 ]
      // 0a9: lxor
      // 0aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49201 ]
      // 0ad: land
      // 0ae: lstore 28
      // 0b0: pop2
      // 0b1: aload 0
      // 0b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49202 ]
      // 0b5: lload 10
      // 0b7: invokedynamic à (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5750 ]
      // 0bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49203 ]
      // 0c2: lload 10
      // 0c4: lxor
      // 0c5: invokedynamic h (IJ)I bsm=dev/krypton/9x.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: lload 24
      // 0cc: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5751 ]
      // 0cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49204 ]
      // 0d2: lload 10
      // 0d4: lxor
      // 0d5: invokedynamic h (IJ)I bsm=dev/krypton/9x.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: bipush 3
      // 0db: anewarray 4
      // 0de: dup_x1
      // 0df: swap
      // 0e0: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0e3: bipush 2
      // 0e4: swap
      // 0e5: aastore
      // 0e6: dup_x2
      // 0e7: dup_x2
      // 0e8: pop
      // 0e9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ec: bipush 1
      // 0ed: swap
      // 0ee: aastore
      // 0ef: dup_x1
      // 0f0: swap
      // 0f1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0f4: bipush 0
      // 0f5: swap
      // 0f6: aastore
      // 0f7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49205 ]
      // 0fa: lload 10
      // 0fc: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: invokestatic dev/krypton/3h.1 ()[Ldev/krypton/0Z;
      // 104: aload 0
      // 105: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49206 ]
      // 108: lload 10
      // 10a: invokedynamic à (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: dload 2
      // 110: dload 4
      // 112: dload 6
      // 114: lload 28
      // 116: bipush 4
      // 117: anewarray 4
      // 11a: dup_x2
      // 11b: dup_x2
      // 11c: pop
      // 11d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 120: bipush 3
      // 121: swap
      // 122: aastore
      // 123: dup_x2
      // 124: dup_x2
      // 125: pop
      // 126: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 129: bipush 2
      // 12a: swap
      // 12b: aastore
      // 12c: dup_x2
      // 12d: dup_x2
      // 12e: pop
      // 12f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 132: bipush 1
      // 133: swap
      // 134: aastore
      // 135: dup_x2
      // 136: dup_x2
      // 137: pop
      // 138: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 13b: bipush 0
      // 13c: swap
      // 13d: aastore
      // 13e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49207 ]
      // 141: lload 10
      // 143: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: aload 16
      // 14a: lload 20
      // 14c: bipush 2
      // 14d: anewarray 4
      // 150: dup_x2
      // 151: dup_x2
      // 152: pop
      // 153: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 156: bipush 1
      // 157: swap
      // 158: aastore
      // 159: dup_x1
      // 15a: swap
      // 15b: bipush 0
      // 15c: swap
      // 15d: aastore
      // 15e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49208 ]
      // 161: lload 10
      // 163: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168: lload 18
      // 16a: bipush 1
      // 16b: anewarray 4
      // 16e: dup_x2
      // 16f: dup_x2
      // 170: pop
      // 171: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 174: bipush 0
      // 175: swap
      // 176: aastore
      // 177: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49209 ]
      // 17a: lload 10
      // 17c: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: istore 31
      // 183: aload 0
      // 184: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49210 ]
      // 187: lload 10
      // 189: invokedynamic à (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e: dload 2
      // 18f: dload 4
      // 191: dload 14
      // 193: lload 28
      // 195: bipush 4
      // 196: anewarray 4
      // 199: dup_x2
      // 19a: dup_x2
      // 19b: pop
      // 19c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 19f: bipush 3
      // 1a0: swap
      // 1a1: aastore
      // 1a2: dup_x2
      // 1a3: dup_x2
      // 1a4: pop
      // 1a5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1a8: bipush 2
      // 1a9: swap
      // 1aa: aastore
      // 1ab: dup_x2
      // 1ac: dup_x2
      // 1ad: pop
      // 1ae: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1b1: bipush 1
      // 1b2: swap
      // 1b3: aastore
      // 1b4: dup_x2
      // 1b5: dup_x2
      // 1b6: pop
      // 1b7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1ba: bipush 0
      // 1bb: swap
      // 1bc: aastore
      // 1bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49211 ]
      // 1c0: lload 10
      // 1c2: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c7: aload 16
      // 1c9: lload 20
      // 1cb: bipush 2
      // 1cc: anewarray 4
      // 1cf: dup_x2
      // 1d0: dup_x2
      // 1d1: pop
      // 1d2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1d5: bipush 1
      // 1d6: swap
      // 1d7: aastore
      // 1d8: dup_x1
      // 1d9: swap
      // 1da: bipush 0
      // 1db: swap
      // 1dc: aastore
      // 1dd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49212 ]
      // 1e0: lload 10
      // 1e2: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e7: lload 18
      // 1e9: bipush 1
      // 1ea: anewarray 4
      // 1ed: dup_x2
      // 1ee: dup_x2
      // 1ef: pop
      // 1f0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1f3: bipush 0
      // 1f4: swap
      // 1f5: aastore
      // 1f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49213 ]
      // 1f9: lload 10
      // 1fb: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 200: istore 32
      // 202: aload 0
      // 203: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49214 ]
      // 206: lload 10
      // 208: invokedynamic à (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20d: dload 8
      // 20f: dload 4
      // 211: dload 6
      // 213: lload 28
      // 215: bipush 4
      // 216: anewarray 4
      // 219: dup_x2
      // 21a: dup_x2
      // 21b: pop
      // 21c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 21f: bipush 3
      // 220: swap
      // 221: aastore
      // 222: dup_x2
      // 223: dup_x2
      // 224: pop
      // 225: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 228: bipush 2
      // 229: swap
      // 22a: aastore
      // 22b: dup_x2
      // 22c: dup_x2
      // 22d: pop
      // 22e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 231: bipush 1
      // 232: swap
      // 233: aastore
      // 234: dup_x2
      // 235: dup_x2
      // 236: pop
      // 237: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 23a: bipush 0
      // 23b: swap
      // 23c: aastore
      // 23d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49215 ]
      // 240: lload 10
      // 242: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 247: aload 16
      // 249: lload 20
      // 24b: bipush 2
      // 24c: anewarray 4
      // 24f: dup_x2
      // 250: dup_x2
      // 251: pop
      // 252: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 255: bipush 1
      // 256: swap
      // 257: aastore
      // 258: dup_x1
      // 259: swap
      // 25a: bipush 0
      // 25b: swap
      // 25c: aastore
      // 25d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49216 ]
      // 260: lload 10
      // 262: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 267: lload 18
      // 269: bipush 1
      // 26a: anewarray 4
      // 26d: dup_x2
      // 26e: dup_x2
      // 26f: pop
      // 270: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 273: bipush 0
      // 274: swap
      // 275: aastore
      // 276: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49217 ]
      // 279: lload 10
      // 27b: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 280: istore 33
      // 282: aload 0
      // 283: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49218 ]
      // 286: lload 10
      // 288: invokedynamic à (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28d: dload 8
      // 28f: dload 4
      // 291: dload 14
      // 293: lload 28
      // 295: bipush 4
      // 296: anewarray 4
      // 299: dup_x2
      // 29a: dup_x2
      // 29b: pop
      // 29c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 29f: bipush 3
      // 2a0: swap
      // 2a1: aastore
      // 2a2: dup_x2
      // 2a3: dup_x2
      // 2a4: pop
      // 2a5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2a8: bipush 2
      // 2a9: swap
      // 2aa: aastore
      // 2ab: dup_x2
      // 2ac: dup_x2
      // 2ad: pop
      // 2ae: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2b1: bipush 1
      // 2b2: swap
      // 2b3: aastore
      // 2b4: dup_x2
      // 2b5: dup_x2
      // 2b6: pop
      // 2b7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2ba: bipush 0
      // 2bb: swap
      // 2bc: aastore
      // 2bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49219 ]
      // 2c0: lload 10
      // 2c2: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c7: aload 16
      // 2c9: lload 20
      // 2cb: bipush 2
      // 2cc: anewarray 4
      // 2cf: dup_x2
      // 2d0: dup_x2
      // 2d1: pop
      // 2d2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2d5: bipush 1
      // 2d6: swap
      // 2d7: aastore
      // 2d8: dup_x1
      // 2d9: swap
      // 2da: bipush 0
      // 2db: swap
      // 2dc: aastore
      // 2dd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49220 ]
      // 2e0: lload 10
      // 2e2: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e7: lload 18
      // 2e9: bipush 1
      // 2ea: anewarray 4
      // 2ed: dup_x2
      // 2ee: dup_x2
      // 2ef: pop
      // 2f0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2f3: bipush 0
      // 2f4: swap
      // 2f5: aastore
      // 2f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49221 ]
      // 2f9: lload 10
      // 2fb: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 300: istore 34
      // 302: aload 0
      // 303: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49222 ]
      // 306: lload 10
      // 308: invokedynamic à (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30d: dload 2
      // 30e: dload 12
      // 310: dload 6
      // 312: lload 28
      // 314: bipush 4
      // 315: anewarray 4
      // 318: dup_x2
      // 319: dup_x2
      // 31a: pop
      // 31b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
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
      // 32d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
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
      // 33c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49223 ]
      // 33f: lload 10
      // 341: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 346: aload 16
      // 348: lload 20
      // 34a: bipush 2
      // 34b: anewarray 4
      // 34e: dup_x2
      // 34f: dup_x2
      // 350: pop
      // 351: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 354: bipush 1
      // 355: swap
      // 356: aastore
      // 357: dup_x1
      // 358: swap
      // 359: bipush 0
      // 35a: swap
      // 35b: aastore
      // 35c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49224 ]
      // 35f: lload 10
      // 361: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 366: lload 18
      // 368: bipush 1
      // 369: anewarray 4
      // 36c: dup_x2
      // 36d: dup_x2
      // 36e: pop
      // 36f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 372: bipush 0
      // 373: swap
      // 374: aastore
      // 375: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49225 ]
      // 378: lload 10
      // 37a: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37f: istore 35
      // 381: aload 0
      // 382: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49226 ]
      // 385: lload 10
      // 387: invokedynamic à (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38c: dload 2
      // 38d: dload 12
      // 38f: dload 14
      // 391: lload 28
      // 393: bipush 4
      // 394: anewarray 4
      // 397: dup_x2
      // 398: dup_x2
      // 399: pop
      // 39a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 39d: bipush 3
      // 39e: swap
      // 39f: aastore
      // 3a0: dup_x2
      // 3a1: dup_x2
      // 3a2: pop
      // 3a3: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3a6: bipush 2
      // 3a7: swap
      // 3a8: aastore
      // 3a9: dup_x2
      // 3aa: dup_x2
      // 3ab: pop
      // 3ac: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3af: bipush 1
      // 3b0: swap
      // 3b1: aastore
      // 3b2: dup_x2
      // 3b3: dup_x2
      // 3b4: pop
      // 3b5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3b8: bipush 0
      // 3b9: swap
      // 3ba: aastore
      // 3bb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49227 ]
      // 3be: lload 10
      // 3c0: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c5: aload 16
      // 3c7: lload 20
      // 3c9: bipush 2
      // 3ca: anewarray 4
      // 3cd: dup_x2
      // 3ce: dup_x2
      // 3cf: pop
      // 3d0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3d3: bipush 1
      // 3d4: swap
      // 3d5: aastore
      // 3d6: dup_x1
      // 3d7: swap
      // 3d8: bipush 0
      // 3d9: swap
      // 3da: aastore
      // 3db: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49228 ]
      // 3de: lload 10
      // 3e0: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e5: lload 18
      // 3e7: bipush 1
      // 3e8: anewarray 4
      // 3eb: dup_x2
      // 3ec: dup_x2
      // 3ed: pop
      // 3ee: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3f1: bipush 0
      // 3f2: swap
      // 3f3: aastore
      // 3f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49229 ]
      // 3f7: lload 10
      // 3f9: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fe: istore 36
      // 400: astore 30
      // 402: aload 0
      // 403: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49230 ]
      // 406: lload 10
      // 408: invokedynamic à (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40d: dload 8
      // 40f: dload 12
      // 411: dload 6
      // 413: lload 28
      // 415: bipush 4
      // 416: anewarray 4
      // 419: dup_x2
      // 41a: dup_x2
      // 41b: pop
      // 41c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 41f: bipush 3
      // 420: swap
      // 421: aastore
      // 422: dup_x2
      // 423: dup_x2
      // 424: pop
      // 425: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 428: bipush 2
      // 429: swap
      // 42a: aastore
      // 42b: dup_x2
      // 42c: dup_x2
      // 42d: pop
      // 42e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 431: bipush 1
      // 432: swap
      // 433: aastore
      // 434: dup_x2
      // 435: dup_x2
      // 436: pop
      // 437: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 43a: bipush 0
      // 43b: swap
      // 43c: aastore
      // 43d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49231 ]
      // 440: lload 10
      // 442: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 447: aload 16
      // 449: lload 20
      // 44b: bipush 2
      // 44c: anewarray 4
      // 44f: dup_x2
      // 450: dup_x2
      // 451: pop
      // 452: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 455: bipush 1
      // 456: swap
      // 457: aastore
      // 458: dup_x1
      // 459: swap
      // 45a: bipush 0
      // 45b: swap
      // 45c: aastore
      // 45d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49232 ]
      // 460: lload 10
      // 462: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 467: lload 18
      // 469: bipush 1
      // 46a: anewarray 4
      // 46d: dup_x2
      // 46e: dup_x2
      // 46f: pop
      // 470: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 473: bipush 0
      // 474: swap
      // 475: aastore
      // 476: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49233 ]
      // 479: lload 10
      // 47b: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 480: istore 37
      // 482: aload 0
      // 483: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49234 ]
      // 486: lload 10
      // 488: invokedynamic à (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48d: dload 8
      // 48f: dload 12
      // 491: dload 14
      // 493: lload 28
      // 495: bipush 4
      // 496: anewarray 4
      // 499: dup_x2
      // 49a: dup_x2
      // 49b: pop
      // 49c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 49f: bipush 3
      // 4a0: swap
      // 4a1: aastore
      // 4a2: dup_x2
      // 4a3: dup_x2
      // 4a4: pop
      // 4a5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4a8: bipush 2
      // 4a9: swap
      // 4aa: aastore
      // 4ab: dup_x2
      // 4ac: dup_x2
      // 4ad: pop
      // 4ae: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4b1: bipush 1
      // 4b2: swap
      // 4b3: aastore
      // 4b4: dup_x2
      // 4b5: dup_x2
      // 4b6: pop
      // 4b7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4ba: bipush 0
      // 4bb: swap
      // 4bc: aastore
      // 4bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49235 ]
      // 4c0: lload 10
      // 4c2: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c7: aload 16
      // 4c9: lload 20
      // 4cb: bipush 2
      // 4cc: anewarray 4
      // 4cf: dup_x2
      // 4d0: dup_x2
      // 4d1: pop
      // 4d2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4d5: bipush 1
      // 4d6: swap
      // 4d7: aastore
      // 4d8: dup_x1
      // 4d9: swap
      // 4da: bipush 0
      // 4db: swap
      // 4dc: aastore
      // 4dd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49236 ]
      // 4e0: lload 10
      // 4e2: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e7: lload 18
      // 4e9: bipush 1
      // 4ea: anewarray 4
      // 4ed: dup_x2
      // 4ee: dup_x2
      // 4ef: pop
      // 4f0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4f3: bipush 0
      // 4f4: swap
      // 4f5: aastore
      // 4f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49237 ]
      // 4f9: lload 10
      // 4fb: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 500: istore 38
      // 502: iload 17
      // 504: aload 30
      // 506: ifnonnull 73c
      // 509: ifne 6e7
      // 50c: goto 513
      // 50f: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 512: athrow
      // 513: aload 0
      // 514: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49238 ]
      // 517: lload 10
      // 519: invokedynamic à (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51e: iload 31
      // 520: iload 32
      // 522: iload 36
      // 524: lload 22
      // 526: iload 35
      // 528: bipush 5
      // 529: anewarray 4
      // 52c: dup_x1
      // 52d: swap
      // 52e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 531: bipush 4
      // 532: swap
      // 533: aastore
      // 534: dup_x2
      // 535: dup_x2
      // 536: pop
      // 537: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 53a: bipush 3
      // 53b: swap
      // 53c: aastore
      // 53d: dup_x1
      // 53e: swap
      // 53f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 542: bipush 2
      // 543: swap
      // 544: aastore
      // 545: dup_x1
      // 546: swap
      // 547: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 54a: bipush 1
      // 54b: swap
      // 54c: aastore
      // 54d: dup_x1
      // 54e: swap
      // 54f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 552: bipush 0
      // 553: swap
      // 554: aastore
      // 555: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49239 ]
      // 558: lload 10
      // 55a: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55f: aload 30
      // 561: aload 0
      // 562: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49240 ]
      // 565: lload 10
      // 567: invokedynamic à (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56c: iload 33
      // 56e: iload 37
      // 570: iload 38
      // 572: lload 22
      // 574: iload 34
      // 576: bipush 5
      // 577: anewarray 4
      // 57a: dup_x1
      // 57b: swap
      // 57c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 57f: bipush 4
      // 580: swap
      // 581: aastore
      // 582: dup_x2
      // 583: dup_x2
      // 584: pop
      // 585: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 588: bipush 3
      // 589: swap
      // 58a: aastore
      // 58b: dup_x1
      // 58c: swap
      // 58d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 590: bipush 2
      // 591: swap
      // 592: aastore
      // 593: dup_x1
      // 594: swap
      // 595: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 598: bipush 1
      // 599: swap
      // 59a: aastore
      // 59b: dup_x1
      // 59c: swap
      // 59d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 5a0: bipush 0
      // 5a1: swap
      // 5a2: aastore
      // 5a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49241 ]
      // 5a6: lload 10
      // 5a8: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ad: aload 0
      // 5ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49242 ]
      // 5b1: lload 10
      // 5b3: invokedynamic à (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b8: iload 31
      // 5ba: iload 35
      // 5bc: iload 37
      // 5be: lload 22
      // 5c0: iload 33
      // 5c2: bipush 5
      // 5c3: anewarray 4
      // 5c6: dup_x1
      // 5c7: swap
      // 5c8: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 5cb: bipush 4
      // 5cc: swap
      // 5cd: aastore
      // 5ce: dup_x2
      // 5cf: dup_x2
      // 5d0: pop
      // 5d1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5d4: bipush 3
      // 5d5: swap
      // 5d6: aastore
      // 5d7: dup_x1
      // 5d8: swap
      // 5d9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 5dc: bipush 2
      // 5dd: swap
      // 5de: aastore
      // 5df: dup_x1
      // 5e0: swap
      // 5e1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 5e4: bipush 1
      // 5e5: swap
      // 5e6: aastore
      // 5e7: dup_x1
      // 5e8: swap
      // 5e9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 5ec: bipush 0
      // 5ed: swap
      // 5ee: aastore
      // 5ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49243 ]
      // 5f2: lload 10
      // 5f4: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f9: aload 0
      // 5fa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49244 ]
      // 5fd: lload 10
      // 5ff: invokedynamic à (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 604: iload 32
      // 606: iload 34
      // 608: iload 38
      // 60a: lload 22
      // 60c: iload 36
      // 60e: bipush 5
      // 60f: anewarray 4
      // 612: dup_x1
      // 613: swap
      // 614: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 617: bipush 4
      // 618: swap
      // 619: aastore
      // 61a: dup_x2
      // 61b: dup_x2
      // 61c: pop
      // 61d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 620: bipush 3
      // 621: swap
      // 622: aastore
      // 623: dup_x1
      // 624: swap
      // 625: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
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
      // 63b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49245 ]
      // 63e: lload 10
      // 640: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 645: aload 0
      // 646: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49246 ]
      // 649: lload 10
      // 64b: invokedynamic à (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 650: iload 31
      // 652: iload 33
      // 654: iload 34
      // 656: lload 22
      // 658: iload 32
      // 65a: bipush 5
      // 65b: anewarray 4
      // 65e: dup_x1
      // 65f: swap
      // 660: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 663: bipush 4
      // 664: swap
      // 665: aastore
      // 666: dup_x2
      // 667: dup_x2
      // 668: pop
      // 669: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 66c: bipush 3
      // 66d: swap
      // 66e: aastore
      // 66f: dup_x1
      // 670: swap
      // 671: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 674: bipush 2
      // 675: swap
      // 676: aastore
      // 677: dup_x1
      // 678: swap
      // 679: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 67c: bipush 1
      // 67d: swap
      // 67e: aastore
      // 67f: dup_x1
      // 680: swap
      // 681: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 684: bipush 0
      // 685: swap
      // 686: aastore
      // 687: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49247 ]
      // 68a: lload 10
      // 68c: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 691: aload 0
      // 692: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49248 ]
      // 695: lload 10
      // 697: invokedynamic à (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69c: iload 35
      // 69e: iload 36
      // 6a0: iload 38
      // 6a2: lload 22
      // 6a4: iload 37
      // 6a6: bipush 5
      // 6a7: anewarray 4
      // 6aa: dup_x1
      // 6ab: swap
      // 6ac: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 6af: bipush 4
      // 6b0: swap
      // 6b1: aastore
      // 6b2: dup_x2
      // 6b3: dup_x2
      // 6b4: pop
      // 6b5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6b8: bipush 3
      // 6b9: swap
      // 6ba: aastore
      // 6bb: dup_x1
      // 6bc: swap
      // 6bd: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 6c0: bipush 2
      // 6c1: swap
      // 6c2: aastore
      // 6c3: dup_x1
      // 6c4: swap
      // 6c5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 6c8: bipush 1
      // 6c9: swap
      // 6ca: aastore
      // 6cb: dup_x1
      // 6cc: swap
      // 6cd: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 6d0: bipush 0
      // 6d1: swap
      // 6d2: aastore
      // 6d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49249 ]
      // 6d6: lload 10
      // 6d8: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6dd: ifnull ab2
      // 6e0: goto 6e7
      // 6e3: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6e6: athrow
      // 6e7: iload 17
      // 6e9: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5752 ]
      // 6ec: lload 10
      // 6ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49250 ]
      // 6f1: lcmp
      // 6f2: ifgt 7a2
      // 6f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49251 ]
      // 6f8: lload 10
      // 6fa: lxor
      // 6fb: invokedynamic h (IJ)I bsm=dev/krypton/9x.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 700: aload 30
      // 702: ifnonnull 7a2
      // 705: goto 70c
      // 708: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 70b: athrow
      // 70c: lload 26
      // 70e: bipush 3
      // 70f: anewarray 4
      // 712: dup_x2
      // 713: dup_x2
      // 714: pop
      // 715: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 718: bipush 2
      // 719: swap
      // 71a: aastore
      // 71b: dup_x1
      // 71c: swap
      // 71d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 720: bipush 1
      // 721: swap
      // 722: aastore
      // 723: dup_x1
      // 724: swap
      // 725: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 728: bipush 0
      // 729: swap
      // 72a: aastore
      // 72b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49252 ]
      // 72e: lload 10
      // 730: invokedynamic ë (Ljava/lang/Object;JJ)Z bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 735: goto 73c
      // 738: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 73b: athrow
      // 73c: ifeq 792
      // 73f: aload 0
      // 740: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49253 ]
      // 743: lload 10
      // 745: invokedynamic à (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74a: iload 31
      // 74c: iload 32
      // 74e: iload 36
      // 750: lload 22
      // 752: iload 35
      // 754: bipush 5
      // 755: anewarray 4
      // 758: dup_x1
      // 759: swap
      // 75a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 75d: bipush 4
      // 75e: swap
      // 75f: aastore
      // 760: dup_x2
      // 761: dup_x2
      // 762: pop
      // 763: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 766: bipush 3
      // 767: swap
      // 768: aastore
      // 769: dup_x1
      // 76a: swap
      // 76b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 76e: bipush 2
      // 76f: swap
      // 770: aastore
      // 771: dup_x1
      // 772: swap
      // 773: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 776: bipush 1
      // 777: swap
      // 778: aastore
      // 779: dup_x1
      // 77a: swap
      // 77b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 77e: bipush 0
      // 77f: swap
      // 780: aastore
      // 781: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49254 ]
      // 784: lload 10
      // 786: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78b: goto 792
      // 78e: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 791: athrow
      // 792: iload 17
      // 794: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5753 ]
      // 797: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49255 ]
      // 79a: lload 10
      // 79c: lxor
      // 79d: invokedynamic h (IJ)I bsm=dev/krypton/9x.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a2: aload 30
      // 7a4: lload 10
      // 7a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49256 ]
      // 7a9: lcmp
      // 7aa: ifgt 851
      // 7ad: ifnonnull 84f
      // 7b0: lload 26
      // 7b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49257 ]
      // 7b5: lload 10
      // 7b7: lcmp
      // 7b8: ifle 84a
      // 7bb: bipush 3
      // 7bc: anewarray 4
      // 7bf: dup_x2
      // 7c0: dup_x2
      // 7c1: pop
      // 7c2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7c5: bipush 2
      // 7c6: swap
      // 7c7: aastore
      // 7c8: dup_x1
      // 7c9: swap
      // 7ca: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 7cd: bipush 1
      // 7ce: swap
      // 7cf: aastore
      // 7d0: dup_x1
      // 7d1: swap
      // 7d2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 7d5: bipush 0
      // 7d6: swap
      // 7d7: aastore
      // 7d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49258 ]
      // 7db: lload 10
      // 7dd: invokedynamic ë (Ljava/lang/Object;JJ)Z bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e2: ifeq 83f
      // 7e5: goto 7ec
      // 7e8: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7eb: athrow
      // 7ec: aload 0
      // 7ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49259 ]
      // 7f0: lload 10
      // 7f2: invokedynamic à (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f7: iload 33
      // 7f9: iload 37
      // 7fb: iload 38
      // 7fd: lload 22
      // 7ff: iload 34
      // 801: bipush 5
      // 802: anewarray 4
      // 805: dup_x1
      // 806: swap
      // 807: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 80a: bipush 4
      // 80b: swap
      // 80c: aastore
      // 80d: dup_x2
      // 80e: dup_x2
      // 80f: pop
      // 810: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 813: bipush 3
      // 814: swap
      // 815: aastore
      // 816: dup_x1
      // 817: swap
      // 818: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 81b: bipush 2
      // 81c: swap
      // 81d: aastore
      // 81e: dup_x1
      // 81f: swap
      // 820: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 823: bipush 1
      // 824: swap
      // 825: aastore
      // 826: dup_x1
      // 827: swap
      // 828: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 82b: bipush 0
      // 82c: swap
      // 82d: aastore
      // 82e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49260 ]
      // 831: lload 10
      // 833: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 838: goto 83f
      // 83b: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 83e: athrow
      // 83f: iload 17
      // 841: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5754 ]
      // 844: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49261 ]
      // 847: lload 10
      // 849: lxor
      // 84a: invokedynamic h (IJ)I bsm=dev/krypton/9x.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84f: aload 30
      // 851: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49262 ]
      // 854: lload 10
      // 856: lcmp
      // 857: ifle 920
      // 85a: ifnonnull 911
      // 85d: lload 26
      // 85f: bipush 3
      // 860: anewarray 4
      // 863: dup_x2
      // 864: dup_x2
      // 865: pop
      // 866: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 869: bipush 2
      // 86a: swap
      // 86b: aastore
      // 86c: dup_x1
      // 86d: swap
      // 86e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 871: bipush 1
      // 872: swap
      // 873: aastore
      // 874: dup_x1
      // 875: swap
      // 876: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 879: bipush 0
      // 87a: swap
      // 87b: aastore
      // 87c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49263 ]
      // 87f: lload 10
      // 881: invokedynamic ë (Ljava/lang/Object;JJ)Z bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 886: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49264 ]
      // 889: lload 10
      // 88b: lcmp
      // 88c: iflt 8ee
      // 88f: ifeq 8ec
      // 892: goto 899
      // 895: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 898: athrow
      // 899: aload 0
      // 89a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49265 ]
      // 89d: lload 10
      // 89f: invokedynamic à (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a4: iload 31
      // 8a6: iload 35
      // 8a8: iload 37
      // 8aa: lload 22
      // 8ac: iload 33
      // 8ae: bipush 5
      // 8af: anewarray 4
      // 8b2: dup_x1
      // 8b3: swap
      // 8b4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 8b7: bipush 4
      // 8b8: swap
      // 8b9: aastore
      // 8ba: dup_x2
      // 8bb: dup_x2
      // 8bc: pop
      // 8bd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 8c0: bipush 3
      // 8c1: swap
      // 8c2: aastore
      // 8c3: dup_x1
      // 8c4: swap
      // 8c5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 8c8: bipush 2
      // 8c9: swap
      // 8ca: aastore
      // 8cb: dup_x1
      // 8cc: swap
      // 8cd: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 8d0: bipush 1
      // 8d1: swap
      // 8d2: aastore
      // 8d3: dup_x1
      // 8d4: swap
      // 8d5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 8d8: bipush 0
      // 8d9: swap
      // 8da: aastore
      // 8db: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49266 ]
      // 8de: lload 10
      // 8e0: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e5: goto 8ec
      // 8e8: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 8eb: athrow
      // 8ec: iload 17
      // 8ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49267 ]
      // 8f1: lload 10
      // 8f3: lcmp
      // 8f4: iflt 9da
      // 8f7: aload 30
      // 8f9: ifnonnull 9da
      // 8fc: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5755 ]
      // 8ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49268 ]
      // 902: lload 10
      // 904: lxor
      // 905: invokedynamic h (IJ)I bsm=dev/krypton/9x.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90a: goto 911
      // 90d: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 910: athrow
      // 911: lload 26
      // 913: bipush 3
      // 914: anewarray 4
      // 917: dup_x2
      // 918: dup_x2
      // 919: pop
      // 91a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 91d: bipush 2
      // 91e: swap
      // 91f: aastore
      // 920: dup_x1
      // 921: swap
      // 922: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 925: bipush 1
      // 926: swap
      // 927: aastore
      // 928: dup_x1
      // 929: swap
      // 92a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 92d: bipush 0
      // 92e: swap
      // 92f: aastore
      // 930: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49269 ]
      // 933: lload 10
      // 935: invokedynamic ë (Ljava/lang/Object;JJ)Z bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49270 ]
      // 93d: lload 10
      // 93f: lcmp
      // 940: ifle 99b
      // 943: ifeq 999
      // 946: aload 0
      // 947: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49271 ]
      // 94a: lload 10
      // 94c: invokedynamic à (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 951: iload 32
      // 953: iload 34
      // 955: iload 38
      // 957: lload 22
      // 959: iload 36
      // 95b: bipush 5
      // 95c: anewarray 4
      // 95f: dup_x1
      // 960: swap
      // 961: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 964: bipush 4
      // 965: swap
      // 966: aastore
      // 967: dup_x2
      // 968: dup_x2
      // 969: pop
      // 96a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 96d: bipush 3
      // 96e: swap
      // 96f: aastore
      // 970: dup_x1
      // 971: swap
      // 972: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 975: bipush 2
      // 976: swap
      // 977: aastore
      // 978: dup_x1
      // 979: swap
      // 97a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 97d: bipush 1
      // 97e: swap
      // 97f: aastore
      // 980: dup_x1
      // 981: swap
      // 982: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 985: bipush 0
      // 986: swap
      // 987: aastore
      // 988: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49272 ]
      // 98b: lload 10
      // 98d: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 992: goto 999
      // 995: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 998: athrow
      // 999: iload 17
      // 99b: bipush 4
      // 99c: lload 10
      // 99e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49273 ]
      // 9a1: lcmp
      // 9a2: ifge a33
      // 9a5: aload 30
      // 9a7: ifnonnull a33
      // 9aa: lload 26
      // 9ac: bipush 3
      // 9ad: anewarray 4
      // 9b0: dup_x2
      // 9b1: dup_x2
      // 9b2: pop
      // 9b3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9b6: bipush 2
      // 9b7: swap
      // 9b8: aastore
      // 9b9: dup_x1
      // 9ba: swap
      // 9bb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 9be: bipush 1
      // 9bf: swap
      // 9c0: aastore
      // 9c1: dup_x1
      // 9c2: swap
      // 9c3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 9c6: bipush 0
      // 9c7: swap
      // 9c8: aastore
      // 9c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49274 ]
      // 9cc: lload 10
      // 9ce: invokedynamic ë (Ljava/lang/Object;JJ)Z bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d3: goto 9da
      // 9d6: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 9d9: athrow
      // 9da: ifeq a30
      // 9dd: aload 0
      // 9de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49275 ]
      // 9e1: lload 10
      // 9e3: invokedynamic à (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e8: iload 31
      // 9ea: iload 33
      // 9ec: iload 34
      // 9ee: lload 22
      // 9f0: iload 32
      // 9f2: bipush 5
      // 9f3: anewarray 4
      // 9f6: dup_x1
      // 9f7: swap
      // 9f8: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 9fb: bipush 4
      // 9fc: swap
      // 9fd: aastore
      // 9fe: dup_x2
      // 9ff: dup_x2
      // a00: pop
      // a01: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a04: bipush 3
      // a05: swap
      // a06: aastore
      // a07: dup_x1
      // a08: swap
      // a09: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // a0c: bipush 2
      // a0d: swap
      // a0e: aastore
      // a0f: dup_x1
      // a10: swap
      // a11: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // a14: bipush 1
      // a15: swap
      // a16: aastore
      // a17: dup_x1
      // a18: swap
      // a19: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // a1c: bipush 0
      // a1d: swap
      // a1e: aastore
      // a1f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49276 ]
      // a22: lload 10
      // a24: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a29: goto a30
      // a2c: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // a2f: athrow
      // a30: iload 17
      // a32: bipush 2
      // a33: lload 26
      // a35: bipush 3
      // a36: anewarray 4
      // a39: dup_x2
      // a3a: dup_x2
      // a3b: pop
      // a3c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a3f: bipush 2
      // a40: swap
      // a41: aastore
      // a42: dup_x1
      // a43: swap
      // a44: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // a47: bipush 1
      // a48: swap
      // a49: aastore
      // a4a: dup_x1
      // a4b: swap
      // a4c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // a4f: bipush 0
      // a50: swap
      // a51: aastore
      // a52: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49277 ]
      // a55: lload 10
      // a57: invokedynamic ë (Ljava/lang/Object;JJ)Z bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a5c: ifeq ab2
      // a5f: aload 0
      // a60: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49278 ]
      // a63: lload 10
      // a65: invokedynamic à (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a6a: iload 35
      // a6c: iload 36
      // a6e: iload 38
      // a70: lload 22
      // a72: iload 37
      // a74: bipush 5
      // a75: anewarray 4
      // a78: dup_x1
      // a79: swap
      // a7a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // a7d: bipush 4
      // a7e: swap
      // a7f: aastore
      // a80: dup_x2
      // a81: dup_x2
      // a82: pop
      // a83: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a86: bipush 3
      // a87: swap
      // a88: aastore
      // a89: dup_x1
      // a8a: swap
      // a8b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // a8e: bipush 2
      // a8f: swap
      // a90: aastore
      // a91: dup_x1
      // a92: swap
      // a93: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // a96: bipush 1
      // a97: swap
      // a98: aastore
      // a99: dup_x1
      // a9a: swap
      // a9b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // a9e: bipush 0
      // a9f: swap
      // aa0: aastore
      // aa1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49279 ]
      // aa4: lload 10
      // aa6: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aab: goto ab2
      // aae: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // ab1: athrow
      // ab2: return
   }

   public void _a/* $VF was: 6a*/(Object[] var1) {
      int var2 = (Integer)var1[5];
      int var8 = (Integer)var1[2];
      int var3 = (Integer)var1[1];
      2l var6 = (2l)var1[3];
      long var4 = (Long)var1[4];
      int var7 = (Integer)var1[0];
      var4 = a ^ var4;
      long var9 = (var4 ^ (long)Constants.cl<"c",49280>()) & (long)Constants.cl<"c",49281>();
      double var10001 = var7;
      double var10002 = var3;
      double var10003 = var8;
      double var10004 = var7 + 1;
      double var10006 = var3 + 1;
      double var10007 = var8 + 1;
      Object[] var10011 = new Object[]{null, null, null, null, null, null, null, var6, var2};
      var10011[6] = var10007;
      var10011[5] = var10006;
      var10011[4] = var9;
      var10011[3] = var10004;
      var10011[2] = var10003;
      var10011[1] = var10002;
      var10011[0] = var10001;
      b<"Å">(this, var10011, (long)Constants.cl<"c",49282>(), var4);
   }

   public void _1/* $VF was: 01*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 5
      // 003: aaload
      // 004: checkcast java/lang/Double
      // 007: invokevirtual java/lang/Double.doubleValue ()D
      // 00a: dstore 14
      // 00c: dup
      // 00d: bipush 1
      // 00e: aaload
      // 00f: checkcast java/lang/Double
      // 012: invokevirtual java/lang/Double.doubleValue ()D
      // 015: dstore 6
      // 017: dup
      // 018: bipush 10
      // 01a: aaload
      // 01b: checkcast java/lang/Long
      // 01e: invokevirtual java/lang/Long.longValue ()J
      // 021: lstore 16
      // 023: dup
      // 024: bipush 6
      // 026: aaload
      // 027: checkcast dev/krypton/2l
      // 02a: astore 19
      // 02c: dup
      // 02d: bipush 3
      // 02e: aaload
      // 02f: checkcast java/lang/Double
      // 032: invokevirtual java/lang/Double.doubleValue ()D
      // 035: dstore 10
      // 037: dup
      // 038: bipush 8
      // 03a: aaload
      // 03b: checkcast dev/krypton/1H
      // 03e: astore 2
      // 03f: dup
      // 040: bipush 4
      // 041: aaload
      // 042: checkcast java/lang/Double
      // 045: invokevirtual java/lang/Double.doubleValue ()D
      // 048: dstore 12
      // 04a: dup
      // 04b: bipush 7
      // 04d: aaload
      // 04e: checkcast dev/krypton/2l
      // 051: astore 18
      // 053: dup
      // 054: bipush 2
      // 055: aaload
      // 056: checkcast java/lang/Double
      // 059: invokevirtual java/lang/Double.doubleValue ()D
      // 05c: dstore 8
      // 05e: dup
      // 05f: bipush 9
      // 061: aaload
      // 062: checkcast java/lang/Integer
      // 065: invokevirtual java/lang/Integer.intValue ()I
      // 068: istore 3
      // 069: dup
      // 06a: bipush 0
      // 06b: aaload
      // 06c: checkcast java/lang/Double
      // 06f: invokevirtual java/lang/Double.doubleValue ()D
      // 072: dstore 4
      // 074: pop
      // 075: getstatic dev/krypton/9x.a J
      // 078: lload 16
      // 07a: lxor
      // 07b: lstore 16
      // 07d: lload 16
      // 07f: dup2
      // 080: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49283 ]
      // 083: lxor
      // 084: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49284 ]
      // 087: land
      // 088: lstore 20
      // 08a: dup2
      // 08b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49285 ]
      // 08e: lxor
      // 08f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49286 ]
      // 092: land
      // 093: lstore 22
      // 095: dup2
      // 096: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49287 ]
      // 099: lxor
      // 09a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49288 ]
      // 09d: land
      // 09e: lstore 24
      // 0a0: pop2
      // 0a1: invokestatic dev/krypton/3h.1 ()[Ldev/krypton/0Z;
      // 0a4: astore 26
      // 0a6: dload 4
      // 0a8: dload 6
      // 0aa: dload 8
      // 0ac: dload 10
      // 0ae: dload 12
      // 0b0: dload 14
      // 0b2: lload 22
      // 0b4: bipush 7
      // 0b6: anewarray 4
      // 0b9: dup_x2
      // 0ba: dup_x2
      // 0bb: pop
      // 0bc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0bf: bipush 6
      // 0c1: swap
      // 0c2: aastore
      // 0c3: dup_x2
      // 0c4: dup_x2
      // 0c5: pop
      // 0c6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0c9: bipush 5
      // 0ca: swap
      // 0cb: aastore
      // 0cc: dup_x2
      // 0cd: dup_x2
      // 0ce: pop
      // 0cf: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0d2: bipush 4
      // 0d3: swap
      // 0d4: aastore
      // 0d5: dup_x2
      // 0d6: dup_x2
      // 0d7: pop
      // 0d8: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0db: bipush 3
      // 0dc: swap
      // 0dd: aastore
      // 0de: dup_x2
      // 0df: dup_x2
      // 0e0: pop
      // 0e1: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0e4: bipush 2
      // 0e5: swap
      // 0e6: aastore
      // 0e7: dup_x2
      // 0e8: dup_x2
      // 0e9: pop
      // 0ea: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0ed: bipush 1
      // 0ee: swap
      // 0ef: aastore
      // 0f0: dup_x2
      // 0f1: dup_x2
      // 0f2: pop
      // 0f3: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0f6: bipush 0
      // 0f7: swap
      // 0f8: aastore
      // 0f9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49289 ]
      // 0fc: lload 16
      // 0fe: invokedynamic ë (Ljava/lang/Object;JJ)Z bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: aload 26
      // 105: ifnonnull 12a
      // 108: ifne 113
      // 10b: goto 112
      // 10e: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 111: athrow
      // 112: return
      // 113: aload 2
      // 114: aload 26
      // 116: ifnonnull 1d0
      // 119: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49290 ]
      // 11c: lload 16
      // 11e: invokedynamic Å (Ljava/lang/Object;JJ)Z bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: goto 12a
      // 126: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 129: athrow
      // 12a: ifeq 1cf
      // 12d: aload 18
      // 12f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49291 ]
      // 132: lload 16
      // 134: invokedynamic à (Ljava/lang/Object;JJ)I bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49292 ]
      // 13c: lload 16
      // 13e: lcmp
      // 13f: iflt 1da
      // 142: aload 26
      // 144: ifnonnull 1da
      // 147: goto 14e
      // 14a: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 14d: athrow
      // 14e: ifle 1cf
      // 151: goto 158
      // 154: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 157: athrow
      // 158: aload 0
      // 159: dload 4
      // 15b: dload 6
      // 15d: dload 8
      // 15f: dload 10
      // 161: lload 20
      // 163: dload 12
      // 165: dload 14
      // 167: aload 18
      // 169: iload 3
      // 16a: bipush 9
      // 16c: anewarray 4
      // 16f: dup_x1
      // 170: swap
      // 171: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 174: bipush 8
      // 176: swap
      // 177: aastore
      // 178: dup_x1
      // 179: swap
      // 17a: bipush 7
      // 17c: swap
      // 17d: aastore
      // 17e: dup_x2
      // 17f: dup_x2
      // 180: pop
      // 181: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 184: bipush 6
      // 186: swap
      // 187: aastore
      // 188: dup_x2
      // 189: dup_x2
      // 18a: pop
      // 18b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 18e: bipush 5
      // 18f: swap
      // 190: aastore
      // 191: dup_x2
      // 192: dup_x2
      // 193: pop
      // 194: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 197: bipush 4
      // 198: swap
      // 199: aastore
      // 19a: dup_x2
      // 19b: dup_x2
      // 19c: pop
      // 19d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1a0: bipush 3
      // 1a1: swap
      // 1a2: aastore
      // 1a3: dup_x2
      // 1a4: dup_x2
      // 1a5: pop
      // 1a6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1a9: bipush 2
      // 1aa: swap
      // 1ab: aastore
      // 1ac: dup_x2
      // 1ad: dup_x2
      // 1ae: pop
      // 1af: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1b2: bipush 1
      // 1b3: swap
      // 1b4: aastore
      // 1b5: dup_x2
      // 1b6: dup_x2
      // 1b7: pop
      // 1b8: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1bb: bipush 0
      // 1bc: swap
      // 1bd: aastore
      // 1be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49293 ]
      // 1c1: lload 16
      // 1c3: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c8: goto 1cf
      // 1cb: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1ce: athrow
      // 1cf: aload 2
      // 1d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49294 ]
      // 1d3: lload 16
      // 1d5: invokedynamic Å (Ljava/lang/Object;JJ)Z bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1da: aload 26
      // 1dc: ifnonnull 1fc
      // 1df: ifeq 276
      // 1e2: goto 1e9
      // 1e5: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1e8: athrow
      // 1e9: aload 19
      // 1eb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49295 ]
      // 1ee: lload 16
      // 1f0: invokedynamic à (Ljava/lang/Object;JJ)I bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f5: goto 1fc
      // 1f8: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1fb: athrow
      // 1fc: ifle 276
      // 1ff: aload 0
      // 200: dload 4
      // 202: dload 6
      // 204: dload 8
      // 206: dload 10
      // 208: lload 24
      // 20a: dload 12
      // 20c: dload 14
      // 20e: aload 19
      // 210: iload 3
      // 211: bipush 9
      // 213: anewarray 4
      // 216: dup_x1
      // 217: swap
      // 218: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 21b: bipush 8
      // 21d: swap
      // 21e: aastore
      // 21f: dup_x1
      // 220: swap
      // 221: bipush 7
      // 223: swap
      // 224: aastore
      // 225: dup_x2
      // 226: dup_x2
      // 227: pop
      // 228: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 22b: bipush 6
      // 22d: swap
      // 22e: aastore
      // 22f: dup_x2
      // 230: dup_x2
      // 231: pop
      // 232: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 235: bipush 5
      // 236: swap
      // 237: aastore
      // 238: dup_x2
      // 239: dup_x2
      // 23a: pop
      // 23b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 23e: bipush 4
      // 23f: swap
      // 240: aastore
      // 241: dup_x2
      // 242: dup_x2
      // 243: pop
      // 244: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 247: bipush 3
      // 248: swap
      // 249: aastore
      // 24a: dup_x2
      // 24b: dup_x2
      // 24c: pop
      // 24d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 250: bipush 2
      // 251: swap
      // 252: aastore
      // 253: dup_x2
      // 254: dup_x2
      // 255: pop
      // 256: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 259: bipush 1
      // 25a: swap
      // 25b: aastore
      // 25c: dup_x2
      // 25d: dup_x2
      // 25e: pop
      // 25f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 262: bipush 0
      // 263: swap
      // 264: aastore
      // 265: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49296 ]
      // 268: lload 16
      // 26a: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26f: goto 276
      // 272: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 275: athrow
      // 276: return
   }

   public void _/* $VF was: 9*/(Object[] var1) {
      2l var3 = (2l)var1[2];
      2l var8 = (2l)var1[1];
      int var5 = (Integer)var1[5];
      long var6 = (Long)var1[3];
      1H var4 = (1H)var1[4];
      class_2338 var2 = (class_2338)var1[0];
      var6 = a ^ var6;
      long var9 = (var6 ^ (long)Constants.cl<"c",49297>()) & (long)Constants.cl<"c",49298>();
      double var10001 = b<"Å">(var2, (long)Constants.cl<"c",49299>(), var6);
      double var10002 = b<"Å">(var2, (long)Constants.cl<"c",49300>(), var6);
      double var10003 = b<"Å">(var2, (long)Constants.cl<"c",49301>(), var6);
      double var10004 = b<"Å">(var2, (long)Constants.cl<"c",49302>(), var6) + 1;
      double var10005 = b<"Å">(var2, (long)Constants.cl<"c",49303>(), var6) + 1;
      double var10006 = b<"Å">(var2, (long)Constants.cl<"c",49304>(), var6) + 1;
      Object[] var10013 = new Object[]{null, null, null, null, null, null, null, null, null, null, var9};
      var10013[9] = var5;
      var10013[8] = var4;
      var10013[7] = var3;
      var10013[6] = var8;
      var10013[5] = var10006;
      var10013[4] = var10005;
      var10013[3] = var10004;
      var10013[2] = var10003;
      var10013[1] = var10002;
      var10013[0] = var10001;
      b<"Å">(this, var10013, (long)Constants.cl<"c",49305>(), var6);
   }

   public void _B/* $VF was: 0B*/(Object[] var1) {
      2l var4 = (2l)var1[1];
      1H var7 = (1H)var1[3];
      long var5 = (Long)var1[5];
      2l var3 = (2l)var1[2];
      int var2 = (Integer)var1[4];
      class_238 var8 = (class_238)var1[0];
      var5 = a ^ var5;
      long var9 = (var5 ^ (long)Constants.cl<"c",49306>()) & (long)Constants.cl<"c",49307>();
      double var10001 = b<"à">(var8, (long)Constants.cl<"c",49308>(), var5);
      double var10002 = b<"à">(var8, (long)Constants.cl<"c",49309>(), var5);
      double var10003 = b<"à">(var8, (long)Constants.cl<"c",49310>(), var5);
      double var10004 = b<"à">(var8, (long)Constants.cl<"c",49311>(), var5);
      double var10005 = b<"à">(var8, (long)Constants.cl<"c",49312>(), var5);
      double var10006 = b<"à">(var8, (long)Constants.cl<"c",49313>(), var5);
      Object[] var10013 = new Object[]{null, null, null, null, null, null, null, null, null, null, var9};
      var10013[9] = var2;
      var10013[8] = var7;
      var10013[7] = var3;
      var10013[6] = var4;
      var10013[5] = var10006;
      var10013[4] = var10005;
      var10013[3] = var10004;
      var10013[2] = var10003;
      var10013[1] = var10002;
      var10013[0] = var10001;
      b<"Å">(this, var10013, (long)Constants.cl<"c",49314>(), var5);
   }

   public static boolean _/* $VF was: 7*/(Object[] param0) {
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
      // 004: checkcast java/lang/Double
      // 007: invokevirtual java/lang/Double.doubleValue ()D
      // 00a: dstore 1
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast java/lang/Double
      // 011: invokevirtual java/lang/Double.doubleValue ()D
      // 014: dstore 3
      // 015: dup
      // 016: bipush 5
      // 017: aaload
      // 018: checkcast java/lang/Double
      // 01b: invokevirtual java/lang/Double.doubleValue ()D
      // 01e: dstore 11
      // 020: dup
      // 021: bipush 4
      // 022: aaload
      // 023: checkcast java/lang/Double
      // 026: invokevirtual java/lang/Double.doubleValue ()D
      // 029: dstore 9
      // 02b: dup
      // 02c: bipush 6
      // 02e: aaload
      // 02f: checkcast java/lang/Long
      // 032: invokevirtual java/lang/Long.longValue ()J
      // 035: lstore 13
      // 037: dup
      // 038: bipush 3
      // 039: aaload
      // 03a: checkcast java/lang/Double
      // 03d: invokevirtual java/lang/Double.doubleValue ()D
      // 040: dstore 7
      // 042: dup
      // 043: bipush 2
      // 044: aaload
      // 045: checkcast java/lang/Double
      // 048: invokevirtual java/lang/Double.doubleValue ()D
      // 04b: dstore 5
      // 04d: pop
      // 04e: getstatic dev/krypton/9x.a J
      // 051: lload 13
      // 053: lxor
      // 054: lstore 13
      // 056: invokestatic dev/krypton/3h.1 ()[Ldev/krypton/0Z;
      // 059: astore 15
      // 05b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49315 ]
      // 05e: lload 13
      // 060: invokedynamic R (JJ)Z bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: aload 15
      // 067: ifnonnull 0e2
      // 06a: ifeq 0e1
      // 06d: goto 074
      // 070: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 073: athrow
      // 074: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49316 ]
      // 077: lload 13
      // 079: invokedynamic R (JJ)Z bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: aload 15
      // 080: ifnonnull 0e2
      // 083: goto 08a
      // 086: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 089: athrow
      // 08a: ifeq 0e1
      // 08d: goto 094
      // 090: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 093: athrow
      // 094: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49317 ]
      // 097: lload 13
      // 099: invokedynamic R (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49318 ]
      // 0a1: lload 13
      // 0a3: invokedynamic à (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: ifnull 0e1
      // 0ab: goto 0b2
      // 0ae: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b1: athrow
      // 0b2: dload 1
      // 0b3: dload 3
      // 0b4: dadd
      // 0b5: dload 5
      // 0b7: dadd
      // 0b8: dload 7
      // 0ba: dadd
      // 0bb: dload 9
      // 0bd: dadd
      // 0be: dload 11
      // 0c0: dadd
      // 0c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49319 ]
      // 0c4: lload 13
      // 0c6: invokedynamic ë (DJJ)Z bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: aload 15
      // 0cd: ifnonnull 0e2
      // 0d0: goto 0d7
      // 0d3: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d6: athrow
      // 0d7: ifne 0e3
      // 0da: goto 0e1
      // 0dd: invokestatic dev/krypton/9x.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0e0: athrow
      // 0e1: bipush 1
      // 0e2: ireturn
      // 0e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49320 ]
      // 0e6: lload 13
      // 0e8: invokedynamic R (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49321 ]
      // 0f0: lload 13
      // 0f2: invokedynamic à (Ljava/lang/Object;JJ)Lnet/minecraft/class_757; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49322 ]
      // 0fa: lload 13
      // 0fc: invokedynamic Å (Ljava/lang/Object;JJ)Lnet/minecraft/class_4184; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49323 ]
      // 104: lload 13
      // 106: invokedynamic Å (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: astore 16
      // 10d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49324 ]
      // 110: lload 13
      // 112: invokedynamic R (JJ)Lorg/joml/FrustumIntersection; bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: dload 1
      // 118: dload 7
      // 11a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49325 ]
      // 11d: lload 13
      // 11f: invokedynamic ë (DDJJ)D bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: aload 16
      // 126: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49326 ]
      // 129: lload 13
      // 12b: invokedynamic à (Ljava/lang/Object;JJ)D bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: dsub
      // 131: d2f
      // 132: dload 3
      // 133: dload 9
      // 135: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49327 ]
      // 138: lload 13
      // 13a: invokedynamic ë (DDJJ)D bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: aload 16
      // 141: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49328 ]
      // 144: lload 13
      // 146: invokedynamic à (Ljava/lang/Object;JJ)D bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: dsub
      // 14c: d2f
      // 14d: dload 5
      // 14f: dload 11
      // 151: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49329 ]
      // 154: lload 13
      // 156: invokedynamic ë (DDJJ)D bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: aload 16
      // 15d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49330 ]
      // 160: lload 13
      // 162: invokedynamic à (Ljava/lang/Object;JJ)D bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167: dsub
      // 168: d2f
      // 169: dload 1
      // 16a: dload 7
      // 16c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49331 ]
      // 16f: lload 13
      // 171: invokedynamic ë (DDJJ)D bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 176: aload 16
      // 178: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49332 ]
      // 17b: lload 13
      // 17d: invokedynamic à (Ljava/lang/Object;JJ)D bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: dsub
      // 183: d2f
      // 184: dload 3
      // 185: dload 9
      // 187: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49333 ]
      // 18a: lload 13
      // 18c: invokedynamic ë (DDJJ)D bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 191: aload 16
      // 193: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49334 ]
      // 196: lload 13
      // 198: invokedynamic à (Ljava/lang/Object;JJ)D bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19d: dsub
      // 19e: d2f
      // 19f: dload 5
      // 1a1: dload 11
      // 1a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49335 ]
      // 1a6: lload 13
      // 1a8: invokedynamic ë (DDJJ)D bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ad: aload 16
      // 1af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49336 ]
      // 1b2: lload 13
      // 1b4: invokedynamic à (Ljava/lang/Object;JJ)D bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b9: dsub
      // 1ba: d2f
      // 1bb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49337 ]
      // 1be: lload 13
      // 1c0: invokedynamic Å (Ljava/lang/Object;FFFFFFJJ)Z bsm=dev/krypton/9x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c5: ireturn
   }

   static {
      long var14 = a ^ 103335988062549L;
      a();
      if (9() == null) {
         3(new String[5]);
      }

      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var14 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var13 = var11.doFinal("&²þ]év\u0098ÆGÒÓ°ÎÖ\u0090\u0089ÕW8\u00059Ö9ù¾ q\u001cá\u0010¢³".getBytes("ISO-8859-1"));
      String var23 = a(var13).intern();
      int var10001 = -1;
      b = var23;
      e = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var14 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[12];
      int var3 = 0;
      String var4 = "Q±\b\u0096h\u0095]ª\u00882\u0007\\kÔ\u0080ïd· ETe2L\u0017p²a¹ù\u000fú wÚ=\u0090íO'M\u0094÷±myêÃª³\\IØ\u0094m,\u00827O\b\u009c6¤à\u0007{d®V_¹\u0093:beí_qÐ@";
      int var5 = "Q±\b\u0096h\u0095]ª\u00882\u0007\\kÔ\u0080ïd· ETe2L\u0017p²a¹ù\u000fú wÚ=\u0090íO'M\u0094÷±myêÃª³\\IØ\u0094m,\u00827O\b\u009c6¤à\u0007{d®V_¹\u0093:beí_qÐ@"
         .length();
      byte var2 = 0;

      label33:
      while (true) {
         var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var18 = var6;
         var10001 = var3++;
         long var25 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var28 = -1;

         while (true) {
            long var8 = var25;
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
            long var30 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var28) {
               case 0:
                  var18[var10001] = var30;
                  if (var2 >= var5) {
                     c = var6;
                     d = new Integer[12];
                     4 = new Matrix4f();
                     9k = new Matrix4f();
                     long var22 = 4423937452067762802L ^ var14;
                     6 = new Matrix4f();
                     b<"ç">(-1.0F, -5287397214555648178L, var14);
                     b<"ç">(-1.0F, -5287073951111411716L, var14);
                     b<"ç">(-1.0F, -5287216316651298076L, var14);
                     b<"ç">(-1.0F, -5285170699018109222L, var14);
                     8 = new FrustumIntersection();
                     99 = new Matrix4f();
                     9M = new Matrix4f();
                     9T = new Matrix4f();
                     7 = new Vector4f();
                     b<"ç">((boolean)a<"h">(8660, var22), -5288153847108583637L, var14);
                     return;
                  }
                  break;
               default:
                  var18[var10001] = var30;
                  if (var2 < var5) {
                     continue label33;
                  }

                  var4 = "þ\u0002©\u001dþK¤W$» |\u0096\u0014ñ¿";
                  var5 = "þ\u0002©\u001dþK¤W$» |\u0096\u0014ñ¿".length();
                  var2 = 0;
            }

            byte var21 = var2;
            var2 += 8;
            var7 = var4.substring(var21, var2).getBytes("ISO-8859-1");
            var18 = var6;
            var10001 = var3++;
            var25 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var28 = 0;
         }
      }
   }

   public static void _/* $VF was: 3*/(String[] var0) {
      97 = var0;
   }

   public static String[] _/* $VF was: 9*/() {
      return 97;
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
         if ((var5 = (int)Constants.ci<"c",5756>() & var0[var4]) < 192) {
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",49338>()) ^ (int)Constants.ci<"c",5757>();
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
                  Cipher.getInstance((String)Constants.cs<"c",30188>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",30189>()),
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
            throw new RuntimeException((String)Constants.cs<"c",30190>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",5758>()) << 24
            | (var10[5] & (int)Constants.ci<"c",5759>()) << 16
            | (var10[6] & (int)Constants.ci<"c",5760>()) << 8
            | var10[7] & (int)Constants.ci<"c",5761>();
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
            (String)Constants.cs<"c",30191>() + (String)Constants.cs<"c",30192>() + var1 + (String)Constants.cs<"c",30193>() + var2.toString(), var5
         );
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      } else {
         Object var5 = f[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 5;
               case 1 -> 58;
               case 2 -> 55;
               case 3 -> 21;
               case 4 -> 51;
               case 5 -> 31;
               case 6 -> 24;
               case 7 -> 34;
               case 8 -> 1;
               case 9 -> 0;
               case 10 -> 59;
               case 11 -> 40;
               case 12 -> 27;
               case 13 -> 39;
               case 14 -> 45;
               case 15 -> 25;
               case 16 -> 17;
               case 17 -> 33;
               case 18 -> 22;
               case 19 -> 20;
               case 20 -> 52;
               case 21 -> 4;
               case 22 -> 44;
               case 23 -> 14;
               case 24 -> 15;
               case 25 -> 2;
               case 26 -> 28;
               case 27 -> 18;
               case 28 -> 60;
               case 29 -> 3;
               case 30 -> 57;
               case 31 -> 35;
               case 32 -> 13;
               case 33 -> 46;
               case 34 -> 32;
               case 35 -> 53;
               case 36 -> 16;
               case 37 -> 61;
               case 38 -> 49;
               case 39 -> 38;
               case 40 -> 11;
               case 41 -> 9;
               case 42 -> 56;
               case 43 -> 7;
               case 44 -> 8;
               case 45 -> 23;
               case 46 -> 42;
               case 47 -> 50;
               case 48 -> 63;
               case 49 -> 48;
               case 50 -> 6;
               case 51 -> 47;
               case 52 -> 30;
               case 53 -> 54;
               case 54 -> 37;
               case 55 -> 12;
               case 56 -> 62;
               case 57 -> 36;
               case 58 -> 43;
               case 59 -> 26;
               case 60 -> 10;
               case 61 -> 41;
               case 62 -> 19;
               default -> 29;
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

            g[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      Object[] var10000 = f;
      f[0] = (String)Constants.cs<"c",30194>();
      var10000[1] = (String)Constants.cs<"c",30195>();
      var10000[2] = (String)Constants.cs<"c",30196>();
      var10000[3] = void.class;
      g[3] = (String)Constants.cs<"c",30197>();
      var10000[4] = (String)Constants.cs<"c",30198>();
      var10000[5] = (String)Constants.cs<"c",30199>();
      var10000[6] = (String)Constants.cs<"c",30200>();
      var10000[7] = (String)Constants.cs<"c",30201>();
      var10000[8] = (String)Constants.cs<"c",30202>();
      var10000[9] = (String)Constants.cs<"c",30203>();
      var10000[10] = (String)Constants.cs<"c",30204>();
      var10000[11] = boolean.class;
      g[11] = (String)Constants.cs<"c",30205>();
      var10000[12] = (String)Constants.cs<"c",30206>();
      var10000[13] = int.class;
      g[13] = (String)Constants.cs<"c",30207>();
      var10000[14] = (String)Constants.cs<"c",30208>();
      var10000[15] = double.class;
      g[15] = (String)Constants.cs<"c",30209>();
      var10000[16] = (String)Constants.cs<"c",30210>();
      var10000[17] = (String)Constants.cs<"c",30211>();
      var10000[18] = (String)Constants.cs<"c",30212>();
      var10000[19] = (String)Constants.cs<"c",30213>();
      var10000[20] = (String)Constants.cs<"c",30214>();
      var10000[21] = (String)Constants.cs<"c",30215>();
      var10000[22] = (String)Constants.cs<"c",30216>();
      var10000[23] = (String)Constants.cs<"c",30217>();
      var10000[24] = float.class;
      g[24] = (String)Constants.cs<"c",30218>();
      var10000[25] = (String)Constants.cs<"c",30219>();
      var10000[26] = (String)Constants.cs<"c",30220>();
      var10000[27] = (String)Constants.cs<"c",30221>();
      var10000[28] = (String)Constants.cs<"c",30222>();
      var10000[29] = (String)Constants.cs<"c",30223>();
      var10000[30] = (String)Constants.cs<"c",30224>();
      var10000[31] = (String)Constants.cs<"c",30225>();
      var10000[32] = (String)Constants.cs<"c",30226>();
      var10000[33] = (String)Constants.cs<"c",30227>();
      var10000[34] = (String)Constants.cs<"c",30228>();
      var10000[35] = (String)Constants.cs<"c",30229>();
      var10000[36] = (String)Constants.cs<"c",30230>();
      var10000[37] = (String)Constants.cs<"c",30231>();
      var10000[38] = (String)Constants.cs<"c",30232>();
      var10000[39] = (String)Constants.cs<"c",30233>();
      var10000[40] = (String)Constants.cs<"c",30234>();
      var10000[41] = (String)Constants.cs<"c",30235>();
      var10000[42] = (String)Constants.cs<"c",30236>();
      var10000[43] = (String)Constants.cs<"c",30237>();
      var10000[44] = (String)Constants.cs<"c",30238>();
      var10000[45] = (String)Constants.cs<"c",30239>();
      var10000[46] = (String)Constants.cs<"c",30240>();
      var10000[47] = (String)Constants.cs<"c",30241>();
      var10000[48] = (String)Constants.cs<"c",30242>();
      var10000[49] = (String)Constants.cs<"c",30243>();
      var10000[50] = (String)Constants.cs<"c",30244>();
      var10000[51] = (String)Constants.cs<"c",30245>();
      var10000[52] = (String)Constants.cs<"c",30246>();
      var10000[53] = (String)Constants.cs<"c",30247>();
      var10000[54] = (String)Constants.cs<"c",30248>();
      var10000[55] = (String)Constants.cs<"c",30249>();
      var10000[56] = (String)Constants.cs<"c",30250>();
      var10000[57] = (String)Constants.cs<"c",30251>();
      var10000[58] = (String)Constants.cs<"c",30252>();
      var10000[59] = (String)Constants.cs<"c",30253>();
      var10000[60] = (String)Constants.cs<"c",30254>();
      var10000[61] = (String)Constants.cs<"c",30255>();
      var10000[62] = (String)Constants.cs<"c",30256>();
      var10000[63] = (String)Constants.cs<"c",30257>();
      var10000[64] = (String)Constants.cs<"c",30258>();
      var10000[65] = (String)Constants.cs<"c",30259>();
      var10000[66] = (String)Constants.cs<"c",30260>();
      var10000[67] = (String)Constants.cs<"c",30261>();
      var10000[68] = (String)Constants.cs<"c",30262>();
      var10000[69] = (String)Constants.cs<"c",30263>();
      var10000[70] = (String)Constants.cs<"c",30264>();
      var10000[71] = (String)Constants.cs<"c",30265>();
      var10000[72] = (String)Constants.cs<"c",30266>();
      var10000[73] = (String)Constants.cs<"c",30267>();
      var10000[74] = (String)Constants.cs<"c",30268>();
      var10000[75] = (String)Constants.cs<"c",30269>();
      var10000[76] = (String)Constants.cs<"c",30270>();
      var10000[77] = (String)Constants.cs<"c",30271>();
      var10000[78] = (String)Constants.cs<"c",30272>();
      var10000[79] = (String)Constants.cs<"c",30273>();
      var10000[80] = (String)Constants.cs<"c",30274>();
      var10000[81] = (String)Constants.cs<"c",30275>();
      var10000[82] = (String)Constants.cs<"c",30276>();
      var10000[83] = (String)Constants.cs<"c",30277>();
      var10000[84] = (String)Constants.cs<"c",30278>();
      var10000[85] = (String)Constants.cs<"c",30279>();
      var10000[86] = (String)Constants.cs<"c",30280>();
      var10000[87] = (String)Constants.cs<"c",30281>();
      var10000[88] = (String)Constants.cs<"c",30282>();
      var10000[89] = (String)Constants.cs<"c",30283>();
      var10000[90] = (String)Constants.cs<"c",30284>();
      var10000[91] = (String)Constants.cs<"c",30285>();
      var10000[92] = (String)Constants.cs<"c",30286>();
      var10000[93] = (String)Constants.cs<"c",30287>();
      var10000[94] = (String)Constants.cs<"c",30288>();
      var10000[95] = (String)Constants.cs<"c",30289>();
      var10000[96] = (String)Constants.cs<"c",30290>();
      var10000[97] = (String)Constants.cs<"c",30291>();
      var10000[98] = (String)Constants.cs<"c",30292>();
      var10000[99] = (String)Constants.cs<"c",30293>();
      var10000[100] = (String)Constants.cs<"c",30294>();
      var10000[101] = (String)Constants.cs<"c",30295>();
      var10000[102] = (String)Constants.cs<"c",30296>();
      var10000[103] = (String)Constants.cs<"c",30297>();
      var10000[104] = (String)Constants.cs<"c",30298>();
      var10000[105] = (String)Constants.cs<"c",30299>();
      var10000[106] = (String)Constants.cs<"c",30300>();
      var10000[107] = (String)Constants.cs<"c",30301>();
      var10000[108] = (String)Constants.cs<"c",30302>();
      var10000[109] = (String)Constants.cs<"c",30303>();
      var10000[110] = (String)Constants.cs<"c",30304>();
      var10000[111] = (String)Constants.cs<"c",30305>();
      var10000[112] = (String)Constants.cs<"c",30306>();
      var10000[113] = (String)Constants.cs<"c",30307>();
      var10000[114] = (String)Constants.cs<"c",30308>();
      var10000[115] = (String)Constants.cs<"c",30309>();
      var10000[116] = (String)Constants.cs<"c",30310>();
      var10000[117] = (String)Constants.cs<"c",30311>();
      var10000[118] = (String)Constants.cs<"c",30312>();
      var10000[119] = (String)Constants.cs<"c",30313>();
      var10000[120] = (String)Constants.cs<"c",30314>();
      var10000[121] = (String)Constants.cs<"c",30315>();
      var10000[122] = (String)Constants.cs<"c",30316>();
      var10000[123] = (String)Constants.cs<"c",30317>();
      var10000[124] = (String)Constants.cs<"c",30318>();
      var10000[125] = (String)Constants.cs<"c",30319>();
      var10000[126] = (String)Constants.cs<"c",30320>();
      var10000[127] = (String)Constants.cs<"c",30321>();
      var10000[128] = (String)Constants.cs<"c",30322>();
      var10000[129] = (String)Constants.cs<"c",30323>();
      var10000[130] = (String)Constants.cs<"c",30324>();
      var10000[131] = (String)Constants.cs<"c",30325>();
      var10000[132] = (String)Constants.cs<"c",30326>();
      var10000[133] = (String)Constants.cs<"c",30327>();
      var10000[134] = (String)Constants.cs<"c",30328>();
      var10000[135] = (String)Constants.cs<"c",30329>();
      var10000[136] = (String)Constants.cs<"c",30330>();
      var10000[137] = (String)Constants.cs<"c",30331>();
      var10000[138] = (String)Constants.cs<"c",30332>();
      var10000[139] = (String)Constants.cs<"c",30333>();
      var10000[140] = (String)Constants.cs<"c",30334>();
      var10000[141] = (String)Constants.cs<"c",30335>();
      var10000[142] = (String)Constants.cs<"c",30336>();
      var10000[143] = (String)Constants.cs<"c",30337>();
      var10000[144] = (String)Constants.cs<"c",30338>();
      var10000[145] = (String)Constants.cs<"c",30339>();
      var10000[146] = (String)Constants.cs<"c",30340>();
      var10000[147] = (String)Constants.cs<"c",30341>();
      var10000[148] = (String)Constants.cs<"c",30342>();
      var10000[149] = (String)Constants.cs<"c",30343>();
      var10000[150] = (String)Constants.cs<"c",30344>();
      var10000[151] = (String)Constants.cs<"c",30345>();
      var10000[152] = (String)Constants.cs<"c",30346>();
      var10000[153] = (String)Constants.cs<"c",30347>();
      var10000[154] = (String)Constants.cs<"c",30348>();
      var10000[155] = (String)Constants.cs<"c",30349>();
      var10000[156] = (String)Constants.cs<"c",30350>();
      var10000[157] = (String)Constants.cs<"c",30351>();
      var10000[158] = (String)Constants.cs<"c",30352>();
      var10000[159] = (String)Constants.cs<"c",30353>();
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4]);
            f[var4] = var5;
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               f[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     f[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",30354>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",30355>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",49339>(), 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = g[var4];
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
               f[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",30356>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",49340>(), 0L);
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
                     f[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",30357>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",30358>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",30359>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",49341>(), 0L);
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
         if (var8 != 224 && var8 != 'U' && var8 != 'R' && var8 != 231) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 197) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 235) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 224) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'U') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'R') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",30360>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",30361>()))
            .append((String)Constants.cs<"c",30362>())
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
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
            (String)Constants.cs<"c",30363>() + (String)Constants.cs<"c",30364>() + var1 + (String)Constants.cs<"c",30365>() + var2.toString(), var5
         );
      }
   }
}
