package dev.krypton;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public interface 9Z {
   long d = dev.krypton.d.a(-2510138612301209286L, 5782759203929427434L, MethodHandles.lookup().lookupClass()).a(97968164055362L);
   Object[] w = new Object[18];
   String[] x = new String[18];

   void _Y/* $VF was: 0Y*/(Object[] var1);

   default boolean _/* $VF was: 1*/(Object[] var1) {
      return true;
   }

   default boolean _/* $VF was: 9*/(Object[] var1) {
      return false;
   }

   default void _4/* $VF was: 04*/(Object[] var1) {
   }

   static boolean _/* $VF was: 6*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.code.cfg.ExceptionRangeCFG.isCircular()" because "range" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.graphToStatement(DomHelper.java:84)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:203)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast net/minecraft/class_310
      // 007: astore 1
      // 008: dup
      // 009: bipush 1
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 2
      // 012: pop
      // 013: getstatic dev/krypton/9Z.d J
      // 016: lload 2
      // 017: lxor
      // 018: lstore 2
      // 019: lload 2
      // 01a: dup2
      // 01b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47586 ]
      // 01e: lxor
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47587 ]
      // 022: land
      // 023: lstore 4
      // 025: pop2
      // 026: invokestatic dev/krypton/1Z.0 ()I
      // 029: istore 6
      // 02b: aload 1
      // 02c: iload 6
      // 02e: ifne 04c
      // 031: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47588 ]
      // 034: lload 2
      // 035: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/9Z.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: ifnull 122
      // 03d: goto 044
      // 040: invokestatic dev/krypton/9Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 043: athrow
      // 044: aload 1
      // 045: goto 04c
      // 048: invokestatic dev/krypton/9Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 04b: athrow
      // 04c: iload 6
      // 04e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47589 ]
      // 051: lload 2
      // 052: lcmp
      // 053: iflt 076
      // 056: ifne 074
      // 059: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47590 ]
      // 05c: lload 2
      // 05d: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/9Z.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: ifnull 122
      // 065: goto 06c
      // 068: invokestatic dev/krypton/9Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 06b: athrow
      // 06c: aload 1
      // 06d: goto 074
      // 070: invokestatic dev/krypton/9Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 073: athrow
      // 074: iload 6
      // 076: ifne 09d
      // 079: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47591 ]
      // 07c: lload 2
      // 07d: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=dev/krypton/9Z.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47592 ]
      // 085: lload 2
      // 086: invokedynamic t (Ljava/lang/Object;JJ)Z bsm=dev/krypton/9Z.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: ifne 122
      // 08e: goto 095
      // 091: invokestatic dev/krypton/9Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 094: athrow
      // 095: aload 1
      // 096: goto 09d
      // 099: invokestatic dev/krypton/9Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 09c: athrow
      // 09d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47593 ]
      // 0a0: lload 2
      // 0a1: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=dev/krypton/9Z.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: astore 8
      // 0a8: aload 8
      // 0aa: iload 6
      // 0ac: ifne 0c5
      // 0af: instanceof dev/krypton/9Z
      // 0b2: ifeq 122
      // 0b5: goto 0bc
      // 0b8: invokestatic dev/krypton/9Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0bb: athrow
      // 0bc: aload 8
      // 0be: goto 0c5
      // 0c1: invokestatic dev/krypton/9Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c4: athrow
      // 0c5: checkcast dev/krypton/9Z
      // 0c8: astore 7
      // 0ca: aload 7
      // 0cc: bipush 0
      // 0cd: anewarray 4
      // 0d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47594 ]
      // 0d3: lload 2
      // 0d4: invokedynamic D (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/9Z.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47595 ]
      // 0dc: lload 2
      // 0dd: lcmp
      // 0de: ifle 10f
      // 0e1: iload 6
      // 0e3: ifne 10f
      // 0e6: ifeq 122
      // 0e9: goto 0f0
      // 0ec: invokestatic dev/krypton/9Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ef: athrow
      // 0f0: lload 4
      // 0f2: bipush 1
      // 0f3: anewarray 4
      // 0f6: dup_x2
      // 0f7: dup_x2
      // 0f8: pop
      // 0f9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0fc: bipush 0
      // 0fd: swap
      // 0fe: aastore
      // 0ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47596 ]
      // 102: lload 2
      // 103: invokedynamic Ã (Ljava/lang/Object;JJ)Z bsm=dev/krypton/9Z.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: goto 10f
      // 10b: invokestatic dev/krypton/9Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 10e: athrow
      // 10f: iload 6
      // 111: ifne 11f
      // 114: ifeq 122
      // 117: goto 11e
      // 11a: invokestatic dev/krypton/9Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 11d: athrow
      // 11e: bipush 1
      // 11f: goto 123
      // 122: bipush 0
      // 123: ireturn
   }

   static {
      a();
   }

   private static 2Q b(2Q var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (x[var4] != null) {
         return var4;
      } else {
         Object var5 = w[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 16;
               case 1 -> 8;
               case 2 -> 22;
               case 3 -> 57;
               case 4 -> 24;
               case 5 -> 35;
               case 6 -> 46;
               case 7 -> 36;
               case 8 -> 0;
               case 9 -> 34;
               case 10 -> 14;
               case 11 -> 59;
               case 12 -> 6;
               case 13 -> 39;
               case 14 -> 12;
               case 15 -> 50;
               case 16 -> 42;
               case 17 -> 47;
               case 18 -> 15;
               case 19 -> 1;
               case 20 -> 3;
               case 21 -> 32;
               case 22 -> 17;
               case 23 -> 20;
               case 24 -> 29;
               case 25 -> 48;
               case 26 -> 61;
               case 27 -> 41;
               case 28 -> 63;
               case 29 -> 40;
               case 30 -> 33;
               case 31 -> 13;
               case 32 -> 60;
               case 33 -> 37;
               case 34 -> 23;
               case 35 -> 21;
               case 36 -> 9;
               case 37 -> 53;
               case 38 -> 62;
               case 39 -> 27;
               case 40 -> 51;
               case 41 -> 45;
               case 42 -> 56;
               case 43 -> 25;
               case 44 -> 2;
               case 45 -> 30;
               case 46 -> 58;
               case 47 -> 11;
               case 48 -> 49;
               case 49 -> 44;
               case 50 -> 5;
               case 51 -> 38;
               case 52 -> 7;
               case 53 -> 31;
               case 54 -> 43;
               case 55 -> 10;
               case 56 -> 52;
               case 57 -> 4;
               case 58 -> 55;
               case 59 -> 18;
               case 60 -> 28;
               case 61 -> 26;
               case 62 -> 54;
               default -> 19;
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

            x[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      Object[] var10000 = w;
      w[0] = (String)Constants.cs<"c",29410>();
      var10000[1] = (String)Constants.cs<"c",29411>();
      var10000[2] = boolean.class;
      x[2] = (String)Constants.cs<"c",29412>();
      var10000[3] = (String)Constants.cs<"c",29413>();
      var10000[4] = (String)Constants.cs<"c",29414>();
      var10000[5] = (String)Constants.cs<"c",29415>();
      var10000[6] = (String)Constants.cs<"c",29416>();
      var10000[7] = (String)Constants.cs<"c",29417>();
      var10000[8] = (String)Constants.cs<"c",29418>();
      var10000[9] = (String)Constants.cs<"c",29419>();
      var10000[10] = (String)Constants.cs<"c",29420>();
      var10000[11] = (String)Constants.cs<"c",29421>();
      var10000[12] = (String)Constants.cs<"c",29422>();
      var10000[13] = (String)Constants.cs<"c",29423>();
      var10000[14] = (String)Constants.cs<"c",29424>();
      var10000[15] = (String)Constants.cs<"c",29425>();
      var10000[16] = (String)Constants.cs<"c",29426>();
      var10000[17] = (String)Constants.cs<"c",29427>();
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = w[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(x[var4]);
            w[var4] = var5;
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
      Object var5 = w[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = x[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               w[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     w[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",29428>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",29429>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",47597>(), 0L);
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
      Object var5 = w[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = x[var4];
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
               w[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",29430>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",47598>(), 0L);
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
                     w[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",29431>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",29432>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",29433>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",47599>(), 0L);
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
         if (var8 != 't' && var8 != 'Y' && var8 != 'z' && var8 != 253) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'D') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 195) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 't') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'Y') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'z') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",29434>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",29435>()))
            .append((String)Constants.cs<"c",29436>())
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

   private static CallSite g(Lookup var0, String var1, MethodType var2) {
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
            (String)Constants.cs<"c",29437>() + (String)Constants.cs<"c",29438>() + var1 + (String)Constants.cs<"c",29439>() + var2.toString(), var5
         );
      }
   }
}
