package dev.krypton;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.function.Consumer;
import net.minecraft.class_437;

public class 3Q extends 3V {
   private final Consumer 4;
   private final class_437 2;
   private static final long a = d.a(-631744697802332780L, 7575119827459632134L, MethodHandles.lookup().lookupClass()).a(235020537180678L);
   private static final Object[] C = new Object[12];
   private static final String[] D = new String[12];

   public _Q/* $VF was: 3Q*/(String var1, 2l var2, long var3, Consumer var5, class_437 var6) {
      var3 = a ^ var3;
      long var7 = (var3 ^ (long)Constants.cl<"c",13317>()) & (long)Constants.cl<"c",13318>();
      super(var1, var2, var7, (double)Constants.cd<"c",1281>(), null);
      this.4 = var5;
      this.2 = var6;
   }

   @Override
   protected void _A/* $VF was: 3A*/(Object[] var1) {
   }

   @Override
   protected void _7/* $VF was: 37*/(Object[] var1) {
      long var2 = (Long)var1[2];
      j<"g">(j<"ó">(this, (long)Constants.cl<"c",13319>(), var2), var1[0], (long)Constants.cl<"c",13320>(), var2);
      j<"g">(j<"ì">((long)Constants.cl<"c",13321>(), var2), j<"ó">(this, (long)Constants.cl<"c",13322>(), var2), (long)Constants.cl<"c",13323>(), var2);
   }

   @Override
   protected void _/* $VF was: 3*/(int var1, int var2, short var3) {
      long var4 = (long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48;
      j<"g">(j<"ì">((long)Constants.cl<"c",13324>(), var4), j<"ó">(this, (long)Constants.cl<"c",13325>(), var4), (long)Constants.cl<"c",13326>(), var4);
   }

   static {
      d();
   }

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (D[var4] != null) {
         return var4;
      } else {
         Object var5 = C[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 38;
               case 1 -> 59;
               case 2 -> 0;
               case 3 -> 54;
               case 4 -> 62;
               case 5 -> 31;
               case 6 -> 58;
               case 7 -> 50;
               case 8 -> 3;
               case 9 -> 20;
               case 10 -> 21;
               case 11 -> 46;
               case 12 -> 52;
               case 13 -> 29;
               case 14 -> 5;
               case 15 -> 18;
               case 16 -> 11;
               case 17 -> 6;
               case 18 -> 53;
               case 19 -> 63;
               case 20 -> 8;
               case 21 -> 37;
               case 22 -> 27;
               case 23 -> 41;
               case 24 -> 48;
               case 25 -> 22;
               case 26 -> 43;
               case 27 -> 15;
               case 28 -> 45;
               case 29 -> 7;
               case 30 -> 12;
               case 31 -> 13;
               case 32 -> 28;
               case 33 -> 35;
               case 34 -> 44;
               case 35 -> 2;
               case 36 -> 61;
               case 37 -> 49;
               case 38 -> 30;
               case 39 -> 55;
               case 40 -> 4;
               case 41 -> 36;
               case 42 -> 60;
               case 43 -> 47;
               case 44 -> 10;
               case 45 -> 32;
               case 46 -> 1;
               case 47 -> 26;
               case 48 -> 9;
               case 49 -> 14;
               case 50 -> 25;
               case 51 -> 19;
               case 52 -> 39;
               case 53 -> 23;
               case 54 -> 24;
               case 55 -> 17;
               case 56 -> 40;
               case 57 -> 51;
               case 58 -> 57;
               case 59 -> 16;
               case 60 -> 33;
               case 61 -> 34;
               case 62 -> 56;
               default -> 42;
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

            D[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void d() {
      Object[] var10000 = C;
      C[0] = (String)Constants.cs<"c",7878>();
      var10000[1] = (String)Constants.cs<"c",7879>();
      var10000[2] = void.class;
      D[2] = (String)Constants.cs<"c",7880>();
      var10000[3] = (String)Constants.cs<"c",7881>();
      var10000[4] = (String)Constants.cs<"c",7882>();
      var10000[5] = (String)Constants.cs<"c",7883>();
      var10000[6] = (String)Constants.cs<"c",7884>();
      var10000[7] = (String)Constants.cs<"c",7885>();
      var10000[8] = (String)Constants.cs<"c",7886>();
      var10000[9] = (String)Constants.cs<"c",7887>();
      var10000[10] = (String)Constants.cs<"c",7888>();
      var10000[11] = (String)Constants.cs<"c",7889>();
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = C[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(D[var4]);
            C[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field g(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field h(Class var0, String var1, Class var2) {
      Field var3 = g(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = h(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field o(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = C[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = D[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = g(var12, var10, var11);
            if (var13 != null) {
               C[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = h(var14[var15], var10, var11);
                  if (var13 != null) {
                     C[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",7890>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",7891>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = n((long)Constants.cl<"c",13327>(), 0L);
            }
         }
      }
   }

   private static Method g(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method h(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = g(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = h(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method p(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = C[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = D[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = n(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = g(var23, var10, var15, var13, var14);
            if (var26 != null) {
               C[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",7892>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = n((long)Constants.cl<"c",13328>(), 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = h(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     C[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",7893>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",7894>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",7895>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = n((long)Constants.cl<"c",13329>(), 0L);
            }
         }
      }
   }

   private static MethodHandle d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 243 && var8 != 223 && var8 != 236 && var8 != 197) {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'g') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 164) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 243) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 223) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 236) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",7896>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",7897>()))
            .append((String)Constants.cs<"c",7898>())
            .append(var15.toString());
         throw new RuntimeException(var13.toString());
      }
   }

   private static Object d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = d(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite j(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException(
            (String)Constants.cs<"c",7899>() + (String)Constants.cs<"c",7900>() + var1 + (String)Constants.cs<"c",7901>() + var2.toString(), var5
         );
      }
   }
}
