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

public class 5Z extends 5u {
   private 4X 1;
   private 4X 5;
   private 4j 0;
   private 4j 4;
   private 4X 6;
   private int 2;
   private int 85;
   private boolean 9;
   private boolean 8;
   private boolean 3;
   private static final long b = dev.krypton.d.a(-1380219237604714599L, -6151665743309343774L, MethodHandles.lookup().lookupClass()).a(190056619308456L);
   private static final long[] c;
   private static final Integer[] d;
   private static final Map e = new HashMap(13);
   private static final Object[] i = new Object[74];
   private static final String[] j = new String[74];

   public _Z/* $VF was: 5Z*/(int var1, char var2, int var3) {
      long var4 = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ b;
      long var6 = (var4 ^ (long)Constants.cl<"c",28199>()) & (long)Constants.cl<"c",28200>();
      super(var6);
      c<"Ä">(this, a<"n">((int)Constants.ci<"c",3064>(), (long)Constants.cl<"c",28201>() ^ var4), (long)Constants.cl<"c",28202>(), var4);
      c<"Ä">(this, a<"n">((int)Constants.ci<"c",3065>(), (long)Constants.cl<"c",28203>() ^ var4), (long)Constants.cl<"c",28204>(), var4);
      c<"Ä">(this, (boolean)a<"n">((int)Constants.ci<"c",3066>(), (long)Constants.cl<"c",28205>() ^ var4), (long)Constants.cl<"c",28206>(), var4);
   }

   @Override
   public native void _/* $VF was: 0*/(Object[] var1);

   @Override
   public native void _/* $VF was: 4*/();

   @3T
   public void _/* $VF was: 9*/(4a param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/5Z.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28207 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28208 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28209 ]
      // 011: land
      // 012: lstore 4
      // 014: dup2
      // 015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28210 ]
      // 018: lxor
      // 019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28211 ]
      // 01c: land
      // 01d: lstore 6
      // 01f: dup2
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28212 ]
      // 023: lxor
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28213 ]
      // 027: land
      // 028: lstore 8
      // 02a: dup2
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28214 ]
      // 02e: lxor
      // 02f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28215 ]
      // 032: land
      // 033: lstore 10
      // 035: dup2
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28216 ]
      // 039: lxor
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28217 ]
      // 03d: land
      // 03e: dup2
      // 03f: bipush 48
      // 041: lushr
      // 042: l2i
      // 043: istore 12
      // 045: dup2
      // 046: bipush 16
      // 048: lshl
      // 049: bipush 16
      // 04b: lushr
      // 04c: lstore 13
      // 04e: pop2
      // 04f: dup2
      // 050: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28218 ]
      // 053: lxor
      // 054: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28219 ]
      // 057: land
      // 058: lstore 15
      // 05a: pop2
      // 05b: invokestatic dev/krypton/9J.5 ()[Ldev/krypton/0Z;
      // 05e: astore 17
      // 060: aload 0
      // 061: aload 17
      // 063: ifnull 088
      // 066: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28220 ]
      // 069: lload 2
      // 06a: invokedynamic G (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28221 ]
      // 072: lload 2
      // 073: invokedynamic G (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: ifnull 087
      // 07b: goto 082
      // 07e: invokestatic dev/krypton/5Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 081: athrow
      // 082: return
      // 083: invokestatic dev/krypton/5Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 086: athrow
      // 087: aload 0
      // 088: aload 17
      // 08a: ifnull 0bc
      // 08d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28222 ]
      // 090: lload 2
      // 091: invokedynamic G (Ljava/lang/Object;JJ)I bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: ifle 0bb
      // 099: goto 0a0
      // 09c: invokestatic dev/krypton/5Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 09f: athrow
      // 0a0: aload 0
      // 0a1: dup
      // 0a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28223 ]
      // 0a5: lload 2
      // 0a6: invokedynamic G (Ljava/lang/Object;JJ)I bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: bipush 1
      // 0ac: isub
      // 0ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28224 ]
      // 0b0: lload 2
      // 0b1: invokedynamic Ä (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: return
      // 0b7: invokestatic dev/krypton/5Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ba: athrow
      // 0bb: aload 0
      // 0bc: aload 17
      // 0be: ifnull 170
      // 0c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28225 ]
      // 0c4: lload 2
      // 0c5: invokedynamic G (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: ifne 16f
      // 0cd: goto 0d4
      // 0d0: invokestatic dev/krypton/5Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d3: athrow
      // 0d4: aload 0
      // 0d5: aload 17
      // 0d7: ifnull 143
      // 0da: goto 0e1
      // 0dd: invokestatic dev/krypton/5Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0e0: athrow
      // 0e1: iload 12
      // 0e3: i2c
      // 0e4: lload 13
      // 0e6: bipush 2
      // 0e7: anewarray 167
      // 0ea: dup_x2
      // 0eb: dup_x2
      // 0ec: pop
      // 0ed: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f0: bipush 1
      // 0f1: swap
      // 0f2: aastore
      // 0f3: dup_x1
      // 0f4: swap
      // 0f5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0f8: bipush 0
      // 0f9: swap
      // 0fa: aastore
      // 0fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28226 ]
      // 0fe: lload 2
      // 0ff: invokedynamic v (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: ifne 113
      // 107: goto 10e
      // 10a: invokestatic dev/krypton/5Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 10d: athrow
      // 10e: return
      // 10f: invokestatic dev/krypton/5Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 112: athrow
      // 113: aload 0
      // 114: lload 6
      // 116: bipush 1
      // 117: anewarray 167
      // 11a: dup_x2
      // 11b: dup_x2
      // 11c: pop
      // 11d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 120: bipush 0
      // 121: swap
      // 122: aastore
      // 123: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28227 ]
      // 126: lload 2
      // 127: invokedynamic v (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: aload 0
      // 12d: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3067 ]
      // 12f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28228 ]
      // 132: lload 2
      // 133: lxor
      // 134: invokedynamic n (IJ)I bsm=dev/krypton/5Z.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28229 ]
      // 13c: lload 2
      // 13d: invokedynamic Ä (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: aload 0
      // 143: aload 0
      // 144: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28230 ]
      // 147: lload 2
      // 148: invokedynamic G (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: lload 15
      // 14f: bipush 1
      // 150: anewarray 167
      // 153: dup_x2
      // 154: dup_x2
      // 155: pop
      // 156: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 159: bipush 0
      // 15a: swap
      // 15b: aastore
      // 15c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28231 ]
      // 15f: lload 2
      // 160: invokedynamic v (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28232 ]
      // 168: lload 2
      // 169: invokedynamic Ä (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e: return
      // 16f: aload 0
      // 170: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28233 ]
      // 173: lload 2
      // 174: invokedynamic G (Ljava/lang/Object;JJ)I bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: aload 17
      // 17b: ifnull 1e5
      // 17e: bipush -1
      // 17f: if_icmpne 1bf
      // 182: goto 189
      // 185: invokestatic dev/krypton/5Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 188: athrow
      // 189: aload 0
      // 18a: aload 0
      // 18b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28234 ]
      // 18e: lload 2
      // 18f: invokedynamic G (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28235 ]
      // 197: lload 2
      // 198: invokedynamic G (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28236 ]
      // 1a0: lload 2
      // 1a1: invokedynamic v (Ljava/lang/Object;JJ)Lnet/minecraft/class_1661; bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28237 ]
      // 1a9: lload 2
      // 1aa: invokedynamic v (Ljava/lang/Object;JJ)I bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28238 ]
      // 1b2: lload 2
      // 1b3: invokedynamic Ä (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b8: goto 1bf
      // 1bb: invokestatic dev/krypton/5Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1be: athrow
      // 1bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28239 ]
      // 1c2: lload 2
      // 1c3: invokedynamic Î (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c8: lload 10
      // 1ca: bipush 2
      // 1cb: anewarray 167
      // 1ce: dup_x2
      // 1cf: dup_x2
      // 1d0: pop
      // 1d1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1d4: bipush 1
      // 1d5: swap
      // 1d6: aastore
      // 1d7: dup_x1
      // 1d8: swap
      // 1d9: bipush 0
      // 1da: swap
      // 1db: aastore
      // 1dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28240 ]
      // 1df: lload 2
      // 1e0: invokedynamic ì (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e5: aload 17
      // 1e7: ifnull 228
      // 1ea: ifne 212
      // 1ed: goto 1f4
      // 1f0: invokestatic dev/krypton/5Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1f3: athrow
      // 1f4: aload 0
      // 1f5: lload 6
      // 1f7: bipush 1
      // 1f8: anewarray 167
      // 1fb: dup_x2
      // 1fc: dup_x2
      // 1fd: pop
      // 1fe: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 201: bipush 0
      // 202: swap
      // 203: aastore
      // 204: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28241 ]
      // 207: lload 2
      // 208: invokedynamic v (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20d: return
      // 20e: invokestatic dev/krypton/5Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 211: athrow
      // 212: aload 0
      // 213: aload 17
      // 215: ifnull 273
      // 218: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28242 ]
      // 21b: lload 2
      // 21c: invokedynamic G (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 221: goto 228
      // 224: invokestatic dev/krypton/5Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 227: athrow
      // 228: ifne 272
      // 22b: aload 0
      // 22c: aload 0
      // 22d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28243 ]
      // 230: lload 2
      // 231: invokedynamic G (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 236: lload 15
      // 238: bipush 1
      // 239: anewarray 167
      // 23c: dup_x2
      // 23d: dup_x2
      // 23e: pop
      // 23f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 242: bipush 0
      // 243: swap
      // 244: aastore
      // 245: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28244 ]
      // 248: lload 2
      // 249: invokedynamic v (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28245 ]
      // 251: lload 2
      // 252: invokedynamic Ä (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 257: aload 0
      // 258: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3068 ]
      // 25a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28246 ]
      // 25d: lload 2
      // 25e: lxor
      // 25f: invokedynamic n (IJ)I bsm=dev/krypton/5Z.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 264: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28247 ]
      // 267: lload 2
      // 268: invokedynamic Ä (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26d: return
      // 26e: invokestatic dev/krypton/5Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 271: athrow
      // 272: aload 0
      // 273: aload 17
      // 275: ifnull 360
      // 278: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28248 ]
      // 27b: lload 2
      // 27c: invokedynamic G (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 281: ifne 35f
      // 284: goto 28b
      // 287: invokestatic dev/krypton/5Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 28a: athrow
      // 28b: aload 0
      // 28c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28249 ]
      // 28f: lload 2
      // 290: invokedynamic G (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 295: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28250 ]
      // 298: lload 2
      // 299: invokedynamic v (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28251 ]
      // 2a1: lload 2
      // 2a2: invokedynamic v (Ljava/lang/Object;JJ)Lnet/minecraft/class_2535; bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a7: new net/minecraft/class_2846
      // 2aa: dup
      // 2ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28252 ]
      // 2ae: lload 2
      // 2af: invokedynamic Î (JJ)Lnet/minecraft/class_2846$class_2847; bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28253 ]
      // 2b7: lload 2
      // 2b8: invokedynamic Î (JJ)Lnet/minecraft/class_2338; bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28254 ]
      // 2c0: lload 2
      // 2c1: invokedynamic Î (JJ)Lnet/minecraft/class_2350; bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c6: invokespecial net/minecraft/class_2846.<init> (Lnet/minecraft/class_2846$class_2847;Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)V
      // 2c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28255 ]
      // 2cc: lload 2
      // 2cd: invokedynamic v (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d2: aload 0
      // 2d3: aload 17
      // 2d5: ifnull 346
      // 2d8: goto 2df
      // 2db: invokestatic dev/krypton/5Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2de: athrow
      // 2df: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3069 ]
      // 2e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28256 ]
      // 2e5: lload 2
      // 2e6: lxor
      // 2e7: invokedynamic n (IJ)I bsm=dev/krypton/5Z.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28257 ]
      // 2ef: lload 2
      // 2f0: invokedynamic Ä (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f5: aload 0
      // 2f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28258 ]
      // 2f9: lload 2
      // 2fa: invokedynamic G (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ff: lload 8
      // 301: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28259 ]
      // 304: lload 2
      // 305: invokedynamic v (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30a: ifeq 345
      // 30d: goto 314
      // 310: invokestatic dev/krypton/5Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 313: athrow
      // 314: aload 0
      // 315: aload 0
      // 316: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28260 ]
      // 319: lload 2
      // 31a: invokedynamic G (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31f: lload 15
      // 321: bipush 1
      // 322: anewarray 167
      // 325: dup_x2
      // 326: dup_x2
      // 327: pop
      // 328: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 32b: bipush 0
      // 32c: swap
      // 32d: aastore
      // 32e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28261 ]
      // 331: lload 2
      // 332: invokedynamic v (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 337: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28262 ]
      // 33a: lload 2
      // 33b: invokedynamic Ä (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 340: return
      // 341: invokestatic dev/krypton/5Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 344: athrow
      // 345: aload 0
      // 346: lload 6
      // 348: bipush 1
      // 349: anewarray 167
      // 34c: dup_x2
      // 34d: dup_x2
      // 34e: pop
      // 34f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 352: bipush 0
      // 353: swap
      // 354: aastore
      // 355: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28263 ]
      // 358: lload 2
      // 359: invokedynamic v (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35e: return
      // 35f: aload 0
      // 360: aload 17
      // 362: ifnull 3ad
      // 365: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28264 ]
      // 368: lload 2
      // 369: invokedynamic G (Ljava/lang/Object;JJ)I bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36e: bipush -1
      // 36f: if_icmpeq 3ac
      // 372: goto 379
      // 375: invokestatic dev/krypton/5Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 378: athrow
      // 379: aload 0
      // 37a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28265 ]
      // 37d: lload 2
      // 37e: invokedynamic G (Ljava/lang/Object;JJ)I bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 383: lload 4
      // 385: dup2_x1
      // 386: pop2
      // 387: bipush 2
      // 388: anewarray 167
      // 38b: dup_x1
      // 38c: swap
      // 38d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 390: bipush 1
      // 391: swap
      // 392: aastore
      // 393: dup_x2
      // 394: dup_x2
      // 395: pop
      // 396: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 399: bipush 0
      // 39a: swap
      // 39b: aastore
      // 39c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28266 ]
      // 39f: lload 2
      // 3a0: invokedynamic ì (Ljava/lang/Object;JJ)V bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a5: goto 3ac
      // 3a8: invokestatic dev/krypton/5Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3ab: athrow
      // 3ac: aload 0
      // 3ad: lload 6
      // 3af: bipush 1
      // 3b0: anewarray 167
      // 3b3: dup_x2
      // 3b4: dup_x2
      // 3b5: pop
      // 3b6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3b9: bipush 0
      // 3ba: swap
      // 3bb: aastore
      // 3bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28267 ]
      // 3bf: lload 2
      // 3c0: invokedynamic v (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c5: return
   }

   private boolean _/* $VF was: 7*/(Object[] param1) {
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
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 2
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast java/lang/Long
      // 011: invokevirtual java/lang/Long.longValue ()J
      // 014: lstore 3
      // 015: pop
      // 016: iload 2
      // 017: i2l
      // 018: bipush 48
      // 01a: lshl
      // 01b: lload 3
      // 01c: bipush 16
      // 01e: lshl
      // 01f: bipush 16
      // 021: lushr
      // 022: lor
      // 023: getstatic dev/krypton/5Z.b J
      // 026: lxor
      // 027: lstore 5
      // 029: lload 5
      // 02b: dup2
      // 02c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28268 ]
      // 02f: lxor
      // 030: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28269 ]
      // 033: land
      // 034: lstore 7
      // 036: dup2
      // 037: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28270 ]
      // 03a: lxor
      // 03b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28271 ]
      // 03e: land
      // 03f: lstore 9
      // 041: pop2
      // 042: invokestatic dev/krypton/9J.5 ()[Ldev/krypton/0Z;
      // 045: astore 11
      // 047: aload 0
      // 048: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28272 ]
      // 04b: lload 5
      // 04d: invokedynamic G (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28273 ]
      // 055: lload 5
      // 057: invokedynamic G (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28274 ]
      // 05f: lload 5
      // 061: invokedynamic v (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28275 ]
      // 069: lload 5
      // 06b: invokedynamic v (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28276 ]
      // 073: lload 5
      // 075: invokedynamic Î (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: if_acmpeq 085
      // 07d: bipush 1
      // 07e: goto 086
      // 081: invokestatic dev/krypton/5Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 084: athrow
      // 085: bipush 0
      // 086: istore 12
      // 088: iload 12
      // 08a: aload 11
      // 08c: ifnull 0cb
      // 08f: ifeq 126
      // 092: goto 099
      // 095: invokestatic dev/krypton/5Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 098: athrow
      // 099: aload 0
      // 09a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28277 ]
      // 09d: lload 3
      // 09e: lcmp
      // 09f: ifle 0cf
      // 0a2: aload 11
      // 0a4: ifnull 0cf
      // 0a7: goto 0ae
      // 0aa: invokestatic dev/krypton/5Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ad: athrow
      // 0ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28278 ]
      // 0b1: lload 5
      // 0b3: invokedynamic G (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: lload 9
      // 0ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28279 ]
      // 0bd: lload 5
      // 0bf: invokedynamic v (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: goto 0cb
      // 0c7: invokestatic dev/krypton/5Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ca: athrow
      // 0cb: ifeq 126
      // 0ce: aload 0
      // 0cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28280 ]
      // 0d2: lload 5
      // 0d4: invokedynamic G (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28281 ]
      // 0dc: lload 5
      // 0de: invokedynamic G (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28282 ]
      // 0e6: lload 5
      // 0e8: invokedynamic v (Ljava/lang/Object;JJ)F bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: f2d
      // 0ee: aload 0
      // 0ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28283 ]
      // 0f2: lload 5
      // 0f4: invokedynamic G (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: lload 7
      // 0fb: bipush 1
      // 0fc: anewarray 167
      // 0ff: dup_x2
      // 100: dup_x2
      // 101: pop
      // 102: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 105: bipush 0
      // 106: swap
      // 107: aastore
      // 108: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28284 ]
      // 10b: lload 5
      // 10d: invokedynamic v (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: dcmpg
      // 113: aload 11
      // 115: ifnull 123
      // 118: ifgt 126
      // 11b: goto 122
      // 11e: invokestatic dev/krypton/5Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 121: athrow
      // 122: bipush 1
      // 123: goto 127
      // 126: bipush 0
      // 127: istore 13
      // 129: iload 13
      // 12b: aload 11
      // 12d: ifnull 188
      // 130: ifne 187
      // 133: goto 13a
      // 136: invokestatic dev/krypton/5Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 139: athrow
      // 13a: iload 12
      // 13c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28285 ]
      // 13f: lload 3
      // 140: lcmp
      // 141: iflt 178
      // 144: aload 11
      // 146: ifnull 178
      // 149: goto 150
      // 14c: invokestatic dev/krypton/5Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 14f: athrow
      // 150: ifeq 18b
      // 153: goto 15a
      // 156: invokestatic dev/krypton/5Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 159: athrow
      // 15a: aload 0
      // 15b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28286 ]
      // 15e: lload 5
      // 160: invokedynamic G (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: lload 9
      // 167: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28287 ]
      // 16a: lload 5
      // 16c: invokedynamic v (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5Z.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: goto 178
      // 174: invokestatic dev/krypton/5Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 177: athrow
      // 178: aload 11
      // 17a: ifnull 188
      // 17d: ifne 18b
      // 180: goto 187
      // 183: invokestatic dev/krypton/5Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 186: athrow
      // 187: bipush 1
      // 188: goto 18c
      // 18b: bipush 0
      // 18c: ireturn
   }

   private void _z/* $VF was: 1z*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      c<"Ä">(this, a<"n">((int)Constants.ci<"c",3070>(), (long)Constants.cl<"c",28288>() ^ var2), (long)Constants.cl<"c",28289>(), var2);
      c<"Ä">(this, a<"n">((int)Constants.ci<"c",3071>(), (long)Constants.cl<"c",28290>() ^ var2), (long)Constants.cl<"c",28291>(), var2);
      c<"Ä">(this, (boolean)a<"n">((int)Constants.ci<"c",3072>(), (long)Constants.cl<"c",28292>() ^ var2), (long)Constants.cl<"c",28293>(), var2);
      c<"Ä">(this, (boolean)a<"n">((int)Constants.ci<"c",3073>(), (long)Constants.cl<"c",28294>() ^ var2), (long)Constants.cl<"c",28295>(), var2);
      c<"Ä">(this, (boolean)a<"n">((int)Constants.ci<"c",3074>(), (long)Constants.cl<"c",28296>() ^ var2), (long)Constants.cl<"c",28297>(), var2);
   }

   static {
      a.b804821ee8d998c32.a.init(5Z.class, 25);
      b();
      long var0 = b ^ 87772335407731L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[12];
      int var5 = 0;
      String var6 = "åv9\u00adÄ¤Ï©n\u0003\u001a£^\u000ebG\u0083o\u008bOF'U[\u0098»\u0098ÈâBhõ/õOÆÔ\u0084//\u000bòí\u00ad§ÿþ4´Þ\u0003F¨ãß\"t\u008d\u0012\u007f\u000e\u0017\u0092À\u0081é·\u0098\u0084\u0004ø\u000f¢Z¬\u007fªþ\u0016è";
      int var7 = "åv9\u00adÄ¤Ï©n\u0003\u001a£^\u000ebG\u0083o\u008bOF'U[\u0098»\u0098ÈâBhõ/õOÆÔ\u0084//\u000bòí\u00ad§ÿþ4´Þ\u0003F¨ãß\"t\u008d\u0012\u007f\u000e\u0017\u0092À\u0081é·\u0098\u0084\u0004ø\u000f¢Z¬\u007fªþ\u0016è"
         .length();
      byte var4 = 0;

      label23:
      while (true) {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         long[] var14 = var8;
         var10001 = var5++;
         long var17 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var10 = var17;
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
            long var21 = (var12[0] & 255L) << 56
               | (var12[1] & 255L) << 48
               | (var12[2] & 255L) << 40
               | (var12[3] & 255L) << 32
               | (var12[4] & 255L) << 24
               | (var12[5] & 255L) << 16
               | (var12[6] & 255L) << 8
               | var12[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var4 >= var7) {
                     c = var8;
                     d = new Integer[12];
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "\b-®cpÙµ\u009f«`3ì\u009b«\u0080\u0017";
                  var7 = "\b-®cpÙµ\u009f«`3ì\u009b«\u0080\u0017".length();
                  var4 = 0;
            }

            byte var16 = var4;
            var4 += 8;
            var9 = var6.substring(var16, var4).getBytes("ISO-8859-1");
            var14 = var8;
            var10001 = var5++;
            var17 = (var9[0] & 255L) << 56
               | (var9[1] & 255L) << 48
               | (var9[2] & 255L) << 40
               | (var9[3] & 255L) << 32
               | (var9[4] & 255L) << 24
               | (var9[5] & 255L) << 16
               | (var9[6] & 255L) << 8
               | var9[7] & 255L;
            var19 = 0;
         }
      }
   }

   private static 2Q a(2Q var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",28298>()) ^ (int)Constants.ci<"c",3075>();
      if (d[var3] == null) {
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
         long var5 = c[var3];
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
         Object[] var9 = (Object[])e.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",16361>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",16362>()),
                  new IvParameterSpec(new byte[8])
               };
               e.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException((String)Constants.cs<"c",16363>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",3076>()) << 24
            | (var10[5] & (int)Constants.ci<"c",3077>()) << 16
            | (var10[6] & (int)Constants.ci<"c",3078>()) << 8
            | var10[7] & (int)Constants.ci<"c",3079>();
         d[var3] = var15;
      }

      return d[var3];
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
            (String)Constants.cs<"c",16364>() + (String)Constants.cs<"c",16365>() + var1 + (String)Constants.cs<"c",16366>() + var2.toString(), var5
         );
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (j[var4] != null) {
         return var4;
      } else {
         Object var5 = i[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 4;
               case 1 -> 39;
               case 2 -> 16;
               case 3 -> 53;
               case 4 -> 21;
               case 5 -> 62;
               case 6 -> 36;
               case 7 -> 63;
               case 8 -> 8;
               case 9 -> 52;
               case 10 -> 55;
               case 11 -> 10;
               case 12 -> 61;
               case 13 -> 2;
               case 14 -> 42;
               case 15 -> 25;
               case 16 -> 54;
               case 17 -> 28;
               case 18 -> 37;
               case 19 -> 56;
               case 20 -> 7;
               case 21 -> 22;
               case 22 -> 30;
               case 23 -> 59;
               case 24 -> 29;
               case 25 -> 34;
               case 26 -> 45;
               case 27 -> 20;
               case 28 -> 46;
               case 29 -> 13;
               case 30 -> 1;
               case 31 -> 15;
               case 32 -> 48;
               case 33 -> 19;
               case 34 -> 17;
               case 35 -> 32;
               case 36 -> 47;
               case 37 -> 49;
               case 38 -> 26;
               case 39 -> 18;
               case 40 -> 11;
               case 41 -> 51;
               case 42 -> 41;
               case 43 -> 35;
               case 44 -> 24;
               case 45 -> 40;
               case 46 -> 14;
               case 47 -> 50;
               case 48 -> 23;
               case 49 -> 6;
               case 50 -> 3;
               case 51 -> 58;
               case 52 -> 9;
               case 53 -> 12;
               case 54 -> 33;
               case 55 -> 38;
               case 56 -> 43;
               case 57 -> 27;
               case 58 -> 60;
               case 59 -> 44;
               case 60 -> 0;
               case 61 -> 5;
               case 62 -> 57;
               default -> 31;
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

            j[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      Object[] var10000 = i;
      i[0] = (String)Constants.cs<"c",16367>();
      var10000[1] = (String)Constants.cs<"c",16368>();
      var10000[2] = (String)Constants.cs<"c",16369>();
      var10000[3] = void.class;
      j[3] = (String)Constants.cs<"c",16370>();
      var10000[4] = (String)Constants.cs<"c",16371>();
      var10000[5] = (String)Constants.cs<"c",16372>();
      var10000[6] = int.class;
      j[6] = (String)Constants.cs<"c",16373>();
      var10000[7] = (String)Constants.cs<"c",16374>();
      var10000[8] = (String)Constants.cs<"c",16375>();
      var10000[9] = (String)Constants.cs<"c",16376>();
      var10000[10] = (String)Constants.cs<"c",16377>();
      var10000[11] = (String)Constants.cs<"c",16378>();
      var10000[12] = boolean.class;
      j[12] = (String)Constants.cs<"c",16379>();
      var10000[13] = (String)Constants.cs<"c",16380>();
      var10000[14] = (String)Constants.cs<"c",16381>();
      var10000[15] = (String)Constants.cs<"c",16382>();
      var10000[16] = (String)Constants.cs<"c",16383>();
      var10000[17] = (String)Constants.cs<"c",16384>();
      var10000[18] = (String)Constants.cs<"c",16385>();
      var10000[19] = (String)Constants.cs<"c",16386>();
      var10000[20] = long.class;
      j[20] = (String)Constants.cs<"c",16387>();
      var10000[21] = (String)Constants.cs<"c",16388>();
      var10000[22] = (String)Constants.cs<"c",16389>();
      var10000[23] = (String)Constants.cs<"c",16390>();
      var10000[24] = (String)Constants.cs<"c",16391>();
      var10000[25] = (String)Constants.cs<"c",16392>();
      var10000[26] = (String)Constants.cs<"c",16393>();
      var10000[27] = (String)Constants.cs<"c",16394>();
      var10000[28] = (String)Constants.cs<"c",16395>();
      var10000[29] = (String)Constants.cs<"c",16396>();
      var10000[30] = (String)Constants.cs<"c",16397>();
      var10000[31] = (String)Constants.cs<"c",16398>();
      var10000[32] = (String)Constants.cs<"c",16399>();
      var10000[33] = (String)Constants.cs<"c",16400>();
      var10000[34] = double.class;
      j[34] = (String)Constants.cs<"c",16401>();
      var10000[35] = float.class;
      j[35] = (String)Constants.cs<"c",16402>();
      var10000[36] = (String)Constants.cs<"c",16403>();
      var10000[37] = (String)Constants.cs<"c",16404>();
      var10000[38] = (String)Constants.cs<"c",16405>();
      var10000[39] = (String)Constants.cs<"c",16406>();
      var10000[40] = (String)Constants.cs<"c",16407>();
      var10000[41] = (String)Constants.cs<"c",16408>();
      var10000[42] = (String)Constants.cs<"c",16409>();
      var10000[43] = (String)Constants.cs<"c",16410>();
      var10000[44] = (String)Constants.cs<"c",16411>();
      var10000[45] = (String)Constants.cs<"c",16412>();
      var10000[46] = (String)Constants.cs<"c",16413>();
      var10000[47] = (String)Constants.cs<"c",16414>();
      var10000[48] = (String)Constants.cs<"c",16415>();
      var10000[49] = (String)Constants.cs<"c",16416>();
      var10000[50] = (String)Constants.cs<"c",16417>();
      var10000[51] = (String)Constants.cs<"c",16418>();
      var10000[52] = (String)Constants.cs<"c",16419>();
      var10000[53] = (String)Constants.cs<"c",16420>();
      var10000[54] = (String)Constants.cs<"c",16421>();
      var10000[55] = (String)Constants.cs<"c",16422>();
      var10000[56] = (String)Constants.cs<"c",16423>();
      var10000[57] = (String)Constants.cs<"c",16424>();
      var10000[58] = (String)Constants.cs<"c",16425>();
      var10000[59] = (String)Constants.cs<"c",16426>();
      var10000[60] = (String)Constants.cs<"c",16427>();
      var10000[61] = (String)Constants.cs<"c",16428>();
      var10000[62] = (String)Constants.cs<"c",16429>();
      var10000[63] = (String)Constants.cs<"c",16430>();
      var10000[64] = (String)Constants.cs<"c",16431>();
      var10000[65] = (String)Constants.cs<"c",16432>();
      var10000[66] = (String)Constants.cs<"c",16433>();
      var10000[67] = (String)Constants.cs<"c",16434>();
      var10000[68] = (String)Constants.cs<"c",16435>();
      var10000[69] = (String)Constants.cs<"c",16436>();
      var10000[70] = (String)Constants.cs<"c",16437>();
      var10000[71] = (String)Constants.cs<"c",16438>();
      var10000[72] = (String)Constants.cs<"c",16439>();
      var10000[73] = (String)Constants.cs<"c",16440>();
   }

   private static native Class f(long var0, long var2);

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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = j[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               i[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     i[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",16441>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",16442>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",28299>(), 0L);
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = j[var4];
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
               i[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",16443>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",28300>(), 0L);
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
                     i[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",16444>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",16445>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",16446>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",28301>(), 0L);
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
         if (var8 != 'G' && var8 != 196 && var8 != 206 && var8 != 210) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'v') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 236) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'G') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 196) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 206) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",16447>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",16448>()))
            .append((String)Constants.cs<"c",16449>())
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
            (String)Constants.cs<"c",16450>() + (String)Constants.cs<"c",16451>() + var1 + (String)Constants.cs<"c",16452>() + var2.toString(), var5
         );
      }
   }
}
