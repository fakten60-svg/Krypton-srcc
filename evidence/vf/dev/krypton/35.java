package dev.krypton;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class 35 {
   public static final int 8;
   public static final int 7;
   public static final int 4;
   private static final long a = d.a(6114207980015441615L, 8448954340789121618L, MethodHandles.lookup().lookupClass()).a(190104507453020L);
   private static final Object[] b = new Object[40];
   private static final String[] c = new String[40];

   private _5/* $VF was: 35*/() {
   }

   public static byte[] _/* $VF was: 7*/(Object[] var0) {
      2Y var5 = (2Y)var0[1];
      long var1 = (Long)var0[0];
      int var4 = (Integer)var0[3];
      int var3 = (Integer)var0[2];
      var1 = a ^ var1;
      long var6 = (var1 ^ (long)Constants.cl<"c",8549>()) & (long)Constants.cl<"c",8550>();
      Object[] var10006 = new Object[]{null, null, null, null, var6};
      var10006[3] = 2;
      var10006[2] = var4;
      var10006[1] = var3;
      var10006[0] = var5;
      return a<"ç">(var10006, (long)Constants.cl<"c",8551>(), var1);
   }

   public static byte[] _/* $VF was: 1*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 5
      // 00c: dup
      // 00d: bipush 4
      // 00e: aaload
      // 00f: checkcast java/lang/Long
      // 012: invokevirtual java/lang/Long.longValue ()J
      // 015: lstore 1
      // 016: dup
      // 017: bipush 0
      // 018: aaload
      // 019: checkcast dev/krypton/2Y
      // 01c: astore 6
      // 01e: dup
      // 01f: bipush 3
      // 020: aaload
      // 021: checkcast java/lang/Integer
      // 024: invokevirtual java/lang/Integer.intValue ()I
      // 027: istore 3
      // 028: dup
      // 029: bipush 2
      // 02a: aaload
      // 02b: checkcast java/lang/Integer
      // 02e: invokevirtual java/lang/Integer.intValue ()I
      // 031: istore 4
      // 033: pop
      // 034: getstatic dev/krypton/35.a J
      // 037: lload 1
      // 038: lxor
      // 039: lstore 1
      // 03a: lload 1
      // 03b: dup2
      // 03c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8552 ]
      // 03f: lxor
      // 040: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8553 ]
      // 043: land
      // 044: lstore 7
      // 046: dup2
      // 047: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8554 ]
      // 04a: lxor
      // 04b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8555 ]
      // 04e: land
      // 04f: lstore 9
      // 051: pop2
      // 052: invokestatic dev/krypton/4.4 ()Ljava/lang/String;
      // 055: astore 11
      // 057: aload 6
      // 059: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8556 ]
      // 05c: lload 1
      // 05d: invokedynamic o (Ljava/lang/Object;JJ)[Ldev/krypton/05; bsm=dev/krypton/35.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: arraylength
      // 063: aload 11
      // 065: ifnonnull 07f
      // 068: ifne 07e
      // 06b: goto 072
      // 06e: invokestatic dev/krypton/35.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 071: athrow
      // 072: iload 5
      // 074: iload 5
      // 076: imul
      // 077: newarray 8
      // 079: areturn
      // 07a: invokestatic dev/krypton/35.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 07d: athrow
      // 07e: iload 3
      // 07f: aload 11
      // 081: ifnonnull 093
      // 084: bipush 1
      // 085: if_icmpge 091
      // 088: goto 08f
      // 08b: invokestatic dev/krypton/35.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 08e: athrow
      // 08f: bipush 1
      // 090: istore 3
      // 091: iload 5
      // 093: i2d
      // 094: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 602 ]
      // 097: iload 4
      // 099: i2d
      // 09a: dmul
      // 09b: dsub
      // 09c: dstore 12
      // 09e: dload 12
      // 0a0: aload 6
      // 0a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8557 ]
      // 0a5: lload 1
      // 0a6: invokedynamic o (Ljava/lang/Object;JJ)D bsm=dev/krypton/35.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: aload 6
      // 0ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8558 ]
      // 0b0: lload 1
      // 0b1: invokedynamic o (Ljava/lang/Object;JJ)D bsm=dev/krypton/35.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8559 ]
      // 0b9: lload 1
      // 0ba: invokedynamic ç (DDJJ)D bsm=dev/krypton/35.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: ddiv
      // 0c0: dstore 14
      // 0c2: iload 5
      // 0c4: i2d
      // 0c5: aload 6
      // 0c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8560 ]
      // 0ca: lload 1
      // 0cb: invokedynamic o (Ljava/lang/Object;JJ)D bsm=dev/krypton/35.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: dload 14
      // 0d2: dmul
      // 0d3: dsub
      // 0d4: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 603 ]
      // 0d7: dmul
      // 0d8: aload 6
      // 0da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8561 ]
      // 0dd: lload 1
      // 0de: invokedynamic o (Ljava/lang/Object;JJ)D bsm=dev/krypton/35.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: dload 14
      // 0e5: dmul
      // 0e6: dsub
      // 0e7: dstore 16
      // 0e9: iload 5
      // 0eb: i2d
      // 0ec: aload 6
      // 0ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8562 ]
      // 0f1: lload 1
      // 0f2: invokedynamic o (Ljava/lang/Object;JJ)D bsm=dev/krypton/35.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: dload 14
      // 0f9: dmul
      // 0fa: dsub
      // 0fb: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 604 ]
      // 0fe: dmul
      // 0ff: aload 6
      // 101: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8563 ]
      // 104: lload 1
      // 105: invokedynamic o (Ljava/lang/Object;JJ)D bsm=dev/krypton/35.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: dload 14
      // 10c: dmul
      // 10d: dsub
      // 10e: dstore 18
      // 110: aload 6
      // 112: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8564 ]
      // 115: lload 1
      // 116: invokedynamic o (Ljava/lang/Object;JJ)[Ldev/krypton/05; bsm=dev/krypton/35.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: arraylength
      // 11c: anewarray 6
      // 11f: astore 20
      // 121: bipush 0
      // 122: istore 21
      // 124: iload 21
      // 126: aload 6
      // 128: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8565 ]
      // 12b: lload 1
      // 12c: invokedynamic o (Ljava/lang/Object;JJ)[Ldev/krypton/05; bsm=dev/krypton/35.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: arraylength
      // 132: if_icmpge 276
      // 135: aload 6
      // 137: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8566 ]
      // 13a: lload 1
      // 13b: invokedynamic o (Ljava/lang/Object;JJ)[Ldev/krypton/05; bsm=dev/krypton/35.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: iload 21
      // 142: aaload
      // 143: astore 22
      // 145: aload 22
      // 147: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8567 ]
      // 14a: lload 1
      // 14b: invokedynamic o (Ljava/lang/Object;JJ)I bsm=dev/krypton/35.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: aload 11
      // 152: ifnonnull 283
      // 155: istore 23
      // 157: iload 23
      // 159: bipush 4
      // 15a: imul
      // 15b: newarray 7
      // 15d: astore 24
      // 15f: bipush 0
      // 160: istore 25
      // 162: iload 25
      // 164: iload 23
      // 166: if_icmpge 20d
      // 169: aload 24
      // 16b: iload 25
      // 16d: bipush 4
      // 16e: imul
      // 16f: aload 22
      // 171: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8568 ]
      // 174: lload 1
      // 175: invokedynamic o (Ljava/lang/Object;JJ)[D bsm=dev/krypton/35.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17a: iload 25
      // 17c: bipush 4
      // 17d: imul
      // 17e: daload
      // 17f: dload 14
      // 181: dmul
      // 182: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8569 ]
      // 185: lload 1
      // 186: lcmp
      // 187: ifle 1f5
      // 18a: dload 16
      // 18c: dadd
      // 18d: dastore
      // 18e: aload 11
      // 190: aload 24
      // 192: iload 25
      // 194: bipush 4
      // 195: imul
      // 196: bipush 1
      // 197: iadd
      // 198: aload 22
      // 19a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8570 ]
      // 19d: lload 1
      // 19e: invokedynamic o (Ljava/lang/Object;JJ)[D bsm=dev/krypton/35.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a3: iload 25
      // 1a5: bipush 4
      // 1a6: imul
      // 1a7: bipush 1
      // 1a8: iadd
      // 1a9: daload
      // 1aa: dload 14
      // 1ac: dmul
      // 1ad: dload 18
      // 1af: dadd
      // 1b0: dastore
      // 1b1: aload 24
      // 1b3: iload 25
      // 1b5: bipush 4
      // 1b6: imul
      // 1b7: bipush 2
      // 1b8: iadd
      // 1b9: aload 22
      // 1bb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8571 ]
      // 1be: lload 1
      // 1bf: invokedynamic o (Ljava/lang/Object;JJ)[D bsm=dev/krypton/35.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c4: iload 25
      // 1c6: bipush 4
      // 1c7: imul
      // 1c8: bipush 2
      // 1c9: iadd
      // 1ca: daload
      // 1cb: dload 14
      // 1cd: dmul
      // 1ce: dload 16
      // 1d0: dadd
      // 1d1: dastore
      // 1d2: ifnonnull 24c
      // 1d5: aload 24
      // 1d7: iload 25
      // 1d9: bipush 4
      // 1da: imul
      // 1db: bipush 3
      // 1dc: iadd
      // 1dd: aload 22
      // 1df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8572 ]
      // 1e2: lload 1
      // 1e3: invokedynamic o (Ljava/lang/Object;JJ)[D bsm=dev/krypton/35.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e8: iload 25
      // 1ea: bipush 4
      // 1eb: imul
      // 1ec: bipush 3
      // 1ed: iadd
      // 1ee: daload
      // 1ef: dload 14
      // 1f1: dmul
      // 1f2: dload 18
      // 1f4: dadd
      // 1f5: dastore
      // 1f6: aload 11
      // 1f8: iinc 25 1
      // 1fb: ifnull 162
      // 1fe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8573 ]
      // 201: lload 1
      // 202: lcmp
      // 203: ifle 18e
      // 206: goto 20d
      // 209: invokestatic dev/krypton/35.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 20c: athrow
      // 20d: aload 22
      // 20f: aload 11
      // 211: ifnonnull 239
      // 214: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8574 ]
      // 217: lload 1
      // 218: invokedynamic o (Ljava/lang/Object;JJ)Ldev/krypton/6L; bsm=dev/krypton/35.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8575 ]
      // 220: lload 1
      // 221: invokedynamic û (JJ)Ldev/krypton/6L; bsm=dev/krypton/35.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 226: if_acmpne 24c
      // 229: goto 230
      // 22c: invokestatic dev/krypton/35.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 22f: athrow
      // 230: aload 22
      // 232: goto 239
      // 235: invokestatic dev/krypton/35.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 238: athrow
      // 239: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8576 ]
      // 23c: lload 1
      // 23d: invokedynamic o (Ljava/lang/Object;JJ)D bsm=dev/krypton/35.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 242: dload 14
      // 244: dmul
      // 245: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 605 ]
      // 248: dmul
      // 249: goto 24f
      // 24c: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 606 ]
      // 24f: dstore 25
      // 251: aload 11
      // 253: aload 20
      // 255: iload 21
      // 257: new dev/krypton/1r
      // 25a: dup
      // 25b: aload 22
      // 25d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8577 ]
      // 260: lload 1
      // 261: invokedynamic o (Ljava/lang/Object;JJ)Ldev/krypton/6L; bsm=dev/krypton/35.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 266: dload 25
      // 268: aload 24
      // 26a: iload 23
      // 26c: invokespecial dev/krypton/1r.<init> (Ldev/krypton/6L;D[DI)V
      // 26f: aastore
      // 270: iinc 21 1
      // 273: ifnull 124
      // 276: iload 5
      // 278: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8578 ]
      // 27b: lload 1
      // 27c: lcmp
      // 27d: ifle 283
      // 280: iload 5
      // 282: imul
      // 283: newarray 8
      // 285: astore 21
      // 287: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 607 ]
      // 28a: iload 4
      // 28c: i2d
      // 28d: dmul
      // 28e: dstore 22
      // 290: iload 3
      // 291: istore 24
      // 293: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 608 ]
      // 296: iload 24
      // 298: i2d
      // 299: ddiv
      // 29a: dstore 25
      // 29c: dload 25
      // 29e: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 609 ]
      // 2a1: dmul
      // 2a2: dstore 27
      // 2a4: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 610 ]
      // 2a7: iload 24
      // 2a9: iload 24
      // 2ab: imul
      // 2ac: i2d
      // 2ad: ddiv
      // 2ae: dstore 29
      // 2b0: bipush 0
      // 2b1: istore 31
      // 2b3: iload 31
      // 2b5: iload 5
      // 2b7: if_icmpge 515
      // 2ba: bipush 0
      // 2bb: istore 32
      // 2bd: iload 32
      // 2bf: iload 5
      // 2c1: if_icmpge 505
      // 2c4: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 611 ]
      // 2c7: dstore 33
      // 2c9: aload 11
      // 2cb: lload 1
      // 2cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8579 ]
      // 2cf: lcmp
      // 2d0: ifgt 512
      // 2d3: ifnonnull 510
      // 2d6: bipush 0
      // 2d7: istore 35
      // 2d9: iload 35
      // 2db: iload 24
      // 2dd: if_icmpge 470
      // 2e0: iload 31
      // 2e2: i2d
      // 2e3: dload 27
      // 2e5: dadd
      // 2e6: iload 35
      // 2e8: i2d
      // 2e9: dload 25
      // 2eb: dmul
      // 2ec: dadd
      // 2ed: aload 11
      // 2ef: ifnonnull 47d
      // 2f2: dstore 36
      // 2f4: bipush 0
      // 2f5: istore 38
      // 2f7: iload 38
      // 2f9: iload 24
      // 2fb: if_icmpge 460
      // 2fe: iload 32
      // 300: i2d
      // 301: lload 1
      // 302: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8580 ]
      // 305: lcmp
      // 306: ifge 318
      // 309: aload 11
      // 30b: ifnonnull 47d
      // 30e: dload 27
      // 310: dadd
      // 311: iload 38
      // 313: i2d
      // 314: dload 25
      // 316: dmul
      // 317: dadd
      // 318: dstore 39
      // 31a: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 612 ]
      // 31d: dstore 41
      // 31f: aload 20
      // 321: astore 43
      // 323: aload 43
      // 325: arraylength
      // 326: istore 44
      // 328: bipush 0
      // 329: istore 45
      // 32b: iload 45
      // 32d: iload 44
      // 32f: if_icmpge 449
      // 332: aload 43
      // 334: aload 11
      // 336: ifnonnull 325
      // 339: iload 45
      // 33b: aaload
      // 33c: astore 46
      // 33e: lload 1
      // 33f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8581 ]
      // 342: lcmp
      // 343: ifge 458
      // 346: aload 46
      // 348: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8582 ]
      // 34b: lload 1
      // 34c: invokedynamic ö (Ljava/lang/Object;JJ)Ldev/krypton/6L; bsm=dev/krypton/35.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 351: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8583 ]
      // 354: lload 1
      // 355: invokedynamic û (JJ)Ldev/krypton/6L; bsm=dev/krypton/35.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35a: if_acmpne 3b7
      // 35d: dload 39
      // 35f: dload 36
      // 361: aload 46
      // 363: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8584 ]
      // 366: lload 1
      // 367: invokedynamic ö (Ljava/lang/Object;JJ)[D bsm=dev/krypton/35.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36c: lload 7
      // 36e: dup2_x1
      // 36f: pop2
      // 370: aload 46
      // 372: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8585 ]
      // 375: lload 1
      // 376: invokedynamic ö (Ljava/lang/Object;JJ)I bsm=dev/krypton/35.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37b: bipush 5
      // 37c: anewarray 4
      // 37f: dup_x1
      // 380: swap
      // 381: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 384: bipush 4
      // 385: swap
      // 386: aastore
      // 387: dup_x1
      // 388: swap
      // 389: bipush 3
      // 38a: swap
      // 38b: aastore
      // 38c: dup_x2
      // 38d: dup_x2
      // 38e: pop
      // 38f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 392: bipush 2
      // 393: swap
      // 394: aastore
      // 395: dup_x2
      // 396: dup_x2
      // 397: pop
      // 398: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 39b: bipush 1
      // 39c: swap
      // 39d: aastore
      // 39e: dup_x2
      // 39f: dup_x2
      // 3a0: pop
      // 3a1: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3a4: bipush 0
      // 3a5: swap
      // 3a6: aastore
      // 3a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8586 ]
      // 3aa: lload 1
      // 3ab: invokedynamic ç (Ljava/lang/Object;JJ)D bsm=dev/krypton/35.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b0: goto 41f
      // 3b3: invokestatic dev/krypton/35.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3b6: athrow
      // 3b7: dload 39
      // 3b9: dload 36
      // 3bb: aload 46
      // 3bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8587 ]
      // 3c0: lload 1
      // 3c1: invokedynamic ö (Ljava/lang/Object;JJ)[D bsm=dev/krypton/35.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c6: lload 9
      // 3c8: dup2_x1
      // 3c9: pop2
      // 3ca: aload 46
      // 3cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8588 ]
      // 3cf: lload 1
      // 3d0: invokedynamic ö (Ljava/lang/Object;JJ)I bsm=dev/krypton/35.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d5: aload 46
      // 3d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8589 ]
      // 3da: lload 1
      // 3db: invokedynamic ö (Ljava/lang/Object;JJ)D bsm=dev/krypton/35.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e0: bipush 6
      // 3e2: anewarray 4
      // 3e5: dup_x2
      // 3e6: dup_x2
      // 3e7: pop
      // 3e8: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3eb: bipush 5
      // 3ec: swap
      // 3ed: aastore
      // 3ee: dup_x1
      // 3ef: swap
      // 3f0: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3f3: bipush 4
      // 3f4: swap
      // 3f5: aastore
      // 3f6: dup_x1
      // 3f7: swap
      // 3f8: bipush 3
      // 3f9: swap
      // 3fa: aastore
      // 3fb: dup_x2
      // 3fc: dup_x2
      // 3fd: pop
      // 3fe: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 401: bipush 2
      // 402: swap
      // 403: aastore
      // 404: dup_x2
      // 405: dup_x2
      // 406: pop
      // 407: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 40a: bipush 1
      // 40b: swap
      // 40c: aastore
      // 40d: dup_x2
      // 40e: dup_x2
      // 40f: pop
      // 410: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 413: bipush 0
      // 414: swap
      // 415: aastore
      // 416: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8590 ]
      // 419: lload 1
      // 41a: invokedynamic ç (Ljava/lang/Object;JJ)D bsm=dev/krypton/35.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41f: dstore 47
      // 421: aload 11
      // 423: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8591 ]
      // 426: lload 1
      // 427: lcmp
      // 428: ifle 446
      // 42b: ifnonnull 444
      // 42e: dload 47
      // 430: dload 41
      // 432: dcmpl
      // 433: ifle 441
      // 436: goto 43d
      // 439: invokestatic dev/krypton/35.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 43c: athrow
      // 43d: dload 47
      // 43f: dstore 41
      // 441: iinc 45 1
      // 444: aload 11
      // 446: ifnull 32b
      // 449: lload 1
      // 44a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8592 ]
      // 44d: lcmp
      // 44e: ifgt 328
      // 451: dload 33
      // 453: dload 41
      // 455: dadd
      // 456: dstore 33
      // 458: aload 11
      // 45a: iinc 38 1
      // 45d: ifnull 2f7
      // 460: iinc 35 1
      // 463: lload 1
      // 464: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8593 ]
      // 467: lcmp
      // 468: ifge 2bd
      // 46b: aload 11
      // 46d: ifnull 2d9
      // 470: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8594 ]
      // 473: lload 1
      // 474: lcmp
      // 475: iflt 2bd
      // 478: dload 33
      // 47a: dload 29
      // 47c: dmul
      // 47d: dstore 35
      // 47f: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 613 ]
      // 482: dload 35
      // 484: dload 22
      // 486: ddiv
      // 487: dadd
      // 488: dstore 37
      // 48a: dload 37
      // 48c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8595 ]
      // 48f: lload 1
      // 490: lcmp
      // 491: iflt 4c2
      // 494: aload 11
      // 496: ifnonnull 4c2
      // 499: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 614 ]
      // 49c: dcmpg
      // 49d: ifge 4b9
      // 4a0: goto 4a7
      // 4a3: invokestatic dev/krypton/35.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4a6: athrow
      // 4a7: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 615 ]
      // 4aa: dstore 37
      // 4ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8596 ]
      // 4af: lload 1
      // 4b0: lcmp
      // 4b1: iflt 4fd
      // 4b4: aload 11
      // 4b6: ifnull 4e1
      // 4b9: dload 37
      // 4bb: goto 4c2
      // 4be: invokestatic dev/krypton/35.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4c1: athrow
      // 4c2: aload 11
      // 4c4: ifnonnull 4df
      // 4c7: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 616 ]
      // 4ca: dcmpl
      // 4cb: ifle 4e1
      // 4ce: goto 4d5
      // 4d1: invokestatic dev/krypton/35.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4d4: athrow
      // 4d5: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 617 ]
      // 4d8: goto 4df
      // 4db: invokestatic dev/krypton/35.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4de: athrow
      // 4df: dstore 37
      // 4e1: aload 21
      // 4e3: iload 31
      // 4e5: iload 5
      // 4e7: imul
      // 4e8: iload 32
      // 4ea: iadd
      // 4eb: dload 37
      // 4ed: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 618 ]
      // 4f0: dmul
      // 4f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8597 ]
      // 4f4: lload 1
      // 4f5: invokedynamic ç (DJJ)J bsm=dev/krypton/35.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4fa: l2i
      // 4fb: i2b
      // 4fc: bastore
      // 4fd: aload 11
      // 4ff: iinc 32 1
      // 502: ifnull 2bd
      // 505: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8598 ]
      // 508: lload 1
      // 509: lcmp
      // 50a: ifle 510
      // 50d: iinc 31 1
      // 510: aload 11
      // 512: ifnull 2b3
      // 515: aload 21
      // 517: areturn
   }

   private static double _/* $VF was: 1*/(Object[] param0) {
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
      // 004: checkcast [D
      // 007: astore 1
      // 008: dup
      // 009: bipush 4
      // 00a: aaload
      // 00b: checkcast java/lang/Integer
      // 00e: invokevirtual java/lang/Integer.intValue ()I
      // 011: istore 2
      // 012: dup
      // 013: bipush 2
      // 014: aaload
      // 015: checkcast java/lang/Long
      // 018: invokevirtual java/lang/Long.longValue ()J
      // 01b: lstore 7
      // 01d: dup
      // 01e: bipush 0
      // 01f: aaload
      // 020: checkcast java/lang/Double
      // 023: invokevirtual java/lang/Double.doubleValue ()D
      // 026: dstore 3
      // 027: dup
      // 028: bipush 1
      // 029: aaload
      // 02a: checkcast java/lang/Double
      // 02d: invokevirtual java/lang/Double.doubleValue ()D
      // 030: dstore 5
      // 032: pop
      // 033: getstatic dev/krypton/35.a J
      // 036: lload 7
      // 038: lxor
      // 039: lstore 7
      // 03b: lload 7
      // 03d: dup2
      // 03e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8599 ]
      // 041: lxor
      // 042: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8600 ]
      // 045: land
      // 046: lstore 9
      // 048: pop2
      // 049: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 619 ]
      // 04c: dstore 12
      // 04e: invokestatic dev/krypton/4.4 ()Ljava/lang/String;
      // 051: bipush 0
      // 052: istore 14
      // 054: bipush 0
      // 055: istore 15
      // 057: astore 11
      // 059: iload 15
      // 05b: iload 2
      // 05c: if_icmpge 1a0
      // 05f: aload 1
      // 060: iload 15
      // 062: bipush 4
      // 063: imul
      // 064: daload
      // 065: dstore 16
      // 067: aload 1
      // 068: iload 15
      // 06a: bipush 4
      // 06b: imul
      // 06c: bipush 1
      // 06d: iadd
      // 06e: daload
      // 06f: dstore 18
      // 071: aload 1
      // 072: iload 15
      // 074: bipush 4
      // 075: imul
      // 076: bipush 2
      // 077: iadd
      // 078: daload
      // 079: dstore 20
      // 07b: aload 1
      // 07c: iload 15
      // 07e: bipush 4
      // 07f: imul
      // 080: bipush 3
      // 081: iadd
      // 082: daload
      // 083: dstore 22
      // 085: dload 3
      // 086: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8601 ]
      // 089: lload 7
      // 08b: lcmp
      // 08c: iflt 0ef
      // 08f: aload 11
      // 091: ifnonnull 1b5
      // 094: dload 5
      // 096: dload 16
      // 098: dload 18
      // 09a: dload 20
      // 09c: dload 22
      // 09e: lload 9
      // 0a0: bipush 7
      // 0a2: anewarray 4
      // 0a5: dup_x2
      // 0a6: dup_x2
      // 0a7: pop
      // 0a8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ab: bipush 6
      // 0ad: swap
      // 0ae: aastore
      // 0af: dup_x2
      // 0b0: dup_x2
      // 0b1: pop
      // 0b2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0b5: bipush 5
      // 0b6: swap
      // 0b7: aastore
      // 0b8: dup_x2
      // 0b9: dup_x2
      // 0ba: pop
      // 0bb: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0be: bipush 4
      // 0bf: swap
      // 0c0: aastore
      // 0c1: dup_x2
      // 0c2: dup_x2
      // 0c3: pop
      // 0c4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0c7: bipush 3
      // 0c8: swap
      // 0c9: aastore
      // 0ca: dup_x2
      // 0cb: dup_x2
      // 0cc: pop
      // 0cd: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0d0: bipush 2
      // 0d1: swap
      // 0d2: aastore
      // 0d3: dup_x2
      // 0d4: dup_x2
      // 0d5: pop
      // 0d6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0d9: bipush 1
      // 0da: swap
      // 0db: aastore
      // 0dc: dup_x2
      // 0dd: dup_x2
      // 0de: pop
      // 0df: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0e2: bipush 0
      // 0e3: swap
      // 0e4: aastore
      // 0e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8602 ]
      // 0e8: lload 7
      // 0ea: invokedynamic ç (Ljava/lang/Object;JJ)D bsm=dev/krypton/35.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: dstore 24
      // 0f1: dload 24
      // 0f3: dload 12
      // 0f5: lload 7
      // 0f7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8603 ]
      // 0fa: lcmp
      // 0fb: ifgt 116
      // 0fe: aload 11
      // 100: ifnonnull 116
      // 103: dcmpg
      // 104: ifge 112
      // 107: goto 10e
      // 10a: invokestatic dev/krypton/35.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 10d: athrow
      // 10e: dload 24
      // 110: dstore 12
      // 112: dload 18
      // 114: dload 5
      // 116: dcmpg
      // 117: aload 11
      // 119: ifnonnull 127
      // 11c: ifgt 12a
      // 11f: goto 126
      // 122: invokestatic dev/krypton/35.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 125: athrow
      // 126: bipush 1
      // 127: goto 12b
      // 12a: bipush 0
      // 12b: dload 22
      // 12d: dload 5
      // 12f: dcmpg
      // 130: aload 11
      // 132: ifnonnull 140
      // 135: ifgt 143
      // 138: goto 13f
      // 13b: invokestatic dev/krypton/35.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 13e: athrow
      // 13f: bipush 1
      // 140: goto 144
      // 143: bipush 0
      // 144: if_icmpeq 198
      // 147: dload 16
      // 149: dload 5
      // 14b: dload 18
      // 14d: dsub
      // 14e: dload 20
      // 150: dload 16
      // 152: dsub
      // 153: dmul
      // 154: dload 22
      // 156: dload 18
      // 158: dsub
      // 159: ddiv
      // 15a: dadd
      // 15b: dstore 26
      // 15d: aload 11
      // 15f: lload 7
      // 161: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8604 ]
      // 164: lcmp
      // 165: ifge 19d
      // 168: ifnonnull 19b
      // 16b: dload 26
      // 16d: dload 3
      // 16e: dcmpl
      // 16f: ifle 198
      // 172: goto 179
      // 175: invokestatic dev/krypton/35.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 178: athrow
      // 179: iload 14
      // 17b: aload 11
      // 17d: ifnonnull 192
      // 180: goto 187
      // 183: invokestatic dev/krypton/35.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 186: athrow
      // 187: ifne 195
      // 18a: goto 191
      // 18d: invokestatic dev/krypton/35.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 190: athrow
      // 191: bipush 1
      // 192: goto 196
      // 195: bipush 0
      // 196: istore 14
      // 198: iinc 15 1
      // 19b: aload 11
      // 19d: ifnull 059
      // 1a0: dload 12
      // 1a2: lload 7
      // 1a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8605 ]
      // 1a7: lcmp
      // 1a8: ifgt 065
      // 1ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8606 ]
      // 1ae: lload 7
      // 1b0: invokedynamic ç (DJJ)D bsm=dev/krypton/35.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b5: dstore 15
      // 1b7: iload 14
      // 1b9: ifeq 1c5
      // 1bc: dload 15
      // 1be: goto 1c8
      // 1c1: invokestatic dev/krypton/35.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1c4: athrow
      // 1c5: dload 15
      // 1c7: dneg
      // 1c8: dreturn
   }

   private static double _/* $VF was: 8*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 5
      // 003: aaload
      // 004: checkcast java/lang/Double
      // 007: invokevirtual java/lang/Double.doubleValue ()D
      // 00a: dstore 3
      // 00b: dup
      // 00c: bipush 4
      // 00d: aaload
      // 00e: checkcast java/lang/Integer
      // 011: invokevirtual java/lang/Integer.intValue ()I
      // 014: istore 2
      // 015: dup
      // 016: bipush 0
      // 017: aaload
      // 018: checkcast java/lang/Double
      // 01b: invokevirtual java/lang/Double.doubleValue ()D
      // 01e: dstore 5
      // 020: dup
      // 021: bipush 3
      // 022: aaload
      // 023: checkcast [D
      // 026: astore 1
      // 027: dup
      // 028: bipush 1
      // 029: aaload
      // 02a: checkcast java/lang/Double
      // 02d: invokevirtual java/lang/Double.doubleValue ()D
      // 030: dstore 7
      // 032: dup
      // 033: bipush 2
      // 034: aaload
      // 035: checkcast java/lang/Long
      // 038: invokevirtual java/lang/Long.longValue ()J
      // 03b: lstore 9
      // 03d: pop
      // 03e: getstatic dev/krypton/35.a J
      // 041: lload 9
      // 043: lxor
      // 044: lstore 9
      // 046: lload 9
      // 048: dup2
      // 049: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8607 ]
      // 04c: lxor
      // 04d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8608 ]
      // 050: land
      // 051: lstore 11
      // 053: pop2
      // 054: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 620 ]
      // 057: dstore 14
      // 059: invokestatic dev/krypton/4.4 ()Ljava/lang/String;
      // 05c: bipush 0
      // 05d: istore 16
      // 05f: astore 13
      // 061: iload 16
      // 063: iload 2
      // 064: if_icmpge 11a
      // 067: aload 1
      // 068: iload 16
      // 06a: bipush 4
      // 06b: imul
      // 06c: daload
      // 06d: dstore 17
      // 06f: aload 1
      // 070: iload 16
      // 072: bipush 4
      // 073: imul
      // 074: bipush 1
      // 075: iadd
      // 076: daload
      // 077: dstore 19
      // 079: aload 1
      // 07a: iload 16
      // 07c: bipush 4
      // 07d: imul
      // 07e: bipush 2
      // 07f: iadd
      // 080: daload
      // 081: dstore 21
      // 083: aload 1
      // 084: iload 16
      // 086: bipush 4
      // 087: imul
      // 088: bipush 3
      // 089: iadd
      // 08a: daload
      // 08b: aload 13
      // 08d: ifnonnull 131
      // 090: dstore 23
      // 092: aload 13
      // 094: dload 5
      // 096: dload 7
      // 098: dload 17
      // 09a: dload 19
      // 09c: dload 21
      // 09e: dload 23
      // 0a0: lload 11
      // 0a2: bipush 7
      // 0a4: anewarray 4
      // 0a7: dup_x2
      // 0a8: dup_x2
      // 0a9: pop
      // 0aa: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ad: bipush 6
      // 0af: swap
      // 0b0: aastore
      // 0b1: dup_x2
      // 0b2: dup_x2
      // 0b3: pop
      // 0b4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0b7: bipush 5
      // 0b8: swap
      // 0b9: aastore
      // 0ba: dup_x2
      // 0bb: dup_x2
      // 0bc: pop
      // 0bd: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0c0: bipush 4
      // 0c1: swap
      // 0c2: aastore
      // 0c3: dup_x2
      // 0c4: dup_x2
      // 0c5: pop
      // 0c6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0c9: bipush 3
      // 0ca: swap
      // 0cb: aastore
      // 0cc: dup_x2
      // 0cd: dup_x2
      // 0ce: pop
      // 0cf: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0d2: bipush 2
      // 0d3: swap
      // 0d4: aastore
      // 0d5: dup_x2
      // 0d6: dup_x2
      // 0d7: pop
      // 0d8: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0db: bipush 1
      // 0dc: swap
      // 0dd: aastore
      // 0de: dup_x2
      // 0df: dup_x2
      // 0e0: pop
      // 0e1: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0e4: bipush 0
      // 0e5: swap
      // 0e6: aastore
      // 0e7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8609 ]
      // 0ea: lload 9
      // 0ec: invokedynamic ç (Ljava/lang/Object;JJ)D bsm=dev/krypton/35.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: dstore 25
      // 0f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8610 ]
      // 0f6: lload 9
      // 0f8: lcmp
      // 0f9: ifle 117
      // 0fc: ifnonnull 115
      // 0ff: dload 25
      // 101: dload 14
      // 103: dcmpg
      // 104: ifge 112
      // 107: goto 10e
      // 10a: invokestatic dev/krypton/35.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 10d: athrow
      // 10e: dload 25
      // 110: dstore 14
      // 112: iinc 16 1
      // 115: aload 13
      // 117: ifnull 061
      // 11a: dload 3
      // 11b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8611 ]
      // 11e: lload 9
      // 120: lcmp
      // 121: ifle 06d
      // 124: dload 14
      // 126: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8612 ]
      // 129: lload 9
      // 12b: invokedynamic ç (DJJ)D bsm=dev/krypton/35.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: dsub
      // 131: dreturn
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private static double _/* $VF was: 7*/(Object[] var0) {
      double var5 = (Double)var0[2];
      double var11 = (Double)var0[5];
      double var3 = (Double)var0[1];
      long var13 = (Long)var0[6];
      double var7 = (Double)var0[3];
      double var9 = (Double)var0[4];
      double var1 = (Double)var0[0];
      var13 = a ^ var13;
      double var16 = var9 - var5;
      double var18 = var11 - var7;
      String var10000 = dev.krypton.4.4();
      double var20 = var16 * var16 + var18 * var18;
      String var15 = var10000;

      double var22;
      label101: {
         double var43;
         label100: {
            label99: {
               label105: {
                  label97: {
                     label96: {
                        label106: {
                           try {
                              var41 = var20;
                              if (var15 != null) {
                                 break label97;
                              }

                              var43 = (double)Constants.cd<"c",621>();
                              if ((long)Constants.cl<"c",8613>() < var13) {
                                 break label96;
                              }

                              if (!(var20 < var43)) {
                                 break label106;
                              }
                           } catch (2Q var39) {
                              throw a(var39);
                           }

                           var41 = (double)Constants.cd<"c",622>();
                           if ((long)Constants.cl<"c",8614>() <= var13) {
                              break label97;
                           }

                           var22 = var41;

                           try {
                              if (var15 == null) {
                                 break label105;
                              }
                           } catch (2Q var38) {
                              throw a(var38);
                           }
                        }

                        try {
                           var41 = (var1 - var5) * var16 + (var3 - var7) * var18;
                           var43 = var20;
                        } catch (2Q var34) {
                           throw a(var34);
                        }
                     }

                     try {
                        var41 /= var43;
                     } catch (2Q var33) {
                        throw a(var33);
                     }
                  }

                  var22 = var41;

                  label77: {
                     label108: {
                        try {
                           var42 = var22;
                           if ((long)Constants.cl<"c",8615>() <= var13 || var15 != null) {
                              break label77;
                           }

                           if (!(var22 < (double)Constants.cd<"c",623>())) {
                              break label108;
                           }
                        } catch (2Q var37) {
                           throw a(var37);
                        }

                        var42 = (double)Constants.cd<"c",624>();
                        if (var13 >= (long)Constants.cl<"c",8616>()) {
                           break label99;
                        }

                        var22 = var42;

                        try {
                           if (var15 == null) {
                              break label105;
                           }
                        } catch (2Q var36) {
                           throw a(var36);
                        }
                     }

                     try {
                        var42 = var22;
                     } catch (2Q var32) {
                        throw a(var32);
                     }
                  }

                  try {
                     if (var15 != null) {
                        break label101;
                     }

                     var43 = (double)Constants.cd<"c",625>();
                     if ((long)Constants.cl<"c",8617>() <= var13) {
                        break label100;
                     }

                     if (!(var42 > var43)) {
                        break label105;
                     }
                  } catch (2Q var35) {
                     throw a(var35);
                  }

                  var22 = (double)Constants.cd<"c",626>();
               }

               var42 = var5;
            }

            var43 = var22 * var16;
         }

         var42 += var43;
      }

      double var24 = var42;
      double var26 = var7 + var22 * var18;
      double var28 = var1 - var24;
      double var30 = var3 - var26;
      return var28 * var28 + var30 * var30;
   }

   static {
      a();
      long var1 = a ^ 57874244395901L;
      Cipher var3;
      Cipher var10000 = var3 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var4 = 1; var4 < 8; var4++) {
         var10003[var4] = (byte)(var1 << var4 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var0 = new long[3];
      int var6 = 0;
      String var7 = "é(\bZªËN¦\u008cP\u0092¢ÁMøù;\u0080$©:¶\u0011W";
      int var8 = "é(\bZªËN¦\u008cP\u0092¢ÁMøù;\u0080$©:¶\u0011W".length();
      byte var5 = 0;

      do {
         int var10001 = var5;
         var5 += 8;
         byte[] var9 = var7.substring(var10001, var5).getBytes("ISO-8859-1");
         var10001 = var6++;
         long var10 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
         byte[] var12 = var3.doFinal(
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
         var0[var10001] = var10004;
      } while (var5 < var8);

      4 = (int)var0[2];
      8 = (int)var0[0];
      7 = (int)var0[1];
   }

   private static 2Q a(2Q var0) {
      return var0;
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
               case 0 -> 14;
               case 1 -> 1;
               case 2 -> 17;
               case 3 -> 30;
               case 4 -> 46;
               case 5 -> 12;
               case 6 -> 59;
               case 7 -> 61;
               case 8 -> 40;
               case 9 -> 39;
               case 10 -> 23;
               case 11 -> 47;
               case 12 -> 42;
               case 13 -> 21;
               case 14 -> 20;
               case 15 -> 27;
               case 16 -> 9;
               case 17 -> 18;
               case 18 -> 34;
               case 19 -> 51;
               case 20 -> 11;
               case 21 -> 2;
               case 22 -> 33;
               case 23 -> 44;
               case 24 -> 63;
               case 25 -> 24;
               case 26 -> 36;
               case 27 -> 38;
               case 28 -> 16;
               case 29 -> 41;
               case 30 -> 4;
               case 31 -> 13;
               case 32 -> 49;
               case 33 -> 50;
               case 34 -> 5;
               case 35 -> 15;
               case 36 -> 53;
               case 37 -> 57;
               case 38 -> 32;
               case 39 -> 45;
               case 40 -> 54;
               case 41 -> 52;
               case 42 -> 8;
               case 43 -> 10;
               case 44 -> 35;
               case 45 -> 43;
               case 46 -> 55;
               case 47 -> 22;
               case 48 -> 26;
               case 49 -> 19;
               case 50 -> 3;
               case 51 -> 56;
               case 52 -> 7;
               case 53 -> 58;
               case 54 -> 6;
               case 55 -> 31;
               case 56 -> 62;
               case 57 -> 0;
               case 58 -> 48;
               case 59 -> 25;
               case 60 -> 29;
               case 61 -> 37;
               case 62 -> 28;
               default -> 60;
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
      b[0] = (String)Constants.cs<"c",5944>();
      var10000[1] = (String)Constants.cs<"c",5945>();
      var10000[2] = (String)Constants.cs<"c",5946>();
      var10000[3] = (String)Constants.cs<"c",5947>();
      var10000[4] = int.class;
      c[4] = (String)Constants.cs<"c",5948>();
      var10000[5] = (String)Constants.cs<"c",5949>();
      var10000[6] = (String)Constants.cs<"c",5950>();
      var10000[7] = double.class;
      c[7] = (String)Constants.cs<"c",5951>();
      var10000[8] = (String)Constants.cs<"c",5952>();
      var10000[9] = (String)Constants.cs<"c",5953>();
      var10000[10] = (String)Constants.cs<"c",5954>();
      var10000[11] = (String)Constants.cs<"c",5955>();
      var10000[12] = (String)Constants.cs<"c",5956>();
      var10000[13] = long.class;
      c[13] = (String)Constants.cs<"c",5957>();
      var10000[14] = (String)Constants.cs<"c",5958>();
      var10000[15] = (String)Constants.cs<"c",5959>();
      var10000[16] = (String)Constants.cs<"c",5960>();
      var10000[17] = (String)Constants.cs<"c",5961>();
      var10000[18] = (String)Constants.cs<"c",5962>();
      var10000[19] = (String)Constants.cs<"c",5963>();
      var10000[20] = (String)Constants.cs<"c",5964>();
      var10000[21] = (String)Constants.cs<"c",5965>();
      var10000[22] = (String)Constants.cs<"c",5966>();
      var10000[23] = (String)Constants.cs<"c",5967>();
      var10000[24] = (String)Constants.cs<"c",5968>();
      var10000[25] = (String)Constants.cs<"c",5969>();
      var10000[26] = (String)Constants.cs<"c",5970>();
      var10000[27] = (String)Constants.cs<"c",5971>();
      var10000[28] = (String)Constants.cs<"c",5972>();
      var10000[29] = (String)Constants.cs<"c",5973>();
      var10000[30] = (String)Constants.cs<"c",5974>();
      var10000[31] = (String)Constants.cs<"c",5975>();
      var10000[32] = (String)Constants.cs<"c",5976>();
      var10000[33] = (String)Constants.cs<"c",5977>();
      var10000[34] = (String)Constants.cs<"c",5978>();
      var10000[35] = (String)Constants.cs<"c",5979>();
      var10000[36] = (String)Constants.cs<"c",5980>();
      var10000[37] = (String)Constants.cs<"c",5981>();
      var10000[38] = (String)Constants.cs<"c",5982>();
      var10000[39] = (String)Constants.cs<"c",5983>();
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

            if (var12.getName().equals((String)Constants.cs<"c",5984>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",5985>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",8618>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",5986>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",8619>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",5987>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",5988>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",5989>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",8620>(), 0L);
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
         if (var8 != 246 && var8 != 211 && var8 != 251 && var8 != 242) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'o') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 231) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 246) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 211) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 251) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",5990>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",5991>()))
            .append((String)Constants.cs<"c",5992>())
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
            (String)Constants.cs<"c",5993>() + (String)Constants.cs<"c",5994>() + var1 + (String)Constants.cs<"c",5995>() + var2.toString(), var5
         );
      }
   }
}
