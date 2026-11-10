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

public class 5A extends 5u {
   private 4e 8;
   private 4X 2;
   private 4X 4;
   private int 85;
   private static final long b = dev.krypton.d.a(2459478232555167629L, 1081676575667642964L, MethodHandles.lookup().lookupClass()).a(194405008272179L);
   private static final long[] c;
   private static final Integer[] d;
   private static final Map e = new HashMap(13);
   private static final Object[] i = new Object[76];
   private static final String[] j = new String[76];

   public _A/* $VF was: 5A*/(long var1) {
      var1 = b ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",22362>()) & (long)Constants.cl<"c",22363>();
      super(var3);
   }

   @Override
   public native void _/* $VF was: 0*/(Object[] var1);

   @Override
   public native void _/* $VF was: 4*/();

   @3T
   public void _/* $VF was: 7*/(4a param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/5A.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22364 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22365 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22366 ]
      // 011: land
      // 012: lstore 4
      // 014: dup2
      // 015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22367 ]
      // 018: lxor
      // 019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22368 ]
      // 01c: land
      // 01d: lstore 6
      // 01f: dup2
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22369 ]
      // 023: lxor
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22370 ]
      // 027: land
      // 028: lstore 8
      // 02a: dup2
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22371 ]
      // 02e: lxor
      // 02f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22372 ]
      // 032: land
      // 033: lstore 10
      // 035: dup2
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22373 ]
      // 039: lxor
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22374 ]
      // 03d: land
      // 03e: lstore 12
      // 040: pop2
      // 041: invokestatic dev/krypton/9J.5 ()[Ldev/krypton/0Z;
      // 044: astore 14
      // 046: aload 0
      // 047: aload 14
      // 049: ifnull 070
      // 04c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22375 ]
      // 04f: lload 2
      // 050: invokedynamic ú (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22376 ]
      // 058: lload 2
      // 059: invokedynamic ú (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: ifnull 0ba
      // 061: goto 068
      // 064: invokestatic dev/krypton/5A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 067: athrow
      // 068: aload 0
      // 069: goto 070
      // 06c: invokestatic dev/krypton/5A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 06f: athrow
      // 070: aload 14
      // 072: ifnull 099
      // 075: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22377 ]
      // 078: lload 2
      // 079: invokedynamic ú (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22378 ]
      // 081: lload 2
      // 082: invokedynamic ú (Ljava/lang/Object;JJ)Lnet/minecraft/class_636; bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: ifnull 0ba
      // 08a: goto 091
      // 08d: invokestatic dev/krypton/5A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 090: athrow
      // 091: aload 0
      // 092: goto 099
      // 095: invokestatic dev/krypton/5A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 098: athrow
      // 099: aload 14
      // 09b: ifnull 0c0
      // 09e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22379 ]
      // 0a1: lload 2
      // 0a2: invokedynamic ú (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22380 ]
      // 0aa: lload 2
      // 0ab: invokedynamic ú (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: ifnull 0bf
      // 0b3: goto 0ba
      // 0b6: invokestatic dev/krypton/5A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b9: athrow
      // 0ba: return
      // 0bb: invokestatic dev/krypton/5A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0be: athrow
      // 0bf: aload 0
      // 0c0: aload 14
      // 0c2: ifnull 0f2
      // 0c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22381 ]
      // 0c8: lload 2
      // 0c9: invokedynamic ú (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22382 ]
      // 0d1: lload 2
      // 0d2: invokedynamic ú (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22383 ]
      // 0da: lload 2
      // 0db: invokedynamic ß (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: ifeq 14e
      // 0e3: goto 0ea
      // 0e6: invokestatic dev/krypton/5A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0e9: athrow
      // 0ea: aload 0
      // 0eb: goto 0f2
      // 0ee: invokestatic dev/krypton/5A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0f1: athrow
      // 0f2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22384 ]
      // 0f5: lload 2
      // 0f6: invokedynamic ú (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22385 ]
      // 0fe: lload 2
      // 0ff: invokedynamic ú (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: aload 14
      // 106: ifnull 142
      // 109: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22386 ]
      // 10c: lload 2
      // 10d: invokedynamic ß (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: ifne 14e
      // 115: goto 11c
      // 118: invokestatic dev/krypton/5A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 11b: athrow
      // 11c: aload 0
      // 11d: aload 14
      // 11f: ifnull 154
      // 122: goto 129
      // 125: invokestatic dev/krypton/5A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 128: athrow
      // 129: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22387 ]
      // 12c: lload 2
      // 12d: invokedynamic ú (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22388 ]
      // 135: lload 2
      // 136: invokedynamic ú (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: goto 142
      // 13e: invokestatic dev/krypton/5A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 141: athrow
      // 142: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22389 ]
      // 145: lload 2
      // 146: invokedynamic ß (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: ifeq 153
      // 14e: return
      // 14f: invokestatic dev/krypton/5A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 152: athrow
      // 153: aload 0
      // 154: aload 14
      // 156: ifnull 1a7
      // 159: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22390 ]
      // 15c: lload 2
      // 15d: invokedynamic ú (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22391 ]
      // 165: lload 2
      // 166: invokedynamic ú (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22392 ]
      // 16e: lload 2
      // 16f: invokedynamic ß (Ljava/lang/Object;JJ)F bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: aload 0
      // 175: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22393 ]
      // 178: lload 2
      // 179: invokedynamic ú (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17e: lload 10
      // 180: bipush 1
      // 181: anewarray 160
      // 184: dup_x2
      // 185: dup_x2
      // 186: pop
      // 187: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 18a: bipush 0
      // 18b: swap
      // 18c: aastore
      // 18d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22394 ]
      // 190: lload 2
      // 191: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 196: fcmpl
      // 197: ifle 1a6
      // 19a: goto 1a1
      // 19d: invokestatic dev/krypton/5A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1a0: athrow
      // 1a1: return
      // 1a2: invokestatic dev/krypton/5A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1a5: athrow
      // 1a6: aload 0
      // 1a7: aload 14
      // 1a9: ifnull 1db
      // 1ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22395 ]
      // 1af: lload 2
      // 1b0: invokedynamic ú (Ljava/lang/Object;JJ)I bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b5: ifle 1da
      // 1b8: goto 1bf
      // 1bb: invokestatic dev/krypton/5A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1be: athrow
      // 1bf: aload 0
      // 1c0: dup
      // 1c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22396 ]
      // 1c4: lload 2
      // 1c5: invokedynamic ú (Ljava/lang/Object;JJ)I bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ca: bipush 1
      // 1cb: isub
      // 1cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22397 ]
      // 1cf: lload 2
      // 1d0: invokedynamic Å (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d5: return
      // 1d6: invokestatic dev/krypton/5A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1d9: athrow
      // 1da: aload 0
      // 1db: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22398 ]
      // 1de: lload 2
      // 1df: invokedynamic ú (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22399 ]
      // 1e7: lload 2
      // 1e8: invokedynamic ú (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22400 ]
      // 1f0: lload 2
      // 1f1: invokedynamic ß (Ljava/lang/Object;JJ)Lnet/minecraft/class_1661; bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22401 ]
      // 1f9: lload 2
      // 1fa: invokedynamic ß (Ljava/lang/Object;JJ)I bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ff: istore 15
      // 201: iload 15
      // 203: istore 16
      // 205: aload 0
      // 206: aload 14
      // 208: ifnull 2c1
      // 20b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22402 ]
      // 20e: lload 2
      // 20f: invokedynamic ú (Ljava/lang/Object;JJ)Ldev/krypton/4e; bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 214: lload 4
      // 216: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22403 ]
      // 219: lload 2
      // 21a: invokedynamic F (JJ)Ldev/krypton/6x; bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21f: bipush 2
      // 220: anewarray 160
      // 223: dup_x1
      // 224: swap
      // 225: bipush 1
      // 226: swap
      // 227: aastore
      // 228: dup_x2
      // 229: dup_x2
      // 22a: pop
      // 22b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 22e: bipush 0
      // 22f: swap
      // 230: aastore
      // 231: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22404 ]
      // 234: lload 2
      // 235: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23a: ifeq 2b9
      // 23d: goto 244
      // 240: invokestatic dev/krypton/5A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 243: athrow
      // 244: aload 0
      // 245: lload 6
      // 247: bipush 1
      // 248: anewarray 160
      // 24b: dup_x2
      // 24c: dup_x2
      // 24d: pop
      // 24e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 251: bipush 0
      // 252: swap
      // 253: aastore
      // 254: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22405 ]
      // 257: lload 2
      // 258: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25d: aload 14
      // 25f: ifnull 278
      // 262: goto 269
      // 265: invokestatic dev/krypton/5A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 268: athrow
      // 269: istore 16
      // 26b: iload 16
      // 26d: bipush -1
      // 26e: if_icmpne 276
      // 271: return
      // 272: invokestatic dev/krypton/5A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 275: athrow
      // 276: iload 16
      // 278: aload 14
      // 27a: ifnull 292
      // 27d: iload 15
      // 27f: if_icmpeq 30d
      // 282: goto 289
      // 285: invokestatic dev/krypton/5A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 288: athrow
      // 289: iload 16
      // 28b: goto 292
      // 28e: invokestatic dev/krypton/5A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 291: athrow
      // 292: lload 8
      // 294: dup2_x1
      // 295: pop2
      // 296: bipush 2
      // 297: anewarray 160
      // 29a: dup_x1
      // 29b: swap
      // 29c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 29f: bipush 1
      // 2a0: swap
      // 2a1: aastore
      // 2a2: dup_x2
      // 2a3: dup_x2
      // 2a4: pop
      // 2a5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2a8: bipush 0
      // 2a9: swap
      // 2aa: aastore
      // 2ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22406 ]
      // 2ae: lload 2
      // 2af: invokedynamic Ò (Ljava/lang/Object;JJ)V bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b4: aload 14
      // 2b6: ifnonnull 30d
      // 2b9: aload 0
      // 2ba: goto 2c1
      // 2bd: invokestatic dev/krypton/5A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2c0: athrow
      // 2c1: aload 14
      // 2c3: ifnull 30e
      // 2c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22407 ]
      // 2c9: lload 2
      // 2ca: invokedynamic ú (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22408 ]
      // 2d2: lload 2
      // 2d3: invokedynamic ú (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22409 ]
      // 2db: lload 2
      // 2dc: invokedynamic ß (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e1: lload 12
      // 2e3: bipush 2
      // 2e4: anewarray 160
      // 2e7: dup_x2
      // 2e8: dup_x2
      // 2e9: pop
      // 2ea: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2ed: bipush 1
      // 2ee: swap
      // 2ef: aastore
      // 2f0: dup_x1
      // 2f1: swap
      // 2f2: bipush 0
      // 2f3: swap
      // 2f4: aastore
      // 2f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22410 ]
      // 2f8: lload 2
      // 2f9: invokedynamic Ò (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fe: ifne 30d
      // 301: goto 308
      // 304: invokestatic dev/krypton/5A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 307: athrow
      // 308: return
      // 309: invokestatic dev/krypton/5A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 30c: athrow
      // 30d: aload 0
      // 30e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22411 ]
      // 311: lload 2
      // 312: invokedynamic ú (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 317: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22412 ]
      // 31a: lload 2
      // 31b: invokedynamic ú (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 320: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22413 ]
      // 323: lload 2
      // 324: invokedynamic ß (Ljava/lang/Object;JJ)F bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 329: fstore 17
      // 32b: aload 0
      // 32c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22414 ]
      // 32f: lload 2
      // 330: invokedynamic ú (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 335: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22415 ]
      // 338: lload 2
      // 339: invokedynamic ú (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33e: aload 0
      // 33f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22416 ]
      // 342: lload 2
      // 343: invokedynamic ú (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 348: lload 10
      // 34a: bipush 1
      // 34b: anewarray 160
      // 34e: dup_x2
      // 34f: dup_x2
      // 350: pop
      // 351: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 354: bipush 0
      // 355: swap
      // 356: aastore
      // 357: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22417 ]
      // 35a: lload 2
      // 35b: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 360: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22418 ]
      // 363: lload 2
      // 364: invokedynamic ß (Ljava/lang/Object;FJJ)V bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 369: aload 0
      // 36a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22419 ]
      // 36d: lload 2
      // 36e: invokedynamic ú (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 373: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22420 ]
      // 376: lload 2
      // 377: invokedynamic ú (Ljava/lang/Object;JJ)Lnet/minecraft/class_636; bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37c: aload 0
      // 37d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22421 ]
      // 380: lload 2
      // 381: invokedynamic ú (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 386: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22422 ]
      // 389: lload 2
      // 38a: invokedynamic ú (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22423 ]
      // 392: lload 2
      // 393: invokedynamic F (JJ)Lnet/minecraft/class_1268; bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 398: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22424 ]
      // 39b: lload 2
      // 39c: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1269; bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a1: astore 18
      // 3a3: aload 0
      // 3a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22425 ]
      // 3a7: lload 2
      // 3a8: invokedynamic ú (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22426 ]
      // 3b0: lload 2
      // 3b1: invokedynamic ú (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b6: fload 17
      // 3b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22427 ]
      // 3bb: lload 2
      // 3bc: invokedynamic ß (Ljava/lang/Object;FJJ)V bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c1: iload 16
      // 3c3: aload 14
      // 3c5: ifnull 408
      // 3c8: iload 15
      // 3ca: if_icmpeq 3fd
      // 3cd: goto 3d4
      // 3d0: invokestatic dev/krypton/5A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3d3: athrow
      // 3d4: lload 8
      // 3d6: iload 15
      // 3d8: bipush 2
      // 3d9: anewarray 160
      // 3dc: dup_x1
      // 3dd: swap
      // 3de: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3e1: bipush 1
      // 3e2: swap
      // 3e3: aastore
      // 3e4: dup_x2
      // 3e5: dup_x2
      // 3e6: pop
      // 3e7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3ea: bipush 0
      // 3eb: swap
      // 3ec: aastore
      // 3ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22428 ]
      // 3f0: lload 2
      // 3f1: invokedynamic Ò (Ljava/lang/Object;JJ)V bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f6: goto 3fd
      // 3f9: invokestatic dev/krypton/5A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3fc: athrow
      // 3fd: aload 18
      // 3ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22429 ]
      // 402: lload 2
      // 403: invokedynamic ß (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 408: ifeq 44e
      // 40b: aload 0
      // 40c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22430 ]
      // 40f: lload 2
      // 410: invokedynamic ú (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 415: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22431 ]
      // 418: lload 2
      // 419: invokedynamic ú (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22432 ]
      // 421: lload 2
      // 422: invokedynamic F (JJ)Lnet/minecraft/class_1268; bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 427: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22433 ]
      // 42a: lload 2
      // 42b: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 430: aload 0
      // 431: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2486 ]
      // 434: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22434 ]
      // 437: lload 2
      // 438: lxor
      // 439: invokedynamic o (IJ)I bsm=dev/krypton/5A.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22435 ]
      // 441: lload 2
      // 442: invokedynamic Å (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 447: goto 44e
      // 44a: invokestatic dev/krypton/5A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 44d: athrow
      // 44e: return
   }

   private int _/* $VF was: 2*/(Object[] param1) {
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
      // 0c: getstatic dev/krypton/5A.b J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22436 ]
      // 17: lxor
      // 18: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22437 ]
      // 1b: land
      // 1c: lstore 4
      // 1e: dup2
      // 1f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22438 ]
      // 22: lxor
      // 23: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22439 ]
      // 26: land
      // 27: lstore 6
      // 29: pop2
      // 2a: aload 0
      // 2b: lconst_0
      // 2c: lload 4
      // 2e: bipush 2
      // 2f: anewarray 160
      // 32: dup_x2
      // 33: dup_x2
      // 34: pop
      // 35: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 38: bipush 1
      // 39: swap
      // 3a: aastore
      // 3b: dup_x2
      // 3c: dup_x2
      // 3d: pop
      // 3e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 41: bipush 0
      // 42: swap
      // 43: aastore
      // 44: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22440 ]
      // 47: lload 2
      // 48: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: l2i
      // 4e: istore 9
      // 50: invokestatic dev/krypton/9J.5 ()[Ldev/krypton/0Z;
      // 53: bipush 0
      // 54: istore 10
      // 56: astore 8
      // 58: iload 10
      // 5a: iload 9
      // 5c: if_icmpge d1
      // 5f: aload 0
      // 60: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22441 ]
      // 63: lload 2
      // 64: invokedynamic ú (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22442 ]
      // 6c: lload 2
      // 6d: invokedynamic ú (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22443 ]
      // 75: lload 2
      // 76: invokedynamic ß (Ljava/lang/Object;JJ)Lnet/minecraft/class_1661; bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: iload 10
      // 7d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22444 ]
      // 80: lload 2
      // 81: invokedynamic ß (Ljava/lang/Object;IJJ)Lnet/minecraft/class_1799; bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: lload 6
      // 88: bipush 2
      // 89: anewarray 160
      // 8c: dup_x2
      // 8d: dup_x2
      // 8e: pop
      // 8f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 92: bipush 1
      // 93: swap
      // 94: aastore
      // 95: dup_x1
      // 96: swap
      // 97: bipush 0
      // 98: swap
      // 99: aastore
      // 9a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22445 ]
      // 9d: lload 2
      // 9e: invokedynamic Ò (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a3: aload 8
      // a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22446 ]
      // a8: lload 2
      // a9: lcmp
      // aa: iflt b2
      // ad: ifnull da
      // b0: aload 8
      // b2: ifnull c8
      // b5: goto bc
      // b8: invokestatic dev/krypton/5A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // bb: athrow
      // bc: ifeq c9
      // bf: goto c6
      // c2: invokestatic dev/krypton/5A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // c5: athrow
      // c6: iload 10
      // c8: ireturn
      // c9: iinc 10 1
      // cc: aload 8
      // ce: ifnonnull 58
      // d1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22447 ]
      // d4: lload 2
      // d5: lcmp
      // d6: iflt cc
      // d9: bipush -1
      // da: ireturn
   }

   static boolean _/* $VF was: 6*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 1
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast net/minecraft/class_1799
      // 11: astore 3
      // 12: pop
      // 13: getstatic dev/krypton/5A.b J
      // 16: lload 1
      // 17: lxor
      // 18: lstore 1
      // 19: invokestatic dev/krypton/9J.5 ()[Ldev/krypton/0Z;
      // 1c: astore 4
      // 1e: aload 3
      // 1f: aload 4
      // 21: ifnull 61
      // 24: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22448 ]
      // 27: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22449 ]
      // 2a: lload 1
      // 2b: lcmp
      // 2c: iflt 52
      // 2f: lload 1
      // 30: invokedynamic F (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22450 ]
      // 38: lload 1
      // 39: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: ifne 4e
      // 41: goto 48
      // 44: invokestatic dev/krypton/5A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 47: athrow
      // 48: bipush 0
      // 49: ireturn
      // 4a: invokestatic dev/krypton/5A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4d: athrow
      // 4e: aload 3
      // 4f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22451 ]
      // 52: lload 1
      // 53: invokedynamic F (JJ)Lnet/minecraft/class_9331; bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22452 ]
      // 5b: lload 1
      // 5c: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: checkcast net/minecraft/class_1844
      // 64: astore 5
      // 66: aload 5
      // 68: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22453 ]
      // 6b: lload 1
      // 6c: lcmp
      // 6d: ifle 81
      // 70: aload 4
      // 72: ifnull 81
      // 75: ifnull d0
      // 78: goto 7f
      // 7b: invokestatic dev/krypton/5A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7e: athrow
      // 7f: aload 5
      // 81: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22454 ]
      // 84: lload 1
      // 85: invokedynamic F (JJ)Lnet/minecraft/class_6880; bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22455 ]
      // 8d: lload 1
      // 8e: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93: aload 4
      // 95: ifnull cd
      // 98: ifne cc
      // 9b: goto a2
      // 9e: invokestatic dev/krypton/5A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // a1: athrow
      // a2: aload 5
      // a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22456 ]
      // a7: lload 1
      // a8: invokedynamic F (JJ)Lnet/minecraft/class_6880; bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22457 ]
      // b0: lload 1
      // b1: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5A.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b6: aload 4
      // b8: ifnull cd
      // bb: goto c2
      // be: invokestatic dev/krypton/5A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // c1: athrow
      // c2: ifeq d0
      // c5: goto cc
      // c8: invokestatic dev/krypton/5A.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // cb: athrow
      // cc: bipush 1
      // cd: goto d1
      // d0: bipush 0
      // d1: ireturn
   }

   static {
      a.b804821ee8d998c32.a.init(5A.class, 207);
      b();
      long var0 = b ^ 77868935082813L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[6];
      int var5 = 0;
      String var6 = "³Ó\"ä\u0019\\\u000b\u0096\"\u008a§ãç§\u008ePñÇýéÕ\u0085Ç\\ÖØÞc\u0003Z\u0000u";
      int var7 = "³Ó\"ä\u0019\\\u000b\u0096\"\u008a§ãç§\u008ePñÇýéÕ\u0085Ç\\ÖØÞc\u0003Z\u0000u".length();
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
                     d = new Integer[6];
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "ÿô\u009a\u000bßÈ\u009d$lIþØ,=»\u009b";
                  var7 = "ÿô\u009a\u000bßÈ\u009d$lIþØ,=»\u009b".length();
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
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",22458>()) ^ (int)Constants.ci<"c",2487>();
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
                  Cipher.getInstance((String)Constants.cs<"c",13207>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",13208>()),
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
            throw new RuntimeException((String)Constants.cs<"c",13209>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",2488>()) << 24
            | (var10[5] & (int)Constants.ci<"c",2489>()) << 16
            | (var10[6] & (int)Constants.ci<"c",2490>()) << 8
            | var10[7] & (int)Constants.ci<"c",2491>();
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
            (String)Constants.cs<"c",13210>() + (String)Constants.cs<"c",13211>() + var1 + (String)Constants.cs<"c",13212>() + var2.toString(), var5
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
               case 0 -> 1;
               case 1 -> 47;
               case 2 -> 15;
               case 3 -> 32;
               case 4 -> 34;
               case 5 -> 17;
               case 6 -> 19;
               case 7 -> 40;
               case 8 -> 36;
               case 9 -> 26;
               case 10 -> 48;
               case 11 -> 14;
               case 12 -> 37;
               case 13 -> 43;
               case 14 -> 11;
               case 15 -> 52;
               case 16 -> 30;
               case 17 -> 39;
               case 18 -> 13;
               case 19 -> 12;
               case 20 -> 35;
               case 21 -> 0;
               case 22 -> 44;
               case 23 -> 45;
               case 24 -> 46;
               case 25 -> 63;
               case 26 -> 5;
               case 27 -> 27;
               case 28 -> 41;
               case 29 -> 59;
               case 30 -> 6;
               case 31 -> 49;
               case 32 -> 10;
               case 33 -> 54;
               case 34 -> 62;
               case 35 -> 31;
               case 36 -> 51;
               case 37 -> 24;
               case 38 -> 25;
               case 39 -> 9;
               case 40 -> 4;
               case 41 -> 33;
               case 42 -> 60;
               case 43 -> 50;
               case 44 -> 38;
               case 45 -> 23;
               case 46 -> 7;
               case 47 -> 18;
               case 48 -> 55;
               case 49 -> 58;
               case 50 -> 3;
               case 51 -> 22;
               case 52 -> 8;
               case 53 -> 16;
               case 54 -> 2;
               case 55 -> 21;
               case 56 -> 56;
               case 57 -> 53;
               case 58 -> 20;
               case 59 -> 29;
               case 60 -> 57;
               case 61 -> 61;
               case 62 -> 28;
               default -> 42;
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
      i[0] = (String)Constants.cs<"c",13213>();
      var10000[1] = (String)Constants.cs<"c",13214>();
      var10000[2] = (String)Constants.cs<"c",13215>();
      var10000[3] = boolean.class;
      j[3] = (String)Constants.cs<"c",13216>();
      var10000[4] = (String)Constants.cs<"c",13217>();
      var10000[5] = (String)Constants.cs<"c",13218>();
      var10000[6] = (String)Constants.cs<"c",13219>();
      var10000[7] = (String)Constants.cs<"c",13220>();
      var10000[8] = (String)Constants.cs<"c",13221>();
      var10000[9] = (String)Constants.cs<"c",13222>();
      var10000[10] = (String)Constants.cs<"c",13223>();
      var10000[11] = (String)Constants.cs<"c",13224>();
      var10000[12] = (String)Constants.cs<"c",13225>();
      var10000[13] = (String)Constants.cs<"c",13226>();
      var10000[14] = (String)Constants.cs<"c",13227>();
      var10000[15] = (String)Constants.cs<"c",13228>();
      var10000[16] = int.class;
      j[16] = (String)Constants.cs<"c",13229>();
      var10000[17] = (String)Constants.cs<"c",13230>();
      var10000[18] = long.class;
      j[18] = (String)Constants.cs<"c",13231>();
      var10000[19] = (String)Constants.cs<"c",13232>();
      var10000[20] = (String)Constants.cs<"c",13233>();
      var10000[21] = (String)Constants.cs<"c",13234>();
      var10000[22] = (String)Constants.cs<"c",13235>();
      var10000[23] = (String)Constants.cs<"c",13236>();
      var10000[24] = void.class;
      j[24] = (String)Constants.cs<"c",13237>();
      var10000[25] = (String)Constants.cs<"c",13238>();
      var10000[26] = (String)Constants.cs<"c",13239>();
      var10000[27] = (String)Constants.cs<"c",13240>();
      var10000[28] = (String)Constants.cs<"c",13241>();
      var10000[29] = float.class;
      j[29] = (String)Constants.cs<"c",13242>();
      var10000[30] = (String)Constants.cs<"c",13243>();
      var10000[31] = (String)Constants.cs<"c",13244>();
      var10000[32] = (String)Constants.cs<"c",13245>();
      var10000[33] = (String)Constants.cs<"c",13246>();
      var10000[34] = (String)Constants.cs<"c",13247>();
      var10000[35] = (String)Constants.cs<"c",13248>();
      var10000[36] = (String)Constants.cs<"c",13249>();
      var10000[37] = (String)Constants.cs<"c",13250>();
      var10000[38] = (String)Constants.cs<"c",13251>();
      var10000[39] = (String)Constants.cs<"c",13252>();
      var10000[40] = (String)Constants.cs<"c",13253>();
      var10000[41] = (String)Constants.cs<"c",13254>();
      var10000[42] = (String)Constants.cs<"c",13255>();
      var10000[43] = (String)Constants.cs<"c",13256>();
      var10000[44] = (String)Constants.cs<"c",13257>();
      var10000[45] = (String)Constants.cs<"c",13258>();
      var10000[46] = (String)Constants.cs<"c",13259>();
      var10000[47] = (String)Constants.cs<"c",13260>();
      var10000[48] = (String)Constants.cs<"c",13261>();
      var10000[49] = (String)Constants.cs<"c",13262>();
      var10000[50] = (String)Constants.cs<"c",13263>();
      var10000[51] = (String)Constants.cs<"c",13264>();
      var10000[52] = (String)Constants.cs<"c",13265>();
      var10000[53] = (String)Constants.cs<"c",13266>();
      var10000[54] = (String)Constants.cs<"c",13267>();
      var10000[55] = (String)Constants.cs<"c",13268>();
      var10000[56] = (String)Constants.cs<"c",13269>();
      var10000[57] = (String)Constants.cs<"c",13270>();
      var10000[58] = (String)Constants.cs<"c",13271>();
      var10000[59] = (String)Constants.cs<"c",13272>();
      var10000[60] = (String)Constants.cs<"c",13273>();
      var10000[61] = (String)Constants.cs<"c",13274>();
      var10000[62] = (String)Constants.cs<"c",13275>();
      var10000[63] = (String)Constants.cs<"c",13276>();
      var10000[64] = (String)Constants.cs<"c",13277>();
      var10000[65] = (String)Constants.cs<"c",13278>();
      var10000[66] = (String)Constants.cs<"c",13279>();
      var10000[67] = (String)Constants.cs<"c",13280>();
      var10000[68] = (String)Constants.cs<"c",13281>();
      var10000[69] = (String)Constants.cs<"c",13282>();
      var10000[70] = (String)Constants.cs<"c",13283>();
      var10000[71] = (String)Constants.cs<"c",13284>();
      var10000[72] = (String)Constants.cs<"c",13285>();
      var10000[73] = (String)Constants.cs<"c",13286>();
      var10000[74] = (String)Constants.cs<"c",13287>();
      var10000[75] = (String)Constants.cs<"c",13288>();
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4]);
            i[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static native Field c(Class var0, String var1, Class var2);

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

            if (var12.getName().equals((String)Constants.cs<"c",13289>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",13290>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",22459>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",13291>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",22460>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",13292>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",13293>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",13294>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",22461>(), 0L);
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
         if (var8 != 250 && var8 != 197 && var8 != 'F' && var8 != 'M') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 223) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 210) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 250) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 197) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'F') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",13295>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",13296>()))
            .append((String)Constants.cs<"c",13297>())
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
            (String)Constants.cs<"c",13298>() + (String)Constants.cs<"c",13299>() + var1 + (String)Constants.cs<"c",13300>() + var2.toString(), var5
         );
      }
   }
}
