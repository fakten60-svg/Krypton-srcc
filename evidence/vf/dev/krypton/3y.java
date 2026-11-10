package dev.krypton;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_2248;

public record 3Y(String 7, 2l 2, class_2248 3) {
   private static final long a = d.a(-584572649529637333L, 3794386061302569055L, MethodHandles.lookup().lookupClass()).a(182584783803464L);
   private static final Object[] b = new Object[12];
   private static final String[] c = new String[12];

   @Override
   public String toString() {
      long var1 = a ^ (long)Constants.cl<"c",14973>();
      return a<"ê">(this, (long)Constants.cl<"c",14974>(), var1);
   }

   @Override
   public boolean equals(Object param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/3Y.a J
      // 03: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14975 ]
      // 06: lxor
      // 07: lstore 2
      // 08: invokestatic dev/krypton/39.3 ()[Ljava/lang/String;
      // 0b: astore 4
      // 0d: aload 1
      // 0e: aload 4
      // 10: ifnull 27
      // 13: instanceof dev/krypton/3Y
      // 16: ifne 26
      // 19: goto 20
      // 1c: invokestatic dev/krypton/3Y.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1f: athrow
      // 20: bipush 0
      // 21: ireturn
      // 22: invokestatic dev/krypton/3Y.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 25: athrow
      // 26: aload 1
      // 27: checkcast dev/krypton/3Y
      // 2a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14976 ]
      // 2d: lload 2
      // 2e: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3Y.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: aload 0
      // 34: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14977 ]
      // 37: lload 2
      // 38: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3Y.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 14978 ]
      // 40: lload 2
      // 41: invokedynamic p (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/3Y.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: ireturn
   }

   @Override
   public int hashCode() {
      long var1 = a ^ (long)Constants.cl<"c",14979>();
      return a<"p">(a<"ê">(this, (long)Constants.cl<"c",14980>(), var1), (long)Constants.cl<"c",14981>(), var1);
   }

   public String _/* $VF was: 9*/() {
      long var1 = a ^ (long)Constants.cl<"c",14982>();
      return a<"ê">(this, (long)Constants.cl<"c",14983>(), var1);
   }

   public 2l _/* $VF was: 3*/() {
      long var1 = a ^ (long)Constants.cl<"c",14984>();
      return a<"ê">(this, (long)Constants.cl<"c",14985>(), var1);
   }

   public class_2248 _/* $VF was: 5*/() {
      long var1 = a ^ (long)Constants.cl<"c",14986>();
      return a<"ê">(this, (long)Constants.cl<"c",14987>(), var1);
   }

   static {
      a.b804821ee8d998c32.a.init(3Y.class, 165);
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
               case 0 -> 25;
               case 1 -> 37;
               case 2 -> 21;
               case 3 -> 1;
               case 4 -> 27;
               case 5 -> 23;
               case 6 -> 28;
               case 7 -> 31;
               case 8 -> 9;
               case 9 -> 51;
               case 10 -> 30;
               case 11 -> 57;
               case 12 -> 29;
               case 13 -> 47;
               case 14 -> 41;
               case 15 -> 15;
               case 16 -> 26;
               case 17 -> 17;
               case 18 -> 43;
               case 19 -> 6;
               case 20 -> 24;
               case 21 -> 8;
               case 22 -> 4;
               case 23 -> 63;
               case 24 -> 61;
               case 25 -> 54;
               case 26 -> 40;
               case 27 -> 12;
               case 28 -> 48;
               case 29 -> 2;
               case 30 -> 7;
               case 31 -> 32;
               case 32 -> 0;
               case 33 -> 11;
               case 34 -> 39;
               case 35 -> 3;
               case 36 -> 36;
               case 37 -> 5;
               case 38 -> 13;
               case 39 -> 38;
               case 40 -> 10;
               case 41 -> 52;
               case 42 -> 35;
               case 43 -> 60;
               case 44 -> 16;
               case 45 -> 33;
               case 46 -> 22;
               case 47 -> 55;
               case 48 -> 14;
               case 49 -> 44;
               case 50 -> 45;
               case 51 -> 46;
               case 52 -> 20;
               case 53 -> 19;
               case 54 -> 56;
               case 55 -> 53;
               case 56 -> 18;
               case 57 -> 59;
               case 58 -> 58;
               case 59 -> 62;
               case 60 -> 34;
               case 61 -> 50;
               case 62 -> 49;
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

            c[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      Object[] var10000 = b;
      b[0] = (String)Constants.cs<"c",8458>();
      var10000[1] = (String)Constants.cs<"c",8459>();
      var10000[2] = (String)Constants.cs<"c",8460>();
      var10000[3] = (String)Constants.cs<"c",8461>();
      var10000[4] = int.class;
      c[4] = (String)Constants.cs<"c",8462>();
      var10000[5] = (String)Constants.cs<"c",8463>();
      var10000[6] = boolean.class;
      c[6] = (String)Constants.cs<"c",8464>();
      var10000[7] = (String)Constants.cs<"c",8465>();
      var10000[8] = (String)Constants.cs<"c",8466>();
      var10000[9] = (String)Constants.cs<"c",8467>();
      var10000[10] = (String)Constants.cs<"c",8468>();
      var10000[11] = (String)Constants.cs<"c",8469>();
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

   private static native Field a(Class var0, String var1, Class var2);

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

            if (var12.getName().equals((String)Constants.cs<"c",8470>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",8471>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",14988>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",8472>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",14989>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",8473>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",8474>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",8475>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",14990>(), 0L);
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
         if (var8 != 234 && var8 != 236 && var8 != 't' && var8 != 'V') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'p') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'n') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 234) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 236) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 't') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",8476>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",8477>()))
            .append((String)Constants.cs<"c",8478>())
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
            (String)Constants.cs<"c",8479>() + (String)Constants.cs<"c",8480>() + var1 + (String)Constants.cs<"c",8481>() + var2.toString(), var5
         );
      }
   }
}
