package dev.krypton;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class 37 extends 3V {
   private final 4T 4;
   private final 2l 9n;
   private final double 9S;
   private static final long a = d.a(-2458409810834040520L, -8371243464118890831L, MethodHandles.lookup().lookupClass()).a(188344996670032L);
   private static final Object[] C = new Object[27];
   private static final String[] D = new String[27];

   public _7/* $VF was: 37*/(long var1, 4T var3) {
      var1 = a ^ var1;
      long var4 = (var1 ^ (long)Constants.cl<"c",9656>()) & (long)Constants.cl<"c",9657>();
      long var6 = (var1 ^ (long)Constants.cl<"c",9658>()) & (long)Constants.cl<"c",9659>();
      long var8 = (var1 ^ (long)Constants.cl<"c",9660>()) & (long)Constants.cl<"c",9661>();
      long var10 = (var1 ^ (long)Constants.cl<"c",9662>()) & (long)Constants.cl<"c",9663>();
      long var12 = (var1 ^ (long)Constants.cl<"c",9664>()) & (long)Constants.cl<"c",9665>();
      long var14 = (var1 ^ (long)Constants.cl<"c",9666>()) & (long)Constants.cl<"c",9667>();
      super(var3.0(new Object[]{var4}), var3.0(new Object[]{var14}), var12, var3.4(new Object[]{var8}), var3.7(new Object[]{var6}));
      this.4 = var3;
      this.9n = j<"e">(j<"e">(var3, new Object[]{var14}, (long)Constants.cl<"c",9668>(), var1), new Object[]{var10}, (long)Constants.cl<"c",9669>(), var1);
      this.9S = j<"e">(var3, new Object[]{var8}, (long)Constants.cl<"c",9670>(), var1);
   }

   @Override
   protected void _A/* $VF was: 3A*/(Object[] var1) {
      double var4 = (Double)var1[2];
      long var2 = (Long)var1[1];
      2l var6 = (2l)var1[0];
      long var10001 = (var2 ^ (long)Constants.cl<"c",9671>()) & (long)Constants.cl<"c",9672>();
      int var7 = (int)(var10001 >>> 32);
      long var8 = var10001 << 32 >>> 32;
      long var10 = (var2 ^ (long)Constants.cl<"c",9673>()) & (long)Constants.cl<"c",9674>();
      j<"e">(j<"Z">(this, (long)Constants.cl<"c",9675>(), var2), new Object[]{var10, var6}, (long)Constants.cl<"c",9676>(), var2);
      4T var10000 = j<"Z">(this, (long)Constants.cl<"c",9677>(), var2);
      Object[] var10005 = new Object[]{null, null, var8};
      var10005[1] = var7;
      var10005[0] = var4;
      j<"e">(var10000, var10005, (long)Constants.cl<"c",9678>(), var2);
   }

   @Override
   protected void _7/* $VF was: 37*/(Object[] var1) {
      long var5 = (Long)var1[2];
      double var3 = (Double)var1[1];
      2l var2 = (2l)var1[0];
      long var10001 = (var5 ^ (long)Constants.cl<"c",9679>()) & (long)Constants.cl<"c",9680>();
      int var7 = (int)(var10001 >>> 32);
      long var8 = var10001 << 32 >>> 32;
      long var10 = (var5 ^ (long)Constants.cl<"c",9681>()) & (long)Constants.cl<"c",9682>();
      j<"e">(j<"Z">(this, (long)Constants.cl<"c",9683>(), var5), new Object[]{var10, var2}, (long)Constants.cl<"c",9684>(), var5);
      4T var10000 = j<"Z">(this, (long)Constants.cl<"c",9685>(), var5);
      Object[] var10005 = new Object[]{null, null, var8};
      var10005[1] = var7;
      var10005[0] = var3;
      j<"e">(var10000, var10005, (long)Constants.cl<"c",9686>(), var5);
      j<"e">(
         j<"Q">((long)Constants.cl<"c",9687>(), var5),
         j<"Z">(j<"Q">((long)Constants.cl<"c",9688>(), var5), (long)Constants.cl<"c",9689>(), var5),
         (long)Constants.cl<"c",9690>(),
         var5
      );
   }

   @Override
   protected void _/* $VF was: 3*/(int var1, int var2, short var3) {
      long var4 = (long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48;
      long var10001 = (var4 ^ (long)Constants.cl<"c",9691>()) & (long)Constants.cl<"c",9692>();
      int var6 = (int)(var10001 >>> 32);
      long var7 = var10001 << 32 >>> 32;
      long var9 = (var4 ^ (long)Constants.cl<"c",9693>()) & (long)Constants.cl<"c",9694>();
      j<"e">(
         j<"Z">(this, (long)Constants.cl<"c",9695>(), var4),
         new Object[]{var9, j<"Z">(this, (long)Constants.cl<"c",9696>(), var4)},
         (long)Constants.cl<"c",9697>(),
         var4
      );
      4T var10000 = j<"Z">(this, (long)Constants.cl<"c",9698>(), var4);
      double var11 = j<"Z">(this, (long)Constants.cl<"c",9699>(), var4);
      Object[] var10005 = new Object[]{null, null, var7};
      var10005[1] = var6;
      var10005[0] = var11;
      j<"e">(var10000, var10005, (long)Constants.cl<"c",9700>(), var4);
      j<"e">(
         j<"Q">((long)Constants.cl<"c",9701>(), var4),
         j<"Z">(j<"Q">((long)Constants.cl<"c",9702>(), var4), (long)Constants.cl<"c",9703>(), var4),
         (long)Constants.cl<"c",9704>(),
         var4
      );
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
               case 0 -> 32;
               case 1 -> 16;
               case 2 -> 45;
               case 3 -> 40;
               case 4 -> 26;
               case 5 -> 33;
               case 6 -> 50;
               case 7 -> 27;
               case 8 -> 44;
               case 9 -> 52;
               case 10 -> 12;
               case 11 -> 39;
               case 12 -> 51;
               case 13 -> 29;
               case 14 -> 19;
               case 15 -> 25;
               case 16 -> 21;
               case 17 -> 18;
               case 18 -> 31;
               case 19 -> 13;
               case 20 -> 62;
               case 21 -> 48;
               case 22 -> 60;
               case 23 -> 47;
               case 24 -> 17;
               case 25 -> 59;
               case 26 -> 10;
               case 27 -> 34;
               case 28 -> 11;
               case 29 -> 7;
               case 30 -> 1;
               case 31 -> 0;
               case 32 -> 9;
               case 33 -> 41;
               case 34 -> 38;
               case 35 -> 46;
               case 36 -> 49;
               case 37 -> 54;
               case 38 -> 14;
               case 39 -> 55;
               case 40 -> 36;
               case 41 -> 58;
               case 42 -> 57;
               case 43 -> 28;
               case 44 -> 35;
               case 45 -> 2;
               case 46 -> 30;
               case 47 -> 23;
               case 48 -> 61;
               case 49 -> 3;
               case 50 -> 6;
               case 51 -> 4;
               case 52 -> 5;
               case 53 -> 15;
               case 54 -> 56;
               case 55 -> 8;
               case 56 -> 24;
               case 57 -> 42;
               case 58 -> 37;
               case 59 -> 20;
               case 60 -> 22;
               case 61 -> 53;
               case 62 -> 43;
               default -> 63;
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
      C[0] = (String)Constants.cs<"c",6328>();
      var10000[1] = (String)Constants.cs<"c",6329>();
      var10000[2] = (String)Constants.cs<"c",6330>();
      var10000[3] = double.class;
      D[3] = (String)Constants.cs<"c",6331>();
      var10000[4] = (String)Constants.cs<"c",6332>();
      var10000[5] = (String)Constants.cs<"c",6333>();
      var10000[6] = void.class;
      D[6] = (String)Constants.cs<"c",6334>();
      var10000[7] = (String)Constants.cs<"c",6335>();
      var10000[8] = (String)Constants.cs<"c",6336>();
      var10000[9] = (String)Constants.cs<"c",6337>();
      var10000[10] = (String)Constants.cs<"c",6338>();
      var10000[11] = (String)Constants.cs<"c",6339>();
      var10000[12] = (String)Constants.cs<"c",6340>();
      var10000[13] = (String)Constants.cs<"c",6341>();
      var10000[14] = (String)Constants.cs<"c",6342>();
      var10000[15] = (String)Constants.cs<"c",6343>();
      var10000[16] = (String)Constants.cs<"c",6344>();
      var10000[17] = (String)Constants.cs<"c",6345>();
      var10000[18] = (String)Constants.cs<"c",6346>();
      var10000[19] = (String)Constants.cs<"c",6347>();
      var10000[20] = (String)Constants.cs<"c",6348>();
      var10000[21] = (String)Constants.cs<"c",6349>();
      var10000[22] = (String)Constants.cs<"c",6350>();
      var10000[23] = (String)Constants.cs<"c",6351>();
      var10000[24] = (String)Constants.cs<"c",6352>();
      var10000[25] = (String)Constants.cs<"c",6353>();
      var10000[26] = (String)Constants.cs<"c",6354>();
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

            if (var12.getName().equals((String)Constants.cs<"c",6355>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",6356>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = n((long)Constants.cl<"c",9705>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",6357>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = n((long)Constants.cl<"c",9706>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",6358>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",6359>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",6360>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = n((long)Constants.cl<"c",9707>(), 0L);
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
         if (var8 != 'Z' && var8 != 'D' && var8 != 'Q' && var8 != 'b') {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'e') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'K') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'Z') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'D') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'Q') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",6361>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",6362>()))
            .append((String)Constants.cs<"c",6363>())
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
            (String)Constants.cs<"c",6364>() + (String)Constants.cs<"c",6365>() + var1 + (String)Constants.cs<"c",6366>() + var2.toString(), var5
         );
      }
   }
}
