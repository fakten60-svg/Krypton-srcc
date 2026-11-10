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
import java.util.function.Supplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_2248;
import net.minecraft.class_7922;

public class 0B {
   private static final String 9;
   private static String[] 1;
   private static final long a = d.a(2941069462591644823L, 4663629409974906719L, MethodHandles.lookup().lookupClass()).a(131509391144277L);
   private static final Object[] b = new Object[46];
   private static final String[] c = new String[46];

   private _B/* $VF was: 0B*/() {
   }

   public static 7J _/* $VF was: 1*/(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",135>()) & (long)Constants.cl<"c",136>();
      return a<"M">(new Object[]{null, var3}, (long)Constants.cl<"c",137>(), var1);
   }

   public static 7J _/* $VF was: 8*/(Object[] var0) {
      long var1 = (Long)var0[1];
      List var3 = (List)var0[0];
      var1 = a ^ var1;
      long var4 = (var1 ^ (long)Constants.cl<"c",138>()) & (long)Constants.cl<"c",139>();
      long var10001 = (var1 ^ (long)Constants.cl<"c",140>()) & (long)Constants.cl<"c",141>();
      int var6 = (int)(var10001 >>> 32);
      int var7 = (int)(var10001 << 32 >>> 48);
      int var8 = (int)(var10001 << 48 >>> 48);
      long var9 = (var1 ^ (long)Constants.cl<"c",142>()) & (long)Constants.cl<"c",143>();

      9Q var10000;
      class_7922 var10002;
      Supplier var10003;
      label17: {
         try {
            var10000 = new 9Q;
            var13 = var10000;
            var10002 = a<"£">((long)Constants.cl<"c",144>(), var1);
            if (var3 != null) {
               var10003 = 0B::0;
               break label17;
            }
         } catch (2Q var11) {
            throw a(var11);
         }

         var10003 = 0B::5;
      }

      var13./* $VF: Unable to resugar constructor */<init>(var10002, var10003, 0B::6, 0B::5);
      return var10000;
   }

   public static 7J _/* $VF was: 2*/(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      List var3 = a<"M">(a<"£">((long)Constants.cl<"c",145>(), var1), a<"£">((long)Constants.cl<"c",146>(), var1), (long)Constants.cl<"c",147>(), var1);
      return new 98(var3);
   }

   public static 7J _/* $VF was: 5*/(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",148>()) & (long)Constants.cl<"c",149>();
      return a<"M">(new Object[]{var3, null}, (long)Constants.cl<"c",150>(), var1);
   }

   public static 7J _/* $VF was: 4*/(Object[] var0) {
      List var1 = (List)var0[1];
      long var2 = (Long)var0[0];
      var2 = a ^ var2;
      long var4 = (var2 ^ (long)Constants.cl<"c",151>()) & (long)Constants.cl<"c",152>();
      long var6 = (var2 ^ (long)Constants.cl<"c",153>()) & (long)Constants.cl<"c",154>();

      9Q var10000;
      9Q var10001;
      class_7922 var10002;
      Supplier var10003;
      label17: {
         try {
            var10000 = new 9Q;
            var10001 = var10000;
            var10002 = a<"£">((long)Constants.cl<"c",155>(), var2);
            if (var1 != null) {
               var10003 = 0B::0;
               break label17;
            }
         } catch (2Q var8) {
            throw a(var8);
         }

         var10003 = 0B::9;
      }

      var10001./* $VF: Unable to resugar constructor */<init>(var10002, var10003, 0B::9, class_1799::new);
      return var10000;
   }

   public static 7J _/* $VF was: 7*/(Object[] var0) {
      return new 2w();
   }

   public static 7J _/* $VF was: 9*/(Object[] var0) {
      return new 4u();
   }

   private static List _/* $VF was: 5*/(long var0) {
      var0 = a ^ var0;
      long var2 = (var0 ^ (long)Constants.cl<"c",156>()) & (long)Constants.cl<"c",157>();
      ArrayList var4 = new ArrayList();
      a<"Û">(a<"£">((long)Constants.cl<"c",158>(), var0), 0B::5, (long)Constants.cl<"c",159>(), var0);
      return var4;
   }

   private static void _/* $VF was: 5*/(long param0, List param2, class_2248 param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.code.cfg.ExceptionRangeCFG.isCircular()" because "range" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.graphToStatement(DomHelper.java:84)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:203)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/0B.a J
      // 003: lload 0
      // 004: lxor
      // 005: lstore 0
      // 006: invokestatic dev/krypton/1Q.3 ()I
      // 009: istore 4
      // 00b: aload 3
      // 00c: iload 4
      // 00e: ifne 02c
      // 011: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 160 ]
      // 014: lload 0
      // 015: invokedynamic £ (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/0B.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: if_acmpeq 11d
      // 01d: goto 024
      // 020: invokestatic dev/krypton/0B.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 023: athrow
      // 024: aload 3
      // 025: goto 02c
      // 028: invokestatic dev/krypton/0B.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 02b: athrow
      // 02c: iload 4
      // 02e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 161 ]
      // 031: lload 0
      // 032: lcmp
      // 033: iflt 056
      // 036: ifne 054
      // 039: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 162 ]
      // 03c: lload 0
      // 03d: invokedynamic £ (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/0B.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: if_acmpeq 11d
      // 045: goto 04c
      // 048: invokestatic dev/krypton/0B.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 04b: athrow
      // 04c: aload 3
      // 04d: goto 054
      // 050: invokestatic dev/krypton/0B.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 053: athrow
      // 054: iload 4
      // 056: lload 0
      // 057: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 163 ]
      // 05a: lcmp
      // 05b: ifgt 07e
      // 05e: ifne 07c
      // 061: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 164 ]
      // 064: lload 0
      // 065: invokedynamic £ (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/0B.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: if_acmpeq 11d
      // 06d: goto 074
      // 070: invokestatic dev/krypton/0B.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 073: athrow
      // 074: aload 3
      // 075: goto 07c
      // 078: invokestatic dev/krypton/0B.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 07b: athrow
      // 07c: iload 4
      // 07e: lload 0
      // 07f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 165 ]
      // 082: lcmp
      // 083: ifge 0a6
      // 086: ifne 0a4
      // 089: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 166 ]
      // 08c: lload 0
      // 08d: invokedynamic £ (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/0B.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: if_acmpeq 11d
      // 095: goto 09c
      // 098: invokestatic dev/krypton/0B.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 09b: athrow
      // 09c: aload 3
      // 09d: goto 0a4
      // 0a0: invokestatic dev/krypton/0B.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0a3: athrow
      // 0a4: iload 4
      // 0a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 167 ]
      // 0a9: lload 0
      // 0aa: lcmp
      // 0ab: iflt 0ce
      // 0ae: ifne 0cc
      // 0b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 168 ]
      // 0b4: lload 0
      // 0b5: invokedynamic £ (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/0B.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: if_acmpeq 11d
      // 0bd: goto 0c4
      // 0c0: invokestatic dev/krypton/0B.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0c3: athrow
      // 0c4: aload 3
      // 0c5: goto 0cc
      // 0c8: invokestatic dev/krypton/0B.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0cb: athrow
      // 0cc: iload 4
      // 0ce: lload 0
      // 0cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 169 ]
      // 0d2: lcmp
      // 0d3: ifgt 0f6
      // 0d6: ifne 0f4
      // 0d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 170 ]
      // 0dc: lload 0
      // 0dd: invokedynamic £ (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/0B.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: if_acmpeq 11d
      // 0e5: goto 0ec
      // 0e8: invokestatic dev/krypton/0B.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0eb: athrow
      // 0ec: aload 3
      // 0ed: goto 0f4
      // 0f0: invokestatic dev/krypton/0B.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0f3: athrow
      // 0f4: iload 4
      // 0f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 171 ]
      // 0f9: lload 0
      // 0fa: lcmp
      // 0fb: ifle 125
      // 0fe: ifne 123
      // 101: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 172 ]
      // 104: lload 0
      // 105: invokedynamic Û (Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/0B.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 173 ]
      // 10d: lload 0
      // 10e: invokedynamic Û (Ljava/lang/Object;JJ)Z bsm=dev/krypton/0B.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: ifeq 122
      // 116: goto 11d
      // 119: invokestatic dev/krypton/0B.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 11c: athrow
      // 11d: return
      // 11e: invokestatic dev/krypton/0B.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 121: athrow
      // 122: aload 3
      // 123: iload 4
      // 125: ifne 143
      // 128: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 174 ]
      // 12b: lload 0
      // 12c: invokedynamic Û (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/0B.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: ifnull 17d
      // 134: goto 13b
      // 137: invokestatic dev/krypton/0B.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 13a: athrow
      // 13b: aload 3
      // 13c: goto 143
      // 13f: invokestatic dev/krypton/0B.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 142: athrow
      // 143: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 175 ]
      // 146: lload 0
      // 147: invokedynamic Û (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/0B.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 176 ]
      // 14f: lload 0
      // 150: invokedynamic Û (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/0B.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 177 ]
      // 158: lload 0
      // 159: invokedynamic Û (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/0B.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 178 ]
      // 161: lload 0
      // 162: invokedynamic £ (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/0B.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167: if_acmpeq 17d
      // 16a: aload 2
      // 16b: aload 3
      // 16c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 179 ]
      // 16f: lload 0
      // 170: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/0B.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 175: pop
      // 176: goto 17d
      // 179: invokestatic dev/krypton/0B.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 17c: athrow
      // 17d: goto 182
      // 180: astore 5
      // 182: return
   }

   private static String _/* $VF was: 9*/(long var0, class_1792 var2) {
      var0 = a ^ var0;
      return a<"Û">(a<"Û">(var2, (long)Constants.cl<"c",180>(), var0), (long)Constants.cl<"c",181>(), var0);
   }

   private static List _/* $VF was: 9*/(long var0) {
      var0 = a ^ var0;
      long var2 = (var0 ^ (long)Constants.cl<"c",182>()) & (long)Constants.cl<"c",183>();
      ArrayList var4 = new ArrayList();
      a<"Û">(a<"£">((long)Constants.cl<"c",184>(), var0), 0B::4, (long)Constants.cl<"c",185>(), var0);
      return var4;
   }

   private static void _/* $VF was: 4*/(long var0, List var2, class_1792 var3) {
      var0 = a ^ var0;

      try {
         if (var3 != a<"£">((long)Constants.cl<"c",186>(), var0)) {
            a<"Û">(var2, var3, (long)Constants.cl<"c",187>(), var0);
         }
      } catch (2Q var4) {
         throw a(var4);
      }
   }

   private static class_1799 _/* $VF was: 5*/(long var0, class_2248 var2) {
      var0 = a ^ var0;
      return new class_1799(a<"Û">(var2, (long)Constants.cl<"c",188>(), var0));
   }

   private static String _/* $VF was: 6*/(int var0, char var1, short var2, class_2248 var3) {
      long var4 = ((long)var0 << 32 | (long)var1 << 48 >>> 32 | (long)var2 << 48 >>> 48) ^ a;
      return a<"Û">(a<"Û">(var3, (long)Constants.cl<"c",189>(), var4), (long)Constants.cl<"c",190>(), var4);
   }

   private static List _/* $VF was: 0*/(List var0) {
      return var0;
   }

   public static void _/* $VF was: 6*/(String[] var0) {
      1 = var0;
   }

   public static String[] _/* $VF was: 0*/() {
      return 1;
   }

   static {
      a();
      String[] var10000 = new String[2];
      long var0 = a ^ 26501915655329L;
      6(var10000);
      Cipher var2;
      Cipher var5 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var5.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("ÒÍ\u0000o|\u0096\u001b\u000b".getBytes("ISO-8859-1"));
      String var6 = a(var4).intern();
      byte var10001 = -1;
      9 = var6;
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = (int)Constants.ci<"c",12>() & var0[var4]) < 192) {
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
               case 0 -> 25;
               case 1 -> 44;
               case 2 -> 11;
               case 3 -> 2;
               case 4 -> 30;
               case 5 -> 40;
               case 6 -> 12;
               case 7 -> 39;
               case 8 -> 46;
               case 9 -> 4;
               case 10 -> 52;
               case 11 -> 61;
               case 12 -> 35;
               case 13 -> 57;
               case 14 -> 26;
               case 15 -> 49;
               case 16 -> 20;
               case 17 -> 16;
               case 18 -> 45;
               case 19 -> 34;
               case 20 -> 60;
               case 21 -> 17;
               case 22 -> 0;
               case 23 -> 59;
               case 24 -> 43;
               case 25 -> 14;
               case 26 -> 38;
               case 27 -> 7;
               case 28 -> 32;
               case 29 -> 62;
               case 30 -> 31;
               case 31 -> 21;
               case 32 -> 23;
               case 33 -> 36;
               case 34 -> 3;
               case 35 -> 29;
               case 36 -> 53;
               case 37 -> 1;
               case 38 -> 47;
               case 39 -> 41;
               case 40 -> 28;
               case 41 -> 5;
               case 42 -> 37;
               case 43 -> 27;
               case 44 -> 15;
               case 45 -> 55;
               case 46 -> 56;
               case 47 -> 48;
               case 48 -> 9;
               case 49 -> 18;
               case 50 -> 51;
               case 51 -> 33;
               case 52 -> 54;
               case 53 -> 13;
               case 54 -> 63;
               case 55 -> 19;
               case 56 -> 6;
               case 57 -> 42;
               case 58 -> 50;
               case 59 -> 8;
               case 60 -> 58;
               case 61 -> 22;
               case 62 -> 10;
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

            c[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      Object[] var10000 = b;
      b[0] = (String)Constants.cs<"c",173>();
      var10000[1] = (String)Constants.cs<"c",174>();
      var10000[2] = (String)Constants.cs<"c",175>();
      var10000[3] = void.class;
      c[3] = (String)Constants.cs<"c",176>();
      var10000[4] = (String)Constants.cs<"c",177>();
      var10000[5] = (String)Constants.cs<"c",178>();
      var10000[6] = (String)Constants.cs<"c",179>();
      var10000[7] = (String)Constants.cs<"c",180>();
      var10000[8] = (String)Constants.cs<"c",181>();
      var10000[9] = (String)Constants.cs<"c",182>();
      var10000[10] = (String)Constants.cs<"c",183>();
      var10000[11] = (String)Constants.cs<"c",184>();
      var10000[12] = boolean.class;
      c[12] = (String)Constants.cs<"c",185>();
      var10000[13] = (String)Constants.cs<"c",186>();
      var10000[14] = (String)Constants.cs<"c",187>();
      var10000[15] = (String)Constants.cs<"c",188>();
      var10000[16] = (String)Constants.cs<"c",189>();
      var10000[17] = (String)Constants.cs<"c",190>();
      var10000[18] = (String)Constants.cs<"c",191>();
      var10000[19] = (String)Constants.cs<"c",192>();
      var10000[20] = (String)Constants.cs<"c",193>();
      var10000[21] = (String)Constants.cs<"c",194>();
      var10000[22] = (String)Constants.cs<"c",195>();
      var10000[23] = (String)Constants.cs<"c",196>();
      var10000[24] = (String)Constants.cs<"c",197>();
      var10000[25] = (String)Constants.cs<"c",198>();
      var10000[26] = (String)Constants.cs<"c",199>();
      var10000[27] = (String)Constants.cs<"c",200>();
      var10000[28] = (String)Constants.cs<"c",201>();
      var10000[29] = (String)Constants.cs<"c",202>();
      var10000[30] = (String)Constants.cs<"c",203>();
      var10000[31] = (String)Constants.cs<"c",204>();
      var10000[32] = (String)Constants.cs<"c",205>();
      var10000[33] = (String)Constants.cs<"c",206>();
      var10000[34] = (String)Constants.cs<"c",207>();
      var10000[35] = (String)Constants.cs<"c",208>();
      var10000[36] = (String)Constants.cs<"c",209>();
      var10000[37] = (String)Constants.cs<"c",210>();
      var10000[38] = (String)Constants.cs<"c",211>();
      var10000[39] = (String)Constants.cs<"c",212>();
      var10000[40] = (String)Constants.cs<"c",213>();
      var10000[41] = (String)Constants.cs<"c",214>();
      var10000[42] = (String)Constants.cs<"c",215>();
      var10000[43] = (String)Constants.cs<"c",216>();
      var10000[44] = (String)Constants.cs<"c",217>();
      var10000[45] = (String)Constants.cs<"c",218>();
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

            if (var12.getName().equals((String)Constants.cs<"c",219>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",220>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",191>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",221>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",192>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",222>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",223>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",224>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",193>(), 0L);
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
         if (var8 != 'd' && var8 != 'X' && var8 != 163 && var8 != 195) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 219) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'M') {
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
            } else if (var8 == 'X') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 163) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",225>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",226>()))
            .append((String)Constants.cs<"c",227>())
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
            (String)Constants.cs<"c",228>() + (String)Constants.cs<"c",229>() + var1 + (String)Constants.cs<"c",230>() + var2.toString(), var5
         );
      }
   }
}
