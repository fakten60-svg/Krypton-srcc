package dev.krypton;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public enum 7G {
   public static final 7G 3;
   public static final 7G 0;
   public static final 7G 4;
   private final String 8;
   private static final 7G[] 1;
   private static 0Z[] 5;
   private static final long a = d.a(-5781797046571696529L, -7454604713325120535L, MethodHandles.lookup().lookupClass()).a(187903347716733L);
   private static final Object[] b = new Object[14];
   private static final String[] c = new String[14];

   private _G/* $VF was: 7G*/(String var3) {
      this.8 = var3;
   }

   @Override
   public String toString() {
      long var1 = a ^ (long)Constants.cl<"c",43185>();
      return a<"Q">(this, (long)Constants.cl<"c",43186>(), var1);
   }

   private static 7G[] _/* $VF was: 1*/() {
      long var0 = a ^ (long)Constants.cl<"c",43187>();
      return new 7G[]{
         a<"I">((long)Constants.cl<"c",43188>(), var0), a<"I">((long)Constants.cl<"c",43189>(), var0), a<"I">((long)Constants.cl<"c",43190>(), var0)
      };
   }

   static {
      long var9 = a ^ 70496661554608L;
      a();
      if (1() != null) {
         4(new 0Z[3]);
      }

      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)(var9 << var2 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var0 = new String[6];
      int var6 = 0;
      String var5 = "\u0014Gë\u0099+¥\u0095³F\u0004A\u0011+$\u0005L\u0010Î\u001e\u0096\raàÏ\u009f\u0005t+árIäB\bW@\nFdo\n\u0083\u0010{h\u0094\u0091\u0018Õ\u0092\u0018ûÔ\u001c\u008c\\ñ\u0006\u0003";
      int var7 = "\u0014Gë\u0099+¥\u0095³F\u0004A\u0011+$\u0005L\u0010Î\u001e\u0096\raàÏ\u009f\u0005t+árIäB\bW@\nFdo\n\u0083\u0010{h\u0094\u0091\u0018Õ\u0092\u0018ûÔ\u001c\u008c\\ñ\u0006\u0003"
         .length();
      char var4 = 16;
      int var12 = -1;

      label32:
      while (true) {
         String var13 = var5.substring(++var12, var12 + var4);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var1.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var8).intern();
            switch (var10001) {
               case 0:
                  var0[var6++] = var19;
                  if ((var12 += var4) >= var7) {
                     3 = new 7G(var0[2]);
                     0 = new 7G(var0[4]);
                     4 = new 7G(var0[1]);
                     1 = a<"í">(-663906957289872051L, var9);
                     return;
                  }

                  var4 = var5.charAt(var12);
                  break;
               default:
                  var0[var6++] = var19;
                  if ((var12 += var4) < var7) {
                     var4 = var5.charAt(var12);
                     continue label32;
                  }

                  var5 = "wÎ:5\u0087\u0086AÃ\u0089/ød\u001e9T>\bÍ-µÒ\u0083õ1Ô";
                  var7 = "wÎ:5\u0087\u0086AÃ\u0089/ød\u001e9T>\bÍ-µÒ\u0083õ1Ô".length();
                  var4 = 16;
                  var12 = -1;
            }

            var13 = var5.substring(++var12, var12 + var4);
            var10001 = 0;
         }
      }
   }

   public static void _/* $VF was: 4*/(0Z[] var0) {
      5 = var0;
   }

   public static 0Z[] _/* $VF was: 1*/() {
      return 5;
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = (int)Constants.ci<"c",5128>() & var0[var4]) < 192) {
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

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (c[var4] != null) {
         return var4;
      } else {
         Object var5 = b[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 38;
               case 1 -> 47;
               case 2 -> 61;
               case 3 -> 19;
               case 4 -> 25;
               case 5 -> 57;
               case 6 -> 32;
               case 7 -> 9;
               case 8 -> 36;
               case 9 -> 60;
               case 10 -> 42;
               case 11 -> 1;
               case 12 -> 33;
               case 13 -> 37;
               case 14 -> 45;
               case 15 -> 29;
               case 16 -> 8;
               case 17 -> 52;
               case 18 -> 12;
               case 19 -> 14;
               case 20 -> 41;
               case 21 -> 16;
               case 22 -> 62;
               case 23 -> 55;
               case 24 -> 17;
               case 25 -> 28;
               case 26 -> 0;
               case 27 -> 22;
               case 28 -> 24;
               case 29 -> 2;
               case 30 -> 53;
               case 31 -> 48;
               case 32 -> 63;
               case 33 -> 5;
               case 34 -> 49;
               case 35 -> 50;
               case 36 -> 27;
               case 37 -> 7;
               case 38 -> 20;
               case 39 -> 51;
               case 40 -> 26;
               case 41 -> 13;
               case 42 -> 3;
               case 43 -> 39;
               case 44 -> 59;
               case 45 -> 23;
               case 46 -> 35;
               case 47 -> 15;
               case 48 -> 44;
               case 49 -> 40;
               case 50 -> 30;
               case 51 -> 56;
               case 52 -> 31;
               case 53 -> 6;
               case 54 -> 11;
               case 55 -> 58;
               case 56 -> 43;
               case 57 -> 4;
               case 58 -> 21;
               case 59 -> 46;
               case 60 -> 18;
               case 61 -> 34;
               case 62 -> 10;
               default -> 54;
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

            c[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      Object[] var10000 = b;
      b[0] = (String)Constants.cs<"c",26172>();
      var10000[1] = (String)Constants.cs<"c",26173>();
      var10000[2] = (String)Constants.cs<"c",26174>();
      var10000[3] = (String)Constants.cs<"c",26175>();
      var10000[4] = (String)Constants.cs<"c",26176>();
      var10000[5] = (String)Constants.cs<"c",26177>();
      var10000[6] = (String)Constants.cs<"c",26178>();
      var10000[7] = (String)Constants.cs<"c",26179>();
      var10000[8] = (String)Constants.cs<"c",26180>();
      var10000[9] = (String)Constants.cs<"c",26181>();
      var10000[10] = (String)Constants.cs<"c",26182>();
      var10000[11] = (String)Constants.cs<"c",26183>();
      var10000[12] = (String)Constants.cs<"c",26184>();
      var10000[13] = (String)Constants.cs<"c",26185>();
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4]);
            b[var4] = var5;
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = c[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               b[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     b[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",26186>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",26187>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",43191>(), 0L);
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = c[var4];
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
               b[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",26188>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",43192>(), 0L);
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
                     b[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",26189>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",26190>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",26191>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",43193>(), 0L);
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
         if (var8 != 'Q' && var8 != 207 && var8 != 'I' && var8 != 242) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'f') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 237) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'Q') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 207) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'I') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",26192>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",26193>()))
            .append((String)Constants.cs<"c",26194>())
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

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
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
            (String)Constants.cs<"c",26195>() + (String)Constants.cs<"c",26196>() + var1 + (String)Constants.cs<"c",26197>() + var2.toString(), var5
         );
      }
   }
}
