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
import net.minecraft.class_1113;
import net.minecraft.class_1799;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_3414;
import net.minecraft.class_368;
import net.minecraft.class_374;
import net.minecraft.class_368.class_369;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class 74 implements class_368 {
   private static final int 5;
   private static final int 6J;
   private static final class_2960 3;
   private static final long 8;
   private static final class_1113 65;
   @NotNull
   private final class_2561 7;
   @Nullable
   private final class_2561 6;
   @Nullable
   private final class_1799 9;
   @Nullable
   private final class_1113 4;
   private final long 1;
   private boolean 2;
   private long 6Z;
   private class_369 0;
   private static final long a = dev.krypton.d.a(2128891144189377209L, -5036736528064861573L, MethodHandles.lookup().lookupClass()).a(70654339277676L);
   private static final long[] b;
   private static final Integer[] c;
   private static final Map d;
   private static final long[] e;
   private static final Long[] f;
   private static final Map g;
   private static final Object[] h = new Object[60];
   private static final String[] i = new String[60];

   private _4/* $VF was: 74*/(1F var1, long var2) {
      var2 = a ^ var2;
      super();
      c<"l">(this, b<"q">((int)Constants.ci<"c",5093>(), (long)Constants.cl<"c",42953>() ^ var2), (long)Constants.cl<"c",42954>(), var2);
      c<"l">(this, c<"Ð">((long)Constants.cl<"c",42955>(), var2), (long)Constants.cl<"c",42956>(), var2);
      this.7 = c<"O">(var1, (long)Constants.cl<"c",42957>(), var2);
      this.6 = c<"O">(var1, (long)Constants.cl<"c",42958>(), var2);
      this.9 = c<"O">(var1, (long)Constants.cl<"c",42959>(), var2);
      this.4 = c<"O">(var1, (long)Constants.cl<"c",42960>(), var2);
      this.1 = c<"O">(var1, (long)Constants.cl<"c",42961>(), var2);
   }

   public class_369 method_61988() {
      long var1 = a ^ (long)Constants.cl<"c",42962>();
      return c<"O">(this, (long)Constants.cl<"c",42963>(), var1);
   }

   public void method_61989(class_374 param1, long param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/74.a J
      // 03: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42964 ]
      // 06: lxor
      // 07: lstore 4
      // 09: invokestatic dev/krypton/1Z.5 ()I
      // 0c: istore 6
      // 0e: aload 0
      // 0f: iload 6
      // 11: ifeq 4a
      // 14: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42965 ]
      // 17: lload 4
      // 19: invokedynamic O (Ljava/lang/Object;JJ)J bsm=dev/krypton/74.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5094 ]
      // 20: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42966 ]
      // 23: lload 4
      // 25: lxor
      // 26: invokedynamic q (IJ)J bsm=dev/krypton/74.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: lcmp
      // 2c: ifne 49
      // 2f: goto 36
      // 32: invokestatic dev/krypton/74.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 35: athrow
      // 36: aload 0
      // 37: lload 2
      // 38: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42967 ]
      // 3b: lload 4
      // 3d: invokedynamic l (Ljava/lang/Object;JJJ)V bsm=dev/krypton/74.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: goto 49
      // 45: invokestatic dev/krypton/74.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 48: athrow
      // 49: aload 0
      // 4a: lload 2
      // 4b: aload 0
      // 4c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42968 ]
      // 4f: lload 4
      // 51: invokedynamic O (Ljava/lang/Object;JJ)J bsm=dev/krypton/74.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: lsub
      // 57: aload 0
      // 58: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42969 ]
      // 5b: lload 4
      // 5d: invokedynamic O (Ljava/lang/Object;JJ)J bsm=dev/krypton/74.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: lcmp
      // 63: iflt 77
      // 66: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42970 ]
      // 69: lload 4
      // 6b: invokedynamic Ð (JJ)Lnet/minecraft/class_368$class_369; bsm=dev/krypton/74.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: goto 81
      // 73: invokestatic dev/krypton/74.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 76: athrow
      // 77: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42971 ]
      // 7a: lload 4
      // 7c: invokedynamic Ð (JJ)Lnet/minecraft/class_368$class_369; bsm=dev/krypton/74.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42972 ]
      // 84: lload 4
      // 86: invokedynamic l (Ljava/lang/Object;Lnet/minecraft/class_368$class_369;JJ)V bsm=dev/krypton/74.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: iload 6
      // 8d: ifeq d6
      // 90: aload 0
      // 91: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42973 ]
      // 94: lload 4
      // 96: invokedynamic O (Ljava/lang/Object;JJ)Z bsm=dev/krypton/74.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b: ifne ee
      // 9e: goto a5
      // a1: invokestatic dev/krypton/74.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // a4: athrow
      // a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42974 ]
      // a8: lload 4
      // aa: invokedynamic Ð (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/74.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42975 ]
      // b2: lload 4
      // b4: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_1144; bsm=dev/krypton/74.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b9: aload 0
      // ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42976 ]
      // bd: lload 4
      // bf: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_1113; bsm=dev/krypton/74.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42977 ]
      // c7: lload 4
      // c9: invokedynamic Ï (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1140$class_11518; bsm=dev/krypton/74.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ce: pop
      // cf: goto d6
      // d2: invokestatic dev/krypton/74.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // d5: athrow
      // d6: aload 0
      // d7: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5095 ]
      // d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42978 ]
      // dc: lload 4
      // de: lxor
      // df: invokedynamic b (IJ)I bsm=dev/krypton/74.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42979 ]
      // e7: lload 4
      // e9: invokedynamic l (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/74.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ee: return
   }

   public void method_1986(class_332 var1, class_327 var2, long var3) {
      long var5 = a ^ (long)Constants.cl<"c",42980>();
      int var7 = 1Z.0();

      int var10000;
      label55: {
         try {
            c<"Ï">(
               var1,
               c<"Ð">((long)Constants.cl<"c",42981>(), var5),
               c<"Ð">((long)Constants.cl<"c",42982>(), var5),
               0,
               0,
               c<"Ï">(this, (long)Constants.cl<"c",42983>(), var5),
               c<"Ï">(this, (long)Constants.cl<"c",42984>(), var5),
               (long)Constants.cl<"c",42985>(),
               var5
            );
            if (c<"O">(this, (long)Constants.cl<"c",42986>(), var5) != null) {
               var10000 = a<"b">((int)Constants.ci<"c",5096>(), (long)Constants.cl<"c",42987>() ^ var5);
               break label55;
            }
         } catch (2Q var13) {
            throw a(var13);
         }

         var10000 = a<"b">((int)Constants.ci<"c",5097>(), (long)Constants.cl<"c",42988>() ^ var5);
      }

      int var8 = var10000;
      var10000 = var7;
      int var9 = a<"b">((int)Constants.ci<"c",5098>(), (long)Constants.cl<"c",42989>() ^ var5);

      label46: {
         label45: {
            label44: {
               try {
                  if (var10000 != 0) {
                     break label45;
                  }

                  if (c<"O">(this, (long)Constants.cl<"c",42990>(), var5) == null) {
                     break label44;
                  }
               } catch (2Q var12) {
                  throw a(var12);
               }

               c<"Ï">(
                  var1,
                  var2,
                  c<"O">(this, (long)Constants.cl<"c",42991>(), var5),
                  var8,
                  a<"b">((int)Constants.ci<"c",5099>(), (long)Constants.cl<"c",42992>() ^ var5),
                  c<"Ð">((long)Constants.cl<"c",42993>(), var5),
                  false,
                  (long)Constants.cl<"c",42994>(),
                  var5
               );
               var9 = a<"b">((int)Constants.ci<"c",5100>(), (long)Constants.cl<"c",42995>() ^ var5);
            }

            try {
               var15 = var1;
               if (var7 != 0) {
                  break label46;
               }

               c<"Ï">(
                  var1,
                  var2,
                  c<"O">(this, (long)Constants.cl<"c",42996>(), var5),
                  var8,
                  var9,
                  c<"Ð">((long)Constants.cl<"c",42997>(), var5),
                  false,
                  (long)Constants.cl<"c",42998>(),
                  var5
               );
            } catch (2Q var11) {
               throw a(var11);
            }
         }

         try {
            if (c<"O">(this, (long)Constants.cl<"c",42999>(), var5) == null) {
               return;
            }

            var15 = var1;
         } catch (2Q var10) {
            throw a(var10);
         }
      }

      c<"Ï">(
         var15,
         c<"O">(this, (long)Constants.cl<"c",43000>(), var5),
         a<"b">((int)Constants.ci<"c",5101>(), (long)Constants.cl<"c",43001>() ^ var5),
         a<"b">((int)Constants.ci<"c",5102>(), (long)Constants.cl<"c",43002>() ^ var5),
         (long)Constants.cl<"c",43003>(),
         var5
      );
   }

   static {
      long var26 = a ^ 10069755747335L;
      long var28 = (var26 ^ 1153112941905682974L) & -1468332140521325828L;
      a();
      Cipher var23;
      Cipher var10000 = var23 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var26 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var24 = 1; var24 < 8; var24++) {
         var10003[var24] = (byte)(var26 << var24 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var25 = var23.doFinal("EÕÛ;ô\u0083\u00006»1d\u0088\u0007Pâ\u001by5\u0097cÜª\u0005\u0086".getBytes("ISO-8859-1"));
      String var41 = a(var25).intern();
      int var10001 = -1;
      String var22 = var41;
      d = new HashMap(13);
      Cipher var11;
      var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var26 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var26 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var17 = new long[15];
      int var14 = 0;
      String var15 = "Evp\u0015|¢K\u0000J,3¦{\u0007m\u001b\u001b\t\u008bE\u000eS\u0088\u0088\u0004Vø+þË?ü£Áç/M¨Ò2\u0015Ñ\r:\u000e\u0018in¦\u0088br¦f\u009eV¶è¬´ç~ãÃ&ùÇBõ_\u000e\u000eT,û+B¢\u0096\u00181\u000bø\nøiJPÃÌ>\u007fßèè\u0093ÿ\u0011Õâ¶¯\u0095¶";
      int var16 = "Evp\u0015|¢K\u0000J,3¦{\u0007m\u001b\u001b\t\u008bE\u000eS\u0088\u0088\u0004Vø+þË?ü£Áç/M¨Ò2\u0015Ñ\r:\u000e\u0018in¦\u0088br¦f\u009eV¶è¬´ç~ãÃ&ùÇBõ_\u000e\u000eT,û+B¢\u0096\u00181\u000bø\nøiJPÃÌ>\u007fßèè\u0093ÿ\u0011Õâ¶¯\u0095¶"
         .length();
      byte var13 = 0;

      label47:
      while (true) {
         var10001 = var13;
         var13 += 8;
         byte[] var18 = var15.substring(var10001, var13).getBytes("ISO-8859-1");
         long[] var32 = var17;
         var10001 = var14++;
         long var43 = (var18[0] & 255L) << 56
            | (var18[1] & 255L) << 48
            | (var18[2] & 255L) << 40
            | (var18[3] & 255L) << 32
            | (var18[4] & 255L) << 24
            | (var18[5] & 255L) << 16
            | (var18[6] & 255L) << 8
            | var18[7] & 255L;
         byte var49 = -1;

         while (true) {
            long var19 = var43;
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
            long var55 = (var21[0] & 255L) << 56
               | (var21[1] & 255L) << 48
               | (var21[2] & 255L) << 40
               | (var21[3] & 255L) << 32
               | (var21[4] & 255L) << 24
               | (var21[5] & 255L) << 16
               | (var21[6] & 255L) << 8
               | var21[7] & 255L;
            switch (var49) {
               case 0:
                  var32[var10001] = var55;
                  if (var13 >= var16) {
                     b = var17;
                     c = new Integer[15];
                     g = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var26 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var26 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[3];
                     int var3 = 0;
                     String var4 = "\u0003s¦¢Pâ\u0082ù\u0015>C«5\u0093CCgËL\u009eó\u001eÜ@";
                     int var5 = "\u0003s¦¢Pâ\u0082ù\u0015>C«5\u0093CCgËL\u009eó\u001eÜ@".length();
                     byte var2 = 0;

                     do {
                        int var39 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var39, var2).getBytes("ISO-8859-1");
                        var39 = var3++;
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
                        var55 = (var10[0] & 255L) << 56
                           | (var10[1] & 255L) << 48
                           | (var10[2] & 255L) << 40
                           | (var10[3] & 255L) << 32
                           | (var10[4] & 255L) << 24
                           | (var10[5] & 255L) << 16
                           | (var10[6] & 255L) << 8
                           | var10[7] & 255L;
                        byte var52 = -1;
                        var6[var39] = var55;
                     } while (var2 < var5);

                     e = var6;
                     f = new Long[3];
                     8 = b<"q">(12150, var26 ^ 7782083676334254828L);
                     int var34 = a<"b">(30766, 2483001903094700357L ^ var26);
                     int var46 = a<"b">(2175, 1056444176594069776L ^ var26);
                     int var53 = a<"b">(13850, 7089793262715885433L ^ var26);
                     Object[] var10006 = new Object[]{null, null, null, null, a<"b">(25024, 4022831623807598752L ^ var26)};
                     var10006[3] = var53;
                     var10006[2] = var46;
                     var10006[1] = var28;
                     var10006[0] = var34;
                     5 = c<"i">(var10006, 6033629784401451202L, var26);
                     int var35 = a<"b">(27199, 8880039313517022045L ^ var26);
                     int var47 = a<"b">(12678, 3348760875609379047L ^ var26);
                     int var54 = a<"b">(12678, 3348760875609379047L ^ var26);
                     var10006 = new Object[]{null, null, null, null, a<"b">(9742, 6125212116560693092L ^ var26)};
                     var10006[3] = var54;
                     var10006[2] = var47;
                     var10006[1] = var28;
                     var10006[0] = var35;
                     6J = c<"i">(var10006, 6033629784401451202L, var26);
                     3 = c<"i">(var22, 6033566635488140233L, var26);
                     65 = c<"i">((class_3414)c<"Ï">(c<"Ð">(6032786752105789756L, var26), 6034329150739698433L, var26), 1.2F, 1.0F, 6033267675182106617L, var26);
                     return;
                  }
                  break;
               default:
                  var32[var10001] = var55;
                  if (var13 < var16) {
                     continue label47;
                  }

                  var15 = "\u0080%ÞTÝ=¤=LÂb/+h/M";
                  var16 = "\u0080%ÞTÝ=¤=LÂb/+h/M".length();
                  var13 = 0;
            }

            byte var38 = var13;
            var13 += 8;
            var18 = var15.substring(var38, var13).getBytes("ISO-8859-1");
            var32 = var17;
            var10001 = var14++;
            var43 = (var18[0] & 255L) << 56
               | (var18[1] & 255L) << 48
               | (var18[2] & 255L) << 40
               | (var18[3] & 255L) << 32
               | (var18[4] & 255L) << 24
               | (var18[5] & 255L) << 16
               | (var18[6] & 255L) << 8
               | var18[7] & 255L;
            var49 = 0;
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
         if ((var5 = (int)Constants.ci<"c",5103>() & var0[var4]) < 192) {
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
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",43004>()) ^ (int)Constants.ci<"c",5104>();
      if (c[var3] == null) {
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
         long var5 = b[var3];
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
         Object[] var9 = (Object[])d.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",25891>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",25892>()),
                  new IvParameterSpec(new byte[8])
               };
               d.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException((String)Constants.cs<"c",25893>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",5105>()) << 24
            | (var10[5] & (int)Constants.ci<"c",5106>()) << 16
            | (var10[6] & (int)Constants.ci<"c",5107>()) << 8
            | var10[7] & (int)Constants.ci<"c",5108>();
         c[var3] = var15;
      }

      return c[var3];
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
            (String)Constants.cs<"c",25894>() + (String)Constants.cs<"c",25895>() + var1 + (String)Constants.cs<"c",25896>() + var2.toString(), var5
         );
      }
   }

   private static long b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",43005>()) ^ (int)Constants.ci<"c",5109>();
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
                  Cipher.getInstance((String)Constants.cs<"c",25897>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",25898>()),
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
            throw new RuntimeException((String)Constants.cs<"c",25899>(), var14);
         }

         long var15 = (var10[0] & (long)Constants.cl<"c",43006>()) << 56
            | (var10[1] & (long)Constants.cl<"c",43007>()) << 48
            | (var10[2] & (long)Constants.cl<"c",43008>()) << 40
            | (var10[3] & (long)Constants.cl<"c",43009>()) << 32
            | (var10[4] & (long)Constants.cl<"c",43010>()) << 24
            | (var10[5] & (long)Constants.cl<"c",43011>()) << 16
            | (var10[6] & (long)Constants.cl<"c",43012>()) << 8
            | var10[7] & (long)Constants.cl<"c",43013>();
         f[var3] = var15;
      }

      return f[var3];
   }

   private static long b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = b(var4, var5);
      MethodHandle var9 = MethodHandles.constant(long.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var9, 0, int.class, long.class));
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
            (String)Constants.cs<"c",25900>() + (String)Constants.cs<"c",25901>() + var1 + (String)Constants.cs<"c",25902>() + var2.toString(), var5
         );
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      } else {
         Object var5 = h[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 22;
               case 1 -> 34;
               case 2 -> 46;
               case 3 -> 54;
               case 4 -> 43;
               case 5 -> 60;
               case 6 -> 23;
               case 7 -> 17;
               case 8 -> 9;
               case 9 -> 0;
               case 10 -> 6;
               case 11 -> 21;
               case 12 -> 11;
               case 13 -> 15;
               case 14 -> 36;
               case 15 -> 8;
               case 16 -> 49;
               case 17 -> 2;
               case 18 -> 58;
               case 19 -> 13;
               case 20 -> 50;
               case 21 -> 18;
               case 22 -> 41;
               case 23 -> 28;
               case 24 -> 52;
               case 25 -> 12;
               case 26 -> 25;
               case 27 -> 53;
               case 28 -> 27;
               case 29 -> 39;
               case 30 -> 57;
               case 31 -> 24;
               case 32 -> 33;
               case 33 -> 37;
               case 34 -> 20;
               case 35 -> 3;
               case 36 -> 31;
               case 37 -> 1;
               case 38 -> 55;
               case 39 -> 26;
               case 40 -> 45;
               case 41 -> 7;
               case 42 -> 38;
               case 43 -> 59;
               case 44 -> 4;
               case 45 -> 40;
               case 46 -> 44;
               case 47 -> 47;
               case 48 -> 32;
               case 49 -> 51;
               case 50 -> 14;
               case 51 -> 19;
               case 52 -> 48;
               case 53 -> 62;
               case 54 -> 5;
               case 55 -> 63;
               case 56 -> 35;
               case 57 -> 16;
               case 58 -> 10;
               case 59 -> 56;
               case 60 -> 42;
               case 61 -> 61;
               case 62 -> 29;
               default -> 30;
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

            i[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      Object[] var10000 = h;
      h[0] = (String)Constants.cs<"c",25903>();
      var10000[1] = (String)Constants.cs<"c",25904>();
      var10000[2] = long.class;
      i[2] = (String)Constants.cs<"c",25905>();
      var10000[3] = (String)Constants.cs<"c",25906>();
      var10000[4] = (String)Constants.cs<"c",25907>();
      var10000[5] = (String)Constants.cs<"c",25908>();
      var10000[6] = (String)Constants.cs<"c",25909>();
      var10000[7] = (String)Constants.cs<"c",25910>();
      var10000[8] = (String)Constants.cs<"c",25911>();
      var10000[9] = int.class;
      i[9] = (String)Constants.cs<"c",25912>();
      var10000[10] = (String)Constants.cs<"c",25913>();
      var10000[11] = (String)Constants.cs<"c",25914>();
      var10000[12] = (String)Constants.cs<"c",25915>();
      var10000[13] = (String)Constants.cs<"c",25916>();
      var10000[14] = (String)Constants.cs<"c",25917>();
      var10000[15] = (String)Constants.cs<"c",25918>();
      var10000[16] = float.class;
      i[16] = (String)Constants.cs<"c",25919>();
      var10000[17] = (String)Constants.cs<"c",25920>();
      var10000[18] = (String)Constants.cs<"c",25921>();
      var10000[19] = (String)Constants.cs<"c",25922>();
      var10000[20] = boolean.class;
      i[20] = (String)Constants.cs<"c",25923>();
      var10000[21] = (String)Constants.cs<"c",25924>();
      var10000[22] = (String)Constants.cs<"c",25925>();
      var10000[23] = (String)Constants.cs<"c",25926>();
      var10000[24] = (String)Constants.cs<"c",25927>();
      var10000[25] = void.class;
      i[25] = (String)Constants.cs<"c",25928>();
      var10000[26] = (String)Constants.cs<"c",25929>();
      var10000[27] = (String)Constants.cs<"c",25930>();
      var10000[28] = (String)Constants.cs<"c",25931>();
      var10000[29] = (String)Constants.cs<"c",25932>();
      var10000[30] = (String)Constants.cs<"c",25933>();
      var10000[31] = (String)Constants.cs<"c",25934>();
      var10000[32] = (String)Constants.cs<"c",25935>();
      var10000[33] = (String)Constants.cs<"c",25936>();
      var10000[34] = (String)Constants.cs<"c",25937>();
      var10000[35] = (String)Constants.cs<"c",25938>();
      var10000[36] = (String)Constants.cs<"c",25939>();
      var10000[37] = (String)Constants.cs<"c",25940>();
      var10000[38] = (String)Constants.cs<"c",25941>();
      var10000[39] = (String)Constants.cs<"c",25942>();
      var10000[40] = (String)Constants.cs<"c",25943>();
      var10000[41] = (String)Constants.cs<"c",25944>();
      var10000[42] = (String)Constants.cs<"c",25945>();
      var10000[43] = (String)Constants.cs<"c",25946>();
      var10000[44] = (String)Constants.cs<"c",25947>();
      var10000[45] = (String)Constants.cs<"c",25948>();
      var10000[46] = (String)Constants.cs<"c",25949>();
      var10000[47] = (String)Constants.cs<"c",25950>();
      var10000[48] = (String)Constants.cs<"c",25951>();
      var10000[49] = (String)Constants.cs<"c",25952>();
      var10000[50] = (String)Constants.cs<"c",25953>();
      var10000[51] = (String)Constants.cs<"c",25954>();
      var10000[52] = (String)Constants.cs<"c",25955>();
      var10000[53] = (String)Constants.cs<"c",25956>();
      var10000[54] = (String)Constants.cs<"c",25957>();
      var10000[55] = (String)Constants.cs<"c",25958>();
      var10000[56] = (String)Constants.cs<"c",25959>();
      var10000[57] = (String)Constants.cs<"c",25960>();
      var10000[58] = (String)Constants.cs<"c",25961>();
      var10000[59] = (String)Constants.cs<"c",25962>();
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4]);
            h[var4] = var5;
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               h[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     h[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",25963>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",25964>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",43014>(), 0L);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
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
               h[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",25965>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",43015>(), 0L);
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
                     h[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",25966>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",25967>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",25968>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",43016>(), 0L);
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
         if (var8 != 'O' && var8 != 'l' && var8 != 208 && var8 != 219) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 207) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'i') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'O') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'l') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 208) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",25969>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",25970>()))
            .append((String)Constants.cs<"c",25971>())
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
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
            (String)Constants.cs<"c",25972>() + (String)Constants.cs<"c",25973>() + var1 + (String)Constants.cs<"c",25974>() + var2.toString(), var5
         );
      }
   }
}
