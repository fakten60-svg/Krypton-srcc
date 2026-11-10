package dev.krypton;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class 7F {
   final 2D 0;
   final 9s 1;
   final LinkedHashMap 8;
   boolean 7;
   private static final long a = dev.krypton.d.a(7341054301815893635L, 3306628969532001274L, MethodHandles.lookup().lookupClass()).a(44269741025146L);
   private static final long[] b;
   private static final Integer[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[27];
   private static final String[] f = new String[27];

   _F/* $VF was: 7F*/(long var1, ByteBuffer var3, int var4) {
      var1 = a ^ var1;
      long var5 = (var1 ^ (long)Constants.cl<"c",43144>()) & (long)Constants.cl<"c",43145>();
      long var7 = (var1 ^ (long)Constants.cl<"c",43146>()) & (long)Constants.cl<"c",43147>();
      super();
      this.1 = new 9s(b<"t">((long)Constants.cl<"c",43148>(), var1), var5);
      this.8 = new LinkedHashMap(a<"d">((int)Constants.ci<"c",5120>(), (long)Constants.cl<"c",43149>() ^ var1), (float)Constants.cf<"c",807>(), true);
      this.0 = new 2D(var7, var3, var4);
   }

   double _/* $VF was: 2*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/lang/String
      // 007: astore 2
      // 008: dup
      // 009: bipush 0
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 3
      // 012: pop
      // 013: getstatic dev/krypton/7F.a J
      // 016: lload 3
      // 017: lxor
      // 018: lstore 3
      // 019: lload 3
      // 01a: dup2
      // 01b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43150 ]
      // 01e: lxor
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43151 ]
      // 022: land
      // 023: lstore 5
      // 025: pop2
      // 026: invokestatic dev/krypton/14.0 ()Ljava/lang/String;
      // 029: astore 7
      // 02b: aload 2
      // 02c: aload 7
      // 02e: ifnonnull 0a5
      // 031: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43152 ]
      // 034: lload 3
      // 035: invokedynamic ë (Ljava/lang/Object;JJ)I bsm=dev/krypton/7F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5121 ]
      // 03c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43153 ]
      // 03f: lload 3
      // 040: lxor
      // 041: invokedynamic d (IJ)I bsm=dev/krypton/7F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: if_icmple 091
      // 049: goto 050
      // 04c: invokestatic dev/krypton/7F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 04f: athrow
      // 050: aload 0
      // 051: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43154 ]
      // 054: lload 3
      // 055: invokedynamic ã (Ljava/lang/Object;JJ)Ldev/krypton/2D; bsm=dev/krypton/7F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: aload 2
      // 05b: aload 2
      // 05c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43155 ]
      // 05f: lload 3
      // 060: invokedynamic ë (Ljava/lang/Object;JJ)I bsm=dev/krypton/7F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: lload 5
      // 067: dup2_x1
      // 068: pop2
      // 069: bipush 3
      // 06a: anewarray 4
      // 06d: dup_x1
      // 06e: swap
      // 06f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 072: bipush 2
      // 073: swap
      // 074: aastore
      // 075: dup_x2
      // 076: dup_x2
      // 077: pop
      // 078: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 07b: bipush 1
      // 07c: swap
      // 07d: aastore
      // 07e: dup_x1
      // 07f: swap
      // 080: bipush 0
      // 081: swap
      // 082: aastore
      // 083: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43156 ]
      // 086: lload 3
      // 087: invokedynamic ë (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/7F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: dreturn
      // 08d: invokestatic dev/krypton/7F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 090: athrow
      // 091: aload 0
      // 092: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43157 ]
      // 095: lload 3
      // 096: invokedynamic ã (Ljava/lang/Object;JJ)Ljava/util/LinkedHashMap; bsm=dev/krypton/7F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: aload 2
      // 09c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43158 ]
      // 09f: lload 3
      // 0a0: invokedynamic ë (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/7F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: checkcast java/lang/Double
      // 0a8: astore 8
      // 0aa: aload 8
      // 0ac: aload 7
      // 0ae: ifnonnull 0bd
      // 0b1: ifnull 0c7
      // 0b4: goto 0bb
      // 0b7: invokestatic dev/krypton/7F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ba: athrow
      // 0bb: aload 8
      // 0bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43159 ]
      // 0c0: lload 3
      // 0c1: invokedynamic ë (Ljava/lang/Object;JJ)D bsm=dev/krypton/7F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: dreturn
      // 0c7: aload 0
      // 0c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43160 ]
      // 0cb: lload 3
      // 0cc: invokedynamic ã (Ljava/lang/Object;JJ)Ldev/krypton/2D; bsm=dev/krypton/7F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: aload 2
      // 0d2: aload 2
      // 0d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43161 ]
      // 0d6: lload 3
      // 0d7: invokedynamic ë (Ljava/lang/Object;JJ)I bsm=dev/krypton/7F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: lload 5
      // 0de: dup2_x1
      // 0df: pop2
      // 0e0: bipush 3
      // 0e1: anewarray 4
      // 0e4: dup_x1
      // 0e5: swap
      // 0e6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0e9: bipush 2
      // 0ea: swap
      // 0eb: aastore
      // 0ec: dup_x2
      // 0ed: dup_x2
      // 0ee: pop
      // 0ef: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f2: bipush 1
      // 0f3: swap
      // 0f4: aastore
      // 0f5: dup_x1
      // 0f6: swap
      // 0f7: bipush 0
      // 0f8: swap
      // 0f9: aastore
      // 0fa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43162 ]
      // 0fd: lload 3
      // 0fe: invokedynamic ë (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/7F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: dstore 9
      // 105: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43163 ]
      // 108: lload 3
      // 109: lcmp
      // 10a: ifle 1a3
      // 10d: aload 0
      // 10e: aload 7
      // 110: ifnonnull 1a2
      // 113: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43164 ]
      // 116: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43165 ]
      // 119: lload 3
      // 11a: lcmp
      // 11b: iflt 187
      // 11e: lload 3
      // 11f: invokedynamic ã (Ljava/lang/Object;JJ)Ljava/util/LinkedHashMap; bsm=dev/krypton/7F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43166 ]
      // 127: lload 3
      // 128: invokedynamic ë (Ljava/lang/Object;JJ)I bsm=dev/krypton/7F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5122 ]
      // 12f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43167 ]
      // 132: lload 3
      // 133: lxor
      // 134: invokedynamic d (IJ)I bsm=dev/krypton/7F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: if_icmplt 183
      // 13c: goto 143
      // 13f: invokestatic dev/krypton/7F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 142: athrow
      // 143: aload 0
      // 144: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43168 ]
      // 147: lload 3
      // 148: invokedynamic ã (Ljava/lang/Object;JJ)Ljava/util/LinkedHashMap; bsm=dev/krypton/7F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: aload 0
      // 14e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43169 ]
      // 151: lload 3
      // 152: invokedynamic ã (Ljava/lang/Object;JJ)Ljava/util/LinkedHashMap; bsm=dev/krypton/7F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43170 ]
      // 15a: lload 3
      // 15b: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/7F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 160: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43171 ]
      // 163: lload 3
      // 164: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/7F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43172 ]
      // 16c: lload 3
      // 16d: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/7F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43173 ]
      // 175: lload 3
      // 176: invokedynamic ë (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/7F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: pop
      // 17c: goto 183
      // 17f: invokestatic dev/krypton/7F.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 182: athrow
      // 183: aload 0
      // 184: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43174 ]
      // 187: lload 3
      // 188: invokedynamic ã (Ljava/lang/Object;JJ)Ljava/util/LinkedHashMap; bsm=dev/krypton/7F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18d: aload 2
      // 18e: dload 9
      // 190: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43175 ]
      // 193: lload 3
      // 194: invokedynamic x (DJJ)Ljava/lang/Double; bsm=dev/krypton/7F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 199: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43176 ]
      // 19c: lload 3
      // 19d: invokedynamic ë (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/7F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a2: pop
      // 1a3: dload 9
      // 1a5: dreturn
   }

   static {
      a();
      long var0 = a ^ 9546938374243L;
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
      String var6 = "*7FÌ¬Ú¸<JI\u0010{aþK¢1\u008f\u008d®Ì\n\u00991";
      int var7 = "*7FÌ¬Ú¸<JI\u0010{aþK¢1\u008f\u008d®Ì\n\u00991".length();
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
      c = new Integer[3];
   }

   private static 2Q a(2Q var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",43177>()) ^ (int)Constants.ci<"c",5123>();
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
                  Cipher.getInstance((String)Constants.cs<"c",26127>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",26128>()),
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
            throw new RuntimeException((String)Constants.cs<"c",26129>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",5124>()) << 24
            | (var10[5] & (int)Constants.ci<"c",5125>()) << 16
            | (var10[6] & (int)Constants.ci<"c",5126>()) << 8
            | var10[7] & (int)Constants.ci<"c",5127>();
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
            (String)Constants.cs<"c",26130>() + (String)Constants.cs<"c",26131>() + var1 + (String)Constants.cs<"c",26132>() + var2.toString(), var5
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
               case 0 -> 1;
               case 1 -> 18;
               case 2 -> 52;
               case 3 -> 56;
               case 4 -> 34;
               case 5 -> 25;
               case 6 -> 48;
               case 7 -> 24;
               case 8 -> 62;
               case 9 -> 55;
               case 10 -> 36;
               case 11 -> 49;
               case 12 -> 21;
               case 13 -> 22;
               case 14 -> 58;
               case 15 -> 4;
               case 16 -> 43;
               case 17 -> 60;
               case 18 -> 14;
               case 19 -> 40;
               case 20 -> 23;
               case 21 -> 37;
               case 22 -> 45;
               case 23 -> 38;
               case 24 -> 3;
               case 25 -> 39;
               case 26 -> 0;
               case 27 -> 26;
               case 28 -> 28;
               case 29 -> 33;
               case 30 -> 11;
               case 31 -> 17;
               case 32 -> 46;
               case 33 -> 13;
               case 34 -> 35;
               case 35 -> 59;
               case 36 -> 9;
               case 37 -> 2;
               case 38 -> 53;
               case 39 -> 42;
               case 40 -> 8;
               case 41 -> 30;
               case 42 -> 12;
               case 43 -> 27;
               case 44 -> 31;
               case 45 -> 57;
               case 46 -> 5;
               case 47 -> 54;
               case 48 -> 63;
               case 49 -> 7;
               case 50 -> 51;
               case 51 -> 19;
               case 52 -> 20;
               case 53 -> 44;
               case 54 -> 15;
               case 55 -> 16;
               case 56 -> 10;
               case 57 -> 47;
               case 58 -> 29;
               case 59 -> 61;
               case 60 -> 41;
               case 61 -> 50;
               case 62 -> 32;
               default -> 6;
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
      e[0] = (String)Constants.cs<"c",26133>();
      var10000[1] = (String)Constants.cs<"c",26134>();
      var10000[2] = (String)Constants.cs<"c",26135>();
      var10000[3] = (String)Constants.cs<"c",26136>();
      var10000[4] = double.class;
      f[4] = (String)Constants.cs<"c",26137>();
      var10000[5] = (String)Constants.cs<"c",26138>();
      var10000[6] = (String)Constants.cs<"c",26139>();
      var10000[7] = int.class;
      f[7] = (String)Constants.cs<"c",26140>();
      var10000[8] = (String)Constants.cs<"c",26141>();
      var10000[9] = (String)Constants.cs<"c",26142>();
      var10000[10] = (String)Constants.cs<"c",26143>();
      var10000[11] = (String)Constants.cs<"c",26144>();
      var10000[12] = (String)Constants.cs<"c",26145>();
      var10000[13] = (String)Constants.cs<"c",26146>();
      var10000[14] = (String)Constants.cs<"c",26147>();
      var10000[15] = (String)Constants.cs<"c",26148>();
      var10000[16] = (String)Constants.cs<"c",26149>();
      var10000[17] = (String)Constants.cs<"c",26150>();
      var10000[18] = (String)Constants.cs<"c",26151>();
      var10000[19] = (String)Constants.cs<"c",26152>();
      var10000[20] = (String)Constants.cs<"c",26153>();
      var10000[21] = (String)Constants.cs<"c",26154>();
      var10000[22] = (String)Constants.cs<"c",26155>();
      var10000[23] = (String)Constants.cs<"c",26156>();
      var10000[24] = (String)Constants.cs<"c",26157>();
      var10000[25] = (String)Constants.cs<"c",26158>();
      var10000[26] = (String)Constants.cs<"c",26159>();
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

            if (var12.getName().equals((String)Constants.cs<"c",26160>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",26161>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",43178>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",26162>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",43179>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",26163>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",26164>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",26165>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",43180>(), 0L);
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
         if (var8 != 227 && var8 != 203 && var8 != 't' && var8 != 'V') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 235) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'x') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 227) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 203) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 't') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",26166>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",26167>()))
            .append((String)Constants.cs<"c",26168>())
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
            (String)Constants.cs<"c",26169>() + (String)Constants.cs<"c",26170>() + var1 + (String)Constants.cs<"c",26171>() + var2.toString(), var5
         );
      }
   }
}
