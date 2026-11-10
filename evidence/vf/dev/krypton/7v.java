package dev.krypton;

import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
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

public class 7V {
   private static final Long2ObjectOpenHashMap 2;
   private static int 5;
   private static final long a = dev.krypton.d.a(-5097614328183474149L, -9093957007441248903L, MethodHandles.lookup().lookupClass()).a(265537970676364L);
   private static final long[] b;
   private static final Integer[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[24];
   private static final String[] f = new String[24];

   private _V/* $VF was: 7V*/() {
   }

   public static void _/* $VF was: 4*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 2
      // 03: aaload
      // 04: checkcast net/minecraft/class_2804
      // 07: astore 5
      // 09: dup
      // 0a: bipush 1
      // 0b: aaload
      // 0c: checkcast java/lang/Long
      // 0f: invokevirtual java/lang/Long.longValue ()J
      // 12: lstore 3
      // 13: dup
      // 14: bipush 0
      // 15: aaload
      // 16: checkcast java/lang/Long
      // 19: invokevirtual java/lang/Long.longValue ()J
      // 1c: lstore 1
      // 1d: pop
      // 1e: getstatic dev/krypton/7V.a J
      // 21: lload 3
      // 22: lxor
      // 23: lstore 3
      // 24: invokestatic dev/krypton/39.3 ()[Ljava/lang/String;
      // 27: astore 6
      // 29: aload 5
      // 2b: aload 6
      // 2d: ifnull 75
      // 30: ifnull 5b
      // 33: goto 3a
      // 36: invokestatic dev/krypton/7V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 39: athrow
      // 3a: aload 5
      // 3c: aload 6
      // 3e: ifnull ca
      // 41: goto 48
      // 44: invokestatic dev/krypton/7V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 47: athrow
      // 48: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43869 ]
      // 4b: lload 3
      // 4c: invokedynamic c (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7V.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: ifeq 83
      // 54: goto 5b
      // 57: invokestatic dev/krypton/7V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5a: athrow
      // 5b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43870 ]
      // 5e: lload 3
      // 5f: invokedynamic V (JJ)Lit/unimi/dsi/fastutil/longs/Long2ObjectOpenHashMap; bsm=dev/krypton/7V.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: lload 1
      // 65: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43871 ]
      // 68: lload 3
      // 69: invokedynamic c (Ljava/lang/Object;JJJ)Ljava/lang/Object; bsm=dev/krypton/7V.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: goto 75
      // 71: invokestatic dev/krypton/7V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 74: athrow
      // 75: pop
      // 76: aload 6
      // 78: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43872 ]
      // 7b: lload 3
      // 7c: lcmp
      // 7d: ifle c3
      // 80: ifnonnull cb
      // 83: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43873 ]
      // 86: lload 3
      // 87: invokedynamic V (JJ)Lit/unimi/dsi/fastutil/longs/Long2ObjectOpenHashMap; bsm=dev/krypton/7V.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: lload 1
      // 8d: new dev/krypton/0z
      // 90: dup
      // 91: aload 5
      // 93: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43874 ]
      // 96: lload 3
      // 97: invokedynamic c (Ljava/lang/Object;JJ)[B bsm=dev/krypton/7V.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c: invokevirtual [B.clone ()Ljava/lang/Object;
      // 9f: checkcast [B
      // a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43875 ]
      // a5: lload 3
      // a6: invokedynamic V (JJ)I bsm=dev/krypton/7V.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ab: bipush 1
      // ac: iadd
      // ad: dup
      // ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43876 ]
      // b1: lload 3
      // b2: invokedynamic Ç (IJJ)V bsm=dev/krypton/7V.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b7: invokespecial dev/krypton/0z.<init> ([BI)V
      // ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43877 ]
      // bd: lload 3
      // be: invokedynamic c (Ljava/lang/Object;JLjava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/7V.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c3: goto ca
      // c6: invokestatic dev/krypton/7V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // c9: athrow
      // ca: pop
      // cb: return
   }

   public static void _/* $VF was: 2*/(Object[] var0) {
      int var1 = (Integer)var0[1];
      int var4 = (Integer)var0[0];
      int var3 = (Integer)var0[3];
      int var2 = (Integer)var0[4];
      int var5 = (Integer)var0[2];
      long var6 = ((long)var5 << 32 | (long)var3 << 48 >>> 32 | (long)var2 << 48 >>> 48) ^ a;
      long var8 = (var6 ^ (long)Constants.cl<"c",43878>()) & (long)Constants.cl<"c",43879>();
      b<"c">(b<"c">(b<"V">((long)Constants.cl<"c",43880>(), var6), (long)Constants.cl<"c",43881>(), var6), 7V::5, (long)Constants.cl<"c",43882>(), var6);
   }

   public static void _/* $VF was: 0*/(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      b<"c">(b<"V">((long)Constants.cl<"c",43883>(), var1), (long)Constants.cl<"c",43884>(), var1);
   }

   public static 0z _/* $VF was: 6*/(Object[] var0) {
      long var3 = (Long)var0[1];
      var3 = a ^ var3;
      return (0z)b<"c">(b<"V">((long)Constants.cl<"c",43885>(), var3), (Long)var0[0], (long)Constants.cl<"c",43886>(), var3);
   }

   public static Long2ObjectMap _/* $VF was: 5*/(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      return b<"V">((long)Constants.cl<"c",43887>(), var1);
   }

   public static int _/* $VF was: 2*/(Object[] var0) {
      int var1 = (Integer)var0[1];
      byte[] var2 = (byte[])var0[0];
      long var3 = (Long)var0[3];
      int var5 = (Integer)var0[4];
      int var6 = (Integer)var0[2];
      var3 = a ^ var3;
      int var7 = var6 << a<"s">((int)Constants.ci<"c",5184>(), (long)Constants.cl<"c",43888>() ^ var3) | var5 << 4 | var1;
      return var2[var7 >> 1] >> ((var7 & 1) << 2) & a<"s">((int)Constants.ci<"c",5185>(), (long)Constants.cl<"c",43889>() ^ var3);
   }

   private static boolean _/* $VF was: 5*/(long param0, int param2, int param3, long param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/7V.a J
      // 03: lload 0
      // 04: lxor
      // 05: lstore 0
      // 06: invokestatic dev/krypton/39.3 ()[Ljava/lang/String;
      // 09: astore 6
      // 0b: lload 4
      // 0d: aload 6
      // 0f: ifnull 2f
      // 12: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43890 ]
      // 15: lload 0
      // 16: invokedynamic Ô (JJJ)I bsm=dev/krypton/7V.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: iload 2
      // 1c: if_icmpne 53
      // 1f: goto 26
      // 22: invokestatic dev/krypton/7V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 25: athrow
      // 26: lload 4
      // 28: goto 2f
      // 2b: invokestatic dev/krypton/7V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2e: athrow
      // 2f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43891 ]
      // 32: lload 0
      // 33: invokedynamic Ô (JJJ)I bsm=dev/krypton/7V.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: aload 6
      // 3a: ifnull 50
      // 3d: iload 3
      // 3e: if_icmpne 53
      // 41: goto 48
      // 44: invokestatic dev/krypton/7V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 47: athrow
      // 48: bipush 1
      // 49: goto 50
      // 4c: invokestatic dev/krypton/7V.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4f: athrow
      // 50: goto 54
      // 53: bipush 0
      // 54: ireturn
   }

   static {
      a.b804821ee8d998c32.a.init(7V.class, 6);
      a();
      long var0 = a ^ 12741728742929L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[2];
      int var5 = 0;
      String var6 = "yS\\7O#¡cp!7â\u000e]ÕÊ";
      int var7 = "yS\\7O#¡cp!7â\u000e]ÕÊ".length();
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

      b = var8;
      c = new Integer[2];
      2 = new Long2ObjectOpenHashMap();
   }

   private static 2Q a(2Q var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",43892>()) ^ (int)Constants.ci<"c",5186>();
      if (c[var3] == null) {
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
         long var5 = b[var3];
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
         Object[] var9 = (Object[])d.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",26663>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",26664>()),
                  new IvParameterSpec(new byte[8])
               };
               d.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException((String)Constants.cs<"c",26665>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",5187>()) << 24
            | (var10[5] & (int)Constants.ci<"c",5188>()) << 16
            | (var10[6] & (int)Constants.ci<"c",5189>()) << 8
            | var10[7] & (int)Constants.ci<"c",5190>();
         c[var3] = var15;
      }

      return c[var3];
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
            (String)Constants.cs<"c",26666>() + (String)Constants.cs<"c",26667>() + var1 + (String)Constants.cs<"c",26668>() + var2.toString(), var5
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
               case 0 -> 52;
               case 1 -> 59;
               case 2 -> 24;
               case 3 -> 7;
               case 4 -> 9;
               case 5 -> 63;
               case 6 -> 25;
               case 7 -> 43;
               case 8 -> 27;
               case 9 -> 22;
               case 10 -> 5;
               case 11 -> 6;
               case 12 -> 12;
               case 13 -> 56;
               case 14 -> 45;
               case 15 -> 32;
               case 16 -> 2;
               case 17 -> 60;
               case 18 -> 33;
               case 19 -> 53;
               case 20 -> 57;
               case 21 -> 8;
               case 22 -> 20;
               case 23 -> 54;
               case 24 -> 37;
               case 25 -> 4;
               case 26 -> 34;
               case 27 -> 38;
               case 28 -> 18;
               case 29 -> 28;
               case 30 -> 26;
               case 31 -> 10;
               case 32 -> 15;
               case 33 -> 46;
               case 34 -> 14;
               case 35 -> 23;
               case 36 -> 3;
               case 37 -> 51;
               case 38 -> 31;
               case 39 -> 50;
               case 40 -> 0;
               case 41 -> 21;
               case 42 -> 39;
               case 43 -> 42;
               case 44 -> 49;
               case 45 -> 61;
               case 46 -> 16;
               case 47 -> 41;
               case 48 -> 1;
               case 49 -> 58;
               case 50 -> 44;
               case 51 -> 29;
               case 52 -> 48;
               case 53 -> 11;
               case 54 -> 36;
               case 55 -> 30;
               case 56 -> 13;
               case 57 -> 47;
               case 58 -> 40;
               case 59 -> 35;
               case 60 -> 55;
               case 61 -> 19;
               case 62 -> 17;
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

            f[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      Object[] var10000 = e;
      e[0] = (String)Constants.cs<"c",26669>();
      var10000[1] = (String)Constants.cs<"c",26670>();
      var10000[2] = long.class;
      f[2] = (String)Constants.cs<"c",26671>();
      var10000[3] = (String)Constants.cs<"c",26672>();
      var10000[4] = int.class;
      f[4] = (String)Constants.cs<"c",26673>();
      var10000[5] = (String)Constants.cs<"c",26674>();
      var10000[6] = boolean.class;
      f[6] = (String)Constants.cs<"c",26675>();
      var10000[7] = (String)Constants.cs<"c",26676>();
      var10000[8] = (String)Constants.cs<"c",26677>();
      var10000[9] = (String)Constants.cs<"c",26678>();
      var10000[10] = void.class;
      f[10] = (String)Constants.cs<"c",26679>();
      var10000[11] = (String)Constants.cs<"c",26680>();
      var10000[12] = (String)Constants.cs<"c",26681>();
      var10000[13] = (String)Constants.cs<"c",26682>();
      var10000[14] = (String)Constants.cs<"c",26683>();
      var10000[15] = (String)Constants.cs<"c",26684>();
      var10000[16] = (String)Constants.cs<"c",26685>();
      var10000[17] = (String)Constants.cs<"c",26686>();
      var10000[18] = (String)Constants.cs<"c",26687>();
      var10000[19] = (String)Constants.cs<"c",26688>();
      var10000[20] = (String)Constants.cs<"c",26689>();
      var10000[21] = (String)Constants.cs<"c",26690>();
      var10000[22] = (String)Constants.cs<"c",26691>();
      var10000[23] = (String)Constants.cs<"c",26692>();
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

   private static native Field b(Class var0, String var1, Class var2);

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

            if (var12.getName().equals((String)Constants.cs<"c",26693>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",26694>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",43893>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",26695>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",43894>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",26696>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",26697>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",26698>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",43895>(), 0L);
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
         if (var8 != 'd' && var8 != 201 && var8 != 'V' && var8 != 199) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'c') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 212) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'd') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 201) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'V') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",26699>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",26700>()))
            .append((String)Constants.cs<"c",26701>())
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
            (String)Constants.cs<"c",26702>() + (String)Constants.cs<"c",26703>() + var1 + (String)Constants.cs<"c",26704>() + var2.toString(), var5
         );
      }
   }
}
