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
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1299;
import net.minecraft.class_1799;
import net.minecraft.class_2248;

public class 98 implements 7J {
   private List 3;
   final List 4;
   private static final String[] a;
   private static final String[] b;
   private static final Map c = new HashMap(13);
   private static final Object[] d = new Object[44];
   private static final String[] e = new String[44];

   _8/* $VF was: 98*/(List var1) {
      this.4 = var1;
   }

   @Override
   public List _/* $VF was: 6*/(Object[] var1) {
      long var2 = (Long)var1[0];
      long var4 = (var2 ^ (long)Constants.cl<"c",47407>()) & (long)Constants.cl<"c",47408>();
      int var6 = 1Q.5();

      try {
         if (var6 == 0) {
            return b<"l">(this, (long)Constants.cl<"c",47414>(), var2);
         }

         if (b<"l">(this, (long)Constants.cl<"c",47409>(), var2) != null) {
            return b<"l">(this, (long)Constants.cl<"c",47414>(), var2);
         }
      } catch (2Q var8) {
         throw a(var8);
      }

      ArrayList var7 = new ArrayList(b<"S">(var4, (long)Constants.cl<"c",47410>(), var2));
      b<"o">(var7, b<"l">(this, (long)Constants.cl<"c",47411>(), var2), (long)Constants.cl<"c",47412>(), var2);
      b<"P">(this, var7, (long)Constants.cl<"c",47413>(), var2);
      return b<"l">(this, (long)Constants.cl<"c",47414>(), var2);
   }

   @Override
   public String _/* $VF was: 9*/(Object[] var1) {
      long var3 = (Long)var1[1];
      Object var2 = var1[0];
      int var5 = 1Q.3();

      label33: {
         try {
            if (var5 != 0) {
               return b<"o">(b<"o">((class_2248)var2, (long)Constants.cl<"c",47417>(), var3), (long)Constants.cl<"c",47418>(), var3);
            }

            if (var2 instanceof class_1299) {
               break label33;
            }
         } catch (2Q var7) {
            throw a(var7);
         }

         return b<"o">(b<"o">((class_2248)var2, (long)Constants.cl<"c",47417>(), var3), (long)Constants.cl<"c",47418>(), var3);
      }

      class_1299 var6 = (class_1299)var2;
      return b<"o">(b<"o">(var6, (long)Constants.cl<"c",47415>(), var3), (long)Constants.cl<"c",47416>(), var3);
   }

   @Override
   public class_1799 _/* $VF was: 8*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: astore 4
      // 06: dup
      // 07: bipush 0
      // 08: aaload
      // 09: checkcast java/lang/Long
      // 0c: invokevirtual java/lang/Long.longValue ()J
      // 0f: lstore 2
      // 10: pop
      // 11: invokestatic dev/krypton/1Q.3 ()I
      // 14: istore 5
      // 16: aload 4
      // 18: iload 5
      // 1a: ifne 33
      // 1d: instanceof net/minecraft/class_1299
      // 20: ifeq 67
      // 23: goto 2a
      // 26: invokestatic dev/krypton/98.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 29: athrow
      // 2a: aload 4
      // 2c: goto 33
      // 2f: invokestatic dev/krypton/98.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 32: athrow
      // 33: checkcast net/minecraft/class_1299
      // 36: astore 6
      // 38: new net/minecraft/class_1799
      // 3b: dup
      // 3c: aload 6
      // 3e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47419 ]
      // 41: lload 2
      // 42: invokedynamic à (JJ)Lnet/minecraft/class_1299; bsm=dev/krypton/98.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: if_acmpne 5a
      // 4a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47420 ]
      // 4d: lload 2
      // 4e: invokedynamic à (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/98.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: goto 63
      // 56: invokestatic dev/krypton/98.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 59: athrow
      // 5a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47421 ]
      // 5d: lload 2
      // 5e: invokedynamic à (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/98.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: invokespecial net/minecraft/class_1799.<init> (Lnet/minecraft/class_1935;)V
      // 66: areturn
      // 67: new net/minecraft/class_1799
      // 6a: dup
      // 6b: aload 4
      // 6d: checkcast net/minecraft/class_2248
      // 70: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47422 ]
      // 73: lload 2
      // 74: invokedynamic o (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/98.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: invokespecial net/minecraft/class_1799.<init> (Lnet/minecraft/class_1935;)V
      // 7c: areturn
   }

   @Override
   public String _/* $VF was: 0*/(long param1, Object param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: invokestatic dev/krypton/1Q.3 ()I
      // 03: istore 4
      // 05: aload 3
      // 06: iload 4
      // 08: ifne 20
      // 0b: instanceof net/minecraft/class_1299
      // 0e: ifeq 6a
      // 11: goto 18
      // 14: invokestatic dev/krypton/98.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 17: athrow
      // 18: aload 3
      // 19: goto 20
      // 1c: invokestatic dev/krypton/98.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1f: athrow
      // 20: checkcast net/minecraft/class_1299
      // 23: astore 5
      // 25: new java/lang/StringBuilder
      // 28: dup
      // 29: invokespecial java/lang/StringBuilder.<init> ()V
      // 2c: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5574 ]
      // 2e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47423 ]
      // 31: lload 1
      // 32: lxor
      // 33: invokedynamic w (IJ)Ljava/lang/String; bsm=dev/krypton/98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47424 ]
      // 3b: lload 1
      // 3c: invokedynamic o (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/98.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47425 ]
      // 44: lload 1
      // 45: invokedynamic à (JJ)Lnet/minecraft/class_7922; bsm=dev/krypton/98.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: aload 5
      // 4c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47426 ]
      // 4f: lload 1
      // 50: invokedynamic o (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2960; bsm=dev/krypton/98.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47427 ]
      // 58: lload 1
      // 59: invokedynamic o (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/98.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47428 ]
      // 61: lload 1
      // 62: invokedynamic o (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/98.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: goto 89
      // 6a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47429 ]
      // 6d: lload 1
      // 6e: invokedynamic à (JJ)Lnet/minecraft/class_7922; bsm=dev/krypton/98.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: aload 3
      // 74: checkcast net/minecraft/class_2248
      // 77: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47430 ]
      // 7a: lload 1
      // 7b: invokedynamic o (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2960; bsm=dev/krypton/98.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47431 ]
      // 83: lload 1
      // 84: invokedynamic o (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/98.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: areturn
   }

   @Override
   public Object _/* $VF was: 2*/(Object[] var1) {
      String var2 = (String)var1[1];
      long var3 = (Long)var1[0];
      int var5 = 1Q.3();

      label51: {
         try {
            int var10001 = var5;
            if (var3 <= (long)Constants.cl<"c",47432>()) {
               if (var5 != 0) {
                  return var2;
               }

               var10001 = (int)Constants.ci<"c",5575>();
            }

            if (b<"o">(var2, a<"w">(var10001, (long)Constants.cl<"c",47433>() ^ var3), (long)Constants.cl<"c",47434>(), var3)) {
               break label51;
            }
         } catch (2Q var8) {
            throw a(var8);
         }

         return b<"o">(
            b<"à">((long)Constants.cl<"c",47443>(), var3), b<"S">(var2, (long)Constants.cl<"c",47444>(), var3), (long)Constants.cl<"c",47445>(), var3
         );
      }

      class_1299 var6 = (class_1299)b<"o">(
         b<"à">((long)Constants.cl<"c",47435>(), var3),
         b<"S">(
            b<"o">(
               var2,
               b<"o">(a<"w">((int)Constants.ci<"c",5576>(), (long)Constants.cl<"c",47436>() ^ var3), (long)Constants.cl<"c",47437>(), var3),
               (long)Constants.cl<"c",47438>(),
               var3
            ),
            (long)Constants.cl<"c",47439>(),
            var3
         ),
         (long)Constants.cl<"c",47440>(),
         var3
      );

      try {
         if (b<"o">(b<"l">(this, (long)Constants.cl<"c",47441>(), var3), var6, (long)Constants.cl<"c",47442>(), var3)) {
            return var6;
         }
      } catch (2Q var7) {
         throw a(var7);
      }

      return null;
   }

   static {
      long var10000 = dev.krypton.d.a(-6263522117761355429L, 595016980567246660L, MethodHandles.lookup().lookupClass()).a(185589743638845L);
      a();
      long var0 = var10000 ^ 105603211601992L;
      Cipher var2;
      Cipher var12 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var12.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[2];
      int var7 = 0;
      String var6 = "Û&ÛÁG\u0012H\u007f0\u0010\fð'5\u00ad\u0091\u0010\u008eçú\u001bÙÀìhÿÑ©FK\u009e\u0006Û";
      int var8 = "Û&ÛÁG\u0012H\u007f0\u0010\fð'5\u00ad\u0091\u0010\u008eçú\u001bÙÀìhÿÑ©FK\u009e\u0006Û".length();
      char var5 = 16;
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var14 = a(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var14;
         if ((var4 += var5) >= var8) {
            a = var9;
            b = new String[2];
            return;
         }

         var5 = var6.charAt(var4);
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
         if ((var5 = (int)Constants.ci<"c",5577>() & var0[var4]) < 192) {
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
      int var5 = var0 ^ (int)(var1 & (long)Constants.cl<"c",47446>()) ^ (int)Constants.ci<"c",5578>();
      if (b[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])c.get(var3);
            if (var4 == null) {
               var4 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",29155>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",29156>()),
                  new IvParameterSpec(new byte[8])
               };
               c.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException((String)Constants.cs<"c",29157>(), var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = a[var5].getBytes((String)Constants.cs<"c",29158>());
         b[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return b[var5];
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
            (String)Constants.cs<"c",29159>() + (String)Constants.cs<"c",29160>() + var1 + (String)Constants.cs<"c",29161>() + var2.toString(), var5
         );
      }
   }

   private static int a(long var0, long var2) {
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
               case 0 -> 14;
               case 1 -> 23;
               case 2 -> 54;
               case 3 -> 63;
               case 4 -> 30;
               case 5 -> 6;
               case 6 -> 57;
               case 7 -> 18;
               case 8 -> 12;
               case 9 -> 62;
               case 10 -> 38;
               case 11 -> 0;
               case 12 -> 35;
               case 13 -> 55;
               case 14 -> 36;
               case 15 -> 58;
               case 16 -> 48;
               case 17 -> 39;
               case 18 -> 22;
               case 19 -> 37;
               case 20 -> 28;
               case 21 -> 45;
               case 22 -> 52;
               case 23 -> 2;
               case 24 -> 40;
               case 25 -> 24;
               case 26 -> 32;
               case 27 -> 3;
               case 28 -> 42;
               case 29 -> 16;
               case 30 -> 34;
               case 31 -> 61;
               case 32 -> 20;
               case 33 -> 56;
               case 34 -> 4;
               case 35 -> 59;
               case 36 -> 1;
               case 37 -> 17;
               case 38 -> 49;
               case 39 -> 19;
               case 40 -> 53;
               case 41 -> 15;
               case 42 -> 21;
               case 43 -> 7;
               case 44 -> 50;
               case 45 -> 26;
               case 46 -> 25;
               case 47 -> 8;
               case 48 -> 47;
               case 49 -> 51;
               case 50 -> 33;
               case 51 -> 43;
               case 52 -> 27;
               case 53 -> 5;
               case 54 -> 46;
               case 55 -> 44;
               case 56 -> 11;
               case 57 -> 31;
               case 58 -> 10;
               case 59 -> 9;
               case 60 -> 29;
               case 61 -> 60;
               case 62 -> 41;
               default -> 13;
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

   private static void a() {
      Object[] var10000 = d;
      d[0] = (String)Constants.cs<"c",29162>();
      var10000[1] = (String)Constants.cs<"c",29163>();
      var10000[2] = (String)Constants.cs<"c",29164>();
      var10000[3] = (String)Constants.cs<"c",29165>();
      var10000[4] = (String)Constants.cs<"c",29166>();
      var10000[5] = (String)Constants.cs<"c",29167>();
      var10000[6] = (String)Constants.cs<"c",29168>();
      var10000[7] = (String)Constants.cs<"c",29169>();
      var10000[8] = (String)Constants.cs<"c",29170>();
      var10000[9] = (String)Constants.cs<"c",29171>();
      var10000[10] = (String)Constants.cs<"c",29172>();
      var10000[11] = int.class;
      e[11] = (String)Constants.cs<"c",29173>();
      var10000[12] = (String)Constants.cs<"c",29174>();
      var10000[13] = boolean.class;
      e[13] = (String)Constants.cs<"c",29175>();
      var10000[14] = (String)Constants.cs<"c",29176>();
      var10000[15] = (String)Constants.cs<"c",29177>();
      var10000[16] = (String)Constants.cs<"c",29178>();
      var10000[17] = long.class;
      e[17] = (String)Constants.cs<"c",29179>();
      var10000[18] = (String)Constants.cs<"c",29180>();
      var10000[19] = (String)Constants.cs<"c",29181>();
      var10000[20] = (String)Constants.cs<"c",29182>();
      var10000[21] = (String)Constants.cs<"c",29183>();
      var10000[22] = (String)Constants.cs<"c",29184>();
      var10000[23] = (String)Constants.cs<"c",29185>();
      var10000[24] = (String)Constants.cs<"c",29186>();
      var10000[25] = (String)Constants.cs<"c",29187>();
      var10000[26] = (String)Constants.cs<"c",29188>();
      var10000[27] = (String)Constants.cs<"c",29189>();
      var10000[28] = (String)Constants.cs<"c",29190>();
      var10000[29] = (String)Constants.cs<"c",29191>();
      var10000[30] = (String)Constants.cs<"c",29192>();
      var10000[31] = (String)Constants.cs<"c",29193>();
      var10000[32] = (String)Constants.cs<"c",29194>();
      var10000[33] = (String)Constants.cs<"c",29195>();
      var10000[34] = (String)Constants.cs<"c",29196>();
      var10000[35] = (String)Constants.cs<"c",29197>();
      var10000[36] = (String)Constants.cs<"c",29198>();
      var10000[37] = (String)Constants.cs<"c",29199>();
      var10000[38] = (String)Constants.cs<"c",29200>();
      var10000[39] = (String)Constants.cs<"c",29201>();
      var10000[40] = (String)Constants.cs<"c",29202>();
      var10000[41] = (String)Constants.cs<"c",29203>();
      var10000[42] = (String)Constants.cs<"c",29204>();
      var10000[43] = (String)Constants.cs<"c",29205>();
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

            if (var12.getName().equals((String)Constants.cs<"c",29206>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",29207>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",47447>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",29208>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",47448>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",29209>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",29210>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",29211>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",47449>(), 0L);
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
         if (var8 != 'l' && var8 != 'P' && var8 != 224 && var8 != 181) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'o') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'S') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'l') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'P') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 224) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",29212>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",29213>()))
            .append((String)Constants.cs<"c",29214>())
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
            (String)Constants.cs<"c",29215>() + (String)Constants.cs<"c",29216>() + var1 + (String)Constants.cs<"c",29217>() + var2.toString(), var5
         );
      }
   }
}
