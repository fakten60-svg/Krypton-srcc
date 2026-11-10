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

public enum 4b {
   public static final 4b 5;
   public static final 4b 4;
   public static final 4b 9;
   private final String 3;
   private static final 4b[] 1;
   private static boolean 6;
   private static final long a = d.a(7525990134835189943L, 5337499297732767622L, MethodHandles.lookup().lookupClass()).a(73338163265427L);
   private static final Object[] b = new Object[14];
   private static final String[] c = new String[14];

   private _b/* $VF was: 4b*/(String var3) {
      this.3 = var3;
   }

   @Override
   public String toString() {
      long var1 = a ^ 129514500305793L;
      return a<"M">(this, 2343137958013794849L, var1);
   }

   private static 4b[] _/* $VF was: 7*/() {
      long var0 = a ^ 138684503221361L;
      return new 4b[]{a<"U">(8607506127869004717L, var0), a<"U">(8608010853082363561L, var0), a<"U">(8607970149289571559L, var0)};
   }

   static {
      a.b804821ee8d998c32.a.init(4b.class, 97);
      long var9 = a ^ 79696669904959L;
      a();
      if (!4()) {
         9(true);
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
      String var5 = "\u0084XÉ\u008b¼\u0006ü=\u0010O¤pð\t\u0082Æ\u008b¼LotÒ+Y¾\bLý\u0012 \u008f½öö\bLý\u0012 \u008f½öö";
      int var7 = "\u0084XÉ\u008b¼\u0006ü=\u0010O¤pð\t\u0082Æ\u008b¼LotÒ+Y¾\bLý\u0012 \u008f½öö\bLý\u0012 \u008f½öö".length();
      char var4 = '\b';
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
                     5 = new 4b(var0[0]);
                     4 = new 4b(var0[1]);
                     9 = new 4b(var0[3]);
                     1 = a<"æ">(-8990489093762794291L, var9);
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

                  var5 = "\u0084XÉ\u008b¼\u0006ü=\u0010O¤pð\t\u0082Æ\u008b¼LotÒ+Y¾";
                  var7 = "\u0084XÉ\u008b¼\u0006ü=\u0010O¤pð\t\u0082Æ\u008b¼LotÒ+Y¾".length();
                  var4 = '\b';
                  var12 = -1;
            }

            var13 = var5.substring(++var12, var12 + var4);
            var10001 = 0;
         }
      }
   }

   public static void _/* $VF was: 9*/(boolean var0) {
      6 = var0;
   }

   public static boolean _/* $VF was: 4*/() {
      return 6;
   }

   public static boolean _/* $VF was: 1*/() {
      boolean var0 = 4();
      return !var0;
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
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
               case 0 -> 3;
               case 1 -> 53;
               case 2 -> 7;
               case 3 -> 11;
               case 4 -> 8;
               case 5 -> 19;
               case 6 -> 22;
               case 7 -> 15;
               case 8 -> 14;
               case 9 -> 58;
               case 10 -> 44;
               case 11 -> 31;
               case 12 -> 46;
               case 13 -> 48;
               case 14 -> 54;
               case 15 -> 21;
               case 16 -> 6;
               case 17 -> 41;
               case 18 -> 40;
               case 19 -> 33;
               case 20 -> 50;
               case 21 -> 32;
               case 22 -> 23;
               case 23 -> 57;
               case 24 -> 55;
               case 25 -> 9;
               case 26 -> 52;
               case 27 -> 24;
               case 28 -> 16;
               case 29 -> 4;
               case 30 -> 13;
               case 31 -> 28;
               case 32 -> 2;
               case 33 -> 17;
               case 34 -> 51;
               case 35 -> 26;
               case 36 -> 61;
               case 37 -> 63;
               case 38 -> 59;
               case 39 -> 38;
               case 40 -> 29;
               case 41 -> 56;
               case 42 -> 47;
               case 43 -> 60;
               case 44 -> 42;
               case 45 -> 34;
               case 46 -> 49;
               case 47 -> 18;
               case 48 -> 43;
               case 49 -> 27;
               case 50 -> 5;
               case 51 -> 12;
               case 52 -> 30;
               case 53 -> 20;
               case 54 -> 0;
               case 55 -> 36;
               case 56 -> 37;
               case 57 -> 45;
               case 58 -> 25;
               case 59 -> 1;
               case 60 -> 39;
               case 61 -> 35;
               case 62 -> 10;
               default -> 62;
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
      b[0] = "\u0012z .\t#\u0019u1ab!\rv";
      b[1] = "\u001b)Opw\u0001\u0010&^?\u001a\u0001\u0010;J";
      b[2] = "s_3Hq4xP\"\u0007\f,kW+N";
      b[3] = ";d|\u001f4g&q~^1;kc";
      b[4] = "\u0004\u0002~{'r4<cn%31`.|j";
      b[5] = "C\u0007-\u00108ss90\u0005:2ve}\u0017u";
      b[6] = "\u000786Ra|\f7'\u001d\u0000r\u0007<#G";
      b[7] = "?\u0004Rif\u0017=\u0005_\ne\u0012d\t[Mu{9HDwb\u0012bE\f;\u001bBzLF0|\u0007p\u001a\u0007\n$\u000bd\u0017Kf&\nit";
      b[8] = "N\u001dhy&x\u0005\u001f3(E/t@&h{q\u0010\nm&x";
      b[9] = "\u001dc9\n55Vab[Vd'>w\u001bh<Ct<Uk[";
      b[10] = "qe\u0004.nh:g_\u007f\r7K9^sle%r\\(=";
      b[11] = "#TVv\u0001#hV\r'bq\u0019\b\f+\u0003.wC\u000epR";
      b[12] = "y_\r#TF2]Vr7\u0015C\u0003W~VK-HU%\u0007";
      b[13] = "N6o:h\u0012\u000544k\u000bGti)c{F\u0013,#5:";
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

            if (var12.getName().equals("java.lang.Object")) {
               StringBuffer var19 = new StringBuffer();
               var19.append("NoSuchFieldException in ").append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b(472005624972748L, 0L);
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

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(472005624972748L, 0L);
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

            if (var23.getName().equals("java.lang.Object")) {
               StringBuffer var28 = new StringBuffer();
               var28.append("NoSuchMethodException in ").append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append(", ");
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(472005624972748L, 0L);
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
         if (var8 != 'M' && var8 != 203 && var8 != 'U' && var8 != 239) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 216) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 230) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'M') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 203) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'U') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append(" : ")
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : " null "))
            .append(" : ")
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
         throw new RuntimeException("dev/krypton/4b" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
