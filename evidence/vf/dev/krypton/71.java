package dev.krypton;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_4587;

public class 71 implements 1J {
   public class_4587 9;
   public 9x 6;
   public float 1;
   public double 4;
   public double 0;
   public double 7;
   private static String[] 5;
   private static final long a = d.a(-2902476456488897170L, -3073363350456393469L, MethodHandles.lookup().lookupClass()).a(178918220890920L);
   private static final Object[] b = new Object[12];
   private static final String[] c = new String[12];

   public _1/* $VF was: 71*/(class_4587 var1, 9x var2, float var3, double var4, double var6, double var8) {
      long var10 = a ^ (long)Constants.cl<"c",42943>();
      super();
      a<"I">(this, var1, (long)Constants.cl<"c",42944>(), var10);
      String[] var10000 = 0();
      a<"I">(this, var2, (long)Constants.cl<"c",42945>(), var10);
      a<"I">(this, var3, (long)Constants.cl<"c",42946>(), var10);
      String[] var12 = var10000;

      try {
         a<"I">(this, var4, (long)Constants.cl<"c",42947>(), var10);
         a<"I">(this, var6, (long)Constants.cl<"c",42948>(), var10);
         a<"I">(this, var8, (long)Constants.cl<"c",42949>(), var10);
         if (var12 == null) {
            0Z.7(new String[1]);
         }
      } catch (2Q var13) {
         throw a(var13);
      }
   }

   public static void _/* $VF was: 4*/(String[] var0) {
      5 = var0;
   }

   public static String[] _/* $VF was: 0*/() {
      return 5;
   }

   static {
      a();
      if (0() == null) {
         4(new String[4]);
      }
   }

   private static 2Q a(2Q var0) {
      return var0;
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
               case 0 -> 42;
               case 1 -> 41;
               case 2 -> 17;
               case 3 -> 12;
               case 4 -> 25;
               case 5 -> 37;
               case 6 -> 21;
               case 7 -> 44;
               case 8 -> 11;
               case 9 -> 29;
               case 10 -> 49;
               case 11 -> 51;
               case 12 -> 39;
               case 13 -> 30;
               case 14 -> 60;
               case 15 -> 3;
               case 16 -> 63;
               case 17 -> 28;
               case 18 -> 8;
               case 19 -> 53;
               case 20 -> 62;
               case 21 -> 18;
               case 22 -> 6;
               case 23 -> 27;
               case 24 -> 2;
               case 25 -> 54;
               case 26 -> 57;
               case 27 -> 34;
               case 28 -> 16;
               case 29 -> 15;
               case 30 -> 22;
               case 31 -> 61;
               case 32 -> 36;
               case 33 -> 33;
               case 34 -> 45;
               case 35 -> 48;
               case 36 -> 26;
               case 37 -> 40;
               case 38 -> 32;
               case 39 -> 59;
               case 40 -> 46;
               case 41 -> 50;
               case 42 -> 24;
               case 43 -> 4;
               case 44 -> 10;
               case 45 -> 43;
               case 46 -> 9;
               case 47 -> 56;
               case 48 -> 19;
               case 49 -> 1;
               case 50 -> 14;
               case 51 -> 7;
               case 52 -> 13;
               case 53 -> 23;
               case 54 -> 20;
               case 55 -> 55;
               case 56 -> 47;
               case 57 -> 52;
               case 58 -> 35;
               case 59 -> 58;
               case 60 -> 38;
               case 61 -> 5;
               case 62 -> 31;
               default -> 0;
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
      b[0] = (String)Constants.cs<"c",25867>();
      var10000[1] = double.class;
      c[1] = (String)Constants.cs<"c",25868>();
      var10000[2] = float.class;
      c[2] = (String)Constants.cs<"c",25869>();
      var10000[3] = (String)Constants.cs<"c",25870>();
      var10000[4] = (String)Constants.cs<"c",25871>();
      var10000[5] = (String)Constants.cs<"c",25872>();
      var10000[6] = (String)Constants.cs<"c",25873>();
      var10000[7] = (String)Constants.cs<"c",25874>();
      var10000[8] = (String)Constants.cs<"c",25875>();
      var10000[9] = (String)Constants.cs<"c",25876>();
      var10000[10] = (String)Constants.cs<"c",25877>();
      var10000[11] = (String)Constants.cs<"c",25878>();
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

            if (var12.getName().equals((String)Constants.cs<"c",25879>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",25880>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",42950>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",25881>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",42951>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",25882>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",25883>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",25884>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",42952>(), 0L);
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
         if (var8 != 237 && var8 != 'I' && var8 != 240 && var8 != 'r') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 194) {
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
            if (var8 == 237) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'I') {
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
            .append((String)Constants.cs<"c",25885>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",25886>()))
            .append((String)Constants.cs<"c",25887>())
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
            (String)Constants.cs<"c",25888>() + (String)Constants.cs<"c",25889>() + var1 + (String)Constants.cs<"c",25890>() + var2.toString(), var5
         );
      }
   }
}
