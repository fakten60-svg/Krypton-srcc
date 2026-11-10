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
import java.util.IdentityHashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1799;
import net.minecraft.class_243;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

public class 6n extends 5u {
   private static 6n 3J;
   private static final int 3_;
   private static final 2l 3O;
   private static final 2l 3L;
   private 4j 3i;
   private 4j 3H;
   private 4j 3h;
   private 4j 33;
   private 4j 3n;
   private 4j 30;
   private 4j 3a;
   private 4j 3D;
   private 4j 3u;
   private 4j 3k;
   private 4j 3c;
   private 4j 39;
   private 4j 38;
   private 4j 3x;
   private 4j 37;
   private 4X 3M;
   private 4e 3S;
   private 4j 3y;
   private 4X 4;
   private 4X 3A;
   private 4X 36;
   private 4e 3q;
   private 4j 3W;
   private 4T 3f;
   private 4d 3o;
   private 4d 6;
   private 4d 3g;
   private 4d 3K;
   private 4d 3l;
   private 4d 3Q;
   private 4d 3d;
   private 4d 3Z;
   private 4d 3p;
   private 4d 3j;
   private 9d 31;
   private 2L 2;
   private 3m 3z;
   private 7X 3m;
   private 3D 3s;
   private 1j 32;
   private 0T 34;
   private 4o 3E;
   private 7r 3F;
   private 2I 3B;
   private 1i 3I;
   private 4r[] 3C;
   private final long[] 3r;
   private final 2l 3P;
   private final 2l 3R;
   private final 2l 3b;
   private 6C[] 3;
   private final Map 0;
   private boolean 8;
   private int 85;
   private int 3t;
   private double 3Y;
   private double 3N;
   private class_243 3U;
   private float 1;
   private float 3w;
   private long 9;
   private float 5;
   private double 35;
   private static final long b = dev.krypton.d.a(-7252741254098734889L, -5090457342477543077L, MethodHandles.lookup().lookupClass()).a(8684736288191L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] i;
   private static final Integer[] j;
   private static final Map k;
   private static final long o;
   private static final Object[] p = new Object[307];
   private static final String[] q = new String[307];

   public _n/* $VF was: 6n*/(long var1) {
      var1 = b ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",40616>()) & (long)Constants.cl<"c",40617>();
      long var5 = (var1 ^ (long)Constants.cl<"c",40618>()) & (long)Constants.cl<"c",40619>();
      super(var3);
      this.3r = new long[c<"e">((int)Constants.ci<"c",4880>(), (long)Constants.cl<"c",40620>() ^ var1)];
      this.3P = new 2l(0, 0, 0, 0, var5);
      this.3R = new 2l(0, 0, 0, 0, var5);
      this.3b = new 2l(0, 0, 0, 0, var5);
      this.0 = new IdentityHashMap();
      e<"Í">(this, (double)Constants.cd<"c",2385>(), (long)Constants.cl<"c",40621>(), var1);
      e<"Í">(this, (float)Constants.cf<"c",746>(), (long)Constants.cl<"c",40622>(), var1);
      e<"Í">(this, (float)Constants.cf<"c",747>(), (long)Constants.cl<"c",40623>(), var1);
      e<"Í">(this, o, (long)Constants.cl<"c",40624>(), var1);
   }

   public static 6n _/* $VF was: 8*/(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = b ^ var1;
      return e<"Þ">((long)Constants.cl<"c",40625>(), var1);
   }

   @Override
   public native void _/* $VF was: 0*/(Object[] var1);

   @Override
   public native void _/* $VF was: 4*/();

   public void _m/* $VF was: 5m*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 6
      // 00c: dup
      // 00d: bipush 5
      // 00e: aaload
      // 00f: checkcast java/lang/Long
      // 012: invokevirtual java/lang/Long.longValue ()J
      // 015: lstore 2
      // 016: dup
      // 017: bipush 4
      // 018: aaload
      // 019: checkcast dev/krypton/2l
      // 01c: astore 4
      // 01e: dup
      // 01f: bipush 0
      // 020: aaload
      // 021: checkcast java/lang/String
      // 024: astore 9
      // 026: dup
      // 027: bipush 2
      // 028: aaload
      // 029: checkcast java/lang/String
      // 02c: astore 8
      // 02e: dup
      // 02f: bipush 3
      // 030: aaload
      // 031: checkcast net/minecraft/class_1799
      // 034: astore 5
      // 036: pop
      // 037: getstatic dev/krypton/6n.b J
      // 03a: lload 6
      // 03c: lxor
      // 03d: lstore 6
      // 03f: lload 6
      // 041: dup2
      // 042: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40626 ]
      // 045: lxor
      // 046: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40627 ]
      // 049: land
      // 04a: lstore 10
      // 04c: dup2
      // 04d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40628 ]
      // 050: lxor
      // 051: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40629 ]
      // 054: land
      // 055: lstore 12
      // 057: dup2
      // 058: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40630 ]
      // 05b: lxor
      // 05c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40631 ]
      // 05f: land
      // 060: lstore 14
      // 062: pop2
      // 063: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 066: astore 16
      // 068: aload 0
      // 069: aload 16
      // 06b: ifnonnull 096
      // 06e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40632 ]
      // 071: lload 6
      // 073: invokedynamic Z (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: lload 12
      // 07a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40633 ]
      // 07d: lload 6
      // 07f: invokedynamic ß (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: ifeq 119
      // 087: goto 08e
      // 08a: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 08d: athrow
      // 08e: aload 0
      // 08f: goto 096
      // 092: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 095: athrow
      // 096: aload 16
      // 098: lload 6
      // 09a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40634 ]
      // 09d: lcmp
      // 09e: ifgt 0b3
      // 0a1: ifnonnull 0cf
      // 0a4: lload 10
      // 0a6: bipush 1
      // 0a7: anewarray 282
      // 0aa: dup_x2
      // 0ab: dup_x2
      // 0ac: pop
      // 0ad: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b0: bipush 0
      // 0b1: swap
      // 0b2: aastore
      // 0b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40635 ]
      // 0b6: lload 6
      // 0b8: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: ifeq 119
      // 0c0: goto 0c7
      // 0c3: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 0c6: athrow
      // 0c7: aload 0
      // 0c8: goto 0cf
      // 0cb: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 0ce: athrow
      // 0cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40636 ]
      // 0d2: lload 6
      // 0d4: invokedynamic Z (Ljava/lang/Object;JJ)Ldev/krypton/1i; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: aload 9
      // 0db: aload 8
      // 0dd: aload 5
      // 0df: lload 14
      // 0e1: aload 4
      // 0e3: lload 2
      // 0e4: bipush 6
      // 0e6: anewarray 282
      // 0e9: dup_x2
      // 0ea: dup_x2
      // 0eb: pop
      // 0ec: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ef: bipush 5
      // 0f0: swap
      // 0f1: aastore
      // 0f2: dup_x1
      // 0f3: swap
      // 0f4: bipush 4
      // 0f5: swap
      // 0f6: aastore
      // 0f7: dup_x2
      // 0f8: dup_x2
      // 0f9: pop
      // 0fa: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0fd: bipush 3
      // 0fe: swap
      // 0ff: aastore
      // 100: dup_x1
      // 101: swap
      // 102: bipush 2
      // 103: swap
      // 104: aastore
      // 105: dup_x1
      // 106: swap
      // 107: bipush 1
      // 108: swap
      // 109: aastore
      // 10a: dup_x1
      // 10b: swap
      // 10c: bipush 0
      // 10d: swap
      // 10e: aastore
      // 10f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40637 ]
      // 112: lload 6
      // 114: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: return
   }

   public void _k/* $VF was: 4k*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 4
      // 003: aaload
      // 004: checkcast net/minecraft/class_1799
      // 007: astore 6
      // 009: dup
      // 00a: bipush 2
      // 00b: aaload
      // 00c: checkcast java/lang/String
      // 00f: astore 7
      // 011: dup
      // 012: bipush 1
      // 013: aaload
      // 014: checkcast java/lang/String
      // 017: astore 8
      // 019: dup
      // 01a: bipush 0
      // 01b: aaload
      // 01c: checkcast dev/krypton/9f
      // 01f: astore 9
      // 021: dup
      // 022: bipush 5
      // 023: aaload
      // 024: checkcast java/lang/Long
      // 027: invokevirtual java/lang/Long.longValue ()J
      // 02a: lstore 4
      // 02c: dup
      // 02d: bipush 3
      // 02e: aaload
      // 02f: checkcast java/lang/Long
      // 032: invokevirtual java/lang/Long.longValue ()J
      // 035: lstore 2
      // 036: pop
      // 037: getstatic dev/krypton/6n.b J
      // 03a: lload 2
      // 03b: lxor
      // 03c: lstore 2
      // 03d: lload 2
      // 03e: dup2
      // 03f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40638 ]
      // 042: lxor
      // 043: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40639 ]
      // 046: land
      // 047: dup2
      // 048: bipush 32
      // 04a: lushr
      // 04b: l2i
      // 04c: istore 10
      // 04e: dup2
      // 04f: bipush 32
      // 051: lshl
      // 052: bipush 40
      // 054: lushr
      // 055: l2i
      // 056: istore 11
      // 058: dup2
      // 059: bipush 56
      // 05b: lshl
      // 05c: bipush 56
      // 05e: lushr
      // 05f: l2i
      // 060: istore 12
      // 062: pop2
      // 063: dup2
      // 064: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40640 ]
      // 067: lxor
      // 068: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40641 ]
      // 06b: land
      // 06c: lstore 13
      // 06e: dup2
      // 06f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40642 ]
      // 072: lxor
      // 073: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40643 ]
      // 076: land
      // 077: lstore 15
      // 079: pop2
      // 07a: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 07d: astore 17
      // 07f: aload 0
      // 080: aload 17
      // 082: ifnonnull 0ab
      // 085: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40644 ]
      // 088: lload 2
      // 089: invokedynamic Z (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: lload 15
      // 090: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40645 ]
      // 093: lload 2
      // 094: invokedynamic ß (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: ifeq 141
      // 09c: goto 0a3
      // 09f: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 0a2: athrow
      // 0a3: aload 0
      // 0a4: goto 0ab
      // 0a7: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 0aa: athrow
      // 0ab: aload 17
      // 0ad: lload 2
      // 0ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40646 ]
      // 0b1: lcmp
      // 0b2: ifge 0c7
      // 0b5: ifnonnull 0e2
      // 0b8: lload 13
      // 0ba: bipush 1
      // 0bb: anewarray 282
      // 0be: dup_x2
      // 0bf: dup_x2
      // 0c0: pop
      // 0c1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c4: bipush 0
      // 0c5: swap
      // 0c6: aastore
      // 0c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40647 ]
      // 0ca: lload 2
      // 0cb: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: ifeq 141
      // 0d3: goto 0da
      // 0d6: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 0d9: athrow
      // 0da: aload 0
      // 0db: goto 0e2
      // 0de: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 0e1: athrow
      // 0e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40648 ]
      // 0e5: lload 2
      // 0e6: invokedynamic Z (Ljava/lang/Object;JJ)Ldev/krypton/1i; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: aload 9
      // 0ed: aload 8
      // 0ef: iload 10
      // 0f1: iload 11
      // 0f3: aload 7
      // 0f5: aload 6
      // 0f7: lload 4
      // 0f9: iload 12
      // 0fb: i2b
      // 0fc: bipush 8
      // 0fe: anewarray 282
      // 101: dup_x1
      // 102: swap
      // 103: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 106: bipush 7
      // 108: swap
      // 109: aastore
      // 10a: dup_x2
      // 10b: dup_x2
      // 10c: pop
      // 10d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 110: bipush 6
      // 112: swap
      // 113: aastore
      // 114: dup_x1
      // 115: swap
      // 116: bipush 5
      // 117: swap
      // 118: aastore
      // 119: dup_x1
      // 11a: swap
      // 11b: bipush 4
      // 11c: swap
      // 11d: aastore
      // 11e: dup_x1
      // 11f: swap
      // 120: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 123: bipush 3
      // 124: swap
      // 125: aastore
      // 126: dup_x1
      // 127: swap
      // 128: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 12b: bipush 2
      // 12c: swap
      // 12d: aastore
      // 12e: dup_x1
      // 12f: swap
      // 130: bipush 1
      // 131: swap
      // 132: aastore
      // 133: dup_x1
      // 134: swap
      // 135: bipush 0
      // 136: swap
      // 137: aastore
      // 138: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40649 ]
      // 13b: lload 2
      // 13c: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: return
   }

   public void _b/* $VF was: 4b*/(Object[] var1) {
      long var8 = (Long)var1[5];
      String var5 = (String)var1[2];
      String var4 = (String)var1[1];
      9f var3 = (9f)var1[0];
      class_1799 var2 = (class_1799)var1[3];
      long var6 = (Long)var1[4];
      var8 = b ^ var8;
      long var10 = (var8 ^ (long)Constants.cl<"c",40650>()) & (long)Constants.cl<"c",40651>();
      1i var10000 = e<"Z">(this, (long)Constants.cl<"c",40652>(), var8);
      Object[] var10008 = new Object[]{null, var3, var4, var5, var2, var6};
      var10008[0] = var10;
      e<"ß">(var10000, var10008, (long)Constants.cl<"c",40653>(), var8);
   }

   private void _/* $VF was: 9*/(5u param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/6n.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40654 ]
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40655 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40656 ]
      // 011: land
      // 012: lstore 5
      // 014: dup2
      // 015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40657 ]
      // 018: lxor
      // 019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40658 ]
      // 01c: land
      // 01d: lstore 7
      // 01f: dup2
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40659 ]
      // 023: lxor
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40660 ]
      // 027: land
      // 028: lstore 9
      // 02a: dup2
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40661 ]
      // 02e: lxor
      // 02f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40662 ]
      // 032: land
      // 033: lstore 11
      // 035: dup2
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40663 ]
      // 039: lxor
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40664 ]
      // 03d: land
      // 03e: lstore 13
      // 040: pop2
      // 041: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 044: astore 15
      // 046: aload 0
      // 047: aload 15
      // 049: ifnonnull 076
      // 04c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40665 ]
      // 04f: lload 3
      // 050: invokedynamic Z (Ljava/lang/Object;JJ)Ldev/krypton/2I; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: aload 1
      // 056: iload 2
      // 057: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40666 ]
      // 05a: lload 3
      // 05b: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: aload 1
      // 061: instanceof dev/krypton/6n
      // 064: ifne 0bc
      // 067: goto 06e
      // 06a: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 06d: athrow
      // 06e: aload 1
      // 06f: goto 076
      // 072: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 075: athrow
      // 076: aload 15
      // 078: ifnonnull 090
      // 07b: instanceof dev/krypton/6a
      // 07e: ifne 0bc
      // 081: goto 088
      // 084: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 087: athrow
      // 088: aload 1
      // 089: goto 090
      // 08c: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 08f: athrow
      // 090: aload 15
      // 092: ifnonnull 0aa
      // 095: instanceof dev/krypton/6h
      // 098: ifne 0bc
      // 09b: goto 0a2
      // 09e: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 0a1: athrow
      // 0a2: aload 1
      // 0a3: goto 0aa
      // 0a6: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 0a9: athrow
      // 0aa: aload 15
      // 0ac: ifnonnull 0c2
      // 0af: instanceof dev/krypton/5K
      // 0b2: ifeq 0c1
      // 0b5: goto 0bc
      // 0b8: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 0bb: athrow
      // 0bc: return
      // 0bd: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 0c0: athrow
      // 0c1: aload 1
      // 0c2: lload 13
      // 0c4: bipush 1
      // 0c5: anewarray 282
      // 0c8: dup_x2
      // 0c9: dup_x2
      // 0ca: pop
      // 0cb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ce: bipush 0
      // 0cf: swap
      // 0d0: aastore
      // 0d1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40667 ]
      // 0d4: lload 3
      // 0d5: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: astore 16
      // 0dc: aload 16
      // 0de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40668 ]
      // 0e1: lload 3
      // 0e2: invokedynamic Þ (JJ)Ljava/util/Locale; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40669 ]
      // 0ea: lload 3
      // 0eb: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: astore 17
      // 0f2: aload 17
      // 0f4: aload 15
      // 0f6: ifnonnull 122
      // 0f9: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4881 ]
      // 0fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40670 ]
      // 0ff: lload 3
      // 100: lxor
      // 101: invokedynamic g (IJ)Ljava/lang/String; bsm=dev/krypton/6n.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40671 ]
      // 109: lload 3
      // 10a: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: ifne 147
      // 112: goto 119
      // 115: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 118: athrow
      // 119: aload 17
      // 11b: goto 122
      // 11e: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 121: athrow
      // 122: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4882 ]
      // 125: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40672 ]
      // 128: lload 3
      // 129: lxor
      // 12a: invokedynamic g (IJ)Ljava/lang/String; bsm=dev/krypton/6n.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40673 ]
      // 132: lload 3
      // 133: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: aload 15
      // 13a: ifnonnull 169
      // 13d: ifeq 148
      // 140: goto 147
      // 143: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 146: athrow
      // 147: return
      // 148: aload 0
      // 149: aload 15
      // 14b: ifnonnull 16d
      // 14e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40674 ]
      // 151: lload 3
      // 152: invokedynamic Z (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157: lload 7
      // 159: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40675 ]
      // 15c: lload 3
      // 15d: invokedynamic ß (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: goto 169
      // 165: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 168: athrow
      // 169: ifeq 1e7
      // 16c: aload 0
      // 16d: aload 15
      // 16f: ifnonnull 19c
      // 172: lload 5
      // 174: bipush 1
      // 175: anewarray 282
      // 178: dup_x2
      // 179: dup_x2
      // 17a: pop
      // 17b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 17e: bipush 0
      // 17f: swap
      // 180: aastore
      // 181: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40676 ]
      // 184: lload 3
      // 185: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: ifeq 1e7
      // 18d: goto 194
      // 190: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 193: athrow
      // 194: aload 0
      // 195: goto 19c
      // 198: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 19b: athrow
      // 19c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40677 ]
      // 19f: lload 3
      // 1a0: invokedynamic Z (Ljava/lang/Object;JJ)Ldev/krypton/1i; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a5: new dev/krypton/1L
      // 1a8: dup
      // 1a9: aload 16
      // 1ab: iload 2
      // 1ac: aload 1
      // 1ad: lload 11
      // 1af: bipush 1
      // 1b0: anewarray 282
      // 1b3: dup_x2
      // 1b4: dup_x2
      // 1b5: pop
      // 1b6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1b9: bipush 0
      // 1ba: swap
      // 1bb: aastore
      // 1bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40678 ]
      // 1bf: lload 3
      // 1c0: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/9h; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c5: invokespecial dev/krypton/1L.<init> (Ljava/lang/String;ZLdev/krypton/9h;)V
      // 1c8: lload 9
      // 1ca: dup2_x1
      // 1cb: pop2
      // 1cc: bipush 2
      // 1cd: anewarray 282
      // 1d0: dup_x1
      // 1d1: swap
      // 1d2: bipush 1
      // 1d3: swap
      // 1d4: aastore
      // 1d5: dup_x2
      // 1d6: dup_x2
      // 1d7: pop
      // 1d8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1db: bipush 0
      // 1dc: swap
      // 1dd: aastore
      // 1de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40679 ]
      // 1e1: lload 3
      // 1e2: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e7: return
   }

   @3T
   public void _/* $VF was: 6*/(78 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/6n.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40680 ]
      // 006: lxor
      // 007: lstore 2
      // 008: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 00b: astore 4
      // 00d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40681 ]
      // 010: lload 2
      // 011: invokedynamic é (JJ)J bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 016: lstore 5
      // 018: aload 0
      // 019: aload 4
      // 01b: ifnonnull 0e3
      // 01e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40682 ]
      // 021: lload 2
      // 022: invokedynamic Z (Ljava/lang/Object;JJ)[J bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 027: aload 0
      // 028: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40683 ]
      // 02b: lload 2
      // 02c: invokedynamic Z (Ljava/lang/Object;JJ)I bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4883 ]
      // 034: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40684 ]
      // 037: lload 2
      // 038: lxor
      // 039: invokedynamic e (IJ)I bsm=dev/krypton/6n.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: irem
      // 03f: lload 5
      // 041: lastore
      // 042: aload 0
      // 043: dup
      // 044: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40685 ]
      // 047: lload 2
      // 048: invokedynamic Z (Ljava/lang/Object;JJ)I bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: bipush 1
      // 04e: iadd
      // 04f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40686 ]
      // 052: lload 2
      // 053: invokedynamic Í (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: aload 0
      // 059: dup
      // 05a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40687 ]
      // 05d: lload 2
      // 05e: invokedynamic Z (Ljava/lang/Object;JJ)I bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: bipush 1
      // 064: iadd
      // 065: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40688 ]
      // 068: lload 2
      // 069: invokedynamic Í (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: aload 0
      // 06f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40689 ]
      // 072: lload 2
      // 073: invokedynamic Z (Ljava/lang/Object;JJ)I bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4884 ]
      // 07b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40690 ]
      // 07e: lload 2
      // 07f: lxor
      // 080: invokedynamic e (IJ)I bsm=dev/krypton/6n.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: if_icmplt 0e2
      // 088: goto 08f
      // 08b: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 08e: athrow
      // 08f: lload 5
      // 091: aload 0
      // 092: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40691 ]
      // 095: lload 2
      // 096: invokedynamic Z (Ljava/lang/Object;JJ)[J bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: aload 0
      // 09c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40692 ]
      // 09f: lload 2
      // 0a0: invokedynamic Z (Ljava/lang/Object;JJ)I bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4885 ]
      // 0a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40693 ]
      // 0ab: lload 2
      // 0ac: lxor
      // 0ad: invokedynamic e (IJ)I bsm=dev/krypton/6n.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: irem
      // 0b3: laload
      // 0b4: lsub
      // 0b5: lstore 7
      // 0b7: lload 7
      // 0b9: lconst_0
      // 0ba: lcmp
      // 0bb: ifle 0e2
      // 0be: aload 0
      // 0bf: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2386 ]
      // 0c2: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2387 ]
      // 0c5: lload 7
      // 0c7: l2d
      // 0c8: ddiv
      // 0c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40694 ]
      // 0cc: lload 2
      // 0cd: invokedynamic é (DDJJ)D bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40695 ]
      // 0d5: lload 2
      // 0d6: invokedynamic Í (Ljava/lang/Object;DJJ)V bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: goto 0e2
      // 0de: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 0e1: athrow
      // 0e2: aload 0
      // 0e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40696 ]
      // 0e6: lload 2
      // 0e7: invokedynamic Z (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: aload 4
      // 0ee: ifnonnull 115
      // 0f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40697 ]
      // 0f4: lload 2
      // 0f5: invokedynamic Z (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: ifnull 1b2
      // 0fd: goto 104
      // 100: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 103: athrow
      // 104: aload 0
      // 105: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40698 ]
      // 108: lload 2
      // 109: invokedynamic Z (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: goto 115
      // 111: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 114: athrow
      // 115: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40699 ]
      // 118: lload 2
      // 119: invokedynamic Z (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40700 ]
      // 121: lload 2
      // 122: invokedynamic ß (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: astore 7
      // 129: aload 0
      // 12a: aload 4
      // 12c: ifnonnull 1a7
      // 12f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40701 ]
      // 132: lload 2
      // 133: invokedynamic Z (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: ifnull 1a6
      // 13b: goto 142
      // 13e: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 141: athrow
      // 142: aload 7
      // 144: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40702 ]
      // 147: lload 2
      // 148: invokedynamic Z (Ljava/lang/Object;JJ)D bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: aload 0
      // 14e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40703 ]
      // 151: lload 2
      // 152: invokedynamic Z (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40704 ]
      // 15a: lload 2
      // 15b: invokedynamic Z (Ljava/lang/Object;JJ)D bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 160: dsub
      // 161: dstore 8
      // 163: aload 7
      // 165: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40705 ]
      // 168: lload 2
      // 169: invokedynamic Z (Ljava/lang/Object;JJ)D bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e: aload 0
      // 16f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40706 ]
      // 172: lload 2
      // 173: invokedynamic Z (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40707 ]
      // 17b: lload 2
      // 17c: invokedynamic Z (Ljava/lang/Object;JJ)D bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: dsub
      // 182: dstore 10
      // 184: aload 0
      // 185: dload 8
      // 187: dload 8
      // 189: dmul
      // 18a: dload 10
      // 18c: dload 10
      // 18e: dmul
      // 18f: dadd
      // 190: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40708 ]
      // 193: lload 2
      // 194: invokedynamic é (DJJ)D bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 199: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2388 ]
      // 19c: dmul
      // 19d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40709 ]
      // 1a0: lload 2
      // 1a1: invokedynamic Í (Ljava/lang/Object;DJJ)V bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: aload 0
      // 1a7: aload 7
      // 1a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40710 ]
      // 1ac: lload 2
      // 1ad: invokedynamic Í (Ljava/lang/Object;Lnet/minecraft/class_243;JJ)V bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b2: return
   }

   @3T
   public void _/* $VF was: 3*/(0a param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/6n.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40711 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40712 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40713 ]
      // 011: land
      // 012: lstore 4
      // 014: dup2
      // 015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40714 ]
      // 018: lxor
      // 019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40715 ]
      // 01c: land
      // 01d: lstore 6
      // 01f: dup2
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40716 ]
      // 023: lxor
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40717 ]
      // 027: land
      // 028: lstore 8
      // 02a: dup2
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40718 ]
      // 02e: lxor
      // 02f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40719 ]
      // 032: land
      // 033: lstore 10
      // 035: dup2
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40720 ]
      // 039: lxor
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40721 ]
      // 03d: land
      // 03e: lstore 12
      // 040: dup2
      // 041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40722 ]
      // 044: lxor
      // 045: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40723 ]
      // 048: land
      // 049: lstore 14
      // 04b: dup2
      // 04c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40724 ]
      // 04f: lxor
      // 050: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40725 ]
      // 053: land
      // 054: lstore 16
      // 056: dup2
      // 057: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40726 ]
      // 05a: lxor
      // 05b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40727 ]
      // 05e: land
      // 05f: lstore 18
      // 061: dup2
      // 062: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40728 ]
      // 065: lxor
      // 066: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40729 ]
      // 069: land
      // 06a: lstore 20
      // 06c: dup2
      // 06d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40730 ]
      // 070: lxor
      // 071: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40731 ]
      // 074: land
      // 075: lstore 22
      // 077: dup2
      // 078: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40732 ]
      // 07b: lxor
      // 07c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40733 ]
      // 07f: land
      // 080: lstore 24
      // 082: dup2
      // 083: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40734 ]
      // 086: lxor
      // 087: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40735 ]
      // 08a: land
      // 08b: lstore 26
      // 08d: dup2
      // 08e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40736 ]
      // 091: lxor
      // 092: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40737 ]
      // 095: land
      // 096: lstore 28
      // 098: dup2
      // 099: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40738 ]
      // 09c: lxor
      // 09d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40739 ]
      // 0a0: land
      // 0a1: lstore 30
      // 0a3: dup2
      // 0a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40740 ]
      // 0a7: lxor
      // 0a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40741 ]
      // 0ab: land
      // 0ac: lstore 32
      // 0ae: dup2
      // 0af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40742 ]
      // 0b2: lxor
      // 0b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40743 ]
      // 0b6: land
      // 0b7: lstore 34
      // 0b9: pop2
      // 0ba: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 0bd: astore 36
      // 0bf: aload 0
      // 0c0: aload 36
      // 0c2: ifnonnull 0ef
      // 0c5: lload 20
      // 0c7: bipush 1
      // 0c8: anewarray 282
      // 0cb: dup_x2
      // 0cc: dup_x2
      // 0cd: pop
      // 0ce: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d1: bipush 0
      // 0d2: swap
      // 0d3: aastore
      // 0d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40744 ]
      // 0d7: lload 2
      // 0d8: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: ifeq 116
      // 0e0: goto 0e7
      // 0e3: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 0e6: athrow
      // 0e7: aload 0
      // 0e8: goto 0ef
      // 0eb: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 0ee: athrow
      // 0ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40745 ]
      // 0f2: lload 2
      // 0f3: invokedynamic Z (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40746 ]
      // 0fb: lload 2
      // 0fc: invokedynamic Z (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40747 ]
      // 104: lload 2
      // 105: invokedynamic Þ (JJ)Ldev/krypton/2E; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40748 ]
      // 10d: lload 2
      // 10e: invokedynamic Z (Ljava/lang/Object;JJ)Ldev/krypton/56; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: if_acmpne 11b
      // 116: return
      // 117: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 11a: athrow
      // 11b: aload 1
      // 11c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40749 ]
      // 11f: lload 2
      // 120: invokedynamic Z (Ljava/lang/Object;JJ)Lnet/minecraft/class_332; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: astore 37
      // 127: lload 30
      // 129: bipush 1
      // 12a: anewarray 282
      // 12d: dup_x2
      // 12e: dup_x2
      // 12f: pop
      // 130: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 133: bipush 0
      // 134: swap
      // 135: aastore
      // 136: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40750 ]
      // 139: lload 2
      // 13a: invokedynamic é (Ljava/lang/Object;JJ)V bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: aload 0
      // 140: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40751 ]
      // 143: lload 2
      // 144: invokedynamic Z (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40752 ]
      // 14c: lload 2
      // 14d: invokedynamic ß (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40753 ]
      // 155: lload 2
      // 156: invokedynamic ß (Ljava/lang/Object;JJ)I bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: istore 38
      // 15d: aload 0
      // 15e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40754 ]
      // 161: lload 2
      // 162: invokedynamic Z (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40755 ]
      // 16a: lload 2
      // 16b: invokedynamic ß (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40756 ]
      // 173: lload 2
      // 174: invokedynamic ß (Ljava/lang/Object;JJ)I bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: istore 39
      // 17b: lload 22
      // 17d: bipush 1
      // 17e: anewarray 282
      // 181: dup_x2
      // 182: dup_x2
      // 183: pop
      // 184: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 187: bipush 0
      // 188: swap
      // 189: aastore
      // 18a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40757 ]
      // 18d: lload 2
      // 18e: invokedynamic é (Ljava/lang/Object;JJ)Ldev/krypton/0M; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 193: lload 6
      // 195: bipush 1
      // 196: anewarray 282
      // 199: dup_x2
      // 19a: dup_x2
      // 19b: pop
      // 19c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 19f: bipush 0
      // 1a0: swap
      // 1a1: aastore
      // 1a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40758 ]
      // 1a5: lload 2
      // 1a6: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40759 ]
      // 1ae: lload 2
      // 1af: invokedynamic Þ (JJ)Ldev/krypton/2z; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: lload 10
      // 1b6: bipush 1
      // 1b7: anewarray 282
      // 1ba: dup_x2
      // 1bb: dup_x2
      // 1bc: pop
      // 1bd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1c0: bipush 0
      // 1c1: swap
      // 1c2: aastore
      // 1c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40760 ]
      // 1c6: lload 2
      // 1c7: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: aload 0
      // 1cd: iload 38
      // 1cf: i2f
      // 1d0: lload 4
      // 1d2: bipush 2
      // 1d3: anewarray 282
      // 1d6: dup_x2
      // 1d7: dup_x2
      // 1d8: pop
      // 1d9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1dc: bipush 1
      // 1dd: swap
      // 1de: aastore
      // 1df: dup_x1
      // 1e0: swap
      // 1e1: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1e4: bipush 0
      // 1e5: swap
      // 1e6: aastore
      // 1e7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40761 ]
      // 1ea: lload 2
      // 1eb: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f0: aload 0
      // 1f1: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 748 ]
      // 1f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40762 ]
      // 1f7: lload 2
      // 1f8: invokedynamic Í (Ljava/lang/Object;FJJ)V bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fd: aload 0
      // 1fe: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 749 ]
      // 201: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40763 ]
      // 204: lload 2
      // 205: invokedynamic Í (Ljava/lang/Object;FJJ)V bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20a: aload 0
      // 20b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40764 ]
      // 20e: lload 2
      // 20f: invokedynamic Z (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 214: aload 0
      // 215: aload 36
      // 217: ifnonnull 2c8
      // 21a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40765 ]
      // 21d: lload 2
      // 21e: invokedynamic Z (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 223: lload 32
      // 225: bipush 1
      // 226: anewarray 282
      // 229: dup_x2
      // 22a: dup_x2
      // 22b: pop
      // 22c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 22f: bipush 0
      // 230: swap
      // 231: aastore
      // 232: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40766 ]
      // 235: lload 2
      // 236: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23b: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 750 ]
      // 23e: fmul
      // 23f: f2i
      // 240: lload 24
      // 242: dup2_x1
      // 243: pop2
      // 244: bipush 3
      // 245: anewarray 282
      // 248: dup_x1
      // 249: swap
      // 24a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 24d: bipush 2
      // 24e: swap
      // 24f: aastore
      // 250: dup_x2
      // 251: dup_x2
      // 252: pop
      // 253: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 256: bipush 1
      // 257: swap
      // 258: aastore
      // 259: dup_x1
      // 25a: swap
      // 25b: bipush 0
      // 25c: swap
      // 25d: aastore
      // 25e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40767 ]
      // 261: lload 2
      // 262: invokedynamic é (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 267: pop
      // 268: aload 0
      // 269: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40768 ]
      // 26c: lload 2
      // 26d: invokedynamic Z (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 272: aload 0
      // 273: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40769 ]
      // 276: lload 2
      // 277: invokedynamic Z (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27c: lload 8
      // 27e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40770 ]
      // 281: lload 2
      // 282: invokedynamic ß (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 287: ifeq 2c7
      // 28a: bipush 2
      // 28b: lload 16
      // 28d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4886 ]
      // 290: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40771 ]
      // 293: lload 2
      // 294: lxor
      // 295: invokedynamic e (IJ)I bsm=dev/krypton/6n.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29a: bipush 3
      // 29b: anewarray 282
      // 29e: dup_x1
      // 29f: swap
      // 2a0: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2a3: bipush 2
      // 2a4: swap
      // 2a5: aastore
      // 2a6: dup_x2
      // 2a7: dup_x2
      // 2a8: pop
      // 2a9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2ac: bipush 1
      // 2ad: swap
      // 2ae: aastore
      // 2af: dup_x1
      // 2b0: swap
      // 2b1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2b4: bipush 0
      // 2b5: swap
      // 2b6: aastore
      // 2b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40772 ]
      // 2ba: lload 2
      // 2bb: invokedynamic é (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c0: goto 2e9
      // 2c3: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 2c6: athrow
      // 2c7: aload 0
      // 2c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40773 ]
      // 2cb: lload 2
      // 2cc: invokedynamic Z (Ljava/lang/Object;JJ)Ldev/krypton/4T; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d1: lload 18
      // 2d3: bipush 1
      // 2d4: anewarray 282
      // 2d7: dup_x2
      // 2d8: dup_x2
      // 2d9: pop
      // 2da: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2dd: bipush 0
      // 2de: swap
      // 2df: aastore
      // 2e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40774 ]
      // 2e3: lload 2
      // 2e4: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e9: lload 12
      // 2eb: bipush 2
      // 2ec: anewarray 282
      // 2ef: dup_x2
      // 2f0: dup_x2
      // 2f1: pop
      // 2f2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2f5: bipush 1
      // 2f6: swap
      // 2f7: aastore
      // 2f8: dup_x1
      // 2f9: swap
      // 2fa: bipush 0
      // 2fb: swap
      // 2fc: aastore
      // 2fd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40775 ]
      // 300: lload 2
      // 301: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 306: pop
      // 307: aload 0
      // 308: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40776 ]
      // 30b: lload 2
      // 30c: invokedynamic Z (Ljava/lang/Object;JJ)[Ldev/krypton/4r; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 311: astore 40
      // 313: aload 40
      // 315: arraylength
      // 316: istore 41
      // 318: bipush 0
      // 319: istore 42
      // 31b: iload 42
      // 31d: iload 41
      // 31f: if_icmpge 378
      // 322: aload 40
      // 324: iload 42
      // 326: aaload
      // 327: astore 43
      // 329: aload 36
      // 32b: aload 43
      // 32d: aload 0
      // 32e: aload 37
      // 330: iload 38
      // 332: iload 39
      // 334: lload 14
      // 336: bipush 5
      // 337: anewarray 282
      // 33a: dup_x2
      // 33b: dup_x2
      // 33c: pop
      // 33d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 340: bipush 4
      // 341: swap
      // 342: aastore
      // 343: dup_x1
      // 344: swap
      // 345: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 348: bipush 3
      // 349: swap
      // 34a: aastore
      // 34b: dup_x1
      // 34c: swap
      // 34d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 350: bipush 2
      // 351: swap
      // 352: aastore
      // 353: dup_x1
      // 354: swap
      // 355: bipush 1
      // 356: swap
      // 357: aastore
      // 358: dup_x1
      // 359: swap
      // 35a: bipush 0
      // 35b: swap
      // 35c: aastore
      // 35d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40777 ]
      // 360: lload 2
      // 361: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 366: ifnonnull 3c9
      // 369: iinc 42 1
      // 36c: aload 36
      // 36e: ifnull 31b
      // 371: goto 378
      // 374: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 377: athrow
      // 378: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40778 ]
      // 37b: lload 2
      // 37c: invokedynamic Þ (JJ)Ldev/krypton/2z; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 381: lload 34
      // 383: bipush 1
      // 384: anewarray 282
      // 387: dup_x2
      // 388: dup_x2
      // 389: pop
      // 38a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 38d: bipush 0
      // 38e: swap
      // 38f: aastore
      // 390: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40779 ]
      // 393: lload 2
      // 394: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 399: lload 22
      // 39b: bipush 1
      // 39c: anewarray 282
      // 39f: dup_x2
      // 3a0: dup_x2
      // 3a1: pop
      // 3a2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3a5: bipush 0
      // 3a6: swap
      // 3a7: aastore
      // 3a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40780 ]
      // 3ab: lload 2
      // 3ac: invokedynamic é (Ljava/lang/Object;JJ)Ldev/krypton/0M; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b1: lload 26
      // 3b3: bipush 1
      // 3b4: anewarray 282
      // 3b7: dup_x2
      // 3b8: dup_x2
      // 3b9: pop
      // 3ba: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3bd: bipush 0
      // 3be: swap
      // 3bf: aastore
      // 3c0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40781 ]
      // 3c3: lload 2
      // 3c4: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c9: goto 422
      // 3cc: astore 44
      // 3ce: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40782 ]
      // 3d1: lload 2
      // 3d2: invokedynamic Þ (JJ)Ldev/krypton/2z; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d7: lload 34
      // 3d9: bipush 1
      // 3da: anewarray 282
      // 3dd: dup_x2
      // 3de: dup_x2
      // 3df: pop
      // 3e0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3e3: bipush 0
      // 3e4: swap
      // 3e5: aastore
      // 3e6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40783 ]
      // 3e9: lload 2
      // 3ea: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ef: lload 22
      // 3f1: bipush 1
      // 3f2: anewarray 282
      // 3f5: dup_x2
      // 3f6: dup_x2
      // 3f7: pop
      // 3f8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3fb: bipush 0
      // 3fc: swap
      // 3fd: aastore
      // 3fe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40784 ]
      // 401: lload 2
      // 402: invokedynamic é (Ljava/lang/Object;JJ)Ldev/krypton/0M; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 407: lload 26
      // 409: bipush 1
      // 40a: anewarray 282
      // 40d: dup_x2
      // 40e: dup_x2
      // 40f: pop
      // 410: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 413: bipush 0
      // 414: swap
      // 415: aastore
      // 416: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40785 ]
      // 419: lload 2
      // 41a: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41f: aload 44
      // 421: athrow
      // 422: lload 28
      // 424: bipush 1
      // 425: anewarray 282
      // 428: dup_x2
      // 429: dup_x2
      // 42a: pop
      // 42b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 42e: bipush 0
      // 42f: swap
      // 430: aastore
      // 431: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40786 ]
      // 434: lload 2
      // 435: invokedynamic é (Ljava/lang/Object;JJ)V bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43a: return
   }

   @3T(
      8 = 4
   )
   public void _s/* $VF was: 3s*/(0a param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/6n.b J
      // 03: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40787 ]
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40788 ]
      // 0d: lxor
      // 0e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40789 ]
      // 11: land
      // 12: lstore 4
      // 14: dup2
      // 15: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40790 ]
      // 18: lxor
      // 19: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40791 ]
      // 1c: land
      // 1d: lstore 6
      // 1f: pop2
      // 20: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 23: astore 8
      // 25: aload 0
      // 26: aload 8
      // 28: ifnonnull 55
      // 2b: lload 4
      // 2d: bipush 1
      // 2e: anewarray 282
      // 31: dup_x2
      // 32: dup_x2
      // 33: pop
      // 34: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 37: bipush 0
      // 38: swap
      // 39: aastore
      // 3a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40792 ]
      // 3d: lload 2
      // 3e: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: ifeq 88
      // 46: goto 4d
      // 49: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 4c: athrow
      // 4d: aload 0
      // 4e: goto 55
      // 51: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 54: athrow
      // 55: aload 8
      // 57: ifnonnull 8e
      // 5a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40793 ]
      // 5d: lload 2
      // 5e: invokedynamic Z (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40794 ]
      // 66: lload 2
      // 67: invokedynamic Z (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40795 ]
      // 6f: lload 2
      // 70: invokedynamic Þ (JJ)Ldev/krypton/2E; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40796 ]
      // 78: lload 2
      // 79: invokedynamic Z (Ljava/lang/Object;JJ)Ldev/krypton/56; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: if_acmpne 8d
      // 81: goto 88
      // 84: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 87: athrow
      // 88: return
      // 89: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 8c: athrow
      // 8d: aload 0
      // 8e: aload 1
      // 8f: lload 6
      // 91: bipush 2
      // 92: anewarray 282
      // 95: dup_x2
      // 96: dup_x2
      // 97: pop
      // 98: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9b: bipush 1
      // 9c: swap
      // 9d: aastore
      // 9e: dup_x1
      // 9f: swap
      // a0: bipush 0
      // a1: swap
      // a2: aastore
      // a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40797 ]
      // a6: lload 2
      // a7: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ac: return
   }

   void _Q/* $VF was: 3Q*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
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
      // 00e: checkcast dev/krypton/0a
      // 011: astore 2
      // 012: pop
      // 013: getstatic dev/krypton/6n.b J
      // 016: lload 3
      // 017: lxor
      // 018: lstore 3
      // 019: lload 3
      // 01a: dup2
      // 01b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40798 ]
      // 01e: lxor
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40799 ]
      // 022: land
      // 023: lstore 5
      // 025: dup2
      // 026: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40800 ]
      // 029: lxor
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40801 ]
      // 02d: land
      // 02e: lstore 7
      // 030: dup2
      // 031: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40802 ]
      // 034: lxor
      // 035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40803 ]
      // 038: land
      // 039: lstore 9
      // 03b: dup2
      // 03c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40804 ]
      // 03f: lxor
      // 040: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40805 ]
      // 043: land
      // 044: lstore 11
      // 046: dup2
      // 047: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40806 ]
      // 04a: lxor
      // 04b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40807 ]
      // 04e: land
      // 04f: lstore 13
      // 051: dup2
      // 052: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40808 ]
      // 055: lxor
      // 056: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40809 ]
      // 059: land
      // 05a: lstore 15
      // 05c: dup2
      // 05d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40810 ]
      // 060: lxor
      // 061: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40811 ]
      // 064: land
      // 065: lstore 17
      // 067: dup2
      // 068: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40812 ]
      // 06b: lxor
      // 06c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40813 ]
      // 06f: land
      // 070: lstore 19
      // 072: dup2
      // 073: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40814 ]
      // 076: lxor
      // 077: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40815 ]
      // 07a: land
      // 07b: lstore 21
      // 07d: dup2
      // 07e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40816 ]
      // 081: lxor
      // 082: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40817 ]
      // 085: land
      // 086: lstore 23
      // 088: dup2
      // 089: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40818 ]
      // 08c: lxor
      // 08d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40819 ]
      // 090: land
      // 091: lstore 25
      // 093: dup2
      // 094: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40820 ]
      // 097: lxor
      // 098: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40821 ]
      // 09b: land
      // 09c: lstore 27
      // 09e: pop2
      // 09f: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 0a2: astore 29
      // 0a4: aload 2
      // 0a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40822 ]
      // 0a8: lload 3
      // 0a9: invokedynamic Z (Ljava/lang/Object;JJ)Lnet/minecraft/class_332; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: astore 30
      // 0b0: lload 21
      // 0b2: bipush 1
      // 0b3: anewarray 282
      // 0b6: dup_x2
      // 0b7: dup_x2
      // 0b8: pop
      // 0b9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0bc: bipush 0
      // 0bd: swap
      // 0be: aastore
      // 0bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40823 ]
      // 0c2: lload 3
      // 0c3: invokedynamic é (Ljava/lang/Object;JJ)V bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: aload 0
      // 0c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40824 ]
      // 0cc: lload 3
      // 0cd: invokedynamic Z (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: aload 0
      // 0d3: aload 29
      // 0d5: ifnonnull 134
      // 0d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40825 ]
      // 0db: lload 3
      // 0dc: invokedynamic Z (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: lload 11
      // 0e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40826 ]
      // 0e6: lload 3
      // 0e7: invokedynamic ß (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: ifeq 133
      // 0ef: goto 0f6
      // 0f2: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 0f5: athrow
      // 0f6: bipush 2
      // 0f7: lload 25
      // 0f9: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4887 ]
      // 0fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40827 ]
      // 0ff: lload 3
      // 100: lxor
      // 101: invokedynamic e (IJ)I bsm=dev/krypton/6n.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: bipush 3
      // 107: anewarray 282
      // 10a: dup_x1
      // 10b: swap
      // 10c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 10f: bipush 2
      // 110: swap
      // 111: aastore
      // 112: dup_x2
      // 113: dup_x2
      // 114: pop
      // 115: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 118: bipush 1
      // 119: swap
      // 11a: aastore
      // 11b: dup_x1
      // 11c: swap
      // 11d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 120: bipush 0
      // 121: swap
      // 122: aastore
      // 123: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40828 ]
      // 126: lload 3
      // 127: invokedynamic é (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: goto 155
      // 12f: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 132: athrow
      // 133: aload 0
      // 134: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40829 ]
      // 137: lload 3
      // 138: invokedynamic Z (Ljava/lang/Object;JJ)Ldev/krypton/4T; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: lload 27
      // 13f: bipush 1
      // 140: anewarray 282
      // 143: dup_x2
      // 144: dup_x2
      // 145: pop
      // 146: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 149: bipush 0
      // 14a: swap
      // 14b: aastore
      // 14c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40830 ]
      // 14f: lload 3
      // 150: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: lload 19
      // 157: bipush 2
      // 158: anewarray 282
      // 15b: dup_x2
      // 15c: dup_x2
      // 15d: pop
      // 15e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 161: bipush 1
      // 162: swap
      // 163: aastore
      // 164: dup_x1
      // 165: swap
      // 166: bipush 0
      // 167: swap
      // 168: aastore
      // 169: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40831 ]
      // 16c: lload 3
      // 16d: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: pop
      // 173: lload 7
      // 175: bipush 1
      // 176: anewarray 282
      // 179: dup_x2
      // 17a: dup_x2
      // 17b: pop
      // 17c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 17f: bipush 0
      // 180: swap
      // 181: aastore
      // 182: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40832 ]
      // 185: lload 3
      // 186: invokedynamic é (Ljava/lang/Object;JJ)Ldev/krypton/0M; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18b: lload 5
      // 18d: bipush 1
      // 18e: anewarray 282
      // 191: dup_x2
      // 192: dup_x2
      // 193: pop
      // 194: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 197: bipush 0
      // 198: swap
      // 199: aastore
      // 19a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40833 ]
      // 19d: lload 3
      // 19e: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40834 ]
      // 1a6: lload 3
      // 1a7: invokedynamic Þ (JJ)Ldev/krypton/2z; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ac: lload 13
      // 1ae: bipush 1
      // 1af: anewarray 282
      // 1b2: dup_x2
      // 1b3: dup_x2
      // 1b4: pop
      // 1b5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1b8: bipush 0
      // 1b9: swap
      // 1ba: aastore
      // 1bb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40835 ]
      // 1be: lload 3
      // 1bf: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c4: aload 0
      // 1c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40836 ]
      // 1c8: lload 3
      // 1c9: invokedynamic Z (Ljava/lang/Object;JJ)Ldev/krypton/1i; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ce: aload 0
      // 1cf: aload 30
      // 1d1: aload 0
      // 1d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40837 ]
      // 1d5: lload 3
      // 1d6: invokedynamic Z (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1db: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40838 ]
      // 1de: lload 3
      // 1df: invokedynamic ß (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40839 ]
      // 1e7: lload 3
      // 1e8: invokedynamic ß (Ljava/lang/Object;JJ)I bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ed: aload 0
      // 1ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40840 ]
      // 1f1: lload 3
      // 1f2: invokedynamic Z (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40841 ]
      // 1fa: lload 3
      // 1fb: invokedynamic ß (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 200: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40842 ]
      // 203: lload 3
      // 204: invokedynamic ß (Ljava/lang/Object;JJ)I bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 209: lload 15
      // 20b: bipush 5
      // 20c: anewarray 282
      // 20f: dup_x2
      // 210: dup_x2
      // 211: pop
      // 212: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 215: bipush 4
      // 216: swap
      // 217: aastore
      // 218: dup_x1
      // 219: swap
      // 21a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 21d: bipush 3
      // 21e: swap
      // 21f: aastore
      // 220: dup_x1
      // 221: swap
      // 222: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 225: bipush 2
      // 226: swap
      // 227: aastore
      // 228: dup_x1
      // 229: swap
      // 22a: bipush 1
      // 22b: swap
      // 22c: aastore
      // 22d: dup_x1
      // 22e: swap
      // 22f: bipush 0
      // 230: swap
      // 231: aastore
      // 232: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40843 ]
      // 235: lload 3
      // 236: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40844 ]
      // 23e: lload 3
      // 23f: invokedynamic Þ (JJ)Ldev/krypton/2z; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 244: lload 23
      // 246: bipush 1
      // 247: anewarray 282
      // 24a: dup_x2
      // 24b: dup_x2
      // 24c: pop
      // 24d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 250: bipush 0
      // 251: swap
      // 252: aastore
      // 253: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40845 ]
      // 256: lload 3
      // 257: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25c: lload 7
      // 25e: bipush 1
      // 25f: anewarray 282
      // 262: dup_x2
      // 263: dup_x2
      // 264: pop
      // 265: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 268: bipush 0
      // 269: swap
      // 26a: aastore
      // 26b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40846 ]
      // 26e: lload 3
      // 26f: invokedynamic é (Ljava/lang/Object;JJ)Ldev/krypton/0M; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 274: lload 9
      // 276: bipush 1
      // 277: anewarray 282
      // 27a: dup_x2
      // 27b: dup_x2
      // 27c: pop
      // 27d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 280: bipush 0
      // 281: swap
      // 282: aastore
      // 283: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40847 ]
      // 286: lload 3
      // 287: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28c: goto 2e5
      // 28f: astore 31
      // 291: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40848 ]
      // 294: lload 3
      // 295: invokedynamic Þ (JJ)Ldev/krypton/2z; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29a: lload 23
      // 29c: bipush 1
      // 29d: anewarray 282
      // 2a0: dup_x2
      // 2a1: dup_x2
      // 2a2: pop
      // 2a3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2a6: bipush 0
      // 2a7: swap
      // 2a8: aastore
      // 2a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40849 ]
      // 2ac: lload 3
      // 2ad: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b2: lload 7
      // 2b4: bipush 1
      // 2b5: anewarray 282
      // 2b8: dup_x2
      // 2b9: dup_x2
      // 2ba: pop
      // 2bb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2be: bipush 0
      // 2bf: swap
      // 2c0: aastore
      // 2c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40850 ]
      // 2c4: lload 3
      // 2c5: invokedynamic é (Ljava/lang/Object;JJ)Ldev/krypton/0M; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ca: lload 9
      // 2cc: bipush 1
      // 2cd: anewarray 282
      // 2d0: dup_x2
      // 2d1: dup_x2
      // 2d2: pop
      // 2d3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2d6: bipush 0
      // 2d7: swap
      // 2d8: aastore
      // 2d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40851 ]
      // 2dc: lload 3
      // 2dd: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e2: aload 31
      // 2e4: athrow
      // 2e5: lload 17
      // 2e7: bipush 1
      // 2e8: anewarray 282
      // 2eb: dup_x2
      // 2ec: dup_x2
      // 2ed: pop
      // 2ee: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2f1: bipush 0
      // 2f2: swap
      // 2f3: aastore
      // 2f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40852 ]
      // 2f7: lload 3
      // 2f8: invokedynamic é (Ljava/lang/Object;JJ)V bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fd: return
   }

   @3T
   public void _/* $VF was: 9*/(25 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/6n.b J
      // 03: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40853 ]
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40854 ]
      // 0d: lxor
      // 0e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40855 ]
      // 11: land
      // 12: lstore 4
      // 14: dup2
      // 15: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40856 ]
      // 18: lxor
      // 19: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40857 ]
      // 1c: land
      // 1d: lstore 6
      // 1f: pop2
      // 20: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 23: astore 8
      // 25: aload 0
      // 26: aload 8
      // 28: ifnonnull 55
      // 2b: lload 4
      // 2d: bipush 1
      // 2e: anewarray 282
      // 31: dup_x2
      // 32: dup_x2
      // 33: pop
      // 34: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 37: bipush 0
      // 38: swap
      // 39: aastore
      // 3a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40858 ]
      // 3d: lload 2
      // 3e: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: ifeq 7c
      // 46: goto 4d
      // 49: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 4c: athrow
      // 4d: aload 0
      // 4e: goto 55
      // 51: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 54: athrow
      // 55: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40859 ]
      // 58: lload 2
      // 59: invokedynamic Z (Ljava/lang/Object;JJ)Ldev/krypton/1i; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: lload 6
      // 60: aload 1
      // 61: bipush 2
      // 62: anewarray 282
      // 65: dup_x1
      // 66: swap
      // 67: bipush 1
      // 68: swap
      // 69: aastore
      // 6a: dup_x2
      // 6b: dup_x2
      // 6c: pop
      // 6d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 70: bipush 0
      // 71: swap
      // 72: aastore
      // 73: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40860 ]
      // 76: lload 2
      // 77: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: return
   }

   float _/* $VF was: 5*/(Object[] param1) {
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
      // 04: checkcast java/lang/Float
      // 07: invokevirtual java/lang/Float.floatValue ()F
      // 0a: fstore 6
      // 0c: dup
      // 0d: bipush 0
      // 0e: aaload
      // 0f: checkcast dev/krypton/4d
      // 12: astore 5
      // 14: dup
      // 15: bipush 2
      // 16: aaload
      // 17: checkcast java/lang/Float
      // 1a: invokevirtual java/lang/Float.floatValue ()F
      // 1d: fstore 4
      // 1f: dup
      // 20: bipush 3
      // 21: aaload
      // 22: checkcast java/lang/Long
      // 25: invokevirtual java/lang/Long.longValue ()J
      // 28: lstore 2
      // 29: pop
      // 2a: getstatic dev/krypton/6n.b J
      // 2d: lload 2
      // 2e: lxor
      // 2f: lstore 2
      // 30: lload 2
      // 31: dup2
      // 32: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40861 ]
      // 35: lxor
      // 36: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40862 ]
      // 39: land
      // 3a: lstore 7
      // 3c: dup2
      // 3d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40863 ]
      // 40: lxor
      // 41: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40864 ]
      // 44: land
      // 45: lstore 9
      // 47: pop2
      // 48: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 4b: astore 11
      // 4d: aload 5
      // 4f: lload 7
      // 51: bipush 1
      // 52: anewarray 282
      // 55: dup_x2
      // 56: dup_x2
      // 57: pop
      // 58: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5b: bipush 0
      // 5c: swap
      // 5d: aastore
      // 5e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40865 ]
      // 61: lload 2
      // 62: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: aload 11
      // 69: ifnonnull 99
      // 6c: ifne 7d
      // 6f: goto 76
      // 72: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 75: athrow
      // 76: fload 6
      // 78: freturn
      // 79: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 7c: athrow
      // 7d: aload 0
      // 7e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40866 ]
      // 81: lload 2
      // 82: invokedynamic Z (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40867 ]
      // 8a: lload 2
      // 8b: invokedynamic ß (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40868 ]
      // 93: lload 2
      // 94: invokedynamic ß (Ljava/lang/Object;JJ)I bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99: i2d
      // 9a: dstore 12
      // 9c: aload 5
      // 9e: fload 4
      // a0: f2d
      // a1: dload 12
      // a3: ddiv
      // a4: lload 9
      // a6: dup2_x2
      // a7: pop2
      // a8: aload 0
      // a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40869 ]
      // ac: lload 2
      // ad: invokedynamic Z (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40870 ]
      // b5: lload 2
      // b6: invokedynamic ß (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40871 ]
      // be: lload 2
      // bf: invokedynamic ß (Ljava/lang/Object;JJ)I bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c4: i2d
      // c5: bipush 3
      // c6: anewarray 282
      // c9: dup_x2
      // ca: dup_x2
      // cb: pop
      // cc: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // cf: bipush 2
      // d0: swap
      // d1: aastore
      // d2: dup_x2
      // d3: dup_x2
      // d4: pop
      // d5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // d8: bipush 1
      // d9: swap
      // da: aastore
      // db: dup_x2
      // dc: dup_x2
      // dd: pop
      // de: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // e1: bipush 0
      // e2: swap
      // e3: aastore
      // e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40872 ]
      // e7: lload 2
      // e8: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ed: dload 12
      // ef: dmul
      // f0: d2f
      // f1: freturn
   }

   float _/* $VF was: 3*/(Object[] param1) {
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
      // 04: checkcast dev/krypton/4d
      // 07: astore 5
      // 09: dup
      // 0a: bipush 2
      // 0b: aaload
      // 0c: checkcast java/lang/Float
      // 0f: invokevirtual java/lang/Float.floatValue ()F
      // 12: fstore 4
      // 14: dup
      // 15: bipush 1
      // 16: aaload
      // 17: checkcast java/lang/Float
      // 1a: invokevirtual java/lang/Float.floatValue ()F
      // 1d: fstore 6
      // 1f: dup
      // 20: bipush 3
      // 21: aaload
      // 22: checkcast java/lang/Long
      // 25: invokevirtual java/lang/Long.longValue ()J
      // 28: lstore 2
      // 29: pop
      // 2a: getstatic dev/krypton/6n.b J
      // 2d: lload 2
      // 2e: lxor
      // 2f: lstore 2
      // 30: lload 2
      // 31: dup2
      // 32: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40873 ]
      // 35: lxor
      // 36: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40874 ]
      // 39: land
      // 3a: lstore 7
      // 3c: dup2
      // 3d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40875 ]
      // 40: lxor
      // 41: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40876 ]
      // 44: land
      // 45: lstore 9
      // 47: pop2
      // 48: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 4b: astore 11
      // 4d: aload 5
      // 4f: lload 9
      // 51: bipush 1
      // 52: anewarray 282
      // 55: dup_x2
      // 56: dup_x2
      // 57: pop
      // 58: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5b: bipush 0
      // 5c: swap
      // 5d: aastore
      // 5e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40877 ]
      // 61: lload 2
      // 62: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: aload 11
      // 69: ifnonnull 99
      // 6c: ifne 7d
      // 6f: goto 76
      // 72: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 75: athrow
      // 76: fload 6
      // 78: freturn
      // 79: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 7c: athrow
      // 7d: aload 0
      // 7e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40878 ]
      // 81: lload 2
      // 82: invokedynamic Z (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40879 ]
      // 8a: lload 2
      // 8b: invokedynamic ß (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40880 ]
      // 93: lload 2
      // 94: invokedynamic ß (Ljava/lang/Object;JJ)I bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99: i2d
      // 9a: dstore 12
      // 9c: aload 5
      // 9e: fload 4
      // a0: f2d
      // a1: dload 12
      // a3: ddiv
      // a4: aload 0
      // a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40881 ]
      // a8: lload 2
      // a9: invokedynamic Z (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40882 ]
      // b1: lload 2
      // b2: invokedynamic ß (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40883 ]
      // ba: lload 2
      // bb: invokedynamic ß (Ljava/lang/Object;JJ)I bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c0: i2d
      // c1: lload 7
      // c3: dup2_x2
      // c4: pop2
      // c5: bipush 3
      // c6: anewarray 282
      // c9: dup_x2
      // ca: dup_x2
      // cb: pop
      // cc: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // cf: bipush 2
      // d0: swap
      // d1: aastore
      // d2: dup_x2
      // d3: dup_x2
      // d4: pop
      // d5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // d8: bipush 1
      // d9: swap
      // da: aastore
      // db: dup_x2
      // dc: dup_x2
      // dd: pop
      // de: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // e1: bipush 0
      // e2: swap
      // e3: aastore
      // e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40884 ]
      // e7: lload 2
      // e8: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ed: dload 12
      // ef: dmul
      // f0: d2f
      // f1: freturn
   }

   float _/* $VF was: 8*/(Object[] var1) {
      long var3 = (Long)var1[0];
      float var2 = (Float)var1[1];
      var3 = b ^ var3;
      float var5 = e<"Z">(this, (long)Constants.cl<"c",40885>(), var3);
      e<"Í">(this, e<"Z">(this, (long)Constants.cl<"c",40886>(), var3) + (var2 + (float)Constants.cf<"c",751>()), (long)Constants.cl<"c",40887>(), var3);
      return var5;
   }

   float _/* $VF was: 6*/(Object[] var1) {
      float var4 = (Float)var1[0];
      long var2 = (Long)var1[1];
      var2 = b ^ var2;
      float var5 = e<"Z">(this, (long)Constants.cl<"c",40888>(), var2);
      e<"Í">(this, e<"Z">(this, (long)Constants.cl<"c",40889>(), var2) + (var4 + (float)Constants.cf<"c",752>()), (long)Constants.cl<"c",40890>(), var2);
      return var5;
   }

   void _8/* $VF was: 18*/(Object[] var1) {
      long var2 = (Long)var1[0];
      float var4 = (Float)var1[3];
      float var5 = (Float)var1[2];
      float var8 = (Float)var1[4];
      String var7 = (String)var1[1];
      float var6 = (Float)var1[5];
      var2 = b ^ var2;
      long var9 = (var2 ^ (long)Constants.cl<"c",40891>()) & (long)Constants.cl<"c",40892>();
      double var11 = e<"ß">(
         e<"ß">(e<"Z">(this, (long)Constants.cl<"c",40893>(), var2), (long)Constants.cl<"c",40894>(), var2), (long)Constants.cl<"c",40895>(), var2
      );
      int var10001 = e<"é">((float)(var5 / var11), (long)Constants.cl<"c",40896>(), var2);
      int var10003 = e<"é">((float)(var4 / var11), (long)Constants.cl<"c",40897>(), var2);
      int var10004 = e<"é">((float)(var8 / var11), (long)Constants.cl<"c",40898>(), var2);
      Object[] var10007 = new Object[]{null, null, null, null, null, e<"é">((float)(var6 / var11), (long)Constants.cl<"c",40899>(), var2)};
      var10007[4] = var10004;
      var10007[3] = var10003;
      var10007[2] = var9;
      var10007[1] = var10001;
      var10007[0] = var7;
      e<"é">(var10007, (long)Constants.cl<"c",40900>(), var2);
   }

   void _M/* $VF was: 0M*/(Object[] var1) {
      4d var10 = (4d)var1[1];
      long var6 = (Long)var1[3];
      String var3 = (String)var1[0];
      var6 = b ^ var6;
      long var13 = (var6 ^ (long)Constants.cl<"c",40901>()) & (long)Constants.cl<"c",40902>();
      long var15 = (var6 ^ (long)Constants.cl<"c",40903>()) & (long)Constants.cl<"c",40904>();
      6C var17 = e<"ß">(this, new Object[]{var13, var3}, (long)Constants.cl<"c",40905>(), var6);
      e<"Í">(var17, (Float)var1[2], (long)Constants.cl<"c",40906>(), var6);
      e<"Í">(var17, (Float)var1[4], (long)Constants.cl<"c",40907>(), var6);
      e<"Í">(var17, (Float)var1[5], (long)Constants.cl<"c",40908>(), var6);
      e<"Í">(var17, (Float)var1[6], (long)Constants.cl<"c",40909>(), var6);
      e<"Í">(var17, (String)var1[7], (long)Constants.cl<"c",40910>(), var6);
      e<"Í">(var17, (String)var1[8], (long)Constants.cl<"c",40911>(), var6);
      e<"Í">(var17, (String)var1[9], (long)Constants.cl<"c",40912>(), var6);
      e<"Í">(var17, e<"ß">(var10, new Object[]{var15}, (long)Constants.cl<"c",40913>(), var6), (long)Constants.cl<"c",40914>(), var6);
      e<"Í">(var17, (boolean)c<"e">((int)Constants.ci<"c",4888>(), (long)Constants.cl<"c",40915>() ^ var6), (long)Constants.cl<"c",40916>(), var6);
   }

   2l _/* $VF was: 3*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      return e<"Z">(this, (long)Constants.cl<"c",40917>(), var2);
   }

   2l _/* $VF was: 5*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      return e<"Z">(this, (long)Constants.cl<"c",40918>(), var2);
   }

   2l _/* $VF was: 7*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      return e<"Z">(this, (long)Constants.cl<"c",40919>(), var2);
   }

   2l _/* $VF was: 1*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      return e<"Z">(this, (long)Constants.cl<"c",40920>(), var2);
   }

   int _/* $VF was: 2*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      long var4 = (var2 ^ (long)Constants.cl<"c",40921>()) & (long)Constants.cl<"c",40922>();
      int var10000 = e<"Z">(e<"Z">(this, (long)Constants.cl<"c",40923>(), var2), (long)Constants.cl<"c",40924>(), var2);
      int var10002 = e<"Z">(e<"Z">(this, (long)Constants.cl<"c",40925>(), var2), (long)Constants.cl<"c",40926>(), var2);
      int var10003 = e<"Z">(e<"Z">(this, (long)Constants.cl<"c",40927>(), var2), (long)Constants.cl<"c",40928>(), var2);
      Object[] var10006 = new Object[]{null, null, null, null, c<"e">((int)Constants.ci<"c",4889>(), (long)Constants.cl<"c",40929>() ^ var2)};
      var10006[3] = var10003;
      var10006[2] = var10002;
      var10006[1] = var4;
      var10006[0] = var10000;
      return e<"é">(var10006, (long)Constants.cl<"c",40930>(), var2);
   }

   double _/* $VF was: 1*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      return e<"Z">(this, (long)Constants.cl<"c",40931>(), var2);
   }

   double _/* $VF was: 2*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      return e<"Z">(this, (long)Constants.cl<"c",40932>(), var2);
   }

   public 2l _/* $VF was: 8*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      long var4 = (var2 ^ (long)Constants.cl<"c",40933>()) & (long)Constants.cl<"c",40934>();
      long var6 = (var2 ^ (long)Constants.cl<"c",40935>()) & (long)Constants.cl<"c",40936>();
      2l var10000 = e<"Z">(this, (long)Constants.cl<"c",40937>(), var2);
      Object[] var10004 = new Object[]{
         null,
         null,
         (int)(
            e<"ß">(e<"Z">(this, (long)Constants.cl<"c",40938>(), var2), new Object[]{var6}, (long)Constants.cl<"c",40939>(), var2)
               * (float)Constants.cf<"c",753>()
         )
      };
      var10004[1] = var4;
      var10004[0] = var10000;
      return e<"é">(var10004, (long)Constants.cl<"c",40940>(), var2);
   }

   public 2l _/* $VF was: 0*/(Object[] param1) {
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
      // 0c: getstatic dev/krypton/6n.b J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40941 ]
      // 17: lxor
      // 18: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40942 ]
      // 1b: land
      // 1c: lstore 4
      // 1e: dup2
      // 1f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40943 ]
      // 22: lxor
      // 23: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40944 ]
      // 26: land
      // 27: lstore 6
      // 29: dup2
      // 2a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40945 ]
      // 2d: lxor
      // 2e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40946 ]
      // 31: land
      // 32: lstore 8
      // 34: pop2
      // 35: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 38: astore 10
      // 3a: aload 0
      // 3b: aload 10
      // 3d: ifnonnull 9c
      // 40: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40947 ]
      // 43: lload 2
      // 44: invokedynamic Z (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: lload 4
      // 4b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40948 ]
      // 4e: lload 2
      // 4f: invokedynamic ß (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: ifeq 9b
      // 57: goto 5e
      // 5a: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 5d: athrow
      // 5e: bipush 2
      // 5f: lload 6
      // 61: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4890 ]
      // 64: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40949 ]
      // 67: lload 2
      // 68: lxor
      // 69: invokedynamic e (IJ)I bsm=dev/krypton/6n.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: bipush 3
      // 6f: anewarray 282
      // 72: dup_x1
      // 73: swap
      // 74: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 77: bipush 2
      // 78: swap
      // 79: aastore
      // 7a: dup_x2
      // 7b: dup_x2
      // 7c: pop
      // 7d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 80: bipush 1
      // 81: swap
      // 82: aastore
      // 83: dup_x1
      // 84: swap
      // 85: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 88: bipush 0
      // 89: swap
      // 8a: aastore
      // 8b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40950 ]
      // 8e: lload 2
      // 8f: invokedynamic é (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94: goto bd
      // 97: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 9a: athrow
      // 9b: aload 0
      // 9c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40951 ]
      // 9f: lload 2
      // a0: invokedynamic Z (Ljava/lang/Object;JJ)Ldev/krypton/4T; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a5: lload 8
      // a7: bipush 1
      // a8: anewarray 282
      // ab: dup_x2
      // ac: dup_x2
      // ad: pop
      // ae: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // b1: bipush 0
      // b2: swap
      // b3: aastore
      // b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40952 ]
      // b7: lload 2
      // b8: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bd: areturn
   }

   public static 2l _/* $VF was: 9*/(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = b ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",40953>()) & (long)Constants.cl<"c",40954>();
      long var5 = (var1 ^ (long)Constants.cl<"c",40955>()) & (long)Constants.cl<"c",40956>();
      0Z[] var7 = 7G.1();
      6n var8 = e<"é">(new Object[]{var5}, (long)Constants.cl<"c",40957>(), var1);

      try {
         if (var7 != null) {
            return e<"ß">(var8, new Object[]{var3}, (long)Constants.cl<"c",40958>(), var1);
         }

         if (var8 == null) {
            return e<"Þ">((long)Constants.cl<"c",40959>(), var1);
         }
      } catch (IllegalArgumentException var9) {
         throw a(var9);
      }

      return e<"ß">(var8, new Object[]{var3}, (long)Constants.cl<"c",40958>(), var1);
   }

   static 2l _/* $VF was: 6*/(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = b ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",40960>()) & (long)Constants.cl<"c",40961>();
      long var5 = (var1 ^ (long)Constants.cl<"c",40962>()) & (long)Constants.cl<"c",40963>();
      0Z[] var7 = 7G.1();
      6n var8 = e<"é">(new Object[]{var3}, (long)Constants.cl<"c",40964>(), var1);

      try {
         if (var7 != null) {
            return e<"ß">(var8, new Object[]{var5}, (long)Constants.cl<"c",40965>(), var1);
         }

         if (var8 == null) {
            return e<"Þ">((long)Constants.cl<"c",40966>(), var1);
         }
      } catch (IllegalArgumentException var9) {
         throw a(var9);
      }

      return e<"ß">(var8, new Object[]{var5}, (long)Constants.cl<"c",40965>(), var1);
   }

   private void _f/* $VF was: 9f*/(Object[] param1) {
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
      // 004: checkcast java/lang/Float
      // 007: invokevirtual java/lang/Float.floatValue ()F
      // 00a: fstore 2
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast java/lang/Long
      // 011: invokevirtual java/lang/Long.longValue ()J
      // 014: lstore 3
      // 015: pop
      // 016: getstatic dev/krypton/6n.b J
      // 019: lload 3
      // 01a: lxor
      // 01b: lstore 3
      // 01c: lload 3
      // 01d: dup2
      // 01e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40967 ]
      // 021: lxor
      // 022: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40968 ]
      // 025: land
      // 026: lstore 5
      // 028: dup2
      // 029: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40969 ]
      // 02c: lxor
      // 02d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40970 ]
      // 030: land
      // 031: lstore 7
      // 033: dup2
      // 034: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40971 ]
      // 037: lxor
      // 038: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40972 ]
      // 03b: land
      // 03c: lstore 9
      // 03e: dup2
      // 03f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40973 ]
      // 042: lxor
      // 043: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40974 ]
      // 046: land
      // 047: lstore 11
      // 049: dup2
      // 04a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40975 ]
      // 04d: lxor
      // 04e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40976 ]
      // 051: land
      // 052: lstore 13
      // 054: dup2
      // 055: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40977 ]
      // 058: lxor
      // 059: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40978 ]
      // 05c: land
      // 05d: lstore 15
      // 05f: dup2
      // 060: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40979 ]
      // 063: lxor
      // 064: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40980 ]
      // 067: land
      // 068: lstore 17
      // 06a: dup2
      // 06b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40981 ]
      // 06e: lxor
      // 06f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40982 ]
      // 072: land
      // 073: lstore 19
      // 075: pop2
      // 076: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 079: astore 21
      // 07b: lload 7
      // 07d: bipush 1
      // 07e: anewarray 282
      // 081: dup_x2
      // 082: dup_x2
      // 083: pop
      // 084: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 087: bipush 0
      // 088: swap
      // 089: aastore
      // 08a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40983 ]
      // 08d: lload 3
      // 08e: invokedynamic é (Ljava/lang/Object;JJ)J bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: lstore 22
      // 095: aload 21
      // 097: aload 0
      // 098: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40984 ]
      // 09b: lload 3
      // 09c: invokedynamic Z (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40985 ]
      // 0a4: lload 3
      // 0a5: invokedynamic ß (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40986 ]
      // 0ad: lload 3
      // 0ae: invokedynamic ß (Ljava/lang/Object;JJ)I bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: i2d
      // 0b4: dstore 24
      // 0b6: ifnonnull 618
      // 0b9: aload 0
      // 0ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40987 ]
      // 0bd: lload 3
      // 0be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40988 ]
      // 0c1: lcmp
      // 0c2: ifge 5f8
      // 0c5: lload 3
      // 0c6: invokedynamic Z (Ljava/lang/Object;JJ)J bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: lload 22
      // 0cd: lcmp
      // 0ce: ifeq 5f5
      // 0d1: goto 0d8
      // 0d4: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 0d7: athrow
      // 0d8: aload 0
      // 0d9: aload 21
      // 0db: ifnonnull 60d
      // 0de: goto 0e5
      // 0e1: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 0e4: athrow
      // 0e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40989 ]
      // 0e8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40990 ]
      // 0eb: lload 3
      // 0ec: lcmp
      // 0ed: ifle 5f8
      // 0f0: lload 3
      // 0f1: invokedynamic Z (Ljava/lang/Object;JJ)J bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: lconst_0
      // 0f7: lcmp
      // 0f8: iflt 5f5
      // 0fb: goto 102
      // 0fe: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 101: athrow
      // 102: aload 0
      // 103: aload 21
      // 105: ifnonnull 60d
      // 108: goto 10f
      // 10b: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 10e: athrow
      // 10f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40991 ]
      // 112: lload 3
      // 113: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40992 ]
      // 116: lcmp
      // 117: ifge 5f8
      // 11a: lload 3
      // 11b: invokedynamic Z (Ljava/lang/Object;JJ)D bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: dload 24
      // 122: dcmpl
      // 123: ifne 5f5
      // 126: goto 12d
      // 129: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 12c: athrow
      // 12d: new java/util/ArrayList
      // 130: dup
      // 131: aload 0
      // 132: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40993 ]
      // 135: lload 3
      // 136: invokedynamic Z (Ljava/lang/Object;JJ)[Ldev/krypton/6C; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: arraylength
      // 13c: invokespecial java/util/ArrayList.<init> (I)V
      // 13f: astore 26
      // 141: new java/util/ArrayList
      // 144: dup
      // 145: aload 0
      // 146: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40994 ]
      // 149: lload 3
      // 14a: invokedynamic Z (Ljava/lang/Object;JJ)[Ldev/krypton/6C; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: arraylength
      // 150: invokespecial java/util/ArrayList.<init> (I)V
      // 153: astore 27
      // 155: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 754 ]
      // 158: fstore 28
      // 15a: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 755 ]
      // 15d: fstore 29
      // 15f: aload 0
      // 160: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40995 ]
      // 163: lload 3
      // 164: invokedynamic Z (Ljava/lang/Object;JJ)[Ldev/krypton/6C; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169: astore 30
      // 16b: aload 30
      // 16d: arraylength
      // 16e: istore 31
      // 170: bipush 0
      // 171: istore 32
      // 173: iload 32
      // 175: iload 31
      // 177: if_icmpge 581
      // 17a: aload 30
      // 17c: iload 32
      // 17e: aaload
      // 17f: astore 33
      // 181: aload 21
      // 183: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40996 ]
      // 186: lload 3
      // 187: lcmp
      // 188: ifle 190
      // 18b: ifnonnull 618
      // 18e: aload 21
      // 190: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40997 ]
      // 193: lload 3
      // 194: lcmp
      // 195: ifle 57e
      // 198: ifnonnull 57c
      // 19b: goto 1a2
      // 19e: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 1a1: athrow
      // 1a2: aload 33
      // 1a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40998 ]
      // 1a7: lload 3
      // 1a8: invokedynamic Z (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ad: ifeq 579
      // 1b0: goto 1b7
      // 1b3: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 1b6: athrow
      // 1b7: aload 0
      // 1b8: aload 33
      // 1ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40999 ]
      // 1bd: lload 3
      // 1be: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c3: lload 15
      // 1c5: dup2_x1
      // 1c6: pop2
      // 1c7: bipush 2
      // 1c8: anewarray 282
      // 1cb: dup_x1
      // 1cc: swap
      // 1cd: bipush 1
      // 1ce: swap
      // 1cf: aastore
      // 1d0: dup_x2
      // 1d1: dup_x2
      // 1d2: pop
      // 1d3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1d6: bipush 0
      // 1d7: swap
      // 1d8: aastore
      // 1d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41000 ]
      // 1dc: lload 3
      // 1dd: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e2: ifne 1f3
      // 1e5: goto 1ec
      // 1e8: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 1eb: athrow
      // 1ec: goto 579
      // 1ef: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 1f2: athrow
      // 1f3: aload 33
      // 1f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41001 ]
      // 1f8: lload 3
      // 1f9: invokedynamic Z (Ljava/lang/Object;JJ)F bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fe: aload 33
      // 200: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41002 ]
      // 203: lload 3
      // 204: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 209: lload 13
      // 20b: bipush 2
      // 20c: anewarray 282
      // 20f: dup_x2
      // 210: dup_x2
      // 211: pop
      // 212: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 215: bipush 1
      // 216: swap
      // 217: aastore
      // 218: dup_x1
      // 219: swap
      // 21a: bipush 0
      // 21b: swap
      // 21c: aastore
      // 21d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41003 ]
      // 220: lload 3
      // 221: invokedynamic é (Ljava/lang/Object;JJ)F bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 226: fadd
      // 227: aload 33
      // 229: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41004 ]
      // 22c: lload 3
      // 22d: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 232: lload 13
      // 234: bipush 2
      // 235: anewarray 282
      // 238: dup_x2
      // 239: dup_x2
      // 23a: pop
      // 23b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 23e: bipush 1
      // 23f: swap
      // 240: aastore
      // 241: dup_x1
      // 242: swap
      // 243: bipush 0
      // 244: swap
      // 245: aastore
      // 246: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41005 ]
      // 249: lload 3
      // 24a: invokedynamic é (Ljava/lang/Object;JJ)F bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24f: fadd
      // 250: aload 33
      // 252: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41006 ]
      // 255: lload 3
      // 256: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25b: lload 13
      // 25d: bipush 2
      // 25e: anewarray 282
      // 261: dup_x2
      // 262: dup_x2
      // 263: pop
      // 264: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 267: bipush 1
      // 268: swap
      // 269: aastore
      // 26a: dup_x1
      // 26b: swap
      // 26c: bipush 0
      // 26d: swap
      // 26e: aastore
      // 26f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41007 ]
      // 272: lload 3
      // 273: invokedynamic é (Ljava/lang/Object;JJ)F bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 278: fadd
      // 279: fstore 34
      // 27b: aload 33
      // 27d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41008 ]
      // 280: lload 3
      // 281: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 286: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4891 ]
      // 289: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41009 ]
      // 28c: lload 3
      // 28d: lxor
      // 28e: invokedynamic g (IJ)Ljava/lang/String; bsm=dev/krypton/6n.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 293: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41010 ]
      // 296: lload 3
      // 297: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29c: aload 21
      // 29e: ifnonnull 2e3
      // 2a1: ifne 2e2
      // 2a4: goto 2ab
      // 2a7: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 2aa: athrow
      // 2ab: aload 33
      // 2ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41011 ]
      // 2b0: lload 3
      // 2b1: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b6: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4892 ]
      // 2b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41012 ]
      // 2bc: lload 3
      // 2bd: lxor
      // 2be: invokedynamic g (IJ)Ljava/lang/String; bsm=dev/krypton/6n.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41013 ]
      // 2c6: lload 3
      // 2c7: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cc: aload 21
      // 2ce: ifnonnull 2e3
      // 2d1: goto 2d8
      // 2d4: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 2d7: athrow
      // 2d8: ifeq 2e6
      // 2db: goto 2e2
      // 2de: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 2e1: athrow
      // 2e2: bipush 1
      // 2e3: goto 2e7
      // 2e6: bipush 0
      // 2e7: istore 35
      // 2e9: aload 0
      // 2ea: aload 33
      // 2ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41014 ]
      // 2ef: lload 3
      // 2f0: invokedynamic Z (Ljava/lang/Object;JJ)Ldev/krypton/4d; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f5: iload 35
      // 2f7: ifeq 303
      // 2fa: fload 28
      // 2fc: goto 305
      // 2ff: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 302: athrow
      // 303: fload 29
      // 305: fload 34
      // 307: lload 17
      // 309: bipush 4
      // 30a: anewarray 282
      // 30d: dup_x2
      // 30e: dup_x2
      // 30f: pop
      // 310: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 313: bipush 3
      // 314: swap
      // 315: aastore
      // 316: dup_x1
      // 317: swap
      // 318: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 31b: bipush 2
      // 31c: swap
      // 31d: aastore
      // 31e: dup_x1
      // 31f: swap
      // 320: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 323: bipush 1
      // 324: swap
      // 325: aastore
      // 326: dup_x1
      // 327: swap
      // 328: bipush 0
      // 329: swap
      // 32a: aastore
      // 32b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41015 ]
      // 32e: lload 3
      // 32f: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 334: fstore 36
      // 336: aload 0
      // 337: aload 33
      // 339: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41016 ]
      // 33c: lload 3
      // 33d: invokedynamic Z (Ljava/lang/Object;JJ)Ldev/krypton/4d; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 342: iload 35
      // 344: ifeq 351
      // 347: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 756 ]
      // 34a: goto 354
      // 34d: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 350: athrow
      // 351: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 757 ]
      // 354: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 758 ]
      // 357: lload 5
      // 359: bipush 4
      // 35a: anewarray 282
      // 35d: dup_x2
      // 35e: dup_x2
      // 35f: pop
      // 360: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 363: bipush 3
      // 364: swap
      // 365: aastore
      // 366: dup_x1
      // 367: swap
      // 368: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 36b: bipush 2
      // 36c: swap
      // 36d: aastore
      // 36e: dup_x1
      // 36f: swap
      // 370: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 373: bipush 1
      // 374: swap
      // 375: aastore
      // 376: dup_x1
      // 377: swap
      // 378: bipush 0
      // 379: swap
      // 37a: aastore
      // 37b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41017 ]
      // 37e: lload 3
      // 37f: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 384: fstore 37
      // 386: aload 0
      // 387: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41018 ]
      // 38a: lload 3
      // 38b: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 390: aload 33
      // 392: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41019 ]
      // 395: lload 3
      // 396: invokedynamic Z (Ljava/lang/Object;JJ)Ldev/krypton/4d; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41020 ]
      // 39e: lload 3
      // 39f: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a4: checkcast dev/krypton/4_
      // 3a7: astore 38
      // 3a9: aload 38
      // 3ab: ifnull 466
      // 3ae: aload 33
      // 3b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41021 ]
      // 3b3: lload 3
      // 3b4: invokedynamic Z (Ljava/lang/Object;JJ)Ldev/krypton/4d; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b9: lload 11
      // 3bb: bipush 1
      // 3bc: anewarray 282
      // 3bf: dup_x2
      // 3c0: dup_x2
      // 3c1: pop
      // 3c2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3c5: bipush 0
      // 3c6: swap
      // 3c7: aastore
      // 3c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41022 ]
      // 3cb: lload 3
      // 3cc: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d1: lload 3
      // 3d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41023 ]
      // 3d5: lcmp
      // 3d6: ifge 401
      // 3d9: aload 21
      // 3db: ifnonnull 401
      // 3de: goto 3e5
      // 3e1: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 3e4: athrow
      // 3e5: ifeq 466
      // 3e8: goto 3ef
      // 3eb: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 3ee: athrow
      // 3ef: aload 38
      // 3f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41024 ]
      // 3f4: lload 3
      // 3f5: invokedynamic Z (Ljava/lang/Object;JJ)I bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fa: goto 401
      // 3fd: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 400: athrow
      // 401: aload 21
      // 403: ifnonnull 43e
      // 406: fload 36
      // 408: f2d
      // 409: dload 24
      // 40b: ddiv
      // 40c: d2f
      // 40d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41025 ]
      // 410: lload 3
      // 411: invokedynamic é (FJJ)I bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 416: if_icmpne 466
      // 419: goto 420
      // 41c: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 41f: athrow
      // 420: aload 38
      // 422: aload 21
      // 424: ifnonnull 45a
      // 427: goto 42e
      // 42a: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 42d: athrow
      // 42e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41026 ]
      // 431: lload 3
      // 432: invokedynamic Z (Ljava/lang/Object;JJ)I bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 437: goto 43e
      // 43a: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 43d: athrow
      // 43e: fload 37
      // 440: f2d
      // 441: dload 24
      // 443: ddiv
      // 444: d2f
      // 445: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41027 ]
      // 448: lload 3
      // 449: invokedynamic é (FJJ)I bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44e: if_icmpne 466
      // 451: aload 38
      // 453: goto 45a
      // 456: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 459: athrow
      // 45a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41028 ]
      // 45d: lload 3
      // 45e: invokedynamic Z (Ljava/lang/Object;JJ)F bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 463: goto 469
      // 466: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 759 ]
      // 469: fstore 39
      // 46b: aload 21
      // 46d: ifnonnull 559
      // 470: fload 39
      // 472: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 760 ]
      // 475: fcmpl
      // 476: lload 3
      // 477: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41029 ]
      // 47a: lcmp
      // 47b: ifgt 4fa
      // 47e: ifne 4ae
      // 481: goto 488
      // 484: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 487: athrow
      // 488: aload 0
      // 489: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41030 ]
      // 48c: lload 3
      // 48d: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 492: aload 33
      // 494: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41031 ]
      // 497: lload 3
      // 498: invokedynamic Z (Ljava/lang/Object;JJ)Ldev/krypton/4d; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41032 ]
      // 4a0: lload 3
      // 4a1: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a6: pop
      // 4a7: goto 4ae
      // 4aa: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 4ad: athrow
      // 4ae: aload 26
      // 4b0: new dev/krypton/7n
      // 4b3: dup
      // 4b4: aload 33
      // 4b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41033 ]
      // 4b9: lload 3
      // 4ba: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4bf: aload 33
      // 4c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41034 ]
      // 4c4: lload 3
      // 4c5: invokedynamic Z (Ljava/lang/Object;JJ)F bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ca: fload 39
      // 4cc: fadd
      // 4cd: aload 33
      // 4cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41035 ]
      // 4d2: lload 3
      // 4d3: invokedynamic Z (Ljava/lang/Object;JJ)F bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d8: aload 33
      // 4da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41036 ]
      // 4dd: lload 3
      // 4de: invokedynamic Z (Ljava/lang/Object;JJ)F bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e3: aload 33
      // 4e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41037 ]
      // 4e8: lload 3
      // 4e9: invokedynamic Z (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ee: invokespecial dev/krypton/7n.<init> (Ljava/lang/String;FFFZ)V
      // 4f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41038 ]
      // 4f4: lload 3
      // 4f5: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4fa: pop
      // 4fb: aload 21
      // 4fd: lload 3
      // 4fe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41039 ]
      // 501: lcmp
      // 502: ifge 56b
      // 505: ifnonnull 569
      // 508: aload 27
      // 50a: new dev/krypton/7n
      // 50d: dup
      // 50e: aload 33
      // 510: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41040 ]
      // 513: lload 3
      // 514: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 519: fload 36
      // 51b: fload 39
      // 51d: fadd
      // 51e: fload 37
      // 520: fload 34
      // 522: aload 33
      // 524: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41041 ]
      // 527: lload 3
      // 528: invokedynamic Z (Ljava/lang/Object;JJ)Ldev/krypton/4d; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52d: lload 11
      // 52f: bipush 1
      // 530: anewarray 282
      // 533: dup_x2
      // 534: dup_x2
      // 535: pop
      // 536: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 539: bipush 0
      // 53a: swap
      // 53b: aastore
      // 53c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41042 ]
      // 53f: lload 3
      // 540: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 545: invokespecial dev/krypton/7n.<init> (Ljava/lang/String;FFFZ)V
      // 548: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41043 ]
      // 54b: lload 3
      // 54c: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 551: pop
      // 552: goto 559
      // 555: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 558: athrow
      // 559: iload 35
      // 55b: ifeq 56e
      // 55e: fload 28
      // 560: fload 34
      // 562: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 761 ]
      // 565: fadd
      // 566: fadd
      // 567: fstore 28
      // 569: aload 21
      // 56b: ifnull 579
      // 56e: fload 29
      // 570: fload 34
      // 572: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 762 ]
      // 575: fadd
      // 576: fadd
      // 577: fstore 29
      // 579: iinc 32 1
      // 57c: aload 21
      // 57e: ifnull 173
      // 581: lload 3
      // 582: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41044 ]
      // 585: lcmp
      // 586: ifge 618
      // 589: aload 0
      // 58a: aload 26
      // 58c: aload 27
      // 58e: aload 0
      // 58f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41045 ]
      // 592: lload 3
      // 593: invokedynamic Z (Ljava/lang/Object;JJ)F bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 598: fload 2
      // 599: lload 9
      // 59b: bipush 5
      // 59c: anewarray 282
      // 59f: dup_x2
      // 5a0: dup_x2
      // 5a1: pop
      // 5a2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5a5: bipush 4
      // 5a6: swap
      // 5a7: aastore
      // 5a8: dup_x1
      // 5a9: swap
      // 5aa: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 5ad: bipush 3
      // 5ae: swap
      // 5af: aastore
      // 5b0: dup_x1
      // 5b1: swap
      // 5b2: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 5b5: bipush 2
      // 5b6: swap
      // 5b7: aastore
      // 5b8: dup_x1
      // 5b9: swap
      // 5ba: bipush 1
      // 5bb: swap
      // 5bc: aastore
      // 5bd: dup_x1
      // 5be: swap
      // 5bf: bipush 0
      // 5c0: swap
      // 5c1: aastore
      // 5c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41046 ]
      // 5c5: lload 3
      // 5c6: invokedynamic é (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5cb: lload 19
      // 5cd: dup2_x1
      // 5ce: pop2
      // 5cf: dload 24
      // 5d1: bipush 3
      // 5d2: anewarray 282
      // 5d5: dup_x2
      // 5d6: dup_x2
      // 5d7: pop
      // 5d8: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5db: bipush 2
      // 5dc: swap
      // 5dd: aastore
      // 5de: dup_x1
      // 5df: swap
      // 5e0: bipush 1
      // 5e1: swap
      // 5e2: aastore
      // 5e3: dup_x2
      // 5e4: dup_x2
      // 5e5: pop
      // 5e6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5e9: bipush 0
      // 5ea: swap
      // 5eb: aastore
      // 5ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41047 ]
      // 5ef: lload 3
      // 5f0: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f5: aload 0
      // 5f6: lload 22
      // 5f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41048 ]
      // 5fb: lload 3
      // 5fc: invokedynamic Í (Ljava/lang/Object;JJJ)V bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 601: aload 0
      // 602: fload 2
      // 603: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41049 ]
      // 606: lload 3
      // 607: invokedynamic Í (Ljava/lang/Object;FJJ)V bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60c: aload 0
      // 60d: dload 24
      // 60f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41050 ]
      // 612: lload 3
      // 613: invokedynamic Í (Ljava/lang/Object;DJJ)V bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 618: return
   }

   private void _L/* $VF was: 7L*/(Object[] param1) {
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
      // 00a: lstore 5
      // 00c: dup
      // 00d: bipush 2
      // 00e: aaload
      // 00f: checkcast java/lang/Double
      // 012: invokevirtual java/lang/Double.doubleValue ()D
      // 015: dstore 2
      // 016: pop
      // 017: getstatic dev/krypton/6n.b J
      // 01a: lload 5
      // 01c: lxor
      // 01d: lstore 5
      // 01f: lload 5
      // 021: dup2
      // 022: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41051 ]
      // 025: lxor
      // 026: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41052 ]
      // 029: land
      // 02a: lstore 7
      // 02c: dup2
      // 02d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41053 ]
      // 030: lxor
      // 031: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41054 ]
      // 034: land
      // 035: lstore 9
      // 037: dup2
      // 038: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41055 ]
      // 03b: lxor
      // 03c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41056 ]
      // 03f: land
      // 040: lstore 11
      // 042: dup2
      // 043: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41057 ]
      // 046: lxor
      // 047: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41058 ]
      // 04a: land
      // 04b: lstore 13
      // 04d: dup2
      // 04e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41059 ]
      // 051: lxor
      // 052: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41060 ]
      // 055: land
      // 056: lstore 15
      // 058: dup2
      // 059: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41061 ]
      // 05c: lxor
      // 05d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41062 ]
      // 060: land
      // 061: lstore 17
      // 063: pop2
      // 064: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 067: astore 19
      // 069: aload 1
      // 06a: bipush 1
      // 06b: aaload
      // 06c: checkcast java/util/List
      // 06f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41063 ]
      // 072: lload 5
      // 074: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: astore 20
      // 07b: aload 20
      // 07d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41064 ]
      // 080: lload 5
      // 082: invokedynamic ß (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: ifeq 31a
      // 08a: aload 20
      // 08c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41065 ]
      // 08f: lload 5
      // 091: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: checkcast dev/krypton/7n
      // 099: astore 21
      // 09b: aload 21
      // 09d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41066 ]
      // 0a0: lload 5
      // 0a2: invokedynamic ß (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: ifne 0b1
      // 0aa: goto 07b
      // 0ad: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 0b0: athrow
      // 0b1: aload 0
      // 0b2: aload 21
      // 0b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41067 ]
      // 0b7: lload 5
      // 0b9: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: lload 9
      // 0c0: dup2_x1
      // 0c1: pop2
      // 0c2: bipush 2
      // 0c3: anewarray 282
      // 0c6: dup_x1
      // 0c7: swap
      // 0c8: bipush 1
      // 0c9: swap
      // 0ca: aastore
      // 0cb: dup_x2
      // 0cc: dup_x2
      // 0cd: pop
      // 0ce: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d1: bipush 0
      // 0d2: swap
      // 0d3: aastore
      // 0d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41068 ]
      // 0d7: lload 5
      // 0d9: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/6C; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: astore 22
      // 0e0: aload 21
      // 0e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41069 ]
      // 0e5: lload 5
      // 0e7: invokedynamic ß (Ljava/lang/Object;JJ)F bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: f2d
      // 0ed: dload 2
      // 0ee: ddiv
      // 0ef: d2f
      // 0f0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41070 ]
      // 0f3: lload 5
      // 0f5: invokedynamic é (FJJ)I bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: istore 23
      // 0fc: aload 21
      // 0fe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41071 ]
      // 101: lload 5
      // 103: invokedynamic ß (Ljava/lang/Object;JJ)F bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: f2d
      // 109: dload 2
      // 10a: ddiv
      // 10b: d2f
      // 10c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41072 ]
      // 10f: lload 5
      // 111: invokedynamic é (FJJ)I bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: istore 24
      // 118: aload 21
      // 11a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41073 ]
      // 11d: lload 5
      // 11f: invokedynamic ß (Ljava/lang/Object;JJ)F bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: f2d
      // 125: dload 2
      // 126: ddiv
      // 127: d2f
      // 128: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41074 ]
      // 12b: lload 5
      // 12d: invokedynamic é (FJJ)I bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: istore 25
      // 134: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2389 ]
      // 137: dload 2
      // 138: ddiv
      // 139: d2f
      // 13a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41075 ]
      // 13d: lload 5
      // 13f: invokedynamic é (FJJ)I bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: istore 26
      // 146: iload 23
      // 148: aload 19
      // 14a: ifnonnull 25c
      // 14d: aload 22
      // 14f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41076 ]
      // 152: lload 5
      // 154: invokedynamic Z (Ljava/lang/Object;JJ)Ldev/krypton/4d; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: lload 15
      // 15b: iload 25
      // 15d: aload 0
      // 15e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41077 ]
      // 161: lload 5
      // 163: invokedynamic Z (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41078 ]
      // 16b: lload 5
      // 16d: invokedynamic ß (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41079 ]
      // 175: lload 5
      // 177: invokedynamic ß (Ljava/lang/Object;JJ)I bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: bipush 3
      // 17d: anewarray 282
      // 180: dup_x1
      // 181: swap
      // 182: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 185: bipush 2
      // 186: swap
      // 187: aastore
      // 188: dup_x1
      // 189: swap
      // 18a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 18d: bipush 1
      // 18e: swap
      // 18f: aastore
      // 190: dup_x2
      // 191: dup_x2
      // 192: pop
      // 193: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 196: bipush 0
      // 197: swap
      // 198: aastore
      // 199: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41080 ]
      // 19c: lload 5
      // 19e: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a3: if_icmpne 224
      // 1a6: goto 1ad
      // 1a9: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 1ac: athrow
      // 1ad: iload 24
      // 1af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41081 ]
      // 1b2: lload 5
      // 1b4: lcmp
      // 1b5: ifle 25c
      // 1b8: aload 19
      // 1ba: ifnonnull 25c
      // 1bd: goto 1c4
      // 1c0: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 1c3: athrow
      // 1c4: aload 22
      // 1c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41082 ]
      // 1c9: lload 5
      // 1cb: invokedynamic Z (Ljava/lang/Object;JJ)Ldev/krypton/4d; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d0: lload 11
      // 1d2: iload 26
      // 1d4: aload 0
      // 1d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41083 ]
      // 1d8: lload 5
      // 1da: invokedynamic Z (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41084 ]
      // 1e2: lload 5
      // 1e4: invokedynamic ß (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41085 ]
      // 1ec: lload 5
      // 1ee: invokedynamic ß (Ljava/lang/Object;JJ)I bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f3: bipush 3
      // 1f4: anewarray 282
      // 1f7: dup_x1
      // 1f8: swap
      // 1f9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1fc: bipush 2
      // 1fd: swap
      // 1fe: aastore
      // 1ff: dup_x1
      // 200: swap
      // 201: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 204: bipush 1
      // 205: swap
      // 206: aastore
      // 207: dup_x2
      // 208: dup_x2
      // 209: pop
      // 20a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 20d: bipush 0
      // 20e: swap
      // 20f: aastore
      // 210: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41086 ]
      // 213: lload 5
      // 215: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21a: if_icmpeq 2d4
      // 21d: goto 224
      // 220: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 223: athrow
      // 224: aload 22
      // 226: aload 19
      // 228: ifnonnull 29d
      // 22b: goto 232
      // 22e: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 231: athrow
      // 232: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41087 ]
      // 235: lload 5
      // 237: invokedynamic Z (Ljava/lang/Object;JJ)Ldev/krypton/4d; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23c: lload 17
      // 23e: bipush 1
      // 23f: anewarray 282
      // 242: dup_x2
      // 243: dup_x2
      // 244: pop
      // 245: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 248: bipush 0
      // 249: swap
      // 24a: aastore
      // 24b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41088 ]
      // 24e: lload 5
      // 250: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 255: goto 25c
      // 258: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 25b: athrow
      // 25c: ifeq 294
      // 25f: aload 22
      // 261: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41089 ]
      // 264: lload 5
      // 266: invokedynamic Z (Ljava/lang/Object;JJ)Ldev/krypton/4d; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41090 ]
      // 26e: lload 5
      // 270: lcmp
      // 271: iflt 314
      // 274: lload 7
      // 276: iload 23
      // 278: iload 24
      // 27a: iload 25
      // 27c: iload 26
      // 27e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41091 ]
      // 281: lload 5
      // 283: invokedynamic ß (Ljava/lang/Object;JIIIIJJ)V bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 288: aload 19
      // 28a: ifnull 2d4
      // 28d: goto 294
      // 290: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 293: athrow
      // 294: aload 22
      // 296: goto 29d
      // 299: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 29c: athrow
      // 29d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41092 ]
      // 2a0: lload 5
      // 2a2: invokedynamic Z (Ljava/lang/Object;JJ)Ldev/krypton/4d; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a7: lload 13
      // 2a9: iload 23
      // 2ab: iload 24
      // 2ad: bipush 3
      // 2ae: anewarray 282
      // 2b1: dup_x1
      // 2b2: swap
      // 2b3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2b6: bipush 2
      // 2b7: swap
      // 2b8: aastore
      // 2b9: dup_x1
      // 2ba: swap
      // 2bb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2be: bipush 1
      // 2bf: swap
      // 2c0: aastore
      // 2c1: dup_x2
      // 2c2: dup_x2
      // 2c3: pop
      // 2c4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2c7: bipush 0
      // 2c8: swap
      // 2c9: aastore
      // 2ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41093 ]
      // 2cd: lload 5
      // 2cf: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d4: aload 0
      // 2d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41094 ]
      // 2d8: lload 5
      // 2da: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2df: aload 22
      // 2e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41095 ]
      // 2e4: lload 5
      // 2e6: invokedynamic Z (Ljava/lang/Object;JJ)Ldev/krypton/4d; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2eb: new dev/krypton/4_
      // 2ee: dup
      // 2ef: iload 23
      // 2f1: iload 24
      // 2f3: aload 21
      // 2f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41096 ]
      // 2f8: lload 5
      // 2fa: invokedynamic ß (Ljava/lang/Object;JJ)F bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ff: f2d
      // 300: iload 23
      // 302: i2d
      // 303: dload 2
      // 304: dmul
      // 305: dsub
      // 306: d2f
      // 307: invokespecial dev/krypton/4_.<init> (IIF)V
      // 30a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41097 ]
      // 30d: lload 5
      // 30f: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 314: pop
      // 315: aload 19
      // 317: ifnull 07b
      // 31a: return
   }

   private boolean _/* $VF was: 7*/(Object[] param1) {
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
      // 004: checkcast java/lang/String
      // 007: astore 4
      // 009: dup
      // 00a: bipush 0
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: pop
      // 014: getstatic dev/krypton/6n.b J
      // 017: lload 2
      // 018: lxor
      // 019: lstore 2
      // 01a: lload 2
      // 01b: dup2
      // 01c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41098 ]
      // 01f: lxor
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41099 ]
      // 023: land
      // 024: lstore 5
      // 026: pop2
      // 027: aload 4
      // 029: astore 8
      // 02b: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 02e: bipush -1
      // 02f: istore 9
      // 031: astore 7
      // 033: aload 8
      // 035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41100 ]
      // 038: lload 2
      // 039: invokedynamic ß (Ljava/lang/Object;JJ)I bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: aload 7
      // 040: ifnonnull 1f1
      // 043: lookupswitch 428 6 65989 371 83287 309 2283726 123 2487698 247 1790543940 61 2024083518 185
      // 07c: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 07f: athrow
      // 080: aload 8
      // 082: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4893 ]
      // 085: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41101 ]
      // 088: lload 2
      // 089: lxor
      // 08a: invokedynamic g (IJ)Ljava/lang/String; bsm=dev/krypton/6n.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41102 ]
      // 092: lload 2
      // 093: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: aload 7
      // 09a: ifnonnull 1f1
      // 09d: goto 0a4
      // 0a0: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 0a3: athrow
      // 0a4: ifeq 1ef
      // 0a7: goto 0ae
      // 0aa: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 0ad: athrow
      // 0ae: bipush 0
      // 0af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41103 ]
      // 0b2: lload 2
      // 0b3: lcmp
      // 0b4: ifle 0d6
      // 0b7: istore 9
      // 0b9: aload 7
      // 0bb: ifnull 1ef
      // 0be: aload 8
      // 0c0: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4894 ]
      // 0c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41104 ]
      // 0c6: lload 2
      // 0c7: lxor
      // 0c8: invokedynamic g (IJ)Ljava/lang/String; bsm=dev/krypton/6n.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41105 ]
      // 0d0: lload 2
      // 0d1: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: aload 7
      // 0d8: ifnonnull 1f1
      // 0db: goto 0e2
      // 0de: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 0e1: athrow
      // 0e2: ifeq 1ef
      // 0e5: goto 0ec
      // 0e8: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 0eb: athrow
      // 0ec: bipush 1
      // 0ed: lload 2
      // 0ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41106 ]
      // 0f1: lcmp
      // 0f2: ifgt 114
      // 0f5: istore 9
      // 0f7: aload 7
      // 0f9: ifnull 1ef
      // 0fc: aload 8
      // 0fe: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4895 ]
      // 101: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41107 ]
      // 104: lload 2
      // 105: lxor
      // 106: invokedynamic g (IJ)Ljava/lang/String; bsm=dev/krypton/6n.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41108 ]
      // 10e: lload 2
      // 10f: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: aload 7
      // 116: ifnonnull 1f1
      // 119: goto 120
      // 11c: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 11f: athrow
      // 120: ifeq 1ef
      // 123: goto 12a
      // 126: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 129: athrow
      // 12a: bipush 2
      // 12b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41109 ]
      // 12e: lload 2
      // 12f: lcmp
      // 130: ifle 152
      // 133: istore 9
      // 135: aload 7
      // 137: ifnull 1ef
      // 13a: aload 8
      // 13c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4896 ]
      // 13f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41110 ]
      // 142: lload 2
      // 143: lxor
      // 144: invokedynamic g (IJ)Ljava/lang/String; bsm=dev/krypton/6n.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41111 ]
      // 14c: lload 2
      // 14d: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: aload 7
      // 154: ifnonnull 1f1
      // 157: goto 15e
      // 15a: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 15d: athrow
      // 15e: ifeq 1ef
      // 161: goto 168
      // 164: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 167: athrow
      // 168: bipush 3
      // 169: lload 2
      // 16a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41112 ]
      // 16d: lcmp
      // 16e: ifgt 190
      // 171: istore 9
      // 173: aload 7
      // 175: ifnull 1ef
      // 178: aload 8
      // 17a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4897 ]
      // 17d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41113 ]
      // 180: lload 2
      // 181: lxor
      // 182: invokedynamic g (IJ)Ljava/lang/String; bsm=dev/krypton/6n.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41114 ]
      // 18a: lload 2
      // 18b: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 190: aload 7
      // 192: ifnonnull 1f1
      // 195: goto 19c
      // 198: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 19b: athrow
      // 19c: ifeq 1ef
      // 19f: goto 1a6
      // 1a2: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 1a5: athrow
      // 1a6: bipush 4
      // 1a7: lload 2
      // 1a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41115 ]
      // 1ab: lcmp
      // 1ac: ifge 1ce
      // 1af: istore 9
      // 1b1: aload 7
      // 1b3: ifnull 1ef
      // 1b6: aload 8
      // 1b8: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4898 ]
      // 1bb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41116 ]
      // 1be: lload 2
      // 1bf: lxor
      // 1c0: invokedynamic g (IJ)Ljava/lang/String; bsm=dev/krypton/6n.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41117 ]
      // 1c8: lload 2
      // 1c9: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ce: lload 2
      // 1cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41118 ]
      // 1d2: lcmp
      // 1d3: ifge 1f1
      // 1d6: aload 7
      // 1d8: ifnonnull 1f1
      // 1db: goto 1e2
      // 1de: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 1e1: athrow
      // 1e2: ifeq 1ef
      // 1e5: goto 1ec
      // 1e8: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 1eb: athrow
      // 1ec: bipush 5
      // 1ed: istore 9
      // 1ef: iload 9
      // 1f1: aload 7
      // 1f3: ifnonnull 23c
      // 1f6: tableswitch 395 0 5 42 73 246 323 347 371
      // 21c: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 21f: athrow
      // 220: aload 0
      // 221: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41119 ]
      // 224: lload 2
      // 225: invokedynamic Z (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22a: lload 5
      // 22c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41120 ]
      // 22f: lload 2
      // 230: invokedynamic ß (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 235: goto 23c
      // 238: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 23b: athrow
      // 23c: goto 382
      // 23f: aload 0
      // 240: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41121 ]
      // 243: lload 2
      // 244: invokedynamic Z (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 249: lload 5
      // 24b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41122 ]
      // 24e: lload 2
      // 24f: invokedynamic ß (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 254: aload 7
      // 256: ifnonnull 2e9
      // 259: ifeq 2e8
      // 25c: goto 263
      // 25f: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 262: athrow
      // 263: aload 0
      // 264: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41123 ]
      // 267: lload 2
      // 268: invokedynamic Z (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26d: lload 5
      // 26f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41124 ]
      // 272: lload 2
      // 273: invokedynamic ß (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 278: aload 7
      // 27a: ifnonnull 2e5
      // 27d: goto 284
      // 280: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 283: athrow
      // 284: ifne 2e4
      // 287: goto 28e
      // 28a: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 28d: athrow
      // 28e: aload 0
      // 28f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41125 ]
      // 292: lload 2
      // 293: invokedynamic Z (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 298: lload 5
      // 29a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41126 ]
      // 29d: lload 2
      // 29e: invokedynamic ß (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a3: aload 7
      // 2a5: ifnonnull 2e5
      // 2a8: goto 2af
      // 2ab: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 2ae: athrow
      // 2af: ifne 2e4
      // 2b2: goto 2b9
      // 2b5: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 2b8: athrow
      // 2b9: aload 0
      // 2ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41127 ]
      // 2bd: lload 2
      // 2be: invokedynamic Z (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c3: lload 5
      // 2c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41128 ]
      // 2c8: lload 2
      // 2c9: invokedynamic ß (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ce: aload 7
      // 2d0: ifnonnull 2e9
      // 2d3: goto 2da
      // 2d6: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 2d9: athrow
      // 2da: ifeq 2e8
      // 2dd: goto 2e4
      // 2e0: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 2e3: athrow
      // 2e4: bipush 1
      // 2e5: goto 382
      // 2e8: bipush 0
      // 2e9: goto 382
      // 2ec: aload 0
      // 2ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41129 ]
      // 2f0: lload 2
      // 2f1: invokedynamic Z (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f6: lload 5
      // 2f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41130 ]
      // 2fb: lload 2
      // 2fc: invokedynamic ß (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 301: aload 7
      // 303: ifnonnull 336
      // 306: ifeq 335
      // 309: goto 310
      // 30c: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 30f: athrow
      // 310: aload 0
      // 311: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41131 ]
      // 314: lload 2
      // 315: invokedynamic Z (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41132 ]
      // 31d: lload 2
      // 31e: invokedynamic Z (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 323: ifnull 335
      // 326: goto 32d
      // 329: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 32c: athrow
      // 32d: bipush 1
      // 32e: goto 382
      // 331: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 334: athrow
      // 335: bipush 0
      // 336: goto 382
      // 339: aload 0
      // 33a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41133 ]
      // 33d: lload 2
      // 33e: invokedynamic Z (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 343: lload 5
      // 345: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41134 ]
      // 348: lload 2
      // 349: invokedynamic ß (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34e: goto 382
      // 351: aload 0
      // 352: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41135 ]
      // 355: lload 2
      // 356: invokedynamic Z (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35b: lload 5
      // 35d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41136 ]
      // 360: lload 2
      // 361: invokedynamic ß (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 366: goto 382
      // 369: aload 0
      // 36a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41137 ]
      // 36d: lload 2
      // 36e: invokedynamic Z (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 373: lload 5
      // 375: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41138 ]
      // 378: lload 2
      // 379: invokedynamic ß (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37e: goto 382
      // 381: bipush 0
      // 382: ireturn
   }

   private 6C _/* $VF was: 7*/(Object[] param1) {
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
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast java/lang/String
      // 011: astore 2
      // 012: pop
      // 013: getstatic dev/krypton/6n.b J
      // 016: lload 3
      // 017: lxor
      // 018: lstore 3
      // 019: aload 2
      // 01a: astore 6
      // 01c: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 01f: bipush -1
      // 020: istore 7
      // 022: astore 5
      // 024: aload 6
      // 026: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41139 ]
      // 029: lload 3
      // 02a: invokedynamic ß (Ljava/lang/Object;JJ)I bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: aload 5
      // 031: ifnonnull 1e5
      // 034: lookupswitch 431 6 65989 374 83287 312 2283726 126 2487698 250 1790543940 64 2024083518 188
      // 070: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 073: athrow
      // 074: aload 6
      // 076: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4899 ]
      // 079: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41140 ]
      // 07c: lload 3
      // 07d: lxor
      // 07e: invokedynamic g (IJ)Ljava/lang/String; bsm=dev/krypton/6n.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41141 ]
      // 086: lload 3
      // 087: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: aload 5
      // 08e: ifnonnull 1e5
      // 091: goto 098
      // 094: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 097: athrow
      // 098: ifeq 1e3
      // 09b: goto 0a2
      // 09e: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 0a1: athrow
      // 0a2: bipush 0
      // 0a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41142 ]
      // 0a6: lload 3
      // 0a7: lcmp
      // 0a8: ifle 0ca
      // 0ab: istore 7
      // 0ad: aload 5
      // 0af: ifnull 1e3
      // 0b2: aload 6
      // 0b4: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4900 ]
      // 0b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41143 ]
      // 0ba: lload 3
      // 0bb: lxor
      // 0bc: invokedynamic g (IJ)Ljava/lang/String; bsm=dev/krypton/6n.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41144 ]
      // 0c4: lload 3
      // 0c5: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: aload 5
      // 0cc: ifnonnull 1e5
      // 0cf: goto 0d6
      // 0d2: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 0d5: athrow
      // 0d6: ifeq 1e3
      // 0d9: goto 0e0
      // 0dc: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 0df: athrow
      // 0e0: bipush 1
      // 0e1: lload 3
      // 0e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41145 ]
      // 0e5: lcmp
      // 0e6: ifge 108
      // 0e9: istore 7
      // 0eb: aload 5
      // 0ed: ifnull 1e3
      // 0f0: aload 6
      // 0f2: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4901 ]
      // 0f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41146 ]
      // 0f8: lload 3
      // 0f9: lxor
      // 0fa: invokedynamic g (IJ)Ljava/lang/String; bsm=dev/krypton/6n.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41147 ]
      // 102: lload 3
      // 103: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: aload 5
      // 10a: ifnonnull 1e5
      // 10d: goto 114
      // 110: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 113: athrow
      // 114: ifeq 1e3
      // 117: goto 11e
      // 11a: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 11d: athrow
      // 11e: bipush 2
      // 11f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41148 ]
      // 122: lload 3
      // 123: lcmp
      // 124: iflt 146
      // 127: istore 7
      // 129: aload 5
      // 12b: ifnull 1e3
      // 12e: aload 6
      // 130: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4902 ]
      // 133: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41149 ]
      // 136: lload 3
      // 137: lxor
      // 138: invokedynamic g (IJ)Ljava/lang/String; bsm=dev/krypton/6n.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41150 ]
      // 140: lload 3
      // 141: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: aload 5
      // 148: ifnonnull 1e5
      // 14b: goto 152
      // 14e: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 151: athrow
      // 152: ifeq 1e3
      // 155: goto 15c
      // 158: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 15b: athrow
      // 15c: bipush 3
      // 15d: lload 3
      // 15e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41151 ]
      // 161: lcmp
      // 162: ifge 184
      // 165: istore 7
      // 167: aload 5
      // 169: ifnull 1e3
      // 16c: aload 6
      // 16e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4903 ]
      // 171: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41152 ]
      // 174: lload 3
      // 175: lxor
      // 176: invokedynamic g (IJ)Ljava/lang/String; bsm=dev/krypton/6n.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41153 ]
      // 17e: lload 3
      // 17f: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: aload 5
      // 186: ifnonnull 1e5
      // 189: goto 190
      // 18c: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 18f: athrow
      // 190: ifeq 1e3
      // 193: goto 19a
      // 196: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 199: athrow
      // 19a: bipush 4
      // 19b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41154 ]
      // 19e: lload 3
      // 19f: lcmp
      // 1a0: iflt 1c2
      // 1a3: istore 7
      // 1a5: aload 5
      // 1a7: ifnull 1e3
      // 1aa: aload 6
      // 1ac: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4904 ]
      // 1af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41155 ]
      // 1b2: lload 3
      // 1b3: lxor
      // 1b4: invokedynamic g (IJ)Ljava/lang/String; bsm=dev/krypton/6n.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41156 ]
      // 1bc: lload 3
      // 1bd: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c2: lload 3
      // 1c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41157 ]
      // 1c6: lcmp
      // 1c7: ifge 1e5
      // 1ca: aload 5
      // 1cc: ifnonnull 1e5
      // 1cf: goto 1d6
      // 1d2: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 1d5: athrow
      // 1d6: ifeq 1e3
      // 1d9: goto 1e0
      // 1dc: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 1df: athrow
      // 1e0: bipush 5
      // 1e1: istore 7
      // 1e3: iload 7
      // 1e5: tableswitch 133 0 5 39 58 73 88 103 118
      // 20c: aload 0
      // 20d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41158 ]
      // 210: lload 3
      // 211: invokedynamic Z (Ljava/lang/Object;JJ)[Ldev/krypton/6C; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 216: bipush 0
      // 217: aaload
      // 218: goto 2a2
      // 21b: invokestatic dev/krypton/6n.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 21e: athrow
      // 21f: aload 0
      // 220: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41159 ]
      // 223: lload 3
      // 224: invokedynamic Z (Ljava/lang/Object;JJ)[Ldev/krypton/6C; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 229: bipush 1
      // 22a: aaload
      // 22b: goto 2a2
      // 22e: aload 0
      // 22f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41160 ]
      // 232: lload 3
      // 233: invokedynamic Z (Ljava/lang/Object;JJ)[Ldev/krypton/6C; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 238: bipush 2
      // 239: aaload
      // 23a: goto 2a2
      // 23d: aload 0
      // 23e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41161 ]
      // 241: lload 3
      // 242: invokedynamic Z (Ljava/lang/Object;JJ)[Ldev/krypton/6C; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 247: bipush 3
      // 248: aaload
      // 249: goto 2a2
      // 24c: aload 0
      // 24d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41162 ]
      // 250: lload 3
      // 251: invokedynamic Z (Ljava/lang/Object;JJ)[Ldev/krypton/6C; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 256: bipush 4
      // 257: aaload
      // 258: goto 2a2
      // 25b: aload 0
      // 25c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41163 ]
      // 25f: lload 3
      // 260: invokedynamic Z (Ljava/lang/Object;JJ)[Ldev/krypton/6C; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 265: bipush 5
      // 266: aaload
      // 267: goto 2a2
      // 26a: new java/lang/IllegalArgumentException
      // 26d: dup
      // 26e: new java/lang/StringBuilder
      // 271: dup
      // 272: invokespecial java/lang/StringBuilder.<init> ()V
      // 275: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4905 ]
      // 278: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41164 ]
      // 27b: lload 3
      // 27c: lxor
      // 27d: invokedynamic g (IJ)Ljava/lang/String; bsm=dev/krypton/6n.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 282: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41165 ]
      // 285: lload 3
      // 286: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28b: aload 2
      // 28c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41166 ]
      // 28f: lload 3
      // 290: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 295: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41167 ]
      // 298: lload 3
      // 299: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6n.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29e: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 2a1: athrow
      // 2a2: areturn
   }

   private static float _/* $VF was: 0*/(Object[] var0) {
      String var1 = (String)var0[0];
      long var2 = (Long)var0[1];
      var2 = b ^ var2;
      long var4 = (var2 ^ (long)Constants.cl<"c",41168>()) & (long)Constants.cl<"c",41169>();
      long var6 = (var2 ^ (long)Constants.cl<"c",41170>()) & (long)Constants.cl<"c",41171>();

      try {
         if (var1 == null) {
            return (float)Constants.cf<"c",763>();
         }
      } catch (IllegalArgumentException var8) {
         throw a(var8);
      }

      return (int)e<"ß">(e<"é">(new Object[]{var4}, (long)Constants.cl<"c",41172>(), var2), new Object[]{var6, var1}, (long)Constants.cl<"c",41173>(), var2);
   }

   public static void _/* $VF was: 9*/(CallbackInfo var0) {
      long var1 = b ^ (long)Constants.cl<"c",41174>();
      long var3 = (var1 ^ (long)Constants.cl<"c",41175>()) & (long)Constants.cl<"c",41176>();
      long var5 = (var1 ^ (long)Constants.cl<"c",41177>()) & (long)Constants.cl<"c",41178>();
      0Z[] var7 = 7G.1();
      6n var8 = e<"é">(new Object[]{var5}, (long)Constants.cl<"c",41179>(), var1);

      6n var10000;
      label26: {
         try {
            var10000 = var8;
            if (var7 != null) {
               break label26;
            }

            if (var8 == null) {
               return;
            }
         } catch (IllegalArgumentException var10) {
            throw a(var10);
         }

         var10000 = var8;
      }

      try {
         if (e<"ß">(var10000, new Object[]{var3}, (long)Constants.cl<"c",41180>(), var1)) {
            e<"ß">(var0, (long)Constants.cl<"c",41181>(), var1);
         }
      } catch (IllegalArgumentException var9) {
         throw a(var9);
      }
   }

   private void _/* $VF was: 2*/(long var1) {
      var1 = b ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",41182>()) & (long)Constants.cl<"c",41183>();
      4j var10000 = e<"Z">(this, (long)Constants.cl<"c",41184>(), var1);
      Object[] var10004 = new Object[]{null, false};
      var10004[0] = var3;
      e<"ß">(var10000, var10004, (long)Constants.cl<"c",41185>(), var1);
   }

   static {
      a.b804821ee8d998c32.a.init(6n.class, 121);
      long var25 = b ^ 95730490029675L;
      long var10001 = (var25 ^ -8968871029997336232L) & 6635604294840040318L;
      int var27 = (int)(((var25 ^ -8968871029997336232L) & 6635604294840040318L) >>> 48);
      int var28 = (int)(((var25 ^ -8968871029997336232L) & 6635604294840040318L) << 16 >>> 48);
      int var29 = (int)(var10001 << 32 >>> 32);
      long var30 = (var25 ^ 1225363224614325488L) & 3194805787527462267L;
      long var32 = (var25 ^ 5840429811034347886L) & -8182344085697331715L;
      b();
      Cipher var16;
      Cipher var10000 = var16 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var25 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var17 = 1; var17 < 8; var17++) {
         var10003[var17] = (byte)(var25 << var17 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var23 = new String[23];
      int var21 = 0;
      String var20 = "\u0093J\u0011©\u001e»TÃ\u0000®\\*\tóu®\u0010A¥f\u0098\u0096\u001a\u0084\u0006¢/ü{¦Ði¡\u0010\u0094QûÐ¬\u0086\u009f9\u001f\"V*y~©\u009f\u0010~×ª¤»\u0012\u001a\u001d\u0012¤×\u0019Ü¯ÿ.\u0018ù\u009e\u0003Y²Ø©¤9YO\u001aj«|\u0003/Z\u0082\u0017#\u00ad©\u009d(M\u0094ÐsÂ±¨Ä\u000fß\u001a\u0082»\u001c4a@Ác!ãF\"³ã\f9\u0000m\u008aËí±øÝõý{ÓÍ\u0010øþûg4Þ\u0082¡ÜÌþ6\u0085\n\u0095¹\u0010¥D]B»\u0005ü_nÅ]×1Lþ\u008a\u00105Ý\u0091ª\u0004!\t\u00ad(á\u009aG\u0012#ÝL\u0010ªòÜ·\u008cF\u008d4\u0093.Ânß\u0015Ï\u0014\u0010[bmÅ\u0083>=¹®i>Ì°¡Væ VXM¿\tcv9ëÞµè\u009aõ¸>\rç@F«í¾®ÛQ¤ð£¢\u0010í\u0010$\u0080\u008a\u0096\u008bVSæ(\u00adõ¤¦}l\u0096\u0010µî6öö\u0018¬,`û>)\u0096ÀQf\u0018î%Ì\u0010PÎ\u0091z\u008d>Ø$ÇNª\u0083\u009c¬B\u009b\u0085\u0092äe\u0010û'Ç´Ø)ë69\u0000\u001ca[Cpú\u0010×\u0085ï`¢¦©4Ç\u009e,ÛfåZU\u0010\u0084<\\±\u0096¸\u001b43^ÅKÍ\u001d*æ\u0010ÿ¦,\\ ¡\u0084sòps«F®½Ò .úe\u009c¬T¬\u0094ÅÚVîý\u0087öæÒ'+\t\u0098¬-ËD\u0016\u0018k\u008fØr`\u0010ç;\u0096Ú\u0019¨\u0004\u0091\u008a H\u0096î©\u0091|";
      int var22 = "\u0093J\u0011©\u001e»TÃ\u0000®\\*\tóu®\u0010A¥f\u0098\u0096\u001a\u0084\u0006¢/ü{¦Ði¡\u0010\u0094QûÐ¬\u0086\u009f9\u001f\"V*y~©\u009f\u0010~×ª¤»\u0012\u001a\u001d\u0012¤×\u0019Ü¯ÿ.\u0018ù\u009e\u0003Y²Ø©¤9YO\u001aj«|\u0003/Z\u0082\u0017#\u00ad©\u009d(M\u0094ÐsÂ±¨Ä\u000fß\u001a\u0082»\u001c4a@Ác!ãF\"³ã\f9\u0000m\u008aËí±øÝõý{ÓÍ\u0010øþûg4Þ\u0082¡ÜÌþ6\u0085\n\u0095¹\u0010¥D]B»\u0005ü_nÅ]×1Lþ\u008a\u00105Ý\u0091ª\u0004!\t\u00ad(á\u009aG\u0012#ÝL\u0010ªòÜ·\u008cF\u008d4\u0093.Ânß\u0015Ï\u0014\u0010[bmÅ\u0083>=¹®i>Ì°¡Væ VXM¿\tcv9ëÞµè\u009aõ¸>\rç@F«í¾®ÛQ¤ð£¢\u0010í\u0010$\u0080\u008a\u0096\u008bVSæ(\u00adõ¤¦}l\u0096\u0010µî6öö\u0018¬,`û>)\u0096ÀQf\u0018î%Ì\u0010PÎ\u0091z\u008d>Ø$ÇNª\u0083\u009c¬B\u009b\u0085\u0092äe\u0010û'Ç´Ø)ë69\u0000\u001ca[Cpú\u0010×\u0085ï`¢¦©4Ç\u009e,ÛfåZU\u0010\u0084<\\±\u0096¸\u001b43^ÅKÍ\u001d*æ\u0010ÿ¦,\\ ¡\u0084sòps«F®½Ò .úe\u009c¬T¬\u0094ÅÚVîý\u0087öæÒ'+\t\u0098¬-ËD\u0016\u0018k\u008fØr`\u0010ç;\u0096Ú\u0019¨\u0004\u0091\u008a H\u0096î©\u0091|"
         .length();
      char var19 = 16;
      int var36 = -1;

      label64:
      while (true) {
         String var37 = var20.substring(++var36, var36 + var19);
         byte var43 = -1;

         while (true) {
            byte[] var24 = var16.doFinal(var37.getBytes("ISO-8859-1"));
            String var52 = a(var24).intern();
            switch (var43) {
               case 0:
                  var23[var21++] = var52;
                  if ((var36 += var19) >= var22) {
                     c = var23;
                     d = new String[23];
                     k = new HashMap(13);
                     Cipher var5;
                     var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var25 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var6 = 1; var6 < 8; var6++) {
                        var10003[var6] = (byte)(var25 << var6 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var11 = new long[81];
                     int var8 = 0;
                     String var9 = "¸Ò`\u0017·!Â×\u0088Ú\u00ad\t\u0000Z´\r\u000b\u001d¿ÍÇ4J×îµ@°ãGÀ±Q!P\nÎMÒ\u0082\u000f¸`\u001fzªÎÿsÙ8¬M²\u008d\u00ade\u008a\u0095}ë\u008dÃ$`å\u008cúX[æP½N»*2þîI*³ßû\u0011\u007fÇe· MS4\u0099Þ[åÂ}\t;ªqM³Nû([?\u0085þ-\u009ftZ]A@©§\u008a23\u000e\u0013ÿt3\u00070ÈÍ\u0010ÛR·ÆÏð\u000ep.`+1\u0083Vzæ\u001a\u009e*\tßåhzy\u001b³\u0085P\u00196\u0007ö\u0090UÖlÓòù\u0093\u0000¼\u008c<B~údð\u0091\u0080È¯zrÖäÎòf\u0003µ.\u001eØK\u008f!&þì²®XË(óGyÁX¸K\u00886\u001f\u0007_¯y\u0093¡\u009dõ\u0006xtàºé\u0019S\u0090æÈV¿ê¾,ÝÍ\u0083üéDæ5\u0096@'\u001f®n!®§\u0012\u0016Ã\u009d\u0089z5ZØtf\u0014ÿ(\u001c\u001bÈ\u0019\u009dì¬]Hd9{P¿wÆª\u001854\u0086\u009e\u00859Ö,ïcK¥*Ó¡¬`S%±b\u0007\u008fl¹O9\u0082j\u007f\u0082òÇìJ¹õ\u0098$\u008a\t\u008cÝÛUñ&\u0001\u000bj\fÔ\u0099Óê\u0019$þ*¥ÏX\u0003\u001f{?. \u0089\t-À\u0018)pºÎô¦Ñ>OEÇ\u0097åè6õ\u0089GYµQ~-ÿè\u0012æLxÓ¸âöàä§\u0012'P\u0014\né\u0097¥ì\u009aÁ\u000e\u0082\u0091\u0096a!-`,DVAª¬Ü#7êäN \u0090)Ówëªø\u0014&¼.\u0093nÇ\u00adä(3²¿\u001b_²\u0007@iË]\u008b¨òÙbï\u009cD\f£Õ²ð\u0098Ù;ðv\u0090\u0006á!®Æ0F°Åá²ìSd\u009c«~öbõEò`#é\u0018V\u0016Ó\u0004A´KÁ\u0099;àÆÈÉ}:\u00ad¯¯\rùr³-\u0004$tõ#b©o>ò\u0002\u0019/\u009f\u0013«¶á\u0002\u0091\u0082=\r}Ø3º\u0006ù\u00032üdÎ°ô\u0097£Dþ;ü \u0007\u001b¯W7\bV\u0098RÚ&Æ£÷\u0088ôùx\u0011´\u0091E³Ã\u0003\u0092ÞõÎ \u0015`\\ds%uãÝü\u0091:'ÿÞ=\u0096\u007f{\u0095Ûdá\u009c\u008f¦ ";
                     int var10 = "¸Ò`\u0017·!Â×\u0088Ú\u00ad\t\u0000Z´\r\u000b\u001d¿ÍÇ4J×îµ@°ãGÀ±Q!P\nÎMÒ\u0082\u000f¸`\u001fzªÎÿsÙ8¬M²\u008d\u00ade\u008a\u0095}ë\u008dÃ$`å\u008cúX[æP½N»*2þîI*³ßû\u0011\u007fÇe· MS4\u0099Þ[åÂ}\t;ªqM³Nû([?\u0085þ-\u009ftZ]A@©§\u008a23\u000e\u0013ÿt3\u00070ÈÍ\u0010ÛR·ÆÏð\u000ep.`+1\u0083Vzæ\u001a\u009e*\tßåhzy\u001b³\u0085P\u00196\u0007ö\u0090UÖlÓòù\u0093\u0000¼\u008c<B~údð\u0091\u0080È¯zrÖäÎòf\u0003µ.\u001eØK\u008f!&þì²®XË(óGyÁX¸K\u00886\u001f\u0007_¯y\u0093¡\u009dõ\u0006xtàºé\u0019S\u0090æÈV¿ê¾,ÝÍ\u0083üéDæ5\u0096@'\u001f®n!®§\u0012\u0016Ã\u009d\u0089z5ZØtf\u0014ÿ(\u001c\u001bÈ\u0019\u009dì¬]Hd9{P¿wÆª\u001854\u0086\u009e\u00859Ö,ïcK¥*Ó¡¬`S%±b\u0007\u008fl¹O9\u0082j\u007f\u0082òÇìJ¹õ\u0098$\u008a\t\u008cÝÛUñ&\u0001\u000bj\fÔ\u0099Óê\u0019$þ*¥ÏX\u0003\u001f{?. \u0089\t-À\u0018)pºÎô¦Ñ>OEÇ\u0097åè6õ\u0089GYµQ~-ÿè\u0012æLxÓ¸âöàä§\u0012'P\u0014\né\u0097¥ì\u009aÁ\u000e\u0082\u0091\u0096a!-`,DVAª¬Ü#7êäN \u0090)Ówëªø\u0014&¼.\u0093nÇ\u00adä(3²¿\u001b_²\u0007@iË]\u008b¨òÙbï\u009cD\f£Õ²ð\u0098Ù;ðv\u0090\u0006á!®Æ0F°Åá²ìSd\u009c«~öbõEò`#é\u0018V\u0016Ó\u0004A´KÁ\u0099;àÆÈÉ}:\u00ad¯¯\rùr³-\u0004$tõ#b©o>ò\u0002\u0019/\u009f\u0013«¶á\u0002\u0091\u0082=\r}Ø3º\u0006ù\u00032üdÎ°ô\u0097£Dþ;ü \u0007\u001b¯W7\bV\u0098RÚ&Æ£÷\u0088ôùx\u0011´\u0091E³Ã\u0003\u0092ÞõÎ \u0015`\\ds%uãÝü\u0091:'ÿÞ=\u0096\u007f{\u0095Ûdá\u009c\u008f¦ "
                        .length();
                     byte var7 = 0;

                     label46:
                     while (true) {
                        byte var47 = var7;
                        var7 += 8;
                        byte[] var12 = var9.substring(var47, var7).getBytes("ISO-8859-1");
                        long[] var40 = var11;
                        int var48 = var8++;
                        long var56 = (var12[0] & 255L) << 56
                           | (var12[1] & 255L) << 48
                           | (var12[2] & 255L) << 40
                           | (var12[3] & 255L) << 32
                           | (var12[4] & 255L) << 24
                           | (var12[5] & 255L) << 16
                           | (var12[6] & 255L) << 8
                           | var12[7] & 255L;
                        byte var61 = -1;

                        while (true) {
                           long var13 = var56;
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
                           long var64 = (var15[0] & 255L) << 56
                              | (var15[1] & 255L) << 48
                              | (var15[2] & 255L) << 40
                              | (var15[3] & 255L) << 32
                              | (var15[4] & 255L) << 24
                              | (var15[5] & 255L) << 16
                              | (var15[6] & 255L) << 8
                              | var15[7] & 255L;
                           switch (var61) {
                              case 0:
                                 var40[var48] = var64;
                                 if (var7 >= var10) {
                                    i = var11;
                                    j = new Integer[81];
                                    3_ = c<"e">(29016, var25 ^ 6702913700394306389L);
                                    Cipher var0;
                                    var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                                    var10002 = SecretKeyFactory.getInstance("DES");
                                    var10003 = new byte[]{(byte)(var25 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int var1 = 1; var1 < 8; var1++) {
                                       var10003[var1] = (byte)(var25 << var1 * 8 >>> 56);
                                    }

                                    var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                                    long var2 = 4370174737544845599L;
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
                                    long var59 = (var4[0] & 255L) << 56
                                       | (var4[1] & 255L) << 48
                                       | (var4[2] & 255L) << 40
                                       | (var4[3] & 255L) << 32
                                       | (var4[4] & 255L) << 24
                                       | (var4[5] & 255L) << 16
                                       | (var4[6] & 255L) << 8
                                       | var4[7] & 255L;
                                    byte var50 = -1;
                                    o = var59;
                                    2l var42 = new 2l((short)var27, (char)var28, var29);
                                    Object[] var65 = new Object[]{null, null, c<"e">(6348, 564284972803613319L ^ var25)};
                                    var65[1] = var30;
                                    var65[0] = var42;
                                    3O = e<"é">(var65, 2317475095544522345L, var25);
                                    3L = new 2l(
                                       c<"e">(11330, 5841042838332462673L ^ var25),
                                       c<"e">(11089, 943591680640471397L ^ var25),
                                       c<"e">(32325, 5774800874970580047L ^ var25),
                                       c<"e">(32325, 5774800874970580047L ^ var25),
                                       var32
                                    );
                                    return;
                                 }
                                 break;
                              default:
                                 var40[var48] = var64;
                                 if (var7 < var10) {
                                    continue label46;
                                 }

                                 var9 = "¯ôÂÐ\u0098_\u0084<\u00adq\u0097(\u009bFµÆ";
                                 var10 = "¯ôÂÐ\u0098_\u0084<\u00adq\u0097(\u009bFµÆ".length();
                                 var7 = 0;
                           }

                           byte var49 = var7;
                           var7 += 8;
                           var12 = var9.substring(var49, var7).getBytes("ISO-8859-1");
                           var40 = var11;
                           var48 = var8++;
                           var56 = (var12[0] & 255L) << 56
                              | (var12[1] & 255L) << 48
                              | (var12[2] & 255L) << 40
                              | (var12[3] & 255L) << 32
                              | (var12[4] & 255L) << 24
                              | (var12[5] & 255L) << 16
                              | (var12[6] & 255L) << 8
                              | var12[7] & 255L;
                           var61 = 0;
                        }
                     }
                  }

                  var19 = var20.charAt(var36);
                  break;
               default:
                  var23[var21++] = var52;
                  if ((var36 += var19) < var22) {
                     var19 = var20.charAt(var36);
                     continue label64;
                  }

                  var20 = "*\u0080¤\u0095\u0096\u0096û\u0019|\"jê*zû\u0007\u0010Ô\u008c°\u008er¸PC¤¶ÄEÀ\u0006\u0005»";
                  var22 = "*\u0080¤\u0095\u0096\u0096û\u0019|\"jê*zû\u0007\u0010Ô\u008c°\u008er¸PC¤¶ÄEÀ\u0006\u0005»".length();
                  var19 = 16;
                  var36 = -1;
            }

            var37 = var20.substring(++var36, var36 + var19);
            var43 = 0;
         }
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = (int)Constants.ci<"c",4906>() & var0[var4]) < 192) {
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
      int var5 = var0 ^ (int)(var1 & (long)Constants.cl<"c",41186>()) ^ (int)Constants.ci<"c",4907>();
      if (d[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",24325>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",24326>()),
                  new IvParameterSpec(new byte[8])
               };
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException((String)Constants.cs<"c",24327>(), var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = c[var5].getBytes((String)Constants.cs<"c",24328>());
         d[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return Ik.watermark(d[var5]);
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
            (String)Constants.cs<"c",24329>() + (String)Constants.cs<"c",24330>() + var1 + (String)Constants.cs<"c",24331>() + var2.toString(), var5
         );
      }
   }

   private static int c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",41187>()) ^ (int)Constants.ci<"c",4908>();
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
                  Cipher.getInstance((String)Constants.cs<"c",24332>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",24333>()),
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
            throw new RuntimeException((String)Constants.cs<"c",24334>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",4909>()) << 24
            | (var10[5] & (int)Constants.ci<"c",4910>()) << 16
            | (var10[6] & (int)Constants.ci<"c",4911>()) << 8
            | var10[7] & (int)Constants.ci<"c",4912>();
         j[var3] = var15;
      }

      return j[var3];
   }

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = c(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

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
            (String)Constants.cs<"c",24335>() + (String)Constants.cs<"c",24336>() + var1 + (String)Constants.cs<"c",24337>() + var2.toString(), var5
         );
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (q[var4] != null) {
         return var4;
      } else {
         Object var5 = p[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 2;
               case 1 -> 9;
               case 2 -> 41;
               case 3 -> 46;
               case 4 -> 59;
               case 5 -> 27;
               case 6 -> 63;
               case 7 -> 56;
               case 8 -> 52;
               case 9 -> 47;
               case 10 -> 12;
               case 11 -> 57;
               case 12 -> 49;
               case 13 -> 15;
               case 14 -> 21;
               case 15 -> 22;
               case 16 -> 10;
               case 17 -> 23;
               case 18 -> 35;
               case 19 -> 13;
               case 20 -> 61;
               case 21 -> 60;
               case 22 -> 17;
               case 23 -> 11;
               case 24 -> 25;
               case 25 -> 62;
               case 26 -> 3;
               case 27 -> 48;
               case 28 -> 16;
               case 29 -> 32;
               case 30 -> 28;
               case 31 -> 58;
               case 32 -> 29;
               case 33 -> 30;
               case 34 -> 34;
               case 35 -> 55;
               case 36 -> 43;
               case 37 -> 26;
               case 38 -> 53;
               case 39 -> 50;
               case 40 -> 5;
               case 41 -> 44;
               case 42 -> 19;
               case 43 -> 38;
               case 44 -> 6;
               case 45 -> 18;
               case 46 -> 8;
               case 47 -> 0;
               case 48 -> 7;
               case 49 -> 37;
               case 50 -> 4;
               case 51 -> 24;
               case 52 -> 33;
               case 53 -> 40;
               case 54 -> 42;
               case 55 -> 54;
               case 56 -> 14;
               case 57 -> 45;
               case 58 -> 20;
               case 59 -> 31;
               case 60 -> 1;
               case 61 -> 39;
               case 62 -> 51;
               default -> 36;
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

            q[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      Object[] var10000 = p;
      p[0] = (String)Constants.cs<"c",24338>();
      var10000[1] = (String)Constants.cs<"c",24339>();
      var10000[2] = (String)Constants.cs<"c",24340>();
      var10000[3] = (String)Constants.cs<"c",24341>();
      var10000[4] = (String)Constants.cs<"c",24342>();
      var10000[5] = (String)Constants.cs<"c",24343>();
      var10000[6] = (String)Constants.cs<"c",24344>();
      var10000[7] = (String)Constants.cs<"c",24345>();
      var10000[8] = (String)Constants.cs<"c",24346>();
      var10000[9] = int.class;
      q[9] = (String)Constants.cs<"c",24347>();
      var10000[10] = float.class;
      q[10] = (String)Constants.cs<"c",24348>();
      var10000[11] = (String)Constants.cs<"c",24349>();
      var10000[12] = (String)Constants.cs<"c",24350>();
      var10000[13] = void.class;
      q[13] = (String)Constants.cs<"c",24351>();
      var10000[14] = (String)Constants.cs<"c",24352>();
      var10000[15] = (String)Constants.cs<"c",24353>();
      var10000[16] = (String)Constants.cs<"c",24354>();
      var10000[17] = (String)Constants.cs<"c",24355>();
      var10000[18] = (String)Constants.cs<"c",24356>();
      var10000[19] = (String)Constants.cs<"c",24357>();
      var10000[20] = (String)Constants.cs<"c",24358>();
      var10000[21] = (String)Constants.cs<"c",24359>();
      var10000[22] = (String)Constants.cs<"c",24360>();
      var10000[23] = (String)Constants.cs<"c",24361>();
      var10000[24] = (String)Constants.cs<"c",24362>();
      var10000[25] = (String)Constants.cs<"c",24363>();
      var10000[26] = (String)Constants.cs<"c",24364>();
      var10000[27] = long.class;
      q[27] = (String)Constants.cs<"c",24365>();
      var10000[28] = boolean.class;
      q[28] = (String)Constants.cs<"c",24366>();
      var10000[29] = (String)Constants.cs<"c",24367>();
      var10000[30] = (String)Constants.cs<"c",24368>();
      var10000[31] = (String)Constants.cs<"c",24369>();
      var10000[32] = (String)Constants.cs<"c",24370>();
      var10000[33] = (String)Constants.cs<"c",24371>();
      var10000[34] = (String)Constants.cs<"c",24372>();
      var10000[35] = (String)Constants.cs<"c",24373>();
      var10000[36] = (String)Constants.cs<"c",24374>();
      var10000[37] = (String)Constants.cs<"c",24375>();
      var10000[38] = (String)Constants.cs<"c",24376>();
      var10000[39] = (String)Constants.cs<"c",24377>();
      var10000[40] = (String)Constants.cs<"c",24378>();
      var10000[41] = (String)Constants.cs<"c",24379>();
      var10000[42] = (String)Constants.cs<"c",24380>();
      var10000[43] = (String)Constants.cs<"c",24381>();
      var10000[44] = (String)Constants.cs<"c",24382>();
      var10000[45] = (String)Constants.cs<"c",24383>();
      var10000[46] = (String)Constants.cs<"c",24384>();
      var10000[47] = double.class;
      q[47] = (String)Constants.cs<"c",24385>();
      var10000[48] = (String)Constants.cs<"c",24386>();
      var10000[49] = (String)Constants.cs<"c",24387>();
      var10000[50] = (String)Constants.cs<"c",24388>();
      var10000[51] = (String)Constants.cs<"c",24389>();
      var10000[52] = (String)Constants.cs<"c",24390>();
      var10000[53] = (String)Constants.cs<"c",24391>();
      var10000[54] = (String)Constants.cs<"c",24392>();
      var10000[55] = (String)Constants.cs<"c",24393>();
      var10000[56] = (String)Constants.cs<"c",24394>();
      var10000[57] = (String)Constants.cs<"c",24395>();
      var10000[58] = (String)Constants.cs<"c",24396>();
      var10000[59] = (String)Constants.cs<"c",24397>();
      var10000[60] = (String)Constants.cs<"c",24398>();
      var10000[61] = (String)Constants.cs<"c",24399>();
      var10000[62] = (String)Constants.cs<"c",24400>();
      var10000[63] = (String)Constants.cs<"c",24401>();
      var10000[64] = (String)Constants.cs<"c",24402>();
      var10000[65] = (String)Constants.cs<"c",24403>();
      var10000[66] = (String)Constants.cs<"c",24404>();
      var10000[67] = (String)Constants.cs<"c",24405>();
      var10000[68] = (String)Constants.cs<"c",24406>();
      var10000[69] = (String)Constants.cs<"c",24407>();
      var10000[70] = (String)Constants.cs<"c",24408>();
      var10000[71] = (String)Constants.cs<"c",24409>();
      var10000[72] = (String)Constants.cs<"c",24410>();
      var10000[73] = (String)Constants.cs<"c",24411>();
      var10000[74] = (String)Constants.cs<"c",24412>();
      var10000[75] = (String)Constants.cs<"c",24413>();
      var10000[76] = (String)Constants.cs<"c",24414>();
      var10000[77] = (String)Constants.cs<"c",24415>();
      var10000[78] = (String)Constants.cs<"c",24416>();
      var10000[79] = (String)Constants.cs<"c",24417>();
      var10000[80] = (String)Constants.cs<"c",24418>();
      var10000[81] = (String)Constants.cs<"c",24419>();
      var10000[82] = (String)Constants.cs<"c",24420>();
      var10000[83] = (String)Constants.cs<"c",24421>();
      var10000[84] = (String)Constants.cs<"c",24422>();
      var10000[85] = (String)Constants.cs<"c",24423>();
      var10000[86] = (String)Constants.cs<"c",24424>();
      var10000[87] = (String)Constants.cs<"c",24425>();
      var10000[88] = (String)Constants.cs<"c",24426>();
      var10000[89] = (String)Constants.cs<"c",24427>();
      var10000[90] = (String)Constants.cs<"c",24428>();
      var10000[91] = (String)Constants.cs<"c",24429>();
      var10000[92] = (String)Constants.cs<"c",24430>();
      var10000[93] = (String)Constants.cs<"c",24431>();
      var10000[94] = (String)Constants.cs<"c",24432>();
      var10000[95] = (String)Constants.cs<"c",24433>();
      var10000[96] = (String)Constants.cs<"c",24434>();
      var10000[97] = (String)Constants.cs<"c",24435>();
      var10000[98] = (String)Constants.cs<"c",24436>();
      var10000[99] = (String)Constants.cs<"c",24437>();
      var10000[100] = (String)Constants.cs<"c",24438>();
      var10000[101] = (String)Constants.cs<"c",24439>();
      var10000[102] = (String)Constants.cs<"c",24440>();
      var10000[103] = (String)Constants.cs<"c",24441>();
      var10000[104] = (String)Constants.cs<"c",24442>();
      var10000[105] = (String)Constants.cs<"c",24443>();
      var10000[106] = (String)Constants.cs<"c",24444>();
      var10000[107] = (String)Constants.cs<"c",24445>();
      var10000[108] = (String)Constants.cs<"c",24446>();
      var10000[109] = (String)Constants.cs<"c",24447>();
      var10000[110] = (String)Constants.cs<"c",24448>();
      var10000[111] = (String)Constants.cs<"c",24449>();
      var10000[112] = (String)Constants.cs<"c",24450>();
      var10000[113] = (String)Constants.cs<"c",24451>();
      var10000[114] = (String)Constants.cs<"c",24452>();
      var10000[115] = (String)Constants.cs<"c",24453>();
      var10000[116] = (String)Constants.cs<"c",24454>();
      var10000[117] = (String)Constants.cs<"c",24455>();
      var10000[118] = (String)Constants.cs<"c",24456>();
      var10000[119] = (String)Constants.cs<"c",24457>();
      var10000[120] = (String)Constants.cs<"c",24458>();
      var10000[121] = (String)Constants.cs<"c",24459>();
      var10000[122] = (String)Constants.cs<"c",24460>();
      var10000[123] = (String)Constants.cs<"c",24461>();
      var10000[124] = (String)Constants.cs<"c",24462>();
      var10000[125] = (String)Constants.cs<"c",24463>();
      var10000[126] = (String)Constants.cs<"c",24464>();
      var10000[127] = (String)Constants.cs<"c",24465>();
      var10000[128] = (String)Constants.cs<"c",24466>();
      var10000[129] = (String)Constants.cs<"c",24467>();
      var10000[130] = (String)Constants.cs<"c",24468>();
      var10000[131] = (String)Constants.cs<"c",24469>();
      var10000[132] = (String)Constants.cs<"c",24470>();
      var10000[133] = (String)Constants.cs<"c",24471>();
      var10000[134] = (String)Constants.cs<"c",24472>();
      var10000[135] = (String)Constants.cs<"c",24473>();
      var10000[136] = (String)Constants.cs<"c",24474>();
      var10000[137] = (String)Constants.cs<"c",24475>();
      var10000[138] = (String)Constants.cs<"c",24476>();
      var10000[139] = (String)Constants.cs<"c",24477>();
      var10000[140] = (String)Constants.cs<"c",24478>();
      var10000[141] = (String)Constants.cs<"c",24479>();
      var10000[142] = (String)Constants.cs<"c",24480>();
      var10000[143] = (String)Constants.cs<"c",24481>();
      var10000[144] = (String)Constants.cs<"c",24482>();
      var10000[145] = (String)Constants.cs<"c",24483>();
      var10000[146] = (String)Constants.cs<"c",24484>();
      var10000[147] = (String)Constants.cs<"c",24485>();
      var10000[148] = (String)Constants.cs<"c",24486>();
      var10000[149] = (String)Constants.cs<"c",24487>();
      var10000[150] = (String)Constants.cs<"c",24488>();
      var10000[151] = (String)Constants.cs<"c",24489>();
      var10000[152] = (String)Constants.cs<"c",24490>();
      var10000[153] = (String)Constants.cs<"c",24491>();
      var10000[154] = (String)Constants.cs<"c",24492>();
      var10000[155] = (String)Constants.cs<"c",24493>();
      var10000[156] = (String)Constants.cs<"c",24494>();
      var10000[157] = (String)Constants.cs<"c",24495>();
      var10000[158] = (String)Constants.cs<"c",24496>();
      var10000[159] = (String)Constants.cs<"c",24497>();
      var10000[160] = (String)Constants.cs<"c",24498>();
      var10000[161] = (String)Constants.cs<"c",24499>();
      var10000[162] = (String)Constants.cs<"c",24500>();
      var10000[163] = (String)Constants.cs<"c",24501>();
      var10000[164] = (String)Constants.cs<"c",24502>();
      var10000[165] = (String)Constants.cs<"c",24503>();
      var10000[166] = (String)Constants.cs<"c",24504>();
      var10000[167] = (String)Constants.cs<"c",24505>();
      var10000[168] = (String)Constants.cs<"c",24506>();
      var10000[169] = (String)Constants.cs<"c",24507>();
      var10000[170] = (String)Constants.cs<"c",24508>();
      var10000[171] = (String)Constants.cs<"c",24509>();
      var10000[172] = (String)Constants.cs<"c",24510>();
      var10000[173] = (String)Constants.cs<"c",24511>();
      var10000[174] = (String)Constants.cs<"c",24512>();
      var10000[175] = (String)Constants.cs<"c",24513>();
      var10000[176] = (String)Constants.cs<"c",24514>();
      var10000[177] = (String)Constants.cs<"c",24515>();
      var10000[178] = (String)Constants.cs<"c",24516>();
      var10000[179] = (String)Constants.cs<"c",24517>();
      var10000[180] = (String)Constants.cs<"c",24518>();
      var10000[181] = (String)Constants.cs<"c",24519>();
      var10000[182] = (String)Constants.cs<"c",24520>();
      var10000[183] = (String)Constants.cs<"c",24521>();
      var10000[184] = (String)Constants.cs<"c",24522>();
      var10000[185] = (String)Constants.cs<"c",24523>();
      var10000[186] = (String)Constants.cs<"c",24524>();
      var10000[187] = (String)Constants.cs<"c",24525>();
      var10000[188] = (String)Constants.cs<"c",24526>();
      var10000[189] = (String)Constants.cs<"c",24527>();
      var10000[190] = (String)Constants.cs<"c",24528>();
      var10000[191] = (String)Constants.cs<"c",24529>();
      var10000[192] = (String)Constants.cs<"c",24530>();
      var10000[193] = (String)Constants.cs<"c",24531>();
      var10000[194] = (String)Constants.cs<"c",24532>();
      var10000[195] = (String)Constants.cs<"c",24533>();
      var10000[196] = (String)Constants.cs<"c",24534>();
      var10000[197] = (String)Constants.cs<"c",24535>();
      var10000[198] = (String)Constants.cs<"c",24536>();
      var10000[199] = (String)Constants.cs<"c",24537>();
      var10000[200] = (String)Constants.cs<"c",24538>();
      var10000[201] = (String)Constants.cs<"c",24539>();
      var10000[202] = (String)Constants.cs<"c",24540>();
      var10000[203] = (String)Constants.cs<"c",24541>();
      var10000[204] = (String)Constants.cs<"c",24542>();
      var10000[205] = (String)Constants.cs<"c",24543>();
      var10000[206] = (String)Constants.cs<"c",24544>();
      var10000[207] = (String)Constants.cs<"c",24545>();
      var10000[208] = (String)Constants.cs<"c",24546>();
      var10000[209] = (String)Constants.cs<"c",24547>();
      var10000[210] = (String)Constants.cs<"c",24548>();
      var10000[211] = (String)Constants.cs<"c",24549>();
      var10000[212] = (String)Constants.cs<"c",24550>();
      var10000[213] = (String)Constants.cs<"c",24551>();
      var10000[214] = (String)Constants.cs<"c",24552>();
      var10000[215] = (String)Constants.cs<"c",24553>();
      var10000[216] = (String)Constants.cs<"c",24554>();
      var10000[217] = (String)Constants.cs<"c",24555>();
      var10000[218] = (String)Constants.cs<"c",24556>();
      var10000[219] = (String)Constants.cs<"c",24557>();
      var10000[220] = (String)Constants.cs<"c",24558>();
      var10000[221] = (String)Constants.cs<"c",24559>();
      var10000[222] = (String)Constants.cs<"c",24560>();
      var10000[223] = (String)Constants.cs<"c",24561>();
      var10000[224] = (String)Constants.cs<"c",24562>();
      var10000[225] = (String)Constants.cs<"c",24563>();
      var10000[226] = (String)Constants.cs<"c",24564>();
      var10000[227] = (String)Constants.cs<"c",24565>();
      var10000[228] = (String)Constants.cs<"c",24566>();
      var10000[229] = (String)Constants.cs<"c",24567>();
      var10000[230] = (String)Constants.cs<"c",24568>();
      var10000[231] = (String)Constants.cs<"c",24569>();
      var10000[232] = (String)Constants.cs<"c",24570>();
      var10000[233] = (String)Constants.cs<"c",24571>();
      var10000[234] = (String)Constants.cs<"c",24572>();
      var10000[235] = (String)Constants.cs<"c",24573>();
      var10000[236] = (String)Constants.cs<"c",24574>();
      var10000[237] = (String)Constants.cs<"c",24575>();
      var10000[238] = (String)Constants.cs<"c",24576>();
      var10000[239] = (String)Constants.cs<"c",24577>();
      var10000[240] = (String)Constants.cs<"c",24578>();
      var10000[241] = (String)Constants.cs<"c",24579>();
      var10000[242] = (String)Constants.cs<"c",24580>();
      var10000[243] = (String)Constants.cs<"c",24581>();
      var10000[244] = (String)Constants.cs<"c",24582>();
      var10000[245] = (String)Constants.cs<"c",24583>();
      var10000[246] = (String)Constants.cs<"c",24584>();
      var10000[247] = (String)Constants.cs<"c",24585>();
      var10000[248] = (String)Constants.cs<"c",24586>();
      var10000[249] = (String)Constants.cs<"c",24587>();
      var10000[250] = (String)Constants.cs<"c",24588>();
      var10000[251] = (String)Constants.cs<"c",24589>();
      var10000[252] = (String)Constants.cs<"c",24590>();
      var10000[253] = (String)Constants.cs<"c",24591>();
      var10000[254] = (String)Constants.cs<"c",24592>();
      var10000[(int)Constants.ci<"c",4913>()] = (String)Constants.cs<"c",24593>();
      var10000[(int)Constants.ci<"c",4914>()] = (String)Constants.cs<"c",24594>();
      var10000[(int)Constants.ci<"c",4915>()] = (String)Constants.cs<"c",24595>();
      var10000[(int)Constants.ci<"c",4916>()] = (String)Constants.cs<"c",24596>();
      var10000[(int)Constants.ci<"c",4917>()] = (String)Constants.cs<"c",24597>();
      var10000[(int)Constants.ci<"c",4918>()] = (String)Constants.cs<"c",24598>();
      var10000[(int)Constants.ci<"c",4919>()] = (String)Constants.cs<"c",24599>();
      var10000[(int)Constants.ci<"c",4920>()] = (String)Constants.cs<"c",24600>();
      var10000[(int)Constants.ci<"c",4921>()] = (String)Constants.cs<"c",24601>();
      var10000[(int)Constants.ci<"c",4922>()] = (String)Constants.cs<"c",24602>();
      var10000[(int)Constants.ci<"c",4923>()] = (String)Constants.cs<"c",24603>();
      var10000[(int)Constants.ci<"c",4924>()] = (String)Constants.cs<"c",24604>();
      var10000[(int)Constants.ci<"c",4925>()] = (String)Constants.cs<"c",24605>();
      var10000[(int)Constants.ci<"c",4926>()] = (String)Constants.cs<"c",24606>();
      var10000[(int)Constants.ci<"c",4927>()] = (String)Constants.cs<"c",24607>();
      var10000[(int)Constants.ci<"c",4928>()] = (String)Constants.cs<"c",24608>();
      var10000[(int)Constants.ci<"c",4929>()] = (String)Constants.cs<"c",24609>();
      var10000[(int)Constants.ci<"c",4930>()] = (String)Constants.cs<"c",24610>();
      var10000[(int)Constants.ci<"c",4931>()] = (String)Constants.cs<"c",24611>();
      var10000[(int)Constants.ci<"c",4932>()] = (String)Constants.cs<"c",24612>();
      var10000[(int)Constants.ci<"c",4933>()] = (String)Constants.cs<"c",24613>();
      var10000[(int)Constants.ci<"c",4934>()] = (String)Constants.cs<"c",24614>();
      var10000[(int)Constants.ci<"c",4935>()] = (String)Constants.cs<"c",24615>();
      var10000[(int)Constants.ci<"c",4936>()] = (String)Constants.cs<"c",24616>();
      var10000[(int)Constants.ci<"c",4937>()] = (String)Constants.cs<"c",24617>();
      var10000[(int)Constants.ci<"c",4938>()] = (String)Constants.cs<"c",24618>();
      var10000[(int)Constants.ci<"c",4939>()] = (String)Constants.cs<"c",24619>();
      var10000[(int)Constants.ci<"c",4940>()] = (String)Constants.cs<"c",24620>();
      var10000[(int)Constants.ci<"c",4941>()] = (String)Constants.cs<"c",24621>();
      var10000[(int)Constants.ci<"c",4942>()] = (String)Constants.cs<"c",24622>();
      var10000[(int)Constants.ci<"c",4943>()] = (String)Constants.cs<"c",24623>();
      var10000[(int)Constants.ci<"c",4944>()] = (String)Constants.cs<"c",24624>();
      var10000[(int)Constants.ci<"c",4945>()] = (String)Constants.cs<"c",24625>();
      var10000[(int)Constants.ci<"c",4946>()] = (String)Constants.cs<"c",24626>();
      var10000[(int)Constants.ci<"c",4947>()] = (String)Constants.cs<"c",24627>();
      var10000[(int)Constants.ci<"c",4948>()] = (String)Constants.cs<"c",24628>();
      var10000[(int)Constants.ci<"c",4949>()] = (String)Constants.cs<"c",24629>();
      var10000[(int)Constants.ci<"c",4950>()] = (String)Constants.cs<"c",24630>();
      var10000[(int)Constants.ci<"c",4951>()] = (String)Constants.cs<"c",24631>();
      var10000[(int)Constants.ci<"c",4952>()] = (String)Constants.cs<"c",24632>();
      var10000[(int)Constants.ci<"c",4953>()] = (String)Constants.cs<"c",24633>();
      var10000[(int)Constants.ci<"c",4954>()] = (String)Constants.cs<"c",24634>();
      var10000[(int)Constants.ci<"c",4955>()] = (String)Constants.cs<"c",24635>();
      var10000[(int)Constants.ci<"c",4956>()] = (String)Constants.cs<"c",24636>();
      var10000[(int)Constants.ci<"c",4957>()] = (String)Constants.cs<"c",24637>();
      var10000[(int)Constants.ci<"c",4958>()] = (String)Constants.cs<"c",24638>();
      var10000[(int)Constants.ci<"c",4959>()] = (String)Constants.cs<"c",24639>();
      var10000[(int)Constants.ci<"c",4960>()] = (String)Constants.cs<"c",24640>();
      var10000[(int)Constants.ci<"c",4961>()] = (String)Constants.cs<"c",24641>();
      var10000[(int)Constants.ci<"c",4962>()] = (String)Constants.cs<"c",24642>();
      var10000[(int)Constants.ci<"c",4963>()] = (String)Constants.cs<"c",24643>();
      var10000[(int)Constants.ci<"c",4964>()] = (String)Constants.cs<"c",24644>();
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = p[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(q[var4]);
            p[var4] = var5;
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
      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = q[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               p[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     p[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",24645>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",24646>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",41188>(), 0L);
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
      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = q[var4];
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
               p[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",24647>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",41189>(), 0L);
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
                     p[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",24648>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",24649>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",24650>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",41190>(), 0L);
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
         if (var8 != 'Z' && var8 != 205 && var8 != 222 && var8 != 225) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 223) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 233) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'Z') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 205) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 222) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",24651>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",24652>()))
            .append((String)Constants.cs<"c",24653>())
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
            (String)Constants.cs<"c",24654>() + (String)Constants.cs<"c",24655>() + var1 + (String)Constants.cs<"c",24656>() + var2.toString(), var5
         );
      }
   }
}
