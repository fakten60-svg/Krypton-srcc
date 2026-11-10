package dev.krypton;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public record 3C(float 0, float 9, float 6, float 1, float 3, float 5, float 4, float 7, float 2) {
   private static final long a = d.a(1567260150292364223L, -2127160706548616866L, MethodHandles.lookup().lookupClass()).a(144571536461916L);
   private static final Object[] b = new Object[12];
   private static final String[] c = new String[12];

   public float _/* $VF was: 4*/() {
      long var1 = a ^ (long)Constants.cl<"c",10587>();
      return a<"ú">(this, (long)Constants.cl<"c",10588>(), var1);
   }

   public float _/* $VF was: 7*/() {
      long var1 = a ^ (long)Constants.cl<"c",10589>();
      return a<"ú">(this, (long)Constants.cl<"c",10590>(), var1);
   }

   public float _/* $VF was: 8*/() {
      long var1 = a ^ (long)Constants.cl<"c",10591>();
      return a<"ú">(this, (long)Constants.cl<"c",10592>(), var1);
   }

   public float _/* $VF was: 5*/() {
      long var1 = a ^ (long)Constants.cl<"c",10593>();
      return a<"ú">(this, (long)Constants.cl<"c",10594>(), var1);
   }

   public float _/* $VF was: 0*/() {
      long var1 = a ^ (long)Constants.cl<"c",10595>();
      return a<"ú">(this, (long)Constants.cl<"c",10596>(), var1);
   }

   public float _/* $VF was: 1*/() {
      long var1 = a ^ (long)Constants.cl<"c",10597>();
      return a<"ú">(this, (long)Constants.cl<"c",10598>(), var1);
   }

   public float _/* $VF was: 3*/() {
      long var1 = a ^ (long)Constants.cl<"c",10599>();
      return a<"ú">(this, (long)Constants.cl<"c",10600>(), var1);
   }

   public float _/* $VF was: 6*/() {
      long var1 = a ^ (long)Constants.cl<"c",10601>();
      return a<"ú">(this, (long)Constants.cl<"c",10602>(), var1);
   }

   public float _/* $VF was: 2*/() {
      long var1 = a ^ (long)Constants.cl<"c",10603>();
      return a<"ú">(this, (long)Constants.cl<"c",10604>(), var1);
   }

   static {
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
               case 0 -> 44;
               case 1 -> 10;
               case 2 -> 62;
               case 3 -> 29;
               case 4 -> 33;
               case 5 -> 22;
               case 6 -> 63;
               case 7 -> 55;
               case 8 -> 0;
               case 9 -> 13;
               case 10 -> 3;
               case 11 -> 41;
               case 12 -> 12;
               case 13 -> 9;
               case 14 -> 47;
               case 15 -> 8;
               case 16 -> 15;
               case 17 -> 42;
               case 18 -> 35;
               case 19 -> 46;
               case 20 -> 1;
               case 21 -> 50;
               case 22 -> 24;
               case 23 -> 53;
               case 24 -> 45;
               case 25 -> 54;
               case 26 -> 40;
               case 27 -> 16;
               case 28 -> 61;
               case 29 -> 51;
               case 30 -> 28;
               case 31 -> 49;
               case 32 -> 5;
               case 33 -> 4;
               case 34 -> 60;
               case 35 -> 32;
               case 36 -> 52;
               case 37 -> 37;
               case 38 -> 43;
               case 39 -> 18;
               case 40 -> 36;
               case 41 -> 26;
               case 42 -> 48;
               case 43 -> 21;
               case 44 -> 34;
               case 45 -> 30;
               case 46 -> 58;
               case 47 -> 14;
               case 48 -> 17;
               case 49 -> 56;
               case 50 -> 27;
               case 51 -> 25;
               case 52 -> 6;
               case 53 -> 19;
               case 54 -> 39;
               case 55 -> 7;
               case 56 -> 59;
               case 57 -> 31;
               case 58 -> 57;
               case 59 -> 2;
               case 60 -> 23;
               case 61 -> 11;
               case 62 -> 38;
               default -> 20;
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
      b[0] = (String)Constants.cs<"c",6842>();
      var10000[1] = float.class;
      c[1] = (String)Constants.cs<"c",6843>();
      var10000[2] = (String)Constants.cs<"c",6844>();
      var10000[3] = (String)Constants.cs<"c",6845>();
      var10000[4] = (String)Constants.cs<"c",6846>();
      var10000[5] = (String)Constants.cs<"c",6847>();
      var10000[6] = (String)Constants.cs<"c",6848>();
      var10000[7] = (String)Constants.cs<"c",6849>();
      var10000[8] = (String)Constants.cs<"c",6850>();
      var10000[9] = (String)Constants.cs<"c",6851>();
      var10000[10] = (String)Constants.cs<"c",6852>();
      var10000[11] = (String)Constants.cs<"c",6853>();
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

            if (var12.getName().equals((String)Constants.cs<"c",6854>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",6855>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",10605>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",6856>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",10606>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",6857>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",6858>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",6859>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",10607>(), 0L);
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
         if (var8 != 250 && var8 != 'P' && var8 != 254 && var8 != 'B') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'l') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'Z') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 250) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'P') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 254) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",6860>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",6861>()))
            .append((String)Constants.cs<"c",6862>())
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
            (String)Constants.cs<"c",6863>() + (String)Constants.cs<"c",6864>() + var1 + (String)Constants.cs<"c",6865>() + var2.toString(), var5
         );
      }
   }
}
