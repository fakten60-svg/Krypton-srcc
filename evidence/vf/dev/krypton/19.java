package dev.krypton;

import com.google.gson.JsonObject;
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

public record 19(String 6, String 1, String 5, long 7, long 3, boolean 8, double 0, long 2, long 9) {
   private static final long a = dev.krypton.d.a(-5183183713245216225L, 7899406322798726964L, MethodHandles.lookup().lookupClass()).a(45653089821468L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[35];
   private static final String[] f = new String[35];

   public static 19 _/* $VF was: 0*/(String var0) {
      long var1 = a ^ (long)Constants.cl<"c",2223>();
      JsonObject var4 = b<"I">(
         b<"L">(
            b<"I">(
               var0,
               b<"I">(a<"j">((int)Constants.ci<"c",287>(), (long)Constants.cl<"c",2224>() ^ var1), (long)Constants.cl<"c",2225>(), var1),
               (long)Constants.cl<"c",2226>(),
               var1
            ),
            (long)Constants.cl<"c",2227>(),
            var1
         ),
         (long)Constants.cl<"c",2228>(),
         var1
      );
      int var10000 = 2H.1();
      String var5 = b<"L">(var4, a<"j">((int)Constants.ci<"c",288>(), (long)Constants.cl<"c",2229>() ^ var1), (long)Constants.cl<"c",2230>(), var1);
      String var6 = b<"L">(var4, a<"j">((int)Constants.ci<"c",289>(), (long)Constants.cl<"c",2231>() ^ var1), (long)Constants.cl<"c",2232>(), var1);
      int var3 = var10000;

      try {
         if (b<"I">(var5, (long)Constants.cl<"c",2233>(), var1)) {
            throw new IllegalArgumentException(a<"j">((int)Constants.ci<"c",290>(), (long)Constants.cl<"c",2234>() ^ var1));
         }
      } catch (IllegalArgumentException var7) {
         throw a(var7);
      }

      19 var10001;
      String var10002;
      String var10003;
      String var10004;
      long var10005;
      long var10006;
      boolean var10007;
      double var10008;
      label33: {
         label32: {
            try {
               var9 = new 19;
               var10001 = var9;
               var10002 = var5;
               var10003 = var6;
               var10004 = b<"L">(var4, a<"j">((int)Constants.ci<"c",291>(), (long)Constants.cl<"c",2235>() ^ var1), (long)Constants.cl<"c",2236>(), var1);
               var10005 = b<"L">(
                  0L,
                  b<"I">(
                     b<"I">(var4, a<"j">((int)Constants.ci<"c",292>(), (long)Constants.cl<"c",2237>() ^ var1), (long)Constants.cl<"c",2238>(), var1),
                     (long)Constants.cl<"c",2239>(),
                     var1
                  ),
                  (long)Constants.cl<"c",2240>(),
                  var1
               );
               var10006 = b<"L">(
                  0L,
                  b<"I">(
                     b<"I">(var4, a<"j">((int)Constants.ci<"c",293>(), (long)Constants.cl<"c",2241>() ^ var1), (long)Constants.cl<"c",2242>(), var1),
                     (long)Constants.cl<"c",2243>(),
                     var1
                  ),
                  (long)Constants.cl<"c",2244>(),
                  var1
               );
               var10007 = b<"I">(
                  b<"I">(var4, a<"j">((int)Constants.ci<"c",294>(), (long)Constants.cl<"c",2245>() ^ var1), (long)Constants.cl<"c",2246>(), var1),
                  (long)Constants.cl<"c",2247>(),
                  var1
               );
               if (b<"I">(var4, a<"j">((int)Constants.ci<"c",295>(), (long)Constants.cl<"c",2248>() ^ var1), (long)Constants.cl<"c",2249>(), var1)
                  && !b<"I">(
                     b<"I">(var4, a<"j">((int)Constants.ci<"c",296>(), (long)Constants.cl<"c",2250>() ^ var1), (long)Constants.cl<"c",2251>(), var1),
                     (long)Constants.cl<"c",2252>(),
                     var1
                  )) {
                  break label32;
               }
            } catch (IllegalArgumentException var8) {
               throw a(var8);
            }

            var10008 = (double)Constants.cd<"c",54>();
            break label33;
         }

         var10008 = b<"I">(
            b<"I">(var4, a<"j">((int)Constants.ci<"c",297>(), (long)Constants.cl<"c",2253>() ^ var1), (long)Constants.cl<"c",2254>(), var1),
            (long)Constants.cl<"c",2255>(),
            var1
         );
      }

      var10001./* $VF: Unable to resugar constructor */<init>(
         var10002,
         var10003,
         var10004,
         var10005,
         var10006,
         var10007,
         var10008,
         b<"I">(
            b<"I">(var4, a<"j">((int)Constants.ci<"c",298>(), (long)Constants.cl<"c",2256>() ^ var1), (long)Constants.cl<"c",2257>(), var1),
            (long)Constants.cl<"c",2258>(),
            var1
         ),
         b<"I">(
            b<"I">(var4, a<"j">((int)Constants.ci<"c",299>(), (long)Constants.cl<"c",2259>() ^ var1), (long)Constants.cl<"c",2260>(), var1),
            (long)Constants.cl<"c",2261>(),
            var1
         )
      );
      if (var3 == 0) {
         0Z.7(new String[3]);
      }

      return var9;
   }

   private static String _/* $VF was: 0*/(JsonObject param0, String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/19.a J
      // 03: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2262 ]
      // 06: lxor
      // 07: lstore 2
      // 08: invokestatic dev/krypton/2H.5 ()I
      // 0b: istore 4
      // 0d: aload 0
      // 0e: aload 1
      // 0f: iload 4
      // 11: ifne 3c
      // 14: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2263 ]
      // 17: lload 2
      // 18: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/19.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d: ifeq 78
      // 20: goto 27
      // 23: invokestatic dev/krypton/19.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 26: athrow
      // 27: aload 0
      // 28: iload 4
      // 2a: ifne 63
      // 2d: goto 34
      // 30: invokestatic dev/krypton/19.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 33: athrow
      // 34: aload 1
      // 35: goto 3c
      // 38: invokestatic dev/krypton/19.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 3b: athrow
      // 3c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2264 ]
      // 3f: lload 2
      // 40: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=dev/krypton/19.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2265 ]
      // 48: lload 2
      // 49: invokedynamic I (Ljava/lang/Object;JJ)Z bsm=dev/krypton/19.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: ifne 78
      // 51: aload 0
      // 52: aload 1
      // 53: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2266 ]
      // 56: lload 2
      // 57: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=dev/krypton/19.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: goto 63
      // 5f: invokestatic dev/krypton/19.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 62: athrow
      // 63: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2267 ]
      // 66: lload 2
      // 67: invokedynamic I (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/19.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2268 ]
      // 6f: lload 2
      // 70: invokedynamic I (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/19.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: goto 7b
      // 78: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 1856 ]
      // 7b: areturn
   }

   public String _/* $VF was: 8*/() {
      long var1 = a ^ (long)Constants.cl<"c",2269>();
      return b<"ò">(this, (long)Constants.cl<"c",2270>(), var1);
   }

   public String _/* $VF was: 7*/() {
      long var1 = a ^ (long)Constants.cl<"c",2271>();
      return b<"ò">(this, (long)Constants.cl<"c",2272>(), var1);
   }

   public String _/* $VF was: 1*/() {
      long var1 = a ^ (long)Constants.cl<"c",2273>();
      return b<"ò">(this, (long)Constants.cl<"c",2274>(), var1);
   }

   public long _/* $VF was: 7*/() {
      long var1 = a ^ (long)Constants.cl<"c",2275>();
      return b<"ò">(this, (long)Constants.cl<"c",2276>(), var1);
   }

   public long _/* $VF was: 8*/() {
      long var1 = a ^ (long)Constants.cl<"c",2277>();
      return b<"ò">(this, (long)Constants.cl<"c",2278>(), var1);
   }

   public boolean _/* $VF was: 6*/() {
      long var1 = a ^ (long)Constants.cl<"c",2279>();
      return b<"ò">(this, (long)Constants.cl<"c",2280>(), var1);
   }

   public double _/* $VF was: 3*/() {
      long var1 = a ^ (long)Constants.cl<"c",2281>();
      return b<"ò">(this, (long)Constants.cl<"c",2282>(), var1);
   }

   public long _/* $VF was: 5*/() {
      long var1 = a ^ (long)Constants.cl<"c",2283>();
      return b<"ò">(this, (long)Constants.cl<"c",2284>(), var1);
   }

   public long _/* $VF was: 0*/() {
      long var1 = a ^ (long)Constants.cl<"c",2285>();
      return b<"ò">(this, (long)Constants.cl<"c",2286>(), var1);
   }

   static {
      a.b804821ee8d998c32.a.init(19.class, 20);
      a();
      long var0 = a ^ 12902431256914L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[12];
      int var7 = 0;
      String var6 = "ôu¢òIç§\u0011\t!ÀågÓµ\u001f(\u001dv\u0092\tª\u008a¹\u0084\u009eP\u001d)1`\u008clÚy\u008b-\u0099eDÄK\u0092\bZ=C¯\u0098\rG¾\u0019e\u0018¿\u009a\u0010x¢ý\u0086ÇmØ\u0015åey\u0084ï°\u009c¨\u0010Ýv\u009b\u007f!4Ú\u009f·YA[¦\u0000ïÐ\u0018D1\u009a\u009a\u0087â'Ü\n\u0081<2ÖÚ\b\u009f\u008c\u0096I6±mõ\u008e\u0010\u001c/\u0004±xMóÍ J\u0096·®\bñ(\u0010Ó5³: \u0094\u008a\u0095Î§\u0087l-¯ÿ\u0092 Þ\u0004¢³\u001f\u008bØxïD\u009b@ô\u0083ÌÝË#\u0006ù¦9\u0012kæü|\u008b\u0083\u009ex&\u0018\u008dØæ\u009d\u009e\u0088èd%ìó\u001a\u00ad\u000f\u0084$%,É¢\u001f\u0005\u001e\u009f\u0018;Â\u0089*H\rý¨~¸~R\u00948´×Úþ\u0081bÕcìA";
      int var8 = "ôu¢òIç§\u0011\t!ÀågÓµ\u001f(\u001dv\u0092\tª\u008a¹\u0084\u009eP\u001d)1`\u008clÚy\u008b-\u0099eDÄK\u0092\bZ=C¯\u0098\rG¾\u0019e\u0018¿\u009a\u0010x¢ý\u0086ÇmØ\u0015åey\u0084ï°\u009c¨\u0010Ýv\u009b\u007f!4Ú\u009f·YA[¦\u0000ïÐ\u0018D1\u009a\u009a\u0087â'Ü\n\u0081<2ÖÚ\b\u009f\u008c\u0096I6±mõ\u008e\u0010\u001c/\u0004±xMóÍ J\u0096·®\bñ(\u0010Ó5³: \u0094\u008a\u0095Î§\u0087l-¯ÿ\u0092 Þ\u0004¢³\u001f\u008bØxïD\u009b@ô\u0083ÌÝË#\u0006ù¦9\u0012kæü|\u008b\u0083\u009ex&\u0018\u008dØæ\u009d\u009e\u0088èd%ìó\u001a\u00ad\u000f\u0084$%,É¢\u001f\u0005\u001e\u009f\u0018;Â\u0089*H\rý¨~¸~R\u00948´×Úþ\u0081bÕcìA"
         .length();
      char var5 = 16;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     b = var9;
                     c = new String[12];
                     return;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var19;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label27;
                  }

                  var6 = "U\u0012ò\u007fJ¢\u0006^\u0003Ü\u009aÌ%Lÿ8\u0010di\u0080è]×á\u0015ÿ\u009d+§[.F{";
                  var8 = "U\u0012ò\u007fJ¢\u0006^\u0003Ü\u009aÌ%Lÿ8\u0010di\u0080è]×á\u0015ÿ\u009d+§[.F{".length();
                  var5 = 16;
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   private static native String a(byte[] var0);

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & (long)Constants.cl<"c",2287>()) ^ (int)Constants.ci<"c",300>();
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])d.get(var3);
            if (var4 == null) {
               var4 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",1857>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",1858>()),
                  new IvParameterSpec(new byte[8])
               };
               d.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException((String)Constants.cs<"c",1859>(), var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = b[var5].getBytes((String)Constants.cs<"c",1860>());
         c[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return c[var5];
   }

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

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
            (String)Constants.cs<"c",1861>() + (String)Constants.cs<"c",1862>() + var1 + (String)Constants.cs<"c",1863>() + var2.toString(), var5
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
               case 0 -> 11;
               case 1 -> 17;
               case 2 -> 42;
               case 3 -> 7;
               case 4 -> 46;
               case 5 -> 14;
               case 6 -> 13;
               case 7 -> 60;
               case 8 -> 38;
               case 9 -> 61;
               case 10 -> 19;
               case 11 -> 30;
               case 12 -> 15;
               case 13 -> 43;
               case 14 -> 16;
               case 15 -> 37;
               case 16 -> 63;
               case 17 -> 62;
               case 18 -> 8;
               case 19 -> 54;
               case 20 -> 25;
               case 21 -> 55;
               case 22 -> 3;
               case 23 -> 48;
               case 24 -> 47;
               case 25 -> 44;
               case 26 -> 39;
               case 27 -> 18;
               case 28 -> 20;
               case 29 -> 6;
               case 30 -> 29;
               case 31 -> 35;
               case 32 -> 24;
               case 33 -> 0;
               case 34 -> 33;
               case 35 -> 49;
               case 36 -> 1;
               case 37 -> 52;
               case 38 -> 45;
               case 39 -> 58;
               case 40 -> 59;
               case 41 -> 34;
               case 42 -> 53;
               case 43 -> 27;
               case 44 -> 57;
               case 45 -> 5;
               case 46 -> 21;
               case 47 -> 2;
               case 48 -> 40;
               case 49 -> 32;
               case 50 -> 28;
               case 51 -> 36;
               case 52 -> 22;
               case 53 -> 56;
               case 54 -> 26;
               case 55 -> 12;
               case 56 -> 50;
               case 57 -> 23;
               case 58 -> 41;
               case 59 -> 10;
               case 60 -> 9;
               case 61 -> 4;
               case 62 -> 31;
               default -> 51;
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
      e[0] = (String)Constants.cs<"c",1864>();
      var10000[1] = long.class;
      f[1] = (String)Constants.cs<"c",1865>();
      var10000[2] = (String)Constants.cs<"c",1866>();
      var10000[3] = boolean.class;
      f[3] = (String)Constants.cs<"c",1867>();
      var10000[4] = (String)Constants.cs<"c",1868>();
      var10000[5] = (String)Constants.cs<"c",1869>();
      var10000[6] = double.class;
      f[6] = (String)Constants.cs<"c",1870>();
      var10000[7] = (String)Constants.cs<"c",1871>();
      var10000[8] = int.class;
      f[8] = (String)Constants.cs<"c",1872>();
      var10000[9] = (String)Constants.cs<"c",1873>();
      var10000[10] = (String)Constants.cs<"c",1874>();
      var10000[11] = (String)Constants.cs<"c",1875>();
      var10000[12] = (String)Constants.cs<"c",1876>();
      var10000[13] = (String)Constants.cs<"c",1877>();
      var10000[14] = (String)Constants.cs<"c",1878>();
      var10000[15] = (String)Constants.cs<"c",1879>();
      var10000[16] = (String)Constants.cs<"c",1880>();
      var10000[17] = (String)Constants.cs<"c",1881>();
      var10000[18] = (String)Constants.cs<"c",1882>();
      var10000[19] = (String)Constants.cs<"c",1883>();
      var10000[20] = (String)Constants.cs<"c",1884>();
      var10000[21] = (String)Constants.cs<"c",1885>();
      var10000[22] = (String)Constants.cs<"c",1886>();
      var10000[23] = (String)Constants.cs<"c",1887>();
      var10000[24] = (String)Constants.cs<"c",1888>();
      var10000[25] = (String)Constants.cs<"c",1889>();
      var10000[26] = (String)Constants.cs<"c",1890>();
      var10000[27] = (String)Constants.cs<"c",1891>();
      var10000[28] = (String)Constants.cs<"c",1892>();
      var10000[29] = (String)Constants.cs<"c",1893>();
      var10000[30] = (String)Constants.cs<"c",1894>();
      var10000[31] = (String)Constants.cs<"c",1895>();
      var10000[32] = (String)Constants.cs<"c",1896>();
      var10000[33] = (String)Constants.cs<"c",1897>();
      var10000[34] = (String)Constants.cs<"c",1898>();
   }

   private static native Class b(long var0, long var2);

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

            if (var12.getName().equals((String)Constants.cs<"c",1899>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",1900>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",2288>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",1901>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",2289>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",1902>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",1903>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",1904>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",2290>(), 0L);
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
         if (var8 != 242 && var8 != 194 && var8 != 205 && var8 != 'i') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'I') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'L') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 242) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 194) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 205) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",1905>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",1906>()))
            .append((String)Constants.cs<"c",1907>())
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
            (String)Constants.cs<"c",1908>() + (String)Constants.cs<"c",1909>() + var1 + (String)Constants.cs<"c",1910>() + var2.toString(), var5
         );
      }
   }
}
