package dev.krypton;

import com.mojang.blaze3d.buffers.Std140SizeCalculator;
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
import net.minecraft.class_11280;

public class 6r {
   private static final int 0O;
   private static final 6E 4;
   private static final class_11280 9;
   private static 9s 8;
   private static int 7;
   private static double 1;
   private static double 6;
   private static double 2;
   private static double 0;
   private static final int 5;
   private static final double[] 3;
   private static final long a = dev.krypton.d.a(7017535552573317225L, -1049141496278096445L, MethodHandles.lookup().lookupClass()).a(210825752755123L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;
   private static final long h;
   private static final Object[] i = new Object[116];
   private static final String[] j = new String[116];

   private _r/* $VF was: 6r*/() {
   }

   public static void _/* $VF was: 6*/(Object[] var0) {
      int var2 = (Integer)var0[0];
      int var1 = (Integer)var0[2];
      int var3 = (Integer)var0[1];
      long var4 = ((long)var2 << 32 | (long)var3 << 48 >>> 32 | (long)var1 << 48 >>> 48) ^ a;
      c<"T">(c<"V">((long)Constants.cl<"c",42035>(), var4), (long)Constants.cl<"c",42036>(), var4);
   }

   public static boolean _/* $VF was: 1*/(Object[] param0) {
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
      // 004: checkcast java/lang/Double
      // 007: invokevirtual java/lang/Double.doubleValue ()D
      // 00a: dstore 3
      // 00b: dup
      // 00c: bipush 2
      // 00d: aaload
      // 00e: checkcast java/lang/Long
      // 011: invokevirtual java/lang/Long.longValue ()J
      // 014: lstore 5
      // 016: dup
      // 017: bipush 0
      // 018: aaload
      // 019: checkcast java/lang/Double
      // 01c: invokevirtual java/lang/Double.doubleValue ()D
      // 01f: dstore 1
      // 020: dup
      // 021: bipush 3
      // 022: aaload
      // 023: checkcast java/lang/Double
      // 026: invokevirtual java/lang/Double.doubleValue ()D
      // 029: dstore 7
      // 02b: dup
      // 02c: bipush 4
      // 02d: aaload
      // 02e: checkcast java/lang/Double
      // 031: invokevirtual java/lang/Double.doubleValue ()D
      // 034: dstore 9
      // 036: pop
      // 037: getstatic dev/krypton/6r.a J
      // 03a: lload 5
      // 03c: lxor
      // 03d: lstore 5
      // 03f: invokestatic dev/krypton/7H.5 ()Z
      // 042: istore 11
      // 044: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42037 ]
      // 047: lload 5
      // 049: invokedynamic V (JJ)I bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: iload 11
      // 050: ifne 070
      // 053: ifne 063
      // 056: goto 05d
      // 059: invokestatic dev/krypton/6r.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 05c: athrow
      // 05d: bipush 0
      // 05e: ireturn
      // 05f: invokestatic dev/krypton/6r.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 062: athrow
      // 063: dload 7
      // 065: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42038 ]
      // 068: lload 5
      // 06a: invokedynamic V (JJ)D bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: dcmpg
      // 070: iload 11
      // 072: ifne 0f0
      // 075: iflt 0ef
      // 078: goto 07f
      // 07b: invokestatic dev/krypton/6r.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 07e: athrow
      // 07f: dload 1
      // 080: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42039 ]
      // 083: lload 5
      // 085: invokedynamic V (JJ)D bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: dcmpl
      // 08b: iload 11
      // 08d: ifne 0f0
      // 090: goto 097
      // 093: invokestatic dev/krypton/6r.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 096: athrow
      // 097: ifgt 0ef
      // 09a: goto 0a1
      // 09d: invokestatic dev/krypton/6r.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a0: athrow
      // 0a1: dload 9
      // 0a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42040 ]
      // 0a6: lload 5
      // 0a8: invokedynamic V (JJ)D bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: dcmpg
      // 0ae: iload 11
      // 0b0: ifne 0f0
      // 0b3: goto 0ba
      // 0b6: invokestatic dev/krypton/6r.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b9: athrow
      // 0ba: iflt 0ef
      // 0bd: goto 0c4
      // 0c0: invokestatic dev/krypton/6r.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c3: athrow
      // 0c4: dload 3
      // 0c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42041 ]
      // 0c8: lload 5
      // 0ca: invokedynamic V (JJ)D bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: dcmpl
      // 0d0: lload 5
      // 0d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42042 ]
      // 0d5: lcmp
      // 0d6: ifge 0fb
      // 0d9: iload 11
      // 0db: ifne 0fb
      // 0de: goto 0e5
      // 0e1: invokestatic dev/krypton/6r.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0e4: athrow
      // 0e5: ifle 0f1
      // 0e8: goto 0ef
      // 0eb: invokestatic dev/krypton/6r.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ee: athrow
      // 0ef: bipush 0
      // 0f0: ireturn
      // 0f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42043 ]
      // 0f4: lload 5
      // 0f6: invokedynamic V (JJ)I bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: iload 11
      // 0fd: lload 5
      // 0ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42044 ]
      // 102: lcmp
      // 103: ifgt 116
      // 106: ifne 127
      // 109: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5020 ]
      // 10b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42045 ]
      // 10e: lload 5
      // 110: lxor
      // 111: invokedynamic w (IJ)I bsm=dev/krypton/6r.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: if_icmple 126
      // 119: goto 120
      // 11c: invokestatic dev/krypton/6r.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 11f: athrow
      // 120: bipush 1
      // 121: ireturn
      // 122: invokestatic dev/krypton/6r.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 125: athrow
      // 126: bipush 0
      // 127: istore 12
      // 129: iload 12
      // 12b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42046 ]
      // 12e: lload 5
      // 130: invokedynamic V (JJ)I bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: bipush 4
      // 136: imul
      // 137: if_icmpge 209
      // 13a: dload 7
      // 13c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42047 ]
      // 13f: lload 5
      // 141: invokedynamic V (JJ)[D bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: iload 12
      // 148: daload
      // 149: lload 5
      // 14b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42048 ]
      // 14e: lcmp
      // 14f: ifge 185
      // 152: iload 11
      // 154: ifne 185
      // 157: dcmpg
      // 158: iload 11
      // 15a: ifne 213
      // 15d: goto 164
      // 160: invokestatic dev/krypton/6r.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 163: athrow
      // 164: iflt 201
      // 167: goto 16e
      // 16a: invokestatic dev/krypton/6r.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 16d: athrow
      // 16e: dload 1
      // 16f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42049 ]
      // 172: lload 5
      // 174: invokedynamic V (JJ)[D bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: iload 12
      // 17b: bipush 2
      // 17c: iadd
      // 17d: daload
      // 17e: goto 185
      // 181: invokestatic dev/krypton/6r.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 184: athrow
      // 185: iload 11
      // 187: ifne 1cb
      // 18a: dcmpl
      // 18b: lload 5
      // 18d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42050 ]
      // 190: lcmp
      // 191: ifge 206
      // 194: ifgt 201
      // 197: goto 19e
      // 19a: invokestatic dev/krypton/6r.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 19d: athrow
      // 19e: dload 9
      // 1a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42051 ]
      // 1a3: lload 5
      // 1a5: invokedynamic V (JJ)[D bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aa: lload 5
      // 1ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42052 ]
      // 1af: lcmp
      // 1b0: ifge 1ea
      // 1b3: iload 11
      // 1b5: ifne 1ea
      // 1b8: goto 1bf
      // 1bb: invokestatic dev/krypton/6r.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1be: athrow
      // 1bf: iload 12
      // 1c1: bipush 1
      // 1c2: iadd
      // 1c3: daload
      // 1c4: goto 1cb
      // 1c7: invokestatic dev/krypton/6r.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1ca: athrow
      // 1cb: dcmpg
      // 1cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42053 ]
      // 1cf: lload 5
      // 1d1: lcmp
      // 1d2: ifle 206
      // 1d5: iflt 201
      // 1d8: dload 3
      // 1d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42054 ]
      // 1dc: lload 5
      // 1de: invokedynamic V (JJ)[D bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e3: goto 1ea
      // 1e6: invokestatic dev/krypton/6r.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1e9: athrow
      // 1ea: iload 12
      // 1ec: bipush 3
      // 1ed: iadd
      // 1ee: daload
      // 1ef: dcmpl
      // 1f0: iload 11
      // 1f2: ifne 200
      // 1f5: ifgt 201
      // 1f8: goto 1ff
      // 1fb: invokestatic dev/krypton/6r.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1fe: athrow
      // 1ff: bipush 1
      // 200: ireturn
      // 201: iinc 12 4
      // 204: iload 11
      // 206: ifeq 129
      // 209: lload 5
      // 20b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42055 ]
      // 20e: lcmp
      // 20f: ifge 204
      // 212: bipush 0
      // 213: ireturn
   }

   static void _/* $VF was: 0*/(Object[] param0) {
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
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast java/lang/Double
      // 007: invokevirtual java/lang/Double.doubleValue ()D
      // 00a: dstore 8
      // 00c: dup
      // 00d: bipush 9
      // 00f: aaload
      // 010: checkcast java/lang/Double
      // 013: invokevirtual java/lang/Double.doubleValue ()D
      // 016: dstore 22
      // 018: dup
      // 019: bipush 3
      // 01a: aaload
      // 01b: checkcast java/lang/Double
      // 01e: invokevirtual java/lang/Double.doubleValue ()D
      // 021: dstore 10
      // 023: dup
      // 024: bipush 6
      // 026: aaload
      // 027: checkcast java/lang/Long
      // 02a: invokevirtual java/lang/Long.longValue ()J
      // 02d: lstore 16
      // 02f: dup
      // 030: bipush 8
      // 032: aaload
      // 033: checkcast java/lang/Double
      // 036: invokevirtual java/lang/Double.doubleValue ()D
      // 039: dstore 20
      // 03b: dup
      // 03c: bipush 4
      // 03d: aaload
      // 03e: checkcast java/lang/Double
      // 041: invokevirtual java/lang/Double.doubleValue ()D
      // 044: dstore 12
      // 046: dup
      // 047: bipush 5
      // 048: aaload
      // 049: checkcast java/lang/Double
      // 04c: invokevirtual java/lang/Double.doubleValue ()D
      // 04f: dstore 14
      // 051: dup
      // 052: bipush 0
      // 053: aaload
      // 054: checkcast java/lang/Double
      // 057: invokevirtual java/lang/Double.doubleValue ()D
      // 05a: dstore 4
      // 05c: dup
      // 05d: bipush 11
      // 05f: aaload
      // 060: checkcast java/lang/Boolean
      // 063: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 066: istore 3
      // 067: dup
      // 068: bipush 7
      // 06a: aaload
      // 06b: checkcast java/lang/Double
      // 06e: invokevirtual java/lang/Double.doubleValue ()D
      // 071: dstore 18
      // 073: dup
      // 074: bipush 12
      // 076: aaload
      // 077: checkcast java/lang/Double
      // 07a: invokevirtual java/lang/Double.doubleValue ()D
      // 07d: dstore 24
      // 07f: dup
      // 080: bipush 10
      // 082: aaload
      // 083: checkcast dev/krypton/2l
      // 086: astore 2
      // 087: dup
      // 088: bipush 1
      // 089: aaload
      // 08a: checkcast java/lang/Double
      // 08d: invokevirtual java/lang/Double.doubleValue ()D
      // 090: dstore 6
      // 092: pop
      // 093: getstatic dev/krypton/6r.a J
      // 096: lload 16
      // 098: lxor
      // 099: lstore 16
      // 09b: lload 16
      // 09d: dup2
      // 09e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42056 ]
      // 0a1: lxor
      // 0a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42057 ]
      // 0a5: land
      // 0a6: lstore 26
      // 0a8: dup2
      // 0a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42058 ]
      // 0ac: lxor
      // 0ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42059 ]
      // 0b0: land
      // 0b1: lstore 28
      // 0b3: dup2
      // 0b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42060 ]
      // 0b7: lxor
      // 0b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42061 ]
      // 0bb: land
      // 0bc: lstore 30
      // 0be: dup2
      // 0bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42062 ]
      // 0c2: lxor
      // 0c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42063 ]
      // 0c6: land
      // 0c7: lstore 32
      // 0c9: dup2
      // 0ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42064 ]
      // 0cd: lxor
      // 0ce: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42065 ]
      // 0d1: land
      // 0d2: lstore 34
      // 0d4: dup2
      // 0d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42066 ]
      // 0d8: lxor
      // 0d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42067 ]
      // 0dc: land
      // 0dd: lstore 36
      // 0df: dup2
      // 0e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42068 ]
      // 0e3: lxor
      // 0e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42069 ]
      // 0e7: land
      // 0e8: lstore 38
      // 0ea: pop2
      // 0eb: invokestatic dev/krypton/7H.6 ()Z
      // 0ee: istore 40
      // 0f0: iload 3
      // 0f1: ifeq 122
      // 0f4: lload 28
      // 0f6: lload 16
      // 0f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42070 ]
      // 0fb: lcmp
      // 0fc: ifgt 125
      // 0ff: bipush 1
      // 100: anewarray 4
      // 103: dup_x2
      // 104: dup_x2
      // 105: pop
      // 106: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 109: bipush 0
      // 10a: swap
      // 10b: aastore
      // 10c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42071 ]
      // 10f: lload 16
      // 111: invokedynamic ï (Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/textures/GpuTextureView; bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: ifnonnull 122
      // 119: goto 120
      // 11c: invokestatic dev/krypton/6r.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 11f: athrow
      // 120: bipush 0
      // 121: istore 3
      // 122: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42072 ]
      // 125: lload 16
      // 127: invokedynamic V (JJ)Ldev/krypton/9s; bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: lload 16
      // 12e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42073 ]
      // 131: lcmp
      // 132: ifge 196
      // 135: iload 40
      // 137: ifeq 196
      // 13a: ifnonnull 18c
      // 13d: goto 144
      // 140: invokestatic dev/krypton/6r.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 143: athrow
      // 144: new dev/krypton/9s
      // 147: dup
      // 148: lload 36
      // 14a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42074 ]
      // 14d: lload 16
      // 14f: invokedynamic V (JJ)Lcom/mojang/blaze3d/vertex/VertexFormat; bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42075 ]
      // 157: lload 16
      // 159: invokedynamic V (JJ)Lcom/mojang/blaze3d/vertex/VertexFormat$class_5596; bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5021 ]
      // 160: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42076 ]
      // 163: lload 16
      // 165: lxor
      // 166: invokedynamic w (IJ)I bsm=dev/krypton/6r.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5022 ]
      // 16d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42077 ]
      // 170: lload 16
      // 172: lxor
      // 173: invokedynamic w (IJ)I bsm=dev/krypton/6r.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: invokespecial dev/krypton/9s.<init> (JLcom/mojang/blaze3d/vertex/VertexFormat;Lcom/mojang/blaze3d/vertex/VertexFormat$class_5596;II)V
      // 17b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42078 ]
      // 17e: lload 16
      // 180: invokedynamic ù (Ldev/krypton/9s;JJ)V bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: goto 18c
      // 188: invokestatic dev/krypton/6r.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 18b: athrow
      // 18c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42079 ]
      // 18f: lload 16
      // 191: invokedynamic V (JJ)Ldev/krypton/9s; bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 196: iload 40
      // 198: ifeq 1f2
      // 19b: lload 30
      // 19d: bipush 1
      // 19e: anewarray 4
      // 1a1: dup_x2
      // 1a2: dup_x2
      // 1a3: pop
      // 1a4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1a7: bipush 0
      // 1a8: swap
      // 1a9: aastore
      // 1aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42080 ]
      // 1ad: lload 16
      // 1af: invokedynamic T (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: ifne 1e8
      // 1b7: goto 1be
      // 1ba: invokestatic dev/krypton/6r.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1bd: athrow
      // 1be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42081 ]
      // 1c1: lload 16
      // 1c3: invokedynamic V (JJ)Ldev/krypton/9s; bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c8: lload 32
      // 1ca: bipush 1
      // 1cb: anewarray 4
      // 1ce: dup_x2
      // 1cf: dup_x2
      // 1d0: pop
      // 1d1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1d4: bipush 0
      // 1d5: swap
      // 1d6: aastore
      // 1d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42082 ]
      // 1da: lload 16
      // 1dc: invokedynamic T (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e1: goto 1e8
      // 1e4: invokestatic dev/krypton/6r.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1e7: athrow
      // 1e8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42083 ]
      // 1eb: lload 16
      // 1ed: invokedynamic V (JJ)Ldev/krypton/9s; bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f2: lload 38
      // 1f4: bipush 1
      // 1f5: anewarray 4
      // 1f8: dup_x2
      // 1f9: dup_x2
      // 1fa: pop
      // 1fb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1fe: bipush 0
      // 1ff: swap
      // 200: aastore
      // 201: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42084 ]
      // 204: lload 16
      // 206: invokedynamic T (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20b: lconst_0
      // 20c: getstatic dev/krypton/6r.h J
      // 20f: dload 24
      // 211: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2457 ]
      // 214: dmul
      // 215: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42085 ]
      // 218: lload 16
      // 21a: invokedynamic ï (DJJ)J bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42086 ]
      // 222: lload 16
      // 224: invokedynamic ï (JJJJ)J bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 229: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42087 ]
      // 22c: lload 16
      // 22e: invokedynamic ï (JJJJ)J bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 233: l2i
      // 234: iload 3
      // 235: iload 40
      // 237: ifeq 252
      // 23a: ifeq 255
      // 23d: goto 244
      // 240: invokestatic dev/krypton/6r.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 243: athrow
      // 244: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5023 ]
      // 247: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42088 ]
      // 24a: lload 16
      // 24c: lxor
      // 24d: invokedynamic w (IJ)I bsm=dev/krypton/6r.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 252: goto 256
      // 255: bipush 0
      // 256: iadd
      // 257: istore 41
      // 259: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 785 ]
      // 25c: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 786 ]
      // 25f: aload 0
      // 260: bipush 13
      // 262: aaload
      // 263: checkcast java/lang/Float
      // 266: invokevirtual java/lang/Float.floatValue ()F
      // 269: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42089 ]
      // 26c: lload 16
      // 26e: invokedynamic ï (FFJJ)F bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 273: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42090 ]
      // 276: lload 16
      // 278: invokedynamic ï (FFJJ)F bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27d: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 787 ]
      // 280: iload 41
      // 282: i2f
      // 283: fmul
      // 284: fadd
      // 285: fstore 42
      // 287: dload 4
      // 289: d2f
      // 28a: fstore 43
      // 28c: dload 6
      // 28e: d2f
      // 28f: fstore 44
      // 291: dload 8
      // 293: d2f
      // 294: fstore 45
      // 296: dload 10
      // 298: d2f
      // 299: fstore 46
      // 29b: dload 12
      // 29d: d2f
      // 29e: fstore 47
      // 2a0: dload 14
      // 2a2: d2f
      // 2a3: fstore 48
      // 2a5: dload 18
      // 2a7: d2f
      // 2a8: fstore 49
      // 2aa: dload 20
      // 2ac: d2f
      // 2ad: fstore 50
      // 2af: aload 2
      // 2b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42091 ]
      // 2b3: lload 16
      // 2b5: invokedynamic Z (Ljava/lang/Object;JJ)I bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ba: i2f
      // 2bb: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 788 ]
      // 2be: fdiv
      // 2bf: fstore 51
      // 2c1: aload 2
      // 2c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42092 ]
      // 2c5: lload 16
      // 2c7: invokedynamic Z (Ljava/lang/Object;JJ)I bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cc: i2f
      // 2cd: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 789 ]
      // 2d0: fdiv
      // 2d1: fstore 52
      // 2d3: aload 2
      // 2d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42093 ]
      // 2d7: lload 16
      // 2d9: invokedynamic Z (Ljava/lang/Object;JJ)I bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2de: i2f
      // 2df: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 790 ]
      // 2e2: fdiv
      // 2e3: fstore 53
      // 2e5: aload 2
      // 2e6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42094 ]
      // 2e9: lload 16
      // 2eb: invokedynamic Z (Ljava/lang/Object;JJ)I bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f0: i2f
      // 2f1: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 791 ]
      // 2f4: fdiv
      // 2f5: fstore 54
      // 2f7: dload 4
      // 2f9: dload 22
      // 2fb: dsub
      // 2fc: dstore 55
      // 2fe: dload 6
      // 300: dload 22
      // 302: dsub
      // 303: dstore 57
      // 305: dload 8
      // 307: dload 22
      // 309: dadd
      // 30a: dstore 59
      // 30c: dload 10
      // 30e: dload 22
      // 310: dadd
      // 311: dstore 61
      // 313: dload 55
      // 315: dload 57
      // 317: fload 43
      // 319: fload 44
      // 31b: fload 45
      // 31d: fload 46
      // 31f: fload 47
      // 321: fload 48
      // 323: fload 49
      // 325: fload 50
      // 327: fload 51
      // 329: lload 26
      // 32b: fload 52
      // 32d: fload 53
      // 32f: fload 54
      // 331: fload 42
      // 333: bipush 16
      // 335: anewarray 4
      // 338: dup_x1
      // 339: swap
      // 33a: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 33d: bipush 15
      // 33f: swap
      // 340: aastore
      // 341: dup_x1
      // 342: swap
      // 343: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 346: bipush 14
      // 348: swap
      // 349: aastore
      // 34a: dup_x1
      // 34b: swap
      // 34c: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 34f: bipush 13
      // 351: swap
      // 352: aastore
      // 353: dup_x1
      // 354: swap
      // 355: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 358: bipush 12
      // 35a: swap
      // 35b: aastore
      // 35c: dup_x2
      // 35d: dup_x2
      // 35e: pop
      // 35f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 362: bipush 11
      // 364: swap
      // 365: aastore
      // 366: dup_x1
      // 367: swap
      // 368: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 36b: bipush 10
      // 36d: swap
      // 36e: aastore
      // 36f: dup_x1
      // 370: swap
      // 371: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 374: bipush 9
      // 376: swap
      // 377: aastore
      // 378: dup_x1
      // 379: swap
      // 37a: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 37d: bipush 8
      // 37f: swap
      // 380: aastore
      // 381: dup_x1
      // 382: swap
      // 383: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 386: bipush 7
      // 388: swap
      // 389: aastore
      // 38a: dup_x1
      // 38b: swap
      // 38c: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 38f: bipush 6
      // 391: swap
      // 392: aastore
      // 393: dup_x1
      // 394: swap
      // 395: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 398: bipush 5
      // 399: swap
      // 39a: aastore
      // 39b: dup_x1
      // 39c: swap
      // 39d: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 3a0: bipush 4
      // 3a1: swap
      // 3a2: aastore
      // 3a3: dup_x1
      // 3a4: swap
      // 3a5: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 3a8: bipush 3
      // 3a9: swap
      // 3aa: aastore
      // 3ab: dup_x1
      // 3ac: swap
      // 3ad: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 3b0: bipush 2
      // 3b1: swap
      // 3b2: aastore
      // 3b3: dup_x2
      // 3b4: dup_x2
      // 3b5: pop
      // 3b6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3b9: bipush 1
      // 3ba: swap
      // 3bb: aastore
      // 3bc: dup_x2
      // 3bd: dup_x2
      // 3be: pop
      // 3bf: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3c2: bipush 0
      // 3c3: swap
      // 3c4: aastore
      // 3c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42095 ]
      // 3c8: lload 16
      // 3ca: invokedynamic ï (Ljava/lang/Object;JJ)I bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3cf: istore 63
      // 3d1: dload 55
      // 3d3: dload 61
      // 3d5: fload 43
      // 3d7: fload 44
      // 3d9: fload 45
      // 3db: fload 46
      // 3dd: fload 47
      // 3df: fload 48
      // 3e1: fload 49
      // 3e3: fload 50
      // 3e5: fload 51
      // 3e7: lload 26
      // 3e9: fload 52
      // 3eb: fload 53
      // 3ed: fload 54
      // 3ef: fload 42
      // 3f1: bipush 16
      // 3f3: anewarray 4
      // 3f6: dup_x1
      // 3f7: swap
      // 3f8: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 3fb: bipush 15
      // 3fd: swap
      // 3fe: aastore
      // 3ff: dup_x1
      // 400: swap
      // 401: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 404: bipush 14
      // 406: swap
      // 407: aastore
      // 408: dup_x1
      // 409: swap
      // 40a: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 40d: bipush 13
      // 40f: swap
      // 410: aastore
      // 411: dup_x1
      // 412: swap
      // 413: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 416: bipush 12
      // 418: swap
      // 419: aastore
      // 41a: dup_x2
      // 41b: dup_x2
      // 41c: pop
      // 41d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 420: bipush 11
      // 422: swap
      // 423: aastore
      // 424: dup_x1
      // 425: swap
      // 426: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 429: bipush 10
      // 42b: swap
      // 42c: aastore
      // 42d: dup_x1
      // 42e: swap
      // 42f: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 432: bipush 9
      // 434: swap
      // 435: aastore
      // 436: dup_x1
      // 437: swap
      // 438: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 43b: bipush 8
      // 43d: swap
      // 43e: aastore
      // 43f: dup_x1
      // 440: swap
      // 441: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 444: bipush 7
      // 446: swap
      // 447: aastore
      // 448: dup_x1
      // 449: swap
      // 44a: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 44d: bipush 6
      // 44f: swap
      // 450: aastore
      // 451: dup_x1
      // 452: swap
      // 453: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 456: bipush 5
      // 457: swap
      // 458: aastore
      // 459: dup_x1
      // 45a: swap
      // 45b: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 45e: bipush 4
      // 45f: swap
      // 460: aastore
      // 461: dup_x1
      // 462: swap
      // 463: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 466: bipush 3
      // 467: swap
      // 468: aastore
      // 469: dup_x1
      // 46a: swap
      // 46b: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 46e: bipush 2
      // 46f: swap
      // 470: aastore
      // 471: dup_x2
      // 472: dup_x2
      // 473: pop
      // 474: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 477: bipush 1
      // 478: swap
      // 479: aastore
      // 47a: dup_x2
      // 47b: dup_x2
      // 47c: pop
      // 47d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 480: bipush 0
      // 481: swap
      // 482: aastore
      // 483: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42096 ]
      // 486: lload 16
      // 488: invokedynamic ï (Ljava/lang/Object;JJ)I bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48d: istore 64
      // 48f: dload 59
      // 491: dload 61
      // 493: fload 43
      // 495: fload 44
      // 497: fload 45
      // 499: fload 46
      // 49b: fload 47
      // 49d: fload 48
      // 49f: fload 49
      // 4a1: fload 50
      // 4a3: fload 51
      // 4a5: lload 26
      // 4a7: fload 52
      // 4a9: fload 53
      // 4ab: fload 54
      // 4ad: fload 42
      // 4af: bipush 16
      // 4b1: anewarray 4
      // 4b4: dup_x1
      // 4b5: swap
      // 4b6: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 4b9: bipush 15
      // 4bb: swap
      // 4bc: aastore
      // 4bd: dup_x1
      // 4be: swap
      // 4bf: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 4c2: bipush 14
      // 4c4: swap
      // 4c5: aastore
      // 4c6: dup_x1
      // 4c7: swap
      // 4c8: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 4cb: bipush 13
      // 4cd: swap
      // 4ce: aastore
      // 4cf: dup_x1
      // 4d0: swap
      // 4d1: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 4d4: bipush 12
      // 4d6: swap
      // 4d7: aastore
      // 4d8: dup_x2
      // 4d9: dup_x2
      // 4da: pop
      // 4db: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4de: bipush 11
      // 4e0: swap
      // 4e1: aastore
      // 4e2: dup_x1
      // 4e3: swap
      // 4e4: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 4e7: bipush 10
      // 4e9: swap
      // 4ea: aastore
      // 4eb: dup_x1
      // 4ec: swap
      // 4ed: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 4f0: bipush 9
      // 4f2: swap
      // 4f3: aastore
      // 4f4: dup_x1
      // 4f5: swap
      // 4f6: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 4f9: bipush 8
      // 4fb: swap
      // 4fc: aastore
      // 4fd: dup_x1
      // 4fe: swap
      // 4ff: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 502: bipush 7
      // 504: swap
      // 505: aastore
      // 506: dup_x1
      // 507: swap
      // 508: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 50b: bipush 6
      // 50d: swap
      // 50e: aastore
      // 50f: dup_x1
      // 510: swap
      // 511: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 514: bipush 5
      // 515: swap
      // 516: aastore
      // 517: dup_x1
      // 518: swap
      // 519: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 51c: bipush 4
      // 51d: swap
      // 51e: aastore
      // 51f: dup_x1
      // 520: swap
      // 521: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 524: bipush 3
      // 525: swap
      // 526: aastore
      // 527: dup_x1
      // 528: swap
      // 529: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 52c: bipush 2
      // 52d: swap
      // 52e: aastore
      // 52f: dup_x2
      // 530: dup_x2
      // 531: pop
      // 532: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 535: bipush 1
      // 536: swap
      // 537: aastore
      // 538: dup_x2
      // 539: dup_x2
      // 53a: pop
      // 53b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 53e: bipush 0
      // 53f: swap
      // 540: aastore
      // 541: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42097 ]
      // 544: lload 16
      // 546: invokedynamic ï (Ljava/lang/Object;JJ)I bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54b: istore 65
      // 54d: dload 59
      // 54f: dload 57
      // 551: fload 43
      // 553: fload 44
      // 555: fload 45
      // 557: fload 46
      // 559: fload 47
      // 55b: fload 48
      // 55d: fload 49
      // 55f: fload 50
      // 561: fload 51
      // 563: lload 26
      // 565: fload 52
      // 567: fload 53
      // 569: fload 54
      // 56b: fload 42
      // 56d: bipush 16
      // 56f: anewarray 4
      // 572: dup_x1
      // 573: swap
      // 574: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 577: bipush 15
      // 579: swap
      // 57a: aastore
      // 57b: dup_x1
      // 57c: swap
      // 57d: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 580: bipush 14
      // 582: swap
      // 583: aastore
      // 584: dup_x1
      // 585: swap
      // 586: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 589: bipush 13
      // 58b: swap
      // 58c: aastore
      // 58d: dup_x1
      // 58e: swap
      // 58f: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 592: bipush 12
      // 594: swap
      // 595: aastore
      // 596: dup_x2
      // 597: dup_x2
      // 598: pop
      // 599: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 59c: bipush 11
      // 59e: swap
      // 59f: aastore
      // 5a0: dup_x1
      // 5a1: swap
      // 5a2: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 5a5: bipush 10
      // 5a7: swap
      // 5a8: aastore
      // 5a9: dup_x1
      // 5aa: swap
      // 5ab: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 5ae: bipush 9
      // 5b0: swap
      // 5b1: aastore
      // 5b2: dup_x1
      // 5b3: swap
      // 5b4: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 5b7: bipush 8
      // 5b9: swap
      // 5ba: aastore
      // 5bb: dup_x1
      // 5bc: swap
      // 5bd: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 5c0: bipush 7
      // 5c2: swap
      // 5c3: aastore
      // 5c4: dup_x1
      // 5c5: swap
      // 5c6: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 5c9: bipush 6
      // 5cb: swap
      // 5cc: aastore
      // 5cd: dup_x1
      // 5ce: swap
      // 5cf: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 5d2: bipush 5
      // 5d3: swap
      // 5d4: aastore
      // 5d5: dup_x1
      // 5d6: swap
      // 5d7: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 5da: bipush 4
      // 5db: swap
      // 5dc: aastore
      // 5dd: dup_x1
      // 5de: swap
      // 5df: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 5e2: bipush 3
      // 5e3: swap
      // 5e4: aastore
      // 5e5: dup_x1
      // 5e6: swap
      // 5e7: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 5ea: bipush 2
      // 5eb: swap
      // 5ec: aastore
      // 5ed: dup_x2
      // 5ee: dup_x2
      // 5ef: pop
      // 5f0: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5f3: bipush 1
      // 5f4: swap
      // 5f5: aastore
      // 5f6: dup_x2
      // 5f7: dup_x2
      // 5f8: pop
      // 5f9: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5fc: bipush 0
      // 5fd: swap
      // 5fe: aastore
      // 5ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42098 ]
      // 602: lload 16
      // 604: invokedynamic ï (Ljava/lang/Object;JJ)I bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 609: istore 66
      // 60b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42099 ]
      // 60e: lload 16
      // 610: invokedynamic V (JJ)Ldev/krypton/9s; bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 615: iload 63
      // 617: iload 64
      // 619: iload 65
      // 61b: lload 34
      // 61d: iload 66
      // 61f: bipush 5
      // 620: anewarray 4
      // 623: dup_x1
      // 624: swap
      // 625: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 628: bipush 4
      // 629: swap
      // 62a: aastore
      // 62b: dup_x2
      // 62c: dup_x2
      // 62d: pop
      // 62e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 631: bipush 3
      // 632: swap
      // 633: aastore
      // 634: dup_x1
      // 635: swap
      // 636: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 639: bipush 2
      // 63a: swap
      // 63b: aastore
      // 63c: dup_x1
      // 63d: swap
      // 63e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 641: bipush 1
      // 642: swap
      // 643: aastore
      // 644: dup_x1
      // 645: swap
      // 646: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 649: bipush 0
      // 64a: swap
      // 64b: aastore
      // 64c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42100 ]
      // 64f: lload 16
      // 651: invokedynamic T (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 656: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42101 ]
      // 659: lload 16
      // 65b: invokedynamic V (JJ)I bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 660: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42102 ]
      // 663: lload 16
      // 665: lcmp
      // 666: ifle 70b
      // 669: iload 40
      // 66b: ifeq 70b
      // 66e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5024 ]
      // 671: lload 16
      // 673: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42103 ]
      // 676: lcmp
      // 677: ifgt 6f4
      // 67a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42104 ]
      // 67d: lload 16
      // 67f: lxor
      // 680: invokedynamic w (IJ)I bsm=dev/krypton/6r.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 685: if_icmpge 6df
      // 688: goto 68f
      // 68b: invokestatic dev/krypton/6r.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 68e: athrow
      // 68f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42105 ]
      // 692: lload 16
      // 694: invokedynamic V (JJ)I bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 699: bipush 4
      // 69a: imul
      // 69b: istore 67
      // 69d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42106 ]
      // 6a0: lload 16
      // 6a2: invokedynamic V (JJ)[D bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a7: iload 67
      // 6a9: dload 55
      // 6ab: dastore
      // 6ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42107 ]
      // 6af: lload 16
      // 6b1: invokedynamic V (JJ)[D bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b6: iload 67
      // 6b8: bipush 1
      // 6b9: iadd
      // 6ba: dload 57
      // 6bc: dastore
      // 6bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42108 ]
      // 6c0: lload 16
      // 6c2: invokedynamic V (JJ)[D bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c7: iload 67
      // 6c9: bipush 2
      // 6ca: iadd
      // 6cb: dload 59
      // 6cd: dastore
      // 6ce: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42109 ]
      // 6d1: lload 16
      // 6d3: invokedynamic V (JJ)[D bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d8: iload 67
      // 6da: bipush 3
      // 6db: iadd
      // 6dc: dload 61
      // 6de: dastore
      // 6df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42110 ]
      // 6e2: lload 16
      // 6e4: invokedynamic V (JJ)I bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e9: lload 16
      // 6eb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42111 ]
      // 6ee: lcmp
      // 6ef: ifgt 77a
      // 6f2: iload 40
      // 6f4: ifeq 77a
      // 6f7: dup
      // 6f8: bipush 1
      // 6f9: iadd
      // 6fa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42112 ]
      // 6fd: lload 16
      // 6ff: invokedynamic ù (IJJ)V bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 704: goto 70b
      // 707: invokestatic dev/krypton/6r.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 70a: athrow
      // 70b: ifne 758
      // 70e: dload 55
      // 710: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42113 ]
      // 713: lload 16
      // 715: invokedynamic ù (DJJ)V bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71a: iload 40
      // 71c: dload 57
      // 71e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42114 ]
      // 721: lload 16
      // 723: invokedynamic ù (DJJ)V bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 728: dload 59
      // 72a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42115 ]
      // 72d: lload 16
      // 72f: invokedynamic ù (DJJ)V bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 734: dload 61
      // 736: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42116 ]
      // 739: lload 16
      // 73b: invokedynamic ù (DJJ)V bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 740: ifne 82f
      // 743: goto 74a
      // 746: invokestatic dev/krypton/6r.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 749: athrow
      // 74a: bipush 5
      // 74b: anewarray 407
      // 74e: invokestatic dev/krypton/0Z.7 ([Ljava/lang/String;)V
      // 751: goto 758
      // 754: invokestatic dev/krypton/6r.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 757: athrow
      // 758: dload 55
      // 75a: lload 16
      // 75c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42117 ]
      // 75f: lcmp
      // 760: ifge 792
      // 763: iload 40
      // 765: ifeq 792
      // 768: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42118 ]
      // 76b: lload 16
      // 76d: invokedynamic V (JJ)D bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 772: dcmpg
      // 773: goto 77a
      // 776: invokestatic dev/krypton/6r.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 779: athrow
      // 77a: ifge 790
      // 77d: dload 55
      // 77f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42119 ]
      // 782: lload 16
      // 784: invokedynamic ù (DJJ)V bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 789: goto 790
      // 78c: invokestatic dev/krypton/6r.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 78f: athrow
      // 790: dload 57
      // 792: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42120 ]
      // 795: lload 16
      // 797: invokedynamic V (JJ)D bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42121 ]
      // 79f: lload 16
      // 7a1: lcmp
      // 7a2: ifle 7e9
      // 7a5: iload 40
      // 7a7: ifeq 7e9
      // 7aa: dcmpg
      // 7ab: ifge 7c8
      // 7ae: goto 7b5
      // 7b1: invokestatic dev/krypton/6r.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7b4: athrow
      // 7b5: dload 57
      // 7b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42122 ]
      // 7ba: lload 16
      // 7bc: invokedynamic ù (DJJ)V bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c1: goto 7c8
      // 7c4: invokestatic dev/krypton/6r.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7c7: athrow
      // 7c8: dload 59
      // 7ca: lload 16
      // 7cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42123 ]
      // 7cf: lcmp
      // 7d0: ifgt 802
      // 7d3: iload 40
      // 7d5: ifeq 802
      // 7d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42124 ]
      // 7db: lload 16
      // 7dd: invokedynamic V (JJ)D bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e2: goto 7e9
      // 7e5: invokestatic dev/krypton/6r.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7e8: athrow
      // 7e9: dcmpl
      // 7ea: ifle 800
      // 7ed: dload 59
      // 7ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42125 ]
      // 7f2: lload 16
      // 7f4: invokedynamic ù (DJJ)V bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f9: goto 800
      // 7fc: invokestatic dev/krypton/6r.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7ff: athrow
      // 800: dload 61
      // 802: iload 40
      // 804: ifeq 825
      // 807: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42126 ]
      // 80a: lload 16
      // 80c: invokedynamic V (JJ)D bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 811: dcmpl
      // 812: ifle 82f
      // 815: goto 81c
      // 818: invokestatic dev/krypton/6r.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 81b: athrow
      // 81c: dload 61
      // 81e: goto 825
      // 821: invokestatic dev/krypton/6r.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 824: athrow
      // 825: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42127 ]
      // 828: lload 16
      // 82a: invokedynamic ù (DJJ)V bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82f: return
   }

   private static int _/* $VF was: 8*/(Object[] var0) {
      float var15 = (Float)var0[2];
      float var5 = (Float)var0[6];
      float var16 = (Float)var0[10];
      float var3 = (Float)var0[15];
      double var7 = (Double)var0[0];
      float var19 = (Float)var0[8];
      float var17 = (Float)var0[13];
      float var11 = (Float)var0[9];
      long var12 = (Long)var0[11];
      float var2 = (Float)var0[5];
      float var14 = (Float)var0[4];
      float var4 = (Float)var0[3];
      float var1 = (Float)var0[12];
      float var6 = (Float)var0[7];
      double var9 = (Double)var0[1];
      float var18 = (Float)var0[14];
      var12 = a ^ var12;
      long var20 = (var12 ^ (long)Constants.cl<"c",42128>()) & (long)Constants.cl<"c",42129>();
      long var22 = (var12 ^ (long)Constants.cl<"c",42130>()) & (long)Constants.cl<"c",42131>();
      long var24 = (var12 ^ (long)Constants.cl<"c",42132>()) & (long)Constants.cl<"c",42133>();
      long var26 = (var12 ^ (long)Constants.cl<"c",42134>()) & (long)Constants.cl<"c",42135>();
      9s var10000 = c<"V">((long)Constants.cl<"c",42136>(), var12);
      Object[] var10005 = new Object[]{null, null, var20};
      var10005[1] = var9;
      var10005[0] = var7;
      var10000 = c<"T">(var10000, var10005, (long)Constants.cl<"c",42137>(), var12);
      Object[] var10007 = new Object[]{null, null, null, null, var2};
      var10007[3] = var14;
      var10007[2] = var24;
      var10007[1] = var4;
      var10007[0] = var15;
      var10000 = c<"T">(var10000, var10007, (long)Constants.cl<"c",42138>(), var12);
      var10007 = new Object[]{null, null, null, null, var11};
      var10007[3] = var19;
      var10007[2] = var24;
      var10007[1] = var6;
      var10007[0] = var5;
      var10000 = c<"T">(var10000, var10007, (long)Constants.cl<"c",42139>(), var12);
      var10007 = new Object[]{null, null, null, null, var18};
      var10007[3] = var17;
      var10007[2] = var24;
      var10007[1] = var1;
      var10007[0] = var16;
      var10000 = c<"T">(var10000, var10007, (long)Constants.cl<"c",42140>(), var12);
      Object[] var10004 = new Object[]{null, var3};
      var10004[0] = var26;
      return c<"T">(c<"T">(var10000, var10004, (long)Constants.cl<"c",42141>(), var12), new Object[]{var22}, (long)Constants.cl<"c",42142>(), var12);
   }

   public static void _/* $VF was: 3*/(Object[] param0) {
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
      // 00c: getstatic dev/krypton/6r.a J
      // 00f: lload 1
      // 010: lxor
      // 011: lstore 1
      // 012: lload 1
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42143 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42144 ]
      // 01b: land
      // 01c: lstore 3
      // 01d: dup2
      // 01e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42145 ]
      // 021: lxor
      // 022: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42146 ]
      // 025: land
      // 026: lstore 5
      // 028: dup2
      // 029: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42147 ]
      // 02c: lxor
      // 02d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42148 ]
      // 030: land
      // 031: lstore 7
      // 033: dup2
      // 034: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42149 ]
      // 037: lxor
      // 038: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42150 ]
      // 03b: land
      // 03c: lstore 9
      // 03e: dup2
      // 03f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42151 ]
      // 042: lxor
      // 043: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42152 ]
      // 046: land
      // 047: lstore 11
      // 049: dup2
      // 04a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42153 ]
      // 04d: lxor
      // 04e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42154 ]
      // 051: land
      // 052: lstore 13
      // 054: dup2
      // 055: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42155 ]
      // 058: lxor
      // 059: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42156 ]
      // 05c: land
      // 05d: lstore 15
      // 05f: dup2
      // 060: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42157 ]
      // 063: lxor
      // 064: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42158 ]
      // 067: land
      // 068: lstore 17
      // 06a: dup2
      // 06b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42159 ]
      // 06e: lxor
      // 06f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42160 ]
      // 072: land
      // 073: lstore 19
      // 075: dup2
      // 076: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42161 ]
      // 079: lxor
      // 07a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42162 ]
      // 07d: land
      // 07e: lstore 21
      // 080: dup2
      // 081: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42163 ]
      // 084: lxor
      // 085: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42164 ]
      // 088: land
      // 089: lstore 23
      // 08b: dup2
      // 08c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42165 ]
      // 08f: lxor
      // 090: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42166 ]
      // 093: land
      // 094: lstore 25
      // 096: dup2
      // 097: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42167 ]
      // 09a: lxor
      // 09b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42168 ]
      // 09e: land
      // 09f: lstore 27
      // 0a1: dup2
      // 0a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42169 ]
      // 0a5: lxor
      // 0a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42170 ]
      // 0a9: land
      // 0aa: lstore 29
      // 0ac: dup2
      // 0ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42171 ]
      // 0b0: lxor
      // 0b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42172 ]
      // 0b4: land
      // 0b5: lstore 31
      // 0b7: pop2
      // 0b8: invokestatic dev/krypton/7H.5 ()Z
      // 0bb: istore 33
      // 0bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42173 ]
      // 0c0: lload 1
      // 0c1: invokedynamic V (JJ)I bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: iload 33
      // 0c8: ifne 0d7
      // 0cb: ifne 0d6
      // 0ce: goto 0d5
      // 0d1: invokestatic dev/krypton/6r.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d4: athrow
      // 0d5: return
      // 0d6: bipush 0
      // 0d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42174 ]
      // 0da: lload 1
      // 0db: invokedynamic ù (IJJ)V bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: lload 21
      // 0e2: bipush 1
      // 0e3: anewarray 4
      // 0e6: dup_x2
      // 0e7: dup_x2
      // 0e8: pop
      // 0e9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ec: bipush 0
      // 0ed: swap
      // 0ee: aastore
      // 0ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42175 ]
      // 0f2: lload 1
      // 0f3: invokedynamic ï (Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/textures/GpuTextureView; bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: astore 34
      // 0fa: aload 34
      // 0fc: iload 33
      // 0fe: ifne 12a
      // 101: ifnonnull 12c
      // 104: goto 10b
      // 107: invokestatic dev/krypton/6r.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 10a: athrow
      // 10b: lload 23
      // 10d: bipush 1
      // 10e: anewarray 4
      // 111: dup_x2
      // 112: dup_x2
      // 113: pop
      // 114: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 117: bipush 0
      // 118: swap
      // 119: aastore
      // 11a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42176 ]
      // 11d: lload 1
      // 11e: invokedynamic ï (Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/textures/GpuTextureView; bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: goto 12a
      // 126: invokestatic dev/krypton/6r.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 129: athrow
      // 12a: astore 34
      // 12c: lload 29
      // 12e: bipush 1
      // 12f: anewarray 4
      // 132: dup_x2
      // 133: dup_x2
      // 134: pop
      // 135: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 138: bipush 0
      // 139: swap
      // 13a: aastore
      // 13b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42177 ]
      // 13e: lload 1
      // 13f: invokedynamic ï (Ljava/lang/Object;JJ)D bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: dstore 35
      // 146: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42178 ]
      // 149: lload 1
      // 14a: invokedynamic V (JJ)Ldev/krypton/6E; bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42179 ]
      // 152: lload 1
      // 153: invokedynamic V (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42180 ]
      // 15b: lload 1
      // 15c: invokedynamic T (Ljava/lang/Object;JJ)Lnet/minecraft/class_276; bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42181 ]
      // 164: lload 1
      // 165: invokedynamic Z (Ljava/lang/Object;JJ)I bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16a: i2d
      // 16b: dload 35
      // 16d: ddiv
      // 16e: d2f
      // 16f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42182 ]
      // 172: lload 1
      // 173: invokedynamic Ç (Ljava/lang/Object;FJJ)V bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42183 ]
      // 17b: lload 1
      // 17c: invokedynamic V (JJ)Ldev/krypton/6E; bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42184 ]
      // 184: lload 1
      // 185: invokedynamic V (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42185 ]
      // 18d: lload 1
      // 18e: invokedynamic T (Ljava/lang/Object;JJ)Lnet/minecraft/class_276; bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 193: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42186 ]
      // 196: lload 1
      // 197: invokedynamic Z (Ljava/lang/Object;JJ)I bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19c: i2d
      // 19d: dload 35
      // 19f: ddiv
      // 1a0: d2f
      // 1a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42187 ]
      // 1a4: lload 1
      // 1a5: invokedynamic Ç (Ljava/lang/Object;FJJ)V bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42188 ]
      // 1ad: lload 1
      // 1ae: invokedynamic V (JJ)Ldev/krypton/6E; bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b3: lload 3
      // 1b4: bipush 1
      // 1b5: anewarray 4
      // 1b8: dup_x2
      // 1b9: dup_x2
      // 1ba: pop
      // 1bb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1be: bipush 0
      // 1bf: swap
      // 1c0: aastore
      // 1c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42189 ]
      // 1c4: lload 1
      // 1c5: invokedynamic ï (Ljava/lang/Object;JJ)F bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42190 ]
      // 1cd: lload 1
      // 1ce: invokedynamic Ç (Ljava/lang/Object;FJJ)V bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42191 ]
      // 1d6: lload 1
      // 1d7: invokedynamic V (JJ)Ldev/krypton/6E; bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dc: lload 27
      // 1de: bipush 1
      // 1df: anewarray 4
      // 1e2: dup_x2
      // 1e3: dup_x2
      // 1e4: pop
      // 1e5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1e8: bipush 0
      // 1e9: swap
      // 1ea: aastore
      // 1eb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42192 ]
      // 1ee: lload 1
      // 1ef: invokedynamic ï (Ljava/lang/Object;JJ)F bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42193 ]
      // 1f7: lload 1
      // 1f8: invokedynamic Ç (Ljava/lang/Object;FJJ)V bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42194 ]
      // 200: lload 1
      // 201: invokedynamic V (JJ)Ldev/krypton/6E; bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 206: lload 7
      // 208: bipush 1
      // 209: anewarray 4
      // 20c: dup_x2
      // 20d: dup_x2
      // 20e: pop
      // 20f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 212: bipush 0
      // 213: swap
      // 214: aastore
      // 215: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42195 ]
      // 218: lload 1
      // 219: invokedynamic ï (Ljava/lang/Object;JJ)F bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42196 ]
      // 221: lload 1
      // 222: invokedynamic Ç (Ljava/lang/Object;FJJ)V bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 227: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42197 ]
      // 22a: lload 1
      // 22b: invokedynamic V (JJ)Ldev/krypton/6E; bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 230: lload 5
      // 232: bipush 1
      // 233: anewarray 4
      // 236: dup_x2
      // 237: dup_x2
      // 238: pop
      // 239: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 23c: bipush 0
      // 23d: swap
      // 23e: aastore
      // 23f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42198 ]
      // 242: lload 1
      // 243: invokedynamic ï (Ljava/lang/Object;JJ)F bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 248: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42199 ]
      // 24b: lload 1
      // 24c: invokedynamic Ç (Ljava/lang/Object;FJJ)V bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 251: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42200 ]
      // 254: lload 1
      // 255: invokedynamic V (JJ)Lnet/minecraft/class_11280; bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42201 ]
      // 25d: lload 1
      // 25e: invokedynamic V (JJ)Ldev/krypton/6E; bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 263: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42202 ]
      // 266: lload 1
      // 267: invokedynamic T (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/buffers/GpuBufferSlice; bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26c: astore 37
      // 26e: lload 9
      // 270: bipush 1
      // 271: anewarray 4
      // 274: dup_x2
      // 275: dup_x2
      // 276: pop
      // 277: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 27a: bipush 0
      // 27b: swap
      // 27c: aastore
      // 27d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42203 ]
      // 280: lload 1
      // 281: invokedynamic ï (Ljava/lang/Object;JJ)Ldev/krypton/4k; bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 286: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42204 ]
      // 289: lload 1
      // 28a: invokedynamic V (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42205 ]
      // 292: lload 1
      // 293: invokedynamic T (Ljava/lang/Object;JJ)Lnet/minecraft/class_276; bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 298: lload 17
      // 29a: dup2_x1
      // 29b: pop2
      // 29c: bipush 2
      // 29d: anewarray 4
      // 2a0: dup_x1
      // 2a1: swap
      // 2a2: bipush 1
      // 2a3: swap
      // 2a4: aastore
      // 2a5: dup_x2
      // 2a6: dup_x2
      // 2a7: pop
      // 2a8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2ab: bipush 0
      // 2ac: swap
      // 2ad: aastore
      // 2ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42206 ]
      // 2b1: lload 1
      // 2b2: invokedynamic T (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/4k; bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b7: lload 11
      // 2b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42207 ]
      // 2bc: lload 1
      // 2bd: invokedynamic V (JJ)Lcom/mojang/blaze3d/pipeline/RenderPipeline; bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c2: bipush 2
      // 2c3: anewarray 4
      // 2c6: dup_x1
      // 2c7: swap
      // 2c8: bipush 1
      // 2c9: swap
      // 2ca: aastore
      // 2cb: dup_x2
      // 2cc: dup_x2
      // 2cd: pop
      // 2ce: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2d1: bipush 0
      // 2d2: swap
      // 2d3: aastore
      // 2d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42208 ]
      // 2d7: lload 1
      // 2d8: invokedynamic T (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/4k; bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2dd: lload 25
      // 2df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42209 ]
      // 2e2: lload 1
      // 2e3: invokedynamic V (JJ)Ldev/krypton/9s; bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e8: bipush 2
      // 2e9: anewarray 4
      // 2ec: dup_x1
      // 2ed: swap
      // 2ee: bipush 1
      // 2ef: swap
      // 2f0: aastore
      // 2f1: dup_x2
      // 2f2: dup_x2
      // 2f3: pop
      // 2f4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2f7: bipush 0
      // 2f8: swap
      // 2f9: aastore
      // 2fa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42210 ]
      // 2fd: lload 1
      // 2fe: invokedynamic T (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/4k; bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 303: lload 19
      // 305: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5025 ]
      // 308: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42211 ]
      // 30b: lload 1
      // 30c: lxor
      // 30d: invokedynamic b (IJ)Ljava/lang/String; bsm=dev/krypton/6r.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 312: aload 37
      // 314: bipush 3
      // 315: anewarray 4
      // 318: dup_x1
      // 319: swap
      // 31a: bipush 2
      // 31b: swap
      // 31c: aastore
      // 31d: dup_x1
      // 31e: swap
      // 31f: bipush 1
      // 320: swap
      // 321: aastore
      // 322: dup_x2
      // 323: dup_x2
      // 324: pop
      // 325: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 328: bipush 0
      // 329: swap
      // 32a: aastore
      // 32b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42212 ]
      // 32e: lload 1
      // 32f: invokedynamic T (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/4k; bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 334: lload 15
      // 336: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5026 ]
      // 339: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42213 ]
      // 33c: lload 1
      // 33d: lxor
      // 33e: invokedynamic b (IJ)Ljava/lang/String; bsm=dev/krypton/6r.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 343: aload 34
      // 345: lload 31
      // 347: bipush 1
      // 348: anewarray 4
      // 34b: dup_x2
      // 34c: dup_x2
      // 34d: pop
      // 34e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 351: bipush 0
      // 352: swap
      // 353: aastore
      // 354: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42214 ]
      // 357: lload 1
      // 358: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_12137; bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35d: bipush 4
      // 35e: anewarray 4
      // 361: dup_x1
      // 362: swap
      // 363: bipush 3
      // 364: swap
      // 365: aastore
      // 366: dup_x1
      // 367: swap
      // 368: bipush 2
      // 369: swap
      // 36a: aastore
      // 36b: dup_x1
      // 36c: swap
      // 36d: bipush 1
      // 36e: swap
      // 36f: aastore
      // 370: dup_x2
      // 371: dup_x2
      // 372: pop
      // 373: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 376: bipush 0
      // 377: swap
      // 378: aastore
      // 379: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42215 ]
      // 37c: lload 1
      // 37d: invokedynamic T (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/4k; bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 382: lload 13
      // 384: bipush 1
      // 385: anewarray 4
      // 388: dup_x2
      // 389: dup_x2
      // 38a: pop
      // 38b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 38e: bipush 0
      // 38f: swap
      // 390: aastore
      // 391: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42216 ]
      // 394: lload 1
      // 395: invokedynamic T (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6r.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39a: return
   }

   static {
      long var25 = a ^ 89828549360160L;
      a();
      Cipher var16;
      Cipher var10000 = var16 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var25 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var17 = 1; var17 < 8; var17++) {
         var10003[var17] = (byte)(var25 << var17 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var23 = new String[3];
      int var21 = 0;
      String var20 = "ÆCós´G¹ÝÉ\u0084Ä\u0090S\u0082\u0002\u001b:\u0002c\u008e\u001e\u0013\u008cô¸V\u001b\u00ad'\u001cJ| \u0005A\u0018ì\u008e\u009aI\u000fp\u000e'VÈ\u0005Ê\u0015§\u0016û{ø2l Oo©«\u001f\u0014yL8Ïç\u0083²KGÔ\u0083\u0091\u00154àØ%Ba¿{\"\u001f,\nf\u000b\u009fÝz&\u0005\u0004%hè\u00054/\u001e4Ö\u0000·\u0081Ægeà5¥ý-{ð\u001eâ©»";
      int var22 = "ÆCós´G¹ÝÉ\u0084Ä\u0090S\u0082\u0002\u001b:\u0002c\u008e\u001e\u0013\u008cô¸V\u001b\u00ad'\u001cJ| \u0005A\u0018ì\u008e\u009aI\u000fp\u000e'VÈ\u0005Ê\u0015§\u0016û{ø2l Oo©«\u001f\u0014yL8Ïç\u0083²KGÔ\u0083\u0091\u00154àØ%Ba¿{\"\u001f,\nf\u000b\u009fÝz&\u0005\u0004%hè\u00054/\u001e4Ö\u0000·\u0081Ægeà5¥ý-{ð\u001eâ©»"
         .length();
      char var19 = ' ';
      int var18 = -1;

      while (true) {
         byte[] var24 = var16.doFinal(var20.substring(++var18, var18 + var19).getBytes("ISO-8859-1"));
         String var37 = a(var24).intern();
         int var10001 = -1;
         var23[var21++] = var37;
         if ((var18 += var19) >= var22) {
            b = var23;
            c = new String[3];
            g = new HashMap(13);
            Cipher var5;
            var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var25 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var6 = 1; var6 < 8; var6++) {
               var10003[var6] = (byte)(var25 << var6 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var11 = new long[6];
            int var8 = 0;
            String var9 = "Ñm]\u009d\u0080·°ç7\u0099¯3^c\u001a¸\u009b!a{\u000f\u001c\u0017\u000b¶!áQî¸dN";
            int var10 = "Ñm]\u009d\u0080·°ç7\u0099¯3^c\u001a¸\u009b!a{\u000f\u001c\u0017\u000b¶!áQî¸dN".length();
            byte var7 = 0;

            label42:
            while (true) {
               var10001 = var7;
               var7 += 8;
               byte[] var12 = var9.substring(var10001, var7).getBytes("ISO-8859-1");
               long[] var30 = var11;
               var10001 = var8++;
               long var40 = (var12[0] & 255L) << 56
                  | (var12[1] & 255L) << 48
                  | (var12[2] & 255L) << 40
                  | (var12[3] & 255L) << 32
                  | (var12[4] & 255L) << 24
                  | (var12[5] & 255L) << 16
                  | (var12[6] & 255L) << 8
                  | var12[7] & 255L;
               byte var45 = -1;

               while (true) {
                  long var13 = var40;
                  byte[] var15 = var5.doFinal(
                     new byte[]{
                        (byte)(var13 >>> 56),
                        (byte)(var13 >>> 48),
                        (byte)(var13 >>> 40),
                        (byte)(var13 >>> 32),
                        (byte)(var13 >>> 24),
                        (byte)(var13 >>> 16),
                        (byte)(var13 >>> 8),
                        (byte)var13
                     }
                  );
                  long var48 = (var15[0] & 255L) << 56
                     | (var15[1] & 255L) << 48
                     | (var15[2] & 255L) << 40
                     | (var15[3] & 255L) << 32
                     | (var15[4] & 255L) << 24
                     | (var15[5] & 255L) << 16
                     | (var15[6] & 255L) << 8
                     | var15[7] & 255L;
                  switch (var45) {
                     case 0:
                        var30[var10001] = var48;
                        if (var7 >= var10) {
                           e = var11;
                           f = new Integer[6];
                           5 = b<"w">(27886, var25 ^ 8148454995959855792L);
                           Cipher var0;
                           var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                           var10002 = SecretKeyFactory.getInstance("DES");
                           var10003 = new byte[]{(byte)(var25 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                           for (int var1 = 1; var1 < 8; var1++) {
                              var10003[var1] = (byte)(var25 << var1 * 8 >>> 56);
                           }

                           var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                           long var2 = -8498597546886681330L;
                           byte[] var4 = var0.doFinal(
                              new byte[]{
                                 (byte)(var2 >>> 56),
                                 (byte)(var2 >>> 48),
                                 (byte)(var2 >>> 40),
                                 (byte)(var2 >>> 32),
                                 (byte)(var2 >>> 24),
                                 (byte)(var2 >>> 16),
                                 (byte)(var2 >>> 8),
                                 (byte)var2
                              }
                           );
                           long var43 = (var4[0] & 255L) << 56
                              | (var4[1] & 255L) << 48
                              | (var4[2] & 255L) << 40
                              | (var4[3] & 255L) << 32
                              | (var4[4] & 255L) << 24
                              | (var4[5] & 255L) << 16
                              | (var4[6] & 255L) << 8
                              | var4[7] & 255L;
                           byte var36 = -1;
                           h = var43;
                           0O = c<"T">(
                              c<"T">(c<"T">(new Std140SizeCalculator(), -1207267690830517539L, var25), -1207267690830517539L, var25),
                              -1207921088517327740L,
                              var25
                           );
                           4 = new 6E();
                           9 = new class_11280(
                              a<"b">(16160, 1438840936718483132L ^ var25), c<"V">(-1211176174776866887L, var25), b<"w">(1242, 3831647207513117315L ^ var25)
                           );
                           3 = new double[b<"w">(14798, 3181401577268080530L ^ var25)];
                           return;
                        }
                        break;
                     default:
                        var30[var10001] = var48;
                        if (var7 < var10) {
                           continue label42;
                        }

                        var9 = ",i\u0015´o>Gá\u008d'*³ÖA\u0003Á";
                        var10 = ",i\u0015´o>Gá\u008d'*³ÖA\u0003Á".length();
                        var7 = 0;
                  }

                  byte var35 = var7;
                  var7 += 8;
                  var12 = var9.substring(var35, var7).getBytes("ISO-8859-1");
                  var30 = var11;
                  var10001 = var8++;
                  var40 = (var12[0] & 255L) << 56
                     | (var12[1] & 255L) << 48
                     | (var12[2] & 255L) << 40
                     | (var12[3] & 255L) << 32
                     | (var12[4] & 255L) << 24
                     | (var12[5] & 255L) << 16
                     | (var12[6] & 255L) << 8
                     | var12[7] & 255L;
                  var45 = 0;
               }
            }
         }

         var19 = var20.charAt(var18);
      }
   }

   private static 2Q a(2Q var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = (int)Constants.ci<"c",5027>() & var0[var4]) < 192) {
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
      int var5 = var0 ^ (int)(var1 & (long)Constants.cl<"c",42217>()) ^ (int)Constants.ci<"c",5028>();
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])d.get(var3);
            if (var4 == null) {
               var4 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",25137>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",25138>()),
                  new IvParameterSpec(new byte[8])
               };
               d.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException((String)Constants.cs<"c",25139>(), var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = b[var5].getBytes((String)Constants.cs<"c",25140>());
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
            (String)Constants.cs<"c",25141>() + (String)Constants.cs<"c",25142>() + var1 + (String)Constants.cs<"c",25143>() + var2.toString(), var5
         );
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",42218>()) ^ (int)Constants.ci<"c",5029>();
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
                  Cipher.getInstance((String)Constants.cs<"c",25144>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",25145>()),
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
            throw new RuntimeException((String)Constants.cs<"c",25146>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",5030>()) << 24
            | (var10[5] & (int)Constants.ci<"c",5031>()) << 16
            | (var10[6] & (int)Constants.ci<"c",5032>()) << 8
            | var10[7] & (int)Constants.ci<"c",5033>();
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
            (String)Constants.cs<"c",25147>() + (String)Constants.cs<"c",25148>() + var1 + (String)Constants.cs<"c",25149>() + var2.toString(), var5
         );
      }
   }

   private static int a(long var0, long var2) {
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
               case 0 -> 47;
               case 1 -> 40;
               case 2 -> 12;
               case 3 -> 39;
               case 4 -> 30;
               case 5 -> 57;
               case 6 -> 2;
               case 7 -> 3;
               case 8 -> 7;
               case 9 -> 24;
               case 10 -> 54;
               case 11 -> 49;
               case 12 -> 8;
               case 13 -> 33;
               case 14 -> 10;
               case 15 -> 51;
               case 16 -> 5;
               case 17 -> 29;
               case 18 -> 62;
               case 19 -> 23;
               case 20 -> 28;
               case 21 -> 32;
               case 22 -> 41;
               case 23 -> 35;
               case 24 -> 18;
               case 25 -> 21;
               case 26 -> 45;
               case 27 -> 42;
               case 28 -> 20;
               case 29 -> 9;
               case 30 -> 25;
               case 31 -> 48;
               case 32 -> 56;
               case 33 -> 0;
               case 34 -> 59;
               case 35 -> 34;
               case 36 -> 36;
               case 37 -> 50;
               case 38 -> 15;
               case 39 -> 38;
               case 40 -> 60;
               case 41 -> 44;
               case 42 -> 1;
               case 43 -> 14;
               case 44 -> 37;
               case 45 -> 19;
               case 46 -> 43;
               case 47 -> 58;
               case 48 -> 17;
               case 49 -> 11;
               case 50 -> 31;
               case 51 -> 63;
               case 52 -> 55;
               case 53 -> 46;
               case 54 -> 61;
               case 55 -> 22;
               case 56 -> 13;
               case 57 -> 53;
               case 58 -> 52;
               case 59 -> 6;
               case 60 -> 26;
               case 61 -> 4;
               case 62 -> 16;
               default -> 27;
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

   private static void a() {
      Object[] var10000 = i;
      i[0] = (String)Constants.cs<"c",25150>();
      var10000[1] = float.class;
      j[1] = (String)Constants.cs<"c",25151>();
      var10000[2] = (String)Constants.cs<"c",25152>();
      var10000[3] = int.class;
      j[3] = (String)Constants.cs<"c",25153>();
      var10000[4] = (String)Constants.cs<"c",25154>();
      var10000[5] = (String)Constants.cs<"c",25155>();
      var10000[6] = (String)Constants.cs<"c",25156>();
      var10000[7] = (String)Constants.cs<"c",25157>();
      var10000[8] = (String)Constants.cs<"c",25158>();
      var10000[9] = (String)Constants.cs<"c",25159>();
      var10000[10] = (String)Constants.cs<"c",25160>();
      var10000[11] = (String)Constants.cs<"c",25161>();
      var10000[12] = (String)Constants.cs<"c",25162>();
      var10000[13] = (String)Constants.cs<"c",25163>();
      var10000[14] = (String)Constants.cs<"c",25164>();
      var10000[15] = (String)Constants.cs<"c",25165>();
      var10000[16] = (String)Constants.cs<"c",25166>();
      var10000[17] = (String)Constants.cs<"c",25167>();
      var10000[18] = (String)Constants.cs<"c",25168>();
      var10000[19] = double.class;
      j[19] = (String)Constants.cs<"c",25169>();
      var10000[20] = (String)Constants.cs<"c",25170>();
      var10000[21] = (String)Constants.cs<"c",25171>();
      var10000[22] = (String)Constants.cs<"c",25172>();
      var10000[23] = (String)Constants.cs<"c",25173>();
      var10000[24] = (String)Constants.cs<"c",25174>();
      var10000[25] = (String)Constants.cs<"c",25175>();
      var10000[26] = void.class;
      j[26] = (String)Constants.cs<"c",25176>();
      var10000[27] = (String)Constants.cs<"c",25177>();
      var10000[28] = (String)Constants.cs<"c",25178>();
      var10000[29] = (String)Constants.cs<"c",25179>();
      var10000[30] = (String)Constants.cs<"c",25180>();
      var10000[31] = (String)Constants.cs<"c",25181>();
      var10000[32] = (String)Constants.cs<"c",25182>();
      var10000[33] = (String)Constants.cs<"c",25183>();
      var10000[34] = (String)Constants.cs<"c",25184>();
      var10000[35] = (String)Constants.cs<"c",25185>();
      var10000[36] = (String)Constants.cs<"c",25186>();
      var10000[37] = (String)Constants.cs<"c",25187>();
      var10000[38] = (String)Constants.cs<"c",25188>();
      var10000[39] = (String)Constants.cs<"c",25189>();
      var10000[40] = (String)Constants.cs<"c",25190>();
      var10000[41] = (String)Constants.cs<"c",25191>();
      var10000[42] = (String)Constants.cs<"c",25192>();
      var10000[43] = long.class;
      j[43] = (String)Constants.cs<"c",25193>();
      var10000[44] = (String)Constants.cs<"c",25194>();
      var10000[45] = (String)Constants.cs<"c",25195>();
      var10000[46] = boolean.class;
      j[46] = (String)Constants.cs<"c",25196>();
      var10000[47] = (String)Constants.cs<"c",25197>();
      var10000[48] = (String)Constants.cs<"c",25198>();
      var10000[49] = (String)Constants.cs<"c",25199>();
      var10000[50] = (String)Constants.cs<"c",25200>();
      var10000[51] = (String)Constants.cs<"c",25201>();
      var10000[52] = (String)Constants.cs<"c",25202>();
      var10000[53] = (String)Constants.cs<"c",25203>();
      var10000[54] = (String)Constants.cs<"c",25204>();
      var10000[55] = (String)Constants.cs<"c",25205>();
      var10000[56] = (String)Constants.cs<"c",25206>();
      var10000[57] = (String)Constants.cs<"c",25207>();
      var10000[58] = (String)Constants.cs<"c",25208>();
      var10000[59] = (String)Constants.cs<"c",25209>();
      var10000[60] = (String)Constants.cs<"c",25210>();
      var10000[61] = (String)Constants.cs<"c",25211>();
      var10000[62] = (String)Constants.cs<"c",25212>();
      var10000[63] = (String)Constants.cs<"c",25213>();
      var10000[64] = (String)Constants.cs<"c",25214>();
      var10000[65] = (String)Constants.cs<"c",25215>();
      var10000[66] = (String)Constants.cs<"c",25216>();
      var10000[67] = (String)Constants.cs<"c",25217>();
      var10000[68] = (String)Constants.cs<"c",25218>();
      var10000[69] = (String)Constants.cs<"c",25219>();
      var10000[70] = (String)Constants.cs<"c",25220>();
      var10000[71] = (String)Constants.cs<"c",25221>();
      var10000[72] = (String)Constants.cs<"c",25222>();
      var10000[73] = (String)Constants.cs<"c",25223>();
      var10000[74] = (String)Constants.cs<"c",25224>();
      var10000[75] = (String)Constants.cs<"c",25225>();
      var10000[76] = (String)Constants.cs<"c",25226>();
      var10000[77] = (String)Constants.cs<"c",25227>();
      var10000[78] = (String)Constants.cs<"c",25228>();
      var10000[79] = (String)Constants.cs<"c",25229>();
      var10000[80] = (String)Constants.cs<"c",25230>();
      var10000[81] = (String)Constants.cs<"c",25231>();
      var10000[82] = (String)Constants.cs<"c",25232>();
      var10000[83] = (String)Constants.cs<"c",25233>();
      var10000[84] = (String)Constants.cs<"c",25234>();
      var10000[85] = (String)Constants.cs<"c",25235>();
      var10000[86] = (String)Constants.cs<"c",25236>();
      var10000[87] = (String)Constants.cs<"c",25237>();
      var10000[88] = (String)Constants.cs<"c",25238>();
      var10000[89] = (String)Constants.cs<"c",25239>();
      var10000[90] = (String)Constants.cs<"c",25240>();
      var10000[91] = (String)Constants.cs<"c",25241>();
      var10000[92] = (String)Constants.cs<"c",25242>();
      var10000[93] = (String)Constants.cs<"c",25243>();
      var10000[94] = (String)Constants.cs<"c",25244>();
      var10000[95] = (String)Constants.cs<"c",25245>();
      var10000[96] = (String)Constants.cs<"c",25246>();
      var10000[97] = (String)Constants.cs<"c",25247>();
      var10000[98] = (String)Constants.cs<"c",25248>();
      var10000[99] = (String)Constants.cs<"c",25249>();
      var10000[100] = (String)Constants.cs<"c",25250>();
      var10000[101] = (String)Constants.cs<"c",25251>();
      var10000[102] = (String)Constants.cs<"c",25252>();
      var10000[103] = (String)Constants.cs<"c",25253>();
      var10000[104] = (String)Constants.cs<"c",25254>();
      var10000[105] = (String)Constants.cs<"c",25255>();
      var10000[106] = (String)Constants.cs<"c",25256>();
      var10000[107] = (String)Constants.cs<"c",25257>();
      var10000[108] = (String)Constants.cs<"c",25258>();
      var10000[109] = (String)Constants.cs<"c",25259>();
      var10000[110] = (String)Constants.cs<"c",25260>();
      var10000[111] = (String)Constants.cs<"c",25261>();
      var10000[112] = (String)Constants.cs<"c",25262>();
      var10000[113] = (String)Constants.cs<"c",25263>();
      var10000[114] = (String)Constants.cs<"c",25264>();
      var10000[115] = (String)Constants.cs<"c",25265>();
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = j[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               i[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     i[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",25266>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",25267>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",42219>(), 0L);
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = j[var4];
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
               i[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",25268>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",42220>(), 0L);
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
                     i[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",25269>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",25270>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",25271>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",42221>(), 0L);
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
         if (var8 != 'Z' && var8 != 199 && var8 != 'V' && var8 != 249) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'T') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 239) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'Z') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 199) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'V') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",25272>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",25273>()))
            .append((String)Constants.cs<"c",25274>())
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
            (String)Constants.cs<"c",25275>() + (String)Constants.cs<"c",25276>() + var1 + (String)Constants.cs<"c",25277>() + var2.toString(), var5
         );
      }
   }
}
