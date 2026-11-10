package dev.krypton;

import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.TextureFormat;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1011;
import net.minecraft.class_1044;
import net.minecraft.class_1011.class_1012;
import org.jetbrains.annotations.NotNull;

public class 1S extends class_1044 {
   private static String 3;
   private static final long a = dev.krypton.d.a(-6716838141588974263L, -7004853933028867778L, MethodHandles.lookup().lookupClass()).a(135478243625852L);
   private static final String b;
   private static final long c;
   private static final Object[] d = new Object[66];
   private static final String[] e = new String[66];

   public _S/* $VF was: 1S*/(int var1, int var2, TextureFormat var3, long var4, FilterMode var6, FilterMode var7) {
      var4 = a ^ var4;
      super();
      a<"ï">(
         this,
         a<"Å">(
            a<"ù">((long)Constants.cl<"c",2908>(), var4),
            (String)Constants.cs<"c",2359>(),
            (int)c,
            var3,
            var1,
            var2,
            1,
            1,
            (long)Constants.cl<"c",2909>(),
            var4
         ),
         (long)Constants.cl<"c",2910>(),
         var4
      );
      7();
      a<"ï">(
         this,
         a<"Å">(
            a<"ù">((long)Constants.cl<"c",2911>(), var4),
            a<"þ">((long)Constants.cl<"c",2912>(), var4),
            a<"þ">((long)Constants.cl<"c",2913>(), var4),
            var6,
            var7,
            false,
            (long)Constants.cl<"c",2914>(),
            var4
         ),
         (long)Constants.cl<"c",2915>(),
         var4
      );

      try {
         a<"ï">(
            this,
            a<"Å">(a<"ù">((long)Constants.cl<"c",2916>(), var4), a<"P">(this, (long)Constants.cl<"c",2917>(), var4), (long)Constants.cl<"c",2918>(), var4),
            (long)Constants.cl<"c",2919>(),
            var4
         );
         if (0Z.5() == null) {
            2((String)Constants.cs<"c",2360>());
         }
      } catch (IllegalArgumentException var9) {
         throw a(var9);
      }
   }

   public int _/* $VF was: 5*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      return a<"Å">(a<"Å">(this, (long)Constants.cl<"c",2920>(), var2), 0, (long)Constants.cl<"c",2921>(), var2);
   }

   public int _/* $VF was: 7*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      return a<"Å">(a<"Å">(this, (long)Constants.cl<"c",2922>(), var2), 0, (long)Constants.cl<"c",2923>(), var2);
   }

   public void _/* $VF was: 2*/(Object[] var1) {
      byte[] var2 = (byte[])var1[0];
      long var3 = (Long)var1[1];
      var3 = a ^ var3;
      long var5 = (var3 ^ (long)Constants.cl<"c",2924>()) & (long)Constants.cl<"c",2925>();
      a<"Å">(
         this,
         new Object[]{a<"Å">(a<"ù">(var2.length, (long)Constants.cl<"c",2926>(), var3), var2, (long)Constants.cl<"c",2927>(), var3), var5},
         (long)Constants.cl<"c",2928>(),
         var3
      );
   }

   public void _/* $VF was: 7*/(Object[] var1) {
      long var2 = (Long)var1[1];
      var2 = a ^ var2;
      long var5 = (var2 ^ (long)Constants.cl<"c",2929>()) & (long)Constants.cl<"c",2930>();
      long var7 = (var2 ^ (long)Constants.cl<"c",2931>()) & (long)Constants.cl<"c",2932>();
      long var9 = (var2 ^ (long)Constants.cl<"c",2933>()) & (long)Constants.cl<"c",2934>();
      ByteBuffer var12 = a<"Å">((ByteBuffer)var1[0], (long)Constants.cl<"c",2935>(), var2);
      String var10000 = 7();
      a<"Å">(var12, (long)Constants.cl<"c",2936>(), var2);
      String var11 = var10000;

      label79: {
         try {
            if (a<"Å">(a<"P">(this, (long)Constants.cl<"c",2937>(), var2), (long)Constants.cl<"c",2938>(), var2)
               == a<"þ">((long)Constants.cl<"c",2939>(), var2)) {
               var25 = 4;
               break label79;
            }
         } catch (Throwable var23) {
            throw a(var23);
         }

         var25 = 1;
      }

      byte var13 = var25;
      int var14 = a<"ù">(
         a<"ù">(
            a<"Å">(this, new Object[]{var7}, (long)Constants.cl<"c",2940>(), var2),
            a<"Å">(this, new Object[]{var5}, (long)Constants.cl<"c",2941>(), var2),
            (long)Constants.cl<"c",2942>(),
            var2
         ),
         var13,
         (long)Constants.cl<"c",2943>(),
         var2
      );

      try {
         if (a<"Å">(var12, (long)Constants.cl<"c",2944>(), var2) != var14) {
            throw new IllegalArgumentException(b);
         }
      } catch (Throwable var22) {
         throw a(var22);
      }

      class_1011 var15 = a<"Å">(this, new Object[]{var9}, (long)Constants.cl<"c",2945>(), var2);

      label64: {
         try {
            long var26 = a<"ù">(var12, (long)Constants.cl<"c",2946>(), var2);
            long var10001 = a<"Å">(var15, (long)Constants.cl<"c",2947>(), var2);
            if (var2 <= (long)Constants.cl<"c",2948>()) {
               a<"ù">(var26, var10001, var14, (long)Constants.cl<"c",2949>(), var2);
               if (var11 == null) {
                  break label64;
               }

               var26 = (long)Constants.cl<"c",2950>();
               var10001 = var2;
            }

            a<"Å">(
               a<"Å">(a<"ù">(var26, var10001), (long)Constants.cl<"c",2951>(), var2),
               a<"P">(this, (long)Constants.cl<"c",2952>(), var2),
               var15,
               (long)Constants.cl<"c",2953>(),
               var2
            );
            if (var2 > (long)Constants.cl<"c",2954>()) {
               break label64;
            }
         } catch (Throwable var21) {
            try {
               if (var11 == null || var15 == null) {
                  throw var21;
               }
            } catch (Throwable var20) {
               throw a(var20);
            }

            try {
               a<"Å">(var15, (long)Constants.cl<"c",2956>(), var2);
            } catch (Throwable var18) {
               a<"Å">(var21, var18, (long)Constants.cl<"c",2957>(), var2);
            }

            throw var21;
         }

         if (var15 != null) {
            a<"Å">(var15, (long)Constants.cl<"c",2955>(), var2);
         }
      }

      try {
         if (var11 == null) {
            0Z.7(new String[4]);
         }
      } catch (Throwable var19) {
         throw a(var19);
      }
   }

   @NotNull
   private class_1011 _/* $VF was: 4*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = (var2 ^ (long)Constants.cl<"c",2958>()) & (long)Constants.cl<"c",2959>();
      long var6 = (var2 ^ (long)Constants.cl<"c",2960>()) & (long)Constants.cl<"c",2961>();

      class_1012 var10000;
      label21: {
         try {
            switch (a<"þ">((long)Constants.cl<"c",2962>(), var2)[a<"Å">(
               a<"Å">(a<"P">(this, (long)Constants.cl<"c",2963>(), var2), (long)Constants.cl<"c",2964>(), var2), (long)Constants.cl<"c",2965>(), var2
            )]) {
               case 1:
                  var10000 = a<"þ">((long)Constants.cl<"c",2966>(), var2);
                  break label21;
               case 2:
                  break;
               default:
                  throw new IllegalArgumentException();
            }
         } catch (IllegalArgumentException var9) {
            throw a(var9);
         }

         var10000 = a<"þ">((long)Constants.cl<"c",2967>(), var2);
      }

      class_1012 var8 = var10000;
      return new class_1011(
         var8,
         a<"Å">(this, new Object[]{var6}, (long)Constants.cl<"c",2968>(), var2),
         a<"Å">(this, new Object[]{var4}, (long)Constants.cl<"c",2969>(), var2),
         false
      );
   }

   public static void _/* $VF was: 2*/(String var0) {
      3 = var0;
   }

   public static String _/* $VF was: 7*/() {
      return 3;
   }

   static {
      a();
      long var5 = a ^ 25118132136610L;
      2("daJpKc");
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var9 = var7.doFinal("þ1¥\u0013zp´÷Ú3BbÒx}þoXçGg{Ù\u0014ïÝx`}OÓz\u008e\u0083ÀÂ¸°\u00063".getBytes("ISO-8859-1"));
      String var12 = a(var9).intern();
      byte var10001 = -1;
      b = var12;
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = -2797128953408655325L;
      byte[] var4 = var0.doFinal(
         new byte[]{
            (byte)(var2 >>> 56),
            (byte)(var2 >>> 48),
            (byte)(var2 >>> 40),
            (byte)(var2 >>> 32),
            (byte)(var2 >>> 24),
            (byte)(var2 >>> 16),
            (byte)(var2 >>> 8),
            (byte)var2
         }
      );
      long var14 = (var4[0] & 255L) << 56
         | (var4[1] & 255L) << 48
         | (var4[2] & 255L) << 40
         | (var4[3] & 255L) << 32
         | (var4[4] & 255L) << 24
         | (var4[5] & 255L) << 16
         | (var4[6] & 255L) << 8
         | var4[7] & 255L;
      var10001 = -1;
      c = var14;
   }

   private static Throwable a(Throwable var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = (int)Constants.ci<"c",366>() & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            char var6 = (char)((char)(var5 & 31) << 6);
            byte var8 = var0[++var4];
            var6 = (char)(var6 | (char)(var8 & 63));
            var3[var1++] = var6;
         } else if (var4 < var2 - 2) {
            char var12 = (char)((char)(var5 & 15) << '\f');
            byte var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63) << 6);
            var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63));
            var3[var1++] = var12;
         }
      }

      return new String(var3, 0, var1);
   }

   private static int a(long var0, long var2) {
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
               case 1 -> 16;
               case 2 -> 37;
               case 3 -> 48;
               case 4 -> 60;
               case 5 -> 6;
               case 6 -> 27;
               case 7 -> 58;
               case 8 -> 52;
               case 9 -> 20;
               case 10 -> 24;
               case 11 -> 46;
               case 12 -> 3;
               case 13 -> 41;
               case 14 -> 45;
               case 15 -> 34;
               case 16 -> 23;
               case 17 -> 55;
               case 18 -> 12;
               case 19 -> 19;
               case 20 -> 2;
               case 21 -> 29;
               case 22 -> 10;
               case 23 -> 59;
               case 24 -> 30;
               case 25 -> 17;
               case 26 -> 8;
               case 27 -> 54;
               case 28 -> 36;
               case 29 -> 9;
               case 30 -> 25;
               case 31 -> 42;
               case 32 -> 26;
               case 33 -> 22;
               case 34 -> 50;
               case 35 -> 14;
               case 36 -> 13;
               case 37 -> 33;
               case 38 -> 35;
               case 39 -> 18;
               case 40 -> 49;
               case 41 -> 39;
               case 42 -> 28;
               case 43 -> 31;
               case 44 -> 21;
               case 45 -> 44;
               case 46 -> 63;
               case 47 -> 61;
               case 48 -> 32;
               case 49 -> 38;
               case 50 -> 15;
               case 51 -> 53;
               case 52 -> 51;
               case 53 -> 56;
               case 54 -> 1;
               case 55 -> 47;
               case 56 -> 5;
               case 57 -> 43;
               case 58 -> 7;
               case 59 -> 4;
               case 60 -> 0;
               case 61 -> 40;
               case 62 -> 11;
               default -> 62;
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

   private static void a() {
      Object[] var10000 = d;
      d[0] = (String)Constants.cs<"c",2361>();
      var10000[1] = (String)Constants.cs<"c",2362>();
      var10000[2] = (String)Constants.cs<"c",2363>();
      var10000[3] = (String)Constants.cs<"c",2364>();
      var10000[4] = void.class;
      e[4] = (String)Constants.cs<"c",2365>();
      var10000[5] = (String)Constants.cs<"c",2366>();
      var10000[6] = int.class;
      e[6] = (String)Constants.cs<"c",2367>();
      var10000[7] = (String)Constants.cs<"c",2368>();
      var10000[8] = (String)Constants.cs<"c",2369>();
      var10000[9] = long.class;
      e[9] = (String)Constants.cs<"c",2370>();
      var10000[10] = (String)Constants.cs<"c",2371>();
      var10000[11] = (String)Constants.cs<"c",2372>();
      var10000[12] = (String)Constants.cs<"c",2373>();
      var10000[13] = (String)Constants.cs<"c",2374>();
      var10000[14] = (String)Constants.cs<"c",2375>();
      var10000[15] = (String)Constants.cs<"c",2376>();
      var10000[16] = (String)Constants.cs<"c",2377>();
      var10000[17] = (String)Constants.cs<"c",2378>();
      var10000[18] = (String)Constants.cs<"c",2379>();
      var10000[19] = (String)Constants.cs<"c",2380>();
      var10000[20] = (String)Constants.cs<"c",2381>();
      var10000[21] = (String)Constants.cs<"c",2382>();
      var10000[22] = (String)Constants.cs<"c",2383>();
      var10000[23] = (String)Constants.cs<"c",2384>();
      var10000[24] = boolean.class;
      e[24] = (String)Constants.cs<"c",2385>();
      var10000[25] = (String)Constants.cs<"c",2386>();
      var10000[26] = (String)Constants.cs<"c",2387>();
      var10000[27] = (String)Constants.cs<"c",2388>();
      var10000[28] = (String)Constants.cs<"c",2389>();
      var10000[29] = (String)Constants.cs<"c",2390>();
      var10000[30] = (String)Constants.cs<"c",2391>();
      var10000[31] = (String)Constants.cs<"c",2392>();
      var10000[32] = (String)Constants.cs<"c",2393>();
      var10000[33] = (String)Constants.cs<"c",2394>();
      var10000[34] = (String)Constants.cs<"c",2395>();
      var10000[35] = (String)Constants.cs<"c",2396>();
      var10000[36] = (String)Constants.cs<"c",2397>();
      var10000[37] = (String)Constants.cs<"c",2398>();
      var10000[38] = (String)Constants.cs<"c",2399>();
      var10000[39] = (String)Constants.cs<"c",2400>();
      var10000[40] = (String)Constants.cs<"c",2401>();
      var10000[41] = (String)Constants.cs<"c",2402>();
      var10000[42] = (String)Constants.cs<"c",2403>();
      var10000[43] = (String)Constants.cs<"c",2404>();
      var10000[44] = (String)Constants.cs<"c",2405>();
      var10000[45] = (String)Constants.cs<"c",2406>();
      var10000[46] = (String)Constants.cs<"c",2407>();
      var10000[47] = (String)Constants.cs<"c",2408>();
      var10000[48] = (String)Constants.cs<"c",2409>();
      var10000[49] = (String)Constants.cs<"c",2410>();
      var10000[50] = (String)Constants.cs<"c",2411>();
      var10000[51] = (String)Constants.cs<"c",2412>();
      var10000[52] = (String)Constants.cs<"c",2413>();
      var10000[53] = (String)Constants.cs<"c",2414>();
      var10000[54] = (String)Constants.cs<"c",2415>();
      var10000[55] = (String)Constants.cs<"c",2416>();
      var10000[56] = (String)Constants.cs<"c",2417>();
      var10000[57] = (String)Constants.cs<"c",2418>();
      var10000[58] = (String)Constants.cs<"c",2419>();
      var10000[59] = (String)Constants.cs<"c",2420>();
      var10000[60] = (String)Constants.cs<"c",2421>();
      var10000[61] = (String)Constants.cs<"c",2422>();
      var10000[62] = (String)Constants.cs<"c",2423>();
      var10000[63] = (String)Constants.cs<"c",2424>();
      var10000[64] = (String)Constants.cs<"c",2425>();
      var10000[65] = (String)Constants.cs<"c",2426>();
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = e[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               d[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     d[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",2427>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",2428>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",2970>(), 0L);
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = e[var4];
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
               d[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",2429>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",2971>(), 0L);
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
                     d[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",2430>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",2431>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",2432>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",2972>(), 0L);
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
         if (var8 != 'P' && var8 != 239 && var8 != 254 && var8 != 'R') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 197) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 249) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'P') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 239) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 254) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",2433>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",2434>()))
            .append((String)Constants.cs<"c",2435>())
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
            (String)Constants.cs<"c",2436>() + (String)Constants.cs<"c",2437>() + var1 + (String)Constants.cs<"c",2438>() + var2.toString(), var5
         );
      }
   }
}
