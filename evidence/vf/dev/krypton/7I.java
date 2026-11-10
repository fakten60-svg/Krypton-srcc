package dev.krypton;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class 7I {
   private static final long a = dev.krypton.d.a(-3387982713621719447L, 1674055698591464947L, MethodHandles.lookup().lookupClass()).a(93690047215965L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;
   private static final Object[] h = new Object[115];
   private static final String[] i = new String[115];

   public static byte[] _/* $VF was: 3*/(Object[] var0) {
      long var1 = (Long)var0[1];
      InputStream var3 = (InputStream)var0[0];
      var1 = a ^ var1;
      String var4 = 14.0();

      try {
         InputStream var5 = var3;

         byte[] var6;
         try {
            var6 = c<"µ">(var3, (long)Constants.cl<"c",43230>(), var1);
         } catch (Throwable var10) {
            try {
               if (var4 != null || var5 == null) {
                  throw var10;
               }
            } catch (Throwable var9) {
               throw a(var9);
            }

            try {
               c<"µ">(var5, (long)Constants.cl<"c",43232>(), var1);
            } catch (Throwable var8) {
               c<"µ">(var10, var8, (long)Constants.cl<"c",43233>(), var1);
            }

            throw var10;
         }

         InputStream var10000;
         label48: {
            try {
               var10000 = var5;
               if (var4 != null) {
                  break label48;
               }

               if (var5 == null) {
                  return var6;
               }
            } catch (Throwable var11) {
               throw a(var11);
            }

            var10000 = var3;
         }

         c<"µ">(var10000, (long)Constants.cl<"c",43231>(), var1);
         return var6;
      } catch (Exception var12) {
         c<"µ">(
            c<"M">((long)Constants.cl<"c",43234>(), var1),
            c<"µ">(
               c<"µ">(
                  c<"µ">(
                     new StringBuilder(), a<"j">((int)Constants.ci<"c",5129>(), (long)Constants.cl<"c",43235>() ^ var1), (long)Constants.cl<"c",43236>(), var1
                  ),
                  c<"µ">(var12, (long)Constants.cl<"c",43237>(), var1),
                  (long)Constants.cl<"c",43238>(),
                  var1
               ),
               (long)Constants.cl<"c",43239>(),
               var1
            ),
            (long)Constants.cl<"c",43240>(),
            var1
         );
         return new byte[0];
      }
   }

   public static 2O _/* $VF was: 3*/(Object[] var0) {
      File var3 = (File)var0[1];
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      long var4 = (var1 ^ (long)Constants.cl<"c",43241>()) & (long)Constants.cl<"c",43242>();
      long var6 = (var1 ^ (long)Constants.cl<"c",43243>()) & (long)Constants.cl<"c",43244>();
      return c<"q">(new Object[]{var4, c<"q">(new Object[]{var3, var6}, (long)Constants.cl<"c",43245>(), var1)}, (long)Constants.cl<"c",43246>(), var1);
   }

   public static 2O _/* $VF was: 2*/(Object[] var0) {
      String var1 = (String)var0[0];
      long var2 = (Long)var0[1];
      var2 = a ^ var2;
      long var4 = (var2 ^ (long)Constants.cl<"c",43247>()) & (long)Constants.cl<"c",43248>();
      long var6 = (var2 ^ (long)Constants.cl<"c",43249>()) & (long)Constants.cl<"c",43250>();
      return c<"q">(new Object[]{var4, c<"q">(new Object[]{var6, var1}, (long)Constants.cl<"c",43251>(), var2)}, (long)Constants.cl<"c",43252>(), var2);
   }

   public static 2O _/* $VF was: 8*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.code.cfg.ExceptionRangeCFG.isCircular()" because "range" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.graphToStatement(DomHelper.java:84)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:203)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/io/InputStream
      // 007: astore 1
      // 008: dup
      // 009: bipush 0
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 2
      // 012: pop
      // 013: getstatic dev/krypton/7I.a J
      // 016: lload 2
      // 017: lxor
      // 018: lstore 2
      // 019: lload 2
      // 01a: dup2
      // 01b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43253 ]
      // 01e: lxor
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43254 ]
      // 022: land
      // 023: lstore 4
      // 025: pop2
      // 026: invokestatic dev/krypton/14.0 ()Ljava/lang/String;
      // 029: astore 6
      // 02b: aload 1
      // 02c: aload 6
      // 02e: ifnonnull 042
      // 031: ifnonnull 041
      // 034: goto 03b
      // 037: invokestatic dev/krypton/7I.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 03a: athrow
      // 03b: aconst_null
      // 03c: areturn
      // 03d: invokestatic dev/krypton/7I.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 040: athrow
      // 041: aload 1
      // 042: lload 4
      // 044: bipush 2
      // 045: anewarray 4
      // 048: dup_x2
      // 049: dup_x2
      // 04a: pop
      // 04b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 04e: bipush 1
      // 04f: swap
      // 050: aastore
      // 051: dup_x1
      // 052: swap
      // 053: bipush 0
      // 054: swap
      // 055: aastore
      // 056: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43255 ]
      // 059: lload 2
      // 05a: invokedynamic q (Ljava/lang/Object;JJ)[B bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: astore 7
      // 061: aload 7
      // 063: lload 2
      // 064: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43256 ]
      // 067: lcmp
      // 068: ifgt 084
      // 06b: aload 6
      // 06d: ifnonnull 084
      // 070: arraylength
      // 071: bipush 5
      // 072: if_icmpge 082
      // 075: goto 07c
      // 078: invokestatic dev/krypton/7I.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 07b: athrow
      // 07c: aconst_null
      // 07d: areturn
      // 07e: invokestatic dev/krypton/7I.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 081: athrow
      // 082: aload 7
      // 084: aload 6
      // 086: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43257 ]
      // 089: lload 2
      // 08a: lcmp
      // 08b: iflt 0a8
      // 08e: ifnonnull 0a6
      // 091: bipush 0
      // 092: baload
      // 093: ifne 116
      // 096: goto 09d
      // 099: invokestatic dev/krypton/7I.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 09c: athrow
      // 09d: aload 7
      // 09f: goto 0a6
      // 0a2: invokestatic dev/krypton/7I.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0a5: athrow
      // 0a6: aload 6
      // 0a8: ifnonnull 0c1
      // 0ab: bipush 1
      // 0ac: baload
      // 0ad: bipush 1
      // 0ae: if_icmpne 116
      // 0b1: goto 0b8
      // 0b4: invokestatic dev/krypton/7I.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0b7: athrow
      // 0b8: aload 7
      // 0ba: goto 0c1
      // 0bd: invokestatic dev/krypton/7I.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0c0: athrow
      // 0c1: bipush 2
      // 0c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43258 ]
      // 0c5: lload 2
      // 0c6: lcmp
      // 0c7: ifle 0f8
      // 0ca: aload 6
      // 0cc: ifnonnull 0f8
      // 0cf: baload
      // 0d0: ifne 116
      // 0d3: goto 0da
      // 0d6: invokestatic dev/krypton/7I.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0d9: athrow
      // 0da: aload 7
      // 0dc: lload 2
      // 0dd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43259 ]
      // 0e0: lcmp
      // 0e1: ifgt 105
      // 0e4: aload 6
      // 0e6: ifnonnull 105
      // 0e9: goto 0f0
      // 0ec: invokestatic dev/krypton/7I.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0ef: athrow
      // 0f0: bipush 3
      // 0f1: goto 0f8
      // 0f4: invokestatic dev/krypton/7I.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0f7: athrow
      // 0f8: baload
      // 0f9: ifne 116
      // 0fc: aload 7
      // 0fe: goto 105
      // 101: invokestatic dev/krypton/7I.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 104: athrow
      // 105: aload 6
      // 107: ifnonnull 11e
      // 10a: bipush 4
      // 10b: baload
      // 10c: ifeq 11c
      // 10f: goto 116
      // 112: invokestatic dev/krypton/7I.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 115: athrow
      // 116: aconst_null
      // 117: areturn
      // 118: invokestatic dev/krypton/7I.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 11b: athrow
      // 11c: aload 7
      // 11e: arraylength
      // 11f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43260 ]
      // 122: lload 2
      // 123: invokedynamic q (IJJ)Ljava/nio/ByteBuffer; bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: aload 7
      // 12a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43261 ]
      // 12d: lload 2
      // 12e: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/nio/ByteBuffer; bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43262 ]
      // 136: lload 2
      // 137: invokedynamic µ (Ljava/lang/Object;JJ)Ljava/nio/ByteBuffer; bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: astore 8
      // 13e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43263 ]
      // 141: lload 2
      // 142: invokedynamic q (JJ)Lorg/lwjgl/stb/STBTTFontinfo; bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: astore 9
      // 149: aload 9
      // 14b: aload 6
      // 14d: ifnonnull 16d
      // 150: aload 8
      // 152: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43264 ]
      // 155: lload 2
      // 156: invokedynamic q (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: ifne 16b
      // 15e: goto 165
      // 161: invokestatic dev/krypton/7I.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 164: athrow
      // 165: aconst_null
      // 166: areturn
      // 167: invokestatic dev/krypton/7I.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 16a: athrow
      // 16b: aload 9
      // 16d: bipush 3
      // 16e: bipush 1
      // 16f: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5130 ]
      // 171: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43265 ]
      // 174: lload 2
      // 175: lxor
      // 176: invokedynamic l (IJ)I bsm=dev/krypton/7I.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: bipush 1
      // 17c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43266 ]
      // 17f: lload 2
      // 180: invokedynamic q (Ljava/lang/Object;IIIIJJ)Ljava/nio/ByteBuffer; bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: astore 10
      // 187: aload 9
      // 189: bipush 3
      // 18a: bipush 1
      // 18b: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5131 ]
      // 18d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43267 ]
      // 190: lload 2
      // 191: lxor
      // 192: invokedynamic l (IJ)I bsm=dev/krypton/7I.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197: bipush 2
      // 198: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43268 ]
      // 19b: lload 2
      // 19c: invokedynamic q (Ljava/lang/Object;IIIIJJ)Ljava/nio/ByteBuffer; bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a1: astore 11
      // 1a3: aload 11
      // 1a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43269 ]
      // 1a8: lload 2
      // 1a9: lcmp
      // 1aa: iflt 1be
      // 1ad: aload 6
      // 1af: ifnonnull 1be
      // 1b2: ifnull 1c1
      // 1b5: goto 1bc
      // 1b8: invokestatic dev/krypton/7I.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1bb: athrow
      // 1bc: aload 10
      // 1be: ifnonnull 1c7
      // 1c1: aconst_null
      // 1c2: areturn
      // 1c3: invokestatic dev/krypton/7I.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1c6: athrow
      // 1c7: new dev/krypton/2O
      // 1ca: dup
      // 1cb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43270 ]
      // 1ce: lload 2
      // 1cf: invokedynamic M (JJ)Ljava/nio/charset/Charset; bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d4: aload 10
      // 1d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43271 ]
      // 1d9: lload 2
      // 1da: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/nio/CharBuffer; bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43272 ]
      // 1e2: lload 2
      // 1e3: invokedynamic µ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43273 ]
      // 1eb: lload 2
      // 1ec: invokedynamic M (JJ)Ljava/nio/charset/Charset; bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f1: aload 11
      // 1f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43274 ]
      // 1f6: lload 2
      // 1f7: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/nio/CharBuffer; bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43275 ]
      // 1ff: lload 2
      // 200: invokedynamic µ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 205: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43276 ]
      // 208: lload 2
      // 209: invokedynamic q (Ljava/lang/Object;JJ)Ldev/krypton/0F; bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20e: invokespecial dev/krypton/2O.<init> (Ljava/lang/String;Ldev/krypton/0F;)V
      // 211: areturn
   }

   public static Set _/* $VF was: 9*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 1
      // 00b: pop
      // 00c: getstatic dev/krypton/7I.a J
      // 00f: lload 1
      // 010: lxor
      // 011: lstore 1
      // 012: lload 1
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43277 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43278 ]
      // 01b: land
      // 01c: lstore 3
      // 01d: dup2
      // 01e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43279 ]
      // 021: lxor
      // 022: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43280 ]
      // 025: land
      // 026: lstore 5
      // 028: pop2
      // 029: new java/util/HashSet
      // 02c: dup
      // 02d: invokespecial java/util/HashSet.<init> ()V
      // 030: astore 8
      // 032: invokestatic dev/krypton/14.0 ()Ljava/lang/String;
      // 035: aload 8
      // 037: new java/lang/StringBuilder
      // 03a: dup
      // 03b: invokespecial java/lang/StringBuilder.<init> ()V
      // 03e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5132 ]
      // 041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43281 ]
      // 044: lload 1
      // 045: lxor
      // 046: invokedynamic j (IJ)Ljava/lang/String; bsm=dev/krypton/7I.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43282 ]
      // 04e: lload 1
      // 04f: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43283 ]
      // 057: lload 1
      // 058: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5133 ]
      // 060: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43284 ]
      // 063: lload 1
      // 064: lxor
      // 065: invokedynamic j (IJ)Ljava/lang/String; bsm=dev/krypton/7I.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43285 ]
      // 06d: lload 1
      // 06e: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43286 ]
      // 076: lload 1
      // 077: invokedynamic µ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43287 ]
      // 07f: lload 1
      // 080: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: pop
      // 086: lload 5
      // 088: bipush 1
      // 089: anewarray 4
      // 08c: dup_x2
      // 08d: dup_x2
      // 08e: pop
      // 08f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 092: bipush 0
      // 093: swap
      // 094: aastore
      // 095: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43288 ]
      // 098: lload 1
      // 099: invokedynamic q (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43289 ]
      // 0a1: lload 1
      // 0a2: invokedynamic µ (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: astore 9
      // 0a9: astore 7
      // 0ab: aload 9
      // 0ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43290 ]
      // 0b0: lload 1
      // 0b1: invokedynamic µ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: ifeq 11a
      // 0b9: aload 9
      // 0bb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43291 ]
      // 0be: lload 1
      // 0bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43292 ]
      // 0c2: lcmp
      // 0c3: ifge 149
      // 0c6: lload 1
      // 0c7: invokedynamic µ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: checkcast java/io/File
      // 0cf: astore 10
      // 0d1: aload 7
      // 0d3: ifnonnull 144
      // 0d6: aload 10
      // 0d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43293 ]
      // 0db: lload 1
      // 0dc: invokedynamic µ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: aload 7
      // 0e3: ifnonnull 114
      // 0e6: goto 0ed
      // 0e9: invokestatic dev/krypton/7I.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0ec: athrow
      // 0ed: ifeq 115
      // 0f0: goto 0f7
      // 0f3: invokestatic dev/krypton/7I.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0f6: athrow
      // 0f7: aload 8
      // 0f9: aload 10
      // 0fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43294 ]
      // 0fe: lload 1
      // 0ff: invokedynamic µ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43295 ]
      // 107: lload 1
      // 108: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: goto 114
      // 110: invokestatic dev/krypton/7I.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 113: athrow
      // 114: pop
      // 115: aload 7
      // 117: ifnull 0ab
      // 11a: lload 3
      // 11b: bipush 1
      // 11c: anewarray 4
      // 11f: dup_x2
      // 120: dup_x2
      // 121: pop
      // 122: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 125: bipush 0
      // 126: swap
      // 127: aastore
      // 128: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43296 ]
      // 12b: lload 1
      // 12c: invokedynamic q (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43297 ]
      // 134: lload 1
      // 135: lcmp
      // 136: ifle 0cc
      // 139: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43298 ]
      // 13c: lload 1
      // 13d: invokedynamic µ (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: astore 9
      // 144: aload 9
      // 146: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43299 ]
      // 149: lload 1
      // 14a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43300 ]
      // 14d: lcmp
      // 14e: ifgt 15f
      // 151: lload 1
      // 152: invokedynamic µ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157: ifeq 1a7
      // 15a: aload 9
      // 15c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43301 ]
      // 15f: lload 1
      // 160: invokedynamic µ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: checkcast java/io/File
      // 168: astore 10
      // 16a: aload 10
      // 16c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43302 ]
      // 16f: lload 1
      // 170: invokedynamic µ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 175: aload 7
      // 177: ifnonnull 1a1
      // 17a: ifeq 1a2
      // 17d: goto 184
      // 180: invokestatic dev/krypton/7I.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 183: athrow
      // 184: aload 8
      // 186: aload 10
      // 188: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43303 ]
      // 18b: lload 1
      // 18c: invokedynamic µ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 191: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43304 ]
      // 194: lload 1
      // 195: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: goto 1a1
      // 19d: invokestatic dev/krypton/7I.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1a0: athrow
      // 1a1: pop
      // 1a2: aload 7
      // 1a4: ifnull 144
      // 1a7: aload 8
      // 1a9: lload 1
      // 1aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43305 ]
      // 1ad: lcmp
      // 1ae: ifge 165
      // 1b1: areturn
   }

   public static List _/* $VF was: 6*/(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = a ^ var1;

      try {
         switch (c<"M">((long)Constants.cl<"c",43306>(), var1)[c<"µ">(c<"q">((long)Constants.cl<"c",43307>(), var1), (long)Constants.cl<"c",43308>(), var1)]) {
            case 1:
               return c<"q">(
                  new File(
                     c<"µ">(
                        c<"µ">(
                           c<"µ">(
                              new StringBuilder(),
                              c<"q">(a<"j">((int)Constants.ci<"c",5134>(), (long)Constants.cl<"c",43309>() ^ var1), (long)Constants.cl<"c",43310>(), var1),
                              (long)Constants.cl<"c",43311>(),
                              var1
                           ),
                           a<"j">((int)Constants.ci<"c",5135>(), (long)Constants.cl<"c",43312>() ^ var1),
                           (long)Constants.cl<"c",43313>(),
                           var1
                        ),
                        (long)Constants.cl<"c",43314>(),
                        var1
                     )
                  ),
                  (long)Constants.cl<"c",43315>(),
                  var1
               );
            case 2:
               return c<"q">(
                  new File(
                     c<"µ">(
                        c<"µ">(
                           c<"µ">(
                              new StringBuilder(),
                              c<"q">(a<"j">((int)Constants.ci<"c",5136>(), (long)Constants.cl<"c",43316>() ^ var1), (long)Constants.cl<"c",43317>(), var1),
                              (long)Constants.cl<"c",43318>(),
                              var1
                           ),
                           a<"j">((int)Constants.ci<"c",5137>(), (long)Constants.cl<"c",43319>() ^ var1),
                           (long)Constants.cl<"c",43320>(),
                           var1
                        ),
                        (long)Constants.cl<"c",43321>(),
                        var1
                     )
                  ),
                  (long)Constants.cl<"c",43322>(),
                  var1
               );
         }
      } catch (2Q var3) {
         throw a(var3);
      }

      return c<"q">(
         new File(
            c<"µ">(
               c<"µ">(
                  c<"µ">(
                     new StringBuilder(),
                     c<"q">(a<"j">((int)Constants.ci<"c",5138>(), (long)Constants.cl<"c",43323>() ^ var1), (long)Constants.cl<"c",43324>(), var1),
                     (long)Constants.cl<"c",43325>(),
                     var1
                  ),
                  a<"j">((int)Constants.ci<"c",5139>(), (long)Constants.cl<"c",43326>() ^ var1),
                  (long)Constants.cl<"c",43327>(),
                  var1
               ),
               (long)Constants.cl<"c",43328>(),
               var1
            )
         ),
         new File(
            c<"µ">(
               c<"µ">(
                  c<"µ">(
                     new StringBuilder(),
                     c<"q">(a<"j">((int)Constants.ci<"c",5140>(), (long)Constants.cl<"c",43329>() ^ var1), (long)Constants.cl<"c",43330>(), var1),
                     (long)Constants.cl<"c",43331>(),
                     var1
                  ),
                  a<"j">((int)Constants.ci<"c",5141>(), (long)Constants.cl<"c",43332>() ^ var1),
                  (long)Constants.cl<"c",43333>(),
                  var1
               ),
               (long)Constants.cl<"c",43334>(),
               var1
            )
         ),
         (long)Constants.cl<"c",43335>(),
         var1
      );
   }

   public static List _/* $VF was: 4*/(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = a ^ var1;

      try {
         switch (c<"M">((long)Constants.cl<"c",43336>(), var1)[c<"µ">(c<"q">((long)Constants.cl<"c",43337>(), var1), (long)Constants.cl<"c",43338>(), var1)]) {
            case 1:
               return c<"q">(
                  new File(
                     c<"µ">(
                        c<"µ">(
                           c<"µ">(
                              new StringBuilder(),
                              c<"q">(a<"j">((int)Constants.ci<"c",5142>(), (long)Constants.cl<"c",43339>() ^ var1), (long)Constants.cl<"c",43340>(), var1),
                              (long)Constants.cl<"c",43341>(),
                              var1
                           ),
                           a<"j">((int)Constants.ci<"c",5143>(), (long)Constants.cl<"c",43342>() ^ var1),
                           (long)Constants.cl<"c",43343>(),
                           var1
                        ),
                        (long)Constants.cl<"c",43344>(),
                        var1
                     )
                  ),
                  (long)Constants.cl<"c",43345>(),
                  var1
               );
            case 2:
               return c<"q">(new File(a<"j">((int)Constants.ci<"c",5144>(), (long)Constants.cl<"c",43346>() ^ var1)), (long)Constants.cl<"c",43347>(), var1);
         }
      } catch (2Q var3) {
         throw a(var3);
      }

      return c<"q">(new File(a<"j">((int)Constants.ci<"c",5145>(), (long)Constants.cl<"c",43348>() ^ var1)), (long)Constants.cl<"c",43349>(), var1);
   }

   public static void _/* $VF was: 7*/(Object[] var0) {
      List var2 = (List)var0[1];
      int var3 = (Integer)var0[4];
      int var4 = (Integer)var0[0];
      String var5 = (String)var0[3];
      int var1 = (Integer)var0[2];
      long var6 = ((long)var4 << 32 | (long)var1 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long var8 = (var6 ^ (long)Constants.cl<"c",43350>()) & (long)Constants.cl<"c",43351>();
      long var10 = (var6 ^ (long)Constants.cl<"c",43352>()) & (long)Constants.cl<"c",43353>();
      2O var12 = c<"q">(new Object[]{var5, var8}, (long)Constants.cl<"c",43354>(), var6);

      try {
         if (var12 == null) {
            return;
         }
      } catch (2Q var15) {
         throw a(var15);
      }

      4g var13 = new 4g(var12, var5);
      if (var4 >= 0) {
         try {
            if (!c<"q">(new Object[]{var10, var2, var13}, (long)Constants.cl<"c",43355>(), var6)) {
               c<"µ">(
                  c<"M">((long)Constants.cl<"c",43356>(), var6),
                  c<"µ">(
                     c<"µ">(
                        c<"µ">(
                           new StringBuilder(),
                           a<"j">((int)Constants.ci<"c",5146>(), (long)Constants.cl<"c",43357>() ^ var6),
                           (long)Constants.cl<"c",43358>(),
                           var6
                        ),
                        var13,
                        (long)Constants.cl<"c",43359>(),
                        var6
                     ),
                     (long)Constants.cl<"c",43360>(),
                     var6
                  ),
                  (long)Constants.cl<"c",43361>(),
                  var6
               );
            }
         } catch (2Q var14) {
            throw a(var14);
         }
      }
   }

   public static void _/* $VF was: 8*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 3
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 1
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast java/util/List
      // 011: astore 3
      // 012: dup
      // 013: bipush 2
      // 014: aaload
      // 015: checkcast [Ljava/lang/String;
      // 018: astore 5
      // 01a: dup
      // 01b: bipush 1
      // 01c: aaload
      // 01d: checkcast java/io/File
      // 020: astore 4
      // 022: pop
      // 023: getstatic dev/krypton/7I.a J
      // 026: lload 1
      // 027: lxor
      // 028: lstore 1
      // 029: lload 1
      // 02a: dup2
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43362 ]
      // 02e: lxor
      // 02f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43363 ]
      // 032: land
      // 033: lstore 6
      // 035: dup2
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43364 ]
      // 039: lxor
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43365 ]
      // 03d: land
      // 03e: lstore 8
      // 040: dup2
      // 041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43366 ]
      // 044: lxor
      // 045: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43367 ]
      // 048: land
      // 049: lstore 10
      // 04b: dup2
      // 04c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43368 ]
      // 04f: lxor
      // 050: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43369 ]
      // 053: land
      // 054: lstore 12
      // 056: pop2
      // 057: invokestatic dev/krypton/14.0 ()Ljava/lang/String;
      // 05a: astore 14
      // 05c: aload 4
      // 05e: aload 14
      // 060: ifnonnull 07f
      // 063: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43370 ]
      // 066: lload 1
      // 067: invokedynamic µ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: ifeq 097
      // 06f: goto 076
      // 072: invokestatic dev/krypton/7I.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 075: athrow
      // 076: aload 4
      // 078: goto 07f
      // 07b: invokestatic dev/krypton/7I.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 07e: athrow
      // 07f: aload 14
      // 081: ifnonnull 09e
      // 084: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43371 ]
      // 087: lload 1
      // 088: invokedynamic µ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: ifne 09c
      // 090: goto 097
      // 093: invokestatic dev/krypton/7I.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 096: athrow
      // 097: return
      // 098: invokestatic dev/krypton/7I.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 09b: athrow
      // 09c: aload 4
      // 09e: lload 6
      // 0a0: invokedynamic accept (J)Ljava/io/FileFilter; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/io/File;)Z, dev/krypton/7I.1 (JLjava/io/File;)Z, (Ljava/io/File;)Z ]
      // 0a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43372 ]
      // 0a8: lload 1
      // 0a9: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)[Ljava/io/File; bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: astore 15
      // 0b0: aload 15
      // 0b2: aload 14
      // 0b4: ifnonnull 0c4
      // 0b7: ifnonnull 0c2
      // 0ba: goto 0c1
      // 0bd: invokestatic dev/krypton/7I.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0c0: athrow
      // 0c1: return
      // 0c2: aload 15
      // 0c4: astore 16
      // 0c6: aload 16
      // 0c8: arraylength
      // 0c9: istore 17
      // 0cb: bipush 0
      // 0cc: istore 18
      // 0ce: iload 18
      // 0d0: iload 17
      // 0d2: if_icmpge 292
      // 0d5: aload 16
      // 0d7: iload 18
      // 0d9: aaload
      // 0da: astore 19
      // 0dc: aload 19
      // 0de: aload 14
      // 0e0: ifnonnull 137
      // 0e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43373 ]
      // 0e6: lload 1
      // 0e7: invokedynamic µ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: ifeq 12e
      // 0ef: goto 0f6
      // 0f2: invokestatic dev/krypton/7I.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0f5: athrow
      // 0f6: aload 3
      // 0f7: aload 19
      // 0f9: aload 5
      // 0fb: lload 10
      // 0fd: bipush 4
      // 0fe: anewarray 4
      // 101: dup_x2
      // 102: dup_x2
      // 103: pop
      // 104: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 107: bipush 3
      // 108: swap
      // 109: aastore
      // 10a: dup_x1
      // 10b: swap
      // 10c: bipush 2
      // 10d: swap
      // 10e: aastore
      // 10f: dup_x1
      // 110: swap
      // 111: bipush 1
      // 112: swap
      // 113: aastore
      // 114: dup_x1
      // 115: swap
      // 116: bipush 0
      // 117: swap
      // 118: aastore
      // 119: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43374 ]
      // 11c: lload 1
      // 11d: invokedynamic q (Ljava/lang/Object;JJ)V bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: aload 14
      // 124: ifnull 28a
      // 127: goto 12e
      // 12a: invokestatic dev/krypton/7I.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 12d: athrow
      // 12e: aload 19
      // 130: goto 137
      // 133: invokestatic dev/krypton/7I.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 136: athrow
      // 137: lload 8
      // 139: dup2_x1
      // 13a: pop2
      // 13b: bipush 2
      // 13c: anewarray 4
      // 13f: dup_x1
      // 140: swap
      // 141: bipush 1
      // 142: swap
      // 143: aastore
      // 144: dup_x2
      // 145: dup_x2
      // 146: pop
      // 147: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 14a: bipush 0
      // 14b: swap
      // 14c: aastore
      // 14d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43375 ]
      // 150: lload 1
      // 151: invokedynamic q (Ljava/lang/Object;JJ)Ldev/krypton/2O; bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: astore 20
      // 158: aload 20
      // 15a: ifnonnull 164
      // 15d: goto 28a
      // 160: invokestatic dev/krypton/7I.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 163: athrow
      // 164: bipush 0
      // 165: istore 21
      // 167: aload 5
      // 169: astore 22
      // 16b: aload 22
      // 16d: arraylength
      // 16e: istore 23
      // 170: bipush 0
      // 171: istore 24
      // 173: iload 24
      // 175: iload 23
      // 177: if_icmpge 1da
      // 17a: aload 22
      // 17c: aload 14
      // 17e: ifnonnull 16d
      // 181: iload 24
      // 183: aaload
      // 184: astore 25
      // 186: lload 1
      // 187: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43376 ]
      // 18a: lcmp
      // 18b: ifge 1da
      // 18e: aload 14
      // 190: lload 1
      // 191: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43377 ]
      // 194: lcmp
      // 195: ifgt 1d7
      // 198: ifnonnull 1d5
      // 19b: aload 25
      // 19d: aload 20
      // 19f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43378 ]
      // 1a2: lload 1
      // 1a3: invokedynamic µ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43379 ]
      // 1ab: lload 1
      // 1ac: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b1: ifeq 1cb
      // 1b4: goto 1bb
      // 1b7: invokestatic dev/krypton/7I.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1ba: athrow
      // 1bb: bipush 1
      // 1bc: lload 1
      // 1bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43380 ]
      // 1c0: lcmp
      // 1c1: ifgt 1e4
      // 1c4: istore 21
      // 1c6: aload 14
      // 1c8: ifnull 1da
      // 1cb: iinc 24 1
      // 1ce: goto 1d5
      // 1d1: invokestatic dev/krypton/7I.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1d4: athrow
      // 1d5: aload 14
      // 1d7: ifnull 173
      // 1da: lload 1
      // 1db: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43381 ]
      // 1de: lcmp
      // 1df: ifge 170
      // 1e2: iload 21
      // 1e4: ifeq 1ee
      // 1e7: goto 28a
      // 1ea: invokestatic dev/krypton/7I.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1ed: athrow
      // 1ee: new dev/krypton/4n
      // 1f1: dup
      // 1f2: aload 20
      // 1f4: aload 19
      // 1f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43382 ]
      // 1f9: lload 1
      // 1fa: invokedynamic µ (Ljava/lang/Object;JJ)Ljava/nio/file/Path; bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ff: invokespecial dev/krypton/4n.<init> (Ldev/krypton/2O;Ljava/nio/file/Path;)V
      // 202: astore 22
      // 204: aload 14
      // 206: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43383 ]
      // 209: lload 1
      // 20a: lcmp
      // 20b: iflt 28f
      // 20e: ifnonnull 28d
      // 211: lload 12
      // 213: aload 3
      // 214: aload 22
      // 216: bipush 3
      // 217: anewarray 4
      // 21a: dup_x1
      // 21b: swap
      // 21c: bipush 2
      // 21d: swap
      // 21e: aastore
      // 21f: dup_x1
      // 220: swap
      // 221: bipush 1
      // 222: swap
      // 223: aastore
      // 224: dup_x2
      // 225: dup_x2
      // 226: pop
      // 227: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 22a: bipush 0
      // 22b: swap
      // 22c: aastore
      // 22d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43384 ]
      // 230: lload 1
      // 231: invokedynamic q (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 236: ifne 28a
      // 239: goto 240
      // 23c: invokestatic dev/krypton/7I.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 23f: athrow
      // 240: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43385 ]
      // 243: lload 1
      // 244: invokedynamic M (JJ)Ljava/io/PrintStream; bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 249: new java/lang/StringBuilder
      // 24c: dup
      // 24d: invokespecial java/lang/StringBuilder.<init> ()V
      // 250: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5147 ]
      // 253: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43386 ]
      // 256: lload 1
      // 257: lxor
      // 258: invokedynamic j (IJ)Ljava/lang/String; bsm=dev/krypton/7I.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43387 ]
      // 260: lload 1
      // 261: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 266: aload 22
      // 268: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43388 ]
      // 26b: lload 1
      // 26c: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 271: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43389 ]
      // 274: lload 1
      // 275: invokedynamic µ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43390 ]
      // 27d: lload 1
      // 27e: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 283: goto 28a
      // 286: invokestatic dev/krypton/7I.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 289: athrow
      // 28a: iinc 18 1
      // 28d: aload 14
      // 28f: ifnull 0ce
      // 292: return
   }

   public static boolean _/* $VF was: 5*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast dev/krypton/4p
      // 007: astore 2
      // 008: dup
      // 009: bipush 0
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 3
      // 012: dup
      // 013: bipush 1
      // 014: aaload
      // 015: checkcast java/util/List
      // 018: astore 1
      // 019: pop
      // 01a: getstatic dev/krypton/7I.a J
      // 01d: lload 3
      // 01e: lxor
      // 01f: lstore 3
      // 020: lload 3
      // 021: dup2
      // 022: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43391 ]
      // 025: lxor
      // 026: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43392 ]
      // 029: land
      // 02a: lstore 5
      // 02c: dup2
      // 02d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43393 ]
      // 030: lxor
      // 031: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43394 ]
      // 034: land
      // 035: lstore 7
      // 037: dup2
      // 038: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43395 ]
      // 03b: lxor
      // 03c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43396 ]
      // 03f: land
      // 040: lstore 9
      // 042: pop2
      // 043: invokestatic dev/krypton/14.0 ()Ljava/lang/String;
      // 046: astore 11
      // 048: aload 2
      // 049: aload 11
      // 04b: ifnonnull 05f
      // 04e: ifnonnull 05e
      // 051: goto 058
      // 054: invokestatic dev/krypton/7I.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 057: athrow
      // 058: bipush 0
      // 059: ireturn
      // 05a: invokestatic dev/krypton/7I.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 05d: athrow
      // 05e: aload 2
      // 05f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43397 ]
      // 062: lload 3
      // 063: invokedynamic S (Ljava/lang/Object;JJ)Ldev/krypton/2O; bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: astore 12
      // 06a: aload 1
      // 06b: aload 12
      // 06d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43398 ]
      // 070: lload 3
      // 071: invokedynamic µ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: lload 7
      // 078: bipush 3
      // 079: anewarray 4
      // 07c: dup_x2
      // 07d: dup_x2
      // 07e: pop
      // 07f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 082: bipush 2
      // 083: swap
      // 084: aastore
      // 085: dup_x1
      // 086: swap
      // 087: bipush 1
      // 088: swap
      // 089: aastore
      // 08a: dup_x1
      // 08b: swap
      // 08c: bipush 0
      // 08d: swap
      // 08e: aastore
      // 08f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43399 ]
      // 092: lload 3
      // 093: invokedynamic q (Ljava/lang/Object;JJ)Ldev/krypton/2A; bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: astore 13
      // 09a: aload 13
      // 09c: lload 3
      // 09d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43400 ]
      // 0a0: lcmp
      // 0a1: ifgt 0d6
      // 0a4: aload 11
      // 0a6: ifnonnull 0d6
      // 0a9: ifnonnull 0d4
      // 0ac: goto 0b3
      // 0af: invokestatic dev/krypton/7I.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0b2: athrow
      // 0b3: new dev/krypton/2A
      // 0b6: dup
      // 0b7: aload 12
      // 0b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43401 ]
      // 0bc: lload 3
      // 0bd: invokedynamic µ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: invokespecial dev/krypton/2A.<init> (Ljava/lang/String;)V
      // 0c5: astore 13
      // 0c7: aload 1
      // 0c8: aload 13
      // 0ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43402 ]
      // 0cd: lload 3
      // 0ce: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: pop
      // 0d4: aload 13
      // 0d6: aload 11
      // 0d8: ifnonnull 117
      // 0db: aload 12
      // 0dd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43403 ]
      // 0e0: lload 3
      // 0e1: invokedynamic µ (Ljava/lang/Object;JJ)Ldev/krypton/0F; bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: lload 9
      // 0e8: dup2_x1
      // 0e9: pop2
      // 0ea: bipush 2
      // 0eb: anewarray 4
      // 0ee: dup_x1
      // 0ef: swap
      // 0f0: bipush 1
      // 0f1: swap
      // 0f2: aastore
      // 0f3: dup_x2
      // 0f4: dup_x2
      // 0f5: pop
      // 0f6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f9: bipush 0
      // 0fa: swap
      // 0fb: aastore
      // 0fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43404 ]
      // 0ff: lload 3
      // 100: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: ifeq 115
      // 108: goto 10f
      // 10b: invokestatic dev/krypton/7I.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 10e: athrow
      // 10f: bipush 0
      // 110: ireturn
      // 111: invokestatic dev/krypton/7I.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 114: athrow
      // 115: aload 13
      // 117: lload 5
      // 119: aload 2
      // 11a: bipush 2
      // 11b: anewarray 4
      // 11e: dup_x1
      // 11f: swap
      // 120: bipush 1
      // 121: swap
      // 122: aastore
      // 123: dup_x2
      // 124: dup_x2
      // 125: pop
      // 126: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 129: bipush 0
      // 12a: swap
      // 12b: aastore
      // 12c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43405 ]
      // 12f: lload 3
      // 130: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: ireturn
   }

   public static 2A _/* $VF was: 0*/(Object[] param0) {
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
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic dev/krypton/7I.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43406 ]
      // 17: lxor
      // 18: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43407 ]
      // 1b: land
      // 1c: lstore 5
      // 1e: pop2
      // 1f: invokestatic dev/krypton/14.0 ()Ljava/lang/String;
      // 22: astore 7
      // 24: aload 0
      // 25: bipush 0
      // 26: aaload
      // 27: checkcast java/util/List
      // 2a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43408 ]
      // 2d: lload 2
      // 2e: invokedynamic µ (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: astore 8
      // 35: aload 8
      // 37: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43409 ]
      // 3a: lload 2
      // 3b: invokedynamic µ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: ifeq a2
      // 43: aload 8
      // 45: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43410 ]
      // 48: lload 2
      // 49: invokedynamic µ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: checkcast dev/krypton/2A
      // 51: astore 9
      // 53: aload 9
      // 55: aload 7
      // 57: ifnonnull 9c
      // 5a: lload 5
      // 5c: bipush 1
      // 5d: anewarray 4
      // 60: dup_x2
      // 61: dup_x2
      // 62: pop
      // 63: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 66: bipush 0
      // 67: swap
      // 68: aastore
      // 69: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43411 ]
      // 6c: lload 2
      // 6d: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43412 ]
      // 75: lload 2
      // 76: lcmp
      // 77: ifle 9f
      // 7a: aload 0
      // 7b: bipush 1
      // 7c: aaload
      // 7d: checkcast java/lang/String
      // 80: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43413 ]
      // 83: lload 2
      // 84: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: ifeq 9d
      // 8c: goto 93
      // 8f: invokestatic dev/krypton/7I.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 92: athrow
      // 93: aload 9
      // 95: goto 9c
      // 98: invokestatic dev/krypton/7I.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 9b: athrow
      // 9c: areturn
      // 9d: aload 7
      // 9f: ifnull 35
      // a2: aconst_null
      // a3: areturn
   }

   public static InputStream _/* $VF was: 2*/(Object[] var0) {
      String var3 = (String)var0[1];
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      long var4 = (var1 ^ (long)Constants.cl<"c",43414>()) & (long)Constants.cl<"c",43415>();
      byte[] var6 = c<"q">(new Object[]{var4, (String)Constants.cs<"c",26237>(), var3}, (long)Constants.cl<"c",43416>(), var1);

      try {
         if (var6 == null) {
            return null;
         }
      } catch (2Q var7) {
         throw a(var7);
      }

      return new ByteArrayInputStream(var6);
   }

   public static InputStream _/* $VF was: 8*/(Object[] var0) {
      long var1 = (Long)var0[1];
      var1 = a ^ var1;

      try {
         return new FileInputStream((File)var0[0]);
      } catch (FileNotFoundException var5) {
         c<"µ">(var5, (long)Constants.cl<"c",43417>(), var1);
         return null;
      }
   }

   private static boolean _/* $VF was: 1*/(long param0, File param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/7I.a J
      // 03: lload 0
      // 04: lxor
      // 05: lstore 0
      // 06: invokestatic dev/krypton/14.0 ()Ljava/lang/String;
      // 09: astore 3
      // 0a: aload 2
      // 0b: aload 3
      // 0c: ifnonnull 58
      // 0f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43418 ]
      // 12: lload 0
      // 13: invokedynamic µ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18: ifeq 57
      // 1b: goto 22
      // 1e: invokestatic dev/krypton/7I.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 21: athrow
      // 22: aload 2
      // 23: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43419 ]
      // 26: lload 0
      // 27: invokedynamic µ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5148 ]
      // 2f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43420 ]
      // 32: lload 0
      // 33: lxor
      // 34: invokedynamic j (IJ)Ljava/lang/String; bsm=dev/krypton/7I.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43421 ]
      // 3c: lload 0
      // 3d: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: aload 3
      // 43: ifnonnull 70
      // 46: goto 4d
      // 49: invokestatic dev/krypton/7I.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 4c: athrow
      // 4d: ifne 6f
      // 50: goto 57
      // 53: invokestatic dev/krypton/7I.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 56: athrow
      // 57: aload 2
      // 58: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43422 ]
      // 5b: lload 0
      // 5c: invokedynamic µ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7I.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: aload 3
      // 62: ifnonnull 70
      // 65: ifeq 73
      // 68: goto 6f
      // 6b: invokestatic dev/krypton/7I.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 6e: athrow
      // 6f: bipush 1
      // 70: goto 74
      // 73: bipush 0
      // 74: ireturn
   }

   static {
      a();
      long var11 = a ^ 56000232267818L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[16];
      int var18 = 0;
      String var17 = "È.\u0088ì\u000e\u001ao\u000f«_\u0006Ü\u0082äºï0Gß\u009e»Ôªy¥kÐêYà>\u009d\u000e\u0015îw|\u0084y\u009a®\u008a¹MÖh6¾*ÚÃ\fþ\ro¤ÜXûå\u0001*p`ã 2\u008d\u000f\u0099=>J!;&YÚ!´\u0094püÁ3]\u0015¦\u0090t\u0004OW·u\u0097û\u0080\u0010\u0000#Á\"\u008d ¯äØ5üiÆ\u0018¼\t èº®5k÷ð³\u0084\u0018\u0094\u008eÍ4\u0088ÝAkTR\u0096¯Ëè£ei¨q,g7\u0018L5Ëóc±\u0098pg\u0080ù»üSSV\bEILÊ\u0090ËK(\u008e0)g\u0007\u0006,=hj;\u0095\bZû XBUJ«\u00071\u0094º\fØ\u0019bÌ2¦ü1ï12?ô\u001a\u0010Ð'ÿP]\u009cç\u0084î?ÐÏÕTñ\u009a@2rP¶iY¦íÄ,\u008a\u0017\u0006\u0019\u0084\u001bÙÇÍ\u0081Q\u0091ÐÖÓ9¸k¤\u0082»ðr\u001cóû¨\u0007^²cØ¶\u000f\u001fz\taÛ\u008f\u0094ô\rò[J \u0015\u0092\u0094 Þ\u0082\u00858¾\u0088I\u0013g¼o\u0015\u0082\u0000×y9|\tP®rÆÜ\u0006ëèH^¥öÄ@UqçÔ¯Â\u0080´\u000f\u0091ÔÎCª\f\u0007+Þ*®¶'Lº*Yº é½\u007f¢¥\u0002\u001c\u0015\u0010þ\u0015\u0090è©\u001d¶u\u0000S\u0011NÇ\u0019éóJX\u0002Î\u0086\u0012t ®U!Èûñ²àg0\u0080ã\u0010\u0098Qe£Ü\u0006ßÍ\u0012n}q £ð\u0082 \u0082T \u001a¸>¸\u0098\u001d)\rFð!Ú;Úó\u00137\u008fÇs\u008cðËíËg)À.Æ{O(VêÚ$ã\u009bë4\u001e\fYufãËê\u009døwÿ /M¬E\u0011\u0000Ð®zEÂÌ\u0096ù\u0005`+°i";
      int var19 = "È.\u0088ì\u000e\u001ao\u000f«_\u0006Ü\u0082äºï0Gß\u009e»Ôªy¥kÐêYà>\u009d\u000e\u0015îw|\u0084y\u009a®\u008a¹MÖh6¾*ÚÃ\fþ\ro¤ÜXûå\u0001*p`ã 2\u008d\u000f\u0099=>J!;&YÚ!´\u0094püÁ3]\u0015¦\u0090t\u0004OW·u\u0097û\u0080\u0010\u0000#Á\"\u008d ¯äØ5üiÆ\u0018¼\t èº®5k÷ð³\u0084\u0018\u0094\u008eÍ4\u0088ÝAkTR\u0096¯Ëè£ei¨q,g7\u0018L5Ëóc±\u0098pg\u0080ù»üSSV\bEILÊ\u0090ËK(\u008e0)g\u0007\u0006,=hj;\u0095\bZû XBUJ«\u00071\u0094º\fØ\u0019bÌ2¦ü1ï12?ô\u001a\u0010Ð'ÿP]\u009cç\u0084î?ÐÏÕTñ\u009a@2rP¶iY¦íÄ,\u008a\u0017\u0006\u0019\u0084\u001bÙÇÍ\u0081Q\u0091ÐÖÓ9¸k¤\u0082»ðr\u001cóû¨\u0007^²cØ¶\u000f\u001fz\taÛ\u008f\u0094ô\rò[J \u0015\u0092\u0094 Þ\u0082\u00858¾\u0088I\u0013g¼o\u0015\u0082\u0000×y9|\tP®rÆÜ\u0006ëèH^¥öÄ@UqçÔ¯Â\u0080´\u000f\u0091ÔÎCª\f\u0007+Þ*®¶'Lº*Yº é½\u007f¢¥\u0002\u001c\u0015\u0010þ\u0015\u0090è©\u001d¶u\u0000S\u0011NÇ\u0019éóJX\u0002Î\u0086\u0012t ®U!Èûñ²àg0\u0080ã\u0010\u0098Qe£Ü\u0006ßÍ\u0012n}q £ð\u0082 \u0082T \u001a¸>¸\u0098\u001d)\rFð!Ú;Úó\u00137\u008fÇs\u008cðËíËg)À.Æ{O(VêÚ$ã\u009bë4\u001e\fYufãËê\u009døwÿ /M¬E\u0011\u0000Ð®zEÂÌ\u0096ù\u0005`+°i"
         .length();
      char var16 = 16;
      int var23 = -1;

      label45:
      while (true) {
         String var24 = var17.substring(++var23, var23 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var24.getBytes("ISO-8859-1"));
            String var33 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var33;
                  if ((var23 += var16) >= var19) {
                     b = var20;
                     c = new String[16];
                     g = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[2];
                     int var3 = 0;
                     String var4 = "À/¤\u0013Ì\fÙa c\u0019Ó\u00adsÞ:";
                     int var5 = "À/¤\u0013Ì\fÙa c\u0019Ó\u00adsÞ:".length();
                     byte var2 = 0;

                     do {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        var10001 = var3++;
                        long var8 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte[] var10 = var0.doFinal(
                           new byte[]{
                              (byte)(var8 >>> 56),
                              (byte)(var8 >>> 48),
                              (byte)(var8 >>> 40),
                              (byte)(var8 >>> 32),
                              (byte)(var8 >>> 24),
                              (byte)(var8 >>> 16),
                              (byte)(var8 >>> 8),
                              (byte)var8
                           }
                        );
                        long var10004 = (var10[0] & 255L) << 56
                           | (var10[1] & 255L) << 48
                           | (var10[2] & 255L) << 40
                           | (var10[3] & 255L) << 32
                           | (var10[4] & 255L) << 24
                           | (var10[5] & 255L) << 16
                           | (var10[6] & 255L) << 8
                           | var10[7] & 255L;
                        byte var38 = -1;
                        var6[var10001] = var10004;
                     } while (var2 < var5);

                     e = var6;
                     f = new Integer[2];
                     return;
                  }

                  var16 = var17.charAt(var23);
                  break;
               default:
                  var20[var18++] = var33;
                  if ((var23 += var16) < var19) {
                     var16 = var17.charAt(var23);
                     continue label45;
                  }

                  var17 = "ÝEü\u0003\u0002Á|ø}\u001b·\u008fýk\raL\u0002ê¬\u0098\u0094ÎÚv¡|Ä\u0005\u0013É|Óá\n\u000eÞ¬\u001a\n83cq¿M)múJ0\u0083\u0013ãþ¥âêå |\r÷¥\u0086Yfès\u0011\u008eà\"X¤+\nà\u0003è\u009a\u001aÏé\u0089N4Xr\u001aÁâ~-\u0004E\f";
                  var19 = "ÝEü\u0003\u0002Á|ø}\u001b·\u008fýk\raL\u0002ê¬\u0098\u0094ÎÚv¡|Ä\u0005\u0013É|Óá\n\u000eÞ¬\u001a\n83cq¿M)múJ0\u0083\u0013ãþ¥âêå |\r÷¥\u0086Yfès\u0011\u008eà\"X¤+\nà\u0003è\u009a\u001aÏé\u0089N4Xr\u001aÁâ~-\u0004E\f"
                     .length();
                  var16 = '(';
                  var23 = -1;
            }

            var24 = var17.substring(++var23, var23 + var16);
            var10001 = 0;
         }
      }
   }

   private static Throwable a(Throwable var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = (int)Constants.ci<"c",5149>() & var0[var4]) < 192) {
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
      int var5 = var0 ^ (int)(var1 & (long)Constants.cl<"c",43423>()) ^ (int)Constants.ci<"c",5150>();
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])d.get(var3);
            if (var4 == null) {
               var4 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",26238>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",26239>()),
                  new IvParameterSpec(new byte[8])
               };
               d.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException((String)Constants.cs<"c",26240>(), var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = b[var5].getBytes((String)Constants.cs<"c",26241>());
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
            (String)Constants.cs<"c",26242>() + (String)Constants.cs<"c",26243>() + var1 + (String)Constants.cs<"c",26244>() + var2.toString(), var5
         );
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",43424>()) ^ (int)Constants.ci<"c",5151>();
      if (f[var3] == null) {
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
         long var5 = e[var3];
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
         Object[] var9 = (Object[])g.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",26245>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",26246>()),
                  new IvParameterSpec(new byte[8])
               };
               g.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException((String)Constants.cs<"c",26247>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",5152>()) << 24
            | (var10[5] & (int)Constants.ci<"c",5153>()) << 16
            | (var10[6] & (int)Constants.ci<"c",5154>()) << 8
            | var10[7] & (int)Constants.ci<"c",5155>();
         f[var3] = var15;
      }

      return f[var3];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException(
            (String)Constants.cs<"c",26248>() + (String)Constants.cs<"c",26249>() + var1 + (String)Constants.cs<"c",26250>() + var2.toString(), var5
         );
      }
   }

   private static int a(long var0, long var2) {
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
               case 0 -> 62;
               case 1 -> 46;
               case 2 -> 44;
               case 3 -> 40;
               case 4 -> 48;
               case 5 -> 53;
               case 6 -> 28;
               case 7 -> 34;
               case 8 -> 60;
               case 9 -> 59;
               case 10 -> 21;
               case 11 -> 45;
               case 12 -> 17;
               case 13 -> 14;
               case 14 -> 1;
               case 15 -> 23;
               case 16 -> 29;
               case 17 -> 12;
               case 18 -> 24;
               case 19 -> 4;
               case 20 -> 18;
               case 21 -> 43;
               case 22 -> 7;
               case 23 -> 52;
               case 24 -> 57;
               case 25 -> 51;
               case 26 -> 37;
               case 27 -> 6;
               case 28 -> 13;
               case 29 -> 49;
               case 30 -> 27;
               case 31 -> 42;
               case 32 -> 15;
               case 33 -> 36;
               case 34 -> 35;
               case 35 -> 61;
               case 36 -> 30;
               case 37 -> 47;
               case 38 -> 16;
               case 39 -> 56;
               case 40 -> 20;
               case 41 -> 11;
               case 42 -> 19;
               case 43 -> 8;
               case 44 -> 22;
               case 45 -> 5;
               case 46 -> 63;
               case 47 -> 39;
               case 48 -> 58;
               case 49 -> 54;
               case 50 -> 25;
               case 51 -> 50;
               case 52 -> 3;
               case 53 -> 41;
               case 54 -> 0;
               case 55 -> 26;
               case 56 -> 55;
               case 57 -> 9;
               case 58 -> 2;
               case 59 -> 38;
               case 60 -> 32;
               case 61 -> 31;
               case 62 -> 33;
               default -> 10;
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

   private static void a() {
      Object[] var10000 = h;
      h[0] = (String)Constants.cs<"c",26251>();
      var10000[1] = (String)Constants.cs<"c",26252>();
      var10000[2] = (String)Constants.cs<"c",26253>();
      var10000[3] = (String)Constants.cs<"c",26254>();
      var10000[4] = boolean.class;
      i[4] = (String)Constants.cs<"c",26255>();
      var10000[5] = (String)Constants.cs<"c",26256>();
      var10000[6] = (String)Constants.cs<"c",26257>();
      var10000[7] = (String)Constants.cs<"c",26258>();
      var10000[8] = (String)Constants.cs<"c",26259>();
      var10000[9] = (String)Constants.cs<"c",26260>();
      var10000[10] = (String)Constants.cs<"c",26261>();
      var10000[11] = (String)Constants.cs<"c",26262>();
      var10000[12] = void.class;
      i[12] = (String)Constants.cs<"c",26263>();
      var10000[13] = (String)Constants.cs<"c",26264>();
      var10000[14] = (String)Constants.cs<"c",26265>();
      var10000[15] = (String)Constants.cs<"c",26266>();
      var10000[16] = (String)Constants.cs<"c",26267>();
      var10000[17] = (String)Constants.cs<"c",26268>();
      var10000[18] = (String)Constants.cs<"c",26269>();
      var10000[19] = (String)Constants.cs<"c",26270>();
      var10000[20] = (String)Constants.cs<"c",26271>();
      var10000[21] = (String)Constants.cs<"c",26272>();
      var10000[22] = (String)Constants.cs<"c",26273>();
      var10000[23] = (String)Constants.cs<"c",26274>();
      var10000[24] = int.class;
      i[24] = (String)Constants.cs<"c",26275>();
      var10000[25] = (String)Constants.cs<"c",26276>();
      var10000[26] = (String)Constants.cs<"c",26277>();
      var10000[27] = (String)Constants.cs<"c",26278>();
      var10000[28] = (String)Constants.cs<"c",26279>();
      var10000[29] = (String)Constants.cs<"c",26280>();
      var10000[30] = (String)Constants.cs<"c",26281>();
      var10000[31] = (String)Constants.cs<"c",26282>();
      var10000[32] = (String)Constants.cs<"c",26283>();
      var10000[33] = (String)Constants.cs<"c",26284>();
      var10000[34] = (String)Constants.cs<"c",26285>();
      var10000[35] = (String)Constants.cs<"c",26286>();
      var10000[36] = (String)Constants.cs<"c",26287>();
      var10000[37] = (String)Constants.cs<"c",26288>();
      var10000[38] = (String)Constants.cs<"c",26289>();
      var10000[39] = (String)Constants.cs<"c",26290>();
      var10000[40] = (String)Constants.cs<"c",26291>();
      var10000[41] = (String)Constants.cs<"c",26292>();
      var10000[42] = (String)Constants.cs<"c",26293>();
      var10000[43] = (String)Constants.cs<"c",26294>();
      var10000[44] = (String)Constants.cs<"c",26295>();
      var10000[45] = (String)Constants.cs<"c",26296>();
      var10000[46] = (String)Constants.cs<"c",26297>();
      var10000[47] = (String)Constants.cs<"c",26298>();
      var10000[48] = (String)Constants.cs<"c",26299>();
      var10000[49] = (String)Constants.cs<"c",26300>();
      var10000[50] = (String)Constants.cs<"c",26301>();
      var10000[51] = (String)Constants.cs<"c",26302>();
      var10000[52] = (String)Constants.cs<"c",26303>();
      var10000[53] = (String)Constants.cs<"c",26304>();
      var10000[54] = (String)Constants.cs<"c",26305>();
      var10000[55] = (String)Constants.cs<"c",26306>();
      var10000[56] = (String)Constants.cs<"c",26307>();
      var10000[57] = (String)Constants.cs<"c",26308>();
      var10000[58] = (String)Constants.cs<"c",26309>();
      var10000[59] = (String)Constants.cs<"c",26310>();
      var10000[60] = (String)Constants.cs<"c",26311>();
      var10000[61] = (String)Constants.cs<"c",26312>();
      var10000[62] = (String)Constants.cs<"c",26313>();
      var10000[63] = (String)Constants.cs<"c",26314>();
      var10000[64] = (String)Constants.cs<"c",26315>();
      var10000[65] = (String)Constants.cs<"c",26316>();
      var10000[66] = (String)Constants.cs<"c",26317>();
      var10000[67] = (String)Constants.cs<"c",26318>();
      var10000[68] = (String)Constants.cs<"c",26319>();
      var10000[69] = (String)Constants.cs<"c",26320>();
      var10000[70] = (String)Constants.cs<"c",26321>();
      var10000[71] = (String)Constants.cs<"c",26322>();
      var10000[72] = (String)Constants.cs<"c",26323>();
      var10000[73] = (String)Constants.cs<"c",26324>();
      var10000[74] = (String)Constants.cs<"c",26325>();
      var10000[75] = (String)Constants.cs<"c",26326>();
      var10000[76] = (String)Constants.cs<"c",26327>();
      var10000[77] = (String)Constants.cs<"c",26328>();
      var10000[78] = (String)Constants.cs<"c",26329>();
      var10000[79] = (String)Constants.cs<"c",26330>();
      var10000[80] = (String)Constants.cs<"c",26331>();
      var10000[81] = (String)Constants.cs<"c",26332>();
      var10000[82] = (String)Constants.cs<"c",26333>();
      var10000[83] = (String)Constants.cs<"c",26334>();
      var10000[84] = (String)Constants.cs<"c",26335>();
      var10000[85] = (String)Constants.cs<"c",26336>();
      var10000[86] = (String)Constants.cs<"c",26337>();
      var10000[87] = (String)Constants.cs<"c",26338>();
      var10000[88] = (String)Constants.cs<"c",26339>();
      var10000[89] = (String)Constants.cs<"c",26340>();
      var10000[90] = (String)Constants.cs<"c",26341>();
      var10000[91] = (String)Constants.cs<"c",26342>();
      var10000[92] = (String)Constants.cs<"c",26343>();
      var10000[93] = (String)Constants.cs<"c",26344>();
      var10000[94] = (String)Constants.cs<"c",26345>();
      var10000[95] = (String)Constants.cs<"c",26346>();
      var10000[96] = (String)Constants.cs<"c",26347>();
      var10000[97] = (String)Constants.cs<"c",26348>();
      var10000[98] = (String)Constants.cs<"c",26349>();
      var10000[99] = (String)Constants.cs<"c",26350>();
      var10000[100] = (String)Constants.cs<"c",26351>();
      var10000[101] = (String)Constants.cs<"c",26352>();
      var10000[102] = (String)Constants.cs<"c",26353>();
      var10000[103] = (String)Constants.cs<"c",26354>();
      var10000[104] = (String)Constants.cs<"c",26355>();
      var10000[105] = (String)Constants.cs<"c",26356>();
      var10000[106] = (String)Constants.cs<"c",26357>();
      var10000[107] = (String)Constants.cs<"c",26358>();
      var10000[108] = (String)Constants.cs<"c",26359>();
      var10000[109] = (String)Constants.cs<"c",26360>();
      var10000[110] = (String)Constants.cs<"c",26361>();
      var10000[111] = (String)Constants.cs<"c",26362>();
      var10000[112] = (String)Constants.cs<"c",26363>();
      var10000[113] = (String)Constants.cs<"c",26364>();
      var10000[114] = (String)Constants.cs<"c",26365>();
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               h[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     h[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",26366>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",26367>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",43425>(), 0L);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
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
               h[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",26368>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",43426>(), 0L);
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
                     h[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",26369>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",26370>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",26371>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",43427>(), 0L);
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
         if (var8 != 'S' && var8 != 'B' && var8 != 'M' && var8 != 235) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 181) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'q') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'S') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'B') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'M') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",26372>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",26373>()))
            .append((String)Constants.cs<"c",26374>())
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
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
            (String)Constants.cs<"c",26375>() + (String)Constants.cs<"c",26376>() + var1 + (String)Constants.cs<"c",26377>() + var2.toString(), var5
         );
      }
   }
}
