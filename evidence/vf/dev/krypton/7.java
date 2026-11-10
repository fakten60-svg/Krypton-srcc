package dev.krypton;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class 7 {
   private String 9;
   private long 7;
   private long 1;
   private long 5;
   private String 3;
   private double 0;
   private double 2;
   private double 4;
   private double 6;
   private static final long a = d.a(5267416091377509698L, 4641984585599565466L, MethodHandles.lookup().lookupClass()).a(251459027650706L);
   private static final Object[] b = new Object[10];
   private static final String[] c = new String[10];

   private _/* $VF was: 7*/() {
   }

   private boolean _/* $VF was: 7*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 3
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 4
      // 0c: dup
      // 0d: bipush 0
      // 0e: aaload
      // 0f: checkcast java/lang/Long
      // 12: invokevirtual java/lang/Long.longValue ()J
      // 15: lstore 8
      // 17: dup
      // 18: bipush 2
      // 19: aaload
      // 1a: checkcast java/lang/Long
      // 1d: invokevirtual java/lang/Long.longValue ()J
      // 20: lstore 2
      // 21: dup
      // 22: bipush 4
      // 23: aaload
      // 24: checkcast java/lang/Long
      // 27: invokevirtual java/lang/Long.longValue ()J
      // 2a: lstore 6
      // 2c: pop
      // 2d: getstatic dev/krypton/7.a J
      // 30: lload 8
      // 32: lxor
      // 33: lstore 8
      // 35: invokestatic dev/krypton/1Z.5 ()I
      // 38: istore 11
      // 3a: aload 0
      // 3b: iload 11
      // 3d: ifeq 5c
      // 40: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42895 ]
      // 43: lload 8
      // 45: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: ifnull fa
      // 4d: goto 54
      // 50: invokestatic dev/krypton/7.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 53: athrow
      // 54: aload 0
      // 55: goto 5c
      // 58: invokestatic dev/krypton/7.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5b: athrow
      // 5c: iload 11
      // 5e: ifeq 8a
      // 61: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42896 ]
      // 64: lload 8
      // 66: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: aload 1
      // 6c: bipush 1
      // 6d: aaload
      // 6e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42897 ]
      // 71: lload 8
      // 73: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: ifeq fa
      // 7b: goto 82
      // 7e: invokestatic dev/krypton/7.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 81: athrow
      // 82: aload 0
      // 83: goto 8a
      // 86: invokestatic dev/krypton/7.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 89: athrow
      // 8a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42898 ]
      // 8d: lload 8
      // 8f: invokedynamic b (Ljava/lang/Object;JJ)J bsm=dev/krypton/7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94: lload 2
      // 95: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42899 ]
      // 98: lload 8
      // 9a: lcmp
      // 9b: ifle c2
      // 9e: iload 11
      // a0: ifeq c2
      // a3: lcmp
      // a4: ifne fa
      // a7: goto ae
      // aa: invokestatic dev/krypton/7.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // ad: athrow
      // ae: aload 0
      // af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42900 ]
      // b2: lload 8
      // b4: invokedynamic b (Ljava/lang/Object;JJ)J bsm=dev/krypton/7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b9: lload 4
      // bb: goto c2
      // be: invokestatic dev/krypton/7.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // c1: athrow
      // c2: iload 11
      // c4: ifeq e6
      // c7: lcmp
      // c8: ifne fa
      // cb: goto d2
      // ce: invokestatic dev/krypton/7.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // d1: athrow
      // d2: aload 0
      // d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42901 ]
      // d6: lload 8
      // d8: invokedynamic b (Ljava/lang/Object;JJ)J bsm=dev/krypton/7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // dd: lload 6
      // df: goto e6
      // e2: invokestatic dev/krypton/7.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // e5: athrow
      // e6: lcmp
      // e7: iload 11
      // e9: ifeq f7
      // ec: ifne fa
      // ef: goto f6
      // f2: invokestatic dev/krypton/7.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // f5: athrow
      // f6: bipush 1
      // f7: goto fb
      // fa: bipush 0
      // fb: ireturn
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
               case 0 -> 54;
               case 1 -> 40;
               case 2 -> 60;
               case 3 -> 58;
               case 4 -> 23;
               case 5 -> 10;
               case 6 -> 36;
               case 7 -> 27;
               case 8 -> 17;
               case 9 -> 38;
               case 10 -> 12;
               case 11 -> 28;
               case 12 -> 47;
               case 13 -> 35;
               case 14 -> 20;
               case 15 -> 1;
               case 16 -> 43;
               case 17 -> 59;
               case 18 -> 51;
               case 19 -> 18;
               case 20 -> 11;
               case 21 -> 33;
               case 22 -> 42;
               case 23 -> 19;
               case 24 -> 41;
               case 25 -> 5;
               case 26 -> 37;
               case 27 -> 50;
               case 28 -> 6;
               case 29 -> 56;
               case 30 -> 0;
               case 31 -> 26;
               case 32 -> 16;
               case 33 -> 24;
               case 34 -> 63;
               case 35 -> 31;
               case 36 -> 3;
               case 37 -> 14;
               case 38 -> 2;
               case 39 -> 25;
               case 40 -> 30;
               case 41 -> 32;
               case 42 -> 4;
               case 43 -> 61;
               case 44 -> 29;
               case 45 -> 49;
               case 46 -> 8;
               case 47 -> 46;
               case 48 -> 45;
               case 49 -> 9;
               case 50 -> 62;
               case 51 -> 13;
               case 52 -> 34;
               case 53 -> 53;
               case 54 -> 44;
               case 55 -> 21;
               case 56 -> 57;
               case 57 -> 15;
               case 58 -> 48;
               case 59 -> 22;
               case 60 -> 52;
               case 61 -> 55;
               case 62 -> 39;
               default -> 7;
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
      b[0] = (String)Constants.cs<"c",25800>();
      var10000[1] = (String)Constants.cs<"c",25801>();
      var10000[2] = boolean.class;
      c[2] = (String)Constants.cs<"c",25802>();
      var10000[3] = (String)Constants.cs<"c",25803>();
      var10000[4] = long.class;
      c[4] = (String)Constants.cs<"c",25804>();
      var10000[5] = (String)Constants.cs<"c",25805>();
      var10000[6] = (String)Constants.cs<"c",25806>();
      var10000[7] = (String)Constants.cs<"c",25807>();
      var10000[8] = (String)Constants.cs<"c",25808>();
      var10000[9] = (String)Constants.cs<"c",25809>();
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

            if (var12.getName().equals((String)Constants.cs<"c",25810>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",25811>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",42902>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",25812>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",42903>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",25813>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",25814>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",25815>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",42904>(), 0L);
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
         if (var8 != 'b' && var8 != 246 && var8 != 'O' && var8 != 'L') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 186) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 193) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'b') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 246) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'O') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",25816>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",25817>()))
            .append((String)Constants.cs<"c",25818>())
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
            (String)Constants.cs<"c",25819>() + (String)Constants.cs<"c",25820>() + var1 + (String)Constants.cs<"c",25821>() + var2.toString(), var5
         );
      }
   }
}
