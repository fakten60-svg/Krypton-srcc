package dev.krypton;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class 4j extends 4q {
   private final boolean 1;
   private boolean 7;
   private static final long a = dev.krypton.d.a(-1846885639076580184L, 3358153248660860768L, MethodHandles.lookup().lookupClass()).a(117713459117072L);
   private static final Object[] b = new Object[16];
   private static final String[] g = new String[16];

   public _j/* $VF was: 4j*/(int var1, long var2, boolean var4) {
      var2 = a ^ var2;
      long var5 = (var2 ^ (long)Constants.cl<"c",20576>()) & (long)Constants.cl<"c",20577>();
      super(var1, var5);
      b<"C">(this, var4, (long)Constants.cl<"c",20578>(), var2);
      this.1 = var4;
   }

   public void _/* $VF was: 5*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = (var2 ^ (long)Constants.cl<"c",20579>()) & (long)Constants.cl<"c",20580>();
      int var6 = 1Q.3();

      4j var10000;
      boolean var10001;
      label22: {
         label21: {
            try {
               var10000 = this;
               var10001 = b<"V">(this, (long)Constants.cl<"c",20581>(), var2);
               if (var6 != 0) {
                  break label22;
               }

               if (!var10001) {
                  break label21;
               }
            } catch (2Q var7) {
               throw a(var7);
            }

            var10001 = false;
            break label22;
         }

         var10001 = true;
      }

      Object[] var10004 = new Object[]{null, var10001};
      var10004[0] = var4;
      b<"z">(var10000, var10004, (long)Constants.cl<"c",20582>(), var2);
   }

   public boolean _/* $VF was: 3*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      return b<"V">(this, (long)Constants.cl<"c",20583>(), var2);
   }

   public boolean _/* $VF was: 7*/(long var1) {
      var1 = a ^ var1;
      return b<"V">(this, (long)Constants.cl<"c",20584>(), var1);
   }

   public void _/* $VF was: 7*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var5 = (var2 ^ (long)Constants.cl<"c",20585>()) & (long)Constants.cl<"c",20586>();
      b<"C">(this, (Boolean)var1[1], (long)Constants.cl<"c",20587>(), var2);
      b<"z">(this, new Object[]{var5}, (long)Constants.cl<"c",20588>(), var2);
   }

   @Override
   public boolean _/* $VF was: 1*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: invokestatic dev/krypton/1Q.5 ()I
      // 0f: istore 4
      // 11: aload 0
      // 12: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20589 ]
      // 15: lload 2
      // 16: invokedynamic V (Ljava/lang/Object;JJ)Z bsm=dev/krypton/4j.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: iload 4
      // 1d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20590 ]
      // 20: lload 2
      // 21: lcmp
      // 22: iflt 32
      // 25: ifeq 44
      // 28: aload 0
      // 29: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20591 ]
      // 2c: lload 2
      // 2d: invokedynamic V (Ljava/lang/Object;JJ)Z bsm=dev/krypton/4j.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: if_icmpne 47
      // 35: goto 3c
      // 38: invokestatic dev/krypton/4j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3b: athrow
      // 3c: bipush 1
      // 3d: goto 44
      // 40: invokestatic dev/krypton/4j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 43: athrow
      // 44: goto 48
      // 47: bipush 0
      // 48: ireturn
   }

   @Override
   public native void _/* $VF was: 3*/(Object[] var1);

   @Override
   public native void _/* $VF was: 9*/(Object[] var1);

   @Override
   public void _/* $VF was: 0*/(Object[] var1) {
      long var2 = (Long)var1[0];
      int var4 = (Integer)var1[1];
      long var5 = var2 << 16 | (long)var4 << 48 >>> 48;
      long var7 = (var5 ^ (long)Constants.cl<"c",20592>()) & (long)Constants.cl<"c",20593>();
      Object[] var10004 = new Object[]{null, b<"V">(this, (long)Constants.cl<"c",20594>(), var5)};
      var10004[0] = var7;
      b<"z">(this, var10004, (long)Constants.cl<"c",20595>(), var5);
   }

   static {
      a.b804821ee8d998c32.a.init(4j.class, 177);
      b();
   }

   private static 2Q a(2Q var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      } else {
         Object var5 = b[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 15;
               case 1 -> 25;
               case 2 -> 30;
               case 3 -> 36;
               case 4 -> 8;
               case 5 -> 17;
               case 6 -> 4;
               case 7 -> 61;
               case 8 -> 41;
               case 9 -> 6;
               case 10 -> 10;
               case 11 -> 43;
               case 12 -> 37;
               case 13 -> 42;
               case 14 -> 9;
               case 15 -> 48;
               case 16 -> 50;
               case 17 -> 51;
               case 18 -> 21;
               case 19 -> 18;
               case 20 -> 24;
               case 21 -> 33;
               case 22 -> 44;
               case 23 -> 40;
               case 24 -> 16;
               case 25 -> 62;
               case 26 -> 28;
               case 27 -> 54;
               case 28 -> 55;
               case 29 -> 19;
               case 30 -> 20;
               case 31 -> 22;
               case 32 -> 32;
               case 33 -> 60;
               case 34 -> 58;
               case 35 -> 31;
               case 36 -> 12;
               case 37 -> 57;
               case 38 -> 34;
               case 39 -> 29;
               case 40 -> 59;
               case 41 -> 0;
               case 42 -> 52;
               case 43 -> 56;
               case 44 -> 3;
               case 45 -> 38;
               case 46 -> 35;
               case 47 -> 49;
               case 48 -> 11;
               case 49 -> 39;
               case 50 -> 53;
               case 51 -> 13;
               case 52 -> 7;
               case 53 -> 47;
               case 54 -> 26;
               case 55 -> 46;
               case 56 -> 5;
               case 57 -> 27;
               case 58 -> 1;
               case 59 -> 63;
               case 60 -> 23;
               case 61 -> 14;
               case 62 -> 2;
               default -> 45;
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

            g[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      Object[] var10000 = b;
      b[0] = (String)Constants.cs<"c",11768>();
      var10000[1] = boolean.class;
      g[1] = (String)Constants.cs<"c",11769>();
      var10000[2] = (String)Constants.cs<"c",11770>();
      var10000[3] = (String)Constants.cs<"c",11771>();
      var10000[4] = (String)Constants.cs<"c",11772>();
      var10000[5] = void.class;
      g[5] = (String)Constants.cs<"c",11773>();
      var10000[6] = (String)Constants.cs<"c",11774>();
      var10000[7] = (String)Constants.cs<"c",11775>();
      var10000[8] = (String)Constants.cs<"c",11776>();
      var10000[9] = (String)Constants.cs<"c",11777>();
      var10000[10] = (String)Constants.cs<"c",11778>();
      var10000[11] = (String)Constants.cs<"c",11779>();
      var10000[12] = (String)Constants.cs<"c",11780>();
      var10000[13] = (String)Constants.cs<"c",11781>();
      var10000[14] = (String)Constants.cs<"c",11782>();
      var10000[15] = (String)Constants.cs<"c",11783>();
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4]);
            b[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = d(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               b[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     b[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",11784>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",11785>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",20596>(), 0L);
            }
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = d(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = c(var23, var10, var15, var13, var14);
            if (var26 != null) {
               b[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",11786>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",20597>(), 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = d(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     b[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",11787>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",11788>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",11789>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",20598>(), 0L);
            }
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'V' && var8 != 'C' && var8 != 'L' && var8 != 'P') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'z') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 204) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'V') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'C') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'L') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",11790>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",11791>()))
            .append((String)Constants.cs<"c",11792>())
            .append(var15.toString());
         throw new RuntimeException(var13.toString());
      }
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException(
            (String)Constants.cs<"c",11793>() + (String)Constants.cs<"c",11794>() + var1 + (String)Constants.cs<"c",11795>() + var2.toString(), var5
         );
      }
   }
}
