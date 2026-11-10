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

public class 7O {
   public static final int 1;
   public static final int 7;
   public static final int 6;
   private static final 2l 9;
   private static final 2l 5;
   private static final long a = d.a(6499168470647148110L, 7570660943475295958L, MethodHandles.lookup().lookupClass()).a(53359451401168L);
   private static final Object[] b = new Object[24];
   private static final String[] c = new String[24];

   private _O/* $VF was: 7O*/() {
   }

   public static double _/* $VF was: 1*/(Object[] var0) {
      double var3 = (Double)var0[1];
      double var1 = (Double)var0[0];
      return var1 + var3 - (double)Constants.cd<"c",2472>() - (double)Constants.cd<"c",2473>();
   }

   public static void _/* $VF was: 0*/(Object[] var0) {
      double var3 = (Double)var0[1];
      double var5 = (Double)var0[2];
      3h var2 = (3h)var0[0];
      long var9 = (Long)var0[4];
      2l var1 = (2l)var0[5];
      var9 = a ^ var9;
      long var11 = (var9 ^ (long)Constants.cl<"c",43569>()) & (long)Constants.cl<"c",43570>();
      long var13 = (var9 ^ (long)Constants.cl<"c",43571>()) & (long)Constants.cl<"c",43572>();
      long var15 = (var9 ^ (long)Constants.cl<"c",43573>()) & (long)Constants.cl<"c",43574>();
      long var17 = (var9 ^ (long)Constants.cl<"c",43575>()) & (long)Constants.cl<"c",43576>();
      long var19 = (var9 ^ (long)Constants.cl<"c",43577>()) & (long)Constants.cl<"c",43578>();
      float var21 = (float)a<"Ó">(
         (double)Constants.cd<"c",2474>(),
         a<"Ó">((double)Constants.cd<"c",2475>(), (Double)var0[3], (long)Constants.cl<"c",43579>(), var9),
         (long)Constants.cl<"c",43580>(),
         var9
      );
      2l var10000 = a<"¤">((long)Constants.cl<"c",43581>(), var9);
      int var10002 = a<"j">(a<"Ó">(new Object[]{var17}, (long)Constants.cl<"c",43582>(), var9), new Object[]{var11}, (long)Constants.cl<"c",43583>(), var9);
      int var10003 = a<"j">(var1, new Object[]{var11}, (long)Constants.cl<"c",43584>(), var9);
      Object[] var10006 = new Object[]{null, null, null, var21};
      var10006[2] = var10003;
      var10006[1] = var10002;
      var10006[0] = var19;
      int var10001 = a<"Ó">(var10006, (long)Constants.cl<"c",43585>(), var9);
      Object[] var10004 = new Object[]{null, var15};
      var10004[0] = var10001;
      a<"j">(var10000, var10004, (long)Constants.cl<"c",43586>(), var9);
      2l var25 = a<"¤">((long)Constants.cl<"c",43587>(), var9);
      double var28 = var5 - (double)Constants.cd<"c",2476>();
      double var30 = var3 + (double)Constants.cd<"c",2477>();
      double var32 = var5 + (double)Constants.cd<"c",2478>();
      Object[] var10009 = new Object[]{null, null, null, null, null, null, (double)Constants.cd<"c",2479>()};
      var10009[5] = var32;
      var10009[4] = var13;
      var10009[3] = var30;
      var10009[2] = var28;
      var10009[1] = var3;
      var10009[0] = var25;
      a<"j">(var2, var10009, (long)Constants.cl<"c",43588>(), var9);
      double var22 = var3 + (double)Constants.cd<"c",2480>() + (float)Constants.cf<"c",808>() * var21;
      2l var26 = a<"¤">((long)Constants.cl<"c",43589>(), var9);
      double var27 = var22 - (double)Constants.cd<"c",2481>();
      double var29 = var5 - (double)Constants.cd<"c",2482>();
      double var31 = var22 + (double)Constants.cd<"c",2483>();
      double var33 = var5 + (double)Constants.cd<"c",2484>();
      var10009 = new Object[]{null, null, null, null, null, null, (double)Constants.cd<"c",2485>()};
      var10009[5] = var33;
      var10009[4] = var13;
      var10009[3] = var31;
      var10009[2] = var29;
      var10009[1] = var27;
      var10009[0] = var26;
      a<"j">(var2, var10009, (long)Constants.cl<"c",43590>(), var9);
   }

   public static boolean _/* $VF was: 6*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Double
      // 07: invokevirtual java/lang/Double.doubleValue ()D
      // 0a: dstore 3
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast java/lang/Double
      // 11: invokevirtual java/lang/Double.doubleValue ()D
      // 14: dstore 1
      // 15: dup
      // 16: bipush 4
      // 17: aaload
      // 18: checkcast java/lang/Long
      // 1b: invokevirtual java/lang/Long.longValue ()J
      // 1e: lstore 9
      // 20: dup
      // 21: bipush 3
      // 22: aaload
      // 23: checkcast java/lang/Double
      // 26: invokevirtual java/lang/Double.doubleValue ()D
      // 29: dstore 7
      // 2b: dup
      // 2c: bipush 2
      // 2d: aaload
      // 2e: checkcast java/lang/Double
      // 31: invokevirtual java/lang/Double.doubleValue ()D
      // 34: dstore 5
      // 36: pop
      // 37: getstatic dev/krypton/7O.a J
      // 3a: lload 9
      // 3c: lxor
      // 3d: lstore 9
      // 3f: invokestatic dev/krypton/1Z.5 ()I
      // 42: istore 11
      // 44: dload 1
      // 45: dload 5
      // 47: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2486 ]
      // 4a: iload 11
      // 4c: ifeq 81
      // 4f: dsub
      // 50: dcmpl
      // 51: iflt d7
      // 54: goto 5b
      // 57: invokestatic dev/krypton/7O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5a: athrow
      // 5b: dload 1
      // 5c: lload 9
      // 5e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43591 ]
      // 61: lcmp
      // 62: ifge 8e
      // 65: iload 11
      // 67: ifeq 8e
      // 6a: goto 71
      // 6d: invokestatic dev/krypton/7O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 70: athrow
      // 71: dload 5
      // 73: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2487 ]
      // 76: dadd
      // 77: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2488 ]
      // 7a: goto 81
      // 7d: invokestatic dev/krypton/7O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 80: athrow
      // 81: dadd
      // 82: dcmpg
      // 83: ifgt d7
      // 86: dload 3
      // 87: goto 8e
      // 8a: invokestatic dev/krypton/7O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 8d: athrow
      // 8e: dload 7
      // 90: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43592 ]
      // 93: lload 9
      // 95: lcmp
      // 96: iflt c3
      // 99: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2489 ]
      // 9c: iload 11
      // 9e: ifeq c2
      // a1: dsub
      // a2: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2490 ]
      // a5: dsub
      // a6: dcmpl
      // a7: iflt d7
      // aa: goto b1
      // ad: invokestatic dev/krypton/7O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // b0: athrow
      // b1: dload 3
      // b2: dload 7
      // b4: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2491 ]
      // b7: dadd
      // b8: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2492 ]
      // bb: goto c2
      // be: invokestatic dev/krypton/7O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // c1: athrow
      // c2: dadd
      // c3: dcmpg
      // c4: iload 11
      // c6: ifeq d4
      // c9: ifgt d7
      // cc: goto d3
      // cf: invokestatic dev/krypton/7O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // d2: athrow
      // d3: bipush 1
      // d4: goto d8
      // d7: bipush 0
      // d8: ireturn
   }

   static {
      long var11 = a ^ 63926180694268L;
      long var10001 = (var11 ^ 144522533532471238L) & -174273692514308612L;
      int var13 = (int)(((var11 ^ 144522533532471238L) & -174273692514308612L) >>> 48);
      int var14 = (int)(((var11 ^ 144522533532471238L) & -174273692514308612L) << 16 >>> 48);
      int var15 = (int)(var10001 << 32 >>> 32);
      long var16 = (var11 ^ 2893716291249546561L) & -7578883089994614790L;
      a();
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)(var11 << var2 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var0 = new long[6];
      int var4 = 0;
      String var5 = "V\u0093ª±à²\u001b\u009dE³HÌá\u009bC\u008dÄÍGp_\u0092Yq<\f\u0016\u0097\u0081\u0093\u0012\u001c";
      int var6 = "V\u0093ª±à²\u001b\u009dE³HÌá\u009bC\u008dÄÍGp_\u0092Yq<\f\u0016\u0097\u0081\u0093\u0012\u001c".length();
      byte var3 = 0;

      label23:
      while (true) {
         byte var20 = var3;
         var3 += 8;
         byte[] var7 = var5.substring(var20, var3).getBytes("ISO-8859-1");
         long[] var19 = var0;
         int var21 = var4++;
         long var23 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var25 = -1;

         while (true) {
            long var8 = var23;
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
            long var27 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var25) {
               case 0:
                  var19[var21] = var27;
                  if (var3 >= var6) {
                     1 = (int)var0[1];
                     7 = (int)var0[0];
                     6 = (int)var0[4];
                     9 = new 2l((int)var0[5], (int)var0[2], var16, (int)var0[3]);
                     5 = new 2l((short)var13, (char)var14, var15);
                     return;
                  }
                  break;
               default:
                  var19[var21] = var27;
                  if (var3 < var6) {
                     continue label23;
                  }

                  var5 = "S¤ä\u007fJÚo\u0081ñk/qÓ6Tö";
                  var6 = "S¤ä\u007fJÚo\u0081ñk/qÓ6Tö".length();
                  var3 = 0;
            }

            byte var22 = var3;
            var3 += 8;
            var7 = var5.substring(var22, var3).getBytes("ISO-8859-1");
            var19 = var0;
            var21 = var4++;
            var23 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var25 = 0;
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
               case 0 -> 49;
               case 1 -> 21;
               case 2 -> 8;
               case 3 -> 50;
               case 4 -> 24;
               case 5 -> 58;
               case 6 -> 4;
               case 7 -> 2;
               case 8 -> 63;
               case 9 -> 52;
               case 10 -> 19;
               case 11 -> 32;
               case 12 -> 53;
               case 13 -> 11;
               case 14 -> 16;
               case 15 -> 47;
               case 16 -> 42;
               case 17 -> 12;
               case 18 -> 7;
               case 19 -> 23;
               case 20 -> 30;
               case 21 -> 55;
               case 22 -> 0;
               case 23 -> 57;
               case 24 -> 54;
               case 25 -> 46;
               case 26 -> 33;
               case 27 -> 34;
               case 28 -> 6;
               case 29 -> 36;
               case 30 -> 56;
               case 31 -> 27;
               case 32 -> 20;
               case 33 -> 31;
               case 34 -> 18;
               case 35 -> 25;
               case 36 -> 41;
               case 37 -> 13;
               case 38 -> 38;
               case 39 -> 45;
               case 40 -> 1;
               case 41 -> 10;
               case 42 -> 59;
               case 43 -> 3;
               case 44 -> 39;
               case 45 -> 51;
               case 46 -> 40;
               case 47 -> 43;
               case 48 -> 5;
               case 49 -> 48;
               case 50 -> 15;
               case 51 -> 22;
               case 52 -> 17;
               case 53 -> 35;
               case 54 -> 62;
               case 55 -> 9;
               case 56 -> 44;
               case 57 -> 26;
               case 58 -> 29;
               case 59 -> 14;
               case 60 -> 37;
               case 61 -> 61;
               case 62 -> 60;
               default -> 28;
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
      b[0] = (String)Constants.cs<"c",26431>();
      var10000[1] = (String)Constants.cs<"c",26432>();
      var10000[2] = void.class;
      c[2] = (String)Constants.cs<"c",26433>();
      var10000[3] = (String)Constants.cs<"c",26434>();
      var10000[4] = (String)Constants.cs<"c",26435>();
      var10000[5] = int.class;
      c[5] = (String)Constants.cs<"c",26436>();
      var10000[6] = (String)Constants.cs<"c",26437>();
      var10000[7] = double.class;
      c[7] = (String)Constants.cs<"c",26438>();
      var10000[8] = (String)Constants.cs<"c",26439>();
      var10000[9] = (String)Constants.cs<"c",26440>();
      var10000[10] = (String)Constants.cs<"c",26441>();
      var10000[11] = (String)Constants.cs<"c",26442>();
      var10000[12] = (String)Constants.cs<"c",26443>();
      var10000[13] = (String)Constants.cs<"c",26444>();
      var10000[14] = (String)Constants.cs<"c",26445>();
      var10000[15] = (String)Constants.cs<"c",26446>();
      var10000[16] = (String)Constants.cs<"c",26447>();
      var10000[17] = (String)Constants.cs<"c",26448>();
      var10000[18] = (String)Constants.cs<"c",26449>();
      var10000[19] = (String)Constants.cs<"c",26450>();
      var10000[20] = (String)Constants.cs<"c",26451>();
      var10000[21] = (String)Constants.cs<"c",26452>();
      var10000[22] = (String)Constants.cs<"c",26453>();
      var10000[23] = (String)Constants.cs<"c",26454>();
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

            if (var12.getName().equals((String)Constants.cs<"c",26455>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",26456>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",43593>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",26457>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",43594>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",26458>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",26459>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",26460>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",43595>(), 0L);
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
         if (var8 != 'A' && var8 != 238 && var8 != 164 && var8 != 'M') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'j') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 211) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'A') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 238) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 164) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",26461>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",26462>()))
            .append((String)Constants.cs<"c",26463>())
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
            (String)Constants.cs<"c",26464>() + (String)Constants.cs<"c",26465>() + var1 + (String)Constants.cs<"c",26466>() + var2.toString(), var5
         );
      }
   }
}
