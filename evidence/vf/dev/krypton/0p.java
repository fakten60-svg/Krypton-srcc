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

public class 0p implements class_11281 {
   float 2;
   float 0;
   float 4;
   float 8q;
   float 5;
   float 9;
   float 3;
   float 6;
   float 1;
   float 7;
   float 8;
   private static final long a = d.a(-2695031783655865962L, 7364186200959886018L, MethodHandles.lookup().lookupClass()).a(81360429471696L);
   private static final Object[] b = new Object[18];
   private static final String[] c = new String[18];

   private _p/* $VF was: 0p*/() {
   }

   public void method_71104(ByteBuffer var1) {
      long var2 = a ^ (long)Constants.cl<"c",1254>();
      a<"k">(
         a<"k">(
            a<"k">(
               a<"è">(var1, (long)Constants.cl<"c",1255>(), var2),
               a<"Ú">(this, (long)Constants.cl<"c",1256>(), var2),
               a<"Ú">(this, (long)Constants.cl<"c",1257>(), var2),
               a<"Ú">(this, (long)Constants.cl<"c",1258>(), var2),
               a<"Ú">(this, (long)Constants.cl<"c",1259>(), var2),
               (long)Constants.cl<"c",1260>(),
               var2
            ),
            a<"Ú">(this, (long)Constants.cl<"c",1261>(), var2),
            a<"Ú">(this, (long)Constants.cl<"c",1262>(), var2),
            a<"Ú">(this, (long)Constants.cl<"c",1263>(), var2),
            a<"Ú">(this, (long)Constants.cl<"c",1264>(), var2),
            (long)Constants.cl<"c",1265>(),
            var2
         ),
         a<"Ú">(this, (long)Constants.cl<"c",1266>(), var2),
         a<"Ú">(this, (long)Constants.cl<"c",1267>(), var2),
         a<"Ú">(this, (long)Constants.cl<"c",1268>(), var2),
         (float)Constants.cf<"c",8>(),
         (long)Constants.cl<"c",1269>(),
         var2
      );
   }

   @Override
   public boolean equals(Object var1) {
      return false;
   }

   static {
      a.b804821ee8d998c32.a.init(0p.class, 180);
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
               case 0 -> 36;
               case 1 -> 37;
               case 2 -> 47;
               case 3 -> 13;
               case 4 -> 30;
               case 5 -> 40;
               case 6 -> 26;
               case 7 -> 14;
               case 8 -> 23;
               case 9 -> 17;
               case 10 -> 61;
               case 11 -> 60;
               case 12 -> 11;
               case 13 -> 5;
               case 14 -> 54;
               case 15 -> 55;
               case 16 -> 58;
               case 17 -> 9;
               case 18 -> 48;
               case 19 -> 39;
               case 20 -> 38;
               case 21 -> 21;
               case 22 -> 1;
               case 23 -> 16;
               case 24 -> 63;
               case 25 -> 27;
               case 26 -> 10;
               case 27 -> 8;
               case 28 -> 20;
               case 29 -> 33;
               case 30 -> 45;
               case 31 -> 56;
               case 32 -> 28;
               case 33 -> 35;
               case 34 -> 24;
               case 35 -> 46;
               case 36 -> 42;
               case 37 -> 34;
               case 38 -> 4;
               case 39 -> 41;
               case 40 -> 50;
               case 41 -> 53;
               case 42 -> 25;
               case 43 -> 51;
               case 44 -> 52;
               case 45 -> 59;
               case 46 -> 2;
               case 47 -> 22;
               case 48 -> 0;
               case 49 -> 49;
               case 50 -> 44;
               case 51 -> 6;
               case 52 -> 43;
               case 53 -> 3;
               case 54 -> 15;
               case 55 -> 32;
               case 56 -> 12;
               case 57 -> 62;
               case 58 -> 29;
               case 59 -> 19;
               case 60 -> 7;
               case 61 -> 18;
               case 62 -> 31;
               default -> 57;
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
      b[0] = (String)Constants.cs<"c",1166>();
      var10000[1] = float.class;
      c[1] = (String)Constants.cs<"c",1167>();
      var10000[2] = (String)Constants.cs<"c",1168>();
      var10000[3] = (String)Constants.cs<"c",1169>();
      var10000[4] = (String)Constants.cs<"c",1170>();
      var10000[5] = (String)Constants.cs<"c",1171>();
      var10000[6] = (String)Constants.cs<"c",1172>();
      var10000[7] = (String)Constants.cs<"c",1173>();
      var10000[8] = (String)Constants.cs<"c",1174>();
      var10000[9] = (String)Constants.cs<"c",1175>();
      var10000[10] = (String)Constants.cs<"c",1176>();
      var10000[11] = (String)Constants.cs<"c",1177>();
      var10000[12] = (String)Constants.cs<"c",1178>();
      var10000[13] = (String)Constants.cs<"c",1179>();
      var10000[14] = (String)Constants.cs<"c",1180>();
      var10000[15] = (String)Constants.cs<"c",1181>();
      var10000[16] = (String)Constants.cs<"c",1182>();
      var10000[17] = (String)Constants.cs<"c",1183>();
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

   private static native Field b(Class var0, String var1, Class var2);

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

            if (var12.getName().equals((String)Constants.cs<"c",1184>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",1185>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",1270>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",1186>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",1271>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",1187>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",1188>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",1189>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",1272>(), 0L);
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
         if (var8 != 218 && var8 != 'H' && var8 != 206 && var8 != 'Z') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'k') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 232) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 218) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'H') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 206) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",1190>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",1191>()))
            .append((String)Constants.cs<"c",1192>())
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
            (String)Constants.cs<"c",1193>() + (String)Constants.cs<"c",1194>() + var1 + (String)Constants.cs<"c",1195>() + var2.toString(), var5
         );
      }
   }
}
