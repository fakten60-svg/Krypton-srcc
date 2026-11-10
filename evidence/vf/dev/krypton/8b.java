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

public class 8B extends 0L {
   private final 4x 3;
   private static final long a = dev.krypton.d.a(8576935593017894830L, 2513098192731009429L, MethodHandles.lookup().lookupClass()).a(137954977862935L);
   private static final String d;
   private static final Object[] e = new Object[34];
   private static final String[] f = new String[34];

   public _B/* $VF was: 8B*/(5M var1, long var2, 4q var4, int var5) {
      var2 = a ^ var2;
      long var6 = (var2 ^ (long)Constants.cl<"c",45581>()) & (long)Constants.cl<"c",45582>();
      super(var1, var4, var6, var5);
      this.3 = (4x)var4;
   }

   @Override
   protected void _/* $VF was: 7*/(Object[] var1) {
      3h var3 = (3h)var1[0];
      int var2 = (Integer)var1[2];
      long var4 = (Long)var1[3];
      int var6 = (Integer)var1[1];
      long var7 = (var4 ^ (long)Constants.cl<"c",45583>()) & (long)Constants.cl<"c",45584>();
      long var9 = (var4 ^ (long)Constants.cl<"c",45585>()) & (long)Constants.cl<"c",45586>();
      Object[] var10007 = new Object[]{
         null,
         null,
         null,
         a<"¥">(
            a<"¥">(
               a<"¥">(
                  new StringBuilder(),
                  a<"¥">(
                     a<"¥">(a<"Ä">(this, (long)Constants.cl<"c",45587>(), var4), new Object[]{var7}, (long)Constants.cl<"c",45588>(), var4),
                     (long)Constants.cl<"c",45589>(),
                     var4
                  ),
                  (long)Constants.cl<"c",45590>(),
                  var4
               ),
               d,
               (long)Constants.cl<"c",45591>(),
               var4
            ),
            (long)Constants.cl<"c",45592>(),
            var4
         ),
         var9
      };
      var10007[2] = var2;
      var10007[1] = var6;
      var10007[0] = var3;
      a<"¥">(this, var10007, (long)Constants.cl<"c",45593>(), var4);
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
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 4
      // 00c: dup
      // 00d: bipush 1
      // 00e: aaload
      // 00f: checkcast net/minecraft/class_11909
      // 012: astore 3
      // 013: dup
      // 014: bipush 2
      // 015: aaload
      // 016: checkcast java/lang/Boolean
      // 019: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 01c: istore 2
      // 01d: pop
      // 01e: lload 4
      // 020: dup2
      // 021: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45594 ]
      // 024: lxor
      // 025: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45595 ]
      // 028: land
      // 029: lstore 6
      // 02b: dup2
      // 02c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45596 ]
      // 02f: lxor
      // 030: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45597 ]
      // 033: land
      // 034: lstore 8
      // 036: dup2
      // 037: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45598 ]
      // 03a: lxor
      // 03b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45599 ]
      // 03e: land
      // 03f: lstore 10
      // 041: pop2
      // 042: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 045: astore 12
      // 047: aload 0
      // 048: aload 12
      // 04a: ifnull 0f4
      // 04d: aload 3
      // 04e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45600 ]
      // 051: lload 4
      // 053: invokedynamic ¥ (Ljava/lang/Object;JJ)D bsm=dev/krypton/8B.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: lload 8
      // 05a: dup2_x2
      // 05b: pop2
      // 05c: aload 3
      // 05d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45601 ]
      // 060: lload 4
      // 062: invokedynamic ¥ (Ljava/lang/Object;JJ)D bsm=dev/krypton/8B.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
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
      // 086: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45602 ]
      // 089: lload 4
      // 08b: invokedynamic ¥ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/8B.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: ifeq 0f3
      // 093: goto 09a
      // 096: invokestatic dev/krypton/8B.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 099: athrow
      // 09a: aload 3
      // 09b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45603 ]
      // 09e: lload 4
      // 0a0: invokedynamic ¥ (Ljava/lang/Object;JJ)I bsm=dev/krypton/8B.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: ifne 0f3
      // 0a8: goto 0af
      // 0ab: invokestatic dev/krypton/8B.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ae: athrow
      // 0af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45604 ]
      // 0b2: lload 4
      // 0b4: invokedynamic C (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/8B.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: aload 0
      // 0ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45605 ]
      // 0bd: lload 4
      // 0bf: invokedynamic Ä (Ljava/lang/Object;JJ)Ldev/krypton/4x; bsm=dev/krypton/8B.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: lload 6
      // 0c6: bipush 2
      // 0c7: anewarray 82
      // 0ca: dup_x2
      // 0cb: dup_x2
      // 0cc: pop
      // 0cd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d0: bipush 1
      // 0d1: swap
      // 0d2: aastore
      // 0d3: dup_x1
      // 0d4: swap
      // 0d5: bipush 0
      // 0d6: swap
      // 0d7: aastore
      // 0d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45606 ]
      // 0db: lload 4
      // 0dd: invokedynamic Â (Ljava/lang/Object;JJ)Ldev/krypton/36; bsm=dev/krypton/8B.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45607 ]
      // 0e5: lload 4
      // 0e7: invokedynamic ¥ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/8B.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: goto 0f3
      // 0ef: invokestatic dev/krypton/8B.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0f2: athrow
      // 0f3: aload 0
      // 0f4: lload 10
      // 0f6: aload 3
      // 0f7: iload 2
      // 0f8: bipush 3
      // 0f9: anewarray 82
      // 0fc: dup_x1
      // 0fd: swap
      // 0fe: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 101: bipush 2
      // 102: swap
      // 103: aastore
      // 104: dup_x1
      // 105: swap
      // 106: bipush 1
      // 107: swap
      // 108: aastore
      // 109: dup_x2
      // 10a: dup_x2
      // 10b: pop
      // 10c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 10f: bipush 0
      // 110: swap
      // 111: aastore
      // 112: invokespecial dev/krypton/0L.2 ([Ljava/lang/Object;)V
      // 115: return
   }

   static {
      b();
      long var0 = a ^ 80757629937252L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("Jü\u0083q##É¨®äpJºC%Û".getBytes("ISO-8859-1"));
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
         if ((var5 = (int)Constants.ci<"c",5389>() & var0[var4]) < 192) {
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
               case 1 -> 43;
               case 2 -> 58;
               case 3 -> 4;
               case 4 -> 53;
               case 5 -> 40;
               case 6 -> 41;
               case 7 -> 12;
               case 8 -> 13;
               case 9 -> 45;
               case 10 -> 21;
               case 11 -> 35;
               case 12 -> 3;
               case 13 -> 5;
               case 14 -> 37;
               case 15 -> 52;
               case 16 -> 46;
               case 17 -> 28;
               case 18 -> 29;
               case 19 -> 61;
               case 20 -> 49;
               case 21 -> 1;
               case 22 -> 33;
               case 23 -> 39;
               case 24 -> 55;
               case 25 -> 9;
               case 26 -> 44;
               case 27 -> 25;
               case 28 -> 51;
               case 29 -> 17;
               case 30 -> 54;
               case 31 -> 26;
               case 32 -> 34;
               case 33 -> 19;
               case 34 -> 30;
               case 35 -> 48;
               case 36 -> 18;
               case 37 -> 27;
               case 38 -> 22;
               case 39 -> 32;
               case 40 -> 10;
               case 41 -> 2;
               case 42 -> 63;
               case 43 -> 23;
               case 44 -> 62;
               case 45 -> 57;
               case 46 -> 24;
               case 47 -> 38;
               case 48 -> 14;
               case 49 -> 16;
               case 50 -> 50;
               case 51 -> 59;
               case 52 -> 60;
               case 53 -> 15;
               case 54 -> 42;
               case 55 -> 7;
               case 56 -> 56;
               case 57 -> 8;
               case 58 -> 0;
               case 59 -> 20;
               case 60 -> 11;
               case 61 -> 31;
               case 62 -> 6;
               default -> 36;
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
      e[0] = (String)Constants.cs<"c",27956>();
      var10000[1] = int.class;
      f[1] = (String)Constants.cs<"c",27957>();
      var10000[2] = double.class;
      f[2] = (String)Constants.cs<"c",27958>();
      var10000[3] = (String)Constants.cs<"c",27959>();
      var10000[4] = (String)Constants.cs<"c",27960>();
      var10000[5] = void.class;
      f[5] = (String)Constants.cs<"c",27961>();
      var10000[6] = (String)Constants.cs<"c",27962>();
      var10000[7] = (String)Constants.cs<"c",27963>();
      var10000[8] = (String)Constants.cs<"c",27964>();
      var10000[9] = boolean.class;
      f[9] = (String)Constants.cs<"c",27965>();
      var10000[10] = (String)Constants.cs<"c",27966>();
      var10000[11] = (String)Constants.cs<"c",27967>();
      var10000[12] = (String)Constants.cs<"c",27968>();
      var10000[13] = (String)Constants.cs<"c",27969>();
      var10000[14] = (String)Constants.cs<"c",27970>();
      var10000[15] = (String)Constants.cs<"c",27971>();
      var10000[16] = (String)Constants.cs<"c",27972>();
      var10000[17] = (String)Constants.cs<"c",27973>();
      var10000[18] = (String)Constants.cs<"c",27974>();
      var10000[19] = (String)Constants.cs<"c",27975>();
      var10000[20] = (String)Constants.cs<"c",27976>();
      var10000[21] = (String)Constants.cs<"c",27977>();
      var10000[22] = (String)Constants.cs<"c",27978>();
      var10000[23] = (String)Constants.cs<"c",27979>();
      var10000[24] = (String)Constants.cs<"c",27980>();
      var10000[25] = (String)Constants.cs<"c",27981>();
      var10000[26] = (String)Constants.cs<"c",27982>();
      var10000[27] = (String)Constants.cs<"c",27983>();
      var10000[28] = (String)Constants.cs<"c",27984>();
      var10000[29] = (String)Constants.cs<"c",27985>();
      var10000[30] = (String)Constants.cs<"c",27986>();
      var10000[31] = (String)Constants.cs<"c",27987>();
      var10000[32] = (String)Constants.cs<"c",27988>();
      var10000[33] = (String)Constants.cs<"c",27989>();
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

            if (var12.getName().equals((String)Constants.cs<"c",27990>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",27991>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",45608>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",27992>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",45609>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",27993>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",27994>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",27995>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",45610>(), 0L);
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
         if (var8 != 196 && var8 != 213 && var8 != 'C' && var8 != 'D') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 165) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 194) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 196) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 213) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'C') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",27996>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",27997>()))
            .append((String)Constants.cs<"c",27998>())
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
            (String)Constants.cs<"c",27999>() + (String)Constants.cs<"c",28000>() + var1 + (String)Constants.cs<"c",28001>() + var2.toString(), var5
         );
      }
   }
}
