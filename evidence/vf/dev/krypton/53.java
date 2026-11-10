package dev.krypton;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_2338;

public class 53 {
   public static final double 5 = 1.0;
   public static final double 1 = 32.0;
   private static final long a = d.a(-3701458144493974843L, 7014995819911740957L, MethodHandles.lookup().lookupClass()).a(266490973111298L);
   private static final Object[] b = new Object[24];
   private static final String[] c = new String[24];

   private _3/* $VF was: 53*/() {
   }

   public static boolean _/* $VF was: 9*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 4
      // 00c: dup
      // 00d: bipush 0
      // 00e: aaload
      // 00f: checkcast dev/krypton/4X
      // 012: astore 3
      // 013: dup
      // 014: bipush 3
      // 015: aaload
      // 016: checkcast java/lang/Integer
      // 019: invokevirtual java/lang/Integer.intValue ()I
      // 01c: istore 5
      // 01e: dup
      // 01f: bipush 1
      // 020: aaload
      // 021: checkcast java/lang/Long
      // 024: invokevirtual java/lang/Long.longValue ()J
      // 027: lstore 1
      // 028: pop
      // 029: getstatic dev/krypton/53.a J
      // 02c: lload 1
      // 02d: lxor
      // 02e: lstore 1
      // 02f: lload 1
      // 030: dup2
      // 031: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21894 ]
      // 034: lxor
      // 035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21895 ]
      // 038: land
      // 039: lstore 6
      // 03b: pop2
      // 03c: invokestatic dev/krypton/7H.6 ()Z
      // 03f: istore 8
      // 041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21896 ]
      // 044: lload 1
      // 045: invokedynamic ü (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/53.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21897 ]
      // 04d: lload 1
      // 04e: invokedynamic Z (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/53.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: ifnonnull 05c
      // 056: bipush 0
      // 057: ireturn
      // 058: invokestatic dev/krypton/53.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 05b: athrow
      // 05c: aload 3
      // 05d: lload 6
      // 05f: bipush 1
      // 060: anewarray 4
      // 063: dup_x2
      // 064: dup_x2
      // 065: pop
      // 066: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 069: bipush 0
      // 06a: swap
      // 06b: aastore
      // 06c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21898 ]
      // 06f: lload 1
      // 070: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/53.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: istore 9
      // 077: iload 4
      // 079: lload 1
      // 07a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21899 ]
      // 07d: lcmp
      // 07e: ifgt 0fd
      // 081: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21900 ]
      // 084: lload 1
      // 085: invokedynamic ü (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/53.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21901 ]
      // 08d: lload 1
      // 08e: invokedynamic Z (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/53.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: iload 8
      // 095: ifeq 0e0
      // 098: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21902 ]
      // 09b: lload 1
      // 09c: invokedynamic b (Ljava/lang/Object;JJ)I bsm=dev/krypton/53.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: bipush 4
      // 0a2: ishr
      // 0a3: isub
      // 0a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21903 ]
      // 0a7: lload 1
      // 0a8: invokedynamic s (IJJ)I bsm=dev/krypton/53.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: iload 9
      // 0af: if_icmpgt 10d
      // 0b2: goto 0b9
      // 0b5: invokestatic dev/krypton/53.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b8: athrow
      // 0b9: iload 5
      // 0bb: iload 8
      // 0bd: ifeq 10a
      // 0c0: goto 0c7
      // 0c3: invokestatic dev/krypton/53.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c6: athrow
      // 0c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21904 ]
      // 0ca: lload 1
      // 0cb: invokedynamic ü (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/53.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21905 ]
      // 0d3: lload 1
      // 0d4: invokedynamic Z (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/53.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: goto 0e0
      // 0dc: invokestatic dev/krypton/53.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0df: athrow
      // 0e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21906 ]
      // 0e3: lload 1
      // 0e4: invokedynamic b (Ljava/lang/Object;JJ)I bsm=dev/krypton/53.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: bipush 4
      // 0ea: ishr
      // 0eb: isub
      // 0ec: lload 1
      // 0ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21907 ]
      // 0f0: lcmp
      // 0f1: ifge 103
      // 0f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21908 ]
      // 0f7: lload 1
      // 0f8: invokedynamic s (IJJ)I bsm=dev/krypton/53.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: iload 9
      // 0ff: if_icmpgt 10d
      // 102: bipush 1
      // 103: goto 10a
      // 106: invokestatic dev/krypton/53.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 109: athrow
      // 10a: goto 10e
      // 10d: bipush 0
      // 10e: ireturn
   }

   public static boolean _/* $VF was: 4*/(Object[] var0) {
      class_2338 var4 = (class_2338)var0[2];
      long var2 = (Long)var0[0];
      4X var1 = (4X)var0[1];
      var2 = a ^ var2;
      long var5 = (var2 ^ (long)Constants.cl<"c",21909>()) & (long)Constants.cl<"c",21910>();
      Object[] var10005 = new Object[]{null, null, null, a<"b">(var4, (long)Constants.cl<"c",21912>(), var2) >> 4};
      var10005[2] = a<"b">(var4, (long)Constants.cl<"c",21911>(), var2) >> 4;
      var10005[1] = var5;
      var10005[0] = var1;
      return a<"s">(var10005, (long)Constants.cl<"c",21913>(), var2);
   }

   public static boolean _/* $VF was: 0*/(Object[] var0) {
      long var6 = (Long)var0[3];
      4X var1 = (4X)var0[0];
      var6 = a ^ var6;
      long var8 = (var6 ^ (long)Constants.cl<"c",21914>()) & (long)Constants.cl<"c",21915>();
      int var10002 = a<"s">((Double)var0[1], (long)Constants.cl<"c",21916>(), var6) >> 4;
      Object[] var10005 = new Object[]{null, null, null, a<"s">((Double)var0[2], (long)Constants.cl<"c",21917>(), var6) >> 4};
      var10005[2] = var10002;
      var10005[1] = var8;
      var10005[0] = var1;
      return a<"s">(var10005, (long)Constants.cl<"c",21918>(), var6);
   }

   static {
      a.b804821ee8d998c32.a.init(53.class, 126);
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
               case 0 -> 17;
               case 1 -> 5;
               case 2 -> 4;
               case 3 -> 19;
               case 4 -> 20;
               case 5 -> 42;
               case 6 -> 28;
               case 7 -> 7;
               case 8 -> 9;
               case 9 -> 3;
               case 10 -> 58;
               case 11 -> 2;
               case 12 -> 57;
               case 13 -> 22;
               case 14 -> 35;
               case 15 -> 32;
               case 16 -> 34;
               case 17 -> 52;
               case 18 -> 41;
               case 19 -> 60;
               case 20 -> 18;
               case 21 -> 39;
               case 22 -> 56;
               case 23 -> 30;
               case 24 -> 31;
               case 25 -> 15;
               case 26 -> 14;
               case 27 -> 54;
               case 28 -> 25;
               case 29 -> 37;
               case 30 -> 49;
               case 31 -> 33;
               case 32 -> 26;
               case 33 -> 40;
               case 34 -> 63;
               case 35 -> 51;
               case 36 -> 21;
               case 37 -> 44;
               case 38 -> 12;
               case 39 -> 36;
               case 40 -> 47;
               case 41 -> 11;
               case 42 -> 48;
               case 43 -> 23;
               case 44 -> 10;
               case 45 -> 61;
               case 46 -> 1;
               case 47 -> 46;
               case 48 -> 45;
               case 49 -> 50;
               case 50 -> 62;
               case 51 -> 29;
               case 52 -> 0;
               case 53 -> 24;
               case 54 -> 59;
               case 55 -> 27;
               case 56 -> 38;
               case 57 -> 8;
               case 58 -> 13;
               case 59 -> 53;
               case 60 -> 43;
               case 61 -> 55;
               case 62 -> 6;
               default -> 16;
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
      b[0] = (String)Constants.cs<"c",12755>();
      var10000[1] = (String)Constants.cs<"c",12756>();
      var10000[2] = boolean.class;
      c[2] = (String)Constants.cs<"c",12757>();
      var10000[3] = (String)Constants.cs<"c",12758>();
      var10000[4] = double.class;
      c[4] = (String)Constants.cs<"c",12759>();
      var10000[5] = int.class;
      c[5] = (String)Constants.cs<"c",12760>();
      var10000[6] = (String)Constants.cs<"c",12761>();
      var10000[7] = (String)Constants.cs<"c",12762>();
      var10000[8] = (String)Constants.cs<"c",12763>();
      var10000[9] = (String)Constants.cs<"c",12764>();
      var10000[10] = (String)Constants.cs<"c",12765>();
      var10000[11] = (String)Constants.cs<"c",12766>();
      var10000[12] = (String)Constants.cs<"c",12767>();
      var10000[13] = (String)Constants.cs<"c",12768>();
      var10000[14] = (String)Constants.cs<"c",12769>();
      var10000[15] = (String)Constants.cs<"c",12770>();
      var10000[16] = (String)Constants.cs<"c",12771>();
      var10000[17] = (String)Constants.cs<"c",12772>();
      var10000[18] = (String)Constants.cs<"c",12773>();
      var10000[19] = (String)Constants.cs<"c",12774>();
      var10000[20] = (String)Constants.cs<"c",12775>();
      var10000[21] = (String)Constants.cs<"c",12776>();
      var10000[22] = (String)Constants.cs<"c",12777>();
      var10000[23] = (String)Constants.cs<"c",12778>();
   }

   private static native Class b(long var0, long var2);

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

            if (var12.getName().equals((String)Constants.cs<"c",12779>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",12780>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",21919>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",12781>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",21920>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",12782>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",12783>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",12784>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",21921>(), 0L);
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
         if (var8 != 'Z' && var8 != 'L' && var8 != 252 && var8 != 202) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'b') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 's') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'Z') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'L') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 252) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",12785>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",12786>()))
            .append((String)Constants.cs<"c",12787>())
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
            (String)Constants.cs<"c",12788>() + (String)Constants.cs<"c",12789>() + var1 + (String)Constants.cs<"c",12790>() + var2.toString(), var5
         );
      }
   }
}
