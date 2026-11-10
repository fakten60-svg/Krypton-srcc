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

public class 5T extends 5u {
   private 4e 4;
   private 4X 0;
   private int 85;
   private boolean 8;
   private 5_ 5;
   private static final long b = dev.krypton.d.a(1214355930720059214L, 1914322877501840506L, MethodHandles.lookup().lookupClass()).a(42860258345007L);
   private static final long[] c;
   private static final Integer[] d;
   private static final Map e = new HashMap(13);
   private static final Object[] i = new Object[67];
   private static final String[] j = new String[67];

   public _T/* $VF was: 5T*/(long var1) {
      var1 = b ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",27003>()) & (long)Constants.cl<"c",27004>();
      super(var3);
   }

   @Override
   public native void _/* $VF was: 0*/(Object[] var1);

   @Override
   public native void _/* $VF was: 4*/();

   private static int _/* $VF was: 1*/(Object[] param0) {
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
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 1
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast java/lang/Long
      // 11: invokevirtual java/lang/Long.longValue ()J
      // 14: lstore 2
      // 15: pop
      // 16: getstatic dev/krypton/5T.b J
      // 19: lload 2
      // 1a: lxor
      // 1b: lstore 2
      // 1c: invokestatic dev/krypton/9J.5 ()[Ldev/krypton/0Z;
      // 1f: astore 4
      // 21: iload 1
      // 22: aload 4
      // 24: ifnull 51
      // 27: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2990 ]
      // 29: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27005 ]
      // 2c: lload 2
      // 2d: lxor
      // 2e: invokedynamic w (IJ)I bsm=dev/krypton/5T.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: if_icmpge 50
      // 36: goto 3d
      // 39: invokestatic dev/krypton/5T.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3c: athrow
      // 3d: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2991 ]
      // 3f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27006 ]
      // 42: lload 2
      // 43: lxor
      // 44: invokedynamic w (IJ)I bsm=dev/krypton/5T.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: iload 1
      // 4a: iadd
      // 4b: ireturn
      // 4c: invokestatic dev/krypton/5T.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4f: athrow
      // 50: iload 1
      // 51: ireturn
   }

   @Override
   public native void _/* $VF was: 3*/();

   @3T
   public void _/* $VF was: 4*/(94 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/5T.b J
      // 03: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27007 ]
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27008 ]
      // 0d: lxor
      // 0e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27009 ]
      // 11: land
      // 12: lstore 4
      // 14: dup2
      // 15: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27010 ]
      // 18: lxor
      // 19: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27011 ]
      // 1c: land
      // 1d: lstore 6
      // 1f: pop2
      // 20: invokestatic dev/krypton/9J.5 ()[Ldev/krypton/0Z;
      // 23: astore 8
      // 25: aload 0
      // 26: aload 8
      // 28: ifnull 6a
      // 2b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27012 ]
      // 2e: lload 2
      // 2f: invokedynamic ù (Ljava/lang/Object;JJ)Ldev/krypton/4e; bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: lload 4
      // 36: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27013 ]
      // 39: lload 2
      // 3a: invokedynamic y (JJ)Ldev/krypton/1d; bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: bipush 2
      // 40: anewarray 132
      // 43: dup_x1
      // 44: swap
      // 45: bipush 1
      // 46: swap
      // 47: aastore
      // 48: dup_x2
      // 49: dup_x2
      // 4a: pop
      // 4b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4e: bipush 0
      // 4f: swap
      // 50: aastore
      // 51: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27014 ]
      // 54: lload 2
      // 55: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: ifne 69
      // 5d: goto 64
      // 60: invokestatic dev/krypton/5T.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 63: athrow
      // 64: return
      // 65: invokestatic dev/krypton/5T.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 68: athrow
      // 69: aload 0
      // 6a: aload 8
      // 6c: ifnull a7
      // 6f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27015 ]
      // 72: lload 2
      // 73: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27016 ]
      // 7b: lload 2
      // 7c: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: ifnonnull 90
      // 84: goto 8b
      // 87: invokestatic dev/krypton/5T.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 8a: athrow
      // 8b: return
      // 8c: invokestatic dev/krypton/5T.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 8f: athrow
      // 90: aload 0
      // 91: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2992 ]
      // 93: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27017 ]
      // 96: lload 2
      // 97: lxor
      // 98: invokedynamic w (IJ)I bsm=dev/krypton/5T.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27018 ]
      // a0: lload 2
      // a1: invokedynamic É (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a6: aload 0
      // a7: aload 0
      // a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27019 ]
      // ab: lload 2
      // ac: invokedynamic ù (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b1: lload 6
      // b3: bipush 1
      // b4: anewarray 132
      // b7: dup_x2
      // b8: dup_x2
      // b9: pop
      // ba: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // bd: bipush 0
      // be: swap
      // bf: aastore
      // c0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27020 ]
      // c3: lload 2
      // c4: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27021 ]
      // cc: lload 2
      // cd: invokedynamic É (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d2: return
   }

   @3T
   public void _/* $VF was: 0*/(4a param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/5T.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27022 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27023 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27024 ]
      // 011: land
      // 012: lstore 4
      // 014: dup2
      // 015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27025 ]
      // 018: lxor
      // 019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27026 ]
      // 01c: land
      // 01d: lstore 6
      // 01f: dup2
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27027 ]
      // 023: lxor
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27028 ]
      // 027: land
      // 028: lstore 8
      // 02a: dup2
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27029 ]
      // 02e: lxor
      // 02f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27030 ]
      // 032: land
      // 033: lstore 10
      // 035: dup2
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27031 ]
      // 039: lxor
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27032 ]
      // 03d: land
      // 03e: lstore 12
      // 040: dup2
      // 041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27033 ]
      // 044: lxor
      // 045: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27034 ]
      // 048: land
      // 049: lstore 14
      // 04b: pop2
      // 04c: invokestatic dev/krypton/9J.5 ()[Ldev/krypton/0Z;
      // 04f: astore 16
      // 051: aload 0
      // 052: aload 16
      // 054: ifnull 079
      // 057: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27035 ]
      // 05a: lload 2
      // 05b: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27036 ]
      // 063: lload 2
      // 064: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: ifnonnull 078
      // 06c: goto 073
      // 06f: invokestatic dev/krypton/5T.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 072: athrow
      // 073: return
      // 074: invokestatic dev/krypton/5T.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 077: athrow
      // 078: aload 0
      // 079: aload 16
      // 07b: ifnull 0e7
      // 07e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27037 ]
      // 081: lload 2
      // 082: invokedynamic ù (Ljava/lang/Object;JJ)Ldev/krypton/5_; bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: lload 6
      // 089: bipush 1
      // 08a: anewarray 132
      // 08d: dup_x2
      // 08e: dup_x2
      // 08f: pop
      // 090: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 093: bipush 0
      // 094: swap
      // 095: aastore
      // 096: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27038 ]
      // 099: lload 2
      // 09a: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: ifeq 0e6
      // 0a2: goto 0a9
      // 0a5: invokestatic dev/krypton/5T.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a8: athrow
      // 0a9: aload 0
      // 0aa: aload 16
      // 0ac: ifnull 0e7
      // 0af: goto 0b6
      // 0b2: invokestatic dev/krypton/5T.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b5: athrow
      // 0b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27039 ]
      // 0b9: lload 2
      // 0ba: invokedynamic ù (Ljava/lang/Object;JJ)Ldev/krypton/5_; bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: lload 8
      // 0c1: bipush 1
      // 0c2: anewarray 132
      // 0c5: dup_x2
      // 0c6: dup_x2
      // 0c7: pop
      // 0c8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0cb: bipush 0
      // 0cc: swap
      // 0cd: aastore
      // 0ce: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27040 ]
      // 0d1: lload 2
      // 0d2: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: ifeq 0e6
      // 0da: goto 0e1
      // 0dd: invokestatic dev/krypton/5T.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0e0: athrow
      // 0e1: return
      // 0e2: invokestatic dev/krypton/5T.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0e5: athrow
      // 0e6: aload 0
      // 0e7: aload 16
      // 0e9: ifnull 27e
      // 0ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27041 ]
      // 0ef: lload 2
      // 0f0: invokedynamic ù (Ljava/lang/Object;JJ)Ldev/krypton/4e; bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: lload 4
      // 0f7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27042 ]
      // 0fa: lload 2
      // 0fb: invokedynamic y (JJ)Ldev/krypton/1d; bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: bipush 2
      // 101: anewarray 132
      // 104: dup_x1
      // 105: swap
      // 106: bipush 1
      // 107: swap
      // 108: aastore
      // 109: dup_x2
      // 10a: dup_x2
      // 10b: pop
      // 10c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 10f: bipush 0
      // 110: swap
      // 111: aastore
      // 112: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27043 ]
      // 115: lload 2
      // 116: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: ifeq 27d
      // 11e: goto 125
      // 121: invokestatic dev/krypton/5T.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 124: athrow
      // 125: aload 0
      // 126: aload 16
      // 128: ifnull 14b
      // 12b: goto 132
      // 12e: invokestatic dev/krypton/5T.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 131: athrow
      // 132: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27044 ]
      // 135: lload 2
      // 136: invokedynamic ù (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: ifne 14a
      // 13e: goto 145
      // 141: invokestatic dev/krypton/5T.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 144: athrow
      // 145: return
      // 146: invokestatic dev/krypton/5T.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 149: athrow
      // 14a: aload 0
      // 14b: aload 16
      // 14d: ifnull 195
      // 150: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27045 ]
      // 153: lload 2
      // 154: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: ifle 17e
      // 15c: goto 163
      // 15f: invokestatic dev/krypton/5T.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 162: athrow
      // 163: aload 0
      // 164: dup
      // 165: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27046 ]
      // 168: lload 2
      // 169: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e: bipush 1
      // 16f: isub
      // 170: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27047 ]
      // 173: lload 2
      // 174: invokedynamic É (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: return
      // 17a: invokestatic dev/krypton/5T.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 17d: athrow
      // 17e: aload 0
      // 17f: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2993 ]
      // 181: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27048 ]
      // 184: lload 2
      // 185: lxor
      // 186: invokedynamic w (IJ)I bsm=dev/krypton/5T.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27049 ]
      // 18e: lload 2
      // 18f: invokedynamic É (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: aload 0
      // 195: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27050 ]
      // 198: lload 2
      // 199: invokedynamic y (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19e: lload 14
      // 1a0: bipush 2
      // 1a1: anewarray 132
      // 1a4: dup_x2
      // 1a5: dup_x2
      // 1a6: pop
      // 1a7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1aa: bipush 1
      // 1ab: swap
      // 1ac: aastore
      // 1ad: dup_x1
      // 1ae: swap
      // 1af: bipush 0
      // 1b0: swap
      // 1b1: aastore
      // 1b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27051 ]
      // 1b5: lload 2
      // 1b6: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bb: istore 17
      // 1bd: aload 16
      // 1bf: ifnull 27c
      // 1c2: iload 17
      // 1c4: bipush -1
      // 1c5: if_icmpne 1d4
      // 1c8: goto 1cf
      // 1cb: invokestatic dev/krypton/5T.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1ce: athrow
      // 1cf: return
      // 1d0: invokestatic dev/krypton/5T.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1d3: athrow
      // 1d4: aload 0
      // 1d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27052 ]
      // 1d8: lload 2
      // 1d9: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27053 ]
      // 1e1: lload 2
      // 1e2: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_636; bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e7: aload 0
      // 1e8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27054 ]
      // 1eb: lload 2
      // 1ec: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27055 ]
      // 1f4: lload 2
      // 1f5: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27056 ]
      // 1fd: lload 2
      // 1fe: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 203: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27057 ]
      // 206: lload 2
      // 207: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20c: lload 10
      // 20e: iload 17
      // 210: bipush 2
      // 211: anewarray 132
      // 214: dup_x1
      // 215: swap
      // 216: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 219: bipush 1
      // 21a: swap
      // 21b: aastore
      // 21c: dup_x2
      // 21d: dup_x2
      // 21e: pop
      // 21f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 222: bipush 0
      // 223: swap
      // 224: aastore
      // 225: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27058 ]
      // 228: lload 2
      // 229: invokedynamic I (Ljava/lang/Object;JJ)I bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2994 ]
      // 231: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27059 ]
      // 234: lload 2
      // 235: lxor
      // 236: invokedynamic w (IJ)I bsm=dev/krypton/5T.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27060 ]
      // 23e: lload 2
      // 23f: invokedynamic y (JJ)Lnet/minecraft/class_1713; bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 244: aload 0
      // 245: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27061 ]
      // 248: lload 2
      // 249: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27062 ]
      // 251: lload 2
      // 252: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 257: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27063 ]
      // 25a: lload 2
      // 25b: invokedynamic Á (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 260: aload 0
      // 261: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27064 ]
      // 264: lload 2
      // 265: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27065 ]
      // 26d: lload 2
      // 26e: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 273: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27066 ]
      // 276: lload 2
      // 277: invokedynamic Á (Ljava/lang/Object;JJ)V bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27c: return
      // 27d: aload 0
      // 27e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27067 ]
      // 281: lload 2
      // 282: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 287: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27068 ]
      // 28a: lload 2
      // 28b: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 290: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27069 ]
      // 293: lload 2
      // 294: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_1661; bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 299: astore 17
      // 29b: aload 16
      // 29d: aload 17
      // 29f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2995 ]
      // 2a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27070 ]
      // 2a5: lload 2
      // 2a6: lxor
      // 2a7: invokedynamic w (IJ)I bsm=dev/krypton/5T.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27071 ]
      // 2af: lload 2
      // 2b0: invokedynamic Á (Ljava/lang/Object;IJJ)Lnet/minecraft/class_1799; bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b5: astore 18
      // 2b7: ifnull 30b
      // 2ba: aload 18
      // 2bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27072 ]
      // 2bf: lload 2
      // 2c0: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27073 ]
      // 2c8: lload 2
      // 2c9: invokedynamic y (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ce: if_acmpne 30c
      // 2d1: goto 2d8
      // 2d4: invokestatic dev/krypton/5T.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2d7: athrow
      // 2d8: aload 0
      // 2d9: aload 0
      // 2da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27074 ]
      // 2dd: lload 2
      // 2de: invokedynamic ù (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e3: lload 12
      // 2e5: bipush 1
      // 2e6: anewarray 132
      // 2e9: dup_x2
      // 2ea: dup_x2
      // 2eb: pop
      // 2ec: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2ef: bipush 0
      // 2f0: swap
      // 2f1: aastore
      // 2f2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27075 ]
      // 2f5: lload 2
      // 2f6: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27076 ]
      // 2fe: lload 2
      // 2ff: invokedynamic É (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 304: goto 30b
      // 307: invokestatic dev/krypton/5T.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 30a: athrow
      // 30b: return
      // 30c: aload 0
      // 30d: aload 16
      // 30f: ifnull 341
      // 312: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27077 ]
      // 315: lload 2
      // 316: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31b: ifle 340
      // 31e: goto 325
      // 321: invokestatic dev/krypton/5T.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 324: athrow
      // 325: aload 0
      // 326: dup
      // 327: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27078 ]
      // 32a: lload 2
      // 32b: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 330: bipush 1
      // 331: isub
      // 332: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27079 ]
      // 335: lload 2
      // 336: invokedynamic É (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33b: return
      // 33c: invokestatic dev/krypton/5T.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 33f: athrow
      // 340: aload 0
      // 341: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27080 ]
      // 344: lload 2
      // 345: invokedynamic y (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34a: lload 14
      // 34c: bipush 2
      // 34d: anewarray 132
      // 350: dup_x2
      // 351: dup_x2
      // 352: pop
      // 353: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 356: bipush 1
      // 357: swap
      // 358: aastore
      // 359: dup_x1
      // 35a: swap
      // 35b: bipush 0
      // 35c: swap
      // 35d: aastore
      // 35e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27081 ]
      // 361: lload 2
      // 362: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 367: istore 19
      // 369: aload 16
      // 36b: ifnull 454
      // 36e: iload 19
      // 370: bipush -1
      // 371: if_icmpne 380
      // 374: goto 37b
      // 377: invokestatic dev/krypton/5T.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 37a: athrow
      // 37b: return
      // 37c: invokestatic dev/krypton/5T.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 37f: athrow
      // 380: aload 0
      // 381: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27082 ]
      // 384: lload 2
      // 385: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27083 ]
      // 38d: lload 2
      // 38e: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_636; bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 393: aload 0
      // 394: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27084 ]
      // 397: lload 2
      // 398: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27085 ]
      // 3a0: lload 2
      // 3a1: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27086 ]
      // 3a9: lload 2
      // 3aa: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27087 ]
      // 3b2: lload 2
      // 3b3: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b8: lload 10
      // 3ba: iload 19
      // 3bc: bipush 2
      // 3bd: anewarray 132
      // 3c0: dup_x1
      // 3c1: swap
      // 3c2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3c5: bipush 1
      // 3c6: swap
      // 3c7: aastore
      // 3c8: dup_x2
      // 3c9: dup_x2
      // 3ca: pop
      // 3cb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3ce: bipush 0
      // 3cf: swap
      // 3d0: aastore
      // 3d1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27088 ]
      // 3d4: lload 2
      // 3d5: invokedynamic I (Ljava/lang/Object;JJ)I bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3da: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2996 ]
      // 3dd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27089 ]
      // 3e0: lload 2
      // 3e1: lxor
      // 3e2: invokedynamic w (IJ)I bsm=dev/krypton/5T.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27090 ]
      // 3ea: lload 2
      // 3eb: invokedynamic y (JJ)Lnet/minecraft/class_1713; bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f0: aload 0
      // 3f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27091 ]
      // 3f4: lload 2
      // 3f5: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27092 ]
      // 3fd: lload 2
      // 3fe: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 403: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27093 ]
      // 406: lload 2
      // 407: invokedynamic Á (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40c: aload 0
      // 40d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27094 ]
      // 410: lload 2
      // 411: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 416: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27095 ]
      // 419: lload 2
      // 41a: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27096 ]
      // 422: lload 2
      // 423: invokedynamic Á (Ljava/lang/Object;JJ)V bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 428: aload 0
      // 429: aload 0
      // 42a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27097 ]
      // 42d: lload 2
      // 42e: invokedynamic ù (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 433: lload 12
      // 435: bipush 1
      // 436: anewarray 132
      // 439: dup_x2
      // 43a: dup_x2
      // 43b: pop
      // 43c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 43f: bipush 0
      // 440: swap
      // 441: aastore
      // 442: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27098 ]
      // 445: lload 2
      // 446: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27099 ]
      // 44e: lload 2
      // 44f: invokedynamic É (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 454: return
   }

   public int _/* $VF was: 5*/(Object[] param1) {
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
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic dev/krypton/5T.b J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27100 ]
      // 17: lxor
      // 18: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27101 ]
      // 1b: land
      // 1c: lstore 5
      // 1e: pop2
      // 1f: invokestatic dev/krypton/9J.5 ()[Ldev/krypton/0Z;
      // 22: astore 7
      // 24: aload 0
      // 25: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27102 ]
      // 28: lload 2
      // 29: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: aload 7
      // 30: ifnull 56
      // 33: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27103 ]
      // 36: lload 2
      // 37: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: ifnonnull 4c
      // 3f: goto 46
      // 42: invokestatic dev/krypton/5T.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 45: athrow
      // 46: bipush -1
      // 47: ireturn
      // 48: invokestatic dev/krypton/5T.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4b: athrow
      // 4c: aload 0
      // 4d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27104 ]
      // 50: lload 2
      // 51: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27105 ]
      // 59: lload 2
      // 5a: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27106 ]
      // 62: lload 2
      // 63: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_1661; bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: astore 8
      // 6a: aload 0
      // 6b: lconst_0
      // 6c: lload 5
      // 6e: bipush 2
      // 6f: anewarray 132
      // 72: dup_x2
      // 73: dup_x2
      // 74: pop
      // 75: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 78: bipush 1
      // 79: swap
      // 7a: aastore
      // 7b: dup_x2
      // 7c: dup_x2
      // 7d: pop
      // 7e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 81: bipush 0
      // 82: swap
      // 83: aastore
      // 84: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27107 ]
      // 87: lload 2
      // 88: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: l2i
      // 8e: istore 9
      // 90: bipush 0
      // 91: istore 10
      // 93: iload 10
      // 95: iload 9
      // 97: if_icmpge e4
      // 9a: aload 8
      // 9c: iload 10
      // 9e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27108 ]
      // a1: lload 2
      // a2: invokedynamic Á (Ljava/lang/Object;IJJ)Lnet/minecraft/class_1799; bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7: aload 1
      // a8: bipush 0
      // a9: aaload
      // aa: checkcast net/minecraft/class_1792
      // ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27109 ]
      // b0: lload 2
      // b1: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b6: aload 7
      // b8: lload 2
      // b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27110 ]
      // bc: lcmp
      // bd: ifge c5
      // c0: ifnull ed
      // c3: aload 7
      // c5: ifnull db
      // c8: goto cf
      // cb: invokestatic dev/krypton/5T.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // ce: athrow
      // cf: ifeq dc
      // d2: goto d9
      // d5: invokestatic dev/krypton/5T.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // d8: athrow
      // d9: iload 10
      // db: ireturn
      // dc: iinc 10 1
      // df: aload 7
      // e1: ifnonnull 93
      // e4: lload 2
      // e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27111 ]
      // e8: lcmp
      // e9: ifge df
      // ec: bipush -1
      // ed: ireturn
   }

   static {
      a.b804821ee8d998c32.a.init(5T.class, 153);
      b();
      long var0 = b ^ 57683308073664L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[10];
      int var5 = 0;
      String var6 = "\u008b\u0098\u0015A\u001a¾laê|<Âmõlµµ\u009c®©&Ö³\u001f\u0094å65´Ð\u0097\u0085\u0015W]³P>»}§¡¿ÔÕI£ÔiÏ\u0080×Ië§m\u00ad\"~ã\u0090HBA";
      int var7 = "\u008b\u0098\u0015A\u001a¾laê|<Âmõlµµ\u009c®©&Ö³\u001f\u0094å65´Ð\u0097\u0085\u0015W]³P>»}§¡¿ÔÕI£ÔiÏ\u0080×Ië§m\u00ad\"~ã\u0090HBA".length();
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
                     d = new Integer[10];
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "x=\fK bpUóê\u0090Ù²/¸b";
                  var7 = "x=\fK bpUóê\u0090Ù²/¸b".length();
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
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",27112>()) ^ (int)Constants.ci<"c",2997>();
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
                  Cipher.getInstance((String)Constants.cs<"c",15644>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",15645>()),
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
            throw new RuntimeException((String)Constants.cs<"c",15646>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",2998>()) << 24
            | (var10[5] & (int)Constants.ci<"c",2999>()) << 16
            | (var10[6] & (int)Constants.ci<"c",3000>()) << 8
            | var10[7] & (int)Constants.ci<"c",3001>();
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
            (String)Constants.cs<"c",15647>() + (String)Constants.cs<"c",15648>() + var1 + (String)Constants.cs<"c",15649>() + var2.toString(), var5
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
               case 0 -> 40;
               case 1 -> 45;
               case 2 -> 29;
               case 3 -> 31;
               case 4 -> 37;
               case 5 -> 8;
               case 6 -> 34;
               case 7 -> 55;
               case 8 -> 49;
               case 9 -> 43;
               case 10 -> 56;
               case 11 -> 21;
               case 12 -> 7;
               case 13 -> 0;
               case 14 -> 63;
               case 15 -> 57;
               case 16 -> 36;
               case 17 -> 38;
               case 18 -> 59;
               case 19 -> 3;
               case 20 -> 1;
               case 21 -> 6;
               case 22 -> 24;
               case 23 -> 54;
               case 24 -> 11;
               case 25 -> 22;
               case 26 -> 25;
               case 27 -> 9;
               case 28 -> 42;
               case 29 -> 33;
               case 30 -> 53;
               case 31 -> 5;
               case 32 -> 17;
               case 33 -> 15;
               case 34 -> 52;
               case 35 -> 20;
               case 36 -> 14;
               case 37 -> 35;
               case 38 -> 61;
               case 39 -> 32;
               case 40 -> 4;
               case 41 -> 41;
               case 42 -> 12;
               case 43 -> 51;
               case 44 -> 27;
               case 45 -> 62;
               case 46 -> 23;
               case 47 -> 46;
               case 48 -> 10;
               case 49 -> 16;
               case 50 -> 2;
               case 51 -> 13;
               case 52 -> 47;
               case 53 -> 18;
               case 54 -> 19;
               case 55 -> 58;
               case 56 -> 26;
               case 57 -> 39;
               case 58 -> 28;
               case 59 -> 30;
               case 60 -> 48;
               case 61 -> 44;
               case 62 -> 50;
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

            j[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      Object[] var10000 = i;
      i[0] = (String)Constants.cs<"c",15650>();
      var10000[1] = (String)Constants.cs<"c",15651>();
      var10000[2] = boolean.class;
      j[2] = (String)Constants.cs<"c",15652>();
      var10000[3] = (String)Constants.cs<"c",15653>();
      var10000[4] = (String)Constants.cs<"c",15654>();
      var10000[5] = (String)Constants.cs<"c",15655>();
      var10000[6] = (String)Constants.cs<"c",15656>();
      var10000[7] = (String)Constants.cs<"c",15657>();
      var10000[8] = (String)Constants.cs<"c",15658>();
      var10000[9] = int.class;
      j[9] = (String)Constants.cs<"c",15659>();
      var10000[10] = (String)Constants.cs<"c",15660>();
      var10000[11] = (String)Constants.cs<"c",15661>();
      var10000[12] = (String)Constants.cs<"c",15662>();
      var10000[13] = (String)Constants.cs<"c",15663>();
      var10000[14] = void.class;
      j[14] = (String)Constants.cs<"c",15664>();
      var10000[15] = (String)Constants.cs<"c",15665>();
      var10000[16] = (String)Constants.cs<"c",15666>();
      var10000[17] = (String)Constants.cs<"c",15667>();
      var10000[18] = (String)Constants.cs<"c",15668>();
      var10000[19] = (String)Constants.cs<"c",15669>();
      var10000[20] = (String)Constants.cs<"c",15670>();
      var10000[21] = (String)Constants.cs<"c",15671>();
      var10000[22] = (String)Constants.cs<"c",15672>();
      var10000[23] = (String)Constants.cs<"c",15673>();
      var10000[24] = (String)Constants.cs<"c",15674>();
      var10000[25] = (String)Constants.cs<"c",15675>();
      var10000[26] = (String)Constants.cs<"c",15676>();
      var10000[27] = (String)Constants.cs<"c",15677>();
      var10000[28] = (String)Constants.cs<"c",15678>();
      var10000[29] = (String)Constants.cs<"c",15679>();
      var10000[30] = (String)Constants.cs<"c",15680>();
      var10000[31] = (String)Constants.cs<"c",15681>();
      var10000[32] = long.class;
      j[32] = (String)Constants.cs<"c",15682>();
      var10000[33] = (String)Constants.cs<"c",15683>();
      var10000[34] = (String)Constants.cs<"c",15684>();
      var10000[35] = (String)Constants.cs<"c",15685>();
      var10000[36] = (String)Constants.cs<"c",15686>();
      var10000[37] = (String)Constants.cs<"c",15687>();
      var10000[38] = (String)Constants.cs<"c",15688>();
      var10000[39] = (String)Constants.cs<"c",15689>();
      var10000[40] = (String)Constants.cs<"c",15690>();
      var10000[41] = (String)Constants.cs<"c",15691>();
      var10000[42] = (String)Constants.cs<"c",15692>();
      var10000[43] = (String)Constants.cs<"c",15693>();
      var10000[44] = (String)Constants.cs<"c",15694>();
      var10000[45] = (String)Constants.cs<"c",15695>();
      var10000[46] = (String)Constants.cs<"c",15696>();
      var10000[47] = (String)Constants.cs<"c",15697>();
      var10000[48] = (String)Constants.cs<"c",15698>();
      var10000[49] = (String)Constants.cs<"c",15699>();
      var10000[50] = (String)Constants.cs<"c",15700>();
      var10000[51] = (String)Constants.cs<"c",15701>();
      var10000[52] = (String)Constants.cs<"c",15702>();
      var10000[53] = (String)Constants.cs<"c",15703>();
      var10000[54] = (String)Constants.cs<"c",15704>();
      var10000[55] = (String)Constants.cs<"c",15705>();
      var10000[56] = (String)Constants.cs<"c",15706>();
      var10000[57] = (String)Constants.cs<"c",15707>();
      var10000[58] = (String)Constants.cs<"c",15708>();
      var10000[59] = (String)Constants.cs<"c",15709>();
      var10000[60] = (String)Constants.cs<"c",15710>();
      var10000[61] = (String)Constants.cs<"c",15711>();
      var10000[62] = (String)Constants.cs<"c",15712>();
      var10000[63] = (String)Constants.cs<"c",15713>();
      var10000[64] = (String)Constants.cs<"c",15714>();
      var10000[65] = (String)Constants.cs<"c",15715>();
      var10000[66] = (String)Constants.cs<"c",15716>();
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

            if (var12.getName().equals((String)Constants.cs<"c",15717>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",15718>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",27113>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",15719>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",27114>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",15720>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",15721>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",15722>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",27115>(), 0L);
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
         if (var8 != 249 && var8 != 201 && var8 != 'y' && var8 != 242) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 193) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'I') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 249) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 201) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'y') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",15723>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",15724>()))
            .append((String)Constants.cs<"c",15725>())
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
            (String)Constants.cs<"c",15726>() + (String)Constants.cs<"c",15727>() + var1 + (String)Constants.cs<"c",15728>() + var2.toString(), var5
         );
      }
   }
}
