package dev.krypton;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class 1Z {
   private static long 9;
   private static double 5;
   private static boolean 6;
   private static int 3;
   private static final long a = d.a(-6131086376372415100L, -7374072894385024658L, MethodHandles.lookup().lookupClass()).a(40340105773643L);
   private static final Object[] b = new Object[22];
   private static final String[] c = new String[22];

   private _Z/* $VF was: 1Z*/() {
   }

   public static void _/* $VF was: 5*/(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",3244>()) & (long)Constants.cl<"c",3245>();
      long var5 = a<"£">((long)Constants.cl<"c",3246>(), var1);

      double var10000;
      label17: {
         try {
            if (a<"õ">((long)Constants.cl<"c",3247>(), var1) == 0L) {
               var10000 = (double)Constants.cd<"c",183>();
               break label17;
            }
         } catch (2Q var7) {
            throw a(var7);
         }

         var10000 = a<"£">(
            (double)Constants.cd<"c",184>(),
            a<"£">(
               (double)Constants.cd<"c",185>(),
               (var5 - a<"õ">((long)Constants.cl<"c",3248>(), var1)) / (double)Constants.cd<"c",186>(),
               (long)Constants.cl<"c",3249>(),
               var1
            ),
            (long)Constants.cl<"c",3250>(),
            var1
         );
      }

      a<"Ú">(var10000, (long)Constants.cl<"c",3251>(), var1);
      a<"Ú">(var5, (long)Constants.cl<"c",3252>(), var1);
      a<"Ú">(
         a<"d">(
            a<"õ">((long)Constants.cl<"c",3253>(), var1),
            new Object[]{var3, a<"õ">((long)Constants.cl<"c",3254>(), var1)},
            (long)Constants.cl<"c",3255>(),
            var1
         ),
         (long)Constants.cl<"c",3256>(),
         var1
      );
   }

   public static double _/* $VF was: 1*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Double
      // 07: invokevirtual java/lang/Double.doubleValue ()D
      // 0a: dstore 3
      // 0b: dup
      // 0c: bipush 2
      // 0d: aaload
      // 0e: checkcast java/lang/Long
      // 11: invokevirtual java/lang/Long.longValue ()J
      // 14: lstore 5
      // 16: dup
      // 17: bipush 0
      // 18: aaload
      // 19: checkcast java/lang/Double
      // 1c: invokevirtual java/lang/Double.doubleValue ()D
      // 1f: dstore 1
      // 20: pop
      // 21: getstatic dev/krypton/1Z.a J
      // 24: lload 5
      // 26: lxor
      // 27: lstore 5
      // 29: invokestatic dev/krypton/1Z.5 ()I
      // 2c: istore 9
      // 2e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3257 ]
      // 31: lload 5
      // 33: invokedynamic õ (JJ)Z bsm=dev/krypton/1Z.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: ifeq 41
      // 3b: dload 3
      // 3c: dreturn
      // 3d: invokestatic dev/krypton/1Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 40: athrow
      // 41: dload 1
      // 42: dload 3
      // 43: dload 1
      // 44: dsub
      // 45: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3258 ]
      // 48: lload 5
      // 4a: invokedynamic õ (JJ)D bsm=dev/krypton/1Z.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: dneg
      // 50: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 187 ]
      // 53: dmul
      // 54: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 188 ]
      // 57: aload 0
      // 58: bipush 3
      // 59: aaload
      // 5a: checkcast java/lang/Double
      // 5d: invokevirtual java/lang/Double.doubleValue ()D
      // 60: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3259 ]
      // 63: lload 5
      // 65: invokedynamic £ (DDJJ)D bsm=dev/krypton/1Z.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: ddiv
      // 6b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3260 ]
      // 6e: lload 5
      // 70: invokedynamic £ (DJJ)D bsm=dev/krypton/1Z.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: dneg
      // 76: dmul
      // 77: dadd
      // 78: dstore 10
      // 7a: dload 10
      // 7c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3261 ]
      // 7f: lload 5
      // 81: lcmp
      // 82: ifle 96
      // 85: iload 9
      // 87: ifeq ac
      // 8a: dload 3
      // 8b: dsub
      // 8c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3262 ]
      // 8f: lload 5
      // 91: invokedynamic £ (DJJ)D bsm=dev/krypton/1Z.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 189 ]
      // 99: dcmpg
      // 9a: ifge af
      // 9d: goto a4
      // a0: invokestatic dev/krypton/1Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // a3: athrow
      // a4: dload 3
      // a5: goto ac
      // a8: invokestatic dev/krypton/1Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // ab: athrow
      // ac: goto b1
      // af: dload 10
      // b1: dreturn
   }

   static {
      long var0 = a ^ 78297991393733L;
      a();
      a<"Ú">(0.016666666666666666, -7484844771955141770L, var0);
      8(86);
   }

   public static void _/* $VF was: 8*/(int var0) {
      3 = var0;
   }

   public static int _/* $VF was: 5*/() {
      return 3;
   }

   public static int _/* $VF was: 0*/() {
      int var0 = 5();
      return var0 == 0 ? 12 : 0;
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
               case 0 -> 9;
               case 1 -> 60;
               case 2 -> 16;
               case 3 -> 19;
               case 4 -> 13;
               case 5 -> 50;
               case 6 -> 32;
               case 7 -> 25;
               case 8 -> 22;
               case 9 -> 27;
               case 10 -> 12;
               case 11 -> 43;
               case 12 -> 57;
               case 13 -> 51;
               case 14 -> 8;
               case 15 -> 61;
               case 16 -> 48;
               case 17 -> 46;
               case 18 -> 35;
               case 19 -> 58;
               case 20 -> 1;
               case 21 -> 41;
               case 22 -> 3;
               case 23 -> 21;
               case 24 -> 40;
               case 25 -> 37;
               case 26 -> 18;
               case 27 -> 38;
               case 28 -> 29;
               case 29 -> 39;
               case 30 -> 56;
               case 31 -> 45;
               case 32 -> 31;
               case 33 -> 59;
               case 34 -> 23;
               case 35 -> 30;
               case 36 -> 7;
               case 37 -> 63;
               case 38 -> 24;
               case 39 -> 14;
               case 40 -> 15;
               case 41 -> 33;
               case 42 -> 62;
               case 43 -> 36;
               case 44 -> 52;
               case 45 -> 2;
               case 46 -> 53;
               case 47 -> 20;
               case 48 -> 5;
               case 49 -> 6;
               case 50 -> 11;
               case 51 -> 4;
               case 52 -> 17;
               case 53 -> 49;
               case 54 -> 28;
               case 55 -> 0;
               case 56 -> 54;
               case 57 -> 10;
               case 58 -> 55;
               case 59 -> 44;
               case 60 -> 26;
               case 61 -> 34;
               case 62 -> 42;
               default -> 47;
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
      b[0] = (String)Constants.cs<"c",2612>();
      var10000[1] = double.class;
      c[1] = (String)Constants.cs<"c",2613>();
      var10000[2] = (String)Constants.cs<"c",2614>();
      var10000[3] = (String)Constants.cs<"c",2615>();
      var10000[4] = boolean.class;
      c[4] = (String)Constants.cs<"c",2616>();
      var10000[5] = (String)Constants.cs<"c",2617>();
      var10000[6] = (String)Constants.cs<"c",2618>();
      var10000[7] = long.class;
      c[7] = (String)Constants.cs<"c",2619>();
      var10000[8] = (String)Constants.cs<"c",2620>();
      var10000[9] = (String)Constants.cs<"c",2621>();
      var10000[10] = (String)Constants.cs<"c",2622>();
      var10000[11] = (String)Constants.cs<"c",2623>();
      var10000[12] = (String)Constants.cs<"c",2624>();
      var10000[13] = (String)Constants.cs<"c",2625>();
      var10000[14] = (String)Constants.cs<"c",2626>();
      var10000[15] = (String)Constants.cs<"c",2627>();
      var10000[16] = (String)Constants.cs<"c",2628>();
      var10000[17] = (String)Constants.cs<"c",2629>();
      var10000[18] = (String)Constants.cs<"c",2630>();
      var10000[19] = (String)Constants.cs<"c",2631>();
      var10000[20] = (String)Constants.cs<"c",2632>();
      var10000[21] = (String)Constants.cs<"c",2633>();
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

            if (var12.getName().equals((String)Constants.cs<"c",2634>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",2635>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",3263>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",2636>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",3264>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",2637>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",2638>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",2639>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",3265>(), 0L);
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
         if (var8 != 'x' && var8 != 'O' && var8 != 245 && var8 != 218) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'd') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 163) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'x') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'O') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 245) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",2640>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",2641>()))
            .append((String)Constants.cs<"c",2642>())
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
            (String)Constants.cs<"c",2643>() + (String)Constants.cs<"c",2644>() + var1 + (String)Constants.cs<"c",2645>() + var2.toString(), var5
         );
      }
   }
}
