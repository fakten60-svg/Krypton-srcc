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
import net.minecraft.class_1309;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

public class 6d extends 5u {
   private static 6d 4;
   private 4X 1;
   private static final long b = dev.krypton.d.a(-3831001369486472966L, 2274849396808475446L, MethodHandles.lookup().lookupClass()).a(206160758425950L);
   private static final long[] c;
   private static final Integer[] d;
   private static final Map e = new HashMap(13);
   private static final Object[] i = new Object[29];
   private static final String[] j = new String[29];

   public _d/* $VF was: 6d*/(long var1) {
      var1 = b ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",37997>()) & (long)Constants.cl<"c",37998>();
      super(var3);
   }

   public static 6d _/* $VF was: 8*/(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = b ^ var1;
      return c<"p">((long)Constants.cl<"c",37999>(), var1);
   }

   @Override
   public native void _/* $VF was: 0*/(Object[] var1);

   public int _/* $VF was: 8*/(Object[] var1) {
      long var3 = (Long)var1[0];
      int var2 = (Integer)var1[1];
      long var5 = (var3 << 8 | (long)var2 << 56 >>> 56) ^ b;
      long var7 = (var5 ^ (long)Constants.cl<"c",38000>()) & (long)Constants.cl<"c",38001>();
      return a<"v">((int)Constants.ci<"c",4514>(), (long)Constants.cl<"c",38002>() ^ var5)
         - c<"Ä">(c<"è">(this, (long)Constants.cl<"c",38003>(), var5), new Object[]{var7}, (long)Constants.cl<"c",38004>(), var5);
   }

   public static void _/* $VF was: 2*/(class_1309 param0, CallbackInfoReturnable param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/6d.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38005 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38006 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38007 ]
      // 011: land
      // 012: lstore 4
      // 014: dup2
      // 015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38008 ]
      // 018: lxor
      // 019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38009 ]
      // 01c: land
      // 01d: dup2
      // 01e: bipush 8
      // 020: lushr
      // 021: lstore 6
      // 023: dup2
      // 024: bipush 56
      // 026: lshl
      // 027: bipush 56
      // 029: lushr
      // 02a: l2i
      // 02b: istore 8
      // 02d: pop2
      // 02e: dup2
      // 02f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38010 ]
      // 032: lxor
      // 033: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38011 ]
      // 036: land
      // 037: lstore 9
      // 039: pop2
      // 03a: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 03d: astore 11
      // 03f: aload 0
      // 040: aload 11
      // 042: ifnonnull 05a
      // 045: instanceof net/minecraft/class_1657
      // 048: ifeq 064
      // 04b: goto 052
      // 04e: invokestatic dev/krypton/6d.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 051: athrow
      // 052: aload 0
      // 053: goto 05a
      // 056: invokestatic dev/krypton/6d.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 059: athrow
      // 05a: checkcast net/minecraft/class_1657
      // 05d: astore 12
      // 05f: aload 11
      // 061: ifnull 069
      // 064: return
      // 065: invokestatic dev/krypton/6d.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 068: athrow
      // 069: aload 12
      // 06b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38012 ]
      // 06e: lload 2
      // 06f: invokedynamic Ä (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6d.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: ifne 07c
      // 077: return
      // 078: invokestatic dev/krypton/6d.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 07b: athrow
      // 07c: lload 9
      // 07e: bipush 1
      // 07f: anewarray 100
      // 082: dup_x2
      // 083: dup_x2
      // 084: pop
      // 085: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 088: bipush 0
      // 089: swap
      // 08a: aastore
      // 08b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38013 ]
      // 08e: lload 2
      // 08f: invokedynamic x (Ljava/lang/Object;JJ)Ldev/krypton/6d; bsm=dev/krypton/6d.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: astore 13
      // 096: aload 13
      // 098: aload 11
      // 09a: ifnonnull 0a9
      // 09d: ifnull 0c4
      // 0a0: goto 0a7
      // 0a3: invokestatic dev/krypton/6d.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a6: athrow
      // 0a7: aload 13
      // 0a9: lload 4
      // 0ab: bipush 1
      // 0ac: anewarray 100
      // 0af: dup_x2
      // 0b0: dup_x2
      // 0b1: pop
      // 0b2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b5: bipush 0
      // 0b6: swap
      // 0b7: aastore
      // 0b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38014 ]
      // 0bb: lload 2
      // 0bc: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6d.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: ifne 0c9
      // 0c4: return
      // 0c5: invokestatic dev/krypton/6d.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c8: athrow
      // 0c9: aload 1
      // 0ca: aload 13
      // 0cc: lload 6
      // 0ce: iload 8
      // 0d0: i2b
      // 0d1: bipush 2
      // 0d2: anewarray 100
      // 0d5: dup_x1
      // 0d6: swap
      // 0d7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0da: bipush 1
      // 0db: swap
      // 0dc: aastore
      // 0dd: dup_x2
      // 0de: dup_x2
      // 0df: pop
      // 0e0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e3: bipush 0
      // 0e4: swap
      // 0e5: aastore
      // 0e6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38015 ]
      // 0e9: lload 2
      // 0ea: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/6d.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38016 ]
      // 0f2: lload 2
      // 0f3: invokedynamic x (IJJ)Ljava/lang/Integer; bsm=dev/krypton/6d.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38017 ]
      // 0fb: lload 2
      // 0fc: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6d.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: return
   }

   static {
      a.b804821ee8d998c32.a.init(6d.class, 124);
      b();
      long var0 = b ^ 13492866366013L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[3];
      int var5 = 0;
      String var6 = "\u0000\u0095ù*\u0091wLÄ.\u0092#Àk\u00admD²Ýþ\u0080TÅÕ-";
      int var7 = "\u0000\u0095ù*\u0091wLÄ.\u0092#Àk\u00admD²Ýþ\u0080TÅÕ-".length();
      byte var4 = 0;

      do {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         var10001 = var5++;
         long var10 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
         byte[] var12 = var2.doFinal(
            new byte[]{
               (byte)(var10 >>> 56),
               (byte)(var10 >>> 48),
               (byte)(var10 >>> 40),
               (byte)(var10 >>> 32),
               (byte)(var10 >>> 24),
               (byte)(var10 >>> 16),
               (byte)(var10 >>> 8),
               (byte)var10
            }
         );
         long var10004 = (var12[0] & 255L) << 56
            | (var12[1] & 255L) << 48
            | (var12[2] & 255L) << 40
            | (var12[3] & 255L) << 32
            | (var12[4] & 255L) << 24
            | (var12[5] & 255L) << 16
            | (var12[6] & 255L) << 8
            | var12[7] & 255L;
         byte var14 = -1;
         var8[var10001] = var10004;
      } while (var4 < var7);

      c = var8;
      d = new Integer[3];
   }

   private static 2Q a(2Q var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",38018>()) ^ (int)Constants.ci<"c",4515>();
      if (d[var3] == null) {
         byte[] var4 = new byte[]{
            (byte)(var1 >>> 56),
            (byte)(var1 >>> 48),
            (byte)(var1 >>> 40),
            (byte)(var1 >>> 32),
            (byte)(var1 >>> 24),
            (byte)(var1 >>> 16),
            (byte)(var1 >>> 8),
            (byte)var1
         };
         long var5 = c[var3];
         byte[] var7 = new byte[]{
            (byte)(var5 >>> 56),
            (byte)(var5 >>> 48),
            (byte)(var5 >>> 40),
            (byte)(var5 >>> 32),
            (byte)(var5 >>> 24),
            (byte)(var5 >>> 16),
            (byte)(var5 >>> 8),
            (byte)var5
         };
         Long var8 = Thread.currentThread().threadId();
         Object[] var9 = (Object[])e.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",22644>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",22645>()),
                  new IvParameterSpec(new byte[8])
               };
               e.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException((String)Constants.cs<"c",22646>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",4516>()) << 24
            | (var10[5] & (int)Constants.ci<"c",4517>()) << 16
            | (var10[6] & (int)Constants.ci<"c",4518>()) << 8
            | var10[7] & (int)Constants.ci<"c",4519>();
         d[var3] = var15;
      }

      return d[var3];
   }

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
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
            (String)Constants.cs<"c",22647>() + (String)Constants.cs<"c",22648>() + var1 + (String)Constants.cs<"c",22649>() + var2.toString(), var5
         );
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (j[var4] != null) {
         return var4;
      } else {
         Object var5 = i[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 28;
               case 1 -> 1;
               case 2 -> 18;
               case 3 -> 37;
               case 4 -> 52;
               case 5 -> 54;
               case 6 -> 4;
               case 7 -> 51;
               case 8 -> 47;
               case 9 -> 24;
               case 10 -> 10;
               case 11 -> 58;
               case 12 -> 38;
               case 13 -> 40;
               case 14 -> 35;
               case 15 -> 36;
               case 16 -> 7;
               case 17 -> 15;
               case 18 -> 17;
               case 19 -> 56;
               case 20 -> 21;
               case 21 -> 50;
               case 22 -> 6;
               case 23 -> 11;
               case 24 -> 3;
               case 25 -> 12;
               case 26 -> 13;
               case 27 -> 25;
               case 28 -> 46;
               case 29 -> 39;
               case 30 -> 43;
               case 31 -> 57;
               case 32 -> 2;
               case 33 -> 53;
               case 34 -> 41;
               case 35 -> 55;
               case 36 -> 16;
               case 37 -> 19;
               case 38 -> 44;
               case 39 -> 22;
               case 40 -> 48;
               case 41 -> 49;
               case 42 -> 5;
               case 43 -> 20;
               case 44 -> 27;
               case 45 -> 29;
               case 46 -> 45;
               case 47 -> 8;
               case 48 -> 26;
               case 49 -> 31;
               case 50 -> 33;
               case 51 -> 23;
               case 52 -> 14;
               case 53 -> 59;
               case 54 -> 9;
               case 55 -> 42;
               case 56 -> 61;
               case 57 -> 62;
               case 58 -> 0;
               case 59 -> 60;
               case 60 -> 30;
               case 61 -> 63;
               case 62 -> 32;
               default -> 34;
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

            j[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      Object[] var10000 = i;
      i[0] = (String)Constants.cs<"c",22650>();
      var10000[1] = (String)Constants.cs<"c",22651>();
      var10000[2] = void.class;
      j[2] = (String)Constants.cs<"c",22652>();
      var10000[3] = (String)Constants.cs<"c",22653>();
      var10000[4] = boolean.class;
      j[4] = (String)Constants.cs<"c",22654>();
      var10000[5] = (String)Constants.cs<"c",22655>();
      var10000[6] = int.class;
      j[6] = (String)Constants.cs<"c",22656>();
      var10000[7] = (String)Constants.cs<"c",22657>();
      var10000[8] = (String)Constants.cs<"c",22658>();
      var10000[9] = (String)Constants.cs<"c",22659>();
      var10000[10] = (String)Constants.cs<"c",22660>();
      var10000[11] = (String)Constants.cs<"c",22661>();
      var10000[12] = (String)Constants.cs<"c",22662>();
      var10000[13] = (String)Constants.cs<"c",22663>();
      var10000[14] = (String)Constants.cs<"c",22664>();
      var10000[15] = (String)Constants.cs<"c",22665>();
      var10000[16] = (String)Constants.cs<"c",22666>();
      var10000[17] = (String)Constants.cs<"c",22667>();
      var10000[18] = (String)Constants.cs<"c",22668>();
      var10000[19] = (String)Constants.cs<"c",22669>();
      var10000[20] = (String)Constants.cs<"c",22670>();
      var10000[21] = (String)Constants.cs<"c",22671>();
      var10000[22] = (String)Constants.cs<"c",22672>();
      var10000[23] = (String)Constants.cs<"c",22673>();
      var10000[24] = (String)Constants.cs<"c",22674>();
      var10000[25] = (String)Constants.cs<"c",22675>();
      var10000[26] = (String)Constants.cs<"c",22676>();
      var10000[27] = (String)Constants.cs<"c",22677>();
      var10000[28] = (String)Constants.cs<"c",22678>();
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4]);
            i[var4] = var5;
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = j[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               i[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     i[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",22679>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",22680>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",38019>(), 0L);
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = j[var4];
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
               i[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",22681>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",38020>(), 0L);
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
                     i[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",22682>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",22683>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",22684>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",38021>(), 0L);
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
         if (var8 != 232 && var8 != 'W' && var8 != 'p' && var8 != (int)Constants.ci<"c",4520>()) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 196) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'x') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 232) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'W') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'p') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",22685>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",22686>()))
            .append((String)Constants.cs<"c",22687>())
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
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
            (String)Constants.cs<"c",22688>() + (String)Constants.cs<"c",22689>() + var1 + (String)Constants.cs<"c",22690>() + var2.toString(), var5
         );
      }
   }
}
