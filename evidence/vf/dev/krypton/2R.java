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

public enum 2r {
   public static final 2r 4;
   public static final 2r 6;
   public static final 2r 5;
   public static final 2r 8;
   public static final 2r 0;
   public static final 2r 2;
   public static final 2r 9;
   private static final 2r[] 7;
   private static final long a = dev.krypton.d.a(1851993049268661180L, 6467850173135730270L, MethodHandles.lookup().lookupClass()).a(190485324998388L);
   private static final long[] b;
   private static final Integer[] c;
   private static final Map d;
   private static final Object[] e = new Object[17];
   private static final String[] f = new String[17];

   private static 2r[] _/* $VF was: 5*/() {
      long var0 = a ^ (long)Constants.cl<"c",6395>();
      2r[] var10000 = new 2r[a<"q">((int)Constants.ci<"c",849>(), (long)Constants.cl<"c",6396>() ^ var0)];
      var10000[0] = b<"ð">((long)Constants.cl<"c",6397>(), var0);
      var10000[1] = b<"ð">((long)Constants.cl<"c",6398>(), var0);
      var10000[2] = b<"ð">((long)Constants.cl<"c",6399>(), var0);
      var10000[3] = b<"ð">((long)Constants.cl<"c",6400>(), var0);
      var10000[4] = b<"ð">((long)Constants.cl<"c",6401>(), var0);
      var10000[5] = b<"ð">((long)Constants.cl<"c",6402>(), var0);
      var10000[a<"q">((int)Constants.ci<"c",850>(), (long)Constants.cl<"c",6403>() ^ var0)] = b<"ð">((long)Constants.cl<"c",6404>(), var0);
      return var10000;
   }

   static {
      a.b804821ee8d998c32.a.init(2r.class, 23);
      long var20 = a ^ 130847463835724L;
      a();
      Cipher var12;
      Cipher var10000 = var12 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var13 = 1; var13 < 8; var13++) {
         var10003[var13] = (byte)(var20 << var13 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var11 = new String[7];
      int var17 = 0;
      String var16 = "Ö\r(ëÌ\u008fR9çÉý\u00860Þ%¡6FÞ\u008bÁW\u009c\u0012\u0010åà\u0014\u0099\u0086\u0089Ó\u009a7ya\u0090\u009còLr\bpþX\u0004R0w\u007f\u0010\u0000\u0080å\fy´\näì¤\u009dn2\u000bO\u0003\u0018»\u0005ú:òqYbO´\u00025GL'\u0011y\u0095)V¾\u0084Ui";
      int var18 = "Ö\r(ëÌ\u008fR9çÉý\u00860Þ%¡6FÞ\u008bÁW\u009c\u0012\u0010åà\u0014\u0099\u0086\u0089Ó\u009a7ya\u0090\u009còLr\bpþX\u0004R0w\u007f\u0010\u0000\u0080å\fy´\näì¤\u009dn2\u000bO\u0003\u0018»\u0005ú:òqYbO´\u00025GL'\u0011y\u0095)V¾\u0084Ui"
         .length();
      char var15 = 24;
      int var23 = -1;

      label45:
      while (true) {
         String var24 = var16.substring(++var23, var23 + var15);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var12.doFinal(var24.getBytes("ISO-8859-1"));
            String var33 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var11[var17++] = var33;
                  if ((var23 += var15) >= var18) {
                     d = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[3];
                     int var3 = 0;
                     String var4 = "Ü\u0001Î+xlqÖµÓMZ¨Ónù¶v>OLÃ\u0091¼";
                     int var5 = "Ü\u0001Î+xlqÖµÓMZ¨Ónù¶v>OLÃ\u0091¼".length();
                     byte var2 = 0;

                     do {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        var10001 = var3++;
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
                        long var10004 = (var10[0] & 255L) << 56
                           | (var10[1] & 255L) << 48
                           | (var10[2] & 255L) << 40
                           | (var10[3] & 255L) << 32
                           | (var10[4] & 255L) << 24
                           | (var10[5] & 255L) << 16
                           | (var10[6] & 255L) << 8
                           | var10[7] & 255L;
                        byte var38 = -1;
                        var6[var10001] = var10004;
                     } while (var2 < var5);

                     b = var6;
                     c = new Integer[3];
                     4 = new 2r();
                     6 = new 2r();
                     5 = new 2r();
                     8 = new 2r();
                     0 = new 2r();
                     2 = new 2r();
                     9 = new 2r();
                     7 = b<"Å">(2022986900161075761L, var20);
                     return;
                  }

                  var15 = var16.charAt(var23);
                  break;
               default:
                  var11[var17++] = var33;
                  if ((var23 += var15) < var18) {
                     var15 = var16.charAt(var23);
                     continue label45;
                  }

                  var16 = "9j\u0086\u0001\u000fê ¤Mdþvå,0î\u0010mùbÒEèÿìmB\u0099Pùå K";
                  var18 = "9j\u0086\u0001\u000fê ¤Mdþvå,0î\u0010mùbÒEèÿìmB\u0099Pùå K".length();
                  var15 = 16;
                  var23 = -1;
            }

            var24 = var16.substring(++var23, var23 + var15);
            var10001 = 0;
         }
      }
   }

   private static native String a(byte[] var0);

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",6405>()) ^ (int)Constants.ci<"c",851>();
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
                  Cipher.getInstance((String)Constants.cs<"c",5082>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",5083>()),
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
            throw new RuntimeException((String)Constants.cs<"c",5084>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",852>()) << 24
            | (var10[5] & (int)Constants.ci<"c",853>()) << 16
            | (var10[6] & (int)Constants.ci<"c",854>()) << 8
            | var10[7] & (int)Constants.ci<"c",855>();
         c[var3] = var15;
      }

      return c[var3];
   }

   private static native int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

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
            (String)Constants.cs<"c",5085>() + (String)Constants.cs<"c",5086>() + var1 + (String)Constants.cs<"c",5087>() + var2.toString(), var5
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
               case 0 -> 55;
               case 1 -> 26;
               case 2 -> 62;
               case 3 -> 25;
               case 4 -> 29;
               case 5 -> 48;
               case 6 -> 13;
               case 7 -> 16;
               case 8 -> 11;
               case 9 -> 50;
               case 10 -> 44;
               case 11 -> 24;
               case 12 -> 54;
               case 13 -> 40;
               case 14 -> 3;
               case 15 -> 60;
               case 16 -> 0;
               case 17 -> 19;
               case 18 -> 30;
               case 19 -> 8;
               case 20 -> 58;
               case 21 -> 1;
               case 22 -> 35;
               case 23 -> 46;
               case 24 -> 45;
               case 25 -> 31;
               case 26 -> 63;
               case 27 -> 42;
               case 28 -> 14;
               case 29 -> 17;
               case 30 -> 7;
               case 31 -> 59;
               case 32 -> 49;
               case 33 -> 39;
               case 34 -> 20;
               case 35 -> 10;
               case 36 -> 21;
               case 37 -> 18;
               case 38 -> 9;
               case 39 -> 57;
               case 40 -> 61;
               case 41 -> 4;
               case 42 -> 41;
               case 43 -> 51;
               case 44 -> 52;
               case 45 -> 22;
               case 46 -> 6;
               case 47 -> 27;
               case 48 -> 56;
               case 49 -> 15;
               case 50 -> 38;
               case 51 -> 37;
               case 52 -> 23;
               case 53 -> 2;
               case 54 -> 28;
               case 55 -> 12;
               case 56 -> 47;
               case 57 -> 36;
               case 58 -> 53;
               case 59 -> 5;
               case 60 -> 43;
               case 61 -> 34;
               case 62 -> 33;
               default -> 32;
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
      e[0] = (String)Constants.cs<"c",5088>();
      var10000[1] = (String)Constants.cs<"c",5089>();
      var10000[2] = (String)Constants.cs<"c",5090>();
      var10000[3] = (String)Constants.cs<"c",5091>();
      var10000[4] = (String)Constants.cs<"c",5092>();
      var10000[5] = (String)Constants.cs<"c",5093>();
      var10000[6] = (String)Constants.cs<"c",5094>();
      var10000[7] = (String)Constants.cs<"c",5095>();
      var10000[8] = (String)Constants.cs<"c",5096>();
      var10000[9] = (String)Constants.cs<"c",5097>();
      var10000[10] = (String)Constants.cs<"c",5098>();
      var10000[11] = (String)Constants.cs<"c",5099>();
      var10000[12] = (String)Constants.cs<"c",5100>();
      var10000[13] = (String)Constants.cs<"c",5101>();
      var10000[14] = (String)Constants.cs<"c",5102>();
      var10000[15] = (String)Constants.cs<"c",5103>();
      var10000[16] = (String)Constants.cs<"c",5104>();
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

            if (var12.getName().equals((String)Constants.cs<"c",5105>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",5106>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",6406>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",5107>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",6407>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",5108>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",5109>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",5110>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",6408>(), 0L);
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
         if (var8 != 'P' && var8 != 205 && var8 != 240 && var8 != 233) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 250) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 197) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'P') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 205) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 240) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",5111>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",5112>()))
            .append((String)Constants.cs<"c",5113>())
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
            (String)Constants.cs<"c",5114>() + (String)Constants.cs<"c",5115>() + var1 + (String)Constants.cs<"c",5116>() + var2.toString(), var5
         );
      }
   }
}
