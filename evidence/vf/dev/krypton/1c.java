package dev.krypton;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public record 1C(double 3, double 1, double 9, double 5) {
   private static final long a = d.a(-7898304107803246320L, 8336713057385876202L, MethodHandles.lookup().lookupClass()).a(87369906995431L);
   private static final Object[] b = new Object[7];
   private static final String[] c = new String[7];

   public boolean _/* $VF was: 1*/(double param1, double param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/1C.a J
      // 03: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2302 ]
      // 06: lxor
      // 07: lstore 5
      // 09: invokestatic dev/krypton/1Z.0 ()I
      // 0c: istore 7
      // 0e: dload 1
      // 0f: aload 0
      // 10: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2303 ]
      // 13: lload 5
      // 15: invokedynamic ª (Ljava/lang/Object;JJ)D bsm=dev/krypton/1C.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: iload 7
      // 1c: ifne 49
      // 1f: dcmpl
      // 20: iflt af
      // 23: goto 2a
      // 26: invokestatic dev/krypton/1C.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 29: athrow
      // 2a: dload 1
      // 2b: aload 0
      // 2c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2304 ]
      // 2f: lload 5
      // 31: invokedynamic ª (Ljava/lang/Object;JJ)D bsm=dev/krypton/1C.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: aload 0
      // 37: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2305 ]
      // 3a: lload 5
      // 3c: invokedynamic ª (Ljava/lang/Object;JJ)D bsm=dev/krypton/1C.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: dadd
      // 42: goto 49
      // 45: invokestatic dev/krypton/1C.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 48: athrow
      // 49: iload 7
      // 4b: ifne 78
      // 4e: dcmpg
      // 4f: ifge af
      // 52: goto 59
      // 55: invokestatic dev/krypton/1C.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 58: athrow
      // 59: dload 3
      // 5a: aload 0
      // 5b: iload 7
      // 5d: ifne 85
      // 60: goto 67
      // 63: invokestatic dev/krypton/1C.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 66: athrow
      // 67: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2306 ]
      // 6a: lload 5
      // 6c: invokedynamic ª (Ljava/lang/Object;JJ)D bsm=dev/krypton/1C.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: goto 78
      // 74: invokestatic dev/krypton/1C.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 77: athrow
      // 78: dcmpl
      // 79: iflt af
      // 7c: dload 3
      // 7d: aload 0
      // 7e: goto 85
      // 81: invokestatic dev/krypton/1C.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 84: athrow
      // 85: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2307 ]
      // 88: lload 5
      // 8a: invokedynamic ª (Ljava/lang/Object;JJ)D bsm=dev/krypton/1C.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: aload 0
      // 90: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2308 ]
      // 93: lload 5
      // 95: invokedynamic ª (Ljava/lang/Object;JJ)D bsm=dev/krypton/1C.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a: dadd
      // 9b: dcmpg
      // 9c: iload 7
      // 9e: ifne ac
      // a1: ifge af
      // a4: goto ab
      // a7: invokestatic dev/krypton/1C.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // aa: athrow
      // ab: bipush 1
      // ac: goto b0
      // af: bipush 0
      // b0: ireturn
   }

   public double _/* $VF was: 7*/() {
      long var1 = a ^ (long)Constants.cl<"c",2309>();
      return a<"ª">(this, (long)Constants.cl<"c",2310>(), var1) + a<"ª">(this, (long)Constants.cl<"c",2311>(), var1);
   }

   public double _/* $VF was: 3*/() {
      long var1 = a ^ (long)Constants.cl<"c",2312>();
      return a<"ª">(this, (long)Constants.cl<"c",2313>(), var1) + a<"ª">(this, (long)Constants.cl<"c",2314>(), var1);
   }

   public double _/* $VF was: 9*/() {
      long var1 = a ^ (long)Constants.cl<"c",2315>();
      return a<"ª">(this, (long)Constants.cl<"c",2316>(), var1);
   }

   public double _/* $VF was: 2*/() {
      long var1 = a ^ (long)Constants.cl<"c",2317>();
      return a<"ª">(this, (long)Constants.cl<"c",2318>(), var1);
   }

   public double _/* $VF was: 0*/() {
      long var1 = a ^ (long)Constants.cl<"c",2319>();
      return a<"ª">(this, (long)Constants.cl<"c",2320>(), var1);
   }

   public double _/* $VF was: 1*/() {
      long var1 = a ^ (long)Constants.cl<"c",2321>();
      return a<"ª">(this, (long)Constants.cl<"c",2322>(), var1);
   }

   static {
      a();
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
               case 0 -> 22;
               case 1 -> 56;
               case 2 -> 5;
               case 3 -> 49;
               case 4 -> 42;
               case 5 -> 15;
               case 6 -> 58;
               case 7 -> 0;
               case 8 -> 23;
               case 9 -> 29;
               case 10 -> 39;
               case 11 -> 1;
               case 12 -> 27;
               case 13 -> 40;
               case 14 -> 31;
               case 15 -> 3;
               case 16 -> 16;
               case 17 -> 17;
               case 18 -> 53;
               case 19 -> 41;
               case 20 -> 13;
               case 21 -> 35;
               case 22 -> 50;
               case 23 -> 28;
               case 24 -> 55;
               case 25 -> 26;
               case 26 -> 44;
               case 27 -> 2;
               case 28 -> 52;
               case 29 -> 32;
               case 30 -> 4;
               case 31 -> 54;
               case 32 -> 45;
               case 33 -> 6;
               case 34 -> 19;
               case 35 -> 60;
               case 36 -> 43;
               case 37 -> 7;
               case 38 -> 47;
               case 39 -> 25;
               case 40 -> 33;
               case 41 -> 10;
               case 42 -> 21;
               case 43 -> 38;
               case 44 -> 59;
               case 45 -> 34;
               case 46 -> 14;
               case 47 -> 8;
               case 48 -> 46;
               case 49 -> 24;
               case 50 -> 51;
               case 51 -> 20;
               case 52 -> 48;
               case 53 -> 57;
               case 54 -> 11;
               case 55 -> 9;
               case 56 -> 36;
               case 57 -> 37;
               case 58 -> 63;
               case 59 -> 30;
               case 60 -> 62;
               case 61 -> 61;
               case 62 -> 18;
               default -> 12;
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
      b[0] = (String)Constants.cs<"c",1936>();
      var10000[1] = double.class;
      c[1] = (String)Constants.cs<"c",1937>();
      var10000[2] = (String)Constants.cs<"c",1938>();
      var10000[3] = (String)Constants.cs<"c",1939>();
      var10000[4] = (String)Constants.cs<"c",1940>();
      var10000[5] = (String)Constants.cs<"c",1941>();
      var10000[6] = (String)Constants.cs<"c",1942>();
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

            if (var12.getName().equals((String)Constants.cs<"c",1943>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",1944>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",2323>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",1945>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",2324>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",1946>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",1947>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",1948>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",2325>(), 0L);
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
         if (var8 != 170 && var8 != 'M' && var8 != 251 && var8 != 'K') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 199) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'z') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 170) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'M') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 251) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",1949>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",1950>()))
            .append((String)Constants.cs<"c",1951>())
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
            (String)Constants.cs<"c",1952>() + (String)Constants.cs<"c",1953>() + var1 + (String)Constants.cs<"c",1954>() + var2.toString(), var5
         );
      }
   }
}
