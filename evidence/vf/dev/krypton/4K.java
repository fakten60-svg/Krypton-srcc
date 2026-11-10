package dev.krypton;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.textures.GpuTextureView;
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
import net.minecraft.class_12137;
import net.minecraft.class_243;
import net.minecraft.class_276;
import net.minecraft.class_3545;
import net.minecraft.class_4587;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;

public class 4k {
   private static final 4k 6;
   private static boolean 1;
   private final HashMap 7 = new HashMap();
   private final HashMap 3 = new HashMap();
   private GpuTextureView 77;
   private GpuTextureView 8;
   private 2l 4;
   private RenderPipeline 9;
   @Nullable
   private 9s 7X;
   @Nullable
   private GpuBuffer 0;
   @Nullable
   private GpuBuffer 5;
   private Matrix4f 2;
   private static final long a = dev.krypton.d.a(1214751247104404396L, -7186747662445840907L, MethodHandles.lookup().lookupClass()).a(59959937845191L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;
   private static final long f;
   private static final Object[] g = new Object[119];
   private static final String[] h = new String[119];

   private _k/* $VF was: 4k*/() {
   }

   public static 4k _/* $VF was: 9*/(Object[] param0) {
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
      // 0c: getstatic dev/krypton/4k.a J
      // 0f: lload 1
      // 10: lxor
      // 11: lstore 1
      // 12: invokestatic dev/krypton/9s.5 ()I
      // 15: istore 3
      // 16: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20599 ]
      // 19: lload 1
      // 1a: invokedynamic d (JJ)Z bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f: iload 3
      // 20: ifeq 46
      // 23: ifeq 45
      // 26: goto 2d
      // 29: invokestatic dev/krypton/4k.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 2c: athrow
      // 2d: new java/lang/IllegalStateException
      // 30: dup
      // 31: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2258 ]
      // 33: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20600 ]
      // 36: lload 1
      // 37: lxor
      // 38: invokedynamic b (IJ)Ljava/lang/String; bsm=dev/krypton/4k.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 40: athrow
      // 41: invokestatic dev/krypton/4k.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 44: athrow
      // 45: bipush 1
      // 46: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20601 ]
      // 49: lload 1
      // 4a: invokedynamic ó (ZJJ)V bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20602 ]
      // 52: lload 1
      // 53: invokedynamic d (JJ)Ldev/krypton/4k; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: areturn
   }

   private static void _/* $VF was: 0*/(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      class_243 var3 = b<"É">(
         b<"É">(b<"µ">(b<"d">((long)Constants.cl<"c",20603>(), var1), (long)Constants.cl<"c",20604>(), var1), (long)Constants.cl<"c",20605>(), var1),
         (long)Constants.cl<"c",20606>(),
         var1
      );
      b<"É">(
         b<"j">((long)Constants.cl<"c",20607>(), var1),
         (float)Constants.cf<"c",242>(),
         (float)(-b<"µ">(var3, (long)Constants.cl<"c",20608>(), var1)),
         (float)Constants.cf<"c",243>(),
         (long)Constants.cl<"c",20609>(),
         var1
      );
   }

   public 4k _/* $VF was: 7*/(Object[] var1) {
      long var4 = (Long)var1[0];
      var4 = a ^ var4;
      b<"Û">(this, (GpuTextureView)var1[1], (long)Constants.cl<"c",20610>(), var4);
      b<"Û">(this, (GpuTextureView)var1[2], (long)Constants.cl<"c",20611>(), var4);
      return this;
   }

   public 4k _/* $VF was: 1*/(Object[] var1) {
      long var3 = (Long)var1[0];
      class_276 var2 = (class_276)var1[1];
      var3 = a ^ var3;
      b<"Û">(this, b<"É">(var2, (long)Constants.cl<"c",20612>(), var3), (long)Constants.cl<"c",20613>(), var3);
      b<"Û">(this, b<"É">(var2, (long)Constants.cl<"c",20614>(), var3), (long)Constants.cl<"c",20615>(), var3);
      return this;
   }

   public 4k _/* $VF was: 0*/(Object[] var1) {
      long var3 = (Long)var1[1];
      var3 = a ^ var3;
      b<"Û">(this, (2l)var1[0], (long)Constants.cl<"c",20616>(), var3);
      return this;
   }

   public 4k _/* $VF was: 5*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      b<"Û">(this, (RenderPipeline)var1[1], (long)Constants.cl<"c",20617>(), var2);
      return this;
   }

   public 4k _b/* $VF was: 4b*/(Object[] var1) {
      long var3 = (Long)var1[2];
      var3 = a ^ var3;
      b<"Û">(this, (GpuBuffer)var1[0], (long)Constants.cl<"c",20618>(), var3);
      b<"Û">(this, (GpuBuffer)var1[1], (long)Constants.cl<"c",20619>(), var3);
      return this;
   }

   public 4k _g/* $VF was: 8g*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      b<"Û">(this, (9s)var1[1], (long)Constants.cl<"c",20620>(), var2);
      return this;
   }

   public 4k _/* $VF was: 6*/(Object[] var1) {
      Matrix4f var3 = (Matrix4f)var1[1];
      long var4 = (Long)var1[2];
      var4 = a ^ var4;
      long var6 = (var4 ^ (long)Constants.cl<"c",20621>()) & (long)Constants.cl<"c",20622>();
      b<"Û">(this, (9s)var1[0], (long)Constants.cl<"c",20623>(), var4);
      return b<"É">(this, new Object[]{var3, var6}, (long)Constants.cl<"c",20624>(), var4);
   }

   public 4k _/* $VF was: 8*/(Object[] var1) {
      class_4587 var3 = (class_4587)var1[2];
      long var4 = (Long)var1[1];
      var4 = a ^ var4;
      long var6 = (var4 ^ (long)Constants.cl<"c",20625>()) & (long)Constants.cl<"c",20626>();
      b<"Û">(this, (9s)var1[0], (long)Constants.cl<"c",20627>(), var4);
      return b<"É">(this, new Object[]{var3, var6}, (long)Constants.cl<"c",20628>(), var4);
   }

   public 4k _/* $VF was: 4*/(Object[] var1) {
      long var2 = (Long)var1[1];
      var2 = a ^ var2;
      b<"Û">(this, (Matrix4f)var1[0], (long)Constants.cl<"c",20629>(), var2);
      return this;
   }

   public 4k _/* $VF was: 2*/(Object[] var1) {
      long var3 = (Long)var1[1];
      var3 = a ^ var3;
      b<"Û">(
         this,
         b<"É">(b<"É">((class_4587)var1[0], (long)Constants.cl<"c",20630>(), var3), (long)Constants.cl<"c",20631>(), var3),
         (long)Constants.cl<"c",20632>(),
         var3
      );
      return this;
   }

   public 4k _/* $VF was: 3*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = (var2 ^ (long)Constants.cl<"c",20633>()) & (long)Constants.cl<"c",20634>();
      return b<"É">(
         this,
         new Object[]{b<"d">((long)Constants.cl<"c",20635>(), var2), b<"d">((long)Constants.cl<"c",20636>(), var2), var4},
         (long)Constants.cl<"c",20637>(),
         var2
      );
   }

   public 4k _4/* $VF was: 94*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      b<"É">(b<"µ">(this, (long)Constants.cl<"c",20638>(), var2), var1[1], var1[2], (long)Constants.cl<"c",20639>(), var2);
      return this;
   }

   public 4k _L/* $VF was: 4L*/(Object[] param1) {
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
      // 04: checkcast com/mojang/blaze3d/textures/GpuTextureView
      // 07: astore 3
      // 08: dup
      // 09: bipush 0
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 4
      // 13: dup
      // 14: bipush 1
      // 15: aaload
      // 16: checkcast java/lang/String
      // 19: astore 2
      // 1a: dup
      // 1b: bipush 3
      // 1c: aaload
      // 1d: checkcast net/minecraft/class_12137
      // 20: astore 6
      // 22: pop
      // 23: getstatic dev/krypton/4k.a J
      // 26: lload 4
      // 28: lxor
      // 29: lstore 4
      // 2b: invokestatic dev/krypton/9s.5 ()I
      // 2e: istore 7
      // 30: aload 2
      // 31: ifnull 7f
      // 34: aload 3
      // 35: ifnull 7f
      // 38: goto 3f
      // 3b: invokestatic dev/krypton/4k.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 3e: athrow
      // 3f: aload 6
      // 41: iload 7
      // 43: ifeq 7e
      // 46: goto 4d
      // 49: invokestatic dev/krypton/4k.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 4c: athrow
      // 4d: ifnull 7f
      // 50: goto 57
      // 53: invokestatic dev/krypton/4k.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 56: athrow
      // 57: aload 0
      // 58: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20640 ]
      // 5b: lload 4
      // 5d: invokedynamic µ (Ljava/lang/Object;JJ)Ljava/util/HashMap; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: aload 2
      // 63: new net/minecraft/class_3545
      // 66: dup
      // 67: aload 3
      // 68: aload 6
      // 6a: invokespecial net/minecraft/class_3545.<init> (Ljava/lang/Object;Ljava/lang/Object;)V
      // 6d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20641 ]
      // 70: lload 4
      // 72: invokedynamic É (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: goto 7e
      // 7a: invokestatic dev/krypton/4k.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 7d: athrow
      // 7e: pop
      // 7f: aload 0
      // 80: areturn
   }

   public void _/* $VF was: 4*/(Object[] param1) {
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
      // 00c: getstatic dev/krypton/4k.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20642 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20643 ]
      // 01b: land
      // 01c: lstore 4
      // 01e: dup2
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20644 ]
      // 022: lxor
      // 023: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20645 ]
      // 026: land
      // 027: lstore 6
      // 029: dup2
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20646 ]
      // 02d: lxor
      // 02e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20647 ]
      // 031: land
      // 032: lstore 8
      // 034: dup2
      // 035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20648 ]
      // 038: lxor
      // 039: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20649 ]
      // 03c: land
      // 03d: lstore 10
      // 03f: dup2
      // 040: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20650 ]
      // 043: lxor
      // 044: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20651 ]
      // 047: land
      // 048: lstore 12
      // 04a: dup2
      // 04b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20652 ]
      // 04e: lxor
      // 04f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20653 ]
      // 052: land
      // 053: lstore 14
      // 055: dup2
      // 056: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20654 ]
      // 059: lxor
      // 05a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20655 ]
      // 05d: land
      // 05e: lstore 16
      // 060: dup2
      // 061: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20656 ]
      // 064: lxor
      // 065: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20657 ]
      // 068: land
      // 069: lstore 18
      // 06b: dup2
      // 06c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20658 ]
      // 06f: lxor
      // 070: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20659 ]
      // 073: land
      // 074: lstore 20
      // 076: dup2
      // 077: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20660 ]
      // 07a: lxor
      // 07b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20661 ]
      // 07e: land
      // 07f: lstore 22
      // 081: pop2
      // 082: invokestatic dev/krypton/9s.1 ()I
      // 085: istore 24
      // 087: bipush 0
      // 088: istore 25
      // 08a: aload 0
      // 08b: iload 24
      // 08d: ifne 10d
      // 090: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20662 ]
      // 093: lload 2
      // 094: invokedynamic µ (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: ifnull 10c
      // 09c: goto 0a3
      // 09f: invokestatic dev/krypton/4k.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0a2: athrow
      // 0a3: aload 0
      // 0a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20663 ]
      // 0a7: lload 2
      // 0a8: lcmp
      // 0a9: iflt 10d
      // 0ac: iload 24
      // 0ae: ifne 10d
      // 0b1: goto 0b8
      // 0b4: invokestatic dev/krypton/4k.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0b7: athrow
      // 0b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20664 ]
      // 0bb: lload 2
      // 0bc: invokedynamic µ (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: lload 8
      // 0c3: bipush 1
      // 0c4: anewarray 4
      // 0c7: dup_x2
      // 0c8: dup_x2
      // 0c9: pop
      // 0ca: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0cd: bipush 0
      // 0ce: swap
      // 0cf: aastore
      // 0d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20665 ]
      // 0d3: lload 2
      // 0d4: invokedynamic É (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: ifeq 10c
      // 0dc: goto 0e3
      // 0df: invokestatic dev/krypton/4k.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0e2: athrow
      // 0e3: aload 0
      // 0e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20666 ]
      // 0e7: lload 2
      // 0e8: invokedynamic µ (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: lload 20
      // 0ef: bipush 1
      // 0f0: anewarray 4
      // 0f3: dup_x2
      // 0f4: dup_x2
      // 0f5: pop
      // 0f6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f9: bipush 0
      // 0fa: swap
      // 0fb: aastore
      // 0fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20667 ]
      // 0ff: lload 2
      // 100: invokedynamic É (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: goto 10c
      // 108: invokestatic dev/krypton/4k.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 10b: athrow
      // 10c: aload 0
      // 10d: iload 24
      // 10f: lload 2
      // 110: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20668 ]
      // 113: lcmp
      // 114: ifge 159
      // 117: ifne 157
      // 11a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20669 ]
      // 11d: lload 2
      // 11e: invokedynamic µ (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: ifnull 156
      // 126: goto 12d
      // 129: invokestatic dev/krypton/4k.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 12c: athrow
      // 12d: aload 0
      // 12e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20670 ]
      // 131: lload 2
      // 132: invokedynamic µ (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: lload 22
      // 139: bipush 1
      // 13a: anewarray 4
      // 13d: dup_x2
      // 13e: dup_x2
      // 13f: pop
      // 140: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 143: bipush 0
      // 144: swap
      // 145: aastore
      // 146: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20671 ]
      // 149: lload 2
      // 14a: invokedynamic É (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: goto 18f
      // 152: invokestatic dev/krypton/4k.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 155: athrow
      // 156: aload 0
      // 157: iload 24
      // 159: ifne 178
      // 15c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20672 ]
      // 15f: lload 2
      // 160: invokedynamic µ (Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/buffers/GpuBuffer; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: ifnonnull 177
      // 168: goto 16f
      // 16b: invokestatic dev/krypton/4k.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 16e: athrow
      // 16f: bipush 0
      // 170: goto 18f
      // 173: invokestatic dev/krypton/4k.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 176: athrow
      // 177: aload 0
      // 178: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20673 ]
      // 17b: lload 2
      // 17c: invokedynamic µ (Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/buffers/GpuBuffer; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20674 ]
      // 184: lload 2
      // 185: invokedynamic É (Ljava/lang/Object;JJ)J bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: getstatic dev/krypton/4k.f J
      // 18d: ldiv
      // 18e: l2i
      // 18f: istore 26
      // 191: iload 26
      // 193: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20675 ]
      // 196: lload 2
      // 197: lcmp
      // 198: iflt 1ac
      // 19b: iload 24
      // 19d: ifne 1ac
      // 1a0: ifgt 25e
      // 1a3: goto 1aa
      // 1a6: invokestatic dev/krypton/4k.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1a9: athrow
      // 1aa: iload 25
      // 1ac: iload 24
      // 1ae: ifne 254
      // 1b1: ifeq 1d5
      // 1b4: goto 1bb
      // 1b7: invokestatic dev/krypton/4k.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1ba: athrow
      // 1bb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20676 ]
      // 1be: lload 2
      // 1bf: invokedynamic j (JJ)Lorg/joml/Matrix4fStack; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20677 ]
      // 1c7: lload 2
      // 1c8: invokedynamic É (Ljava/lang/Object;JJ)Lorg/joml/Matrix4fStack; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cd: pop
      // 1ce: goto 1d5
      // 1d1: invokestatic dev/krypton/4k.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1d4: athrow
      // 1d5: aload 0
      // 1d6: aconst_null
      // 1d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20678 ]
      // 1da: lload 2
      // 1db: invokedynamic Û (Ljava/lang/Object;Lcom/mojang/blaze3d/textures/GpuTextureView;JJ)V bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e0: aload 0
      // 1e1: aconst_null
      // 1e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20679 ]
      // 1e5: lload 2
      // 1e6: invokedynamic Û (Ljava/lang/Object;Lcom/mojang/blaze3d/textures/GpuTextureView;JJ)V bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1eb: aload 0
      // 1ec: aconst_null
      // 1ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20680 ]
      // 1f0: lload 2
      // 1f1: invokedynamic Û (Ljava/lang/Object;Ldev/krypton/2l;JJ)V bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f6: aload 0
      // 1f7: aconst_null
      // 1f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20681 ]
      // 1fb: lload 2
      // 1fc: invokedynamic Û (Ljava/lang/Object;Lcom/mojang/blaze3d/pipeline/RenderPipeline;JJ)V bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 201: aload 0
      // 202: aconst_null
      // 203: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20682 ]
      // 206: lload 2
      // 207: invokedynamic Û (Ljava/lang/Object;Ldev/krypton/9s;JJ)V bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20c: aload 0
      // 20d: aconst_null
      // 20e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20683 ]
      // 211: lload 2
      // 212: invokedynamic Û (Ljava/lang/Object;Lcom/mojang/blaze3d/buffers/GpuBuffer;JJ)V bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 217: aload 0
      // 218: aconst_null
      // 219: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20684 ]
      // 21c: lload 2
      // 21d: invokedynamic Û (Ljava/lang/Object;Lcom/mojang/blaze3d/buffers/GpuBuffer;JJ)V bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 222: aload 0
      // 223: aconst_null
      // 224: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20685 ]
      // 227: lload 2
      // 228: invokedynamic Û (Ljava/lang/Object;Lorg/joml/Matrix4f;JJ)V bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22d: aload 0
      // 22e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20686 ]
      // 231: lload 2
      // 232: invokedynamic µ (Ljava/lang/Object;JJ)Ljava/util/HashMap; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 237: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20687 ]
      // 23a: lload 2
      // 23b: invokedynamic É (Ljava/lang/Object;JJ)V bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 240: aload 0
      // 241: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20688 ]
      // 244: lload 2
      // 245: invokedynamic µ (Ljava/lang/Object;JJ)Ljava/util/HashMap; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20689 ]
      // 24d: lload 2
      // 24e: invokedynamic É (Ljava/lang/Object;JJ)V bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 253: bipush 0
      // 254: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20690 ]
      // 257: lload 2
      // 258: invokedynamic ó (ZJJ)V bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25d: return
      // 25e: aload 0
      // 25f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20691 ]
      // 262: lload 2
      // 263: lcmp
      // 264: iflt 287
      // 267: iload 24
      // 269: ifne 287
      // 26c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20692 ]
      // 26f: lload 2
      // 270: invokedynamic µ (Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/pipeline/RenderPipeline; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 275: ifnull 293
      // 278: goto 27f
      // 27b: invokestatic dev/krypton/4k.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 27e: athrow
      // 27f: aload 0
      // 280: goto 287
      // 283: invokestatic dev/krypton/4k.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 286: athrow
      // 287: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20693 ]
      // 28a: lload 2
      // 28b: invokedynamic µ (Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/textures/GpuTextureView; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 290: ifnonnull 2ac
      // 293: new java/lang/IllegalStateException
      // 296: dup
      // 297: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2259 ]
      // 29a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20694 ]
      // 29d: lload 2
      // 29e: lxor
      // 29f: invokedynamic b (IJ)Ljava/lang/String; bsm=dev/krypton/4k.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a4: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 2a7: athrow
      // 2a8: invokestatic dev/krypton/4k.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 2ab: athrow
      // 2ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20695 ]
      // 2af: lload 2
      // 2b0: invokedynamic d (JJ)Z bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b5: iload 24
      // 2b7: ifne 307
      // 2ba: ifne 2ec
      // 2bd: goto 2c4
      // 2c0: invokestatic dev/krypton/4k.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 2c3: athrow
      // 2c4: aload 0
      // 2c5: lload 2
      // 2c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20696 ]
      // 2c9: lcmp
      // 2ca: ifge 30a
      // 2cd: iload 24
      // 2cf: ifne 30a
      // 2d2: goto 2d9
      // 2d5: invokestatic dev/krypton/4k.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 2d8: athrow
      // 2d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20697 ]
      // 2dc: lload 2
      // 2dd: invokedynamic µ (Ljava/lang/Object;JJ)Lorg/joml/Matrix4f; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e2: ifnull 309
      // 2e5: goto 2ec
      // 2e8: invokestatic dev/krypton/4k.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 2eb: athrow
      // 2ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20698 ]
      // 2ef: lload 2
      // 2f0: invokedynamic j (JJ)Lorg/joml/Matrix4fStack; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20699 ]
      // 2f8: lload 2
      // 2f9: invokedynamic É (Ljava/lang/Object;JJ)Lorg/joml/Matrix4fStack; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fe: pop
      // 2ff: bipush 1
      // 300: goto 307
      // 303: invokestatic dev/krypton/4k.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 306: athrow
      // 307: istore 25
      // 309: aload 0
      // 30a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20700 ]
      // 30d: lload 2
      // 30e: invokedynamic µ (Ljava/lang/Object;JJ)Lorg/joml/Matrix4f; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 313: iload 24
      // 315: ifne 345
      // 318: ifnull 346
      // 31b: goto 322
      // 31e: invokestatic dev/krypton/4k.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 321: athrow
      // 322: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20701 ]
      // 325: lload 2
      // 326: invokedynamic j (JJ)Lorg/joml/Matrix4fStack; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32b: aload 0
      // 32c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20702 ]
      // 32f: lload 2
      // 330: invokedynamic µ (Ljava/lang/Object;JJ)Lorg/joml/Matrix4f; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 335: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20703 ]
      // 338: lload 2
      // 339: invokedynamic É (Ljava/lang/Object;Ljava/lang/Object;JJ)Lorg/joml/Matrix4f; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33e: goto 345
      // 341: invokestatic dev/krypton/4k.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 344: athrow
      // 345: pop
      // 346: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20704 ]
      // 349: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20705 ]
      // 34c: lload 2
      // 34d: lcmp
      // 34e: ifle 35c
      // 351: lload 2
      // 352: invokedynamic d (JJ)Z bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 357: ifeq 379
      // 35a: lload 10
      // 35c: bipush 1
      // 35d: anewarray 4
      // 360: dup_x2
      // 361: dup_x2
      // 362: pop
      // 363: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 366: bipush 0
      // 367: swap
      // 368: aastore
      // 369: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20706 ]
      // 36c: lload 2
      // 36d: invokedynamic j (Ljava/lang/Object;JJ)V bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 372: goto 379
      // 375: invokestatic dev/krypton/4k.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 378: athrow
      // 379: aload 0
      // 37a: iload 24
      // 37c: ifne 3bc
      // 37f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20707 ]
      // 382: lload 2
      // 383: invokedynamic µ (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 388: ifnull 3bb
      // 38b: goto 392
      // 38e: invokestatic dev/krypton/4k.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 391: athrow
      // 392: aload 0
      // 393: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20708 ]
      // 396: lload 2
      // 397: invokedynamic µ (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39c: lload 4
      // 39e: bipush 1
      // 39f: anewarray 4
      // 3a2: dup_x2
      // 3a3: dup_x2
      // 3a4: pop
      // 3a5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3a8: bipush 0
      // 3a9: swap
      // 3aa: aastore
      // 3ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20709 ]
      // 3ae: lload 2
      // 3af: invokedynamic É (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/buffers/GpuBuffer; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b4: goto 3c5
      // 3b7: invokestatic dev/krypton/4k.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 3ba: athrow
      // 3bb: aload 0
      // 3bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20710 ]
      // 3bf: lload 2
      // 3c0: invokedynamic µ (Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/buffers/GpuBuffer; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c5: astore 27
      // 3c7: aload 0
      // 3c8: iload 24
      // 3ca: ifne 40a
      // 3cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20711 ]
      // 3d0: lload 2
      // 3d1: invokedynamic µ (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d6: ifnull 409
      // 3d9: goto 3e0
      // 3dc: invokestatic dev/krypton/4k.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 3df: athrow
      // 3e0: aload 0
      // 3e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20712 ]
      // 3e4: lload 2
      // 3e5: invokedynamic µ (Ljava/lang/Object;JJ)Ldev/krypton/9s; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ea: lload 12
      // 3ec: bipush 1
      // 3ed: anewarray 4
      // 3f0: dup_x2
      // 3f1: dup_x2
      // 3f2: pop
      // 3f3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3f6: bipush 0
      // 3f7: swap
      // 3f8: aastore
      // 3f9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20713 ]
      // 3fc: lload 2
      // 3fd: invokedynamic É (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/buffers/GpuBuffer; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 402: goto 413
      // 405: invokestatic dev/krypton/4k.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 408: athrow
      // 409: aload 0
      // 40a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20714 ]
      // 40d: lload 2
      // 40e: invokedynamic µ (Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/buffers/GpuBuffer; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 413: astore 28
      // 415: aload 0
      // 416: iload 24
      // 418: ifne 43f
      // 41b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20715 ]
      // 41e: lload 2
      // 41f: invokedynamic µ (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 424: ifnonnull 43e
      // 427: goto 42e
      // 42a: invokestatic dev/krypton/4k.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 42d: athrow
      // 42e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20716 ]
      // 431: lload 2
      // 432: invokedynamic j (JJ)Ljava/util/OptionalInt; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 437: goto 469
      // 43a: invokestatic dev/krypton/4k.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 43d: athrow
      // 43e: aload 0
      // 43f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20717 ]
      // 442: lload 2
      // 443: invokedynamic µ (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 448: lload 14
      // 44a: bipush 1
      // 44b: anewarray 4
      // 44e: dup_x2
      // 44f: dup_x2
      // 450: pop
      // 451: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 454: bipush 0
      // 455: swap
      // 456: aastore
      // 457: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20718 ]
      // 45a: lload 2
      // 45b: invokedynamic É (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 460: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20719 ]
      // 463: lload 2
      // 464: invokedynamic j (IJJ)Ljava/util/OptionalInt; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 469: astore 29
      // 46b: lload 16
      // 46d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20720 ]
      // 470: lload 2
      // 471: invokedynamic d (JJ)Lorg/joml/Matrix4f; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 476: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20721 ]
      // 479: lload 2
      // 47a: invokedynamic j (JJ)Lorg/joml/Matrix4fStack; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47f: bipush 3
      // 480: anewarray 4
      // 483: dup_x1
      // 484: swap
      // 485: bipush 2
      // 486: swap
      // 487: aastore
      // 488: dup_x1
      // 489: swap
      // 48a: bipush 1
      // 48b: swap
      // 48c: aastore
      // 48d: dup_x2
      // 48e: dup_x2
      // 48f: pop
      // 490: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 493: bipush 0
      // 494: swap
      // 495: aastore
      // 496: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20722 ]
      // 499: lload 2
      // 49a: invokedynamic j (Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/buffers/GpuBufferSlice; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49f: astore 30
      // 4a1: aload 0
      // 4a2: lload 2
      // 4a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20723 ]
      // 4a6: lcmp
      // 4a7: ifgt 4ca
      // 4aa: iload 24
      // 4ac: ifne 4ca
      // 4af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20724 ]
      // 4b2: lload 2
      // 4b3: invokedynamic µ (Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/textures/GpuTextureView; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b8: ifnull 527
      // 4bb: goto 4c2
      // 4be: invokestatic dev/krypton/4k.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 4c1: athrow
      // 4c2: aload 0
      // 4c3: goto 4ca
      // 4c6: invokestatic dev/krypton/4k.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 4c9: athrow
      // 4ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20725 ]
      // 4cd: lload 2
      // 4ce: invokedynamic µ (Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/pipeline/RenderPipeline; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20726 ]
      // 4d6: lload 2
      // 4d7: invokedynamic É (Ljava/lang/Object;JJ)Z bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4dc: ifeq 527
      // 4df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20727 ]
      // 4e2: lload 2
      // 4e3: invokedynamic j (JJ)Lcom/mojang/blaze3d/systems/GpuDevice; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20728 ]
      // 4eb: lload 2
      // 4ec: invokedynamic É (Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/systems/CommandEncoder; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f1: lload 6
      // 4f3: invokedynamic get (J)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, dev/krypton/4k.8 (J)Ljava/lang/String;, ()Ljava/lang/String; ]
      // 4f8: aload 0
      // 4f9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20729 ]
      // 4fc: lload 2
      // 4fd: invokedynamic µ (Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/textures/GpuTextureView; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 502: aload 29
      // 504: aload 0
      // 505: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20730 ]
      // 508: lload 2
      // 509: invokedynamic µ (Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/textures/GpuTextureView; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20731 ]
      // 511: lload 2
      // 512: invokedynamic j (JJ)Ljava/util/OptionalDouble; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 517: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20732 ]
      // 51a: lload 2
      // 51b: invokedynamic É (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/systems/RenderPass; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 520: goto 555
      // 523: invokestatic dev/krypton/4k.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 526: athrow
      // 527: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20733 ]
      // 52a: lload 2
      // 52b: invokedynamic j (JJ)Lcom/mojang/blaze3d/systems/GpuDevice; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 530: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20734 ]
      // 533: lload 2
      // 534: invokedynamic É (Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/systems/CommandEncoder; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 539: lload 6
      // 53b: invokedynamic get (J)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, dev/krypton/4k.8 (J)Ljava/lang/String;, ()Ljava/lang/String; ]
      // 540: aload 0
      // 541: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20735 ]
      // 544: lload 2
      // 545: invokedynamic µ (Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/textures/GpuTextureView; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54a: aload 29
      // 54c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20736 ]
      // 54f: lload 2
      // 550: invokedynamic É (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/systems/RenderPass; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 555: astore 31
      // 557: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20737 ]
      // 55a: lload 2
      // 55b: lcmp
      // 55c: iflt 610
      // 55f: iload 24
      // 561: ifne 620
      // 564: aload 31
      // 566: aload 0
      // 567: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20738 ]
      // 56a: lload 2
      // 56b: invokedynamic µ (Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/pipeline/RenderPipeline; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 570: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20739 ]
      // 573: lload 2
      // 574: invokedynamic É (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 579: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20740 ]
      // 57c: aload 31
      // 57e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2260 ]
      // 581: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20741 ]
      // 584: lload 2
      // 585: lxor
      // 586: invokedynamic b (IJ)Ljava/lang/String; bsm=dev/krypton/4k.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58b: aload 30
      // 58d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20742 ]
      // 590: lload 2
      // 591: invokedynamic É (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 596: lload 2
      // 597: lcmp
      // 598: ifle 656
      // 59b: aload 0
      // 59c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20743 ]
      // 59f: lload 2
      // 5a0: invokedynamic µ (Ljava/lang/Object;JJ)Ljava/util/HashMap; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a5: aload 31
      // 5a7: dup
      // 5a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20744 ]
      // 5ab: lload 2
      // 5ac: invokedynamic j (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b1: pop
      // 5b2: invokedynamic accept (Lcom/mojang/blaze3d/systems/RenderPass;)Ljava/util/function/BiConsumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)V, com/mojang/blaze3d/systems/RenderPass.setUniform (Ljava/lang/String;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V, (Ljava/lang/String;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V ]
      // 5b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20745 ]
      // 5ba: lload 2
      // 5bb: invokedynamic É (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c0: aload 0
      // 5c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20746 ]
      // 5c4: lload 2
      // 5c5: invokedynamic µ (Ljava/lang/Object;JJ)Ljava/util/HashMap; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ca: aload 31
      // 5cc: lload 18
      // 5ce: invokedynamic accept (Lcom/mojang/blaze3d/systems/RenderPass;J)Ljava/util/function/BiConsumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)V, dev/krypton/4k.9 (Lcom/mojang/blaze3d/systems/RenderPass;JLjava/lang/String;Lnet/minecraft/class_3545;)V, (Ljava/lang/String;Lnet/minecraft/class_3545;)V ]
      // 5d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20747 ]
      // 5d6: lload 2
      // 5d7: invokedynamic É (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5dc: aload 31
      // 5de: bipush 0
      // 5df: aload 27
      // 5e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20748 ]
      // 5e4: lload 2
      // 5e5: invokedynamic É (Ljava/lang/Object;ILjava/lang/Object;JJ)V bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ea: aload 31
      // 5ec: aload 28
      // 5ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20749 ]
      // 5f1: lload 2
      // 5f2: invokedynamic d (JJ)Lcom/mojang/blaze3d/vertex/VertexFormat$class_5595; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20750 ]
      // 5fa: lload 2
      // 5fb: invokedynamic É (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 600: aload 31
      // 602: bipush 0
      // 603: bipush 0
      // 604: iload 26
      // 606: bipush 1
      // 607: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20751 ]
      // 60a: lload 2
      // 60b: invokedynamic É (Ljava/lang/Object;IIIIJJ)V bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 610: aload 31
      // 612: ifnull 656
      // 615: aload 31
      // 617: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20752 ]
      // 61a: lload 2
      // 61b: invokedynamic É (Ljava/lang/Object;JJ)V bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 620: goto 656
      // 623: astore 32
      // 625: iload 24
      // 627: ifne 641
      // 62a: aload 31
      // 62c: ifnull 653
      // 62f: goto 636
      // 632: invokestatic dev/krypton/4k.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 635: athrow
      // 636: aload 31
      // 638: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20753 ]
      // 63b: lload 2
      // 63c: invokedynamic É (Ljava/lang/Object;JJ)V bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 641: goto 653
      // 644: astore 33
      // 646: aload 32
      // 648: aload 33
      // 64a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20754 ]
      // 64d: lload 2
      // 64e: invokedynamic É (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 653: aload 32
      // 655: athrow
      // 656: iload 25
      // 658: iload 24
      // 65a: ifne 700
      // 65d: ifeq 681
      // 660: goto 667
      // 663: invokestatic dev/krypton/4k.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 666: athrow
      // 667: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20755 ]
      // 66a: lload 2
      // 66b: invokedynamic j (JJ)Lorg/joml/Matrix4fStack; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 670: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20756 ]
      // 673: lload 2
      // 674: invokedynamic É (Ljava/lang/Object;JJ)Lorg/joml/Matrix4fStack; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 679: pop
      // 67a: goto 681
      // 67d: invokestatic dev/krypton/4k.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 680: athrow
      // 681: aload 0
      // 682: aconst_null
      // 683: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20757 ]
      // 686: lload 2
      // 687: invokedynamic Û (Ljava/lang/Object;Lcom/mojang/blaze3d/textures/GpuTextureView;JJ)V bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68c: aload 0
      // 68d: aconst_null
      // 68e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20758 ]
      // 691: lload 2
      // 692: invokedynamic Û (Ljava/lang/Object;Lcom/mojang/blaze3d/textures/GpuTextureView;JJ)V bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 697: aload 0
      // 698: aconst_null
      // 699: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20759 ]
      // 69c: lload 2
      // 69d: invokedynamic Û (Ljava/lang/Object;Ldev/krypton/2l;JJ)V bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a2: aload 0
      // 6a3: aconst_null
      // 6a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20760 ]
      // 6a7: lload 2
      // 6a8: invokedynamic Û (Ljava/lang/Object;Lcom/mojang/blaze3d/pipeline/RenderPipeline;JJ)V bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6ad: aload 0
      // 6ae: aconst_null
      // 6af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20761 ]
      // 6b2: lload 2
      // 6b3: invokedynamic Û (Ljava/lang/Object;Ldev/krypton/9s;JJ)V bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b8: aload 0
      // 6b9: aconst_null
      // 6ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20762 ]
      // 6bd: lload 2
      // 6be: invokedynamic Û (Ljava/lang/Object;Lcom/mojang/blaze3d/buffers/GpuBuffer;JJ)V bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c3: aload 0
      // 6c4: aconst_null
      // 6c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20763 ]
      // 6c8: lload 2
      // 6c9: invokedynamic Û (Ljava/lang/Object;Lcom/mojang/blaze3d/buffers/GpuBuffer;JJ)V bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6ce: aload 0
      // 6cf: aconst_null
      // 6d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20764 ]
      // 6d3: lload 2
      // 6d4: invokedynamic Û (Ljava/lang/Object;Lorg/joml/Matrix4f;JJ)V bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d9: aload 0
      // 6da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20765 ]
      // 6dd: lload 2
      // 6de: invokedynamic µ (Ljava/lang/Object;JJ)Ljava/util/HashMap; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20766 ]
      // 6e6: lload 2
      // 6e7: invokedynamic É (Ljava/lang/Object;JJ)V bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6ec: aload 0
      // 6ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20767 ]
      // 6f0: lload 2
      // 6f1: invokedynamic µ (Ljava/lang/Object;JJ)Ljava/util/HashMap; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20768 ]
      // 6f9: lload 2
      // 6fa: invokedynamic É (Ljava/lang/Object;JJ)V bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6ff: bipush 0
      // 700: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20769 ]
      // 703: lload 2
      // 704: invokedynamic ó (ZJJ)V bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 709: goto 7d0
      // 70c: astore 34
      // 70e: lload 2
      // 70f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20770 ]
      // 712: lcmp
      // 713: ifge 71b
      // 716: iload 24
      // 718: ifne 7cd
      // 71b: iload 25
      // 71d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20771 ]
      // 720: lload 2
      // 721: lcmp
      // 722: iflt 7c4
      // 725: ifeq 742
      // 728: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20772 ]
      // 72b: lload 2
      // 72c: invokedynamic j (JJ)Lorg/joml/Matrix4fStack; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 731: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20773 ]
      // 734: lload 2
      // 735: invokedynamic É (Ljava/lang/Object;JJ)Lorg/joml/Matrix4fStack; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73a: pop
      // 73b: goto 742
      // 73e: invokestatic dev/krypton/4k.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 741: athrow
      // 742: aload 0
      // 743: aconst_null
      // 744: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20774 ]
      // 747: lload 2
      // 748: invokedynamic Û (Ljava/lang/Object;Lcom/mojang/blaze3d/textures/GpuTextureView;JJ)V bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74d: aload 0
      // 74e: aconst_null
      // 74f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20775 ]
      // 752: lload 2
      // 753: invokedynamic Û (Ljava/lang/Object;Lcom/mojang/blaze3d/textures/GpuTextureView;JJ)V bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 758: aload 0
      // 759: aconst_null
      // 75a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20776 ]
      // 75d: lload 2
      // 75e: invokedynamic Û (Ljava/lang/Object;Ldev/krypton/2l;JJ)V bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 763: aload 0
      // 764: aconst_null
      // 765: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20777 ]
      // 768: lload 2
      // 769: invokedynamic Û (Ljava/lang/Object;Lcom/mojang/blaze3d/pipeline/RenderPipeline;JJ)V bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76e: aload 0
      // 76f: aconst_null
      // 770: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20778 ]
      // 773: lload 2
      // 774: invokedynamic Û (Ljava/lang/Object;Ldev/krypton/9s;JJ)V bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 779: aload 0
      // 77a: aconst_null
      // 77b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20779 ]
      // 77e: lload 2
      // 77f: invokedynamic Û (Ljava/lang/Object;Lcom/mojang/blaze3d/buffers/GpuBuffer;JJ)V bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 784: aload 0
      // 785: aconst_null
      // 786: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20780 ]
      // 789: lload 2
      // 78a: invokedynamic Û (Ljava/lang/Object;Lcom/mojang/blaze3d/buffers/GpuBuffer;JJ)V bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78f: aload 0
      // 790: aconst_null
      // 791: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20781 ]
      // 794: lload 2
      // 795: invokedynamic Û (Ljava/lang/Object;Lorg/joml/Matrix4f;JJ)V bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79a: aload 0
      // 79b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20782 ]
      // 79e: lload 2
      // 79f: invokedynamic µ (Ljava/lang/Object;JJ)Ljava/util/HashMap; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20783 ]
      // 7a7: lload 2
      // 7a8: invokedynamic É (Ljava/lang/Object;JJ)V bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7ad: aload 0
      // 7ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20784 ]
      // 7b1: lload 2
      // 7b2: invokedynamic µ (Ljava/lang/Object;JJ)Ljava/util/HashMap; bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20785 ]
      // 7ba: lload 2
      // 7bb: invokedynamic É (Ljava/lang/Object;JJ)V bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c0: getstatic dev/krypton/4k.e J
      // 7c3: l2i
      // 7c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20786 ]
      // 7c7: lload 2
      // 7c8: invokedynamic ó (ZJJ)V bsm=dev/krypton/4k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7cd: aload 34
      // 7cf: athrow
      // 7d0: iload 24
      // 7d2: lload 2
      // 7d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20787 ]
      // 7d6: lcmp
      // 7d7: ifgt 7de
      // 7da: ifeq 7eb
      // 7dd: bipush 5
      // 7de: anewarray 295
      // 7e1: invokestatic dev/krypton/0Z.7 ([Ljava/lang/String;)V
      // 7e4: goto 7eb
      // 7e7: invokestatic dev/krypton/4k.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 7ea: athrow
      // 7eb: return
   }

   private static void _/* $VF was: 9*/(RenderPass var0, long var1, String var3, class_3545 var4) {
      var1 = a ^ var1;
      b<"É">(
         var0,
         var3,
         (GpuTextureView)b<"É">(var4, (long)Constants.cl<"c",20788>(), var1),
         (class_12137)b<"É">(var4, (long)Constants.cl<"c",20789>(), var1),
         (long)Constants.cl<"c",20790>(),
         var1
      );
   }

   private static String _/* $VF was: 8*/(long var0) {
      var0 = a ^ var0;
      return a<"b">((int)Constants.ci<"c",2261>(), (long)Constants.cl<"c",20791>() ^ var0);
   }

   static {
      a();
      long var10 = a ^ 94635440839687L;
      Cipher var12;
      Cipher var10000 = var12 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var10 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var13 = 1; var13 < 8; var13++) {
         var10003[var13] = (byte)(var10 << var13 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var19 = new String[4];
      int var17 = 0;
      String var16 = "Û\u001f§Øv\t\u0000§\rE\\yÞ\u008d\u0080i:\f\u0013ðã5²jñkî;Ð}\u0098È]G$\f\u001bL\u0098j¬\u009c¶ÄÎÃV?\u001cô±\u000f\u009c\u0080!phKöfæÀÓ\u0017À!UÚQðÐVFb\u0012\u0014´\u000fêU@·\u007fpz7\u008f\u0004q\u007fÙ¨\u0013Ý\u000b\u0011Í\u001cÈ;#0-âpJ<¯b\u009a\u0017¯9ÈB7ËØ3á\u008c:}~Ìv)ãþ¦â½\u0088O\u008eÙ\u008a4DR/6×p.";
      int var18 = "Û\u001f§Øv\t\u0000§\rE\\yÞ\u008d\u0080i:\f\u0013ðã5²jñkî;Ð}\u0098È]G$\f\u001bL\u0098j¬\u009c¶ÄÎÃV?\u001cô±\u000f\u009c\u0080!phKöfæÀÓ\u0017À!UÚQðÐVFb\u0012\u0014´\u000fêU@·\u007fpz7\u008f\u0004q\u007fÙ¨\u0013Ý\u000b\u0011Í\u001cÈ;#0-âpJ<¯b\u009a\u0017¯9ÈB7ËØ3á\u008c:}~Ìv)ãþ¦â½\u0088O\u008eÙ\u008a4DR/6×p."
         .length();
      char var15 = 'P';
      int var22 = -1;

      label49:
      while (true) {
         String var23 = var16.substring(++var22, var22 + var15);
         byte var10001 = -1;

         while (true) {
            byte[] var20 = var12.doFinal(var23.getBytes("ISO-8859-1"));
            String var33 = a(var20).intern();
            switch (var10001) {
               case 0:
                  var19[var17++] = var33;
                  if ((var22 += var15) >= var18) {
                     b = var19;
                     c = new String[4];
                     Cipher var5;
                     var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var10 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var6 = 1; var6 < 8; var6++) {
                        var10003[var6] = (byte)(var10 << var6 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var7 = 318019720743186184L;
                     byte[] var9 = var5.doFinal(
                        new byte[]{
                           (byte)(var7 >>> 56),
                           (byte)(var7 >>> 48),
                           (byte)(var7 >>> 40),
                           (byte)(var7 >>> 32),
                           (byte)(var7 >>> 24),
                           (byte)(var7 >>> 16),
                           (byte)(var7 >>> 8),
                           (byte)var7
                        }
                     );
                     long var37 = (var9[0] & 255L) << 56
                        | (var9[1] & 255L) << 48
                        | (var9[2] & 255L) << 40
                        | (var9[3] & 255L) << 32
                        | (var9[4] & 255L) << 24
                        | (var9[5] & 255L) << 16
                        | (var9[6] & 255L) << 8
                        | var9[7] & 255L;
                     var10001 = -1;
                     e = var37;
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var10 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var10 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = -1786159401739460195L;
                     byte[] var4 = var0.doFinal(
                        new byte[]{
                           (byte)(var2 >>> 56),
                           (byte)(var2 >>> 48),
                           (byte)(var2 >>> 40),
                           (byte)(var2 >>> 32),
                           (byte)(var2 >>> 24),
                           (byte)(var2 >>> 16),
                           (byte)(var2 >>> 8),
                           (byte)var2
                        }
                     );
                     long var39 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     var10001 = -1;
                     f = var39;
                     6 = new 4k();
                     return;
                  }

                  var15 = var16.charAt(var22);
                  break;
               default:
                  var19[var17++] = var33;
                  if ((var22 += var15) < var18) {
                     var15 = var16.charAt(var22);
                     continue label49;
                  }

                  var16 = "a8\\\bë¸\u0084\u0015\b\u009d}`\t/\u0081Õ/âÌÓ&[MEì\u0014Ä³SnRú\u0018Z-Û3`\u0089tp\u008d\u008b²ÆÁ±U/gÅ\u001d²T2\u0010k";
                  var18 = "a8\\\bë¸\u0084\u0015\b\u009d}`\t/\u0081Õ/âÌÓ&[MEì\u0014Ä³SnRú\u0018Z-Û3`\u0089tp\u008d\u008b²ÆÁ±U/gÅ\u001d²T2\u0010k".length();
                  var15 = ' ';
                  var22 = -1;
            }

            var23 = var16.substring(++var22, var22 + var15);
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
         if ((var5 = (int)Constants.ci<"c",2262>() & var0[var4]) < 192) {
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
      int var5 = var0 ^ (int)(var1 & (long)Constants.cl<"c",20792>()) ^ (int)Constants.ci<"c",2263>();
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])d.get(var3);
            if (var4 == null) {
               var4 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",11796>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",11797>()),
                  new IvParameterSpec(new byte[8])
               };
               d.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException((String)Constants.cs<"c",11798>(), var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = b[var5].getBytes((String)Constants.cs<"c",11799>());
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
            (String)Constants.cs<"c",11800>() + (String)Constants.cs<"c",11801>() + var1 + (String)Constants.cs<"c",11802>() + var2.toString(), var5
         );
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (h[var4] != null) {
         return var4;
      } else {
         Object var5 = g[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 47;
               case 1 -> 42;
               case 2 -> 27;
               case 3 -> 17;
               case 4 -> 5;
               case 5 -> 55;
               case 6 -> 1;
               case 7 -> 15;
               case 8 -> 57;
               case 9 -> 19;
               case 10 -> 12;
               case 11 -> 10;
               case 12 -> 56;
               case 13 -> 0;
               case 14 -> 14;
               case 15 -> 3;
               case 16 -> 36;
               case 17 -> 26;
               case 18 -> 31;
               case 19 -> 40;
               case 20 -> 59;
               case 21 -> 23;
               case 22 -> 2;
               case 23 -> 18;
               case 24 -> 25;
               case 25 -> 4;
               case 26 -> 6;
               case 27 -> 61;
               case 28 -> 16;
               case 29 -> 8;
               case 30 -> 21;
               case 31 -> 13;
               case 32 -> 38;
               case 33 -> 49;
               case 34 -> 37;
               case 35 -> 7;
               case 36 -> 44;
               case 37 -> 58;
               case 38 -> 63;
               case 39 -> 43;
               case 40 -> 41;
               case 41 -> 30;
               case 42 -> 34;
               case 43 -> 22;
               case 44 -> 11;
               case 45 -> 39;
               case 46 -> 50;
               case 47 -> 60;
               case 48 -> 29;
               case 49 -> 53;
               case 50 -> 9;
               case 51 -> 51;
               case 52 -> 52;
               case 53 -> 35;
               case 54 -> 46;
               case 55 -> 62;
               case 56 -> 45;
               case 57 -> 54;
               case 58 -> 20;
               case 59 -> 28;
               case 60 -> 33;
               case 61 -> 32;
               case 62 -> 48;
               default -> 24;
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

            h[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      Object[] var10000 = g;
      g[0] = (String)Constants.cs<"c",11803>();
      var10000[1] = (String)Constants.cs<"c",11804>();
      var10000[2] = (String)Constants.cs<"c",11805>();
      var10000[3] = (String)Constants.cs<"c",11806>();
      var10000[4] = (String)Constants.cs<"c",11807>();
      var10000[5] = (String)Constants.cs<"c",11808>();
      var10000[6] = (String)Constants.cs<"c",11809>();
      var10000[7] = (String)Constants.cs<"c",11810>();
      var10000[8] = boolean.class;
      h[8] = (String)Constants.cs<"c",11811>();
      var10000[9] = (String)Constants.cs<"c",11812>();
      var10000[10] = (String)Constants.cs<"c",11813>();
      var10000[11] = (String)Constants.cs<"c",11814>();
      var10000[12] = (String)Constants.cs<"c",11815>();
      var10000[13] = void.class;
      h[13] = (String)Constants.cs<"c",11816>();
      var10000[14] = (String)Constants.cs<"c",11817>();
      var10000[15] = (String)Constants.cs<"c",11818>();
      var10000[16] = (String)Constants.cs<"c",11819>();
      var10000[17] = (String)Constants.cs<"c",11820>();
      var10000[18] = (String)Constants.cs<"c",11821>();
      var10000[19] = (String)Constants.cs<"c",11822>();
      var10000[20] = (String)Constants.cs<"c",11823>();
      var10000[21] = (String)Constants.cs<"c",11824>();
      var10000[22] = (String)Constants.cs<"c",11825>();
      var10000[23] = (String)Constants.cs<"c",11826>();
      var10000[24] = (String)Constants.cs<"c",11827>();
      var10000[25] = (String)Constants.cs<"c",11828>();
      var10000[26] = (String)Constants.cs<"c",11829>();
      var10000[27] = (String)Constants.cs<"c",11830>();
      var10000[28] = double.class;
      h[28] = (String)Constants.cs<"c",11831>();
      var10000[29] = float.class;
      h[29] = (String)Constants.cs<"c",11832>();
      var10000[30] = (String)Constants.cs<"c",11833>();
      var10000[31] = int.class;
      h[31] = (String)Constants.cs<"c",11834>();
      var10000[32] = (String)Constants.cs<"c",11835>();
      var10000[33] = (String)Constants.cs<"c",11836>();
      var10000[34] = (String)Constants.cs<"c",11837>();
      var10000[35] = (String)Constants.cs<"c",11838>();
      var10000[36] = (String)Constants.cs<"c",11839>();
      var10000[37] = (String)Constants.cs<"c",11840>();
      var10000[38] = long.class;
      h[38] = (String)Constants.cs<"c",11841>();
      var10000[39] = (String)Constants.cs<"c",11842>();
      var10000[40] = (String)Constants.cs<"c",11843>();
      var10000[41] = (String)Constants.cs<"c",11844>();
      var10000[42] = (String)Constants.cs<"c",11845>();
      var10000[43] = (String)Constants.cs<"c",11846>();
      var10000[44] = (String)Constants.cs<"c",11847>();
      var10000[45] = (String)Constants.cs<"c",11848>();
      var10000[46] = (String)Constants.cs<"c",11849>();
      var10000[47] = (String)Constants.cs<"c",11850>();
      var10000[48] = (String)Constants.cs<"c",11851>();
      var10000[49] = (String)Constants.cs<"c",11852>();
      var10000[50] = (String)Constants.cs<"c",11853>();
      var10000[51] = (String)Constants.cs<"c",11854>();
      var10000[52] = (String)Constants.cs<"c",11855>();
      var10000[53] = (String)Constants.cs<"c",11856>();
      var10000[54] = (String)Constants.cs<"c",11857>();
      var10000[55] = (String)Constants.cs<"c",11858>();
      var10000[56] = (String)Constants.cs<"c",11859>();
      var10000[57] = (String)Constants.cs<"c",11860>();
      var10000[58] = (String)Constants.cs<"c",11861>();
      var10000[59] = (String)Constants.cs<"c",11862>();
      var10000[60] = (String)Constants.cs<"c",11863>();
      var10000[61] = (String)Constants.cs<"c",11864>();
      var10000[62] = (String)Constants.cs<"c",11865>();
      var10000[63] = (String)Constants.cs<"c",11866>();
      var10000[64] = (String)Constants.cs<"c",11867>();
      var10000[65] = (String)Constants.cs<"c",11868>();
      var10000[66] = (String)Constants.cs<"c",11869>();
      var10000[67] = (String)Constants.cs<"c",11870>();
      var10000[68] = (String)Constants.cs<"c",11871>();
      var10000[69] = (String)Constants.cs<"c",11872>();
      var10000[70] = (String)Constants.cs<"c",11873>();
      var10000[71] = (String)Constants.cs<"c",11874>();
      var10000[72] = (String)Constants.cs<"c",11875>();
      var10000[73] = (String)Constants.cs<"c",11876>();
      var10000[74] = (String)Constants.cs<"c",11877>();
      var10000[75] = (String)Constants.cs<"c",11878>();
      var10000[76] = (String)Constants.cs<"c",11879>();
      var10000[77] = (String)Constants.cs<"c",11880>();
      var10000[78] = (String)Constants.cs<"c",11881>();
      var10000[79] = (String)Constants.cs<"c",11882>();
      var10000[80] = (String)Constants.cs<"c",11883>();
      var10000[81] = (String)Constants.cs<"c",11884>();
      var10000[82] = (String)Constants.cs<"c",11885>();
      var10000[83] = (String)Constants.cs<"c",11886>();
      var10000[84] = (String)Constants.cs<"c",11887>();
      var10000[85] = (String)Constants.cs<"c",11888>();
      var10000[86] = (String)Constants.cs<"c",11889>();
      var10000[87] = (String)Constants.cs<"c",11890>();
      var10000[88] = (String)Constants.cs<"c",11891>();
      var10000[89] = (String)Constants.cs<"c",11892>();
      var10000[90] = (String)Constants.cs<"c",11893>();
      var10000[91] = (String)Constants.cs<"c",11894>();
      var10000[92] = (String)Constants.cs<"c",11895>();
      var10000[93] = (String)Constants.cs<"c",11896>();
      var10000[94] = (String)Constants.cs<"c",11897>();
      var10000[95] = (String)Constants.cs<"c",11898>();
      var10000[96] = (String)Constants.cs<"c",11899>();
      var10000[97] = (String)Constants.cs<"c",11900>();
      var10000[98] = (String)Constants.cs<"c",11901>();
      var10000[99] = (String)Constants.cs<"c",11902>();
      var10000[100] = (String)Constants.cs<"c",11903>();
      var10000[101] = (String)Constants.cs<"c",11904>();
      var10000[102] = (String)Constants.cs<"c",11905>();
      var10000[103] = (String)Constants.cs<"c",11906>();
      var10000[104] = (String)Constants.cs<"c",11907>();
      var10000[105] = (String)Constants.cs<"c",11908>();
      var10000[106] = (String)Constants.cs<"c",11909>();
      var10000[107] = (String)Constants.cs<"c",11910>();
      var10000[108] = (String)Constants.cs<"c",11911>();
      var10000[109] = (String)Constants.cs<"c",11912>();
      var10000[110] = (String)Constants.cs<"c",11913>();
      var10000[111] = (String)Constants.cs<"c",11914>();
      var10000[112] = (String)Constants.cs<"c",11915>();
      var10000[113] = (String)Constants.cs<"c",11916>();
      var10000[114] = (String)Constants.cs<"c",11917>();
      var10000[115] = (String)Constants.cs<"c",11918>();
      var10000[116] = (String)Constants.cs<"c",11919>();
      var10000[117] = (String)Constants.cs<"c",11920>();
      var10000[118] = (String)Constants.cs<"c",11921>();
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4]);
            g[var4] = var5;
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = h[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               g[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     g[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",11922>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",11923>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",20793>(), 0L);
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = h[var4];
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
               g[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",11924>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",20794>(), 0L);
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
                     g[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",11925>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",11926>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",11927>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",20795>(), 0L);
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
         if (var8 != 181 && var8 != 219 && var8 != 'd' && var8 != 243) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 201) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'j') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 181) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 219) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'd') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",11928>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",11929>()))
            .append((String)Constants.cs<"c",11930>())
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
            (String)Constants.cs<"c",11931>() + (String)Constants.cs<"c",11932>() + var1 + (String)Constants.cs<"c",11933>() + var2.toString(), var5
         );
      }
   }
}
