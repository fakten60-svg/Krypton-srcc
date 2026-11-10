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

public class 5U extends 5u {
   private 4j 0;
   private 4Y 9;
   private long 1;
   private static final long b = dev.krypton.d.a(2920461363532851172L, -280499334635106988L, MethodHandles.lookup().lookupClass()).a(258793319398993L);
   private static final long[] c;
   private static final Integer[] d;
   private static final Map e = new HashMap(13);
   private static final long[] i;
   private static final Long[] j;
   private static final Map k;
   private static final Object[] o = new Object[60];
   private static final String[] p = new String[60];

   public _U/* $VF was: 5U*/(int var1, short var2, char var3) {
      long var4 = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ b;
      long var6 = (var4 ^ (long)Constants.cl<"c",27116>()) & (long)Constants.cl<"c",27117>();
      super(var6);
   }

   @Override
   public native void _/* $VF was: 0*/(Object[] var1);

   @Override
   public native void _/* $VF was: 4*/();

   @Override
   public native void _/* $VF was: 3*/();

   @3T
   public void _/* $VF was: 0*/(4a param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/5U.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27118 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27119 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27120 ]
      // 011: land
      // 012: lstore 4
      // 014: dup2
      // 015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27121 ]
      // 018: lxor
      // 019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27122 ]
      // 01c: land
      // 01d: lstore 6
      // 01f: dup2
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27123 ]
      // 023: lxor
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27124 ]
      // 027: land
      // 028: lstore 8
      // 02a: pop2
      // 02b: invokestatic dev/krypton/9J.5 ()[Ldev/krypton/0Z;
      // 02e: astore 10
      // 030: aload 0
      // 031: aload 10
      // 033: ifnull 0b8
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27125 ]
      // 039: lload 2
      // 03a: invokedynamic Ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5U.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27126 ]
      // 042: lload 2
      // 043: invokedynamic Ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5U.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: ifnull 0b0
      // 04b: goto 052
      // 04e: invokestatic dev/krypton/5U.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 051: athrow
      // 052: aload 0
      // 053: aload 10
      // 055: ifnull 0b8
      // 058: goto 05f
      // 05b: invokestatic dev/krypton/5U.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 05e: athrow
      // 05f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27127 ]
      // 062: lload 2
      // 063: invokedynamic Ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5U.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27128 ]
      // 06b: lload 2
      // 06c: invokedynamic Ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_636; bsm=dev/krypton/5U.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: ifnull 0b0
      // 074: goto 07b
      // 077: invokestatic dev/krypton/5U.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 07a: athrow
      // 07b: aload 0
      // 07c: aload 10
      // 07e: ifnull 0b8
      // 081: goto 088
      // 084: invokestatic dev/krypton/5U.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 087: athrow
      // 088: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27129 ]
      // 08b: lload 2
      // 08c: invokedynamic Ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5U.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27130 ]
      // 094: lload 2
      // 095: invokedynamic Ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=dev/krypton/5U.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: astore 12
      // 09c: aload 12
      // 09e: instanceof net/minecraft/class_490
      // 0a1: ifeq 0b0
      // 0a4: aload 12
      // 0a6: checkcast net/minecraft/class_490
      // 0a9: astore 11
      // 0ab: aload 10
      // 0ad: ifnonnull 0ce
      // 0b0: aload 0
      // 0b1: goto 0b8
      // 0b4: invokestatic dev/krypton/5U.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b7: athrow
      // 0b8: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3002 ]
      // 0ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27131 ]
      // 0bd: lload 2
      // 0be: lxor
      // 0bf: invokedynamic y (IJ)J bsm=dev/krypton/5U.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27132 ]
      // 0c7: lload 2
      // 0c8: invokedynamic T (Ljava/lang/Object;JJJ)V bsm=dev/krypton/5U.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: return
      // 0ce: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27133 ]
      // 0d1: lload 2
      // 0d2: invokedynamic Ý (JJ)J bsm=dev/krypton/5U.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: lstore 12
      // 0d9: lload 12
      // 0db: aload 0
      // 0dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27134 ]
      // 0df: lload 2
      // 0e0: invokedynamic Ä (Ljava/lang/Object;JJ)J bsm=dev/krypton/5U.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: lcmp
      // 0e6: aload 10
      // 0e8: ifnull 10f
      // 0eb: ifge 0f6
      // 0ee: goto 0f5
      // 0f1: invokestatic dev/krypton/5U.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0f4: athrow
      // 0f5: return
      // 0f6: aload 0
      // 0f7: lload 6
      // 0f9: bipush 1
      // 0fa: anewarray 154
      // 0fd: dup_x2
      // 0fe: dup_x2
      // 0ff: pop
      // 100: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 103: bipush 0
      // 104: swap
      // 105: aastore
      // 106: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27135 ]
      // 109: lload 2
      // 10a: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5U.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: istore 14
      // 111: aload 0
      // 112: lload 4
      // 114: bipush 1
      // 115: anewarray 154
      // 118: dup_x2
      // 119: dup_x2
      // 11a: pop
      // 11b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 11e: bipush 0
      // 11f: swap
      // 120: aastore
      // 121: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27136 ]
      // 124: lload 2
      // 125: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5U.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: istore 15
      // 12c: iload 14
      // 12e: aload 10
      // 130: ifnull 147
      // 133: bipush -1
      // 134: if_icmpeq 14b
      // 137: goto 13e
      // 13a: invokestatic dev/krypton/5U.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 13d: athrow
      // 13e: iload 15
      // 140: goto 147
      // 143: invokestatic dev/krypton/5U.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 146: athrow
      // 147: bipush -1
      // 148: if_icmpne 150
      // 14b: return
      // 14c: invokestatic dev/krypton/5U.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 14f: athrow
      // 150: aload 0
      // 151: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27137 ]
      // 154: lload 2
      // 155: invokedynamic Ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5U.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27138 ]
      // 15d: lload 2
      // 15e: invokedynamic Ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_636; bsm=dev/krypton/5U.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: aload 11
      // 165: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27139 ]
      // 168: lload 2
      // 169: invokedynamic À (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=dev/krypton/5U.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e: checkcast net/minecraft/class_1723
      // 171: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27140 ]
      // 174: lload 2
      // 175: invokedynamic Ä (Ljava/lang/Object;JJ)I bsm=dev/krypton/5U.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17a: iload 15
      // 17c: iload 14
      // 17e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27141 ]
      // 181: lload 2
      // 182: invokedynamic ç (JJ)Lnet/minecraft/class_1713; bsm=dev/krypton/5U.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: aload 0
      // 188: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27142 ]
      // 18b: lload 2
      // 18c: invokedynamic Ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5U.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 191: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27143 ]
      // 194: lload 2
      // 195: invokedynamic Ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5U.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27144 ]
      // 19d: lload 2
      // 19e: invokedynamic À (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5U.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a3: aload 0
      // 1a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27145 ]
      // 1a7: lload 2
      // 1a8: invokedynamic Ä (Ljava/lang/Object;JJ)Ldev/krypton/4Y; bsm=dev/krypton/5U.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ad: lload 8
      // 1af: bipush 1
      // 1b0: anewarray 154
      // 1b3: dup_x2
      // 1b4: dup_x2
      // 1b5: pop
      // 1b6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1b9: bipush 0
      // 1ba: swap
      // 1bb: aastore
      // 1bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27146 ]
      // 1bf: lload 2
      // 1c0: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/5U.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c5: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1989 ]
      // 1c8: dmul
      // 1c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27147 ]
      // 1cc: lload 2
      // 1cd: invokedynamic Ý (DJJ)J bsm=dev/krypton/5U.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d2: lstore 16
      // 1d4: aload 0
      // 1d5: lload 12
      // 1d7: lconst_0
      // 1d8: lload 16
      // 1da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27148 ]
      // 1dd: lload 2
      // 1de: invokedynamic Ý (JJJJ)J bsm=dev/krypton/5U.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e3: ladd
      // 1e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27149 ]
      // 1e7: lload 2
      // 1e8: invokedynamic T (Ljava/lang/Object;JJJ)V bsm=dev/krypton/5U.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ed: return
   }

   private int _/* $VF was: 3*/(Object[] param1) {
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
      // 0c: getstatic dev/krypton/5U.b J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: invokestatic dev/krypton/9J.5 ()[Ldev/krypton/0Z;
      // 15: astore 4
      // 17: bipush 0
      // 18: istore 5
      // 1a: iload 5
      // 1c: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3003 ]
      // 1e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27150 ]
      // 21: lload 2
      // 22: lxor
      // 23: invokedynamic v (IJ)I bsm=dev/krypton/5U.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: if_icmpge 89
      // 2b: aload 0
      // 2c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27151 ]
      // 2f: lload 2
      // 30: invokedynamic Ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5U.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27152 ]
      // 38: lload 2
      // 39: invokedynamic Ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5U.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27153 ]
      // 41: lload 2
      // 42: invokedynamic À (Ljava/lang/Object;JJ)Lnet/minecraft/class_1661; bsm=dev/krypton/5U.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: iload 5
      // 49: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27154 ]
      // 4c: lload 2
      // 4d: invokedynamic À (Ljava/lang/Object;IJJ)Lnet/minecraft/class_1799; bsm=dev/krypton/5U.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27155 ]
      // 55: lload 2
      // 56: invokedynamic À (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5U.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: aload 4
      // 5d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27156 ]
      // 60: lload 2
      // 61: lcmp
      // 62: iflt 6a
      // 65: ifnull 92
      // 68: aload 4
      // 6a: ifnull 80
      // 6d: goto 74
      // 70: invokestatic dev/krypton/5U.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 73: athrow
      // 74: ifeq 81
      // 77: goto 7e
      // 7a: invokestatic dev/krypton/5U.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7d: athrow
      // 7e: iload 5
      // 80: ireturn
      // 81: iinc 5 1
      // 84: aload 4
      // 86: ifnonnull 1a
      // 89: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27157 ]
      // 8c: lload 2
      // 8d: lcmp
      // 8e: ifle 84
      // 91: bipush -1
      // 92: ireturn
   }

   private int _/* $VF was: 1*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: pop
      // 00c: getstatic dev/krypton/5U.b J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27158 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27159 ]
      // 01b: land
      // 01c: lstore 4
      // 01e: dup2
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27160 ]
      // 022: lxor
      // 023: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27161 ]
      // 026: land
      // 027: lstore 6
      // 029: pop2
      // 02a: invokestatic dev/krypton/9J.5 ()[Ldev/krypton/0Z;
      // 02d: astore 8
      // 02f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3004 ]
      // 032: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27162 ]
      // 035: lload 2
      // 036: lxor
      // 037: invokedynamic v (IJ)I bsm=dev/krypton/5U.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: istore 9
      // 03e: iload 9
      // 040: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3005 ]
      // 043: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27163 ]
      // 046: lload 2
      // 047: lxor
      // 048: invokedynamic v (IJ)I bsm=dev/krypton/5U.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: if_icmpge 124
      // 050: aload 0
      // 051: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27164 ]
      // 054: lload 2
      // 055: invokedynamic Ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5U.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27165 ]
      // 05d: lload 2
      // 05e: invokedynamic Ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5U.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27166 ]
      // 066: lload 2
      // 067: invokedynamic À (Ljava/lang/Object;JJ)Lnet/minecraft/class_1661; bsm=dev/krypton/5U.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: iload 9
      // 06e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27167 ]
      // 071: lload 2
      // 072: invokedynamic À (Ljava/lang/Object;IJJ)Lnet/minecraft/class_1799; bsm=dev/krypton/5U.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: astore 10
      // 079: aload 10
      // 07b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27168 ]
      // 07e: lload 2
      // 07f: invokedynamic ç (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5U.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27169 ]
      // 087: lload 2
      // 088: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5U.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: aload 8
      // 08f: lload 2
      // 090: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27170 ]
      // 093: lcmp
      // 094: ifgt 09c
      // 097: ifnull 125
      // 09a: aload 8
      // 09c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27171 ]
      // 09f: lload 2
      // 0a0: lcmp
      // 0a1: iflt 0d7
      // 0a4: ifnull 0d5
      // 0a7: goto 0ae
      // 0aa: invokestatic dev/krypton/5U.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ad: athrow
      // 0ae: ifne 0c0
      // 0b1: goto 0b8
      // 0b4: invokestatic dev/krypton/5U.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b7: athrow
      // 0b8: lload 2
      // 0b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27172 ]
      // 0bc: lcmp
      // 0bd: ifle 11c
      // 0c0: aload 0
      // 0c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27173 ]
      // 0c4: lload 2
      // 0c5: invokedynamic Ä (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5U.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: lload 4
      // 0cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27174 ]
      // 0cf: lload 2
      // 0d0: invokedynamic À (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5U.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: aload 8
      // 0d7: ifnull 11b
      // 0da: ifeq 119
      // 0dd: goto 0e4
      // 0e0: invokestatic dev/krypton/5U.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0e3: athrow
      // 0e4: aload 10
      // 0e6: lload 6
      // 0e8: bipush 2
      // 0e9: anewarray 154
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
      // 0fa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27175 ]
      // 0fd: lload 2
      // 0fe: invokedynamic Ý (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5U.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: aload 8
      // 105: ifnull 11b
      // 108: goto 10f
      // 10b: invokestatic dev/krypton/5U.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 10e: athrow
      // 10f: ifeq 11c
      // 112: goto 119
      // 115: invokestatic dev/krypton/5U.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 118: athrow
      // 119: iload 9
      // 11b: ireturn
      // 11c: iinc 9 1
      // 11f: aload 8
      // 121: ifnonnull 03e
      // 124: bipush -1
      // 125: ireturn
   }

   static {
      a.b804821ee8d998c32.a.init(5U.class, 59);
      b();
      long var11 = b ^ 72089989826773L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var19 = new long[6];
      int var16 = 0;
      String var17 = "?ãrØ4ê\u001bO\u007f+É\u0089%½¯Æ\u0000¢8ÝsQN[qA>\u0097\u0083(\u0011p";
      int var18 = "?ãrØ4ê\u001bO\u007f+É\u0089%½¯Æ\u0000¢8ÝsQN[qA>\u0097\u0083(\u0011p".length();
      byte var15 = 0;

      label41:
      while (true) {
         int var10001 = var15;
         var15 += 8;
         byte[] var20 = var17.substring(var10001, var15).getBytes("ISO-8859-1");
         long[] var25 = var19;
         var10001 = var16++;
         long var31 = (var20[0] & 255L) << 56
            | (var20[1] & 255L) << 48
            | (var20[2] & 255L) << 40
            | (var20[3] & 255L) << 32
            | (var20[4] & 255L) << 24
            | (var20[5] & 255L) << 16
            | (var20[6] & 255L) << 8
            | var20[7] & 255L;
         byte var34 = -1;

         while (true) {
            long var21 = var31;
            byte[] var23 = var13.doFinal(
               new byte[]{
                  (byte)(var21 >>> 56),
                  (byte)(var21 >>> 48),
                  (byte)(var21 >>> 40),
                  (byte)(var21 >>> 32),
                  (byte)(var21 >>> 24),
                  (byte)(var21 >>> 16),
                  (byte)(var21 >>> 8),
                  (byte)var21
               }
            );
            long var38 = (var23[0] & 255L) << 56
               | (var23[1] & 255L) << 48
               | (var23[2] & 255L) << 40
               | (var23[3] & 255L) << 32
               | (var23[4] & 255L) << 24
               | (var23[5] & 255L) << 16
               | (var23[6] & 255L) << 8
               | var23[7] & 255L;
            switch (var34) {
               case 0:
                  var25[var10001] = var38;
                  if (var15 >= var18) {
                     c = var19;
                     d = new Integer[6];
                     k = new HashMap(13);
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
                     String var4 = "Å\u008bIÚ:¥¢|kåí\u000ff\u0099\u000fÍ";
                     int var5 = "Å\u008bIÚ:¥¢|kåí\u000ff\u0099\u000fÍ".length();
                     byte var2 = 0;

                     do {
                        int var29 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var29, var2).getBytes("ISO-8859-1");
                        var29 = var3++;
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
                        var38 = (var10[0] & 255L) << 56
                           | (var10[1] & 255L) << 48
                           | (var10[2] & 255L) << 40
                           | (var10[3] & 255L) << 32
                           | (var10[4] & 255L) << 24
                           | (var10[5] & 255L) << 16
                           | (var10[6] & 255L) << 8
                           | var10[7] & 255L;
                        byte var37 = -1;
                        var6[var29] = var38;
                     } while (var2 < var5);

                     i = var6;
                     j = new Long[2];
                     return;
                  }
                  break;
               default:
                  var25[var10001] = var38;
                  if (var15 < var18) {
                     continue label41;
                  }

                  var17 = "È\u001d²V\u0095B%\u0087\u0011X\u00142´\u0095Rm";
                  var18 = "È\u001d²V\u0095B%\u0087\u0011X\u00142´\u0095Rm".length();
                  var15 = 0;
            }

            byte var28 = var15;
            var15 += 8;
            var20 = var17.substring(var28, var15).getBytes("ISO-8859-1");
            var25 = var19;
            var10001 = var16++;
            var31 = (var20[0] & 255L) << 56
               | (var20[1] & 255L) << 48
               | (var20[2] & 255L) << 40
               | (var20[3] & 255L) << 32
               | (var20[4] & 255L) << 24
               | (var20[5] & 255L) << 16
               | (var20[6] & 255L) << 8
               | var20[7] & 255L;
            var34 = 0;
         }
      }
   }

   private static 2Q a(2Q var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",27176>()) ^ (int)Constants.ci<"c",3006>();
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
                  Cipher.getInstance((String)Constants.cs<"c",15729>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",15730>()),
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
            throw new RuntimeException((String)Constants.cs<"c",15731>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",3007>()) << 24
            | (var10[5] & (int)Constants.ci<"c",3008>()) << 16
            | (var10[6] & (int)Constants.ci<"c",3009>()) << 8
            | var10[7] & (int)Constants.ci<"c",3010>();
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
            (String)Constants.cs<"c",15732>() + (String)Constants.cs<"c",15733>() + var1 + (String)Constants.cs<"c",15734>() + var2.toString(), var5
         );
      }
   }

   private static long c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",27177>()) ^ (int)Constants.ci<"c",3011>();
      if (j[var3] == null) {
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
         long var5 = i[var3];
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
         Object[] var9 = (Object[])k.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",15735>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",15736>()),
                  new IvParameterSpec(new byte[8])
               };
               k.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException((String)Constants.cs<"c",15737>(), var14);
         }

         long var15 = (var10[0] & (long)Constants.cl<"c",27178>()) << 56
            | (var10[1] & (long)Constants.cl<"c",27179>()) << 48
            | (var10[2] & (long)Constants.cl<"c",27180>()) << 40
            | (var10[3] & (long)Constants.cl<"c",27181>()) << 32
            | (var10[4] & (long)Constants.cl<"c",27182>()) << 24
            | (var10[5] & (long)Constants.cl<"c",27183>()) << 16
            | (var10[6] & (long)Constants.cl<"c",27184>()) << 8
            | var10[7] & (long)Constants.cl<"c",27185>();
         j[var3] = var15;
      }

      return j[var3];
   }

   private static native long c(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException(
            (String)Constants.cs<"c",15738>() + (String)Constants.cs<"c",15739>() + var1 + (String)Constants.cs<"c",15740>() + var2.toString(), var5
         );
      }
   }

   private static native int e(long var0, long var2);

   private static void b() {
      Object[] var10000 = o;
      o[0] = (String)Constants.cs<"c",15741>();
      var10000[1] = (String)Constants.cs<"c",15742>();
      var10000[2] = (String)Constants.cs<"c",15743>();
      var10000[3] = (String)Constants.cs<"c",15744>();
      var10000[4] = (String)Constants.cs<"c",15745>();
      var10000[5] = (String)Constants.cs<"c",15746>();
      var10000[6] = void.class;
      p[6] = (String)Constants.cs<"c",15747>();
      var10000[7] = (String)Constants.cs<"c",15748>();
      var10000[8] = (String)Constants.cs<"c",15749>();
      var10000[9] = int.class;
      p[9] = (String)Constants.cs<"c",15750>();
      var10000[10] = (String)Constants.cs<"c",15751>();
      var10000[11] = (String)Constants.cs<"c",15752>();
      var10000[12] = double.class;
      p[12] = (String)Constants.cs<"c",15753>();
      var10000[13] = (String)Constants.cs<"c",15754>();
      var10000[14] = (String)Constants.cs<"c",15755>();
      var10000[15] = (String)Constants.cs<"c",15756>();
      var10000[16] = (String)Constants.cs<"c",15757>();
      var10000[17] = (String)Constants.cs<"c",15758>();
      var10000[18] = long.class;
      p[18] = (String)Constants.cs<"c",15759>();
      var10000[19] = (String)Constants.cs<"c",15760>();
      var10000[20] = (String)Constants.cs<"c",15761>();
      var10000[21] = (String)Constants.cs<"c",15762>();
      var10000[22] = (String)Constants.cs<"c",15763>();
      var10000[23] = (String)Constants.cs<"c",15764>();
      var10000[24] = (String)Constants.cs<"c",15765>();
      var10000[25] = (String)Constants.cs<"c",15766>();
      var10000[26] = (String)Constants.cs<"c",15767>();
      var10000[27] = boolean.class;
      p[27] = (String)Constants.cs<"c",15768>();
      var10000[28] = (String)Constants.cs<"c",15769>();
      var10000[29] = (String)Constants.cs<"c",15770>();
      var10000[30] = (String)Constants.cs<"c",15771>();
      var10000[31] = (String)Constants.cs<"c",15772>();
      var10000[32] = (String)Constants.cs<"c",15773>();
      var10000[33] = (String)Constants.cs<"c",15774>();
      var10000[34] = (String)Constants.cs<"c",15775>();
      var10000[35] = (String)Constants.cs<"c",15776>();
      var10000[36] = (String)Constants.cs<"c",15777>();
      var10000[37] = (String)Constants.cs<"c",15778>();
      var10000[38] = (String)Constants.cs<"c",15779>();
      var10000[39] = (String)Constants.cs<"c",15780>();
      var10000[40] = (String)Constants.cs<"c",15781>();
      var10000[41] = (String)Constants.cs<"c",15782>();
      var10000[42] = (String)Constants.cs<"c",15783>();
      var10000[43] = (String)Constants.cs<"c",15784>();
      var10000[44] = (String)Constants.cs<"c",15785>();
      var10000[45] = (String)Constants.cs<"c",15786>();
      var10000[46] = (String)Constants.cs<"c",15787>();
      var10000[47] = (String)Constants.cs<"c",15788>();
      var10000[48] = (String)Constants.cs<"c",15789>();
      var10000[49] = (String)Constants.cs<"c",15790>();
      var10000[50] = (String)Constants.cs<"c",15791>();
      var10000[51] = (String)Constants.cs<"c",15792>();
      var10000[52] = (String)Constants.cs<"c",15793>();
      var10000[53] = (String)Constants.cs<"c",15794>();
      var10000[54] = (String)Constants.cs<"c",15795>();
      var10000[55] = (String)Constants.cs<"c",15796>();
      var10000[56] = (String)Constants.cs<"c",15797>();
      var10000[57] = (String)Constants.cs<"c",15798>();
      var10000[58] = (String)Constants.cs<"c",15799>();
      var10000[59] = (String)Constants.cs<"c",15800>();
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
      Object var5 = o[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = p[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               o[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     o[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",15801>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",15802>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",27186>(), 0L);
            }
         }
      }
   }

   private static native Method c(Class var0, String var1, Class var2, int var3, Class[] var4);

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
      Object var5 = o[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = p[var4];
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
               o[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",15803>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",27187>(), 0L);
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
                     o[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",15804>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",15805>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",15806>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",27188>(), 0L);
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
         if (var8 != 196 && var8 != 'T' && var8 != 231 && var8 != 'C') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 192) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 221) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 196) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'T') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 231) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",15807>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",15808>()))
            .append((String)Constants.cs<"c",15809>())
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

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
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
            (String)Constants.cs<"c",15810>() + (String)Constants.cs<"c",15811>() + var1 + (String)Constants.cs<"c",15812>() + var2.toString(), var5
         );
      }
   }
}
