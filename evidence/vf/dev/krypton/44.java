package dev.krypton;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140SizeCalculator;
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
import net.minecraft.class_11280;

public class 44 {
   public static final int 6;
   private static final 0p 2;
   private static final class_11280 4;
   private static final long a = d.a(-1554909392379081364L, -3767129152028076739L, MethodHandles.lookup().lookupClass()).a(54488477788790L);
   private static final Object[] b = new Object[28];
   private static final String[] c = new String[28];

   public static void _/* $VF was: 8*/(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      a<"i">(a<"¥">((long)Constants.cl<"c",19399>(), var1), (long)Constants.cl<"c",19400>(), var1);
   }

   public static GpuBufferSlice _/* $VF was: 6*/(Object[] var0) {
      long var1 = (Long)var0[7];
      var1 = a ^ var1;
      a<"e">(a<"¥">((long)Constants.cl<"c",19401>(), var1), (Float)var0[0], (long)Constants.cl<"c",19402>(), var1);
      a<"e">(a<"¥">((long)Constants.cl<"c",19403>(), var1), (Float)var0[1], (long)Constants.cl<"c",19404>(), var1);
      a<"e">(a<"¥">((long)Constants.cl<"c",19405>(), var1), (Float)var0[2], (long)Constants.cl<"c",19406>(), var1);
      a<"e">(a<"¥">((long)Constants.cl<"c",19407>(), var1), (Float)var0[3], (long)Constants.cl<"c",19408>(), var1);
      a<"e">(a<"¥">((long)Constants.cl<"c",19409>(), var1), (Float)var0[4], (long)Constants.cl<"c",19410>(), var1);
      a<"e">(a<"¥">((long)Constants.cl<"c",19411>(), var1), (Float)var0[5], (long)Constants.cl<"c",19412>(), var1);
      a<"e">(a<"¥">((long)Constants.cl<"c",19413>(), var1), (Float)var0[6], (long)Constants.cl<"c",19414>(), var1);
      a<"e">(a<"¥">((long)Constants.cl<"c",19415>(), var1), (Float)var0[8], (long)Constants.cl<"c",19416>(), var1);
      a<"e">(a<"¥">((long)Constants.cl<"c",19417>(), var1), (Float)var0[9], (long)Constants.cl<"c",19418>(), var1);
      a<"e">(a<"¥">((long)Constants.cl<"c",19419>(), var1), (Float)var0[10], (long)Constants.cl<"c",19420>(), var1);
      a<"e">(a<"¥">((long)Constants.cl<"c",19421>(), var1), (Float)var0[11], (long)Constants.cl<"c",19422>(), var1);
      return a<"i">(a<"¥">((long)Constants.cl<"c",19423>(), var1), a<"¥">((long)Constants.cl<"c",19424>(), var1), (long)Constants.cl<"c",19425>(), var1);
   }

   static {
      a.b804821ee8d998c32.a.init(44.class, 119);
      long var11 = a ^ 2278839899060L;
      a();
      Cipher var8;
      Cipher var10000 = var8 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var9 = 1; var9 < 8; var9++) {
         var10003[var9] = (byte)(var11 << var9 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var10 = var8.doFinal("\u009f\u009cÃ¢\u0097\u0098\u001d\"¦ßz©\f$iÅ\u00adÙ%¿ªµÐnìß\u0016pÐ%Ìø".getBytes("ISO-8859-1"));
      String var15 = a(var10).intern();
      byte var10001 = -1;
      String var7 = var15;
      Cipher var2;
      var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var11 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 8737292268610353611L;
      byte[] var6 = var2.doFinal(
         new byte[]{
            (byte)(var4 >>> 56),
            (byte)(var4 >>> 48),
            (byte)(var4 >>> 40),
            (byte)(var4 >>> 32),
            (byte)(var4 >>> 24),
            (byte)(var4 >>> 16),
            (byte)(var4 >>> 8),
            (byte)var4
         }
      );
      long var17 = (var6[0] & 255L) << 56
         | (var6[1] & 255L) << 48
         | (var6[2] & 255L) << 40
         | (var6[3] & 255L) << 32
         | (var6[4] & 255L) << 24
         | (var6[5] & 255L) << 16
         | (var6[6] & 255L) << 8
         | var6[7] & 255L;
      var10001 = -1;
      long var0 = var17;
      6 = a<"i">(
         a<"i">(a<"i">(a<"i">(new Std140SizeCalculator(), 8777904992012012563L, var11), 8777904992012012563L, var11), 8777904992012012563L, var11),
         8777562598898886571L,
         var11
      );
      2 = new 0p();
      4 = new class_11280(var7, a<"¥">(8777746016295711104L, var11), (int)var0);
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = (int)Constants.ci<"c",2164>() & var0[var4]) < 192) {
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
               case 0 -> 63;
               case 1 -> 52;
               case 2 -> 11;
               case 3 -> 5;
               case 4 -> 6;
               case 5 -> 25;
               case 6 -> 8;
               case 7 -> 36;
               case 8 -> 43;
               case 9 -> 16;
               case 10 -> 60;
               case 11 -> 47;
               case 12 -> 58;
               case 13 -> 45;
               case 14 -> 53;
               case 15 -> 34;
               case 16 -> 18;
               case 17 -> 54;
               case 18 -> 26;
               case 19 -> 12;
               case 20 -> 10;
               case 21 -> 2;
               case 22 -> 35;
               case 23 -> 29;
               case 24 -> 21;
               case 25 -> 22;
               case 26 -> 24;
               case 27 -> 32;
               case 28 -> 62;
               case 29 -> 46;
               case 30 -> 37;
               case 31 -> 19;
               case 32 -> 7;
               case 33 -> 13;
               case 34 -> 4;
               case 35 -> 33;
               case 36 -> 41;
               case 37 -> 40;
               case 38 -> 48;
               case 39 -> 3;
               case 40 -> 0;
               case 41 -> 27;
               case 42 -> 1;
               case 43 -> 59;
               case 44 -> 57;
               case 45 -> 51;
               case 46 -> 31;
               case 47 -> 30;
               case 48 -> 55;
               case 49 -> 44;
               case 50 -> 23;
               case 51 -> 15;
               case 52 -> 50;
               case 53 -> 56;
               case 54 -> 9;
               case 55 -> 42;
               case 56 -> 14;
               case 57 -> 39;
               case 58 -> 20;
               case 59 -> 38;
               case 60 -> 61;
               case 61 -> 28;
               case 62 -> 17;
               default -> 49;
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
      b[0] = (String)Constants.cs<"c",10518>();
      var10000[1] = float.class;
      c[1] = (String)Constants.cs<"c",10519>();
      var10000[2] = (String)Constants.cs<"c",10520>();
      var10000[3] = (String)Constants.cs<"c",10521>();
      var10000[4] = (String)Constants.cs<"c",10522>();
      var10000[5] = (String)Constants.cs<"c",10523>();
      var10000[6] = void.class;
      c[6] = (String)Constants.cs<"c",10524>();
      var10000[7] = (String)Constants.cs<"c",10525>();
      var10000[8] = int.class;
      c[8] = (String)Constants.cs<"c",10526>();
      var10000[9] = (String)Constants.cs<"c",10527>();
      var10000[10] = (String)Constants.cs<"c",10528>();
      var10000[11] = (String)Constants.cs<"c",10529>();
      var10000[12] = (String)Constants.cs<"c",10530>();
      var10000[13] = (String)Constants.cs<"c",10531>();
      var10000[14] = (String)Constants.cs<"c",10532>();
      var10000[15] = (String)Constants.cs<"c",10533>();
      var10000[16] = (String)Constants.cs<"c",10534>();
      var10000[17] = (String)Constants.cs<"c",10535>();
      var10000[18] = (String)Constants.cs<"c",10536>();
      var10000[19] = (String)Constants.cs<"c",10537>();
      var10000[20] = (String)Constants.cs<"c",10538>();
      var10000[21] = (String)Constants.cs<"c",10539>();
      var10000[22] = (String)Constants.cs<"c",10540>();
      var10000[23] = (String)Constants.cs<"c",10541>();
      var10000[24] = (String)Constants.cs<"c",10542>();
      var10000[25] = (String)Constants.cs<"c",10543>();
      var10000[26] = (String)Constants.cs<"c",10544>();
      var10000[27] = (String)Constants.cs<"c",10545>();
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

            if (var12.getName().equals((String)Constants.cs<"c",10546>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",10547>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",19426>(), 0L);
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

   private static native Method b(Class var0, String var1, Class var2, int var3, Class[] var4);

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

            if (var23.getName().equals((String)Constants.cs<"c",10548>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",19427>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",10549>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",10550>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",10551>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",19428>(), 0L);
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
         if (var8 != 227 && var8 != 'e' && var8 != 165 && var8 != 'g') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'i') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 208) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 227) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'e') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 165) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",10552>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",10553>()))
            .append((String)Constants.cs<"c",10554>())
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
            (String)Constants.cs<"c",10555>() + (String)Constants.cs<"c",10556>() + var1 + (String)Constants.cs<"c",10557>() + var2.toString(), var5
         );
      }
   }
}
