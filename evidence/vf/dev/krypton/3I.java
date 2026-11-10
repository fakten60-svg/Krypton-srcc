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

public enum 3I {
   public static final 3I 1;
   public static final 3I 2A;
   public static final 3I 0;
   public static final 3I 9;
   public static final 3I 5;
   public static final 3I 6;
   public static final 3I 2G;
   public static final 3I 2D;
   public static final 3I 3;
   public static final 3I 2Z;
   public static final 3I 2r;
   public static final 3I 21;
   public static final 3I 7;
   public static final 3I 2;
   private final String 4;
   private static final 3I[] 8;
   private static final long a = dev.krypton.d.a(3446144960183800717L, -2586284985342056555L, MethodHandles.lookup().lookupClass()).a(137872970611224L);
   private static final long[] b;
   private static final Integer[] c;
   private static final Map d;
   private static final Object[] e = new Object[25];
   private static final String[] f = new String[25];

   private _I/* $VF was: 3I*/(String var3) {
      this.4 = var3;
   }

   @Override
   public String toString() {
      long var1 = a ^ (long)Constants.cl<"c",10764>();
      return b<"A">(this, (long)Constants.cl<"c",10765>(), var1);
   }

   private static 3I[] _/* $VF was: 6*/() {
      long var0 = a ^ (long)Constants.cl<"c",10766>();
      3I[] var10000 = new 3I[a<"t">((int)Constants.ci<"c",1210>(), (long)Constants.cl<"c",10767>() ^ var0)];
      var10000[0] = b<"Ä">((long)Constants.cl<"c",10768>(), var0);
      var10000[1] = b<"Ä">((long)Constants.cl<"c",10769>(), var0);
      var10000[2] = b<"Ä">((long)Constants.cl<"c",10770>(), var0);
      var10000[3] = b<"Ä">((long)Constants.cl<"c",10771>(), var0);
      var10000[4] = b<"Ä">((long)Constants.cl<"c",10772>(), var0);
      var10000[5] = b<"Ä">((long)Constants.cl<"c",10773>(), var0);
      var10000[a<"t">((int)Constants.ci<"c",1211>(), (long)Constants.cl<"c",10774>() ^ var0)] = b<"Ä">((long)Constants.cl<"c",10775>(), var0);
      var10000[a<"t">((int)Constants.ci<"c",1212>(), (long)Constants.cl<"c",10776>() ^ var0)] = b<"Ä">((long)Constants.cl<"c",10777>(), var0);
      var10000[a<"t">((int)Constants.ci<"c",1213>(), (long)Constants.cl<"c",10778>() ^ var0)] = b<"Ä">((long)Constants.cl<"c",10779>(), var0);
      var10000[a<"t">((int)Constants.ci<"c",1214>(), (long)Constants.cl<"c",10780>() ^ var0)] = b<"Ä">((long)Constants.cl<"c",10781>(), var0);
      var10000[a<"t">((int)Constants.ci<"c",1215>(), (long)Constants.cl<"c",10782>() ^ var0)] = b<"Ä">((long)Constants.cl<"c",10783>(), var0);
      var10000[a<"t">((int)Constants.ci<"c",1216>(), (long)Constants.cl<"c",10784>() ^ var0)] = b<"Ä">((long)Constants.cl<"c",10785>(), var0);
      var10000[a<"t">((int)Constants.ci<"c",1217>(), (long)Constants.cl<"c",10786>() ^ var0)] = b<"Ä">((long)Constants.cl<"c",10787>(), var0);
      var10000[a<"t">((int)Constants.ci<"c",1218>(), (long)Constants.cl<"c",10788>() ^ var0)] = b<"Ä">((long)Constants.cl<"c",10789>(), var0);
      return var10000;
   }

   static {
      a.b804821ee8d998c32.a.init(3I.class, 179);
      long var20 = a ^ 139181785257168L;
      a();
      Cipher var12;
      Cipher var10000 = var12 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var13 = 1; var13 < 8; var13++) {
         var10003[var13] = (byte)(var20 << var13 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var11 = new String[28];
      int var17 = 0;
      String var16 = "\u0016ròU\u0086Í\u0006g\u000f§=\r\u0082\u001aÀ\u001d\bÁ\u001f¹¸÷¼\u0018?\u0010Ð´Á\u0088\u0081ÛiA\\Z)S\u0098ÍH\u00ad\u0010¼Æ\u0016\u001cÐ\u0091§¬«³+î\u009eÒõQ\u00100\"7Qa2ð\u0092Ex\u0086\u0016\u008fð03\u0010Æs·XÅOV\u0082g\u001ewp»â\u001e\u0001\u0010Hß.\u001b\u0019A\u0019rw\u001faÐL½áå\u0010hP\u0081×±\u0097ÝØ5\f¼×N\rn%\u0010i ¡\u009deÊz\u00852Îì£ãqL;\u0010å\\Q\u0006vm¶7N2\u001f_\u008d\fO\u0081\u0018_<Zn%\u009dðìýãß8w\u0090ÎÒÇ\u0083\tà·\u009d\u0081n\u0010Üa\u001aê%FÃÛÊÕ\u0004ß#(ãf\u0010¬êßïá\u0001ú¸\u000eygÃ\u0085\u0081\u00ad[\u0018Ó\b>\u009a\r7p¹\u0095\u0091Ò\u0006¼+I\b|:´~+áz«\u0010tÎOù±\u009cÜ2ÇÇmé<¿\u0000T\u0010\u0015Ú\u009a\u0099¬¤Ò)?±9ï\"?00\u0010³ï\u0003á\u0016K\u0096+Cõ±©\nWÆ\u000f\u0018³ï\u0003á\u0016K\u0096+£msö8!ddk\u001d#/4BÑ\u0090\u0018¾ÎÞ¹Þb(xàV}\u0000\u0086|\u0094\u009ffè\u0012\u0018\u009eÓ È \u001aÈV\u0012ó°\u0017`w\u0087Hãcfï\u0083É'\u0088þrm¿*³µ\u0095¤s\u001d\u001c\u009a\u0010[\u00170âK!Bª\u0004íh\u0088\u0085~\u0006Ý\u0010£ÛÄ\u0093¦\u0000Û\u001dÝØ4é~k\u0012\u0001\u0010ðqd\u0085 Õ\fÏÒ\u008fëë\u0095}B÷\u0010ÊïdÎÀ\u0085ev\u0001\u00946ÂBXÇ\n\u0010ë\u0089\u0087\u0012\u009cáÕëVø8iRL\u0097\u0080\bk§\u0017\u009c\u0007/Æi";
      int var18 = "\u0016ròU\u0086Í\u0006g\u000f§=\r\u0082\u001aÀ\u001d\bÁ\u001f¹¸÷¼\u0018?\u0010Ð´Á\u0088\u0081ÛiA\\Z)S\u0098ÍH\u00ad\u0010¼Æ\u0016\u001cÐ\u0091§¬«³+î\u009eÒõQ\u00100\"7Qa2ð\u0092Ex\u0086\u0016\u008fð03\u0010Æs·XÅOV\u0082g\u001ewp»â\u001e\u0001\u0010Hß.\u001b\u0019A\u0019rw\u001faÐL½áå\u0010hP\u0081×±\u0097ÝØ5\f¼×N\rn%\u0010i ¡\u009deÊz\u00852Îì£ãqL;\u0010å\\Q\u0006vm¶7N2\u001f_\u008d\fO\u0081\u0018_<Zn%\u009dðìýãß8w\u0090ÎÒÇ\u0083\tà·\u009d\u0081n\u0010Üa\u001aê%FÃÛÊÕ\u0004ß#(ãf\u0010¬êßïá\u0001ú¸\u000eygÃ\u0085\u0081\u00ad[\u0018Ó\b>\u009a\r7p¹\u0095\u0091Ò\u0006¼+I\b|:´~+áz«\u0010tÎOù±\u009cÜ2ÇÇmé<¿\u0000T\u0010\u0015Ú\u009a\u0099¬¤Ò)?±9ï\"?00\u0010³ï\u0003á\u0016K\u0096+Cõ±©\nWÆ\u000f\u0018³ï\u0003á\u0016K\u0096+£msö8!ddk\u001d#/4BÑ\u0090\u0018¾ÎÞ¹Þb(xàV}\u0000\u0086|\u0094\u009ffè\u0012\u0018\u009eÓ È \u001aÈV\u0012ó°\u0017`w\u0087Hãcfï\u0083É'\u0088þrm¿*³µ\u0095¤s\u001d\u001c\u009a\u0010[\u00170âK!Bª\u0004íh\u0088\u0085~\u0006Ý\u0010£ÛÄ\u0093¦\u0000Û\u001dÝØ4é~k\u0012\u0001\u0010ðqd\u0085 Õ\fÏÒ\u008fëë\u0095}B÷\u0010ÊïdÎÀ\u0085ev\u0001\u00946ÂBXÇ\n\u0010ë\u0089\u0087\u0012\u009cáÕëVø8iRL\u0097\u0080\bk§\u0017\u009c\u0007/Æi"
         .length();
      char var15 = 16;
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var16.substring(++var24, var24 + var15);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var12.doFinal(var25.getBytes("ISO-8859-1"));
            String var36 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var11[var17++] = var36;
                  if ((var24 += var15) >= var18) {
                     d = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[17];
                     int var3 = 0;
                     String var4 = "g\u0096\u0095wöóc\u001c\u0012\u0013\u009f´\u000b\u0093lÑá\u0011pp\u0015p\u0019q£©NøÎ\u0081Wlº¼)\b*t»A&\u000eõ\u0084´C\u0093³\u007f\u0095\u001cí\u0082\u0095|\u000e\u008eÌwË+§\u0013\u008aBG=r«ÈZ\u0007©bY0`\u0080\u0096n='Ý°VC4æÏh¹}ÙDæ\r2z=\u0012\u0002R\u0010s\u001f\u009fù\u0095\t\u0096d¶#ÅÊ\u0095ÿ\u009f\u0005ÿ";
                     int var5 = "g\u0096\u0095wöóc\u001c\u0012\u0013\u009f´\u000b\u0093lÑá\u0011pp\u0015p\u0019q£©NøÎ\u0081Wlº¼)\b*t»A&\u000eõ\u0084´C\u0093³\u007f\u0095\u001cí\u0082\u0095|\u000e\u008eÌwË+§\u0013\u008aBG=r«ÈZ\u0007©bY0`\u0080\u0096n='Ý°VC4æÏh¹}ÙDæ\r2z=\u0012\u0002R\u0010s\u001f\u009fù\u0095\t\u0096d¶#ÅÊ\u0095ÿ\u009f\u0005ÿ"
                        .length();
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
                                    b = var6;
                                    c = new Integer[17];
                                    1 = new 3I(var11[8]);
                                    2A = new 3I(var11[14]);
                                    0 = new 3I(var11[15]);
                                    9 = new 3I(var11[19]);
                                    5 = new 3I(var11[21]);
                                    6 = new 3I(var11[13]);
                                    2G = new 3I(var11[0]);
                                    2D = new 3I(var11[23]);
                                    3 = new 3I(var11[16]);
                                    2Z = new 3I(var11[12]);
                                    2r = new 3I(var11[24]);
                                    21 = new 3I(var11[18]);
                                    7 = new 3I(var11[4]);
                                    2 = new 3I(var11[17]);
                                    8 = b<"q">(-7840308073162093433L, var20);
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "û\tJ´±âG²ÿ\u0002õ\u0000GZ\nX";
                                 var5 = "û\tJ´±âG²ÿ\u0002õ\u0000GZ\nX".length();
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

                  var15 = var16.charAt(var24);
                  break;
               default:
                  var11[var17++] = var36;
                  if ((var24 += var15) < var18) {
                     var15 = var16.charAt(var24);
                     continue label54;
                  }

                  var16 = "s(\u009a).\u0017¯2\u008bò\u001d¤¯\f\"P\u0092J©\u009e\u008fú.Â\u0010å\\Q\u0006vm¶7Fw\u0087aÔ%Q{";
                  var18 = "s(\u009a).\u0017¯2\u008bò\u001d¤¯\f\"P\u0092J©\u009e\u008fú.Â\u0010å\\Q\u0006vm¶7Fw\u0087aÔ%Q{".length();
                  var15 = 24;
                  var24 = -1;
            }

            var25 = var16.substring(++var24, var24 + var15);
            var10001 = 0;
         }
      }
   }

   private static native String a(byte[] var0);

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",10790>()) ^ (int)Constants.ci<"c",1219>();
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
                  Cipher.getInstance((String)Constants.cs<"c",7030>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",7031>()),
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
            throw new RuntimeException((String)Constants.cs<"c",7032>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",1220>()) << 24
            | (var10[5] & (int)Constants.ci<"c",1221>()) << 16
            | (var10[6] & (int)Constants.ci<"c",1222>()) << 8
            | var10[7] & (int)Constants.ci<"c",1223>();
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
            (String)Constants.cs<"c",7033>() + (String)Constants.cs<"c",7034>() + var1 + (String)Constants.cs<"c",7035>() + var2.toString(), var5
         );
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      } else {
         Object var5 = e[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 42;
               case 1 -> 22;
               case 2 -> 40;
               case 3 -> 39;
               case 4 -> 11;
               case 5 -> 16;
               case 6 -> 20;
               case 7 -> 23;
               case 8 -> 6;
               case 9 -> 18;
               case 10 -> 44;
               case 11 -> 62;
               case 12 -> 37;
               case 13 -> 51;
               case 14 -> 8;
               case 15 -> 31;
               case 16 -> 35;
               case 17 -> 21;
               case 18 -> 57;
               case 19 -> 48;
               case 20 -> 19;
               case 21 -> 33;
               case 22 -> 5;
               case 23 -> 36;
               case 24 -> 41;
               case 25 -> 34;
               case 26 -> 38;
               case 27 -> 26;
               case 28 -> 17;
               case 29 -> 3;
               case 30 -> 30;
               case 31 -> 54;
               case 32 -> 32;
               case 33 -> 52;
               case 34 -> 15;
               case 35 -> 10;
               case 36 -> 46;
               case 37 -> 1;
               case 38 -> 9;
               case 39 -> 12;
               case 40 -> 43;
               case 41 -> 4;
               case 42 -> 27;
               case 43 -> 53;
               case 44 -> 56;
               case 45 -> 0;
               case 46 -> 55;
               case 47 -> 47;
               case 48 -> 13;
               case 49 -> 25;
               case 50 -> 60;
               case 51 -> 2;
               case 52 -> 14;
               case 53 -> 28;
               case 54 -> 59;
               case 55 -> 45;
               case 56 -> 24;
               case 57 -> 29;
               case 58 -> 49;
               case 59 -> 61;
               case 60 -> 50;
               case 61 -> 63;
               case 62 -> 7;
               default -> 58;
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

            f[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      Object[] var10000 = e;
      e[0] = (String)Constants.cs<"c",7036>();
      var10000[1] = (String)Constants.cs<"c",7037>();
      var10000[2] = (String)Constants.cs<"c",7038>();
      var10000[3] = (String)Constants.cs<"c",7039>();
      var10000[4] = (String)Constants.cs<"c",7040>();
      var10000[5] = (String)Constants.cs<"c",7041>();
      var10000[6] = (String)Constants.cs<"c",7042>();
      var10000[7] = (String)Constants.cs<"c",7043>();
      var10000[8] = (String)Constants.cs<"c",7044>();
      var10000[9] = (String)Constants.cs<"c",7045>();
      var10000[10] = (String)Constants.cs<"c",7046>();
      var10000[11] = (String)Constants.cs<"c",7047>();
      var10000[12] = (String)Constants.cs<"c",7048>();
      var10000[13] = (String)Constants.cs<"c",7049>();
      var10000[14] = (String)Constants.cs<"c",7050>();
      var10000[15] = (String)Constants.cs<"c",7051>();
      var10000[16] = (String)Constants.cs<"c",7052>();
      var10000[17] = (String)Constants.cs<"c",7053>();
      var10000[18] = (String)Constants.cs<"c",7054>();
      var10000[19] = (String)Constants.cs<"c",7055>();
      var10000[20] = (String)Constants.cs<"c",7056>();
      var10000[21] = (String)Constants.cs<"c",7057>();
      var10000[22] = (String)Constants.cs<"c",7058>();
      var10000[23] = (String)Constants.cs<"c",7059>();
      var10000[24] = (String)Constants.cs<"c",7060>();
   }

   private static native Class b(long var0, long var2);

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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = f[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               e[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     e[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",7061>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",7062>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",10791>(), 0L);
            }
         }
      }
   }

   private static native Method a(Class var0, String var1, Class var2, int var3, Class[] var4);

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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = f[var4];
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
               e[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",7063>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",10792>(), 0L);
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
                     e[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",7064>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",7065>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",7066>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",10793>(), 0L);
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
         if (var8 != 'A' && var8 != 'P' && var8 != 196 && var8 != 164) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 230) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'q') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'A') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'P') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 196) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",7067>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",7068>()))
            .append((String)Constants.cs<"c",7069>())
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
            (String)Constants.cs<"c",7070>() + (String)Constants.cs<"c",7071>() + var1 + (String)Constants.cs<"c",7072>() + var2.toString(), var5
         );
      }
   }
}
