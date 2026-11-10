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
import net.minecraft.class_1799;

public class 3A {
   private static final long a = dev.krypton.d.a(8019262341654890070L, -8612237867674223779L, MethodHandles.lookup().lookupClass()).a(213183627788419L);
   private static final long[] b;
   private static final Long[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[57];
   private static final String[] f = new String[57];

   private _A/* $VF was: 3A*/() {
   }

   public static void _/* $VF was: 7*/(Object[] var0) {
      9f var3 = (9f)var0[0];
      String var2 = (String)var0[1];
      String var1 = (String)var0[2];
      long var4 = (Long)var0[3];
      var4 = a ^ var4;
      long var6 = (var4 ^ (long)Constants.cl<"c",9943>()) & (long)Constants.cl<"c",9944>();
      Object[] var10007 = new Object[]{null, var3, var2, var1, null, a<"a">((int)Constants.ci<"c",1107>(), (long)Constants.cl<"c",9945>() ^ var4)};
      var10007[0] = var6;
      b<"U">(var10007, (long)Constants.cl<"c",9946>(), var4);
   }

   public static void _/* $VF was: 4*/(Object[] var0) {
      String var3 = (String)var0[1];
      9f var5 = (9f)var0[0];
      class_1799 var4 = (class_1799)var0[3];
      String var6 = (String)var0[2];
      long var1 = (Long)var0[4];
      var1 = a ^ var1;
      long var7 = (var1 ^ (long)Constants.cl<"c",9947>()) & (long)Constants.cl<"c",9948>();
      Object[] var10007 = new Object[]{null, var5, var3, var6, var4, a<"a">((int)Constants.ci<"c",1108>(), (long)Constants.cl<"c",9949>() ^ var1)};
      var10007[0] = var7;
      b<"U">(var10007, (long)Constants.cl<"c",9950>(), var1);
   }

   public static void _/* $VF was: 6*/(Object[] param0) {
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
      // 004: checkcast java/lang/String
      // 007: astore 8
      // 009: dup
      // 00a: bipush 3
      // 00b: aaload
      // 00c: checkcast java/lang/String
      // 00f: astore 6
      // 011: dup
      // 012: bipush 0
      // 013: aaload
      // 014: checkcast java/lang/Long
      // 017: invokevirtual java/lang/Long.longValue ()J
      // 01a: lstore 2
      // 01b: dup
      // 01c: bipush 5
      // 01d: aaload
      // 01e: checkcast java/lang/Long
      // 021: invokevirtual java/lang/Long.longValue ()J
      // 024: lstore 4
      // 026: dup
      // 027: bipush 4
      // 028: aaload
      // 029: checkcast net/minecraft/class_1799
      // 02c: astore 7
      // 02e: dup
      // 02f: bipush 1
      // 030: aaload
      // 031: checkcast dev/krypton/9f
      // 034: astore 1
      // 035: pop
      // 036: getstatic dev/krypton/3A.a J
      // 039: lload 2
      // 03a: lxor
      // 03b: lstore 2
      // 03c: lload 2
      // 03d: dup2
      // 03e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9951 ]
      // 041: lxor
      // 042: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9952 ]
      // 045: land
      // 046: lstore 9
      // 048: dup2
      // 049: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9953 ]
      // 04c: lxor
      // 04d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9954 ]
      // 050: land
      // 051: lstore 11
      // 053: dup2
      // 054: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9955 ]
      // 057: lxor
      // 058: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9956 ]
      // 05b: land
      // 05c: dup2
      // 05d: bipush 32
      // 05f: lushr
      // 060: l2i
      // 061: istore 13
      // 063: dup2
      // 064: bipush 32
      // 066: lshl
      // 067: bipush 48
      // 069: lushr
      // 06a: l2i
      // 06b: istore 14
      // 06d: dup2
      // 06e: bipush 48
      // 070: lshl
      // 071: bipush 48
      // 073: lushr
      // 074: l2i
      // 075: istore 15
      // 077: pop2
      // 078: dup2
      // 079: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9957 ]
      // 07c: lxor
      // 07d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9958 ]
      // 080: land
      // 081: lstore 16
      // 083: dup2
      // 084: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9959 ]
      // 087: lxor
      // 088: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9960 ]
      // 08b: land
      // 08c: lstore 18
      // 08e: dup2
      // 08f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9961 ]
      // 092: lxor
      // 093: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9962 ]
      // 096: land
      // 097: lstore 20
      // 099: pop2
      // 09a: invokestatic dev/krypton/2J.3 ()[Ldev/krypton/0Z;
      // 09d: astore 22
      // 09f: aload 7
      // 0a1: aload 22
      // 0a3: ifnull 0b2
      // 0a6: ifnull 0d6
      // 0a9: goto 0b0
      // 0ac: invokestatic dev/krypton/3A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0af: athrow
      // 0b0: aload 7
      // 0b2: aload 22
      // 0b4: ifnull 0d3
      // 0b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9963 ]
      // 0ba: lload 2
      // 0bb: invokedynamic £ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/3A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: ifne 0d6
      // 0c3: goto 0ca
      // 0c6: invokestatic dev/krypton/3A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c9: athrow
      // 0ca: aload 7
      // 0cc: goto 0d3
      // 0cf: invokestatic dev/krypton/3A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d2: athrow
      // 0d3: goto 0e0
      // 0d6: aload 1
      // 0d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9964 ]
      // 0da: lload 2
      // 0db: invokedynamic £ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/3A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: astore 23
      // 0e2: aload 1
      // 0e3: aload 8
      // 0e5: aload 6
      // 0e7: aload 23
      // 0e9: lload 4
      // 0eb: lload 20
      // 0ed: bipush 6
      // 0ef: anewarray 4
      // 0f2: dup_x2
      // 0f3: dup_x2
      // 0f4: pop
      // 0f5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f8: bipush 5
      // 0f9: swap
      // 0fa: aastore
      // 0fb: dup_x2
      // 0fc: dup_x2
      // 0fd: pop
      // 0fe: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 101: bipush 4
      // 102: swap
      // 103: aastore
      // 104: dup_x1
      // 105: swap
      // 106: bipush 3
      // 107: swap
      // 108: aastore
      // 109: dup_x1
      // 10a: swap
      // 10b: bipush 2
      // 10c: swap
      // 10d: aastore
      // 10e: dup_x1
      // 10f: swap
      // 110: bipush 1
      // 111: swap
      // 112: aastore
      // 113: dup_x1
      // 114: swap
      // 115: bipush 0
      // 116: swap
      // 117: aastore
      // 118: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9965 ]
      // 11b: lload 2
      // 11c: invokedynamic U (Ljava/lang/Object;JJ)Z bsm=dev/krypton/3A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: ifeq 129
      // 124: return
      // 125: invokestatic dev/krypton/3A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 128: athrow
      // 129: new dev/krypton/1F
      // 12c: dup
      // 12d: lload 18
      // 12f: aload 8
      // 131: invokespecial dev/krypton/1F.<init> (JLjava/lang/String;)V
      // 134: astore 24
      // 136: aload 6
      // 138: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9966 ]
      // 13b: lload 2
      // 13c: lcmp
      // 13d: iflt 151
      // 140: aload 22
      // 142: ifnull 151
      // 145: ifnull 174
      // 148: goto 14f
      // 14b: invokestatic dev/krypton/3A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 14e: athrow
      // 14f: aload 6
      // 151: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9967 ]
      // 154: lload 2
      // 155: invokedynamic £ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/3A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: ifne 174
      // 15d: aload 24
      // 15f: aload 6
      // 161: lload 11
      // 163: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9968 ]
      // 166: lload 2
      // 167: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJJ)Ldev/krypton/1F; bsm=dev/krypton/3A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: pop
      // 16d: goto 174
      // 170: invokestatic dev/krypton/3A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 173: athrow
      // 174: aload 23
      // 176: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9969 ]
      // 179: lload 2
      // 17a: lcmp
      // 17b: iflt 18f
      // 17e: aload 22
      // 180: ifnull 18f
      // 183: ifnull 1c4
      // 186: goto 18d
      // 189: invokestatic dev/krypton/3A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 18c: athrow
      // 18d: aload 23
      // 18f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9970 ]
      // 192: lload 2
      // 193: invokedynamic £ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/3A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 198: ifne 1c4
      // 19b: aload 24
      // 19d: aload 23
      // 19f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9971 ]
      // 1a2: lload 2
      // 1a3: invokedynamic £ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/3A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8: iload 13
      // 1aa: swap
      // 1ab: iload 14
      // 1ad: i2s
      // 1ae: swap
      // 1af: iload 15
      // 1b1: i2c
      // 1b2: swap
      // 1b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9972 ]
      // 1b6: lload 2
      // 1b7: invokedynamic £ (Ljava/lang/Object;ISCLjava/lang/Object;JJ)Ldev/krypton/1F; bsm=dev/krypton/3A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bc: pop
      // 1bd: goto 1c4
      // 1c0: invokestatic dev/krypton/3A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1c3: athrow
      // 1c4: aload 24
      // 1c6: lload 4
      // 1c8: lload 16
      // 1ca: bipush 2
      // 1cb: anewarray 4
      // 1ce: dup_x2
      // 1cf: dup_x2
      // 1d0: pop
      // 1d1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1d4: bipush 1
      // 1d5: swap
      // 1d6: aastore
      // 1d7: dup_x2
      // 1d8: dup_x2
      // 1d9: pop
      // 1da: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1dd: bipush 0
      // 1de: swap
      // 1df: aastore
      // 1e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9973 ]
      // 1e3: lload 2
      // 1e4: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/1F; bsm=dev/krypton/3A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e9: pop
      // 1ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9974 ]
      // 1ed: lload 2
      // 1ee: invokedynamic À (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/3A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9975 ]
      // 1f6: lload 2
      // 1f7: lcmp
      // 1f8: iflt 213
      // 1fb: aload 22
      // 1fd: ifnull 213
      // 200: ifnull 267
      // 203: goto 20a
      // 206: invokestatic dev/krypton/3A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 209: athrow
      // 20a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9976 ]
      // 20d: lload 2
      // 20e: invokedynamic À (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/3A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 213: aload 22
      // 215: ifnull 23b
      // 218: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9977 ]
      // 21b: lload 2
      // 21c: invokedynamic £ (Ljava/lang/Object;JJ)Lnet/minecraft/class_374; bsm=dev/krypton/3A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 221: ifnull 267
      // 224: goto 22b
      // 227: invokestatic dev/krypton/3A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 22a: athrow
      // 22b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9978 ]
      // 22e: lload 2
      // 22f: invokedynamic À (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/3A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 234: goto 23b
      // 237: invokestatic dev/krypton/3A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 23a: athrow
      // 23b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9979 ]
      // 23e: lload 2
      // 23f: invokedynamic £ (Ljava/lang/Object;JJ)Lnet/minecraft/class_374; bsm=dev/krypton/3A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 244: aload 24
      // 246: lload 9
      // 248: bipush 1
      // 249: anewarray 4
      // 24c: dup_x2
      // 24d: dup_x2
      // 24e: pop
      // 24f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 252: bipush 0
      // 253: swap
      // 254: aastore
      // 255: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9980 ]
      // 258: lload 2
      // 259: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/74; bsm=dev/krypton/3A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9981 ]
      // 261: lload 2
      // 262: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 267: return
   }

   public static boolean _/* $VF was: 4*/(Object[] param0) {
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
      // 004: checkcast java/lang/String
      // 007: astore 8
      // 009: dup
      // 00a: bipush 5
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 3
      // 013: dup
      // 014: bipush 4
      // 015: aaload
      // 016: checkcast java/lang/Long
      // 019: invokevirtual java/lang/Long.longValue ()J
      // 01c: lstore 1
      // 01d: dup
      // 01e: bipush 3
      // 01f: aaload
      // 020: checkcast net/minecraft/class_1799
      // 023: astore 6
      // 025: dup
      // 026: bipush 1
      // 027: aaload
      // 028: checkcast java/lang/String
      // 02b: astore 7
      // 02d: dup
      // 02e: bipush 0
      // 02f: aaload
      // 030: checkcast dev/krypton/9f
      // 033: astore 5
      // 035: pop
      // 036: getstatic dev/krypton/3A.a J
      // 039: lload 3
      // 03a: lxor
      // 03b: lstore 3
      // 03c: lload 3
      // 03d: dup2
      // 03e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9982 ]
      // 041: lxor
      // 042: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9983 ]
      // 045: land
      // 046: lstore 9
      // 048: dup2
      // 049: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9984 ]
      // 04c: lxor
      // 04d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9985 ]
      // 050: land
      // 051: lstore 11
      // 053: dup2
      // 054: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9986 ]
      // 057: lxor
      // 058: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9987 ]
      // 05b: land
      // 05c: lstore 13
      // 05e: dup2
      // 05f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9988 ]
      // 062: lxor
      // 063: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9989 ]
      // 066: land
      // 067: lstore 15
      // 069: pop2
      // 06a: invokestatic dev/krypton/2J.3 ()[Ldev/krypton/0Z;
      // 06d: astore 17
      // 06f: aconst_null
      // 070: astore 18
      // 072: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9990 ]
      // 075: lload 3
      // 076: invokedynamic À (JJ)Ldev/krypton/2E; bsm=dev/krypton/3A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: aload 17
      // 07d: ifnull 093
      // 080: ifnull 10e
      // 083: goto 08a
      // 086: invokestatic dev/krypton/3A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 089: athrow
      // 08a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9991 ]
      // 08d: lload 3
      // 08e: invokedynamic À (JJ)Ldev/krypton/2E; bsm=dev/krypton/3A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: aload 17
      // 095: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9992 ]
      // 098: lload 3
      // 099: lcmp
      // 09a: ifle 0e1
      // 09d: ifnull 0d2
      // 0a0: lload 11
      // 0a2: bipush 1
      // 0a3: anewarray 4
      // 0a6: dup_x2
      // 0a7: dup_x2
      // 0a8: pop
      // 0a9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ac: bipush 0
      // 0ad: swap
      // 0ae: aastore
      // 0af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9993 ]
      // 0b2: lload 3
      // 0b3: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2W; bsm=dev/krypton/3A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: ifnull 10e
      // 0bb: goto 0c2
      // 0be: invokestatic dev/krypton/3A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c1: athrow
      // 0c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9994 ]
      // 0c5: lload 3
      // 0c6: invokedynamic À (JJ)Ldev/krypton/2E; bsm=dev/krypton/3A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: goto 0d2
      // 0ce: invokestatic dev/krypton/3A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d1: athrow
      // 0d2: lload 11
      // 0d4: bipush 1
      // 0d5: anewarray 4
      // 0d8: dup_x2
      // 0d9: dup_x2
      // 0da: pop
      // 0db: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0de: bipush 0
      // 0df: swap
      // 0e0: aastore
      // 0e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9995 ]
      // 0e4: lload 3
      // 0e5: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2W; bsm=dev/krypton/3A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: ldc dev/krypton/6n
      // 0ec: lload 13
      // 0ee: bipush 2
      // 0ef: anewarray 4
      // 0f2: dup_x2
      // 0f3: dup_x2
      // 0f4: pop
      // 0f5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f8: bipush 1
      // 0f9: swap
      // 0fa: aastore
      // 0fb: dup_x1
      // 0fc: swap
      // 0fd: bipush 0
      // 0fe: swap
      // 0ff: aastore
      // 100: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9996 ]
      // 103: lload 3
      // 104: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/5u; bsm=dev/krypton/3A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: checkcast dev/krypton/6n
      // 10c: astore 18
      // 10e: aload 18
      // 110: lload 3
      // 111: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9997 ]
      // 114: lcmp
      // 115: ifge 129
      // 118: aload 17
      // 11a: ifnull 129
      // 11d: ifnull 150
      // 120: goto 127
      // 123: invokestatic dev/krypton/3A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 126: athrow
      // 127: aload 18
      // 129: lload 9
      // 12b: bipush 1
      // 12c: anewarray 4
      // 12f: dup_x2
      // 130: dup_x2
      // 131: pop
      // 132: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 135: bipush 0
      // 136: swap
      // 137: aastore
      // 138: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9998 ]
      // 13b: lload 3
      // 13c: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/3A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: aload 17
      // 143: ifnull 151
      // 146: ifne 152
      // 149: goto 150
      // 14c: invokestatic dev/krypton/3A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 14f: athrow
      // 150: bipush 0
      // 151: ireturn
      // 152: aload 6
      // 154: lload 3
      // 155: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9999 ]
      // 158: lcmp
      // 159: ifge 16d
      // 15c: aload 17
      // 15e: ifnull 16d
      // 161: ifnull 191
      // 164: goto 16b
      // 167: invokestatic dev/krypton/3A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 16a: athrow
      // 16b: aload 6
      // 16d: aload 17
      // 16f: ifnull 18e
      // 172: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10000 ]
      // 175: lload 3
      // 176: invokedynamic £ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/3A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: ifne 191
      // 17e: goto 185
      // 181: invokestatic dev/krypton/3A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 184: athrow
      // 185: aload 6
      // 187: goto 18e
      // 18a: invokestatic dev/krypton/3A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 18d: athrow
      // 18e: goto 19c
      // 191: aload 5
      // 193: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10001 ]
      // 196: lload 3
      // 197: invokedynamic £ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/3A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19c: astore 19
      // 19e: aload 18
      // 1a0: aload 5
      // 1a2: aload 7
      // 1a4: aload 8
      // 1a6: lload 15
      // 1a8: aload 19
      // 1aa: lload 1
      // 1ab: bipush 6
      // 1ad: anewarray 4
      // 1b0: dup_x2
      // 1b1: dup_x2
      // 1b2: pop
      // 1b3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1b6: bipush 5
      // 1b7: swap
      // 1b8: aastore
      // 1b9: dup_x1
      // 1ba: swap
      // 1bb: bipush 4
      // 1bc: swap
      // 1bd: aastore
      // 1be: dup_x2
      // 1bf: dup_x2
      // 1c0: pop
      // 1c1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1c4: bipush 3
      // 1c5: swap
      // 1c6: aastore
      // 1c7: dup_x1
      // 1c8: swap
      // 1c9: bipush 2
      // 1ca: swap
      // 1cb: aastore
      // 1cc: dup_x1
      // 1cd: swap
      // 1ce: bipush 1
      // 1cf: swap
      // 1d0: aastore
      // 1d1: dup_x1
      // 1d2: swap
      // 1d3: bipush 0
      // 1d4: swap
      // 1d5: aastore
      // 1d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10002 ]
      // 1d9: lload 3
      // 1da: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1df: bipush 1
      // 1e0: ireturn
   }

   public static boolean _/* $VF was: 3*/(Object[] param0) {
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
      // 00a: lstore 5
      // 00c: dup
      // 00d: bipush 1
      // 00e: aaload
      // 00f: checkcast java/lang/String
      // 012: astore 3
      // 013: dup
      // 014: bipush 5
      // 015: aaload
      // 016: checkcast java/lang/Long
      // 019: invokevirtual java/lang/Long.longValue ()J
      // 01c: lstore 7
      // 01e: dup
      // 01f: bipush 4
      // 020: aaload
      // 021: checkcast net/minecraft/class_1799
      // 024: astore 1
      // 025: dup
      // 026: bipush 0
      // 027: aaload
      // 028: checkcast dev/krypton/9f
      // 02b: astore 2
      // 02c: dup
      // 02d: bipush 2
      // 02e: aaload
      // 02f: checkcast java/lang/String
      // 032: astore 4
      // 034: pop
      // 035: getstatic dev/krypton/3A.a J
      // 038: lload 5
      // 03a: lxor
      // 03b: lstore 5
      // 03d: lload 5
      // 03f: dup2
      // 040: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10003 ]
      // 043: lxor
      // 044: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10004 ]
      // 047: land
      // 048: lstore 9
      // 04a: dup2
      // 04b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10005 ]
      // 04e: lxor
      // 04f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10006 ]
      // 052: land
      // 053: lstore 11
      // 055: dup2
      // 056: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10007 ]
      // 059: lxor
      // 05a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10008 ]
      // 05d: land
      // 05e: lstore 13
      // 060: pop2
      // 061: invokestatic dev/krypton/2J.3 ()[Ldev/krypton/0Z;
      // 064: astore 15
      // 066: aconst_null
      // 067: astore 16
      // 069: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10009 ]
      // 06c: lload 5
      // 06e: invokedynamic À (JJ)Ldev/krypton/2E; bsm=dev/krypton/3A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: aload 15
      // 075: ifnull 08c
      // 078: ifnull 10c
      // 07b: goto 082
      // 07e: invokestatic dev/krypton/3A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 081: athrow
      // 082: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10010 ]
      // 085: lload 5
      // 087: invokedynamic À (JJ)Ldev/krypton/2E; bsm=dev/krypton/3A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: aload 15
      // 08e: lload 5
      // 090: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10011 ]
      // 093: lcmp
      // 094: ifgt 0dd
      // 097: ifnull 0ce
      // 09a: lload 9
      // 09c: bipush 1
      // 09d: anewarray 4
      // 0a0: dup_x2
      // 0a1: dup_x2
      // 0a2: pop
      // 0a3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a6: bipush 0
      // 0a7: swap
      // 0a8: aastore
      // 0a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10012 ]
      // 0ac: lload 5
      // 0ae: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2W; bsm=dev/krypton/3A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: ifnull 10c
      // 0b6: goto 0bd
      // 0b9: invokestatic dev/krypton/3A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0bc: athrow
      // 0bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10013 ]
      // 0c0: lload 5
      // 0c2: invokedynamic À (JJ)Ldev/krypton/2E; bsm=dev/krypton/3A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: goto 0ce
      // 0ca: invokestatic dev/krypton/3A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0cd: athrow
      // 0ce: lload 9
      // 0d0: bipush 1
      // 0d1: anewarray 4
      // 0d4: dup_x2
      // 0d5: dup_x2
      // 0d6: pop
      // 0d7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0da: bipush 0
      // 0db: swap
      // 0dc: aastore
      // 0dd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10014 ]
      // 0e0: lload 5
      // 0e2: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2W; bsm=dev/krypton/3A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: ldc dev/krypton/6n
      // 0e9: lload 13
      // 0eb: bipush 2
      // 0ec: anewarray 4
      // 0ef: dup_x2
      // 0f0: dup_x2
      // 0f1: pop
      // 0f2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f5: bipush 1
      // 0f6: swap
      // 0f7: aastore
      // 0f8: dup_x1
      // 0f9: swap
      // 0fa: bipush 0
      // 0fb: swap
      // 0fc: aastore
      // 0fd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10015 ]
      // 100: lload 5
      // 102: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/5u; bsm=dev/krypton/3A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: checkcast dev/krypton/6n
      // 10a: astore 16
      // 10c: aload 16
      // 10e: ifnonnull 117
      // 111: bipush 0
      // 112: ireturn
      // 113: invokestatic dev/krypton/3A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 116: athrow
      // 117: aload 1
      // 118: lload 5
      // 11a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10016 ]
      // 11d: lcmp
      // 11e: ifge 131
      // 121: aload 15
      // 123: ifnull 131
      // 126: ifnull 155
      // 129: goto 130
      // 12c: invokestatic dev/krypton/3A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 12f: athrow
      // 130: aload 1
      // 131: aload 15
      // 133: ifnull 152
      // 136: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10017 ]
      // 139: lload 5
      // 13b: invokedynamic £ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/3A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: ifne 155
      // 143: goto 14a
      // 146: invokestatic dev/krypton/3A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 149: athrow
      // 14a: aload 1
      // 14b: goto 152
      // 14e: invokestatic dev/krypton/3A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 151: athrow
      // 152: goto 160
      // 155: aload 2
      // 156: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10018 ]
      // 159: lload 5
      // 15b: invokedynamic £ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/3A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 160: astore 17
      // 162: aload 16
      // 164: aload 2
      // 165: aload 3
      // 166: aload 4
      // 168: aload 17
      // 16a: lload 7
      // 16c: lload 11
      // 16e: bipush 6
      // 170: anewarray 4
      // 173: dup_x2
      // 174: dup_x2
      // 175: pop
      // 176: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 179: bipush 5
      // 17a: swap
      // 17b: aastore
      // 17c: dup_x2
      // 17d: dup_x2
      // 17e: pop
      // 17f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 182: bipush 4
      // 183: swap
      // 184: aastore
      // 185: dup_x1
      // 186: swap
      // 187: bipush 3
      // 188: swap
      // 189: aastore
      // 18a: dup_x1
      // 18b: swap
      // 18c: bipush 2
      // 18d: swap
      // 18e: aastore
      // 18f: dup_x1
      // 190: swap
      // 191: bipush 1
      // 192: swap
      // 193: aastore
      // 194: dup_x1
      // 195: swap
      // 196: bipush 0
      // 197: swap
      // 198: aastore
      // 199: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10019 ]
      // 19c: lload 5
      // 19e: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a3: bipush 1
      // 1a4: ireturn
   }

   public static void _/* $VF was: 3*/(Object[] var0) {
      long var3 = (Long)var0[0];
      String var1 = (String)var0[2];
      String var2 = (String)var0[1];
      var3 = a ^ var3;
      long var5 = (var3 ^ (long)Constants.cl<"c",10020>()) & (long)Constants.cl<"c",10021>();
      b<"U">(new Object[]{b<"À">((long)Constants.cl<"c",10022>(), var3), var2, var1, var5}, (long)Constants.cl<"c",10023>(), var3);
   }

   public static void _/* $VF was: 0*/(Object[] var0) {
      String var2 = (String)var0[2];
      long var3 = (Long)var0[0];
      String var1 = (String)var0[1];
      var3 = a ^ var3;
      long var5 = (var3 ^ (long)Constants.cl<"c",10024>()) & (long)Constants.cl<"c",10025>();
      b<"U">(new Object[]{b<"À">((long)Constants.cl<"c",10026>(), var3), var1, var2, var5}, (long)Constants.cl<"c",10027>(), var3);
   }

   public static void _/* $VF was: 2*/(Object[] var0) {
      String var1 = (String)var0[0];
      String var4 = (String)var0[1];
      long var2 = (Long)var0[2];
      var2 = a ^ var2;
      long var5 = (var2 ^ (long)Constants.cl<"c",10028>()) & (long)Constants.cl<"c",10029>();
      b<"U">(new Object[]{b<"À">((long)Constants.cl<"c",10030>(), var2), var1, var4, var5}, (long)Constants.cl<"c",10031>(), var2);
   }

   public static void _/* $VF was: 5*/(Object[] var0) {
      long var1 = (Long)var0[2];
      String var3 = (String)var0[1];
      String var4 = (String)var0[0];
      var1 = a ^ var1;
      long var5 = (var1 ^ (long)Constants.cl<"c",10032>()) & (long)Constants.cl<"c",10033>();
      b<"U">(new Object[]{b<"À">((long)Constants.cl<"c",10034>(), var1), var4, var3, var5}, (long)Constants.cl<"c",10035>(), var1);
   }

   public static void _/* $VF was: 1*/(Object[] var0) {
      long var2 = (Long)var0[0];
      String var4 = (String)var0[1];
      String var1 = (String)var0[2];
      var2 = a ^ var2;
      long var5 = (var2 ^ (long)Constants.cl<"c",10036>()) & (long)Constants.cl<"c",10037>();
      9f var10000 = b<"À">((long)Constants.cl<"c",10038>(), var2);
      Object[] var10007 = new Object[]{null, null, null, null, null, a<"a">((int)Constants.ci<"c",1109>(), (long)Constants.cl<"c",10039>() ^ var2)};
      var10007[3] = var5;
      var10007[2] = var1;
      var10007[1] = var4;
      var10007[0] = var10000;
      b<"U">(var10007, (long)Constants.cl<"c",10040>(), var2);
   }

   static {
      a.b804821ee8d998c32.a.init(3A.class, 96);
      a();
      long var0 = a ^ 53025771602848L;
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
      String var6 = "Ñ8\u009fF\"\u0088Í#¨ÅW·gÌN\f";
      int var7 = "Ñ8\u009fF\"\u0088Í#¨ÅW·gÌN\f".length();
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
      c = new Long[2];
   }

   private static 2Q a(2Q var0) {
      return var0;
   }

   private static long a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",10041>()) ^ (int)Constants.ci<"c",1110>();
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
                  Cipher.getInstance((String)Constants.cs<"c",6540>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",6541>()),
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
            throw new RuntimeException((String)Constants.cs<"c",6542>(), var14);
         }

         long var15 = (var10[0] & (long)Constants.cl<"c",10042>()) << 56
            | (var10[1] & (long)Constants.cl<"c",10043>()) << 48
            | (var10[2] & (long)Constants.cl<"c",10044>()) << 40
            | (var10[3] & (long)Constants.cl<"c",10045>()) << 32
            | (var10[4] & (long)Constants.cl<"c",10046>()) << 24
            | (var10[5] & (long)Constants.cl<"c",10047>()) << 16
            | (var10[6] & (long)Constants.cl<"c",10048>()) << 8
            | var10[7] & (long)Constants.cl<"c",10049>();
         c[var3] = var15;
      }

      return c[var3];
   }

   private static long a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = a(var4, var5);
      MethodHandle var9 = MethodHandles.constant(long.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var9, 0, int.class, long.class));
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
            (String)Constants.cs<"c",6543>() + (String)Constants.cs<"c",6544>() + var1 + (String)Constants.cs<"c",6545>() + var2.toString(), var5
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
               case 0 -> 3;
               case 1 -> 60;
               case 2 -> 7;
               case 3 -> 45;
               case 4 -> 39;
               case 5 -> 2;
               case 6 -> 24;
               case 7 -> 44;
               case 8 -> 48;
               case 9 -> 40;
               case 10 -> 33;
               case 11 -> 12;
               case 12 -> 10;
               case 13 -> 63;
               case 14 -> 54;
               case 15 -> 28;
               case 16 -> 51;
               case 17 -> 50;
               case 18 -> 19;
               case 19 -> 25;
               case 20 -> 11;
               case 21 -> 37;
               case 22 -> 0;
               case 23 -> 56;
               case 24 -> 34;
               case 25 -> 55;
               case 26 -> 22;
               case 27 -> 36;
               case 28 -> 49;
               case 29 -> 21;
               case 30 -> 61;
               case 31 -> 13;
               case 32 -> 59;
               case 33 -> 8;
               case 34 -> 20;
               case 35 -> 27;
               case 36 -> 58;
               case 37 -> 47;
               case 38 -> 31;
               case 39 -> 6;
               case 40 -> 29;
               case 41 -> 18;
               case 42 -> 35;
               case 43 -> 41;
               case 44 -> 38;
               case 45 -> 23;
               case 46 -> 53;
               case 47 -> 46;
               case 48 -> 16;
               case 49 -> 30;
               case 50 -> 14;
               case 51 -> 9;
               case 52 -> 62;
               case 53 -> 57;
               case 54 -> 52;
               case 55 -> 43;
               case 56 -> 5;
               case 57 -> 17;
               case 58 -> 1;
               case 59 -> 15;
               case 60 -> 32;
               case 61 -> 4;
               case 62 -> 42;
               default -> 26;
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
      e[0] = (String)Constants.cs<"c",6546>();
      var10000[1] = (String)Constants.cs<"c",6547>();
      var10000[2] = void.class;
      f[2] = (String)Constants.cs<"c",6548>();
      var10000[3] = (String)Constants.cs<"c",6549>();
      var10000[4] = boolean.class;
      f[4] = (String)Constants.cs<"c",6550>();
      var10000[5] = (String)Constants.cs<"c",6551>();
      var10000[6] = (String)Constants.cs<"c",6552>();
      var10000[7] = (String)Constants.cs<"c",6553>();
      var10000[8] = (String)Constants.cs<"c",6554>();
      var10000[9] = (String)Constants.cs<"c",6555>();
      var10000[10] = (String)Constants.cs<"c",6556>();
      var10000[11] = (String)Constants.cs<"c",6557>();
      var10000[12] = (String)Constants.cs<"c",6558>();
      var10000[13] = (String)Constants.cs<"c",6559>();
      var10000[14] = (String)Constants.cs<"c",6560>();
      var10000[15] = (String)Constants.cs<"c",6561>();
      var10000[16] = (String)Constants.cs<"c",6562>();
      var10000[17] = (String)Constants.cs<"c",6563>();
      var10000[18] = (String)Constants.cs<"c",6564>();
      var10000[19] = (String)Constants.cs<"c",6565>();
      var10000[20] = long.class;
      f[20] = (String)Constants.cs<"c",6566>();
      var10000[21] = (String)Constants.cs<"c",6567>();
      var10000[22] = (String)Constants.cs<"c",6568>();
      var10000[23] = (String)Constants.cs<"c",6569>();
      var10000[24] = int.class;
      f[24] = (String)Constants.cs<"c",6570>();
      var10000[25] = short.class;
      f[25] = (String)Constants.cs<"c",6571>();
      var10000[26] = char.class;
      f[26] = (String)Constants.cs<"c",6572>();
      var10000[27] = (String)Constants.cs<"c",6573>();
      var10000[28] = (String)Constants.cs<"c",6574>();
      var10000[29] = (String)Constants.cs<"c",6575>();
      var10000[30] = (String)Constants.cs<"c",6576>();
      var10000[31] = (String)Constants.cs<"c",6577>();
      var10000[32] = (String)Constants.cs<"c",6578>();
      var10000[33] = (String)Constants.cs<"c",6579>();
      var10000[34] = (String)Constants.cs<"c",6580>();
      var10000[35] = (String)Constants.cs<"c",6581>();
      var10000[36] = (String)Constants.cs<"c",6582>();
      var10000[37] = (String)Constants.cs<"c",6583>();
      var10000[38] = (String)Constants.cs<"c",6584>();
      var10000[39] = (String)Constants.cs<"c",6585>();
      var10000[40] = (String)Constants.cs<"c",6586>();
      var10000[41] = (String)Constants.cs<"c",6587>();
      var10000[42] = (String)Constants.cs<"c",6588>();
      var10000[43] = (String)Constants.cs<"c",6589>();
      var10000[44] = (String)Constants.cs<"c",6590>();
      var10000[45] = (String)Constants.cs<"c",6591>();
      var10000[46] = (String)Constants.cs<"c",6592>();
      var10000[47] = (String)Constants.cs<"c",6593>();
      var10000[48] = (String)Constants.cs<"c",6594>();
      var10000[49] = (String)Constants.cs<"c",6595>();
      var10000[50] = (String)Constants.cs<"c",6596>();
      var10000[51] = (String)Constants.cs<"c",6597>();
      var10000[52] = (String)Constants.cs<"c",6598>();
      var10000[53] = (String)Constants.cs<"c",6599>();
      var10000[54] = (String)Constants.cs<"c",6600>();
      var10000[55] = (String)Constants.cs<"c",6601>();
      var10000[56] = (String)Constants.cs<"c",6602>();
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

            if (var12.getName().equals((String)Constants.cs<"c",6603>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",6604>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",10050>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",6605>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",10051>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",6606>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",6607>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",6608>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",10052>(), 0L);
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
         if (var8 != 207 && var8 != 162 && var8 != 192 && var8 != 244) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 163) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'U') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 207) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 162) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 192) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",6609>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",6610>()))
            .append((String)Constants.cs<"c",6611>())
            .append(var15.toString());
         throw new RuntimeException(var13.toString());
      }
   }

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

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
            (String)Constants.cs<"c",6612>() + (String)Constants.cs<"c",6613>() + var1 + (String)Constants.cs<"c",6614>() + var2.toString(), var5
         );
      }
   }
}
