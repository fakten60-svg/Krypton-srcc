package dev.krypton;

import java.io.ByteArrayOutputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.http.HttpResponse.BodySubscriber;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.Flow.Subscription;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class 70 implements BodySubscriber {
   private final CompletableFuture 5 = new CompletableFuture();
   private final ByteArrayOutputStream 0 = new ByteArrayOutputStream();
   private Subscription 8;
   private static final long a = dev.krypton.d.a(590216499687724963L, 2305888395690767237L, MethodHandles.lookup().lookupClass()).a(205910398216746L);
   private static final String b;
   private static final long c;
   private static final Object[] d = new Object[33];
   private static final String[] e = new String[33];

   private _0/* $VF was: 70*/() {
   }

   @Override
   public CompletionStage getBody() {
      long var1 = a ^ (long)Constants.cl<"c",42905>();
      return a<"Þ">(this, (long)Constants.cl<"c",42906>(), var1);
   }

   @Override
   public void onSubscribe(Subscription var1) {
      long var2 = a ^ (long)Constants.cl<"c",42907>();
      a<"â">(this, var1, (long)Constants.cl<"c",42908>(), var2);
      a<"V">(var1, 1L, (long)Constants.cl<"c",42909>(), var2);
   }

   public void _/* $VF was: 4*/(Object[] param1) {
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
      // 00a: lstore 2
      // 00b: pop
      // 00c: getstatic dev/krypton/70.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: invokestatic dev/krypton/2H.1 ()I
      // 015: istore 5
      // 017: aload 1
      // 018: bipush 1
      // 019: aaload
      // 01a: checkcast java/util/List
      // 01d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42910 ]
      // 020: lload 2
      // 021: invokedynamic V (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/70.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: astore 6
      // 028: aload 6
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42911 ]
      // 02d: lload 2
      // 02e: invokedynamic V (Ljava/lang/Object;JJ)Z bsm=dev/krypton/70.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: ifeq 0f5
      // 036: aload 6
      // 038: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42912 ]
      // 03b: lload 2
      // 03c: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/70.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: checkcast java/nio/ByteBuffer
      // 044: astore 7
      // 046: iload 5
      // 048: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42913 ]
      // 04b: lload 2
      // 04c: lcmp
      // 04d: ifle 05e
      // 050: ifeq 111
      // 053: aload 7
      // 055: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42914 ]
      // 058: lload 2
      // 059: invokedynamic V (Ljava/lang/Object;JJ)I bsm=dev/krypton/70.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: istore 8
      // 060: aload 0
      // 061: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42915 ]
      // 064: lload 2
      // 065: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/io/ByteArrayOutputStream; bsm=dev/krypton/70.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42916 ]
      // 06d: lload 2
      // 06e: invokedynamic V (Ljava/lang/Object;JJ)I bsm=dev/krypton/70.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: lload 2
      // 074: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42917 ]
      // 077: lcmp
      // 078: ifge 083
      // 07b: iload 5
      // 07d: ifeq 0c9
      // 080: iload 8
      // 082: iadd
      // 083: getstatic dev/krypton/70.c J
      // 086: l2i
      // 087: if_icmple 0c7
      // 08a: goto 091
      // 08d: invokestatic dev/krypton/70.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 090: athrow
      // 091: aload 0
      // 092: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42918 ]
      // 095: lload 2
      // 096: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/util/concurrent/Flow$Subscription; bsm=dev/krypton/70.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42919 ]
      // 09e: lload 2
      // 09f: invokedynamic V (Ljava/lang/Object;JJ)V bsm=dev/krypton/70.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: aload 0
      // 0a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42920 ]
      // 0a8: lload 2
      // 0a9: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/util/concurrent/CompletableFuture; bsm=dev/krypton/70.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: new java/lang/IllegalArgumentException
      // 0b1: dup
      // 0b2: getstatic dev/krypton/70.b Ljava/lang/String;
      // 0b5: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 0b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42921 ]
      // 0bb: lload 2
      // 0bc: invokedynamic V (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/70.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: pop
      // 0c2: return
      // 0c3: invokestatic dev/krypton/70.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 0c6: athrow
      // 0c7: iload 8
      // 0c9: newarray 8
      // 0cb: astore 9
      // 0cd: iload 5
      // 0cf: aload 7
      // 0d1: aload 9
      // 0d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42922 ]
      // 0d6: lload 2
      // 0d7: invokedynamic V (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/nio/ByteBuffer; bsm=dev/krypton/70.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: pop
      // 0dd: aload 0
      // 0de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42923 ]
      // 0e1: lload 2
      // 0e2: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/io/ByteArrayOutputStream; bsm=dev/krypton/70.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: aload 9
      // 0e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42924 ]
      // 0ec: lload 2
      // 0ed: invokedynamic V (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/70.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: ifne 028
      // 0f5: aload 0
      // 0f6: lload 2
      // 0f7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42925 ]
      // 0fa: lcmp
      // 0fb: ifge 041
      // 0fe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42926 ]
      // 101: lload 2
      // 102: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/util/concurrent/Flow$Subscription; bsm=dev/krypton/70.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: lconst_1
      // 108: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42927 ]
      // 10b: lload 2
      // 10c: invokedynamic V (Ljava/lang/Object;JJJ)V bsm=dev/krypton/70.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: return
   }

   @Override
   public void onError(Throwable var1) {
      long var2 = a ^ (long)Constants.cl<"c",42928>();
      a<"V">(a<"Þ">(this, (long)Constants.cl<"c",42929>(), var2), var1, (long)Constants.cl<"c",42930>(), var2);
   }

   @Override
   public void onComplete() {
      long var1 = a ^ (long)Constants.cl<"c",42931>();
      a<"V">(
         a<"Þ">(this, (long)Constants.cl<"c",42932>(), var1),
         a<"V">(a<"Þ">(this, (long)Constants.cl<"c",42933>(), var1), (long)Constants.cl<"c",42934>(), var1),
         (long)Constants.cl<"c",42935>(),
         var1
      );
   }

   @Override
   public void onNext(Object var1) {
      long var2 = a ^ (long)Constants.cl<"c",42936>();
      long var4 = (var2 ^ (long)Constants.cl<"c",42937>()) & (long)Constants.cl<"c",42938>();
      a<"V">(this, new Object[]{var4, (List)var1}, (long)Constants.cl<"c",42939>(), var2);
   }

   static {
      a.b804821ee8d998c32.a.init(70.class, 125);
      a();
      long var5 = a ^ 63289707828397L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var9 = var7.doFinal("\u0012®®\u0014æ\u009f\u0010ðÏ\u001e/Òl\u0000G\u0086Ð\u009alXP±\u0095üòót\u0096g\b<õ".getBytes("ISO-8859-1"));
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
      long var2 = 1804245730111711292L;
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

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = (int)Constants.ci<"c",5092>() & var0[var4]) < 192) {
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

   private static native int a(long var0, long var2);

   private static void a() {
      Object[] var10000 = d;
      d[0] = (String)Constants.cs<"c",25822>();
      var10000[1] = long.class;
      e[1] = (String)Constants.cs<"c",25823>();
      var10000[2] = void.class;
      e[2] = (String)Constants.cs<"c",25824>();
      var10000[3] = (String)Constants.cs<"c",25825>();
      var10000[4] = (String)Constants.cs<"c",25826>();
      var10000[5] = (String)Constants.cs<"c",25827>();
      var10000[6] = (String)Constants.cs<"c",25828>();
      var10000[7] = (String)Constants.cs<"c",25829>();
      var10000[8] = boolean.class;
      e[8] = (String)Constants.cs<"c",25830>();
      var10000[9] = (String)Constants.cs<"c",25831>();
      var10000[10] = (String)Constants.cs<"c",25832>();
      var10000[11] = (String)Constants.cs<"c",25833>();
      var10000[12] = (String)Constants.cs<"c",25834>();
      var10000[13] = (String)Constants.cs<"c",25835>();
      var10000[14] = (String)Constants.cs<"c",25836>();
      var10000[15] = (String)Constants.cs<"c",25837>();
      var10000[16] = int.class;
      e[16] = (String)Constants.cs<"c",25838>();
      var10000[17] = (String)Constants.cs<"c",25839>();
      var10000[18] = (String)Constants.cs<"c",25840>();
      var10000[19] = (String)Constants.cs<"c",25841>();
      var10000[20] = (String)Constants.cs<"c",25842>();
      var10000[21] = (String)Constants.cs<"c",25843>();
      var10000[22] = (String)Constants.cs<"c",25844>();
      var10000[23] = (String)Constants.cs<"c",25845>();
      var10000[24] = (String)Constants.cs<"c",25846>();
      var10000[25] = (String)Constants.cs<"c",25847>();
      var10000[26] = (String)Constants.cs<"c",25848>();
      var10000[27] = (String)Constants.cs<"c",25849>();
      var10000[28] = (String)Constants.cs<"c",25850>();
      var10000[29] = (String)Constants.cs<"c",25851>();
      var10000[30] = (String)Constants.cs<"c",25852>();
      var10000[31] = (String)Constants.cs<"c",25853>();
      var10000[32] = (String)Constants.cs<"c",25854>();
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

   private static native Field b(Class var0, String var1, Class var2);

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

            if (var12.getName().equals((String)Constants.cs<"c",25855>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",25856>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",42940>(), 0L);
            }
         }
      }
   }

   private static native Method a(Class var0, String var1, Class var2, int var3, Class[] var4);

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

            if (var23.getName().equals((String)Constants.cs<"c",25857>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",42941>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",25858>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",25859>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",25860>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",42942>(), 0L);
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
         if (var8 != 222 && var8 != 226 && var8 != 'N' && var8 != 223) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'V') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 239) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 222) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 226) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'N') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",25861>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",25862>()))
            .append((String)Constants.cs<"c",25863>())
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
            (String)Constants.cs<"c",25864>() + (String)Constants.cs<"c",25865>() + var1 + (String)Constants.cs<"c",25866>() + var2.toString(), var5
         );
      }
   }
}
