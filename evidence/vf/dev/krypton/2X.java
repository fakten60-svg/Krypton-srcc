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

public enum 2x {
   public static final 2x 0;
   public static final 2x 1_;
   public static final 2x 1;
   public static final 2x 9;
   public static final 2x 7;
   public static final 2x 3;
   public static final 2x 6;
   public static final 2x 2;
   public static final 2x 1p;
   public static final 2x 4;
   public static final 2x 5;
   public static final 2x 1T;
   public static final 2x 1l;
   public static final 2x 1M;
   private static final 2x[] 8;
   private static final long a = dev.krypton.d.a(8676345932031224046L, -4912303083043022592L, MethodHandles.lookup().lookupClass()).a(232976565658421L);
   private static final long[] b;
   private static final Integer[] c;
   private static final Map d;
   private static final Object[] e = new Object[24];
   private static final String[] f = new String[24];

   private static 2x[] _/* $VF was: 3*/() {
      long var0 = a ^ (long)Constants.cl<"c",6485>();
      2x[] var10000 = new 2x[a<"b">((int)Constants.ci<"c",857>(), (long)Constants.cl<"c",6486>() ^ var0)];
      var10000[0] = b<"t">((long)Constants.cl<"c",6487>(), var0);
      var10000[1] = b<"t">((long)Constants.cl<"c",6488>(), var0);
      var10000[2] = b<"t">((long)Constants.cl<"c",6489>(), var0);
      var10000[3] = b<"t">((long)Constants.cl<"c",6490>(), var0);
      var10000[4] = b<"t">((long)Constants.cl<"c",6491>(), var0);
      var10000[5] = b<"t">((long)Constants.cl<"c",6492>(), var0);
      var10000[a<"b">((int)Constants.ci<"c",858>(), (long)Constants.cl<"c",6493>() ^ var0)] = b<"t">((long)Constants.cl<"c",6494>(), var0);
      var10000[a<"b">((int)Constants.ci<"c",859>(), (long)Constants.cl<"c",6495>() ^ var0)] = b<"t">((long)Constants.cl<"c",6496>(), var0);
      var10000[a<"b">((int)Constants.ci<"c",860>(), (long)Constants.cl<"c",6497>() ^ var0)] = b<"t">((long)Constants.cl<"c",6498>(), var0);
      var10000[a<"b">((int)Constants.ci<"c",861>(), (long)Constants.cl<"c",6499>() ^ var0)] = b<"t">((long)Constants.cl<"c",6500>(), var0);
      var10000[a<"b">((int)Constants.ci<"c",862>(), (long)Constants.cl<"c",6501>() ^ var0)] = b<"t">((long)Constants.cl<"c",6502>(), var0);
      var10000[a<"b">((int)Constants.ci<"c",863>(), (long)Constants.cl<"c",6503>() ^ var0)] = b<"t">((long)Constants.cl<"c",6504>(), var0);
      var10000[a<"b">((int)Constants.ci<"c",864>(), (long)Constants.cl<"c",6505>() ^ var0)] = b<"t">((long)Constants.cl<"c",6506>(), var0);
      var10000[a<"b">((int)Constants.ci<"c",865>(), (long)Constants.cl<"c",6507>() ^ var0)] = b<"t">((long)Constants.cl<"c",6508>(), var0);
      return var10000;
   }

   static {
      a.b804821ee8d998c32.a.init(2x.class, 167);
      long var20 = a ^ 76468275722069L;
      a();
      Cipher var12;
      Cipher var10000 = var12 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var13 = 1; var13 < 8; var13++) {
         var10003[var13] = (byte)(var20 << var13 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var11 = new String[14];
      int var17 = 0;
      String var16 = "?Øi\u00803NYo'~³\u0081%3ù~\bØ\u009cF'\u001bÀÏ\u0017\u0010I|&·\"ÿ\"\u0080í\u001c3æ!@\u0001\u0092\bÇÇ\u001e`\u000b³½Y\bÓ×ÍÏW2Áá\bb¬\u008cì,\u0003gÿ\bëÙ&Ú[â¹q\u0010ÿ\t«Z'ñ\r¨É\u00ad\u0011§\u008a\u009a@ö\u0010\u0085Ñ`\u0001¢,\u0017\u0090¦\u0005\u009aò\u0006ü:\u0099\b\u0085 xñÍÙºî\u0010h\u0005«\u0094yÛÓu\u009bc\u0003+%U{W\b\u0010Øó\u0002_\u0091A²";
      int var18 = "?Øi\u00803NYo'~³\u0081%3ù~\bØ\u009cF'\u001bÀÏ\u0017\u0010I|&·\"ÿ\"\u0080í\u001c3æ!@\u0001\u0092\bÇÇ\u001e`\u000b³½Y\bÓ×ÍÏW2Áá\bb¬\u008cì,\u0003gÿ\bëÙ&Ú[â¹q\u0010ÿ\t«Z'ñ\r¨É\u00ad\u0011§\u008a\u009a@ö\u0010\u0085Ñ`\u0001¢,\u0017\u0090¦\u0005\u009aò\u0006ü:\u0099\b\u0085 xñÍÙºî\u0010h\u0005«\u0094yÛÓu\u009bc\u0003+%U{W\b\u0010Øó\u0002_\u0091A²"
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
                     String var4 = "ûiÌ\u009d\"z9©\u000eÒ\u009c\u0014Å;mØ\t\u0080¶à\u00ad\u0017\u0010È*!\u0093á\u001axsb»@ïÍÝ\u0080\f#\u0086O@ÁÅ¥d\u008b>/±e£¹Ó\u008cká¦\u0088:Ï Ú/Q\u0081¤±\u0001RuNEc\u008f\u0014\u0018y\u0090k~o\u001aþÅn\u0099\u007f\u009fïüÈ\u0007Ô(ä\u0081\u008dcw,\u0099¢\u0086¿L\u0086Ok^ÿ\rz\u000e²\u0097&\u0084\u0002";
                     int var5 = "ûiÌ\u009d\"z9©\u000eÒ\u009c\u0014Å;mØ\t\u0080¶à\u00ad\u0017\u0010È*!\u0093á\u001axsb»@ïÍÝ\u0080\f#\u0086O@ÁÅ¥d\u008b>/±e£¹Ó\u008cká¦\u0088:Ï Ú/Q\u0081¤±\u0001RuNEc\u008f\u0014\u0018y\u0090k~o\u001aþÅn\u0099\u007f\u009fïüÈ\u0007Ô(ä\u0081\u008dcw,\u0099¢\u0086¿L\u0086Ok^ÿ\rz\u000e²\u0097&\u0084\u0002"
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
                                    0 = new 2x();
                                    1_ = new 2x();
                                    1 = new 2x();
                                    9 = new 2x();
                                    7 = new 2x();
                                    3 = new 2x();
                                    6 = new 2x();
                                    2 = new 2x();
                                    1p = new 2x();
                                    4 = new 2x();
                                    5 = new 2x();
                                    1T = new 2x();
                                    1l = new 2x();
                                    1M = new 2x();
                                    8 = b<"Ú">(-6042216962650969756L, var20);
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "j¦òëPH)\u0086l½\u0099r\u0002\u009cÅy";
                                 var5 = "j¦òëPH)\u0086l½\u0099r\u0002\u009cÅy".length();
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

                  var16 = "\u0085/ïe(da\u0094\bC°\u009e®Pq\u007fü";
                  var18 = "\u0085/ïe(da\u0094\bC°\u009e®Pq\u007fü".length();
                  var15 = '\b';
                  var24 = -1;
            }

            var25 = var16.substring(++var24, var24 + var15);
            var10001 = 0;
         }
      }
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = (int)Constants.ci<"c",866>() & var0[var4]) < 192) {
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
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",6509>()) ^ (int)Constants.ci<"c",867>();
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
                  Cipher.getInstance((String)Constants.cs<"c",5225>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",5226>()),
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
            throw new RuntimeException((String)Constants.cs<"c",5227>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",868>()) << 24
            | (var10[5] & (int)Constants.ci<"c",869>()) << 16
            | (var10[6] & (int)Constants.ci<"c",870>()) << 8
            | var10[7] & (int)Constants.ci<"c",871>();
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
            (String)Constants.cs<"c",5228>() + (String)Constants.cs<"c",5229>() + var1 + (String)Constants.cs<"c",5230>() + var2.toString(), var5
         );
      }
   }

   private static native int a(long var0, long var2);

   private static void a() {
      Object[] var10000 = e;
      e[0] = (String)Constants.cs<"c",5231>();
      var10000[1] = (String)Constants.cs<"c",5232>();
      var10000[2] = (String)Constants.cs<"c",5233>();
      var10000[3] = (String)Constants.cs<"c",5234>();
      var10000[4] = (String)Constants.cs<"c",5235>();
      var10000[5] = (String)Constants.cs<"c",5236>();
      var10000[6] = (String)Constants.cs<"c",5237>();
      var10000[7] = (String)Constants.cs<"c",5238>();
      var10000[8] = (String)Constants.cs<"c",5239>();
      var10000[9] = (String)Constants.cs<"c",5240>();
      var10000[10] = (String)Constants.cs<"c",5241>();
      var10000[11] = (String)Constants.cs<"c",5242>();
      var10000[12] = (String)Constants.cs<"c",5243>();
      var10000[13] = (String)Constants.cs<"c",5244>();
      var10000[14] = (String)Constants.cs<"c",5245>();
      var10000[15] = (String)Constants.cs<"c",5246>();
      var10000[16] = (String)Constants.cs<"c",5247>();
      var10000[17] = (String)Constants.cs<"c",5248>();
      var10000[18] = (String)Constants.cs<"c",5249>();
      var10000[19] = (String)Constants.cs<"c",5250>();
      var10000[20] = (String)Constants.cs<"c",5251>();
      var10000[21] = (String)Constants.cs<"c",5252>();
      var10000[22] = (String)Constants.cs<"c",5253>();
      var10000[23] = (String)Constants.cs<"c",5254>();
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4]);
            e[var4] = var5;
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

   private static native Field b(Class var0, String var1, Class var2);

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

            if (var12.getName().equals((String)Constants.cs<"c",5255>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",5256>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",6510>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",5257>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",6511>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",5258>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",5259>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",5260>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",6512>(), 0L);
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
         if (var8 != 'b' && var8 != 'U' && var8 != 't' && var8 != 181) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 199) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 218) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'b') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'U') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 't') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",5261>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",5262>()))
            .append((String)Constants.cs<"c",5263>())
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
            (String)Constants.cs<"c",5264>() + (String)Constants.cs<"c",5265>() + var1 + (String)Constants.cs<"c",5266>() + var2.toString(), var5
         );
      }
   }
}
