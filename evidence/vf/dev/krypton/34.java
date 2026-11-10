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

public class 34 {
   public static final int 0;
   private static final 2l 4;
   private static final 2l 5;
   private static final 2l 1;
   private static final long a = d.a(5641370356402723850L, 5261158257588543239L, MethodHandles.lookup().lookupClass()).a(50853151883815L);
   private static final Object[] b = new Object[19];
   private static final String[] c = new String[19];

   private _4/* $VF was: 34*/() {
   }

   public static boolean _/* $VF was: 3*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 2
      // 03: aaload
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 2
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast java/lang/Integer
      // 11: invokevirtual java/lang/Integer.intValue ()I
      // 14: istore 1
      // 15: dup
      // 16: bipush 4
      // 17: aaload
      // 18: checkcast java/lang/Integer
      // 1b: invokevirtual java/lang/Integer.intValue ()I
      // 1e: istore 4
      // 20: dup
      // 21: bipush 3
      // 22: aaload
      // 23: checkcast java/lang/Long
      // 26: invokevirtual java/lang/Long.longValue ()J
      // 29: lstore 6
      // 2b: dup
      // 2c: bipush 1
      // 2d: aaload
      // 2e: checkcast java/lang/Integer
      // 31: invokevirtual java/lang/Integer.intValue ()I
      // 34: istore 5
      // 36: dup
      // 37: bipush 5
      // 38: aaload
      // 39: checkcast java/lang/Integer
      // 3c: invokevirtual java/lang/Integer.intValue ()I
      // 3f: istore 8
      // 41: dup
      // 42: bipush 6
      // 44: aaload
      // 45: checkcast java/lang/Integer
      // 48: invokevirtual java/lang/Integer.intValue ()I
      // 4b: istore 3
      // 4c: pop
      // 4d: getstatic dev/krypton/34.a J
      // 50: lload 6
      // 52: lxor
      // 53: lstore 6
      // 55: invokestatic dev/krypton/1Z.0 ()I
      // 58: istore 9
      // 5a: iload 1
      // 5b: iload 9
      // 5d: ifne 73
      // 60: iload 2
      // 61: if_icmplt db
      // 64: goto 6b
      // 67: invokestatic dev/krypton/34.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6a: athrow
      // 6b: iload 1
      // 6c: goto 73
      // 6f: invokestatic dev/krypton/34.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 72: athrow
      // 73: iload 2
      // 74: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8530 ]
      // 77: lload 6
      // 79: lcmp
      // 7a: ifle 85
      // 7d: iload 9
      // 7f: ifne af
      // 82: iload 8
      // 84: iadd
      // 85: if_icmpge db
      // 88: goto 8f
      // 8b: invokestatic dev/krypton/34.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 8e: athrow
      // 8f: iload 5
      // 91: lload 6
      // 93: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8531 ]
      // 96: lcmp
      // 97: ifgt b4
      // 9a: iload 9
      // 9c: ifne b4
      // 9f: goto a6
      // a2: invokestatic dev/krypton/34.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // a5: athrow
      // a6: iload 4
      // a8: goto af
      // ab: invokestatic dev/krypton/34.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // ae: athrow
      // af: if_icmplt db
      // b2: iload 5
      // b4: iload 9
      // b6: lload 6
      // b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8532 ]
      // bb: lcmp
      // bc: ifge c6
      // bf: ifne d8
      // c2: iload 4
      // c4: iload 3
      // c5: iadd
      // c6: if_icmpge db
      // c9: goto d0
      // cc: invokestatic dev/krypton/34.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // cf: athrow
      // d0: bipush 1
      // d1: goto d8
      // d4: invokestatic dev/krypton/34.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // d7: athrow
      // d8: goto dc
      // db: bipush 0
      // dc: ireturn
   }

   public static void _/* $VF was: 0*/(Object[] var0) {
      int var4 = (Integer)var0[4];
      int var2 = (Integer)var0[2];
      long var5 = (Long)var0[1];
      boolean var1 = (Boolean)var0[5];
      3h var7 = (3h)var0[0];
      int var3 = (Integer)var0[3];
      var5 = a ^ var5;
      long var8 = (var5 ^ (long)Constants.cl<"c",8533>()) & (long)Constants.cl<"c",8534>();
      long var10 = (var5 ^ (long)Constants.cl<"c",8535>()) & (long)Constants.cl<"c",8536>();

      3h var10000;
      2l var10001;
      label17: {
         try {
            var10000 = var7;
            if (var1) {
               var10001 = a<"ñ">((long)Constants.cl<"c",8537>(), var5);
               break label17;
            }
         } catch (2Q var13) {
            throw a(var13);
         }

         var10001 = a<"ñ">((long)Constants.cl<"c",8538>(), var5);
      }

      double var10002 = var2;
      double var10004 = var3;
      double var10005 = var2 + var4;
      double var10006 = var3 + var4;
      Object[] var10009 = new Object[]{null, null, null, null, null, null, (double)Constants.cd<"c",601>()};
      var10009[5] = var10006;
      var10009[4] = var10005;
      var10009[3] = var10004;
      var10009[2] = var8;
      var10009[1] = var10002;
      var10009[0] = var10001;
      a<"C">(var10000, var10009, (long)Constants.cl<"c",8539>(), var5);
      float var12 = a<"p">((float)Constants.cf<"c",166>(), var4 * (float)Constants.cf<"c",167>(), (long)Constants.cl<"c",8540>(), var5);
      String var15 = (String)Constants.cs<"c",5912>();
      double var16 = var2 + (var4 - var12) / (float)Constants.cf<"c",168>();
      var10002 = var3 + (var4 - var12) / (float)Constants.cf<"c",169>();
      double var10003 = var12;
      Object[] var10007 = new Object[]{null, null, null, null, a<"ñ">((long)Constants.cl<"c",8541>(), var5), var10};
      var10007[3] = var10003;
      var10007[2] = var10002;
      var10007[1] = var16;
      var10007[0] = var15;
      a<"p">(var10007, (long)Constants.cl<"c",8542>(), var5);
   }

   public static double _/* $VF was: 9*/(Object[] var0) {
      double var7 = (Double)var0[4];
      double var1 = (Double)var0[6];
      3h var10 = (3h)var0[0];
      double var5 = (Double)var0[3];
      2l var11 = (2l)var0[5];
      long var3 = (Long)var0[2];
      String var9 = (String)var0[1];
      var3 = a ^ var3;
      long var12 = (var3 ^ (long)Constants.cl<"c",8543>()) & (long)Constants.cl<"c",8544>();
      Object[] var10008 = new Object[]{null, null, null, null, var11, var1};
      var10008[3] = var7;
      var10008[2] = var12;
      var10008[1] = var5;
      var10008[0] = var9;
      return a<"C">(var10, var10008, (long)Constants.cl<"c",8545>(), var3);
   }

   static {
      long var11 = a ^ 82435211540724L;
      long var13 = (var11 ^ -4296374622749657142L) & 4078827499166750718L;
      long var15 = (var11 ^ 6774837596010741246L) & 111177564877355901L;
      a();
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)(var11 << var2 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var0 = new long[12];
      int var4 = 0;
      String var5 = "rá4>C\u0011\u0095+\u0082Ã²@¨\u0010\u008a\"3o*NF¶\u0013\u0098\f?ë\fã@ÆÁ\u008dÍ»\u009f[uóÔ«²öyXª\u008d\u001c7y÷XÑ¢Lúä\u0082ïÏ$\u0099ÐBÖÌ/Â\u008d\u008a\u000bÙ\u000e\u008b\u0005«2w§\u0001";
      int var6 = "rá4>C\u0011\u0095+\u0082Ã²@¨\u0010\u008a\"3o*NF¶\u0013\u0098\f?ë\fã@ÆÁ\u008dÍ»\u009f[uóÔ«²öyXª\u008d\u001c7y÷XÑ¢Lúä\u0082ïÏ$\u0099ÐBÖÌ/Â\u008d\u008a\u000bÙ\u000e\u008b\u0005«2w§\u0001"
         .length();
      byte var3 = 0;

      label23:
      while (true) {
         int var10001 = var3;
         var3 += 8;
         byte[] var7 = var5.substring(var10001, var3).getBytes("ISO-8859-1");
         long[] var18 = var0;
         var10001 = var4++;
         long var21 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var23 = -1;

         while (true) {
            long var8 = var21;
            byte[] var10 = var1.doFinal(
               new byte[]{
                  (byte)(var8 >>> 56),
                  (byte)(var8 >>> 48),
                  (byte)(var8 >>> 40),
                  (byte)(var8 >>> 32),
                  (byte)(var8 >>> 24),
                  (byte)(var8 >>> 16),
                  (byte)(var8 >>> 8),
                  (byte)var8
               }
            );
            long var25 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var23) {
               case 0:
                  var18[var10001] = var25;
                  if (var3 >= var6) {
                     0 = (int)var0[6];
                     4 = new 2l((int)var0[8], (int)var0[1], (int)var0[0], (int)var0[10], var15);
                     5 = new 2l((int)var0[4], (int)var0[7], (int)var0[2], (int)var0[11], var15);
                     1 = new 2l((int)var0[9], (int)var0[3], var13, (int)var0[5]);
                     return;
                  }
                  break;
               default:
                  var18[var10001] = var25;
                  if (var3 < var6) {
                     continue label23;
                  }

                  var5 = "ì;r ©\u001cÅ\u000e´\u0012{0é-]\u0081";
                  var6 = "ì;r ©\u001cÅ\u000e´\u0012{0é-]\u0081".length();
                  var3 = 0;
            }

            byte var20 = var3;
            var3 += 8;
            var7 = var5.substring(var20, var3).getBytes("ISO-8859-1");
            var18 = var0;
            var10001 = var4++;
            var21 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var23 = 0;
         }
      }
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
               case 0 -> 60;
               case 1 -> 52;
               case 2 -> 24;
               case 3 -> 22;
               case 4 -> 39;
               case 5 -> 19;
               case 6 -> 35;
               case 7 -> 3;
               case 8 -> 15;
               case 9 -> 16;
               case 10 -> 61;
               case 11 -> 63;
               case 12 -> 34;
               case 13 -> 50;
               case 14 -> 28;
               case 15 -> 26;
               case 16 -> 13;
               case 17 -> 17;
               case 18 -> 29;
               case 19 -> 53;
               case 20 -> 57;
               case 21 -> 14;
               case 22 -> 10;
               case 23 -> 4;
               case 24 -> 58;
               case 25 -> 54;
               case 26 -> 9;
               case 27 -> 41;
               case 28 -> 20;
               case 29 -> 49;
               case 30 -> 40;
               case 31 -> 59;
               case 32 -> 0;
               case 33 -> 36;
               case 34 -> 27;
               case 35 -> 1;
               case 36 -> 18;
               case 37 -> 43;
               case 38 -> 25;
               case 39 -> 31;
               case 40 -> 38;
               case 41 -> 11;
               case 42 -> 12;
               case 43 -> 51;
               case 44 -> 8;
               case 45 -> 21;
               case 46 -> 62;
               case 47 -> 44;
               case 48 -> 46;
               case 49 -> 55;
               case 50 -> 42;
               case 51 -> 6;
               case 52 -> 45;
               case 53 -> 37;
               case 54 -> 48;
               case 55 -> 33;
               case 56 -> 32;
               case 57 -> 56;
               case 58 -> 23;
               case 59 -> 30;
               case 60 -> 2;
               case 61 -> 7;
               case 62 -> 5;
               default -> 47;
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
      b[0] = (String)Constants.cs<"c",5913>();
      var10000[1] = float.class;
      c[1] = (String)Constants.cs<"c",5914>();
      var10000[2] = (String)Constants.cs<"c",5915>();
      var10000[3] = (String)Constants.cs<"c",5916>();
      var10000[4] = void.class;
      c[4] = (String)Constants.cs<"c",5917>();
      var10000[5] = (String)Constants.cs<"c",5918>();
      var10000[6] = (String)Constants.cs<"c",5919>();
      var10000[7] = (String)Constants.cs<"c",5920>();
      var10000[8] = (String)Constants.cs<"c",5921>();
      var10000[9] = (String)Constants.cs<"c",5922>();
      var10000[10] = double.class;
      c[10] = (String)Constants.cs<"c",5923>();
      var10000[11] = (String)Constants.cs<"c",5924>();
      var10000[12] = (String)Constants.cs<"c",5925>();
      var10000[13] = (String)Constants.cs<"c",5926>();
      var10000[14] = (String)Constants.cs<"c",5927>();
      var10000[15] = (String)Constants.cs<"c",5928>();
      var10000[16] = (String)Constants.cs<"c",5929>();
      var10000[17] = (String)Constants.cs<"c",5930>();
      var10000[18] = (String)Constants.cs<"c",5931>();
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

            if (var12.getName().equals((String)Constants.cs<"c",5932>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",5933>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",8546>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",5934>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",8547>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",5935>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",5936>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",5937>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",8548>(), 0L);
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
         if (var8 != 164 && var8 != 'A' && var8 != 241 && var8 != '$') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'C') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'p') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 164) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'A') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 241) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",5938>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",5939>()))
            .append((String)Constants.cs<"c",5940>())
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
            (String)Constants.cs<"c",5941>() + (String)Constants.cs<"c",5942>() + var1 + (String)Constants.cs<"c",5943>() + var2.toString(), var5
         );
      }
   }
}
