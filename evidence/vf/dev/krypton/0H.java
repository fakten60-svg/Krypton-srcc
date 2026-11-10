package dev.krypton;

import com.mojang.blaze3d.vertex.VertexFormat;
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

public abstract class 0h {
   public static final VertexFormat 5;
   public static final VertexFormat 0;
   public static final VertexFormat 4;
   public static final VertexFormat 8;
   public static final VertexFormat 2;
   private static final Object[] a = new Object[17];
   private static final String[] b = new String[17];

   private _h/* $VF was: 0h*/() {
   }

   static {
      long var9 = d.a(5105646686654403260L, -6581073128305951014L, MethodHandles.lookup().lookupClass()).a(120026236960193L) ^ 84957880184966L;
      a();
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)(var9 << var2 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var0 = new String[10];
      int var6 = 0;
      String var5 = "vp\u0096vÂZ\u0001\u008c\b\tÉº?\n{Õï\b\tÉº?\n{Õï\u0010«þ\u009e\u0096>Få¨0Î \nGû-ü\b½`\u0083\u0081\u0010`#j\b}b\u0002\u0000ëAy\u008b\b,\u0093\u0012\u0090¥Q\u0091»\bvp\u0096vÂZ\u0001\u008c";
      int var7 = "vp\u0096vÂZ\u0001\u008c\b\tÉº?\n{Õï\b\tÉº?\n{Õï\u0010«þ\u009e\u0096>Få¨0Î \nGû-ü\b½`\u0083\u0081\u0010`#j\b}b\u0002\u0000ëAy\u008b\b,\u0093\u0012\u0090¥Q\u0091»\bvp\u0096vÂZ\u0001\u008c"
         .length();
      char var4 = '\b';
      int var12 = -1;

      label28:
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
                     5 = a<"ü">(
                        a<"ü">(a<"ª">(4384370176722959256L, var9), var0[3], a<"k">(4385082744860303568L, var9), 4384312439588046561L, var9),
                        4384580038733332854L,
                        var9
                     );
                     0 = a<"ü">(
                        a<"ü">(
                           a<"ü">(a<"ª">(4384370176722959256L, var9), var0[8], a<"k">(4385082744860303568L, var9), 4384312439588046561L, var9),
                           var0[7],
                           a<"k">(4384741173606823684L, var9),
                           4384312439588046561L,
                           var9
                        ),
                        4384580038733332854L,
                        var9
                     );
                     4 = a<"ü">(
                        a<"ü">(
                           a<"ü">(
                              a<"ü">(a<"ª">(4384370176722959256L, var9), var0[8], a<"k">(4385082744860303568L, var9), 4384312439588046561L, var9),
                              var0[2],
                              a<"k">(4384502668884986930L, var9),
                              4384312439588046561L,
                              var9
                           ),
                           var0[0],
                           a<"k">(4384741173606823684L, var9),
                           4384312439588046561L,
                           var9
                        ),
                        4384580038733332854L,
                        var9
                     );
                     8 = a<"ü">(
                        a<"ü">(
                           a<"ü">(
                              a<"ü">(
                                 a<"ü">(
                                    a<"ü">(a<"ª">(4384370176722959256L, var9), var0[8], a<"k">(4385082744860303568L, var9), 4384312439588046561L, var9),
                                    var0[4],
                                    a<"k">(4384413414639771954L, var9),
                                    4384312439588046561L,
                                    var9
                                 ),
                                 var0[6],
                                 a<"k">(4386236047168846088L, var9),
                                 4384312439588046561L,
                                 var9
                              ),
                              var0[5],
                              a<"k">(4384760399266447284L, var9),
                              4384312439588046561L,
                              var9
                           ),
                           var0[9],
                           a<"k">(4384648468754488508L, var9),
                           4384312439588046561L,
                           var9
                        ),
                        4384580038733332854L,
                        var9
                     );
                     2 = a<"ü">(
                        a<"ü">(
                           a<"ü">(
                              a<"ü">(a<"ª">(4384370176722959256L, var9), var0[8], a<"k">(4385012052215227598L, var9), 4384312439588046561L, var9),
                              var0[1],
                              a<"k">(4384502668884986930L, var9),
                              4384312439588046561L,
                              var9
                           ),
                           var0[0],
                           a<"k">(4384741173606823684L, var9),
                           4384312439588046561L,
                           var9
                        ),
                        4384580038733332854L,
                        var9
                     );
                     return;
                  }

                  var4 = var5.charAt(var12);
                  break;
               default:
                  var0[var6++] = var19;
                  if ((var12 += var4) < var7) {
                     var4 = var5.charAt(var12);
                     continue label28;
                  }

                  var5 = "«þ\u009e\u0096>Få¨0Î \nGû-ü\b\u0096\u009c©â²ÔÈo";
                  var7 = "«þ\u009e\u0096>Få¨0Î \nGû-ü\b\u0096\u009c©â²ÔÈo".length();
                  var4 = 16;
                  var12 = -1;
            }

            var13 = var5.substring(++var12, var12 + var4);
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
         if ((var5 = (int)Constants.ci<"c",202>() & var0[var4]) < 192) {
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
      if (b[var4] != null) {
         return var4;
      } else {
         Object var5 = a[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 44;
               case 1 -> 12;
               case 2 -> 61;
               case 3 -> 46;
               case 4 -> 35;
               case 5 -> 0;
               case 6 -> 32;
               case 7 -> 53;
               case 8 -> 42;
               case 9 -> 21;
               case 10 -> 31;
               case 11 -> 17;
               case 12 -> 23;
               case 13 -> 6;
               case 14 -> 34;
               case 15 -> 19;
               case 16 -> 18;
               case 17 -> 36;
               case 18 -> 26;
               case 19 -> 58;
               case 20 -> 41;
               case 21 -> 59;
               case 22 -> 5;
               case 23 -> 13;
               case 24 -> 63;
               case 25 -> 37;
               case 26 -> 49;
               case 27 -> 38;
               case 28 -> 62;
               case 29 -> 16;
               case 30 -> 14;
               case 31 -> 43;
               case 32 -> 20;
               case 33 -> 7;
               case 34 -> 33;
               case 35 -> 22;
               case 36 -> 52;
               case 37 -> 11;
               case 38 -> 47;
               case 39 -> 8;
               case 40 -> 10;
               case 41 -> 40;
               case 42 -> 2;
               case 43 -> 54;
               case 44 -> 28;
               case 45 -> 25;
               case 46 -> 39;
               case 47 -> 3;
               case 48 -> 55;
               case 49 -> 51;
               case 50 -> 4;
               case 51 -> 60;
               case 52 -> 30;
               case 53 -> 56;
               case 54 -> 45;
               case 55 -> 15;
               case 56 -> 24;
               case 57 -> 48;
               case 58 -> 27;
               case 59 -> 1;
               case 60 -> 29;
               case 61 -> 57;
               case 62 -> 9;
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

            b[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      Object[] var10000 = a;
      a[0] = (String)Constants.cs<"c",1062>();
      var10000[1] = (String)Constants.cs<"c",1063>();
      var10000[2] = (String)Constants.cs<"c",1064>();
      var10000[3] = (String)Constants.cs<"c",1065>();
      var10000[4] = (String)Constants.cs<"c",1066>();
      var10000[5] = (String)Constants.cs<"c",1067>();
      var10000[6] = (String)Constants.cs<"c",1068>();
      var10000[7] = (String)Constants.cs<"c",1069>();
      var10000[8] = (String)Constants.cs<"c",1070>();
      var10000[9] = (String)Constants.cs<"c",1071>();
      var10000[10] = (String)Constants.cs<"c",1072>();
      var10000[11] = (String)Constants.cs<"c",1073>();
      var10000[12] = (String)Constants.cs<"c",1074>();
      var10000[13] = (String)Constants.cs<"c",1075>();
      var10000[14] = (String)Constants.cs<"c",1076>();
      var10000[15] = (String)Constants.cs<"c",1077>();
      var10000[16] = (String)Constants.cs<"c",1078>();
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = a[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(b[var4]);
            a[var4] = var5;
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
      Object var5 = a[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = b[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               a[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     a[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",1079>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",1080>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",1217>(), 0L);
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
      Object var5 = a[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = b[var4];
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
               a[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",1081>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",1218>(), 0L);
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
                     a[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",1082>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",1083>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",1084>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",1219>(), 0L);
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
         if (var8 != 'R' && var8 != 165 && var8 != 'k' && var8 != 181) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 252) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 170) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'R') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 165) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'k') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",1085>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",1086>()))
            .append((String)Constants.cs<"c",1087>())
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
            (String)Constants.cs<"c",1088>() + (String)Constants.cs<"c",1089>() + var1 + (String)Constants.cs<"c",1090>() + var2.toString(), var5
         );
      }
   }
}
