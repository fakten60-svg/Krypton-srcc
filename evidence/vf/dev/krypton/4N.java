package dev.krypton;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class 4n extends 4p {
   private final Path 1;
   private static final long a = dev.krypton.d.a(7481675989274133335L, -6139543618205612665L, MethodHandles.lookup().lookupClass()).a(73735697377689L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final Object[] h = new Object[17];
   private static final String[] i = new String[17];

   public _n/* $VF was: 4n*/(2O var1, Path var2) {
      super(var1);
      this.1 = var2;
   }

   @Override
   public InputStream _/* $VF was: 2*/(Object[] param1) {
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
      // 0b: pop
      // 0c: lload 2
      // 0d: dup2
      // 0e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20839 ]
      // 11: lxor
      // 12: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20840 ]
      // 15: land
      // 16: lstore 4
      // 18: pop2
      // 19: invokestatic dev/krypton/14.0 ()Ljava/lang/String;
      // 1c: astore 6
      // 1e: aload 0
      // 1f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20841 ]
      // 22: lload 2
      // 23: invokedynamic ö (Ljava/lang/Object;JJ)Ljava/nio/file/Path; bsm=dev/krypton/4n.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: aload 6
      // 2a: ifnonnull 6b
      // 2d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20842 ]
      // 30: lload 2
      // 31: invokedynamic C (Ljava/lang/Object;JJ)Ljava/io/File; bsm=dev/krypton/4n.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20843 ]
      // 39: lload 2
      // 3a: invokedynamic C (Ljava/lang/Object;JJ)Z bsm=dev/krypton/4n.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: ifne 61
      // 42: goto 49
      // 45: invokestatic dev/krypton/4n.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 48: athrow
      // 49: new java/lang/RuntimeException
      // 4c: dup
      // 4d: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2273 ]
      // 4f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20844 ]
      // 52: lload 2
      // 53: lxor
      // 54: invokedynamic g (IJ)Ljava/lang/String; bsm=dev/krypton/4n.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;)V
      // 5c: athrow
      // 5d: invokestatic dev/krypton/4n.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 60: athrow
      // 61: aload 0
      // 62: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20845 ]
      // 65: lload 2
      // 66: invokedynamic ö (Ljava/lang/Object;JJ)Ljava/nio/file/Path; bsm=dev/krypton/4n.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20846 ]
      // 6e: lload 2
      // 6f: invokedynamic C (Ljava/lang/Object;JJ)Ljava/io/File; bsm=dev/krypton/4n.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74: lload 4
      // 76: bipush 2
      // 77: anewarray 111
      // 7a: dup_x2
      // 7b: dup_x2
      // 7c: pop
      // 7d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 80: bipush 1
      // 81: swap
      // 82: aastore
      // 83: dup_x1
      // 84: swap
      // 85: bipush 0
      // 86: swap
      // 87: aastore
      // 88: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20847 ]
      // 8b: lload 2
      // 8c: invokedynamic R (Ljava/lang/Object;JJ)Ljava/io/InputStream; bsm=dev/krypton/4n.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 91: astore 7
      // 93: aload 7
      // 95: aload 6
      // 97: ifnonnull f5
      // 9a: ifnonnull f3
      // 9d: goto a4
      // a0: invokestatic dev/krypton/4n.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // a3: athrow
      // a4: new java/lang/RuntimeException
      // a7: dup
      // a8: new java/lang/StringBuilder
      // ab: dup
      // ac: invokespecial java/lang/StringBuilder.<init> ()V
      // af: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2274 ]
      // b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20848 ]
      // b4: lload 2
      // b5: lxor
      // b6: invokedynamic g (IJ)Ljava/lang/String; bsm=dev/krypton/4n.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20849 ]
      // be: lload 2
      // bf: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/4n.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c4: aload 0
      // c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20850 ]
      // c8: lload 2
      // c9: invokedynamic ö (Ljava/lang/Object;JJ)Ljava/nio/file/Path; bsm=dev/krypton/4n.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ce: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20851 ]
      // d1: lload 2
      // d2: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/4n.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d7: ldc c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 12007 ]
      // d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20852 ]
      // dc: lload 2
      // dd: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/4n.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20853 ]
      // e5: lload 2
      // e6: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/4n.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // eb: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;)V
      // ee: athrow
      // ef: invokestatic dev/krypton/4n.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // f2: athrow
      // f3: aload 7
      // f5: areturn
   }

   @Override
   public String toString() {
      long var1 = a ^ (long)Constants.cl<"c",20854>();
      return c<"C">(
         c<"C">(
            c<"C">(
               c<"C">(
                  c<"C">(new StringBuilder(), super.toString(), (long)Constants.cl<"c",20855>(), var1),
                  a<"g">((int)Constants.ci<"c",2275>(), (long)Constants.cl<"c",20856>() ^ var1),
                  (long)Constants.cl<"c",20857>(),
                  var1
               ),
               c<"ö">(this, (long)Constants.cl<"c",20858>(), var1).toString(),
               (long)Constants.cl<"c",20859>(),
               var1
            ),
            (String)Constants.cs<"c",12008>(),
            (long)Constants.cl<"c",20860>(),
            var1
         ),
         (long)Constants.cl<"c",20861>(),
         var1
      );
   }

   static {
      b();
      long var0 = a ^ 120610126087354L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[3];
      int var7 = 0;
      String var6 = "¸\u0091ê@T8\u0083\u008f?½@ÕÞ1¥Ú\u0090\u001a\u0013\u0015`\u009dy¿Âù\u001aK[«,\"\u0018©mp½*ëR\"\u008acmõ(\b5PmÐSÕá=^,µéä{\u0003\u0013\u0086\u0014G\u0096AÓ¬§4ÅßØ\u0016Å7-}k\u0094\u0088`\u00841ù\u00ad\u009aZysý`Ò\u0095\u008b8\u0088¦\u008f²O5a\u0016V\u001a\u0092\u0019îb\u0082àL}D^\u0012$½\u0097ùüÖ\u009dJÁÁ\u0010ù\u0010ì×\u0019¥\u0005\u009du\u0081 é´¡\u0014\u001a";
      int var8 = "¸\u0091ê@T8\u0083\u008f?½@ÕÞ1¥Ú\u0090\u001a\u0013\u0015`\u009dy¿Âù\u001aK[«,\"\u0018©mp½*ëR\"\u008acmõ(\b5PmÐSÕá=^,µéä{\u0003\u0013\u0086\u0014G\u0096AÓ¬§4ÅßØ\u0016Å7-}k\u0094\u0088`\u00841ù\u00ad\u009aZysý`Ò\u0095\u008b8\u0088¦\u008f²O5a\u0016V\u001a\u0092\u0019îb\u0082àL}D^\u0012$½\u0097ùüÖ\u009dJÁÁ\u0010ù\u0010ì×\u0019¥\u0005\u009du\u0081 é´¡\u0014\u001a"
         .length();
      char var5 = '0';
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = a(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            c = var9;
            d = new String[3];
            return;
         }

         var5 = var6.charAt(var4);
      }
   }

   private static RuntimeException a(RuntimeException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = (int)Constants.ci<"c",2276>() & var0[var4]) < 192) {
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
      int var5 = var0 ^ (int)(var1 & (long)Constants.cl<"c",20862>()) ^ (int)Constants.ci<"c",2277>();
      if (d[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",12009>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",12010>()),
                  new IvParameterSpec(new byte[8])
               };
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException((String)Constants.cs<"c",12011>(), var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = c[var5].getBytes((String)Constants.cs<"c",12012>());
         d[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return d[var5];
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
            (String)Constants.cs<"c",12013>() + (String)Constants.cs<"c",12014>() + var1 + (String)Constants.cs<"c",12015>() + var2.toString(), var5
         );
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      } else {
         Object var5 = h[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 56;
               case 1 -> 6;
               case 2 -> 32;
               case 3 -> 53;
               case 4 -> 61;
               case 5 -> 0;
               case 6 -> 19;
               case 7 -> 55;
               case 8 -> 37;
               case 9 -> 23;
               case 10 -> 20;
               case 11 -> 40;
               case 12 -> 16;
               case 13 -> 5;
               case 14 -> 51;
               case 15 -> 31;
               case 16 -> 1;
               case 17 -> 34;
               case 18 -> 13;
               case 19 -> 14;
               case 20 -> 2;
               case 21 -> 18;
               case 22 -> 62;
               case 23 -> 7;
               case 24 -> 30;
               case 25 -> 47;
               case 26 -> 24;
               case 27 -> 60;
               case 28 -> 11;
               case 29 -> 42;
               case 30 -> 63;
               case 31 -> 22;
               case 32 -> 33;
               case 33 -> 44;
               case 34 -> 48;
               case 35 -> 52;
               case 36 -> 43;
               case 37 -> 29;
               case 38 -> 39;
               case 39 -> 17;
               case 40 -> 8;
               case 41 -> 45;
               case 42 -> 49;
               case 43 -> 3;
               case 44 -> 25;
               case 45 -> 46;
               case 46 -> 27;
               case 47 -> 59;
               case 48 -> 36;
               case 49 -> 26;
               case 50 -> 58;
               case 51 -> 12;
               case 52 -> 54;
               case 53 -> 35;
               case 54 -> 50;
               case 55 -> 10;
               case 56 -> 57;
               case 57 -> 41;
               case 58 -> 38;
               case 59 -> 9;
               case 60 -> 21;
               case 61 -> 15;
               case 62 -> 4;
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

            i[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      Object[] var10000 = h;
      h[0] = (String)Constants.cs<"c",12016>();
      var10000[1] = (String)Constants.cs<"c",12017>();
      var10000[2] = (String)Constants.cs<"c",12018>();
      var10000[3] = (String)Constants.cs<"c",12019>();
      var10000[4] = (String)Constants.cs<"c",12020>();
      var10000[5] = boolean.class;
      i[5] = (String)Constants.cs<"c",12021>();
      var10000[6] = (String)Constants.cs<"c",12022>();
      var10000[7] = (String)Constants.cs<"c",12023>();
      var10000[8] = (String)Constants.cs<"c",12024>();
      var10000[9] = (String)Constants.cs<"c",12025>();
      var10000[10] = (String)Constants.cs<"c",12026>();
      var10000[11] = (String)Constants.cs<"c",12027>();
      var10000[12] = (String)Constants.cs<"c",12028>();
      var10000[13] = (String)Constants.cs<"c",12029>();
      var10000[14] = (String)Constants.cs<"c",12030>();
      var10000[15] = (String)Constants.cs<"c",12031>();
      var10000[16] = (String)Constants.cs<"c",12032>();
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4]);
            h[var4] = var5;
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               h[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     h[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",12033>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",12034>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",20863>(), 0L);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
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
               h[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",12035>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",20864>(), 0L);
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
                     h[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",12036>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",12037>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",12038>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",20865>(), 0L);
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
         if (var8 != 246 && var8 != 235 && var8 != 'A' && var8 != 'g') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'C') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'R') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 246) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 235) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'A') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",12039>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",12040>()))
            .append((String)Constants.cs<"c",12041>())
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
            (String)Constants.cs<"c",12042>() + (String)Constants.cs<"c",12043>() + var1 + (String)Constants.cs<"c",12044>() + var2.toString(), var5
         );
      }
   }
}
