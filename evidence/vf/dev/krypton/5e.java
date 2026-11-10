package dev.krypton;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1309;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

public class 5E extends 5u {
   private static final long b = dev.krypton.d.a(-4801242643004097852L, -7988706038509302971L, MethodHandles.lookup().lookupClass()).a(39043283616056L);
   private static final long c;
   private static final Object[] d = new Object[24];
   private static final String[] e = new String[24];

   public _E/* $VF was: 5E*/(int var1, int var2, int var3) {
      long var4 = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ b;
      long var6 = (var4 ^ (long)Constants.cl<"c",22743>()) & (long)Constants.cl<"c",22744>();
      super(var6);
   }

   @Override
   public native void _/* $VF was: 0*/(Object[] var1);

   public static void _/* $VF was: 2*/(class_1309 param0, CallbackInfoReturnable param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/5E.b J
      // 03: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22745 ]
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22746 ]
      // 0d: lxor
      // 0e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22747 ]
      // 11: land
      // 12: lstore 4
      // 14: dup2
      // 15: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22748 ]
      // 18: lxor
      // 19: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22749 ]
      // 1c: land
      // 1d: lstore 6
      // 1f: pop2
      // 20: invokestatic dev/krypton/9J.5 ()[Ldev/krypton/0Z;
      // 23: astore 8
      // 25: aload 0
      // 26: aload 8
      // 28: ifnull 40
      // 2b: instanceof net/minecraft/class_1657
      // 2e: ifeq d4
      // 31: goto 38
      // 34: invokestatic dev/krypton/5E.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 37: athrow
      // 38: aload 0
      // 39: goto 40
      // 3c: invokestatic dev/krypton/5E.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3f: athrow
      // 40: checkcast net/minecraft/class_1657
      // 43: astore 9
      // 45: aload 9
      // 47: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22750 ]
      // 4a: lload 2
      // 4b: invokedynamic d (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5E.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: ifeq 58
      // 53: return
      // 54: invokestatic dev/krypton/5E.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 57: athrow
      // 58: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22751 ]
      // 5b: lload 2
      // 5c: invokedynamic Ú (JJ)Ldev/krypton/2E; bsm=dev/krypton/5E.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22752 ]
      // 64: lload 2
      // 65: invokedynamic C (Ljava/lang/Object;JJ)Ldev/krypton/2W; bsm=dev/krypton/5E.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: ldc dev/krypton/5E
      // 6c: lload 6
      // 6e: bipush 2
      // 6f: anewarray 91
      // 72: dup_x2
      // 73: dup_x2
      // 74: pop
      // 75: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 78: bipush 1
      // 79: swap
      // 7a: aastore
      // 7b: dup_x1
      // 7c: swap
      // 7d: bipush 0
      // 7e: swap
      // 7f: aastore
      // 80: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22753 ]
      // 83: lload 2
      // 84: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/5u; bsm=dev/krypton/5E.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: checkcast dev/krypton/5E
      // 8c: astore 10
      // 8e: aload 10
      // 90: lload 4
      // 92: bipush 1
      // 93: anewarray 91
      // 96: dup_x2
      // 97: dup_x2
      // 98: pop
      // 99: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9c: bipush 0
      // 9d: swap
      // 9e: aastore
      // 9f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22754 ]
      // a2: lload 2
      // a3: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5E.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a8: ifeq d4
      // ab: aload 1
      // ac: ldc c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 279 ]
      // ae: ldc c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 280 ]
      // b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22755 ]
      // b3: lload 2
      // b4: invokedynamic Ë (FFJJ)Lnet/minecraft/class_4048; bsm=dev/krypton/5E.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b9: ldc c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 281 ]
      // bb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22756 ]
      // be: lload 2
      // bf: invokedynamic d (Ljava/lang/Object;FJJ)Lnet/minecraft/class_4048; bsm=dev/krypton/5E.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22757 ]
      // c7: lload 2
      // c8: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5E.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cd: goto d4
      // d0: invokestatic dev/krypton/5E.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // d3: athrow
      // d4: return
   }

   static {
      a.b804821ee8d998c32.a.init(5E.class, 187);
      b();
      long var0 = b ^ 43248072038175L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = -898601417023142645L;
      byte[] var6 = var2.doFinal(
         new byte[]{
            (byte)(var4 >>> 56),
            (byte)(var4 >>> 48),
            (byte)(var4 >>> 40),
            (byte)(var4 >>> 32),
            (byte)(var4 >>> 24),
            (byte)(var4 >>> 16),
            (byte)(var4 >>> 8),
            (byte)var4
         }
      );
      long var7 = (var6[0] & 255L) << 56
         | (var6[1] & 255L) << 48
         | (var6[2] & 255L) << 40
         | (var6[3] & 255L) << 32
         | (var6[4] & 255L) << 24
         | (var6[5] & 255L) << 16
         | (var6[6] & 255L) << 8
         | var6[7] & 255L;
      byte var10001 = -1;
      c = var7;
   }

   private static 2Q a(2Q var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (e[var4] != null) {
         return var4;
      } else {
         Object var5 = d[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 57;
               case 1 -> 20;
               case 2 -> 37;
               case 3 -> 12;
               case 4 -> 50;
               case 5 -> 4;
               case 6 -> 32;
               case 7 -> 48;
               case 8 -> 11;
               case 9 -> 38;
               case 10 -> 23;
               case 11 -> 53;
               case 12 -> 16;
               case 13 -> 46;
               case 14 -> 43;
               case 15 -> 58;
               case 16 -> 1;
               case 17 -> 2;
               case 18 -> 6;
               case 19 -> 24;
               case 20 -> 39;
               case 21 -> 0;
               case 22 -> 35;
               case 23 -> 26;
               case 24 -> 42;
               case 25 -> 60;
               case 26 -> 22;
               case 27 -> 34;
               case 28 -> 54;
               case 29 -> 36;
               case 30 -> 49;
               case 31 -> 31;
               case 32 -> 13;
               case 33 -> 15;
               case 34 -> 7;
               case 35 -> 30;
               case 36 -> 3;
               case 37 -> 25;
               case 38 -> 27;
               case 39 -> 40;
               case 40 -> 10;
               case 41 -> 9;
               case 42 -> 52;
               case 43 -> 55;
               case 44 -> 47;
               case 45 -> 59;
               case 46 -> 61;
               case 47 -> 8;
               case 48 -> 56;
               case 49 -> 14;
               case 50 -> 33;
               case 51 -> 18;
               case 52 -> 28;
               case 53 -> 17;
               case 54 -> 62;
               case 55 -> 45;
               case 56 -> 19;
               case 57 -> 44;
               case 58 -> 51;
               case 59 -> 5;
               case 60 -> 21;
               case 61 -> 63;
               case 62 -> 41;
               default -> 29;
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

            e[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      Object[] var10000 = d;
      d[0] = (String)Constants.cs<"c",13555>();
      var10000[1] = (String)Constants.cs<"c",13556>();
      var10000[2] = (String)Constants.cs<"c",13557>();
      var10000[3] = void.class;
      e[3] = (String)Constants.cs<"c",13558>();
      var10000[4] = (String)Constants.cs<"c",13559>();
      var10000[5] = (String)Constants.cs<"c",13560>();
      var10000[6] = (String)Constants.cs<"c",13561>();
      var10000[7] = (String)Constants.cs<"c",13562>();
      var10000[8] = float.class;
      e[8] = (String)Constants.cs<"c",13563>();
      var10000[9] = (String)Constants.cs<"c",13564>();
      var10000[10] = boolean.class;
      e[10] = (String)Constants.cs<"c",13565>();
      var10000[11] = (String)Constants.cs<"c",13566>();
      var10000[12] = (String)Constants.cs<"c",13567>();
      var10000[13] = (String)Constants.cs<"c",13568>();
      var10000[14] = (String)Constants.cs<"c",13569>();
      var10000[15] = (String)Constants.cs<"c",13570>();
      var10000[16] = (String)Constants.cs<"c",13571>();
      var10000[17] = (String)Constants.cs<"c",13572>();
      var10000[18] = (String)Constants.cs<"c",13573>();
      var10000[19] = (String)Constants.cs<"c",13574>();
      var10000[20] = (String)Constants.cs<"c",13575>();
      var10000[21] = (String)Constants.cs<"c",13576>();
      var10000[22] = (String)Constants.cs<"c",13577>();
      var10000[23] = (String)Constants.cs<"c",13578>();
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = d[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(e[var4]);
            d[var4] = var5;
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = e[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               d[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     d[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",13579>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",13580>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",22758>(), 0L);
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = e[var4];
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
               d[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",13581>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",22759>(), 0L);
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
                     d[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",13582>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",13583>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",13584>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",22760>(), 0L);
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
         if (var8 != 'C' && var8 != 227 && var8 != 218 && var8 != 'M') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'd') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 203) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'C') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 227) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 218) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",13585>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",13586>()))
            .append((String)Constants.cs<"c",13587>())
            .append(var15.toString());
         throw new RuntimeException(var13.toString());
      }
   }

   private static native Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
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
            (String)Constants.cs<"c",13588>() + (String)Constants.cs<"c",13589>() + var1 + (String)Constants.cs<"c",13590>() + var2.toString(), var5
         );
      }
   }
}
