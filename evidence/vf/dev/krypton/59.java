package dev.krypton;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1297;
import net.minecraft.class_638;

public class 59 extends 5u {
   private static final long b = dev.krypton.d.a(6647715104328037034L, 8663571502568346174L, MethodHandles.lookup().lookupClass()).a(172077962074104L);
   private static final long c;
   private static final Object[] d = new Object[44];
   private static final String[] e = new String[44];

   public _9/* $VF was: 59*/(int var1, int var2) {
      long var3 = ((long)var1 << 32 | (long)var2 << 32 >>> 32) ^ b;
      long var5 = (var3 ^ (long)Constants.cl<"c",22329>()) & (long)Constants.cl<"c",22330>();
      super(var5);
   }

   @Override
   public native void _/* $VF was: 0*/(Object[] var1);

   @Override
   public native void _/* $VF was: 4*/();

   @3T
   public void _/* $VF was: 7*/(2g var1) {
      long var2 = b ^ (long)Constants.cl<"c",22331>();
      long var4 = (var2 ^ (long)Constants.cl<"c",22332>()) & (long)Constants.cl<"c",22333>();

      try {
         if (a<"Õ">(
            this,
            new Object[]{var4, a<"Õ">(a<"Z">(var1, (long)Constants.cl<"c",22334>(), var2), (long)Constants.cl<"c",22335>(), var2)},
            (long)Constants.cl<"c",22336>(),
            var2
         )) {
            a<"Õ">(var1, (long)Constants.cl<"c",22337>(), var2);
         }
      } catch (2Q var6) {
         throw a(var6);
      }
   }

   private void _Z/* $VF was: 5Z*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      long var4 = (var2 ^ (long)Constants.cl<"c",22338>()) & (long)Constants.cl<"c",22339>();
      long var6 = (var2 ^ (long)Constants.cl<"c",22340>()) & (long)Constants.cl<"c",22341>();
      class_638 var8 = a<"Z">(a<"Z">(this, (long)Constants.cl<"c",22342>(), var2), (long)Constants.cl<"c",22343>(), var2);

      try {
         if (var8 == null) {
            return;
         }
      } catch (2Q var10) {
         throw a(var10);
      }

      ArrayList var9 = new ArrayList();
      a<"Õ">(a<"Õ">(var8, (long)Constants.cl<"c",22344>(), var2), this::0, (long)Constants.cl<"c",22345>(), var2);
      a<"Õ">(var9, 59::4, (long)Constants.cl<"c",22346>(), var2);
   }

   private boolean _/* $VF was: 9*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast net/minecraft/class_1299
      // 11: astore 4
      // 13: pop
      // 14: getstatic dev/krypton/59.b J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: invokestatic dev/krypton/0U.0 ()[Ljava/lang/String;
      // 1d: astore 5
      // 1f: aload 4
      // 21: aload 5
      // 23: ifnonnull 32
      // 26: ifnull 81
      // 29: goto 30
      // 2c: invokestatic dev/krypton/59.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2f: athrow
      // 30: aload 4
      // 32: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22347 ]
      // 35: lload 2
      // 36: invokedynamic ì (JJ)Lnet/minecraft/class_1299; bsm=dev/krypton/59.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22348 ]
      // 3e: lload 2
      // 3f: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/59.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: aload 5
      // 46: ifnonnull 7e
      // 49: ifne 7d
      // 4c: goto 53
      // 4f: invokestatic dev/krypton/59.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 52: athrow
      // 53: aload 4
      // 55: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22349 ]
      // 58: lload 2
      // 59: invokedynamic ì (JJ)Lnet/minecraft/class_1299; bsm=dev/krypton/59.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22350 ]
      // 61: lload 2
      // 62: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/59.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: aload 5
      // 69: ifnonnull 7e
      // 6c: goto 73
      // 6f: invokestatic dev/krypton/59.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 72: athrow
      // 73: ifeq 81
      // 76: goto 7d
      // 79: invokestatic dev/krypton/59.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7c: athrow
      // 7d: bipush 1
      // 7e: goto 82
      // 81: bipush 0
      // 82: ireturn
   }

   private static void _/* $VF was: 4*/(long param0, class_1297 param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/59.b J
      // 03: lload 0
      // 04: lxor
      // 05: lstore 0
      // 06: invokestatic dev/krypton/0U.0 ()[Ljava/lang/String;
      // 09: astore 3
      // 0a: aload 2
      // 0b: aload 3
      // 0c: ifnonnull 2a
      // 0f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22351 ]
      // 12: lload 0
      // 13: invokedynamic Õ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/59.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18: ifne 3c
      // 1b: goto 22
      // 1e: invokestatic dev/krypton/59.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 21: athrow
      // 22: aload 2
      // 23: goto 2a
      // 26: invokestatic dev/krypton/59.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 29: athrow
      // 2a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22352 ]
      // 2d: lload 0
      // 2e: invokedynamic ì (JJ)Lnet/minecraft/class_1297$class_5529; bsm=dev/krypton/59.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22353 ]
      // 36: lload 0
      // 37: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/59.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: return
   }

   private void _/* $VF was: 0*/(List param1, long param2, class_1297 param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/59.b J
      // 03: lload 2
      // 04: lxor
      // 05: lstore 2
      // 06: lload 2
      // 07: dup2
      // 08: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22354 ]
      // 0b: lxor
      // 0c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22355 ]
      // 0f: land
      // 10: lstore 5
      // 12: pop2
      // 13: invokestatic dev/krypton/0U.0 ()[Ljava/lang/String;
      // 16: astore 7
      // 18: aload 4
      // 1a: ifnull 72
      // 1d: aload 0
      // 1e: aload 4
      // 20: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22356 ]
      // 23: lload 2
      // 24: invokedynamic Õ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1299; bsm=dev/krypton/59.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: lload 5
      // 2b: dup2_x1
      // 2c: pop2
      // 2d: bipush 2
      // 2e: anewarray 68
      // 31: dup_x1
      // 32: swap
      // 33: bipush 1
      // 34: swap
      // 35: aastore
      // 36: dup_x2
      // 37: dup_x2
      // 38: pop
      // 39: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3c: bipush 0
      // 3d: swap
      // 3e: aastore
      // 3f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22357 ]
      // 42: lload 2
      // 43: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/59.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: aload 7
      // 4a: ifnonnull 71
      // 4d: goto 54
      // 50: invokestatic dev/krypton/59.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 53: athrow
      // 54: ifeq 72
      // 57: goto 5e
      // 5a: invokestatic dev/krypton/59.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5d: athrow
      // 5e: aload 1
      // 5f: aload 4
      // 61: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22358 ]
      // 64: lload 2
      // 65: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/59.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: goto 71
      // 6d: invokestatic dev/krypton/59.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 70: athrow
      // 71: pop
      // 72: return
   }

   static {
      a.b804821ee8d998c32.a.init(59.class, 215);
      b();
      long var0 = b ^ 69057551238132L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 6213885372930435090L;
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
               case 0 -> 49;
               case 1 -> 0;
               case 2 -> 28;
               case 3 -> 56;
               case 4 -> 33;
               case 5 -> 52;
               case 6 -> 30;
               case 7 -> 48;
               case 8 -> 29;
               case 9 -> 59;
               case 10 -> 9;
               case 11 -> 16;
               case 12 -> 51;
               case 13 -> 41;
               case 14 -> 55;
               case 15 -> 22;
               case 16 -> 17;
               case 17 -> 40;
               case 18 -> 45;
               case 19 -> 21;
               case 20 -> 60;
               case 21 -> 61;
               case 22 -> 43;
               case 23 -> 54;
               case 24 -> 11;
               case 25 -> 6;
               case 26 -> 20;
               case 27 -> 44;
               case 28 -> 12;
               case 29 -> 14;
               case 30 -> 35;
               case 31 -> 36;
               case 32 -> 13;
               case 33 -> 32;
               case 34 -> 23;
               case 35 -> 25;
               case 36 -> 24;
               case 37 -> 4;
               case 38 -> 3;
               case 39 -> 46;
               case 40 -> 5;
               case 41 -> 42;
               case 42 -> 38;
               case 43 -> 50;
               case 44 -> 8;
               case 45 -> 47;
               case 46 -> 10;
               case 47 -> 7;
               case 48 -> 63;
               case 49 -> 58;
               case 50 -> 53;
               case 51 -> 19;
               case 52 -> 62;
               case 53 -> 37;
               case 54 -> 15;
               case 55 -> 57;
               case 56 -> 2;
               case 57 -> 27;
               case 58 -> 31;
               case 59 -> 18;
               case 60 -> 26;
               case 61 -> 1;
               case 62 -> 39;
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

            e[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      Object[] var10000 = d;
      d[0] = (String)Constants.cs<"c",13151>();
      var10000[1] = (String)Constants.cs<"c",13152>();
      var10000[2] = boolean.class;
      e[2] = (String)Constants.cs<"c",13153>();
      var10000[3] = void.class;
      e[3] = (String)Constants.cs<"c",13154>();
      var10000[4] = (String)Constants.cs<"c",13155>();
      var10000[5] = (String)Constants.cs<"c",13156>();
      var10000[6] = (String)Constants.cs<"c",13157>();
      var10000[7] = (String)Constants.cs<"c",13158>();
      var10000[8] = (String)Constants.cs<"c",13159>();
      var10000[9] = (String)Constants.cs<"c",13160>();
      var10000[10] = (String)Constants.cs<"c",13161>();
      var10000[11] = (String)Constants.cs<"c",13162>();
      var10000[12] = (String)Constants.cs<"c",13163>();
      var10000[13] = (String)Constants.cs<"c",13164>();
      var10000[14] = (String)Constants.cs<"c",13165>();
      var10000[15] = (String)Constants.cs<"c",13166>();
      var10000[16] = (String)Constants.cs<"c",13167>();
      var10000[17] = (String)Constants.cs<"c",13168>();
      var10000[18] = (String)Constants.cs<"c",13169>();
      var10000[19] = (String)Constants.cs<"c",13170>();
      var10000[20] = (String)Constants.cs<"c",13171>();
      var10000[21] = (String)Constants.cs<"c",13172>();
      var10000[22] = (String)Constants.cs<"c",13173>();
      var10000[23] = (String)Constants.cs<"c",13174>();
      var10000[24] = (String)Constants.cs<"c",13175>();
      var10000[25] = (String)Constants.cs<"c",13176>();
      var10000[26] = (String)Constants.cs<"c",13177>();
      var10000[27] = (String)Constants.cs<"c",13178>();
      var10000[28] = (String)Constants.cs<"c",13179>();
      var10000[29] = (String)Constants.cs<"c",13180>();
      var10000[30] = (String)Constants.cs<"c",13181>();
      var10000[31] = (String)Constants.cs<"c",13182>();
      var10000[32] = (String)Constants.cs<"c",13183>();
      var10000[33] = (String)Constants.cs<"c",13184>();
      var10000[34] = (String)Constants.cs<"c",13185>();
      var10000[35] = (String)Constants.cs<"c",13186>();
      var10000[36] = (String)Constants.cs<"c",13187>();
      var10000[37] = (String)Constants.cs<"c",13188>();
      var10000[38] = (String)Constants.cs<"c",13189>();
      var10000[39] = (String)Constants.cs<"c",13190>();
      var10000[40] = (String)Constants.cs<"c",13191>();
      var10000[41] = (String)Constants.cs<"c",13192>();
      var10000[42] = (String)Constants.cs<"c",13193>();
      var10000[43] = (String)Constants.cs<"c",13194>();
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

            if (var12.getName().equals((String)Constants.cs<"c",13195>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",13196>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",22359>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",13197>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",22360>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",13198>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",13199>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",13200>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",22361>(), 0L);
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
         if (var8 != 'Z' && var8 != 221 && var8 != 236 && var8 != 205) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 213) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'r') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'Z') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 221) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 236) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",13201>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",13202>()))
            .append((String)Constants.cs<"c",13203>())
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
            (String)Constants.cs<"c",13204>() + (String)Constants.cs<"c",13205>() + var1 + (String)Constants.cs<"c",13206>() + var2.toString(), var5
         );
      }
   }
}
