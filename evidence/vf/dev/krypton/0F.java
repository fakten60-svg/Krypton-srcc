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

public enum 0F {
   public static final 0F 1;
   public static final 0F 7;
   public static final 0F 9;
   public static final 0F 2;
   private static final 0F[] 6;
   private static final long a = dev.krypton.d.a(-1406850040660729390L, 5188208234297029001L, MethodHandles.lookup().lookupClass()).a(20608175411394L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[19];
   private static final String[] f = new String[19];

   public static 0F _/* $VF was: 7*/(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.code.cfg.ExceptionRangeCFG.isCircular()" because "range" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.graphToStatement(DomHelper.java:84)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:203)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/0F.a J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 214 ]
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 4
      // 00b: invokestatic dev/krypton/14.0 ()Ljava/lang/String;
      // 00e: bipush -1
      // 00f: istore 5
      // 011: astore 3
      // 012: aload 4
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 215 ]
      // 017: lload 1
      // 018: invokedynamic ã (Ljava/lang/Object;JJ)I bsm=dev/krypton/0F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01d: aload 3
      // 01e: ifnonnull 11a
      // 021: lookupswitch 247 4 -2094913968 98 -1886647253 149 2076325 47 1152091445 200
      // 04c: invokestatic dev/krypton/0F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 04f: athrow
      // 050: aload 4
      // 052: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 14 ]
      // 054: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 216 ]
      // 057: lload 1
      // 058: lxor
      // 059: invokedynamic h (IJ)Ljava/lang/String; bsm=dev/krypton/0F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 217 ]
      // 061: lload 1
      // 062: invokedynamic ã (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/0F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: aload 3
      // 068: ifnonnull 11a
      // 06b: goto 072
      // 06e: invokestatic dev/krypton/0F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 071: athrow
      // 072: ifeq 118
      // 075: goto 07c
      // 078: invokestatic dev/krypton/0F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 07b: athrow
      // 07c: bipush 0
      // 07d: istore 5
      // 07f: aload 3
      // 080: ifnull 118
      // 083: aload 4
      // 085: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 15 ]
      // 087: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 218 ]
      // 08a: lload 1
      // 08b: lxor
      // 08c: invokedynamic h (IJ)Ljava/lang/String; bsm=dev/krypton/0F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 219 ]
      // 094: lload 1
      // 095: invokedynamic ã (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/0F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: aload 3
      // 09b: ifnonnull 11a
      // 09e: goto 0a5
      // 0a1: invokestatic dev/krypton/0F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a4: athrow
      // 0a5: ifeq 118
      // 0a8: goto 0af
      // 0ab: invokestatic dev/krypton/0F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ae: athrow
      // 0af: bipush 1
      // 0b0: istore 5
      // 0b2: aload 3
      // 0b3: ifnull 118
      // 0b6: aload 4
      // 0b8: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 16 ]
      // 0ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 220 ]
      // 0bd: lload 1
      // 0be: lxor
      // 0bf: invokedynamic h (IJ)Ljava/lang/String; bsm=dev/krypton/0F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 221 ]
      // 0c7: lload 1
      // 0c8: invokedynamic ã (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/0F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: aload 3
      // 0ce: ifnonnull 11a
      // 0d1: goto 0d8
      // 0d4: invokestatic dev/krypton/0F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d7: athrow
      // 0d8: ifeq 118
      // 0db: goto 0e2
      // 0de: invokestatic dev/krypton/0F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0e1: athrow
      // 0e2: bipush 2
      // 0e3: istore 5
      // 0e5: aload 3
      // 0e6: ifnull 118
      // 0e9: aload 4
      // 0eb: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 17 ]
      // 0ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 222 ]
      // 0f0: lload 1
      // 0f1: lxor
      // 0f2: invokedynamic h (IJ)Ljava/lang/String; bsm=dev/krypton/0F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 223 ]
      // 0fa: lload 1
      // 0fb: invokedynamic ã (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/0F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: aload 3
      // 101: ifnonnull 11a
      // 104: goto 10b
      // 107: invokestatic dev/krypton/0F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 10a: athrow
      // 10b: ifeq 118
      // 10e: goto 115
      // 111: invokestatic dev/krypton/0F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 114: athrow
      // 115: bipush 3
      // 116: istore 5
      // 118: iload 5
      // 11a: tableswitch 70 0 3 30 46 58 58
      // 138: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 224 ]
      // 13b: lload 1
      // 13c: invokedynamic E (JJ)Ldev/krypton/0F; bsm=dev/krypton/0F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: goto 169
      // 144: invokestatic dev/krypton/0F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 147: athrow
      // 148: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 225 ]
      // 14b: lload 1
      // 14c: invokedynamic E (JJ)Ldev/krypton/0F; bsm=dev/krypton/0F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: goto 169
      // 154: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 226 ]
      // 157: lload 1
      // 158: invokedynamic E (JJ)Ldev/krypton/0F; bsm=dev/krypton/0F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: goto 169
      // 160: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 227 ]
      // 163: lload 1
      // 164: invokedynamic E (JJ)Ldev/krypton/0F; bsm=dev/krypton/0F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169: areturn
   }

   @Override
   public String toString() {
      long var1 = a ^ (long)Constants.cl<"c",228>();

      try {
         switch (b<"ã">(this, (long)Constants.cl<"c",229>(), var1)) {
            case 1:
               return a<"h">((int)Constants.ci<"c",18>(), (long)Constants.cl<"c",230>() ^ var1);
            case 2:
               return a<"h">((int)Constants.ci<"c",19>(), (long)Constants.cl<"c",231>() ^ var1);
            case 3:
               return a<"h">((int)Constants.ci<"c",20>(), (long)Constants.cl<"c",232>() ^ var1);
         }
      } catch (2Q var3) {
         throw a(var3);
      }

      return a<"h">((int)Constants.ci<"c",21>(), (long)Constants.cl<"c",233>() ^ var1);
   }

   private static 0F[] _/* $VF was: 9*/() {
      long var0 = a ^ (long)Constants.cl<"c",234>();
      return new 0F[]{
         b<"E">((long)Constants.cl<"c",235>(), var0),
         b<"E">((long)Constants.cl<"c",236>(), var0),
         b<"E">((long)Constants.cl<"c",237>(), var0),
         b<"E">((long)Constants.cl<"c",238>(), var0)
      };
   }

   static {
      long var9 = a ^ 108880853057949L;
      a();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[10];
      int var5 = 0;
      String var4 = "¬\u0099'XT´\râS{\u001d¡èm\r\u0003\u0018£ÚÍÜ9\u0003Bjj°¦¾Óo\u0086X`i\u0017\u008e\u0000[¯Â\u0010+>Væö\u0085¡\u0004Ñ\u0095\u0090:ö~Í«\u0018TâBÞ\u0093L\u0013Y<ò^\u0089Ãà@$(Ö8\u0015¿éC+\u0010}\u008fa!\t\u0083`0)\u0001z(É/_¤\u00103Õ\u009d\u009b\u0000\\ý\u0083È\u0018\u0092æ¥ºó÷\u0010³\u008a\u0094W\u001f\u0000çXþÚ`îJ\u0018(t\u0010¶¡X3Aê#N|oêã\u0084\u008esä";
      int var6 = "¬\u0099'XT´\râS{\u001d¡èm\r\u0003\u0018£ÚÍÜ9\u0003Bjj°¦¾Óo\u0086X`i\u0017\u008e\u0000[¯Â\u0010+>Væö\u0085¡\u0004Ñ\u0095\u0090:ö~Í«\u0018TâBÞ\u0093L\u0013Y<ò^\u0089Ãà@$(Ö8\u0015¿éC+\u0010}\u008fa!\t\u0083`0)\u0001z(É/_¤\u00103Õ\u009d\u009b\u0000\\ý\u0083È\u0018\u0092æ¥ºó÷\u0010³\u008a\u0094W\u001f\u0000çXþÚ`îJ\u0018(t\u0010¶¡X3Aê#N|oêã\u0084\u008esä"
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
                     c = new String[10];
                     1 = new 0F();
                     7 = new 0F();
                     9 = new 0F();
                     2 = new 0F();
                     6 = b<"l">(2450855790860535915L, var9);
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

                  var4 = "ý¨µ\u0080úl\u0012íÑP\u0004épÓc%åHq\u009e\u009a;÷Ó\u0018Ôÿ_tf\u001a÷¬'À.Ð\u001c¥ÎºÆ\u0019gE«Pw$";
                  var6 = "ý¨µ\u0080úl\u0012íÑP\u0004épÓc%åHq\u009e\u009a;÷Ó\u0018Ôÿ_tf\u001a÷¬'À.Ð\u001c¥ÎºÆ\u0019gE«Pw$".length();
                  var3 = 24;
                  var12 = -1;
            }

            var13 = var4.substring(++var12, var12 + var3);
            var10001 = 0;
         }
      }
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
         if ((var5 = (int)Constants.ci<"c",22>() & var0[var4]) < 192) {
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
      int var5 = var0 ^ (int)(var1 & (long)Constants.cl<"c",239>()) ^ (int)Constants.ci<"c",23>();
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])d.get(var3);
            if (var4 == null) {
               var4 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",273>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",274>()),
                  new IvParameterSpec(new byte[8])
               };
               d.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException((String)Constants.cs<"c",275>(), var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = b[var5].getBytes((String)Constants.cs<"c",276>());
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
            (String)Constants.cs<"c",277>() + (String)Constants.cs<"c",278>() + var1 + (String)Constants.cs<"c",279>() + var2.toString(), var5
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
               case 0 -> 43;
               case 1 -> 9;
               case 2 -> 36;
               case 3 -> 46;
               case 4 -> 51;
               case 5 -> 21;
               case 6 -> 32;
               case 7 -> 14;
               case 8 -> 59;
               case 9 -> 44;
               case 10 -> 6;
               case 11 -> 15;
               case 12 -> 60;
               case 13 -> 7;
               case 14 -> 52;
               case 15 -> 42;
               case 16 -> 28;
               case 17 -> 47;
               case 18 -> 4;
               case 19 -> 19;
               case 20 -> 40;
               case 21 -> 49;
               case 22 -> 33;
               case 23 -> 54;
               case 24 -> 31;
               case 25 -> 55;
               case 26 -> 39;
               case 27 -> 29;
               case 28 -> 27;
               case 29 -> 10;
               case 30 -> 26;
               case 31 -> 50;
               case 32 -> 62;
               case 33 -> 56;
               case 34 -> 38;
               case 35 -> 8;
               case 36 -> 22;
               case 37 -> 41;
               case 38 -> 37;
               case 39 -> 58;
               case 40 -> 25;
               case 41 -> 1;
               case 42 -> 45;
               case 43 -> 12;
               case 44 -> 11;
               case 45 -> 30;
               case 46 -> 20;
               case 47 -> 16;
               case 48 -> 17;
               case 49 -> 23;
               case 50 -> 53;
               case 51 -> 2;
               case 52 -> 3;
               case 53 -> 34;
               case 54 -> 63;
               case 55 -> 35;
               case 56 -> 5;
               case 57 -> 18;
               case 58 -> 61;
               case 59 -> 57;
               case 60 -> 48;
               case 61 -> 13;
               case 62 -> 0;
               default -> 24;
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
      e[0] = (String)Constants.cs<"c",280>();
      var10000[1] = (String)Constants.cs<"c",281>();
      var10000[2] = int.class;
      f[2] = (String)Constants.cs<"c",282>();
      var10000[3] = (String)Constants.cs<"c",283>();
      var10000[4] = (String)Constants.cs<"c",284>();
      var10000[5] = (String)Constants.cs<"c",285>();
      var10000[6] = boolean.class;
      f[6] = (String)Constants.cs<"c",286>();
      var10000[7] = (String)Constants.cs<"c",287>();
      var10000[8] = (String)Constants.cs<"c",288>();
      var10000[9] = (String)Constants.cs<"c",289>();
      var10000[10] = (String)Constants.cs<"c",290>();
      var10000[11] = (String)Constants.cs<"c",291>();
      var10000[12] = (String)Constants.cs<"c",292>();
      var10000[13] = (String)Constants.cs<"c",293>();
      var10000[14] = (String)Constants.cs<"c",294>();
      var10000[15] = (String)Constants.cs<"c",295>();
      var10000[16] = (String)Constants.cs<"c",296>();
      var10000[17] = (String)Constants.cs<"c",297>();
      var10000[18] = (String)Constants.cs<"c",298>();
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

            if (var12.getName().equals((String)Constants.cs<"c",299>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",300>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",240>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",301>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",241>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",302>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",303>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",304>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",242>(), 0L);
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
         if (var8 != (int)Constants.ci<"c",24>() && var8 != 239 && var8 != 'E' && var8 != 202) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 227) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'l') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == (int)Constants.ci<"c",25>()) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 239) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'E') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",305>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",306>()))
            .append((String)Constants.cs<"c",307>())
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
            (String)Constants.cs<"c",308>() + (String)Constants.cs<"c",309>() + var1 + (String)Constants.cs<"c",310>() + var2.toString(), var5
         );
      }
   }
}
