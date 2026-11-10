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
import net.minecraft.class_1792;

public class 5C extends 5u {
   private 4C 4;
   private 4X 3;
   private 4j 5E;
   private 4X 6;
   private 4j 1;
   private 4X 5;
   private boolean 5d;
   private boolean 8;
   private boolean 9;
   private int 5O;
   private int 2;
   private int 85;
   private int 0;
   private static final long b = dev.krypton.d.a(-2127067143416885411L, 7127732159413890644L, MethodHandles.lookup().lookupClass()).a(70082433560051L);
   private static final long[] c;
   private static final Integer[] d;
   private static final Map e = new HashMap(13);
   private static final Object[] i = new Object[87];
   private static final String[] j = new String[87];

   public _C/* $VF was: 5C*/(int var1, long var2) {
      long var4 = ((long)var1 << 32 | var2 << 32 >>> 32) ^ b;
      long var6 = (var4 ^ (long)Constants.cl<"c",22474>()) & (long)Constants.cl<"c",22475>();
      super(var6);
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
      // 000: getstatic dev/krypton/5C.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22476 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22477 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22478 ]
      // 011: land
      // 012: lstore 4
      // 014: dup2
      // 015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22479 ]
      // 018: lxor
      // 019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22480 ]
      // 01c: land
      // 01d: lstore 6
      // 01f: dup2
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22481 ]
      // 023: lxor
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22482 ]
      // 027: land
      // 028: dup2
      // 029: bipush 32
      // 02b: lushr
      // 02c: l2i
      // 02d: istore 8
      // 02f: dup2
      // 030: bipush 32
      // 032: lshl
      // 033: bipush 48
      // 035: lushr
      // 036: l2i
      // 037: istore 9
      // 039: dup2
      // 03a: bipush 48
      // 03c: lshl
      // 03d: bipush 48
      // 03f: lushr
      // 040: l2i
      // 041: istore 10
      // 043: pop2
      // 044: dup2
      // 045: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22483 ]
      // 048: lxor
      // 049: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22484 ]
      // 04c: land
      // 04d: lstore 11
      // 04f: dup2
      // 050: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22485 ]
      // 053: lxor
      // 054: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22486 ]
      // 057: land
      // 058: lstore 13
      // 05a: dup2
      // 05b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22487 ]
      // 05e: lxor
      // 05f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22488 ]
      // 062: land
      // 063: lstore 15
      // 065: dup2
      // 066: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22489 ]
      // 069: lxor
      // 06a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22490 ]
      // 06d: land
      // 06e: lstore 17
      // 070: dup2
      // 071: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22491 ]
      // 074: lxor
      // 075: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22492 ]
      // 078: land
      // 079: lstore 19
      // 07b: dup2
      // 07c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22493 ]
      // 07f: lxor
      // 080: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22494 ]
      // 083: land
      // 084: lstore 21
      // 086: pop2
      // 087: invokestatic dev/krypton/9J.5 ()[Ldev/krypton/0Z;
      // 08a: astore 23
      // 08c: aload 0
      // 08d: aload 23
      // 08f: ifnull 0b4
      // 092: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22495 ]
      // 095: lload 2
      // 096: invokedynamic X (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22496 ]
      // 09e: lload 2
      // 09f: invokedynamic X (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: ifnull 0b3
      // 0a7: goto 0ae
      // 0aa: invokestatic dev/krypton/5C.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ad: athrow
      // 0ae: return
      // 0af: invokestatic dev/krypton/5C.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b2: athrow
      // 0b3: aload 0
      // 0b4: aload 23
      // 0b6: ifnull 0db
      // 0b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22497 ]
      // 0bc: lload 2
      // 0bd: invokedynamic X (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22498 ]
      // 0c5: lload 2
      // 0c6: invokedynamic X (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: ifnonnull 0da
      // 0ce: goto 0d5
      // 0d1: invokestatic dev/krypton/5C.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d4: athrow
      // 0d5: return
      // 0d6: invokestatic dev/krypton/5C.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d9: athrow
      // 0da: aload 0
      // 0db: aload 23
      // 0dd: ifnull 11d
      // 0e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22499 ]
      // 0e3: lload 2
      // 0e4: invokedynamic X (Ljava/lang/Object;JJ)I bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: ifle 115
      // 0ec: goto 0f3
      // 0ef: invokestatic dev/krypton/5C.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0f2: athrow
      // 0f3: aload 0
      // 0f4: dup
      // 0f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22500 ]
      // 0f8: lload 2
      // 0f9: invokedynamic X (Ljava/lang/Object;JJ)I bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: bipush 1
      // 0ff: isub
      // 100: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22501 ]
      // 103: lload 2
      // 104: invokedynamic A (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: aload 23
      // 10b: ifnonnull 1a0
      // 10e: goto 115
      // 111: invokestatic dev/krypton/5C.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 114: athrow
      // 115: aload 0
      // 116: goto 11d
      // 119: invokestatic dev/krypton/5C.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 11c: athrow
      // 11d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22502 ]
      // 120: lload 2
      // 121: invokedynamic X (Ljava/lang/Object;JJ)Ldev/krypton/4C; bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: lload 21
      // 128: bipush 1
      // 129: anewarray 156
      // 12c: dup_x2
      // 12d: dup_x2
      // 12e: pop
      // 12f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 132: bipush 0
      // 133: swap
      // 134: aastore
      // 135: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22503 ]
      // 138: lload 2
      // 139: invokedynamic ø (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: aload 23
      // 140: ifnull 1b6
      // 143: lload 6
      // 145: bipush 2
      // 146: anewarray 156
      // 149: dup_x2
      // 14a: dup_x2
      // 14b: pop
      // 14c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 14f: bipush 1
      // 150: swap
      // 151: aastore
      // 152: dup_x1
      // 153: swap
      // 154: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 157: bipush 0
      // 158: swap
      // 159: aastore
      // 15a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22504 ]
      // 15d: lload 2
      // 15e: invokedynamic H (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: ifeq 1a0
      // 166: goto 16d
      // 169: invokestatic dev/krypton/5C.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 16c: athrow
      // 16d: aload 0
      // 16e: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2492 ]
      // 170: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22505 ]
      // 173: lload 2
      // 174: lxor
      // 175: invokedynamic t (IJ)I bsm=dev/krypton/5C.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22506 ]
      // 17d: lload 2
      // 17e: invokedynamic A (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 183: aload 0
      // 184: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2493 ]
      // 186: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22507 ]
      // 189: lload 2
      // 18a: lxor
      // 18b: invokedynamic t (IJ)I bsm=dev/krypton/5C.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 190: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22508 ]
      // 193: lload 2
      // 194: invokedynamic A (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 199: goto 1a0
      // 19c: invokestatic dev/krypton/5C.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 19f: athrow
      // 1a0: aload 0
      // 1a1: aload 23
      // 1a3: ifnull 1ba
      // 1a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22509 ]
      // 1a9: lload 2
      // 1aa: invokedynamic X (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af: goto 1b6
      // 1b2: invokestatic dev/krypton/5C.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1b5: athrow
      // 1b6: ifeq 5b7
      // 1b9: aload 0
      // 1ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22510 ]
      // 1bd: lload 2
      // 1be: invokedynamic X (Ljava/lang/Object;JJ)I bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c3: aload 23
      // 1c5: ifnull 21f
      // 1c8: bipush -1
      // 1c9: if_icmpne 209
      // 1cc: goto 1d3
      // 1cf: invokestatic dev/krypton/5C.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1d2: athrow
      // 1d3: aload 0
      // 1d4: aload 0
      // 1d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22511 ]
      // 1d8: lload 2
      // 1d9: invokedynamic X (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22512 ]
      // 1e1: lload 2
      // 1e2: invokedynamic X (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22513 ]
      // 1ea: lload 2
      // 1eb: invokedynamic ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_1661; bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22514 ]
      // 1f3: lload 2
      // 1f4: invokedynamic ø (Ljava/lang/Object;JJ)I bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22515 ]
      // 1fc: lload 2
      // 1fd: invokedynamic A (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 202: goto 209
      // 205: invokestatic dev/krypton/5C.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 208: athrow
      // 209: aload 0
      // 20a: aload 23
      // 20c: ifnull 260
      // 20f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22516 ]
      // 212: lload 2
      // 213: invokedynamic X (Ljava/lang/Object;JJ)I bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 218: goto 21f
      // 21b: invokestatic dev/krypton/5C.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 21e: athrow
      // 21f: aload 0
      // 220: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22517 ]
      // 223: lload 2
      // 224: invokedynamic X (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 229: lload 19
      // 22b: bipush 1
      // 22c: anewarray 156
      // 22f: dup_x2
      // 230: dup_x2
      // 231: pop
      // 232: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 235: bipush 0
      // 236: swap
      // 237: aastore
      // 238: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22518 ]
      // 23b: lload 2
      // 23c: invokedynamic ø (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 241: if_icmpge 25f
      // 244: aload 0
      // 245: dup
      // 246: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22519 ]
      // 249: lload 2
      // 24a: invokedynamic X (Ljava/lang/Object;JJ)I bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24f: bipush 1
      // 250: iadd
      // 251: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22520 ]
      // 254: lload 2
      // 255: invokedynamic A (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25a: return
      // 25b: invokestatic dev/krypton/5C.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 25e: athrow
      // 25f: aload 0
      // 260: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22521 ]
      // 263: lload 2
      // 264: invokedynamic X (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 269: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22522 ]
      // 26c: lload 2
      // 26d: invokedynamic X (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 272: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22523 ]
      // 275: lload 2
      // 276: invokedynamic Ñ (JJ)Lnet/minecraft/class_1304; bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22524 ]
      // 27e: lload 2
      // 27f: invokedynamic ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 284: astore 24
      // 286: aload 24
      // 288: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22525 ]
      // 28b: lload 2
      // 28c: invokedynamic Ñ (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 291: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22526 ]
      // 294: lload 2
      // 295: invokedynamic ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29a: ifeq 2b1
      // 29d: iload 8
      // 29f: iload 9
      // 2a1: i2s
      // 2a2: iload 10
      // 2a4: i2c
      // 2a5: invokedynamic test (ISC)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, dev/krypton/9z.3 (ISCLnet/minecraft/class_1792;)Z, (Lnet/minecraft/class_1792;)Z ]
      // 2aa: goto 2b8
      // 2ad: invokestatic dev/krypton/5C.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2b0: athrow
      // 2b1: lload 15
      // 2b3: invokedynamic test (J)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, dev/krypton/5C.2 (JLnet/minecraft/class_1792;)Z, (Lnet/minecraft/class_1792;)Z ]
      // 2b8: astore 25
      // 2ba: aload 0
      // 2bb: aload 23
      // 2bd: ifnull 4ba
      // 2c0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22527 ]
      // 2c3: lload 2
      // 2c4: invokedynamic X (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c9: ifne 4b9
      // 2cc: goto 2d3
      // 2cf: invokestatic dev/krypton/5C.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2d2: athrow
      // 2d3: aload 25
      // 2d5: lload 4
      // 2d7: bipush 2
      // 2d8: anewarray 156
      // 2db: dup_x2
      // 2dc: dup_x2
      // 2dd: pop
      // 2de: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2e1: bipush 1
      // 2e2: swap
      // 2e3: aastore
      // 2e4: dup_x1
      // 2e5: swap
      // 2e6: bipush 0
      // 2e7: swap
      // 2e8: aastore
      // 2e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22528 ]
      // 2ec: lload 2
      // 2ed: invokedynamic H (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f2: aload 23
      // 2f4: ifnull 324
      // 2f7: goto 2fe
      // 2fa: invokestatic dev/krypton/5C.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2fd: athrow
      // 2fe: ifne 4a2
      // 301: goto 308
      // 304: invokestatic dev/krypton/5C.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 307: athrow
      // 308: aload 0
      // 309: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22529 ]
      // 30c: lload 2
      // 30d: invokedynamic X (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 312: lload 11
      // 314: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22530 ]
      // 317: lload 2
      // 318: invokedynamic ø (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31d: goto 324
      // 320: invokestatic dev/krypton/5C.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 323: athrow
      // 324: aload 23
      // 326: ifnull 352
      // 329: ifne 351
      // 32c: goto 333
      // 32f: invokestatic dev/krypton/5C.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 332: athrow
      // 333: aload 0
      // 334: lload 17
      // 336: bipush 1
      // 337: anewarray 156
      // 33a: dup_x2
      // 33b: dup_x2
      // 33c: pop
      // 33d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 340: bipush 0
      // 341: swap
      // 342: aastore
      // 343: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22531 ]
      // 346: lload 2
      // 347: invokedynamic ø (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34c: return
      // 34d: invokestatic dev/krypton/5C.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 350: athrow
      // 351: bipush -1
      // 352: istore 26
      // 354: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2494 ]
      // 357: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22532 ]
      // 35a: lload 2
      // 35b: lxor
      // 35c: invokedynamic t (IJ)I bsm=dev/krypton/5C.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 361: istore 27
      // 363: iload 27
      // 365: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2495 ]
      // 368: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22533 ]
      // 36b: lload 2
      // 36c: lxor
      // 36d: invokedynamic t (IJ)I bsm=dev/krypton/5C.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 372: if_icmpge 3e3
      // 375: aload 25
      // 377: aload 0
      // 378: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22534 ]
      // 37b: lload 2
      // 37c: invokedynamic X (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 381: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22535 ]
      // 384: lload 2
      // 385: invokedynamic X (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22536 ]
      // 38d: lload 2
      // 38e: invokedynamic ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_1661; bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 393: iload 27
      // 395: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22537 ]
      // 398: lload 2
      // 399: invokedynamic ø (Ljava/lang/Object;IJJ)Lnet/minecraft/class_1799; bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22538 ]
      // 3a1: lload 2
      // 3a2: invokedynamic ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22539 ]
      // 3aa: lload 2
      // 3ab: invokedynamic ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b0: aload 23
      // 3b2: ifnull 3e5
      // 3b5: aload 23
      // 3b7: ifnull 3cd
      // 3ba: goto 3c1
      // 3bd: invokestatic dev/krypton/5C.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3c0: athrow
      // 3c1: ifeq 3d4
      // 3c4: goto 3cb
      // 3c7: invokestatic dev/krypton/5C.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3ca: athrow
      // 3cb: iload 27
      // 3cd: istore 26
      // 3cf: aload 23
      // 3d1: ifnonnull 3e3
      // 3d4: iinc 27 1
      // 3d7: aload 23
      // 3d9: ifnonnull 363
      // 3dc: goto 3e3
      // 3df: invokestatic dev/krypton/5C.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3e2: athrow
      // 3e3: iload 26
      // 3e5: bipush -1
      // 3e6: if_icmpne 407
      // 3e9: aload 0
      // 3ea: lload 17
      // 3ec: bipush 1
      // 3ed: anewarray 156
      // 3f0: dup_x2
      // 3f1: dup_x2
      // 3f2: pop
      // 3f3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3f6: bipush 0
      // 3f7: swap
      // 3f8: aastore
      // 3f9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22540 ]
      // 3fc: lload 2
      // 3fd: invokedynamic ø (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 402: return
      // 403: invokestatic dev/krypton/5C.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 406: athrow
      // 407: aload 0
      // 408: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22541 ]
      // 40b: lload 2
      // 40c: invokedynamic X (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 411: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22542 ]
      // 414: lload 2
      // 415: invokedynamic X (Ljava/lang/Object;JJ)Lnet/minecraft/class_636; bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41a: aload 0
      // 41b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22543 ]
      // 41e: lload 2
      // 41f: invokedynamic X (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 424: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22544 ]
      // 427: lload 2
      // 428: invokedynamic X (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22545 ]
      // 430: lload 2
      // 431: invokedynamic X (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 436: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22546 ]
      // 439: lload 2
      // 43a: invokedynamic X (Ljava/lang/Object;JJ)I bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43f: iload 26
      // 441: aload 0
      // 442: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22547 ]
      // 445: lload 2
      // 446: invokedynamic X (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44b: lload 19
      // 44d: bipush 1
      // 44e: anewarray 156
      // 451: dup_x2
      // 452: dup_x2
      // 453: pop
      // 454: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 457: bipush 0
      // 458: swap
      // 459: aastore
      // 45a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22548 ]
      // 45d: lload 2
      // 45e: invokedynamic ø (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 463: bipush 1
      // 464: isub
      // 465: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22549 ]
      // 468: lload 2
      // 469: invokedynamic Ñ (JJ)Lnet/minecraft/class_1713; bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46e: aload 0
      // 46f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22550 ]
      // 472: lload 2
      // 473: invokedynamic X (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 478: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22551 ]
      // 47b: lload 2
      // 47c: invokedynamic X (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 481: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22552 ]
      // 484: lload 2
      // 485: invokedynamic ø (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48a: aload 0
      // 48b: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2496 ]
      // 48e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22553 ]
      // 491: lload 2
      // 492: lxor
      // 493: invokedynamic t (IJ)I bsm=dev/krypton/5C.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 498: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22554 ]
      // 49b: lload 2
      // 49c: invokedynamic A (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a1: return
      // 4a2: aload 0
      // 4a3: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2497 ]
      // 4a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22555 ]
      // 4a9: lload 2
      // 4aa: lxor
      // 4ab: invokedynamic t (IJ)I bsm=dev/krypton/5C.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22556 ]
      // 4b3: lload 2
      // 4b4: invokedynamic A (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b9: aload 0
      // 4ba: aload 23
      // 4bc: ifnull 54f
      // 4bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22557 ]
      // 4c2: lload 2
      // 4c3: invokedynamic X (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c8: ifne 54e
      // 4cb: goto 4d2
      // 4ce: invokestatic dev/krypton/5C.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4d1: athrow
      // 4d2: aload 0
      // 4d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22558 ]
      // 4d6: lload 2
      // 4d7: invokedynamic X (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22559 ]
      // 4df: lload 2
      // 4e0: invokedynamic X (Ljava/lang/Object;JJ)Lnet/minecraft/class_636; bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e5: aload 0
      // 4e6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22560 ]
      // 4e9: lload 2
      // 4ea: invokedynamic X (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22561 ]
      // 4f2: lload 2
      // 4f3: invokedynamic X (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22562 ]
      // 4fb: lload 2
      // 4fc: invokedynamic Ñ (JJ)Lnet/minecraft/class_1268; bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 501: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22563 ]
      // 504: lload 2
      // 505: invokedynamic ø (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1269; bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50a: pop
      // 50b: aload 0
      // 50c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22564 ]
      // 50f: lload 2
      // 510: invokedynamic X (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 515: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22565 ]
      // 518: lload 2
      // 519: invokedynamic X (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22566 ]
      // 521: lload 2
      // 522: invokedynamic Ñ (JJ)Lnet/minecraft/class_1268; bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 527: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22567 ]
      // 52a: lload 2
      // 52b: invokedynamic ø (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 530: aload 0
      // 531: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2498 ]
      // 534: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22568 ]
      // 537: lload 2
      // 538: lxor
      // 539: invokedynamic t (IJ)I bsm=dev/krypton/5C.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22569 ]
      // 541: lload 2
      // 542: invokedynamic A (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 547: goto 54e
      // 54a: invokestatic dev/krypton/5C.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 54d: athrow
      // 54e: aload 0
      // 54f: aload 23
      // 551: ifnull 59f
      // 554: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22570 ]
      // 557: lload 2
      // 558: invokedynamic X (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55d: lload 11
      // 55f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22571 ]
      // 562: lload 2
      // 563: invokedynamic ø (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 568: ifeq 597
      // 56b: goto 572
      // 56e: invokestatic dev/krypton/5C.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 571: athrow
      // 572: aload 0
      // 573: lload 13
      // 575: bipush 1
      // 576: anewarray 156
      // 579: dup_x2
      // 57a: dup_x2
      // 57b: pop
      // 57c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 57f: bipush 0
      // 580: swap
      // 581: aastore
      // 582: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22572 ]
      // 585: lload 2
      // 586: invokedynamic ø (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58b: aload 23
      // 58d: ifnonnull 5b7
      // 590: goto 597
      // 593: invokestatic dev/krypton/5C.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 596: athrow
      // 597: aload 0
      // 598: goto 59f
      // 59b: invokestatic dev/krypton/5C.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 59e: athrow
      // 59f: lload 17
      // 5a1: bipush 1
      // 5a2: anewarray 156
      // 5a5: dup_x2
      // 5a6: dup_x2
      // 5a7: pop
      // 5a8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5ab: bipush 0
      // 5ac: swap
      // 5ad: aastore
      // 5ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22573 ]
      // 5b1: lload 2
      // 5b2: invokedynamic ø (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b7: return
   }

   private void _o/* $VF was: 6o*/(Object[] param1) {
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
      // 0c: getstatic dev/krypton/5C.b J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22574 ]
      // 17: lxor
      // 18: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22575 ]
      // 1b: land
      // 1c: lstore 4
      // 1e: dup2
      // 1f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22576 ]
      // 22: lxor
      // 23: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22577 ]
      // 26: land
      // 27: lstore 6
      // 29: dup2
      // 2a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22578 ]
      // 2d: lxor
      // 2e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22579 ]
      // 31: land
      // 32: lstore 8
      // 34: pop2
      // 35: invokestatic dev/krypton/9J.5 ()[Ldev/krypton/0Z;
      // 38: astore 10
      // 3a: aload 0
      // 3b: aload 10
      // 3d: ifnull c5
      // 40: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22580 ]
      // 43: lload 2
      // 44: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22581 ]
      // 47: lload 2
      // 48: lcmp
      // 49: iflt 9d
      // 4c: invokedynamic X (Ljava/lang/Object;JJ)I bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: aload 0
      // 52: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22582 ]
      // 55: lload 2
      // 56: invokedynamic X (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: lload 8
      // 5d: bipush 1
      // 5e: anewarray 156
      // 61: dup_x2
      // 62: dup_x2
      // 63: pop
      // 64: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 67: bipush 0
      // 68: swap
      // 69: aastore
      // 6a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22583 ]
      // 6d: lload 2
      // 6e: invokedynamic ø (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: if_icmpge 98
      // 76: goto 7d
      // 79: invokestatic dev/krypton/5C.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7c: athrow
      // 7d: aload 0
      // 7e: dup
      // 7f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22584 ]
      // 82: lload 2
      // 83: invokedynamic X (Ljava/lang/Object;JJ)I bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: bipush 1
      // 89: iadd
      // 8a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22585 ]
      // 8d: lload 2
      // 8e: invokedynamic A (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93: return
      // 94: invokestatic dev/krypton/5C.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 97: athrow
      // 98: aload 0
      // 99: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22586 ]
      // 9c: lload 2
      // 9d: invokedynamic X (Ljava/lang/Object;JJ)I bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a2: lload 4
      // a4: dup2_x1
      // a5: pop2
      // a6: bipush 2
      // a7: anewarray 156
      // aa: dup_x1
      // ab: swap
      // ac: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // af: bipush 1
      // b0: swap
      // b1: aastore
      // b2: dup_x2
      // b3: dup_x2
      // b4: pop
      // b5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // b8: bipush 0
      // b9: swap
      // ba: aastore
      // bb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22587 ]
      // be: lload 2
      // bf: invokedynamic H (Ljava/lang/Object;JJ)V bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c4: aload 0
      // c5: lload 6
      // c7: bipush 1
      // c8: anewarray 156
      // cb: dup_x2
      // cc: dup_x2
      // cd: pop
      // ce: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // d1: bipush 0
      // d2: swap
      // d3: aastore
      // d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22588 ]
      // d7: lload 2
      // d8: invokedynamic ø (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // dd: return
   }

   private void _x/* $VF was: 6x*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      c<"A">(this, a<"t">((int)Constants.ci<"c",2499>(), (long)Constants.cl<"c",22589>() ^ var2), (long)Constants.cl<"c",22590>(), var2);
      c<"A">(this, a<"t">((int)Constants.ci<"c",2500>(), (long)Constants.cl<"c",22591>() ^ var2), (long)Constants.cl<"c",22592>(), var2);
      c<"A">(this, a<"t">((int)Constants.ci<"c",2501>(), (long)Constants.cl<"c",22593>() ^ var2), (long)Constants.cl<"c",22594>(), var2);
      c<"A">(this, (boolean)a<"t">((int)Constants.ci<"c",2502>(), (long)Constants.cl<"c",22595>() ^ var2), (long)Constants.cl<"c",22596>(), var2);
      c<"A">(this, (boolean)a<"t">((int)Constants.ci<"c",2503>(), (long)Constants.cl<"c",22597>() ^ var2), (long)Constants.cl<"c",22598>(), var2);
      c<"A">(this, (boolean)a<"t">((int)Constants.ci<"c",2504>(), (long)Constants.cl<"c",22599>() ^ var2), (long)Constants.cl<"c",22600>(), var2);
   }

   private static boolean _/* $VF was: 2*/(long var0, class_1792 var2) {
      var0 = b ^ var0;
      return c<"ø">(var2, c<"Ñ">((long)Constants.cl<"c",22601>(), var0), (long)Constants.cl<"c",22602>(), var0);
   }

   static {
      a.b804821ee8d998c32.a.init(5C.class, 189);
      b();
      long var0 = b ^ 85956601468371L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[17];
      int var5 = 0;
      String var6 = "\u001c®ð\u0099¬ÕÂY?\u0097\u0093LþÙÜÙ\u009cä\b\u0086\u001an\u0099¸\u0099UVÿÏ©÷b\u008f(\u0016;ù3j£@\f\u008e÷\u008e\u007f\u0084[^ãê\u000b|xïºUÅ®J\u000bz\u0092ÖÕÜúÇXsfe\u008e\u0090\u008eæ\u001b·âScñ\u0018g¦Ï\u0006É\u0010¼¨¶\u009f\u0006*æ¾\u001cÿf\u0005x¦\u0093OtJ¢;Åµ\u008a!ÌS?è\u0002ö\u008a";
      int var7 = "\u001c®ð\u0099¬ÕÂY?\u0097\u0093LþÙÜÙ\u009cä\b\u0086\u001an\u0099¸\u0099UVÿÏ©÷b\u008f(\u0016;ù3j£@\f\u008e÷\u008e\u007f\u0084[^ãê\u000b|xïºUÅ®J\u000bz\u0092ÖÕÜúÇXsfe\u008e\u0090\u008eæ\u001b·âScñ\u0018g¦Ï\u0006É\u0010¼¨¶\u009f\u0006*æ¾\u001cÿf\u0005x¦\u0093OtJ¢;Åµ\u008a!ÌS?è\u0002ö\u008a"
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
                     d = new Integer[17];
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "úæ¬\u0091;7#\t.ô\u0002à¬.o8";
                  var7 = "úæ¬\u0091;7#\t.ô\u0002à¬.o8".length();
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
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",22603>()) ^ (int)Constants.ci<"c",2505>();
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
                  Cipher.getInstance((String)Constants.cs<"c",13326>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",13327>()),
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
            throw new RuntimeException((String)Constants.cs<"c",13328>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",2506>()) << 24
            | (var10[5] & (int)Constants.ci<"c",2507>()) << 16
            | (var10[6] & (int)Constants.ci<"c",2508>()) << 8
            | var10[7] & (int)Constants.ci<"c",2509>();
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
            (String)Constants.cs<"c",13329>() + (String)Constants.cs<"c",13330>() + var1 + (String)Constants.cs<"c",13331>() + var2.toString(), var5
         );
      }
   }

   private static native int e(long var0, long var2);

   private static void b() {
      Object[] var10000 = i;
      i[0] = (String)Constants.cs<"c",13332>();
      var10000[1] = int.class;
      j[1] = (String)Constants.cs<"c",13333>();
      var10000[2] = (String)Constants.cs<"c",13334>();
      var10000[3] = (String)Constants.cs<"c",13335>();
      var10000[4] = (String)Constants.cs<"c",13336>();
      var10000[5] = void.class;
      j[5] = (String)Constants.cs<"c",13337>();
      var10000[6] = (String)Constants.cs<"c",13338>();
      var10000[7] = (String)Constants.cs<"c",13339>();
      var10000[8] = (String)Constants.cs<"c",13340>();
      var10000[9] = boolean.class;
      j[9] = (String)Constants.cs<"c",13341>();
      var10000[10] = (String)Constants.cs<"c",13342>();
      var10000[11] = (String)Constants.cs<"c",13343>();
      var10000[12] = (String)Constants.cs<"c",13344>();
      var10000[13] = (String)Constants.cs<"c",13345>();
      var10000[14] = (String)Constants.cs<"c",13346>();
      var10000[15] = (String)Constants.cs<"c",13347>();
      var10000[16] = (String)Constants.cs<"c",13348>();
      var10000[17] = (String)Constants.cs<"c",13349>();
      var10000[18] = (String)Constants.cs<"c",13350>();
      var10000[19] = (String)Constants.cs<"c",13351>();
      var10000[20] = (String)Constants.cs<"c",13352>();
      var10000[21] = (String)Constants.cs<"c",13353>();
      var10000[22] = (String)Constants.cs<"c",13354>();
      var10000[23] = (String)Constants.cs<"c",13355>();
      var10000[24] = (String)Constants.cs<"c",13356>();
      var10000[25] = (String)Constants.cs<"c",13357>();
      var10000[26] = (String)Constants.cs<"c",13358>();
      var10000[27] = (String)Constants.cs<"c",13359>();
      var10000[28] = (String)Constants.cs<"c",13360>();
      var10000[29] = (String)Constants.cs<"c",13361>();
      var10000[30] = (String)Constants.cs<"c",13362>();
      var10000[31] = (String)Constants.cs<"c",13363>();
      var10000[32] = (String)Constants.cs<"c",13364>();
      var10000[33] = (String)Constants.cs<"c",13365>();
      var10000[34] = long.class;
      j[34] = (String)Constants.cs<"c",13366>();
      var10000[35] = (String)Constants.cs<"c",13367>();
      var10000[36] = (String)Constants.cs<"c",13368>();
      var10000[37] = (String)Constants.cs<"c",13369>();
      var10000[38] = (String)Constants.cs<"c",13370>();
      var10000[39] = (String)Constants.cs<"c",13371>();
      var10000[40] = (String)Constants.cs<"c",13372>();
      var10000[41] = (String)Constants.cs<"c",13373>();
      var10000[42] = (String)Constants.cs<"c",13374>();
      var10000[43] = (String)Constants.cs<"c",13375>();
      var10000[44] = (String)Constants.cs<"c",13376>();
      var10000[45] = (String)Constants.cs<"c",13377>();
      var10000[46] = (String)Constants.cs<"c",13378>();
      var10000[47] = (String)Constants.cs<"c",13379>();
      var10000[48] = (String)Constants.cs<"c",13380>();
      var10000[49] = (String)Constants.cs<"c",13381>();
      var10000[50] = (String)Constants.cs<"c",13382>();
      var10000[51] = (String)Constants.cs<"c",13383>();
      var10000[52] = (String)Constants.cs<"c",13384>();
      var10000[53] = (String)Constants.cs<"c",13385>();
      var10000[54] = (String)Constants.cs<"c",13386>();
      var10000[55] = (String)Constants.cs<"c",13387>();
      var10000[56] = (String)Constants.cs<"c",13388>();
      var10000[57] = (String)Constants.cs<"c",13389>();
      var10000[58] = (String)Constants.cs<"c",13390>();
      var10000[59] = (String)Constants.cs<"c",13391>();
      var10000[60] = (String)Constants.cs<"c",13392>();
      var10000[61] = (String)Constants.cs<"c",13393>();
      var10000[62] = (String)Constants.cs<"c",13394>();
      var10000[63] = (String)Constants.cs<"c",13395>();
      var10000[64] = (String)Constants.cs<"c",13396>();
      var10000[65] = (String)Constants.cs<"c",13397>();
      var10000[66] = (String)Constants.cs<"c",13398>();
      var10000[67] = (String)Constants.cs<"c",13399>();
      var10000[68] = (String)Constants.cs<"c",13400>();
      var10000[69] = (String)Constants.cs<"c",13401>();
      var10000[70] = (String)Constants.cs<"c",13402>();
      var10000[71] = (String)Constants.cs<"c",13403>();
      var10000[72] = (String)Constants.cs<"c",13404>();
      var10000[73] = (String)Constants.cs<"c",13405>();
      var10000[74] = (String)Constants.cs<"c",13406>();
      var10000[75] = (String)Constants.cs<"c",13407>();
      var10000[76] = (String)Constants.cs<"c",13408>();
      var10000[77] = (String)Constants.cs<"c",13409>();
      var10000[78] = (String)Constants.cs<"c",13410>();
      var10000[79] = (String)Constants.cs<"c",13411>();
      var10000[80] = (String)Constants.cs<"c",13412>();
      var10000[81] = (String)Constants.cs<"c",13413>();
      var10000[82] = (String)Constants.cs<"c",13414>();
      var10000[83] = (String)Constants.cs<"c",13415>();
      var10000[84] = (String)Constants.cs<"c",13416>();
      var10000[85] = (String)Constants.cs<"c",13417>();
      var10000[86] = (String)Constants.cs<"c",13418>();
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

            if (var12.getName().equals((String)Constants.cs<"c",13419>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",13420>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",22604>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",13421>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",22605>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",13422>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",13423>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",13424>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",22606>(), 0L);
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
         if (var8 != 'X' && var8 != 'A' && var8 != 209 && var8 != 212) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 248) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'H') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'X') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'A') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 209) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",13425>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",13426>()))
            .append((String)Constants.cs<"c",13427>())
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
            (String)Constants.cs<"c",13428>() + (String)Constants.cs<"c",13429>() + var1 + (String)Constants.cs<"c",13430>() + var2.toString(), var5
         );
      }
   }
}
