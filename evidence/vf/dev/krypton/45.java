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
import net.minecraft.class_4587;
import net.minecraft.class_9799;
import net.minecraft.class_4597.class_4598;
import org.joml.Matrix4f;

public class 45 implements 0M {
   public static final 45 3;
   private final class_9799 0;
   private final class_4598 2;
   private final class_4587 7;
   private final Matrix4f 4;
   public double 5;
   public boolean 6;
   private boolean 9;
   private double 1;
   private static final long a = dev.krypton.d.a(-5059546513001020920L, -5073243864399095783L, MethodHandles.lookup().lookupClass()).a(189365192903056L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map h;
   private static final Object[] k = new Object[63];
   private static final String[] l = new String[63];

   private _5/* $VF was: 45*/(long var1) {
      var1 = a ^ var1;
      super();
      this.0 = new class_9799(b<"k">((int)Constants.ci<"c",2165>(), (long)Constants.cl<"c",19429>() ^ var1));
      this.2 = d<"b">(d<"í">(this, (long)Constants.cl<"c",19430>(), var1), (long)Constants.cl<"c",19431>(), var1);
      this.7 = new class_4587();
      this.4 = new Matrix4f();
      d<"ü">(this, (double)Constants.cd<"c",1874>(), (long)Constants.cl<"c",19432>(), var1);
      d<"ü">(this, (double)Constants.cd<"c",1875>(), (long)Constants.cl<"c",19433>(), var1);
   }

   @Override
   public void _/* $VF was: 6*/(Object[] var1) {
      long var4 = (Long)var1[1];
      d<"ü">(this, (Double)var1[0], (long)Constants.cl<"c",19434>(), var4);
   }

   @Override
   public double _/* $VF was: 2*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 3
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 3
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast java/lang/String
      // 11: astore 6
      // 13: dup
      // 14: bipush 1
      // 15: aaload
      // 16: checkcast java/lang/Integer
      // 19: invokevirtual java/lang/Integer.intValue ()I
      // 1c: istore 5
      // 1e: dup
      // 1f: bipush 2
      // 20: aaload
      // 21: checkcast java/lang/Boolean
      // 24: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 27: istore 2
      // 28: pop
      // 29: invokestatic dev/krypton/14.0 ()Ljava/lang/String;
      // 2c: astore 7
      // 2e: aload 6
      // 30: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19435 ]
      // 33: lload 3
      // 34: invokedynamic Ä (Ljava/lang/Object;JJ)Z bsm=dev/krypton/45.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19436 ]
      // 3c: lload 3
      // 3d: lcmp
      // 3e: iflt 5a
      // 41: aload 7
      // 43: ifnonnull 5a
      // 46: ifeq 58
      // 49: goto 50
      // 4c: invokestatic dev/krypton/45.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 4f: athrow
      // 50: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1876 ]
      // 53: dreturn
      // 54: invokestatic dev/krypton/45.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 57: athrow
      // 58: iload 5
      // 5a: aload 7
      // 5c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19437 ]
      // 5f: lload 3
      // 60: lcmp
      // 61: ifle 69
      // 64: ifnonnull a9
      // 67: aload 6
      // 69: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19438 ]
      // 6c: lload 3
      // 6d: invokedynamic Ä (Ljava/lang/Object;JJ)I bsm=dev/krypton/45.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: if_icmpeq 8c
      // 75: goto 7c
      // 78: invokestatic dev/krypton/45.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 7b: athrow
      // 7c: aload 6
      // 7e: bipush 0
      // 7f: iload 5
      // 81: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19439 ]
      // 84: lload 3
      // 85: invokedynamic Ä (Ljava/lang/Object;IIJJ)Ljava/lang/String; bsm=dev/krypton/45.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: astore 6
      // 8c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19440 ]
      // 8f: lload 3
      // 90: invokedynamic ª (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/45.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 95: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19441 ]
      // 98: lload 3
      // 99: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_327; bsm=dev/krypton/45.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e: aload 6
      // a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19442 ]
      // a3: lload 3
      // a4: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/45.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a9: iload 2
      // aa: aload 7
      // ac: ifnonnull ba
      // af: ifeq bd
      // b2: goto b9
      // b5: invokestatic dev/krypton/45.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // b8: athrow
      // b9: bipush 1
      // ba: goto be
      // bd: bipush 0
      // be: iadd
      // bf: i2d
      // c0: aload 0
      // c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19443 ]
      // c4: lload 3
      // c5: invokedynamic í (Ljava/lang/Object;JJ)D bsm=dev/krypton/45.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ca: dmul
      // cb: dreturn
   }

   @Override
   public double _/* $VF was: 1*/(Object[] var1) {
      int var5 = (Integer)var1[3];
      int var2 = (Integer)var1[0];
      byte var3 = (Boolean)var1[2];
      int var4 = (Integer)var1[1];
      long var6 = (long)var2 << 48 | (long)var4 << 32 >>> 16 | (long)var5 << 48 >>> 48;
      String var8 = 14.0();

      int var10000;
      try {
         d<"b">(d<"í">(d<"ª">((long)Constants.cl<"c",19444>(), var6), (long)Constants.cl<"c",19445>(), var6), (long)Constants.cl<"c",19446>(), var6);
         var10000 = b<"k">((int)Constants.ci<"c",2166>(), (long)Constants.cl<"c",19447>() ^ var6);
         if (var8 != null) {
            return (var10000 + var3) * d<"í">(this, (long)Constants.cl<"c",19448>(), var6);
         }

         if (var3 != 0) {
            return (var10000 + 1) * d<"í">(this, (long)Constants.cl<"c",19448>(), var6);
         }
      } catch (RuntimeException var9) {
         throw a(var9);
      }

      return (var10000 + 0) * d<"í">(this, (long)Constants.cl<"c",19448>(), var6);
   }

   @Override
   public void _/* $VF was: 0*/(Object[] param1) {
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
      // 04: checkcast java/lang/Double
      // 07: invokevirtual java/lang/Double.doubleValue ()D
      // 0a: dstore 2
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/Long
      // 11: invokevirtual java/lang/Long.longValue ()J
      // 14: lstore 4
      // 16: pop
      // 17: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19449 ]
      // 1a: invokestatic dev/krypton/14.0 ()Ljava/lang/String;
      // 1d: astore 6
      // 1f: lload 4
      // 21: lcmp
      // 22: ifle 80
      // 25: aload 0
      // 26: aload 6
      // 28: ifnonnull 69
      // 2b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19450 ]
      // 2e: lload 4
      // 30: invokedynamic í (Ljava/lang/Object;JJ)Z bsm=dev/krypton/45.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: ifeq 58
      // 38: goto 3f
      // 3b: invokestatic dev/krypton/45.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 3e: athrow
      // 3f: new java/lang/RuntimeException
      // 42: dup
      // 43: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2167 ]
      // 45: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19451 ]
      // 48: lload 4
      // 4a: lxor
      // 4b: invokedynamic a (IJ)Ljava/lang/String; bsm=dev/krypton/45.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;)V
      // 53: athrow
      // 54: invokestatic dev/krypton/45.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 57: athrow
      // 58: aload 0
      // 59: dload 2
      // 5a: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1877 ]
      // 5d: dmul
      // 5e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19452 ]
      // 61: lload 4
      // 63: invokedynamic ü (Ljava/lang/Object;DJJ)V bsm=dev/krypton/45.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: aload 0
      // 69: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2168 ]
      // 6b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19453 ]
      // 6e: lload 4
      // 70: lxor
      // 71: invokedynamic k (IJ)I bsm=dev/krypton/45.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19454 ]
      // 79: lload 4
      // 7b: invokedynamic ü (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/45.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: return
   }

   @Override
   public double _/* $VF was: 7*/(Object[] var1) {
      double var5 = (Double)var1[3];
      byte var2 = (Boolean)var1[2];
      long var3 = (Long)var1[1];
      String var8 = 14.0();

      int var10000;
      try {
         var10000 = d<"Ä">(
            d<"í">(d<"ª">((long)Constants.cl<"c",19455>(), var3), (long)Constants.cl<"c",19456>(), var3),
            (String)var1[0],
            (long)Constants.cl<"c",19457>(),
            var3
         );
         if (var8 != null) {
            return (var10000 + var2) * 2 * var5;
         }

         if (var2 != 0) {
            return (var10000 + 1) * 2 * var5;
         }
      } catch (RuntimeException var9) {
         throw a(var9);
      }

      return (var10000 + 0) * 2 * var5;
   }

   @Override
   public double _/* $VF was: 4*/(Object[] var1) {
      byte var2 = (Boolean)var1[0];
      long var5 = (Long)var1[2];
      double var3 = (Double)var1[1];
      String var7 = 14.0();

      int var10000;
      try {
         d<"b">(d<"í">(d<"ª">((long)Constants.cl<"c",19458>(), var5), (long)Constants.cl<"c",19459>(), var5), (long)Constants.cl<"c",19460>(), var5);
         var10000 = b<"k">((int)Constants.ci<"c",2169>(), (long)Constants.cl<"c",19461>() ^ var5);
         if (var7 != null) {
            return (var10000 + var2) * 2 * var3;
         }

         if (var2 != 0) {
            return (var10000 + 1) * 2 * var3;
         }
      } catch (RuntimeException var8) {
         throw a(var8);
      }

      return (var10000 + 0) * 2 * var3;
   }

   @Override
   public double _/* $VF was: 9*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.code.cfg.ExceptionRangeCFG.isCircular()" because "range" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.graphToStatement(DomHelper.java:84)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:203)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast java/lang/String
      // 011: astore 6
      // 013: dup
      // 014: bipush 2
      // 015: aaload
      // 016: checkcast java/lang/Double
      // 019: invokevirtual java/lang/Double.doubleValue ()D
      // 01c: dstore 4
      // 01e: pop
      // 01f: bipush 2
      // 020: istore 8
      // 022: invokestatic dev/krypton/14.0 ()Ljava/lang/String;
      // 025: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2170 ]
      // 028: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19462 ]
      // 02b: lload 2
      // 02c: lxor
      // 02d: invokedynamic k (IJ)I bsm=dev/krypton/45.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: istore 9
      // 034: astore 7
      // 036: bipush 0
      // 037: istore 10
      // 039: iload 10
      // 03b: aload 6
      // 03d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19463 ]
      // 040: lload 2
      // 041: invokedynamic Ä (Ljava/lang/Object;JJ)I bsm=dev/krypton/45.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: if_icmpge 101
      // 049: aload 6
      // 04b: iload 10
      // 04d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19464 ]
      // 050: lload 2
      // 051: invokedynamic Ä (Ljava/lang/Object;IJJ)C bsm=dev/krypton/45.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: istore 11
      // 058: iload 11
      // 05a: aload 7
      // 05c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19465 ]
      // 05f: lload 2
      // 060: lcmp
      // 061: iflt 069
      // 064: ifnonnull 10e
      // 067: aload 7
      // 069: ifnonnull 0bd
      // 06c: goto 073
      // 06f: invokestatic dev/krypton/45.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 072: athrow
      // 073: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2171 ]
      // 076: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19466 ]
      // 079: lload 2
      // 07a: lxor
      // 07b: invokedynamic k (IJ)I bsm=dev/krypton/45.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: if_icmpne 091
      // 083: goto 08a
      // 086: invokestatic dev/krypton/45.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 089: athrow
      // 08a: goto 0f9
      // 08d: invokestatic dev/krypton/45.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 090: athrow
      // 091: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2172 ]
      // 094: lload 2
      // 095: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19467 ]
      // 098: lcmp
      // 099: ifge 0e7
      // 09c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19468 ]
      // 09f: lload 2
      // 0a0: lxor
      // 0a1: invokedynamic a (IJ)Ljava/lang/String; bsm=dev/krypton/45.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: aload 7
      // 0a8: ifnonnull 0dc
      // 0ab: iload 11
      // 0ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19469 ]
      // 0b0: lload 2
      // 0b1: invokedynamic Ä (Ljava/lang/Object;IJJ)I bsm=dev/krypton/45.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: goto 0bd
      // 0b9: invokestatic dev/krypton/45.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 0bc: athrow
      // 0bd: iflt 0cf
      // 0c0: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2173 ]
      // 0c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19470 ]
      // 0c6: lload 2
      // 0c7: lxor
      // 0c8: invokedynamic k (IJ)I bsm=dev/krypton/45.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: istore 9
      // 0cf: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2174 ]
      // 0d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19471 ]
      // 0d5: lload 2
      // 0d6: lxor
      // 0d7: invokedynamic a (IJ)Ljava/lang/String; bsm=dev/krypton/45.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: iload 11
      // 0de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19472 ]
      // 0e1: lload 2
      // 0e2: invokedynamic Ä (Ljava/lang/Object;IJJ)I bsm=dev/krypton/45.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: aload 7
      // 0e9: ifnonnull 0f7
      // 0ec: ifge 0f9
      // 0ef: goto 0f6
      // 0f2: invokestatic dev/krypton/45.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 0f5: athrow
      // 0f6: bipush 0
      // 0f7: istore 8
      // 0f9: iinc 10 1
      // 0fc: aload 7
      // 0fe: ifnull 039
      // 101: iload 8
      // 103: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19473 ]
      // 106: lload 2
      // 107: lcmp
      // 108: iflt 056
      // 10b: iload 9
      // 10d: iadd
      // 10e: i2d
      // 10f: dload 4
      // 111: dmul
      // 112: dreturn
   }

   @Override
   public double _S/* $VF was: 4S*/(Object[] var1) {
      String var10 = (String)var1[0];
      double var4 = (Double)var1[1];
      long var8 = (Long)var1[3];
      double var6 = (Double)var1[2];
      boolean var3 = (Boolean)var1[5];
      2l var2 = (2l)var1[4];
      long var11 = (var8 ^ (long)Constants.cl<"c",19474>()) & (long)Constants.cl<"c",19475>();
      Object[] var10009 = new Object[]{
         null, null, null, null, null, null, d<"í">(this, (long)Constants.cl<"c",19476>(), var8) / (double)Constants.cd<"c",1878>()
      };
      var10009[5] = var11;
      var10009[4] = var3;
      var10009[3] = var2;
      var10009[2] = var6;
      var10009[1] = var4;
      var10009[0] = var10;
      return d<"Ä">(this, var10009, (long)Constants.cl<"c",19477>(), var8);
   }

   @Override
   public double _Y/* $VF was: 9Y*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.code.cfg.ExceptionRangeCFG.isCircular()" because "range" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.graphToStatement(DomHelper.java:84)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:203)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/String
      // 007: astore 2
      // 008: dup
      // 009: bipush 2
      // 00a: aaload
      // 00b: checkcast java/lang/Double
      // 00e: invokevirtual java/lang/Double.doubleValue ()D
      // 011: dstore 10
      // 013: dup
      // 014: bipush 5
      // 015: aaload
      // 016: checkcast java/lang/Long
      // 019: invokevirtual java/lang/Long.longValue ()J
      // 01c: lstore 4
      // 01e: dup
      // 01f: bipush 1
      // 020: aaload
      // 021: checkcast java/lang/Double
      // 024: invokevirtual java/lang/Double.doubleValue ()D
      // 027: dstore 8
      // 029: dup
      // 02a: bipush 6
      // 02c: aaload
      // 02d: checkcast java/lang/Double
      // 030: invokevirtual java/lang/Double.doubleValue ()D
      // 033: dstore 6
      // 035: dup
      // 036: bipush 3
      // 037: aaload
      // 038: checkcast dev/krypton/2l
      // 03b: astore 3
      // 03c: dup
      // 03d: bipush 4
      // 03e: aaload
      // 03f: checkcast java/lang/Boolean
      // 042: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 045: istore 12
      // 047: pop
      // 048: lload 4
      // 04a: dup2
      // 04b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19478 ]
      // 04e: lxor
      // 04f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19479 ]
      // 052: land
      // 053: lstore 13
      // 055: dup2
      // 056: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19480 ]
      // 059: lxor
      // 05a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19481 ]
      // 05d: land
      // 05e: lstore 15
      // 060: dup2
      // 061: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19482 ]
      // 064: lxor
      // 065: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19483 ]
      // 068: land
      // 069: lstore 17
      // 06b: dup2
      // 06c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19484 ]
      // 06f: lxor
      // 070: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19485 ]
      // 073: land
      // 074: lstore 19
      // 076: dup2
      // 077: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19486 ]
      // 07a: lxor
      // 07b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19487 ]
      // 07e: land
      // 07f: lstore 21
      // 081: pop2
      // 082: invokestatic dev/krypton/14.0 ()Ljava/lang/String;
      // 085: astore 23
      // 087: dload 6
      // 089: aload 23
      // 08b: ifnonnull 0c8
      // 08e: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1879 ]
      // 091: dcmpg
      // 092: ifle 0c6
      // 095: goto 09c
      // 098: invokestatic dev/krypton/45.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 09b: athrow
      // 09c: aload 3
      // 09d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19488 ]
      // 0a0: lload 4
      // 0a2: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/45.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19489 ]
      // 0aa: lload 4
      // 0ac: lcmp
      // 0ad: ifle 0d4
      // 0b0: aload 23
      // 0b2: ifnonnull 0d4
      // 0b5: goto 0bc
      // 0b8: invokestatic dev/krypton/45.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 0bb: athrow
      // 0bc: ifgt 0c9
      // 0bf: goto 0c6
      // 0c2: invokestatic dev/krypton/45.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 0c5: athrow
      // 0c6: dload 8
      // 0c8: dreturn
      // 0c9: aload 0
      // 0ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19490 ]
      // 0cd: lload 4
      // 0cf: invokedynamic í (Ljava/lang/Object;JJ)Z bsm=dev/krypton/45.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: aload 23
      // 0d6: ifnonnull 0e4
      // 0d9: ifne 0e7
      // 0dc: goto 0e3
      // 0df: invokestatic dev/krypton/45.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 0e2: athrow
      // 0e3: bipush 1
      // 0e4: goto 0e8
      // 0e7: bipush 0
      // 0e8: istore 24
      // 0ea: lload 4
      // 0ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19491 ]
      // 0ef: lcmp
      // 0f0: ifge 112
      // 0f3: iload 24
      // 0f5: ifeq 119
      // 0f8: aload 0
      // 0f9: lload 13
      // 0fb: bipush 1
      // 0fc: anewarray 4
      // 0ff: dup_x2
      // 100: dup_x2
      // 101: pop
      // 102: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 105: bipush 0
      // 106: swap
      // 107: aastore
      // 108: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19492 ]
      // 10b: lload 4
      // 10d: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/45.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: goto 119
      // 115: invokestatic dev/krypton/45.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 118: athrow
      // 119: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1880 ]
      // 11c: dload 6
      // 11e: dmul
      // 11f: dstore 25
      // 121: aload 0
      // 122: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19493 ]
      // 125: lload 4
      // 127: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_4587; bsm=dev/krypton/45.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19494 ]
      // 12f: lload 4
      // 131: invokedynamic Ä (Ljava/lang/Object;JJ)V bsm=dev/krypton/45.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: aload 0
      // 137: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19495 ]
      // 13a: lload 4
      // 13c: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_4587; bsm=dev/krypton/45.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: dload 25
      // 143: d2f
      // 144: dload 25
      // 146: d2f
      // 147: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 240 ]
      // 14a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19496 ]
      // 14d: lload 4
      // 14f: invokedynamic Ä (Ljava/lang/Object;FFFJJ)V bsm=dev/krypton/45.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: lload 4
      // 156: aload 3
      // 157: lload 19
      // 159: bipush 1
      // 15a: anewarray 4
      // 15d: dup_x2
      // 15e: dup_x2
      // 15f: pop
      // 160: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 163: bipush 0
      // 164: swap
      // 165: aastore
      // 166: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19497 ]
      // 169: lload 4
      // 16b: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/45.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2175 ]
      // 173: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19498 ]
      // 176: lload 4
      // 178: lxor
      // 179: invokedynamic k (IJ)I bsm=dev/krypton/45.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17e: iand
      // 17f: aload 3
      // 180: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19499 ]
      // 183: lload 4
      // 185: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/45.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: i2d
      // 18b: aload 0
      // 18c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19500 ]
      // 18f: lload 4
      // 191: invokedynamic í (Ljava/lang/Object;JJ)D bsm=dev/krypton/45.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 196: dmul
      // 197: d2i
      // 198: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2176 ]
      // 19b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19501 ]
      // 19e: lload 4
      // 1a0: lxor
      // 1a1: invokedynamic k (IJ)I bsm=dev/krypton/45.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: ishl
      // 1a7: ior
      // 1a8: istore 27
      // 1aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19502 ]
      // 1ad: lload 21
      // 1af: bipush 1
      // 1b0: anewarray 4
      // 1b3: dup_x2
      // 1b4: dup_x2
      // 1b5: pop
      // 1b6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1b9: bipush 0
      // 1ba: swap
      // 1bb: aastore
      // 1bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19503 ]
      // 1bf: lload 4
      // 1c1: invokedynamic b (Ljava/lang/Object;JJ)D bsm=dev/krypton/45.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c6: dstore 28
      // 1c8: lcmp
      // 1c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19504 ]
      // 1cc: lload 4
      // 1ce: invokedynamic ª (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/45.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19505 ]
      // 1d6: lload 4
      // 1d8: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_327; bsm=dev/krypton/45.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dd: aload 2
      // 1de: dload 8
      // 1e0: dload 28
      // 1e2: dmul
      // 1e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19506 ]
      // 1e6: lload 4
      // 1e8: invokedynamic b (DJJ)J bsm=dev/krypton/45.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ed: l2d
      // 1ee: dload 28
      // 1f0: ddiv
      // 1f1: dload 25
      // 1f3: ddiv
      // 1f4: d2f
      // 1f5: dload 10
      // 1f7: dload 28
      // 1f9: dmul
      // 1fa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19507 ]
      // 1fd: lload 4
      // 1ff: invokedynamic b (DJJ)J bsm=dev/krypton/45.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 204: l2d
      // 205: dload 28
      // 207: ddiv
      // 208: dload 25
      // 20a: ddiv
      // 20b: d2f
      // 20c: iload 27
      // 20e: iload 12
      // 210: aload 0
      // 211: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19508 ]
      // 214: lload 4
      // 216: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_4587; bsm=dev/krypton/45.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19509 ]
      // 21e: lload 4
      // 220: invokedynamic Ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_4587$class_4665; bsm=dev/krypton/45.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 225: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19510 ]
      // 228: lload 4
      // 22a: invokedynamic Ä (Ljava/lang/Object;JJ)Lorg/joml/Matrix4f; bsm=dev/krypton/45.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22f: aload 0
      // 230: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19511 ]
      // 233: lload 4
      // 235: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_4597$class_4598; bsm=dev/krypton/45.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19512 ]
      // 23d: lload 4
      // 23f: invokedynamic ª (JJ)Lnet/minecraft/class_327$class_6415; bsm=dev/krypton/45.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 244: bipush 0
      // 245: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2177 ]
      // 248: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19513 ]
      // 24b: lload 4
      // 24d: lxor
      // 24e: invokedynamic k (IJ)I bsm=dev/krypton/45.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 253: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19514 ]
      // 256: lload 4
      // 258: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;FFIZLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIJJ)V bsm=dev/krypton/45.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25d: dload 8
      // 25f: aload 0
      // 260: aload 2
      // 261: lload 17
      // 263: iload 12
      // 265: dload 6
      // 267: bipush 4
      // 268: anewarray 4
      // 26b: dup_x2
      // 26c: dup_x2
      // 26d: pop
      // 26e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 271: bipush 3
      // 272: swap
      // 273: aastore
      // 274: dup_x1
      // 275: swap
      // 276: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 279: bipush 2
      // 27a: swap
      // 27b: aastore
      // 27c: dup_x2
      // 27d: dup_x2
      // 27e: pop
      // 27f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 282: bipush 1
      // 283: swap
      // 284: aastore
      // 285: dup_x1
      // 286: swap
      // 287: bipush 0
      // 288: swap
      // 289: aastore
      // 28a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19515 ]
      // 28d: lload 4
      // 28f: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/45.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 294: dadd
      // 295: dstore 30
      // 297: ifge 2b4
      // 29a: aload 0
      // 29b: aload 23
      // 29d: ifnonnull 2c8
      // 2a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19516 ]
      // 2a3: lload 4
      // 2a5: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_4587; bsm=dev/krypton/45.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19517 ]
      // 2ad: lload 4
      // 2af: invokedynamic Ä (Ljava/lang/Object;JJ)V bsm=dev/krypton/45.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b4: iload 24
      // 2b6: ifeq 2e1
      // 2b9: goto 2c0
      // 2bc: invokestatic dev/krypton/45.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 2bf: athrow
      // 2c0: aload 0
      // 2c1: goto 2c8
      // 2c4: invokestatic dev/krypton/45.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 2c7: athrow
      // 2c8: lload 15
      // 2ca: bipush 1
      // 2cb: anewarray 4
      // 2ce: dup_x2
      // 2cf: dup_x2
      // 2d0: pop
      // 2d1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2d4: bipush 0
      // 2d5: swap
      // 2d6: aastore
      // 2d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19518 ]
      // 2da: lload 4
      // 2dc: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/45.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e1: dload 30
      // 2e3: dreturn
      // 2e4: astore 32
      // 2e6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19519 ]
      // 2e9: lload 4
      // 2eb: lcmp
      // 2ec: iflt 309
      // 2ef: aload 0
      // 2f0: aload 23
      // 2f2: ifnonnull 31d
      // 2f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19520 ]
      // 2f8: lload 4
      // 2fa: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_4587; bsm=dev/krypton/45.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19521 ]
      // 302: lload 4
      // 304: invokedynamic Ä (Ljava/lang/Object;JJ)V bsm=dev/krypton/45.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 309: iload 24
      // 30b: ifeq 336
      // 30e: goto 315
      // 311: invokestatic dev/krypton/45.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 314: athrow
      // 315: aload 0
      // 316: goto 31d
      // 319: invokestatic dev/krypton/45.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 31c: athrow
      // 31d: lload 15
      // 31f: bipush 1
      // 320: anewarray 4
      // 323: dup_x2
      // 324: dup_x2
      // 325: pop
      // 326: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 329: bipush 0
      // 32a: swap
      // 32b: aastore
      // 32c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19522 ]
      // 32f: lload 4
      // 331: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/45.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 336: aload 32
      // 338: athrow
   }

   @Override
   public boolean _/* $VF was: 1*/(Object[] var1) {
      long var2 = (Long)var1[0];
      return d<"í">(this, (long)Constants.cl<"c",19523>(), var2);
   }

   @Override
   public void _/* $VF was: 5*/(Object[] param1) {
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
      // 0c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19524 ]
      // 0f: invokestatic dev/krypton/14.0 ()Ljava/lang/String;
      // 12: astore 4
      // 14: lload 2
      // 15: lcmp
      // 16: iflt 8a
      // 19: aload 0
      // 1a: aload 4
      // 1c: ifnonnull 74
      // 1f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19525 ]
      // 22: lload 2
      // 23: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19526 ]
      // 26: lcmp
      // 27: ifgt 57
      // 2a: lload 2
      // 2b: invokedynamic í (Ljava/lang/Object;JJ)Z bsm=dev/krypton/45.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: ifne 53
      // 33: goto 3a
      // 36: invokestatic dev/krypton/45.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 39: athrow
      // 3a: new java/lang/IllegalStateException
      // 3d: dup
      // 3e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2178 ]
      // 41: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19527 ]
      // 44: lload 2
      // 45: lxor
      // 46: invokedynamic a (IJ)Ljava/lang/String; bsm=dev/krypton/45.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 4e: athrow
      // 4f: invokestatic dev/krypton/45.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 52: athrow
      // 53: aload 0
      // 54: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19528 ]
      // 57: lload 2
      // 58: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_4597$class_4598; bsm=dev/krypton/45.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19529 ]
      // 60: lload 2
      // 61: invokedynamic Ä (Ljava/lang/Object;JJ)V bsm=dev/krypton/45.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: aload 0
      // 67: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1881 ]
      // 6a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19530 ]
      // 6d: lload 2
      // 6e: invokedynamic ü (Ljava/lang/Object;DJJ)V bsm=dev/krypton/45.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: aload 0
      // 74: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2179 ]
      // 77: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19531 ]
      // 7a: lload 2
      // 7b: lxor
      // 7c: invokedynamic k (IJ)I bsm=dev/krypton/45.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19532 ]
      // 84: lload 2
      // 85: invokedynamic ü (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/45.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: goto b6
      // 8d: astore 5
      // 8f: aload 0
      // 90: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1882 ]
      // 93: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19533 ]
      // 96: lload 2
      // 97: invokedynamic ü (Ljava/lang/Object;DJJ)V bsm=dev/krypton/45.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c: aload 0
      // 9d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2180 ]
      // a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19534 ]
      // a3: lload 2
      // a4: lxor
      // a5: invokedynamic k (IJ)I bsm=dev/krypton/45.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19535 ]
      // ad: lload 2
      // ae: invokedynamic ü (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/45.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b3: aload 5
      // b5: athrow
      // b6: return
   }

   static {
      long var20 = a ^ 30326976083168L;
      long var22 = (var20 ^ -5619268810760831603L) & 5238794380138233854L;
      b();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[4];
      int var16 = 0;
      String var15 = "h ä\u007f\u0091Kð\u0091\u0012$b\u009f\u009b\u009c\u0017\u0092ìu°äâÇ2\u000eahÜYçq\u0084\\\u009e0£ÇßÏm¿PÍïTP¹c1\u0011v;ÿO-ÁRÇ\u009cÆX\u008eM»\u009c«¼\u0084¢¡Í\u0016\r\u0019Ô¬\n°*\u0014óù\u0016IeÚ\u0098\u0019\\¶kÉ%\u0083£\u009e§ÎÉ\u001cw´À\u0083òS\u0082\u001c\u0093kOÂ\u0003×\u0016,þàV\u0004¸(";
      int var17 = "h ä\u007f\u0091Kð\u0091\u0012$b\u009f\u009b\u009c\u0017\u0092ìu°äâÇ2\u000eahÜYçq\u0084\\\u009e0£ÇßÏm¿PÍïTP¹c1\u0011v;ÿO-ÁRÇ\u009cÆX\u008eM»\u009c«¼\u0084¢¡Í\u0016\r\u0019Ô¬\n°*\u0014óù\u0016IeÚ\u0098\u0019\\¶kÉ%\u0083£\u009e§ÎÉ\u001cw´À\u0083òS\u0082\u001c\u0093kOÂ\u0003×\u0016,þàV\u0004¸("
         .length();
      char var14 = '(';
      int var26 = -1;

      label54:
      while (true) {
         String var27 = var15.substring(++var26, var26 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var27.getBytes("ISO-8859-1"));
            String var38 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var38;
                  if ((var26 += var14) >= var17) {
                     c = var18;
                     d = new String[4];
                     h = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[12];
                     int var3 = 0;
                     String var4 = "^\u0091p¶\u0090k_\fè\u0097TWk\"\n\u0016î[u\u00adÛ\u008d\fµòØª\u0089ïòóFh§>ãX\u0095ò\u008c\u009bÑÃ\u0090%¥Ê¡ñp=Ù@\faQ¶´T`\u0094\u0096w,QYÐP\u0002èP\f.Ù§âM6mS";
                     int var5 = "^\u0091p¶\u0090k_\fè\u0097TWk\"\n\u0016î[u\u00adÛ\u008d\fµòØª\u0089ïòóFh§>ãX\u0095ò\u008c\u009bÑÃ\u0090%¥Ê¡ñp=Ù@\faQ¶´T`\u0094\u0096w,QYÐP\u0002èP\f.Ù§âM6mS"
                        .length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var30 = var6;
                        var10001 = var3++;
                        long var42 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var45 = -1;

                        while (true) {
                           long var8 = var42;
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
                           long var47 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var45) {
                              case 0:
                                 var30[var10001] = var47;
                                 if (var2 >= var5) {
                                    f = var6;
                                    g = new Integer[12];
                                    3 = new 45(var22);
                                    return;
                                 }
                                 break;
                              default:
                                 var30[var10001] = var47;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "\u0019¯t\fýÿuû@~¹|ß\u0018\u00ad'";
                                 var5 = "\u0019¯t\fýÿuû@~¹|ß\u0018\u00ad'".length();
                                 var2 = 0;
                           }

                           byte var36 = var2;
                           var2 += 8;
                           var7 = var4.substring(var36, var2).getBytes("ISO-8859-1");
                           var30 = var6;
                           var10001 = var3++;
                           var42 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var45 = 0;
                        }
                     }
                  }

                  var14 = var15.charAt(var26);
                  break;
               default:
                  var18[var16++] = var38;
                  if ((var26 += var14) < var17) {
                     var14 = var15.charAt(var26);
                     continue label54;
                  }

                  var15 = "\u0086¹9]\u009e\u008e¤æÈù+Þ<é\u001cRÈ=\u008bÉYÎÏ:2[B¨>\u001evUßL¹²Jpâá \r5/£\u0018zfày\u008cégõ(ï=¨Ã]\u000b\u0087âÑáIZ.\u0097µÁt\u001e";
                  var17 = "\u0086¹9]\u009e\u008e¤æÈù+Þ<é\u001cRÈ=\u008bÉYÎÏ:2[B¨>\u001evUßL¹²Jpâá \r5/£\u0018zfày\u008cégõ(ï=¨Ã]\u000b\u0087âÑáIZ.\u0097µÁt\u001e"
                     .length();
                  var14 = '(';
                  var26 = -1;
            }

            var27 = var15.substring(++var26, var26 + var14);
            var10001 = 0;
         }
      }
   }

   private static RuntimeException a(RuntimeException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = (int)Constants.ci<"c",2181>() & var0[var4]) < 192) {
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
      int var5 = var0 ^ (int)(var1 & (long)Constants.cl<"c",19536>()) ^ (int)Constants.ci<"c",2182>();
      if (d[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",10558>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",10559>()),
                  new IvParameterSpec(new byte[8])
               };
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException((String)Constants.cs<"c",10560>(), var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = c[var5].getBytes((String)Constants.cs<"c",10561>());
         d[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return d[var5];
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
            (String)Constants.cs<"c",10562>() + (String)Constants.cs<"c",10563>() + var1 + (String)Constants.cs<"c",10564>() + var2.toString(), var5
         );
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",19537>()) ^ (int)Constants.ci<"c",2183>();
      if (g[var3] == null) {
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
         long var5 = f[var3];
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
         Object[] var9 = (Object[])h.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",10565>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",10566>()),
                  new IvParameterSpec(new byte[8])
               };
               h.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException((String)Constants.cs<"c",10567>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",2184>()) << 24
            | (var10[5] & (int)Constants.ci<"c",2185>()) << 16
            | (var10[6] & (int)Constants.ci<"c",2186>()) << 8
            | var10[7] & (int)Constants.ci<"c",2187>();
         g[var3] = var15;
      }

      return g[var3];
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
            (String)Constants.cs<"c",10568>() + (String)Constants.cs<"c",10569>() + var1 + (String)Constants.cs<"c",10570>() + var2.toString(), var5
         );
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (l[var4] != null) {
         return var4;
      } else {
         Object var5 = k[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 52;
               case 1 -> 50;
               case 2 -> 36;
               case 3 -> 63;
               case 4 -> 13;
               case 5 -> 12;
               case 6 -> 51;
               case 7 -> 0;
               case 8 -> 62;
               case 9 -> 20;
               case 10 -> 56;
               case 11 -> 41;
               case 12 -> 43;
               case 13 -> 1;
               case 14 -> 29;
               case 15 -> 17;
               case 16 -> 9;
               case 17 -> 46;
               case 18 -> 44;
               case 19 -> 25;
               case 20 -> 28;
               case 21 -> 7;
               case 22 -> 57;
               case 23 -> 23;
               case 24 -> 38;
               case 25 -> 48;
               case 26 -> 24;
               case 27 -> 49;
               case 28 -> 42;
               case 29 -> 53;
               case 30 -> 31;
               case 31 -> 37;
               case 32 -> 5;
               case 33 -> 32;
               case 34 -> 39;
               case 35 -> 10;
               case 36 -> 60;
               case 37 -> 34;
               case 38 -> 30;
               case 39 -> 6;
               case 40 -> 21;
               case 41 -> 2;
               case 42 -> 40;
               case 43 -> 19;
               case 44 -> 54;
               case 45 -> 14;
               case 46 -> 26;
               case 47 -> 8;
               case 48 -> 45;
               case 49 -> 11;
               case 50 -> 47;
               case 51 -> 15;
               case 52 -> 33;
               case 53 -> 18;
               case 54 -> 61;
               case 55 -> 55;
               case 56 -> 3;
               case 57 -> 22;
               case 58 -> 16;
               case 59 -> 27;
               case 60 -> 59;
               case 61 -> 4;
               case 62 -> 35;
               default -> 58;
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

            l[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      Object[] var10000 = k;
      k[0] = (String)Constants.cs<"c",10571>();
      var10000[1] = (String)Constants.cs<"c",10572>();
      var10000[2] = boolean.class;
      l[2] = (String)Constants.cs<"c",10573>();
      var10000[3] = void.class;
      l[3] = (String)Constants.cs<"c",10574>();
      var10000[4] = double.class;
      l[4] = (String)Constants.cs<"c",10575>();
      var10000[5] = (String)Constants.cs<"c",10576>();
      var10000[6] = (String)Constants.cs<"c",10577>();
      var10000[7] = (String)Constants.cs<"c",10578>();
      var10000[8] = (String)Constants.cs<"c",10579>();
      var10000[9] = (String)Constants.cs<"c",10580>();
      var10000[10] = (String)Constants.cs<"c",10581>();
      var10000[11] = (String)Constants.cs<"c",10582>();
      var10000[12] = int.class;
      l[12] = (String)Constants.cs<"c",10583>();
      var10000[13] = (String)Constants.cs<"c",10584>();
      var10000[14] = (String)Constants.cs<"c",10585>();
      var10000[15] = (String)Constants.cs<"c",10586>();
      var10000[16] = (String)Constants.cs<"c",10587>();
      var10000[17] = (String)Constants.cs<"c",10588>();
      var10000[18] = (String)Constants.cs<"c",10589>();
      var10000[19] = (String)Constants.cs<"c",10590>();
      var10000[20] = (String)Constants.cs<"c",10591>();
      var10000[21] = (String)Constants.cs<"c",10592>();
      var10000[22] = (String)Constants.cs<"c",10593>();
      var10000[23] = (String)Constants.cs<"c",10594>();
      var10000[24] = (String)Constants.cs<"c",10595>();
      var10000[25] = float.class;
      l[25] = (String)Constants.cs<"c",10596>();
      var10000[26] = (String)Constants.cs<"c",10597>();
      var10000[27] = (String)Constants.cs<"c",10598>();
      var10000[28] = long.class;
      l[28] = (String)Constants.cs<"c",10599>();
      var10000[29] = (String)Constants.cs<"c",10600>();
      var10000[30] = char.class;
      l[30] = (String)Constants.cs<"c",10601>();
      var10000[31] = (String)Constants.cs<"c",10602>();
      var10000[32] = (String)Constants.cs<"c",10603>();
      var10000[33] = (String)Constants.cs<"c",10604>();
      var10000[34] = (String)Constants.cs<"c",10605>();
      var10000[35] = (String)Constants.cs<"c",10606>();
      var10000[36] = (String)Constants.cs<"c",10607>();
      var10000[37] = (String)Constants.cs<"c",10608>();
      var10000[38] = (String)Constants.cs<"c",10609>();
      var10000[39] = (String)Constants.cs<"c",10610>();
      var10000[40] = (String)Constants.cs<"c",10611>();
      var10000[41] = (String)Constants.cs<"c",10612>();
      var10000[42] = (String)Constants.cs<"c",10613>();
      var10000[43] = (String)Constants.cs<"c",10614>();
      var10000[44] = (String)Constants.cs<"c",10615>();
      var10000[45] = (String)Constants.cs<"c",10616>();
      var10000[46] = (String)Constants.cs<"c",10617>();
      var10000[47] = (String)Constants.cs<"c",10618>();
      var10000[48] = (String)Constants.cs<"c",10619>();
      var10000[49] = (String)Constants.cs<"c",10620>();
      var10000[50] = (String)Constants.cs<"c",10621>();
      var10000[51] = (String)Constants.cs<"c",10622>();
      var10000[52] = (String)Constants.cs<"c",10623>();
      var10000[53] = (String)Constants.cs<"c",10624>();
      var10000[54] = (String)Constants.cs<"c",10625>();
      var10000[55] = (String)Constants.cs<"c",10626>();
      var10000[56] = (String)Constants.cs<"c",10627>();
      var10000[57] = (String)Constants.cs<"c",10628>();
      var10000[58] = (String)Constants.cs<"c",10629>();
      var10000[59] = (String)Constants.cs<"c",10630>();
      var10000[60] = (String)Constants.cs<"c",10631>();
      var10000[61] = (String)Constants.cs<"c",10632>();
      var10000[62] = (String)Constants.cs<"c",10633>();
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = k[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(l[var4]);
            k[var4] = var5;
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = l[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               k[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     k[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",10634>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",10635>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",19538>(), 0L);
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = l[var4];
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
               k[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",10636>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",19539>(), 0L);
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
                     k[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",10637>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",10638>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",10639>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",19540>(), 0L);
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
         if (var8 != 237 && var8 != 252 && var8 != 170 && var8 != 'H') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 196) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'b') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 237) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 252) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 170) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",10640>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",10641>()))
            .append((String)Constants.cs<"c",10642>())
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

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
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
            (String)Constants.cs<"c",10643>() + (String)Constants.cs<"c",10644>() + var1 + (String)Constants.cs<"c",10645>() + var2.toString(), var5
         );
      }
   }
}
