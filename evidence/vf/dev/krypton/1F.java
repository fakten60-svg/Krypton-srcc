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
import net.minecraft.class_1113;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_2561;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class 1F {
   @NotNull
   private final class_2561 5;
   @Nullable
   private class_2561 2;
   @Nullable
   private class_1799 1;
   @Nullable
   private class_1113 3;
   private long 8;
   private static final long a = dev.krypton.d.a(-1510002222543810034L, -1701778832270236301L, MethodHandles.lookup().lookupClass()).a(47410002683519L);
   private static final long b;
   private static final Object[] c = new Object[31];
   private static final String[] d = new String[31];

   public _F/* $VF was: 1F*/(@NotNull long var1, @NotNull String var3) {
      var1 = a ^ var1;
      super();
      a<"Â">(this, a<"Å">((long)Constants.cl<"c",2367>(), var1), (long)Constants.cl<"c",2368>(), var1);
      a<"Â">(this, b, (long)Constants.cl<"c",2369>(), var1);
      this.5 = a<"ð">(
         a<"¤">(var3, (long)Constants.cl<"c",2370>(), var1),
         a<"ð">(
            a<"Å">((long)Constants.cl<"c",2371>(), var1),
            a<"¤">(a<"Å">((long)Constants.cl<"c",2372>(), var1), (long)Constants.cl<"c",2373>(), var1),
            (long)Constants.cl<"c",2374>(),
            var1
         ),
         (long)Constants.cl<"c",2375>(),
         var1
      );
   }

   public 1F _/* $VF was: 0*/(@Nullable String param1, long param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/1F.a J
      // 03: lload 2
      // 04: lxor
      // 05: lstore 2
      // 06: invokestatic dev/krypton/1Z.0 ()I
      // 09: istore 4
      // 0b: aload 0
      // 0c: aload 1
      // 0d: iload 4
      // 0f: ifne 39
      // 12: ifnull 86
      // 15: goto 1c
      // 18: invokestatic dev/krypton/1F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1b: athrow
      // 1c: aload 1
      // 1d: iload 4
      // 1f: ifne 4d
      // 22: goto 29
      // 25: invokestatic dev/krypton/1F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 28: athrow
      // 29: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2376 ]
      // 2c: lload 2
      // 2d: invokedynamic ð (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/1F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: goto 39
      // 35: invokestatic dev/krypton/1F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 38: athrow
      // 39: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2377 ]
      // 3c: lload 2
      // 3d: invokedynamic ð (Ljava/lang/Object;JJ)Z bsm=dev/krypton/1F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: ifne 86
      // 45: aload 1
      // 46: goto 4d
      // 49: invokestatic dev/krypton/1F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4c: athrow
      // 4d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2378 ]
      // 50: lload 2
      // 51: invokedynamic ¤ (Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=dev/krypton/1F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2379 ]
      // 59: lload 2
      // 5a: invokedynamic Å (JJ)Lnet/minecraft/class_2583; bsm=dev/krypton/1F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2380 ]
      // 62: lload 2
      // 63: invokedynamic Å (JJ)I bsm=dev/krypton/1F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2381 ]
      // 6b: lload 2
      // 6c: invokedynamic ¤ (IJJ)Lnet/minecraft/class_5251; bsm=dev/krypton/1F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2382 ]
      // 74: lload 2
      // 75: invokedynamic ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2583; bsm=dev/krypton/1F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2383 ]
      // 7d: lload 2
      // 7e: invokedynamic ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=dev/krypton/1F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: goto 87
      // 86: aconst_null
      // 87: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2384 ]
      // 8a: lload 2
      // 8b: invokedynamic Â (Ljava/lang/Object;Lnet/minecraft/class_2561;JJ)V bsm=dev/krypton/1F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90: aload 0
      // 91: areturn
   }

   public 1F _/* $VF was: 4*/(@Nullable int var1, short var2, char var3, @Nullable class_1792 var4) {
      long var5 = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      int var7 = 1Z.5();

      class_1799 var9;
      1F var10000;
      label24: {
         label23: {
            label22: {
               try {
                  var10000 = this;
                  var10001 = var4;
                  if (var7 == 0) {
                     break label23;
                  }

                  if (var4 == null) {
                     break label22;
                  }
               } catch (2Q var8) {
                  throw a(var8);
               }

               var10001 = var4;
               break label23;
            }

            var9 = null;
            break label24;
         }

         var9 = a<"ð">(var10001, (long)Constants.cl<"c",2385>(), var5);
      }

      a<"Â">(var10000, var9, (long)Constants.cl<"c",2386>(), var5);
      return this;
   }

   public 1F _/* $VF was: 3*/(@Nullable long var1, @Nullable class_1113 var3) {
      var1 = a ^ var1;
      a<"Â">(this, var3, (long)Constants.cl<"c",2387>(), var1);
      return this;
   }

   public 1F _/* $VF was: 6*/(Object[] var1) {
      long var4 = (Long)var1[1];
      var4 = a ^ var4;
      a<"Â">(this, a<"¤">(0L, (Long)var1[0], (long)Constants.cl<"c",2388>(), var4), (long)Constants.cl<"c",2389>(), var4);
      return this;
   }

   public 74 _/* $VF was: 2*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = (var2 ^ (long)Constants.cl<"c",2390>()) & (long)Constants.cl<"c",2391>();
      return new 74(this, var4);
   }

   static {
      a();
      long var0 = a ^ 38038387510880L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = -6212618417778240744L;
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
      b = var7;
   }

   private static 2Q a(2Q var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (d[var4] != null) {
         return var4;
      } else {
         Object var5 = c[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 37;
               case 1 -> 59;
               case 2 -> 62;
               case 3 -> 11;
               case 4 -> 47;
               case 5 -> 34;
               case 6 -> 31;
               case 7 -> 35;
               case 8 -> 20;
               case 9 -> 16;
               case 10 -> 38;
               case 11 -> 32;
               case 12 -> 23;
               case 13 -> 6;
               case 14 -> 45;
               case 15 -> 49;
               case 16 -> 54;
               case 17 -> 2;
               case 18 -> 21;
               case 19 -> 22;
               case 20 -> 27;
               case 21 -> 46;
               case 22 -> 15;
               case 23 -> 29;
               case 24 -> 7;
               case 25 -> 5;
               case 26 -> 18;
               case 27 -> 52;
               case 28 -> 30;
               case 29 -> 53;
               case 30 -> 40;
               case 31 -> 19;
               case 32 -> 3;
               case 33 -> 14;
               case 34 -> 8;
               case 35 -> 24;
               case 36 -> 9;
               case 37 -> 43;
               case 38 -> 4;
               case 39 -> 55;
               case 40 -> 44;
               case 41 -> 17;
               case 42 -> 48;
               case 43 -> 39;
               case 44 -> 26;
               case 45 -> 33;
               case 46 -> 10;
               case 47 -> 1;
               case 48 -> 12;
               case 49 -> 61;
               case 50 -> 60;
               case 51 -> 58;
               case 52 -> 0;
               case 53 -> 51;
               case 54 -> 25;
               case 55 -> 28;
               case 56 -> 13;
               case 57 -> 56;
               case 58 -> 63;
               case 59 -> 50;
               case 60 -> 41;
               case 61 -> 57;
               case 62 -> 36;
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

            d[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      Object[] var10000 = c;
      c[0] = (String)Constants.cs<"c",2015>();
      var10000[1] = (String)Constants.cs<"c",2016>();
      var10000[2] = (String)Constants.cs<"c",2017>();
      var10000[3] = long.class;
      d[3] = (String)Constants.cs<"c",2018>();
      var10000[4] = (String)Constants.cs<"c",2019>();
      var10000[5] = (String)Constants.cs<"c",2020>();
      var10000[6] = (String)Constants.cs<"c",2021>();
      var10000[7] = (String)Constants.cs<"c",2022>();
      var10000[8] = (String)Constants.cs<"c",2023>();
      var10000[9] = (String)Constants.cs<"c",2024>();
      var10000[10] = (String)Constants.cs<"c",2025>();
      var10000[11] = int.class;
      d[11] = (String)Constants.cs<"c",2026>();
      var10000[12] = (String)Constants.cs<"c",2027>();
      var10000[13] = boolean.class;
      d[13] = (String)Constants.cs<"c",2028>();
      var10000[14] = (String)Constants.cs<"c",2029>();
      var10000[15] = (String)Constants.cs<"c",2030>();
      var10000[16] = (String)Constants.cs<"c",2031>();
      var10000[17] = (String)Constants.cs<"c",2032>();
      var10000[18] = (String)Constants.cs<"c",2033>();
      var10000[19] = (String)Constants.cs<"c",2034>();
      var10000[20] = (String)Constants.cs<"c",2035>();
      var10000[21] = (String)Constants.cs<"c",2036>();
      var10000[22] = (String)Constants.cs<"c",2037>();
      var10000[23] = (String)Constants.cs<"c",2038>();
      var10000[24] = (String)Constants.cs<"c",2039>();
      var10000[25] = (String)Constants.cs<"c",2040>();
      var10000[26] = (String)Constants.cs<"c",2041>();
      var10000[27] = (String)Constants.cs<"c",2042>();
      var10000[28] = (String)Constants.cs<"c",2043>();
      var10000[29] = (String)Constants.cs<"c",2044>();
      var10000[30] = (String)Constants.cs<"c",2045>();
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4]);
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = d[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               c[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     c[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",2046>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",2047>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",2392>(), 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = d[var4];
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
               c[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",2048>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",2393>(), 0L);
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
                     c[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",2049>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",2050>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",2051>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",2394>(), 0L);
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
         if (var8 != 'J' && var8 != 194 && var8 != 197 && var8 != 'g') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 240) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 164) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'J') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 194) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 197) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",2052>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",2053>()))
            .append((String)Constants.cs<"c",2054>())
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
            (String)Constants.cs<"c",2055>() + (String)Constants.cs<"c",2056>() + var1 + (String)Constants.cs<"c",2057>() + var2.toString(), var5
         );
      }
   }
}
