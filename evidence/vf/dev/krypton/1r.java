package dev.krypton;

import com.mojang.blaze3d.vertex.VertexFormatElement;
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

public abstract class 1R {
   public static final VertexFormatElement 5;
   public static final VertexFormatElement 0;
   public static final VertexFormatElement 9;
   public static final VertexFormatElement 7;
   public static final VertexFormatElement 6;
   private static final long a = dev.krypton.d.a(-3852197770735089359L, 5945080999881745578L, MethodHandles.lookup().lookupClass()).a(239532604050113L);
   private static final String b;
   private static final long c;
   private static final Object[] d = new Object[13];
   private static final String[] e = new String[13];

   private _R/* $VF was: 1R*/() {
   }

   private static int _/* $VF was: 7*/(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      int var3 = 0;

      while (a<"ã">(var3, (long)Constants.cl<"c",2904>(), var1) != null) {
         if (++var3 >= (int)c) {
            throw new RuntimeException(b);
         }
      }

      return var3;
   }

   static {
      long var8 = a ^ 112100623804562L;
      long var10 = (var8 ^ 216197541274554811L) & -226033503045052449L;
      a();
      Cipher var5;
      Cipher var10000 = var5 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var8 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var6 = 1; var6 < 8; var6++) {
         var10003[var6] = (byte)(var8 << var6 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var7 = var5.doFinal(
         "3ÕÞñok\n|<\u0082\u001fºd¸¥Tuðõg\u0010´\u009f\u009d|rÖNZ\u0006~$«Ù\u0088\u0015sÜ\u008a\u0003Ñ\u0086\u001aJ\u0003V\u0096õ".getBytes("ISO-8859-1")
      );
      String var14 = a(var7).intern();
      byte var10001 = -1;
      b = var14;
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var8 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var8 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 4152931931965899909L;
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
      long var16 = (var4[0] & 255L) << 56
         | (var4[1] & 255L) << 48
         | (var4[2] & 255L) << 40
         | (var4[3] & 255L) << 32
         | (var4[4] & 255L) << 24
         | (var4[5] & 255L) << 16
         | (var4[6] & 255L) << 8
         | var4[7] & 255L;
      var10001 = -1;
      c = var16;
      5 = a<"ã">(
         a<"ã">(new Object[]{var10}, -655584426652847271L, var8),
         0,
         a<"D">(-655925540685717830L, var8),
         a<"D">(-655782824357227947L, var8),
         2,
         -655761763174017735L,
         var8
      );
      0 = a<"ã">(
         a<"ã">(new Object[]{var10}, -655584426652847271L, var8),
         1,
         a<"D">(-655925540685717830L, var8),
         a<"D">(-655445772260664996L, var8),
         4,
         -655761763174017735L,
         var8
      );
      9 = a<"ã">(
         a<"ã">(new Object[]{var10}, -655584426652847271L, var8),
         2,
         a<"D">(-655925540685717830L, var8),
         a<"D">(-655445772260664996L, var8),
         4,
         -655761763174017735L,
         var8
      );
      7 = a<"ã">(
         a<"ã">(new Object[]{var10}, -655584426652847271L, var8),
         3,
         a<"D">(-655925540685717830L, var8),
         a<"D">(-655445772260664996L, var8),
         4,
         -655761763174017735L,
         var8
      );
      6 = a<"ã">(
         a<"ã">(new Object[]{var10}, -655584426652847271L, var8),
         4,
         a<"D">(-655925540685717830L, var8),
         a<"D">(-655445772260664996L, var8),
         1,
         -655761763174017735L,
         var8
      );
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = (int)Constants.ci<"c",365>() & var0[var4]) < 192) {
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
      if (e[var4] != null) {
         return var4;
      } else {
         Object var5 = d[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 29;
               case 1 -> 13;
               case 2 -> 55;
               case 3 -> 58;
               case 4 -> 48;
               case 5 -> 26;
               case 6 -> 18;
               case 7 -> 22;
               case 8 -> 17;
               case 9 -> 61;
               case 10 -> 8;
               case 11 -> 56;
               case 12 -> 59;
               case 13 -> 4;
               case 14 -> 51;
               case 15 -> 62;
               case 16 -> 2;
               case 17 -> 38;
               case 18 -> 1;
               case 19 -> 27;
               case 20 -> 36;
               case 21 -> 15;
               case 22 -> 46;
               case 23 -> 3;
               case 24 -> 43;
               case 25 -> 28;
               case 26 -> 5;
               case 27 -> 0;
               case 28 -> 19;
               case 29 -> 60;
               case 30 -> 24;
               case 31 -> 9;
               case 32 -> 10;
               case 33 -> 33;
               case 34 -> 47;
               case 35 -> 40;
               case 36 -> 39;
               case 37 -> 12;
               case 38 -> 30;
               case 39 -> 49;
               case 40 -> 45;
               case 41 -> 41;
               case 42 -> 25;
               case 43 -> 42;
               case 44 -> 23;
               case 45 -> 35;
               case 46 -> 53;
               case 47 -> 34;
               case 48 -> 21;
               case 49 -> 54;
               case 50 -> 52;
               case 51 -> 63;
               case 52 -> 20;
               case 53 -> 37;
               case 54 -> 14;
               case 55 -> 32;
               case 56 -> 16;
               case 57 -> 11;
               case 58 -> 44;
               case 59 -> 57;
               case 60 -> 6;
               case 61 -> 50;
               case 62 -> 31;
               default -> 7;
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

            e[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      Object[] var10000 = d;
      d[0] = (String)Constants.cs<"c",2334>();
      var10000[1] = (String)Constants.cs<"c",2335>();
      var10000[2] = int.class;
      e[2] = (String)Constants.cs<"c",2336>();
      var10000[3] = (String)Constants.cs<"c",2337>();
      var10000[4] = (String)Constants.cs<"c",2338>();
      var10000[5] = (String)Constants.cs<"c",2339>();
      var10000[6] = (String)Constants.cs<"c",2340>();
      var10000[7] = (String)Constants.cs<"c",2341>();
      var10000[8] = (String)Constants.cs<"c",2342>();
      var10000[9] = (String)Constants.cs<"c",2343>();
      var10000[10] = (String)Constants.cs<"c",2344>();
      var10000[11] = (String)Constants.cs<"c",2345>();
      var10000[12] = (String)Constants.cs<"c",2346>();
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = d[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(e[var4]);
            d[var4] = var5;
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = e[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               d[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     d[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",2347>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",2348>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",2905>(), 0L);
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = e[var4];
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
               d[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",2349>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",2906>(), 0L);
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
                     d[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",2350>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",2351>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",2352>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",2907>(), 0L);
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
         if (var8 != 'm' && var8 != 'o' && var8 != 'D' && var8 != 'u') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 226) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 227) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'm') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'o') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'D') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",2353>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",2354>()))
            .append((String)Constants.cs<"c",2355>())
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
            (String)Constants.cs<"c",2356>() + (String)Constants.cs<"c",2357>() + var1 + (String)Constants.cs<"c",2358>() + var2.toString(), var5
         );
      }
   }
}
