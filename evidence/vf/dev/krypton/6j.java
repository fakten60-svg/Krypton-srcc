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
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.joml.Matrix4f;

public class 6j extends 5u {
   private 4e 2;
   private 4X 3E;
   private 4X 0;
   private 4j 34;
   private 4X 3r;
   private 4j 3N;
   private 4j 3X;
   private 4e 6;
   private 4e 3;
   private 4T 3a;
   private 4T 9;
   private 4T 3c;
   private 4T 8;
   private final Map 3Z;
   private final Set 3e;
   private final Matrix4f 3O;
   private final 2l 5;
   private final 2l 3A;
   private final 2l 3d;
   private final 2l 1;
   private final 2l 3P;
   private final 2l 4;
   private static final long b = dev.krypton.d.a(-1420796764492732213L, 910369046703164801L, MethodHandles.lookup().lookupClass()).a(137552632847373L);
   private static final long[] c;
   private static final Integer[] d;
   private static final Map e = new HashMap(13);
   private static final Object[] i = new Object[188];
   private static final String[] j = new String[188];

   public _j/* $VF was: 6j*/(long var1) {
      var1 = b ^ var1;
      long var10001 = (var1 ^ (long)Constants.cl<"c",39750>()) & (long)Constants.cl<"c",39751>();
      int var3 = (int)(var10001 >>> 48);
      int var4 = (int)(var10001 << 16 >>> 48);
      int var5 = (int)(var10001 << 32 >>> 32);
      long var6 = (var1 ^ (long)Constants.cl<"c",39752>()) & (long)Constants.cl<"c",39753>();
      super(var6);
      this.3Z = new HashMap();
      this.3e = new HashSet();
      this.3O = new Matrix4f();
      this.5 = new 2l((short)var3, (char)var4, var5);
      this.3A = new 2l((short)var3, (char)var4, var5);
      this.3d = new 2l((short)var3, (char)var4, var5);
      this.1 = new 2l((short)var3, (char)var4, var5);
      this.3P = new 2l((short)var3, (char)var4, var5);
      this.4 = new 2l((short)var3, (char)var4, var5);
   }

   @Override
   public native void _/* $VF was: 0*/(Object[] var1);

   @3T
   public void _/* $VF was: 0*/(71 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/6j.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39754 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39755 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39756 ]
      // 011: land
      // 012: lstore 4
      // 014: dup2
      // 015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39757 ]
      // 018: lxor
      // 019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39758 ]
      // 01c: land
      // 01d: lstore 6
      // 01f: dup2
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39759 ]
      // 023: lxor
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39760 ]
      // 027: land
      // 028: lstore 8
      // 02a: dup2
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39761 ]
      // 02e: lxor
      // 02f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39762 ]
      // 032: land
      // 033: lstore 10
      // 035: dup2
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39763 ]
      // 039: lxor
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39764 ]
      // 03d: land
      // 03e: lstore 12
      // 040: dup2
      // 041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39765 ]
      // 044: lxor
      // 045: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39766 ]
      // 048: land
      // 049: lstore 14
      // 04b: dup2
      // 04c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39767 ]
      // 04f: lxor
      // 050: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39768 ]
      // 053: land
      // 054: lstore 16
      // 056: dup2
      // 057: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39769 ]
      // 05a: lxor
      // 05b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39770 ]
      // 05e: land
      // 05f: lstore 18
      // 061: pop2
      // 062: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 065: astore 31
      // 067: aload 0
      // 068: aload 31
      // 06a: ifnonnull 0ac
      // 06d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39771 ]
      // 070: lload 2
      // 071: invokedynamic Ù (Ljava/lang/Object;JJ)Ldev/krypton/4e; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: lload 4
      // 078: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39772 ]
      // 07b: lload 2
      // 07c: invokedynamic Û (JJ)Ldev/krypton/2d; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: bipush 2
      // 082: anewarray 173
      // 085: dup_x1
      // 086: swap
      // 087: bipush 1
      // 088: swap
      // 089: aastore
      // 08a: dup_x2
      // 08b: dup_x2
      // 08c: pop
      // 08d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 090: bipush 0
      // 091: swap
      // 092: aastore
      // 093: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39773 ]
      // 096: lload 2
      // 097: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: ifne 0ab
      // 09f: goto 0a6
      // 0a2: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a5: athrow
      // 0a6: return
      // 0a7: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0aa: athrow
      // 0ab: aload 0
      // 0ac: aload 31
      // 0ae: ifnonnull 0d5
      // 0b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39774 ]
      // 0b4: lload 2
      // 0b5: invokedynamic Ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39775 ]
      // 0bd: lload 2
      // 0be: invokedynamic Ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: ifnull 0ea
      // 0c6: goto 0cd
      // 0c9: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0cc: athrow
      // 0cd: aload 0
      // 0ce: goto 0d5
      // 0d1: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d4: athrow
      // 0d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39776 ]
      // 0d8: lload 2
      // 0d9: invokedynamic Ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39777 ]
      // 0e1: lload 2
      // 0e2: invokedynamic Ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: ifnonnull 0ef
      // 0ea: return
      // 0eb: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ee: athrow
      // 0ef: aload 1
      // 0f0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39778 ]
      // 0f3: lload 2
      // 0f4: invokedynamic Ù (Ljava/lang/Object;JJ)F bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: fstore 32
      // 0fb: aload 0
      // 0fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39779 ]
      // 0ff: lload 2
      // 100: invokedynamic Ù (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: lload 16
      // 107: bipush 1
      // 108: anewarray 173
      // 10b: dup_x2
      // 10c: dup_x2
      // 10d: pop
      // 10e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 111: bipush 0
      // 112: swap
      // 113: aastore
      // 114: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39780 ]
      // 117: lload 2
      // 118: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: lload 6
      // 11f: bipush 1
      // 120: bipush 3
      // 121: anewarray 173
      // 124: dup_x1
      // 125: swap
      // 126: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 129: bipush 2
      // 12a: swap
      // 12b: aastore
      // 12c: dup_x2
      // 12d: dup_x2
      // 12e: pop
      // 12f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 132: bipush 1
      // 133: swap
      // 134: aastore
      // 135: dup_x1
      // 136: swap
      // 137: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 13a: bipush 0
      // 13b: swap
      // 13c: aastore
      // 13d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39781 ]
      // 140: lload 2
      // 141: invokedynamic S (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: astore 33
      // 148: aload 0
      // 149: aload 0
      // 14a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39782 ]
      // 14d: lload 2
      // 14e: invokedynamic Ù (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: lload 18
      // 155: aload 33
      // 157: bipush 3
      // 158: anewarray 173
      // 15b: dup_x1
      // 15c: swap
      // 15d: bipush 2
      // 15e: swap
      // 15f: aastore
      // 160: dup_x2
      // 161: dup_x2
      // 162: pop
      // 163: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 166: bipush 1
      // 167: swap
      // 168: aastore
      // 169: dup_x1
      // 16a: swap
      // 16b: bipush 0
      // 16c: swap
      // 16d: aastore
      // 16e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39783 ]
      // 171: lload 2
      // 172: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: astore 34
      // 179: aload 0
      // 17a: aload 31
      // 17c: ifnonnull 1a5
      // 17f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39784 ]
      // 182: lload 2
      // 183: invokedynamic Ù (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 188: lload 10
      // 18a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39785 ]
      // 18d: lload 2
      // 18e: invokedynamic b (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 193: ifeq 204
      // 196: goto 19d
      // 199: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 19c: athrow
      // 19d: aload 0
      // 19e: goto 1a5
      // 1a1: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1a4: athrow
      // 1a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39786 ]
      // 1a8: lload 2
      // 1a9: invokedynamic Ù (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ae: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4809 ]
      // 1b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39787 ]
      // 1b4: lload 2
      // 1b5: lxor
      // 1b6: invokedynamic v (IJ)I bsm=dev/krypton/6j.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bb: lload 6
      // 1bd: bipush 1
      // 1be: bipush 3
      // 1bf: anewarray 173
      // 1c2: dup_x1
      // 1c3: swap
      // 1c4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1c7: bipush 2
      // 1c8: swap
      // 1c9: aastore
      // 1ca: dup_x2
      // 1cb: dup_x2
      // 1cc: pop
      // 1cd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1d0: bipush 1
      // 1d1: swap
      // 1d2: aastore
      // 1d3: dup_x1
      // 1d4: swap
      // 1d5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1d8: bipush 0
      // 1d9: swap
      // 1da: aastore
      // 1db: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39788 ]
      // 1de: lload 2
      // 1df: invokedynamic S (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e4: lload 12
      // 1e6: bipush 2
      // 1e7: anewarray 173
      // 1ea: dup_x2
      // 1eb: dup_x2
      // 1ec: pop
      // 1ed: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1f0: bipush 1
      // 1f1: swap
      // 1f2: aastore
      // 1f3: dup_x1
      // 1f4: swap
      // 1f5: bipush 0
      // 1f6: swap
      // 1f7: aastore
      // 1f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39789 ]
      // 1fb: lload 2
      // 1fc: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 201: goto 205
      // 204: aconst_null
      // 205: astore 35
      // 207: aload 0
      // 208: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39790 ]
      // 20b: lload 2
      // 20c: invokedynamic Ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 211: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39791 ]
      // 214: lload 2
      // 215: invokedynamic Ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39792 ]
      // 21d: lload 2
      // 21e: invokedynamic b (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 223: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39793 ]
      // 226: lload 2
      // 227: invokedynamic b (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22c: astore 36
      // 22e: aload 36
      // 230: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39794 ]
      // 233: lload 2
      // 234: invokedynamic b (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 239: ifeq 4ee
      // 23c: aload 36
      // 23e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39795 ]
      // 241: lload 2
      // 242: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 247: checkcast net/minecraft/class_1657
      // 24a: astore 37
      // 24c: aload 37
      // 24e: aload 0
      // 24f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39796 ]
      // 252: lload 2
      // 253: invokedynamic Ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 258: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39797 ]
      // 25b: lload 2
      // 25c: invokedynamic Ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 261: if_acmpne 26b
      // 264: goto 22e
      // 267: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 26a: athrow
      // 26b: fload 32
      // 26d: f2d
      // 26e: aload 37
      // 270: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39798 ]
      // 273: lload 2
      // 274: invokedynamic Ù (Ljava/lang/Object;JJ)D bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 279: aload 37
      // 27b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39799 ]
      // 27e: lload 2
      // 27f: invokedynamic b (Ljava/lang/Object;JJ)D bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 284: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39800 ]
      // 287: lload 2
      // 288: invokedynamic S (DDDJJ)D bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28d: dstore 38
      // 28f: fload 32
      // 291: f2d
      // 292: aload 37
      // 294: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39801 ]
      // 297: lload 2
      // 298: invokedynamic Ù (Ljava/lang/Object;JJ)D bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29d: aload 37
      // 29f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39802 ]
      // 2a2: lload 2
      // 2a3: invokedynamic b (Ljava/lang/Object;JJ)D bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39803 ]
      // 2ab: lload 2
      // 2ac: invokedynamic S (DDDJJ)D bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b1: dstore 40
      // 2b3: fload 32
      // 2b5: f2d
      // 2b6: aload 37
      // 2b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39804 ]
      // 2bb: lload 2
      // 2bc: invokedynamic Ù (Ljava/lang/Object;JJ)D bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c1: aload 37
      // 2c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39805 ]
      // 2c6: lload 2
      // 2c7: invokedynamic b (Ljava/lang/Object;JJ)D bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39806 ]
      // 2cf: lload 2
      // 2d0: invokedynamic S (DDDJJ)D bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d5: dstore 42
      // 2d7: aload 37
      // 2d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39807 ]
      // 2dc: lload 2
      // 2dd: invokedynamic b (Ljava/lang/Object;JJ)Lnet/minecraft/class_238; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e2: astore 44
      // 2e4: dload 38
      // 2e6: aload 37
      // 2e8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39808 ]
      // 2eb: lload 2
      // 2ec: invokedynamic b (Ljava/lang/Object;JJ)D bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f1: dsub
      // 2f2: dstore 45
      // 2f4: dload 40
      // 2f6: aload 37
      // 2f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39809 ]
      // 2fb: lload 2
      // 2fc: invokedynamic b (Ljava/lang/Object;JJ)D bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 301: dsub
      // 302: dstore 47
      // 304: dload 42
      // 306: aload 37
      // 308: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39810 ]
      // 30b: lload 2
      // 30c: invokedynamic b (Ljava/lang/Object;JJ)D bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 311: dsub
      // 312: dstore 49
      // 314: aload 1
      // 315: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39811 ]
      // 318: lload 2
      // 319: invokedynamic Ù (Ljava/lang/Object;JJ)Ldev/krypton/9x; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31e: aload 44
      // 320: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39812 ]
      // 323: lload 2
      // 324: invokedynamic Ù (Ljava/lang/Object;JJ)D bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 329: dload 45
      // 32b: dadd
      // 32c: d2f
      // 32d: f2d
      // 32e: aload 44
      // 330: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39813 ]
      // 333: lload 2
      // 334: invokedynamic Ù (Ljava/lang/Object;JJ)D bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 339: dload 47
      // 33b: dadd
      // 33c: d2f
      // 33d: f2d
      // 33e: aload 44
      // 340: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39814 ]
      // 343: lload 2
      // 344: invokedynamic Ù (Ljava/lang/Object;JJ)D bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 349: dload 49
      // 34b: dadd
      // 34c: d2f
      // 34d: f2d
      // 34e: aload 44
      // 350: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39815 ]
      // 353: lload 2
      // 354: invokedynamic Ù (Ljava/lang/Object;JJ)D bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 359: dload 45
      // 35b: dadd
      // 35c: d2f
      // 35d: f2d
      // 35e: aload 44
      // 360: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39816 ]
      // 363: lload 2
      // 364: invokedynamic Ù (Ljava/lang/Object;JJ)D bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 369: dload 47
      // 36b: dadd
      // 36c: d2f
      // 36d: f2d
      // 36e: aload 44
      // 370: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39817 ]
      // 373: lload 2
      // 374: invokedynamic Ù (Ljava/lang/Object;JJ)D bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 379: dload 49
      // 37b: dadd
      // 37c: d2f
      // 37d: aload 31
      // 37f: ifnonnull 475
      // 382: f2d
      // 383: aload 34
      // 385: aload 34
      // 387: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39818 ]
      // 38a: lload 2
      // 38b: invokedynamic Û (JJ)Ldev/krypton/1H; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 390: bipush 0
      // 391: lload 14
      // 393: bipush 11
      // 395: anewarray 173
      // 398: dup_x2
      // 399: dup_x2
      // 39a: pop
      // 39b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 39e: bipush 10
      // 3a0: swap
      // 3a1: aastore
      // 3a2: dup_x1
      // 3a3: swap
      // 3a4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3a7: bipush 9
      // 3a9: swap
      // 3aa: aastore
      // 3ab: dup_x1
      // 3ac: swap
      // 3ad: bipush 8
      // 3af: swap
      // 3b0: aastore
      // 3b1: dup_x1
      // 3b2: swap
      // 3b3: bipush 7
      // 3b5: swap
      // 3b6: aastore
      // 3b7: dup_x1
      // 3b8: swap
      // 3b9: bipush 6
      // 3bb: swap
      // 3bc: aastore
      // 3bd: dup_x2
      // 3be: dup_x2
      // 3bf: pop
      // 3c0: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3c3: bipush 5
      // 3c4: swap
      // 3c5: aastore
      // 3c6: dup_x2
      // 3c7: dup_x2
      // 3c8: pop
      // 3c9: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3cc: bipush 4
      // 3cd: swap
      // 3ce: aastore
      // 3cf: dup_x2
      // 3d0: dup_x2
      // 3d1: pop
      // 3d2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3d5: bipush 3
      // 3d6: swap
      // 3d7: aastore
      // 3d8: dup_x2
      // 3d9: dup_x2
      // 3da: pop
      // 3db: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3de: bipush 2
      // 3df: swap
      // 3e0: aastore
      // 3e1: dup_x2
      // 3e2: dup_x2
      // 3e3: pop
      // 3e4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3e7: bipush 1
      // 3e8: swap
      // 3e9: aastore
      // 3ea: dup_x2
      // 3eb: dup_x2
      // 3ec: pop
      // 3ed: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3f0: bipush 0
      // 3f1: swap
      // 3f2: aastore
      // 3f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39819 ]
      // 3f6: lload 2
      // 3f7: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fc: aload 0
      // 3fd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39820 ]
      // 400: lload 2
      // 401: invokedynamic Ù (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 406: lload 10
      // 408: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39821 ]
      // 40b: lload 2
      // 40c: invokedynamic b (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 411: ifeq 4e9
      // 414: goto 41b
      // 417: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 41a: athrow
      // 41b: aload 1
      // 41c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39822 ]
      // 41f: lload 2
      // 420: invokedynamic Ù (Ljava/lang/Object;JJ)Ldev/krypton/9x; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 425: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39823 ]
      // 428: lload 2
      // 429: invokedynamic Û (JJ)Lnet/minecraft/class_243; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39824 ]
      // 431: lload 2
      // 432: invokedynamic Ù (Ljava/lang/Object;JJ)D bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 437: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39825 ]
      // 43a: lload 2
      // 43b: invokedynamic Û (JJ)Lnet/minecraft/class_243; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 440: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39826 ]
      // 443: lload 2
      // 444: invokedynamic Ù (Ljava/lang/Object;JJ)D bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 449: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39827 ]
      // 44c: lload 2
      // 44d: invokedynamic Û (JJ)Lnet/minecraft/class_243; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 452: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39828 ]
      // 455: lload 2
      // 456: invokedynamic Ù (Ljava/lang/Object;JJ)D bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45b: dload 38
      // 45d: dload 40
      // 45f: aload 37
      // 461: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39829 ]
      // 464: lload 2
      // 465: invokedynamic b (Ljava/lang/Object;JJ)F bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46a: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 642 ]
      // 46d: fdiv
      // 46e: goto 475
      // 471: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 474: athrow
      // 475: f2d
      // 476: dadd
      // 477: dload 42
      // 479: aload 35
      // 47b: astore 20
      // 47d: dstore 21
      // 47f: dstore 23
      // 481: dstore 25
      // 483: dstore 27
      // 485: dstore 29
      // 487: lload 8
      // 489: dload 29
      // 48b: dload 27
      // 48d: dload 25
      // 48f: dload 23
      // 491: dload 21
      // 493: aload 20
      // 495: bipush 8
      // 497: anewarray 173
      // 49a: dup_x1
      // 49b: swap
      // 49c: bipush 7
      // 49e: swap
      // 49f: aastore
      // 4a0: dup_x2
      // 4a1: dup_x2
      // 4a2: pop
      // 4a3: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4a6: bipush 6
      // 4a8: swap
      // 4a9: aastore
      // 4aa: dup_x2
      // 4ab: dup_x2
      // 4ac: pop
      // 4ad: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4b0: bipush 5
      // 4b1: swap
      // 4b2: aastore
      // 4b3: dup_x2
      // 4b4: dup_x2
      // 4b5: pop
      // 4b6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4b9: bipush 4
      // 4ba: swap
      // 4bb: aastore
      // 4bc: dup_x2
      // 4bd: dup_x2
      // 4be: pop
      // 4bf: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4c2: bipush 3
      // 4c3: swap
      // 4c4: aastore
      // 4c5: dup_x2
      // 4c6: dup_x2
      // 4c7: pop
      // 4c8: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4cb: bipush 2
      // 4cc: swap
      // 4cd: aastore
      // 4ce: dup_x2
      // 4cf: dup_x2
      // 4d0: pop
      // 4d1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4d4: bipush 1
      // 4d5: swap
      // 4d6: aastore
      // 4d7: dup_x2
      // 4d8: dup_x2
      // 4d9: pop
      // 4da: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4dd: bipush 0
      // 4de: swap
      // 4df: aastore
      // 4e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39830 ]
      // 4e3: lload 2
      // 4e4: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e9: aload 31
      // 4eb: ifnull 22e
      // 4ee: return
   }

   @3T
   public void _/* $VF was: 1*/(0a param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 0000: getstatic dev/krypton/6j.b J
      // 0003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39831 ]
      // 0006: lxor
      // 0007: lstore 2
      // 0008: lload 2
      // 0009: dup2
      // 000a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39832 ]
      // 000d: lxor
      // 000e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39833 ]
      // 0011: land
      // 0012: lstore 4
      // 0014: dup2
      // 0015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39834 ]
      // 0018: lxor
      // 0019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39835 ]
      // 001c: land
      // 001d: lstore 6
      // 001f: dup2
      // 0020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39836 ]
      // 0023: lxor
      // 0024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39837 ]
      // 0027: land
      // 0028: lstore 8
      // 002a: dup2
      // 002b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39838 ]
      // 002e: lxor
      // 002f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39839 ]
      // 0032: land
      // 0033: lstore 10
      // 0035: dup2
      // 0036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39840 ]
      // 0039: lxor
      // 003a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39841 ]
      // 003d: land
      // 003e: lstore 12
      // 0040: dup2
      // 0041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39842 ]
      // 0044: lxor
      // 0045: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39843 ]
      // 0048: land
      // 0049: lstore 14
      // 004b: dup2
      // 004c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39844 ]
      // 004f: lxor
      // 0050: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39845 ]
      // 0053: land
      // 0054: lstore 16
      // 0056: dup2
      // 0057: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39846 ]
      // 005a: lxor
      // 005b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39847 ]
      // 005e: land
      // 005f: lstore 18
      // 0061: dup2
      // 0062: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39848 ]
      // 0065: lxor
      // 0066: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39849 ]
      // 0069: land
      // 006a: lstore 20
      // 006c: dup2
      // 006d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39850 ]
      // 0070: lxor
      // 0071: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39851 ]
      // 0074: land
      // 0075: lstore 22
      // 0077: dup2
      // 0078: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39852 ]
      // 007b: lxor
      // 007c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39853 ]
      // 007f: land
      // 0080: lstore 24
      // 0082: dup2
      // 0083: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39854 ]
      // 0086: lxor
      // 0087: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39855 ]
      // 008a: land
      // 008b: lstore 26
      // 008d: dup2
      // 008e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39856 ]
      // 0091: lxor
      // 0092: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39857 ]
      // 0095: land
      // 0096: lstore 28
      // 0098: dup2
      // 0099: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39858 ]
      // 009c: lxor
      // 009d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39859 ]
      // 00a0: land
      // 00a1: lstore 30
      // 00a3: dup2
      // 00a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39860 ]
      // 00a7: lxor
      // 00a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39861 ]
      // 00ab: land
      // 00ac: lstore 32
      // 00ae: dup2
      // 00af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39862 ]
      // 00b2: lxor
      // 00b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39863 ]
      // 00b6: land
      // 00b7: lstore 34
      // 00b9: pop2
      // 00ba: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 00bd: astore 52
      // 00bf: aload 0
      // 00c0: aload 52
      // 00c2: ifnonnull 0104
      // 00c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39864 ]
      // 00c8: lload 2
      // 00c9: invokedynamic Ù (Ljava/lang/Object;JJ)Ldev/krypton/4e; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00ce: lload 4
      // 00d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39865 ]
      // 00d3: lload 2
      // 00d4: invokedynamic Û (JJ)Ldev/krypton/2d; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00d9: bipush 2
      // 00da: anewarray 173
      // 00dd: dup_x1
      // 00de: swap
      // 00df: bipush 1
      // 00e0: swap
      // 00e1: aastore
      // 00e2: dup_x2
      // 00e3: dup_x2
      // 00e4: pop
      // 00e5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 00e8: bipush 0
      // 00e9: swap
      // 00ea: aastore
      // 00eb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39866 ]
      // 00ee: lload 2
      // 00ef: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00f4: ifne 0103
      // 00f7: goto 00fe
      // 00fa: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 00fd: athrow
      // 00fe: return
      // 00ff: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0102: athrow
      // 0103: aload 0
      // 0104: aload 52
      // 0106: ifnonnull 012d
      // 0109: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39867 ]
      // 010c: lload 2
      // 010d: invokedynamic Ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0112: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39868 ]
      // 0115: lload 2
      // 0116: invokedynamic Ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011b: ifnull 0142
      // 011e: goto 0125
      // 0121: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0124: athrow
      // 0125: aload 0
      // 0126: goto 012d
      // 0129: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 012c: athrow
      // 012d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39869 ]
      // 0130: lload 2
      // 0131: invokedynamic Ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0136: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39870 ]
      // 0139: lload 2
      // 013a: invokedynamic Ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013f: ifnonnull 0147
      // 0142: return
      // 0143: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0146: athrow
      // 0147: aload 1
      // 0148: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39871 ]
      // 014b: lload 2
      // 014c: invokedynamic Ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_332; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0151: astore 53
      // 0153: aload 1
      // 0154: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39872 ]
      // 0157: lload 2
      // 0158: invokedynamic Ù (Ljava/lang/Object;JJ)F bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 015d: fstore 54
      // 015f: aload 0
      // 0160: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39873 ]
      // 0163: lload 2
      // 0164: invokedynamic Ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0169: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39874 ]
      // 016c: lload 2
      // 016d: invokedynamic b (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0172: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39875 ]
      // 0175: lload 2
      // 0176: invokedynamic b (Ljava/lang/Object;JJ)I bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 017b: i2d
      // 017c: dstore 55
      // 017e: aload 0
      // 017f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39876 ]
      // 0182: lload 2
      // 0183: invokedynamic Ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0188: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39877 ]
      // 018b: lload 2
      // 018c: invokedynamic b (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0191: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39878 ]
      // 0194: lload 2
      // 0195: invokedynamic b (Ljava/lang/Object;JJ)I bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 019a: i2d
      // 019b: dload 55
      // 019d: ddiv
      // 019e: d2f
      // 019f: fstore 57
      // 01a1: aload 0
      // 01a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39879 ]
      // 01a5: lload 2
      // 01a6: invokedynamic Ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39880 ]
      // 01ae: lload 2
      // 01af: invokedynamic b (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39881 ]
      // 01b7: lload 2
      // 01b8: invokedynamic b (Ljava/lang/Object;JJ)I bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01bd: i2d
      // 01be: dload 55
      // 01c0: ddiv
      // 01c1: d2f
      // 01c2: fstore 58
      // 01c4: aload 0
      // 01c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39882 ]
      // 01c8: lload 2
      // 01c9: invokedynamic Ù (Ljava/lang/Object;JJ)Lorg/joml/Matrix4f; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01ce: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39883 ]
      // 01d1: lload 2
      // 01d2: invokedynamic Û (JJ)Lorg/joml/Matrix4f; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39884 ]
      // 01da: lload 2
      // 01db: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Lorg/joml/Matrix4f; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01e0: pop
      // 01e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39885 ]
      // 01e4: lload 2
      // 01e5: invokedynamic Û (JJ)Z bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01ea: istore 59
      // 01ec: lload 32
      // 01ee: bipush 1
      // 01ef: anewarray 173
      // 01f2: dup_x2
      // 01f3: dup_x2
      // 01f4: pop
      // 01f5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 01f8: bipush 0
      // 01f9: swap
      // 01fa: aastore
      // 01fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39886 ]
      // 01fe: lload 2
      // 01ff: invokedynamic S (Ljava/lang/Object;JJ)V bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0204: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39887 ]
      // 0207: lload 2
      // 0208: invokedynamic Û (JJ)Ldev/krypton/2z; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 020d: lload 16
      // 020f: bipush 1
      // 0210: anewarray 173
      // 0213: dup_x2
      // 0214: dup_x2
      // 0215: pop
      // 0216: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0219: bipush 0
      // 021a: swap
      // 021b: aastore
      // 021c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39888 ]
      // 021f: lload 2
      // 0220: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0225: aload 0
      // 0226: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39889 ]
      // 0229: lload 2
      // 022a: invokedynamic Ù (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 022f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39890 ]
      // 0232: lload 2
      // 0233: invokedynamic b (Ljava/lang/Object;JJ)V bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0238: aload 0
      // 0239: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39891 ]
      // 023c: lload 2
      // 023d: invokedynamic Ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0242: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39892 ]
      // 0245: lload 2
      // 0246: invokedynamic Ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39893 ]
      // 024e: lload 2
      // 024f: invokedynamic b (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0254: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39894 ]
      // 0257: lload 2
      // 0258: invokedynamic b (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 025d: astore 60
      // 025f: aload 60
      // 0261: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39895 ]
      // 0264: lload 2
      // 0265: invokedynamic b (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026a: ifeq 02ad
      // 026d: aload 60
      // 026f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39896 ]
      // 0272: lload 2
      // 0273: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0278: checkcast net/minecraft/class_1657
      // 027b: astore 61
      // 027d: aload 0
      // 027e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39897 ]
      // 0281: lload 2
      // 0282: invokedynamic Ù (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0287: aload 52
      // 0289: ifnonnull 02c0
      // 028c: aload 61
      // 028e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39898 ]
      // 0291: lload 2
      // 0292: invokedynamic b (Ljava/lang/Object;JJ)Ljava/util/UUID; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0297: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39899 ]
      // 029a: lload 2
      // 029b: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a0: pop
      // 02a1: aload 52
      // 02a3: ifnull 025f
      // 02a6: goto 02ad
      // 02a9: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 02ac: athrow
      // 02ad: aload 0
      // 02ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39900 ]
      // 02b1: lload 2
      // 02b2: invokedynamic Ù (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39901 ]
      // 02ba: lload 2
      // 02bb: invokedynamic b (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02c0: aload 0
      // 02c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39902 ]
      // 02c4: lload 2
      // 02c5: invokedynamic Ù (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39903 ]
      // 02cd: lload 2
      // 02ce: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d3: pop
      // 02d4: aload 0
      // 02d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39904 ]
      // 02d8: lload 2
      // 02d9: invokedynamic Ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39905 ]
      // 02e1: lload 2
      // 02e2: invokedynamic Ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39906 ]
      // 02ea: lload 2
      // 02eb: invokedynamic b (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39907 ]
      // 02f3: lload 2
      // 02f4: invokedynamic b (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f9: astore 60
      // 02fb: aload 60
      // 02fd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39908 ]
      // 0300: lload 2
      // 0301: invokedynamic b (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0306: ifeq 1237
      // 0309: aload 60
      // 030b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39909 ]
      // 030e: lload 2
      // 030f: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0314: checkcast net/minecraft/class_1657
      // 0317: astore 61
      // 0319: aload 52
      // 031b: ifnonnull 1280
      // 031e: aload 61
      // 0320: aload 0
      // 0321: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39910 ]
      // 0324: lload 2
      // 0325: invokedynamic Ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39911 ]
      // 032d: lload 2
      // 032e: invokedynamic Ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0333: if_acmpne 0344
      // 0336: goto 033d
      // 0339: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 033c: athrow
      // 033d: goto 02fb
      // 0340: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0343: athrow
      // 0344: fload 54
      // 0346: f2d
      // 0347: aload 61
      // 0349: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39912 ]
      // 034c: lload 2
      // 034d: invokedynamic Ù (Ljava/lang/Object;JJ)D bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0352: aload 61
      // 0354: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39913 ]
      // 0357: lload 2
      // 0358: invokedynamic b (Ljava/lang/Object;JJ)D bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39914 ]
      // 0360: lload 2
      // 0361: invokedynamic S (DDDJJ)D bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0366: dstore 62
      // 0368: fload 54
      // 036a: f2d
      // 036b: aload 61
      // 036d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39915 ]
      // 0370: lload 2
      // 0371: invokedynamic Ù (Ljava/lang/Object;JJ)D bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0376: aload 61
      // 0378: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39916 ]
      // 037b: lload 2
      // 037c: invokedynamic b (Ljava/lang/Object;JJ)D bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0381: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39917 ]
      // 0384: lload 2
      // 0385: invokedynamic S (DDDJJ)D bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038a: dstore 64
      // 038c: fload 54
      // 038e: f2d
      // 038f: aload 61
      // 0391: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39918 ]
      // 0394: lload 2
      // 0395: invokedynamic Ù (Ljava/lang/Object;JJ)D bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039a: aload 61
      // 039c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39919 ]
      // 039f: lload 2
      // 03a0: invokedynamic b (Ljava/lang/Object;JJ)D bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39920 ]
      // 03a8: lload 2
      // 03a9: invokedynamic S (DDDJJ)D bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03ae: dstore 66
      // 03b0: aload 61
      // 03b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39921 ]
      // 03b5: lload 2
      // 03b6: invokedynamic b (Ljava/lang/Object;JJ)F bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03bb: fstore 68
      // 03bd: dload 62
      // 03bf: dload 64
      // 03c1: dload 66
      // 03c3: lload 18
      // 03c5: bipush 4
      // 03c6: anewarray 173
      // 03c9: dup_x2
      // 03ca: dup_x2
      // 03cb: pop
      // 03cc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 03cf: bipush 3
      // 03d0: swap
      // 03d1: aastore
      // 03d2: dup_x2
      // 03d3: dup_x2
      // 03d4: pop
      // 03d5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 03d8: bipush 2
      // 03d9: swap
      // 03da: aastore
      // 03db: dup_x2
      // 03dc: dup_x2
      // 03dd: pop
      // 03de: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 03e1: bipush 1
      // 03e2: swap
      // 03e3: aastore
      // 03e4: dup_x2
      // 03e5: dup_x2
      // 03e6: pop
      // 03e7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 03ea: bipush 0
      // 03eb: swap
      // 03ec: aastore
      // 03ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39922 ]
      // 03f0: lload 2
      // 03f1: invokedynamic S (Ljava/lang/Object;JJ)Lorg/joml/Vector3f; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f6: astore 69
      // 03f8: dload 62
      // 03fa: dload 64
      // 03fc: fload 68
      // 03fe: f2d
      // 03ff: dadd
      // 0400: dload 66
      // 0402: lload 18
      // 0404: bipush 4
      // 0405: anewarray 173
      // 0408: dup_x2
      // 0409: dup_x2
      // 040a: pop
      // 040b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 040e: bipush 3
      // 040f: swap
      // 0410: aastore
      // 0411: dup_x2
      // 0412: dup_x2
      // 0413: pop
      // 0414: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0417: bipush 2
      // 0418: swap
      // 0419: aastore
      // 041a: dup_x2
      // 041b: dup_x2
      // 041c: pop
      // 041d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0420: bipush 1
      // 0421: swap
      // 0422: aastore
      // 0423: dup_x2
      // 0424: dup_x2
      // 0425: pop
      // 0426: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0429: bipush 0
      // 042a: swap
      // 042b: aastore
      // 042c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39923 ]
      // 042f: lload 2
      // 0430: invokedynamic S (Ljava/lang/Object;JJ)Lorg/joml/Vector3f; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0435: astore 70
      // 0437: aload 69
      // 0439: aload 52
      // 043b: ifnonnull 044a
      // 043e: ifnull 02fb
      // 0441: goto 0448
      // 0444: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0447: athrow
      // 0448: aload 70
      // 044a: aload 52
      // 044c: ifnonnull 045e
      // 044f: ifnonnull 045c
      // 0452: goto 0459
      // 0455: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0458: athrow
      // 0459: goto 02fb
      // 045c: aload 70
      // 045e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39924 ]
      // 0461: lload 2
      // 0462: invokedynamic Ù (Ljava/lang/Object;JJ)F bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0467: aload 69
      // 0469: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39925 ]
      // 046c: lload 2
      // 046d: invokedynamic Ù (Ljava/lang/Object;JJ)F bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0472: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39926 ]
      // 0475: lload 2
      // 0476: invokedynamic S (FFJJ)F bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047b: fstore 71
      // 047d: aload 70
      // 047f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39927 ]
      // 0482: lload 2
      // 0483: invokedynamic Ù (Ljava/lang/Object;JJ)F bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0488: aload 69
      // 048a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39928 ]
      // 048d: lload 2
      // 048e: invokedynamic Ù (Ljava/lang/Object;JJ)F bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0493: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39929 ]
      // 0496: lload 2
      // 0497: invokedynamic S (FFJJ)F bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049c: fstore 72
      // 049e: aload 69
      // 04a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39930 ]
      // 04a3: lload 2
      // 04a4: invokedynamic Ù (Ljava/lang/Object;JJ)F bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a9: aload 70
      // 04ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39931 ]
      // 04ae: lload 2
      // 04af: invokedynamic Ù (Ljava/lang/Object;JJ)F bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b4: fadd
      // 04b5: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 643 ]
      // 04b8: fdiv
      // 04b9: fstore 73
      // 04bb: fload 72
      // 04bd: fload 71
      // 04bf: fsub
      // 04c0: fstore 74
      // 04c2: fload 74
      // 04c4: aload 52
      // 04c6: ifnonnull 04ef
      // 04c9: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 644 ]
      // 04cc: fcmpg
      // 04cd: ifge 04de
      // 04d0: goto 04d7
      // 04d3: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 04d6: athrow
      // 04d7: goto 02fb
      // 04da: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 04dd: athrow
      // 04de: fload 57
      // 04e0: fload 58
      // 04e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39932 ]
      // 04e5: lload 2
      // 04e6: invokedynamic S (FFJJ)F bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04eb: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 645 ]
      // 04ee: fmul
      // 04ef: fstore 75
      // 04f1: fload 74
      // 04f3: aload 52
      // 04f5: ifnonnull 0523
      // 04f8: fload 75
      // 04fa: fcmpl
      // 04fb: ifle 050c
      // 04fe: goto 0505
      // 0501: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0504: athrow
      // 0505: goto 02fb
      // 0508: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 050b: athrow
      // 050c: aload 61
      // 050e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39933 ]
      // 0511: lload 2
      // 0512: invokedynamic b (Ljava/lang/Object;JJ)F bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0517: aload 61
      // 0519: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39934 ]
      // 051c: lload 2
      // 051d: invokedynamic b (Ljava/lang/Object;JJ)F bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0522: fdiv
      // 0523: fstore 76
      // 0525: fload 74
      // 0527: fload 76
      // 0529: fmul
      // 052a: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 646 ]
      // 052d: fdiv
      // 052e: fstore 77
      // 0530: fload 74
      // 0532: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 647 ]
      // 0535: fdiv
      // 0536: fstore 78
      // 0538: fload 71
      // 053a: fload 72
      // 053c: fadd
      // 053d: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 648 ]
      // 0540: fdiv
      // 0541: fstore 79
      // 0543: aload 61
      // 0545: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39935 ]
      // 0548: lload 2
      // 0549: invokedynamic b (Ljava/lang/Object;JJ)Ljava/util/UUID; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054e: astore 80
      // 0550: aload 0
      // 0551: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39936 ]
      // 0554: lload 2
      // 0555: invokedynamic Ù (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055a: aload 80
      // 055c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39937 ]
      // 055f: lload 2
      // 0560: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0565: checkcast [F
      // 0568: astore 81
      // 056a: aload 81
      // 056c: aload 52
      // 056e: ifnonnull 06c2
      // 0571: ifnull 0699
      // 0574: goto 057b
      // 0577: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 057a: athrow
      // 057b: aload 81
      // 057d: bipush 0
      // 057e: faload
      // 057f: aload 52
      // 0581: ifnonnull 05a7
      // 0584: goto 058b
      // 0587: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 058a: athrow
      // 058b: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 649 ]
      // 058e: fcmpl
      // 058f: ifle 05aa
      // 0592: goto 0599
      // 0595: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0598: athrow
      // 0599: fload 77
      // 059b: aload 81
      // 059d: bipush 0
      // 059e: faload
      // 059f: fdiv
      // 05a0: goto 05a7
      // 05a3: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 05a6: athrow
      // 05a7: goto 05ad
      // 05aa: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 650 ]
      // 05ad: fstore 82
      // 05af: aload 81
      // 05b1: bipush 1
      // 05b2: faload
      // 05b3: aload 52
      // 05b5: ifnonnull 05d4
      // 05b8: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 651 ]
      // 05bb: fcmpl
      // 05bc: ifle 05d7
      // 05bf: goto 05c6
      // 05c2: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 05c5: athrow
      // 05c6: fload 78
      // 05c8: aload 81
      // 05ca: bipush 1
      // 05cb: faload
      // 05cc: fdiv
      // 05cd: goto 05d4
      // 05d0: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 05d3: athrow
      // 05d4: goto 05da
      // 05d7: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 652 ]
      // 05da: fstore 83
      // 05dc: fload 82
      // 05de: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 653 ]
      // 05e1: fcmpl
      // 05e2: aload 52
      // 05e4: ifnonnull 0646
      // 05e7: ifgt 0645
      // 05ea: goto 05f1
      // 05ed: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 05f0: athrow
      // 05f1: fload 82
      // 05f3: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 654 ]
      // 05f6: fcmpg
      // 05f7: aload 52
      // 05f9: ifnonnull 0646
      // 05fc: goto 0603
      // 05ff: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0602: athrow
      // 0603: iflt 0645
      // 0606: goto 060d
      // 0609: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 060c: athrow
      // 060d: fload 83
      // 060f: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 655 ]
      // 0612: fcmpl
      // 0613: aload 52
      // 0615: ifnonnull 0646
      // 0618: goto 061f
      // 061b: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 061e: athrow
      // 061f: ifgt 0645
      // 0622: goto 0629
      // 0625: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0628: athrow
      // 0629: fload 83
      // 062b: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 656 ]
      // 062e: fcmpg
      // 062f: aload 52
      // 0631: ifnonnull 0646
      // 0634: goto 063b
      // 0637: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 063a: athrow
      // 063b: ifge 0649
      // 063e: goto 0645
      // 0641: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0644: athrow
      // 0645: bipush 1
      // 0646: goto 064a
      // 0649: bipush 0
      // 064a: istore 84
      // 064c: aload 52
      // 064e: ifnonnull 0694
      // 0651: iload 84
      // 0653: ifne 0688
      // 0656: goto 065d
      // 0659: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 065c: athrow
      // 065d: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 657 ]
      // 0660: fstore 85
      // 0662: fload 85
      // 0664: aload 81
      // 0666: bipush 0
      // 0667: faload
      // 0668: fload 77
      // 066a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39938 ]
      // 066d: lload 2
      // 066e: invokedynamic S (FFFJJ)F bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0673: fstore 77
      // 0675: fload 85
      // 0677: aload 81
      // 0679: bipush 1
      // 067a: faload
      // 067b: fload 78
      // 067d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39939 ]
      // 0680: lload 2
      // 0681: invokedynamic S (FFFJJ)F bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0686: fstore 78
      // 0688: aload 81
      // 068a: bipush 0
      // 068b: fload 77
      // 068d: fastore
      // 068e: aload 81
      // 0690: bipush 1
      // 0691: fload 78
      // 0693: fastore
      // 0694: aload 52
      // 0696: ifnull 06c3
      // 0699: aload 0
      // 069a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39940 ]
      // 069d: lload 2
      // 069e: invokedynamic Ù (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a3: aload 80
      // 06a5: bipush 2
      // 06a6: newarray 6
      // 06a8: dup
      // 06a9: bipush 0
      // 06aa: fload 77
      // 06ac: fastore
      // 06ad: dup
      // 06ae: bipush 1
      // 06af: fload 78
      // 06b1: fastore
      // 06b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39941 ]
      // 06b5: lload 2
      // 06b6: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06bb: goto 06c2
      // 06be: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 06c1: athrow
      // 06c2: pop
      // 06c3: fload 73
      // 06c5: fload 77
      // 06c7: fsub
      // 06c8: fstore 82
      // 06ca: fload 73
      // 06cc: fload 77
      // 06ce: fadd
      // 06cf: fstore 83
      // 06d1: fload 79
      // 06d3: fload 78
      // 06d5: fsub
      // 06d6: fstore 71
      // 06d8: fload 79
      // 06da: fload 78
      // 06dc: fadd
      // 06dd: fstore 72
      // 06df: fload 82
      // 06e1: f2d
      // 06e2: dload 55
      // 06e4: dmul
      // 06e5: dstore 84
      // 06e7: fload 71
      // 06e9: f2d
      // 06ea: dload 55
      // 06ec: dmul
      // 06ed: dstore 86
      // 06ef: fload 83
      // 06f1: f2d
      // 06f2: dload 55
      // 06f4: dmul
      // 06f5: dstore 88
      // 06f7: fload 72
      // 06f9: f2d
      // 06fa: dload 55
      // 06fc: dmul
      // 06fd: dstore 90
      // 06ff: dload 90
      // 0701: dload 86
      // 0703: dsub
      // 0704: dstore 92
      // 0706: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2338 ]
      // 0709: dstore 94
      // 070b: dload 92
      // 070d: aload 0
      // 070e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39942 ]
      // 0711: lload 2
      // 0712: invokedynamic Ù (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0717: lload 12
      // 0719: bipush 1
      // 071a: anewarray 173
      // 071d: dup_x2
      // 071e: dup_x2
      // 071f: pop
      // 0720: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0723: bipush 0
      // 0724: swap
      // 0725: aastore
      // 0726: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39943 ]
      // 0729: lload 2
      // 072a: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072f: dmul
      // 0730: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2339 ]
      // 0733: dmul
      // 0734: dstore 96
      // 0736: aload 0
      // 0737: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39944 ]
      // 073a: lload 2
      // 073b: invokedynamic Ù (Ljava/lang/Object;JJ)Ldev/krypton/4T; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0740: lload 28
      // 0742: bipush 1
      // 0743: anewarray 173
      // 0746: dup_x2
      // 0747: dup_x2
      // 0748: pop
      // 0749: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 074c: bipush 0
      // 074d: swap
      // 074e: aastore
      // 074f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39945 ]
      // 0752: lload 2
      // 0753: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0758: astore 98
      // 075a: aload 0
      // 075b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39946 ]
      // 075e: lload 2
      // 075f: invokedynamic Ù (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0764: aload 52
      // 0766: ifnonnull 0881
      // 0769: lload 14
      // 076b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39947 ]
      // 076e: lload 2
      // 076f: invokedynamic b (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0774: ifeq 086b
      // 0777: goto 077e
      // 077a: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 077d: athrow
      // 077e: aload 61
      // 0780: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39948 ]
      // 0783: lload 2
      // 0784: invokedynamic Ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0789: aload 52
      // 078b: ifnonnull 088c
      // 078e: goto 0795
      // 0791: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0794: athrow
      // 0795: ifle 086b
      // 0798: goto 079f
      // 079b: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 079e: athrow
      // 079f: aload 61
      // 07a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39949 ]
      // 07a4: lload 2
      // 07a5: invokedynamic Ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07aa: i2f
      // 07ab: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 658 ]
      // 07ae: fdiv
      // 07af: fstore 99
      // 07b1: aload 0
      // 07b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39950 ]
      // 07b5: lload 2
      // 07b6: invokedynamic Ù (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07bb: fload 99
      // 07bd: aload 98
      // 07bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39951 ]
      // 07c2: lload 2
      // 07c3: invokedynamic Ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c8: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4810 ]
      // 07cb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39952 ]
      // 07ce: lload 2
      // 07cf: lxor
      // 07d0: invokedynamic v (IJ)I bsm=dev/krypton/6j.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39953 ]
      // 07d8: lload 2
      // 07d9: invokedynamic S (FIIJJ)I bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07de: lload 6
      // 07e0: dup2_x1
      // 07e1: pop2
      // 07e2: fload 99
      // 07e4: aload 98
      // 07e6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39954 ]
      // 07e9: lload 2
      // 07ea: invokedynamic Ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07ef: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4811 ]
      // 07f2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39955 ]
      // 07f5: lload 2
      // 07f6: lxor
      // 07f7: invokedynamic v (IJ)I bsm=dev/krypton/6j.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39956 ]
      // 07ff: lload 2
      // 0800: invokedynamic S (FIIJJ)I bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0805: fload 99
      // 0807: aload 98
      // 0809: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39957 ]
      // 080c: lload 2
      // 080d: invokedynamic Ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0812: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4812 ]
      // 0815: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39958 ]
      // 0818: lload 2
      // 0819: lxor
      // 081a: invokedynamic v (IJ)I bsm=dev/krypton/6j.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39959 ]
      // 0822: lload 2
      // 0823: invokedynamic S (FIIJJ)I bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0828: aload 98
      // 082a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39960 ]
      // 082d: lload 2
      // 082e: invokedynamic Ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0833: bipush 5
      // 0834: anewarray 173
      // 0837: dup_x1
      // 0838: swap
      // 0839: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 083c: bipush 4
      // 083d: swap
      // 083e: aastore
      // 083f: dup_x1
      // 0840: swap
      // 0841: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0844: bipush 3
      // 0845: swap
      // 0846: aastore
      // 0847: dup_x1
      // 0848: swap
      // 0849: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 084c: bipush 2
      // 084d: swap
      // 084e: aastore
      // 084f: dup_x1
      // 0850: swap
      // 0851: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0854: bipush 1
      // 0855: swap
      // 0856: aastore
      // 0857: dup_x2
      // 0858: dup_x2
      // 0859: pop
      // 085a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 085d: bipush 0
      // 085e: swap
      // 085f: aastore
      // 0860: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39961 ]
      // 0863: lload 2
      // 0864: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0869: astore 98
      // 086b: aload 0
      // 086c: aload 52
      // 086e: ifnonnull 0a42
      // 0871: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39962 ]
      // 0874: lload 2
      // 0875: invokedynamic Ù (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087a: goto 0881
      // 087d: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0880: athrow
      // 0881: lload 14
      // 0883: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39963 ]
      // 0886: lload 2
      // 0887: invokedynamic b (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088c: ifeq 09b9
      // 088f: aload 0
      // 0890: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39964 ]
      // 0893: lload 2
      // 0894: invokedynamic Ù (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0899: aload 0
      // 089a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39965 ]
      // 089d: lload 2
      // 089e: invokedynamic Ù (Ljava/lang/Object;JJ)Ldev/krypton/4T; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a3: lload 28
      // 08a5: bipush 1
      // 08a6: anewarray 173
      // 08a9: dup_x2
      // 08aa: dup_x2
      // 08ab: pop
      // 08ac: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 08af: bipush 0
      // 08b0: swap
      // 08b1: aastore
      // 08b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39966 ]
      // 08b5: lload 2
      // 08b6: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08bb: lload 20
      // 08bd: bipush 2
      // 08be: anewarray 173
      // 08c1: dup_x2
      // 08c2: dup_x2
      // 08c3: pop
      // 08c4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 08c7: bipush 1
      // 08c8: swap
      // 08c9: aastore
      // 08ca: dup_x1
      // 08cb: swap
      // 08cc: bipush 0
      // 08cd: swap
      // 08ce: aastore
      // 08cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39967 ]
      // 08d2: lload 2
      // 08d3: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d8: aload 0
      // 08d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39968 ]
      // 08dc: lload 2
      // 08dd: invokedynamic Ù (Ljava/lang/Object;JJ)Ldev/krypton/4T; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e2: lload 28
      // 08e4: bipush 1
      // 08e5: anewarray 173
      // 08e8: dup_x2
      // 08e9: dup_x2
      // 08ea: pop
      // 08eb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 08ee: bipush 0
      // 08ef: swap
      // 08f0: aastore
      // 08f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39969 ]
      // 08f4: lload 2
      // 08f5: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08fa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39970 ]
      // 08fd: lload 2
      // 08fe: invokedynamic Ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0903: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4813 ]
      // 0906: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39971 ]
      // 0909: lload 2
      // 090a: lxor
      // 090b: invokedynamic v (IJ)I bsm=dev/krypton/6j.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0910: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39972 ]
      // 0913: lload 2
      // 0914: invokedynamic S (IIJJ)I bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0919: lload 22
      // 091b: dup2_x1
      // 091c: pop2
      // 091d: bipush 2
      // 091e: anewarray 173
      // 0921: dup_x1
      // 0922: swap
      // 0923: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0926: bipush 1
      // 0927: swap
      // 0928: aastore
      // 0929: dup_x2
      // 092a: dup_x2
      // 092b: pop
      // 092c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 092f: bipush 0
      // 0930: swap
      // 0931: aastore
      // 0932: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39973 ]
      // 0935: lload 2
      // 0936: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093b: astore 99
      // 093d: aload 99
      // 093f: lload 8
      // 0941: dload 84
      // 0943: dload 86
      // 0945: dload 88
      // 0947: dload 90
      // 0949: dload 94
      // 094b: dload 94
      // 094d: dload 94
      // 094f: dload 94
      // 0951: bipush 10
      // 0953: anewarray 173
      // 0956: dup_x2
      // 0957: dup_x2
      // 0958: pop
      // 0959: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 095c: bipush 9
      // 095e: swap
      // 095f: aastore
      // 0960: dup_x2
      // 0961: dup_x2
      // 0962: pop
      // 0963: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0966: bipush 8
      // 0968: swap
      // 0969: aastore
      // 096a: dup_x2
      // 096b: dup_x2
      // 096c: pop
      // 096d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0970: bipush 7
      // 0972: swap
      // 0973: aastore
      // 0974: dup_x2
      // 0975: dup_x2
      // 0976: pop
      // 0977: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 097a: bipush 6
      // 097c: swap
      // 097d: aastore
      // 097e: dup_x2
      // 097f: dup_x2
      // 0980: pop
      // 0981: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0984: bipush 5
      // 0985: swap
      // 0986: aastore
      // 0987: dup_x2
      // 0988: dup_x2
      // 0989: pop
      // 098a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 098d: bipush 4
      // 098e: swap
      // 098f: aastore
      // 0990: dup_x2
      // 0991: dup_x2
      // 0992: pop
      // 0993: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0996: bipush 3
      // 0997: swap
      // 0998: aastore
      // 0999: dup_x2
      // 099a: dup_x2
      // 099b: pop
      // 099c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 099f: bipush 2
      // 09a0: swap
      // 09a1: aastore
      // 09a2: dup_x2
      // 09a3: dup_x2
      // 09a4: pop
      // 09a5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 09a8: bipush 1
      // 09a9: swap
      // 09aa: aastore
      // 09ab: dup_x1
      // 09ac: swap
      // 09ad: bipush 0
      // 09ae: swap
      // 09af: aastore
      // 09b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39974 ]
      // 09b3: lload 2
      // 09b4: invokedynamic S (Ljava/lang/Object;JJ)V bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b9: aload 98
      // 09bb: dload 84
      // 09bd: dload 86
      // 09bf: dload 88
      // 09c1: dload 90
      // 09c3: dload 94
      // 09c5: dload 94
      // 09c7: dload 94
      // 09c9: dload 94
      // 09cb: lload 10
      // 09cd: dload 96
      // 09cf: bipush 11
      // 09d1: anewarray 173
      // 09d4: dup_x2
      // 09d5: dup_x2
      // 09d6: pop
      // 09d7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 09da: bipush 10
      // 09dc: swap
      // 09dd: aastore
      // 09de: dup_x2
      // 09df: dup_x2
      // 09e0: pop
      // 09e1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 09e4: bipush 9
      // 09e6: swap
      // 09e7: aastore
      // 09e8: dup_x2
      // 09e9: dup_x2
      // 09ea: pop
      // 09eb: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 09ee: bipush 8
      // 09f0: swap
      // 09f1: aastore
      // 09f2: dup_x2
      // 09f3: dup_x2
      // 09f4: pop
      // 09f5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 09f8: bipush 7
      // 09fa: swap
      // 09fb: aastore
      // 09fc: dup_x2
      // 09fd: dup_x2
      // 09fe: pop
      // 09ff: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0a02: bipush 6
      // 0a04: swap
      // 0a05: aastore
      // 0a06: dup_x2
      // 0a07: dup_x2
      // 0a08: pop
      // 0a09: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0a0c: bipush 5
      // 0a0d: swap
      // 0a0e: aastore
      // 0a0f: dup_x2
      // 0a10: dup_x2
      // 0a11: pop
      // 0a12: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0a15: bipush 4
      // 0a16: swap
      // 0a17: aastore
      // 0a18: dup_x2
      // 0a19: dup_x2
      // 0a1a: pop
      // 0a1b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0a1e: bipush 3
      // 0a1f: swap
      // 0a20: aastore
      // 0a21: dup_x2
      // 0a22: dup_x2
      // 0a23: pop
      // 0a24: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0a27: bipush 2
      // 0a28: swap
      // 0a29: aastore
      // 0a2a: dup_x2
      // 0a2b: dup_x2
      // 0a2c: pop
      // 0a2d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0a30: bipush 1
      // 0a31: swap
      // 0a32: aastore
      // 0a33: dup_x1
      // 0a34: swap
      // 0a35: bipush 0
      // 0a36: swap
      // 0a37: aastore
      // 0a38: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39975 ]
      // 0a3b: lload 2
      // 0a3c: invokedynamic S (Ljava/lang/Object;JJ)V bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a41: aload 0
      // 0a42: aload 52
      // 0a44: ifnonnull 1143
      // 0a47: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39976 ]
      // 0a4a: lload 2
      // 0a4b: invokedynamic Ù (Ljava/lang/Object;JJ)Ldev/krypton/4e; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a50: lload 4
      // 0a52: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39977 ]
      // 0a55: lload 2
      // 0a56: invokedynamic Û (JJ)Ldev/krypton/0y; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5b: bipush 2
      // 0a5c: anewarray 173
      // 0a5f: dup_x1
      // 0a60: swap
      // 0a61: bipush 1
      // 0a62: swap
      // 0a63: aastore
      // 0a64: dup_x2
      // 0a65: dup_x2
      // 0a66: pop
      // 0a67: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a6a: bipush 0
      // 0a6b: swap
      // 0a6c: aastore
      // 0a6d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39978 ]
      // 0a70: lload 2
      // 0a71: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a76: ifne 1142
      // 0a79: goto 0a80
      // 0a7c: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a7f: athrow
      // 0a80: fload 57
      // 0a82: f2d
      // 0a83: dload 55
      // 0a85: dmul
      // 0a86: dstore 99
      // 0a88: fload 58
      // 0a8a: f2d
      // 0a8b: dload 55
      // 0a8d: dmul
      // 0a8e: dstore 101
      // 0a90: dload 88
      // 0a92: dload 84
      // 0a94: dsub
      // 0a95: dstore 103
      // 0a97: dload 92
      // 0a99: dload 101
      // 0a9b: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2340 ]
      // 0a9e: dmul
      // 0a9f: dcmpg
      // 0aa0: aload 52
      // 0aa2: ifnonnull 1157
      // 0aa5: ifge 1142
      // 0aa8: goto 0aaf
      // 0aab: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0aae: athrow
      // 0aaf: dload 103
      // 0ab1: dload 99
      // 0ab3: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2341 ]
      // 0ab6: dmul
      // 0ab7: dcmpg
      // 0ab8: aload 52
      // 0aba: ifnonnull 1157
      // 0abd: goto 0ac4
      // 0ac0: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ac3: athrow
      // 0ac4: ifge 1142
      // 0ac7: goto 0ace
      // 0aca: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0acd: athrow
      // 0ace: aload 61
      // 0ad0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39979 ]
      // 0ad3: lload 2
      // 0ad4: invokedynamic b (Ljava/lang/Object;JJ)F bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad9: aload 61
      // 0adb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39980 ]
      // 0ade: lload 2
      // 0adf: invokedynamic b (Ljava/lang/Object;JJ)F bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae4: fdiv
      // 0ae5: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 659 ]
      // 0ae8: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 660 ]
      // 0aeb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39981 ]
      // 0aee: lload 2
      // 0aef: invokedynamic S (FFFJJ)F bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af4: fstore 105
      // 0af6: aload 0
      // 0af7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39982 ]
      // 0afa: lload 2
      // 0afb: invokedynamic Ù (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b00: aload 0
      // 0b01: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39983 ]
      // 0b04: lload 2
      // 0b05: invokedynamic Ù (Ljava/lang/Object;JJ)Ldev/krypton/4T; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0a: lload 26
      // 0b0c: bipush 1
      // 0b0d: anewarray 173
      // 0b10: dup_x2
      // 0b11: dup_x2
      // 0b12: pop
      // 0b13: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b16: bipush 0
      // 0b17: swap
      // 0b18: aastore
      // 0b19: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39984 ]
      // 0b1c: lload 2
      // 0b1d: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b22: lload 20
      // 0b24: bipush 2
      // 0b25: anewarray 173
      // 0b28: dup_x2
      // 0b29: dup_x2
      // 0b2a: pop
      // 0b2b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b2e: bipush 1
      // 0b2f: swap
      // 0b30: aastore
      // 0b31: dup_x1
      // 0b32: swap
      // 0b33: bipush 0
      // 0b34: swap
      // 0b35: aastore
      // 0b36: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39985 ]
      // 0b39: lload 2
      // 0b3a: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3f: lload 22
      // 0b41: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4814 ]
      // 0b44: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39986 ]
      // 0b47: lload 2
      // 0b48: lxor
      // 0b49: invokedynamic v (IJ)I bsm=dev/krypton/6j.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4e: bipush 2
      // 0b4f: anewarray 173
      // 0b52: dup_x1
      // 0b53: swap
      // 0b54: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0b57: bipush 1
      // 0b58: swap
      // 0b59: aastore
      // 0b5a: dup_x2
      // 0b5b: dup_x2
      // 0b5c: pop
      // 0b5d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b60: bipush 0
      // 0b61: swap
      // 0b62: aastore
      // 0b63: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39987 ]
      // 0b66: lload 2
      // 0b67: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6c: astore 106
      // 0b6e: aload 0
      // 0b6f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39988 ]
      // 0b72: lload 2
      // 0b73: invokedynamic Ù (Ljava/lang/Object;JJ)Ldev/krypton/4T; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b78: lload 28
      // 0b7a: bipush 1
      // 0b7b: anewarray 173
      // 0b7e: dup_x2
      // 0b7f: dup_x2
      // 0b80: pop
      // 0b81: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b84: bipush 0
      // 0b85: swap
      // 0b86: aastore
      // 0b87: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39989 ]
      // 0b8a: lload 2
      // 0b8b: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b90: astore 107
      // 0b92: fload 105
      // 0b94: aload 52
      // 0b96: ifnonnull 0c2e
      // 0b99: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 661 ]
      // 0b9c: fcmpl
      // 0b9d: ifle 0c2c
      // 0ba0: goto 0ba7
      // 0ba3: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ba6: athrow
      // 0ba7: aload 0
      // 0ba8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39990 ]
      // 0bab: lload 2
      // 0bac: invokedynamic Ù (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb1: fload 105
      // 0bb3: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 662 ]
      // 0bb6: fsub
      // 0bb7: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 663 ]
      // 0bba: fmul
      // 0bbb: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4815 ]
      // 0bbe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39991 ]
      // 0bc1: lload 2
      // 0bc2: lxor
      // 0bc3: invokedynamic v (IJ)I bsm=dev/krypton/6j.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc8: bipush 0
      // 0bc9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39992 ]
      // 0bcc: lload 2
      // 0bcd: invokedynamic S (FIIJJ)I bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd2: lload 6
      // 0bd4: dup2_x1
      // 0bd5: pop2
      // 0bd6: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4816 ]
      // 0bd9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39993 ]
      // 0bdc: lload 2
      // 0bdd: lxor
      // 0bde: invokedynamic v (IJ)I bsm=dev/krypton/6j.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be3: bipush 0
      // 0be4: aload 107
      // 0be6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39994 ]
      // 0be9: lload 2
      // 0bea: invokedynamic Ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bef: bipush 5
      // 0bf0: anewarray 173
      // 0bf3: dup_x1
      // 0bf4: swap
      // 0bf5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0bf8: bipush 4
      // 0bf9: swap
      // 0bfa: aastore
      // 0bfb: dup_x1
      // 0bfc: swap
      // 0bfd: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0c00: bipush 3
      // 0c01: swap
      // 0c02: aastore
      // 0c03: dup_x1
      // 0c04: swap
      // 0c05: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0c08: bipush 2
      // 0c09: swap
      // 0c0a: aastore
      // 0c0b: dup_x1
      // 0c0c: swap
      // 0c0d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0c10: bipush 1
      // 0c11: swap
      // 0c12: aastore
      // 0c13: dup_x2
      // 0c14: dup_x2
      // 0c15: pop
      // 0c16: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c19: bipush 0
      // 0c1a: swap
      // 0c1b: aastore
      // 0c1c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39995 ]
      // 0c1f: lload 2
      // 0c20: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c25: goto 0d3c
      // 0c28: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c2b: athrow
      // 0c2c: fload 105
      // 0c2e: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 664 ]
      // 0c31: fcmpl
      // 0c32: ifle 0cc4
      // 0c35: aload 0
      // 0c36: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39996 ]
      // 0c39: lload 2
      // 0c3a: invokedynamic Ù (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3f: lload 6
      // 0c41: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4817 ]
      // 0c44: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39997 ]
      // 0c47: lload 2
      // 0c48: lxor
      // 0c49: invokedynamic v (IJ)I bsm=dev/krypton/6j.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4e: fload 105
      // 0c50: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 665 ]
      // 0c53: fsub
      // 0c54: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 666 ]
      // 0c57: fmul
      // 0c58: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4818 ]
      // 0c5b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39998 ]
      // 0c5e: lload 2
      // 0c5f: lxor
      // 0c60: invokedynamic v (IJ)I bsm=dev/krypton/6j.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c65: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4819 ]
      // 0c68: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39999 ]
      // 0c6b: lload 2
      // 0c6c: lxor
      // 0c6d: invokedynamic v (IJ)I bsm=dev/krypton/6j.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c72: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40000 ]
      // 0c75: lload 2
      // 0c76: invokedynamic S (FIIJJ)I bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7b: bipush 0
      // 0c7c: aload 107
      // 0c7e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40001 ]
      // 0c81: lload 2
      // 0c82: invokedynamic Ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c87: bipush 5
      // 0c88: anewarray 173
      // 0c8b: dup_x1
      // 0c8c: swap
      // 0c8d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0c90: bipush 4
      // 0c91: swap
      // 0c92: aastore
      // 0c93: dup_x1
      // 0c94: swap
      // 0c95: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0c98: bipush 3
      // 0c99: swap
      // 0c9a: aastore
      // 0c9b: dup_x1
      // 0c9c: swap
      // 0c9d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ca0: bipush 2
      // 0ca1: swap
      // 0ca2: aastore
      // 0ca3: dup_x1
      // 0ca4: swap
      // 0ca5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ca8: bipush 1
      // 0ca9: swap
      // 0caa: aastore
      // 0cab: dup_x2
      // 0cac: dup_x2
      // 0cad: pop
      // 0cae: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0cb1: bipush 0
      // 0cb2: swap
      // 0cb3: aastore
      // 0cb4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40002 ]
      // 0cb7: lload 2
      // 0cb8: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cbd: goto 0d3c
      // 0cc0: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0cc3: athrow
      // 0cc4: aload 0
      // 0cc5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40003 ]
      // 0cc8: lload 2
      // 0cc9: invokedynamic Ù (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cce: lload 6
      // 0cd0: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4820 ]
      // 0cd3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40004 ]
      // 0cd6: lload 2
      // 0cd7: lxor
      // 0cd8: invokedynamic v (IJ)I bsm=dev/krypton/6j.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cdd: fload 105
      // 0cdf: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 667 ]
      // 0ce2: fmul
      // 0ce3: bipush 0
      // 0ce4: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4821 ]
      // 0ce7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40005 ]
      // 0cea: lload 2
      // 0ceb: lxor
      // 0cec: invokedynamic v (IJ)I bsm=dev/krypton/6j.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40006 ]
      // 0cf4: lload 2
      // 0cf5: invokedynamic S (FIIJJ)I bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cfa: bipush 0
      // 0cfb: aload 107
      // 0cfd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40007 ]
      // 0d00: lload 2
      // 0d01: invokedynamic Ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d06: bipush 5
      // 0d07: anewarray 173
      // 0d0a: dup_x1
      // 0d0b: swap
      // 0d0c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0d0f: bipush 4
      // 0d10: swap
      // 0d11: aastore
      // 0d12: dup_x1
      // 0d13: swap
      // 0d14: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0d17: bipush 3
      // 0d18: swap
      // 0d19: aastore
      // 0d1a: dup_x1
      // 0d1b: swap
      // 0d1c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0d1f: bipush 2
      // 0d20: swap
      // 0d21: aastore
      // 0d22: dup_x1
      // 0d23: swap
      // 0d24: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0d27: bipush 1
      // 0d28: swap
      // 0d29: aastore
      // 0d2a: dup_x2
      // 0d2b: dup_x2
      // 0d2c: pop
      // 0d2d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d30: bipush 0
      // 0d31: swap
      // 0d32: aastore
      // 0d33: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40008 ]
      // 0d36: lload 2
      // 0d37: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3c: astore 108
      // 0d3e: aload 0
      // 0d3f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40009 ]
      // 0d42: lload 2
      // 0d43: invokedynamic Ù (Ljava/lang/Object;JJ)Ldev/krypton/4e; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d48: lload 4
      // 0d4a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40010 ]
      // 0d4d: lload 2
      // 0d4e: invokedynamic Û (JJ)Ldev/krypton/0y; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d53: bipush 2
      // 0d54: anewarray 173
      // 0d57: dup_x1
      // 0d58: swap
      // 0d59: bipush 1
      // 0d5a: swap
      // 0d5b: aastore
      // 0d5c: dup_x2
      // 0d5d: dup_x2
      // 0d5e: pop
      // 0d5f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d62: bipush 0
      // 0d63: swap
      // 0d64: aastore
      // 0d65: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40011 ]
      // 0d68: lload 2
      // 0d69: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6e: ifeq 0f52
      // 0d71: dload 92
      // 0d73: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2342 ]
      // 0d76: dmul
      // 0d77: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2343 ]
      // 0d7a: dload 55
      // 0d7c: dmul
      // 0d7d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40012 ]
      // 0d80: lload 2
      // 0d81: invokedynamic S (DDJJ)D bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d86: dstore 109
      // 0d88: dload 109
      // 0d8a: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2344 ]
      // 0d8d: dmul
      // 0d8e: dstore 111
      // 0d90: dload 84
      // 0d92: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2345 ]
      // 0d95: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40013 ]
      // 0d98: lload 2
      // 0d99: invokedynamic S (DDJJ)D bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9e: dstore 113
      // 0da0: dload 88
      // 0da2: dload 99
      // 0da4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40014 ]
      // 0da7: lload 2
      // 0da8: invokedynamic S (DDJJ)D bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dad: dstore 115
      // 0daf: dload 115
      // 0db1: aload 52
      // 0db3: ifnonnull 0dcf
      // 0db6: dload 113
      // 0db8: dcmpg
      // 0db9: ifgt 0dca
      // 0dbc: goto 0dc3
      // 0dbf: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0dc2: athrow
      // 0dc3: goto 02fb
      // 0dc6: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0dc9: athrow
      // 0dca: dload 115
      // 0dcc: dload 113
      // 0dce: dsub
      // 0dcf: dstore 117
      // 0dd1: dload 117
      // 0dd3: fload 105
      // 0dd5: f2d
      // 0dd6: dmul
      // 0dd7: dstore 119
      // 0dd9: dload 86
      // 0ddb: dload 111
      // 0ddd: dsub
      // 0dde: dload 109
      // 0de0: dsub
      // 0de1: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2346 ]
      // 0de4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40015 ]
      // 0de7: lload 2
      // 0de8: invokedynamic S (DDJJ)D bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ded: dstore 121
      // 0def: aload 106
      // 0df1: dload 113
      // 0df3: dload 121
      // 0df5: dload 115
      // 0df7: dload 121
      // 0df9: dload 109
      // 0dfb: dadd
      // 0dfc: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2347 ]
      // 0dff: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2348 ]
      // 0e02: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2349 ]
      // 0e05: aload 52
      // 0e07: ifnonnull 0ec0
      // 0e0a: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2350 ]
      // 0e0d: dstore 36
      // 0e0f: dstore 38
      // 0e11: dstore 40
      // 0e13: dstore 42
      // 0e15: dstore 44
      // 0e17: dstore 46
      // 0e19: dstore 48
      // 0e1b: dstore 50
      // 0e1d: lload 8
      // 0e1f: dload 50
      // 0e21: dload 48
      // 0e23: dload 46
      // 0e25: dload 44
      // 0e27: dload 42
      // 0e29: dload 40
      // 0e2b: dload 38
      // 0e2d: dload 36
      // 0e2f: bipush 10
      // 0e31: anewarray 173
      // 0e34: dup_x2
      // 0e35: dup_x2
      // 0e36: pop
      // 0e37: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0e3a: bipush 9
      // 0e3c: swap
      // 0e3d: aastore
      // 0e3e: dup_x2
      // 0e3f: dup_x2
      // 0e40: pop
      // 0e41: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0e44: bipush 8
      // 0e46: swap
      // 0e47: aastore
      // 0e48: dup_x2
      // 0e49: dup_x2
      // 0e4a: pop
      // 0e4b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0e4e: bipush 7
      // 0e50: swap
      // 0e51: aastore
      // 0e52: dup_x2
      // 0e53: dup_x2
      // 0e54: pop
      // 0e55: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0e58: bipush 6
      // 0e5a: swap
      // 0e5b: aastore
      // 0e5c: dup_x2
      // 0e5d: dup_x2
      // 0e5e: pop
      // 0e5f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0e62: bipush 5
      // 0e63: swap
      // 0e64: aastore
      // 0e65: dup_x2
      // 0e66: dup_x2
      // 0e67: pop
      // 0e68: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0e6b: bipush 4
      // 0e6c: swap
      // 0e6d: aastore
      // 0e6e: dup_x2
      // 0e6f: dup_x2
      // 0e70: pop
      // 0e71: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0e74: bipush 3
      // 0e75: swap
      // 0e76: aastore
      // 0e77: dup_x2
      // 0e78: dup_x2
      // 0e79: pop
      // 0e7a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0e7d: bipush 2
      // 0e7e: swap
      // 0e7f: aastore
      // 0e80: dup_x2
      // 0e81: dup_x2
      // 0e82: pop
      // 0e83: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e86: bipush 1
      // 0e87: swap
      // 0e88: aastore
      // 0e89: dup_x1
      // 0e8a: swap
      // 0e8b: bipush 0
      // 0e8c: swap
      // 0e8d: aastore
      // 0e8e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40016 ]
      // 0e91: lload 2
      // 0e92: invokedynamic S (Ljava/lang/Object;JJ)V bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e97: dload 119
      // 0e99: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2351 ]
      // 0e9c: dcmpl
      // 0e9d: ifle 0f4d
      // 0ea0: aload 108
      // 0ea2: dload 113
      // 0ea4: dload 121
      // 0ea6: dload 113
      // 0ea8: dload 119
      // 0eaa: dadd
      // 0eab: dload 121
      // 0ead: dload 109
      // 0eaf: dadd
      // 0eb0: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2352 ]
      // 0eb3: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2353 ]
      // 0eb6: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2354 ]
      // 0eb9: goto 0ec0
      // 0ebc: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ebf: athrow
      // 0ec0: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2355 ]
      // 0ec3: dstore 36
      // 0ec5: dstore 38
      // 0ec7: dstore 40
      // 0ec9: dstore 42
      // 0ecb: dstore 44
      // 0ecd: dstore 46
      // 0ecf: dstore 48
      // 0ed1: dstore 50
      // 0ed3: lload 8
      // 0ed5: dload 50
      // 0ed7: dload 48
      // 0ed9: dload 46
      // 0edb: dload 44
      // 0edd: dload 42
      // 0edf: dload 40
      // 0ee1: dload 38
      // 0ee3: dload 36
      // 0ee5: bipush 10
      // 0ee7: anewarray 173
      // 0eea: dup_x2
      // 0eeb: dup_x2
      // 0eec: pop
      // 0eed: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0ef0: bipush 9
      // 0ef2: swap
      // 0ef3: aastore
      // 0ef4: dup_x2
      // 0ef5: dup_x2
      // 0ef6: pop
      // 0ef7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0efa: bipush 8
      // 0efc: swap
      // 0efd: aastore
      // 0efe: dup_x2
      // 0eff: dup_x2
      // 0f00: pop
      // 0f01: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0f04: bipush 7
      // 0f06: swap
      // 0f07: aastore
      // 0f08: dup_x2
      // 0f09: dup_x2
      // 0f0a: pop
      // 0f0b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0f0e: bipush 6
      // 0f10: swap
      // 0f11: aastore
      // 0f12: dup_x2
      // 0f13: dup_x2
      // 0f14: pop
      // 0f15: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0f18: bipush 5
      // 0f19: swap
      // 0f1a: aastore
      // 0f1b: dup_x2
      // 0f1c: dup_x2
      // 0f1d: pop
      // 0f1e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0f21: bipush 4
      // 0f22: swap
      // 0f23: aastore
      // 0f24: dup_x2
      // 0f25: dup_x2
      // 0f26: pop
      // 0f27: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0f2a: bipush 3
      // 0f2b: swap
      // 0f2c: aastore
      // 0f2d: dup_x2
      // 0f2e: dup_x2
      // 0f2f: pop
      // 0f30: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0f33: bipush 2
      // 0f34: swap
      // 0f35: aastore
      // 0f36: dup_x2
      // 0f37: dup_x2
      // 0f38: pop
      // 0f39: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f3c: bipush 1
      // 0f3d: swap
      // 0f3e: aastore
      // 0f3f: dup_x1
      // 0f40: swap
      // 0f41: bipush 0
      // 0f42: swap
      // 0f43: aastore
      // 0f44: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40017 ]
      // 0f47: lload 2
      // 0f48: invokedynamic S (Ljava/lang/Object;JJ)V bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4d: aload 52
      // 0f4f: ifnull 1142
      // 0f52: dload 92
      // 0f54: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2356 ]
      // 0f57: dmul
      // 0f58: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2357 ]
      // 0f5b: dload 55
      // 0f5d: dmul
      // 0f5e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40018 ]
      // 0f61: lload 2
      // 0f62: invokedynamic S (DDJJ)D bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f67: dstore 109
      // 0f69: dload 109
      // 0f6b: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2358 ]
      // 0f6e: dmul
      // 0f6f: dstore 111
      // 0f71: dload 86
      // 0f73: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2359 ]
      // 0f76: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40019 ]
      // 0f79: lload 2
      // 0f7a: invokedynamic S (DDJJ)D bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7f: dstore 113
      // 0f81: dload 90
      // 0f83: dload 101
      // 0f85: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40020 ]
      // 0f88: lload 2
      // 0f89: invokedynamic S (DDJJ)D bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8e: dstore 115
      // 0f90: dload 115
      // 0f92: aload 52
      // 0f94: ifnonnull 0fb0
      // 0f97: dload 113
      // 0f99: dcmpg
      // 0f9a: ifgt 0fab
      // 0f9d: goto 0fa4
      // 0fa0: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0fa3: athrow
      // 0fa4: goto 02fb
      // 0fa7: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0faa: athrow
      // 0fab: dload 115
      // 0fad: dload 113
      // 0faf: dsub
      // 0fb0: dstore 117
      // 0fb2: dload 117
      // 0fb4: fload 105
      // 0fb6: f2d
      // 0fb7: dmul
      // 0fb8: dstore 119
      // 0fba: aload 0
      // 0fbb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40021 ]
      // 0fbe: lload 2
      // 0fbf: invokedynamic Ù (Ljava/lang/Object;JJ)Ldev/krypton/4e; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc4: lload 4
      // 0fc6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40022 ]
      // 0fc9: lload 2
      // 0fca: invokedynamic Û (JJ)Ldev/krypton/0y; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fcf: bipush 2
      // 0fd0: anewarray 173
      // 0fd3: dup_x1
      // 0fd4: swap
      // 0fd5: bipush 1
      // 0fd6: swap
      // 0fd7: aastore
      // 0fd8: dup_x2
      // 0fd9: dup_x2
      // 0fda: pop
      // 0fdb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0fde: bipush 0
      // 0fdf: swap
      // 0fe0: aastore
      // 0fe1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40023 ]
      // 0fe4: lload 2
      // 0fe5: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fea: ifeq 1008
      // 0fed: dload 84
      // 0fef: dload 111
      // 0ff1: dsub
      // 0ff2: dload 109
      // 0ff4: dsub
      // 0ff5: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2360 ]
      // 0ff8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40024 ]
      // 0ffb: lload 2
      // 0ffc: invokedynamic S (DDJJ)D bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1001: goto 101b
      // 1004: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1007: athrow
      // 1008: dload 88
      // 100a: dload 111
      // 100c: dadd
      // 100d: dload 99
      // 100f: dload 109
      // 1011: dsub
      // 1012: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40025 ]
      // 1015: lload 2
      // 1016: invokedynamic S (DDJJ)D bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101b: dstore 121
      // 101d: aload 106
      // 101f: lload 8
      // 1021: dload 121
      // 1023: dload 113
      // 1025: dload 121
      // 1027: dload 109
      // 1029: dadd
      // 102a: dload 115
      // 102c: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2361 ]
      // 102f: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2362 ]
      // 1032: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2363 ]
      // 1035: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2364 ]
      // 1038: bipush 10
      // 103a: anewarray 173
      // 103d: dup_x2
      // 103e: dup_x2
      // 103f: pop
      // 1040: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1043: bipush 9
      // 1045: swap
      // 1046: aastore
      // 1047: dup_x2
      // 1048: dup_x2
      // 1049: pop
      // 104a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 104d: bipush 8
      // 104f: swap
      // 1050: aastore
      // 1051: dup_x2
      // 1052: dup_x2
      // 1053: pop
      // 1054: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1057: bipush 7
      // 1059: swap
      // 105a: aastore
      // 105b: dup_x2
      // 105c: dup_x2
      // 105d: pop
      // 105e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1061: bipush 6
      // 1063: swap
      // 1064: aastore
      // 1065: dup_x2
      // 1066: dup_x2
      // 1067: pop
      // 1068: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 106b: bipush 5
      // 106c: swap
      // 106d: aastore
      // 106e: dup_x2
      // 106f: dup_x2
      // 1070: pop
      // 1071: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1074: bipush 4
      // 1075: swap
      // 1076: aastore
      // 1077: dup_x2
      // 1078: dup_x2
      // 1079: pop
      // 107a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 107d: bipush 3
      // 107e: swap
      // 107f: aastore
      // 1080: dup_x2
      // 1081: dup_x2
      // 1082: pop
      // 1083: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1086: bipush 2
      // 1087: swap
      // 1088: aastore
      // 1089: dup_x2
      // 108a: dup_x2
      // 108b: pop
      // 108c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 108f: bipush 1
      // 1090: swap
      // 1091: aastore
      // 1092: dup_x1
      // 1093: swap
      // 1094: bipush 0
      // 1095: swap
      // 1096: aastore
      // 1097: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40026 ]
      // 109a: lload 2
      // 109b: invokedynamic S (Ljava/lang/Object;JJ)V bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a0: dload 119
      // 10a2: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2365 ]
      // 10a5: dcmpl
      // 10a6: aload 52
      // 10a8: ifnonnull 1157
      // 10ab: ifle 1142
      // 10ae: goto 10b5
      // 10b1: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 10b4: athrow
      // 10b5: aload 108
      // 10b7: lload 8
      // 10b9: dload 121
      // 10bb: dload 115
      // 10bd: dload 119
      // 10bf: dsub
      // 10c0: dload 121
      // 10c2: dload 109
      // 10c4: dadd
      // 10c5: dload 115
      // 10c7: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2366 ]
      // 10ca: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2367 ]
      // 10cd: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2368 ]
      // 10d0: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2369 ]
      // 10d3: bipush 10
      // 10d5: anewarray 173
      // 10d8: dup_x2
      // 10d9: dup_x2
      // 10da: pop
      // 10db: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 10de: bipush 9
      // 10e0: swap
      // 10e1: aastore
      // 10e2: dup_x2
      // 10e3: dup_x2
      // 10e4: pop
      // 10e5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 10e8: bipush 8
      // 10ea: swap
      // 10eb: aastore
      // 10ec: dup_x2
      // 10ed: dup_x2
      // 10ee: pop
      // 10ef: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 10f2: bipush 7
      // 10f4: swap
      // 10f5: aastore
      // 10f6: dup_x2
      // 10f7: dup_x2
      // 10f8: pop
      // 10f9: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 10fc: bipush 6
      // 10fe: swap
      // 10ff: aastore
      // 1100: dup_x2
      // 1101: dup_x2
      // 1102: pop
      // 1103: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1106: bipush 5
      // 1107: swap
      // 1108: aastore
      // 1109: dup_x2
      // 110a: dup_x2
      // 110b: pop
      // 110c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 110f: bipush 4
      // 1110: swap
      // 1111: aastore
      // 1112: dup_x2
      // 1113: dup_x2
      // 1114: pop
      // 1115: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1118: bipush 3
      // 1119: swap
      // 111a: aastore
      // 111b: dup_x2
      // 111c: dup_x2
      // 111d: pop
      // 111e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1121: bipush 2
      // 1122: swap
      // 1123: aastore
      // 1124: dup_x2
      // 1125: dup_x2
      // 1126: pop
      // 1127: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 112a: bipush 1
      // 112b: swap
      // 112c: aastore
      // 112d: dup_x1
      // 112e: swap
      // 112f: bipush 0
      // 1130: swap
      // 1131: aastore
      // 1132: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40027 ]
      // 1135: lload 2
      // 1136: invokedynamic S (Ljava/lang/Object;JJ)V bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113b: goto 1142
      // 113e: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1141: athrow
      // 1142: aload 0
      // 1143: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40028 ]
      // 1146: lload 2
      // 1147: invokedynamic Ù (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114c: lload 14
      // 114e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40029 ]
      // 1151: lload 2
      // 1152: invokedynamic b (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1157: ifeq 1232
      // 115a: fload 57
      // 115c: f2d
      // 115d: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2370 ]
      // 1160: ddiv
      // 1161: dload 55
      // 1163: dmul
      // 1164: dstore 99
      // 1166: aload 0
      // 1167: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40030 ]
      // 116a: lload 2
      // 116b: invokedynamic Ù (Ljava/lang/Object;JJ)Ldev/krypton/4e; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1170: lload 24
      // 1172: bipush 1
      // 1173: anewarray 173
      // 1176: dup_x2
      // 1177: dup_x2
      // 1178: pop
      // 1179: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 117c: bipush 0
      // 117d: swap
      // 117e: aastore
      // 117f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40031 ]
      // 1182: lload 2
      // 1183: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Enum; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1188: checkcast dev/krypton/1B
      // 118b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40032 ]
      // 118e: lload 2
      // 118f: invokedynamic b (Ljava/lang/Object;JJ)I bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1194: lookupswitch 54 2 1 28 2 41
      // 11b0: fload 58
      // 11b2: f2d
      // 11b3: dload 55
      // 11b5: dmul
      // 11b6: goto 11d4
      // 11b9: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 11bc: athrow
      // 11bd: fload 58
      // 11bf: f2d
      // 11c0: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2371 ]
      // 11c3: ddiv
      // 11c4: dload 55
      // 11c6: dmul
      // 11c7: goto 11d4
      // 11ca: fload 58
      // 11cc: f2d
      // 11cd: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2372 ]
      // 11d0: ddiv
      // 11d1: dload 55
      // 11d3: dmul
      // 11d4: dstore 101
      // 11d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40033 ]
      // 11d9: lload 2
      // 11da: invokedynamic Û (JJ)Ldev/krypton/2z; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11df: dload 99
      // 11e1: dload 101
      // 11e3: dload 84
      // 11e5: dload 88
      // 11e7: dadd
      // 11e8: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2373 ]
      // 11eb: ddiv
      // 11ec: dload 90
      // 11ee: lload 30
      // 11f0: aload 98
      // 11f2: bipush 6
      // 11f4: anewarray 173
      // 11f7: dup_x1
      // 11f8: swap
      // 11f9: bipush 5
      // 11fa: swap
      // 11fb: aastore
      // 11fc: dup_x2
      // 11fd: dup_x2
      // 11fe: pop
      // 11ff: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1202: bipush 4
      // 1203: swap
      // 1204: aastore
      // 1205: dup_x2
      // 1206: dup_x2
      // 1207: pop
      // 1208: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 120b: bipush 3
      // 120c: swap
      // 120d: aastore
      // 120e: dup_x2
      // 120f: dup_x2
      // 1210: pop
      // 1211: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1214: bipush 2
      // 1215: swap
      // 1216: aastore
      // 1217: dup_x2
      // 1218: dup_x2
      // 1219: pop
      // 121a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 121d: bipush 1
      // 121e: swap
      // 121f: aastore
      // 1220: dup_x2
      // 1221: dup_x2
      // 1222: pop
      // 1223: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1226: bipush 0
      // 1227: swap
      // 1228: aastore
      // 1229: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40034 ]
      // 122c: lload 2
      // 122d: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1232: aload 52
      // 1234: ifnull 02fb
      // 1237: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40035 ]
      // 123a: lload 2
      // 123b: invokedynamic Û (JJ)Ldev/krypton/2z; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1240: lload 34
      // 1242: bipush 1
      // 1243: anewarray 173
      // 1246: dup_x2
      // 1247: dup_x2
      // 1248: pop
      // 1249: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 124c: bipush 0
      // 124d: swap
      // 124e: aastore
      // 124f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40036 ]
      // 1252: lload 2
      // 1253: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1258: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40037 ]
      // 125b: lload 2
      // 125c: invokedynamic Û (JJ)Lorg/joml/Matrix4f; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1261: aload 0
      // 1262: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40038 ]
      // 1265: lload 2
      // 1266: invokedynamic Ù (Ljava/lang/Object;JJ)Lorg/joml/Matrix4f; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40039 ]
      // 126e: lload 2
      // 126f: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Lorg/joml/Matrix4f; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1274: pop
      // 1275: iload 59
      // 1277: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40040 ]
      // 127a: lload 2
      // 127b: invokedynamic ì (ZJJ)V bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1280: return
   }

   private 2l _/* $VF was: 8*/(Object[] param1) {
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
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast dev/krypton/2l
      // 011: astore 5
      // 013: dup
      // 014: bipush 2
      // 015: aaload
      // 016: checkcast dev/krypton/2l
      // 019: astore 2
      // 01a: pop
      // 01b: getstatic dev/krypton/6j.b J
      // 01e: lload 3
      // 01f: lxor
      // 020: lstore 3
      // 021: lload 3
      // 022: dup2
      // 023: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40041 ]
      // 026: lxor
      // 027: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40042 ]
      // 02a: land
      // 02b: lstore 6
      // 02d: pop2
      // 02e: aload 2
      // 02f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40043 ]
      // 032: lload 3
      // 033: invokedynamic Ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: istore 9
      // 03a: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 03d: aload 2
      // 03e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40044 ]
      // 041: lload 3
      // 042: invokedynamic Ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: istore 10
      // 049: astore 8
      // 04b: aload 2
      // 04c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40045 ]
      // 04f: lload 3
      // 050: invokedynamic Ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: istore 11
      // 057: iload 9
      // 059: aload 8
      // 05b: ifnonnull 0ee
      // 05e: ifne 0ec
      // 061: goto 068
      // 064: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 067: athrow
      // 068: iload 10
      // 06a: aload 8
      // 06c: ifnonnull 0ee
      // 06f: goto 076
      // 072: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 075: athrow
      // 076: ifne 0ec
      // 079: goto 080
      // 07c: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 07f: athrow
      // 080: iload 11
      // 082: lload 3
      // 083: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40046 ]
      // 086: lcmp
      // 087: ifge 0ee
      // 08a: aload 8
      // 08c: ifnonnull 0ee
      // 08f: goto 096
      // 092: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 095: athrow
      // 096: ifne 0ec
      // 099: goto 0a0
      // 09c: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 09f: athrow
      // 0a0: aload 5
      // 0a2: lload 6
      // 0a4: bipush 3
      // 0a5: bipush 3
      // 0a6: bipush 3
      // 0a7: aload 2
      // 0a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40047 ]
      // 0ab: lload 3
      // 0ac: invokedynamic Ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: bipush 5
      // 0b2: anewarray 173
      // 0b5: dup_x1
      // 0b6: swap
      // 0b7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ba: bipush 4
      // 0bb: swap
      // 0bc: aastore
      // 0bd: dup_x1
      // 0be: swap
      // 0bf: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0c2: bipush 3
      // 0c3: swap
      // 0c4: aastore
      // 0c5: dup_x1
      // 0c6: swap
      // 0c7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ca: bipush 2
      // 0cb: swap
      // 0cc: aastore
      // 0cd: dup_x1
      // 0ce: swap
      // 0cf: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0d2: bipush 1
      // 0d3: swap
      // 0d4: aastore
      // 0d5: dup_x2
      // 0d6: dup_x2
      // 0d7: pop
      // 0d8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0db: bipush 0
      // 0dc: swap
      // 0dd: aastore
      // 0de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40048 ]
      // 0e1: lload 3
      // 0e2: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: areturn
      // 0e8: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0eb: athrow
      // 0ec: iload 9
      // 0ee: aload 8
      // 0f0: ifnonnull 123
      // 0f3: ifle 121
      // 0f6: goto 0fd
      // 0f9: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0fc: athrow
      // 0fd: iload 9
      // 0ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40049 ]
      // 102: lload 3
      // 103: lcmp
      // 104: ifle 123
      // 107: aload 8
      // 109: ifnonnull 123
      // 10c: goto 113
      // 10f: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 112: athrow
      // 113: bipush 3
      // 114: if_icmpge 121
      // 117: goto 11e
      // 11a: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 11d: athrow
      // 11e: bipush 3
      // 11f: istore 9
      // 121: iload 10
      // 123: aload 8
      // 125: ifnonnull 158
      // 128: ifle 156
      // 12b: goto 132
      // 12e: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 131: athrow
      // 132: iload 10
      // 134: lload 3
      // 135: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40050 ]
      // 138: lcmp
      // 139: ifgt 158
      // 13c: aload 8
      // 13e: ifnonnull 158
      // 141: goto 148
      // 144: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 147: athrow
      // 148: bipush 3
      // 149: if_icmpge 156
      // 14c: goto 153
      // 14f: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 152: athrow
      // 153: bipush 3
      // 154: istore 10
      // 156: iload 11
      // 158: aload 8
      // 15a: lload 3
      // 15b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40051 ]
      // 15e: lcmp
      // 15f: ifgt 173
      // 162: ifnonnull 171
      // 165: ifle 18b
      // 168: goto 16f
      // 16b: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 16e: athrow
      // 16f: iload 11
      // 171: aload 8
      // 173: ifnonnull 189
      // 176: bipush 3
      // 177: if_icmpge 18b
      // 17a: goto 181
      // 17d: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 180: athrow
      // 181: bipush 3
      // 182: goto 189
      // 185: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 188: athrow
      // 189: istore 11
      // 18b: aload 5
      // 18d: iload 9
      // 18f: i2d
      // 190: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2374 ]
      // 193: ddiv
      // 194: d2i
      // 195: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4822 ]
      // 198: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40052 ]
      // 19b: lload 3
      // 19c: lxor
      // 19d: invokedynamic v (IJ)I bsm=dev/krypton/6j.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40053 ]
      // 1a5: lload 3
      // 1a6: invokedynamic S (IIJJ)I bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ab: lload 6
      // 1ad: dup2_x1
      // 1ae: pop2
      // 1af: iload 10
      // 1b1: i2d
      // 1b2: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2375 ]
      // 1b5: ddiv
      // 1b6: d2i
      // 1b7: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4823 ]
      // 1ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40054 ]
      // 1bd: lload 3
      // 1be: lxor
      // 1bf: invokedynamic v (IJ)I bsm=dev/krypton/6j.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40055 ]
      // 1c7: lload 3
      // 1c8: invokedynamic S (IIJJ)I bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cd: iload 11
      // 1cf: i2d
      // 1d0: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2376 ]
      // 1d3: ddiv
      // 1d4: d2i
      // 1d5: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4824 ]
      // 1d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40056 ]
      // 1db: lload 3
      // 1dc: lxor
      // 1dd: invokedynamic v (IJ)I bsm=dev/krypton/6j.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40057 ]
      // 1e5: lload 3
      // 1e6: invokedynamic S (IIJJ)I bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1eb: aload 2
      // 1ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40058 ]
      // 1ef: lload 3
      // 1f0: invokedynamic Ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f5: bipush 5
      // 1f6: anewarray 173
      // 1f9: dup_x1
      // 1fa: swap
      // 1fb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1fe: bipush 4
      // 1ff: swap
      // 200: aastore
      // 201: dup_x1
      // 202: swap
      // 203: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 206: bipush 3
      // 207: swap
      // 208: aastore
      // 209: dup_x1
      // 20a: swap
      // 20b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 20e: bipush 2
      // 20f: swap
      // 210: aastore
      // 211: dup_x1
      // 212: swap
      // 213: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 216: bipush 1
      // 217: swap
      // 218: aastore
      // 219: dup_x2
      // 21a: dup_x2
      // 21b: pop
      // 21c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 21f: bipush 0
      // 220: swap
      // 221: aastore
      // 222: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40059 ]
      // 225: lload 3
      // 226: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22b: areturn
   }

   private Boolean _/* $VF was: 5*/(long param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/6j.b J
      // 03: lload 1
      // 04: lxor
      // 05: lstore 1
      // 06: lload 1
      // 07: dup2
      // 08: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40060 ]
      // 0b: lxor
      // 0c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40061 ]
      // 0f: land
      // 10: lstore 3
      // 11: dup2
      // 12: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40062 ]
      // 15: lxor
      // 16: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40063 ]
      // 19: land
      // 1a: lstore 5
      // 1c: pop2
      // 1d: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 20: astore 7
      // 22: aload 0
      // 23: aload 7
      // 25: ifnonnull 68
      // 28: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40064 ]
      // 2b: lload 1
      // 2c: invokedynamic Ù (Ljava/lang/Object;JJ)Ldev/krypton/4e; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: lload 3
      // 32: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40065 ]
      // 35: lload 1
      // 36: invokedynamic Û (JJ)Ldev/krypton/2d; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: bipush 2
      // 3c: anewarray 173
      // 3f: dup_x1
      // 40: swap
      // 41: bipush 1
      // 42: swap
      // 43: aastore
      // 44: dup_x2
      // 45: dup_x2
      // 46: pop
      // 47: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4a: bipush 0
      // 4b: swap
      // 4c: aastore
      // 4d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40066 ]
      // 50: lload 1
      // 51: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: ifeq 8f
      // 59: goto 60
      // 5c: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5f: athrow
      // 60: aload 0
      // 61: goto 68
      // 64: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 67: athrow
      // 68: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40067 ]
      // 6b: lload 1
      // 6c: invokedynamic Ù (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: lload 5
      // 73: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40068 ]
      // 76: lload 1
      // 77: invokedynamic b (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: aload 7
      // 7e: ifnonnull 8c
      // 81: ifeq 8f
      // 84: goto 8b
      // 87: invokestatic dev/krypton/6j.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 8a: athrow
      // 8b: bipush 1
      // 8c: goto 90
      // 8f: bipush 0
      // 90: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40069 ]
      // 93: lload 1
      // 94: invokedynamic S (ZJJ)Ljava/lang/Boolean; bsm=dev/krypton/6j.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99: areturn
   }

   private Boolean _/* $VF was: 1*/(long var1) {
      var1 = b ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",40070>()) & (long)Constants.cl<"c",40071>();
      return c<"S">(
         c<"b">(
            c<"Ù">(this, (long)Constants.cl<"c",40072>(), var1),
            new Object[]{var3, c<"Û">((long)Constants.cl<"c",40073>(), var1)},
            (long)Constants.cl<"c",40074>(),
            var1
         ),
         (long)Constants.cl<"c",40075>(),
         var1
      );
   }

   private Boolean _/* $VF was: 9*/(int var1, int var2, byte var3) {
      long var4 = ((long)var1 << 32 | (long)var2 << 40 >>> 32 | (long)var3 << 56 >>> 56) ^ b;
      long var6 = (var4 ^ (long)Constants.cl<"c",40076>()) & (long)Constants.cl<"c",40077>();
      return c<"S">(
         c<"b">(
            c<"Ù">(this, (long)Constants.cl<"c",40078>(), var4),
            new Object[]{var6, c<"Û">((long)Constants.cl<"c",40079>(), var4)},
            (long)Constants.cl<"c",40080>(),
            var4
         ),
         (long)Constants.cl<"c",40081>(),
         var4
      );
   }

   static {
      a.b804821ee8d998c32.a.init(6j.class, 101);
      b();
      long var0 = b ^ 111664098233922L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[35];
      int var5 = 0;
      String var6 = "ó/Ì4YæØ\u0094uçÏé\u0086\u0016^\u009fA>ö\u001eÿé>+ÿ¥Ðã\u0096Èl\u008dS_J ¬\u001a7\u000b\u0087j¨Ïê\n¦®cÆÇvDÒÑBÜ\u0012/¬\bUÀò\u001e\u0015OÒ\u009cÞÕ[\u0093&\\A¢.Ò:uÄ/fnÝ_pT\u0000]}l\u008f\u001f+ÌØ<¿Â\u000b\u000f\u0010\u0096]Á,øß»\u009f\u009cPØ½Ôû\u001aL\u00986qúÒ²\u008cbÕÚ!Ëê\u001c\u009a×\u000f\u0002Ë¿x\u0016ëáîiÂ\u0015y0êø+<Û\t«\u0081¯ò¾ñ|Ê2\u0012ª\u0088«÷|KT¯ÐûÇÍ\u009e×pÍ\u0015Õ`§½0R\tÃf\u0081S\u00862Ñ÷r\u007flðáLAüA\u0019´å/WO;¯\u009d\u0012Q8\u0003huµ?ï²áì\u0011\u0096KZó_¢ìð³/\u0014p\u009a:Áyïÿ1\u007f 6\u001fl\u0083Û\u0086=\u0086Ý\u0017â[¾à";
      int var7 = "ó/Ì4YæØ\u0094uçÏé\u0086\u0016^\u009fA>ö\u001eÿé>+ÿ¥Ðã\u0096Èl\u008dS_J ¬\u001a7\u000b\u0087j¨Ïê\n¦®cÆÇvDÒÑBÜ\u0012/¬\bUÀò\u001e\u0015OÒ\u009cÞÕ[\u0093&\\A¢.Ò:uÄ/fnÝ_pT\u0000]}l\u008f\u001f+ÌØ<¿Â\u000b\u000f\u0010\u0096]Á,øß»\u009f\u009cPØ½Ôû\u001aL\u00986qúÒ²\u008cbÕÚ!Ëê\u001c\u009a×\u000f\u0002Ë¿x\u0016ëáîiÂ\u0015y0êø+<Û\t«\u0081¯ò¾ñ|Ê2\u0012ª\u0088«÷|KT¯ÐûÇÍ\u009e×pÍ\u0015Õ`§½0R\tÃf\u0081S\u00862Ñ÷r\u007flðáLAüA\u0019´å/WO;¯\u009d\u0012Q8\u0003huµ?ï²áì\u0011\u0096KZó_¢ìð³/\u0014p\u009a:Áyïÿ1\u007f 6\u001fl\u0083Û\u0086=\u0086Ý\u0017â[¾à"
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
                     d = new Integer[35];
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "áGé\u0081-1\u0096&\u001elPAÎ\u008a¨É";
                  var7 = "áGé\u0081-1\u0096&\u001elPAÎ\u008a¨É".length();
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
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",40082>()) ^ (int)Constants.ci<"c",4825>();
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
                  Cipher.getInstance((String)Constants.cs<"c",23696>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",23697>()),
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
            throw new RuntimeException((String)Constants.cs<"c",23698>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",4826>()) << 24
            | (var10[5] & (int)Constants.ci<"c",4827>()) << 16
            | (var10[6] & (int)Constants.ci<"c",4828>()) << 8
            | var10[7] & (int)Constants.ci<"c",4829>();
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
            (String)Constants.cs<"c",23699>() + (String)Constants.cs<"c",23700>() + var1 + (String)Constants.cs<"c",23701>() + var2.toString(), var5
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
               case 0 -> 10;
               case 1 -> 43;
               case 2 -> 33;
               case 3 -> 47;
               case 4 -> 9;
               case 5 -> 16;
               case 6 -> 32;
               case 7 -> 5;
               case 8 -> 56;
               case 9 -> 11;
               case 10 -> 51;
               case 11 -> 58;
               case 12 -> 19;
               case 13 -> 29;
               case 14 -> 18;
               case 15 -> 1;
               case 16 -> 35;
               case 17 -> 31;
               case 18 -> 17;
               case 19 -> 4;
               case 20 -> 41;
               case 21 -> 28;
               case 22 -> 3;
               case 23 -> 44;
               case 24 -> 14;
               case 25 -> 27;
               case 26 -> 26;
               case 27 -> 7;
               case 28 -> 48;
               case 29 -> 52;
               case 30 -> 22;
               case 31 -> 49;
               case 32 -> 59;
               case 33 -> 57;
               case 34 -> 24;
               case 35 -> 38;
               case 36 -> 62;
               case 37 -> 61;
               case 38 -> 42;
               case 39 -> 34;
               case 40 -> 36;
               case 41 -> 0;
               case 42 -> 23;
               case 43 -> 46;
               case 44 -> 60;
               case 45 -> 13;
               case 46 -> 37;
               case 47 -> 6;
               case 48 -> 25;
               case 49 -> 45;
               case 50 -> 50;
               case 51 -> 21;
               case 52 -> 8;
               case 53 -> 53;
               case 54 -> 15;
               case 55 -> 40;
               case 56 -> 20;
               case 57 -> 55;
               case 58 -> 54;
               case 59 -> 39;
               case 60 -> 12;
               case 61 -> 2;
               case 62 -> 63;
               default -> 30;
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
      i[0] = (String)Constants.cs<"c",23702>();
      var10000[1] = (String)Constants.cs<"c",23703>();
      var10000[2] = boolean.class;
      j[2] = (String)Constants.cs<"c",23704>();
      var10000[3] = (String)Constants.cs<"c",23705>();
      var10000[4] = (String)Constants.cs<"c",23706>();
      var10000[5] = (String)Constants.cs<"c",23707>();
      var10000[6] = (String)Constants.cs<"c",23708>();
      var10000[7] = double.class;
      j[7] = (String)Constants.cs<"c",23709>();
      var10000[8] = (String)Constants.cs<"c",23710>();
      var10000[9] = (String)Constants.cs<"c",23711>();
      var10000[10] = (String)Constants.cs<"c",23712>();
      var10000[11] = float.class;
      j[11] = (String)Constants.cs<"c",23713>();
      var10000[12] = (String)Constants.cs<"c",23714>();
      var10000[13] = (String)Constants.cs<"c",23715>();
      var10000[14] = (String)Constants.cs<"c",23716>();
      var10000[15] = (String)Constants.cs<"c",23717>();
      var10000[16] = (String)Constants.cs<"c",23718>();
      var10000[17] = (String)Constants.cs<"c",23719>();
      var10000[18] = (String)Constants.cs<"c",23720>();
      var10000[19] = (String)Constants.cs<"c",23721>();
      var10000[20] = (String)Constants.cs<"c",23722>();
      var10000[21] = (String)Constants.cs<"c",23723>();
      var10000[22] = void.class;
      j[22] = (String)Constants.cs<"c",23724>();
      var10000[23] = (String)Constants.cs<"c",23725>();
      var10000[24] = (String)Constants.cs<"c",23726>();
      var10000[25] = (String)Constants.cs<"c",23727>();
      var10000[26] = (String)Constants.cs<"c",23728>();
      var10000[27] = (String)Constants.cs<"c",23729>();
      var10000[28] = long.class;
      j[28] = (String)Constants.cs<"c",23730>();
      var10000[29] = (String)Constants.cs<"c",23731>();
      var10000[30] = (String)Constants.cs<"c",23732>();
      var10000[31] = (String)Constants.cs<"c",23733>();
      var10000[32] = (String)Constants.cs<"c",23734>();
      var10000[33] = (String)Constants.cs<"c",23735>();
      var10000[34] = int.class;
      j[34] = (String)Constants.cs<"c",23736>();
      var10000[35] = (String)Constants.cs<"c",23737>();
      var10000[36] = (String)Constants.cs<"c",23738>();
      var10000[37] = (String)Constants.cs<"c",23739>();
      var10000[38] = (String)Constants.cs<"c",23740>();
      var10000[39] = (String)Constants.cs<"c",23741>();
      var10000[40] = (String)Constants.cs<"c",23742>();
      var10000[41] = (String)Constants.cs<"c",23743>();
      var10000[42] = (String)Constants.cs<"c",23744>();
      var10000[43] = (String)Constants.cs<"c",23745>();
      var10000[44] = (String)Constants.cs<"c",23746>();
      var10000[45] = (String)Constants.cs<"c",23747>();
      var10000[46] = (String)Constants.cs<"c",23748>();
      var10000[47] = (String)Constants.cs<"c",23749>();
      var10000[48] = (String)Constants.cs<"c",23750>();
      var10000[49] = (String)Constants.cs<"c",23751>();
      var10000[50] = (String)Constants.cs<"c",23752>();
      var10000[51] = (String)Constants.cs<"c",23753>();
      var10000[52] = (String)Constants.cs<"c",23754>();
      var10000[53] = (String)Constants.cs<"c",23755>();
      var10000[54] = (String)Constants.cs<"c",23756>();
      var10000[55] = (String)Constants.cs<"c",23757>();
      var10000[56] = (String)Constants.cs<"c",23758>();
      var10000[57] = (String)Constants.cs<"c",23759>();
      var10000[58] = (String)Constants.cs<"c",23760>();
      var10000[59] = (String)Constants.cs<"c",23761>();
      var10000[60] = (String)Constants.cs<"c",23762>();
      var10000[61] = (String)Constants.cs<"c",23763>();
      var10000[62] = (String)Constants.cs<"c",23764>();
      var10000[63] = (String)Constants.cs<"c",23765>();
      var10000[64] = (String)Constants.cs<"c",23766>();
      var10000[65] = (String)Constants.cs<"c",23767>();
      var10000[66] = (String)Constants.cs<"c",23768>();
      var10000[67] = (String)Constants.cs<"c",23769>();
      var10000[68] = (String)Constants.cs<"c",23770>();
      var10000[69] = (String)Constants.cs<"c",23771>();
      var10000[70] = (String)Constants.cs<"c",23772>();
      var10000[71] = (String)Constants.cs<"c",23773>();
      var10000[72] = (String)Constants.cs<"c",23774>();
      var10000[73] = (String)Constants.cs<"c",23775>();
      var10000[74] = (String)Constants.cs<"c",23776>();
      var10000[75] = (String)Constants.cs<"c",23777>();
      var10000[76] = (String)Constants.cs<"c",23778>();
      var10000[77] = (String)Constants.cs<"c",23779>();
      var10000[78] = (String)Constants.cs<"c",23780>();
      var10000[79] = (String)Constants.cs<"c",23781>();
      var10000[80] = (String)Constants.cs<"c",23782>();
      var10000[81] = (String)Constants.cs<"c",23783>();
      var10000[82] = (String)Constants.cs<"c",23784>();
      var10000[83] = (String)Constants.cs<"c",23785>();
      var10000[84] = (String)Constants.cs<"c",23786>();
      var10000[85] = (String)Constants.cs<"c",23787>();
      var10000[86] = (String)Constants.cs<"c",23788>();
      var10000[87] = (String)Constants.cs<"c",23789>();
      var10000[88] = (String)Constants.cs<"c",23790>();
      var10000[89] = (String)Constants.cs<"c",23791>();
      var10000[90] = (String)Constants.cs<"c",23792>();
      var10000[91] = (String)Constants.cs<"c",23793>();
      var10000[92] = (String)Constants.cs<"c",23794>();
      var10000[93] = (String)Constants.cs<"c",23795>();
      var10000[94] = (String)Constants.cs<"c",23796>();
      var10000[95] = (String)Constants.cs<"c",23797>();
      var10000[96] = (String)Constants.cs<"c",23798>();
      var10000[97] = (String)Constants.cs<"c",23799>();
      var10000[98] = (String)Constants.cs<"c",23800>();
      var10000[99] = (String)Constants.cs<"c",23801>();
      var10000[100] = (String)Constants.cs<"c",23802>();
      var10000[101] = (String)Constants.cs<"c",23803>();
      var10000[102] = (String)Constants.cs<"c",23804>();
      var10000[103] = (String)Constants.cs<"c",23805>();
      var10000[104] = (String)Constants.cs<"c",23806>();
      var10000[105] = (String)Constants.cs<"c",23807>();
      var10000[106] = (String)Constants.cs<"c",23808>();
      var10000[107] = (String)Constants.cs<"c",23809>();
      var10000[108] = (String)Constants.cs<"c",23810>();
      var10000[109] = (String)Constants.cs<"c",23811>();
      var10000[110] = (String)Constants.cs<"c",23812>();
      var10000[111] = (String)Constants.cs<"c",23813>();
      var10000[112] = (String)Constants.cs<"c",23814>();
      var10000[113] = (String)Constants.cs<"c",23815>();
      var10000[114] = (String)Constants.cs<"c",23816>();
      var10000[115] = (String)Constants.cs<"c",23817>();
      var10000[116] = (String)Constants.cs<"c",23818>();
      var10000[117] = (String)Constants.cs<"c",23819>();
      var10000[118] = (String)Constants.cs<"c",23820>();
      var10000[119] = (String)Constants.cs<"c",23821>();
      var10000[120] = (String)Constants.cs<"c",23822>();
      var10000[121] = (String)Constants.cs<"c",23823>();
      var10000[122] = (String)Constants.cs<"c",23824>();
      var10000[123] = (String)Constants.cs<"c",23825>();
      var10000[124] = (String)Constants.cs<"c",23826>();
      var10000[125] = (String)Constants.cs<"c",23827>();
      var10000[126] = (String)Constants.cs<"c",23828>();
      var10000[127] = (String)Constants.cs<"c",23829>();
      var10000[128] = (String)Constants.cs<"c",23830>();
      var10000[129] = (String)Constants.cs<"c",23831>();
      var10000[130] = (String)Constants.cs<"c",23832>();
      var10000[131] = (String)Constants.cs<"c",23833>();
      var10000[132] = (String)Constants.cs<"c",23834>();
      var10000[133] = (String)Constants.cs<"c",23835>();
      var10000[134] = (String)Constants.cs<"c",23836>();
      var10000[135] = (String)Constants.cs<"c",23837>();
      var10000[136] = (String)Constants.cs<"c",23838>();
      var10000[137] = (String)Constants.cs<"c",23839>();
      var10000[138] = (String)Constants.cs<"c",23840>();
      var10000[139] = (String)Constants.cs<"c",23841>();
      var10000[140] = (String)Constants.cs<"c",23842>();
      var10000[141] = (String)Constants.cs<"c",23843>();
      var10000[142] = (String)Constants.cs<"c",23844>();
      var10000[143] = (String)Constants.cs<"c",23845>();
      var10000[144] = (String)Constants.cs<"c",23846>();
      var10000[145] = (String)Constants.cs<"c",23847>();
      var10000[146] = (String)Constants.cs<"c",23848>();
      var10000[147] = (String)Constants.cs<"c",23849>();
      var10000[148] = (String)Constants.cs<"c",23850>();
      var10000[149] = (String)Constants.cs<"c",23851>();
      var10000[150] = (String)Constants.cs<"c",23852>();
      var10000[151] = (String)Constants.cs<"c",23853>();
      var10000[152] = (String)Constants.cs<"c",23854>();
      var10000[153] = (String)Constants.cs<"c",23855>();
      var10000[154] = (String)Constants.cs<"c",23856>();
      var10000[155] = (String)Constants.cs<"c",23857>();
      var10000[156] = (String)Constants.cs<"c",23858>();
      var10000[157] = (String)Constants.cs<"c",23859>();
      var10000[158] = (String)Constants.cs<"c",23860>();
      var10000[159] = (String)Constants.cs<"c",23861>();
      var10000[160] = (String)Constants.cs<"c",23862>();
      var10000[161] = (String)Constants.cs<"c",23863>();
      var10000[162] = (String)Constants.cs<"c",23864>();
      var10000[163] = (String)Constants.cs<"c",23865>();
      var10000[164] = (String)Constants.cs<"c",23866>();
      var10000[165] = (String)Constants.cs<"c",23867>();
      var10000[166] = (String)Constants.cs<"c",23868>();
      var10000[167] = (String)Constants.cs<"c",23869>();
      var10000[168] = (String)Constants.cs<"c",23870>();
      var10000[169] = (String)Constants.cs<"c",23871>();
      var10000[170] = (String)Constants.cs<"c",23872>();
      var10000[171] = (String)Constants.cs<"c",23873>();
      var10000[172] = (String)Constants.cs<"c",23874>();
      var10000[173] = (String)Constants.cs<"c",23875>();
      var10000[174] = (String)Constants.cs<"c",23876>();
      var10000[175] = (String)Constants.cs<"c",23877>();
      var10000[176] = (String)Constants.cs<"c",23878>();
      var10000[177] = (String)Constants.cs<"c",23879>();
      var10000[178] = (String)Constants.cs<"c",23880>();
      var10000[179] = (String)Constants.cs<"c",23881>();
      var10000[180] = (String)Constants.cs<"c",23882>();
      var10000[181] = (String)Constants.cs<"c",23883>();
      var10000[182] = (String)Constants.cs<"c",23884>();
      var10000[183] = (String)Constants.cs<"c",23885>();
      var10000[184] = (String)Constants.cs<"c",23886>();
      var10000[185] = (String)Constants.cs<"c",23887>();
      var10000[186] = (String)Constants.cs<"c",23888>();
      var10000[187] = (String)Constants.cs<"c",23889>();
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

            if (var12.getName().equals((String)Constants.cs<"c",23890>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",23891>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",40083>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",23892>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",40084>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",23893>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",23894>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",23895>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",40085>(), 0L);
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
         if (var8 != 217 && var8 != 'P' && var8 != 219 && var8 != 236) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'b') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'S') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 217) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'P') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 219) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",23896>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",23897>()))
            .append((String)Constants.cs<"c",23898>())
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
            (String)Constants.cs<"c",23899>() + (String)Constants.cs<"c",23900>() + var1 + (String)Constants.cs<"c",23901>() + var2.toString(), var5
         );
      }
   }
}
