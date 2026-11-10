package dev.krypton;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public interface 0M {
   long b = d.a(-3818843123447047641L, -4768355687758817020L, MethodHandles.lookup().lookupClass()).a(277541087485972L);
   Object[] i = new Object[22];
   String[] j = new String[22];

   static 0M _/* $VF was: 1*/(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = b ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",954>()) & (long)Constants.cl<"c",955>();
      return c<"ï">(new Object[]{var3}, (long)Constants.cl<"c",956>(), var1);
   }

   void _/* $VF was: 6*/(Object[] var1);

   void _/* $VF was: 0*/(Object[] var1);

   default void _/* $VF was: 1*/(Object[] var1) {
      double var4 = (Double)var1[1];
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      long var6 = (var2 ^ (long)Constants.cl<"c",957>()) & (long)Constants.cl<"c",958>();
      Object[] var10006 = new Object[]{null, null, null, false};
      var10006[2] = false;
      var10006[1] = var6;
      var10006[0] = var4;
      c<"g">(this, var10006, (long)Constants.cl<"c",959>(), var2);
   }

   default void _/* $VF was: 7*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      long var4 = (var2 ^ (long)Constants.cl<"c",960>()) & (long)Constants.cl<"c",961>();
      double var10001 = (double)Constants.cd<"c",34>();
      Object[] var10006 = new Object[]{null, null, null, false};
      var10006[2] = false;
      var10006[1] = var4;
      var10006[0] = var10001;
      c<"g">(this, var10006, (long)Constants.cl<"c",962>(), var2);
   }

   default void _/* $VF was: 2*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      long var4 = (var2 ^ (long)Constants.cl<"c",963>()) & (long)Constants.cl<"c",964>();
      double var10001 = (double)Constants.cd<"c",35>();
      Object[] var10006 = new Object[]{null, null, null, true};
      var10006[2] = false;
      var10006[1] = var4;
      var10006[0] = var10001;
      c<"g">(this, var10006, (long)Constants.cl<"c",965>(), var2);
   }

   double _/* $VF was: 2*/(Object[] var1);

   default double _/* $VF was: 3*/(Object[] var1) {
      boolean var4 = (Boolean)var1[1];
      long var2 = (Long)var1[2];
      String var5 = (String)var1[0];
      var2 = b ^ var2;
      long var6 = (var2 ^ (long)Constants.cl<"c",966>()) & (long)Constants.cl<"c",967>();
      int var10002 = c<"g">(var5, (long)Constants.cl<"c",968>(), var2);
      Object[] var10006 = new Object[]{null, null, null, var6};
      var10006[2] = var4;
      var10006[1] = var10002;
      var10006[0] = var5;
      return c<"g">(this, var10006, (long)Constants.cl<"c",969>(), var2);
   }

   default double _/* $VF was: 6*/(Object[] var1) {
      long var3 = (Long)var1[0];
      String var2 = (String)var1[1];
      var3 = b ^ var3;
      long var5 = (var3 ^ (long)Constants.cl<"c",970>()) & (long)Constants.cl<"c",971>();
      int var10002 = c<"g">(var2, (long)Constants.cl<"c",972>(), var3);
      Object[] var10006 = new Object[]{null, null, null, var5};
      var10006[2] = false;
      var10006[1] = var10002;
      var10006[0] = var2;
      return c<"g">(this, var10006, (long)Constants.cl<"c",973>(), var3);
   }

   double _/* $VF was: 1*/(Object[] var1);

   default double _/* $VF was: 5*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      long var10001 = (var2 ^ (long)Constants.cl<"c",974>()) & (long)Constants.cl<"c",975>();
      int var4 = (int)(var10001 >>> 48);
      int var5 = (int)(var10001 << 16 >>> 32);
      int var6 = (int)(var10001 << 48 >>> 48);
      char var8 = (char)var4;
      Object[] var10006 = new Object[]{null, null, null, Integer.valueOf((char)var6)};
      var10006[2] = false;
      var10006[1] = var5;
      var10006[0] = Integer.valueOf(var8);
      return c<"g">(this, var10006, (long)Constants.cl<"c",976>(), var2);
   }

   double _S/* $VF was: 4S*/(Object[] var1);

   default double _/* $VF was: 0*/(Object[] var1) {
      2l var9 = (2l)var1[4];
      long var2 = (Long)var1[0];
      double var4 = (Double)var1[2];
      String var8 = (String)var1[1];
      double var6 = (Double)var1[3];
      var2 = b ^ var2;
      long var10 = (var2 ^ (long)Constants.cl<"c",977>()) & (long)Constants.cl<"c",978>();
      Object[] var10008 = new Object[]{null, null, null, null, var9, false};
      var10008[3] = var10;
      var10008[2] = var6;
      var10008[1] = var4;
      var10008[0] = var8;
      return c<"g">(this, var10008, (long)Constants.cl<"c",979>(), var2);
   }

   double _Y/* $VF was: 9Y*/(Object[] var1);

   double _/* $VF was: 7*/(Object[] var1);

   double _/* $VF was: 4*/(Object[] var1);

   default double _/* $VF was: 8*/(Object[] var1) {
      double var2 = (Double)var1[0];
      long var4 = (Long)var1[1];
      long var6 = (var4 ^ (long)Constants.cl<"c",980>()) & (long)Constants.cl<"c",981>();
      Object[] var10005 = new Object[]{null, null, var6};
      var10005[1] = var2;
      var10005[0] = false;
      return c<"g">(this, var10005, (long)Constants.cl<"c",982>(), var4) / (double)Constants.cd<"c",36>();
   }

   default double _/* $VF was: 9*/(Object[] var1) {
      double var4 = (Double)var1[2];
      long var2 = (Long)var1[0];
      long var6 = (var2 ^ (long)Constants.cl<"c",983>()) & (long)Constants.cl<"c",984>();
      Object[] var10004 = new Object[]{null, var6};
      var10004[0] = var4;
      return c<"g">(this, var10004, (long)Constants.cl<"c",985>(), var2);
   }

   boolean _/* $VF was: 1*/(Object[] var1);

   void _/* $VF was: 5*/(Object[] var1);

   static {
      a();
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (j[var4] != null) {
         return var4;
      } else {
         Object var5 = i[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 22;
               case 1 -> 7;
               case 2 -> 51;
               case 3 -> 39;
               case 4 -> 24;
               case 5 -> 47;
               case 6 -> 8;
               case 7 -> 56;
               case 8 -> 6;
               case 9 -> 1;
               case 10 -> 21;
               case 11 -> 54;
               case 12 -> 26;
               case 13 -> 50;
               case 14 -> 55;
               case 15 -> 53;
               case 16 -> 13;
               case 17 -> 49;
               case 18 -> 0;
               case 19 -> 48;
               case 20 -> 20;
               case 21 -> 42;
               case 22 -> 14;
               case 23 -> 12;
               case 24 -> 16;
               case 25 -> 57;
               case 26 -> 62;
               case 27 -> 40;
               case 28 -> 29;
               case 29 -> 18;
               case 30 -> 3;
               case 31 -> 2;
               case 32 -> 15;
               case 33 -> 34;
               case 34 -> 32;
               case 35 -> 9;
               case 36 -> 27;
               case 37 -> 33;
               case 38 -> 61;
               case 39 -> 46;
               case 40 -> 38;
               case 41 -> 17;
               case 42 -> 30;
               case 43 -> 28;
               case 44 -> 58;
               case 45 -> 36;
               case 46 -> 59;
               case 47 -> 37;
               case 48 -> 10;
               case 49 -> 41;
               case 50 -> 31;
               case 51 -> 19;
               case 52 -> 45;
               case 53 -> 43;
               case 54 -> 25;
               case 55 -> 60;
               case 56 -> 4;
               case 57 -> 52;
               case 58 -> 23;
               case 59 -> 63;
               case 60 -> 11;
               case 61 -> 44;
               case 62 -> 35;
               default -> 5;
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

            j[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      Object[] var10000 = i;
      i[0] = (String)Constants.cs<"c",723>();
      var10000[1] = (String)Constants.cs<"c",724>();
      var10000[2] = void.class;
      j[2] = (String)Constants.cs<"c",725>();
      var10000[3] = (String)Constants.cs<"c",726>();
      var10000[4] = double.class;
      j[4] = (String)Constants.cs<"c",727>();
      var10000[5] = (String)Constants.cs<"c",728>();
      var10000[6] = (String)Constants.cs<"c",729>();
      var10000[7] = int.class;
      j[7] = (String)Constants.cs<"c",730>();
      var10000[8] = (String)Constants.cs<"c",731>();
      var10000[9] = (String)Constants.cs<"c",732>();
      var10000[10] = (String)Constants.cs<"c",733>();
      var10000[11] = (String)Constants.cs<"c",734>();
      var10000[12] = (String)Constants.cs<"c",735>();
      var10000[13] = (String)Constants.cs<"c",736>();
      var10000[14] = (String)Constants.cs<"c",737>();
      var10000[15] = (String)Constants.cs<"c",738>();
      var10000[16] = (String)Constants.cs<"c",739>();
      var10000[17] = (String)Constants.cs<"c",740>();
      var10000[18] = (String)Constants.cs<"c",741>();
      var10000[19] = (String)Constants.cs<"c",742>();
      var10000[20] = (String)Constants.cs<"c",743>();
      var10000[21] = (String)Constants.cs<"c",744>();
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4]);
            i[var4] = var5;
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = j[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               i[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     i[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",745>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",746>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",986>(), 0L);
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = j[var4];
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
               i[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",747>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",987>(), 0L);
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
                     i[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",748>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",749>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",750>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",988>(), 0L);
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
         if (var8 != 197 && var8 != 170 && var8 != 196 && var8 != (int)Constants.ci<"c",189>()) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'g') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 239) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 197) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 170) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 196) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",751>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",752>()))
            .append((String)Constants.cs<"c",753>())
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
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
            (String)Constants.cs<"c",754>() + (String)Constants.cs<"c",755>() + var1 + (String)Constants.cs<"c",756>() + var2.toString(), var5
         );
      }
   }
}
