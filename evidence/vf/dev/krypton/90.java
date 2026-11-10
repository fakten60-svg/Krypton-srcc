package dev.krypton;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import net.minecraft.class_11280.class_11281;

public class 90 implements class_11281 {
   float 6;
   float 5;
   float 0;
   float 2;
   float 9;
   float 1;
   float 7;
   float 8;
   float 3;
   private static final long a = d.a(-1055819730883854761L, -8085695931433438945L, MethodHandles.lookup().lookupClass()).a(225985837608499L);
   private static final Object[] b = new Object[17];
   private static final String[] c = new String[17];

   private _0/* $VF was: 90*/() {
   }

   public void method_71104(ByteBuffer var1) {
      long var2 = a ^ (long)Constants.cl<"c",47140>();
      a<"Ì">(
         a<"Ì">(
            a<"Ì">(
               a<"Ì">(
                  a<"Ì">(
                     a<"Ê">(var1, (long)Constants.cl<"c",47141>(), var2),
                     a<"W">(this, (long)Constants.cl<"c",47142>(), var2),
                     a<"W">(this, (long)Constants.cl<"c",47143>(), var2),
                     (long)Constants.cl<"c",47144>(),
                     var2
                  ),
                  a<"W">(this, (long)Constants.cl<"c",47145>(), var2),
                  (long)Constants.cl<"c",47146>(),
                  var2
               ),
               a<"W">(this, (long)Constants.cl<"c",47147>(), var2),
               a<"W">(this, (long)Constants.cl<"c",47148>(), var2),
               (long)Constants.cl<"c",47149>(),
               var2
            ),
            a<"W">(this, (long)Constants.cl<"c",47150>(), var2),
            a<"W">(this, (long)Constants.cl<"c",47151>(), var2),
            (long)Constants.cl<"c",47152>(),
            var2
         ),
         a<"W">(this, (long)Constants.cl<"c",47153>(), var2),
         a<"W">(this, (long)Constants.cl<"c",47154>(), var2),
         (long)Constants.cl<"c",47155>(),
         var2
      );
   }

   @Override
   public boolean equals(Object var1) {
      return false;
   }

   static {
      a.b804821ee8d998c32.a.init(90.class, 49);
      a();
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
               case 0 -> 25;
               case 1 -> 54;
               case 2 -> 45;
               case 3 -> 30;
               case 4 -> 13;
               case 5 -> 41;
               case 6 -> 56;
               case 7 -> 47;
               case 8 -> 63;
               case 9 -> 2;
               case 10 -> 6;
               case 11 -> 16;
               case 12 -> 37;
               case 13 -> 59;
               case 14 -> 32;
               case 15 -> 33;
               case 16 -> 44;
               case 17 -> 7;
               case 18 -> 60;
               case 19 -> 20;
               case 20 -> 42;
               case 21 -> 34;
               case 22 -> 31;
               case 23 -> 28;
               case 24 -> 57;
               case 25 -> 38;
               case 26 -> 53;
               case 27 -> 0;
               case 28 -> 17;
               case 29 -> 27;
               case 30 -> 15;
               case 31 -> 8;
               case 32 -> 49;
               case 33 -> 1;
               case 34 -> 48;
               case 35 -> 18;
               case 36 -> 46;
               case 37 -> 55;
               case 38 -> 43;
               case 39 -> 35;
               case 40 -> 36;
               case 41 -> 51;
               case 42 -> 61;
               case 43 -> 23;
               case 44 -> 26;
               case 45 -> 62;
               case 46 -> 39;
               case 47 -> 22;
               case 48 -> 50;
               case 49 -> 19;
               case 50 -> 5;
               case 51 -> 10;
               case 52 -> 40;
               case 53 -> 21;
               case 54 -> 58;
               case 55 -> 3;
               case 56 -> 9;
               case 57 -> 12;
               case 58 -> 24;
               case 59 -> 11;
               case 60 -> 14;
               case 61 -> 29;
               case 62 -> 4;
               default -> 52;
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
      b[0] = (String)Constants.cs<"c",28906>();
      var10000[1] = float.class;
      c[1] = (String)Constants.cs<"c",28907>();
      var10000[2] = (String)Constants.cs<"c",28908>();
      var10000[3] = (String)Constants.cs<"c",28909>();
      var10000[4] = (String)Constants.cs<"c",28910>();
      var10000[5] = (String)Constants.cs<"c",28911>();
      var10000[6] = (String)Constants.cs<"c",28912>();
      var10000[7] = (String)Constants.cs<"c",28913>();
      var10000[8] = (String)Constants.cs<"c",28914>();
      var10000[9] = (String)Constants.cs<"c",28915>();
      var10000[10] = (String)Constants.cs<"c",28916>();
      var10000[11] = (String)Constants.cs<"c",28917>();
      var10000[12] = (String)Constants.cs<"c",28918>();
      var10000[13] = (String)Constants.cs<"c",28919>();
      var10000[14] = (String)Constants.cs<"c",28920>();
      var10000[15] = (String)Constants.cs<"c",28921>();
      var10000[16] = (String)Constants.cs<"c",28922>();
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

            if (var12.getName().equals((String)Constants.cs<"c",28923>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",28924>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",47156>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",28925>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",47157>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",28926>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",28927>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",28928>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",47158>(), 0L);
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
         if (var8 != 'W' && var8 != 250 && var8 != 214 && var8 != 'A') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 204) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 202) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'W') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 250) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 214) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",28929>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",28930>()))
            .append((String)Constants.cs<"c",28931>())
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
            (String)Constants.cs<"c",28932>() + (String)Constants.cs<"c",28933>() + var1 + (String)Constants.cs<"c",28934>() + var2.toString(), var5
         );
      }
   }
}
