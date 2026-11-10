package dev.krypton;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.textures.GpuTexture;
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
import org.slf4j.Logger;

public class 9p {
   private static final Logger 4;
   private static final int 3;
   private static final GpuTexture[] 8;
   private static final GpuTextureView[] 63;
   private static int 9;
   private static int 6;
   private static int 6B;
   private static int 2;
   private static int 6K;
   private static int 5;
   private static long 6Z;
   private static long 6Y;
   private static long 6T;
   private static GpuTextureView 7;
   private static GpuTextureView 1;
   private static GpuTexture 0;
   private static String 6t;
   private static final long a = dev.krypton.d.a(-7574134970163709614L, 2459311017733875856L, MethodHandles.lookup().lookupClass()).a(104468892936012L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;
   private static final long[] h;
   private static final Long[] i;
   private static final Map j;
   private static final Object[] k = new Object[146];
   private static final String[] l = new String[146];

   private _p/* $VF was: 9p*/() {
   }

   public static void _/* $VF was: 4*/(Object[] var0) {
   }

   public static void _/* $VF was: 5*/(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      d<"e">(d<"F">((long)Constants.cl<"c",48091>(), var1) + 1L, (long)Constants.cl<"c",48092>(), var1);
   }

   public static boolean _/* $VF was: 7*/(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",48093>()) & (long)Constants.cl<"c",48094>();
      return d<"d">(d<"F">((long)Constants.cl<"c",48095>(), var1), var3, (long)Constants.cl<"c",48096>(), var1);
   }

   public static void _/* $VF was: 9*/(Object[] var0) {
      byte var3 = (Boolean)var0[1];
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      long var4 = (var1 ^ (long)Constants.cl<"c",48097>()) & (long)Constants.cl<"c",48098>();
      long var6 = (var1 ^ (long)Constants.cl<"c",48099>()) & (long)Constants.cl<"c",48100>();
      long var8 = (var1 ^ (long)Constants.cl<"c",48101>()) & (long)Constants.cl<"c",48102>();
      long var10 = (var1 ^ (long)Constants.cl<"c",48103>()) & (long)Constants.cl<"c",48104>();
      boolean var12 = 7H.5();

      int var10000;
      label34: {
         try {
            var10000 = d<"j">(new Object[]{var10}, (long)Constants.cl<"c",48105>(), var1);
            if (var12) {
               break label34;
            }

            if (var10000 == 0) {
               return;
            }
         } catch (RuntimeException var14) {
            throw a(var14);
         }

         var10000 = var3;
      }

      label28: {
         try {
            if (var12) {
               break label28;
            }

            if (var10000 == 0) {
               return;
            }
         } catch (RuntimeException var13) {
            throw a(var13);
         }

         d<"e">(c<"p">((int)Constants.ci<"c",5655>(), (long)Constants.cl<"c",48106>() ^ var1), (long)Constants.cl<"c",48107>(), var1);
         var10000 = d<"Þ">(
            (1p)d<"d">(d<"F">((long)Constants.cl<"c",48108>(), var1), new Object[]{var8}, (long)Constants.cl<"c",48109>(), var1),
            (long)Constants.cl<"c",48110>(),
            var1
         );
      }

      Object[] var10004 = new Object[]{
         null, null, d<"d">(d<"F">((long)Constants.cl<"c",48111>(), var1), new Object[]{var6}, (long)Constants.cl<"c",48112>(), var1)
      };
      var10004[1] = var4;
      var10004[0] = var10000;
      d<"j">(var10004, (long)Constants.cl<"c",48113>(), var1);
   }

   public static GpuTextureView _/* $VF was: 5*/(Object[] param0) {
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
      // 0c: getstatic dev/krypton/9p.a J
      // 0f: lload 1
      // 10: lxor
      // 11: lstore 1
      // 12: lload 1
      // 13: dup2
      // 14: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48114 ]
      // 17: lxor
      // 18: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48115 ]
      // 1b: land
      // 1c: lstore 3
      // 1d: dup2
      // 1e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48116 ]
      // 21: lxor
      // 22: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48117 ]
      // 25: land
      // 26: lstore 5
      // 28: dup2
      // 29: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48118 ]
      // 2c: lxor
      // 2d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48119 ]
      // 30: land
      // 31: lstore 7
      // 33: dup2
      // 34: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48120 ]
      // 37: lxor
      // 38: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48121 ]
      // 3b: land
      // 3c: lstore 9
      // 3e: pop2
      // 3f: invokestatic dev/krypton/7H.5 ()Z
      // 42: istore 11
      // 44: lload 9
      // 46: bipush 1
      // 47: anewarray 4
      // 4a: dup_x2
      // 4b: dup_x2
      // 4c: pop
      // 4d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 50: bipush 0
      // 51: swap
      // 52: aastore
      // 53: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48122 ]
      // 56: lload 1
      // 57: invokedynamic j (Ljava/lang/Object;JJ)Z bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: iload 11
      // 5e: ifne 9f
      // 61: ifeq ec
      // 64: goto 6b
      // 67: invokestatic dev/krypton/9p.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 6a: athrow
      // 6b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48123 ]
      // 6e: lload 1
      // 6f: invokedynamic F (JJ)Ldev/krypton/4e; bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74: lload 7
      // 76: bipush 1
      // 77: anewarray 4
      // 7a: dup_x2
      // 7b: dup_x2
      // 7c: pop
      // 7d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 80: bipush 0
      // 81: swap
      // 82: aastore
      // 83: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48124 ]
      // 86: lload 1
      // 87: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Enum; bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: checkcast dev/krypton/1p
      // 8f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48125 ]
      // 92: lload 1
      // 93: invokedynamic Þ (Ljava/lang/Object;JJ)I bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 98: goto 9f
      // 9b: invokestatic dev/krypton/9p.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 9e: athrow
      // 9f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48126 ]
      // a2: lload 1
      // a3: invokedynamic F (JJ)Ldev/krypton/4X; bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a8: lload 5
      // aa: bipush 1
      // ab: anewarray 4
      // ae: dup_x2
      // af: dup_x2
      // b0: pop
      // b1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // b4: bipush 0
      // b5: swap
      // b6: aastore
      // b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48127 ]
      // ba: lload 1
      // bb: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c0: lload 3
      // c1: dup2_x1
      // c2: pop2
      // c3: bipush 3
      // c4: anewarray 4
      // c7: dup_x1
      // c8: swap
      // c9: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // cc: bipush 2
      // cd: swap
      // ce: aastore
      // cf: dup_x2
      // d0: dup_x2
      // d1: pop
      // d2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // d5: bipush 1
      // d6: swap
      // d7: aastore
      // d8: dup_x1
      // d9: swap
      // da: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // dd: bipush 0
      // de: swap
      // df: aastore
      // e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48128 ]
      // e3: lload 1
      // e4: invokedynamic j (Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/textures/GpuTextureView; bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e9: goto ed
      // ec: aconst_null
      // ed: areturn
   }

   public static GpuTextureView _/* $VF was: 9*/(Object[] var0) {
      float var1 = (Float)var0[2];
      long var3 = (Long)var0[0];
      int var2 = (Integer)var0[1];
      var3 = a ^ var3;
      long var5 = (var3 ^ (long)Constants.cl<"c",48129>()) & (long)Constants.cl<"c",48130>();
      long var7 = (var3 ^ (long)Constants.cl<"c",48131>()) & (long)Constants.cl<"c",48132>();
      boolean var9 = 7H.6();

      int var10000;
      label22: {
         try {
            var10000 = d<"j">(new Object[]{var7}, (long)Constants.cl<"c",48133>(), var3);
            if (!var9) {
               break label22;
            }

            if (var10000 == 0) {
               return null;
            }
         } catch (RuntimeException var10) {
            throw a(var10);
         }

         var10000 = var2;
      }

      Object[] var10004 = new Object[]{null, null, var1};
      var10004[1] = var5;
      var10004[0] = var10000;
      return d<"j">(var10004, (long)Constants.cl<"c",48134>(), var3);
   }

   public static class_12137 _/* $VF was: 8*/(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      return d<"d">(
         d<"j">((long)Constants.cl<"c",48135>(), var1),
         d<"F">((long)Constants.cl<"c",48136>(), var1),
         d<"F">((long)Constants.cl<"c",48137>(), var1),
         d<"F">((long)Constants.cl<"c",48138>(), var1),
         d<"F">((long)Constants.cl<"c",48139>(), var1),
         false,
         (long)Constants.cl<"c",48140>(),
         var1
      );
   }

   public static GpuTextureView _/* $VF was: 6*/(Object[] param0) {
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
      // 0c: getstatic dev/krypton/9p.a J
      // 0f: lload 1
      // 10: lxor
      // 11: lstore 1
      // 12: lload 1
      // 13: dup2
      // 14: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48141 ]
      // 17: lxor
      // 18: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48142 ]
      // 1b: land
      // 1c: lstore 3
      // 1d: pop2
      // 1e: invokestatic dev/krypton/7H.6 ()Z
      // 21: istore 5
      // 23: lload 3
      // 24: bipush 1
      // 25: anewarray 4
      // 28: dup_x2
      // 29: dup_x2
      // 2a: pop
      // 2b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2e: bipush 0
      // 2f: swap
      // 30: aastore
      // 31: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48143 ]
      // 34: lload 1
      // 35: invokedynamic j (Ljava/lang/Object;JJ)Z bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: iload 5
      // 3c: ifeq 62
      // 3f: ifne 4f
      // 42: goto 49
      // 45: invokestatic dev/krypton/9p.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 48: athrow
      // 49: aconst_null
      // 4a: areturn
      // 4b: invokestatic dev/krypton/9p.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 4e: athrow
      // 4f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48144 ]
      // 52: lload 1
      // 53: invokedynamic F (JJ)J bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48145 ]
      // 5b: lload 1
      // 5c: invokedynamic F (JJ)J bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: lcmp
      // 62: ifne 75
      // 65: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48146 ]
      // 68: lload 1
      // 69: invokedynamic F (JJ)Lcom/mojang/blaze3d/textures/GpuTextureView; bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: goto 76
      // 71: invokestatic dev/krypton/9p.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 74: athrow
      // 75: aconst_null
      // 76: areturn
   }

   public static boolean _/* $VF was: 3*/(Object[] param0) {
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
      // 0c: getstatic dev/krypton/9p.a J
      // 0f: lload 1
      // 10: lxor
      // 11: lstore 1
      // 12: lload 1
      // 13: dup2
      // 14: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48147 ]
      // 17: lxor
      // 18: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48148 ]
      // 1b: land
      // 1c: lstore 3
      // 1d: pop2
      // 1e: invokestatic dev/krypton/7H.5 ()Z
      // 21: istore 5
      // 23: lload 3
      // 24: bipush 1
      // 25: anewarray 4
      // 28: dup_x2
      // 29: dup_x2
      // 2a: pop
      // 2b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2e: bipush 0
      // 2f: swap
      // 30: aastore
      // 31: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48149 ]
      // 34: lload 1
      // 35: invokedynamic j (Ljava/lang/Object;JJ)Z bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: iload 5
      // 3c: ifne 63
      // 3f: ifeq 81
      // 42: goto 49
      // 45: invokestatic dev/krypton/9p.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 48: athrow
      // 49: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48150 ]
      // 4c: lload 1
      // 4d: invokedynamic F (JJ)J bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48151 ]
      // 55: lload 1
      // 56: invokedynamic F (JJ)J bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: lcmp
      // 5c: goto 63
      // 5f: invokestatic dev/krypton/9p.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 62: athrow
      // 63: ifne 81
      // 66: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48152 ]
      // 69: lload 1
      // 6a: invokedynamic F (JJ)Lcom/mojang/blaze3d/textures/GpuTextureView; bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: ifnull 81
      // 72: goto 79
      // 75: invokestatic dev/krypton/9p.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 78: athrow
      // 79: bipush 1
      // 7a: goto 82
      // 7d: invokestatic dev/krypton/9p.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 80: athrow
      // 81: bipush 0
      // 82: ireturn
   }

   public static GpuTextureView _/* $VF was: 3*/(Object[] param0) {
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
      // 0c: getstatic dev/krypton/9p.a J
      // 0f: lload 1
      // 10: lxor
      // 11: lstore 1
      // 12: invokestatic dev/krypton/7H.5 ()Z
      // 15: istore 3
      // 16: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48153 ]
      // 19: lload 1
      // 1a: invokedynamic F (JJ)Lcom/mojang/blaze3d/textures/GpuTextureView; bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f: iload 3
      // 20: ifne c8
      // 23: ifnonnull bf
      // 26: goto 2d
      // 29: invokestatic dev/krypton/9p.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 2c: athrow
      // 2d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48154 ]
      // 30: lload 1
      // 31: invokedynamic j (JJ)Lcom/mojang/blaze3d/systems/GpuDevice; bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5656 ]
      // 39: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48155 ]
      // 3c: lload 1
      // 3d: lxor
      // 3e: invokedynamic o (IJ)Ljava/lang/String; bsm=dev/krypton/9p.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5657 ]
      // 46: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48156 ]
      // 49: lload 1
      // 4a: lxor
      // 4b: invokedynamic z (IJ)I bsm=dev/krypton/9p.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48157 ]
      // 53: lload 1
      // 54: invokedynamic F (JJ)Lcom/mojang/blaze3d/textures/TextureFormat; bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: bipush 1
      // 5a: bipush 1
      // 5b: bipush 1
      // 5c: bipush 1
      // 5d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48158 ]
      // 60: lload 1
      // 61: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;ILjava/lang/Object;IIIIJJ)Lcom/mojang/blaze3d/textures/GpuTexture; bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48159 ]
      // 69: lload 1
      // 6a: invokedynamic e (Lcom/mojang/blaze3d/textures/GpuTexture;JJ)V bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48160 ]
      // 72: lload 1
      // 73: invokedynamic j (JJ)Lcom/mojang/blaze3d/systems/GpuDevice; bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48161 ]
      // 7b: lload 1
      // 7c: invokedynamic d (Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/systems/CommandEncoder; bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48162 ]
      // 84: lload 1
      // 85: invokedynamic F (JJ)Lcom/mojang/blaze3d/textures/GpuTexture; bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: bipush 0
      // 8b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48163 ]
      // 8e: lload 1
      // 8f: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;IJJ)V bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48164 ]
      // 97: lload 1
      // 98: invokedynamic j (JJ)Lcom/mojang/blaze3d/systems/GpuDevice; bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48165 ]
      // a0: lload 1
      // a1: invokedynamic F (JJ)Lcom/mojang/blaze3d/textures/GpuTexture; bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48166 ]
      // a9: lload 1
      // aa: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/textures/GpuTextureView; bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48167 ]
      // b2: lload 1
      // b3: invokedynamic e (Lcom/mojang/blaze3d/textures/GpuTextureView;JJ)V bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b8: goto bf
      // bb: invokestatic dev/krypton/9p.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // be: athrow
      // bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48168 ]
      // c2: lload 1
      // c3: invokedynamic F (JJ)Lcom/mojang/blaze3d/textures/GpuTextureView; bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c8: areturn
   }

   private static void _/* $VF was: 3*/(Object[] param0) {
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
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 2
      // 00b: dup
      // 00c: bipush 2
      // 00d: aaload
      // 00e: checkcast java/lang/Integer
      // 011: invokevirtual java/lang/Integer.intValue ()I
      // 014: istore 1
      // 015: dup
      // 016: bipush 1
      // 017: aaload
      // 018: checkcast java/lang/Long
      // 01b: invokevirtual java/lang/Long.longValue ()J
      // 01e: lstore 3
      // 01f: pop
      // 020: getstatic dev/krypton/9p.a J
      // 023: lload 3
      // 024: lxor
      // 025: lstore 3
      // 026: lload 3
      // 027: dup2
      // 028: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48169 ]
      // 02b: lxor
      // 02c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48170 ]
      // 02f: land
      // 030: lstore 5
      // 032: pop2
      // 033: invokestatic dev/krypton/7H.6 ()Z
      // 036: istore 7
      // 038: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48171 ]
      // 03b: lload 3
      // 03c: invokedynamic F (JJ)[Lcom/mojang/blaze3d/textures/GpuTexture; bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: bipush 0
      // 042: aaload
      // 043: ifnull 09b
      // 046: iload 2
      // 047: iload 7
      // 049: ifeq 0c6
      // 04c: goto 053
      // 04f: invokestatic dev/krypton/9p.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 052: athrow
      // 053: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48172 ]
      // 056: lload 3
      // 057: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48173 ]
      // 05a: lload 3
      // 05b: lcmp
      // 05c: ifle 0c0
      // 05f: invokedynamic F (JJ)I bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: if_icmpne 09b
      // 067: goto 06e
      // 06a: invokestatic dev/krypton/9p.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 06d: athrow
      // 06e: iload 1
      // 06f: iload 7
      // 071: ifeq 0c6
      // 074: goto 07b
      // 077: invokestatic dev/krypton/9p.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 07a: athrow
      // 07b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48174 ]
      // 07e: lload 3
      // 07f: lload 3
      // 080: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48175 ]
      // 083: lcmp
      // 084: ifgt 0c0
      // 087: invokedynamic F (JJ)I bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: if_icmpne 09b
      // 08f: goto 096
      // 092: invokestatic dev/krypton/9p.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 095: athrow
      // 096: return
      // 097: invokestatic dev/krypton/9p.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 09a: athrow
      // 09b: iload 2
      // 09c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48176 ]
      // 09f: lload 3
      // 0a0: invokedynamic e (IJJ)V bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5658 ]
      // 0a8: iload 1
      // 0a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48177 ]
      // 0ac: lload 3
      // 0ad: invokedynamic e (IJJ)V bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48178 ]
      // 0b5: lload 3
      // 0b6: lxor
      // 0b7: invokedynamic z (IJ)I bsm=dev/krypton/9p.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48179 ]
      // 0bf: lload 3
      // 0c0: invokedynamic e (IJJ)V bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: bipush 0
      // 0c6: istore 8
      // 0c8: iload 8
      // 0ca: bipush 5
      // 0cb: if_icmpge 148
      // 0ce: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48180 ]
      // 0d1: lload 3
      // 0d2: invokedynamic F (JJ)I bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48181 ]
      // 0da: lload 3
      // 0db: lcmp
      // 0dc: iflt 0f0
      // 0df: bipush 1
      // 0e0: iadd
      // 0e1: iload 7
      // 0e3: ifeq 20b
      // 0e6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48182 ]
      // 0e9: lload 3
      // 0ea: invokedynamic e (IJJ)V bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: bipush 1
      // 0f0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48183 ]
      // 0f3: lload 3
      // 0f4: lcmp
      // 0f5: iflt 135
      // 0f8: iload 7
      // 0fa: ifeq 135
      // 0fd: goto 104
      // 100: invokestatic dev/krypton/9p.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 103: athrow
      // 104: iload 2
      // 105: iload 8
      // 107: bipush 1
      // 108: iadd
      // 109: ishr
      // 10a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48184 ]
      // 10d: lload 3
      // 10e: invokedynamic j (IIJJ)I bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: bipush 1
      // 114: if_icmpeq 148
      // 117: goto 11e
      // 11a: invokestatic dev/krypton/9p.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 11d: athrow
      // 11e: bipush 1
      // 11f: iload 1
      // 120: iload 8
      // 122: bipush 1
      // 123: iadd
      // 124: ishr
      // 125: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48185 ]
      // 128: lload 3
      // 129: invokedynamic j (IIJJ)I bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: goto 135
      // 131: invokestatic dev/krypton/9p.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 134: athrow
      // 135: bipush 1
      // 136: if_icmpne 140
      // 139: goto 148
      // 13c: invokestatic dev/krypton/9p.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 13f: athrow
      // 140: iinc 8 1
      // 143: iload 7
      // 145: ifne 0c8
      // 148: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48186 ]
      // 14b: lload 3
      // 14c: lcmp
      // 14d: iflt 0ef
      // 150: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48187 ]
      // 153: lload 3
      // 154: invokedynamic F (JJ)[Lcom/mojang/blaze3d/textures/GpuTexture; bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: bipush 0
      // 15a: aaload
      // 15b: ifnull 1e3
      // 15e: iload 2
      // 15f: iload 7
      // 161: ifeq 20b
      // 164: goto 16b
      // 167: invokestatic dev/krypton/9p.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 16a: athrow
      // 16b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48188 ]
      // 16e: lload 3
      // 16f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48189 ]
      // 172: lload 3
      // 173: lcmp
      // 174: ifle 1fd
      // 177: invokedynamic F (JJ)I bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: if_icmpgt 1e3
      // 17f: goto 186
      // 182: invokestatic dev/krypton/9p.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 185: athrow
      // 186: iload 1
      // 187: iload 7
      // 189: ifeq 20b
      // 18c: goto 193
      // 18f: invokestatic dev/krypton/9p.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 192: athrow
      // 193: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48190 ]
      // 196: lload 3
      // 197: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48191 ]
      // 19a: lcmp
      // 19b: ifgt 1fc
      // 19e: lload 3
      // 19f: invokedynamic F (JJ)I bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a4: if_icmpgt 1e3
      // 1a7: goto 1ae
      // 1aa: invokestatic dev/krypton/9p.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1ad: athrow
      // 1ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48192 ]
      // 1b1: lload 3
      // 1b2: invokedynamic F (JJ)I bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b7: iload 7
      // 1b9: ifeq 20b
      // 1bc: goto 1c3
      // 1bf: invokestatic dev/krypton/9p.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1c2: athrow
      // 1c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48193 ]
      // 1c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48194 ]
      // 1c9: lload 3
      // 1ca: lcmp
      // 1cb: ifle 1fc
      // 1ce: lload 3
      // 1cf: invokedynamic F (JJ)I bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d4: if_icmpgt 1e3
      // 1d7: goto 1de
      // 1da: invokestatic dev/krypton/9p.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1dd: athrow
      // 1de: return
      // 1df: invokestatic dev/krypton/9p.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1e2: athrow
      // 1e3: iload 2
      // 1e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48195 ]
      // 1e7: lload 3
      // 1e8: invokedynamic F (JJ)I bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48196 ]
      // 1f0: lload 3
      // 1f1: invokedynamic j (IIJJ)I bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f6: istore 8
      // 1f8: iload 1
      // 1f9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48197 ]
      // 1fc: lload 3
      // 1fd: invokedynamic F (JJ)I bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 202: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48198 ]
      // 205: lload 3
      // 206: invokedynamic j (IIJJ)I bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20b: istore 9
      // 20d: lload 5
      // 20f: bipush 1
      // 210: anewarray 4
      // 213: dup_x2
      // 214: dup_x2
      // 215: pop
      // 216: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 219: bipush 0
      // 21a: swap
      // 21b: aastore
      // 21c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48199 ]
      // 21f: lload 3
      // 220: invokedynamic j (Ljava/lang/Object;JJ)V bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 225: iload 8
      // 227: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48200 ]
      // 22a: lload 3
      // 22b: invokedynamic e (IJJ)V bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 230: iload 9
      // 232: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48201 ]
      // 235: lload 3
      // 236: invokedynamic e (IJJ)V bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23b: bipush 0
      // 23c: istore 10
      // 23e: iload 10
      // 240: bipush 5
      // 241: if_icmpge 349
      // 244: bipush 1
      // 245: iload 8
      // 247: iload 10
      // 249: bipush 1
      // 24a: iadd
      // 24b: ishr
      // 24c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48202 ]
      // 24f: lload 3
      // 250: invokedynamic j (IIJJ)I bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 255: istore 11
      // 257: bipush 1
      // 258: iload 9
      // 25a: iload 10
      // 25c: bipush 1
      // 25d: iadd
      // 25e: ishr
      // 25f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48203 ]
      // 262: lload 3
      // 263: invokedynamic j (IIJJ)I bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 268: istore 12
      // 26a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48204 ]
      // 26d: lload 3
      // 26e: invokedynamic F (JJ)[Lcom/mojang/blaze3d/textures/GpuTexture; bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 273: iload 10
      // 275: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48205 ]
      // 278: lload 3
      // 279: invokedynamic j (JJ)Lcom/mojang/blaze3d/systems/GpuDevice; bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27e: new java/lang/StringBuilder
      // 281: dup
      // 282: invokespecial java/lang/StringBuilder.<init> ()V
      // 285: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5659 ]
      // 288: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48206 ]
      // 28b: lload 3
      // 28c: lxor
      // 28d: invokedynamic o (IJ)Ljava/lang/String; bsm=dev/krypton/9p.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 292: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48207 ]
      // 295: lload 3
      // 296: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29b: iload 10
      // 29d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48208 ]
      // 2a0: lload 3
      // 2a1: invokedynamic d (Ljava/lang/Object;IJJ)Ljava/lang/StringBuilder; bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48209 ]
      // 2a9: lload 3
      // 2aa: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2af: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5660 ]
      // 2b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48210 ]
      // 2b5: lload 3
      // 2b6: lxor
      // 2b7: invokedynamic z (IJ)I bsm=dev/krypton/9p.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48211 ]
      // 2bf: lload 3
      // 2c0: invokedynamic F (JJ)Lcom/mojang/blaze3d/textures/TextureFormat; bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c5: iload 11
      // 2c7: iload 12
      // 2c9: bipush 1
      // 2ca: bipush 1
      // 2cb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48212 ]
      // 2ce: lload 3
      // 2cf: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;ILjava/lang/Object;IIIIJJ)Lcom/mojang/blaze3d/textures/GpuTexture; bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d4: aastore
      // 2d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48213 ]
      // 2d8: lload 3
      // 2d9: invokedynamic F (JJ)[Lcom/mojang/blaze3d/textures/GpuTextureView; bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2de: iload 10
      // 2e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48214 ]
      // 2e3: lload 3
      // 2e4: invokedynamic j (JJ)Lcom/mojang/blaze3d/systems/GpuDevice; bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48215 ]
      // 2ec: lload 3
      // 2ed: invokedynamic F (JJ)[Lcom/mojang/blaze3d/textures/GpuTexture; bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f2: iload 10
      // 2f4: aaload
      // 2f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48216 ]
      // 2f8: lload 3
      // 2f9: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/textures/GpuTextureView; bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fe: aastore
      // 2ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48217 ]
      // 302: lload 3
      // 303: invokedynamic F (JJ)I bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 308: bipush 1
      // 309: iadd
      // 30a: lload 3
      // 30b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48218 ]
      // 30e: lcmp
      // 30f: ifge 336
      // 312: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48219 ]
      // 315: lload 3
      // 316: invokedynamic e (IJJ)V bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31b: iload 11
      // 31d: iload 7
      // 31f: ifeq 336
      // 322: bipush 1
      // 323: if_icmpeq 349
      // 326: goto 32d
      // 329: invokestatic dev/krypton/9p.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 32c: athrow
      // 32d: iload 12
      // 32f: goto 336
      // 332: invokestatic dev/krypton/9p.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 335: athrow
      // 336: bipush 1
      // 337: if_icmpne 341
      // 33a: goto 349
      // 33d: invokestatic dev/krypton/9p.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 340: athrow
      // 341: iinc 10 1
      // 344: iload 7
      // 346: ifne 23e
      // 349: return
   }

   private static int _/* $VF was: 8*/(Object[] var0) {
      int var3 = (Integer)var0[1];
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      return d<"j">(1, d<"F">((long)Constants.cl<"c",48220>(), var1) >> var3 + 1, (long)Constants.cl<"c",48221>(), var1);
   }

   private static int _/* $VF was: 0*/(Object[] var0) {
      long var1 = (Long)var0[1];
      int var3 = (Integer)var0[0];
      var1 = a ^ var1;
      return d<"j">(1, d<"F">((long)Constants.cl<"c",48222>(), var1) >> var3 + 1, (long)Constants.cl<"c",48223>(), var1);
   }

   private static GpuTextureView _/* $VF was: 8*/(Object[] param0) {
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
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 2
      // 00d: aaload
      // 00e: checkcast java/lang/Float
      // 011: invokevirtual java/lang/Float.floatValue ()F
      // 014: fstore 2
      // 015: pop
      // 016: getstatic dev/krypton/9p.a J
      // 019: lload 3
      // 01a: lxor
      // 01b: lstore 3
      // 01c: lload 3
      // 01d: dup2
      // 01e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48224 ]
      // 021: lxor
      // 022: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48225 ]
      // 025: land
      // 026: lstore 5
      // 028: dup2
      // 029: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48226 ]
      // 02c: lxor
      // 02d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48227 ]
      // 030: land
      // 031: lstore 7
      // 033: dup2
      // 034: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48228 ]
      // 037: lxor
      // 038: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48229 ]
      // 03b: land
      // 03c: lstore 9
      // 03e: dup2
      // 03f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48230 ]
      // 042: lxor
      // 043: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48231 ]
      // 046: land
      // 047: lstore 11
      // 049: dup2
      // 04a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48232 ]
      // 04d: lxor
      // 04e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48233 ]
      // 051: land
      // 052: lstore 13
      // 054: dup2
      // 055: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48234 ]
      // 058: lxor
      // 059: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48235 ]
      // 05c: land
      // 05d: lstore 15
      // 05f: dup2
      // 060: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48236 ]
      // 063: lxor
      // 064: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48237 ]
      // 067: land
      // 068: lstore 17
      // 06a: dup2
      // 06b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48238 ]
      // 06e: lxor
      // 06f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48239 ]
      // 072: land
      // 073: lstore 19
      // 075: dup2
      // 076: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48240 ]
      // 079: lxor
      // 07a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48241 ]
      // 07d: land
      // 07e: lstore 21
      // 080: pop2
      // 081: invokestatic dev/krypton/7H.5 ()Z
      // 084: istore 23
      // 086: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48242 ]
      // 089: lload 3
      // 08a: invokedynamic j (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48243 ]
      // 092: lload 3
      // 093: invokedynamic d (Ljava/lang/Object;JJ)Lnet/minecraft/class_276; bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: astore 24
      // 09a: aload 24
      // 09c: iload 23
      // 09e: ifne 0ad
      // 0a1: ifnull 0ee
      // 0a4: goto 0ab
      // 0a7: invokestatic dev/krypton/9p.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0aa: athrow
      // 0ab: aload 24
      // 0ad: iload 23
      // 0af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48244 ]
      // 0b2: lload 3
      // 0b3: lcmp
      // 0b4: ifle 0d8
      // 0b7: ifne 0d6
      // 0ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48245 ]
      // 0bd: lload 3
      // 0be: invokedynamic Þ (Ljava/lang/Object;JJ)I bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: ifle 0ee
      // 0c6: goto 0cd
      // 0c9: invokestatic dev/krypton/9p.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0cc: athrow
      // 0cd: aload 24
      // 0cf: goto 0d6
      // 0d2: invokestatic dev/krypton/9p.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0d5: athrow
      // 0d6: iload 23
      // 0d8: ifne 0f6
      // 0db: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48246 ]
      // 0de: lload 3
      // 0df: invokedynamic Þ (Ljava/lang/Object;JJ)I bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: ifgt 0f4
      // 0e7: goto 0ee
      // 0ea: invokestatic dev/krypton/9p.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0ed: athrow
      // 0ee: aconst_null
      // 0ef: areturn
      // 0f0: invokestatic dev/krypton/9p.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0f3: athrow
      // 0f4: aload 24
      // 0f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48247 ]
      // 0f9: lload 3
      // 0fa: invokedynamic Þ (Ljava/lang/Object;JJ)I bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: iload 23
      // 101: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48248 ]
      // 104: lload 3
      // 105: lcmp
      // 106: iflt 115
      // 109: ifne 151
      // 10c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48249 ]
      // 10f: lload 3
      // 110: invokedynamic F (JJ)I bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: if_icmpne 149
      // 118: goto 11f
      // 11b: invokestatic dev/krypton/9p.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 11e: athrow
      // 11f: aload 24
      // 121: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48250 ]
      // 124: lload 3
      // 125: invokedynamic Þ (Ljava/lang/Object;JJ)I bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: iload 23
      // 12c: ifne 151
      // 12f: goto 136
      // 132: invokestatic dev/krypton/9p.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 135: athrow
      // 136: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48251 ]
      // 139: lload 3
      // 13a: invokedynamic F (JJ)I bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: if_icmpeq 154
      // 142: goto 149
      // 145: invokestatic dev/krypton/9p.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 148: athrow
      // 149: bipush 1
      // 14a: goto 151
      // 14d: invokestatic dev/krypton/9p.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 150: athrow
      // 151: goto 155
      // 154: bipush 0
      // 155: istore 25
      // 157: iload 25
      // 159: iload 23
      // 15b: ifne 1a9
      // 15e: ifne 1a7
      // 161: goto 168
      // 164: invokestatic dev/krypton/9p.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 167: athrow
      // 168: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48252 ]
      // 16b: lload 3
      // 16c: invokedynamic F (JJ)J bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48253 ]
      // 174: lload 3
      // 175: invokedynamic F (JJ)J bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17a: lcmp
      // 17b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48254 ]
      // 17e: lload 3
      // 17f: lcmp
      // 180: iflt 1a9
      // 183: iload 23
      // 185: ifne 1a9
      // 188: goto 18f
      // 18b: invokestatic dev/krypton/9p.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 18e: athrow
      // 18f: ifne 1a7
      // 192: goto 199
      // 195: invokestatic dev/krypton/9p.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 198: athrow
      // 199: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48255 ]
      // 19c: lload 3
      // 19d: invokedynamic F (JJ)Lcom/mojang/blaze3d/textures/GpuTextureView; bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a2: areturn
      // 1a3: invokestatic dev/krypton/9p.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1a6: athrow
      // 1a7: iload 25
      // 1a9: iload 23
      // 1ab: ifne 1fa
      // 1ae: ifne 1ef
      // 1b1: goto 1b8
      // 1b4: invokestatic dev/krypton/9p.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1b7: athrow
      // 1b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48256 ]
      // 1bb: lload 3
      // 1bc: invokedynamic j (JJ)J bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48257 ]
      // 1c4: lload 3
      // 1c5: lcmp
      // 1c6: ifle 249
      // 1c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48258 ]
      // 1cc: lload 3
      // 1cd: invokedynamic F (JJ)J bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d2: lcmp
      // 1d3: iload 23
      // 1d5: ifne 1fa
      // 1d8: goto 1df
      // 1db: invokestatic dev/krypton/9p.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1de: athrow
      // 1df: ifge 1ef
      // 1e2: goto 1e9
      // 1e5: invokestatic dev/krypton/9p.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1e8: athrow
      // 1e9: aconst_null
      // 1ea: areturn
      // 1eb: invokestatic dev/krypton/9p.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1ee: athrow
      // 1ef: aload 24
      // 1f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48259 ]
      // 1f4: lload 3
      // 1f5: invokedynamic Þ (Ljava/lang/Object;JJ)I bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fa: aload 24
      // 1fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48260 ]
      // 1ff: lload 3
      // 200: invokedynamic Þ (Ljava/lang/Object;JJ)I bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 205: lload 5
      // 207: dup2_x1
      // 208: pop2
      // 209: bipush 3
      // 20a: anewarray 4
      // 20d: dup_x1
      // 20e: swap
      // 20f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 212: bipush 2
      // 213: swap
      // 214: aastore
      // 215: dup_x2
      // 216: dup_x2
      // 217: pop
      // 218: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 21b: bipush 1
      // 21c: swap
      // 21d: aastore
      // 21e: dup_x1
      // 21f: swap
      // 220: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 223: bipush 0
      // 224: swap
      // 225: aastore
      // 226: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48261 ]
      // 229: lload 3
      // 22a: invokedynamic j (Ljava/lang/Object;JJ)V bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22f: lload 7
      // 231: bipush 1
      // 232: anewarray 4
      // 235: dup_x2
      // 236: dup_x2
      // 237: pop
      // 238: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 23b: bipush 0
      // 23c: swap
      // 23d: aastore
      // 23e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48262 ]
      // 241: lload 3
      // 242: invokedynamic j (Ljava/lang/Object;JJ)V bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 247: lload 17
      // 249: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48263 ]
      // 24c: lload 3
      // 24d: invokedynamic F (JJ)Lorg/joml/Matrix4f; bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 252: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48264 ]
      // 255: lload 3
      // 256: invokedynamic j (JJ)Lorg/joml/Matrix4fStack; bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25b: bipush 3
      // 25c: anewarray 4
      // 25f: dup_x1
      // 260: swap
      // 261: bipush 2
      // 262: swap
      // 263: aastore
      // 264: dup_x1
      // 265: swap
      // 266: bipush 1
      // 267: swap
      // 268: aastore
      // 269: dup_x2
      // 26a: dup_x2
      // 26b: pop
      // 26c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 26f: bipush 0
      // 270: swap
      // 271: aastore
      // 272: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48265 ]
      // 275: lload 3
      // 276: invokedynamic j (Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/buffers/GpuBufferSlice; bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27b: astore 26
      // 27d: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 956 ]
      // 280: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 957 ]
      // 283: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 958 ]
      // 286: lload 11
      // 288: bipush 0
      // 289: bipush 2
      // 28a: anewarray 4
      // 28d: dup_x1
      // 28e: swap
      // 28f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 292: bipush 1
      // 293: swap
      // 294: aastore
      // 295: dup_x2
      // 296: dup_x2
      // 297: pop
      // 298: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 29b: bipush 0
      // 29c: swap
      // 29d: aastore
      // 29e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48266 ]
      // 2a1: lload 3
      // 2a2: invokedynamic j (Ljava/lang/Object;JJ)I bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a7: i2f
      // 2a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48267 ]
      // 2ab: lload 3
      // 2ac: invokedynamic F (JJ)[Lcom/mojang/blaze3d/textures/GpuTexture; bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b1: bipush 0
      // 2b2: aaload
      // 2b3: bipush 0
      // 2b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48268 ]
      // 2b7: lload 3
      // 2b8: invokedynamic d (Ljava/lang/Object;IJJ)I bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bd: i2f
      // 2be: fdiv
      // 2bf: bipush 0
      // 2c0: lload 21
      // 2c2: bipush 2
      // 2c3: anewarray 4
      // 2c6: dup_x2
      // 2c7: dup_x2
      // 2c8: pop
      // 2c9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2cc: bipush 1
      // 2cd: swap
      // 2ce: aastore
      // 2cf: dup_x1
      // 2d0: swap
      // 2d1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2d4: bipush 0
      // 2d5: swap
      // 2d6: aastore
      // 2d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48269 ]
      // 2da: lload 3
      // 2db: invokedynamic j (Ljava/lang/Object;JJ)I bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e0: i2f
      // 2e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48270 ]
      // 2e4: lload 3
      // 2e5: invokedynamic F (JJ)[Lcom/mojang/blaze3d/textures/GpuTexture; bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ea: bipush 0
      // 2eb: aaload
      // 2ec: bipush 0
      // 2ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48271 ]
      // 2f0: lload 3
      // 2f1: invokedynamic d (Ljava/lang/Object;IJJ)I bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f6: i2f
      // 2f7: fdiv
      // 2f8: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 959 ]
      // 2fb: lload 9
      // 2fd: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 960 ]
      // 300: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 961 ]
      // 303: aload 24
      // 305: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48272 ]
      // 308: lload 3
      // 309: invokedynamic Þ (Ljava/lang/Object;JJ)I bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30e: i2f
      // 30f: fdiv
      // 310: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 962 ]
      // 313: aload 24
      // 315: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48273 ]
      // 318: lload 3
      // 319: invokedynamic Þ (Ljava/lang/Object;JJ)I bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31e: i2f
      // 31f: fdiv
      // 320: bipush 10
      // 322: anewarray 4
      // 325: dup_x1
      // 326: swap
      // 327: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 32a: bipush 9
      // 32c: swap
      // 32d: aastore
      // 32e: dup_x1
      // 32f: swap
      // 330: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 333: bipush 8
      // 335: swap
      // 336: aastore
      // 337: dup_x1
      // 338: swap
      // 339: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 33c: bipush 7
      // 33e: swap
      // 33f: aastore
      // 340: dup_x2
      // 341: dup_x2
      // 342: pop
      // 343: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 346: bipush 6
      // 348: swap
      // 349: aastore
      // 34a: dup_x1
      // 34b: swap
      // 34c: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 34f: bipush 5
      // 350: swap
      // 351: aastore
      // 352: dup_x1
      // 353: swap
      // 354: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 357: bipush 4
      // 358: swap
      // 359: aastore
      // 35a: dup_x1
      // 35b: swap
      // 35c: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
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
      // 37a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48274 ]
      // 37d: lload 3
      // 37e: invokedynamic j (Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/buffers/GpuBufferSlice; bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 383: astore 27
      // 385: lload 19
      // 387: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48275 ]
      // 38a: lload 3
      // 38b: invokedynamic F (JJ)Lcom/mojang/blaze3d/pipeline/RenderPipeline; bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 390: aload 24
      // 392: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48276 ]
      // 395: lload 3
      // 396: invokedynamic d (Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/textures/GpuTextureView; bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48277 ]
      // 39e: lload 3
      // 39f: invokedynamic F (JJ)[Lcom/mojang/blaze3d/textures/GpuTextureView; bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a4: bipush 0
      // 3a5: aaload
      // 3a6: aload 26
      // 3a8: aload 27
      // 3aa: bipush 6
      // 3ac: anewarray 4
      // 3af: dup_x1
      // 3b0: swap
      // 3b1: bipush 5
      // 3b2: swap
      // 3b3: aastore
      // 3b4: dup_x1
      // 3b5: swap
      // 3b6: bipush 4
      // 3b7: swap
      // 3b8: aastore
      // 3b9: dup_x1
      // 3ba: swap
      // 3bb: bipush 3
      // 3bc: swap
      // 3bd: aastore
      // 3be: dup_x1
      // 3bf: swap
      // 3c0: bipush 2
      // 3c1: swap
      // 3c2: aastore
      // 3c3: dup_x1
      // 3c4: swap
      // 3c5: bipush 1
      // 3c6: swap
      // 3c7: aastore
      // 3c8: dup_x2
      // 3c9: dup_x2
      // 3ca: pop
      // 3cb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3ce: bipush 0
      // 3cf: swap
      // 3d0: aastore
      // 3d1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48278 ]
      // 3d4: lload 3
      // 3d5: invokedynamic j (Ljava/lang/Object;JJ)V bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3da: bipush 0
      // 3db: bipush 1
      // 3dc: aload 0
      // 3dd: bipush 0
      // 3de: aaload
      // 3df: checkcast java/lang/Integer
      // 3e2: invokevirtual java/lang/Integer.intValue ()I
      // 3e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48279 ]
      // 3e8: lload 3
      // 3e9: invokedynamic j (IIJJ)I bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48280 ]
      // 3f1: lload 3
      // 3f2: invokedynamic F (JJ)I bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f7: bipush 1
      // 3f8: isub
      // 3f9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48281 ]
      // 3fc: lload 3
      // 3fd: invokedynamic j (IIJJ)I bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 402: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48282 ]
      // 405: lload 3
      // 406: invokedynamic j (IIJJ)I bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40b: istore 28
      // 40d: fload 2
      // 40e: iload 23
      // 410: ifne 446
      // 413: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48283 ]
      // 416: lload 3
      // 417: invokedynamic j (FJJ)Z bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41c: ifeq 449
      // 41f: goto 426
      // 422: invokestatic dev/krypton/9p.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 425: athrow
      // 426: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 963 ]
      // 429: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 964 ]
      // 42c: fload 2
      // 42d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48284 ]
      // 430: lload 3
      // 431: invokedynamic j (FFJJ)F bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 436: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48285 ]
      // 439: lload 3
      // 43a: invokedynamic j (FFJJ)F bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43f: goto 446
      // 442: invokestatic dev/krypton/9p.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 445: athrow
      // 446: goto 44c
      // 449: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 965 ]
      // 44c: fstore 29
      // 44e: bipush 0
      // 44f: istore 30
      // 451: iload 30
      // 453: iload 28
      // 455: if_icmpge 4ca
      // 458: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48286 ]
      // 45b: lload 3
      // 45c: invokedynamic F (JJ)Lcom/mojang/blaze3d/pipeline/RenderPipeline; bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 461: iload 30
      // 463: iload 30
      // 465: lload 3
      // 466: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48287 ]
      // 469: lcmp
      // 46a: ifge 4e2
      // 46d: bipush 1
      // 46e: iload 23
      // 470: ifne 4e1
      // 473: iadd
      // 474: aload 26
      // 476: fload 29
      // 478: lload 15
      // 47a: bipush 6
      // 47c: anewarray 4
      // 47f: dup_x2
      // 480: dup_x2
      // 481: pop
      // 482: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 485: bipush 5
      // 486: swap
      // 487: aastore
      // 488: dup_x1
      // 489: swap
      // 48a: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 48d: bipush 4
      // 48e: swap
      // 48f: aastore
      // 490: dup_x1
      // 491: swap
      // 492: bipush 3
      // 493: swap
      // 494: aastore
      // 495: dup_x1
      // 496: swap
      // 497: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 49a: bipush 2
      // 49b: swap
      // 49c: aastore
      // 49d: dup_x1
      // 49e: swap
      // 49f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4a2: bipush 1
      // 4a3: swap
      // 4a4: aastore
      // 4a5: dup_x1
      // 4a6: swap
      // 4a7: bipush 0
      // 4a8: swap
      // 4a9: aastore
      // 4aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48288 ]
      // 4ad: lload 3
      // 4ae: invokedynamic j (Ljava/lang/Object;JJ)V bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b3: iload 23
      // 4b5: iinc 30 1
      // 4b8: ifeq 451
      // 4bb: lload 3
      // 4bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48289 ]
      // 4bf: lcmp
      // 4c0: ifgt 521
      // 4c3: goto 4ca
      // 4c6: invokestatic dev/krypton/9p.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 4c9: athrow
      // 4ca: iload 28
      // 4cc: istore 30
      // 4ce: iload 30
      // 4d0: ifle 545
      // 4d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48290 ]
      // 4d6: lload 3
      // 4d7: invokedynamic F (JJ)Lcom/mojang/blaze3d/pipeline/RenderPipeline; bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4dc: iload 30
      // 4de: iload 30
      // 4e0: bipush 1
      // 4e1: isub
      // 4e2: aload 26
      // 4e4: fload 29
      // 4e6: lload 15
      // 4e8: bipush 6
      // 4ea: anewarray 4
      // 4ed: dup_x2
      // 4ee: dup_x2
      // 4ef: pop
      // 4f0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4f3: bipush 5
      // 4f4: swap
      // 4f5: aastore
      // 4f6: dup_x1
      // 4f7: swap
      // 4f8: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 4fb: bipush 4
      // 4fc: swap
      // 4fd: aastore
      // 4fe: dup_x1
      // 4ff: swap
      // 500: bipush 3
      // 501: swap
      // 502: aastore
      // 503: dup_x1
      // 504: swap
      // 505: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 508: bipush 2
      // 509: swap
      // 50a: aastore
      // 50b: dup_x1
      // 50c: swap
      // 50d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 510: bipush 1
      // 511: swap
      // 512: aastore
      // 513: dup_x1
      // 514: swap
      // 515: bipush 0
      // 516: swap
      // 517: aastore
      // 518: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48291 ]
      // 51b: lload 3
      // 51c: invokedynamic j (Ljava/lang/Object;JJ)V bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 521: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48292 ]
      // 524: lload 3
      // 525: lcmp
      // 526: ifle 531
      // 529: iload 23
      // 52b: ifne 56c
      // 52e: iinc 30 -1
      // 531: iload 23
      // 533: ifeq 4ce
      // 536: lload 3
      // 537: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48293 ]
      // 53a: lcmp
      // 53b: ifge 521
      // 53e: goto 545
      // 541: invokestatic dev/krypton/9p.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 544: athrow
      // 545: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48294 ]
      // 548: lload 3
      // 549: invokedynamic F (JJ)J bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48295 ]
      // 551: lload 3
      // 552: invokedynamic e (JJJ)V bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 557: bipush 119
      // 559: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48296 ]
      // 55c: lload 3
      // 55d: lxor
      // 55e: invokedynamic p (IJ)J bsm=dev/krypton/9p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 563: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48297 ]
      // 566: lload 3
      // 567: invokedynamic e (JJJ)V bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48298 ]
      // 56f: lload 3
      // 570: invokedynamic F (JJ)[Lcom/mojang/blaze3d/textures/GpuTextureView; bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 575: bipush 0
      // 576: aaload
      // 577: dup
      // 578: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48299 ]
      // 57b: lload 3
      // 57c: invokedynamic e (Lcom/mojang/blaze3d/textures/GpuTextureView;JJ)V bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 581: areturn
      // 582: astore 26
      // 584: lload 13
      // 586: bipush 1
      // 587: anewarray 4
      // 58a: dup_x2
      // 58b: dup_x2
      // 58c: pop
      // 58d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 590: bipush 0
      // 591: swap
      // 592: aastore
      // 593: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48300 ]
      // 596: lload 3
      // 597: invokedynamic j (Ljava/lang/Object;JJ)V bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59c: bipush 0
      // 59d: dup
      // 59e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48301 ]
      // 5a1: lload 3
      // 5a2: invokedynamic e (IJJ)V bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48302 ]
      // 5aa: lload 3
      // 5ab: invokedynamic e (IJJ)V bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b0: aload 24
      // 5b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48303 ]
      // 5b5: lload 3
      // 5b6: invokedynamic Þ (Ljava/lang/Object;JJ)I bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5bb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48304 ]
      // 5be: lload 3
      // 5bf: invokedynamic e (IJJ)V bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c4: aload 24
      // 5c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48305 ]
      // 5c9: lload 3
      // 5ca: invokedynamic Þ (Ljava/lang/Object;JJ)I bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48306 ]
      // 5d2: lload 3
      // 5d3: invokedynamic e (IJJ)V bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48307 ]
      // 5db: lload 3
      // 5dc: invokedynamic j (JJ)J bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e1: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5661 ]
      // 5e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48308 ]
      // 5e7: lload 3
      // 5e8: lxor
      // 5e9: invokedynamic p (IJ)J bsm=dev/krypton/9p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ee: ladd
      // 5ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48309 ]
      // 5f2: lload 3
      // 5f3: invokedynamic e (JJJ)V bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48310 ]
      // 5fb: lload 3
      // 5fc: invokedynamic F (JJ)Lorg/slf4j/Logger; bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 601: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5662 ]
      // 604: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48311 ]
      // 607: lload 3
      // 608: lxor
      // 609: invokedynamic o (IJ)Ljava/lang/String; bsm=dev/krypton/9p.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60e: aload 26
      // 610: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48312 ]
      // 613: lload 3
      // 614: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 619: aconst_null
      // 61a: areturn
   }

   private static void _/* $VF was: 2*/(Object[] var0) {
      GpuBufferSlice var7 = (GpuBufferSlice)var0[3];
      int var4 = (Integer)var0[1];
      long var5 = (Long)var0[5];
      float var3 = (Float)var0[4];
      RenderPipeline var1 = (RenderPipeline)var0[0];
      int var2 = (Integer)var0[2];
      var5 = a ^ var5;
      long var8 = (var5 ^ (long)Constants.cl<"c",48313>()) & (long)Constants.cl<"c",48314>();
      long var10 = (var5 ^ (long)Constants.cl<"c",48315>()) & (long)Constants.cl<"c",48316>();
      long var12 = (var5 ^ (long)Constants.cl<"c",48317>()) & (long)Constants.cl<"c",48318>();
      long var14 = (var5 ^ (long)Constants.cl<"c",48319>()) & (long)Constants.cl<"c",48320>();
      int var16 = d<"d">(d<"F">((long)Constants.cl<"c",48321>(), var5)[var4], 0, (long)Constants.cl<"c",48322>(), var5);
      int var17 = d<"d">(d<"F">((long)Constants.cl<"c",48323>(), var5)[var4], 0, (long)Constants.cl<"c",48324>(), var5);
      float var10000 = (float)Constants.cf<"c",966>() / d<"d">(d<"F">((long)Constants.cl<"c",48325>(), var5)[var2], 0, (long)Constants.cl<"c",48326>(), var5);
      float var10001 = (float)Constants.cf<"c",967>() / d<"d">(d<"F">((long)Constants.cl<"c",48327>(), var5)[var2], 0, (long)Constants.cl<"c",48328>(), var5);
      Object[] var10006 = new Object[]{null, var2};
      var10006[0] = var10;
      float var10003 = (float)d<"j">(var10006, (long)Constants.cl<"c",48329>(), var5)
         / d<"d">(d<"F">((long)Constants.cl<"c",48330>(), var5)[var2], 0, (long)Constants.cl<"c",48331>(), var5);
      Object[] var10007 = new Object[]{null, var14};
      var10007[0] = var2;
      float var10004 = (float)d<"j">(var10007, (long)Constants.cl<"c",48332>(), var5)
         / d<"d">(d<"F">((long)Constants.cl<"c",48333>(), var5)[var2], 0, (long)Constants.cl<"c",48334>(), var5);
      Object[] var10008 = new Object[]{null, var4};
      var10008[0] = var10;
      float var10005 = (float)d<"j">(var10008, (long)Constants.cl<"c",48335>(), var5) / var16;
      Object[] var10009 = new Object[]{null, var14};
      var10009[0] = var4;
      float var20 = (float)d<"j">(var10009, (long)Constants.cl<"c",48336>(), var5) / var17;
      float var21 = (float)Constants.cf<"c",968>() / var16;
      Object[] var10011 = new Object[]{null, null, null, null, null, null, null, null, null, (float)Constants.cf<"c",969>() / var17};
      var10011[8] = var21;
      var10011[7] = var20;
      var10011[6] = var8;
      var10011[5] = var10005;
      var10011[4] = var10004;
      var10011[3] = var10003;
      var10011[2] = var3;
      var10011[1] = var10001;
      var10011[0] = var10000;
      GpuBufferSlice var18 = d<"j">(var10011, (long)Constants.cl<"c",48337>(), var5);
      d<"j">(
         new Object[]{var12, var1, d<"F">((long)Constants.cl<"c",48338>(), var5)[var4], d<"F">((long)Constants.cl<"c",48339>(), var5)[var2], var7, var18},
         (long)Constants.cl<"c",48340>(),
         var5
      );
   }

   private static void _/* $VF was: 7*/(Object[] var0) {
      long var6 = (Long)var0[0];
      var6 = a ^ var6;
      long var8 = (var6 ^ (long)Constants.cl<"c",48341>()) & (long)Constants.cl<"c",48342>();
      long var10 = (var6 ^ (long)Constants.cl<"c",48343>()) & (long)Constants.cl<"c",48344>();
      boolean var12 = 7H.5();
      RenderPass var13 = d<"d">(
         d<"d">(d<"j">((long)Constants.cl<"c",48345>(), var6), (long)Constants.cl<"c",48346>(), var6),
         9p::9,
         (GpuTextureView)var0[3],
         d<"j">((long)Constants.cl<"c",48347>(), var6),
         (long)Constants.cl<"c",48348>(),
         var6
      );
      if (!var12) {
         RenderPass var10000;
         label45: {
            try {
               d<"d">(var13, (long)Constants.cl<"c",48349>(), var6);
               d<"d">(var13, (RenderPipeline)var0[1], (long)Constants.cl<"c",48350>(), var6);
               d<"d">(
                  var13,
                  a<"o">((int)Constants.ci<"c",5663>(), (long)Constants.cl<"c",48351>() ^ var6),
                  (GpuBufferSlice)var0[4],
                  (long)Constants.cl<"c",48352>(),
                  var6
               );
               d<"d">(
                  var13,
                  a<"o">((int)Constants.ci<"c",5664>(), (long)Constants.cl<"c",48353>() ^ var6),
                  (GpuBufferSlice)var0[5],
                  (long)Constants.cl<"c",48354>(),
                  var6
               );
               d<"d">(
                  var13,
                  a<"o">((int)Constants.ci<"c",5665>(), (long)Constants.cl<"c",48355>() ^ var6),
                  (GpuTextureView)var0[2],
                  d<"j">(new Object[]{var10}, (long)Constants.cl<"c",48356>(), var6),
                  (long)Constants.cl<"c",48357>(),
                  var6
               );
               var10000 = var13;
               if ((long)Constants.cl<"c",48358>() < var6) {
                  break label45;
               }

               d<"d">(var13, 0, d<"F">((long)Constants.cl<"c",48359>(), var6), (long)Constants.cl<"c",48360>(), var6);
               d<"d">(
                  var13, d<"F">((long)Constants.cl<"c",48361>(), var6), d<"F">((long)Constants.cl<"c",48362>(), var6), (long)Constants.cl<"c",48363>(), var6
               );
               d<"d">(var13, 0, 0, b<"z">((int)Constants.ci<"c",5666>(), (long)Constants.cl<"c",48364>() ^ var6), 1, (long)Constants.cl<"c",48365>(), var6);
            } catch (Throwable var18) {
               try {
                  if (var12 || var13 == null) {
                     throw var18;
                  }
               } catch (Throwable var17) {
                  throw a(var17);
               }

               try {
                  d<"d">(var13, (long)Constants.cl<"c",48367>(), var6);
               } catch (Throwable var16) {
                  d<"d">(var18, var16, (long)Constants.cl<"c",48368>(), var6);
               }

               throw var18;
            }

            if (var13 == null) {
               return;
            }

            var10000 = var13;
         }

         d<"d">(var10000, (long)Constants.cl<"c",48366>(), var6);
      }
   }

   static float _/* $VF was: 0*/(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",48369>()) & (long)Constants.cl<"c",48370>();

      try {
         if (d<"F">((long)Constants.cl<"c",48371>(), var1)[0] == null) {
            return (float)Constants.cf<"c",970>();
         }
      } catch (RuntimeException var5) {
         throw a(var5);
      }

      Object[] var10003 = new Object[]{null, 0};
      var10003[0] = var3;
      return (float)d<"j">(var10003, (long)Constants.cl<"c",48372>(), var1)
         / d<"d">(d<"F">((long)Constants.cl<"c",48373>(), var1)[0], 0, (long)Constants.cl<"c",48374>(), var1);
   }

   static float _/* $VF was: 3*/(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",48375>()) & (long)Constants.cl<"c",48376>();

      try {
         if (d<"F">((long)Constants.cl<"c",48377>(), var1)[0] == null) {
            return (float)Constants.cf<"c",971>();
         }
      } catch (RuntimeException var5) {
         throw a(var5);
      }

      Object[] var10003 = new Object[]{null, var3};
      var10003[0] = 0;
      return (float)d<"j">(var10003, (long)Constants.cl<"c",48378>(), var1)
         / d<"d">(d<"F">((long)Constants.cl<"c",48379>(), var1)[0], 0, (long)Constants.cl<"c",48380>(), var1);
   }

   static float _/* $VF was: 4*/(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = a ^ var1;

      try {
         if (d<"F">((long)Constants.cl<"c",48381>(), var1)[0] == null) {
            return (float)Constants.cf<"c",972>();
         }
      } catch (RuntimeException var3) {
         throw a(var3);
      }

      return (float)Constants.cf<"c",973>() / d<"d">(d<"F">((long)Constants.cl<"c",48382>(), var1)[0], 0, (long)Constants.cl<"c",48383>(), var1);
   }

   static float _/* $VF was: 2*/(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = a ^ var1;

      try {
         if (d<"F">((long)Constants.cl<"c",48384>(), var1)[0] == null) {
            return (float)Constants.cf<"c",974>();
         }
      } catch (RuntimeException var3) {
         throw a(var3);
      }

      return (float)Constants.cf<"c",975>() / d<"d">(d<"F">((long)Constants.cl<"c",48385>(), var1)[0], 0, (long)Constants.cl<"c",48386>(), var1);
   }

   private static void _/* $VF was: 6*/(Object[] param0) {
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
      // 0c: getstatic dev/krypton/9p.a J
      // 0f: lload 1
      // 10: lxor
      // 11: lstore 1
      // 12: aconst_null
      // 13: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48387 ]
      // 16: lload 1
      // 17: invokedynamic e (Lcom/mojang/blaze3d/textures/GpuTextureView;JJ)V bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c: invokestatic dev/krypton/7H.5 ()Z
      // 1f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5667 ]
      // 22: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48388 ]
      // 25: lload 1
      // 26: lxor
      // 27: invokedynamic p (IJ)J bsm=dev/krypton/9p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48389 ]
      // 2f: lload 1
      // 30: invokedynamic e (JJJ)V bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: istore 3
      // 36: bipush 0
      // 37: istore 4
      // 39: iload 4
      // 3b: bipush 5
      // 3c: if_icmpge d4
      // 3f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48390 ]
      // 42: lload 1
      // 43: invokedynamic F (JJ)[Lcom/mojang/blaze3d/textures/GpuTextureView; bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: iload 4
      // 4a: iload 3
      // 4b: ifne 6b
      // 4e: aaload
      // 4f: ifnull 75
      // 52: goto 59
      // 55: invokestatic dev/krypton/9p.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 58: athrow
      // 59: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48391 ]
      // 5c: lload 1
      // 5d: invokedynamic F (JJ)[Lcom/mojang/blaze3d/textures/GpuTextureView; bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: iload 4
      // 64: goto 6b
      // 67: invokestatic dev/krypton/9p.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 6a: athrow
      // 6b: aaload
      // 6c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48392 ]
      // 6f: lload 1
      // 70: invokedynamic d (Ljava/lang/Object;JJ)V bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48393 ]
      // 78: lload 1
      // 79: invokedynamic F (JJ)[Lcom/mojang/blaze3d/textures/GpuTexture; bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: iload 3
      // 7f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48394 ]
      // 82: lload 1
      // 83: lcmp
      // 84: iflt cb
      // 87: ifne c9
      // 8a: iload 4
      // 8c: aaload
      // 8d: ifnull b3
      // 90: goto 97
      // 93: invokestatic dev/krypton/9p.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 96: athrow
      // 97: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48395 ]
      // 9a: lload 1
      // 9b: invokedynamic F (JJ)[Lcom/mojang/blaze3d/textures/GpuTexture; bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a0: iload 4
      // a2: aaload
      // a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48396 ]
      // a6: lload 1
      // a7: invokedynamic d (Ljava/lang/Object;JJ)V bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ac: goto b3
      // af: invokestatic dev/krypton/9p.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // b2: athrow
      // b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48397 ]
      // b6: lload 1
      // b7: invokedynamic F (JJ)[Lcom/mojang/blaze3d/textures/GpuTextureView; bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bc: iload 4
      // be: aconst_null
      // bf: aastore
      // c0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48398 ]
      // c3: lload 1
      // c4: invokedynamic F (JJ)[Lcom/mojang/blaze3d/textures/GpuTexture; bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c9: iload 4
      // cb: aconst_null
      // cc: aastore
      // cd: iload 3
      // ce: iinc 4 1
      // d1: ifeq 39
      // d4: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5668 ]
      // d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48399 ]
      // da: lload 1
      // db: lxor
      // dc: invokedynamic z (IJ)I bsm=dev/krypton/9p.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48400 ]
      // e4: lload 1
      // e5: lcmp
      // e6: ifle d1
      // e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48401 ]
      // ec: lload 1
      // ed: invokedynamic e (IJJ)V bsm=dev/krypton/9p.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f2: return
   }

   public static void _/* $VF was: 8*/(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",48402>()) & (long)Constants.cl<"c",48403>();
      boolean var5 = 7H.5();

      label37: {
         GpuTextureView var10000;
         label36: {
            try {
               d<"j">(new Object[]{var3}, (long)Constants.cl<"c",48404>(), var1);
               var10000 = d<"F">((long)Constants.cl<"c",48405>(), var1);
               if (var5) {
                  break label36;
               }

               if (var10000 == null) {
                  break label37;
               }
            } catch (RuntimeException var7) {
               throw a(var7);
            }

            var10000 = d<"F">((long)Constants.cl<"c",48406>(), var1);
         }

         d<"d">(var10000, (long)Constants.cl<"c",48407>(), var1);
      }

      label28: {
         GpuTexture var9;
         label27: {
            try {
               var9 = d<"F">((long)Constants.cl<"c",48408>(), var1);
               if (var5) {
                  break label27;
               }

               if (var9 == null) {
                  break label28;
               }
            } catch (RuntimeException var6) {
               throw a(var6);
            }

            var9 = d<"F">((long)Constants.cl<"c",48409>(), var1);
         }

         d<"d">(var9, (long)Constants.cl<"c",48410>(), var1);
      }

      d<"e">(null, (long)Constants.cl<"c",48411>(), var1);
      d<"e">(null, (long)Constants.cl<"c",48412>(), var1);
      d<"e">(0, (long)Constants.cl<"c",48413>(), var1);
      d<"e">(0, (long)Constants.cl<"c",48414>(), var1);
      d<"e">(0, (long)Constants.cl<"c",48415>(), var1);
      d<"e">(0, (long)Constants.cl<"c",48416>(), var1);
   }

   private static String _/* $VF was: 9*/(long var0) {
      var0 = a ^ var0;
      return a<"o">((int)Constants.ci<"c",5669>(), (long)Constants.cl<"c",48417>() ^ var0);
   }

   static {
      a.b804821ee8d998c32.a.init(9p.class, 19);
      long var31 = a ^ 119796495203735L;
      a();
      5(null);
      Cipher var22;
      Cipher var10000 = var22 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var23 = 1; var23 < 8; var23++) {
         var10003[var23] = (byte)(var31 << var23 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var29 = new String[8];
      int var27 = 0;
      String var26 = "^Áf7¦ºf\u0017\u0087³f\u001e\u0091\u0097\u008f\u009c0PòNØìll 'À\u001fk\u001c-+4\fñþ²\u0019®4Aq\u008d·¾n¡+U\u0092\u0099Ô\u0085\u009cxÔÀ \u0004\u0083\u001e8ÄY¥p9þEwtH\u0002-08\u0012!\u0098uz\u0002S\u0012Ú ¾EW\u0001 \u0095\u0096o~\u007f}\u007f\u0092\"0)¶L´æ\u008cx±ùÆ\u0019îy\u000bÈM@ D{¶-(¾}iÿ\f\u0002ob×>¶¿2Dz=MØ+ô±\u0086Ö\u0011aHf_é\u0098\u008f?2\u0080\u009f7ØòUÈx@¦ñß´jpû ¥\u0018Þª\u0005îÌj\u008a\u008f\u0098äeû\u007f\u0007\u0013`òîâg\u0092\u009e\u0083ö\f\u0097#=ÒzÕ°ãDâ°SDZËÎh\u009bó7 @8(F{ê\u0083©%äù\u0086XÌ¤/,\u001ec\u008c3tx/R(P\u008aiª¬\bV\\\u0084+~J\u0086^\u009eÛÒÆ7ON©e\u0013Û`â\u0098:@m<\u0086Njò~";
      int var28 = "^Áf7¦ºf\u0017\u0087³f\u001e\u0091\u0097\u008f\u009c0PòNØìll 'À\u001fk\u001c-+4\fñþ²\u0019®4Aq\u008d·¾n¡+U\u0092\u0099Ô\u0085\u009cxÔÀ \u0004\u0083\u001e8ÄY¥p9þEwtH\u0002-08\u0012!\u0098uz\u0002S\u0012Ú ¾EW\u0001 \u0095\u0096o~\u007f}\u007f\u0092\"0)¶L´æ\u008cx±ùÆ\u0019îy\u000bÈM@ D{¶-(¾}iÿ\f\u0002ob×>¶¿2Dz=MØ+ô±\u0086Ö\u0011aHf_é\u0098\u008f?2\u0080\u009f7ØòUÈx@¦ñß´jpû ¥\u0018Þª\u0005îÌj\u008a\u008f\u0098äeû\u007f\u0007\u0013`òîâg\u0092\u009e\u0083ö\f\u0097#=ÒzÕ°ãDâ°SDZËÎh\u009bó7 @8(F{ê\u0083©%äù\u0086XÌ¤/,\u001ec\u008c3tx/R(P\u008aiª¬\bV\\\u0084+~J\u0086^\u009eÛÒÆ7ON©e\u0013Û`â\u0098:@m<\u0086Njò~"
         .length();
      char var25 = 24;
      int var36 = -1;

      label81:
      while (true) {
         String var37 = var26.substring(++var36, var36 + var25);
         int var10001 = -1;

         while (true) {
            byte[] var30 = var22.doFinal(var37.getBytes("ISO-8859-1"));
            String var54 = a(var30).intern();
            switch (var10001) {
               case 0:
                  var29[var27++] = var54;
                  if ((var36 += var25) >= var28) {
                     b = var29;
                     c = new String[8];
                     g = new HashMap(13);
                     Cipher var11;
                     var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var12 = 1; var12 < 8; var12++) {
                        var10003[var12] = (byte)(var31 << var12 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var17 = new long[6];
                     int var14 = 0;
                     String var15 = "å\u001d\u001fVD%\u0001\u0089ªÀ\u0099\u0011O\u009d6\u0098oÆ¦Fk\u009eº\u0005¼ÒØs¦À\u0001M";
                     int var16 = "å\u001d\u001fVD%\u0001\u0089ªÀ\u0099\u0011O\u009d6\u0098oÆ¦Fk\u009eº\u0005¼ÒØs¦À\u0001M".length();
                     byte var13 = 0;

                     label63:
                     while (true) {
                        var10001 = var13;
                        var13 += 8;
                        byte[] var18 = var15.substring(var10001, var13).getBytes("ISO-8859-1");
                        long[] var40 = var17;
                        var10001 = var14++;
                        long var58 = (var18[0] & 255L) << 56
                           | (var18[1] & 255L) << 48
                           | (var18[2] & 255L) << 40
                           | (var18[3] & 255L) << 32
                           | (var18[4] & 255L) << 24
                           | (var18[5] & 255L) << 16
                           | (var18[6] & 255L) << 8
                           | var18[7] & 255L;
                        byte var64 = -1;

                        while (true) {
                           long var19 = var58;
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
                           long var69 = (var21[0] & 255L) << 56
                              | (var21[1] & 255L) << 48
                              | (var21[2] & 255L) << 40
                              | (var21[3] & 255L) << 32
                              | (var21[4] & 255L) << 24
                              | (var21[5] & 255L) << 16
                              | (var21[6] & 255L) << 8
                              | var21[7] & 255L;
                           switch (var64) {
                              case 0:
                                 var40[var10001] = var69;
                                 if (var13 >= var16) {
                                    e = var17;
                                    f = new Integer[6];
                                    3 = b<"z">(7916, var31 ^ 776393349768376524L);
                                    j = new HashMap(13);
                                    Cipher var0;
                                    var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                                    var10002 = SecretKeyFactory.getInstance("DES");
                                    var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int var1 = 1; var1 < 8; var1++) {
                                       var10003[var1] = (byte)(var31 << var1 * 8 >>> 56);
                                    }

                                    var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                                    long[] var6 = new long[4];
                                    int var3 = 0;
                                    String var4 = "p\u008c\u0086¼1\u0003Ðr}µ\t\u0091\u0095\u0097*x";
                                    int var5 = "p\u008c\u0086¼1\u0003Ðr}µ\t\u0091\u0095\u0097*x".length();
                                    byte var2 = 0;

                                    label47:
                                    while (true) {
                                       int var49 = var2;
                                       var2 += 8;
                                       byte[] var7 = var4.substring(var49, var2).getBytes("ISO-8859-1");
                                       long[] var42 = var6;
                                       var49 = var3++;
                                       long var61 = (var7[0] & 255L) << 56
                                          | (var7[1] & 255L) << 48
                                          | (var7[2] & 255L) << 40
                                          | (var7[3] & 255L) << 32
                                          | (var7[4] & 255L) << 24
                                          | (var7[5] & 255L) << 16
                                          | (var7[6] & 255L) << 8
                                          | var7[7] & 255L;
                                       byte var67 = -1;

                                       while (true) {
                                          long var8 = var61;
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
                                          var69 = (var10[0] & 255L) << 56
                                             | (var10[1] & 255L) << 48
                                             | (var10[2] & 255L) << 40
                                             | (var10[3] & 255L) << 32
                                             | (var10[4] & 255L) << 24
                                             | (var10[5] & 255L) << 16
                                             | (var10[6] & 255L) << 8
                                             | var10[7] & 255L;
                                          switch (var67) {
                                             case 0:
                                                var42[var49] = var69;
                                                if (var2 >= var5) {
                                                   h = var6;
                                                   i = new Long[4];
                                                   4 = d<"j">(a<"o">(30728, 4307880153046979904L ^ var31), 5114914548884128820L, var31);
                                                   8 = new GpuTexture[5];
                                                   long var52 = 6771711079104180545L ^ var31;
                                                   63 = new GpuTextureView[5];
                                                   d<"e">(c<"p">(15872, var52), 5115845267254345212L, var31);
                                                   return;
                                                }
                                                break;
                                             default:
                                                var42[var49] = var69;
                                                if (var2 < var5) {
                                                   continue label47;
                                                }

                                                var4 = "\u008c¶Dó\np¤l\u0005Íâ\u0004ö\u0098î»";
                                                var5 = "\u008c¶Dó\np¤l\u0005Íâ\u0004ö\u0098î»".length();
                                                var2 = 0;
                                          }

                                          byte var51 = var2;
                                          var2 += 8;
                                          var7 = var4.substring(var51, var2).getBytes("ISO-8859-1");
                                          var42 = var6;
                                          var49 = var3++;
                                          var61 = (var7[0] & 255L) << 56
                                             | (var7[1] & 255L) << 48
                                             | (var7[2] & 255L) << 40
                                             | (var7[3] & 255L) << 32
                                             | (var7[4] & 255L) << 24
                                             | (var7[5] & 255L) << 16
                                             | (var7[6] & 255L) << 8
                                             | var7[7] & 255L;
                                          var67 = 0;
                                       }
                                    }
                                 }
                                 break;
                              default:
                                 var40[var10001] = var69;
                                 if (var13 < var16) {
                                    continue label63;
                                 }

                                 var15 = "xó6\\t\u00987E\u0099Go¼o[ù!";
                                 var16 = "xó6\\t\u00987E\u0099Go¼o[ù!".length();
                                 var13 = 0;
                           }

                           byte var48 = var13;
                           var13 += 8;
                           var18 = var15.substring(var48, var13).getBytes("ISO-8859-1");
                           var40 = var17;
                           var10001 = var14++;
                           var58 = (var18[0] & 255L) << 56
                              | (var18[1] & 255L) << 48
                              | (var18[2] & 255L) << 40
                              | (var18[3] & 255L) << 32
                              | (var18[4] & 255L) << 24
                              | (var18[5] & 255L) << 16
                              | (var18[6] & 255L) << 8
                              | var18[7] & 255L;
                           var64 = 0;
                        }
                     }
                  }

                  var25 = var26.charAt(var36);
                  break;
               default:
                  var29[var27++] = var54;
                  if ((var36 += var25) < var28) {
                     var25 = var26.charAt(var36);
                     continue label81;
                  }

                  var26 = "ª\u0007ãÚ\u0081Tí\u0097Æ\u0080:\u0089vgGxkË\tr\u0097\u00833VÐ³U\u009eU\u0080\u007fæ\t\u0014Z\u0083â\u0087Ò/ CEÉ5RiúÑ\u0001½¤(2t¬a\u008f4±.:pø\u0001YÂ[bý\u0003©\t";
                  var28 = "ª\u0007ãÚ\u0081Tí\u0097Æ\u0080:\u0089vgGxkË\tr\u0097\u00833VÐ³U\u009eU\u0080\u007fæ\t\u0014Z\u0083â\u0087Ò/ CEÉ5RiúÑ\u0001½¤(2t¬a\u008f4±.:pø\u0001YÂ[bý\u0003©\t"
                     .length();
                  var25 = '(';
                  var36 = -1;
            }

            var37 = var26.substring(++var36, var36 + var25);
            var10001 = 0;
         }
      }
   }

   public static void _/* $VF was: 5*/(String var0) {
      6t = var0;
   }

   public static String _/* $VF was: 7*/() {
      return 6t;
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
         if ((var5 = (int)Constants.ci<"c",5670>() & var0[var4]) < 192) {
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
      int var5 = var0 ^ (int)(var1 & (long)Constants.cl<"c",48418>()) ^ (int)Constants.ci<"c",5671>();
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])d.get(var3);
            if (var4 == null) {
               var4 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",29840>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",29841>()),
                  new IvParameterSpec(new byte[8])
               };
               d.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException((String)Constants.cs<"c",29842>(), var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = b[var5].getBytes((String)Constants.cs<"c",29843>());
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
            (String)Constants.cs<"c",29844>() + (String)Constants.cs<"c",29845>() + var1 + (String)Constants.cs<"c",29846>() + var2.toString(), var5
         );
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",48419>()) ^ (int)Constants.ci<"c",5672>();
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
                  Cipher.getInstance((String)Constants.cs<"c",29847>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",29848>()),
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
            throw new RuntimeException((String)Constants.cs<"c",29849>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",5673>()) << 24
            | (var10[5] & (int)Constants.ci<"c",5674>()) << 16
            | (var10[6] & (int)Constants.ci<"c",5675>()) << 8
            | var10[7] & (int)Constants.ci<"c",5676>();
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
            (String)Constants.cs<"c",29850>() + (String)Constants.cs<"c",29851>() + var1 + (String)Constants.cs<"c",29852>() + var2.toString(), var5
         );
      }
   }

   private static long c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",48420>()) ^ (int)Constants.ci<"c",5677>();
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
                  Cipher.getInstance((String)Constants.cs<"c",29853>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",29854>()),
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
            throw new RuntimeException((String)Constants.cs<"c",29855>(), var14);
         }

         long var15 = (var10[0] & (long)Constants.cl<"c",48421>()) << 56
            | (var10[1] & (long)Constants.cl<"c",48422>()) << 48
            | (var10[2] & (long)Constants.cl<"c",48423>()) << 40
            | (var10[3] & (long)Constants.cl<"c",48424>()) << 32
            | (var10[4] & (long)Constants.cl<"c",48425>()) << 24
            | (var10[5] & (long)Constants.cl<"c",48426>()) << 16
            | (var10[6] & (long)Constants.cl<"c",48427>()) << 8
            | var10[7] & (long)Constants.cl<"c",48428>();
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
            (String)Constants.cs<"c",29856>() + (String)Constants.cs<"c",29857>() + var1 + (String)Constants.cs<"c",29858>() + var2.toString(), var5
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
               case 0 -> 53;
               case 1 -> 38;
               case 2 -> 59;
               case 3 -> 37;
               case 4 -> 48;
               case 5 -> 0;
               case 6 -> 25;
               case 7 -> 51;
               case 8 -> 46;
               case 9 -> 14;
               case 10 -> 31;
               case 11 -> 22;
               case 12 -> 17;
               case 13 -> 44;
               case 14 -> 5;
               case 15 -> 30;
               case 16 -> 33;
               case 17 -> 18;
               case 18 -> 49;
               case 19 -> 42;
               case 20 -> 63;
               case 21 -> 29;
               case 22 -> 50;
               case 23 -> 24;
               case 24 -> 28;
               case 25 -> 55;
               case 26 -> 20;
               case 27 -> 54;
               case 28 -> 6;
               case 29 -> 57;
               case 30 -> 47;
               case 31 -> 10;
               case 32 -> 40;
               case 33 -> 35;
               case 34 -> 52;
               case 35 -> 62;
               case 36 -> 1;
               case 37 -> 12;
               case 38 -> 36;
               case 39 -> 45;
               case 40 -> 41;
               case 41 -> 39;
               case 42 -> 4;
               case 43 -> 32;
               case 44 -> 8;
               case 45 -> 15;
               case 46 -> 9;
               case 47 -> 2;
               case 48 -> 56;
               case 49 -> 16;
               case 50 -> 11;
               case 51 -> 26;
               case 52 -> 21;
               case 53 -> 13;
               case 54 -> 19;
               case 55 -> 27;
               case 56 -> 58;
               case 57 -> 60;
               case 58 -> 34;
               case 59 -> 43;
               case 60 -> 7;
               case 61 -> 3;
               case 62 -> 61;
               default -> 23;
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
      k[0] = (String)Constants.cs<"c",29859>();
      var10000[1] = (String)Constants.cs<"c",29860>();
      var10000[2] = (String)Constants.cs<"c",29861>();
      var10000[3] = (String)Constants.cs<"c",29862>();
      var10000[4] = boolean.class;
      l[4] = (String)Constants.cs<"c",29863>();
      var10000[5] = long.class;
      l[5] = (String)Constants.cs<"c",29864>();
      var10000[6] = (String)Constants.cs<"c",29865>();
      var10000[7] = void.class;
      l[7] = (String)Constants.cs<"c",29866>();
      var10000[8] = int.class;
      l[8] = (String)Constants.cs<"c",29867>();
      var10000[9] = (String)Constants.cs<"c",29868>();
      var10000[10] = (String)Constants.cs<"c",29869>();
      var10000[11] = (String)Constants.cs<"c",29870>();
      var10000[12] = (String)Constants.cs<"c",29871>();
      var10000[13] = (String)Constants.cs<"c",29872>();
      var10000[14] = (String)Constants.cs<"c",29873>();
      var10000[15] = (String)Constants.cs<"c",29874>();
      var10000[16] = (String)Constants.cs<"c",29875>();
      var10000[17] = (String)Constants.cs<"c",29876>();
      var10000[18] = float.class;
      l[18] = (String)Constants.cs<"c",29877>();
      var10000[19] = (String)Constants.cs<"c",29878>();
      var10000[20] = (String)Constants.cs<"c",29879>();
      var10000[21] = (String)Constants.cs<"c",29880>();
      var10000[22] = (String)Constants.cs<"c",29881>();
      var10000[23] = (String)Constants.cs<"c",29882>();
      var10000[24] = (String)Constants.cs<"c",29883>();
      var10000[25] = (String)Constants.cs<"c",29884>();
      var10000[26] = (String)Constants.cs<"c",29885>();
      var10000[27] = (String)Constants.cs<"c",29886>();
      var10000[28] = (String)Constants.cs<"c",29887>();
      var10000[29] = (String)Constants.cs<"c",29888>();
      var10000[30] = (String)Constants.cs<"c",29889>();
      var10000[31] = (String)Constants.cs<"c",29890>();
      var10000[32] = (String)Constants.cs<"c",29891>();
      var10000[33] = (String)Constants.cs<"c",29892>();
      var10000[34] = (String)Constants.cs<"c",29893>();
      var10000[35] = (String)Constants.cs<"c",29894>();
      var10000[36] = (String)Constants.cs<"c",29895>();
      var10000[37] = (String)Constants.cs<"c",29896>();
      var10000[38] = (String)Constants.cs<"c",29897>();
      var10000[39] = (String)Constants.cs<"c",29898>();
      var10000[40] = (String)Constants.cs<"c",29899>();
      var10000[41] = (String)Constants.cs<"c",29900>();
      var10000[42] = (String)Constants.cs<"c",29901>();
      var10000[43] = (String)Constants.cs<"c",29902>();
      var10000[44] = (String)Constants.cs<"c",29903>();
      var10000[45] = (String)Constants.cs<"c",29904>();
      var10000[46] = (String)Constants.cs<"c",29905>();
      var10000[47] = (String)Constants.cs<"c",29906>();
      var10000[48] = (String)Constants.cs<"c",29907>();
      var10000[49] = (String)Constants.cs<"c",29908>();
      var10000[50] = (String)Constants.cs<"c",29909>();
      var10000[51] = (String)Constants.cs<"c",29910>();
      var10000[52] = (String)Constants.cs<"c",29911>();
      var10000[53] = (String)Constants.cs<"c",29912>();
      var10000[54] = (String)Constants.cs<"c",29913>();
      var10000[55] = (String)Constants.cs<"c",29914>();
      var10000[56] = (String)Constants.cs<"c",29915>();
      var10000[57] = (String)Constants.cs<"c",29916>();
      var10000[58] = (String)Constants.cs<"c",29917>();
      var10000[59] = (String)Constants.cs<"c",29918>();
      var10000[60] = (String)Constants.cs<"c",29919>();
      var10000[61] = (String)Constants.cs<"c",29920>();
      var10000[62] = (String)Constants.cs<"c",29921>();
      var10000[63] = (String)Constants.cs<"c",29922>();
      var10000[64] = (String)Constants.cs<"c",29923>();
      var10000[65] = (String)Constants.cs<"c",29924>();
      var10000[66] = (String)Constants.cs<"c",29925>();
      var10000[67] = (String)Constants.cs<"c",29926>();
      var10000[68] = (String)Constants.cs<"c",29927>();
      var10000[69] = (String)Constants.cs<"c",29928>();
      var10000[70] = (String)Constants.cs<"c",29929>();
      var10000[71] = (String)Constants.cs<"c",29930>();
      var10000[72] = (String)Constants.cs<"c",29931>();
      var10000[73] = (String)Constants.cs<"c",29932>();
      var10000[74] = (String)Constants.cs<"c",29933>();
      var10000[75] = (String)Constants.cs<"c",29934>();
      var10000[76] = (String)Constants.cs<"c",29935>();
      var10000[77] = (String)Constants.cs<"c",29936>();
      var10000[78] = (String)Constants.cs<"c",29937>();
      var10000[79] = (String)Constants.cs<"c",29938>();
      var10000[80] = (String)Constants.cs<"c",29939>();
      var10000[81] = (String)Constants.cs<"c",29940>();
      var10000[82] = (String)Constants.cs<"c",29941>();
      var10000[83] = (String)Constants.cs<"c",29942>();
      var10000[84] = (String)Constants.cs<"c",29943>();
      var10000[85] = (String)Constants.cs<"c",29944>();
      var10000[86] = (String)Constants.cs<"c",29945>();
      var10000[87] = (String)Constants.cs<"c",29946>();
      var10000[88] = (String)Constants.cs<"c",29947>();
      var10000[89] = (String)Constants.cs<"c",29948>();
      var10000[90] = (String)Constants.cs<"c",29949>();
      var10000[91] = (String)Constants.cs<"c",29950>();
      var10000[92] = (String)Constants.cs<"c",29951>();
      var10000[93] = (String)Constants.cs<"c",29952>();
      var10000[94] = (String)Constants.cs<"c",29953>();
      var10000[95] = (String)Constants.cs<"c",29954>();
      var10000[96] = (String)Constants.cs<"c",29955>();
      var10000[97] = (String)Constants.cs<"c",29956>();
      var10000[98] = (String)Constants.cs<"c",29957>();
      var10000[99] = (String)Constants.cs<"c",29958>();
      var10000[100] = (String)Constants.cs<"c",29959>();
      var10000[101] = (String)Constants.cs<"c",29960>();
      var10000[102] = (String)Constants.cs<"c",29961>();
      var10000[103] = (String)Constants.cs<"c",29962>();
      var10000[104] = (String)Constants.cs<"c",29963>();
      var10000[105] = (String)Constants.cs<"c",29964>();
      var10000[106] = (String)Constants.cs<"c",29965>();
      var10000[107] = (String)Constants.cs<"c",29966>();
      var10000[108] = (String)Constants.cs<"c",29967>();
      var10000[109] = (String)Constants.cs<"c",29968>();
      var10000[110] = (String)Constants.cs<"c",29969>();
      var10000[111] = (String)Constants.cs<"c",29970>();
      var10000[112] = (String)Constants.cs<"c",29971>();
      var10000[113] = (String)Constants.cs<"c",29972>();
      var10000[114] = (String)Constants.cs<"c",29973>();
      var10000[115] = (String)Constants.cs<"c",29974>();
      var10000[116] = (String)Constants.cs<"c",29975>();
      var10000[117] = (String)Constants.cs<"c",29976>();
      var10000[118] = (String)Constants.cs<"c",29977>();
      var10000[119] = (String)Constants.cs<"c",29978>();
      var10000[120] = (String)Constants.cs<"c",29979>();
      var10000[121] = (String)Constants.cs<"c",29980>();
      var10000[122] = (String)Constants.cs<"c",29981>();
      var10000[123] = (String)Constants.cs<"c",29982>();
      var10000[124] = (String)Constants.cs<"c",29983>();
      var10000[125] = (String)Constants.cs<"c",29984>();
      var10000[126] = (String)Constants.cs<"c",29985>();
      var10000[127] = (String)Constants.cs<"c",29986>();
      var10000[128] = (String)Constants.cs<"c",29987>();
      var10000[129] = (String)Constants.cs<"c",29988>();
      var10000[130] = (String)Constants.cs<"c",29989>();
      var10000[131] = (String)Constants.cs<"c",29990>();
      var10000[132] = (String)Constants.cs<"c",29991>();
      var10000[133] = (String)Constants.cs<"c",29992>();
      var10000[134] = (String)Constants.cs<"c",29993>();
      var10000[135] = (String)Constants.cs<"c",29994>();
      var10000[136] = (String)Constants.cs<"c",29995>();
      var10000[137] = (String)Constants.cs<"c",29996>();
      var10000[138] = (String)Constants.cs<"c",29997>();
      var10000[139] = (String)Constants.cs<"c",29998>();
      var10000[140] = (String)Constants.cs<"c",29999>();
      var10000[141] = (String)Constants.cs<"c",30000>();
      var10000[142] = (String)Constants.cs<"c",30001>();
      var10000[143] = (String)Constants.cs<"c",30002>();
      var10000[144] = (String)Constants.cs<"c",30003>();
      var10000[145] = (String)Constants.cs<"c",30004>();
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

   private static native Field a(Class var0, String var1, Class var2);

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

            if (var12.getName().equals((String)Constants.cs<"c",30005>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",30006>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",48429>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",30007>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",48430>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",30008>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",30009>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",30010>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",48431>(), 0L);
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
         if (var8 != 222 && var8 != 218 && var8 != 'F' && var8 != 'e') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'd') {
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
            if (var8 == 222) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 218) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'F') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",30011>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",30012>()))
            .append((String)Constants.cs<"c",30013>())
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
            (String)Constants.cs<"c",30014>() + (String)Constants.cs<"c",30015>() + var1 + (String)Constants.cs<"c",30016>() + var2.toString(), var5
         );
      }
   }
}
