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

public class 81 extends 0L {
   private final 4P 6;
   private static final long a = dev.krypton.d.a(-3214876045639458252L, -2210536400337884178L, MethodHandles.lookup().lookupClass()).a(177505148458105L);
   private static final String d;
   private static final Object[] e = new Object[34];
   private static final String[] f = new String[34];

   public _1/* $VF was: 81*/(5M var1, int var2, 4q var3, int var4, short var5, char var6) {
      long var7 = ((long)var2 << 32 | (long)var5 << 48 >>> 32 | (long)var6 << 48 >>> 48) ^ a;
      long var9 = (var7 ^ (long)Constants.cl<"c",45397>()) & (long)Constants.cl<"c",45398>();
      super(var1, var3, var9, var4);
      this.6 = (4P)var3;
   }

   @Override
   protected void _/* $VF was: 7*/(Object[] var1) {
      int var2 = (Integer)var1[2];
      3h var6 = (3h)var1[0];
      int var5 = (Integer)var1[1];
      long var3 = (Long)var1[3];
      long var7 = (var3 ^ (long)Constants.cl<"c",45399>()) & (long)Constants.cl<"c",45400>();
      long var9 = (var3 ^ (long)Constants.cl<"c",45401>()) & (long)Constants.cl<"c",45402>();
      Object[] var10007 = new Object[]{
         null,
         null,
         null,
         a<"Ä">(
            a<"Ä">(
               a<"Ä">(
                  new StringBuilder(),
                  a<"Ä">(
                     a<"Ä">(a<"Ô">(this, (long)Constants.cl<"c",45403>(), var3), new Object[]{var7}, (long)Constants.cl<"c",45404>(), var3),
                     (long)Constants.cl<"c",45405>(),
                     var3
                  ),
                  (long)Constants.cl<"c",45406>(),
                  var3
               ),
               d,
               (long)Constants.cl<"c",45407>(),
               var3
            ),
            (long)Constants.cl<"c",45408>(),
            var3
         ),
         var9
      };
      var10007[2] = var2;
      var10007[1] = var5;
      var10007[0] = var6;
      a<"Ä">(this, var10007, (long)Constants.cl<"c",45409>(), var3);
   }

   @Override
   public void _/* $VF was: 2*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast java/lang/Boolean
      // 007: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 00a: istore 5
      // 00c: dup
      // 00d: bipush 0
      // 00e: aaload
      // 00f: checkcast java/lang/Long
      // 012: invokevirtual java/lang/Long.longValue ()J
      // 015: lstore 2
      // 016: dup
      // 017: bipush 1
      // 018: aaload
      // 019: checkcast net/minecraft/class_11909
      // 01c: astore 4
      // 01e: pop
      // 01f: lload 2
      // 020: dup2
      // 021: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45410 ]
      // 024: lxor
      // 025: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45411 ]
      // 028: land
      // 029: lstore 6
      // 02b: dup2
      // 02c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45412 ]
      // 02f: lxor
      // 030: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45413 ]
      // 033: land
      // 034: lstore 8
      // 036: dup2
      // 037: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45414 ]
      // 03a: lxor
      // 03b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45415 ]
      // 03e: land
      // 03f: lstore 10
      // 041: pop2
      // 042: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 045: astore 12
      // 047: aload 0
      // 048: aload 12
      // 04a: ifnull 0f1
      // 04d: aload 4
      // 04f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45416 ]
      // 052: lload 2
      // 053: invokedynamic Ä (Ljava/lang/Object;JJ)D bsm=dev/krypton/81.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: lload 8
      // 05a: dup2_x2
      // 05b: pop2
      // 05c: aload 4
      // 05e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45417 ]
      // 061: lload 2
      // 062: invokedynamic Ä (Ljava/lang/Object;JJ)D bsm=dev/krypton/81.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: bipush 3
      // 068: anewarray 82
      // 06b: dup_x2
      // 06c: dup_x2
      // 06d: pop
      // 06e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 071: bipush 2
      // 072: swap
      // 073: aastore
      // 074: dup_x2
      // 075: dup_x2
      // 076: pop
      // 077: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 07a: bipush 1
      // 07b: swap
      // 07c: aastore
      // 07d: dup_x2
      // 07e: dup_x2
      // 07f: pop
      // 080: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 083: bipush 0
      // 084: swap
      // 085: aastore
      // 086: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45418 ]
      // 089: lload 2
      // 08a: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/81.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: ifeq 0f0
      // 092: goto 099
      // 095: invokestatic dev/krypton/81.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 098: athrow
      // 099: aload 4
      // 09b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45419 ]
      // 09e: lload 2
      // 09f: invokedynamic Ä (Ljava/lang/Object;JJ)I bsm=dev/krypton/81.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: ifne 0f0
      // 0a7: goto 0ae
      // 0aa: invokestatic dev/krypton/81.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ad: athrow
      // 0ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45420 ]
      // 0b1: lload 2
      // 0b2: invokedynamic è (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/81.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: aload 0
      // 0b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45421 ]
      // 0bb: lload 2
      // 0bc: invokedynamic Ô (Ljava/lang/Object;JJ)Ldev/krypton/4P; bsm=dev/krypton/81.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: lload 6
      // 0c3: dup2_x1
      // 0c4: pop2
      // 0c5: bipush 2
      // 0c6: anewarray 82
      // 0c9: dup_x1
      // 0ca: swap
      // 0cb: bipush 1
      // 0cc: swap
      // 0cd: aastore
      // 0ce: dup_x2
      // 0cf: dup_x2
      // 0d0: pop
      // 0d1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d4: bipush 0
      // 0d5: swap
      // 0d6: aastore
      // 0d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45422 ]
      // 0da: lload 2
      // 0db: invokedynamic C (Ljava/lang/Object;JJ)Ldev/krypton/36; bsm=dev/krypton/81.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45423 ]
      // 0e3: lload 2
      // 0e4: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/81.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: goto 0f0
      // 0ec: invokestatic dev/krypton/81.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ef: athrow
      // 0f0: aload 0
      // 0f1: lload 10
      // 0f3: aload 4
      // 0f5: iload 5
      // 0f7: bipush 3
      // 0f8: anewarray 82
      // 0fb: dup_x1
      // 0fc: swap
      // 0fd: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 100: bipush 2
      // 101: swap
      // 102: aastore
      // 103: dup_x1
      // 104: swap
      // 105: bipush 1
      // 106: swap
      // 107: aastore
      // 108: dup_x2
      // 109: dup_x2
      // 10a: pop
      // 10b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 10e: bipush 0
      // 10f: swap
      // 110: aastore
      // 111: invokespecial dev/krypton/0L.2 ([Ljava/lang/Object;)V
      // 114: return
   }

   static {
      b();
      long var0 = a ^ 39777061894899L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("\u001e?Y^¤ç\u001aÝ".getBytes("ISO-8859-1"));
      String var5 = b(var4).intern();
      byte var10001 = -1;
      d = var5;
   }

   private static 2Q a(2Q var0) {
      return var0;
   }

   private static String b(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = (int)Constants.ci<"c",5366>() & var0[var4]) < 192) {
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

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      } else {
         Object var5 = e[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 47;
               case 1 -> 52;
               case 2 -> 20;
               case 3 -> 24;
               case 4 -> 16;
               case 5 -> 53;
               case 6 -> 1;
               case 7 -> 46;
               case 8 -> 2;
               case 9 -> 36;
               case 10 -> 60;
               case 11 -> 18;
               case 12 -> 61;
               case 13 -> 10;
               case 14 -> 57;
               case 15 -> 63;
               case 16 -> 58;
               case 17 -> 21;
               case 18 -> 45;
               case 19 -> 43;
               case 20 -> 3;
               case 21 -> 48;
               case 22 -> 14;
               case 23 -> 31;
               case 24 -> 13;
               case 25 -> 55;
               case 26 -> 59;
               case 27 -> 6;
               case 28 -> 5;
               case 29 -> 17;
               case 30 -> 50;
               case 31 -> 56;
               case 32 -> 26;
               case 33 -> 32;
               case 34 -> 44;
               case 35 -> 49;
               case 36 -> 0;
               case 37 -> 9;
               case 38 -> 54;
               case 39 -> 40;
               case 40 -> 15;
               case 41 -> 23;
               case 42 -> 8;
               case 43 -> 51;
               case 44 -> 33;
               case 45 -> 35;
               case 46 -> 22;
               case 47 -> 29;
               case 48 -> 37;
               case 49 -> 19;
               case 50 -> 4;
               case 51 -> 41;
               case 52 -> 25;
               case 53 -> 62;
               case 54 -> 30;
               case 55 -> 11;
               case 56 -> 28;
               case 57 -> 38;
               case 58 -> 34;
               case 59 -> 42;
               case 60 -> 27;
               case 61 -> 12;
               case 62 -> 7;
               default -> 39;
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

            f[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      Object[] var10000 = e;
      e[0] = (String)Constants.cs<"c",27728>();
      var10000[1] = (String)Constants.cs<"c",27729>();
      var10000[2] = (String)Constants.cs<"c",27730>();
      var10000[3] = (String)Constants.cs<"c",27731>();
      var10000[4] = (String)Constants.cs<"c",27732>();
      var10000[5] = (String)Constants.cs<"c",27733>();
      var10000[6] = (String)Constants.cs<"c",27734>();
      var10000[7] = void.class;
      f[7] = (String)Constants.cs<"c",27735>();
      var10000[8] = int.class;
      f[8] = (String)Constants.cs<"c",27736>();
      var10000[9] = (String)Constants.cs<"c",27737>();
      var10000[10] = (String)Constants.cs<"c",27738>();
      var10000[11] = double.class;
      f[11] = (String)Constants.cs<"c",27739>();
      var10000[12] = (String)Constants.cs<"c",27740>();
      var10000[13] = (String)Constants.cs<"c",27741>();
      var10000[14] = (String)Constants.cs<"c",27742>();
      var10000[15] = (String)Constants.cs<"c",27743>();
      var10000[16] = (String)Constants.cs<"c",27744>();
      var10000[17] = (String)Constants.cs<"c",27745>();
      var10000[18] = boolean.class;
      f[18] = (String)Constants.cs<"c",27746>();
      var10000[19] = (String)Constants.cs<"c",27747>();
      var10000[20] = (String)Constants.cs<"c",27748>();
      var10000[21] = (String)Constants.cs<"c",27749>();
      var10000[22] = (String)Constants.cs<"c",27750>();
      var10000[23] = (String)Constants.cs<"c",27751>();
      var10000[24] = (String)Constants.cs<"c",27752>();
      var10000[25] = (String)Constants.cs<"c",27753>();
      var10000[26] = (String)Constants.cs<"c",27754>();
      var10000[27] = (String)Constants.cs<"c",27755>();
      var10000[28] = (String)Constants.cs<"c",27756>();
      var10000[29] = (String)Constants.cs<"c",27757>();
      var10000[30] = (String)Constants.cs<"c",27758>();
      var10000[31] = (String)Constants.cs<"c",27759>();
      var10000[32] = (String)Constants.cs<"c",27760>();
      var10000[33] = (String)Constants.cs<"c",27761>();
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4]);
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = f[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               e[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     e[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",27762>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",27763>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",45424>(), 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = f[var4];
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
               e[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",27764>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",45425>(), 0L);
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
                     e[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",27765>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",27766>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",27767>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",45426>(), 0L);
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
         if (var8 != 212 && var8 != 'l' && var8 != 232 && var8 != 216) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 196) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'C') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 212) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'l') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 232) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",27768>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",27769>()))
            .append((String)Constants.cs<"c",27770>())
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
            (String)Constants.cs<"c",27771>() + (String)Constants.cs<"c",27772>() + var1 + (String)Constants.cs<"c",27773>() + var2.toString(), var5
         );
      }
   }
}
