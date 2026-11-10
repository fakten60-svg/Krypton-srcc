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
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_437;

public class 87 extends 0L {
   private static final 2l 0d;
   private static final 2l 2;
   private static final float 0_ = 4.0F;
   private final 4h 0;
   private static final long a = dev.krypton.d.a(5567262031939804983L, 1497927067055174364L, MethodHandles.lookup().lookupClass()).a(264185461931509L);
   private static final long[] d;
   private static final Integer[] e;
   private static final Map f = new HashMap(13);
   private static final Object[] j = new Object[75];
   private static final String[] k = new String[75];

   public _7/* $VF was: 87*/(long var1, 5M var3, 4q var4, int var5) {
      var1 = a ^ var1;
      long var6 = (var1 ^ (long)Constants.cl<"c",45484>()) & (long)Constants.cl<"c",45485>();
      super(var3, var4, var6, var5);
      this.0 = (4h)var4;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   protected void _/* $VF was: 7*/(Object[] var1) {
      3h var4 = (3h)var1[0];
      long var2 = (Long)var1[3];
      long var5 = (var2 ^ (long)Constants.cl<"c",45486>()) & (long)Constants.cl<"c",45487>();
      long var7 = (var2 ^ (long)Constants.cl<"c",45488>()) & (long)Constants.cl<"c",45489>();
      long var9 = (var2 ^ (long)Constants.cl<"c",45490>()) & (long)Constants.cl<"c",45491>();
      long var11 = (var2 ^ (long)Constants.cl<"c",45492>()) & (long)Constants.cl<"c",45493>();
      long var13 = (var2 ^ (long)Constants.cl<"c",45494>()) & (long)Constants.cl<"c",45495>();
      long var15 = (var2 ^ (long)Constants.cl<"c",45496>()) & (long)Constants.cl<"c",45497>();
      long var10001 = (var2 ^ (long)Constants.cl<"c",45498>()) & (long)Constants.cl<"c",45499>();
      int var17 = (int)(var10001 >>> 32);
      int var18 = (int)(var10001 << 32 >>> 48);
      int var19 = (int)(var10001 << 48 >>> 48);
      long var20 = (var2 ^ (long)Constants.cl<"c",45500>()) & (long)Constants.cl<"c",45501>();
      long var22 = (var2 ^ (long)Constants.cl<"c",45502>()) & (long)Constants.cl<"c",45503>();
      long var24 = (var2 ^ (long)Constants.cl<"c",45504>()) & (long)Constants.cl<"c",45505>();
      long var26 = (var2 ^ (long)Constants.cl<"c",45506>()) & (long)Constants.cl<"c",45507>();
      long var28 = (var2 ^ (long)Constants.cl<"c",45508>()) & (long)Constants.cl<"c",45509>();
      long var30 = (var2 ^ (long)Constants.cl<"c",45510>()) & (long)Constants.cl<"c",45511>();
      int var36 = c<"B">(this, new Object[]{var20}, (long)Constants.cl<"c",45512>(), var2)
         + a<"s">((int)Constants.ci<"c",5378>(), (long)Constants.cl<"c",45513>() ^ var2);
      int var37 = c<"B">(this, new Object[]{var24}, (long)Constants.cl<"c",45514>(), var2)
         + c<"B">(this, new Object[]{var28}, (long)Constants.cl<"c",45515>(), var2)
         + c<"Ü">(this, (long)Constants.cl<"c",45516>(), var2)
         + c<"B">(this, new Object[]{var30}, (long)Constants.cl<"c",45517>(), var2) / 2;
      String[] var10000 = 38.9();
      Object[] var10007 = new Object[]{
         null,
         c<"B">(this, new Object[]{var13}, (long)Constants.cl<"c",45518>(), var2),
         (double)(
            c<"B">(this, new Object[]{var26}, (long)Constants.cl<"c",45519>(), var2)
               - a<"s">((int)Constants.ci<"c",5379>(), (long)Constants.cl<"c",45520>() ^ var2)
         )
      };
      var10007[0] = var22;
      String var10002 = c<"B">(var4, var10007, (long)Constants.cl<"c",45521>(), var2);
      double var10003 = var36;
      double var10005 = var37 - c<"B">(this, new Object[]{var30}, (long)Constants.cl<"c",45522>(), var2) / (double)Constants.cd<"c",2569>();
      Object[] var10009 = new Object[]{null, null, (double)c<"B">(this, new Object[]{var30}, (long)Constants.cl<"c",45523>(), var2)};
      var10009[1] = var5;
      var10009[0] = var10005;
      double var10004 = c<"B">(var4, var10009, (long)Constants.cl<"c",45524>(), var2);
      Object[] var10008 = new Object[]{null, null, null, var9, c<"ÿ">((long)Constants.cl<"c",45525>(), var2)};
      var10008[2] = var10004;
      var10008[1] = var10003;
      var10008[0] = var10002;
      c<"B">(var4, var10008, (long)Constants.cl<"c",45526>(), var2);
      double var38 = c<"B">(this, new Object[]{var20}, (long)Constants.cl<"c",45527>(), var2)
         + c<"B">(this, new Object[]{var26}, (long)Constants.cl<"c",45528>(), var2)
         - a<"s">((int)Constants.ci<"c",5380>(), (long)Constants.cl<"c",45529>() ^ var2);
      int var40 = a<"s">((int)Constants.ci<"c",5381>(), (long)Constants.cl<"c",45530>() ^ var2);
      int var41 = var37 - var40 / 2;
      2l var54 = c<"ÿ">((long)Constants.cl<"c",45531>(), var2);
      var10005 = var41;
      double var10006 = var38 + var40;
      double var58 = var41 + var40;
      double var60 = (double)Constants.cd<"c",2570>();
      double var63 = (double)Constants.cd<"c",2571>();
      double var10010 = (double)Constants.cd<"c",2572>();
      Object[] var10013 = new Object[]{null, null, null, null, null, null, null, null, null, (double)Constants.cd<"c",2573>()};
      var10013[8] = var10010;
      var10013[7] = var63;
      var10013[6] = var60;
      var10013[5] = var58;
      var10013[4] = var10006;
      var10013[3] = var10005;
      var10013[2] = var38;
      var10013[1] = var54;
      var10013[0] = var7;
      c<"B">(var4, var10013, (long)Constants.cl<"c",45532>(), var2);
      String[] var35 = var10000;
      class_1792 var42 = c<"B">(c<"Ü">(this, (long)Constants.cl<"c",45533>(), var2), new Object[]{var15}, (long)Constants.cl<"c",45534>(), var2);

      label45: {
         label44: {
            label43: {
               label42: {
                  try {
                     var48 = var42;
                     if (var35 == null) {
                        break label42;
                     }

                     if (var42 == null) {
                        break label43;
                     }
                  } catch (2Q var47) {
                     throw a(var47);
                  }

                  var48 = var42;
               }

               if (var48 != c<"ÿ">((long)Constants.cl<"c",45535>(), var2)) {
                  var49 = var4;
                  if (var2 > (long)Constants.cl<"c",45536>()) {
                     break label44;
                  }

                  class_1799 var50 = new class_1799(var42);
                  int var52 = (int)(var38 + (double)Constants.cd<"c",2574>());
                  int var32 = var41 + 3;
                  int var33 = var52;
                  class_1799 var34 = var50;

                  try {
                     var10008 = new Object[]{null, null, null, null, null, var19};
                     var10008[4] = var18;
                     var10008[3] = var32;
                     var10008[2] = var33;
                     var10008[1] = var34;
                     var10008[0] = var17;
                     c<"B">(var49, var10008, (long)Constants.cl<"c",45537>(), var2);
                     if (var35 != null) {
                        break label45;
                     }
                  } catch (2Q var46) {
                     throw a(var46);
                  }
               }
            }

            try {
               var49 = var4;
            } catch (2Q var45) {
               throw a(var45);
            }
         }

         try {
            String var51 = (String)Constants.cs<"c",27861>();
            double var53 = var38
               + var40 / 2
               - c<"B">(var4, new Object[]{var11, (String)Constants.cs<"c",27862>()}, (long)Constants.cl<"c",45538>(), var2) / (double)Constants.cd<"c",2575>();
            var10004 = var41;
            var10008 = new Object[]{null, null, (double)var40};
            var10008[1] = var5;
            var10008[0] = var10004;
            var10003 = c<"B">(var4, var10008, (long)Constants.cl<"c",45539>(), var2);
            var10007 = new Object[]{null, null, null, var9, c<"ÿ">((long)Constants.cl<"c",45540>(), var2)};
            var10007[2] = var10003;
            var10007[1] = var53;
            var10007[0] = var51;
            c<"B">(var49, var10007, (long)Constants.cl<"c",45541>(), var2);
         } catch (2Q var44) {
            throw a(var44);
         }
      }

      try {
         ;
      } catch (2Q var43) {
         throw a(var43);
      }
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
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast java/lang/Boolean
      // 007: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 00a: istore 3
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast java/lang/Long
      // 011: invokevirtual java/lang/Long.longValue ()J
      // 014: lstore 4
      // 016: dup
      // 017: bipush 1
      // 018: aaload
      // 019: checkcast net/minecraft/class_11909
      // 01c: astore 2
      // 01d: pop
      // 01e: lload 4
      // 020: dup2
      // 021: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45542 ]
      // 024: lxor
      // 025: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45543 ]
      // 028: land
      // 029: lstore 6
      // 02b: dup2
      // 02c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45544 ]
      // 02f: lxor
      // 030: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45545 ]
      // 033: land
      // 034: lstore 8
      // 036: dup2
      // 037: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45546 ]
      // 03a: lxor
      // 03b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45547 ]
      // 03e: land
      // 03f: lstore 10
      // 041: pop2
      // 042: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 045: astore 12
      // 047: aload 0
      // 048: aload 12
      // 04a: ifnull 0f4
      // 04d: aload 2
      // 04e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45548 ]
      // 051: lload 4
      // 053: invokedynamic B (Ljava/lang/Object;JJ)D bsm=dev/krypton/87.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: lload 6
      // 05a: dup2_x2
      // 05b: pop2
      // 05c: aload 2
      // 05d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45549 ]
      // 060: lload 4
      // 062: invokedynamic B (Ljava/lang/Object;JJ)D bsm=dev/krypton/87.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: bipush 3
      // 068: anewarray 118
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
      // 086: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45550 ]
      // 089: lload 4
      // 08b: invokedynamic B (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/87.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: ifeq 0f3
      // 093: goto 09a
      // 096: invokestatic dev/krypton/87.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 099: athrow
      // 09a: aload 2
      // 09b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45551 ]
      // 09e: lload 4
      // 0a0: invokedynamic B (Ljava/lang/Object;JJ)I bsm=dev/krypton/87.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: ifne 0f3
      // 0a8: goto 0af
      // 0ab: invokestatic dev/krypton/87.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ae: athrow
      // 0af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45552 ]
      // 0b2: lload 4
      // 0b4: invokedynamic ÿ (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/87.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: aload 0
      // 0ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45553 ]
      // 0bd: lload 4
      // 0bf: invokedynamic Ü (Ljava/lang/Object;JJ)Ldev/krypton/4h; bsm=dev/krypton/87.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: lload 10
      // 0c6: bipush 2
      // 0c7: anewarray 118
      // 0ca: dup_x2
      // 0cb: dup_x2
      // 0cc: pop
      // 0cd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d0: bipush 1
      // 0d1: swap
      // 0d2: aastore
      // 0d3: dup_x1
      // 0d4: swap
      // 0d5: bipush 0
      // 0d6: swap
      // 0d7: aastore
      // 0d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45554 ]
      // 0db: lload 4
      // 0dd: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=dev/krypton/87.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45555 ]
      // 0e5: lload 4
      // 0e7: invokedynamic B (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/87.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: goto 0f3
      // 0ef: invokestatic dev/krypton/87.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0f2: athrow
      // 0f3: aload 0
      // 0f4: lload 8
      // 0f6: aload 2
      // 0f7: iload 3
      // 0f8: bipush 3
      // 0f9: anewarray 118
      // 0fc: dup_x1
      // 0fd: swap
      // 0fe: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 101: bipush 2
      // 102: swap
      // 103: aastore
      // 104: dup_x1
      // 105: swap
      // 106: bipush 1
      // 107: swap
      // 108: aastore
      // 109: dup_x2
      // 10a: dup_x2
      // 10b: pop
      // 10c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 10f: bipush 0
      // 110: swap
      // 111: aastore
      // 112: invokespecial dev/krypton/0L.2 ([Ljava/lang/Object;)V
      // 115: return
   }

   public static class_437 _/* $VF was: 5*/(Object[] var0) {
      long var2 = (Long)var0[1];
      4h var1 = (4h)var0[0];
      var2 = a ^ var2;
      long var4 = (var2 ^ (long)Constants.cl<"c",45556>()) & (long)Constants.cl<"c",45557>();
      long var6 = (var2 ^ (long)Constants.cl<"c",45558>()) & (long)Constants.cl<"c",45559>();
      long var8 = (var2 ^ (long)Constants.cl<"c",45560>()) & (long)Constants.cl<"c",45561>();
      long var10 = (var2 ^ (long)Constants.cl<"c",45562>()) & (long)Constants.cl<"c",45563>();
      long var12 = (var2 ^ (long)Constants.cl<"c",45564>()) & (long)Constants.cl<"c",45565>();
      long var14 = (var2 ^ (long)Constants.cl<"c",45566>()) & (long)Constants.cl<"c",45567>();
      long var16 = (var2 ^ (long)Constants.cl<"c",45568>()) & (long)Constants.cl<"c",45569>();
      String var10000 = c<"B">(var1, new Object[]{var4}, (long)Constants.cl<"c",45570>(), var2);
      7J var10001 = c<"E">(new Object[]{var12, c<"B">(var1, new Object[]{var6}, (long)Constants.cl<"c",45571>(), var2)}, (long)Constants.cl<"c",45572>(), var2);
      class_1792 var10002 = c<"B">(var1, new Object[]{var8}, (long)Constants.cl<"c",45573>(), var2);
      class_1792 var10003 = c<"B">(var1, new Object[]{var14}, (long)Constants.cl<"c",45574>(), var2);
      c<"E">(var1, (long)Constants.cl<"c",45575>(), var2);
      return c<"E">(new Object[]{var10000, var10001, var10002, var10003, var16, var1::2}, (long)Constants.cl<"c",45576>(), var2);
   }

   static {
      long var11 = a ^ 111588219347849L;
      long var13 = (var11 ^ 4632014486089009804L) & -5435677972908084226L;
      long var15 = (var11 ^ 2312930865488734267L) & -2376078265824314371L;
      b();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[10];
      int var3 = 0;
      String var4 = "n\u0089µóR^\u000fÑÀ\u009f³\nº_Ð\u000b\u001f|ïx§!\u0092·¯F\u008bMO\u0010\u008aÞ\u0014\u001d¸²ë><É¼ý$¿½ÁåÐ\u0005Ìj\u001e\u001b1.¢<\u0093_FQÆ\u008e=";
      int var5 = "n\u0089µóR^\u000fÑÀ\u009f³\nº_Ð\u000b\u001f|ïx§!\u0092·¯F\u008bMO\u0010\u008aÞ\u0014\u001d¸²ë><É¼ý$¿½ÁåÐ\u0005Ìj\u001e\u001b1.¢<\u0093_FQÆ\u008e="
         .length();
      byte var2 = 0;

      label23:
      while (true) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var18 = var6;
         var10001 = var3++;
         long var21 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var23 = -1;

         while (true) {
            long var8 = var21;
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
            long var25 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var23) {
               case 0:
                  var18[var10001] = var25;
                  if (var2 >= var5) {
                     d = var6;
                     e = new Integer[10];
                     0d = new 2l(
                        a<"s">(6575, 1042527070699980303L ^ var11),
                        a<"s">(17422, 15990305119132585L ^ var11),
                        var13,
                        a<"s">(13042, 3412615447069568337L ^ var11)
                     );
                     2 = new 2l(
                        a<"s">(30860, 8221668941198223149L ^ var11),
                        a<"s">(6709, 2853273772307350938L ^ var11),
                        a<"s">(6709, 2853273772307350938L ^ var11),
                        a<"s">(8185, 5107838619544617047L ^ var11),
                        var15
                     );
                     return;
                  }
                  break;
               default:
                  var18[var10001] = var25;
                  if (var2 < var5) {
                     continue label23;
                  }

                  var4 = "uË\u0006\u001d\u0099\u0088\u001eÏ \u0081\"fæ\u0088Á«";
                  var5 = "uË\u0006\u001d\u0099\u0088\u001eÏ \u0081\"fæ\u0088Á«".length();
                  var2 = 0;
            }

            byte var20 = var2;
            var2 += 8;
            var7 = var4.substring(var20, var2).getBytes("ISO-8859-1");
            var18 = var6;
            var10001 = var3++;
            var21 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var23 = 0;
         }
      }
   }

   private static 2Q a(2Q var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",45577>()) ^ (int)Constants.ci<"c",5382>();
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
                  Cipher.getInstance((String)Constants.cs<"c",27863>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",27864>()),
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
            throw new RuntimeException((String)Constants.cs<"c",27865>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",5383>()) << 24
            | (var10[5] & (int)Constants.ci<"c",5384>()) << 16
            | (var10[6] & (int)Constants.ci<"c",5385>()) << 8
            | var10[7] & (int)Constants.ci<"c",5386>();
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
            (String)Constants.cs<"c",27866>() + (String)Constants.cs<"c",27867>() + var1 + (String)Constants.cs<"c",27868>() + var2.toString(), var5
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
               case 0 -> 55;
               case 1 -> 4;
               case 2 -> 16;
               case 3 -> 49;
               case 4 -> 43;
               case 5 -> 9;
               case 6 -> 41;
               case 7 -> 35;
               case 8 -> 15;
               case 9 -> 53;
               case 10 -> 12;
               case 11 -> 37;
               case 12 -> 24;
               case 13 -> 5;
               case 14 -> 3;
               case 15 -> 26;
               case 16 -> 60;
               case 17 -> 45;
               case 18 -> 22;
               case 19 -> 62;
               case 20 -> 2;
               case 21 -> 21;
               case 22 -> 33;
               case 23 -> 58;
               case 24 -> 6;
               case 25 -> 46;
               case 26 -> 19;
               case 27 -> 40;
               case 28 -> 38;
               case 29 -> 34;
               case 30 -> 10;
               case 31 -> 50;
               case 32 -> 57;
               case 33 -> 54;
               case 34 -> 36;
               case 35 -> 7;
               case 36 -> 20;
               case 37 -> 17;
               case 38 -> 11;
               case 39 -> 8;
               case 40 -> 13;
               case 41 -> 32;
               case 42 -> 25;
               case 43 -> 47;
               case 44 -> 30;
               case 45 -> 28;
               case 46 -> 42;
               case 47 -> 1;
               case 48 -> 56;
               case 49 -> 18;
               case 50 -> 29;
               case 51 -> 31;
               case 52 -> 23;
               case 53 -> 14;
               case 54 -> 0;
               case 55 -> 59;
               case 56 -> 52;
               case 57 -> 44;
               case 58 -> 63;
               case 59 -> 61;
               case 60 -> 48;
               case 61 -> 39;
               case 62 -> 27;
               default -> 51;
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
      j[0] = (String)Constants.cs<"c",27869>();
      var10000[1] = int.class;
      k[1] = (String)Constants.cs<"c",27870>();
      var10000[2] = double.class;
      k[2] = (String)Constants.cs<"c",27871>();
      var10000[3] = (String)Constants.cs<"c",27872>();
      var10000[4] = (String)Constants.cs<"c",27873>();
      var10000[5] = void.class;
      k[5] = (String)Constants.cs<"c",27874>();
      var10000[6] = (String)Constants.cs<"c",27875>();
      var10000[7] = (String)Constants.cs<"c",27876>();
      var10000[8] = (String)Constants.cs<"c",27877>();
      var10000[9] = (String)Constants.cs<"c",27878>();
      var10000[10] = (String)Constants.cs<"c",27879>();
      var10000[11] = (String)Constants.cs<"c",27880>();
      var10000[12] = boolean.class;
      k[12] = (String)Constants.cs<"c",27881>();
      var10000[13] = (String)Constants.cs<"c",27882>();
      var10000[14] = (String)Constants.cs<"c",27883>();
      var10000[15] = (String)Constants.cs<"c",27884>();
      var10000[16] = (String)Constants.cs<"c",27885>();
      var10000[17] = (String)Constants.cs<"c",27886>();
      var10000[18] = (String)Constants.cs<"c",27887>();
      var10000[19] = (String)Constants.cs<"c",27888>();
      var10000[20] = (String)Constants.cs<"c",27889>();
      var10000[21] = (String)Constants.cs<"c",27890>();
      var10000[22] = (String)Constants.cs<"c",27891>();
      var10000[23] = (String)Constants.cs<"c",27892>();
      var10000[24] = (String)Constants.cs<"c",27893>();
      var10000[25] = (String)Constants.cs<"c",27894>();
      var10000[26] = (String)Constants.cs<"c",27895>();
      var10000[27] = (String)Constants.cs<"c",27896>();
      var10000[28] = (String)Constants.cs<"c",27897>();
      var10000[29] = (String)Constants.cs<"c",27898>();
      var10000[30] = (String)Constants.cs<"c",27899>();
      var10000[31] = (String)Constants.cs<"c",27900>();
      var10000[32] = (String)Constants.cs<"c",27901>();
      var10000[33] = (String)Constants.cs<"c",27902>();
      var10000[34] = (String)Constants.cs<"c",27903>();
      var10000[35] = (String)Constants.cs<"c",27904>();
      var10000[36] = (String)Constants.cs<"c",27905>();
      var10000[37] = (String)Constants.cs<"c",27906>();
      var10000[38] = (String)Constants.cs<"c",27907>();
      var10000[39] = (String)Constants.cs<"c",27908>();
      var10000[40] = (String)Constants.cs<"c",27909>();
      var10000[41] = (String)Constants.cs<"c",27910>();
      var10000[42] = (String)Constants.cs<"c",27911>();
      var10000[43] = (String)Constants.cs<"c",27912>();
      var10000[44] = (String)Constants.cs<"c",27913>();
      var10000[45] = (String)Constants.cs<"c",27914>();
      var10000[46] = (String)Constants.cs<"c",27915>();
      var10000[47] = (String)Constants.cs<"c",27916>();
      var10000[48] = (String)Constants.cs<"c",27917>();
      var10000[49] = (String)Constants.cs<"c",27918>();
      var10000[50] = (String)Constants.cs<"c",27919>();
      var10000[51] = (String)Constants.cs<"c",27920>();
      var10000[52] = (String)Constants.cs<"c",27921>();
      var10000[53] = (String)Constants.cs<"c",27922>();
      var10000[54] = (String)Constants.cs<"c",27923>();
      var10000[55] = (String)Constants.cs<"c",27924>();
      var10000[56] = (String)Constants.cs<"c",27925>();
      var10000[57] = (String)Constants.cs<"c",27926>();
      var10000[58] = (String)Constants.cs<"c",27927>();
      var10000[59] = (String)Constants.cs<"c",27928>();
      var10000[60] = (String)Constants.cs<"c",27929>();
      var10000[61] = (String)Constants.cs<"c",27930>();
      var10000[62] = (String)Constants.cs<"c",27931>();
      var10000[63] = (String)Constants.cs<"c",27932>();
      var10000[64] = (String)Constants.cs<"c",27933>();
      var10000[65] = (String)Constants.cs<"c",27934>();
      var10000[66] = (String)Constants.cs<"c",27935>();
      var10000[67] = (String)Constants.cs<"c",27936>();
      var10000[68] = (String)Constants.cs<"c",27937>();
      var10000[69] = (String)Constants.cs<"c",27938>();
      var10000[70] = (String)Constants.cs<"c",27939>();
      var10000[71] = (String)Constants.cs<"c",27940>();
      var10000[72] = (String)Constants.cs<"c",27941>();
      var10000[73] = (String)Constants.cs<"c",27942>();
      var10000[74] = (String)Constants.cs<"c",27943>();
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

            if (var12.getName().equals((String)Constants.cs<"c",27944>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",27945>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",45578>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",27946>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",45579>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",27947>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",27948>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",27949>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",45580>(), 0L);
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
         if (var8 != 220 && var8 != 194 && var8 != (int)Constants.ci<"c",5387>() && var8 != 246) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'B') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'E') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 220) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 194) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == (int)Constants.ci<"c",5388>()) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",27950>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",27951>()))
            .append((String)Constants.cs<"c",27952>())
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
            (String)Constants.cs<"c",27953>() + (String)Constants.cs<"c",27954>() + var1 + (String)Constants.cs<"c",27955>() + var2.toString(), var5
         );
      }
   }
}
