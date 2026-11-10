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
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1657;
import net.minecraft.class_310;

public class 9d implements 4r {
   private static final 2l 4b;
   private static final 2l 4v;
   private static final 2l 2;
   private static final 2l 4G;
   private final 4j 4T;
   private final 4X 7;
   private final 4X 4W;
   private final 4X 4;
   private final 4j 4o;
   private final 4T 9;
   private final 4d 4s;
   private final Map 1;
   private int 4R;
   private final 2l 4Y;
   private final 2l 4F;
   private final 2l 48;
   private final 2l 4X;
   private final 2l 0;
   private long 5;
   private float 8;
   private float 3;
   private float 6;
   private float 4V;
   private static final long a = dev.krypton.d.a(6337005620214021387L, -2681032458740351377L, MethodHandles.lookup().lookupClass()).a(201338110777235L);
   private static final String b;
   private static final long[] c;
   private static final Integer[] d;
   private static final Map e;
   private static final long f;
   private static final Object[] g = new Object[165];
   private static final String[] h = new String[165];

   _d/* $VF was: 9d*/(4j var1, 4X var2, 4X var3, long var4, 4X var6, 4j var7, 4T var8, 4d var9) {
      var4 = a ^ var4;
      long var10 = (var4 ^ (long)Constants.cl<"c",47604>()) & (long)Constants.cl<"c",47605>();
      super();
      this.1 = new HashMap();
      this.4Y = new 2l(0, 0, 0, 0, var10);
      this.4F = new 2l(0, 0, 0, 0, var10);
      this.48 = new 2l(0, 0, 0, 0, var10);
      this.4X = new 2l(0, 0, 0, 0, var10);
      this.0 = new 2l(0, 0, 0, 0, var10);
      b<"F">(this, f, (long)Constants.cl<"c",47606>(), var4);
      this.4T = var1;
      this.7 = var2;
      this.4W = var3;
      this.4 = var6;
      this.4o = var7;
      this.9 = var8;
      this.4s = var9;
   }

   @Override
   public void _/* $VF was: 4*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast dev/krypton/6n
      // 007: astore 5
      // 009: dup
      // 00a: bipush 4
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 3
      // 013: dup
      // 014: bipush 1
      // 015: aaload
      // 016: checkcast net/minecraft/class_332
      // 019: astore 2
      // 01a: pop
      // 01b: lload 3
      // 01c: dup2
      // 01d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47607 ]
      // 020: lxor
      // 021: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47608 ]
      // 024: land
      // 025: lstore 6
      // 027: dup2
      // 028: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47609 ]
      // 02b: lxor
      // 02c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47610 ]
      // 02f: land
      // 030: lstore 8
      // 032: dup2
      // 033: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47611 ]
      // 036: lxor
      // 037: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47612 ]
      // 03a: land
      // 03b: lstore 10
      // 03d: dup2
      // 03e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47613 ]
      // 041: lxor
      // 042: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47614 ]
      // 045: land
      // 046: lstore 12
      // 048: dup2
      // 049: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47615 ]
      // 04c: lxor
      // 04d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47616 ]
      // 050: land
      // 051: lstore 14
      // 053: dup2
      // 054: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47617 ]
      // 057: lxor
      // 058: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47618 ]
      // 05b: land
      // 05c: lstore 16
      // 05e: dup2
      // 05f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47619 ]
      // 062: lxor
      // 063: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47620 ]
      // 066: land
      // 067: lstore 18
      // 069: dup2
      // 06a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47621 ]
      // 06d: lxor
      // 06e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47622 ]
      // 071: land
      // 072: lstore 20
      // 074: dup2
      // 075: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47623 ]
      // 078: lxor
      // 079: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47624 ]
      // 07c: land
      // 07d: lstore 22
      // 07f: dup2
      // 080: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47625 ]
      // 083: lxor
      // 084: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47626 ]
      // 087: land
      // 088: lstore 24
      // 08a: dup2
      // 08b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47627 ]
      // 08e: lxor
      // 08f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47628 ]
      // 092: land
      // 093: lstore 26
      // 095: dup2
      // 096: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47629 ]
      // 099: lxor
      // 09a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47630 ]
      // 09d: land
      // 09e: lstore 28
      // 0a0: dup2
      // 0a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47631 ]
      // 0a4: lxor
      // 0a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47632 ]
      // 0a8: land
      // 0a9: lstore 30
      // 0ab: dup2
      // 0ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47633 ]
      // 0af: lxor
      // 0b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47634 ]
      // 0b3: land
      // 0b4: lstore 32
      // 0b6: dup2
      // 0b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47635 ]
      // 0ba: lxor
      // 0bb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47636 ]
      // 0be: land
      // 0bf: lstore 34
      // 0c1: pop2
      // 0c2: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 0c5: astore 36
      // 0c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47637 ]
      // 0ca: lload 3
      // 0cb: invokedynamic Ä (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: astore 37
      // 0d2: aload 0
      // 0d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47638 ]
      // 0d6: lload 3
      // 0d7: invokedynamic ç (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: lload 14
      // 0de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47639 ]
      // 0e1: lload 3
      // 0e2: invokedynamic ò (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: ifeq 128
      // 0ea: aload 37
      // 0ec: lload 3
      // 0ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47640 ]
      // 0f0: lcmp
      // 0f1: ifgt 11c
      // 0f4: aload 36
      // 0f6: ifnonnull 11c
      // 0f9: goto 100
      // 0fc: invokestatic dev/krypton/9d.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ff: athrow
      // 100: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47641 ]
      // 103: lload 3
      // 104: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: ifnull 128
      // 10c: goto 113
      // 10f: invokestatic dev/krypton/9d.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 112: athrow
      // 113: aload 37
      // 115: goto 11c
      // 118: invokestatic dev/krypton/9d.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 11b: athrow
      // 11c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47642 ]
      // 11f: lload 3
      // 120: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: ifnonnull 12d
      // 128: return
      // 129: invokestatic dev/krypton/9d.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 12c: athrow
      // 12d: aload 0
      // 12e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47643 ]
      // 131: lload 3
      // 132: invokedynamic ç (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: lload 32
      // 139: bipush 1
      // 13a: anewarray 4
      // 13d: dup_x2
      // 13e: dup_x2
      // 13f: pop
      // 140: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 143: bipush 0
      // 144: swap
      // 145: aastore
      // 146: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47644 ]
      // 149: lload 3
      // 14a: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: fstore 38
      // 151: fload 38
      // 153: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 920 ]
      // 156: fmul
      // 157: fstore 39
      // 159: aload 5
      // 15b: aload 0
      // 15c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47645 ]
      // 15f: lload 3
      // 160: invokedynamic ç (Ljava/lang/Object;JJ)Ldev/krypton/4d; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 921 ]
      // 168: fload 39
      // 16a: lload 26
      // 16c: bipush 4
      // 16d: anewarray 4
      // 170: dup_x2
      // 171: dup_x2
      // 172: pop
      // 173: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 176: bipush 3
      // 177: swap
      // 178: aastore
      // 179: dup_x1
      // 17a: swap
      // 17b: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 17e: bipush 2
      // 17f: swap
      // 180: aastore
      // 181: dup_x1
      // 182: swap
      // 183: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 186: bipush 1
      // 187: swap
      // 188: aastore
      // 189: dup_x1
      // 18a: swap
      // 18b: bipush 0
      // 18c: swap
      // 18d: aastore
      // 18e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47646 ]
      // 191: lload 3
      // 192: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197: fstore 40
      // 199: aload 5
      // 19b: aload 0
      // 19c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47647 ]
      // 19f: lload 3
      // 1a0: invokedynamic ç (Ljava/lang/Object;JJ)Ldev/krypton/4d; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a5: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 922 ]
      // 1a8: fload 39
      // 1aa: lload 28
      // 1ac: bipush 4
      // 1ad: anewarray 4
      // 1b0: dup_x2
      // 1b1: dup_x2
      // 1b2: pop
      // 1b3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1b6: bipush 3
      // 1b7: swap
      // 1b8: aastore
      // 1b9: dup_x1
      // 1ba: swap
      // 1bb: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1be: bipush 2
      // 1bf: swap
      // 1c0: aastore
      // 1c1: dup_x1
      // 1c2: swap
      // 1c3: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1c6: bipush 1
      // 1c7: swap
      // 1c8: aastore
      // 1c9: dup_x1
      // 1ca: swap
      // 1cb: bipush 0
      // 1cc: swap
      // 1cd: aastore
      // 1ce: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47648 ]
      // 1d1: lload 3
      // 1d2: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d7: fstore 41
      // 1d9: fload 40
      // 1db: fload 38
      // 1dd: fadd
      // 1de: fstore 42
      // 1e0: fload 41
      // 1e2: fload 38
      // 1e4: fadd
      // 1e5: fstore 43
      // 1e7: aload 5
      // 1e9: lload 8
      // 1eb: getstatic dev/krypton/9d.b Ljava/lang/String;
      // 1ee: fload 40
      // 1f0: fload 41
      // 1f2: fload 39
      // 1f4: fload 39
      // 1f6: bipush 6
      // 1f8: anewarray 4
      // 1fb: dup_x1
      // 1fc: swap
      // 1fd: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 200: bipush 5
      // 201: swap
      // 202: aastore
      // 203: dup_x1
      // 204: swap
      // 205: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 208: bipush 4
      // 209: swap
      // 20a: aastore
      // 20b: dup_x1
      // 20c: swap
      // 20d: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 210: bipush 3
      // 211: swap
      // 212: aastore
      // 213: dup_x1
      // 214: swap
      // 215: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 218: bipush 2
      // 219: swap
      // 21a: aastore
      // 21b: dup_x1
      // 21c: swap
      // 21d: bipush 1
      // 21e: swap
      // 21f: aastore
      // 220: dup_x2
      // 221: dup_x2
      // 222: pop
      // 223: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 226: bipush 0
      // 227: swap
      // 228: aastore
      // 229: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47649 ]
      // 22c: lload 3
      // 22d: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 232: aload 0
      // 233: aload 36
      // 235: ifnonnull 294
      // 238: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47650 ]
      // 23b: lload 3
      // 23c: invokedynamic ç (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 241: lload 14
      // 243: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47651 ]
      // 246: lload 3
      // 247: invokedynamic ò (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24c: ifeq 293
      // 24f: goto 256
      // 252: invokestatic dev/krypton/9d.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 255: athrow
      // 256: bipush 2
      // 257: lload 20
      // 259: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5601 ]
      // 25c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47652 ]
      // 25f: lload 3
      // 260: lxor
      // 261: invokedynamic m (IJ)I bsm=dev/krypton/9d.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 266: bipush 3
      // 267: anewarray 4
      // 26a: dup_x1
      // 26b: swap
      // 26c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 26f: bipush 2
      // 270: swap
      // 271: aastore
      // 272: dup_x2
      // 273: dup_x2
      // 274: pop
      // 275: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 278: bipush 1
      // 279: swap
      // 27a: aastore
      // 27b: dup_x1
      // 27c: swap
      // 27d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 280: bipush 0
      // 281: swap
      // 282: aastore
      // 283: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47653 ]
      // 286: lload 3
      // 287: invokedynamic Ä (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28c: goto 2b5
      // 28f: invokestatic dev/krypton/9d.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 292: athrow
      // 293: aload 0
      // 294: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47654 ]
      // 297: lload 3
      // 298: invokedynamic ç (Ljava/lang/Object;JJ)Ldev/krypton/4T; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29d: lload 22
      // 29f: bipush 1
      // 2a0: anewarray 4
      // 2a3: dup_x2
      // 2a4: dup_x2
      // 2a5: pop
      // 2a6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2a9: bipush 0
      // 2aa: swap
      // 2ab: aastore
      // 2ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47655 ]
      // 2af: lload 3
      // 2b0: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b5: astore 44
      // 2b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47656 ]
      // 2ba: lload 3
      // 2bb: invokedynamic x (JJ)Ldev/krypton/2l; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c0: astore 45
      // 2c2: fload 42
      // 2c4: fload 38
      // 2c6: fsub
      // 2c7: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 923 ]
      // 2ca: fsub
      // 2cb: f2d
      // 2cc: fload 43
      // 2ce: fload 38
      // 2d0: fsub
      // 2d1: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 924 ]
      // 2d4: fsub
      // 2d5: f2d
      // 2d6: fload 42
      // 2d8: fload 38
      // 2da: fadd
      // 2db: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 925 ]
      // 2de: fadd
      // 2df: f2d
      // 2e0: fload 43
      // 2e2: fload 38
      // 2e4: fadd
      // 2e5: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 926 ]
      // 2e8: fadd
      // 2e9: f2d
      // 2ea: fload 38
      // 2ec: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 927 ]
      // 2ef: fadd
      // 2f0: f2d
      // 2f1: fload 38
      // 2f3: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 928 ]
      // 2f6: fadd
      // 2f7: f2d
      // 2f8: fload 38
      // 2fa: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 929 ]
      // 2fd: fadd
      // 2fe: f2d
      // 2ff: lload 34
      // 301: dup2_x2
      // 302: pop2
      // 303: fload 38
      // 305: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 930 ]
      // 308: fadd
      // 309: f2d
      // 30a: aload 0
      // 30b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47657 ]
      // 30e: lload 3
      // 30f: invokedynamic ç (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 314: aload 44
      // 316: lload 16
      // 318: bipush 2
      // 319: anewarray 4
      // 31c: dup_x2
      // 31d: dup_x2
      // 31e: pop
      // 31f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 322: bipush 1
      // 323: swap
      // 324: aastore
      // 325: dup_x1
      // 326: swap
      // 327: bipush 0
      // 328: swap
      // 329: aastore
      // 32a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47658 ]
      // 32d: lload 3
      // 32e: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 333: lload 18
      // 335: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5602 ]
      // 338: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47659 ]
      // 33b: lload 3
      // 33c: lxor
      // 33d: invokedynamic m (IJ)I bsm=dev/krypton/9d.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 342: bipush 2
      // 343: anewarray 4
      // 346: dup_x1
      // 347: swap
      // 348: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 34b: bipush 1
      // 34c: swap
      // 34d: aastore
      // 34e: dup_x2
      // 34f: dup_x2
      // 350: pop
      // 351: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 354: bipush 0
      // 355: swap
      // 356: aastore
      // 357: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47660 ]
      // 35a: lload 3
      // 35b: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 360: aload 45
      // 362: aload 45
      // 364: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2678 ]
      // 367: bipush 0
      // 368: bipush 14
      // 36a: anewarray 4
      // 36d: dup_x1
      // 36e: swap
      // 36f: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 372: bipush 13
      // 374: swap
      // 375: aastore
      // 376: dup_x2
      // 377: dup_x2
      // 378: pop
      // 379: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 37c: bipush 12
      // 37e: swap
      // 37f: aastore
      // 380: dup_x1
      // 381: swap
      // 382: bipush 11
      // 384: swap
      // 385: aastore
      // 386: dup_x1
      // 387: swap
      // 388: bipush 10
      // 38a: swap
      // 38b: aastore
      // 38c: dup_x1
      // 38d: swap
      // 38e: bipush 9
      // 390: swap
      // 391: aastore
      // 392: dup_x2
      // 393: dup_x2
      // 394: pop
      // 395: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 398: bipush 8
      // 39a: swap
      // 39b: aastore
      // 39c: dup_x2
      // 39d: dup_x2
      // 39e: pop
      // 39f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3a2: bipush 7
      // 3a4: swap
      // 3a5: aastore
      // 3a6: dup_x2
      // 3a7: dup_x2
      // 3a8: pop
      // 3a9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3ac: bipush 6
      // 3ae: swap
      // 3af: aastore
      // 3b0: dup_x2
      // 3b1: dup_x2
      // 3b2: pop
      // 3b3: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3b6: bipush 5
      // 3b7: swap
      // 3b8: aastore
      // 3b9: dup_x2
      // 3ba: dup_x2
      // 3bb: pop
      // 3bc: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3bf: bipush 4
      // 3c0: swap
      // 3c1: aastore
      // 3c2: dup_x2
      // 3c3: dup_x2
      // 3c4: pop
      // 3c5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3c8: bipush 3
      // 3c9: swap
      // 3ca: aastore
      // 3cb: dup_x2
      // 3cc: dup_x2
      // 3cd: pop
      // 3ce: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3d1: bipush 2
      // 3d2: swap
      // 3d3: aastore
      // 3d4: dup_x2
      // 3d5: dup_x2
      // 3d6: pop
      // 3d7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3da: bipush 1
      // 3db: swap
      // 3dc: aastore
      // 3dd: dup_x2
      // 3de: dup_x2
      // 3df: pop
      // 3e0: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3e3: bipush 0
      // 3e4: swap
      // 3e5: aastore
      // 3e6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47661 ]
      // 3e9: lload 3
      // 3ea: invokedynamic Ä (Ljava/lang/Object;JJ)V bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ef: fload 42
      // 3f1: fload 38
      // 3f3: fsub
      // 3f4: f2d
      // 3f5: fload 43
      // 3f7: fload 38
      // 3f9: fsub
      // 3fa: f2d
      // 3fb: fload 42
      // 3fd: fload 38
      // 3ff: fadd
      // 400: f2d
      // 401: fload 43
      // 403: fload 38
      // 405: fadd
      // 406: f2d
      // 407: fload 38
      // 409: f2d
      // 40a: fload 38
      // 40c: f2d
      // 40d: fload 38
      // 40f: f2d
      // 410: lload 34
      // 412: dup2_x2
      // 413: pop2
      // 414: fload 38
      // 416: f2d
      // 417: aload 0
      // 418: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47662 ]
      // 41b: lload 3
      // 41c: invokedynamic ç (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 421: lload 6
      // 423: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5603 ]
      // 426: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47663 ]
      // 429: lload 3
      // 42a: lxor
      // 42b: invokedynamic m (IJ)I bsm=dev/krypton/9d.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 430: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5604 ]
      // 433: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47664 ]
      // 436: lload 3
      // 437: lxor
      // 438: invokedynamic m (IJ)I bsm=dev/krypton/9d.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5605 ]
      // 440: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47665 ]
      // 443: lload 3
      // 444: lxor
      // 445: invokedynamic m (IJ)I bsm=dev/krypton/9d.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44a: aload 0
      // 44b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47666 ]
      // 44e: lload 3
      // 44f: invokedynamic ç (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 454: lload 32
      // 456: bipush 1
      // 457: anewarray 4
      // 45a: dup_x2
      // 45b: dup_x2
      // 45c: pop
      // 45d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 460: bipush 0
      // 461: swap
      // 462: aastore
      // 463: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47667 ]
      // 466: lload 3
      // 467: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46c: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 931 ]
      // 46f: fmul
      // 470: f2i
      // 471: bipush 5
      // 472: anewarray 4
      // 475: dup_x1
      // 476: swap
      // 477: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 47a: bipush 4
      // 47b: swap
      // 47c: aastore
      // 47d: dup_x1
      // 47e: swap
      // 47f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 482: bipush 3
      // 483: swap
      // 484: aastore
      // 485: dup_x1
      // 486: swap
      // 487: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 48a: bipush 2
      // 48b: swap
      // 48c: aastore
      // 48d: dup_x1
      // 48e: swap
      // 48f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 492: bipush 1
      // 493: swap
      // 494: aastore
      // 495: dup_x2
      // 496: dup_x2
      // 497: pop
      // 498: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 49b: bipush 0
      // 49c: swap
      // 49d: aastore
      // 49e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47668 ]
      // 4a1: lload 3
      // 4a2: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a7: aload 45
      // 4a9: aload 45
      // 4ab: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2679 ]
      // 4ae: bipush 1
      // 4af: bipush 14
      // 4b1: anewarray 4
      // 4b4: dup_x1
      // 4b5: swap
      // 4b6: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 4b9: bipush 13
      // 4bb: swap
      // 4bc: aastore
      // 4bd: dup_x2
      // 4be: dup_x2
      // 4bf: pop
      // 4c0: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4c3: bipush 12
      // 4c5: swap
      // 4c6: aastore
      // 4c7: dup_x1
      // 4c8: swap
      // 4c9: bipush 11
      // 4cb: swap
      // 4cc: aastore
      // 4cd: dup_x1
      // 4ce: swap
      // 4cf: bipush 10
      // 4d1: swap
      // 4d2: aastore
      // 4d3: dup_x1
      // 4d4: swap
      // 4d5: bipush 9
      // 4d7: swap
      // 4d8: aastore
      // 4d9: dup_x2
      // 4da: dup_x2
      // 4db: pop
      // 4dc: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4df: bipush 8
      // 4e1: swap
      // 4e2: aastore
      // 4e3: dup_x2
      // 4e4: dup_x2
      // 4e5: pop
      // 4e6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4e9: bipush 7
      // 4eb: swap
      // 4ec: aastore
      // 4ed: dup_x2
      // 4ee: dup_x2
      // 4ef: pop
      // 4f0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4f3: bipush 6
      // 4f5: swap
      // 4f6: aastore
      // 4f7: dup_x2
      // 4f8: dup_x2
      // 4f9: pop
      // 4fa: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4fd: bipush 5
      // 4fe: swap
      // 4ff: aastore
      // 500: dup_x2
      // 501: dup_x2
      // 502: pop
      // 503: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 506: bipush 4
      // 507: swap
      // 508: aastore
      // 509: dup_x2
      // 50a: dup_x2
      // 50b: pop
      // 50c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 50f: bipush 3
      // 510: swap
      // 511: aastore
      // 512: dup_x2
      // 513: dup_x2
      // 514: pop
      // 515: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 518: bipush 2
      // 519: swap
      // 51a: aastore
      // 51b: dup_x2
      // 51c: dup_x2
      // 51d: pop
      // 51e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 521: bipush 1
      // 522: swap
      // 523: aastore
      // 524: dup_x2
      // 525: dup_x2
      // 526: pop
      // 527: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 52a: bipush 0
      // 52b: swap
      // 52c: aastore
      // 52d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47669 ]
      // 530: lload 3
      // 531: invokedynamic Ä (Ljava/lang/Object;JJ)V bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 536: fload 38
      // 538: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 932 ]
      // 53b: fmul
      // 53c: fstore 46
      // 53e: fload 42
      // 540: fload 46
      // 542: fsub
      // 543: f2i
      // 544: i2d
      // 545: lload 30
      // 547: dup2_x2
      // 548: pop2
      // 549: fload 43
      // 54b: f2i
      // 54c: i2d
      // 54d: fload 42
      // 54f: fload 46
      // 551: fadd
      // 552: f2i
      // 553: i2d
      // 554: fload 43
      // 556: f2i
      // 557: bipush 1
      // 558: iadd
      // 559: i2d
      // 55a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47670 ]
      // 55d: lload 3
      // 55e: invokedynamic x (JJ)Ldev/krypton/2l; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 563: lload 10
      // 565: bipush 1
      // 566: anewarray 4
      // 569: dup_x2
      // 56a: dup_x2
      // 56b: pop
      // 56c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 56f: bipush 0
      // 570: swap
      // 571: aastore
      // 572: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47671 ]
      // 575: lload 3
      // 576: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57b: bipush 6
      // 57d: anewarray 4
      // 580: dup_x1
      // 581: swap
      // 582: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 585: bipush 5
      // 586: swap
      // 587: aastore
      // 588: dup_x2
      // 589: dup_x2
      // 58a: pop
      // 58b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 58e: bipush 4
      // 58f: swap
      // 590: aastore
      // 591: dup_x2
      // 592: dup_x2
      // 593: pop
      // 594: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 597: bipush 3
      // 598: swap
      // 599: aastore
      // 59a: dup_x2
      // 59b: dup_x2
      // 59c: pop
      // 59d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5a0: bipush 2
      // 5a1: swap
      // 5a2: aastore
      // 5a3: dup_x2
      // 5a4: dup_x2
      // 5a5: pop
      // 5a6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5a9: bipush 1
      // 5aa: swap
      // 5ab: aastore
      // 5ac: dup_x2
      // 5ad: dup_x2
      // 5ae: pop
      // 5af: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5b2: bipush 0
      // 5b3: swap
      // 5b4: aastore
      // 5b5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47672 ]
      // 5b8: lload 3
      // 5b9: invokedynamic Ä (Ljava/lang/Object;JJ)V bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5be: fload 42
      // 5c0: f2i
      // 5c1: i2d
      // 5c2: lload 30
      // 5c4: dup2_x2
      // 5c5: pop2
      // 5c6: fload 43
      // 5c8: fload 46
      // 5ca: fsub
      // 5cb: f2i
      // 5cc: i2d
      // 5cd: fload 42
      // 5cf: f2i
      // 5d0: bipush 1
      // 5d1: iadd
      // 5d2: i2d
      // 5d3: fload 43
      // 5d5: fload 46
      // 5d7: fadd
      // 5d8: f2i
      // 5d9: i2d
      // 5da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47673 ]
      // 5dd: lload 3
      // 5de: invokedynamic x (JJ)Ldev/krypton/2l; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e3: lload 10
      // 5e5: bipush 1
      // 5e6: anewarray 4
      // 5e9: dup_x2
      // 5ea: dup_x2
      // 5eb: pop
      // 5ec: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5ef: bipush 0
      // 5f0: swap
      // 5f1: aastore
      // 5f2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47674 ]
      // 5f5: lload 3
      // 5f6: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5fb: bipush 6
      // 5fd: anewarray 4
      // 600: dup_x1
      // 601: swap
      // 602: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 605: bipush 5
      // 606: swap
      // 607: aastore
      // 608: dup_x2
      // 609: dup_x2
      // 60a: pop
      // 60b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 60e: bipush 4
      // 60f: swap
      // 610: aastore
      // 611: dup_x2
      // 612: dup_x2
      // 613: pop
      // 614: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 617: bipush 3
      // 618: swap
      // 619: aastore
      // 61a: dup_x2
      // 61b: dup_x2
      // 61c: pop
      // 61d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 620: bipush 2
      // 621: swap
      // 622: aastore
      // 623: dup_x2
      // 624: dup_x2
      // 625: pop
      // 626: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 629: bipush 1
      // 62a: swap
      // 62b: aastore
      // 62c: dup_x2
      // 62d: dup_x2
      // 62e: pop
      // 62f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 632: bipush 0
      // 633: swap
      // 634: aastore
      // 635: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47675 ]
      // 638: lload 3
      // 639: invokedynamic Ä (Ljava/lang/Object;JJ)V bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63e: bipush 1
      // 63f: istore 47
      // 641: iload 47
      // 643: bipush 2
      // 644: if_icmpgt 73b
      // 647: fload 38
      // 649: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 933 ]
      // 64c: fsub
      // 64d: iload 47
      // 64f: i2f
      // 650: fmul
      // 651: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 934 ]
      // 654: fdiv
      // 655: fstore 48
      // 657: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47676 ]
      // 65a: lload 3
      // 65b: lcmp
      // 65c: ifle 7e2
      // 65f: aload 36
      // 661: fload 42
      // 663: fload 48
      // 665: fsub
      // 666: f2d
      // 667: fload 43
      // 669: fload 48
      // 66b: fsub
      // 66c: f2d
      // 66d: fload 42
      // 66f: fload 48
      // 671: fadd
      // 672: f2d
      // 673: fload 43
      // 675: fload 48
      // 677: fadd
      // 678: f2d
      // 679: fload 48
      // 67b: f2d
      // 67c: fload 48
      // 67e: f2d
      // 67f: fload 48
      // 681: f2d
      // 682: lload 34
      // 684: dup2_x2
      // 685: pop2
      // 686: fload 48
      // 688: f2d
      // 689: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47677 ]
      // 68c: lload 3
      // 68d: invokedynamic x (JJ)Ldev/krypton/2l; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 692: aload 45
      // 694: aload 45
      // 696: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2680 ]
      // 699: bipush 0
      // 69a: bipush 14
      // 69c: anewarray 4
      // 69f: dup_x1
      // 6a0: swap
      // 6a1: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 6a4: bipush 13
      // 6a6: swap
      // 6a7: aastore
      // 6a8: dup_x2
      // 6a9: dup_x2
      // 6aa: pop
      // 6ab: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 6ae: bipush 12
      // 6b0: swap
      // 6b1: aastore
      // 6b2: dup_x1
      // 6b3: swap
      // 6b4: bipush 11
      // 6b6: swap
      // 6b7: aastore
      // 6b8: dup_x1
      // 6b9: swap
      // 6ba: bipush 10
      // 6bc: swap
      // 6bd: aastore
      // 6be: dup_x1
      // 6bf: swap
      // 6c0: bipush 9
      // 6c2: swap
      // 6c3: aastore
      // 6c4: dup_x2
      // 6c5: dup_x2
      // 6c6: pop
      // 6c7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 6ca: bipush 8
      // 6cc: swap
      // 6cd: aastore
      // 6ce: dup_x2
      // 6cf: dup_x2
      // 6d0: pop
      // 6d1: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 6d4: bipush 7
      // 6d6: swap
      // 6d7: aastore
      // 6d8: dup_x2
      // 6d9: dup_x2
      // 6da: pop
      // 6db: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6de: bipush 6
      // 6e0: swap
      // 6e1: aastore
      // 6e2: dup_x2
      // 6e3: dup_x2
      // 6e4: pop
      // 6e5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 6e8: bipush 5
      // 6e9: swap
      // 6ea: aastore
      // 6eb: dup_x2
      // 6ec: dup_x2
      // 6ed: pop
      // 6ee: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 6f1: bipush 4
      // 6f2: swap
      // 6f3: aastore
      // 6f4: dup_x2
      // 6f5: dup_x2
      // 6f6: pop
      // 6f7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 6fa: bipush 3
      // 6fb: swap
      // 6fc: aastore
      // 6fd: dup_x2
      // 6fe: dup_x2
      // 6ff: pop
      // 700: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 703: bipush 2
      // 704: swap
      // 705: aastore
      // 706: dup_x2
      // 707: dup_x2
      // 708: pop
      // 709: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 70c: bipush 1
      // 70d: swap
      // 70e: aastore
      // 70f: dup_x2
      // 710: dup_x2
      // 711: pop
      // 712: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 715: bipush 0
      // 716: swap
      // 717: aastore
      // 718: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47678 ]
      // 71b: lload 3
      // 71c: invokedynamic Ä (Ljava/lang/Object;JJ)V bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 721: ifnonnull 7e2
      // 724: iinc 47 1
      // 727: aload 36
      // 729: ifnull 641
      // 72c: lload 3
      // 72d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47679 ]
      // 730: lcmp
      // 731: ifge 65f
      // 734: goto 73b
      // 737: invokestatic dev/krypton/9d.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 73a: athrow
      // 73b: aload 0
      // 73c: lload 3
      // 73d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47680 ]
      // 740: lcmp
      // 741: ifgt 78f
      // 744: aload 36
      // 746: ifnonnull 840
      // 749: aload 37
      // 74b: fload 42
      // 74d: fload 43
      // 74f: fload 38
      // 751: aload 44
      // 753: lload 12
      // 755: bipush 6
      // 757: anewarray 4
      // 75a: dup_x2
      // 75b: dup_x2
      // 75c: pop
      // 75d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 760: bipush 5
      // 761: swap
      // 762: aastore
      // 763: dup_x1
      // 764: swap
      // 765: bipush 4
      // 766: swap
      // 767: aastore
      // 768: dup_x1
      // 769: swap
      // 76a: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 76d: bipush 3
      // 76e: swap
      // 76f: aastore
      // 770: dup_x1
      // 771: swap
      // 772: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 775: bipush 2
      // 776: swap
      // 777: aastore
      // 778: dup_x1
      // 779: swap
      // 77a: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 77d: bipush 1
      // 77e: swap
      // 77f: aastore
      // 780: dup_x1
      // 781: swap
      // 782: bipush 0
      // 783: swap
      // 784: aastore
      // 785: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47681 ]
      // 788: lload 3
      // 789: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78e: aload 0
      // 78f: aload 2
      // 790: aload 37
      // 792: fload 42
      // 794: lload 24
      // 796: fload 43
      // 798: fload 38
      // 79a: aload 44
      // 79c: bipush 7
      // 79e: anewarray 4
      // 7a1: dup_x1
      // 7a2: swap
      // 7a3: bipush 6
      // 7a5: swap
      // 7a6: aastore
      // 7a7: dup_x1
      // 7a8: swap
      // 7a9: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 7ac: bipush 5
      // 7ad: swap
      // 7ae: aastore
      // 7af: dup_x1
      // 7b0: swap
      // 7b1: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 7b4: bipush 4
      // 7b5: swap
      // 7b6: aastore
      // 7b7: dup_x2
      // 7b8: dup_x2
      // 7b9: pop
      // 7ba: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7bd: bipush 3
      // 7be: swap
      // 7bf: aastore
      // 7c0: dup_x1
      // 7c1: swap
      // 7c2: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 7c5: bipush 2
      // 7c6: swap
      // 7c7: aastore
      // 7c8: dup_x1
      // 7c9: swap
      // 7ca: bipush 1
      // 7cb: swap
      // 7cc: aastore
      // 7cd: dup_x1
      // 7ce: swap
      // 7cf: bipush 0
      // 7d0: swap
      // 7d1: aastore
      // 7d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47682 ]
      // 7d5: lload 3
      // 7d6: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7db: goto 7e2
      // 7de: invokestatic dev/krypton/9d.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7e1: athrow
      // 7e2: aload 0
      // 7e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47683 ]
      // 7e6: lload 3
      // 7e7: invokedynamic ç (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7ec: lload 14
      // 7ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47684 ]
      // 7f1: lload 3
      // 7f2: invokedynamic ò (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f7: lload 3
      // 7f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47685 ]
      // 7fb: lcmp
      // 7fc: ifgt 803
      // 7ff: ifeq 83f
      // 802: bipush 2
      // 803: lload 20
      // 805: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5606 ]
      // 808: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47686 ]
      // 80b: lload 3
      // 80c: lxor
      // 80d: invokedynamic m (IJ)I bsm=dev/krypton/9d.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 812: bipush 3
      // 813: anewarray 4
      // 816: dup_x1
      // 817: swap
      // 818: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 81b: bipush 2
      // 81c: swap
      // 81d: aastore
      // 81e: dup_x2
      // 81f: dup_x2
      // 820: pop
      // 821: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 824: bipush 1
      // 825: swap
      // 826: aastore
      // 827: dup_x1
      // 828: swap
      // 829: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 82c: bipush 0
      // 82d: swap
      // 82e: aastore
      // 82f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47687 ]
      // 832: lload 3
      // 833: invokedynamic Ä (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 838: goto 861
      // 83b: invokestatic dev/krypton/9d.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 83e: athrow
      // 83f: aload 0
      // 840: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47688 ]
      // 843: lload 3
      // 844: invokedynamic ç (Ljava/lang/Object;JJ)Ldev/krypton/4T; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 849: lload 22
      // 84b: bipush 1
      // 84c: anewarray 4
      // 84f: dup_x2
      // 850: dup_x2
      // 851: pop
      // 852: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 855: bipush 0
      // 856: swap
      // 857: aastore
      // 858: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47689 ]
      // 85b: lload 3
      // 85c: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 861: astore 47
      // 863: fload 42
      // 865: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 935 ]
      // 868: fsub
      // 869: f2d
      // 86a: fload 43
      // 86c: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 936 ]
      // 86f: fsub
      // 870: f2d
      // 871: fload 42
      // 873: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 937 ]
      // 876: fadd
      // 877: f2d
      // 878: fload 43
      // 87a: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 938 ]
      // 87d: fadd
      // 87e: f2d
      // 87f: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2681 ]
      // 882: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2682 ]
      // 885: lload 34
      // 887: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2683 ]
      // 88a: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2684 ]
      // 88d: aload 0
      // 88e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47690 ]
      // 891: lload 3
      // 892: invokedynamic ç (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 897: aload 47
      // 899: lload 16
      // 89b: bipush 2
      // 89c: anewarray 4
      // 89f: dup_x2
      // 8a0: dup_x2
      // 8a1: pop
      // 8a2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 8a5: bipush 1
      // 8a6: swap
      // 8a7: aastore
      // 8a8: dup_x1
      // 8a9: swap
      // 8aa: bipush 0
      // 8ab: swap
      // 8ac: aastore
      // 8ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47691 ]
      // 8b0: lload 3
      // 8b1: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b6: lload 18
      // 8b8: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5607 ]
      // 8bb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47692 ]
      // 8be: lload 3
      // 8bf: lxor
      // 8c0: invokedynamic m (IJ)I bsm=dev/krypton/9d.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c5: bipush 2
      // 8c6: anewarray 4
      // 8c9: dup_x1
      // 8ca: swap
      // 8cb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 8ce: bipush 1
      // 8cf: swap
      // 8d0: aastore
      // 8d1: dup_x2
      // 8d2: dup_x2
      // 8d3: pop
      // 8d4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 8d7: bipush 0
      // 8d8: swap
      // 8d9: aastore
      // 8da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47693 ]
      // 8dd: lload 3
      // 8de: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e3: aload 45
      // 8e5: aload 45
      // 8e7: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2685 ]
      // 8ea: bipush 0
      // 8eb: bipush 14
      // 8ed: anewarray 4
      // 8f0: dup_x1
      // 8f1: swap
      // 8f2: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 8f5: bipush 13
      // 8f7: swap
      // 8f8: aastore
      // 8f9: dup_x2
      // 8fa: dup_x2
      // 8fb: pop
      // 8fc: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 8ff: bipush 12
      // 901: swap
      // 902: aastore
      // 903: dup_x1
      // 904: swap
      // 905: bipush 11
      // 907: swap
      // 908: aastore
      // 909: dup_x1
      // 90a: swap
      // 90b: bipush 10
      // 90d: swap
      // 90e: aastore
      // 90f: dup_x1
      // 910: swap
      // 911: bipush 9
      // 913: swap
      // 914: aastore
      // 915: dup_x2
      // 916: dup_x2
      // 917: pop
      // 918: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 91b: bipush 8
      // 91d: swap
      // 91e: aastore
      // 91f: dup_x2
      // 920: dup_x2
      // 921: pop
      // 922: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 925: bipush 7
      // 927: swap
      // 928: aastore
      // 929: dup_x2
      // 92a: dup_x2
      // 92b: pop
      // 92c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 92f: bipush 6
      // 931: swap
      // 932: aastore
      // 933: dup_x2
      // 934: dup_x2
      // 935: pop
      // 936: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 939: bipush 5
      // 93a: swap
      // 93b: aastore
      // 93c: dup_x2
      // 93d: dup_x2
      // 93e: pop
      // 93f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 942: bipush 4
      // 943: swap
      // 944: aastore
      // 945: dup_x2
      // 946: dup_x2
      // 947: pop
      // 948: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 94b: bipush 3
      // 94c: swap
      // 94d: aastore
      // 94e: dup_x2
      // 94f: dup_x2
      // 950: pop
      // 951: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 954: bipush 2
      // 955: swap
      // 956: aastore
      // 957: dup_x2
      // 958: dup_x2
      // 959: pop
      // 95a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 95d: bipush 1
      // 95e: swap
      // 95f: aastore
      // 960: dup_x2
      // 961: dup_x2
      // 962: pop
      // 963: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 966: bipush 0
      // 967: swap
      // 968: aastore
      // 969: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47694 ]
      // 96c: lload 3
      // 96d: invokedynamic Ä (Ljava/lang/Object;JJ)V bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 972: fload 42
      // 974: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 939 ]
      // 977: fsub
      // 978: f2d
      // 979: fload 43
      // 97b: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 940 ]
      // 97e: fsub
      // 97f: f2d
      // 980: fload 42
      // 982: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 941 ]
      // 985: fadd
      // 986: f2d
      // 987: fload 43
      // 989: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 942 ]
      // 98c: fadd
      // 98d: f2d
      // 98e: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2686 ]
      // 991: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2687 ]
      // 994: lload 34
      // 996: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2688 ]
      // 999: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2689 ]
      // 99c: aload 47
      // 99e: aload 45
      // 9a0: aload 45
      // 9a2: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2690 ]
      // 9a5: bipush 0
      // 9a6: bipush 14
      // 9a8: anewarray 4
      // 9ab: dup_x1
      // 9ac: swap
      // 9ad: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 9b0: bipush 13
      // 9b2: swap
      // 9b3: aastore
      // 9b4: dup_x2
      // 9b5: dup_x2
      // 9b6: pop
      // 9b7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 9ba: bipush 12
      // 9bc: swap
      // 9bd: aastore
      // 9be: dup_x1
      // 9bf: swap
      // 9c0: bipush 11
      // 9c2: swap
      // 9c3: aastore
      // 9c4: dup_x1
      // 9c5: swap
      // 9c6: bipush 10
      // 9c8: swap
      // 9c9: aastore
      // 9ca: dup_x1
      // 9cb: swap
      // 9cc: bipush 9
      // 9ce: swap
      // 9cf: aastore
      // 9d0: dup_x2
      // 9d1: dup_x2
      // 9d2: pop
      // 9d3: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 9d6: bipush 8
      // 9d8: swap
      // 9d9: aastore
      // 9da: dup_x2
      // 9db: dup_x2
      // 9dc: pop
      // 9dd: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 9e0: bipush 7
      // 9e2: swap
      // 9e3: aastore
      // 9e4: dup_x2
      // 9e5: dup_x2
      // 9e6: pop
      // 9e7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9ea: bipush 6
      // 9ec: swap
      // 9ed: aastore
      // 9ee: dup_x2
      // 9ef: dup_x2
      // 9f0: pop
      // 9f1: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 9f4: bipush 5
      // 9f5: swap
      // 9f6: aastore
      // 9f7: dup_x2
      // 9f8: dup_x2
      // 9f9: pop
      // 9fa: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 9fd: bipush 4
      // 9fe: swap
      // 9ff: aastore
      // a00: dup_x2
      // a01: dup_x2
      // a02: pop
      // a03: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // a06: bipush 3
      // a07: swap
      // a08: aastore
      // a09: dup_x2
      // a0a: dup_x2
      // a0b: pop
      // a0c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // a0f: bipush 2
      // a10: swap
      // a11: aastore
      // a12: dup_x2
      // a13: dup_x2
      // a14: pop
      // a15: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // a18: bipush 1
      // a19: swap
      // a1a: aastore
      // a1b: dup_x2
      // a1c: dup_x2
      // a1d: pop
      // a1e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // a21: bipush 0
      // a22: swap
      // a23: aastore
      // a24: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47695 ]
      // a27: lload 3
      // a28: invokedynamic Ä (Ljava/lang/Object;JJ)V bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a2d: return
   }

   private void _/* $VF was: 7*/(Object[] var1) {
      float var6 = (Float)var1[3];
      2l var4 = (2l)var1[4];
      class_310 var7 = (class_310)var1[0];
      float var5 = (Float)var1[2];
      long var2 = (Long)var1[5];
      float var8 = (Float)var1[1];
      var2 = a ^ var2;
      long var9 = (var2 ^ (long)Constants.cl<"c",47696>()) & (long)Constants.cl<"c",47697>();
      long var11 = (var2 ^ (long)Constants.cl<"c",47698>()) & (long)Constants.cl<"c",47699>();
      long var13 = (var2 ^ (long)Constants.cl<"c",47700>()) & (long)Constants.cl<"c",47701>();
      long var15 = (var2 ^ (long)Constants.cl<"c",47702>()) & (long)Constants.cl<"c",47703>();
      2l var10000 = b<"ò">(b<"ç">(this, (long)Constants.cl<"c",47704>(), var2), new Object[]{var4, var11}, (long)Constants.cl<"c",47705>(), var2);
      Object[] var10004 = new Object[]{null, a<"m">((int)Constants.ci<"c",5608>(), (long)Constants.cl<"c",47706>() ^ var2)};
      var10004[0] = var13;
      2l var17 = b<"ò">(var10000, var10004, (long)Constants.cl<"c",47707>(), var2);
      b<"ò">(this, new Object[]{var15}, (long)Constants.cl<"c",47708>(), var2);
      float var18 = var6 - (float)Constants.cf<"c",943>();
      float var19 = b<"ò">(b<"ç">(var7, (long)Constants.cl<"c",47709>(), var2), (long)Constants.cl<"c",47710>(), var2);
      float var20 = (float)b<"Ä">(var19, (long)Constants.cl<"c",47711>(), var2);
      String var22 = (String)Constants.cs<"c",29456>();
      float var10001 = b<"ç">(this, (long)Constants.cl<"c",47712>(), var2);
      Object[] var10009 = new Object[]{null, null, null, null, null, null, var18, var17};
      var10009[5] = var5;
      var10009[4] = var8;
      var10009[3] = var9;
      var10009[2] = var20;
      var10009[1] = var10001;
      var10009[0] = var22;
      b<"Ä">(var10009, (long)Constants.cl<"c",47713>(), var2);
      String var23 = (String)Constants.cs<"c",29457>();
      var10001 = b<"ç">(this, (long)Constants.cl<"c",47714>(), var2);
      float var10002 = var20 + (float)Constants.cf<"c",944>();
      var10009 = new Object[]{null, null, null, null, null, null, var18, b<"x">((long)Constants.cl<"c",47715>(), var2)};
      var10009[5] = var5;
      var10009[4] = var8;
      var10009[3] = var9;
      var10009[2] = var10002;
      var10009[1] = var10001;
      var10009[0] = var23;
      b<"Ä">(var10009, (long)Constants.cl<"c",47716>(), var2);
      String var24 = (String)Constants.cs<"c",29458>();
      var10001 = b<"ç">(this, (long)Constants.cl<"c",47717>(), var2);
      var10002 = var20 - (float)Constants.cf<"c",945>();
      var10009 = new Object[]{null, null, null, null, null, null, var18, b<"x">((long)Constants.cl<"c",47718>(), var2)};
      var10009[5] = var5;
      var10009[4] = var8;
      var10009[3] = var9;
      var10009[2] = var10002;
      var10009[1] = var10001;
      var10009[0] = var24;
      b<"Ä">(var10009, (long)Constants.cl<"c",47719>(), var2);
      String var25 = (String)Constants.cs<"c",29459>();
      var10001 = b<"ç">(this, (long)Constants.cl<"c",47720>(), var2);
      var10002 = var20 + (float)Constants.cf<"c",946>();
      var10009 = new Object[]{null, null, null, null, null, null, var18, b<"x">((long)Constants.cl<"c",47721>(), var2)};
      var10009[5] = var5;
      var10009[4] = var8;
      var10009[3] = var9;
      var10009[2] = var10002;
      var10009[1] = var10001;
      var10009[0] = var25;
      b<"Ä">(var10009, (long)Constants.cl<"c",47722>(), var2);
   }

   private static void _/* $VF was: 5*/(Object[] var0) {
      float var9 = (Float)var0[5];
      long var2 = (Long)var0[3];
      2l var4 = (2l)var0[7];
      String var7 = (String)var0[0];
      float var6 = (Float)var0[2];
      float var5 = (Float)var0[4];
      float var8 = (Float)var0[6];
      float var1 = (Float)var0[1];
      var2 = a ^ var2;
      long var10 = (var2 ^ (long)Constants.cl<"c",47723>()) & (long)Constants.cl<"c",47724>();
      long var12 = (var2 ^ (long)Constants.cl<"c",47725>()) & (long)Constants.cl<"c",47726>();
      long var14 = (var2 ^ (long)Constants.cl<"c",47727>()) & (long)Constants.cl<"c",47728>();
      float var16 = var5 + (float)(b<"Ä">(var6, (long)Constants.cl<"c",47729>(), var2) * var8);
      float var17 = var9 + (float)(b<"Ä">(var6, (long)Constants.cl<"c",47730>(), var2) * var8);
      0M var10000 = b<"Ä">(new Object[]{var10}, (long)Constants.cl<"c",47731>(), var2);
      double var10002 = (int)(var16 - var1 / (float)Constants.cf<"c",947>());
      double var10003 = (int)(
         var17
            - b<"ò">(b<"Ä">(new Object[]{var10}, (long)Constants.cl<"c",47732>(), var2), new Object[]{var14}, (long)Constants.cl<"c",47733>(), var2)
               / (double)Constants.cd<"c",2691>()
      );
      Object[] var10008 = new Object[]{null, null, null, null, var4, false};
      var10008[3] = var12;
      var10008[2] = var10003;
      var10008[1] = var10002;
      var10008[0] = var7;
      b<"ò">(var10000, var10008, (long)Constants.cl<"c",47734>(), var2);
   }

   private void _/* $VF was: 9*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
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
      // 00b: pop
      // 00c: getstatic dev/krypton/9d.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47735 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47736 ]
      // 01b: land
      // 01c: lstore 4
      // 01e: dup2
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47737 ]
      // 022: lxor
      // 023: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47738 ]
      // 026: land
      // 027: lstore 6
      // 029: dup2
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47739 ]
      // 02d: lxor
      // 02e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47740 ]
      // 031: land
      // 032: lstore 8
      // 034: pop2
      // 035: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 038: astore 10
      // 03a: lload 6
      // 03c: bipush 1
      // 03d: anewarray 4
      // 040: dup_x2
      // 041: dup_x2
      // 042: pop
      // 043: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 046: bipush 0
      // 047: swap
      // 048: aastore
      // 049: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47741 ]
      // 04c: lload 2
      // 04d: invokedynamic Ä (Ljava/lang/Object;JJ)J bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: lstore 11
      // 054: aload 10
      // 056: ifnonnull 199
      // 059: aload 0
      // 05a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47742 ]
      // 05d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47743 ]
      // 060: lload 2
      // 061: lcmp
      // 062: ifle 158
      // 065: lload 2
      // 066: invokedynamic ç (Ljava/lang/Object;JJ)J bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: lload 11
      // 06d: lcmp
      // 06e: ifne 07d
      // 071: goto 078
      // 074: invokestatic dev/krypton/9d.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 077: athrow
      // 078: return
      // 079: invokestatic dev/krypton/9d.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 07c: athrow
      // 07d: aload 0
      // 07e: lload 11
      // 080: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47744 ]
      // 083: lload 2
      // 084: invokedynamic F (Ljava/lang/Object;JJJ)V bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: aload 0
      // 08a: lload 4
      // 08c: bipush 1
      // 08d: anewarray 4
      // 090: dup_x2
      // 091: dup_x2
      // 092: pop
      // 093: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 096: bipush 0
      // 097: swap
      // 098: aastore
      // 099: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47745 ]
      // 09c: lload 2
      // 09d: invokedynamic Ä (Ljava/lang/Object;JJ)Ldev/krypton/0M; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: lload 8
      // 0a4: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 29460 ]
      // 0a7: bipush 2
      // 0a8: anewarray 4
      // 0ab: dup_x1
      // 0ac: swap
      // 0ad: bipush 1
      // 0ae: swap
      // 0af: aastore
      // 0b0: dup_x2
      // 0b1: dup_x2
      // 0b2: pop
      // 0b3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b6: bipush 0
      // 0b7: swap
      // 0b8: aastore
      // 0b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47746 ]
      // 0bc: lload 2
      // 0bd: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: d2i
      // 0c3: i2f
      // 0c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47747 ]
      // 0c7: lload 2
      // 0c8: invokedynamic F (Ljava/lang/Object;FJJ)V bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: aload 0
      // 0ce: lload 4
      // 0d0: bipush 1
      // 0d1: anewarray 4
      // 0d4: dup_x2
      // 0d5: dup_x2
      // 0d6: pop
      // 0d7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0da: bipush 0
      // 0db: swap
      // 0dc: aastore
      // 0dd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47748 ]
      // 0e0: lload 2
      // 0e1: invokedynamic Ä (Ljava/lang/Object;JJ)Ldev/krypton/0M; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: lload 8
      // 0e8: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 29461 ]
      // 0eb: bipush 2
      // 0ec: anewarray 4
      // 0ef: dup_x1
      // 0f0: swap
      // 0f1: bipush 1
      // 0f2: swap
      // 0f3: aastore
      // 0f4: dup_x2
      // 0f5: dup_x2
      // 0f6: pop
      // 0f7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0fa: bipush 0
      // 0fb: swap
      // 0fc: aastore
      // 0fd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47749 ]
      // 100: lload 2
      // 101: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: d2i
      // 107: i2f
      // 108: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47750 ]
      // 10b: lload 2
      // 10c: invokedynamic F (Ljava/lang/Object;FJJ)V bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: aload 0
      // 112: lload 4
      // 114: bipush 1
      // 115: anewarray 4
      // 118: dup_x2
      // 119: dup_x2
      // 11a: pop
      // 11b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 11e: bipush 0
      // 11f: swap
      // 120: aastore
      // 121: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47751 ]
      // 124: lload 2
      // 125: invokedynamic Ä (Ljava/lang/Object;JJ)Ldev/krypton/0M; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: lload 8
      // 12c: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 29462 ]
      // 12f: bipush 2
      // 130: anewarray 4
      // 133: dup_x1
      // 134: swap
      // 135: bipush 1
      // 136: swap
      // 137: aastore
      // 138: dup_x2
      // 139: dup_x2
      // 13a: pop
      // 13b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 13e: bipush 0
      // 13f: swap
      // 140: aastore
      // 141: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47752 ]
      // 144: lload 2
      // 145: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: d2i
      // 14b: i2f
      // 14c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47753 ]
      // 14f: lload 2
      // 150: invokedynamic F (Ljava/lang/Object;FJJ)V bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: aload 0
      // 156: lload 4
      // 158: bipush 1
      // 159: anewarray 4
      // 15c: dup_x2
      // 15d: dup_x2
      // 15e: pop
      // 15f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 162: bipush 0
      // 163: swap
      // 164: aastore
      // 165: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47754 ]
      // 168: lload 2
      // 169: invokedynamic Ä (Ljava/lang/Object;JJ)Ldev/krypton/0M; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e: lload 8
      // 170: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 29463 ]
      // 173: bipush 2
      // 174: anewarray 4
      // 177: dup_x1
      // 178: swap
      // 179: bipush 1
      // 17a: swap
      // 17b: aastore
      // 17c: dup_x2
      // 17d: dup_x2
      // 17e: pop
      // 17f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 182: bipush 0
      // 183: swap
      // 184: aastore
      // 185: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47755 ]
      // 188: lload 2
      // 189: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e: d2i
      // 18f: i2f
      // 190: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47756 ]
      // 193: lload 2
      // 194: invokedynamic F (Ljava/lang/Object;FJJ)V bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 199: return
   }

   private void _/* $VF was: 2*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 5
      // 003: aaload
      // 004: checkcast java/lang/Float
      // 007: invokevirtual java/lang/Float.floatValue ()F
      // 00a: fstore 7
      // 00c: dup
      // 00d: bipush 1
      // 00e: aaload
      // 00f: checkcast net/minecraft/class_310
      // 012: astore 5
      // 014: dup
      // 015: bipush 3
      // 016: aaload
      // 017: checkcast java/lang/Long
      // 01a: invokevirtual java/lang/Long.longValue ()J
      // 01d: lstore 2
      // 01e: dup
      // 01f: bipush 0
      // 020: aaload
      // 021: checkcast net/minecraft/class_332
      // 024: astore 4
      // 026: dup
      // 027: bipush 6
      // 029: aaload
      // 02a: checkcast dev/krypton/2l
      // 02d: astore 8
      // 02f: dup
      // 030: bipush 2
      // 031: aaload
      // 032: checkcast java/lang/Float
      // 035: invokevirtual java/lang/Float.floatValue ()F
      // 038: fstore 6
      // 03a: dup
      // 03b: bipush 4
      // 03c: aaload
      // 03d: checkcast java/lang/Float
      // 040: invokevirtual java/lang/Float.floatValue ()F
      // 043: fstore 9
      // 045: pop
      // 046: getstatic dev/krypton/9d.a J
      // 049: lload 2
      // 04a: lxor
      // 04b: lstore 2
      // 04c: lload 2
      // 04d: dup2
      // 04e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47757 ]
      // 051: lxor
      // 052: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47758 ]
      // 055: land
      // 056: lstore 10
      // 058: dup2
      // 059: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47759 ]
      // 05c: lxor
      // 05d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47760 ]
      // 060: land
      // 061: lstore 12
      // 063: dup2
      // 064: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47761 ]
      // 067: lxor
      // 068: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47762 ]
      // 06b: land
      // 06c: lstore 14
      // 06e: dup2
      // 06f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47763 ]
      // 072: lxor
      // 073: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47764 ]
      // 076: land
      // 077: lstore 16
      // 079: pop2
      // 07a: aload 0
      // 07b: dup
      // 07c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47765 ]
      // 07f: lload 2
      // 080: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: bipush 1
      // 086: iadd
      // 087: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47766 ]
      // 08a: lload 2
      // 08b: invokedynamic F (Ljava/lang/Object;IJJ)V bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: aload 5
      // 092: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47767 ]
      // 095: lload 2
      // 096: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47768 ]
      // 09e: lload 2
      // 09f: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: astore 19
      // 0a6: aload 5
      // 0a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47769 ]
      // 0ab: lload 2
      // 0ac: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47770 ]
      // 0b4: lload 2
      // 0b5: invokedynamic ò (Ljava/lang/Object;JJ)F bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: f2d
      // 0bb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47771 ]
      // 0be: lload 2
      // 0bf: invokedynamic Ä (DJJ)D bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: dstore 20
      // 0c6: dload 20
      // 0c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47772 ]
      // 0cb: lload 2
      // 0cc: invokedynamic Ä (DJJ)D bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: dstore 22
      // 0d3: dload 20
      // 0d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47773 ]
      // 0d8: lload 2
      // 0d9: invokedynamic Ä (DJJ)D bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: dstore 24
      // 0e0: aload 0
      // 0e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47774 ]
      // 0e4: lload 2
      // 0e5: invokedynamic ç (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: lload 14
      // 0ec: bipush 1
      // 0ed: anewarray 4
      // 0f0: dup_x2
      // 0f1: dup_x2
      // 0f2: pop
      // 0f3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f6: bipush 0
      // 0f7: swap
      // 0f8: aastore
      // 0f9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47775 ]
      // 0fc: lload 2
      // 0fd: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: fstore 26
      // 104: fload 26
      // 106: f2d
      // 107: fload 26
      // 109: f2d
      // 10a: dmul
      // 10b: dstore 27
      // 10d: fload 7
      // 10f: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 948 ]
      // 112: fsub
      // 113: fload 26
      // 115: fdiv
      // 116: f2d
      // 117: dstore 29
      // 119: fload 7
      // 11b: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 949 ]
      // 11e: fsub
      // 11f: f2d
      // 120: dstore 31
      // 122: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 125: dload 31
      // 127: dload 31
      // 129: dmul
      // 12a: dstore 33
      // 12c: bipush 0
      // 12d: istore 35
      // 12f: aload 5
      // 131: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47776 ]
      // 134: lload 2
      // 135: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47777 ]
      // 13d: lload 2
      // 13e: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: astore 36
      // 145: bipush 0
      // 146: istore 37
      // 148: astore 18
      // 14a: iload 37
      // 14c: aload 36
      // 14e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47778 ]
      // 151: lload 2
      // 152: invokedynamic ò (Ljava/lang/Object;JJ)I bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157: if_icmpge 343
      // 15a: aload 36
      // 15c: iload 37
      // 15e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47779 ]
      // 161: lload 2
      // 162: invokedynamic ò (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167: checkcast net/minecraft/class_1657
      // 16a: astore 38
      // 16c: aload 18
      // 16e: ifnonnull 397
      // 171: aload 38
      // 173: aload 18
      // 175: ifnonnull 19d
      // 178: goto 17f
      // 17b: invokestatic dev/krypton/9d.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 17e: athrow
      // 17f: aload 5
      // 181: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47780 ]
      // 184: lload 2
      // 185: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: if_acmpne 19b
      // 18d: goto 194
      // 190: invokestatic dev/krypton/9d.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 193: athrow
      // 194: goto 33b
      // 197: invokestatic dev/krypton/9d.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 19a: athrow
      // 19b: aload 38
      // 19d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47781 ]
      // 1a0: lload 2
      // 1a1: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: astore 39
      // 1a8: aload 39
      // 1aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47782 ]
      // 1ad: lload 2
      // 1ae: invokedynamic ç (Ljava/lang/Object;JJ)D bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b3: aload 19
      // 1b5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47783 ]
      // 1b8: lload 2
      // 1b9: invokedynamic ç (Ljava/lang/Object;JJ)D bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be: dsub
      // 1bf: dstore 40
      // 1c1: aload 39
      // 1c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47784 ]
      // 1c6: lload 2
      // 1c7: invokedynamic ç (Ljava/lang/Object;JJ)D bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: aload 19
      // 1ce: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47785 ]
      // 1d1: lload 2
      // 1d2: invokedynamic ç (Ljava/lang/Object;JJ)D bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d7: dsub
      // 1d8: dstore 42
      // 1da: aload 39
      // 1dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47786 ]
      // 1df: lload 2
      // 1e0: invokedynamic ç (Ljava/lang/Object;JJ)D bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e5: aload 19
      // 1e7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47787 ]
      // 1ea: lload 2
      // 1eb: invokedynamic ç (Ljava/lang/Object;JJ)D bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f0: dsub
      // 1f1: dstore 44
      // 1f3: dload 40
      // 1f5: dload 40
      // 1f7: dmul
      // 1f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47788 ]
      // 1fb: lload 2
      // 1fc: lcmp
      // 1fd: iflt 211
      // 200: dload 42
      // 202: dload 42
      // 204: dmul
      // 205: dadd
      // 206: aload 18
      // 208: ifnonnull 247
      // 20b: dload 44
      // 20d: dload 44
      // 20f: dmul
      // 210: dadd
      // 211: dload 27
      // 213: dcmpl
      // 214: ifle 225
      // 217: goto 21e
      // 21a: invokestatic dev/krypton/9d.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 21d: athrow
      // 21e: goto 33b
      // 221: invokestatic dev/krypton/9d.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 224: athrow
      // 225: iinc 35 1
      // 228: aload 18
      // 22a: lload 2
      // 22b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47789 ]
      // 22e: lcmp
      // 22f: ifge 340
      // 232: ifnonnull 33e
      // 235: dload 40
      // 237: dload 22
      // 239: dmul
      // 23a: dload 44
      // 23c: dload 24
      // 23e: dmul
      // 23f: dadd
      // 240: goto 247
      // 243: invokestatic dev/krypton/9d.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 246: athrow
      // 247: dstore 46
      // 249: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47790 ]
      // 24c: dload 44
      // 24e: dload 22
      // 250: dmul
      // 251: dload 40
      // 253: dload 24
      // 255: dmul
      // 256: dsub
      // 257: dstore 48
      // 259: lload 2
      // 25a: aload 0
      // 25b: aload 38
      // 25d: fload 6
      // 25f: f2d
      // 260: dload 46
      // 262: dload 29
      // 264: dmul
      // 265: dsub
      // 266: d2f
      // 267: fload 9
      // 269: f2d
      // 26a: dload 48
      // 26c: dload 29
      // 26e: dmul
      // 26f: dsub
      // 270: d2f
      // 271: lload 16
      // 273: bipush 4
      // 274: anewarray 4
      // 277: dup_x2
      // 278: dup_x2
      // 279: pop
      // 27a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 27d: bipush 3
      // 27e: swap
      // 27f: aastore
      // 280: dup_x1
      // 281: swap
      // 282: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 285: bipush 2
      // 286: swap
      // 287: aastore
      // 288: dup_x1
      // 289: swap
      // 28a: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 28d: bipush 1
      // 28e: swap
      // 28f: aastore
      // 290: dup_x1
      // 291: swap
      // 292: bipush 0
      // 293: swap
      // 294: aastore
      // 295: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47791 ]
      // 298: lload 2
      // 299: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/0V; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29e: astore 50
      // 2a0: lcmp
      // 2a1: aload 50
      // 2a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47792 ]
      // 2a6: lload 2
      // 2a7: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ac: fload 6
      // 2ae: fsub
      // 2af: f2d
      // 2b0: dstore 51
      // 2b2: aload 50
      // 2b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47793 ]
      // 2b7: lload 2
      // 2b8: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bd: fload 9
      // 2bf: fsub
      // 2c0: f2d
      // 2c1: dstore 53
      // 2c3: iflt 334
      // 2c6: dload 51
      // 2c8: dload 51
      // 2ca: dmul
      // 2cb: dload 53
      // 2cd: dload 53
      // 2cf: dmul
      // 2d0: dadd
      // 2d1: dload 33
      // 2d3: dcmpg
      // 2d4: ifgt 33b
      // 2d7: aload 0
      // 2d8: aload 4
      // 2da: aload 5
      // 2dc: aload 38
      // 2de: aload 50
      // 2e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47794 ]
      // 2e3: lload 2
      // 2e4: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e9: aload 50
      // 2eb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47795 ]
      // 2ee: lload 2
      // 2ef: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f4: lload 10
      // 2f6: aload 8
      // 2f8: bipush 7
      // 2fa: anewarray 4
      // 2fd: dup_x1
      // 2fe: swap
      // 2ff: bipush 6
      // 301: swap
      // 302: aastore
      // 303: dup_x2
      // 304: dup_x2
      // 305: pop
      // 306: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 309: bipush 5
      // 30a: swap
      // 30b: aastore
      // 30c: dup_x1
      // 30d: swap
      // 30e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 311: bipush 4
      // 312: swap
      // 313: aastore
      // 314: dup_x1
      // 315: swap
      // 316: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 319: bipush 3
      // 31a: swap
      // 31b: aastore
      // 31c: dup_x1
      // 31d: swap
      // 31e: bipush 2
      // 31f: swap
      // 320: aastore
      // 321: dup_x1
      // 322: swap
      // 323: bipush 1
      // 324: swap
      // 325: aastore
      // 326: dup_x1
      // 327: swap
      // 328: bipush 0
      // 329: swap
      // 32a: aastore
      // 32b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47796 ]
      // 32e: lload 2
      // 32f: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 334: goto 33b
      // 337: invokestatic dev/krypton/9d.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 33a: athrow
      // 33b: iinc 37 1
      // 33e: aload 18
      // 340: ifnull 14a
      // 343: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47797 ]
      // 346: lload 2
      // 347: lcmp
      // 348: ifle 397
      // 34b: aload 0
      // 34c: aload 18
      // 34e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47798 ]
      // 351: lload 2
      // 352: lcmp
      // 353: iflt 38e
      // 356: ifnonnull 37f
      // 359: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47799 ]
      // 35c: lload 2
      // 35d: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 362: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47800 ]
      // 365: lload 2
      // 366: invokedynamic ò (Ljava/lang/Object;JJ)I bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36b: iload 35
      // 36d: if_icmple 397
      // 370: goto 377
      // 373: invokestatic dev/krypton/9d.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 376: athrow
      // 377: aload 0
      // 378: goto 37f
      // 37b: invokestatic dev/krypton/9d.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 37e: athrow
      // 37f: lload 12
      // 381: bipush 1
      // 382: anewarray 4
      // 385: dup_x2
      // 386: dup_x2
      // 387: pop
      // 388: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 38b: bipush 0
      // 38c: swap
      // 38d: aastore
      // 38e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47801 ]
      // 391: lload 2
      // 392: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 397: return
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private 0V _/* $VF was: 0*/(Object[] var1) {
      float var6 = (Float)var1[1];
      float var3 = (Float)var1[2];
      long var4 = (Long)var1[3];
      var4 = a ^ var4;
      0Z[] var7 = 7G.1();
      UUID var8 = b<"ò">((class_1657)var1[0], (long)Constants.cl<"c",47802>(), var4);
      0Z[] var10000 = var7;
      0V var9 = (0V)b<"ò">(b<"ç">(this, (long)Constants.cl<"c",47803>(), var4), var8, (long)Constants.cl<"c",47804>(), var4);

      label46: {
         label45: {
            label44: {
               label51: {
                  try {
                     if (var10000 != null) {
                        break label45;
                     }

                     var15 = var9;
                     if ((long)Constants.cl<"c",47805>() < var4) {
                        break label44;
                     }

                     if (var9 != null) {
                        break label51;
                     }
                  } catch (2Q var13) {
                     throw a(var13);
                  }

                  0V var16 = new 0V();
                  if (var4 > (long)Constants.cl<"c",47806>()) {
                     return var16;
                  }

                  var9 = var16;

                  try {
                     b<"F">(var9, var6, (long)Constants.cl<"c",47807>(), var4);
                     b<"F">(var9, var3, (long)Constants.cl<"c",47808>(), var4);
                     b<"ò">(b<"ç">(this, (long)Constants.cl<"c",47809>(), var4), var8, var9, (long)Constants.cl<"c",47810>(), var4);
                     if (var7 == null) {
                        break label46;
                     }
                  } catch (2Q var12) {
                     throw a(var12);
                  }
               }

               try {
                  var15 = var9;
               } catch (2Q var11) {
                  throw a(var11);
               }
            }

            try {
               double var10001 = (double)Constants.cd<"c",2692>();
               double var10002 = b<"ç">(var9, (long)Constants.cl<"c",47811>(), var4);
               Object[] var10005 = new Object[]{null, null, (double)var6};
               var10005[1] = var10002;
               var10005[0] = var10001;
               b<"F">(var15, (float)b<"Ä">(var10005, (long)Constants.cl<"c",47812>(), var4), (long)Constants.cl<"c",47813>(), var4);
            } catch (2Q var10) {
               throw a(var10);
            }
         }

         double var17 = (double)Constants.cd<"c",2693>();
         double var18 = b<"ç">(var9, (long)Constants.cl<"c",47814>(), var4);
         Object[] var19 = new Object[]{null, null, (double)var3};
         var19[1] = var18;
         var19[0] = var17;
         b<"F">(var9, (float)b<"Ä">(var19, (long)Constants.cl<"c",47815>(), var4), (long)Constants.cl<"c",47816>(), var4);
      }

      b<"F">(var9, b<"ç">(this, (long)Constants.cl<"c",47817>(), var4), (long)Constants.cl<"c",47818>(), var4);
      return var9;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private void _/* $VF was: 0*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      0Z[] var4 = 7G.1();
      Iterator var5 = b<"ò">(
         b<"ò">(b<"ç">(this, (long)Constants.cl<"c",47819>(), var2), (long)Constants.cl<"c",47820>(), var2), (long)Constants.cl<"c",47821>(), var2
      );

      label47:
      while (true) {
         Object var10000 = var5;
         long var10001 = (long)Constants.cl<"c",47822>();
         long var10002 = var2;

         while (b<"ò">(var10000, var10001, var10002)) {
            label36: {
               try {
                  var10000 = var5;
                  if (var2 < (long)Constants.cl<"c",47823>()) {
                     if (var4 != null) {
                        break label36;
                     }

                     var10001 = (long)Constants.cl<"c",47824>();
                     var10002 = var2;
                     if (var2 >= (long)Constants.cl<"c",47825>()) {
                        continue;
                     }

                     var10000 = b<"ò">(var5, var10001, var2);
                  }

                  if (b<"ç">((0V)var10000, (long)Constants.cl<"c",47826>(), var2) == b<"ç">(this, (long)Constants.cl<"c",47827>(), var2)) {
                     continue label47;
                  }
               } catch (2Q var6) {
                  throw a(var6);
               }

               var10000 = var5;
            }

            b<"ò">(var10000, (long)Constants.cl<"c",47828>(), var2);
            if (var4 == null) {
               continue label47;
            }
            break;
         }

         while ((long)Constants.cl<"c",47829>() <= var2) {
            if (var4 == null) {
               continue label47;
            }
         }

         return;
      }
   }

   private void _/* $VF was: 1*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast net/minecraft/class_332
      // 007: astore 2
      // 008: dup
      // 009: bipush 2
      // 00a: aaload
      // 00b: checkcast net/minecraft/class_1657
      // 00e: astore 7
      // 010: dup
      // 011: bipush 5
      // 012: aaload
      // 013: checkcast java/lang/Long
      // 016: invokevirtual java/lang/Long.longValue ()J
      // 019: lstore 3
      // 01a: dup
      // 01b: bipush 6
      // 01d: aaload
      // 01e: checkcast dev/krypton/2l
      // 021: astore 9
      // 023: dup
      // 024: bipush 3
      // 025: aaload
      // 026: checkcast java/lang/Float
      // 029: invokevirtual java/lang/Float.floatValue ()F
      // 02c: fstore 8
      // 02e: dup
      // 02f: bipush 1
      // 030: aaload
      // 031: checkcast net/minecraft/class_310
      // 034: astore 5
      // 036: dup
      // 037: bipush 4
      // 038: aaload
      // 039: checkcast java/lang/Float
      // 03c: invokevirtual java/lang/Float.floatValue ()F
      // 03f: fstore 6
      // 041: pop
      // 042: getstatic dev/krypton/9d.a J
      // 045: lload 3
      // 046: lxor
      // 047: lstore 3
      // 048: lload 3
      // 049: dup2
      // 04a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47830 ]
      // 04d: lxor
      // 04e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47831 ]
      // 051: land
      // 052: dup2
      // 053: bipush 16
      // 055: lushr
      // 056: lstore 10
      // 058: dup2
      // 059: bipush 48
      // 05b: lshl
      // 05c: bipush 48
      // 05e: lushr
      // 05f: l2i
      // 060: istore 12
      // 062: pop2
      // 063: dup2
      // 064: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47832 ]
      // 067: lxor
      // 068: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47833 ]
      // 06b: land
      // 06c: lstore 13
      // 06e: dup2
      // 06f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47834 ]
      // 072: lxor
      // 073: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47835 ]
      // 076: land
      // 077: lstore 15
      // 079: pop2
      // 07a: fload 8
      // 07c: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 950 ]
      // 07f: fsub
      // 080: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47836 ]
      // 083: lload 3
      // 084: invokedynamic Ä (FJJ)I bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: istore 18
      // 08b: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 08e: fload 6
      // 090: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 951 ]
      // 093: fsub
      // 094: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47837 ]
      // 097: lload 3
      // 098: invokedynamic Ä (FJJ)I bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: istore 19
      // 09f: astore 17
      // 0a1: aload 0
      // 0a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47838 ]
      // 0a5: lload 3
      // 0a6: invokedynamic ç (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: aload 9
      // 0ad: lload 13
      // 0af: bipush 2
      // 0b0: anewarray 4
      // 0b3: dup_x2
      // 0b4: dup_x2
      // 0b5: pop
      // 0b6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b9: bipush 1
      // 0ba: swap
      // 0bb: aastore
      // 0bc: dup_x1
      // 0bd: swap
      // 0be: bipush 0
      // 0bf: swap
      // 0c0: aastore
      // 0c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47839 ]
      // 0c4: lload 3
      // 0c5: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: lload 15
      // 0cc: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5609 ]
      // 0cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47840 ]
      // 0d2: lload 3
      // 0d3: lxor
      // 0d4: invokedynamic m (IJ)I bsm=dev/krypton/9d.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: bipush 2
      // 0da: anewarray 4
      // 0dd: dup_x1
      // 0de: swap
      // 0df: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0e2: bipush 1
      // 0e3: swap
      // 0e4: aastore
      // 0e5: dup_x2
      // 0e6: dup_x2
      // 0e7: pop
      // 0e8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0eb: bipush 0
      // 0ec: swap
      // 0ed: aastore
      // 0ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47841 ]
      // 0f1: lload 3
      // 0f2: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: iload 18
      // 0f9: bipush 2
      // 0fa: isub
      // 0fb: i2d
      // 0fc: iload 19
      // 0fe: bipush 2
      // 0ff: isub
      // 100: i2d
      // 101: lload 10
      // 103: dup2_x2
      // 104: pop2
      // 105: iload 18
      // 107: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5610 ]
      // 10a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47842 ]
      // 10d: lload 3
      // 10e: lxor
      // 10f: invokedynamic m (IJ)I bsm=dev/krypton/9d.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: iadd
      // 115: i2d
      // 116: iload 19
      // 118: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5611 ]
      // 11b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47843 ]
      // 11e: lload 3
      // 11f: lxor
      // 120: invokedynamic m (IJ)I bsm=dev/krypton/9d.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: iadd
      // 126: i2d
      // 127: iload 12
      // 129: i2s
      // 12a: dup_x2
      // 12b: pop
      // 12c: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2694 ]
      // 12f: bipush 8
      // 131: anewarray 4
      // 134: dup_x2
      // 135: dup_x2
      // 136: pop
      // 137: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 13a: bipush 7
      // 13c: swap
      // 13d: aastore
      // 13e: dup_x2
      // 13f: dup_x2
      // 140: pop
      // 141: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 144: bipush 6
      // 146: swap
      // 147: aastore
      // 148: dup_x1
      // 149: swap
      // 14a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 14d: bipush 5
      // 14e: swap
      // 14f: aastore
      // 150: dup_x2
      // 151: dup_x2
      // 152: pop
      // 153: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 156: bipush 4
      // 157: swap
      // 158: aastore
      // 159: dup_x2
      // 15a: dup_x2
      // 15b: pop
      // 15c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 15f: bipush 3
      // 160: swap
      // 161: aastore
      // 162: dup_x2
      // 163: dup_x2
      // 164: pop
      // 165: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 168: bipush 2
      // 169: swap
      // 16a: aastore
      // 16b: dup_x2
      // 16c: dup_x2
      // 16d: pop
      // 16e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 171: bipush 1
      // 172: swap
      // 173: aastore
      // 174: dup_x1
      // 175: swap
      // 176: bipush 0
      // 177: swap
      // 178: aastore
      // 179: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47844 ]
      // 17c: lload 3
      // 17d: invokedynamic Ä (Ljava/lang/Object;JJ)V bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47845 ]
      // 185: lload 3
      // 186: invokedynamic x (JJ)Ldev/krypton/2l; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18b: iload 18
      // 18d: bipush 1
      // 18e: isub
      // 18f: i2d
      // 190: iload 19
      // 192: bipush 1
      // 193: isub
      // 194: i2d
      // 195: lload 10
      // 197: dup2_x2
      // 198: pop2
      // 199: iload 18
      // 19b: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5612 ]
      // 19e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47846 ]
      // 1a1: lload 3
      // 1a2: lxor
      // 1a3: invokedynamic m (IJ)I bsm=dev/krypton/9d.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8: iadd
      // 1a9: i2d
      // 1aa: iload 19
      // 1ac: sipush 246
      // 1af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47847 ]
      // 1b2: lload 3
      // 1b3: lxor
      // 1b4: invokedynamic m (IJ)I bsm=dev/krypton/9d.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b9: iadd
      // 1ba: i2d
      // 1bb: iload 12
      // 1bd: i2s
      // 1be: dup_x2
      // 1bf: pop
      // 1c0: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2695 ]
      // 1c3: bipush 8
      // 1c5: anewarray 4
      // 1c8: dup_x2
      // 1c9: dup_x2
      // 1ca: pop
      // 1cb: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1ce: bipush 7
      // 1d0: swap
      // 1d1: aastore
      // 1d2: dup_x2
      // 1d3: dup_x2
      // 1d4: pop
      // 1d5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1d8: bipush 6
      // 1da: swap
      // 1db: aastore
      // 1dc: dup_x1
      // 1dd: swap
      // 1de: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1e1: bipush 5
      // 1e2: swap
      // 1e3: aastore
      // 1e4: dup_x2
      // 1e5: dup_x2
      // 1e6: pop
      // 1e7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1ea: bipush 4
      // 1eb: swap
      // 1ec: aastore
      // 1ed: dup_x2
      // 1ee: dup_x2
      // 1ef: pop
      // 1f0: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1f3: bipush 3
      // 1f4: swap
      // 1f5: aastore
      // 1f6: dup_x2
      // 1f7: dup_x2
      // 1f8: pop
      // 1f9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1fc: bipush 2
      // 1fd: swap
      // 1fe: aastore
      // 1ff: dup_x2
      // 200: dup_x2
      // 201: pop
      // 202: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 205: bipush 1
      // 206: swap
      // 207: aastore
      // 208: dup_x1
      // 209: swap
      // 20a: bipush 0
      // 20b: swap
      // 20c: aastore
      // 20d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47848 ]
      // 210: lload 3
      // 211: invokedynamic Ä (Ljava/lang/Object;JJ)V bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 216: aload 5
      // 218: aload 17
      // 21a: ifnonnull 23a
      // 21d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47849 ]
      // 220: lload 3
      // 221: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 226: ifnonnull 238
      // 229: goto 230
      // 22c: invokestatic dev/krypton/9d.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 22f: athrow
      // 230: aconst_null
      // 231: goto 257
      // 234: invokestatic dev/krypton/9d.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 237: athrow
      // 238: aload 5
      // 23a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47850 ]
      // 23d: lload 3
      // 23e: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 243: aload 7
      // 245: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47851 ]
      // 248: lload 3
      // 249: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/util/UUID; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47852 ]
      // 251: lload 3
      // 252: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_640; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 257: astore 20
      // 259: aload 20
      // 25b: aload 17
      // 25d: ifnonnull 26c
      // 260: ifnull 28a
      // 263: goto 26a
      // 266: invokestatic dev/krypton/9d.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 269: athrow
      // 26a: aload 20
      // 26c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47853 ]
      // 26f: lload 3
      // 270: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_8685; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 275: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47854 ]
      // 278: lload 3
      // 279: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_12079$class_12081; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47855 ]
      // 281: lload 3
      // 282: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_2960; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 287: goto 2b0
      // 28a: aload 7
      // 28c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47856 ]
      // 28f: lload 3
      // 290: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/util/UUID; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 295: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47857 ]
      // 298: lload 3
      // 299: invokedynamic Ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_8685; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47858 ]
      // 2a1: lload 3
      // 2a2: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_12079$class_12081; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47859 ]
      // 2aa: lload 3
      // 2ab: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_2960; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b0: astore 21
      // 2b2: aload 5
      // 2b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47860 ]
      // 2b7: lload 3
      // 2b8: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47861 ]
      // 2c0: lload 3
      // 2c1: invokedynamic ò (Ljava/lang/Object;JJ)I bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c6: i2d
      // 2c7: dstore 22
      // 2c9: aload 2
      // 2ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47862 ]
      // 2cd: lload 3
      // 2ce: invokedynamic ò (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47863 ]
      // 2d6: lload 3
      // 2d7: invokedynamic ò (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2dc: pop
      // 2dd: aload 2
      // 2de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47864 ]
      // 2e1: lload 3
      // 2e2: invokedynamic ò (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e7: iload 18
      // 2e9: i2d
      // 2ea: dload 22
      // 2ec: ddiv
      // 2ed: d2f
      // 2ee: iload 19
      // 2f0: i2d
      // 2f1: dload 22
      // 2f3: ddiv
      // 2f4: d2f
      // 2f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47865 ]
      // 2f8: lload 3
      // 2f9: invokedynamic ò (Ljava/lang/Object;FFJJ)Lorg/joml/Matrix3x2f; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fe: pop
      // 2ff: aload 2
      // 300: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47866 ]
      // 303: lload 3
      // 304: invokedynamic ò (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 309: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2696 ]
      // 30c: dload 22
      // 30e: ddiv
      // 30f: d2f
      // 310: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2697 ]
      // 313: dload 22
      // 315: ddiv
      // 316: d2f
      // 317: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47867 ]
      // 31a: lload 3
      // 31b: invokedynamic ò (Ljava/lang/Object;FFJJ)Lorg/joml/Matrix3x2f; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 320: pop
      // 321: aload 2
      // 322: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47868 ]
      // 325: lload 3
      // 326: invokedynamic x (JJ)Lcom/mojang/blaze3d/pipeline/RenderPipeline; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32b: aload 21
      // 32d: bipush 0
      // 32e: bipush 0
      // 32f: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 952 ]
      // 332: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 953 ]
      // 335: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5613 ]
      // 338: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47869 ]
      // 33b: lload 3
      // 33c: lxor
      // 33d: invokedynamic m (IJ)I bsm=dev/krypton/9d.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 342: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5614 ]
      // 345: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47870 ]
      // 348: lload 3
      // 349: lxor
      // 34a: invokedynamic m (IJ)I bsm=dev/krypton/9d.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5615 ]
      // 352: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47871 ]
      // 355: lload 3
      // 356: lxor
      // 357: invokedynamic m (IJ)I bsm=dev/krypton/9d.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5616 ]
      // 35f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47872 ]
      // 362: lload 3
      // 363: lxor
      // 364: invokedynamic m (IJ)I bsm=dev/krypton/9d.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 369: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5617 ]
      // 36c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47873 ]
      // 36f: lload 3
      // 370: lxor
      // 371: invokedynamic m (IJ)I bsm=dev/krypton/9d.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 376: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5618 ]
      // 379: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47874 ]
      // 37c: lload 3
      // 37d: lxor
      // 37e: invokedynamic m (IJ)I bsm=dev/krypton/9d.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 383: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47875 ]
      // 386: lload 3
      // 387: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIFFIIIIIIJJ)V bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38c: aload 2
      // 38d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47876 ]
      // 390: lload 3
      // 391: invokedynamic x (JJ)Lcom/mojang/blaze3d/pipeline/RenderPipeline; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 396: aload 21
      // 398: bipush 0
      // 399: bipush 0
      // 39a: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 954 ]
      // 39d: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 955 ]
      // 3a0: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5619 ]
      // 3a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47877 ]
      // 3a6: lload 3
      // 3a7: lxor
      // 3a8: invokedynamic m (IJ)I bsm=dev/krypton/9d.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ad: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5620 ]
      // 3b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47878 ]
      // 3b3: lload 3
      // 3b4: lxor
      // 3b5: invokedynamic m (IJ)I bsm=dev/krypton/9d.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ba: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5621 ]
      // 3bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47879 ]
      // 3c0: lload 3
      // 3c1: lxor
      // 3c2: invokedynamic m (IJ)I bsm=dev/krypton/9d.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c7: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5622 ]
      // 3ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47880 ]
      // 3cd: lload 3
      // 3ce: lxor
      // 3cf: invokedynamic m (IJ)I bsm=dev/krypton/9d.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d4: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5623 ]
      // 3d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47881 ]
      // 3da: lload 3
      // 3db: lxor
      // 3dc: invokedynamic m (IJ)I bsm=dev/krypton/9d.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e1: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5624 ]
      // 3e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47882 ]
      // 3e7: lload 3
      // 3e8: lxor
      // 3e9: invokedynamic m (IJ)I bsm=dev/krypton/9d.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47883 ]
      // 3f1: lload 3
      // 3f2: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIFFIIIIIIJJ)V bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f7: aload 2
      // 3f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47884 ]
      // 3fb: lload 3
      // 3fc: invokedynamic ò (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 401: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47885 ]
      // 404: lload 3
      // 405: invokedynamic ò (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=dev/krypton/9d.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40a: pop
      // 40b: return
   }

   static {
      long var19 = a ^ 82149780387572L;
      long var21 = (var19 ^ -7059356659711809181L) & 7000064795133344621L;
      a();
      Cipher var16;
      Cipher var10000 = var16 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var19 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var17 = 1; var17 < 8; var17++) {
         var10003[var17] = (byte)(var19 << var17 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var18 = var16.doFinal("Îæx¢Ü\u001cÇ\u008b".getBytes("ISO-8859-1"));
      String var31 = a(var18).intern();
      int var10001 = -1;
      b = var31;
      e = new HashMap(13);
      Cipher var5;
      var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var19 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var6 = 1; var6 < 8; var6++) {
         var10003[var6] = (byte)(var19 << var6 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var11 = new long[25];
      int var8 = 0;
      String var9 = "ê6Þ\b) ±nga\u0084£\f:6ª¥ò\u000eé~R\u0085\u000b\u007f\u001e©\u0004Ø\u0007¼\u000b¦,ÅÉçýô¿\u0007§.íÙ\u000eQ«\u0080K\u0082ê8ºö\"n\u0016\u0013|Ïz¶U/]*B\u001cN¥Âüèð\u0007íÀ\u000fÒ\u0081S¾?Å£¾-F\f\u0016<fn®\u009fZeæHÔõ\r^²\u0096ãó\u001fÆs\u0090\u009awa)B¨\u0090ý»ëCå_}á¥KXdk\u001a\\©_¶É`\f÷ÕÚwÝ\u0005\u001cT\u0006L#\u008býÙäÀ\u0086\"UòP~þ!\u0019¥#u¦Ä#0ÓôØp´¼ð¹\u0091ìoê";
      int var10 = "ê6Þ\b) ±nga\u0084£\f:6ª¥ò\u000eé~R\u0085\u000b\u007f\u001e©\u0004Ø\u0007¼\u000b¦,ÅÉçýô¿\u0007§.íÙ\u000eQ«\u0080K\u0082ê8ºö\"n\u0016\u0013|Ïz¶U/]*B\u001cN¥Âüèð\u0007íÀ\u000fÒ\u0081S¾?Å£¾-F\f\u0016<fn®\u009fZeæHÔõ\r^²\u0096ãó\u001fÆs\u0090\u009awa)B¨\u0090ý»ëCå_}á¥KXdk\u001a\\©_¶É`\f÷ÕÚwÝ\u0005\u001cT\u0006L#\u008býÙäÀ\u0086\"UòP~þ!\u0019¥#u¦Ä#0ÓôØp´¼ð¹\u0091ìoê"
         .length();
      byte var7 = 0;

      label39:
      while (true) {
         var10001 = var7;
         var7 += 8;
         byte[] var12 = var9.substring(var10001, var7).getBytes("ISO-8859-1");
         long[] var25 = var11;
         var10001 = var8++;
         long var33 = (var12[0] & 255L) << 56
            | (var12[1] & 255L) << 48
            | (var12[2] & 255L) << 40
            | (var12[3] & 255L) << 32
            | (var12[4] & 255L) << 24
            | (var12[5] & 255L) << 16
            | (var12[6] & 255L) << 8
            | var12[7] & 255L;
         byte var38 = -1;

         while (true) {
            long var13 = var33;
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
            long var41 = (var15[0] & 255L) << 56
               | (var15[1] & 255L) << 48
               | (var15[2] & 255L) << 40
               | (var15[3] & 255L) << 32
               | (var15[4] & 255L) << 24
               | (var15[5] & 255L) << 16
               | (var15[6] & 255L) << 8
               | var15[7] & 255L;
            switch (var38) {
               case 0:
                  var25[var10001] = var41;
                  if (var7 >= var10) {
                     c = var11;
                     d = new Integer[25];
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var19 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var19 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = -366698433699168845L;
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
                     long var36 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     byte var30 = -1;
                     f = var36;
                     4b = new 2l(
                        a<"m">(27910, 5862776745600287358L ^ var19),
                        a<"m">(14106, 4530222666134345824L ^ var19),
                        a<"m">(14106, 4530222666134345824L ^ var19),
                        a<"m">(13279, 4211416468371102880L ^ var19),
                        var21
                     );
                     4v = new 2l(
                        a<"m">(14106, 4530222666134345824L ^ var19),
                        a<"m">(14106, 4530222666134345824L ^ var19),
                        a<"m">(14106, 4530222666134345824L ^ var19),
                        a<"m">(7084, 9221135438502294724L ^ var19),
                        var21
                     );
                     2 = new 2l(
                        a<"m">(14106, 4530222666134345824L ^ var19),
                        a<"m">(14106, 4530222666134345824L ^ var19),
                        a<"m">(14106, 4530222666134345824L ^ var19),
                        a<"m">(32399, 1385494731867034099L ^ var19),
                        var21
                     );
                     4G = new 2l(
                        a<"m">(16030, 5099224255458857454L ^ var19),
                        a<"m">(6506, 2848422292003845636L ^ var19),
                        a<"m">(1475, 7984541955062000308L ^ var19),
                        a<"m">(10032, 8835737337803458629L ^ var19),
                        var21
                     );
                     return;
                  }
                  break;
               default:
                  var25[var10001] = var41;
                  if (var7 < var10) {
                     continue label39;
                  }

                  var9 = "òõÞ\u001aáÏãb|ù\u000f\u0080\u0007\u0000µ\u008f";
                  var10 = "òõÞ\u001aáÏãb|ù\u000f\u0080\u0007\u0000µ\u008f".length();
                  var7 = 0;
            }

            byte var29 = var7;
            var7 += 8;
            var12 = var9.substring(var29, var7).getBytes("ISO-8859-1");
            var25 = var11;
            var10001 = var8++;
            var33 = (var12[0] & 255L) << 56
               | (var12[1] & 255L) << 48
               | (var12[2] & 255L) << 40
               | (var12[3] & 255L) << 32
               | (var12[4] & 255L) << 24
               | (var12[5] & 255L) << 16
               | (var12[6] & 255L) << 8
               | var12[7] & 255L;
            var38 = 0;
         }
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
         if ((var5 = (int)Constants.ci<"c",5625>() & var0[var4]) < 192) {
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",47886>()) ^ (int)Constants.ci<"c",5626>();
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
                  Cipher.getInstance((String)Constants.cs<"c",29464>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",29465>()),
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
            throw new RuntimeException((String)Constants.cs<"c",29466>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",5627>()) << 24
            | (var10[5] & (int)Constants.ci<"c",5628>()) << 16
            | (var10[6] & (int)Constants.ci<"c",5629>()) << 8
            | var10[7] & (int)Constants.ci<"c",5630>();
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
            (String)Constants.cs<"c",29467>() + (String)Constants.cs<"c",29468>() + var1 + (String)Constants.cs<"c",29469>() + var2.toString(), var5
         );
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (h[var4] != null) {
         return var4;
      } else {
         Object var5 = g[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 20;
               case 1 -> 62;
               case 2 -> 45;
               case 3 -> 0;
               case 4 -> 10;
               case 5 -> 32;
               case 6 -> 7;
               case 7 -> 61;
               case 8 -> 12;
               case 9 -> 2;
               case 10 -> 56;
               case 11 -> 17;
               case 12 -> 49;
               case 13 -> 37;
               case 14 -> 15;
               case 15 -> 58;
               case 16 -> 35;
               case 17 -> 63;
               case 18 -> 46;
               case 19 -> 31;
               case 20 -> 13;
               case 21 -> 50;
               case 22 -> 51;
               case 23 -> 57;
               case 24 -> 27;
               case 25 -> 29;
               case 26 -> 25;
               case 27 -> 54;
               case 28 -> 39;
               case 29 -> 16;
               case 30 -> 4;
               case 31 -> 24;
               case 32 -> 1;
               case 33 -> 53;
               case 34 -> 36;
               case 35 -> 23;
               case 36 -> 34;
               case 37 -> 48;
               case 38 -> 33;
               case 39 -> 14;
               case 40 -> 47;
               case 41 -> 22;
               case 42 -> 55;
               case 43 -> 19;
               case 44 -> 40;
               case 45 -> 41;
               case 46 -> 11;
               case 47 -> 60;
               case 48 -> 28;
               case 49 -> 38;
               case 50 -> 52;
               case 51 -> 18;
               case 52 -> 8;
               case 53 -> 3;
               case 54 -> 21;
               case 55 -> 44;
               case 56 -> 43;
               case 57 -> 6;
               case 58 -> 26;
               case 59 -> 9;
               case 60 -> 5;
               case 61 -> 42;
               case 62 -> 59;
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

            h[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      Object[] var10000 = g;
      g[0] = (String)Constants.cs<"c",29470>();
      var10000[1] = float.class;
      h[1] = (String)Constants.cs<"c",29471>();
      var10000[2] = (String)Constants.cs<"c",29472>();
      var10000[3] = void.class;
      h[3] = (String)Constants.cs<"c",29473>();
      var10000[4] = (String)Constants.cs<"c",29474>();
      var10000[5] = (String)Constants.cs<"c",29475>();
      var10000[6] = (String)Constants.cs<"c",29476>();
      var10000[7] = (String)Constants.cs<"c",29477>();
      var10000[8] = (String)Constants.cs<"c",29478>();
      var10000[9] = (String)Constants.cs<"c",29479>();
      var10000[10] = (String)Constants.cs<"c",29480>();
      var10000[11] = double.class;
      h[11] = (String)Constants.cs<"c",29481>();
      var10000[12] = (String)Constants.cs<"c",29482>();
      var10000[13] = (String)Constants.cs<"c",29483>();
      var10000[14] = (String)Constants.cs<"c",29484>();
      var10000[15] = (String)Constants.cs<"c",29485>();
      var10000[16] = (String)Constants.cs<"c",29486>();
      var10000[17] = int.class;
      h[17] = (String)Constants.cs<"c",29487>();
      var10000[18] = (String)Constants.cs<"c",29488>();
      var10000[19] = (String)Constants.cs<"c",29489>();
      var10000[20] = long.class;
      h[20] = (String)Constants.cs<"c",29490>();
      var10000[21] = (String)Constants.cs<"c",29491>();
      var10000[22] = (String)Constants.cs<"c",29492>();
      var10000[23] = (String)Constants.cs<"c",29493>();
      var10000[24] = (String)Constants.cs<"c",29494>();
      var10000[25] = (String)Constants.cs<"c",29495>();
      var10000[26] = (String)Constants.cs<"c",29496>();
      var10000[27] = (String)Constants.cs<"c",29497>();
      var10000[28] = (String)Constants.cs<"c",29498>();
      var10000[29] = (String)Constants.cs<"c",29499>();
      var10000[30] = (String)Constants.cs<"c",29500>();
      var10000[31] = (String)Constants.cs<"c",29501>();
      var10000[32] = (String)Constants.cs<"c",29502>();
      var10000[33] = (String)Constants.cs<"c",29503>();
      var10000[34] = (String)Constants.cs<"c",29504>();
      var10000[35] = (String)Constants.cs<"c",29505>();
      var10000[36] = (String)Constants.cs<"c",29506>();
      var10000[37] = (String)Constants.cs<"c",29507>();
      var10000[38] = (String)Constants.cs<"c",29508>();
      var10000[39] = (String)Constants.cs<"c",29509>();
      var10000[40] = (String)Constants.cs<"c",29510>();
      var10000[41] = (String)Constants.cs<"c",29511>();
      var10000[42] = (String)Constants.cs<"c",29512>();
      var10000[43] = (String)Constants.cs<"c",29513>();
      var10000[44] = (String)Constants.cs<"c",29514>();
      var10000[45] = (String)Constants.cs<"c",29515>();
      var10000[46] = (String)Constants.cs<"c",29516>();
      var10000[47] = (String)Constants.cs<"c",29517>();
      var10000[48] = (String)Constants.cs<"c",29518>();
      var10000[49] = (String)Constants.cs<"c",29519>();
      var10000[50] = (String)Constants.cs<"c",29520>();
      var10000[51] = (String)Constants.cs<"c",29521>();
      var10000[52] = (String)Constants.cs<"c",29522>();
      var10000[53] = (String)Constants.cs<"c",29523>();
      var10000[54] = (String)Constants.cs<"c",29524>();
      var10000[55] = (String)Constants.cs<"c",29525>();
      var10000[56] = (String)Constants.cs<"c",29526>();
      var10000[57] = (String)Constants.cs<"c",29527>();
      var10000[58] = boolean.class;
      h[58] = (String)Constants.cs<"c",29528>();
      var10000[59] = (String)Constants.cs<"c",29529>();
      var10000[60] = (String)Constants.cs<"c",29530>();
      var10000[61] = (String)Constants.cs<"c",29531>();
      var10000[62] = (String)Constants.cs<"c",29532>();
      var10000[63] = (String)Constants.cs<"c",29533>();
      var10000[64] = (String)Constants.cs<"c",29534>();
      var10000[65] = (String)Constants.cs<"c",29535>();
      var10000[66] = (String)Constants.cs<"c",29536>();
      var10000[67] = (String)Constants.cs<"c",29537>();
      var10000[68] = (String)Constants.cs<"c",29538>();
      var10000[69] = (String)Constants.cs<"c",29539>();
      var10000[70] = (String)Constants.cs<"c",29540>();
      var10000[71] = (String)Constants.cs<"c",29541>();
      var10000[72] = (String)Constants.cs<"c",29542>();
      var10000[73] = (String)Constants.cs<"c",29543>();
      var10000[74] = (String)Constants.cs<"c",29544>();
      var10000[75] = (String)Constants.cs<"c",29545>();
      var10000[76] = (String)Constants.cs<"c",29546>();
      var10000[77] = (String)Constants.cs<"c",29547>();
      var10000[78] = (String)Constants.cs<"c",29548>();
      var10000[79] = (String)Constants.cs<"c",29549>();
      var10000[80] = (String)Constants.cs<"c",29550>();
      var10000[81] = (String)Constants.cs<"c",29551>();
      var10000[82] = (String)Constants.cs<"c",29552>();
      var10000[83] = (String)Constants.cs<"c",29553>();
      var10000[84] = (String)Constants.cs<"c",29554>();
      var10000[85] = (String)Constants.cs<"c",29555>();
      var10000[86] = (String)Constants.cs<"c",29556>();
      var10000[87] = (String)Constants.cs<"c",29557>();
      var10000[88] = (String)Constants.cs<"c",29558>();
      var10000[89] = (String)Constants.cs<"c",29559>();
      var10000[90] = (String)Constants.cs<"c",29560>();
      var10000[91] = (String)Constants.cs<"c",29561>();
      var10000[92] = (String)Constants.cs<"c",29562>();
      var10000[93] = (String)Constants.cs<"c",29563>();
      var10000[94] = (String)Constants.cs<"c",29564>();
      var10000[95] = (String)Constants.cs<"c",29565>();
      var10000[96] = (String)Constants.cs<"c",29566>();
      var10000[97] = (String)Constants.cs<"c",29567>();
      var10000[98] = (String)Constants.cs<"c",29568>();
      var10000[99] = (String)Constants.cs<"c",29569>();
      var10000[100] = (String)Constants.cs<"c",29570>();
      var10000[101] = (String)Constants.cs<"c",29571>();
      var10000[102] = (String)Constants.cs<"c",29572>();
      var10000[103] = (String)Constants.cs<"c",29573>();
      var10000[104] = (String)Constants.cs<"c",29574>();
      var10000[105] = (String)Constants.cs<"c",29575>();
      var10000[106] = (String)Constants.cs<"c",29576>();
      var10000[107] = (String)Constants.cs<"c",29577>();
      var10000[108] = (String)Constants.cs<"c",29578>();
      var10000[109] = (String)Constants.cs<"c",29579>();
      var10000[110] = (String)Constants.cs<"c",29580>();
      var10000[111] = (String)Constants.cs<"c",29581>();
      var10000[112] = (String)Constants.cs<"c",29582>();
      var10000[113] = (String)Constants.cs<"c",29583>();
      var10000[114] = (String)Constants.cs<"c",29584>();
      var10000[115] = (String)Constants.cs<"c",29585>();
      var10000[116] = (String)Constants.cs<"c",29586>();
      var10000[117] = (String)Constants.cs<"c",29587>();
      var10000[118] = (String)Constants.cs<"c",29588>();
      var10000[119] = (String)Constants.cs<"c",29589>();
      var10000[120] = (String)Constants.cs<"c",29590>();
      var10000[121] = (String)Constants.cs<"c",29591>();
      var10000[122] = (String)Constants.cs<"c",29592>();
      var10000[123] = (String)Constants.cs<"c",29593>();
      var10000[124] = (String)Constants.cs<"c",29594>();
      var10000[125] = (String)Constants.cs<"c",29595>();
      var10000[126] = (String)Constants.cs<"c",29596>();
      var10000[127] = (String)Constants.cs<"c",29597>();
      var10000[128] = (String)Constants.cs<"c",29598>();
      var10000[129] = (String)Constants.cs<"c",29599>();
      var10000[130] = (String)Constants.cs<"c",29600>();
      var10000[131] = (String)Constants.cs<"c",29601>();
      var10000[132] = (String)Constants.cs<"c",29602>();
      var10000[133] = (String)Constants.cs<"c",29603>();
      var10000[134] = (String)Constants.cs<"c",29604>();
      var10000[135] = (String)Constants.cs<"c",29605>();
      var10000[136] = (String)Constants.cs<"c",29606>();
      var10000[137] = (String)Constants.cs<"c",29607>();
      var10000[138] = (String)Constants.cs<"c",29608>();
      var10000[139] = (String)Constants.cs<"c",29609>();
      var10000[140] = (String)Constants.cs<"c",29610>();
      var10000[141] = (String)Constants.cs<"c",29611>();
      var10000[142] = (String)Constants.cs<"c",29612>();
      var10000[143] = (String)Constants.cs<"c",29613>();
      var10000[144] = (String)Constants.cs<"c",29614>();
      var10000[145] = (String)Constants.cs<"c",29615>();
      var10000[146] = (String)Constants.cs<"c",29616>();
      var10000[147] = (String)Constants.cs<"c",29617>();
      var10000[148] = (String)Constants.cs<"c",29618>();
      var10000[149] = (String)Constants.cs<"c",29619>();
      var10000[150] = (String)Constants.cs<"c",29620>();
      var10000[151] = (String)Constants.cs<"c",29621>();
      var10000[152] = (String)Constants.cs<"c",29622>();
      var10000[153] = (String)Constants.cs<"c",29623>();
      var10000[154] = (String)Constants.cs<"c",29624>();
      var10000[155] = (String)Constants.cs<"c",29625>();
      var10000[156] = (String)Constants.cs<"c",29626>();
      var10000[157] = (String)Constants.cs<"c",29627>();
      var10000[158] = (String)Constants.cs<"c",29628>();
      var10000[159] = (String)Constants.cs<"c",29629>();
      var10000[160] = (String)Constants.cs<"c",29630>();
      var10000[161] = (String)Constants.cs<"c",29631>();
      var10000[162] = (String)Constants.cs<"c",29632>();
      var10000[163] = (String)Constants.cs<"c",29633>();
      var10000[164] = (String)Constants.cs<"c",29634>();
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4]);
            g[var4] = var5;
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = h[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               g[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     g[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",29635>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",29636>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",47887>(), 0L);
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = h[var4];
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
               g[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",29637>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",47888>(), 0L);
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
                     g[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",29638>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",29639>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",29640>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",47889>(), 0L);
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
         if (var8 != 231 && var8 != 'F' && var8 != 'x' && var8 != 227) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 242) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 196) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 231) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'F') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'x') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",29641>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",29642>()))
            .append((String)Constants.cs<"c",29643>())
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
            (String)Constants.cs<"c",29644>() + (String)Constants.cs<"c",29645>() + var1 + (String)Constants.cs<"c",29646>() + var2.toString(), var5
         );
      }
   }
}
