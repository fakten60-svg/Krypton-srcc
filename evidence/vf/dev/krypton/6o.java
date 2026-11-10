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

public class 6o extends 5u {
   private 4j 0;
   private 4X 8;
   private boolean 9;
   private int 85;
   private int 6;
   private static final long b = dev.krypton.d.a(8272068874926859649L, -4922207393443269277L, MethodHandles.lookup().lookupClass()).a(32437343344384L);
   private static final long[] c;
   private static final Integer[] d;
   private static final Map e = new HashMap(13);
   private static final Object[] i = new Object[83];
   private static final String[] j = new String[83];

   public _o/* $VF was: 6o*/(long var1) {
      var1 = b ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",41191>()) & (long)Constants.cl<"c",41192>();
      super(var3);
   }

   @Override
   public native void _/* $VF was: 0*/(Object[] var1);

   public static double _/* $VF was: 7*/(Object[] param0) {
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
      // 002: bipush 3
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast net/minecraft/class_2680
      // 011: astore 4
      // 013: dup
      // 014: bipush 0
      // 015: aaload
      // 016: checkcast net/minecraft/class_1799
      // 019: astore 1
      // 01a: pop
      // 01b: getstatic dev/krypton/6o.b J
      // 01e: lload 2
      // 01f: lxor
      // 020: lstore 2
      // 021: lload 2
      // 022: dup2
      // 023: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41193 ]
      // 026: lxor
      // 027: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41194 ]
      // 02a: land
      // 02b: lstore 6
      // 02d: pop2
      // 02e: invokestatic dev/krypton/1.6 ()[Ldev/krypton/0Z;
      // 031: astore 8
      // 033: aload 0
      // 034: bipush 2
      // 035: aaload
      // 036: checkcast java/util/function/Predicate
      // 039: aload 1
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41195 ]
      // 03d: lload 2
      // 03e: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: aload 8
      // 045: ifnull 08b
      // 048: ifeq 08e
      // 04b: goto 052
      // 04e: invokestatic dev/krypton/6o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 051: athrow
      // 052: aload 1
      // 053: lload 2
      // 054: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41196 ]
      // 057: lcmp
      // 058: ifgt 097
      // 05b: aload 8
      // 05d: ifnull 097
      // 060: goto 067
      // 063: invokestatic dev/krypton/6o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 066: athrow
      // 067: lload 6
      // 069: bipush 2
      // 06a: anewarray 94
      // 06d: dup_x2
      // 06e: dup_x2
      // 06f: pop
      // 070: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 073: bipush 1
      // 074: swap
      // 075: aastore
      // 076: dup_x1
      // 077: swap
      // 078: bipush 0
      // 079: swap
      // 07a: aastore
      // 07b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41197 ]
      // 07e: lload 2
      // 07f: invokedynamic T (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: goto 08b
      // 087: invokestatic dev/krypton/6o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 08a: athrow
      // 08b: ifne 096
      // 08e: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2390 ]
      // 091: dreturn
      // 092: invokestatic dev/krypton/6o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 095: athrow
      // 096: aload 1
      // 097: aload 8
      // 099: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41198 ]
      // 09c: lload 2
      // 09d: lcmp
      // 09e: ifle 0c3
      // 0a1: ifnull 0c1
      // 0a4: aload 4
      // 0a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41199 ]
      // 0a9: lload 2
      // 0aa: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: ifne 1a0
      // 0b2: goto 0b9
      // 0b5: invokestatic dev/krypton/6o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b8: athrow
      // 0b9: aload 1
      // 0ba: goto 0c1
      // 0bd: invokestatic dev/krypton/6o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c0: athrow
      // 0c1: aload 8
      // 0c3: ifnull 13b
      // 0c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41200 ]
      // 0c9: lload 2
      // 0ca: invokedynamic o (JJ)Lnet/minecraft/class_6862; bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41201 ]
      // 0d2: lload 2
      // 0d3: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: ifeq 13a
      // 0db: goto 0e2
      // 0de: invokestatic dev/krypton/6o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0e1: athrow
      // 0e2: aload 4
      // 0e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41202 ]
      // 0e7: lload 2
      // 0e8: invokedynamic Û (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: lload 2
      // 0ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41203 ]
      // 0f1: lcmp
      // 0f2: ifgt 120
      // 0f5: aload 8
      // 0f7: ifnull 120
      // 0fa: goto 101
      // 0fd: invokestatic dev/krypton/6o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 100: athrow
      // 101: instanceof net/minecraft/class_2211
      // 104: ifne 1a0
      // 107: goto 10e
      // 10a: invokestatic dev/krypton/6o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 10d: athrow
      // 10e: aload 4
      // 110: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41204 ]
      // 113: lload 2
      // 114: invokedynamic Û (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: goto 120
      // 11c: invokestatic dev/krypton/6o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 11f: athrow
      // 120: instanceof net/minecraft/class_2202
      // 123: lload 2
      // 124: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41205 ]
      // 127: lcmp
      // 128: ifgt 147
      // 12b: aload 8
      // 12d: ifnull 147
      // 130: ifne 1a0
      // 133: goto 13a
      // 136: invokestatic dev/krypton/6o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 139: athrow
      // 13a: aload 1
      // 13b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41206 ]
      // 13e: lload 2
      // 13f: invokedynamic Û (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: instanceof net/minecraft/class_1820
      // 147: aload 8
      // 149: ifnull 195
      // 14c: ifeq 17a
      // 14f: goto 156
      // 152: invokestatic dev/krypton/6o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 155: athrow
      // 156: aload 4
      // 158: aload 8
      // 15a: ifnull 183
      // 15d: goto 164
      // 160: invokestatic dev/krypton/6o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 163: athrow
      // 164: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41207 ]
      // 167: lload 2
      // 168: invokedynamic Û (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: instanceof net/minecraft/class_2397
      // 170: ifne 1a0
      // 173: goto 17a
      // 176: invokestatic dev/krypton/6o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 179: athrow
      // 17a: aload 4
      // 17c: goto 183
      // 17f: invokestatic dev/krypton/6o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 182: athrow
      // 183: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41208 ]
      // 186: lload 2
      // 187: invokedynamic o (JJ)Lnet/minecraft/class_6862; bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41209 ]
      // 18f: lload 2
      // 190: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195: ifne 1a0
      // 198: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2391 ]
      // 19b: dreturn
      // 19c: invokestatic dev/krypton/6o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 19f: athrow
      // 1a0: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2392 ]
      // 1a3: dstore 9
      // 1a5: dload 9
      // 1a7: aload 1
      // 1a8: aload 4
      // 1aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41210 ]
      // 1ad: lload 2
      // 1ae: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b3: ldc c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 764 ]
      // 1b5: fmul
      // 1b6: f2d
      // 1b7: dadd
      // 1b8: dstore 9
      // 1ba: dload 9
      // 1bc: dreturn
   }

   public static boolean _/* $VF was: 8*/(Object[] param0) {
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
      // 13: getstatic dev/krypton/6o.b J
      // 16: lload 1
      // 17: lxor
      // 18: lstore 1
      // 19: invokestatic dev/krypton/1.6 ()[Ldev/krypton/0Z;
      // 1c: astore 4
      // 1e: aload 3
      // 1f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41211 ]
      // 22: lload 1
      // 23: invokedynamic o (JJ)Lnet/minecraft/class_6862; bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41212 ]
      // 2b: lload 1
      // 2c: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: aload 4
      // 33: ifnull df
      // 36: ifne de
      // 39: goto 40
      // 3c: invokestatic dev/krypton/6o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3f: athrow
      // 40: aload 3
      // 41: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41213 ]
      // 44: lload 1
      // 45: invokedynamic o (JJ)Lnet/minecraft/class_6862; bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41214 ]
      // 4d: lload 1
      // 4e: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: aload 4
      // 55: ifnull df
      // 58: goto 5f
      // 5b: invokestatic dev/krypton/6o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5e: athrow
      // 5f: ifne de
      // 62: goto 69
      // 65: invokestatic dev/krypton/6o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 68: athrow
      // 69: aload 3
      // 6a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41215 ]
      // 6d: lload 1
      // 6e: invokedynamic o (JJ)Lnet/minecraft/class_6862; bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41216 ]
      // 76: lload 1
      // 77: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: aload 4
      // 7e: ifnull df
      // 81: goto 88
      // 84: invokestatic dev/krypton/6o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 87: athrow
      // 88: ifne de
      // 8b: goto 92
      // 8e: invokestatic dev/krypton/6o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 91: athrow
      // 92: aload 3
      // 93: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41217 ]
      // 96: lload 1
      // 97: invokedynamic o (JJ)Lnet/minecraft/class_6862; bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41218 ]
      // 9f: lload 1
      // a0: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a5: aload 4
      // a7: ifnull df
      // aa: goto b1
      // ad: invokestatic dev/krypton/6o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // b0: athrow
      // b1: ifne de
      // b4: goto bb
      // b7: invokestatic dev/krypton/6o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // ba: athrow
      // bb: aload 3
      // bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41219 ]
      // bf: lload 1
      // c0: invokedynamic Û (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c5: instanceof net/minecraft/class_1820
      // c8: aload 4
      // ca: ifnull df
      // cd: goto d4
      // d0: invokestatic dev/krypton/6o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // d3: athrow
      // d4: ifeq e2
      // d7: goto de
      // da: invokestatic dev/krypton/6o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // dd: athrow
      // de: bipush 1
      // df: goto e3
      // e2: bipush 0
      // e3: ireturn
   }

   @3T
   public void _/* $VF was: 8*/(4a param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/6o.b J
      // 03: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41220 ]
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41221 ]
      // 0d: lxor
      // 0e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41222 ]
      // 11: land
      // 12: lstore 4
      // 14: pop2
      // 15: invokestatic dev/krypton/1.6 ()[Ldev/krypton/0Z;
      // 18: astore 6
      // 1a: aload 0
      // 1b: aload 6
      // 1d: ifnull ca
      // 20: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41223 ]
      // 23: lload 2
      // 24: invokedynamic ¥ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: ifgt c2
      // 2c: goto 33
      // 2f: invokestatic dev/krypton/6o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 32: athrow
      // 33: aload 0
      // 34: aload 6
      // 36: ifnull ca
      // 39: goto 40
      // 3c: invokestatic dev/krypton/6o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3f: athrow
      // 40: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41224 ]
      // 43: lload 2
      // 44: invokedynamic ¥ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: ifeq c2
      // 4c: goto 53
      // 4f: invokestatic dev/krypton/6o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 52: athrow
      // 53: aload 0
      // 54: aload 6
      // 56: ifnull ca
      // 59: goto 60
      // 5c: invokestatic dev/krypton/6o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5f: athrow
      // 60: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41225 ]
      // 63: lload 2
      // 64: invokedynamic ¥ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: bipush -1
      // 6a: if_icmpeq c2
      // 6d: goto 74
      // 70: invokestatic dev/krypton/6o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 73: athrow
      // 74: aload 0
      // 75: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41226 ]
      // 78: lload 2
      // 79: invokedynamic ¥ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: lload 4
      // 80: dup2_x1
      // 81: pop2
      // 82: bipush 2
      // 83: anewarray 94
      // 86: dup_x1
      // 87: swap
      // 88: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 8b: bipush 1
      // 8c: swap
      // 8d: aastore
      // 8e: dup_x2
      // 8f: dup_x2
      // 90: pop
      // 91: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 94: bipush 0
      // 95: swap
      // 96: aastore
      // 97: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41227 ]
      // 9a: lload 2
      // 9b: invokedynamic T (Ljava/lang/Object;JJ)V bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a0: aload 6
      // a2: aload 0
      // a3: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4965 ]
      // a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41228 ]
      // a8: lload 2
      // a9: lxor
      // aa: invokedynamic w (IJ)I bsm=dev/krypton/6o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41229 ]
      // b2: lload 2
      // b3: invokedynamic I (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b8: ifnonnull df
      // bb: goto c2
      // be: invokestatic dev/krypton/6o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // c1: athrow
      // c2: aload 0
      // c3: goto ca
      // c6: invokestatic dev/krypton/6o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // c9: athrow
      // ca: dup
      // cb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41230 ]
      // ce: lload 2
      // cf: invokedynamic ¥ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d4: bipush 1
      // d5: isub
      // d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41231 ]
      // d9: lload 2
      // da: invokedynamic I (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // df: return
   }

   @3T
   public void _/* $VF was: 2*/(2q param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/6o.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41232 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41233 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41234 ]
      // 011: land
      // 012: lstore 4
      // 014: dup2
      // 015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41235 ]
      // 018: lxor
      // 019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41236 ]
      // 01c: land
      // 01d: lstore 6
      // 01f: dup2
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41237 ]
      // 023: lxor
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41238 ]
      // 027: land
      // 028: dup2
      // 029: bipush 32
      // 02b: lushr
      // 02c: l2i
      // 02d: istore 8
      // 02f: dup2
      // 030: bipush 32
      // 032: lshl
      // 033: bipush 40
      // 035: lushr
      // 036: l2i
      // 037: istore 9
      // 039: dup2
      // 03a: bipush 56
      // 03c: lshl
      // 03d: bipush 56
      // 03f: lushr
      // 040: l2i
      // 041: istore 10
      // 043: pop2
      // 044: dup2
      // 045: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41239 ]
      // 048: lxor
      // 049: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41240 ]
      // 04c: land
      // 04d: lstore 11
      // 04f: dup2
      // 050: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41241 ]
      // 053: lxor
      // 054: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41242 ]
      // 057: land
      // 058: lstore 13
      // 05a: pop2
      // 05b: aload 0
      // 05c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41243 ]
      // 05f: lload 2
      // 060: invokedynamic ¥ (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41244 ]
      // 068: lload 2
      // 069: invokedynamic ¥ (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: aload 1
      // 06f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41245 ]
      // 072: lload 2
      // 073: invokedynamic ¥ (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41246 ]
      // 07b: lload 2
      // 07c: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: astore 16
      // 083: invokestatic dev/krypton/1.6 ()[Ldev/krypton/0Z;
      // 086: aload 0
      // 087: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41247 ]
      // 08a: lload 2
      // 08b: invokedynamic ¥ (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41248 ]
      // 093: lload 2
      // 094: invokedynamic ¥ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41249 ]
      // 09c: lload 2
      // 09d: invokedynamic Û (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: astore 17
      // 0a4: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2393 ]
      // 0a7: dstore 18
      // 0a9: astore 15
      // 0ab: aload 0
      // 0ac: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4966 ]
      // 0af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41250 ]
      // 0b2: lload 2
      // 0b3: lxor
      // 0b4: invokedynamic w (IJ)I bsm=dev/krypton/6o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41251 ]
      // 0bc: lload 2
      // 0bd: invokedynamic I (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: bipush 0
      // 0c3: istore 20
      // 0c5: iload 20
      // 0c7: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4967 ]
      // 0ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41252 ]
      // 0cd: lload 2
      // 0ce: lxor
      // 0cf: invokedynamic w (IJ)I bsm=dev/krypton/6o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: if_icmpge 195
      // 0d7: aload 0
      // 0d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41253 ]
      // 0db: lload 2
      // 0dc: invokedynamic ¥ (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41254 ]
      // 0e4: lload 2
      // 0e5: invokedynamic ¥ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41255 ]
      // 0ed: lload 2
      // 0ee: invokedynamic Û (Ljava/lang/Object;JJ)Lnet/minecraft/class_1661; bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: iload 20
      // 0f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41256 ]
      // 0f8: lload 2
      // 0f9: invokedynamic Û (Ljava/lang/Object;IJJ)Lnet/minecraft/class_1799; bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: astore 21
      // 100: aload 15
      // 102: aload 21
      // 104: aload 16
      // 106: aload 0
      // 107: iload 8
      // 109: iload 9
      // 10b: iload 10
      // 10d: i2b
      // 10e: invokedynamic test (Ldev/krypton/6o;IIB)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, dev/krypton/6o.6 (IIBLnet/minecraft/class_1799;)Z, (Lnet/minecraft/class_1799;)Z ]
      // 113: lload 11
      // 115: bipush 4
      // 116: anewarray 94
      // 119: dup_x2
      // 11a: dup_x2
      // 11b: pop
      // 11c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 11f: bipush 3
      // 120: swap
      // 121: aastore
      // 122: dup_x1
      // 123: swap
      // 124: bipush 2
      // 125: swap
      // 126: aastore
      // 127: dup_x1
      // 128: swap
      // 129: bipush 1
      // 12a: swap
      // 12b: aastore
      // 12c: dup_x1
      // 12d: swap
      // 12e: bipush 0
      // 12f: swap
      // 130: aastore
      // 131: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41257 ]
      // 134: lload 2
      // 135: invokedynamic T (Ljava/lang/Object;JJ)D bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: dstore 22
      // 13c: ifnull 200
      // 13f: dload 22
      // 141: aload 15
      // 143: ifnull 164
      // 146: goto 14d
      // 149: invokestatic dev/krypton/6o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 14c: athrow
      // 14d: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2394 ]
      // 150: dcmpg
      // 151: ifge 162
      // 154: goto 15b
      // 157: invokestatic dev/krypton/6o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 15a: athrow
      // 15b: goto 18d
      // 15e: invokestatic dev/krypton/6o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 161: athrow
      // 162: dload 22
      // 164: aload 15
      // 166: ifnull 17f
      // 169: dload 18
      // 16b: dcmpl
      // 16c: ifle 18d
      // 16f: goto 176
      // 172: invokestatic dev/krypton/6o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 175: athrow
      // 176: dload 22
      // 178: goto 17f
      // 17b: invokestatic dev/krypton/6o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 17e: athrow
      // 17f: dstore 18
      // 181: aload 0
      // 182: iload 20
      // 184: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41258 ]
      // 187: lload 2
      // 188: invokedynamic I (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18d: iinc 20 1
      // 190: aload 15
      // 192: ifnonnull 0c5
      // 195: aload 0
      // 196: aload 15
      // 198: ifnull 201
      // 19b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41259 ]
      // 19e: lload 2
      // 19f: invokedynamic ¥ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a4: bipush -1
      // 1a5: if_icmpeq 200
      // 1a8: goto 1af
      // 1ab: invokestatic dev/krypton/6o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1ae: athrow
      // 1af: dload 18
      // 1b1: aload 17
      // 1b3: aload 16
      // 1b5: aload 0
      // 1b6: iload 8
      // 1b8: iload 9
      // 1ba: iload 10
      // 1bc: i2b
      // 1bd: invokedynamic test (Ldev/krypton/6o;IIB)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, dev/krypton/6o.6 (IIBLnet/minecraft/class_1799;)Z, (Lnet/minecraft/class_1799;)Z ]
      // 1c2: lload 11
      // 1c4: bipush 4
      // 1c5: anewarray 94
      // 1c8: dup_x2
      // 1c9: dup_x2
      // 1ca: pop
      // 1cb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1ce: bipush 3
      // 1cf: swap
      // 1d0: aastore
      // 1d1: dup_x1
      // 1d2: swap
      // 1d3: bipush 2
      // 1d4: swap
      // 1d5: aastore
      // 1d6: dup_x1
      // 1d7: swap
      // 1d8: bipush 1
      // 1d9: swap
      // 1da: aastore
      // 1db: dup_x1
      // 1dc: swap
      // 1dd: bipush 0
      // 1de: swap
      // 1df: aastore
      // 1e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41260 ]
      // 1e3: lload 2
      // 1e4: invokedynamic T (Ljava/lang/Object;JJ)D bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e9: dcmpl
      // 1ea: aload 15
      // 1ec: ifnull 275
      // 1ef: goto 1f6
      // 1f2: invokestatic dev/krypton/6o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1f5: athrow
      // 1f6: ifgt 264
      // 1f9: goto 200
      // 1fc: invokestatic dev/krypton/6o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1ff: athrow
      // 200: aload 0
      // 201: aload 15
      // 203: ifnull 26c
      // 206: lload 6
      // 208: aload 17
      // 20a: bipush 2
      // 20b: anewarray 94
      // 20e: dup_x1
      // 20f: swap
      // 210: bipush 1
      // 211: swap
      // 212: aastore
      // 213: dup_x2
      // 214: dup_x2
      // 215: pop
      // 216: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 219: bipush 0
      // 21a: swap
      // 21b: aastore
      // 21c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41261 ]
      // 21f: lload 2
      // 220: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 225: ifne 264
      // 228: goto 22f
      // 22b: invokestatic dev/krypton/6o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 22e: athrow
      // 22f: aload 17
      // 231: aload 15
      // 233: ifnull 2b3
      // 236: goto 23d
      // 239: invokestatic dev/krypton/6o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 23c: athrow
      // 23d: lload 13
      // 23f: bipush 2
      // 240: anewarray 94
      // 243: dup_x2
      // 244: dup_x2
      // 245: pop
      // 246: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 249: bipush 1
      // 24a: swap
      // 24b: aastore
      // 24c: dup_x1
      // 24d: swap
      // 24e: bipush 0
      // 24f: swap
      // 250: aastore
      // 251: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41262 ]
      // 254: lload 2
      // 255: invokedynamic T (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25a: ifne 297
      // 25d: goto 264
      // 260: invokestatic dev/krypton/6o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 263: athrow
      // 264: aload 0
      // 265: goto 26c
      // 268: invokestatic dev/krypton/6o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 26b: athrow
      // 26c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41263 ]
      // 26f: lload 2
      // 270: invokedynamic ¥ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 275: lload 4
      // 277: dup2_x1
      // 278: pop2
      // 279: bipush 2
      // 27a: anewarray 94
      // 27d: dup_x1
      // 27e: swap
      // 27f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 282: bipush 1
      // 283: swap
      // 284: aastore
      // 285: dup_x2
      // 286: dup_x2
      // 287: pop
      // 288: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 28b: bipush 0
      // 28c: swap
      // 28d: aastore
      // 28e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41264 ]
      // 291: lload 2
      // 292: invokedynamic T (Ljava/lang/Object;JJ)V bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 297: aload 0
      // 298: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41265 ]
      // 29b: lload 2
      // 29c: invokedynamic ¥ (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41266 ]
      // 2a4: lload 2
      // 2a5: invokedynamic ¥ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41267 ]
      // 2ad: lload 2
      // 2ae: invokedynamic Û (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b3: aload 15
      // 2b5: ifnull 2e6
      // 2b8: astore 17
      // 2ba: aload 0
      // 2bb: lload 6
      // 2bd: aload 17
      // 2bf: bipush 2
      // 2c0: anewarray 94
      // 2c3: dup_x1
      // 2c4: swap
      // 2c5: bipush 1
      // 2c6: swap
      // 2c7: aastore
      // 2c8: dup_x2
      // 2c9: dup_x2
      // 2ca: pop
      // 2cb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2ce: bipush 0
      // 2cf: swap
      // 2d0: aastore
      // 2d1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41268 ]
      // 2d4: lload 2
      // 2d5: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2da: ifeq 33d
      // 2dd: aload 17
      // 2df: goto 2e6
      // 2e2: invokestatic dev/krypton/6o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2e5: athrow
      // 2e6: lload 13
      // 2e8: bipush 2
      // 2e9: anewarray 94
      // 2ec: dup_x2
      // 2ed: dup_x2
      // 2ee: pop
      // 2ef: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2f2: bipush 1
      // 2f3: swap
      // 2f4: aastore
      // 2f5: dup_x1
      // 2f6: swap
      // 2f7: bipush 0
      // 2f8: swap
      // 2f9: aastore
      // 2fa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41269 ]
      // 2fd: lload 2
      // 2fe: invokedynamic T (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 303: ifeq 33d
      // 306: aload 0
      // 307: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41270 ]
      // 30a: lload 2
      // 30b: invokedynamic ¥ (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 310: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41271 ]
      // 313: lload 2
      // 314: invokedynamic ¥ (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 319: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41272 ]
      // 31c: lload 2
      // 31d: invokedynamic ¥ (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 322: bipush 0
      // 323: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41273 ]
      // 326: lload 2
      // 327: invokedynamic Û (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32c: aload 1
      // 32d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41274 ]
      // 330: lload 2
      // 331: invokedynamic Û (Ljava/lang/Object;JJ)V bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 336: goto 33d
      // 339: invokestatic dev/krypton/6o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 33c: athrow
      // 33d: return
   }

   private boolean _/* $VF was: 9*/(Object[] param1) {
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
      // 04: checkcast net/minecraft/class_1799
      // 07: astore 2
      // 08: dup
      // 09: bipush 0
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 3
      // 12: pop
      // 13: getstatic dev/krypton/6o.b J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: lload 3
      // 1a: dup2
      // 1b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41275 ]
      // 1e: lxor
      // 1f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41276 ]
      // 22: land
      // 23: lstore 5
      // 25: dup2
      // 26: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41277 ]
      // 29: lxor
      // 2a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41278 ]
      // 2d: land
      // 2e: lstore 7
      // 30: pop2
      // 31: invokestatic dev/krypton/1.6 ()[Ldev/krypton/0Z;
      // 34: astore 9
      // 36: aload 0
      // 37: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41279 ]
      // 3a: lload 3
      // 3b: invokedynamic ¥ (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: lload 5
      // 42: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41280 ]
      // 45: lload 3
      // 46: invokedynamic Û (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: aload 9
      // 4d: ifnull 82
      // 50: ifeq cb
      // 53: goto 5a
      // 56: invokestatic dev/krypton/6o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 59: athrow
      // 5a: aload 2
      // 5b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41281 ]
      // 5e: lload 3
      // 5f: invokedynamic Û (Ljava/lang/Object;JJ)I bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: aload 9
      // 66: ifnull c8
      // 69: goto 70
      // 6c: invokestatic dev/krypton/6o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6f: athrow
      // 70: aload 2
      // 71: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41282 ]
      // 74: lload 3
      // 75: invokedynamic Û (Ljava/lang/Object;JJ)I bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: isub
      // 7b: goto 82
      // 7e: invokestatic dev/krypton/6o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 81: athrow
      // 82: aload 2
      // 83: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41283 ]
      // 86: lload 3
      // 87: invokedynamic Û (Ljava/lang/Object;JJ)I bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: aload 0
      // 8d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41284 ]
      // 90: lload 3
      // 91: invokedynamic ¥ (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96: lload 7
      // 98: bipush 1
      // 99: anewarray 94
      // 9c: dup_x2
      // 9d: dup_x2
      // 9e: pop
      // 9f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a2: bipush 0
      // a3: swap
      // a4: aastore
      // a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41285 ]
      // a8: lload 3
      // a9: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/6o.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ae: imul
      // af: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4968 ]
      // b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41286 ]
      // b5: lload 3
      // b6: lxor
      // b7: invokedynamic w (IJ)I bsm=dev/krypton/6o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bc: idiv
      // bd: if_icmpge cb
      // c0: bipush 1
      // c1: goto c8
      // c4: invokestatic dev/krypton/6o.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // c7: athrow
      // c8: goto cc
      // cb: bipush 0
      // cc: ireturn
   }

   private boolean _/* $VF was: 6*/(int var1, int var2, byte var3, class_1799 var4) {
      long var5 = ((long)var1 << 32 | (long)var2 << 40 >>> 32 | (long)var3 << 56 >>> 56) ^ b;
      long var7 = (var5 ^ (long)Constants.cl<"c",41287>()) & (long)Constants.cl<"c",41288>();
      0Z[] var9 = dev.krypton.1.6();

      try {
         boolean var10000 = c<"Û">(this, new Object[]{var7, var4}, (long)Constants.cl<"c",41289>(), var5);
         if (var9 == null) {
            return var10000;
         }

         if (!var10000) {
            return true;
         }
      } catch (2Q var10) {
         throw a(var10);
      }

      return false;
   }

   static {
      a.b804821ee8d998c32.a.init(6o.class, 201);
      b();
      long var0 = b ^ 88669884225315L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[7];
      int var5 = 0;
      String var6 = "üb:ÔSÎ\u0091Ë¹5p?\u0083cJ*ã»å¢\u009a·@\\ª«¸Å\\U¾÷B-Êbój\u009a(";
      int var7 = "üb:ÔSÎ\u0091Ë¹5p?\u0083cJ*ã»å¢\u009a·@\\ª«¸Å\\U¾÷B-Êbój\u009a(".length();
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
                     d = new Integer[7];
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "\u001cv\u0081l¿1ÖÚíXd°ívÆ(";
                  var7 = "\u001cv\u0081l¿1ÖÚíXd°ívÆ(".length();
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
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",41290>()) ^ (int)Constants.ci<"c",4969>();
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
                  Cipher.getInstance((String)Constants.cs<"c",24657>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",24658>()),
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
            throw new RuntimeException((String)Constants.cs<"c",24659>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",4970>()) << 24
            | (var10[5] & (int)Constants.ci<"c",4971>()) << 16
            | (var10[6] & (int)Constants.ci<"c",4972>()) << 8
            | var10[7] & (int)Constants.ci<"c",4973>();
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
            (String)Constants.cs<"c",24660>() + (String)Constants.cs<"c",24661>() + var1 + (String)Constants.cs<"c",24662>() + var2.toString(), var5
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
               case 0 -> 25;
               case 1 -> 41;
               case 2 -> 16;
               case 3 -> 0;
               case 4 -> 8;
               case 5 -> 50;
               case 6 -> 21;
               case 7 -> 33;
               case 8 -> 4;
               case 9 -> 63;
               case 10 -> 13;
               case 11 -> 12;
               case 12 -> 18;
               case 13 -> 38;
               case 14 -> 9;
               case 15 -> 35;
               case 16 -> 60;
               case 17 -> 15;
               case 18 -> 5;
               case 19 -> 14;
               case 20 -> 1;
               case 21 -> 11;
               case 22 -> 28;
               case 23 -> 26;
               case 24 -> 58;
               case 25 -> 6;
               case 26 -> 59;
               case 27 -> 62;
               case 28 -> 49;
               case 29 -> 34;
               case 30 -> 19;
               case 31 -> 48;
               case 32 -> 32;
               case 33 -> 37;
               case 34 -> 57;
               case 35 -> 39;
               case 36 -> 20;
               case 37 -> 56;
               case 38 -> 22;
               case 39 -> 45;
               case 40 -> 51;
               case 41 -> 17;
               case 42 -> 43;
               case 43 -> 31;
               case 44 -> 10;
               case 45 -> 53;
               case 46 -> 23;
               case 47 -> 7;
               case 48 -> 30;
               case 49 -> 40;
               case 50 -> 36;
               case 51 -> 61;
               case 52 -> 44;
               case 53 -> 47;
               case 54 -> 24;
               case 55 -> 46;
               case 56 -> 52;
               case 57 -> 55;
               case 58 -> 54;
               case 59 -> 27;
               case 60 -> 3;
               case 61 -> 2;
               case 62 -> 29;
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
      i[0] = (String)Constants.cs<"c",24663>();
      var10000[1] = (String)Constants.cs<"c",24664>();
      var10000[2] = boolean.class;
      j[2] = (String)Constants.cs<"c",24665>();
      var10000[3] = (String)Constants.cs<"c",24666>();
      var10000[4] = (String)Constants.cs<"c",24667>();
      var10000[5] = (String)Constants.cs<"c",24668>();
      var10000[6] = (String)Constants.cs<"c",24669>();
      var10000[7] = float.class;
      j[7] = (String)Constants.cs<"c",24670>();
      var10000[8] = (String)Constants.cs<"c",24671>();
      var10000[9] = (String)Constants.cs<"c",24672>();
      var10000[10] = (String)Constants.cs<"c",24673>();
      var10000[11] = (String)Constants.cs<"c",24674>();
      var10000[12] = (String)Constants.cs<"c",24675>();
      var10000[13] = (String)Constants.cs<"c",24676>();
      var10000[14] = int.class;
      j[14] = (String)Constants.cs<"c",24677>();
      var10000[15] = (String)Constants.cs<"c",24678>();
      var10000[16] = (String)Constants.cs<"c",24679>();
      var10000[17] = (String)Constants.cs<"c",24680>();
      var10000[18] = (String)Constants.cs<"c",24681>();
      var10000[19] = (String)Constants.cs<"c",24682>();
      var10000[20] = (String)Constants.cs<"c",24683>();
      var10000[21] = (String)Constants.cs<"c",24684>();
      var10000[22] = (String)Constants.cs<"c",24685>();
      var10000[23] = void.class;
      j[23] = (String)Constants.cs<"c",24686>();
      var10000[24] = (String)Constants.cs<"c",24687>();
      var10000[25] = (String)Constants.cs<"c",24688>();
      var10000[26] = (String)Constants.cs<"c",24689>();
      var10000[27] = (String)Constants.cs<"c",24690>();
      var10000[28] = (String)Constants.cs<"c",24691>();
      var10000[29] = double.class;
      j[29] = (String)Constants.cs<"c",24692>();
      var10000[30] = (String)Constants.cs<"c",24693>();
      var10000[31] = (String)Constants.cs<"c",24694>();
      var10000[32] = (String)Constants.cs<"c",24695>();
      var10000[33] = (String)Constants.cs<"c",24696>();
      var10000[34] = (String)Constants.cs<"c",24697>();
      var10000[35] = (String)Constants.cs<"c",24698>();
      var10000[36] = (String)Constants.cs<"c",24699>();
      var10000[37] = (String)Constants.cs<"c",24700>();
      var10000[38] = long.class;
      j[38] = (String)Constants.cs<"c",24701>();
      var10000[39] = (String)Constants.cs<"c",24702>();
      var10000[40] = (String)Constants.cs<"c",24703>();
      var10000[41] = (String)Constants.cs<"c",24704>();
      var10000[42] = (String)Constants.cs<"c",24705>();
      var10000[43] = (String)Constants.cs<"c",24706>();
      var10000[44] = (String)Constants.cs<"c",24707>();
      var10000[45] = (String)Constants.cs<"c",24708>();
      var10000[46] = (String)Constants.cs<"c",24709>();
      var10000[47] = (String)Constants.cs<"c",24710>();
      var10000[48] = (String)Constants.cs<"c",24711>();
      var10000[49] = (String)Constants.cs<"c",24712>();
      var10000[50] = (String)Constants.cs<"c",24713>();
      var10000[51] = (String)Constants.cs<"c",24714>();
      var10000[52] = (String)Constants.cs<"c",24715>();
      var10000[53] = (String)Constants.cs<"c",24716>();
      var10000[54] = (String)Constants.cs<"c",24717>();
      var10000[55] = (String)Constants.cs<"c",24718>();
      var10000[56] = (String)Constants.cs<"c",24719>();
      var10000[57] = (String)Constants.cs<"c",24720>();
      var10000[58] = (String)Constants.cs<"c",24721>();
      var10000[59] = (String)Constants.cs<"c",24722>();
      var10000[60] = (String)Constants.cs<"c",24723>();
      var10000[61] = (String)Constants.cs<"c",24724>();
      var10000[62] = (String)Constants.cs<"c",24725>();
      var10000[63] = (String)Constants.cs<"c",24726>();
      var10000[64] = (String)Constants.cs<"c",24727>();
      var10000[65] = (String)Constants.cs<"c",24728>();
      var10000[66] = (String)Constants.cs<"c",24729>();
      var10000[67] = (String)Constants.cs<"c",24730>();
      var10000[68] = (String)Constants.cs<"c",24731>();
      var10000[69] = (String)Constants.cs<"c",24732>();
      var10000[70] = (String)Constants.cs<"c",24733>();
      var10000[71] = (String)Constants.cs<"c",24734>();
      var10000[72] = (String)Constants.cs<"c",24735>();
      var10000[73] = (String)Constants.cs<"c",24736>();
      var10000[74] = (String)Constants.cs<"c",24737>();
      var10000[75] = (String)Constants.cs<"c",24738>();
      var10000[76] = (String)Constants.cs<"c",24739>();
      var10000[77] = (String)Constants.cs<"c",24740>();
      var10000[78] = (String)Constants.cs<"c",24741>();
      var10000[79] = (String)Constants.cs<"c",24742>();
      var10000[80] = (String)Constants.cs<"c",24743>();
      var10000[81] = (String)Constants.cs<"c",24744>();
      var10000[82] = (String)Constants.cs<"c",24745>();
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

            if (var12.getName().equals((String)Constants.cs<"c",24746>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",24747>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",41291>(), 0L);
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

   private static native Method d(Class var0, String var1, Class var2, int var3, Class[] var4);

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

            if (var23.getName().equals((String)Constants.cs<"c",24748>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",41292>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",24749>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",24750>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",24751>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",41293>(), 0L);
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
         if (var8 != 165 && var8 != 'I' && var8 != 'o' && var8 != 'M') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 219) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'T') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 165) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'I') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'o') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",24752>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",24753>()))
            .append((String)Constants.cs<"c",24754>())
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
            (String)Constants.cs<"c",24755>() + (String)Constants.cs<"c",24756>() + var1 + (String)Constants.cs<"c",24757>() + var2.toString(), var5
         );
      }
   }
}
