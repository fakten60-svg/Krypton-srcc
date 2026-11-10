package dev.krypton;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public enum 4v {
   public static final 4v 6;
   public static final 4v 2;
   public static final 4v 9;
   private static final 4v[] 7;
   private static String 1;
   private static final long a = dev.krypton.d.a(5150893798235036076L, 1317515298362419304L, MethodHandles.lookup().lookupClass()).a(257363151088524L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[19];
   private static final String[] f = new String[19];

   public static 4v _/* $VF was: 6*/(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/4v.a J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21568 ]
      // 006: lxor
      // 007: lstore 1
      // 008: invokestatic dev/krypton/4v.1 ()Ljava/lang/String;
      // 00b: astore 3
      // 00c: aload 0
      // 00d: aload 3
      // 00e: ifnonnull 03c
      // 011: ifnonnull 029
      // 014: goto 01b
      // 017: invokestatic dev/krypton/4v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 01a: athrow
      // 01b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21569 ]
      // 01e: lload 1
      // 01f: invokedynamic b (JJ)Ldev/krypton/4v; bsm=dev/krypton/4v.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: areturn
      // 025: invokestatic dev/krypton/4v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 028: athrow
      // 029: aload 0
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21570 ]
      // 02d: lload 1
      // 02e: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/4v.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21571 ]
      // 036: lload 1
      // 037: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/4v.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: astore 4
      // 03e: bipush -1
      // 03f: istore 5
      // 041: aload 4
      // 043: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21572 ]
      // 046: lload 1
      // 047: invokedynamic r (Ljava/lang/Object;JJ)I bsm=dev/krypton/4v.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: aload 3
      // 04d: ifnonnull 0d4
      // 050: lookupswitch 130 2 -1716897790 32 -1560189025 83
      // 06c: invokestatic dev/krypton/4v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 06f: athrow
      // 070: aload 4
      // 072: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2411 ]
      // 074: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21573 ]
      // 077: lload 1
      // 078: lxor
      // 079: invokedynamic i (IJ)Ljava/lang/String; bsm=dev/krypton/4v.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21574 ]
      // 081: lload 1
      // 082: invokedynamic r (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/4v.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: aload 3
      // 088: ifnonnull 0d4
      // 08b: goto 092
      // 08e: invokestatic dev/krypton/4v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 091: athrow
      // 092: ifeq 0d2
      // 095: goto 09c
      // 098: invokestatic dev/krypton/4v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 09b: athrow
      // 09c: bipush 0
      // 09d: istore 5
      // 09f: aload 3
      // 0a0: ifnull 0d2
      // 0a3: aload 4
      // 0a5: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2412 ]
      // 0a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21575 ]
      // 0aa: lload 1
      // 0ab: lxor
      // 0ac: invokedynamic i (IJ)Ljava/lang/String; bsm=dev/krypton/4v.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21576 ]
      // 0b4: lload 1
      // 0b5: invokedynamic r (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/4v.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: aload 3
      // 0bb: ifnonnull 0d4
      // 0be: goto 0c5
      // 0c1: invokestatic dev/krypton/4v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c4: athrow
      // 0c5: ifeq 0d2
      // 0c8: goto 0cf
      // 0cb: invokestatic dev/krypton/4v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ce: athrow
      // 0cf: bipush 1
      // 0d0: istore 5
      // 0d2: iload 5
      // 0d4: lookupswitch 52 2 0 28 1 42
      // 0f0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21577 ]
      // 0f3: lload 1
      // 0f4: invokedynamic b (JJ)Ldev/krypton/4v; bsm=dev/krypton/4v.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: areturn
      // 0fa: invokestatic dev/krypton/4v.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0fd: athrow
      // 0fe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21578 ]
      // 101: lload 1
      // 102: invokedynamic b (JJ)Ldev/krypton/4v; bsm=dev/krypton/4v.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: areturn
      // 108: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21579 ]
      // 10b: lload 1
      // 10c: invokedynamic b (JJ)Ldev/krypton/4v; bsm=dev/krypton/4v.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: areturn
   }

   private static 4v[] _/* $VF was: 0*/() {
      long var0 = a ^ (long)Constants.cl<"c",21580>();
      return new 4v[]{
         b<"b">((long)Constants.cl<"c",21581>(), var0), b<"b">((long)Constants.cl<"c",21582>(), var0), b<"b">((long)Constants.cl<"c",21583>(), var0)
      };
   }

   static {
      long var9 = a ^ 98899540896458L;
      a();
      8(null);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[5];
      int var5 = 0;
      String var4 = "\u00152&\u0091lJY#\u0015¢\u0011ö\u009bMnÊ òH?\u0092ÿ\u0019\u008c\u001e(¸Fu\u008c\u000f\u009e)\u008a)üY?0P¯ÿ,Ð±{ø\u0093\u0099 çñ\u0090\u008fÖnÇ\u0090G8ÙW+\u0007\u0095È\u0010à\u008cáP\u001cßÙ\u0089væ\u0006VV\r®";
      int var6 = "\u00152&\u0091lJY#\u0015¢\u0011ö\u009bMnÊ òH?\u0092ÿ\u0019\u008c\u001e(¸Fu\u008c\u000f\u009e)\u008a)üY?0P¯ÿ,Ð±{ø\u0093\u0099 çñ\u0090\u008fÖnÇ\u0090G8ÙW+\u0007\u0095È\u0010à\u008cáP\u001cßÙ\u0089væ\u0006VV\r®"
         .length();
      char var3 = 16;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var4.substring(++var12, var12 + var3);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var8).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var19;
                  if ((var12 += var3) >= var6) {
                     b = var7;
                     c = new String[5];
                     6 = new 4v();
                     2 = new 4v();
                     9 = new 4v();
                     7 = b<"E">(4567568547126902581L, var9);
                     return;
                  }

                  var3 = var4.charAt(var12);
                  break;
               default:
                  var7[var5++] = var19;
                  if ((var12 += var3) < var6) {
                     var3 = var4.charAt(var12);
                     continue label27;
                  }

                  var4 = "ÚÎ\u0091\u0000Ýc!\u0002^Që¤m·øÉ\u009cU\u0085\u0098\u0091\u009ebü¬Ë8u\u0015MH7 \büÄ\u008eW¬\u0089»Û{¢îZÍ<\u0089\u001e¤\u0095ò:\u0012Èôÿwè>W;úG";
                  var6 = "ÚÎ\u0091\u0000Ýc!\u0002^Që¤m·øÉ\u009cU\u0085\u0098\u0091\u009ebü¬Ë8u\u0015MH7 \büÄ\u008eW¬\u0089»Û{¢îZÍ<\u0089\u001e¤\u0095ò:\u0012Èôÿwè>W;úG"
                     .length();
                  var3 = ' ';
                  var12 = -1;
            }

            var13 = var4.substring(++var12, var12 + var3);
            var10001 = 0;
         }
      }
   }

   public static void _/* $VF was: 8*/(String var0) {
      1 = var0;
   }

   public static String _/* $VF was: 1*/() {
      return 1;
   }

   private static 2Q a(2Q var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = (int)Constants.ci<"c",2413>() & var0[var4]) < 192) {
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & (long)Constants.cl<"c",21584>()) ^ (int)Constants.ci<"c",2414>();
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])d.get(var3);
            if (var4 == null) {
               var4 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",12431>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",12432>()),
                  new IvParameterSpec(new byte[8])
               };
               d.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException((String)Constants.cs<"c",12433>(), var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = b[var5].getBytes((String)Constants.cs<"c",12434>());
         c[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return c[var5];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException(
            (String)Constants.cs<"c",12435>() + (String)Constants.cs<"c",12436>() + var1 + (String)Constants.cs<"c",12437>() + var2.toString(), var5
         );
      }
   }

   private static int a(long var0, long var2) {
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
               case 0 -> 29;
               case 1 -> 34;
               case 2 -> 6;
               case 3 -> 30;
               case 4 -> 3;
               case 5 -> 55;
               case 6 -> 35;
               case 7 -> 58;
               case 8 -> 15;
               case 9 -> 43;
               case 10 -> 11;
               case 11 -> 54;
               case 12 -> 10;
               case 13 -> 33;
               case 14 -> 36;
               case 15 -> 63;
               case 16 -> 39;
               case 17 -> 40;
               case 18 -> 57;
               case 19 -> 41;
               case 20 -> 44;
               case 21 -> 12;
               case 22 -> 38;
               case 23 -> 8;
               case 24 -> 0;
               case 25 -> 5;
               case 26 -> 31;
               case 27 -> 22;
               case 28 -> 20;
               case 29 -> 53;
               case 30 -> 24;
               case 31 -> 13;
               case 32 -> 23;
               case 33 -> 61;
               case 34 -> 2;
               case 35 -> 60;
               case 36 -> 46;
               case 37 -> 42;
               case 38 -> 47;
               case 39 -> 48;
               case 40 -> 59;
               case 41 -> 37;
               case 42 -> 25;
               case 43 -> 27;
               case 44 -> 32;
               case 45 -> 18;
               case 46 -> 50;
               case 47 -> 19;
               case 48 -> 62;
               case 49 -> 1;
               case 50 -> 4;
               case 51 -> 28;
               case 52 -> 9;
               case 53 -> 51;
               case 54 -> 49;
               case 55 -> 52;
               case 56 -> 26;
               case 57 -> 17;
               case 58 -> 21;
               case 59 -> 16;
               case 60 -> 7;
               case 61 -> 45;
               case 62 -> 14;
               default -> 56;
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

   private static void a() {
      Object[] var10000 = e;
      e[0] = (String)Constants.cs<"c",12438>();
      var10000[1] = (String)Constants.cs<"c",12439>();
      var10000[2] = (String)Constants.cs<"c",12440>();
      var10000[3] = (String)Constants.cs<"c",12441>();
      var10000[4] = boolean.class;
      f[4] = (String)Constants.cs<"c",12442>();
      var10000[5] = int.class;
      f[5] = (String)Constants.cs<"c",12443>();
      var10000[6] = (String)Constants.cs<"c",12444>();
      var10000[7] = (String)Constants.cs<"c",12445>();
      var10000[8] = (String)Constants.cs<"c",12446>();
      var10000[9] = (String)Constants.cs<"c",12447>();
      var10000[10] = (String)Constants.cs<"c",12448>();
      var10000[11] = (String)Constants.cs<"c",12449>();
      var10000[12] = (String)Constants.cs<"c",12450>();
      var10000[13] = (String)Constants.cs<"c",12451>();
      var10000[14] = (String)Constants.cs<"c",12452>();
      var10000[15] = (String)Constants.cs<"c",12453>();
      var10000[16] = (String)Constants.cs<"c",12454>();
      var10000[17] = (String)Constants.cs<"c",12455>();
      var10000[18] = (String)Constants.cs<"c",12456>();
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = f[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               e[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     e[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",12457>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",12458>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",21585>(), 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = f[var4];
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
               e[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",12459>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",21586>(), 0L);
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
                     e[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",12460>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",12461>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",12462>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",21587>(), 0L);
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
         if (var8 != 229 && var8 != 230 && var8 != 'b' && var8 != 199) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'r') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'E') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 229) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 230) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'b') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",12463>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",12464>()))
            .append((String)Constants.cs<"c",12465>())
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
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
            (String)Constants.cs<"c",12466>() + (String)Constants.cs<"c",12467>() + var1 + (String)Constants.cs<"c",12468>() + var2.toString(), var5
         );
      }
   }
}
