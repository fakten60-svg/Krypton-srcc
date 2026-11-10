package dev.krypton;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;
import net.minecraft.class_1799;
import net.minecraft.class_2378;

public class 9Q implements 7J {
   private final class_2378 4;
   private final Supplier 3;
   private final Function 0;
   private final Function 2;
   private List 5;
   private static final Object[] a = new Object[19];
   private static final String[] b = new String[19];

   _Q/* $VF was: 9Q*/(class_2378 var1, Supplier var2, Function var3, Function var4) {
      this.4 = var1;
      this.3 = var2;
      this.0 = var3;
      this.2 = var4;
   }

   @Override
   public List _/* $VF was: 6*/(Object[] param1) {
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
      // 12: iload 4
      // 14: ifeq 52
      // 17: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47512 ]
      // 1a: lload 2
      // 1b: invokedynamic ¢ (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/9Q.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: ifnonnull 51
      // 23: goto 2a
      // 26: invokestatic dev/krypton/9Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 29: athrow
      // 2a: aload 0
      // 2b: aload 0
      // 2c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47513 ]
      // 2f: lload 2
      // 30: invokedynamic ¢ (Ljava/lang/Object;JJ)Ljava/util/function/Supplier; bsm=dev/krypton/9Q.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47514 ]
      // 38: lload 2
      // 39: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/9Q.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: checkcast java/util/List
      // 41: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47515 ]
      // 44: lload 2
      // 45: invokedynamic c (Ljava/lang/Object;Ljava/util/List;JJ)V bsm=dev/krypton/9Q.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: goto 51
      // 4d: invokestatic dev/krypton/9Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 50: athrow
      // 51: aload 0
      // 52: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47516 ]
      // 55: lload 2
      // 56: invokedynamic ¢ (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/9Q.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: areturn
   }

   @Override
   public String _/* $VF was: 9*/(Object[] var1) {
      long var3 = (Long)var1[1];
      return (String)a<"ä">(a<"¢">(this, (long)Constants.cl<"c",47517>(), var3), var1[0], (long)Constants.cl<"c",47518>(), var3);
   }

   @Override
   public class_1799 _/* $VF was: 8*/(Object[] var1) {
      long var3 = (Long)var1[0];
      return (class_1799)a<"ä">(a<"¢">(this, (long)Constants.cl<"c",47519>(), var3), var1[1], (long)Constants.cl<"c",47520>(), var3);
   }

   @Override
   public String _/* $VF was: 0*/(long var1, Object var3) {
      return a<"ä">(
         a<"ä">(a<"¢">(this, (long)Constants.cl<"c",47521>(), var1), var3, (long)Constants.cl<"c",47522>(), var1), (long)Constants.cl<"c",47523>(), var1
      );
   }

   @Override
   public Object _/* $VF was: 2*/(Object[] var1) {
      long var2 = (Long)var1[0];
      return a<"ä">(
         a<"¢">(this, (long)Constants.cl<"c",47524>(), var2),
         a<"ô">((String)var1[1], (long)Constants.cl<"c",47525>(), var2),
         (long)Constants.cl<"c",47526>(),
         var2
      );
   }

   private static 2Q a(2Q var0) {
      return var0;
   }

   static {
      a();
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (b[var4] != null) {
         return var4;
      } else {
         Object var5 = a[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 55;
               case 1 -> 4;
               case 2 -> 29;
               case 3 -> 25;
               case 4 -> 16;
               case 5 -> 58;
               case 6 -> 38;
               case 7 -> 40;
               case 8 -> 52;
               case 9 -> 47;
               case 10 -> 33;
               case 11 -> 23;
               case 12 -> 50;
               case 13 -> 28;
               case 14 -> 10;
               case 15 -> 62;
               case 16 -> 51;
               case 17 -> 54;
               case 18 -> 41;
               case 19 -> 45;
               case 20 -> 53;
               case 21 -> 24;
               case 22 -> 18;
               case 23 -> 59;
               case 24 -> 13;
               case 25 -> 36;
               case 26 -> 43;
               case 27 -> 8;
               case 28 -> 6;
               case 29 -> 42;
               case 30 -> 60;
               case 31 -> 34;
               case 32 -> 35;
               case 33 -> 12;
               case 34 -> 63;
               case 35 -> 44;
               case 36 -> 37;
               case 37 -> 7;
               case 38 -> 39;
               case 39 -> 27;
               case 40 -> 22;
               case 41 -> 49;
               case 42 -> 20;
               case 43 -> 1;
               case 44 -> 17;
               case 45 -> 26;
               case 46 -> 56;
               case 47 -> 57;
               case 48 -> 48;
               case 49 -> 3;
               case 50 -> 15;
               case 51 -> 31;
               case 52 -> 14;
               case 53 -> 30;
               case 54 -> 61;
               case 55 -> 21;
               case 56 -> 5;
               case 57 -> 9;
               case 58 -> 0;
               case 59 -> 32;
               case 60 -> 19;
               case 61 -> 2;
               case 62 -> 46;
               default -> 11;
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

            b[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      Object[] var10000 = a;
      a[0] = (String)Constants.cs<"c",29304>();
      var10000[1] = (String)Constants.cs<"c",29305>();
      var10000[2] = (String)Constants.cs<"c",29306>();
      var10000[3] = (String)Constants.cs<"c",29307>();
      var10000[4] = (String)Constants.cs<"c",29308>();
      var10000[5] = (String)Constants.cs<"c",29309>();
      var10000[6] = (String)Constants.cs<"c",29310>();
      var10000[7] = (String)Constants.cs<"c",29311>();
      var10000[8] = (String)Constants.cs<"c",29312>();
      var10000[9] = (String)Constants.cs<"c",29313>();
      var10000[10] = (String)Constants.cs<"c",29314>();
      var10000[11] = (String)Constants.cs<"c",29315>();
      var10000[12] = (String)Constants.cs<"c",29316>();
      var10000[13] = (String)Constants.cs<"c",29317>();
      var10000[14] = (String)Constants.cs<"c",29318>();
      var10000[15] = (String)Constants.cs<"c",29319>();
      var10000[16] = (String)Constants.cs<"c",29320>();
      var10000[17] = (String)Constants.cs<"c",29321>();
      var10000[18] = (String)Constants.cs<"c",29322>();
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = a[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(b[var4]);
            a[var4] = var5;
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
      Object var5 = a[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = b[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               a[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     a[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",29323>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",29324>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",47527>(), 0L);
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
      Object var5 = a[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = b[var4];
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
               a[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",29325>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",47528>(), 0L);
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
                     a[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",29326>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",29327>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",29328>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",47529>(), 0L);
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
         if (var8 != 162 && var8 != 'c' && var8 != 'q' && var8 != 'F') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 228) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 244) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 162) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'c') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'q') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",29329>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",29330>()))
            .append((String)Constants.cs<"c",29331>())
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
            (String)Constants.cs<"c",29332>() + (String)Constants.cs<"c",29333>() + var1 + (String)Constants.cs<"c",29334>() + var2.toString(), var5
         );
      }
   }
}
