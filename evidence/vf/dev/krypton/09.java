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
import net.minecraft.class_243;
import org.joml.Vector3d;

public class 09 {
   private static String 1;
   private static final long a = dev.krypton.d.a(4774867288373319620L, 6985300258066501600L, MethodHandles.lookup().lookupClass()).a(8304045649303L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[48];
   private static final String[] f = new String[48];

   public static double _/* $VF was: 5*/(Object[] var0) {
      long var1 = (Long)var0[0];
      double var3 = (Double)var0[1];
      double var5 = (Double)var0[2];
      var1 = a ^ var1;
      return var5 * b<"Ì">(var3 / var5, (long)Constants.cl<"c",36>(), var1);
   }

   public static String _/* $VF was: 6*/(Object[] param0) {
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
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast java/lang/Double
      // 011: invokevirtual java/lang/Double.doubleValue ()D
      // 014: dstore 1
      // 015: dup
      // 016: bipush 2
      // 017: aaload
      // 018: checkcast java/lang/Long
      // 01b: invokevirtual java/lang/Long.longValue ()J
      // 01e: lstore 5
      // 020: pop
      // 021: getstatic dev/krypton/09.a J
      // 024: lload 5
      // 026: lxor
      // 027: lstore 5
      // 029: invokestatic dev/krypton/2J.3 ()[Ldev/krypton/0Z;
      // 02c: astore 7
      // 02e: dload 3
      // 02f: aload 7
      // 031: ifnull 071
      // 034: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 0 ]
      // 037: dcmpl
      // 038: iflt 070
      // 03b: goto 042
      // 03e: invokestatic dev/krypton/09.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 041: athrow
      // 042: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1 ]
      // 044: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37 ]
      // 047: lload 5
      // 049: lxor
      // 04a: invokedynamic x (IJ)Ljava/lang/String; bsm=dev/krypton/09.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: bipush 1
      // 050: anewarray 4
      // 053: dup
      // 054: bipush 0
      // 055: dload 1
      // 056: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38 ]
      // 059: lload 5
      // 05b: invokedynamic Ì (DJJ)Ljava/lang/Double; bsm=dev/krypton/09.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: aastore
      // 061: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39 ]
      // 064: lload 5
      // 066: invokedynamic Ì (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/09.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: areturn
      // 06c: invokestatic dev/krypton/09.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 06f: athrow
      // 070: dload 3
      // 071: aload 7
      // 073: ifnull 0b3
      // 076: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1 ]
      // 079: dcmpl
      // 07a: iflt 0b2
      // 07d: goto 084
      // 080: invokestatic dev/krypton/09.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 083: athrow
      // 084: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2 ]
      // 086: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40 ]
      // 089: lload 5
      // 08b: lxor
      // 08c: invokedynamic x (IJ)Ljava/lang/String; bsm=dev/krypton/09.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: bipush 1
      // 092: anewarray 4
      // 095: dup
      // 096: bipush 0
      // 097: dload 1
      // 098: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41 ]
      // 09b: lload 5
      // 09d: invokedynamic Ì (DJJ)Ljava/lang/Double; bsm=dev/krypton/09.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: aastore
      // 0a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42 ]
      // 0a6: lload 5
      // 0a8: invokedynamic Ì (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/09.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: areturn
      // 0ae: invokestatic dev/krypton/09.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 0b1: athrow
      // 0b2: dload 3
      // 0b3: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2 ]
      // 0b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43 ]
      // 0b9: lload 5
      // 0bb: lcmp
      // 0bc: ifle 116
      // 0bf: aload 7
      // 0c1: ifnull 116
      // 0c4: dcmpl
      // 0c5: iflt 0fd
      // 0c8: goto 0cf
      // 0cb: invokestatic dev/krypton/09.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 0ce: athrow
      // 0cf: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3 ]
      // 0d1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44 ]
      // 0d4: lload 5
      // 0d6: lxor
      // 0d7: invokedynamic x (IJ)Ljava/lang/String; bsm=dev/krypton/09.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: bipush 1
      // 0dd: anewarray 4
      // 0e0: dup
      // 0e1: bipush 0
      // 0e2: dload 1
      // 0e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45 ]
      // 0e6: lload 5
      // 0e8: invokedynamic Ì (DJJ)Ljava/lang/Double; bsm=dev/krypton/09.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: aastore
      // 0ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46 ]
      // 0f1: lload 5
      // 0f3: invokedynamic Ì (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/09.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: areturn
      // 0f9: invokestatic dev/krypton/09.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 0fc: athrow
      // 0fd: dload 3
      // 0fe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47 ]
      // 101: lload 5
      // 103: lcmp
      // 104: ifle 152
      // 107: aload 7
      // 109: ifnull 152
      // 10c: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 3 ]
      // 10f: goto 116
      // 112: invokestatic dev/krypton/09.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 115: athrow
      // 116: dcmpl
      // 117: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48 ]
      // 11a: lload 5
      // 11c: lcmp
      // 11d: ifle 125
      // 120: iflt 151
      // 123: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4 ]
      // 125: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 49 ]
      // 128: lload 5
      // 12a: lxor
      // 12b: invokedynamic x (IJ)Ljava/lang/String; bsm=dev/krypton/09.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: bipush 1
      // 131: anewarray 4
      // 134: dup
      // 135: bipush 0
      // 136: dload 1
      // 137: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 50 ]
      // 13a: lload 5
      // 13c: invokedynamic Ì (DJJ)Ljava/lang/Double; bsm=dev/krypton/09.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: aastore
      // 142: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 51 ]
      // 145: lload 5
      // 147: invokedynamic Ì (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/09.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: areturn
      // 14d: invokestatic dev/krypton/09.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 150: athrow
      // 151: dload 3
      // 152: aload 7
      // 154: ifnull 194
      // 157: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 4 ]
      // 15a: dcmpl
      // 15b: iflt 193
      // 15e: goto 165
      // 161: invokestatic dev/krypton/09.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 164: athrow
      // 165: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5 ]
      // 167: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 52 ]
      // 16a: lload 5
      // 16c: lxor
      // 16d: invokedynamic x (IJ)Ljava/lang/String; bsm=dev/krypton/09.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: bipush 1
      // 173: anewarray 4
      // 176: dup
      // 177: bipush 0
      // 178: dload 1
      // 179: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 53 ]
      // 17c: lload 5
      // 17e: invokedynamic Ì (DJJ)Ljava/lang/Double; bsm=dev/krypton/09.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 183: aastore
      // 184: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 54 ]
      // 187: lload 5
      // 189: invokedynamic Ì (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/09.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e: areturn
      // 18f: invokestatic dev/krypton/09.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 192: athrow
      // 193: dload 1
      // 194: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 55 ]
      // 197: lload 5
      // 199: invokedynamic Ì (DJJ)Ljava/lang/String; bsm=dev/krypton/09.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19e: areturn
   }

   public static double _/* $VF was: 7*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 2
      // 03: aaload
      // 04: checkcast java/lang/Double
      // 07: invokevirtual java/lang/Double.doubleValue ()D
      // 0a: dstore 4
      // 0c: dup
      // 0d: bipush 3
      // 0e: aaload
      // 0f: checkcast java/lang/Long
      // 12: invokevirtual java/lang/Long.longValue ()J
      // 15: lstore 6
      // 17: dup
      // 18: bipush 0
      // 19: aaload
      // 1a: checkcast java/lang/Float
      // 1d: invokevirtual java/lang/Float.floatValue ()F
      // 20: fstore 1
      // 21: dup
      // 22: bipush 1
      // 23: aaload
      // 24: checkcast java/lang/Double
      // 27: invokevirtual java/lang/Double.doubleValue ()D
      // 2a: dstore 2
      // 2b: pop
      // 2c: getstatic dev/krypton/09.a J
      // 2f: lload 6
      // 31: lxor
      // 32: lstore 6
      // 34: invokestatic dev/krypton/2J.3 ()[Ldev/krypton/0Z;
      // 37: astore 8
      // 39: dload 4
      // 3b: dload 2
      // 3c: dsub
      // 3d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 56 ]
      // 40: lload 6
      // 42: invokedynamic Ì (DJJ)D bsm=dev/krypton/09.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: fload 1
      // 48: f2d
      // 49: dmul
      // 4a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 57 ]
      // 4d: lload 6
      // 4f: invokedynamic Ì (DJJ)D bsm=dev/krypton/09.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: d2i
      // 55: istore 9
      // 57: dload 2
      // 58: aload 8
      // 5a: ifnull 9a
      // 5d: dload 4
      // 5f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 58 ]
      // 62: lload 6
      // 64: lcmp
      // 65: ifle 90
      // 68: dcmpg
      // 69: ifge 89
      // 6c: goto 73
      // 6f: invokestatic dev/krypton/09.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 72: athrow
      // 73: dload 2
      // 74: iload 9
      // 76: i2d
      // 77: dadd
      // 78: dload 4
      // 7a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 59 ]
      // 7d: lload 6
      // 7f: invokedynamic Ì (DDJJ)D bsm=dev/krypton/09.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: dreturn
      // 85: invokestatic dev/krypton/09.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 88: athrow
      // 89: dload 2
      // 8a: iload 9
      // 8c: i2d
      // 8d: dsub
      // 8e: dload 4
      // 90: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 60 ]
      // 93: lload 6
      // 95: invokedynamic Ì (DDJJ)D bsm=dev/krypton/09.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a: dreturn
   }

   public static double _/* $VF was: 4*/(Object[] var0) {
      double var1 = (Double)var0[0];
      double var3 = (Double)var0[1];
      double var5 = (Double)var0[2];
      return var3 + (var5 - var3) * var1;
   }

   public static double _/* $VF was: 3*/(Object[] var0) {
      long var5 = (Long)var0[2];
      double var7 = (Double)var0[3];
      double var3 = (Double)var0[1];
      double var1 = (Double)var0[0];
      var5 = a ^ var5;
      long var9 = (var5 ^ (long)Constants.cl<"c",61>()) & (long)Constants.cl<"c",62>();
      double var10002 = (double)Constants.cd<"c",5>();
      Object[] var10005 = new Object[]{null, null, null, (double)Constants.cd<"c",6>()};
      var10005[2] = var10002;
      var10005[1] = var9;
      var10005[0] = var1;
      double var11 = b<"Ì">(var10005, (long)Constants.cl<"c",63>(), var5);
      var11 = var11 * var11 * ((double)Constants.cd<"c",7>() - (double)Constants.cd<"c",8>() * var11);
      return var3 + (var7 - var3) * var11;
   }

   public static double _/* $VF was: 6*/(Object[] var0) {
      double var1 = (Double)var0[0];
      double var7 = (Double)var0[3];
      long var5 = (Long)var0[2];
      double var3 = (Double)var0[1];
      var5 = a ^ var5;
      double var10000 = (float)Constants.cf<"c",0>() - (float)b<"Ì">(var7, (Double)var0[4], (long)Constants.cl<"c",64>(), var5);
      Object[] var10004 = new Object[]{null, null, var3};
      var10004[1] = var1;
      var10004[0] = var10000;
      return b<"Ì">(var10004, (long)Constants.cl<"c",65>(), var5);
   }

   public static double _/* $VF was: 0*/(Object[] var0) {
      long var3 = (Long)var0[1];
      double var5 = (Double)var0[2];
      var3 = a ^ var3;
      return b<"Ì">(var5, b<"Ì">((Double)var0[0], (Double)var0[3], (long)Constants.cl<"c",66>(), var3), (long)Constants.cl<"c",67>(), var3);
   }

   public static int _/* $VF was: 9*/(Object[] var0) {
      long var1 = (Long)var0[3];
      var1 = a ^ var1;
      return b<"Ì">((Integer)var0[1], b<"Ì">((Integer)var0[0], (Integer)var0[2], (long)Constants.cl<"c",68>(), var1), (long)Constants.cl<"c",69>(), var1);
   }

   public static float _/* $VF was: 3*/(Object[] var0) {
      float var1 = (Float)var0[2];
      float var5 = (Float)var0[1];
      float var4 = (Float)var0[0];
      long var2 = (Long)var0[3];
      var2 = a ^ var2;
      long var6 = (var2 ^ (long)Constants.cl<"c",70>()) & (long)Constants.cl<"c",71>();
      long var8 = (var2 ^ (long)Constants.cl<"c",72>()) & (long)Constants.cl<"c",73>();
      0Z[] var10 = 2J.3();

      try {
         double var10000 = (double)Constants.cd<"c",9>();
         double var10001 = (float)(b<"Ì">(new Object[]{var6}, (long)Constants.cl<"c",74>(), var2) * var1);
         double var10003 = (double)Constants.cd<"c",10>();
         Object[] var10006 = new Object[]{null, null, null, (double)Constants.cd<"c",11>()};
         var10006[2] = var10003;
         var10006[1] = var8;
         var10006[0] = var10001;
         var10000 = (var10000 - b<"Ì">(var10006, (long)Constants.cl<"c",75>(), var2)) * var4;
         var10001 = (float)(b<"Ì">(new Object[]{var6}, (long)Constants.cl<"c",76>(), var2) * var1);
         var10003 = (double)Constants.cd<"c",12>();
         var10006 = new Object[]{null, null, null, (double)Constants.cd<"c",13>()};
         var10006[2] = var10003;
         var10006[1] = var8;
         var10006[0] = var10001;
         float var14 = (float)(var10000 + b<"Ì">(var10006, (long)Constants.cl<"c",77>(), var2) * var5);
         if (0Z.5() == null) {
            2J.6(new 0Z[1]);
         }

         return var14;
      } catch (NumberFormatException var11) {
         throw a(var11);
      }
   }

   public static double _/* $VF was: 8*/(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = a ^ var1;

      try {
         if (b<"V">(b<"Î">((long)Constants.cl<"c",78>(), var1), (long)Constants.cl<"c",79>(), var1) > 0) {
            return (double)Constants.cd<"c",14>() / b<"V">(b<"Î">((long)Constants.cl<"c",80>(), var1), (long)Constants.cl<"c",81>(), var1);
         }
      } catch (NumberFormatException var3) {
         throw a(var3);
      }

      return (double)Constants.cd<"c",15>();
   }

   public static double _/* $VF was: 1*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/String
      // 007: astore 1
      // 008: dup
      // 009: bipush 1
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 2
      // 012: pop
      // 013: getstatic dev/krypton/09.a J
      // 016: lload 2
      // 017: lxor
      // 018: lstore 2
      // 019: invokestatic dev/krypton/2J.3 ()[Ldev/krypton/0Z;
      // 01c: astore 4
      // 01e: aload 1
      // 01f: aload 4
      // 021: ifnull 02f
      // 024: ifnull 04f
      // 027: goto 02e
      // 02a: invokestatic dev/krypton/09.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 02d: athrow
      // 02e: aload 1
      // 02f: aload 4
      // 031: ifnull 079
      // 034: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 82 ]
      // 037: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 83 ]
      // 03a: lload 2
      // 03b: lcmp
      // 03c: iflt 073
      // 03f: lload 2
      // 040: invokedynamic V (Ljava/lang/Object;JJ)Z bsm=dev/krypton/09.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: ifeq 057
      // 048: goto 04f
      // 04b: invokestatic dev/krypton/09.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 04e: athrow
      // 04f: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 16 ]
      // 052: dreturn
      // 053: invokestatic dev/krypton/09.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 056: athrow
      // 057: aload 1
      // 058: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 64 ]
      // 05b: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 65 ]
      // 05e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 84 ]
      // 061: lload 2
      // 062: invokedynamic V (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/09.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 85 ]
      // 06a: lload 2
      // 06b: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/09.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 86 ]
      // 073: lload 2
      // 074: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/09.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: astore 5
      // 07b: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 17 ]
      // 07e: dstore 6
      // 080: aload 5
      // 082: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 66 ]
      // 085: aload 4
      // 087: ifnull 0ea
      // 08a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 87 ]
      // 08d: lload 2
      // 08e: invokedynamic V (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/09.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: ifeq 0ca
      // 096: goto 09d
      // 099: invokestatic dev/krypton/09.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 09c: athrow
      // 09d: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 18 ]
      // 0a0: dstore 6
      // 0a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 88 ]
      // 0a5: lload 2
      // 0a6: lcmp
      // 0a7: ifle 0ca
      // 0aa: aload 4
      // 0ac: aload 5
      // 0ae: bipush 0
      // 0af: aload 5
      // 0b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 89 ]
      // 0b4: lload 2
      // 0b5: invokedynamic V (Ljava/lang/Object;JJ)I bsm=dev/krypton/09.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: bipush 1
      // 0bb: isub
      // 0bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 90 ]
      // 0bf: lload 2
      // 0c0: invokedynamic V (Ljava/lang/Object;IIJJ)Ljava/lang/String; bsm=dev/krypton/09.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: astore 5
      // 0c7: ifnonnull 1a9
      // 0ca: aload 5
      // 0cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 91 ]
      // 0cf: lload 2
      // 0d0: lcmp
      // 0d1: ifle 11d
      // 0d4: aload 4
      // 0d6: ifnull 11d
      // 0d9: goto 0e0
      // 0dc: invokestatic dev/krypton/09.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 0df: athrow
      // 0e0: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 67 ]
      // 0e3: goto 0ea
      // 0e6: invokestatic dev/krypton/09.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 0e9: athrow
      // 0ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 92 ]
      // 0ed: lload 2
      // 0ee: invokedynamic V (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/09.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: ifeq 11b
      // 0f6: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 19 ]
      // 0f9: dstore 6
      // 0fb: aload 4
      // 0fd: aload 5
      // 0ff: bipush 0
      // 100: aload 5
      // 102: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 93 ]
      // 105: lload 2
      // 106: invokedynamic V (Ljava/lang/Object;JJ)I bsm=dev/krypton/09.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: bipush 1
      // 10c: isub
      // 10d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 94 ]
      // 110: lload 2
      // 111: invokedynamic V (Ljava/lang/Object;IIJJ)Ljava/lang/String; bsm=dev/krypton/09.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: astore 5
      // 118: ifnonnull 1a9
      // 11b: aload 5
      // 11d: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 68 ]
      // 120: aload 4
      // 122: ifnull 17d
      // 125: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 95 ]
      // 128: lload 2
      // 129: invokedynamic V (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/09.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: ifeq 165
      // 131: goto 138
      // 134: invokestatic dev/krypton/09.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 137: athrow
      // 138: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 20 ]
      // 13b: dstore 6
      // 13d: lload 2
      // 13e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 96 ]
      // 141: lcmp
      // 142: ifge 165
      // 145: aload 4
      // 147: aload 5
      // 149: bipush 0
      // 14a: aload 5
      // 14c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 97 ]
      // 14f: lload 2
      // 150: invokedynamic V (Ljava/lang/Object;JJ)I bsm=dev/krypton/09.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: bipush 1
      // 156: isub
      // 157: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 98 ]
      // 15a: lload 2
      // 15b: invokedynamic V (Ljava/lang/Object;IIJJ)Ljava/lang/String; bsm=dev/krypton/09.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 160: astore 5
      // 162: ifnonnull 1a9
      // 165: aload 5
      // 167: aload 4
      // 169: ifnull 1ab
      // 16c: goto 173
      // 16f: invokestatic dev/krypton/09.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 172: athrow
      // 173: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 69 ]
      // 176: goto 17d
      // 179: invokestatic dev/krypton/09.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 17c: athrow
      // 17d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 99 ]
      // 180: lload 2
      // 181: invokedynamic V (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/09.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 186: ifeq 1a9
      // 189: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 21 ]
      // 18c: dstore 6
      // 18e: aload 5
      // 190: bipush 0
      // 191: aload 5
      // 193: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 100 ]
      // 196: lload 2
      // 197: invokedynamic V (Ljava/lang/Object;JJ)I bsm=dev/krypton/09.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19c: bipush 1
      // 19d: isub
      // 19e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 101 ]
      // 1a1: lload 2
      // 1a2: invokedynamic V (Ljava/lang/Object;IIJJ)Ljava/lang/String; bsm=dev/krypton/09.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a7: astore 5
      // 1a9: aload 5
      // 1ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 102 ]
      // 1ae: lload 2
      // 1af: invokedynamic Ì (Ljava/lang/Object;JJ)D bsm=dev/krypton/09.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: dload 6
      // 1b6: dmul
      // 1b7: dreturn
      // 1b8: astore 8
      // 1ba: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 22 ]
      // 1bd: dreturn
   }

   public static Vector3d _/* $VF was: 9*/(Object[] var0) {
      long var2 = (Long)var0[2];
      class_243 var4 = (class_243)var0[1];
      Vector3d var1 = (Vector3d)var0[0];
      var2 = a ^ var2;
      b<"t">(var1, b<"d">(var4, (long)Constants.cl<"c",103>(), var2), (long)Constants.cl<"c",104>(), var2);
      b<"t">(var1, b<"d">(var4, (long)Constants.cl<"c",105>(), var2), (long)Constants.cl<"c",106>(), var2);
      b<"t">(var1, b<"d">(var4, (long)Constants.cl<"c",107>(), var2), (long)Constants.cl<"c",108>(), var2);
      return var1;
   }

   public static void _/* $VF was: 7*/(String var0) {
      1 = var0;
   }

   public static String _/* $VF was: 4*/() {
      return 1;
   }

   static {
      a.b804821ee8d998c32.a.init(09.class, 148);
      a();
      7("lVAxsc");
      long var0 = a ^ 135471094268990L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[5];
      int var7 = 0;
      String var6 = "Û>\u0090²ÍwU\u0095â£Î\u008c?\u0091\u00132\u0010\u008c%\u009453í\u0097PlÉ\u000b¨\u0013Ï\u009f\r\u0010«jJõ\u0096\u0087|&\u008fÏ\u0003NZëmõ";
      int var8 = "Û>\u0090²ÍwU\u0095â£Î\u008c?\u0091\u00132\u0010\u008c%\u009453í\u0097PlÉ\u000b¨\u0013Ï\u009f\r\u0010«jJõ\u0096\u0087|&\u008fÏ\u0003NZëmõ"
         .length();
      char var5 = 16;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     b = var9;
                     c = new String[5];
                     return;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var19;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label27;
                  }

                  var6 = "Ù>\u001bXÀ JMrb\u008e\u0084Z@«©\u0010%\u0003æ¢\u0099&ÑO\u0089«M?rÚ\u0095¡";
                  var8 = "Ù>\u001bXÀ JMrb\u008e\u0084Z@«©\u0010%\u0003æ¢\u0099&ÑO\u0089«M?rÚ\u0095¡".length();
                  var5 = 16;
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = (int)Constants.ci<"c",6>() & var0[var4]) < 192) {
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
      int var5 = var0 ^ (int)(var1 & (long)Constants.cl<"c",109>()) ^ (int)Constants.ci<"c",7>();
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])d.get(var3);
            if (var4 == null) {
               var4 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",70>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",71>()),
                  new IvParameterSpec(new byte[8])
               };
               d.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException((String)Constants.cs<"c",72>(), var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = b[var5].getBytes((String)Constants.cs<"c",73>());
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
            (String)Constants.cs<"c",74>() + (String)Constants.cs<"c",75>() + var1 + (String)Constants.cs<"c",76>() + var2.toString(), var5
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
               case 0 -> 51;
               case 1 -> 35;
               case 2 -> 62;
               case 3 -> 12;
               case 4 -> 16;
               case 5 -> 9;
               case 6 -> 0;
               case 7 -> 11;
               case 8 -> 57;
               case 9 -> 39;
               case 10 -> 31;
               case 11 -> 56;
               case 12 -> 36;
               case 13 -> 30;
               case 14 -> 1;
               case 15 -> 37;
               case 16 -> 6;
               case 17 -> 41;
               case 18 -> 13;
               case 19 -> 54;
               case 20 -> 42;
               case 21 -> 44;
               case 22 -> 46;
               case 23 -> 7;
               case 24 -> 38;
               case 25 -> 4;
               case 26 -> 40;
               case 27 -> 29;
               case 28 -> 63;
               case 29 -> 8;
               case 30 -> 23;
               case 31 -> 50;
               case 32 -> 18;
               case 33 -> 24;
               case 34 -> 61;
               case 35 -> 55;
               case 36 -> 25;
               case 37 -> 3;
               case 38 -> 43;
               case 39 -> 49;
               case 40 -> 48;
               case 41 -> 47;
               case 42 -> 22;
               case 43 -> 28;
               case 44 -> 17;
               case 45 -> 53;
               case 46 -> 32;
               case 47 -> 10;
               case 48 -> 52;
               case 49 -> 5;
               case 50 -> 33;
               case 51 -> 14;
               case 52 -> 59;
               case 53 -> 20;
               case 54 -> 34;
               case 55 -> 58;
               case 56 -> 45;
               case 57 -> 15;
               case 58 -> 19;
               case 59 -> 2;
               case 60 -> 26;
               case 61 -> 21;
               case 62 -> 60;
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

            f[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      Object[] var10000 = e;
      e[0] = (String)Constants.cs<"c",77>();
      var10000[1] = (String)Constants.cs<"c",78>();
      var10000[2] = double.class;
      f[2] = (String)Constants.cs<"c",79>();
      var10000[3] = (String)Constants.cs<"c",80>();
      var10000[4] = (String)Constants.cs<"c",81>();
      var10000[5] = (String)Constants.cs<"c",82>();
      var10000[6] = int.class;
      f[6] = (String)Constants.cs<"c",83>();
      var10000[7] = long.class;
      f[7] = (String)Constants.cs<"c",84>();
      var10000[8] = (String)Constants.cs<"c",85>();
      var10000[9] = (String)Constants.cs<"c",86>();
      var10000[10] = (String)Constants.cs<"c",87>();
      var10000[11] = (String)Constants.cs<"c",88>();
      var10000[12] = (String)Constants.cs<"c",89>();
      var10000[13] = (String)Constants.cs<"c",90>();
      var10000[14] = (String)Constants.cs<"c",91>();
      var10000[15] = (String)Constants.cs<"c",92>();
      var10000[16] = boolean.class;
      f[16] = (String)Constants.cs<"c",93>();
      var10000[17] = (String)Constants.cs<"c",94>();
      var10000[18] = (String)Constants.cs<"c",95>();
      var10000[19] = (String)Constants.cs<"c",96>();
      var10000[20] = (String)Constants.cs<"c",97>();
      var10000[21] = (String)Constants.cs<"c",98>();
      var10000[22] = (String)Constants.cs<"c",99>();
      var10000[23] = (String)Constants.cs<"c",100>();
      var10000[24] = (String)Constants.cs<"c",101>();
      var10000[25] = (String)Constants.cs<"c",102>();
      var10000[26] = (String)Constants.cs<"c",103>();
      var10000[27] = (String)Constants.cs<"c",104>();
      var10000[28] = (String)Constants.cs<"c",105>();
      var10000[29] = (String)Constants.cs<"c",106>();
      var10000[30] = (String)Constants.cs<"c",107>();
      var10000[31] = (String)Constants.cs<"c",108>();
      var10000[32] = (String)Constants.cs<"c",109>();
      var10000[33] = (String)Constants.cs<"c",110>();
      var10000[34] = (String)Constants.cs<"c",111>();
      var10000[35] = (String)Constants.cs<"c",112>();
      var10000[36] = (String)Constants.cs<"c",113>();
      var10000[37] = (String)Constants.cs<"c",114>();
      var10000[38] = (String)Constants.cs<"c",115>();
      var10000[39] = (String)Constants.cs<"c",116>();
      var10000[40] = (String)Constants.cs<"c",117>();
      var10000[41] = (String)Constants.cs<"c",118>();
      var10000[42] = (String)Constants.cs<"c",119>();
      var10000[43] = (String)Constants.cs<"c",120>();
      var10000[44] = (String)Constants.cs<"c",121>();
      var10000[45] = (String)Constants.cs<"c",122>();
      var10000[46] = (String)Constants.cs<"c",123>();
      var10000[47] = (String)Constants.cs<"c",124>();
   }

   private static native Class b(long var0, long var2);

   private static native Field a(Class var0, String var1, Class var2);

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

            if (var12.getName().equals((String)Constants.cs<"c",125>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",126>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",110>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",127>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",111>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",128>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",129>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",130>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",112>(), 0L);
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
         if (var8 != 'd' && var8 != 't' && var8 != 206 && var8 != 165) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'V') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 204) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'd') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 't') {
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
            .append((String)Constants.cs<"c",131>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",132>()))
            .append((String)Constants.cs<"c",133>())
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
            (String)Constants.cs<"c",134>() + (String)Constants.cs<"c",135>() + var1 + (String)Constants.cs<"c",136>() + var2.toString(), var5
         );
      }
   }
}
