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

public class 8V extends 0L {
   private final 4T 9;
   private static final 2l 0d;
   private static final int 1;
   private static final int 7;
   private final 2l 8;
   private static final long a = dev.krypton.d.a(-5400584548912797162L, 727460264638269197L, MethodHandles.lookup().lookupClass()).a(191635340439809L);
   private static final long[] d;
   private static final Integer[] e;
   private static final Map f = new HashMap(13);
   private static final Object[] j = new Object[53];
   private static final String[] k = new String[53];

   public _V/* $VF was: 8V*/(long var1, 5M var3, 4q var4, int var5) {
      var1 = a ^ var1;
      long var6 = (var1 ^ (long)Constants.cl<"c",46400>()) & (long)Constants.cl<"c",46401>();
      long var10001 = (var1 ^ (long)Constants.cl<"c",46402>()) & (long)Constants.cl<"c",46403>();
      int var8 = (int)(var10001 >>> 48);
      int var9 = (int)(var10001 << 16 >>> 48);
      int var10 = (int)(var10001 << 32 >>> 32);
      super(var3, var4, var6, var5);
      this.8 = new 2l((short)var8, (char)var9, var10);
      this.9 = (4T)var4;
   }

   @Override
   protected void _/* $VF was: 7*/(Object[] var1) {
      3h var2 = (3h)var1[0];
      long var3 = (Long)var1[3];
      long var5 = (var3 ^ (long)Constants.cl<"c",46404>()) & (long)Constants.cl<"c",46405>();
      long var7 = (var3 ^ (long)Constants.cl<"c",46406>()) & (long)Constants.cl<"c",46407>();
      long var9 = (var3 ^ (long)Constants.cl<"c",46408>()) & (long)Constants.cl<"c",46409>();
      long var11 = (var3 ^ (long)Constants.cl<"c",46410>()) & (long)Constants.cl<"c",46411>();
      long var13 = (var3 ^ (long)Constants.cl<"c",46412>()) & (long)Constants.cl<"c",46413>();
      long var15 = (var3 ^ (long)Constants.cl<"c",46414>()) & (long)Constants.cl<"c",46415>();
      long var17 = (var3 ^ (long)Constants.cl<"c",46416>()) & (long)Constants.cl<"c",46417>();
      long var19 = (var3 ^ (long)Constants.cl<"c",46418>()) & (long)Constants.cl<"c",46419>();
      long var21 = (var3 ^ (long)Constants.cl<"c",46420>()) & (long)Constants.cl<"c",46421>();
      long var23 = (var3 ^ (long)Constants.cl<"c",46422>()) & (long)Constants.cl<"c",46423>();
      long var25 = (var3 ^ (long)Constants.cl<"c",46424>()) & (long)Constants.cl<"c",46425>();
      long var27 = (var3 ^ (long)Constants.cl<"c",46426>()) & (long)Constants.cl<"c",46427>();
      long var29 = (var3 ^ (long)Constants.cl<"c",46428>()) & (long)Constants.cl<"c",46429>();
      int var31 = c<"Ê">(this, new Object[]{var21}, (long)Constants.cl<"c",46430>(), var3)
         + c<"Ê">(this, new Object[]{var27}, (long)Constants.cl<"c",46431>(), var3)
         + c<"a">(this, (long)Constants.cl<"c",46432>(), var3);
      int var32 = var31 + c<"Ê">(this, new Object[]{var29}, (long)Constants.cl<"c",46433>(), var3) / 2;
      Object[] var10006 = new Object[]{
         null,
         c<"Ê">(this, new Object[]{var9}, (long)Constants.cl<"c",46434>(), var3),
         (double)(
            c<"Ê">(this, new Object[]{var23}, (long)Constants.cl<"c",46435>(), var3)
               - a<"r">((int)Constants.ci<"c",5456>(), (long)Constants.cl<"c",46436>() ^ var3)
         )
      };
      var10006[0] = var17;
      String var10001 = c<"Ê">(var2, var10006, (long)Constants.cl<"c",46437>(), var3);
      double var10002 = c<"Ê">(this, new Object[]{var11}, (long)Constants.cl<"c",46438>(), var3)
         + a<"r">((int)Constants.ci<"c",5457>(), (long)Constants.cl<"c",46439>() ^ var3);
      double var10004 = var31;
      Object[] var10008 = new Object[]{null, null, (double)c<"Ê">(this, new Object[]{var29}, (long)Constants.cl<"c",46440>(), var3)};
      var10008[1] = var5;
      var10008[0] = var10004;
      double var10003 = c<"Ê">(var2, var10008, (long)Constants.cl<"c",46441>(), var3);
      Object[] var10007 = new Object[]{null, null, null, var7, c<"º">((long)Constants.cl<"c",46442>(), var3)};
      var10007[2] = var10003;
      var10007[1] = var10002;
      var10007[0] = var10001;
      c<"Ê">(var2, var10007, (long)Constants.cl<"c",46443>(), var3);
      2l var33 = c<"Ê">(c<"a">(this, (long)Constants.cl<"c",46444>(), var3), new Object[]{var19}, (long)Constants.cl<"c",46445>(), var3);
      int var34 = c<"Ê">(this, new Object[]{var11}, (long)Constants.cl<"c",46446>(), var3)
         + c<"Ê">(this, new Object[]{var23}, (long)Constants.cl<"c",46447>(), var3)
         - a<"r">((int)Constants.ci<"c",5458>(), (long)Constants.cl<"c",46448>() ^ var3)
         - a<"r">((int)Constants.ci<"c",5459>(), (long)Constants.cl<"c",46449>() ^ var3);
      int var35 = var32 - a<"r">((int)Constants.ci<"c",5460>(), (long)Constants.cl<"c",46450>() ^ var3);
      2l var36 = c<"º">((long)Constants.cl<"c",46451>(), var3);
      var10002 = var34;
      var10003 = var35;
      var10004 = var34 + a<"r">((int)Constants.ci<"c",5461>(), (long)Constants.cl<"c",46452>() ^ var3);
      double var45 = var35 + a<"r">((int)Constants.ci<"c",5462>(), (long)Constants.cl<"c",46453>() ^ var3);
      Object[] var10009 = new Object[]{null, null, null, null, null, null, (double)Constants.cd<"c",2625>()};
      var10009[5] = var45;
      var10009[4] = var25;
      var10009[3] = var10004;
      var10009[2] = var10003;
      var10009[1] = var10002;
      var10009[0] = var36;
      c<"Ê">(var2, var10009, (long)Constants.cl<"c",46454>(), var3);
      2l var37 = c<"Ê">(c<"a">(this, (long)Constants.cl<"c",46455>(), var3), new Object[]{var33, var13}, (long)Constants.cl<"c",46456>(), var3);
      Object[] var10005 = new Object[]{null, a<"r">((int)Constants.ci<"c",5463>(), (long)Constants.cl<"c",46457>() ^ var3)};
      var10005[0] = var15;
      2l var38 = c<"Ê">(var37, var10005, (long)Constants.cl<"c",46458>(), var3);
      var10002 = var34 + 2;
      var10003 = var35 + 2;
      var10004 = var34 + a<"r">((int)Constants.ci<"c",5464>(), (long)Constants.cl<"c",46459>() ^ var3) - 2;
      double var46 = var35 + a<"r">((int)Constants.ci<"c",5465>(), (long)Constants.cl<"c",46460>() ^ var3) - 2;
      var10009 = new Object[]{null, null, null, null, null, null, (double)Constants.cd<"c",2626>()};
      var10009[5] = var46;
      var10009[4] = var25;
      var10009[3] = var10004;
      var10009[2] = var10003;
      var10009[1] = var10002;
      var10009[0] = var38;
      c<"Ê">(var2, var10009, (long)Constants.cl<"c",46461>(), var3);
   }

   @Override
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
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast net/minecraft/class_11909
      // 007: astore 4
      // 009: dup
      // 00a: bipush 0
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: dup
      // 014: bipush 2
      // 015: aaload
      // 016: checkcast java/lang/Boolean
      // 019: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 01c: istore 5
      // 01e: pop
      // 01f: lload 2
      // 020: dup2
      // 021: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46462 ]
      // 024: lxor
      // 025: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46463 ]
      // 028: land
      // 029: lstore 6
      // 02b: dup2
      // 02c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46464 ]
      // 02f: lxor
      // 030: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46465 ]
      // 033: land
      // 034: lstore 8
      // 036: dup2
      // 037: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46466 ]
      // 03a: lxor
      // 03b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46467 ]
      // 03e: land
      // 03f: lstore 10
      // 041: pop2
      // 042: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 045: astore 12
      // 047: aload 0
      // 048: aload 12
      // 04a: ifnull 0dd
      // 04d: aload 4
      // 04f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46468 ]
      // 052: lload 2
      // 053: invokedynamic Ê (Ljava/lang/Object;JJ)D bsm=dev/krypton/8V.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: lload 6
      // 05a: dup2_x2
      // 05b: pop2
      // 05c: aload 4
      // 05e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46469 ]
      // 061: lload 2
      // 062: invokedynamic Ê (Ljava/lang/Object;JJ)D bsm=dev/krypton/8V.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: bipush 3
      // 068: anewarray 126
      // 06b: dup_x2
      // 06c: dup_x2
      // 06d: pop
      // 06e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 071: bipush 2
      // 072: swap
      // 073: aastore
      // 074: dup_x2
      // 075: dup_x2
      // 076: pop
      // 077: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 07a: bipush 1
      // 07b: swap
      // 07c: aastore
      // 07d: dup_x2
      // 07e: dup_x2
      // 07f: pop
      // 080: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 083: bipush 0
      // 084: swap
      // 085: aastore
      // 086: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46470 ]
      // 089: lload 2
      // 08a: invokedynamic Ê (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/8V.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: ifeq 0dc
      // 092: goto 099
      // 095: invokestatic dev/krypton/8V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 098: athrow
      // 099: aload 4
      // 09b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46471 ]
      // 09e: lload 2
      // 09f: invokedynamic Ê (Ljava/lang/Object;JJ)I bsm=dev/krypton/8V.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: ifne 0dc
      // 0a7: goto 0ae
      // 0aa: invokestatic dev/krypton/8V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ad: athrow
      // 0ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46472 ]
      // 0b1: lload 2
      // 0b2: invokedynamic º (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/8V.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: new dev/krypton/37
      // 0ba: dup
      // 0bb: aload 0
      // 0bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46473 ]
      // 0bf: lload 2
      // 0c0: invokedynamic a (Ljava/lang/Object;JJ)Ldev/krypton/4T; bsm=dev/krypton/8V.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: lload 8
      // 0c7: dup2_x1
      // 0c8: pop2
      // 0c9: invokespecial dev/krypton/37.<init> (JLdev/krypton/4T;)V
      // 0cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46474 ]
      // 0cf: lload 2
      // 0d0: invokedynamic Ê (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/8V.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: goto 0dc
      // 0d8: invokestatic dev/krypton/8V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0db: athrow
      // 0dc: aload 0
      // 0dd: lload 10
      // 0df: aload 4
      // 0e1: iload 5
      // 0e3: bipush 3
      // 0e4: anewarray 126
      // 0e7: dup_x1
      // 0e8: swap
      // 0e9: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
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
      // 0fd: invokespecial dev/krypton/0L.2 ([Ljava/lang/Object;)V
      // 100: return
   }

   static {
      long var11 = a ^ 57298230976667L;
      long var13 = (var11 ^ 147620475200803239L) & 1004647894518331775L;
      b();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[12];
      int var3 = 0;
      String var4 = "Z\u001fboÎ¼\u009e9Ç/;\n¡\u001fç)\u009c\u0019Ðe[QsøIJ\r\u009aÛZJÚ\rö f\u0001Ý¨!zþU\u008b\u009b\u0085³þ\"K\n\u0006\u0015¢\u007f\u0090k%U\"x<\u009eçÉ\u0001\u0004[ó\u0005'@\u0092`¼{2A~¿";
      int var5 = "Z\u001fboÎ¼\u009e9Ç/;\n¡\u001fç)\u009c\u0019Ðe[QsøIJ\r\u009aÛZJÚ\rö f\u0001Ý¨!zþU\u008b\u009b\u0085³þ\"K\n\u0006\u0015¢\u007f\u0090k%U\"x<\u009eçÉ\u0001\u0004[ó\u0005'@\u0092`¼{2A~¿"
         .length();
      byte var2 = 0;

      label23:
      while (true) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var16 = var6;
         var10001 = var3++;
         long var19 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var21 = -1;

         while (true) {
            long var8 = var19;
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
            long var23 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var21) {
               case 0:
                  var16[var10001] = var23;
                  if (var2 >= var5) {
                     d = var6;
                     e = new Integer[12];
                     1 = a<"r">(18337, var11 ^ 4767039214542349490L);
                     7 = a<"r">(13765, var11 ^ 3513659043179632346L);
                     0d = new 2l(
                        a<"r">(8662, 3967983451802862283L ^ var11),
                        a<"r">(2931, 6809410812650236013L ^ var11),
                        a<"r">(3987, 6739748733818580101L ^ var11),
                        a<"r">(13536, 7819774996555831285L ^ var11),
                        var13
                     );
                     return;
                  }
                  break;
               default:
                  var16[var10001] = var23;
                  if (var2 < var5) {
                     continue label23;
                  }

                  var4 = "9hSoCMæz\u00adä½\u008b4\u000f\u0010>";
                  var5 = "9hSoCMæz\u00adä½\u008b4\u000f\u0010>".length();
                  var2 = 0;
            }

            byte var18 = var2;
            var2 += 8;
            var7 = var4.substring(var18, var2).getBytes("ISO-8859-1");
            var16 = var6;
            var10001 = var3++;
            var19 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var21 = 0;
         }
      }
   }

   private static 2Q a(2Q var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",46475>()) ^ (int)Constants.ci<"c",5466>();
      if (e[var3] == null) {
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
         long var5 = d[var3];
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
         Object[] var9 = (Object[])f.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",28417>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",28418>()),
                  new IvParameterSpec(new byte[8])
               };
               f.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException((String)Constants.cs<"c",28419>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",5467>()) << 24
            | (var10[5] & (int)Constants.ci<"c",5468>()) << 16
            | (var10[6] & (int)Constants.ci<"c",5469>()) << 8
            | var10[7] & (int)Constants.ci<"c",5470>();
         e[var3] = var15;
      }

      return e[var3];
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
            (String)Constants.cs<"c",28420>() + (String)Constants.cs<"c",28421>() + var1 + (String)Constants.cs<"c",28422>() + var2.toString(), var5
         );
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (k[var4] != null) {
         return var4;
      } else {
         Object var5 = j[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 1;
               case 1 -> 5;
               case 2 -> 6;
               case 3 -> 18;
               case 4 -> 56;
               case 5 -> 46;
               case 6 -> 25;
               case 7 -> 55;
               case 8 -> 33;
               case 9 -> 16;
               case 10 -> 37;
               case 11 -> 22;
               case 12 -> 4;
               case 13 -> 3;
               case 14 -> 39;
               case 15 -> 48;
               case 16 -> 52;
               case 17 -> 30;
               case 18 -> 51;
               case 19 -> 43;
               case 20 -> 42;
               case 21 -> 59;
               case 22 -> 49;
               case 23 -> 9;
               case 24 -> 31;
               case 25 -> 34;
               case 26 -> 28;
               case 27 -> 0;
               case 28 -> 10;
               case 29 -> 27;
               case 30 -> 26;
               case 31 -> 41;
               case 32 -> 47;
               case 33 -> 40;
               case 34 -> 12;
               case 35 -> 61;
               case 36 -> 35;
               case 37 -> 53;
               case 38 -> 32;
               case 39 -> 57;
               case 40 -> 23;
               case 41 -> 24;
               case 42 -> 8;
               case 43 -> 62;
               case 44 -> 13;
               case 45 -> 7;
               case 46 -> 29;
               case 47 -> 17;
               case 48 -> 20;
               case 49 -> 2;
               case 50 -> 21;
               case 51 -> 63;
               case 52 -> 15;
               case 53 -> 60;
               case 54 -> 45;
               case 55 -> 44;
               case 56 -> 11;
               case 57 -> 38;
               case 58 -> 54;
               case 59 -> 19;
               case 60 -> 36;
               case 61 -> 58;
               case 62 -> 14;
               default -> 50;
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

            k[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      Object[] var10000 = j;
      j[0] = (String)Constants.cs<"c",28423>();
      var10000[1] = (String)Constants.cs<"c",28424>();
      var10000[2] = int.class;
      k[2] = (String)Constants.cs<"c",28425>();
      var10000[3] = (String)Constants.cs<"c",28426>();
      var10000[4] = (String)Constants.cs<"c",28427>();
      var10000[5] = void.class;
      k[5] = (String)Constants.cs<"c",28428>();
      var10000[6] = (String)Constants.cs<"c",28429>();
      var10000[7] = (String)Constants.cs<"c",28430>();
      var10000[8] = (String)Constants.cs<"c",28431>();
      var10000[9] = (String)Constants.cs<"c",28432>();
      var10000[10] = (String)Constants.cs<"c",28433>();
      var10000[11] = (String)Constants.cs<"c",28434>();
      var10000[12] = (String)Constants.cs<"c",28435>();
      var10000[13] = (String)Constants.cs<"c",28436>();
      var10000[14] = (String)Constants.cs<"c",28437>();
      var10000[15] = double.class;
      k[15] = (String)Constants.cs<"c",28438>();
      var10000[16] = (String)Constants.cs<"c",28439>();
      var10000[17] = (String)Constants.cs<"c",28440>();
      var10000[18] = (String)Constants.cs<"c",28441>();
      var10000[19] = (String)Constants.cs<"c",28442>();
      var10000[20] = (String)Constants.cs<"c",28443>();
      var10000[21] = (String)Constants.cs<"c",28444>();
      var10000[22] = (String)Constants.cs<"c",28445>();
      var10000[23] = (String)Constants.cs<"c",28446>();
      var10000[24] = (String)Constants.cs<"c",28447>();
      var10000[25] = (String)Constants.cs<"c",28448>();
      var10000[26] = (String)Constants.cs<"c",28449>();
      var10000[27] = boolean.class;
      k[27] = (String)Constants.cs<"c",28450>();
      var10000[28] = (String)Constants.cs<"c",28451>();
      var10000[29] = (String)Constants.cs<"c",28452>();
      var10000[30] = (String)Constants.cs<"c",28453>();
      var10000[31] = (String)Constants.cs<"c",28454>();
      var10000[32] = (String)Constants.cs<"c",28455>();
      var10000[33] = (String)Constants.cs<"c",28456>();
      var10000[34] = (String)Constants.cs<"c",28457>();
      var10000[35] = (String)Constants.cs<"c",28458>();
      var10000[36] = (String)Constants.cs<"c",28459>();
      var10000[37] = (String)Constants.cs<"c",28460>();
      var10000[38] = (String)Constants.cs<"c",28461>();
      var10000[39] = (String)Constants.cs<"c",28462>();
      var10000[40] = (String)Constants.cs<"c",28463>();
      var10000[41] = (String)Constants.cs<"c",28464>();
      var10000[42] = (String)Constants.cs<"c",28465>();
      var10000[43] = (String)Constants.cs<"c",28466>();
      var10000[44] = (String)Constants.cs<"c",28467>();
      var10000[45] = (String)Constants.cs<"c",28468>();
      var10000[46] = (String)Constants.cs<"c",28469>();
      var10000[47] = (String)Constants.cs<"c",28470>();
      var10000[48] = (String)Constants.cs<"c",28471>();
      var10000[49] = (String)Constants.cs<"c",28472>();
      var10000[50] = (String)Constants.cs<"c",28473>();
      var10000[51] = (String)Constants.cs<"c",28474>();
      var10000[52] = (String)Constants.cs<"c",28475>();
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = j[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4]);
            j[var4] = var5;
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = k[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               j[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     j[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",28476>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",28477>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",46476>(), 0L);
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = k[var4];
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
               j[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",28478>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",46477>(), 0L);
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
                     j[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",28479>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",28480>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",28481>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",46478>(), 0L);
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
         if (var8 != 'a' && var8 != 'w' && var8 != 186 && var8 != 't') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 202) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'i') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'a') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'w') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 186) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",28482>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",28483>()))
            .append((String)Constants.cs<"c",28484>())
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
            (String)Constants.cs<"c",28485>() + (String)Constants.cs<"c",28486>() + var1 + (String)Constants.cs<"c",28487>() + var2.toString(), var5
         );
      }
   }
}
